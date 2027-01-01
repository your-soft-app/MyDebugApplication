package jp.co.yuji.mydebugapplication.presentation.view.compose

import android.content.res.Configuration
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import jp.co.yuji.mydebugapplication.R
import jp.co.yuji.mydebugapplication.presentation.view.theme.MyDebugApplicationTheme

/**
 * Jetpack Compose replacement for `res/layout/activity_about.xml`.
 *
 * Mapping from XML:
 * - `ConstraintLayout` root -> `Scaffold` (`contentWindowInsets = WindowInsets.safeDrawing`)
 * - `FrameLayout` (`@+id/container`, `fitsSystemWindows="true"`) ->
 *   [content] slot with `Modifier.fillMaxSize().padding(innerPadding)`
 */
@Composable
fun AboutScreen(
    modifier: Modifier = Modifier,
    content: @Composable (Modifier) -> Unit,
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        contentWindowInsets = WindowInsets.safeDrawing,
    ) { innerPadding ->
        content(
            Modifier
                .fillMaxSize()
                .padding(innerPadding),
        )
    }
}

@Preview(name = "AboutScreen - Light", showBackground = true)
@Composable
private fun AboutScreenPreviewLight() {
    MyDebugApplicationTheme(darkTheme = false) {
        AboutScreen { contentModifier ->
            Box(
                modifier = contentModifier,
                contentAlignment = Alignment.Center,
            ) {
                Text(text = stringResource(R.string.screen_name_about))
            }
        }
    }
}

@Preview(
    name = "AboutScreen - Dark",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Composable
private fun AboutScreenPreviewDark() {
    MyDebugApplicationTheme(darkTheme = true) {
        AboutScreen { contentModifier ->
            Box(
                modifier = contentModifier,
                contentAlignment = Alignment.Center,
            ) {
                Text(text = stringResource(R.string.screen_name_about))
            }
        }
    }
}
