package com.aurora03.publicproductcodingchallengecompose.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.aurora03.publicproductcodingchallengecompose.presentation.home.ProductListScreen


@Composable
fun AppNavGraph(
    navController: NavHostController
){
    NavHost(
        navController = navController,
        startDestination = Screen.ProductList
    ){
        composable<Screen.ProductList>{
            ProductListScreen()
        }
    }
}