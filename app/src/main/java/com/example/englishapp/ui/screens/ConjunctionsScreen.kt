package com.example.englishapp.ui.screens

import com.example.englishapp.data.isOdia
import com.example.englishapp.data.OdiaTranslations
import com.example.englishapp.ui.components.AudioSpeakerButton

import androidx.activity.compose.BackHandler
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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CompareArrows
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Link
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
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
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.englishapp.data.ConjunctionCategory
import com.example.englishapp.data.ConjunctionComparison
import com.example.englishapp.data.ConjunctionItem
import com.example.englishapp.data.ConjunctionsData
import com.example.englishapp.data.LanguageMode
import com.example.englishapp.ui.components.LanguageToggle
import com.example.englishapp.ui.theme.AccentAmber
import com.example.englishapp.ui.theme.AccentAmberContainer
import com.example.englishapp.ui.theme.BorderLight
import com.example.englishapp.ui.theme.PrimaryBlue
import com.example.englishapp.ui.theme.PrimaryBlueDark
import com.example.englishapp.ui.theme.PrimaryBlueLight
import com.example.englishapp.ui.theme.PrimaryContainer
import com.example.englishapp.ui.theme.SuccessContainer
import com.example.englishapp.ui.theme.SuccessGreen
import com.example.englishapp.ui.theme.SurfaceLight
import com.example.englishapp.ui.theme.TextMuted
import com.example.englishapp.ui.theme.TextPrimary
import com.example.englishapp.ui.theme.TextSecondary

enum class ConjunctionsTab {
    PART_A,
    PART_B,
    PART_C
}

