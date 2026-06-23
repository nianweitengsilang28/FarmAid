package com.kh.snay_app.data.remote

import com.google.gson.annotations.SerializedName

/**
 * 统一 API 响应包装
 * 对应后端 BaseResponse<T>
 */
data class ApiResponse<T>(
    @SerializedName("code") val code: Int,
    @SerializedName("message") val message: String,
    @SerializedName("data") val data: T?
) {
    val isSuccess: Boolean get() = code == 200
}

/**
 * 分页响应
 */
data class PageResponse<T>(
    @SerializedName("code") val code: Int,
    @SerializedName("message") val message: String,
    @SerializedName("data") val data: PageData<T>?
) {
    val isSuccess: Boolean get() = code == 200
}

data class PageData<T>(
    @SerializedName("list") val list: List<T>,
    @SerializedName("total") val total: Int,
    @SerializedName("page") val page: Int,
    @SerializedName("pageSize") val pageSize: Int
)
