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
import jp.co.yuji.mydebugapplication.presentation.presenter.other.LogDetailPresenter
import jp.co.yuji.mydebugapplication.presentation.view.compose.CommonLogProgressScreen
import jp.co.yuji.mydebugapplication.presentation.view.fragment.BaseFragment
import jp.co.yuji.mydebugapplication.presentation.view.theme.MyDebugApplicationTheme

/**
 * Log Detail Fragment.
 */
class LogDetailFragment : BaseFragment(0) {

    companion object {
        fun newInstance() : Fragment {
            return LogDetailFragment()
        }
    }

    private val presenter = LogDetailPresenter()
    private var logText by mutableStateOf("")
    private var isLoading by mutableStateOf(true)

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        super.onCreateView(inflater, container, savedInstanceState)

        isLoading = true
        presenter.getLog(object : LogDetailPresenter.OnGetLogListener {
            override fun onGetLog(log: String) {
                logText = log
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
        return R.string.screen_name_log_detail
    }

}
