package jp.co.yuji.mydebugapplication.presentation.view.fragment.hard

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
import jp.co.yuji.mydebugapplication.presentation.view.compose.HardwareInfoScreen
import jp.co.yuji.mydebugapplication.presentation.view.fragment.BaseFragment
import jp.co.yuji.mydebugapplication.presentation.view.theme.MyDebugApplicationTheme

/**
 * Hardware Info Fragment.
 */
class HardwareInfoFragment : BaseFragment(0) {

    companion object {
        fun newInstance() : Fragment {
            return HardwareInfoFragment()
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        super.onCreateView(inflater, container, savedInstanceState)

        val items = getHardwareInfo()
        return ComposeView(requireContext()).apply {
            setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)
            setContent {
                MyDebugApplicationTheme {
                    HardwareInfoScreen(
                        items = items,
                        onItemClick = { position ->
                            val type = Type.find(position)
                            val fragment = when (type) {
                                Type.SENSOR -> SensorInfoFragment.newInstance()
                                Type.DISPLAY -> DisplayInfoFragment.newInstance()
                                Type.CAMERA -> CameraInfoFragment.newInstance()
                                Type.CPU -> CpuInfoFragment.newInstance()
                                Type.MEMORY -> MemoryInfoFragment.newInstance()
                                Type.BATTERY -> BatteryInfoFragment.newInstance()
                                Type.STORAGE -> StorageInfoFragment.newInstance()
                                Type.SOUND -> SoundInfoFragment.newInstance()
                                Type.TELEPHONE -> TelephoneInfoFragment.newInstance()
                                null -> SensorInfoFragment.newInstance()
                            }
                            activity?.supportFragmentManager?.beginTransaction()
                                ?.replace(R.id.container, fragment)
                                ?.addToBackStack(null)
                                ?.commit()
                            postLogEvent("hardware type: ${type?.title}")
                        },
                        adContent = { adModifier ->
                            AndroidView(
                                modifier = adModifier,
                                factory = { context ->
                                    AdView(context).also { bannerAdView ->
                                        loadBannerAd(
                                            bannerAdView,
                                            requireActivity(),
                                            getString(R.string.hardware_info_bottom_unit_id),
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
        return R.string.screen_name_hardware_info
    }

    private fun getHardwareInfo() : List<String> {
        val list = ArrayList<String>()

        for (type in Type.entries) {
            list.add(type.position, type.title)
        }

        return list
    }

    enum class Type(val title: String, val position: Int)  {
        SENSOR("Sensor", 0),
        DISPLAY("Display", 1),
        CAMERA("Camera", 2),
        CPU("CPU", 3),
        MEMORY("Memory", 4),
        BATTERY("Battery", 5),
        STORAGE("Storage", 6),
        SOUND("Sound", 7),
        TELEPHONE("Telephone", 8);

        companion object {
            fun find(position: Int): Type? {
                return entries.firstOrNull { it.position == position }
            }
        }
    }
}
