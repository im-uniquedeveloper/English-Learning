package com.example.englishapp.ui.screens

import com.example.englishapp.data.isOdia
import com.example.englishapp.data.isHinglish
import com.example.englishapp.data.LanguageMode

import com.example.englishapp.data.OdiaTranslations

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
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CallSplit
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Construction
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.Forum
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.NavigateNext
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.TableChart
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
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
import com.example.englishapp.data.HowFamilyItem
import com.example.englishapp.data.IndirectQuestionItem
import com.example.englishapp.data.PrepositionEndingItem
import com.example.englishapp.data.ShortAnswerItem
import com.example.englishapp.data.WhCommonError
import com.example.englishapp.data.WhExample
import com.example.englishapp.data.WhMasterStructureItem
import com.example.englishapp.data.WhQuestionsMasterData
import com.example.englishapp.ui.theme.PrimaryBlue
import com.example.englishapp.ui.theme.PrimaryBlueLight
import com.example.englishapp.ui.theme.PrimaryContainer
import com.example.englishapp.ui.theme.TextMuted
import com.example.englishapp.ui.theme.TextPrimary
import com.example.englishapp.ui.theme.TextSecondary

enum class PartBActiveSection {
    ALL,
    SECTION_1_HOW,
    SECTION_2_STRUCTURES
}

enum class Section2SubFilter {
    ALL,
    AUXILIARY_5,
    SUBJECT_OBJECT,
    PREPOSITIONS,
    POLITE_INDIRECT,
    SHORT_ANSWERS,
    COMMON_MISTAKES,
    CHEAT_SHEET
}

@Composable
fun WhPartBContent(
    isHinglish: Boolean,
    isOdia: Boolean = false,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()
    var activeSection by remember { mutableStateOf(PartBActiveSection.ALL) }
    var selectedHowFilter by remember { mutableStateOf<String?>(null) }
    var selectedSec2Filter by remember { mutableStateOf(Section2SubFilter.ALL) }

    val howList = WhQuestionsMasterData.howFamilyList
    val displayedHowList = if (selectedHowFilter == null) {
        howList
    } else {
        howList.filter { it.id == selectedHowFilter }
    }

    Column(
        modifier = modifier.fillMaxSize().verticalScroll(scrollState).padding(horizontal = 16.dp, vertical = 14.dp)
    ) {
        // Hero Overview Banner for Part B
        WhPartBHeroCard(isHinglish = isHinglish)

        Spacer(modifier = Modifier.height(16.dp))

        // Major Section Navigation Bar (Section 1 vs Section 2 vs All)
        PartBSectionNavigationCard(
            activeSection = activeSection,
            onSectionSelected = { activeSection = it },
            isHinglish = isHinglish
        )

        Spacer(modifier = Modifier.height(18.dp))

        // ══════════════════════════════════════════════════════════════════════
        // SECTION 1: THE HOW FAMILY
        // ══════════════════════════════════════════════════════════════════════
        if (activeSection == PartBActiveSection.ALL || activeSection == PartBActiveSection.SECTION_1_HOW) {
            Section1HowFamilyBlock(
                displayedHowList = displayedHowList,
                allHowList = howList,
                selectedHowFilter = selectedHowFilter,
                onFilterSelected = { selectedHowFilter = it },
                isHinglish = isHinglish
            )
        }

        // Distinct Section Separator when in ALL mode
        if (activeSection == PartBActiveSection.ALL) {
            Spacer(modifier = Modifier.height(24.dp))
            SectionTransitionDivider(
                onJumpToSection2 = { activeSection = PartBActiveSection.SECTION_2_STRUCTURES },
                isHinglish = isHinglish
            )
            Spacer(modifier = Modifier.height(24.dp))
        }

        // ══════════════════════════════════════════════════════════════════════
        // SECTION 2: MASTER WH-QUESTION STRUCTURES
        // ══════════════════════════════════════════════════════════════════════
        if (activeSection == PartBActiveSection.ALL || activeSection == PartBActiveSection.SECTION_2_STRUCTURES) {
            Section2MasterStructuresBlock(
                selectedFilter = selectedSec2Filter,
                onFilterSelected = { selectedSec2Filter = it },
                isHinglish = isHinglish
            )
        }

        Spacer(modifier = Modifier.height(30.dp))
    }
}

@Composable
private fun PartBSectionNavigationCard(
    activeSection: PartBActiveSection,
    onSectionSelected: (PartBActiveSection) -> Unit,
    isHinglish: Boolean
) {
    Card(
        modifier = Modifier.fillMaxWidth().testTag("part_b_section_selector_card"),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFF8FAFC)
        ),
        border = BorderStroke(1.dp, Color(0xFFE2E8F0))
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Layers,
                        contentDescription = null,
                        tint = PrimaryBlue,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (isHinglish) "Part B do mukhy khand (Two Core Sections)" else if (isOdia) OdiaTranslations.getBilingualOdia("Part B: Two Separated Sections", "Part B do mukhy khand (Two Core Sections)") else "Part B: Two Separated Sections",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                }

                Text(
                    text = if (isHinglish) "khand chunen" else if (isOdia) OdiaTranslations.getBilingualOdia("Choose View", "khand chunen") else "Choose View",
                    fontSize = 11.sp,
                    color = TextMuted
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                SectionSelectorChip(
                    title = if (isHinglish) "dono khand (All)" else if (isOdia) OdiaTranslations.getBilingualOdia("All (Both)", "dono khand (All)") else "All (Both)",
                    subtitle = if (isHinglish) "sanpoorn Part B" else if (isOdia) OdiaTranslations.getBilingualOdia("Full Part B", "sanpoorn Part B") else "Full Part B",
                    isSelected = activeSection == PartBActiveSection.ALL,
                    activeColor = PrimaryBlue,
                    activeBg = PrimaryContainer,
                    onClick = { onSectionSelected(PartBActiveSection.ALL) },
                    modifier = Modifier.weight(1f),
                    testTag = "tab_all_sections"
                )

                SectionSelectorChip(
                    title = if (isHinglish) "khand 1: How" else if (isOdia) OdiaTranslations.getBilingualOdia("Sec 1: How", "khand 1: How") else "Sec 1: How",
                    subtitle = if (isHinglish) "9 How-roop" else if (isOdia) OdiaTranslations.getBilingualOdia("9 How Forms", "9 How-roop") else "9 How Forms",
                    isSelected = activeSection == PartBActiveSection.SECTION_1_HOW,
                    activeColor = Color(0xFF0D9488),
                    activeBg = Color(0xFFF0FDFA),
                    onClick = { onSectionSelected(PartBActiveSection.SECTION_1_HOW) },
                    modifier = Modifier.weight(1f),
                    testTag = "tab_section_1"
                )

                SectionSelectorChip(
                    title = if (isHinglish) "khand 2: sanrachna" else if (isOdia) OdiaTranslations.getBilingualOdia("Sec 2: Structures", "khand 2: sanrachna") else "Sec 2: Structures",
                    subtitle = if (isHinglish) "5 niyam & bolchal" else if (isOdia) OdiaTranslations.getBilingualOdia("5 Rules & Speaking", "5 niyam & bolchal") else "5 Rules & Speaking",
                    isSelected = activeSection == PartBActiveSection.SECTION_2_STRUCTURES,
                    activeColor = Color(0xFF4F46E5),
                    activeBg = Color(0xFFEEF2FF),
                    onClick = { onSectionSelected(PartBActiveSection.SECTION_2_STRUCTURES) },
                    modifier = Modifier.weight(1.1f),
                    testTag = "tab_section_2"
                )
            }
        }
    }
}

@Composable
private fun SectionSelectorChip(
    title: String,
    subtitle: String,
    isSelected: Boolean,
    activeColor: Color,
    activeBg: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    testTag: String
) {
    val bgColor = if (isSelected) activeBg else Color.White
    val borderColor = if (isSelected) activeColor else Color(0xFFCBD5E1)

    Box(
        modifier = modifier.testTag(testTag).clip(RoundedCornerShape(10.dp)).background(bgColor).border(if (isSelected) 1.5.dp else 1.dp, borderColor, RoundedCornerShape(10.dp)).clickable(onClick = onClick).padding(vertical = 8.dp, horizontal = 6.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = title,
                fontSize = 12.sp,
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.SemiBold,
                color = if (isSelected) activeColor else TextPrimary,
                maxLines = 1
            )
            Text(
                text = subtitle,
                fontSize = 10.sp,
                color = if (isSelected) activeColor.copy(alpha = 0.85f) else TextMuted,
                maxLines = 1
            )
        }
    }
}

