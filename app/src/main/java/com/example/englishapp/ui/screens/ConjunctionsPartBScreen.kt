package com.example.englishapp.ui.screens

import com.example.englishapp.data.isOdia
import com.example.englishapp.data.isHinglish
import com.example.englishapp.data.OdiaTranslations

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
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
import androidx.compose.material.icons.filled.Business
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.ShoppingBag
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
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.englishapp.data.ConjunctionSituationItem
import com.example.englishapp.data.ConjunctionsData
import com.example.englishapp.data.LanguageMode
import com.example.englishapp.ui.theme.AccentAmber
import com.example.englishapp.ui.theme.AccentAmberContainer
import com.example.englishapp.ui.theme.BorderLight
import com.example.englishapp.ui.theme.PrimaryBlue
import com.example.englishapp.ui.theme.PrimaryBlueDark
import com.example.englishapp.ui.theme.PrimaryBlueLight
import com.example.englishapp.ui.theme.PrimaryContainer
import com.example.englishapp.ui.theme.SuccessGreen
import com.example.englishapp.ui.theme.SurfaceLight
import com.example.englishapp.ui.theme.TextMuted
import com.example.englishapp.ui.theme.TextPrimary
import com.example.englishapp.ui.theme.TextSecondary

@Composable
fun ConjunctionsPartBScreen(
    currentLanguageMode: LanguageMode,
    modifier: Modifier = Modifier
) {
    val isHinglish = currentLanguageMode == LanguageMode.HINGLISH
    val isOdia = currentLanguageMode == LanguageMode.ODIA
    var selectedCategoryFilter by remember { mutableStateOf<String?>("ALL") }

    val situations = remember { ConjunctionsData.situations }
    val filteredSituations = remember(selectedCategoryFilter) {
        if (selectedCategoryFilter == null || selectedCategoryFilter == "ALL") {
            situations
        } else {
            situations.filter { it.tag.equals(selectedCategoryFilter, ignoreCase = true) }
        }
    }

    Column(
        modifier = modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Hero Banner
        Card(
            modifier = Modifier.fillMaxWidth().testTag("part_b_hero_card"),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = PrimaryBlueDark),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Box(
                        modifier = Modifier.size(40.dp).clip(CircleShape).background(Color.White.copy(alpha = 0.2f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.Chat,
                            contentDescription = "Real Life Dialogues",
                            tint = Color.White,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                    Column {
                        Text(
                            text = if (isHinglish) "Part B: Real-Life Conversations" else if (isOdia) OdiaTranslations.getBilingualOdia("Part B: Real-Life Conversations", "Part B: Real-Life Conversations") else "Part B: Real-Life Conversations",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Text(
                            text = if (isHinglish) "dainik jeevan ki 6 vastvik sthitiyan aur svabhavik sanvad" else if (isOdia) OdiaTranslations.getBilingualOdia("6 Everyday Situations & Natural Mini Dialogues", "dainik jeevan ki 6 vastvik sthitiyan aur svabhavik sanvad") else "6 Everyday Situations & Natural Mini Dialogues",
                            fontSize = 12.sp,
                            color = Color.White.copy(alpha = 0.85f)
                        )
                    }
                }

                Text(
                    text = if (isHinglish) "Conjunctions kewal kitabon ke niyam nahi hain; Yeh Hamari batcheet ko svabhavik, mdhur aur dharaprvah (smooth) bnate hain. neeche diye gaye dainik sandarbhon aur batcheet ke nmoonon ko dekhen." else if (isOdia) OdiaTranslations.getBilingualOdia("Conjunctions are the secret glue of fluent spoken English. See how native speakers connect thoughts seamlessly across 6 everyday contexts.", "Conjunctions kewal kitabon ke niyam nahi hain; Yeh Hamari batcheet ko svabhavik, mdhur aur dharaprvah (smooth) bnate hain. neeche diye gaye dainik sandarbhon aur batcheet ke nmoonon ko dekhen.") else "Conjunctions are the secret glue of fluent spoken English. See how native speakers connect thoughts seamlessly across 6 everyday contexts.",
                    fontSize = 13.sp,
                    color = Color.White.copy(alpha = 0.92f),
                    lineHeight = 18.sp
                )
            }
        }

        // Category Filter Chips
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(
                text = if (isHinglish) "vishay chunen (Filter by Situation):" else if (isOdia) OdiaTranslations.getBilingualOdia("Filter by Situation:", "vishay chunen (Filter by Situation):") else "Filter by Situation:",
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                color = TextSecondary
            )

            Row(
                modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                SituationFilterChip(
                    label = if (isHinglish) "Sabhi (All 6)" else if (isOdia) OdiaTranslations.getBilingualOdia("All Situations", "Sabhi (All 6)") else "All Situations",
                    icon = Icons.Default.AutoAwesome,
                    selected = selectedCategoryFilter == "ALL",
                    onClick = { selectedCategoryFilter = "ALL" }
                )
                SituationFilterChip(
                    label = if (isHinglish) "ghar (Home)" else if (isOdia) OdiaTranslations.getBilingualOdia("Home Life", "ghar (Home)") else "Home Life",
                    icon = Icons.Default.Home,
                    selected = selectedCategoryFilter == "Home Life",
                    onClick = { selectedCategoryFilter = "Home Life" }
                )
                SituationFilterChip(
                    label = if (isHinglish) "ofis (Work)" else if (isOdia) OdiaTranslations.getBilingualOdia("Workplace", "ofis (Work)") else "Workplace",
                    icon = Icons.Default.Business,
                    selected = selectedCategoryFilter == "Workplace",
                    onClick = { selectedCategoryFilter = "Workplace" }
                )
                SituationFilterChip(
                    label = if (isHinglish) "shoping (Shopping)" else if (isOdia) OdiaTranslations.getBilingualOdia("Shopping", "shoping (Shopping)") else "Shopping",
                    icon = Icons.Default.ShoppingBag,
                    selected = selectedCategoryFilter == "Shopping",
                    onClick = { selectedCategoryFilter = "Shopping" }
                )
                SituationFilterChip(
                    label = if (isHinglish) "safar (Travel)" else if (isOdia) OdiaTranslations.getBilingualOdia("Travel", "safar (Travel)") else "Travel",
                    icon = Icons.Default.DirectionsCar,
                    selected = selectedCategoryFilter == "Travel",
                    onClick = { selectedCategoryFilter = "Travel" }
                )
                SituationFilterChip(
                    label = if (isHinglish) "dost (Friends)" else if (isOdia) OdiaTranslations.getBilingualOdia("Friends", "dost (Friends)") else "Friends",
                    icon = Icons.Default.People,
                    selected = selectedCategoryFilter == "Social",
                    onClick = { selectedCategoryFilter = "Social" }
                )
                SituationFilterChip(
                    label = if (isHinglish) "dinacharya (Routine)" else if (isOdia) OdiaTranslations.getBilingualOdia("Routine", "dinacharya (Routine)") else "Routine",
                    icon = Icons.Default.Schedule,
                    selected = selectedCategoryFilter == "Daily Routine",
                    onClick = { selectedCategoryFilter = "Daily Routine" }
                )
            }
        }

        // Situations List
        filteredSituations.forEach { situation ->
            SituationCardItem(
                item = situation,
                isHinglish = isHinglish
            )
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
private fun SituationFilterChip(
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
                modifier = Modifier.size(16.dp)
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
private fun SituationCardItem(
    item: ConjunctionSituationItem,
    isHinglish: Boolean
) {
    var expanded by remember { mutableStateOf(true) }

    Card(
        modifier = Modifier.fillMaxWidth().testTag("situation_card_${item.id}"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, BorderLight),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            // Card Header
            Row(
                modifier = Modifier.fillMaxWidth().background(PrimaryContainer.copy(alpha = 0.45f)).clickable { expanded =!expanded }.padding(horizontal = 16.dp, vertical = 14.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Box(
                        modifier = Modifier.size(36.dp).clip(CircleShape).background(PrimaryBlue),
                        contentAlignment = Alignment.Center
                    ) {
                        val icon = when (item.tag) {
                            "Home Life" -> Icons.Default.Home
                            "Workplace" -> Icons.Default.Business
                            "Shopping" -> Icons.Default.ShoppingBag
                            "Travel" -> Icons.Default.DirectionsCar
                            "Social" -> Icons.Default.People
                            else -> Icons.Default.Schedule
                        }
                        Icon(
                            imageVector = icon,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(20.dp)
                        )
                    }

                    Column {
                        Text(
                            text = if (isHinglish) item.situationNameHi else if (isOdia) OdiaTranslations.getBilingualOdia(item.situationNameEn, item.situationNameHi) else item.situationNameEn,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = PrimaryBlueDark
                        )
                        Text(
                            text = if (isHinglish) item.contextDescriptionHi else if (isOdia) OdiaTranslations.getBilingualOdia(item.contextDescriptionEn, item.contextDescriptionHi) else item.contextDescriptionEn,
                            fontSize = 12.sp,
                            color = TextSecondary,
                            maxLines = 1
                        )
                    }
                }

                Icon(
                    imageVector = if (expanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                    contentDescription = "Toggle Section",
                    tint = PrimaryBlue
                )
            }

            AnimatedVisibility(
                visible = expanded,
                enter = fadeIn() + expandVertically(),
                exit = fadeOut() + shrinkVertically()
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    // 1. Natural Examples in this context
                    Text(
                        text = if (isHinglish) "📌 dainik vaky pryog (Everyday Examples):" else if (isOdia) OdiaTranslations.getBilingualOdia("📌 Everyday Sentence Patterns:", "📌 dainik vaky pryog (Everyday Examples):") else "📌 Everyday Sentence Patterns:",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )

                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        item.examples.forEach { example ->
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(10.dp),
                                color = SurfaceLight,
                                border = BorderStroke(1.dp, BorderLight.copy(alpha = 0.7f))
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Box(
                                        modifier = Modifier.padding(top = 2.dp).clip(RoundedCornerShape(6.dp)).background(PrimaryBlue.copy(alpha = 0.12f)).padding(horizontal = 7.dp, vertical = 3.dp)
                                    ) {
                                        Text(
                                            text = example.conjunctionUsed,
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = PrimaryBlueDark
                                        )
                                    }

                                    Column(
                                        modifier = Modifier.weight(1f),
                                        verticalArrangement = Arrangement.spacedBy(3.dp)
                                    ) {
                                        Text(
                                            text = example.sentenceEn,
                                            fontSize = 14.sp,
                                            fontWeight = FontWeight.SemiBold,
                                            color = TextPrimary
                                        )
                                        Text(
                                            text = if (isHinglish) example.sentenceHi else if (isOdia) OdiaTranslations.getTranslation(example.sentenceEn, example.sentenceHi) else "",
                                            fontSize = 12.sp,
                                            color = TextSecondary
                                        )
                                        Text(
                                            text = if (isHinglish) "💡 ${example.roleNoteHi}" else if (isOdia) OdiaTranslations.getBilingualOdia("💡 ${example.roleNoteEn}", "💡 ${example.roleNoteHi}") else "💡 ${example.roleNoteEn}",
                                            fontSize = 11.sp,
                                            color = TextMuted,
                                            fontStyle = FontStyle.Italic
                                        )
                                    }
                                }
                            }
                        }
                    }

                    HorizontalDivider(color = BorderLight)

                    // 2. Natural Mini Dialogue
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.Chat,
                                contentDescription = null,
                                tint = AccentAmber,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = if (isHinglish) "💬 laiv batcheet: ${item.dialogue.titleHi}" else if (isOdia) OdiaTranslations.getBilingualOdia("💬 Natural Mini Dialogue: ${item.dialogue.titleEn}", "💬 laiv batcheet: ${item.dialogue.titleHi}") else "💬 Natural Mini Dialogue: ${item.dialogue.titleEn}",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = TextPrimary
                            )
                        }

                        // Dialogue Box
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(containerColor = AccentAmberContainer.copy(alpha = 0.35f)),
                            border = BorderStroke(1.dp, AccentAmber.copy(alpha = 0.3f))
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                // Speaker A
                                DialogueBubble(
                                    speaker = item.dialogue.speakerA,
                                    textEn = item.dialogue.lineAEn,
                                    textHi = item.dialogue.lineAHi,
                                    isSpeakerA = true
                                )

                                // Speaker B
                                DialogueBubble(
                                    speaker = item.dialogue.speakerB,
                                    textEn = item.dialogue.lineBEn,
                                    textHi = item.dialogue.lineBHi,
                                    isSpeakerA = false
                                )

                                // Speaker A2 (if present)
                                item.dialogue.speakerA2?.let { speakerA2 ->
                                    val lineA2En = item.dialogue.lineA2En.orEmpty()
                                    val lineA2Hi = item.dialogue.lineA2Hi.orEmpty()
                                    DialogueBubble(
                                        speaker = speakerA2,
                                        textEn = lineA2En,
                                        textHi = lineA2Hi,
                                        isSpeakerA = true
                                    )
                                }

                                HorizontalDivider(color = AccentAmber.copy(alpha = 0.3f))

                                // Spoken Fluency Takeaway
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalAlignment = Alignment.Top
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Lightbulb,
                                        contentDescription = null,
                                        tint = AccentAmber,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Text(
                                        text = if (isHinglish) item.dialogue.takeawayHi else if (isOdia) OdiaTranslations.getBilingualOdia(item.dialogue.takeawayEn, item.dialogue.takeawayHi) else item.dialogue.takeawayEn,
                                        fontSize = 11.5.sp,
                                        color = TextSecondary,
                                        lineHeight = 16.sp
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

@Composable
private fun DialogueBubble(
    speaker: String,
    textEn: String,
    textHi: String,
    isSpeakerA: Boolean
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = if (isSpeakerA) Alignment.Start else Alignment.End
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Box(
                modifier = Modifier.size(20.dp).clip(CircleShape).background(if (isSpeakerA) PrimaryBlue else SuccessGreen),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = speaker.take(1),
                    color = Color.White,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            Text(
                text = speaker,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = if (isSpeakerA) PrimaryBlueDark else TextPrimary
            )
        }

        Spacer(modifier = Modifier.height(3.dp))

        Surface(
            shape = RoundedCornerShape(
                topStart = 12.dp,
                topEnd = 12.dp,
                bottomStart = if (isSpeakerA) 2.dp else 12.dp,
                bottomEnd = if (isSpeakerA) 12.dp else 2.dp
            ),
            color = if (isSpeakerA) Color.White else PrimaryContainer.copy(alpha = 0.7f),
            border = BorderStroke(1.dp, if (isSpeakerA) BorderLight else PrimaryBlue.copy(alpha = 0.3f)),
            modifier = Modifier.padding(horizontal = 4.dp)
        ) {
            Column(
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                Text(
                    text = textEn,
                    fontSize = 13.5.sp,
                    fontWeight = FontWeight.Medium,
                    color = TextPrimary
                )
                Text(
                    text = if (isHinglish) textHi else if (isOdia) OdiaTranslations.getTranslation(textEn, textHi) else "",
                    fontSize = 11.5.sp,
                    color = TextSecondary
                )
            }
        }
    }
}
