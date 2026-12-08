package com.example.englishapp.ui.screens

import com.example.englishapp.data.isOdia

import com.example.englishapp.data.LanguageMode

import com.example.englishapp.data.OdiaTranslations

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.Forum
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.englishapp.data.MiniDialogueTurn
import com.example.englishapp.data.NaturalAnswerOption
import com.example.englishapp.data.WhChoiceQuestion
import com.example.englishapp.data.WhComprehensiveQuizQuestion
import com.example.englishapp.data.WhFillBlankQuestion
import com.example.englishapp.data.WhMiniDialogueScenario
import com.example.englishapp.data.WhNaturalAnswerPractice
import com.example.englishapp.data.WhQuestionsPracticeData
import com.example.englishapp.data.WhScrambledQuestion
import com.example.englishapp.data.WhSpotErrorQuestion
import com.example.englishapp.ui.theme.AccentAmber
import com.example.englishapp.ui.theme.AccentAmberContainer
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

enum class WhPracticeSubMode {
    ALL_DRILLS,
    FILL_BLANKS,
    CHOOSE_WH,
    MAKE_QUESTIONS,
    NATURAL_ANSWERS,
    SPOT_ERRORS,
    MINI_DIALOGUES,
    FINAL_TEST
}

@Composable
fun WhPartCContent(
    isHinglish: Boolean,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()
    var selectedSubMode by remember { mutableStateOf(WhPracticeSubMode.ALL_DRILLS) }

    Column(
        modifier = modifier.fillMaxSize().verticalScroll(scrollState).padding(horizontal = 16.dp, vertical = 14.dp)
    ) {
        // Hero Card for Part C
        WhPartCHeroCard(isHinglish = isHinglish)

        Spacer(modifier = Modifier.height(18.dp))

        // SubMode Filter Bar
        PracticeModeFilterBar(
            selectedSubMode = selectedSubMode,
            onModeSelect = { selectedSubMode = it },
            isHinglish = isHinglish
        )

        Spacer(modifier = Modifier.height(18.dp))

        when (selectedSubMode) {
            WhPracticeSubMode.ALL_DRILLS -> {
                // Section 1: Fill in the Blanks
                PracticeSectionHeader(
                    icon = Icons.Default.Edit,
                    iconTint = Color(0xFF2563EB),
                    title = if (isHinglish) "1. rikt sthan bhren (Fill in the Blanks)" else if (isOdia) OdiaTranslations.getBilingualOdia("1. Fill in the Blanks", "1. rikt sthan bhren (Fill in the Blanks)") else "1. Fill in the Blanks",
                    subtitle = if (isHinglish) "sandarbh aur uttar ke aadhar par sahi WH shabd chunen" else if (isOdia) OdiaTranslations.getBilingualOdia("Choose the right question word based on clues", "sandarbh aur uttar ke aadhar par sahi WH shabd chunen") else "Choose the right question word based on clues"
                )
                Spacer(modifier = Modifier.height(10.dp))
                FillInBlanksPracticeComponent(isHinglish = isHinglish)

                Spacer(modifier = Modifier.height(24.dp))

                // Section 2: Choose the Correct WH-Word
                PracticeSectionHeader(
                    icon = Icons.Default.SwapHoriz,
                    iconTint = Color(0xFF059669),
                    title = if (isHinglish) "2. sahi WH-shabd ka chunav (Choose the WH-Word)" else if (isOdia) OdiaTranslations.getBilingualOdia("2. Choose the Correct WH-Word", "2. sahi WH-shabd ka chunav (Choose the WH-Word)") else "2. Choose the Correct WH-Word",
                    subtitle = if (isHinglish) "sthiti aur pristhiti ke anusar steek vikalp pahchanen" else if (isOdia) OdiaTranslations.getBilingualOdia("Pick the best question word for each real-life scenario", "sthiti aur pristhiti ke anusar steek vikalp pahchanen") else "Pick the best question word for each real-life scenario"
                )
                Spacer(modifier = Modifier.height(10.dp))
                ChoiceQuestionsComponent(isHinglish = isHinglish)

                Spacer(modifier = Modifier.height(24.dp))

                // Section 3: Make Questions (Scrambled Builder)
                PracticeSectionHeader(
                    icon = Icons.Default.Psychology,
                    iconTint = Color(0xFF7C3AED),
                    title = if (isHinglish) "3. sawal bnaen (Make Questions Builder)" else if (isOdia) OdiaTranslations.getBilingualOdia("3. Make Questions (Sentence Builder)", "3. sawal bnaen (Make Questions Builder)") else "3. Make Questions (Sentence Builder)",
                    subtitle = if (isHinglish) "shabdon ko sahi kram mein vyavasthit karke prashn taiyar karein" else if (isOdia) OdiaTranslations.getBilingualOdia("Tap words in proper grammatical order to form the question", "shabdon ko sahi kram mein vyavasthit karke prashn taiyar karein") else "Tap words in proper grammatical order to form the question"
                )
                Spacer(modifier = Modifier.height(10.dp))
                ScrambledQuestionsComponent(isHinglish = isHinglish)

                Spacer(modifier = Modifier.height(24.dp))

                // Section 4: Practice Natural Answers
                PracticeSectionHeader(
                    icon = Icons.Default.RecordVoiceOver,
                    iconTint = Color(0xFFD97706),
                    title = if (isHinglish) "4. svabhavik uttar abhyas (Natural Answers)" else if (isOdia) OdiaTranslations.getBilingualOdia("4. Practice Giving Natural Answers", "4. svabhavik uttar abhyas (Natural Answers)") else "4. Practice Giving Natural Answers",
                    subtitle = if (isHinglish) "robotik uttron se bchen aur dharaprvah bolchal seekhen" else if (isOdia) OdiaTranslations.getBilingualOdia("Speak like native speakers with crisp, spoken replies", "robotik uttron se bchen aur dharaprvah bolchal seekhen") else "Speak like native speakers with crisp, spoken replies"
                )
                Spacer(modifier = Modifier.height(10.dp))
                NaturalAnswerPracticeComponent(isHinglish = isHinglish)

                Spacer(modifier = Modifier.height(24.dp))

                // Section 5: Spot and Correct Mistakes
                PracticeSectionHeader(
                    icon = Icons.Default.ErrorOutline,
                    iconTint = Color(0xFFDC2626),
                    title = if (isHinglish) "5. galtiyan sudharen (Correct the Mistakes)" else if (isOdia) OdiaTranslations.getBilingualOdia("5. Spot and Correct Mistakes", "5. galtiyan sudharen (Correct the Mistakes)") else "5. Spot and Correct Mistakes",
                    subtitle = if (isHinglish) "aksar hone valee 5 badi vyakaran trutiyon ko theek karein" else if (isOdia) OdiaTranslations.getBilingualOdia("Identify and fix common spoken English question blunders", "aksar hone valee 5 badi vyakaran trutiyon ko theek karein") else "Identify and fix common spoken English question blunders"
                )
                Spacer(modifier = Modifier.height(10.dp))
                SpotErrorsComponent(isHinglish = isHinglish)

                Spacer(modifier = Modifier.height(24.dp))

                // Section 6: Mini Dialogues
                PracticeSectionHeader(
                    icon = Icons.Default.Forum,
                    iconTint = Color(0xFF0284C7),
                    title = if (isHinglish) "6. minee batcheet (Real-Life Mini Dialogues)" else if (isOdia) OdiaTranslations.getBilingualOdia("6. Real-Life Mini Conversations", "6. minee batcheet (Real-Life Mini Dialogues)") else "6. Real-Life Mini Conversations",
                    subtitle = if (isHinglish) "kaiphe, hotal, shoping aur klinik ke jeevant sanvad poore karein" else if (isOdia) OdiaTranslations.getBilingualOdia("Complete real dialogues at cafe, hotel, clinic & stores", "kaiphe, hotal, shoping aur klinik ke jeevant sanvad poore karein") else "Complete real dialogues at cafe, hotel, clinic & stores"
                )
                Spacer(modifier = Modifier.height(10.dp))
                MiniDialoguesComponent(isHinglish = isHinglish)

                Spacer(modifier = Modifier.height(24.dp))

                // Section 7: Final Test
                PracticeSectionHeader(
                    icon = Icons.Default.EmojiEvents,
                    iconTint = AccentAmber,
                    title = if (isHinglish) "7. antim sanpreshan test (Final Communication Test)" else if (isOdia) OdiaTranslations.getBilingualOdia("7. Final Communication Test", "7. antim sanpreshan test (Final Communication Test)") else "7. Final Communication Test",
                    subtitle = if (isHinglish) "sanpoorn WH-parivaar ka mastar moolyankan" else if (isOdia) OdiaTranslations.getBilingualOdia("Comprehensive test across all question structures & nuances", "sanpoorn WH-parivaar ka mastar moolyankan") else "Comprehensive test across all question structures & nuances"
                )
                Spacer(modifier = Modifier.height(10.dp))
                FinalCommunicationTestComponent(isHinglish = isHinglish)
            }

            WhPracticeSubMode.FILL_BLANKS -> {
                FillInBlanksPracticeComponent(isHinglish = isHinglish)
            }
            WhPracticeSubMode.CHOOSE_WH -> {
                ChoiceQuestionsComponent(isHinglish = isHinglish)
            }
            WhPracticeSubMode.MAKE_QUESTIONS -> {
                ScrambledQuestionsComponent(isHinglish = isHinglish)
            }
            WhPracticeSubMode.NATURAL_ANSWERS -> {
                NaturalAnswerPracticeComponent(isHinglish = isHinglish)
            }
            WhPracticeSubMode.SPOT_ERRORS -> {
                SpotErrorsComponent(isHinglish = isHinglish)
            }
            WhPracticeSubMode.MINI_DIALOGUES -> {
                MiniDialoguesComponent(isHinglish = isHinglish)
            }
            WhPracticeSubMode.FINAL_TEST -> {
                FinalCommunicationTestComponent(isHinglish = isHinglish)
            }
        }

        Spacer(modifier = Modifier.height(28.dp))
    }
}

