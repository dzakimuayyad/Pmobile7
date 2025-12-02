package com.example.pmobile7

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.bitmap.RoundedCorners
import com.bumptech.glide.request.RequestOptions
import com.example.pmobile7.databinding.ItemBookBinding

class BookAdapter(
    private var list: List<Book>,
    private val onClick: (Book) -> Unit
) : RecyclerView.Adapter<BookAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemBookBinding)
        : RecyclerView.ViewHolder(binding.root) {

        fun bind(book: Book) {
            binding.txtTitle.text = book.title ?: "No Title"
            binding.txtRelease.text = book.releaseDate ?: "Unknown Release Date"

            // Pemuatan Gambar menggunakan Glide
            if (!book.cover.isNullOrEmpty()) {
                Glide.with(binding.root.context)
                    .load(book.cover)
                    .apply(
                        RequestOptions()
                            .placeholder(R.drawable.ic_launcher_background) // Ganti dengan placeholder Anda
                            .error(R.drawable.ic_launcher_background) // Ganti dengan error image Anda
                            .transform(RoundedCorners(16)) // Opsional: Tambahkan sudut membulat
                    )
                    .into(binding.imgCover) // imgCover adalah ID ImageView di item_book.xml
            }

            binding.root.setOnClickListener {
                onClick(book)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemBookBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(list[position])
    }

    override fun getItemCount(): Int = list.size
}