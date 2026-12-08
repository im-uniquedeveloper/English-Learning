package com.example.englishapp.ui.screens

import com.example.englishapp.data.isOdia
import com.example.englishapp.data.OdiaTranslations
import com.example.englishapp.ui.components.AudioSpeakerButton

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Stars
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.englishapp.data.LanguageMode
import com.example.englishapp.data.PartOfSpeechType
import com.example.englishapp.data.PartsOfSpeechRepository
import com.example.englishapp.data.PosPartACardData
import com.example.englishapp.data.PosPhase1Question
import com.example.englishapp.data.PosPhase2Question
import com.example.englishapp.data.PosQuestionResult
import com.example.englishapp.data.PosSentenceExample
import com.example.englishapp.data.PosWordMeaning
import com.example.englishapp.ui.PartsOfSpeechTab
import com.example.englishapp.ui.PosQuizState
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

fun getPosColors(type: PartOfSpeechType): Pair<Color, Color> {
    return when (type) {
        PartOfSpeechType.NOUN -> Pair(Color(0xFF0284C7), Color(0xFFE0F2FE))
        PartOfSpeechType.PRONOUN -> Pair(Color(0xFF4F46E5), Color(0xFFEEF2FF))
        PartOfSpeechType.VERB -> Pair(Color(0xFFD97706), Color(0xFFFEF3C7))
        PartOfSpeechType.ADJECTIVE -> Pair(Color(0xFF059669), Color(0xFFD1FAE5))
        PartOfSpeechType.ADVERB -> Pair(Color(0xFF7C3AED), Color(0xFFEDE9FE))
        PartOfSpeechType.PREPOSITION -> Pair(Color(0xFFE11D48), Color(0xFFFFE4E6))
        PartOfSpeechType.CONJUNCTION -> Pair(Color(0xFF0D9488), Color(0xFFCCFBF1))
        PartOfSpeechType.INTERJECTION -> Pair(Color(0xFFEA580C), Color(0xFFFFEDD5))
    }
}

@Composable
fun FormattedUnderlinedSentence(
    fullSentence: String,
    targetWord: String,
    highlightColor: Color = PrimaryBlue,
    fontSize: TextUnit = 16.sp,
    modifier: Modifier = Modifier
) {
    val annotatedString = remember(fullSentence, targetWord, highlightColor) {
        buildAnnotatedString {
            val targets = targetWord.split(',', '/', ';').map { it.trim() }.filter { it.isNotEmpty() }

            if (targets.isEmpty()) {
                append(fullSentence)
                return@buildAnnotatedString
            }

            val matchedRanges = mutableListOf<IntRange>()
            for (target in targets) {
                val pattern = Regex("(?i)(?<=^|[^a-zA-Z0-9'])${Regex.escape(target)}(?=[^a-zA-Z0-9']|$)")
                val matches = pattern.findAll(fullSentence)
                var foundAny = false
                for (match in matches) {
                    matchedRanges.add(match.range)
                    foundAny = true
                }
                if (!foundAny) {
                    var startIndex = fullSentence.indexOf(target, ignoreCase = true)
                    while (startIndex!= -1) {
                        matchedRanges.add(startIndex until (startIndex + target.length))
                        startIndex = fullSentence.indexOf(target, startIndex + target.length, ignoreCase = true)
                    }
                }
            }

            val sortedRanges = matchedRanges.sortedBy { it.first }
            val mergedRanges = mutableListOf<IntRange>()
            for (range in sortedRanges) {
                if (mergedRanges.isEmpty()) {
                    mergedRanges.add(range)
                } else {
                    val last = mergedRanges.last()
                    if (range.first <= last.last + 1) {
                        mergedRanges[mergedRanges.size - 1] = last.first..maxOf(last.last, range.last)
                    } else {
                        mergedRanges.add(range)
                    }
                }
            }

            if (mergedRanges.isEmpty()) {
                append(fullSentence)
            } else {
                var currentIndex = 0
                for (range in mergedRanges) {
                    if (range.first > currentIndex) {
                        append(fullSentence.substring(currentIndex, range.first))
                    }
                    withStyle(
                        SpanStyle(
                            fontWeight = FontWeight.Bold,
                            color = highlightColor,
                            textDecoration = TextDecoration.Underline
                        )
                    ) {
                        append(fullSentence.substring(range.first, range.last + 1))
                    }
                    currentIndex = range.last + 1
                }
                if (currentIndex < fullSentence.length) {
                    append(fullSentence.substring(currentIndex))
                }
            }
        }
    }
    Text(
        text = annotatedString,
        fontSize = fontSize,
        lineHeight = (fontSize.value * 1.35).sp,
        color = TextPrimary,
        modifier = modifier
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PartsOfSpeechScreen(
    currentLanguageMode: LanguageMode,
    currentTab: PartsOfSpeechTab,
    selectedPosIndex: Int,
    quizState: PosQuizState,
    onLanguageToggle: (LanguageMode) -> Unit,
    onTabSelected: (PartsOfSpeechTab) -> Unit,
    onPosSelected: (Int) -> Unit,
    onSelectPhase1Option: (PartOfSpeechType) -> Unit,
    onSelectPhase2Slot: (Int) -> Unit,
    onAssignPhase2Answer: (PartOfSpeechType) -> Unit,
    onSubmitPhase2Answer: () -> Unit,
    onNextQuestion: () -> Unit,
    onRestartQuiz: () -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isHinglish = currentLanguageMode == LanguageMode.HINGLISH
    val isOdia = currentLanguageMode == LanguageMode.ODIA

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
                            text = "Parts of Speech",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        )
                        Text(
                            text = when (currentTab) {
                                PartsOfSpeechTab.PART_A -> if (isHinglish) "Part A: 8 Prakar & Udaharan" else if (isOdia) OdiaTranslations.getBilingualOdia("Part A: 8 Parts & Definitions", "Part A: 8 Prakar & Udaharan") else "Part A: 8 Parts & Definitions"
                                PartsOfSpeechTab.PART_B -> if (isHinglish) "Part B: Mukhya Shabd & Arth" else if (isOdia) OdiaTranslations.getBilingualOdia("Part B: Common Words & Meanings", "Part B: Mukhya Shabd & Arth") else "Part B: Common Words & Meanings"
                                PartsOfSpeechTab.PART_C -> if (isHinglish) "Part C: 80 Sentence Udaharan" else if (isOdia) OdiaTranslations.getBilingualOdia("Part C: 80 Sentence Examples", "Part C: 80 Sentence Udaharan") else "Part C: 80 Sentence Examples"
                                PartsOfSpeechTab.PART_D -> if (isHinglish) "Part D: Abhyas Prashna (10 Questions)" else if (isOdia) OdiaTranslations.getBilingualOdia("Part D: Practice Quiz (10 Qs)", "Part D: Abhyas Prashna (10 Questions)") else "Part D: Practice Quiz (10 Qs)"
                            },
                            fontSize = 12.sp,
                            color = TextMuted
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("pos_back_button")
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

            // 4 Tabs: Part A, Part B, Part C, Part D
            val tabList = listOf(
                Pair(PartsOfSpeechTab.PART_A, "Part A\nCards"),
                Pair(PartsOfSpeechTab.PART_B, "Part B\nWords"),
                Pair(PartsOfSpeechTab.PART_C, "Part C\nSentences"),
                Pair(PartsOfSpeechTab.PART_D, "Part D\nPractice")
            )

            val selectedTabIndex = when (currentTab) {
                PartsOfSpeechTab.PART_A -> 0
                PartsOfSpeechTab.PART_B -> 1
                PartsOfSpeechTab.PART_C -> 2
                PartsOfSpeechTab.PART_D -> 3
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
                        onClick = { onTabSelected(pair.first) },
                        modifier = Modifier.testTag("pos_tab_${pair.first.name.lowercase()}"),
                        text = {
                            Text(
                                text = pair.second,
                                fontWeight = if (selectedTabIndex == index) FontWeight.Bold else FontWeight.Medium,
                                fontSize = 12.5.sp,
                                textAlign = TextAlign.Center,
                                color = if (selectedTabIndex == index) PrimaryBlue else TextSecondary,
                                maxLines = 2
                            )
                        }
                    )
                }
            }

            // Tab Body Content
            Box(
                modifier = Modifier.fillMaxSize().weight(1f)
            ) {
                when (currentTab) {
                    PartsOfSpeechTab.PART_A -> {
                        PosPartAContent(
                            isHinglish = isHinglish,
                            onGoToPartB = { onTabSelected(PartsOfSpeechTab.PART_B) }
                        )
                    }
                    PartsOfSpeechTab.PART_B -> {
                        PosPartBContent(
                            isHinglish = isHinglish,
                            onGoToPartC = { onTabSelected(PartsOfSpeechTab.PART_C) }
                        )
                    }
                    PartsOfSpeechTab.PART_C -> {
                        PosPartCContent(
                            isHinglish = isHinglish,
                            onGoToPartD = { onTabSelected(PartsOfSpeechTab.PART_D) }
                        )
                    }
                    PartsOfSpeechTab.PART_D -> {
                        PosPartDQuizContent(
                            isHinglish = isHinglish,
                            quizState = quizState,
                            onSelectOption = onSelectPhase1Option,
                            onSelectSlot = onSelectPhase2Slot,
                            onAssignSlotAnswer = onAssignPhase2Answer,
                            onSubmitPhase2 = onSubmitPhase2Answer,
                            onNext = onNextQuestion,
                            onRestart = onRestartQuiz,
                            onGoToPartC = { onTabSelected(PartsOfSpeechTab.PART_C) }
                        )
                    }
                }
            }
        }
    }
}