enum class ConjunctionSubFilter {
    ALL,
    BASIC,
    USEFUL,
    CONNECTORS,
    COMPARISONS
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConjunctionsScreen(
    currentLanguageMode: LanguageMode,
    onLanguageToggle: (LanguageMode) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isHinglish = currentLanguageMode == LanguageMode.HINGLISH
    val isOdia = currentLanguageMode == LanguageMode.ODIA
    var selectedTab by remember { mutableStateOf(ConjunctionsTab.PART_A) }
    var selectedSubFilter by remember { mutableStateOf(ConjunctionSubFilter.ALL) }

    BackHandler {
        onBack()
    }

    Surface(
        modifier = modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            // ── Top App Bar ─────────────────────────────────────────────────
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = if (isHinglish) "Conjunctions & Connectors" else if (isOdia) OdiaTranslations.getBilingualOdia("Conjunctions & Connectors", "Conjunctions & Connectors") else "Conjunctions & Connectors",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = PrimaryBlueDark
                        )
                        Text(
                            text = if (isHinglish) "Topic 06 • smuchchaybodhak evam sanyojak" else if (isOdia) OdiaTranslations.getBilingualOdia("Topic 06 • Core English", "Topic 06 • smuchchaybodhak evam sanyojak") else "Topic 06 • Core English",
                            fontSize = 12.sp,
                            color = TextSecondary
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("conjunctions_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back to Core",
                            tint = PrimaryBlueDark
                        )
                    }
                },
                actions = {
                    LanguageToggle(
                        currentMode = currentLanguageMode,
                        onModeSelected = onLanguageToggle,
                        modifier = Modifier.padding(end = 8.dp)
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )

            // ── Tab Bar (Part A, Part B, Part C) ────────────────────────────
            val tabs = listOf(
                Triple(ConjunctionsTab.PART_A, if (isHinglish) "Part A: buniyadee samajh" else if (isOdia) OdiaTranslations.getBilingualOdia("Part A: Fundamentals", "Part A: buniyadee samajh") else "Part A: Fundamentals", Icons.Default.MenuBook),
                Triple(ConjunctionsTab.PART_B, if (isHinglish) "Part B: dainik batcheet" else if (isOdia) OdiaTranslations.getBilingualOdia("Part B: Real Dialogues", "Part B: dainik batcheet") else "Part B: Real Dialogues", Icons.AutoMirrored.Filled.Chat),
                Triple(ConjunctionsTab.PART_C, if (isHinglish) "Part C: abhyas v kviz" else if (isOdia) OdiaTranslations.getBilingualOdia("Part C: Practice & Quiz", "Part C: abhyas v kviz") else "Part C: Practice & Quiz", Icons.Default.Quiz)
            )

            ScrollableTabRow(
                selectedTabIndex = selectedTab.ordinal,
                containerColor = MaterialTheme.colorScheme.surface,
                contentColor = PrimaryBlue,
                edgePadding = 16.dp,
                indicator = { tabPositions ->
                    TabRowDefaults.SecondaryIndicator(
                        Modifier.tabIndicatorOffset(tabPositions[selectedTab.ordinal]),
                        color = PrimaryBlue,
                        height = 3.dp
                    )
                },
                divider = { HorizontalDivider(color = BorderLight) }
            ) {
                tabs.forEachIndexed { index, (tab, title, icon) ->
                    Tab(
                        selected = selectedTab == tab,
                        onClick = { selectedTab = tab },
                        text = {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    imageVector = icon,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp),
                                    tint = if (selectedTab == tab) PrimaryBlue else TextMuted
                                )
                                Text(
                                    text = title,
                                    fontSize = 13.sp,
                                    fontWeight = if (selectedTab == tab) FontWeight.Bold else FontWeight.Medium,
                                    color = if (selectedTab == tab) PrimaryBlue else TextSecondary
                                )
                            }
                        }
                    )
                }
            }

            // ── Tab Content ─────────────────────────────────────────────────
            when (selectedTab) {
                ConjunctionsTab.PART_A -> {
                    PartAContent(
                        isHinglish = isHinglish,
                        isOdia = isOdia,
                        selectedFilter = selectedSubFilter,
                        onFilterChange = { selectedSubFilter = it }
                    )
                }
                ConjunctionsTab.PART_B -> {
                    ConjunctionsPartBScreen(
                        currentLanguageMode = currentLanguageMode
                    )
                }
                ConjunctionsTab.PART_C -> {
                    ConjunctionsPartCScreen(
                        currentLanguageMode = currentLanguageMode
                    )
                }
            }
        }
    }
}

// ══════════════════════════════════════════════════════════════════════════
// PART A: COMPREHENSIVE FUNDAMENTALS CONTENT
// ══════════════════════════════════════════════════════════════════════════

