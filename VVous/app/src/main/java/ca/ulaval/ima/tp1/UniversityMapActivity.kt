package ca.ulaval.ima.tp1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import ca.ulaval.ima.tp1.ui.theme.TP1Theme
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.MapProperties
import com.google.maps.android.compose.MapUiSettings
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.rememberCameraPositionState

class UniversityMapActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val url = intent.getStringExtra("url")

        setContent {
            TP1Theme {
                UniversityMapScreen(
                    url = url,
                    onClose = { finish() })
            }
        }
    }
}

@Composable
private fun UniversityMapScreen(url: String?, onClose: () -> Unit) {
    val defaultUlaval = LatLng(46.7817, -71.2753)
    val target = extractLatLngFromUrl(url) ?: defaultUlaval

    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(target, 15f)
    }

    Scaffold(
        bottomBar = {
            Button(
                onClick = onClose,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp)
                    .height(56.dp)
            ) {
                Text("Fermer")
            }
        }
    ) { innerPadding ->
        GoogleMap(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            cameraPositionState = cameraPositionState,
            uiSettings = MapUiSettings(zoomControlsEnabled = true),
            properties = MapProperties()
        ) {
            Marker(
                state = com.google.maps.android.compose.rememberMarkerState(position = target),
                title = "Université Laval"
            )
        }
    }
}

//Pour utiliser l'url de l'université, il faut extraire les coordonnées de l'url. Sinon on utilise la lat,lon de l'université.
private fun extractLatLngFromUrl(url: String?): LatLng? {
    if (url.isNullOrBlank()) return null

    val patterns = listOf(
        Regex("""[?&]q=(-?\d+(\.\d+)?),\s*(-?\d+(\.\d+)?)"""),
        Regex("""/[@](-?\d+(\.\d+)?),\s*(-?\d+(\.\d+)?)"""),
        Regex("""[?&]query=(-?\d+(\.\d+)?),\s*(-?\d+(\.\d+)?)""")
    )

    for (p in patterns) {
        val m = p.find(url) ?: continue
        val lat = m.groupValues[1].toDoubleOrNull()
        val lng = m.groupValues[3].toDoubleOrNull()
        if (lat != null && lng != null) return LatLng(lat, lng)
    }

    return null
}