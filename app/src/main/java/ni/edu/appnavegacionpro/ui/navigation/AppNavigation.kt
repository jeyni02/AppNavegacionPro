package ni.edu.appnavegacionpro.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.*
import ni.edu.appnavegacionpro.ui.screens.*

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "home") {

        composable("home") {
            HomeScreen(
                onGoToDetail = { nombre ->
                    navController.navigate("detail/$nombre")
                },
                onGoToProfile = {
                    navController.navigate("profile")
                }
            )
        }

        composable("detail/{nombre}") { backStackEntry ->
            val nombre = backStackEntry.arguments?.getString("nombre") ?: "Usuario"

            DetailScreen(
                nombre = nombre,
                onBack = { navController.popBackStack() },
                onGoToProfile = {
                    navController.navigate("profile") {
                        popUpTo("home")
                    }
                }
            )
        }

        composable("profile") {
            ProfileScreen(
                onBack = { navController.popBackStack() },
                onGoHome = {
                    navController.navigate("home") {
                        popUpTo("home") { inclusive = true }
                    }
                }
            )
        }
    }
}