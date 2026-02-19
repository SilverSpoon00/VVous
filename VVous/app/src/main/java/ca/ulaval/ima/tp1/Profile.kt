package ca.ulaval.ima.tp1

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
import java.time.LocalDate

@Parcelize
data class Profile(
    val name: String,
    val firstName: String,
    val dateOfBirth: LocalDate,
    val idul: String
) : Parcelable