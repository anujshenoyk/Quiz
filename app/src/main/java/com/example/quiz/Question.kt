package com.example.quiz

import androidx.annotation.StringRes

data class Question(
    @StringRes val answerResId: Int,
    val isAnswerTrue: Boolean
)
