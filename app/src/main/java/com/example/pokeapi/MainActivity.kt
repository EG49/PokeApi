package com.example.pokeapi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil3.compose.AsyncImage
import com.example.pokeapi.entidades.Pokemon
import com.example.pokeapi.ui.theme.PokeApiTheme
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import coil3.request.ImageRequest
import coil3.request.crossfade

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PokeApiTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    PokemonListScreen()
                }
            }
        }
    }
}


@Composable
fun PokemonListScreen(viewModel: MainViewModel = viewModel()){
    when(val state = viewModel.uiState){
        is PokemonUiState.Loading ->
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center){
                CircularProgressIndicator()

            }
        is PokemonUiState.Error -> Column(modifier = Modifier.fillMaxSize().padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center)
        {
            Text("Error: ${state.message}")
        }
        is PokemonUiState.Success -> LazyColumn(modifier = Modifier.fillMaxSize()) {
            items(state.pokemons) {
                    pokemon -> PokemonItem(pokemon)
            }

        }
    }
}


@Composable
fun PokemonItem(pokemon: Pokemon) {
    Row(modifier = Modifier.fillMaxWidth().padding(8.dp),
        verticalAlignment = Alignment.CenterVertically){
        val urlImagen = extraerIdDesdeUrl(pokemon.url)
        AsyncImage(model =
            ImageRequest.Builder(LocalContext.current).
            data(urlImagen).crossfade(true).build(),
            contentDescription = "Pokemon ${pokemon.name}",
            contentScale = ContentScale.Fit
        )
        //Text(text = urlImagen, modifier = Modifier.padding(start = 16.dp))
        var capitalize = pokemon.name
        capitalize = capitalize.replaceFirstChar{it.uppercase()}
        Text(text = capitalize, modifier = Modifier.padding(start = 16.dp))
        Text(text = urlImagen, modifier = Modifier.padding(start = 16.dp))
    }
}



fun extraerIdDesdeUrl(url: String): String {
    var urlImagen = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/{id}.png"
    var auxiliar:String = "/pokemon/"
    var indice = url.substring(url.indexOf(auxiliar)+auxiliar
        .length,url.lastIndexOf("/"))
    urlImagen = urlImagen.replace("{id}",indice)
    return urlImagen
}


