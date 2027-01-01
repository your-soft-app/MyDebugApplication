package jp.co.yuji.mydebugapplication.presentation.view.activity

import android.os.Bundle
import android.view.View
import androidx.activity.compose.setContent
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.viewinterop.AndroidView
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentContainerView
import androidx.fragment.app.FragmentManager
import com.google.android.libraries.ads.mobile.sdk.MobileAds
import com.google.android.libraries.ads.mobile.sdk.initialization.InitializationConfig
import jp.co.yuji.mydebugapplication.R
import jp.co.yuji.mydebugapplication.presentation.view.compose.MainScreen
import jp.co.yuji.mydebugapplication.presentation.view.compose.MainTab
import jp.co.yuji.mydebugapplication.presentation.view.fragment.app.ApplicationInfoFragment
import jp.co.yuji.mydebugapplication.presentation.view.fragment.device.DeviceInfoFragment
import jp.co.yuji.mydebugapplication.presentation.view.fragment.hard.HardwareInfoFragment
import jp.co.yuji.mydebugapplication.presentation.view.fragment.other.OtherInfoFragment
import jp.co.yuji.mydebugapplication.presentation.view.theme.MyDebugApplicationTheme
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

/**
 * Main Activity.
 */
class MainActivity : BaseActivity(), AdvertisableActivity {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MyDebugApplicationTheme {
                var selectedTab by rememberSaveable { mutableStateOf(MainTab.DEVICE_INFO) }

                MainScreen(
                    selectedTab = selectedTab,
                    onTabSelected = { tab ->
                        selectedTab = tab
                        showFragment(tab, logEvent = true)
                    },
                ) { contentModifier ->
                    AndroidView(
                        modifier = contentModifier,
                        factory = { context ->
                            FragmentContainerView(context).apply {
                                id = R.id.container
                                addOnAttachStateChangeListener(
                                    object : View.OnAttachStateChangeListener {
                                        override fun onViewAttachedToWindow(view: View) {
                                            view.removeOnAttachStateChangeListener(this)
                                            if (supportFragmentManager.findFragmentById(R.id.container) == null) {
                                                showFragment(selectedTab, logEvent = false)
                                            }
                                        }

                                        override fun onViewDetachedFromWindow(view: View) = Unit
                                    },
                                )
                            }
                        },
                    )
                }
            }
        }

        val backgroundScope = CoroutineScope(Dispatchers.IO)
        backgroundScope.launch {
            // Initialize GMA Next-Gen SDK on a background thread.
            MobileAds.initialize(
                this@MainActivity,
                // for test
                // Sample Ad Manager app ID: ca-app-pub-3940256099942544~3347511713
//                InitializationConfig.Builder("ca-app-pub-3940256099942544~3347511713").build()

                // for production
                InitializationConfig.Builder(getString(R.string.app_id)).build()
            ) {
                // Adapter initialization is complete.
            }
            // SDK initialization is complete. If you don't want to wait for bidding adapters to finish
            // initializing, start loading ads now.
        }
    }

    private fun showFragment(tab: MainTab, logEvent: Boolean) {
        if (logEvent) {
            supportFragmentManager.popBackStack(null, FragmentManager.POP_BACK_STACK_INCLUSIVE)
        }
        val fragment: Fragment = when (tab) {
            MainTab.DEVICE_INFO -> DeviceInfoFragment.newInstance()
            MainTab.APP_INFO -> ApplicationInfoFragment.newInstance()
            MainTab.HARD_INFO -> HardwareInfoFragment.newInstance()
            MainTab.OTHER_INFO -> OtherInfoFragment.newInstance()
        }
        supportFragmentManager.beginTransaction()
            .replace(R.id.container, fragment)
            .commit()
        if (logEvent) {
            postLogEvent(tab.logEventName)
        }
    }
}
