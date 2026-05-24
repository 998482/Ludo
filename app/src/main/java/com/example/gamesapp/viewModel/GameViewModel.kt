package com.example.gamesapp.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gamesapp.logic.GameEngine
import com.example.gamesapp.model.GameState
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class GameViewModel : ViewModel() {

    private val engine = GameEngine()

    var _state = MutableStateFlow(
        GameState()
    )

    val state: StateFlow<GameState> = _state

    fun onRollDice() {

        viewModelScope.launch {

            _state.value = _state.value.copy(
                isRolling = true
            )

            // FAKE FAST ROLLING EFFECT
            repeat(8) {

                delay(80)

                _state.value = _state.value.copy(
                    diceValue = (1..6).random()
                )
            }

            val finalDice = engine.rollDice()

            var currentPosition =
                _state.value.playerPosition

            _state.value = _state.value.copy(
                diceValue = finalDice,
                isRolling = false
            )

            repeat(finalDice) {

                delay(300)

                currentPosition = engine.moveToken(
                    currentPosition,
                    1
                )

                _state.value = _state.value.copy(
                    playerPosition = currentPosition
                )
            }

            if (engine.checkWin(currentPosition)) {

                println("Player Wins!")
            }
        }
    }
}





