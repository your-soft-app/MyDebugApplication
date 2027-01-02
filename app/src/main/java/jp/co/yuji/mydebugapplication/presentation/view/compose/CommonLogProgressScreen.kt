package jp.co.yuji.mydebugapplication.presentation.view.compose

import android.content.res.Configuration
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import jp.co.yuji.mydebugapplication.presentation.view.theme.MyDebugApplicationTheme

/**
 * Jetpack Compose replacement for `res/layout/fragment_common_log_progress.xml`.
 *
 * Mapping from XML:
 * - `ConstraintLayout` root -> `Box` (`fillMaxSize`)
 * - `ScrollView` + selectable `TextView` (`@+id/logText`) -> [CommonLogScreen]
 * - `ProgressBar` (`@+id/progressBar`, centered) -> `CircularProgressIndicator`
 */
@Composable
fun CommonLogProgressScreen(
    text: String,
    isLoading: Boolean,
    modifier: Modifier = Modifier,
) {
    Box(modifier = modifier.fillMaxSize()) {
        CommonLogScreen(text = text)

        if (isLoading) {
            CircularProgressIndicator(
                modifier = Modifier.align(Alignment.Center),
            )
        }
    }
}

@Preview(name = "CommonLogProgressScreen - Light", showBackground = true)
@Composable
private fun CommonLogProgressScreenPreviewLight() {
    MyDebugApplicationTheme(darkTheme = false) {
        Surface(color = MaterialTheme.colorScheme.background) {
            CommonLogProgressScreen(
                text = "[ro.build.version.release]: [15]\n[ro.product.model]: [Pixel 9]",
                isLoading = false,
            )
        }
    }
}

@Preview(
    name = "CommonLogProgressScreen - Dark (Loading)",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Composable
private fun CommonLogProgressScreenPreviewDark() {
    MyDebugApplicationTheme(darkTheme = true) {
        Surface(color = MaterialTheme.colorScheme.background) {
            CommonLogProgressScreen(
                text = "",
                isLoading = true,
            )
        }
    }
}