// ══════════════════════════════════════════════════════════════════════════════
// SECTION 1: THE HOW FAMILY COMPONENT BLOCK
// ══════════════════════════════════════════════════════════════════════════════
@Composable
private fun Section1HowFamilyBlock(
    displayedHowList: List<HowFamilyItem>,
    allHowList: List<HowFamilyItem>,
    selectedHowFilter: String?,
    onFilterSelected: (String?) -> Unit,
    isHinglish: Boolean
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        // Section 1 Master Header Banner
        SectionMasterBanner(
            sectionNumber = "SECTION 1",
            sectionBadge = if (isHinglish) "khand 1 • 9 vistrit How-roop" else if (isOdia) OdiaTranslations.getBilingualOdia("SECTION 1 OF 2 • 9 EXTENDED FORMS", "khand 1 • 9 vistrit How-roop") else "SECTION 1 OF 2 • 9 EXTENDED FORMS",
            title = if (isHinglish) "The 'How' Family (hau parivaar)" else if (isOdia) OdiaTranslations.getBilingualOdia("The 'How' Family", "The 'How' Family (hau parivaar)") else "The 'How' Family",
            subtitle = if (isHinglish) "sankhya, matra, dooree, avdhi, frequency, umr v gti poochhne ke Sabhi roop" else if (isOdia) OdiaTranslations.getBilingualOdia("Master Quantity, Duration, Distance, Frequency, Age, Speed, and Nuances", "sankhya, matra, dooree, avdhi, frequency, umr v gti poochhne ke Sabhi roop") else "Master Quantity, Duration, Distance, Frequency, Age, Speed, and Nuances",
            themeColor = Color(0xFF0D9488),
            themeBg = Color(0xFFF0FDFA),
            icon = Icons.Default.Forum,
            overviewText = if (isHinglish) {
                "'How' akele treeka ya hal-chal poochhta hai (How are you?), lekin jab Iske saath Adjective ya Adverb jud jaata hai (jaise How much, How long, How often), toh Yeh sankhya, matra, samay aur dooree mapne ka sabse shaktishalee hthiyar ban jaata hai."
            } else if (isOdia) {
                OdiaTranslations.getBilingualOdia("While 'How' by itself asks for manner or condition (How are you?), combining it with adjectives or adverbs (How much, How long, How often) unlocks precise questions for measuring quantity, duration, distance, and frequency.", "'How' akele treeka ya hal-chal poochhta hai (How are you?), lekin jab Iske saath Adjective ya Adverb jud jaata hai (jaise How much, How long, How often), toh Yeh sankhya, matra, samay aur dooree mapne ka sabse shaktishalee hthiyar ban jaata hai.")
            } else {
                "While 'How' by itself asks for manner or condition (How are you?), combining it with adjectives or adverbs (How much, How long, How often) unlocks precise questions for measuring quantity, duration, distance, and frequency."
            }
        )

        Spacer(modifier = Modifier.height(14.dp))

        // Horizontal filter bar for How family
        Text(
            text = if (isHinglish) "How ke roop chunen (Filter by Form):" else if (isOdia) OdiaTranslations.getBilingualOdia("Select 'How' Form to Explore:", "How ke roop chunen (Filter by Form):") else "Select 'How' Form to Explore:",
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = TextSecondary
        )

        Spacer(modifier = Modifier.height(6.dp))

        Row(
            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            HowFilterPill(
                title = if (isHinglish) "Sabhi roop (All 9)" else if (isOdia) OdiaTranslations.getBilingualOdia("All (9 Forms)", "Sabhi roop (All 9)") else "All (9 Forms)",
                isSelected = selectedHowFilter == null,
                onClick = { onFilterSelected(null) },
                testTag = "how_filter_all"
            )

            allHowList.forEach { item ->
                HowFilterPill(
                    title = item.phrase,
                    isSelected = selectedHowFilter == item.id,
                    onClick = {
                        onFilterSelected(if (selectedHowFilter == item.id) null else item.id)
                    },
                    testTag = "how_filter_${item.id}"
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Display How Cards
        displayedHowList.forEach { item ->
            HowFamilyDetailCard(item = item, isHinglish = isHinglish)
            Spacer(modifier = Modifier.height(14.dp))
        }

        // Section 1 Pro Summary Cheat Box
        HowFamilyProSummaryCard(isHinglish = isHinglish)
    }
}

@Composable
private fun HowFamilyProSummaryCard(isHinglish: Boolean) {
    Card(
        modifier = Modifier.fillMaxWidth().testTag("how_pro_summary_card"),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFF0FDFA)
        ),
        border = BorderStroke(1.dp, Color(0xFF99F6E4))
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.Lightbulb,
                    contentDescription = null,
                    tint = Color(0xFF0D9488),
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = if (isHinglish) "khand 1 pro-tip: How ke 4 mukhy antar" else if (isOdia) OdiaTranslations.getBilingualOdia("Section 1 Pro-Tip: The 4 Key 'How' Distinctions", "khand 1 pro-tip: How ke 4 mukhy antar") else "Section 1 Pro-Tip: The 4 Key 'How' Distinctions",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF0F766E)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            HowSummaryBullet(
                pair = "How many vs. How much",
                detail = if (isHinglish) "ginne yogy (Plural Nouns) -> How many; n ginne yogy (Uncountable) & keemat -> How much" else if (isOdia) OdiaTranslations.getBilingualOdia("Countable plurals -> How many; Uncountables & prices -> How much.", "ginne yogy (Plural Nouns) -> How many; n ginne yogy (Uncountable) & keemat -> How much") else "Countable plurals -> How many; Uncountables & prices -> How much."
            )
            HowSummaryBullet(
                pair = "How long vs. How far",
                detail = if (isHinglish) "samay ki avdhi (Duration/Hours) -> How long; bhautik dooree (Kilometers) -> How far" else if (isOdia) OdiaTranslations.getBilingualOdia("Duration of time -> How long; Physical distance -> How far.", "samay ki avdhi (Duration/Hours) -> How long; bhautik dooree (Kilometers) -> How far") else "Duration of time -> How long; Physical distance -> How far."
            )
            HowSummaryBullet(
                pair = "How often vs. How fast",
                detail = if (isHinglish) "kaam ki frequency (Frequency) -> How often; gti ya jaldbajee (Speed/Urgency) -> How fast / How soon" else if (isOdia) OdiaTranslations.getBilingualOdia("Frequency of routine -> How often; Speed/urgency -> How fast / How soon.", "kaam ki frequency (Frequency) -> How often; gti ya jaldbajee (Speed/Urgency) -> How fast / How soon") else "Frequency of routine -> How often; Speed/urgency -> How fast / How soon."
            )
            HowSummaryBullet(
                pair = "How come (Casual 'Why')",
                detail = if (isHinglish) "'How come' ke baad vaky seedha (Subject + Verb) rehta hai, prashn jaisa ulta nahi hota." else if (isOdia) OdiaTranslations.getBilingualOdia("'How come' keeps standard statement word order (Subject + Verb).", "'How come' ke baad vaky seedha (Subject + Verb) rehta hai, prashn jaisa ulta nahi hota.") else "'How come' keeps standard statement word order (Subject + Verb)."
            )
        }
    }
}

@Composable
private fun HowSummaryBullet(pair: String, detail: String) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 3.dp),
        verticalAlignment = Alignment.Top
    ) {
        Text(
            text = "•",
            color = Color(0xFF0D9488),
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(end = 6.dp)
        )
        Column {
            Text(
                text = pair,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF134E4A)
            )
            Text(
                text = detail,
                fontSize = 11.sp,
                color = Color(0xFF115E59),
                lineHeight = 15.sp
            )
        }
    }
}

