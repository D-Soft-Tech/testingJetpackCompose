package com.adebayo.yoyotakehomeassessment.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.adebayo.yoyotakehomeassessment.ui.screens.UserDetailScreen
import com.adebayo.yoyotakehomeassessment.ui.screens.UsersListScreen

@Composable
fun AppNavigation(
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = AppScreen.UserList.route
    ) {
        composable(
            route = AppScreen.UserList.route
        ) {
            UsersListScreen(Modifier) {
                val route = AppScreen.UserDetails.createRoute(it)
                navController.navigateSingleTopTo(route)
            }
        }

        composable(
            route = "${AppScreen.UserDetails.route}/{${AppScreen.UserDetails.ARG_USER}}"
        ) { backStackEntry ->
            val encodedUser = backStackEntry.arguments?.getString(AppScreen.UserDetails.ARG_USER)
            val user = AppScreen.UserDetails.getUserFromArg(encodedUser)

            user?.let {
                UserDetailScreen(it)
            } ?: run {
                navController.navigateUp()
            }
        }
    }
}

fun NavHostController.navigateSingleTopTo(destinationRoute: String) =
    navigate(destinationRoute) {
        popUpTo(
            this@navigateSingleTopTo.graph.findStartDestination().id
        ) {
            saveState = true
        }
        launchSingleTop = true
        restoreState = true
    }