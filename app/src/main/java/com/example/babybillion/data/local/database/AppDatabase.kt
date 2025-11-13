package com.example.babybillion.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.babybillion.data.local.dao.TaskDao
import com.example.babybillion.data.local.entity.TaskModel

@Database(entities = [TaskModel::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
      abstract fun taskDao(): TaskDao
}