@Composable
private fun WhPartCHeroCard(isHinglish: Boolean) {
    Card(
        modifier = Modifier.fillMaxWidth().testTag("wh_part_c_hero_card"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFF0FDF4)
        ),
        border = BorderStroke(1.dp, Color(0xFFBBF7D0))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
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
                        modifier = Modifier.size(38.dp).clip(CircleShape).background(Color(0xFF16A34A)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Quiz,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(22.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Column {
                        Text(
                            text = if (isHinglish) "Part C • abhyas evam sanvad (Practice & Speaking)" else if (isOdia) OdiaTranslations.getBilingualOdia("Part C • Practice & Communication", "Part C • abhyas evam sanvad (Practice & Speaking)") else "Part C • Practice & Communication",
                            fontSize = 15.5.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF15803D)
                        )
                        Text(
                            text = if (isHinglish) "intraiktiv prashn, sanvad evam mastar test" else if (isOdia) OdiaTranslations.getBilingualOdia("Interactive drills, roleplays & master quiz", "intraiktiv prashn, sanvad evam mastar test") else "Interactive drills, roleplays & master quiz",
                            fontSize = 12.sp,
                            color = Color(0xFF166534)
                        )
                    }
                }

                Box(
                    modifier = Modifier.clip(RoundedCornerShape(8.dp)).background(Color.White).padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = if (isHinglish) "7 abhyas mod" else if (isOdia) OdiaTranslations.getBilingualOdia("7 Drill Modes", "7 abhyas mod") else "7 Drill Modes",
                        fontSize = 10.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF16A34A),
                        maxLines = 1
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = if (isHinglish) {
                "jnyan tab tak kaam nahi aata jab tak Aap Use bolakar ya abhyas karke pakka n kar len. yahan diye gaye drils Aapko vastvik jeevan mein sahajta se sawal poochhne aur jawab dene mein pooree tarah saksham bnaenge."
            } else if (isOdia) {
                OdiaTranslations.getBilingualOdia("Practice transforms theoretical knowledge into instant, confident speaking skills. Master real-life question forming, crisp responses, dialogue completions, and spot common errors.", "jnyan tab tak kaam nahi aata jab tak Aap Use bolakar ya abhyas karke pakka n kar len. yahan diye gaye drils Aapko vastvik jeevan mein sahajta se sawal poochhne aur jawab dene mein pooree tarah saksham bnaenge.")
            } else {
                "Practice transforms theoretical knowledge into instant, confident speaking skills. Master real-life question forming, crisp responses, dialogue completions, and spot common errors."
            },
                fontSize = 13.sp,
                lineHeight = 19.sp,
                color = TextPrimary
            )
        }
    }
}

