package ru.progyammer.pokemonio.presentation

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import ru.progyammer.pokemonio.data.NetworkPokemonRepository
import ru.progyammer.pokemonio.data.service.PokemonApi
import ru.progyammer.pokemonio.domain.GetPokemonListUseCase
import ru.progyammer.pokemonio.domain.PokemonRepository

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides
    fun provideRetrofit(): Retrofit =
        Retrofit.Builder()
            .baseUrl("https://pokeapi.co/api/v2/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()

    @Provides
    fun providePokemonApi(retrofit: Retrofit): PokemonApi =
        retrofit.create(PokemonApi::class.java)

    @Provides
    fun providePokemonRepository(pokemonApi: PokemonApi): PokemonRepository =
        NetworkPokemonRepository(pokemonApi)

    @Provides
    fun provideGetPokemonListUseCase(repository: PokemonRepository): GetPokemonListUseCase =
        GetPokemonListUseCase(repository)
}
