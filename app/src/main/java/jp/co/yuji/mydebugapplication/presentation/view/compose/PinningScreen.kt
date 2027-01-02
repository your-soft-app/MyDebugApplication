package jp.co.yuji.mydebugapplication.presentation.view.compose

import android.content.res.Configuration
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import jp.co.yuji.mydebugapplication.R
import jp.co.yuji.mydebugapplication.presentation.view.theme.MyDebugApplicationTheme

@Composable
fun PinningScreen(
    onStartPinningClick: () -> Unit,
    onStopPinningClick: () -> Unit,
    onStartPinningActivityClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.End,
    ) {
        Spacer(Modifier.padding(vertical = 8.dp))
        Button(onClick = onStartPinningClick) {
            Text(stringResource(R.string.start_pinning))
        }
        Spacer(Modifier.padding(vertical = 8.dp))
        Button(onClick = onStopPinningClick) {
            Text(stringResource(R.string.stop_pinning))
        }
        Spacer(Modifier.padding(vertical = 8.dp))
        Button(onClick = onStartPinningActivityClick) {
            Text(stringResource(R.string.start_pinning_activity))
        }
    }
}

@Preview(name = "PinningScreen - Light", showBackground = true)
@Composable
private fun PinningScreenPreviewLight() {
    MyDebugApplicationTheme(darkTheme = false) {
        Surface(color = MaterialTheme.colorScheme.background) {
            PinningScreen(
                onStartPinningClick = {},
                onStopPinningClick = {},
                onStartPinningActivityClick = {},
            )
        }
    }
}

@Preview(
    name = "PinningScreen - Dark",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Composable
private fun PinningScreenPreviewDark() {
    MyDebugApplicationTheme(darkTheme = true) {
        Surface(color = MaterialTheme.colorScheme.background) {
            PinningScreen(
                onStartPinningClick = {},
                onStopPinningClick = {},
                onStartPinningActivityClick = {},
            )
        }
    }
}