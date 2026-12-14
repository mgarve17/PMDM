package com.example.a2_3_4.navigation

import android.annotation.SuppressLint
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.a2_3_4.views.DetailView
import com.example.a2_3_4.views.HomeView

@SuppressLint("NewApi")
@Composable
fun navManager(

){
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = "Home"
    ) {
        composable(route = "Home") {
            HomeView(navController = navController)
        }

        composable(
            route = "Detail/{id}",
            arguments = listOf(
                navArgument("id"){ type = NavType.IntType }
            )
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("id") ?: -1
            DetailView(
                navController = navController,
                idAccion= id
            )
        }

        }
}