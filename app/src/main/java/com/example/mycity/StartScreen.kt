package com.example.mycity

import androidx.annotation.DrawableRes
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mycity.PlaceInformation.places


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoriesScreen(
    onCategoryClick: (CategoryOfPlaces) -> Unit,
    appViewModel: CategoriesViewModel,
    modifier: Modifier = Modifier
) {

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "Рекомендуемые места") }
            )
        },
        modifier = modifier
    )
    { innerPadding ->
        LazyColumn(contentPadding = innerPadding) {
            items(appViewModel.categories) { category ->
                CardCategoryOfPlaces(
                    category = category,
                    onCategoryClick = onCategoryClick,
                    modifier = Modifier
                        .fillParentMaxWidth()
                        .padding(8.dp)

                )
            }
        }
    }


}

@Composable
private fun CardCategoryOfPlaces(
    category: CategoryOfPlaces,
    onCategoryClick: (CategoryOfPlaces) -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = { onCategoryClick(category) },
        modifier = modifier
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            CategoryOfPlacesImage(
                imageCategory = category.categoryImage,
                modifier = Modifier.size(72.dp)
            )
            Text(
                text = stringResource(category.categoryName),
                color = Color.Black,
                modifier = Modifier.padding(start = 16.dp)
            )
        }
    }
}

@Composable
private fun CategoryOfPlacesImage(
    @DrawableRes imageCategory: Int,
    modifier: Modifier = Modifier
) {
    Image(
        painter = painterResource(imageCategory),
        contentDescription = null,
        modifier = modifier
    )
}

