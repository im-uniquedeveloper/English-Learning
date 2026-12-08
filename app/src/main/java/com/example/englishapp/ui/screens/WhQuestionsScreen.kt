package com.example.englishapp.ui.screens

import com.example.englishapp.data.isOdia
import com.example.englishapp.data.OdiaTranslations
import com.example.englishapp.ui.components.AudioSpeakerButton

import androidx.activity.compose.BackHandler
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
import androidx.compose.foundation.layout.heightIn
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
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.ChatBubbleOutline
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CompareArrows
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Forum
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.TableChart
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
import com.example.englishapp.data.LanguageMode
import com.example.englishapp.data.WhComparisonItem
import com.example.englishapp.data.WhExample
import com.example.englishapp.data.WhQuestionsRepository
import com.example.englishapp.data.WhRevisionItem
import com.example.englishapp.data.WhWordItem
import com.example.englishapp.ui.components.LanguageToggle
import com.example.englishapp.ui.theme.AccentAmber
import com.example.englishapp.ui.theme.AccentAmberContainer
import com.example.englishapp.ui.theme.PrimaryBlue
import com.example.englishapp.ui.theme.PrimaryBlueLight
import com.example.englishapp.ui.theme.PrimaryContainer
import com.example.englishapp.ui.theme.TextMuted
import com.example.englishapp.ui.theme.TextPrimary
import com.example.englishapp.ui.theme.TextSecondary

enum class WhQuestionsTab {
    PART_A,
    PART_B,
    PART_C
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WhQuestionsScreen(
    currentLanguageMode: LanguageMode,
    onLanguageToggle: (LanguageMode) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isHinglish = currentLanguageMode == LanguageMode.HINGLISH
    val isOdia = currentLanguageMode == LanguageMode.ODIA
    var currentTab by remember { mutableStateOf(WhQuestionsTab.PART_A) }
    var selectedWordFilter by remember { mutableStateOf<String?>(null) }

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
                            text = if (isHinglish) "WH-Questions (prashn shabd)" else if (isOdia) OdiaTranslations.getBilingualOdia("WH-Question Family", "WH-Questions (prashn shabd)") else "WH-Question Family",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        )
                        Text(
                            text = if (isHinglish) "Topic 03 • 9 mukhy prashn shabd" else if (isOdia) OdiaTranslations.getBilingualOdia("Core Grammar • 9 Core WH-Words", "Topic 03 • 9 mukhy prashn shabd") else "Core Grammar • 9 Core WH-Words",
                            fontSize = 12.sp,
                            color = TextMuted
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("wh_questions_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back to Core",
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

            // Tabs: Part A - Notes, Part B - How-Family, Part C - Practice
            ScrollableTabRow(
                selectedTabIndex = currentTab.ordinal,
                containerColor = MaterialTheme.colorScheme.surface,
                contentColor = PrimaryBlue,
                edgePadding = 16.dp,
                indicator = { tabPositions ->
                    if (currentTab.ordinal < tabPositions.size) {
                        TabRowDefaults.SecondaryIndicator(
                            modifier = Modifier.tabIndicatorOffset(tabPositions[currentTab.ordinal]),
                            color = PrimaryBlue,
                            height = 3.dp
                        )
                    }
                }
            ) {
                Tab(
                    selected = currentTab == WhQuestionsTab.PART_A,
                    onClick = { currentTab = WhQuestionsTab.PART_A },
                    text = {
                        Text(
                            text = if (isHinglish) "Part A - Introduction (prichay)" else if (isOdia) OdiaTranslations.getBilingualOdia("Part A - Introduction", "Part A - Introduction (prichay)") else "Part A - Introduction",
                            fontWeight = if (currentTab == WhQuestionsTab.PART_A) FontWeight.Bold else FontWeight.Medium,
                            fontSize = 13.5.sp,
                            color = if (currentTab == WhQuestionsTab.PART_A) PrimaryBlue else TextMuted
                        )
                    },
                    modifier = Modifier.testTag("wh_tab_part_a")
                )

                Tab(
                    selected = currentTab == WhQuestionsTab.PART_B,
                    onClick = { currentTab = WhQuestionsTab.PART_B },
                    text = {
                        Text(
                            text = if (isHinglish) "Part B - Master (mastar)" else if (isOdia) OdiaTranslations.getBilingualOdia("Part B - Master", "Part B - Master (mastar)") else "Part B - Master",
                            fontWeight = if (currentTab == WhQuestionsTab.PART_B) FontWeight.Bold else FontWeight.Medium,
                            fontSize = 13.5.sp,
                            color = if (currentTab == WhQuestionsTab.PART_B) PrimaryBlue else TextMuted
                        )
                    },
                    modifier = Modifier.testTag("wh_tab_part_b")
                )

                Tab(
                    selected = currentTab == WhQuestionsTab.PART_C,
                    onClick = { currentTab = WhQuestionsTab.PART_C },
                    text = {
                        Text(
                            text = if (isHinglish) "Part C - Practice (abhyas)" else if (isOdia) OdiaTranslations.getBilingualOdia("Part C - Practice", "Part C - Practice (abhyas)") else "Part C - Practice",
                            fontWeight = if (currentTab == WhQuestionsTab.PART_C) FontWeight.Bold else FontWeight.Medium,
                            fontSize = 13.5.sp,
                            color = if (currentTab == WhQuestionsTab.PART_C) PrimaryBlue else TextMuted
                        )
                    },
                    modifier = Modifier.testTag("wh_tab_part_c")
                )
            }

            // Tab Content
            when (currentTab) {
                WhQuestionsTab.PART_A -> {
                    WhPartAContent(
                        isHinglish = isHinglish,
                        selectedFilter = selectedWordFilter,
                        onFilterSelected = { selectedWordFilter = it }
                    )
                }
                WhQuestionsTab.PART_B -> {
                    WhPartBContent(isHinglish = isHinglish)
                }
                WhQuestionsTab.PART_C -> {
                    WhPartCContent(isHinglish = isHinglish)
                }
            }
        }
    }
}

