package com.example.myquotes.network

import com.example.myquotes.domain.models.Quote

sealed class NetworkState<T>() {
    class Loading<T> : NetworkState<T>()
    data class SUCCESS<T>(val data: T) : NetworkState<T>()
    data class ERROR<T>(val error: Any) : NetworkState<T>()
}