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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Clear
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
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
import com.example.data.curriculum.CurriculumRepository
import com.example.data.model.TenseGroup
import com.example.ui.components.AcademyTopBar
import com.example.ui.components.EnglishSpeakableRow
import com.example.ui.components.EnglishText

@Composable
fun DictionaryScreen(
    onOpenLesson: (Int) -> Unit,
    onSpeak: (String) -> Unit,
    onBack: () -> Unit
) {
    var query by remember { mutableStateOf("") }
    var selectedGroup by remember { mutableStateOf<TenseGroup?>(null) }
    var selectedLessonId by remember { mutableStateOf<Int?>(null) }

    val availableLessons = remember(selectedGroup) {
        if (selectedGroup == null) CurriculumRepository.allLessons
        else CurriculumRepository.getLessonsByGroup(selectedGroup!!)
    }

    val filteredEntries = remember(query, selectedGroup, selectedLessonId) {
        CurriculumRepository.signalWordsDictionary.filter { entry ->
            val matchesGroup = selectedGroup == null || entry.group == selectedGroup
            val matchesLesson = selectedLessonId == null || entry.lessonId == selectedLessonId
            val q = query.trim().lowercase()
            val matchesQuery = q.isEmpty() ||
                entry.item.word.lowercase().contains(q) ||
                entry.item.arabicMeaning.contains(q) ||
                entry.tenseArabic.contains(q) ||
                entry.tenseEnglish.lowercase().contains(q)
            matchesGroup && matchesLesson && matchesQuery
        }
    }

    Scaffold(
        topBar = {
            AcademyTopBar(
                title = "قاموس الكلمات الدالة",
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
                    .widthIn(max = 680.dp)
            ) {
                OutlinedTextField(
                    value = query,
                    onValueChange = { query = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                        .testTag("dictionary_search_input"),
                    placeholder = { Text("ابحث بالإنجليزية أو العربية (مثل: yesterday, منذ، غداً)") },
                    leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                    trailingIcon = {
                        if (query.isNotEmpty()) {
                            IconButton(onClick = { query = "" }) {
                                Icon(Icons.Rounded.Clear, contentDescription = "مسح البحث")
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp)
                )

                // Filter by TenseGroup
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 2.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    item {
                        FilterChip(
                            selected = selectedGroup == null,
                            onClick = {
                                selectedGroup = null
                                selectedLessonId = null
                            },
                            label = { Text("الكل (${CurriculumRepository.signalWordsDictionary.size})") }
                        )
                    }
                    items(TenseGroup.entries) { group ->
                        FilterChip(
                            selected = selectedGroup == group,
                            onClick = {
                                selectedGroup = group
                                selectedLessonId = null
                            },
                            label = {
                                Text(
                                    when (group) {
                                        TenseGroup.PRESENT -> "المضارع"
                                        TenseGroup.PAST -> "الماضي"
                                        TenseGroup.FUTURE -> "المستقبل"
                                    }
                                )
                            }
                        )
                    }
                }

                // Filter by exact Tense (1..12)
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 2.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    item {
                        FilterChip(
                            selected = selectedLessonId == null,
                            onClick = { selectedLessonId = null },
                            label = { Text("كل الأزمنة") }
                        )
                    }
                    items(availableLessons, key = { it.id }) { lesson ->
                        FilterChip(
                            selected = selectedLessonId == lesson.id,
                            onClick = {
                                selectedLessonId = if (selectedLessonId == lesson.id) null else lesson.id
                            },
                            label = { Text("${lesson.id}. ${lesson.arabicName}") }
                        )
                    }
                }

                LazyColumn(
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    if (filteredEntries.isEmpty()) {
                        item {
                            Surface(
                                shape = RoundedCornerShape(18.dp),
                                color = MaterialTheme.colorScheme.surface,
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.45f))
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(24.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text(
                                        text = "لا توجد كلمات مطابقة لبحثك",
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = "جرّب كلمة أخرى مثل: always, since, ago, tomorrow, by",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    } else {
                        items(filteredEntries) { entry ->
                            val accent = entry.group.accentColor
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { onOpenLesson(entry.lessonId) },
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
                                                text = entry.item.word,
                                                color = accent,
                                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                                            )
                                        }
                                        Surface(
                                            shape = RoundedCornerShape(50),
                                            color = MaterialTheme.colorScheme.surfaceVariant
                                        ) {
                                            Text(
                                                text = "الدرس ${entry.lessonId}: ${entry.tenseArabic}",
                                                style = MaterialTheme.typography.labelSmall,
                                                fontWeight = FontWeight.Bold,
                                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                            )
                                        }
                                    }
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(
                                        text = "المعنى: ${entry.item.arabicMeaning}",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    EnglishSpeakableRow(
                                        englishText = entry.item.exampleEn,
                                        onSpeak = onSpeak,
                                        accentColor = accent
                                    )
                                    Text(
                                        text = entry.item.exampleAr,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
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
