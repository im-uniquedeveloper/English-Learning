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
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CompareArrows
import androidx.compose.material.icons.filled.DirectionsWalk
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.LocationOn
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
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.englishapp.data.ConfusionItem
import com.example.englishapp.data.LanguageMode
import com.example.englishapp.data.PrepositionConfusion
import com.example.englishapp.data.PrepositionItem
import com.example.englishapp.data.PrepositionMistake
import com.example.englishapp.data.PrepositionsData
import com.example.englishapp.data.SpeakingCombination
import com.example.englishapp.ui.components.LanguageToggle
import com.example.englishapp.ui.theme.AccentAmber
import com.example.englishapp.ui.theme.AccentAmberContainer
import com.example.englishapp.ui.theme.BorderLight
import com.example.englishapp.ui.theme.ErrorContainer
import com.example.englishapp.ui.theme.ErrorRed
import com.example.englishapp.ui.theme.OnErrorContainer
import com.example.englishapp.ui.theme.OnPrimaryContainer
import com.example.englishapp.ui.theme.OnSuccessContainer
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

enum class PrepositionsTab {
    PART_A,
    PART_B,
    PART_C
}

enum class PrepositionSubFilter {
    ALL,
    PLACE,
    TIME,
    MOVEMENT,
    PEOPLE,
    COMBINATIONS,
    CONFUSIONS,
    MISTAKES
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PrepositionsScreen(
    currentLanguageMode: LanguageMode,
    onLanguageToggle: (LanguageMode) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isHinglish = currentLanguageMode == LanguageMode.HINGLISH
    val isOdia = currentLanguageMode == LanguageMode.ODIA
    var currentTab by remember { mutableStateOf(PrepositionsTab.PART_A) }
    var selectedSubFilter by remember { mutableStateOf(PrepositionSubFilter.ALL) }

    // Intercept system back press
    BackHandler(enabled = true) {
        onBack()
    }

    Surface(
        modifier = modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Top App Bar
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = if (isHinglish) "Prepositions (sanbandhbodhak)" else if (isOdia) OdiaTranslations.getBilingualOdia("Prepositions", "Prepositions (sanbandhbodhak)") else "Prepositions",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        )
                        Text(
                            text = if (isHinglish) "Topic 05 • sthan, samay aur disha ke shabd" else if (isOdia) OdiaTranslations.getBilingualOdia("Core Grammar • Topic 05", "Topic 05 • sthan, samay aur disha ke shabd") else "Core Grammar • Topic 05",
                            fontSize = 12.sp,
                            color = TextMuted
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("prepositions_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = TextPrimary
                        )
                    }
                },
                actions = {
                    LanguageToggle(
                        currentMode = currentLanguageMode,
                        onModeSelected = onLanguageToggle,
                        modifier = Modifier.padding(end = 12.dp)
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )

            // Part Navigation Tabs
            ScrollableTabRow(
                selectedTabIndex = currentTab.ordinal,
                edgePadding = 16.dp,
                containerColor = MaterialTheme.colorScheme.surface,
                contentColor = PrimaryBlue,
                indicator = { tabPositions ->
                    TabRowDefaults.SecondaryIndicator(
                        Modifier.tabIndicatorOffset(tabPositions[currentTab.ordinal]),
                        color = PrimaryBlue,
                        height = 3.dp
                    )
                }
            ) {
                Tab(
                    selected = currentTab == PrepositionsTab.PART_A,
                    onClick = { currentTab = PrepositionsTab.PART_A },
                    text = {
                        Text(
                            text = if (isHinglish) "Part A: Prepositions Basics (aadhar)" else if (isOdia) OdiaTranslations.getBilingualOdia("Part A: Basics", "Part A: Prepositions Basics (aadhar)") else "Part A: Basics",
                            fontWeight = if (currentTab == PrepositionsTab.PART_A) FontWeight.Bold else FontWeight.Medium,
                            fontSize = 13.sp
                        )
                    },
                    modifier = Modifier.testTag("tab_prepositions_part_a")
                )

                Tab(
                    selected = currentTab == PrepositionsTab.PART_B,
                    onClick = { currentTab = PrepositionsTab.PART_B },
                    text = {
                        Text(
                            text = if (isHinglish) "Part B: Situations & Usage (vistrit)" else if (isOdia) OdiaTranslations.getBilingualOdia("Part B: Situations", "Part B: Situations & Usage (vistrit)") else "Part B: Situations",
                            fontWeight = if (currentTab == PrepositionsTab.PART_B) FontWeight.Bold else FontWeight.Medium,
                            fontSize = 13.sp
                        )
                    },
                    modifier = Modifier.testTag("tab_prepositions_part_b")
                )

                Tab(
                    selected = currentTab == PrepositionsTab.PART_C,
                    onClick = { currentTab = PrepositionsTab.PART_C },
                    text = {
                        Text(
                            text = if (isHinglish) "Part C: Practice & Quizzes (abhyas)" else if (isOdia) OdiaTranslations.getBilingualOdia("Part C: Practice", "Part C: Practice & Quizzes (abhyas)") else "Part C: Practice",
                            fontWeight = if (currentTab == PrepositionsTab.PART_C) FontWeight.Bold else FontWeight.Medium,
                            fontSize = 13.sp
                        )
                    },
                    modifier = Modifier.testTag("tab_prepositions_part_c")
                )
            }

            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

            // Content Area based on Tab
            when (currentTab) {
                PrepositionsTab.PART_A -> {
                    PrepositionsPartAContent(
                        selectedSubFilter = selectedSubFilter,
                        onSubFilterSelected = { selectedSubFilter = it },
                        isHinglish = isHinglish
                    )
                }
                PrepositionsTab.PART_B -> {
                    PrepositionsPartBContent(
                        isHinglish = isHinglish
                    )
                }
                PrepositionsTab.PART_C -> {
                    PrepositionsPartCContent(
                        isHinglish = isHinglish
                    )
                }
            }
        }
    }
}

