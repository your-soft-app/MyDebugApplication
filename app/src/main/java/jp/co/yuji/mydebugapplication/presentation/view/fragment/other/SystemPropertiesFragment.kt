package jp.co.yuji.mydebugapplication.presentation.view.fragment.other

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
import jp.co.yuji.mydebugapplication.presentation.presenter.other.SystemPropertiesPresenter
import jp.co.yuji.mydebugapplication.presentation.view.compose.CommonLogProgressScreen
import jp.co.yuji.mydebugapplication.presentation.view.fragment.BaseFragment
import jp.co.yuji.mydebugapplication.presentation.view.theme.MyDebugApplicationTheme

/**
 * System Properties Fragment.
 */
class SystemPropertiesFragment : BaseFragment(0) {

    companion object {
        fun newInstance() : Fragment {
            return SystemPropertiesFragment()
        }
    }

    private val presenter = SystemPropertiesPresenter()
    private var logText by mutableStateOf("")
    private var isLoading by mutableStateOf(true)

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        super.onCreateView(inflater, container, savedInstanceState)

        isLoading = true
        presenter.getSystemProperties(object : SystemPropertiesPresenter.OnGetSystemPropertiesListener {
            override fun onGetSystemProperties(result: String) {
                logText = getSystemPropertiesText(result)
                isLoading = false
            }
        })

        return ComposeView(requireContext()).apply {
            setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)
            setContent {
                MyDebugApplicationTheme {
                    CommonLogProgressScreen(
                        text = logText,
                        isLoading = isLoading,
                    )
                }
            }
        }
    }

    override fun getTitle(): Int {
        return R.string.screen_name_system_properties
    }

    private fun getSystemPropertiesText(result: String) : String {
        val resultText = StringBuilder()
        resultText.append(result)
        resultText.append("\n")
        resultText.append("\n")
        resultText.append("\n")
        resultText.append("\n")
        resultText.append("\n")
        resultText.append("\n")
        resultText.append("\n")
        return resultText.toString()
    }
}
