package com.sajyy.readbook.example.datasource

import com.sajyy.readbook.example.api.LoginRequest
import com.sajyy.readbook.example.api.UserApiService
import com.sajyy.readbook.example.model.User
import com.sajyy.readbook.framework.datasource.RemoteDataSource
import com.sajyy.readbook.framework.network.Result
import com.sajyy.readbook.framework.network.RetrofitClient

/**
 * 用户远程数据源
 */
class UserRemoteDataSource : RemoteDataSource() {

    private val apiService: UserApiService by lazy {
        RetrofitClient.createService<UserApiService>()
    }

    /**
     * 获取用户列表
     */
    suspend fun getUserList(page: Int, pageSize: Int) = safeApiCallWithResponse {
        apiService.getUserList(page, pageSize)
    }

    /**
     * 获取用户详情
     */
    suspend fun getUserDetail(userId: Int) = safeApiCallWithResponse {
        apiService.getUserDetail(userId)
    }

    /**
     * 创建用户
     */
    suspend fun createUser(user: User) = safeApiCallWithResponse {
        apiService.createUser(user)
    }

    /**
     * 登录
     */
    suspend fun login(username: String, password: String) = safeApiCallWithResponse {
        apiService.login(LoginRequest(username, password))
    }
}
