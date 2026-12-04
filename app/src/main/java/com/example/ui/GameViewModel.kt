package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.LeaderboardRepository
import com.example.data.ProceduralQuestionEngine
import com.example.model.ChallengeType
import com.example.model.Difficulty
import com.example.model.LeaderboardScore
import com.example.model.TriviaQuestion
import com.example.model.UserProfile
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.UUID

data class GameUiState(
    val difficulty: Difficulty = Difficulty.NORMAL,
    val challengeType: ChallengeType = ChallengeType.STANDARD,
    val currentQuestion: TriviaQuestion? = null,
    val questionNumber: Int = 1,
    val totalQuestions: Int = 9,
    val score: Int = 0,
    val strikes: Int = 0,
    val maxStrikes: Int = 3,
    val inning: Int = 1,
    val isTopInning: Boolean = true,
    val streak: Int = 0,
    val longestStreak: Int = 0,
    val correctCount: Int = 0,
    val basesOccupied: List<Boolean> = listOf(false, false, false), // 1st, 2nd, 3rd
    val selectedOptionIndex: Int? = null,
    val isAnswerRevealed: Boolean = false,
    val isLastAnswerCorrect: Boolean = false,
    val isGameOver: Boolean = false,
    val isSubmittingScore: Boolean = false,
    val isScoreSubmitted: Boolean = false,
    val submissionError: String? = null,
    val timeRemaining: Int = 0,
    val hitType: String = "" // "Single", "Double", "Triple", "Home Run", "Grand Slam", "Strikeout"
)

