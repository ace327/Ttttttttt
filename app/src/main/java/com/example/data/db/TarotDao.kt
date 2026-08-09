package com.example.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface TarotDao {
    // Deck queries
    @Query("SELECT * FROM decks ORDER BY isDefault DESC, createdAt ASC")
    fun getAllDecks(): Flow<List<DeckEntity>>

    @Query("SELECT * FROM decks WHERE id = :deckId LIMIT 1")
    suspend fun getDeckById(deckId: Long): DeckEntity?

    @Query("SELECT * FROM decks WHERE isDefault = 1 LIMIT 1")
    suspend fun getDefaultDeck(): DeckEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDeck(deck: DeckEntity): Long

    @Update
    suspend fun updateDeck(deck: DeckEntity)

    @Query("DELETE FROM decks WHERE id = :deckId AND isDefault = 0")
    suspend fun deleteCustomDeck(deckId: Long)

    // Card queries
    @Query("SELECT * FROM cards WHERE deckId = :deckId ORDER BY rankNumber ASC")
    fun getCardsByDeck(deckId: Long): Flow<List<CardEntity>>

    @Query("SELECT * FROM cards WHERE deckId = :deckId")
    suspend fun getCardsByDeckList(deckId: Long): List<CardEntity>

    @Query("SELECT * FROM cards WHERE deckId = :deckId AND suit = :suit ORDER BY rankNumber ASC")
    fun getCardsByDeckAndSuit(deckId: Long, suit: String): Flow<List<CardEntity>>

    @Query("SELECT * FROM cards WHERE id = :cardId LIMIT 1")
    suspend fun getCardById(cardId: Long): CardEntity?

    @Query("SELECT * FROM cards WHERE isFavorite = 1")
    fun getFavoriteCards(): Flow<List<CardEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCard(card: CardEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCards(cards: List<CardEntity>)

    @Update
    suspend fun updateCard(card: CardEntity)

    // Reading queries
    @Query("SELECT * FROM readings ORDER BY date DESC")
    fun getAllReadings(): Flow<List<ReadingEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReading(reading: ReadingEntity): Long

    @Query("DELETE FROM readings WHERE id = :readingId")
    suspend fun deleteReading(readingId: Long)
}
