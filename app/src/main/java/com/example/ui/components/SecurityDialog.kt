package com.example.ui.components

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.PlatformRole
import com.example.data.security.SecurityManager

@Composable
fun SecurityDialog(
    userEmail: String,
    userName: String,
    currentRole: PlatformRole,
    isVaultUnlocked: Boolean,
    onSelectRole: (PlatformRole) -> Unit,
    onDismiss: () -> Unit,
    onUnlockWithPin: (String) -> Boolean,
    onLockVault: () -> Unit,
    onSignOut: () -> Unit
) {
    var pinInput by remember { mutableStateOf("") }
    var pinError by remember { mutableStateOf(false) }

    var testMfaInput by remember { mutableStateOf("") }
    var mfaVerifiedMessage by remember { mutableStateOf<String?>(null) }
    val currentTotpCode by remember { mutableStateOf(SecurityManager.generateMfaCode()) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Shield,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Seguridad, Roles & Cuenta",
                        fontWeight = FontWeight.Bold,
                        fontSize = 17.sp
                    )
                }
                IconButton(onClick = onDismiss) {
                    Icon(Icons.Default.Close, contentDescription = "Cerrar")
                }
            }
        },
        text = {
            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .padding(vertical = 4.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Authenticated Google User & Role Card
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Person, contentDescription = null, modifier = Modifier.size(16.dp), tint = MaterialTheme.colorScheme.primary)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(userName.ifBlank { "Usuario Verificado" }, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        }
                        Text(userEmail, fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text("Rol RBAC: ${currentRole.label} — ${currentRole.permissionsSummary}", fontSize = 10.sp, color = MaterialTheme.colorScheme.primary)
                    }
                }

                // RBAC Role Selector (Sec. 10.1 & Portal del Cliente)
                Text("Control de Acceso por Rol (Vista / Permisos):", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                Row(
                    modifier = Modifier.horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    PlatformRole.entries.forEach { role ->
                        FilterChip(
                            selected = currentRole == role,
                            onClick = { onSelectRole(role) },
                            label = { Text(role.label, fontSize = 11.sp) }
                        )
                    }
                }

                // Vault Status Card
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = if (isVaultUnlocked) Color(0xFFECFDF5) else Color(0xFFFEF2F2)
                    ),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = if (isVaultUnlocked) Icons.Default.LockOpen else Icons.Default.Lock,
                            contentDescription = null,
                            tint = if (isVaultUnlocked) Color(0xFF10B981) else Color(0xFFEF4444),
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = if (isVaultUnlocked) "Bóveda Judicial: DESBLOQUEADA" else "Bóveda Judicial: BLOQUEADA",
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp,
                                color = if (isVaultUnlocked) Color(0xFF065F46) else Color(0xFF991B1B)
                            )
                            Text(
                                text = if (isVaultUnlocked) "Acceso seguro a expedientes y documentos." else "Ingrese su PIN para consultar actuaciones.",
                                fontSize = 11.sp,
                                color = if (isVaultUnlocked) Color(0xFF047857) else Color(0xFFB91C1C)
                            )
                        }
                    }
                }

                if (!isVaultUnlocked) {
                    Column {
                        Text("Desbloquear con PIN de Seguridad:", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(4.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            OutlinedTextField(
                                value = pinInput,
                                onValueChange = {
                                    if (it.length <= 6) {
                                        pinInput = it
                                        pinError = false
                                    }
                                },
                                placeholder = { Text("PIN (Inicial: 1234)") },
                                singleLine = true,
                                isError = pinError,
                                modifier = Modifier.weight(1f)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Button(onClick = {
                                val success = onUnlockWithPin(pinInput)
                                if (!success) pinError = true else pinInput = ""
                            }) {
                                Text("Acceder")
                            }
                        }
                        if (pinError) {
                            Text("PIN incorrecto.", fontSize = 11.sp, color = Color(0xFFEF4444))
                        }
                    }
                } else {
                    OutlinedButton(
                        onClick = onLockVault,
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFFEF4444)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(Icons.Default.Lock, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Bloquear Bóveda Ahora")
                    }
                }

                // MFA Section
                Text(
                    text = "Autenticación Multifactor (MFA / TOTP)",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )

                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(10.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("Token TOTP Dinámico:", fontSize = 11.sp, fontWeight = FontWeight.Medium)
                            Text(
                                text = "${currentTotpCode.take(3)} ${currentTotpCode.takeLast(3)}",
                                fontFamily = FontFamily.Monospace,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            OutlinedTextField(
                                value = testMfaInput,
                                onValueChange = {
                                    testMfaInput = it
                                    mfaVerifiedMessage = null
                                },
                                placeholder = { Text("Código de 6 dígitos") },
                                singleLine = true,
                                modifier = Modifier.weight(1f)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Button(onClick = {
                                val valid = SecurityManager.verifyMfaCode(testMfaInput, currentTotpCode)
                                mfaVerifiedMessage = if (valid) "Código verificado con éxito" else "Código inválido"
                            }) {
                                Text("Validar")
                            }
                        }

                        mfaVerifiedMessage?.let { msg ->
                            Text(
                                text = msg,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = if (msg.contains("éxito")) Color(0xFF10B981) else Color(0xFFEF4444),
                                modifier = Modifier.padding(top = 4.dp)
                            )
                        }
                    }
                }

                OutlinedButton(
                    onClick = onSignOut,
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFFEF4444)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(Icons.AutoMirrored.Filled.Logout, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Cerrar Sesión de Google")
                }

                Text(
                    text = "• Aislamiento estricto por UID y App Check activo.\n" +
                        "• Integridad SHA-256 en archivos y expedientes.\n" +
                        "• Cumplimiento Ley N° 6534/20 y Art. 135 CN (Hábeas Data).",
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    lineHeight = 16.sp
                )
            }
        },
        confirmButton = {
            Button(onClick = onDismiss) {
                Text("Cerrar")
            }
        }
    )
}
