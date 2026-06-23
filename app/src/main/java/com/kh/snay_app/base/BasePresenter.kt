package com.kh.snay_app.base

/**
 * MVP Presenter 基类
 * @param V View 接口类型，继承自 BaseView
 */
abstract class BasePresenter<V : BaseView> {

    protected var view: V? = null
        private set

    fun attachView(view: V) {
        this.view = view
    }

    fun detachView() {
        this.view = null
    }

    /** 检查 View 是否已附加 */
    protected val isViewAttached: Boolean get() = view != null
}
