package com.example.data.repository

import com.example.data.local.AcademyBackupData
import com.example.data.local.AcademyDao
import com.example.data.local.AwardedQuestionEntity
import com.example.data.local.DailyChallengeEntity
import com.example.data.local.LessonProgressEntity
import com.example.data.local.QuizAttemptEntity
import com.example.data.local.StudentStatsEntity
import com.example.data.local.WrongQuestionEntity
import com.example.data.model.AcademyBadge
import com.example.data.model.AcademyLevel
import com.example.data.model.StudentTitle
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

data class WeakTenseInfo(
    val lessonId: Int,
    val wrongCount: Int,
    val bestScore: Int
)

data class StudentDashboardState(
    val stats: StudentStatsEntity = StudentStatsEntity(),
    val level: AcademyLevel = AcademyRepository.levels.first(),
    val lessonProgressMap: Map<Int, LessonProgressEntity> = emptyMap(),
    val quizAttempts: List<QuizAttemptEntity> = emptyList(),
    val todayChallenge: DailyChallengeEntity? = null,
    val wrongQuestions: List<WrongQuestionEntity> = emptyList(),
    val weakestTenses: List<WeakTenseInfo> = emptyList(),
    val completedLessonsCount: Int = 0,
    val totalStars: Int = 0,
    val averageQuizScore: Int = 0,
    val passedQuizzesCount: Int = 0,
    val progressPercent: Int = 0,
    val unlockedBadges: Set<String> = emptySet(),
    val unlockedTitles: Set<String> = emptySet(),
    val currentTitle: StudentTitle? = null,
    val openedChests: Set<Int> = emptySet(),
    val availableChests: List<Int> = emptyList(),
    val canSpinWheelToday: Boolean = false,
    val hasSpunWheelToday: Boolean = false,
    val isGraduated: Boolean = false
)

class AcademyRepository(private val dao: AcademyDao) {

    val todayDateKey: String
        get() = formatDate(Calendar.getInstance())

    fun observeDashboardState(): Flow<StudentDashboardState> {
        val dateKey = todayDateKey
        return combine(
            dao.observeStudentStats(),
            dao.observeAllLessonProgress(),
            dao.observeAllQuizAttempts(),
            dao.observeDailyChallenge(dateKey),
            dao.observeWrongQuestions()
        ) { statsOrNull, progressList, attempts, todayChallenge, wrongList ->
            val stats = statsOrNull ?: StudentStatsEntity()
            val progressMap = progressList.associateBy { it.lessonId }
            val completedCount = progressList.count { it.isCompleted }
            val totalStars = progressList.sumOf { it.starsEarned }
            val passedCount = attempts.count { it.passed }
            val percent = ((completedCount.toFloat() / 12f) * 100f).toInt().coerceIn(0, 100)

            val completedScores = progressList.filter { it.isCompleted }.map { it.bestQuizScore }
            val avgScore = if (completedScores.isNotEmpty()) completedScores.average().toInt() else 0

            val badges = parseSet(stats.unlockedBadgeIds)
            val titles = parseSet(stats.unlockedTitleIds)
            val latestTitle = studentTitles.lastOrNull { titles.contains(it.id) }
            val openedChests = parseSet(stats.openedChests).mapNotNull { it.toIntOrNull() }.toSet()
            val availableChests = listOf(3, 6, 9, 12).filter { milestone ->
                completedCount >= milestone && !openedChests.contains(milestone)
            }

            // Compute weakest tenses from wrong questions & low best scores
            val wrongByLesson = wrongList.groupBy { it.lessonId }
            val weakest = (1..12).mapNotNull { id ->
                val wrongs = wrongByLesson[id]?.sumOf { it.wrongCount } ?: 0
                val prog = progressMap[id]
                val best = prog?.bestQuizScore ?: 0
                val needsReview = wrongs > 0 || (prog != null && prog.attemptsCount > 0 && best < 80)
                if (needsReview) WeakTenseInfo(id, wrongs, best) else null
            }.sortedWith(compareByDescending<WeakTenseInfo> { it.wrongCount }.thenBy { it.bestScore })
                .take(4)

            val hasTaskToday = stats.lastActivityTaskDate == dateKey
            val spunToday = stats.lastWheelDate == dateKey

            StudentDashboardState(
                stats = stats,
                level = resolveLevel(stats.totalXp, completedCount),
                lessonProgressMap = progressMap,
                quizAttempts = attempts,
                todayChallenge = todayChallenge,
                wrongQuestions = wrongList,
                weakestTenses = weakest,
                completedLessonsCount = completedCount,
                totalStars = totalStars,
                averageQuizScore = avgScore,
                passedQuizzesCount = passedCount,
                progressPercent = percent,
                unlockedBadges = badges,
                unlockedTitles = titles,
                currentTitle = latestTitle,
                openedChests = openedChests,
                availableChests = availableChests,
                canSpinWheelToday = hasTaskToday && !spunToday,
                hasSpunWheelToday = spunToday,
                isGraduated = completedCount >= 12
            )
        }
    }

