package jp.co.yuji.mydebugapplication.presentation.view.fragment.other

import android.annotation.TargetApi
import android.app.ActivityManager
import android.app.admin.DevicePolicyManager
import android.content.ComponentName
import android.content.Context
import android.os.Build
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Toast
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.fragment.app.Fragment
import jp.co.yuji.mydebugapplication.R
import jp.co.yuji.mydebugapplication.presentation.view.activity.PinningActivity
import jp.co.yuji.mydebugapplication.presentation.view.compose.PinningScreen
import jp.co.yuji.mydebugapplication.presentation.view.fragment.BaseFragment
import jp.co.yuji.mydebugapplication.presentation.view.receiver.MyDeviceAdminReceiver
import jp.co.yuji.mydebugapplication.presentation.view.theme.MyDebugApplicationTheme

/**
 * Pinning Fragment.
 */
class PinningFragment : BaseFragment(0) {

    companion object {
        fun newInstance() : Fragment {
            return PinningFragment()
        }
    }

    private var devicePolicyManager : DevicePolicyManager? = null

    private var deviceAdmin : ComponentName? = null

    private var activityManager : ActivityManager? = null

    private var clearDeviceOwnerButton : Button? = null
    private var startLockTaskButton : Button? = null
    private var stopLockTaskButton : Button? = null
    private var startLockTaskActivityButton : Button? = null


    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        super.onCreateView(inflater, container, savedInstanceState)

        devicePolicyManager = activity?.getSystemService(Context.DEVICE_POLICY_SERVICE) as DevicePolicyManager?
        deviceAdmin = ComponentName(requireActivity(), MyDeviceAdminReceiver::class.java)

        activityManager = activity?.getSystemService(
                Context.ACTIVITY_SERVICE) as ActivityManager

        return ComposeView(requireContext()).apply {
            setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)
            setContent {
                MyDebugApplicationTheme {
                    PinningScreen(
                        onStartPinningClick = { startPinning() },
                        onStopPinningClick = { stopPinning() },
                        onStartPinningActivityClick = { startPinningActivity() },
                    )
                }
            }
        }
    }

    override fun getTitle(): Int {
        return R.string.screen_name_pinning
    }

    private fun startPinning() {
        executeForApiLevel21orHigher {
            println(activityManager?.lockTaskModeState)
            if (activityManager?.lockTaskModeState == ActivityManager.LOCK_TASK_MODE_NONE) {
                activity?.startLockTask()
            }
        }
    }

    private fun stopPinning() {
        executeForApiLevel21orHigher {
            if (activityManager?.lockTaskModeState != ActivityManager.LOCK_TASK_MODE_NONE) {
                activity?.stopLockTask()
            }
        }
    }

    private fun startPinningActivity() {
        if (activity != null) {
            PinningActivity.startActivity(
                requireActivity(),
                StartPinningActivityFragment.PinningType.PINNING)
        }
    }

    @TargetApi(Build.VERSION_CODES.LOLLIPOP)
    private fun clearDeviceOwner() {
        executeForApiLevel21orHigher {
            if (isDeviceOwner()) {
                devicePolicyManager?.clearDeviceOwnerApp(activity?.packageName)
                disableButton()
            }
        }
    }


    @TargetApi(Build.VERSION_CODES.LOLLIPOP)
    private fun startLockTask() {
        if (devicePolicyManager != null && devicePolicyManager!!.isDeviceOwnerApp(activity?.packageName) && deviceAdmin != null) {
            devicePolicyManager?.setLockTaskPackages(deviceAdmin!!, arrayOf(activity?.packageName))
            startPinning()
        }
    }

    @TargetApi(Build.VERSION_CODES.LOLLIPOP)
    private fun stopLockTask() {
        stopPinning()
    }


    private fun startLockTaskActivity() {
        if (activity != null) {
            PinningActivity.startActivity(
                requireActivity(),
                StartPinningActivityFragment.PinningType.LOCK_TASK
            )
        }
    }

    private fun executeForApiLevel21orHigher(execute: () -> Unit) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.LOLLIPOP) {
            Toast.makeText(activity, R.string.error_support_api_level_21, Toast.LENGTH_LONG).show()
            return
        }
        execute()
    }

    private fun isDeviceOwner() : Boolean {
        return Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN_MR2
                && devicePolicyManager != null
                && devicePolicyManager!!.isDeviceOwnerApp(activity?.packageName)
    }

    private fun disableButton() {
        clearDeviceOwnerButton?.isEnabled = false
        startLockTaskButton?.isEnabled = false
        stopLockTaskButton?.isEnabled = false
        startLockTaskActivityButton?.isEnabled = false
    }



}