package com.adebayo.yoyotakehomeassessment.utils

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.fold
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.runBlocking

object TestingClass {

    suspend fun simpleFlow(): Int = flow {
        (1..10).forEach {
            emit(it)
            delay(1000)
        }
    }.filter { data ->
        data % 2 == 0
    }.map {
        it
    }.fold(0) { accumulator, value ->
        accumulator * value
    }
}

fun main() {
    runBlocking {
//        TestingClass.simpleFlow().collectLatest {
//            println("FLOW_RESULT===> $it")
//        }
        println("FLOW_RESULT===> ${TestingClass.simpleFlow()}")
    }
}