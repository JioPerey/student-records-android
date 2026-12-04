package com.example.studentrecords.util

fun validateStudent(name: String, course: String, yearText: String): String? {
    if (name.isBlank()) {
        return "Name cannot be blank."
    }

    if (course.isBlank()) {
        return "Course cannot be blank."
    }

    val yearLevel = yearText.trim().toIntOrNull()
    if (yearLevel == null) {
        return "Year level must be a number."
    }

    if (yearLevel < 1 || yearLevel > 5) {
        return "Year level must be from 1 to 5."
    }

    return null
}
