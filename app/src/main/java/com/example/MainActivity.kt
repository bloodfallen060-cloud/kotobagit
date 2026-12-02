package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmarks
import androidx.compose.material.icons.filled.Draw
import androidx.compose.material.icons.filled.Extension
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.outlined.Bookmarks
import androidx.compose.material.icons.outlined.Draw
import androidx.compose.material.icons.outlined.Extension
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.ui.KotobaViewModel
import com.example.ui.screens.DictionaryScreen
import com.example.ui.screens.EntryDetailScreen
import com.example.ui.screens.LibraryScreen
import com.example.ui.screens.RadicalSearchScreen
import com.example.ui.screens.WritingPracticeScreen
import com.example.ui.theme.KotobaTheme

private object KotobaRoutes {
    const val DICTIONARY = "dictionary"
    const val RADICALS = "radicals"
    const val WRITING = "writing"
    const val LIBRARY = "library"
    const val DETAIL = "detail/{entryId}"
    fun detailRoute(entryId: Int) = "detail/$entryId"
}

private data class TopLevelDestination(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

private val TopLevelDestinations = listOf(
    TopLevelDestination(
        route = KotobaRoutes.DICTIONARY,
        label = "Dictionnaire",
        selectedIcon = Icons.Filled.MenuBook,
        unselectedIcon = Icons.Outlined.MenuBook,
        testTag = "nav_dictionary"
    ),
    TopLevelDestination(
        route = KotobaRoutes.RADICALS,
        label = "Radicaux",
        selectedIcon = Icons.Filled.Extension,
        unselectedIcon = Icons.Outlined.Extension,
        testTag = "nav_radicals"
    ),
    TopLevelDestination(
        route = KotobaRoutes.WRITING,
        label = "Écriture",
        selectedIcon = Icons.Filled.Draw,
        unselectedIcon = Icons.Outlined.Draw,
        testTag = "nav_writing"
    ),
    TopLevelDestination(
        route = KotobaRoutes.LIBRARY,
        label = "Bibliothèque",
        selectedIcon = Icons.Filled.Bookmarks,
        unselectedIcon = Icons.Outlined.Bookmarks,
        testTag = "nav_library"
    )
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KotobaTheme {
                KotobaApp()
            }
        }
    }
}

