package com.example.projeto_09112025

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        // Botões principais
        val shopButton = findViewById<MaterialButton>(R.id.shopButton)
        val addMedicineButton = findViewById<MaterialButton>(R.id.addMedicineButton)
        val salesHistoryButton = findViewById<MaterialButton>(R.id.salesHistoryButton)

        // Botões do topo
        val backButton = findViewById<ImageButton>(R.id.backButton)
        val topCartButton = findViewById<ImageButton>(R.id.topCartButton)

        // Ir para tela de compras
        shopButton.setOnClickListener {
            val intent = Intent(this, ShopActivity::class.java)
            startActivity(intent)
        }

        // Ir para tela de cadastro de remédios
        addMedicineButton.setOnClickListener {
            val intent = Intent(this, AddMedicineActivity::class.java)
            startActivity(intent)
        }

        // Ir para tela de histórico de vendas
        salesHistoryButton.setOnClickListener {
            val intent = Intent(this, SalesHistoryActivity::class.java)
            startActivity(intent)
        }

        // Botão voltar (canto esquerdo superior)
        backButton.setOnClickListener {
            finish()
            // ou:
            // onBackPressedDispatcher.onBackPressed()
        }

        // Botão de carrinho no canto direito superior
        topCartButton.setOnClickListener {
            val intent = Intent(this, CartActivity::class.java)
            startActivity(intent)
        }
    }
}
