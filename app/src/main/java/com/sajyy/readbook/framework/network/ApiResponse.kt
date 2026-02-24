package com.sajyy.readbook.framework.network

import com.google.gson.annotations.SerializedName

/**
 * 通用的API响应数据结构
 * 根据实际后端接口格式调整
 */
data class ApiResponse<T>(
    @SerializedName("code")
    val code: Int = 0,
    
    @SerializedName("message")
    val message: String = "",
    
    @SerializedName("data")
    val data: T? = null
) {
    /**
     * 判断请求是否成功
     * 根据实际业务调整成功的判断条件
     */
    fun isSuccess(): Boolean = code == 200 || code == 0

    /**
     * 转换为Result类型
     */
    fun toResult(): Result<T> {
        return if (isSuccess() && data != null) {
            Result.Success(data)
        } else {
            Result.Error(
                ApiException(code, message),
                message
            )
        }
    }
}

/**
 * API异常类
 */
class ApiException(
    val code: Int,
    override val message: String
) : Exception(message)

/**
 * 网络异常类型
 */
sealed class NetworkException(message: String) : Exception(message) {
    /**
     * 网络连接异常
     */
    class NetworkError(message: String = "网络连接失败") : NetworkException(message)

    /**
     * 超时异常
     */
    class TimeoutError(message: String = "请求超时") : NetworkException(message)

    /**
     * 服务器异常
     */
    class ServerError(message: String = "服务器错误") : NetworkException(message)

    /**
     * 解析异常
     */
    class ParseError(message: String = "数据解析失败") : NetworkException(message)

    /**
     * 未知异常
     */
    class UnknownError(message: String = "未知错误") : NetworkException(message)
}
