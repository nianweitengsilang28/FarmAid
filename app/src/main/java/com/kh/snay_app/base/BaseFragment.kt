package com.kh.snay_app.base

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.annotation.LayoutRes
import androidx.fragment.app.Fragment
import androidx.viewbinding.ViewBinding

/**
 * MVP Fragment 基类
 * @param VB ViewBinding 类型
 * @param V  View 接口类型
 * @param P  Presenter 类型
 */
abstract class BaseFragment<VB : ViewBinding, V : BaseView, P : BasePresenter<V>> :
    Fragment(),
    BaseView {

    private var _binding: VB? = null
    protected val binding: VB get() = _binding!!

    protected abstract val presenter: P

    @get:LayoutRes
    protected abstract val layoutResId: Int

    /** 子类实现：从 inflater 创建 ViewBinding */
    protected abstract fun inflateBinding(inflater: LayoutInflater, container: ViewGroup?): VB

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = inflateBinding(inflater, container)
        return binding.root
    }

    @Suppress("UNCHECKED_CAST")
    protected fun attachPresenter() {
        presenter.attachView(this as V)
    }

    override fun onDestroyView() {
        presenter.detachView()
        _binding = null
        super.onDestroyView()
    }

    // ===== BaseView 默认实现 =====

    override fun showLoading() {
        // 默认空实现，子类可覆写
    }

    override fun hideLoading() {
        // 默认空实现，子类可覆写
    }

    override fun showError(message: String) {
        Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
    }

    override fun showToast(message: String) {
        Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
    }
}
