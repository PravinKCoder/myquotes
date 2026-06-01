package com.example.myquotes.presentation.screen.homescreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myquotes.domain.models.AllQuoteDC
import com.example.myquotes.domain.models.HomeQuotesDC
import com.example.myquotes.domain.usecasses.AllQuoteUseCases
import com.example.myquotes.domain.usecasses.RandomUseCases
import com.example.myquotes.network.NetworkState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject

@HiltViewModel
class HomeVM @Inject constructor(
    private val allQuoteUseCases: AllQuoteUseCases,
    private val randomUseCases: RandomUseCases
) : ViewModel() {
    // we use Mutable because not any can change set private we can not modify quote we assign state another to public to access
    /*  private val _quote = MutableStateFlow<NetworkState>(NetworkState.Loading)
      val quote: StateFlow<NetworkState> = _quote.asStateFlow()*/

    // here we make public we can access using set we cant not modify only access using getter public
    /*    var quoteData = MutableStateFlow<NetworkState<HomeQuotesDC>>(NetworkState.Loading())
            private set*/
    private val _quoteData = MutableStateFlow<NetworkState<HomeQuotesDC>>(NetworkState.Loading())

    val quoteData = _quoteData.asStateFlow()

    init {
        getQuotes()
    }

    private fun getQuotes() {
        allQuoteUseCases()
            .combine(randomUseCases()) { allQuotes, randomQuote ->

                NetworkState.SUCCESS(
                    HomeQuotesDC(
                        randomQuote = randomQuote,
                        allQuoteList = allQuotes
                    )
                )
            }
            .onEach {
                _quoteData.value = it
            }
            .catch {
                _quoteData.value =
                    NetworkState.ERROR(it.message ?: "Unknown Error")
            }
            .launchIn(viewModelScope)
    }
}
