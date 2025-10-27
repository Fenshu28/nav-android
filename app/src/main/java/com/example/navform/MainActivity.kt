package com.example.navform

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.navform.ui.CharacterViewModel
import com.example.navform.ui.DetailScreen
import com.example.navform.ui.FavoritesScreen
import com.example.navform.ui.SearchScreen
import com.example.navform.ui.theme.NavFormTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NavFormTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    val characterViewModel: CharacterViewModel = viewModel()
                    NavHost(navController = navController, startDestination = "search") {
                        composable("search") {
                            SearchScreen(navController = navController, viewModel = characterViewModel)
                        }
                        composable(
                            "detail/{characterId}",
                            arguments = listOf(
                                navArgument("characterId") { type = NavType.IntType }
                            )
                        ) { backStackEntry ->
                            val characterId = backStackEntry.arguments?.getInt("characterId") ?: 0
                            DetailScreen(characterId = characterId, viewModel = characterViewModel)
                        }
                        composable("favorites") {
                            FavoritesScreen(navController = navController, viewModel = characterViewModel)
                        }
                    }
                }
            }
        }
    }
}