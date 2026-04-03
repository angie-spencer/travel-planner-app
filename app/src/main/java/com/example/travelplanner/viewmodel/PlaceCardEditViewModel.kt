package com.example.travelplanner.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.travelplanner.TravelPlannerApplication
import com.example.travelplanner.data.repository.TravelRepository
import com.example.travelplanner.domain.linkpreview.LinkPreviewResult
import com.example.travelplanner.domain.model.PlaceCard
import com.example.travelplanner.domain.model.PlaceCategory
import com.example.travelplanner.domain.model.Tag
import com.example.travelplanner.util.normalizeImageUrl
import com.example.travelplanner.util.normalizeUrlForFetch
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class SelectedTag(
    val id: Long?,
    val label: String
) {
    val normalized: String get() = Tag.normalize(label)
}

data class PlaceCardEditUiState(
    val title: String = "",
    val websiteUrl: String = "",
    val imageUrl: String = "",
    val notes: String = "",
    val category: PlaceCategory? = null,
    val tagInput: String = "",
    val selectedTags: List<SelectedTag> = emptyList(),
    val address: String = "",
    val cityName: String = "",
    val stateOrRegion: String = "",
    val country: String = "",
    val isVisited: Boolean = false,
    val titleError: String? = null,
    val isLoading: Boolean = true,
    val isFetchingPreview: Boolean = false,
    val previewError: String? = null
)

/**
 * @param tripContextId When > 0: for new places, link to this trip after insert; for existing
 * places, enables "Remove from trip" for this trip.
 */
