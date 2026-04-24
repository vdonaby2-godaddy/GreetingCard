package com.example.greetingcard.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [GreetingDraftEntity::class],
    version = 1,
    exportSchema = false,
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun greetingDraftDao(): GreetingDraftDao
}
