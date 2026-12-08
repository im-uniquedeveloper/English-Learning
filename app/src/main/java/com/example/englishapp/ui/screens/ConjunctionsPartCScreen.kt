package com.example.englishapp.ui.screens

import com.example.englishapp.data.isOdia

import com.example.englishapp.data.OdiaTranslations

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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CompareArrows
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Link
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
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
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.englishapp.data.ChooseConjunctionExercise
import com.example.englishapp.data.ConjunctionMistakeItem
import com.example.englishapp.data.ConjunctionsPracticeData
import com.example.englishapp.data.ConversationCompletionExercise
import com.example.englishapp.data.FillInTheBlankExercise
import com.example.englishapp.data.LanguageMode
import com.example.englishapp.data.SentenceJoiningExercise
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
import com.example.englishapp.ui.theme.PrimaryContainer
import com.example.englishapp.ui.theme.SuccessContainer
import com.example.englishapp.ui.theme.SuccessGreen
import com.example.englishapp.ui.theme.SurfaceLight
import com.example.englishapp.ui.theme.TextMuted
import com.example.englishapp.ui.theme.TextPrimary
import com.example.englishapp.ui.theme.TextSecondary

enum class PartCSection {
    ALL,
    JOINING,
    CHOOSING,
    FILL_BLANKS,
    DIALOGUES,
    ERRORS,
    QUIZ
}

