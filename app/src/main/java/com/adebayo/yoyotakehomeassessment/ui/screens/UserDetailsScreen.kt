package com.adebayo.yoyotakehomeassessment.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.adebayo.yoyotakehomeassessment.R
import com.adebayo.yoyotakehomeassessment.domain.model.UserModel
import com.adebayo.yoyotakehomeassessment.utils.AppConstants.SAMPLE_USER

@Composable
fun UserDetailScreen(user: UserModel, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(color = MaterialTheme.colorScheme.background),
    ) {
        AsyncImage(
            model = "",
            contentDescription = stringResource(R.string.profile_picture),
            contentScale = ContentScale.Crop,
            modifier = modifier
                .padding(top = 20.dp)
                .size(50.dp)
                .clip(CircleShape)
                .border(1.dp, color = Color.Black, shape = CircleShape)
                .align(alignment = Alignment.CenterHorizontally)
        )

        Spacer(modifier = modifier.height(10.dp))

        Text(
            text = user.name,
            fontSize = 22.sp,
            color = Color.Black,
            modifier = modifier.padding(start = 20.dp)
        )
        Spacer(modifier = modifier.height(10.dp))
        Text(
            text = stringResource(R.string.user_id_place_holder, user.id),
            fontSize = 18.sp,
            color = colorResource(R.color.grey),
            modifier = modifier.padding(start = 20.dp)
        )
    }
}

@Preview
@Composable
private fun UserDetailScreenPreview() {
    UserDetailScreen(SAMPLE_USER)
}