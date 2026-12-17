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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.curriculum.CurriculumRepository
import com.example.data.model.TenseGroup
import com.example.ui.components.AcademyTopBar
import com.example.ui.components.EnglishSpeakableRow
import com.example.ui.components.EnglishText
import com.example.ui.components.lessonDistinctIcon
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.ErrorRose
import com.example.ui.theme.IndigoAccent
import com.example.ui.theme.SuccessGreen

@Composable
fun QuickRevisionScreen(
    onOpenLesson: (Int) -> Unit,
    onStartLessonQuiz: (Int) -> Unit,
    onSpeak: (String) -> Unit,
    onBack: () -> Unit
) {
    var selectedGroup by remember { mutableStateOf<TenseGroup?>(null) }

    val lessons = remember(selectedGroup) {
        if (selectedGroup == null) CurriculumRepository.allLessons
        else CurriculumRepository.getLessonsByGroup(selectedGroup!!)
    }

    Scaffold(
        topBar = {
            AcademyTopBar(
                title = "المراجعة السريعة قبل الاختبار",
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
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 700.dp)
            ) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 6.dp),
                    shape = RoundedCornerShape(16.dp),
                    color = IndigoAccent.copy(alpha = 0.10f),
                    border = BorderStroke(1.dp, IndigoAccent.copy(alpha = 0.3f))
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Bolt,
                            contentDescription = null,
                            tint = IndigoAccent,
                            modifier = Modifier.size(22.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "ملخص مكثف لكل زمن: الصيغة + متى يُستخدم + الكلمات الدالة + مثال إثبات ونفي وسؤال.",
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }

                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    item {
                        FilterChip(
                            selected = selectedGroup == null,
                            onClick = { selectedGroup = null },
                            label = { Text("جميع الأزمنة (12)") }
                        )
                    }
                    items(TenseGroup.entries) { group ->
                        FilterChip(
                            selected = selectedGroup == group,
                            onClick = { selectedGroup = group },
                            label = {
                                Text(
                                    when (group) {
                                        TenseGroup.PRESENT -> "المضارع (4)"
                                        TenseGroup.PAST -> "الماضي (4)"
                                        TenseGroup.FUTURE -> "المستقبل (4)"
                                    }
                                )
                            }
                        )
                    }
                }

                LazyColumn(
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(lessons, key = { it.id }) { lesson ->
                        val accent = lesson.group.accentColor
                        Card(
                            shape = RoundedCornerShape(20.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(1.2.dp, accent.copy(alpha = 0.45f)),
                            modifier = Modifier.testTag("quick_revision_card_${lesson.id}")
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Surface(
                                        shape = CircleShape,
                                        color = accent.copy(alpha = 0.14f),
                                        modifier = Modifier.size(42.dp)
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Icon(
                                                imageVector = lessonDistinctIcon(lesson.id),
                                                contentDescription = lesson.arabicName,
                                                tint = accent,
                                                modifier = Modifier.size(22.dp)
                                            )
                                        }
                                    }
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = "${lesson.id}. ${lesson.arabicName}",
                                            style = MaterialTheme.typography.titleMedium,
                                            fontWeight = FontWeight.Bold,
                                            color = accent
                                        )
                                        EnglishText(text = lesson.englishName, color = accent, fontSize = 13.sp)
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
                                    text = "الاستخدام: ${lesson.introMeaningAr}",
                                    style = MaterialTheme.typography.bodySmall
                                )

                                Text(
                                    text = "الكلمات الدالة: ${lesson.signalWords.joinToString(" • ") { it.word }}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )

                                HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f))

                                lesson.affirmativeExamples.firstOrNull()?.let { ex ->
                                    Text("إثبات:", style = MaterialTheme.typography.labelSmall, color = SuccessGreen, fontWeight = FontWeight.Bold)
                                    EnglishSpeakableRow(englishText = ex.english, onSpeak = onSpeak, accentColor = SuccessGreen, fontSize = 14.sp)
                                }
                                lesson.negativeExamples.firstOrNull()?.let { ex ->
                                    Text("نفي:", style = MaterialTheme.typography.labelSmall, color = ErrorRose, fontWeight = FontWeight.Bold)
                                    EnglishSpeakableRow(englishText = ex.english, onSpeak = onSpeak, accentColor = ErrorRose, fontSize = 14.sp)
                                }
                                lesson.questionExamples.firstOrNull()?.let { ex ->
                                    Text("سؤال:", style = MaterialTheme.typography.labelSmall, color = IndigoAccent, fontWeight = FontWeight.Bold)
                                    EnglishSpeakableRow(englishText = ex.english, onSpeak = onSpeak, accentColor = IndigoAccent, fontSize = 14.sp)
                                }

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    OutlinedButton(
                                        onClick = { onOpenLesson(lesson.id) },
                                        modifier = Modifier
                                            .weight(1f)
                                            .height(48.dp),
                                        shape = RoundedCornerShape(12.dp)
                                    ) {
                                        Icon(Icons.AutoMirrored.Rounded.MenuBook, contentDescription = null, modifier = Modifier.size(18.dp))
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text("الدرس الكامل")
                                    }
                                    Button(
                                        onClick = { onStartLessonQuiz(lesson.id) },
                                        modifier = Modifier
                                            .weight(1f)
                                            .height(48.dp),
                                        shape = RoundedCornerShape(12.dp),
                                        colors = ButtonDefaults.buttonColors(containerColor = EmeraldPrimary)
                                    ) {
                                        Icon(Icons.Rounded.Quiz, contentDescription = null, modifier = Modifier.size(18.dp))
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text("اختبر الزمن", fontWeight = FontWeight.Bold)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
