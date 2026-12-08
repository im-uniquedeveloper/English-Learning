package com.example.englishapp.ui.screens

import com.example.englishapp.data.isOdia
import com.example.englishapp.data.isHinglish
import com.example.englishapp.data.OdiaTranslations

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Flight
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.englishapp.data.ImperativeSituationItem
import com.example.englishapp.data.ImperativesData
import com.example.englishapp.data.LanguageMode
import com.example.englishapp.ui.theme.AccentAmber
import com.example.englishapp.ui.theme.AccentAmberContainer
import com.example.englishapp.ui.theme.BorderLight
import com.example.englishapp.ui.theme.PrimaryBlue
import com.example.englishapp.ui.theme.PrimaryBlueDark
import com.example.englishapp.ui.theme.PrimaryContainer
import com.example.englishapp.ui.theme.SuccessGreen
import com.example.englishapp.ui.theme.SurfaceLight
import com.example.englishapp.ui.theme.TextPrimary
import com.example.englishapp.ui.theme.TextSecondary

@Composable
fun ImperativesPartBScreen(
    currentLanguageMode: LanguageMode,
    modifier: Modifier = Modifier
) {
    val isHinglish = currentLanguageMode == LanguageMode.HINGLISH
    val isOdia = currentLanguageMode == LanguageMode.ODIA
    val situations = remember { ImperativesData.realLifeSituations }
    var selectedTag by remember { mutableStateOf("ALL") }

    val filteredSituations = remember(selectedTag) {
        if (selectedTag == "ALL") situations
        else situations.filter { it.tag.equals(selectedTag, ignoreCase = true) }
    }

    Column(
        modifier = modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // ── 1. Hero Overview Card ───────────────────────────────────────────
        Card(
            modifier = Modifier.fillMaxWidth().testTag("imperatives_partb_hero_card"),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = PrimaryBlueDark),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Box(
                        modifier = Modifier.size(42.dp).clip(CircleShape).background(Color.White.copy(alpha = 0.2f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.Chat,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                    Column {
                        Text(
                            text = if (isHinglish) "Part B: vastvik batcheet aur sanvad" else if (isOdia) OdiaTranslations.getBilingualOdia("Part B: Real-Life Scenarios & Dialogues", "Part B: vastvik batcheet aur sanvad") else "Part B: Real-Life Scenarios & Dialogues",
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Text(
                            text = if (isHinglish) "ghar, office, shoping, airport aur phone par prakritik batcheet" else if (isOdia) OdiaTranslations.getBilingualOdia("Practical communication across 6 everyday contexts", "ghar, office, shoping, airport aur phone par prakritik batcheet") else "Practical communication across 6 everyday contexts",
                            fontSize = 12.sp,
                            color = Color.White.copy(alpha = 0.85f)
                        )
                    }
                }

                Text(
                    text = if (isHinglish) "dainik jeevan mein aadesh aur nivedan ka sahi santulan hi Aapki batcheet ko sabhy aur prbhavshalee bnata hai. yahan 6 vastvik sthitiyon mein vaky aur prakritik sanvad seekhen." else if (isOdia) OdiaTranslations.getBilingualOdia("Mastering the right balance of directness and courtesy across different social contexts is key to natural, fluent English communication.", "dainik jeevan mein aadesh aur nivedan ka sahi santulan hi Aapki batcheet ko sabhy aur prbhavshalee bnata hai. yahan 6 vastvik sthitiyon mein vaky aur prakritik sanvad seekhen.") else "Mastering the right balance of directness and courtesy across different social contexts is key to natural, fluent English communication.",
                    fontSize = 13.sp,
                    color = Color.White.copy(alpha = 0.95f),
                    lineHeight = 18.sp
                )
            }
        }

        // ── 2. Situational Filter Chips ─────────────────────────────────────
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(
                text = if (isHinglish) "sthiti chunen (Select Situation):" else if (isOdia) OdiaTranslations.getBilingualOdia("Filter by Context:", "sthiti chunen (Select Situation):") else "Filter by Context:",
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                color = TextSecondary
            )

            Row(
                modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChipItem(
                    label = if (isHinglish) "Sabhi (All 6)" else if (isOdia) OdiaTranslations.getBilingualOdia("All Contexts", "Sabhi (All 6)") else "All Contexts",
                    icon = Icons.Default.AutoAwesome,
                    selected = selectedTag == "ALL",
                    onClick = { selectedTag = "ALL" }
                )
                FilterChipItem(
                    label = if (isHinglish) "ghar (Home)" else if (isOdia) OdiaTranslations.getBilingualOdia("Home", "ghar (Home)") else "Home",
                    icon = Icons.Default.Home,
                    selected = selectedTag == "Home",
                    onClick = { selectedTag = "Home" }
                )
                FilterChipItem(
                    label = if (isHinglish) "karyalay (Work)" else if (isOdia) OdiaTranslations.getBilingualOdia("Workplace", "karyalay (Work)") else "Workplace",
                    icon = Icons.Default.Work,
                    selected = selectedTag == "Workplace",
                    onClick = { selectedTag = "Workplace" }
                )
                FilterChipItem(
                    label = if (isHinglish) "yatra (Travel)" else if (isOdia) OdiaTranslations.getBilingualOdia("Travel", "yatra (Travel)") else "Travel",
                    icon = Icons.Default.Flight,
                    selected = selectedTag == "Travel",
                    onClick = { selectedTag = "Travel" }
                )
                FilterChipItem(
                    label = if (isHinglish) "shoping (Shopping)" else if (isOdia) OdiaTranslations.getBilingualOdia("Shopping & Dining", "shoping (Shopping)") else "Shopping & Dining",
                    icon = Icons.Default.ShoppingBag,
                    selected = selectedTag == "Shopping",
                    onClick = { selectedTag = "Shopping" }
                )
                FilterChipItem(
                    label = if (isHinglish) "phone kol (Phone)" else if (isOdia) OdiaTranslations.getBilingualOdia("Phone Calls", "phone kol (Phone)") else "Phone Calls",
                    icon = Icons.Default.Phone,
                    selected = selectedTag == "Phone",
                    onClick = { selectedTag = "Phone" }
                )
                FilterChipItem(
                    label = if (isHinglish) "sarvajnik (Public)" else if (isOdia) OdiaTranslations.getBilingualOdia("Public & Etiquette", "sarvajnik (Public)") else "Public & Etiquette",
                    icon = Icons.Default.People,
                    selected = selectedTag == "Public",
                    onClick = { selectedTag = "Public" }
                )
            }
        }

        // ── 3. Situational Cards List ───────────────────────────────────────
        filteredSituations.forEach { item ->
            SituationCard(item = item, isHinglish = isHinglish)
        }

        Spacer(modifier = Modifier.height(28.dp))
    }
}

