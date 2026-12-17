package com.example

import com.example.ads.AdConfig
import com.example.ads.HilltopAdManager
import com.example.data.curriculum.CurriculumRepository
import com.example.data.local.AcademyBackupData
import com.example.data.local.BackupManager
import com.example.data.local.DailyChallengeEntity
import com.example.data.local.LessonProgressEntity
import com.example.data.local.QuizAttemptEntity
import com.example.data.local.StudentStatsEntity
import com.example.data.local.WrongQuestionEntity
import com.example.data.model.QuestionType
import com.example.data.model.TenseGroup
import com.example.data.repository.AcademyRepository
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class CurriculumUnitTest {

    @Test
    fun curriculumHasAllTwelveDistinctLessons() {
        val lessons = CurriculumRepository.allLessons
        assertEquals(12, lessons.size)
        assertEquals((1..12).toList(), lessons.map { it.id })
        assertEquals(4, lessons.count { it.group == TenseGroup.PRESENT })
        assertEquals(4, lessons.count { it.group == TenseGroup.PAST })
        assertEquals(4, lessons.count { it.group == TenseGroup.FUTURE })
    }

    @Test
    fun everyLessonHasCompleteRequiredSectionsAndTwentyQualityQuizQuestions() {
        val allQuestionIds = mutableSetOf<String>()
        val seenTypes = mutableSetOf<QuestionType>()

        CurriculumRepository.allLessons.forEach { lesson ->
            assertTrue("Lesson ${lesson.id} intro blank", lesson.introMeaningAr.isNotBlank())
            assertTrue("Lesson ${lesson.id} formula blank", lesson.structure.formula.isNotBlank())
            assertTrue("Lesson ${lesson.id} negative rule blank", lesson.negativeRuleAr.isNotBlank())
            assertTrue("Lesson ${lesson.id} question rule blank", lesson.questionRuleAr.isNotBlank())
            assertTrue("Lesson ${lesson.id} affirmative < 10", lesson.affirmativeExamples.size >= 10)
            assertTrue("Lesson ${lesson.id} negative < 10", lesson.negativeExamples.size >= 10)
            assertTrue("Lesson ${lesson.id} question < 10", lesson.questionExamples.size >= 10)
            assertTrue("Lesson ${lesson.id} signal words empty", lesson.signalWords.isNotEmpty())
            assertTrue("Lesson ${lesson.id} common mistakes empty", lesson.commonMistakes.isNotEmpty())
            assertTrue(
                "Lesson ${lesson.id} quiz questions ${lesson.quizQuestions.size} < 20",
                lesson.quizQuestions.size >= 20
            )
            lesson.quizQuestions.forEach { q ->
                assertTrue("Duplicate question id ${q.id}", allQuestionIds.add(q.id))
                assertTrue("Question ${q.id} prompt blank", q.promptAr.isNotBlank())
                assertTrue("Question ${q.id} explanation blank", q.explanationAr.isNotBlank())
                seenTypes.add(q.questionType)
                if (q.questionType == QuestionType.ORDER_WORDS) {
                    assertTrue("ORDER_WORDS ${q.id} must have >= 3 words", q.orderedWords.size >= 3)
                } else {
                    assertEquals("MCQ ${q.id} must have 4 options", 4, q.options.size)
                    assertEquals("MCQ ${q.id} options must be distinct", 4, q.options.distinct().size)
                    assertTrue("MCQ ${q.id} option blank", q.options.all { it.isNotBlank() })
                    assertTrue("MCQ ${q.id} invalid correctIndex", q.correctIndex in q.options.indices)
                }
            }
        }

        // All 10 required question types must appear across the curriculum bank
        assertEquals(QuestionType.entries.toSet(), seenTypes)
    }

    @Test
    fun comparisonsAndSpecialQuizzesArePopulated() {
        assertEquals(7, CurriculumRepository.curatedComparisons.size)
        CurriculumRepository.curatedComparisons.forEach { pair ->
            assertTrue("Comparison ${pair.titleAr} missing miniQuiz", pair.miniQuiz.isNotEmpty())
        }

        val daily = CurriculumRepository.getDailyChallengeQuestions("2026-12-16")
        assertEquals(10, daily.size)

        val groupPresent = CurriculumRepository.getGroupQuizQuestions(TenseGroup.PRESENT)
        assertEquals(16, groupPresent.size)

        val comprehensive = CurriculumRepository.getComprehensiveQuizQuestions()
        assertEquals(24, comprehensive.size)

        val sampleIds = comprehensive.take(3).map { it.id }
        assertEquals(3, CurriculumRepository.getQuestionsByIds(sampleIds).size)
    }

    @Test
    fun levelsTitlesAndStarsWorkCorrectly() {
        assertEquals(5, AcademyRepository.levels.size)
        assertEquals(4, AcademyRepository.studentTitles.size)
        assertEquals(3, AcademyRepository.computeStars(96))
        assertEquals(2, AcademyRepository.computeStars(85))
        assertEquals(1, AcademyRepository.computeStars(60))
        assertEquals(0, AcademyRepository.computeStars(50))
        assertEquals(1, AcademyRepository.resolveLevel(0, 0).levelNumber)
        assertEquals(5, AcademyRepository.resolveLevel(1500, 12).levelNumber)
    }

    @Test
    fun hilltopAdConfigAndFrequencyCappingWorkAsRequired() {
        assertEquals("https://motionless-bus.com/etyDCx", AdConfig.HILLTOP_DIRECT_LINK_URL)
        assertTrue(AdConfig.isAdConfigured())

        val now = 1_000_000_000L
        assertTrue(HilltopAdManager.shouldShowResultSupportCard(0, 0L, now))
        assertTrue(HilltopAdManager.shouldShowContextualSupportCard(AdConfig.MAX_DAILY_AD_PROMPTS - 1, 0L, now))
        assertFalse(HilltopAdManager.shouldShowResultSupportCard(AdConfig.MAX_DAILY_AD_PROMPTS, 0L, now))
        assertFalse(HilltopAdManager.shouldShowContextualSupportCard(AdConfig.MAX_DAILY_AD_PROMPTS, 0L, now))
        assertFalse(HilltopAdManager.canOpenAdNow(now - 10_000L, now))
        assertEquals(50L, HilltopAdManager.remainingCooldownSeconds(now - 10_000L, now))
        assertTrue(HilltopAdManager.canOpenAdNow(now - 90_000L, now))
        assertEquals(0L, HilltopAdManager.remainingCooldownSeconds(now - 90_000L, now))
    }

    @Test
    fun backupRoundTripPreservesAllStudentProgress() {
        val original = AcademyBackupData(
            stats = StudentStatsEntity(
                studentName = "أحمد محمد",
                totalXp = 450,
                currentStreak = 4,
                bestStreak = 6,
                unlockedBadgeIds = "first_lesson,three_lessons",
                unlockedTitleIds = "title_diligent",
                orderWordsSolved = 5
            ),
            lessonProgress = listOf(
                LessonProgressEntity(lessonId = 1, isCompleted = true, bestQuizScore = 95, starsEarned = 3)
            ),
            quizAttempts = listOf(
                QuizAttemptEntity(
                    quizTitle = "اختبار الدرس 1",
                    quizType = "LESSON",
                    lessonId = 1,
                    scorePercent = 95,
                    totalQuestions = 20,
                    correctAnswers = 19,
                    passed = true,
                    xpEarned = 125
                )
            ),
            dailyChallenges = listOf(
                DailyChallengeEntity(dateKey = "2026-12-16", completed = true, scorePercent = 90, totalQuestions = 10, xpEarned = 65)
            ),
            awardedQuestionIds = listOf("l1_q1", "l1_q2"),
            wrongQuestions = listOf(WrongQuestionEntity(questionId = "l1_q3", lessonId = 1, wrongCount = 2)),
            followSystemTheme = false,
            darkModeEnabled = true,
            ttsSpeechRate = 0.85f
        )

        val json = BackupManager.serializeToJson(original)
        val restored = BackupManager.deserializeFromJson(json).getOrThrow()

        assertEquals(original.stats.studentName, restored.stats.studentName)
        assertEquals(original.stats.totalXp, restored.stats.totalXp)
        assertEquals(original.stats.unlockedTitleIds, restored.stats.unlockedTitleIds)
        assertEquals(1, restored.lessonProgress.size)
        assertEquals(95, restored.lessonProgress.first().bestQuizScore)
        assertEquals(1, restored.quizAttempts.size)
        assertEquals(1, restored.dailyChallenges.size)
        assertEquals(listOf("l1_q1", "l1_q2"), restored.awardedQuestionIds)
        assertEquals(1, restored.wrongQuestions.size)
        assertEquals(false, restored.followSystemTheme)
        assertEquals(true, restored.darkModeEnabled)
    }
}
