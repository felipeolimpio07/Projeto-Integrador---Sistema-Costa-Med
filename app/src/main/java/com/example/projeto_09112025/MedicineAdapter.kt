package com.example.projeto_09112025

import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class MedicineAdapter(
    private val medicines: List<Medicine>
) : RecyclerView.Adapter<MedicineAdapter.MedicineViewHolder>() {

    inner class MedicineViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imageView: ImageView = itemView.findViewById(R.id.imageViewPhoto)
        val nameTextView: TextView = itemView.findViewById(R.id.textViewName)
        val stockTextView: TextView = itemView.findViewById(R.id.textViewQuantity)
        val priceTextView: TextView = itemView.findViewById(R.id.textViewPrice)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MedicineViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_medicine, parent, false)
        return MedicineViewHolder(view)
    }

    override fun getItemCount(): Int = medicines.size

    override fun onBindViewHolder(holder: MedicineViewHolder, position: Int) {
        val medicine = medicines[position]

        holder.nameTextView.text = medicine.name
        holder.stockTextView.text = "Estoque: ${medicine.stock}"
        holder.priceTextView.text = "R$ %.2f".format(medicine.price)

        if (!medicine.imageUrl.isNullOrEmpty()) {
            val uri = Uri.parse(medicine.imageUrl)
            holder.imageView.setImageURI(uri)
        } else {
            holder.imageView.setImageResource(R.mipmap.ic_launcher)
        }

        holder.itemView.setOnClickListener {
            val context = holder.itemView.context
            val intent = Intent(context, MedicineDetailActivity::class.java).apply {
                putExtra("medicine_name", medicine.name)
                putExtra("medicine_price", medicine.price)
                putExtra("medicine_stock", medicine.stock)
                putExtra("medicine_image_url", medicine.imageUrl)
                putExtra("medicine_id", medicine.id)
            }
            context.startActivity(intent)
        }
    }
}
