package com.example.habittracker.di.module

import android.content.Context
import com.example.habittracker.data.model.HabitDao
import com.example.habittracker.data.model.HabitDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@InstallIn(SingletonComponent::class)
@Module
class AppModule {


    @Provides
    @Singleton
    fun providesDatabase(@ApplicationContext context: Context): HabitDatabase =
        HabitDatabase.getInstance(context)

    @Provides
    fun provideHabitDao(db: HabitDatabase): HabitDao {
        return db.habitDao()
    }
}