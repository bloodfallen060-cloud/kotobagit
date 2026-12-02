package com.example

import com.example.data.model.ContextualExample
import com.example.data.model.DictionaryEntry
import com.example.data.model.LarousseSense
import com.example.data.repository.KotobaRepository
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {

    private fun sampleEntry() = DictionaryEntry(
        id = 1,
        kanji = "図書館",
        kana = "としょかん",
        romaji = "toshokan",
        frenchHeadword = "bibliothèque",
        partOfSpeech = "n.f.",
        jlptLevel = "N5",
        category = "Culture",
        radicals = listOf("口", "食"),
        kanjiCharacters = listOf("本"),
        senses = listOf(
            LarousseSense(1, "(institution)", "Éducation", "**Bibliothèque** municipale ou universitaire.")
        ),
        examples = listOf(
            ContextualExample("図書館で本を読みます。", "としょかんでほんをよみます。", "Toshokan de hon o yomimasu.", "Je lis un livre à la **bibliothèque**.")
        ),
        etymologyNote = "Édifice public des livres.",
        illustrationType = "book",
        isFeatured = false
    )

    @Test
    fun `normalizeForSearch strips accents and whitespace`() {
        assertEquals("bibliotheque", KotobaRepository.normalizeForSearch("  Bibliothèque "))
        assertEquals("ete", KotobaRepository.normalizeForSearch("Été"))
    }

    @Test
    fun `matchesQuery matches kanji kana romaji and accentless french`() {
        val entry = sampleEntry()
        assertTrue(KotobaRepository.matchesQuery(entry, "図書館"))
        assertTrue(KotobaRepository.matchesQuery(entry, "としょかん"))
        assertTrue(KotobaRepository.matchesQuery(entry, "toshokan"))
        assertTrue(KotobaRepository.matchesQuery(entry, "bibliotheque"))
        assertFalse(KotobaRepository.matchesQuery(entry, "volcan"))
    }
}
