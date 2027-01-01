package jp.co.yuji.mydebugapplication.presentation.view.fragment.app

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.compose.ui.viewinterop.AndroidView
import androidx.fragment.app.Fragment
import com.google.android.libraries.ads.mobile.sdk.banner.AdView
import jp.co.yuji.mydebugapplication.R
import jp.co.yuji.mydebugapplication.presentation.view.compose.ApplicationInfoScreen
import jp.co.yuji.mydebugapplication.presentation.view.fragment.BaseFragment
import jp.co.yuji.mydebugapplication.presentation.view.theme.MyDebugApplicationTheme

/**
 * Application Info Fragment.
 */
class ApplicationInfoFragment : BaseFragment(0) {

    companion object {
        fun newInstance() : Fragment {
            return ApplicationInfoFragment()
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        super.onCreateView(inflater, container, savedInstanceState)

        val items = getApplicationInfo()
        return ComposeView(requireContext()).apply {
            setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)
            setContent {
                MyDebugApplicationTheme {
                    ApplicationInfoScreen(
                        items = items,
                        onItemClick = { position ->
                            val fragment = ApplicationListFragment.newInstance(position)
                            activity?.supportFragmentManager?.beginTransaction()
                                ?.replace(R.id.container, fragment)
                                ?.addToBackStack(null)
                                ?.commit()
                            postLogEvent("action type: $position")
                        },
                        adContent = { adModifier ->
                            AndroidView(
                                modifier = adModifier,
                                factory = { context ->
                                    AdView(context).also { bannerAdView ->
                                        loadBannerAd(
                                            bannerAdView,
                                            requireActivity(),
                                            getString(R.string.app_info_bottom_unit_id),
                                        )
                                    }
                                },
                                onRelease = { bannerAdView ->
                                    bannerAdView.destroy()
                                    if (adView === bannerAdView) {
                                        adView = null
                                    }
                                },
                            )
                        },
                    )
                }
            }
        }
    }

    override fun getTitle(): Int {
        return R.string.screen_name_application_info
    }

    private fun getApplicationInfo() : List<String> {
        val list = ArrayList<String>()

        for (type in ActionType.entries) {
            list.add(type.position, type.title)
        }

        return list
    }

    enum class ActionType(val title: String, val position: Int)  {
        INSTALLED("Installed App", 0),
        LAUNCHER("Launcher App", 1),
        HOME("Home App", 2),
        SETTING("Setting App", 3),
        ALARM("Alarm App", 4),
        TIMER("Timer App", 5),
        CALENDAR("Calendar App", 6),
        CAMERA("Camera App", 7),
        CONTACT("Contact App", 8),
        MAIL("Mail App", 9),
        FILE("File App", 10),
        TAXI("Taxi app", 11),
        MAP("Map App", 12),
        MEDIA_SEARCH("Media Search App", 13),
        NOTE("Note App", 14),
        DIAL("Dial App", 15),
        MESSAGE("Message App", 16),
        BROWSER("Browser App", 17);

        companion object {
            fun find(position: Int): ActionType? {
                return entries.firstOrNull { it.position == position }
            }
        }
    }

}
