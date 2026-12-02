package com.example.ui.screens

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Folder
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.TableChart
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.local.AlertEntity
import com.example.data.local.CaseEntity
import com.example.data.local.ClientEntity
import com.example.data.local.ContractAnalysisEntity
import com.example.data.local.DeadlineEntity
import com.example.data.local.DocumentEntity
import com.example.data.model.CaseStatus
import com.example.data.model.DocumentReviewStatus
import com.example.data.model.LegalField
import com.example.ui.components.LexiaCard
import com.example.ui.components.LexiaHeroBanner
import com.example.ui.components.LexiaIconChip
import com.example.ui.components.lexiaHeroHeight
import com.example.ui.theme.GoldDeep
import com.example.ui.theme.LexiaSerif
import com.example.ui.theme.StatusResolved
import com.example.ui.theme.StatusUrgent

@Composable
fun AnalyticsScreen(
    cases: List<CaseEntity>,
    clients: List<ClientEntity>,
    documents: List<DocumentEntity>,
    deadlines: List<DeadlineEntity>,
    alerts: List<AlertEntity>,
    contractAnalyses: List<ContractAnalysisEntity>,
    auditLogs: List<String>,
    onExportExcel: (android.content.Context) -> Unit,
    onExportPdf: (android.content.Context) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val totalCases = cases.size
    val pendingDeadlines = deadlines.filter { !it.isCompleted }
    val fatalDeadlines = pendingDeadlines.filter { it.isFatal && it.businessDaysRemaining <= 3 }
    val completedDeadlines = deadlines.filter { it.isCompleted }
    val complianceRate = if (deadlines.isNotEmpty()) {
        (completedDeadlines.size * 100) / deadlines.size
    } else 100

    val totalHonorariosGs = clients.sumOf { it.honorariosGs }
    val approvedDocs = documents.count { it.estadoRevision == DocumentReviewStatus.REVISADO_APROBADO.name }
    val draftDocs = documents.count { it.estadoRevision == DocumentReviewStatus.BORRADOR_IA.name }
    val highRiskContracts = contractAnalyses.count { it.riesgoGeneral == "ALTO" }

    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val wide = maxWidth >= 840.dp
        val heroHeight = lexiaHeroHeight(maxHeight, wide)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
        ) {
            LexiaHeroBanner(
                imageRes = R.drawable.photo_distrito,
                title = "Analítica y BI Jurídico",
                eyebrow = "Analítica & Reportes",
                subtitle = "KPIs reales de causas, CRM, documentos, contratos y auditoría",
                height = heroHeight
            )

            Spacer(modifier = Modifier.height(10.dp))

            if (wide) {
                Row(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .verticalScroll(rememberScrollState()),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        AnalyticsMetrics(
                            totalCases = totalCases,
                            clientsCount = clients.size,
                            fatalCount = fatalDeadlines.size,
                            alertsCount = alerts.size,
                            complianceRate = complianceRate
                        )
                        AnalyticsBiCard(
                            totalHonorariosGs = totalHonorariosGs,
                            approvedDocs = approvedDocs,
                            draftDocs = draftDocs,
                            contractCount = contractAnalyses.size,
                            highRiskContracts = highRiskContracts,
                            alertsCount = alerts.size
                        )
                        AnalyticsExportCard(context = context, onExportExcel = onExportExcel, onExportPdf = onExportPdf)
                    }
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .verticalScroll(rememberScrollState()),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        AnalyticsFueroCard(cases = cases, totalCases = totalCases)
                        AnalyticsStatusCard(cases = cases)
                        AnalyticsIntegrationsCard()
                        AnalyticsAuditCard(auditLogs = auditLogs)
                    }
                }
            } else {
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    AnalyticsMetrics(
                        totalCases = totalCases,
                        clientsCount = clients.size,
                        fatalCount = fatalDeadlines.size,
                        alertsCount = alerts.size,
                        complianceRate = complianceRate
                    )
                    AnalyticsBiCard(
                        totalHonorariosGs = totalHonorariosGs,
                        approvedDocs = approvedDocs,
                        draftDocs = draftDocs,
                        contractCount = contractAnalyses.size,
                        highRiskContracts = highRiskContracts,
                        alertsCount = alerts.size
                    )
                    AnalyticsExportCard(context = context, onExportExcel = onExportExcel, onExportPdf = onExportPdf)
                    AnalyticsFueroCard(cases = cases, totalCases = totalCases)
                    AnalyticsStatusCard(cases = cases)
                    AnalyticsIntegrationsCard()
                    AnalyticsAuditCard(auditLogs = auditLogs)
                }
            }
        }
    }
}

