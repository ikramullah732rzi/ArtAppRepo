package com.example.artapp.domina.useCases

import com.example.artapp.data.appState.NetWorkState
import com.example.artapp.data.modles.User
import com.example.artapp.domina.repo.Repo
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class CreateUserUseCase @Inject constructor(private val repo: Repo) {
    suspend fun createUser(user: User): Flow<NetWorkState<String>>{
        return repo.createUser(user)
    }
}