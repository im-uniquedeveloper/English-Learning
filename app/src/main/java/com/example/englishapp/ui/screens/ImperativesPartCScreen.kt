package com.example.englishapp.ui.screens

import com.example.englishapp.data.isOdia
import com.example.englishapp.data.isHinglish
import com.example.englishapp.data.OdiaTranslations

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
import androidx.compose.material.icons.filled.Cached
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.Visibility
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.englishapp.data.ImperativesPracticeData
import com.example.englishapp.data.LanguageMode
import com.example.englishapp.ui.theme.AccentAmber
import com.example.englishapp.ui.theme.AccentAmberContainer
import com.example.englishapp.ui.theme.BorderLight
import com.example.englishapp.ui.theme.ErrorContainer
import com.example.englishapp.ui.theme.ErrorRed
import com.example.englishapp.ui.theme.PrimaryBlue
import com.example.englishapp.ui.theme.PrimaryBlueDark
import com.example.englishapp.ui.theme.PrimaryContainer
import com.example.englishapp.ui.theme.SuccessContainer
import com.example.englishapp.ui.theme.SuccessGreen
import com.example.englishapp.ui.theme.SurfaceLight
import com.example.englishapp.ui.theme.TextMuted
import com.example.englishapp.ui.theme.TextPrimary
import com.example.englishapp.ui.theme.TextSecondary

enum class ImperativePracticeSection {
    COMMAND_CONVERTER,
    CHOOSE_PHRASE,
    FILL_IN_BLANKS,
    COMPLETE_CONVERSATION,
    PERMISSION_VS_REQUEST,
    DIRECT_VS_POLITE,
    IDENTIFY_FUNCTION,
    ERROR_CORRECTION,
    SPEAKING_SITUATIONS,
    MIXED_QUIZ
}

