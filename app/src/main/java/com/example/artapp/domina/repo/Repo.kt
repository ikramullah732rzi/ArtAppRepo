package com.example.artapp.domina.repo

import android.net.Uri
import com.example.artapp.data.appState.NetWorkState
import com.example.artapp.data.modles.PostArtWork
import com.example.artapp.data.modles.User
import kotlinx.coroutines.flow.Flow

interface Repo {

    suspend fun createUser(user: User): Flow<NetWorkState<String>>
    suspend fun loginUser(user: User): Flow<NetWorkState<String>>

    suspend fun profileDetails(): Flow<NetWorkState<User>>

    suspend fun uploadProfileImage(uri: Uri): Flow<NetWorkState<String>>

    suspend fun uploadPost(postArtWork: PostArtWork): Flow<NetWorkState<String>>
    suspend fun listAllPostArtWork(): Flow<NetWorkState<List<PostArtWork>>>

    suspend fun allArtistList(): Flow<NetWorkState<List<User>>>
}