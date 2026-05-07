package com.example.habittracker.domain.model

import com.example.habittracker.data.model.HabitEntity

data class Habit(
    val id: Int,
    val name: String,
    val description: String,
    val duration:String,
    val targetValue:String,
    val completedDates: List<Long>
)

