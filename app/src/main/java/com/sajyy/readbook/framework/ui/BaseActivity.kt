package com.sajyy.readbook.framework.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

/**
 * Activity基类
 * 提供通用的Activity功能
 */
abstract class BaseActivity<VM : ViewModel> : ComponentActivity() {

    protected lateinit var viewModel: VM

    /**
     * 获取ViewModel的Class
     */
    protected abstract fun getViewModelClass(): Class<VM>

    /**
     * 初始化视图
     */
    protected abstract fun initView()

    /**
     * 初始化数据
     */
    protected open fun initData() {}

    /**
     * 观察数据变化
     */
    protected open fun observeData() {}

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // 初始化ViewModel
        viewModel = ViewModelProvider(this)[getViewModelClass()]
        
        // 初始化视图
        initView()
        
        // 观察数据
        observeData()
        
        // 初始化数据
        initData()
    }
}
