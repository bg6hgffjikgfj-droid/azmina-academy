package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.CompareArrows
import androidx.compose.material.icons.rounded.ArrowDropDown
import androidx.compose.material.icons.rounded.Cancel
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ads.HilltopAdManager
import com.example.data.curriculum.CuratedComparisonPair
import com.example.data.curriculum.CurriculumRepository
import com.example.data.model.TenseLesson
import com.example.ui.components.AcademyTopBar
import com.example.ui.components.EnglishSpeakableRow
import com.example.ui.components.EnglishText
import com.example.ui.components.OptionalAdSupportCard
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.ErrorRose
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.IndigoAccent
import com.example.ui.theme.SuccessGreen

@Composable
fun CompareTensesScreen(
    onOpenLesson: (Int) -> Unit,
    onSpeak: (String) -> Unit,
    adPromptsShownToday: Int = 0,
    lastAdClickTimestampMs: Long = 0L,
    onRecordAdPromptShown: () -> Unit = {},
    onRecordAdClick: () -> Unit = {},
    onBack: () -> Unit
) {
    val allLessons = CurriculumRepository.allLessons
    var firstLessonId by remember { mutableIntStateOf(1) }
    var secondLessonId by remember { mutableIntStateOf(2) }
    var expandFirstMenu by remember { mutableStateOf(false) }
    var expandSecondMenu by remember { mutableStateOf(false) }
    var expandedMiniQuizTitle by remember { mutableStateOf<String?>(null) }

    val firstLesson = remember(firstLessonId) { CurriculumRepository.getLessonById(firstLessonId) }
    val secondLesson = remember(secondLessonId) { CurriculumRepository.getLessonById(secondLessonId) }

    Scaffold(
        topBar = {
            AcademyTopBar(
                title = "مقارنة الأزمنة",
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
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 700.dp),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                item {
                    Text(
                        text = "قارن بين أي زمنين لاكتشاف الفروق الدقيقة في التكوين والاستخدام والأمثلة:",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                // Interactive Dual Selector
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(modifier = Modifier.weight(1f)) {
                            OutlinedButton(
                                onClick = { expandFirstMenu = true },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(52.dp)
                                    .testTag("compare_first_selector"),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Text(
                                    text = "${firstLesson.id}. ${firstLesson.arabicName}",
                                    maxLines = 1,
                                    modifier = Modifier.weight(1f)
                                )
                                Icon(Icons.Rounded.ArrowDropDown, contentDescription = null)
                            }
                            DropdownMenu(
                                expanded = expandFirstMenu,
                                onDismissRequest = { expandFirstMenu = false }
                            ) {
                                allLessons.forEach { lesson ->
                                    DropdownMenuItem(
                                        text = { Text("${lesson.id}. ${lesson.arabicName} (${lesson.englishName})") },
                                        onClick = {
                                            firstLessonId = lesson.id
                                            expandFirstMenu = false
                                        }
                                    )
                                }
                            }
                        }

                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.CompareArrows,
                            contentDescription = null,
                            tint = GoldAccent
                        )

                        Box(modifier = Modifier.weight(1f)) {
                            OutlinedButton(
                                onClick = { expandSecondMenu = true },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(52.dp)
                                    .testTag("compare_second_selector"),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Text(
                                    text = "${secondLesson.id}. ${secondLesson.arabicName}",
                                    maxLines = 1,
                                    modifier = Modifier.weight(1f)
                                )
                                Icon(Icons.Rounded.ArrowDropDown, contentDescription = null)
                            }
                            DropdownMenu(
                                expanded = expandSecondMenu,
                                onDismissRequest = { expandSecondMenu = false }
                            ) {
                                allLessons.forEach { lesson ->
                                    DropdownMenuItem(
                                        text = { Text("${lesson.id}. ${lesson.arabicName} (${lesson.englishName})") },
                                        onClick = {
                                            secondLessonId = lesson.id
                                            expandSecondMenu = false
                                        }
                                    )
                                }
                            }
                        }
                    }
                }

                // Side-by-Side Comparison Cards
                item {
                    ComparisonDetailCard(
                        lesson = firstLesson,
                        accent = EmeraldPrimary,
                        onOpenLesson = onOpenLesson,
                        onSpeak = onSpeak
                    )
                }

                item {
                    ComparisonDetailCard(
                        lesson = secondLesson,
                        accent = IndigoAccent,
                        onOpenLesson = onOpenLesson,
                        onSpeak = onSpeak
                    )
                }

                // Curated Common Confusing Pairs + Verification Mini-Quizzes
                item {
                    Text(
                        text = "أشهر المقارنات + اختبارات تحقق قصيرة",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(top = 6.dp)
                    )
                }

                items(CurriculumRepository.curatedComparisons, key = { it.titleAr }) { pair ->
                    val quizExpanded = expandedMiniQuizTitle == pair.titleAr
                    CuratedComparisonCard(
                        pair = pair,
                        quizExpanded = quizExpanded,
                        adPromptsShownToday = adPromptsShownToday,
                        lastAdClickTimestampMs = lastAdClickTimestampMs,
                        onRecordAdPromptShown = onRecordAdPromptShown,
                        onRecordAdClick = onRecordAdClick,
                        onSelectPair = {
                            firstLessonId = pair.firstLessonId
                            secondLessonId = pair.secondLessonId
                        },
                        onToggleMiniQuiz = {
                            expandedMiniQuizTitle = if (quizExpanded) null else pair.titleAr
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun CuratedComparisonCard(
    pair: CuratedComparisonPair,
    quizExpanded: Boolean,
    adPromptsShownToday: Int,
    lastAdClickTimestampMs: Long,
    onRecordAdPromptShown: () -> Unit,
    onRecordAdClick: () -> Unit,
    onSelectPair: () -> Unit,
    onToggleMiniQuiz: () -> Unit
) {
    val selectedAnswers = remember(pair.titleAr) { mutableStateMapOf<String, Int>() }
    val allMiniQuizAnswered = pair.miniQuiz.isNotEmpty() && selectedAnswers.size == pair.miniQuiz.size
    val showComparisonAd = remember(pair.titleAr, allMiniQuizAnswered) {
        allMiniQuizAnswered && HilltopAdManager.shouldShowContextualSupportCard(
            promptsShownToday = adPromptsShownToday,
            lastClickTimestampMs = lastAdClickTimestampMs
        )
    }
    androidx.compose.runtime.LaunchedEffect(showComparisonAd) {
        if (showComparisonAd) {
            HilltopAdManager.markPromptDisplayedInSession()
            onRecordAdPromptShown()
        }
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onSelectPair() },
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.45f))
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.CompareArrows,
                    contentDescription = null,
                    tint = GoldAccent
                )
                Spacer(modifier = Modifier.width(8.dp))
                EnglishText(
                    text = pair.titleAr,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontSize = 15.sp,
                    modifier = Modifier.weight(1f)
                )
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = pair.keyRuleAr,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            if (pair.miniQuiz.isNotEmpty()) {
                Spacer(modifier = Modifier.height(6.dp))
                TextButton(
                    onClick = onToggleMiniQuiz,
                    modifier = Modifier.defaultMinSize(minHeight = 48.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Quiz,
                        contentDescription = null,
                        tint = IndigoAccent,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "اختبر فهمك للفرق (${pair.miniQuiz.size} أسئلة)",
                        color = IndigoAccent,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Icon(
                        imageVector = if (quizExpanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                        contentDescription = null,
                        tint = IndigoAccent
                    )
                }

                AnimatedVisibility(visible = quizExpanded) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 6.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        pair.miniQuiz.forEach { q ->
                            val chosen = selectedAnswers[q.id]
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(12.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Text(
                                        text = q.promptAr,
                                        style = MaterialTheme.typography.labelLarge,
                                        fontWeight = FontWeight.Bold
                                    )
                                    q.sentenceEn?.let {
                                        EnglishText(text = it, color = IndigoAccent, fontSize = 14.sp)
                                    }
                                    q.options.forEachIndexed { idx, opt ->
                                        val isPicked = chosen == idx
                                        val isCorrect = idx == q.correctIndex
                                        val answered = chosen != null
                                        val bg = when {
                                            answered && isCorrect -> SuccessGreen.copy(alpha = 0.16f)
                                            answered && isPicked && !isCorrect -> ErrorRose.copy(alpha = 0.16f)
                                            else -> MaterialTheme.colorScheme.surface
                                        }
                                        val border = when {
                                            answered && isCorrect -> SuccessGreen
                                            answered && isPicked && !isCorrect -> ErrorRose
                                            else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)
                                        }
                                        Surface(
                                            shape = RoundedCornerShape(12.dp),
                                            color = bg,
                                            border = BorderStroke(1.dp, border),
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .defaultMinSize(minHeight = 48.dp)
                                                .clickable(enabled = !answered) {
                                                    selectedAnswers[q.id] = idx
                                                }
                                        ) {
                                            Row(
                                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                                verticalAlignment = Alignment.CenterVertically
                                            ) {
                                                EnglishText(
                                                    text = opt,
                                                    fontSize = 14.sp,
                                                    modifier = Modifier.weight(1f)
                                                )
                                                if (answered && isCorrect) {
                                                    Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = SuccessGreen, modifier = Modifier.size(18.dp))
                                                } else if (answered && isPicked) {
                                                    Icon(Icons.Rounded.Cancel, contentDescription = null, tint = ErrorRose, modifier = Modifier.size(18.dp))
                                                }
                                            }
                                        }
                                    }
                                    if (chosen != null) {
                                        Text(
                                            text = q.explanationAr,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = if (chosen == q.correctIndex) SuccessGreen else GoldAccent,
                                            fontWeight = FontWeight.SemiBold
                                        )
                                    }
                                }
                            }
                        }

                        if (showComparisonAd) {
                            OptionalAdSupportCard(
                                lastAdClickTimestampMs = lastAdClickTimestampMs,
                                onRecordAdClick = onRecordAdClick,
                                title = "أحسنت في اختبار المقارنة!",
                                description = "يمكنك اختيارياً دعم استمرار الأكاديمية مجاناً عبر زيارة صفحة الإعلان.",
                                testTag = "compare_optional_ad_button_${pair.firstLessonId}_${pair.secondLessonId}"
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ComparisonDetailCard(
    lesson: TenseLesson,
    accent: androidx.compose.ui.graphics.Color,
    onOpenLesson: (Int) -> Unit,
    onSpeak: (String) -> Unit
) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.5.dp, accent.copy(alpha = 0.45f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "الدرس ${lesson.id}: ${lesson.arabicName}",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = accent
                    )
                    EnglishText(text = lesson.englishName, color = accent)
                }
                Surface(
                    shape = RoundedCornerShape(50),
                    color = accent.copy(alpha = 0.14f),
                    modifier = Modifier
                        .defaultMinSize(minHeight = 48.dp)
                        .clickable { onOpenLesson(lesson.id) }
                ) {
                    Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)) {
                        Text(
                            text = "افتح الدرس",
                            style = MaterialTheme.typography.labelMedium,
                            color = accent,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            Surface(
                shape = RoundedCornerShape(12.dp),
                color = accent.copy(alpha = 0.08f)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(10.dp)
                ) {
                    EnglishText(text = lesson.structure.formula, color = accent, fontSize = 14.sp)
                }
            }

            Text(
                text = "الاستخدام الأساسي: ${lesson.introMeaningAr}",
                style = MaterialTheme.typography.bodyMedium
            )

            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f))

            Text(
                text = "كلمات دالة: ${lesson.signalWords.joinToString(" • ") { it.word }}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            lesson.affirmativeExamples.firstOrNull()?.let { ex ->
                EnglishSpeakableRow(englishText = ex.english, onSpeak = onSpeak, accentColor = accent)
                Text(
                    text = ex.arabic,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
