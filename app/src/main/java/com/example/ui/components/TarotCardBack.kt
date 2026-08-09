package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp

@Composable
fun TarotCardBack(
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .aspectRatio(0.61f)
            .clip(RoundedCornerShape(6.dp))
            .background(Color(0xFF1B63CD)) // Classic royal blue
            .border(1.5.dp, Color.White, RoundedCornerShape(6.dp))
            .padding(2.dp)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            val cols = 4
            val tileSize = w / cols
            val rows = (h / tileSize).toInt() + 1

            // Inner white line border
            val margin = 3f
            drawRoundRect(
                color = Color.White,
                topLeft = Offset(margin, margin),
                size = Size(w - margin * 2, h - margin * 2),
                cornerRadius = androidx.compose.ui.geometry.CornerRadius(4f, 4f),
                style = Stroke(width = 1f)
            )

            // Repeating damask lattice pattern
            for (r in 0 until rows) {
                for (c in 0 until cols) {
                    val cx = c * tileSize + tileSize / 2f
                    val cy = r * tileSize + tileSize / 2f
                    val rSize = tileSize * 0.36f

                    val path = Path().apply {
                        moveTo(cx, cy - rSize)
                        quadraticTo(cx + rSize * 0.35f, cy - rSize * 0.35f, cx + rSize, cy)
                        quadraticTo(cx + rSize * 0.35f, cy + rSize * 0.35f, cx, cy + rSize)
                        quadraticTo(cx - rSize * 0.35f, cy + rSize * 0.35f, cx - rSize, cy)
                        quadraticTo(cx - rSize * 0.35f, cy - rSize * 0.35f, cx, cy - rSize)
                        close()
                    }
                    drawPath(path, Color.White.copy(alpha = 0.85f), style = Stroke(width = 1.1f))

                    // Inner floral motif
                    drawCircle(Color.White.copy(alpha = 0.9f), radius = rSize * 0.22f, center = Offset(cx, cy), style = Stroke(width = 1.1f))
                    drawCircle(Color.White.copy(alpha = 0.95f), radius = rSize * 0.08f, center = Offset(cx, cy))
                }
            }
        }
    }
}
