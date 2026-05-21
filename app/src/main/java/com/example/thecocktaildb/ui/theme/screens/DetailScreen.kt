package com.example.thecocktaildb.ui.theme.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage

@Composable
fun DetailScreen(cocktail: CocktailEntity) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text(text = cocktail.name, style = MaterialTheme.typography.titleLarge)
        cocktail.imageUrl?.let {
            AsyncImage(model = it, contentDescription = null, modifier = Modifier.height(200.dp))
        }
        Text(text = cocktail.instructions ?: "No instructions available")
    }
}