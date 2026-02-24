package com.sajyy.readbook.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sajyy.readbook.data.model.Banner
import com.sajyy.readbook.data.model.Novel
import com.sajyy.readbook.data.repository.DiscoverRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * 发现页 ViewModel
 */
class DiscoverViewModel : ViewModel() {
    
    private val repository = DiscoverRepository()
    
    // 加载状态
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()
    
    // 轮播图数据
    private val _banners = MutableStateFlow<List<Banner>>(emptyList())
    val banners: StateFlow<List<Banner>> = _banners.asStateFlow()
    
    // 小说列表数据
    private val _novels = MutableStateFlow<List<Novel>>(emptyList())
    val novels: StateFlow<List<Novel>> = _novels.asStateFlow()
    
    // 错误信息
    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()
    
    init {
        loadDiscoverData()
    }
    
    /**
     * 加载发现页数据
     */
    fun loadDiscoverData() {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                _error.value = null
                
                val data = repository.getDiscoverData()
                _banners.value = data.banners
                _novels.value = data.novels
                
            } catch (e: Exception) {
                _error.value = e.message ?: "加载失败"
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    /**
     * 刷新数据
     */
    fun refresh() {
        loadDiscoverData()
    }
}
