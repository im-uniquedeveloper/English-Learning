package com.example.englishapp.ui.screens

import com.example.englishapp.data.isOdia
import com.example.englishapp.data.isHinglish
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Lightbulb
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.englishapp.data.FormalityLevel
import com.example.englishapp.data.FormalityScaleItem
import com.example.englishapp.data.ImperativeCategory
import com.example.englishapp.data.ImperativePatternItem
import com.example.englishapp.data.ImperativesData
import com.example.englishapp.data.LanguageMode
import com.example.englishapp.ui.components.LanguageToggle
import com.example.englishapp.ui.theme.AccentAmber
import com.example.englishapp.ui.theme.AccentAmberContainer
import com.example.englishapp.ui.theme.BorderLight
import com.example.englishapp.ui.theme.PrimaryBlue
import com.example.englishapp.ui.theme.PrimaryBlueDark
import com.example.englishapp.ui.theme.PrimaryContainer
import com.example.englishapp.ui.theme.SuccessContainer
import com.example.englishapp.ui.theme.SuccessGreen
import com.example.englishapp.ui.theme.SurfaceLight
import com.example.englishapp.ui.theme.TextMuted
import com.example.englishapp.ui.theme.TextPrimary
import com.example.englishapp.ui.theme.TextSecondary

enum class ImperativesMainTab {
    PART_A,
    PART_B,
    PART_C
}

enum class ImperativeNotesFilter {
    ALL,
    BASIC_COMMANDS,
    POLITE_REQUESTS,
    MIND_PATTERNS,
    PERMISSION,
    FORMALITY_SCALE
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ImperativesScreen(
    currentLanguageMode: LanguageMode,
    onLanguageToggle: (LanguageMode) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isHinglish = currentLanguageMode == LanguageMode.HINGLISH
    val isOdia = currentLanguageMode == LanguageMode.ODIA
    var selectedTab by remember { mutableStateOf(ImperativesMainTab.PART_A) }
    var selectedNotesFilter by remember { mutableStateOf(ImperativeNotesFilter.ALL) }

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
                            text = if (isHinglish) "Imperatives & Requests" else if (isOdia) OdiaTranslations.getBilingualOdia("Imperatives & Requests", "Imperatives & Requests") else "Imperatives & Requests",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = PrimaryBlueDark
                        )
                        Text(
                            text = if (isHinglish) "Topic 07 • aadesh, nirdesh evam vinamr nivedan" else if (isOdia) OdiaTranslations.getBilingualOdia("Topic 07 • Core English", "Topic 07 • aadesh, nirdesh evam vinamr nivedan") else "Topic 07 • Core English",
                            fontSize = 12.sp,
                            color = TextSecondary
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("imperatives_back_button")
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

            // ── Tabs (Part A, Part B, Part C) ───────────────────────────────
            val tabs = listOf(
                Triple(ImperativesMainTab.PART_A, if (isHinglish) "Part A: nots v niyam" else if (isOdia) OdiaTranslations.getBilingualOdia("Part A: Notes & Patterns", "Part A: nots v niyam") else "Part A: Notes & Patterns", Icons.Default.MenuBook),
                Triple(ImperativesMainTab.PART_B, if (isHinglish) "Part B: vastvik sanvad" else if (isOdia) OdiaTranslations.getBilingualOdia("Part B: Real Dialogues", "Part B: vastvik sanvad") else "Part B: Real Dialogues", Icons.AutoMirrored.Filled.Chat),
                Triple(ImperativesMainTab.PART_C, if (isHinglish) "Part C: gahan abhyas" else if (isOdia) OdiaTranslations.getBilingualOdia("Part C: Practice & Mastery", "Part C: gahan abhyas") else "Part C: Practice & Mastery", Icons.Default.Quiz)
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
                ImperativesMainTab.PART_A -> {
                    ImperativesPartAContent(
                        isHinglish = isHinglish,
                        selectedFilter = selectedNotesFilter,
                        onFilterChange = { selectedNotesFilter = it }
                    )
                }
                ImperativesMainTab.PART_B -> {
                    ImperativesPartBScreen(
                        currentLanguageMode = currentLanguageMode
                    )
                }
                ImperativesMainTab.PART_C -> {
                    ImperativesPartCScreen(
                        currentLanguageMode = currentLanguageMode
                    )
                }
            }
        }
    }
}

