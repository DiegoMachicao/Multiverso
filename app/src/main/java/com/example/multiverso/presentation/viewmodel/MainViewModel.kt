package com.example.multiverso.presentation.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * UI State representation for the Main screen.
 */
data class MainUiState(
    val title: String = "Multiverso",
    val isLoading: Boolean = false
)

/**
 * ViewModel for managing UI state and business logic interactions for the presentation layer.
 */
class MainViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(MainUiState())
    val uiState: StateFlow<MainUiState> = _uiState.asStateFlow()

    // TODO: Add methods to handle user actions and update UI state.
}
