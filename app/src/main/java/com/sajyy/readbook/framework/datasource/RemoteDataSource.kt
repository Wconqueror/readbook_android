package com.sajyy.readbook.framework.datasource

import com.sajyy.readbook.framework.network.ApiResponse
import com.sajyy.readbook.framework.network.Result
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * 远程数据源基类
 * 用于封装网络请求
 */
abstract class RemoteDataSource {

    /**
     * 执行网络请求
     */
    protected suspend fun <T> safeApiCall(
        apiCall: suspend () -> T
    ): Result<T> {
        return withContext(Dispatchers.IO) {
            try {
                Result.Success(apiCall())
            } catch (e: Exception) {
                Result.Error(e)
            }
        }
    }

    /**
     * 执行网络请求（ApiResponse类型）
     */
    protected suspend fun <T> safeApiCallWithResponse(
        apiCall: suspend () -> ApiResponse<T>
    ): Result<T> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiCall()
                response.toResult()
            } catch (e: Exception) {
                Result.Error(e)
            }
        }
    }
}
