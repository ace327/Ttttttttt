package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BubbleChart
import androidx.compose.material.icons.filled.BusinessCenter
import androidx.compose.material.icons.filled.CompassCalibration
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.FormatQuote
import androidx.compose.material.icons.filled.GridOn
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.NightsStay
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Style
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material.icons.filled.Wallet
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.db.CardEntity
import com.example.data.seed.SpreadData
import com.example.data.seed.TarotSpread
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import com.example.ui.components.CardsSpreadGrid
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

@Composable
fun ReadingsScreen(
    viewModel: TarotViewModel
) {
    val cards by viewModel.currentSuitCards.collectAsState()
    val readingsHistory by viewModel.allReadings.collectAsState()

    // 5-Step Reading Flow state
    var currentStep by remember { mutableStateOf(1) }
    var selectedCategory by remember { mutableStateOf(SpreadData.categories.first()) }
    var selectedSpread by remember { mutableStateOf(SpreadData.ALL_SPREADS.first()) }
    var userQuestion by remember { mutableStateOf("") }
    var shuffleCount by remember { mutableStateOf(0) }
    var drawnCards by remember { mutableStateOf<List<CardEntity>>(emptyList()) }
    var flippedCardIndices by remember { mutableStateOf<Set<Int>>(emptySet()) }
    var isReadingSaved by remember { mutableStateOf(false) }

    // Search query inside Step 2
    var spreadSearchQuery by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground)
    ) {
        // Step Top Navigation Bar
        StepHeaderBar(
            currentStep = currentStep,
            onBackClicked = {
                if (currentStep > 1) {
                    currentStep -= 1
                }
            }
        )

        Divider(color = GoldOutline.copy(alpha = 0.4f), thickness = 0.8.dp)

        Box(
            modifier = Modifier
                .fillMaxSize()
                .weight(1f)
        ) {
            when (currentStep) {
                1 -> Step1ChooseTopic(
                    categories = SpreadData.categories,
                    onCategorySelected = { category ->
                        selectedCategory = category
                        currentStep = 2
                    }
                )
                2 -> Step2PickSpread(
                    category = selectedCategory,
                    searchQuery = spreadSearchQuery,
                    onSearchQueryChanged = { spreadSearchQuery = it },
                    onSpreadSelected = { spread ->
                        selectedSpread = spread
                        currentStep = 3
                    }
                )
                3 -> Step3TypeQuestion(
                    selectedSpread = selectedSpread,
                    question = userQuestion,
                    onQuestionChanged = { userQuestion = it },
                    onNextClicked = {
                        shuffleCount = 0
                        currentStep = 4
                    }
                )
                4 -> Step4ShuffleCards(
                    selectedSpread = selectedSpread,
                    shuffleCount = shuffleCount,
                    onShuffleClicked = { shuffleCount += 1 },
                    onDrawCardsClicked = {
                        if (cards.isNotEmpty()) {
                            drawnCards = cards.shuffled().take(selectedSpread.cardCount)
                            flippedCardIndices = emptySet()
                            isReadingSaved = false
                            currentStep = 5
                        }
                    }
                )
                5 -> Step5RevealCards(
                    viewModel = viewModel,
                    selectedSpread = selectedSpread,
                    question = userQuestion,
                    drawnCards = drawnCards,
                    flippedIndices = flippedCardIndices,
                    isReadingSaved = isReadingSaved,
                    onCardToggled = { index ->
                        flippedCardIndices = if (flippedCardIndices.contains(index)) {
                            flippedCardIndices - index
                        } else {
                            flippedCardIndices + index
                        }
                    },
                    onSaveReading = {
                        viewModel.saveReading(
                            spreadType = selectedSpread.name,
                            question = userQuestion.ifBlank { "General Guidance for ${selectedSpread.name}" },
                            cardIds = drawnCards.map { it.id },
                            cardOrientations = drawnCards.map { "upright" },
                            notes = "Cast spread with ${selectedSpread.cardCount} cards.",
                            aiInsight = "Deep energies revealed for ${selectedSpread.name}."
                        )
                        isReadingSaved = true
                    },
                    onNewReadingClicked = {
                        currentStep = 1
                        userQuestion = ""
                        drawnCards = emptyList()
                        flippedCardIndices = emptySet()
                    }
                )
            }
        }
    }
}

