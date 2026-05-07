package com.example.habittracker.data.mapper

import com.example.habittracker.data.model.HabitEntity
import com.example.habittracker.domain.model.Habit

fun HabitEntity.toDomain(): Habit {
    return Habit(
        id = id,
        name = name,
        description = description,
        duration = duration,
        targetValue = targetValue,
        completedDates = if (completedDates.isEmpty()) {
            emptyList()
        } else {
            completedDates.split(",").map {
                it.toLong()
            }
        },
        sendReminders = sendReminders
    )
}

fun Habit.toEntity(): HabitEntity {
    return HabitEntity(
        id = id,
        name = name,
        description = description,
        duration = duration,
        targetValue = targetValue,
        completedDates = completedDates.joinToString(","),
        sendReminders = sendReminders
    )
}