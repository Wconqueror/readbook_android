package com.sajyy.readbook

import android.app.Application
import com.blankj.utilcode.util.Utils
import com.tencent.mmkv.MMKV

/**
 * 应用程序入口
 */
class App : Application() {
    
    override fun onCreate() {
        super.onCreate()
        
        // 初始化 UtilCode
        Utils.init(this)
        
        // 初始化 MMKV
        MMKV.initialize(this)
    }
}
