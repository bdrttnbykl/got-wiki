package com.example.myapplication.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface HouseDao {

    @Query("SELECT * FROM houses")
    suspend fun getAll(): List<HouseEntity>

    @Insert
    suspend fun insertAll(houses: List<HouseEntity>)

    @Query("SELECT COUNT(*) FROM houses")
    suspend fun count(): Int
}
