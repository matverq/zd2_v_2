package com.bignerdranch.android.pract2_api_watch.presentation

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface  RecipeDao {
    @Query("SELECT * FROM recipes_table")

    fun getAllRecipes() : List<Recipe>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insertRecipe(recipe: Recipe)
    @Delete
    fun deleteRecipe(recipe: Recipe)
}