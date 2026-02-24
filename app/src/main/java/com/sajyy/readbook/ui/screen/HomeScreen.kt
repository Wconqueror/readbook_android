package com.sajyy.readbook.ui.screen

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch
import com.sajyy.readbook.ui.components.WaterfallLayout
import com.sajyy.readbook.ui.viewmodel.DiscoverViewModel

/**
 * 首页屏幕 - 包含顶部 Tab 切换和横向滑动
 */
@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun HomeScreen() {
    val tabs = listOf("发现", "故事", "小说")
    val pagerState = rememberPagerState(pageCount = { tabs.size })
    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        // 顶部 AppBar，包含 Tab 和搜索按钮
        TopAppBar(
            title = {
                // Tab 按钮区域
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Start,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    tabs.forEachIndexed { index, title ->
                        HomeTab(
                            text = title,
                            selected = pagerState.currentPage == index,
                            onClick = {
                                scope.launch {
                                    pagerState.animateScrollToPage(index)
                                }
                            }
                        )
                    }
                }
            },
            actions = {
                // 搜索按钮
                IconButton(onClick = { /* TODO: 打开搜索页面 */ }) {
                    Icon(
                        imageVector = Icons.Filled.Search,
                        contentDescription = "搜索",
                        tint = Color.Black
                    )
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Color.White
            )
        )

        // 横向滑动的 Pager
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxSize()
        ) { page ->
            when (page) {
                0 -> DiscoverContent()
                1 -> StoryContent()
                2 -> NovelContent()
            }
        }
    }
}

/**
 * 自定义 Tab 按钮
 */
@Composable
fun HomeTab(
    text: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    TextButton(
        onClick = onClick,
        modifier = Modifier.padding(horizontal = 4.dp)
    ) {
        Text(
            text = text,
            fontSize = if (selected) 20.sp else 16.sp,
            fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal,
            color = if (selected) Color.Black else Color.Gray
        )
    }
}

/**
 * 发现页内容
 */
@Composable
fun DiscoverContent() {
    val viewModel: DiscoverViewModel = androidx.lifecycle.viewmodel.compose.viewModel()
    val banners by viewModel.banners.collectAsState()
    val novels by viewModel.novels.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()
    
    Box(modifier = Modifier.fillMaxSize()) {
        when {
            isLoading && novels.isEmpty() -> {
                // 加载中
                CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.Center)
                )
            }
            error != null && novels.isEmpty() -> {
                // 错误状态
                Column(
                    modifier = Modifier.align(Alignment.Center),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = error ?: "加载失败",
                        color = Color.Gray
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    TextButton(onClick = { viewModel.refresh() }) {
                        Text("重试")
                    }
                }
            }
            else -> {
                // 显示内容
                WaterfallLayout(
                    banners = banners,
                    novels = novels,
                    onBannerClick = { banner ->
                        // TODO: 处理轮播图点击
                    },
                    onNovelClick = { novel ->
                        // TODO: 处理小说点击
                    }
                )
            }
        }
    }
}

/**
 * 故事页内容
 */
@Composable
fun StoryContent() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "故事",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "这里将显示故事内容",
                fontSize = 14.sp,
                color = Color.Gray
            )
        }
    }
}

/**
 * 小说页内容
 */
@Composable
fun NovelContent() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "小说",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "这里将显示小说列表",
                fontSize = 14.sp,
                color = Color.Gray
            )
        }
    }
}
