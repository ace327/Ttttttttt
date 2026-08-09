package com.example.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "readings")
data class ReadingEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val date: Long = System.currentTimeMillis(),
    val spreadType: String, // "Daily Draw", "3-Card Timeline", "Love & Relationships", "Custom Spread"
    val question: String,
    val cardIds: String, // Comma-separated card IDs
    val cardOrientations: String, // Comma-separated "upright"/"reversed"
    val notes: String = "",
    val aiInsight: String = ""
)
