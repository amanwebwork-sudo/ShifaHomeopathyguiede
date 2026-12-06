package com.example.ui.screens

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.SearchOff
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.model.RemedyOrigin
import com.example.ui.HomeoUiState
import com.example.ui.components.ApothecarySearchBar
import com.example.ui.components.BotanicalEmptyState
import com.example.ui.components.RemedyListCard
import com.example.ui.components.localizedText

@Composable
fun MateriaMedicaScreen(
    uiState: HomeoUiState,
    onSearchChange: (String) -> Unit,
    onSelectOrigin: (RemedyOrigin?) -> Unit,
    onToggleMmpOnly: (Boolean) -> Unit,
    onToggleFavorite: (String) -> Unit,
    onOpenRemedy: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val lang = uiState.language

    Box(modifier = modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 840.dp)
                .align(Alignment.TopCenter),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    ApothecarySearchBar(
                        query = uiState.searchQuery,
                        onQueryChange = onSearchChange,
                        placeholder = localizedText(
                            lang,
                            "Search by remedy, Latin name, or symptom…",
                            "دوا، لاطینی نام یا علامت تلاش کریں…",
                            "Naam, alamat ya Roman Urdu se talash karein…"
                        )
                    )

                    // Origin + Hahnemann MMP Filter Menu Chips
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        FilterChip(
                            selected = uiState.selectedOrigin == null && !uiState.mmpOnlyFilter,
                            onClick = {
                                onSelectOrigin(null)
                                onToggleMmpOnly(false)
                            },
                            label = { Text(localizedText(lang, "All Sources", "تمام ذرائع", "Tamam (All)")) },
                            modifier = Modifier.testTag("filter_origin_all")
                        )
                        FilterChip(
                            selected = uiState.mmpOnlyFilter,
                            onClick = { onToggleMmpOnly(!uiState.mmpOnlyFilter) },
                            label = { Text(localizedText(lang, "Hahnemann MMP", "ہانیمن کتاب", "Hahnemann MMP")) },
                            modifier = Modifier.testTag("filter_mmp_only")
                        )
                        RemedyOrigin.entries.forEach { origin ->
                            FilterChip(
                                selected = uiState.selectedOrigin == origin,
                                onClick = {
                                    onSelectOrigin(if (uiState.selectedOrigin == origin) null else origin)
                                },
                                label = {
                                    Text(localizedText(lang, origin.labelEn, origin.labelUrduScript, origin.labelUrdu))
                                },
                                modifier = Modifier.testTag("filter_origin_${origin.name.lowercase()}")
                            )
                        }
                    }

                    Text(
                        text = localizedText(
                            lang,
                            "Showing ${uiState.filteredRemedies.size} remedies",
                            "${uiState.filteredRemedies.size} ادویات دستیاب ہیں",
                            "${uiState.filteredRemedies.size} dawaiyan dastiyab hain"
                        ),
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            if (uiState.filteredRemedies.isEmpty()) {
                item {
                    BotanicalEmptyState(
                        title = localizedText(lang, "No remedies found", "کوئی دوا نہیں ملی", "Koi dawa nahi mili"),
                        subtitle = localizedText(
                            lang,
                            "Try clearing a filter or searching another symptom like fever, bruises, or acidity.",
                            "فلٹر ہٹا کر یا کوئی دوسری علامت لکھ کر تلاش کریں۔",
                            "Search ya filter tabdeel kar ke dobara koshish karein."
                        ),
                        icon = Icons.Rounded.SearchOff
                    )
                }
            } else {
                items(uiState.filteredRemedies, key = { it.id }) { remedy ->
                    RemedyListCard(
                        remedy = remedy,
                        language = lang,
                        isFavorite = remedy.id in uiState.favoriteIds,
                        onToggleFavorite = { onToggleFavorite(remedy.id) },
                        onClick = { onOpenRemedy(remedy.id) }
                    )
                }
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }
        }
    }
}