@Composable
private fun PartAContent(
    isHinglish: Boolean,
    isOdia: Boolean = false,
    selectedFilter: ConjunctionSubFilter,
    onFilterChange: (ConjunctionSubFilter) -> Unit
) {
    val basicList = remember { ConjunctionsData.basicConjunctions }
    val usefulList = remember { ConjunctionsData.usefulConjunctions }
    val connectorsList = remember { ConjunctionsData.spokenConnectors }
    val comparisonsList = remember { ConjunctionsData.comparisons }

    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // ── 1. Introduction Card ────────────────────────────────────────────
        val conjIntroDefText = if (isHinglish) "Conjunctions Ve shabd hote hain jo do shabdon, vakyanshon (Phrases) ya poore vakyon (Sentences) ko Aapas mein jodte hain. inke bina Hamari English tootee-tootee (choppy) lagtee hai." else if (isOdia) OdiaTranslations.getBilingualOdia("Conjunctions and spoken connectors are words that link words, clauses, or ideas together. They turn robotic, fragmented sentences into smooth, natural, and expressive conversations.", "Conjunctions Ve shabd hote hain jo do shabdon, vakyanshon (Phrases) ya poore vakyon (Sentences) ko Aapas mein jodte hain. inke bina Hamari English tootee-tootee (choppy) lagtee hai.") else "Conjunctions and spoken connectors are words that link words, clauses, or ideas together. They turn robotic, fragmented sentences into smooth, natural, and expressive conversations."
        Card(
            modifier = Modifier.fillMaxWidth().testTag("conjunctions_intro_card"),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = PrimaryBlueDark),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        modifier = Modifier.weight(1f, fill = false),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Box(
                            modifier = Modifier.size(42.dp).clip(CircleShape).background(Color.White.copy(alpha = 0.2f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Link,
                                contentDescription = "Conjunctions",
                                tint = Color.White,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                        Column {
                            Text(
                                text = if (isHinglish) "Conjunctions kya hote hain?" else if (isOdia) OdiaTranslations.getBilingualOdia("What are Conjunctions?", "Conjunctions kya hote hain?") else "What are Conjunctions?",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                            Text(
                                text = if (isHinglish) "vakyon ko jodne vala 'pul' (Connector Words)" else if (isOdia) OdiaTranslations.getBilingualOdia("The Bridge Words of Spoken English", "vakyon ko jodne vala 'pul' (Connector Words)") else "The Bridge Words of Spoken English",
                                fontSize = 12.sp,
                                color = Color.White.copy(alpha = 0.85f)
                            )
                        }
                    }

                    AudioSpeakerButton(
                        textToSpeak = conjIntroDefText,
                        tint = Color.White,
                        size = 30.dp,
                        iconSize = 16.dp,
                        testTag = "audio_conj_intro"
                    )
                }

                Text(
                    text = conjIntroDefText,
                    fontSize = 13.5.sp,
                    color = Color.White.copy(alpha = 0.95f),
                    lineHeight = 19.sp
                )

                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = Color.White.copy(alpha = 0.15f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Lightbulb,
                            contentDescription = null,
                            tint = AccentAmber,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = if (isHinglish) "❌ tootee bhasha: \"I was tired. I slept early.\" ➔ ✅ dharaprvah: \"I was tired, so I slept early.\"" else if (isOdia) OdiaTranslations.getBilingualOdia("❌ Choppy: \"I was tired. I slept early.\" ➔ ✅ Fluent: \"I was tired, so I slept early.\"", "❌ tootee bhasha: \"I was tired. I slept early.\" ➔ ✅ dharaprvah: \"I was tired, so I slept early.\"") else "❌ Choppy: \"I was tired. I slept early.\" ➔ ✅ Fluent: \"I was tired, so I slept early.\"",
                            fontSize = 12.sp,
                            color = Color.White,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }
        }

        // ── 2. Sub-Category Filter Bar ──────────────────────────────────────
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(
                text = if (isHinglish) "shrenee chunen (Filter Topics):" else if (isOdia) OdiaTranslations.getBilingualOdia("Explore Categories:", "shrenee chunen (Filter Topics):") else "Explore Categories:",
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                color = TextSecondary
            )

            Row(
                modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                SubFilterChip(
                    label = if (isHinglish) "Sabhi (All)" else if (isOdia) OdiaTranslations.getBilingualOdia("All Categories", "Sabhi (All)") else "All Categories",
                    icon = Icons.Default.AutoAwesome,
                    selected = selectedFilter == ConjunctionSubFilter.ALL,
                    onClick = { onFilterChange(ConjunctionSubFilter.ALL) }
                )
                SubFilterChip(
                    label = if (isHinglish) "mool shabd (and, but, so...)" else if (isOdia) OdiaTranslations.getBilingualOdia("Basic (5)", "mool shabd (and, but, so...)") else "Basic (5)",
                    icon = Icons.Default.Link,
                    selected = selectedFilter == ConjunctionSubFilter.BASIC,
                    onClick = { onFilterChange(ConjunctionSubFilter.BASIC) }
                )
                SubFilterChip(
                    label = if (isHinglish) "upyogee shabd (although, if...)" else if (isOdia) OdiaTranslations.getBilingualOdia("Useful (6)", "upyogee shabd (although, if...)") else "Useful (6)",
                    icon = Icons.Default.MenuBook,
                    selected = selectedFilter == ConjunctionSubFilter.USEFUL,
                    onClick = { onFilterChange(ConjunctionSubFilter.USEFUL) }
                )
                SubFilterChip(
                    label = if (isHinglish) "bolchal ke sanyojak (actually...)" else if (isOdia) OdiaTranslations.getBilingualOdia("Spoken Connectors (8)", "bolchal ke sanyojak (actually...)") else "Spoken Connectors (8)",
                    icon = Icons.Default.RecordVoiceOver,
                    selected = selectedFilter == ConjunctionSubFilter.CONNECTORS,
                    onClick = { onFilterChange(ConjunctionSubFilter.CONNECTORS) }
                )
                SubFilterChip(
                    label = if (isHinglish) "tulna (because vs so...)" else if (isOdia) OdiaTranslations.getBilingualOdia("Comparisons (4)", "tulna (because vs so...)") else "Comparisons (4)",
                    icon = Icons.Default.CompareArrows,
                    selected = selectedFilter == ConjunctionSubFilter.COMPARISONS,
                    onClick = { onFilterChange(ConjunctionSubFilter.COMPARISONS) }
                )
            }
        }

        // ── 3. BASIC CONJUNCTIONS ───────────────────────────────────────────
        if (selectedFilter == ConjunctionSubFilter.ALL || selectedFilter == ConjunctionSubFilter.BASIC) {
            SectionHeader(
                titleEn = "1. Basic Conjunctions (and, but, or, because, so)",
                titleHi = "1. buniyadee smuchchaybodhak (and, but, or, because, so)",
                subtitleEn = "The 5 core building blocks of everyday sentence formation.",
                subtitleHi = "dainik batcheet ke 5 sabse zaroori mool shabd.",
                icon = Icons.Default.Link,
                badge = "Core 5",
                isHinglish = isHinglish,
                isOdia = isOdia
            )

            basicList.forEach { item ->
                ConjunctionDetailCard(item = item, isHinglish = isHinglish, isOdia = isOdia)
            }
        }

        // ── 4. MORE USEFUL CONJUNCTIONS ─────────────────────────────────────
        if (selectedFilter == ConjunctionSubFilter.ALL || selectedFilter == ConjunctionSubFilter.USEFUL) {
            SectionHeader(
                titleEn = "2. More Useful Conjunctions (although, if, when, while, before, after)",
                titleHi = "2. upyogee smuchchaybodhak (although, if, when, while, before, after)",
                subtitleEn = "Express conditions, time sequences, and simultaneous actions.",
                subtitleHi = "shart, samay ka kram, aur ek saath hone vale kaam darshane ke liye.",
                icon = Icons.Default.MenuBook,
                badge = "Useful 6",
                isHinglish = isHinglish,
                isOdia = isOdia
            )

            usefulList.forEach { item ->
                ConjunctionDetailCard(item = item, isHinglish = isHinglish, isOdia = isOdia)
            }
        }

        // ── 5. SPOKEN CONNECTORS ────────────────────────────────────────────
        if (selectedFilter == ConjunctionSubFilter.ALL || selectedFilter == ConjunctionSubFilter.CONNECTORS) {
            SectionHeader(
                titleEn = "3. Spoken Connectors (actually, also, however, then, first, finally, anyway, by the way)",
                titleHi = "3. bolchal ke sanyojak (Spoken Connectors)",
                subtitleEn = "Conversational transition phrases used by native speakers.",
                subtitleHi = "batcheet ko dharaprvah aur prakritik bnane vale 8 bolchal ke sanyojak.",
                icon = Icons.Default.RecordVoiceOver,
                badge = "Spoken 8",
                isHinglish = isHinglish,
                isOdia = isOdia
            )

            connectorsList.forEach { item ->
                ConjunctionDetailCard(item = item, isHinglish = isHinglish, isOdia = isOdia)
            }
        }

        // ── 6. CRUCIAL COMPARISONS ──────────────────────────────────────────
        if (selectedFilter == ConjunctionSubFilter.ALL || selectedFilter == ConjunctionSubFilter.COMPARISONS) {
            SectionHeader(
                titleEn = "4. Crucial Comparisons (Master Rival Pairs)",
                titleHi = "4. zaroori tulnaen (Crucial Comparisons)",
                subtitleEn = "Clear rules for because vs so, but vs although, if vs when, before vs after.",
                subtitleHi = "bhram door karne valee tulnaen: because vs so, if vs when aadi.",
                icon = Icons.Default.CompareArrows,
                badge = "4 Rival Pairs",
                isHinglish = isHinglish,
                isOdia = isOdia
            )

            comparisonsList.forEach { comp ->
                ComparisonDetailCard(comp = comp, isHinglish = isHinglish, isOdia = isOdia)
            }
        }

        Spacer(modifier = Modifier.height(28.dp))
    }
}