// =========================================================================
// PART A: 8 Parts of Speech as Clickable Cards
// Beginner definition + Exactly 2 short example sentences with key word underlined.
// No long word lists here!
// =========================================================================
@Composable
fun PosPartAContent(
    isHinglish: Boolean,
    onGoToPartB: () -> Unit
) {
    val cards = PartsOfSpeechRepository.partACards
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(scrollState).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Welcome banner
        Card(
            modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = PrimaryContainer)
        ) {
            val welcomeDefText = if (isHinglish)
                PartsOfSpeechRepository.posDefinitionHinglish
            else if (isOdia)
                OdiaTranslations.getBilingualOdia(PartsOfSpeechRepository.posDefinitionEn, PartsOfSpeechRepository.posDefinitionHinglish)
            else
                PartsOfSpeechRepository.posDefinitionEn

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
                        Icon(
                            imageVector = Icons.Default.Category,
                            contentDescription = null,
                            tint = PrimaryBlue,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = if (isHinglish) "8 Buniyadi Parts of Speech" else if (isOdia) OdiaTranslations.getBilingualOdia("The 8 Parts of Speech", "8 Buniyadi Parts of Speech") else "The 8 Parts of Speech",
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold,
                            color = PrimaryBlue
                        )
                    }

                    AudioSpeakerButton(
                        textToSpeak = welcomeDefText,
                        tint = PrimaryBlue,
                        testTag = "audio_pos_welcome"
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = welcomeDefText,
                    fontSize = 13.5.sp,
                    color = TextPrimary,
                    lineHeight = 19.sp
                )
            }
        }

        Text(
            text = if (isHinglish) "Neeche diye gaye 8 cards ko padhein aur samjhein:" else if (isOdia) OdiaTranslations.getBilingualOdia("Explore the 8 categories below:", "Neeche diye gaye 8 cards ko padhein aur samjhein:") else "Explore the 8 categories below:",
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold,
            color = TextSecondary,
            modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp)
        )

        // 8 Clickable Cards
        cards.forEachIndexed { index, cardData ->
            val (accentColor, bgColor) = getPosColors(cardData.type)

            Card(
                modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp).testTag("pos_part_a_card_${cardData.type.name.lowercase()}"),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    // Header Row with Badge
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
                                modifier = Modifier.size(28.dp).clip(CircleShape).background(accentColor),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "${index + 1}",
                                    color = Color.White,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text(
                                    text = cardData.type.title,
                                    fontSize = 17.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = accentColor
                                )
                                Text(
                                    text = if (isHinglish) cardData.type.hindiTitle else if (isOdia) OdiaTranslations.getBilingualOdia(cardData.type.title, cardData.type.hindiTitle) else "",
                                    fontSize = 11.5.sp,
                                    color = TextMuted
                                )
                            }
                        }

                        Spacer(modifier = Modifier.width(8.dp))

                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = bgColor
                        ) {
                            Text(
                                text = cardData.type.shortLabel,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = accentColor,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Short Beginner Definition
                    val posCardDefText = if (isHinglish) cardData.shortDefinitionHinglish else if (isOdia) OdiaTranslations.getBilingualOdia(cardData.shortDefinitionEn, cardData.shortDefinitionHinglish) else cardData.shortDefinitionEn
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(12.dp),
                            verticalAlignment = Alignment.Top,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f).padding(end = 8.dp)) {
                                Text(
                                    text = cardData.shortDefinitionEn,
                                    fontSize = 13.5.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = TextPrimary,
                                    lineHeight = 19.sp
                                )
                                if (isHinglish) {
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = cardData.shortDefinitionHinglish,
                                        fontSize = 12.sp,
                                        color = TextSecondary,
                                        lineHeight = 17.sp
                                    )
                                } else if (isOdia) {
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = OdiaTranslations.getBilingualOdia(cardData.shortDefinitionEn, cardData.shortDefinitionHinglish),
                                        fontSize = 12.sp,
                                        color = TextSecondary,
                                        lineHeight = 17.sp
                                    )
                                }
                            }
                            AudioSpeakerButton(
                                textToSpeak = posCardDefText,
                                tint = accentColor,
                                size = 30.dp,
                                iconSize = 16.dp,
                                testTag = "audio_pos_${cardData.type.name.lowercase()}"
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Two Short Example Sentences with key word underlined
                    Text(
                        text = if (isHinglish) "Short Examples (Key word underlined):" else if (isOdia) OdiaTranslations.getBilingualOdia("Two Short Examples:", "Short Examples (Key word underlined):") else "Two Short Examples:",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = accentColor
                    )
                    Spacer(modifier = Modifier.height(6.dp))

                    // Example 1
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = bgColor.copy(alpha = 0.45f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)) {
                            FormattedUnderlinedSentence(
                                fullSentence = "1. ${cardData.example1.sentence}",
                                targetWord = cardData.example1.keyWord,
                                highlightColor = accentColor,
                                fontSize = 14.sp
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = cardData.example1.translation,
                                fontSize = 11.5.sp,
                                color = TextMuted
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    // Example 2
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = bgColor.copy(alpha = 0.45f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)) {
                            FormattedUnderlinedSentence(
                                fullSentence = "2. ${cardData.example2.sentence}",
                                targetWord = cardData.example2.keyWord,
                                highlightColor = accentColor,
                                fontSize = 14.sp
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = cardData.example2.translation,
                                fontSize = 11.5.sp,
                                color = TextMuted
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // CTA to Part B
        Button(
            onClick = onGoToPartB,
            modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp).heightIn(min = 48.dp).testTag("pos_goto_part_b_button"),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    text = if (isHinglish) "Next: Part B - Mukhya Shabd & Arth" else if (isOdia) OdiaTranslations.getBilingualOdia("Next: Part B - Common Words & Meanings", "Next: Part B - Mukhya Shabd & Arth") else "Next: Part B - Common Words & Meanings",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.width(8.dp))
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))
    }
}

