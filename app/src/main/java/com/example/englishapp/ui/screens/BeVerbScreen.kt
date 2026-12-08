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
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Forum
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Stars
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
import com.example.englishapp.data.BeVerbDialogueItem
import com.example.englishapp.data.BeVerbExampleItem
import com.example.englishapp.data.BeVerbPracticeQuestion
import com.example.englishapp.data.BeVerbRepository
import com.example.englishapp.data.BeVerbTenseNotes
import com.example.englishapp.data.LanguageMode
import com.example.englishapp.ui.components.LanguageToggle
import com.example.englishapp.ui.theme.ErrorContainer
import com.example.englishapp.ui.theme.ErrorRed
import com.example.englishapp.ui.theme.PrimaryBlue
import com.example.englishapp.ui.theme.PrimaryBlueLight
import com.example.englishapp.ui.theme.PrimaryContainer
import com.example.englishapp.ui.theme.SuccessContainer
import com.example.englishapp.ui.theme.SuccessGreen
import com.example.englishapp.ui.theme.TextMuted
import com.example.englishapp.ui.theme.TextPrimary
import com.example.englishapp.ui.theme.TextSecondary

enum class BeVerbPart {
    PART_A,
    PART_B,
    PART_C
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BeVerbScreen(
    currentLanguageMode: LanguageMode,
    onLanguageToggle: (LanguageMode) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isHinglish = currentLanguageMode == LanguageMode.HINGLISH
    val isOdia = currentLanguageMode == LanguageMode.ODIA
    var currentTab by remember { mutableStateOf(BeVerbPart.PART_A) }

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
                            text = "Be Verb",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        )
                        Text(
                            text = when (currentTab) {
                                BeVerbPart.PART_A -> if (isHinglish) "Part A: Niyam & Formulas" else if (isOdia) OdiaTranslations.getBilingualOdia("Part A: Notes & Rules", "Part A: Niyam & Formulas") else "Part A: Notes & Rules"
                                BeVerbPart.PART_B -> if (isHinglish) "Part B: Rozmarra ke Udaharan" else if (isOdia) OdiaTranslations.getBilingualOdia("Part B: Real-Life Examples", "Part B: Rozmarra ke Udaharan") else "Part B: Real-Life Examples"
                                BeVerbPart.PART_C -> if (isHinglish) "Part C: Abhyas Prashna" else if (isOdia) OdiaTranslations.getBilingualOdia("Part C: Practice Questions", "Part C: Abhyas Prashna") else "Part C: Practice Questions"
                            },
                            fontSize = 12.sp,
                            color = TextMuted
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("be_verb_screen_back_button")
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
                Pair(BeVerbPart.PART_A, "Part A – Notes"),
                Pair(BeVerbPart.PART_B, "Part B – Examples"),
                Pair(BeVerbPart.PART_C, "Part C – Practice")
            )

            val selectedTabIndex = when (currentTab) {
                BeVerbPart.PART_A -> 0
                BeVerbPart.PART_B -> 1
                BeVerbPart.PART_C -> 2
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
                        modifier = Modifier.testTag("be_verb_tab_${pair.first.name.lowercase()}"),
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
                    BeVerbPart.PART_A -> {
                        BeVerbScreenPartA(
                            isHinglish = isHinglish,
                            onGoToPartB = { currentTab = BeVerbPart.PART_B }
                        )
                    }
                    BeVerbPart.PART_B -> {
                        BeVerbScreenPartB(
                            isHinglish = isHinglish,
                            onGoToPartC = { currentTab = BeVerbPart.PART_C }
                        )
                    }
                    BeVerbPart.PART_C -> {
                        BeVerbScreenPartC(isHinglish = isHinglish)
                    }
                }
            }
        }
    }
}

