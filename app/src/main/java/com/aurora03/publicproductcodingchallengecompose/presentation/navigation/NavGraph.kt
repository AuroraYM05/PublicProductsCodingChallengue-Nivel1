package com.aurora03.publicproductcodingchallengecompose.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.aurora03.publicproductcodingchallengecompose.presentation.home.ProductListScreen
import com.aurora03.publicproductcodingchallengecompose.presentation.details.ProductDetailScreen


@Composable
fun AppNavGraph(
    navController: NavHostController
){
    NavHost(
        navController = navController,
        startDestination = Screen.ProductList
    ){
        composable<Screen.ProductList>{
            ProductListScreen(
                onNavigateToDetail = { productId ->
                    navController.navigate(Screen.ProductDetail(productId = productId))
                }
            )
        }

        composable<Screen.ProductDetail> { backStackEntry ->
            val productDetailRoute = backStackEntry.toRoute<Screen.ProductDetail>()
            ProductDetailScreen(
                productId = productDetailRoute.productId,
                onNavigateBack = {navController.popBackStack()}
            )
        }
    }
}