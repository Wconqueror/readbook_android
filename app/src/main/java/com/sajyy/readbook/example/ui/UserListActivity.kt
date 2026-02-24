package com.sajyy.readbook.example.ui

import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.lifecycleScope
import com.sajyy.readbook.example.model.User
import com.sajyy.readbook.example.viewmodel.UserViewModel
import com.sajyy.readbook.framework.ui.BaseActivity
import kotlinx.coroutines.launch

/**
 * 使用BaseActivity的示例
 */
@OptIn(ExperimentalMaterial3Api::class)
class UserListActivity : BaseActivity<UserViewModel>() {

    override fun getViewModelClass(): Class<UserViewModel> {
        return UserViewModel::class.java
    }

    override fun initView() {
        setContent {
            MaterialTheme {
                UserListScreen()
            }
        }
    }

    override fun observeData() {
        // 观察加载状态
        lifecycleScope.launch {
            viewModel.loading.collect { isLoading ->
                // 可以在这里显示全局的加载对话框
                println("Loading: $isLoading")
            }
        }

        // 观察错误信息
        lifecycleScope.launch {
            viewModel.error.collect { error ->
                error?.let {
                    // 可以在这里显示Toast或Snackbar
                    println("Error: $it")
                }
            }
        }
    }

    override fun initData() {
        // 加载初始数据
        viewModel.getUserList()
    }

    @Composable
    private fun UserListScreen() {
        val userList by viewModel.userList.collectAsState()
        val loading by viewModel.loading.collectAsState()
        val error by viewModel.error.collectAsState()

        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("用户列表") }
                )
            },
            floatingActionButton = {
                FloatingActionButton(
                    onClick = { viewModel.getUserList() }
                ) {
                    Text("刷新")
                }
            }
        ) { paddingValues ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
            ) {
                when {
                    loading -> {
                        CircularProgressIndicator(
                            modifier = Modifier.align(Alignment.Center)
                        )
                    }
                    error != null -> {
                        ErrorContent(
                            error = error!!,
                            onRetry = {
                                viewModel.clearError()
                                viewModel.getUserList()
                            },
                            modifier = Modifier.align(Alignment.Center)
                        )
                    }
                    userList.isEmpty() -> {
                        EmptyContent(
                            modifier = Modifier.align(Alignment.Center)
                        )
                    }
                    else -> {
                        UserListContent(
                            users = userList,
                            onUserClick = { user ->
                                viewModel.getUserDetail(user.id)
                            }
                        )
                    }
                }
            }
        }
    }

    @Composable
    private fun UserListContent(
        users: List<User>,
        onUserClick: (User) -> Unit
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(users) { user ->
                UserCard(
                    user = user,
                    onClick = { onUserClick(user) }
                )
            }
        }
    }

    @Composable
    private fun UserCard(
        user: User,
        onClick: () -> Unit
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            onClick = onClick,
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // 头像占位符
                Surface(
                    modifier = Modifier.size(48.dp),
                    shape = MaterialTheme.shapes.medium,
                    color = MaterialTheme.colorScheme.primaryContainer
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = user.name.first().toString(),
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                }

                Spacer(modifier = Modifier.width(16.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = user.name,
                        style = MaterialTheme.typography.titleMedium
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = user.email,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }

    @Composable
    private fun ErrorContent(
        error: String,
        onRetry: () -> Unit,
        modifier: Modifier = Modifier
    ) {
        Column(
            modifier = modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "😕",
                style = MaterialTheme.typography.displayLarge
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = error,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.error
            )
            Spacer(modifier = Modifier.height(24.dp))
            Button(onClick = onRetry) {
                Text("重试")
            }
        }
    }

    @Composable
    private fun EmptyContent(modifier: Modifier = Modifier) {
        Column(
            modifier = modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "📭",
                style = MaterialTheme.typography.displayLarge
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "暂无数据",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
