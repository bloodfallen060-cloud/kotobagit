package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        DictionaryEntryEntity::class,
        KanjiItemEntity::class,
        RadicalEntity::class,
        FavoriteEntity::class,
        HistoryEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class KotobaDatabase : RoomDatabase() {
    abstract fun dictionaryDao(): DictionaryDao
    abstract fun kanjiDao(): KanjiDao
    abstract fun radicalDao(): RadicalDao
    abstract fun favoriteDao(): FavoriteDao
    abstract fun historyDao(): HistoryDao

    companion object {
        @Volatile
        private var INSTANCE: KotobaDatabase? = null

        fun getInstance(context: Context): KotobaDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    KotobaDatabase::class.java,
                    "kotoba_offline_dict.db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
