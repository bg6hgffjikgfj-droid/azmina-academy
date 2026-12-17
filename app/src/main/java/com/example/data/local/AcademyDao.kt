package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface AcademyDao {

    @Query("SELECT * FROM student_stats WHERE id = 1")
    fun observeStudentStats(): Flow<StudentStatsEntity?>

    @Query("SELECT * FROM student_stats WHERE id = 1")
    suspend fun getStudentStatsOnce(): StudentStatsEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertStudentStats(stats: StudentStatsEntity)

    @Query("SELECT * FROM lesson_progress ORDER BY lessonId ASC")
    fun observeAllLessonProgress(): Flow<List<LessonProgressEntity>>

    @Query("SELECT * FROM lesson_progress WHERE lessonId = :lessonId")
    suspend fun getLessonProgressOnce(lessonId: Int): LessonProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertLessonProgress(progress: LessonProgressEntity)

    @Query("SELECT * FROM quiz_attempts ORDER BY timestamp DESC")
    fun observeAllQuizAttempts(): Flow<List<QuizAttemptEntity>>

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertQuizAttempt(attempt: QuizAttemptEntity)

    @Query("SELECT MAX(scorePercent) FROM quiz_attempts WHERE quizType = 'COMPREHENSIVE'")
    suspend fun getBestComprehensiveScore(): Int?

    @Query("SELECT * FROM daily_challenges WHERE dateKey = :dateKey")
    fun observeDailyChallenge(dateKey: String): Flow<DailyChallengeEntity?>

    @Query("SELECT * FROM daily_challenges WHERE dateKey = :dateKey")
    suspend fun getDailyChallengeOnce(dateKey: String): DailyChallengeEntity?

    @Query("SELECT * FROM daily_challenges ORDER BY dateKey DESC")
    fun observeAllDailyChallenges(): Flow<List<DailyChallengeEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertDailyChallenge(challenge: DailyChallengeEntity)

    @Query("SELECT questionId FROM awarded_questions")
    suspend fun getAllAwardedQuestionIds(): List<String>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAwardedQuestions(items: List<AwardedQuestionEntity>)

    @Query("SELECT * FROM wrong_questions ORDER BY wrongCount DESC, lastMissedAt DESC")
    fun observeWrongQuestions(): Flow<List<WrongQuestionEntity>>

    @Query("SELECT * FROM wrong_questions WHERE questionId = :questionId")
    suspend fun getWrongQuestionOnce(questionId: String): WrongQuestionEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertWrongQuestion(item: WrongQuestionEntity)

    @Query("DELETE FROM wrong_questions WHERE questionId = :questionId")
    suspend fun deleteWrongQuestionById(questionId: String)

    @Query("DELETE FROM lesson_progress")
    suspend fun clearLessonProgress()

    @Query("DELETE FROM quiz_attempts")
    suspend fun clearQuizAttempts()

    @Query("DELETE FROM daily_challenges")
    suspend fun clearDailyChallenges()

    @Query("DELETE FROM awarded_questions")
    suspend fun clearAwardedQuestions()

    @Query("DELETE FROM wrong_questions")
    suspend fun clearWrongQuestions()

    @Query("SELECT * FROM lesson_progress ORDER BY lessonId ASC")
    suspend fun getAllLessonProgressOnce(): List<LessonProgressEntity>

    @Query("SELECT * FROM quiz_attempts ORDER BY timestamp DESC")
    suspend fun getAllQuizAttemptsOnce(): List<QuizAttemptEntity>

    @Query("SELECT * FROM daily_challenges ORDER BY dateKey DESC")
    suspend fun getAllDailyChallengesOnce(): List<DailyChallengeEntity>

    @Query("SELECT * FROM wrong_questions ORDER BY wrongCount DESC")
    suspend fun getAllWrongQuestionsOnce(): List<WrongQuestionEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLessonProgressList(items: List<LessonProgressEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuizAttempts(items: List<QuizAttemptEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDailyChallenges(items: List<DailyChallengeEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertWrongQuestions(items: List<WrongQuestionEntity>)
}
