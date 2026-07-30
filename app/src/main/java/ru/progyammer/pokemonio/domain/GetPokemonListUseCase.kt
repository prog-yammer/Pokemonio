package ru.progyammer.pokemonio.domain

class GetPokemonListUseCase(private val repository: PokemonRepository) {
    suspend operator fun invoke(offset: Int, limit: Int) = repository.getPokemons(offset, limit)
}
