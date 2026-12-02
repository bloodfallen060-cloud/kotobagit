package com.example.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Undo
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.GridOn
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Replay
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.KanjiDetail
import com.example.data.model.KanjiStroke
import com.example.ui.theme.LocalEditorialColors

@Composable
fun KanjiStrokeOrderPlayer(
    kanji: KanjiDetail,
    modifier: Modifier = Modifier
) {
    val editorial = LocalEditorialColors.current
    var playTrigger by remember(kanji.character) { mutableIntStateOf(0) }
    var visibleStrokeCount by remember(kanji.character) { mutableIntStateOf(kanji.strokes.size) }
    val progress = remember(kanji.character, playTrigger) { Animatable(0f) }

    LaunchedEffect(kanji.character, playTrigger) {
        if (playTrigger > 0 && kanji.strokes.isNotEmpty()) {
            progress.snapTo(0f)
            progress.animateTo(
                targetValue = kanji.strokes.size.toFloat(),
                animationSpec = tween(
                    durationMillis = kanji.strokes.size * 520,
                    easing = LinearEasing
                )
            )
        } else {
            progress.snapTo(visibleStrokeCount.toFloat())
        }
    }

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        color = editorial.paperCard,
        border = BorderStroke(1.dp, editorial.paperBorder)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "ORDRE DES TRAITS (${kanji.strokeCount} traits)",
                        style = MaterialTheme.typography.labelSmall,
                        color = editorial.grammarTeal,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Clé : ${kanji.radical} (${kanji.radicalNameFr})",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilledTonalIconButton(
                        onClick = {
                            visibleStrokeCount = kanji.strokes.size
                            playTrigger++
                        },
                        modifier = Modifier.testTag("animate_strokes_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.PlayArrow,
                            contentDescription = "Animer l'ordre des traits"
                        )
                    }
                    FilledTonalIconButton(
                        onClick = {
                            playTrigger = 0
                            visibleStrokeCount = if (visibleStrokeCount >= kanji.strokes.size) 1 else visibleStrokeCount + 1
                        },
                        modifier = Modifier.testTag("step_stroke_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Replay,
                            contentDescription = "Trait suivant étape par étape"
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(132.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(MaterialTheme.colorScheme.surface)
                        .border(1.dp, editorial.paperBorder, RoundedCornerShape(14.dp))
                ) {
                    val strokeColor = MaterialTheme.colorScheme.primary
                    val activeColor = editorial.headwordRed
                    val guideColor = editorial.gridLine

                    Canvas(modifier = Modifier.fillMaxSize().padding(6.dp)) {
                        drawGenkouyoushiGrid(guideColor)
                        val currentProg = if (playTrigger > 0) progress.value else visibleStrokeCount.toFloat()

                        // Faint ghost of all strokes
                        kanji.strokes.forEach { stroke ->
                            drawKanjiStrokePath(stroke, guideColor.copy(alpha = 0.35f), 6.dp.toPx(), 1f)
                        }

                        // Drawn / animated strokes
                        kanji.strokes.forEachIndexed { idx, stroke ->
                            val frac = (currentProg - idx).coerceIn(0f, 1f)
                            if (frac > 0f) {
                                val isActive = frac < 1f || (idx == currentProg.toInt() - 1 && playTrigger > 0)
                                drawKanjiStrokePath(
                                    stroke = stroke,
                                    color = if (isActive) activeColor else strokeColor,
                                    widthPx = 7.dp.toPx(),
                                    fraction = frac
                                )
                            }
                        }
                    }
                }

                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = kanji.frenchMeaning,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "On : ${kanji.onYomi}",
                        style = MaterialTheme.typography.bodySmall,
                        color = editorial.headwordRed,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = "Kun : ${kanji.kunYomi}",
                        style = MaterialTheme.typography.bodySmall,
                        color = editorial.grammarTeal,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = "Appuyez sur ▶ pour voir l'ordre du pinceau, ou ↻ pour avancer trait par trait.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
fun InteractiveCalligraphyPad(
    kanji: KanjiDetail,
    modifier: Modifier = Modifier
) {
    val editorial = LocalEditorialColors.current
    val userStrokes = remember(kanji.character) { mutableStateListOf<List<Offset>>() }
    var currentStroke by remember(kanji.character) { mutableStateOf<List<Offset>>(emptyList()) }
    var showGuide by remember { mutableStateOf(true) }
    var showGrid by remember { mutableStateOf(true) }
    var brushWidthDp by remember { mutableStateOf(12f) }

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // Controls toolbar
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(
                    selected = showGuide,
                    onClick = { showGuide = !showGuide },
                    label = { Text("Modèle") },
                    leadingIcon = {
                        Icon(
                            imageVector = if (showGuide) Icons.Rounded.Visibility else Icons.Rounded.VisibilityOff,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                )
                FilterChip(
                    selected = showGrid,
                    onClick = { showGrid = !showGrid },
                    label = { Text("Grille") },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Rounded.GridOn,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                )
            }

            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                listOf("Fin" to 7f, "Moyen" to 12f, "Épais" to 18f).forEach { (label, w) ->
                    FilterChip(
                        selected = brushWidthDp == w,
                        onClick = { brushWidthDp = w },
                        label = { Text(label, fontSize = 11.sp) }
                    )
                }
            }
        }

        // Square Washi Calligraphy Canvas
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1f)
                .clip(RoundedCornerShape(20.dp))
                .background(editorial.paperCard)
                .border(2.dp, editorial.paperBorder, RoundedCornerShape(20.dp))
                .testTag("calligraphy_canvas"),
            contentAlignment = Alignment.Center
        ) {
            if (showGuide) {
                Text(
                    text = kanji.character,
                    fontFamily = FontFamily.Serif,
                    fontSize = 210.sp,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.08f)
                )
            }

            val guideColor = editorial.gridLine
            val brushColor = MaterialTheme.colorScheme.primary

            Canvas(
                modifier = Modifier
                    .fillMaxSize()
                    .pointerInput(kanji.character) {
                        detectDragGestures(
                            onDragStart = { start ->
                                currentStroke = listOf(start)
                            },
                            onDrag = { change, _ ->
                                change.consume()
                                currentStroke = currentStroke + change.position
                            },
                            onDragEnd = {
                                if (currentStroke.isNotEmpty()) {
                                    userStrokes.add(currentStroke)
                                    currentStroke = emptyList()
                                }
                            },
                            onDragCancel = {
                                currentStroke = emptyList()
                            }
                        )
                    }
            ) {
                if (showGrid) {
                    drawGenkouyoushiGrid(guideColor)
                }

                // Draw faint stroke numbers when guide is active
                if (showGuide) {
                    kanji.strokes.forEach { stroke ->
                        drawKanjiStrokePath(stroke, guideColor.copy(alpha = 0.35f), 4.dp.toPx(), 1f)
                    }
                }

                // User strokes with tapered calligraphic feel
                val allDrawn = if (currentStroke.isNotEmpty()) userStrokes + listOf(currentStroke) else userStrokes
                allDrawn.forEach { pts ->
                    if (pts.size == 1) {
                        drawCircle(brushColor, radius = brushWidthDp.dp.toPx() / 2f, center = pts.first())
                    } else if (pts.size > 1) {
                        val path = Path().apply {
                            moveTo(pts.first().x, pts.first().y)
                            for (i in 1 until pts.size) {
                                val prev = pts[i - 1]
                                val curr = pts[i]
                                quadraticTo(
                                    prev.x,
                                    prev.y,
                                    (prev.x + curr.x) / 2f,
                                    (prev.y + curr.y) / 2f
                                )
                            }
                            lineTo(pts.last().x, pts.last().y)
                        }
                        drawPath(
                            path = path,
                            color = brushColor,
                            style = Stroke(
                                width = brushWidthDp.dp.toPx(),
                                cap = StrokeCap.Round,
                                join = StrokeJoin.Round
                            )
                        )
                    }
                }
            }

            // Corner stroke counter badge
            Surface(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(10.dp),
                shape = RoundedCornerShape(50),
                color = MaterialTheme.colorScheme.surface.copy(alpha = 0.92f),
                border = BorderStroke(1.dp, editorial.paperBorder)
            ) {
                Text(
                    text = "Traits tracés : ${userStrokes.size} / ${kanji.strokeCount}",
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                    style = MaterialTheme.typography.labelSmall,
                    color = if (userStrokes.size == kanji.strokeCount) editorial.offlineGreen else MaterialTheme.colorScheme.onSurface
                )
            }
        }

        // Bottom actions: Undo & Clear
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            OutlinedButton(
                onClick = {
                    if (userStrokes.isNotEmpty()) {
                        userStrokes.removeAt(userStrokes.lastIndex)
                    }
                },
                enabled = userStrokes.isNotEmpty(),
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .testTag("undo_stroke_button")
            ) {
                Icon(Icons.AutoMirrored.Rounded.Undo, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.size(6.dp))
                Text("Annuler trait")
            }

            Button(
                onClick = {
                    userStrokes.clear()
                    currentStroke = emptyList()
                },
                enabled = userStrokes.isNotEmpty(),
                colors = ButtonDefaults.buttonColors(containerColor = editorial.headwordRed),
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .testTag("clear_canvas_button")
            ) {
                Icon(Icons.Rounded.DeleteOutline, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.size(6.dp))
                Text("Effacer l'ardoise")
            }
        }
    }
}

