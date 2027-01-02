package jp.co.yuji.mydebugapplication.presentation.view.fragment.other

import android.content.IntentFilter
import android.net.ConnectivityManager
import android.net.NetworkInfo
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.fragment.app.Fragment
import jp.co.yuji.mydebugapplication.R
import jp.co.yuji.mydebugapplication.domain.model.CommonDto
import jp.co.yuji.mydebugapplication.presentation.view.compose.CommonKeyValueRow
import jp.co.yuji.mydebugapplication.presentation.view.compose.CommonListScreen
import jp.co.yuji.mydebugapplication.presentation.view.fragment.BaseFragment
import jp.co.yuji.mydebugapplication.presentation.view.receiver.ConnectivityReceiver
import jp.co.yuji.mydebugapplication.presentation.view.theme.MyDebugApplicationTheme

/**
 * Network Info Fragment
 */
class NetworkInfoFragment : BaseFragment(0) {

    companion object {
        fun newInstance(): Fragment {
            return NetworkInfoFragment()
        }
    }

    private var networkItems by mutableStateOf<List<CommonDto>>(emptyList())

    private val receiver = ConnectivityReceiver(object : ConnectivityReceiver.OnConnectivityListener {
        override fun onConnectivityReceive(networkInfo: NetworkInfo?) {
            updateView(networkInfo)
        }
    })

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        super.onCreateView(inflater, container, savedInstanceState)
        return ComposeView(requireContext()).apply {
            setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)
            setContent {
                MyDebugApplicationTheme {
                    CommonListScreen(items = networkItems) { index, item ->
                        CommonKeyValueRow(
                            index = index,
                            title = item.title,
                            value = item.value,
                            selectable = true,
                        )
                    }
                }
            }
        }
    }

    override fun onResume() {
        super.onResume()
        activity?.registerReceiver(receiver, IntentFilter(ConnectivityManager.CONNECTIVITY_ACTION))
    }

    override fun onPause() {
        super.onPause()
        activity?.unregisterReceiver(receiver)
    }

    override fun getTitle(): Int {
        return R.string.screen_name_network_info
    }

    private fun updateView(networkInfo: NetworkInfo?) {
        val list = ArrayList<CommonDto>()

        if (networkInfo != null) {
            list.add(CommonDto("state", networkInfo.state?.toString().orEmpty()))
            list.add(CommonDto("detailedState", networkInfo.detailedState.toString().orEmpty()))
            list.add(CommonDto("reason", networkInfo.reason?.toString().orEmpty()))
            list.add(CommonDto("extraInfo", networkInfo.extraInfo?.toString().orEmpty()))
            list.add(CommonDto("type", networkInfo.type.toString()))
            list.add(CommonDto("typeName", networkInfo.typeName?.toString().orEmpty()))
            list.add(CommonDto("subtype", networkInfo.subtype.toString()))
            list.add(CommonDto("subtypeName", networkInfo.subtypeName?.toString().orEmpty()))
        } else {
            list.add(CommonDto("networkInfo", "none"))
        }

        networkItems = list
    }
}