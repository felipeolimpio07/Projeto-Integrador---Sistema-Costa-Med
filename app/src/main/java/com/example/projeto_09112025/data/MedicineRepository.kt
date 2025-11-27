package com.example.projeto_09112025.data

import kotlinx.coroutines.flow.Flow

class MedicineRepository(private val medicineDao: MedicineDao) {

    val allMedicines: Flow<List<MedicineEntity>> = medicineDao.getAllMedicines()

    suspend fun insert(medicine: MedicineEntity): Long {
        return medicineDao.insert(medicine)
    }

    suspend fun update(medicine: MedicineEntity) {
        medicineDao.update(medicine)
    }

    suspend fun getMedicineById(id: Long): MedicineEntity? {
        return medicineDao.getMedicineById(id)
    }

    suspend fun updateStock(id: Long, quantity: Int) {
        medicineDao.updateStock(id, quantity)
    }
}
