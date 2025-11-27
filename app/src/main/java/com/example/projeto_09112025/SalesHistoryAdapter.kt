package com.example.projeto_09112025

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.projeto_09112025.data.SaleEntity
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class SalesHistoryAdapter(
    private val sales: List<SaleEntity>
) : RecyclerView.Adapter<SalesHistoryAdapter.SaleViewHolder>() {

    inner class SaleViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val nameTextView: TextView = itemView.findViewById(R.id.textViewSaleMedicineName)
        val quantityTextView: TextView = itemView.findViewById(R.id.textViewSaleQuantity)
        val totalTextView: TextView = itemView.findViewById(R.id.textViewSaleTotal)
        val dateTextView: TextView = itemView.findViewById(R.id.textViewSaleDate)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SaleViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_sale_history, parent, false)
        return SaleViewHolder(view)
    }

    override fun getItemCount(): Int = sales.size

    override fun onBindViewHolder(holder: SaleViewHolder, position: Int) {
        val sale = sales[position]

        holder.nameTextView.text = sale.medicineName
        holder.quantityTextView.text = "Qtd: ${sale.quantity}"
        holder.totalTextView.text = "Total: R$ %.2f".format(sale.total())

        val dateFormat = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
        holder.dateTextView.text = dateFormat.format(Date(sale.saleDate))
    }
}
