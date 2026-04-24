package com.fluper.curve_user_android.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.fluper.curve_user_android.R

class CuisineAdapter(
    private val context: Context,
    private val cuisines: List<String>,
    private val selectedCuisines: MutableList<String>
) : RecyclerView.Adapter<CuisineAdapter.CuisineViewHolder>() {

    // ViewHolder class to hold each item
    inner class CuisineViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val checkBox: CheckBox = itemView.findViewById(R.id.cuisine_checkbox)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CuisineViewHolder {
        val view = LayoutInflater.from(context).inflate(R.layout.item_cuisine, parent, false)
        return CuisineViewHolder(view)
    }

    override fun onBindViewHolder(holder: CuisineViewHolder, position: Int) {
        val cuisine = cuisines[position]
        holder.checkBox.text = cuisine

        // Set initial state of checkbox
        holder.checkBox.isChecked = selectedCuisines.contains(cuisine)

        // Handle checkbox change event
        holder.checkBox.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                if (!selectedCuisines.contains(cuisine)) {
                    selectedCuisines.add(cuisine)
                    //Toast.makeText(context, "$cuisine selected", Toast.LENGTH_SHORT).show()
                }
            } else {
                selectedCuisines.remove(cuisine)
                //Toast.makeText(context, "$cuisine unselected", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun getItemCount(): Int = cuisines.size
}
