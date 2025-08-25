package com.dam.studentsapp.model

object StudentDataSource {
    val STUDENTS = listOf(
        Student(
            "1",
            "Laura",
            "López",
            "laura.lopez@gmail.com",
            "https://randomuser.me/api/portraits/women/25.jpg",
            "Formación",
            "Madrid",
            Tutor("Alejandro", "Toribio")
        ),
        Student(
            "2",
            "Félix",
            "Corral",
            "felix.corral@gmail.com",
            "https://randomuser.me/api/portraits/men/32.jpg",
            "Formación",
            "Madrid",
            Tutor("Alejandro", "Toribio")
        ),
        Student(
            "3",
            "Francisco",
            "Pena",
            "francisco.pena@gmail.com",
            "https://randomuser.me/api/portraits/men/37.jpg",
            "Formación",
            "Madrid",
            Tutor("Luis", "López")
        ),
        Student(
            "4",
            "Adrián",
            "Borjas",
            "adrian.borjas@gmail.com",
            "https://randomuser.me/api/portraits/men/38.jpg",
            "Formación",
            "Madrid",
            Tutor("Luis", "López")
        ),
        Student(
            "5",
            "Pedro",
            "Fernandez",
            "pedro.fernandez@gmail.com",
            "https://randomuser.me/api/portraits/men/39.jpg",
            "Formación",
            "Madrid",
            Tutor("Luis", "López")
        ),
        Student(
            "6",
            "José",
            "Montero",
            "jose.montero@gmail.com",
            "https://randomuser.me/api/portraits/men/40.jpg",
            "Formación",
            "Madrid",
            Tutor("Luis", "López")
        ),
        Student(
            "7",
            "Sergio",
            "Mateo",
            "sergio.mateo@gmail.com",
            "https://randomuser.me/api/portraits/men/41.jpg",
            "Formación",
            "Madrid",
            Tutor("Luis", "López")
        )
    )

    val ATTENDANCE_DAYS = listOf(
        DayAttendance("2025-03-24", "Lunes", AttendanceStatus.TRAINING, "Marzo", "", ""),
        DayAttendance("2025-03-25", "Martes", AttendanceStatus.TRAINING, "Marzo", "", ""),
        DayAttendance("2025-03-26", "Miércoles", AttendanceStatus.TRAINING, "Marzo", "", ""),
        DayAttendance("2025-03-27", "Jueves", AttendanceStatus.TRAINING, "Marzo", "", ""),
        DayAttendance("2025-03-28", "Viernes", AttendanceStatus.TRAINING, "Marzo", "", ""),
        DayAttendance("2025-03-31", "Lunes", AttendanceStatus.TRAINING, "Marzo", "", ""),
        DayAttendance("2025-04-01", "Martes", AttendanceStatus.TRAINING, "Abril", "", ""),
        DayAttendance("2025-04-02", "Miércoles", AttendanceStatus.TRAINING, "Abril", "", ""),
        DayAttendance("2025-04-03", "Jueves", AttendanceStatus.CENTER, "Abril", "", ""),
        DayAttendance("2025-04-04", "Viernes", AttendanceStatus.TRAINING, "Abril", "", ""),
        DayAttendance("2025-04-07", "Lunes", AttendanceStatus.TRAINING, "Abril", "", ""),
        DayAttendance("2025-04-08", "Martes", AttendanceStatus.TRAINING, "Abril", "", ""),
        DayAttendance("2025-04-09", "Miércoles", AttendanceStatus.TRAINING, "Abril", "", ""),
        DayAttendance("2025-04-10", "Jueves", AttendanceStatus.TRAINING, "Abril", "", ""),
        DayAttendance("2025-04-11", "Viernes", AttendanceStatus.VACATION, "Abril", "", ""),
        DayAttendance("2025-04-14", "Lunes", AttendanceStatus.VACATION, "Abril", "", ""),
        DayAttendance("2025-04-15", "Martes", AttendanceStatus.VACATION, "Abril", "", ""),
        DayAttendance("2025-04-16", "Miércoles", AttendanceStatus.VACATION, "Abril", "", ""),
        DayAttendance("2025-04-17", "Jueves", AttendanceStatus.VACATION, "Abril", "", ""),
        DayAttendance("2025-04-18", "Viernes", AttendanceStatus.VACATION, "Abril", "", ""),
        DayAttendance("2025-04-21", "Lunes", AttendanceStatus.VACATION, "Abril", "", ""),
        DayAttendance("2025-04-22", "Martes", AttendanceStatus.TRAINING, "Abril", "", ""),
        DayAttendance("2025-04-23", "Miércoles", AttendanceStatus.TRAINING, "Abril", "", ""),
        DayAttendance("2025-04-24", "Jueves", AttendanceStatus.CENTER, "Abril", "", ""),
        DayAttendance("2025-04-25", "Viernes", AttendanceStatus.TRAINING, "Abril", "", ""),
        DayAttendance("2025-04-28", "Lunes", AttendanceStatus.TRAINING, "Abril", "", ""),
        DayAttendance("2025-04-29", "Martes", AttendanceStatus.TRAINING, "Abril", "", ""),
        DayAttendance("2025-04-30", "Miércoles", AttendanceStatus.TRAINING, "Abril", "", ""),
        DayAttendance("2025-05-01", "Jueves", AttendanceStatus.VACATION, "Mayo", "", ""),
        DayAttendance("2025-05-02", "Viernes", AttendanceStatus.VACATION, "Mayo", "", ""),
        DayAttendance("2025-05-05", "Lunes", AttendanceStatus.TRAINING, "Mayo", "", ""),
        DayAttendance("2025-05-06", "Martes", AttendanceStatus.TRAINING, "Mayo", "", ""),
        DayAttendance("2025-05-07", "Miércoles", AttendanceStatus.TRAINING, "Mayo", "", ""),
        DayAttendance("2025-05-08", "Jueves", AttendanceStatus.TRAINING, "Mayo", "", ""),
        DayAttendance("2025-05-09", "Viernes", AttendanceStatus.TRAINING, "Mayo", "", ""),
    )
}

object AttendanceStatus {
    const val TRAINING = "Formación"
    const val CENTER = "Centro"
    const val VACATION = "Vacaciones"
}