    fun observeAllDailyChallenges(): Flow<List<DailyChallengeEntity>> =
        dao.observeAllDailyChallenges()

    suspend fun ensureInitialized() {
        if (dao.getStudentStatsOnce() == null) {
            dao.upsertStudentStats(StudentStatsEntity())
        }
    }

    suspend fun updateStudentName(name: String) {
        val clean = name.trim().ifEmpty { "طالب الأكاديمية" }
        val current = dao.getStudentStatsOnce() ?: StudentStatsEntity()
        dao.upsertStudentStats(current.copy(studentName = clean))
    }

    suspend fun markLessonSectionVisited(lessonId: Int, sectionIndex: Int) {
        if (sectionIndex !in 0..7) return
        val existing = dao.getLessonProgressOnce(lessonId) ?: LessonProgressEntity(lessonId = lessonId)
        val bit = 1 shl sectionIndex
        val alreadyVisited = (existing.sectionsReadMask and bit) != 0
        val updatedMask = existing.sectionsReadMask or bit
        dao.upsertLessonProgress(
            existing.copy(
                sectionsReadMask = updatedMask,
                lastStudiedAt = System.currentTimeMillis()
            )
        )
        if (!alreadyVisited) {
            val current = dao.getStudentStatsOnce() ?: StudentStatsEntity()
            val (newStreak, todayKey) = computeUpdatedStreak(current)
            dao.upsertStudentStats(
                current.copy(
                    totalXp = current.totalXp + 5,
                    currentStreak = newStreak,
                    bestStreak = maxOf(current.bestStreak, newStreak),
                    lastActiveDate = todayKey,
                    lastActivityTaskDate = todayKey
                )
            )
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
        val safeTotal = totalQuestions.coerceAtLeast(1)
        val correctCount = correctQuestionIds.size
        val scorePercent = ((correctCount.toFloat() / safeTotal.toFloat()) * 100f).toInt().coerceIn(0, 100)
        val passed = scorePercent >= 60

        // Anti-farming XP calculation:
        // 1. +5 XP ONLY for unique questions never rewarded before
        val alreadyAwarded = dao.getAllAwardedQuestionIds().toSet()
        val newlyAwardedIds = correctQuestionIds.distinct().filter { !alreadyAwarded.contains(it) }
        if (newlyAwardedIds.isNotEmpty()) {
            dao.insertAwardedQuestions(newlyAwardedIds.map { AwardedQuestionEntity(it) })
        }
        var xpEarned = newlyAwardedIds.size * 5

        // Track wrong questions automatically and clear fixed ones
        correctQuestionIds.forEach { qId ->
            dao.deleteWrongQuestionById(qId)
        }
        wrongQuestionItems.forEach { (qId, qLessonId) ->
            val prev = dao.getWrongQuestionOnce(qId)
            dao.upsertWrongQuestion(
                WrongQuestionEntity(
                    questionId = qId,
                    lessonId = qLessonId,
                    wrongCount = (prev?.wrongCount ?: 0) + 1,
                    lastMissedAt = System.currentTimeMillis()
                )
            )
        }

        var newlyCompletedLesson = false
        var stats = dao.getStudentStatsOnce() ?: StudentStatsEntity()

        // 2. Lesson XP: +20 completion + 10 quiz finish = +30 XP (once), +30 XP for 100% (once)
        if (quizType == "LESSON" && lessonId != null) {
            val existing = dao.getLessonProgressOnce(lessonId) ?: LessonProgressEntity(lessonId = lessonId)
            val wasCompleted = existing.isCompleted
            val nowCompleted = wasCompleted || passed
            newlyCompletedLesson = !wasCompleted && passed

            var lessonRewarded = existing.lessonPassXpRewarded
            if (passed && !lessonRewarded) {
                xpEarned += 30 // +20 completing lesson + 10 finishing lesson quiz
                lessonRewarded = true
            }

            var hundredRewarded = existing.hundredPercentRewarded
            if (scorePercent == 100 && !hundredRewarded) {
                xpEarned += 30
                hundredRewarded = true
            }

            val best = maxOf(existing.bestQuizScore, scorePercent)
            val stars = computeStars(best)

            dao.upsertLessonProgress(
                existing.copy(
                    isCompleted = nowCompleted,
                    bestQuizScore = best,
                    starsEarned = stars,
                    attemptsCount = existing.attemptsCount + 1,
                    lastStudiedAt = System.currentTimeMillis(),
                    lessonPassXpRewarded = lessonRewarded,
                    hundredPercentRewarded = hundredRewarded
                )
            )
        }

        // 3. Daily Challenge XP: +20 XP (once per calendar day) + 30 XP if 100%
        if (quizType == "DAILY_CHALLENGE") {
            val today = todayDateKey
            val existingDaily = dao.getDailyChallengeOnce(today)
            if (existingDaily == null || !existingDaily.completed) {
                xpEarned += 20
                if (scorePercent == 100) xpEarned += 30
                dao.upsertDailyChallenge(
                    DailyChallengeEntity(
                        dateKey = today,
                        completed = true,
                        scorePercent = scorePercent,
                        totalQuestions = safeTotal,
                        xpEarned = xpEarned
                    )
                )
            }
        }

        // 4. Comprehensive / Group Exam XP: +50 XP once per unique exam key
        if (quizType == "COMPREHENSIVE" || quizType == "GROUP") {
            val key = "${quizType}_$param"
            val rewardedSet = parseSet(stats.comprehensiveRewardedTypes).toMutableSet()
            if (passed && !rewardedSet.contains(key)) {
                xpEarned += 50
                if (scorePercent == 100) xpEarned += 30
                rewardedSet.add(key)
                stats = stats.copy(comprehensiveRewardedTypes = rewardedSet.joinToString(","))
                dao.upsertStudentStats(stats)
            }
        }

        dao.insertQuizAttempt(
            QuizAttemptEntity(
                quizTitle = quizTitle,
                quizType = quizType,
                lessonId = lessonId,
                scorePercent = scorePercent,
                totalQuestions = safeTotal,
                correctAnswers = correctCount,
                passed = passed,
                xpEarned = xpEarned,
                isSpeedMode = isSpeedMode
            )
        )

        val evaluation = evaluateProgressBadgesAndTitles(
            xpToAdd = xpEarned,
            latestScorePercent = scorePercent,
            quizType = quizType,
            passed = passed,
            isSpeedMode = isSpeedMode,
            orderWordsCorrectInSession = orderWordsCorrectInSession
        )

        return QuizRecordOutcome(
            scorePercent = scorePercent,
            passed = passed,
            xpEarned = xpEarned + evaluation.bonusXpAdded,
            newlyCompletedLesson = newlyCompletedLesson,
            newlyUnlockedBadges = evaluation.newBadges,
            newlyUnlockedTitles = evaluation.newTitles
        )
    }

    suspend fun spinDailyWheel(rewardXp: Int, rewardLabel: String): Boolean {
        val today = todayDateKey
        val current = dao.getStudentStatsOnce() ?: StudentStatsEntity()
        if (current.lastWheelDate == today) return false
        dao.upsertStudentStats(
            current.copy(
                totalXp = current.totalXp + rewardXp,
                lastWheelDate = today,
                lastWheelRewardLabel = rewardLabel
            )
        )
        return true
    }

    suspend fun openRewardChest(milestone: Int): Int {
        val current = dao.getStudentStatsOnce() ?: StudentStatsEntity()
        val opened = parseSet(current.openedChests).mapNotNull { it.toIntOrNull() }.toMutableSet()
        if (opened.contains(milestone)) return 0
        val completedCount = (1..12).count { dao.getLessonProgressOnce(it)?.isCompleted == true }
        if (completedCount < milestone) return 0

        val rewardXp = when (milestone) {
            3 -> 35
            6 -> 50
            9 -> 75
            12 -> 100
            else -> 30
        }
        opened.add(milestone)
        dao.upsertStudentStats(
            current.copy(
                totalXp = current.totalXp + rewardXp,
                openedChests = opened.sorted().joinToString(",")
            )
        )
        return rewardXp
    }

    suspend fun resetAllProgress() {
        dao.clearLessonProgress()
        dao.clearQuizAttempts()
        dao.clearDailyChallenges()
        dao.clearAwardedQuestions()
        dao.clearWrongQuestions()
        val currentName = dao.getStudentStatsOnce()?.studentName ?: "طالب الأكاديمية"
        dao.upsertStudentStats(StudentStatsEntity(studentName = currentName))
    }

    suspend fun exportBackupData(
        followSystemTheme: Boolean,
        darkModeEnabled: Boolean,
        ttsSpeechRate: Float
    ): AcademyBackupData {
        return AcademyBackupData(
            stats = dao.getStudentStatsOnce() ?: StudentStatsEntity(),
            lessonProgress = dao.getAllLessonProgressOnce(),
            quizAttempts = dao.getAllQuizAttemptsOnce(),
            dailyChallenges = dao.getAllDailyChallengesOnce(),
            awardedQuestionIds = dao.getAllAwardedQuestionIds(),
            wrongQuestions = dao.getAllWrongQuestionsOnce(),
            followSystemTheme = followSystemTheme,
            darkModeEnabled = darkModeEnabled,
            ttsSpeechRate = ttsSpeechRate
        )
    }

    suspend fun restoreBackupData(data: AcademyBackupData) {
        dao.clearLessonProgress()
        dao.clearQuizAttempts()
        dao.clearDailyChallenges()
        dao.clearAwardedQuestions()
        dao.clearWrongQuestions()

        dao.upsertStudentStats(data.stats.copy(id = 1))
        if (data.lessonProgress.isNotEmpty()) {
            dao.insertLessonProgressList(data.lessonProgress)
        }
        if (data.quizAttempts.isNotEmpty()) {
            dao.insertQuizAttempts(data.quizAttempts)
        }
        if (data.dailyChallenges.isNotEmpty()) {
            dao.insertDailyChallenges(data.dailyChallenges)
        }
        if (data.awardedQuestionIds.isNotEmpty()) {
            dao.insertAwardedQuestions(data.awardedQuestionIds.map { AwardedQuestionEntity(it) })
        }
        if (data.wrongQuestions.isNotEmpty()) {
            dao.insertWrongQuestions(data.wrongQuestions)
        }
    }

    private data class EvaluationOutcome(
        val newBadges: List<AcademyBadge>,
        val newTitles: List<StudentTitle>,
        val bonusXpAdded: Int
    )

    private suspend fun evaluateProgressBadgesAndTitles(
        xpToAdd: Int,
        latestScorePercent: Int,
        quizType: String,
        passed: Boolean,
        isSpeedMode: Boolean,
        orderWordsCorrectInSession: Int
    ): EvaluationOutcome {
        val current = dao.getStudentStatsOnce() ?: StudentStatsEntity()
        val (newStreak, todayKey) = computeUpdatedStreak(current)
        val existingBadges = parseSet(current.unlockedBadgeIds).toMutableSet()
        val existingTitles = parseSet(current.unlockedTitleIds).toMutableSet()

        val progressList = (1..12).mapNotNull { dao.getLessonProgressOnce(it) }
        val completedLessons = progressList.filter { it.isCompleted }
        val completedCount = completedLessons.size
        val avgCompletedScore = if (completedLessons.isNotEmpty()) {
            completedLessons.map { it.bestQuizScore }.average()
        } else 0.0

        val presentDone = (1..4).all { id -> completedLessons.any { it.lessonId == id } }
        val pastDone = (5..8).all { id -> completedLessons.any { it.lessonId == id } }
        val futureDone = (9..12).all { id -> completedLessons.any { it.lessonId == id } }

        val updatedOrderCount = current.orderWordsSolved + orderWordsCorrectInSession

        // 1. +200 XP grand bonus for completing all 12 tenses (once)
        var allTwelveBonus = 0
        var allTensesBonusFlag = current.allTensesBonusAwarded
        if (completedCount >= 12 && !allTensesBonusFlag) {
            allTwelveBonus = 200
            allTensesBonusFlag = true
        }

        // 2. Evaluate Badges (including Secret Badges!)
        val candidateBadgeIds = mutableListOf<String>()
        if (completedCount >= 1) candidateBadgeIds += "first_lesson"
        if (completedCount >= 3) candidateBadgeIds += "three_lessons"
        if (presentDone) candidateBadgeIds += "present_master"
        if (pastDone) candidateBadgeIds += "past_master"
        if (futureDone) candidateBadgeIds += "future_master"
        if (latestScorePercent == 100) candidateBadgeIds += "perfect_score"
        if (quizType == "DAILY_CHALLENGE") candidateBadgeIds += "daily_hero"
        if (quizType == "COMPREHENSIVE" && passed) candidateBadgeIds += "grand_exam"
        if (newStreak >= 3) candidateBadgeIds += "streak_3"
        if (newStreak >= 7) candidateBadgeIds += "streak_7"
        if (completedCount >= 12) candidateBadgeIds += "academy_graduate"

        // Secret badges
        if (isSpeedMode && latestScorePercent == 100) candidateBadgeIds += "secret_speed_perfect"
        if (updatedOrderCount >= 10) candidateBadgeIds += "secret_word_architect"
        if (quizType == "DAILY_CHALLENGE" && latestScorePercent == 100) candidateBadgeIds += "secret_daily_100"

        val newBadges = mutableListOf<AcademyBadge>()
        var badgeBonusXp = 0
        for (id in candidateBadgeIds) {
            if (!existingBadges.contains(id)) {
                allBadges.firstOrNull { it.id == id }?.let { badge ->
                    existingBadges.add(id)
                    newBadges.add(badge)
                    badgeBonusXp += badge.xpBonus
                }
            }
        }

        // 3. Evaluate 4 Core Student Titles
        val bestComprehensive = dao.getBestComprehensiveScore() ?: 0
        val candidateTitles = mutableListOf<String>()
        if (completedCount >= 3) candidateTitles += "title_diligent"
        if (completedCount >= 6 && avgCompletedScore >= 70.0) candidateTitles += "title_successful"
        if (completedCount >= 9 && avgCompletedScore >= 85.0) candidateTitles += "title_ideal"
        if (completedCount >= 12 && (bestComprehensive >= 95 || (quizType == "COMPREHENSIVE" && latestScorePercent >= 95))) {
            candidateTitles += "title_outstanding"
        }

        val newTitles = mutableListOf<StudentTitle>()
        for (tId in candidateTitles) {
            if (!existingTitles.contains(tId)) {
                studentTitles.firstOrNull { it.id == tId }?.let { title ->
                    existingTitles.add(tId)
                    newTitles.add(title)
                }
            }
        }

        val totalAddedBonus = allTwelveBonus + badgeBonusXp
        val finalXp = current.totalXp + xpToAdd + totalAddedBonus
        if (finalXp >= 1000 && !existingBadges.contains("xp_1000")) {
            allBadges.firstOrNull { it.id == "xp_1000" }?.let { badge ->
                existingBadges.add(badge.id)
                newBadges.add(badge)
            }
        }

        dao.upsertStudentStats(
            current.copy(
                totalXp = finalXp,
                currentStreak = newStreak,
                bestStreak = maxOf(current.bestStreak, newStreak),
                lastActiveDate = todayKey,
                lastActivityTaskDate = todayKey,
                unlockedBadgeIds = existingBadges.joinToString(","),
                unlockedTitleIds = existingTitles.joinToString(","),
                orderWordsSolved = updatedOrderCount,
                allTensesBonusAwarded = allTensesBonusFlag
            )
        )

        return EvaluationOutcome(newBadges, newTitles, totalAddedBonus)
    }

    private fun computeUpdatedStreak(current: StudentStatsEntity): Pair<Int, String> {
        val todayCal = Calendar.getInstance()
        val todayKey = formatDate(todayCal)
        if (current.lastActiveDate == todayKey) {
            return current.currentStreak.coerceAtLeast(1) to todayKey
        }
        val yesterdayCal = Calendar.getInstance().apply { add(Calendar.DAY_OF_YEAR, -1) }
        val yesterdayKey = formatDate(yesterdayCal)
        val newStreak = if (current.lastActiveDate == yesterdayKey) {
            current.currentStreak + 1
        } else {
            1
        }
        return newStreak to todayKey
    }

    private fun formatDate(calendar: Calendar): String {
        val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        return sdf.format(calendar.time)
    }

    private fun parseSet(raw: String): Set<String> =
        raw.split(",").map { it.trim() }.filter { it.isNotEmpty() }.toSet()

    companion object {
        // 5 Student Levels required in Section 7
        val levels = listOf(
            AcademyLevel(1, "مبتدئ", 0, 200),
            AcademyLevel(2, "متعلم نشيط", 200, 500),
            AcademyLevel(3, "متعلم متقدم", 500, 900),
            AcademyLevel(4, "خبير الأزمنة", 900, 1400),
            AcademyLevel(5, "بطل الإنجليزية", 1400, 3000)
        )

        fun resolveLevel(xp: Int, completedLessons: Int = 0): AcademyLevel {
            if (completedLessons >= 12 && xp >= 1400) return levels.last()
            return levels.lastOrNull { xp >= it.minXp } ?: levels.first()
        }

        fun computeStars(scorePercent: Int): Int = when {
            scorePercent >= 95 -> 3
            scorePercent >= 80 -> 2
            scorePercent >= 60 -> 1
            else -> 0
        }

        // 4 Core Student Titles required in Section 7
        val studentTitles = listOf(
            StudentTitle(
                id = "title_diligent",
                titleAr = "الطالب المجتهد",
                requirementAr = "إكمال أول 3 دروس واجتياز اختباراتها بنجاح",
                congratsMessageAr = "مبارك! انطلاقتك القوية أثبتت جديتك واجتهادك في تعلم الأزمنة.",
                badgeColorHex = 0xFF059669
            ),
            StudentTitle(
                id = "title_successful",
                titleAr = "الطالب الناجح",
                requirementAr = "إكمال 6 أزمنة بمعدل 70% أو أكثر",
                congratsMessageAr = "أداء رائع! قطعت نصف الطريق بنجاح وثبات مميز.",
                badgeColorHex = 0xFF0284C7
            ),
            StudentTitle(
                id = "title_ideal",
                titleAr = "الطالب المثالي",
                requirementAr = "إكمال 9 أزمنة بمعدل 85% أو أكثر",
                congratsMessageAr = "إبداع وتميز! دقة إجاباتك تضعك في مصاف الطلبة المثاليين.",
                badgeColorHex = 0xFF4F46E5
            ),
            StudentTitle(
                id = "title_outstanding",
                titleAr = "الطالب المتفوق",
                requirementAr = "إكمال الأزمنة الـ12 واجتياز الاختبار النهائي بمعدل 95% فأكثر",
                congratsMessageAr = "تهانينا الكبرى! لقد بلغت القمة وأصبحت من أبطال أزمنة اللغة الإنجليزية!",
                badgeColorHex = 0xFFD97706
            )
        )

        val allBadges = listOf(
            AcademyBadge("first_lesson", "الخطوة الأولى", "أكملت أول درس بنجاح واجتزت اختباره.", 20, "star"),
            AcademyBadge("three_lessons", "انطلاقة قوية", "أكملت 3 دروس من أزمنة اللغة الإنجليزية.", 30, "rocket"),
            AcademyBadge("present_master", "بطل المضارع", "أتممت جميع أزمنة المضارع الأربعة بنجاح.", 50, "emerald"),
            AcademyBadge("past_master", "سيد الماضي", "أتممت جميع أزمنة الماضي الأربعة بنجاح.", 50, "history"),
            AcademyBadge("future_master", "صانع المستقبل", "أتممت جميع أزمنة المستقبل الأربعة بنجاح.", 50, "future"),
            AcademyBadge("perfect_score", "الدرجة الكاملة", "حققت 100% في أحد اختبارات الأكاديمية.", 30, "crown"),
            AcademyBadge("daily_hero", "متحدي اليوم", "أنجزت تحدي اليوم بنجاح وحافظت على نشاطك.", 25, "bolt"),
            AcademyBadge("streak_3", "التزام 3 أيام", "واصلت التعلم لمدة 3 أيام متتالية.", 40, "fire"),
            AcademyBadge("streak_7", "أسبوع التميز", "واصلت التعلم لمدة 7 أيام متتالية.", 80, "diamond"),
            AcademyBadge("xp_1000", "ألفية النقاط", "جمعت أكثر من 1000 نقطة خبرة XP.", 50, "medal"),
            AcademyBadge("grand_exam", "اجتياز الشامل", "نجحت في الاختبار الشامل للأزمنة الـ12.", 60, "shield"),
            AcademyBadge("academy_graduate", "خريج الأكاديمية", "أتممت الأزمنة الـ12 كاملة وتستحق شهادة التخرج!", 100, "trophy"),
            // 3 Secret Badges
            AcademyBadge("secret_speed_perfect", "برق السرعة", "حصلت على 100% في وضع اختبار السرعة الاختياري!", 60, "bolt", isSecret = true),
            AcademyBadge("secret_word_architect", "مهندس الجمل", "أجبت على 10 أسئلة ترتيب كلمات بشكل صحيح!", 50, "star", isSecret = true),
            AcademyBadge("secret_daily_100", "قناص التحدي", "حققت العلامة الكاملة 100% في تحدي اليوم!", 50, "diamond", isSecret = true)
        )
    }
}

data class QuizRecordOutcome(
    val scorePercent: Int,
    val passed: Boolean,
    val xpEarned: Int,
    val newlyCompletedLesson: Boolean,
    val newlyUnlockedBadges: List<AcademyBadge>,
    val newlyUnlockedTitles: List<StudentTitle>
)
