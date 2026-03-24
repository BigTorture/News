package com.example.news.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.news.presentation.screens.options.OptionsScreen
import com.example.news.presentation.screens.subscriptions.SubscriptionsScreen

@Composable
fun NavGraph() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = Screen.Subscription.route
    ) {
        composable(Screen.Subscription.route) {
            SubscriptionsScreen(
                onNavigateToSetting = {
                    navController.navigate(route = Screen.Options.route)
                }
            )
        }
        composable(Screen.Options.route) {
            OptionsScreen (
                toSubscriptionScreen = {
                    navController.popBackStack()
                }
            )
        }
    }
}

sealed class Screen(val route: String) {
    data object Subscription: Screen(route = "subscriptions")
    data object Options: Screen(route = "options")
}