package com.example.my_app

import androidx.annotation.DrawableRes

data class ListItem(
    val title: String,
    val description: String,
    @DrawableRes val imageResId: Int
)
