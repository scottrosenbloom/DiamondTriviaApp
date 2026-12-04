package com.example.model

enum class ChallengeType(
    val id: String,
    val title: String,
    val description: String,
    val badge: String,
    val isEndless: Boolean = false,
    val totalInningsOrQuestions: Int = 9
) {
    STANDARD(
        id = "standard",
        title = "9-Inning Classic",
        description = "Standard 9-question game. 1 question per half-inning with 3 strikes.",
        badge = "⚾ Standard",
        isEndless = false,
        totalInningsOrQuestions = 9
    ),
    ENDLESS_INNINGS(
        id = "endless_innings",
        title = "Extra Innings Endless",
        description = "A never-ending series of challenges! Keep hitting until you rack up 3 strikes.",
        badge = "♾️ Endless",
        isEndless = true,
        totalInningsOrQuestions = 999
    ),
    GRAND_SLAM_STREAK(
        id = "grand_slam",
        title = "Grand Slam Streak",
        description = "Streak challenge! Load the bases with 3 hits, then hit a Grand Slam on the 4th for 4x points.",
        badge = "💥 Grand Slam",
        isEndless = false,
        totalInningsOrQuestions = 12
    ),
    DAILY_NINE(
        id = "daily",
        title = "Daily Diamond Challenge",
        description = "Today's hand-picked challenge. Compare your score with all daily contenders globally.",
        badge = "📅 Daily",
        isEndless = false,
        totalInningsOrQuestions = 9
    ),
    SPEED_ROUND(
        id = "speed_round",
        title = "Pitcher's Duel Blitz",
        description = "Fast-paced trivia blitz! 10-second pitch clock per question. Think fast or take a strike!",
        badge = "⏱️ Blitz",
        isEndless = false,
        totalInningsOrQuestions = 10
    );

    companion object {
        fun fromId(id: String): ChallengeType {
            return entries.find { it.id.equals(id, ignoreCase = true) } ?: STANDARD
        }
    }
}
