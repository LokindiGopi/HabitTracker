package com.example.habittracker.data.model

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface HabitDao {

    @Insert
    suspend fun addHabit(habitEntity: HabitEntity): Long

    @Query("select * from habits")
    fun getHabits(): Flow<List<HabitEntity>>

    @Update
    suspend fun updateHabit(habitEntity: HabitEntity)

}