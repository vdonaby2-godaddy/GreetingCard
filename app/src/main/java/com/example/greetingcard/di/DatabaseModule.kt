package com.example.greetingcard.di

import android.content.Context
import androidx.room.Room
import com.example.greetingcard.data.local.AppDatabase
import com.example.greetingcard.data.local.GreetingDraftDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase =
        Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "greeting.db",
        )
            .fallbackToDestructiveMigration(true)
            .build()

    @Provides
    fun provideGreetingDraftDao(database: AppDatabase): GreetingDraftDao =
        database.greetingDraftDao()
}
