package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.rounded.Brush
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Draw
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.audio.AudioPlaybackState
import com.example.data.model.ContextualExample
import com.example.data.model.DictionaryEntry
import com.example.data.model.KanjiDetail
import com.example.ui.components.AudioActionRow
import com.example.ui.components.OfflineModeBadge
import com.example.ui.components.PictographEvolutionCard
import com.example.ui.components.ThematicIllustrationArt
import com.example.ui.components.rememberLarousseRichText
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.LocalEditorialColors

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun EntryDetailScreen(
    entry: DictionaryEntry,
    relatedKanji: List<KanjiDetail>,
    isFavorite: Boolean,
    audioState: AudioPlaybackState,
    onBack: () -> Unit,
    onToggleFavorite: () -> Unit,
    onSpeakEntry: (Boolean) -> Unit,
    onSpeakExample: (ContextualExample, Int, Boolean) -> Unit,
    onDismissAudioBanner: () -> Unit,
    onPracticeKanji: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val editorial = LocalEditorialColors.current
    var selectedKanjiIdx by remember(entry.id) { mutableIntStateOf(0) }
    val activeKanji = relatedKanji.getOrNull(selectedKanjiIdx)

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = entry.kanji,
                            fontFamily = FontFamily.Serif,
                            fontWeight = FontWeight.Bold,
                            color = editorial.headwordRed
                        )
                        OfflineModeBadge()
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("detail_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = "Retour au dictionnaire"
                        )
                    }
                },
                actions = {
                    IconButton(
                        onClick = onToggleFavorite,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("detail_favorite_button")
                    ) {
                        Icon(
                            imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                            contentDescription = if (isFavorite) "Retirer des favoris" else "Ajouter aux favoris",
                            tint = if (isFavorite) editorial.headwordRed else MaterialTheme.colorScheme.onSurface
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter
        ) {
            LazyColumn(
                modifier = Modifier
                    .widthIn(max = 740.dp)
                    .fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Offline TTS Helper Banner if active
                item {
                    AnimatedVisibility(visible = !audioState.fallbackBannerMessage.isNullOrBlank()) {
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(14.dp),
                            color = editorial.highlightBg,
                            border = BorderStroke(1.dp, editorial.romajiAmber.copy(alpha = 0.45f))
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Info,
                                    contentDescription = null,
                                    tint = editorial.romajiAmber
                                )
                                Text(
                                    text = audioState.fallbackBannerMessage.orEmpty(),
                                    style = MaterialTheme.typography.bodySmall,
                                    modifier = Modifier.weight(1f)
                                )
                                IconButton(onClick = onDismissAudioBanner) {
                                    Icon(Icons.Rounded.Close, contentDescription = "Fermer l'avis")
                                }
                            }
                        }
                    }
                }

                // 1. En-tête lexicographique Larousse
                item {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(22.dp),
                        color = editorial.paperCard,
                        border = BorderStroke(1.dp, editorial.paperBorder),
                        shadowElevation = 2.dp
                    ) {
                        Column(modifier = Modifier.padding(20.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.Top
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    // Kana reading above Kanji (Furigana style)
                                    Text(
                                        text = entry.kana,
                                        fontFamily = FontFamily.SansSerif,
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = editorial.grammarTeal
                                    )
                                    Text(
                                        text = entry.kanji,
                                        fontFamily = FontFamily.Serif,
                                        fontSize = 44.sp,
                                        lineHeight = 52.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = "[${entry.romaji}]",
                                        fontFamily = JetBrainsMonoFamily,
                                        fontSize = 15.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = editorial.romajiAmber
                                    )
                                }

                                // Bespoke thematic vector plate
                                ThematicIllustrationArt(
                                    illustrationType = entry.illustrationType,
                                    modifier = Modifier.size(84.dp)
                                )
                            }

                            Spacer(modifier = Modifier.height(12.dp))

                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = editorial.grammarTeal.copy(alpha = 0.14f)
                                ) {
                                    Text(
                                        text = entry.partOfSpeech,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                        style = MaterialTheme.typography.labelMedium,
                                        color = editorial.grammarTeal,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = editorial.kanjiPlum.copy(alpha = 0.14f)
                                ) {
                                    Text(
                                        text = "JLPT ${entry.jlptLevel}",
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                        style = MaterialTheme.typography.labelMedium,
                                        color = editorial.kanjiPlum,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = MaterialTheme.colorScheme.surfaceVariant
                                ) {
                                    Text(
                                        text = entry.category,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(14.dp))
                            HorizontalDivider(color = editorial.paperBorder)
                            Spacer(modifier = Modifier.height(14.dp))

                            Text(
                                text = entry.frenchHeadword,
                                style = MaterialTheme.typography.headlineLarge,
                                color = editorial.headwordRed,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(modifier = Modifier.height(14.dp))

                            AudioActionRow(
                                isSpeaking = audioState.speakingId == "entry_${entry.id}",
                                isSlow = audioState.isSlow,
                                activeSyllable = if (audioState.speakingId == "entry_${entry.id}") audioState.activeSyllable else null,
                                onPlayNormal = { onSpeakEntry(false) },
                                onPlaySlow = { onSpeakEntry(true) }
                            )
                        }
                    }
                }

                // 2. Définitions structurées type Larousse
                item {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        color = editorial.paperCard,
                        border = BorderStroke(1.dp, editorial.paperBorder)
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            Text(
                                text = "DÉFINITIONS & SENS",
                                style = MaterialTheme.typography.labelMedium,
                                color = editorial.headwordRed,
                                fontWeight = FontWeight.Bold
                            )

                            entry.senses.forEachIndexed { idx, sense ->
                                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Row(
                                        verticalAlignment = Alignment.Top,
                                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .padding(top = 2.dp)
                                                .size(24.dp)
                                                .clip(CircleShape)
                                                .background(editorial.headwordRed),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text(
                                                text = "${sense.number}",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = Color.White,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }

                                        Column(modifier = Modifier.weight(1f)) {
                                            Row(
                                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                                verticalAlignment = Alignment.CenterVertically
                                            ) {
                                                if (sense.registerTag.isNotBlank()) {
                                                    Text(
                                                        text = sense.registerTag,
                                                        style = MaterialTheme.typography.bodySmall,
                                                        fontStyle = FontStyle.Italic,
                                                        color = editorial.kanjiPlum,
                                                        fontWeight = FontWeight.SemiBold
                                                    )
                                                }
                                                if (sense.grammarNote.isNotBlank()) {
                                                    Surface(
                                                        shape = RoundedCornerShape(4.dp),
                                                        color = editorial.grammarTeal.copy(alpha = 0.12f)
                                                    ) {
                                                        Text(
                                                            text = sense.grammarNote,
                                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 1.dp),
                                                            style = MaterialTheme.typography.labelSmall,
                                                            color = editorial.grammarTeal
                                                        )
                                                    }
                                                }
                                            }

                                            Spacer(modifier = Modifier.height(4.dp))
                                            Text(
                                                text = rememberLarousseRichText(sense.definitionRichText),
                                                style = MaterialTheme.typography.bodyLarge,
                                                color = MaterialTheme.colorScheme.onSurface
                                            )

                                            if (sense.synonyms.isNotEmpty()) {
                                                Spacer(modifier = Modifier.height(6.dp))
                                                Text(
                                                    text = "Syn. : ${sense.synonyms.joinToString(" • ")}",
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = editorial.grammarTeal,
                                                    fontWeight = FontWeight.SemiBold
                                                )
                                            }
                                            if (sense.antonyms.isNotEmpty()) {
                                                Text(
                                                    text = "Contr. : ${sense.antonyms.joinToString(" • ")}",
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = editorial.headwordRed,
                                                    fontWeight = FontWeight.SemiBold
                                                )
                                            }
                                        }
                                    }

                                    if (idx < entry.senses.lastIndex) {
                                        HorizontalDivider(
                                            modifier = Modifier.padding(top = 6.dp),
                                            color = editorial.paperBorder.copy(alpha = 0.6f)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // 3. Exemples en contexte avec audio
                item {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        color = editorial.paperCard,
                        border = BorderStroke(1.dp, editorial.paperBorder)
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Text(
                                text = "EXEMPLES EN CONTEXTE",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )

                            entry.examples.forEachIndexed { idx, ex ->
                                val isExSpeaking = audioState.speakingId == "ex_$idx"
                                Surface(
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(14.dp),
                                    color = MaterialTheme.colorScheme.surface,
                                    border = BorderStroke(1.dp, editorial.paperBorder)
                                ) {
                                    Column(modifier = Modifier.padding(14.dp)) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.Top
                                        ) {
                                            Column(modifier = Modifier.weight(1f)) {
                                                Text(
                                                    text = ex.japanese,
                                                    fontFamily = FontFamily.Serif,
                                                    fontSize = 18.sp,
                                                    fontWeight = FontWeight.Bold,
                                                    color = MaterialTheme.colorScheme.onSurface
                                                )
                                                Spacer(modifier = Modifier.height(2.dp))
                                                Text(
                                                    text = ex.kana,
                                                    fontFamily = FontFamily.SansSerif,
                                                    fontSize = 13.sp,
                                                    color = editorial.grammarTeal
                                                )
                                                Text(
                                                    text = ex.romaji,
                                                    fontFamily = JetBrainsMonoFamily,
                                                    fontSize = 12.sp,
                                                    color = editorial.romajiAmber
                                                )
                                            }
                                            IconButton(
                                                onClick = { onSpeakExample(ex, idx, false) },
                                                modifier = Modifier
                                                    .minimumInteractiveComponentSize()
                                                    .testTag("example_audio_$idx")
                                            ) {
                                                Icon(
                                                    imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                                                    contentDescription = "Écouter l'exemple",
                                                    tint = if (isExSpeaking) editorial.headwordRed else MaterialTheme.colorScheme.primary
                                                )
                                            }
                                        }
                                        Spacer(modifier = Modifier.height(6.dp))
                                        Text(
                                            text = rememberLarousseRichText(ex.frenchRichText),
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // 4. Origine pictographique & Décomposition des Kanji
                if (relatedKanji.isNotEmpty()) {
                    item {
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(20.dp),
                            color = editorial.paperCard,
                            border = BorderStroke(1.dp, editorial.paperBorder)
                        ) {
                            Column(
                                modifier = Modifier.padding(18.dp),
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "ANATOMIE & ORIGINE PICTOGRAPHIQUE",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = editorial.kanjiPlum,
                                        fontWeight = FontWeight.Bold
                                    )
                                }

                                if (relatedKanji.size > 1) {
                                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        items(relatedKanji.indices.toList()) { idx ->
                                            val k = relatedKanji[idx]
                                            val selected = idx == selectedKanjiIdx
                                            Surface(
                                                modifier = Modifier
                                                    .clip(RoundedCornerShape(12.dp))
                                                    .clickable { selectedKanjiIdx = idx },
                                                shape = RoundedCornerShape(12.dp),
                                                color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface,
                                                border = BorderStroke(1.dp, editorial.paperBorder)
                                            ) {
                                                Text(
                                                    text = "${k.character} • ${k.frenchMeaning.substringBefore(",")}",
                                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                                    style = MaterialTheme.typography.labelLarge,
                                                    color = if (selected) Color.White else MaterialTheme.colorScheme.onSurface
                                                )
                                            }
                                        }
                                    }
                                }

                                if (activeKanji != null) {
                                    // Kanji stats bar
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .size(64.dp)
                                                .clip(RoundedCornerShape(14.dp))
                                                .background(MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f))
                                                .border(1.dp, editorial.paperBorder, RoundedCornerShape(14.dp)),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text(
                                                text = activeKanji.character,
                                                fontFamily = FontFamily.Serif,
                                                fontSize = 36.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = MaterialTheme.colorScheme.primary
                                            )
                                        }
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = activeKanji.frenchMeaning,
                                                style = MaterialTheme.typography.titleMedium,
                                                fontWeight = FontWeight.Bold
                                            )
                                            Text(
                                                text = "On : ${activeKanji.onYomi}  |  Kun : ${activeKanji.kunYomi}",
                                                style = MaterialTheme.typography.bodySmall,
                                                color = editorial.grammarTeal,
                                                fontWeight = FontWeight.SemiBold
                                            )
                                            Text(
                                                text = "Radical : ${activeKanji.radical} (${activeKanji.radicalNameFr}) • ${activeKanji.strokeCount} traits",
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                    }

                                    PictographEvolutionCard(kanji = activeKanji)

                                    Button(
                                        onClick = { onPracticeKanji(activeKanji.character) },
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(48.dp)
                                            .testTag("practice_kanji_from_detail"),
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = MaterialTheme.colorScheme.primary
                                        ),
                                        shape = RoundedCornerShape(14.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.Draw,
                                            contentDescription = null,
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Spacer(modifier = Modifier.size(8.dp))
                                        Text("Pratiquer l'écriture du kanji « ${activeKanji.character} »")
                                    }
                                }
                            }
                        }
                    }
                }

                // 5. Note culturelle Larousse & Planche encyclopédique
                item {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        color = editorial.paperCard,
                        border = BorderStroke(1.dp, editorial.paperBorder)
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Brush,
                                    contentDescription = null,
                                    tint = editorial.grammarTeal,
                                    modifier = Modifier.size(18.dp)
                                )
                                Text(
                                    text = "NOTE CULTURELLE & ÉTYMOLOGIE",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = editorial.grammarTeal,
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            Text(
                                text = rememberLarousseRichText(entry.etymologyNote),
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onSurface
                            )

                            Image(
                                painter = painterResource(id = R.drawable.img_pictograph_plate),
                                contentDescription = "Planche encyclopédique des pictogrammes japonais",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(140.dp)
                                    .clip(RoundedCornerShape(14.dp))
                                    .border(1.dp, editorial.paperBorder, RoundedCornerShape(14.dp))
                            )
                        }
                    }
                }

                item { Spacer(modifier = Modifier.height(20.dp)) }
            }
        }
    }
}
