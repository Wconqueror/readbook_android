package com.sajyy.readbook.framework.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/**
 * ViewModel扩展函数
 */

/**
 * 在IO线程执行操作
 */
fun ViewModel.launchIO(block: suspend CoroutineScope.() -> Unit) {
    viewModelScope.launch(Dispatchers.IO) {
        block()
    }
}

/**
 * 在主线程执行操作
 */
fun ViewModel.launchMain(block: suspend CoroutineScope.() -> Unit) {
    viewModelScope.launch(Dispatchers.Main) {
        block()
    }
}

/**
 * 在IO线程执行操作，然后在主线程处理结果
 */
fun <T> ViewModel.launchIOThenMain(
    ioBlock: suspend () -> T,
    mainBlock: (T) -> Unit
) {
    viewModelScope.launch {
        val result = withContext(Dispatchers.IO) {
            ioBlock()
        }
        mainBlock(result)
    }
}

/**
 * 创建ViewModel的工厂类
 */
inline fun <VM : ViewModel> viewModelFactory(crossinline factory: () -> VM): ViewModelProvider.Factory {
    return object : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return factory() as T
        }
    }
}
