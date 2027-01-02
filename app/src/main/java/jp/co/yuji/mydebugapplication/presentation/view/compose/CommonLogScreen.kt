package jp.co.yuji.mydebugapplication.presentation.view.compose

import android.content.res.Configuration
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import jp.co.yuji.mydebugapplication.R
import jp.co.yuji.mydebugapplication.presentation.view.theme.MyDebugApplicationTheme

/**
 * Jetpack Compose replacement for `res/layout/fragment_common_log.xml`.
 *
 * Mapping from XML:
 * - `ConstraintLayout` root -> `Box` (`fillMaxSize`)
 * - `ScrollView` (`layout_marginStart=@dimen/activity_horizontal_margin`) + selectable `TextView`
 *   (`@+id/logText`) -> `SelectionContainer` with `verticalScroll` and start padding
 */
@Composable
fun CommonLogScreen(
    text: String,
    modifier: Modifier = Modifier,
) {
    Box(modifier = modifier.fillMaxSize()) {
        SelectionContainer(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(start = dimensionResource(R.dimen.activity_horizontal_margin)),
        ) {
            Text(
                text = text,
                color = MaterialTheme.colorScheme.onBackground,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.fillMaxWidth(),
            )
        }
    }
}

@Preview(name = "CommonLogScreen - Light", showBackground = true)
@Composable
private fun CommonLogScreenPreviewLight() {
    MyDebugApplicationTheme(darkTheme = false) {
        Surface(color = MaterialTheme.colorScheme.background) {
            CommonLogScreen(text = stringResource(R.string.default_log_text))
        }
    }
}

@Preview(
    name = "CommonLogScreen - Dark",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Composable
private fun CommonLogScreenPreviewDark() {
    MyDebugApplicationTheme(darkTheme = true) {
        Surface(color = MaterialTheme.colorScheme.background) {
            CommonLogScreen(
                text = "processor\t: 0\nmodel name\t: ARMv8\nMemTotal:\t8192000 kB",
            )
        }
    }
}
