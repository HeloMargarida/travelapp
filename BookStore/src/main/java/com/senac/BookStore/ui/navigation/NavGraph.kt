package com.senac.BookStore.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.*
import com.senac.BookStore.ui.screens.MenuScreen

@Composable
fun NavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "menu"
    ) {
        composable("menu") {
            MenuScreen()
        }
    }
}