package com.example.recipefinder.data.local

import androidx.room.*
import androidx.room.Delete
import com.example.recipefinder.data.model.FavouriteMeal
import kotlinx.coroutines.flow.Flow

@Dao
interface FavouriteDao {

    @Query("SELECT * FROM favourite_meals")
    fun getAllFavourites(): Flow<List<FavouriteMeal>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavourite(meal: FavouriteMeal)

    @Delete
    suspend fun deleteFavourite(meal: FavouriteMeal)

    @Query("SELECT EXISTS(SELECT 1 FROM favourite_meals WHERE id = :id)")
    fun isFavourite(id: String): Flow<Boolean>
}