@Composable
private fun PracticeModeFilterBar(
    selectedSubMode: WhPracticeSubMode,
    onModeSelect: (WhPracticeSubMode) -> Unit,
    isHinglish: Boolean
) {
    Row(
        modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        PracticeFilterPill(
            title = if (isHinglish) "Sabhi abhyas (All)" else if (isOdia) OdiaTranslations.getBilingualOdia("All Drills", "Sabhi abhyas (All)") else "All Drills",
            isSelected = selectedSubMode == WhPracticeSubMode.ALL_DRILLS,
            onClick = { onModeSelect(WhPracticeSubMode.ALL_DRILLS) },
            testTag = "drill_filter_all"
        )
        PracticeFilterPill(
            title = if (isHinglish) "rikt sthan (Blanks)" else if (isOdia) OdiaTranslations.getBilingualOdia("Fill Blanks", "rikt sthan (Blanks)") else "Fill Blanks",
            isSelected = selectedSubMode == WhPracticeSubMode.FILL_BLANKS,
            onClick = { onModeSelect(WhPracticeSubMode.FILL_BLANKS) },
            testTag = "drill_filter_fib"
        )
        PracticeFilterPill(
            title = if (isHinglish) "WH chunav (Choose)" else if (isOdia) OdiaTranslations.getBilingualOdia("Choose WH", "WH chunav (Choose)") else "Choose WH",
            isSelected = selectedSubMode == WhPracticeSubMode.CHOOSE_WH,
            onClick = { onModeSelect(WhPracticeSubMode.CHOOSE_WH) },
            testTag = "drill_filter_choose"
        )
        PracticeFilterPill(
            title = if (isHinglish) "sawal bnaen (Builder)" else if (isOdia) OdiaTranslations.getBilingualOdia("Make Questions", "sawal bnaen (Builder)") else "Make Questions",
            isSelected = selectedSubMode == WhPracticeSubMode.MAKE_QUESTIONS,
            onClick = { onModeSelect(WhPracticeSubMode.MAKE_QUESTIONS) },
            testTag = "drill_filter_builder"
        )
        PracticeFilterPill(
            title = if (isHinglish) "svabhavik uttar (Answers)" else if (isOdia) OdiaTranslations.getBilingualOdia("Natural Answers", "svabhavik uttar (Answers)") else "Natural Answers",
            isSelected = selectedSubMode == WhPracticeSubMode.NATURAL_ANSWERS,
            onClick = { onModeSelect(WhPracticeSubMode.NATURAL_ANSWERS) },
            testTag = "drill_filter_answers"
        )
        PracticeFilterPill(
            title = if (isHinglish) "galtiyan sudharen (Errors)" else if (isOdia) OdiaTranslations.getBilingualOdia("Spot Errors", "galtiyan sudharen (Errors)") else "Spot Errors",
            isSelected = selectedSubMode == WhPracticeSubMode.SPOT_ERRORS,
            onClick = { onModeSelect(WhPracticeSubMode.SPOT_ERRORS) },
            testTag = "drill_filter_errors"
        )
        PracticeFilterPill(
            title = if (isHinglish) "sanvad (Dialogues)" else if (isOdia) OdiaTranslations.getBilingualOdia("Mini Dialogues", "sanvad (Dialogues)") else "Mini Dialogues",
            isSelected = selectedSubMode == WhPracticeSubMode.MINI_DIALOGUES,
            onClick = { onModeSelect(WhPracticeSubMode.MINI_DIALOGUES) },
            testTag = "drill_filter_dialogues"
        )
        PracticeFilterPill(
            title = if (isHinglish) "phainal test (Final Test)" else if (isOdia) OdiaTranslations.getBilingualOdia("Final Test", "phainal test (Final Test)") else "Final Test",
            isSelected = selectedSubMode == WhPracticeSubMode.FINAL_TEST,
            onClick = { onModeSelect(WhPracticeSubMode.FINAL_TEST) },
            testTag = "drill_filter_test"
        )
    }
}

@Composable
private fun PracticeFilterPill(
    title: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    testTag: String
) {
    val bg = if (isSelected) PrimaryBlue else Color(0xFFF1F5F9)
    val textColor = if (isSelected) Color.White else TextPrimary
    val border = if (isSelected) PrimaryBlue else Color(0xFFE2E8F0)

    Box(
        modifier = Modifier.testTag(testTag).clip(RoundedCornerShape(20.dp)).background(bg).border(1.dp, border, RoundedCornerShape(20.dp)).clickable { onClick() }.padding(horizontal = 12.dp, vertical = 7.dp)
    ) {
        Text(
            text = title,
            fontSize = 12.sp,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
            color = textColor,
            maxLines = 1
        )
    }
}

@Composable
private fun PracticeSectionHeader(
    icon: ImageVector,
    iconTint: Color,
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = iconTint,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = title,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )
        }
        Text(
            text = subtitle,
            fontSize = 11.5.sp,
            color = TextMuted,
            modifier = Modifier.padding(start = 28.dp, top = 2.dp)
        )
    }
}

/* ========================================================================= */
/* 1. FILL IN THE BLANKS COMPONENT                                           */
/* ========================================================================= */

