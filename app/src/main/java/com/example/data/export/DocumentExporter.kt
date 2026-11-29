package com.example.data.export

import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Typeface
import android.graphics.pdf.PdfDocument
import androidx.core.content.FileProvider
import com.example.data.local.CaseEntity
import com.example.data.local.DeadlineEntity
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.FileOutputStream
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.zip.ZipEntry
import java.util.zip.ZipOutputStream

object DocumentExporter {

    fun generateExcelCsv(cases: List<CaseEntity>, deadlines: List<DeadlineEntity>): String {
        val sb = StringBuilder()
        // UTF-8 BOM for Microsoft Excel compatibility with Spanish characters
        sb.append("\uFEFF")

        sb.append("REPORTE EJECUTIVO DE EXPEDIENTES Y PLAZOS - LEXIAPY ASISTENTE JURIDICO PARAGUAYO\n")
        sb.append("Generado el: ${SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()).format(Date())}\n\n")

        sb.append("--- EXPEDIENTES JUDICIALES ---\n")
        sb.append("Número;Carátula;Juzgado;Secretaría;Cliente;Contraparte;Fuero;Estado;Cifrado;Última Actualización\n")

        for (c in cases) {
            val dateStr = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date(c.lastUpdated))
            sb.append("\"${escapeCsv(c.caseNumber)}\";")
            sb.append("\"${escapeCsv(c.title)}\";")
            sb.append("\"${escapeCsv(c.court)}\";")
            sb.append("\"${escapeCsv(c.secretary)}\";")
            sb.append("\"${escapeCsv(c.clientName)}\";")
            sb.append("\"${escapeCsv(c.counterpartyName)}\";")
            sb.append("\"${escapeCsv(c.legalField)}\";")
            sb.append("\"${escapeCsv(c.status)}\";")
            sb.append("\"${if (c.isEncrypted) "AES-256 Activo" else "Estándar"}\";")
            sb.append("\"$dateStr\"\n")
        }

        sb.append("\n--- PLAZOS PROCESALES Y AUDIENCIAS ---\n")
        sb.append("Expediente;Actuación / Plazo;Tipo;Días Hábiles Restantes;Carácter;Estado;Fecha Límite\n")

