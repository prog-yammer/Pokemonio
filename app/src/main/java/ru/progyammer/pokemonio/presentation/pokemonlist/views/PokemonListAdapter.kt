package ru.progyammer.pokemonio.presentation.pokemonlist.views

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.paging.PagingDataAdapter
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import ru.progyammer.pokemonio.R
import ru.progyammer.pokemonio.domain.model.Pokemon

class PokemonListAdapter : PagingDataAdapter<Pokemon, PokemonListAdapter.PostViewHolder>(PokemonDiffCallback()) {

    class PostViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val nameView: TextView = view.findViewById(R.id.pokemon_name)
        val imageView: ImageView = view.findViewById(R.id.pokemon_image)
        val heightView: TextView = view.findViewById(R.id.pokemon_height)
        val widthView: TextView = view.findViewById(R.id.pokemon_width)
        val baseExperienceView: TextView = view.findViewById(R.id.pokemon_base_experience)
        val abilitiesView: TextView = view.findViewById(R.id.pokemon_abilities)

        val statKeyView: TextView = view.findViewById(R.id.pokemon_stat_key)
        val statValueView: TextView = view.findViewById(R.id.pokemon_stat_value)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_pokemon, parent, false)
        return PostViewHolder(view)
    }

    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        val pokemon = getItem(position) ?: return

        holder.apply {
            nameView.text = pokemon.name.uppercase()
            Glide.with(itemView.context)
                .load(pokemon.imageUrl)
                .into(imageView)

            heightView.text = pokemon.height.toString()
            widthView.text = pokemon.weight.toString()
            baseExperienceView.text = pokemon.baseExperience.toString()
            abilitiesView.text = pokemon.abilities.joinToString(", ") { it.name }

            statKeyView.text = pokemon.stats.keys.joinToString("\n") { "$it:" }
            statValueView.text = pokemon.stats.values.joinToString("\n")
        }
    }
}
