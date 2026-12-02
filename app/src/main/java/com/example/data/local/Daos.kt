package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface DictionaryDao {
    @Query("SELECT * FROM dictionary_entries ORDER BY id ASC")
    fun observeAllEntries(): Flow<List<DictionaryEntryEntity>>

    @Query("SELECT * FROM dictionary_entries WHERE id = :entryId LIMIT 1")
    fun observeEntryById(entryId: Int): Flow<DictionaryEntryEntity?>

    @Query("SELECT * FROM dictionary_entries WHERE id = :entryId LIMIT 1")
    suspend fun getEntryById(entryId: Int): DictionaryEntryEntity?

    @Query("SELECT COUNT(*) FROM dictionary_entries")
    suspend fun countEntries(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllEntries(entries: List<DictionaryEntryEntity>)
}

@Dao
interface KanjiDao {
    @Query("SELECT * FROM kanji_items ORDER BY strokeCount ASC, jlptLevel DESC")
    fun observeAllKanji(): Flow<List<KanjiItemEntity>>

    @Query("SELECT * FROM kanji_items WHERE character IN (:characters)")
    fun observeKanjiByCharacters(characters: List<String>): Flow<List<KanjiItemEntity>>

    @Query("SELECT * FROM kanji_items WHERE character = :character LIMIT 1")
    suspend fun getKanji(character: String): KanjiItemEntity?

    @Query("SELECT COUNT(*) FROM kanji_items")
    suspend fun countKanji(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllKanji(kanji: List<KanjiItemEntity>)
}

@Dao
interface RadicalDao {
    @Query("SELECT * FROM radicals ORDER BY strokeCount ASC, symbol ASC")
    fun observeAllRadicals(): Flow<List<RadicalEntity>>

    @Query("SELECT COUNT(*) FROM radicals")
    suspend fun countRadicals(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllRadicals(radicals: List<RadicalEntity>)
}

@Dao
interface FavoriteDao {
    @Query("SELECT entryId FROM favorites ORDER BY addedAt DESC")
    fun observeFavoriteIds(): Flow<List<Int>>

    @Query(
        """
        SELECT d.* FROM dictionary_entries d
        INNER JOIN favorites f ON d.id = f.entryId
        ORDER BY f.addedAt DESC
        """
    )
    fun observeFavoriteEntries(): Flow<List<DictionaryEntryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addFavorite(favorite: FavoriteEntity)

    @Query("DELETE FROM favorites WHERE entryId = :entryId")
    suspend fun removeFavorite(entryId: Int)
}

@Dao
interface HistoryDao {
    @Query("SELECT * FROM search_history ORDER BY timestamp DESC LIMIT 50")
    fun observeHistory(): Flow<List<HistoryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHistory(record: HistoryEntity)

    @Query("DELETE FROM search_history WHERE entryId = :entryId")
    suspend fun deleteHistoryForEntry(entryId: Int)

    @Query("DELETE FROM search_history WHERE id = :id")
    suspend fun deleteHistoryById(id: Int)

    @Query("DELETE FROM search_history")
    suspend fun clearHistory()
}
