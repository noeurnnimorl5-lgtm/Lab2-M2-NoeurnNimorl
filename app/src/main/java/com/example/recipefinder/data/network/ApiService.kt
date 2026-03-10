package com.example.recipefinder.data.network

import com.example.recipefinder.data.model.Category
import com.example.recipefinder.data.model.Meal
import retrofit2.http.GET
import retrofit2.http.Header

interface ApiService {

    @GET("meals")
    suspend fun getMeals(
        @Header("X-DB-NAME") dbName: String
    ): List<Meal>

    @GET("categories")
    suspend fun getCategories(
        @Header("X-DB-NAME") dbName: String
    ): List<Category>

  //to get single meal
    @GET("meals/{id}")
    suspend fun getMealById(
        @Header("X-DB-NAME") dbName: String,
        @retrofit2.http.Path("id") id: String
    ): Meal
}
