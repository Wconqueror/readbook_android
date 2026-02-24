package com.sajyy.readbook.framework.network

/**
 * 网络配置类
 */
object NetworkConfig {
    /**
     * 基础URL - 根据实际项目修改
     */
    const val BASE_URL = "https://m.bfnovel.com/"

    /**
     * 连接超时时间（秒）
     */
    const val CONNECT_TIMEOUT = 30L

    /**
     * 读取超时时间（秒）
     */
    const val READ_TIMEOUT = 30L

    /**
     * 写入超时时间（秒）
     */
    const val WRITE_TIMEOUT = 30L

    /**
     * 是否启用日志
     */
    var enableLogging = true
}
