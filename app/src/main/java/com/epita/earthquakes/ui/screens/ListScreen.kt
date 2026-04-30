package com.epita.earthquakes.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.epita.earthquakes.data.model.EarthquakeFeature
import com.epita.earthquakes.ui.viewmodel.EarthquakeViewModel
import com.epita.earthquakes.ui.viewmodel.EarthquakesUiState

@Composable
fun ListScreen(
    viewModel: EarthquakeViewModel,
    onEarthquakeClick: (EarthquakeFeature) -> Unit,
    onBackClick: () -> Unit
) {
    val area = viewModel.selectedArea ?: return

    Column(modifier = Modifier.fillMaxSize()) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = area.imageRes),
                contentDescription = area.name,
                contentScale = ContentScale.Fit,
                modifier = Modifier.fillMaxHeight(0.85f)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Text(
                text = viewModel.selectedYear.toString(),
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(3f),
            contentAlignment = Alignment.Center
        ) {
            when (val state = viewModel.uiState) {
                is EarthquakesUiState.Loading -> CircularProgressIndicator()
                is EarthquakesUiState.Error -> Text("Erreur : ${state.message}")
                is EarthquakesUiState.Success -> {
                    LazyColumn(modifier = Modifier.fillMaxSize()) {
                        items(state.earthquakes) { earthquake ->
                            Text(
                                text = earthquake.properties.title ?: "",
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { onEarthquakeClick(earthquake) }
                                    .padding(horizontal = 16.dp, vertical = 14.dp)
                            )
                            HorizontalDivider()
                        }
                    }
                }
            }
        }
    }
}
