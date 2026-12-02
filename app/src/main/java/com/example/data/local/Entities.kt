package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.data.model.ContextualExample
import com.example.data.model.DictionaryEntry
import com.example.data.model.HistoryRecord
import com.example.data.model.KanjiDetail
import com.example.data.model.KanjiStroke
import com.example.data.model.LarousseSense
import com.example.data.model.RadicalItem
import org.json.JSONArray
import org.json.JSONObject

@Entity(tableName = "dictionary_entries")
data class DictionaryEntryEntity(
    @PrimaryKey val id: Int,
    val kanji: String,
    val kana: String,
    val romaji: String,
    val frenchHeadword: String,
    val partOfSpeech: String,
    val jlptLevel: String,
    val category: String,
    val radicalsCsv: String,
    val kanjiCharsCsv: String,
    val searchTokens: String,
    val sensesJson: String,
    val examplesJson: String,
    val etymologyNote: String,
    val illustrationType: String,
    val isFeatured: Boolean
)

@Entity(tableName = "kanji_items")
data class KanjiItemEntity(
    @PrimaryKey val character: String,
    val frenchMeaning: String,
    val onYomi: String,
    val kunYomi: String,
    val romaji: String,
    val strokeCount: Int,
    val radical: String,
    val radicalNameFr: String,
    val jlptLevel: String,
    val pictographSummary: String,
    val evolutionStagesPipe: String,
    val pictographType: String,
    val strokePathsEncoded: String,
    val relatedEntryId: Int
)

@Entity(tableName = "radicals")
data class RadicalEntity(
    @PrimaryKey val symbol: String,
    val nameFr: String,
    val japaneseName: String,
    val strokeCount: Int,
    val variantOf: String
)

@Entity(tableName = "favorites")
data class FavoriteEntity(
    @PrimaryKey val entryId: Int,
    val addedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "search_history")
data class HistoryEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val entryId: Int?,
    val queryOrLabel: String,
    val kanji: String,
    val kana: String,
    val frenchSummary: String,
    val timestamp: Long = System.currentTimeMillis()
)

object DictionaryCodec {
    fun encodeSenses(senses: List<LarousseSense>): String {
        val arr = JSONArray()
        senses.forEach { s ->
            arr.put(JSONObject().apply {
                put("n", s.number)
                put("reg", s.registerTag)
                put("gram", s.grammarNote)
                put("def", s.definitionRichText)
                put("syn", JSONArray(s.synonyms))
                put("ant", JSONArray(s.antonyms))
            })
        }
        return arr.toString()
    }

    fun decodeSenses(json: String): List<LarousseSense> {
        val arr = JSONArray(json)
        return List(arr.length()) { idx ->
            val obj = arr.getJSONObject(idx)
            val synArr = obj.optJSONArray("syn") ?: JSONArray()
            val antArr = obj.optJSONArray("ant") ?: JSONArray()
            LarousseSense(
                number = obj.getInt("n"),
                registerTag = obj.optString("reg", ""),
                grammarNote = obj.optString("gram", ""),
                definitionRichText = obj.getString("def"),
                synonyms = List(synArr.length()) { synArr.getString(it) },
                antonyms = List(antArr.length()) { antArr.getString(it) }
            )
        }
    }

    fun encodeExamples(examples: List<ContextualExample>): String {
        val arr = JSONArray()
        examples.forEach { e ->
            arr.put(JSONObject().apply {
                put("jp", e.japanese)
                put("kana", e.kana)
                put("romaji", e.romaji)
                put("fr", e.frenchRichText)
            })
        }
        return arr.toString()
    }

    fun decodeExamples(json: String): List<ContextualExample> {
        val arr = JSONArray(json)
        return List(arr.length()) { idx ->
            val obj = arr.getJSONObject(idx)
            ContextualExample(
                japanese = obj.getString("jp"),
                kana = obj.getString("kana"),
                romaji = obj.getString("romaji"),
                frenchRichText = obj.getString("fr")
            )
        }
    }

    fun encodeStrokes(strokes: List<KanjiStroke>): String {
        return strokes.joinToString("|") { stroke ->
            stroke.points.joinToString(";") { (x, y) -> "$x,$y" }
        }
    }

    fun decodeStrokes(encoded: String): List<KanjiStroke> {
        if (encoded.isBlank()) return emptyList()
        return encoded.split("|").mapNotNull { strokeStr ->
            val pts = strokeStr.split(";").mapNotNull { ptStr ->
                val parts = ptStr.split(",")
                if (parts.size == 2) {
                    val x = parts[0].toFloatOrNull()
                    val y = parts[1].toFloatOrNull()
                    if (x != null && y != null) x to y else null
                } else null
            }
            if (pts.isNotEmpty()) KanjiStroke(pts) else null
        }
    }
}

fun DictionaryEntryEntity.toDomain(): DictionaryEntry = DictionaryEntry(
    id = id,
    kanji = kanji,
    kana = kana,
    romaji = romaji,
    frenchHeadword = frenchHeadword,
    partOfSpeech = partOfSpeech,
    jlptLevel = jlptLevel,
    category = category,
    radicals = radicalsCsv.split(",").map { it.trim() }.filter { it.isNotEmpty() },
    kanjiCharacters = kanjiCharsCsv.split(",").map { it.trim() }.filter { it.isNotEmpty() },
    senses = DictionaryCodec.decodeSenses(sensesJson),
    examples = DictionaryCodec.decodeExamples(examplesJson),
    etymologyNote = etymologyNote,
    illustrationType = illustrationType,
    isFeatured = isFeatured
)

fun KanjiItemEntity.toDomain(): KanjiDetail = KanjiDetail(
    character = character,
    frenchMeaning = frenchMeaning,
    onYomi = onYomi,
    kunYomi = kunYomi,
    romaji = romaji,
    strokeCount = strokeCount,
    radical = radical,
    radicalNameFr = radicalNameFr,
    jlptLevel = jlptLevel,
    pictographSummary = pictographSummary,
    evolutionStages = evolutionStagesPipe.split("|").filter { it.isNotBlank() },
    pictographType = pictographType,
    strokes = DictionaryCodec.decodeStrokes(strokePathsEncoded),
    relatedEntryId = relatedEntryId
)

fun RadicalEntity.toDomain(): RadicalItem = RadicalItem(
    symbol = symbol,
    nameFr = nameFr,
    japaneseName = japaneseName,
    strokeCount = strokeCount,
    variantOf = variantOf
)

fun HistoryEntity.toDomain(): HistoryRecord = HistoryRecord(
    id = id,
    entryId = entryId,
    queryOrLabel = queryOrLabel,
    kanji = kanji,
    kana = kana,
    frenchSummary = frenchSummary,
    timestamp = timestamp
)
