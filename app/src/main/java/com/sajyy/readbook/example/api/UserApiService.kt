package com.sajyy.readbook.example.api

import com.sajyy.readbook.example.model.User
import com.sajyy.readbook.example.model.UserListResponse
import com.sajyy.readbook.framework.network.ApiResponse
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

/**
 * 用户API服务接口示例
 */
interface UserApiService {

    /**
     * 获取用户列表
     */
    @GET("users")
    suspend fun getUserList(
        @Query("page") page: Int = 1,
        @Query("pageSize") pageSize: Int = 20
    ): ApiResponse<UserListResponse>

    /**
     * 获取用户详情
     */
    @GET("users/{id}")
    suspend fun getUserDetail(
        @Path("id") userId: Int
    ): ApiResponse<User>

    /**
     * 创建用户
     */
    @POST("users")
    suspend fun createUser(
        @Body user: User
    ): ApiResponse<User>

    /**
     * 登录
     */
    @POST("login")
    suspend fun login(
        @Body loginRequest: LoginRequest
    ): ApiResponse<LoginResponse>
}

/**
 * 登录请求
 */
data class LoginRequest(
    val username: String,
    val password: String
)

/**
 * 登录响应
 */
data class LoginResponse(
    val token: String,
    val user: User
)
