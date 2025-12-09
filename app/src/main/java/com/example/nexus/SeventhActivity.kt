package com.example.nexus

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class SeventhActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var totalPriceText: TextView
    private lateinit var clearButton: Button
    private lateinit var checkoutButton: Button
    private lateinit var emptyCartText: TextView


    @SuppressLint("MissingInflatedId", "SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)


        val btnBack = findViewById<ImageButton>(R.id.imageButton998)
        btnBack?.setOnClickListener {
            finish()
        }


        recyclerView = findViewById(R.id.cartRecyclerView)
        totalPriceText = findViewById(R.id.totalPriceText)
        clearButton = findViewById(R.id.clearCartButton)
        checkoutButton = findViewById(R.id.checkoutButton)
        emptyCartText = findViewById(R.id.emptyCartText)


        setupRecyclerView()


        updateTotalPrice()


        clearButton.setOnClickListener {
            CartManager.clearCart()
            setupRecyclerView()
            updateTotalPrice()

        }


        checkoutButton.setOnClickListener {
            if (CartManager.getItemCount() > 0)


             else {
                Toast.makeText(this, "Your bag is empty", Toast.LENGTH_SHORT).show()
            }
            val intent = (Intent(this, TenActivity::class.java))
            startActivity(intent)
        }
    }

    private fun setupRecyclerView() {
        val products = CartManager.getProducts()

        if (products.isEmpty()) {
            recyclerView.visibility = RecyclerView.GONE
            emptyCartText.visibility = TextView.VISIBLE
            emptyCartText.text = "Your bag is empty"
        } else {
            recyclerView.visibility = RecyclerView.VISIBLE
            emptyCartText.visibility = TextView.GONE


            val adapter = CartAdapter(products)

            recyclerView.layoutManager = LinearLayoutManager(this)
            recyclerView.adapter = adapter
        }
    }

    private fun updateTotalPrice() {
        totalPriceText.text = "Total: ${CartManager.getTotalPrice()} RUB"


        val hasItems = CartManager.getItemCount() > 0
        clearButton.isEnabled = hasItems
        checkoutButton.isEnabled = hasItems
    }
}