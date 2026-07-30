package ru.progyammer.pokemonio.data.service

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query
import ru.progyammer.pokemonio.data.service.model.PokemonListResponse
import ru.progyammer.pokemonio.data.service.model.PokemonResponse


interface PokemonApi {
    @GET("pokemon")
    suspend fun pokemon(@Query("offset") offset: Int, @Query("limit") limit: Int): PokemonListResponse

    @GET("pokemon/{name}")
    suspend fun pokemon(@Path("name") name: String): PokemonResponse
}
