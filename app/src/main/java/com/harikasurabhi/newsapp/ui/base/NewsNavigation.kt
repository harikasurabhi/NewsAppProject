package com.harikasurabhi.newsapp.ui.base

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.harikasurabhi.newsapp.ui.topheadline.TopHeadLineRoute

sealed class Route(val name: String) {
    object TopHeadLineRoute : Route("topHeadLine")
}

@Composable
fun NewsNavHost() {
    val navController = rememberNavController()
    val context = LocalContext.current

    NavHost(
        navController = navController,
        startDestination = Route.TopHeadLineRoute.name
    ) {
        composable(route = Route.TopHeadLineRoute.name){
            TopHeadLineRoute()
        }
    }
}