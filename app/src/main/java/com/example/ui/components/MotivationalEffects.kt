package com.example.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.DirectionsRun
import androidx.compose.material.icons.automirrored.rounded.TrendingUp
import androidx.compose.material.icons.rounded.AllInclusive
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.CardGiftcard
import androidx.compose.material.icons.rounded.Casino
import androidx.compose.material.icons.rounded.Celebration
import androidx.compose.material.icons.rounded.DoneAll
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.EventAvailable
import androidx.compose.material.icons.rounded.FlightTakeoff
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.HourglassTop
import androidx.compose.material.icons.rounded.Restore
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material.icons.rounded.WbSunny
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.GoldBright
import com.example.ui.theme.IndigoAccent
import com.example.ui.theme.InfoCyan
import com.example.ui.theme.SuccessGreen
import kotlinx.coroutines.launch
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

fun lessonDistinctIcon(lessonId: Int): ImageVector = when (lessonId) {
    1 -> Icons.Rounded.WbSunny
    2 -> Icons.AutoMirrored.Rounded.DirectionsRun
    3 -> Icons.Rounded.DoneAll
    4 -> Icons.Rounded.AllInclusive
    5 -> Icons.Rounded.History
    6 -> Icons.Rounded.Restore
    7 -> Icons.Rounded.Schedule
    8 -> Icons.Rounded.HourglassTop
    9 -> Icons.Rounded.FlightTakeoff
    10 -> Icons.AutoMirrored.Rounded.TrendingUp
    11 -> Icons.Rounded.EventAvailable
    12 -> Icons.Rounded.Timer
    else -> Icons.Rounded.Verified
}

@Composable
fun LessonStarsRow(
    starsEarned: Int,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(2.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        for (i in 1..3) {
            Icon(
                imageVector = Icons.Rounded.Star,
                contentDescription = if (i <= starsEarned) "نجمة مكتسبة" else "نجمة غير مكتسبة",
                tint = if (i <= starsEarned) GoldBright else MaterialTheme.colorScheme.outline.copy(alpha = 0.5f),
                modifier = Modifier.size(16.dp)
            )
        }
    }
}

private data class ConfettiParticle(
    val xFraction: Float,
    val speed: Float,
    val size: Float,
    val color: Color,
    val phaseOffset: Float
)

@Composable
fun ConfettiCelebrationOverlay(
    visible: Boolean,
    modifier: Modifier = Modifier
) {
    if (!visible) return

    val particles = remember {
        val colors = listOf(
            EmeraldPrimary,
            GoldBright,
            IndigoAccent,
            InfoCyan,
            Color(0xFFEC4899),
            SuccessGreen
        )
        List(42) { idx ->
            ConfettiParticle(
                xFraction = Random(idx * 31).nextFloat(),
                speed = 0.6f + Random(idx * 17).nextFloat() * 0.8f,
                size = 8f + Random(idx * 13).nextFloat() * 10f,
                color = colors[idx % colors.size],
                phaseOffset = Random(idx * 7).nextFloat()
            )
        }
    }

    val transition = rememberInfiniteTransition(label = "confetti")
    val progress by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2800, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "confetti_progress"
    )

    Canvas(modifier = modifier.fillMaxSize()) {
        particles.forEach { p ->
            val yNorm = (progress * p.speed + p.phaseOffset) % 1f
            val x = p.xFraction * size.width + sin(yNorm * 2 * PI).toFloat() * 24f
            val y = yNorm * size.height
            rotate(degrees = yNorm * 360f, pivot = Offset(x, y)) {
                drawRect(
                    color = p.color.copy(alpha = 0.88f),
                    topLeft = Offset(x, y),
                    size = Size(p.size, p.size * 0.55f)
                )
            }
        }
    }
}

data class WheelRewardOption(
    val labelAr: String,
    val xpBonus: Int,
    val color: Color
)

private val wheelRewards = listOf(
    WheelRewardOption("+15 XP تعزيز المعرفة", 15, EmeraldPrimary),
    WheelRewardOption("+25 XP دفعة تفوق", 25, IndigoAccent),
    WheelRewardOption("+10 XP خطوة واثقة", 10, InfoCyan),
    WheelRewardOption("+30 XP نجم اليوم", 30, GoldAccent),
    WheelRewardOption("+20 XP شعلة الحماس", 20, SuccessGreen),
    WheelRewardOption("+40 XP جائزة المثابرة", 40, Color(0xFFDB2777))
)

