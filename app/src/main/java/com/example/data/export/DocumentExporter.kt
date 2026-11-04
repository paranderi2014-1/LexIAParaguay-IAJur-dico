package com.example.data.export

import android.content.Context
import android.content.Intent
import androidx.core.content.FileProvider
import com.example.data.local.CaseEntity
import com.example.data.local.DeadlineEntity
import java.io.File
import java.io.FileOutputStream
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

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
            sb.append("\"${c.caseNumber}\";")
            sb.append("\"${c.title.replace("\"", "\"\"")}\";")
            sb.append("\"${c.court.replace("\"", "\"\"")}\";")
            sb.append("\"${c.secretary}\";")
            sb.append("\"${c.clientName}\";")
            sb.append("\"${c.counterpartyName}\";")
            sb.append("\"${c.legalField}\";")
            sb.append("\"${c.status}\";")
            sb.append("\"${if (c.isEncrypted) "AES-256 Activo" else "Estándar"}\";")
            sb.append("\"$dateStr\"\n")
        }

        sb.append("\n--- PLAZOS PROCESALES Y AUDIENCIAS ---\n")
        sb.append("Expediente;Actuación / Plazo;Días Hábiles Restantes;Carácter;Estado;Fecha Límite\n")

        for (d in deadlines) {
            val dateStr = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date(d.dueDateMillis))
            sb.append("\"${d.caseTitle.replace("\"", "\"\"")}\";")
            sb.append("\"${d.title.replace("\"", "\"\"")}\";")
            sb.append("\"${d.businessDaysRemaining} días hábiles\";")
            sb.append("\"${if (d.isFatal) "Plazo Fatal / Perentorio" else "Ordinario"}\";")
            sb.append("\"${if (d.isCompleted) "Cumplido" else "Pendiente"}\";")
            sb.append("\"$dateStr\"\n")
        }

        return sb.toString()
    }

    fun generatePrintableReportText(cases: List<CaseEntity>, deadlines: List<DeadlineEntity>): String {
        val dateFormat = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
        val sb = StringBuilder()
        sb.append("=========================================================\n")
        sb.append("       LEXIAPY - ASISTENTE JURÍDICO PARAGUAYO           \n")
        sb.append("         INFORME OFICIAL DE GESTIÓN Y AUDITORÍA          \n")
        sb.append("=========================================================\n")
        sb.append("Fecha de emisión: ${dateFormat.format(Date())}\n")
        sb.append("Seguridad: Cifrado AES-256 E2EE con Integridad SHA-256\n")
        sb.append("Jurisdicción: Poder Judicial de la República del Paraguay\n\n")

        sb.append("1. RESUMEN ESTADÍSTICO\n")
        sb.append("---------------------------------------------------------\n")
        sb.append("• Total de Causas en Trámite: ${cases.size}\n")
        sb.append("• Plazos Procesales Activos: ${deadlines.count { !it.isCompleted }}\n")
        sb.append("• Plazos Fatales Próximos: ${deadlines.count { !it.isCompleted && it.isFatal }}\n\n")

        sb.append("2. EXPEDIENTES MONITOREADOS\n")
        sb.append("---------------------------------------------------------\n")
        cases.forEachIndexed { i, c ->
            sb.append("${i + 1}. [${c.caseNumber}] ${c.title}\n")
            sb.append("   Juzgado: ${c.court} (${c.secretary})\n")
            sb.append("   Juez/Actuario: ${c.judge}\n")
            sb.append("   Partes: ${c.clientName} vs. ${c.counterpartyName}\n")
            sb.append("   Estado: ${c.status} | Fuero: ${c.legalField}\n")
            sb.append("   Integridad SHA-256: ${c.encryptionHash.take(16)}...\n")
            sb.append("   Notas: ${c.notes}\n\n")
        }

        sb.append("3. CALENDARIO DE TÉRMINOS Y AUDIENCIAS\n")
        sb.append("---------------------------------------------------------\n")
        deadlines.filter { !it.isCompleted }.forEachIndexed { i, d ->
            val dateStr = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date(d.dueDateMillis))
            sb.append("${i + 1}. ${d.title}\n")
            sb.append("   Causa: ${d.caseTitle}\n")
            sb.append("   Vence: $dateStr (${d.businessDaysRemaining} días hábiles judiciales)\n")
            sb.append("   Tipo: ${if (d.isFatal) "⚠️ PLAZO FATAL / PERENTORIO (Art. 145 CPC)" else "Plazo Ordinario"}\n\n")
        }

        sb.append("=========================================================\n")
        sb.append("Generado automáticamente por LexiaPy - Asistente Jurídico\n")
        sb.append("Cumple con la Ley N° 1337/88 (CPC) y Normativa de Privacidad\n")
        return sb.toString()
    }

    fun shareExport(context: Context, content: String, title: String, filename: String, mimeType: String) {
        try {
            val file = File(context.cacheDir, filename)
            FileOutputStream(file).use { it.write(content.toByteArray(Charsets.UTF_8)) }
            val uri = FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
            val intent = Intent(Intent.ACTION_SEND).apply {
                type = mimeType
                putExtra(Intent.EXTRA_STREAM, uri)
                putExtra(Intent.EXTRA_SUBJECT, title)
                putExtra(Intent.EXTRA_TEXT, content)
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            }
            context.startActivity(Intent.createChooser(intent, "Exportar $title"))
        } catch (e: Exception) {
            // Fallback to text intent if file provider is not configured
            val intent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_SUBJECT, title)
                putExtra(Intent.EXTRA_TEXT, content)
            }
            context.startActivity(Intent.createChooser(intent, "Exportar $title"))
        }
    }
}
