package com.example.room.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.room.Dao.Quote
import com.example.room.databinding.ItemQuoteBinding

class QuoteAdapter(
    private val onDeleteClick: (Quote) -> Unit
) : RecyclerView.Adapter<QuoteAdapter.QuoteViewHolder>() {

    private var quotes = emptyList<Quote>()
    inner class QuoteViewHolder(
        val binding: ItemQuoteBinding
    ) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): QuoteViewHolder {

        val binding = ItemQuoteBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return QuoteViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: QuoteViewHolder,
        position: Int
    ) {

        val quote = quotes[position]

        holder.binding.tvQuote.text = quote.text
        holder.binding.tvAuthor.text = quote.author

        holder.binding.btnDelete.setOnClickListener {
            onDeleteClick(quote)
        }
    }

    override fun getItemCount(): Int {
        return quotes.size
    }

    fun setQuotes(list: List<Quote>) {
        quotes = list
        notifyDataSetChanged()
    }
}