// ══════════════════════════════════════════════════════════════════════════════
// SECTION TRANSITION DIVIDER
// ══════════════════════════════════════════════════════════════════════════════
@Composable
private fun SectionTransitionDivider(
    onJumpToSection2: () -> Unit,
    isHinglish: Boolean
) {
    Card(
        modifier = Modifier.fillMaxWidth().testTag("section_transition_card"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF1E293B)
        )
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Box(
                    modifier = Modifier.size(6.dp).clip(CircleShape).background(Color(0xFF38BDF8))
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = if (isHinglish) "khand 1 poorn • ab aage badhen" else if (isOdia) OdiaTranslations.getBilingualOdia("SECTION 1 COMPLETE • UP NEXT", "khand 1 poorn • ab aage badhen") else "SECTION 1 COMPLETE • UP NEXT",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF38BDF8),
                    letterSpacing = 1.sp
                )
                Spacer(modifier = Modifier.width(8.dp))
                Box(
                    modifier = Modifier.size(6.dp).clip(CircleShape).background(Color(0xFF38BDF8))
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = if (isHinglish) "khand 2: mastar WH-Question sanrachnaen" else if (isOdia) OdiaTranslations.getBilingualOdia("Section 2: Master WH-Question Structures", "khand 2: mastar WH-Question sanrachnaen") else "Section 2: Master WH-Question Structures",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            Text(
                text = if (isHinglish) "BE, DO/DOES, DID, HAVE/HAS, MODALS, Subject/Object aur bolchal ke niyam" else if (isOdia) OdiaTranslations.getBilingualOdia("Auxiliary formulas, Subject vs Object, Prepositions, Polite forms & Shortcuts", "BE, DO/DOES, DID, HAVE/HAS, MODALS, Subject/Object aur bolchal ke niyam") else "Auxiliary formulas, Subject vs Object, Prepositions, Polite forms & Shortcuts",
                fontSize = 11.5.sp,
                color = Color(0xFF94A3B8),
                modifier = Modifier.padding(top = 2.dp)
            )

            Spacer(modifier = Modifier.height(12.dp))

            Box(
                modifier = Modifier.clip(RoundedCornerShape(20.dp)).background(Color(0xFF3B82F6)).clickable(onClick = onJumpToSection2).padding(horizontal = 16.dp, vertical = 8.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = if (isHinglish) "khand 2 par fokas karein" else if (isOdia) OdiaTranslations.getBilingualOdia("Focus on Section 2", "khand 2 par fokas karein") else "Focus on Section 2",
                        color = Color.White,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Icon(
                        imageVector = Icons.Default.NavigateNext,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
        }
    }
}

// ══════════════════════════════════════════════════════════════════════════════
// SECTION 2: MASTER WH-QUESTION STRUCTURES COMPONENT BLOCK
// ══════════════════════════════════════════════════════════════════════════════
@Composable
private fun Section2MasterStructuresBlock(
    selectedFilter: Section2SubFilter,
    onFilterSelected: (Section2SubFilter) -> Unit,
    isHinglish: Boolean
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        // Section 2 Master Header Banner
        SectionMasterBanner(
            sectionNumber = "SECTION 2",
            sectionBadge = if (isHinglish) "khand 2 • mastar prashn sanrachnaen" else if (isOdia) OdiaTranslations.getBilingualOdia("SECTION 2 OF 2 • MASTER STRUCTURES", "khand 2 • mastar prashn sanrachnaen") else "SECTION 2 OF 2 • MASTER STRUCTURES",
            title = if (isHinglish) "Master WH-Question Structures" else if (isOdia) OdiaTranslations.getBilingualOdia("Master WH-Question Structures", "Master WH-Question Structures") else "Master WH-Question Structures",
            subtitle = if (isHinglish) "5 mukhy shayak kriya niyam, vishesh prashn roop aur svabhavik bolchal" else if (isOdia) OdiaTranslations.getBilingualOdia("5 Core Auxiliary Formulas, Special Variations, and Real-Life Fluency Rules", "5 mukhy shayak kriya niyam, vishesh prashn roop aur svabhavik bolchal") else "5 Core Auxiliary Formulas, Special Variations, and Real-Life Fluency Rules",
            themeColor = Color(0xFF4F46E5),
            themeBg = Color(0xFFEEF2FF),
            icon = Icons.Default.Construction,
            overviewText = if (isHinglish) {
                "WH-sawal bnate samay 95% galtiyan Auxiliary Verbs (BE, DO, DID, HAVE, MODAL) ke talmel aur shabd-kram (Word Order) mein hotee hain. is khand mein Aap har Tense ke steek formoole aur vastvik batcheet ke shishtachar mein parangat honge."
            } else if (isOdia) {
                OdiaTranslations.getBilingualOdia("Over 95% of question-formation blunders stem from mismatched auxiliary verbs (BE, DO, DID, HAVE, MODAL) or inverted word orders. This section provides the foolproof blueprints for flawless grammatical and conversational mastery.", "WH-sawal bnate samay 95% galtiyan Auxiliary Verbs (BE, DO, DID, HAVE, MODAL) ke talmel aur shabd-kram (Word Order) mein hotee hain. is khand mein Aap har Tense ke steek formoole aur vastvik batcheet ke shishtachar mein parangat honge.")
            } else {
                "Over 95% of question-formation blunders stem from mismatched auxiliary verbs (BE, DO, DID, HAVE, MODAL) or inverted word orders. This section provides the foolproof blueprints for flawless grammatical and conversational mastery."
            }
        )

        Spacer(modifier = Modifier.height(14.dp))

        // Section 2 Sub-Filter Navigation Bar
        Text(
            text = if (isHinglish) "khand 2 vishay chunen (Select Sub-Topic):" else if (isOdia) OdiaTranslations.getBilingualOdia("Explore Section 2 Topics:", "khand 2 vishay chunen (Select Sub-Topic):") else "Explore Section 2 Topics:",
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = TextSecondary
        )

        Spacer(modifier = Modifier.height(6.dp))

        Row(
            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Sec2SubFilterPill(
                title = if (isHinglish) "Sabhi vishay (All 7)" else if (isOdia) OdiaTranslations.getBilingualOdia("All Topics", "Sabhi vishay (All 7)") else "All Topics",
                isSelected = selectedFilter == Section2SubFilter.ALL,
                onClick = { onFilterSelected(Section2SubFilter.ALL) },
                testTag = "sec2_filter_all"
            )

            Sec2SubFilterPill(
                title = if (isHinglish) "5 shayak formoole" else if (isOdia) OdiaTranslations.getBilingualOdia("5 Auxiliary Formulas", "5 shayak formoole") else "5 Auxiliary Formulas",
                isSelected = selectedFilter == Section2SubFilter.AUXILIARY_5,
                onClick = { onFilterSelected(Section2SubFilter.AUXILIARY_5) },
                testTag = "sec2_filter_aux"
            )

            Sec2SubFilterPill(
                title = if (isHinglish) "Subject vs Object" else if (isOdia) OdiaTranslations.getBilingualOdia("Subject vs Object", "Subject vs Object") else "Subject vs Object",
                isSelected = selectedFilter == Section2SubFilter.SUBJECT_OBJECT,
                onClick = { onFilterSelected(Section2SubFilter.SUBJECT_OBJECT) },
                testTag = "sec2_filter_subj_obj"
            )

            Sec2SubFilterPill(
                title = if (isHinglish) "Preposition Endings" else if (isOdia) OdiaTranslations.getBilingualOdia("Preposition Endings", "Preposition Endings") else "Preposition Endings",
                isSelected = selectedFilter == Section2SubFilter.PREPOSITIONS,
                onClick = { onFilterSelected(Section2SubFilter.PREPOSITIONS) },
                testTag = "sec2_filter_prep"
            )

            Sec2SubFilterPill(
                title = if (isHinglish) "Direct vs Polite" else if (isOdia) OdiaTranslations.getBilingualOdia("Direct vs Polite", "Direct vs Polite") else "Direct vs Polite",
                isSelected = selectedFilter == Section2SubFilter.POLITE_INDIRECT,
                onClick = { onFilterSelected(Section2SubFilter.POLITE_INDIRECT) },
                testTag = "sec2_filter_polite"
            )

            Sec2SubFilterPill(
                title = if (isHinglish) "Natural Short Answers" else if (isOdia) OdiaTranslations.getBilingualOdia("Natural Short Answers", "Natural Short Answers") else "Natural Short Answers",
                isSelected = selectedFilter == Section2SubFilter.SHORT_ANSWERS,
                onClick = { onFilterSelected(Section2SubFilter.SHORT_ANSWERS) },
                testTag = "sec2_filter_short_answers"
            )

            Sec2SubFilterPill(
                title = if (isHinglish) "Common Mistakes" else if (isOdia) OdiaTranslations.getBilingualOdia("Common Mistakes", "Common Mistakes") else "Common Mistakes",
                isSelected = selectedFilter == Section2SubFilter.COMMON_MISTAKES,
                onClick = { onFilterSelected(Section2SubFilter.COMMON_MISTAKES) },
                testTag = "sec2_filter_mistakes"
            )

            Sec2SubFilterPill(
                title = if (isHinglish) "riveejan cheet sheet" else if (isOdia) OdiaTranslations.getBilingualOdia("Revision Cheat Sheet", "riveejan cheet sheet") else "Revision Cheat Sheet",
                isSelected = selectedFilter == Section2SubFilter.CHEAT_SHEET,
                onClick = { onFilterSelected(Section2SubFilter.CHEAT_SHEET) },
                testTag = "sec2_filter_cheat_sheet"
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Sub-Topic 1: The 5 Master Auxiliary Structures (BE, DO/DOES, DID, HAVE/HAS, MODAL)
        if (selectedFilter == Section2SubFilter.ALL || selectedFilter == Section2SubFilter.AUXILIARY_5) {
            WhSectionHeader(
                icon = Icons.Default.Construction,
                iconTint = Color(0xFF2563EB),
                title = if (isHinglish) "2.1 5 mastar shayak kriya sanrachnaen (5 Master Auxiliary Formulas)" else if (isOdia) OdiaTranslations.getBilingualOdia("2.1 The 5 Master Auxiliary Formulas", "2.1 5 mastar shayak kriya sanrachnaen (5 Master Auxiliary Formulas)") else "2.1 The 5 Master Auxiliary Formulas",
                subtitle = if (isHinglish) "BE, DO/DOES, DID, HAVE/HAS aur MODALS ke achook niyam" else if (isOdia) OdiaTranslations.getBilingualOdia("Formulas for BE, DO/DOES, DID, HAVE/HAS, and MODALS across all tenses", "BE, DO/DOES, DID, HAVE/HAS aur MODALS ke achook niyam") else "Formulas for BE, DO/DOES, DID, HAVE/HAS, and MODALS across all tenses"
            )

            Spacer(modifier = Modifier.height(10.dp))

            WhQuestionsMasterData.masterStructuresList.forEach { structureItem ->
                MasterStructureCard(structureItem = structureItem, isHinglish = isHinglish)
                Spacer(modifier = Modifier.height(14.dp))
            }
        }

        // Sub-Topic 2: Subject vs Object Questions
        if (selectedFilter == Section2SubFilter.ALL || selectedFilter == Section2SubFilter.SUBJECT_OBJECT) {
            Spacer(modifier = Modifier.height(8.dp))
            WhSectionHeader(
                icon = Icons.Default.CallSplit,
                iconTint = Color(0xFF7C3AED),
                title = if (isHinglish) "2.2 karta bnam karm ke sawal (Subject vs Object Questions)" else if (isOdia) OdiaTranslations.getBilingualOdia("2.2 Subject vs. Object Questions", "2.2 karta bnam karm ke sawal (Subject vs Object Questions)") else "2.2 Subject vs. Object Questions",
                subtitle = if (isHinglish) "kab 'did/do' nahi lagta aur kab lgana anivary hota hai" else if (isOdia) OdiaTranslations.getBilingualOdia("Why 'Who called you?' uses no 'did', but 'Who did you call?' does", "kab 'did/do' nahi lagta aur kab lgana anivary hota hai") else "Why 'Who called you?' uses no 'did', but 'Who did you call?' does"
            )

            Spacer(modifier = Modifier.height(10.dp))
            SubjectVsObjectCard(isHinglish = isHinglish)
            Spacer(modifier = Modifier.height(14.dp))
        }

        // Sub-Topic 3: Questions Ending with Prepositions
        if (selectedFilter == Section2SubFilter.ALL || selectedFilter == Section2SubFilter.PREPOSITIONS) {
            Spacer(modifier = Modifier.height(8.dp))
            WhSectionHeader(
                icon = Icons.Default.RecordVoiceOver,
                iconTint = Color(0xFF059669),
                title = if (isHinglish) "2.3 Prepositions par khatm hone vale sawal" else if (isOdia) OdiaTranslations.getBilingualOdia("2.3 Questions Ending with Prepositions", "2.3 Prepositions par khatm hone vale sawal") else "2.3 Questions Ending with Prepositions",
                subtitle = if (isHinglish) "prakritik aadhunik bolchal mein Preposition ant mein aati hai" else if (isOdia) OdiaTranslations.getBilingualOdia("Natural Spoken English vs. Old Stiff Textbook English", "prakritik aadhunik bolchal mein Preposition ant mein aati hai") else "Natural Spoken English vs. Old Stiff Textbook English"
            )

            Spacer(modifier = Modifier.height(10.dp))
            PrepositionEndingsCard(isHinglish = isHinglish)
            Spacer(modifier = Modifier.height(14.dp))
        }

        // Sub-Topic 4: Direct vs Polite/Indirect Questions
        if (selectedFilter == Section2SubFilter.ALL || selectedFilter == Section2SubFilter.POLITE_INDIRECT) {
            Spacer(modifier = Modifier.height(8.dp))
            WhSectionHeader(
                icon = Icons.Default.AutoAwesome,
                iconTint = Color(0xFFD97706),
                title = if (isHinglish) "2.4 pratyaksh bnam vinamr sawal (Direct vs Polite Questions)" else if (isOdia) OdiaTranslations.getBilingualOdia("2.4 Direct vs. Polite & Indirect Questions", "2.4 pratyaksh bnam vinamr sawal (Direct vs Polite Questions)") else "2.4 Direct vs. Polite & Indirect Questions",
                subtitle = if (isHinglish) "office aur batcheet mein vinamr dikhne ka sabse asardar treeka" else if (isOdia) OdiaTranslations.getBilingualOdia("How to soften questions in workplace and social settings", "office aur batcheet mein vinamr dikhne ka sabse asardar treeka") else "How to soften questions in workplace and social settings"
            )

            Spacer(modifier = Modifier.height(10.dp))
            IndirectQuestionsSection(isHinglish = isHinglish)
            Spacer(modifier = Modifier.height(14.dp))
        }

        // Sub-Topic 5: Natural Short Answers
        if (selectedFilter == Section2SubFilter.ALL || selectedFilter == Section2SubFilter.SHORT_ANSWERS) {
            Spacer(modifier = Modifier.height(8.dp))
            WhSectionHeader(
                icon = Icons.Default.Lightbulb,
                iconTint = Color(0xFF0284C7),
                title = if (isHinglish) "2.5 svabhavik sankshipt uttar (Natural Short Answers)" else if (isOdia) OdiaTranslations.getBilingualOdia("2.5 Natural Short Answers in Real Life", "2.5 svabhavik sankshipt uttar (Natural Short Answers)") else "2.5 Natural Short Answers in Real Life",
                subtitle = if (isHinglish) "robot ki tarah poora vaky dohrane se bchen" else if (isOdia) OdiaTranslations.getBilingualOdia("How fluent native speakers actually respond in casual dialogues", "robot ki tarah poora vaky dohrane se bchen") else "How fluent native speakers actually respond in casual dialogues"
            )

            Spacer(modifier = Modifier.height(10.dp))
            ShortAnswersSection(isHinglish = isHinglish, isOdia = isOdia)
            Spacer(modifier = Modifier.height(14.dp))
        }

        // Sub-Topic 6: Common Mistakes Dashboard
        if (selectedFilter == Section2SubFilter.ALL || selectedFilter == Section2SubFilter.COMMON_MISTAKES) {
            Spacer(modifier = Modifier.height(8.dp))
            WhSectionHeader(
                icon = Icons.Default.ErrorOutline,
                iconTint = Color(0xFFDC2626),
                title = if (isHinglish) "2.6 aam galtiyan aur sahi treeke (Common Mistakes)" else if (isOdia) OdiaTranslations.getBilingualOdia("2.6 Common Mistakes & Pitfalls to Avoid", "2.6 aam galtiyan aur sahi treeke (Common Mistakes)") else "2.6 Common Mistakes & Pitfalls to Avoid",
                subtitle = if (isHinglish) "galat (Wrong) bnam sahi (Correct) udaharnon ke saath samjhen" else if (isOdia) OdiaTranslations.getBilingualOdia("Spot and fix the most frequent WH question blunders", "galat (Wrong) bnam sahi (Correct) udaharnon ke saath samjhen") else "Spot and fix the most frequent WH question blunders"
            )

            Spacer(modifier = Modifier.height(10.dp))
            WhCommonMistakesSection(isHinglish = isHinglish)
            Spacer(modifier = Modifier.height(14.dp))
        }

        // Sub-Topic 7: Master Revision Cheat Sheet
        if (selectedFilter == Section2SubFilter.ALL || selectedFilter == Section2SubFilter.CHEAT_SHEET) {
            Spacer(modifier = Modifier.height(8.dp))
            WhSectionHeader(
                icon = Icons.Default.TableChart,
                iconTint = PrimaryBlue,
                title = if (isHinglish) "2.7 mastar riveejan cheet sheet (Quick Master Revision)" else if (isOdia) OdiaTranslations.getBilingualOdia("2.7 Master Revision Cheat Sheet", "2.7 mastar riveejan cheet sheet (Quick Master Revision)") else "2.7 Master Revision Cheat Sheet",
                subtitle = if (isHinglish) "poore Part B ka sanpoorn sar ek nazar mein" else if (isOdia) OdiaTranslations.getBilingualOdia("Summary of all formulas, rules, and structures in one place", "poore Part B ka sanpoorn sar ek nazar mein") else "Summary of all formulas, rules, and structures in one place"
            )

            Spacer(modifier = Modifier.height(10.dp))
            WhMasterRevisionCheatSheet(isHinglish = isHinglish)
        }
    }
}

@Composable
private fun SectionMasterBanner(
    sectionNumber: String,
    sectionBadge: String,
    title: String,
    subtitle: String,
    themeColor: Color,
    themeBg: Color,
    icon: ImageVector,
    overviewText: String
) {
    Card(
        modifier = Modifier.fillMaxWidth().testTag("section_master_banner_${sectionNumber.lowercase().replace(" ", "_")}"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = themeBg
        ),
        border = BorderStroke(1.5.dp, themeColor.copy(alpha = 0.35f))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Top Section Tag Pill
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Box(
                    modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(Color.White).border(1.dp, themeColor.copy(alpha = 0.35f), RoundedCornerShape(6.dp)).padding(horizontal = 9.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = sectionBadge,
                        fontSize = 10.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = themeColor,
                        letterSpacing = 0.5.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Main Title & Subtitle with Icon Row (Spanning full width)
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier.size(40.dp).clip(CircleShape).background(themeColor),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(22.dp)
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = title,
                        fontSize = 17.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = themeColor
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = subtitle,
                        fontSize = 12.sp,
                        color = TextSecondary,
                        lineHeight = 16.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = overviewText,
                fontSize = 12.5.sp,
                lineHeight = 18.sp,
                color = TextPrimary
            )
        }
    }
}

@Composable
private fun Sec2SubFilterPill(
    title: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    testTag: String
) {
    val bgColor = if (isSelected) Color(0xFF4F46E5) else Color(0xFFF1F5F9)
    val textColor = if (isSelected) Color.White else TextPrimary
    val borderColor = if (isSelected) Color(0xFF4F46E5) else Color(0xFFCBD5E1)

    Box(
        modifier = Modifier.testTag(testTag).clip(RoundedCornerShape(20.dp)).background(bgColor).border(1.dp, borderColor, RoundedCornerShape(20.dp)).clickable(onClick = onClick).padding(horizontal = 12.dp, vertical = 6.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = title,
            color = textColor,
            fontSize = 11.5.sp,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
        )
    }
}

@Composable
private fun WhSectionHeader(
    icon: ImageVector,
    iconTint: Color,
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = iconTint,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = title,
                fontSize = 15.5.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )
        }
        Text(
            text = subtitle,
            fontSize = 11.5.sp,
            color = TextMuted,
            modifier = Modifier.padding(start = 28.dp, top = 1.dp)
        )
    }
}

