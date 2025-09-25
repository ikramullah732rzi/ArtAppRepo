package com.example.artapp.domina.useCases

import com.example.artapp.data.appState.NetWorkState
import com.example.artapp.data.modles.PostArtWork
import com.example.artapp.domina.repo.Repo
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ListAllPostUseCase @Inject constructor(private val repo: Repo) {

    suspend fun ListAllPost(): Flow<NetWorkState<List<PostArtWork>>>{
        return repo.listAllPostArtWork()
    }
}