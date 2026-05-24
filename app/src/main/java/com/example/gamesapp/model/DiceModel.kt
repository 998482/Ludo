package com.example.gamesapp.model

import kotlin.random.Random

object DiceModel {
    fun diceRoll():Int{
        return Random.nextInt(1, 7)
    }
}