@Composable
private fun PrepositionsPartAContent(
    selectedSubFilter: PrepositionSubFilter,
    onSubFilterSelected: (PrepositionSubFilter) -> Unit,
    isHinglish: Boolean,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()

    Column(
        modifier = modifier.fillMaxSize().verticalScroll(scrollState).padding(bottom = 32.dp)
    ) {
        // ══════════════════════════════════════════════════════════════════════
        // HERO INTRO CARD: WHY PREPOSITIONS MATTER IN SPEAKING
        // ══════════════════════════════════════════════════════════════════════
        HeroIntroCard(isHinglish = isHinglish)

        // ══════════════════════════════════════════════════════════════════════
        // SUB-FILTER CHIPS
        // ══════════════════════════════════════════════════════════════════════
        PrepositionsSubFilterRow(
            selectedFilter = selectedSubFilter,
            onFilterSelected = onSubFilterSelected,
            isHinglish = isHinglish
        )

        Spacer(modifier = Modifier.height(16.dp))

        // ══════════════════════════════════════════════════════════════════════
        // SECTION 1: PLACE AND LOCATION
        // ══════════════════════════════════════════════════════════════════════
        if (selectedSubFilter == PrepositionSubFilter.ALL || selectedSubFilter == PrepositionSubFilter.PLACE) {
            SectionHeader(
                number = "01",
                title = if (isHinglish) "Place and Location (sthan aur sthiti)" else if (isOdia) OdiaTranslations.getBilingualOdia("Place & Location", "Place and Location (sthan aur sthiti)") else "Place & Location",
                subtitle = if (isHinglish) "in, on, at, near, next to, behind, in front of, between, opposite" else if (isOdia) OdiaTranslations.getBilingualOdia("in, on, at, near, next to, behind, in front of, between, opposite", "in, on, at, near, next to, behind, in front of, between, opposite") else "in, on, at, near, next to, behind, in front of, between, opposite",
                icon = Icons.Filled.LocationOn,
                accentColor = PrimaryBlueLight
            )

            PrepositionsData.placeAndLocationItems.forEach { item ->
                PrepositionItemCard(
                    item = item,
                    isHinglish = isHinglish,
                    badgeColor = PrimaryBlueLight,
                    badgeBg = PrimaryContainer
                )
            }

            Spacer(modifier = Modifier.height(20.dp))
        }

        // ══════════════════════════════════════════════════════════════════════
        // SECTION 2: TIME
        // ══════════════════════════════════════════════════════════════════════
        if (selectedSubFilter == PrepositionSubFilter.ALL || selectedSubFilter == PrepositionSubFilter.TIME) {
            SectionHeader(
                number = "02",
                title = if (isHinglish) "Time (samay aur samyavdhi)" else if (isOdia) OdiaTranslations.getBilingualOdia("Time Prepositions", "Time (samay aur samyavdhi)") else "Time Prepositions",
                subtitle = if (isHinglish) "at, on, in, before, after, until, by" else if (isOdia) OdiaTranslations.getBilingualOdia("at, on, in, before, after, until, by", "at, on, in, before, after, until, by") else "at, on, in, before, after, until, by",
                icon = Icons.Filled.AccessTime,
                accentColor = Color(0xFF0284C7)
            )

            PrepositionsData.timeItems.forEach { item ->
                PrepositionItemCard(
                    item = item,
                    isHinglish = isHinglish,
                    badgeColor = Color(0xFF0284C7),
                    badgeBg = Color(0xFFE0F2FE)
                )
            }

            Spacer(modifier = Modifier.height(20.dp))
        }

        // ══════════════════════════════════════════════════════════════════════
        // SECTION 3: MOVEMENT AND DIRECTION
        // ══════════════════════════════════════════════════════════════════════
        if (selectedSubFilter == PrepositionSubFilter.ALL || selectedSubFilter == PrepositionSubFilter.MOVEMENT) {
            SectionHeader(
                number = "03",
                title = if (isHinglish) "Movement and Direction (gti aur disha)" else if (isOdia) OdiaTranslations.getBilingualOdia("Movement & Direction", "Movement and Direction (gti aur disha)") else "Movement & Direction",
                subtitle = if (isHinglish) "to, from, into, out of, across, through, towards" else if (isOdia) OdiaTranslations.getBilingualOdia("to, from, into, out of, across, through, towards", "to, from, into, out of, across, through, towards") else "to, from, into, out of, across, through, towards",
                icon = Icons.Filled.DirectionsWalk,
                accentColor = Color(0xFF059669)
            )

            PrepositionsData.movementItems.forEach { item ->
                PrepositionItemCard(
                    item = item,
                    isHinglish = isHinglish,
                    badgeColor = Color(0xFF059669),
                    badgeBg = Color(0xFFD1FAE5)
                )
            }

            Spacer(modifier = Modifier.height(20.dp))
        }

        // ══════════════════════════════════════════════════════════════════════
        // SECTION 4: PEOPLE AND THINGS
        // ══════════════════════════════════════════════════════════════════════
        if (selectedSubFilter == PrepositionSubFilter.ALL || selectedSubFilter == PrepositionSubFilter.PEOPLE) {
            SectionHeader(
                number = "04",
                title = if (isHinglish) "People and Things (vyakti aur vastuen)" else if (isOdia) OdiaTranslations.getBilingualOdia("People & Things", "People and Things (vyakti aur vastuen)") else "People & Things",
                subtitle = if (isHinglish) "with, for, about, of" else if (isOdia) OdiaTranslations.getBilingualOdia("with, for, about, of", "with, for, about, of") else "with, for, about, of",
                icon = Icons.Filled.Groups,
                accentColor = Color(0xFF7C3AED)
            )

            PrepositionsData.peopleAndThingsItems.forEach { item ->
                PrepositionItemCard(
                    item = item,
                    isHinglish = isHinglish,
                    badgeColor = Color(0xFF7C3AED),
                    badgeBg = Color(0xFFEDE9FE)
                )
            }

            Spacer(modifier = Modifier.height(20.dp))
        }

        // ══════════════════════════════════════════════════════════════════════
        // SECTION 5: COMMON SPEAKING COMBINATIONS
        // ══════════════════════════════════════════════════════════════════════
        if (selectedSubFilter == PrepositionSubFilter.ALL || selectedSubFilter == PrepositionSubFilter.COMBINATIONS) {
            SectionHeader(
                number = "05",
                title = if (isHinglish) "Common Speaking Combinations (bolchal ke pakke jode)" else if (isOdia) OdiaTranslations.getBilingualOdia("Common Speaking Combinations", "Common Speaking Combinations (bolchal ke pakke jode)") else "Common Speaking Combinations",
                subtitle = if (isHinglish) "wait for, listen to, talk to, look at, pay for, agree with, depend on..." else if (isOdia) OdiaTranslations.getBilingualOdia("Fixed verb + preposition pairs in everyday spoken English", "wait for, listen to, talk to, look at, pay for, agree with, depend on...") else "Fixed verb + preposition pairs in everyday spoken English",
                icon = Icons.Filled.RecordVoiceOver,
                accentColor = AccentAmber
            )

            Card(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = AccentAmberContainer.copy(alpha = 0.45f)),
                border = BorderStroke(1.dp, AccentAmber.copy(alpha = 0.3f))
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Filled.Lightbulb,
                        contentDescription = "Tip",
                        tint = AccentAmber,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (isHinglish) "English mein Kuch Verbs ke saath Prepositions phiksd hote hain. jaise 'listen to me' (kabhi 'listen me' n bolen)." else if (isOdia) OdiaTranslations.getBilingualOdia("These verbs always take specific prepositions. Learn them as single chunks for natural fluency!", "English mein Kuch Verbs ke saath Prepositions phiksd hote hain. jaise 'listen to me' (kabhi 'listen me' n bolen).") else "These verbs always take specific prepositions. Learn them as single chunks for natural fluency!",
                        fontSize = 12.sp,
                        color = TextPrimary,
                        lineHeight = 17.sp
                    )
                }
            }

            PrepositionsData.speakingCombinations.forEach { combo ->
                SpeakingCombinationCard(combo = combo, isHinglish = isHinglish)
            }

            Spacer(modifier = Modifier.height(20.dp))
        }

        // ══════════════════════════════════════════════════════════════════════
        // SECTION 6: COMMON CONFUSIONS
        // ══════════════════════════════════════════════════════════════════════
        if (selectedSubFilter == PrepositionSubFilter.ALL || selectedSubFilter == PrepositionSubFilter.CONFUSIONS) {
            SectionHeader(
                number = "06",
                title = if (isHinglish) "Common Confusions (aksar hone vale bhram)" else if (isOdia) OdiaTranslations.getBilingualOdia("Common Confusions", "Common Confusions (aksar hone vale bhram)") else "Common Confusions",
                subtitle = if (isHinglish) "in vs on vs at (sthan & samay), to vs for (disha bnam uddeshy)" else if (isOdia) OdiaTranslations.getBilingualOdia("In/On/At for Place & Time, To vs. For comparisons", "in vs on vs at (sthan & samay), to vs for (disha bnam uddeshy)") else "In/On/At for Place & Time, To vs. For comparisons",
                icon = Icons.Filled.CompareArrows,
                accentColor = Color(0xFFEA580C)
            )

            PrepositionsData.commonConfusions.forEach { confusion ->
                PrepositionConfusionCard(confusion = confusion, isHinglish = isHinglish)
            }

            Spacer(modifier = Modifier.height(20.dp))
        }

        // ══════════════════════════════════════════════════════════════════════
        // SECTION 7: COMMON MISTAKES
        // ══════════════════════════════════════════════════════════════════════
        if (selectedSubFilter == PrepositionSubFilter.ALL || selectedSubFilter == PrepositionSubFilter.MISTAKES) {
            SectionHeader(
                number = "07",
                title = if (isHinglish) "Common Mistakes (Wrong ❌ → Correct ✅)" else if (isOdia) OdiaTranslations.getBilingualOdia("Common Mistakes", "Common Mistakes (Wrong ❌ → Correct ✅)") else "Common Mistakes",
                subtitle = if (isHinglish) "aksar bolee jaane valee galtiyan aur Unke sahi roop" else if (isOdia) OdiaTranslations.getBilingualOdia("Real speaking mistakes with immediate corrections", "aksar bolee jaane valee galtiyan aur Unke sahi roop") else "Real speaking mistakes with immediate corrections",
                icon = Icons.Filled.ErrorOutline,
                accentColor = ErrorRed
            )

            PrepositionsData.commonMistakes.forEach { mistake ->
                PrepositionMistakeCard(mistake = mistake, isHinglish = isHinglish)
            }

            Spacer(modifier = Modifier.height(20.dp))
        }

        // Bottom takeaway box
        TakeawaySummaryCard(isHinglish = isHinglish)
    }
}

