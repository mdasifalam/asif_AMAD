package com.example.jobone_01913620111_rest01

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.jobone_01913620111_rest01.databinding.ItemProductBinding

class ProductAdapter (
    private val list: List<Product>
): RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    class ProductViewHolder(
        val binding: ItemProductBinding
    ): RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ProductViewHolder {
        val binding = ItemProductBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false)
        return ProductViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: ProductViewHolder,
        position: Int
    ) {
        val product = list[position]
        holder.binding.txtTitle.text = product.title
        holder.binding.txtPrice.text = "Price: ${product.price}"
        Glide.with(holder.binding.imgProduct.context).load(product.images[0]).into(holder.binding.imgProduct)
    }

    override fun getItemCount(): Int {
        return list.size
    }
}