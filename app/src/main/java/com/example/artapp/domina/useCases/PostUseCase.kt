package com.example.artapp.domina.useCases

import com.example.artapp.data.appState.NetWorkState
import com.example.artapp.data.modles.PostArtWork
import com.example.artapp.domina.repo.Repo
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

    class PostUseCase @Inject constructor(private val repo: Repo){
    suspend fun uploadPost(postArtWork: PostArtWork): Flow<NetWorkState<String>>{
        return repo.uploadPost(postArtWork)
    }
}