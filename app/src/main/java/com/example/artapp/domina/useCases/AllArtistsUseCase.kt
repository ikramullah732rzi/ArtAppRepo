package com.example.artapp.domina.useCases

import com.example.artapp.data.appState.NetWorkState
import com.example.artapp.data.modles.User
import com.example.artapp.domina.repo.Repo
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class AllArtistsUseCase @Inject constructor(private val repo: Repo) {
    suspend fun allArtistList(): Flow<NetWorkState<List<User>>>{
        return repo.allArtistList()
    }
}