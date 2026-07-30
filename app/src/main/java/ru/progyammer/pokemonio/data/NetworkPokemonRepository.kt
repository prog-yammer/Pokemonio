package ru.progyammer.pokemonio.data

import ru.progyammer.pokemonio.data.service.PokemonApi
import ru.progyammer.pokemonio.domain.model.Pokemon
import ru.progyammer.pokemonio.domain.PokemonRepository

class NetworkPokemonRepository constructor(private val apiService: PokemonApi) : PokemonRepository {
    override suspend fun getPokemons(offset: Int, limit: Int): List<Pokemon> {
        return apiService.pokemon(offset, limit).results.map {
            apiService.pokemon(it.name).toPokemon()
        }
    }
}
