package com.example.habittracker.domain.usecases

import com.example.habittracker.domain.Repository.HabitRepo
import com.example.habittracker.domain.model.Habit
import javax.inject.Inject

class AddHabitUseCase @Inject constructor(val habitRepo: HabitRepo) {
    suspend operator fun invoke(habit: Habit, onHabitInserted: (Long) -> Unit) =
        habitRepo.addHabit(habit, onHabitInserted)
}