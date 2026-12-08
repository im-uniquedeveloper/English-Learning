package com.example.englishapp.ui.screens

import com.example.englishapp.data.isOdia
import com.example.englishapp.data.OdiaTranslations
import com.example.englishapp.ui.components.AudioSpeakerButton

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.School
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
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.PrimaryTabRow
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
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.englishapp.data.LanguageMode
import com.example.englishapp.data.QuizQuestion
import com.example.englishapp.data.SentenceExample
import com.example.englishapp.data.SentenceExampleDetail
import com.example.englishapp.data.SentenceRepository
import com.example.englishapp.data.SentenceType
import com.example.englishapp.data.SentenceTypeDetail
import com.example.englishapp.ui.QuizState
import com.example.englishapp.ui.SentenceTab
import com.example.englishapp.ui.components.LanguageToggle
import com.example.englishapp.ui.theme.AccentAmber
import com.example.englishapp.ui.theme.AccentAmberContainer
import com.example.englishapp.ui.theme.DeclarativeBg
import com.example.englishapp.ui.theme.DeclarativeColor
import com.example.englishapp.ui.theme.ErrorContainer
import com.example.englishapp.ui.theme.ErrorRed
import com.example.englishapp.ui.theme.ExclamatoryBg
import com.example.englishapp.ui.theme.ExclamatoryColor
import com.example.englishapp.ui.theme.ImperativeBg
import com.example.englishapp.ui.theme.ImperativeColor
import com.example.englishapp.ui.theme.InterrogativeBg
import com.example.englishapp.ui.theme.InterrogativeColor
import com.example.englishapp.ui.theme.OnErrorContainer
import com.example.englishapp.ui.theme.OnSuccessContainer
import com.example.englishapp.ui.theme.PrimaryBlue
import com.example.englishapp.ui.theme.PrimaryBlueLight
import com.example.englishapp.ui.theme.PrimaryContainer
import com.example.englishapp.ui.theme.SuccessContainer
import com.example.englishapp.ui.theme.SuccessGreen
import com.example.englishapp.ui.theme.TextMuted
import com.example.englishapp.ui.theme.TextPrimary
import com.example.englishapp.ui.theme.TextSecondary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SentenceStructureScreen(
    currentLanguageMode: LanguageMode,
    currentTab: SentenceTab,
    quizState: QuizState,
    onLanguageToggle: (LanguageMode) -> Unit,
    onTabSelected: (SentenceTab) -> Unit,
    onBack: () -> Unit,
    onOptionSelected: (SentenceType) -> Unit,
    onNextQuestion: () -> Unit,
    onRestartQuiz: () -> Unit,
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
                            text = "Sentence Structure",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        )
                        Text(
                            text = when (currentTab) {
                                SentenceTab.PART_A -> if (isHinglish) "Part A: Sentence & 4 Types" else if (isOdia) OdiaTranslations.getBilingualOdia("Part A: Sentence & 4 Types", "Part A: Sentence & 4 Types") else "Part A: Sentence & 4 Types"
                                SentenceTab.PART_B -> if (isHinglish) "Part B: 40 Udaharan (Examples)" else if (isOdia) OdiaTranslations.getBilingualOdia("Part B: 40 Examples", "Part B: 40 Udaharan (Examples)") else "Part B: 40 Examples"
                                SentenceTab.PART_C -> if (isHinglish) "Part C: Practice Questions" else if (isOdia) OdiaTranslations.getBilingualOdia("Part C: Practice Questions", "Part C: Practice Questions") else "Part C: Practice Questions"
                            },
                            fontSize = 12.sp,
                            color = TextMuted
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("back_button")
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

            // Three Part Tabs: Part A, Part B, Part C
            val selectedTabIndex = when (currentTab) {
                SentenceTab.PART_A -> 0
                SentenceTab.PART_B -> 1
                SentenceTab.PART_C -> 2
            }

            PrimaryTabRow(
                selectedTabIndex = selectedTabIndex,
                containerColor = MaterialTheme.colorScheme.surface,
                contentColor = PrimaryBlueLight,
                indicator = {
                    TabRowDefaults.PrimaryIndicator(
                        modifier = Modifier.tabIndicatorOffset(selectedTabIndex),
                        color = PrimaryBlueLight
                    )
                }
            ) {
                Tab(
                    selected = currentTab == SentenceTab.PART_A,
                    onClick = { onTabSelected(SentenceTab.PART_A) },
                    text = {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = "Part A",
                                fontWeight = if (currentTab == SentenceTab.PART_A) FontWeight.Bold else FontWeight.Medium,
                                fontSize = 14.sp
                            )
                            Text(
                                text = if (isHinglish) "Types" else if (isOdia) OdiaTranslations.getBilingualOdia("Types", "Types") else "Types",
                                fontSize = 10.sp,
                                color = if (currentTab == SentenceTab.PART_A) PrimaryBlueLight else TextMuted
                            )
                        }
                    },
                    modifier = Modifier.testTag("tab_part_a")
                )
                Tab(
                    selected = currentTab == SentenceTab.PART_B,
                    onClick = { onTabSelected(SentenceTab.PART_B) },
                    text = {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = "Part B",
                                fontWeight = if (currentTab == SentenceTab.PART_B) FontWeight.Bold else FontWeight.Medium,
                                fontSize = 14.sp
                            )
                            Text(
                                text = if (isHinglish) "40 Examples" else if (isOdia) OdiaTranslations.getBilingualOdia("40 Examples", "40 Examples") else "40 Examples",
                                fontSize = 10.sp,
                                color = if (currentTab == SentenceTab.PART_B) PrimaryBlueLight else TextMuted
                            )
                        }
                    },
                    modifier = Modifier.testTag("tab_part_b")
                )
                Tab(
                    selected = currentTab == SentenceTab.PART_C,
                    onClick = { onTabSelected(SentenceTab.PART_C) },
                    text = {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = "Part C",
                                fontWeight = if (currentTab == SentenceTab.PART_C) FontWeight.Bold else FontWeight.Medium,
                                fontSize = 14.sp
                            )
                            Text(
                                text = if (isHinglish) "Practice" else if (isOdia) OdiaTranslations.getBilingualOdia("Practice", "Practice") else "Practice",
                                fontSize = 10.sp,
                                color = if (currentTab == SentenceTab.PART_C) PrimaryBlueLight else TextMuted
                            )
                        }
                    },
                    modifier = Modifier.testTag("tab_part_c")
                )
            }

            // Content Body
            Box(
                modifier = Modifier.fillMaxSize().weight(1f)
            ) {
                when (currentTab) {
                    SentenceTab.PART_A -> {
                        LearnSectionContent(
                            isHinglish = isHinglish,
                            onGoToPartB = { onTabSelected(SentenceTab.PART_B) }
                        )
                    }
                    SentenceTab.PART_B -> {
                        ExamplesSectionContent(
                            isHinglish = isHinglish,
                            onGoToPartC = { onTabSelected(SentenceTab.PART_C) }
                        )
                    }
                    SentenceTab.PART_C -> {
                        PracticeSectionContent(
                            quizState = quizState,
                            isHinglish = isHinglish,
                            onOptionSelected = onOptionSelected,
                            onNextQuestion = onNextQuestion,
                            onRestartQuiz = onRestartQuiz,
                            onReviewExamples = { onTabSelected(SentenceTab.PART_B) },
                            onReviewLesson = { onTabSelected(SentenceTab.PART_A) },
                            onBackToHome = onBack
                        )
                    }
                }
            }
        }
    }
}

