package com.example.recipefinder.data.model

import com.google.gson.annotations.SerializedName

data class Category(
    @SerializedName("id")
    val id: String = "",
    @SerializedName("category")
    val name: String = "",
    @SerializedName("category_thumb")
    val thumb: String = "",
    @SerializedName("category_description")
    val description: String = ""
)