@Composable
private fun WhPartAContent(
    isHinglish: Boolean,
    selectedFilter: String?,
    onFilterSelected: (String?) -> Unit,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()
    val allWords = WhQuestionsRepository.whWordsList
    val displayedWords = if (selectedFilter == null) {
        allWords
    } else {
        allWords.filter { it.id == selectedFilter }
    }

    Column(
        modifier = modifier.fillMaxSize().verticalScroll(scrollState).padding(horizontal = 16.dp, vertical = 14.dp)
    ) {
        // Section 1: Hero Card / Overview of WH-Questions
        WhOverviewHeroCard(isHinglish = isHinglish)

        Spacer(modifier = Modifier.height(18.dp))

        // Section 2: Conversational Question Formula
        WhFormulaCard(isHinglish = isHinglish)

        Spacer(modifier = Modifier.height(20.dp))

        // Section 3: Interactive Filter Pills
        Text(
            text = if (isHinglish) "9 mukhy prashn shabd chunen (9 Core WH-Words)" else if (isOdia) OdiaTranslations.getBilingualOdia("The 9 Core WH-Question Words", "9 mukhy prashn shabd chunen (9 Core WH-Words)") else "The 9 Core WH-Question Words",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = TextPrimary
        )
        Text(
            text = if (isHinglish) "Kisi bhi shabd par taip karke Uska upyog aur dainik udaharan dekhen" else if (isOdia) OdiaTranslations.getBilingualOdia("Tap on any word to focus on its meaning, usage, and real-life examples", "Kisi bhi shabd par taip karke Uska upyog aur dainik udaharan dekhen") else "Tap on any word to focus on its meaning, usage, and real-life examples",
            fontSize = 12.sp,
            color = TextMuted,
            modifier = Modifier.padding(top = 2.dp, bottom = 10.dp)
        )

        Row(
            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // "All" pill
            FilterPill(
                title = if (isHinglish) "Sabhi (All 9)" else if (isOdia) OdiaTranslations.getBilingualOdia("All (9)", "Sabhi (All 9)") else "All (9)",
                isSelected = selectedFilter == null,
                onClick = { onFilterSelected(null) },
                testTag = "wh_filter_all"
            )

            allWords.forEach { wordItem ->
                FilterPill(
                    title = wordItem.word,
                    isSelected = selectedFilter == wordItem.id,
                    onClick = {
                        onFilterSelected(if (selectedFilter == wordItem.id) null else wordItem.id)
                    },
                    testTag = "wh_filter_${wordItem.id}"
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Section 4: Display the WH-Word Cards
        displayedWords.forEach { wordItem ->
            WhWordDetailCard(
                wordItem = wordItem,
                isHinglish = isHinglish
            )
            Spacer(modifier = Modifier.height(16.dp))
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Section 5: Key Comparisons (Basic Intro)
        WhComparisonsSection(isHinglish = isHinglish)

        Spacer(modifier = Modifier.height(22.dp))

        // Section 6: Quick Revision Chart
        WhRevisionChartSection(isHinglish = isHinglish)

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
private fun WhOverviewHeroCard(isHinglish: Boolean) {
    val whIntroDefText = if (isHinglish) {
        "WH-Questions Ve sawal hote hain jinka jawab sirph 'haan' ya 'na' (Yes/No) mein nahi diya jaa sakta. Yeh sawal Kisi vyakti, jagah, samay, kaaran, treeke ya cheez ki vishisht jankaree (Specific Information) pane ke liye poochhe jaate hain."
    } else if (isOdia) {
        OdiaTranslations.getBilingualOdia("WH-Questions are open-ended questions that ask for specific information (such as people, places, times, reasons, or methods) rather than just a simple 'Yes' or 'No'.", "WH-Questions Ve sawal hote hain jinka jawab sirph 'haan' ya 'na' (Yes/No) mein nahi diya jaa sakta. Yeh sawal Kisi vyakti, jagah, samay, kaaran, treeke ya cheez ki vishisht jankaree (Specific Information) pane ke liye poochhe jaate hain.")
    } else {
        "WH-Questions are open-ended questions that ask for specific information (such as people, places, times, reasons, or methods) rather than just a simple 'Yes' or 'No'."
    }
    Card(
        modifier = Modifier.fillMaxWidth().testTag("wh_overview_hero_card"),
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
                    modifier = Modifier.weight(1f, fill = false),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier.size(38.dp).clip(CircleShape).background(PrimaryBlue),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Psychology,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(22.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Column {
                        Text(
                            text = if (isHinglish) "WH-sawal kya hote hain?" else if (isOdia) OdiaTranslations.getBilingualOdia("What are WH-Questions?", "WH-sawal kya hote hain?") else "What are WH-Questions?",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = PrimaryBlue
                        )
                        Text(
                            text = if (isHinglish) "vishisht jankaree mangne ke liye" else if (isOdia) OdiaTranslations.getBilingualOdia("Open-Ended Questions for Information", "vishisht jankaree mangne ke liye") else "Open-Ended Questions for Information",
                            fontSize = 12.sp,
                            color = TextSecondary
                        )
                    }
                }

                AudioSpeakerButton(
                    textToSpeak = whIntroDefText,
                    tint = PrimaryBlue,
                    size = 30.dp,
                    iconSize = 16.dp,
                    testTag = "audio_wh_intro"
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = whIntroDefText,
                fontSize = 13.5.sp,
                lineHeight = 20.sp,
                color = TextPrimary
            )

            Spacer(modifier = Modifier.height(12.dp))

            // 3 Key Pillars
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                PillarBadge(
                    icon = Icons.Default.ChatBubbleOutline,
                    title = if (isHinglish) "batcheet shuroo karna" else if (isOdia) OdiaTranslations.getBilingualOdia("Start Dialogues", "batcheet shuroo karna") else "Start Dialogues",
                    modifier = Modifier.weight(1f)
                )
                PillarBadge(
                    icon = Icons.Default.HelpOutline,
                    title = if (isHinglish) "vivaran janna" else if (isOdia) OdiaTranslations.getBilingualOdia("Get Details", "vivaran janna") else "Get Details",
                    modifier = Modifier.weight(1f)
                )
                PillarBadge(
                    icon = Icons.Default.CheckCircle,
                    title = if (isHinglish) "sandeh door karna" else if (isOdia) OdiaTranslations.getBilingualOdia("Clarify Facts", "sandeh door karna") else "Clarify Facts",
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
private fun PillarBadge(
    icon: ImageVector,
    title: String,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(10.dp))
            .background(Color.White)
            .border(1.dp, PrimaryBlueLight.copy(alpha = 0.2f), RoundedCornerShape(10.dp))
            .padding(horizontal = 6.dp, vertical = 8.dp)
            .heightIn(min = 62.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = PrimaryBlueLight,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = title,
                fontSize = 10.5.sp,
                fontWeight = FontWeight.SemiBold,
                color = TextPrimary,
                lineHeight = 13.sp,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )
        }
    }
}

@Composable
private fun WhFormulaCard(isHinglish: Boolean) {
    Card(
        modifier = Modifier.fillMaxWidth().testTag("wh_formula_card"),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f, fill = false)
                ) {
                    Icon(
                        imageVector = Icons.Default.AutoAwesome,
                        contentDescription = null,
                        tint = AccentAmber,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (isHinglish) "dainik bolchal ka phormoola (Basic Question Formula)" else if (isOdia) OdiaTranslations.getBilingualOdia("Conversational Question Formula", "dainik bolchal ka phormoola (Basic Question Formula)") else "Conversational Question Formula",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = if (isHinglish) {
                "English mein 90% WH-sawal is aasan kram se bante hain:"
            } else if (isOdia) {
                OdiaTranslations.getBilingualOdia("Most spoken English WH-questions follow this standard structure:", "English mein 90% WH-sawal is aasan kram se bante hain:")
            } else {
                "Most spoken English WH-questions follow this standard structure:"
            },
                fontSize = 12.sp,
                color = TextSecondary
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Visual Formula Container
            Box(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).background(Color(0xFFF1F5F9)).border(1.dp, Color(0xFFCBD5E1), RoundedCornerShape(10.dp)).padding(10.dp)
            ) {
                Text(
                    text = "WH-Word  +  Helping Verb (is / do / did / can)  +  Subject  +  Main Verb  +...?",
                    fontSize = 12.5.sp,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryBlue,
                    lineHeight = 18.sp
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Formula Breakdown Chips
            Row(
                modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                FormulaSamplePill(wh = "Where", helping = "do", subject = "you", verb = "live?")
                FormulaSamplePill(wh = "Why", helping = "are", subject = "you", verb = "late?")
                FormulaSamplePill(wh = "What", helping = "did", subject = "he", verb = "say?")
                FormulaSamplePill(wh = "How", helping = "can", subject = "I", verb = "help?")
            }
        }
    }
}

@Composable
private fun FormulaSamplePill(
    wh: String,
    helping: String,
    subject: String,
    verb: String
) {
    Box(
        modifier = Modifier.clip(RoundedCornerShape(8.dp)).background(Color.White).border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(8.dp)).padding(horizontal = 8.dp, vertical = 5.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(text = wh, color = Color(0xFF2563EB), fontWeight = FontWeight.Bold, fontSize = 11.5.sp)
            Text(text = " + ", color = TextMuted, fontSize = 11.sp)
            Text(text = helping, color = Color(0xFFD97706), fontWeight = FontWeight.SemiBold, fontSize = 11.5.sp)
            Text(text = " + ", color = TextMuted, fontSize = 11.sp)
            Text(text = subject, color = Color(0xFF059669), fontWeight = FontWeight.SemiBold, fontSize = 11.5.sp)
            Text(text = " + ", color = TextMuted, fontSize = 11.sp)
            Text(text = verb, color = TextPrimary, fontWeight = FontWeight.Medium, fontSize = 11.5.sp)
        }
    }
}

@Composable
private fun WhWordDetailCard(
    wordItem: WhWordItem,
    isHinglish: Boolean
) {
    Card(
        modifier = Modifier.fillMaxWidth().testTag("wh_word_card_${wordItem.id}"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Header Row: Icon + Word + Hindi Meaning Pill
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
                        modifier = Modifier.size(36.dp).clip(CircleShape).background(wordItem.badgeBg),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = wordItem.icon,
                            contentDescription = null,
                            tint = wordItem.badgeColor,
                            modifier = Modifier.size(20.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(10.dp))

                    Column {
                        Text(
                            text = wordItem.word,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        )
                        Text(
                            text = if (isHinglish) wordItem.hindiMeaning else if (isOdia) OdiaTranslations.getBilingualOdia(wordItem.word, wordItem.hindiMeaning) else "",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium,
                            color = wordItem.badgeColor
                        )
                    }
                }

                Box(
                    modifier = Modifier.clip(RoundedCornerShape(8.dp)).background(wordItem.badgeBg).padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = if (isHinglish) "mukhy shabd" else if (isOdia) OdiaTranslations.getBilingualOdia("Core Word", "mukhy shabd") else "Core Word",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = wordItem.badgeColor,
                        maxLines = 1
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Purpose / Asking for Box
            val whWordDefText = if (isHinglish) wordItem.explanationHi else if (isOdia) OdiaTranslations.getBilingualOdia(wordItem.explanationEn, wordItem.explanationHi) else wordItem.explanationEn
            Box(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).background(Color(0xFFF8FAFC)).border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(10.dp)).padding(10.dp)
            ) {
                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            modifier = Modifier.weight(1f, fill = false),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = if (isHinglish) "poochhne ka uddeshy:" else if (isOdia) OdiaTranslations.getBilingualOdia("Asks For:", "poochhne ka uddeshy:") else "Asks For:",
                                fontSize = 11.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = TextMuted
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = if (isHinglish) wordItem.askingForHi else if (isOdia) OdiaTranslations.getBilingualOdia(wordItem.askingForEn, wordItem.askingForHi) else wordItem.askingForEn,
                                fontSize = 12.5.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = TextPrimary
                            )
                        }

                        AudioSpeakerButton(
                            textToSpeak = whWordDefText,
                            tint = wordItem.badgeColor,
                            size = 26.dp,
                            iconSize = 14.dp,
                            testTag = "audio_wh_word_${wordItem.id}"
                        )
                    }

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = whWordDefText,
                        fontSize = 12.sp,
                        color = TextSecondary,
                        lineHeight = 17.sp
                    )
                }
            }

            // Special Note (e.g. for Whom or How)
            if (wordItem.specialNoteEn!= null || wordItem.specialNoteHi!= null) {
                Spacer(modifier = Modifier.height(10.dp))
                Box(
                    modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).background(AccentAmberContainer.copy(alpha = 0.5f)).border(1.dp, AccentAmber.copy(alpha = 0.4f), RoundedCornerShape(10.dp)).padding(10.dp)
                ) {
                    Text(
                        text = if (isHinglish) wordItem.specialNoteHi.orEmpty() else if (isOdia) OdiaTranslations.getBilingualOdia(wordItem.specialNoteEn.orEmpty(), wordItem.specialNoteHi.orEmpty()) else wordItem.specialNoteEn.orEmpty(),
                        fontSize = 12.sp,
                        color = Color(0xFF92400E),
                        fontWeight = FontWeight.Medium,
                        lineHeight = 17.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Examples Section
            Text(
                text = if (isHinglish) "dainik batcheet ke udaharan (Daily Communication Examples):" else if (isOdia) OdiaTranslations.getBilingualOdia("Daily Communication Examples:", "dainik batcheet ke udaharan (Daily Communication Examples):") else "Daily Communication Examples:",
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )

            Spacer(modifier = Modifier.height(8.dp))

            wordItem.examples.forEach { example ->
                WhExampleItemRow(example = example, isHinglish = isHinglish)
                Spacer(modifier = Modifier.height(6.dp))
            }
        }
    }
}

