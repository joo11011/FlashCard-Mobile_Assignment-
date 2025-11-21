package com.example.flashcard

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity ("flashs")
data class Flashcard(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val question: String,
    val answer: String,
    val category: String
)