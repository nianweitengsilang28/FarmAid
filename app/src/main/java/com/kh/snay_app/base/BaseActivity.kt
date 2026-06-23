package com.kh.snay_app.base

import android.os.Bundle
import android.widget.Toast
import androidx.annotation.LayoutRes
import androidx.appcompat.app.AppCompatActivity
import androidx.viewbinding.ViewBinding

/**
 * MVP Activity 基类
 * @param VB ViewBinding 类型
 * @param V  View 接口类型
 * @param P  Presenter 类型
 */
abstract class BaseActivity<VB : ViewBinding, V : BaseView, P : BasePresenter<V>> :
    AppCompatActivity(),
    BaseView {

    protected lateinit var binding: VB
    protected abstract val presenter: P

    @get:LayoutRes
    protected abstract val layoutResId: Int

    /** 子类实现：初始化 ViewBinding */
    protected abstract fun inflateBinding(): VB

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = inflateBinding()
        setContentView(binding.root)
    }

    @Suppress("UNCHECKED_CAST")
    protected fun attachPresenter() {
        presenter.attachView(this as V)
    }

    override fun onDestroy() {
        presenter.detachView()
        super.onDestroy()
    }

    // ===== BaseView 默认实现 =====

    override fun showLoading() {
        // 默认空实现，子类可覆写
    }

    override fun hideLoading() {
        // 默认空实现，子类可覆写
    }

    override fun showError(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }

    override fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}
