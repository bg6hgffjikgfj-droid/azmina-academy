package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.AutoFixHigh
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.curriculum.CurriculumRepository
import com.example.data.model.TenseGroup
import com.example.data.repository.StudentDashboardState
import com.example.ui.components.AcademyTopBar
import com.example.ui.components.EnglishText
import com.example.ui.components.LessonStarsRow
import com.example.ui.components.lessonDistinctIcon
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.ErrorRose
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.IndigoAccent
import com.example.ui.theme.InfoCyan
import com.example.ui.theme.SuccessGreen

@Composable
fun QuizzesHubScreen(
    dashboard: StudentDashboardState,
    onStartQuiz: (quizType: String, param: String, speedMode: Boolean) -> Unit,
    onOpenQuickRevision: () -> Unit,
    onBack: (() -> Unit)? = null,
    bottomPadding: PaddingValues = PaddingValues(0.dp)
) {
    var speedMode by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            AcademyTopBar(
                title = "مركز الاختبارات والتدريبات",
                onBack = onBack
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.TopCenter
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 680.dp),
                contentPadding = PaddingValues(
                    start = 16.dp,
                    end = 16.dp,
                    top = innerPadding.calculateTopPadding() + 8.dp,
                    bottom = maxOf(innerPadding.calculateBottomPadding(), bottomPadding.calculateBottomPadding()) + 24.dp
                ),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Speed Mode Switch & Quick Revision
                item {
                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, (if (speedMode) GoldAccent else MaterialTheme.colorScheme.outline).copy(alpha = 0.5f))
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = GoldAccent.copy(alpha = 0.14f)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Timer,
                                    contentDescription = "وضع السرعة",
                                    tint = GoldAccent,
                                    modifier = Modifier
                                        .padding(8.dp)
                                        .size(22.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "وضع اختبار السرعة ⚡",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "مؤقت اختياري 15 ثانية لكل سؤال لزيادة التركيز",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Switch(
                                checked = speedMode,
                                onCheckedChange = { speedMode = it },
                                modifier = Modifier.testTag("speed_mode_switch")
                            )
                        }
                    }
                }

                // Quick Revision Before Exams (#15)
                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(onClick = onOpenQuickRevision)
                            .testTag("open_quick_revision_button"),
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = InfoCyan.copy(alpha = 0.10f)),
                        border = BorderStroke(1.dp, InfoCyan.copy(alpha = 0.4f))
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(shape = CircleShape, color = InfoCyan.copy(alpha = 0.18f)) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.MenuBook,
                                    contentDescription = null,
                                    tint = InfoCyan,
                                    modifier = Modifier
                                        .padding(10.dp)
                                        .size(22.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "وضع المراجعة السريعة قبل الاختبار",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "ملخص القاعدة والصيغة والكلمات الدالة لجميع الأزمنة الـ12",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = null,
                                tint = InfoCyan
                            )
                        }
                    }
                }

                // Auto Review of Wrong Questions (#10)
                item {
                    val wrongCount = dashboard.wrongQuestions.size
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onStartQuiz("WRONG_REVIEW", "wrong", speedMode) }
                            .testTag("wrong_questions_review_card"),
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (wrongCount > 0) ErrorRose.copy(alpha = 0.08f)
                            else MaterialTheme.colorScheme.surface
                        ),
                        border = BorderStroke(
                            1.dp,
                            if (wrongCount > 0) ErrorRose.copy(alpha = 0.45f)
                            else MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)
                        )
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = (if (wrongCount > 0) ErrorRose else SuccessGreen).copy(alpha = 0.14f)
                            ) {
                                Icon(
                                    imageVector = if (wrongCount > 0) Icons.Rounded.AutoFixHigh else Icons.Rounded.CheckCircle,
                                    contentDescription = null,
                                    tint = if (wrongCount > 0) ErrorRose else SuccessGreen,
                                    modifier = Modifier
                                        .padding(10.dp)
                                        .size(22.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "مراجعة أخطائي تلقائياً",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = if (wrongCount > 0)
                                        "لديك $wrongCount أسئلة أخطأت فيها سابقاً — أجب عنها لتصحيحها!"
                                    else
                                        "ممتاز! لا توجد أسئلة خاطئة مسجلة حالياً",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = null,
                                tint = if (wrongCount > 0) ErrorRose else SuccessGreen
                            )
                        }
                    }
                }

                // Weakest Tenses (#11)
                if (dashboard.weakestTenses.isNotEmpty()) {
                    item {
                        Card(
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(containerColor = GoldAccent.copy(alpha = 0.08f)),
                            border = BorderStroke(1.dp, GoldAccent.copy(alpha = 0.4f))
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Rounded.WarningAmber, contentDescription = null, tint = GoldAccent)
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = "أزمنة تحتاج إلى تدريب إضافي",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = GoldAccent
                                    )
                                }
                                dashboard.weakestTenses.forEach { weak ->
                                    val lesson = CurriculumRepository.getLessonById(weak.lessonId)
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clickable { onStartQuiz("LESSON", lesson.id.toString(), speedMode) }
                                            .padding(vertical = 4.dp),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = "${lesson.id}. ${lesson.arabicName} (${weak.wrongCount} أخطاء • أفضل: ${weak.bestScore}%)",
                                            style = MaterialTheme.typography.bodySmall,
                                            fontWeight = FontWeight.SemiBold,
                                            modifier = Modifier.weight(1f)
                                        )
                                        Text(
                                            text = "تدرّب الآن",
                                            style = MaterialTheme.typography.labelMedium,
                                            color = EmeraldPrimary,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // Grand Comprehensive Exam Card
                item {
                    Card(
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(containerColor = IndigoAccent),
                        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                    ) {
                        Column(modifier = Modifier.padding(18.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Surface(
                                    shape = CircleShape,
                                    color = Color.White.copy(alpha = 0.2f)
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.School,
                                        contentDescription = null,
                                        tint = Color.White,
                                        modifier = Modifier
                                            .padding(10.dp)
                                            .size(24.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.width(12.dp))
                                Column {
                                    Text(
                                        text = "الاختبار النهائي الشامل للأزمنة الـ12",
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.White
                                    )
                                    Text(
                                        text = "24 سؤالاً تغطي جميع الأزمنة • مكافأة إتمام +50 XP",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = Color.White.copy(alpha = 0.85f)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(14.dp))
                            Button(
                                onClick = { onStartQuiz("COMPREHENSIVE", "all", speedMode) },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp)
                                    .testTag("start_comprehensive_quiz"),
                                shape = RoundedCornerShape(14.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color(0xFFF59E0B),
                                    contentColor = Color(0xFF1F1600)
                                )
                            ) {
                                Icon(imageVector = Icons.Rounded.EmojiEvents, contentDescription = null)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("ابدأ الاختبار الشامل", fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }

                // Quick Interactive Practice
                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onStartQuiz("PRACTICE", "quick", speedMode) }
                            .testTag("start_quick_practice"),
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, GoldAccent.copy(alpha = 0.45f))
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = GoldAccent.copy(alpha = 0.14f)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Bolt,
                                    contentDescription = null,
                                    tint = GoldAccent,
                                    modifier = Modifier
                                        .padding(10.dp)
                                        .size(22.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "تدريب تفاعلي عشوائي (12 سؤالاً)",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "أسئلة متجددة وسريعة لقياس مستواك في أي وقت",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = null,
                                tint = GoldAccent
                            )
                        }
                    }
                }

                // Group Quizzes
                item {
                    Text(
                        text = "اختبارات المجموعات الزمنية",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }

                items(TenseGroup.entries, key = { it.name }) { group ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onStartQuiz("GROUP", group.name, speedMode) }
                            .testTag("group_quiz_${group.name}"),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, group.accentColor.copy(alpha = 0.4f))
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = group.accentColor.copy(alpha = 0.14f)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Quiz,
                                    contentDescription = null,
                                    tint = group.accentColor,
                                    modifier = Modifier
                                        .padding(10.dp)
                                        .size(22.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "اختبار ${group.arabicTitle}",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold
                                )
                                EnglishText(
                                    text = "${group.englishTitle} (16 Questions)",
                                    color = group.accentColor
                                )
                            }
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = null,
                                tint = group.accentColor
                            )
                        }
                    }
                }

                // Individual Lesson Quizzes
                item {
                    Text(
                        text = "اختبارات نهاية الدروس الـ12",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }

                items(CurriculumRepository.allLessons, key = { it.id }) { lesson ->
                    val progress = dashboard.lessonProgressMap[lesson.id]
                    val completed = progress?.isCompleted == true
                    val best = progress?.bestQuizScore ?: 0
                    val stars = progress?.starsEarned ?: 0

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onStartQuiz("LESSON", lesson.id.toString(), speedMode) }
                            .testTag("lesson_quiz_item_${lesson.id}"),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.45f))
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = if (completed) SuccessGreen.copy(alpha = 0.14f)
                                else lesson.group.accentColor.copy(alpha = 0.12f),
                                modifier = Modifier.size(42.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = if (completed) Icons.Rounded.CheckCircle else lessonDistinctIcon(lesson.id),
                                        contentDescription = lesson.arabicName,
                                        tint = if (completed) SuccessGreen else lesson.group.accentColor,
                                        modifier = Modifier.size(22.dp)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "اختبار الدرس ${lesson.id}: ${lesson.arabicName}",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.weight(1f)
                                    )
                                    if (stars > 0) {
                                        LessonStarsRow(starsEarned = stars)
                                    }
                                }
                                Text(
                                    text = when {
                                        best in 1..99 -> "أفضل درجة: $best% • تحدّ نفسك لكسرها! (${lesson.quizQuestions.size} سؤالاً)"
                                        best == 100 -> "متقن 100% ★ (${lesson.quizQuestions.size} سؤالاً)"
                                        else -> "${lesson.quizQuestions.size} سؤالاً متنوعاً • درجة النجاح 60%"
                                    },
                                    style = MaterialTheme.typography.bodySmall,
                                    color = if (completed) SuccessGreen else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Spacer(modifier = Modifier.width(6.dp))
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = "ابدأ الاختبار",
                                tint = lesson.group.accentColor
                            )
                        }
                    }
                }
            }
        }
    }
}
