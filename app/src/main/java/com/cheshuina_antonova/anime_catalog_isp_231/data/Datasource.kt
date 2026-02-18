package com.cheshuina_antonova.anime_catalog_isp_231.data
import com.cheshuina_antonova.anime_catalog_isp_231.R
import com.cheshuina_antonova.anime_catalog_isp_231.model.Anime
class Datasource {
    fun loadAnimeList(): List<Anime> {
        return listOf(
            Anime(
                titleResourcesId = R.string.anime1,
                descriptionResourceId = R.string.anime1_description,
                imageResourceId = R.drawable.anime1
            ),
            Anime(
                titleResourcesId = R.string.anime2,
                descriptionResourceId = R.string.anime2_description,
                imageResourceId = R.drawable.anime2
            ),
            Anime(
                titleResourcesId = R.string.anime3,
                descriptionResourceId = R.string.anime3_description,
                imageResourceId = R.drawable.anime3
            ),
            Anime(
                titleResourcesId = R.string.anime4,
                descriptionResourceId = R.string.anime4_description,
                imageResourceId = R.drawable.anime4
            ),
            Anime(
                titleResourcesId = R.string.anime5,
                descriptionResourceId = R.string.anime5_description,
                imageResourceId = R.drawable.anime5
            ),
            Anime(
                titleResourcesId = R.string.anime6,
                descriptionResourceId = R.string.anime6_description,
                imageResourceId = R.drawable.anime6
            ),
            Anime(
                titleResourcesId = R.string.anime7,
                descriptionResourceId = R.string.anime7_description,
                imageResourceId = R.drawable.anime7
            ),
            Anime(
                titleResourcesId = R.string.anime8,
                descriptionResourceId = R.string.anime8_description,
                imageResourceId = R.drawable.anime8
            ),
            Anime(
                titleResourcesId = R.string.anime9,
                descriptionResourceId = R.string.anime9_description,
                imageResourceId = R.drawable.anime9
            ),
            Anime(
                titleResourcesId = R.string.anime10,
                descriptionResourceId = R.string.anime10_description,
                imageResourceId = R.drawable.anime10
            )
        )
    }
}