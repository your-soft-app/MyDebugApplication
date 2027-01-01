package jp.co.yuji.mydebugapplication.presentation.view.fragment.about

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.fragment.app.Fragment
import jp.co.yuji.mydebugapplication.R
import jp.co.yuji.mydebugapplication.presentation.view.compose.AboutWebViewScreen
import jp.co.yuji.mydebugapplication.presentation.view.fragment.BaseFragment
import jp.co.yuji.mydebugapplication.presentation.view.theme.MyDebugApplicationTheme

class AboutFragment : BaseFragment(0) {

    companion object {

        const val ARG_KEY = "arg_key"

        fun newInstance(url : String) : Fragment {
            val fragment = AboutFragment()
            val bundle = Bundle()
            bundle.putString(ARG_KEY, url)
            fragment.arguments = bundle
            return fragment
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        super.onCreateView(inflater, container, savedInstanceState)
        val url = arguments?.getString(ARG_KEY)
        return ComposeView(requireContext()).apply {
            setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)
            setContent {
                MyDebugApplicationTheme {
                    AboutWebViewScreen(url = url)
                }
            }
        }
    }

    override fun getTitle(): Int {
        return R.string.screen_name_about
    }

}
