package com.sajyy.readbook.data.model

/**
 * 小说数据模型
 */
data class Novel(
    val id: String,
    val title: String,
    val author: String,
    val coverUrl: String,
    val description: String,
    val category: String,
    val readCount: String,
    val updateTime: String,
    val rating: Float = 0f
)

/**
 * 轮播图数据模型
 */
data class Banner(
    val id: String,
    val imageUrl: String,
    val title: String,
    val linkUrl: String
)

/**
 * 发现页数据模型
 */
data class DiscoverData(
    val banners: List<Banner>,
    val novels: List<Novel>
)
