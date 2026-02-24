package com.sajyy.readbook.framework.repository

import com.sajyy.readbook.framework.network.ApiResponse
import com.sajyy.readbook.framework.network.NetworkException
import com.sajyy.readbook.framework.network.Result
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.withContext
import retrofit2.HttpException
import java.io.IOException
import java.net.SocketTimeoutException

/**
 * Repository基类
 * 提供通用的网络请求处理方法
 */
abstract class BaseRepository {

    /**
     * 执行网络请求（返回Result）
     * 自动处理异常和错误
     */
    protected suspend fun <T> executeRequest(
        request: suspend () -> T
    ): Result<T> {
        return withContext(Dispatchers.IO) {
            try {
                Result.Success(request())
            } catch (e: Exception) {
                Result.Error(handleException(e))
            }
        }
    }

    /**
     * 执行网络请求（返回ApiResponse并转换为Result）
     */
    protected suspend fun <T> executeApiRequest(
        request: suspend () -> ApiResponse<T>
    ): Result<T> {
        return withContext(Dispatchers.IO) {
            try {
                val response = request()
                response.toResult()
            } catch (e: Exception) {
                Result.Error(handleException(e))
            }
        }
    }

    /**
     * 执行网络请求（返回Flow）
     */
    protected fun <T> executeRequestFlow(
        request: suspend () -> T
    ): Flow<Result<T>> = flow {
        emit(Result.Loading)
        try {
            val result = request()
            emit(Result.Success(result))
        } catch (e: Exception) {
            emit(Result.Error(handleException(e)))
        }
    }.flowOn(Dispatchers.IO)

    /**
     * 执行网络请求（返回ApiResponse的Flow）
     */
    protected fun <T> executeApiRequestFlow(
        request: suspend () -> ApiResponse<T>
    ): Flow<Result<T>> = flow {
        emit(Result.Loading)
        try {
            val response = request()
            emit(response.toResult())
        } catch (e: Exception) {
            emit(Result.Error(handleException(e)))
        }
    }.flowOn(Dispatchers.IO)

    /**
     * 处理异常，转换为统一的异常类型
     */
    private fun handleException(e: Exception): Throwable {
        return when (e) {
            is SocketTimeoutException -> NetworkException.TimeoutError()
            is IOException -> NetworkException.NetworkError()
            is HttpException -> {
                when (e.code()) {
                    in 500..599 -> NetworkException.ServerError("服务器错误: ${e.code()}")
                    else -> NetworkException.UnknownError("HTTP错误: ${e.code()}")
                }
            }
            is com.google.gson.JsonParseException -> NetworkException.ParseError()
            else -> NetworkException.UnknownError(e.message ?: "未知错误")
        }
    }
}
