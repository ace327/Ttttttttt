package com.example.ui.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.FolderOpen
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material.icons.filled.Style
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.data.db.DeckEntity
import com.example.data.seed.TarotSeedData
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
import com.example.util.CardImageMatchInput
import com.example.util.TarotCardAutoMapper

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DecksScreen(
    viewModel: TarotViewModel
) {
    val context = LocalContext.current
    val allDecks by viewModel.allDecks.collectAsState()
    val currentDeck by viewModel.currentDeck.collectAsState()

    var showAddDeckSheet by remember { mutableStateOf(false) }
    var editingDeckId by remember { mutableStateOf<Long?>(null) }

    // Add/Edit Deck Form State
    var deckName by remember { mutableStateOf("") }
    var deckAuthor by remember { mutableStateOf("") }
    var deckDescription by remember { mutableStateOf("") }
    var deckCoverUrl by remember { mutableStateOf("") }

    // Card Mappings map (CardName -> UriString)
    val cardMappings = remember { mutableStateMapOf<String, String>() }

    // Filter suit for individual card customization
    var selectedSuitFilter by remember { mutableStateOf("ALL") }

    // Individual Card Dialog URI state
    var cardToEditUri by remember { mutableStateOf<String?>(null) }
    var customUriInput by remember { mutableStateOf("") }

    // Card Picker launcher for individual card image selection
    var pickingCardName by remember { mutableStateOf<String?>(null) }

    val singleCardPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        val cardName = pickingCardName
        if (uri != null && cardName != null) {
            cardMappings[cardName] = uri.toString()
        }
        pickingCardName = null
    }

    // Multiple Content Launcher for Bundle Import
    val bundlePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetMultipleContents()
    ) { uris: List<Uri> ->
        if (uris.isNotEmpty()) {
            val inputs = uris.map { uri ->
                TarotCardAutoMapper.getFileNameAndPathFromUri(context, uri)
            }
            val autoMapResult = TarotCardAutoMapper.autoMapCards(inputs)
            autoMapResult.forEach { (cardName, uriStr) ->
                cardMappings[cardName] = uriStr
            }
        }
    }

    // Default reference cards template (all 78 cards)
    val defaultReferenceCards = remember { TarotSeedData.getDefaultCards(0L) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground)
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "TAROT DECK COLLECTION",
            color = GoldAccent,
            fontSize = 11.sp,
            fontFamily = FontFamily.Serif,
            fontWeight = FontWeight.Bold,
            letterSpacing = 2.5.sp,
            modifier = Modifier.padding(top = 8.dp)
        )

        Text(
            text = "Your Local Decks",
            color = TextPrimary,
            fontSize = 24.sp,
            fontFamily = FontFamily.Serif,
            fontWeight = FontWeight.Normal
        )

        Spacer(modifier = Modifier.height(16.dp))

        // "Add Local Deck" Primary Button
        Button(
            onClick = {
                editingDeckId = null
                deckName = ""
                deckAuthor = ""
                deckDescription = ""
                deckCoverUrl = ""
                cardMappings.clear()
                showAddDeckSheet = true
            },
            colors = ButtonDefaults.buttonColors(containerColor = GoldPrimary),
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(Icons.Default.Add, contentDescription = null, tint = DarkBackground)
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Add Local Custom Deck",
                color = DarkBackground,
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        // List of all local decks
        allDecks.forEach { deck ->
            val isSelected = deck.id == currentDeck?.id

            Card(
                colors = CardDefaults.cardColors(containerColor = DarkSurface),
                border = androidx.compose.foundation.BorderStroke(
                    width = if (isSelected) 1.2.dp else 0.8.dp,
                    color = if (isSelected) GoldPrimary else GoldOutline
                ),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp)
                    .clickable { viewModel.selectDeck(deck.id) }
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(52.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(DarkCardBg)
                                .border(0.8.dp, GoldOutline, RoundedCornerShape(8.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            if (!deck.coverImageUrl.isNull_or_blank()) {
                                AsyncImage(
                                    model = deck.coverImageUrl,
                                    contentDescription = deck.name,
                                    modifier = Modifier.fillMaxSize(),
                                    contentScale = ContentScale.Crop
                                )
                            } else {
                                Icon(
                                    imageVector = Icons.Default.Style,
                                    contentDescription = null,
                                    tint = if (isSelected) GoldPrimary else TextMuted
                                )
                            }
                        }

                        Spacer(modifier = Modifier.width(14.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = deck.name,
                                    color = TextPrimary,
                                    fontSize = 16.sp,
                                    fontFamily = FontFamily.Serif,
                                    fontWeight = FontWeight.Bold
                                )
                                if (isSelected) {
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(4.dp))
                                            .background(GoldPrimary.copy(alpha = 0.2f))
                                            .padding(horizontal = 6.dp, vertical = 2.dp)
                                    ) {
                                        Text(
                                            text = "ACTIVE",
                                            color = GoldLight,
                                            fontSize = 9.sp,
                                            fontFamily = FontFamily.Serif,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }

                            Text(
                                text = "Created by: ${deck.author}",
                                color = TextSecondary,
                                fontSize = 12.sp,
                                modifier = Modifier.padding(top = 2.dp)
                            )

                            Text(
                                text = deck.description,
                                color = TextMuted,
                                fontSize = 12.sp,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.padding(top = 4.dp)
                            )
                        }

                        if (!deck.isDefault) {
                            IconButton(onClick = { viewModel.deleteCustomDeck(deck.id) }) {
                                Icon(
                                    imageVector = Icons.Default.Delete,
                                    contentDescription = "Delete Deck",
                                    tint = TextMuted
                                )
                            }
                        }
                    }

                    if (!deck.isDefault) {
                        Spacer(modifier = Modifier.height(10.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.End
                        ) {
                            OutlinedButton(
                                onClick = {
                                    editingDeckId = deck.id
                                    deckName = deck.name
                                    deckAuthor = deck.author
                                    deckDescription = deck.description
                                    deckCoverUrl = deck.coverImageUrl ?: ""
                                    cardMappings.clear()
                                    showAddDeckSheet = true
                                },
                                shape = RoundedCornerShape(6.dp),
                                border = androidx.compose.foundation.BorderStroke(0.8.dp, GoldAccent),
                                colors = ButtonDefaults.outlinedButtonColors(contentColor = GoldLight)
                            ) {
                                Icon(
                                    Icons.Default.Edit,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Edit Deck & Cards", fontSize = 12.sp)
                            }
                        }
                    }
                }
            }
        }
    }

    // Modal Bottom Sheet to Add or Edit Local Deck
    if (showAddDeckSheet) {
        ModalBottomSheet(
            onDismissRequest = { showAddDeckSheet = false },
            containerColor = DarkSurface,
            scrimColor = DarkBackground.copy(alpha = 0.85f)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp)
                    .padding(bottom = 32.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                Text(
                    text = if (editingDeckId == null) "Add Custom Local Deck" else "Edit Deck & Card Images",
                    color = GoldLight,
                    fontSize = 20.sp,
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "Automatically load card images by bundle folder, or customize individual cards separately.",
                    color = TextSecondary,
                    fontSize = 12.5.sp,
                    modifier = Modifier.padding(top = 4.dp, bottom = 16.dp)
                )

                // Basic Deck Fields
                OutlinedTextField(
                    value = deckName,
                    onValueChange = { deckName = it },
                    label = { Text("Deck Name (e.g. Zalewski Tarot)", color = TextMuted) },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = GoldPrimary,
                        unfocusedBorderColor = GoldOutline,
                        focusedContainerColor = DarkSurfaceVariant,
                        unfocusedContainerColor = DarkSurfaceVariant
                    ),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(10.dp))

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = deckAuthor,
                        onValueChange = { deckAuthor = it },
                        label = { Text("Author / Illustrator", color = TextMuted) },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = GoldPrimary,
                            unfocusedBorderColor = GoldOutline,
                            focusedContainerColor = DarkSurfaceVariant,
                            unfocusedContainerColor = DarkSurfaceVariant
                        ),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.weight(1f)
                    )

                    OutlinedTextField(
                        value = deckCoverUrl,
                        onValueChange = { deckCoverUrl = it },
                        label = { Text("Cover Image URI/URL", color = TextMuted) },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = GoldPrimary,
                            unfocusedBorderColor = GoldOutline,
                            focusedContainerColor = DarkSurfaceVariant,
                            unfocusedContainerColor = DarkSurfaceVariant
                        ),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.weight(1f)
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = deckDescription,
                    onValueChange = { deckDescription = it },
                    label = { Text("Description / Theme", color = TextMuted) },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = GoldPrimary,
                        unfocusedBorderColor = GoldOutline,
                        focusedContainerColor = DarkSurfaceVariant,
                        unfocusedContainerColor = DarkSurfaceVariant
                    ),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(20.dp))

                /* ========================================================================
                   SECTION 1: BUNDLE IMPORT (Auto-get cards by name in card bundle)
                   ======================================================================== */
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF1E1A2E)),
                    border = androidx.compose.foundation.BorderStroke(1.dp, GoldPrimary),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.PhotoLibrary,
                                contentDescription = null,
                                tint = GoldPrimary,
                                modifier = Modifier.size(22.dp)
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = "BUNDLE CARDS AUTO-IMPORT",
                                color = GoldLight,
                                fontSize = 13.sp,
                                fontFamily = FontFamily.Serif,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 1.2.sp
                            )
                        }

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = "Select your card bundle images or folder (e.g. zalewski_cards/disks/01.png, PS.png, KN.png, QU.png, KI.png, majors/00.png). The app automatically maps them by card name!",
                            color = TextSecondary,
                            fontSize = 11.5.sp,
                            lineHeight = 16.sp
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Button(
                            onClick = {
                                bundlePickerLauncher.launch("image/*")
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = GoldPrimary),
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Icon(
                                imageVector = Icons.Default.FolderOpen,
                                contentDescription = null,
                                tint = DarkBackground,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Select Cards Bundle / Multiple Images",
                                color = DarkBackground,
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp
                            )
                        }

                        // Display Auto-Map Matching Status
                        Spacer(modifier = Modifier.height(12.dp))
                        val mappedCount = cardMappings.size
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(8.dp))
                                .background(
                                    if (mappedCount > 0) Color(0xFF1B3826) else DarkSurfaceVariant
                                )
                                .border(
                                    width = 1.dp,
                                    color = if (mappedCount > 0) Color(0xFF4CAF50) else GoldOutline,
                                    shape = RoundedCornerShape(8.dp)
                                )
                                .padding(12.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = if (mappedCount > 0) Icons.Default.Check else Icons.Default.AutoAwesome,
                                    contentDescription = null,
                                    tint = if (mappedCount > 0) Color(0xFF81C784) else GoldAccent,
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(modifier = Modifier.width(10.dp))
                                Column {
                                    Text(
                                        text = if (mappedCount > 0) "$mappedCount / 78 Cards Auto-Mapped!" else "No bundle cards selected yet",
                                        color = if (mappedCount > 0) Color(0xFFE8F5E9) else TextMuted,
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                    if (mappedCount > 0) {
                                        Text(
                                            text = "References recognized: Majors (00..21), Disks/Pentacles (01..10, PS, KN, QU, KI), Cups, Swords, Wands.",
                                            color = TextSecondary,
                                            fontSize = 11.sp,
                                            modifier = Modifier.padding(top = 2.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                /* ========================================================================
                   SECTION 2: SEPARATE INDIVIDUAL CARD CUSTOMIZATION (78 Cards)
                   ======================================================================== */
                Text(
                    text = "INDIVIDUAL CARD CUSTOMIZATION",
                    color = GoldAccent,
                    fontSize = 12.sp,
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.5.sp
                )

                Text(
                    text = "Pick or enter an image individually for any specific card.",
                    color = TextMuted,
                    fontSize = 11.5.sp,
                    modifier = Modifier.padding(top = 2.dp, bottom = 10.dp)
                )

                // Suit Filter Chips
                val suitsList = listOf(
                    "ALL" to "All (78)",
                    "MAJOR" to "Majors",
                    "PENTACLES" to "Disks/Pentacles",
                    "CUPS" to "Cups",
                    "SWORDS" to "Swords",
                    "WANDS" to "Wands"
                )

                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    items(suitsList) { (suitKey, label) ->
                        val isSelected = selectedSuitFilter == suitKey
                        FilterChip(
                            selected = isSelected,
                            onClick = { selectedSuitFilter = suitKey },
                            label = { Text(label, fontSize = 11.5.sp) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = GoldPrimary,
                                selectedLabelColor = DarkBackground,
                                containerColor = DarkSurfaceVariant,
                                labelColor = TextSecondary
                            )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Display Cards for individual selection
                val filteredCards = defaultReferenceCards.filter {
                    when (selectedSuitFilter) {
                        "ALL" -> true
                        else -> it.suit == selectedSuitFilter
                    }
                }

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(340.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(DarkCardBg)
                        .border(1.dp, GoldOutline, RoundedCornerShape(10.dp))
                        .padding(8.dp)
                        .verticalScroll(rememberScrollState())
                ) {
                    filteredCards.forEach { card ->
                        val currentImageUri = cardMappings[card.name]

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp, horizontal = 6.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(DarkSurface)
                                .border(0.5.dp, GoldOutline.copy(alpha = 0.5f), RoundedCornerShape(8.dp))
                                .padding(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            // Thumbnail Preview
                            Box(
                                modifier = Modifier
                                    .size(38.dp, 56.dp)
                                    .clip(RoundedCornerShape(4.dp))
                                    .background(DarkBackground)
                                    .border(0.5.dp, GoldOutline, RoundedCornerShape(4.dp)),
                                contentAlignment = Alignment.Center
                            ) {
                                if (!currentImageUri.isNull_or_blank()) {
                                    AsyncImage(
                                        model = currentImageUri,
                                        contentDescription = card.name,
                                        modifier = Modifier.fillMaxSize(),
                                        contentScale = ContentScale.Crop
                                    )
                                } else {
                                    Icon(
                                        imageVector = Icons.Default.Image,
                                        contentDescription = null,
                                        tint = TextMuted,
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.width(12.dp))

                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = card.name,
                                    color = GoldLight,
                                    fontSize = 13.sp,
                                    fontFamily = FontFamily.Serif,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = if (!currentImageUri.isNull_or_blank()) "✓ Custom Image Set" else "Default Vector Graphic",
                                    color = if (!currentImageUri.isNull_or_blank()) Color(0xFF81C784) else TextMuted,
                                    fontSize = 10.5.sp
                                )
                            }

                            // Individual Card Image Actions
                            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                Button(
                                    onClick = {
                                        pickingCardName = card.name
                                        singleCardPickerLauncher.launch("image/*")
                                    },
                                    colors = ButtonDefaults.buttonColors(containerColor = GoldPrimary),
                                    shape = RoundedCornerShape(6.dp),
                                    contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp),
                                    modifier = Modifier.height(30.dp)
                                ) {
                                    Text("Pick", fontSize = 11.sp, color = DarkBackground, fontWeight = FontWeight.Bold)
                                }

                                if (!currentImageUri.isNull_or_blank()) {
                                    IconButton(
                                        onClick = { cardMappings.remove(card.name) },
                                        modifier = Modifier.size(30.dp)
                                    ) {
                                        Icon(
                                            Icons.Default.Clear,
                                            contentDescription = "Clear Image",
                                            tint = TextMuted,
                                            modifier = Modifier.size(16.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // SAVE / CREATE DECK BUTTON
                Button(
                    onClick = {
                        if (deckName.isNotBlank()) {
                            val idToEdit = editingDeckId
                            if (idToEdit != null) {
                                viewModel.updateCustomDeck(
                                    deckId = idToEdit,
                                    name = deckName,
                                    author = deckAuthor,
                                    description = deckDescription,
                                    coverImageUrl = deckCoverUrl.ifBlank { null },
                                    cardMappings = cardMappings.toMap(),
                                    onComplete = {
                                        showAddDeckSheet = false
                                    }
                                )
                            } else {
                                viewModel.createLocalDeck(
                                    name = deckName,
                                    author = deckAuthor,
                                    description = deckDescription,
                                    coverImageUrl = deckCoverUrl.ifBlank { null },
                                    cardMappings = cardMappings.toMap(),
                                    onComplete = {
                                        showAddDeckSheet = false
                                    }
                                )
                            }
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = GoldPrimary),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                ) {
                    Text(
                        text = if (editingDeckId == null) "Create & Import Local Deck" else "Save Deck & Cards Changes",
                        color = DarkBackground,
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp
                    )
                }
            }
        }
    }
}

private fun String?.isNull_or_blank(): Boolean {
    return this == null || this.isBlank()
}
