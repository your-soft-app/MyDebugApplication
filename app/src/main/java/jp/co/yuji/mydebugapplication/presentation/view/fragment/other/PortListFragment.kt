package jp.co.yuji.mydebugapplication.presentation.view.fragment.other

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.fragment.app.Fragment
import jp.co.yuji.mydebugapplication.R
import jp.co.yuji.mydebugapplication.presentation.view.compose.CommonInfoListItem
import jp.co.yuji.mydebugapplication.presentation.view.compose.CommonListScreen
import jp.co.yuji.mydebugapplication.presentation.view.fragment.BaseFragment
import jp.co.yuji.mydebugapplication.presentation.view.theme.MyDebugApplicationTheme

class PortListFragment : BaseFragment(0) {

    companion object {
        fun newInstance() : Fragment {
            return PortListFragment()
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        super.onCreateView(inflater, container, savedInstanceState)
        val items = getPortList()

        return ComposeView(requireContext()).apply {
            setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)
            setContent {
                MyDebugApplicationTheme {
                    CommonListScreen(
                        items = items,
                        showDividers = true,
                    ) { index, title ->
                        CommonInfoListItem(
                            title = title,
                            onClick = {
                                val command = ActionType.find(index)?.command
                                if (command == null) {
                                    postLogEvent("command is null")
                                    return@CommonInfoListItem
                                }
                                val fragment = PortDetailFragment.newInstance(command)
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
        return R.string.screen_name_port_list
    }

    private fun getPortList() : List<String> {
        val list = ArrayList<String>()

        for (type in ActionType.entries) {
            list.add(type.position, type.title)
        }

        return list
    }

    enum class ActionType(val title: String, val position: Int, val command: String)  {
        ALL("Listen Port", 0, "netstat -lp"),
        TCP("TCP", 1, "netstat -tp"),
        UDP("UDP", 2, "netstat -up");

        companion object {
            fun find(position: Int): ActionType? {
                return entries.firstOrNull { it.position == position }
            }
        }
    }

}