@Composable
private fun WhPartBHeroCard(isHinglish: Boolean) {
    Card(
        modifier = Modifier.fillMaxWidth().testTag("wh_part_b_hero_card"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = PrimaryContainer.copy(alpha = 0.65f)
        ),
        border = BorderStroke(1.dp, PrimaryBlueLight.copy(alpha = 0.35f))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Box(
                        modifier = Modifier.size(38.dp).clip(CircleShape).background(PrimaryBlue),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Verified,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(22.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Column(modifier = Modifier.weight(1f, fill = false)) {
                        Text(
                            text = if (isHinglish) "Part B • mastar WH-Questions" else if (isOdia) OdiaTranslations.getBilingualOdia("Part B • Master WH-Questions", "Part B • mastar WH-Questions") else "Part B • Master WH-Questions",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = PrimaryBlue
                        )
                        Text(
                            text = if (isHinglish) "svabhavik aur steek bolchal mein mharat" else if (isOdia) OdiaTranslations.getBilingualOdia("Real-Life Natural Communication Mastery", "svabhavik aur steek bolchal mein mharat") else "Real-Life Natural Communication Mastery",
                            fontSize = 12.sp,
                            color = TextSecondary
                        )
                    }
                }

                Spacer(modifier = Modifier.width(8.dp))

                Box(
                    modifier = Modifier.clip(RoundedCornerShape(8.dp)).background(Color.White).padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = if (isHinglish) "unnat star" else if (isOdia) OdiaTranslations.getBilingualOdia("Intermediate", "unnat star") else "Intermediate",
                        fontSize = 10.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryBlue,
                        maxLines = 1
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = if (isHinglish) {
                "Part B ko do spasht khandon mein vibhajit kiya gaya hai: khand 1 mein sanpoorn 'How Family' (how, how many, how much, how long aadi) aur khand 2 mein 5 mastar prashn sanrachnaen (WH + BE, DO, DID, HAVE, MODAL), karta-karm antar, Preposition ke ant vale sawal, vinamr poochhtachh aur aam galtiyan shamil hain."
            } else if (isOdia) {
                OdiaTranslations.getBilingualOdia("Part B is clearly organized into two distinct sections: Section 1 focuses entirely on the expanded 'How Family' (how, how many, how much, how long, etc.), while Section 2 covers the 5 Master WH-Question Structures (BE, DO/DOES, DID, HAVE/HAS, MODALS), Subject vs Object questions, Preposition endings, and real-life speaking fluency.", "Part B ko do spasht khandon mein vibhajit kiya gaya hai: khand 1 mein sanpoorn 'How Family' (how, how many, how much, how long aadi) aur khand 2 mein 5 mastar prashn sanrachnaen (WH + BE, DO, DID, HAVE, MODAL), karta-karm antar, Preposition ke ant vale sawal, vinamr poochhtachh aur aam galtiyan shamil hain.")
            } else {
                "Part B is clearly organized into two distinct sections: Section 1 focuses entirely on the expanded 'How Family' (how, how many, how much, how long, etc.), while Section 2 covers the 5 Master WH-Question Structures (BE, DO/DOES, DID, HAVE/HAS, MODALS), Subject vs Object questions, Preposition endings, and real-life speaking fluency."
            },
                fontSize = 13.sp,
                lineHeight = 19.sp,
                color = TextPrimary
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Highlight badges row
            Row(
                modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                HeroFeaturePill(text = if (isHinglish) "khand 1: 9 How-roop" else if (isOdia) OdiaTranslations.getBilingualOdia("Sec 1: 9 How-Forms", "khand 1: 9 How-roop") else "Sec 1: 9 How-Forms")
                HeroFeaturePill(text = if (isHinglish) "khand 2: 5 mukhy formoole" else if (isOdia) OdiaTranslations.getBilingualOdia("Sec 2: 5 Master Formulas", "khand 2: 5 mukhy formoole") else "Sec 2: 5 Master Formulas")
                HeroFeaturePill(text = if (isHinglish) "Subject vs Object" else if (isOdia) OdiaTranslations.getBilingualOdia("Subject vs Object", "Subject vs Object") else "Subject vs Object")
                HeroFeaturePill(text = if (isHinglish) "Polite Questions" else if (isOdia) OdiaTranslations.getBilingualOdia("Polite Questions", "Polite Questions") else "Polite Questions")
            }
        }
    }
}

@Composable
private fun HeroFeaturePill(text: String) {
    Box(
        modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(Color.White).border(1.dp, PrimaryBlueLight.copy(alpha = 0.25f), RoundedCornerShape(6.dp)).padding(horizontal = 8.dp, vertical = 4.dp)
    ) {
        Text(
            text = text,
            fontSize = 11.sp,
            fontWeight = FontWeight.SemiBold,
            color = PrimaryBlue,
            maxLines = 1
        )
    }
}

@Composable
private fun HowFamilyDetailCard(
    item: HowFamilyItem,
    isHinglish: Boolean
) {
    Card(
        modifier = Modifier.fillMaxWidth().testTag("how_card_${item.id}"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Header Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f, fill = false)
                ) {
                    Box(
                        modifier = Modifier.size(36.dp).clip(CircleShape).background(item.badgeBg),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = item.icon,
                            contentDescription = null,
                            tint = item.badgeColor,
                            modifier = Modifier.size(20.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(10.dp))

                    Column {
                        Text(
                            text = item.phrase,
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        )
                        Text(
                            text = if (isOdia) OdiaTranslations.getBilingualOdia("", item.hindiMeaning) else item.hindiMeaning,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium,
                            color = item.badgeColor
                        )
                    }
                }

                Box(
                    modifier = Modifier.clip(RoundedCornerShape(8.dp)).background(item.badgeBg).padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = "Sec 1 • How",
                        fontSize = 10.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = item.badgeColor,
                        maxLines = 1
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Usage explanation
            Box(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).background(Color(0xFFF8FAFC)).border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(10.dp)).padding(10.dp)
            ) {
                Column {
                    Text(
                        text = if (isHinglish) "upyog (Usage):" else if (isOdia) OdiaTranslations.getBilingualOdia("When to Use:", "upyog (Usage):") else "When to Use:",
                        fontSize = 11.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextMuted
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = if (isHinglish) item.usageHi else if (isOdia) OdiaTranslations.getBilingualOdia(item.usageEn, item.usageHi) else item.usageEn,
                        fontSize = 12.5.sp,
                        color = TextPrimary,
                        lineHeight = 17.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Real-life Examples
            Text(
                text = if (isHinglish) "dainik bolchal ke udaharan:" else if (isOdia) OdiaTranslations.getBilingualOdia("Conversational Examples:", "dainik bolchal ke udaharan:") else "Conversational Examples:",
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )

            Spacer(modifier = Modifier.height(6.dp))

            item.examples.forEach { example ->
                HowExampleRow(example = example, isHinglish = isHinglish)
                Spacer(modifier = Modifier.height(6.dp))
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Common Mistake Alert
            Box(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).background(Color(0xFFFEF2F2)).border(1.dp, Color(0xFFFECACA), RoundedCornerShape(10.dp)).padding(10.dp)
            ) {
                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.ErrorOutline,
                            contentDescription = null,
                            tint = Color(0xFFDC2626),
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = if (isHinglish) "savdhanee (Common Mistake Alert):" else if (isOdia) OdiaTranslations.getBilingualOdia("Common Mistake to Avoid:", "savdhanee (Common Mistake Alert):") else "Common Mistake to Avoid:",
                            fontSize = 11.5.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF991B1B)
                        )
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "❌ " + item.commonMistake.wrong,
                        fontSize = 12.sp,
                        color = Color(0xFFB91C1C),
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = "✅ " + item.commonMistake.correct,
                        fontSize = 12.sp,
                        color = Color(0xFF15803D),
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = if (isHinglish) item.commonMistake.reasonHi else if (isOdia) OdiaTranslations.getBilingualOdia(item.commonMistake.reasonEn, item.commonMistake.reasonHi) else item.commonMistake.reasonEn,
                        fontSize = 11.sp,
                        color = Color(0xFF7F1D1D),
                        lineHeight = 15.sp
                    )
                }
            }
        }
    }
}

