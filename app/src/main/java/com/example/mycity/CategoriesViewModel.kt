package com.example.mycity

import androidx.lifecycle.ViewModel
import kotlin.collections.find

class CategoriesViewModel : ViewModel() {

    val categories: List<CategoryOfPlaces> = PlaceInformation.places
    val placesCategory: Map<String, List<Place>> = PlaceInformation.categoryPlaces

    fun getPlacesByCategoryId(categoryId: String): List<Place> {
        return placesCategory[categoryId] ?: emptyList()
    }

    fun getPlaceById(placeId: String, categoryId: String): Place? {
        return getPlacesByCategoryId(categoryId).find { it.id == placeId}
    }

}