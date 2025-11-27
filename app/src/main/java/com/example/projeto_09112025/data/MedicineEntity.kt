package com.example.projeto_09112025.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "medicines")
data class MedicineEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val stock: Int,
    val price: Double,
    val imageUrl: String? = null
)