@Composable
private fun HowExampleRow(
    example: WhExample,
    isHinglish: Boolean
) {
    Box(
        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(Color(0xFFFAFAFA)).border(1.dp, Color(0xFFF1F5F9), RoundedCornerShape(8.dp)).padding(horizontal = 10.dp, vertical = 6.dp)
    ) {
        Column {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = example.english,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = TextPrimary,
                    modifier = Modifier.weight(1f, fill = false).padding(end = 6.dp)
                )

                Box(
                    modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(Color(0xFFE2E8F0)).padding(horizontal = 6.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = example.contextTag,
                        fontSize = 9.5.sp,
                        fontWeight = FontWeight.Medium,
                        color = TextSecondary,
                        maxLines = 1
                    )
                }
            }

            Spacer(modifier = Modifier.height(2.dp))

            Text(
                text = if (isOdia) OdiaTranslations.getTranslation(example.english, example.hindi) else example.hindi,
                fontSize = 11.5.sp,
                color = TextMuted
            )
        }
    }
}

@Composable
private fun MasterStructureCard(
    structureItem: WhMasterStructureItem,
    isHinglish: Boolean
) {
    Card(
        modifier = Modifier.fillMaxWidth().testTag("structure_card_${structureItem.structureNumber}"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f, fill = false)
                ) {
                    Box(
                        modifier = Modifier.size(32.dp).clip(CircleShape).background(structureItem.badgeColor),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "#${structureItem.structureNumber}",
                            color = Color.White,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.width(10.dp))

                    Column {
                        Text(
                            text = structureItem.title,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        )
                        Text(
                            text = if (isHinglish) structureItem.hindiTitle else if (isOdia) OdiaTranslations.getBilingualOdia(structureItem.title, structureItem.hindiTitle) else "",
                            fontSize = 11.5.sp,
                            color = structureItem.badgeColor,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Visual Formula Container
            Box(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).background(structureItem.badgeBg).border(1.dp, structureItem.badgeColor.copy(alpha = 0.3f), RoundedCornerShape(10.dp)).padding(10.dp)
            ) {
                Text(
                    text = structureItem.formula,
                    fontSize = 12.5.sp,
                    fontWeight = FontWeight.Bold,
                    color = structureItem.badgeColor,
                    lineHeight = 18.sp
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = if (isHinglish) structureItem.descriptionHi else if (isOdia) OdiaTranslations.getBilingualOdia(structureItem.descriptionEn, structureItem.descriptionHi) else structureItem.descriptionEn,
                fontSize = 12.sp,
                color = TextSecondary,
                lineHeight = 17.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Examples
            Text(
                text = if (isHinglish) "udaharan (Practical Examples):" else if (isOdia) OdiaTranslations.getBilingualOdia("Practical Examples:", "udaharan (Practical Examples):") else "Practical Examples:",
                fontSize = 12.5.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )

            Spacer(modifier = Modifier.height(6.dp))

            structureItem.examples.forEach { example ->
                HowExampleRow(example = example, isHinglish = isHinglish)
                Spacer(modifier = Modifier.height(6.dp))
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Golden Rule Box
            Box(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(Color(0xFFFFFBEB)).border(1.dp, Color(0xFFFDE68A), RoundedCornerShape(8.dp)).padding(horizontal = 10.dp, vertical = 7.dp)
            ) {
                Text(
                    text = if (isHinglish) structureItem.goldenRuleHi else if (isOdia) OdiaTranslations.getBilingualOdia(structureItem.goldenRuleEn, structureItem.goldenRuleHi) else structureItem.goldenRuleEn,
                    fontSize = 11.5.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF92400E),
                    lineHeight = 16.sp
                )
            }
        }
    }
}

@Composable
private fun SubjectVsObjectCard(isHinglish: Boolean) {
    Card(
        modifier = Modifier.fillMaxWidth().testTag("subject_vs_object_card"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = if (isHinglish) {
                "English mein 'Who' se sawal poochhte samay sabse bada bhram Yeh hota hai ki kab 'did' lgana hai aur kab nahi."
            } else if (isOdia) {
                OdiaTranslations.getBilingualOdia("One of the biggest hurdles for English learners is knowing when 'Who' requires 'did' and when it doesn't.", "English mein 'Who' se sawal poochhte samay sabse bada bhram Yeh hota hai ki kab 'did' lgana hai aur kab nahi.")
            } else {
                "One of the biggest hurdles for English learners is knowing when 'Who' requires 'did' and when it doesn't."
            },
                fontSize = 12.5.sp,
                color = TextSecondary,
                lineHeight = 18.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Card 1: Subject Question
            Box(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp)).background(Color(0xFFF0FDF4)).border(1.dp, Color(0xFFBBF7D0), RoundedCornerShape(12.dp)).padding(12.dp)
            ) {
                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "1. SUBJECT QUESTION (karta ke baare mein)",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF15803D)
                        )
                        Box(
                            modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(Color(0xFFDCFCE7)).padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = "NO DID / DO",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF166534)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "Formula:  Who / What  +  Past Verb (V2) / Present Verb...?",
                        fontSize = 11.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF166534)
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = if (isHinglish) {
                "jab sawal poochh raha hai ki 'kaam Kisne kiya?':"
            } else if (isOdia) {
                OdiaTranslations.getBilingualOdia("When asking WHO performed the action:", "jab sawal poochh raha hai ki 'kaam Kisne kiya?':")
            } else {
                "When asking WHO performed the action:"
            },
                        fontSize = 11.sp,
                        color = TextSecondary
                    )

                    Text(
                        text = "❓ \"Who called you on phone?\"",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                    Text(
                        text = "👉 Answer: \"Rahul called me.\" (Rahul is Subject)",
                        fontSize = 11.5.sp,
                        color = Color(0xFF15803D),
                        fontWeight = FontWeight.Medium
                    )

                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "❌ Wrong: \"Who did call you?\" (Do not add did)",
                        fontSize = 10.5.sp,
                        color = Color(0xFF991B1B)
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Card 2: Object Question
            Box(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp)).background(Color(0xFFEFF6FF)).border(1.dp, Color(0xFFBFDBFE), RoundedCornerShape(12.dp)).padding(12.dp)
            ) {
                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "2. OBJECT QUESTION (karm ke baare mein)",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF1D4ED8)
                        )
                        Box(
                            modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(Color(0xFFDBEAFE)).padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = "DID / DO REQUIRED",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF1E40AF)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "Formula:  Who  +  did / do / does  +  Subject  +  V1...?",
                        fontSize = 11.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1E40AF)
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = if (isHinglish) {
                "jab Aapko pta hai ki karta 'Aap' hain, aur poochh rahe hain ki 'aapne Kise kol kiya?':"
            } else if (isOdia) {
                OdiaTranslations.getBilingualOdia("When YOU are the subject, asking who received the action:", "jab Aapko pta hai ki karta 'Aap' hain, aur poochh rahe hain ki 'aapne Kise kol kiya?':")
            } else {
                "When YOU are the subject, asking who received the action:"
            },
                        fontSize = 11.sp,
                        color = TextSecondary
                    )

                    Text(
                        text = "❓ \"Who did you call on phone?\"",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                    Text(
                        text = "👉 Answer: \"I called Priya.\" (Priya is Object)",
                        fontSize = 11.5.sp,
                        color = Color(0xFF1D4ED8),
                        fontWeight = FontWeight.Medium
                    )

                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "✅ 'You' is the subject, so 'did' is mandatory here.",
                        fontSize = 10.5.sp,
                        color = Color(0xFF1E3A8A)
                    )
                }
            }
        }
    }
}

