package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.OfflinePin
import androidx.compose.material.icons.rounded.SlowMotionVideo
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.DictionaryEntry
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.LocalEditorialColors

@Composable
fun rememberLarousseRichText(
    raw: String,
    boldColor: Color = MaterialTheme.colorScheme.onSurface,
    keywordColor: Color = LocalEditorialColors.current.headwordRed,
    highlightBg: Color = LocalEditorialColors.current.highlightBg
): AnnotatedString {
    return buildAnnotatedString {
        var i = 0
        while (i < raw.length) {
            when {
                raw.startsWith("**", i) -> {
                    val end = raw.indexOf("**", i + 2)
                    if (end != -1) {
                        pushStyle(
                            SpanStyle(
                                fontWeight = FontWeight.Bold,
                                color = boldColor
                            )
                        )
                        append(raw.substring(i + 2, end))
                        pop()
                        i = end + 2
                    } else {
                        append(raw[i])
                        i++
                    }
                }
                raw.startsWith("{{", i) -> {
                    val end = raw.indexOf("}}", i + 2)
                    if (end != -1) {
                        pushStyle(
                            SpanStyle(
                                fontWeight = FontWeight.Bold,
                                color = keywordColor,
                                background = highlightBg.copy(alpha = 0.55f)
                            )
                        )
                        append(raw.substring(i + 2, end))
                        pop()
                        i = end + 2
                    } else {
                        append(raw[i])
                        i++
                    }
                }
                raw.startsWith("*", i) -> {
                    val end = raw.indexOf("*", i + 1)
                    if (end != -1) {
                        pushStyle(SpanStyle(fontStyle = FontStyle.Italic))
                        append(raw.substring(i + 1, end))
                        pop()
                        i = end + 1
                    } else {
                        append(raw[i])
                        i++
                    }
                }
                else -> {
                    append(raw[i])
                    i++
                }
            }
        }
    }
}

