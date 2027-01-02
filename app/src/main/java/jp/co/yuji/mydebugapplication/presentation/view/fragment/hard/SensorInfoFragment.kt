package jp.co.yuji.mydebugapplication.presentation.view.fragment.hard

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorManager
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.compose.ui.unit.dp
import androidx.fragment.app.Fragment
import jp.co.yuji.mydebugapplication.R
import jp.co.yuji.mydebugapplication.presentation.view.compose.CommonKeyValueRow
import jp.co.yuji.mydebugapplication.presentation.view.compose.CommonListScreen
import jp.co.yuji.mydebugapplication.presentation.view.fragment.BaseFragment
import jp.co.yuji.mydebugapplication.presentation.view.theme.MyDebugApplicationTheme

/**
 * Sensor Info Fragment.
 */
class SensorInfoFragment : BaseFragment(0) {

    companion object {
        fun newInstance() : Fragment {
            return SensorInfoFragment()
        }
    }

    private var sensorManager: SensorManager? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        super.onCreateView(inflater, container, savedInstanceState)
        sensorManager = activity?.getSystemService(Context.SENSOR_SERVICE) as SensorManager
        val items = if (activity != null) getSensorInfo() else emptyList()

        return ComposeView(requireContext()).apply {
            setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)
            setContent {
                MyDebugApplicationTheme {
                    CommonListScreen(
                        items = items,
                        showDividers = true,
                    ) { index, sensor ->
                        CommonKeyValueRow(
                            index = index,
                            title = sensor.name,
                            value = sensor.type.toString(),
                            titleWeight = 0.85f,
                            centerValue = true,
                            verticalTextPadding = 8.dp,
                            onClick = {
                                val fragment = SensorDetailFragment.newInstance(sensor.type)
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
        return R.string.screen_name_sensor_info
    }

    private fun getSensorInfo() : List<Sensor> {
        val list = sensorManager?.getSensorList(Sensor.TYPE_ALL)
        if (list != null) {
            return list
        }
        return ArrayList()
    }
}