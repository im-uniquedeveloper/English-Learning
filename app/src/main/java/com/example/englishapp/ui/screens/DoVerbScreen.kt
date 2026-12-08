package com.example.englishapp.ui.screens

import com.example.englishapp.data.isOdia
import com.example.englishapp.data.OdiaTranslations
import com.example.englishapp.ui.components.AudioSpeakerButton

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.HelpOutline
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Forum
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.englishapp.data.DoVerbExampleItem
import com.example.englishapp.data.DoVerbPracticeQuestion
import com.example.englishapp.data.DoVerbRepository
import com.example.englishapp.data.DoVerbTenseNotes
import com.example.englishapp.data.LanguageMode
import com.example.englishapp.ui.components.LanguageToggle
import com.example.englishapp.ui.theme.ErrorContainer
import com.example.englishapp.ui.theme.ErrorRed
import com.example.englishapp.ui.theme.PrimaryBlue
import com.example.englishapp.ui.theme.PrimaryContainer
import com.example.englishapp.ui.theme.SuccessContainer
import com.example.englishapp.ui.theme.SuccessGreen
import com.example.englishapp.ui.theme.TextMuted
import com.example.englishapp.ui.theme.TextPrimary
import com.example.englishapp.ui.theme.TextSecondary

enum class DoVerbPart {
    PART_A,
    PART_B,
    PART_C
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DoVerbScreen(
    currentLanguageMode: LanguageMode,
    onLanguageToggle: (LanguageMode) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isHinglish = currentLanguageMode == LanguageMode.HINGLISH
    val isOdia = currentLanguageMode == LanguageMode.ODIA
    var currentTab by remember { mutableStateOf(DoVerbPart.PART_A) }

    // System back press goes back to Foundation (Home) screen
    BackHandler(enabled = true) {
        onBack()
    }

    Surface(
        modifier = modifier
            .fillMaxSize()
            .statusBarsPadding()
            .navigationBarsPadding(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Top App Bar
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "Do Verb",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        )
                        Text(
                            text = when (currentTab) {
                                DoVerbPart.PART_A -> if (isHinglish) "Part A: Niyam & Subject Charts" else if (isOdia) OdiaTranslations.getBilingualOdia("Part A: Notes & Rules", "Part A: Niyam & Subject Charts") else "Part A: Notes & Rules"
                                DoVerbPart.PART_B -> if (isHinglish) "Part B: Rozmarra ke Udaharan" else if (isOdia) OdiaTranslations.getBilingualOdia("Part B: Real-Life Examples", "Part B: Rozmarra ke Udaharan") else "Part B: Real-Life Examples"
                                DoVerbPart.PART_C -> if (isHinglish) "Part C: Abhyas Prashna" else if (isOdia) OdiaTranslations.getBilingualOdia("Part C: Practice Questions", "Part C: Abhyas Prashna") else "Part C: Practice Questions"
                            },
                            fontSize = 12.sp,
                            color = TextMuted
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("do_verb_screen_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Go Back",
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

            // Horizontal Tabs matching Parts of Speech screen exactly
            val tabList = listOf(
                Pair(DoVerbPart.PART_A, "Part A – Notes"),
                Pair(DoVerbPart.PART_B, "Part B – Examples"),
                Pair(DoVerbPart.PART_C, "Part C – Practice")
            )

            val selectedTabIndex = when (currentTab) {
                DoVerbPart.PART_A -> 0
                DoVerbPart.PART_B -> 1
                DoVerbPart.PART_C -> 2
            }

            ScrollableTabRow(
                selectedTabIndex = selectedTabIndex,
                containerColor = MaterialTheme.colorScheme.surface,
                contentColor = PrimaryBlue,
                edgePadding = 16.dp,
                indicator = { tabPositions ->
                    if (selectedTabIndex < tabPositions.size) {
                        TabRowDefaults.SecondaryIndicator(
                            modifier = Modifier.tabIndicatorOffset(tabPositions[selectedTabIndex]),
                            color = PrimaryBlue,
                            height = 3.dp
                        )
                    }
                }
            ) {
                tabList.forEachIndexed { index, pair ->
                    Tab(
                        selected = selectedTabIndex == index,
                        onClick = { currentTab = pair.first },
                        modifier = Modifier.testTag("do_verb_tab_${pair.first.name.lowercase()}"),
                        text = {
                            Text(
                                text = pair.second,
                                fontWeight = if (selectedTabIndex == index) FontWeight.Bold else FontWeight.Medium,
                                fontSize = 13.sp,
                                textAlign = TextAlign.Center,
                                color = if (selectedTabIndex == index) PrimaryBlue else TextSecondary,
                                maxLines = 1
                            )
                        }
                    )
                }
            }

            // Direct Tab Body Content (Part A active by default, switches to Part B or Part C on click)
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .weight(1f)
            ) {
                when (currentTab) {
                    DoVerbPart.PART_A -> {
                        DoVerbPartAScreen(
                            isHinglish = isHinglish,
                            onGoToPartB = { currentTab = DoVerbPart.PART_B }
                        )
                    }
                    DoVerbPart.PART_B -> {
                        DoVerbPartBScreen(
                            isHinglish = isHinglish,
                            onGoToPartC = { currentTab = DoVerbPart.PART_C }
                        )
                    }
                    DoVerbPart.PART_C -> {
                        DoVerbPartCScreen(isHinglish = isHinglish)
                    }
                }
            }
        }
    }
}

// ---------------------------------------------------------------------
// PART A: NOTES & COLLAPSIBLE TENSE SECTIONS
// ---------------------------------------------------------------------
@Composable
private fun DoVerbPartAScreen(
    isHinglish: Boolean,
    onGoToPartB: () -> Unit
) {
    val scrollState = rememberScrollState()
    // Nested-click behavior: 0 (Present) expanded by default, or click to toggle
    var expandedTenseIndex by remember { mutableIntStateOf(0) }

    val tenses = listOf(
        DoVerbRepository.presentNotes,
        DoVerbRepository.pastNotes,
        DoVerbRepository.futureNotes
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Overview Card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 500.dp),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFEFF6FF)),
            border = BorderStroke(1.dp, Color(0xFFBFDBFE))
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Text(
                    text = if (isHinglish) "Part A – Do Verb Notes & Subject Charts" else if (isOdia) OdiaTranslations.getBilingualOdia("Part A – Do Verb Notes & Rules", "Part A – Do Verb Notes & Subject Charts") else "Part A – Do Verb Notes & Rules",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryBlue
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = if (isHinglish) {
                "Niche diye gaye 3 tenses (Present: Do/Does, Past: Did, Future: Will do) par click karke niyam, subject chart aur 4 sentence structures samjhein:"
            } else if (isOdia) {
                OdiaTranslations.getBilingualOdia("Tap the three tense sections below to study definitions, golden rules, subject charts, and all four sentence structures:", "Niche diye gaye 3 tenses (Present: Do/Does, Past: Did, Future: Will do) par click karke niyam, subject chart aur 4 sentence structures samjhein:")
            } else {
                "Tap the three tense sections below to study definitions, golden rules, subject charts, and all four sentence structures:"
            },
                    fontSize = 12.5.sp,
                    color = TextSecondary,
                    lineHeight = 17.sp
                )
            }
        }

        // 3 Collapsible Tense Cards (Present, Past, Future)
        tenses.forEachIndexed { index, tenseNotes ->
            DoVerbTenseCollapsibleCard(
                notes = tenseNotes,
                isExpanded = expandedTenseIndex == index,
                isHinglish = isHinglish,
                onToggle = {
                    expandedTenseIndex = if (expandedTenseIndex == index) -1 else index
                }
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Continue to Part B Button
        Button(
            onClick = onGoToPartB,
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 500.dp)
                .heightIn(min = 48.dp)
                .testTag("do_verb_part_a_continue_btn"),
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue)
        ) {
            Text(
                text = if (isHinglish) "Agla: Part B – Examples Padhein" else if (isOdia) OdiaTranslations.getBilingualOdia("Next: Continue to Part B – Examples", "Agla: Part B – Examples Padhein") else "Next: Continue to Part B – Examples",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
            Spacer(modifier = Modifier.width(6.dp))
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(18.dp)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
private fun DoVerbTenseCollapsibleCard(
    notes: DoVerbTenseNotes,
    isExpanded: Boolean,
    isHinglish: Boolean,
    onToggle: () -> Unit
) {
    val arrowRotation by animateFloatAsState(
        targetValue = if (isExpanded) 180f else 0f,
        animationSpec = tween(220),
        label = "tense_card_arrow"
    )

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .widthIn(max = 500.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(
            width = if (isExpanded) 1.5.dp else 1.dp,
            color = if (isExpanded) PrimaryBlue else Color(0xFFE2E8F0)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onToggle)
                    .padding(14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = notes.tenseTitle,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (isExpanded) PrimaryBlue else TextPrimary
                    )
                    Text(
                        text = notes.verbsList,
                        fontSize = 12.sp,
                        color = TextMuted
                    )
                }

                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .clip(CircleShape)
                        .background(if (isExpanded) Color(0xFFEFF6FF) else Color(0xFFF1F5F9)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.KeyboardArrowDown,
                        contentDescription = null,
                        tint = if (isExpanded) PrimaryBlue else TextMuted,
                        modifier = Modifier
                            .size(20.dp)
                            .rotate(arrowRotation)
                    )
                }
            }

            AnimatedVisibility(
                visible = isExpanded,
                enter = expandVertically(animationSpec = tween(240)) + fadeIn(),
                exit = shrinkVertically(animationSpec = tween(180)) + fadeOut()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp, vertical = 10.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    HorizontalDivider(color = Color(0xFFF1F5F9))

                    // 1. Definition Box
                    val doVerbDefText = if (isHinglish) notes.definitionHi else if (isOdia) OdiaTranslations.getBilingualOdia(notes.definitionEn, notes.definitionHi) else notes.definitionEn
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(8.dp))
                            .background(Color(0xFFF0FDF4))
                            .border(1.dp, Color(0xFFBBF7D0), RoundedCornerShape(8.dp))
                            .padding(10.dp)
                    ) {
                        Column {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Default.Lightbulb,
                                        contentDescription = null,
                                        tint = SuccessGreen,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = if (isHinglish) "Short Explanation (Aasan Samjhouta)" else if (isOdia) OdiaTranslations.getBilingualOdia("Simple Explanation", "Short Explanation (Aasan Samjhouta)") else "Simple Explanation",
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = SuccessGreen
                                    )
                                }
                                AudioSpeakerButton(
                                    textToSpeak = doVerbDefText,
                                    tint = SuccessGreen,
                                    size = 28.dp,
                                    iconSize = 15.dp,
                                    testTag = "audio_do_verb_${notes.tenseTitle.lowercase()}"
                                )
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = doVerbDefText,
                                fontSize = 12.5.sp,
                                color = TextPrimary,
                                lineHeight = 17.5.sp
                            )
                        }
                    }

                    // 2. Golden Rule Box
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(8.dp))
                            .background(Color(0xFFFFFBEB))
                            .border(1.dp, Color(0xFFFDE68A), RoundedCornerShape(8.dp))
                            .padding(10.dp)
                    ) {
                        Column {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Default.Star,
                                    contentDescription = null,
                                    tint = Color(0xFFD97706),
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = if (isHinglish) "Golden Beginner Rule" else if (isOdia) OdiaTranslations.getBilingualOdia("Key Grammar Rule", "Golden Beginner Rule") else "Key Grammar Rule",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFFB45309)
                                )
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = if (isHinglish) notes.goldenRuleHi else if (isOdia) OdiaTranslations.getBilingualOdia(notes.goldenRuleEn, notes.goldenRuleHi) else notes.goldenRuleEn,
                                fontSize = 12.sp,
                                color = TextPrimary,
                                lineHeight = 17.sp
                            )
                        }
                    }

                    // 3. Clear Subject Usage Chart Box
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(8.dp))
                            .background(Color(0xFFF8FAFC))
                            .border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(8.dp))
                            .padding(10.dp)
                    ) {
                        Text(
                            text = if (isHinglish) "Subject Usage Chart (Karta ke sath sahi form):" else if (isOdia) OdiaTranslations.getBilingualOdia("Subject Usage Chart:", "Subject Usage Chart (Karta ke sath sahi form):") else "Subject Usage Chart:",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = PrimaryBlue
                        )
                        Spacer(modifier = Modifier.height(6.dp))

                        notes.chartRows.forEach { (subject, verb) ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 2.5.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = subject,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = TextPrimary,
                                    modifier = Modifier.weight(1.1f)
                                )
                                Text(
                                    text = "→",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF94A3B8),
                                    modifier = Modifier.padding(horizontal = 4.dp)
                                )
                                Text(
                                    text = verb,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF0369A1),
                                    modifier = Modifier.weight(1.4f)
                                )
                            }
                        }
                    }

                    // 4. Four Structures with Formulas and Examples
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = if (isHinglish) "4 Mukhya Sentence Structures & Udaharan:" else if (isOdia) OdiaTranslations.getBilingualOdia("4 Sentence Structures & Examples:", "4 Mukhya Sentence Structures & Udaharan:") else "4 Sentence Structures & Examples:",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        )

                        notes.structures.forEach { struct ->
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(Color(0xFFF1F5F9))
                                    .padding(8.dp)
                            ) {
                                Column {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = struct.typeName,
                                            fontSize = 11.5.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = PrimaryBlue
                                        )
                                        Text(
                                            text = struct.formula,
                                            fontSize = 11.sp,
                                            color = TextMuted,
                                            fontWeight = FontWeight.Medium
                                        )
                                    }
                                    Spacer(modifier = Modifier.height(3.dp))
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Text(
                                            text = "Ex: ",
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = TextMuted
                                        )
                                        Text(
                                            text = struct.exampleEn,
                                            fontSize = 12.5.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = TextPrimary
                                        )
                                    }
                                    if (isHinglish) {
                                        Text(
                                            text = struct.exampleHi,
                                            fontSize = 11.sp,
                                            color = TextSecondary,
                                            modifier = Modifier.padding(start = 22.dp)
                                        )
                                    } else if (isOdia) {
                                        Text(
                                            text = OdiaTranslations.getTranslation(struct.exampleEn, struct.exampleHi),
                                            fontSize = 11.sp,
                                            color = TextSecondary,
                                            modifier = Modifier.padding(start = 22.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(4.dp))
                }
            }
        }
    }
}

