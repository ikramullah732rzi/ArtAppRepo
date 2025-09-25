package com.example.artapp.data.appState



sealed class NetWorkState<out T> {
    object Loading : NetWorkState<Nothing>()
    data class Success<T>(val data: T) : NetWorkState<T>()
    data class Error(val error: String?) : NetWorkState<Nothing>()
}