@Composable
private fun PrepositionEndingsCard(isHinglish: Boolean) {
    Card(
        modifier = Modifier.fillMaxWidth().testTag("preposition_endings_card"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = if (isHinglish) {
                "aadhunik English mein (for, from, about, with, to) jaise Prepositions vaky ke ant mein bole jaate hain. Yeh 100% prakritik aur sahi hai!"
            } else if (isOdia) {
                OdiaTranslations.getBilingualOdia("In natural modern English, prepositions (for, from, about, with, in) naturally go to the end of the question.", "aadhunik English mein (for, from, about, with, to) jaise Prepositions vaky ke ant mein bole jaate hain. Yeh 100% prakritik aur sahi hai!")
            } else {
                "In natural modern English, prepositions (for, from, about, with, in) naturally go to the end of the question."
            },
                fontSize = 12.5.sp,
                color = TextSecondary,
                lineHeight = 17.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            WhQuestionsMasterData.prepositionEndingsList.forEach { item ->
                PrepositionItemBox(item = item, isHinglish = isHinglish)
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}

@Composable
private fun PrepositionItemBox(item: PrepositionEndingItem, isHinglish: Boolean = com.example.englishapp.data.isHinglish) {
    Box(
        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).background(Color(0xFFF8FAFC)).border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(10.dp)).padding(10.dp)
    ) {
        Column {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = item.naturalSpoken,
                    fontSize = 13.5.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF0F172A),
                    modifier = Modifier.weight(1f, fill = false).padding(end = 6.dp)
                )

                Box(
                    modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(Color(0xFFDCFCE7)).padding(horizontal = 6.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = "End:...${item.preposition}",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF15803D),
                        maxLines = 1
                    )
                }
            }

            Text(
                text = if (isHinglish) item.naturalHindi else if (isOdia) OdiaTranslations.getTranslation(item.naturalSpoken, item.naturalHindi) else "",
                fontSize = 11.5.sp,
                color = TextMuted
            )

            Spacer(modifier = Modifier.height(3.dp))

            Text(
                text = "⚡ Stiff/Old: ${item.formalStiff}",
                fontSize = 10.5.sp,
                color = TextSecondary
            )
        }
    }
}

