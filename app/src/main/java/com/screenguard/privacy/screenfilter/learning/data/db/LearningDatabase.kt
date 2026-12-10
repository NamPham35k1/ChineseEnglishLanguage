package com.screenguard.privacy.screenfilter.learning.data.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.screenguard.privacy.screenfilter.learning.data.entity.PhraseEntity
import com.screenguard.privacy.screenfilter.learning.data.entity.QuizResultEntity
import com.screenguard.privacy.screenfilter.learning.data.entity.TopicEntity
import com.screenguard.privacy.screenfilter.learning.data.entity.VocabEntity

@Database(
    entities = [
        TopicEntity::class,
        VocabEntity::class,
        PhraseEntity::class,
        QuizResultEntity::class
    ],
    version = 3,
    exportSchema = false
)
abstract class LearningDatabase : RoomDatabase() {
    abstract fun learningDao(): LearningDao
}
