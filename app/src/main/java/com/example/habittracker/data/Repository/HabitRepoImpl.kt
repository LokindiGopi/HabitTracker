package com.example.habittracker.data.Repository

import com.example.habittracker.data.mapper.toDomain
import com.example.habittracker.data.mapper.toEntity
import com.example.habittracker.data.model.HabitDao
import com.example.habittracker.domain.Repository.HabitRepo
import com.example.habittracker.domain.model.Habit
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class HabitRepoImpl @Inject constructor(val habitDao: HabitDao) : HabitRepo {
    override fun getHabits(): Flow<List<Habit>> {
        return habitDao.getHabits().map { list -> list.map { it -> it.toDomain() } }
    }

    override suspend fun addHabit(habit: Habit, onHabitInserted: (Long) -> Unit) {
        val habitInserted = habitDao.addHabit(habit.toEntity())
        if(habitInserted == -1L) {
            throw Exception("Failed to insert habit")
        } else {
            onHabitInserted(habitInserted)
        }
    }

    override suspend fun updateHabit(habit: Habit) {
        habitDao.updateHabit(habit.toEntity())
    }
}