@Composable
fun KotobaApp(viewModel: KotobaViewModel = viewModel()) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val showTopLevelNav = currentRoute in TopLevelDestinations.map { it.route }

    val isLoading by viewModel.isLoading.collectAsStateWithLifecycle()
    val allEntries by viewModel.allEntries.collectAsStateWithLifecycle()
    val filteredEntries by viewModel.filteredEntries.collectAsStateWithLifecycle()
    val featuredEntry by viewModel.featuredEntry.collectAsStateWithLifecycle()
    val allKanji by viewModel.allKanji.collectAsStateWithLifecycle()
    val allRadicals by viewModel.allRadicals.collectAsStateWithLifecycle()
    val selectedRadicals by viewModel.selectedRadicals.collectAsStateWithLifecycle()
    val matchingKanji by viewModel.matchingKanjiByRadicals.collectAsStateWithLifecycle()
    val matchingEntriesByRadicals by viewModel.matchingEntriesByRadicals.collectAsStateWithLifecycle()
    val favoriteIds by viewModel.favoriteIds.collectAsStateWithLifecycle()
    val favoriteEntries by viewModel.favoriteEntries.collectAsStateWithLifecycle()
    val historyRecords by viewModel.historyRecords.collectAsStateWithLifecycle()
    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()
    val selectedCategory by viewModel.selectedCategory.collectAsStateWithLifecycle()
    val selectedJlpt by viewModel.selectedJlpt.collectAsStateWithLifecycle()
    val selectedPracticeKanji by viewModel.selectedPracticeKanji.collectAsStateWithLifecycle()
    val audioState by viewModel.audioState.collectAsStateWithLifecycle()

    fun navigateTopLevel(route: String) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    fun openEntryDetail(entryId: Int) {
        allEntries.firstOrNull { it.id == entryId }?.let { viewModel.onEntryOpened(it) }
        navController.navigate(KotobaRoutes.detailRoute(entryId))
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavigationRail = maxWidth >= 600.dp

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            contentWindowInsets = WindowInsets.safeDrawing,
            bottomBar = {
                if (showTopLevelNav && !useNavigationRail) {
                    NavigationBar(
                        containerColor = MaterialTheme.colorScheme.surface
                    ) {
                        TopLevelDestinations.forEach { dest ->
                            val selected = currentRoute == dest.route
                            NavigationBarItem(
                                selected = selected,
                                onClick = { navigateTopLevel(dest.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                        contentDescription = dest.label
                                    )
                                },
                                label = { Text(dest.label, maxLines = 1) },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = MaterialTheme.colorScheme.primary,
                                    selectedTextColor = MaterialTheme.colorScheme.primary,
                                    indicatorColor = MaterialTheme.colorScheme.primaryContainer
                                ),
                                modifier = Modifier.testTag(dest.testTag)
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (showTopLevelNav && useNavigationRail) {
                    NavigationRail(
                        modifier = Modifier.fillMaxHeight(),
                        containerColor = MaterialTheme.colorScheme.surface
                    ) {
                        TopLevelDestinations.forEach { dest ->
                            val selected = currentRoute == dest.route
                            NavigationRailItem(
                                selected = selected,
                                onClick = { navigateTopLevel(dest.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                        contentDescription = dest.label
                                    )
                                },
                                label = { Text(dest.label) },
                                colors = NavigationRailItemDefaults.colors(
                                    selectedIconColor = MaterialTheme.colorScheme.primary,
                                    selectedTextColor = MaterialTheme.colorScheme.primary,
                                    indicatorColor = MaterialTheme.colorScheme.primaryContainer
                                ),
                                modifier = Modifier.testTag(dest.testTag)
                            )
                        }
                    }
                }

                Box(modifier = Modifier.weight(1f).fillMaxHeight()) {
                    if (isLoading && allEntries.isEmpty()) {
                        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            CircularProgressIndicator()
                        }
                    } else {
                        NavHost(
                            navController = navController,
                            startDestination = KotobaRoutes.DICTIONARY,
                            modifier = Modifier.fillMaxSize()
                        ) {
                            composable(KotobaRoutes.DICTIONARY) {
                                DictionaryScreen(
                                    entries = filteredEntries,
                                    featuredEntry = featuredEntry,
                                    recentHistory = historyRecords,
                                    favoriteIds = favoriteIds,
                                    searchQuery = searchQuery,
                                    selectedCategory = selectedCategory,
                                    selectedJlpt = selectedJlpt,
                                    audioState = audioState,
                                    totalCount = allEntries.size,
                                    onSearchChange = viewModel::updateSearchQuery,
                                    onSearchSubmit = viewModel::onSearchSubmitted,
                                    onSelectCategory = viewModel::selectCategory,
                                    onSelectJlpt = viewModel::selectJlpt,
                                    onEntryClick = { entry -> openEntryDetail(entry.id) },
                                    onToggleFavorite = viewModel::toggleFavorite,
                                    onSpeakEntry = { entry -> viewModel.speakEntry(entry, slow = false) }
                                )
                            }

                            composable(KotobaRoutes.RADICALS) {
                                RadicalSearchScreen(
                                    radicals = allRadicals,
                                    selectedRadicals = selectedRadicals,
                                    matchingKanji = matchingKanji,
                                    matchingEntries = matchingEntriesByRadicals,
                                    favoriteIds = favoriteIds,
                                    audioState = audioState,
                                    onToggleRadical = viewModel::toggleRadical,
                                    onClearRadicals = viewModel::clearRadicals,
                                    onEntryClick = { entry -> openEntryDetail(entry.id) },
                                    onToggleFavorite = viewModel::toggleFavorite,
                                    onSpeakEntry = { entry -> viewModel.speakEntry(entry, slow = false) },
                                    onPracticeKanji = { ch ->
                                        viewModel.selectPracticeKanji(ch)
                                        navigateTopLevel(KotobaRoutes.WRITING)
                                    }
                                )
                            }

                            composable(KotobaRoutes.WRITING) {
                                WritingPracticeScreen(
                                    allKanji = allKanji,
                                    selectedKanji = selectedPracticeKanji,
                                    audioState = audioState,
                                    onSelectKanji = viewModel::selectPracticeKanji,
                                    onSpeakKanji = { kanji -> viewModel.speakKanji(kanji, slow = false) },
                                    onOpenRelatedEntry = { entryId -> openEntryDetail(entryId) }
                                )
                            }

                            composable(KotobaRoutes.LIBRARY) {
                                LibraryScreen(
                                    favoriteEntries = favoriteEntries,
                                    historyRecords = historyRecords,
                                    allEntries = allEntries,
                                    audioState = audioState,
                                    onEntryClick = { entry -> openEntryDetail(entry.id) },
                                    onToggleFavorite = viewModel::toggleFavorite,
                                    onSpeakEntry = { entry -> viewModel.speakEntry(entry, slow = false) },
                                    onApplySearchQuery = { query ->
                                        viewModel.updateSearchQuery(query)
                                        navigateTopLevel(KotobaRoutes.DICTIONARY)
                                    },
                                    onDeleteHistoryItem = viewModel::deleteHistoryItem,
                                    onClearHistory = viewModel::clearHistory
                                )
                            }

                            composable(
                                route = KotobaRoutes.DETAIL,
                                arguments = listOf(navArgument("entryId") { type = NavType.IntType })
                            ) { backStack ->
                                val entryId = backStack.arguments?.getInt("entryId") ?: 1
                                val entry by viewModel.observeEntry(entryId)
                                    .collectAsStateWithLifecycle(initialValue = allEntries.firstOrNull { it.id == entryId })

                                val currentEntry = entry
                                if (currentEntry != null) {
                                    val relatedKanji = allKanji.filter { it.character in currentEntry.kanjiCharacters }
                                    EntryDetailScreen(
                                        entry = currentEntry,
                                        relatedKanji = relatedKanji,
                                        isFavorite = currentEntry.id in favoriteIds,
                                        audioState = audioState,
                                        onBack = {
                                            viewModel.stopAudio()
                                            navController.popBackStack()
                                        },
                                        onToggleFavorite = { viewModel.toggleFavorite(currentEntry.id) },
                                        onSpeakEntry = { slow -> viewModel.speakEntry(currentEntry, slow) },
                                        onSpeakExample = { ex, idx, slow -> viewModel.speakExample(ex, idx, slow) },
                                        onDismissAudioBanner = viewModel::dismissAudioBanner,
                                        onPracticeKanji = { ch ->
                                            viewModel.stopAudio()
                                            viewModel.selectPracticeKanji(ch)
                                            navigateTopLevel(KotobaRoutes.WRITING)
                                        }
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
