package com.example.data

import android.content.Context
import com.example.R
import com.example.model.LeaderboardScore
import com.example.model.UserProfile
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.Query
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await

class LeaderboardRepository(private val db: FirebaseFirestore) {

    constructor(context: Context) : this(
        FirebaseFirestore.getInstance(
            context.applicationContext.getString(R.string.firestore_database_id)
        )
    )

    private val auth = Firebase.auth

    fun requireUserId(): String {
        return auth.currentUser?.uid
            ?: throw IllegalStateException("User must be signed in with Google before accessing Firestore.")
    }

    fun isUserSignedIn(): Boolean = auth.currentUser != null

    fun getCurrentUserUid(): String? = auth.currentUser?.uid

    fun getCurrentUserDisplayName(): String {
        return auth.currentUser?.displayName?.takeIf { it.isNotBlank() } ?: "Slugger"
    }

    // Real-time observation of global leaderboard
    fun observeLeaderboard(difficultyFilter: String? = null): Flow<List<LeaderboardScore>> = flow {
        if (!isUserSignedIn()) {
            emit(emptyList())
            return@flow
        }

        val baseQuery: Query = db.collection("leaderboard")
        val finalQuery = if (difficultyFilter != null && difficultyFilter != "all") {
            baseQuery.whereEqualTo("difficulty", difficultyFilter)
        } else {
            baseQuery
        }

        emitAll(
            finalQuery.snapshots()
                .map { snapshot ->
                    snapshot.toObjects(LeaderboardScore::class.java)
                        .sortedByDescending { it.score }
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    val exceptionToLog = firestoreError ?: (error as? Exception)
                    if (exceptionToLog != null && isUserSignedIn()) {
                        handleFirestoreError(exceptionToLog, OperationType.LIST, "leaderboard")
                    }
                    throw error
                }
        )
    }

    suspend fun submitScore(score: LeaderboardScore): Result<String> {
        val uid = requireUserId()
        val docId = score.scoreId.ifBlank { "score_${uid}_${System.currentTimeMillis()}" }
        val docRef = db.collection("leaderboard").document(docId)

        val payload = mapOf(
            "scoreId" to docId,
            "userId" to uid,
            "displayName" to score.displayName.ifBlank { getCurrentUserDisplayName() }.take(32),
            "favoriteTeam" to score.favoriteTeam.ifBlank { "Baseball Fan" }.take(40),
            "difficulty" to score.difficulty,
            "score" to score.score,
            "correctAnswers" to score.correctAnswers,
            "streak" to score.streak,
            "challengeType" to score.challengeType,
            "createdAt" to FieldValue.serverTimestamp()
        )

        return try {
            docRef.set(payload).await()
            Result.success(docId)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docRef.path)
            Result.failure(e)
        }
    }

    fun observeUserProfile(userId: String): Flow<UserProfile?> = flow {
        if (!isUserSignedIn() || auth.currentUser?.uid != userId) {
            emit(null)
            return@flow
        }

        val docRef = db.collection("users").document(userId)
        emitAll(
            docRef.snapshots()
                .map { snapshot ->
                    if (snapshot.exists()) snapshot.toObject(UserProfile::class.java) else null
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    val exceptionToLog = firestoreError ?: (error as? Exception)
                    if (exceptionToLog != null && auth.currentUser?.uid == userId) {
                        handleFirestoreError(exceptionToLog, OperationType.READ, docRef.path)
                    }
                    throw error
                }
        )
    }

    suspend fun saveUserProfile(profile: UserProfile): Result<Unit> {
        val uid = requireUserId()
        val docRef = db.collection("users").document(uid)

        val existingDoc = try {
            docRef.get().await()
        } catch (e: Exception) {
            null
        }

        val payload = mutableMapOf<String, Any>(
            "userId" to uid,
            "displayName" to profile.displayName.take(32),
            "favoriteTeam" to profile.favoriteTeam.take(40),
            "totalScore" to profile.totalScore,
            "gamesPlayed" to profile.gamesPlayed,
            "easyHighScore" to profile.easyHighScore,
            "normalHighScore" to profile.normalHighScore,
            "expertHighScore" to profile.expertHighScore,
            "challengesCompleted" to profile.challengesCompleted,
            "updatedAt" to FieldValue.serverTimestamp()
        )

        if (existingDoc == null || !existingDoc.exists()) {
            payload["createdAt"] = FieldValue.serverTimestamp()
        } else {
            val existingCreatedAt = existingDoc.getTimestamp("createdAt")
            if (existingCreatedAt != null) {
                payload["createdAt"] = existingCreatedAt
            } else {
                payload["createdAt"] = FieldValue.serverTimestamp()
            }
        }

        return try {
            docRef.set(payload).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docRef.path)
            Result.failure(e)
        }
    }

    suspend fun recordGameHistory(
        gameId: String,
        difficulty: String,
        score: Int,
        accuracy: Int,
        challengeName: String
    ): Result<Unit> {
        val uid = requireUserId()
        val docRef = db.collection("users").document(uid).collection("history").document(gameId)
        val payload = mapOf(
            "gameId" to gameId,
            "userId" to uid,
            "difficulty" to difficulty,
            "score" to score,
            "accuracy" to accuracy.coerceIn(0, 100),
            "challengeName" to challengeName.take(64),
            "createdAt" to FieldValue.serverTimestamp()
        )

        return try {
            docRef.set(payload).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docRef.path)
            Result.failure(e)
        }
    }
}
