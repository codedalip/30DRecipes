package com.example.a30drecipes.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Dish (
    @StringRes val nameRes: Int,
    @StringRes val descriptionRes: Int,
    @DrawableRes val imageRes: Int,
    @StringRes val ingredientRes: Int,
    @StringRes val instructionsRes: Int,

    )