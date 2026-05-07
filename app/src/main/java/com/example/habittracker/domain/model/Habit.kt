package com.example.habittracker.domain.model

data class Habit(
    val id: Int,
    val name: String,
    val description: String,
    val duration: String,
    val targetValue: String,
    val completedDates: List<Long>,
    val sendReminders: Boolean
)

