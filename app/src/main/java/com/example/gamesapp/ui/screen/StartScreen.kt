package com.example.gamesapp.ui.screen



import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun StartScreen(
    onPlayClick: () -> Unit
) {

    val bg = Brush.verticalGradient(
        colors = listOf(
            Color(0xFF1A1A1A),
            Color(0xFF2E2E2E),
            Color(0xFF121212)
        )
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(bg),

        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "LUDO",
            color = Color.Red,
            fontSize = 46.sp,
            fontWeight = FontWeight.ExtraBold
        )

        Spacer(modifier = Modifier.height(40.dp))

        Button(
            onClick = {
                onPlayClick()
            },

            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Red
            ),

            shape = RoundedCornerShape(14.dp)
        ) {

            Text(
                text = "PLAY GAME",
                color = Color.White,
                fontSize = 18.sp
            )
        }
    }
}