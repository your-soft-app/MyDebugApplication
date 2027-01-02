package jp.co.yuji.mydebugapplication.presentation.view.fragment.other

import android.content.Context
import android.net.wifi.ScanResult
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.fragment.app.Fragment
import jp.co.yuji.mydebugapplication.R
import jp.co.yuji.mydebugapplication.domain.model.CommonDto
import jp.co.yuji.mydebugapplication.presentation.presenter.other.WiFiInfoDetailPresenter
import jp.co.yuji.mydebugapplication.presentation.view.compose.CommonKeyValueRow
import jp.co.yuji.mydebugapplication.presentation.view.compose.CommonListScreen
import jp.co.yuji.mydebugapplication.presentation.view.fragment.BaseFragment
import jp.co.yuji.mydebugapplication.presentation.view.theme.MyDebugApplicationTheme

/**
 * WiFi Info Detail Fragment.
 */
class WiFiInfoDetailFragment : BaseFragment(0) {

    companion object {

        const val ARG_KEY = "arg_key"

        fun newInstance(scanResult : ScanResult) : Fragment {
            val fragment = WiFiInfoDetailFragment()
            val bundle = Bundle()
            bundle.putParcelable(ARG_KEY, scanResult)
            fragment.arguments = bundle
            return fragment
        }
    }

    private val presenter = WiFiInfoDetailPresenter()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        super.onCreateView(inflater, container, savedInstanceState)
        val scanResult = arguments?.getParcelable<ScanResult>(ARG_KEY)
        val items = if (activity != null && scanResult != null) {
            getWiFiInfoDetail(requireActivity(), scanResult)
        } else {
            emptyList()
        }

        return ComposeView(requireContext()).apply {
            setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)
            setContent {
                MyDebugApplicationTheme {
                    CommonListScreen(
                        items = items,
                        showDividers = true,
                    ) { index, item ->
                        CommonKeyValueRow(
                            index = index,
                            title = item.title,
                            value = item.value,
                            titleWeight = 0.4f,
                            selectable = true,
                        )
                    }
                }
            }
        }
    }

    override fun getTitle(): Int {
        return R.string.screen_name_wifi_info_detail
    }

    private fun getWiFiInfoDetail(context: Context, scanResult: ScanResult): List<CommonDto> {
        return presenter.getWiFiInfoDetail(context, scanResult)
    }

}