@Composable
fun DailyAchievementWheelDialog(
    canSpin: Boolean,
    hasSpunToday: Boolean,
    lastRewardLabel: String,
    onSpinComplete: suspend (xp: Int, label: String) -> Unit,
    onDismiss: () -> Unit
) {
    val rotation = remember { Animatable(0f) }
    var spinning by remember { mutableStateOf(false) }
    var resultReward by remember { mutableStateOf<WheelRewardOption?>(null) }
    val scope = rememberCoroutineScope()

    AlertDialog(
        onDismissRequest = { if (!spinning) onDismiss() },
        title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Rounded.Casino, contentDescription = null, tint = GoldAccent)
                Spacer(modifier = Modifier.width(8.dp))
                Text("عجلة الإنجازات اليومية", fontWeight = FontWeight.Bold)
            }
        },
        text = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier.size(210.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Canvas(modifier = Modifier.size(190.dp)) {
                        val sweep = 360f / wheelRewards.size
                        rotate(degrees = rotation.value) {
                            wheelRewards.forEachIndexed { index, slice ->
                                drawArc(
                                    color = slice.color,
                                    startAngle = index * sweep - 90f,
                                    sweepAngle = sweep,
                                    useCenter = true
                                )
                            }
                            drawCircle(color = Color.White, radius = size.minDimension * 0.14f)
                        }
                        // Top pointer triangle
                        val cx = size.width / 2f
                        val pointer = Path().apply {
                            moveTo(cx, 16f)
                            lineTo(cx - 12f, -4f)
                            lineTo(cx + 12f, -4f)
                            close()
                        }
                        drawPath(pointer, color = Color(0xFF0F172A))
                    }
                    Surface(
                        shape = CircleShape,
                        color = Color.White,
                        modifier = Modifier.size(36.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Rounded.AutoAwesome,
                                contentDescription = null,
                                tint = GoldAccent,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                when {
                    resultReward != null -> {
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = SuccessGreen.copy(alpha = 0.14f)
                        ) {
                            Text(
                                text = "مبارك! حصلت على: ${resultReward!!.labelAr}",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = SuccessGreen,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                    }
                    hasSpunToday -> {
                        Text(
                            text = "لقد أدرْتَ العجلة اليوم بالفعل! مكافأتك: ${lastRewardLabel.ifEmpty { "نقاط تعلم إضافية" }}.\nعد غداً بعد إنجاز مهمة تعلم جديدة.",
                            style = MaterialTheme.typography.bodyMedium,
                            textAlign = TextAlign.Center
                        )
                    }
                    canSpin -> {
                        Text(
                            text = "أنجزت مهمة تعلم اليوم! أدر العجلة للحصول على مكافأتك التعليمية الافتراضية.",
                            style = MaterialTheme.typography.bodyMedium,
                            textAlign = TextAlign.Center
                        )
                    }
                    else -> {
                        Text(
                            text = "تُفتح العجلة يومياً فور إكمال أي نشاط تعلم (قراءة قسم في درس أو خوض اختبار).",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        },
        confirmButton = {
            if (canSpin && resultReward == null) {
                Button(
                    onClick = {
                        if (!spinning) {
                            spinning = true
                            scope.launch {
                                val chosenIndex = Random.nextInt(wheelRewards.size)
                                val sliceAngle = 360f / wheelRewards.size
                                val target = 360f * 5f + (360f - (chosenIndex * sliceAngle + sliceAngle / 2f))
                                rotation.animateTo(
                                    targetValue = target,
                                    animationSpec = tween(durationMillis = 2200, easing = FastOutSlowInEasing)
                                )
                                val reward = wheelRewards[chosenIndex]
                                onSpinComplete(reward.xpBonus, reward.labelAr)
                                resultReward = reward
                                spinning = false
                            }
                        }
                    },
                    enabled = !spinning,
                    modifier = Modifier.testTag("spin_wheel_action_button"),
                    colors = ButtonDefaults.buttonColors(containerColor = GoldAccent)
                ) {
                    Text(if (spinning) "جاري الدوران..." else "أدر العجلة الآن!", fontWeight = FontWeight.Bold)
                }
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss, enabled = !spinning) {
                Text("إغلاق")
            }
        }
    )
}

@Composable
fun RewardChestDialog(
    milestone: Int,
    onOpenChest: suspend (Int) -> Int,
    onDismiss: () -> Unit
) {
    var openedXp by remember { mutableStateOf<Int?>(null) }
    val scope = rememberCoroutineScope()

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Rounded.CardGiftcard, contentDescription = null, tint = GoldAccent)
                Spacer(modifier = Modifier.width(8.dp))
                Text("صندوق مكافآت ($milestone دروس)", fontWeight = FontWeight.Bold)
            }
        },
        text = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Surface(
                    shape = CircleShape,
                    color = GoldAccent.copy(alpha = 0.16f),
                    modifier = Modifier.size(84.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = if (openedXp != null) Icons.Rounded.Celebration else Icons.Rounded.CardGiftcard,
                            contentDescription = null,
                            tint = GoldAccent,
                            modifier = Modifier.size(44.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
                if (openedXp != null) {
                    Text(
                        text = "رائع! فتحت صندوق الإنجاز وحصلت على +$openedXp XP إضافية وتقدير أكاديمي!",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = SuccessGreen,
                        textAlign = TextAlign.Center
                    )
                } else {
                    Text(
                        text = "تهانينا على إكمال $milestone دروس! افتح صندوق المكافآت لاستلام جائزتك التعليمية.",
                        style = MaterialTheme.typography.bodyMedium,
                        textAlign = TextAlign.Center
                    )
                }
            }
        },
        confirmButton = {
            if (openedXp == null) {
                Button(
                    onClick = {
                        scope.launch {
                            val xp = onOpenChest(milestone)
                            openedXp = xp
                        }
                    },
                    modifier = Modifier.testTag("open_reward_chest_button"),
                    colors = ButtonDefaults.buttonColors(containerColor = EmeraldPrimary)
                ) {
                    Icon(Icons.Rounded.EmojiEvents, contentDescription = null)
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("افتح الصندوق!", fontWeight = FontWeight.Bold)
                }
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("إغلاق")
            }
        }
    )
}
