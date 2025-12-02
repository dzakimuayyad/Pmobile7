package com.example.pmobile7
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions
import com.example.pmobile7.Book
import com.example.pmobile7.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding
    private val BOOK_KEY = "book_data"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Ambil objek Book yang dikirim dari MainActivity
        val book = intent.getParcelableExtra<Book>(BOOK_KEY)

        if (book != null) {
            // Set data ke View
            binding.txtDetailTitle.text = book.title
            binding.txtDetailRelease.text = book.releaseDate
            binding.txtDetailDesc.text = book.description

            // Pemuatan Gambar menggunakan Glide untuk detail
            if (!book.cover.isNullOrEmpty()) {
                Glide.with(this)
                    .load(book.cover)
                    .apply(
                        RequestOptions()
                            .placeholder(R.drawable.ic_launcher_background) // Ganti placeholder
                            .error(R.drawable.ic_launcher_background) // Ganti error image
                    )
                    .into(binding.imgDetailCover) // imgDetailCover adalah ID ImageView di activity_detail.xml
            }
        }
    }
}


