package ca.ulaval.ima.tp1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import ca.ulaval.ima.tp1.ui.theme.TP1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        val myProfile = Profile(
            name = "Gauthier",
            firstName = "Anthony",
            dateOfBirth = "2000-01-01",
            idul = "ANGAU123"
        )

        enableEdgeToEdge()
        setContent {
            TP1Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ProfileContent(
                        profile = myProfile,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun ProfileContent(profile: Profile, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        Text(
            text = "${profile.name} ${profile.firstName}"
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ProfilePreview() {
    TP1Theme {
        ProfileContent(
            Profile("Gauthier", "Anthony", "2000-01-01", "ANGAU123")
        )
    }
}
