package com.adebayo.yoyotakehomeassessment.ui.states

import com.adebayo.yoyotakehomeassessment.ui.events.CalculatorOperation

data class CalculatorState(
    val number1: String = "",
    val number2: String = "",
    val operation: CalculatorOperation? = null
)