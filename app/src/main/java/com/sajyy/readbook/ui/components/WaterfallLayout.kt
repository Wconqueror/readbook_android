package com.sajyy.readbook.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.sajyy.readbook.data.model.Banner
import com.sajyy.readbook.data.model.Novel

/**
 * 瀑布流布局组件
 * 第一个 item 是轮播图，其余是小说卡片，分两列显示
 */
@Composable
fun WaterfallLayout(
    banners: List<Banner>,
    novels: List<Novel>,
    modifier: Modifier = Modifier,
    onBannerClick: (Banner) -> Unit = {},
    onNovelClick: (Novel) -> Unit = {}
) {
    // 将小说列表分成左右两列
    val leftColumn = novels.filterIndexed { index, _ -> index % 2 == 0 }
    val rightColumn = novels.filterIndexed { index, _ -> index % 2 == 1 }
    
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 16.dp)
    ) {
        // 第一个 item：轮播图
        if (banners.isNotEmpty()) {
            item {
                BannerCarousel(
                    banners = banners,
                    modifier = Modifier.padding(vertical = 12.dp),
                    onBannerClick = onBannerClick
                )
            }
        }
        
        // 瀑布流布局：将小说列表分为两列
        val maxItems = maxOf(leftColumn.size, rightColumn.size)
        items(maxItems) { index ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // 左列
                if (index < leftColumn.size) {
                    NovelCard(
                        novel = leftColumn[index],
                        modifier = Modifier.weight(1f),
                        onClick = onNovelClick
                    )
                } else {
                    Spacer(modifier = Modifier.weight(1f))
                }
                
                // 右列
                if (index < rightColumn.size) {
                    NovelCard(
                        novel = rightColumn[index],
                        modifier = Modifier.weight(1f),
                        onClick = onNovelClick
                    )
                } else {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}
