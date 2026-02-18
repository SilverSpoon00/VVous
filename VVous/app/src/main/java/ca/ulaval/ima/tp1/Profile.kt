package ca.ulaval.ima.tp1

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Profile(
    val name: String,
    val firstName: String,
    val dateOfBirth: String,
    val idul: String
) : Parcelable