// ==========================================
// PART A: SENTENCE & TYPES (EXACTLY AS IS)
// ==========================================
@Composable
private fun LearnSectionContent(
    isHinglish: Boolean,
    onGoToPartB: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 18.dp, vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Section Header Card: Definition of Sentence
        Card(
            modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp).testTag("sentence_definition_card"),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                val sentenceDefText = if (isHinglish) SentenceRepository.sentenceDefinitionHinglish else if (isOdia) OdiaTranslations.getBilingualOdia(SentenceRepository.sentenceDefinitionEn, SentenceRepository.sentenceDefinitionHinglish) else SentenceRepository.sentenceDefinitionEn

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
                            modifier = Modifier.size(38.dp).clip(CircleShape).background(PrimaryContainer),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.School,
                                contentDescription = "Definition",
                                tint = PrimaryBlueLight,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = if (isHinglish) "Sentence Kya Hota Hai?" else if (isOdia) OdiaTranslations.getBilingualOdia("What is a Sentence?", "Sentence Kya Hota Hai?") else "What is a Sentence?",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = TextPrimary
                            )
                            Text(
                                text = if (isHinglish) "saral pribhasha (Simple Definition)" else if (isOdia) OdiaTranslations.getBilingualOdia("Core Foundation", "saral pribhasha (Simple Definition)") else "Core Foundation",
                                fontSize = 12.sp,
                                color = TextMuted
                            )
                        }
                    }

                    AudioSpeakerButton(
                        textToSpeak = sentenceDefText,
                        testTag = "audio_sentence_def"
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    text = sentenceDefText,
                    fontSize = 14.sp,
                    color = TextSecondary,
                    lineHeight = 22.sp
                )

                Spacer(modifier = Modifier.height(16.dp))

                // 3 Rules checklist
                Column(
                    modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp)).background(MaterialTheme.colorScheme.surfaceVariant).padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    val points = if (isHinglish) SentenceRepository.sentenceRuleKeyPointsHinglish else if (isOdia) SentenceRepository.sentenceRuleKeyPointsEn.mapIndexed { idx, en -> OdiaTranslations.getBilingualOdia(en, SentenceRepository.sentenceRuleKeyPointsHinglish.getOrElse(idx) { en }) } else SentenceRepository.sentenceRuleKeyPointsEn
                    points.forEach { point ->
                        Row(verticalAlignment = Alignment.Top) {
                            Text(
                                text = "✓",
                                color = PrimaryBlueLight,
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp,
                                modifier = Modifier.padding(end = 8.dp)
                            )
                            Text(
                                text = point,
                                fontSize = 12.sp,
                                color = TextPrimary,
                                lineHeight = 18.sp
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Sentence Types Section Header
        Row(
            modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp).padding(horizontal = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = if (isHinglish) "Sentence Ke 4 Types" else if (isOdia) OdiaTranslations.getBilingualOdia("4 Types of Sentences", "Sentence Ke 4 Types") else "4 Types of Sentences",
                fontSize = 19.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // 4 Sentence Types Cards
        SentenceRepository.sentenceTypes.forEachIndexed { index, typeDetail ->
            SentenceTypeCard(
                index = index + 1,
                detail = typeDetail,
                isHinglish = isHinglish
            )
            Spacer(modifier = Modifier.height(16.dp))
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Bottom CTA to Part B Examples
        Card(
            modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(
                containerColor = PrimaryContainer
            )
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = if (isHinglish) "Sentence types samajh liye?" else if (isOdia) OdiaTranslations.getBilingualOdia("Learned the sentence types?", "Sentence types samajh liye?") else "Learned the sentence types?",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryBlue
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = if (isHinglish) {
                "Ab Part B me 40 practice-ready examples dekhein (10 Declarative, 10 Interrogative, 10 Imperative, 10 Exclamatory)."
            } else if (isOdia) {
                OdiaTranslations.getBilingualOdia("Now explore Part B with exactly 40 rich examples across all 4 sentence types.", "Ab Part B me 40 practice-ready examples dekhein (10 Declarative, 10 Interrogative, 10 Imperative, 10 Exclamatory).")
            } else {
                "Now explore Part B with exactly 40 rich examples across all 4 sentence types."
            },
                    fontSize = 13.sp,
                    color = TextSecondary,
                    textAlign = TextAlign.Center,
                    lineHeight = 18.sp
                )
                Spacer(modifier = Modifier.height(14.dp))
                Button(
                    onClick = onGoToPartB,
                    modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp).testTag("go_to_part_b_button"),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = PrimaryBlueLight
                    )
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = if (isHinglish) "Part B: 40 Udaharan Dekhein" else if (isOdia) OdiaTranslations.getBilingualOdia("Go to Part B: 40 Examples", "Part B: 40 Udaharan Dekhein") else "Go to Part B: 40 Examples",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = "Go to Examples",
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
private fun SentenceTypeCard(
    index: Int,
    detail: SentenceTypeDetail,
    isHinglish: Boolean
) {
    val (primaryColor, bgColor) = when (detail.type) {
        SentenceType.DECLARATIVE -> Pair(DeclarativeColor, DeclarativeBg)
        SentenceType.INTERROGATIVE -> Pair(InterrogativeColor, InterrogativeBg)
        SentenceType.IMPERATIVE -> Pair(ImperativeColor, ImperativeBg)
        SentenceType.EXCLAMATORY -> Pair(ExclamatoryColor, ExclamatoryBg)
    }

    Card(
        modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp).testTag("sentence_type_card_${detail.type.name}"),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            // Header row with Badge and Punctuation rule
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    modifier = Modifier.weight(1f, fill = false),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier.size(28.dp).clip(CircleShape).background(primaryColor),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "$index",
                            color = Color.White,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(
                            text = detail.type.title,
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        )
                        Text(
                            text = if (isHinglish) detail.type.hindiTitle else if (isOdia) OdiaTranslations.getBilingualOdia(detail.type.title, detail.type.hindiTitle) else "",
                            fontSize = 11.sp,
                            color = TextMuted
                        )
                    }
                }

                Spacer(modifier = Modifier.width(8.dp))

                // Punctuation chip
                Box(
                    modifier = Modifier.clip(RoundedCornerShape(8.dp)).background(bgColor).padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = "Ends with '${detail.type.punctuation}'",
                        color = primaryColor,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Explanation
            val typeDesc = if (isHinglish) detail.descriptionHinglish else if (isOdia) OdiaTranslations.getBilingualOdia(detail.descriptionEn, detail.descriptionHinglish) else detail.descriptionEn
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = typeDesc,
                    fontSize = 13.sp,
                    color = TextSecondary,
                    lineHeight = 20.sp,
                    modifier = Modifier.weight(1f).padding(end = 8.dp)
                )
                AudioSpeakerButton(
                    textToSpeak = typeDesc,
                    size = 30.dp,
                    iconSize = 16.dp,
                    tint = primaryColor,
                    testTag = "audio_type_${detail.type.name}"
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Rule Pill
            Row(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(MaterialTheme.colorScheme.surfaceVariant).padding(horizontal = 10.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Rule: ",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = primaryColor
                )
                Text(
                    text = if (isHinglish) detail.ruleHinglish else if (isOdia) OdiaTranslations.getBilingualOdia(detail.ruleEn, detail.ruleHinglish) else detail.ruleEn,
                    fontSize = 11.sp,
                    color = TextPrimary
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Examples header
            Text(
                text = if (isHinglish) "Udaharan (Examples):" else if (isOdia) OdiaTranslations.getBilingualOdia("Examples:", "Udaharan (Examples):") else "Examples:",
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                color = TextMuted
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Examples
            detail.examples.forEachIndexed { exIndex, example ->
                ExampleItemRow(
                    index = exIndex + 1,
                    example = example,
                    accentColor = primaryColor
                )
                if (exIndex < detail.examples.size - 1) {
                    Spacer(modifier = Modifier.height(6.dp))
                }
            }
        }
    }
}

@Composable
private fun ExampleItemRow(
    index: Int,
    example: SentenceExample,
    accentColor: Color
) {
    Column(
        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)).border(
                width = 1.dp,
                color = MaterialTheme.colorScheme.outline.copy(alpha = 0.4f),
                shape = RoundedCornerShape(10.dp)
            ).padding(12.dp)
    ) {
        // English sentence
        Text(
            text = "$index. \"${example.english}\"",
            fontSize = 13.5.sp,
            fontWeight = FontWeight.SemiBold,
            color = TextPrimary,
            lineHeight = 19.sp
        )

        Spacer(modifier = Modifier.height(5.dp))

        // Hindi / Hinglish translation
        Text(
            text = "→ " + (if (isOdia) OdiaTranslations.getTranslation(example.english, example.translation) else example.translation),
            fontSize = 12.5.sp,
            color = TextMuted,
            fontStyle = FontStyle.Italic,
            lineHeight = 18.sp
        )

        // Note badge with dedicated horizontal space
        if (example.note.isNotBlank()) {
            Spacer(modifier = Modifier.height(7.dp))
            Surface(
                shape = RoundedCornerShape(6.dp),
                color = accentColor.copy(alpha = 0.12f)
            ) {
                Text(
                    text = example.note,
                    fontSize = 11.sp,
                    color = accentColor,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                )
            }
        }
    }
}

// ==========================================
// PART B: EXAMPLES (EXACTLY 40 EXAMPLES)
// 10 Declarative, 10 Interrogative, 10 Imperative, 10 Exclamatory
// ==========================================
@Composable
private fun ExamplesSectionContent(
    isHinglish: Boolean,
    onGoToPartC: () -> Unit
) {
    var selectedFilter by remember { mutableStateOf<SentenceType?>(null) }

    val allExamples = SentenceRepository.fortyExamples
    val displayedExamples = remember(selectedFilter) {
        if (selectedFilter == null) {
            allExamples
        } else {
            allExamples.filter { it.type == selectedFilter }
        }
    }

    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 18.dp, vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Header Banner Card
        Card(
            modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp).testTag("part_b_header_card"),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier.size(38.dp).clip(CircleShape).background(PrimaryContainer),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.MenuBook,
                            contentDescription = "Examples Book",
                            tint = PrimaryBlueLight,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = if (isHinglish) "Part B: 40 Udaharan (Examples)" else if (isOdia) OdiaTranslations.getBilingualOdia("Part B: 40 Sentence Examples", "Part B: 40 Udaharan (Examples)") else "Part B: 40 Sentence Examples",
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        )
                        Text(
                            text = if (isHinglish) "Har type ke 10-10 sentences aur unke types" else if (isOdia) OdiaTranslations.getBilingualOdia("10 Declarative • 10 Interrogative • 10 Imperative • 10 Exclamatory", "Har type ke 10-10 sentences aur unke types") else "10 Declarative • 10 Interrogative • 10 Imperative • 10 Exclamatory",
                            fontSize = 11.5.sp,
                            color = TextMuted
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Type Filter Chips Row
        Row(
            modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp).horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            FilterChip(
                selected = selectedFilter == null,
                onClick = { selectedFilter = null },
                label = { Text("All (40)") },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = PrimaryBlueLight,
                    selectedLabelColor = Color.White
                ),
                shape = RoundedCornerShape(20.dp)
            )

            SentenceType.entries.forEach { type ->
                val (chipColor, _) = when (type) {
                    SentenceType.DECLARATIVE -> Pair(DeclarativeColor, DeclarativeBg)
                    SentenceType.INTERROGATIVE -> Pair(InterrogativeColor, InterrogativeBg)
                    SentenceType.IMPERATIVE -> Pair(ImperativeColor, ImperativeBg)
                    SentenceType.EXCLAMATORY -> Pair(ExclamatoryColor, ExclamatoryBg)
                }

                FilterChip(
                    selected = selectedFilter == type,
                    onClick = {
                        selectedFilter = if (selectedFilter == type) null else type
                    },
                    label = {
                        Text("${type.title} (10)")
                    },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = chipColor,
                        selectedLabelColor = Color.White
                    ),
                    shape = RoundedCornerShape(20.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Count indicator
        Row(
            modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp).padding(horizontal = 4.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = if (selectedFilter == null) {
                    if (isHinglish) "Sabhi 40 Udaharan:" else if (isOdia) OdiaTranslations.getBilingualOdia("Showing all 40 examples:", "Sabhi 40 Udaharan:") else "Showing all 40 examples:"
                } else {
                    if (isHinglish) "${selectedFilter?.title} ke 10 Udaharan:" else if (isOdia) OdiaTranslations.getBilingualOdia("Showing 10 ${selectedFilter?.title} examples:", "${selectedFilter?.title} ke 10 Udaharan:") else "Showing 10 ${selectedFilter?.title} examples:"
                },
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                color = TextSecondary
            )
            Text(
                text = "${displayedExamples.size} items",
                fontSize = 12.sp,
                color = TextMuted
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        // List of the 40 examples
        displayedExamples.forEach { example ->
            PartBExampleCard(
                example = example,
                isHinglish = isHinglish
            )
            Spacer(modifier = Modifier.height(10.dp))
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Bottom CTA Card to go to Part C Practice
        Card(
            modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp).testTag("part_b_to_c_card"),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(
                containerColor = PrimaryContainer
            )
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = if (isHinglish) "Udaharan dekh liye? Ab practice karein!" else if (isOdia) OdiaTranslations.getBilingualOdia("Ready to test your knowledge?", "Udaharan dekh liye? Ab practice karein!") else "Ready to test your knowledge?",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryBlue
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = if (isHinglish) {
                "Part C me inhi 40 sentences me se 10 random sawal aayenge. Har session me naye sawal milenge!"
            } else if (isOdia) {
                OdiaTranslations.getBilingualOdia("Part C tests you with 10 random questions picked from these 40 sentences. Try again anytime for a fresh 10!", "Part C me inhi 40 sentences me se 10 random sawal aayenge. Har session me naye sawal milenge!")
            } else {
                "Part C tests you with 10 random questions picked from these 40 sentences. Try again anytime for a fresh 10!"
            },
                    fontSize = 13.sp,
                    color = TextSecondary,
                    textAlign = TextAlign.Center,
                    lineHeight = 18.sp
                )
                Spacer(modifier = Modifier.height(14.dp))
                Button(
                    onClick = onGoToPartC,
                    modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp).testTag("go_to_part_c_button"),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = PrimaryBlueLight
                    )
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = if (isHinglish) "Part C: Practice Quiz Shuru Karein" else if (isOdia) OdiaTranslations.getBilingualOdia("Go to Part C: Practice Questions", "Part C: Practice Quiz Shuru Karein") else "Go to Part C: Practice Questions",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = "Go to Practice",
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
private fun PartBExampleCard(
    example: SentenceExampleDetail,
    isHinglish: Boolean
) {
    val (primaryColor, bgColor) = when (example.type) {
        SentenceType.DECLARATIVE -> Pair(DeclarativeColor, DeclarativeBg)
        SentenceType.INTERROGATIVE -> Pair(InterrogativeColor, InterrogativeBg)
        SentenceType.IMPERATIVE -> Pair(ImperativeColor, ImperativeBg)
        SentenceType.EXCLAMATORY -> Pair(ExclamatoryColor, ExclamatoryBg)
    }

    Card(
        modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp).testTag("part_b_example_${example.id}"),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.5.dp)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            // Top Row: Number and Sentence Type Badge
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Index tag
                Box(
                    modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(MaterialTheme.colorScheme.surfaceVariant).padding(horizontal = 8.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = "#${example.id}",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextMuted
                    )
                }

                // Correct Type Badge
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = bgColor
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = example.type.title,
                            fontSize = 11.5.sp,
                            fontWeight = FontWeight.Bold,
                            color = primaryColor
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "(${example.type.punctuation})",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = primaryColor
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // English sentence
            Text(
                text = "\"${example.english}\"",
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold,
                color = TextPrimary,
                lineHeight = 21.sp
            )

            Spacer(modifier = Modifier.height(4.dp))

            // Translation
            Text(
                text = "→ " + (if (isOdia) OdiaTranslations.getTranslation(example.english, example.translation) else example.translation),
                fontSize = 13.sp,
                color = TextMuted,
                fontStyle = FontStyle.Italic,
                lineHeight = 18.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Explanation note
            Row(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)).padding(horizontal = 10.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Why: ",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = primaryColor
                )
                Text(
                    text = if (isHinglish) example.explanationHinglish else if (isOdia) OdiaTranslations.getBilingualOdia(example.explanationEn, example.explanationHinglish) else example.explanationEn,
                    fontSize = 11.5.sp,
                    color = TextSecondary,
                    lineHeight = 16.sp
                )
            }
        }
    }
}

