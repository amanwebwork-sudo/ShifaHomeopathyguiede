package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.HealthAndSafety
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.MedicalServices
import androidx.compose.material.icons.rounded.Science
import androidx.compose.material.icons.rounded.Spa
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.model.AppLanguage
import com.example.data.model.BodySystem
import com.example.data.model.HomeopathyRemedy
import com.example.data.repository.HomeopathyRepository
import com.example.ui.HomeoUiState
import com.example.ui.components.ApothecarySearchBar
import com.example.ui.components.BotanicalDividerOrnament
import com.example.ui.components.localizedText
import com.example.ui.navigation.Routes
import com.example.ui.theme.LocalReadingZoomScale
import com.example.ui.theme.NotoNastaliqUrduFamily

private data class QuickMenuCardData(
    val route: String,
    val titleEn: String,
    val titleUrduScript: String,
    val titleRomanUrdu: String,
    val subtitleEn: String,
    val subtitleUrduScript: String,
    val subtitleRomanUrdu: String,
    val badgeText: String,
    val icon: ImageVector,
    val accentTint: Boolean,
    val testTag: String
)

@Composable
fun HomeMenuScreen(
    uiState: HomeoUiState,
    onSearchChange: (String) -> Unit,
    onNavigateRoute: (String) -> Unit,
    onOpenSystemRepertory: (BodySystem) -> Unit,
    onOpenRemedy: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val lang = uiState.language

    val quickMenuItems = listOf(
        QuickMenuCardData(
            route = Routes.HAHNEMANN_MMP,
            titleEn = "Hahnemann MMP",
            titleUrduScript = "ہانیمن میٹیریا میڈیکا",
            titleRomanUrdu = "Hahnemann MMP",
            subtitleEn = "67 remedies • Vols I–VI",
            subtitleUrduScript = "67 ادویات • جلد اول تا ششم",
            subtitleRomanUrdu = "67 dawaiyan • Vol I–VI",
            badgeText = "Pura",
            icon = Icons.Rounded.AutoStories,
            accentTint = false,
            testTag = "menu_tile_hahnemann_mmp"
        ),
        QuickMenuCardData(
            route = Routes.MATERIA_MEDICA,
            titleEn = "All Remedies",
            titleUrduScript = "تمام ادویات",
            titleRomanUrdu = "Tamam Dawaiyan",
            subtitleEn = "${HomeopathyRepository.allRemedies.size} remedies A–Z",
            subtitleUrduScript = "${HomeopathyRepository.allRemedies.size} ادویات کی فہرست",
            subtitleRomanUrdu = "${HomeopathyRepository.allRemedies.size} dawaiyan A–Z",
            badgeText = "A–Z",
            icon = Icons.AutoMirrored.Rounded.MenuBook,
            accentTint = true,
            testTag = "menu_tile_materia_medica"
        ),
        QuickMenuCardData(
            route = Routes.REPERTORY,
            titleEn = "Symptom Menu",
            titleUrduScript = "علامات مینو",
            titleRomanUrdu = "Alamaat Menu",
            subtitleEn = "8 body systems",
            subtitleUrduScript = "بیماریوں کے مطابق",
            subtitleRomanUrdu = "Bimari ke mutabiq",
            badgeText = "8 Systems",
            icon = Icons.Rounded.HealthAndSafety,
            accentTint = true,
            testTag = "menu_tile_repertory"
        ),
        QuickMenuCardData(
            route = Routes.POTENCY_GUIDE,
            titleEn = "Potency & Dosage",
            titleUrduScript = "طاقت اور خوراک",
            titleRomanUrdu = "Taqat aur Khurak",
            subtitleEn = "Q, 6X, 30C, 200C, 1M",
            subtitleUrduScript = "طاقتوں کی مکمل گائیڈ",
            subtitleRomanUrdu = "Q, 6X, 30C, 200C",
            badgeText = "Guide",
            icon = Icons.Rounded.Science,
            accentTint = false,
            testTag = "menu_tile_potency"
        ),
        QuickMenuCardData(
            route = Routes.FIRST_AID,
            titleEn = "First Aid Kit",
            titleUrduScript = "فرسٹ ایڈ کٹ",
            titleRomanUrdu = "First Aid Kit",
            subtitleEn = "Burns, cuts, stings",
            subtitleUrduScript = "چوٹ، جلنا اور زخم",
            subtitleRomanUrdu = "Chot, jalna, katna",
            badgeText = "Urgent",
            icon = Icons.Rounded.MedicalServices,
            accentTint = false,
            testTag = "menu_tile_first_aid"
        ),
        QuickMenuCardData(
            route = Routes.TISSUE_SALTS,
            titleEn = "12 Tissue Salts",
            titleUrduScript = "12 ٹشو سالٹس",
            titleRomanUrdu = "Biochemic Salts",
            subtitleEn = "Schüssler #1–#12",
            subtitleUrduScript = "بائیوکیمک نمکیات",
            subtitleRomanUrdu = "12 Namkiyat #1–#12",
            badgeText = "6X / 12X",
            icon = Icons.Rounded.Spa,
            accentTint = true,
            testTag = "menu_tile_tissue_salts"
        )
    )

    val featuredRemedies: List<HomeopathyRemedy> = if (uiState.recentRemedies.isNotEmpty()) {
        uiState.recentRemedies
    } else {
        listOfNotNull(
            HomeopathyRepository.getRemedyById("arnica"),
            HomeopathyRepository.getRemedyById("aconite"),
            HomeopathyRepository.getRemedyById("nux_vomica"),
            HomeopathyRepository.getRemedyById("china"),
            HomeopathyRepository.getRemedyById("carbo_vegetabilis"),
            HomeopathyRepository.getRemedyById("sulphur")
        )
    }

    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val columns = if (maxWidth >= 600.dp) 3 else 2

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 840.dp)
                .align(Alignment.TopCenter),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            // Hero Banner
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(194.dp)
                        .clip(RoundedCornerShape(24.dp))
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.img_hero_apothecary),
                        contentDescription = "Homeopathy apothecary tincture bottles and globules",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.matchParentSize()
                    )
                    Box(
                        modifier = Modifier
                            .matchParentSize()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(
                                        Color(0x330F2920),
                                        Color(0xDE102A21)
                                    )
                                )
                            )
                    )
                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(20.dp)
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = Color(0x33FFFFFF)
                        ) {
                            Text(
                                text = localizedText(
                                    lang,
                                    "MMP, Chronic Diseases & Boericke • ${HomeopathyRepository.allRemedies.size} Remedies",
                                    "ہانیمن، امراضِ مزمنہ و بوریک • ${HomeopathyRepository.allRemedies.size} ادویات",
                                    "Hahnemann, Chronic & Boericke • ${HomeopathyRepository.allRemedies.size} Dawaiyan"
                                ),
                                style = MaterialTheme.typography.labelSmall,
                                color = Color(0xFFF3F8F5),
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = localizedText(
                                lang,
                                "Shifa Homeopathy Guide",
                                "شفا ہومیوپیتھی گائیڈ",
                                "Shifa Homeopathy Guide"
                            ),
                            style = MaterialTheme.typography.headlineMedium,
                            color = Color.White
                        )
                        if (lang != AppLanguage.URDU_NASTALIQ) {
                            val zoom = LocalReadingZoomScale.current
                            Text(
                                text = "شفا ہومیوپیتھی گائیڈ — مکمل کلاسیکل میٹیریا میڈیکا",
                                fontFamily = NotoNastaliqUrduFamily,
                                fontSize = (13f * zoom.coerceAtMost(1.35f)).sp,
                                lineHeight = (24f * zoom.coerceAtMost(1.35f)).sp,
                                color = Color(0xFFE5F0EB)
                            )
                        }
                    }
                }
            }

            // Quick Search Input
            item {
                ApothecarySearchBar(
                    query = uiState.searchQuery,
                    onQueryChange = onSearchChange,
                    placeholder = localizedText(
                        lang,
                        "Search remedy or symptom (fever, arnica, china)…",
                        "دوا یا علامت تلاش کریں (بخار، آرنیکا، کھانسی)…",
                        "Dawa ya alamat talash karein (bukhar, arnica)…"
                    )
                )
            }

            // Live Quick Search Results
            if (uiState.searchQuery.isNotBlank()) {
                item {
                    QuickSearchPreviewSection(
                        query = uiState.searchQuery,
                        results = uiState.filteredRemedies.take(5),
                        language = lang,
                        onOpenRemedy = onOpenRemedy,
                        onSeeAll = { onNavigateRoute(Routes.MATERIA_MEDICA) }
                    )
                }
            }

            // Main Menu Section Header
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = localizedText(lang, "Apothecary Menus", "مرکزی مینو", "Asaan Menus"),
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Text(
                            text = localizedText(
                                lang,
                                "Hahnemann's 6-volume Materia Medica Pura, repertory & kits",
                                "ہانیمن کی 6 جلدیں، علامات مینو، طاقت اور فرسٹ ایڈ",
                                "Hahnemann ki 6 jildein, alamaat, taqat aur kits"
                            ),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Surface(
                        onClick = { onNavigateRoute(Routes.FAVORITES) },
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.secondaryContainer,
                        modifier = Modifier.testTag("home_saved_pill")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Bookmark,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSecondaryContainer,
                                modifier = Modifier.size(15.dp)
                            )
                            Text(
                                text = "${uiState.favoriteIds.size}",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            // Menu Grid
            item {
                val rows = quickMenuItems.chunked(columns)
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    rows.forEach { rowItems ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            rowItems.forEach { card ->
                                QuickMenuTile(
                                    data = card,
                                    language = lang,
                                    onClick = { onNavigateRoute(card.route) },
                                    modifier = Modifier.weight(1f)
                                )
                            }
                            if (rowItems.size < columns) {
                                repeat(columns - rowItems.size) {
                                    Spacer(modifier = Modifier.weight(1f))
                                }
                            }
                        }
                    }
                }
            }

            // Symptom Quick-Jump Strip
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = localizedText(lang, "Quick Symptom Menus", "بیماریوں کے فوری مینو", "Bimariyon ke Quick Menus"),
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        BodySystem.entries.forEach { system ->
                            FilterChip(
                                selected = false,
                                onClick = { onOpenSystemRepertory(system) },
                                label = {
                                    Text(
                                        text = localizedText(lang, system.titleEn, system.titleUrduScript, system.titleUrdu),
                                        style = MaterialTheme.typography.labelLarge
                                    )
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    containerColor = MaterialTheme.colorScheme.surface,
                                    labelColor = MaterialTheme.colorScheme.onSurface
                                ),
                                border = FilterChipDefaults.filterChipBorder(
                                    enabled = true,
                                    selected = false,
                                    borderColor = MaterialTheme.colorScheme.outlineVariant
                                ),
                                modifier = Modifier.testTag("home_system_chip_${system.id}")
                            )
                        }
                    }
                }
            }

            item { BotanicalDividerOrnament() }

            // Featured / Recently Viewed Remedies Carousel
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = if (uiState.recentRemedies.isNotEmpty()) {
                                localizedText(lang, "Recently Viewed", "حال ہی میں دیکھی گئی", "Haal hi mein dekhi gayi")
                            } else {
                                localizedText(lang, "Hahnemann's Polychrests", "ہانیمن کی خاص ادویات", "Khas Hahnemann Dawaiyan")
                            },
                            style = MaterialTheme.typography.titleMedium
                        )
                        Surface(
                            onClick = { onNavigateRoute(Routes.HAHNEMANN_MMP) },
                            shape = CircleShape,
                            color = Color.Transparent,
                            modifier = Modifier.testTag("home_view_all_remedies")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = localizedText(lang, "View MMP", "سب دیکھیں", "Sab Dekhein"),
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                    }

                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(featuredRemedies, key = { it.id }) { remedy ->
                            FeaturedRemedyCompactCard(
                                remedy = remedy,
                                language = lang,
                                onClick = { onOpenRemedy(remedy.id) }
                            )
                        }
                    }
                }
            }

            // Educational Disclaimer Card
            item {
                Surface(
                    onClick = { onNavigateRoute(Routes.DISCLAIMER) },
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.28f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("home_disclaimer_card")
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Info,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.size(26.dp)
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = localizedText(lang, "Dosage Rules & Medical Notice", "دوا لینے کے اصول اور طبی ہدایات", "Dawa Khane ke Usool aur Hidayat"),
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                            Text(
                                text = localizedText(
                                    lang,
                                    "Avoid coffee/mint 20 min around doses. Educational reference only — consult a physician for serious illness.",
                                    "کافی اور پودینے سے 20 منٹ پرہیز کریں۔ یہ صرف معلوماتی گائیڈ ہے؛ سنجیدہ مرض میں ڈاکٹر سے مشورہ کریں۔",
                                    "Coffee aur mint se 20 min parhez karein. Yeh maloomati guide hai; sanjeeda marz mein doctor se mashwara karein."
                                ),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.85f)
                            )
                        }
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }
        }
    }
}

