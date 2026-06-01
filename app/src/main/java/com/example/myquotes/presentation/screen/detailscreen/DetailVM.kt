package com.example.myquotes.presentation.screen.detailscreen

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myquotes.domain.models.AllQuoteDC
import com.example.myquotes.domain.usecasses.GetSingleUseCase
import com.example.myquotes.network.NetworkState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject

@HiltViewModel
class DetailVM @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val singleUseCase: GetSingleUseCase
) : ViewModel() {

    val singleQuote = MutableStateFlow<NetworkState<AllQuoteDC.Quote?>>(NetworkState.Loading())

    init {
        getSingleQuote(savedStateHandle.get<String>("id") ?: "")
    }

    private fun getSingleQuote(id: String) {
        singleQuote.tryEmit(NetworkState.Loading())
        singleUseCase(id = id).onEach {
            singleQuote.tryEmit(NetworkState.SUCCESS(it))
        }.launchIn(viewModelScope)
    }

}