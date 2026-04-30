package com.epita.earthquakes.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.epita.earthquakes.ui.components.AppPurple
import com.epita.earthquakes.ui.viewmodel.EarthquakeViewModel

private const val MAPBOX_TOKEN =
    "pk.eyJ1IjoiYnJ1Y2V3YXluZW9uemV3ZWIiLCJhIjoiY200cTJudm9pMHZ4eTJrcXFveGJsNGt3ZSJ9.45YbDFudhlE628c54BSGPQ"

@Composable
fun DetailsScreen(
    viewModel: EarthquakeViewModel,
    onBackClick: () -> Unit
) {
    val earthquake = viewModel.selectedEarthquake ?: return
    val context = LocalContext.current

    val lon = earthquake.geometry.coordinates.getOrNull(0) ?: 0.0
    val lat = earthquake.geometry.coordinates.getOrNull(1) ?: 0.0
    val mapUrl = "https://api.mapbox.com/styles/v1/mapbox/streets-v12/static/$lon,$lat,8,0/300x300?access_token=$MAPBOX_TOKEN"
    val satUrl = "https://api.mapbox.com/styles/v1/mapbox/satellite-v9/static/$lon,$lat,8,0/300x300?access_token=$MAPBOX_TOKEN"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceEvenly
    ) {
        Text(
            text = earthquake.properties.place ?: "",
            textAlign = TextAlign.Center,
            fontSize = 16.sp
        )

        Text(
            text = buildAnnotatedString {
                append("Magnitude  ")
                withStyle(SpanStyle(fontWeight = FontWeight.Bold)) {
                    append("${earthquake.properties.mag ?: ""}")
                }
            },
            fontSize = 18.sp
        )

        Row(modifier = Modifier.fillMaxWidth()) {
            AsyncImage(
                model = mapUrl,
                contentDescription = "Map view",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .weight(1f)
                    .aspectRatio(1f)
            )
            AsyncImage(
                model = satUrl,
                contentDescription = "Satellite view",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .weight(1f)
                    .aspectRatio(1f)
            )
        }

        Button(
            onClick = {
                earthquake.properties.url?.let { url ->
                    context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
                }
            },
            shape = RoundedCornerShape(50),
            colors = ButtonDefaults.buttonColors(containerColor = AppPurple)
        ) {
            Text("Would you like to know more ?")
        }
    }
}
