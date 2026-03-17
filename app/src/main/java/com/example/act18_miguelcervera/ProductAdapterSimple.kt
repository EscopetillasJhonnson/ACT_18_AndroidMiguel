package com.example.act18_miguelcervera

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.recyclerview.widget.RecyclerView

class ProductAdapterSimple(
    private val names: List<String>,
    private val prices: List<Double>,
    private val images: List<Int>,
    private val quantities: MutableList<Int>,
    private val onUpdate: () -> Unit
) : RecyclerView.Adapter<ProductAdapterSimple.ViewHolder>() {

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val name = view.findViewById<TextView>(R.id.txtName)
        val price = view.findViewById<TextView>(R.id.txtPrice)
        val quantity = view.findViewById<TextView>(R.id.txtQuantity)
        val image = view.findViewById<ImageView>(R.id.imgProduct)
        val add = view.findViewById<Button>(R.id.btnAdd)
        val remove = view.findViewById<Button>(R.id.btnRemove)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_product, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount() = names.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        holder.name.text = names[position]
        holder.price.text = "€${prices[position]}"
        holder.quantity.text = "Unitats: ${quantities[position]}"
        holder.image.setImageResource(images[position])

        holder.add.setOnClickListener {
            quantities[position]++
            notifyItemChanged(position)
            onUpdate()
        }

        holder.remove.setOnClickListener {
            if (quantities[position] > 0) {
                quantities[position]--
                notifyItemChanged(position)
                onUpdate()
            }
        }
    }
}