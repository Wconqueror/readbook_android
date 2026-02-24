package com.sajyy.readbook.ui.navigation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.sajyy.readbook.ui.screen.BookshelfScreen
import com.sajyy.readbook.ui.screen.HomeScreen
import com.sajyy.readbook.ui.screen.ProfileScreen
import com.sajyy.readbook.ui.screen.PublishScreen
import com.sajyy.readbook.ui.screen.SquareScreen

/**
 * 导航图配置
 */
@Composable
fun NavigationGraph(
    navController: NavHostController,
    paddingValues: PaddingValues
) {
    NavHost(
        navController = navController,
        startDestination = BottomNavItem.Home.route,
        modifier = Modifier.padding(paddingValues)
    ) {
        composable(BottomNavItem.Home.route) {
            HomeScreen()
        }
        
        composable(BottomNavItem.Square.route) {
            SquareScreen()
        }
        
        composable(BottomNavItem.Publish.route) {
            PublishScreen()
        }
        
        composable(BottomNavItem.Bookshelf.route) {
            BookshelfScreen()
        }
        
        composable(BottomNavItem.Profile.route) {
            ProfileScreen()
        }
    }
}
