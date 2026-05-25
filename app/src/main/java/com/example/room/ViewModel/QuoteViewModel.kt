package com.example.room.ViewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.room.Dao.Quote
import com.example.room.Repository.QuoteRepository
import kotlinx.coroutines.launch

class QuoteViewModel(
    private val repository: QuoteRepository
) : ViewModel() {

    val allQuotes: LiveData<List<Quote>> = repository.allQuotes

    fun insertQuote(quote: Quote) {

        viewModelScope.launch {
            repository.insertQuote(quote)
        }
    }

    fun deleteQuote(quote: Quote) {

        viewModelScope.launch {
            repository.deleteQuote(quote)
        }
    }
}