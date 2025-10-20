package com.example.coffeeshops

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val shopList = mutableListOf<ShopItem>(
            ShopItem("Antico Caffè Greco", R.drawable.images, "St. Italy, Rome"),
            ShopItem("Coffee Room", R.drawable.images1, "St. Germany, Berlin"),
            ShopItem("Coffee Ibiza", R.drawable.images2, "St. Colon, Madrid"),
            ShopItem("Pudding Coffee Shop", R.drawable.images3, "St. Diagonal, Barcelona"),
            ShopItem("L'Expres", R.drawable.images4, "St. Picadilly Circus, London"),
            ShopItem("Coffee Corner", R.drawable.images5, "St. Ángel Guimerà, Valencia"),
            ShopItem("Sweet Cup", R.drawable.images6, "St. Kinkerstraat, Amsterdam")
        )

        val recyclerView = findViewById<RecyclerView>(R.id.recycleview)
        recyclerView.layoutManager = androidx.recyclerview.widget.LinearLayoutManager(this, androidx.recyclerview.widget.LinearLayoutManager.VERTICAL, false)

        val adapter = ShopAdapter(shopList)
        recyclerView.adapter = adapter
    }
}