package com.kh.snay_app.di

import com.kh.snay_app.data.local.PreferenceManager
import com.kh.snay_app.data.local.db.AppDatabase
import com.kh.snay_app.data.remote.ApiClient
import org.koin.dsl.module

/**
 * Koin 依赖注入模块
 */
val appModule = module {

    // ===== 本地存储 =====

    single { PreferenceManager() }
    single { AppDatabase.getInstance(get()) }

    // ===== 网络层初始化 =====

    single {
        val prefManager: PreferenceManager = get()
        ApiClient.init(prefManager)
        ApiClient
    }

    // ===== Repository（后续阶段添加） =====
    // factory { AuthRepository(get(), get()) }
    // factory { ProductRepository(get(), get()) }

    // ===== Presenter（后续阶段添加） =====
    // factory { LoginPresenter(get()) }
    // factory { BuyerHomePresenter(get()) }
}
