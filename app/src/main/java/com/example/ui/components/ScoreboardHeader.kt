package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.GameUiState
import com.example.ui.theme.BaseballCardBg
import com.example.ui.theme.BaseballCardStroke
import com.example.ui.theme.BaseballNavyDark
import com.example.ui.theme.SeamRed
import com.example.ui.theme.TrophyGold

@Composable
fun ScoreboardHeader(
    state: GameUiState,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(BaseballCardBg)
            .border(1.dp, BaseballCardStroke, RoundedCornerShape(16.dp))
            .padding(horizontal = 14.dp, vertical = 10.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Inning Indicator
            Column(horizontalAlignment = Alignment.Start) {
                Text(
                    text = "INNING",
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.White.copy(alpha = 0.6f),
                    fontWeight = FontWeight.Bold,
                    fontSize = 10.sp
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = if (state.isTopInning) "▲" else "▼",
                        color = TrophyGold,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Black
                    )
                    Spacer(modifier = Modifier.width(3.dp))
                    Text(
                        text = if (state.challengeType.isEndless) "Inn ${state.inning}" else "${state.inning}/9",
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp
                    )
                }
            }

            // Runs / Score (Bold Gold digital center)
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "RUNS",
                    style = MaterialTheme.typography.labelSmall,
                    color = TrophyGold,
                    fontWeight = FontWeight.Bold,
                    fontSize = 10.sp
                )
                Text(
                    text = "${state.score}",
                    color = TrophyGold,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Black,
                    fontFamily = FontFamily.Monospace
                )
            }

            // Live Diamond Runners
            BaseballDiamondView(basesOccupied = state.basesOccupied)

            // Strikes Counter (3 glowing dots)
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "STRIKES",
                    style = MaterialTheme.typography.labelSmall,
                    color = SeamRed,
                    fontWeight = FontWeight.Bold,
                    fontSize = 10.sp
                )
                Row(
                    modifier = Modifier.padding(top = 4.dp),
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    repeat(state.maxStrikes) { index ->
                        val isStrike = index < state.strikes
                        Box(
                            modifier = Modifier
                                .size(10.dp)
                                .clip(CircleShape)
                                .background(if (isStrike) SeamRed else BaseballNavyDark)
                                .border(
                                    width = 1.dp,
                                    color = if (isStrike) SeamRed else Color.White.copy(alpha = 0.3f),
                                    shape = CircleShape
                                )
                        )
                    }
                }
            }

            // Streak or Pitch Clock
            Column(horizontalAlignment = Alignment.End) {
                if (state.timeRemaining > 0 && !state.isAnswerRevealed) {
                    Text(
                        text = "CLOCK",
                        style = MaterialTheme.typography.labelSmall,
                        color = if (state.timeRemaining <= 5) SeamRed else Color.White.copy(alpha = 0.6f),
                        fontWeight = FontWeight.Bold,
                        fontSize = 10.sp
                    )
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Timer,
                            contentDescription = "Time",
                            tint = if (state.timeRemaining <= 5) SeamRed else TrophyGold,
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(2.dp))
                        Text(
                            text = "${state.timeRemaining}s",
                            color = if (state.timeRemaining <= 5) SeamRed else Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp
                        )
                    }
                } else {
                    Text(
                        text = "STREAK",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White.copy(alpha = 0.6f),
                        fontWeight = FontWeight.Bold,
                        fontSize = 10.sp
                    )
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.LocalFireDepartment,
                            contentDescription = "Streak",
                            tint = if (state.streak >= 2) Color(0xFFFF5722) else Color.White.copy(alpha = 0.4f),
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = "${state.streak}",
                            color = if (state.streak >= 2) Color(0xFFFF5722) else Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp
                        )
                    }
                }
            }
        }
    }
}
