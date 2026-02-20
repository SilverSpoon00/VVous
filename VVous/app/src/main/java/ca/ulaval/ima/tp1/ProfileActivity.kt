package ca.ulaval.ima.tp1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

class ProfileActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val profile: Profile? =
            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.TIRAMISU) {
                intent.getParcelableExtra("profile", Profile::class.java)
            } else {
                @Suppress("DEPRECATION")
                intent.getParcelableExtra("profile")
            }

        profile?.let {
            setContent {
                ProfileDetailContent(it)
            }
        } ?: finish()
    }
}

@Composable
fun ProfileDetailContent(profile: Profile) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Name: ${profile.name}")
        Text(text = "First Name: ${profile.firstName}")
        Text(text = "Date of Birth: ${profile.dateOfBirth}")
        Text(text = "IDUL: ${profile.idul}")
    }
}