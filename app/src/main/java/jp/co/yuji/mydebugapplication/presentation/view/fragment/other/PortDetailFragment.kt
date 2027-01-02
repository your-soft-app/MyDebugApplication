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
import jp.co.yuji.mydebugapplication.presentation.presenter.other.PortDetailPresenter
import jp.co.yuji.mydebugapplication.presentation.view.compose.CommonLogProgressScreen
import jp.co.yuji.mydebugapplication.presentation.view.fragment.BaseFragment
import jp.co.yuji.mydebugapplication.presentation.view.theme.MyDebugApplicationTheme

class PortDetailFragment : BaseFragment(0) {

    companion object {
        const val ARG_KEY = "arg_key"
        fun newInstance(command : String) : Fragment {
            val fragment = PortDetailFragment()
            val bundle = Bundle()
            bundle.putString(ARG_KEY, command)
            fragment.arguments = bundle
            return fragment
        }
    }

    private val presenter = PortDetailPresenter()
    private var logText by mutableStateOf("")
    private var isLoading by mutableStateOf(false)

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        super.onCreateView(inflater, container, savedInstanceState)
        val command = arguments?.getString(ARG_KEY)
        if (command != null) {
            isLoading = true

            presenter.getPort(command, object : PortDetailPresenter.OnGetPortListener {
                override fun onGetPort(result: String) {
                    logText = getPortText(result)
                    isLoading = false
                }
            })
        } else {
            isLoading = false
        }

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
        return R.string.screen_name_port_detail
    }

    private fun getPortText(result: String) : String {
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
