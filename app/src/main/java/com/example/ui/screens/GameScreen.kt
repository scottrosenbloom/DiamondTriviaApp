package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import com.example.model.Difficulty
import com.example.ui.GameUiState
import com.example.ui.components.ScoreboardHeader
import com.example.ui.theme.BaseballCardBg
import com.example.ui.theme.BaseballCardStroke
import com.example.ui.theme.BaseballNavyDark
import com.example.ui.theme.BaseballNavyLight
import com.example.ui.theme.FieldGreen
import com.example.ui.theme.SeamRed
import com.example.ui.theme.TrophyGold

@Composable
fun GameScreen(
    state: GameUiState,
    onOptionSelected: (Int) -> Unit,
    onNextQuestion: () -> Unit,
    onExitGame: () -> Unit,
    modifier: Modifier = Modifier
) {
    val question = state.currentQuestion

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Top Navigation & Exit row
        item {
            Spacer(modifier = Modifier.height(4.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onExitGame,
                    modifier = Modifier.testTag("exit_game_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = Color.White
                    )
                }

                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    // Challenge Mode Pill
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(20.dp))
                            .background(BaseballNavyLight)
                            .border(1.dp, BaseballCardStroke, RoundedCornerShape(20.dp))
                            .padding(horizontal = 10.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = state.challengeType.badge,
                            color = TrophyGold,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    // Difficulty Pill
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(20.dp))
                            .background(BaseballNavyLight)
                            .border(1.dp, BaseballCardStroke, RoundedCornerShape(20.dp))
                            .padding(horizontal = 10.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = state.difficulty.title,
                            color = Color.White,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        // Live Scoreboard
        item {
            ScoreboardHeader(state = state)
        }

        // Question Card
        item {
            if (question != null) {
                Card(
                    colors = CardDefaults.cardColors(containerColor = BaseballCardBg),
                    border = CardDefaults.outlinedCardBorder().copy(brush = Brush.linearGradient(listOf(BaseballCardStroke, BaseballCardStroke))),
                    shape = RoundedCornerShape(20.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            // Category Tag
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(TrophyGold.copy(alpha = 0.15f))
                                    .padding(horizontal = 8.dp, vertical = 3.dp)
                            ) {
                                Text(
                                    text = question.category.uppercase(),
                                    color = TrophyGold,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Black
                                )
                            }

                            // No Repeat / Question Index tag
                            Text(
                                text = "PITCH #${state.questionNumber}",
                                color = Color.White.copy(alpha = 0.6f),
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Spacer(modifier = Modifier.height(14.dp))
                        Text(
                            text = question.question,
                            style = MaterialTheme.typography.titleMedium,
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 17.sp,
                            lineHeight = 24.sp
                        )
                    }
                }
            }
        }

        // 4 Option Buttons
        if (question != null) {
            val optionLetters = listOf("A", "B", "C", "D")
            items(question.options.size) { index ->
                val optionText = question.options[index]
                val isSelected = state.selectedOptionIndex == index
                val isCorrect = index == question.correctIndex
                val isRevealed = state.isAnswerRevealed

                val borderColor = when {
                    isRevealed && isCorrect -> FieldGreen
                    isRevealed && isSelected && !isCorrect -> SeamRed
                    isSelected -> TrophyGold
                    else -> BaseballCardStroke
                }

                val bgColor = when {
                    isRevealed && isCorrect -> FieldGreen.copy(alpha = 0.2f)
                    isRevealed && isSelected && !isCorrect -> SeamRed.copy(alpha = 0.2f)
                    isSelected -> BaseballNavyLight
                    else -> BaseballCardBg
                }

                Card(
                    colors = CardDefaults.cardColors(containerColor = bgColor),
                    border = CardDefaults.outlinedCardBorder().copy(brush = Brush.linearGradient(listOf(borderColor, borderColor))),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(enabled = !isRevealed) { onOptionSelected(index) }
                        .testTag("option_$index")
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 13.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Letter Badge (A, B, C, D)
                        Box(
                            modifier = Modifier
                                .size(30.dp)
                                .clip(CircleShape)
                                .background(
                                    when {
                                        isRevealed && isCorrect -> FieldGreen
                                        isRevealed && isSelected && !isCorrect -> SeamRed
                                        else -> BaseballNavyDark
                                    }
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            if (isRevealed && isCorrect) {
                                Icon(
                                    imageVector = Icons.Default.Check,
                                    contentDescription = "Correct",
                                    tint = Color.White,
                                    modifier = Modifier.size(18.dp)
                                )
                            } else if (isRevealed && isSelected && !isCorrect) {
                                Icon(
                                    imageVector = Icons.Default.Close,
                                    contentDescription = "Wrong",
                                    tint = Color.White,
                                    modifier = Modifier.size(18.dp)
                                )
                            } else {
                                Text(
                                    text = optionLetters.getOrElse(index) { "${index + 1}" },
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 13.sp
                                )
                            }
                        }

                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = optionText,
                            color = Color.White,
                            fontSize = 15.sp,
                            fontWeight = if (isRevealed && isCorrect) FontWeight.Bold else FontWeight.Normal,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }

        // Post-Answer Feedback Card (Hit/Strike, Explanation, Fun Fact, Next Button)
        item {
            AnimatedVisibility(
                visible = state.isAnswerRevealed,
                enter = fadeIn() + slideInVertically(initialOffsetY = { 40 })
            ) {
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = if (state.isLastAnswerCorrect) FieldGreen.copy(alpha = 0.12f) else SeamRed.copy(alpha = 0.12f)
                    ),
                    border = CardDefaults.outlinedCardBorder().copy(
                        brush = Brush.linearGradient(
                            listOf(
                                if (state.isLastAnswerCorrect) FieldGreen else SeamRed,
                                if (state.isLastAnswerCorrect) FieldGreen else SeamRed
                            )
                        )
                    ),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    ) {
                        // Result Banner
                        Text(
                            text = state.hitType,
                            color = if (state.isLastAnswerCorrect) FieldGreen else SeamRed,
                            fontWeight = FontWeight.Black,
                            fontSize = 17.sp
                        )

                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = question?.explanation ?: "",
                            color = Color.White.copy(alpha = 0.9f),
                            fontSize = 13.sp,
                            lineHeight = 18.sp
                        )

                        // Fun Fact
                        if (!question?.funFact.isNullOrBlank()) {
                            Spacer(modifier = Modifier.height(10.dp))
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(BaseballNavyDark.copy(alpha = 0.7f))
                                    .padding(10.dp)
                            ) {
                                Row(verticalAlignment = Alignment.Top) {
                                    Icon(
                                        imageVector = Icons.Default.Info,
                                        contentDescription = "Fun Fact",
                                        tint = TrophyGold,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = "DID YOU KNOW: ${question?.funFact}",
                                        color = TrophyGold,
                                        fontSize = 11.sp,
                                        lineHeight = 15.sp,
                                        fontWeight = FontWeight.Medium
                                    )
                                }
                            }
                        }

                        if (!state.isGameOver) {
                            Spacer(modifier = Modifier.height(14.dp))
                            Button(
                                onClick = onNextQuestion,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = TrophyGold,
                                    contentColor = BaseballNavyDark
                                ),
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp)
                                    .testTag("next_pitch_button")
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.Center
                                ) {
                                    Text(
                                        text = "NEXT PITCH",
                                        fontWeight = FontWeight.Black,
                                        fontSize = 14.sp
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Icon(
                                        imageVector = Icons.Default.PlayArrow,
                                        contentDescription = "Next",
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
