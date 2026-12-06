package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.HealthAndSafety
import androidx.compose.material.icons.rounded.LocalHospital
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.AppLanguage
import com.example.data.repository.HomeopathyRepository
import com.example.ui.HomeoUiState
import com.example.ui.components.BotanicalEmptyState
import com.example.ui.components.RemedyListCard

@Composable
fun FirstAidKitScreen(
    uiState: HomeoUiState,
    onOpenRemedy: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val lang = uiState.language
    val isRomanOrUrdu = lang != AppLanguage.ENGLISH

    Box(modifier = modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 840.dp)
                .align(Alignment.TopCenter),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(172.dp)
                        .clip(RoundedCornerShape(22.dp))
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.img_kit_first_aid),
                        contentDescription = "Wooden homeopathic first aid remedy box",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.matchParentSize()
                    )
                    Box(
                        modifier = Modifier
                            .matchParentSize()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(Color(0x22000000), Color(0xCC122B22))
                                )
                            )
                    )
                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(18.dp)
                    ) {
                        Text(
                            text = com.example.ui.components.localizedText(
                                lang,
                                "First Aid Home Kit",
                                "فرسٹ ایڈ ایمرجنسی کٹ",
                                "Emergency First Aid Menu"
                            ),
                            style = MaterialTheme.typography.headlineMedium,
                            color = Color.White
                        )
                        Text(
                            text = com.example.ui.components.localizedText(
                                lang,
                                "Acute care reference for bumps, burns, cuts & stings",
                                "چوٹ، جلنے، کاٹنے اور اچانک تکلیف میں فوری رہنمائی",
                                "Chot, jalna, katna aur achanak takleef mein fori madad"
                            ),
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFFE4EFEA)
                        )
                    }
                }
            }

            items(uiState.firstAidScenarios, key = { it.id }) { scenario ->
                val primary = HomeopathyRepository.getRemedyById(scenario.primaryRemedyId)
                val backup = HomeopathyRepository.getRemedyById(scenario.backupRemedyId)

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
                            text = if (isRomanOrUrdu) scenario.titleUrdu else scenario.titleEn,
                            style = MaterialTheme.typography.headlineSmall
                        )

                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.45f)
                        ) {
                            Row(
                                modifier = Modifier.padding(10.dp),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.LocalHospital,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.error,
                                    modifier = Modifier.size(18.dp)
                                )
                                Text(
                                    text = if (isRomanOrUrdu) scenario.urgencyNoteUrdu else scenario.urgencyNoteEn,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }

                        val steps = if (isRomanOrUrdu) scenario.actionStepsUrdu else scenario.actionStepsEn
                        steps.forEach { step ->
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.Top
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.CheckCircle,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier
                                        .padding(top = 2.dp)
                                        .size(16.dp)
                                )
                                Text(
                                    text = step,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            if (primary != null) {
                                Surface(
                                    onClick = { onOpenRemedy(primary.id) },
                                    shape = RoundedCornerShape(12.dp),
                                    color = MaterialTheme.colorScheme.primaryContainer,
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag("first_aid_primary_${scenario.id}")
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = com.example.ui.components.localizedText(lang, "Primary", "پہلی دوا", "Pehli Dawa"),
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.onPrimaryContainer
                                            )
                                            Text(
                                                text = if (lang == AppLanguage.URDU_NASTALIQ) primary.nameUrduScript else primary.name,
                                                style = MaterialTheme.typography.labelLarge,
                                                fontWeight = FontWeight.Bold,
                                                color = MaterialTheme.colorScheme.onPrimaryContainer
                                            )
                                        }
                                        Icon(
                                            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                            modifier = Modifier.size(16.dp)
                                        )
                                    }
                                }
                            }
                            if (backup != null) {
                                Surface(
                                    onClick = { onOpenRemedy(backup.id) },
                                    shape = RoundedCornerShape(12.dp),
                                    color = MaterialTheme.colorScheme.secondaryContainer,
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag("first_aid_backup_${scenario.id}")
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = com.example.ui.components.localizedText(lang, "Support", "متبادل", "Mutabadil"),
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.onSecondaryContainer
                                            )
                                            Text(
                                                text = if (lang == AppLanguage.URDU_NASTALIQ) backup.nameUrduScript else backup.name,
                                                style = MaterialTheme.typography.labelLarge,
                                                fontWeight = FontWeight.Bold,
                                                color = MaterialTheme.colorScheme.onSecondaryContainer
                                            )
                                        }
                                        Icon(
                                            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.onSecondaryContainer,
                                            modifier = Modifier.size(16.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }
        }
    }
}

@Composable
fun TissueSaltsScreen(
    uiState: HomeoUiState,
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
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = com.example.ui.components.localizedText(
                                lang,
                                "Schüssler's 12 Biochemic Tissue Salts",
                                "ڈاکٹر شسلر کے 12 بائیوکیمک ٹشو سالٹس",
                                "Dr. Schüssler ke 12 Biochemic Salts"
                            ),
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = com.example.ui.components.localizedText(
                                lang,
                                "Twelve foundational mineral cell salts prepared in 6X or 12X decimal potencies for gentle tissue support.",
                                "جسم کے خلیوں کے بنیادی معدنی نمکیات جو عموماً 6X یا 12X طاقت میں لیے جاتے ہیں۔",
                                "Jism ke khuliyon (cells) ke bunyadi madani namkiyat jo aam taur par 6X ya 12X taqat mein liye jate hain."
                            ),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.85f)
                        )
                    }
                }
            }

            items(uiState.tissueSalts, key = { it.id }) { salt ->
                RemedyListCard(
                    remedy = salt,
                    language = lang,
                    isFavorite = salt.id in uiState.favoriteIds,
                    onToggleFavorite = { onToggleFavorite(salt.id) },
                    onClick = { onOpenRemedy(salt.id) }
                )
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }
        }
    }
}

