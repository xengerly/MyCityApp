package com.example.mycity


import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Places(
    categoryId: String,
    onPlaceClick: (Place) -> Unit,
    onBackClick: (() -> Unit)? = null,
    appViewModel: CategoriesViewModel,
    modifier: Modifier = Modifier
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    when (categoryId) {
                        "water_parks" -> Text("Аквапарки")
                        "parks" -> Text("Парки")
                        "mall" -> Text("Торговые центры")
                        "coffee_shop" -> Text("Кофейни")
                        "theater" -> Text("Театры")
                    }
                },
                navigationIcon = {
                    if (onBackClick != null) {
                        IconButton(onClick = onBackClick) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Назад"
                            )
                        }
                    }
                }
            )
        },
        modifier = modifier
    ) { innerPadding ->
        var isVisible by remember { mutableStateOf(false) }

        LaunchedEffect(Unit) { // Сразу после создания экрана переключаем состояние на true
            isVisible = true
        }

        LazyColumn(contentPadding = innerPadding) {
            itemsIndexed(appViewModel.getPlacesByCategoryId(categoryId)) { index, place ->
                AnimatedVisibility(
                    visible = isVisible,
                    enter = fadeIn(animationSpec = androidx.compose.animation.core.tween(
                        durationMillis = 400,
                        delayMillis = index * 80
                    )) + slideInVertically(
                        animationSpec = androidx.compose.animation.core.tween(
                            durationMillis = 400,
                            delayMillis = index * 80
                        ),
                        initialOffsetY = { it / 2 }
                    )
                ) {
                    CardPlace(
                        place = place,
                        onPlaceClick = onPlaceClick,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp)
                    )
                }

            }
        }
    }
}

@Composable
private fun CardPlace(
    place: Place,
    onPlaceClick: (Place) -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = { onPlaceClick(place) },
        modifier = modifier
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Image(
                painter = painterResource(place.placeImage),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxHeight()
                    .width(125.dp)
            )
            Text(
                text = stringResource(place.placeName),
                color = Color.Black,
                modifier = Modifier.padding(start = 16.dp)
            )
        }
    }
}

