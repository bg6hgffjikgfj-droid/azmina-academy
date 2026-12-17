package com.example.ui.navigation

object AcademyRoutes {
    const val HOME = "home"
    const val TENSES = "tenses"
    const val QUIZZES = "quizzes"
    const val DAILY_CHALLENGE = "daily_challenge"
    const val DICTIONARY = "dictionary"
    const val COMPARE = "compare"
    const val ACHIEVEMENTS = "achievements"
    const val PROGRESS = "progress"
    const val QUICK_REVISION = "quick_revision"
    const val SETTINGS = "settings"
    const val ABOUT = "about"
    const val PRIVACY = "privacy"
    const val LESSON = "lesson/{lessonId}"
    const val QUIZ = "quiz/{quizType}/{param}/{speedMode}"

    fun lessonRoute(lessonId: Int): String = "lesson/$lessonId"
    fun quizRoute(quizType: String, param: String = "0", speedMode: Boolean = false): String =
        "quiz/$quizType/$param/$speedMode"
}