@Composable
private fun WhExampleItemRow(
    example: WhExample,
    isHinglish: Boolean
) {
    Box(
        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(Color(0xFFFAFAFA)).border(1.dp, Color(0xFFF1F5F9), RoundedCornerShape(8.dp)).padding(horizontal = 10.dp, vertical = 7.dp)
    ) {
        Column {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = example.english,
                    fontSize = 13.5.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = TextPrimary,
                    modifier = Modifier.weight(1f, fill = false).padding(end = 6.dp)
                )

                Box(
                    modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(Color(0xFFE2E8F0)).padding(horizontal = 6.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = example.contextTag,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Medium,
                        color = TextSecondary,
                        maxLines = 1
                    )
                }
            }

            Spacer(modifier = Modifier.height(2.dp))

            Text(
                text = if (isOdia) OdiaTranslations.getTranslation(example.english, example.hindi) else example.hindi,
                fontSize = 12.sp,
                color = TextMuted
            )
        }
    }
}

@Composable
private fun WhComparisonsSection(isHinglish: Boolean) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(bottom = 6.dp)
        ) {
            Icon(
                imageVector = Icons.Default.CompareArrows,
                contentDescription = null,
                tint = PrimaryBlue,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = if (isHinglish) "mukhy antar aur tulna (Key Comparisons)" else if (isOdia) OdiaTranslations.getBilingualOdia("Key Comparisons & Common Doubts", "mukhy antar aur tulna (Key Comparisons)") else "Key Comparisons & Common Doubts",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )
        }

        Text(
            text = if (isHinglish) {
                "in 3 jodon mein aksar log ulajh jaate hain. yahan inka aasan phark samjhen:"
            } else if (isOdia) {
                OdiaTranslations.getBilingualOdia("Beginners often confuse these pairs. Here is the simple distinction for daily speech:", "in 3 jodon mein aksar log ulajh jaate hain. yahan inka aasan phark samjhen:")
            } else {
                "Beginners often confuse these pairs. Here is the simple distinction for daily speech:"
            },
            fontSize = 12.sp,
            color = TextMuted,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        WhQuestionsRepository.comparisonsList.forEach { comparison ->
            WhComparisonCard(comparison = comparison, isHinglish = isHinglish)
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
private fun WhComparisonCard(
    comparison: WhComparisonItem,
    isHinglish: Boolean
) {
    Card(
        modifier = Modifier.fillMaxWidth().testTag("wh_comparison_${comparison.item1Word}_${comparison.item2Word}"),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Text(
                text = if (isHinglish) comparison.hindiTitle else if (isOdia) OdiaTranslations.getBilingualOdia(comparison.title, comparison.hindiTitle) else comparison.title,
                fontSize = 14.5.sp,
                fontWeight = FontWeight.Bold,
                color = PrimaryBlue
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Two contrast blocks
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Item 1 Box
                Box(
                    modifier = Modifier.weight(1f).clip(RoundedCornerShape(10.dp)).background(Color(0xFFEFF6FF)).border(1.dp, Color(0xFFBFDBFE), RoundedCornerShape(10.dp)).padding(10.dp)
                ) {
                    Column {
                        Text(
                            text = comparison.item1Word,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF1D4ED8)
                        )
                        Spacer(modifier = Modifier.height(3.dp))
                        Text(
                            text = if (isHinglish) comparison.item1RoleHi else if (isOdia) OdiaTranslations.getBilingualOdia(comparison.item1RoleEn, comparison.item1RoleHi) else comparison.item1RoleEn,
                            fontSize = 11.sp,
                            color = TextSecondary,
                            lineHeight = 15.sp
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = comparison.item1ExampleEn,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = TextPrimary
                        )
                        Text(
                            text = comparison.item1ExampleHi,
                            fontSize = 10.5.sp,
                            color = TextMuted
                        )
                    }
                }

                // Item 2 Box
                Box(
                    modifier = Modifier.weight(1f).clip(RoundedCornerShape(10.dp)).background(Color(0xFFFDF2F8)).border(1.dp, Color(0xFFFBCFE8), RoundedCornerShape(10.dp)).padding(10.dp)
                ) {
                    Column {
                        Text(
                            text = comparison.item2Word,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFFBE185D)
                        )
                        Spacer(modifier = Modifier.height(3.dp))
                        Text(
                            text = if (isHinglish) comparison.item2RoleHi else if (isOdia) OdiaTranslations.getBilingualOdia(comparison.item2RoleEn, comparison.item2RoleHi) else comparison.item2RoleEn,
                            fontSize = 11.sp,
                            color = TextSecondary,
                            lineHeight = 15.sp
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = comparison.item2ExampleEn,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = TextPrimary
                        )
                        Text(
                            text = comparison.item2ExampleHi,
                            fontSize = 10.5.sp,
                            color = TextMuted
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Rule of Thumb Summary
            Box(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(Color(0xFFF8FAFC)).padding(horizontal = 10.dp, vertical = 6.dp)
            ) {
                Text(
                    text = if (isHinglish) comparison.keyDifferenceHi else if (isOdia) OdiaTranslations.getBilingualOdia(comparison.keyDifferenceEn, comparison.keyDifferenceHi) else comparison.keyDifferenceEn,
                    fontSize = 11.5.sp,
                    fontWeight = FontWeight.Medium,
                    color = TextPrimary,
                    lineHeight = 16.sp
                )
            }
        }
    }
}

@Composable
private fun WhRevisionChartSection(isHinglish: Boolean) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(bottom = 4.dp)
        ) {
            Icon(
                imageVector = Icons.Default.TableChart,
                contentDescription = null,
                tint = PrimaryBlue,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = if (isHinglish) "riveejan saransh talika (Quick Revision Chart)" else if (isOdia) OdiaTranslations.getBilingualOdia("Quick Revision Reference Chart", "riveejan saransh talika (Quick Revision Chart)") else "Quick Revision Reference Chart",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )
        }

        Text(
            text = if (isHinglish) {
                "ek nazar mein dekhen: kaun see jankaree poochhne ke liye kaun sa WH shabd istemal karein"
            } else if (isOdia) {
                OdiaTranslations.getBilingualOdia("At a glance: Match the information type with the exact WH question word", "ek nazar mein dekhen: kaun see jankaree poochhne ke liye kaun sa WH shabd istemal karein")
            } else {
                "At a glance: Match the information type with the exact WH question word"
            },
            fontSize = 12.sp,
            color = TextMuted,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        Card(
            modifier = Modifier.fillMaxWidth().testTag("wh_revision_chart_card"),
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                WhQuestionsRepository.revisionChartList.forEachIndexed { index, item ->
                    WhRevisionRowItem(item = item, isHinglish = isHinglish)
                    if (index < WhQuestionsRepository.revisionChartList.size - 1) {
                        HorizontalDivider(
                            modifier = Modifier.padding(vertical = 8.dp),
                            color = Color(0xFFF1F5F9)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun WhRevisionRowItem(
    item: WhRevisionItem,
    isHinglish: Boolean
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // WH Word Badge
        Box(
            modifier = Modifier.width(68.dp).clip(RoundedCornerShape(8.dp)).background(item.color.copy(alpha = 0.12f)).padding(vertical = 6.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = item.whWord,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = item.color
                )
                Text(
                    text = if (isHinglish) item.hindiTrigger else if (isOdia) OdiaTranslations.getBilingualOdia(item.whWord, item.hindiTrigger) else "",
                    fontSize = 9.5.sp,
                    fontWeight = FontWeight.Medium,
                    color = item.color
                )
            }
        }

        Spacer(modifier = Modifier.width(12.dp))

        // Info & Sample
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = if (isHinglish) item.targetTypeHi else if (isOdia) OdiaTranslations.getBilingualOdia(item.targetTypeEn, item.targetTypeHi) else item.targetTypeEn,
                fontSize = 12.5.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = "Q: ${item.sampleQuestion}",
                fontSize = 11.5.sp,
                fontWeight = FontWeight.Medium,
                color = TextSecondary
            )
            Text(
                text = "A: ${item.sampleAnswer}",
                fontSize = 11.sp,
                color = TextMuted
            )
        }
    }
}

@Composable
private fun FilterPill(
    title: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    testTag: String
) {
    val bgColor = if (isSelected) PrimaryBlueLight else Color(0xFFF1F5F9)
    val textColor = if (isSelected) Color.White else TextPrimary
    val borderColor = if (isSelected) PrimaryBlueLight else Color(0xFFE2E8F0)

    Box(
        modifier = Modifier.testTag(testTag).clip(RoundedCornerShape(20.dp)).background(bgColor).border(1.dp, borderColor, RoundedCornerShape(20.dp)).clickable(onClick = onClick).padding(horizontal = 14.dp, vertical = 7.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = title,
            color = textColor,
            fontSize = 12.5.sp,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
        )
    }
}
