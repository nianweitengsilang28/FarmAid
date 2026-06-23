package com.kh.snay_app.util

import android.app.Activity
import android.view.animation.AnimationUtils
import com.kh.snay_app.R

/**
 * 页面跳转动画工具类
 * 提供统一的过渡动画
 */
object AnimUtils {

    /**
     * 页面进入动画 — 从右侧滑入
     */
    fun setEnterAnimation(activity: Activity) {
        activity.overridePendingTransition(
            R.anim.slide_in_right,
            R.anim.slide_out_left
        )
    }

    /**
     * 页面退出动画 — 向右侧滑出
     */
    fun setExitAnimation(activity: Activity) {
        activity.overridePendingTransition(
            R.anim.slide_in_left,
            R.anim.slide_out_right
        )
    }

    /**
     * 淡入淡出动画
     */
    fun setFadeAnimation(activity: Activity) {
        activity.overridePendingTransition(
            android.R.anim.fade_in,
            android.R.anim.fade_out
        )
    }
}
