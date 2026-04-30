package com.epita.earthquakes.data.repository

import com.epita.earthquakes.data.api.RetrofitInstance
import com.epita.earthquakes.data.model.EarthquakeFeature
import com.epita.earthquakes.model.GeographicArea

class EarthquakeRepository {
    suspend fun getEarthquakes(year: Int, area: GeographicArea): List<EarthquakeFeature> =
        RetrofitInstance.api.getEarthquakes(
            format = "geojson",
            starttime = "$year-01-01",
            endtime = "$year-12-31",
            minlatitude = area.minLat,
            minlongitude = area.minLon,
            maxlatitude = area.maxLat,
            maxlongitude = area.maxLon,
            minmagnitude = 5.0,
            orderby = "magnitude"
        ).features
}
