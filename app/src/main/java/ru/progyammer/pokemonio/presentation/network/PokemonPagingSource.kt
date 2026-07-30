package ru.progyammer.pokemonio.presentation.network

import androidx.paging.PagingSource
import androidx.paging.PagingState
import ru.progyammer.pokemonio.domain.GetPokemonListUseCase
import ru.progyammer.pokemonio.domain.model.Pokemon


class PokemonPagingSource(private val getPokemonListUseCase: GetPokemonListUseCase) : PagingSource<Int, Pokemon>() {
    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Pokemon> {
        return try {
            val offset = params.key ?: 0
            val limit = params.loadSize

            val pokemons: List<Pokemon> = getPokemonListUseCase(offset, limit)

            LoadResult.Page(
                data = pokemons,
                prevKey = if (offset == 0) null else offset - limit,
                nextKey = if (pokemons.isEmpty()) null else offset + pokemons.size
            )
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, Pokemon>): Int? {
        return state.anchorPosition?.let { anchorPosition ->
            state.closestPageToPosition(anchorPosition)?.prevKey?.plus(state.config.pageSize)
                ?: state.closestPageToPosition(anchorPosition)?.nextKey?.minus(state.config.pageSize)
        }
    }
}