@Composable
private fun QuickMenuTile(
    data: QuickMenuCardData,
    language: AppLanguage,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val containerColor = if (data.accentTint) {
        MaterialTheme.colorScheme.surfaceVariant
    } else {
        MaterialTheme.colorScheme.surface
    }
    val iconContainer = if (data.accentTint) {
        MaterialTheme.colorScheme.secondaryContainer
    } else {
        MaterialTheme.colorScheme.primaryContainer
    }
    val iconTint = if (data.accentTint) {
        MaterialTheme.colorScheme.onSecondaryContainer
    } else {
        MaterialTheme.colorScheme.onPrimaryContainer
    }

    Card(
        modifier = modifier
            .clip(RoundedCornerShape(20.dp))
            .clickable(onClick = onClick)
            .testTag(data.testTag),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = containerColor),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(iconContainer),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = data.icon,
                        contentDescription = null,
                        tint = iconTint,
                        modifier = Modifier.size(24.dp)
                    )
                }
                Surface(
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.background
                ) {
                    Text(
                        text = data.badgeText,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }

            Column {
                Text(
                    text = localizedText(language, data.titleEn, data.titleUrduScript, data.titleRomanUrdu),
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = localizedText(language, data.subtitleEn, data.subtitleUrduScript, data.subtitleRomanUrdu),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
private fun FeaturedRemedyCompactCard(
    remedy: HomeopathyRemedy,
    language: AppLanguage,
    onClick: () -> Unit
) {
    val isNastaliq = language == AppLanguage.URDU_NASTALIQ

    Card(
        modifier = Modifier
            .width(228.dp)
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onClick)
            .testTag("featured_remedy_${remedy.id}"),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = MaterialTheme.colorScheme.primaryContainer
                ) {
                    Text(
                        text = remedy.mmpVolume?.shortCode ?: remedy.recommendedPotency,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(16.dp)
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = if (isNastaliq) remedy.nameUrduScript else remedy.name,
                style = MaterialTheme.typography.titleMedium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            val zoom = LocalReadingZoomScale.current
            Text(
                text = if (isNastaliq) remedy.name else remedy.nameUrduScript,
                fontFamily = if (!isNastaliq) NotoNastaliqUrduFamily else MaterialTheme.typography.labelSmall.fontFamily,
                fontSize = (12f * zoom.coerceAtMost(1.4f)).sp,
                lineHeight = (22f * zoom.coerceAtMost(1.4f)).sp,
                color = MaterialTheme.colorScheme.secondary
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = localizedText(language, remedy.keynoteEn, remedy.keynoteUrduScript, remedy.romanUrduSummary),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun QuickSearchPreviewSection(
    query: String,
    results: List<HomeopathyRemedy>,
    language: AppLanguage,
    onOpenRemedy: (String) -> Unit,
    onSeeAll: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.3f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = localizedText(lang = language, en = "Matches for \"$query\"", urduScript = "\"$query\" کے نتائج", romanUrdu = "\"$query\" ke nataij"),
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary
                )
                if (results.isNotEmpty()) {
                    Text(
                        text = localizedText(language, "Open in Remedies →", "تمام دیکھیں ←", "Materia Medica mein dekhein →"),
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .clickable(onClick = onSeeAll)
                            .padding(horizontal = 6.dp, vertical = 4.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            if (results.isEmpty()) {
                Text(
                    text = localizedText(
                        language,
                        "No remedies matched. Try fever, headache, arnica, or cough.",
                        "کوئی دوا نہیں ملی۔ کوئی اور لفظ لکھ کر کوشش کریں۔",
                        "Koi dawa nahi mili. Kuch aur likh kar dekhein."
                    ),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            } else {
                results.forEach { remedy ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .clickable { onOpenRemedy(remedy.id) }
                            .padding(horizontal = 8.dp, vertical = 10.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = if (language == AppLanguage.URDU_NASTALIQ) "${remedy.nameUrduScript} (${remedy.name})" else remedy.name,
                                style = MaterialTheme.typography.titleSmall
                            )
                            Text(
                                text = localizedText(language, remedy.keynoteEn, remedy.keynoteUrduScript, remedy.romanUrduSummary),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = remedy.recommendedPotency,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }
    }
}

private fun localizedText(lang: AppLanguage, en: String, urduScript: String, romanUrdu: String): String =
    com.example.ui.components.localizedText(lang, en, urduScript, romanUrdu)
