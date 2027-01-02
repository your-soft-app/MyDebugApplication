package jp.co.yuji.mydebugapplication.presentation.view.compose

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import jp.co.yuji.mydebugapplication.R
import jp.co.yuji.mydebugapplication.presentation.view.theme.MyDebugApplicationTheme

/**
 * Jetpack Compose replacement for `res/layout/fragment_adb_shell.xml`.
 *
 * Mapping from XML:
 * - `ConstraintLayout` root (`paddingLeft/Right=8dp`) -> `Box` with horizontal padding
 * - `TextView` (`@+id/adbShellText`) -> `Text`
 * - `EditText` (`@+id/adbShellEditText`, `minHeight=48dp`, `padding=8dp`, `background=@color/colorAccent`) ->
 *   `BasicTextField` with matching background, padding, minimum height, and readable ink/cursor
 * - `Button` (`@+id/adbShellExecuteButton`, right-aligned) -> `Button` aligned to `Alignment.End`
 * - `ScrollView` + selectable `TextView` (`@+id/adbShellResultText`) -> `SelectionContainer` + `verticalScroll`
 * - `ProgressBar` (`@+id/progressBar`, centered) -> `CircularProgressIndicator`
 */
@Composable
fun ExecShellScreen(
    command: String,
    onCommandChange: (String) -> Unit,
    resultText: String,
    isLoading: Boolean,
    onExecuteClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val focusManager = LocalFocusManager.current
    val keyboardController = LocalSoftwareKeyboardController.current

    Box(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 8.dp),
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            Text(
                text = stringResource(R.string.adb_shell_edit_text_message),
                color = MaterialTheme.colorScheme.onBackground,
                style = MaterialTheme.typography.bodyMedium,
            )

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp)
                    .background(MaterialTheme.colorScheme.secondary)
                    .padding(8.dp),
                contentAlignment = Alignment.CenterStart,
            ) {
                BasicTextField(
                    value = command,
                    onValueChange = onCommandChange,
                    modifier = Modifier.fillMaxWidth(),
                    textStyle = MaterialTheme.typography.bodyLarge.copy(color = Color.Black),
                    cursorBrush = SolidColor(Color.Black),
                    decorationBox = { innerTextField ->
                        if (command.isEmpty()) {
                            Text(
                                text = stringResource(R.string.adb_shell_edit_text_hint),
                                color = Color.Black.copy(alpha = 0.6f),
                                style = MaterialTheme.typography.bodyLarge,
                            )
                        }
                        innerTextField()
                    },
                )
            }

            Button(
                onClick = {
                    focusManager.clearFocus()
                    keyboardController?.hide()
                    onExecuteClick()
                },
                modifier = Modifier.align(Alignment.End),
            ) {
                Text(text = stringResource(R.string.adb_shell_execute_button_text))
            }

            SelectionContainer(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .verticalScroll(rememberScrollState()),
            ) {
                Text(
                    text = resultText,
                    color = MaterialTheme.colorScheme.onBackground,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.fillMaxWidth(),
                )
            }
        }

        if (isLoading) {
            CircularProgressIndicator(
                modifier = Modifier.align(Alignment.Center),
            )
        }
    }
}

private const val PREVIEW_SUPPORT_MESSAGE =
    "pm list features\n" +
        "pm list libraries\n" +
        "ls /system/usr\n" +
        "etc"

@Preview(name = "ExecShellScreen - Light", showBackground = true)
@Composable
private fun ExecShellScreenPreviewLight() {
    MyDebugApplicationTheme(darkTheme = false) {
        Surface(color = MaterialTheme.colorScheme.background) {
            ExecShellScreen(
                command = "",
                onCommandChange = {},
                resultText = PREVIEW_SUPPORT_MESSAGE,
                isLoading = false,
                onExecuteClick = {},
            )
        }
    }
}

@Preview(
    name = "ExecShellScreen - Dark (Loading)",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Composable
private fun ExecShellScreenPreviewDark() {
    MyDebugApplicationTheme(darkTheme = true) {
        Surface(color = MaterialTheme.colorScheme.background) {
            ExecShellScreen(
                command = "pm list features",
                onCommandChange = {},
                resultText = "feature:android.hardware.wifi\nfeature:android.hardware.camera",
                isLoading = true,
                onExecuteClick = {},
            )
        }
    }
}
