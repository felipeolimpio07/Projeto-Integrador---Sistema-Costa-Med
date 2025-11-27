package com.example.projeto_09112025

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import android.net.Uri // Import necessário para lidar com Uri

class CartAdapter(
    private val items: MutableList<CartItem>,
    private val onQuantityChanged: () -> Unit // callback para atualizar total na Activity
) : RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    inner class CartViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val image: ImageView = itemView.findViewById(R.id.imageViewCartItem)
        val name: TextView = itemView.findViewById(R.id.textViewCartItemName)
        val unitPrice: TextView = itemView.findViewById(R.id.textViewCartItemUnitPrice)
        val subtotal: TextView = itemView.findViewById(R.id.textViewCartItemSubtotal)
        val quantityText: TextView = itemView.findViewById(R.id.textViewCartItemQuantity)
        val btnDecrease: ImageButton = itemView.findViewById(R.id.buttonDecrease)
        val btnIncrease: ImageButton = itemView.findViewById(R.id.buttonIncrease)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cart, parent, false)
        return CartViewHolder(view)
    }

    override fun getItemCount(): Int = items.size

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        val item = items[position]

        holder.name.text = item.name
        holder.unitPrice.text = "R$ %.2f un.".format(item.unitPrice)
        holder.subtotal.text = "Subtotal: R$ %.2f".format(item.subtotal())
        holder.quantityText.text = item.quantity.toString()

        // --- CORREÇÃO DA IMAGEM: USANDO imageUrl ---
        if (!item.imageUrl.isNullOrEmpty()) {
            try {
                // Converte a String (URL/URI) de volta para Uri e exibe
                val uri = Uri.parse(item.imageUrl)
                holder.image.setImageURI(uri)
            } catch (e: Exception) {
                // Em caso de erro ao ler a URI, exibe a imagem padrão do app
                holder.image.setImageResource(R.mipmap.ic_launcher)
            }
        } else {
            // Se a URL for nula ou vazia, exibe a imagem padrão
            holder.image.setImageResource(R.mipmap.ic_launcher)
        }
        // ------------------------------------------

        // --- LÓGICA DO BOTÃO AUMENTAR (+) ---
        holder.btnIncrease.setOnClickListener {
            val currentPos = holder.adapterPosition
            if (currentPos != RecyclerView.NO_POSITION) {
                items[currentPos].quantity++
                notifyItemChanged(currentPos)
                onQuantityChanged()
            }
        }

        // --- LÓGICA DO BOTÃO DIMINUIR (-) E REMOVER ITEM ---
        holder.btnDecrease.setOnClickListener {
            val currentPos = holder.adapterPosition
            if (currentPos != RecyclerView.NO_POSITION) {
                val currentItem = items[currentPos]

                if (currentItem.quantity > 1) {
                    currentItem.quantity--
                    notifyItemChanged(currentPos)
                } else {
                    // Remove o item se a quantidade for 1
                    items.removeAt(currentPos)
                    notifyItemRemoved(currentPos)
                    notifyItemRangeChanged(currentPos, items.size)
                }
                onQuantityChanged()
            }
        }
    }

    fun clear() {
        items.clear()
        notifyDataSetChanged()
        onQuantityChanged()
    }

    fun getItems(): List<CartItem> = items
}