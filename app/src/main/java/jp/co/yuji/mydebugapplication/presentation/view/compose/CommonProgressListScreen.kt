package jp.co.yuji.mydebugapplication.presentation.view.compose

import android.content.res.Configuration
import android.graphics.drawable.Drawable
import android.widget.ImageView
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import jp.co.yuji.mydebugapplication.R
import jp.co.yuji.mydebugapplication.presentation.view.theme.MyDebugApplicationTheme

/**
 * Jetpack Compose replacement for `res/layout/fragment_common_progress.xml`.
 *
 * Mapping from XML:
 * - `ConstraintLayout` root -> `Box` (`fillMaxSize`)
 * - `RecyclerView` (`@+id/recyclerView`) + `TextView` (`@+id/emptyView`) -> [CommonListScreen]
 *   (hides `emptyText` while [isLoading] is `true`)
 * - `ProgressBar` (`@+id/progressBar`, centered) -> `CircularProgressIndicator`
 */
@Composable
fun <T> CommonProgressListScreen(
    items: List<T>,
    isLoading: Boolean,
    modifier: Modifier = Modifier,
    showDividers: Boolean = false,
    emptyText: String? = null,
    itemContent: @Composable (index: Int, item: T) -> Unit,
) {
    Box(modifier = modifier.fillMaxSize()) {
        CommonListScreen(
            items = items,
            showDividers = showDividers,
            emptyText = if (isLoading) null else emptyText,
            itemContent = itemContent,
        )

        if (isLoading) {
            CircularProgressIndicator(
                modifier = Modifier.align(Alignment.Center),
            )
        }
    }
}

/**
 * Reusable Compose equivalent of `res/layout/adapter_application_list_item.xml`.
 */
@Composable
fun ApplicationListItemRow(
    appName: String,
    packageName: String,
    icon: Drawable?,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val contentDescription = stringResource(R.string.content_description)
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(4.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier.weight(0.18f),
            contentAlignment = Alignment.Center,
        ) {
            if (icon != null && !LocalInspectionMode.current) {
                AndroidView(
                    modifier = Modifier.size(48.dp),
                    factory = { context ->
                        ImageView(context).apply {
                            adjustViewBounds = true
                            this.contentDescription = contentDescription
                        }
                    },
                    update = { imageView ->
                        imageView.setImageDrawable(icon)
                    },
                    onReset = { imageView ->
                        imageView.setImageDrawable(null)
                    },
                )
            } else {
                Box(modifier = Modifier.size(48.dp))
            }
        }

        Column(
            modifier = Modifier.weight(0.82f),
        ) {
            Text(
                text = appName,
                color = MaterialTheme.colorScheme.onSurface,
                style = MaterialTheme.typography.bodyMedium,
            )
            Text(
                text = packageName,
                color = MaterialTheme.colorScheme.onSurface,
                style = MaterialTheme.typography.bodyMedium,
            )
        }
    }
}

/**
 * Reusable Compose equivalent of `res/layout/adapter_wifi_info_list_item.xml`.
 */
@Composable
fun WiFiInfoListItemRow(
    ssid: String,
    bssid: String,
    capabilities: String,
    frequency: Int,
    level: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(4.dp),
    ) {
        Text(
            text = ssid,
            color = MaterialTheme.colorScheme.onSurface,
            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
        )
        Text(
            text = bssid,
            color = MaterialTheme.colorScheme.onSurface,
            style = MaterialTheme.typography.bodyMedium,
        )
        Text(
            text = capabilities,
            color = MaterialTheme.colorScheme.onSurface,
            style = MaterialTheme.typography.bodyMedium,
        )
        Text(
            text = stringResource(R.string.wifi_info_frequency_unit_text, frequency),
            color = MaterialTheme.colorScheme.onSurface,
            style = MaterialTheme.typography.bodyMedium,
        )
        Text(
            text = stringResource(R.string.wifi_info_level_unit_text, level),
            color = MaterialTheme.colorScheme.onSurface,
            style = MaterialTheme.typography.bodyMedium,
        )
    }
}

private data class PreviewAppItem(val appName: String, val packageName: String)

private val previewApps = listOf(
    PreviewAppItem("My Debug Application", "jp.co.yuji.mydebugapplication"),
    PreviewAppItem("Settings", "com.android.settings"),
)

@Preview(name = "CommonProgressListScreen - Light", showBackground = true)
@Composable
private fun CommonProgressListScreenPreviewLight() {
    MyDebugApplicationTheme(darkTheme = false) {
        Surface(color = MaterialTheme.colorScheme.background) {
            CommonProgressListScreen(
                items = previewApps,
                isLoading = false,
                showDividers = true,
            ) { _, item ->
                ApplicationListItemRow(
                    appName = item.appName,
                    packageName = item.packageName,
                    icon = null,
                    onClick = {},
                )
            }
        }
    }
}

@Preview(
    name = "CommonProgressListScreen - Dark (WiFi)",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Composable
private fun CommonProgressListScreenPreviewDark() {
    MyDebugApplicationTheme(darkTheme = true) {
        Surface(color = MaterialTheme.colorScheme.background) {
            CommonProgressListScreen(
                items = listOf(Unit),
                isLoading = false,
                showDividers = true,
            ) { _, _ ->
                WiFiInfoListItemRow(
                    ssid = "Office-WiFi",
                    bssid = "00:11:22:33:44:55",
                    capabilities = "[WPA2-PSK-CCMP][ESS]",
                    frequency = 5180,
                    level = -52,
                    onClick = {},
                )
            }
        }
    }
}

@Preview(name = "CommonProgressListScreen - Loading", showBackground = true)
@Composable
private fun CommonProgressListScreenPreviewLoading() {
    MyDebugApplicationTheme(darkTheme = false) {
        Surface(color = MaterialTheme.colorScheme.background) {
            CommonProgressListScreen(
                items = emptyList<PreviewAppItem>(),
                isLoading = true,
                emptyText = "No application.",
            ) { _, _ -> }
        }
    }
}
