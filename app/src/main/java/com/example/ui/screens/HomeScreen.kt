package com.example.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.CompareArrows
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.AutoGraph
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.CardGiftcard
import androidx.compose.material.icons.rounded.Casino
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.MilitaryTech
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Stars
import androidx.compose.material.icons.rounded.TrendingUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.PrivacyTip
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material3.OutlinedButton
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ads.HilltopAdManager
import com.example.data.curriculum.CurriculumRepository
import com.example.data.repository.AcademyRepository
import com.example.data.repository.StudentDashboardState
import com.example.ui.components.ConfettiCelebrationOverlay
import com.example.ui.components.DailyAchievementWheelDialog
import com.example.ui.components.EnglishText
import com.example.ui.components.OptionalAdSupportCard
import com.example.ui.components.RewardChestDialog
import com.example.ui.components.StatMetricTile
import com.example.ui.theme.EmeraldDark
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.IndigoAccent
import com.example.ui.theme.InfoCyan
import com.example.util.AppShareHelper

private fun encouragingMessage(dashboard: StudentDashboardState): String = when {
    dashboard.completedLessonsCount >= 12 -> "أسطوري! أتممت جميع الأزمنة الـ12 بنجاح — حافظ على قمتك!"
    dashboard.completedLessonsCount >= 9 -> "أوشكت على التخرج! لم يتبقَّ سوى القليل لإتقان جميع الأزمنة."
    dashboard.completedLessonsCount >= 6 -> "تجاوزت نصف الطريق! استمرارك الرائع يصنع الفارق."
    dashboard.stats.currentStreak >= 3 -> "سلسلة تعلم مذهلة (${dashboard.stats.currentStreak} أيام)! المداومة سر التفوق."
    dashboard.completedLessonsCount >= 1 -> "بداية موفقة جداً! كل درس تتقنه يقربك من طلاقة الإنجليزية."
    else -> "رحلة الألف ميل تبدأ بخطوة — ابدأ بالدرس الأول الآن!"
}

