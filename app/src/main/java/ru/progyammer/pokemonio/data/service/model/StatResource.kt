package ru.progyammer.pokemonio.data.service.model

import com.google.gson.annotations.SerializedName

data class StatResource(
    @SerializedName("base_stat") val baseStat: Int,
    val stat: NamedResource,
)
