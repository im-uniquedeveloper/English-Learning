package com.example.englishapp.ui.screens

import com.example.englishapp.data.isOdia

import com.example.englishapp.data.LanguageMode

import com.example.englishapp.data.OdiaTranslations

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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Spellcheck
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.englishapp.data.ChooseNaturalItem
import com.example.englishapp.data.PrepositionErrorCorrectionItem
import com.example.englishapp.data.PrepositionFillBlankItem
import com.example.englishapp.data.PrepositionMiniConversationItem
import com.example.englishapp.data.PrepositionMixedReviewQuestion
import com.example.englishapp.data.PrepositionsPracticeData
import com.example.englishapp.ui.theme.AccentAmber
import com.example.englishapp.ui.theme.AccentAmberContainer
import com.example.englishapp.ui.theme.AccentAmberDark
import com.example.englishapp.ui.theme.DeclarativeBg
import com.example.englishapp.ui.theme.DeclarativeColor
import com.example.englishapp.ui.theme.ErrorContainer
import com.example.englishapp.ui.theme.ErrorRed
import com.example.englishapp.ui.theme.OnAccentAmberContainer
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

enum class PrepositionsPartCSubFilter {
    ALL,
    FILL_BLANKS,
    NATURAL_CHOICE,
    ERROR_CORRECTION,
    MINI_CONVERSATIONS,
    MIXED_REVIEW
}

@Composable
fun PrepositionsPartCContent(
    isHinglish: Boolean,
    modifier: Modifier = Modifier
) {
    var selectedFilter by remember { mutableStateOf(PrepositionsPartCSubFilter.ALL) }
    val scrollState = rememberScrollState()

    Column(
        modifier = modifier.fillMaxSize().verticalScroll(scrollState).padding(bottom = 40.dp)
    ) {
        // Hero Banner
        PrepositionsPartCHeroBanner(isHinglish = isHinglish)

        Spacer(modifier = Modifier.height(16.dp))

        // Filter Chips Row
        PrepositionsPartCFilterBar(
            selectedFilter = selectedFilter,
            onFilterSelected = { selectedFilter = it },
            isHinglish = isHinglish
        )

        Spacer(modifier = Modifier.height(16.dp))

        // SECTION 1: Fill In The Blanks
        if (selectedFilter == PrepositionsPartCSubFilter.ALL || selectedFilter == PrepositionsPartCSubFilter.FILL_BLANKS) {
            PrepositionsFillInTheBlanksSection(isHinglish = isHinglish)
            Spacer(modifier = Modifier.height(24.dp))
        }

        // SECTION 2: Choose Natural Preposition
        if (selectedFilter == PrepositionsPartCSubFilter.ALL || selectedFilter == PrepositionsPartCSubFilter.NATURAL_CHOICE) {
            PrepositionsChooseNaturalSection(isHinglish = isHinglish)
            Spacer(modifier = Modifier.height(24.dp))
        }

        // SECTION 3: Error Correction / Spot & Fix
        if (selectedFilter == PrepositionsPartCSubFilter.ALL || selectedFilter == PrepositionsPartCSubFilter.ERROR_CORRECTION) {
            PrepositionsErrorCorrectionSection(isHinglish = isHinglish)
            Spacer(modifier = Modifier.height(24.dp))
        }

        // SECTION 4: Mini Conversations
        if (selectedFilter == PrepositionsPartCSubFilter.ALL || selectedFilter == PrepositionsPartCSubFilter.MINI_CONVERSATIONS) {
            PrepositionsMiniConversationsSection(isHinglish = isHinglish)
            Spacer(modifier = Modifier.height(24.dp))
        }

        // SECTION 5: 10-Question Mixed Review Test
        if (selectedFilter == PrepositionsPartCSubFilter.ALL || selectedFilter == PrepositionsPartCSubFilter.MIXED_REVIEW) {
            PrepositionsMixedReviewSection(isHinglish = isHinglish)
        }
    }
}

// ══════════════════════════════════════════════════════════════════════════
// HERO BANNER
// ══════════════════════════════════════════════════════════════════════════
@Composable
private fun PrepositionsPartCHeroBanner(isHinglish: Boolean) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp).testTag("prepositions_part_c_hero_card"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = PrimaryContainer.copy(alpha = 0.45f)),
        border = BorderStroke(1.dp, PrimaryBlue.copy(alpha = 0.2f))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    modifier = Modifier.size(38.dp).clip(CircleShape).background(PrimaryBlue),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Quiz,
                        contentDescription = "Practice & Drills",
                        tint = Color.White,
                        modifier = Modifier.size(22.dp)
                    )
                }

                Column {
                    Text(
                        text = if (isHinglish) "Part C: Prepositions Practice Lab (vyavharik abhyas)" else if (isOdia) OdiaTranslations.getBilingualOdia("Part C: Practice & Mastery Lab", "Part C: Prepositions Practice Lab (vyavharik abhyas)") else "Part C: Practice & Mastery Lab",
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryBlueDark
                    )
                    Text(
                        text = if (isHinglish) "Fill-in-the-blanks • Natural Choice • Error Correction • Mini Dialogues • 10-Question Review" else if (isOdia) OdiaTranslations.getBilingualOdia("Fill-in-the-blanks • Natural Phrasing • Error Spotter • Dialogues • Mixed Review Test", "Fill-in-the-blanks • Natural Choice • Error Correction • Mini Dialogues • 10-Question Review") else "Fill-in-the-blanks • Natural Phrasing • Error Spotter • Dialogues • Mixed Review Test",
                        fontSize = 11.sp,
                        color = TextSecondary
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = if (isHinglish) "Prepositions par pakad kewal niyam yad karne se nahi, balki lgatar abhyas karne se aati hai. yahan vastvik vakyon mein abhyas karein aur turant Apna skor v sudhar dekhen!" else if (isOdia) OdiaTranslations.getBilingualOdia("True fluency in prepositions comes from extensive active practice. Test your instincts across interactive fill-in-the-blanks, spot everyday speaking mistakes, complete spoken dialogues, and take the 10-question mixed review test.", "Prepositions par pakad kewal niyam yad karne se nahi, balki lgatar abhyas karne se aati hai. yahan vastvik vakyon mein abhyas karein aur turant Apna skor v sudhar dekhen!") else "True fluency in prepositions comes from extensive active practice. Test your instincts across interactive fill-in-the-blanks, spot everyday speaking mistakes, complete spoken dialogues, and take the 10-question mixed review test.",
                fontSize = 13.sp,
                color = TextPrimary,
                lineHeight = 19.sp
            )
        }
    }
}