@Composable
fun StepHeaderBar(
    currentStep: Int,
    onBackClicked: () -> Unit
) {
    val stepTitle = when (currentStep) {
        1 -> "Choose a Topic"
        2 -> "Pick a Spread"
        3 -> "Type your question"
        4 -> "Shuffle Cards"
        5 -> "Reveal your cards"
        else -> "Tarot Reading"
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.Black)
            .padding(horizontal = 8.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (currentStep > 1) {
            IconButton(onClick = onBackClicked) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Back",
                    tint = Color.White
                )
            }
        } else {
            Spacer(modifier = Modifier.width(48.dp))
        }

        Column(
            modifier = Modifier.weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = stepTitle,
                color = Color.White,
                fontSize = 16.sp,
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(1.dp))
            Text(
                text = "Step: $currentStep / 5",
                color = TextMuted,
                fontSize = 11.sp,
                fontFamily = FontFamily.Serif
            )
        }

        IconButton(onClick = { }) {
            Icon(
                imageVector = Icons.Default.Settings,
                contentDescription = "Settings",
                tint = Color.White
            )
        }
    }
}

/* ========================================================================
   STEP 1: CHOOSE A TOPIC (Screenshot 2)
   ======================================================================== */
@Composable
fun Step1ChooseTopic(
    categories: List<String>,
    onCategorySelected: (String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text(
            text = "SELECT READING TOPIC",
            color = GoldAccent,
            fontSize = 11.sp,
            fontFamily = FontFamily.Serif,
            fontWeight = FontWeight.Bold,
            letterSpacing = 2.sp,
            modifier = Modifier.padding(bottom = 4.dp)
        )

        Text(
            text = "Where do you seek wisdom?",
            color = TextPrimary,
            fontSize = 20.sp,
            fontFamily = FontFamily.Serif
        )

        Spacer(modifier = Modifier.height(16.dp))

        categories.forEach { category ->
            val spreadCount = SpreadData.ALL_SPREADS.count { it.category == category }
            val icon = when (category) {
                "3-Card Spreads" -> Icons.Default.Style
                "Week, Month & Moon" -> Icons.Default.NightsStay
                "Love & Relationships" -> Icons.Default.Favorite
                "Finances" -> Icons.Default.Wallet
                "Career & Business" -> Icons.Default.BusinessCenter
                "Health" -> Icons.Default.FitnessCenter
                "Open & Misc" -> Icons.Default.CompassCalibration
                else -> Icons.Default.AutoAwesome
            }

            Card(
                colors = CardDefaults.cardColors(containerColor = DarkSurface),
                border = androidx.compose.foundation.BorderStroke(1.dp, GoldOutline),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp)
                    .clickable { onCategorySelected(category) }
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(42.dp)
                                .clip(CircleShape)
                                .background(GoldPrimary.copy(alpha = 0.15f))
                                .border(0.8.dp, GoldOutline, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = icon,
                                contentDescription = null,
                                tint = GoldPrimary,
                                modifier = Modifier.size(20.dp)
                            )
                        }

                        Spacer(modifier = Modifier.width(14.dp))

                        Column {
                            Text(
                                text = category,
                                color = GoldLight,
                                fontSize = 16.sp,
                                fontFamily = FontFamily.Serif,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = "$spreadCount Spreads Available",
                                color = TextMuted,
                                fontSize = 12.sp,
                                fontFamily = FontFamily.Serif
                            )
                        }
                    }

                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .background(DarkCardBg)
                            .padding(horizontal = 10.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = "Explore ›",
                            color = GoldAccent,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

/* ========================================================================
   STEP 2: PICK A SPREAD (Screenshots 3, 4, 5)
   ======================================================================== */
@Composable
fun Step2PickSpread(
    category: String,
    searchQuery: String,
    onSearchQueryChanged: (String) -> Unit,
    onSpreadSelected: (TarotSpread) -> Unit
) {
    val filteredSpreads = remember(category, searchQuery) {
        SpreadData.ALL_SPREADS.filter { spread ->
            spread.category == category &&
                    (searchQuery.isBlank() || spread.name.contains(searchQuery, ignoreCase = true))
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Search Input Bar
        OutlinedTextField(
            value = searchQuery,
            onValueChange = onSearchQueryChanged,
            placeholder = { Text("Search spreads in $category...", color = TextMuted, fontSize = 12.5.sp) },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = GoldPrimary) },
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = GoldPrimary,
                unfocusedBorderColor = GoldOutline,
                focusedContainerColor = DarkSurface,
                unfocusedContainerColor = DarkSurface
            ),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(14.dp))

        Text(
            text = "${filteredSpreads.size} Spreads in $category",
            color = GoldAccent,
            fontSize = 11.sp,
            fontFamily = FontFamily.Serif,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.5.sp
        )

        Spacer(modifier = Modifier.height(10.dp))

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(filteredSpreads) { spread ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = DarkSurface),
                    border = androidx.compose.foundation.BorderStroke(1.dp, GoldOutline),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onSpreadSelected(spread) }
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.Top,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            // Left Card Graphic Silhouette
                            Box(
                                modifier = Modifier
                                    .size(width = 54.dp, height = 68.dp)
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(DarkCardBg)
                                    .border(0.8.dp, GoldOutline, RoundedCornerShape(8.dp)),
                                contentAlignment = Alignment.Center
                            ) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Icon(
                                        imageVector = Icons.Default.GridOn,
                                        contentDescription = null,
                                        tint = GoldPrimary,
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = "${spread.cardCount} CARDS",
                                        color = GoldAccent,
                                        fontSize = 8.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.width(14.dp))

                            // Spread Title and Description
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = spread.name,
                                    color = GoldLight,
                                    fontSize = 16.sp,
                                    fontFamily = FontFamily.Serif,
                                    fontWeight = FontWeight.Bold
                                )

                                Spacer(modifier = Modifier.height(4.dp))

                                Text(
                                    text = spread.description,
                                    color = TextSecondary,
                                    fontSize = 12.sp,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Divider(color = GoldOutline.copy(alpha = 0.3f), thickness = 0.6.dp)

                        Spacer(modifier = Modifier.height(8.dp))

                        // Bottom Metrics Bar (Like, Heart, Star, More) matching screenshot
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.ThumbUp, contentDescription = null, tint = TextMuted, modifier = Modifier.size(13.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(text = "${spread.likesCount}", color = TextMuted, fontSize = 11.sp)

                                Spacer(modifier = Modifier.width(16.dp))

                                Icon(Icons.Default.Favorite, contentDescription = null, tint = Color(0xFFE53935), modifier = Modifier.size(13.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(text = "${spread.heartsCount}", color = TextMuted, fontSize = 11.sp)
                            }

                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Star, contentDescription = null, tint = GoldAccent, modifier = Modifier.size(14.dp))
                                Spacer(modifier = Modifier.width(12.dp))
                                Icon(Icons.Default.MoreVert, contentDescription = null, tint = TextMuted, modifier = Modifier.size(16.dp))
                            }
                        }
                    }
                }
            }
        }
    }
}

