package ru.progyammer.pokemonio.domain.model

data class Pokemon(
    val id: Int,
    val name: String,
    val imageUrl: String,
    val height: Int,
    val weight: Int,
    val baseExperience: Int,
    val abilities: List<Ability>,
    val stats: Map<String, Int>,
)
