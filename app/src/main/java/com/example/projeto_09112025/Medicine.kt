package com.example.projeto_09112025

data class Medicine(
    val id: Long = 0,
    val name: String,
    val stock: Int,
    val price: Double,
    val imageUrl: String? = null
)
