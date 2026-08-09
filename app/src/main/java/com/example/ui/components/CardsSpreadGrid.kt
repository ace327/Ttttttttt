package com.example.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.data.db.CardEntity

@Composable
fun CardsSpreadGrid(
    spreadName: String,
    cardCount: Int,
    drawnCards: List<CardEntity>,
    flippedIndices: Set<Int>,
    onCardClicked: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val isCelticCross = spreadName.contains("Celtic Cross", ignoreCase = true) ||
            (cardCount == 10 && spreadName.lowercase().contains("celtic"))

    Box(
        modifier = modifier.fillMaxWidth(),
        contentAlignment = Alignment.Center
    ) {
        if (isCelticCross && drawnCards.size >= 10) {
            // Special Celtic Cross Layout (Screenshots 3 & 4)
            CelticCrossSpreadLayout(
                drawnCards = drawnCards,
                flippedIndices = flippedIndices,
                onCardClicked = onCardClicked
            )
        } else {
            // Standard Grid Layouts based on card count & screenshots
            when (cardCount) {
                1 -> SingleCardLayout(drawnCards, flippedIndices, onCardClicked)
                2 -> TwoCardsLayout(drawnCards, flippedIndices, onCardClicked)
                3 -> ThreeCardsLayout(drawnCards, flippedIndices, onCardClicked) // Screenshot 1
                4 -> FourCardsLayout(drawnCards, flippedIndices, onCardClicked) // Screenshot 8
                5 -> FiveCardsLayout(drawnCards, flippedIndices, onCardClicked)
                6 -> SixCardsLayout(drawnCards, flippedIndices, onCardClicked)
                7 -> SevenCardsLayout(drawnCards, flippedIndices, onCardClicked) // Screenshot 5
                8 -> EightCardsLayout(drawnCards, flippedIndices, onCardClicked) // Screenshot 6
                9 -> NineCardsLayout(drawnCards, flippedIndices, onCardClicked) // Screenshot 9
                10 -> TenCardsRegularLayout(drawnCards, flippedIndices, onCardClicked) // Screenshot 2
                12 -> TwelveCardsLayout(drawnCards, flippedIndices, onCardClicked) // Screenshot 7
                else -> GenericChunkedLayout(drawnCards, flippedIndices, cardCount, onCardClicked)
            }
        }
    }
}

// 1. Single Card
@Composable
private fun SingleCardLayout(
    cards: List<CardEntity>,
    flippedIndices: Set<Int>,
    onCardClicked: (Int) -> Unit
) {
    if (cards.isEmpty()) return
    CardItemWithBadge(
        card = cards[0],
        index = 0,
        isFlipped = flippedIndices.contains(0),
        cardWidth = 110.dp,
        onClick = { onCardClicked(0) }
    )
}

// 2. Two Cards
@Composable
private fun TwoCardsLayout(
    cards: List<CardEntity>,
    flippedIndices: Set<Int>,
    onCardClicked: (Int) -> Unit
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(20.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        cards.take(2).forEachIndexed { index, card ->
            CardItemWithBadge(
                card = card,
                index = index,
                isFlipped = flippedIndices.contains(index),
                cardWidth = 110.dp,
                onClick = { onCardClicked(index) }
            )
        }
    }
}

// 3. Three Cards (Screenshot 1: Past - Present - Future)
@Composable
private fun ThreeCardsLayout(
    cards: List<CardEntity>,
    flippedIndices: Set<Int>,
    onCardClicked: (Int) -> Unit
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        cards.take(3).forEachIndexed { index, card ->
            CardItemWithBadge(
                card = card,
                index = index,
                isFlipped = flippedIndices.contains(index),
                cardWidth = 96.dp,
                onClick = { onCardClicked(index) }
            )
        }
    }
}

// 4. Four Cards (Screenshot 8: The Unexpected Inheritance)
@Composable
private fun FourCardsLayout(
    cards: List<CardEntity>,
    flippedIndices: Set<Int>,
    onCardClicked: (Int) -> Unit
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            cards.take(2).forEachIndexed { index, card ->
                CardItemWithBadge(
                    card = card,
                    index = index,
                    isFlipped = flippedIndices.contains(index),
                    cardWidth = 105.dp,
                    onClick = { onCardClicked(index) }
                )
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            cards.drop(2).take(2).forEachIndexed { idx, card ->
                val realIndex = idx + 2
                CardItemWithBadge(
                    card = card,
                    index = realIndex,
                    isFlipped = flippedIndices.contains(realIndex),
                    cardWidth = 105.dp,
                    onClick = { onCardClicked(realIndex) }
                )
            }
        }
    }
}