// ══════════════════════════════════════════════════════════════════════════
// FILTER BAR
// ══════════════════════════════════════════════════════════════════════════
@Composable
private fun PrepositionsPartCFilterBar(
    selectedFilter: PrepositionsPartCSubFilter,
    onFilterSelected: (PrepositionsPartCSubFilter) -> Unit,
    isHinglish: Boolean
) {
    val filters = listOf(
        PrepositionsPartCSubFilter.ALL to if (isHinglish) "🌟 Sabhi (All)" else if (isOdia) OdiaTranslations.getBilingualOdia("🌟 All Practice", "🌟 Sabhi (All)") else "🌟 All Practice",
        PrepositionsPartCSubFilter.FILL_BLANKS to if (isHinglish) "✏️ 1. Fill in Blanks" else if (isOdia) OdiaTranslations.getBilingualOdia("✏️ 1. Fill in Blanks", "✏️ 1. Fill in Blanks") else "✏️ 1. Fill in Blanks",
        PrepositionsPartCSubFilter.NATURAL_CHOICE to if (isHinglish) "🎯 2. Natural Choice" else if (isOdia) OdiaTranslations.getBilingualOdia("🎯 2. Natural Choice", "🎯 2. Natural Choice") else "🎯 2. Natural Choice",
        PrepositionsPartCSubFilter.ERROR_CORRECTION to if (isHinglish) "🔍 3. Spot & Fix Errors" else if (isOdia) OdiaTranslations.getBilingualOdia("🔍 3. Spot & Fix", "🔍 3. Spot & Fix Errors") else "🔍 3. Spot & Fix",
        PrepositionsPartCSubFilter.MINI_CONVERSATIONS to if (isHinglish) "💬 4. Spoken Dialogues" else if (isOdia) OdiaTranslations.getBilingualOdia("💬 4. Dialogues", "💬 4. Spoken Dialogues") else "💬 4. Dialogues",
        PrepositionsPartCSubFilter.MIXED_REVIEW to if (isHinglish) "🏆 5. 10-Question Test" else if (isOdia) OdiaTranslations.getBilingualOdia("🏆 5. Mixed Test", "🏆 5. 10-Question Test") else "🏆 5. Mixed Test"
    )

    Row(
        modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()).padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        filters.forEach { (filter, label) ->
            val isSelected = selectedFilter == filter
            FilterChip(
                selected = isSelected,
                onClick = { onFilterSelected(filter) },
                label = {
                    Text(
                        text = label,
                        fontSize = 12.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                    )
                },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = PrimaryBlue,
                    selectedLabelColor = Color.White,
                    containerColor = SurfaceLight,
                    labelColor = TextPrimary
                ),
                border = FilterChipDefaults.filterChipBorder(
                    enabled = true,
                    selected = isSelected,
                    borderColor = if (isSelected) PrimaryBlue else Color(0xFFE2E8F0)
                ),
                modifier = Modifier.testTag("filter_chip_part_c_${filter.name.lowercase()}")
            )
        }
    }
}