@Composable
private fun FillInBlanksPracticeComponent(isHinglish: Boolean) {
    val questions = WhQuestionsPracticeData.fillInBlanksList
    val selectedAnswers = remember { mutableStateMapOf<String, Int>() }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        questions.forEachIndexed { index, question ->
            val userPick = selectedAnswers[question.id]
            val isAnswered = userPick!= null
            val isCorrect = userPick == question.correctIndex

            Card(
                modifier = Modifier.fillMaxWidth().testTag("fib_card_${question.id}"),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                border = BorderStroke(
                    1.dp,
                    if (isAnswered) {
                        if (isCorrect) SuccessGreen.copy(alpha = 0.5f) else ErrorRed.copy(alpha = 0.5f)
                    } else MaterialTheme.colorScheme.outlineVariant
                )
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    // Category & Counter Row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Question ${index + 1} of ${questions.size}",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = PrimaryBlue
                        )
                        Box(
                            modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(Color(0xFFF1F5F9)).padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = question.category,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Medium,
                                color = TextSecondary
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = question.sentenceWithBlank,
                        fontSize = 14.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary,
                        lineHeight = 20.sp
                    )

                    Text(
                        text = if (isHinglish) question.hindiMeaning else if (isOdia) OdiaTranslations.getBilingualOdia("", question.hindiMeaning) else "",
                        fontSize = 12.sp,
                        color = TextMuted,
                        modifier = Modifier.padding(top = 2.dp)
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = "💡 ${question.answerHint}",
                        fontSize = 11.5.sp,
                        color = Color(0xFF0284C7),
                        fontWeight = FontWeight.Medium
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    // Options Grid/Row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        question.options.forEachIndexed { optIndex, optionText ->
                            val isThisSelected = userPick == optIndex
                            val isThisCorrect = question.correctIndex == optIndex

                            val buttonBg = when {!isAnswered -> Color(0xFFF8FAFC)
                                isThisSelected && isThisCorrect -> Color(0xFFDCFCE7)
                                isThisSelected &&!isThisCorrect -> Color(0xFFFEE2E2)
                                isThisCorrect -> Color(0xFFDCFCE7)
                                else -> Color(0xFFF8FAFC)
                            }

                            val borderCol = when {!isAnswered -> Color(0xFFE2E8F0)
                                isThisSelected && isThisCorrect -> Color(0xFF16A34A)
                                isThisSelected &&!isThisCorrect -> Color(0xFFDC2626)
                                isThisCorrect -> Color(0xFF16A34A)
                                else -> Color(0xFFE2E8F0)
                            }

                            val textCol = when {!isAnswered -> TextPrimary
                                isThisSelected && isThisCorrect -> Color(0xFF15803D)
                                isThisSelected &&!isThisCorrect -> Color(0xFFB91C1C)
                                isThisCorrect -> Color(0xFF15803D)
                                else -> TextMuted
                            }

                            Box(
                                modifier = Modifier.weight(1f).clip(RoundedCornerShape(8.dp)).background(buttonBg).border(1.dp, borderCol, RoundedCornerShape(8.dp)).clickable(enabled =!isAnswered) {
                                        selectedAnswers[question.id] = optIndex
                                    }.padding(vertical = 10.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = optionText,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = textCol,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }

                    // Explanation Feedback
                    if (isAnswered) {
                        Spacer(modifier = Modifier.height(10.dp))
                        Box(
                            modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(if (isCorrect) Color(0xFFF0FDF4) else Color(0xFFFEF2F2)).border(
                                    1.dp,
                                    if (isCorrect) Color(0xFFBBF7D0) else Color(0xFFFECACA),
                                    RoundedCornerShape(8.dp)
                                ).padding(10.dp)
                        ) {
                            Column {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = if (isCorrect) Icons.Default.CheckCircle else Icons.Default.ErrorOutline,
                                        contentDescription = null,
                                        tint = if (isCorrect) SuccessGreen else ErrorRed,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = if (isCorrect) (if (isHinglish) "bilkul sahi! (Correct)" else if (isOdia) OdiaTranslations.getBilingualOdia("Correct!", "bilkul sahi! (Correct)") else "Correct!") else (if (isHinglish) "galat! (Incorrect)" else if (isOdia) OdiaTranslations.getBilingualOdia("Incorrect!", "galat! (Incorrect)") else "Incorrect!"),
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (isCorrect) Color(0xFF15803D) else Color(0xFF991B1B)
                                    )
                                }
                                Spacer(modifier = Modifier.height(3.dp))
                                Text(
                                    text = if (isHinglish) question.explanationHi else if (isOdia) OdiaTranslations.getBilingualOdia(question.explanationEn, question.explanationHi) else question.explanationEn,
                                    fontSize = 11.5.sp,
                                    color = TextSecondary,
                                    lineHeight = 16.sp
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

/* ========================================================================= */
/* 2. CHOOSE THE CORRECT WH-WORD COMPONENT                                   */
/* ========================================================================= */

@Composable
private fun ChoiceQuestionsComponent(isHinglish: Boolean) {
    val questions = WhQuestionsPracticeData.choiceQuestionsList
    val selectedChoices = remember { mutableStateMapOf<String, Int>() }

    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        questions.forEachIndexed { index, question ->
            val userPick = selectedChoices[question.id]
            val isAnswered = userPick!= null
            val isCorrect = userPick == question.correctIndex

            Card(
                modifier = Modifier.fillMaxWidth().testTag("choice_card_${question.id}"),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Scenario ${index + 1}",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF059669)
                        )
                        Box(
                            modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(Color(0xFFECFDF5)).padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = question.contextClue,
                                fontSize = 9.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF059669)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = if (isHinglish) question.scenarioHi else if (isOdia) OdiaTranslations.getBilingualOdia(question.scenarioEn, question.scenarioHi) else question.scenarioEn,
                        fontSize = 13.5.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = TextPrimary,
                        lineHeight = 19.sp
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = if (isHinglish) "Aap kaun sa sawal poochhenge?" else if (isOdia) OdiaTranslations.getBilingualOdia("Which question should you ask?", "Aap kaun sa sawal poochhenge?") else "Which question should you ask?",
                        fontSize = 11.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextMuted
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    question.options.forEachIndexed { optIndex, optText ->
                        val isThisSelected = userPick == optIndex
                        val isThisCorrect = question.correctIndex == optIndex

                        val bg = when {!isAnswered -> Color(0xFFF8FAFC)
                            isThisSelected && isThisCorrect -> Color(0xFFDCFCE7)
                            isThisSelected &&!isThisCorrect -> Color(0xFFFEE2E2)
                            isThisCorrect -> Color(0xFFDCFCE7)
                            else -> Color(0xFFF8FAFC)
                        }

                        val border = when {!isAnswered -> Color(0xFFE2E8F0)
                            isThisSelected && isThisCorrect -> Color(0xFF16A34A)
                            isThisSelected &&!isThisCorrect -> Color(0xFFDC2626)
                            isThisCorrect -> Color(0xFF16A34A)
                            else -> Color(0xFFE2E8F0)
                        }

                        Box(
                            modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(bg).border(1.dp, border, RoundedCornerShape(8.dp)).clickable(enabled =!isAnswered) {
                                    selectedChoices[question.id] = optIndex
                                }.padding(horizontal = 12.dp, vertical = 8.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier.size(20.dp).clip(CircleShape).background(if (isThisSelected) (if (isThisCorrect) Color(0xFF16A34A) else Color(0xFFDC2626)) else Color(0xFFCBD5E1)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = "${'A' + optIndex}",
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.White
                                    )
                                }
                                Spacer(modifier = Modifier.width(10.dp))
                                Text(
                                    text = optText,
                                    fontSize = 13.sp,
                                    fontWeight = if (isThisSelected || (isAnswered && isThisCorrect)) FontWeight.Bold else FontWeight.Normal,
                                    color = TextPrimary
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                    }

                    if (isAnswered) {
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = if (isHinglish) question.explanationHi else if (isOdia) OdiaTranslations.getBilingualOdia(question.explanationEn, question.explanationHi) else question.explanationEn,
                            fontSize = 11.5.sp,
                            color = if (isCorrect) Color(0xFF15803D) else Color(0xFF991B1B),
                            lineHeight = 16.sp
                        )
                    }
                }
            }
        }
    }
}

/* ========================================================================= */
/* 3. SCRAMBLED QUESTIONS BUILDER COMPONENT                                  */
/* ========================================================================= */

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ScrambledQuestionsComponent(isHinglish: Boolean) {
    val scrambledItems = WhQuestionsPracticeData.scrambledQuestionsList

    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        scrambledItems.forEachIndexed { index, item ->
            var userWords by remember(item.id) { mutableStateOf(listOf<String>()) }
            var availableWords by remember(item.id) { mutableStateOf(item.scrambledWords) }
            val isComplete = userWords.size == item.correctOrder.size
            val isCorrect = userWords == item.correctOrder

            Card(
                modifier = Modifier.fillMaxWidth().testTag("scramble_card_${item.id}"),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                border = BorderStroke(
                    1.dp,
                    if (isComplete) {
                        if (isCorrect) SuccessGreen.copy(alpha = 0.5f) else ErrorRed.copy(alpha = 0.5f)
                    } else MaterialTheme.colorScheme.outlineVariant
                )
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Builder ${index + 1}",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF7C3AED)
                        )
                        Box(
                            modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(Color(0xFFF5F3FF)).padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = item.structureTag,
                                fontSize = 9.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF7C3AED)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = if (isHinglish) item.promptHi else if (isOdia) OdiaTranslations.getBilingualOdia(item.promptEn, item.promptHi) else item.promptEn,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = TextPrimary
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    // Construction Area (User sentence so far)
                    Box(
                        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).background(Color(0xFFF8FAFC)).border(
                                1.dp,
                                if (isComplete) {
                                    if (isCorrect) Color(0xFF16A34A) else Color(0xFFDC2626)
                                } else Color(0xFFCBD5E1),
                                RoundedCornerShape(10.dp)
                            ).padding(10.dp)
                    ) {
                        if (userWords.isEmpty()) {
                            Text(
                                text = if (isHinglish) "neeche diye gaye shabdon ko chhookar sahi kram mein joden..." else if (isOdia) OdiaTranslations.getBilingualOdia("Tap the word chips below in correct order...", "neeche diye gaye shabdon ko chhookar sahi kram mein joden...") else "Tap the word chips below in correct order...",
                                fontSize = 12.sp,
                                color = TextMuted,
                                fontStyle = androidx.compose.ui.text.font.FontStyle.Italic
                            )
                        } else {
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                userWords.forEachIndexed { wordIdx, word ->
                                    Box(
                                        modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(PrimaryBlue).clickable {
                                                // Remove word back to available
                                                val wordToRemove = userWords[wordIdx]
                                                userWords = userWords.filterIndexed { i, _ -> i!= wordIdx }
                                                availableWords = availableWords + wordToRemove
                                            }.padding(horizontal = 8.dp, vertical = 4.dp)
                                    ) {
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Text(
                                                text = word,
                                                fontSize = 12.5.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = Color.White
                                            )
                                            Spacer(modifier = Modifier.width(4.dp))
                                            Icon(
                                                imageVector = Icons.Default.Close,
                                                contentDescription = "Remove",
                                                tint = Color.White.copy(alpha = 0.8f),
                                                modifier = Modifier.size(12.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Available word chips
                    if (availableWords.isNotEmpty()) {
                        Text(
                            text = if (isHinglish) "upalabdh shabd:" else if (isOdia) OdiaTranslations.getBilingualOdia("Available Words:", "upalabdh shabd:") else "Available Words:",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextMuted
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            availableWords.forEachIndexed { availIdx, word ->
                                Box(
                                    modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(Color(0xFFEDE9FE)).border(1.dp, Color(0xFFDDD6FE), RoundedCornerShape(6.dp)).clickable {
                                            // Add to user words
                                            userWords = userWords + word
                                            availableWords = availableWords.filterIndexed { i, _ -> i!= availIdx }
                                        }.padding(horizontal = 10.dp, vertical = 6.dp)
                                ) {
                                    Text(
                                        text = word,
                                        fontSize = 12.5.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = Color(0xFF5B21B6)
                                    )
                                }
                            }
                        }
                    }

                    // Reset button & Feedback
                    if (userWords.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            OutlinedButton(
                                onClick = {
                                    userWords = emptyList()
                                    availableWords = item.scrambledWords
                                },
                                shape = RoundedCornerShape(8.dp),
                                modifier = Modifier.heightIn(min = 32.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Refresh,
                                    contentDescription = null,
                                    modifier = Modifier.size(14.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = if (isHinglish) "reeset karein" else if (isOdia) OdiaTranslations.getBilingualOdia("Reset", "reeset karein") else "Reset",
                                    fontSize = 11.sp
                                )
                            }

                            if (isComplete) {
                                Text(
                                    text = if (isCorrect) (if (isHinglish) "✅ sahi sanrachna!" else if (isOdia) OdiaTranslations.getBilingualOdia("✅ Correct Structure!", "✅ sahi sanrachna!") else "✅ Correct Structure!") else (if (isHinglish) "❌ galat kram" else if (isOdia) OdiaTranslations.getBilingualOdia("❌ Incorrect Order", "❌ galat kram") else "❌ Incorrect Order"),
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isCorrect) Color(0xFF15803D) else Color(0xFFDC2626)
                                )
                            }
                        }
                    }

                    if (isComplete && isCorrect) {
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "💡 ${item.fullSentence}" + if (isHinglish) " (${item.hindiMeaning})" else if (isOdia) " (${OdiaTranslations.getBilingualOdia("", item.hindiMeaning)})" else "",
                            fontSize = 11.5.sp,
                            color = Color(0xFF15803D),
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }
        }
    }
}

/* ========================================================================= */
/* 4. NATURAL SHORT ANSWERS PRACTICE                                         */
/* ========================================================================= */

@Composable
private fun NaturalAnswerPracticeComponent(isHinglish: Boolean) {
    val items = WhQuestionsPracticeData.naturalAnswerList

    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        items.forEachIndexed { index, item ->
            var chosenOption by remember(item.id) { mutableStateOf<Int?>(null) }

            Card(
                modifier = Modifier.fillMaxWidth().testTag("natural_ans_card_${item.id}"),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(
                        text = "Real Dialogue ${index + 1}",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFD97706)
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = "❓ Question: \"${item.questionEn}\"",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                    Text(
                        text = if (isHinglish) item.questionHi else if (isOdia) OdiaTranslations.getTranslation("", item.questionHi) else "",
                        fontSize = 11.5.sp,
                        color = TextMuted
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = "📍 Context: ${item.scenario}",
                        fontSize = 11.sp,
                        color = TextSecondary
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = if (isHinglish) "sabse svabhavik uttar chunen (Pick the most natural response):" else if (isOdia) OdiaTranslations.getBilingualOdia("Pick the most natural spoken response:", "sabse svabhavik uttar chunen (Pick the most natural response):") else "Pick the most natural spoken response:",
                        fontSize = 11.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextMuted
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    item.options.forEachIndexed { optIdx, opt ->
                        val isPicked = chosenOption == optIdx
                        val isAnswered = chosenOption!= null

                        val bg = when {!isAnswered -> Color(0xFFF8FAFC)
                            isPicked && opt.isNatural -> Color(0xFFDCFCE7)
                            isPicked &&!opt.isNatural -> Color(0xFFFFFBEB)
                            opt.isNatural -> Color(0xFFDCFCE7)
                            else -> Color(0xFFF8FAFC)
                        }

                        val border = when {!isAnswered -> Color(0xFFE2E8F0)
                            isPicked && opt.isNatural -> Color(0xFF16A34A)
                            isPicked &&!opt.isNatural -> Color(0xFFD97706)
                            opt.isNatural -> Color(0xFF16A34A)
                            else -> Color(0xFFE2E8F0)
                        }

                        Box(
                            modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(bg).border(1.dp, border, RoundedCornerShape(8.dp)).clickable { chosenOption = optIdx }.padding(10.dp)
                        ) {
                            Column {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        text = if (opt.isNatural) "🗣️ Natural" else "🤖 Too Stiff / Robotic",
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (opt.isNatural) Color(0xFF15803D) else Color(0xFFB45309)
                                    )
                                }
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = "\"${opt.text}\"",
                                    fontSize = 12.5.sp,
                                    fontWeight = if (opt.isNatural) FontWeight.Bold else FontWeight.Normal,
                                    color = TextPrimary
                                )

                                if (isAnswered) {
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = opt.feedback,
                                        fontSize = 10.5.sp,
                                        color = if (opt.isNatural) Color(0xFF166534) else Color(0xFF92400E)
                                    )
                                }
                            }
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                    }

                    if (chosenOption!= null) {
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = if (isHinglish) item.explanationHi else if (isOdia) OdiaTranslations.getBilingualOdia(item.explanationEn, item.explanationHi) else item.explanationEn,
                            fontSize = 11.sp,
                            color = PrimaryBlue,
                            lineHeight = 15.sp
                        )
                    }
                }
            }
        }
    }
}

/* ========================================================================= */
/* 5. SPOT AND CORRECT THE MISTAKES                                          */
/* ========================================================================= */

@Composable
private fun SpotErrorsComponent(isHinglish: Boolean) {
    val errorItems = WhQuestionsPracticeData.spotErrorsList
    val pickedCorrections = remember { mutableStateMapOf<String, Int>() }

    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        errorItems.forEachIndexed { index, item ->
            val userPick = pickedCorrections[item.id]
            val isAnswered = userPick!= null
            val isCorrect = userPick == item.correctIndex

            Card(
                modifier = Modifier.fillMaxWidth().testTag("error_card_${item.id}"),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(
                        text = "Mistake #${index + 1}",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFDC2626)
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    // Erroneous Sentence Box
                    Box(
                        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(Color(0xFFFEF2F2)).border(1.dp, Color(0xFFFECACA), RoundedCornerShape(8.dp)).padding(10.dp)
                    ) {
                        Column {
                            Text(
                                text = "❌ " + item.wrongSentence,
                                fontSize = 13.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFFB91C1C)
                            )
                            Text(
                                text = if (isHinglish) "arth: " + item.hindiMeaning else if (isOdia) "ଅର୍ଥ: " + OdiaTranslations.getBilingualOdia("", item.hindiMeaning) else "",
                                fontSize = 11.5.sp,
                                color = Color(0xFF7F1D1D)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = if (isHinglish) "sahi vaky chunen (Select the correct version):" else if (isOdia) OdiaTranslations.getBilingualOdia("Select the correct sentence:", "sahi vaky chunen (Select the correct version):") else "Select the correct sentence:",
                        fontSize = 11.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextMuted
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    item.options.forEachIndexed { optIdx, optText ->
                        val isThisSelected = userPick == optIdx
                        val isThisCorrect = item.correctIndex == optIdx

                        val bg = when {!isAnswered -> Color(0xFFF8FAFC)
                            isThisSelected && isThisCorrect -> Color(0xFFDCFCE7)
                            isThisSelected &&!isThisCorrect -> Color(0xFFFEE2E2)
                            isThisCorrect -> Color(0xFFDCFCE7)
                            else -> Color(0xFFF8FAFC)
                        }

                        val border = when {!isAnswered -> Color(0xFFE2E8F0)
                            isThisSelected && isThisCorrect -> Color(0xFF16A34A)
                            isThisSelected &&!isThisCorrect -> Color(0xFFDC2626)
                            isThisCorrect -> Color(0xFF16A34A)
                            else -> Color(0xFFE2E8F0)
                        }

                        Box(
                            modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(bg).border(1.dp, border, RoundedCornerShape(8.dp)).clickable(enabled =!isAnswered) {
                                    pickedCorrections[item.id] = optIdx
                                }.padding(horizontal = 12.dp, vertical = 8.dp)
                        ) {
                            Text(
                                text = optText,
                                fontSize = 12.5.sp,
                                fontWeight = if (isThisCorrect && isAnswered) FontWeight.Bold else FontWeight.Medium,
                                color = TextPrimary
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                    }

                    if (isAnswered) {
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "💡 " + if (isHinglish) item.ruleExplainedHi else if (isOdia) OdiaTranslations.getBilingualOdia(item.ruleExplainedEn, item.ruleExplainedHi) else item.ruleExplainedEn,
                            fontSize = 11.sp,
                            color = Color(0xFF0D9488),
                            fontWeight = FontWeight.Medium,
                            lineHeight = 15.sp
                        )
                    }
                }
            }
        }
    }
}

/* ========================================================================= */
/* 6. MINI CONVERSATIONS / ROLEPLAY                                          */
/* ========================================================================= */

@Composable
private fun MiniDialoguesComponent(isHinglish: Boolean) {
    val dialogues = WhQuestionsPracticeData.miniDialoguesList
    val userSelections = remember { mutableStateMapOf<String, Int>() }

    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        dialogues.forEachIndexed { index, scenario ->
            val userPick = userSelections[scenario.id]
            val isAnswered = userPick!= null
            val isCorrect = userPick == scenario.correctUserOptionIndex

            Card(
                modifier = Modifier.fillMaxWidth().testTag("dialogue_card_${scenario.id}"),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    // Header
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier.size(32.dp).clip(CircleShape).background(scenario.badgeBg),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = scenario.icon,
                                    contentDescription = null,
                                    tint = scenario.badgeColor,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            Column {
                                Text(
                                    text = scenario.title,
                                    fontSize = 13.5.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = TextPrimary
                                )
                                Text(
                                    text = if (isHinglish) scenario.situationHi else if (isOdia) OdiaTranslations.getBilingualOdia(scenario.situationEn, scenario.situationHi) else scenario.situationEn,
                                    fontSize = 10.5.sp,
                                    color = TextMuted
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Dialogue Bubbles
                    scenario.dialogueTurns.forEach { turn ->
                        if (turn.isUserTurn) {
                            // User Turn Box
                            Box(
                                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).background(Color(0xFFEFF6FF)).border(1.dp, Color(0xFFBFDBFE), RoundedCornerShape(10.dp)).padding(10.dp)
                            ) {
                                Column {
                                    Text(
                                        text = "👤 " + turn.speaker + ":",
                                        fontSize = 11.5.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFF1D4ED8)
                                    )
                                    Spacer(modifier = Modifier.height(2.dp))
                                    if (isAnswered) {
                                        Text(
                                            text = "\"${scenario.userOptions[userPick]}\"",
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = if (isCorrect) Color(0xFF15803D) else Color(0xFFB91C1C)
                                        )
                                    } else {
                                        Text(
                                            text = if (isHinglish) "neeche diye gaye vikalpon mein se sabse upyukt sawal chunen..." else if (isOdia) OdiaTranslations.getBilingualOdia("Choose the most appropriate question below to reply...", "neeche diye gaye vikalpon mein se sabse upyukt sawal chunen...") else "Choose the most appropriate question below to reply...",
                                            fontSize = 12.sp,
                                            color = TextMuted,
                                            fontStyle = androidx.compose.ui.text.font.FontStyle.Italic
                                        )
                                    }
                                }
                            }
                        } else {
                            // Other Speaker Box
                            Box(
                                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).background(Color(0xFFF8FAFC)).border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(10.dp)).padding(10.dp)
                            ) {
                                Column {
                                    Text(
                                        text = "🗣️ " + turn.speaker + ":",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = TextSecondary
                                    )
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(
                                        text = "\"${turn.text}\"",
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = TextPrimary
                                    )
                                    Text(
                                        text = if (isOdia) OdiaTranslations.getTranslation(turn.text, turn.hindi) else turn.hindi,
                                        fontSize = 11.sp,
                                        color = TextMuted
                                    )
                                }
                            }
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                    }

                    // Options for user to tap
                    if (!isAnswered) {
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = if (isHinglish) "sanvad poora karne ke liye chunen:" else if (isOdia) OdiaTranslations.getBilingualOdia("Choose to complete dialogue:", "sanvad poora karne ke liye chunen:") else "Choose to complete dialogue:",
                            fontSize = 11.5.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextMuted
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        scenario.userOptions.forEachIndexed { optIdx, optText ->
                            Box(
                                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(Color(0xFFF1F5F9)).border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(8.dp)).clickable { userSelections[scenario.id] = optIdx }.padding(horizontal = 10.dp, vertical = 8.dp)
                            ) {
                                Text(
                                    text = optText,
                                    fontSize = 12.5.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = TextPrimary
                                )
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                        }
                    } else {
                        // Takeaway
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "💡 " + if (isHinglish) scenario.takeAwayHi else if (isOdia) OdiaTranslations.getBilingualOdia(scenario.takeAwayEn, scenario.takeAwayHi) else scenario.takeAwayEn,
                            fontSize = 11.5.sp,
                            color = if (isCorrect) Color(0xFF15803D) else Color(0xFFB91C1C),
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }
        }
    }
}

/* ========================================================================= */
/* 7. FINAL COMMUNICATION TEST COMPONENT                                     */
/* ========================================================================= */

@Composable
private fun FinalCommunicationTestComponent(isHinglish: Boolean) {
    val quizQuestions = WhQuestionsPracticeData.mixedQuizQuestions
    var currentQuestionIdx by remember { mutableIntStateOf(0) }
    val userAnswers = remember { mutableStateMapOf<Int, Int>() }
    var isTestSubmitted by remember { mutableStateOf(false) }

    val currentQuestion = quizQuestions[currentQuestionIdx]
    val currentPick = userAnswers[currentQuestionIdx]

    Card(
        modifier = Modifier.fillMaxWidth().testTag("final_communication_test_card"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            if (!isTestSubmitted) {
                // Header with Progress
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text(
                            text = if (isHinglish) "antim sanpreshan test" else if (isOdia) OdiaTranslations.getBilingualOdia("Final Communication Test", "antim sanpreshan test") else "Final Communication Test",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = PrimaryBlue
                        )
                        Text(
                            text = "Question ${currentQuestionIdx + 1} of ${quizQuestions.size}",
                            fontSize = 11.5.sp,
                            color = TextSecondary
                        )
                    }

                    Box(
                        modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(Color(0xFFEFF6FF)).padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = currentQuestion.skillType,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = PrimaryBlue
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                val progress = (currentQuestionIdx + 1).toFloat() / quizQuestions.size.toFloat()
                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier.fillMaxWidth().height(6.dp).clip(RoundedCornerShape(3.dp)),
                    color = PrimaryBlue,
                    trackColor = Color(0xFFE2E8F0),
                    strokeCap = StrokeCap.Round
                )

                Spacer(modifier = Modifier.height(14.dp))

                // Question Prompt
                Text(
                    text = currentQuestion.questionText,
                    fontSize = 14.5.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary,
                    lineHeight = 20.sp
                )

                Text(
                    text = if (isOdia) OdiaTranslations.getBilingualOdia("", currentQuestion.hindiPrompt) else currentQuestion.hindiPrompt,
                    fontSize = 12.sp,
                    color = TextMuted,
                    modifier = Modifier.padding(top = 2.dp)
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Options
                currentQuestion.options.forEachIndexed { optIdx, optText ->
                    val isSelected = currentPick == optIdx

                    val bg = if (isSelected) Color(0xFFDBEAFE) else Color(0xFFF8FAFC)
                    val border = if (isSelected) PrimaryBlue else Color(0xFFE2E8F0)

                    Box(
                        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).background(bg).border(1.dp, border, RoundedCornerShape(10.dp)).clickable { userAnswers[currentQuestionIdx] = optIdx }.padding(horizontal = 12.dp, vertical = 10.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier.size(22.dp).clip(CircleShape).background(if (isSelected) PrimaryBlue else Color(0xFFCBD5E1)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "${'A' + optIdx}",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = optText,
                                fontSize = 13.sp,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                color = TextPrimary
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Navigation Buttons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (currentQuestionIdx > 0) {
                        OutlinedButton(
                            onClick = { currentQuestionIdx-- },
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(text = if (isHinglish) "pichhla (Prev)" else if (isOdia) OdiaTranslations.getBilingualOdia("Previous", "pichhla (Prev)") else "Previous", fontSize = 12.sp)
                        }
                    } else {
                        Spacer(modifier = Modifier.width(1.dp))
                    }

                    if (currentQuestionIdx < quizQuestions.size - 1) {
                        Button(
                            onClick = { currentQuestionIdx++ },
                            enabled = currentPick!= null,
                            colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(text = if (isHinglish) "agla (Next)" else if (isOdia) OdiaTranslations.getBilingualOdia("Next", "agla (Next)") else "Next", fontSize = 12.sp)
                            Spacer(modifier = Modifier.width(4.dp))
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = null,
                                modifier = Modifier.size(14.dp)
                            )
                        }
                    } else {
                        Button(
                            onClick = { isTestSubmitted = true },
                            enabled = userAnswers.size == quizQuestions.size,
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF16A34A)),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.CheckCircle,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(text = if (isHinglish) "test sabmit karein" else if (isOdia) OdiaTranslations.getBilingualOdia("Submit Test", "test sabmit karein") else "Submit Test", fontSize = 12.5.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            } else {
                // Results Screen
                val correctCount = quizQuestions.count { q ->
                    val qIndex = quizQuestions.indexOf(q)
                    userAnswers[qIndex] == q.correctOptionIndex
                }
                val percentage = (correctCount * 100) / quizQuestions.size

                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier.size(60.dp).clip(CircleShape).background(if (percentage >= 70) Color(0xFFDCFCE7) else Color(0xFFFEF3C7)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = if (percentage >= 70) Icons.Default.EmojiEvents else Icons.Default.ThumbUp,
                            contentDescription = null,
                            tint = if (percentage >= 70) Color(0xFF16A34A) else Color(0xFFD97706),
                            modifier = Modifier.size(34.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = if (percentage >= 70) {
                            if (isHinglish) "shandar pradarshan! (Mastered!)" else if (isOdia) OdiaTranslations.getBilingualOdia("Outstanding Mastery!", "shandar pradarshan! (Mastered!)") else "Outstanding Mastery!"
                        } else {
                            if (isHinglish) "achha pryas! (Good Effort!)" else if (isOdia) OdiaTranslations.getBilingualOdia("Good Effort! Keep Practicing", "achha pryas! (Good Effort!)") else "Good Effort! Keep Practicing"
                        },
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )

                    Text(
                        text = "Your Score: $correctCount / ${quizQuestions.size} ($percentage%)",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = PrimaryBlue,
                        modifier = Modifier.padding(top = 2.dp)
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    // Review List
                    Text(
                        text = if (isHinglish) "uttar smeeksha (Answer Review):" else if (isOdia) OdiaTranslations.getBilingualOdia("Answer Review & Explanations:", "uttar smeeksha (Answer Review):") else "Answer Review & Explanations:",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary,
                        modifier = Modifier.align(Alignment.Start)
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    quizQuestions.forEachIndexed { qIdx, question ->
                        val picked = userAnswers[qIdx]
                        val isCorrect = picked == question.correctOptionIndex

                        Box(
                            modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(Color(0xFFF8FAFC)).border(
                                    1.dp,
                                    if (isCorrect) Color(0xFFBBF7D0) else Color(0xFFFECACA),
                                    RoundedCornerShape(8.dp)
                                ).padding(10.dp)
                        ) {
                            Column {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = if (isCorrect) Icons.Default.CheckCircle else Icons.Default.Close,
                                        contentDescription = null,
                                        tint = if (isCorrect) SuccessGreen else ErrorRed,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = "Q${qIdx + 1}: ${question.questionText}",
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = TextPrimary,
                                        maxLines = 2
                                    )
                                }
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "✅ Correct: \"${question.options[question.correctOptionIndex]}\"",
                                    fontSize = 11.5.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = Color(0xFF15803D)
                                )
                                Text(
                                    text = if (isHinglish) question.explanationHi else if (isOdia) OdiaTranslations.getBilingualOdia(question.explanationEn, question.explanationHi) else question.explanationEn,
                                    fontSize = 10.5.sp,
                                    color = TextSecondary,
                                    lineHeight = 15.sp
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Button(
                        onClick = {
                            userAnswers.clear()
                            currentQuestionIdx = 0
                            isTestSubmitted = false
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(
                            imageVector = Icons.Default.Refresh,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = if (isHinglish) "punah test den (Retake Test)" else if (isOdia) OdiaTranslations.getBilingualOdia("Retake Test", "punah test den (Retake Test)") else "Retake Test",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}
