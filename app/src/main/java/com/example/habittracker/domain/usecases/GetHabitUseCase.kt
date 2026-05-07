package com.example.habittracker.domain.usecases

import com.example.habittracker.domain.Repository.HabitRepo
import javax.inject.Inject

class GetHabitUseCase @Inject constructor(val habitRepo: HabitRepo) {

    suspend operator fun invoke() = habitRepo.getHabits()
}