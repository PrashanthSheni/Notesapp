package com.example.helloworld

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.helloworld.ui.theme.HelloWorldTheme

class `MainActivity` : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            HelloWorldTheme {
                val navController = rememberNavController()

                NavHost(
                    navController = navController,
                    startDestination = "main"
                ) {
                    composable("main") {
                        MainScreen(navController)
                    }

                    composable("detail/{title}/{description}") { backStackEntry ->
                        val title =
                            backStackEntry.arguments?.getString("title") ?: ""
                        val description =
                            backStackEntry.arguments?.getString("description") ?: ""

                        DetailScreen(
                            title = title,
                            description = description,
                            navController = navController
                        )
                    }
                }
            }
        }
    }
}