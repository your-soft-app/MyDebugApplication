package jp.co.yuji.mydebugapplication.presentation.view.compose

import android.content.res.Configuration
import android.webkit.WebView
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.viewinterop.AndroidView
import jp.co.yuji.mydebugapplication.R
import jp.co.yuji.mydebugapplication.presentation.view.theme.MyDebugApplicationTheme

/**
 * Jetpack Compose replacement for `res/layout/fragment_about.xml`.
 *
 * Mapping from XML:
 * - `ConstraintLayout` root + `WebView` (`@+id/webView`, `match_parent` x `match_parent`) ->
 *   `AndroidView` hosting a `WebView` filling available space (with a placeholder in Compose Preview)
 */
@Composable
fun AboutWebViewScreen(
    url: String?,
    modifier: Modifier = Modifier,
) {
    if (LocalInspectionMode.current) {
        Box(
            modifier = modifier.fillMaxSize(),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = url ?: stringResource(R.string.screen_name_about),
                color = MaterialTheme.colorScheme.onBackground,
            )
        }
    } else {
        AndroidView(
            modifier = modifier.fillMaxSize(),
            factory = { context -> WebView(context) },
            update = { webView ->
                if (url != null && webView.tag != url) {
                    webView.tag = url
                    webView.loadUrl(url)
                }
            },
            onRelease = { webView ->
                webView.destroy()
            },
        )
    }
}

@Preview(name = "AboutWebViewScreen - Light", showBackground = true)
@Composable
private fun AboutWebViewScreenPreviewLight() {
    MyDebugApplicationTheme(darkTheme = false) {
        Surface(color = MaterialTheme.colorScheme.background) {
            AboutWebViewScreen(url = "file:///android_asset/license.html")
        }
    }
}

@Preview(
    name = "AboutWebViewScreen - Dark",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Composable
private fun AboutWebViewScreenPreviewDark() {
    MyDebugApplicationTheme(darkTheme = true) {
        Surface(color = MaterialTheme.colorScheme.background) {
            AboutWebViewScreen(url = "file:///android_asset/version.html")
        }
    }
}