@Composable
fun HomeScreen(
    dashboard: StudentDashboardState,
    nextRecommendedLessonId: Int,
    onStartLearning: (Int) -> Unit,
    onOpenTenses: () -> Unit,
    onOpenQuizzes: () -> Unit,
    onOpenDailyChallenge: () -> Unit,
    onOpenDictionary: () -> Unit,
    onOpenCompare: () -> Unit,
    onOpenAchievements: () -> Unit,
    onOpenProgress: () -> Unit,
    onOpenSettings: () -> Unit,
    onOpenAbout: () -> Unit,
    onOpenPrivacy: () -> Unit,
    onSpinWheel: suspend (xp: Int, label: String) -> Boolean,
    onOpenChest: suspend (milestone: Int) -> Int,
    adPromptsShownToday: Int = 0,
    lastAdClickTimestampMs: Long = 0L,
    onRecordAdPromptShown: () -> Unit = {},
    onRecordAdClick: () -> Unit = {},
    contentPadding: PaddingValues
) {
    val context = LocalContext.current
    val nextLesson = CurriculumRepository.getLessonById(nextRecommendedLessonId)
    val hasStartedLearning = dashboard.completedLessonsCount >= 1 || dashboard.passedQuizzesCount >= 1
    val showHomeAdCard = remember(hasStartedLearning) {
        hasStartedLearning && HilltopAdManager.shouldShowContextualSupportCard(
            promptsShownToday = adPromptsShownToday,
            lastClickTimestampMs = lastAdClickTimestampMs
        )
    }
    androidx.compose.runtime.LaunchedEffect(showHomeAdCard) {
        if (showHomeAdCard) {
            HilltopAdManager.markPromptDisplayedInSession()
            onRecordAdPromptShown()
        }
    }
    val level = dashboard.level
    val xpRange = (level.nextLevelXp - level.minXp).coerceAtLeast(1)
    val targetLevelProgress = ((dashboard.stats.totalXp - level.minXp).toFloat() / xpRange.toFloat())
        .coerceIn(0f, 1f)

    val animatedOverallProgress by animateFloatAsState(
        targetValue = dashboard.progressPercent / 100f,
        animationSpec = tween(durationMillis = 650),
        label = "home_overall_progress"
    )
    val animatedLevelProgress by animateFloatAsState(
        targetValue = targetLevelProgress,
        animationSpec = tween(durationMillis = 650),
        label = "home_level_progress"
    )

    var showWheelDialog by remember { mutableStateOf(false) }
    var activeChestMilestone by remember { mutableStateOf<Int?>(null) }
    var showCelebration by remember { mutableStateOf(false) }

    if (showWheelDialog) {
        DailyAchievementWheelDialog(
            canSpin = dashboard.canSpinWheelToday,
            hasSpunToday = dashboard.hasSpunWheelToday,
            lastRewardLabel = dashboard.stats.lastWheelRewardLabel,
            onSpinComplete = { xp, label ->
                if (onSpinWheel(xp, label)) {
                    showCelebration = true
                }
            },
            onDismiss = { showWheelDialog = false }
        )
    }

    activeChestMilestone?.let { milestone ->
        RewardChestDialog(
            milestone = milestone,
            onOpenChest = { m ->
                val xp = onOpenChest(m)
                if (xp > 0) showCelebration = true
                xp
            },
            onDismiss = { activeChestMilestone = null }
        )
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp),
            contentPadding = PaddingValues(
                start = 16.dp,
                end = 16.dp,
                top = contentPadding.calculateTopPadding() + 12.dp,
                bottom = contentPadding.calculateBottomPadding() + 24.dp
            ),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // 1. Academy Logo & Hero Welcome Card
            item {
                Card(
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = EmeraldDark),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(146.dp)
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.img_academy_hero_1797446534180),
                                contentDescription = "شعار وبانر أكاديمية أزمنة اللغة الإنجليزية",
                                modifier = Modifier.fillMaxSize(),
                                contentScale = ContentScale.Crop
                            )
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        Brush.verticalGradient(
                                            colors = listOf(
                                                EmeraldDark.copy(alpha = 0.25f),
                                                EmeraldDark.copy(alpha = 0.92f)
                                            )
                                        )
                                    )
                            )
                            Row(
                                modifier = Modifier
                                    .align(Alignment.TopStart)
                                    .padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(14.dp),
                                    color = Color.White.copy(alpha = 0.95f)
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.School,
                                        contentDescription = "شعار الأكاديمية",
                                        tint = EmeraldDark,
                                        modifier = Modifier
                                            .padding(8.dp)
                                            .size(24.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.width(10.dp))
                                Surface(
                                    shape = RoundedCornerShape(50),
                                    color = Color.Black.copy(alpha = 0.45f)
                                ) {
                                    EnglishText(
                                        text = "English Tenses Academy",
                                        color = Color.White,
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                                    )
                                }
                            }
                        }

                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 18.dp, vertical = 14.dp)
                        ) {
                            Text(
                                text = "أهلاً بك في أكاديمية أزمنة الإنجليزية",
                                style = MaterialTheme.typography.headlineSmall,
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "تعلم الأزمنة الـ12 من الصفر حتى الاحتراف!",
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color(0xFFD1FAE5)
                            )
                            Spacer(modifier = Modifier.height(14.dp))

                            // زر ابدأ التعلم
                            Button(
                                onClick = { onStartLearning(nextLesson.id) },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(52.dp)
                                    .testTag("start_learning_button"),
                                shape = RoundedCornerShape(16.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color(0xFFF59E0B),
                                    contentColor = Color(0xFF1F1600)
                                )
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.PlayArrow,
                                    contentDescription = null,
                                    modifier = Modifier.size(22.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = if (dashboard.completedLessonsCount == 0)
                                        "ابدأ التعلم الآن: الدرس 1 (${nextLesson.arabicName})"
                                    else if (dashboard.completedLessonsCount >= 12)
                                        "مراجعة الدروس: ${nextLesson.arabicName}"
                                    else
                                        "أكمل التعلم: الدرس ${nextLesson.id} (${nextLesson.arabicName})",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }
                }
            }

            // Reward Chest Alert Card when unlocked
            if (dashboard.availableChests.isNotEmpty()) {
                val chestMilestone = dashboard.availableChests.first()
                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { activeChestMilestone = chestMilestone }
                            .testTag("home_reward_chest_banner"),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = GoldAccent.copy(alpha = 0.16f)),
                        border = BorderStroke(1.5.dp, GoldAccent)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(shape = CircleShape, color = GoldAccent) {
                                Icon(
                                    imageVector = Icons.Rounded.CardGiftcard,
                                    contentDescription = "صندوق مكافآت جاهز",
                                    tint = Color.White,
                                    modifier = Modifier
                                        .padding(10.dp)
                                        .size(24.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "لديك صندوق مكافآت جاهز للفتح!",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = GoldAccent
                                )
                                Text(
                                    text = "مكافأة إتمام $chestMilestone دروس — اضغط لفتح الصندوق واستلام نقاطك",
                                    style = MaterialTheme.typography.bodySmall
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
            }

            // 2. لوحة الطالب (Student Dashboard)
            item {
                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.5f))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "لوحة الطالب: ${dashboard.stats.studentName}",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = "المستوى ${level.levelNumber}: ${level.titleAr}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = EmeraldPrimary,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = GoldAccent.copy(alpha = 0.14f)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.LocalFireDepartment,
                                        contentDescription = "سلسلة الأيام",
                                        tint = GoldAccent,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = "${dashboard.stats.currentStreak} يوم",
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = GoldAccent
                                    )
                                }
                            }
                        }

                        dashboard.currentTitle?.let { title ->
                            Spacer(modifier = Modifier.height(8.dp))
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = Color(title.badgeColorHex).copy(alpha = 0.14f),
                                border = BorderStroke(1.dp, Color(title.badgeColorHex).copy(alpha = 0.4f))
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.MilitaryTech,
                                        contentDescription = null,
                                        tint = Color(title.badgeColorHex),
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = "اللقب الحالي: ${title.titleAr}",
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(title.badgeColorHex)
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = encouragingMessage(dashboard),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        // Animated Progress Bars
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "نسبة التقدم في الأزمنة الـ12",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = "${dashboard.progressPercent}%",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = EmeraldPrimary
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        LinearProgressIndicator(
                            progress = { animatedOverallProgress },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(10.dp)
                                .clip(RoundedCornerShape(50)),
                            color = EmeraldPrimary,
                            trackColor = MaterialTheme.colorScheme.surfaceVariant,
                            strokeCap = StrokeCap.Round
                        )

                        Spacer(modifier = Modifier.height(8.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "تقدم المستوى التالي",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = "${dashboard.stats.totalXp} / ${level.nextLevelXp} XP",
                                style = MaterialTheme.typography.labelSmall,
                                color = GoldAccent,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        LinearProgressIndicator(
                            progress = { animatedLevelProgress },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(6.dp)
                                .clip(RoundedCornerShape(50)),
                            color = GoldAccent,
                            trackColor = MaterialTheme.colorScheme.surfaceVariant,
                            strokeCap = StrokeCap.Round
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        // 6 Required Stats Grid (2 rows of 3)
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            StatMetricTile(
                                icon = Icons.Rounded.Stars,
                                value = "${dashboard.stats.totalXp}",
                                label = "مجموع النقاط",
                                tint = GoldAccent,
                                modifier = Modifier.weight(1f)
                            )
                            StatMetricTile(
                                icon = Icons.Rounded.CheckCircle,
                                value = "${dashboard.completedLessonsCount} / 12",
                                label = "الدروس المكتملة",
                                tint = EmeraldPrimary,
                                modifier = Modifier.weight(1f)
                            )
                            StatMetricTile(
                                icon = Icons.Rounded.Quiz,
                                value = "${dashboard.passedQuizzesCount}",
                                label = "اختبارات ناجحة",
                                tint = IndigoAccent,
                                modifier = Modifier.weight(1f)
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            StatMetricTile(
                                icon = Icons.Rounded.TrendingUp,
                                value = "م${level.levelNumber}",
                                label = "المستوى الحالي",
                                tint = InfoCyan,
                                modifier = Modifier.weight(1f)
                            )
                            StatMetricTile(
                                icon = Icons.Rounded.AutoGraph,
                                value = "${dashboard.progressPercent}%",
                                label = "نسبة التقدم",
                                tint = EmeraldPrimary,
                                modifier = Modifier.weight(1f)
                            )
                            StatMetricTile(
                                icon = Icons.Rounded.LocalFireDepartment,
                                value = "${dashboard.stats.currentStreak}",
                                label = "أيام متتالية",
                                tint = GoldAccent,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }

            // 3. Daily Challenge + Daily Achievement Wheel Row
            item {
                val dailyDone = dashboard.todayChallenge?.completed == true
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(onClick = onOpenDailyChallenge)
                            .testTag("home_daily_challenge_button"),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (dailyDone) EmeraldPrimary.copy(alpha = 0.12f)
                            else IndigoAccent.copy(alpha = 0.10f)
                        ),
                        border = BorderStroke(
                            1.dp,
                            if (dailyDone) EmeraldPrimary.copy(alpha = 0.45f)
                            else IndigoAccent.copy(alpha = 0.35f)
                        )
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = if (dailyDone) EmeraldPrimary else GoldAccent
                            ) {
                                Icon(
                                    imageVector = if (dailyDone) Icons.Rounded.CheckCircle else Icons.Rounded.Bolt,
                                    contentDescription = "تحدي اليوم",
                                    tint = Color.White,
                                    modifier = Modifier
                                        .padding(12.dp)
                                        .size(26.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(14.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "تحدي اليوم",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = if (dailyDone)
                                        "أحسنت! أنجزت تحدي اليوم بنسبة ${dashboard.todayChallenge?.scorePercent ?: 0}%"
                                    else
                                        "10 أسئلة متجددة يومياً + نقاط إضافية وحفاظ على السلسلة",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    // Daily Achievement Wheel Card (#3)
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { showWheelDialog = true }
                            .testTag("home_daily_wheel_button"),
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (dashboard.canSpinWheelToday) GoldAccent.copy(alpha = 0.14f)
                            else MaterialTheme.colorScheme.surface
                        ),
                        border = BorderStroke(
                            1.dp,
                            if (dashboard.canSpinWheelToday) GoldAccent else MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)
                        )
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(shape = CircleShape, color = GoldAccent.copy(alpha = 0.18f)) {
                                Icon(
                                    imageVector = Icons.Rounded.Casino,
                                    contentDescription = "عجلة الإنجازات اليومية",
                                    tint = GoldAccent,
                                    modifier = Modifier
                                        .padding(10.dp)
                                        .size(24.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "عجلة الإنجازات اليومية",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = when {
                                        dashboard.canSpinWheelToday -> "جاهزة للدوران الآن! اضغط للحصول على مكافأتك اليومية"
                                        dashboard.hasSpunWheelToday -> "تم الدوران اليوم (${dashboard.stats.lastWheelRewardLabel})"
                                        else -> "أكمل أي مهمة تعلم اليوم لفتح العجلة!"
                                    },
                                    style = MaterialTheme.typography.bodySmall,
                                    color = if (dashboard.canSpinWheelToday) GoldAccent
                                    else MaterialTheme.colorScheme.onSurfaceVariant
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
            }

            // 4. All Remaining Primary Navigation Buttons (4-10 from specification)
            item {
                Text(
                    text = "أقسام الأكاديمية والأدوات التفاعلية",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 2.dp)
                )
            }

            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        HomeActionCard(
                            title = "الأزمنة الـ12",
                            subtitle = "${dashboard.completedLessonsCount}/12 مكتمل",
                            icon = Icons.AutoMirrored.Rounded.MenuBook,
                            accent = EmeraldPrimary,
                            testTag = "home_tenses_button",
                            onClick = onOpenTenses,
                            modifier = Modifier.weight(1f)
                        )
                        HomeActionCard(
                            title = "الاختبارات",
                            subtitle = "دروس، مجموعات، شامل",
                            icon = Icons.Rounded.Quiz,
                            accent = IndigoAccent,
                            testTag = "home_quizzes_button",
                            onClick = onOpenQuizzes,
                            modifier = Modifier.weight(1f)
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        HomeActionCard(
                            title = "قاموس الكلمات الدالة",
                            subtitle = "بحث ونطق صوتي",
                            icon = Icons.Rounded.MenuBook,
                            accent = InfoCyan,
                            testTag = "home_dictionary_button",
                            onClick = onOpenDictionary,
                            modifier = Modifier.weight(1f)
                        )
                        HomeActionCard(
                            title = "مقارنة الأزمنة",
                            subtitle = "فروق واختبارات قصيرة",
                            icon = Icons.AutoMirrored.Rounded.CompareArrows,
                            accent = GoldAccent,
                            testTag = "home_compare_button",
                            onClick = onOpenCompare,
                            modifier = Modifier.weight(1f)
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        HomeActionCard(
                            title = "إنجازاتي وجوائزي",
                            subtitle = "${dashboard.unlockedBadges.size}/${AcademyRepository.allBadges.size} وسام وشهادة",
                            icon = Icons.Rounded.EmojiEvents,
                            accent = GoldAccent,
                            testTag = "home_achievements_button",
                            onClick = onOpenAchievements,
                            modifier = Modifier.weight(1f)
                        )
                        HomeActionCard(
                            title = "تقدمي الدراسي",
                            subtitle = "سجل الدرجات والمستوى",
                            icon = Icons.Rounded.AutoGraph,
                            accent = EmeraldPrimary,
                            testTag = "home_progress_button",
                            onClick = onOpenProgress,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }

            // 5. Share App + Settings + About + Privacy Footer Cards
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Button(
                        onClick = {
                            AppShareHelper.shareText(context, AppShareHelper.buildAppShareText())
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("home_share_app_button"),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = IndigoAccent)
                    ) {
                        Icon(Icons.Rounded.Share, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("شارك التطبيق مع أصدقائك على فيسبوك", fontWeight = FontWeight.Bold)
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedButton(
                            onClick = onOpenSettings,
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("home_settings_button"),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Icon(Icons.Rounded.Settings, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("الإعدادات", maxLines = 1, overflow = TextOverflow.Ellipsis)
                        }
                        OutlinedButton(
                            onClick = onOpenAbout,
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("home_about_button"),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Icon(Icons.Rounded.Info, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("عن الأكاديمية", maxLines = 1, overflow = TextOverflow.Ellipsis)
                        }
                        OutlinedButton(
                            onClick = onOpenPrivacy,
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("home_privacy_button"),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Icon(Icons.Rounded.PrivacyTip, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("الخصوصية", maxLines = 1, overflow = TextOverflow.Ellipsis)
                        }
                    }
                }
            }

            if (showHomeAdCard) {
                item {
                    OptionalAdSupportCard(
                        lastAdClickTimestampMs = lastAdClickTimestampMs,
                        onRecordAdClick = onRecordAdClick,
                        title = "ساهم في استمرار الأكاديمية مجاناً",
                        description = "نتمنى أنك تستمتع برحلة تعلم الأزمنة! يمكنك اختيارياً زيارة صفحة الدعم الإعلاني دون أي تأثير على دروسك أو نقاطك.",
                        testTag = "home_optional_ad_button"
                    )
                }
            }
        }

        ConfettiCelebrationOverlay(visible = showCelebration)
    }
}

@Composable
private fun HomeActionCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    accent: Color,
    testTag: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .clickable(onClick = onClick)
            .testTag(testTag),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.5f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp)
        ) {
            Surface(
                shape = CircleShape,
                color = accent.copy(alpha = 0.14f)
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = accent,
                    modifier = Modifier
                        .padding(10.dp)
                        .size(22.dp)
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
