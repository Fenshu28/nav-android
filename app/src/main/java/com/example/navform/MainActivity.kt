package com.example.navform

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.navform.ui.DetailScreen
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
                    NavHost(navController = navController, startDestination = "search") {
                        composable("search") {
                            SearchScreen(navController = navController)
                        }
                        composable(
                            "detail/{characterId}/{characterName}",
                            arguments = listOf(
                                navArgument("characterId") { type = NavType.IntType },
                                navArgument("characterName") { type = NavType.StringType }
                            )
                        ) { backStackEntry ->
                            val characterId = backStackEntry.arguments?.getInt("characterId") ?: 0
                            val characterName = backStackEntry.arguments?.getString("characterName") ?: ""
                            DetailScreen(characterId = characterId, characterName = characterName)
                        }
                    }
                }
            }
        }
    }
}