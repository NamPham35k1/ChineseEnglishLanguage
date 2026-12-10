package com.screenguard.privacy.screenfilter.learning.di

import android.content.Context
import androidx.room.Room
import com.screenguard.privacy.screenfilter.learning.data.db.LearningDao
import com.screenguard.privacy.screenfilter.learning.data.db.LearningDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object LearningModule {

    @Provides
    @Singleton
    fun provideLearningDatabase(@ApplicationContext context: Context): LearningDatabase {
        return Room.databaseBuilder(
            context,
            LearningDatabase::class.java,
            "viet_lingua_learning.db"
        ).fallbackToDestructiveMigration().build()
    }

    @Provides
    @Singleton
    fun provideLearningDao(database: LearningDatabase): LearningDao {
        return database.learningDao()
    }
}
