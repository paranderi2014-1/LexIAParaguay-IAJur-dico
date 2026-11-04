package com.example.ui.components

import androidx.compose.foundation.background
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
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Fingerprint
import androidx.compose.material.icons.filled.Key
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.security.SecurityManager

@Composable
fun SecurityDialog(
    isVaultUnlocked: Boolean,
    onDismiss: () -> Unit,
    onUnlockWithPin: (String) -> Boolean,
    onLockVault: () -> Unit
) {
    var pinInput by remember { mutableStateOf("") }
    var pinError by remember { mutableStateOf(false) }

    var testMfaInput by remember { mutableStateOf("") }
    var mfaVerifiedMessage by remember { mutableStateOf<String?>(null) }
    var currentTotpCode by remember { mutableStateOf(SecurityManager.generateMfaCode()) }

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
                        text = "Ciberseguridad & Privacidad",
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
                // Vault Status Card
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = if (isVaultUnlocked)
                            Color(0xFFECFDF5)
                        else
                            Color(0xFFFEF2F2)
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
                                text = if (isVaultUnlocked)
                                    "Bóveda Judicial: DESBLOQUEADA"
                                else
                                    "Bóveda Judicial: BLOQUEADA",
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp,
                                color = if (isVaultUnlocked) Color(0xFF065F46) else Color(0xFF991B1B)
                            )
                            Text(
                                text = if (isVaultUnlocked)
                                    "Acceso seguro a expedientes y documentos cifrados."
                                else
                                    "Ingrese su PIN para consultar actuaciones confidenciales.",
                                fontSize = 11.sp,
                                color = if (isVaultUnlocked) Color(0xFF047857) else Color(0xFFB91C1C)
                            )
                        }
                    }
                }

                // PIN Unlock section
                if (!isVaultUnlocked) {
                    Column {
                        Text(
                            text = "Desbloquear con PIN de Seguridad Judicial:",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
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
                                placeholder = { Text("PIN (Demo: 1234)") },
                                singleLine = true,
                                isError = pinError,
                                modifier = Modifier.weight(1f)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Button(
                                onClick = {
                                    val success = onUnlockWithPin(pinInput)
                                    if (!success) {
                                        pinError = true
                                    } else {
                                        pinInput = ""
                                    }
                                }
                            ) {
                                Text("Acceder")
                            }
                        }
                        if (pinError) {
                            Text(
                                text = "PIN incorrecto. Pruebe 1234",
                                fontSize = 11.sp,
                                color = Color(0xFFEF4444),
                                modifier = Modifier.padding(top = 2.dp)
                            )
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

                // MFA Authentication Section
                Text(
                    text = "Autenticación Multifactor (MFA / 2FA)",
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
                            Text("Token TOTP Dinámico (30s):", fontSize = 11.sp, fontWeight = FontWeight.Medium)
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
                            Button(
                                onClick = {
                                    val valid = SecurityManager.verifyMfaCode(testMfaInput, currentTotpCode)
                                    mfaVerifiedMessage = if (valid) "Código verificado con éxito" else "Código inválido (use $currentTotpCode o 123456)"
                                }
                            ) {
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

                // Encryption and Privacy Standards
                Text(
                    text = "Cumplimiento y Estándares de Seguridad:",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "• Cifrado de Extremo a Extremo: AES-256 GCM con sellado criptográfico.\n" +
                            "• Integridad de Datos: Checksum SHA-256 inviolable por cada actuación judicial.\n" +
                            "• Marco Normativo: Cumplimiento de la Ley N° 6534/20 'De Protección de Datos Personales Crediticios' y Habeas Data (Art. 135 Constitución de Paraguay).",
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
