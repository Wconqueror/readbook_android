package com.sajyy.readbook.data.repository

import com.sajyy.readbook.data.model.Banner
import com.sajyy.readbook.data.model.DiscoverData
import com.sajyy.readbook.data.model.Novel
import kotlinx.coroutines.delay

/**
 * 发现页 Repository
 */
class DiscoverRepository {
    
    /**
     * 获取发现页数据
     */
    suspend fun getDiscoverData(): DiscoverData {
        // 模拟网络延迟
        delay(1000)
        
        return DiscoverData(
            banners = getMockBanners(),
            novels = getMockNovels()
        )
    }
    
    /**
     * 模拟轮播图数据
     */
    private fun getMockBanners(): List<Banner> {
        return listOf(
            Banner(
                id = "1",
                imageUrl = "https://picsum.photos/800/400?random=1",
                title = "热门推荐1",
                linkUrl = ""
            ),
            Banner(
                id = "2",
                imageUrl = "https://picsum.photos/800/400?random=2",
                title = "热门推荐2",
                linkUrl = ""
            ),
            Banner(
                id = "3",
                imageUrl = "https://picsum.photos/800/400?random=3",
                title = "热门推荐3",
                linkUrl = ""
            )
        )
    }
    
    /**
     * 模拟小说数据
     */
    private fun getMockNovels(): List<Novel> {
        return (1..20).map { index ->
            Novel(
                id = index.toString(),
                title = "小说标题 $index",
                author = "作者$index",
                coverUrl = "https://picsum.photos/300/${300 + (index % 5) * 50}?random=$index",
                description = "这是小说 $index 的简介，内容精彩${if (index % 3 == 0) "，剧情跌宕起伏，引人入胜" else ""}",
                category = listOf("玄幻", "都市", "仙侠", "科幻", "历史")[index % 5],
                readCount = "${(index * 123).toFloat()}万",
                updateTime = "${index}小时前",
                rating = 4.0f + (index % 10) * 0.1f
            )
        }
    }
}