// ---------------------------------------------------------------------
// PART B: REAL-LIFE DAILY EXAMPLES & CONVERSATIONAL Q&A
// ---------------------------------------------------------------------
@Composable
private fun DoVerbPartBScreen(
    isHinglish: Boolean,
    onGoToPartC: () -> Unit
) {
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Section Header Card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 500.dp),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFCCFBF1)),
            border = BorderStroke(1.dp, Color(0xFF99F6E4))
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Text(
                    text = if (isHinglish) "Part B – Real-Life Examples & Q&A" else if (isOdia) OdiaTranslations.getBilingualOdia("Part B – Real-Life Examples & Q&A", "Part B – Real-Life Examples & Q&A") else "Part B – Real-Life Examples & Q&A",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF0F766E)
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = if (isHinglish) {
                "Do, Does, Did aur Will do ke aasan rozmarra ke udaharan aur practical Q&A conversations bina kisi lambe niyam ke:"
            } else if (isOdia) {
                OdiaTranslations.getBilingualOdia("Practical, natural daily communication examples for do/does, did, and will do, including real-life Q&A dialogues:", "Do, Does, Did aur Will do ke aasan rozmarra ke udaharan aur practical Q&A conversations bina kisi lambe niyam ke:")
            } else {
                "Practical, natural daily communication examples for do/does, did, and will do, including real-life Q&A dialogues:"
            },
                    fontSize = 12.5.sp,
                    color = TextSecondary,
                    lineHeight = 17.sp
                )
            }
        }

        // Section 1: Present Examples (Do / Does)
        DoVerbExampleCardGroup(
            title = "1. Present Examples (Do / Does)",
            subtitle = if (isHinglish) "Rojmarra ki aadatein, pasand aur daily routine" else if (isOdia) OdiaTranslations.getBilingualOdia("Everyday routines, habits, likes & common queries", "Rojmarra ki aadatein, pasand aur daily routine") else "Everyday routines, habits, likes & common queries",
            badgeColor = Color(0xFF0284C7),
            badgeBg = Color(0xFFE0F2FE),
            examples = DoVerbRepository.presentExamples,
            isHinglish = isHinglish
        )

        // Section 2: Past Examples (Did / Didn't)
        DoVerbExampleCardGroup(
            title = "2. Past Examples (Did / Didn't)",
            subtitle = if (isHinglish) "Beete hue kal ke aasan aur zaroori vakya" else if (isOdia) OdiaTranslations.getBilingualOdia("Common questions and negative statements about past events", "Beete hue kal ke aasan aur zaroori vakya") else "Common questions and negative statements about past events",
            badgeColor = Color(0xFFD97706),
            badgeBg = Color(0xFFFEF3C7),
            examples = DoVerbRepository.pastExamples,
            isHinglish = isHinglish
        )

        // Section 3: Future Examples (Will do / Won't do)
        DoVerbExampleCardGroup(
            title = "3. Future Examples (Will do / Won't do)",
            subtitle = if (isHinglish) "Bhavishya me kaam karne ya na karne ke vakya" else if (isOdia) OdiaTranslations.getBilingualOdia("Decisions, promises and daily future chores", "Bhavishya me kaam karne ya na karne ke vakya") else "Decisions, promises and daily future chores",
            badgeColor = Color(0xFF16A34A),
            badgeBg = Color(0xFFDCFCE7),
            examples = DoVerbRepository.futureExamples,
            isHinglish = isHinglish
        )

        // Section 4: Short Q&A Conversations
        DoVerbDialoguesCardGroup(
            isHinglish = isHinglish
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Continue to Part C Button
        Button(
            onClick = onGoToPartC,
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 500.dp)
                .heightIn(min = 48.dp)
                .testTag("do_verb_part_b_continue_btn"),
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue)
        ) {
            Text(
                text = if (isHinglish) "Agla: Part C – Practice Shuru Karein" else if (isOdia) OdiaTranslations.getBilingualOdia("Next: Continue to Part C – Practice", "Agla: Part C – Practice Shuru Karein") else "Next: Continue to Part C – Practice",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
            Spacer(modifier = Modifier.width(6.dp))
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(18.dp)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
private fun DoVerbExampleCardGroup(
    title: String,
    subtitle: String,
    badgeColor: Color,
    badgeBg: Color,
    examples: List<DoVerbExampleItem>,
    isHinglish: Boolean
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .widthIn(max = 500.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(Color.White)
            .border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(12.dp))
            .padding(14.dp)
    ) {
        Text(
            text = title,
            fontSize = 14.5.sp,
            fontWeight = FontWeight.Bold,
            color = badgeColor
        )
        Text(
            text = subtitle,
            fontSize = 12.sp,
            color = TextMuted
        )
        Spacer(modifier = Modifier.height(10.dp))

        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            examples.forEach { item ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(6.dp))
                        .background(Color(0xFFF8FAFC))
                        .padding(horizontal = 8.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Box(
                        modifier = Modifier
                            .padding(top = 2.dp)
                            .clip(RoundedCornerShape(4.dp))
                            .background(badgeBg)
                            .padding(horizontal = 5.dp, vertical = 1.dp)
                    ) {
                        Text(
                            text = item.highlightWord,
                            fontSize = 10.5.sp,
                            fontWeight = FontWeight.Bold,
                            color = badgeColor
                        )
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    Column {
                        Text(
                            text = item.english,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = TextPrimary
                        )
                        val displayMeaning = if (isHinglish) item.hindi else if (isOdia) OdiaTranslations.getTranslation(item.english, item.hindi) else ""; if (displayMeaning.isNotBlank()) { Text(text = displayMeaning,
                                fontSize = 11.5.sp,
                                color = TextMuted
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun DoVerbDialoguesCardGroup(isHinglish: Boolean) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .widthIn(max = 500.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(Color.White)
            .border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(12.dp))
            .padding(14.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "4. Daily Q&A Conversations",
                    fontSize = 14.5.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF7C3AED)
                )
                Text(
                    text = if (isHinglish) "Short answers aur practical sawaal-jawaab" else if (isOdia) OdiaTranslations.getBilingualOdia("Short answers & conversational dialogues", "Short answers aur practical sawaal-jawaab") else "Short answers & conversational dialogues",
                    fontSize = 12.sp,
                    color = TextMuted
                )
            }

            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(6.dp))
                    .background(Color(0xFFEDE9FE))
                    .padding(horizontal = 7.dp, vertical = 3.dp)
            ) {
                Text(
                    text = "Q&A Pairs",
                    fontSize = 10.5.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF7C3AED)
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            DoVerbRepository.dailyDialogues.forEach { pair ->
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color(0xFFFBFBFE))
                        .border(1.dp, Color(0xFFE9D5FF), RoundedCornerShape(8.dp))
                        .padding(10.dp)
                ) {
                    // Question bubble
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "Q: ",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF7C3AED)
                        )
                        Text(
                            text = pair.question,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        )
                    }
                    if (isHinglish) {
                        Text(
                            text = "(${pair.questionHi})",
                            fontSize = 10.5.sp,
                            color = TextMuted,
                            modifier = Modifier.padding(start = 18.dp)
                        )
                    } else if (isOdia) {
                        Text(
                            text = "(${OdiaTranslations.getTranslation(pair.question, pair.questionHi)})",
                            fontSize = 10.5.sp,
                            color = TextMuted,
                            modifier = Modifier.padding(start = 18.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(4.dp))

                    // Answer bubble
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "A: ",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = SuccessGreen
                        )
                        Text(
                            text = pair.answer,
                            fontSize = 12.5.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF15803D)
                        )
                    }
                    if (isHinglish) {
                        Text(
                            text = "(${pair.answerHi})",
                            fontSize = 10.5.sp,
                            color = TextMuted,
                            modifier = Modifier.padding(start = 18.dp)
                        )
                    } else if (isOdia) {
                        Text(
                            text = "(${OdiaTranslations.getTranslation(pair.answer, pair.answerHi)})",
                            fontSize = 10.5.sp,
                            color = TextMuted,
                            modifier = Modifier.padding(start = 18.dp)
                        )
                    }
                }
            }
        }
    }
}

