package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.LeaderboardRepository
import com.example.model.LeaderboardScore
import com.example.model.UserProfile
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

sealed class LeaderboardUiState {
    data object Loading : LeaderboardUiState()
    data class Success(val scores: List<LeaderboardScore>) : LeaderboardUiState()
    data class Error(val message: String) : LeaderboardUiState()
}

class LeaderboardViewModel(
    private val repository: LeaderboardRepository
) : ViewModel() {

    private val _selectedDifficulty = MutableStateFlow("all")
    val selectedDifficulty: StateFlow<String> = _selectedDifficulty.asStateFlow()

    private val _selectedChallenge = MutableStateFlow("all")
    val selectedChallenge: StateFlow<String> = _selectedChallenge.asStateFlow()

    private val _userProfile = MutableStateFlow<UserProfile?>(null)
    val userProfile: StateFlow<UserProfile?> = _userProfile.asStateFlow()

    private val _isSavingProfile = MutableStateFlow(false)
    val isSavingProfile: StateFlow<Boolean> = _isSavingProfile.asStateFlow()

    val leaderboardState: StateFlow<LeaderboardUiState> = combine(
        repository.observeLeaderboard(null),
        _selectedDifficulty,
        _selectedChallenge
    ) { allScores, difficulty, challenge ->
        var filtered = allScores
        if (difficulty != "all") {
            filtered = filtered.filter { it.difficulty.equals(difficulty, ignoreCase = true) }
        }
        if (challenge != "all") {
            filtered = filtered.filter { it.challengeType.equals(challenge, ignoreCase = true) }
        }
        LeaderboardUiState.Success(filtered.sortedByDescending { it.score }) as LeaderboardUiState
    }.catch { error ->
        emit(LeaderboardUiState.Error(error.localizedMessage ?: "Failed to load leaderboard"))
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000L),
        initialValue = LeaderboardUiState.Loading
    )

    fun setDifficultyFilter(difficulty: String) {
        _selectedDifficulty.value = difficulty
    }

    fun setChallengeFilter(challenge: String) {
        _selectedChallenge.value = challenge
    }

    fun loadUserProfile(uid: String) {
        viewModelScope.launch {
            repository.observeUserProfile(uid).collect { profile ->
                _userProfile.value = profile
            }
        }
    }

    fun updateFavoriteTeam(teamName: String) {
        val current = _userProfile.value ?: UserProfile(
            userId = repository.getCurrentUserUid() ?: "",
            displayName = repository.getCurrentUserDisplayName(),
            favoriteTeam = teamName
        )
        val updated = current.copy(favoriteTeam = teamName)
        _userProfile.value = updated
        _isSavingProfile.value = true

        viewModelScope.launch {
            repository.saveUserProfile(updated)
            _isSavingProfile.value = false
        }
    }

    fun updateDisplayName(name: String) {
        if (name.isBlank()) return
        val current = _userProfile.value ?: UserProfile(
            userId = repository.getCurrentUserUid() ?: "",
            displayName = name,
            favoriteTeam = "New York Yankees"
        )
        val updated = current.copy(displayName = name.take(32))
        _userProfile.value = updated
        _isSavingProfile.value = true

        viewModelScope.launch {
            repository.saveUserProfile(updated)
            _isSavingProfile.value = false
        }
    }
}
