package com.example.mycity

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.StateFlow

class CategoriesViewModel(private val savedStateHandle: SavedStateHandle) : ViewModel() {

    val categories: List<CategoryOfPlaces> = PlaceInformation.places
    val placesCategory: Map<String, List<Place>> = PlaceInformation.categoryPlaces

    private val initialCategoryId = savedStateHandle.get<String>("selected_category_id")
    private val initialPlaceId = savedStateHandle.get<String>("selected_place_id")

    var selectedCategoryId: String? by mutableStateOf(initialCategoryId)
        private set

    var selectedPlaceId: String? by mutableStateOf(initialPlaceId)
        private set


    // 3. Вычисляемые свойства для UI
    val selectedCategory: CategoryOfPlaces?
        get() = selectedCategoryId?.let { id -> categories.find { it.id == id } }

    val selectedPlace: Place?
        get() {
            val pId = selectedPlaceId
            val cId = selectedCategoryId
            return if (pId != null && cId != null) {
                getPlaceById(pId, cId)
            } else {
                null
            }
        }

    fun getPlacesByCategoryId(categoryId: String): List<Place> {
        return placesCategory[categoryId] ?: emptyList()
        // Примечание: лучше использовать selectedCategoryId ?: categoryId, но оставим как есть для совместимости
    }

    fun getPlaceById(placeId: String, categoryId: String): Place? {
        return getPlacesByCategoryId(categoryId).find { it.id == placeId }
    }

    // 4. Действия
    fun getSelectCategory(category: CategoryOfPlaces) {
        selectedCategoryId = category.id
        selectedPlaceId = null

        selectedCategoryId = category.id
        selectedPlaceId = null
    }

    fun getSelectedPlace(placeId: String, categoryId: String) {
        selectedPlaceId = placeId
        selectedCategoryId = categoryId

        savedStateHandle["selected_category_id"] = categoryId
        savedStateHandle["selected_place_id"] = placeId
    }

    fun clearSelectedPlace() {
        selectedPlaceId = null
        savedStateHandle.remove<String>("selected_place_id")
    }

    fun clearSelectedCategory(){

    }

}