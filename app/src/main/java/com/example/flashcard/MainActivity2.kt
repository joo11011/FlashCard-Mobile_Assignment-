package com.example.flashcard

import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity2 : AppCompatActivity() {

    private lateinit var spinnerCategory: Spinner
    private lateinit var btnShowRandom: Button
    private lateinit var tvQuestion: TextView
    private lateinit var btnShowAnswer: Button
    private lateinit var tvAnswer: TextView

    private lateinit var db: AppDatabase
    private var currentFlashcard: Flashcard? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main2)

        db = AppDatabase.getInstance(this)

        spinnerCategory = findViewById(R.id.spinnerCategory)
        btnShowRandom = findViewById(R.id.add_btn)
        tvQuestion = findViewById(R.id.ques_tv)
        btnShowAnswer = findViewById(R.id.show_btn)
        tvAnswer = findViewById(R.id.ans_tv)


        CoroutineScope(Dispatchers.IO).launch {
            val categories = db.flashcardDao().getCategories()

            withContext(Dispatchers.Main) {
                if (categories.isNotEmpty()) {
                    val adapter = ArrayAdapter(
                        this@MainActivity2,
                        android.R.layout.simple_spinner_item,
                        categories
                    )
                    adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
                    spinnerCategory.adapter = adapter
                } else {
                    Toast.makeText(this@MainActivity2, "No categories found. Add some flashcards first!", Toast.LENGTH_LONG).show()
                }
            }
        }

        btnShowRandom.setOnClickListener {
            val selectedCategory = spinnerCategory.selectedItem?.toString()
            if (!selectedCategory.isNullOrEmpty()) {
                CoroutineScope(Dispatchers.IO).launch {
                    val flashcard = db.flashcardDao().getRandomCardByCategory(selectedCategory)

                    withContext(Dispatchers.Main) {
                        currentFlashcard = flashcard
                        if (flashcard != null) {
                            tvQuestion.text = flashcard.question
                            tvAnswer.text = flashcard.answer
                            tvAnswer.visibility = View.INVISIBLE  // Hide answer for new question
                        } else {
                            tvQuestion.text = "No questions in this category"
                            tvAnswer.text = ""
                        }
                    }
                }
            } else {
                Toast.makeText(this, "No category selected", Toast.LENGTH_SHORT).show()
            }
        }

        btnShowAnswer.setOnClickListener {
            if (currentFlashcard != null) {
                tvAnswer.visibility = View.VISIBLE
            } else {
                Toast.makeText(this, "No question loaded", Toast.LENGTH_SHORT).show()
            }
        }
    }

}