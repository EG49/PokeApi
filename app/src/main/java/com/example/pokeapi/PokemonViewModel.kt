package com.example.pokeapi

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pokeapi.retrofit.RetrofitInstance
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {

    private val _uiState = mutableStateOf<PokemonUiState>(PokemonUiState.Loading)
    var uiState: PokemonUiState
        get() = _uiState.value
        set(value) { _uiState.value = value }

    init {
        viewModelScope.launch {
            uiState = try {
                PokemonUiState.Success(RetrofitInstance.api.getPokemons().results)
            }catch (e: Exception){
                PokemonUiState.Error(e.localizedMessage ?: "Error desconocido")
            }
        }
    }
}