package jp.co.yuji.mydebugapplication.presentation.view.compose

import android.content.res.Configuration
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import jp.co.yuji.mydebugapplication.presentation.view.theme.MyDebugApplicationTheme

/**
 * Jetpack Compose replacement for `res/layout/fragment_app_info.xml`.
 *
 * Mapping from XML:
 * - `ConstraintLayout` root -> `Column` (`fillMaxSize`)
 * - `RecyclerView` (`@+id/recyclerView`, `paddingStart/End=8dp`, `paddingBottom=58dp`,
 *   `clipToPadding=false`, `DividerItemDecoration.VERTICAL`) -> `LazyColumn` with
 *   `weight(1f)`, `contentPadding`, and `HorizontalDivider`
 * - `AdView` (`@+id/adView`, bottom-centered, `layout_marginBottom=8dp`) -> [adContent] slot
 */
@Composable
fun ApplicationInfoScreen(
    items: List<String>,
    onItemClick: (Int) -> Unit,
    modifier: Modifier = Modifier,
    adContent: @Composable (Modifier) -> Unit = {},
) {
    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            contentPadding = PaddingValues(
                start = 8.dp,
                end = 8.dp,
                bottom = 58.dp,
            ),
        ) {
            itemsIndexed(items) { index, title ->
                CommonInfoListItem(
                    title = title,
                    onClick = { onItemClick(index) },
                )
                HorizontalDivider(
                    color = MaterialTheme.colorScheme.outlineVariant,
                )
            }
        }

        adContent(
            Modifier.padding(bottom = 8.dp),
        )
    }
}

/**
 * Reusable Compose equivalent of `res/layout/adapter_common_info_item.xml`.
 */
@Composable
fun CommonInfoListItem(
    title: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(4.dp)
            .padding(top = 8.dp, bottom = 8.dp),
        contentAlignment = Alignment.CenterStart,
    ) {
        Text(
            text = title,
            color = MaterialTheme.colorScheme.onSurface,
            style = MaterialTheme.typography.bodyMedium,
        )
    }
}

private val previewItems = listOf(
    "Installed App",
    "Launcher App",
    "Home App",
    "Setting App",
    "Alarm App",
    "Timer App",
    "Calendar App",
    "Camera App",
)

@Preview(name = "ApplicationInfoScreen - Light", showBackground = true)
@Composable
private fun ApplicationInfoScreenPreviewLight() {
    MyDebugApplicationTheme(darkTheme = false) {
        Surface(color = MaterialTheme.colorScheme.background) {
            ApplicationInfoScreen(
                items = previewItems,
                onItemClick = {},
            )
        }
    }
}

@Preview(
    name = "ApplicationInfoScreen - Dark",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Composable
private fun ApplicationInfoScreenPreviewDark() {
    MyDebugApplicationTheme(darkTheme = true) {
        Surface(color = MaterialTheme.colorScheme.background) {
            ApplicationInfoScreen(
                items = previewItems,
                onItemClick = {},
            )
        }
    }
}
