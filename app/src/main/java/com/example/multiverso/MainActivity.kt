package com.example.multiverso

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.multiverso.presentation.screens.DetailScreen
import com.example.multiverso.presentation.screens.HomeScreen
import com.example.multiverso.presentation.viewmodel.HomeViewModel
import com.example.multiverso.presentation.viewmodel.HomeViewModelFactory
import com.example.multiverso.ui.theme.MultiversoTheme

class MainActivity : ComponentActivity() {

    private val homeViewModel: HomeViewModel by viewModels { HomeViewModelFactory() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MultiversoTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MultiversoNavGraph(viewModel = homeViewModel)
                }
            }
        }
    }
}

@Composable
fun MultiversoNavGraph(viewModel: HomeViewModel) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "home") {
        composable("home") {
            HomeScreen(
                viewModel = viewModel,
                onCharacterClick = { character ->
                    val encodedUrl = java.net.URLEncoder.encode(character.imageUrl ?: "", "UTF-8")
                    val encodedExtra = java.net.URLEncoder.encode(character.extraInfo ?: "", "UTF-8")
                    navController.navigate("detail/${character.id}/${character.name}/$encodedUrl/$encodedExtra")
                }
            )
        }
        composable(
            route = "detail/{id}/{name}/{imageUrl}/{extraInfo}",
            arguments = listOf(
                navArgument("id") { type = NavType.IntType },
                navArgument("name") { type = NavType.StringType },
                navArgument("imageUrl") { type = NavType.StringType },
                navArgument("extraInfo") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("id") ?: 0
            val name = backStackEntry.arguments?.getString("name") ?: ""
            val imageUrl = backStackEntry.arguments?.getString("imageUrl") ?: ""
            val extraInfo = backStackEntry.arguments?.getString("extraInfo") ?: ""

            val decodedImageUrl = java.net.URLDecoder.decode(imageUrl, "UTF-8")
            val decodedExtraInfo = java.net.URLDecoder.decode(extraInfo, "UTF-8")

            val character = com.example.multiverso.domain.model.Character(
                id = id,
                name = name,
                imageUrl = decodedImageUrl.ifBlank { null },
                extraInfo = decodedExtraInfo
            )

            DetailScreen(
                character = character,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
