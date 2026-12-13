package com.example.applicationgestioninventario.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.applicationgestioninventario.presentation.ui.screens.LoginScreen
import com.example.applicationgestioninventario.presentation.ui.screens.RegisterScreen

@Composable
fun NavGraph(){
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Login.route
    ){
        composable(route = Screen.Login.route){
            LoginScreen(navController = navController)
            }
            composable(route = Screen.Register.route){
                RegisterScreen(navController = navController)
            }
    }
}