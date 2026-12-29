package com.example.ads

/**
 * ملف الإعدادات المركزي لنظام الإعلانات.
 * يحتوي على متغير واحد واضح لرابط HilltopAds Direct Link دون توزيعه في بقية الملفات.
 */
object AdConfig {
    // الرابط الحقيقي المباشر لإعلان HilltopAds Direct Link (اتركه فارغاً لتعطيل الإعلانات دون التأثير على التطبيق)
    const val HILLTOP_DIRECT_LINK_URL: String = "https://motionless-bus.com/etyDCx"

    // رابط زر "🎁 افتح تحدي إضافي" الذي يفتح مباشرة في متصفح الهاتف
    const val EXTRA_CHALLENGE_URL: String = "https://motionless-bus.com/idwgEu"

    // الحد الأقصى لعدد مرات إظهار بطاقة الدعم الإعلانية في اليوم وفي الجلسة الواحدة
    const val MAX_DAILY_AD_PROMPTS: Int = 6
    const val MAX_SESSION_AD_PROMPTS: Int = 4

    // الفاصل الزمني الأدنى (بالثواني) بين كل نقرة يدوية وأخرى لمنع النقرات الوهمية أو التكرار العرضي
    const val MIN_SECONDS_BETWEEN_CLICKS: Long = 60L

    fun isAdConfigured(): Boolean =
        HILLTOP_DIRECT_LINK_URL.isNotBlank() &&
            (HILLTOP_DIRECT_LINK_URL.startsWith("https://") || HILLTOP_DIRECT_LINK_URL.startsWith("http://"))
}