// ══════════════════════════════════════════════════════════════════════════════
// COMPONENT: HERO INTRO CARD
// ══════════════════════════════════════════════════════════════════════════════
@Composable
private fun HeroIntroCard(
    isHinglish: Boolean,
    modifier: Modifier = Modifier
) {
    val prepIntroDefText = if (isHinglish) {
        "Prepositions (in, on, at, to, for, with) vakyon mein logon, jaghon, samay aur kaam ko Aapas mein jodte hain. inke bina vaky adhoora ya toota huaa lagta hai."
    } else if (isOdia) {
        OdiaTranslations.getBilingualOdia("Prepositions connect people, places, times, and actions. They give your sentences precision, rhythm, and natural clarity.", "Prepositions (in, on, at, to, for, with) vakyon mein logon, jaghon, samay aur kaam ko Aapas mein jodte hain. inke bina vaky adhoora ya toota huaa lagta hai.")
    } else {
        "Prepositions connect people, places, times, and actions. They give your sentences precision, rhythm, and natural clarity."
    }
    Card(
        modifier = modifier.fillMaxWidth().padding(16.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = PrimaryBlueDark
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    modifier = Modifier.weight(1f, fill = false),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier.size(36.dp).clip(CircleShape).background(PrimaryBlueLight),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Filled.AutoAwesome,
                            contentDescription = "Intro",
                            tint = Color.White,
                            modifier = Modifier.size(20.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(10.dp))

                    Column {
                        Text(
                            text = if (isHinglish) "Prepositions kyon zaroori hain?" else if (isOdia) OdiaTranslations.getBilingualOdia("Why Prepositions Matter in Speaking", "Prepositions kyon zaroori hain?") else "Why Prepositions Matter in Speaking",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Text(
                            text = if (isHinglish) "The Bridge of Natural English" else if (isOdia) OdiaTranslations.getBilingualOdia("The Connecting Glue of Sentences", "The Bridge of Natural English") else "The Connecting Glue of Sentences",
                            fontSize = 12.sp,
                            color = PrimaryContainer
                        )
                    }
                }

                AudioSpeakerButton(
                    textToSpeak = prepIntroDefText,
                    tint = Color.White,
                    size = 30.dp,
                    iconSize = 16.dp,
                    testTag = "audio_prep_intro"
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = prepIntroDefText,
                fontSize = 13.sp,
                color = Color.White.copy(alpha = 0.9f),
                lineHeight = 19.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Comparison Pill Box
            Row(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).background(Color.White.copy(alpha = 0.12f)).padding(10.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Without Preposition ❌",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color(0xFFFCA5A5)
                    )
                    Text(
                        text = "\"I wait bus stop Monday.\"",
                        fontSize = 12.sp,
                        fontStyle = FontStyle.Italic,
                        color = Color.White.copy(alpha = 0.8f)
                    )
                }

                Spacer(modifier = Modifier.width(8.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "With Prepositions ✅",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color(0xFF86EFAC)
                    )
                    Text(
                        text = "\"I wait at the bus stop on Monday.\"",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }
        }
    }
}

// ══════════════════════════════════════════════════════════════════════════════
// COMPONENT: SUB FILTER ROW
// ══════════════════════════════════════════════════════════════════════════════
@Composable
private fun PrepositionsSubFilterRow(
    selectedFilter: PrepositionSubFilter,
    onFilterSelected: (PrepositionSubFilter) -> Unit,
    isHinglish: Boolean,
    modifier: Modifier = Modifier
) {
    val filters = listOf(
        PrepositionSubFilter.ALL to if (isHinglish) "Sabhi (All)" else if (isOdia) OdiaTranslations.getBilingualOdia("All", "Sabhi (All)") else "All",
        PrepositionSubFilter.PLACE to if (isHinglish) "1. sthan (Place)" else if (isOdia) OdiaTranslations.getBilingualOdia("1. Place", "1. sthan (Place)") else "1. Place",
        PrepositionSubFilter.TIME to if (isHinglish) "2. samay (Time)" else if (isOdia) OdiaTranslations.getBilingualOdia("2. Time", "2. samay (Time)") else "2. Time",
        PrepositionSubFilter.MOVEMENT to if (isHinglish) "3. gti (Movement)" else if (isOdia) OdiaTranslations.getBilingualOdia("3. Movement", "3. gti (Movement)") else "3. Movement",
        PrepositionSubFilter.PEOPLE to if (isHinglish) "4. sanbandh (People/Things)" else if (isOdia) OdiaTranslations.getBilingualOdia("4. People & Things", "4. sanbandh (People/Things)") else "4. People & Things",
        PrepositionSubFilter.COMBINATIONS to if (isHinglish) "5. jode (Speaking Pairs)" else if (isOdia) OdiaTranslations.getBilingualOdia("5. Pairs", "5. jode (Speaking Pairs)") else "5. Pairs",
        PrepositionSubFilter.CONFUSIONS to if (isHinglish) "6. bhram (Confusions)" else if (isOdia) OdiaTranslations.getBilingualOdia("6. Confusions", "6. bhram (Confusions)") else "6. Confusions",
        PrepositionSubFilter.MISTAKES to if (isHinglish) "7. galtiyan (Mistakes)" else if (isOdia) OdiaTranslations.getBilingualOdia("7. Mistakes", "7. galtiyan (Mistakes)") else "7. Mistakes"
    )

    Row(
        modifier = modifier.fillMaxWidth().horizontalScroll(rememberScrollState()).padding(horizontal = 16.dp, vertical = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        filters.forEach { (filter, label) ->
            val isSelected = selectedFilter == filter
            Box(
                modifier = Modifier.clip(RoundedCornerShape(20.dp)).background(
                        if (isSelected) PrimaryBlue else MaterialTheme.colorScheme.surface
                    ).border(
                        width = 1.dp,
                        color = if (isSelected) PrimaryBlue else BorderLight,
                        shape = RoundedCornerShape(20.dp)
                    ).clickable { onFilterSelected(filter) }.padding(horizontal = 12.dp, vertical = 7.dp).testTag("filter_chip_${filter.name.lowercase()}")
            ) {
                Text(
                    text = label,
                    fontSize = 12.sp,
                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                    color = if (isSelected) Color.White else TextSecondary
                )
            }
        }
    }
}

// ══════════════════════════════════════════════════════════════════════════════
// COMPONENT: SECTION HEADER
// ══════════════════════════════════════════════════════════════════════════════
@Composable
private fun SectionHeader(
    number: String,
    title: String,
    subtitle: String,
    icon: ImageVector,
    accentColor: Color,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier.size(34.dp).clip(CircleShape).background(accentColor.copy(alpha = 0.15f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = accentColor,
                modifier = Modifier.size(18.dp)
            )
        }

        Spacer(modifier = Modifier.width(10.dp))

        Column(modifier = Modifier.weight(1f)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier.clip(RoundedCornerShape(4.dp)).background(accentColor).padding(horizontal = 5.dp, vertical = 1.dp)
                ) {
                    Text(
                        text = "SEC $number",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = title,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
            }
            Text(
                text = subtitle,
                fontSize = 12.sp,
                color = TextMuted,
                maxLines = 1
            )
        }
    }
}

// ══════════════════════════════════════════════════════════════════════════════
// COMPONENT: PREPOSITION ITEM CARD (For Sections 1, 2, 3, 4)
// ══════════════════════════════════════════════════════════════════════════
@Composable
private fun PrepositionItemCard(
    item: PrepositionItem,
    isHinglish: Boolean,
    badgeColor: Color,
    badgeBg: Color,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(1.dp, BorderLight),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(14.dp)
        ) {
            // Header Row: Preposition Badge + Hindi Meaning + Quick Tag
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier.clip(RoundedCornerShape(8.dp)).background(badgeBg).padding(horizontal = 10.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = item.preposition,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = badgeColor
                        )
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    Text(
                        text = if (isOdia) OdiaTranslations.getBilingualOdia("", item.hindiMeaning) else item.hindiMeaning,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = TextSecondary
                    )
                }

                // Daily life chip indicator
                Box(
                    modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(AccentAmberContainer.copy(alpha = 0.6f)).padding(horizontal = 6.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = item.dailyLifeContext,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Medium,
                        color = TextPrimary
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Short Definition
            val prepShortDef = if (isHinglish) item.shortDefinitionHi else if (isOdia) OdiaTranslations.getBilingualOdia(item.shortDefinition, item.shortDefinitionHi) else item.shortDefinition
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = prepShortDef,
                    fontSize = 13.sp,
                    color = TextPrimary,
                    lineHeight = 18.sp,
                    modifier = Modifier.weight(1f)
                )
                AudioSpeakerButton(
                    textToSpeak = prepShortDef,
                    tint = badgeColor,
                    size = 26.dp,
                    iconSize = 14.dp,
                    modifier = Modifier.padding(start = 8.dp),
                    testTag = "audio_prep_item_${item.preposition}"
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // When to Use Tip (Pill)
            Box(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)).padding(horizontal = 10.dp, vertical = 6.dp)
            ) {
                Row(verticalAlignment = Alignment.Top) {
                    Text(
                        text = "💡 Tip: ",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = badgeColor
                    )
                    Text(
                        text = if (isHinglish) item.whenToUseHi else if (isOdia) OdiaTranslations.getBilingualOdia(item.whenToUse, item.whenToUseHi) else item.whenToUse,
                        fontSize = 12.sp,
                        color = TextSecondary,
                        lineHeight = 16.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Examples List
            Text(
                text = if (isHinglish) "udaharan (Examples):" else if (isOdia) OdiaTranslations.getBilingualOdia("Examples:", "udaharan (Examples):") else "Examples:",
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = TextMuted
            )

            Spacer(modifier = Modifier.height(4.dp))

            item.examples.forEach { example ->
                Row(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 3.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Text(
                        text = "• ",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = badgeColor
                    )
                    Column {
                        // Highlighted English
                        Text(
                            text = buildAnnotatedString {
                                val full = example.english
                                val target = item.preposition
                                val index = full.indexOf(target, ignoreCase = true)
                                if (index!= -1) {
                                    append(full.substring(0, index))
                                    withStyle(
                                        SpanStyle(
                                            fontWeight = FontWeight.Bold,
                                            color = badgeColor
                                        )
                                    ) {
                                        append(full.substring(index, index + target.length))
                                    }
                                    append(full.substring(index + target.length))
                                } else {
                                    append(full)
                                }
                            },
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Medium,
                            color = TextPrimary
                        )

                        Text(
                            text = if (isOdia) OdiaTranslations.getTranslation(example.english, example.hindi) else example.hindi,
                            fontSize = 11.sp,
                            color = TextMuted
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // ══════════════════════════════════════════════════════════════════
            // DAILY LIFE LINE HIGHLIGHT (delee laiph lain)
            // ══════════════════════════════════════════════════════════════════
            Box(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).background(Color(0xFFFEF9C3).copy(alpha = 0.8f)).border(1.dp, Color(0xFFFDE047), RoundedCornerShape(10.dp)).padding(10.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier.size(26.dp).clip(CircleShape).background(AccentAmber),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.Chat,
                            contentDescription = "Daily Line",
                            tint = Color.White,
                            modifier = Modifier.size(14.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    Column {
                        Text(
                            text = if (isHinglish) "🗣️ delee laiph lain:" else if (isOdia) OdiaTranslations.getBilingualOdia("🗣️ Daily Life Spoken Line:", "🗣️ delee laiph lain:") else "🗣️ Daily Life Spoken Line:",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF854D0E)
                        )
                        Text(
                            text = "“${item.dailyLifeLine}”",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        )
                        Text(
                            text = if (isHinglish) item.dailyLifeLineHi else if (isOdia) OdiaTranslations.getTranslation(item.dailyLifeLine, item.dailyLifeLineHi) else "",
                            fontSize = 11.sp,
                            color = TextSecondary
                        )
                    }
                }
            }
        }
    }
}

// ══════════════════════════════════════════════════════════════════════════════
// COMPONENT: SPEAKING COMBINATION CARD (Section 5)
// ══════════════════════════════════════════════════════════════════════════
@Composable
private fun SpeakingCombinationCard(
    combo: SpeakingCombination,
    isHinglish: Boolean,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 5.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, BorderLight),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Box(
                    modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(AccentAmberContainer).padding(horizontal = 8.dp, vertical = 3.dp)
                ) {
                    Text(
                        text = combo.verbWithPrep,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFFB45309)
                    )
                }

                Text(
                    text = if (isOdia) OdiaTranslations.getBilingualOdia(combo.verbWithPrep, combo.hindiMeaning) else combo.hindiMeaning,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = TextSecondary
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = if (isHinglish) "matalab: ${combo.englishMeaning}" else if (isOdia) "ଅର୍ଥ: ${OdiaTranslations.getBilingualOdia(combo.englishMeaning, combo.englishMeaning)}" else combo.englishMeaning,
                fontSize = 12.sp,
                color = TextPrimary
            )

            Spacer(modifier = Modifier.height(6.dp))

            // Example Row
            Row(verticalAlignment = Alignment.Top) {
                Text(text = "👉 ", fontSize = 12.sp)
                Column {
                    Text(
                        text = combo.exampleEn,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        color = PrimaryBlue
                    )
                    Text(
                        text = if (isHinglish) combo.exampleHi else if (isOdia) OdiaTranslations.getTranslation(combo.exampleEn, combo.exampleHi) else "",
                        fontSize = 11.sp,
                        color = TextMuted
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Daily Line & Tip
            Row(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(SurfaceLight.copy(alpha = 0.7f)).border(1.dp, BorderLight, RoundedCornerShape(8.dp)).padding(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Filled.RecordVoiceOver,
                    contentDescription = null,
                    tint = AccentAmber,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Column {
                    val lineSuffix = if (isHinglish) " (${combo.dailyLineHi})" else if (isOdia) " (${OdiaTranslations.getTranslation(combo.dailyLine, combo.dailyLineHi)})" else ""
                    Text(
                        text = "“${combo.dailyLine}”$lineSuffix",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                    Text(
                        text = "⚡ ${combo.speakingTip}",
                        fontSize = 10.sp,
                        color = Color(0xFFB45309)
                    )
                }
            }
        }
    }
}

// ══════════════════════════════════════════════════════════════════════════════
// COMPONENT: PREPOSITION CONFUSION CARD (Section 6)
// ══════════════════════════════════════════════════════════════════════════════
@Composable
private fun PrepositionConfusionCard(
    confusion: PrepositionConfusion,
    isHinglish: Boolean,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, Color(0xFFFED7AA)),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(14.dp)
        ) {
            // Header
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier.size(28.dp).clip(CircleShape).background(Color(0xFFFFEDD5)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.CompareArrows,
                        contentDescription = null,
                        tint = Color(0xFFEA580C),
                        modifier = Modifier.size(16.dp)
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = if (isHinglish) confusion.titleHi else if (isOdia) OdiaTranslations.getBilingualOdia(confusion.titleEn, confusion.titleHi) else confusion.titleEn,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = if (isHinglish) confusion.overviewHi else if (isOdia) OdiaTranslations.getBilingualOdia(confusion.overviewEn, confusion.overviewHi) else confusion.overviewEn,
                fontSize = 12.sp,
                color = TextSecondary,
                lineHeight = 17.sp
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Comparison Breakdown Table / Pills
            confusion.items.forEach { item ->
                Row(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp).clip(RoundedCornerShape(8.dp)).background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)).padding(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier.size(32.dp).clip(RoundedCornerShape(6.dp)).background(PrimaryBlue),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = item.prepWord,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White
                        )
                    }

                    Spacer(modifier = Modifier.width(10.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (isHinglish) item.ruleLabelHi else if (isOdia) OdiaTranslations.getBilingualOdia(item.ruleLabel, item.ruleLabelHi) else item.ruleLabel,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = PrimaryBlueLight
                        )
                        Text(
                            text = item.exampleSentence,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium,
                            color = TextPrimary
                        )
                        Text(
                            text = if (isHinglish) item.exampleHindi else if (isOdia) OdiaTranslations.getTranslation(item.exampleSentence, item.exampleHindi) else "",
                            fontSize = 10.sp,
                            color = TextMuted
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Speaking Summary Line
            Box(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(Color(0xFFFEF3C7)).padding(8.dp)
            ) {
                Text(
                    text = "🎯 ${confusion.speakingSummary}",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF92400E)
                )
            }
        }
    }
}

// ══════════════════════════════════════════════════════════════════════════════
// COMPONENT: PREPOSITION MISTAKE CARD (Section 7)
// ══════════════════════════════════════════════════════════════════════════
@Composable
private fun PrepositionMistakeCard(
    mistake: PrepositionMistake,
    isHinglish: Boolean,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, BorderLight),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(12.dp)
        ) {
            // Category Badge
            Box(
                modifier = Modifier.clip(RoundedCornerShape(4.dp)).background(MaterialTheme.colorScheme.surfaceVariant).padding(horizontal = 6.dp, vertical = 2.dp)
            ) {
                Text(
                    text = mistake.errorCategory,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextSecondary
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Wrong Row
            Row(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(ErrorContainer.copy(alpha = 0.5f)).padding(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Filled.Cancel,
                    contentDescription = "Wrong",
                    tint = ErrorRed,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Column {
                    Text(
                        text = "WRONG ❌",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = OnErrorContainer
                    )
                    Text(
                        text = "\"${mistake.incorrectSentence}\"",
                        fontSize = 13.sp,
                        color = TextPrimary
                    )
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Correct Row
            Row(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(SuccessContainer.copy(alpha = 0.5f)).padding(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Filled.CheckCircle,
                    contentDescription = "Correct",
                    tint = SuccessGreen,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Column {
                    Text(
                        text = "CORRECT ✅",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = OnSuccessContainer
                    )
                    Text(
                        text = "\"${mistake.correctSentence}\"",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Why it's wrong explanation
            Text(
                text = if (isHinglish) "kaaran: ${mistake.whyWrongHi}" else if (isOdia) OdiaTranslations.getBilingualOdia("Why: ${mistake.whyWrongEn}", "kaaran: ${mistake.whyWrongHi}") else "Why: ${mistake.whyWrongEn}",
                fontSize = 12.sp,
                color = TextSecondary,
                lineHeight = 16.sp
            )

            Spacer(modifier = Modifier.height(4.dp))

            // Speaking tip
            Text(
                text = "💡 Spoken Tip: ${mistake.speakingTip}",
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold,
                color = PrimaryBlueLight
            )
        }
    }
}

// ══════════════════════════════════════════════════════════════════════════════
// COMPONENT: TAKEAWAY SUMMARY CARD
// ══════════════════════════════════════════════════════════════════════════
@Composable
private fun TakeawaySummaryCard(
    isHinglish: Boolean,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth().padding(16.dp),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = PrimaryContainer.copy(alpha = 0.5f)
        ),
        border = BorderStroke(1.dp, PrimaryBlueLight.copy(alpha = 0.3f))
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Filled.Star,
                    contentDescription = "Summary",
                    tint = PrimaryBlue,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = if (isHinglish) "Part A: mukhy niyam saransh (Key Takeaways)" else if (isOdia) OdiaTranslations.getBilingualOdia("Part A Summary & Golden Rules", "Part A: mukhy niyam saransh (Key Takeaways)") else "Part A Summary & Golden Rules",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryBlue
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            val points = if (isHinglish) listOf(
                "sthan ke liye: In = band jagah ya shahar, On = satah, At = nishchit bindu.",
                "samay ke liye: In = mheene/saal, On = din/tareekh, At = ghadi ka steek samay.",
                "gti ke liye: Into = andar jaana, Out of = bahar nikalna, Across = par karna.",
                "bolchal ke jode: 'Listen to', 'Wait for', 'Talk to' ko ek saath bolen."
            ) else if (isOdia) listOf(
                "ସ୍ଥାନ ପାଇଁ: In = ଆବଦ୍ଧ ସ୍ଥାନ ବା ସହର, On = ଉପର ପୃଷ୍ଠଭୂମି, At = ନିର୍ଦ୍ଦିଷ୍ଟ ବିନ୍ଦୁ।",
                "ସମୟ ପାଇଁ: In = ମାସ/ବର୍ଷ, On = ଦିନ/ତାରିଖ, At = ଘଣ୍ଟାର ନିର୍ଦ୍ଦିଷ୍ଟ ସମୟ।",
                "ଗତି ପାଇଁ: Into = ଭିତରକୁ ଯିବା, Out of = ବାହାରକୁ ଆସିବା, Across = ପାର ହେବା।",
                "କଥାବାର୍ତ୍ତା ଯୋଡ଼ି: 'Listen to', 'Wait for', 'Talk to' କୁ ଏକତ୍ର କୁହନ୍ତୁ।"
            ) else listOf(
                "Place: In = Enclosed/City, On = Surface/Street, At = Specific Point/Address.",
                "Time: In = Months/Years, On = Days/Dates, At = Exact Clock Time.",
                "Movement: Into = Entering, Out of = Exiting, Across = Crossing 2D surface.",
                "Speaking Pairs: Always treat 'Listen to', 'Wait for', 'Talk to' as single units."
            )

            points.forEach { point ->
                Row(
                    modifier = Modifier.padding(vertical = 2.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Text(text = "✓ ", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = PrimaryBlueLight)
                    Text(text = point, fontSize = 12.sp, color = TextPrimary, lineHeight = 16.sp)
                }
            }
        }
    }
}

// ══════════════════════════════════════════════════════════════════════════════
// COMPONENT: PLACEHOLDER TAB FOR PART B & C
// ══════════════════════════════════════════════════════════════════════════════
@Composable
private fun PrepositionsPlaceholderTab(
    title: String,
    description: String,
    isHinglish: Boolean,
    onSwitchToPartA: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(
            modifier = Modifier.size(64.dp).clip(CircleShape).background(PrimaryContainer),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Filled.AutoAwesome,
                contentDescription = null,
                tint = PrimaryBlue,
                modifier = Modifier.size(32.dp)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = title,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = TextPrimary
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = description,
            fontSize = 13.sp,
            color = TextSecondary,
            lineHeight = 18.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier.clip(RoundedCornerShape(10.dp)).clickable { onSwitchToPartA() },
            colors = CardDefaults.cardColors(containerColor = PrimaryBlue)
        ) {
            Text(
                text = if (isHinglish) "Part A: Basics seekhen ➔" else if (isOdia) OdiaTranslations.getBilingualOdia("Explore Part A Basics ➔", "Part A: Basics seekhen ➔") else "Explore Part A Basics ➔",
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp)
            )
        }
    }
}
