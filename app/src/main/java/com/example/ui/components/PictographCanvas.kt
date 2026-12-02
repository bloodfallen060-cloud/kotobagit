package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.KanjiDetail
import com.example.ui.theme.LocalEditorialColors

/**
 * Renders the 4-stage historical pictographic evolution of a Kanji:
 * 1. Oracle bone engraving (Kokotsubun)
 * 2. Bronze seal / script (Kinbun)
 * 3. Small seal script (Tensho)
 * 4. Modern Kaisho Kanji
 */
@Composable
fun PictographEvolutionCard(
    kanji: KanjiDetail,
    modifier: Modifier = Modifier
) {
    val editorial = LocalEditorialColors.current
    val stages = if (kanji.evolutionStages.size >= 4) {
        kanji.evolutionStages
    } else {
        listOf("Gravure antique", "Bronze", "Sceau", "Kanji moderne")
    }
    val eraLabels = listOf("I. Os (~1200 av. J.-C.)", "II. Bronze", "III. Sceau", "IV. Moderne")

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, editorial.paperBorder)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Text(
                text = "ÉVOLUTION PICTOGRAPHIQUE DU KANJI",
                style = MaterialTheme.typography.labelSmall,
                color = editorial.kanjiPlum,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                for (stageIndex in 0..3) {
                    Column(
                        modifier = Modifier.weight(1f),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(
                            modifier = Modifier
                                .size(62.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(
                                    if (stageIndex == 3) editorial.headwordRed.copy(alpha = 0.08f)
                                    else editorial.paperCard
                                )
                                .border(
                                    1.dp,
                                    if (stageIndex == 3) editorial.headwordRed.copy(alpha = 0.4f)
                                    else editorial.paperBorder,
                                    RoundedCornerShape(12.dp)
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            if (stageIndex < 3) {
                                val inkColor = when (stageIndex) {
                                    0 -> editorial.romajiAmber
                                    1 -> editorial.grammarTeal
                                    else -> MaterialTheme.colorScheme.primary
                                }
                                Canvas(modifier = Modifier.fillMaxSize().padding(8.dp)) {
                                    drawPictographStage(
                                        type = kanji.pictographType,
                                        stage = stageIndex,
                                        ink = inkColor
                                    )
                                }
                            } else {
                                Text(
                                    text = kanji.character,
                                    fontFamily = FontFamily.Serif,
                                    fontSize = 32.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = editorial.headwordRed
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(5.dp))
                        Text(
                            text = eraLabels[stageIndex],
                            style = MaterialTheme.typography.labelSmall,
                            fontSize = 9.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center,
                            maxLines = 1
                        )
                        Text(
                            text = stages[stageIndex],
                            style = MaterialTheme.typography.bodySmall,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Medium,
                            color = MaterialTheme.colorScheme.onSurface,
                            textAlign = TextAlign.Center,
                            maxLines = 2,
                            lineHeight = 12.sp
                        )
                    }

                    if (stageIndex < 3) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.55f),
                            modifier = Modifier
                                .padding(bottom = 26.dp)
                                .size(14.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = kanji.pictographSummary,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
fun ThematicIllustrationArt(
    illustrationType: String,
    modifier: Modifier = Modifier
) {
    val editorial = LocalEditorialColors.current
    val primary = MaterialTheme.colorScheme.primary
    val accent = editorial.headwordRed
    val teal = editorial.grammarTeal
    val amber = editorial.romajiAmber

    Canvas(modifier = modifier) {
        // Subtle editorial circular plate
        drawCircle(
            color = primary.copy(alpha = 0.08f),
            radius = size.minDimension * 0.45f
        )
        drawCircle(
            color = editorial.paperBorder,
            radius = size.minDimension * 0.45f,
            style = Stroke(width = 2.dp.toPx())
        )
        drawPictographStage(
            type = illustrationType,
            stage = 0,
            ink = when (illustrationType) {
                "sun", "fire", "heart", "flower" -> accent
                "water", "river", "tree", "forest", "bamboo" -> teal
                "moon", "gold", "food" -> amber
                else -> primary
            }
        )
    }
}

private fun DrawScope.drawPictographStage(
    type: String,
    stage: Int,
    ink: Color
) {
    val w = size.width
    val h = size.height
    val strokeWidth = when (stage) {
        0 -> 2.8.dp.toPx()
        1 -> 3.2.dp.toPx()
        else -> 3.0.dp.toPx()
    }
    val strokeStyle = Stroke(width = strokeWidth, cap = StrokeCap.Round, join = StrokeJoin.Round)

    when (type) {
        "mountain" -> {
            val p = Path().apply {
                if (stage == 0) {
                    moveTo(w * 0.10f, h * 0.80f)
                    lineTo(w * 0.25f, h * 0.44f)
                    lineTo(w * 0.38f, h * 0.72f)
                    lineTo(w * 0.50f, h * 0.18f)
                    lineTo(w * 0.64f, h * 0.72f)
                    lineTo(w * 0.76f, h * 0.42f)
                    lineTo(w * 0.90f, h * 0.80f)
                    close()
                } else if (stage == 1) {
                    moveTo(w * 0.16f, h * 0.80f)
                    lineTo(w * 0.26f, h * 0.42f)
                    lineTo(w * 0.36f, h * 0.80f)
                    moveTo(w * 0.50f, h * 0.18f)
                    lineTo(w * 0.50f, h * 0.80f)
                    moveTo(w * 0.66f, h * 0.80f)
                    lineTo(w * 0.76f, h * 0.40f)
                    lineTo(w * 0.86f, h * 0.80f)
                    moveTo(w * 0.16f, h * 0.80f)
                    lineTo(w * 0.86f, h * 0.80f)
                } else {
                    moveTo(w * 0.50f, h * 0.16f)
                    lineTo(w * 0.50f, h * 0.78f)
                    moveTo(w * 0.22f, h * 0.42f)
                    lineTo(w * 0.22f, h * 0.78f)
                    lineTo(w * 0.78f, h * 0.78f)
                    lineTo(w * 0.78f, h * 0.38f)
                }
            }
            drawPath(p, ink, style = strokeStyle)
        }
        "river", "water" -> {
            val waveOffset = if (stage == 0) 0.12f else if (stage == 1) 0.06f else 0.02f
            listOf(0.26f, 0.50f, 0.74f).forEach { x ->
                val p = Path().apply {
                    moveTo(w * x, h * 0.16f)
                    cubicTo(
                        w * (x - waveOffset), h * 0.38f,
                        w * (x + waveOffset), h * 0.62f,
                        w * (x - waveOffset * 0.5f), h * 0.85f
                    )
                }
                drawPath(p, ink, style = strokeStyle)
            }
        }
        "sun" -> {
            if (stage == 0) {
                drawCircle(ink, radius = w * 0.32f, center = Offset(w * 0.5f, h * 0.5f), style = strokeStyle)
                drawCircle(ink, radius = w * 0.06f, center = Offset(w * 0.5f, h * 0.5f))
            } else if (stage == 1) {
                drawRoundRect(
                    ink,
                    topLeft = Offset(w * 0.22f, h * 0.20f),
                    size = Size(w * 0.56f, h * 0.60f),
                    cornerRadius = CornerRadius(w * 0.22f, w * 0.22f),
                    style = strokeStyle
                )
                drawLine(ink, Offset(w * 0.26f, h * 0.50f), Offset(w * 0.74f, h * 0.50f), strokeWidth)
            } else {
                drawRect(ink, topLeft = Offset(w * 0.25f, h * 0.18f), size = Size(w * 0.50f, h * 0.64f), style = strokeStyle)
                drawLine(ink, Offset(w * 0.25f, h * 0.50f), Offset(w * 0.75f, h * 0.50f), strokeWidth)
            }
        }
        "moon" -> {
            val p = Path().apply {
                if (stage < 2) {
                    moveTo(w * 0.62f, h * 0.15f)
                    cubicTo(w * 0.20f, h * 0.28f, w * 0.20f, h * 0.72f, w * 0.62f, h * 0.85f)
                    cubicTo(w * 0.44f, h * 0.68f, w * 0.44f, h * 0.32f, w * 0.62f, h * 0.15f)
                } else {
                    moveTo(w * 0.32f, h * 0.18f)
                    lineTo(w * 0.32f, h * 0.60f)
                    lineTo(w * 0.22f, h * 0.84f)
                    moveTo(w * 0.32f, h * 0.18f)
                    lineTo(w * 0.70f, h * 0.18f)
                    lineTo(w * 0.70f, h * 0.84f)
                    moveTo(w * 0.32f, h * 0.44f)
                    lineTo(w * 0.70f, h * 0.44f)
                }
            }
            drawPath(p, ink, style = strokeStyle)
        }
        "tree", "forest", "bamboo", "book" -> {
            val p = Path().apply {
                moveTo(w * 0.50f, h * 0.15f)
                lineTo(w * 0.50f, h * 0.85f)
                if (stage == 0) {
                    moveTo(w * 0.50f, h * 0.35f)
                    cubicTo(w * 0.34f, h * 0.32f, w * 0.22f, h * 0.22f, w * 0.18f, h * 0.16f)
                    moveTo(w * 0.50f, h * 0.35f)
                    cubicTo(w * 0.66f, h * 0.32f, w * 0.78f, h * 0.22f, w * 0.82f, h * 0.16f)
                    moveTo(w * 0.50f, h * 0.62f)
                    cubicTo(w * 0.34f, h * 0.66f, w * 0.22f, h * 0.76f, w * 0.18f, h * 0.84f)
                    moveTo(w * 0.50f, h * 0.62f)
                    cubicTo(w * 0.66f, h * 0.66f, w * 0.78f, h * 0.76f, w * 0.82f, h * 0.84f)
                } else {
                    moveTo(w * 0.18f, h * 0.38f)
                    lineTo(w * 0.82f, h * 0.38f)
                    moveTo(w * 0.50f, h * 0.38f)
                    lineTo(w * 0.20f, h * 0.78f)
                    moveTo(w * 0.50f, h * 0.38f)
                    lineTo(w * 0.80f, h * 0.78f)
                }
            }
            drawPath(p, ink, style = strokeStyle)
            if (type == "book") {
                drawLine(ink, Offset(w * 0.30f, h * 0.68f), Offset(w * 0.70f, h * 0.68f), strokeWidth)
            }
        }
        "fire" -> {
            val p = Path().apply {
                moveTo(w * 0.50f, h * 0.14f)
                cubicTo(w * 0.32f, h * 0.40f, w * 0.24f, h * 0.64f, w * 0.20f, h * 0.82f)
                moveTo(w * 0.50f, h * 0.14f)
                cubicTo(w * 0.68f, h * 0.40f, w * 0.76f, h * 0.64f, w * 0.80f, h * 0.82f)
                moveTo(w * 0.24f, h * 0.32f)
                lineTo(w * 0.32f, h * 0.50f)
                moveTo(w * 0.76f, h * 0.32f)
                lineTo(w * 0.68f, h * 0.50f)
            }
            drawPath(p, ink, style = strokeStyle)
        }
        "heart" -> {
            val p = Path().apply {
                if (stage == 0) {
                    moveTo(w * 0.50f, h * 0.80f)
                    cubicTo(w * 0.14f, h * 0.56f, w * 0.18f, h * 0.22f, w * 0.50f, h * 0.36f)
                    cubicTo(w * 0.82f, h * 0.22f, w * 0.86f, h * 0.56f, w * 0.50f, h * 0.80f)
                } else {
                    moveTo(w * 0.22f, h * 0.55f)
                    lineTo(w * 0.16f, h * 0.70f)
                    moveTo(w * 0.34f, h * 0.44f)
                    cubicTo(w * 0.36f, h * 0.78f, w * 0.66f, h * 0.78f, w * 0.74f, h * 0.64f)
                    moveTo(w * 0.50f, h * 0.26f)
                    lineTo(w * 0.56f, h * 0.44f)
                    moveTo(w * 0.80f, h * 0.42f)
                    lineTo(w * 0.86f, h * 0.58f)
                }
            }
            drawPath(p, ink, style = strokeStyle)
        }
        "flower" -> {
            val cx = w * 0.5f
            val cy = h * 0.42f
            val r = w * 0.14f
            for (angle in listOf(0, 72, 144, 216, 288)) {
                val rad = Math.toRadians(angle.toDouble())
                val px = cx + (r * 1.4f * kotlin.math.cos(rad)).toFloat()
                val py = cy + (r * 1.4f * kotlin.math.sin(rad)).toFloat()
                drawCircle(ink, radius = r * 0.72f, center = Offset(px, py), style = strokeStyle)
            }
            drawLine(ink, Offset(cx, cy + r * 1.6f), Offset(cx, h * 0.86f), strokeWidth)
        }
        "rain", "cloud" -> {
            val p = Path().apply {
                moveTo(w * 0.22f, h * 0.22f)
                lineTo(w * 0.78f, h * 0.22f)
                moveTo(w * 0.20f, h * 0.36f)
                lineTo(w * 0.80f, h * 0.36f)
                moveTo(w * 0.50f, h * 0.22f)
                lineTo(w * 0.50f, h * 0.80f)
            }
            drawPath(p, ink, style = strokeStyle)
            listOf(0.30f to 0.52f, 0.30f to 0.70f, 0.70f to 0.52f, 0.70f to 0.70f).forEach { (dx, dy) ->
                drawLine(ink, Offset(w * dx, h * dy), Offset(w * (dx + 0.06f), h * (dy + 0.08f)), strokeWidth)
            }
        }
        "field" -> {
            drawRect(ink, topLeft = Offset(w * 0.20f, h * 0.20f), size = Size(w * 0.60f, h * 0.60f), style = strokeStyle)
            drawLine(ink, Offset(w * 0.50f, h * 0.20f), Offset(w * 0.50f, h * 0.80f), strokeWidth)
            drawLine(ink, Offset(w * 0.20f, h * 0.50f), Offset(w * 0.80f, h * 0.50f), strokeWidth)
        }
        "eye" -> {
            if (stage == 0) {
                val p = Path().apply {
                    moveTo(w * 0.14f, h * 0.50f)
                    cubicTo(w * 0.34f, h * 0.24f, w * 0.66f, h * 0.24f, w * 0.86f, h * 0.50f)
                    cubicTo(w * 0.66f, h * 0.76f, w * 0.34f, h * 0.76f, w * 0.14f, h * 0.50f)
                }
                drawPath(p, ink, style = strokeStyle)
                drawCircle(ink, radius = w * 0.10f, center = Offset(w * 0.50f, h * 0.50f))
            } else {
                drawRect(ink, topLeft = Offset(w * 0.30f, h * 0.18f), size = Size(w * 0.40f, h * 0.64f), style = strokeStyle)
                drawLine(ink, Offset(w * 0.30f, h * 0.40f), Offset(w * 0.70f, h * 0.40f), strokeWidth)
                drawLine(ink, Offset(w * 0.30f, h * 0.60f), Offset(w * 0.70f, h * 0.60f), strokeWidth)
            }
        }
        "gate" -> {
            drawLine(ink, Offset(w * 0.20f, h * 0.20f), Offset(w * 0.20f, h * 0.84f), strokeWidth)
            drawLine(ink, Offset(w * 0.80f, h * 0.20f), Offset(w * 0.80f, h * 0.84f), strokeWidth)
            drawLine(ink, Offset(w * 0.14f, h * 0.26f), Offset(w * 0.86f, h * 0.26f), strokeWidth)
            drawRect(ink, topLeft = Offset(w * 0.20f, h * 0.26f), size = Size(w * 0.24f, h * 0.24f), style = strokeStyle)
            drawRect(ink, topLeft = Offset(w * 0.56f, h * 0.26f), size = Size(w * 0.24f, h * 0.24f), style = strokeStyle)
        }
        "wheel" -> {
            drawCircle(ink, radius = w * 0.28f, center = Offset(w * 0.5f, h * 0.5f), style = strokeStyle)
            drawLine(ink, Offset(w * 0.5f, h * 0.14f), Offset(w * 0.5f, h * 0.86f), strokeWidth)
            drawLine(ink, Offset(w * 0.18f, h * 0.5f), Offset(w * 0.82f, h * 0.5f), strokeWidth)
        }
        "fish" -> {
            val p = Path().apply {
                moveTo(w * 0.50f, h * 0.16f)
                cubicTo(w * 0.24f, h * 0.34f, w * 0.24f, h * 0.60f, w * 0.50f, h * 0.72f)
                cubicTo(w * 0.76f, h * 0.60f, w * 0.76f, h * 0.34f, w * 0.50f, h * 0.16f)
                moveTo(w * 0.50f, h * 0.72f)
                lineTo(w * 0.28f, h * 0.86f)
                moveTo(w * 0.50f, h * 0.72f)
                lineTo(w * 0.72f, h * 0.86f)
            }
            drawPath(p, ink, style = strokeStyle)
        }
        else -> {
            // Person / Path / Speech / Food / Mouth / Earth / Gold clean pictograph
            val p = Path().apply {
                moveTo(w * 0.50f, h * 0.16f)
                lineTo(w * 0.24f, h * 0.82f)
                moveTo(w * 0.44f, h * 0.46f)
                lineTo(w * 0.78f, h * 0.82f)
                if (type == "earth" || type == "gold" || type == "food") {
                    moveTo(w * 0.20f, h * 0.82f)
                    lineTo(w * 0.80f, h * 0.82f)
                }
            }
            drawPath(p, ink, style = strokeStyle)
        }
    }
}
