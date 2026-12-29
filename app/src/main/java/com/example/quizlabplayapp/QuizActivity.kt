package com.example.quizlabplayapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import java.io.BufferedReader
import java.io.InputStreamReader


class QuizActivity : AppCompatActivity() {
    private val questionList = mutableListOf<Question>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz)

        loadQuestionsFromAssets()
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
