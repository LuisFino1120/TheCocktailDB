package com.example.thecocktaildb.ui.theme.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun AppNavHost(viewModel: CocktailViewModel) {
    val navController = rememberNavController()
    NavHost(navController, startDestination = "home") {
        composable("home") {
            HomeScreen(viewModel) { id ->
                navController.navigate("detail/$id")
            }
        }
        composable("detail/{id}") { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id") ?: return@composable
            val cocktail = viewModel.cocktails.value.first { it.id == id }
            DetailScreen(cocktail)
        }
    }
}