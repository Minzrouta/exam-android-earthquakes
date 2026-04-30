package com.epita.earthquakes.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.epita.earthquakes.data.model.EarthquakeFeature
import com.epita.earthquakes.data.repository.EarthquakeRepository
import com.epita.earthquakes.model.GeographicArea
import kotlinx.coroutines.launch

sealed class EarthquakesUiState {
    data object Loading : EarthquakesUiState()
    data class Success(val earthquakes: List<EarthquakeFeature>) : EarthquakesUiState()
    data class Error(val message: String) : EarthquakesUiState()
}

class EarthquakeViewModel : ViewModel() {

    private val repository = EarthquakeRepository()

    var selectedYear by mutableIntStateOf(2025)
        private set

    var selectedArea by mutableStateOf<GeographicArea?>(null)
        private set

    var selectedEarthquake by mutableStateOf<EarthquakeFeature?>(null)
        private set

    var uiState by mutableStateOf<EarthquakesUiState>(EarthquakesUiState.Loading)
        private set

    fun selectYear(year: Int) {
        selectedYear = year
    }

    fun selectArea(area: GeographicArea) {
        selectedArea = area
    }

    fun selectEarthquake(earthquake: EarthquakeFeature) {
        selectedEarthquake = earthquake
    }

    fun fetchEarthquakes() {
        val area = selectedArea ?: return
        uiState = EarthquakesUiState.Loading
        viewModelScope.launch {
            uiState = try {
                EarthquakesUiState.Success(repository.getEarthquakes(selectedYear, area))
            } catch (e: Exception) {
                EarthquakesUiState.Error(e.message ?: "Network error")
            }
        }
    }
}
