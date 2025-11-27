package com.example.projeto_09112025

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class CartActivity : AppCompatActivity() {

    private lateinit var recyclerViewCart: RecyclerView
    private lateinit var textViewCartItemsCount: TextView
    private lateinit var textViewCartTotal: TextView
    private lateinit var buttonClearCart: Button
    private lateinit var buttonCheckout: Button

    private lateinit var cartAdapter: CartAdapter
    private val cartItems = mutableListOf<CartItem>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)

        recyclerViewCart = findViewById(R.id.recyclerViewCart)
        textViewCartItemsCount = findViewById(R.id.textViewCartItemsCount)
        textViewCartTotal = findViewById(R.id.textViewCartTotal)
        buttonClearCart = findViewById(R.id.buttonClearCart)
        buttonCheckout = findViewById(R.id.buttonCheckout)

        recyclerViewCart.layoutManager = LinearLayoutManager(this)

        cartItems.clear()
        cartItems.addAll(CartManager.getItems())

        cartAdapter = CartAdapter(cartItems) {
            updateSummary()
        }
        recyclerViewCart.adapter = cartAdapter

        buttonClearCart.setOnClickListener {
            CartManager.clear()
            cartAdapter.clear()
        }

        buttonCheckout.setOnClickListener {
            if (cartItems.isEmpty()) {
                return@setOnClickListener
            }

            val total = CartManager.totalAmount()
            val intent = Intent(this, CheckoutActivity::class.java).apply {
                putExtra("total", total)
            }
            startActivity(intent)
        }

        updateSummary()
    }

    private fun updateSummary() {
        val itemCount = CartManager.totalItemsQuantity()
        val total = CartManager.totalAmount()

        textViewCartItemsCount.text = "Itens: $itemCount"
        textViewCartTotal.text = "Total: R$ %.2f".format(total)
    }
}
