package com.example.artapp.domina.useCases

import android.net.Uri
import com.example.artapp.data.appState.NetWorkState
import com.example.artapp.domina.repo.Repo
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class UploadImageUseCase @Inject constructor(val repo: Repo) {
    suspend fun uploadImage(uri: Uri): Flow<NetWorkState<String>>{
        return repo.uploadProfileImage(uri)
    }
}