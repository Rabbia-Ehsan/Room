package com.example.room.Repository

import com.example.room.Dao.QuoteDao
import com.example.room.Dao.Quote

class QuoteRepository(private val dao: QuoteDao) {

    val allQuotes = dao.getAllQuotes()

    suspend fun insertQuote(quote: Quote) {
        dao.insertQuote(quote)
    }

    suspend fun deleteQuote(quote: Quote) {
        dao.deleteQuote(quote)
    }
}