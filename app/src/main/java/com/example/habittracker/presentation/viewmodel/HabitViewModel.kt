package com.example.habittracker.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.habittracker.domain.model.Habit
import com.example.habittracker.domain.usecases.AddHabitUseCase
import com.example.habittracker.domain.usecases.GetHabitUseCase
import com.example.habittracker.domain.usecases.UpdateHabitUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.serialization.builtins.UIntArraySerializer
import java.util.Calendar
import javax.inject.Inject

@HiltViewModel
class HabitViewModel @Inject constructor(val addHabitUseCase: AddHabitUseCase,
    val getHabitUseCase: GetHabitUseCase,val updateHabitUseCase: UpdateHabitUseCase): ViewModel() {

    private val _habitResult = MutableStateFlow<UIState>(UIState.Loading)
    val habitResult : StateFlow<UIState> = _habitResult

    init {
        loadHabits()
    }

    fun loadHabits(){
        viewModelScope.launch {
            val habits = getHabitUseCase()
            habits.collect {
                _habitResult.value=UIState.Success(it)
            }
        }
    }

    fun addHabit(name: String, desc: String,duration:String,targetValue:String) {
        viewModelScope.launch {
            addHabitUseCase(Habit(0, name, desc, duration,targetValue,emptyList()))
        }
    }

    fun toggleHabit(habit: Habit) {
        val today = System.currentTimeMillis()

        val alreadyDoneToday = habit.completedDates.any {
            isSameDay(it, today)
        }

        if (!alreadyDoneToday) {
            val updated = habit.copy(
                completedDates = habit.completedDates + today
            )

            viewModelScope.launch {
                updateHabitUseCase(updated)
            }
        }
    }
    private fun isSameDay(t1: Long, t2: Long): Boolean {
        val cal1 = Calendar.getInstance().apply { timeInMillis = t1 }
        val cal2 = Calendar.getInstance().apply { timeInMillis = t2 }

        return cal1.get(Calendar.YEAR) == cal2.get(Calendar.YEAR) &&
                cal1.get(Calendar.DAY_OF_YEAR) == cal2.get(Calendar.DAY_OF_YEAR)
    }
}