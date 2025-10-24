package com.example.navform.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.navform.data.model.MarvelCharacter
import com.example.navform.data.network.ApiClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CharacterViewModel : ViewModel() {

    private val _characters = MutableStateFlow<List<MarvelCharacter>>(emptyList())
    val characters: StateFlow<List<MarvelCharacter>> = _characters

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    fun searchCharacters(nameStartsWith: String) {
        if (nameStartsWith.isBlank()) {
            _characters.value = emptyList()
            return
        }
        _isLoading.value = true
        _error.value = null
        viewModelScope.launch {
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
}
