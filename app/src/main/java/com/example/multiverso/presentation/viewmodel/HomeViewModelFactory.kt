package com.example.multiverso.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.multiverso.data.remote.RetrofitClient
import com.example.multiverso.data.repository.CharacterRepositoryImpl
import com.example.multiverso.domain.repository.CharacterRepository

/**
 * Factory for creating [HomeViewModel] instances with production dependencies.
 * Belongs to the Presentation layer.
 */
class HomeViewModelFactory(
    private val repository: CharacterRepository = CharacterRepositoryImpl(
        RetrofitClient.pokemonApi,
        RetrofitClient.rickAndMortyApi
    )
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(HomeViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return HomeViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
