package com.example.data.db

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "cards",
    foreignKeys = [
        ForeignKey(
            entity = DeckEntity::class,
            parentColumns = ["id"],
            childColumns = ["deckId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("deckId"), Index("suit")]
)
data class CardEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val deckId: Long,
    val name: String,
    val rankNumber: Int,
    val suit: String, // "MAJOR", "PENTACLES", "SWORDS", "CUPS", "WANDS"
    val rankTitle: String, // "Ace", "Two", "Three", "0", "I", "II"...
    val imageUrl: String? = null,
    val uprightMeaning: String,
    val reversedMeaning: String,
    val description: String,
    val keywords: String,
    val element: String,
    val isFavorite: Boolean = false
)
