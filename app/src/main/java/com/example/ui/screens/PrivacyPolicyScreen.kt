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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.PrivacyTip
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.Storage
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ui.components.AcademyTopBar
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.IndigoAccent

@Composable
fun PrivacyPolicyScreen(
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            AcademyTopBar(
                title = "سياسة الخصوصية",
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
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    PolicySectionCard(
                        icon = Icons.Rounded.Lock,
                        accent = EmeraldPrimary,
                        title = "1. لا حسابات ولا جمع للبيانات الشخصية",
                        body = "تعمل أكاديمية أزمنة اللغة الإنجليزية بالكامل دون الحاجة إلى تسجيل حساب أو بريد إلكتروني أو رقم هاتف، ولا تعتمد على خدمات Firebase أو أي خوادم تتبع خارجية. الاسم الذي تكتبه يُحفظ على جهازك فقط لإصدار شهادة الإتمام."
                    )
                }

                item {
                    PolicySectionCard(
                        icon = Icons.Rounded.Storage,
                        accent = IndigoAccent,
                        title = "2. حفظ البيانات محلياً على جهازك",
                        body = "تُحفظ جميع بياناتك التعليمية محلياً داخل قاعدة بيانات الجهاز (النقاط XP، المستوى، الدروس المكتملة، نتائج الاختبارات، الألقاب، الشارات، سلسلة الأيام، وسجل الأخطاء، وإعدادات المظهر والصوت). يمكنك تصدير نسخة احتياطية أو استعادتها أو حذف جميع بياناتك بالكامل في أي وقت من الإعدادات."
                    )
                }

                item {
                    PolicySectionCard(
                        icon = Icons.Rounded.Shield,
                        accent = GoldAccent,
                        title = "3. سياسة الروابط الإعلانية الاختيارية",
                        body = "للمحافظة على مجانية التطبيق، قد تظهر بطاقة دعم إعلانية اختيارية (عبر رابط مباشر خارجي) في صفحة النتائج بعد إنهاء الاختبار أو في الإعدادات. لا تُفتح الإعلانات تلقائياً إطلاقاً، ولا تُعطّل أي درس أو اختبار، ولا تُمنح مكافآت مقابل النقر عليها، وتُضبط بعدد محدود يومياً لمنع الإزعاج مع الالتزام بملاءمة الفئات العمرية واستبعاد أي محتوى ضار أو غير لائق."
                    )
                }

                item {
                    PolicySectionCard(
                        icon = Icons.Rounded.PrivacyTip,
                        accent = EmeraldPrimary,
                        title = "4. مشاركة النتائج والنسخ الاحتياطي",
                        body = "عند استخدامك لأزرار مشاركة النتيجة أو الشهادة أو التطبيق عبر فيسبوك أو غيره، أو تصدير النسخة الاحتياطية، فأنت تتحكم بالكامل في المحتوى والملف الذي تختار مشاركته أو حفظه."
                    )
                }
            }
        }
    }
}

@Composable
private fun PolicySectionCard(
    icon: ImageVector,
    accent: Color,
    title: String,
    body: String
) {
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, accent.copy(alpha = 0.35f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(imageVector = icon, contentDescription = null, tint = accent)
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = accent
                )
            }
            Text(
                text = body,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
