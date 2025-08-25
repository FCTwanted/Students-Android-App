package com.dam.studentsapp.model

import android.os.Parcelable
import kotlinx.android.parcel.Parcelize

@Parcelize
open class Person (
    open val id: String,
    open val name: String,
    open val lastName: String,
    open val email: String,
    open val photoUrl: String?
) : Parcelable