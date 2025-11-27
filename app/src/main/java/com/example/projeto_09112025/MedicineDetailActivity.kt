package com.example.projeto_09112025

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MedicineDetailActivity : AppCompatActivity() {

    private var medicinePrice: Double = 0.0
    private var availableQuantity: Int = 0
    private var medicineImageUrl: String? = null // String (URL/URI)
    private var medicineId: Long = 0
    private lateinit var medicineName: String

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // --- MUDANÇA 1: REMOVER O BOTÃO DE VOLTAR E A ACTION BAR PADRÃO ---
        // Isso remove o botão de voltar padrão (seta)
        supportActionBar?.hide()

        setContentView(R.layout.activity_medicine_detail)

        val imageView = findViewById<ImageView>(R.id.imageViewMedicine)
        val textViewName = findViewById<TextView>(R.id.textViewName)
        val textViewDescription = findViewById<TextView>(R.id.textViewDescription)
        val textViewPrice = findViewById<TextView>(R.id.textViewPrice)
        val textViewAvailableQuantity = findViewById<TextView>(R.id.textViewAvailableQuantity)
        val editTextQuantity = findViewById<EditText>(R.id.editTextPurchaseQuantity)
        val buttonBuy = findViewById<Button>(R.id.buttonBuy)

        val i = intent
        medicineName = i.getStringExtra("medicine_name") ?: ""
        medicinePrice = i.getDoubleExtra("medicine_price", 0.0)
        availableQuantity = i.getIntExtra("medicine_stock", 0)
        medicineImageUrl = i.getStringExtra("medicine_image_url") // Variável que guarda a URL
        medicineId = i.getLongExtra("medicine_id", 0)

        textViewName.text = medicineName
        textViewDescription.text = "" // pode colocar descrição depois se quiser
        textViewPrice.text = "R$ %.2f".format(medicinePrice)
        textViewAvailableQuantity.text = "Estoque: $availableQuantity"

        medicineImageUrl?.let { uriString ->
            val uri = Uri.parse(uriString)
            imageView.setImageURI(uri)
        }

        buttonBuy.setOnClickListener {
            val qtyText = editTextQuantity.text.toString().trim()
            val quantity = qtyText.toIntOrNull() ?: 0

            if (quantity <= 0) {
                Toast.makeText(this, "Informe uma quantidade válida", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (quantity > availableQuantity) {
                Toast.makeText(this, "Quantidade maior que o estoque disponível", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            CartManager.addItem(
                id = medicineId,
                name = medicineName,
                unitPrice = medicinePrice,
                quantity = quantity,
                imageUrl = medicineImageUrl
            )

            Toast.makeText(this, "Produto adicionado ao carrinho", Toast.LENGTH_SHORT).show()

            val intentCart = Intent(this, CartActivity::class.java)
            startActivity(intentCart)
        }
    }
}