package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.SportsBaseball
import androidx.compose.material.icons.outlined.EmojiEvents
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.SportsBaseball
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.LeaderboardRepository
import com.example.model.ChallengeType
import com.example.model.Difficulty
import com.example.ui.AuthViewModel
import com.example.ui.GameViewModel
import com.example.ui.LeaderboardViewModel
import com.example.ui.screens.GameOverDialog
import com.example.ui.screens.GameScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LeaderboardScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.theme.BaseballCardBg
import com.example.ui.theme.BaseballCardStroke
import com.example.ui.theme.BaseballNavyDark
import com.example.ui.theme.DiamondTriviaTheme
import com.example.ui.theme.TrophyGold

enum class AppTab(val title: String) {
    HOME("Play"),
    LEADERBOARD("Rankings"),
    PROFILE("Profile")
}

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            DiamondTriviaTheme {
                MainApp()
            }
        }
    }
}

@Composable
fun MainApp() {
    val context = LocalContext.current
    val repository = remember { LeaderboardRepository(context) }

    val authViewModel: AuthViewModel = viewModel()
    val gameViewModel: GameViewModel = remember { GameViewModel(repository) }
    val leaderboardViewModel: LeaderboardViewModel = remember { LeaderboardViewModel(repository) }

    val currentUser by authViewModel.currentUser.collectAsState()
    val isAuthLoading by authViewModel.isLoading.collectAsState()
    val authError by authViewModel.authError.collectAsState()

    val gameState by gameViewModel.uiState.collectAsState()
    val leaderboardUiState by leaderboardViewModel.leaderboardState.collectAsState()
    val selectedDifficulty by leaderboardViewModel.selectedDifficulty.collectAsState()
    val selectedChallenge by leaderboardViewModel.selectedChallenge.collectAsState()
    val userProfile by leaderboardViewModel.userProfile.collectAsState()

    var currentTab by remember { mutableStateOf(AppTab.HOME) }
    var isPlayingGame by remember { mutableStateOf(false) }

    // Load or sync user profile when signed in
    LaunchedEffect(currentUser?.uid) {
        val uid = currentUser?.uid
        if (uid != null) {
            leaderboardViewModel.loadUserProfile(uid)
        }
    }

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .background(BaseballNavyDark)
            .windowInsetsPadding(WindowInsets.safeDrawing),
        containerColor = BaseballNavyDark,
        bottomBar = {
            if (!isPlayingGame) {
                NavigationBar(
                    containerColor = BaseballCardBg,
                    contentColor = Color.White,
                    modifier = Modifier
                        .windowInsetsPadding(WindowInsets.navigationBars)
                        .testTag("bottom_nav_bar")
                ) {
                    NavigationBarItem(
                        selected = currentTab == AppTab.HOME,
                        onClick = { currentTab = AppTab.HOME },
                        icon = {
                            Icon(
                                imageVector = if (currentTab == AppTab.HOME) Icons.Filled.SportsBaseball else Icons.Outlined.SportsBaseball,
                                contentDescription = "Play"
                            )
                        },
                        label = { Text("Play") },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = BaseballNavyDark,
                            selectedTextColor = TrophyGold,
                            indicatorColor = TrophyGold,
                            unselectedIconColor = Color.White.copy(alpha = 0.6f),
                            unselectedTextColor = Color.White.copy(alpha = 0.6f)
                        ),
                        modifier = Modifier.testTag("tab_home")
                    )

                    NavigationBarItem(
                        selected = currentTab == AppTab.LEADERBOARD,
                        onClick = { currentTab = AppTab.LEADERBOARD },
                        icon = {
                            Icon(
                                imageVector = if (currentTab == AppTab.LEADERBOARD) Icons.Filled.EmojiEvents else Icons.Outlined.EmojiEvents,
                                contentDescription = "Leaderboard"
                            )
                        },
                        label = { Text("Rankings") },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = BaseballNavyDark,
                            selectedTextColor = TrophyGold,
                            indicatorColor = TrophyGold,
                            unselectedIconColor = Color.White.copy(alpha = 0.6f),
                            unselectedTextColor = Color.White.copy(alpha = 0.6f)
                        ),
                        modifier = Modifier.testTag("tab_leaderboard")
                    )

                    NavigationBarItem(
                        selected = currentTab == AppTab.PROFILE,
                        onClick = { currentTab = AppTab.PROFILE },
                        icon = {
                            Icon(
                                imageVector = if (currentTab == AppTab.PROFILE) Icons.Filled.Person else Icons.Outlined.Person,
                                contentDescription = "Profile"
                            )
                        },
                        label = { Text("Profile") },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = BaseballNavyDark,
                            selectedTextColor = TrophyGold,
                            indicatorColor = TrophyGold,
                            unselectedIconColor = Color.White.copy(alpha = 0.6f),
                            unselectedTextColor = Color.White.copy(alpha = 0.6f)
                        ),
                        modifier = Modifier.testTag("tab_profile")
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            if (isPlayingGame) {
                BackHandler {
                    isPlayingGame = false
                }

                GameScreen(
                    state = gameState,
                    onOptionSelected = { index -> gameViewModel.onOptionSelected(index) },
                    onNextQuestion = { gameViewModel.nextQuestion() },
                    onExitGame = { isPlayingGame = false }
                )

                if (gameState.isGameOver) {
                    GameOverDialog(
                        state = gameState,
                        userProfile = userProfile,
                        isUserSignedIn = currentUser != null,
                        onSubmitScore = {
                            gameViewModel.submitCurrentScore(userProfile)
                        },
                        onPlayAgain = {
                            gameViewModel.startNewGame()
                        },
                        onBackToHome = {
                            isPlayingGame = false
                        }
                    )
                }
            } else {
                when (currentTab) {
                    AppTab.HOME -> {
                        HomeScreen(
                            userProfile = userProfile,
                            onStartGame = { difficulty: Difficulty, challenge: ChallengeType ->
                                gameViewModel.startNewGame(difficulty, challenge)
                                isPlayingGame = true
                            },
                            onNavigateLeaderboards = {
                                currentTab = AppTab.LEADERBOARD
                            }
                        )
                    }

                    AppTab.LEADERBOARD -> {
                        BackHandler {
                            currentTab = AppTab.HOME
                        }
                        LeaderboardScreen(
                            state = leaderboardUiState,
                            selectedDifficulty = selectedDifficulty,
                            selectedChallenge = selectedChallenge,
                            onDifficultySelected = { diff -> leaderboardViewModel.setDifficultyFilter(diff) },
                            onChallengeSelected = { chal -> leaderboardViewModel.setChallengeFilter(chal) },
                            currentUserUid = currentUser?.uid
                        )
                    }

                    AppTab.PROFILE -> {
                        BackHandler {
                            currentTab = AppTab.HOME
                        }
                        ProfileScreen(
                            userProfile = userProfile,
                            isUserSignedIn = currentUser != null,
                            isAuthLoading = isAuthLoading,
                            authError = authError,
                            onSignInWithGoogle = {
                                authViewModel.signInWithGoogle(context)
                            },
                            onSignOut = {
                                authViewModel.signOut(context)
                            },
                            onUpdateTeam = { team ->
                                leaderboardViewModel.updateFavoriteTeam(team)
                            },
                            onUpdateDisplayName = { name ->
                                leaderboardViewModel.updateDisplayName(name)
                            }
                        )
                    }
                }
            }
        }
    }
}
