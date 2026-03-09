package com.example.omnitrixwearosapp.model

data class Alien(
    val id: String,
    val name: String,
    val description: String = "",
    val iconResId: Int? = null,
    val silhouetteResId: Int? = null,
    val transformationSoundResId: Int? = null
)
