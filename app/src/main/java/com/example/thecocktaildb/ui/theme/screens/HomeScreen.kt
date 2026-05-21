package com.example.thecocktaildb.ui.theme.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen(viewModel: CocktailViewModel, onClick: (String) -> Unit) {
    val cocktails by viewModel.cocktails.collectAsState()
    LazyColumn {
        items(cocktails) { cocktail ->
            Text(
                text = cocktail.name,
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onClick(cocktail.id) }
                    .padding(16.dp)
            )
        }
    }
}