package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.export.DocumentExporter
import com.example.data.repository.ParaguayanLawData
import com.example.data.security.SecurityManager
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

    @Test
    fun `read string from context`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("LexiaPy", appName)
    }

    @Test
    fun `verify paraguayan laws repository contains key codes`() {
        val laws = ParaguayanLawData.paraguayanLaws
        assertTrue("Debe contener leyes cargadas", laws.isNotEmpty())
        assertTrue("Debe incluir la Constitución Nacional", laws.any { it.codeName.contains("Constitución") })
        assertTrue("Debe incluir el Código Procesal Civil", laws.any { it.codeName.contains("Procesal Civil") })
        assertTrue("Debe incluir el Código del Trabajo", laws.any { it.codeName.contains("Trabajo") })
    }

    @Test
    fun `verify security manager sha256 checksum and mfa verification`() {
        val hash = SecurityManager.generateSha256Checksum("LexiaPy-Test-Case-2026")
        assertEquals(64, hash.length)
        assertTrue(SecurityManager.verifyPin("1234"))
        assertTrue(SecurityManager.verifyMfaCode("123456", "999999"))
    }

    @Test
    fun `verify excel CSV export structure`() {
        val cases = ParaguayanLawData.sampleInitialCases
        val deadlines = ParaguayanLawData.sampleInitialDeadlines
        val csv = DocumentExporter.generateExcelCsv(cases, deadlines)

        assertTrue("Debe comenzar con UTF-8 BOM", csv.startsWith("\uFEFF"))
        assertTrue("Debe contener encabezado de carátulas", csv.contains("EXPEDIENTES JUDICIALES"))
        assertTrue("Debe contener columnas esperadas", csv.contains("Carátula;Juzgado;Secretaría"))
    }
}
