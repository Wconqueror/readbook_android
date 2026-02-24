package com.sajyy.readbook.example.viewmodel

import com.sajyy.readbook.example.model.User
import com.sajyy.readbook.example.model.UserListResponse
import com.sajyy.readbook.example.repository.UserRepository
import com.sajyy.readbook.framework.viewmodel.BaseViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * 用户ViewModel示例
 */
class UserViewModel : BaseViewModel() {

    private val repository = UserRepository()

    // 用户列表
    private val _userList = MutableStateFlow<List<User>>(emptyList())
    val userList: StateFlow<List<User>> = _userList.asStateFlow()

    // 当前用户
    private val _currentUser = MutableStateFlow<User?>(null)
    val currentUser: StateFlow<User?> = _currentUser.asStateFlow()

    // 登录状态
    private val _isLoggedIn = MutableStateFlow(false)
    val isLoggedIn: StateFlow<Boolean> = _isLoggedIn.asStateFlow()

    /**
     * 获取用户列表（方式1：使用launchRequest）
     */
    fun getUserList(page: Int = 1, pageSize: Int = 20) {
        launchRequest(
            request = { repository.getUserList(page, pageSize) },
            onSuccess = { response ->
                _userList.value = response.users
            },
            onError = { errorMsg ->
                // 处理错误
                println("获取用户列表失败: $errorMsg")
            }
        )
    }

    /**
     * 获取用户列表（方式2：使用Flow）
     */
    fun getUserListWithFlow(page: Int = 1, pageSize: Int = 20) {
        repository.getUserListFlow(page, pageSize).collectResult(
            onSuccess = { response ->
                if (response is UserListResponse) {
                    _userList.value = response.users
                }
            },
            onError = { errorMsg ->
                println("获取用户列表失败: $errorMsg")
            },
            onLoading = {
                println("正在加载用户列表...")
            }
        )
    }

    /**
     * 获取用户详情
     */
    fun getUserDetail(userId: Int) {
        launchRequest(
            request = { repository.getUserDetail(userId) },
            onSuccess = { user ->
                _currentUser.value = user
            }
        )
    }

    /**
     * 创建用户
     */
    fun createUser(user: User, onSuccess: () -> Unit) {
        launchRequest(
            request = { repository.createUser(user) },
            onSuccess = { createdUser ->
                // 添加到列表
                _userList.value = _userList.value + createdUser
                onSuccess()
            }
        )
    }

    /**
     * 登录
     */
    fun login(username: String, password: String, onSuccess: () -> Unit) {
        launchRequest(
            request = { repository.login(username, password) },
            onSuccess = { loginResponse ->
                _currentUser.value = loginResponse.user
                _isLoggedIn.value = true
                // 保存token
                com.sajyy.readbook.framework.network.interceptor.HeaderInterceptor.setToken(loginResponse.token)
                onSuccess()
            },
            onError = { errorMsg ->
                _isLoggedIn.value = false
                println("登录失败: $errorMsg")
            }
        )
    }

    /**
     * 登出
     */
    fun logout() {
        _currentUser.value = null
        _isLoggedIn.value = false
        com.sajyy.readbook.framework.network.interceptor.HeaderInterceptor.setToken(null)
    }

    /**
     * 重写错误处理
     */
    override fun handleError(error: String) {
        // 可以在这里统一处理错误，比如显示Toast
        println("UserViewModel Error: $error")
    }
}
