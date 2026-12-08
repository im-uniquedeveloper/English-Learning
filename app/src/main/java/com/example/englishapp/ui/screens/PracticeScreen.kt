package com.example.englishapp.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.LocalOffer
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.englishapp.data.DifficultyLevel
import com.example.englishapp.data.GrammarSection
import com.example.englishapp.data.GrammarTopic
import com.example.englishapp.data.LanguageMode
import com.example.englishapp.data.LocalLanguageMode
import com.example.englishapp.data.OdiaTranslations
import com.example.englishapp.data.PracticeType
import com.example.englishapp.data.SentenceBankItem
import com.example.englishapp.data.SentenceBankRepository
import com.example.englishapp.data.SentenceFilter
import com.example.englishapp.data.isOdia
import com.example.englishapp.ui.components.AudioSpeakerButton
import com.example.englishapp.ui.theme.AccentAmber
import com.example.englishapp.ui.theme.AccentAmberContainer
import com.example.englishapp.ui.theme.PrimaryBlue
import com.example.englishapp.ui.theme.PrimaryBlueLight
import com.example.englishapp.ui.theme.PrimaryContainer
import com.example.englishapp.ui.theme.SuccessGreen
import com.example.englishapp.ui.theme.TextMuted
import com.example.englishapp.ui.theme.TextPrimary
import com.example.englishapp.ui.theme.TextSecondary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PracticeScreen(
    modifier: Modifier = Modifier
) {
    val languageMode = LocalLanguageMode.current
    val isOdiaLang = languageMode == LanguageMode.ODIA
    val isHinglish = languageMode == LanguageMode.HINGLISH

    var selectedSection by remember { mutableStateOf<GrammarSection?>(null) }
    var selectedTopic by remember { mutableStateOf<GrammarTopic?>(null) }
    var selectedPracticeType by remember { mutableStateOf<PracticeType?>(null) }
    var selectedLevel by remember { mutableStateOf<DifficultyLevel?>(null) }
    var searchQuery by remember { mutableStateOf("") }
    var selectedTag by remember { mutableStateOf<String?>(null) }

    // User responses state: item.id -> selected option index
    val userAnswers = remember { mutableStateMapOf<String, Int>() }
    // User explanation visibility state: item.id -> Boolean
    val showExplanations = remember { mutableStateMapOf<String, Boolean>() }

    // Apply filtering query dynamically to Sentence Bank
    val filterQuery = SentenceFilter(
        section = selectedSection,
        topic = selectedTopic,
        level = selectedLevel,
        practiceType = selectedPracticeType,
        tags = if (selectedTag != null) setOf(selectedTag!!) else emptySet(),
        searchQuery = if (searchQuery.isNotBlank()) searchQuery else null
    )

    val filteredSentences = remember(selectedSection, selectedTopic, selectedLevel, selectedPracticeType, selectedTag, searchQuery) {
        SentenceBankRepository.filter(filterQuery)
    }

    Surface(
        modifier = modifier
            .fillMaxSize()
            .statusBarsPadding(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp)
        ) {
            Spacer(modifier = Modifier.height(12.dp))

            // Screen Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = when {
                            isOdiaLang -> "କେନ୍ଦ୍ରୀୟ ଅଭ୍ୟାସ ବ୍ୟାଙ୍କ"
                            isHinglish -> "Central Practice Bank"
                            else -> "Central Sentence Bank"
                        },
                        fontSize = 24.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = PrimaryBlue
                    )
                    Text(
                        text = when {
                            isOdiaLang -> "ବିଷୟବସ୍ତୁ ଫିଲ୍ଟର କରି ଅଭ୍ୟାସ କରନ୍ତୁ"
                            isHinglish -> "Topic filter karke practice karein"
                            else -> "Filter grammar topics & drill sentences"
                        },
                        fontSize = 13.sp,
                        color = TextSecondary
                    )
                }

                // Reset Filters Button
                if (selectedSection != null || selectedTopic != null || selectedPracticeType != null || selectedLevel != null || selectedTag != null || searchQuery.isNotBlank()) {
                    IconButton(
                        onClick = {
                            selectedSection = null
                            selectedTopic = null
                            selectedPracticeType = null
                            selectedLevel = null
                            selectedTag = null
                            searchQuery = ""
                        },
                        modifier = Modifier.testTag("reset_filters_btn")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Refresh,
                            contentDescription = "Reset Filters",
                            tint = PrimaryBlue
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Search Bar
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("practice_search_bar"),
                placeholder = {
                    Text(
                        text = when {
                            isOdiaLang -> "ବାକ୍ୟ ବା ଟ୍ୟାଗ୍ ଖୋଜନ୍ତୁ..."
                            isHinglish -> "Sentence ya tag search karein..."
                            else -> "Search sentences, tags, or topics..."
                        },
                        fontSize = 14.sp
                    )
                },
                trailingIcon = {
                    if (searchQuery.isNotEmpty()) {
                        IconButton(onClick = { searchQuery = "" }) {
                            Icon(Icons.Default.Close, contentDescription = "Clear search", modifier = Modifier.size(18.dp))
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(12.dp)
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Topic Filter Chips (Horizontal Scroll)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // All Topics chip
                FilterChip(
                    selected = selectedTopic == null && selectedSection == null,
                    onClick = {
                        selectedTopic = null
                        selectedSection = null
                    },
                    label = {
                        Text(
                            text = if (isOdiaLang) "ସମସ୍ତ ପାଠ" else if (isHinglish) "Sabhi Topics" else "All Topics",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = PrimaryBlue,
                        selectedLabelColor = Color.White
                    ),
                    modifier = Modifier.testTag("filter_all_topics")
                )

                // Foundation section chip
                FilterChip(
                    selected = selectedSection == GrammarSection.FOUNDATION && selectedTopic == null,
                    onClick = {
                        selectedSection = if (selectedSection == GrammarSection.FOUNDATION) null else GrammarSection.FOUNDATION
                        selectedTopic = null
                    },
                    label = {
                        Text(
                            text = GrammarSection.FOUNDATION.getDisplayName(languageMode),
                            fontSize = 12.sp
                        )
                    },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = PrimaryBlue,
                        selectedLabelColor = Color.White
                    )
                )

                // Granular Foundation topic chips (5 active foundation topics)
                GrammarTopic.entries.filter { it.section == GrammarSection.FOUNDATION }.forEach { topic ->
                    val isSelected = selectedTopic == topic
                    FilterChip(
                        selected = isSelected,
                        onClick = {
                            if (isSelected) {
                                selectedTopic = null
                            } else {
                                selectedTopic = topic
                                selectedSection = topic.section
                            }
                        },
                        label = {
                            Text(
                                text = topic.getDisplayName(languageMode),
                                fontSize = 12.sp
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = PrimaryBlue,
                            selectedLabelColor = Color.White
                        ),
                        modifier = Modifier.testTag("filter_topic_${topic.code}")
                    )
                }

                // Core section chip
                FilterChip(
                    selected = selectedSection == GrammarSection.CORE && selectedTopic == null,
                    onClick = {
                        selectedSection = if (selectedSection == GrammarSection.CORE) null else GrammarSection.CORE
                        selectedTopic = null
                    },
                    label = {
                        Text(
                            text = GrammarSection.CORE.getDisplayName(languageMode),
                            fontSize = 12.sp
                        )
                    },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = PrimaryBlue,
                        selectedLabelColor = Color.White
                    )
                )

                // Granular Core topic chips
                GrammarTopic.entries.filter { it.section == GrammarSection.CORE }.forEach { topic ->
                    val isSelected = selectedTopic == topic
                    FilterChip(
                        selected = isSelected,
                        onClick = {
                            if (isSelected) {
                                selectedTopic = null
                            } else {
                                selectedTopic = topic
                                selectedSection = topic.section
                            }
                        },
                        label = {
                            Text(
                                text = topic.getDisplayName(languageMode),
                                fontSize = 12.sp
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = PrimaryBlue,
                            selectedLabelColor = Color.White
                        ),
                        modifier = Modifier.testTag("filter_topic_${topic.code}")
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // 6 Practice Types Filter Chips (Horizontal Scroll)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // All Practice Types chip
                FilterChip(
                    selected = selectedPracticeType == null,
                    onClick = { selectedPracticeType = null },
                    label = {
                        Text(
                            text = if (isOdiaLang) "ସମସ୍ତ ଅଭ୍ୟାସ ପ୍ରକାର" else if (isHinglish) "All Practice Types" else "All Types",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Medium
                        )
                    },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = AccentAmber,
                        selectedLabelColor = Color.Black
                    ),
                    modifier = Modifier.testTag("filter_all_practice_types")
                )

                // 6 Explicit Practice Types
                PracticeType.foundationPracticeTypes.forEach { pType ->
                    val isSelected = selectedPracticeType == pType
                    FilterChip(
                        selected = isSelected,
                        onClick = {
                            selectedPracticeType = if (isSelected) null else pType
                        },
                        label = {
                            Text(
                                text = pType.getDisplayName(languageMode),
                                fontSize = 11.sp
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = AccentAmber,
                            selectedLabelColor = Color.Black
                        ),
                        modifier = Modifier.testTag("filter_practice_type_${pType.code}")
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Active Filter Result Banner
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .background(PrimaryContainer.copy(alpha = 0.5f))
                    .padding(horizontal = 12.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Tune,
                        contentDescription = null,
                        tint = PrimaryBlue,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (isOdiaLang) {
                            "ମିଳିଥିବା ବାକ୍ୟ: ${filteredSentences.size}"
                        } else if (isHinglish) {
                            "Total Sentences: ${filteredSentences.size}"
                        } else {
                            "Loaded Sentences: ${filteredSentences.size}"
                        },
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryBlue
                    )
                }

                if (selectedTopic != null) {
                    Text(
                        text = selectedTopic!!.getDisplayName(languageMode),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium,
                        color = TextSecondary
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Sentences List
            if (filteredSentences.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            imageVector = Icons.Default.FilterList,
                            contentDescription = null,
                            tint = TextMuted,
                            modifier = Modifier.size(48.dp)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = if (isOdiaLang) "କୌଣସି ବାକ୍ୟ ମିଳିଲା ନାହିଁ" else if (isHinglish) "Koi sentence nahi mila" else "No sentences match this filter",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = TextSecondary
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = if (isOdiaLang) "ଅନ୍ୟ ଏକ ଫିଲ୍ଟର ଚେଷ୍ଟା କରନ୍ତୁ" else if (isHinglish) "Doosra topic ya filter chunein" else "Try selecting another topic or tag",
                            fontSize = 13.sp,
                            color = TextMuted
                        )
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    verticalArrangement = Arrangement.spacedBy(14.dp),
                    contentPadding = PaddingValues(bottom = 24.dp)
                ) {
                    itemsIndexed(filteredSentences, key = { _, item -> item.id }) { index, item ->
                        val selectedOpt = userAnswers[item.id]
                        val showExp = showExplanations[item.id] ?: false

                        SentenceBankPracticeCard(
                            item = item,
                            itemIndex = index + 1,
                            selectedOption = selectedOpt,
                            showExplanation = showExp,
                            languageMode = languageMode,
                            onOptionSelected = { optIndex ->
                                userAnswers[item.id] = optIndex
                                showExplanations[item.id] = true
                            },
                            onToggleExplanation = {
                                showExplanations[item.id] = !showExp
                            },
                            onTagClick = { tag ->
                                selectedTag = if (selectedTag == tag) null else tag
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun SentenceBankPracticeCard(
    item: SentenceBankItem,
    itemIndex: Int,
    selectedOption: Int?,
    showExplanation: Boolean,
    languageMode: LanguageMode,
    onOptionSelected: (Int) -> Unit,
    onToggleExplanation: () -> Unit,
    onTagClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val isOdiaLang = languageMode == LanguageMode.ODIA
    val isHinglish = languageMode == LanguageMode.HINGLISH
    val isAnswered = selectedOption != null
    val isCorrect = selectedOption == item.correctIndex

    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("sentence_item_${item.id}"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(
            1.dp,
            if (isAnswered) {
                if (isCorrect) SuccessGreen.copy(alpha = 0.6f) else Color(0xFFEF4444).copy(alpha = 0.6f)
            } else {
                MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)
            }
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            // Header Row: Topic Badge, Level Badge & Audio Button
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    // Topic Pill
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .background(PrimaryContainer)
                            .padding(horizontal = 8.dp, vertical = 3.dp)
                    ) {
                        Text(
                            text = item.topic.getDisplayName(languageMode),
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = PrimaryBlue
                        )
                    }

                    // Level Pill
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .background(AccentAmberContainer)
                            .padding(horizontal = 6.dp, vertical = 3.dp)
                    ) {
                        Text(
                            text = item.level.getDisplayName(languageMode),
                            fontSize = 10.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = AccentAmber
                        )
                    }
                }

                // Audio Button
                AudioSpeakerButton(
                    textToSpeak = item.sentence,
                    modifier = Modifier.size(34.dp)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Sentence Text / Blank
            val displayText = if (item.blankedSentence != null && !isAnswered) {
                item.blankedSentence
            } else {
                item.sentence
            }

            Text(
                text = "$itemIndex. $displayText",
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary,
                lineHeight = 24.sp
            )

            Spacer(modifier = Modifier.height(4.dp))

            // Translation
            Text(
                text = item.translation.getText(languageMode),
                fontSize = 13.5.sp,
                color = TextSecondary,
                lineHeight = 19.sp
            )

            // Prompt question if present
            if (item.promptQuestion != null) {
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = item.promptQuestion.getText(languageMode),
                    fontSize = 12.5.sp,
                    fontWeight = FontWeight.Medium,
                    color = PrimaryBlue
                )
            }

            // Options Grid / Rows
            if (item.options.isNotEmpty()) {
                Spacer(modifier = Modifier.height(12.dp))
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    item.options.forEachIndexed { optIndex, optionText ->
                        val isSelectedThis = selectedOption == optIndex
                        val isCorrectOption = optIndex == item.correctIndex

                        val btnColor = when {
                            !isAnswered -> MaterialTheme.colorScheme.surface
                            isCorrectOption -> SuccessGreen.copy(alpha = 0.12f)
                            isSelectedThis -> Color(0xFFFEE2E2)
                            else -> MaterialTheme.colorScheme.surface
                        }

                        val borderColor = when {
                            !isAnswered -> if (isSelectedThis) PrimaryBlue else MaterialTheme.colorScheme.outlineVariant
                            isCorrectOption -> SuccessGreen
                            isSelectedThis -> Color(0xFFEF4444)
                            else -> MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f)
                        }

                        val textColor = when {
                            !isAnswered -> TextPrimary
                            isCorrectOption -> SuccessGreen
                            isSelectedThis -> Color(0xFFDC2626)
                            else -> TextSecondary
                        }

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(10.dp))
                                .background(btnColor)
                                .clickable(enabled = !isAnswered) {
                                    onOptionSelected(optIndex)
                                }
                                .padding(horizontal = 12.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "${('A' + optIndex)}. $optionText",
                                fontSize = 14.sp,
                                fontWeight = if (isSelectedThis || (isAnswered && isCorrectOption)) FontWeight.Bold else FontWeight.Normal,
                                color = textColor
                            )

                            if (isAnswered) {
                                if (isCorrectOption) {
                                    Icon(
                                        imageVector = Icons.Default.CheckCircle,
                                        contentDescription = "Correct",
                                        tint = SuccessGreen,
                                        modifier = Modifier.size(18.dp)
                                    )
                                } else if (isSelectedThis) {
                                    Icon(
                                        imageVector = Icons.Default.Close,
                                        contentDescription = "Incorrect",
                                        tint = Color(0xFFEF4444),
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Explanation Section
            if (isAnswered && (item.explanation != null || item.ruleTip != null)) {
                Spacer(modifier = Modifier.height(10.dp))
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f))
                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onToggleExplanation() },
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Lightbulb,
                            contentDescription = null,
                            tint = AccentAmber,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = if (isOdiaLang) "ବ୍ୟାକରଣ ବୁଝନ୍ତୁ (Rule & Reason)" else if (isHinglish) "Grammar Niyam aur Reason" else "Grammar Explanation",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = PrimaryBlue
                        )
                    }

                    Text(
                        text = if (showExplanation) (if (isOdiaLang) "ଲୁଚାନ୍ତୁ ▲" else "Hide ▲") else (if (isOdiaLang) "ଦେଖନ୍ତୁ ▼" else "Show ▼"),
                        fontSize = 11.sp,
                        color = PrimaryBlue
                    )
                }

                AnimatedVisibility(
                    visible = showExplanation,
                    enter = fadeIn(),
                    exit = fadeOut()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 8.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f))
                            .padding(10.dp)
                    ) {
                        if (item.explanation != null) {
                            Text(
                                text = item.explanation.getText(languageMode),
                                fontSize = 12.5.sp,
                                color = TextPrimary,
                                lineHeight = 18.sp
                            )
                        }

                        if (item.ruleTip != null) {
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "💡 ${item.ruleTip.getText(languageMode)}",
                                fontSize = 11.5.sp,
                                fontWeight = FontWeight.Medium,
                                color = AccentAmber
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Tags Row
            if (item.tags.isNotEmpty()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.LocalOffer,
                        contentDescription = null,
                        tint = TextMuted,
                        modifier = Modifier.size(12.dp)
                    )

                    item.tags.forEach { tag ->
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(4.dp))
                                .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f))
                                .clickable { onTagClick(tag) }
                                .padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = "#$tag",
                                fontSize = 10.sp,
                                color = TextSecondary
                            )
                        }
                    }
                }
            }
        }
    }
}
