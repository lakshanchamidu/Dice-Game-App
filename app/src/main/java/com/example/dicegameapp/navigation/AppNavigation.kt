package com.example.dicegameapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.dicegameapp.ui.theme.AboutScreen
import com.example.dicegameapp.ui.theme.GameScreen
import com.example.dicegameapp.ui.theme.HomeScreen

@Composable
fun AppNavigation() {
    val navController: NavHostController = rememberNavController()

    NavHost(navController = navController, startDestination = "home") {
        composable("home") { HomeScreen(navController) }
        composable("about") { AboutScreen(navController) }
        composable("game") { GameScreen(navController) }
    }
}
