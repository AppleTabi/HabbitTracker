package com.example.doga.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.doga.data.UserRepository
import com.example.doga.ui.screens.LoginScreen
import com.example.doga.ui.screens.RegisterScreen
import com.example.doga.ui.screens.WelcomeScreen


@Composable
fun NavGraph() {
    val navController = rememberNavController()
    val context = LocalContext.current


    val user = UserRepository.loadUser(context)
    val remembered = UserRepository.isRemembered(context)
    val startDestination =
        if(user != null && remembered) "welcome/${user.email}" else "login"

    NavHost(navController, startDestination = startDestination){
        composable(route="login") { LoginScreen(navController) }
        composable(route="register") { RegisterScreen(navController) }
        composable ("welcome/{email}") {
                backStackEntry ->
            val email = backStackEntry.arguments?.getString("email") ?: ""
            WelcomeScreen(email, navController)
        }
    }
}
