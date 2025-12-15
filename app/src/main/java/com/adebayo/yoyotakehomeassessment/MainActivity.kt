package com.adebayo.yoyotakehomeassessment

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.adebayo.yoyotakehomeassessment.ui.AppNavigation
import com.adebayo.yoyotakehomeassessment.ui.CalculatorViewModel
import com.adebayo.yoyotakehomeassessment.ui.screens.CalculatorScreen
import com.adebayo.yoyotakehomeassessment.ui.theme.MediumGray
import com.adebayo.yoyotakehomeassessment.ui.theme.YoyoTakeHomeAssessmentTheme
import com.adebayo.yoyotakehomeassessment.ui.viewModels.AppViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlin.math.max

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            YoyoTakeHomeAssessmentTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val aa = Modifier.padding(innerPadding)
//                    CalculatorScreen(
//                        state,
//                        Modifier
//                            .background(MediumGray),
//                        viewModel::onAction
//                    )
                    AppNavigation()
                }
            }
        }
    }

    fun aaa(): Nothing {
        throw IllegalArgumentException()
    }

    fun getHourGlassSum(arr: Array<Array<Int>>): Int {
        var sum = Int.MIN_VALUE
        for (row in 0 until arr.size - 2) {
            for (column in 0 until arr.size - 2) {
                arr[row][column] =
                    arr[row][column] + arr[row][column + 1] + arr[row][column + 2] + arr[row + 1][column + 2] + arr[row + 2][column] + arr[row + 2][column + 1] + arr[row + 2][column + 2]
            }
        }
        for (row in 0 until arr.size - 2) {
            for (column in 0 until arr.size - 2) {
                sum = max(sum, arr[row][column])
            }
        }
        return aaa()
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    YoyoTakeHomeAssessmentTheme {
        Greeting("Android")
    }
}