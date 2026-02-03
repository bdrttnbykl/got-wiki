package com.example.myapplication.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.R

class CharacterAdapter(
    private var list: List<Character>
) : RecyclerView.Adapter<CharacterAdapter.VH>() {

    inner class VH(v: View) : RecyclerView.ViewHolder(v) {
        val tvName: TextView = v.findViewById(R.id.tvName)
        val tvTitle: TextView = v.findViewById(R.id.tvTitle)
        val tvDescription: TextView = v.findViewById(R.id.tvDescription)

        var expanded = false
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_character, parent, false)
        return VH(v)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val c = list[position]

        holder.tvName.text = c.name
        holder.tvTitle.text = c.title
        holder.tvDescription.text = c.description


        holder.tvDescription.maxLines = if (holder.expanded) Int.MAX_VALUE else 3


        holder.itemView.setOnClickListener {
            holder.expanded = !holder.expanded
            holder.tvDescription.maxLines =
                if (holder.expanded) Int.MAX_VALUE else 3
        }
    }

    override fun getItemCount(): Int = list.size

    fun update(newList: List<Character>) {
        list = newList
        notifyDataSetChanged()
    }
}
