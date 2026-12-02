package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ClearAll
import androidx.compose.material.icons.rounded.Draw
import androidx.compose.material.icons.rounded.Extension
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.audio.AudioPlaybackState
import com.example.data.model.DictionaryEntry
import com.example.data.model.KanjiDetail
import com.example.data.model.RadicalItem
import com.example.ui.components.LarousseEntryCard
import com.example.ui.components.OfflineModeBadge
import com.example.ui.theme.LocalEditorialColors

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun RadicalSearchScreen(
    radicals: List<RadicalItem>,
    selectedRadicals: Set<String>,
    matchingKanji: List<KanjiDetail>,
    matchingEntries: List<DictionaryEntry>,
    favoriteIds: Set<Int>,
    audioState: AudioPlaybackState,
    onToggleRadical: (String) -> Unit,
    onClearRadicals: () -> Unit,
    onEntryClick: (DictionaryEntry) -> Unit,
    onToggleFavorite: (Int) -> Unit,
    onSpeakEntry: (DictionaryEntry) -> Unit,
    onPracticeKanji: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val editorial = LocalEditorialColors.current
    val groupedRadicals = radicals.groupBy { it.strokeCount }.toSortedMap()

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .widthIn(max = 720.dp)
                .fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Recherche par radicaux",
                            style = MaterialTheme.typography.headlineLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "Sélectionnez une ou plusieurs clés (部首 bushu)",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    OfflineModeBadge()
                }
            }

            // Selected Radicals Bar
            if (selectedRadicals.isNotEmpty()) {
                item {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.3f))
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                modifier = Modifier.weight(1f),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Extension,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(18.dp)
                                )
                                Text(
                                    text = "Clés actives : ${selectedRadicals.joinToString(" + ")}",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                            TextButton(
                                onClick = onClearRadicals,
                                modifier = Modifier.testTag("clear_radicals_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.ClearAll,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Réinitialiser")
                            }
                        }
                    }
                }
            }

            // Radicals grouped by stroke count
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    color = editorial.paperCard,
                    border = BorderStroke(1.dp, editorial.paperBorder)
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        groupedRadicals.forEach { (strokes, list) ->
                            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text(
                                    text = if (strokes == 1) "1 TRAIT" else "$strokes TRAITS",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = editorial.grammarTeal,
                                    fontWeight = FontWeight.Bold
                                )

                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    list.forEach { radical ->
                                        val isSelected = radical.symbol in selectedRadicals
                                        Surface(
                                            modifier = Modifier
                                                .clip(RoundedCornerShape(12.dp))
                                                .minimumInteractiveComponentSize()
                                                .clickable { onToggleRadical(radical.symbol) }
                                                .testTag("radical_tile_${radical.symbol}"),
                                            shape = RoundedCornerShape(12.dp),
                                            color = if (isSelected) editorial.headwordRed else MaterialTheme.colorScheme.surface,
                                            border = BorderStroke(
                                                1.dp,
                                                if (isSelected) editorial.headwordRed else editorial.paperBorder
                                            )
                                        ) {
                                            Row(
                                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp),
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                                            ) {
                                                Text(
                                                    text = radical.symbol,
                                                    fontFamily = FontFamily.Serif,
                                                    fontSize = 20.sp,
                                                    fontWeight = FontWeight.Bold,
                                                    color = if (isSelected) Color.White else MaterialTheme.colorScheme.primary
                                                )
                                                Column {
                                                    Text(
                                                        text = radical.nameFr,
                                                        style = MaterialTheme.typography.labelMedium,
                                                        color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurface,
                                                        fontWeight = FontWeight.SemiBold
                                                    )
                                                    if (radical.variantOf.isNotBlank()) {
                                                        Text(
                                                            text = "var. ${radical.variantOf}",
                                                            style = MaterialTheme.typography.labelSmall,
                                                            fontSize = 10.sp,
                                                            color = if (isSelected) Color.White.copy(alpha = 0.85f) else MaterialTheme.colorScheme.onSurfaceVariant
                                                        )
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Matching Kanji Strip
            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "Kanji correspondants (${matchingKanji.size})",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary
                    )

                    if (matchingKanji.isEmpty()) {
                        Text(
                            text = "Aucun kanji isolé ne combine toutes ces clés — consultez les mots composés ci-dessous.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    } else {
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            items(matchingKanji, key = { it.character }) { kanji ->
                                Surface(
                                    modifier = Modifier
                                        .width(136.dp)
                                        .clip(RoundedCornerShape(16.dp))
                                        .clickable {
                                            val linked = matchingEntries.firstOrNull { it.id == kanji.relatedEntryId }
                                            if (linked != null) onEntryClick(linked) else onPracticeKanji(kanji.character)
                                        },
                                    shape = RoundedCornerShape(16.dp),
                                    color = editorial.paperCard,
                                    border = BorderStroke(1.dp, editorial.paperBorder)
                                ) {
                                    Column(
                                        modifier = Modifier.padding(12.dp),
                                        verticalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Text(
                                                text = kanji.character,
                                                fontFamily = FontFamily.Serif,
                                                fontSize = 32.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = editorial.headwordRed
                                            )
                                            Box(
                                                modifier = Modifier
                                                    .clip(RoundedCornerShape(8.dp))
                                                    .background(MaterialTheme.colorScheme.primaryContainer)
                                                    .clickable { onPracticeKanji(kanji.character) }
                                                    .padding(6.dp)
                                            ) {
                                                Icon(
                                                    imageVector = Icons.Rounded.Draw,
                                                    contentDescription = "Écrire ${kanji.character}",
                                                    tint = MaterialTheme.colorScheme.primary,
                                                    modifier = Modifier.size(16.dp)
                                                )
                                            }
                                        }
                                        Text(
                                            text = kanji.frenchMeaning,
                                            style = MaterialTheme.typography.labelLarge,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                        Text(
                                            text = "${kanji.strokeCount} traits • ${kanji.jlptLevel}",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = editorial.grammarTeal
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Matching Dictionary Entries
            item {
                Text(
                    text = "Mots associés (${matchingEntries.size})",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            if (matchingEntries.isEmpty()) {
                item {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        color = editorial.paperCard,
                        border = BorderStroke(1.dp, editorial.paperBorder)
                    ) {
                        Column(
                            modifier = Modifier.padding(22.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = "Aucun mot ne combine simultanément ces radicaux",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "Retirez un radical pour élargir les résultats.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            } else {
                items(matchingEntries, key = { it.id }) { entry ->
                    LarousseEntryCard(
                        entry = entry,
                        isFavorite = entry.id in favoriteIds,
                        isSpeaking = audioState.speakingId == "entry_${entry.id}",
                        onClick = { onEntryClick(entry) },
                        onToggleFavorite = { onToggleFavorite(entry.id) },
                        onSpeak = { onSpeakEntry(entry) }
                    )
                }
            }

            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}
