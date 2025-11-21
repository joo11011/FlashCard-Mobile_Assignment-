package com.example.flashcard

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface FlashcardDao {
    @Insert
    suspend fun insert(flashcard: Flashcard)

    @Query("SELECT DISTINCT category FROM flashs")
    suspend fun getCategories(): List<String>

    @Query("SELECT * FROM flashs WHERE category = :cat ORDER BY RANDOM() LIMIT 1")
    suspend fun getRandomCardByCategory(cat: String): Flashcard?
}