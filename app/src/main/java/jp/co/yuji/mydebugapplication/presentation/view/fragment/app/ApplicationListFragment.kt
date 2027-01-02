package jp.co.yuji.mydebugapplication.presentation.view.fragment.app

import android.os.Bundle
import android.view.LayoutInflater
import android.view.Menu
import android.view.MenuInflater
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.EditorInfo
import androidx.appcompat.widget.SearchView
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.fragment.app.Fragment
import jp.co.yuji.mydebugapplication.BuildConfig
import jp.co.yuji.mydebugapplication.R
import jp.co.yuji.mydebugapplication.domain.model.ApplicationListDto
import jp.co.yuji.mydebugapplication.presentation.presenter.app.ApplicationListPresenter
import jp.co.yuji.mydebugapplication.presentation.view.compose.ApplicationListItemRow
import jp.co.yuji.mydebugapplication.presentation.view.compose.CommonProgressListScreen
import jp.co.yuji.mydebugapplication.presentation.view.fragment.BaseFragment
import jp.co.yuji.mydebugapplication.presentation.view.theme.MyDebugApplicationTheme
import java.util.Locale


/**
 * Application List Fragment.
 */
class ApplicationListFragment : BaseFragment(0) {

    companion object {
        const val ARG_KEY = "arg_key"

        fun newInstance(actionTypePosition : Int) : Fragment {
            val fragment = ApplicationListFragment()
            val bundle = Bundle()
            bundle.putInt(ARG_KEY, actionTypePosition)
            fragment.arguments = bundle
            return fragment
        }
    }

    private val presenter = ApplicationListPresenter()
    private var allItems by mutableStateOf<List<ApplicationListDto>>(emptyList())
    private var searchQuery by mutableStateOf("")
    private var isLoading by mutableStateOf(true)
    private var emptyText by mutableStateOf<String?>(null)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setHasOptionsMenu(true)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        super.onCreateView(inflater, container, savedInstanceState)

        val actionTypePosition = arguments?.getInt(ARG_KEY)
        if (actionTypePosition != null) {
            isLoading = true
            addApplicationList(actionTypePosition)
        } else {
            isLoading = false
        }

        return ComposeView(requireContext()).apply {
            setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)
            setContent {
                MyDebugApplicationTheme {
                    val displayedItems = if (searchQuery.isEmpty()) {
                        allItems
                    } else {
                        val lowerConstraint = searchQuery.lowercase(Locale.ROOT)
                        allItems.filter { item ->
                            item.getFirstFilterName().lowercase(Locale.ROOT).contains(lowerConstraint) ||
                                item.getSecondFilterName().lowercase(Locale.ROOT).contains(lowerConstraint)
                        }
                    }

                    CommonProgressListScreen(
                        items = displayedItems,
                        isLoading = isLoading,
                        showDividers = true,
                        emptyText = emptyText,
                    ) { _, item ->
                        ApplicationListItemRow(
                            appName = item.appName,
                            packageName = item.packageName,
                            icon = item.icon,
                            onClick = {
                                val fragment = ApplicationDetailFragment.newInstance(item.packageName)
                                activity?.supportFragmentManager?.beginTransaction()
                                    ?.replace(R.id.container, fragment)
                                    ?.addToBackStack(null)
                                    ?.commit()
                                postLogEvent("package name: ${item.packageName}")
                            },
                        )
                    }
                }
            }
        }
    }

    @Deprecated("Deprecated in Java")
    override fun onCreateOptionsMenu(menu: Menu, inflater: MenuInflater) {
        // Inflate the menu to use in the action bar
        inflater.inflate(R.menu.search, menu)

        val menuItem = menu.findItem(R.id.menu_search_view)
        val searchView = menuItem.actionView as? SearchView
        searchView?.setOnQueryTextListener(this.onQueryTextListener)
        searchView?.imeOptions = EditorInfo.IME_ACTION_DONE

        return super.onCreateOptionsMenu(menu, inflater)
    }

    override fun getTitle(): Int {
        return R.string.screen_name_application_list
    }

    private fun addApplicationList(actionTypePosition: Int) {
        val actionType: ApplicationInfoFragment.ActionType? = ApplicationInfoFragment.ActionType.find(actionTypePosition)
        if (activity != null && actionType != null) {
            presenter.getApplicationList(requireActivity(), actionType, object: ApplicationListPresenter.OnGetApplicationListListener {
                override fun onGetApplicationList(appList: List<ApplicationListDto>) {
                    allItems = appList
                    emptyText = if (appList.isEmpty()) {
                        getString(R.string.application_info_no_data_text)
                    } else {
                        null
                    }
                    isLoading = false
                }
            })
        } else {
            isLoading = false
        }
    }

    private val onQueryTextListener = object: SearchView.OnQueryTextListener {
        override fun onQueryTextSubmit(searchWord: String): Boolean {
            if (BuildConfig.DEBUG) {
                println("onQueryTextSubmit searchWord : $searchWord")
            }
            return false
        }
        override fun onQueryTextChange(searchWord: String): Boolean {
            if (BuildConfig.DEBUG) {
                println("onQueryTextChange searchWord : $searchWord")
            }
            searchQuery = searchWord
            return false
        }
    }

}
