package com.example.thecocktaildb.data.local.remote

import retrofit2.http.GET
import retrofit2.http.Query

data class CocktailResponse(
    val drinks: List<CocktailDto>
)

data class CocktailDto(
    val idDrink: String,
    val strDrink: String,
    val strDrinkThumb: String?
)

interface CocktailApi {
    @GET("filter.php")
    suspend fun getCocktailsByIngredient(@Query("i") ingredient: String): CocktailResponse
}