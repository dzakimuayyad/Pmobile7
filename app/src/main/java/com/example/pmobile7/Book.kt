package com.example.pmobile7
import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Book(
    val title: String?,
    val releaseDate: String?,
    val description: String?,
    val cover: String?
) : Parcelable
