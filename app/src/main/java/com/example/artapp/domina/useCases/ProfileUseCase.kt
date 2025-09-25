package com.example.artapp.domina.useCases

import android.util.Log
import com.example.artapp.data.appState.NetWorkState
import com.example.artapp.data.modles.User
import com.example.artapp.domina.repo.Repo
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.collectLatest
import javax.inject.Inject

class ProfileUseCase  @Inject constructor(private val repo: Repo){
    suspend fun getProfileDetails(): Flow<NetWorkState<User>>{
        return repo.profileDetails()
    }
}