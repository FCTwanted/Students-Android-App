package com.dam.studentsapp.model

import android.os.Parcelable
import kotlinx.android.parcel.Parcelize

@Parcelize
data class Student(
    override val id: String,
    override val name: String,
    override val lastName: String,
    override val email: String,
    override val photoUrl: String?,

    val center: String,
    val city: String,
    val tutor: Tutor
) : Person(id, name, lastName, email, photoUrl), Parcelable
