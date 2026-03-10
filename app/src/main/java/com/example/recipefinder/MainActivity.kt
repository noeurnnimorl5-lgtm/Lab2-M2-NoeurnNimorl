package com.example.recipefinder

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.recipefinder.ui.detail.MealDetailScreen
import com.example.recipefinder.ui.home.HomeScreen
import com.example.recipefinder.ui.onboarding.OnboardingScreen
import com.example.recipefinder.ui.onboarding.OnboardingScreen2
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                val navController = rememberNavController()
                NavHost(
                    navController = navController,
                    startDestination = "onboarding1"
                ) {
                    composable("onboarding1") {
                        OnboardingScreen(navController)
                    }
                    composable("onboarding2") {
                        OnboardingScreen2(navController)
                    }
                    composable("home") {
                        HomeScreen(navController)
                    }
                    composable("detail/{mealId}") { backStack ->
                        val id = backStack.arguments?.getString("mealId") ?: ""
                        MealDetailScreen(
                            navController = navController,
                            mealId = id
                        )
                    }
                }
            }
        }
    }
}