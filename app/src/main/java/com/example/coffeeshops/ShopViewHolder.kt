package com.example.coffeeshops

import android.view.View
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ShopViewHolder(view: View) : RecyclerView.ViewHolder(view) {
    val imageViewShop: ImageView = view.findViewById(R.id.imageView)
    val nameTextShop: TextView = view.findViewById(R.id.textViewName)
    val addressTextShop: TextView = view.findViewById(R.id.textViewAddress)
    val ratingBar: RatingBar = view.findViewById(R.id.ratingBar)
    val ratingText: TextView = view.findViewById(R.id.textViewRatingBar)
}