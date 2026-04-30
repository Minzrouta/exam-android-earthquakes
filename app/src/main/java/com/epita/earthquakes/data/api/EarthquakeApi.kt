package com.epita.earthquakes.data.api

import com.epita.earthquakes.data.model.EarthquakeResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface EarthquakeApi {
    @GET("query")
    suspend fun getEarthquakes(
        @Query("format") format: String,
        @Query("starttime") starttime: String,
        @Query("endtime") endtime: String,
        @Query("minlatitude") minlatitude: Double,
        @Query("minlongitude") minlongitude: Double,
        @Query("maxlatitude") maxlatitude: Double,
        @Query("maxlongitude") maxlongitude: Double,
        @Query("minmagnitude") minmagnitude: Double,
        @Query("orderby") orderby: String
    ): EarthquakeResponse
}
