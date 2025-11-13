package com.example.babybillion.di

import com.example.babybillion.data.repository.TaskRepositoryImp
import com.example.babybillion.features.task.repository.TaskRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent

@Module
@InstallIn(ViewModelComponent::class)
abstract class RepositoryModule {

    @Binds
    abstract fun providesTaskManageRepository(
        taskRepositoryImp: TaskRepositoryImp
    ): TaskRepository

}