package com.example.habittracker.presentation.components

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.habittracker.presentation.viewmodel.HabitViewModel

@Composable
fun AppNavigation() {

    val navController = rememberNavController()


    NavHost(
        navController = navController,
        startDestination = "home"

    ) {

        composable("home") {
            HabitScreen(
                onHabitDetailClicked = { navController.navigate("habitDetail/$it") },
                onCreateGoalScreen = { navController.navigate("createGoal") }
            )
        }
        composable("habitDetail/{habit_id}") { backStackEntry ->
            val habitId = backStackEntry.arguments?.getString("habitId")
            HabitDetailScreen(habitId = habitId) {
                navController.popBackStack("home", false)
            }
        }
        composable("createGoal") {
            CreateGoalScreen() {
                navController.popBackStack("home", false)
            }
        }
    }
}