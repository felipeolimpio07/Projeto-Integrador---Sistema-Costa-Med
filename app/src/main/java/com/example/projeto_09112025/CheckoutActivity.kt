package com.example.projeto_09112025

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.RadioButton
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.projeto_09112025.data.SaleEntity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class CheckoutActivity : AppCompatActivity() {

    // Mantendo todas as suas declarações de View
    private lateinit var radioCreditCard: RadioButton
    private lateinit var radioPix: RadioButton
    private lateinit var radioBoleto: RadioButton

    private lateinit var layoutCardFields: LinearLayout
    private lateinit var layoutPixInfo: LinearLayout
    private lateinit var layoutBoletoInfo: LinearLayout

    private lateinit var textViewCheckoutTotal: TextView
    private lateinit var buttonConfirmPayment: Button
    private lateinit var imageViewPixQrCode: ImageView
    private lateinit var textViewBoletoCode: TextView

    private var total: Double = 0.0

    // Assumindo que essas propriedades estão definidas corretamente
    private val saleRepository by lazy {
        (application as CostamedApplication).container.saleRepository
    }

    private val medicineRepository by lazy {
        (application as CostamedApplication).container.medicineRepository
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_checkout)

        // Inicialização de Views
        radioCreditCard = findViewById(R.id.radioCreditCard)
        radioPix = findViewById(R.id.radioPix)
        radioBoleto = findViewById(R.id.radioBoleto)

        layoutCardFields = findViewById(R.id.layoutCardFields)
        layoutPixInfo = findViewById(R.id.layoutPixInfo)
        layoutBoletoInfo = findViewById(R.id.layoutBoletoInfo)

        textViewCheckoutTotal = findViewById(R.id.textViewCheckoutTotal)
        buttonConfirmPayment = findViewById(R.id.buttonConfirmPayment)

        imageViewPixQrCode = findViewById(R.id.imageViewPixQrCode)
        textViewBoletoCode = findViewById(R.id.textViewBoletoCode)

        total = intent.getDoubleExtra("total", 0.0)
        textViewCheckoutTotal.text = "Total: R$ %.2f".format(total)

        // Chama as funções de configuração
        setupPaymentSelection()
        setupConfirmButton()
    }

    // --- FUNÇÃO DE LÓGICA DE VISIBILIDADE CENTRALIZADA ---
    private fun setupPaymentSelection() {
        val radioGroupPayment = findViewById<android.widget.RadioGroup>(R.id.radioGroupPayment)

        // Listener centralizado no RadioGroup
        radioGroupPayment.setOnCheckedChangeListener { _, checkedId ->

            // 1. Esconde todas as seções primeiro
            layoutCardFields.visibility = View.GONE
            layoutPixInfo.visibility = View.GONE
            layoutBoletoInfo.visibility = View.GONE
            imageViewPixQrCode.visibility = View.GONE
            textViewBoletoCode.visibility = View.GONE

            // 2. Mostra a seção relevante e executa a ação
            when (checkedId) {
                R.id.radioCreditCard -> {
                    layoutCardFields.visibility = View.VISIBLE
                }
                R.id.radioPix -> {
                    layoutPixInfo.visibility = View.VISIBLE
                    generatePixQrCode() // Chama a função que insere o QR code
                    imageViewPixQrCode.visibility = View.VISIBLE
                }
                R.id.radioBoleto -> {
                    layoutBoletoInfo.visibility = View.VISIBLE
                    generateFakeBoletoCode()
                    textViewBoletoCode.visibility = View.VISIBLE
                }
            }
        }

        // Seleciona o Pix por padrão ao abrir a tela (opcional)
        radioGroupPayment.check(R.id.radioPix)
    }

    // --- FUNÇÃO DE GERAÇÃO DE QR CODE CORRIGIDA ---
    private fun generatePixQrCode() {
        val pixPayload = "PIX;TOTAL=%.2f;CHAVE=seuemail@exemplo.com".format(total)
        imageViewPixQrCode.contentDescription = pixPayload

        // CORREÇÃO: Usa o placeholder criado para o QR Code
        // **Este recurso deve existir em res/drawable/ic_qr_placeholder.xml**
        imageViewPixQrCode.setImageResource(R.drawable.ic_qr_placeholder)
        imageViewPixQrCode.scaleType = ImageView.ScaleType.FIT_CENTER
    }

    private fun generateFakeBoletoCode() {
        val fakeCode = "34191.79001 01043.510047 91020.150008 7 999900000%.2f".format(total)
        textViewBoletoCode.text = fakeCode
    }

    // ... (restante do código setupConfirmButton e processSale) ...

    private fun setupConfirmButton() {
        buttonConfirmPayment.setOnClickListener {
            when {
                radioCreditCard.isChecked -> processSale()
                radioPix.isChecked -> processSale()
                radioBoleto.isChecked -> processSale()
                else -> {
                    Toast.makeText(this, "Selecione uma forma de pagamento", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    private fun processSale() {
        val paymentMethod = when {
            radioCreditCard.isChecked -> "Cartão de Crédito"
            radioPix.isChecked -> "Pix"
            radioBoleto.isChecked -> "Boleto"
            else -> return
        }

        CoroutineScope(Dispatchers.IO).launch {
            val cartItems = CartManager.getItems()
            for (item in cartItems) {
                // 1. Registrar a venda
                val sale = SaleEntity(
                    medicineName = item.name,
                    quantity = item.quantity,
                    unitPrice = item.unitPrice
                )
                saleRepository.insert(sale)

                // 2. Atualizar o estoque
                medicineRepository.updateStock(item.id, item.quantity)
            }

            // 3. Limpar o carrinho
            CartManager.clear()

            runOnUiThread {
                Toast.makeText(this@CheckoutActivity, "Venda finalizada com sucesso via $paymentMethod!", Toast.LENGTH_LONG).show()
                finish()
            }
        }
    }
}