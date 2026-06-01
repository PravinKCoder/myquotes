package com.example.myquotes.domain.models

data class AllQuoteDC(
    val quotes: List<Quote>
){
    data class Quote(
        val author: String,
        val id: Int,
        val quote: String
    )
}