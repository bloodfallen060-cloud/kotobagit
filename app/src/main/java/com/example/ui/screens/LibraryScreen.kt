package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.DeleteSweep
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.audio.AudioPlaybackState
import com.example.data.model.DictionaryEntry
import com.example.data.model.HistoryRecord
import com.example.ui.components.LarousseEntryCard
import com.example.ui.components.OfflineModeBadge
import com.example.ui.theme.LocalEditorialColors
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun LibraryScreen(
    favoriteEntries: List<DictionaryEntry>,
    historyRecords: List<HistoryRecord>,
    allEntries: List<DictionaryEntry>,
    audioState: AudioPlaybackState,
    onEntryClick: (DictionaryEntry) -> Unit,
    onToggleFavorite: (Int) -> Unit,
    onSpeakEntry: (DictionaryEntry) -> Unit,
    onApplySearchQuery: (String) -> Unit,
    onDeleteHistoryItem: (Int) -> Unit,
    onClearHistory: () -> Unit,
    modifier: Modifier = Modifier
) {
    val editorial = LocalEditorialColors.current
    var selectedTab by remember { mutableIntStateOf(0) } // 0 = Favoris, 1 = Historique
    var confirmClearDialog by remember { mutableStateOf(false) }

    if (confirmClearDialog) {
        AlertDialog(
            onDismissRequest = { confirmClearDialog = false },
            title = { Text("Effacer l'historique ?") },
            text = { Text("Toutes vos consultations et recherches récentes enregistrées localement seront supprimées.") },
            confirmButton = {
                TextButton(
                    onClick = {
                        onClearHistory()
                        confirmClearDialog = false
                    },
                    colors = ButtonDefaults.textButtonColors(contentColor = editorial.headwordRed)
                ) {
                    Text("Effacer")
                }
            },
            dismissButton = {
                TextButton(onClick = { confirmClearDialog = false }) {
                    Text("Annuler")
                }
            }
        )
    }

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .widthIn(max = 720.dp)
                .fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Bibliothèque locale",
                            style = MaterialTheme.typography.headlineLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "Favoris & historique stockés hors ligne",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    OfflineModeBadge()
                }
            }

            item {
                SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                    SegmentedButton(
                        selected = selectedTab == 0,
                        onClick = { selectedTab = 0 },
                        shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2),
                        icon = {
                            Icon(
                                imageVector = Icons.Rounded.Favorite,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                        },
                        modifier = Modifier.testTag("tab_favorites")
                    ) {
                        Text("Favoris (${favoriteEntries.size})")
                    }
                    SegmentedButton(
                        selected = selectedTab == 1,
                        onClick = { selectedTab = 1 },
                        shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2),
                        icon = {
                            Icon(
                                imageVector = Icons.Rounded.History,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                        },
                        modifier = Modifier.testTag("tab_history")
                    ) {
                        Text("Historique (${historyRecords.size})")
                    }
                }
            }

            if (selectedTab == 0) {
                if (favoriteEntries.isEmpty()) {
                    item {
                        EmptyLibraryState(
                            icon = Icons.Rounded.BookmarkBorder,
                            title = "Aucun mot en favori",
                            description = "Touchez le cœur sur n'importe quelle fiche du dictionnaire pour la conserver ici hors ligne."
                        )
                    }
                } else {
                    items(favoriteEntries, key = { it.id }) { entry ->
                        LarousseEntryCard(
                            entry = entry,
                            isFavorite = true,
                            isSpeaking = audioState.speakingId == "entry_${entry.id}",
                            onClick = { onEntryClick(entry) },
                            onToggleFavorite = { onToggleFavorite(entry.id) },
                            onSpeak = { onSpeakEntry(entry) }
                        )
                    }
                }
            } else {
                if (historyRecords.isNotEmpty()) {
                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.End
                        ) {
                            TextButton(
                                onClick = { confirmClearDialog = true },
                                colors = ButtonDefaults.textButtonColors(contentColor = editorial.headwordRed),
                                modifier = Modifier.testTag("clear_history_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.DeleteSweep,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.size(6.dp))
                                Text("Effacer l'historique")
                            }
                        }
                    }
                }

                if (historyRecords.isEmpty()) {
                    item {
                        EmptyLibraryState(
                            icon = Icons.Rounded.History,
                            title = "Historique vide",
                            description = "Vos fiches consultées et recherches récentes apparaîtront automatiquement ici."
                        )
                    }
                } else {
                    items(historyRecords, key = { it.id }) { record ->
                        val dateStr = remember(record.timestamp) {
                            SimpleDateFormat("dd MMM • HH:mm", Locale.FRENCH).format(Date(record.timestamp))
                        }
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(16.dp))
                                .clickable {
                                    if (record.entryId != null) {
                                        allEntries.firstOrNull { it.id == record.entryId }?.let(onEntryClick)
                                    } else {
                                        onApplySearchQuery(record.queryOrLabel)
                                    }
                                },
                            shape = RoundedCornerShape(16.dp),
                            color = editorial.paperCard,
                            border = BorderStroke(1.dp, editorial.paperBorder)
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                if (record.kanji.isNotBlank()) {
                                    Text(
                                        text = record.kanji,
                                        fontFamily = FontFamily.Serif,
                                        fontSize = 24.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = editorial.headwordRed
                                    )
                                } else {
                                    Icon(
                                        imageVector = Icons.Rounded.Search,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                }

                                Column(modifier = Modifier.weight(1f)) {
                                    if (record.kana.isNotBlank()) {
                                        Text(
                                            text = record.kana,
                                            style = MaterialTheme.typography.labelMedium,
                                            color = editorial.grammarTeal
                                        )
                                    }
                                    Text(
                                        text = record.frenchSummary,
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = dateStr,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }

                                IconButton(
                                    onClick = { onDeleteHistoryItem(record.id) },
                                    modifier = Modifier.minimumInteractiveComponentSize()
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Close,
                                        contentDescription = "Supprimer de l'historique"
                                    )
                                }
                            }
                        }
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}

@Composable
private fun EmptyLibraryState(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    description: String
) {
    val editorial = LocalEditorialColors.current
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        color = editorial.paperCard,
        border = BorderStroke(1.dp, editorial.paperBorder)
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.img_pictograph_plate),
                contentDescription = "Illustration encyclopédique",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
                    .clip(RoundedCornerShape(14.dp))
            )
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(36.dp)
            )
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
