package com.example.ui.screens

import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Backup
import androidx.compose.material.icons.rounded.DeleteForever
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.PrivacyTip
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.UploadFile
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ads.AdConfig
import com.example.data.local.AppPreferences
import com.example.ui.components.AcademyTopBar
import com.example.ui.components.rememberAdDirectLinkOpener
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.ErrorRose
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.IndigoAccent
import kotlinx.coroutines.launch
import java.util.Locale

@Composable
fun SettingsScreen(
    studentName: String,
    preferences: AppPreferences,
    onUpdateStudentName: (String) -> Unit,
    onSetThemeMode: (followSystem: Boolean, darkMode: Boolean) -> Unit,
    onSetTtsRate: (Float) -> Unit,
    onExportBackupJson: suspend () -> String,
    onImportBackupJson: suspend (String) -> Result<Unit>,
    onResetProgress: () -> Unit,
    onRecordAdClick: () -> Unit,
    onOpenAbout: () -> Unit,
    onOpenPrivacy: () -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var nameInput by remember(studentName) { mutableStateOf(studentName) }
    var showResetDialog by remember { mutableStateOf(false) }
    val openAdLink = rememberAdDirectLinkOpener(
        lastAdClickTimestampMs = preferences.lastAdClickTimestampMs,
        onRecordAdClick = onRecordAdClick
    )

    val exportLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("application/json")
    ) { uri ->
        if (uri != null) {
            scope.launch {
                runCatching {
                    val json = onExportBackupJson()
                    context.contentResolver.openOutputStream(uri)?.use { out ->
                        out.write(json.toByteArray(Charsets.UTF_8))
                    }
                }.onSuccess {
                    Toast.makeText(context, "تم تصدير النسخة الاحتياطية بنجاح!", Toast.LENGTH_LONG).show()
                }.onFailure {
                    Toast.makeText(context, "تعذر تصدير النسخة الاحتياطية.", Toast.LENGTH_LONG).show()
                }
            }
        }
    }

    val importLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) {
            scope.launch {
                runCatching {
                    val content = context.contentResolver.openInputStream(uri)?.use { input ->
                        input.bufferedReader(Charsets.UTF_8).readText()
                    } ?: error("Empty file")
                    onImportBackupJson(content).getOrThrow()
                }.onSuccess {
                    Toast.makeText(context, "تم استيراد بياناتك واستعادتها بنجاح!", Toast.LENGTH_LONG).show()
                }.onFailure {
                    Toast.makeText(context, "ملف النسخة الاحتياطية غير صالح أو تالف.", Toast.LENGTH_LONG).show()
                }
            }
        }
    }

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            title = { Text("تأكيد حذف جميع البيانات") },
            text = { Text("هل أنت متأكد من إعادة تعيين التقدم الدراسي بالكامل؟ سيتم حذف الدرجات والنقاط والأوسمة من هذا الجهاز.") },
            confirmButton = {
                TextButton(
                    onClick = {
                        onResetProgress()
                        showResetDialog = false
                        Toast.makeText(context, "تمت إعادة تعيين التقدم بنجاح.", Toast.LENGTH_SHORT).show()
                    }
                ) {
                    Text("نعم، احذف وابدأ من جديد", color = ErrorRose, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetDialog = false }) {
                    Text("إلغاء")
                }
            }
        )
    }

    Scaffold(
        topBar = {
            AcademyTopBar(
                title = "الإعدادات والنسخ الاحتياطي",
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
                    .widthIn(max = 680.dp),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Student Name
                item {
                    Card(
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.5f))
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Rounded.Person, contentDescription = null, tint = EmeraldPrimary)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "اسم الطالب في الشهادة",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            OutlinedTextField(
                                value = nameInput,
                                onValueChange = { nameInput = it },
                                modifier = Modifier.fillMaxWidth(),
                                singleLine = true,
                                label = { Text("الاسم الكامل") },
                                shape = RoundedCornerShape(14.dp)
                            )
                            Button(
                                onClick = {
                                    onUpdateStudentName(nameInput)
                                    Toast.makeText(context, "تم حفظ الاسم!", Toast.LENGTH_SHORT).show()
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp)
                                    .testTag("settings_save_name_button"),
                                shape = RoundedCornerShape(14.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = EmeraldPrimary)
                            ) {
                                Icon(Icons.Rounded.Edit, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("حفظ الاسم", fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }

                // Theme & TTS Settings
                item {
                    Card(
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.5f))
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Rounded.Settings, contentDescription = null, tint = EmeraldPrimary)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "المظهر والنطق الصوتي",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                FilterChip(
                                    selected = preferences.followSystemTheme,
                                    onClick = { onSetThemeMode(true, false) },
                                    label = { Text("تلقائي") }
                                )
                                FilterChip(
                                    selected = !preferences.followSystemTheme && !preferences.darkModeEnabled,
                                    onClick = { onSetThemeMode(false, false) },
                                    label = { Text("فاتح") }
                                )
                                FilterChip(
                                    selected = !preferences.followSystemTheme && preferences.darkModeEnabled,
                                    onClick = { onSetThemeMode(false, true) },
                                    label = { Text("داكن") }
                                )
                            }
                            Text(
                                text = "سرعة النطق الإنجليزي: ${String.format(Locale.US, "%.1fx", preferences.ttsSpeechRate)}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Slider(
                                value = preferences.ttsSpeechRate,
                                onValueChange = { onSetTtsRate(it) },
                                valueRange = 0.6f..1.2f
                            )
                        }
                    }
                }

                // Backup Export & Import (Section 14)
                item {
                    Card(
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, IndigoAccent.copy(alpha = 0.45f))
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Rounded.Backup, contentDescription = null, tint = IndigoAccent)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "النسخ الاحتياطي المحلي (دون حساب)",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Text(
                                text = "احفظ نسخة احتياطية من نقاطك ودروسك وأوسمتك في ملف JSON على جهازك، أو استعدها في أي وقت.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Button(
                                onClick = { exportLauncher.launch("english_tenses_academy_backup.json") },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp)
                                    .testTag("export_backup_button"),
                                shape = RoundedCornerShape(14.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = IndigoAccent)
                            ) {
                                Icon(Icons.Rounded.Download, contentDescription = null)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("تصدير نسخة احتياطية", fontWeight = FontWeight.Bold)
                            }
                            OutlinedButton(
                                onClick = { importLauncher.launch(arrayOf("application/json", "*/*")) },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp)
                                    .testTag("import_backup_button"),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Icon(Icons.Rounded.UploadFile, contentDescription = null)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("استيراد نسخة احتياطية", fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }

                // Optional Support Academy (HilltopAds Direct Link)
                if (AdConfig.isAdConfigured()) {
                    item {
                        Card(
                            shape = RoundedCornerShape(20.dp),
                            colors = CardDefaults.cardColors(containerColor = GoldAccent.copy(alpha = 0.08f)),
                            border = BorderStroke(1.dp, GoldAccent.copy(alpha = 0.4f))
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Rounded.FavoriteBorder, contentDescription = null, tint = GoldAccent)
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = "دعم استمرار الأكاديمية (اختياري)",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                Text(
                                    text = "الأكاديمية مجانية بالكامل. يمكنك اختيارياً زيارة رابط الدعم الإعلاني في المتصفح الخارجي دون أي تأثير على دروسك أو نقاطك.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                OutlinedButton(
                                    onClick = openAdLink,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(48.dp)
                                        .testTag("settings_optional_ad_support_button"),
                                    shape = RoundedCornerShape(14.dp),
                                    border = BorderStroke(1.dp, GoldAccent)
                                ) {
                                    Text("زيارة صفحة الدعم الإعلاني (اختياري)", color = GoldAccent, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }
                }

                // About & Privacy Links
                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(onClick = onOpenAbout)
                            .testTag("settings_about_link"),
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
                            Icon(Icons.Rounded.Info, contentDescription = null, tint = EmeraldPrimary)
                            Spacer(modifier = Modifier.width(12.dp))
                            Text("عن الأكاديمية والمنهج", modifier = Modifier.weight(1f), fontWeight = FontWeight.Bold)
                            Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null)
                        }
                    }
                }

                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(onClick = onOpenPrivacy)
                            .testTag("settings_privacy_link"),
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
                            Icon(Icons.Rounded.PrivacyTip, contentDescription = null, tint = IndigoAccent)
                            Spacer(modifier = Modifier.width(12.dp))
                            Text("سياسة الخصوصية وحفظ البيانات", modifier = Modifier.weight(1f), fontWeight = FontWeight.Bold)
                            Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null)
                        }
                    }
                }

                // Reset Progress
                item {
                    OutlinedButton(
                        onClick = { showResetDialog = true },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("settings_reset_progress_button"),
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.dp, ErrorRose.copy(alpha = 0.6f))
                    ) {
                        Icon(Icons.Rounded.DeleteForever, contentDescription = null, tint = ErrorRose)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("إعادة تعيين التقدم بالكامل", color = ErrorRose, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}
