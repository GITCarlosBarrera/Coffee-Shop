package com.example.coffeeshops

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.RatingBar
import androidx.recyclerview.widget.RecyclerView

class ShopAdapter(
    private val shopList: MutableList<ShopItem>
) : RecyclerView.Adapter<ShopViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ShopViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.shop_item, parent, false)
        return ShopViewHolder(view)
    }

    override fun onBindViewHolder(holder: ShopViewHolder, position: Int) {
        val shopItem = shopList[position]

        holder.imageViewShop.setImageResource(shopItem.imageResId)
        holder.imageViewShop.contentDescription = shopItem.name
        holder.nameTextShop.text = shopItem.name
        holder.addressTextShop.text = shopItem.address

        holder.ratingBar.rating = shopItem.rating
        holder.ratingText.text = shopItem.rating.toString()

        holder.ratingBar.onRatingBarChangeListener =
            RatingBar.OnRatingBarChangeListener { ratingBar, rating, _ ->
                shopItem.rating = rating
                holder.ratingText.text = rating.toString()
        }
    }

    override fun getItemCount(): Int = shopList.size
}