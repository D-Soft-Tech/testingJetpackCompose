package com.adebayo.yoyotakehomeassessment.ui.viewModels

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.adebayo.yoyotakehomeassessment.data.local.UserFileReader
import com.adebayo.yoyotakehomeassessment.di.qualifiers.IoDispatcher
import com.adebayo.yoyotakehomeassessment.domain.model.UserModel
import com.adebayo.yoyotakehomeassessment.domain.useCases.GetUsersUseCase
import com.adebayo.yoyotakehomeassessment.ui.events.UsersEvent
import com.adebayo.yoyotakehomeassessment.ui.states.UserListState
import com.google.gson.Gson
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.coroutines.CoroutineContext

@HiltViewModel
class AppViewModel @Inject constructor(
    private val getUsersUseCase: GetUsersUseCase,
    @IoDispatcher private val ioDispatcher: CoroutineContext,
    private val userFile: UserFileReader
): ViewModel() {

    init {
        userFile.loadDataFromFile()
    }

    private val _users: MutableStateFlow<UserListState> = MutableStateFlow(UserListState())
    val users: StateFlow<UserListState> = _users.asStateFlow()

    private val _event: MutableSharedFlow<UserModel> = MutableSharedFlow()
    val event: SharedFlow<UserModel> = _event.asSharedFlow()

    private fun getUsers() {
        viewModelScope.launch(ioDispatcher) {
            getUsersUseCase.invoke().collectLatest {
                Log.d("CHECK===>", Gson().toJson(it))
                _users.update { it }
            }
        }
    }

    fun onEvent(usersEvent: UsersEvent) {
        when(usersEvent){
            is UsersEvent.LoadUser -> getUsers()
            is UsersEvent.Navigate -> {
                viewModelScope.launch {
                    _event.emit(usersEvent.userModel)
                }
            }
        }
    }
}