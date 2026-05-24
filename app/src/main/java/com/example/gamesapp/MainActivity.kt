package com.example.gamesapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize

import androidx.compose.material3.Scaffold

import androidx.compose.ui.Modifier
import com.example.gamesapp.navigation.AppNavigation
import com.example.gamesapp.ui.screen.GameScreen
import com.example.gamesapp.ui.theme.DiceRollerScreen


import com.example.gamesapp.ui.theme.GamesAppTheme
import com.example.gamesapp.ui.theme.Player


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GamesAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AppNavigation()
                }
            }
        }
    }
}

