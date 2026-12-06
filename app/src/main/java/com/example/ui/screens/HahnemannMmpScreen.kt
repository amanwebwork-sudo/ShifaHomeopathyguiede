package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.SearchOff
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.model.MmpVolume
import com.example.ui.HomeoUiState
import com.example.ui.components.ApothecarySearchBar
import com.example.ui.components.BotanicalEmptyState
import com.example.ui.components.RemedyListCard
import com.example.ui.components.localizedText

@Composable
fun HahnemannMmpScreen(
    uiState: HomeoUiState,
    onSearchChange: (String) -> Unit,
    onSelectVolume: (MmpVolume?) -> Unit,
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
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.72f),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.AutoStories,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                            Text(
                                text = localizedText(
                                    lang,
                                    "Dr. Samuel Hahnemann's Materia Medica Pura",
                                    "ڈاکٹر سیموئل ہانیمن کی میٹیریا میڈیکا پیورا",
                                    "Dr. Samuel Hahnemann ki Materia Medica Pura"
                                ),
                                style = MaterialTheme.typography.headlineSmall,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                        Text(
                            text = localizedText(
                                lang,
                                "Complete 6-volume classical provings (Volumes I–VI, 67 pure remedies) recorded directly from healthy human provings.",
                                "مکمل 6 جلدوں (جلد اول تا ششم، 67 مستند ادویات) پر مشتمل کلاسیکل ہومیوپیتھک خزانہ۔",
                                "Mukammal 6 jildon (Vol. I–VI, 67 mustanad dawaiyan) par mushtamil classical Hahnemannian khazana."
                            ),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.88f)
                        )
                    }
                }
            }

            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    ApothecarySearchBar(
                        query = uiState.searchQuery,
                        onQueryChange = onSearchChange,
                        placeholder = localizedText(
                            lang,
                            "Search Hahnemann MMP remedies or symptoms…",
                            "ہانیمن کی کتاب میں دوا یا علامت تلاش کریں…",
                            "Hahnemann MMP mein dawa ya alamat talash karein…"
                        )
                    )

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        FilterChip(
                            selected = uiState.selectedMmpVolume == null,
                            onClick = { onSelectVolume(null) },
                            label = {
                                Text(localizedText(lang, "All Volumes (67)", "تمام جلدیں (67)", "Tamam Jildein (67)"))
                            },
                            modifier = Modifier.testTag("mmp_volume_all")
                        )
                        MmpVolume.entries.forEach { vol ->
                            FilterChip(
                                selected = uiState.selectedMmpVolume == vol,
                                onClick = {
                                    onSelectVolume(if (uiState.selectedMmpVolume == vol) null else vol)
                                },
                                label = { Text(vol.shortCode) },
                                modifier = Modifier.testTag("mmp_volume_${vol.name.lowercase()}")
                            )
                        }
                    }

                    Text(
                        text = localizedText(
                            lang,
                            "Showing ${uiState.filteredMmpRemedies.size} classical remedies",
                            "${uiState.filteredMmpRemedies.size} مستند ادویات دستیاب ہیں",
                            "${uiState.filteredMmpRemedies.size} classical dawaiyan dastiyab hain"
                        ),
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            if (uiState.filteredMmpRemedies.isEmpty()) {
                item {
                    BotanicalEmptyState(
                        title = localizedText(lang, "No remedies matched", "کوئی دوا نہیں ملی", "Koi dawa nahi mili"),
                        subtitle = localizedText(
                            lang,
                            "Try clearing the volume filter or searching another keyword.",
                            "فلٹر ہٹا کر یا کوئی دوسرا لفظ لکھ کر تلاش کریں۔",
                            "Filter hata kar ya dusra lafz likh kar talash karein."
                        ),
                        icon = Icons.Rounded.SearchOff
                    )
                }
            } else {
                items(uiState.filteredMmpRemedies, key = { it.id }) { remedy ->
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
