package com.sajyy.readbook.framework.network

import com.google.gson.Gson
import com.google.gson.GsonBuilder
import com.sajyy.readbook.framework.network.interceptor.HeaderInterceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

/**
 * Retrofit客户端单例
 */
object RetrofitClient {
    
    private var retrofit: Retrofit? = null
    
    /**
     * Gson实例
     */
    val gson: Gson by lazy {
        GsonBuilder()
            .setLenient()
            .serializeNulls()
            .create()
    }
    
    /**
     * OkHttpClient实例
     */
    val okHttpClient: OkHttpClient by lazy {
        OkHttpClient.Builder().apply {
            // 设置超时时间
            connectTimeout(NetworkConfig.CONNECT_TIMEOUT, TimeUnit.SECONDS)
            readTimeout(NetworkConfig.READ_TIMEOUT, TimeUnit.SECONDS)
            writeTimeout(NetworkConfig.WRITE_TIMEOUT, TimeUnit.SECONDS)
            
            // 添加请求头拦截器
            addInterceptor(HeaderInterceptor())
            
            // 添加日志拦截器
            if (NetworkConfig.enableLogging) {
                val loggingInterceptor = HttpLoggingInterceptor().apply {
                    level = HttpLoggingInterceptor.Level.BODY
                }
                addInterceptor(loggingInterceptor)
            }
            
            // 失败重试
            retryOnConnectionFailure(true)
        }.build()
    }
    
    /**
     * 获取Retrofit实例
     */
    fun getRetrofit(baseUrl: String = NetworkConfig.BASE_URL): Retrofit {
        if (retrofit == null) {
            retrofit = Retrofit.Builder()
                .baseUrl(baseUrl)
                .client(okHttpClient)
                .addConverterFactory(GsonConverterFactory.create(gson))
                .build()
        }
        return retrofit!!
    }
    
    /**
     * 创建API服务
     */
    inline fun <reified T> createService(): T {
        return getRetrofit().create(T::class.java)
    }
    
    /**
     * 创建API服务（自定义baseUrl）
     */
    inline fun <reified T> createService(baseUrl: String): T {
        return Retrofit.Builder()
            .baseUrl(baseUrl)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create(gson))
            .build()
            .create(T::class.java)
    }
}
