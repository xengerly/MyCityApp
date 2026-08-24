package com.example.mycity

import android.R.attr.category
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.mycity.ui.theme.MyCityTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyCityTheme {
                AppNavigation()
            }
        }
    }
}


@Composable
fun AppNavigation(
    navHost: NavHostController = rememberNavController()
) {


    NavHost(navController = navHost, startDestination = "categories") {
        composable("categories") {
            CategoriesScreen(
                onCategoryClick = { category ->
                    navHost.navigate("recommendations/${category.id}")
                }
            )
        }

        composable("recommendations/{categoryId}") { backStackEntry ->
            val categoryId = backStackEntry.arguments?.getString("categoryId") ?: ""

            Places(
                categoryId = categoryId,
                onBackClick = { navHost.popBackStack() },

            )
        }

        composable(route = "recommendations/{categoryId}/{placeId}") { backStackEntry ->
            val categoryId = backStackEntry.arguments?.getString("categoryId") ?: ""
            val placeId = backStackEntry.arguments?.getString("placeId") ?: ""


        }
    }
}