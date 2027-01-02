package jp.co.yuji.mydebugapplication.presentation.view.activity

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.compose.setContent
import androidx.compose.ui.viewinterop.AndroidView
import androidx.fragment.app.FragmentContainerView
import jp.co.yuji.mydebugapplication.R
import jp.co.yuji.mydebugapplication.presentation.view.compose.PinningActivityScreen
import jp.co.yuji.mydebugapplication.presentation.view.fragment.other.StartPinningActivityFragment
import jp.co.yuji.mydebugapplication.presentation.view.theme.MyDebugApplicationTheme

/**
 * Pinning Activity.
 */
class PinningActivity : BaseActivity() {

    companion object {

        const val ARG_KEY = "arg_key"

        fun startActivity(activity : Activity, pinningType : StartPinningActivityFragment.PinningType) {
            val intent = Intent(activity, PinningActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_SINGLE_TOP
            intent.putExtra(ARG_KEY, pinningType.type)
            activity.startActivity(intent)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val pinningType = intent.getIntExtra(
            ARG_KEY,
            StartPinningActivityFragment.PinningType.PINNING.type,
        )
        setContent {
            MyDebugApplicationTheme {
                PinningActivityScreen { contentModifier ->
                    AndroidView(
                        modifier = contentModifier,
                        factory = { context ->
                            FragmentContainerView(context).apply {
                                id = R.id.container
                                addOnAttachStateChangeListener(
                                    object : View.OnAttachStateChangeListener {
                                        override fun onViewAttachedToWindow(view: View) {
                                            view.removeOnAttachStateChangeListener(this)
                                            if (supportFragmentManager.findFragmentById(R.id.container) == null) {
                                                val fragment = StartPinningActivityFragment.newInstance(pinningType)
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
