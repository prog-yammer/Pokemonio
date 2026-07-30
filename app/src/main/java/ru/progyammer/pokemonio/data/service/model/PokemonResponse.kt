package ru.progyammer.pokemonio.data.service.model

import com.google.gson.annotations.SerializedName
import ru.progyammer.pokemonio.domain.model.Ability
import ru.progyammer.pokemonio.domain.model.Pokemon

data class PokemonResponse(
    val id: Int,
    val name: String,
    val height: Int,
    val weight: Int,
    @SerializedName("base_experience") val baseExperience: Int,
    val abilities: List<AbilityResource>,
    val stats: List<StatResource>,
) {
    fun toPokemon() = Pokemon(
        id,
        name,
        "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/$id.png",
        height,
        weight,
        baseExperience,
        abilities.map { Ability(it.ability.name) },
        stats.associate { it.stat.name.replaceFirstChar { it.titlecase() } to it.baseStat },
    )
}
