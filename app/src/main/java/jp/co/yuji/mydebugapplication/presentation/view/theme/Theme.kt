package jp.co.yuji.mydebugapplication.presentation.view.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.colorResource
import jp.co.yuji.mydebugapplication.R

/**
 * Minimal Material 3 theme mapped from the existing XML colors in `res/values/colors.xml`.
 * Legacy XML themes in `res/values/styles.xml` remain intact for View-based screens and the ActionBar.
 */
@Composable
fun MyDebugApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val primary = colorResource(R.color.colorPrimary)
    val primaryContainer = colorResource(R.color.colorPrimaryDark)
    val secondary = colorResource(R.color.colorAccent)

    val colorScheme = if (darkTheme) {
        darkColorScheme(
            primary = primary,
            primaryContainer = primaryContainer,
            secondary = secondary,
        )
    } else {
        lightColorScheme(
            primary = primary,
            primaryContainer = primaryContainer,
            secondary = secondary,
        )
    }

    MaterialTheme(
        colorScheme = colorScheme,
        content = content,
    )
}
