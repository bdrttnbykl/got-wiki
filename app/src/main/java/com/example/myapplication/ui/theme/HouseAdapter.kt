package com.example.myapplication.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.R
import com.example.myapplication.data.local.HouseEntity

class HouseAdapter(
    private val houses: List<HouseEntity>,
    private val onClick: (HouseEntity) -> Unit   // 👈 YENİ
) : RecyclerView.Adapter<HouseAdapter.HouseViewHolder>() {

    class HouseViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imgHouse: ImageView = view.findViewById(R.id.imgHouse)
        val txtName: TextView = view.findViewById(R.id.txtName)
        val txtMotto: TextView = view.findViewById(R.id.txtMotto)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HouseViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_house, parent, false)
        return HouseViewHolder(view)
    }

    override fun onBindViewHolder(holder: HouseViewHolder, position: Int) {
        val house = houses[position]

        holder.txtName.text = house.name
        holder.txtMotto.text = house.motto

        val imageRes = when (house.name) {
            "Stark" -> R.drawable.stark
            "Lannister" -> R.drawable.lannister
            "Targaryen" -> R.drawable.targaryen
            "Baratheon" -> R.drawable.baratheon
            "Arryn" -> R.drawable.arryn
            "Greyjoy" -> R.drawable.greyjoy
            "Tyrell" -> R.drawable.tyrell
            "Tully" -> R.drawable.tully
            "Martell" -> R.drawable.martell
            "Velaryon" -> R.drawable.velaryon
            else -> R.drawable.ic_launcher_foreground
        }

        holder.imgHouse.setImageResource(imageRes)


        holder.itemView.setOnClickListener {
            onClick(house)
        }
    }

    override fun getItemCount(): Int = houses.size
}