@Composable
fun ImperativesPartCScreen(
    currentLanguageMode: LanguageMode,
    modifier: Modifier = Modifier
) {
    val isHinglish = currentLanguageMode == LanguageMode.HINGLISH
    val isOdia = currentLanguageMode == LanguageMode.ODIA
    var currentSection by remember { mutableStateOf(ImperativePracticeSection.COMMAND_CONVERTER) }

    // State maps for interactive sections
    val converterAnswers = remember { mutableStateMapOf<String, Int>() }
    val phraseAnswers = remember { mutableStateMapOf<String, Int>() }
    val fillBlankAnswers = remember { mutableStateMapOf<String, Int>() }
    val conversationAnswers = remember { mutableStateMapOf<String, Int>() }
    val pvrUserAnswers = remember { mutableStateMapOf<String, Boolean>() }
    val revealedFixes = remember { mutableStateMapOf<String, Boolean>() }

    // Quiz State
    val quizQuestions = remember { ImperativesPracticeData.quizQuestions }
    var currentQuestionIndex by remember { mutableIntStateOf(0) }
    val userQuizAnswers = remember { mutableStateMapOf<Int, Int>() }
    var quizCompleted by remember { mutableStateOf(false) }

    Column(
        modifier = modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // ── 1. Hero Card ────────────────────────────────────────────────────
        Card(
            modifier = Modifier.fillMaxWidth().testTag("imperatives_partc_hero_card"),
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
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                    Column {
                        Text(
                            text = if (isHinglish) "Part C: gahan abhyas aur kviz" else if (isOdia) OdiaTranslations.getBilingualOdia("Part C: Practice & Speaking Mastery", "Part C: gahan abhyas aur kviz") else "Part C: Practice & Speaking Mastery",
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Text(
                            text = if (isHinglish) "10 alag-alag prkar ke abhyas evam laiv kviz" else if (isOdia) OdiaTranslations.getBilingualOdia("10 Interactive Workouts for Total Fluency", "10 alag-alag prkar ke abhyas evam laiv kviz") else "10 Interactive Workouts for Total Fluency",
                            fontSize = 12.sp,
                            color = Color.White.copy(alpha = 0.85f)
                        )
                    }
                }
            }
        }

        // ── 2. Practice Activity Selector Chips ─────────────────────────────
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(
                text = if (isHinglish) "abhyas ka prkar chunen (Select Workout):" else if (isOdia) OdiaTranslations.getBilingualOdia("Choose Workout Type:", "abhyas ka prkar chunen (Select Workout):") else "Choose Workout Type:",
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                color = TextSecondary
            )

            Row(
                modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                PracticeTabChip(
                    label = if (isHinglish) "1. nivedan mein badlen" else if (isOdia) OdiaTranslations.getBilingualOdia("1. Command Converter", "1. nivedan mein badlen") else "1. Command Converter",
                    icon = Icons.Default.SwapHoriz,
                    selected = currentSection == ImperativePracticeSection.COMMAND_CONVERTER,
                    onClick = { currentSection = ImperativePracticeSection.COMMAND_CONVERTER }
                )
                PracticeTabChip(
                    label = if (isHinglish) "2. sahi vaky chunen" else if (isOdia) OdiaTranslations.getBilingualOdia("2. Choose Phrase", "2. sahi vaky chunen") else "2. Choose Phrase",
                    icon = Icons.Default.Check,
                    selected = currentSection == ImperativePracticeSection.CHOOSE_PHRASE,
                    onClick = { currentSection = ImperativePracticeSection.CHOOSE_PHRASE }
                )
                PracticeTabChip(
                    label = if (isHinglish) "3. rikt sthan bhren" else if (isOdia) OdiaTranslations.getBilingualOdia("3. Fill in Blanks", "3. rikt sthan bhren") else "3. Fill in Blanks",
                    icon = Icons.Default.Edit,
                    selected = currentSection == ImperativePracticeSection.FILL_IN_BLANKS,
                    onClick = { currentSection = ImperativePracticeSection.FILL_IN_BLANKS }
                )
                PracticeTabChip(
                    label = if (isHinglish) "4. sanvad poora karein" else if (isOdia) OdiaTranslations.getBilingualOdia("4. Complete Dialogues", "4. sanvad poora karein") else "4. Complete Dialogues",
                    icon = Icons.AutoMirrored.Filled.Chat,
                    selected = currentSection == ImperativePracticeSection.COMPLETE_CONVERSATION,
                    onClick = { currentSection = ImperativePracticeSection.COMPLETE_CONVERSATION }
                )
                PracticeTabChip(
                    label = if (isHinglish) "5. Permission vs Request" else if (isOdia) OdiaTranslations.getBilingualOdia("5. Permission vs Request", "5. Permission vs Request") else "5. Permission vs Request",
                    icon = Icons.Default.Tune,
                    selected = currentSection == ImperativePracticeSection.PERMISSION_VS_REQUEST,
                    onClick = { currentSection = ImperativePracticeSection.PERMISSION_VS_REQUEST }
                )
                PracticeTabChip(
                    label = if (isHinglish) "6. Direct vs Polite" else if (isOdia) OdiaTranslations.getBilingualOdia("6. Direct vs Polite", "6. Direct vs Polite") else "6. Direct vs Polite",
                    icon = Icons.Default.MenuBook,
                    selected = currentSection == ImperativePracticeSection.DIRECT_VS_POLITE,
                    onClick = { currentSection = ImperativePracticeSection.DIRECT_VS_POLITE }
                )
                PracticeTabChip(
                    label = if (isHinglish) "7. kary pahchanen" else if (isOdia) OdiaTranslations.getBilingualOdia("7. Identify Function", "7. kary pahchanen") else "7. Identify Function",
                    icon = Icons.Default.HelpOutline,
                    selected = currentSection == ImperativePracticeSection.IDENTIFY_FUNCTION,
                    onClick = { currentSection = ImperativePracticeSection.IDENTIFY_FUNCTION }
                )
                PracticeTabChip(
                    label = if (isHinglish) "8. galtiyan sudharen" else if (isOdia) OdiaTranslations.getBilingualOdia("8. Error Correction", "8. galtiyan sudharen") else "8. Error Correction",
                    icon = Icons.Default.CheckCircle,
                    selected = currentSection == ImperativePracticeSection.ERROR_CORRECTION,
                    onClick = { currentSection = ImperativePracticeSection.ERROR_CORRECTION }
                )
                PracticeTabChip(
                    label = if (isHinglish) "9. bolne ki sthitiyan" else if (isOdia) OdiaTranslations.getBilingualOdia("9. Speaking Situations", "9. bolne ki sthitiyan") else "9. Speaking Situations",
                    icon = Icons.Default.RecordVoiceOver,
                    selected = currentSection == ImperativePracticeSection.SPEAKING_SITUATIONS,
                    onClick = { currentSection = ImperativePracticeSection.SPEAKING_SITUATIONS }
                )
                PracticeTabChip(
                    label = if (isHinglish) "10. phainal kviz" else if (isOdia) OdiaTranslations.getBilingualOdia("10. Mixed Quiz", "10. phainal kviz") else "10. Mixed Quiz",
                    icon = Icons.Default.Star,
                    selected = currentSection == ImperativePracticeSection.MIXED_QUIZ,
                    onClick = { currentSection = ImperativePracticeSection.MIXED_QUIZ }
                )
            }
        }

        // ── 3. WORKOUT SECTIONS ─────────────────────────────────────────────

        // SECTION 1: COMMAND TO POLITE REQUEST CONVERTER
        if (currentSection == ImperativePracticeSection.COMMAND_CONVERTER) {
            val list = remember { ImperativesPracticeData.commandConverters }
            Text(
                text = if (isHinglish) "seedhe aadesh ko sabhy aur vinamr nivedan mein badlen:" else if (isOdia) OdiaTranslations.getBilingualOdia("Transform Direct Commands into Polite Requests:", "seedhe aadesh ko sabhy aur vinamr nivedan mein badlen:") else "Transform Direct Commands into Polite Requests:",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = PrimaryBlueDark
            )

            list.forEachIndexed { index, item ->
                val selectedOption = converterAnswers[item.id]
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
                            text = "${index + 1}. Direct: \"${item.directCommand}\"",
                            fontSize = 13.5.sp,
                            fontWeight = FontWeight.Bold,
                            color = PrimaryBlueDark
                        )
                        Text(
                            text = if (isHinglish) item.directCommandHi else if (isOdia) OdiaTranslations.getTranslation(item.directCommand, item.directCommandHi) else "",
                            fontSize = 11.5.sp,
                            color = TextSecondary
                        )
                        Text(
                            text = "📍 Context: ${item.contextNote}",
                            fontSize = 11.sp,
                            color = TextMuted
                        )

                        // 3 options
                        listOf(item.optionA, item.optionB, item.optionC).forEachIndexed { optIndex, optText ->
                            val isSelected = selectedOption == optIndex
                            val isCorrect = optIndex == item.correctIndex
                            val btnColor = when {
                                selectedOption == null -> SurfaceLight
                                isSelected && isCorrect -> SuccessContainer
                                isSelected &&!isCorrect -> ErrorContainer
                                optIndex == item.correctIndex -> SuccessContainer.copy(alpha = 0.5f)
                                else -> SurfaceLight
                            }

                            Surface(
                                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).clickable { converterAnswers[item.id] = optIndex },
                                color = btnColor,
                                border = BorderStroke(1.dp, if (isSelected) PrimaryBlue else BorderLight)
                            ) {
                                Text(
                                    text = optText,
                                    fontSize = 12.5.sp,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                    color = TextPrimary,
                                    modifier = Modifier.padding(10.dp)
                                )
                            }
                        }

                        if (selectedOption!= null) {
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(8.dp),
                                color = AccentAmberContainer.copy(alpha = 0.4f),
                                border = BorderStroke(1.dp, AccentAmber.copy(alpha = 0.3f))
                            ) {
                                Text(
                                    text = if (isHinglish) "💡 niyam: ${item.explanationHi}" else if (isOdia) OdiaTranslations.getBilingualOdia("💡 Rule: ${item.explanationEn}", "💡 niyam: ${item.explanationHi}") else "💡 Rule: ${item.explanationEn}",
                                    fontSize = 11.5.sp,
                                    color = TextPrimary,
                                    modifier = Modifier.padding(8.dp)
                                )
                            }
                        }
                    }
                }
            }
        }

        // SECTION 2: CHOOSE CORRECT PHRASE
        if (currentSection == ImperativePracticeSection.CHOOSE_PHRASE) {
            val list = remember { ImperativesPracticeData.phraseChoices }
            Text(
                text = if (isHinglish) "sthiti ke anusar upyukt vaky chunen:" else if (isOdia) OdiaTranslations.getBilingualOdia("Choose the Most Appropriate Phrase for the Setting:", "sthiti ke anusar upyukt vaky chunen:") else "Choose the Most Appropriate Phrase for the Setting:",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = PrimaryBlueDark
            )

            list.forEachIndexed { index, item ->
                val selectedOption = phraseAnswers[item.id]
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
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Situation ${index + 1}",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = PrimaryBlueDark
                            )
                            Box(
                                modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(PrimaryContainer).padding(horizontal = 6.dp, vertical = 2.dp)
                            ) {
                                Text(
                                    text = item.contextTag,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = PrimaryBlueDark
                                )
                            }
                        }

                        Text(
                            text = if (isHinglish) item.promptSituationHi else if (isOdia) OdiaTranslations.getBilingualOdia(item.promptSituationEn, item.promptSituationHi) else item.promptSituationEn,
                            fontSize = 12.5.sp,
                            color = TextPrimary
                        )

                        listOf(item.optionA, item.optionB, item.optionC).forEachIndexed { optIndex, optText ->
                            val isSelected = selectedOption == optIndex
                            val isCorrect = optIndex == item.correctIndex
                            val btnColor = when {
                                selectedOption == null -> SurfaceLight
                                isSelected && isCorrect -> SuccessContainer
                                isSelected &&!isCorrect -> ErrorContainer
                                optIndex == item.correctIndex -> SuccessContainer.copy(alpha = 0.5f)
                                else -> SurfaceLight
                            }

                            Surface(
                                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).clickable { phraseAnswers[item.id] = optIndex },
                                color = btnColor,
                                border = BorderStroke(1.dp, if (isSelected) PrimaryBlue else BorderLight)
                            ) {
                                Text(
                                    text = optText,
                                    fontSize = 12.5.sp,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                    color = TextPrimary,
                                    modifier = Modifier.padding(10.dp)
                                )
                            }
                        }

                        if (selectedOption!= null) {
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(8.dp),
                                color = AccentAmberContainer.copy(alpha = 0.4f)
                            ) {
                                Text(
                                    text = if (isHinglish) item.explanationHi else if (isOdia) OdiaTranslations.getBilingualOdia(item.explanationEn, item.explanationHi) else item.explanationEn,
                                    fontSize = 11.5.sp,
                                    color = TextPrimary,
                                    modifier = Modifier.padding(8.dp)
                                )
                            }
                        }
                    }
                }
            }
        }

        // SECTION 3: FILL IN THE BLANKS
        if (currentSection == ImperativePracticeSection.FILL_IN_BLANKS) {
            val list = remember { ImperativesPracticeData.fillInTheBlanks }
            Text(
                text = if (isHinglish) "sahi vyakarnik shabd se rikt sthan bhren:" else if (isOdia) OdiaTranslations.getBilingualOdia("Fill in the Blanks with the Correct Verb / Modal:", "sahi vyakarnik shabd se rikt sthan bhren:") else "Fill in the Blanks with the Correct Verb / Modal:",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = PrimaryBlueDark
            )

            list.forEachIndexed { index, item ->
                val selectedOption = fillBlankAnswers[item.id]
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
                            text = "${index + 1}. ${item.sentenceWithBlank}",
                            fontSize = 13.5.sp,
                            fontWeight = FontWeight.Bold,
                            color = PrimaryBlueDark
                        )
                        Text(
                            text = if (isHinglish) item.sentenceHi else if (isOdia) OdiaTranslations.getTranslation(item.sentenceWithBlank, item.sentenceHi) else "",
                            fontSize = 11.5.sp,
                            color = TextSecondary
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            item.options.forEachIndexed { optIndex, optText ->
                                val isSelected = selectedOption == optIndex
                                val isCorrect = optIndex == item.correctIndex
                                val btnColor = when {
                                    selectedOption == null -> SurfaceLight
                                    isSelected && isCorrect -> SuccessGreen
                                    isSelected &&!isCorrect -> ErrorRed
                                    optIndex == item.correctIndex -> SuccessGreen.copy(alpha = 0.7f)
                                    else -> SurfaceLight
                                }

                                Surface(
                                    modifier = Modifier.weight(1f).clip(RoundedCornerShape(8.dp)).clickable { fillBlankAnswers[item.id] = optIndex },
                                    color = btnColor,
                                    border = BorderStroke(1.dp, BorderLight)
                                ) {
                                    Box(
                                        modifier = Modifier.padding(vertical = 8.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = optText,
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = if (selectedOption!= null && (isSelected || isCorrect)) Color.White else TextPrimary
                                        )
                                    }
                                }
                            }
                        }

                        if (selectedOption!= null) {
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(8.dp),
                                color = AccentAmberContainer.copy(alpha = 0.4f)
                            ) {
                                Text(
                                    text = if (isHinglish) item.grammarRuleHi else if (isOdia) OdiaTranslations.getBilingualOdia(item.grammarRuleEn, item.grammarRuleHi) else item.grammarRuleEn,
                                    fontSize = 11.5.sp,
                                    color = TextPrimary,
                                    modifier = Modifier.padding(8.dp)
                                )
                            }
                        }
                    }
                }
            }
        }

        // SECTION 4: COMPLETE CONVERSATION
        if (currentSection == ImperativePracticeSection.COMPLETE_CONVERSATION) {
            val list = remember { ImperativesPracticeData.conversationPractices }
            Text(
                text = if (isHinglish) "sanvad mein sabse svabhavik jawab chunen:" else if (isOdia) OdiaTranslations.getBilingualOdia("Select the Most Natural Response to Complete Dialogue:", "sanvad mein sabse svabhavik jawab chunen:") else "Select the Most Natural Response to Complete Dialogue:",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = PrimaryBlueDark
            )

            list.forEachIndexed { index, item ->
                val selectedOption = conversationAnswers[item.id]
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
                            text = "Dialogue ${index + 1}: ${if (isHinglish) item.situationTitleHi else if (isOdia) OdiaTranslations.getBilingualOdia(item.situationTitleEn, item.situationTitleHi) else item.situationTitleEn}",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = PrimaryBlueDark
                        )

                        // Speaker A line
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(8.dp),
                            color = PrimaryContainer.copy(alpha = 0.4f)
                        ) {
                            Column(modifier = Modifier.padding(10.dp)) {
                                Text(
                                    text = "${item.speakerA}: \"${item.promptEn}\"",
                                    fontSize = 12.5.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = PrimaryBlueDark
                                )
                                Text(
                                    text = if (isHinglish) item.promptHi else if (isOdia) OdiaTranslations.getTranslation(item.promptEn, item.promptHi) else "",
                                    fontSize = 11.sp,
                                    color = TextSecondary
                                )
                            }
                        }

                        Text(
                            text = "👉 Choose ${item.speakerB}'s best reply:",
                            fontSize = 11.5.sp,
                            fontWeight = FontWeight.Medium,
                            color = TextSecondary
                        )

                        item.options.forEachIndexed { optIndex, optText ->
                            val isSelected = selectedOption == optIndex
                            val isCorrect = optIndex == item.correctIndex
                            val btnColor = when {
                                selectedOption == null -> SurfaceLight
                                isSelected && isCorrect -> SuccessContainer
                                isSelected &&!isCorrect -> ErrorContainer
                                optIndex == item.correctIndex -> SuccessContainer.copy(alpha = 0.5f)
                                else -> SurfaceLight
                            }

                            Surface(
                                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).clickable { conversationAnswers[item.id] = optIndex },
                                color = btnColor,
                                border = BorderStroke(1.dp, if (isSelected) PrimaryBlue else BorderLight)
                            ) {
                                Text(
                                    text = "${item.speakerB}: $optText",
                                    fontSize = 12.sp,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                    color = TextPrimary,
                                    modifier = Modifier.padding(10.dp)
                                )
                            }
                        }

                        if (selectedOption!= null) {
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(8.dp),
                                color = AccentAmberContainer.copy(alpha = 0.4f)
                            ) {
                                Text(
                                    text = if (isHinglish) item.conversationalTipHi else if (isOdia) OdiaTranslations.getBilingualOdia(item.conversationalTipEn, item.conversationalTipHi) else item.conversationalTipEn,
                                    fontSize = 11.5.sp,
                                    color = TextPrimary,
                                    modifier = Modifier.padding(8.dp)
                                )
                            }
                        }
                    }
                }
            }
        }

        // SECTION 5: PERMISSION VS REQUEST PRACTICE
        if (currentSection == ImperativePracticeSection.PERMISSION_VS_REQUEST) {
            val list = remember { ImperativesPracticeData.permissionVsRequestList }
            Text(
                text = if (isHinglish) "pahchanen: Yeh 'anumti (Permission)' hai ya 'nivedan (Request)'?" else if (isOdia) OdiaTranslations.getBilingualOdia("Identify: Is it Asking Permission or Making a Request?", "pahchanen: Yeh 'anumti (Permission)' hai ya 'nivedan (Request)'?") else "Identify: Is it Asking Permission or Making a Request?",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = PrimaryBlueDark
            )

            list.forEachIndexed { index, item ->
                val userChoice = pvrUserAnswers[item.id]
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
                            text = "${index + 1}. \"${item.sentenceEn}\"",
                            fontSize = 13.5.sp,
                            fontWeight = FontWeight.Bold,
                            color = PrimaryBlueDark
                        )
                        Text(
                            text = if (isHinglish) item.sentenceHi else if (isOdia) OdiaTranslations.getTranslation(item.sentenceEn, item.sentenceHi) else "",
                            fontSize = 11.5.sp,
                            color = TextSecondary
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            // Permission Button (true)
                            val isPermSelected = userChoice == true
                            val isPermCorrect = item.isPermission
                            Surface(
                                modifier = Modifier.weight(1f).clip(RoundedCornerShape(8.dp)).clickable { pvrUserAnswers[item.id] = true },
                                color = when {
                                    userChoice == null -> SurfaceLight
                                    isPermSelected && isPermCorrect -> SuccessGreen
                                    isPermSelected &&!isPermCorrect -> ErrorRed
                                    isPermCorrect -> SuccessGreen.copy(alpha = 0.6f)
                                    else -> SurfaceLight
                                },
                                border = BorderStroke(1.dp, BorderLight)
                            ) {
                                Box(
                                    modifier = Modifier.padding(vertical = 8.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = if (isHinglish) "✋ Permission (anumti)" else if (isOdia) OdiaTranslations.getBilingualOdia("✋ Permission", "✋ Permission (anumti)") else "✋ Permission",
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (userChoice!= null && (isPermSelected || isPermCorrect)) Color.White else TextPrimary
                                    )
                                }
                            }

                            // Request Button (false)
                            val isReqSelected = userChoice == false
                            val isReqCorrect =!item.isPermission
                            Surface(
                                modifier = Modifier.weight(1f).clip(RoundedCornerShape(8.dp)).clickable { pvrUserAnswers[item.id] = false },
                                color = when {
                                    userChoice == null -> SurfaceLight
                                    isReqSelected && isReqCorrect -> SuccessGreen
                                    isReqSelected &&!isReqCorrect -> ErrorRed
                                    isReqCorrect -> SuccessGreen.copy(alpha = 0.6f)
                                    else -> SurfaceLight
                                },
                                border = BorderStroke(1.dp, BorderLight)
                            ) {
                                Box(
                                    modifier = Modifier.padding(vertical = 8.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = if (isHinglish) "🙏 Request (nivedan)" else if (isOdia) OdiaTranslations.getBilingualOdia("🙏 Request", "🙏 Request (nivedan)") else "🙏 Request",
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (userChoice!= null && (isReqSelected || isReqCorrect)) Color.White else TextPrimary
                                    )
                                }
                            }
                        }

                        if (userChoice!= null) {
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(8.dp),
                                color = AccentAmberContainer.copy(alpha = 0.4f)
                            ) {
                                Column(modifier = Modifier.padding(8.dp)) {
                                    Text(
                                        text = "🎯 ${if (isHinglish) item.keyIndicatorHi else if (isOdia) OdiaTranslations.getBilingualOdia(item.keyIndicatorEn, item.keyIndicatorHi) else item.keyIndicatorEn}",
                                        fontSize = 11.5.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = PrimaryBlueDark
                                    )
                                    Text(
                                        text = "Action is performed by: ${item.subjectDoingAction}",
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

        // SECTION 6: DIRECT VS POLITE
        if (currentSection == ImperativePracticeSection.DIRECT_VS_POLITE) {
            val list = remember { ImperativesPracticeData.directVsPoliteList }
            Text(
                text = if (isHinglish) "vaky ki ton aur shishtta ka star samjhen:" else if (isOdia) OdiaTranslations.getBilingualOdia("Direct vs. Polite Tone Categorization:", "vaky ki ton aur shishtta ka star samjhen:") else "Direct vs. Polite Tone Categorization:",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = PrimaryBlueDark
            )

            list.forEachIndexed { index, item ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, BorderLight)
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "${index + 1}. \"${item.sentenceEn}\"",
                                fontSize = 13.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = PrimaryBlueDark,
                                modifier = Modifier.weight(1f)
                            )
                            Box(
                                modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(
                                        when {
                                            item.toneCategory.contains("Very Polite") -> SuccessContainer
                                            item.toneCategory.contains("Polite") -> PrimaryContainer
                                            else -> AccentAmberContainer
                                        }
                                    ).padding(horizontal = 8.dp, vertical = 3.dp)
                            ) {
                                Text(
                                    text = item.toneCategory,
                                    fontSize = 10.5.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = when {
                                        item.toneCategory.contains("Very Polite") -> SuccessGreen
                                        item.toneCategory.contains("Polite") -> PrimaryBlueDark
                                        else -> Color(0xFFB45309)
                                    }
                                )
                            }
                        }

                        Text(
                            text = if (isHinglish) item.sentenceHi else if (isOdia) OdiaTranslations.getTranslation(item.sentenceEn, item.sentenceHi) else "",
                            fontSize = 11.5.sp,
                            color = TextSecondary
                        )

                        Text(
                            text = "💡 Best for: ${if (isHinglish) item.suitableForHi else if (isOdia) OdiaTranslations.getBilingualOdia(item.suitableForEn, item.suitableForHi) else item.suitableForEn}",
                            fontSize = 11.5.sp,
                            fontWeight = FontWeight.Medium,
                            color = TextPrimary
                        )
                    }
                }
            }
        }

        // SECTION 7: IDENTIFY THE FUNCTION
        if (currentSection == ImperativePracticeSection.IDENTIFY_FUNCTION) {
            val list = remember { ImperativesPracticeData.identifyFunctions }
            Text(
                text = if (isHinglish) "vaky ka mukhy uddeshy/kary pahchanen:" else if (isOdia) OdiaTranslations.getBilingualOdia("Identify the Specific Communicative Function:", "vaky ka mukhy uddeshy/kary pahchanen:") else "Identify the Specific Communicative Function:",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = PrimaryBlueDark
            )

            list.forEachIndexed { index, item ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, BorderLight)
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = "${index + 1}. \"${item.sentenceEn}\"",
                            fontSize = 13.5.sp,
                            fontWeight = FontWeight.Bold,
                            color = PrimaryBlueDark
                        )
                        Text(
                            text = if (isHinglish) item.sentenceHi else if (isOdia) OdiaTranslations.getTranslation(item.sentenceEn, item.sentenceHi) else "",
                            fontSize = 11.5.sp,
                            color = TextSecondary
                        )

                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(8.dp),
                            color = PrimaryContainer.copy(alpha = 0.35f),
                            border = BorderStroke(1.dp, PrimaryBlue.copy(alpha = 0.2f))
                        ) {
                            Column(modifier = Modifier.padding(8.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                Text(
                                    text = "🎯 Function: ${item.functionType}",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = PrimaryBlueDark
                                )
                                Text(
                                    text = if (isHinglish) item.explanationHi else if (isOdia) OdiaTranslations.getBilingualOdia(item.explanationEn, item.explanationHi) else item.explanationEn,
                                    fontSize = 11.sp,
                                    color = TextPrimary
                                )
                            }
                        }
                    }
                }
            }
        }

        // SECTION 8: ERROR CORRECTION
        if (currentSection == ImperativePracticeSection.ERROR_CORRECTION) {
            val list = remember { ImperativesPracticeData.errorCorrections }
            Text(
                text = if (isHinglish) "samany galtiyan pahchanen aur sahi roop dekhen:" else if (isOdia) OdiaTranslations.getBilingualOdia("Common Spoken Errors & Corrected Patterns:", "samany galtiyan pahchanen aur sahi roop dekhen:") else "Common Spoken Errors & Corrected Patterns:",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = PrimaryBlueDark
            )

            list.forEachIndexed { index, item ->
                val isRevealed = revealedFixes[item.id] == true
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
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Trap ${index + 1}",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = ErrorRed
                            )
                            Box(
                                modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(ErrorContainer).padding(horizontal = 6.dp, vertical = 2.dp)
                            ) {
                                Text(
                                    text = item.errorTag,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = ErrorRed
                                )
                            }
                        }

                        // Incorrect
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(8.dp),
                            color = ErrorContainer.copy(alpha = 0.35f),
                            border = BorderStroke(1.dp, ErrorRed.copy(alpha = 0.25f))
                        ) {
                            Text(
                                text = "❌ ${item.incorrectSentence}",
                                fontSize = 12.5.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = ErrorRed,
                                modifier = Modifier.padding(8.dp)
                            )
                        }

                        // Reveal Button
                        if (!isRevealed) {
                            OutlinedButton(
                                onClick = { revealedFixes[item.id] = true },
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Visibility,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = if (isHinglish) "sahi roop aur niyam dekhen" else if (isOdia) OdiaTranslations.getBilingualOdia("Reveal Correct Pattern & Rule", "sahi roop aur niyam dekhen") else "Reveal Correct Pattern & Rule",
                                    fontSize = 12.sp
                                )
                            }
                        }

                        // Corrected & Rule
                        AnimatedVisibility(visible = isRevealed) {
                            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Surface(
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(8.dp),
                                    color = SuccessContainer.copy(alpha = 0.45f),
                                    border = BorderStroke(1.dp, SuccessGreen.copy(alpha = 0.3f))
                                ) {
                                    Text(
                                        text = "✅ ${item.correctSentence}",
                                        fontSize = 12.5.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = SuccessGreen,
                                        modifier = Modifier.padding(8.dp)
                                    )
                                }

                                Surface(
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(8.dp),
                                    color = AccentAmberContainer.copy(alpha = 0.4f)
                                ) {
                                    Text(
                                        text = if (isHinglish) item.ruleHi else if (isOdia) OdiaTranslations.getBilingualOdia(item.ruleEn, item.ruleHi) else item.ruleEn,
                                        fontSize = 11.5.sp,
                                        color = TextPrimary,
                                        modifier = Modifier.padding(8.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // SECTION 9: SPEAKING SITUATIONS
        if (currentSection == ImperativePracticeSection.SPEAKING_SITUATIONS) {
            val list = remember { ImperativesPracticeData.speakingSituations }
            Text(
                text = if (isHinglish) "vastvik bolne ki sthitiyan (Speaking Prompt Cards):" else if (isOdia) OdiaTranslations.getBilingualOdia("Real-Life Spoken Conversation Prompt Cards:", "vastvik bolne ki sthitiyan (Speaking Prompt Cards):") else "Real-Life Spoken Conversation Prompt Cards:",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = PrimaryBlueDark
            )

            list.forEachIndexed { index, item ->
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
                            text = "${index + 1}. ${if (isHinglish) item.scenarioTitleHi else if (isOdia) OdiaTranslations.getBilingualOdia(item.scenarioTitleEn, item.scenarioTitleHi) else item.scenarioTitleEn}",
                            fontSize = 13.5.sp,
                            fontWeight = FontWeight.Bold,
                            color = PrimaryBlueDark
                        )

                        Text(
                            text = "🎭 Scenario: ${if (isHinglish) item.situationSetupHi else if (isOdia) OdiaTranslations.getBilingualOdia(item.situationSetupEn, item.situationSetupHi) else item.situationSetupEn}",
                            fontSize = 12.sp,
                            color = TextSecondary
                        )

                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(8.dp),
                            color = PrimaryContainer.copy(alpha = 0.4f),
                            border = BorderStroke(1.dp, PrimaryBlue.copy(alpha = 0.2f))
                        ) {
                            Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                Text(
                                    text = "🗣️ Say this naturally:",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = PrimaryBlueDark
                                )
                                Text(
                                    text = item.modelPhraseEn,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = PrimaryBlueDark
                                )
                                Text(
                                    text = if (isHinglish) item.modelPhraseHi else if (isOdia) OdiaTranslations.getTranslation(item.modelPhraseEn, item.modelPhraseHi) else "",
                                    fontSize = 11.5.sp,
                                    color = TextSecondary
                                )
                            }
                        }

                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(8.dp),
                            color = AccentAmberContainer.copy(alpha = 0.4f)
                        ) {
                            Text(
                                text = "💡 Pro-Tip: ${if (isHinglish) item.proTipHi else if (isOdia) OdiaTranslations.getBilingualOdia(item.proTipEn, item.proTipHi) else item.proTipEn}",
                                fontSize = 11.sp,
                                color = TextPrimary,
                                modifier = Modifier.padding(8.dp)
                            )
                        }
                    }
                }
            }
        }

        // SECTION 10: MIXED RANDOM QUIZ
        if (currentSection == ImperativePracticeSection.MIXED_QUIZ) {
            val totalQuestions = quizQuestions.size

            if (!quizCompleted) {
                val currentQ = quizQuestions[currentQuestionIndex]
                val selectedOption = userQuizAnswers[currentQuestionIndex]

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, BorderLight),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        // Header & Progress
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Question ${currentQuestionIndex + 1} of $totalQuestions",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = PrimaryBlueDark
                            )
                            Box(
                                modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(PrimaryContainer).padding(horizontal = 8.dp, vertical = 3.dp)
                            ) {
                                Text(
                                    text = currentQ.conceptTag,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = PrimaryBlueDark
                                )
                            }
                        }

                        LinearProgressIndicator(
                            progress = { (currentQuestionIndex + 1).toFloat() / totalQuestions },
                            modifier = Modifier.fillMaxWidth().height(6.dp).clip(RoundedCornerShape(3.dp)),
                            color = PrimaryBlue,
                            trackColor = BorderLight
                        )

                        // Question
                        Text(
                            text = currentQ.questionEn,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        )
                        Text(
                            text = if (isHinglish) currentQ.questionHi else if (isOdia) OdiaTranslations.getTranslation(currentQ.questionEn, currentQ.questionHi) else "",
                            fontSize = 12.sp,
                            color = TextSecondary
                        )

                        // 4 Options
                        currentQ.options.forEachIndexed { optIndex, optText ->
                            val isSelected = selectedOption == optIndex
                            val isCorrect = optIndex == currentQ.correctIndex
                            val btnColor = when {
                                selectedOption == null -> SurfaceLight
                                isSelected && isCorrect -> SuccessContainer
                                isSelected &&!isCorrect -> ErrorContainer
                                optIndex == currentQ.correctIndex -> SuccessContainer.copy(alpha = 0.5f)
                                else -> SurfaceLight
                            }

                            Surface(
                                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).clickable {
                                        if (selectedOption == null) {
                                            userQuizAnswers[currentQuestionIndex] = optIndex
                                        }
                                    },
                                color = btnColor,
                                border = BorderStroke(1.dp, if (isSelected) PrimaryBlue else BorderLight)
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Box(
                                        modifier = Modifier.size(24.dp).clip(CircleShape).background(if (isSelected) PrimaryBlue else BorderLight),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = ('A' + optIndex).toString(),
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = if (isSelected) Color.White else TextPrimary
                                        )
                                    }
                                    Text(
                                        text = optText,
                                        fontSize = 13.sp,
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                        color = TextPrimary
                                    )
                                }
                            }
                        }

                        // Explanation after answer
                        if (selectedOption!= null) {
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(8.dp),
                                color = AccentAmberContainer.copy(alpha = 0.4f),
                                border = BorderStroke(1.dp, AccentAmber.copy(alpha = 0.3f))
                            ) {
                                Text(
                                    text = if (isHinglish) currentQ.explanationHi else if (isOdia) OdiaTranslations.getBilingualOdia(currentQ.explanationEn, currentQ.explanationHi) else currentQ.explanationEn,
                                    fontSize = 11.5.sp,
                                    color = TextPrimary,
                                    modifier = Modifier.padding(10.dp)
                                )
                            }

                            Button(
                                onClick = {
                                    if (currentQuestionIndex < totalQuestions - 1) {
                                        currentQuestionIndex++
                                    } else {
                                        quizCompleted = true
                                    }
                                },
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(10.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue)
                            ) {
                                Text(
                                    text = if (currentQuestionIndex < totalQuestions - 1)
                                        (if (isHinglish) "agla prashn ➔" else if (isOdia) OdiaTranslations.getBilingualOdia("Next Question ➔", "agla prashn ➔") else "Next Question ➔")
                                    else
                                        (if (isHinglish) "skor dekhen 🏆" else if (isOdia) OdiaTranslations.getBilingualOdia("View Final Scorecard 🏆", "skor dekhen 🏆") else "View Final Scorecard 🏆"),
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            }
                        }
                    }
                }
            } else {
                // Quiz Completed Screen
                val score = quizQuestions.indices.count { idx ->
                    userQuizAnswers[idx] == quizQuestions[idx].correctIndex
                }

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, BorderLight),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Text(
                            text = "🎉 Quiz Completed!",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = PrimaryBlueDark
                        )

                        Text(
                            text = "You scored $score / $totalQuestions",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (score >= 8) SuccessGreen else if (score >= 5) AccentAmber else ErrorRed
                        )

                        Text(
                            text = if (score >= 8)
                                "Outstanding! You have mastered Imperatives & Polite Requests!"
                            else
                                "Good attempt! Review the patterns and try again for 100% mastery.",
                            fontSize = 13.sp,
                            color = TextSecondary
                        )

                        Button(
                            onClick = {
                                userQuizAnswers.clear()
                                currentQuestionIndex = 0
                                quizCompleted = false
                            },
                            shape = RoundedCornerShape(10.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue)
                        ) {
                            Icon(imageVector = Icons.Default.Cached, contentDescription = null)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Retake Quiz")
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(28.dp))
    }
}

// ══════════════════════════════════════════════════════════════════════════
// HELPER TAB CHIP
// ══════════════════════════════════════════════════════════════════════════

@Composable
private fun PracticeTabChip(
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
