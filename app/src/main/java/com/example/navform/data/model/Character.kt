package com.example.navform.data.model

data class CharacterResponse(
    val data: CharacterDataContainer
)

data class CharacterDataContainer(
    val results: List<MarvelCharacter>
)

data class MarvelCharacter(
    val id: Int,
    val name: String,
    val description: String,
    val thumbnail: Thumbnail
)

data class Thumbnail(
    val path: String,
    val extension: String
) {
    fun getUrl(): String {
        return "$path.$extension".replace("http://", "https://")
    }
}
