package com.oneui.statusbar

import android.content.Context
import android.content.res.Resources
import android.graphics.Typeface
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import de.robv.android.xposed.IXposedHookLoadPackage
import de.robv.android.xposed.XC_MethodHook
import de.robv.android.xposed.XposedBridge
import de.robv.android.xposed.XposedHelpers
import de.robv.android.xposed.callbacks.XC_LoadPackage

class OneUiStatusBar : IXposedHookLoadPackage {
    companion object {
        private const val SYSTEM_UI = "com.android.systemui"
        private const val TAG = "OneUIStatusBar"
        private const val STATUS_BAR_START_PADDING_DP = 12
        private const val STATUS_BAR_END_PADDING_DP = 12
        private const val STATUS_BAR_TOP_PADDING_DP = 1
        private const val ICON_TEXT_SIZE_SP = 12f
    }

    override fun handleLoadPackage(loadPackageParam: XC_LoadPackage.LoadPackageParam) {
        if (loadPackageParam.packageName != SYSTEM_UI) return

        try {
            hookStatusBarView(loadPackageParam.classLoader)
            hookCollapsedStatusBarFragment(loadPackageParam.classLoader)
        } catch (error: Throwable) {
            XposedBridge.log("$TAG: $error")
        }
    }

    private fun hookStatusBarView(classLoader: ClassLoader) {
        val viewClass = XposedHelpers.findClass(
            "com.android.systemui.statusbar.phone.PhoneStatusBarView",
            classLoader
        )

        XposedHelpers.findAndHookMethod(
            viewClass,
            "onFinishInflate",
            object : XC_MethodHook() {
                override fun afterHookedMethod(param: MethodHookParam) {
                    val view = param.thisObject as View
                    applyStatusBarGeometry(view)
                }
            }
        )
    }

    private fun hookCollapsedStatusBarFragment(classLoader: ClassLoader) {
        val fragmentNames = listOf(
            "com.android.systemui.statusbar.phone.fragment.CollapsedStatusBarFragment",
            "com.android.systemui.statusbar.phone.CollapsedStatusBarFragment"
        )

        for (fragmentName in fragmentNames) {
            try {
                val fragmentClass = XposedHelpers.findClass(fragmentName, classLoader)
                XposedHelpers.findAndHookMethod(
                    fragmentClass,
                    "onViewCreated",
                    View::class.java,
                    android.os.Bundle::class.java,
                    object : XC_MethodHook() {
                        override fun afterHookedMethod(param: MethodHookParam) {
                            val view = param.args[0] as View
                            applyStatusBarGeometry(view)
                        }
                    }
                )
                break
            } catch (_: Throwable) {
            }
        }
    }

    private fun applyStatusBarGeometry(root: View) {
        val density = root.resources.displayMetrics.density
        val start = dp(density, STATUS_BAR_START_PADDING_DP)
        val end = dp(density, STATUS_BAR_END_PADDING_DP)
        val top = dp(density, STATUS_BAR_TOP_PADDING_DP)

        root.setPaddingRelative(start, top, end, 0)
        restyleTextViews(root)
    }

    private fun restyleTextViews(view: View) {
        if (view is TextView) {
            view.typeface = Typeface.create("sans", Typeface.NORMAL)
            view.textSize = ICON_TEXT_SIZE_SP
            view.letterSpacing = 0.01f
        }

        if (view is ViewGroup) {
            for (index in 0 until view.childCount) {
                restyleTextViews(view.getChildAt(index))
            }
        }
    }

    private fun dp(density: Float, value: Int): Int =
        (value * density).toInt()
}