@Composable
fun FavoritesScreen(
    uiState: HomeoUiState,
    onToggleFavorite: (String) -> Unit,
    onOpenRemedy: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val lang = uiState.language
    val favorites = uiState.favoriteRemedies

    Box(modifier = modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 840.dp)
                .align(Alignment.TopCenter),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (favorites.isEmpty()) {
                item {
                    BotanicalEmptyState(
                        title = com.example.ui.components.localizedText(
                            lang,
                            "Your Saved Kit is Empty",
                            "ابھی کوئی دوا محفوظ نہیں",
                            "Abhi koi dawa mahfooz nahi"
                        ),
                        subtitle = com.example.ui.components.localizedText(
                            lang,
                            "Tap the bookmark icon on any remedy to build your personal home reference kit.",
                            "کسی بھی دوا پر بک مارک آئیکن دبا کر اپنی ذاتی گھریلو فہرست بنائیں۔",
                            "Kisi bhi dawa par bookmark icon daba kar apna zaati gharailu box banayein."
                        ),
                        icon = Icons.Rounded.BookmarkBorder
                    )
                }
            } else {
                item {
                    Text(
                        text = com.example.ui.components.localizedText(
                            lang,
                            "${favorites.size} saved remedies in your kit",
                            "${favorites.size} محفوظ شدہ ادویات",
                            "${favorites.size} mahfooz dawaiyan"
                        ),
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                items(favorites, key = { it.id }) { remedy ->
                    RemedyListCard(
                        remedy = remedy,
                        language = lang,
                        isFavorite = true,
                        onToggleFavorite = { onToggleFavorite(remedy.id) },
                        onClick = { onOpenRemedy(remedy.id) }
                    )
                }
            }
            item { Spacer(modifier = Modifier.height(12.dp)) }
        }
    }
}

@Composable
fun DisclaimerRulesScreen(
    uiState: HomeoUiState,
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
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.6f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Shield,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.secondary
                            )
                            Text(
                                text = com.example.ui.components.localizedText(
                                    lang,
                                    "Educational Medical Disclaimer",
                                    "ضروری طبی انتباہ",
                                    "Zaroori Medical Notice"
                                ),
                                style = MaterialTheme.typography.headlineSmall,
                                color = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                        }
                        Text(
                            text = com.example.ui.components.localizedText(
                                lang,
                                "Shifa Homeopathy Guide is an educational Materia Medica Pura and symptom reference guide. It does not replace professional medical diagnosis, emergency care, or advice from a qualified physician or registered homeopath. Always seek urgent care for high persistent fevers, breathing difficulty, chest pain, severe trauma, or pregnancy complications.",
                                "شفا ہومیوپیتھی گائیڈ صرف ایک تعلیمی اور معلوماتی میٹیریا میڈیکا گائیڈ ہے۔ یہ کسی مستند ڈاکٹر یا ہومیوپیتھک معالج کے مشورے کا متبادل نہیں۔ شدید بخار، سانس کی تکلیف یا ایمرجنسی میں فوراً اسپتال سے رجوع کریں۔",
                                "Shifa Homeopathy Guide sirf ek taleemi aur maloomati Materia Medica guide hai. Yeh kisi mustanad doctor ya homeopathic tabeeb ke ilaj ya tashkhees ka mutabadil nahi hai. Sanjeeda, purani ya emergency halat mein foran qareebi hospital ya doctor se ruju karein."
                            ),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    }
                }
            }

            item {
                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.HealthAndSafety,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = com.example.ui.components.localizedText(
                                    lang,
                                    "Storage & Antidote Guidelines",
                                    "دواؤں کی حفاظت اور پرہیز",
                                    "Antidotes aur Hifazat ke Usool"
                                ),
                                style = MaterialTheme.typography.headlineSmall
                            )
                        }

                        val tips = when (lang) {
                            AppLanguage.URDU_NASTALIQ -> listOf(
                                "کافور، پودینہ (مینتھول) اور تیز کافی ہومیوپیتھک دوا کے اثر کو کم کر سکتے ہیں۔",
                                "دوا لینے سے 20 منٹ پہلے اور بعد منہ بالکل صاف رکھیں۔",
                                "دواؤں کو تیز دھوپ، گرمی اور تیز خوشبو والی چیزوں سے دور رکھیں۔",
                                "ایک وقت میں ایک ہی مناسب دوا استعمال کریں اور بہتری پر وقفہ بڑھا دیں۔"
                            )
                            AppLanguage.ROMAN_URDU -> listOf(
                                "Camphor (kafoor), menthol, peppermint aur tez coffee homeopathic dawa ke asar ko kam kar sakte hain.",
                                "Dawa khane se pehle aur baad 20 minute munh saaf rakhein.",
                                "Dawa ko TV, mobile router, dhoop aur tez khushbuon se door rakhein.",
                                "Ek waqt mein ek hi munasib dawa chunein aur asar ka intezar karein."
                            )
                            AppLanguage.ENGLISH -> listOf(
                                "Strong aromatics like camphor, menthol, peppermint, and strong coffee may interfere with sensitive remedies.",
                                "Keep a 20-minute clean-mouth window before and after placing globules or tablets under your tongue.",
                                "Store remedies in a cool, dark cabinet away from direct sunlight and strong essential oils.",
                                "Select one well-matched remedy at a time and pause dosing as soon as sustained improvement appears."
                            )
                        }

                        tips.forEach { tip ->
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
                                    text = tip,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                        }
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }
        }
    }
}
