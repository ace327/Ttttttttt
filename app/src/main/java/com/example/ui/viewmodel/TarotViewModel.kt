package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.db.AppDatabase
import com.example.data.db.CardEntity
import com.example.data.db.DeckEntity
import com.example.data.db.ReadingEntity
import com.example.data.seed.TarotSeedData
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class TarotViewModel(application: Application) : AndroidViewModel(application) {

    private val db = AppDatabase.getInstance(application)
    private val dao = db.tarotDao()

    val allDecks: StateFlow<List<DeckEntity>> = dao.getAllDecks()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _selectedDeckId = MutableStateFlow<Long>(1L)
    val selectedDeckId: StateFlow<Long> = _selectedDeckId.asStateFlow()

    private val _selectedSuit = MutableStateFlow("PENTACLES")
    val selectedSuit: StateFlow<String> = _selectedSuit.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedCardForDetail = MutableStateFlow<CardEntity?>(null)
    val selectedCardForDetail: StateFlow<CardEntity?> = _selectedCardForDetail.asStateFlow()

    private val _currentDeck = MutableStateFlow<DeckEntity?>(null)
    val currentDeck: StateFlow<DeckEntity?> = _currentDeck.asStateFlow()

    // Cards list reacting to selected deck and suit filter
    val currentSuitCards: StateFlow<List<CardEntity>> = combine(
        selectedDeckId,
        selectedSuit,
        searchQuery
    ) { deckId, suit, query ->
        Triple(deckId, suit, query)
    }.flatMapLatest { (deckId, suit, query) ->
        dao.getCardsByDeckAndSuit(deckId, suit)
    }.combine(searchQuery) { cards, query ->
        if (query.isBlank()) {
            cards
        } else {
            cards.filter {
                it.name.contains(query, ignoreCase = true) ||
                        it.keywords.contains(query, ignoreCase = true) ||
                        it.uprightMeaning.contains(query, ignoreCase = true)
            }
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // All readings history
    val allReadings: StateFlow<List<ReadingEntity>> = dao.getAllReadings()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Bookmarked favorite cards
    val favoriteCards: StateFlow<List<CardEntity>> = dao.getFavoriteCards()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    init {
        viewModelScope.launch(Dispatchers.IO) {
            // Seed default deck if empty
            val defaultDeck = dao.getDefaultDeck()
            if (defaultDeck == null) {
                val deckId = dao.insertDeck(TarotSeedData.DEFAULT_DECK)
                val cards = TarotSeedData.getDefaultCards(deckId)
                dao.insertCards(cards)
                _selectedDeckId.value = deckId
                _currentDeck.value = TarotSeedData.DEFAULT_DECK.copy(id = deckId)
            } else {
                _selectedDeckId.value = defaultDeck.id
                _currentDeck.value = defaultDeck
            }
        }
    }

    fun selectDeck(deckId: Long) {
        _selectedDeckId.value = deckId
        viewModelScope.launch(Dispatchers.IO) {
            val deck = dao.getDeckById(deckId)
            _currentDeck.value = deck
        }
    }

    fun selectSuit(suit: String) {
        _selectedSuit.value = suit.uppercase()
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun openCardDetail(card: CardEntity) {
        _selectedCardForDetail.value = card
    }

    fun closeCardDetail() {
        _selectedCardForDetail.value = null
    }

    fun toggleFavoriteCard(card: CardEntity) {
        viewModelScope.launch(Dispatchers.IO) {
            val updated = card.copy(isFavorite = !card.isFavorite)
            dao.updateCard(updated)
            if (_selectedCardForDetail.value?.id == card.id) {
                _selectedCardForDetail.value = updated
            }
        }
    }

    // Add custom local deck with card image mappings
    fun createLocalDeck(
        name: String,
        author: String,
        description: String,
        coverImageUrl: String? = null,
        cardMappings: Map<String, String> = emptyMap(),
        onComplete: (Long) -> Unit
    ) {
        viewModelScope.launch(Dispatchers.IO) {
            val newDeck = DeckEntity(
                name = name,
                author = author.ifBlank { "Custom Creator" },
                description = description.ifBlank { "Personal local tarot deck collection." },
                isDefault = false,
                coverImageUrl = coverImageUrl ?: cardMappings.values.firstOrNull()
            )
            val newDeckId = dao.insertDeck(newDeck)
            // Auto-populate with standard 78 cards template for custom deck
            val seedCards = TarotSeedData.getDefaultCards(newDeckId).map { card ->
                val mappedImage = cardMappings[card.name]
                if (!mappedImage.isNullOrBlank()) {
                    card.copy(imageUrl = mappedImage)
                } else if (!coverImageUrl.isNull_or_blank()) {
                    card.copy(imageUrl = coverImageUrl)
                } else card
            }
            dao.insertCards(seedCards)

            withContext(Dispatchers.Main) {
                selectDeck(newDeckId)
                onComplete(newDeckId)
            }
        }
    }

    // Update existing custom deck details and card mappings
    fun updateCustomDeck(
        deckId: Long,
        name: String,
        author: String,
        description: String,
        coverImageUrl: String?,
        cardMappings: Map<String, String>,
        onComplete: () -> Unit
    ) {
        viewModelScope.launch(Dispatchers.IO) {
            val existingDeck = dao.getDeckById(deckId) ?: return@launch
            val updatedDeck = existingDeck.copy(
                name = name,
                author = author,
                description = description,
                coverImageUrl = coverImageUrl ?: cardMappings.values.firstOrNull() ?: existingDeck.coverImageUrl
            )
            dao.updateDeck(updatedDeck)

            if (cardMappings.isNotEmpty()) {
                val existingCards = dao.getCardsByDeckList(deckId)
                for (card in existingCards) {
                    val newImg = cardMappings[card.name]
                    if (newImg != null && newImg != card.imageUrl) {
                        dao.updateCard(card.copy(imageUrl = newImg))
                    }
                }
            }

            withContext(Dispatchers.Main) {
                selectDeck(deckId)
                onComplete()
            }
        }
    }

    // Update a single card's image
    fun updateCardImage(cardId: Long, newImageUrl: String?) {
        viewModelScope.launch(Dispatchers.IO) {
            val card = dao.getCardById(cardId) ?: return@launch
            dao.updateCard(card.copy(imageUrl = newImageUrl))
            if (_selectedCardForDetail.value?.id == cardId) {
                _selectedCardForDetail.value = card.copy(imageUrl = newImageUrl)
            }
        }
    }

    // Get cards flow for a given deck ID
    fun getCardsFlowForDeck(deckId: Long) = dao.getCardsByDeck(deckId)

    // Delete custom local deck
    fun deleteCustomDeck(deckId: Long) {
        viewModelScope.launch(Dispatchers.IO) {
            dao.deleteCustomDeck(deckId)
            val defaultDeck = dao.getDefaultDeck()
            if (defaultDeck != null) {
                selectDeck(defaultDeck.id)
            }
        }
    }

    // Save a new Tarot Reading
    fun saveReading(
        spreadType: String,
        question: String,
        cardIds: List<Long>,
        cardOrientations: List<String>,
        notes: String,
        aiInsight: String
    ) {
        viewModelScope.launch(Dispatchers.IO) {
            val reading = ReadingEntity(
                spreadType = spreadType,
                question = question.ifBlank { "General Guidance" },
                cardIds = cardIds.joinToString(","),
                cardOrientations = cardOrientations.joinToString(","),
                notes = notes,
                aiInsight = aiInsight
            )
            dao.insertReading(reading)
        }
    }

    private fun String?.isNull_or_blank(): Boolean {
        return this == null || this.isBlank()
    }
}
