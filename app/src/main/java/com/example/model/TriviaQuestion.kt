package com.example.model

data class TriviaQuestion(
    val id: String,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String,
    val difficulty: Difficulty,
    val category: String,
    val funFact: String = ""
)
