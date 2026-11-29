package com.example.data.export

import android.content.Context
import android.graphics.pdf.PdfRenderer
import android.net.Uri
import android.os.ParcelFileDescriptor
import android.provider.OpenableColumns
import android.util.Xml
import org.xmlpull.v1.XmlPullParser
import java.io.ByteArrayInputStream
import java.io.File
import java.io.FileOutputStream
import java.security.MessageDigest
import java.util.UUID
import java.util.zip.ZipInputStream

data class ImportedDocumentResult(
    val displayName: String,
    val docType: String,
    val localFilePath: String,
    val sha256Hash: String,
    val extractedText: String,
    val pageCount: Int = 0
)

object DocumentFileHelper {

    fun importDocumentFromUri(context: Context, uri: Uri): Result<ImportedDocumentResult> {
        return try {
            val resolver = context.contentResolver
            val displayName = queryDisplayName(context, uri) ?: "documento_${System.currentTimeMillis()}"
            val bytes = resolver.openInputStream(uri)?.use { it.readBytes() }
                ?: return Result.failure(IllegalStateException("No se pudo leer el archivo seleccionado."))

            if (bytes.isEmpty()) {
                return Result.failure(IllegalArgumentException("El archivo seleccionado está vacío."))
            }

            val vaultDir = File(context.filesDir, "vault_docs").apply { mkdirs() }
            val safeName = displayName.replace(Regex("[^a-zA-Z0-9._-]"), "_")
            val destFile = File(vaultDir, "${UUID.randomUUID()}_$safeName")
            FileOutputStream(destFile).use { it.write(bytes) }

            val sha256 = sha256Hex(bytes)
            val lower = displayName.lowercase()
            val mime = resolver.getType(uri)?.lowercase().orEmpty()

            val (docType, extractedText, pages) = when {
                lower.endsWith(".docx") || mime.contains("wordprocessingml") -> {
                    Triple("DOCX", extractDocxText(bytes), 0)
                }
                lower.endsWith(".pdf") || mime.contains("pdf") -> {
                    val count = countPdfPages(destFile)
                    Triple(
                        "PDF",
                        "[Documento PDF adjunto: $displayName • $count página(s) • Hash SHA-256: ${sha256.take(16)}...]",
                        count
                    )
                }
                else -> {
                    val text = bytes.toString(Charsets.UTF_8).take(40_000)
                    Triple("TEXTO", text, 0)
                }
            }

            Result.success(
                ImportedDocumentResult(
                    displayName = displayName,
                    docType = docType,
                    localFilePath = destFile.absolutePath,
                    sha256Hash = sha256,
                    extractedText = extractedText,
                    pageCount = pages
                )
            )
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    fun sha256Hex(bytes: ByteArray): String {
        val digest = MessageDigest.getInstance("SHA-256").digest(bytes)
        return digest.joinToString("") { "%02x".format(it) }
    }

    fun extractDocxText(bytes: ByteArray): String {
        val sb = StringBuilder()
        ZipInputStream(ByteArrayInputStream(bytes)).use { zip ->
            var entry = zip.nextEntry
            while (entry != null) {
                if (entry.name == "word/document.xml") {
                    val xmlBytes = zip.readBytes()
                    val parser = Xml.newPullParser()
                    parser.setInput(ByteArrayInputStream(xmlBytes), "UTF-8")
                    var eventType = parser.eventType
                    while (eventType != XmlPullParser.END_DOCUMENT) {
                        when (eventType) {
                            XmlPullParser.START_TAG -> {
                                if (parser.name == "t" || parser.name == "w:t") {
                                    sb.append(parser.nextText())
                                } else if (parser.name == "p" || parser.name == "w:p") {
                                    if (sb.isNotEmpty() && !sb.endsWith("\n")) {
                                        sb.append("\n")
                                    }
                                }
                            }
                        }
                        eventType = parser.next()
                    }
                    break
                }
                entry = zip.nextEntry
            }
        }
        return sb.toString().trim().take(45_000)
    }

    private fun countPdfPages(file: File): Int {
        return try {
            ParcelFileDescriptor.open(file, ParcelFileDescriptor.MODE_READ_ONLY).use { pfd ->
                PdfRenderer(pfd).use { renderer ->
                    renderer.pageCount
                }
            }
        } catch (_: Exception) {
            0
        }
    }

    private fun queryDisplayName(context: Context, uri: Uri): String? {
        return try {
            context.contentResolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)
                ?.use { cursor ->
                    if (cursor.moveToFirst()) {
                        val idx = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME)
                        if (idx >= 0) cursor.getString(idx) else null
                    } else null
                }
        } catch (_: Exception) {
            null
        }
    }
}
