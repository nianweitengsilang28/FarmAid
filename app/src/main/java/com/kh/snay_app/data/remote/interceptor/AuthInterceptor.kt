package com.kh.snay_app.data.remote.interceptor

import com.kh.snay_app.data.local.PreferenceManager
import okhttp3.Interceptor
import okhttp3.Response

/**
 * 认证拦截器 — 自动为每个请求添加 JWT Token
 */
class AuthInterceptor(
    private val preferenceManager: PreferenceManager
) : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val originalRequest = chain.request()

        // 跳过登录/注册接口（无需 Token）
        val path = originalRequest.url.encodedPath
        if (path.contains("/auth/login") || path.contains("/auth/register")) {
            return chain.proceed(originalRequest)
        }

        val token = preferenceManager.getToken()
        if (token.isNullOrBlank()) {
            return chain.proceed(originalRequest)
        }

        val newRequest = originalRequest.newBuilder()
            .header("Authorization", "Bearer $token")
            .build()

        return chain.proceed(newRequest)
    }
}
