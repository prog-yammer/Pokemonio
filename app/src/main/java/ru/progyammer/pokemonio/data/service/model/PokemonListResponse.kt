package ru.progyammer.pokemonio.data.service.model

data class PokemonListResponse(
    val count: Int,
    val results: List<NamedResource>,
)
