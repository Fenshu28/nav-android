package com.example.navform.data.network

import com.example.navform.data.model.CharacterResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface MarvelApiService {
    @GET("v1/public/characters")
    suspend fun getCharacters(
        @Query("nameStartsWith") name: String
    ): CharacterResponse
}
