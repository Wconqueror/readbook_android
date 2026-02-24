package com.sajyy.readbook.framework.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sajyy.readbook.framework.network.Result
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * ViewModel基类
 * 提供通用的协程处理、错误处理等功能
 */
abstract class BaseViewModel : ViewModel() {

    /**
     * 加载状态
     */
    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading.asStateFlow()

    /**
     * 错误信息
     */
    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    /**
     * 异常处理器
     */
    private val exceptionHandler = CoroutineExceptionHandler { _, throwable ->
        handleException(throwable)
    }

    /**
     * 启动协程
     */
    protected fun launchOnUI(
        showLoading: Boolean = false,
        block: suspend CoroutineScope.() -> Unit
    ) {
        viewModelScope.launch(exceptionHandler) {
            if (showLoading) _loading.value = true
            try {
                block()
            } finally {
                if (showLoading) _loading.value = false
            }
        }
    }

    /**
     * 执行网络请求
     */
    protected fun <T> launchRequest(
        request: suspend () -> Result<T>,
        onSuccess: (T) -> Unit,
        onError: ((String) -> Unit)? = null,
        showLoading: Boolean = true
    ) {
        launchOnUI(showLoading) {
            when (val result = request()) {
                is Result.Success -> {
                    onSuccess(result.data)
                    _error.value = null
                }
                is Result.Error -> {
                    val errorMsg = result.message
                    _error.value = errorMsg
                    onError?.invoke(errorMsg) ?: handleError(errorMsg)
                }
                is Result.Loading -> {
                    // 加载状态已在launchOnUI中处理
                }
            }
        }
    }

    /**
     * 收集Flow数据
     */
    protected fun <T> Flow<Result<T>>.collectResult(
        onSuccess: (T) -> Unit,
        onError: ((String) -> Unit)? = null,
        onLoading: (() -> Unit)? = null
    ) {
        launchOnUI {
            collect { result ->
                when (result) {
                    is Result.Success -> {
                        _loading.value = false
                        onSuccess(result.data)
                        _error.value = null
                    }
                    is Result.Error -> {
                        _loading.value = false
                        val errorMsg = result.message
                        _error.value = errorMsg
                        onError?.invoke(errorMsg) ?: handleError(errorMsg)
                    }
                    is Result.Loading -> {
                        _loading.value = true
                        onLoading?.invoke()
                    }
                }
            }
        }
    }

    /**
     * 处理异常
     */
    protected open fun handleException(throwable: Throwable) {
        val errorMsg = throwable.message ?: "未知错误"
        _error.value = errorMsg
        handleError(errorMsg)
    }

    /**
     * 处理错误信息
     * 子类可以重写此方法来自定义错误处理逻辑
     */
    protected open fun handleError(error: String) {
        // 默认实现，子类可以重写
    }

    /**
     * 清除错误信息
     */
    fun clearError() {
        _error.value = null
    }

    /**
     * 显示加载状态
     */
    protected fun showLoading() {
        _loading.value = true
    }

    /**
     * 隐藏加载状态
     */
    protected fun hideLoading() {
        _loading.value = false
    }
}
