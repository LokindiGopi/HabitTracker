package com.example.habittracker.di.module

import com.example.habittracker.data.Repository.HabitRepoImpl
import com.example.habittracker.domain.Repository.HabitRepo
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import jakarta.inject.Singleton


@InstallIn(SingletonComponent::class)
@Module
abstract class RepoModule {
    @Binds
    @Singleton
    abstract fun bindsRepository(habitRepoImpl: HabitRepoImpl): HabitRepo
}