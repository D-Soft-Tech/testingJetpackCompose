package com.adebayo.yoyotakehomeassessment.ui.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.adebayo.yoyotakehomeassessment.domain.model.UserModel
import com.adebayo.yoyotakehomeassessment.ui.events.UsersEvent
import com.adebayo.yoyotakehomeassessment.ui.viewModels.AppViewModel
import kotlinx.coroutines.flow.collectLatest

@Composable
fun UsersListScreen(
    modifier: Modifier = Modifier,
    appViewModel: AppViewModel = hiltViewModel(),
    onNavigate: (UserModel) -> Unit
) {
    val state by appViewModel.users.collectAsStateWithLifecycle()
    LaunchedEffect(Unit) {
        appViewModel.onEvent(UsersEvent.LoadUser)
    }

    LaunchedEffect(Unit) {
        appViewModel.event.collectLatest {
            onNavigate.invoke(it)
        }
    }

    UsersListScreenContent(state, "", {}, modifier, {
        appViewModel.onEvent(UsersEvent.Navigate(it))
    }) {
        appViewModel.onEvent(UsersEvent.LoadUser)
    }
}