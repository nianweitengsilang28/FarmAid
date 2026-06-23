package com.kh.snay_app.data.model

/**
 * 商品领域模型
 */
data class Product(
    val id: Long,
    val name: String,
    val description: String,
    val price: Double,
    val originalPrice: Double?,
    val images: List<String>,
    val category: String,
    val stock: Int,
    val unit: String,
    val sellerId: Long,
    val sellerName: String,
    val storeName: String,
    val createTime: String
)
