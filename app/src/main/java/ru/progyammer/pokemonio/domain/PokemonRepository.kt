package ru.progyammer.pokemonio.domain

import ru.progyammer.pokemonio.domain.model.Pokemon

interface PokemonRepository {
    suspend fun getPokemons(offset: Int, limit: Int): List<Pokemon>
}