// 5. Five Cards (2 top, 3 bottom)
@Composable
private fun FiveCardsLayout(
    cards: List<CardEntity>,
    flippedIndices: Set<Int>,
    onCardClicked: (Int) -> Unit
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
            cards.take(2).forEachIndexed { index, card ->
                CardItemWithBadge(
                    card = card,
                    index = index,
                    isFlipped = flippedIndices.contains(index),
                    cardWidth = 86.dp,
                    onClick = { onCardClicked(index) }
                )
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
            cards.drop(2).take(3).forEachIndexed { idx, card ->
                val realIndex = idx + 2
                CardItemWithBadge(
                    card = card,
                    index = realIndex,
                    isFlipped = flippedIndices.contains(realIndex),
                    cardWidth = 86.dp,
                    onClick = { onCardClicked(realIndex) }
                )
            }
        }
    }
}

// 6. Six Cards (2 rows x 3 cols)
@Composable
private fun SixCardsLayout(
    cards: List<CardEntity>,
    flippedIndices: Set<Int>,
    onCardClicked: (Int) -> Unit
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            cards.take(3).forEachIndexed { index, card ->
                CardItemWithBadge(
                    card = card,
                    index = index,
                    isFlipped = flippedIndices.contains(index),
                    cardWidth = 88.dp,
                    onClick = { onCardClicked(index) }
                )
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            cards.drop(3).take(3).forEachIndexed { idx, card ->
                val realIndex = idx + 3
                CardItemWithBadge(
                    card = card,
                    index = realIndex,
                    isFlipped = flippedIndices.contains(realIndex),
                    cardWidth = 88.dp,
                    onClick = { onCardClicked(realIndex) }
                )
            }
        }
    }
}

// 7. Seven Cards (Screenshot 5: 2 top, 3 middle, 2 bottom)
@Composable
private fun SevenCardsLayout(
    cards: List<CardEntity>,
    flippedIndices: Set<Int>,
    onCardClicked: (Int) -> Unit
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Row 1: 2 cards (1, 2)
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            cards.take(2).forEachIndexed { index, card ->
                CardItemWithBadge(
                    card = card,
                    index = index,
                    isFlipped = flippedIndices.contains(index),
                    cardWidth = 82.dp,
                    onClick = { onCardClicked(index) }
                )
            }
        }
        // Row 2: 3 cards (3, 4, 5)
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            cards.drop(2).take(3).forEachIndexed { idx, card ->
                val realIndex = idx + 2
                CardItemWithBadge(
                    card = card,
                    index = realIndex,
                    isFlipped = flippedIndices.contains(realIndex),
                    cardWidth = 82.dp,
                    onClick = { onCardClicked(realIndex) }
                )
            }
        }
        // Row 3: 2 cards (6, 7)
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            cards.drop(5).take(2).forEachIndexed { idx, card ->
                val realIndex = idx + 5
                CardItemWithBadge(
                    card = card,
                    index = realIndex,
                    isFlipped = flippedIndices.contains(realIndex),
                    cardWidth = 82.dp,
                    onClick = { onCardClicked(realIndex) }
                )
            }
        }
    }
}

// 8. Eight Cards (Screenshot 6: 2 rows x 4 cols)
@Composable
private fun EightCardsLayout(
    cards: List<CardEntity>,
    flippedIndices: Set<Int>,
    onCardClicked: (Int) -> Unit
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            cards.take(4).forEachIndexed { index, card ->
                CardItemWithBadge(
                    card = card,
                    index = index,
                    isFlipped = flippedIndices.contains(index),
                    cardWidth = 72.dp,
                    onClick = { onCardClicked(index) }
                )
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            cards.drop(4).take(4).forEachIndexed { idx, card ->
                val realIndex = idx + 4
                CardItemWithBadge(
                    card = card,
                    index = realIndex,
                    isFlipped = flippedIndices.contains(realIndex),
                    cardWidth = 72.dp,
                    onClick = { onCardClicked(realIndex) }
                )
            }
        }
    }
}

// 9. Nine Cards (Screenshot 9: 3 rows x 3 cols)
@Composable
private fun NineCardsLayout(
    cards: List<CardEntity>,
    flippedIndices: Set<Int>,
    onCardClicked: (Int) -> Unit
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        for (row in 0..2) {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                cards.drop(row * 3).take(3).forEachIndexed { idx, card ->
                    val realIndex = row * 3 + idx
                    CardItemWithBadge(
                        card = card,
                        index = realIndex,
                        isFlipped = flippedIndices.contains(realIndex),
                        cardWidth = 82.dp,
                        onClick = { onCardClicked(realIndex) }
                    )
                }
            }
        }
    }
}