// ══════════════════════════════════════════════════════════════════════════
// PART A: COMPREHENSIVE NOTES & PATTERNS
// ══════════════════════════════════════════════════════════════════════════

@Composable
private fun ImperativesPartAContent(
    isHinglish: Boolean,
    selectedFilter: ImperativeNotesFilter,
    onFilterChange: (ImperativeNotesFilter) -> Unit
) {
    val allPatterns = remember { ImperativesData.patternsList }
    val formalityScales = remember { ImperativesData.formalityScale }

    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // ── 1. Intro Card ───────────────────────────────────────────────────
        val impIntroDefText = if (isHinglish) "Imperative vakyon ka upyog Kisi ko Kuch karne ka aadesh dene, nirdesh samjhane (Directions), chetavnee dene ya nimantran dene ke liye hota hai. vheen 'Requests' mein Hum Apni baat ko 'Could you...' ya 'Would you mind...' se atyant vinamr bnate hain." else if (isOdia) OdiaTranslations.getBilingualOdia("Imperatives provide direct instructions, warnings, and invitations using the base verb. Adding polite request patterns (like 'Could you...' and 'Would you mind...') transforms direct commands into respectful, high-level English.", "Imperative vakyon ka upyog Kisi ko Kuch karne ka aadesh dene, nirdesh samjhane (Directions), chetavnee dene ya nimantran dene ke liye hota hai. vheen 'Requests' mein Hum Apni baat ko 'Could you...' ya 'Would you mind...' se atyant vinamr bnate hain.") else "Imperatives provide direct instructions, warnings, and invitations using the base verb. Adding polite request patterns (like 'Could you...' and 'Would you mind...') transforms direct commands into respectful, high-level English."
        Card(
            modifier = Modifier.fillMaxWidth().testTag("imperatives_parta_intro_card"),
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
                                imageVector = Icons.Default.RecordVoiceOver,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                        Column {
                            Text(
                                text = if (isHinglish) "Imperatives & Requests kya hain?" else if (isOdia) OdiaTranslations.getBilingualOdia("What are Imperatives & Requests?", "Imperatives & Requests kya hain?") else "What are Imperatives & Requests?",
                                fontSize = 17.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                            Text(
                                text = if (isHinglish) "aadesh, nirdesh, salah evam shisht nivedan ki kla" else if (isOdia) OdiaTranslations.getBilingualOdia("The Art of Clear Directives and Courteous Requests", "aadesh, nirdesh, salah evam shisht nivedan ki kla") else "The Art of Clear Directives and Courteous Requests",
                                fontSize = 12.sp,
                                color = Color.White.copy(alpha = 0.85f)
                            )
                        }
                    }

                    AudioSpeakerButton(
                        textToSpeak = impIntroDefText,
                        tint = Color.White,
                        size = 30.dp,
                        iconSize = 16.dp,
                        testTag = "audio_imp_intro"
                    )
                }

                Text(
                    text = impIntroDefText,
                    fontSize = 13.sp,
                    color = Color.White.copy(alpha = 0.95f),
                    lineHeight = 18.sp
                )

                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = Color.White.copy(alpha = 0.15f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = if (isHinglish) "💡 mukhy niyam: Imperatives mein 'You' chhupa rehta hai (uda. \"Open the door\"), aur 'Would you mind' ke baad hamesha -ing (closing) aata hai!" else if (isOdia) OdiaTranslations.getBilingualOdia("💡 Golden Rule: In imperatives, 'You' is always omitted (e.g. \"Open the door\"). After 'Would you mind', always use the -ing verb form!", "💡 mukhy niyam: Imperatives mein 'You' chhupa rehta hai (uda. \"Open the door\"), aur 'Would you mind' ke baad hamesha -ing (closing) aata hai!") else "💡 Golden Rule: In imperatives, 'You' is always omitted (e.g. \"Open the door\"). After 'Would you mind', always use the -ing verb form!",
                        fontSize = 11.5.sp,
                        color = Color.White,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.padding(10.dp)
                    )
                }
            }
        }

        // ── 2. Filter Chips for Part A ──────────────────────────────────────
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(
                text = if (isHinglish) "vishay filtar karein:" else if (isOdia) OdiaTranslations.getBilingualOdia("Filter Topics:", "vishay filtar karein:") else "Filter Topics:",
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                color = TextSecondary
            )

            Row(
                modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                SubFilterChip(
                    label = if (isHinglish) "Sabhi niyam (All 8)" else if (isOdia) OdiaTranslations.getBilingualOdia("All Patterns", "Sabhi niyam (All 8)") else "All Patterns",
                    icon = Icons.Default.AutoAwesome,
                    selected = selectedFilter == ImperativeNotesFilter.ALL,
                    onClick = { onFilterChange(ImperativeNotesFilter.ALL) }
                )
                SubFilterChip(
                    label = if (isHinglish) "seedhe aadesh v Don't" else if (isOdia) OdiaTranslations.getBilingualOdia("Commands & Don't", "seedhe aadesh v Don't") else "Commands & Don't",
                    icon = Icons.Default.RecordVoiceOver,
                    selected = selectedFilter == ImperativeNotesFilter.BASIC_COMMANDS,
                    onClick = { onFilterChange(ImperativeNotesFilter.BASIC_COMMANDS) }
                )
                SubFilterChip(
                    label = if (isHinglish) "vinamr Can & Could" else if (isOdia) OdiaTranslations.getBilingualOdia("Can / Could Requests", "vinamr Can & Could") else "Can / Could Requests",
                    icon = Icons.Default.Lightbulb,
                    selected = selectedFilter == ImperativeNotesFilter.POLITE_REQUESTS,
                    onClick = { onFilterChange(ImperativeNotesFilter.POLITE_REQUESTS) }
                )
                SubFilterChip(
                    label = if (isHinglish) "Would you mind + V-ing" else if (isOdia) OdiaTranslations.getBilingualOdia("Would you mind", "Would you mind + V-ing") else "Would you mind",
                    icon = Icons.Default.Star,
                    selected = selectedFilter == ImperativeNotesFilter.MIND_PATTERNS,
                    onClick = { onFilterChange(ImperativeNotesFilter.MIND_PATTERNS) }
                )
                SubFilterChip(
                    label = if (isHinglish) "anumti (May I / Can I)" else if (isOdia) OdiaTranslations.getBilingualOdia("Asking Permission", "anumti (May I / Can I)") else "Asking Permission",
                    icon = Icons.Default.MenuBook,
                    selected = selectedFilter == ImperativeNotesFilter.PERMISSION,
                    onClick = { onFilterChange(ImperativeNotesFilter.PERMISSION) }
                )
                SubFilterChip(
                    label = if (isHinglish) "shishtta ka paimana (Scale)" else if (isOdia) OdiaTranslations.getBilingualOdia("Formality Scale", "shishtta ka paimana (Scale)") else "Formality Scale",
                    icon = Icons.Default.Star,
                    selected = selectedFilter == ImperativeNotesFilter.FORMALITY_SCALE,
                    onClick = { onFilterChange(ImperativeNotesFilter.FORMALITY_SCALE) }
                )
            }
        }

        // ── 3. Pattern Cards ────────────────────────────────────────────────
        val displayedPatterns = remember(selectedFilter) {
            when (selectedFilter) {
                ImperativeNotesFilter.ALL -> allPatterns
                ImperativeNotesFilter.BASIC_COMMANDS -> allPatterns.filter {
                    it.category == ImperativeCategory.BASIC_COMMAND ||
                    it.category == ImperativeCategory.NEGATIVE_COMMAND ||
                    it.category == ImperativeCategory.POLITE_PLEASE
                }
                ImperativeNotesFilter.POLITE_REQUESTS -> allPatterns.filter {
                    it.category == ImperativeCategory.CAN_COULD_REQUEST
                }
                ImperativeNotesFilter.MIND_PATTERNS -> allPatterns.filter {
                    it.category == ImperativeCategory.WOULD_MIND_REQUEST
                }
                ImperativeNotesFilter.PERMISSION -> allPatterns.filter {
                    it.category == ImperativeCategory.PERMISSION_PATTERN
                }
                ImperativeNotesFilter.FORMALITY_SCALE -> emptyList()
            }
        }

        displayedPatterns.forEach { item ->
            PatternCard(item = item, isHinglish = isHinglish)
        }

        // ── 4. Formality Scale Table / Comparison ───────────────────────────
        if (selectedFilter == ImperativeNotesFilter.ALL || selectedFilter == ImperativeNotesFilter.FORMALITY_SCALE) {
            Text(
                text = if (isHinglish) "📊 shishtta ka paimana (Direct ➔ Semi-Polite ➔ Polite ➔ Super Polite):" else if (isOdia) OdiaTranslations.getBilingualOdia("📊 The Formality & Politeness Spectrum:", "📊 shishtta ka paimana (Direct ➔ Semi-Polite ➔ Polite ➔ Super Polite):") else "📊 The Formality & Politeness Spectrum:",
                fontSize = 14.5.sp,
                fontWeight = FontWeight.Bold,
                color = PrimaryBlueDark
            )

            formalityScales.forEach { scale ->
                FormalityScaleCard(scale = scale, isHinglish = isHinglish)
            }
        }

        Spacer(modifier = Modifier.height(28.dp))
    }
}

