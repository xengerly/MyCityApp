package com.example.mycity

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class CategoryOfPlaces(
    val id: String,
    @DrawableRes val categoryImage: Int,
    @StringRes val categoryName: Int
)

data class Place(
    val id: String,
    @DrawableRes val placeImage: Int,
    @StringRes val placeName: Int,
    @StringRes val description: Int
)

object PlaceInformation {

    val places = listOf(
        CategoryOfPlaces(categoryImage = R.drawable.water_park, categoryName = R.string.water_parks, id = "Аквапарки"),
        CategoryOfPlaces(categoryImage = R.drawable.park, categoryName = R.string.parks, id = "Парки"),
        CategoryOfPlaces(categoryImage = R.drawable.mall, categoryName = R.string.malls, id = "Торговые центры"),
        CategoryOfPlaces(categoryImage = R.drawable.coffee_shop, categoryName = R.string.сoffee_shops, id = "Кофейни"),
        CategoryOfPlaces(categoryImage = R.drawable.theaters, categoryName = R.string.theaters, id = "Театры")
    )


    val categoryPlaces: Map<String, List<Place>> = mapOf(
        "Аквапарки" to listOf(
            Place(id = "morion", placeImage = R.drawable.morion, placeName = R.string.water_park_name1, description = R.string.morion_description),
            Place(id = "luzhniki", placeImage = R.drawable.luzhniki, placeName = R.string.water_park_name2, description = R.string.luzhniki_description),
            Place(id = "caribbean", placeImage = R.drawable.caribbean, placeName = R.string.water_park_name3, description = R.string.сaribbean_description),
            Place(id = "fantasy", placeImage = R.drawable.fantasy, placeName = R.string.water_park_name4, description = R.string.fantasy_description)
        ),

        "Парки" to listOf(
            Place(id = "tsaritsyno", placeImage = R.drawable.tsaritsyno, placeName = R.string.park_name1, description = R.string.tsaritsyno_description),
            Place(id = "yuri_luzhkov", placeImage = R.drawable.yuri_luzhkov, placeName = R.string.park_name2, description = R.string.Yuri_Luzhkov_description),
            Place(id = "bitter", placeImage = R.drawable.bitter, placeName = R.string.park_name3, description = R.string.bitter_description),
            Place(id = "sokolniki", placeImage = R.drawable.sokolniki, placeName = R.string.park_name4, description = R.string.sokolniki_description),
            Place(id = "ostankino", placeImage = R.drawable.ostankino, placeName = R.string.park_name5, description = R.string.ostankino_description)
        ),

        "Торговые центры" to listOf(
            Place(id = "columbus", placeImage = R.drawable.columbus, placeName = R.string.mall_name1, description = R.string.columbus_description),
            Place(id = "aviapark", placeImage = R.drawable.aviapark, placeName = R.string.mall_name2, description = R.string.aviapark_description),
            Place(id = "gagarinsky", placeImage = R.drawable.gagarinsky, placeName = R.string.mall_name3, description = R.string.gagarinsky_description),
            Place(id = "european", placeImage = R.drawable.european, placeName = R.string.mall_name4, description = R.string.european_description),
            Place(id = "afimoll", placeImage = R.drawable.afimoll, placeName = R.string.mall_name5, description = R.string.afimoll_description)
        ),

        "Кофейни" to listOf(
            Place(id = "zdraste", placeImage = R.drawable.zdraste, placeName = R.string.coffee_shop_name1, description = R.string.zdraste_description),
            Place(id = "inn", placeImage = R.drawable.inn, placeName = R.string.coffee_shop_name2, description = R.string.inn_description),
            Place(id = "finch", placeImage = R.drawable.finch, placeName = R.string.coffee_shop_name3, description = R.string.finch_description),
            Place(id = "rocket", placeImage = R.drawable.rocket, placeName = R.string.coffee_shop_name4, description = R.string.rockets_description),
            Place(id = "surf", placeImage = R.drawable.surf, placeName = R.string.coffee_shop_name5, description = R.string.surf_description)
        ),

        "Театры" to listOf(
            Place(id = "big", placeImage = R.drawable.big, placeName = R.string.theater_name1, description = R.string.big_description),
            Place(id = "crave", placeImage = R.drawable.crave, placeName = R.string.theater_name2, description = R.string.crave_description),
            Place(id = "broadway", placeImage = R.drawable.broadway, placeName = R.string.theater_name3, description = R.string.broadway_description)
        )
    )

}