// ══════════════════════════════════════════════════════════════════════════
// SECTION 1: FILL IN THE BLANKS
// ══════════════════════════════════════════════════════════════════════════
@Composable
private fun PrepositionsFillInTheBlanksSection(isHinglish: Boolean) {
    val items = PrepositionsPracticeData.fillInTheBlanks
    val selectedAnswers = remember { mutableStateMapOf<String, String>() }

    Column(modifier = Modifier.padding(horizontal = 16.dp)) {
        PracticeSectionHeader(
            title = if (isHinglish) "1. rikt sthan bhren (Fill in the Blanks)" else if (isOdia) OdiaTranslations.getBilingualOdia("1. Fill-in-the-Blanks Exercises", "1. rikt sthan bhren (Fill in the Blanks)") else "1. Fill-in-the-Blanks Exercises",
            subtitle = if (isHinglish) "diye gaye vikalpon mein se sabse sahi Preposition chunen" else if (isOdia) OdiaTranslations.getBilingualOdia("Choose the most accurate preposition for each everyday sentence", "diye gaye vikalpon mein se sabse sahi Preposition chunen") else "Choose the most accurate preposition for each everyday sentence",
            icon = Icons.Default.Edit,
            badgeColor = PrimaryBlue
        )

        Spacer(modifier = Modifier.height(12.dp))

        items.forEachIndexed { index, item ->
            FillInTheBlankCard(
                index = index + 1,
                item = item,
                selectedOption = selectedAnswers[item.id],
                onOptionSelected = { option -> selectedAnswers[item.id] = option },
                onReset = { selectedAnswers.remove(item.id) },
                isHinglish = isHinglish
            )
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
private fun FillInTheBlankCard(
    index: Int,
    item: PrepositionFillBlankItem,
    selectedOption: String?,
    onOptionSelected: (String) -> Unit,
    onReset: () -> Unit,
    isHinglish: Boolean
) {
    val isAnswered = selectedOption!= null
    val isCorrect = selectedOption == item.correctOption

    Card(
        modifier = Modifier.fillMaxWidth().animateContentSize().testTag("fib_card_${item.id}"),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceLight),
        border = BorderStroke(
            1.dp,
            when {!isAnswered -> Color(0xFFE2E8F0)
                isCorrect -> SuccessGreen.copy(alpha = 0.7f)
                else -> ErrorRed.copy(alpha = 0.5f)
            }
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Box(
                        modifier = Modifier.size(24.dp).clip(CircleShape).background(PrimaryContainer),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "$index",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = PrimaryBlueDark
                        )
                    }
                    Text(
                        text = item.categoryTag,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium,
                        color = TextMuted
                    )
                }

                if (isAnswered) {
                    Text(
                        text = if (isHinglish) "punah pryas (Reset)" else if (isOdia) OdiaTranslations.getBilingualOdia("Reset", "punah pryas (Reset)") else "Reset",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = PrimaryBlueLight,
                        modifier = Modifier.clickable { onReset() }.padding(4.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Display sentence with blank or with user choice
            val displayText = if (isAnswered) {
                item.sentenceWithBlank.replace("___", "[$selectedOption]")
            } else {
                item.sentenceWithBlank
            }

            Text(
                text = displayText,
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold,
                color = TextPrimary,
                lineHeight = 22.sp
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = if (isHinglish) item.sentenceHindi else if (isOdia) OdiaTranslations.getTranslation(item.sentenceWithBlank, item.sentenceHindi) else "",
                fontSize = 12.sp,
                color = TextSecondary,
                lineHeight = 17.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Options Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item.options.forEach { option ->
                    val isThisSelected = selectedOption == option
                    val optionColor = when {!isAnswered -> PrimaryContainer.copy(alpha = 0.5f)
                        isThisSelected && isCorrect -> SuccessContainer
                        isThisSelected &&!isCorrect -> ErrorContainer
                        option == item.correctOption -> SuccessContainer.copy(alpha = 0.5f)
                        else -> PrimaryContainer.copy(alpha = 0.2f)
                    }
                    val textColor = when {!isAnswered -> PrimaryBlueDark
                        isThisSelected && isCorrect -> OnSuccessContainer
                        isThisSelected &&!isCorrect -> OnErrorContainer
                        option == item.correctOption -> OnSuccessContainer
                        else -> TextMuted
                    }

                    Box(
                        modifier = Modifier.weight(1f).clip(RoundedCornerShape(8.dp)).background(optionColor).clickable(enabled =!isAnswered) { onOptionSelected(option) }.padding(vertical = 10.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = option,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = textColor
                        )
                    }
                }
            }

            // Explanation box on answer
            AnimatedVisibility(
                visible = isAnswered,
                enter = fadeIn(),
                exit = fadeOut()
            ) {
                Column(modifier = Modifier.padding(top = 12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(if (isCorrect) SuccessContainer.copy(alpha = 0.6f) else AccentAmberContainer.copy(alpha = 0.6f)).padding(10.dp),
                        verticalAlignment = Alignment.Top,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = if (isCorrect) Icons.Default.CheckCircle else Icons.Default.Lightbulb,
                            contentDescription = "Feedback",
                            tint = if (isCorrect) OnSuccessContainer else AccentAmberDark,
                            modifier = Modifier.size(18.dp)
                        )

                        Column {
                            Text(
                                text = if (isCorrect) (if (isHinglish) "bilkul sahi! (Correct)" else if (isOdia) OdiaTranslations.getBilingualOdia("Correct!", "bilkul sahi! (Correct)") else "Correct!") else (if (isHinglish) "sahi uttar: '${item.correctOption}'" else if (isOdia) OdiaTranslations.getBilingualOdia("Correct Answer: '${item.correctOption}'", "sahi uttar: '${item.correctOption}'") else "Correct Answer: '${item.correctOption}'"),
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isCorrect) OnSuccessContainer else AccentAmberDark
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = if (isHinglish) item.explanationHi else if (isOdia) OdiaTranslations.getBilingualOdia(item.explanationEn, item.explanationHi) else item.explanationEn,
                                fontSize = 12.sp,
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

// ══════════════════════════════════════════════════════════════════════════
// SECTION 2: CHOOSE THE NATURAL PREPOSITION
// ══════════════════════════════════════════════════════════════════════════
@Composable
private fun PrepositionsChooseNaturalSection(isHinglish: Boolean) {
    val items = PrepositionsPracticeData.naturalPrepositionChoices
    val selectedAnswers = remember { mutableStateMapOf<String, String>() }

    Column(modifier = Modifier.padding(horizontal = 16.dp)) {
        PracticeSectionHeader(
            title = if (isHinglish) "2. svabhavik Preposition chunen (Choose Natural Preposition)" else if (isOdia) OdiaTranslations.getBilingualOdia("2. Choose the Natural Preposition", "2. svabhavik Preposition chunen (Choose Natural Preposition)") else "2. Choose the Natural Preposition",
            subtitle = if (isHinglish) "English mein batcheet ke dauran kaun sa vikalp svabhavik (natural) lagta hai?" else if (isOdia) OdiaTranslations.getBilingualOdia("Mastering tricky rival pairings (in/on, by/with, until/by, to/for)", "English mein batcheet ke dauran kaun sa vikalp svabhavik (natural) lagta hai?") else "Mastering tricky rival pairings (in/on, by/with, until/by, to/for)",
            icon = Icons.Default.AutoAwesome,
            badgeColor = DeclarativeColor
        )

        Spacer(modifier = Modifier.height(12.dp))

        items.forEachIndexed { index, item ->
            ChooseNaturalCard(
                index = index + 1,
                item = item,
                selectedOption = selectedAnswers[item.id],
                onOptionSelected = { option -> selectedAnswers[item.id] = option },
                onReset = { selectedAnswers.remove(item.id) },
                isHinglish = isHinglish
            )
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
private fun ChooseNaturalCard(
    index: Int,
    item: ChooseNaturalItem,
    selectedOption: String?,
    onOptionSelected: (String) -> Unit,
    onReset: () -> Unit,
    isHinglish: Boolean
) {
    val isAnswered = selectedOption!= null
    val isCorrect = selectedOption == item.correctOption

    Card(
        modifier = Modifier.fillMaxWidth().animateContentSize().testTag("natural_card_${item.id}"),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceLight),
        border = BorderStroke(
            1.dp,
            when {!isAnswered -> Color(0xFFE2E8F0)
                isCorrect -> SuccessGreen.copy(alpha = 0.7f)
                else -> AccentAmber.copy(alpha = 0.7f)
            }
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(DeclarativeBg).padding(horizontal = 8.dp, vertical = 3.dp)
                ) {
                    Text(
                        text = item.categoryTag,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = DeclarativeColor
                    )
                }

                if (isAnswered) {
                    Text(
                        text = if (isHinglish) "badlen (Reset)" else if (isOdia) OdiaTranslations.getBilingualOdia("Reset", "badlen (Reset)") else "Reset",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = PrimaryBlueLight,
                        modifier = Modifier.clickable { onReset() }.padding(4.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = if (isAnswered) item.sentenceWithBlank.replace("___", "[$selectedOption]") else item.sentenceWithBlank,
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold,
                color = TextPrimary,
                lineHeight = 22.sp
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = if (isHinglish) item.sentenceHindi else if (isOdia) OdiaTranslations.getTranslation(item.sentenceWithBlank, item.sentenceHindi) else "",
                fontSize = 12.sp,
                color = TextSecondary,
                lineHeight = 17.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Option Pills
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item.options.forEach { option ->
                    val isThisSelected = selectedOption == option
                    val bg = when {!isAnswered -> DeclarativeBg.copy(alpha = 0.6f)
                        isThisSelected && isCorrect -> SuccessContainer
                        isThisSelected &&!isCorrect -> ErrorContainer
                        option == item.correctOption -> SuccessContainer.copy(alpha = 0.6f)
                        else -> Color(0xFFF1F5F9)
                    }

                    val textCol = when {!isAnswered -> DeclarativeColor
                        isThisSelected && isCorrect -> OnSuccessContainer
                        isThisSelected &&!isCorrect -> OnErrorContainer
                        option == item.correctOption -> OnSuccessContainer
                        else -> TextMuted
                    }

                    Box(
                        modifier = Modifier.weight(1f).clip(RoundedCornerShape(8.dp)).background(bg).clickable(enabled =!isAnswered) { onOptionSelected(option) }.padding(vertical = 10.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = option,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = textCol
                        )
                    }
                }
            }

            // Explanation
            AnimatedVisibility(
                visible = isAnswered,
                enter = fadeIn(),
                exit = fadeOut()
            ) {
                Column(modifier = Modifier.padding(top = 12.dp)) {
                    Column(
                        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(if (isCorrect) SuccessContainer.copy(alpha = 0.6f) else AccentAmberContainer.copy(alpha = 0.6f)).padding(10.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.School,
                                contentDescription = "Why Natural",
                                tint = if (isCorrect) OnSuccessContainer else AccentAmberDark,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = if (isHinglish) "svabhavik pryog ka niyam (Natural Usage Rule):" else if (isOdia) OdiaTranslations.getBilingualOdia("Native Speaking Tip:", "svabhavik pryog ka niyam (Natural Usage Rule):") else "Native Speaking Tip:",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isCorrect) OnSuccessContainer else AccentAmberDark
                            )
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = if (isHinglish) item.whyNaturalHi else if (isOdia) OdiaTranslations.getBilingualOdia(item.whyNaturalEn, item.whyNaturalHi) else item.whyNaturalEn,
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

// ══════════════════════════════════════════════════════════════════════════
// SECTION 3: ERROR CORRECTION (Spot & Fix)
// ══════════════════════════════════════════════════════════════════════════
@Composable
private fun PrepositionsErrorCorrectionSection(isHinglish: Boolean) {
    val items = PrepositionsPracticeData.errorCorrections
    val revealedStates = remember { mutableStateMapOf<String, Boolean>() }

    Column(modifier = Modifier.padding(horizontal = 16.dp)) {
        PracticeSectionHeader(
            title = if (isHinglish) "3. galtiyan pahchanen v sudharen (Spot & Fix Errors)" else if (isOdia) OdiaTranslations.getBilingualOdia("3. Common Error Correction", "3. galtiyan pahchanen v sudharen (Spot & Fix Errors)") else "3. Common Error Correction",
            subtitle = if (isHinglish) "aksar bolee jaane valee galtiyon ko sahi roop mein badalne ka abhyas" else if (isOdia) OdiaTranslations.getBilingualOdia("Fix high-frequency preposition mistakes like 'good in English' ➔ 'good at English'", "aksar bolee jaane valee galtiyon ko sahi roop mein badalne ka abhyas") else "Fix high-frequency preposition mistakes like 'good in English' ➔ 'good at English'",
            icon = Icons.Default.Spellcheck,
            badgeColor = ErrorRed
        )

        Spacer(modifier = Modifier.height(12.dp))

        items.forEachIndexed { index, item ->
            val isRevealed = revealedStates[item.id] == true
            ErrorCorrectionCard(
                index = index + 1,
                item = item,
                isRevealed = isRevealed,
                onToggleReveal = { revealedStates[item.id] =!isRevealed },
                isHinglish = isHinglish
            )
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
private fun ErrorCorrectionCard(
    index: Int,
    item: PrepositionErrorCorrectionItem,
    isRevealed: Boolean,
    onToggleReveal: () -> Unit,
    isHinglish: Boolean
) {
    Card(
        modifier = Modifier.fillMaxWidth().animateContentSize().testTag("error_card_${item.id}"),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceLight),
        border = BorderStroke(1.dp, if (isRevealed) SuccessGreen.copy(alpha = 0.5f) else Color(0xFFE2E8F0)),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(ErrorContainer).padding(horizontal = 8.dp, vertical = 3.dp)
                ) {
                    Text(
                        text = item.ruleTag,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = OnErrorContainer
                    )
                }

                Text(
                    text = if (isHinglish) "vaky #$index" else if (isOdia) OdiaTranslations.getBilingualOdia("Sentence #$index", "vaky #$index") else "Sentence #$index",
                    fontSize = 11.sp,
                    color = TextMuted
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Incorrect Sentence Display
            Row(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(ErrorContainer.copy(alpha = 0.4f)).padding(10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = "Incorrect",
                    tint = OnErrorContainer,
                    modifier = Modifier.size(18.dp)
                )
                Column {
                    Text(
                        text = if (isHinglish) "❌ galat vaky (Common Mistake):" else if (isOdia) OdiaTranslations.getBilingualOdia("❌ Common Spoken Error:", "❌ galat vaky (Common Mistake):") else "❌ Common Spoken Error:",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = OnErrorContainer
                    )
                    Text(
                        text = item.wrongSentence,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = OnErrorContainer,
                        lineHeight = 19.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = if (isHinglish) "arth: " + item.hindiMeaning else if (isOdia) "ଅର୍ଥ: " + OdiaTranslations.getBilingualOdia("", item.hindiMeaning) else "",
                fontSize = 12.sp,
                color = TextSecondary
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Reveal button
            OutlinedButton(
                onClick = onToggleReveal,
                modifier = Modifier.fillMaxWidth().testTag("reveal_btn_${item.id}"),
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = if (isRevealed) OnSuccessContainer else PrimaryBlue
                ),
                border = BorderStroke(1.dp, if (isRevealed) SuccessGreen else PrimaryBlue)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = if (isRevealed) Icons.Default.CheckCircle else Icons.Default.Lightbulb,
                        contentDescription = "Toggle",
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = if (isRevealed)
                            (if (isHinglish) "sudhar v niyam chhipaen" else if (isOdia) OdiaTranslations.getBilingualOdia("Hide Correction", "sudhar v niyam chhipaen") else "Hide Correction")
                        else
                            (if (isHinglish) "💡 sahi roop v niyam dekhen (Reveal Fix)" else if (isOdia) OdiaTranslations.getBilingualOdia("💡 Reveal Fix & Rule", "💡 sahi roop v niyam dekhen (Reveal Fix)") else "💡 Reveal Fix & Rule"),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            // Correction & Explanation Box
            AnimatedVisibility(
                visible = isRevealed,
                enter = fadeIn(),
                exit = fadeOut()
            ) {
                Column(modifier = Modifier.padding(top = 10.dp)) {
                    // Correct sentence box
                    Row(
                        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(SuccessContainer).padding(10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.CheckCircle,
                            contentDescription = "Correct",
                            tint = OnSuccessContainer,
                            modifier = Modifier.size(20.dp)
                        )
                        Column {
                            Text(
                                text = if (isHinglish) "✅ sahi vaky (Correct English):" else if (isOdia) OdiaTranslations.getBilingualOdia("✅ Correct English:", "✅ sahi vaky (Correct English):") else "✅ Correct English:",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = OnSuccessContainer
                            )
                            Text(
                                text = item.correctSentence,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = OnSuccessContainer,
                                lineHeight = 19.sp
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // Reason card
                    Column(
                        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(PrimaryContainer.copy(alpha = 0.5f)).padding(10.dp)
                    ) {
                        Text(
                            text = if (isHinglish) "kyon galat hai aur kya yad rakhein:" else if (isOdia) OdiaTranslations.getBilingualOdia("Why it happens & How to fix:", "kyon galat hai aur kya yad rakhein:") else "Why it happens & How to fix:",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = PrimaryBlueDark
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = if (isHinglish) item.reasonHi else if (isOdia) OdiaTranslations.getBilingualOdia(item.reasonEn, item.reasonHi) else item.reasonEn,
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

// ══════════════════════════════════════════════════════════════════════════
// SECTION 4: MINI CONVERSATIONS
// ══════════════════════════════════════════════════════════════════════════
@Composable
private fun PrepositionsMiniConversationsSection(isHinglish: Boolean) {
    val items = PrepositionsPracticeData.miniConversations
    val selectedAnswers = remember { mutableStateMapOf<String, String>() }

    Column(modifier = Modifier.padding(horizontal = 16.dp)) {
        PracticeSectionHeader(
            title = if (isHinglish) "4. batcheet mein sahi Preposition bolen (Mini Conversations)" else if (isOdia) OdiaTranslations.getBilingualOdia("4. Spoken Mini Conversations", "4. batcheet mein sahi Preposition bolen (Mini Conversations)") else "4. Spoken Mini Conversations",
            subtitle = if (isHinglish) "vastvik sanvad mein doosra vyakti kya Preposition bolega?" else if (isOdia) OdiaTranslations.getBilingualOdia("Complete the conversational responses with natural spoken prepositions", "vastvik sanvad mein doosra vyakti kya Preposition bolega?") else "Complete the conversational responses with natural spoken prepositions",
            icon = Icons.Default.Chat,
            badgeColor = AccentAmberDark
        )

        Spacer(modifier = Modifier.height(12.dp))

        items.forEachIndexed { index, item ->
            MiniConversationCard(
                index = index + 1,
                item = item,
                selectedOption = selectedAnswers[item.id],
                onOptionSelected = { option -> selectedAnswers[item.id] = option },
                onReset = { selectedAnswers.remove(item.id) },
                isHinglish = isHinglish
            )
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
private fun MiniConversationCard(
    index: Int,
    item: PrepositionMiniConversationItem,
    selectedOption: String?,
    onOptionSelected: (String) -> Unit,
    onReset: () -> Unit,
    isHinglish: Boolean
) {
    val isAnswered = selectedOption!= null
    val isCorrect = selectedOption == item.correctOption

    Card(
        modifier = Modifier.fillMaxWidth().animateContentSize().testTag("conv_card_${item.id}"),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceLight),
        border = BorderStroke(
            1.dp,
            when {!isAnswered -> Color(0xFFE2E8F0)
                isCorrect -> SuccessGreen.copy(alpha = 0.6f)
                else -> AccentAmber.copy(alpha = 0.6f)
            }
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            // Dialogue Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Box(
                        modifier = Modifier.size(22.dp).clip(CircleShape).background(AccentAmberContainer),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "$index",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = AccentAmberDark
                        )
                    }
                    Text(
                        text = if (isHinglish) item.titleHi else if (isOdia) OdiaTranslations.getBilingualOdia(item.titleEn, item.titleHi) else item.titleEn,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                }

                if (isAnswered) {
                    Text(
                        text = if (isHinglish) "reeset (Reset)" else if (isOdia) OdiaTranslations.getBilingualOdia("Reset", "reeset (Reset)") else "Reset",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = PrimaryBlueLight,
                        modifier = Modifier.clickable { onReset() }.padding(4.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "📍 " + item.situation,
                fontSize = 11.sp,
                color = TextMuted
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Speaker A bubble
            Column(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(PrimaryContainer.copy(alpha = 0.4f)).padding(10.dp)
            ) {
                Text(
                    text = "${item.speakerA}:",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryBlueDark
                )
                Text(
                    text = "\"${item.speakerAText}\"",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium,
                    color = TextPrimary
                )
                Text(
                    text = if (isHinglish) item.speakerATextHi else if (isOdia) OdiaTranslations.getTranslation(item.speakerAText, item.speakerATextHi) else "",
                    fontSize = 11.sp,
                    color = TextSecondary
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Speaker B bubble (with blank or user answer)
            Column(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(
                        when {!isAnswered -> AccentAmberContainer.copy(alpha = 0.35f)
                            isCorrect -> SuccessContainer.copy(alpha = 0.5f)
                            else -> ErrorContainer.copy(alpha = 0.4f)
                        }
                    ).padding(10.dp)
            ) {
                Text(
                    text = "${item.speakerB}:",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (isAnswered && isCorrect) OnSuccessContainer else AccentAmberDark
                )
                val speakerBDisplay = if (isAnswered) {
                    item.speakerBWithBlank.replace("___", "[$selectedOption]")
                } else {
                    item.speakerBWithBlank
                }
                Text(
                    text = "\"$speakerBDisplay\"",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = TextPrimary
                )
                Text(
                    text = if (isHinglish) item.speakerBTextHi else if (isOdia) OdiaTranslations.getTranslation(item.speakerBWithBlank, item.speakerBTextHi) else "",
                    fontSize = 11.sp,
                    color = TextSecondary
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Options Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item.options.forEach { option ->
                    val isThisSelected = selectedOption == option
                    val optBg = when {!isAnswered -> Color(0xFFF1F5F9)
                        isThisSelected && isCorrect -> SuccessContainer
                        isThisSelected &&!isCorrect -> ErrorContainer
                        option == item.correctOption -> SuccessContainer.copy(alpha = 0.5f)
                        else -> Color(0xFFF1F5F9)
                    }
                    val optColor = when {!isAnswered -> TextPrimary
                        isThisSelected && isCorrect -> OnSuccessContainer
                        isThisSelected &&!isCorrect -> OnErrorContainer
                        option == item.correctOption -> OnSuccessContainer
                        else -> TextMuted
                    }

                    Box(
                        modifier = Modifier.weight(1f).clip(RoundedCornerShape(8.dp)).background(optBg).clickable(enabled =!isAnswered) { onOptionSelected(option) }.padding(vertical = 10.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = option,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = optColor
                        )
                    }
                }
            }

            // Speaking tip explanation
            AnimatedVisibility(
                visible = isAnswered,
                enter = fadeIn(),
                exit = fadeOut()
            ) {
                Column(modifier = Modifier.padding(top = 10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(if (isCorrect) SuccessContainer.copy(alpha = 0.6f) else AccentAmberContainer.copy(alpha = 0.6f)).padding(10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.ThumbUp,
                            contentDescription = "Spoken Tip",
                            tint = if (isCorrect) OnSuccessContainer else AccentAmberDark,
                            modifier = Modifier.size(16.dp)
                        )
                        Column {
                            Text(
                                text = if (isHinglish) "🗣️ bolchal ka mukhy niyam:" else if (isOdia) OdiaTranslations.getBilingualOdia("🗣️ Spoken Fluency Tip:", "🗣️ bolchal ka mukhy niyam:") else "🗣️ Spoken Fluency Tip:",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isCorrect) OnSuccessContainer else AccentAmberDark
                            )
                            Text(
                                text = if (isHinglish) item.speakingTipHi else if (isOdia) OdiaTranslations.getBilingualOdia(item.speakingTipEn, item.speakingTipHi) else item.speakingTipEn,
                                fontSize = 12.sp,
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

// ══════════════════════════════════════════════════════════════════════════
// SECTION 5: 10-QUESTION MIXED REVIEW TEST
// ══════════════════════════════════════════════════════════════════════════
@Composable
private fun PrepositionsMixedReviewSection(isHinglish: Boolean) {
    val questions = PrepositionsPracticeData.mixedReviewQuestions
    val userAnswers = remember { mutableStateMapOf<String, String>() }

    val answeredCount = userAnswers.size
    val totalCount = questions.size
    val correctCount = userAnswers.count { (id, answer) ->
        val q = questions.find { it.id == id }
        q!= null && q.correctOption == answer
    }
    val isCompleted = answeredCount == totalCount

    Column(modifier = Modifier.padding(horizontal = 16.dp)) {
        PracticeSectionHeader(
            title = if (isHinglish) "5. 10-prashnon ka mishrit test (10-Question Mixed Review)" else if (isOdia) OdiaTranslations.getBilingualOdia("5. 10-Question Mixed Review Test", "5. 10-prashnon ka mishrit test (10-Question Mixed Review)") else "5. 10-Question Mixed Review Test",
            subtitle = if (isHinglish) "in, on, at, to, for, into, by, until aur of ka samagr riveejan" else if (isOdia) OdiaTranslations.getBilingualOdia("Comprehensive test covering in, on, at, to, for, into, by, until, of in everyday use", "in, on, at, to, for, into, by, until aur of ka samagr riveejan") else "Comprehensive test covering in, on, at, to, for, into, by, until, of in everyday use",
            icon = Icons.Default.Star,
            badgeColor = SuccessGreen
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Progress & Score Dashboard Card
        Card(
            modifier = Modifier.fillMaxWidth().testTag("review_score_card"),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = PrimaryBlueDark),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = if (isHinglish) "test pragti (Progress)" else if (isOdia) OdiaTranslations.getBilingualOdia("Test Progress", "test pragti (Progress)") else "Test Progress",
                            fontSize = 12.sp,
                            color = Color.White.copy(alpha = 0.8f)
                        )
                        Text(
                            text = "$answeredCount / $totalCount hal kiye",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }

                    Column(horizontalAlignment = Alignment.End) {
                        Text(
                            text = if (isHinglish) "skor (Score)" else if (isOdia) OdiaTranslations.getBilingualOdia("Current Score", "skor (Score)") else "Current Score",
                            fontSize = 12.sp,
                            color = Color.White.copy(alpha = 0.8f)
                        )
                        Text(
                            text = "$correctCount / $answeredCount",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = AccentAmber
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                LinearProgressIndicator(
                    progress = { if (totalCount > 0) answeredCount.toFloat() / totalCount else 0f },
                    modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(4.dp)),
                    color = AccentAmber,
                    trackColor = Color.White.copy(alpha = 0.2f),
                )

                if (answeredCount > 0) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End
                    ) {
                        Text(
                            text = if (isHinglish) "🔄 poora test reeset karein" else if (isOdia) OdiaTranslations.getBilingualOdia("🔄 Reset All Questions", "🔄 poora test reeset karein") else "🔄 Reset All Questions",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color.White.copy(alpha = 0.9f),
                            modifier = Modifier.clickable { userAnswers.clear() }.padding(vertical = 4.dp)
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Questions List
        questions.forEachIndexed { index, question ->
            MixedReviewQuestionCard(
                index = index + 1,
                question = question,
                selectedOption = userAnswers[question.id],
                onOptionSelected = { option -> userAnswers[question.id] = option },
                isHinglish = isHinglish
            )
            Spacer(modifier = Modifier.height(12.dp))
        }

        // Final Congratulations Card if completed
        if (isCompleted) {
            Spacer(modifier = Modifier.height(8.dp))
            Card(
                modifier = Modifier.fillMaxWidth().testTag("completion_card"),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = SuccessContainer),
                border = BorderStroke(1.5.dp, SuccessGreen)
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = Icons.Default.CheckCircle,
                        contentDescription = "Completed",
                        tint = OnSuccessContainer,
                        modifier = Modifier.size(42.dp)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = if (correctCount >= 8)
                            (if (isHinglish) "shandar! aapne $correctCount/10 skor kiya 🎉" else if (isOdia) OdiaTranslations.getBilingualOdia("Outstanding! You scored $correctCount/10 🎉", "shandar! aapne $correctCount/10 skor kiya 🎉") else "Outstanding! You scored $correctCount/10 🎉")
                        else
                            (if (isHinglish) "achha pryas! skor: $correctCount/10 👍" else if (isOdia) OdiaTranslations.getBilingualOdia("Great effort! Score: $correctCount/10 👍", "achha pryas! skor: $correctCount/10 👍") else "Great effort! Score: $correctCount/10 👍"),
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold,
                        color = OnSuccessContainer,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = if (isHinglish) "aapne Prepositions ke Sabhi mukhy niymon (in, on, at, to, for, into, by, of) ka abhyas saphaltapoorvak poora kar liya hai." else if (isOdia) OdiaTranslations.getBilingualOdia("You have successfully completed the comprehensive practice of essential English prepositions for everyday communication.", "aapne Prepositions ke Sabhi mukhy niymon (in, on, at, to, for, into, by, of) ka abhyas saphaltapoorvak poora kar liya hai.") else "You have successfully completed the comprehensive practice of essential English prepositions for everyday communication.",
                        fontSize = 12.sp,
                        color = TextPrimary,
                        textAlign = TextAlign.Center,
                        lineHeight = 17.sp
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Button(
                        onClick = { userAnswers.clear() },
                        colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(imageVector = Icons.Default.Refresh, contentDescription = "Retry")
                            Text(text = if (isHinglish) "dobara test den (Retake Test)" else if (isOdia) OdiaTranslations.getBilingualOdia("Retake Test", "dobara test den (Retake Test)") else "Retake Test")
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun MixedReviewQuestionCard(
    index: Int,
    question: PrepositionMixedReviewQuestion,
    selectedOption: String?,
    onOptionSelected: (String) -> Unit,
    isHinglish: Boolean
) {
    val isAnswered = selectedOption!= null
    val isCorrect = selectedOption == question.correctOption

    Card(
        modifier = Modifier.fillMaxWidth().animateContentSize().testTag("rev_card_${question.id}"),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceLight),
        border = BorderStroke(
            1.dp,
            when {!isAnswered -> Color(0xFFE2E8F0)
                isCorrect -> SuccessGreen.copy(alpha = 0.6f)
                else -> ErrorRed.copy(alpha = 0.5f)
            }
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(PrimaryContainer.copy(alpha = 0.6f)).padding(horizontal = 8.dp, vertical = 3.dp)
                ) {
                    Text(
                        text = question.ruleCovered,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryBlueDark
                    )
                }

                if (isAnswered) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = if (isCorrect) Icons.Default.CheckCircle else Icons.Default.Close,
                            contentDescription = if (isCorrect) "Correct" else "Wrong",
                            tint = if (isCorrect) SuccessGreen else ErrorRed,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = if (isCorrect) (if (isHinglish) "sahi" else if (isOdia) OdiaTranslations.getBilingualOdia("Correct", "sahi") else "Correct") else (if (isHinglish) "galat" else if (isOdia) OdiaTranslations.getBilingualOdia("Incorrect", "galat") else "Incorrect"),
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (isCorrect) SuccessGreen else ErrorRed
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = question.questionEn,
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                color = TextPrimary,
                lineHeight = 20.sp
            )

            Spacer(modifier = Modifier.height(3.dp))

            Text(
                text = if (isHinglish) question.questionHi else if (isOdia) OdiaTranslations.getTranslation(question.questionEn, question.questionHi) else "",
                fontSize = 12.sp,
                color = TextSecondary,
                lineHeight = 17.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Options 2x2 grid / row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                question.options.forEach { option ->
                    val isThisSelected = selectedOption == option
                    val bg = when {!isAnswered -> PrimaryContainer.copy(alpha = 0.35f)
                        isThisSelected && isCorrect -> SuccessContainer
                        isThisSelected &&!isCorrect -> ErrorContainer
                        option == question.correctOption -> SuccessContainer.copy(alpha = 0.5f)
                        else -> Color(0xFFF1F5F9)
                    }
                    val textCol = when {!isAnswered -> PrimaryBlueDark
                        isThisSelected && isCorrect -> OnSuccessContainer
                        isThisSelected &&!isCorrect -> OnErrorContainer
                        option == question.correctOption -> OnSuccessContainer
                        else -> TextMuted
                    }

                    Box(
                        modifier = Modifier.weight(1f).clip(RoundedCornerShape(8.dp)).background(bg).clickable(enabled =!isAnswered) { onOptionSelected(option) }.padding(vertical = 10.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = option,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = textCol
                        )
                    }
                }
            }

            // Explanation
            AnimatedVisibility(
                visible = isAnswered,
                enter = fadeIn(),
                exit = fadeOut()
            ) {
                Column(modifier = Modifier.padding(top = 10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(if (isCorrect) SuccessContainer.copy(alpha = 0.5f) else AccentAmberContainer.copy(alpha = 0.5f)).padding(10.dp),
                        verticalAlignment = Alignment.Top,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Lightbulb,
                            contentDescription = "Explanation",
                            tint = if (isCorrect) OnSuccessContainer else AccentAmberDark,
                            modifier = Modifier.size(16.dp)
                        )
                        Column {
                            Text(
                                text = if (isCorrect)
                                    (if (isHinglish) "spashteekaran (Explanation):" else if (isOdia) OdiaTranslations.getBilingualOdia("Explanation:", "spashteekaran (Explanation):") else "Explanation:")
                                else
                                    (if (isHinglish) "sahi uttar '${question.correctOption}' kyon hai:" else if (isOdia) OdiaTranslations.getBilingualOdia("Why '${question.correctOption}' is correct:", "sahi uttar '${question.correctOption}' kyon hai:") else "Why '${question.correctOption}' is correct:"),
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isCorrect) OnSuccessContainer else AccentAmberDark
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = if (isHinglish) question.explanationHi else if (isOdia) OdiaTranslations.getBilingualOdia(question.explanationEn, question.explanationHi) else question.explanationEn,
                                fontSize = 12.sp,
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

// ══════════════════════════════════════════════════════════════════════════
// SHARED PRACTICE SECTION HEADER
// ══════════════════════════════════════════════════════════════════════════
@Composable
private fun PracticeSectionHeader(
    title: String,
    subtitle: String,
    icon: ImageVector,
    badgeColor: Color
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceLight),
        border = BorderStroke(1.dp, Color(0xFFE2E8F0))
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Box(
                modifier = Modifier.size(34.dp).clip(CircleShape).background(badgeColor),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(18.dp)
                )
            }

            Column {
                Text(
                    text = title,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
                Text(
                    text = subtitle,
                    fontSize = 11.sp,
                    color = TextSecondary,
                    lineHeight = 15.sp
                )
            }
        }
    }
}
