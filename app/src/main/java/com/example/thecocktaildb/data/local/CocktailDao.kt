package com.example.thecocktaildb.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface CocktailDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(cocktails: List<CocktailEntity>)

    @Query("SELECT * FROM cocktails")
    suspend fun getAll(): List<CocktailEntity>

    @Query("SELECT * FROM cocktails WHERE id = :id")
    suspend fun getById(id: String): CocktailEntity?
}