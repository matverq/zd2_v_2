package com.bignerdranch.android.pract2_api_watch.presentation

import  androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName="recipes_table")
data class Recipe (
    @PrimaryKey val id: Int,
    val title: String,
    val calories: String,
    val protein: String
)