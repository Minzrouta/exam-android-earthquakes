package com.epita.earthquakes.ui.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.sp

val EarthColor = Color(0xFF1E88E5)
val QuakesColor = Color(0xFF6D4C41)
val AppPurple = Color(0xFF7B52AB)

@Composable
fun EarthQuakesTitle() {
    val text = buildAnnotatedString {
        withStyle(SpanStyle(color = EarthColor)) {
            append("Earth")
        }
        withStyle(SpanStyle(color = QuakesColor, fontStyle = FontStyle.Italic)) {
            append("Quakes")
        }
    }
    Text(
        text = text,
        fontSize = 48.sp,
        fontWeight = FontWeight.Bold
    )
}
