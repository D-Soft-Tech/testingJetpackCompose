package com.adebayo.yoyotakehomeassessment.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.adebayo.yoyotakehomeassessment.ui.components.CalculatorButton
import com.adebayo.yoyotakehomeassessment.ui.events.CalculatorEvent
import com.adebayo.yoyotakehomeassessment.ui.events.CalculatorOperation
import com.adebayo.yoyotakehomeassessment.ui.states.CalculatorState
import com.adebayo.yoyotakehomeassessment.ui.theme.LightGray
import com.adebayo.yoyotakehomeassessment.ui.theme.MediumGray
import com.adebayo.yoyotakehomeassessment.ui.theme.Orange

@Composable
fun CalculatorScreen(
    state: CalculatorState,
    modifier: Modifier = Modifier,
    onAction: (CalculatorEvent) -> Unit
) {
    Box(
        modifier = modifier.fillMaxSize().padding(10.dp)
    ) {
        Column(
            modifier = modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = state.number1 + (state.operation?.symbol ?: "") + state.number2,
                modifier = modifier
                    .fillMaxWidth()
                    .padding(vertical = 32.dp),
                fontSize = 40.sp,
                fontWeight = FontWeight.Light,
                color = Color.White,
                maxLines = 2,
                textAlign = TextAlign.End
            )

            // Row 1
            Row(
                modifier = modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                CalculatorButton(
                    text = "AC",
                    modifier = modifier
                        .background(color = LightGray)
                        .aspectRatio(2f)
                        .weight(2f)
                ) {
                    onAction.invoke(CalculatorEvent.Clear)
                }

                CalculatorButton(
                    text = "Del",
                    modifier = modifier
                        .background(color = LightGray)
                        .aspectRatio(1f)
                        .weight(1f)
                ) {
                    onAction.invoke(CalculatorEvent.Delete)
                }

                CalculatorButton(
                    text = "/",
                    modifier = modifier
                        .background(color = Orange)
                        .aspectRatio(1f)
                        .weight(1f)
                ) {
                    onAction.invoke(CalculatorEvent.Operation(CalculatorOperation.Divide))
                }
            }

            // Row 2
            Row(
                modifier = modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                CalculatorButton(
                    text = "7",
                    modifier = modifier
                        .background(color = Color.DarkGray)
                        .aspectRatio(1f)
                        .weight(1f)
                ) {
                    onAction.invoke(CalculatorEvent.Number(7))
                }

                CalculatorButton(
                    text = "8",
                    modifier = modifier
                        .background(color = Color.DarkGray)
                        .aspectRatio(1f)
                        .weight(1f)
                ) {
                    onAction.invoke(CalculatorEvent.Number(8))
                }

                CalculatorButton(
                    text = "9",
                    modifier = modifier
                        .background(color = Color.DarkGray)
                        .aspectRatio(1f)
                        .weight(1f)
                ) {
                    onAction.invoke(CalculatorEvent.Number(9))
                }

                CalculatorButton(
                    text = CalculatorOperation.Multiply.symbol,
                    modifier = modifier
                        .background(color = Orange)
                        .aspectRatio(1f)
                        .weight(1f)
                ) {
                    onAction.invoke(CalculatorEvent.Operation(CalculatorOperation.Multiply))
                }
            }

            // Row 3
            Row(
                modifier = modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                CalculatorButton(
                    text = "4",
                    modifier = modifier
                        .background(color = Color.DarkGray)
                        .aspectRatio(1f)
                        .weight(1f)
                ) {
                    onAction.invoke(CalculatorEvent.Number(4))
                }

                CalculatorButton(
                    text = "5",
                    modifier = modifier
                        .background(color = Color.DarkGray)
                        .aspectRatio(1f)
                        .weight(1f)
                ) {
                    onAction.invoke(CalculatorEvent.Number(5))
                }

                CalculatorButton(
                    text = "6",
                    modifier = modifier
                        .background(color = Color.DarkGray)
                        .aspectRatio(1f)
                        .weight(1f)
                ) {
                    onAction.invoke(CalculatorEvent.Number(6))
                }

                CalculatorButton(
                    text = CalculatorOperation.Subtract.symbol,
                    modifier = modifier
                        .background(color = Orange)
                        .aspectRatio(1f)
                        .weight(1f)
                ) {
                    onAction.invoke(CalculatorEvent.Operation(CalculatorOperation.Subtract))
                }
            }

            // Row 4
            Row(
                modifier = modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                CalculatorButton(
                    text = "1",
                    modifier = modifier
                        .background(color = Color.DarkGray)
                        .aspectRatio(1f)
                        .weight(1f)
                ) {
                    onAction.invoke(CalculatorEvent.Number(1))
                }

                CalculatorButton(
                    text = "2",
                    modifier = modifier
                        .background(color = Color.DarkGray)
                        .aspectRatio(1f)
                        .weight(1f)
                ) {
                    onAction.invoke(CalculatorEvent.Number(2))
                }

                CalculatorButton(
                    text = "3",
                    modifier = modifier
                        .background(color = Color.DarkGray)
                        .aspectRatio(1f)
                        .weight(1f)
                ) {
                    onAction.invoke(CalculatorEvent.Number(3))
                }

                CalculatorButton(
                    text = CalculatorOperation.Add.symbol,
                    modifier = modifier
                        .background(color = Orange)
                        .aspectRatio(1f)
                        .weight(1f)
                ) {
                    onAction.invoke(CalculatorEvent.Operation(CalculatorOperation.Add))
                }
            }

            // Row 5
            Row(
                modifier = modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                CalculatorButton(
                    text = "0",
                    modifier = modifier
                        .background(color = Color.DarkGray)
                        .aspectRatio(2f)
                        .weight(2f)
                ) {
                    onAction.invoke(CalculatorEvent.Number(0))
                }

                CalculatorButton(
                    text = ".",
                    modifier = modifier
                        .background(color = Color.DarkGray)
                        .aspectRatio(1f)
                        .weight(1f)
                ) {
                    onAction.invoke(CalculatorEvent.Decimal)
                }

                CalculatorButton(
                    text = "=",
                    modifier = modifier
                        .background(color = Orange)
                        .aspectRatio(1f)
                        .weight(1f)
                ) {
                    onAction.invoke(CalculatorEvent.Calculate)
                }
            }
        }
    }
}

@Preview
@Composable
private fun CalculatorScreenPreview(modifier: Modifier = Modifier) {
    CalculatorScreen(
        CalculatorState(),
        Modifier
            .background(MediumGray),
        {}
    )
}