class PlaceCardEditViewModel(
    private val repository: TravelRepository,
    private val placeCardId: Long,
    private val tripContextId: Long
) : ViewModel() {

    private val _uiState = MutableStateFlow(PlaceCardEditUiState())
    val uiState: StateFlow<PlaceCardEditUiState> = _uiState.asStateFlow()

    private val _tagInputForSearch = MutableStateFlow("")

    val tagSuggestions: StateFlow<List<Tag>> = combine(
        _tagInputForSearch.debounce(200L).flatMapLatest { q -> repository.searchTags(q) },
        _uiState
    ) { suggestions, s ->
        val taken = s.selectedTags.map { it.normalized }.toSet()
        suggestions.filter { it.nameNormalized !in taken }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = emptyList()
    )

    val isNewCard: Boolean get() = placeCardId <= 0L

    /** Show "Remove from trip" when editing an existing place opened from a trip itinerary. */
    val showRemoveFromTrip: Boolean
        get() = !isNewCard && tripContextId > 0L

    init {
        if (isNewCard) {
            _uiState.update { it.copy(isLoading = false) }
        } else {
            viewModelScope.launch {
                val card = repository.getPlaceCard(placeCardId)
                if (card != null) {
                    val tags = repository.getTagsForPlace(placeCardId)
                    _uiState.value = PlaceCardEditUiState(
                        title = card.title,
                        websiteUrl = card.websiteUrl.orEmpty(),
                        imageUrl = card.imageUrl.orEmpty(),
                        notes = card.notes.orEmpty(),
                        category = PlaceCategory.fromStorageString(card.category),
                        tagInput = "",
                        selectedTags = tags.map { SelectedTag(it.id, it.name) },
                        address = card.address.orEmpty(),
                        cityName = card.cityName.orEmpty(),
                        stateOrRegion = card.stateOrRegion.orEmpty(),
                        country = card.country.orEmpty(),
                        isVisited = card.isVisited,
                        isLoading = false
                    )
                } else {
                    _uiState.update { it.copy(isLoading = false) }
                }
            }
        }
    }

    fun setTitle(value: String) {
        _uiState.update { it.copy(title = value, titleError = null) }
    }

    fun setWebsiteUrl(value: String) = _uiState.update { it.copy(websiteUrl = value) }
    fun setImageUrl(value: String) = _uiState.update { it.copy(imageUrl = value) }
    fun setNotes(value: String) = _uiState.update { it.copy(notes = value) }
    fun setCategory(value: PlaceCategory?) = _uiState.update { it.copy(category = value) }
    fun setAddress(value: String) = _uiState.update { it.copy(address = value) }
    fun setCityName(value: String) = _uiState.update { it.copy(cityName = value) }
    fun setStateOrRegion(value: String) = _uiState.update { it.copy(stateOrRegion = value) }
    fun setCountry(value: String) = _uiState.update { it.copy(country = value) }
    fun setVisited(value: Boolean) = _uiState.update { it.copy(isVisited = value) }

    fun setTagInput(value: String) {
        _uiState.update { it.copy(tagInput = value) }
        _tagInputForSearch.value = value
    }

    fun addTagFromSuggestion(tag: Tag) {
        val current = _uiState.value.selectedTags
        if (current.any { it.normalized == tag.nameNormalized }) return
        _uiState.update {
            it.copy(
                selectedTags = it.selectedTags + SelectedTag(tag.id, tag.name),
                tagInput = ""
            )
        }
        _tagInputForSearch.value = ""
    }

    fun addTagFromInputField() {
        val raw = _uiState.value.tagInput.trim()
        if (raw.isEmpty()) return
        val norm = Tag.normalize(raw)
        if (norm.isEmpty()) return
        val current = _uiState.value.selectedTags
        if (current.any { it.normalized == norm }) {
            _uiState.update { it.copy(tagInput = "") }
            _tagInputForSearch.value = ""
            return
        }
        _uiState.update {
            it.copy(
                selectedTags = it.selectedTags + SelectedTag(null, raw),
                tagInput = ""
            )
        }
        _tagInputForSearch.value = ""
    }

    fun removeSelectedTag(tag: SelectedTag) {
        _uiState.update { s ->
            s.copy(selectedTags = s.selectedTags.filter { t -> t != tag })
        }
    }

    fun clearPreviewError() {
        _uiState.update { it.copy(previewError = null) }
    }

    fun fetchPreviewDetails() {
        val raw = _uiState.value.websiteUrl.trim()
        if (raw.isEmpty()) {
            _uiState.update { it.copy(previewError = "Enter a website URL first") }
            return
        }
        viewModelScope.launch {
            _uiState.update { it.copy(isFetchingPreview = true, previewError = null) }
            when (val result = repository.fetchLinkPreview(raw)) {
                is LinkPreviewResult.Success -> {
                    if (!previewHasUsefulMetadata(result)) {
                        _uiState.update {
                            it.copy(
                                isFetchingPreview = false,
                                previewError = "This page didn't provide enough preview information"
                            )
                        }
                    } else {
                        _uiState.update { s ->
                            val pageForImages = result.canonicalUrl?.takeIf { it.isNotBlank() } ?: raw
                            s.copy(
                                isFetchingPreview = false,
                                previewError = null,
                                title = mergeTitle(s.title, result.siteName, result.title),
                                websiteUrl = mergeWebsiteUrl(s.websiteUrl, result.canonicalUrl, raw),
                                imageUrl = mergeImageUrl(s.imageUrl, result.imageUrl, pageForImages),
                                notes = mergeNotes(s.notes, result.description),
                                category = mergeCategoryFromPreview(s.category, result.category),
                                selectedTags = mergeTagHintsFromPreview(s.selectedTags, result.tags),
                                address = mergeIfBlank(s.address, result.address),
                                cityName = mergeIfBlank(s.cityName, result.city),
                                stateOrRegion = mergeIfBlank(s.stateOrRegion, result.stateOrRegion),
                                country = mergeIfBlank(s.country, result.country)
                            )
                        }
                    }
                }
                is LinkPreviewResult.Failure -> {
                    _uiState.update {
                        it.copy(isFetchingPreview = false, previewError = result.userMessage)
                    }
                }
            }
        }
    }

    private fun previewHasUsefulMetadata(p: LinkPreviewResult.Success): Boolean =
        listOf(
            p.title,
            p.imageUrl,
            p.description,
            p.siteName,
            p.category,
            p.address,
            p.city,
            p.stateOrRegion,
            p.country
        ).any { !it.isNullOrBlank() } || p.tags.isNotEmpty()

    private fun mergeIfBlank(current: String, preview: String?): String =
        if (current.isBlank() && !preview.isNullOrBlank()) preview.trim() else current

    /** Prefers Open Graph site name for the title, then page/og title, when the field is still blank. */
    private fun mergeTitle(current: String, siteName: String?, pageTitle: String?): String {
        if (current.isNotBlank()) return current
        val site = siteName?.trim()?.takeIf { it.isNotEmpty() }
        val page = pageTitle?.trim()?.takeIf { it.isNotEmpty() }
        return when {
            site != null -> site
            page != null -> page
            else -> current
        }
    }

    private fun mergeImageUrl(current: String, preview: String?, pageUrlForImages: String): String {
        if (current.isNotBlank() || preview.isNullOrBlank()) return current
        val trimmed = preview.trim()
        return normalizeImageUrl(trimmed, pageUrlForImages) ?: trimmed
    }

    private fun mergeNotes(current: String, previewDescription: String?): String =
        if (current.isBlank() && !previewDescription.isNullOrBlank()) previewDescription.trim()
        else current

    /**
     * Category is only filled from strict metadata (canonical label); never from site name or fuzzy text.
     */
    private fun mergeCategoryFromPreview(
        current: PlaceCategory?,
        previewCategory: String?
    ): PlaceCategory? {
        if (current != null) return current
        return PlaceCategory.fromStrictLabel(previewCategory)
    }

    private fun mergeTagHintsFromPreview(
        current: List<SelectedTag>,
        hints: List<String>
    ): List<SelectedTag> {
        if (hints.isEmpty()) return current
        val taken = current.map { it.normalized }.toMutableSet()
        val out = current.toMutableList()
        for (h in hints) {
            val label = h.trim()
            if (label.isEmpty()) continue
            val n = Tag.normalize(label)
            if (n.isEmpty() || n in taken) continue
            taken.add(n)
            out.add(SelectedTag(null, label))
        }
        return out
    }

    private fun mergeWebsiteUrl(current: String, canonical: String?, fetchedRaw: String): String {
        val canon = canonical?.trim()?.takeIf { it.isNotEmpty() } ?: return current
        if (current.isBlank()) return canon
        val curNorm = normalizeUrlForFetch(current)
        val fetchNorm = normalizeUrlForFetch(fetchedRaw)
        return if (curNorm != null && fetchNorm != null &&
            curNorm.equals(fetchNorm, ignoreCase = true)
        ) {
            canon
        } else {
            current
        }
    }

    fun validate(): Boolean {
        val title = _uiState.value.title.trim()
        if (title.isEmpty()) {
            _uiState.update { it.copy(titleError = "Title is required") }
            return false
        }
        return true
    }

    fun save(onDone: () -> Unit) {
        if (!validate()) return
        viewModelScope.launch {
            val s = _uiState.value
            val categoryString = s.category?.storageKey
            val card = if (isNewCard) {
                PlaceCard(
                    title = s.title.trim(),
                    websiteUrl = s.websiteUrl.trim().ifBlank { null },
                    imageUrl = s.imageUrl.trim().ifBlank { null },
                    notes = s.notes.trim().ifBlank { null },
                    category = categoryString,
                    address = s.address.trim().ifBlank { null },
                    cityName = s.cityName.trim().ifBlank { null },
                    stateOrRegion = s.stateOrRegion.trim().ifBlank { null },
                    country = s.country.trim().ifBlank { null },
                    isVisited = s.isVisited
                )
            } else {
                val existing = repository.getPlaceCard(placeCardId) ?: return@launch
                existing.copy(
                    title = s.title.trim(),
                    websiteUrl = s.websiteUrl.trim().ifBlank { null },
                    imageUrl = s.imageUrl.trim().ifBlank { null },
                    notes = s.notes.trim().ifBlank { null },
                    category = categoryString,
                    address = s.address.trim().ifBlank { null },
                    cityName = s.cityName.trim().ifBlank { null },
                    stateOrRegion = s.stateOrRegion.trim().ifBlank { null },
                    country = s.country.trim().ifBlank { null },
                    isVisited = s.isVisited
                )
            }
            val tagIds = resolveTagIds(s.selectedTags)
            if (isNewCard) {
                val newId = repository.insertPlaceCard(card)
                repository.replaceTagsForPlace(newId, tagIds)
                if (tripContextId > 0) {
                    repository.addPlaceToTrip(newId, tripContextId)
                }
            } else {
                repository.updatePlaceCard(card)
                repository.replaceTagsForPlace(placeCardId, tagIds)
            }
            onDone()
        }
    }

    private suspend fun resolveTagIds(selected: List<SelectedTag>): List<Long> {
        return selected.map { st ->
            st.id ?: repository.getOrCreateTag(st.label).id
        }
    }

    fun removeFromTrip(onDone: () -> Unit) {
        if (isNewCard || tripContextId <= 0) return
        viewModelScope.launch {
            repository.removePlaceFromTrip(placeCardId, tripContextId)
            onDone()
        }
    }

    fun delete(onDone: () -> Unit) {
        if (isNewCard) return
        viewModelScope.launch {
            val existing = repository.getPlaceCard(placeCardId) ?: return@launch
            repository.deletePlaceCard(existing)
            onDone()
        }
    }
}

class PlaceCardEditViewModelFactory(
    private val application: TravelPlannerApplication,
    private val placeCardId: Long,
    private val tripContextId: Long = -1L
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(PlaceCardEditViewModel::class.java)) {
            return PlaceCardEditViewModel(
                application.repository,
                placeCardId,
                tripContextId
            ) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
