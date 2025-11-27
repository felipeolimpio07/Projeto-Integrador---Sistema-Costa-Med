package com.example.projeto_09112025.data

import kotlinx.coroutines.flow.Flow

class SaleRepository(private val saleDao: SaleDao) {

    val allSales: Flow<List<SaleEntity>> = saleDao.getAllSales()

    suspend fun insert(sale: SaleEntity) {
        saleDao.insert(sale)
    }
}
