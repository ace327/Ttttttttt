package com.example.ui.screens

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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.db.CardEntity
import com.example.data.db.DeckEntity
import com.example.ui.components.SuitIcon
import com.example.ui.components.TarotCardGraphic
import com.example.ui.theme.DarkBackground
import com.example.ui.theme.DarkCardBg
import com.example.ui.theme.DarkSurface
import com.example.ui.theme.DarkSurfaceVariant
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.GoldLight
import com.example.ui.theme.GoldOutline
import com.example.ui.theme.GoldPrimary
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.viewmodel.TarotViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MeaningsScreen(
    viewModel: TarotViewModel
) {
    val currentDeck by viewModel.currentDeck.collectAsState()
    val allDecks by viewModel.allDecks.collectAsState()
    val selectedSuit by viewModel.selectedSuit.collectAsState()
    val cards by viewModel.currentSuitCards.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()
    val selectedCardForDetail by viewModel.selectedCardForDetail.collectAsState()

    var showDeckPicker by remember { mutableStateOf(false) }
    var showSearchInput by remember { mutableStateOf(false) }

    val sheetState = rememberModalBottomSheetState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground)
    ) {
        // --- TOP HEADER ---
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp, bottom = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "CARD MEANINGS",
                color = GoldAccent,
                fontSize = 11.sp,
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Bold,
                letterSpacing = 3.sp
            )

            Spacer(modifier = Modifier.height(4.dp))

            // Current Deck Title Selector Dropdown
            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .clickable { showDeckPicker = true }
                    .padding(horizontal = 12.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = currentDeck?.name ?: "Rider–Waite–Smith",
                    color = TextPrimary,
                    fontSize = 24.sp,
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Normal,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.width(4.dp))
                Icon(
                    imageVector = Icons.Default.ArrowDropDown,
                    contentDescription = "Switch Deck",
                    tint = GoldPrimary
                )
            }
        }

        Divider(color = GoldOutline.copy(alpha = 0.4f), thickness = 0.8.dp)

        // --- SUIT CATEGORY TABS ---
        val suitTabs = listOf(
            "Major" to "MAJOR",
            "Pentacles" to "PENTACLES",
            "Swords" to "SWORDS",
            "Cups" to "CUPS",
            "Wands" to "WANDS"
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp, horizontal = 8.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            suitTabs.forEach { (label, suitKey) ->
                val isSelected = selectedSuit.equals(suitKey, ignoreCase = true)
                val tintColor = if (isSelected) GoldPrimary else TextMuted

                Column(
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .clickable { viewModel.selectSuit(suitKey) }
                        .padding(horizontal = 6.dp, vertical = 4.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    SuitIcon(suit = suitKey, tint = tintColor, size = 20.dp)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = label,
                        color = if (isSelected) GoldLight else TextMuted,
                        fontSize = 11.sp,
                        fontFamily = FontFamily.Serif,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                    )

                    Spacer(modifier = Modifier.height(4.dp))
                    if (isSelected) {
                        Box(
                            modifier = Modifier
                                .width(22.dp)
                                .height(2.dp)
                                .background(GoldPrimary)
                        )
                    } else {
                        Spacer(modifier = Modifier.height(2.dp))
                    }
                }
            }
        }

        // --- CATEGORY SECTION HEADER TITLE ---
        val sectionTitle = when (selectedSuit.uppercase()) {
            "MAJOR" -> "Major Arcana"
            "PENTACLES" -> "Pentacles"
            "SWORDS" -> "Swords"
            "CUPS" -> "Cups"
            "WANDS" -> "Wands"
            else -> selectedSuit
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = sectionTitle,
                color = TextPrimary,
                fontSize = 22.sp,
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Normal,
                textAlign = TextAlign.Center
            )
        }

        // Search Input (if active)
        if (showSearchInput || searchQuery.isNotBlank()) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { viewModel.updateSearchQuery(it) },
                placeholder = { Text("Search card meanings...", color = TextMuted, fontSize = 13.sp) },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = GoldPrimary) },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = GoldPrimary,
                    unfocusedBorderColor = GoldOutline,
                    focusedContainerColor = DarkSurface,
                    unfocusedContainerColor = DarkSurface
                ),
                shape = RoundedCornerShape(10.dp),
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 4.dp)
            )
        }

        // --- 3-COLUMN CARDS GRID (EXACTLY MATCHING SCREENSHOT) ---
        if (cards.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(32.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "No cards found for this filter.",
                    color = TextMuted,
                    fontSize = 14.sp,
                    fontFamily = FontFamily.Serif
                )
            }
        } else {
            LazyVerticalGrid(
                columns = GridCells.Fixed(3),
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(cards, key = { it.id }) { card ->
                    MeaningGridCardItem(
                        card = card,
                        onClick = { viewModel.openCardDetail(card) }
                    )
                }
            }
        }
    }

    // --- DECK SELECTOR BOTTOM SHEET ---
    if (showDeckPicker) {
        ModalBottomSheet(
            onDismissRequest = { showDeckPicker = false },
            containerColor = DarkSurface,
            scrimColor = DarkBackground.copy(alpha = 0.8f)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 16.dp)
            ) {
                Text(
                    text = "Select Tarot Deck",
                    color = GoldLight,
                    fontSize = 18.sp,
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(12.dp))

                allDecks.forEach { deck ->
                    val isCurrent = deck.id == currentDeck?.id
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(8.dp))
                            .background(if (isCurrent) DarkCardBg else DarkSurfaceVariant)
                            .border(
                                0.8.dp,
                                if (isCurrent) GoldPrimary else GoldOutline,
                                RoundedCornerShape(8.dp)
                            )
                            .clickable {
                                viewModel.selectDeck(deck.id)
                                showDeckPicker = false
                            }
                            .padding(14.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = deck.name,
                                color = TextPrimary,
                                fontSize = 16.sp,
                                fontFamily = FontFamily.Serif,
                                fontWeight = FontWeight.SemiBold
                            )
                            Text(
                                text = if (deck.isDefault) "Standard Deck • ${deck.author}" else "Custom Local Deck",
                                color = TextSecondary,
                                fontSize = 12.sp
                            )
                        }

                        if (isCurrent) {
                            Icon(
                                imageVector = Icons.Default.Check,
                                contentDescription = "Selected",
                                tint = GoldPrimary
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                }
            }
        }
    }

    // --- CARD DETAIL BOTTOM SHEET ---
    selectedCardForDetail?.let { card ->
        CardDetailBottomSheet(
            card = card,
            sheetState = sheetState,
            onDismiss = { viewModel.closeCardDetail() },
            onToggleFavorite = { viewModel.toggleFavoriteCard(it) }
        )
    }
}

@Composable
fun MeaningGridCardItem(
    card: CardEntity,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Tarot Card Illustration Frame
        TarotCardGraphic(
            card = card,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(6.dp))

        // Subtitle (Roman numeral / Rank name e.g. "Ace", "Two", "Three")
        Text(
            text = card.rankTitle,
            color = TextMuted,
            fontSize = 11.sp,
            fontFamily = FontFamily.Serif,
            textAlign = TextAlign.Center
        )

        // Full Card Name (e.g. "Ace of Pentacles")
        Text(
            text = card.name,
            color = TextPrimary,
            fontSize = 12.5.sp,
            fontFamily = FontFamily.Serif,
            fontWeight = FontWeight.Medium,
            textAlign = TextAlign.Center,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
    }
}
