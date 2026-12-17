package com.example.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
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
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.PlayCircle
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.curriculum.CurriculumRepository
import com.example.data.local.LessonProgressEntity
import com.example.data.model.TenseGroup
import com.example.data.model.TenseLesson
import com.example.ui.components.AcademyTopBar
import com.example.ui.components.EnglishText
import com.example.ui.components.LessonStarsRow
import com.example.ui.components.lessonDistinctIcon
import com.example.ui.theme.SuccessGreen

@Composable
fun TensesPathScreen(
    lessonProgressMap: Map<Int, LessonProgressEntity>,
    onSelectLesson: (Int) -> Unit,
    onBack: (() -> Unit)? = null,
    bottomPadding: PaddingValues = PaddingValues(0.dp)
) {
    var selectedGroup by remember { mutableStateOf<TenseGroup?>(null) }

    val displayedGroups = if (selectedGroup == null) {
        TenseGroup.entries
    } else {
        listOf(selectedGroup!!)
    }

    Scaffold(
        topBar = {
            AcademyTopBar(
                title = "منهج الأزمنة الـ12",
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
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        FilterChip(
                            selected = selectedGroup == null,
                            onClick = { selectedGroup = null },
                            label = { Text("الكل (12)") },
                            modifier = Modifier.testTag("filter_all_tenses")
                        )
                        FilterChip(
                            selected = selectedGroup == TenseGroup.PRESENT,
                            onClick = { selectedGroup = TenseGroup.PRESENT },
                            label = { Text("المضارع") },
                            modifier = Modifier.testTag("filter_present_tenses")
                        )
                        FilterChip(
                            selected = selectedGroup == TenseGroup.PAST,
                            onClick = { selectedGroup = TenseGroup.PAST },
                            label = { Text("الماضي") },
                            modifier = Modifier.testTag("filter_past_tenses")
                        )
                        FilterChip(
                            selected = selectedGroup == TenseGroup.FUTURE,
                            onClick = { selectedGroup = TenseGroup.FUTURE },
                            label = { Text("المستقبل") },
                            modifier = Modifier.testTag("filter_future_tenses")
                        )
                    }
                }

                displayedGroups.forEach { group ->
                    val groupLessons = CurriculumRepository.getLessonsByGroup(group)
                    val groupDone = groupLessons.count { lessonProgressMap[it.id]?.isCompleted == true }

                    item(key = "header_${group.name}") {
                        val animatedGroupProgress by animateFloatAsState(
                            targetValue = groupDone.toFloat() / groupLessons.size.toFloat(),
                            animationSpec = tween(durationMillis = 500),
                            label = "group_progress_${group.name}"
                        )
                        Surface(
                            shape = RoundedCornerShape(18.dp),
                            color = group.accentColor.copy(alpha = 0.10f),
                            border = BorderStroke(1.dp, group.accentColor.copy(alpha = 0.30f))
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
                                        text = group.arabicTitle,
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = group.accentColor
                                    )
                                    Text(
                                        text = "$groupDone / ${groupLessons.size}",
                                        style = MaterialTheme.typography.labelLarge,
                                        fontWeight = FontWeight.Bold,
                                        color = group.accentColor
                                    )
                                }
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = group.subtitleAr,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                LinearProgressIndicator(
                                    progress = { animatedGroupProgress },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(6.dp)
                                        .clip(RoundedCornerShape(50)),
                                    color = group.accentColor,
                                    trackColor = group.accentColor.copy(alpha = 0.2f),
                                    strokeCap = StrokeCap.Round
                                )
                            }
                        }
                    }

                    items(groupLessons, key = { it.id }) { lesson ->
                        LessonPathCard(
                            lesson = lesson,
                            progress = lessonProgressMap[lesson.id],
                            onClick = { onSelectLesson(lesson.id) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun LessonPathCard(
    lesson: TenseLesson,
    progress: LessonProgressEntity?,
    onClick: () -> Unit
) {
    val isCompleted = progress?.isCompleted == true
    val bestScore = progress?.bestQuizScore ?: 0
    val stars = progress?.starsEarned ?: 0
    val accent = lesson.group.accentColor

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .testTag("lesson_card_${lesson.id}"),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(
            width = if (isCompleted) 1.5.dp else 1.dp,
            color = if (isCompleted) SuccessGreen.copy(alpha = 0.55f)
            else MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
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
                color = if (isCompleted) SuccessGreen else accent.copy(alpha = 0.14f),
                modifier = Modifier.size(48.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = if (isCompleted) Icons.Rounded.CheckCircle else lessonDistinctIcon(lesson.id),
                        contentDescription = lesson.arabicName,
                        tint = if (isCompleted) Color.White else accent,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "الدرس ${lesson.id}: ${lesson.arabicName}",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.weight(1f)
                    )
                    if (stars > 0) {
                        LessonStarsRow(starsEarned = stars)
                    }
                }
                EnglishText(
                    text = lesson.englishName,
                    color = accent
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = lesson.taglineAr,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                if (bestScore > 0) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = if (isCompleted) "مكتمل • أفضل نتيجة في الاختبار: $bestScore%"
                        else "أفضل محاولة: $bestScore% (يلزم 60% للإتمام)",
                        style = MaterialTheme.typography.labelSmall,
                        color = if (isCompleted) SuccessGreen else MaterialTheme.colorScheme.secondary,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }

            Spacer(modifier = Modifier.width(6.dp))

            Icon(
                imageVector = if (isCompleted) Icons.AutoMirrored.Rounded.ArrowForward else Icons.Rounded.PlayCircle,
                contentDescription = "افتح الدرس",
                tint = if (isCompleted) SuccessGreen else accent,
                modifier = Modifier.size(26.dp)
            )
        }
    }
}
