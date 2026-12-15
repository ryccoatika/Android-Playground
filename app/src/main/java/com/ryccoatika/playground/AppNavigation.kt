package com.ryccoatika.playground

import androidx.compose.runtime.Composable
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.ryccoatika.playground.ui.MainRoute

internal sealed class Screen(
    val route: String,
) {
    object Main : Screen("main")
}

@Composable
fun AppNavigation(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Main.route,
    ) {
        addMainScreen()
    }
}

fun NavGraphBuilder.addMainScreen() {
    composable(
        route = Screen.Main.route,
    ) {
        MainRoute()
    }
}
