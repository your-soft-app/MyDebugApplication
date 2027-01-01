package jp.co.yuji.mydebugapplication.presentation.view.compose

import android.content.res.Configuration
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import jp.co.yuji.mydebugapplication.R
import jp.co.yuji.mydebugapplication.presentation.view.theme.MyDebugApplicationTheme

/**
 * Tabs migrated from `res/menu/my_navigation_items.xml`.
 */
enum class MainTab(
    @StringRes val labelRes: Int,
    @DrawableRes val iconRes: Int,
    val logEventName: String,
) {
    DEVICE_INFO(
        labelRes = R.string.title_device_info,
        iconRes = R.drawable.ic_list_black_24px,
        logEventName = "device info",
    ),
    APP_INFO(
        labelRes = R.string.title_app_info,
        iconRes = R.drawable.ic_apps_black_24px,
        logEventName = "app info",
    ),
    HARD_INFO(
        labelRes = R.string.title_hard_info,
        iconRes = R.drawable.ic_phone_android_black_24px,
        logEventName = "hard info",
    ),
    OTHER_INFO(
        labelRes = R.string.title_other_info,
        iconRes = R.drawable.ic_android_black_24px,
        logEventName = "other info",
    ),
}

/**
 * Jetpack Compose replacement for `res/layout/activity_main.xml`.
 *
 * Mapping from XML:
 * - `ConstraintLayout` root -> `Scaffold`
 * - `FrameLayout` (`@+id/container`, `fitsSystemWindows="true"`, `layout_marginTop="8dp"`) ->
 *   [content] slot with `Modifier.fillMaxSize().padding(innerPadding).padding(top = 8.dp)`
 * - `BottomNavigationView` (`@+id/bottom_nav`, `@menu/my_navigation_items`) -> `NavigationBar`
 */
@Composable
fun MainScreen(
    selectedTab: MainTab,
    onTabSelected: (MainTab) -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable (Modifier) -> Unit,
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        contentWindowInsets = WindowInsets.safeDrawing,
        bottomBar = {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.surface,
            ) {
                MainTab.entries.forEach { tab ->
                    val label = stringResource(tab.labelRes)
                    NavigationBarItem(
                        selected = tab == selectedTab,
                        onClick = { onTabSelected(tab) },
                        icon = {
                            Icon(
                                painter = painterResource(tab.iconRes),
                                contentDescription = label,
                            )
                        },
                        label = {
                            Text(text = label)
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = MaterialTheme.colorScheme.primary,
                            selectedTextColor = MaterialTheme.colorScheme.primary,
                            unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            indicatorColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.12f),
                        ),
                    )
                }
            }
        },
    ) { innerPadding ->
        content(
            Modifier
                .fillMaxSize()
                .padding(innerPadding)
//                .padding(top = 8.dp),
        )
    }
}

@Preview(name = "MainScreen - Light", showBackground = true)
@Composable
private fun MainScreenPreviewLight() {
    MyDebugApplicationTheme(darkTheme = false) {
        MainScreen(
            selectedTab = MainTab.DEVICE_INFO,
            onTabSelected = {},
        ) { contentModifier ->
            Box(
                modifier = contentModifier,
                contentAlignment = Alignment.Center,
            ) {
                Text(text = stringResource(R.string.screen_name_device_info))
            }
        }
    }
}

@Preview(
    name = "MainScreen - Dark",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Composable
private fun MainScreenPreviewDark() {
    MyDebugApplicationTheme(darkTheme = true) {
        MainScreen(
            selectedTab = MainTab.APP_INFO,
            onTabSelected = {},
        ) { contentModifier ->
            Box(
                modifier = contentModifier,
                contentAlignment = Alignment.Center,
            ) {
                Text(text = stringResource(R.string.screen_name_application_info))
            }
        }
    }
}