// 10. Ten Cards Regular Grid (Screenshot 2: 4, 4, 2 centered)
@Composable
private fun TenCardsRegularLayout(
    cards: List<CardEntity>,
    flippedIndices: Set<Int>,
    onCardClicked: (Int) -> Unit
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Row 1 (1..4)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            cards.take(4).forEachIndexed { index, card ->
                CardItemWithBadge(
                    card = card,
                    index = index,
                    isFlipped = flippedIndices.contains(index),
                    cardWidth = 72.dp,
                    onClick = { onCardClicked(index) }
                )
            }
        }
        // Row 2 (5..8)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            cards.drop(4).take(4).forEachIndexed { idx, card ->
                val realIndex = idx + 4
                CardItemWithBadge(
                    card = card,
                    index = realIndex,
                    isFlipped = flippedIndices.contains(realIndex),
                    cardWidth = 72.dp,
                    onClick = { onCardClicked(realIndex) }
                )
            }
        }
        // Row 3 (9..10 centered)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            cards.drop(8).take(2).forEachIndexed { idx, card ->
                val realIndex = idx + 8
                CardItemWithBadge(
                    card = card,
                    index = realIndex,
                    isFlipped = flippedIndices.contains(realIndex),
                    cardWidth = 72.dp,
                    onClick = { onCardClicked(realIndex) }
                )
            }
        }
    }
}

// 12. Twelve Cards (Screenshot 7: 3 rows x 4 cols)
@Composable
private fun TwelveCardsLayout(
    cards: List<CardEntity>,
    flippedIndices: Set<Int>,
    onCardClicked: (Int) -> Unit
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        for (row in 0..2) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                cards.drop(row * 4).take(4).forEachIndexed { idx, card ->
                    val realIndex = row * 4 + idx
                    CardItemWithBadge(
                        card = card,
                        index = realIndex,
                        isFlipped = flippedIndices.contains(realIndex),
                        cardWidth = 72.dp,
                        onClick = { onCardClicked(realIndex) }
                    )
                }
            }
        }
    }
}

// Special Celtic Cross Layout (Screenshots 3 & 4)
@Composable
private fun CelticCrossSpreadLayout(
    drawnCards: List<CardEntity>,
    flippedIndices: Set<Int>,
    onCardClicked: (Int) -> Unit
) {
    val cardW = 54.dp

    Row(
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(horizontal = 4.dp)
    ) {
        // Left Side: 6-Card Cross
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Top: Card 5 (index 4)
            CardItemWithBadge(
                card = drawnCards[4],
                index = 4,
                isFlipped = flippedIndices.contains(4),
                cardWidth = cardW,
                onClick = { onCardClicked(4) }
            )

            // Middle Row: Card 4 (index 3), Center Overlap [Card 1 & Card 2], Card 6 (index 5)
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Card 4 (left)
                CardItemWithBadge(
                    card = drawnCards[3],
                    index = 3,
                    isFlipped = flippedIndices.contains(3),
                    cardWidth = cardW,
                    onClick = { onCardClicked(3) }
                )

                // Center Stack: Card 1 (index 0) upright + Card 2 (index 1) rotated 90 degrees
                Box(contentAlignment = Alignment.Center) {
                    CardItemWithBadge(
                        card = drawnCards[0],
                        index = 0,
                        isFlipped = flippedIndices.contains(0),
                        cardWidth = cardW,
                        onClick = { onCardClicked(0) }
                    )
                    CardItemWithBadge(
                        card = drawnCards[1],
                        index = 1,
                        isFlipped = flippedIndices.contains(1),
                        cardWidth = cardW,
                        rotateDegrees = 90f,
                        onClick = { onCardClicked(1) }
                    )
                }

                // Card 6 (right)
                CardItemWithBadge(
                    card = drawnCards[5],
                    index = 5,
                    isFlipped = flippedIndices.contains(5),
                    cardWidth = cardW,
                    onClick = { onCardClicked(5) }
                )
            }

            // Bottom: Card 3 (index 2)
            CardItemWithBadge(
                card = drawnCards[2],
                index = 2,
                isFlipped = flippedIndices.contains(2),
                cardWidth = cardW,
                onClick = { onCardClicked(2) }
            )
        }

        // Right Side: 4 Cards Stacked Vertically (Card 10, 9, 8, 7)
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            val indices = listOf(9, 8, 7, 6) // Card 10, 9, 8, 7
            indices.forEach { realIndex ->
                CardItemWithBadge(
                    card = drawnCards[realIndex],
                    index = realIndex,
                    isFlipped = flippedIndices.contains(realIndex),
                    cardWidth = cardW,
                    onClick = { onCardClicked(realIndex) }
                )
            }
        }
    }
}

// Generic Fallback Layout for arbitrary card count
@Composable
private fun GenericChunkedLayout(
    cards: List<CardEntity>,
    flippedIndices: Set<Int>,
    cardCount: Int,
    onCardClicked: (Int) -> Unit
) {
    val perRow = if (cardCount <= 6) 3 else 4
    val cardW = if (perRow == 3) 82.dp else 70.dp
    val chunks = cards.chunked(perRow)

    Column(
        verticalArrangement = Arrangement.spacedBy(14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        chunks.forEachIndexed { rowIndex, chunk ->
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                chunk.forEachIndexed { colIndex, card ->
                    val realIndex = rowIndex * perRow + colIndex
                    CardItemWithBadge(
                        card = card,
                        index = realIndex,
                        isFlipped = flippedIndices.contains(realIndex),
                        cardWidth = cardW,
                        onClick = { onCardClicked(realIndex) }
                    )
                }
            }
        }
    }
}