private fun DrawScope.drawGenkouyoushiGrid(gridColor: Color) {
    val dash = PathEffect.dashPathEffect(floatArrayOf(10f, 10f), 0f)
    // Center crosshairs
    drawLine(
        color = gridColor.copy(alpha = 0.7f),
        start = Offset(size.width / 2f, 0f),
        end = Offset(size.width / 2f, size.height),
        strokeWidth = 1.dp.toPx(),
        pathEffect = dash
    )
    drawLine(
        color = gridColor.copy(alpha = 0.7f),
        start = Offset(0f, size.height / 2f),
        end = Offset(size.width, size.height / 2f),
        strokeWidth = 1.dp.toPx(),
        pathEffect = dash
    )
    // Diagonals
    drawLine(
        color = gridColor.copy(alpha = 0.35f),
        start = Offset(0f, 0f),
        end = Offset(size.width, size.height),
        strokeWidth = 0.8.dp.toPx(),
        pathEffect = dash
    )
    drawLine(
        color = gridColor.copy(alpha = 0.35f),
        start = Offset(size.width, 0f),
        end = Offset(0f, size.height),
        strokeWidth = 0.8.dp.toPx(),
        pathEffect = dash
    )
}

private fun DrawScope.drawKanjiStrokePath(
    stroke: KanjiStroke,
    color: Color,
    widthPx: Float,
    fraction: Float
) {
    val pts = stroke.points
    if (pts.size < 2 || fraction <= 0f) return

    val mapped = pts.map { (nx, ny) -> Offset(nx * size.width, ny * size.height) }
    val segmentLengths = (0 until mapped.lastIndex).map { i ->
        (mapped[i + 1] - mapped[i]).getDistance()
    }
    val totalLength = segmentLengths.sum().coerceAtLeast(1f)
    val targetLength = totalLength * fraction.coerceIn(0f, 1f)

    val path = Path().apply {
        moveTo(mapped.first().x, mapped.first().y)
        var accumulated = 0f
        for (i in segmentLengths.indices) {
            val segLen = segmentLengths[i]
            val start = mapped[i]
            val end = mapped[i + 1]
            if (accumulated + segLen <= targetLength) {
                lineTo(end.x, end.y)
                accumulated += segLen
            } else {
                val remain = (targetLength - accumulated) / segLen.coerceAtLeast(0.001f)
                val ix = start.x + (end.x - start.x) * remain
                val iy = start.y + (end.y - start.y) * remain
                lineTo(ix, iy)
                break
            }
        }
    }

    drawPath(
        path = path,
        color = color,
        style = Stroke(width = widthPx, cap = StrokeCap.Round, join = StrokeJoin.Round)
    )
}
