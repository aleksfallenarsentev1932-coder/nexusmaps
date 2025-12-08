package com.example.nexus

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class SecondActivity : AppCompatActivity() {

    @SuppressLint("MissingInflatedId", "SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

    findViewById<ImageButton>(R.id.image_7).setOnClickListener {
        val intent = (Intent(this, ThirdActivity::class.java))
        startActivity(intent)
    }
        findViewById<ImageButton>(R.id.image_8).setOnClickListener {
            val intent = (Intent(this, FourthActivity::class.java))
            startActivity(intent)
        }
        findViewById<ImageButton>(R.id.image_9).setOnClickListener {
            val intent = (Intent(this, FiveActivity::class.java))
            startActivity(intent)
        }
        findViewById<ImageButton>(R.id.image_10).setOnClickListener {
            val intent = (Intent(this, SixActivity::class.java))
            startActivity(intent)
        }

        updateCartBadge()


        findViewById<Button>(R.id.buttonbag).setOnClickListener {
            val product = Product(
                id = 1,
                name = "Nike Air Max Plus",
                price = 11708.0,
                imageResId = R.drawable.image_7
            )
            addToCart(product)
        }

        findViewById<Button>(R.id.buttonbag1).setOnClickListener {
            val product = Product(
                id = 2,
                name = "New Balance 408",
                price = 5855.0,
                imageResId = R.drawable.image_8
            )
            addToCart(product)
        }

        findViewById<Button>(R.id.buttonbag2).setOnClickListener {
            val product = Product(
                id = 3,
                name = "adidas campus original 00s",
                price = 11708.0,
                imageResId = R.drawable.image_9
            )
            addToCart(product)
        }

        findViewById<Button>(R.id.buttonbag3).setOnClickListener {
            val product = Product(
                id = 4,
                name = "adidas original gazelle",
                price = 9644.0,
                imageResId = R.drawable.image_10
            )
            addToCart(product)
        }


        findViewById<ImageButton>(R.id.imageButton2).setOnClickListener {
            val intent = Intent(this, SeventhActivity::class.java)
            startActivity(intent)
        }


        findViewById<ImageButton>(R.id.imageButton3).setOnClickListener {

        }


        findViewById<ImageButton>(R.id.imageButton).setOnClickListener {
            val intent = Intent(this, ActivityEight::class.java)
            startActivity(intent)
        }


        findViewById<ImageButton>(R.id.imageButton4).setOnClickListener {
            val intent = Intent(this, NineActivity::class.java)
            startActivity(intent)
        }
    }

    private fun addToCart(product: Product) {
        CartManager.addProduct(product)


        updateCartBadge()


        animateBadge()


    }
    private fun updateCartBadge() {
        val badge = findViewById<TextView>(R.id.cartBadge)
        val itemCount = CartManager.getItemCount()

        if (badge != null) {
            if (itemCount > 0) {

                badge.text = if (itemCount > 99) "99+" else itemCount.toString()
                badge.visibility = TextView.VISIBLE
            } else {
                badge.visibility = TextView.GONE
            }
        }
    }

    private fun animateBadge() {
        val badge = findViewById<TextView>(R.id.cartBadge)
        badge?.animate()?.apply {
            scaleX(1.5f)
            scaleY(1.5f)
            duration = 200
            withEndAction {
                badge.animate()
                    .scaleX(1f)
                    .scaleY(1f)
                    .duration = 200
            }
        }
    }

    override fun onResume() {
        super.onResume()

        updateCartBadge()
    }
}