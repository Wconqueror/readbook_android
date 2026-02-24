package com.sajyy.readbook.framework.network.interceptor

import com.sajyy.readbook.common.Constants
import com.sajyy.readbook.common.MMKVUtils
import okhttp3.Interceptor
import okhttp3.Response
import java.net.URLEncoder

/**
 * 请求头拦截器
 * 用于添加通用的请求头，如Token、User-Agent等
 */
class HeaderInterceptor : Interceptor {
    
    companion object {
        private var token: String? = null
        
        /**
         * 设置Token
         */
        fun setToken(newToken: String?) {
            token = newToken
        }
        
        /**
         * 获取Token
         */
        fun getToken(): String? = token
    }
    
    override fun intercept(chain: Interceptor.Chain): Response {
        val originalRequest = chain.request()
        val requestBuilder = originalRequest.newBuilder()
        
        // 添加通用请求头
        requestBuilder.apply {
            addHeader("Content-Type", "application/json")
            addHeader("Accept", "application/json")
            
            // 添加Token
            token?.let {
                addHeader("Authorization", "Bearer $it")
            }
            
            // 添加其他自定义请求头
            addHeader("versioncode", URLEncoder.encode(Constants.System.VERSION_CODE,"utf-8"))
            addHeader("versionname", value = Constants.System.VERSION_NAME)
            addHeader("platform", "Android")
            addHeader("time", ""+System.currentTimeMillis())
            addHeader("systemversion", Constants.System.SYSTEM_VERSION)
            addHeader("systemmodel", Constants.System.SYSTEM_MODEL)
            addHeader("systembrand", Constants.System.DEVICE_BRAND)
            addHeader("deviceid", Constants.System.DEVICE_BRAND)
            addHeader("channel","")
            addHeader("cid", MMKVUtils.getString("GET_GT_CID"))
            addHeader("gtcid", MMKVUtils.getString("GTC_ID"))
            addHeader("link", MMKVUtils.getString("COMMAND_LINK"))
            addHeader("android_id", MMKVUtils.getString("android_id"))
            addHeader("oaId", MMKVUtils.getString("OAID"))
        }

        return chain.proceed(requestBuilder.build())
    }
}
