package com.example.projeto_09112025

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.example.projeto_09112025.data.AppDatabase
import com.example.projeto_09112025.data.MedicineEntity
import com.example.projeto_09112025.data.toEntity
import com.example.projeto_09112025.CostamedApplication
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class AddMedicineActivity : AppCompatActivity() {

    private var selectedImageUri: Uri? = null

    private lateinit var nameEditText: EditText
    private lateinit var quantityEditText: EditText
    private lateinit var priceEditText: EditText
    private lateinit var selectImageButton: Button
    private lateinit var saveButton: Button
    private lateinit var photoImageView: ImageView

    private val medicineRepository by lazy {
        (application as CostamedApplication).container.medicineRepository
    }

    private val pickImageLauncher = registerForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri ->
        uri?.let {
            contentResolver.takePersistableUriPermission(
                uri,
                Intent.FLAG_GRANT_READ_URI_PERMISSION
            )
            selectedImageUri = uri
            photoImageView.setImageURI(uri)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_medicine)

        nameEditText = findViewById(R.id.medicineNameEditText)
        quantityEditText = findViewById(R.id.medicineQuantityEditText)
        priceEditText = findViewById(R.id.medicinePriceEditText)
        selectImageButton = findViewById(R.id.selectPhotoButton)
        saveButton = findViewById(R.id.saveMedicineButton)
        photoImageView = findViewById(R.id.medicinePhotoImageView)

        selectImageButton.setOnClickListener {
            pickImageLauncher.launch(arrayOf("image/*"))
        }

        saveButton.setOnClickListener {
            val name = nameEditText.text.toString()
            val stock = quantityEditText.text.toString().toIntOrNull() ?: 0
            val price = priceEditText.text.toString().toDoubleOrNull() ?: 0.0
            val imageUrl = selectedImageUri?.toString()

            if (name.isNotEmpty()) {
                val newMedicine = Medicine(
                    name = name,
                    stock = stock,
                    price = price,
                    imageUrl = imageUrl
                )

                CoroutineScope(Dispatchers.IO).launch {
                    medicineRepository.insert(newMedicine.toEntity())
                    runOnUiThread {
                        finish()
                    }
                }
            } else {
                // TODO: mostrar aviso de nome obrigatório
            }
        }
    }


}
