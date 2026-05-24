package com.example.gamesapp.logic

import com.example.gamesapp.model.DiceModel

class GameEngine {
    fun rollDice():Int{
        return DiceModel.diceRoll()
    }
    fun moveToken(playerPosition: Int, diceValue: Int):Int{
       var currentPosition =  playerPosition + diceValue
        return currentPosition
    }
    fun checkWin(position: Int): Boolean {
        return position >= 30   // simple win condition
    }

}