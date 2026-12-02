package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.audio.AudioPlaybackState
import com.example.data.model.KanjiDetail
import com.example.ui.components.InteractiveCalligraphyPad
import com.example.ui.components.KanjiStrokeOrderPlayer
import com.example.ui.components.OfflineModeBadge
import com.example.ui.components.PictographEvolutionCard
import com.example.ui.theme.LocalEditorialColors

@Composable
fun WritingPracticeScreen(
    allKanji: List<KanjiDetail>,
    selectedKanji: KanjiDetail?,
    audioState: AudioPlaybackState,
    onSelectKanji: (String) -> Unit,
    onSpeakKanji: (KanjiDetail) -> Unit,
    onOpenRelatedEntry: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val editorial = LocalEditorialColors.current
    var jlptFilter by remember { mutableStateOf("Tout") }
    val filteredKanji = remember(allKanji, jlptFilter) {
        if (jlptFilter == "Tout") allKanji else allKanji.filter { it.jlptLevel == jlptFilter }
    }

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .widthIn(max = 720.dp)
                .fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Atelier d'écriture",
                                style = MaterialTheme.typography.headlineLarge,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = "Calligraphie Shodō & ordre des traits",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        OfflineModeBadge()
                    }

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(92.dp)
                            .clip(RoundedCornerShape(18.dp))
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.img_calligraphy_desk),
                            contentDescription = "Bureau de calligraphie japonaise",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.horizontalGradient(
                                        listOf(Color(0xCC1B2A47), Color(0x441B2A47))
                                    )
                                )
                                .padding(14.dp),
                            contentAlignment = Alignment.CenterStart
                        ) {
                            Text(
                                text = "Tracez chaque trait de haut en bas et de gauche à droite",
                                style = MaterialTheme.typography.titleSmall,
                                color = Color.White,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }
            }

            // JLPT Filter + Kanji Picker Strip
            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(listOf("Tout", "N5", "N4", "N3")) { lvl ->
                            FilterChip(
                                selected = jlptFilter == lvl,
                                onClick = { jlptFilter = lvl },
                                label = { Text(if (lvl == "Tout") "Tous (${allKanji.size})" else "JLPT $lvl") },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = editorial.kanjiPlum,
                                    selectedLabelColor = Color.White
                                )
                            )
                        }
                    }

                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(filteredKanji, key = { it.character }) { item ->
                            val isSelected = selectedKanji?.character == item.character
                            Surface(
                                modifier = Modifier
                                    .size(58.dp)
                                    .clip(RoundedCornerShape(14.dp))
                                    .clickable { onSelectKanji(item.character) }
                                    .testTag("practice_kanji_chip_${item.character}"),
                                shape = RoundedCornerShape(14.dp),
                                color = if (isSelected) editorial.headwordRed else editorial.paperCard,
                                border = BorderStroke(
                                    1.5.dp,
                                    if (isSelected) editorial.headwordRed else editorial.paperBorder
                                )
                            ) {
                                Column(
                                    modifier = Modifier.fillMaxSize(),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.Center
                                ) {
                                    Text(
                                        text = item.character,
                                        fontFamily = FontFamily.Serif,
                                        fontSize = 24.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (isSelected) Color.White else MaterialTheme.colorScheme.primary
                                    )
                                    Text(
                                        text = "${item.strokeCount}t",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontSize = 9.sp,
                                        color = if (isSelected) Color.White.copy(alpha = 0.85f) else MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }
                }
            }

            if (selectedKanji != null) {
                // Quick header bar for active kanji with audio & Larousse link
                item {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        color = editorial.paperCard,
                        border = BorderStroke(1.dp, editorial.paperBorder)
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                modifier = Modifier.weight(1f),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Text(
                                    text = selectedKanji.character,
                                    fontFamily = FontFamily.Serif,
                                    fontSize = 40.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = editorial.headwordRed
                                )
                                Column {
                                    Text(
                                        text = selectedKanji.frenchMeaning,
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = "[${selectedKanji.romaji}] • ${selectedKanji.jlptLevel}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = editorial.romajiAmber,
                                        fontWeight = FontWeight.Medium
                                    )
                                }
                            }

                            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                IconButton(
                                    onClick = { onSpeakKanji(selectedKanji) },
                                    modifier = Modifier.minimumInteractiveComponentSize()
                                ) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                                        contentDescription = "Écouter la lecture du kanji",
                                        tint = if (audioState.speakingId == "kanji_${selectedKanji.character}") {
                                            editorial.headwordRed
                                        } else {
                                            MaterialTheme.colorScheme.primary
                                        }
                                    )
                                }
                                OutlinedButton(
                                    onClick = { onOpenRelatedEntry(selectedKanji.relatedEntryId) },
                                    modifier = Modifier.height(42.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.AutoStories,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.size(4.dp))
                                    Text("Fiche", fontSize = 12.sp)
                                }
                            }
                        }
                    }
                }

                // Step-by-step animated stroke order player
                item {
                    KanjiStrokeOrderPlayer(kanji = selectedKanji)
                }

                // Interactive Calligraphy Writing Pad
                item {
                    InteractiveCalligraphyPad(kanji = selectedKanji)
                }

                // Pictograph origin reminder below the canvas
                item {
                    PictographEvolutionCard(kanji = selectedKanji)
                }
            }

            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}