@Composable
private fun IndirectQuestionsSection(isHinglish: Boolean) {
    Card(
        modifier = Modifier.fillMaxWidth().testTag("indirect_questions_card"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Golden Rule Banner
            Box(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).background(Color(0xFFFEF3C7)).border(1.dp, Color(0xFFFDE68A), RoundedCornerShape(10.dp)).padding(10.dp)
            ) {
                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = null,
                            tint = Color(0xFFB45309),
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = if (isHinglish) "svarn niyam: shabd kram seedha ho jaata hai" else if (isOdia) OdiaTranslations.getBilingualOdia("Golden Rule: Word Order Flips to Normal", "svarn niyam: shabd kram seedha ho jaata hai") else "Golden Rule: Word Order Flips to Normal",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF92400E)
                        )
                    }
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = if (isHinglish) {
                            "vinamr shuruaat (Could you tell me...) ke baad andar ka vaky prashn nahi rehta, Woh seedha (Subject + Verb) ban jaata hai!\n❌ \"Could you tell me where is the bank?\"\n✅ \"Could you tell me where the bank is?\""
                        } else if (isOdia) {
                            OdiaTranslations.getBilingualOdia("After a polite starter (Could you tell me...), the embedded question reverts to normal statement order (Subject + Verb)!\n❌ \"Could you tell me where is the bank?\"\n✅ \"Could you tell me where the bank is?\"", "vinamr shuruaat (Could you tell me...) ke baad andar ka vaky prashn nahi rehta, Woh seedha (Subject + Verb) ban jaata hai!\n❌ \"Could you tell me where is the bank?\"\n✅ \"Could you tell me where the bank is?\"")
                        } else {
                            "After a polite starter (Could you tell me...), the embedded question reverts to normal statement order (Subject + Verb)!\n❌ \"Could you tell me where is the bank?\"\n✅ \"Could you tell me where the bank is?\""
                        },
                        fontSize = 11.5.sp,
                        color = Color(0xFF78350F),
                        lineHeight = 16.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            WhQuestionsMasterData.indirectQuestionsList.forEach { item ->
                IndirectItemBox(item = item, isHinglish = isHinglish)
                Spacer(modifier = Modifier.height(10.dp))
            }
        }
    }
}

