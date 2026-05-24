package com.example.gamesapp.model

data class GameState(
    var diceValue: Int = 1,
    var playerPosition: Int = 0,
    val isRolling: Boolean = false

) {
}