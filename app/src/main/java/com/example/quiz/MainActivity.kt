package com.example.quiz

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var falseButton: Button
    private lateinit var trueButton: Button
    private lateinit var nextButton: ImageButton
    private lateinit var prevButton: ImageButton
    private lateinit var questionTextView: TextView
    private lateinit var answerTextView: TextView

    private var correct = 0
    private var currentQuestionIndex = 0

    private val questionBank = arrayOf(
        Question(R.string.a, true),
        Question(R.string.b, false),
        Question(R.string.c, true),
        Question(R.string.d, false),
        Question(R.string.e, false),
        Question(R.string.f, true)
        // 👉 Add the rest of your 100 questions here
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        falseButton = findViewById(R.id.false_button)
        trueButton = findViewById(R.id.true_button)
        nextButton = findViewById(R.id.next_button)
        prevButton = findViewById(R.id.prev_button)
        questionTextView = findViewById(R.id.question_text)
        answerTextView = findViewById(R.id.answer_text)

        updateQuestion()

        falseButton.setOnClickListener { checkAnswer(false) }
        trueButton.setOnClickListener { checkAnswer(true) }

        nextButton.setOnClickListener {
            answerTextView.visibility = View.INVISIBLE
            if (currentQuestionIndex < questionBank.size - 1) {
                currentQuestionIndex++
                updateQuestion()
            } else {
                showFinalScore()
            }
        }

        prevButton.setOnClickListener {
            answerTextView.visibility = View.INVISIBLE
            if (currentQuestionIndex > 0) {
                currentQuestionIndex--
                updateQuestion()
            }
        }
    }

    private fun updateQuestion() {
        questionTextView.setText(questionBank[currentQuestionIndex].answerResId)
    }

    private fun checkAnswer(userAnswer: Boolean) {
        val correctAnswer = questionBank[currentQuestionIndex].isAnswerTrue
        if (userAnswer == correctAnswer) {
            answerTextView.text = "✅ Correct!"
            correct++
        } else {
            answerTextView.text = "❌ Wrong!"
        }
        answerTextView.visibility = View.VISIBLE
    }

    private fun showFinalScore() {
        questionTextView.text = "Your Score: $correct/${questionBank.size}"
        answerTextView.visibility = View.GONE
        trueButton.visibility = View.GONE
        falseButton.visibility = View.GONE
        nextButton.visibility = View.GONE
        prevButton.visibility = View.GONE
    }
}
