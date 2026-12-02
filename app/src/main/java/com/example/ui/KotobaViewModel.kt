package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.audio.AudioPlaybackState
import com.example.audio.OfflineAudioManager
import com.example.data.local.KotobaDatabase
import com.example.data.model.ContextualExample
import com.example.data.model.DictionaryEntry
import com.example.data.model.HistoryRecord
import com.example.data.model.KanjiDetail
import com.example.data.model.RadicalItem
import com.example.data.repository.KotobaRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class KotobaViewModel(application: Application) : AndroidViewModel(application) {
    private val database = KotobaDatabase.getInstance(application)
    private val repository = KotobaRepository(database)
    private val audioManager = OfflineAudioManager(application)

    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedCategory = MutableStateFlow("Tout")
    val selectedCategory: StateFlow<String> = _selectedCategory.asStateFlow()

    private val _selectedJlpt = MutableStateFlow("Tout")
    val selectedJlpt: StateFlow<String> = _selectedJlpt.asStateFlow()

    private val _selectedRadicals = MutableStateFlow<Set<String>>(emptySet())
    val selectedRadicals: StateFlow<Set<String>> = _selectedRadicals.asStateFlow()

    private val _selectedPracticeKanjiChar = MutableStateFlow("山")
    val selectedPracticeKanjiChar: StateFlow<String> = _selectedPracticeKanjiChar.asStateFlow()

    val audioState: StateFlow<AudioPlaybackState> = audioManager.state

    val allEntries: StateFlow<List<DictionaryEntry>> = repository.allEntries
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allKanji: StateFlow<List<KanjiDetail>> = repository.allKanji
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allRadicals: StateFlow<List<RadicalItem>> = repository.allRadicals
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val favoriteIds: StateFlow<Set<Int>> = repository.favoriteIds
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptySet())

    val favoriteEntries: StateFlow<List<DictionaryEntry>> = repository.favoriteEntries
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val historyRecords: StateFlow<List<HistoryRecord>> = repository.historyRecords
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val filteredEntries: StateFlow<List<DictionaryEntry>> = combine(
        allEntries,
        _searchQuery,
        _selectedCategory,
        _selectedJlpt
    ) { entries, query, category, jlpt ->
        entries.filter { entry ->
            val matchesCat = category == "Tout" || entry.category == category
            val matchesJlpt = jlpt == "Tout" || entry.jlptLevel == jlpt
            val matchesQ = KotobaRepository.matchesQuery(entry, query)
            matchesCat && matchesJlpt && matchesQ
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val featuredEntry: StateFlow<DictionaryEntry?> = allEntries
        .combine(_searchQuery) { entries, _ ->
            entries.firstOrNull { it.id == 49 } ?: entries.firstOrNull { it.isFeatured } ?: entries.firstOrNull()
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    val matchingKanjiByRadicals: StateFlow<List<KanjiDetail>> = combine(
        allKanji,
        _selectedRadicals
    ) { kanjiList, radicals ->
        if (radicals.isEmpty()) kanjiList
        else kanjiList.filter { it.radical in radicals }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val matchingEntriesByRadicals: StateFlow<List<DictionaryEntry>> = combine(
        allEntries,
        _selectedRadicals
    ) { entries, radicals ->
        if (radicals.isEmpty()) entries
        else entries.filter { entry ->
            radicals.all { rad -> rad in entry.radicals }
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val selectedPracticeKanji: StateFlow<KanjiDetail?> = combine(
        allKanji,
        _selectedPracticeKanjiChar
    ) { kanjiList, char ->
        kanjiList.firstOrNull { it.character == char } ?: kanjiList.firstOrNull()
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    init {
        viewModelScope.launch {
            repository.ensureSeeded()
            _isLoading.value = false
        }
    }

    fun observeEntry(entryId: Int): Flow<DictionaryEntry?> = repository.observeEntry(entryId)

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun onSearchSubmitted() {
        val q = _searchQuery.value.trim()
        if (q.length >= 2) {
            viewModelScope.launch {
                repository.recordSearchQuery(q)
            }
        }
    }

    fun selectCategory(category: String) {
        _selectedCategory.value = category
    }

    fun selectJlpt(jlpt: String) {
        _selectedJlpt.value = jlpt
    }

    fun toggleRadical(symbol: String) {
        val current = _selectedRadicals.value.toMutableSet()
        if (!current.add(symbol)) {
            current.remove(symbol)
        }
        _selectedRadicals.value = current
    }

    fun clearRadicals() {
        _selectedRadicals.value = emptySet()
    }

    fun toggleFavorite(entryId: Int) {
        val currentlyFav = entryId in favoriteIds.value
        viewModelScope.launch {
            repository.toggleFavorite(entryId, currentlyFav)
        }
    }

    fun onEntryOpened(entry: DictionaryEntry) {
        viewModelScope.launch {
            repository.recordEntryConsulted(entry)
        }
    }

    fun deleteHistoryItem(id: Int) {
        viewModelScope.launch {
            repository.deleteHistoryItem(id)
        }
    }

    fun clearHistory() {
        viewModelScope.launch {
            repository.clearAllHistory()
        }
    }

    fun selectPracticeKanji(character: String) {
        _selectedPracticeKanjiChar.value = character
    }

    fun speakEntry(entry: DictionaryEntry, slow: Boolean = false) {
        audioManager.speak(
            textJapanese = entry.kana.substringBefore(" / "),
            kanaGuide = entry.kana.substringBefore(" / "),
            slow = slow,
            itemId = "entry_${entry.id}"
        )
    }

    fun speakKanji(kanji: KanjiDetail, slow: Boolean = false) {
        val cleanKana = kanji.kunYomi.substringBefore(" (").substringBefore(",")
        audioManager.speak(
            textJapanese = cleanKana,
            kanaGuide = cleanKana,
            slow = slow,
            itemId = "kanji_${kanji.character}"
        )
    }

    fun speakExample(example: ContextualExample, index: Int, slow: Boolean = false) {
        audioManager.speak(
            textJapanese = example.japanese,
            kanaGuide = example.kana,
            slow = slow,
            itemId = "ex_$index"
        )
    }

    fun stopAudio() {
        audioManager.stop()
    }

    fun dismissAudioBanner() {
        audioManager.dismissBanner()
    }

    override fun onCleared() {
        super.onCleared()
        audioManager.release()
    }
}
