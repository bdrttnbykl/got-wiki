package com.example.myapplication.data.local

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "houses")
data class HouseEntity(

    @PrimaryKey
    @ColumnInfo(name = "id")
    val id: String,

    @ColumnInfo(name = "name")
    val name: String,

    @ColumnInfo(name = "motto")
    val motto: String,

    @ColumnInfo(name = "color")
    val color: String,

    @ColumnInfo(name = "image_res")
    val imageRes: Int
)