@Composable
private fun AnalyticsMetrics(
    totalCases: Int,
    clientsCount: Int,
    fatalCount: Int,
    alertsCount: Int,
    complianceRate: Int
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        MetricCard(
            title = "Expedientes",
            value = "$totalCases",
            subtitle = "$clientsCount clientes CRM",
            icon = Icons.Default.Folder,
            tint = GoldDeep,
            modifier = Modifier.weight(1f)
        )
        MetricCard(
            title = "Términos Críticos",
            value = "$fatalCount",
            subtitle = "$alertsCount alertas enviadas",
            icon = Icons.Default.Warning,
            tint = if (fatalCount > 0) StatusUrgent else StatusResolved,
            modifier = Modifier.weight(1f)
        )
        MetricCard(
            title = "Cumplimiento",
            value = "$complianceRate%",
            subtitle = "Términos atendidos",
            icon = Icons.Default.Gavel,
            tint = StatusResolved,
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
private fun AnalyticsBiCard(
    totalHonorariosGs: Long,
    approvedDocs: Int,
    draftDocs: Int,
    contractCount: Int,
    highRiskContracts: Int,
    alertsCount: Int
) {
    LexiaCard(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = "Indicadores BI Operativos y Compliance",
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp
        )
        Spacer(modifier = Modifier.height(8.dp))
        BiRow("Honorarios / Cotizaciones CRM:", "Gs. $totalHonorariosGs")
        BiRow("Documentos Revisados / Aprobados:", "$approvedDocs ($draftDocs borradores IA pendientes)")
        BiRow("Contratos Analizados con IA:", "$contractCount ($highRiskContracts riesgo ALTO)")
        BiRow("Alertas Judiciales Emitidas:", "$alertsCount notificación(es)")
    }
}

@Composable
private fun AnalyticsExportCard(
    context: Context,
    onExportExcel: (Context) -> Unit,
    onExportPdf: (Context) -> Unit
) {
    LexiaCard(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = "Generación y Exportación de Informes",
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp,
            color = MaterialTheme.colorScheme.onSurface
        )
        Text(
            text = "Exporte en formato binario PDF real o Excel CSV (UTF-8).",
            fontSize = 11.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(top = 2.dp, bottom = 12.dp)
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Button(
                onClick = { onExportExcel(context) },
                shape = RoundedCornerShape(11.dp),
                modifier = Modifier
                    .weight(1f)
                    .testTag("export_excel_button")
            ) {
                Icon(
                    imageVector = Icons.Default.TableChart,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text("Excel (CSV)", fontSize = 12.sp)
            }

            OutlinedButton(
                onClick = { onExportPdf(context) },
                shape = RoundedCornerShape(11.dp),
                modifier = Modifier
                    .weight(1f)
                    .testTag("export_pdf_button")
            ) {
                Icon(
                    imageVector = Icons.Default.PictureAsPdf,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text("Informe PDF", fontSize = 12.sp)
            }
        }
    }
}

@Composable
private fun AnalyticsFueroCard(cases: List<CaseEntity>, totalCases: Int) {
    LexiaCard(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = "Distribución de Causas por Fuero",
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp,
            color = MaterialTheme.colorScheme.onSurface
        )
        Spacer(modifier = Modifier.height(10.dp))

        LegalField.entries.forEach { field ->
            val count = cases.count { it.legalField == field.name }
            val ratio = if (totalCases > 0) count.toFloat() / totalCases else 0f

            Column(modifier = Modifier.padding(vertical = 4.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(text = field.displayName, fontSize = 12.sp, fontWeight = FontWeight.Medium)
                    Text(
                        text = "$count casos (${(ratio * 100).toInt()}%)",
                        fontSize = 11.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                LinearProgressIndicator(
                    progress = { ratio },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(RoundedCornerShape(3.dp)),
                    color = GoldDeep,
                    trackColor = MaterialTheme.colorScheme.surfaceVariant
                )
            }
        }
    }
}

@Composable
private fun AnalyticsStatusCard(cases: List<CaseEntity>) {
    LexiaCard(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = "Estado Procesal de Expedientes",
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp,
            color = MaterialTheme.colorScheme.onSurface
        )
        Spacer(modifier = Modifier.height(10.dp))

        CaseStatus.entries.forEach { status ->
            val count = cases.count { it.status == status.name }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .clip(RoundedCornerShape(2.dp))
                            .background(Color(status.colorHex))
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(text = status.label, fontSize = 12.sp)
                }
                Text(text = "$count", fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
private fun AnalyticsIntegrationsCard() {
    LexiaCard(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = "Estado Real de Servicios e Integraciones",
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp
        )
        Spacer(modifier = Modifier.height(6.dp))
        IntegrationStatusRow("Motor IA Gemini + RAG Jurídico", "Activo", StatusResolved)
        IntegrationStatusRow("Persistencia Local + Cloud Firestore", "Activo", StatusResolved)
        IntegrationStatusRow("Exportación PDF / DOCX / CSV", "Activo", StatusResolved)
        IntegrationStatusRow("Portal Judicial CSJ (Expediente Electrónico)", "Requiere credencial CSJ", StatusUrgent)
        IntegrationStatusRow("WhatsApp Business API", "Requiere API Meta", StatusUrgent)
        IntegrationStatusRow("Firma Electrónica Cualificada (Ley 4017/10)", "Requiere PSC habilitado", StatusUrgent)
    }
}

@Composable
private fun AnalyticsAuditCard(auditLogs: List<String>) {
    LexiaCard(modifier = Modifier.fillMaxWidth()) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = Icons.Default.Security,
                contentDescription = null,
                tint = GoldDeep,
                modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = "Registro de Auditoría Persistente",
                fontWeight = FontWeight.Bold,
                fontSize = 13.sp
            )
        }
        Spacer(modifier = Modifier.height(8.dp))

        if (auditLogs.isEmpty()) {
            Text(
                text = "Sin eventos registrados todavía.",
                fontSize = 11.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        } else {
            auditLogs.take(8).forEach { log ->
                Text(
                    text = "• $log",
                    fontSize = 11.sp,
                    fontFamily = FontFamily.Monospace,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(vertical = 2.dp)
                )
            }
        }
    }
}

@Composable
private fun BiRow(label: String, value: String) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(value, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
private fun IntegrationStatusRow(service: String, status: String, color: Color) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(service, fontSize = 11.sp, modifier = Modifier.weight(1f))
        Surface(shape = RoundedCornerShape(4.dp), color = color.copy(alpha = 0.14f)) {
            Text(
                text = status,
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                color = color,
                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
            )
        }
    }
}

@Composable
fun MetricCard(
    title: String,
    value: String,
    subtitle: String,
    icon: ImageVector,
    tint: Color,
    modifier: Modifier = Modifier
) {
    LexiaCard(modifier = modifier, contentPadding = PaddingValues(12.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.Top
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    fontSize = 10.5.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1
                )
                Text(
                    text = value,
                    fontFamily = LexiaSerif,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 26.sp,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1
                )
            }
            LexiaIconChip(icon = icon, size = 26.dp, tint = tint)
        }
        Text(
            text = subtitle,
            fontSize = 9.5.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 1
        )
    }
}
