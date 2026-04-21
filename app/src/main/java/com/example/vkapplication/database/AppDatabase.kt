package com.example.vkapplication.database

import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.vkapplication.data.database.dao.CardDetailsDao
import com.example.vkapplication.data.database.entity.CardDetailsEntity

@Database(
    entities = [CardDetailsEntity::class],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun cardDetailsDao(): CardDetailsDao
}