// ══════════════════════════════════════════════════════════════════════════
// COMPOSABLE SUB-COMPONENTS FOR PART A
// ══════════════════════════════════════════════════════════════════════════

@Composable
private fun SubFilterChip(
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
private fun SectionHeader(
    titleEn: String,
    titleHi: String,
    subtitleEn: String,
    subtitleHi: String,
    icon: ImageVector,
    badge: String,
    isHinglish: Boolean,
    isOdia: Boolean = false
) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.weight(1f)
        ) {
            Box(
                modifier = Modifier.size(32.dp).clip(CircleShape).background(PrimaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = PrimaryBlueDark,
                    modifier = Modifier.size(18.dp)
                )
            }
            Column {
                Text(
                    text = if (isHinglish) titleHi else if (isOdia) OdiaTranslations.getBilingualOdia(titleEn, titleHi) else titleEn,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryBlueDark
                )
                Text(
                    text = if (isHinglish) subtitleHi else if (isOdia) OdiaTranslations.getBilingualOdia(subtitleEn, subtitleHi) else subtitleEn,
                    fontSize = 11.5.sp,
                    color = TextSecondary
                )
            }
        }

        Box(
            modifier = Modifier.clip(RoundedCornerShape(8.dp)).background(AccentAmberContainer).padding(horizontal = 8.dp, vertical = 3.dp)
        ) {
            Text(
                text = badge,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = PrimaryBlueDark
            )
        }
    }
}

