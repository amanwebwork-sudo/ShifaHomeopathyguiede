package com.example.ui.screens

import android.content.Intent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.calculateZoom
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.ArrowDownward
import androidx.compose.material.icons.rounded.ArrowUpward
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.ChildCare
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Psychology
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.model.AppLanguage
import com.example.data.repository.HomeopathyRepository
import com.example.ui.ads.AdMobBannerBar
import com.example.ui.ads.AdMobManager
import com.example.ui.components.BotanicalEmptyState
import com.example.ui.components.ReadingZoomBar
import com.example.ui.components.localizedText
import com.example.ui.theme.BetterGreen
import com.example.ui.theme.BetterGreenBg
import com.example.ui.theme.NotoNastaliqUrduFamily
import com.example.ui.theme.WorseCoral
import com.example.ui.theme.WorseCoralBg

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun RemedyDetailScreen(
    remedyId: String,
    language: AppLanguage,
    textZoomScale: Float,
    isFavorite: Boolean,
    onBack: () -> Unit,
    onToggleLanguage: () -> Unit,
    onZoomIn: () -> Unit,
    onZoomOut: () -> Unit,
    onResetZoom: () -> Unit,
    onSetZoomScale: (Float) -> Unit,
    onToggleFavorite: () -> Unit,
    onRecordViewed: (String) -> Unit,
    onOpenRelatedRemedy: (String) -> Unit
) {
    val remedy = HomeopathyRepository.getRemedyById(remedyId)
    val context = LocalContext.current
    val isNastaliq = language == AppLanguage.URDU_NASTALIQ
    val isRomanOrUrdu = language != AppLanguage.ENGLISH
    var selectedSectionTab by rememberSaveable(remedyId) { mutableIntStateOf(0) }

    LaunchedEffect(remedyId) {
        if (remedy != null) {
            onRecordViewed(remedy.id)
            if (!remedy.isFirstAid) {
                AdMobManager.maybeShowInterstitialOnRemedyOpen(context)
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = if (isNastaliq && remedy != null) remedy.nameUrduScript else (remedy?.name ?: "Remedy"),
                        style = MaterialTheme.typography.headlineSmall
                    )
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("detail_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = "Navigate back"
                        )
                    }
                },
                actions = {
                    IconButton(
                        onClick = onToggleLanguage,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("detail_language_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Translate,
                            contentDescription = "Switch language"
                        )
                    }
                    if (remedy != null) {
                        IconButton(
                            onClick = onToggleFavorite,
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .testTag("detail_favorite_button")
                        ) {
                            Icon(
                                imageVector = if (isFavorite) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                                contentDescription = if (isFavorite) "Remove bookmark" else "Bookmark remedy",
                                tint = if (isFavorite) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurface
                            )
                        }
                        IconButton(
                            onClick = {
                                val shareText = buildString {
                                    append("${remedy.name} (${remedy.nameUrduScript})\n")
                                    append("Potency: ${remedy.recommendedPotency}\n\n")
                                    append("Keynote: ${localizedText(language, remedy.keynoteEn, remedy.keynoteUrduScript, remedy.keynoteUrdu)}\n\n")
                                    append("Dosage: ${if (isRomanOrUrdu) remedy.dosageAdultUrdu else remedy.dosageAdultEn}\n")
                                    append("\n— Shifa Homeopathy Guide")
                                }
                                val sendIntent = Intent(Intent.ACTION_SEND).apply {
                                    putExtra(Intent.EXTRA_TEXT, shareText)
                                    type = "text/plain"
                                }
                                context.startActivity(Intent.createChooser(sendIntent, remedy.name))
                            },
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .testTag("detail_share_button")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Share,
                                contentDescription = "Share remedy summary"
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        },
        bottomBar = {
            if (remedy != null && !remedy.isFirstAid) {
                AdMobBannerBar()
            }
        }
    ) { innerPadding ->
        if (remedy == null) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                BotanicalEmptyState(
                    title = "Remedy Not Found",
                    subtitle = "This remedy entry could not be loaded."
                )
            }
            return@Scaffold
        }

        val sectionMenu = when (language) {
            AppLanguage.URDU_NASTALIQ -> listOf("تمام", "علامات", "کمی/زیادتی", "خوراک", "متبادل")
            AppLanguage.ROMAN_URDU -> listOf("Tamam", "Alamaat", "Modalities", "Khurak", "Mutabadil")
            AppLanguage.ENGLISH -> listOf("All", "Symptoms", "Better / Worse", "Dosage", "Related")
        }

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .pointerInput(textZoomScale) {
                    awaitEachGesture {
                        awaitFirstDown(requireUnconsumed = false)
                        do {
                            val event = awaitPointerEvent()
                            val pressed = event.changes.filter { it.pressed }
                            if (pressed.size >= 2) {
                                val zoomChange = event.calculateZoom()
                                if (zoomChange != 1f) {
                                    onSetZoomScale((textZoomScale * zoomChange).coerceIn(0.85f, 1.80f))
                                    event.changes.forEach { it.consume() }
                                }
                            }
                        } while (event.changes.any { it.pressed })
                    }
                }
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 840.dp)
                    .align(Alignment.TopCenter),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Botanical Header Banner
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(188.dp)
                            .clip(RoundedCornerShape(24.dp))
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.img_remedy_botanical),
                            contentDescription = "Botanical materia medica illustration",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.matchParentSize()
                        )
                        Box(
                            modifier = Modifier
                                .matchParentSize()
                                .background(
                                    Brush.verticalGradient(
                                        colors = listOf(Color(0x280D241C), Color(0xDE0E2920))
                                    )
                                )
                        )
                        Column(
                            modifier = Modifier
                                .align(Alignment.BottomStart)
                                .padding(18.dp)
                        ) {
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    shape = CircleShape,
                                    color = MaterialTheme.colorScheme.secondary
                                ) {
                                    Text(
                                        text = remedy.recommendedPotency,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = Color.White,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                    )
                                }
                                if (remedy.mmpVolume != null) {
                                    Surface(
                                        shape = CircleShape,
                                        color = Color(0x44FFFFFF)
                                    ) {
                                        Text(
                                            text = "Hahnemann ${remedy.mmpVolume.label}",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = Color.White,
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                        )
                                    }
                                } else {
                                    Surface(
                                        shape = CircleShape,
                                        color = Color(0x44FFFFFF)
                                    ) {
                                        Text(
                                            text = localizedText(
                                                language,
                                                remedy.effectiveSource.labelEn,
                                                remedy.effectiveSource.labelUrduScript,
                                                remedy.effectiveSource.labelUrdu
                                            ),
                                            style = MaterialTheme.typography.labelSmall,
                                            color = Color.White,
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                        )
                                    }
                                }
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = remedy.name,
                                style = MaterialTheme.typography.headlineLarge,
                                color = Color.White
                            )
                            Text(
                                text = remedy.nameUrduScript,
                                fontFamily = NotoNastaliqUrduFamily,
                                fontSize = (15f * textZoomScale.coerceAtMost(1.45f)).sp,
                                lineHeight = (28f * textZoomScale.coerceAtMost(1.45f)).sp,
                                color = Color(0xFFF3EFE6)
                            )
                            Text(
                                text = "${remedy.latinName} • ${remedy.commonName}",
                                style = MaterialTheme.typography.bodySmall,
                                fontStyle = FontStyle.Italic,
                                color = Color(0xFFE3EFE9)
                            )
                        }
                    }
                }

                // Reading Text Zoom Bar (A- / % / A+ plus 2-finger pinch supported)
                item {
                    ReadingZoomBar(
                        language = language,
                        zoomScale = textZoomScale,
                        onZoomOut = onZoomOut,
                        onZoomIn = onZoomIn,
                        onResetZoom = onResetZoom
                    )
                }

                // Section Filter Menu Chips inside Detail
                item {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        sectionMenu.forEachIndexed { idx, label ->
                            FilterChip(
                                selected = selectedSectionTab == idx,
                                onClick = { selectedSectionTab = idx },
                                label = { Text(label) },
                                modifier = Modifier.testTag("detail_tab_$idx")
                            )
                        }
                    }
                }

                // Keynote & Hahnemann Proving Callout
                if (selectedSectionTab == 0 || selectedSectionTab == 1) {
                    item {
                        Surface(
                            shape = RoundedCornerShape(20.dp),
                            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.72f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text(
                                    text = localizedText(language, "Guiding Keynote", "خاص کلیدی علامت", "Khas Alamat (Keynote)"),
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = localizedText(language, remedy.keynoteEn, remedy.keynoteUrduScript, remedy.keynoteUrdu),
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                                if (remedy.provingNoteEn != null) {
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.AutoStories,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Text(
                                            text = if (isRomanOrUrdu) (remedy.provingNoteUrdu ?: remedy.provingNoteEn) else remedy.provingNoteEn,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.85f)
                                        )
                                    }
                                }
                            }
                        }
                    }

                    item {
                        Card(
                            shape = RoundedCornerShape(20.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Text(
                                    text = localizedText(language, "Primary Clinical Symptoms", "اہم جسمانی علامات", "Jismani Alamaat"),
                                    style = MaterialTheme.typography.headlineSmall
                                )
                                val symptoms = if (isRomanOrUrdu) remedy.primarySymptomsUrdu else remedy.primarySymptomsEn
                                symptoms.forEach { symptom ->
                                    Row(
                                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                                        verticalAlignment = Alignment.Top
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.CheckCircle,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier
                                                .padding(top = 2.dp)
                                                .size(18.dp)
                                        )
                                        Text(
                                            text = symptom,
                                            style = MaterialTheme.typography.bodyMedium
                                        )
                                    }
                                }
                            }
                        }
                    }

                    item {
                        Surface(
                            shape = RoundedCornerShape(18.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(16.dp),
                                horizontalArrangement = Arrangement.spacedBy(12.dp),
                                verticalAlignment = Alignment.Top
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Psychology,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.secondary
                                )
                                Column {
                                    Text(
                                        text = localizedText(language, "Mental & Emotional Picture", "ذہنی و مزاجی کیفیت", "Zehni aur Mizaji Kaifiyat"),
                                        style = MaterialTheme.typography.titleSmall
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = if (isRomanOrUrdu) remedy.mentalEmotionalUrdu else remedy.mentalEmotionalEn,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }
                }

                // Modalities: Better / Worse
                if (selectedSectionTab == 0 || selectedSectionTab == 2) {
                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Surface(
                                shape = RoundedCornerShape(18.dp),
                                color = BetterGreenBg,
                                border = BorderStroke(1.dp, BetterGreen.copy(alpha = 0.25f)),
                                modifier = Modifier.weight(1f)
                            ) {
                                Column(
                                    modifier = Modifier.padding(14.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.ArrowUpward,
                                            contentDescription = null,
                                            tint = BetterGreen,
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Text(
                                            text = localizedText(language, "Better From", "کمی / آرام", "Aaram (Better)"),
                                            style = MaterialTheme.typography.titleSmall,
                                            color = BetterGreen
                                        )
                                    }
                                    val betterList = if (isRomanOrUrdu) remedy.betterByUrdu else remedy.betterByEn
                                    betterList.forEach { item ->
                                        Text(
                                            text = "• $item",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = Color(0xFF1A3A2A)
                                        )
                                    }
                                }
                            }

                            Surface(
                                shape = RoundedCornerShape(18.dp),
                                color = WorseCoralBg,
                                border = BorderStroke(1.dp, WorseCoral.copy(alpha = 0.25f)),
                                modifier = Modifier.weight(1f)
                            ) {
                                Column(
                                    modifier = Modifier.padding(14.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.ArrowDownward,
                                            contentDescription = null,
                                            tint = WorseCoral,
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Text(
                                            text = localizedText(language, "Worse From", "زیادتی / شدت", "Izafa (Worse)"),
                                            style = MaterialTheme.typography.titleSmall,
                                            color = WorseCoral
                                        )
                                    }
                                    val worseList = if (isRomanOrUrdu) remedy.worseByUrdu else remedy.worseByEn
                                    worseList.forEach { item ->
                                        Text(
                                            text = "• $item",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = Color(0xFF471F19)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // Dosage Card
                if (selectedSectionTab == 0 || selectedSectionTab == 3) {
                    item {
                        Card(
                            shape = RoundedCornerShape(20.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Text(
                                    text = localizedText(
                                        language,
                                        "Dosage & Potency (${remedy.recommendedPotency})",
                                        "خوراک اور طاقت (${remedy.recommendedPotency})",
                                        "Khurak aur Taqat (${remedy.recommendedPotency})"
                                    ),
                                    style = MaterialTheme.typography.headlineSmall
                                )

                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                                    verticalAlignment = Alignment.Top
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Person,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                    Column {
                                        Text(
                                            text = localizedText(language, "Adults", "بالغ افراد", "Baligh (Adults)"),
                                            style = MaterialTheme.typography.labelLarge
                                        )
                                        Text(
                                            text = if (isRomanOrUrdu) remedy.dosageAdultUrdu else remedy.dosageAdultEn,
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }

                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                                    verticalAlignment = Alignment.Top
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.ChildCare,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.secondary
                                    )
                                    Column {
                                        Text(
                                            text = localizedText(language, "Children", "بچے", "Bachay (Children)"),
                                            style = MaterialTheme.typography.labelLarge
                                        )
                                        Text(
                                            text = if (isRomanOrUrdu) remedy.dosageChildUrdu else remedy.dosageChildEn,
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // Related & Complementary Remedies
                if ((selectedSectionTab == 0 || selectedSectionTab == 4) &&
                    (remedy.complementaryIds.isNotEmpty() || remedy.antidoteIds.isNotEmpty())
                ) {
                    item {
                        Card(
                            shape = RoundedCornerShape(20.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                if (remedy.complementaryIds.isNotEmpty()) {
                                    Text(
                                        text = localizedText(
                                            language,
                                            "Complementary Remedies",
                                            "معاون و مددگار ادویات",
                                            "Madadgar Dawaiyan (Complementary)"
                                        ),
                                        style = MaterialTheme.typography.titleSmall
                                    )
                                    FlowRow(
                                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                                        verticalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        remedy.complementaryIds.forEach { compId ->
                                            val comp = HomeopathyRepository.getRemedyById(compId)
                                            if (comp != null) {
                                                AssistChip(
                                                    onClick = { onOpenRelatedRemedy(comp.id) },
                                                    label = { Text(comp.name) },
                                                    colors = AssistChipDefaults.assistChipColors(
                                                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                                                        labelColor = MaterialTheme.colorScheme.onPrimaryContainer
                                                    ),
                                                    modifier = Modifier.testTag("related_chip_${comp.id}")
                                                )
                                            }
                                        }
                                    }
                                }

                                if (remedy.antidoteIds.isNotEmpty()) {
                                    Text(
                                        text = localizedText(
                                            language,
                                            "Known Antidotes",
                                            "اثر زائل کرنے والی ادویات",
                                            "Asar Kam Karne Wali (Antidotes)"
                                        ),
                                        style = MaterialTheme.typography.titleSmall
                                    )
                                    FlowRow(
                                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                                        verticalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        remedy.antidoteIds.forEach { antiId ->
                                            val anti = HomeopathyRepository.getRemedyById(antiId)
                                            if (anti != null) {
                                                AssistChip(
                                                    onClick = { onOpenRelatedRemedy(anti.id) },
                                                    label = { Text(anti.name) }
                                                )
                                            } else {
                                                AssistChip(
                                                    onClick = {},
                                                    label = { Text(antiId.replaceFirstChar { it.uppercase() }) }
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                item { Spacer(modifier = Modifier.height(16.dp)) }
            }
        }
    }
}
