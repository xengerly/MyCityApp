package com.example.mycity

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import kotlin.collections.find

class CategoriesViewModel(private val savedStateHandle: SavedStateHandle) : ViewModel() {

    val categories: List<CategoryOfPlaces> = PlaceInformation.places
    val placesCategory: Map<String, List<Place>> = PlaceInformation.categoryPlaces
    var selectedCategory: CategoryOfPlaces? by mutableStateOf(null)
    var selectedPlace: Place? by mutableStateOf(null)


    init {
        var savedCategoryId: String? = savedStateHandle.get<String>("selected_category_id")
        var savedPlaceId: String? = savedStateHandle.get<String>("selected_place_id")

        if(savedCategoryId != null){
            selectedCategory = categories.find { it.id == savedCategoryId }
        }

        if (savedCategoryId != null && savedPlaceId != null){
            selectedPlace = getPlaceById(savedPlaceId!!, savedCategoryId!!)
        }

    }


    fun getPlacesByCategoryId(categoryId: String): List<Place> {
        return placesCategory[categoryId] ?: emptyList()
    }

    fun getPlaceById(placeId: String, categoryId: String): Place? {
        return getPlacesByCategoryId(categoryId).find { it.id == placeId }
    }

    fun getSelectCategory(category: CategoryOfPlaces) {
        selectedCategory = category
        savedStateHandle.remove<String>("selected_place_id")
        savedStateHandle.set("selected_category_id", category.id)
    }

    fun getSelectedPlace(placeId: String, categoryId: String) {
        selectedPlace = getPlaceById(placeId, categoryId)
        savedStateHandle.set("selected_place_id", placeId)
    }

}