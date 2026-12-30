package com.example.quizlabplayapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.io.BufferedReader
import java.io.InputStreamReader


class QuizActivity : AppCompatActivity() {
    private val questionList = mutableListOf<Question>()

    private lateinit var tvQuestionCount: TextView
    private lateinit var tvQuestionText: TextView
    private lateinit var btnOptions: List<Button>

    private var currentQuestionIndex = 0
    private var score = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz)

        tvQuestionText = findViewById(R.id.tvQuestion)
        tvQuestionCount = findViewById(R.id.tvQuestionCounter)
        btnOptions = listOf(
            findViewById(R.id.buttonAnswer1),
            findViewById(R.id.buttonAnswer2),
            findViewById(R.id.buttonAnswer3),
            findViewById(R.id.buttonAnswer4))

        loadQuestionsFromAssets()
        showNextQuestion()

        btnOptions.forEachIndexed { index, button ->
            button.setOnClickListener {
                checkAnswer(index)
            }
        }
    }

    private fun showNextQuestion() {
        if (currentQuestionIndex < questionList.size) {
            val currentQuestion = questionList[currentQuestionIndex]
            tvQuestionCount.text = "Вопрос ${currentQuestionIndex + 1} из ${questionList.size}"
            tvQuestionText.text = currentQuestion.questionText

            for (i in btnOptions.indices) {
                btnOptions[i].text = currentQuestion.options[i]
            }
        } else {
            val intent = Intent(this, ResultActivity::class.java)
            intent.putExtra("SCORE", score)
            intent.putExtra("TOTAL", questionList.size)
            startActivity(intent)
            finish()
            }
        }

    private fun checkAnswer(selectedIndex: Int) {
        if (currentQuestionIndex < questionList.size) {
            val currentQuestion = questionList[currentQuestionIndex]

            if (selectedIndex == currentQuestion.correctIndex) {
                score += 1
            }
            currentQuestionIndex += 1
            showNextQuestion()
            }
        }

    private fun loadQuestionsFromAssets() {
        val reader = BufferedReader(InputStreamReader(assets.open("questions.txt")))
        var line: String? = reader.readLine()

        while (line != null) {
            if (line.isNotBlank()) {
                val parts = line.split("|")
                if (parts.size == 6) {
                    val questionText = parts[0].trim()
                    val option = listOf(
                        parts[1].trim(),
                        parts[2].trim(),
                        parts[3].trim(),
                        parts[4].trim()
                    )
                    val correctIndex = parts[5].trim().toInt()
                    questionList.add(Question(questionText, option, correctIndex))
                }
            }
            line = reader.readLine()
        }
        reader.close()
    }
}
