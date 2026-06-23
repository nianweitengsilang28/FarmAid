package com.kh.snay_app.data.local

import android.content.Context
import android.content.SharedPreferences
import com.kh.snay_app.SnayApplication

/**
 * SharedPreferences 封装 — 存储轻量配置和用户状态
 */
class PreferenceManager {

    private val prefs: SharedPreferences =
        SnayApplication.instance.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    // ===== Token =====

    fun saveToken(token: String) {
        prefs.edit().putString(KEY_TOKEN, token).apply()
    }

    fun getToken(): String? = prefs.getString(KEY_TOKEN, null)

    fun clearToken() {
        prefs.edit().remove(KEY_TOKEN).apply()
    }

    // ===== 用户信息 =====

    fun saveUserId(id: Long) {
        prefs.edit().putLong(KEY_USER_ID, id).apply()
    }

    fun getUserId(): Long = prefs.getLong(KEY_USER_ID, -1)

    fun saveUserRole(role: String) {
        prefs.edit().putString(KEY_USER_ROLE, role).apply()
    }

    fun getUserRole(): String = prefs.getString(KEY_USER_ROLE, ROLE_BUYER) ?: ROLE_BUYER

    fun isLoggedIn(): Boolean = !getToken().isNullOrBlank()

    // ===== 角色切换 =====

    fun switchRole(role: String) {
        prefs.edit().putString(KEY_USER_ROLE, role).apply()
    }

    fun isSeller(): Boolean = getUserRole() == ROLE_SELLER

    // ===== 清除所有 =====

    fun clearAll() {
        prefs.edit().clear().apply()
    }

    companion object {
        private const val PREFS_NAME = "snayapp_prefs"
        private const val KEY_TOKEN = "token"
        private const val KEY_USER_ID = "user_id"
        private const val KEY_USER_ROLE = "user_role"

        const val ROLE_BUYER = "buyer"
        const val ROLE_SELLER = "seller"
    }
}
