package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.HealthAndSafety
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.AilmentRepertoryEntry
import com.example.data.model.AppLanguage
import com.example.data.model.BodySystem
import com.example.data.repository.HomeopathyRepository
import com.example.ui.HomeoUiState
import com.example.ui.components.ApothecarySearchBar
import com.example.ui.components.BotanicalEmptyState
import com.example.ui.components.localizedText

@Composable
fun RepertoryScreen(
    uiState: HomeoUiState,
    onSearchChange: (String) -> Unit,
    onSelectSystem: (BodySystem?) -> Unit,
    onOpenRemedy: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val lang = uiState.language
    var expandedEntryId by rememberSaveable { mutableStateOf<String?>("headache_migraine") }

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
                            "Search symptoms or ailments (headache, cough, burns)…",
                            "علامت یا مرض تلاش کریں (سر درد، بخار، کھانسی)…",
                            "Alamat ya marz talash karein (bukhar, khansi, gas)…"
                        )
                    )

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        FilterChip(
                            selected = uiState.selectedSystem == null,
                            onClick = { onSelectSystem(null) },
                            label = { Text(localizedText(lang, "All Systems", "تمام اعضاء", "Tamam Aaza")) },
                            modifier = Modifier.testTag("repertory_system_all")
                        )
                        BodySystem.entries.forEach { sys ->
                            FilterChip(
                                selected = uiState.selectedSystem == sys,
                                onClick = {
                                    onSelectSystem(if (uiState.selectedSystem == sys) null else sys)
                                },
                                label = { Text(localizedText(lang, sys.titleEn, sys.titleUrduScript, sys.titleUrdu)) },
                                modifier = Modifier.testTag("repertory_system_${sys.id}")
                            )
                        }
                    }
                }
            }

            if (uiState.filteredRepertory.isEmpty()) {
                item {
                    BotanicalEmptyState(
                        title = localizedText(lang, "No matching symptoms", "کوئی علامت نہیں ملی", "Koi alamat nahi mili"),
                        subtitle = localizedText(
                            lang,
                            "Try another symptom keyword or clear the body system filter.",
                            "دوسرا لفظ لکھیں یا تمام اعضاء منتخب کریں۔",
                            "Dusra lafz likhein ya 'Tamam Aaza' chunein."
                        ),
                        icon = Icons.Rounded.HealthAndSafety
                    )
                }
            } else {
                items(uiState.filteredRepertory, key = { it.id }) { entry ->
                    val isExpanded = expandedEntryId == entry.id || uiState.filteredRepertory.size <= 2
                    RepertoryCategoryCard(
                        entry = entry,
                        language = lang,
                        expanded = isExpanded,
                        onToggleExpand = {
                            expandedEntryId = if (expandedEntryId == entry.id) null else entry.id
                        },
                        onOpenRemedy = onOpenRemedy
                    )
                }
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }
        }
    }
}

@Composable
private fun RepertoryCategoryCard(
    entry: AilmentRepertoryEntry,
    language: AppLanguage,
    expanded: Boolean,
    onToggleExpand: () -> Unit,
    onOpenRemedy: (String) -> Unit
) {
    val isRomanOrUrdu = language != AppLanguage.ENGLISH

    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("repertory_card_${entry.id}")
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onToggleExpand)
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = MaterialTheme.colorScheme.primaryContainer
                    ) {
                        Text(
                            text = localizedText(language, entry.system.titleEn, entry.system.titleUrduScript, entry.system.titleUrdu),
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = localizedText(language, entry.titleEn, entry.titleUrduScript, entry.titleUrdu),
                        style = MaterialTheme.typography.headlineSmall
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = if (isRomanOrUrdu) entry.summaryUrdu else entry.summaryEn,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Icon(
                    imageVector = if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                    contentDescription = if (expanded) "Collapse" else "Expand",
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(start = 8.dp)
                )
            }

            AnimatedVisibility(visible = expanded) {
                Column(modifier = Modifier.padding(start = 16.dp, end = 16.dp, bottom = 16.dp)) {
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                    Spacer(modifier = Modifier.height(10.dp))

                    entry.matches.forEach { match ->
                        val remedy = HomeopathyRepository.getRemedyById(match.remedyId)
                        if (remedy != null) {
                            Surface(
                                onClick = { onOpenRemedy(remedy.id) },
                                shape = RoundedCornerShape(14.dp),
                                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp)
                                    .testTag("repertory_match_${entry.id}_${remedy.id}")
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                                        ) {
                                            Text(
                                                text = if (language == AppLanguage.URDU_NASTALIQ) "${remedy.nameUrduScript} (${remedy.name})" else remedy.name,
                                                style = MaterialTheme.typography.titleSmall,
                                                fontWeight = FontWeight.Bold,
                                                color = MaterialTheme.colorScheme.primary
                                            )
                                            Surface(
                                                shape = RoundedCornerShape(6.dp),
                                                color = MaterialTheme.colorScheme.secondaryContainer
                                            ) {
                                                Text(
                                                    text = match.potency,
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                                )
                                            }
                                        }
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(
                                            text = if (isRomanOrUrdu) match.indicationUrdu else match.indicationEn,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                        contentDescription = "View ${remedy.name}",
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier
                                            .padding(start = 8.dp)
                                            .size(18.dp)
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
