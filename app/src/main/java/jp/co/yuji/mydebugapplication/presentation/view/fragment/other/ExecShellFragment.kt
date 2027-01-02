package jp.co.yuji.mydebugapplication.presentation.view.fragment.other

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.fragment.app.Fragment
import jp.co.yuji.mydebugapplication.R
import jp.co.yuji.mydebugapplication.presentation.presenter.other.ExecShellPresenter
import jp.co.yuji.mydebugapplication.presentation.view.compose.ExecShellScreen
import jp.co.yuji.mydebugapplication.presentation.view.fragment.BaseFragment
import jp.co.yuji.mydebugapplication.presentation.view.theme.MyDebugApplicationTheme

/**
 * Exec Shell Fragment.
 */
class ExecShellFragment : BaseFragment(0) {

    companion object {
        fun newInstance() : Fragment {
            return ExecShellFragment()
        }
    }

    private val presenter = ExecShellPresenter()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        super.onCreateView(inflater, container, savedInstanceState)

        val supportMessage =
            "pm list features\n" +
            "pm list libraries\n" +
            "ls /system/usr\n" +
            "etc"

        return ComposeView(requireContext()).apply {
            setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)
            setContent {
                MyDebugApplicationTheme {
                    var command by rememberSaveable { mutableStateOf("") }
                    var resultText by rememberSaveable { mutableStateOf(supportMessage) }
                    var isLoading by remember { mutableStateOf(false) }

                    ExecShellScreen(
                        command = command,
                        onCommandChange = { command = it },
                        resultText = resultText,
                        isLoading = isLoading,
                        onExecuteClick = {
                            val currentCommand = command
                            resultText = getExecuteText(currentCommand)
                            isLoading = true

                            presenter.execShell(
                                currentCommand,
                                object : ExecShellPresenter.OnExecShellListener {
                                    override fun onExecShell(result: String) {
                                        resultText = getExecuteText(result)
                                        isLoading = false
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
        return R.string.screen_name_exec_shell
    }

    private fun getExecuteText(result: String) : String {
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