// =========================================================================
// PART B: Common Words and Meanings
// Clean two-column / card layout with English word and simple Hindi/Hinglish meaning.
// Nouns split into Person, Place, Thing, Idea (5 words each).
// Pronouns ~20, Verbs 15-20, Adjectives ~15, Adverbs 10-15,
// Prepositions 15-20, Conjunctions 10-15, Interjections ~10.
// =========================================================================
@Composable
fun PosPartBContent(
    isHinglish: Boolean,
    onGoToPartC: () -> Unit
) {
    var selectedType by remember { mutableStateOf(PartOfSpeechType.NOUN) }
    var selectedNounSubCategory by remember { mutableStateOf("All") } // "All", "Person", "Place", "Thing", "Idea"

    val wordsMap = PartsOfSpeechRepository.partBWordsByPos
    val currentWords = wordsMap[selectedType]?: emptyList()
    val (accentColor, bgColor) = getPosColors(selectedType)

    Column(
        modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        // Category Selector Chips
        Row(
            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            PartOfSpeechType.entries.forEach { type ->
                val isSelected = selectedType == type
                val (chipColor, chipBg) = getPosColors(type)

                Surface(
                    modifier = Modifier.clip(RoundedCornerShape(20.dp)).clickable {
                            selectedType = type
                            selectedNounSubCategory = "All"
                        }.testTag("pos_part_b_chip_${type.name.lowercase()}"),
                    shape = RoundedCornerShape(20.dp),
                    color = if (isSelected) chipColor else chipBg.copy(alpha = 0.5f),
                    border = BorderStroke(
                        1.dp,
                        if (isSelected) chipColor else MaterialTheme.colorScheme.outlineVariant
                    )
                ) {
                    Text(
                        text = "${type.title} (${wordsMap[type]?.size?: 0})",
                        fontSize = 12.5.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                        color = if (isSelected) Color.White else TextPrimary,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // If Noun is selected, show Sub-Category Filter (Person, Place, Thing, Idea)
        if (selectedType == PartOfSpeechType.NOUN) {
            Row(
                modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                listOf("All (20)", "Person (5)", "Place (5)", "Thing (5)", "Idea (5)").forEach { label ->
                    val cleanKey = label.substringBefore(" (")
                    val isSubSelected = selectedNounSubCategory == cleanKey
                    FilterChip(
                        selected = isSubSelected,
                        onClick = { selectedNounSubCategory = cleanKey },
                        label = { Text(text = label, fontSize = 11.5.sp) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = accentColor,
                            selectedLabelColor = Color.White
                        )
                    )
                }
            }
            Spacer(modifier = Modifier.height(6.dp))
        }

        // Filter words if noun subcategory selected
        val displayWords = if (selectedType == PartOfSpeechType.NOUN && selectedNounSubCategory!= "All") {
            currentWords.filter { it.subCategory == selectedNounSubCategory }
        } else {
            currentWords
        }

        // Word Count Header & Description
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "${selectedType.title}: ${displayWords.size} words",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = accentColor
            )
            Text(
                text = if (isHinglish) selectedType.hindiTitle else if (isOdia) OdiaTranslations.getBilingualOdia(selectedType.title, selectedType.hindiTitle) else "",
                fontSize = 12.sp,
                color = TextMuted
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Words in Clean 2-column or list cards
        LazyColumn(
            modifier = Modifier.fillMaxWidth().weight(1f),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Pair words into 2-column rows for clean, un-messy presentation
            val pairedWords = displayWords.chunked(2)

            itemsIndexed(pairedWords) { _, pair ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    pair.forEach { wordMeaning ->
                        Card(
                            modifier = Modifier.weight(1f).testTag("pos_word_card_${wordMeaning.word.lowercase()}"),
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                        ) {
                            Column(modifier = Modifier.padding(10.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = wordMeaning.word,
                                        fontSize = 15.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = TextPrimary
                                    )
                                    if (wordMeaning.subCategory!= null) {
                                        Surface(
                                            shape = RoundedCornerShape(6.dp),
                                            color = bgColor
                                        ) {
                                            Text(
                                                text = wordMeaning.subCategory,
                                                fontSize = 10.sp,
                                                fontWeight = FontWeight.SemiBold,
                                                color = accentColor,
                                                modifier = Modifier.padding(horizontal = 5.dp, vertical = 2.dp)
                                            )
                                        }
                                    }
                                }

                                Spacer(modifier = Modifier.height(3.dp))

                                if (isHinglish) {
                                    Text(
                                        text = wordMeaning.hindiMeaning,
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = accentColor
                                    )

                                    Spacer(modifier = Modifier.height(2.dp))

                                    Text(
                                        text = wordMeaning.hinglishMeaning,
                                        fontSize = 11.sp,
                                        color = TextMuted,
                                        lineHeight = 15.sp
                                    )
                                } else if (isOdia) {
                                    Text(
                                        text = OdiaTranslations.getBilingualOdia(wordMeaning.word, wordMeaning.hindiMeaning),
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = accentColor
                                    )
                                }
                            }
                        }
                    }

                    // If pair has only 1 item, fill the empty slot
                    if (pair.size == 1) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }

            // Bottom Spacing & Next button
            item {
                Spacer(modifier = Modifier.height(12.dp))
                Button(
                    onClick = onGoToPartC,
                    modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp).testTag("pos_goto_part_c_button"),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = if (isHinglish) "Next: Part C - 80 Sentence Udaharan" else if (isOdia) OdiaTranslations.getBilingualOdia("Next: Part C - Sentence Examples", "Next: Part C - 80 Sentence Udaharan") else "Next: Part C - Sentence Examples",
                            fontSize = 14.5.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

// =========================================================================
// PART C: Sentence Examples (Exactly 10 per Part of Speech = 80 Total)
// Easy to medium to slightly hard. Key word underlined, short Hinglish meaning below.
// Filters for All or by part of speech.
// =========================================================================
@Composable
fun PosPartCContent(
    isHinglish: Boolean,
    onGoToPartD: () -> Unit
) {
    var selectedFilter by remember { mutableStateOf<PartOfSpeechType?>(null) } // null = All (80)
    val allSentences = PartsOfSpeechRepository.sentenceExamples

    val filteredSentences = remember(selectedFilter) {
        if (selectedFilter == null) allSentences else allSentences.filter { it.type == selectedFilter }
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        // Filter Chips (All + 8 Parts of Speech)
        Row(
            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // "All (80)" chip
            val isAllSelected = selectedFilter == null
            Surface(
                modifier = Modifier.clip(RoundedCornerShape(20.dp)).clickable { selectedFilter = null }.testTag("pos_filter_all"),
                shape = RoundedCornerShape(20.dp),
                color = if (isAllSelected) PrimaryBlue else MaterialTheme.colorScheme.surfaceVariant,
                border = BorderStroke(1.dp, if (isAllSelected) PrimaryBlue else MaterialTheme.colorScheme.outlineVariant)
            ) {
                Text(
                    text = "All (80)",
                    fontSize = 12.5.sp,
                    fontWeight = if (isAllSelected) FontWeight.Bold else FontWeight.Medium,
                    color = if (isAllSelected) Color.White else TextPrimary,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp)
                )
            }

            // 8 Individual Parts of Speech chips
            PartOfSpeechType.entries.forEach { type ->
                val isSelected = selectedFilter == type
                val (chipColor, chipBg) = getPosColors(type)

                Surface(
                    modifier = Modifier.clip(RoundedCornerShape(20.dp)).clickable { selectedFilter = type }.testTag("pos_filter_${type.name.lowercase()}"),
                    shape = RoundedCornerShape(20.dp),
                    color = if (isSelected) chipColor else chipBg.copy(alpha = 0.5f),
                    border = BorderStroke(1.dp, if (isSelected) chipColor else MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Text(
                        text = "${type.title} (10)",
                        fontSize = 12.5.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                        color = if (isSelected) Color.White else TextPrimary,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Showing count label
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = if (selectedFilter == null)
                    "Showing all 80 sentences"
                else
                    "Showing 10 sentences for ${selectedFilter?.title}",
                fontSize = 13.5.sp,
                fontWeight = FontWeight.Bold,
                color = PrimaryBlue
            )
            Text(
                text = "Key word underlined",
                fontSize = 11.5.sp,
                color = TextMuted
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Sentence list
        LazyColumn(
            modifier = Modifier.fillMaxWidth().weight(1f),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(filteredSentences, key = { it.id }) { item ->
                val (accentColor, bgColor) = getPosColors(item.type)

                val diffColor = when (item.difficulty) {
                    "Easy" -> Color(0xFF16A34A)
                    "Medium" -> Color(0xFFD97706)
                    else -> Color(0xFF9333EA)
                }

                Card(
                    modifier = Modifier.fillMaxWidth().testTag("pos_sentence_item_${item.id}"),
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        // Badges Row
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Surface(
                                    shape = RoundedCornerShape(6.dp),
                                    color = bgColor
                                ) {
                                    Text(
                                        text = item.type.title,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = accentColor,
                                        modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = item.targetRole,
                                    fontSize = 11.5.sp,
                                    color = TextMuted
                                )
                            }

                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = diffColor.copy(alpha = 0.12f)
                            ) {
                                Text(
                                    text = item.difficulty,
                                    fontSize = 10.5.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = diffColor,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        // English sentence with key word underlined
                        FormattedUnderlinedSentence(
                            fullSentence = item.sentence,
                            targetWord = item.targetWord,
                            highlightColor = accentColor,
                            fontSize = 15.sp
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        // Translation below
                        if (isHinglish) {
                            Text(
                                text = item.translation,
                                fontSize = 12.5.sp,
                                color = TextSecondary,
                                lineHeight = 17.sp
                            )
                        } else if (isOdia) {
                            Text(
                                text = OdiaTranslations.getTranslation(item.sentence, item.translation),
                                fontSize = 12.5.sp,
                                color = TextSecondary,
                                lineHeight = 17.sp
                            )
                        }
                    }
                }
            }

            // Bottom CTA to Part D Practice
            item {
                Spacer(modifier = Modifier.height(10.dp))
                Button(
                    onClick = onGoToPartD,
                    modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp).testTag("pos_goto_part_d_button"),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = if (isHinglish) "Next: Part D - Abhyas Quiz (10 Questions)" else if (isOdia) OdiaTranslations.getBilingualOdia("Next: Part D - Practice Quiz (10 Qs)", "Next: Part D - Abhyas Quiz (10 Questions)") else "Next: Part D - Practice Quiz (10 Qs)",
                            fontSize = 14.5.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

// =========================================================================
// PART D: Practice Questions
// Mixed Types:
// Type 1: Identify Part of Speech for an underlined word
// Type 2: Matching/Classifying words from a sentence into blanks
// 10 questions per session, score at end, review correct/incorrect, "Try again" shuffles
// =========================================================================
@Composable
fun PosPartDQuizContent(
    isHinglish: Boolean,
    quizState: PosQuizState,
    onSelectOption: (PartOfSpeechType) -> Unit,
    onSelectSlot: (Int) -> Unit,
    onAssignSlotAnswer: (PartOfSpeechType) -> Unit,
    onSubmitPhase2: () -> Unit,
    onNext: () -> Unit,
    onRestart: () -> Unit,
    onGoToPartC: () -> Unit
) {
    if (quizState.isFinished) {
        PosQuizCompletionView(
            isHinglish = isHinglish,
            score = quizState.currentScore,
            total = quizState.totalQuestions,
            results = quizState.questionResults,
            onRestart = onRestart,
            onGoToPartC = onGoToPartC
        )
        return
    }

    val currentQuestion = quizState.currentQuestion
    if (currentQuestion == null) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Button(onClick = onRestart) {
                Text("Start Practice Quiz")
            }
        }
        return
    }

    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Progress & Score Header
        Row(
            modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Question ${quizState.currentIndex + 1} of ${quizState.totalQuestions}",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = PrimaryBlue
            )

            Surface(
                shape = RoundedCornerShape(12.dp),
                color = PrimaryContainer
            ) {
                Text(
                    text = "Score: ${quizState.currentScore}",
                    fontSize = 12.5.sp,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryBlue,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Linear Progress bar
        LinearProgressIndicator(
            progress = { (quizState.currentIndex + 1).toFloat() / quizState.totalQuestions.coerceAtLeast(1) },
            modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp).height(8.dp).clip(RoundedCornerShape(4.dp)),
            color = PrimaryBlue,
            trackColor = MaterialTheme.colorScheme.surfaceVariant
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Render appropriate Question Type
        when (currentQuestion) {
            is PosPhase1Question -> {
                PosPhase1Card(
                    question = currentQuestion,
                    quizState = quizState,
                    isHinglish = isHinglish,
                    onSelectOption = onSelectOption
                )
            }
            is PosPhase2Question -> {
                PosPhase2Card(
                    question = currentQuestion,
                    quizState = quizState,
                    isHinglish = isHinglish,
                    onSelectSlot = onSelectSlot,
                    onAssignAnswer = onAssignSlotAnswer,
                    onSubmit = onSubmitPhase2
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Next Question CTA
        if (quizState.hasAnsweredCurrent) {
            Button(
                onClick = onNext,
                modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp).heightIn(min = 48.dp).testTag("pos_next_question_button"),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = if (quizState.currentIndex + 1 < quizState.totalQuestions) {
                            if (isHinglish) "Agla Prashna (Next) →" else if (isOdia) OdiaTranslations.getBilingualOdia("Next Question →", "Agla Prashna (Next) →") else "Next Question →"
                        } else {
                            if (isHinglish) "Nateeja Dekhein (See Results) 🎉" else if (isOdia) OdiaTranslations.getBilingualOdia("View Results 🎉", "Nateeja Dekhein (See Results) 🎉") else "View Results 🎉"
                        },
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))
    }
}

// =========================================================================
// QUIZ TYPE 1 CARD: Identify Underlined Word
// =========================================================================
@Composable
fun PosPhase1Card(
    question: PosPhase1Question,
    quizState: PosQuizState,
    isHinglish: Boolean,
    onSelectOption: (PartOfSpeechType) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Header tag
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = PrimaryContainer
            ) {
                Text(
                    text = "Type 1: Identify Part of Speech",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryBlue,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = if (isHinglish) "Sentence me underlined shabd ka Part of Speech chuniye:" else if (isOdia) OdiaTranslations.getBilingualOdia("Identify the part of speech for the underlined word:", "Sentence me underlined shabd ka Part of Speech chuniye:") else "Identify the part of speech for the underlined word:",
                fontSize = 13.5.sp,
                fontWeight = FontWeight.Medium,
                color = TextSecondary
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Sentence with target word underlined
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    FormattedUnderlinedSentence(
                        fullSentence = question.sentence,
                        targetWord = question.targetWord,
                        highlightColor = PrimaryBlue,
                        fontSize = 16.sp
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = question.translation,
                        fontSize = 12.sp,
                        color = TextMuted
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // 8 Part of Speech options
            val hasAnswered = quizState.hasAnsweredCurrent
            val selectedOption = quizState.selectedOption
            val correctOption = question.correctType

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                PartOfSpeechType.entries.forEach { option ->
                    val isSelected = selectedOption == option
                    val isCorrectChoice = option == correctOption

                    val backgroundColor = when {!hasAnswered -> MaterialTheme.colorScheme.surface
                        isCorrectChoice -> SuccessContainer
                        isSelected &&!isCorrectChoice -> ErrorContainer
                        else -> MaterialTheme.colorScheme.surface.copy(alpha = 0.6f)
                    }

                    val borderColor = when {!hasAnswered && isSelected -> PrimaryBlueLight
                        hasAnswered && isCorrectChoice -> SuccessGreen
                        hasAnswered && isSelected &&!isCorrectChoice -> ErrorRed
                        else -> MaterialTheme.colorScheme.outlineVariant
                    }

                    val textColor = when {
                        hasAnswered && isCorrectChoice -> SuccessGreen
                        hasAnswered && isSelected &&!isCorrectChoice -> ErrorRed
                        else -> TextPrimary
                    }

                    Surface(
                        modifier = Modifier.fillMaxWidth().testTag("pos_phase1_option_${option.name.lowercase()}").clickable(enabled =!hasAnswered) {
                                onSelectOption(option)
                            },
                        shape = RoundedCornerShape(12.dp),
                        color = backgroundColor,
                        border = BorderStroke(1.5.dp, borderColor)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column {
                                Text(
                                    text = option.title,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = textColor
                                )
                                Text(
                                    text = if (isHinglish) option.hindiTitle else if (isOdia) OdiaTranslations.getBilingualOdia(option.title, option.hindiTitle) else "",
                                    fontSize = 11.5.sp,
                                    color = TextMuted
                                )
                            }

                            if (hasAnswered) {
                                if (isCorrectChoice) {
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

            // Explanation Card after answering
            AnimatedVisibility(
                visible = hasAnswered,
                enter = fadeIn()
            ) {
                Column(modifier = Modifier.padding(top = 14.dp)) {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        color = if (quizState.isCorrect) SuccessContainer.copy(alpha = 0.6f) else ErrorContainer.copy(alpha = 0.6f),
                        border = BorderStroke(1.dp, if (quizState.isCorrect) SuccessGreen else ErrorRed)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = if (quizState.isCorrect) Icons.Default.CheckCircle else Icons.Default.Close,
                                    contentDescription = null,
                                    tint = if (quizState.isCorrect) SuccessGreen else ErrorRed,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = if (quizState.isCorrect) "Correct! shabash!" else "Incorrect (sahi uttar: ${correctOption.title})",
                                    fontSize = 13.5.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (quizState.isCorrect) SuccessGreen else ErrorRed
                                )
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = if (isHinglish) question.explanationHinglish else if (isOdia) OdiaTranslations.getBilingualOdia(question.explanationEn, question.explanationHinglish) else question.explanationEn,
                                fontSize = 12.5.sp,
                                color = TextPrimary,
                                lineHeight = 17.sp
                            )
                        }
                    }
                }
            }
        }
    }
}

// =========================================================================
// QUIZ TYPE 2 CARD: Classify / Label Sentence Words into Blanks
// =========================================================================
@Composable
fun PosPhase2Card(
    question: PosPhase2Question,
    quizState: PosQuizState,
    isHinglish: Boolean,
    onSelectSlot: (Int) -> Unit,
    onAssignAnswer: (PartOfSpeechType) -> Unit,
    onSubmit: () -> Unit
) {
    val hasAnswered = quizState.hasAnsweredCurrent
    val selectedSlotIndex = quizState.selectedSlotIndex
    val slotAnswers = quizState.slotAnswers
    val correctness = quizState.slotCorrectness
    val allSlotsFilled = question.slots.indices.all { slotAnswers.containsKey(it) }

    Card(
        modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Header tag
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = Color(0xFFEDE9FE)
            ) {
                Text(
                    text = "Type 2: Classify All Sentence Words",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF7C3AED),
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = if (isHinglish) "Sentence ke har shabd ka part of speech label karein:" else if (isOdia) OdiaTranslations.getBilingualOdia("Label the part of speech for each word in the sentence:", "Sentence ke har shabd ka part of speech label karein:") else "Label the part of speech for each word in the sentence:",
                fontSize = 13.5.sp,
                fontWeight = FontWeight.Medium,
                color = TextSecondary
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Full Sentence preview
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(
                        text = "\"${question.fullSentence}\"",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = question.translation,
                        fontSize = 12.sp,
                        color = TextMuted
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Slots Broken Down
            Text(
                text = if (isHinglish) "Blanks par tap karke options chunein:" else if (isOdia) OdiaTranslations.getBilingualOdia("Tap a blank slot to assign its part of speech:", "Blanks par tap karke options chunein:") else "Tap a blank slot to assign its part of speech:",
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                color = TextMuted
            )
            Spacer(modifier = Modifier.height(8.dp))

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                question.slots.forEachIndexed { index, slot ->
                    val isSlotActive = (selectedSlotIndex == index) &&!hasAnswered
                    val assignedType = slotAnswers[index]
                    val isSlotCorrect = correctness[index]

                    val slotBorder = when {!hasAnswered && isSlotActive -> BorderStroke(2.dp, PrimaryBlue)!hasAnswered && assignedType!= null -> BorderStroke(1.dp, PrimaryBlueLight)
                        hasAnswered && isSlotCorrect == true -> BorderStroke(1.5.dp, SuccessGreen)
                        hasAnswered && isSlotCorrect == false -> BorderStroke(1.5.dp, ErrorRed)
                        else -> BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    }

                    val slotBg = when {!hasAnswered && isSlotActive -> PrimaryContainer.copy(alpha = 0.5f)
                        hasAnswered && isSlotCorrect == true -> SuccessContainer
                        hasAnswered && isSlotCorrect == false -> ErrorContainer
                        else -> MaterialTheme.colorScheme.surface
                    }

                    Surface(
                        modifier = Modifier.fillMaxWidth().testTag("pos_slot_${index}").clickable(enabled =!hasAnswered) { onSelectSlot(index) },
                        shape = RoundedCornerShape(12.dp),
                        color = slotBg,
                        border = slotBorder
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column {
                                Text(
                                    text = slot.word,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = TextPrimary
                                )
                                if (slot.roleHint.isNotBlank()) {
                                    Text(
                                        text = slot.roleHint,
                                        fontSize = 11.sp,
                                        color = TextMuted
                                    )
                                }
                            }

                            Row(verticalAlignment = Alignment.CenterVertically) {
                                if (assignedType!= null) {
                                    Surface(
                                        shape = RoundedCornerShape(8.dp),
                                        color = if (hasAnswered && isSlotCorrect == false) ErrorRed.copy(alpha = 0.15f) else PrimaryBlue.copy(alpha = 0.15f)
                                    ) {
                                        Text(
                                            text = assignedType.title,
                                            fontSize = 12.5.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = if (hasAnswered && isSlotCorrect == false) ErrorRed else PrimaryBlue,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                        )
                                    }
                                } else {
                                    Text(
                                        text = "[ Tap to choose ]",
                                        fontSize = 12.sp,
                                        color = PrimaryBlueLight,
                                        fontWeight = FontWeight.Medium
                                    )
                                }

                                if (hasAnswered) {
                                    Spacer(modifier = Modifier.width(8.dp))
                                    if (isSlotCorrect == true) {
                                        Icon(
                                            imageVector = Icons.Default.Check,
                                            contentDescription = "Correct",
                                            tint = SuccessGreen,
                                            modifier = Modifier.size(18.dp)
                                        )
                                    } else {
                                        Column(horizontalAlignment = Alignment.End) {
                                            Icon(
                                                imageVector = Icons.Default.Close,
                                                contentDescription = "Incorrect",
                                                tint = ErrorRed,
                                                modifier = Modifier.size(18.dp)
                                            )
                                            Text(
                                                text = slot.correctType.title,
                                                fontSize = 10.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = SuccessGreen
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Part of Speech Selection Buttons (visible while answering)
            if (!hasAnswered) {
                Text(
                    text = "Assign to '${question.slots.getOrNull(selectedSlotIndex)?.word?: ""}':",
                    fontSize = 12.5.sp,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryBlue
                )
                Spacer(modifier = Modifier.height(6.dp))

                val options = PartOfSpeechType.entries.chunked(4)
                options.forEach { rowOptions ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        rowOptions.forEach { opt ->
                            Surface(
                                modifier = Modifier.weight(1f).clip(RoundedCornerShape(8.dp)).clickable { onAssignAnswer(opt) }.testTag("pos_assign_${opt.name.lowercase()}"),
                                shape = RoundedCornerShape(8.dp),
                                color = if (slotAnswers[selectedSlotIndex] == opt) PrimaryBlue else MaterialTheme.colorScheme.surfaceVariant,
                                border = BorderStroke(1.dp, if (slotAnswers[selectedSlotIndex] == opt) PrimaryBlue else MaterialTheme.colorScheme.outlineVariant)
                            ) {
                                Text(
                                    text = opt.shortLabel,
                                    fontSize = 11.5.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = if (slotAnswers[selectedSlotIndex] == opt) Color.White else TextPrimary,
                                    textAlign = TextAlign.Center,
                                    modifier = Modifier.padding(vertical = 8.dp)
                                )
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Submit Button
                Button(
                    onClick = onSubmit,
                    enabled = allSlotsFilled,
                    modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp).testTag("pos_phase2_submit_button"),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue)
                ) {
                    Text(
                        text = if (allSlotsFilled) {
                            if (isHinglish) "Check Answer (janchen)" else if (isOdia) OdiaTranslations.getBilingualOdia("Submit Answer", "Check Answer (janchen)") else "Submit Answer"
                        } else {
                            if (isHinglish) "Sabhi blanks bharein (${slotAnswers.size}/${question.slots.size})" else if (isOdia) OdiaTranslations.getBilingualOdia("Fill all slots (${slotAnswers.size}/${question.slots.size})", "Sabhi blanks bharein (${slotAnswers.size}/${question.slots.size})") else "Fill all slots (${slotAnswers.size}/${question.slots.size})"
                        },
                        fontSize = 14.5.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            // Explanation after submission
            AnimatedVisibility(visible = hasAnswered, enter = fadeIn()) {
                Column(modifier = Modifier.padding(top = 12.dp)) {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        color = if (quizState.isCorrect) SuccessContainer.copy(alpha = 0.6f) else ErrorContainer.copy(alpha = 0.6f),
                        border = BorderStroke(1.dp, if (quizState.isCorrect) SuccessGreen else ErrorRed)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = if (quizState.isCorrect) Icons.Default.CheckCircle else Icons.Default.Close,
                                    contentDescription = null,
                                    tint = if (quizState.isCorrect) SuccessGreen else ErrorRed,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = if (quizState.isCorrect) "All Correct! bilkul sahi!" else "Detailed Breakdown:",
                                    fontSize = 13.5.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (quizState.isCorrect) SuccessGreen else ErrorRed
                                )
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = if (isHinglish) question.explanationHinglish else if (isOdia) OdiaTranslations.getBilingualOdia(question.explanationEn, question.explanationHinglish) else question.explanationEn,
                                fontSize = 12.sp,
                                color = TextPrimary,
                                lineHeight = 17.sp
                            )
                        }
                    }
                }
            }
        }
    }
}

// =========================================================================
// QUIZ COMPLETION VIEW: Final Score & Review of Correct/Incorrect
// =========================================================================
@Composable
fun PosQuizCompletionView(
    isHinglish: Boolean,
    score: Int,
    total: Int,
    results: List<PosQuestionResult>,
    onRestart: () -> Unit,
    onGoToPartC: () -> Unit
) {
    val percentage = if (total > 0) ((score.toFloat() / total) * 100).toInt() else 0

    val (badgeTitle, badgeColor) = when {
        percentage >= 90 -> Pair(if (isHinglish) "Parts of Speech Master! 🏆" else if (isOdia) OdiaTranslations.getBilingualOdia("Parts of Speech Master! 🏆", "Parts of Speech Master! 🏆") else "Parts of Speech Master! 🏆", Color(0xFF16A34A))
        percentage >= 70 -> Pair(if (isHinglish) "Bahut Badiya! 🌟" else if (isOdia) OdiaTranslations.getBilingualOdia("Great Job! 🌟", "Bahut Badiya! 🌟") else "Great Job! 🌟", PrimaryBlue)
        else -> Pair(if (isHinglish) "Abhyas Jari Rakhein! 💪" else if (isOdia) OdiaTranslations.getBilingualOdia("Keep Practicing! 💪", "Abhyas Jari Rakhein! 💪") else "Keep Practicing! 💪", Color(0xFFD97706))
    }

    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Score Celebration Card
        Card(
            modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = PrimaryContainer)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth().padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    imageVector = Icons.Default.Stars,
                    contentDescription = null,
                    tint = PrimaryBlue,
                    modifier = Modifier.size(56.dp)
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = badgeTitle,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = badgeColor
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "Score: $score / $total ($percentage%)",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = TextPrimary
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = if (isHinglish) "Aapne Parts of Speech ke 10 mixed questions successfully complete kiye hain!" else if (isOdia) OdiaTranslations.getBilingualOdia("You successfully completed the 10 mixed Parts of Speech practice questions!", "Aapne Parts of Speech ke 10 mixed questions successfully complete kiye hain!") else "You successfully completed the 10 mixed Parts of Speech practice questions!",
                    fontSize = 13.sp,
                    color = TextSecondary,
                    textAlign = TextAlign.Center
                )
            }
        }

        // Action Buttons: Try Again (reshuffles) & Review Sentences
        Row(
            modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Button(
                onClick = onRestart,
                modifier = Modifier.weight(1f).heightIn(min = 48.dp).testTag("pos_try_again_button"),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue)
            ) {
                Icon(imageVector = Icons.Default.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = if (isHinglish) "Try Again (Shuffle)" else if (isOdia) OdiaTranslations.getBilingualOdia("Try Again", "Try Again (Shuffle)") else "Try Again",
                    fontSize = 13.5.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Button(
                onClick = onGoToPartC,
                modifier = Modifier.weight(1f).heightIn(min = 48.dp).testTag("pos_review_sentences_button"),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Icon(imageVector = Icons.Default.MenuBook, contentDescription = null, tint = TextPrimary, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = if (isHinglish) "Part C Sentences" else if (isOdia) OdiaTranslations.getBilingualOdia("Part C Sentences", "Part C Sentences") else "Part C Sentences",
                    fontSize = 13.5.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
            }
        }

        // Review Correct & Incorrect Section
        if (results.isNotEmpty()) {
            Text(
                text = if (isHinglish) "Review Questions (Correct & Incorrect):" else if (isOdia) OdiaTranslations.getBilingualOdia("Review Question Answers:", "Review Questions (Correct & Incorrect):") else "Review Question Answers:",
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary,
                modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp)
            )

            results.forEachIndexed { idx, res ->
                Card(
                    modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, if (res.isCorrect) SuccessGreen.copy(alpha = 0.5f) else ErrorRed.copy(alpha = 0.5f))
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "Q${idx + 1}: ${res.sentenceDisplay}",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = TextPrimary,
                                modifier = Modifier.weight(1f)
                            )
                            Icon(
                                imageVector = if (res.isCorrect) Icons.Default.CheckCircle else Icons.Default.Close,
                                contentDescription = null,
                                tint = if (res.isCorrect) SuccessGreen else ErrorRed,
                                modifier = Modifier.size(18.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(4.dp))

                        Row {
                            Text(text = "Your Answer: ", fontSize = 12.sp, color = TextMuted)
                            Text(
                                text = res.userAnswerSummary,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = if (res.isCorrect) SuccessGreen else ErrorRed
                            )
                        }

                        if (!res.isCorrect) {
                            Row {
                                Text(text = "Correct Answer: ", fontSize = 12.sp, color = TextMuted)
                                Text(
                                    text = res.correctAnswerSummary,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = SuccessGreen
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(2.dp))

                        Text(
                            text = res.explanation,
                            fontSize = 11.5.sp,
                            color = TextSecondary
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
    }
}
