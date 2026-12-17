package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "student_stats")
data class StudentStatsEntity(
    @PrimaryKey val id: Int = 1,
    val studentName: String = "طالب الأكاديمية",
    val totalXp: Int = 0,
    val currentStreak: Int = 0,
    val bestStreak: Int = 0,
    val lastActiveDate: String = "",
    val lastActivityTaskDate: String = "",
    val lastWheelDate: String = "",
    val lastWheelRewardLabel: String = "",
    val openedChests: String = "",
    val unlockedBadgeIds: String = "",
    val unlockedTitleIds: String = "",
    val orderWordsSolved: Int = 0,
    val allTensesBonusAwarded: Boolean = false,
    val comprehensiveRewardedTypes: String = ""
)

@Entity(tableName = "lesson_progress")
data class LessonProgressEntity(
    @PrimaryKey val lessonId: Int,
    val isCompleted: Boolean = false,
    val bestQuizScore: Int = 0,
    val starsEarned: Int = 0,
    val attemptsCount: Int = 0,
    val sectionsReadMask: Int = 0,
    val lastStudiedAt: Long = 0L,
    val lessonPassXpRewarded: Boolean = false,
    val hundredPercentRewarded: Boolean = false
)

@Entity(tableName = "quiz_attempts")
data class QuizAttemptEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val quizTitle: String,
    val quizType: String,
    val lessonId: Int? = null,
    val scorePercent: Int,
    val totalQuestions: Int,
    val correctAnswers: Int,
    val passed: Boolean,
    val xpEarned: Int,
    val isSpeedMode: Boolean = false,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "daily_challenges")
data class DailyChallengeEntity(
    @PrimaryKey val dateKey: String,
    val completed: Boolean = false,
    val scorePercent: Int = 0,
    val totalQuestions: Int = 0,
    val xpEarned: Int = 0
)

@Entity(tableName = "awarded_questions")
data class AwardedQuestionEntity(
    @PrimaryKey val questionId: String,
    val awardedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "wrong_questions")
data class WrongQuestionEntity(
    @PrimaryKey val questionId: String,
    val lessonId: Int,
    val wrongCount: Int = 1,
    val lastMissedAt: Long = System.currentTimeMillis()
)
