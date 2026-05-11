package com.harikasurabhi.newsapp.ui.base

import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.harikasurabhi.newsapp.ui.countries.CountriesRoute
import com.harikasurabhi.newsapp.ui.image.ImageRoute
import com.harikasurabhi.newsapp.ui.mainmenu.MainMenuRoute
import com.harikasurabhi.newsapp.ui.newssource.NewsSourceRoute
import com.harikasurabhi.newsapp.ui.next.NextRoute
import com.harikasurabhi.newsapp.ui.search.SearchRoute
import com.harikasurabhi.newsapp.ui.topheadline.TopHeadLineRoute

sealed class Route(val name: String) {

    object MainMenu : Route("mainMenu")
    object TopHeadLine : Route("topHeadLine")

    object NewsSource : Route("source")

    object Countries : Route("countries")
    object Search : Route("search")
    object Image : Route("imageScreen/{imageUrl}") {
        fun createRoute(url: String) = "imageScreen/$url"
    }

    object Next : Route("next")
}

@Composable
fun NewsNavHost() {

    val navController = rememberNavController()
    val context = LocalContext.current

    NavHost(
        navController = navController, startDestination = Route.MainMenu.name
    ) {
        composable(route = Route.MainMenu.name) {
            MainMenuRoute(topHeadLineClick = {
                navController.navigate(Route.TopHeadLine.name)
            }, sourceButtonClick = {
                navController.navigate(Route.NewsSource.name)
            }, countriesButtonClick = {
                navController.navigate(Route.Countries.name)
            }, searchButtonClick = {
                navController.navigate(Route.Search.name)
            })
        }

        composable(route = Route.TopHeadLine.name) {
            TopHeadLineRoute(onNewsClick = {
                // navController.navigate(Route.Next.name)
                navController.navigate(Route.Image.createRoute(Uri.encode(it) ?: ""))
            })
        }

        composable(route = Route.Countries.name) {
            CountriesRoute()
        }

        composable(route = Route.Image.name) { backStackEntry ->
            val imageUrl = backStackEntry.arguments?.getString("imageUrl")
            ImageRoute(imageUrl ?: "")
        }

        composable(route = Route.Next.name) {
            NextRoute()
        }

        composable(route = Route.NewsSource.name) {
            NewsSourceRoute()
        }

        composable(route = Route.Search.name) {
            SearchRoute()
        }
    }
}