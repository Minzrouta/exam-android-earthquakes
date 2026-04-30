package com.epita.earthquakes.data.model

data class EarthquakeResponse(
    val features: List<EarthquakeFeature>
)

data class EarthquakeFeature(
    val id: String,
    val properties: EarthquakeProperties,
    val geometry: EarthquakeGeometry
)

data class EarthquakeProperties(
    val mag: Double?,
    val place: String?,
    val time: Long?,
    val url: String?,
    val title: String?
)

data class EarthquakeGeometry(
    val coordinates: List<Double>
)
