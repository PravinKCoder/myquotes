package com.example.myquotes.presentation.screen.homescreen.component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myquotes.domain.models.HomeQuotesDC

@Composable
fun HomeBody(
    homeQuote: HomeQuotesDC,
    onClick: (id: String) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(10.dp)
    ) {
        homeQuote.randomQuote?.let {
            item {
                HeadingTitle("Random Quote")
                RandomQuote(quote = homeQuote.randomQuote)
            }
        }

        item {
            HeadingTitle("Quote")
        }
        items(homeQuote.allQuoteList ?: emptyList()) {
            QuoteItem(
                quotDC = it,
                modifier = Modifier.clickable { onClick(it.id.toString()) }
            )
        }
    }
}

@Preview(showSystemUi = true, showBackground = true)
@Composable
private fun HomePreview() {
    HomeBody(homeQuote = HomeQuotesDC()) { }
}