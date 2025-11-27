package com.example.projeto_09112025.data

import com.example.projeto_09112025.Medicine

fun MedicineEntity.toDomain(): Medicine {
    return Medicine(
        id = id,
        name = name,
        stock = stock,
        price = price,
        imageUrl = imageUrl
    )
}

fun Medicine.toEntity(): MedicineEntity {
    return MedicineEntity(
        id = id,
        name = name,
        stock = stock,
        price = price,
        imageUrl = imageUrl
    )
}
