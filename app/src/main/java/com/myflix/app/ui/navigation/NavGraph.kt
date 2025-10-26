package com.myflix.app.ui.navigation

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.myflix.app.ui.screens.DetailScreen
import com.myflix.app.ui.screens.HomeScreen
import com.myflix.app.ui.screens.MovieScreen
import com.myflix.app.ui.screens.SplashScreen
import com.myflix.app.ui.screens.TvShowScreen

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Home : Screen("home")
    object Movies : Screen("movies")
    object TvShows : Screen("tvshows")
    object Detail : Screen("detail/{titleId}") {
        fun createRoute(titleId: Int) = "detail/$titleId"
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {
        composable(Screen.Splash.route) {
            SplashScreen(navController)
        }

        composable(Screen.Home.route) {
            HomeScreen(navController)
        }

        composable(Screen.Movies.route) {
            MovieScreen(navController)
        }

        composable(Screen.TvShows.route) {
            TvShowScreen(navController)
        }

        composable(
            route = Screen.Detail.route,
            arguments = listOf(navArgument("titleId") { type = NavType.IntType })
        ) { backStackEntry ->
            val titleId = backStackEntry.arguments?.getInt("titleId") ?: 0
            DetailScreen(navController, titleId)
        }
    }
}