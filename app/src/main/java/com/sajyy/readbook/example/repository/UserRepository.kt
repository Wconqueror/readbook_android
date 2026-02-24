package com.sajyy.readbook.example.repository

import com.sajyy.readbook.example.datasource.UserRemoteDataSource
import com.sajyy.readbook.example.model.User
import com.sajyy.readbook.example.model.UserListResponse
import com.sajyy.readbook.framework.network.Result
import com.sajyy.readbook.framework.repository.BaseRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.Dispatchers

/**
 * 用户数据仓库
 */
class UserRepository : BaseRepository() {

    private val remoteDataSource = UserRemoteDataSource()

    /**
     * 获取用户列表
     */
    suspend fun getUserList(page: Int = 1, pageSize: Int = 20) =
        remoteDataSource.getUserList(page, pageSize)

    /**
     * 获取用户列表（Flow方式）
     */
    fun getUserListFlow(page: Int = 1, pageSize: Int = 20): Flow<Result<UserListResponse>> = flow {
        emit(Result.Loading)
        val result = remoteDataSource.getUserList(page, pageSize)
        emit(result)
    }.flowOn(Dispatchers.IO) as Flow<Result<UserListResponse>>

    /**
     * 获取用户详情
     */
    suspend fun getUserDetail(userId: Int) =
        remoteDataSource.getUserDetail(userId)

    /**
     * 创建用户
     */
    suspend fun createUser(user: User) =
        remoteDataSource.createUser(user)

    /**
     * 登录
     */
    suspend fun login(username: String, password: String) =
        remoteDataSource.login(username, password)
}
