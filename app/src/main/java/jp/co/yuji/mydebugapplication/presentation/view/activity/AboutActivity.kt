package jp.co.yuji.mydebugapplication.presentation.view.activity

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.compose.setContent
import androidx.compose.ui.viewinterop.AndroidView
import androidx.fragment.app.FragmentContainerView
import jp.co.yuji.mydebugapplication.R
import jp.co.yuji.mydebugapplication.presentation.view.compose.AboutScreen
import jp.co.yuji.mydebugapplication.presentation.view.fragment.about.AboutFragment
import jp.co.yuji.mydebugapplication.presentation.view.theme.MyDebugApplicationTheme

class AboutActivity : BaseActivity() {

    companion object {
        const val ARG_KEY = "arg_key"
        fun startActivity(activity : Activity, url: String) {
            val intent = Intent(activity, AboutActivity::class.java).apply {
                putExtra(ARG_KEY, url)
            }
            activity.startActivity(intent)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val url = intent.getStringExtra(ARG_KEY)
        setContent {
            MyDebugApplicationTheme {
                AboutScreen { contentModifier ->
                    AndroidView(
                        modifier = contentModifier,
                        factory = { context ->
                            FragmentContainerView(context).apply {
                                id = R.id.container
                                addOnAttachStateChangeListener(
                                    object : View.OnAttachStateChangeListener {
                                        override fun onViewAttachedToWindow(view: View) {
                                            view.removeOnAttachStateChangeListener(this)
                                            if (url != null && supportFragmentManager.findFragmentById(R.id.container) == null) {
                                                val fragment = AboutFragment.newInstance(url)
                                                supportFragmentManager.beginTransaction()
                                                    .replace(R.id.container, fragment)
                                                    .commit()
                                            }
                                        }

                                        override fun onViewDetachedFromWindow(view: View) = Unit
                                    },
                                )
                            }
                        },
                    )
                }
            }
        }
    }
}
