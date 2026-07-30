package ru.progyammer.pokemonio.presentation.pokemonlist.views

import androidx.recyclerview.widget.DiffUtil
import ru.progyammer.pokemonio.domain.model.Pokemon

class PokemonDiffCallback : DiffUtil.ItemCallback<Pokemon>() {
    override fun areItemsTheSame(oldItem: Pokemon, newItem: Pokemon): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(oldItem: Pokemon, newItem: Pokemon): Boolean {
        return oldItem == newItem
    }
}
