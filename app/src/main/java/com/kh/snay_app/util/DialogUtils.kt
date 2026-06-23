package com.kh.snay_app.util

import android.app.Dialog
import android.content.Context
import android.view.Gravity
import android.view.WindowManager
import com.google.android.material.dialog.MaterialAlertDialogBuilder

/**
 * 对话框工具类 — 所有弹框居中显示
 */
object DialogUtils {

    /**
     * 显示居中提示对话框
     */
    fun showAlert(
        context: Context,
        title: String? = null,
        message: String,
        positiveText: String = "确定",
        onPositive: (() -> Unit)? = null
    ) {
        val dialog = MaterialAlertDialogBuilder(context)
            .apply {
                title?.let { setTitle(it) }
                setMessage(message)
                setPositiveButton(positiveText) { _, _ -> onPositive?.invoke() }
            }
            .create()

        dialog.show()

        // 确保弹框居中
        dialog.window?.apply {
            setGravity(Gravity.CENTER)
            setLayout(
                WindowManager.LayoutParams.WRAP_CONTENT,
                WindowManager.LayoutParams.WRAP_CONTENT
            )
        }
    }

    /**
     * 显示居中确认对话框（含取消按钮）
     */
    fun showConfirm(
        context: Context,
        title: String? = null,
        message: String,
        positiveText: String = "确定",
        negativeText: String = "取消",
        onPositive: (() -> Unit)? = null,
        onNegative: (() -> Unit)? = null
    ) {
        val dialog = MaterialAlertDialogBuilder(context)
            .apply {
                title?.let { setTitle(it) }
                setMessage(message)
                setPositiveButton(positiveText) { _, _ -> onPositive?.invoke() }
                setNegativeButton(negativeText) { _, _ -> onNegative?.invoke() }
            }
            .create()

        dialog.show()

        dialog.window?.apply {
            setGravity(Gravity.CENTER)
            setLayout(
                WindowManager.LayoutParams.WRAP_CONTENT,
                WindowManager.LayoutParams.WRAP_CONTENT
            )
        }
    }

    /**
     * 显示居中加载对话框
     */
    fun showLoading(context: Context, message: String = "加载中..."): Dialog {
        val dialog = Dialog(context)
        dialog.setContentView(android.R.layout.simple_list_item_1) // 占位
        dialog.setCancelable(false)
        dialog.window?.apply {
            setGravity(Gravity.CENTER)
            setLayout(
                WindowManager.LayoutParams.WRAP_CONTENT,
                WindowManager.LayoutParams.WRAP_CONTENT
            )
        }
        return dialog
    }
}
