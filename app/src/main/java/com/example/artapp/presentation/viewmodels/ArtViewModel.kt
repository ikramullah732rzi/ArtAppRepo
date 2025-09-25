package com.example.artapp.presentation.viewmodels

import android.net.Uri
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.artapp.data.appState.NetWorkState
import com.example.artapp.data.modles.PostArtWork
import com.example.artapp.data.modles.User
import com.example.artapp.domina.useCases.AllArtistsUseCase
import com.example.artapp.domina.useCases.CreateUserUseCase
import com.example.artapp.domina.useCases.ListAllPostUseCase
import com.example.artapp.domina.useCases.LoginUserUseCase
import com.example.artapp.domina.useCases.PostUseCase
import com.example.artapp.domina.useCases.ProfileUseCase
import com.example.artapp.domina.useCases.UploadImageUseCase
import com.google.firebase.auth.FirebaseAuth
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ArtViewModel @Inject constructor(
    private val createUserUseCase: CreateUserUseCase,
    private val loginUserUseCase: LoginUserUseCase,
    private val profileUseCase: ProfileUseCase,
    private val firebaseAuth: FirebaseAuth,
    private val uploadImageUseCase: UploadImageUseCase,
    private val postUseCase: PostUseCase,
    private val  listAllPostUseCase: ListAllPostUseCase,
    private val allArtistsUseCase: AllArtistsUseCase
) : ViewModel() {


    private val _createUserScreenState = MutableStateFlow(CreateUserScreenState())
    val createUserScreenState = _createUserScreenState.asStateFlow()

    private val _loginUserScreenState = MutableStateFlow(CreateUserScreenState())
    val loginUserScreenState = _loginUserScreenState.asStateFlow()

    private val _profileScreenState = MutableStateFlow(ProfileScreenState())
    val profileScreenState = _profileScreenState.asStateFlow()
    private val _uploadImageEventState = MutableStateFlow(UploadImageEventState())
    val uploadImageEventState = _uploadImageEventState.asStateFlow()

    private val _uploadPostEventState = MutableStateFlow(UploadPostEventState())
    val uploadPostEventState = _uploadPostEventState.asStateFlow()

    private val _listAllPostScreenState = MutableStateFlow(ListAllPostScreenState())
    val listAllPostScreenState = _listAllPostScreenState.asStateFlow()

    private val _allArtistScreenState = MutableStateFlow(AllArtistScreenState())
    val allArtistScreenState = _allArtistScreenState.asStateFlow()



    fun createUser(user: User) {
        viewModelScope.launch {
            createUserUseCase.createUser(user).collectLatest {
                when (it) {
                    NetWorkState.Loading -> {
                        _createUserScreenState.value =
                            _createUserScreenState.value.copy(isLoading = true)
                    }

                    is NetWorkState.Error -> {
                        _createUserScreenState.value =
                            _createUserScreenState.value.copy(isLoading = false, error = it.error)
                    }

                    is NetWorkState.Success -> {
                        _createUserScreenState.value =
                            _createUserScreenState.value.copy(isLoading = false, success = it.data)
                    }
                }
            }
        }
    }

    fun loginUser(user: User) {
        viewModelScope.launch {
            loginUserUseCase.loginUser(user).collect {
                when (it) {
                    NetWorkState.Loading -> {
                        _loginUserScreenState.value = CreateUserScreenState(isLoading = true)
                    }

                    is NetWorkState.Error -> {
                        _loginUserScreenState.value =
                            CreateUserScreenState(error = it.error)
                    }

                    is NetWorkState.Success -> {
                        _loginUserScreenState.value =
                            CreateUserScreenState(success = it.data)
                    }
                }
            }
        }
    }

    fun profileDetails() {
        viewModelScope.launch {
            profileUseCase.getProfileDetails().collectLatest {
                when (it) {
                    NetWorkState.Loading -> {
                        _profileScreenState.value = ProfileScreenState(isLoading = true)
                    }

                    is NetWorkState.Error -> {
                        _profileScreenState.value =
                            ProfileScreenState(error = it.error)
                    }

                    is NetWorkState.Success -> {
                        _profileScreenState.value =
                            ProfileScreenState(success = it.data)
                    }
                }
            }
        }
    }
    fun listAllArtist() {
        viewModelScope.launch {
            allArtistsUseCase.allArtistList().collectLatest {
                when (it) {
                    NetWorkState.Loading -> {
                        _allArtistScreenState.value = AllArtistScreenState(isLoading = true)
                    }

                    is NetWorkState.Error -> {
                        _allArtistScreenState.value =
                            AllArtistScreenState(error = it.error)
                    }

                    is NetWorkState.Success -> {
                        _allArtistScreenState.value =
                            AllArtistScreenState(success = it.data)
                    }
                }
            }
        }
    }
    fun singOutUser(){
        firebaseAuth.signOut()
    }

    fun uploadImage(uri: Uri){
        viewModelScope.launch {
            uploadImageUseCase.uploadImage(uri).collectLatest {
                when (it) {
                    NetWorkState.Loading -> {
                        _uploadImageEventState.value = UploadImageEventState(isLoading = true)
                    }

                    is NetWorkState.Error -> {
                        _uploadImageEventState.value =
                            UploadImageEventState(error = it.error)
                    }

                    is NetWorkState.Success -> {
                        Log.d("upload", "Success: from view model  ${it.data}")
                        _uploadImageEventState.value =
                            UploadImageEventState(success = it.data)
                    }
                }
            }
        }
    }

    fun postArtWork(postArtWork: PostArtWork){
        viewModelScope.launch {
            postUseCase.uploadPost(postArtWork).collectLatest {
                when (it) {
                    NetWorkState.Loading -> {
                        _uploadPostEventState.value = UploadPostEventState(isLoading = true)
                    }

                    is NetWorkState.Error -> {
                        _uploadPostEventState.value =
                            UploadPostEventState(error = it.error)
                    }

                    is NetWorkState.Success -> {
                        Log.d("upload", "Success: from view model  ${it.data}")
                        _uploadPostEventState.value =
                            UploadPostEventState(success = it.data)
                    }
                }
            }
        }
    }
    fun resetPostState() {
        _uploadPostEventState.value = UploadPostEventState()
    }
    fun listAllPost(){
        viewModelScope.launch {
            listAllPostUseCase.ListAllPost().collectLatest {
                when (it) {
                    NetWorkState.Loading -> {
                        _listAllPostScreenState.value = ListAllPostScreenState(isLoading = true)
                    }

                    is NetWorkState.Error -> {
                        _listAllPostScreenState.value =
                            ListAllPostScreenState(error = it.error)
                    }

                    is NetWorkState.Success -> {
                        Log.d("upload", "Data  Coming from FireStore ${it.data}")
                        _listAllPostScreenState.value =
                            ListAllPostScreenState(success = it.data)
                    }
                }
            }
        }
    }
}

data class CreateUserScreenState(
    val isLoading: Boolean = false,
    val success: String? = null,
    val error: String? = null
)

// profile Screen State
data class ProfileScreenState(

    val isLoading: Boolean = false,
    val success: User? = null,
    val error: String? = null
)
data class UploadImageEventState(
    val isLoading: Boolean = false,
    val success: String? = null,
    val error: String? = null
)

data class UploadPostEventState(
    val isLoading: Boolean = false,
    val success: String? = null,
    val error: String? = null
)
data class ListAllPostScreenState(
    val isLoading: Boolean = false,
    val success: List<PostArtWork> = emptyList(),
    val error: String? = null
)

data class AllArtistScreenState(
    val isLoading: Boolean = false,
    val success: List<User>? = null,
    val error: String? = null
)

