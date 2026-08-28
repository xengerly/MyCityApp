package com.example.mycity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.mycity.ui.theme.MyCityTheme


class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyCityTheme {
                val windowSize = calculateWindowSizeClass(this)
                AppNavigation(windowSize = windowSize.widthSizeClass)
            }
        }
    }
}


@Composable
fun AppNavigation(
    navHost: NavHostController = rememberNavController(),
    windowSize: WindowWidthSizeClass,
    viewModel: CategoriesViewModel = viewModel(),
) {

    val contentType: MyCityContentType = when (windowSize) {
        WindowWidthSizeClass.Expanded -> MyCityContentType.LIST_AND_DETAILS
        else -> MyCityContentType.LIST_ONLY
    }

    if (contentType == MyCityContentType.LIST_AND_DETAILS) {
        Row(modifier = Modifier.fillMaxSize()) {
            CategoriesScreen(
                onCategoryClick = { category ->
                    viewModel.getSelectCategory(category)
                },
                appViewModel = viewModel,
                modifier = Modifier.weight(1f)
            )

            Places(
                categoryId = viewModel.selectedCategory?.id ?: "",
                onPlaceClick = { place ->
                    viewModel.getSelectedPlace(place.id, viewModel.selectedCategory?.id ?: "")
                },
                appViewModel = viewModel,
                onBackClick = { viewModel.selectedPlace = null },
                modifier = Modifier.weight(2f)
            )

            viewModel.selectedPlace?.let { place ->
                PlaceInfo(
                    place = place,
                    onBackClick = { viewModel.selectedPlace = null },
                    modifier = Modifier.weight(3f)
                )
            } ?: Spacer(modifier = Modifier.weight(3f))


        }
    } else {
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
                    onPlaceClick = { place ->
                        navHost.navigate("recommendations/${categoryId}/${place.id}")
                    }

                )
            }

            composable(route = "recommendations/{categoryId}/{placeId}") { backStackEntry ->
                val categoryId = backStackEntry.arguments?.getString("categoryId") ?: ""
                val placeId = backStackEntry.arguments?.getString("placeId") ?: ""

                val places = viewModel.getPlaceById(placeId = placeId, categoryId = categoryId)

                if (places != null) {
                    PlaceInfo(
                        place = places,
                        onBackClick = { navHost.popBackStack() }
                    )
                } else {
                    Text(
                        text = "Ошибка :("
                    )
                }


            }
        }
    }

}


@Preview(widthDp = 1000)
@Composable
fun ExpandedPreview(){
    AppNavigation(
        windowSize = WindowWidthSizeClass.Expanded
    )
}













