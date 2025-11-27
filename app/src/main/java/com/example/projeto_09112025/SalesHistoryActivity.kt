package com.example.projeto_09112025

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.projeto_09112025.data.SaleRepository
import com.example.projeto_09112025.CostamedApplication
import com.example.projeto_09112025.data.SaleEntity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class SalesHistoryActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: SalesHistoryAdapter
    private val sales = mutableListOf<SaleEntity>()

    private val saleRepository by lazy {
        (application as CostamedApplication).container.saleRepository
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sales_history)

        recyclerView = findViewById(R.id.recyclerViewSalesHistory)
        recyclerView.layoutManager = LinearLayoutManager(this)

        adapter = SalesHistoryAdapter(sales)
        recyclerView.adapter = adapter

        loadSalesHistory()
    }

    private fun loadSalesHistory() {
        CoroutineScope(Dispatchers.Main).launch {
            saleRepository.allSales.collect { saleEntities: List<SaleEntity> ->
                sales.clear()
                sales.addAll(saleEntities)
                adapter.notifyDataSetChanged()
            }
        }
    }
}
