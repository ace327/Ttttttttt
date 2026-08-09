package com.example.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "decks")
data class DeckEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val author: String,
    val description: String,
    val isDefault: Boolean = false,
    val coverImageUrl: String? = null,
    val createdAt: Long = System.currentTimeMillis()
)
