package com.sajyy.readbook.framework.datasource

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * 本地数据源基类
 * 用于封装本地数据库、SharedPreferences等操作
 */
abstract class LocalDataSource {

    /**
     * 在IO线程执行数据库操作
     */
    protected suspend fun <T> executeDbOperation(
        operation: suspend () -> T
    ): T {
        return withContext(Dispatchers.IO) {
            operation()
        }
    }
}
