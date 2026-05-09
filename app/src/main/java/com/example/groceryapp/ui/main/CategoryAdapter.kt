package com.example.groceryapp.ui.main

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.groceryapp.R
import com.example.groceryapp.databinding.ItemCategoryBinding

class CategoryAdapter(
    private val onCategoryClick: (String) -> Unit
) : RecyclerView.Adapter<CategoryAdapter.CategoryViewHolder>() {

    private var categories: List<String> = emptyList()
    private var selectedCategory: String = "All"

    // Map categories to emojis
    private val categoryEmojis = mapOf(
        "All" to "🏪",
        "Fruits" to "🍎",
        "Vegetables" to "🥬",
        "Dairy" to "🥛",
        "Bakery" to "🍞",
        "Pantry" to "🫙"
    )

    fun submitList(list: List<String>, selected: String) {
        categories = list
        selectedCategory = selected
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryViewHolder {
        val binding = ItemCategoryBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CategoryViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CategoryViewHolder, position: Int) {
        val category = categories[position]
        holder.bind(category, category == selectedCategory)
    }

    override fun getItemCount(): Int = categories.size

    inner class CategoryViewHolder(private val binding: ItemCategoryBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(category: String, isSelected: Boolean) {
            binding.tvCategoryName.text = category
            binding.tvCategoryEmoji.text = categoryEmojis[category] ?: "📦"

            val ctx = binding.root.context
            if (isSelected) {
                binding.cardCategory.setCardBackgroundColor(ContextCompat.getColor(ctx, R.color.chipSelected))
                binding.tvCategoryName.setTextColor(ContextCompat.getColor(ctx, R.color.chipTextSelected))
            } else {
                binding.cardCategory.setCardBackgroundColor(ContextCompat.getColor(ctx, R.color.chipUnselected))
                binding.tvCategoryName.setTextColor(ContextCompat.getColor(ctx, R.color.chipTextUnselected))
            }

            binding.root.setOnClickListener {
                onCategoryClick(category)
            }
        }
    }
}
