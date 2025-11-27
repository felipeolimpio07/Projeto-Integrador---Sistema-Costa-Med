package com.example.projeto_09112025

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.projeto_09112025.data.toDomain
import com.example.projeto_09112025.CostamedApplication
import com.example.projeto_09112025.data.MedicineEntity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class ShopActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: MedicineAdapter
    private val medicines = mutableListOf<Medicine>()

    private val medicineRepository by lazy {
        (application as CostamedApplication).container.medicineRepository
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_shop)

        recyclerView = findViewById(R.id.recyclerViewMedicines)
        recyclerView.layoutManager = LinearLayoutManager(this)

        adapter = MedicineAdapter(medicines)
        recyclerView.adapter = adapter

        loadMedicines()
    }

    private fun loadMedicines() {
        CoroutineScope(Dispatchers.Main).launch {
            medicineRepository.allMedicines.collect { medicineEntities: List<MedicineEntity> ->
                medicines.clear()
                medicines.addAll(medicineEntities.map { it.toDomain() })
                adapter.notifyDataSetChanged()
            }
        }
    }
}
