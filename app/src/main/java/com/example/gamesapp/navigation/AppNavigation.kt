package com.example.gamesapp.navigation



import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.gamesapp.ui.screen.GameScreen
import com.example.gamesapp.ui.screen.StartScreen

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "start_screen"
    ) {

        composable("start_screen") {

            StartScreen(
                onPlayClick = {
                    navController.navigate("game_screen")
                }
            )
        }

        composable("game_screen") {
            GameScreen()
        }
    }
}