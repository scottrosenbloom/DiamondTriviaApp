package com.example.model

enum class Difficulty(
    val id: String,
    val title: String,
    val subtitle: String,
    val scoreMultiplier: Double,
    val maxStrikes: Int,
    val timeLimitSeconds: Int
) {
    EASY(
        id = "easy",
        title = "Rookie",
        subtitle = "Classic legends, iconic teams & baseball basics",
        scoreMultiplier = 1.0,
        maxStrikes = 3,
        timeLimitSeconds = 30
    ),
    NORMAL(
        id = "normal",
        title = "All-Star",
        subtitle = "Milestone records, World Series & MVP legends",
        scoreMultiplier = 1.5,
        maxStrikes = 3,
        timeLimitSeconds = 20
    ),
    EXPERT(
        id = "expert",
        title = "Hall of Fame",
        subtitle = "Deep sabermetrics, Negro Leagues & obscure lore",
        scoreMultiplier = 2.5,
        maxStrikes = 3,
        timeLimitSeconds = 15
    );

    companion object {
        fun fromId(id: String): Difficulty {
            return entries.find { it.id.equals(id, ignoreCase = true) } ?: NORMAL
        }
    }
}
