package com.example.room

import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModel
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.room.Database.AppDatabase
import com.example.room.Dao.Quote
import com.example.room.adapter.QuoteAdapter
import com.example.room.Repository.QuoteRepository
import com.example.room.databinding.ActivityMainBinding
import com.example.room.ViewModel.QuoteViewModel
import com.example.room.ViewModel.QuoteViewModelFactory

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: QuoteAdapter

    private val viewModel: QuoteViewModel by viewModels {

        QuoteViewModelFactory(
            QuoteRepository(
                AppDatabase.getDatabase(this).quoteDao()
            )
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()

        viewModel.allQuotes.observe(this) {
            adapter.setQuotes(it)
        }

        binding.fabAdd.setOnClickListener {

            val quoteText = binding.etQuote.text.toString()
            val author = binding.etAuthor.text.toString()

            if (quoteText.isNotEmpty() && author.isNotEmpty()) {

                val quote = Quote(
                    text = quoteText,
                    author = author
                )

                viewModel.insertQuote(quote)

                binding.etQuote.text.clear()
                binding.etAuthor.text.clear()

                Toast.makeText(this, "Quote Saved", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun setupRecyclerView() {

        adapter = QuoteAdapter {
            viewModel.deleteQuote(it)
        }

        binding.recyclerView.layoutManager =
            LinearLayoutManager(this)

        binding.recyclerView.adapter = adapter
    }
}