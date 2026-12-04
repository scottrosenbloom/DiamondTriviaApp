package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.MilitaryTech
import androidx.compose.material.icons.filled.SportsBaseball
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.LeaderboardScore
import com.example.ui.LeaderboardUiState
import com.example.ui.theme.BaseballCardBg
import com.example.ui.theme.BaseballCardStroke
import com.example.ui.theme.BaseballNavyDark
import com.example.ui.theme.BaseballNavyLight
import com.example.ui.theme.FieldGreen
import com.example.ui.theme.TrophyGold

@Composable
fun LeaderboardScreen(
    state: LeaderboardUiState,
    selectedDifficulty: String,
    selectedChallenge: String,
    onDifficultySelected: (String) -> Unit,
    onChallengeSelected: (String) -> Unit,
    currentUserUid: String?,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        Spacer(modifier = Modifier.height(12.dp))

        // Title Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "GLOBAL LEADERBOARDS",
                    style = MaterialTheme.typography.titleLarge,
                    color = Color.White,
                    fontWeight = FontWeight.Black
                )
                Text(
                    text = "Compete with friends & world baseball fans",
                    color = TrophyGold,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
            Icon(
                imageVector = Icons.Default.EmojiEvents,
                contentDescription = "Leaderboard",
                tint = TrophyGold,
                modifier = Modifier.size(32.dp)
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Difficulty Filter Chips
        val difficulties = listOf(
            "all" to "All Levels",
            "easy" to "Rookie",
            "normal" to "All-Star",
            "expert" to "Hall of Fame"
        )
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            items(difficulties) { (diffKey, label) ->
                val isSelected = selectedDifficulty == diffKey
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(if (isSelected) TrophyGold else BaseballCardBg)
                        .border(1.dp, if (isSelected) TrophyGold else BaseballCardStroke, RoundedCornerShape(20.dp))
                        .clickable { onDifficultySelected(diffKey) }
                        .padding(horizontal = 14.dp, vertical = 6.dp)
                        .testTag("filter_diff_$diffKey")
                ) {
                    Text(
                        text = label,
                        color = if (isSelected) BaseballNavyDark else Color.White,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Challenge Filter Chips
        val challenges = listOf(
            "all" to "All Challenges",
            "endless_innings" to "♾️ Endless",
            "grand_slam" to "💥 Grand Slam",
            "daily" to "📅 Daily",
            "speed_round" to "⏱️ Blitz",
            "standard" to "⚾ 9-Inning"
        )
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            items(challenges) { (chalKey, label) ->
                val isSelected = selectedChallenge == chalKey
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(16.dp))
                        .background(if (isSelected) BaseballNavyLight else BaseballNavyDark)
                        .border(1.dp, if (isSelected) TrophyGold.copy(alpha = 0.5f) else BaseballCardStroke, RoundedCornerShape(16.dp))
                        .clickable { onChallengeSelected(chalKey) }
                        .padding(horizontal = 10.dp, vertical = 5.dp)
                        .testTag("filter_chal_$chalKey")
                ) {
                    Text(
                        text = label,
                        color = if (isSelected) TrophyGold else Color.White.copy(alpha = 0.7f),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Content
        when (state) {
            is LeaderboardUiState.Loading -> {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = TrophyGold)
                }
            }

            is LeaderboardUiState.Error -> {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Unable to load leaderboard:\n${state.message}",
                        color = Color.White.copy(alpha = 0.7f),
                        textAlign = TextAlign.Center,
                        fontSize = 13.sp
                    )
                }
            }

            is LeaderboardUiState.Success -> {
                val scores = state.scores
                if (scores.isEmpty()) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(
                                imageVector = Icons.Default.SportsBaseball,
                                contentDescription = "No scores",
                                tint = Color.White.copy(alpha = 0.3f),
                                modifier = Modifier.size(54.dp)
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = "No scores posted in this category yet!",
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp
                            )
                            Text(
                                text = "Step up to the plate and set the first record!",
                                color = TrophyGold,
                                fontSize = 13.sp
                            )
                        }
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        itemsIndexed(scores) { index, scoreItem ->
                            val rank = index + 1
                            val isMe = scoreItem.userId == currentUserUid

                            Card(
                                colors = CardDefaults.cardColors(
                                    containerColor = if (isMe) BaseballNavyLight else BaseballCardBg
                                ),
                                border = CardDefaults.outlinedCardBorder().copy(
                                    brush = Brush.linearGradient(
                                        listOf(
                                            if (isMe) TrophyGold else BaseballCardStroke,
                                            if (isMe) TrophyGold else BaseballCardStroke
                                        )
                                    )
                                ),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("leaderboard_item_$rank")
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 14.dp, vertical = 12.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        // Rank Medal / Number
                                        Box(
                                            modifier = Modifier
                                                .size(34.dp)
                                                .clip(CircleShape)
                                                .background(
                                                    when (rank) {
                                                        1 -> TrophyGold
                                                        2 -> Color(0xFFC0C0C0)
                                                        3 -> Color(0xFFCD7F32)
                                                        else -> BaseballNavyDark
                                                    }
                                                ),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            if (rank <= 3) {
                                                Icon(
                                                    imageVector = Icons.Default.MilitaryTech,
                                                    contentDescription = "Rank $rank",
                                                    tint = if (rank == 1) BaseballNavyDark else Color.White,
                                                    modifier = Modifier.size(20.dp)
                                                )
                                            } else {
                                                Text(
                                                    text = "#$rank",
                                                    color = Color.White,
                                                    fontWeight = FontWeight.Bold,
                                                    fontSize = 12.sp
                                                )
                                            }
                                        }

                                        Spacer(modifier = Modifier.width(12.dp))
                                        Column {
                                            Row(verticalAlignment = Alignment.CenterVertically) {
                                                Text(
                                                    text = scoreItem.displayName,
                                                    color = Color.White,
                                                    fontWeight = FontWeight.Bold,
                                                    fontSize = 15.sp
                                                )
                                                if (isMe) {
                                                    Spacer(modifier = Modifier.width(6.dp))
                                                    Box(
                                                        modifier = Modifier
                                                            .clip(RoundedCornerShape(4.dp))
                                                            .background(TrophyGold)
                                                            .padding(horizontal = 4.dp, vertical = 1.dp)
                                                    ) {
                                                        Text(
                                                            text = "YOU",
                                                            color = BaseballNavyDark,
                                                            fontSize = 9.sp,
                                                            fontWeight = FontWeight.Black
                                                        )
                                                    }
                                                }
                                            }
                                            Row(verticalAlignment = Alignment.CenterVertically) {
                                                Text(
                                                    text = "⚾ ${scoreItem.favoriteTeam}",
                                                    color = Color.White.copy(alpha = 0.6f),
                                                    fontSize = 11.sp
                                                )
                                                Spacer(modifier = Modifier.width(6.dp))
                                                Text(
                                                    text = "• ${scoreItem.difficulty.uppercase()}",
                                                    color = TrophyGold,
                                                    fontSize = 10.sp,
                                                    fontWeight = FontWeight.Bold
                                                )
                                            }
                                        }
                                    }

                                    // Score & Streak
                                    Column(horizontalAlignment = Alignment.End) {
                                        Text(
                                            text = "${scoreItem.score} RUNS",
                                            color = TrophyGold,
                                            fontWeight = FontWeight.Black,
                                            fontSize = 16.sp
                                        )
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Icon(
                                                imageVector = Icons.Default.LocalFireDepartment,
                                                contentDescription = "Streak",
                                                tint = Color(0xFFFF5722),
                                                modifier = Modifier.size(12.dp)
                                            )
                                            Text(
                                                text = "${scoreItem.streak} streak",
                                                color = Color.White.copy(alpha = 0.6f),
                                                fontSize = 11.sp
                                            )
                                        }
                                    }
                                }
                            }
                        }
                        item {
                            Spacer(modifier = Modifier.height(16.dp))
                        }
                    }
                }
            }
        }
    }
}
