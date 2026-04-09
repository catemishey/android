package com.example.hospitalmanagementsystem.navigation

import com.example.hospitalmanagementsystem.ui.theme.screens.dashboard.DashboardScreen




import android.R
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.hospitalmanagementsystem.ui.theme.screens.login.LoginScreen
import com.example.hospitalmanagementsystem.ui.theme.screens.logout.LogoutScreen
import com.example.hospitalmanagementsystem.ui.theme.screens.register.RegisterScreen


@Composable
fun AppNavHost(navController: NavHostController = rememberNavController(),
               startDestination: String = ROUTE_REGISTER){
    NavHost(navController,startDestination= startDestination){
        composable(ROUTE_REGISTER) { RegisterScreen(navController=navController)}
        composable(ROUTE_LOGIN) { LoginScreen(navController=navController) }
        composable(ROUTE_DASHBOARD){DashboardScreen(navController = navController)}
        composable(ROUTE_LOGOUT){ LogoutScreen(navController = navController) }
    }
}

