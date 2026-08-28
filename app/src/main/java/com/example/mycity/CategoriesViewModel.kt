package com.example.mycity

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import kotlin.collections.find

class CategoriesViewModel : ViewModel() {

    val categories: List<CategoryOfPlaces> = PlaceInformation.places
    val placesCategory: Map<String, List<Place>> = PlaceInformation.categoryPlaces
    var selectedCategory: CategoryOfPlaces? by mutableStateOf(null)
    var selectedPlace: Place? by mutableStateOf(null)


    fun getPlacesByCategoryId(categoryId: String): List<Place> {
        return placesCategory[categoryId] ?: emptyList()
    }

    fun getPlaceById(placeId: String, categoryId: String): Place? {
        return getPlacesByCategoryId(categoryId).find { it.id == placeId}
    }

    fun getSelectCategory(category: CategoryOfPlaces){
        selectedCategory = category
    }
    fun getSelectedPlace(placeId: String, categoryId: String){
        selectedPlace = getPlaceById(placeId, categoryId)
    }

}