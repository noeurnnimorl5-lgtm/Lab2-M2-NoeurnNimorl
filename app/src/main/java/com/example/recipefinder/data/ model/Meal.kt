package com.example.recipefinder.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.gson.annotations.SerializedName


data class Ingredient(
    @SerializedName("ingredient")
    val name: String = "",
    @SerializedName("measure")
    val measure: String = ""
)

data class Meal(
    @SerializedName("id")
    val id: String = "",

    @SerializedName("meal")
    val name: String = "",

    @SerializedName("category")
    val category: String = "",

    @SerializedName("area")
    val area: String = "",

    @SerializedName("instructions")
    val instructions: String = "",

    @SerializedName("meal_thumb")
    val imageUrl: String = "",

    @SerializedName("tags")
    val tags: String? = null,

    @SerializedName("youtube")
    val youtube: String? = null,

    @SerializedName("ingredients")
    val ingredients: List<Ingredient> = emptyList()
)

@Entity(tableName = "favourite_meals")
data class FavouriteMeal(
    @PrimaryKey
    val id: String,
    val name: String,
    val category: String,
    val area: String,
    val instructions: String,
    val imageUrl: String
)

fun Meal.toFavourite() = FavouriteMeal(id, name, category, area, instructions, imageUrl)
fun FavouriteMeal.toMeal() = Meal(id, name, category, area, instructions, imageUrl)