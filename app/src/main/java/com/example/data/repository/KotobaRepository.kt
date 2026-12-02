package com.example.data.repository

import com.example.data.local.DictionaryDao
import com.example.data.local.FavoriteDao
import com.example.data.local.FavoriteEntity
import com.example.data.local.HistoryDao
import com.example.data.local.HistoryEntity
import com.example.data.local.KanjiDao
import com.example.data.local.KotobaDatabase
import com.example.data.local.RadicalDao
import com.example.data.local.toDomain
import com.example.data.model.DictionaryEntry
import com.example.data.model.HistoryRecord
import com.example.data.model.KanjiDetail
import com.example.data.model.RadicalItem
import com.example.data.seed.SeedDictionaryEntriesPart1
import com.example.data.seed.SeedDictionaryEntriesPart2
import com.example.data.seed.SeedRadicalsAndKanji
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import java.text.Normalizer

class KotobaRepository(private val db: KotobaDatabase) {
    private val dictionaryDao: DictionaryDao = db.dictionaryDao()
    private val kanjiDao: KanjiDao = db.kanjiDao()
    private val radicalDao: RadicalDao = db.radicalDao()
    private val favoriteDao: FavoriteDao = db.favoriteDao()
    private val historyDao: HistoryDao = db.historyDao()

    val allEntries: Flow<List<DictionaryEntry>> =
        dictionaryDao.observeAllEntries().map { list -> list.map { it.toDomain() } }

    val allKanji: Flow<List<KanjiDetail>> =
        kanjiDao.observeAllKanji().map { list -> list.map { it.toDomain() } }

    val allRadicals: Flow<List<RadicalItem>> =
        radicalDao.observeAllRadicals().map { list -> list.map { it.toDomain() } }

    val favoriteIds: Flow<Set<Int>> =
        favoriteDao.observeFavoriteIds().map { it.toSet() }

    val favoriteEntries: Flow<List<DictionaryEntry>> =
        favoriteDao.observeFavoriteEntries().map { list -> list.map { it.toDomain() } }

    val historyRecords: Flow<List<HistoryRecord>> =
        historyDao.observeHistory().map { list -> list.map { it.toDomain() } }

    fun observeEntry(entryId: Int): Flow<DictionaryEntry?> =
        dictionaryDao.observeEntryById(entryId).map { it?.toDomain() }

    suspend fun ensureSeeded() = withContext(Dispatchers.IO) {
        if (radicalDao.countRadicals() == 0) {
            radicalDao.insertAllRadicals(SeedRadicalsAndKanji.getRadicals())
        }
        if (kanjiDao.countKanji() == 0) {
            kanjiDao.insertAllKanji(SeedRadicalsAndKanji.getKanji())
        }
        if (dictionaryDao.countEntries() == 0) {
            val all = SeedDictionaryEntriesPart1.getEntries() + SeedDictionaryEntriesPart2.getEntries()
            dictionaryDao.insertAllEntries(all)
        }
    }

    suspend fun toggleFavorite(entryId: Int, currentlyFavorite: Boolean) = withContext(Dispatchers.IO) {
        if (currentlyFavorite) {
            favoriteDao.removeFavorite(entryId)
        } else {
            favoriteDao.addFavorite(FavoriteEntity(entryId = entryId))
        }
    }

    suspend fun recordEntryConsulted(entry: DictionaryEntry) = withContext(Dispatchers.IO) {
        historyDao.deleteHistoryForEntry(entry.id)
        historyDao.insertHistory(
            HistoryEntity(
                entryId = entry.id,
                queryOrLabel = entry.frenchHeadword,
                kanji = entry.kanji,
                kana = entry.kana,
                frenchSummary = entry.frenchHeadword
            )
        )
    }

    suspend fun recordSearchQuery(query: String) = withContext(Dispatchers.IO) {
        val trimmed = query.trim()
        if (trimmed.length < 2) return@withContext
        historyDao.insertHistory(
            HistoryEntity(
                entryId = null,
                queryOrLabel = trimmed,
                kanji = "",
                kana = "",
                frenchSummary = "Recherche : « $trimmed »"
            )
        )
    }

    suspend fun deleteHistoryItem(id: Int) = withContext(Dispatchers.IO) {
        historyDao.deleteHistoryById(id)
    }

    suspend fun clearAllHistory() = withContext(Dispatchers.IO) {
        historyDao.clearHistory()
    }

    companion object {
        fun normalizeForSearch(input: String): String {
            val decomposed = Normalizer.normalize(input.lowercase().trim(), Normalizer.Form.NFD)
            return decomposed.replace(Regex("\\p{InCombiningDiacriticalMarks}+"), "")
        }

        fun matchesQuery(entry: DictionaryEntry, rawQuery: String): Boolean {
            if (rawQuery.isBlank()) return true
            val q = normalizeForSearch(rawQuery)
            val fields = listOf(
                entry.kanji,
                entry.kana,
                entry.romaji,
                entry.frenchHeadword,
                entry.category,
                entry.etymologyNote
            ) + entry.senses.map { it.definitionRichText } +
                entry.examples.flatMap { listOf(it.japanese, it.kana, it.romaji, it.frenchRichText) }
            return fields.any { normalizeForSearch(it).contains(q) }
        }
    }
}
