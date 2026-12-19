package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.model.AilmentRepertoryEntry
import com.example.data.model.AppLanguage
import com.example.data.model.BodySystem
import com.example.data.model.ClassicalSource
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
    val textZoomScale: Float = 1.0f,
    val searchQuery: String = "",
    val selectedOrigin: RemedyOrigin? = null,
    val selectedSource: ClassicalSource? = null,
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

private data class PrefsDisplayState(
    val language: AppLanguage,
    val palette: AppThemePalette,
    val textZoomScale: Float
)

private data class FilterState(
    val query: String,
    val origin: RemedyOrigin?,
    val source: ClassicalSource?,
    val system: BodySystem?,
    val mmpVolume: MmpVolume?,
    val mmpOnly: Boolean,
    val sort: RemedySortOrder
)

class HomeoViewModel(application: Application) : AndroidViewModel(application) {
    private val prefsRepo = UserPreferencesRepository(application.applicationContext)

    private val searchQuery = MutableStateFlow("")
    private val selectedOrigin = MutableStateFlow<RemedyOrigin?>(null)
    private val selectedSource = MutableStateFlow<ClassicalSource?>(null)
    private val selectedSystem = MutableStateFlow<BodySystem?>(null)
    private val selectedMmpVolume = MutableStateFlow<MmpVolume?>(null)
    private val mmpOnlyFilter = MutableStateFlow(false)
    private val sortOrder = MutableStateFlow(RemedySortOrder.ALPHABETICAL)

    private val displayPrefsFlow = combine(
        prefsRepo.language,
        prefsRepo.themePalette,
        prefsRepo.textZoomScale
    ) { language, palette, zoom ->
        PrefsDisplayState(language, palette, zoom)
    }

    private val filterFlow = combine(
        searchQuery,
        selectedOrigin,
        selectedSource,
        selectedSystem,
        selectedMmpVolume
    ) { query, origin, source, system, mmpVol ->
        FilterState(query, origin, source, system, mmpVol, false, RemedySortOrder.ALPHABETICAL)
    }.combine(mmpOnlyFilter) { partial, mmpOnly ->
        partial.copy(mmpOnly = mmpOnly)
    }.combine(sortOrder) { partial, sort ->
        partial.copy(sort = sort)
    }

    val uiState: StateFlow<HomeoUiState> = combine(
        displayPrefsFlow,
        prefsRepo.favoriteIds,
        prefsRepo.recentIds,
        filterFlow
    ) { displayPrefs, favorites, recents, filter ->
        val baseRemedies = HomeopathyRepository.searchRemedies(
            query = filter.query,
            originFilter = filter.origin,
            systemFilter = filter.system,
            mmpOnly = filter.mmpOnly,
            mmpVolumeFilter = filter.mmpVolume,
            sourceFilter = filter.source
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
            language = displayPrefs.language,
            themePalette = displayPrefs.palette,
            textZoomScale = displayPrefs.textZoomScale,
            searchQuery = filter.query,
            selectedOrigin = filter.origin,
            selectedSource = filter.source,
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

    fun selectSource(source: ClassicalSource?) {
        selectedSource.value = source
        if (source == ClassicalSource.HAHNEMANN_MMP) {
            mmpOnlyFilter.value = false
        }
    }

    fun selectSystem(system: BodySystem?) {
        selectedSystem.value = system
    }

    fun selectMmpVolume(volume: MmpVolume?) {
        selectedMmpVolume.value = volume
    }

    fun setMmpOnly(only: Boolean) {
        mmpOnlyFilter.value = only
        if (only) {
            selectedSource.value = null
        }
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

    fun setTextZoomScale(scale: Float) {
        viewModelScope.launch {
            prefsRepo.setTextZoomScale(scale.coerceIn(0.85f, 1.80f))
        }
    }

    fun zoomInText() {
        setTextZoomScale((uiState.value.textZoomScale + 0.15f).coerceAtMost(1.80f))
    }

    fun zoomOutText() {
        setTextZoomScale((uiState.value.textZoomScale - 0.15f).coerceAtLeast(0.85f))
    }

    fun resetTextZoom() {
        setTextZoomScale(1.0f)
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
