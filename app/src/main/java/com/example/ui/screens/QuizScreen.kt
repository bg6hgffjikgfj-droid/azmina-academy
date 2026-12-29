package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Backspace
import androidx.compose.material.icons.rounded.Cancel
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.MilitaryTech
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Stars
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material.icons.rounded.TrendingUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.asAndroidBitmap
import androidx.compose.ui.graphics.layer.drawLayer
import androidx.compose.ui.graphics.rememberGraphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ads.HilltopAdManager
import com.example.data.curriculum.CurriculumRepository
import com.example.data.model.QuestionType
import com.example.data.model.QuizQuestion
import com.example.data.model.TenseGroup
import com.example.data.repository.QuizRecordOutcome
import com.example.ui.components.AcademyTopBar
import com.example.ui.components.ConfettiCelebrationOverlay
import com.example.ui.components.EnglishSpeakableRow
import com.example.ui.components.EnglishText
import com.example.ui.components.ExtraChallengeButton
import com.example.ui.components.OptionalAdSupportCard
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.ErrorRose
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.IndigoAccent
import com.example.ui.theme.SuccessGreen
import com.example.util.AppShareHelper
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.util.Random

private data class QuizAnswerReview(
    val question: QuizQuestion,
    val isCorrect: Boolean,
    val userAnswerDisplay: String,
    val correctAnswerDisplay: String,
    val timedOut: Boolean = false
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun QuizScreen(
    quizType: String,
    param: String,
    isSpeedMode: Boolean,
    todayDateKey: String,
    studentName: String,
    currentTitleAr: String?,
    adPromptsShownToday: Int,
    adDateKey: String,
    lastAdClickTimestampMs: Long,
    wrongQuestionIds: List<String>,
    previousBestScore: Int,
    onSubmitResult: suspend (
        quizTitle: String,
        quizType: String,
        lessonId: Int?,
        correctIds: List<String>,
        wrongItems: List<Pair<String, Int>>,
        orderWordsCorrect: Int,
        totalQuestions: Int,
        isSpeedMode: Boolean,
        param: String
    ) -> QuizRecordOutcome,
    onRecordAdPromptShown: () -> Unit,
    onRecordAdClick: () -> Unit,
    onSpeak: (String) -> Unit,
    onOpenNextLesson: (Int) -> Unit,
    onBack: () -> Unit
) {
    val lessonId: Int? = if (quizType == "LESSON") param.toIntOrNull() else null

    var retryKey by remember { mutableIntStateOf(0) }

    val (quizTitle, questions) = remember(quizType, param, todayDateKey, retryKey) {
        when (quizType) {
            "LESSON" -> {
                val lesson = CurriculumRepository.getLessonById(lessonId ?: 1)
                "اختبار الدرس ${lesson.id}: ${lesson.arabicName}" to
                    lesson.quizQuestions.distinctBy { it.id }.shuffled()
            }
            "DAILY_CHALLENGE" -> {
                "تحدي اليوم ($todayDateKey)" to
                    CurriculumRepository.getDailyChallengeQuestions(todayDateKey)
            }
            "GROUP" -> {
                val group = runCatching { TenseGroup.valueOf(param) }.getOrDefault(TenseGroup.PRESENT)
                "اختبار ${group.arabicTitle}" to CurriculumRepository.getGroupQuizQuestions(group)
            }
            "COMPREHENSIVE" -> {
                "الاختبار الشامل للأزمنة الـ12" to CurriculumRepository.getComprehensiveQuizQuestions()
            }
            "WRONG_REVIEW" -> {
                "مراجعة الأسئلة التي أخطأت فيها" to
                    CurriculumRepository.getQuestionsByIds(wrongQuestionIds).shuffled()
            }
            else -> {
                "تدريب تفاعلي سريع" to CurriculumRepository.getQuickPracticeQuestions()
            }
        }
    }

    var currentIndex by remember(retryKey) { mutableIntStateOf(0) }
    var selectedOption by remember(retryKey) { mutableStateOf<Int?>(null) }
    val selectedWordIndices = remember(retryKey, currentIndex) { mutableStateListOf<Int>() }
    var answerChecked by remember(retryKey) { mutableStateOf(false) }
    var timedOut by remember(retryKey) { mutableStateOf(false) }

    val correctIds = remember(retryKey) { mutableStateListOf<String>() }
    val wrongItems = remember(retryKey) { mutableStateListOf<Pair<String, Int>>() }
    val reviewedItems = remember(retryKey) { mutableStateListOf<QuizAnswerReview>() }
    var orderWordsCorrectCount by remember(retryKey) { mutableIntStateOf(0) }
    var outcome by remember(retryKey) { mutableStateOf<QuizRecordOutcome?>(null) }

    val scope = rememberCoroutineScope()
    val currentQuestion: QuizQuestion? = questions.getOrNull(currentIndex)

    // Shuffled words for ORDER_WORDS questions
    val shuffledWords = remember(currentQuestion?.id, retryKey) {
        val orig = currentQuestion?.orderedWords.orEmpty()
        if (orig.size <= 1) orig
        else {
            val seed = (currentQuestion?.id?.hashCode() ?: 0).toLong() + retryKey * 97L
            val candidate = orig.shuffled(Random(seed))
            if (candidate == orig) orig.reversed() else candidate
        }
    }

    // Optional Speed Mode 15-second timer per question
    val speedDurationMs = 15_000
    var remainingMs by remember(currentIndex, retryKey) { mutableIntStateOf(speedDurationMs) }

    LaunchedEffect(isSpeedMode, currentIndex, retryKey, answerChecked, outcome, questions.size) {
        if (isSpeedMode && !answerChecked && outcome == null && currentQuestion != null) {
            remainingMs = speedDurationMs
            while (remainingMs > 0 && !answerChecked) {
                delay(100L)
                remainingMs = (remainingMs - 100).coerceAtLeast(0)
            }
            if (remainingMs == 0 && !answerChecked) {
                timedOut = true
                answerChecked = true
                wrongItems.add(currentQuestion.id to currentQuestion.lessonId)
                val correctDisplay = if (currentQuestion.questionType == QuestionType.ORDER_WORDS) {
                    currentQuestion.orderedWords.joinToString(" ")
                } else {
                    currentQuestion.options.getOrElse(currentQuestion.correctIndex) { "" }
                }
                reviewedItems.add(
                    QuizAnswerReview(
                        question = currentQuestion,
                        isCorrect = false,
                        userAnswerDisplay = "انتهى الوقت!",
                        correctAnswerDisplay = correctDisplay,
                        timedOut = true
                    )
                )
            }
        }
    }

    fun evaluateCurrentAnswer() {
        val q = currentQuestion ?: return
        if (answerChecked) return
        if (q.questionType == QuestionType.ORDER_WORDS && q.orderedWords.isNotEmpty()) {
            val builtWords = selectedWordIndices.map { shuffledWords[it] }
            val isRight = builtWords == q.orderedWords
            if (isRight) {
                correctIds.add(q.id)
                orderWordsCorrectCount += 1
            } else {
                wrongItems.add(q.id to q.lessonId)
            }
            reviewedItems.add(
                QuizAnswerReview(
                    question = q,
                    isCorrect = isRight,
                    userAnswerDisplay = builtWords.joinToString(" "),
                    correctAnswerDisplay = q.orderedWords.joinToString(" ")
                )
            )
            answerChecked = true
        } else if (selectedOption != null) {
            val chosen = selectedOption!!
            val isRight = chosen == q.correctIndex
            if (isRight) {
                correctIds.add(q.id)
            } else {
                wrongItems.add(q.id to q.lessonId)
            }
            reviewedItems.add(
                QuizAnswerReview(
                    question = q,
                    isCorrect = isRight,
                    userAnswerDisplay = q.options.getOrElse(chosen) { "" },
                    correctAnswerDisplay = q.options.getOrElse(q.correctIndex) { "" }
                )
            )
            answerChecked = true
        }
    }

    Scaffold(
        topBar = {
            AcademyTopBar(
                title = if (isSpeedMode) "$quizTitle ⚡" else quizTitle,
                onBack = onBack
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter
        ) {
            if (questions.isEmpty()) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = Icons.Rounded.CheckCircle,
                        contentDescription = null,
                        tint = SuccessGreen,
                        modifier = Modifier.size(64.dp)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "سجلك خالٍ من الأخطاء حالياً!",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "أنت تتقن الأسئلة التي أجبت عنها. خض اختباراً جديداً للتحدي!",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(
                        onClick = onBack,
                        modifier = Modifier.height(48.dp),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text("العودة")
                    }
                }
            } else if (outcome != null) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
                    val effectivePromptsToday = if (adDateKey == todayDateKey) adPromptsShownToday else 0
                    QuizResultView(
                        quizTitle = quizTitle,
                        quizType = quizType,
                        lessonId = lessonId,
                        studentName = studentName,
                        effectiveTitleAr = outcome!!.newlyUnlockedTitles.lastOrNull()?.titleAr ?: currentTitleAr,
                        previousBestScore = previousBestScore,
                        correctCount = correctIds.size,
                        totalQuestions = questions.size,
                        outcome = outcome!!,
                        reviewedItems = reviewedItems,
                        adPromptsShownToday = effectivePromptsToday,
                        lastAdClickTimestampMs = lastAdClickTimestampMs,
                        onRecordAdPromptShown = onRecordAdPromptShown,
                        onRecordAdClick = onRecordAdClick,
                        onRetry = { retryKey += 1 },
                        onNextLesson = { nextId -> onOpenNextLesson(nextId) },
                        onDone = onBack
                    )
                    ConfettiCelebrationOverlay(visible = outcome!!.passed)
                }
            } else if (currentQuestion != null) {
                val animatedQuizProgress by animateFloatAsState(
                    targetValue = (currentIndex + 1).toFloat() / questions.size.toFloat(),
                    animationSpec = tween(durationMillis = 350),
                    label = "quiz_progress"
                )

                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .widthIn(max = 680.dp),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    if (previousBestScore > 0 && currentIndex == 0) {
                        item {
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = GoldAccent.copy(alpha = 0.12f),
                                border = BorderStroke(1.dp, GoldAccent.copy(alpha = 0.35f))
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 12.dp, vertical = 8.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.TrendingUp,
                                        contentDescription = null,
                                        tint = GoldAccent,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = "تحدّ نفسك! أعلى نتيجة سابقة لك هنا: $previousBestScore%",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = GoldAccent,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }

                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "السؤال ${currentIndex + 1} من ${questions.size}",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = IndigoAccent.copy(alpha = 0.12f)
                            ) {
                                Text(
                                    text = currentQuestion.questionType.labelAr,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = IndigoAccent,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        LinearProgressIndicator(
                            progress = { animatedQuizProgress },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(RoundedCornerShape(50)),
                            color = EmeraldPrimary,
                            trackColor = MaterialTheme.colorScheme.surfaceVariant,
                            strokeCap = StrokeCap.Round
                        )

                        if (isSpeedMode) {
                            Spacer(modifier = Modifier.height(8.dp))
                            val secLeft = ((remainingMs + 999) / 1000).coerceAtLeast(0)
                            val timerFraction = remainingMs.toFloat() / speedDurationMs.toFloat()
                            val timerColor = if (secLeft <= 4) ErrorRose else GoldAccent
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Timer,
                                    contentDescription = "الوقت المتبقي",
                                    tint = timerColor,
                                    modifier = Modifier.size(18.dp)
                                )
                                LinearProgressIndicator(
                                    progress = { timerFraction },
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(6.dp)
                                        .clip(RoundedCornerShape(50)),
                                    color = timerColor,
                                    trackColor = MaterialTheme.colorScheme.surfaceVariant,
                                    strokeCap = StrokeCap.Round
                                )
                                Text(
                                    text = "${secLeft}ث",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = timerColor
                                )
                            }
                        }
                    }

                    item {
                        Card(
                            shape = RoundedCornerShape(20.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.5f))
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text(
                                    text = currentQuestion.promptAr,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                if (currentQuestion.sentenceEn != null) {
                                    Spacer(modifier = Modifier.height(10.dp))
                                    Surface(
                                        shape = RoundedCornerShape(14.dp),
                                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f)
                                    ) {
                                        Box(modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)) {
                                            EnglishSpeakableRow(
                                                englishText = currentQuestion.sentenceEn,
                                                onSpeak = onSpeak,
                                                accentColor = EmeraldPrimary,
                                                fontSize = 17.sp
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }

                    if (currentQuestion.questionType == QuestionType.ORDER_WORDS && currentQuestion.orderedWords.isNotEmpty()) {
                        // Interactive Word Ordering Area
                        item {
                            val builtWords = selectedWordIndices.map { shuffledWords[it] }
                            val isOrderCorrect = builtWords == currentQuestion.orderedWords
                            Card(
                                shape = RoundedCornerShape(18.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = when {
                                        answerChecked && isOrderCorrect -> SuccessGreen.copy(alpha = 0.12f)
                                        answerChecked && !isOrderCorrect -> ErrorRose.copy(alpha = 0.12f)
                                        else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f)
                                    }
                                ),
                                border = BorderStroke(
                                    1.5.dp,
                                    when {
                                        answerChecked && isOrderCorrect -> SuccessGreen
                                        answerChecked && !isOrderCorrect -> ErrorRose
                                        else -> EmeraldPrimary.copy(alpha = 0.45f)
                                    }
                                )
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(14.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = "جملتك المرتبة (اضغط على الكلمة لإزالتها):",
                                            style = MaterialTheme.typography.labelMedium,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                        if (selectedWordIndices.isNotEmpty() && !answerChecked) {
                                            TextButton(
                                                onClick = { selectedWordIndices.clear() },
                                                modifier = Modifier.defaultMinSize(minHeight = 48.dp)
                                            ) {
                                                Icon(Icons.Rounded.Backspace, contentDescription = null, modifier = Modifier.size(16.dp))
                                                Spacer(modifier = Modifier.width(4.dp))
                                                Text("مسح")
                                            }
                                        }
                                    }
                                    Spacer(modifier = Modifier.height(6.dp))
                                    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                                        if (selectedWordIndices.isEmpty()) {
                                            Text(
                                                text = "Tap the words below in the correct order...",
                                                style = MaterialTheme.typography.bodyMedium,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                                modifier = Modifier.padding(vertical = 12.dp)
                                            )
                                        } else {
                                            FlowRow(
                                                modifier = Modifier.fillMaxWidth(),
                                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                                verticalArrangement = Arrangement.spacedBy(8.dp)
                                            ) {
                                                selectedWordIndices.forEachIndexed { pos, wordIdx ->
                                                    Surface(
                                                        shape = RoundedCornerShape(12.dp),
                                                        color = EmeraldPrimary.copy(alpha = 0.16f),
                                                        border = BorderStroke(1.dp, EmeraldPrimary),
                                                        modifier = Modifier
                                                            .defaultMinSize(minHeight = 48.dp)
                                                            .clickable(enabled = !answerChecked) {
                                                                selectedWordIndices.removeAt(pos)
                                                            }
                                                    ) {
                                                        Box(
                                                            contentAlignment = Alignment.Center,
                                                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
                                                        ) {
                                                            EnglishText(
                                                                text = shuffledWords[wordIdx],
                                                                color = EmeraldPrimary,
                                                                fontSize = 15.sp
                                                            )
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        item {
                            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                                FlowRow(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    shuffledWords.forEachIndexed { idx, word ->
                                        val alreadyUsed = selectedWordIndices.contains(idx)
                                        Surface(
                                            shape = RoundedCornerShape(12.dp),
                                            color = if (alreadyUsed) MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f)
                                            else MaterialTheme.colorScheme.surface,
                                            border = BorderStroke(
                                                1.dp,
                                                if (alreadyUsed) MaterialTheme.colorScheme.outline.copy(alpha = 0.25f)
                                                else IndigoAccent.copy(alpha = 0.55f)
                                            ),
                                            modifier = Modifier
                                                .defaultMinSize(minHeight = 48.dp)
                                                .clickable(enabled = !answerChecked && !alreadyUsed) {
                                                    selectedWordIndices.add(idx)
                                                }
                                                .testTag("word_chip_$idx")
                                        ) {
                                            Box(
                                                contentAlignment = Alignment.Center,
                                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
                                            ) {
                                                EnglishText(
                                                    text = word,
                                                    color = if (alreadyUsed) MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.4f)
                                                    else MaterialTheme.colorScheme.onSurface,
                                                    fontSize = 15.sp
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        // Standard 4-option MCQ
                        items(currentQuestion.options.size) { index ->
                            val optionText = currentQuestion.options[index]
                            val isSelected = selectedOption == index
                            val isCorrectOption = index == currentQuestion.correctIndex

                            val containerColor = when {
                                answerChecked && isCorrectOption -> SuccessGreen.copy(alpha = 0.14f)
                                answerChecked && isSelected && !isCorrectOption -> ErrorRose.copy(alpha = 0.14f)
                                isSelected -> EmeraldPrimary.copy(alpha = 0.12f)
                                else -> MaterialTheme.colorScheme.surface
                            }

                            val borderColor = when {
                                answerChecked && isCorrectOption -> SuccessGreen
                                answerChecked && isSelected && !isCorrectOption -> ErrorRose
                                isSelected -> EmeraldPrimary
                                else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
                            }

                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .defaultMinSize(minHeight = 48.dp)
                                    .clickable(enabled = !answerChecked) {
                                        selectedOption = index
                                    }
                                    .testTag("quiz_option_$index"),
                                shape = RoundedCornerShape(16.dp),
                                colors = CardDefaults.cardColors(containerColor = containerColor),
                                border = BorderStroke(if (isSelected || (answerChecked && isCorrectOption)) 2.dp else 1.dp, borderColor)
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 14.dp, vertical = 14.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Surface(
                                        shape = CircleShape,
                                        color = borderColor.copy(alpha = 0.18f),
                                        modifier = Modifier.size(30.dp)
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Text(
                                                text = ('A' + index).toString(),
                                                style = MaterialTheme.typography.labelMedium,
                                                fontWeight = FontWeight.Bold,
                                                color = if (isSelected || (answerChecked && isCorrectOption)) borderColor
                                                else MaterialTheme.colorScheme.onSurface
                                            )
                                        }
                                    }
                                    Spacer(modifier = Modifier.width(12.dp))
                                    EnglishText(
                                        text = optionText,
                                        modifier = Modifier.weight(1f),
                                        fontSize = 15.sp
                                    )
                                    if (answerChecked && isCorrectOption) {
                                        Icon(
                                            imageVector = Icons.Rounded.CheckCircle,
                                            contentDescription = "إجابة صحيحة",
                                            tint = SuccessGreen
                                        )
                                    } else if (answerChecked && isSelected) {
                                        Icon(
                                            imageVector = Icons.Rounded.Cancel,
                                            contentDescription = "إجابة خاطئة",
                                            tint = ErrorRose
                                        )
                                    }
                                }
                            }
                        }
                    }

                    item {
                        AnimatedVisibility(visible = answerChecked) {
                            val isUserRight = if (currentQuestion.questionType == QuestionType.ORDER_WORDS && currentQuestion.orderedWords.isNotEmpty()) {
                                !timedOut && selectedWordIndices.map { shuffledWords[it] } == currentQuestion.orderedWords
                            } else {
                                !timedOut && selectedOption == currentQuestion.correctIndex
                            }

                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = if (isUserRight) SuccessGreen.copy(alpha = 0.10f)
                                else GoldAccent.copy(alpha = 0.12f),
                                border = BorderStroke(
                                    1.dp,
                                    if (isUserRight) SuccessGreen.copy(alpha = 0.45f)
                                    else GoldAccent.copy(alpha = 0.45f)
                                )
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(14.dp),
                                    verticalAlignment = Alignment.Top
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Lightbulb,
                                        contentDescription = null,
                                        tint = if (isUserRight) SuccessGreen else GoldAccent,
                                        modifier = Modifier.size(22.dp)
                                    )
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Column {
                                        Text(
                                            text = when {
                                                isUserRight -> "أحسنت! إجابة صحيحة"
                                                timedOut -> "انتهى وقت السؤال!"
                                                else -> "التوضيح الصحيح:"
                                            },
                                            style = MaterialTheme.typography.titleSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = if (isUserRight) SuccessGreen else GoldAccent
                                        )
                                        if (!isUserRight && currentQuestion.questionType == QuestionType.ORDER_WORDS) {
                                            Spacer(modifier = Modifier.height(4.dp))
                                            EnglishText(
                                                text = currentQuestion.orderedWords.joinToString(" "),
                                                color = SuccessGreen,
                                                fontSize = 14.sp
                                            )
                                        }
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(
                                            text = currentQuestion.explanationAr,
                                            style = MaterialTheme.typography.bodyMedium
                                        )
                                    }
                                }
                            }
                        }
                    }

                    item {
                        Spacer(modifier = Modifier.height(4.dp))
                        val readyToCheck = if (currentQuestion.questionType == QuestionType.ORDER_WORDS && currentQuestion.orderedWords.isNotEmpty()) {
                            selectedWordIndices.size == shuffledWords.size
                        } else {
                            selectedOption != null
                        }

                        if (!answerChecked) {
                            Button(
                                onClick = { evaluateCurrentAnswer() },
                                enabled = readyToCheck,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(52.dp)
                                    .testTag("quiz_check_button"),
                                shape = RoundedCornerShape(16.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = EmeraldPrimary)
                            ) {
                                Text("تحقق من الإجابة", fontWeight = FontWeight.Bold)
                            }
                        } else {
                            val isLast = currentIndex >= questions.size - 1
                            Button(
                                onClick = {
                                    if (!isLast) {
                                        currentIndex += 1
                                        selectedOption = null
                                        timedOut = false
                                        answerChecked = false
                                    } else {
                                        scope.launch {
                                            outcome = onSubmitResult(
                                                quizTitle,
                                                quizType,
                                                lessonId,
                                                correctIds.toList(),
                                                wrongItems.toList(),
                                                orderWordsCorrectCount,
                                                questions.size,
                                                isSpeedMode,
                                                param
                                            )
                                        }
                                    }
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(52.dp)
                                    .testTag("quiz_next_button"),
                                shape = RoundedCornerShape(16.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = IndigoAccent)
                            ) {
                                Text(
                                    text = if (isLast) "عرض النتيجة النهائية" else "السؤال التالي",
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                    contentDescription = null
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun QuizResultView(
    quizTitle: String,
    quizType: String,
    lessonId: Int?,
    studentName: String,
    effectiveTitleAr: String?,
    previousBestScore: Int,
    correctCount: Int,
    totalQuestions: Int,
    outcome: QuizRecordOutcome,
    reviewedItems: List<QuizAnswerReview>,
    adPromptsShownToday: Int,
    lastAdClickTimestampMs: Long,
    onRecordAdPromptShown: () -> Unit,
    onRecordAdClick: () -> Unit,
    onRetry: () -> Unit,
    onNextLesson: (Int) -> Unit,
    onDone: () -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val resultCardLayer = rememberGraphicsLayer()
    var reviewFilter by remember { mutableIntStateOf(0) } // 0 = All, 1 = Wrong only, 2 = Correct only

    val shouldShowAdCard = remember {
        HilltopAdManager.shouldShowResultSupportCard(
            promptsShownToday = adPromptsShownToday,
            lastClickTimestampMs = lastAdClickTimestampMs
        )
    }

    LaunchedEffect(Unit) {
        if (shouldShowAdCard) {
            HilltopAdManager.markPromptDisplayedInSession()
            onRecordAdPromptShown()
        }
    }

    val shareText = remember(studentName, quizTitle, outcome.scorePercent, correctCount, totalQuestions, effectiveTitleAr) {
        AppShareHelper.buildQuizResultShareText(
            studentName = studentName,
            quizTitle = quizTitle,
            scorePercent = outcome.scorePercent,
            correctCount = correctCount,
            totalQuestions = totalQuestions,
            titleAr = effectiveTitleAr
        )
    }

    val displayedReviews = remember(reviewFilter, reviewedItems.size) {
        when (reviewFilter) {
            1 -> reviewedItems.filter { !it.isCorrect }
            2 -> reviewedItems.filter { it.isCorrect }
            else -> reviewedItems
        }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .widthIn(max = 660.dp),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Shareable & Screenshot-Ready Result Card
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .drawWithContent {
                        resultCardLayer.record {
                            this@drawWithContent.drawContent()
                        }
                        drawLayer(resultCardLayer)
                    }
            ) {
                Card(
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(
                        1.5.dp,
                        if (outcome.passed) SuccessGreen.copy(alpha = 0.55f) else GoldAccent.copy(alpha = 0.55f)
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(22.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "أكاديمية أزمنة اللغة الإنجليزية",
                            style = MaterialTheme.typography.labelMedium,
                            color = EmeraldPrimary,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(10.dp))

                        Surface(
                            shape = CircleShape,
                            color = (if (outcome.passed) SuccessGreen else GoldAccent).copy(alpha = 0.14f),
                            modifier = Modifier.size(80.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Rounded.EmojiEvents,
                                    contentDescription = "نتيجة الاختبار",
                                    tint = if (outcome.passed) SuccessGreen else GoldAccent,
                                    modifier = Modifier.size(44.dp)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))
                        Text(
                            text = if (outcome.passed) "ممتاز يا $studentName! نجحت باقتدار" else "حاول مرة أخرى يا $studentName!",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )
                        effectiveTitleAr?.let { title ->
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "اللقب: $title",
                                style = MaterialTheme.typography.labelLarge,
                                color = IndigoAccent,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = quizTitle,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )

                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "${outcome.scorePercent}%",
                            style = MaterialTheme.typography.displaySmall,
                            fontWeight = FontWeight.Bold,
                            color = if (outcome.passed) SuccessGreen else GoldAccent
                        )
                        Text(
                            text = "$correctCount إجابة صحيحة من أصل $totalQuestions • ${totalQuestions - correctCount} خاطئة",
                            style = MaterialTheme.typography.bodyMedium
                        )

                        if (previousBestScore > 0 && outcome.scorePercent > previousBestScore) {
                            Spacer(modifier = Modifier.height(8.dp))
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = SuccessGreen.copy(alpha = 0.14f)
                            ) {
                                Text(
                                    text = "رقم شخصي جديد! تجاوزت نتيجتك السابقة ($previousBestScore%)",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = SuccessGreen,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = GoldAccent.copy(alpha = 0.14f)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Stars,
                                    contentDescription = null,
                                    tint = GoldAccent,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "+${outcome.xpEarned} نقطة خبرة XP",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = GoldAccent,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }

                        if (quizType == "LESSON") {
                            Spacer(modifier = Modifier.height(14.dp))
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = if (outcome.passed) SuccessGreen.copy(alpha = 0.12f)
                                else ErrorRose.copy(alpha = 0.10f)
                            ) {
                                Text(
                                    text = if (outcome.newlyCompletedLesson)
                                        "تهانينا! تم اعتماد إتمام هذا الدرس في سجلك بنجاح."
                                    else if (outcome.passed)
                                        "درسك معتمد ومكتمل بالفعل — استمر في التفوق!"
                                    else
                                        "تحتاج إلى 60% على الأقل لاعتماد إتمام الدرس. راجع الشرح وأعد الاختبار!",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = if (outcome.passed) SuccessGreen else ErrorRose,
                                    textAlign = TextAlign.Center,
                                    modifier = Modifier.padding(12.dp)
                                )
                            }
                        }
                    }
                }
            }
        }

        // Social Share & Copy Formatted Result Buttons (Section 13)
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = {
                        scope.launch {
                            runCatching {
                                resultCardLayer.toImageBitmap().asAndroidBitmap()
                            }.onSuccess { bmp ->
                                AppShareHelper.shareBitmapWithText(
                                    context = context,
                                    bitmap = bmp,
                                    captionText = shareText
                                )
                            }.onFailure {
                                AppShareHelper.shareText(context, shareText)
                            }
                        }
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("share_quiz_result_button"),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = IndigoAccent)
                ) {
                    Icon(Icons.Rounded.Share, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("مشاركة النتيجة", fontWeight = FontWeight.Bold)
                }

                OutlinedButton(
                    onClick = { AppShareHelper.copyTextToClipboard(context, shareText) },
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("copy_quiz_result_button"),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Icon(Icons.Rounded.ContentCopy, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("نسخ النتيجة", fontWeight = FontWeight.Bold)
                }
            }
        }

        if (outcome.newlyUnlockedTitles.isNotEmpty()) {
            item {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = IndigoAccent.copy(alpha = 0.12f)),
                    border = BorderStroke(1.5.dp, IndigoAccent.copy(alpha = 0.5f))
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Rounded.MilitaryTech, contentDescription = null, tint = IndigoAccent)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "لقب أكاديمي جديد!",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = IndigoAccent
                            )
                        }
                        outcome.newlyUnlockedTitles.forEach { title ->
                            Text(
                                text = title.titleAr,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = title.congratsMessageAr,
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                }
            }
        }

        if (outcome.newlyUnlockedBadges.isNotEmpty()) {
            item {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = GoldAccent.copy(alpha = 0.10f)),
                    border = BorderStroke(1.dp, GoldAccent.copy(alpha = 0.4f))
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "أوسمة جديدة مفتوحة!",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = GoldAccent
                        )
                        outcome.newlyUnlockedBadges.forEach { badge ->
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Rounded.EmojiEvents,
                                    contentDescription = null,
                                    tint = GoldAccent,
                                    modifier = Modifier.size(22.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Column {
                                    Text(
                                        text = "${badge.titleAr} (+${badge.xpBonus} XP)",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = badge.descriptionAr,
                                        style = MaterialTheme.typography.bodySmall
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // Action Buttons (Never blocked by ads)
        item {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                if (quizType == "LESSON" && outcome.passed && lessonId != null && lessonId < 12) {
                    Button(
                        onClick = { onNextLesson(lessonId + 1) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .testTag("quiz_next_lesson_button"),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = EmeraldPrimary)
                    ) {
                        Text("الانتقال إلى الدرس ${lessonId + 1}", fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(imageVector = Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null)
                    }
                }

                OutlinedButton(
                    onClick = onRetry,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("quiz_retry_button"),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Icon(imageVector = Icons.Rounded.Refresh, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("إعادة الاختبار")
                }

                Button(
                    onClick = onDone,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("quiz_done_button"),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = IndigoAccent)
                ) {
                    Text("العودة")
                }

                ExtraChallengeButton(
                    testTag = "quiz_result_extra_challenge_button",
                    modifier = Modifier.padding(top = 2.dp)
                )
            }
        }

        // Optional Non-Intrusive Support Card (HilltopAds Direct Link, frequency-capped, zero rewards, user-triggered)
        if (shouldShowAdCard) {
            item {
                OptionalAdSupportCard(
                    lastAdClickTimestampMs = lastAdClickTimestampMs,
                    onRecordAdClick = onRecordAdClick,
                    title = "ادعم مجانية الأكاديمية (إعلان اختياري)",
                    description = "هذا الزر اختياري تماماً ويفتح صفحة إعلانية في المتصفح لدعم استمرار الدروس مجاناً، دون التأثير على درجاتك أو نقاطك.",
                    buttonText = "زيارة صفحة الدعم الإعلاني",
                    testTag = "result_optional_ad_button"
                )
            }
        }

        // Detailed Correct & Wrong Answers Breakdown
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 6.dp),
                horizontalAlignment = Alignment.Start
            ) {
                Text(
                    text = "مراجعة الإجابات الصحيحة والخاطئة",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(6.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(
                        selected = reviewFilter == 0,
                        onClick = { reviewFilter = 0 },
                        label = { Text("الكل (${reviewedItems.size})") }
                    )
                    FilterChip(
                        selected = reviewFilter == 1,
                        onClick = { reviewFilter = 1 },
                        label = { Text("الخاطئة (${reviewedItems.count { !it.isCorrect }})") }
                    )
                    FilterChip(
                        selected = reviewFilter == 2,
                        onClick = { reviewFilter = 2 },
                        label = { Text("الصحيحة (${reviewedItems.count { it.isCorrect }})") }
                    )
                }
            }
        }

        items(displayedReviews) { item ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(
                    1.dp,
                    if (item.isCorrect) SuccessGreen.copy(alpha = 0.45f)
                    else ErrorRose.copy(alpha = 0.45f)
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = if (item.isCorrect) Icons.Rounded.CheckCircle else Icons.Rounded.Cancel,
                            contentDescription = null,
                            tint = if (item.isCorrect) SuccessGreen else ErrorRose,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = item.question.promptAr,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    item.question.sentenceEn?.let {
                        EnglishText(text = it, fontSize = 14.sp)
                    }
                    if (!item.isCorrect) {
                        Text(
                            text = "إجابتك: ${item.userAnswerDisplay}",
                            style = MaterialTheme.typography.bodySmall,
                            color = ErrorRose
                        )
                    }
                    Text(
                        text = "الإجابة الصحيحة: ${item.correctAnswerDisplay}",
                        style = MaterialTheme.typography.bodySmall,
                        color = SuccessGreen,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = item.question.explanationAr,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}
