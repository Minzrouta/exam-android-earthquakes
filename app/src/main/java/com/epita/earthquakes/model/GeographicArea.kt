package com.epita.earthquakes.model

import com.epita.earthquakes.R

data class GeographicArea(
    val name: String,
    val imageRes: Int,
    val minLat: Double,
    val minLon: Double,
    val maxLat: Double,
    val maxLon: Double
)

val geographicAreas = listOf(
    GeographicArea("France",      R.drawable.img_france,      41.3,  -5.2,  51.1,  8.3),
    GeographicArea("Japan",       R.drawable.img_japan,       24.0, 122.0,  46.0, 146.0),
    GeographicArea("United States", R.drawable.img_us,        24.0, -125.0, 49.5, -66.0),
    GeographicArea("New Zealand", R.drawable.img_newzealand, -47.5, 165.0, -34.0, 178.5)
)
