package com.example.thecocktaildb.data.local.repository

import com.example.thecocktaildb.data.local.remote.CocktailApi
import com.example.thecocktaildb.utils.CocktailDao
import com.example.thecocktaildb.utils.CocktailEntity

class CocktailRepository(
    private val api: CocktailApi,
    private val dao: CocktailDao
) {
    suspend fun getCocktails(ingredient: String): List<CocktailEntity> {
        val response = api.getCocktailsByIngredient(ingredient)
        val cocktails = response.drinks.map {
            CocktailEntity(it.idDrink, it.strDrink, null, null, it.strDrinkThumb)
        }
        dao.insertAll(cocktails)
        return cocktails
    }

    suspend fun getCocktailById(id: String): CocktailEntity? {
        return dao.getById(id)
    }
}