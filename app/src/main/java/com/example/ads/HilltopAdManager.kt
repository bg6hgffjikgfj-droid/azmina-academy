package com.example.ads

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import android.content.Intent
import android.net.Uri
import android.widget.Toast

/**
 * مدير الإعلانات المركزي.
 * يلتزم بجميع الضوابط الأخلاقية والتعليمية:
 * - لا يفتح أي إعلان تلقائياً عند التشغيل أو أثناء الدروس والأسئلة.
 * - لا يقدم مكافآت مقابل النقر على الإعلان.
 * - يطبق سقفاً يومياً وفاصلاً زمنياً لمنع الإزعاج والنقرات المتكررة الوهمية.
 */
object HilltopAdManager {

    private var sessionPromptCount: Int = 0

    fun shouldShowResultSupportCard(
        promptsShownToday: Int,
        lastClickTimestampMs: Long,
        nowMs: Long = System.currentTimeMillis()
    ): Boolean {
        if (!AdConfig.isAdConfigured()) return false
        if (promptsShownToday >= AdConfig.MAX_DAILY_AD_PROMPTS) return false
        if (sessionPromptCount >= AdConfig.MAX_SESSION_AD_PROMPTS) return false
        val secondsSinceLast = (nowMs - lastClickTimestampMs) / 1000L
        if (lastClickTimestampMs > 0L && secondsSinceLast < AdConfig.MIN_SECONDS_BETWEEN_CLICKS) {
            return false
        }
        return true
    }

    fun shouldShowContextualSupportCard(
        promptsShownToday: Int,
        lastClickTimestampMs: Long,
        nowMs: Long = System.currentTimeMillis()
    ): Boolean = shouldShowResultSupportCard(promptsShownToday, lastClickTimestampMs, nowMs)

    fun markPromptDisplayedInSession() {
        sessionPromptCount += 1
    }

    fun remainingCooldownSeconds(
        lastClickTimestampMs: Long,
        nowMs: Long = System.currentTimeMillis()
    ): Long {
        if (lastClickTimestampMs <= 0L) return 0L
        val elapsedSeconds = ((nowMs - lastClickTimestampMs) / 1000L).coerceAtLeast(0L)
        return (AdConfig.MIN_SECONDS_BETWEEN_CLICKS - elapsedSeconds).coerceAtLeast(0L)
    }

    fun canOpenAdNow(
        lastClickTimestampMs: Long,
        nowMs: Long = System.currentTimeMillis()
    ): Boolean {
        if (!AdConfig.isAdConfigured()) return false
        return remainingCooldownSeconds(lastClickTimestampMs, nowMs) == 0L
    }

    private tailrec fun Context.findActivity(): Activity? = when (this) {
        is Activity -> this
        is ContextWrapper -> baseContext.findActivity()
        else -> null
    }

    /**
     * يفتح رابط HilltopAds Direct Link فقط عند ضغط المستخدم اختيارياً وبإرادته الكاملة.
     * يحاول الفتح في المتصفح الخارجي أولاً، وإذا لم يتوفر متصفح على الجهاز يستخدم العارض الداخلي الآمن.
     */
    fun openDirectLinkByUserChoice(
        context: Context,
        lastClickTimestampMs: Long,
        onClickRecorded: () -> Unit,
        onFallbackOpenInApp: ((String) -> Unit)? = null
    ): Boolean {
        if (!AdConfig.isAdConfigured()) return false
        val remaining = remainingCooldownSeconds(lastClickTimestampMs)
        if (remaining > 0L) {
            Toast.makeText(
                context,
                "تم فتح الرابط قبل قليل، يمكنك المحاولة مجدداً خلال $remaining ثانية. نشكرك على دعمك!",
                Toast.LENGTH_SHORT
            ).show()
            return false
        }

        val url = AdConfig.HILLTOP_DIRECT_LINK_URL.trim()
        val activity = context.findActivity()
        val launchedExternal = runCatching {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url)).apply {
                addCategory(Intent.CATEGORY_BROWSABLE)
                if (activity == null) {
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                }
            }
            if (intent.resolveActivity(context.packageManager) != null) {
                (activity ?: context).startActivity(intent)
                true
            } else {
                false
            }
        }.getOrDefault(false)

        if (launchedExternal) {
            onClickRecorded()
            return true
        }

        // محاولة أخيرة بـ startActivity مباشرة في حال منع الاستعلام، ثم العارض الداخلي كبديل مضمون
        val directRetry = runCatching {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url)).apply {
                if (activity == null) addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            (activity ?: context).startActivity(intent)
            true
        }.getOrDefault(false)

        if (directRetry) {
            onClickRecorded()
            return true
        }

        if (onFallbackOpenInApp != null) {
            onFallbackOpenInApp(url)
            onClickRecorded()
            return true
        }

        Toast.makeText(
            context,
            "تعذر فتح المتصفح لعرض الصفحة الخارجية.",
            Toast.LENGTH_SHORT
        ).show()
        return false
    }

    /**
     * يفتح رابط التحدي الإضافي مباشرة في متصفح الهاتف عند ضغط المستخدم على الزر.
     */
    fun openExtraChallengeLink(context: Context): Boolean {
        val url = AdConfig.EXTRA_CHALLENGE_URL.trim()
        if (url.isBlank()) return false
        val activity = context.findActivity()
        val launched = runCatching {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url)).apply {
                addCategory(Intent.CATEGORY_BROWSABLE)
                if (activity == null) addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            (activity ?: context).startActivity(intent)
            true
        }.getOrElse {
            runCatching {
                val fallbackIntent = Intent(Intent.ACTION_VIEW, Uri.parse(url)).apply {
                    if (activity == null) addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                }
                (activity ?: context).startActivity(fallbackIntent)
                true
            }.getOrDefault(false)
        }

        if (!launched) {
            Toast.makeText(
                context,
                "تعذر فتح المتصفح لفتح الرابط.",
                Toast.LENGTH_SHORT
            ).show()
        }
        return launched
    }
}
