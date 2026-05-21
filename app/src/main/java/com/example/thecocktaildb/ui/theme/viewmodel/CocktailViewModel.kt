package com.example.thecocktaildb.ui.theme.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CocktailViewModel(private val repository: CocktailRepository) : ViewModel() {

    private val _cocktails = MutableStateFlow<List<CocktailEntity>>(emptyList())
    val cocktails: StateFlow<List<CocktailEntity>> = _cocktails

    fun loadCocktails(ingredient: String) {
        viewModelScope.launch {
            val data = repository.getCocktails(ingredient)
            _cocktails.value = data
        }
    }
}