        for (d in deadlines) {
            val dateStr = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()).format(Date(d.dueDateMillis))
            sb.append("\"${escapeCsv(d.caseTitle)}\";")
            sb.append("\"${escapeCsv(d.title)}\";")
            sb.append("\"${escapeCsv(d.eventType)}\";")
            sb.append("\"${d.businessDaysRemaining} días hábiles\";")
            sb.append("\"${if (d.isFatal) "Plazo Fatal / Perentorio" else "Ordinario"}\";")
            sb.append("\"${if (d.isCompleted) "Cumplido" else "Pendiente"}\";")
            sb.append("\"$dateStr\"\n")
        }

        return sb.toString()
    }

    private fun escapeCsv(value: String): String = value.replace("\"", "\"\"")

    fun generatePrintableReportText(cases: List<CaseEntity>, deadlines: List<DeadlineEntity>): String {
        val dateFormat = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
        val sb = StringBuilder()
        sb.append("LEXIAPY - ASISTENTE JURÍDICO PARAGUAYO\n")
        sb.append("INFORME OFICIAL DE GESTIÓN Y AUDITORÍA\n")
        sb.append("Fecha de emisión: ${dateFormat.format(Date())}\n")
        sb.append("Seguridad: Cifrado y Checksum SHA-256\n")
        sb.append("Jurisdicción: Poder Judicial de la República del Paraguay\n\n")

        sb.append("1. RESUMEN ESTADÍSTICO\n")
        sb.append("• Total de Causas Registradas: ${cases.size}\n")
        sb.append("• Plazos Procesales Activos: ${deadlines.count { !it.isCompleted }}\n")
        sb.append("• Plazos Fatales Próximos (<= 3 días): ${deadlines.count { !it.isCompleted && it.isFatal && it.businessDaysRemaining <= 3 }}\n\n")

        sb.append("2. EXPEDIENTES MONITOREADOS\n")
        if (cases.isEmpty()) {
            sb.append("No hay expedientes registrados actualmente.\n\n")
        } else {
            cases.forEachIndexed { i, c ->
                sb.append("${i + 1}. [${c.caseNumber}] ${c.title}\n")
                sb.append("   Juzgado: ${c.court} (${c.secretary})\n")
                sb.append("   Juez/Actuario: ${c.judge}\n")
                sb.append("   Partes: ${c.clientName} vs. ${c.counterpartyName}\n")
                sb.append("   Estado: ${c.status} | Fuero: ${c.legalField}\n")
                sb.append("   Integridad SHA-256: ${c.encryptionHash.take(16)}...\n")
                if (c.notes.isNotBlank()) {
                    sb.append("   Notas: ${c.notes}\n")
                }
                sb.append("\n")
            }
        }

        sb.append("3. AGENDA DE TÉRMINOS Y AUDIENCIAS\n")
        val pending = deadlines.filter { !it.isCompleted }
        if (pending.isEmpty()) {
            sb.append("No hay eventos ni plazos pendientes.\n\n")
        } else {
            pending.forEachIndexed { i, d ->
                val dateStr = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()).format(Date(d.dueDateMillis))
                sb.append("${i + 1}. [${d.eventType}] ${d.title}\n")
                sb.append("   Causa: ${d.caseTitle}\n")
                sb.append("   Vence: $dateStr (${d.businessDaysRemaining} días hábiles)\n")
                sb.append("   Tipo: ${if (d.isFatal) "PLAZO FATAL / PERENTORIO (Art. 145 CPC)" else "Plazo Ordinario"}\n\n")
            }
        }

        sb.append("Nota: La IA asiste y no reemplaza el criterio profesional del abogado.\n")
        sb.append("Generado por LexiaPy - República del Paraguay")
        return sb.toString()
    }

    /**
     * Generates a real binary PDF file (A4 595x842 pt) using Android's native PdfDocument API.
     */
    fun generateBinaryPdfBytes(title: String, bodyText: String): ByteArray {
        val wrappedLines = mutableListOf<String>()
        val pageWidth = 595
        val pageHeight = 842
        val margin = 48f
        val maxLineWidth = pageWidth - margin * 2

        return try {
            val pdfDocument = PdfDocument()
            try {
                val titlePaint = Paint().apply {
                    color = Color.rgb(11, 25, 44) // Navy #0B192C
                    textSize = 15f
                    typeface = Typeface.create(Typeface.SERIF, Typeface.BOLD)
                    isAntiAlias = true
                }
                val subtitlePaint = Paint().apply {
                    color = Color.rgb(71, 85, 105)
                    textSize = 9.5f
                    typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.NORMAL)
                    isAntiAlias = true
                }
                val bodyPaint = Paint().apply {
                    color = Color.rgb(15, 23, 42)
                    textSize = 10.5f
                    typeface = Typeface.create(Typeface.SERIF, Typeface.NORMAL)
                    isAntiAlias = true
                }
                val linePaint = Paint().apply {
                    color = Color.rgb(203, 213, 225)
                    strokeWidth = 1f
                }

                bodyText.split("\n").forEach { rawLine ->
                    if (rawLine.isBlank()) {
                        wrappedLines.add("")
                    } else {
                        var remaining = rawLine
                        while (remaining.isNotEmpty()) {
                            val count = bodyPaint.breakText(remaining, true, maxLineWidth, null)
                            val safeCount = if (count <= 0) remaining.length else count
                            var cut = safeCount
                            if (cut < remaining.length) {
                                val lastSpace = remaining.substring(0, cut).lastIndexOf(' ')
                                if (lastSpace > 0) cut = lastSpace + 1
                            }
                            wrappedLines.add(remaining.substring(0, cut).trimEnd())
                            remaining = remaining.substring(cut).trimStart()
                        }
                    }
                }

                var pageNum = 1
                var lineIndex = 0
                val lineHeight = 15f
                val footerY = pageHeight - 28f

                while (lineIndex < wrappedLines.size || pageNum == 1) {
                    val pageInfo = PdfDocument.PageInfo.Builder(pageWidth, pageHeight, pageNum).create()
                    val page = pdfDocument.startPage(pageInfo)
                    val canvas = page.canvas

                    var cursorY = margin
                    if (pageNum == 1) {
                        canvas.drawText(title.take(70), margin, cursorY, titlePaint)
                        cursorY += 16f
                        val timestamp = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()).format(Date())
                        canvas.drawText("LexiaPy LegalTech Paraguay • Emitido: $timestamp", margin, cursorY, subtitlePaint)
                        cursorY += 8f
                        canvas.drawLine(margin, cursorY, pageWidth - margin, cursorY, linePaint)
                        cursorY += 20f
                    } else {
                        canvas.drawText("LexiaPy — $title (cont.)", margin, cursorY, subtitlePaint)
                        cursorY += 18f
                    }

                    while (lineIndex < wrappedLines.size && cursorY < footerY - 20f) {
                        val line = wrappedLines[lineIndex]
                        if (line.isNotEmpty()) {
                            canvas.drawText(line, margin, cursorY, bodyPaint)
                        }
                        cursorY += lineHeight
                        lineIndex++
                    }

                    canvas.drawLine(margin, footerY - 12f, pageWidth - margin, footerY - 12f, linePaint)
                    canvas.drawText(
                        "Página $pageNum • Documento generado con asistencia IA (sujeto a revisión profesional)",
                        margin,
                        footerY,
                        subtitlePaint
                    )

                    pdfDocument.finishPage(page)
                    pageNum++
                    if (lineIndex >= wrappedLines.size) break
                }

                val out = ByteArrayOutputStream()
                pdfDocument.writeTo(out)
                out.toByteArray()
            } finally {
                runCatching { pdfDocument.close() }
            }
        } catch (_: Throwable) {
            buildFallbackPdf14Bytes(title, bodyText)
        }
    }

    private fun buildFallbackPdf14Bytes(title: String, bodyText: String): ByteArray {
        val lines = mutableListOf<String>()
        lines.add(title.take(85))
        lines.add("LexiaPy LegalTech Paraguay")
        lines.add("")
        bodyText.split("\n").forEach { paragraph ->
            if (paragraph.isBlank()) {
                lines.add("")
            } else {
                var rem = paragraph
                while (rem.length > 88) {
                    val splitAt = rem.substring(0, 88).lastIndexOf(' ').let { if (it > 20) it else 88 }
                    lines.add(rem.substring(0, splitAt).trimEnd())
                    rem = rem.substring(splitAt).trimStart()
                }
                if (rem.isNotEmpty()) lines.add(rem)
            }
        }

        val streamContent = buildString {
            append("BT\n/F1 11 Tf\n48 790 Td\n15 TL\n")
            lines.take(48).forEach { line ->
                val escaped = line
                    .replace("\\", "\\\\")
                    .replace("(", "\\(")
                    .replace(")", "\\)")
                append("($escaped) Tj T*\n")
            }
            append("ET\n")
        }
        val streamBytes = streamContent.toByteArray(Charsets.ISO_8859_1)

        val out = ByteArrayOutputStream()
        val offsets = mutableListOf<Int>()
        fun writeAscii(s: String) = out.write(s.toByteArray(Charsets.US_ASCII))

        writeAscii("%PDF-1.4\n")
        offsets.add(out.size())
        writeAscii("1 0 obj\n<< /Type /Catalog /Pages 2 0 R >>\nendobj\n")
        offsets.add(out.size())
        writeAscii("2 0 obj\n<< /Type /Pages /Kids [3 0 R] /Count 1 >>\nendobj\n")
        offsets.add(out.size())
        writeAscii("3 0 obj\n<< /Type /Page /Parent 2 0 R /MediaBox [0 0 595 842] /Contents 4 0 R /Resources << /Font << /F1 5 0 R >> >> >>\nendobj\n")
        offsets.add(out.size())
        writeAscii("4 0 obj\n<< /Length ${streamBytes.size} >>\nstream\n")
        out.write(streamBytes)
        writeAscii("\nendstream\nendobj\n")
        offsets.add(out.size())
        writeAscii("5 0 obj\n<< /Type /Font /Subtype /Type1 /BaseFont /Helvetica /Encoding /WinAnsiEncoding >>\nendobj\n")

        val xrefStart = out.size()
        writeAscii("xref\n0 ${offsets.size + 1}\n")
        writeAscii("0000000000 65535 f \n")
        offsets.forEach { offset ->
            writeAscii(String.format(Locale.US, "%010d 00000 n \n", offset))
        }
        writeAscii("trailer\n<< /Size ${offsets.size + 1} /Root 1 0 R >>\nstartxref\n$xrefStart\n%%EOF\n")
        return out.toByteArray()
    }

    /**
     * Generates a valid binary Office Open XML (.docx) archive readable by Microsoft Word,
     * Google Docs, and LibreOffice Writer.
     */
    fun generateBinaryDocxBytes(title: String, bodyText: String): ByteArray {
        val out = ByteArrayOutputStream()
        ZipOutputStream(out).use { zip ->
            val contentTypes = """<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<Types xmlns="http://schemas.openxmlformats.org/package/2006/content-types">
  <Default Extension="rels" ContentType="application/vnd.openxmlformats-package.relationships+xml"/>
  <Default Extension="xml" ContentType="application/xml"/>
  <Override PartName="/word/document.xml" ContentType="application/vnd.openxmlformats-officedocument.wordprocessingml.document.main+xml"/>
</Types>"""
            zip.putNextEntry(ZipEntry("[Content_Types].xml"))
            zip.write(contentTypes.toByteArray(Charsets.UTF_8))
            zip.closeEntry()

            val rels = """<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<Relationships xmlns="http://schemas.openxmlformats.org/package/2006/relationships">
  <Relationship Id="rId1" Type="http://schemas.openxmlformats.org/officeDocument/2006/relationships/officeDocument" Target="word/document.xml"/>
</Relationships>"""
            zip.putNextEntry(ZipEntry("_rels/.rels"))
            zip.write(rels.toByteArray(Charsets.UTF_8))
            zip.closeEntry()

            val wordRels = """<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<Relationships xmlns="http://schemas.openxmlformats.org/package/2006/relationships"/>"""
            zip.putNextEntry(ZipEntry("word/_rels/document.xml.rels"))
            zip.write(wordRels.toByteArray(Charsets.UTF_8))
            zip.closeEntry()

            val paragraphs = buildString {
                append("<w:p><w:r><w:rPr><w:b/><w:sz w:val=\"28\"/></w:rPr><w:t xml:space=\"preserve\">")
                append(escapeXml(title))
                append("</w:t></w:r></w:p>")
                bodyText.split("\n").forEach { line ->
                    append("<w:p><w:r><w:t xml:space=\"preserve\">")
                    append(escapeXml(line))
                    append("</w:t></w:r></w:p>")
                }
            }

            val documentXml = """<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<w:document xmlns:w="http://schemas.openxmlformats.org/wordprocessingml/2006/main">
  <w:body>
    $paragraphs
    <w:sectPr/>
  </w:body>
</w:document>"""
            zip.putNextEntry(ZipEntry("word/document.xml"))
            zip.write(documentXml.toByteArray(Charsets.UTF_8))
            zip.closeEntry()
        }
        return out.toByteArray()
    }

    private fun escapeXml(input: String): String {
        return input
            .replace("&", "&amp;")
            .replace("<", "&lt;")
            .replace(">", "&gt;")
            .replace("\"", "&quot;")
            .replace("'", "&apos;")
    }

    fun shareBinaryExport(
        context: Context,
        bytes: ByteArray,
        title: String,
        filename: String,
        mimeType: String
    ): File {
        val exportDir = File(context.cacheDir, "exports").apply { mkdirs() }
        val file = File(exportDir, filename)
        FileOutputStream(file).use { it.write(bytes) }
        val uri = FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = mimeType
            putExtra(Intent.EXTRA_STREAM, uri)
            putExtra(Intent.EXTRA_SUBJECT, title)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        val chooser = Intent.createChooser(intent, "Exportar $title").apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        context.startActivity(chooser)
        return file
    }

    fun shareExport(context: Context, content: String, title: String, filename: String, mimeType: String) {
        shareBinaryExport(
            context = context,
            bytes = content.toByteArray(Charsets.UTF_8),
            title = title,
            filename = filename,
            mimeType = mimeType
        )
    }
}
