package jp.co.yuji.mydebugapplication.presentation.view.compose

import android.content.res.Configuration
import androidx.compose.foundation.layout.Column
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
import androidx.compose.ui.tooling.preview.Preview
import jp.co.yuji.mydebugapplication.R
import jp.co.yuji.mydebugapplication.presentation.view.theme.MyDebugApplicationTheme

/**
 * Jetpack Compose replacement for `res/layout/fragment_sensor_detail.xml`.
 *
 * Mapping from XML:
 * - `ConstraintLayout` root -> `Column` (`fillMaxSize`, start padding `@dimen/activity_horizontal_margin`)
 * - Selectable `TextView`s (`@+id/sensorText`, `@+id/accuracyChangedText`) -> `SelectionContainer` + `Text`
 * - Scrollable selectable `TextView` (`@+id/sensorChangeText`) -> `SelectionContainer` with `verticalScroll`
 */
@Composable
fun SensorDetailScreen(
    sensorText: String,
    accuracyChangedText: String,
    sensorChangeText: String,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(start = dimensionResource(R.dimen.activity_horizontal_margin)),
    ) {
        SelectionContainer {
            Column(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = sensorText,
                    color = MaterialTheme.colorScheme.onBackground,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.fillMaxWidth(),
                )
                Text(
                    text = accuracyChangedText,
                    color = MaterialTheme.colorScheme.onBackground,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.fillMaxWidth(),
                )
            }
        }

        SelectionContainer(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .verticalScroll(rememberScrollState()),
        ) {
            Text(
                text = sensorChangeText,
                color = MaterialTheme.colorScheme.onBackground,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.fillMaxWidth(),
            )
        }
    }
}

private const val PREVIEW_SENSOR_TEXT =
    "name : Accelerometer\n" +
        "vendor : Google\n" +
        "version : 1\n" +
        "maximumRange : 78.4\n"

private const val PREVIEW_ACCURACY_TEXT = "type : 1\naccuracy : 3"

private const val PREVIEW_CHANGE_TEXT =
    "values.size : 3\n" +
        "values[0] : 0.12\n" +
        "values[1] : 9.81\n" +
        "values[2] : 0.04\n"

@Preview(name = "SensorDetailScreen - Light", showBackground = true)
@Composable
private fun SensorDetailScreenPreviewLight() {
    MyDebugApplicationTheme(darkTheme = false) {
        Surface(color = MaterialTheme.colorScheme.background) {
            SensorDetailScreen(
                sensorText = PREVIEW_SENSOR_TEXT,
                accuracyChangedText = PREVIEW_ACCURACY_TEXT,
                sensorChangeText = PREVIEW_CHANGE_TEXT,
            )
        }
    }
}

@Preview(
    name = "SensorDetailScreen - Dark",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Composable
private fun SensorDetailScreenPreviewDark() {
    MyDebugApplicationTheme(darkTheme = true) {
        Surface(color = MaterialTheme.colorScheme.background) {
            SensorDetailScreen(
                sensorText = PREVIEW_SENSOR_TEXT,
                accuracyChangedText = PREVIEW_ACCURACY_TEXT,
                sensorChangeText = PREVIEW_CHANGE_TEXT,
            )
        }
    }
}
