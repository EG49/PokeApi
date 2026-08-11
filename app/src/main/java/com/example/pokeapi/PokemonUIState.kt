package com.example.pokeapi

import com.example.pokeapi.entidades.Pokemon

sealed class PokemonUiState {

    object Loading : PokemonUiState()
    data class Success(val pokemons: List<Pokemon>) : PokemonUiState()
    data class Error(val message: String) : PokemonUiState()

}