package com.example.multiverso.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.multiverso.domain.model.Character
import com.example.multiverso.domain.repository.CharacterRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * UI State representation for the Home screen following a sealed interface pattern.
 * Represents Loading, Success (with Pokémon and Rick & Morty characters), and Error states.
 */
sealed interface HomeUiState {
    data object Loading : HomeUiState
    data class Success(
        val pokemonCharacters: List<Character> = emptyList(),
        val rickAndMortyCharacters: List<Character> = emptyList()
    ) : HomeUiState
    data class Error(val message: String) : HomeUiState
}

/**
 * HomeViewModel managing the UI state and business logic for fetching characters
 * from both universes through [CharacterRepository].
 * Belongs to the Presentation layer.
 */
class HomeViewModel(
    private val characterRepository: CharacterRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<HomeUiState>(HomeUiState.Loading)
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        loadAllCharacters()
    }

    /**
     * Fetches Pokémon characters from the repository.
     */
    fun loadPokemonCharacters() {
        viewModelScope.launch {
            _uiState.value = HomeUiState.Loading
            val result = characterRepository.getPokemonCharacters()
            result.onSuccess { list ->
                val currentState = _uiState.value
                val rickAndMorty = if (currentState is HomeUiState.Success) currentState.rickAndMortyCharacters else emptyList()
                _uiState.value = HomeUiState.Success(
                    pokemonCharacters = list,
                    rickAndMortyCharacters = rickAndMorty
                )
            }.onFailure { error ->
                _uiState.value = HomeUiState.Error(error.localizedMessage ?: "Error loading Pokémon characters")
            }
        }
    }

    /**
     * Fetches Rick and Morty characters from the repository.
     */
    fun loadRickAndMortyCharacters() {
        viewModelScope.launch {
            _uiState.value = HomeUiState.Loading
            val result = characterRepository.getRickAndMortyCharacters()
            result.onSuccess { list ->
                val currentState = _uiState.value
                val pokemon = if (currentState is HomeUiState.Success) currentState.pokemonCharacters else emptyList()
                _uiState.value = HomeUiState.Success(
                    pokemonCharacters = pokemon,
                    rickAndMortyCharacters = list
                )
            }.onFailure { error ->
                _uiState.value = HomeUiState.Error(error.localizedMessage ?: "Error loading Rick and Morty characters")
            }
        }
    }

    /**
     * Fetches characters from both universes simultaneously.
     */
    fun loadAllCharacters() {
        viewModelScope.launch {
            _uiState.value = HomeUiState.Loading

            val pokemonResult = characterRepository.getPokemonCharacters()
            val rmResult = characterRepository.getRickAndMortyCharacters()

            if (pokemonResult.isSuccess && rmResult.isSuccess) {
                _uiState.value = HomeUiState.Success(
                    pokemonCharacters = pokemonResult.getOrDefault(emptyList()),
                    rickAndMortyCharacters = rmResult.getOrDefault(emptyList())
                )
            } else {
                val errorMsg = pokemonResult.exceptionOrNull()?.localizedMessage
                    ?: rmResult.exceptionOrNull()?.localizedMessage
                    ?: "Unknown error loading characters"
                _uiState.value = HomeUiState.Error(errorMsg)
            }
        }
    }

    /**
     * Refreshes all character data.
     */
    fun refreshData() {
        loadAllCharacters()
    }
}
