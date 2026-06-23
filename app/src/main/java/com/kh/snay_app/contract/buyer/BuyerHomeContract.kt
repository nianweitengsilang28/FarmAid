package com.kh.snay_app.contract.buyer

import com.kh.snay_app.base.BasePresenter
import com.kh.snay_app.base.BaseView
import com.kh.snay_app.data.model.Product

/**
 * 买家首页 MVP 契约
 * 定义 View 和 Presenter 之间的接口规范
 */
interface BuyerHomeContract {

    interface View : BaseView {
        fun onProductsLoaded(products: List<Product>)
        fun onCategoriesLoaded(categories: List<String>)
        fun onLoadFailed(error: String)
    }

    abstract class Presenter : BasePresenter<View>() {
        abstract fun loadProducts(category: String? = null)
        abstract fun loadCategories()
        abstract fun searchProducts(keyword: String)
        abstract fun refresh()
    }
}
