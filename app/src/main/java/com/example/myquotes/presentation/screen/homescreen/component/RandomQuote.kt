package com.example.myquotes.presentation.screen.homescreen.component

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.example.myquotes.domain.models.AllQuoteDC

@Composable
fun RandomQuote(quote: AllQuoteDC.Quote?) {
    QuoteItem(
        color = Color.Gray,
        textColor = Color.Cyan,
        quotDC = quote
    )
}