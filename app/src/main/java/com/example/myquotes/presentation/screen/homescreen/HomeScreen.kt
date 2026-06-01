package com.example.myquotes.presentation.screen.homescreen

import android.util.Log
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.myquotes.network.NetworkState
import com.example.myquotes.presentation.component.AppProgressBar
import com.example.myquotes.presentation.component.ToolBarComponent
import com.example.myquotes.presentation.screen.homescreen.component.HomeBody

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    homeVM: HomeVM = hiltViewModel(),
    onClick: (id: String) -> Unit
) {
    var state = homeVM.quoteData.collectAsStateWithLifecycle().value
    Scaffold(
        modifier = Modifier
            .fillMaxSize(),
        topBar = {
            ToolBarComponent(title = "Home", showBackButton = true)
        }
    ) {
        Box(
            modifier = Modifier
                .padding(it)
                .fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Log.d("TAG", "HomeScreen: " + state)
            when (state) {
                is NetworkState.Loading -> {
                    AppProgressBar()
                }

                is NetworkState.SUCCESS -> {
                    HomeBody(state.data, onClick = onClick)
                }

                is NetworkState.ERROR -> {}
            }
        }
    }
}

@Preview(showSystemUi = true, showBackground = true)
@Composable
fun HomeScreenPreview() {
    HomeScreen {}
}