// ---------------------------------------------------------------------
// PART C: PRACTICE QUESTIONS (10 Random Questions with Instant Feedback & Try Again)
// ---------------------------------------------------------------------
@Composable
private fun DoVerbPartCScreen(isHinglish: Boolean) {
    var questions by remember { mutableStateOf(DoVerbRepository.getRandomPracticeQuestions(10)) }
    var currentIndex by remember { mutableIntStateOf(0) }
    var selectedOptionIndex by remember { mutableStateOf<Int?>(null) }
    var hasAnsweredCurrent by remember { mutableStateOf(false) }
    var correctAnswersCount by remember { mutableIntStateOf(0) }
    var wrongAnswersCount by remember { mutableIntStateOf(0) }
    var isQuizCompleted by remember { mutableStateOf(false) }

    fun resetQuiz() {
        questions = DoVerbRepository.getRandomPracticeQuestions(10)
        currentIndex = 0
        selectedOptionIndex = null
        hasAnsweredCurrent = false
        correctAnswersCount = 0
        wrongAnswersCount = 0
        isQuizCompleted = false
    }

    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        if (isQuizCompleted) {
            // Final Score Card
            DoVerbQuizResultCard(
                totalQuestions = questions.size,
                correctCount = correctAnswersCount,
                wrongCount = wrongAnswersCount,
                isHinglish = isHinglish,
                onTryAgain = { resetQuiz() }
            )
        } else {
            val currentQuestion = questions.getOrNull(currentIndex)
            if (currentQuestion != null) {
                // Header & Progress
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 500.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Question ${currentIndex + 1} of ${questions.size}",
                        fontSize = 13.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryBlue
                    )

                    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(4.dp))
                                .background(Color(0xFFEDE9FE))
                                .padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = if (isHinglish) currentQuestion.type.labelHi else if (isOdia) OdiaTranslations.getBilingualOdia(currentQuestion.type.labelEn, currentQuestion.type.labelHi) else currentQuestion.type.labelEn,
                                fontSize = 10.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF7C3AED)
                            )
                        }

                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(4.dp))
                                .background(Color(0xFFE0F2FE))
                                .padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = currentQuestion.tenseCategory,
                                fontSize = 10.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF0284C7)
                            )
                        }
                    }
                }

                LinearProgressIndicator(
                    progress = { (currentIndex + 1).toFloat() / questions.size.toFloat() },
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 500.dp)
                        .height(6.dp)
                        .clip(RoundedCornerShape(3.dp)),
                    color = PrimaryBlue,
                    trackColor = Color(0xFFE2E8F0),
                    strokeCap = StrokeCap.Round
                )

                // Prompt Card
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 500.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, Color(0xFFCBD5E1))
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        currentQuestion.contextSentence?.let { ctx ->
                            Text(
                                text = ctx,
                                fontSize = 11.5.sp,
                                color = TextMuted,
                                fontWeight = FontWeight.Medium
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                        }

                        Text(
                            text = currentQuestion.promptEn,
                            fontSize = 14.5.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary,
                            lineHeight = 20.sp
                        )

                        if (isHinglish && currentQuestion.promptHi.isNotBlank()) {
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = currentQuestion.promptHi,
                                fontSize = 12.sp,
                                color = TextSecondary
                            )
                        } else if (isOdia && (currentQuestion.promptEn.isNotBlank() || currentQuestion.promptHi.isNotBlank())) {
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = OdiaTranslations.getBilingualOdia(currentQuestion.promptEn, currentQuestion.promptHi),
                                fontSize = 12.sp,
                                color = TextSecondary
                            )
                        }
                    }
                }

                // Options List
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 500.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    currentQuestion.options.forEachIndexed { optIndex, optionText ->
                        val isSelected = selectedOptionIndex == optIndex
                        val isCorrectOption = optIndex == currentQuestion.correctIndex

                        val containerColor by animateColorAsState(
                            targetValue = when {
                                !hasAnsweredCurrent -> if (isSelected) PrimaryContainer else Color.White
                                isCorrectOption -> SuccessContainer
                                isSelected -> ErrorContainer
                                else -> Color.White
                            },
                            label = "screen_opt_bg"
                        )

                        val borderColor = when {
                            !hasAnsweredCurrent -> if (isSelected) PrimaryBlue else Color(0xFFCBD5E1)
                            isCorrectOption -> SuccessGreen
                            isSelected -> ErrorRed
                            else -> Color(0xFFE2E8F0)
                        }

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable(enabled = !hasAnsweredCurrent) {
                                    selectedOptionIndex = optIndex
                                    hasAnsweredCurrent = true
                                    if (optIndex == currentQuestion.correctIndex) {
                                        correctAnswersCount++
                                    } else {
                                        wrongAnswersCount++
                                    }
                                }
                                .testTag("do_verb_option_$optIndex"),
                            shape = RoundedCornerShape(10.dp),
                            colors = CardDefaults.cardColors(containerColor = containerColor),
                            border = BorderStroke(1.dp, borderColor)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 14.dp, vertical = 12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(24.dp)
                                        .clip(CircleShape)
                                        .background(
                                            when {
                                                !hasAnsweredCurrent -> if (isSelected) PrimaryBlue else Color(0xFFF1F5F9)
                                                isCorrectOption -> SuccessGreen
                                                isSelected -> ErrorRed
                                                else -> Color(0xFFF1F5F9)
                                            }
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = ('A' + optIndex).toString(),
                                        fontSize = 11.5.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (isSelected || (hasAnsweredCurrent && isCorrectOption)) Color.White else TextSecondary
                                    )
                                }

                                Spacer(modifier = Modifier.width(12.dp))

                                Text(
                                    text = optionText,
                                    fontSize = 13.5.sp,
                                    fontWeight = if (isSelected || (hasAnsweredCurrent && isCorrectOption)) FontWeight.Bold else FontWeight.Medium,
                                    color = TextPrimary,
                                    modifier = Modifier.weight(1f)
                                )

                                if (hasAnsweredCurrent) {
                                    if (isCorrectOption) {
                                        Icon(
                                            imageVector = Icons.Default.CheckCircle,
                                            contentDescription = "Correct",
                                            tint = SuccessGreen,
                                            modifier = Modifier.size(20.dp)
                                        )
                                    } else if (isSelected) {
                                        Icon(
                                            imageVector = Icons.Default.Close,
                                            contentDescription = "Wrong",
                                            tint = ErrorRed,
                                            modifier = Modifier.size(20.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // Instant Feedback Box
                if (hasAnsweredCurrent) {
                    val isCorrect = selectedOptionIndex == currentQuestion.correctIndex
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 500.dp),
                        shape = RoundedCornerShape(10.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (isCorrect) Color(0xFFF0FDF4) else Color(0xFFFEF2F2)
                        ),
                        border = BorderStroke(
                            1.dp,
                            if (isCorrect) Color(0xFFBBF7D0) else Color(0xFFFECACA)
                        )
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = if (isCorrect) Icons.Default.CheckCircle else Icons.AutoMirrored.Filled.HelpOutline,
                                    contentDescription = null,
                                    tint = if (isCorrect) SuccessGreen else ErrorRed,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = if (isCorrect) {
                                        if (isHinglish) "Sahi Uttar! (Correct)" else if (isOdia) OdiaTranslations.getBilingualOdia("Correct Answer!", "Sahi Uttar! (Correct)") else "Correct Answer!"
                                    } else {
                                        if (isHinglish) "Kripya Sahi Niyam Samjhein:" else if (isOdia) OdiaTranslations.getBilingualOdia("Explanation:", "Kripya Sahi Niyam Samjhein:") else "Explanation:"
                                    },
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isCorrect) SuccessGreen else ErrorRed
                                )
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = if (isHinglish) currentQuestion.explanationHi else if (isOdia) OdiaTranslations.getBilingualOdia(currentQuestion.explanationEn, currentQuestion.explanationHi) else currentQuestion.explanationEn,
                                fontSize = 12.5.sp,
                                color = TextPrimary,
                                lineHeight = 17.5.sp
                            )
                        }
                    }

                    // Next Question / Finish Button
                    Button(
                        onClick = {
                            if (currentIndex < questions.size - 1) {
                                currentIndex++
                                selectedOptionIndex = null
                                hasAnsweredCurrent = false
                            } else {
                                isQuizCompleted = true
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 500.dp)
                            .heightIn(min = 48.dp)
                            .testTag("do_verb_next_btn"),
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue)
                    ) {
                        Text(
                            text = if (currentIndex < questions.size - 1) {
                                if (isHinglish) "Agla Prashna" else if (isOdia) OdiaTranslations.getBilingualOdia("Next Question", "Agla Prashna") else "Next Question"
                            } else {
                                if (isHinglish) "Score Dekhein" else if (isOdia) OdiaTranslations.getBilingualOdia("See Final Score", "Score Dekhein") else "See Final Score"
                            },
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
private fun DoVerbQuizResultCard(
    totalQuestions: Int,
    correctCount: Int,
    wrongCount: Int,
    isHinglish: Boolean,
    onTryAgain: () -> Unit
) {
    val scorePercentage = if (totalQuestions > 0) (correctCount * 100) / totalQuestions else 0

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .widthIn(max = 500.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, Color(0xFFE2E8F0)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFFEF3C7)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.EmojiEvents,
                    contentDescription = null,
                    tint = Color(0xFFD97706),
                    modifier = Modifier.size(36.dp)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = if (isHinglish) "Do Verb Practice Poora Hua!" else if (isOdia) OdiaTranslations.getBilingualOdia("Practice Quiz Completed!", "Do Verb Practice Poora Hua!") else "Practice Quiz Completed!",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )

            Text(
                text = when {
                    scorePercentage >= 80 -> if (isHinglish) "Shabash! Aapne Do Verbs bahut achhi tarah seekh liye!" else if (isOdia) OdiaTranslations.getBilingualOdia("Excellent! You have mastered Do Verbs!", "Shabash! Aapne Do Verbs bahut achhi tarah seekh liye!") else "Excellent! You have mastered Do Verbs!"
                    scorePercentage >= 50 -> if (isHinglish) "Achha prayas! Thoda aur abhyas karein." else if (isOdia) OdiaTranslations.getBilingualOdia("Good job! A little more practice will make it perfect.", "Achha prayas! Thoda aur abhyas karein.") else "Good job! A little more practice will make it perfect."
                    else -> if (isHinglish) "Dobara try karein aur niyam ek baar fir padhein." else if (isOdia) OdiaTranslations.getBilingualOdia("Don't worry! Review the notes and try again.", "Dobara try karein aur niyam ek baar fir padhein.") else "Don't worry! Review the notes and try again."
                },
                fontSize = 13.sp,
                color = TextMuted,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Score Chips Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "$correctCount / $totalQuestions",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = SuccessGreen
                    )
                    Text(
                        text = if (isHinglish) "Sahi Uttar" else if (isOdia) OdiaTranslations.getBilingualOdia("Correct", "Sahi Uttar") else "Correct",
                        fontSize = 11.5.sp,
                        color = TextMuted
                    )
                }

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "$wrongCount",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = ErrorRed
                    )
                    Text(
                        text = if (isHinglish) "Galat" else if (isOdia) OdiaTranslations.getBilingualOdia("Incorrect", "Galat") else "Incorrect",
                        fontSize = 11.5.sp,
                        color = TextMuted
                    )
                }

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "$scorePercentage%",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryBlue
                    )
                    Text(
                        text = "Score",
                        fontSize = 11.5.sp,
                        color = TextMuted
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Try Again Button with fresh random questions
            Button(
                onClick = onTryAgain,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp)
                    .testTag("do_verb_try_again_btn"),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue)
            ) {
                Icon(
                    imageVector = Icons.Default.Refresh,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = if (isHinglish) "Naye Prashno ke saath Try Again" else if (isOdia) OdiaTranslations.getBilingualOdia("Try Again (Fresh Questions)", "Naye Prashno ke saath Try Again") else "Try Again (Fresh Questions)",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
        }
    }
}
