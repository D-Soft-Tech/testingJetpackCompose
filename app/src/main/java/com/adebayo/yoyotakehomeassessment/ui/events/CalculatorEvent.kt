package com.adebayo.yoyotakehomeassessment.ui.events

sealed class CalculatorEvent {
    data class Number(val number: Int) : CalculatorEvent()
    data object Clear : CalculatorEvent()
    object Delete : CalculatorEvent()
    object Decimal : CalculatorEvent()
    object Calculate : CalculatorEvent()
    data class Operation(val operation: CalculatorOperation) : CalculatorEvent()
}