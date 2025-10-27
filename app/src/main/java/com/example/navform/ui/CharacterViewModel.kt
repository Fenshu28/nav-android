package com.example.navform.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.navform.data.model.MarvelCharacter
import com.example.navform.data.network.ApiClient
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CharacterViewModel : ViewModel() {

    private val _characters = MutableStateFlow<List<MarvelCharacter>>(emptyList())
    val characters: StateFlow<List<MarvelCharacter>> = _characters

    private val _character = MutableStateFlow<MarvelCharacter?>(null)
    val character: StateFlow<MarvelCharacter?> = _character

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    private var searchJob: Job? = null

    private val _favorites = MutableStateFlow<List<MarvelCharacter>>(emptyList())
    val favorites: StateFlow<List<MarvelCharacter>> = _favorites.asStateFlow()

    fun searchCharacters(nameStartsWith: String) {
        searchJob?.cancel()
        if (nameStartsWith.isBlank()) {
            _characters.value = emptyList()
            return
        }
        searchJob = viewModelScope.launch {
            delay(500) // Debounce
            _isLoading.value = true
            _error.value = null
            try {
                val response = ApiClient.instance.getCharacters(nameStartsWith)
                _characters.value = response.data.results
            } catch (e: Exception) {
                _error.value = "Error al buscar personajes: ${e.message}"
                _characters.value = emptyList()
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun getCharacter(characterId: Int) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                val response = ApiClient.instance.getCharacter(characterId)
                _character.value = response.data.results.firstOrNull()
            } catch (e: Exception) {
                _error.value = "Error al obtener el personaje: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun isFavorite(character: MarvelCharacter): Boolean {
        return _favorites.value.any { it.id == character.id }
    }

    fun addToFavorites(character: MarvelCharacter) {
        if (!isFavorite(character)) {
            _favorites.value = _favorites.value + character
        }
    }

    fun removeFromFavorites(character: MarvelCharacter) {
        _favorites.value = _favorites.value.filter { it.id != character.id }
    }
}
