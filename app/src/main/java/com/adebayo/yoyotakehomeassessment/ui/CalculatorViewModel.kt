package com.adebayo.yoyotakehomeassessment.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.adebayo.yoyotakehomeassessment.ui.events.CalculatorEvent
import com.adebayo.yoyotakehomeassessment.ui.events.CalculatorOperation
import com.adebayo.yoyotakehomeassessment.ui.states.CalculatorState
import com.adebayo.yoyotakehomeassessment.utils.AppConstants.ALLOWED_MAX_LENGTH

class CalculatorViewModel : ViewModel() {
    var state by mutableStateOf(CalculatorState())
        private set

    fun onAction(action: CalculatorEvent) {
        when (action) {
            is CalculatorEvent.Number -> enterNumber(action.number)
            is CalculatorEvent.Calculate -> calculate()
            is CalculatorEvent.Clear -> state = CalculatorState()
            is CalculatorEvent.Decimal -> enterDecimal()
            is CalculatorEvent.Delete -> deleteInput()
            is CalculatorEvent.Operation -> performOperation(action.operation)
        }
    }

    private fun performOperation(operation: CalculatorOperation) {
        if (state.number1.isNotBlank() && state.operation == null) {
            state = state.copy(operation = operation)
        }
    }

    private fun deleteInput() {
        when {
            state.number2.isNotBlank() -> {
                state = state.copy(number2 = state.number2.dropLast(1))
            }

            state.operation != null -> state = state.copy(operation = null)
            state.number1.isNotBlank() -> state = state.copy(number1 = state.number1.dropLast(1))
        }
    }

    private fun enterDecimal() {
        when {
            state.operation == null && state.number1.isNotBlank() && state.number1.last() != '.' -> {
                state = state.copy(number1 = state.number1.plus("."))
            }

            state.operation != null && state.number2.isNotBlank() && state.number2.last() != '.' -> {
                state = state.copy(number2 = state.number2.plus("."))
            }
        }
    }

    private fun calculate() {
        val number1 = state.number1.toDoubleOrNull()
        val number2 = state.number2.toDoubleOrNull()

        number1?.let { num1 ->
            number2?.let { num2 ->
                val result = when (state.operation!!) {
                    is CalculatorOperation.Add -> num1 + num2
                    is CalculatorOperation.Multiply -> num1 * num2
                    is CalculatorOperation.Subtract -> num1 - num2
                    is CalculatorOperation.Divide -> num1 / num2
                }
                state = state.copy(
                    number1  = result.toString().take(15),
                    number2 = "",
                    operation = null
                )
            }
        }
    }

    private fun enterNumber(number: Int) {
        when {
            state.operation == null -> {
                if (state.number1.length >= ALLOWED_MAX_LENGTH) {
                    return
                }
                state = state.copy(number1 = state.number1.plus(number.toString()))
            }


            state.operation != null -> {
                if (state.number2.length >= ALLOWED_MAX_LENGTH) {
                    return
                }
                state = state.copy(number2 = state.number2.plus(number.toString()))
            }
        }
    }
}