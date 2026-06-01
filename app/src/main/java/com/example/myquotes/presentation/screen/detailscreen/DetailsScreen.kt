package com.example.myquotes.presentation.screen.detailscreen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.myquotes.network.NetworkState
import com.example.myquotes.presentation.component.AppProgressBar
import com.example.myquotes.presentation.component.ToolBarComponent
import com.example.myquotes.presentation.screen.detailscreen.component.DetailQuote

@Composable
fun DetailScreen(
    detailVM: DetailVM = hiltViewModel(),
    onBackPress: () -> Unit
) {
    val state = detailVM.singleQuote.collectAsStateWithLifecycle().value
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            ToolBarComponent(
                showBackButton = true,
                title = "Quote Details",
                onBackPress = onBackPress
            )
        }
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(it)
                .background(Color.LightGray),
            contentAlignment = Alignment.Center
        ) {
            when (state) {
                is NetworkState.Loading -> {
                    AppProgressBar()
                }

                is NetworkState.SUCCESS -> {
                    DetailQuote(state.data)
                }

                is NetworkState.ERROR -> {}
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun DetailScreenPreview() {
    DetailScreen {}
}