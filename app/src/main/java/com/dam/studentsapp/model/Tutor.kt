package com.dam.studentsapp.model

import android.os.Parcelable
import kotlinx.android.parcel.Parcelize

@Parcelize
data class Tutor(
    val name: String,
    val lastName: String
) : Parcelable
