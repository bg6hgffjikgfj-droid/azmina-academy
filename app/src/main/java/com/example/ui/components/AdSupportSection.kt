package com.example.ui.components

import android.annotation.SuppressLint
import android.content.Intent
import android.net.Uri
import android.view.ViewGroup
import android.webkit.WebChromeClient
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material.icons.rounded.OpenInBrowser
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.R
import com.example.ads.AdConfig
import com.example.ads.HilltopAdManager
import com.example.ui.theme.GoldAccent

/**
 * زر صغير ومتناسق مع تصميم التطبيق يفتح رابط التحدي الإضافي في متصفح الهاتف عند الضغط عليه.
 */
@Composable
fun ExtraChallengeButton(
    testTag: String,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val label = stringResource(id = R.string.extra_challenge_button_label)

    Box(
        modifier = modifier.fillMaxWidth(),
        contentAlignment = Alignment.Center
    ) {
        OutlinedButton(
            onClick = { HilltopAdManager.openExtraChallengeLink(context) },
            modifier = Modifier
                .defaultMinSize(minHeight = 48.dp)
                .testTag(testTag),
            shape = RoundedCornerShape(50),
            border = BorderStroke(1.dp, GoldAccent.copy(alpha = 0.65f)),
            colors = ButtonDefaults.outlinedButtonColors(
                containerColor = GoldAccent.copy(alpha = 0.10f),
                contentColor = MaterialTheme.colorScheme.onSurface
            ),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 10.dp)
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

/**
 * بطاقة دعم إعلانية اختيارية ومهذبة قابلة للإغلاق، تظهر فقط في اللحظات الطبيعية المناسبة
 * دون إعاقة التعلم أو إجبار الطالب.
 */
@Composable
fun OptionalAdSupportCard(
    lastAdClickTimestampMs: Long,
    onRecordAdClick: () -> Unit,
    modifier: Modifier = Modifier,
    title: String = "ادعم مجانية الأكاديمية (إعلان اختياري)",
    description: String = "الأكاديمية مجانية بالكامل للجميع. يمكنك اختيارياً زيارة صفحة الدعم الإعلاني دون أي تأثير على دروسك أو درجاتك.",
    buttonText: String = "زيارة صفحة الدعم الإعلاني (اختياري)",
    dismissible: Boolean = true,
    testTag: String = "optional_ad_support_button"
) {
    if (!AdConfig.isAdConfigured()) return

    var dismissed by rememberSaveable(testTag) { mutableStateOf(false) }
    val openAdLink = rememberAdDirectLinkOpener(
        lastAdClickTimestampMs = lastAdClickTimestampMs,
        onRecordAdClick = onRecordAdClick
    )
    val inCooldown = remember(lastAdClickTimestampMs) {
        !HilltopAdManager.canOpenAdNow(lastAdClickTimestampMs)
    }

    AnimatedVisibility(visible = !dismissed) {
        Card(
            modifier = modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = GoldAccent.copy(alpha = 0.08f)),
            border = BorderStroke(1.dp, GoldAccent.copy(alpha = 0.4f))
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        modifier = Modifier.weight(1f),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.FavoriteBorder,
                            contentDescription = null,
                            tint = GoldAccent,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = title,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    if (dismissible) {
                        IconButton(onClick = { dismissed = true }) {
                            Icon(
                                imageVector = Icons.Rounded.Close,
                                contentDescription = "إخفاء بطاقة الدعم",
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                OutlinedButton(
                    onClick = openAdLink,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag(testTag),
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, GoldAccent)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.OpenInBrowser,
                        contentDescription = null,
                        tint = GoldAccent,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (inCooldown) "شكراً لدعمك! متاح مجدداً بعد قليل" else buttonText,
                        color = GoldAccent,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

/**
 * أداة مساعدة تفتح رابط HilltopAds المباشر في المتصفح الخارجي عند اختيار المستخدم،
 * وتوفر عارض ويب داخلياً تلقائياً كبديل إذا لم يتوفر متصفح خارجي على الجهاز.
 */
@Composable
fun rememberAdDirectLinkOpener(
    lastAdClickTimestampMs: Long,
    onRecordAdClick: () -> Unit
): () -> Unit {
    val context = LocalContext.current
    var fallbackWebUrl by remember { mutableStateOf<String?>(null) }

    fallbackWebUrl?.let { targetUrl ->
        AdDirectLinkFallbackDialog(
            url = targetUrl,
            onDismiss = { fallbackWebUrl = null }
        )
    }

    return remember(context, lastAdClickTimestampMs, onRecordAdClick) {
        {
            HilltopAdManager.openDirectLinkByUserChoice(
                context = context,
                lastClickTimestampMs = lastAdClickTimestampMs,
                onClickRecorded = onRecordAdClick,
                onFallbackOpenInApp = { url -> fallbackWebUrl = url }
            )
            Unit
        }
    }
}

@SuppressLint("SetJavaScriptEnabled")
@Composable
fun AdDirectLinkFallbackDialog(
    url: String,
    onDismiss: () -> Unit
) {
    val context = LocalContext.current
    var loadProgress by remember { mutableIntStateOf(10) }
    var webViewRef by remember { mutableStateOf<WebView?>(null) }

    DisposableEffect(Unit) {
        onDispose {
            webViewRef?.stopLoading()
            webViewRef?.destroy()
            webViewRef = null
        }
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 12.dp, vertical = 24.dp),
            shape = RoundedCornerShape(22.dp),
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 6.dp
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(onClick = onDismiss) {
                            Icon(Icons.Rounded.Close, contentDescription = "إغلاق")
                        }
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "صفحة الدعم الإعلاني",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    IconButton(
                        onClick = {
                            runCatching {
                                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url)).apply {
                                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                                }
                                context.startActivity(intent)
                            }
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.OpenInBrowser,
                            contentDescription = "فتح في المتصفح الخارجي"
                        )
                    }
                }

                if (loadProgress in 1..99) {
                    LinearProgressIndicator(
                        progress = { loadProgress / 100f },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(3.dp)
                    )
                }

                Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
                    AndroidView(
                        modifier = Modifier.fillMaxSize(),
                        factory = { ctx ->
                            WebView(ctx).apply {
                                layoutParams = ViewGroup.LayoutParams(
                                    ViewGroup.LayoutParams.MATCH_PARENT,
                                    ViewGroup.LayoutParams.MATCH_PARENT
                                )
                                settings.javaScriptEnabled = true
                                settings.domStorageEnabled = true
                                settings.loadsImagesAutomatically = true
                                settings.useWideViewPort = true
                                settings.loadWithOverviewMode = true
                                webChromeClient = object : WebChromeClient() {
                                    override fun onProgressChanged(view: WebView?, newProgress: Int) {
                                        loadProgress = newProgress
                                    }
                                }
                                webViewClient = object : WebViewClient() {
                                    override fun shouldOverrideUrlLoading(
                                        view: WebView?,
                                        request: WebResourceRequest?
                                    ): Boolean {
                                        val target = request?.url ?: return false
                                        val scheme = target.scheme?.lowercase().orEmpty()
                                        return if (scheme == "http" || scheme == "https") {
                                            false
                                        } else {
                                            runCatching {
                                                ctx.startActivity(Intent(Intent.ACTION_VIEW, target).apply {
                                                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                                                })
                                            }
                                            true
                                        }
                                    }
                                }
                                loadUrl(url)
                                webViewRef = this
                            }
                        }
                    )
                }
            }
        }
    }
}
