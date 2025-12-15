package com.adebayo.yoyotakehomeassessment.domain.useCases

import com.adebayo.yoyotakehomeassessment.domain.model.UserModel
import com.adebayo.yoyotakehomeassessment.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetUsersUseCase @Inject constructor(
    private val userRepository: UserRepository
) {
    operator fun invoke(): Flow<List<UserModel>> = userRepository.getUsers()
}