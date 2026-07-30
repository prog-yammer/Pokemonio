package ru.progyammer.pokemonio.presentation.pokemonlist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.cachedIn
import dagger.hilt.android.lifecycle.HiltViewModel
import ru.progyammer.pokemonio.domain.GetPokemonListUseCase
import ru.progyammer.pokemonio.presentation.network.PokemonPagingSource
import javax.inject.Inject

@HiltViewModel
class PokemonListViewModel @Inject constructor(private val getPokemonListUseCase: GetPokemonListUseCase) : ViewModel() {

    val pokemonFlow = Pager(
        config = PagingConfig(
            pageSize = 3,
            initialLoadSize = 5,
            prefetchDistance = 2,
            enablePlaceholders = false
        ),
        pagingSourceFactory = { PokemonPagingSource(getPokemonListUseCase) }
    )
        .flow
        .cachedIn(viewModelScope)
}
