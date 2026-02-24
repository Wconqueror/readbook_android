package com.sajyy.readbook.example.model

import com.google.gson.annotations.SerializedName

/**
 * 用户数据模型示例
 */
data class User(
    @SerializedName("id")
    val id: Int,
    
    @SerializedName("name")
    val name: String,
    
    @SerializedName("email")
    val email: String,
    
    @SerializedName("avatar")
    val avatar: String? = null
)

/**
 * 用户列表响应
 */
data class UserListResponse(
    @SerializedName("users")
    val users: List<User>,
    
    @SerializedName("total")
    val total: Int
)
