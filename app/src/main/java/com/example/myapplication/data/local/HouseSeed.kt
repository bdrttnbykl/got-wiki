package com.example.myapplication.data.local

import com.example.myapplication.R

object HouseSeed {

    fun getHouses(): List<HouseEntity> = listOf(
        HouseEntity("stark", "Stark", "Winter is Coming", "#2E3440", R.drawable.stark),
        HouseEntity("lannister", "Lannister", "Hear Me Roar", "#8B0000", R.drawable.lannister),
        HouseEntity("targaryen", "Targaryen", "Fire and Blood", "#000000", R.drawable.targaryen),
        HouseEntity("baratheon", "Baratheon", "Ours Is the Fury", "#FFD700", R.drawable.baratheon),
        HouseEntity("arryn", "Arryn", "As High as Honor", "#1E90FF", R.drawable.arryn),
        HouseEntity("greyjoy", "Greyjoy", "We Do Not Sow", "#2F4F4F", R.drawable.greyjoy),
        HouseEntity("tyrell", "Tyrell", "Growing Strong", "#228B22", R.drawable.tyrell),
        HouseEntity("tully", "Tully", "Family, Duty, Honor", "#1E3A8A", R.drawable.tully),
        HouseEntity("martell", "Martell", "Unbowed, Unbent, Unbroken", "#C0392B", R.drawable.martell),
        HouseEntity("velaryon", "Velaryon", "The Old, the True, the Brave", "#20B2AA", R.drawable.velaryon)
    )
}

