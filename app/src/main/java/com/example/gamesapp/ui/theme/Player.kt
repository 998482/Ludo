package com.example.gamesapp.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun Player(position: Int) {

    Column(

        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {

            for (i in 0..15) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .background(
                            if (i == position) Color.Red else Color.Blue
                        )
                )
            }
        }
    }
}