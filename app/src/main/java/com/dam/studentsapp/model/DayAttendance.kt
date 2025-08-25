package com.dam.studentsapp.model

data class DayAttendance(
    val date: String,
    var dayOfWeek: String,
    val status: String,
    val month: String,
    var dayNumber: String,
    var shortCode: String
) {
    init {
        dayNumber = date.split("-").last()
        shortCode = "${getDayAbbreviation(dayOfWeek)}${dayNumber}"
    }

    private fun getDayAbbreviation(day: String): String {
        return when (day) {
            "Lunes" -> "L"
            "Martes" -> "M"
            "Miércoles" -> "X"
            "Jueves" -> "J"
            "Viernes" -> "V"
            else -> ""
        }
    }
}