package com.example.ui.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.model.LawArticle
import com.example.data.model.LegalField
import com.example.ui.components.LexiaCard
import com.example.ui.components.LexiaHeroBanner
import com.example.ui.components.lexiaFilterChipColors
import com.example.ui.components.lexiaHeroHeight
import com.example.ui.components.lexiaTextFieldColors
import com.example.ui.theme.Gold
import com.example.ui.theme.GoldDeep
import com.example.ui.theme.GoldInk

@Composable
fun LawSearchScreen(
    laws: List<LawArticle>,
    searchQuery: String,
    selectedField: LegalField?,
    selectedArticle: LawArticle?,
    onSearchQueryChanged: (String) -> Unit,
    onFieldSelected: (LegalField?) -> Unit,
    onSelectArticle: (LawArticle?) -> Unit,
    onAskAiAboutArticle: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val clipboardManager = LocalClipboardManager.current
    val context = LocalContext.current

    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val wide = maxWidth >= 840.dp
        val heroHeight = lexiaHeroHeight(maxHeight, wide)

        Column(modifier = Modifier.fillMaxSize()) {
            LexiaHeroBanner(
                imageRes = R.drawable.photo_biblioteca,
                title = "Leyes & Jurisprudencia",
                eyebrow = "Legislación Vigente Paraguay",
                subtitle = "${laws.size} normas encontradas",
                height = heroHeight
            )

            Spacer(modifier = Modifier.height(10.dp))

            LexiaCard(contentPadding = PaddingValues(12.dp)) {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = onSearchQueryChanged,
                    placeholder = { Text("Buscar artículo, ley, código o palabra clave...", fontSize = 13.sp) },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = null,
                            tint = GoldDeep
                        )
                    },
                    trailingIcon = {
                        if (searchQuery.isNotBlank()) {
                            IconButton(onClick = { onSearchQueryChanged("") }) {
                                Icon(Icons.Default.Close, contentDescription = "Limpiar")
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    colors = lexiaTextFieldColors(),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("law_search_input")
                )

                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilterChip(
                        selected = selectedField == null,
                        onClick = { onFieldSelected(null) },
                        label = { Text("Todos") },
                        colors = lexiaFilterChipColors()
                    )
                    LegalField.values().forEach { field ->
                        FilterChip(
                            selected = selectedField == field,
                            onClick = { onFieldSelected(if (selectedField == field) null else field) },
                            label = { Text(field.displayName) },
                            colors = lexiaFilterChipColors()
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(laws, key = { it.id }) { law ->
                    LawArticleCard(
                        law = law,
                        onClick = { onSelectArticle(law) },
                        onAskAi = {
                            onAskAiAboutArticle("¿Cómo se aplica e interpreta el ${law.articleNumber} de la ${law.codeName} ('${law.title}')?")
                        }
                    )
                }
                item { Spacer(modifier = Modifier.height(8.dp)) }
            }
        }
    }

    // Article detail dialog
    if (selectedArticle != null) {
        LawArticleDetailDialog(
            article = selectedArticle,
            onDismiss = { onSelectArticle(null) },
            onCopy = {
                val fullText = "${selectedArticle.codeName} - ${selectedArticle.articleNumber}\n" +
                        "${selectedArticle.title}\n\n${selectedArticle.content}\n\n" +
                        (selectedArticle.jurisprudenceQuote ?: "")
                clipboardManager.setText(AnnotatedString(fullText))
                Toast.makeText(context, "Artículo copiado", Toast.LENGTH_SHORT).show()
            },
            onAskAi = {
                onSelectArticle(null)
                onAskAiAboutArticle("Explícame detalladamente con jurisprudencia cómo opera el ${selectedArticle.articleNumber} de la ${selectedArticle.codeName}.")
            }
        )
    }
}

@Composable
fun LawArticleCard(
    law: LawArticle,
    onClick: () -> Unit,
    onAskAi: () -> Unit
) {
    LexiaCard(
        modifier = Modifier.fillMaxWidth(),
        onClick = onClick,
        contentPadding = PaddingValues(15.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = RoundedCornerShape(6.dp),
                color = Gold.copy(alpha = 0.18f)
            ) {
                Text(
                    text = law.articleNumber,
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp,
                    color = GoldInk,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                )
            }

            Surface(
                shape = RoundedCornerShape(6.dp),
                color = MaterialTheme.colorScheme.surfaceVariant
            ) {
                Text(
                    text = law.field.displayName,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(7.dp))

        Text(
            text = law.title,
            fontFamily = MaterialTheme.typography.titleMedium.fontFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 15.sp,
            color = MaterialTheme.colorScheme.onSurface
        )

        Text(
            text = law.codeName,
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium,
            color = GoldDeep,
            modifier = Modifier.padding(top = 2.dp)
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = law.content,
            fontSize = 13.sp,
            maxLines = 3,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            lineHeight = 18.sp
        )

        if (!law.jurisprudenceQuote.isNullOrBlank()) {
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f))
                    .padding(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.Gavel,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp),
                    tint = GoldDeep
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = law.jurisprudenceQuote,
                    fontSize = 11.sp,
                    fontStyle = FontStyle.Italic,
                    maxLines = 2,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        Spacer(modifier = Modifier.height(4.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End
        ) {
            TextButton(onClick = onAskAi) {
                Icon(
                    imageVector = Icons.Default.Chat,
                    contentDescription = null,
                    modifier = Modifier.size(14.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text("Consultar con IA", fontSize = 11.sp)
            }
        }
    }
}

@Composable
fun LawArticleDetailDialog(
    article: LawArticle,
    onDismiss: () -> Unit,
    onCopy: () -> Unit,
    onAskAi: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        shape = RoundedCornerShape(18.dp),
        containerColor = MaterialTheme.colorScheme.surface,
        title = {
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = article.articleNumber,
                        fontFamily = MaterialTheme.typography.headlineSmall.fontFamily,
                        fontWeight = FontWeight.SemiBold,
                        color = GoldDeep,
                        fontSize = 20.sp
                    )
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Default.Close, contentDescription = "Cerrar")
                    }
                }
                Text(
                    text = article.title,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
                Text(
                    text = article.codeName,
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        },
        text = {
            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .padding(vertical = 4.dp)
            ) {
                Text(
                    text = "Texto Legal:",
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp,
                    color = GoldDeep
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = article.content,
                    fontSize = 14.sp,
                    lineHeight = 20.sp,
                    color = MaterialTheme.colorScheme.onSurface
                )

                if (!article.jurisprudenceQuote.isNullOrBlank()) {
                    Spacer(modifier = Modifier.height(14.dp))
                    Text(
                        text = "Jurisprudencia de la Corte Suprema de Justicia:",
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp,
                        color = GoldDeep
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceVariant,
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = article.jurisprudenceQuote,
                            fontSize = 12.sp,
                            fontStyle = FontStyle.Italic,
                            lineHeight = 18.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(10.dp)
                        )
                    }
                }
            }
        },
        confirmButton = {
            Button(onClick = onAskAi) {
                Icon(Icons.Default.Chat, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("Preguntar a IA")
            }
        },
        dismissButton = {
            OutlinedButton(onClick = onCopy) {
                Icon(Icons.Default.ContentCopy, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("Copiar")
            }
        }
    )
}
