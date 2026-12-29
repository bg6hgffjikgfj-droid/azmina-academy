package com.example.ui.screens

import android.content.Intent
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.CardGiftcard
import androidx.compose.material.icons.rounded.Casino
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.HelpOutline
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.MilitaryTech
import androidx.compose.material.icons.rounded.RocketLaunch
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material.icons.rounded.WorkspacePremium
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ads.HilltopAdManager
import com.example.data.repository.AcademyRepository
import com.example.data.repository.StudentDashboardState
import com.example.ui.components.AcademyTopBar
import com.example.ui.components.ConfettiCelebrationOverlay
import com.example.ui.components.DailyAchievementWheelDialog
import com.example.ui.components.EnglishText
import com.example.ui.components.ExtraChallengeButton
import com.example.ui.components.OptionalAdSupportCard
import com.example.ui.components.RewardChestDialog
import com.example.ui.theme.EmeraldDark
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.IndigoAccent
import com.example.ui.theme.SuccessGreen

@Composable
fun AchievementsScreen(
    dashboard: StudentDashboardState,
    onSpinWheel: suspend (xp: Int, label: String) -> Boolean,
    onOpenChest: suspend (milestone: Int) -> Int,
    adPromptsShownToday: Int = 0,
    lastAdClickTimestampMs: Long = 0L,
    onRecordAdPromptShown: () -> Unit = {},
    onRecordAdClick: () -> Unit = {},
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val unlocked = dashboard.unlockedBadges
    val badges = AcademyRepository.allBadges
    val titles = AcademyRepository.studentTitles

    val showAchievementsAd = remember(unlocked.isNotEmpty()) {
        unlocked.isNotEmpty() && HilltopAdManager.shouldShowContextualSupportCard(
            promptsShownToday = adPromptsShownToday,
            lastClickTimestampMs = lastAdClickTimestampMs
        )
    }
    androidx.compose.runtime.LaunchedEffect(showAchievementsAd) {
        if (showAchievementsAd) {
            HilltopAdManager.markPromptDisplayedInSession()
            onRecordAdPromptShown()
        }
    }

    var showWheelDialog by remember { mutableStateOf(false) }
    var activeChestMilestone by remember { mutableStateOf<Int?>(null) }
    var showConfetti by remember { mutableStateOf(false) }

    val animatedCompletion by animateFloatAsState(
        targetValue = dashboard.completedLessonsCount / 12f,
        animationSpec = tween(durationMillis = 600),
        label = "achievements_completion"
    )

    if (showWheelDialog) {
        DailyAchievementWheelDialog(
            canSpin = dashboard.canSpinWheelToday,
            hasSpunToday = dashboard.hasSpunWheelToday,
            lastRewardLabel = dashboard.stats.lastWheelRewardLabel,
            onSpinComplete = { xp, label ->
                if (onSpinWheel(xp, label)) showConfetti = true
            },
            onDismiss = { showWheelDialog = false }
        )
    }

    activeChestMilestone?.let { milestone ->
        RewardChestDialog(
            milestone = milestone,
            onOpenChest = { m ->
                val xp = onOpenChest(m)
                if (xp > 0) showConfetti = true
                xp
            },
            onDismiss = { activeChestMilestone = null }
        )
    }

    Scaffold(
        topBar = {
            AcademyTopBar(
                title = "إنجازاتي وجوائزي",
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
                // Graduation Certificate Card
                item {
                    Card(
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (dashboard.isGraduated) EmeraldDark else MaterialTheme.colorScheme.surface
                        ),
                        border = BorderStroke(
                            2.dp,
                            if (dashboard.isGraduated) Color(0xFFF59E0B)
                            else MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
                        )
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.img_certificate_seal_1797446535769),
                                contentDescription = "شهادة التخرج",
                                modifier = Modifier
                                    .size(96.dp)
                                    .clip(CircleShape),
                                contentScale = ContentScale.Crop
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = if (dashboard.isGraduated) "شهادة إتقان الأزمنة الـ12" else "شهادة التخرج من الأكاديمية",
                                style = MaterialTheme.typography.headlineSmall,
                                fontWeight = FontWeight.Bold,
                                color = if (dashboard.isGraduated) Color.White else MaterialTheme.colorScheme.onSurface,
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(6.dp))

                            if (dashboard.isGraduated) {
                                Text(
                                    text = "تشهد أكاديمية أزمنة اللغة الإنجليزية بأن الطالب:",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = Color(0xFFD1FAE5),
                                    textAlign = TextAlign.Center
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = dashboard.stats.studentName,
                                    style = MaterialTheme.typography.headlineMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFFFDE68A),
                                    textAlign = TextAlign.Center
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = "قد أتم بنجاح جميع دروس واختبارات الأزمنة الاثني عشر بمجموع ${dashboard.stats.totalXp} نقطة XP.",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = Color.White,
                                    textAlign = TextAlign.Center
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                EnglishText(
                                    text = "Certified Master of 12 English Tenses",
                                    color = Color(0xFFF59E0B)
                                )
                                Spacer(modifier = Modifier.height(14.dp))
                                Button(
                                    onClick = {
                                        val shareText = "حصلتُ على شهادة إتقان الأزمنة الـ12 في اللغة الإنجليزية باسم (${dashboard.stats.studentName}) من أكاديمية أزمنة اللغة الإنجليزية بمجموع ${dashboard.stats.totalXp} نقطة!"
                                        val intent = Intent(Intent.ACTION_SEND).apply {
                                            type = "text/plain"
                                            putExtra(Intent.EXTRA_TEXT, shareText)
                                        }
                                        context.startActivity(Intent.createChooser(intent, "مشاركة الشهادة"))
                                    },
                                    modifier = Modifier.testTag("share_certificate_button"),
                                    shape = RoundedCornerShape(14.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = Color(0xFFF59E0B),
                                        contentColor = Color(0xFF1F1600)
                                    )
                                ) {
                                    Icon(imageVector = Icons.Rounded.Share, contentDescription = null)
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text("مشاركة إنجاز الشهادة", fontWeight = FontWeight.Bold)
                                }
                            } else {
                                Text(
                                    text = "أكمل جميع الدروس الـ12 واجتز اختبارات نهاية الدرس لفتح شهادتك الرسمية باسمك (${dashboard.stats.studentName}).",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    textAlign = TextAlign.Center
                                )
                                Spacer(modifier = Modifier.height(12.dp))
                                LinearProgressIndicator(
                                    progress = { animatedCompletion },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(8.dp)
                                        .clip(RoundedCornerShape(50)),
                                    color = EmeraldPrimary,
                                    trackColor = MaterialTheme.colorScheme.surfaceVariant,
                                    strokeCap = StrokeCap.Round
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = "المتبقي: ${12 - dashboard.completedLessonsCount} دروس من أصل 12",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = EmeraldPrimary,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }

                // Personal Achievements Table (#14)
                item {
                    Card(
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.45f))
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = "جدول الإنجازات الشخصية",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            AchievementTableRow("المستوى الأكاديمي", "${dashboard.level.levelNumber}. ${dashboard.level.titleAr}")
                            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.25f))
                            AchievementTableRow("مجموع النقاط XP", "${dashboard.stats.totalXp} نقطة")
                            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.25f))
                            AchievementTableRow("نجوم الدروس", "${dashboard.totalStars} / 36 نجمة")
                            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.25f))
                            AchievementTableRow("متوسط درجات الدروس", "${dashboard.averageQuizScore}%")
                            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.25f))
                            AchievementTableRow("أطول سلسلة أيام", "${dashboard.stats.bestStreak} يوم")
                            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.25f))
                            AchievementTableRow("ترتيب الكلمات الصحيح", "${dashboard.stats.orderWordsSolved} جملة")
                        }
                    }
                }

                // 4 Core Student Titles
                item {
                    Text(
                        text = "ألقاب الطالب (${dashboard.unlockedTitles.size} / ${titles.size})",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }

                items(titles, key = { it.id }) { title ->
                    val isUnlocked = dashboard.unlockedTitles.contains(title.id)
                    val titleColor = Color(title.badgeColorHex)
                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (isUnlocked) titleColor.copy(alpha = 0.08f)
                            else MaterialTheme.colorScheme.surface
                        ),
                        border = BorderStroke(
                            1.2.dp,
                            if (isUnlocked) titleColor.copy(alpha = 0.6f)
                            else MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)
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
                                color = if (isUnlocked) titleColor.copy(alpha = 0.18f)
                                else MaterialTheme.colorScheme.surfaceVariant,
                                modifier = Modifier.size(48.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = if (isUnlocked) Icons.Rounded.MilitaryTech else Icons.Rounded.Lock,
                                        contentDescription = title.titleAr,
                                        tint = if (isUnlocked) titleColor else MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.size(26.dp)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = title.titleAr,
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isUnlocked) titleColor else MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = if (isUnlocked) title.congratsMessageAr else "المتطلب: ${title.requirementAr}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = if (isUnlocked) titleColor else MaterialTheme.colorScheme.surfaceVariant
                            ) {
                                Text(
                                    text = if (isUnlocked) "مُستحق ✓" else "مقفل",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (isUnlocked) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                                )
                            }
                        }
                    }
                }

                // Reward Chests & Daily Wheel (#3, #4)
                item {
                    Text(
                        text = "صناديق المكافآت وعجلة الإنجازات",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }

                item {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { showWheelDialog = true }
                                .testTag("achievements_wheel_card"),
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
                                Icon(Icons.Rounded.Casino, contentDescription = null, tint = GoldAccent, modifier = Modifier.size(28.dp))
                                Spacer(modifier = Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text("عجلة الإنجازات اليومية", fontWeight = FontWeight.Bold)
                                    Text(
                                        text = when {
                                            dashboard.canSpinWheelToday -> "متاحة للدوران الآن!"
                                            dashboard.hasSpunWheelToday -> "تم استخدامها اليوم: ${dashboard.stats.lastWheelRewardLabel}"
                                            else -> "تُفتح يومياً بعد أي نشاط تعلم"
                                        },
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            listOf(3, 6, 9, 12).forEach { milestone ->
                                val isOpened = dashboard.openedChests.contains(milestone)
                                val isReady = dashboard.availableChests.contains(milestone)
                                Surface(
                                    shape = RoundedCornerShape(16.dp),
                                    color = when {
                                        isReady -> GoldAccent.copy(alpha = 0.18f)
                                        isOpened -> SuccessGreen.copy(alpha = 0.12f)
                                        else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                                    },
                                    border = BorderStroke(
                                        1.dp,
                                        when {
                                            isReady -> GoldAccent
                                            isOpened -> SuccessGreen.copy(alpha = 0.5f)
                                            else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)
                                        }
                                    ),
                                    modifier = Modifier
                                        .weight(1f)
                                        .clickable(enabled = isReady) { activeChestMilestone = milestone }
                                        .testTag("chest_milestone_$milestone")
                                ) {
                                    Column(
                                        modifier = Modifier.padding(10.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally
                                    ) {
                                        Icon(
                                            imageVector = if (isOpened) Icons.Rounded.CheckCircle else Icons.Rounded.CardGiftcard,
                                            contentDescription = "صندوق $milestone دروس",
                                            tint = when {
                                                isReady -> GoldAccent
                                                isOpened -> SuccessGreen
                                                else -> MaterialTheme.colorScheme.onSurfaceVariant
                                            },
                                            modifier = Modifier.size(24.dp)
                                        )
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(
                                            text = "$milestone دروس",
                                            style = MaterialTheme.typography.labelMedium,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            text = when {
                                                isReady -> "افتح!"
                                                isOpened -> "مفتوح"
                                                else -> "مقفل"
                                            },
                                            style = MaterialTheme.typography.labelSmall,
                                            color = if (isReady) GoldAccent else MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }
                        }

                        ExtraChallengeButton(
                            testTag = "achievements_extra_challenge_button",
                            modifier = Modifier.padding(top = 2.dp)
                        )
                    }
                }

                // Badges (Regular + Secret)
                item {
                    Text(
                        text = "الأوسمة والشارات السرية (${unlocked.size} / ${badges.size})",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }

                items(badges, key = { it.id }) { badge ->
                    val isUnlocked = unlocked.contains(badge.id)
                    val isHiddenSecret = badge.isSecret && !isUnlocked
                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (isUnlocked) MaterialTheme.colorScheme.surface
                            else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
                        ),
                        border = BorderStroke(
                            1.dp,
                            when {
                                isUnlocked && badge.isSecret -> IndigoAccent.copy(alpha = 0.6f)
                                isUnlocked -> GoldAccent.copy(alpha = 0.55f)
                                else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)
                            }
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
                                color = when {
                                    isUnlocked && badge.isSecret -> IndigoAccent.copy(alpha = 0.16f)
                                    isUnlocked -> GoldAccent.copy(alpha = 0.16f)
                                    else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.2f)
                                },
                                modifier = Modifier.size(50.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = when {
                                            isHiddenSecret -> Icons.Rounded.HelpOutline
                                            isUnlocked -> badgeIcon(badge.iconName)
                                            else -> Icons.Rounded.Lock
                                        },
                                        contentDescription = if (isHiddenSecret) "شارة سرية" else badge.titleAr,
                                        tint = when {
                                            isUnlocked && badge.isSecret -> IndigoAccent
                                            isUnlocked -> GoldAccent
                                            else -> MaterialTheme.colorScheme.onSurfaceVariant
                                        },
                                        modifier = Modifier.size(24.dp)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = if (isHiddenSecret) "شارة سرية ؟؟؟" else badge.titleAr,
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = if (isHiddenSecret) "أكمل تحديات خاصة ومفاجئة لاكتشاف هذه الشارة السرية!"
                                    else badge.descriptionAr,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = if (isUnlocked) SuccessGreen.copy(alpha = 0.14f)
                                else MaterialTheme.colorScheme.surface
                            ) {
                                Text(
                                    text = if (isUnlocked) "مفتوح ✓" else "+${badge.xpBonus} XP",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (isUnlocked) SuccessGreen else GoldAccent,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                                )
                            }
                        }
                    }
                }

                if (showAchievementsAd) {
                    item {
                        OptionalAdSupportCard(
                            lastAdClickTimestampMs = lastAdClickTimestampMs,
                            onRecordAdClick = onRecordAdClick,
                            title = "مبارك إنجازاتك! ادعم الأكاديمية مجاناً",
                            description = "يمكنك اختيارياً دعم استمرار الأكاديمية وشهاداتها المجانية عبر زيارة صفحة الإعلان.",
                            testTag = "achievements_optional_ad_button"
                        )
                    }
                }
            }

            ConfettiCelebrationOverlay(visible = showConfetti)
        }
    }
}

@Composable
private fun AchievementTableRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

private fun badgeIcon(name: String): ImageVector = when (name) {
    "star" -> Icons.Rounded.Star
    "rocket" -> Icons.Rounded.RocketLaunch
    "emerald" -> Icons.Rounded.CheckCircle
    "history" -> Icons.Rounded.History
    "future" -> Icons.Rounded.AutoAwesome
    "crown" -> Icons.Rounded.WorkspacePremium
    "bolt" -> Icons.Rounded.Bolt
    "fire" -> Icons.Rounded.LocalFireDepartment
    "diamond" -> Icons.Rounded.Verified
    "medal" -> Icons.Rounded.MilitaryTech
    "shield" -> Icons.Rounded.Shield
    else -> Icons.Rounded.EmojiEvents
}