@Composable
private fun IndirectItemBox(
    item: IndirectQuestionItem,
    isHinglish: Boolean
) {
    Box(
        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).background(Color(0xFFF8FAFC)).border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(10.dp)).padding(10.dp)
    ) {
        Column {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "Direct: ",
                    fontSize = 11.5.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFDC2626)
                )
                Text(
                    text = "\"${item.directQuestion}\"",
                    fontSize = 12.5.sp,
                    fontWeight = FontWeight.Medium,
                    color = TextPrimary
                )
            }

            Spacer(modifier = Modifier.height(3.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "Polite: ",
                    fontSize = 11.5.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF16A34A)
                )
                Text(
                    text = "\"${item.politeIndirect}\"",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF0F172A)
                )
            }

            Spacer(modifier = Modifier.height(2.dp))

            Text(
                text = if (isOdia) OdiaTranslations.getBilingualOdia("", item.hindiMeaning) else item.hindiMeaning,
                fontSize = 11.sp,
                color = TextMuted
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = if (isHinglish) item.explanationHi else if (isOdia) OdiaTranslations.getBilingualOdia(item.explanationEn, item.explanationHi) else item.explanationEn,
                fontSize = 10.5.sp,
                color = Color(0xFF2563EB),
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Composable
private fun ShortAnswersSection(isHinglish: Boolean, isOdia: Boolean) {
    Card(
        modifier = Modifier.fillMaxWidth().testTag("short_answers_card"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = if (isHinglish) {
                "dainik bolchal mein poora vaky dohrana bnavtee aur dheema lagta hai. dharaprvah vakta sankshipt aur steek uttar dete hain:"
            } else if (isOdia) {
                OdiaTranslations.getBilingualOdia("In real conversations, repeating full repetitive sentences sounds robotic. Fluent speakers give crisp short answers:", "dainik bolchal mein poora vaky dohrana bnavtee aur dheema lagta hai. dharaprvah vakta sankshipt aur steek uttar dete hain:")
            } else {
                "In real conversations, repeating full repetitive sentences sounds robotic. Fluent speakers give crisp short answers:"
            },
                fontSize = 12.5.sp,
                color = TextSecondary,
                lineHeight = 17.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            WhQuestionsMasterData.shortAnswersList.forEach { item ->
                ShortAnswerItemBox(item = item, isHinglish = isHinglish, isOdia = isOdia)
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}

@Composable
private fun ShortAnswerItemBox(item: ShortAnswerItem, isHinglish: Boolean, isOdia: Boolean) {
    Box(
        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).background(Color(0xFFF8FAFC)).border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(10.dp)).padding(10.dp)
    ) {
        Column {
            Text(
                text = "Q: \"${item.question}\"",
                fontSize = 12.5.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )
            Text(
                text = if (isHinglish) item.hindiQuestion else if (isOdia) OdiaTranslations.getTranslation(item.question, item.hindiQuestion) else "",
                fontSize = 11.sp,
                color = TextMuted
            )

            Spacer(modifier = Modifier.height(4.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "🗣️ Natural: ",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF059669)
                )
                Text(
                    text = "\"${item.naturalAnswer}\"",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF065F46)
                )
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "🤖 Robotic: ",
                    fontSize = 10.5.sp,
                    color = Color(0xFF64748B)
                )
                Text(
                    text = "\"${item.robotAnswer}\"",
                    fontSize = 10.5.sp,
                    color = Color(0xFF64748B)
                )
            }
        }
    }
}

@Composable
private fun WhCommonMistakesSection(isHinglish: Boolean) {
    Column(modifier = Modifier.fillMaxWidth()) {
        WhQuestionsMasterData.commonErrorsList.forEach { err ->
            CommonErrorCard(err = err, isHinglish = isHinglish)
            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}

@Composable
private fun CommonErrorCard(
    err: WhCommonError,
    isHinglish: Boolean
) {
    Card(
        modifier = Modifier.fillMaxWidth().testTag("error_card_${err.id}"),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(
                text = if (isHinglish) err.titleHi else if (isOdia) OdiaTranslations.getBilingualOdia(err.titleEn, err.titleHi) else err.titleEn,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )

            Spacer(modifier = Modifier.height(6.dp))

            Box(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(Color(0xFFFEF2F2)).padding(horizontal = 8.dp, vertical = 5.dp)
            ) {
                Text(
                    text = err.wrongSentence,
                    fontSize = 12.sp,
                    color = Color(0xFFB91C1C),
                    fontWeight = FontWeight.SemiBold
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            Box(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(Color(0xFFF0FDF4)).padding(horizontal = 8.dp, vertical = 5.dp)
            ) {
                Text(
                    text = err.correctSentence,
                    fontSize = 12.sp,
                    color = Color(0xFF15803D),
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = if (isHinglish) err.explanationHi else if (isOdia) OdiaTranslations.getBilingualOdia(err.explanationEn, err.explanationHi) else err.explanationEn,
                fontSize = 11.sp,
                color = TextSecondary,
                lineHeight = 15.sp
            )
        }
    }
}

@Composable
private fun WhMasterRevisionCheatSheet(isHinglish: Boolean) {
    Card(
        modifier = Modifier.fillMaxWidth().testTag("wh_master_cheat_sheet_card"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFF8FAFC)
        ),
        border = BorderStroke(1.5.dp, PrimaryBlueLight)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = null,
                    tint = PrimaryBlue,
                    modifier = Modifier.size(22.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = if (isHinglish) "Part B saransh: 4 sunahre niyam" else if (isOdia) OdiaTranslations.getBilingualOdia("Part B Summary: The 4 Golden Rules", "Part B saransh: 4 sunahre niyam") else "Part B Summary: The 4 Golden Rules",
                    fontSize = 15.5.sp,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryBlue
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            CheatSheetRuleRow(
                number = "1",
                title = "Did + V1 Rule",
                description = if (isHinglish) "Did ke saath hamesha V1 kriya aati hai (Where did you go?)" else if (isOdia) OdiaTranslations.getBilingualOdia("Always use raw base verb V1 after 'did' (never V2).", "Did ke saath hamesha V1 kriya aati hai (Where did you go?)") else "Always use raw base verb V1 after 'did' (never V2)."
            )

            CheatSheetRuleRow(
                number = "2",
                title = "Subject Question Rule",
                description = if (isHinglish) "Who karta hone par do/does/did nahi lagta (Who broke this?)" else if (isOdia) OdiaTranslations.getBilingualOdia("No 'did/do' when Who is the subject acting (Who called you?).", "Who karta hone par do/does/did nahi lagta (Who broke this?)") else "No 'did/do' when Who is the subject acting (Who called you?)."
            )

            CheatSheetRuleRow(
                number = "3",
                title = "Preposition Ending",
                description = if (isHinglish) "bolchal mein Preposition ant mein aati hai (Who are you with?)" else if (isOdia) OdiaTranslations.getBilingualOdia("Prepositions naturally end spoken questions (Who are you waiting for?).", "bolchal mein Preposition ant mein aati hai (Who are you with?)") else "Prepositions naturally end spoken questions (Who are you waiting for?)."
            )

            CheatSheetRuleRow(
                number = "4",
                title = "Polite Indirect Shift",
                description = if (isHinglish) "Could you tell me ke baad Subject + Verb seedha rehta hai (where the bus is)" else if (isOdia) OdiaTranslations.getBilingualOdia("Embedded polite clauses switch back to normal statement order.", "Could you tell me ke baad Subject + Verb seedha rehta hai (where the bus is)") else "Embedded polite clauses switch back to normal statement order."
            )
        }
    }
}

@Composable
private fun CheatSheetRuleRow(
    number: String,
    title: String,
    description: String
) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        verticalAlignment = Alignment.Top
    ) {
        Box(
            modifier = Modifier.size(22.dp).clip(CircleShape).background(PrimaryBlue),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = number,
                color = Color.White,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.width(10.dp))

        Column {
            Text(
                text = title,
                fontSize = 12.5.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )
            Text(
                text = description,
                fontSize = 11.5.sp,
                color = TextSecondary,
                lineHeight = 16.sp
            )
        }
    }
}

@Composable
private fun HowFilterPill(
    title: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    testTag: String
) {
    val bgColor = if (isSelected) Color(0xFF0D9488) else Color(0xFFF1F5F9)
    val textColor = if (isSelected) Color.White else TextPrimary
    val borderColor = if (isSelected) Color(0xFF0D9488) else Color(0xFFE2E8F0)

    Box(
        modifier = Modifier.testTag(testTag).clip(RoundedCornerShape(20.dp)).background(bgColor).border(1.dp, borderColor, RoundedCornerShape(20.dp)).clickable(onClick = onClick).padding(horizontal = 14.dp, vertical = 7.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = title,
            color = textColor,
            fontSize = 12.sp,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
        )
    }
}