// ==========================================
// PART C: PRACTICE QUESTIONS
// Uses 10 random questions from the 40 pool
// ==========================================
@Composable
private fun PracticeSectionContent(
    quizState: QuizState,
    isHinglish: Boolean,
    onOptionSelected: (SentenceType) -> Unit,
    onNextQuestion: () -> Unit,
    onRestartQuiz: () -> Unit,
    onReviewExamples: () -> Unit,
    onReviewLesson: () -> Unit,
    onBackToHome: () -> Unit
) {
    if (quizState.isFinished) {
        QuizCompletionView(
            quizState = quizState,
            isHinglish = isHinglish,
            onRestartQuiz = onRestartQuiz,
            onReviewExamples = onReviewExamples,
            onReviewLesson = onReviewLesson,
            onBackToHome = onBackToHome
        )
    } else {
        val question = quizState.currentQuestion
        if (question == null) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Button(onClick = onRestartQuiz) {
                    Text("Start Practice")
                }
            }
        } else {
            ActiveQuizView(
                question = question,
                quizState = quizState,
                isHinglish = isHinglish,
                onOptionSelected = onOptionSelected,
                onNextQuestion = onNextQuestion
            )
        }
    }
}

@Composable
private fun ActiveQuizView(
    question: QuizQuestion,
    quizState: QuizState,
    isHinglish: Boolean,
    onOptionSelected: (SentenceType) -> Unit,
    onNextQuestion: () -> Unit
) {
    val total = quizState.totalQuestions
    val currentNum = quizState.currentIndex + 1
    val progress = if (total > 0) (quizState.currentIndex.toFloat() / total) else 0f

    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 20.dp, vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Question tracker & score
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = if (isHinglish) "Sawal $currentNum of $total" else if (isOdia) OdiaTranslations.getBilingualOdia("Question $currentNum of $total", "Sawal $currentNum of $total") else "Question $currentNum of $total",
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                color = TextMuted
            )
            Text(
                text = "Score: ${quizState.currentScore}",
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = PrimaryBlueLight
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Progress line
        LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier.fillMaxWidth().height(6.dp).clip(RoundedCornerShape(3.dp)),
            color = PrimaryBlueLight,
            trackColor = MaterialTheme.colorScheme.surfaceVariant,
            strokeCap = StrokeCap.Round
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Prompt Question Card
        Card(
            modifier = Modifier.fillMaxWidth().testTag("practice_question_card"),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "What type of sentence is this?",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary,
                    textAlign = TextAlign.Center
                )

                if (isHinglish) {
                    Text(
                        text = "(Ye kis type ka sentence hai?)",
                        fontSize = 12.sp,
                        color = TextMuted,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(top = 2.dp)
                    )
                } else if (isOdia) {
                    Text(
                        text = "(ଏହା କେଉଁ ପ୍ରକାରର ବାକ୍ୟ?)",
                        fontSize = 12.sp,
                        color = TextMuted,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(top = 2.dp)
                    )
                }

                Spacer(modifier = Modifier.height(18.dp))

                // The Sentence to classify
                Box(
                    modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp)).background(PrimaryContainer).padding(horizontal = 16.dp, vertical = 18.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "\"${question.sentence}\"",
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold,
                            color = PrimaryBlue,
                            textAlign = TextAlign.Center,
                            lineHeight = 24.sp
                        )
                        if (isHinglish && question.translation.isNotBlank()) {
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "(${question.translation})",
                                fontSize = 12.sp,
                                color = TextSecondary,
                                fontStyle = FontStyle.Italic,
                                textAlign = TextAlign.Center
                            )
                        } else if (isOdia && question.sentence.isNotBlank()) {
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "(${OdiaTranslations.getTranslation(question.sentence, question.translation)})",
                                fontSize = 12.sp,
                                color = TextSecondary,
                                fontStyle = FontStyle.Italic,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // 4 Options
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            SentenceType.entries.forEach { option ->
                QuizOptionButton(
                    option = option,
                    question = question,
                    quizState = quizState,
                    isHinglish = isHinglish,
                    isOdia = isOdia,
                    onSelect = { onOptionSelected(option) }
                )
            }
        }

        // Immediate Feedback Explanation Card
        AnimatedVisibility(
            visible = quizState.hasAnsweredCurrent,
            enter = fadeIn() + expandVertically(),
            exit = fadeOut() + shrinkVertically()
        ) {
            Column(
                modifier = Modifier.fillMaxWidth().padding(top = 12.dp)
            ) {
                Card(
                    modifier = Modifier.fillMaxWidth().testTag("feedback_explanation_card"),
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (quizState.isCorrect) SuccessContainer else ErrorContainer
                    )
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Icon(
                            imageVector = if (quizState.isCorrect) Icons.Default.CheckCircle else Icons.Default.Info,
                            contentDescription = "Result Feedback",
                            tint = if (quizState.isCorrect) SuccessGreen else ErrorRed,
                            modifier = Modifier.size(22.dp).padding(top = 2.dp)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = if (quizState.isCorrect) {
                                    if (isHinglish) "Sahi Jawab! (Correct)" else if (isOdia) OdiaTranslations.getBilingualOdia("Correct Answer!", "Sahi Jawab! (Correct)") else "Correct Answer!"
                                } else {
                                    if (isHinglish) "Galat Jawab! (Correct: ${question.correctType.title})" else if (isOdia) OdiaTranslations.getBilingualOdia("Incorrect! (Correct: ${question.correctType.title})", "Galat Jawab! (Correct: ${question.correctType.title})") else "Incorrect! (Correct: ${question.correctType.title})"
                                },
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp,
                                color = if (quizState.isCorrect) OnSuccessContainer else OnErrorContainer
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = if (isHinglish) question.explanationHinglish else if (isOdia) OdiaTranslations.getBilingualOdia(question.explanationEn, question.explanationHinglish) else question.explanationEn,
                                fontSize = 13.sp,
                                color = if (quizState.isCorrect) OnSuccessContainer else OnErrorContainer,
                                lineHeight = 18.sp
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // 'Next Question' Button
                Button(
                    onClick = onNextQuestion,
                    modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp).testTag("next_question_button"),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = PrimaryBlueLight
                    )
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = if (currentNum == total) {
                                if (isHinglish) "Result Dekhein" else if (isOdia) OdiaTranslations.getBilingualOdia("Finish & View Score", "Result Dekhein") else "Finish & View Score"
                            } else {
                                "Next question"
                            },
                            fontSize = 15.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color.White
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = "Next",
                            tint = Color.White,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun QuizOptionButton(
    option: SentenceType,
    question: QuizQuestion,
    quizState: QuizState,
    isHinglish: Boolean,
    isOdia: Boolean,
    onSelect: () -> Unit
) {
    val isAnswered = quizState.hasAnsweredCurrent
    val isSelected = quizState.selectedOption == option
    val isThisOptionCorrect = option == question.correctType

    val containerColor by animateColorAsState(
        targetValue = when {!isAnswered -> MaterialTheme.colorScheme.surface
            isSelected && isThisOptionCorrect -> SuccessContainer
            isSelected &&!isThisOptionCorrect -> ErrorContainer!isSelected && isThisOptionCorrect -> SuccessContainer.copy(alpha = 0.5f)
            else -> MaterialTheme.colorScheme.surface
        },
        label = "option_bg"
    )

    val borderColor by animateColorAsState(
        targetValue = when {!isAnswered -> MaterialTheme.colorScheme.outline
            isSelected && isThisOptionCorrect -> SuccessGreen
            isSelected &&!isThisOptionCorrect -> ErrorRed!isSelected && isThisOptionCorrect -> SuccessGreen
            else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)
        },
        label = "option_border"
    )

    Card(
        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp)).border(width = 1.5.dp, color = borderColor, shape = RoundedCornerShape(12.dp)).clickable(enabled =!isAnswered, onClick = onSelect).testTag("option_${option.name.lowercase()}"),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = containerColor)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 14.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = option.title,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = TextPrimary
                )
                Text(
                    text = if (isHinglish) option.hindiTitle else if (isOdia) OdiaTranslations.getBilingualOdia(option.title, option.hindiTitle) else "",
                    fontSize = 11.sp,
                    color = TextMuted
                )
            }

            // Indicator Icon
            if (isAnswered) {
                Spacer(modifier = Modifier.width(8.dp))
                if (isThisOptionCorrect) {
                    Icon(
                        imageVector = Icons.Default.Check,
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

// ==========================================
// QUIZ COMPLETION SUMMARY
// ==========================================
@Composable
private fun QuizCompletionView(
    quizState: QuizState,
    isHinglish: Boolean,
    onRestartQuiz: () -> Unit,
    onReviewExamples: () -> Unit,
    onReviewLesson: () -> Unit,
    onBackToHome: () -> Unit
) {
    val total = quizState.totalQuestions
    val score = quizState.currentScore
    val percentage = if (total > 0) ((score.toFloat() / total) * 100).toInt() else 0

    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 20.dp, vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Card(
            modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp).testTag("quiz_result_card"),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Trophy badge
                Box(
                    modifier = Modifier.size(76.dp).clip(CircleShape).background(AccentAmberContainer),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.EmojiEvents,
                        contentDescription = "Trophy",
                        tint = AccentAmber,
                        modifier = Modifier.size(42.dp)
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = if (percentage >= 80) {
                        if (isHinglish) "Shabash! Bohot Badhiya!" else if (isOdia) OdiaTranslations.getBilingualOdia("Outstanding Work!", "Shabash! Bohot Badhiya!") else "Outstanding Work!"
                    } else if (percentage >= 50) {
                        if (isHinglish) "Achha Prayas! (Good Effort)" else if (isOdia) OdiaTranslations.getBilingualOdia("Good Effort!", "Achha Prayas! (Good Effort)") else "Good Effort!"
                    } else {
                        if (isHinglish) "Koi Baat Nahi, Dubara Seekhein!" else if (isOdia) OdiaTranslations.getBilingualOdia("Keep Practicing!", "Koi Baat Nahi, Dubara Seekhein!") else "Keep Practicing!"
                    },
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = if (isHinglish) {
                "Aapne 10 random questions ki practice poori kar li hai aur aapka progress save ho gaya hai."
            } else if (isOdia) {
                OdiaTranslations.getBilingualOdia("You completed 10 random questions from the 40-sentence pool. Your progress has been saved!", "Aapne 10 random questions ki practice poori kar li hai aur aapka progress save ho gaya hai.")
            } else {
                "You completed 10 random questions from the 40-sentence pool. Your progress has been saved!"
            },
                    fontSize = 13.sp,
                    color = TextSecondary,
                    textAlign = TextAlign.Center,
                    lineHeight = 18.sp
                )

                Spacer(modifier = Modifier.height(20.dp))

                // Score Display
                Box(
                    modifier = Modifier.clip(RoundedCornerShape(14.dp)).background(PrimaryContainer).padding(horizontal = 24.dp, vertical = 14.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "$score / $total",
                            fontSize = 32.sp,
                            fontWeight = FontWeight.Bold,
                            color = PrimaryBlue
                        )
                        Text(
                            text = "$percentage% Accuracy",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = PrimaryBlueLight
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Actions: Try Again with 10 New Random Questions
                Button(
                    onClick = onRestartQuiz,
                    modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp).testTag("retake_practice_btn"),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = PrimaryBlueLight
                    )
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Refresh,
                            contentDescription = "Retake",
                            tint = Color.White,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = if (isHinglish) "Dubara Practice Karein (Naye 10 Sawal)" else if (isOdia) OdiaTranslations.getBilingualOdia("Try Again (10 New Questions)", "Dubara Practice Karein (Naye 10 Sawal)") else "Try Again (10 New Questions)",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color.White
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Review Part B (40 Examples)
                OutlinedButton(
                    onClick = onReviewExamples,
                    modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp).testTag("review_examples_btn"),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        text = if (isHinglish) "Part B: 40 Udaharan Review Karein" else if (isOdia) OdiaTranslations.getBilingualOdia("Review Part B (40 Examples)", "Part B: 40 Udaharan Review Karein") else "Review Part B (40 Examples)",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                        color = PrimaryBlueLight
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Review Lesson (Part A)
                OutlinedButton(
                    onClick = onReviewLesson,
                    modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp).testTag("review_lesson_btn"),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        text = if (isHinglish) "Part A: Lesson Review Karein" else if (isOdia) OdiaTranslations.getBilingualOdia("Review Part A (Sentence & Types)", "Part A: Lesson Review Karein") else "Review Part A (Sentence & Types)",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                        color = TextSecondary
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Back to Home
                OutlinedButton(
                    onClick = onBackToHome,
                    modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp).testTag("back_to_home_btn"),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        text = if (isHinglish) "Home Par Jayein" else if (isOdia) OdiaTranslations.getBilingualOdia("Back to Home", "Home Par Jayein") else "Back to Home",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                        color = TextSecondary
                    )
                }
            }
        }
    }
}