@Composable
fun ConjunctionsPartCScreen(
    currentLanguageMode: LanguageMode,
    modifier: Modifier = Modifier
) {
    val isHinglish = currentLanguageMode == LanguageMode.HINGLISH
    val isOdia = currentLanguageMode == LanguageMode.ODIA
    var activeSection by remember { mutableStateOf(PartCSection.ALL) }

    Column(
        modifier = modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Hero Header Banner
        Card(
            modifier = Modifier.fillMaxWidth().testTag("part_c_hero_card"),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = PrimaryBlueDark),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Box(
                        modifier = Modifier.size(40.dp).clip(CircleShape).background(Color.White.copy(alpha = 0.2f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Quiz,
                            contentDescription = "Practice & Mastery",
                            tint = Color.White,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                    Column {
                        Text(
                            text = if (isHinglish) "Part C: Practice & Speaking Mastery" else if (isOdia) OdiaTranslations.getBilingualOdia("Part C: Practice & Speaking Mastery", "Part C: Practice & Speaking Mastery") else "Part C: Practice & Speaking Mastery",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Text(
                            text = if (isHinglish) "abhyas: vaky jodna, rikt sthan, truti sudhar aur 10-prashnon ki smeeksha" else if (isOdia) OdiaTranslations.getBilingualOdia("Sentence Joining, MCQs, Fill-in-Blanks, Error Fixes & Review Quiz", "abhyas: vaky jodna, rikt sthan, truti sudhar aur 10-prashnon ki smeeksha") else "Sentence Joining, MCQs, Fill-in-Blanks, Error Fixes & Review Quiz",
                            fontSize = 12.sp,
                            color = Color.White.copy(alpha = 0.85f)
                        )
                    }
                }

                Text(
                    text = if (isHinglish) "niymon ko samajhne ke baad ab Unhein Khud aazmaie. 6 alag-alag stron ke intraiktiv abhyason se Apni samajh pakkee karein." else if (isOdia) OdiaTranslations.getBilingualOdia("Put your conjunction knowledge into practice through 6 targeted interactive workouts ranging from sentence combining to a 10-question final test.", "niymon ko samajhne ke baad ab Unhein Khud aazmaie. 6 alag-alag stron ke intraiktiv abhyason se Apni samajh pakkee karein.") else "Put your conjunction knowledge into practice through 6 targeted interactive workouts ranging from sentence combining to a 10-question final test.",
                    fontSize = 13.sp,
                    color = Color.White.copy(alpha = 0.92f),
                    lineHeight = 18.sp
                )
            }
        }

        // Section Filter Chips
        Row(
            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            SectionFilterChip(
                label = if (isHinglish) "Sabhi abhyas (All)" else if (isOdia) OdiaTranslations.getBilingualOdia("All Exercises", "Sabhi abhyas (All)") else "All Exercises",
                icon = Icons.Default.AutoAwesome,
                selected = activeSection == PartCSection.ALL,
                onClick = { activeSection = PartCSection.ALL }
            )
            SectionFilterChip(
                label = if (isHinglish) "1. vaky joden" else if (isOdia) OdiaTranslations.getBilingualOdia("1. Join Sentences", "1. vaky joden") else "1. Join Sentences",
                icon = Icons.Default.Link,
                selected = activeSection == PartCSection.JOINING,
                onClick = { activeSection = PartCSection.JOINING }
            )
            SectionFilterChip(
                label = if (isHinglish) "2. sahi vikalp" else if (isOdia) OdiaTranslations.getBilingualOdia("2. Choose Right", "2. sahi vikalp") else "2. Choose Right",
                icon = Icons.Default.CompareArrows,
                selected = activeSection == PartCSection.CHOOSING,
                onClick = { activeSection = PartCSection.CHOOSING }
            )
            SectionFilterChip(
                label = if (isHinglish) "3. khalee jagah" else if (isOdia) OdiaTranslations.getBilingualOdia("3. Fill in Blanks", "3. khalee jagah") else "3. Fill in Blanks",
                icon = Icons.Default.HelpOutline,
                selected = activeSection == PartCSection.FILL_BLANKS,
                onClick = { activeSection = PartCSection.FILL_BLANKS }
            )
            SectionFilterChip(
                label = if (isHinglish) "4. batcheet pooree karein" else if (isOdia) OdiaTranslations.getBilingualOdia("4. Mini Dialogues", "4. batcheet pooree karein") else "4. Mini Dialogues",
                icon = Icons.AutoMirrored.Filled.Chat,
                selected = activeSection == PartCSection.DIALOGUES,
                onClick = { activeSection = PartCSection.DIALOGUES }
            )
            SectionFilterChip(
                label = if (isHinglish) "5. galtiyan sudharen" else if (isOdia) OdiaTranslations.getBilingualOdia("5. Fix Errors", "5. galtiyan sudharen") else "5. Fix Errors",
                icon = Icons.Default.ErrorOutline,
                selected = activeSection == PartCSection.ERRORS,
                onClick = { activeSection = PartCSection.ERRORS }
            )
            SectionFilterChip(
                label = if (isHinglish) "6. phainal kviz" else if (isOdia) OdiaTranslations.getBilingualOdia("6. Review Quiz", "6. phainal kviz") else "6. Review Quiz",
                icon = Icons.Default.Quiz,
                selected = activeSection == PartCSection.QUIZ,
                onClick = { activeSection = PartCSection.QUIZ }
            )
        }

        // ── 1. JOINING TWO SENTENCES ──
        if (activeSection == PartCSection.ALL || activeSection == PartCSection.JOINING) {
            JoiningSentencesSection(isHinglish = isHinglish)
        }

        // ── 2. CHOOSING THE CORRECT CONJUNCTION ──
        if (activeSection == PartCSection.ALL || activeSection == PartCSection.CHOOSING) {
            ChooseConjunctionSection(isHinglish = isHinglish)
        }

        // ── 3. FILL IN THE BLANKS ──
        if (activeSection == PartCSection.ALL || activeSection == PartCSection.FILL_BLANKS) {
            FillInTheBlanksSection(isHinglish = isHinglish)
        }

        // ── 4. COMPLETING SHORT CONVERSATIONS ──
        if (activeSection == PartCSection.ALL || activeSection == PartCSection.DIALOGUES) {
            DialogueCompletionSection(isHinglish = isHinglish)
        }

        // ── 5. ERROR CORRECTION TASKS ──
        if (activeSection == PartCSection.ALL || activeSection == PartCSection.ERRORS) {
            ErrorCorrectionSection(isHinglish = isHinglish)
        }

        // ── 6. 10-QUESTION MIXED REVIEW QUIZ ──
        if (activeSection == PartCSection.ALL || activeSection == PartCSection.QUIZ) {
            ReviewQuizSection(isHinglish = isHinglish)
        }

        Spacer(modifier = Modifier.height(32.dp))
    }
}

@Composable
private fun SectionFilterChip(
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
                modifier = Modifier.size(16.dp)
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

// ══════════════════════════════════════════════════════════════════════════
// 1. JOINING TWO SENTENCES SECTION
// ══════════════════════════════════════════════════════════════════════════

@Composable
private fun JoiningSentencesSection(isHinglish: Boolean) {
    val items = remember { ConjunctionsPracticeData.joiningExercises }
    val userAnswers = remember { mutableStateMapOf<String, Int>() }

    Card(
        modifier = Modifier.fillMaxWidth().testTag("section_joining_sentences"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, BorderLight),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(
                    modifier = Modifier.size(32.dp).clip(CircleShape).background(PrimaryContainer),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Link,
                        contentDescription = null,
                        tint = PrimaryBlue,
                        modifier = Modifier.size(18.dp)
                    )
                }
                Column {
                    Text(
                        text = if (isHinglish) "1. do vakyon ko joden (Join Two Sentences)" else if (isOdia) OdiaTranslations.getBilingualOdia("1. Sentence Combining Exercises", "1. do vakyon ko joden (Join Two Sentences)") else "1. Sentence Combining Exercises",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryBlueDark
                    )
                    Text(
                        text = if (isHinglish) "do chhote vakyon ko sahi Conjunction se jodakar ek prakritik vaky chunen" else if (isOdia) OdiaTranslations.getBilingualOdia("Select the best joined sentence with the right conjunction", "do chhote vakyon ko sahi Conjunction se jodakar ek prakritik vaky chunen") else "Select the best joined sentence with the right conjunction",
                        fontSize = 12.sp,
                        color = TextSecondary
                    )
                }
            }

            items.forEachIndexed { index, exercise ->
                val selectedOption = userAnswers[exercise.id]

                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    color = SurfaceLight,
                    border = BorderStroke(1.dp, BorderLight)
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        // Sentence Pair Header
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Sentence Pair #${index + 1}",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = PrimaryBlue
                            )
                            Box(
                                modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(PrimaryContainer).padding(horizontal = 8.dp, vertical = 2.dp)
                            ) {
                                Text(
                                    text = exercise.conjunctionTag,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = PrimaryBlueDark
                                )
                            }
                        }

                        // Sentences Box
                        Column(
                            modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(Color.White).border(1.dp, BorderLight, RoundedCornerShape(8.dp)).padding(10.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = "1. ${exercise.sentence1En} (${exercise.sentence1Hi})",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Medium,
                                color = TextPrimary
                            )
                            Text(
                                text = "2. ${exercise.sentence2En} (${exercise.sentence2Hi})",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Medium,
                                color = TextPrimary
                            )
                        }

                        // Options
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            exercise.options.forEachIndexed { optIndex, optionText ->
                                val isChosen = selectedOption == optIndex
                                val isCorrect = optIndex == exercise.correctIndex
                                val showFeedback = selectedOption!= null

                                val bgColor = when {!showFeedback -> Color.White
                                    isCorrect -> SuccessContainer
                                    isChosen &&!isCorrect -> ErrorContainer
                                    else -> Color.White
                                }

                                val borderColor = when {!showFeedback -> if (isChosen) PrimaryBlue else BorderLight
                                    isCorrect -> SuccessGreen
                                    isChosen &&!isCorrect -> ErrorRed
                                    else -> BorderLight
                                }

                                Surface(
                                    modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).clickable { userAnswers[exercise.id] = optIndex },
                                    color = bgColor,
                                    border = BorderStroke(1.dp, borderColor),
                                    shape = RoundedCornerShape(8.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(10.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Text(
                                            text = "${('A' + optIndex)}.",
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = if (showFeedback && isCorrect) SuccessGreen else TextSecondary
                                        )
                                        Text(
                                            text = optionText,
                                            fontSize = 13.sp,
                                            color = TextPrimary,
                                            modifier = Modifier.weight(1f)
                                        )
                                        if (showFeedback && isCorrect) {
                                            Icon(
                                                imageVector = Icons.Default.CheckCircle,
                                                contentDescription = "Correct",
                                                tint = SuccessGreen,
                                                modifier = Modifier.size(16.dp)
                                            )
                                        } else if (showFeedback && isChosen &&!isCorrect) {
                                            Icon(
                                                imageVector = Icons.Default.Cancel,
                                                contentDescription = "Incorrect",
                                                tint = ErrorRed,
                                                modifier = Modifier.size(16.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        // Explanation after answering
                        AnimatedVisibility(visible = selectedOption!= null) {
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                color = if (selectedOption == exercise.correctIndex) SuccessContainer.copy(alpha = 0.5f) else ErrorContainer.copy(alpha = 0.5f),
                                shape = RoundedCornerShape(8.dp),
                                border = BorderStroke(1.dp, if (selectedOption == exercise.correctIndex) SuccessGreen.copy(alpha = 0.3f) else ErrorRed.copy(alpha = 0.3f))
                            ) {
                                Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                    Text(
                                        text = if (selectedOption == exercise.correctIndex) "✅ " + (if (isHinglish) "bilkul sahi!" else if (isOdia) OdiaTranslations.getBilingualOdia("Correct!", "bilkul sahi!") else "Correct!") else "❌ " + (if (isHinglish) "sahi uttar upar dekhen" else if (isOdia) OdiaTranslations.getBilingualOdia("Check the correct join above", "sahi uttar upar dekhen") else "Check the correct join above"),
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 12.sp,
                                        color = if (selectedOption == exercise.correctIndex) OnSuccessContainer else OnErrorContainer
                                    )
                                    Text(
                                        text = if (isHinglish) exercise.explanationHi else if (isOdia) OdiaTranslations.getBilingualOdia(exercise.explanationEn, exercise.explanationHi) else exercise.explanationEn,
                                        fontSize = 11.5.sp,
                                        color = TextSecondary
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

// ══════════════════════════════════════════════════════════════════════════
// 2. CHOOSING THE CORRECT CONJUNCTION
// ══════════════════════════════════════════════════════════════════════════

@Composable
private fun ChooseConjunctionSection(isHinglish: Boolean) {
    val items = remember { ConjunctionsPracticeData.chooseExercises }
    val userAnswers = remember { mutableStateMapOf<String, Int>() }

    Card(
        modifier = Modifier.fillMaxWidth().testTag("section_choose_conjunction"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, BorderLight),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(
                    modifier = Modifier.size(32.dp).clip(CircleShape).background(AccentAmberContainer),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.CompareArrows,
                        contentDescription = null,
                        tint = AccentAmber,
                        modifier = Modifier.size(18.dp)
                    )
                }
                Column {
                    Text(
                        text = if (isHinglish) "2. sahi Conjunction chunen" else if (isOdia) OdiaTranslations.getBilingualOdia("2. Choose the Natural Conjunction", "2. sahi Conjunction chunen") else "2. Choose the Natural Conjunction",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryBlueDark
                    )
                    Text(
                        text = if (isHinglish) "bhram paida karne vale vikalpon (Because vs So, If vs When aadi) mein se sahi chunen" else if (isOdia) OdiaTranslations.getBilingualOdia("Pick between rival conjunctions in daily sentences", "bhram paida karne vale vikalpon (Because vs So, If vs When aadi) mein se sahi chunen") else "Pick between rival conjunctions in daily sentences",
                        fontSize = 12.sp,
                        color = TextSecondary
                    )
                }
            }

            items.forEachIndexed { index, exercise ->
                val selectedOption = userAnswers[exercise.id]

                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    color = SurfaceLight,
                    border = BorderStroke(1.dp, BorderLight)
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Item #${index + 1}",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = PrimaryBlue
                            )
                            Box(
                                modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(AccentAmberContainer).padding(horizontal = 8.dp, vertical = 2.dp)
                            ) {
                                Text(
                                    text = exercise.ruleTag,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = PrimaryBlueDark
                                )
                            }
                        }

                        // Sentence Prompt
                        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Text(
                                text = exercise.sentencePromptEn,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = TextPrimary
                            )
                            Text(
                                text = if (isHinglish) exercise.sentencePromptHi else if (isOdia) OdiaTranslations.getTranslation(exercise.sentencePromptEn, exercise.sentencePromptHi) else "",
                                fontSize = 12.sp,
                                color = TextSecondary
                            )
                        }

                        // Choice Chips
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            exercise.options.forEachIndexed { optIdx, optName ->
                                val isSelected = selectedOption == optIdx
                                val isCorrect = optIdx == exercise.correctIndex
                                val showResult = selectedOption!= null

                                val chipBg = when {!showResult -> if (isSelected) PrimaryBlue else Color.White
                                    isCorrect -> SuccessContainer
                                    isSelected &&!isCorrect -> ErrorContainer
                                    else -> Color.White
                                }

                                val chipBorder = when {!showResult -> if (isSelected) PrimaryBlue else BorderLight
                                    isCorrect -> SuccessGreen
                                    isSelected &&!isCorrect -> ErrorRed
                                    else -> BorderLight
                                }

                                Surface(
                                    modifier = Modifier.weight(1f).clip(RoundedCornerShape(8.dp)).clickable { userAnswers[exercise.id] = optIdx },
                                    color = chipBg,
                                    border = BorderStroke(1.dp, chipBorder),
                                    shape = RoundedCornerShape(8.dp)
                                ) {
                                    Box(
                                        modifier = Modifier.padding(vertical = 10.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = optName,
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = when {!showResult -> if (isSelected) Color.White else TextPrimary
                                                isCorrect -> OnSuccessContainer
                                                isSelected &&!isCorrect -> OnErrorContainer
                                                else -> TextPrimary
                                            }
                                        )
                                    }
                                }
                            }
                        }

                        // Explanation
                        AnimatedVisibility(visible = selectedOption!= null) {
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                color = if (selectedOption == exercise.correctIndex) SuccessContainer.copy(alpha = 0.5f) else ErrorContainer.copy(alpha = 0.5f),
                                shape = RoundedCornerShape(8.dp),
                                border = BorderStroke(1.dp, if (selectedOption == exercise.correctIndex) SuccessGreen.copy(alpha = 0.3f) else ErrorRed.copy(alpha = 0.3f))
                            ) {
                                Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                    Text(
                                        text = "🎯 ${exercise.fullSentenceEn}",
                                        fontSize = 12.5.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = TextPrimary
                                    )
                                    Text(
                                        text = if (isHinglish) exercise.explanationHi else if (isOdia) OdiaTranslations.getBilingualOdia(exercise.explanationEn, exercise.explanationHi) else exercise.explanationEn,
                                        fontSize = 11.5.sp,
                                        color = TextSecondary
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

// ══════════════════════════════════════════════════════════════════════════
// 3. FILL IN THE BLANKS SECTION
// ══════════════════════════════════════════════════════════════════════════

@Composable
private fun FillInTheBlanksSection(isHinglish: Boolean) {
    val items = remember { ConjunctionsPracticeData.fillBlanks }
    val userAnswers = remember { mutableStateMapOf<String, Int>() }

    Card(
        modifier = Modifier.fillMaxWidth().testTag("section_fill_in_blanks"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, BorderLight),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(
                    modifier = Modifier.size(32.dp).clip(CircleShape).background(PrimaryContainer),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.HelpOutline,
                        contentDescription = null,
                        tint = PrimaryBlue,
                        modifier = Modifier.size(18.dp)
                    )
                }
                Column {
                    Text(
                        text = if (isHinglish) "3. khalee sthan bhren (Fill in the Blanks)" else if (isOdia) OdiaTranslations.getBilingualOdia("3. Fill in the Blanks (10 Drills)", "3. khalee sthan bhren (Fill in the Blanks)") else "3. Fill in the Blanks (10 Drills)",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryBlueDark
                    )
                    Text(
                        text = if (isHinglish) "dainik bolchal ke vakyon mein sahi Conjunction baithaen" else if (isOdia) OdiaTranslations.getBilingualOdia("Pick the natural conjunction to complete each statement", "dainik bolchal ke vakyon mein sahi Conjunction baithaen") else "Pick the natural conjunction to complete each statement",
                        fontSize = 12.sp,
                        color = TextSecondary
                    )
                }
            }

            items.forEachIndexed { index, exercise ->
                val selectedOption = userAnswers[exercise.id]

                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    color = SurfaceLight,
                    border = BorderStroke(1.dp, BorderLight)
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = "Question ${index + 1} of ${items.size}",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = PrimaryBlue
                        )

                        // Incomplete Sentence
                        Column(
                            modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(Color.White).border(1.dp, BorderLight, RoundedCornerShape(8.dp)).padding(10.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            val displayText = if (exercise.beforeBlank.isNotBlank() && exercise.afterBlank.isNotBlank()) {
                                "${exercise.beforeBlank} [ ___ ] ${exercise.afterBlank}"
                            } else if (exercise.beforeBlank.isNotBlank()) {
                                "${exercise.beforeBlank} [ ___ ]"
                            } else {
                                "[ ___ ] ${exercise.afterBlank}"
                            }
                            Text(
                                text = displayText,
                                fontSize = 13.5.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = TextPrimary
                            )
                            Text(
                                text = if (isHinglish) exercise.hindiMeaning else if (isOdia) OdiaTranslations.getTranslation(exercise.beforeBlank + " " + exercise.afterBlank, exercise.hindiMeaning) else "",
                                fontSize = 12.sp,
                                color = TextSecondary
                            )
                        }

                        // Choices Grid
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            exercise.options.forEachIndexed { optIndex, optionWord ->
                                val isSelected = selectedOption == optIndex
                                val isCorrect = optIndex == exercise.correctIndex
                                val showFeedback = selectedOption!= null

                                val chipBg = when {!showFeedback -> if (isSelected) PrimaryBlue else Color.White
                                    isCorrect -> SuccessContainer
                                    isSelected &&!isCorrect -> ErrorContainer
                                    else -> Color.White
                                }

                                val chipBorder = when {!showFeedback -> if (isSelected) PrimaryBlue else BorderLight
                                    isCorrect -> SuccessGreen
                                    isSelected &&!isCorrect -> ErrorRed
                                    else -> BorderLight
                                }

                                Surface(
                                    modifier = Modifier.weight(1f).clip(RoundedCornerShape(8.dp)).clickable { userAnswers[exercise.id] = optIndex },
                                    color = chipBg,
                                    border = BorderStroke(1.dp, chipBorder),
                                    shape = RoundedCornerShape(8.dp)
                                ) {
                                    Box(
                                        modifier = Modifier.padding(vertical = 9.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = optionWord,
                                            fontSize = 12.5.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = when {!showFeedback -> if (isSelected) Color.White else TextPrimary
                                                isCorrect -> OnSuccessContainer
                                                isSelected &&!isCorrect -> OnErrorContainer
                                                else -> TextPrimary
                                            }
                                        )
                                    }
                                }
                            }
                        }

                        // Explanation
                        AnimatedVisibility(visible = selectedOption!= null) {
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                color = if (selectedOption == exercise.correctIndex) SuccessContainer.copy(alpha = 0.5f) else ErrorContainer.copy(alpha = 0.5f),
                                shape = RoundedCornerShape(8.dp),
                                border = BorderStroke(1.dp, if (selectedOption == exercise.correctIndex) SuccessGreen.copy(alpha = 0.3f) else ErrorRed.copy(alpha = 0.3f))
                            ) {
                                Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                    Text(
                                        text = "💬 ${exercise.fullSentenceEn}",
                                        fontSize = 12.5.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = TextPrimary
                                    )
                                    Text(
                                        text = if (isHinglish) exercise.explanationHi else if (isOdia) OdiaTranslations.getBilingualOdia(exercise.explanationEn, exercise.explanationHi) else exercise.explanationEn,
                                        fontSize = 11.5.sp,
                                        color = TextSecondary
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

// ══════════════════════════════════════════════════════════════════════════
// 4. DIALOGUE COMPLETION SECTION
// ══════════════════════════════════════════════════════════════════════════

@Composable
private fun DialogueCompletionSection(isHinglish: Boolean) {
    val items = remember { ConjunctionsPracticeData.conversationExercises }
    val userAnswers = remember { mutableStateMapOf<String, Int>() }

    Card(
        modifier = Modifier.fillMaxWidth().testTag("section_dialogue_completion"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, BorderLight),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(
                    modifier = Modifier.size(32.dp).clip(CircleShape).background(AccentAmberContainer),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.Chat,
                        contentDescription = null,
                        tint = AccentAmber,
                        modifier = Modifier.size(18.dp)
                    )
                }
                Column {
                    Text(
                        text = if (isHinglish) "4. batcheet pooree karein (Complete Conversations)" else if (isOdia) OdiaTranslations.getBilingualOdia("4. Complete Short Conversations", "4. batcheet pooree karein (Complete Conversations)") else "4. Complete Short Conversations",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryBlueDark
                    )
                    Text(
                        text = if (isHinglish) "dainik pristhitiyon mein svabhavik Spoken Connectors se uttar den" else if (isOdia) OdiaTranslations.getBilingualOdia("Choose the best spoken connectors to respond naturally", "dainik pristhitiyon mein svabhavik Spoken Connectors se uttar den") else "Choose the best spoken connectors to respond naturally",
                        fontSize = 12.sp,
                        color = TextSecondary
                    )
                }
            }

            items.forEachIndexed { index, exercise ->
                val selectedOption = userAnswers[exercise.id]

                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    color = SurfaceLight,
                    border = BorderStroke(1.dp, BorderLight)
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = "Dialogue #${index + 1}: ${exercise.situation}",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = PrimaryBlue
                        )

                        // Dialogue flow
                        Column(
                            modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).background(AccentAmberContainer.copy(alpha = 0.25f)).border(1.dp, AccentAmber.copy(alpha = 0.3f), RoundedCornerShape(10.dp)).padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            // Speaker A line
                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text(
                                    text = "${exercise.speakerA}:",
                                    fontSize = 12.5.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = PrimaryBlueDark
                                )
                                Column {
                                    Text(
                                        text = exercise.lineAEn,
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Medium,
                                        color = TextPrimary
                                    )
                                    Text(
                                        text = if (isHinglish) exercise.lineAHi else if (isOdia) OdiaTranslations.getTranslation(exercise.lineAEn, exercise.lineAHi) else "",
                                        fontSize = 11.5.sp,
                                        color = TextSecondary
                                    )
                                }
                            }

                            HorizontalDivider(color = AccentAmber.copy(alpha = 0.25f))

                            // Speaker B line with blanks
                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text(
                                    text = "${exercise.speakerB}:",
                                    fontSize = 12.5.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = SuccessGreen
                                )
                                Text(
                                    text = "\"${exercise.beforeBlankB} [... ] ${exercise.afterBlankB}\"",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = TextPrimary
                                )
                            }
                        }

                        // Options
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            exercise.options.forEachIndexed { optIndex, optionText ->
                                val isChosen = selectedOption == optIndex
                                val isCorrect = optIndex == exercise.correctIndex
                                val showFeedback = selectedOption!= null

                                val bgColor = when {!showFeedback -> Color.White
                                    isCorrect -> SuccessContainer
                                    isChosen &&!isCorrect -> ErrorContainer
                                    else -> Color.White
                                }

                                val borderColor = when {!showFeedback -> if (isChosen) PrimaryBlue else BorderLight
                                    isCorrect -> SuccessGreen
                                    isChosen &&!isCorrect -> ErrorRed
                                    else -> BorderLight
                                }

                                Surface(
                                    modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).clickable { userAnswers[exercise.id] = optIndex },
                                    color = bgColor,
                                    border = BorderStroke(1.dp, borderColor),
                                    shape = RoundedCornerShape(8.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(10.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Text(
                                            text = "${('A' + optIndex)}.",
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = if (showFeedback && isCorrect) SuccessGreen else TextSecondary
                                        )
                                        Text(
                                            text = optionText,
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.Medium,
                                            color = TextPrimary,
                                            modifier = Modifier.weight(1f)
                                        )
                                    }
                                }
                            }
                        }

                        // Completed Dialogue & Spoken Tip
                        AnimatedVisibility(visible = selectedOption!= null) {
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                color = if (selectedOption == exercise.correctIndex) SuccessContainer.copy(alpha = 0.5f) else ErrorContainer.copy(alpha = 0.5f),
                                shape = RoundedCornerShape(8.dp),
                                border = BorderStroke(1.dp, if (selectedOption == exercise.correctIndex) SuccessGreen.copy(alpha = 0.3f) else ErrorRed.copy(alpha = 0.3f))
                            ) {
                                Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                    Text(
                                        text = "💬 \"${exercise.fullLineBEn}\"",
                                        fontSize = 12.5.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = TextPrimary
                                    )
                                    Text(
                                        text = if (isHinglish) exercise.fullLineBHi else if (isOdia) OdiaTranslations.getTranslation(exercise.fullLineBEn, exercise.fullLineBHi) else "",
                                        fontSize = 11.5.sp,
                                        color = TextSecondary
                                    )
                                    Text(
                                        text = "💡 Spoken Tip: ${exercise.spokenTip}",
                                        fontSize = 11.sp,
                                        color = TextMuted,
                                        fontStyle = FontStyle.Italic
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

// ══════════════════════════════════════════════════════════════════════════
// 5. ERROR CORRECTION SECTION (8 High-frequency spoken traps)
// ══════════════════════════════════════════════════════════════════════════

@Composable
private fun ErrorCorrectionSection(isHinglish: Boolean) {
    val items = remember { ConjunctionsPracticeData.errorCorrectionList }
    val revealedItems = remember { mutableStateMapOf<String, Boolean>() }

    Card(
        modifier = Modifier.fillMaxWidth().testTag("section_error_correction"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, BorderLight),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(
                    modifier = Modifier.size(32.dp).clip(CircleShape).background(ErrorContainer),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.ErrorOutline,
                        contentDescription = null,
                        tint = ErrorRed,
                        modifier = Modifier.size(18.dp)
                    )
                }
                Column {
                    Text(
                        text = if (isHinglish) "5. aam galtiyan sudharen (Spot & Fix Mistakes)" else if (isOdia) OdiaTranslations.getBilingualOdia("5. Spot & Fix Common Errors (8 Traps)", "5. aam galtiyan sudharen (Spot & Fix Mistakes)") else "5. Spot & Fix Common Errors (8 Traps)",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryBlueDark
                    )
                    Text(
                        text = if (isHinglish) "Double Conjunctions (Because... so, Although... but) jaisee aam galtiyon ko pahchanen" else if (isOdia) OdiaTranslations.getBilingualOdia("Master tricky pitfalls like double connectors and incorrect tenses", "Double Conjunctions (Because... so, Although... but) jaisee aam galtiyon ko pahchanen") else "Master tricky pitfalls like double connectors and incorrect tenses",
                        fontSize = 12.sp,
                        color = TextSecondary
                    )
                }
            }

            items.forEachIndexed { index, mistake ->
                val isRevealed = revealedItems[mistake.id]?: false

                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    color = SurfaceLight,
                    border = BorderStroke(1.dp, BorderLight)
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        // Title / Tag
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Trap #${index + 1}",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = ErrorRed
                            )
                            Box(
                                modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(ErrorContainer).padding(horizontal = 8.dp, vertical = 2.dp)
                            ) {
                                Text(
                                    text = mistake.ruleTitle,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = OnErrorContainer
                                )
                            }
                        }

                        // Incorrect Sentence Display
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            color = ErrorContainer.copy(alpha = 0.35f),
                            border = BorderStroke(1.dp, ErrorRed.copy(alpha = 0.3f)),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Column(modifier = Modifier.padding(10.dp)) {
                                Text(
                                    text = "❌ \"${mistake.incorrectSentence}\"",
                                    fontSize = 13.5.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = ErrorRed
                                )
                                Text(
                                    text = if (isHinglish) "arth: ${mistake.hindiMeaning}" else if (isOdia) "ଅର୍ଥ: ${OdiaTranslations.getBilingualOdia("", mistake.hindiMeaning)}" else "",
                                    fontSize = 11.5.sp,
                                    color = TextSecondary
                                )
                            }
                        }

                        // Toggle Reveal Button
                        OutlinedButton(
                            onClick = { revealedItems[mistake.id] =!isRevealed },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(8.dp),
                            border = BorderStroke(1.dp, if (isRevealed) SuccessGreen else PrimaryBlue)
                        ) {
                            Icon(
                                imageVector = if (isRevealed) Icons.Default.ExpandLess else Icons.Default.Lightbulb,
                                contentDescription = null,
                                tint = if (isRevealed) SuccessGreen else PrimaryBlue,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = if (isRevealed) (if (isHinglish) "niyam chhupaen (Hide Rule)" else if (isOdia) OdiaTranslations.getBilingualOdia("Hide Correct Rule", "niyam chhupaen (Hide Rule)") else "Hide Correct Rule")
                                else (if (isHinglish) "💡 sahi roop aur niyam dekhen (Reveal Fix)" else if (isOdia) OdiaTranslations.getBilingualOdia("💡 Reveal Correct Fix & Rule", "💡 sahi roop aur niyam dekhen (Reveal Fix)") else "💡 Reveal Correct Fix & Rule"),
                                fontSize = 12.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isRevealed) SuccessGreen else PrimaryBlue
                            )
                        }

                        // Revealed Solution Box
                        AnimatedVisibility(visible = isRevealed) {
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                color = SuccessContainer.copy(alpha = 0.5f),
                                border = BorderStroke(1.dp, SuccessGreen.copy(alpha = 0.4f)),
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Column(
                                    modifier = Modifier.padding(12.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Text(
                                        text = "✅ ${mistake.correctSentence}",
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = OnSuccessContainer
                                    )
                                    Text(
                                        text = if (isHinglish) mistake.mistakeExplanationHi else if (isOdia) OdiaTranslations.getBilingualOdia(mistake.mistakeExplanationEn, mistake.mistakeExplanationHi) else mistake.mistakeExplanationEn,
                                        fontSize = 11.5.sp,
                                        color = TextSecondary
                                    )
                                    mistake.alternativeOption?.let { alt ->
                                        Text(
                                            text = "💡 Alternative Spoken Form: \"$alt\"",
                                            fontSize = 11.sp,
                                            fontStyle = FontStyle.Italic,
                                            color = TextMuted
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

// ══════════════════════════════════════════════════════════════════════════
// 6. 10-QUESTION MIXED REVIEW QUIZ
// ══════════════════════════════════════════════════════════════════════════

@Composable
private fun ReviewQuizSection(isHinglish: Boolean) {
    val questions = remember { ConjunctionsPracticeData.reviewQuizQuestions }
    val quizAnswers = remember { mutableStateMapOf<String, Int>() }

    val answeredCount = quizAnswers.size
    val correctCount = questions.count { q -> quizAnswers[q.id] == q.correctIndex }
    val isQuizFinished = answeredCount == questions.size

    Card(
        modifier = Modifier.fillMaxWidth().testTag("section_review_quiz"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, PrimaryBlue.copy(alpha = 0.4f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Quiz Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier.size(36.dp).clip(CircleShape).background(PrimaryBlue),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Column {
                        Text(
                            text = if (isHinglish) "6. 10-prashnon ki smeeksha preeksha" else if (isOdia) OdiaTranslations.getBilingualOdia("6. 10-Question Review Quiz", "6. 10-prashnon ki smeeksha preeksha") else "6. 10-Question Review Quiz",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = PrimaryBlueDark
                        )
                        Text(
                            text = if (isHinglish) "pragti: $answeredCount / ${questions.size} uttar diye" else if (isOdia) OdiaTranslations.getBilingualOdia("Progress: $answeredCount / ${questions.size} Answered", "pragti: $answeredCount / ${questions.size} uttar diye") else "Progress: $answeredCount / ${questions.size} Answered",
                            fontSize = 12.sp,
                            color = TextSecondary
                        )
                    }
                }

                // Live Score Tag
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = PrimaryContainer,
                    border = BorderStroke(1.dp, PrimaryBlue.copy(alpha = 0.3f))
                ) {
                    Text(
                        text = "Score: $correctCount / $answeredCount",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryBlueDark,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                    )
                }
            }

            // Progress Bar
            LinearProgressIndicator(
                progress = { (answeredCount.toFloat() / questions.size.coerceAtLeast(1)).coerceIn(0f, 1f) },
                modifier = Modifier.fillMaxWidth().height(6.dp).clip(RoundedCornerShape(3.dp)),
                color = PrimaryBlue,
                trackColor = SurfaceLight,
                strokeCap = StrokeCap.Round
            )

            // Scorecard if finished
            if (isQuizFinished) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    color = if (correctCount >= 8) SuccessContainer else AccentAmberContainer,
                    border = BorderStroke(1.dp, if (correctCount >= 8) SuccessGreen else AccentAmber),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = if (correctCount >= 8) "🏆 Outstanding! Score: $correctCount / 10" else "👍 Good Effort! Score: $correctCount / 10",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (correctCount >= 8) OnSuccessContainer else TextPrimary
                        )
                        Text(
                            text = if (isHinglish) "aapne Conjunctions aur Spoken Connectors par bohot achha niyantran dikhaya hai!" else if (isOdia) OdiaTranslations.getBilingualOdia("You have demonstrated strong grasp of basic, useful, and spoken conjunctions!", "aapne Conjunctions aur Spoken Connectors par bohot achha niyantran dikhaya hai!") else "You have demonstrated strong grasp of basic, useful, and spoken conjunctions!",
                            fontSize = 12.sp,
                            color = TextSecondary
                        )
                        Button(
                            onClick = { quizAnswers.clear() },
                            colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Icon(imageVector = Icons.Default.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(text = if (isHinglish) "dobara test den (Retake Quiz)" else if (isOdia) OdiaTranslations.getBilingualOdia("Retake Quiz", "dobara test den (Retake Quiz)") else "Retake Quiz", fontSize = 12.5.sp)
                        }
                    }
                }
            }

            // Questions List
            questions.forEachIndexed { index, question ->
                val selectedOption = quizAnswers[question.id]

                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    color = SurfaceLight,
                    border = BorderStroke(1.dp, BorderLight)
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Q${index + 1}.",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = PrimaryBlue
                            )
                            Box(
                                modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(PrimaryContainer).padding(horizontal = 8.dp, vertical = 2.dp)
                            ) {
                                Text(
                                    text = question.category,
                                    fontSize = 10.5.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = PrimaryBlueDark
                                )
                            }
                        }

                        // Question Prompt
                        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Text(
                                text = question.questionEn,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = TextPrimary
                            )
                            Text(
                                text = if (isHinglish) question.questionHi else if (isOdia) OdiaTranslations.getBilingualOdia(question.questionEn, question.questionHi) else "",
                                fontSize = 12.sp,
                                color = TextSecondary
                            )
                        }

                        // Options
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            question.options.forEachIndexed { optIndex, optionText ->
                                val isChosen = selectedOption == optIndex
                                val isCorrect = optIndex == question.correctIndex
                                val showFeedback = selectedOption!= null

                                val bgColor = when {!showFeedback -> Color.White
                                    isCorrect -> SuccessContainer
                                    isChosen &&!isCorrect -> ErrorContainer
                                    else -> Color.White
                                }

                                val borderColor = when {!showFeedback -> if (isChosen) PrimaryBlue else BorderLight
                                    isCorrect -> SuccessGreen
                                    isChosen &&!isCorrect -> ErrorRed
                                    else -> BorderLight
                                }

                                Surface(
                                    modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).clickable { quizAnswers[question.id] = optIndex },
                                    color = bgColor,
                                    border = BorderStroke(1.dp, borderColor),
                                    shape = RoundedCornerShape(8.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(10.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Text(
                                            text = "${('A' + optIndex)}.",
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = if (showFeedback && isCorrect) SuccessGreen else TextSecondary
                                        )
                                        Text(
                                            text = optionText,
                                            fontSize = 13.sp,
                                            color = TextPrimary,
                                            modifier = Modifier.weight(1f)
                                        )
                                        if (showFeedback && isCorrect) {
                                            Icon(
                                                imageVector = Icons.Default.CheckCircle,
                                                contentDescription = "Correct",
                                                tint = SuccessGreen,
                                                modifier = Modifier.size(16.dp)
                                            )
                                        } else if (showFeedback && isChosen &&!isCorrect) {
                                            Icon(
                                                imageVector = Icons.Default.Cancel,
                                                contentDescription = "Incorrect",
                                                tint = ErrorRed,
                                                modifier = Modifier.size(16.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        // Explanation
                        AnimatedVisibility(visible = selectedOption!= null) {
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                color = if (selectedOption == question.correctIndex) SuccessContainer.copy(alpha = 0.5f) else ErrorContainer.copy(alpha = 0.5f),
                                shape = RoundedCornerShape(8.dp),
                                border = BorderStroke(1.dp, if (selectedOption == question.correctIndex) SuccessGreen.copy(alpha = 0.3f) else ErrorRed.copy(alpha = 0.3f))
                            ) {
                                Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                    Text(
                                        text = if (selectedOption == question.correctIndex) "✅ " + (if (isHinglish) "sahi uttar!" else if (isOdia) OdiaTranslations.getBilingualOdia("Correct!", "sahi uttar!") else "Correct!") else "❌ " + (if (isHinglish) "vyakhya dekhen" else if (isOdia) OdiaTranslations.getBilingualOdia("Check explanation", "vyakhya dekhen") else "Check explanation"),
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (selectedOption == question.correctIndex) OnSuccessContainer else OnErrorContainer
                                    )
                                    Text(
                                        text = if (isHinglish) question.explanationHi else if (isOdia) OdiaTranslations.getBilingualOdia(question.explanationEn, question.explanationHi) else question.explanationEn,
                                        fontSize = 11.5.sp,
                                        color = TextSecondary
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
