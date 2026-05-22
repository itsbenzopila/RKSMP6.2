package com.example.nobel.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.nobel.domain.model.NobelPrize
import com.example.nobel.presentation.model.rememberNobelStateHolder
import com.example.nobel.presentation.screens.LaureateDetailScreen
import com.example.nobel.presentation.screens.LaureatesListScreen

@Composable
fun AppNavigation(
    navController: NavHostController = rememberNavController()
) {
    val sharedSelection = remember { mutableMapOf<String, NobelPrize>() }
    val stateHolder = rememberNobelStateHolder()

    NavHost(navController = navController, startDestination = "list") {
        composable("list") {
            LaureatesListScreen(
                stateHolder = stateHolder,
                onPrizeClick = { prize ->
                    sharedSelection["selected"] = prize
                    navController.navigate("detail")
                }
            )
        }
        composable("detail") {
            val prize = sharedSelection["selected"]
            if (prize != null) {
                LaureateDetailScreen(prize = prize, onBackClick = { navController.popBackStack() })
            }
        }
    }
}