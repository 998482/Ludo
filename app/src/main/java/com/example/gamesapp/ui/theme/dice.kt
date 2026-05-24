package com.example.gamesapp.ui.theme

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gamesapp.R
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.random.Random

@Composable
fun DiceRollerScreen() {

    var diceNumber by remember { mutableStateOf(1) }
    var playerPosition by remember { mutableStateOf(0) }
    var rotation by remember { mutableStateOf(0f) }

    val scope = rememberCoroutineScope()

    val animatedRotation by animateFloatAsState(
        targetValue = rotation,
        animationSpec = tween(800),
        label = ""
    )

    val diceImage = when (diceNumber) {
        1 -> R.drawable.dice1
        2 -> R.drawable.dice2
        3 -> R.drawable.dice3
        4 -> R.drawable.dice4
        5 -> R.drawable.dice5
        else -> R.drawable.dice6
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Dice Roller Game",
            color = Color.White,
            fontSize = 30.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        // PLAYER UI
        Player(playerPosition)

        Spacer(modifier = Modifier.height(30.dp))

        // DICE IMAGE
        Image(
            painter = painterResource(id = diceImage),
            contentDescription = null,
            modifier = Modifier
                .size(180.dp)
                .rotate(animatedRotation)
        )

        Spacer(modifier = Modifier.height(30.dp))

        // BUTTON
        Button(
            onClick = {

                scope.launch {

                    // dice animation
                    repeat(10) {
                        diceNumber = Random.nextInt(1, 7)
                        rotation += 360f
                        delay(80)
                    }
                    var steps = diceNumber
                    repeat(steps) {
                        playerPosition = (playerPosition + 1) % 16
                        delay(400)

                    }


                }
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF6200EE)
            )
        ) {
            Text("Roll Dice", fontSize = 20.sp, color = Color.White)
        }

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Position: $playerPosition",
            color = Color.White,
            fontSize = 18.sp
        )
    }
}