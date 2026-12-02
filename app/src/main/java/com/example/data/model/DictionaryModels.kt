package com.example.data.model

data class LarousseSense(
    val number: Int,
    val registerTag: String,
    val grammarNote: String,
    val definitionRichText: String,
    val synonyms: List<String> = emptyList(),
    val antonyms: List<String> = emptyList()
)

data class ContextualExample(
    val japanese: String,
    val kana: String,
    val romaji: String,
    val frenchRichText: String
)

data class KanjiStroke(
    val points: List<Pair<Float, Float>>
)

data class DictionaryEntry(
    val id: Int,
    val kanji: String,
    val kana: String,
    val romaji: String,
    val frenchHeadword: String,
    val partOfSpeech: String,
    val jlptLevel: String,
    val category: String,
    val radicals: List<String>,
    val kanjiCharacters: List<String>,
    val senses: List<LarousseSense>,
    val examples: List<ContextualExample>,
    val etymologyNote: String,
    val illustrationType: String,
    val isFeatured: Boolean
)

data class KanjiDetail(
    val character: String,
    val frenchMeaning: String,
    val onYomi: String,
    val kunYomi: String,
    val romaji: String,
    val strokeCount: Int,
    val radical: String,
    val radicalNameFr: String,
    val jlptLevel: String,
    val pictographSummary: String,
    val evolutionStages: List<String>,
    val pictographType: String,
    val strokes: List<KanjiStroke>,
    val relatedEntryId: Int
)

data class RadicalItem(
    val symbol: String,
    val nameFr: String,
    val japaneseName: String,
    val strokeCount: Int,
    val variantOf: String
)

data class HistoryRecord(
    val id: Int,
    val entryId: Int?,
    val queryOrLabel: String,
    val kanji: String,
    val kana: String,
    val frenchSummary: String,
    val timestamp: Long
)
