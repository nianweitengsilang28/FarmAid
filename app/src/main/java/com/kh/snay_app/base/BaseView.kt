package com.kh.snay_app.base

/**
 * MVP View 基类接口
 * 所有 View 层（Activity/Fragment）需要实现的通用 UI 操作
 */
interface BaseView {
    fun showLoading()
    fun hideLoading()
    fun showError(message: String)
    fun showToast(message: String)
}
