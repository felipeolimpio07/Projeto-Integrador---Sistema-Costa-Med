package com.example.projeto_09112025.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "sales")
data class SaleEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val medicineName: String,
    val quantity: Int,
    val unitPrice: Double,
    val saleDate: Long = System.currentTimeMillis()
) {
    fun total(): Double = quantity * unitPrice
}
