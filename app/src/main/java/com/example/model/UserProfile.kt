package com.example.model

import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.firebase.firestore.ServerTimestamp

@IgnoreExtraProperties
data class UserProfile(
    @DocumentId val id: String = "",
    val userId: String = "",
    val displayName: String = "Slugger",
    val favoriteTeam: String = "New York Yankees",
    val totalScore: Long = 0L,
    val gamesPlayed: Long = 0L,
    val easyHighScore: Long = 0L,
    val normalHighScore: Long = 0L,
    val expertHighScore: Long = 0L,
    val challengesCompleted: Long = 0L,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)
