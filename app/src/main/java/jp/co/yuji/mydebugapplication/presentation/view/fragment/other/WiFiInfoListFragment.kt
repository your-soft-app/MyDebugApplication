package jp.co.yuji.mydebugapplication.presentation.view.fragment.other

import android.Manifest
import android.content.pm.PackageManager
import android.net.wifi.ScanResult
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import jp.co.yuji.mydebugapplication.R
import jp.co.yuji.mydebugapplication.presentation.presenter.other.WiFiInfoListPresenter
import jp.co.yuji.mydebugapplication.presentation.view.compose.CommonProgressListScreen
import jp.co.yuji.mydebugapplication.presentation.view.compose.WiFiInfoListItemRow
import jp.co.yuji.mydebugapplication.presentation.view.fragment.BaseFragment
import jp.co.yuji.mydebugapplication.presentation.view.theme.MyDebugApplicationTheme

/**
 * WiFi Info List Fragment.
 */
class WiFiInfoListFragment : BaseFragment(0) {

    companion object {
        const val PERMISSIONS_REQUEST_CODE_ACCESS_COARSE_LOCATION = 0
        fun newInstance() : Fragment {
            return WiFiInfoListFragment()
        }
    }

    private val presenter = WiFiInfoListPresenter()
    private var wifiItems by mutableStateOf<List<ScanResult>>(emptyList())
    private var isLoading by mutableStateOf(true)
    private var emptyText by mutableStateOf<String?>(null)

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        super.onCreateView(inflater, container, savedInstanceState)

        isLoading = true
        if (ContextCompat.checkSelfPermission(requireActivity(),
                Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED
            && ContextCompat.checkSelfPermission(requireActivity(),
                Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED
            && ContextCompat.checkSelfPermission(requireActivity(),
                Manifest.permission.CHANGE_WIFI_STATE) != PackageManager.PERMISSION_GRANTED) {
            addWiFiList()
        } else {
            val permissions: Array<String> = arrayOf(
                Manifest.permission.ACCESS_COARSE_LOCATION,
                Manifest.permission.ACCESS_FINE_LOCATION,
                Manifest.permission.CHANGE_WIFI_STATE)
            requestPermissions(
                permissions,
                PERMISSIONS_REQUEST_CODE_ACCESS_COARSE_LOCATION)
        }

        return ComposeView(requireContext()).apply {
            setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)
            setContent {
                MyDebugApplicationTheme {
                    CommonProgressListScreen(
                        items = wifiItems,
                        isLoading = isLoading,
                        showDividers = true,
                        emptyText = emptyText,
                    ) { _, scanResult ->
                        WiFiInfoListItemRow(
                            ssid = scanResult.SSID.orEmpty(),
                            bssid = scanResult.BSSID.orEmpty(),
                            capabilities = scanResult.capabilities.orEmpty(),
                            frequency = scanResult.frequency,
                            level = scanResult.level,
                            onClick = {
                                val fragment = WiFiInfoDetailFragment.newInstance(scanResult)
                                activity?.supportFragmentManager?.beginTransaction()
                                    ?.replace(R.id.container, fragment)
                                    ?.addToBackStack(null)
                                    ?.commit()
                            },
                        )
                    }
                }
            }
        }
    }

    override fun getTitle(): Int {
        return R.string.screen_name_wifi_info_list
    }

    @Deprecated("Deprecated in Java")
    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<String>, grantResults: IntArray) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)

        if (requestCode == PERMISSIONS_REQUEST_CODE_ACCESS_COARSE_LOCATION
                && grantResults.isNotEmpty()
                && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            addWiFiList()
        } else {
            isLoading = false
        }
    }

    private fun addWiFiList() {
        presenter.getWiFiInfoList(requireActivity(), object: WiFiInfoListPresenter.OnGetWiFiInfoListListener {
            override fun onGetWiFiInfoList(wifiInfoList: List<ScanResult>) {
                if (wifiInfoList.isEmpty()) {
                    emptyText = getString(R.string.wifi_info_no_results_text)
                } else {
                    wifiItems = wifiInfoList
                    emptyText = null
                }
                isLoading = false
            }
        })
    }

}
