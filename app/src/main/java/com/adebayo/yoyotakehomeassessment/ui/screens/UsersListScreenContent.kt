package com.adebayo.yoyotakehomeassessment.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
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
import com.adebayo.yoyotakehomeassessment.ui.states.UserListState
import com.adebayo.yoyotakehomeassessment.ui.theme.YoyoTakeHomeAssessmentTheme
import com.adebayo.yoyotakehomeassessment.utils.AppConstants.SAMPLE_USER
import com.adebayo.yoyotakehomeassessment.utils.AppConstants.SAMPLE_USER_LIST

@Composable
fun UsersListScreenContent(
    state: UserListState,
    searchQuery: String,
    onSearchUser: (String) -> Unit,
    modifier: Modifier = Modifier,
    onClick: (UserModel) -> Unit,
    onLoadUser: () -> Unit
) {
    when {
        state.isLoading -> {
            Column(
                modifier = modifier
                    .fillMaxSize()
                    .background(color = colorResource(R.color.bg_color)),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                CircularProgressIndicator()
                Spacer(modifier = modifier.height(30.dp))
                Text(text = stringResource(R.string.loading))
            }
        }

        state.error != null && state.error.isNotBlank() -> {
            Column(
                modifier = modifier
                    .fillMaxSize()
                    .background(color = colorResource(R.color.bg_color)),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(text = state.error)
                Spacer(modifier = modifier.height(30.dp))
                Button(
                    onClick = {
                        onLoadUser.invoke()
                    }
                ) {
                    Text(text = stringResource(R.string.retry))
                }
            }
        }

        state.data.isNotEmpty() -> {
            UserListContent(
                searchQuery,
                { onSearchUser.invoke(it) },
                state.data,
                { onClick.invoke(it) })
        }
    }
}

@Composable
fun UserListContent(
    searchQuery: String,
    onSearchUser: (String) -> Unit,
    users: List<UserModel>,
    onClick: (UserModel) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(color = colorResource(R.color.bg_color))
    ) {
        OutlinedTextField(
            value = searchQuery,
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = null,
                    modifier = modifier
                )
            },
            onValueChange = {
                onSearchUser.invoke(it)
            },
            colors = TextFieldDefaults.colors(focusedTextColor = MaterialTheme.colorScheme.onBackground),
            modifier = modifier
                .fillMaxWidth()
                .padding(start = 5.dp, end = 5.dp, top = 20.dp)
        )

        Spacer(modifier = modifier.height(10.dp))

        Box(modifier = modifier.weight(1f)) {
            LazyColumn(modifier = modifier, contentPadding = PaddingValues(vertical = 4.dp)) {
                items(users) {
                    UserComposable(it, modifier) {
                        onClick.invoke(it)
                    }
                }
            }
        }
    }
}

@Preview
@Composable
private fun UsersListScreenPreview() {
    YoyoTakeHomeAssessmentTheme {
        UsersListScreenContent(
            UserListState(true, null, emptyList()),
            "", {}, Modifier, {}
        ) {

        }
    }
}

@Composable
fun UserComposable(
    userModel: UserModel,
    modifier: Modifier = Modifier,
    onClick: (UserModel) -> Unit
) {
    Card(
        modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp, horizontal = 10.dp),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = modifier.padding(10.dp)) {
            AsyncImage(
                model = userModel.profileImageUrl,
                contentDescription = stringResource(R.string.profile_picture),
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(50.dp)
                    .clip(CircleShape)
                    .border(1.dp, color = Color.Black, shape = CircleShape)
            )

            Spacer(modifier.width(20.dp))

            Column {
                Text(text = userModel.username, fontSize = 14.sp, color = Color.Black)
                Spacer(modifier = modifier.height(5.dp))
                Text(
                    text = stringResource(R.string.user_id_place_holder, userModel.id),
                    fontSize = 14.sp,
                    color = colorResource(R.color.grey)
                )
            }

            Spacer(modifier = modifier.weight(1f))

            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = stringResource(R.string.go),
                modifier = modifier
                    .clickable {
                        onClick.invoke(userModel)
                    }
            )
        }
    }
}

// @Preview(showBackground = true)
@Composable
private fun UserCardPreview() {
    YoyoTakeHomeAssessmentTheme {
        UserComposable(SAMPLE_USER) {
        }
    }
}