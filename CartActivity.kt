package com.example.rajeshgarmentsapp

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class CartActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        supportActionBar?.hide()

        val scrollView = ScrollView(this)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(20, 20, 20, 20)

        scrollView.addView(layout)

        val names = intent.getStringArrayListExtra("names")
        val prices = intent.getIntegerArrayListExtra("prices")

        var total = 0

        if (names != null && prices != null) {
            for (i in names.indices) {
                val item = TextView(this)
                item.text = "${names[i]} - ₹${prices[i]}"
                item.textSize = 18f
                layout.addView(item)

                total += prices[i]
            }
        }

        val totalItems = TextView(this)
        totalItems.text = "Total Items: ${names?.size ?: 0}"
        totalItems.textSize = 20f
        totalItems.setTypeface(null, android.graphics.Typeface.BOLD)

        layout.addView(totalItems)

        val totalPrice = TextView(this)
        totalPrice.text = "Total Price: ₹$total"
        totalPrice.textSize = 20f

        layout.addView(totalPrice)

        val btn = Button(this)
        btn.text = "Place Order"

        btn.setOnClickListener {
            Toast.makeText(this, "Order Placed Successfully!", Toast.LENGTH_LONG).show()
        }

        layout.addView(btn)

        setContentView(scrollView)
    }
}