class GameViewModel(
    private val repository: LeaderboardRepository
) : ViewModel() {

    private val questionEngine = ProceduralQuestionEngine()

    private val _uiState = MutableStateFlow(GameUiState())
    val uiState: StateFlow<GameUiState> = _uiState.asStateFlow()

    private var timerJob: Job? = null

    fun startNewGame(
        difficulty: Difficulty = _uiState.value.difficulty,
        challengeType: ChallengeType = _uiState.value.challengeType
    ) {
        timerJob?.cancel()
        // Reset the question engine's session so no repeated questions occur in this game
        questionEngine.resetSession()

        val firstQuestion = questionEngine.getNextQuestion(difficulty)
        val timeLimit = if (challengeType == ChallengeType.SPEED_ROUND) 10 else difficulty.timeLimitSeconds

        _uiState.value = GameUiState(
            difficulty = difficulty,
            challengeType = challengeType,
            currentQuestion = firstQuestion,
            questionNumber = 1,
            totalQuestions = challengeType.totalInningsOrQuestions,
            score = 0,
            strikes = 0,
            maxStrikes = 3,
            inning = 1,
            isTopInning = true,
            streak = 0,
            longestStreak = 0,
            correctCount = 0,
            basesOccupied = listOf(false, false, false),
            selectedOptionIndex = null,
            isAnswerRevealed = false,
            isLastAnswerCorrect = false,
            isGameOver = false,
            isSubmittingScore = false,
            isScoreSubmitted = false,
            submissionError = null,
            timeRemaining = timeLimit,
            hitType = ""
        )

        startTimer()
    }

    private fun startTimer() {
        timerJob?.cancel()
        val limit = if (_uiState.value.challengeType == ChallengeType.SPEED_ROUND) 10 else _uiState.value.difficulty.timeLimitSeconds
        _uiState.value = _uiState.value.copy(timeRemaining = limit)

        timerJob = viewModelScope.launch {
            while (_uiState.value.timeRemaining > 0 && !_uiState.value.isAnswerRevealed && !_uiState.value.isGameOver) {
                delay(1000L)
                val newTime = _uiState.value.timeRemaining - 1
                _uiState.value = _uiState.value.copy(timeRemaining = newTime)
                if (newTime == 0) {
                    // Time expired -> count as strike
                    onOptionSelected(-1)
                }
            }
        }
    }

    fun onOptionSelected(index: Int) {
        if (_uiState.value.isAnswerRevealed || _uiState.value.isGameOver) return
        timerJob?.cancel()

        val question = _uiState.value.currentQuestion ?: return
        val isCorrect = index == question.correctIndex
        val currentStreak = if (isCorrect) _uiState.value.streak + 1 else 0
        val longestStreak = maxOf(_uiState.value.longestStreak, currentStreak)
        val currentCorrect = if (isCorrect) _uiState.value.correctCount + 1 else _uiState.value.correctCount

        var addedPoints = 0
        var newStrikes = _uiState.value.strikes
        var hitLabel = ""
        var newBases = _uiState.value.basesOccupied.toMutableList()

        if (isCorrect) {
            // Calculate hit type based on streak & difficulty
            val basePoints = when (_uiState.value.difficulty) {
                Difficulty.EASY -> 100
                Difficulty.NORMAL -> 150
                Difficulty.EXPERT -> 250
            }

            // Streak multiplier & Diamond runner simulation
            val streakMultiplier = when {
                currentStreak >= 4 -> 2.5
                currentStreak >= 2 -> 1.5
                else -> 1.0
            }

            // Challenge specific bonus: Grand Slam on 4th streak
            val isGrandSlam = _uiState.value.challengeType == ChallengeType.GRAND_SLAM_STREAK && (currentStreak % 4 == 0)
            if (isGrandSlam) {
                addedPoints = (basePoints * 4 * streakMultiplier).toInt()
                hitLabel = "💥 GRAND SLAM! (+${addedPoints})"
                newBases = mutableListOf(false, false, false) // Cleared bases
            } else {
                when (currentStreak % 4) {
                    1 -> {
                        addedPoints = (basePoints * streakMultiplier).toInt()
                        hitLabel = "⚾ Single! (+${addedPoints})"
                        newBases = advanceRunners(newBases, 1)
                    }
                    2 -> {
                        addedPoints = (basePoints * 1.5 * streakMultiplier).toInt()
                        hitLabel = "⚡ Double! (+${addedPoints})"
                        newBases = advanceRunners(newBases, 2)
                    }
                    3 -> {
                        addedPoints = (basePoints * 2.0 * streakMultiplier).toInt()
                        hitLabel = "🔥 Triple! (+${addedPoints})"
                        newBases = advanceRunners(newBases, 3)
                    }
                    0 -> {
                        addedPoints = (basePoints * 3.0 * streakMultiplier).toInt()
                        hitLabel = "🚀 HOME RUN! (+${addedPoints})"
                        newBases = advanceRunners(newBases, 4)
                    }
                }
            }
        } else {
            newStrikes += 1
            hitLabel = if (newStrikes >= _uiState.value.maxStrikes) "❌ STRIKEOUT! 3 Strikes" else "⚠️ STRIKE $newStrikes!"
        }

        val newScore = _uiState.value.score + addedPoints

        // Check game over condition
        val isThreeStrikes = newStrikes >= _uiState.value.maxStrikes
        val isLastQuestion = !_uiState.value.challengeType.isEndless &&
                _uiState.value.questionNumber >= _uiState.value.totalQuestions
        val gameOver = isThreeStrikes || isLastQuestion

        _uiState.value = _uiState.value.copy(
            selectedOptionIndex = index,
            isAnswerRevealed = true,
            isLastAnswerCorrect = isCorrect,
            score = newScore,
            strikes = newStrikes,
            streak = currentStreak,
            longestStreak = longestStreak,
            correctCount = currentCorrect,
            basesOccupied = newBases,
            isGameOver = gameOver,
            hitType = hitLabel
        )
    }

    private fun advanceRunners(currentBases: List<Boolean>, basesToAdvance: Int): MutableList<Boolean> {
        val result = mutableListOf(false, false, false)
        if (basesToAdvance == 1) {
            result[0] = true
            result[1] = currentBases[0]
            result[2] = currentBases[1]
        } else if (basesToAdvance == 2) {
            result[0] = false
            result[1] = true
            result[2] = currentBases[0]
        } else if (basesToAdvance == 3) {
            result[0] = false
            result[1] = false
            result[2] = true
        } else {
            // Home run clears bases
            result[0] = false
            result[1] = false
            result[2] = false
        }
        return result
    }

    fun nextQuestion() {
        if (_uiState.value.isGameOver) return

        // Fetch fresh non-repeating question
        val nextQ = questionEngine.getNextQuestion(_uiState.value.difficulty)
        val nextNum = _uiState.value.questionNumber + 1
        val nextInning = if (_uiState.value.challengeType.isEndless) {
            (_uiState.value.questionNumber / 2) + 1
        } else {
            minOf(9, (_uiState.value.questionNumber / 2) + 1)
        }
        val nextTop = (nextNum % 2 != 0)

        _uiState.value = _uiState.value.copy(
            currentQuestion = nextQ,
            questionNumber = nextNum,
            inning = nextInning,
            isTopInning = nextTop,
            selectedOptionIndex = null,
            isAnswerRevealed = false,
            isLastAnswerCorrect = false,
            hitType = ""
        )

        startTimer()
    }

    fun submitCurrentScore(userProfile: UserProfile?, onComplete: () -> Unit = {}) {
        if (_uiState.value.isSubmittingScore || _uiState.value.isScoreSubmitted) return
        val currentScore = _uiState.value.score
        if (currentScore <= 0) return

        _uiState.value = _uiState.value.copy(isSubmittingScore = true, submissionError = null)

        viewModelScope.launch {
            val uid = repository.getCurrentUserUid()
            if (uid == null) {
                _uiState.value = _uiState.value.copy(
                    isSubmittingScore = false,
                    submissionError = "Please sign in with Google to submit to Global Leaderboards"
                )
                return@launch
            }

            val scoreId = "score_${uid}_${System.currentTimeMillis()}"
            val leaderboardEntry = LeaderboardScore(
                scoreId = scoreId,
                userId = uid,
                displayName = userProfile?.displayName ?: repository.getCurrentUserDisplayName(),
                favoriteTeam = userProfile?.favoriteTeam ?: "New York Yankees",
                difficulty = _uiState.value.difficulty.id,
                score = currentScore.toLong(),
                correctAnswers = _uiState.value.correctCount.toLong(),
                streak = _uiState.value.longestStreak.toLong(),
                challengeType = _uiState.value.challengeType.id
            )

            val result = repository.submitScore(leaderboardEntry)
            if (result.isSuccess) {
                // Also update profile high score & stats
                val updatedProfile = UserProfile(
                    userId = uid,
                    displayName = leaderboardEntry.displayName,
                    favoriteTeam = leaderboardEntry.favoriteTeam,
                    totalScore = (userProfile?.totalScore ?: 0L) + currentScore,
                    gamesPlayed = (userProfile?.gamesPlayed ?: 0L) + 1,
                    easyHighScore = if (_uiState.value.difficulty == Difficulty.EASY) maxOf(userProfile?.easyHighScore ?: 0L, currentScore.toLong()) else (userProfile?.easyHighScore ?: 0L),
                    normalHighScore = if (_uiState.value.difficulty == Difficulty.NORMAL) maxOf(userProfile?.normalHighScore ?: 0L, currentScore.toLong()) else (userProfile?.normalHighScore ?: 0L),
                    expertHighScore = if (_uiState.value.difficulty == Difficulty.EXPERT) maxOf(userProfile?.expertHighScore ?: 0L, currentScore.toLong()) else (userProfile?.expertHighScore ?: 0L),
                    challengesCompleted = if (_uiState.value.challengeType != ChallengeType.STANDARD) (userProfile?.challengesCompleted ?: 0L) + 1 else (userProfile?.challengesCompleted ?: 0L)
                )
                repository.saveUserProfile(updatedProfile)

                val accuracy = if (_uiState.value.questionNumber > 0) {
                    ((_uiState.value.correctCount.toDouble() / _uiState.value.questionNumber) * 100).toInt()
                } else 0

                repository.recordGameHistory(
                    gameId = "game_${UUID.randomUUID()}",
                    difficulty = _uiState.value.difficulty.id,
                    score = currentScore,
                    accuracy = accuracy,
                    challengeName = _uiState.value.challengeType.title
                )

                _uiState.value = _uiState.value.copy(
                    isSubmittingScore = false,
                    isScoreSubmitted = true
                )
                onComplete()
            } else {
                _uiState.value = _uiState.value.copy(
                    isSubmittingScore = false,
                    submissionError = result.exceptionOrNull()?.localizedMessage ?: "Failed to post score"
                )
            }
        }
    }
}
