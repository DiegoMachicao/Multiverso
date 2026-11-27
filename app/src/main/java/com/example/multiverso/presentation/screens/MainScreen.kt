package com.example.multiverso.presentation.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

/**
 * Main Compose Screen component.
 * Belongs to the Presentation layer.
 */
@Composable
fun MainScreen(
    modifier: Modifier = Modifier,
    title: String = "Multiverso"
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(text = title)
    }
}
