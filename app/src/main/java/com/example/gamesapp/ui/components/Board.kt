package com.example.gamesapp.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

data class Cell(
    val row: Int,
    val col: Int
)

@Composable
fun Board(
    playerPosition: Int
) {

    val size = 15

    // RED FULL PATH
    val redPath = getRedPath()

    val currentCell =
        redPath[playerPosition % redPath.size]

    Column(
        modifier = Modifier.padding(2.dp)
    ) {

        for (row in 0 until size) {

            Row {

                for (col in 0 until size) {

                    val isPlayer =
                        currentCell.row == row &&
                                currentCell.col == col

                    Box(
                        modifier = Modifier
                            .size(24.dp)
                            .border(
                                1.dp,
                                getBorderColor(row, col)
                            )
                            .background(
                                getCellColor(row, col)
                            ),
                        contentAlignment = Alignment.Center
                    ) {

                        // PLAYER TOKEN
                        if (isPlayer) {

                            Box(
                                modifier = Modifier
                                    .size(14.dp)
                                    .background(
                                        Color.Red,
                                        CircleShape
                                    )
                            )
                        }

                        // HOME TOKENS
                        drawHomeTokens(row, col)
                    }
                }
            }
        }
    }
}

@Composable
fun drawHomeTokens(
    row: Int,
    col: Int
) {

    if (
        isRedHomeTokenPlace(row, col) ||
        isGreenHomeTokenPlace(row, col) ||
        isBlueHomeTokenPlace(row, col) ||
        isYellowHomeTokenPlace(row, col)
    ) {

        Box(
            modifier = Modifier
                .size(10.dp)
                .background(
                    Color.White,
                    CircleShape
                )
        )
    }
}

fun getRedPath(): List<Cell> {

    return listOf(

        // START RIGHT
        Cell(6,1),
        Cell(6,2),
        Cell(6,3),
        Cell(6,4),
        Cell(6,5),

        // MOVE UP
        Cell(5,6),
        Cell(4,6),
        Cell(3,6),
        Cell(2,6),
        Cell(1,6),
        Cell(0,6),

        // TOP CROSS
        Cell(0,7),

        // MOVE DOWN
        Cell(1,8),
        Cell(2,8),
        Cell(3,8),
        Cell(4,8),
        Cell(5,8),

        // RIGHT SIDE
        Cell(6,9),
        Cell(6,10),
        Cell(6,11),
        Cell(6,12),
        Cell(6,13),
        Cell(6,14),

        // DOWN TURN
        Cell(7,14),

        // MOVE LEFT
        Cell(8,14),

        // DOWN SIDE
        Cell(8,13),
        Cell(8,12),
        Cell(8,11),
        Cell(8,10),
        Cell(8,9),

        // BOTTOM
        Cell(9,8),
        Cell(10,8),
        Cell(11,8),
        Cell(12,8),
        Cell(13,8),
        Cell(14,8),

        // LEFT TURN
        Cell(14,7),

        // MOVE UP
        Cell(13,6),
        Cell(12,6),
        Cell(11,6),
        Cell(10,6),
        Cell(9,6),

        // LEFT SIDE
        Cell(8,5),
        Cell(8,4),
        Cell(8,3),
        Cell(8,2),
        Cell(8,1),

        // FINAL UP
        Cell(8,0),

        // RETURN TO START
        Cell(7,0),

        // RED HOME ENTRY
        Cell(7,1),
        Cell(7,2),
        Cell(7,3),
        Cell(7,4),
        Cell(7,5),
        Cell(7,6)
    )
}

fun getCellColor(
    row: Int,
    col: Int
): Color {

    // RED HOME
    if (row < 6 && col < 6) {
        return Color.Red
    }

    // GREEN HOME
    if (row < 6 && col > 8) {
        return Color.Green
    }

    // BLUE HOME
    if (row > 8 && col < 6) {
        return Color.Blue
    }

    // YELLOW HOME
    if (row > 8 && col > 8) {
        return Color.Yellow
    }

    // CENTER
    if (row in 6..8 && col in 6..8) {
        return Color.LightGray
    }

    // PATH
    if (row in 6..8 || col in 6..8) {
        return Color.White
    }

    return Color.White
}

fun getBorderColor(
    row: Int,
    col: Int
): Color {

    val isHomeArea =

        (row < 6 && col < 6) ||
                (row < 6 && col > 8) ||
                (row > 8 && col < 6) ||
                (row > 8 && col > 8)

    return if (isHomeArea) {

        Color.Transparent

    } else {

        Color.Black
    }
}

fun isRedHomeTokenPlace(
    row: Int,
    col: Int
): Boolean {

    return (
            (row == 1 && col == 1) ||
                    (row == 1 && col == 4) ||
                    (row == 4 && col == 1) ||
                    (row == 4 && col == 4)
            )
}

fun isGreenHomeTokenPlace(
    row: Int,
    col: Int
): Boolean {

    return (
            (row == 1 && col == 10) ||
                    (row == 1 && col == 13) ||
                    (row == 4 && col == 10) ||
                    (row == 4 && col == 13)
            )
}

fun isBlueHomeTokenPlace(
    row: Int,
    col: Int
): Boolean {

    return (
            (row == 10 && col == 1) ||
                    (row == 10 && col == 4) ||
                    (row == 13 && col == 1) ||
                    (row == 13 && col == 4)
            )
}

fun isYellowHomeTokenPlace(
    row: Int,
    col: Int
): Boolean {

    return (
            (row == 10 && col == 10) ||
                    (row == 10 && col == 13) ||
                    (row == 13 && col == 10) ||
                    (row == 13 && col == 13)
            )
}