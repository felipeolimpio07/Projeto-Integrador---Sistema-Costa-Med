package com.example.projeto_09112025

import android.content.Context
import com.example.projeto_09112025.data.AppDatabase
import com.example.projeto_09112025.data.MedicineRepository
import com.example.projeto_09112025.data.SaleRepository

interface AppContainer {
    val medicineRepository: MedicineRepository
    val saleRepository: SaleRepository
}

class AppDataContainer(private val context: Context) : AppContainer {

    private val database by lazy { AppDatabase.getDatabase(context) }

    override val medicineRepository: MedicineRepository by lazy {
        MedicineRepository(database.medicineDao())
    }

    override val saleRepository: SaleRepository by lazy {
        SaleRepository(database.saleDao())
    }
}
