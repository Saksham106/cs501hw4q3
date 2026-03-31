package com.example.cs501hw4q3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.cs501hw4q3.ui.theme.Cs501hw4q3Theme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.Polygon
import com.google.maps.android.compose.Polyline
import com.google.maps.android.compose.rememberCameraPositionState


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Cs501hw4q3Theme {
                PolylinePolygonApp()
                }
            }
        }
    }

@Composable
fun PolylinePolygonApp() {

    val trailPoints = listOf(
        LatLng(42.3564, -71.0691),
        LatLng(42.3561, -71.0678),
        LatLng(42.3559, -71.0666),
        LatLng(42.3556, -71.0652),
        LatLng(42.3552, -71.0638)
    )


    val parkPoints = listOf(
        LatLng(42.355423, -71.072281),
        LatLng(42.352054, -71.070659),
        LatLng(42.352596, -71.067508),
        LatLng(42.352476, -71.064655),
        LatLng(42.355200, -71.063442),
        LatLng(42.356502, -71.062153),
        LatLng(42.357622, -71.063259),
        LatLng(42.357084, -71.065046),
        LatLng(42.356112, -71.069395)
    )



    var lineColor by remember { mutableStateOf(Color.Red) }
    var shapeColor by remember { mutableStateOf(Color.Green) }

    var lineWidth by remember { mutableFloatStateOf(8f) }
    var shapeWidth by remember { mutableFloatStateOf(4f) }

    var infoText by remember { mutableStateOf("Tap the trail or park area") }

    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(LatLng(42.3550, -71.0670), 16f)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(12.dp)
    ) {
        Text(
            text = infoText,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        Text("Trail color")
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(onClick = { lineColor = Color.Red }) {
                Text("Red")
            }
            Button(onClick = { lineColor = Color.Blue }) {
                Text("Blue")
            }
        }

        Text("Trail width")
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(onClick = { lineWidth = 6f }) {
                Text("Thin")
            }
            Button(onClick = { lineWidth = 12f }) {
                Text("Thick")
            }
        }

        Text("Polygon color")
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(onClick = { shapeColor = Color.Green }) {
                Text("Green")
            }
            Button(onClick = { shapeColor = Color.Yellow }) {
                Text("Yellow")
            }
        }

        Text("Polygon width")
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(onClick = { shapeWidth = 3f }) {
                Text("Thin")
            }
            Button(onClick = { shapeWidth = 8f }) {
                Text("Thick")
            }
        }

        GoogleMap(
            modifier = Modifier.fillMaxSize(),
            cameraPositionState = cameraPositionState
        ) {
            Polyline(
                points = trailPoints,
                color = lineColor,
                width = lineWidth,
                clickable = true,
                onClick = {
                    infoText = "Trail clicked: walking path starting from near the Boston Common entering into it."
                }
            )

            Polygon(
                points = parkPoints,
                fillColor = shapeColor.copy(alpha = 0.35f),
                strokeColor = shapeColor,
                strokeWidth = shapeWidth,
                clickable = true,
                onClick = {
                    infoText = "Park clicked: highlighted part of Boston Common"
                }
            )
        }
    }
}