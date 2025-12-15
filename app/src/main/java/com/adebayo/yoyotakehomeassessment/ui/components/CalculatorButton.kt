package com.adebayo.yoyotakehomeassessment.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp

@Composable
fun CalculatorButton(
    text: String,
    modifier: Modifier = Modifier,
    onClick: (String) -> Unit,
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .clip(CircleShape)
            .clickable {
                onClick.invoke(text)
            }
            .then(modifier)
    ) {
        Text(
            text = text,
            color = Color.White,
            fontSize = 36.sp
        )
    }
}

@Composable
@Preview
fun CalculatorButtonPreview(modifier: Modifier = Modifier) {
    CalculatorButton("5") {}
}