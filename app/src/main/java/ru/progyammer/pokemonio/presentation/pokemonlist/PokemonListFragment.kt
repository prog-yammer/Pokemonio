package ru.progyammer.pokemonio.presentation.pokemonlist

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import ru.progyammer.pokemonio.R
import ru.progyammer.pokemonio.presentation.pokemonlist.views.PokemonListAdapter


@AndroidEntryPoint
class PokemonListFragment : Fragment() {

    private val viewModel: PokemonListViewModel by viewModels()
    private val adapter = PokemonListAdapter()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_pokemon_list, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val postsView: RecyclerView = view.findViewById(R.id.pokemon_list)
        postsView.layoutManager = LinearLayoutManager(requireContext())
        postsView.adapter = adapter

        lifecycleScope.launch {
            viewModel.pokemonFlow.collectLatest { pagingData ->
                adapter.submitData(pagingData)
            }
        }
    }
}
