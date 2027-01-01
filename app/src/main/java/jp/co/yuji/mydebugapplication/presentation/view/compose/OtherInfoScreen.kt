package jp.co.yuji.mydebugapplication.presentation.view.compose

import android.content.res.Configuration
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
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import jp.co.yuji.mydebugapplication.presentation.view.theme.MyDebugApplicationTheme

/**
 * Jetpack Compose replacement for `res/layout/fragment_other_info.xml`.
 *
 * Mapping from XML:
 * - `ConstraintLayout` root -> `Column` (`fillMaxSize`)
 * - `RecyclerView` (`@+id/recyclerView`, `paddingLeft/Right=8dp`, `DividerItemDecoration.VERTICAL`) ->
 *   `LazyColumn` with `weight(1f)`, horizontal `contentPadding`, [CommonInfoListItem], and `HorizontalDivider`
 * - `AdView` (`@+id/adView`, bottom-centered, `layout_marginBottom=8dp`) -> [adContent] slot
 */
@Composable
fun OtherInfoScreen(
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
            contentPadding = PaddingValues(horizontal = 8.dp),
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

private val previewOtherItems = listOf(
    "System Properties",
    "Log",
    "Wi-Fi",
    "Exec Shell",
    "Pinning",
    "Network Info",
    "Activity Manager",
    "Alarm Manager",
    "Port",
    "Broadcast",
)

@Preview(name = "OtherInfoScreen - Light", showBackground = true)
@Composable
private fun OtherInfoScreenPreviewLight() {
    MyDebugApplicationTheme(darkTheme = false) {
        Surface(color = MaterialTheme.colorScheme.background) {
            OtherInfoScreen(
                items = previewOtherItems,
                onItemClick = {},
            )
        }
    }
}

@Preview(
    name = "OtherInfoScreen - Dark",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Composable
private fun OtherInfoScreenPreviewDark() {
    MyDebugApplicationTheme(darkTheme = true) {
        Surface(color = MaterialTheme.colorScheme.background) {
            OtherInfoScreen(
                items = previewOtherItems,
                onItemClick = {},
            )
        }
    }
}
