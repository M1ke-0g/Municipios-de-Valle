package com.example.municipiosvalleapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.example.municipiosvalleapp.ui.theme.MunicipiosValleAppTheme
import com.example.municipiosvalleapp.viewmodel.MunicipioViewModel
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.rememberCameraPositionState

class MainActivity : ComponentActivity() {

    private val municipioViewModel: MunicipioViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MunicipiosValleAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MunicipiosMapScreen(viewModel = municipioViewModel)
                }
            }
        }
    }
}

@Composable
fun MunicipiosMapScreen(viewModel: MunicipioViewModel) {
    val municipios by viewModel.municipios.collectAsState()

    // Centramos el mapa en el Valle del Cauca
    val valleDelCauca = LatLng(3.9, -76.5)
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(valleDelCauca, 8f)
    }

    GoogleMap(
        modifier = Modifier.fillMaxSize(),
        cameraPositionState = cameraPositionState
    ) {
        municipios.forEach { municipio ->
            val lat = municipio.latitud?.toDoubleOrNull()
            // Corregimos el formato de la longitud, que viene sin decimales
            val lon = municipio.longitud?.toDoubleOrNull()?.div(1000.0)

            if (lat != null && lon != null) {
                val markerPosition = LatLng(lat, lon)
                Marker(
                    state = MarkerState(position = markerPosition),
                    title = municipio.municipio,
                    snippet = "Altura: ${municipio.alturaSobreNivelDelMar} msnm"
                )
            }
        }
    }
}
