package com.example.util

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.widget.Toast
import androidx.core.content.FileProvider
import java.io.File
import java.io.FileOutputStream

object AppShareHelper {
    const val ACADEMY_SHARE_URL = "https://ais-pre-oxdg3ceghak6swt7nb72bj-1019622107398.europe-west2.run.app"
    const val ACADEMY_TITLE_AR = "أكاديمية أزمنة اللغة الإنجليزية – English Tenses Academy"
    const val ACADEMY_TAGLINE_AR = "تعلم الأزمنة الـ12 من الصفر حتى الاحتراف!"

    fun buildAppShareText(): String =
        """
        $ACADEMY_TITLE_AR
        $ACADEMY_TAGLINE_AR
        
        تطبيق تعليمي عربي متكامل لشرح الأزمنة الـ12 بالإثبات والنفي والسؤال والأمثلة المترجمة والاختبارات التفاعلية دون إنترنت.
        رابط التطبيق: $ACADEMY_SHARE_URL
        """.trimIndent()

    fun buildQuizResultShareText(
        studentName: String,
        quizTitle: String,
        scorePercent: Int,
        correctCount: Int,
        totalQuestions: Int,
        titleAr: String?
    ): String {
        val titleLine = if (!titleAr.isNullOrBlank()) {
            "حصلت على لقب ($titleAr) في أكاديمية أزمنة اللغة الإنجليزية!"
        } else {
            "أكملت اختباراً جديداً في أكاديمية أزمنة اللغة الإنجليزية!"
        }
        return """
        $titleLine
        الطالب: $studentName
        الاختبار: $quizTitle
        النتيجة: $scorePercent% ($correctCount/$totalQuestions إجابة صحيحة)
        
        $ACADEMY_TAGLINE_AR
        جرّب الأكاديمية: $ACADEMY_SHARE_URL
        """.trimIndent()
    }

    fun shareText(context: Context, text: String, chooserTitle: String = "مشاركة عبر فيسبوك أو التطبيقات") {
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, ACADEMY_TITLE_AR)
            putExtra(Intent.EXTRA_TEXT, text)
        }
        context.startActivity(Intent.createChooser(intent, chooserTitle))
    }

    fun copyTextToClipboard(context: Context, text: String, label: String = "AcademyResult") {
        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        clipboard.setPrimaryClip(ClipData.newPlainText(label, text))
        Toast.makeText(context, "تم نسخ النتيجة بنجاح!", Toast.LENGTH_SHORT).show()
    }

    fun shareBitmapWithText(
        context: Context,
        bitmap: Bitmap,
        captionText: String,
        chooserTitle: String = "مشاركة بطاقة الإنجاز"
    ) {
        runCatching {
            val cacheDir = File(context.cacheDir, "shared_cards").apply { mkdirs() }
            val imageFile = File(cacheDir, "academy_result_card.png")
            FileOutputStream(imageFile).use { out ->
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, out)
            }
            val uri = FileProvider.getUriForFile(
                context,
                "${context.packageName}.fileprovider",
                imageFile
            )
            val intent = Intent(Intent.ACTION_SEND).apply {
                type = "image/png"
                putExtra(Intent.EXTRA_STREAM, uri)
                putExtra(Intent.EXTRA_TEXT, captionText)
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            }
            context.startActivity(Intent.createChooser(intent, chooserTitle))
        }.onFailure {
            shareText(context, captionText, chooserTitle)
        }
    }
}