// ══════════════════════════════════════════════════════════════════════════
// COMPOSABLES FOR SITUATION CARDS & DIALOGUES
// ══════════════════════════════════════════════════════════════════════════

@Composable
private fun FilterChipItem(
    label: String,
    icon: ImageVector,
    selected: Boolean,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier.clip(RoundedCornerShape(20.dp)).clickable(onClick = onClick),
        color = if (selected) PrimaryBlue else SurfaceLight,
        border = BorderStroke(1.dp, if (selected) PrimaryBlue else BorderLight),
        shape = RoundedCornerShape(20.dp)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (selected) Color.White else TextSecondary,
                modifier = Modifier.size(15.dp)
            )
            Text(
                text = label,
                fontSize = 12.sp,
                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                color = if (selected) Color.White else TextPrimary
            )
        }
    }
}

@Composable
private fun SituationCard(
    item: ImperativeSituationItem,
    isHinglish: Boolean
) {
    Card(
        modifier = Modifier.fillMaxWidth().testTag("imperative_situation_${item.id}"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, BorderLight),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (isHinglish) item.situationNameHi else if (isOdia) OdiaTranslations.getBilingualOdia(item.situationNameEn, item.situationNameHi) else item.situationNameEn,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryBlueDark
                    )
                    Text(
                        text = if (isHinglish) item.contextDescriptionHi else if (isOdia) OdiaTranslations.getBilingualOdia(item.contextDescriptionEn, item.contextDescriptionHi) else item.contextDescriptionEn,
                        fontSize = 11.5.sp,
                        color = TextSecondary,
                        lineHeight = 15.sp
                    )
                }

                Box(
                    modifier = Modifier.clip(RoundedCornerShape(8.dp)).background(PrimaryContainer).padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = item.tag,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryBlueDark
                    )
                }
            }

            HorizontalDivider(color = BorderLight)

            // Section 1: Practical Sentence Examples
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = if (isHinglish) "📌 upyogee vaky v paitarn (Common Phrases):" else if (isOdia) OdiaTranslations.getBilingualOdia("📌 Core Phrases Used in This Setting:", "📌 upyogee vaky v paitarn (Common Phrases):") else "📌 Core Phrases Used in This Setting:",
                    fontSize = 12.5.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )

                item.examples.forEach { ex ->
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(10.dp),
                        color = SurfaceLight,
                        border = BorderStroke(1.dp, BorderLight)
                    ) {
                        Column(
                            modifier = Modifier.padding(10.dp),
                            verticalArrangement = Arrangement.spacedBy(3.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "• \"${ex.sentenceEn}\"",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = PrimaryBlueDark,
                                    modifier = Modifier.weight(1f)
                                )
                                Box(
                                    modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(PrimaryBlue.copy(alpha = 0.1f)).padding(horizontal = 6.dp, vertical = 2.dp)
                                ) {
                                    Text(
                                        text = ex.patternUsed,
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = PrimaryBlue
                                    )
                                }
                            }

                            Text(
                                text = if (isHinglish) ex.sentenceHi else if (isOdia) OdiaTranslations.getTranslation(ex.sentenceEn, ex.sentenceHi) else "",
                                fontSize = 11.5.sp,
                                color = TextSecondary
                            )

                            Text(
                                text = if (isHinglish) "💡 ton: ${ex.toneNoteHi}" else if (isOdia) OdiaTranslations.getBilingualOdia("💡 Tone: ${ex.toneNoteEn}", "💡 ton: ${ex.toneNoteHi}") else "💡 Tone: ${ex.toneNoteEn}",
                                fontSize = 11.sp,
                                color = TextSecondary
                            )
                        }
                    }
                }
            }

            // Section 2: Mini Dialogue Box
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = if (isHinglish) "💬 prakritik lghu sanvad (Mini Dialogue):" else if (isOdia) OdiaTranslations.getBilingualOdia("💬 Natural Mini Dialogue:", "💬 prakritik lghu sanvad (Mini Dialogue):") else "💬 Natural Mini Dialogue:",
                    fontSize = 12.5.sp,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryBlueDark
                )

                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    color = Color(0xFFF8FAFC),
                    border = BorderStroke(1.dp, Color(0xFFE2E8F0))
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = "🎬 ${if (isHinglish) item.dialogue.titleHi else if (isOdia) OdiaTranslations.getBilingualOdia(item.dialogue.titleEn, item.dialogue.titleHi) else item.dialogue.titleEn}",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = PrimaryBlueDark
                        )

                        // Line A
                        DialogueBubble(
                            speaker = item.dialogue.speakerA,
                            lineEn = item.dialogue.lineAEn,
                            lineHi = item.dialogue.lineAHi,
                            isPrimarySpeaker = true
                        )

                        // Line B
                        DialogueBubble(
                            speaker = item.dialogue.speakerB,
                            lineEn = item.dialogue.lineBEn,
                            lineHi = item.dialogue.lineBHi,
                            isPrimarySpeaker = false
                        )

                        // Line A2 (Optional)
                        if (item.dialogue.speakerA2!= null && item.dialogue.lineA2En!= null) {
                            DialogueBubble(
                                speaker = item.dialogue.speakerA2,
                                lineEn = item.dialogue.lineA2En,
                                lineHi = item.dialogue.lineA2Hi?: "",
                                isPrimarySpeaker = true
                            )
                        }

                        // Dialogue Takeaway
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(8.dp),
                            color = AccentAmberContainer.copy(alpha = 0.45f),
                            border = BorderStroke(1.dp, AccentAmber.copy(alpha = 0.35f))
                        ) {
                            Row(
                                modifier = Modifier.padding(8.dp),
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalAlignment = Alignment.Top
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Lightbulb,
                                    contentDescription = null,
                                    tint = AccentAmber,
                                    modifier = Modifier.size(15.dp)
                                )
                                Text(
                                    text = if (isHinglish) "batcheet ki seekh: ${item.dialogue.takeawayHi}" else if (isOdia) OdiaTranslations.getBilingualOdia("Fluency Tip: ${item.dialogue.takeawayEn}", "batcheet ki seekh: ${item.dialogue.takeawayHi}") else "Fluency Tip: ${item.dialogue.takeawayEn}",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = TextPrimary,
                                    lineHeight = 15.sp
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun DialogueBubble(
    speaker: String,
    lineEn: String,
    lineHi: String,
    isPrimarySpeaker: Boolean
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (isPrimarySpeaker) Arrangement.Start else Arrangement.End
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(0.92f).clip(RoundedCornerShape(10.dp)).background(if (isPrimarySpeaker) PrimaryContainer.copy(alpha = 0.4f) else Color.White).border(
                    1.dp,
                    if (isPrimarySpeaker) PrimaryBlue.copy(alpha = 0.2f) else BorderLight,
                    RoundedCornerShape(10.dp)
                ).padding(10.dp),
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                text = speaker,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = if (isPrimarySpeaker) PrimaryBlueDark else SuccessGreen
            )
            Text(
                text = lineEn,
                fontSize = 12.5.sp,
                fontWeight = FontWeight.Medium,
                color = TextPrimary
            )
            Text(
                text = if (isHinglish) lineHi else if (isOdia) OdiaTranslations.getTranslation(lineEn, lineHi) else "",
                fontSize = 11.sp,
                color = TextSecondary
            )
        }
    }
}
