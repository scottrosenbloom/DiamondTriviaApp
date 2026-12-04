package com.example.model

import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.firebase.firestore.ServerTimestamp

@IgnoreExtraProperties
data class LeaderboardScore(
    @DocumentId val id: String = "",
    val scoreId: String = "",
    val userId: String = "",
    val displayName: String = "",
    val favoriteTeam: String = "",
    val difficulty: String = "normal",
    val score: Long = 0L,
    val correctAnswers: Long = 0L,
    val streak: Long = 0L,
    val challengeType: String = "standard",
    @ServerTimestamp val createdAt: Timestamp? = null
)
