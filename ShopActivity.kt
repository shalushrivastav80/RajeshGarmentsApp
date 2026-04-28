package com.example.rajeshgarmentsapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import android.content.Intent
import android.widget.Button
class ShopActivity : AppCompatActivity() {

    private val cart = mutableListOf<Product>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        supportActionBar?.hide()

        setContentView(R.layout.activity_shop)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)

        val btnCart = findViewById<Button>(R.id.btnCart)

        val products = listOf(
            Product("Shirt", 400),
            Product("Jeans", 1000),
            Product("T-Shirt", 300),
            Product("Jacket", 700),
            Product("Kurta", 400),
            Product("Sherwani", 700),
            Product("Pyjama", 200),
            Product("Night suits", 400)
        )

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = ProductAdapter(this, products, cart)


        btnCart.setOnClickListener {
            val intent = Intent(this, CartActivity::class.java)

            val names = cart.map { it.name }
            val prices = cart.map { it.price }

            intent.putStringArrayListExtra("names", ArrayList(names))
            intent.putIntegerArrayListExtra("prices", ArrayList(prices))

            startActivity(intent)
        }
    }
    }
