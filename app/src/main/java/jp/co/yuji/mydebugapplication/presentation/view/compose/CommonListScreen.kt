package jp.co.yuji.mydebugapplication.presentation.view.compose

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import jp.co.yuji.mydebugapplication.R
import jp.co.yuji.mydebugapplication.domain.model.CommonDto
import jp.co.yuji.mydebugapplication.presentation.view.theme.MyDebugApplicationTheme

/**
 * Jetpack Compose replacement for `res/layout/fragment_common.xml`.
 *
 * Mapping from XML:
 * - `ConstraintLayout` root -> `Box` (`fillMaxSize`)
 * - `RecyclerView` (`@+id/recyclerView`, `paddingLeft/Right=8dp`) -> `LazyColumn` with
 *   horizontal `contentPadding` of `8.dp` and optional `HorizontalDivider`
 * - `TextView` (`@+id/emptyView`, centered) -> centered `Text` shown when [items] is empty
 *   and [emptyText] is non-null
 */
@Composable
fun <T> CommonListScreen(
    items: List<T>,
    modifier: Modifier = Modifier,
    showDividers: Boolean = false,
    emptyText: String? = null,
    itemContent: @Composable (index: Int, item: T) -> Unit,
) {
    Box(modifier = modifier.fillMaxSize()) {
        if (items.isEmpty() && emptyText != null) {
            Text(
                text = emptyText,
                color = MaterialTheme.colorScheme.onBackground,
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .align(Alignment.Center)
                    .padding(horizontal = 16.dp),
            )
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 8.dp),
            ) {
                itemsIndexed(items) { index, item ->
                    itemContent(index, item)
                    if (showDividers) {
                        HorizontalDivider(
                            color = MaterialTheme.colorScheme.outlineVariant,
                        )
                    }
                }
            }
        }
    }
}

/**
 * Reusable Compose row for key-value item layouts:
 * - `adapter_common_item.xml` (`titleWeight = 0.5f`, `selectable = true`)
 * - `adapter_wifi_info_detail_item.xml` (`titleWeight = 0.4f`, `selectable = true`)
 * - `adapter_sound_info_item.xml` (`titleWeight = 0.8f`, `centerValue = true`, `verticalTextPadding = 8.dp`)
 * - `adapter_sensor_info_item.xml` (`titleWeight = 0.85f`, `centerValue = true`, `verticalTextPadding = 8.dp`, `onClick`)
 */
@Composable
fun CommonKeyValueRow(
    index: Int,
    title: String,
    value: String,
    modifier: Modifier = Modifier,
    titleWeight: Float = 0.5f,
    selectable: Boolean = false,
    centerValue: Boolean = false,
    verticalTextPadding: Dp = 0.dp,
    onClick: (() -> Unit)? = null,
) {
    val backgroundColor = if (index % 2 == 0) {
        colorResource(R.color.recycler_view_back)
    } else {
        Color.Transparent
    }
    val rowModifier = modifier
        .fillMaxWidth()
        .background(backgroundColor)
        .let { if (onClick != null) it.clickable(onClick = onClick) else it }
        .padding(4.dp)

    val rowContent: @Composable () -> Unit = {
        Row(
            modifier = rowModifier,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = title,
                color = MaterialTheme.colorScheme.onSurface,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier
                    .weight(titleWeight)
                    .padding(vertical = verticalTextPadding),
            )
            Text(
                text = value,
                color = MaterialTheme.colorScheme.onSurface,
                style = MaterialTheme.typography.bodyMedium,
                textAlign = if (centerValue) TextAlign.Center else TextAlign.Start,
                modifier = Modifier.weight(1f - titleWeight),
            )
        }
    }

    if (selectable) {
        SelectionContainer { rowContent() }
    } else {
        rowContent()
    }
}

/**
 * Reusable Compose equivalent of `res/layout/adapter_common_detail_item.xml`.
 */
@Composable
fun CommonDetailRow(
    index: Int,
    title: String,
    value: String,
    modifier: Modifier = Modifier,
) {
    val backgroundColor = if (index % 2 == 0) {
        colorResource(R.color.recycler_view_back)
    } else {
        Color.Transparent
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = 52.dp)
            .background(backgroundColor)
            .padding(4.dp),
    ) {
        Text(
            text = title,
            color = MaterialTheme.colorScheme.onSurface,
            style = MaterialTheme.typography.bodyMedium,
        )
        Text(
            text = value,
            color = MaterialTheme.colorScheme.onSurface,
            style = MaterialTheme.typography.bodyMedium,
        )
    }
}

private val previewCommonItems = listOf(
    CommonDto("Android", "15"),
    CommonDto("API Level", "35"),
    CommonDto("Device", "pixel"),
    CommonDto("Model", "Pixel 9"),
)

@Preview(name = "CommonListScreen - Light", showBackground = true)
@Composable
private fun CommonListScreenPreviewLight() {
    MyDebugApplicationTheme(darkTheme = false) {
        Surface(color = MaterialTheme.colorScheme.background) {
            CommonListScreen(items = previewCommonItems) { index, item ->
                CommonKeyValueRow(
                    index = index,
                    title = item.title,
                    value = item.value,
                    selectable = true,
                )
            }
        }
    }
}

@Preview(
    name = "CommonListScreen - Dark",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Composable
private fun CommonListScreenPreviewDark() {
    MyDebugApplicationTheme(darkTheme = true) {
        Surface(color = MaterialTheme.colorScheme.background) {
            CommonListScreen(
                items = previewCommonItems,
                showDividers = true,
            ) { index, item ->
                CommonDetailRow(
                    index = index,
                    title = item.title,
                    value = item.value,
                )
            }
        }
    }
}

@Preview(name = "CommonListScreen - Empty", showBackground = true)
@Composable
private fun CommonListScreenPreviewEmpty() {
    MyDebugApplicationTheme(darkTheme = false) {
        Surface(color = MaterialTheme.colorScheme.background) {
            CommonListScreen(
                items = emptyList<CommonDto>(),
                emptyText = "No next alarm.",
            ) { _, _ -> }
        }
    }
}