/* ========================================================================
   STEP 3: TYPE YOUR QUESTION (Screenshot 6)
   ======================================================================== */
@Composable
fun Step3TypeQuestion(
    selectedSpread: TarotSpread,
    question: String,
    onQuestionChanged: (String) -> Unit,
    onNextClicked: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        // Selected Spread Header Card
        Card(
            colors = CardDefaults.cardColors(containerColor = DarkSurface),
            border = androidx.compose.foundation.BorderStroke(1.dp, GoldPrimary),
            shape = RoundedCornerShape(14.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = selectedSpread.name,
                        color = GoldLight,
                        fontSize = 18.sp,
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = "${selectedSpread.cardCount} Cards Spread • ${selectedSpread.category}",
                        color = TextMuted,
                        fontSize = 12.sp
                    )
                }

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(DarkCardBg)
                        .padding(horizontal = 10.dp, vertical = 4.dp)
                ) {
                    Text("More", color = GoldAccent, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Tarot Reading Tips Section matching Screenshot 6
        Card(
            colors = CardDefaults.cardColors(containerColor = DarkSurfaceVariant),
            border = androidx.compose.foundation.BorderStroke(0.8.dp, GoldOutline),
            shape = RoundedCornerShape(14.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Tarot Reading Tips",
                    color = GoldLight,
                    fontSize = 15.sp,
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Tip 1: Focus on yourself
                Row(modifier = Modifier.padding(vertical = 4.dp)) {
                    Icon(Icons.Default.Psychology, contentDescription = null, tint = GoldPrimary, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text("Focus on yourself", color = GoldAccent, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                        Text(
                            "Ask from your perspective. Instead of \"What does my partner feel?\", try \"How can I improve this relationship?\"",
                            color = TextSecondary,
                            fontSize = 11.5.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Tip 2: Seek guidance, not predictions
                Row(modifier = Modifier.padding(vertical = 4.dp)) {
                    Icon(Icons.Default.CompassCalibration, contentDescription = null, tint = GoldPrimary, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text("Seek guidance, not predictions", color = GoldAccent, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                        Text(
                            "Tarot provides insight. Swap \"Will I get the job?\" with \"What can I do to boost my chances?\"",
                            color = TextSecondary,
                            fontSize = 11.5.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Tip 3: Be clear and specific
                Row(modifier = Modifier.padding(vertical = 4.dp)) {
                    Icon(Icons.Default.Lightbulb, contentDescription = null, tint = GoldPrimary, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text("Be clear and specific", color = GoldAccent, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                        Text(
                            "Instead of \"What's in store for love?\", ask \"How can I attract a loving relationship?\"",
                            color = TextSecondary,
                            fontSize = 11.5.sp
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Question Input Card
        Text(
            text = "YOUR INTENTION OR QUESTION",
            color = GoldAccent,
            fontSize = 11.sp,
            fontFamily = FontFamily.Serif,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.5.sp,
            modifier = Modifier.padding(bottom = 6.dp)
        )

        OutlinedTextField(
            value = question,
            onValueChange = onQuestionChanged,
            placeholder = { Text("Type something if you wish... E.g. What should I focus on right now?", color = TextMuted, fontSize = 12.5.sp) },
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = GoldPrimary,
                unfocusedBorderColor = GoldOutline,
                focusedContainerColor = DarkSurface,
                unfocusedContainerColor = DarkSurface
            ),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))

        // CTA Button: Next
        Button(
            onClick = onNextClicked,
            colors = ButtonDefaults.buttonColors(containerColor = GoldPrimary),
            shape = RoundedCornerShape(10.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Next",
                color = DarkBackground,
                fontSize = 16.sp,
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

/* ========================================================================
   STEP 4: SHUFFLE CARDS
   ======================================================================== */
@Composable
fun Step4ShuffleCards(
    selectedSpread: TarotSpread,
    shuffleCount: Int,
    onShuffleClicked: () -> Unit,
    onDrawCardsClicked: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = Icons.Default.AutoAwesome,
            contentDescription = null,
            tint = GoldPrimary,
            modifier = Modifier.size(36.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "SHUFFLE & CUT THE DECK",
            color = GoldAccent,
            fontSize = 12.sp,
            fontFamily = FontFamily.Serif,
            fontWeight = FontWeight.Bold,
            letterSpacing = 2.sp
        )

        Text(
            text = selectedSpread.name,
            color = GoldLight,
            fontSize = 22.sp,
            fontFamily = FontFamily.Serif,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Card Deck Fan Graphic
        Box(
            modifier = Modifier
                .width(200.dp)
                .height(260.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFF282142),
                            Color(0xFF18132A),
                            Color(0xFF0F0B1E)
                        )
                    )
                )
                .border(1.5.dp, GoldPrimary, RoundedCornerShape(16.dp))
                .clickable { onShuffleClicked() },
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(
                    imageVector = Icons.Default.Style,
                    contentDescription = null,
                    tint = GoldLight,
                    modifier = Modifier.size(54.dp)
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = if (shuffleCount == 0) "TAP DECK TO SHUFFLE" else "SHUFFLED $shuffleCount TIMES ✨",
                    color = GoldAccent,
                    fontSize = 11.sp,
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.5.sp,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Button(
                onClick = onShuffleClicked,
                colors = ButtonDefaults.buttonColors(containerColor = DarkSurfaceVariant),
                shape = RoundedCornerShape(10.dp),
                border = androidx.compose.foundation.BorderStroke(0.8.dp, GoldOutline),
                modifier = Modifier.weight(1f)
            ) {
                Text("Shuffle Deck", color = GoldLight, fontFamily = FontFamily.Serif)
            }

            Button(
                onClick = onDrawCardsClicked,
                colors = ButtonDefaults.buttonColors(containerColor = GoldPrimary),
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = "Draw Cards ›",
                    color = DarkBackground,
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

/* ========================================================================
   STEP 5: REVEAL CARDS (Face down cards flip on tap)
   ======================================================================== */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Step5RevealCards(
    viewModel: TarotViewModel,
    selectedSpread: TarotSpread,
    question: String,
    drawnCards: List<CardEntity>,
    flippedIndices: Set<Int>,
    isReadingSaved: Boolean,
    onCardToggled: (Int) -> Unit,
    onSaveReading: () -> Unit,
    onNewReadingClicked: () -> Unit
) {
    var showMoreSheet by remember { mutableStateOf(false) }
    var selectedCardDetail by remember { mutableStateOf<CardEntity?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground)
    ) {
        // Subheader bar with Spread Name and "More" button
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF141418))
                .padding(horizontal = 16.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = selectedSpread.name,
                    color = Color.White,
                    fontSize = 16.sp,
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                if (question.isNotBlank()) {
                    Text(
                        text = "\"$question\"",
                        color = TextMuted,
                        fontSize = 11.5.sp,
                        fontFamily = FontFamily.Serif,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            Box(
                modifier = Modifier
                    .border(1.dp, Color(0xFF888888), RoundedCornerShape(18.dp))
                    .clip(RoundedCornerShape(18.dp))
                    .clickable { showMoreSheet = true }
                    .padding(horizontal = 14.dp, vertical = 4.dp)
            ) {
                Text(
                    text = "More",
                    color = Color.White,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .weight(1f)
                .padding(horizontal = 12.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            // Perfectly aligned cards grid for the selected spread
            CardsSpreadGrid(
                spreadName = selectedSpread.name,
                cardCount = selectedSpread.cardCount,
                drawnCards = drawnCards,
                flippedIndices = flippedIndices,
                onCardClicked = { index ->
                    if (!flippedIndices.contains(index)) {
                        onCardToggled(index)
                    } else {
                        // Open Card detail dialog if already revealed
                        selectedCardDetail = drawnCards.getOrNull(index)
                    }
                },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Bottom Prompt Text from screenshots
            Text(
                text = "When you're ready, tap the cards to reveal them",
                color = Color(0xFFE0E0E0),
                fontSize = 13.5.sp,
                fontFamily = FontFamily.Serif,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 16.dp)
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Revealed Cards Summary List
            if (flippedIndices.isNotEmpty()) {
                Text(
                    text = "REVEALED CARDS",
                    color = GoldAccent,
                    fontSize = 11.sp,
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.5.sp,
                    modifier = Modifier.align(Alignment.Start)
                )

                Spacer(modifier = Modifier.height(8.dp))

                drawnCards.forEachIndexed { index, card ->
                    if (flippedIndices.contains(index)) {
                        val positionTitle = selectedSpread.positions.getOrElse(index) { "Position ${index + 1}" }

                        Card(
                            colors = CardDefaults.cardColors(containerColor = DarkSurface),
                            border = androidx.compose.foundation.BorderStroke(1.dp, GoldOutline),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                                .clickable { viewModel.openCardDetail(card) }
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier
                                        .size(24.dp)
                                        .clip(CircleShape)
                                        .background(GoldPrimary)
                                ) {
                                    Text(
                                        text = "${index + 1}",
                                        color = DarkBackground,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }

                                Spacer(modifier = Modifier.width(12.dp))

                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "$positionTitle: ${card.name}",
                                        color = GoldLight,
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.Bold,
                                        fontFamily = FontFamily.Serif
                                    )
                                    Text(
                                        text = card.uprightMeaning,
                                        color = TextSecondary,
                                        fontSize = 11.5.sp,
                                        maxLines = 2,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
            }

            // Save & Reset Action Row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 24.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Button(
                    onClick = onSaveReading,
                    enabled = !isReadingSaved,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = GoldPrimary,
                        disabledContainerColor = DarkSurfaceVariant
                    ),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = if (isReadingSaved) "Saved ✓" else "Save Reading",
                        color = if (isReadingSaved) TextMuted else DarkBackground,
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold
                    )
                }

                Button(
                    onClick = onNewReadingClicked,
                    colors = ButtonDefaults.buttonColors(containerColor = DarkSurfaceVariant),
                    shape = RoundedCornerShape(10.dp),
                    border = androidx.compose.foundation.BorderStroke(0.8.dp, GoldOutline),
                    modifier = Modifier.weight(1f)
                ) {
                    Text("New Reading", color = GoldLight, fontFamily = FontFamily.Serif)
                }
            }
        }
    }

    // Modal Sheet for "More" details
    if (showMoreSheet) {
        ModalBottomSheet(
            onDismissRequest = { showMoreSheet = false },
            containerColor = DarkSurface,
            contentColor = TextPrimary
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                Text(
                    text = selectedSpread.name,
                    color = GoldLight,
                    fontSize = 20.sp,
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = selectedSpread.description,
                    color = TextSecondary,
                    fontSize = 13.sp,
                    modifier = Modifier.padding(top = 4.dp, bottom = 16.dp)
                )

                Text(
                    text = "CARD POSITIONS (${selectedSpread.cardCount})",
                    color = GoldAccent,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.5.sp
                )

                Spacer(modifier = Modifier.height(8.dp))

                selectedSpread.positions.forEachIndexed { idx, posName ->
                    val card = drawnCards.getOrNull(idx)
                    val isFlipped = flippedIndices.contains(idx)

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "${idx + 1}. $posName",
                            color = GoldLight,
                            fontSize = 14.sp,
                            fontFamily = FontFamily.Serif,
                            fontWeight = FontWeight.Medium,
                            modifier = Modifier.weight(1f)
                        )

                        if (card != null && isFlipped) {
                            Text(
                                text = card.name,
                                color = GoldAccent,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold
                            )
                        } else {
                            Text(
                                text = "Unrevealed",
                                color = TextMuted,
                                fontSize = 12.sp
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }

    // Detail Dialog for clicked revealed card
    if (selectedCardDetail != null) {
        val card = selectedCardDetail!!
        androidx.compose.material3.AlertDialog(
            onDismissRequest = { selectedCardDetail = null },
            containerColor = DarkSurface,
            title = {
                Text(
                    text = card.name,
                    color = GoldLight,
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Column {
                    Text(
                        text = card.uprightMeaning,
                        color = TextPrimary,
                        fontSize = 13.5.sp
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        val c = selectedCardDetail
                        selectedCardDetail = null
                        if (c != null) viewModel.openCardDetail(c)
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = GoldPrimary)
                ) {
                    Text("Full Card Meaning", color = DarkBackground, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                Button(
                    onClick = { selectedCardDetail = null },
                    colors = ButtonDefaults.buttonColors(containerColor = DarkSurfaceVariant)
                ) {
                    Text("Close", color = GoldLight)
                }
            }
        )
    }
}
