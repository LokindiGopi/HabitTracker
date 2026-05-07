package com.example.habittracker.presentation.viewmodel

import com.example.habittracker.domain.model.Habit

sealed class UIState {
    data class Success(val habit:List<Habit>): UIState()
    object Loading: UIState()
}