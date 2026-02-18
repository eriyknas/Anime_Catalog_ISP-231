package com.cheshuina_antonova.anime_catalog_isp_231.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Anime (
    @StringRes val titleResourcesId: Int,
    @StringRes val descriptionResourceId: Int,
    @DrawableRes val imageResourceId: Int
)