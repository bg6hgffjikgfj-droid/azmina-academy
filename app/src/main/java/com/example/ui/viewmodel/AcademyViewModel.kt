package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.curriculum.CurriculumRepository
import com.example.data.local.AcademyDatabase
import com.example.data.local.AppPreferences
import com.example.data.local.DailyChallengeEntity
import com.example.data.local.UserPreferencesDataStore
import com.example.data.repository.AcademyRepository
import com.example.data.repository.QuizRecordOutcome
import com.example.data.repository.StudentDashboardState
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class AcademyViewModel(application: Application) : AndroidViewModel(application) {

    private val database = AcademyDatabase.getInstance(application)
    private val repository = AcademyRepository(database.academyDao())
    private val prefsStore = UserPreferencesDataStore(application)

    val dashboardState: StateFlow<StudentDashboardState> = repository.observeDashboardState()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = StudentDashboardState()
        )

    val preferences: StateFlow<AppPreferences> = prefsStore.preferencesFlow
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = AppPreferences()
        )

    val dailyHistory: StateFlow<List<DailyChallengeEntity>> = repository.observeAllDailyChallenges()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val todayDateKey: String
        get() = repository.todayDateKey

    init {
        viewModelScope.launch {
            repository.ensureInitialized()
        }
    }

    fun getNextRecommendedLessonId(): Int {
        val progressMap = dashboardState.value.lessonProgressMap
        return CurriculumRepository.allLessons
            .firstOrNull { progressMap[it.id]?.isCompleted != true }
            ?.id ?: 1
    }

    fun markSectionVisited(lessonId: Int, sectionIndex: Int) {
        viewModelScope.launch {
            repository.markLessonSectionVisited(lessonId, sectionIndex)
        }
    }

    suspend fun recordQuizResult(
        quizTitle: String,
        quizType: String,
        lessonId: Int?,
        correctQuestionIds: List<String>,
        wrongQuestionItems: List<Pair<String, Int>>,
        orderWordsCorrectInSession: Int,
        totalQuestions: Int,
        isSpeedMode: Boolean,
        param: String
    ): QuizRecordOutcome {
        return repository.recordQuizResult(
            quizTitle = quizTitle,
            quizType = quizType,
            lessonId = lessonId,
            correctQuestionIds = correctQuestionIds,
            wrongQuestionItems = wrongQuestionItems,
            orderWordsCorrectInSession = orderWordsCorrectInSession,
            totalQuestions = totalQuestions,
            isSpeedMode = isSpeedMode,
            param = param
        )
    }

    suspend fun spinDailyWheel(rewardXp: Int, rewardLabel: String): Boolean {
        return repository.spinDailyWheel(rewardXp, rewardLabel)
    }

    suspend fun openRewardChest(milestone: Int): Int {
        return repository.openRewardChest(milestone)
    }

    fun updateStudentName(name: String) {
        viewModelScope.launch {
            repository.updateStudentName(name)
        }
    }

    fun setThemeMode(followSystem: Boolean, darkMode: Boolean) {
        viewModelScope.launch {
            prefsStore.setThemeMode(followSystem, darkMode)
        }
    }

    fun setTtsSpeechRate(rate: Float) {
        viewModelScope.launch {
            prefsStore.setTtsSpeechRate(rate)
        }
    }

    fun resetAllProgress() {
        viewModelScope.launch {
            repository.resetAllProgress()
        }
    }

    suspend fun exportBackupJson(): String {
        val prefs = preferences.value
        val data = repository.exportBackupData(
            followSystemTheme = prefs.followSystemTheme,
            darkModeEnabled = prefs.darkModeEnabled,
            ttsSpeechRate = prefs.ttsSpeechRate
        )
        return com.example.data.local.BackupManager.serializeToJson(data)
    }

    suspend fun importBackupJson(jsonString: String): Result<Unit> {
        val parsed = com.example.data.local.BackupManager.deserializeFromJson(jsonString)
        return parsed.map { data ->
            repository.restoreBackupData(data)
            prefsStore.setThemeMode(data.followSystemTheme, data.darkModeEnabled)
            prefsStore.setTtsSpeechRate(data.ttsSpeechRate)
        }
    }

    fun recordAdPromptShown() {
        viewModelScope.launch {
            prefsStore.recordAdPromptShown(todayDateKey)
        }
    }

    fun recordAdClick() {
        viewModelScope.launch {
            prefsStore.recordAdClick()
        }
    }
}
