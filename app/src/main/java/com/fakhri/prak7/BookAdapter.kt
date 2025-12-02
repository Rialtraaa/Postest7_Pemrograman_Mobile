package com.fakhri.prak7

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.fakhri.prak7.databinding.ItemBookBinding
import com.bumptech.glide.Glide

class BookAdapter (private var list: List<Book>)
    : RecyclerView.Adapter<BookAdapter.ViewHolder>(){
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        val binding = ItemBookBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder (binding)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        holder.bind(list[position])
    }

    override fun getItemCount(): Int {
        return list.size
    }

    inner class ViewHolder(val binding: ItemBookBinding)
        : RecyclerView.ViewHolder(binding.root){
        fun bind(book: Book){
            binding.apply {
                tvTitle.text = book.title
                tvReleaseDate.text = book.releaseDate

                Glide.with(imgBook.context)
                    .load(book.cover)
                    .into(imgBook)
            }

            itemView.setOnClickListener {
                val context = itemView.context
                val intent = Intent(context, DetailActivity::class.java)

                intent.putExtra("title", book.title)
                intent.putExtra("releaseDate", book.releaseDate)
                intent.putExtra("cover", book.cover)
                intent.putExtra("originalTitle", book.originalTitle)
                intent.putExtra("description", book.description)
                intent.putExtra("pages", book.pages)

                context.startActivity(intent)
            }
        }
    }
}