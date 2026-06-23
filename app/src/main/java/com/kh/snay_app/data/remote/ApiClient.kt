package com.kh.snay_app.data.remote

import com.kh.snay_app.data.local.PreferenceManager
import com.kh.snay_app.data.remote.interceptor.AuthInterceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.adapter.rxjava3.RxJava3CallAdapterFactory
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

/**
 * Retrofit 网络客户端
 */
object ApiClient {

    // 开发环境：模拟器中 10.0.2.2 指向宿主机 localhost
    // 正式环境：替换为服务器 IP
    const val BASE_URL = "http://10.0.2.2:8080/api/"

    private lateinit var preferenceManager: PreferenceManager

    fun init(prefManager: PreferenceManager) {
        preferenceManager = prefManager
    }

    private val okHttpClient: OkHttpClient by lazy {
        val loggingInterceptor = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }

        OkHttpClient.Builder()
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .addInterceptor(AuthInterceptor(preferenceManager))
            .addInterceptor(loggingInterceptor)
            .build()
    }

    val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .addCallAdapterFactory(RxJava3CallAdapterFactory.create())
            .build()
    }

    /**
     * 创建 API 接口实例
     */
    inline fun <reified T> createApi(): T {
        return retrofit.create(T::class.java)
    }
}
