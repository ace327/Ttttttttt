package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.data.db.CardEntity
import com.example.ui.theme.DarkCardBg
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.GoldLight
import com.example.ui.theme.GoldOutline
import com.example.ui.theme.GoldPrimary
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun TarotCardGraphic(
    card: CardEntity,
    modifier: Modifier = Modifier,
    isReversed: Boolean = false
) {
    Box(
        modifier = modifier
            .aspectRatio(0.58f) // Classic Tarot card aspect ratio (~1:1.72)
            .clip(RoundedCornerShape(8.dp))
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF28233D),
                        DarkCardBg,
                        Color(0xFF131021)
                    )
                )
            )
            .border(
                width = 1.dp,
                color = GoldOutline,
                shape = RoundedCornerShape(8.dp)
            )
            .padding(4.dp)
    ) {
        // Inner golden frame border
        Box(
            modifier = Modifier
                .fillMaxSize()
                .clip(RoundedCornerShape(6.dp))
                .border(
                    width = 0.8.dp,
                    color = GoldAccent.copy(alpha = 0.6f),
                    shape = RoundedCornerShape(6.dp)
                )
                .background(Color(0xFF221E36))
        ) {
            if (!card.imageUrl.isNull_or_blank()) {
                AsyncImage(
                    model = card.imageUrl,
                    contentDescription = card.name,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            } else {
                // Vector Canvas Illustration
                TarotCanvasSymbol(
                    suit = card.suit,
                    rankNumber = card.rankNumber,
                    name = card.name,
                    modifier = Modifier.fillMaxSize()
                )
            }

            // Top Roman/Rank Badge
            Text(
                text = card.rankTitle,
                color = GoldLight,
                fontSize = 11.sp,
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(top = 4.dp)
            )

            // Bottom Name Overlay Banner
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.BottomCenter)
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color.Transparent,
                                Color(0xDD0C0A14),
                                Color(0xFF0C0A14)
                            )
                        )
                    )
                    .padding(horizontal = 2.dp, vertical = 4.dp)
            ) {
                Text(
                    text = card.name.uppercase(),
                    color = GoldLight,
                    fontSize = 8.5.sp,
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.SemiBold,
                    textAlign = TextAlign.Center,
                    lineHeight = 10.sp,
                    maxLines = 2,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

private fun String?.isNull_or_blank(): Boolean {
    return this == null || this.isBlank()
}

@Composable
fun TarotCanvasSymbol(
    suit: String,
    rankNumber: Int,
    name: String,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier.padding(bottom = 16.dp)) {
        val centerX = size.width / 2f
        val centerY = size.height / 2f
        val minDim = minOf(size.width, size.height)

        when (suit.uppercase()) {
            "PENTACLES" -> {
                // Gold pentagram coin symbol with dual concentric circles
                val radius = minDim * 0.32f
                drawCircle(
                    color = Color(0xFFE5C158),
                    radius = radius,
                    center = Offset(centerX, centerY),
                    style = Stroke(width = 3f)
                )
                drawCircle(
                    color = Color(0xFFD4AF37),
                    radius = radius * 0.88f,
                    center = Offset(centerX, centerY),
                    style = Stroke(width = 1.5f)
                )
                // Draw 5-pointed star inside pentacle
                val starPath = Path()
                val outerRadius = radius * 0.82f
                val points = 5
                for (i in 0 until points * 2) {
                    val r = if (i % 2 == 0) outerRadius else outerRadius * 0.38f
                    val angle = (i * PI / points) - (PI / 2)
                    val x = centerX + (r * cos(angle)).toFloat()
                    val y = centerY + (r * sin(angle)).toFloat()
                    if (i == 0) starPath.moveTo(x, y) else starPath.lineTo(x, y)
                }
                starPath.close()
                drawPath(path = starPath, color = Color(0xFFF7E5A9), style = Stroke(width = 2.5f))
            }
            "SWORDS" -> {
                // Vertical sword / dagger with crossguard
                val swordHeight = minDim * 0.7f
                val topY = centerY - swordHeight / 2f
                val bottomY = centerY + swordHeight / 2f
                // Blade line
                drawLine(
                    color = Color(0xFFE0E0E0),
                    start = Offset(centerX, topY),
                    end = Offset(centerX, bottomY),
                    strokeWidth = 3f
                )
                // Crossguard
                val guardY = topY + swordHeight * 0.3f
                drawLine(
                    color = Color(0xFFE5C158),
                    start = Offset(centerX - minDim * 0.22f, guardY),
                    end = Offset(centerX + minDim * 0.22f, guardY),
                    strokeWidth = 4f
                )
                // Pommel circle
                drawCircle(
                    color = Color(0xFFE5C158),
                    radius = 5f,
                    center = Offset(centerX, bottomY)
                )
            }
            "CUPS" -> {
                // Golden Chalice / Cup
                val cupWidth = minDim * 0.45f
                val cupHeight = minDim * 0.5f
                val topY = centerY - cupHeight / 2f
                val bottomY = centerY + cupHeight / 2f

                val path = Path().apply {
                    moveTo(centerX - cupWidth / 2f, topY)
                    lineTo(centerX + cupWidth / 2f, topY)
                    cubicTo(
                        centerX + cupWidth / 2f, topY + cupHeight * 0.5f,
                        centerX + cupWidth / 4f, topY + cupHeight * 0.7f,
                        centerX, topY + cupHeight * 0.7f
                    )
                    cubicTo(
                        centerX - cupWidth / 4f, topY + cupHeight * 0.7f,
                        centerX - cupWidth / 2f, topY + cupHeight * 0.5f,
                        centerX - cupWidth / 2f, topY
                    )
                    close()
                }
                drawPath(path = path, color = Color(0xFFE5C158), style = Stroke(width = 2.5f))
                // Stem
                drawLine(
                    color = Color(0xFFE5C158),
                    start = Offset(centerX, topY + cupHeight * 0.7f),
                    end = Offset(centerX, bottomY),
                    strokeWidth = 3f
                )
                // Base
                drawLine(
                    color = Color(0xFFE5C158),
                    start = Offset(centerX - cupWidth / 3f, bottomY),
                    end = Offset(centerX + cupWidth / 3f, bottomY),
                    strokeWidth = 4f
                )
            }
            "WANDS" -> {
                // Magic Staff / Flaming Wand
                val staffHeight = minDim * 0.7f
                val topY = centerY - staffHeight / 2f
                val bottomY = centerY + staffHeight / 2f
                // Staff body
                drawLine(
                    color = Color(0xFFC68B59),
                    start = Offset(centerX, topY + 10f),
                    end = Offset(centerX, bottomY),
                    strokeWidth = 4f
                )
                // Top crystal/leaf cluster
                drawCircle(
                    color = Color(0xFFE5C158),
                    radius = 8f,
                    center = Offset(centerX, topY)
                )
                drawCircle(
                    color = Color(0xFFF7E5A9),
                    radius = 12f,
                    center = Offset(centerX, topY),
                    style = Stroke(width = 1.5f)
                )
            }
            else -> {
                // MAJOR ARCANA: Sun, Moon & Stars Celestial Motif
                val radius = minDim * 0.28f
                // Crescent Moon
                drawCircle(
                    color = Color(0xFFF7E5A9),
                    radius = radius,
                    center = Offset(centerX, centerY),
                    style = Stroke(width = 2.5f)
                )
                // Center Star
                val starPath = Path()
                val outerR = radius * 0.6f
                for (i in 0 until 8) {
                    val r = if (i % 2 == 0) outerR else outerR * 0.4f
                    val angle = (i * PI / 4) - (PI / 2)
                    val x = centerX + (r * cos(angle)).toFloat()
                    val y = centerY + (r * sin(angle)).toFloat()
                    if (i == 0) starPath.moveTo(x, y) else starPath.lineTo(x, y)
                }
                starPath.close()
                drawPath(path = starPath, color = Color(0xFFE5C158))
            }
        }
    }
}

