package ca.ulaval.ima.tp1

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ca.ulaval.ima.tp1.ui.theme.TP1Theme
import java.time.LocalDate

class MainActivity : ComponentActivity() {

    val urlToLoadDepartment =  "https://www.fsg.ulaval.ca/departements/departement-dinformatique-et-de-genie-logiciel"
    val urlToLoadUlaval = "https://www.google.com/maps/place/Universit%C3%A9+Laval/@46.7817463,-71.2747424,1364m/data=!3m1!1e3!4m14!1m7!3m6!1s0x4cb896c469ff32f9:0x15feb853bd2f8247!2sUniversit%C3%A9+Laval!8m2!3d46.7817463!4d-71.2747424!16zL20vMDF6aDNf!3m5!1s0x4cb896c469ff32f9:0x15feb853bd2f8247!8m2!3d46.7817463!4d-71.2747424!16zL20vMDF6aDNf?entry=ttu&g_ep=EgoyMDI2MDIxNy4wIKXMDSoASAFQAw%3D%3D"
    val myProfile = Profile(
        name = "Gauthier",
        firstName = "Anthony",
        dateOfBirth = "9 nov 2000",
        idul = "ANGAU123"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContent {
            TP1Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(
                        modifier = Modifier
                            .padding(innerPadding)
                            .fillMaxSize()
                    ) {
                        ProfileContent(
                            profile = myProfile,
                            modifier = Modifier.align(Alignment.TopCenter)
                        )
                        Column(
                            modifier = Modifier.align(Alignment.Center),
                            horizontalAlignment = Alignment.CenterHorizontally,
                        ) {
                            ButtonGLOGEL(urlToLoad = urlToLoadDepartment)
                            ButtonUniversityLaval(urlToLoadUlaval)
                            ButtonProfile(profile = myProfile)
                        }
                    }
                }
            }

        }
    }
}
@Composable
fun ProfileContent(profile: Profile, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth(),
        contentAlignment = Alignment.TopCenter
    ) {
        Text(
            text = "${profile.name} ${profile.firstName}"
        )
    }
}
@Composable
fun ButtonGLOGEL(urlToLoad : String){
    val context = LocalContext.current

        Button(
            onClick = {
                val intent = Intent(context, DepartmentActivity::class.java)
                intent.putExtra("url", urlToLoad)
                context.startActivity(intent)
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp)
        ) {
            Text(text = "Ouvre Génie Logiciel & Informatique")
        }


}

@Composable
fun ButtonProfile(profile: Profile){
    val context = LocalContext.current

    Button(
        onClick = {
            val intent = Intent(context, ProfileActivity::class.java)
            intent.putExtra("profile", profile)
            context.startActivity(intent)
        },
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 16.dp)
    ) {
        Text(text = "Voir mon profil")
    }


}

@Composable
fun ButtonUniversityLaval(urlToLoad : String) {
    val context = LocalContext.current

    Button(
        onClick = {
            val intent = Intent(context, UniversityMapActivity::class.java)
            intent.putExtra("url", urlToLoad)
            context.startActivity(intent)
        },
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 16.dp)
    ) {
        Text(text = "Université Laval")
    }
}

@Preview(showBackground = true)
@Composable
fun ProfilePreview() {
    TP1Theme {
        ProfileContent(
            Profile("Gauthier", "Anthony", "(2000, 11, 9)", "ANGAU123")
        )
    }
}
