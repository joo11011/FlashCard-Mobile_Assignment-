package com.example.flashcard

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var etQuestion: EditText
    private lateinit var etAnswer: EditText
    private lateinit var etCategory: EditText
    private lateinit var btnAdd: Button
    private lateinit var btnGoToQuiz: Button

    private lateinit var db: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        db = AppDatabase.getInstance(this)

        etQuestion = findViewById(R.id.ques_et)
        etAnswer = findViewById(R.id.ans_et)
        etCategory = findViewById(R.id.cat_et)
        btnAdd = findViewById(R.id.add_btn)
        btnGoToQuiz = findViewById(R.id.go_btn)

        btnAdd.setOnClickListener {
            val question = etQuestion.text.toString().trim()
            val answer = etAnswer.text.toString().trim()
            val category = etCategory.text.toString().trim()

            if (question.isNotEmpty() && answer.isNotEmpty() && category.isNotEmpty()) {
                val flashcard = Flashcard(
                    question = question,
                    answer = answer,
                    category = category
                )

                CoroutineScope(Dispatchers.IO).launch {
                    db.flashcardDao().insert(flashcard)

                    runOnUiThread {
                        Toast.makeText(this@MainActivity, "Flashcard Added!", Toast.LENGTH_SHORT).show()
                        etQuestion.text.clear()
                        etAnswer.text.clear()
                        etCategory.text.clear()
                    }
                }
            } else {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            }
        }

        btnGoToQuiz.setOnClickListener {
            startActivity(Intent(this, MainActivity2::class.java))
        }
    }
}