package com.epita.earthquakes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.epita.earthquakes.ui.navigation.AppNavigation
import com.epita.earthquakes.ui.theme.GreatGameboxTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GreatGameboxTheme {
                AppNavigation()
            }
        }
    }
}
