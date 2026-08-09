package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun SuitIcon(
    suit: String,
    tint: Color,
    size: Dp = 22.dp,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier.size(size)) {
        val centerX = this.size.width / 2f
        val centerY = this.size.height / 2f
        val dim = minOf(this.size.width, this.size.height)

        when (suit.uppercase()) {
            "MAJOR" -> {
                // Crown Symbol
                val crownPath = Path().apply {
                    val w = dim * 0.8f
                    val h = dim * 0.6f
                    val left = centerX - w / 2f
                    val top = centerY - h / 2f
                    val right = centerX + w / 2f
                    val bottom = centerY + h / 2f

                    moveTo(left, bottom)
                    lineTo(right, bottom)
                    lineTo(right, top + h * 0.2f)
                    lineTo(centerX + w * 0.25f, top + h * 0.6f)
                    lineTo(centerX, top)
                    lineTo(centerX - w * 0.25f, top + h * 0.6f)
                    lineTo(left, top + h * 0.2f)
                    close()
                }
                drawPath(crownPath, color = tint, style = Stroke(width = 2.2f))
            }
            "PENTACLES" -> {
                // Circle with 5-pointed star inside
                val radius = dim * 0.42f
                drawCircle(color = tint, radius = radius, center = Offset(centerX, centerY), style = Stroke(width = 2f))
                val starPath = Path()
                val outerR = radius * 0.78f
                for (i in 0 until 10) {
                    val r = if (i % 2 == 0) outerR else outerR * 0.38f
                    val angle = (i * PI / 5) - (PI / 2)
                    val x = centerX + (r * cos(angle)).toFloat()
                    val y = centerY + (r * sin(angle)).toFloat()
                    if (i == 0) starPath.moveTo(x, y) else starPath.lineTo(x, y)
                }
                starPath.close()
                drawPath(starPath, color = tint, style = Stroke(width = 1.8f))
            }
            "SWORDS" -> {
                // Vertical dagger / sword
                val h = dim * 0.85f
                val topY = centerY - h / 2f
                val bottomY = centerY + h / 2f
                drawLine(tint, Offset(centerX, topY), Offset(centerX, bottomY), strokeWidth = 2.2f)
                val guardY = topY + h * 0.3f
                drawLine(tint, Offset(centerX - dim * 0.22f, guardY), Offset(centerX + dim * 0.22f, guardY), strokeWidth = 2.2f)
            }
            "CUPS" -> {
                // Chalice
                val w = dim * 0.5f
                val h = dim * 0.5f
                val topY = centerY - h / 2f
                val cupPath = Path().apply {
                    moveTo(centerX - w / 2f, topY)
                    lineTo(centerX + w / 2f, topY)
                    cubicTo(
                        centerX + w / 2f, topY + h * 0.6f,
                        centerX - w / 2f, topY + h * 0.6f,
                        centerX - w / 2f, topY
                    )
                }
                drawPath(cupPath, color = tint, style = Stroke(width = 2f))
                drawLine(tint, Offset(centerX, topY + h * 0.5f), Offset(centerX, centerY + h / 2f), strokeWidth = 2f)
                drawLine(tint, Offset(centerX - w / 3f, centerY + h / 2f), Offset(centerX + w / 3f, centerY + h / 2f), strokeWidth = 2f)
            }
            "WANDS" -> {
                // Diag Staff / Wand
                val h = dim * 0.8f
                val topY = centerY - h / 2f
                val bottomY = centerY + h / 2f
                drawLine(tint, Offset(centerX + dim * 0.2f, topY), Offset(centerX - dim * 0.2f, bottomY), strokeWidth = 2.2f)
                drawCircle(tint, radius = 3.5f, center = Offset(centerX + dim * 0.2f, topY))
            }
        }
    }
}
