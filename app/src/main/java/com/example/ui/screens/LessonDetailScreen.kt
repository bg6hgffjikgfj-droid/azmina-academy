package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.CompareArrows
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Cancel
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Rule
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ads.HilltopAdManager
import com.example.data.curriculum.CurriculumRepository
import com.example.data.local.LessonProgressEntity
import com.example.data.model.ExampleItem
import com.example.data.model.TenseLesson
import com.example.ui.components.AcademyTopBar
import com.example.ui.components.EnglishSpeakableRow
import com.example.ui.components.EnglishText
import com.example.ui.components.ExtraChallengeButton
import com.example.ui.components.GroupBadgePill
import com.example.ui.components.OptionalAdSupportCard
import com.example.ui.theme.ErrorRose
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.IndigoAccent
import com.example.ui.theme.SuccessGreen
import kotlinx.coroutines.launch

private val lessonSectionTitles = listOf(
    "1. المقدمة",
    "2. التكوين",
    "3. الإثبات (10)",
    "4. النفي (10)",
    "5. السؤال (10)",
    "6. الكلمات الدالة",
    "7. أخطاء شائعة",
    "8. مقارنة الزمن",
    "9. اختبار الدرس"
)

@Composable
fun LessonDetailScreen(
    lessonId: Int,
    progress: LessonProgressEntity?,
    onMarkSectionVisited: (Int, Int) -> Unit,
    onStartLessonQuiz: (Int) -> Unit,
    onOpenComparison: () -> Unit,
    onSpeak: (String) -> Unit,
    adPromptsShownToday: Int = 0,
    lastAdClickTimestampMs: Long = 0L,
    onRecordAdPromptShown: () -> Unit = {},
    onRecordAdClick: () -> Unit = {},
    onBack: () -> Unit
) {
    val lesson = remember(lessonId) { CurriculumRepository.getLessonById(lessonId) }
    var currentSection by rememberSaveable(lessonId) { mutableIntStateOf(0) }
    val listState = rememberLazyListState()
    val tabsState = rememberLazyListState()
    val scope = rememberCoroutineScope()

    val showLessonEndAd = remember(lessonId, currentSection == 8) {
        currentSection == 8 && HilltopAdManager.shouldShowContextualSupportCard(
            promptsShownToday = adPromptsShownToday,
            lastClickTimestampMs = lastAdClickTimestampMs
        )
    }

    LaunchedEffect(lessonId, currentSection) {
        if (currentSection in 0..7) {
            onMarkSectionVisited(lessonId, currentSection)
        }
        if (showLessonEndAd) {
            HilltopAdManager.markPromptDisplayedInSession()
            onRecordAdPromptShown()
        }
        tabsState.animateScrollToItem(currentSection)
        listState.scrollToItem(0)
    }

    val isCompleted = progress?.isCompleted == true
    val accent = lesson.group.accentColor

    Scaffold(
        topBar = {
            AcademyTopBar(
                title = "الدرس ${lesson.id}: ${lesson.arabicName}",
                onBack = onBack
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 700.dp)
                    .padding(innerPadding)
            ) {
                // Header strip + Section Tabs
                Surface(
                    color = MaterialTheme.colorScheme.surface,
                    tonalElevation = 2.dp
                ) {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 10.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                EnglishText(
                                    text = lesson.englishName,
                                    color = accent,
                                    fontSize = 18.sp
                                )
                                Text(
                                    text = lesson.taglineAr,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            if (isCompleted) {
                                Surface(
                                    shape = RoundedCornerShape(50),
                                    color = SuccessGreen.copy(alpha = 0.14f)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.CheckCircle,
                                            contentDescription = "مكتمل",
                                            tint = SuccessGreen,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text(
                                            text = "مكتمل",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = SuccessGreen,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            } else {
                                GroupBadgePill(group = lesson.group)
                            }
                        }

                        LazyRow(
                            state = tabsState,
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            itemsIndexed(lessonSectionTitles) { index, title ->
                                val visited = index <= 7 && ((progress?.sectionsReadMask ?: 0) and (1 shl index)) != 0
                                FilterChip(
                                    selected = currentSection == index,
                                    onClick = { currentSection = index },
                                    label = {
                                        Text(
                                            text = title,
                                            fontWeight = if (currentSection == index) FontWeight.Bold else FontWeight.Medium
                                        )
                                    },
                                    leadingIcon = if (visited) {
                                        {
                                            Icon(
                                                imageVector = Icons.Rounded.CheckCircle,
                                                contentDescription = null,
                                                modifier = Modifier.size(16.dp),
                                                tint = SuccessGreen
                                            )
                                        }
                                    } else null,
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = accent.copy(alpha = 0.16f),
                                        selectedLabelColor = accent
                                    ),
                                    modifier = Modifier.testTag("lesson_tab_$index")
                                )
                            }
                        }
                    }
                }

                // Section Body
                LazyColumn(
                    state = listState,
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    when (currentSection) {
                        0 -> introSection(lesson, accent, onSpeak)
                        1 -> structureSection(lesson, accent, onSpeak)
                        2 -> examplesSection(
                            title = "ثالثاً: الإثبات (Affirmative)",
                            subtitle = "10 أمثلة متنوعة توضح الجملة المثبتة وسبب استخدام الزمن:",
                            ruleNote = null,
                            examples = lesson.affirmativeExamples,
                            explanationLabel = "لماذا استخدمنا هذا الزمن؟",
                            accent = accent,
                            onSpeak = onSpeak
                        )
                        3 -> examplesSection(
                            title = "رابعاً: النفي (Negative)",
                            subtitle = "10 أمثلة منفية مع الترجمة والشرح:",
                            ruleNote = lesson.negativeRuleAr,
                            examples = lesson.negativeExamples,
                            explanationLabel = "شرح النفي:",
                            accent = ErrorRose,
                            onSpeak = onSpeak
                        )
                        4 -> examplesSection(
                            title = "خامساً: السؤال (Question)",
                            subtitle = "10 أسئلة كاملة مع الترجمة والإجابة المناسبة:",
                            ruleNote = lesson.questionRuleAr,
                            examples = lesson.questionExamples,
                            explanationLabel = "الإجابة المناسبة:",
                            accent = IndigoAccent,
                            onSpeak = onSpeak
                        )
                        5 -> signalWordsSection(lesson, accent, onSpeak)
                        6 -> commonMistakesSection(lesson, onSpeak)
                        7 -> comparisonSection(lesson, accent, onSpeak, onOpenComparison)
                        8 -> {
                            quizLaunchSection(lesson, progress, accent, onStartLessonQuiz)
                            item {
                                ExtraChallengeButton(
                                    testTag = "lesson_extra_challenge_button",
                                    modifier = Modifier.padding(top = 4.dp)
                                )
                            }
                            if (showLessonEndAd) {
                                item {
                                    OptionalAdSupportCard(
                                        lastAdClickTimestampMs = lastAdClickTimestampMs,
                                        onRecordAdClick = onRecordAdClick,
                                        title = "استراحة قصيرة: ادعم الأكاديمية مجاناً",
                                        description = "أنهيت قراءة درس ${lesson.arabicName}! يمكنك اختيارياً دعمنا بزيارة صفحة الإعلان أو البدء مباشرة في اختبار الدرس.",
                                        testTag = "lesson_end_optional_ad_button"
                                    )
                                }
                            }
                        }
                    }

                    // Bottom Section Stepper
                    item {
                        Spacer(modifier = Modifier.height(6.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            if (currentSection > 0) {
                                OutlinedButton(
                                    onClick = {
                                        scope.launch { currentSection -= 1 }
                                    },
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(48.dp)
                                        .testTag("prev_section_button"),
                                    shape = RoundedCornerShape(14.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("القسم السابق")
                                }
                            }
                            if (currentSection < 8) {
                                Button(
                                    onClick = {
                                        scope.launch { currentSection += 1 }
                                    },
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(48.dp)
                                        .testTag("next_section_button"),
                                    shape = RoundedCornerShape(14.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = accent)
                                ) {
                                    Text(
                                        text = if (currentSection == 7) "إلى اختبار الدرس" else "القسم التالي",
                                        fontWeight = FontWeight.Bold
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp)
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

private fun androidx.compose.foundation.lazy.LazyListScope.introSection(
    lesson: TenseLesson,
    accent: Color,
    onSpeak: (String) -> Unit
) {
    item {
        SectionInfoCard(
            title = "أولاً: ما معنى هذا الزمن؟",
            icon = Icons.Rounded.Info,
            accent = accent
        ) {
            Text(
                text = lesson.introMeaningAr,
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
    item {
        SectionInfoCard(
            title = "متى نستخدمه؟",
            icon = Icons.Rounded.AutoAwesome,
            accent = accent
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                lesson.introWhenToUseAr.forEachIndexed { idx, point ->
                    Row(verticalAlignment = Alignment.Top) {
                        Surface(
                            shape = CircleShape,
                            color = accent.copy(alpha = 0.14f),
                            modifier = Modifier.size(24.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = "${idx + 1}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = accent,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = point,
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }
    }
    item {
        SectionInfoCard(
            title = "لماذا نستخدمه؟",
            icon = Icons.Rounded.Lightbulb,
            accent = GoldAccent
        ) {
            Text(
                text = lesson.introWhyUseAr,
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
    item {
        SectionInfoCard(
            title = "أمثلة سريعة من الحياة اليومية",
            icon = Icons.Rounded.CheckCircle,
            accent = accent
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                lesson.dailyLifeExamples.forEach { (en, ar) ->
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            EnglishSpeakableRow(
                                englishText = en,
                                onSpeak = onSpeak,
                                accentColor = accent
                            )
                            Text(
                                text = ar,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }
    }
}

private fun androidx.compose.foundation.lazy.LazyListScope.structureSection(
    lesson: TenseLesson,
    accent: Color,
    onSpeak: (String) -> Unit
) {
    item {
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = accent.copy(alpha = 0.10f)),
            border = BorderStroke(1.5.dp, accent.copy(alpha = 0.45f))
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "ثانياً: معادلة تكوين الزمن",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = accent
                )
                Spacer(modifier = Modifier.height(10.dp))
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surface
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        EnglishText(
                            text = lesson.structure.formula,
                            color = accent,
                            fontSize = 17.sp,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        }
    }

    val parts = listOf(
        "الفاعل (Subject)" to lesson.structure.subjectNote,
        "الفعل المساعد (Auxiliary Verb)" to lesson.structure.auxiliaryNote,
        "شكل الفعل (Verb Form)" to lesson.structure.verbFormNote,
        "المفعول به والتكملة (Object)" to lesson.structure.objectNote
    )

    itemsIndexed(parts) { index, (label, detail) ->
        SectionInfoCard(
            title = "${index + 1}. $label",
            icon = Icons.Rounded.Rule,
            accent = accent
        ) {
            Text(text = detail, style = MaterialTheme.typography.bodyMedium)
        }
    }

    item {
        SectionInfoCard(
            title = "القاعدة الذهبية للتكوين",
            icon = Icons.Rounded.Lightbulb,
            accent = GoldAccent
        ) {
            Text(
                text = lesson.structure.detailedRuleAr,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Medium
            )
            Spacer(modifier = Modifier.height(8.dp))
            lesson.affirmativeExamples.firstOrNull()?.let { sample ->
                EnglishSpeakableRow(
                    englishText = sample.english,
                    onSpeak = onSpeak,
                    accentColor = GoldAccent
                )
            }
        }
    }
}

private fun androidx.compose.foundation.lazy.LazyListScope.examplesSection(
    title: String,
    subtitle: String,
    ruleNote: String?,
    examples: List<ExampleItem>,
    explanationLabel: String,
    accent: Color,
    onSpeak: (String) -> Unit
) {
    item {
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = accent
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = subtitle,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }

    if (ruleNote != null) {
        item {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = accent.copy(alpha = 0.09f),
                border = BorderStroke(1.dp, accent.copy(alpha = 0.35f))
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Rule,
                        contentDescription = null,
                        tint = accent,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = ruleNote,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }

    itemsIndexed(examples) { idx, item ->
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.45f))
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Surface(
                        shape = CircleShape,
                        color = accent.copy(alpha = 0.14f),
                        modifier = Modifier.size(26.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = "${idx + 1}",
                                style = MaterialTheme.typography.labelMedium,
                                color = accent,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "مثال رقم ${idx + 1}",
                        style = MaterialTheme.typography.labelMedium,
                        color = accent,
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))
                EnglishSpeakableRow(
                    englishText = item.english,
                    onSpeak = onSpeak,
                    accentColor = accent,
                    fontSize = 16.sp
                )
                Text(
                    text = item.arabic,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.height(6.dp))
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f)
                ) {
                    Text(
                        text = "$explanationLabel ${item.explanation}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 10.dp, vertical = 7.dp)
                    )
                }
            }
        }
    }
}

private fun androidx.compose.foundation.lazy.LazyListScope.signalWordsSection(
    lesson: TenseLesson,
    accent: Color,
    onSpeak: (String) -> Unit
) {
    item {
        Text(
            text = "سادساً: الكلمات الدالة (Signal Words)",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = accent
        )
        Text(
            text = "كلمات تساعدك على تمييز هذا الزمن فوراً في الجمل والاختبارات:",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }

    itemsIndexed(lesson.signalWords) { _, signal ->
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.45f))
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = accent.copy(alpha = 0.14f)
                    ) {
                        EnglishText(
                            text = signal.word,
                            color = accent,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                        )
                    }
                    Text(
                        text = signal.arabicMeaning,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                EnglishSpeakableRow(
                    englishText = signal.exampleEn,
                    onSpeak = onSpeak,
                    accentColor = accent,
                    fontSize = 15.sp
                )
                Text(
                    text = signal.exampleAr,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

private fun androidx.compose.foundation.lazy.LazyListScope.commonMistakesSection(
    lesson: TenseLesson,
    onSpeak: (String) -> Unit
) {
    item {
        Text(
            text = "سابعاً: الأخطاء الشائعة وتصحيحها",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = ErrorRose
        )
        Text(
            text = "تجنب هذه الأخطاء التي يقع فيها المبتدئون كثيراً:",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }

    itemsIndexed(lesson.commonMistakes) { _, mistake ->
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.45f))
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = ErrorRose.copy(alpha = 0.10f)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Cancel,
                            contentDescription = "خطأ",
                            tint = ErrorRose,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        EnglishText(
                            text = mistake.wrongSentence,
                            color = ErrorRose,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }

                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = SuccessGreen.copy(alpha = 0.10f)
                ) {
                    Column(modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Rounded.CheckCircle,
                                contentDescription = "التصحيح",
                                tint = SuccessGreen,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Box(modifier = Modifier.weight(1f)) {
                                EnglishSpeakableRow(
                                    englishText = mistake.correctSentence,
                                    onSpeak = onSpeak,
                                    accentColor = SuccessGreen,
                                    fontSize = 15.sp
                                )
                            }
                        }
                    }
                }

                Row(verticalAlignment = Alignment.Top) {
                    Icon(
                        imageVector = Icons.Rounded.WarningAmber,
                        contentDescription = null,
                        tint = GoldAccent,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "السبب: ${mistake.reasonAr}",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }
    }
}

private fun androidx.compose.foundation.lazy.LazyListScope.comparisonSection(
    lesson: TenseLesson,
    accent: Color,
    onSpeak: (String) -> Unit,
    onOpenComparison: () -> Unit
) {
    val comp = lesson.comparison
    item {
        Text(
            text = "ثامناً: مقارنة الزمن مع الزمن الأقرب إليه",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = accent
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "${lesson.arabicName} مقابل ${comp.comparedTenseTitle}",
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }

    item {
        SectionInfoCard(
            title = "الخلاصة السريعة للفرق",
            icon = Icons.AutoMirrored.Rounded.CompareArrows,
            accent = GoldAccent
        ) {
            Text(text = comp.summaryDifferenceAr, style = MaterialTheme.typography.bodyLarge)
        }
    }

    item {
        Card(
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, accent.copy(alpha = 0.45f))
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Text(
                    text = "متى نستخدم ${lesson.arabicName}؟",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = accent
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(text = comp.whenToUseThisAr, style = MaterialTheme.typography.bodyMedium)
                Spacer(modifier = Modifier.height(8.dp))
                EnglishSpeakableRow(englishText = comp.thisExampleEn, onSpeak = onSpeak, accentColor = accent)
                Text(
                    text = comp.thisExampleAr,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }

    item {
        Card(
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, IndigoAccent.copy(alpha = 0.45f))
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Text(
                    text = "متى نستخدم ${comp.comparedTenseTitle}؟",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = IndigoAccent
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(text = comp.whenToUseOtherAr, style = MaterialTheme.typography.bodyMedium)
                Spacer(modifier = Modifier.height(8.dp))
                EnglishSpeakableRow(englishText = comp.otherExampleEn, onSpeak = onSpeak, accentColor = IndigoAccent)
                Text(
                    text = comp.otherExampleAr,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }

    item {
        OutlinedButton(
            onClick = onOpenComparison,
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .testTag("lesson_open_full_compare"),
            shape = RoundedCornerShape(14.dp)
        ) {
            Icon(imageVector = Icons.AutoMirrored.Rounded.CompareArrows, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text("افتح أداة مقارنة أي زمنين")
        }
    }
}

private fun androidx.compose.foundation.lazy.LazyListScope.quizLaunchSection(
    lesson: TenseLesson,
    progress: LessonProgressEntity?,
    accent: Color,
    onStartLessonQuiz: (Int) -> Unit
) {
    val isCompleted = progress?.isCompleted == true
    val bestScore = progress?.bestQuizScore ?: 0

    item {
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.5.dp, accent.copy(alpha = 0.5f))
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Surface(
                    shape = CircleShape,
                    color = accent.copy(alpha = 0.14f),
                    modifier = Modifier.size(68.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Rounded.Quiz,
                            contentDescription = "اختبار نهاية الدرس",
                            tint = accent,
                            modifier = Modifier.size(34.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(14.dp))
                Text(
                    text = "تاسعاً: اختبار نهاية الدرس",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "يتكون الاختبار من ${lesson.quizQuestions.size} أسئلة شاملة للتكوين والإثبات والنفي والسؤال والأخطاء الشائعة.\nلا يُحتسب الدرس مكتملاً إلا بعد النجاح في هذا الاختبار بنسبة 60% فأكثر.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(14.dp))

                if (bestScore > 0) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = if (isCompleted) SuccessGreen.copy(alpha = 0.12f)
                        else GoldAccent.copy(alpha = 0.12f)
                    ) {
                        Text(
                            text = if (isCompleted)
                                "تم إتمام الدرس! أفضل درجة لك: $bestScore%"
                            else
                                "أفضل نتيجة سابقة: $bestScore% — أعد المحاولة للوصول إلى 60%",
                            style = MaterialTheme.typography.labelLarge,
                            color = if (isCompleted) SuccessGreen else GoldAccent,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                }

                Button(
                    onClick = { onStartLessonQuiz(lesson.id) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("start_lesson_quiz_button"),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = accent)
                ) {
                    Icon(imageVector = Icons.Rounded.Quiz, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (isCompleted) "إعادة اختبار الدرس لتحسين الدرجة" else "ابدأ اختبار نهاية الدرس الآن",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
private fun SectionInfoCard(
    title: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    accent: Color,
    content: @Composable () -> Unit
) {
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.45f))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = accent,
                    modifier = Modifier.size(22.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = accent
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            content()
        }
    }
}