@Composable
private fun ConjunctionDetailCard(
    item: ConjunctionItem,
    isHinglish: Boolean,
    isOdia: Boolean = false
) {
    var expanded by remember { mutableStateOf(true) }

    Card(
        modifier = Modifier.fillMaxWidth().testTag("conjunction_card_${item.id}"),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, BorderLight),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            // Header Row
            Row(
                modifier = Modifier.fillMaxWidth().background(PrimaryContainer.copy(alpha = 0.35f)).clickable { expanded =!expanded }.padding(horizontal = 14.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Box(
                        modifier = Modifier.clip(RoundedCornerShape(8.dp)).background(PrimaryBlue).padding(horizontal = 10.dp, vertical = 5.dp)
                    ) {
                        Text(
                            text = item.word,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }

                    Column {
                        Text(
                            text = if (isHinglish) item.roleHi else if (isOdia) OdiaTranslations.getBilingualOdia(item.roleEn, item.roleHi) else item.roleEn,
                            fontSize = 13.5.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        )
                        Text(
                            text = if (isHinglish) item.meaningHi else if (isOdia) OdiaTranslations.getBilingualOdia(item.meaningEn, item.meaningHi) else item.meaningEn,
                            fontSize = 11.5.sp,
                            color = TextSecondary
                        )
                    }
                }

                val conjDefToSpeak = if (isHinglish) "${item.word}. ${item.roleHi}. ${item.meaningHi}" else if (isOdia) "${item.word}. ${OdiaTranslations.getBilingualOdia(item.roleEn, item.roleHi)}. ${OdiaTranslations.getBilingualOdia(item.meaningEn, item.meaningHi)}" else "${item.word}. ${item.roleEn}. ${item.meaningEn}"
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    AudioSpeakerButton(
                        textToSpeak = conjDefToSpeak,
                        tint = PrimaryBlue,
                        size = 28.dp,
                        iconSize = 15.dp,
                        testTag = "audio_conj_card_${item.id}"
                    )
                    Icon(
                        imageVector = if (expanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                        contentDescription = "Toggle Details",
                        tint = PrimaryBlue
                    )
                }
            }

            AnimatedVisibility(
                visible = expanded,
                enter = fadeIn() + expandVertically(),
                exit = fadeOut() + shrinkVertically()
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    // Formula / Pattern
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(8.dp),
                        color = SurfaceLight,
                        border = BorderStroke(1.dp, BorderLight)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = "📐 Pattern:",
                                fontSize = 11.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = PrimaryBlueDark
                            )
                            Text(
                                text = item.formula,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = TextPrimary
                            )
                        }
                    }

                    // Examples
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            text = if (isHinglish) "📌 udaharan (Examples):" else if (isOdia) OdiaTranslations.getBilingualOdia("📌 Everyday Examples:", "📌 udaharan (Examples):") else "📌 Everyday Examples:",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        )

                        // Example 1
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(8.dp),
                            color = Color.White,
                            border = BorderStroke(1.dp, BorderLight)
                        ) {
                            Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                Text(
                                    text = "1. ${item.example1En}",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = TextPrimary
                                )
                                Text(
                                    text = if (isHinglish) item.example1Hi else if (isOdia) OdiaTranslations.getTranslation(item.example1En, item.example1Hi) else "",
                                    fontSize = 11.5.sp,
                                    color = TextSecondary
                                )
                            }
                        }

                        // Example 2
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(8.dp),
                            color = Color.White,
                            border = BorderStroke(1.dp, BorderLight)
                        ) {
                            Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                Text(
                                    text = "2. ${item.example2En}",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = TextPrimary
                                )
                                Text(
                                    text = if (isHinglish) item.example2Hi else if (isOdia) OdiaTranslations.getTranslation(item.example2En, item.example2Hi) else "",
                                    fontSize = 11.5.sp,
                                    color = TextSecondary
                                )
                            }
                        }
                    }

                    // Spoken Tip
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(8.dp),
                        color = AccentAmberContainer.copy(alpha = 0.4f),
                        border = BorderStroke(1.dp, AccentAmber.copy(alpha = 0.3f))
                    ) {
                        Row(
                            modifier = Modifier.padding(10.dp),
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
                                text = if (isHinglish) "bolchal ki tip: ${item.spokenTipHi}" else if (isOdia) OdiaTranslations.getBilingualOdia("Spoken Tip: ${item.spokenTipEn}", "bolchal ki tip: ${item.spokenTipHi}") else "Spoken Tip: ${item.spokenTipEn}",
                                fontSize = 11.5.sp,
                                color = TextPrimary,
                                lineHeight = 16.sp
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ComparisonDetailCard(
    comp: ConjunctionComparison,
    isHinglish: Boolean,
    isOdia: Boolean = false
) {
    var expanded by remember { mutableStateOf(true) }

    Card(
        modifier = Modifier.fillMaxWidth().testTag("comparison_card_${comp.id}"),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, BorderLight),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth().background(AccentAmberContainer.copy(alpha = 0.35f)).clickable { expanded = !expanded }.padding(horizontal = 14.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.CompareArrows,
                        contentDescription = null,
                        tint = AccentAmber,
                        modifier = Modifier.size(20.dp)
                    )
                    Text(
                        text = if (isHinglish) comp.pairTitleHi else if (isOdia) OdiaTranslations.getBilingualOdia(comp.pairTitle, comp.pairTitleHi) else comp.pairTitle,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryBlueDark
                    )
                }

                Icon(
                    imageVector = if (expanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                    contentDescription = "Toggle Comparison",
                    tint = PrimaryBlue
                )
            }

            AnimatedVisibility(
                visible = expanded,
                enter = fadeIn() + expandVertically(),
                exit = fadeOut() + shrinkVertically()
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    // Side-by-side comparison boxes
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        // Item 1 Box
                        Surface(
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(10.dp),
                            color = PrimaryContainer.copy(alpha = 0.4f),
                            border = BorderStroke(1.dp, PrimaryBlue.copy(alpha = 0.2f))
                        ) {
                            Column(
                                modifier = Modifier.padding(10.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = "1. ${comp.item1Name}",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = PrimaryBlueDark
                                )
                                Text(
                                    text = if (isHinglish) comp.item1RoleHi else if (isOdia) OdiaTranslations.getBilingualOdia(comp.item1RoleEn, comp.item1RoleHi) else comp.item1RoleEn,
                                    fontSize = 11.sp,
                                    color = TextSecondary
                                )
                                HorizontalDivider(color = PrimaryBlue.copy(alpha = 0.15f))
                                Text(
                                    text = "e.g. \"${comp.item1ExampleEn}\"",
                                    fontSize = 11.5.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = TextPrimary
                                )
                            }
                        }

                        // Item 2 Box
                        Surface(
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(10.dp),
                            color = SuccessContainer.copy(alpha = 0.4f),
                            border = BorderStroke(1.dp, SuccessGreen.copy(alpha = 0.2f))
                        ) {
                            Column(
                                modifier = Modifier.padding(10.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = "2. ${comp.item2Name}",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = SuccessGreen
                                )
                                Text(
                                    text = if (isHinglish) comp.item2RoleHi else if (isOdia) OdiaTranslations.getBilingualOdia(comp.item2RoleEn, comp.item2RoleHi) else comp.item2RoleEn,
                                    fontSize = 11.sp,
                                    color = TextSecondary
                                )
                                HorizontalDivider(color = SuccessGreen.copy(alpha = 0.15f))
                                Text(
                                    text = "e.g. \"${comp.item2ExampleEn}\"",
                                    fontSize = 11.5.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = TextPrimary
                                )
                            }
                        }
                    }

                    // Key Difference
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(8.dp),
                        color = SurfaceLight,
                        border = BorderStroke(1.dp, BorderLight)
                    ) {
                        Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Text(
                                text = "⚖️ Key Difference:",
                                fontSize = 11.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = PrimaryBlueDark
                            )
                            Text(
                                text = if (isHinglish) comp.keyDifferenceHi else if (isOdia) OdiaTranslations.getBilingualOdia(comp.keyDifferenceEn, comp.keyDifferenceHi) else comp.keyDifferenceEn,
                                fontSize = 12.sp,
                                color = TextPrimary
                            )
                        }
                    }

                    // Golden Rule
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(8.dp),
                        color = AccentAmberContainer.copy(alpha = 0.5f),
                        border = BorderStroke(1.dp, AccentAmber.copy(alpha = 0.4f))
                    ) {
                        Row(
                            modifier = Modifier.padding(10.dp),
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Icon(
                                imageVector = Icons.Default.Star,
                                contentDescription = null,
                                tint = AccentAmber,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = if (isHinglish) comp.goldenRuleHi else if (isOdia) OdiaTranslations.getBilingualOdia(comp.goldenRuleEn, comp.goldenRuleHi) else comp.goldenRuleEn,
                                fontSize = 11.5.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = TextPrimary,
                                lineHeight = 16.sp
                            )
                        }
                    }
                }
            }
        }
    }
}
