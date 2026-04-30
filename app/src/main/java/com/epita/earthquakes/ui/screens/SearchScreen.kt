package com.epita.earthquakes.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.LocalMinimumInteractiveComponentSize
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.epita.earthquakes.model.geographicAreas
import com.epita.earthquakes.ui.components.EarthQuakesTitle
import com.epita.earthquakes.ui.viewmodel.EarthquakeViewModel

@Composable
fun SearchScreen(
    viewModel: EarthquakeViewModel,
    onAreaClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        EarthQuakesTitle()

        Spacer(modifier = Modifier.weight(1f))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            (2025 downTo 2021).forEach { year ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    CompositionLocalProvider(
                        LocalMinimumInteractiveComponentSize provides Dp.Unspecified
                    ) {
                        RadioButton(
                            selected = viewModel.selectedYear == year,
                            onClick = { viewModel.selectYear(year) }
                        )
                    }
                    Text(text = year.toString())
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        val areas = geographicAreas
        Column(modifier = Modifier.fillMaxWidth()) {
            Row(modifier = Modifier.fillMaxWidth()) {
                AreaImage(
                    area = areas[0],
                    modifier = Modifier.weight(1f),
                    onClick = { viewModel.selectArea(areas[0]); onAreaClick() }
                )
                AreaImage(
                    area = areas[1],
                    modifier = Modifier.weight(1f),
                    onClick = { viewModel.selectArea(areas[1]); onAreaClick() }
                )
            }
            Row(modifier = Modifier.fillMaxWidth()) {
                AreaImage(
                    area = areas[2],
                    modifier = Modifier.weight(1f),
                    onClick = { viewModel.selectArea(areas[2]); onAreaClick() }
                )
                AreaImage(
                    area = areas[3],
                    modifier = Modifier.weight(1f),
                    onClick = { viewModel.selectArea(areas[3]); onAreaClick() }
                )
            }
        }

        Spacer(modifier = Modifier.weight(1f))
    }
}

@Composable
private fun AreaImage(
    area: com.epita.earthquakes.model.GeographicArea,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Image(
        painter = painterResource(id = area.imageRes),
        contentDescription = area.name,
        contentScale = ContentScale.Fit,
        modifier = modifier
            .aspectRatio(1f)
            .padding(4.dp)
            .border(1.dp, Color.Black)
            .clickable { onClick() }
    )
}
