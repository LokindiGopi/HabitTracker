package com.example.habittracker.domain.Repository

import com.example.habittracker.domain.model.Habit
import kotlinx.coroutines.flow.Flow

interface HabitRepo {
    fun getHabits(): Flow<List<Habit>>
    suspend fun addHabit(habit: Habit, onHabitInserted: (Long) -> Unit)
    suspend fun updateHabit(habit: Habit)
}