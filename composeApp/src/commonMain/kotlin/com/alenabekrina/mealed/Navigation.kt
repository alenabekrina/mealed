package com.alenabekrina.mealed

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.alenabekrina.mealed.login.LoginScreen
import com.alenabekrina.mealed.login.LoginViewModel
import com.alenabekrina.mealed.start.StartScreen
import com.alenabekrina.mealed.start.StartViewModel
import mealed.composeapp.generated.resources.Res
import mealed.composeapp.generated.resources.app_name
import org.jetbrains.compose.resources.StringResource

enum class MealedScreen(val title: StringResource) {
    Start(title = Res.string.app_name),
    Login(title = Res.string.app_name),
}

@Composable
fun NavigationTree(
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = MealedScreen.Start.name
    ) {
        composable(route = MealedScreen.Start.name) {
            StartScreen(
                viewModel = viewModel { StartViewModel() },
                navigateToLogin = {
                    navController.navigate(MealedScreen.Login.name)
                }
            )
        }
        composable(route = MealedScreen.Login.name) {
            LoginScreen(
                viewModel = viewModel { LoginViewModel() }
            )
        }
    }
}