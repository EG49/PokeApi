package com.example.pokeapi.retrofit

import com.example.pokeapi.entidades.PokemonResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("pokemon")
    suspend fun getPokemons(@Query("limit") limit: Int = 100): PokemonResponse
}