// ---------------------------------------------------------------------
// PART A INTERNAL CONTENT VIEW (Present, Past, Future Collapsible Sections)
// ---------------------------------------------------------------------
@Composable
private fun BeVerbScreenPartA(
    isHinglish: Boolean,
    onGoToPartB: () -> Unit
) {
    val scrollState = rememberScrollState()
    var expandedTenseIndex by remember { mutableIntStateOf(0) } // Default Present open

    val tenses = listOf(
        BeVerbRepository.presentNotes,
        BeVerbRepository.pastNotes,
        BeVerbRepository.futureNotes
    )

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
            colors = CardDefaults.cardColors(containerColor = Color(0xFFEFF6FF)),
            border = BorderStroke(1.dp, Color(0xFFBFDBFE))
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Text(
                    text = if (isHinglish) "Part A – Be Verb Notes & Subject Charts" else if (isOdia) OdiaTranslations.getBilingualOdia("Part A – Be Verb Notes & Rules", "Part A – Be Verb Notes & Subject Charts") else "Part A – Be Verb Notes & Rules",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryBlue
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = if (isHinglish) {
                "Niche diye gaye 3 tenses ko kramashah khol kar niyam, chart aur charon sentence structures samjhein:"
            } else if (isOdia) {
                OdiaTranslations.getBilingualOdia("Expand the three tense sections below in order to learn definitions, subject charts, and all four core sentence patterns:", "Niche diye gaye 3 tenses ko kramashah khol kar niyam, chart aur charon sentence structures samjhein:")
            } else {
                "Expand the three tense sections below in order to learn definitions, subject charts, and all four core sentence patterns:"
            },
                    fontSize = 12.5.sp,
                    color = TextSecondary,
                    lineHeight = 17.sp
                )
            }
        }

        // 3 Collapsible Tense Cards (Present, Past, Future)
        tenses.forEachIndexed { index, tenseNotes ->
            ScreenTenseCard(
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
                .testTag("be_verb_part_a_continue_btn"),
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
private fun ScreenTenseCard(
    notes: BeVerbTenseNotes,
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
                    val beVerbDefText = if (isHinglish) notes.definitionHi else if (isOdia) OdiaTranslations.getBilingualOdia(notes.definitionEn, notes.definitionHi) else notes.definitionEn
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
                                        text = if (isHinglish) "Short Definition (Pribhasha)" else if (isOdia) OdiaTranslations.getBilingualOdia("Short Definition", "Short Definition (Pribhasha)") else "Short Definition",
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = SuccessGreen
                                    )
                                }
                                AudioSpeakerButton(
                                    textToSpeak = beVerbDefText,
                                    tint = SuccessGreen,
                                    size = 28.dp,
                                    iconSize = 15.dp,
                                    testTag = "audio_be_verb_${notes.tenseTitle.lowercase()}"
                                )
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = beVerbDefText,
                                fontSize = 12.5.sp,
                                color = TextPrimary,
                                lineHeight = 17.5.sp
                            )
                        }
                    }

                    // 2. Clear Subject Usage Chart Box
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(8.dp))
                            .background(Color(0xFFF8FAFC))
                            .border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(8.dp))
                            .padding(10.dp)
                    ) {
                        Text(
                            text = if (isHinglish) "Subject Usage Chart (Karta ke sath sahi be-verb):" else if (isOdia) OdiaTranslations.getBilingualOdia("Subject Usage Chart:", "Subject Usage Chart (Karta ke sath sahi be-verb):") else "Subject Usage Chart:",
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
                                    color = PrimaryBlueLight,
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

                    // 3. Four Structures with Examples
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = if (isHinglish) "4 Mukhya Structures & Udaharan:" else if (isOdia) OdiaTranslations.getBilingualOdia("4 Core Structures & Examples:", "4 Mukhya Structures & Udaharan:") else "4 Core Structures & Examples:",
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
// PART B INTERNAL CONTENT VIEW (Present, Past, Future, Daily Dialogues)
// ---------------------------------------------------------------------
@Composable
private fun BeVerbScreenPartB(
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
                    text = if (isHinglish) "Part B – Real-Life Examples" else if (isOdia) OdiaTranslations.getBilingualOdia("Part B – Real-Life Examples", "Part B – Real-Life Examples") else "Part B – Real-Life Examples",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF0F766E)
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = if (isHinglish) {
                "Rozmarra ki zaroori baatcheet ke aasan udaharan (identity, bhavna, jagah) aur practical Q&A dialogs:"
            } else if (isOdia) {
                OdiaTranslations.getBilingualOdia("Clear, natural examples for daily communication showing identity, feelings, location, and question-answer pairs:", "Rozmarra ki zaroori baatcheet ke aasan udaharan (identity, bhavna, jagah) aur practical Q&A dialogs:")
            } else {
                "Clear, natural examples for daily communication showing identity, feelings, location, and question-answer pairs:"
            },
                    fontSize = 12.5.sp,
                    color = TextSecondary,
                    lineHeight = 17.sp
                )
            }
        }

        // Section 1: Present Examples (am / is / are)
        ScreenExampleGroup(
            title = "1. Present Examples (am / is / are)",
            subtitle = if (isHinglish) "Identity, Feelings/State aur Location ke rozana vakya" else if (isOdia) OdiaTranslations.getBilingualOdia("Daily sentences showing identity, state & location", "Identity, Feelings/State aur Location ke rozana vakya") else "Daily sentences showing identity, state & location",
            badgeColor = Color(0xFF0284C7),
            badgeBg = Color(0xFFE0F2FE),
            examples = BeVerbRepository.presentExamples,
            isHinglish = isHinglish
        )

        // Section 2: Past Examples (was / were)
        ScreenExampleGroup(
            title = "2. Past Examples (was / were)",
            subtitle = if (isHinglish) "Beete hue samay ke chote aur aasan udaharan" else if (isOdia) OdiaTranslations.getBilingualOdia("Natural past tense sentences with identity, state & location", "Beete hue samay ke chote aur aasan udaharan") else "Natural past tense sentences with identity, state & location",
            badgeColor = Color(0xFFD97706),
            badgeBg = Color(0xFFFEF3C7),
            examples = BeVerbRepository.pastExamples,
            isHinglish = isHinglish
        )

        // Section 3: Future Examples (will be)
        ScreenExampleGroup(
            title = "3. Future Examples (will be)",
            subtitle = if (isHinglish) "Aane wale samay ke aasan daily communication sentences" else if (isOdia) OdiaTranslations.getBilingualOdia("Simple communication sentences for future states & plans", "Aane wale samay ke aasan daily communication sentences") else "Simple communication sentences for future states & plans",
            badgeColor = Color(0xFF16A34A),
            badgeBg = Color(0xFFDCFCE7),
            examples = BeVerbRepository.futureExamples,
            isHinglish = isHinglish
        )

        // Section 4: Daily Communication Q&A Block
        ScreenDialoguesGroup(
            dialogues = BeVerbRepository.dailyDialogues,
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
                .testTag("be_verb_part_b_continue_btn"),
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
private fun ScreenExampleGroup(
    title: String,
    subtitle: String,
    badgeColor: Color,
    badgeBg: Color,
    examples: List<BeVerbExampleItem>,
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
                            text = item.category,
                            fontSize = 9.5.sp,
                            fontWeight = FontWeight.Bold,
                            color = badgeColor
                        )
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = item.english,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = TextPrimary
                        )
                        val displayMeaning = if (isHinglish) item.hindi else if (isOdia) OdiaTranslations.getTranslation(item.english, item.hindi) else ""; if (displayMeaning.isNotBlank()) { Text(text = displayMeaning,
                                fontSize = 11.sp,
                                color = TextSecondary
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ScreenDialoguesGroup(
    dialogues: List<BeVerbDialogueItem>,
    isHinglish: Boolean
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .widthIn(max = 500.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(Color(0xFFFAF5FF))
            .border(1.5.dp, Color(0xFFE9D5FF), RoundedCornerShape(12.dp))
            .padding(14.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = Icons.Default.Forum,
                contentDescription = null,
                tint = Color(0xFF9333EA),
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = "Daily Communication Q&A Examples",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF9333EA)
            )
        }
        Text(
            text = if (isHinglish) "Short sawal-jawab pairs jo daily life me bole jaate hain:" else if (isOdia) OdiaTranslations.getBilingualOdia("Short real-life question & answer pairs used in daily conversation:", "Short sawal-jawab pairs jo daily life me bole jaate hain:") else "Short real-life question & answer pairs used in daily conversation:",
            fontSize = 12.sp,
            color = TextMuted
        )

        Spacer(modifier = Modifier.height(10.dp))

        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            dialogues.forEach { pair ->
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color.White)
                        .border(1.dp, Color(0xFFF3E8FF), RoundedCornerShape(8.dp))
                        .padding(8.dp)
                ) {
                    // Question bubble
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "Q: ",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF9333EA)
                        )
                        Text(
                            text = pair.question,
                            fontSize = 12.5.sp,
                            fontWeight = FontWeight.SemiBold,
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

                    Spacer(modifier = Modifier.height(3.dp))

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
// PART C INTERNAL CONTENT VIEW (Interactive 10-Question Random Quiz)
// ---------------------------------------------------------------------
@Composable
private fun BeVerbScreenPartC(isHinglish: Boolean) {
    var questions by remember { mutableStateOf(BeVerbRepository.getRandomPracticeSet(10)) }
    var currentIndex by remember { mutableIntStateOf(0) }
    var selectedOptionIndex by remember { mutableStateOf<Int?>(null) }
    var hasAnsweredCurrent by remember { mutableStateOf(false) }
    var correctAnswersCount by remember { mutableIntStateOf(0) }
    var wrongAnswersCount by remember { mutableIntStateOf(0) }
    var isQuizCompleted by remember { mutableStateOf(false) }

    fun resetQuiz() {
        questions = BeVerbRepository.getRandomPracticeSet(10)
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
            ScreenQuizResultCard(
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
                                .testTag("be_verb_screen_opt_$optIndex"),
                            shape = RoundedCornerShape(8.dp),
                            colors = CardDefaults.cardColors(containerColor = containerColor),
                            border = BorderStroke(1.dp, borderColor)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = optionText,
                                    fontSize = 13.5.sp,
                                    fontWeight = if (isSelected || (hasAnsweredCurrent && isCorrectOption)) FontWeight.Bold else FontWeight.Normal,
                                    color = when {
                                        hasAnsweredCurrent && isCorrectOption -> SuccessGreen
                                        hasAnsweredCurrent && isSelected -> ErrorRed
                                        isSelected -> PrimaryBlue
                                        else -> TextPrimary
                                    },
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
                                            contentDescription = "Incorrect",
                                            tint = ErrorRed,
                                            modifier = Modifier.size(20.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // Instant Feedback Banner
                if (hasAnsweredCurrent) {
                    val wasCorrect = selectedOptionIndex == currentQuestion.correctIndex
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 500.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(if (wasCorrect) SuccessContainer else ErrorContainer)
                            .border(1.dp, if (wasCorrect) SuccessGreen else ErrorRed, RoundedCornerShape(8.dp))
                            .padding(10.dp)
                    ) {
                        Column {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = if (wasCorrect) Icons.Default.Check else Icons.Default.Close,
                                    contentDescription = null,
                                    tint = if (wasCorrect) SuccessGreen else ErrorRed,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = if (wasCorrect) {
                                        if (isHinglish) "Sahi Javab! (Correct)" else if (isOdia) OdiaTranslations.getBilingualOdia("Correct!", "Sahi Javab! (Correct)") else "Correct!"
                                    } else {
                                        if (isHinglish) "Galat Javab (Incorrect)" else if (isOdia) OdiaTranslations.getBilingualOdia("Incorrect", "Galat Javab (Incorrect)") else "Incorrect"
                                    },
                                    fontSize = 12.5.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (wasCorrect) SuccessGreen else ErrorRed
                                )
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = if (isHinglish) currentQuestion.explanationHi else if (isOdia) OdiaTranslations.getBilingualOdia(currentQuestion.explanationEn, currentQuestion.explanationHi) else currentQuestion.explanationEn,
                                fontSize = 12.sp,
                                color = TextPrimary,
                                lineHeight = 16.sp
                            )
                        }
                    }

                    // Next Button
                    Button(
                        onClick = {
                            if (currentIndex + 1 < questions.size) {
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
                            .heightIn(min = 46.dp)
                            .testTag("be_verb_screen_next_button"),
                        shape = RoundedCornerShape(8.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue)
                    ) {
                        Text(
                            text = if (currentIndex + 1 < questions.size) {
                                if (isHinglish) "Agla Prashna (Next)" else if (isOdia) OdiaTranslations.getBilingualOdia("Next Question", "Agla Prashna (Next)") else "Next Question"
                            } else {
                                if (isHinglish) "Score Dekhein (View Result)" else if (isOdia) OdiaTranslations.getBilingualOdia("View Final Score", "Score Dekhein (View Result)") else "View Final Score"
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
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
private fun ScreenQuizResultCard(
    totalQuestions: Int,
    correctCount: Int,
    wrongCount: Int,
    isHinglish: Boolean,
    onTryAgain: () -> Unit
) {
    val percentage = (correctCount * 100) / totalQuestions
    val isExcellent = percentage >= 80

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .widthIn(max = 500.dp)
            .testTag("be_verb_screen_result_card"),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.5.dp, if (isExcellent) PrimaryBlue else Color(0xFFCBD5E1)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(54.dp)
                    .clip(CircleShape)
                    .background(if (isExcellent) Color(0xFFFEF3C7) else Color(0xFFE0F2FE)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = if (isExcellent) Icons.Default.EmojiEvents else Icons.Default.Stars,
                    contentDescription = "Trophy",
                    tint = if (isExcellent) Color(0xFFD97706) else PrimaryBlue,
                    modifier = Modifier.size(30.dp)
                )
            }

            Text(
                text = if (isHinglish) "Practice Poori Hui!" else if (isOdia) OdiaTranslations.getBilingualOdia("Practice Completed!", "Practice Poori Hui!") else "Practice Completed!",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )

            // Score Display
            Text(
                text = "$correctCount / $totalQuestions",
                fontSize = 28.sp,
                fontWeight = FontWeight.ExtraBold,
                color = if (isExcellent) SuccessGreen else PrimaryBlue
            )

            Text(
                text = if (isExcellent) {
                    if (isHinglish) "Shandar! Aapne Be Verbs ki daily communication me achhi pakad bana li hai." else if (isOdia) OdiaTranslations.getBilingualOdia("Outstanding! You have mastered daily communication Be Verbs.", "Shandar! Aapne Be Verbs ki daily communication me achhi pakad bana li hai.") else "Outstanding! You have mastered daily communication Be Verbs."
                } else {
                    if (isHinglish) "Achhi koshish! Rozmarra ki baatcheet me am, is, are, was, were ka abhyas jaari rakhein." else if (isOdia) OdiaTranslations.getBilingualOdia("Good effort! Keep practicing daily sentences to gain complete fluency.", "Achhi koshish! Rozmarra ki baatcheet me am, is, are, was, were ka abhyas jaari rakhein.") else "Good effort! Keep practicing daily sentences to gain complete fluency."
                },
                fontSize = 13.sp,
                color = TextSecondary,
                textAlign = TextAlign.Center,
                lineHeight = 18.sp
            )

            HorizontalDivider(color = Color(0xFFE2E8F0))

            // Score breakdown row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                ScreenScoreStatItem(
                    label = if (isHinglish) "Kul Prashna" else if (isOdia) OdiaTranslations.getBilingualOdia("Total Qs", "Kul Prashna") else "Total Qs",
                    value = "$totalQuestions",
                    color = TextPrimary
                )
                ScreenScoreStatItem(
                    label = if (isHinglish) "Sahi" else if (isOdia) OdiaTranslations.getBilingualOdia("Correct", "Sahi") else "Correct",
                    value = "$correctCount",
                    color = SuccessGreen
                )
                ScreenScoreStatItem(
                    label = if (isHinglish) "Galat" else if (isOdia) OdiaTranslations.getBilingualOdia("Wrong", "Galat") else "Wrong",
                    value = "$wrongCount",
                    color = ErrorRed
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Try Again Button
            Button(
                onClick = onTryAgain,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 46.dp)
                    .testTag("be_verb_screen_try_again_button"),
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue)
            ) {
                Icon(
                    imageVector = Icons.Default.Refresh,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = if (isHinglish) "Naye Sawal Try Karein (Fresh Quiz)" else if (isOdia) OdiaTranslations.getBilingualOdia("Try Again (Fresh 10 Questions)", "Naye Sawal Try Karein (Fresh Quiz)") else "Try Again (Fresh 10 Questions)",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
        }
    }
}

@Composable
private fun ScreenScoreStatItem(
    label: String,
    value: String,
    color: Color
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = value,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = color
        )
        Text(
            text = label,
            fontSize = 11.sp,
            color = TextMuted
        )
    }
}