// ══════════════════════════════════════════════════════════════════════════
// COMPOSABLES FOR PATTERNS & FORMALITY SCALE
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
private fun PatternCard(
    item: ImperativePatternItem,
    isHinglish: Boolean
) {
    var expanded by remember { mutableStateOf(true) }

    Card(
        modifier = Modifier.fillMaxWidth().testTag("pattern_card_${item.id}"),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, BorderLight),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth().background(PrimaryContainer.copy(alpha = 0.35f)).clickable { expanded =!expanded }.padding(horizontal = 14.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (isHinglish) item.patternTitleHi else if (isOdia) OdiaTranslations.getBilingualOdia(item.patternTitle, item.patternTitleHi) else item.patternTitle,
                        fontSize = 14.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryBlueDark
                    )
                    Text(
                        text = if (isHinglish) item.purposeHi else if (isOdia) OdiaTranslations.getBilingualOdia(item.purposeEn, item.purposeHi) else item.purposeEn,
                        fontSize = 11.5.sp,
                        color = TextSecondary
                    )
                }

                Icon(
                    imageVector = if (expanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                    contentDescription = null,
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
                    // Formula Box
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(8.dp),
                        color = SurfaceLight,
                        border = BorderStroke(1.dp, BorderLight)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = "📐 Formula:",
                                fontSize = 11.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = PrimaryBlueDark
                            )
                            Text(
                                text = item.formula,
                                fontSize = 12.5.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = TextPrimary
                            )
                        }
                    }

                    // Explanation
                    val patternExpToSpeak = if (isHinglish) item.explanationHi else if (isOdia) OdiaTranslations.getBilingualOdia(item.explanationEn, item.explanationHi) else item.explanationEn
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.Top,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = patternExpToSpeak,
                            fontSize = 12.5.sp,
                            color = TextPrimary,
                            lineHeight = 17.sp,
                            modifier = Modifier.weight(1f)
                        )
                        AudioSpeakerButton(
                            textToSpeak = patternExpToSpeak,
                            tint = PrimaryBlue,
                            size = 26.dp,
                            iconSize = 14.dp,
                            modifier = Modifier.padding(start = 8.dp),
                            testTag = "audio_imp_pattern_${item.id}"
                        )
                    }

                    // Examples Box
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            text = if (isHinglish) "📌 udaharan (Examples):" else if (isOdia) OdiaTranslations.getBilingualOdia("📌 Spoken Examples:", "📌 udaharan (Examples):") else "📌 Spoken Examples:",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        )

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
                                    color = PrimaryBlueDark
                                )
                                Text(
                                    text = if (isHinglish) item.example1Hi else if (isOdia) OdiaTranslations.getTranslation(item.example1En, item.example1Hi) else "",
                                    fontSize = 11.5.sp,
                                    color = TextSecondary
                                )
                            }
                        }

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
                                    color = PrimaryBlueDark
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
                        color = AccentAmberContainer.copy(alpha = 0.45f),
                        border = BorderStroke(1.dp, AccentAmber.copy(alpha = 0.35f))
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
private fun FormalityScaleCard(
    scale: FormalityScaleItem,
    isHinglish: Boolean
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, BorderLight)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "🎯 Situation: ${if (isHinglish) scale.situationContextHi else if (isOdia) OdiaTranslations.getBilingualOdia(scale.situationContext, scale.situationContextHi) else scale.situationContext}",
                fontSize = 13.5.sp,
                fontWeight = FontWeight.Bold,
                color = PrimaryBlueDark
            )

            // Direct Level
            FormalityLevelRow(
                badge = "Direct",
                badgeBg = AccentAmberContainer,
                badgeTextColor = Color(0xFFB45309),
                sentenceEn = scale.directCommand,
                sentenceHi = scale.directCommandHi
            )

            // Semi-Polite Level
            FormalityLevelRow(
                badge = "Semi-Polite",
                badgeBg = PrimaryContainer,
                badgeTextColor = PrimaryBlueDark,
                sentenceEn = scale.semiPolite,
                sentenceHi = scale.semiPoliteHi
            )

            // Polite Level
            FormalityLevelRow(
                badge = "Polite",
                badgeBg = PrimaryBlue.copy(alpha = 0.15f),
                badgeTextColor = PrimaryBlue,
                sentenceEn = scale.polite,
                sentenceHi = scale.politeHi
            )

            // Very Polite Level
            FormalityLevelRow(
                badge = "Very Polite",
                badgeBg = SuccessContainer,
                badgeTextColor = SuccessGreen,
                sentenceEn = scale.veryPolite,
                sentenceHi = scale.veryPoliteHi
            )

            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp),
                color = SurfaceLight,
                border = BorderStroke(1.dp, BorderLight)
            ) {
                Text(
                    text = "💡 Advice: ${if (isHinglish) scale.bestContextHi else if (isOdia) OdiaTranslations.getBilingualOdia(scale.bestContextEn, scale.bestContextHi) else scale.bestContextEn}",
                    fontSize = 11.sp,
                    color = TextPrimary,
                    modifier = Modifier.padding(8.dp)
                )
            }
        }
    }
}

@Composable
private fun FormalityLevelRow(
    badge: String,
    badgeBg: Color,
    badgeTextColor: Color,
    sentenceEn: String,
    sentenceHi: String
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        color = Color.White,
        border = BorderStroke(1.dp, BorderLight)
    ) {
        Row(
            modifier = Modifier.padding(8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Box(
                modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(badgeBg).padding(horizontal = 6.dp, vertical = 2.dp)
            ) {
                Text(
                    text = badge,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = badgeTextColor
                )
            }

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = sentenceEn,
                    fontSize = 12.5.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = TextPrimary
                )
                Text(
                    text = if (isHinglish) sentenceHi else if (isOdia) OdiaTranslations.getTranslation(sentenceEn, sentenceHi) else "",
                    fontSize = 10.5.sp,
                    color = TextSecondary
                )
            }
        }
    }
}
