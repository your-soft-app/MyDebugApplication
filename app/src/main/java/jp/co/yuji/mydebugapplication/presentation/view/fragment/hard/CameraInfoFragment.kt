package jp.co.yuji.mydebugapplication.presentation.view.fragment.hard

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
import jp.co.yuji.mydebugapplication.presentation.presenter.hard.CameraInfoPresenter
import jp.co.yuji.mydebugapplication.presentation.view.compose.CommonKeyValueRow
import jp.co.yuji.mydebugapplication.presentation.view.compose.CommonProgressListScreen
import jp.co.yuji.mydebugapplication.presentation.view.fragment.BaseFragment
import jp.co.yuji.mydebugapplication.presentation.view.theme.MyDebugApplicationTheme

/**
 * Camera Info Fragment.
 */
class CameraInfoFragment : BaseFragment(0) {

    companion object {
        fun newInstance() : Fragment {
            return CameraInfoFragment()
        }
    }

    private val presenter = CameraInfoPresenter()
    private var cameraItems by mutableStateOf<List<CommonDto>>(emptyList())
    private var isLoading by mutableStateOf(true)

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        super.onCreateView(inflater, container, savedInstanceState)

        isLoading = true
        addCameraInfo()

        return ComposeView(requireContext()).apply {
            setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)
            setContent {
                MyDebugApplicationTheme {
                    CommonProgressListScreen(
                        items = cameraItems,
                        isLoading = isLoading,
                    ) { index, item ->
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

    override fun getTitle(): Int {
        return R.string.screen_name_camera_info
    }

    private fun addCameraInfo() {
        if (activity != null) {
            presenter.getCameraInfo(requireActivity(), object: CameraInfoPresenter.OnGetCameraInfoListener {
                override fun onGetCameraInfo(cameraList: List<CommonDto>) {
                    cameraItems = cameraList
                    isLoading = false
                }
            })
        } else {
            isLoading = false
        }
    }

}
