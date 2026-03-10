package com.example.recipefinder.data.repository
import com.example.recipefinder.data.local.FavouriteDao
import com.example.recipefinder.data.model.FavouriteMeal
import com.example.recipefinder.data.model.Meal
import com.example.recipefinder.data.model.toFavourite
import com.example.recipefinder.data.network.ApiService
import kotlinx.coroutines.flow.Flow
import com.example.recipefinder.data.model.Category
import javax.inject.Inject
import javax.inject.Singleton
// like Kitchen Manager (Repository) think of odering food
@Singleton
class MealRepository @Inject constructor(
    private val apiService: ApiService,
    private val favouriteDao: FavouriteDao
) {
    private val myGuid = "1580a535-7185-4fbd-8476-d46730ccbe04"
    suspend fun getMeals(): List<Meal> {
        return apiService.getMeals(myGuid)
    }
    suspend fun getCategories(): List<Category> {
        return apiService.getCategories(myGuid)
    }
    suspend fun getMealById(id: String): Meal {
        return apiService.getMealById(myGuid, id)
    }
    fun getFavourites(): Flow<List<FavouriteMeal>> {
        return favouriteDao.getAllFavourites()
    }

    fun isFavourite(id: String): Flow<Boolean> {
        return favouriteDao.isFavourite(id)
    }

    suspend fun addFavourite(meal: Meal) {
        favouriteDao.insertFavourite(meal.toFavourite())
    }

    suspend fun removeFavourite(meal: Meal) {
        favouriteDao.deleteFavourite(meal.toFavourite())
    }
}