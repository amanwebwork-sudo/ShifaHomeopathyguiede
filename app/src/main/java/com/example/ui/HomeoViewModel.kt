package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.model.AilmentRepertoryEntry
import com.example.data.model.AppLanguage
import com.example.data.model.BodySystem
import com.example.data.model.FirstAidScenario
import com.example.data.model.HomeopathyRemedy
import com.example.data.model.MmpVolume
import com.example.data.model.PotencyGuideItem
import com.example.data.model.RemedyOrigin
import com.example.data.preferences.UserPreferencesRepository
import com.example.data.repository.HomeopathyRepository
import com.example.ui.theme.AppThemePalette
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

enum class RemedySortOrder(val labelEn: String, val labelUrdu: String, val labelUrduScript: String) {
    ALPHABETICAL("Name (A–Z)", "Naam (A–Z)", "نام کے مطابق (A–Z)"),
    FAVORITES_FIRST("Saved First", "Mahfooz Pehle", "محفوظ شدہ پہلے"),
    MMP_FIRST("Hahnemann MMP First", "Hahnemann MMP Pehle", "ہانیمن کی کتاب پہلے")
}

data class HomeoUiState(
    val language: AppLanguage = AppLanguage.ENGLISH,
    val themePalette: AppThemePalette = AppThemePalette.EMERALD,
    val searchQuery: String = "",
    val selectedOrigin: RemedyOrigin? = null,
    val selectedSystem: BodySystem? = null,
    val selectedMmpVolume: MmpVolume? = null,
    val mmpOnlyFilter: Boolean = false,
    val sortOrder: RemedySortOrder = RemedySortOrder.ALPHABETICAL,
    val favoriteIds: Set<String> = emptySet(),
    val recentIds: List<String> = emptyList(),
    val filteredRemedies: List<HomeopathyRemedy> = HomeopathyRepository.allRemedies,
    val filteredMmpRemedies: List<HomeopathyRemedy> = HomeopathyRepository.materiaMedicaPuraRemedies,
    val filteredRepertory: List<AilmentRepertoryEntry> = HomeopathyRepository.repertory,
    val tissueSalts: List<HomeopathyRemedy> = HomeopathyRepository.tissueSalts,
    val firstAidScenarios: List<FirstAidScenario> = HomeopathyRepository.firstAidList,
    val potencyGuide: List<PotencyGuideItem> = HomeopathyRepository.potencyGuide
) {
    val favoriteRemedies: List<HomeopathyRemedy>
        get() = HomeopathyRepository.allRemedies.filter { it.id in favoriteIds }

    val recentRemedies: List<HomeopathyRemedy>
        get() = recentIds.mapNotNull { HomeopathyRepository.getRemedyById(it) }
}

private data class FilterState(
    val query: String,
    val origin: RemedyOrigin?,
    val system: BodySystem?,
    val mmpVolume: MmpVolume?,
    val mmpOnly: Boolean,
    val sort: RemedySortOrder
)

class HomeoViewModel(application: Application) : AndroidViewModel(application) {
    private val prefsRepo = UserPreferencesRepository(application.applicationContext)

    private val searchQuery = MutableStateFlow("")
    private val selectedOrigin = MutableStateFlow<RemedyOrigin?>(null)
    private val selectedSystem = MutableStateFlow<BodySystem?>(null)
    private val selectedMmpVolume = MutableStateFlow<MmpVolume?>(null)
    private val mmpOnlyFilter = MutableStateFlow(false)
    private val sortOrder = MutableStateFlow(RemedySortOrder.ALPHABETICAL)

    private val filterFlow = combine(
        searchQuery,
        selectedOrigin,
        selectedSystem,
        selectedMmpVolume,
        mmpOnlyFilter
    ) { query, origin, system, mmpVol, mmpOnly ->
        FilterState(query, origin, system, mmpVol, mmpOnly, RemedySortOrder.ALPHABETICAL)
    }.combine(sortOrder) { partial, sort ->
        partial.copy(sort = sort)
    }

    val uiState: StateFlow<HomeoUiState> = combine(
        prefsRepo.language,
        prefsRepo.themePalette,
        prefsRepo.favoriteIds,
        prefsRepo.recentIds,
        filterFlow
    ) { language, palette, favorites, recents, filter ->
        val baseRemedies = HomeopathyRepository.searchRemedies(
            query = filter.query,
            originFilter = filter.origin,
            systemFilter = filter.system,
            mmpOnly = filter.mmpOnly,
            mmpVolumeFilter = filter.mmpVolume
        )
        val sortedRemedies = when (filter.sort) {
            RemedySortOrder.ALPHABETICAL -> baseRemedies.sortedBy { it.name }
            RemedySortOrder.FAVORITES_FIRST -> baseRemedies.sortedWith(
                compareByDescending<HomeopathyRemedy> { it.id in favorites }.thenBy { it.name }
            )
            RemedySortOrder.MMP_FIRST -> baseRemedies.sortedWith(
                compareByDescending<HomeopathyRemedy> { it.mmpVolume != null }.thenBy { it.name }
            )
        }
        val mmpResults = HomeopathyRepository.searchRemedies(
            query = filter.query,
            mmpOnly = true,
            mmpVolumeFilter = filter.mmpVolume
        )
        val repertoryResults = HomeopathyRepository.searchRepertory(
            query = filter.query,
            systemFilter = filter.system
        )

        HomeoUiState(
            language = language,
            themePalette = palette,
            searchQuery = filter.query,
            selectedOrigin = filter.origin,
            selectedSystem = filter.system,
            selectedMmpVolume = filter.mmpVolume,
            mmpOnlyFilter = filter.mmpOnly,
            sortOrder = filter.sort,
            favoriteIds = favorites,
            recentIds = recents,
            filteredRemedies = sortedRemedies,
            filteredMmpRemedies = mmpResults,
            filteredRepertory = repertoryResults
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = HomeoUiState()
    )

    fun updateSearchQuery(query: String) {
        searchQuery.value = query
    }

    fun selectOrigin(origin: RemedyOrigin?) {
        selectedOrigin.value = origin
    }

    fun selectSystem(system: BodySystem?) {
        selectedSystem.value = system
    }

    fun selectMmpVolume(volume: MmpVolume?) {
        selectedMmpVolume.value = volume
    }

    fun setMmpOnly(only: Boolean) {
        mmpOnlyFilter.value = only
    }

    fun setSortOrder(order: RemedySortOrder) {
        sortOrder.value = order
    }

    fun cycleLanguage() {
        val next = when (uiState.value.language) {
            AppLanguage.ENGLISH -> AppLanguage.URDU_NASTALIQ
            AppLanguage.URDU_NASTALIQ -> AppLanguage.ROMAN_URDU
            AppLanguage.ROMAN_URDU -> AppLanguage.ENGLISH
        }
        setLanguage(next)
    }

    fun setLanguage(language: AppLanguage) {
        viewModelScope.launch {
            prefsRepo.setLanguage(language)
        }
    }

    fun setThemePalette(palette: AppThemePalette) {
        viewModelScope.launch {
            prefsRepo.setThemePalette(palette)
        }
    }

    fun toggleFavorite(remedyId: String) {
        viewModelScope.launch {
            prefsRepo.toggleFavorite(remedyId)
        }
    }

    fun recordRemedyViewed(remedyId: String) {
        viewModelScope.launch {
            prefsRepo.recordViewed(remedyId)
        }
    }
}
