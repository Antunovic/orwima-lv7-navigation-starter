package com.example.lv7

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController, startDestination = "list") {
        composable("list") {
            TaskListScreen(
                onTaskClick = { task -> navController.navigate("details/${task.id}") }
            )
        }
        composable("details/{taskId}") { entry ->
            val id = entry.arguments?.getString("taskId")?.toInt()
            val task = allTasks.first { it.id == id }

            TaskDetailsScreen(task = task, onBack = { navController.popBackStack() })
        }
    }
}