@Composable
fun OfflineModeBadge(modifier: Modifier = Modifier) {
    val editorial = LocalEditorialColors.current
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(50),
        color = editorial.offlineGreen.copy(alpha = 0.12f),
        border = BorderStroke(1.dp, editorial.offlineGreen.copy(alpha = 0.35f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Icon(
                imageVector = Icons.Rounded.OfflinePin,
                contentDescription = "Mode hors ligne actif",
                tint = editorial.offlineGreen,
                modifier = Modifier.size(15.dp)
            )
            Text(
                text = "100% Hors ligne • Local",
                style = MaterialTheme.typography.labelSmall,
                color = editorial.offlineGreen,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Composable
fun AudioActionRow(
    isSpeaking: Boolean,
    isSlow: Boolean,
    activeSyllable: String?,
    onPlayNormal: () -> Unit,
    onPlaySlow: () -> Unit,
    modifier: Modifier = Modifier
) {
    val editorial = LocalEditorialColors.current
    val infiniteTransition = rememberInfiniteTransition(label = "audioPulse")
    val pulse by infiniteTransition.animateFloat(
        initialValue = 0.85f,
        targetValue = 1.15f,
        animationSpec = infiniteRepeatable(
            animation = tween(420),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulseScale"
    )

    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                modifier = Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .minimumInteractiveComponentSize()
                    .clickable(onClick = onPlayNormal)
                    .testTag("audio_normal_button"),
                shape = RoundedCornerShape(12.dp),
                color = if (isSpeaking && !isSlow) editorial.headwordRed else MaterialTheme.colorScheme.primaryContainer,
                border = BorderStroke(
                    1.dp,
                    if (isSpeaking && !isSlow) editorial.headwordRed else MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)
                )
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = if (isSpeaking && !isSlow) Icons.Rounded.GraphicEq else Icons.AutoMirrored.Rounded.VolumeUp,
                        contentDescription = "Écouter la prononciation",
                        tint = if (isSpeaking && !isSlow) Color.White else MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size((18 * if (isSpeaking && !isSlow) pulse else 1f).dp)
                    )
                    Text(
                        text = if (isSpeaking && !isSlow) "Lecture…" else "Écouter",
                        style = MaterialTheme.typography.labelLarge,
                        color = if (isSpeaking && !isSlow) Color.White else MaterialTheme.colorScheme.primary
                    )
                }
            }

            Surface(
                modifier = Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .minimumInteractiveComponentSize()
                    .clickable(onClick = onPlaySlow)
                    .testTag("audio_slow_button"),
                shape = RoundedCornerShape(12.dp),
                color = if (isSpeaking && isSlow) editorial.romajiAmber else MaterialTheme.colorScheme.surfaceVariant,
                border = BorderStroke(
                    1.dp,
                    if (isSpeaking && isSlow) editorial.romajiAmber else editorial.paperBorder
                )
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.SlowMotionVideo,
                        contentDescription = "Écouter lentement",
                        tint = if (isSpeaking && isSlow) Color.White else editorial.romajiAmber,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = "0.65× Lent",
                        style = MaterialTheme.typography.labelLarge,
                        color = if (isSpeaking && isSlow) Color.White else MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }

        AnimatedVisibility(visible = isSpeaking && !activeSyllable.isNullOrBlank()) {
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = editorial.highlightBg,
                border = BorderStroke(1.dp, editorial.romajiAmber.copy(alpha = 0.4f))
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Syllabe :",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = activeSyllable.orEmpty(),
                        fontFamily = FontFamily.SansSerif,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = editorial.headwordRed
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun LarousseEntryCard(
    entry: DictionaryEntry,
    isFavorite: Boolean,
    isSpeaking: Boolean,
    onClick: () -> Unit,
    onToggleFavorite: () -> Unit,
    onSpeak: () -> Unit,
    modifier: Modifier = Modifier
) {
    val editorial = LocalEditorialColors.current
    val firstSense = entry.senses.firstOrNull()

    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("entry_card_${entry.id}")
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = editorial.paperCard),
        border = BorderStroke(1.dp, editorial.paperBorder),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    modifier = Modifier.weight(1f),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(56.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f))
                            .border(
                                1.dp,
                                MaterialTheme.colorScheme.primary.copy(alpha = 0.2f),
                                RoundedCornerShape(14.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = entry.kanji.take(2),
                            fontFamily = FontFamily.Serif,
                            fontSize = if (entry.kanji.length > 1) 20.sp else 26.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }

                    Column(modifier = Modifier.weight(1f)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = entry.kanji,
                                fontFamily = FontFamily.Serif,
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                color = editorial.headwordRed
                            )
                            Text(
                                text = entry.kana,
                                fontFamily = FontFamily.SansSerif,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Medium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "[${entry.romaji}]",
                            fontFamily = JetBrainsMonoFamily,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium,
                            color = editorial.romajiAmber
                        )
                    }
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = onSpeak,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("card_speak_${entry.id}")
                    ) {
                        Icon(
                            imageVector = if (isSpeaking) Icons.Rounded.GraphicEq else Icons.AutoMirrored.Rounded.VolumeUp,
                            contentDescription = "Écouter ${entry.kanji}",
                            tint = if (isSpeaking) editorial.headwordRed else MaterialTheme.colorScheme.primary
                        )
                    }
                    IconButton(
                        onClick = onToggleFavorite,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("card_fav_${entry.id}")
                    ) {
                        Icon(
                            imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                            contentDescription = if (isFavorite) "Retirer des favoris" else "Ajouter aux favoris",
                            tint = if (isFavorite) editorial.headwordRed else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Larousse-style headword + POS + JLPT tags
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = editorial.grammarTeal.copy(alpha = 0.12f)
                ) {
                    Text(
                        text = entry.partOfSpeech,
                        modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp),
                        style = MaterialTheme.typography.labelSmall,
                        color = editorial.grammarTeal,
                        fontWeight = FontWeight.Bold
                    )
                }
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = editorial.kanjiPlum.copy(alpha = 0.12f)
                ) {
                    Text(
                        text = "JLPT ${entry.jlptLevel}",
                        modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp),
                        style = MaterialTheme.typography.labelSmall,
                        color = editorial.kanjiPlum,
                        fontWeight = FontWeight.Bold
                    )
                }
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant
                ) {
                    Text(
                        text = entry.category,
                        modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = entry.frenchHeadword,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )

            if (firstSense != null) {
                Spacer(modifier = Modifier.height(4.dp))
                val richDef = rememberLarousseRichText(
                    raw = "1. ${firstSense.definitionRichText}"
                )
                Text(
                    text = richDef,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}
