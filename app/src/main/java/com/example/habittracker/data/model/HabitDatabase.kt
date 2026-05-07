package com.example.habittracker.data.model

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase


@Database(entities = [HabitEntity::class], version = 1, exportSchema = false)
abstract class HabitDatabase : RoomDatabase(){
    abstract fun habitDao(): HabitDao

    companion object {

        private lateinit var habitDB: HabitDatabase
        fun getInstance(context: Context): HabitDatabase {
            if (!::habitDB.isInitialized) {
                habitDB =  Room.databaseBuilder(context, HabitDatabase::class.java, "HabitDB").build()
            }
            return habitDB
        }
    }
}