package com.example.hospitalmanagementsystem.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.hospitalmanagementsystem.ui.theme.screens.register.RegisterScreen

const val ROUTE_REGISTER = "register"
const val ROUTE_LOGIN = "login"

@Composable
fun AppNavHost(
    navController: NavHostController = rememberNavController(),
    startDestination: String = ROUTE_REGISTER,
    loginScreen: () -> Unit
) {

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(ROUTE_REGISTER) {
            RegisterScreen(navController)
        }

        composable(ROUTE_LOGIN) {
            loginScreen()
        }
    }
}

