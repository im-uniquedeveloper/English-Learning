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
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Block
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.CompareArrows
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.Hearing
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.TaskAlt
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.englishapp.data.ArticleFillBlankItem
import com.example.englishapp.data.ArticleQuizQuestion
import com.example.englishapp.data.ArticlesPartCData
import com.example.englishapp.data.ContrastPracticeItem
import com.example.englishapp.data.CorrectMistakePracticeItem
import com.example.englishapp.data.DialogueCompletionItem
import com.example.englishapp.data.MeaningComparisonPracticeItem
import com.example.englishapp.data.SoundDrillItem
import com.example.englishapp.data.ZeroArticlePracticeItem
import com.example.englishapp.ui.theme.PrimaryBlue
import com.example.englishapp.ui.theme.PrimaryBlueLight
import com.example.englishapp.ui.theme.TextMuted
import com.example.englishapp.ui.theme.TextPrimary
import com.example.englishapp.ui.theme.TextSecondary

enum class ArticlePartCSubFilter {
    ALL,
    CHOOSE_ARTICLE,
    FILL_IN_BLANKS,
    A_VS_AN_SOUNDS,
    A_AN_VS_THE,
    NO_ARTICLE,
    CORRECT_MISTAKES,
    DIALOGUES,
    MEANING_COMPARISON,
    MIXED_PRACTICE,
    MIXED_REVIEW_QUIZ
}

@Composable
fun ArticlesPartCContent(
    isHinglish: Boolean,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()
    var selectedSubFilter by remember { mutableStateOf(ArticlePartCSubFilter.ALL) }

    // Quiz State for Mixed Review
    val reviewQuizAnswers = remember { mutableStateMapOf<String, String>() }
    var reviewQuizSubmitted by remember { mutableStateOf(false) }

    Column(
        modifier = modifier.fillMaxSize().verticalScroll(scrollState).padding(horizontal = 16.dp, vertical = 14.dp)
    ) {
        // Hero Intro Card for Part C
        ArticlesPartCHeroCard(isHinglish = isHinglish)

        Spacer(modifier = Modifier.height(14.dp))

        // Sub-filter Navigation Chips
        Text(
            text = if (isHinglish) "abhyas khand chunen (Select Practice Module):" else if (isOdia) OdiaTranslations.getBilingualOdia("Select Practice Module:", "abhyas khand chunen (Select Practice Module):") else "Select Practice Module:",
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = TextSecondary
        )

        Spacer(modifier = Modifier.height(6.dp))

        Row(
            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            ArticlePartCFilterChip(
                title = if (isHinglish) "Sabhi abhyas (All)" else if (isOdia) OdiaTranslations.getBilingualOdia("All Modules", "Sabhi abhyas (All)") else "All Modules",
                isSelected = selectedSubFilter == ArticlePartCSubFilter.ALL,
                onClick = { selectedSubFilter = ArticlePartCSubFilter.ALL },
                activeColor = PrimaryBlue,
                testTag = "filter_part_c_all"
            )

            ArticlePartCFilterChip(
                title = if (isHinglish) "1. sahi Article chunen" else if (isOdia) OdiaTranslations.getBilingualOdia("1. Choose Article", "1. sahi Article chunen") else "1. Choose Article",
                isSelected = selectedSubFilter == ArticlePartCSubFilter.CHOOSE_ARTICLE,
                onClick = { selectedSubFilter = ArticlePartCSubFilter.CHOOSE_ARTICLE },
                activeColor = Color(0xFF0D9488),
                testTag = "filter_part_c_choose"
            )

            ArticlePartCFilterChip(
                title = if (isHinglish) "2. khalee sthan bhren" else if (isOdia) OdiaTranslations.getBilingualOdia("2. Fill in Blanks", "2. khalee sthan bhren") else "2. Fill in Blanks",
                isSelected = selectedSubFilter == ArticlePartCSubFilter.FILL_IN_BLANKS,
                onClick = { selectedSubFilter = ArticlePartCSubFilter.FILL_IN_BLANKS },
                activeColor = Color(0xFF2563EB),
                testTag = "filter_part_c_fib"
            )

            ArticlePartCFilterChip(
                title = if (isHinglish) "3. A vs AN dhvniyan" else if (isOdia) OdiaTranslations.getBilingualOdia("3. A vs AN Sounds", "3. A vs AN dhvniyan") else "3. A vs AN Sounds",
                isSelected = selectedSubFilter == ArticlePartCSubFilter.A_VS_AN_SOUNDS,
                onClick = { selectedSubFilter = ArticlePartCSubFilter.A_VS_AN_SOUNDS },
                activeColor = Color(0xFF7C3AED),
                testTag = "filter_part_c_sounds"
            )

            ArticlePartCFilterChip(
                title = if (isHinglish) "4. A/AN vs THE" else if (isOdia) OdiaTranslations.getBilingualOdia("4. A/AN vs THE", "4. A/AN vs THE") else "4. A/AN vs THE",
                isSelected = selectedSubFilter == ArticlePartCSubFilter.A_AN_VS_THE,
                onClick = { selectedSubFilter = ArticlePartCSubFilter.A_AN_VS_THE },
                activeColor = Color(0xFFD97706),
                testTag = "filter_part_c_contrast"
            )

            ArticlePartCFilterChip(
                title = if (isHinglish) "5. No Article abhyas" else if (isOdia) OdiaTranslations.getBilingualOdia("5. No Article", "5. No Article abhyas") else "5. No Article",
                isSelected = selectedSubFilter == ArticlePartCSubFilter.NO_ARTICLE,
                onClick = { selectedSubFilter = ArticlePartCSubFilter.NO_ARTICLE },
                activeColor = Color(0xFF059669),
                testTag = "filter_part_c_zero"
            )

            ArticlePartCFilterChip(
                title = if (isHinglish) "6. galtiyan sudharen" else if (isOdia) OdiaTranslations.getBilingualOdia("6. Correct Mistakes", "6. galtiyan sudharen") else "6. Correct Mistakes",
                isSelected = selectedSubFilter == ArticlePartCSubFilter.CORRECT_MISTAKES,
                onClick = { selectedSubFilter = ArticlePartCSubFilter.CORRECT_MISTAKES },
                activeColor = Color(0xFFDC2626),
                testTag = "filter_part_c_mistakes"
            )

            ArticlePartCFilterChip(
                title = if (isHinglish) "7. batcheet pooree karein" else if (isOdia) OdiaTranslations.getBilingualOdia("7. Dialogues", "7. batcheet pooree karein") else "7. Dialogues",
                isSelected = selectedSubFilter == ArticlePartCSubFilter.DIALOGUES,
                onClick = { selectedSubFilter = ArticlePartCSubFilter.DIALOGUES },
                activeColor = Color(0xFF0284C7),
                testTag = "filter_part_c_dialogues"
            )

            ArticlePartCFilterChip(
                title = if (isHinglish) "8. arth tulna (Meaning)" else if (isOdia) OdiaTranslations.getBilingualOdia("8. Meaning Comparison", "8. arth tulna (Meaning)") else "8. Meaning Comparison",
                isSelected = selectedSubFilter == ArticlePartCSubFilter.MEANING_COMPARISON,
                onClick = { selectedSubFilter = ArticlePartCSubFilter.MEANING_COMPARISON },
                activeColor = Color(0xFF9333EA),
                testTag = "filter_part_c_meaning"
            )

            ArticlePartCFilterChip(
                title = if (isHinglish) "9. mishrit abhyas (Mixed)" else if (isOdia) OdiaTranslations.getBilingualOdia("9. Mixed Practice", "9. mishrit abhyas (Mixed)") else "9. Mixed Practice",
                isSelected = selectedSubFilter == ArticlePartCSubFilter.MIXED_PRACTICE,
                onClick = { selectedSubFilter = ArticlePartCSubFilter.MIXED_PRACTICE },
                activeColor = Color(0xFFEA580C),
                testTag = "filter_part_c_mixed"
            )

            ArticlePartCFilterChip(
                title = if (isHinglish) "10. 10-prashnon ki smeeksha kviz" else if (isOdia) OdiaTranslations.getBilingualOdia("10. Mixed Review Quiz", "10. 10-prashnon ki smeeksha kviz") else "10. Mixed Review Quiz",
                isSelected = selectedSubFilter == ArticlePartCSubFilter.MIXED_REVIEW_QUIZ,
                onClick = { selectedSubFilter = ArticlePartCSubFilter.MIXED_REVIEW_QUIZ },
                activeColor = Color(0xFF16A34A),
                testTag = "filter_part_c_quiz"
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // ══════════════════════════════════════════════════════════════════════
        // SECTION 1: CHOOSE THE CORRECT ARTICLE
        // ══════════════════════════════════════════════════════════════════════
        if (selectedSubFilter == ArticlePartCSubFilter.ALL || selectedSubFilter == ArticlePartCSubFilter.CHOOSE_ARTICLE) {
            PartCSectionChooseArticle(isHinglish = isHinglish)
            Spacer(modifier = Modifier.height(20.dp))
        }

        // ══════════════════════════════════════════════════════════════════════
        // SECTION 2: FILL IN THE BLANKS (EVERYDAY SENTENCES)
        // ══════════════════════════════════════════════════════════════════════
        if (selectedSubFilter == ArticlePartCSubFilter.ALL || selectedSubFilter == ArticlePartCSubFilter.FILL_IN_BLANKS) {
            PartCSectionFillInBlanks(isHinglish = isHinglish)
            Spacer(modifier = Modifier.height(20.dp))
        }

        // ══════════════════════════════════════════════════════════════════════
        // SECTION 3: A vs AN SOUND PRACTICE
        // ══════════════════════════════════════════════════════════════════════
        if (selectedSubFilter == ArticlePartCSubFilter.ALL || selectedSubFilter == ArticlePartCSubFilter.A_VS_AN_SOUNDS) {
            PartCSectionSoundDrills(isHinglish = isHinglish)
            Spacer(modifier = Modifier.height(20.dp))
        }

        // ══════════════════════════════════════════════════════════════════════
        // SECTION 4: A/AN vs THE CONTRAST PRACTICE
        // ══════════════════════════════════════════════════════════════════════
        if (selectedSubFilter == ArticlePartCSubFilter.ALL || selectedSubFilter == ArticlePartCSubFilter.A_AN_VS_THE) {
            PartCSectionContrastPractice(isHinglish = isHinglish)
            Spacer(modifier = Modifier.height(20.dp))
        }

        // ══════════════════════════════════════════════════════════════════════
        // SECTION 5: NO ARTICLE PRACTICE
        // ══════════════════════════════════════════════════════════════════════
        if (selectedSubFilter == ArticlePartCSubFilter.ALL || selectedSubFilter == ArticlePartCSubFilter.NO_ARTICLE) {
            PartCSectionZeroArticlePractice(isHinglish = isHinglish)
            Spacer(modifier = Modifier.height(20.dp))
        }

        // ══════════════════════════════════════════════════════════════════════
        // SECTION 6: CORRECT THE MISTAKE
        // ══════════════════════════════════════════════════════════════════════
        if (selectedSubFilter == ArticlePartCSubFilter.ALL || selectedSubFilter == ArticlePartCSubFilter.CORRECT_MISTAKES) {
            PartCSectionCorrectMistakes(isHinglish = isHinglish)
            Spacer(modifier = Modifier.height(20.dp))
        }

        // ══════════════════════════════════════════════════════════════════════
        // SECTION 7: COMPLETE THE CONVERSATION (DIALOGUES)
        // ══════════════════════════════════════════════════════════════════════
        if (selectedSubFilter == ArticlePartCSubFilter.ALL || selectedSubFilter == ArticlePartCSubFilter.DIALOGUES) {
            PartCSectionDialogues(isHinglish = isHinglish)
            Spacer(modifier = Modifier.height(20.dp))
        }

        // ══════════════════════════════════════════════════════════════════════
        // SECTION 8: MEANING COMPARISON PRACTICE
        // ══════════════════════════════════════════════════════════════════════
        if (selectedSubFilter == ArticlePartCSubFilter.ALL || selectedSubFilter == ArticlePartCSubFilter.MEANING_COMPARISON) {
            PartCSectionMeaningComparison(isHinglish = isHinglish)
            Spacer(modifier = Modifier.height(20.dp))
        }

        // ══════════════════════════════════════════════════════════════════════
        // SECTION 9: MIXED PRACTICE (A, AN, THE, and Ø together)
        // ══════════════════════════════════════════════════════════════════════
        if (selectedSubFilter == ArticlePartCSubFilter.ALL || selectedSubFilter == ArticlePartCSubFilter.MIXED_PRACTICE) {
            PartCSectionMixedPractice(isHinglish = isHinglish)
            Spacer(modifier = Modifier.height(20.dp))
        }

        // ══════════════════════════════════════════════════════════════════════
        // SECTION 10: 10-QUESTION MIXED REVIEW QUIZ (Master Test)
        // ══════════════════════════════════════════════════════════════════════
        if (selectedSubFilter == ArticlePartCSubFilter.ALL || selectedSubFilter == ArticlePartCSubFilter.MIXED_REVIEW_QUIZ) {
            PartCSectionMixedReviewQuiz(
                isHinglish = isHinglish,
                userAnswers = reviewQuizAnswers,
                isSubmitted = reviewQuizSubmitted,
                onAnswerSelected = { qId, ans ->
                    if (!reviewQuizSubmitted) {
                        reviewQuizAnswers[qId] = ans
                    }
                },
                onSubmit = { reviewQuizSubmitted = true },
                onReset = {
                    reviewQuizAnswers.clear()
                    reviewQuizSubmitted = false
                }
            )
            Spacer(modifier = Modifier.height(20.dp))
        }

        Spacer(modifier = Modifier.height(30.dp))
    }
}

// ══════════════════════════════════════════════════════════════════════════════
// PART C HERO INTRO CARD
// ══════════════════════════════════════════════════════════════════════════════
@Composable
private fun ArticlesPartCHeroCard(isHinglish: Boolean) {
    Card(
        modifier = Modifier.fillMaxWidth().testTag("articles_part_c_hero_card"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF064E3B))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Box(
                    modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(Color(0xFF047857)).padding(horizontal = 8.dp, vertical = 3.dp)
                ) {
                    Text(
                        text = if (isHinglish) "Part C • sanpoorn abhyas & intaraektiv kviz" else if (isOdia) OdiaTranslations.getBilingualOdia("PART C • INTERACTIVE PRACTICE & QUIZZES", "Part C • sanpoorn abhyas & intaraektiv kviz") else "PART C • INTERACTIVE PRACTICE & QUIZZES",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFA7F3D0),
                        letterSpacing = 0.5.sp
                    )
                }

                Box(
                    modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(Color(0xFF065F46)).padding(horizontal = 8.dp, vertical = 3.dp)
                ) {
                    Text(
                        text = "10 Practice Modules",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color(0xFFD1FAE5)
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier.size(36.dp).clip(CircleShape).background(Color(0xFF34D399)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.TaskAlt,
                        contentDescription = null,
                        tint = Color(0xFF064E3B),
                        modifier = Modifier.size(20.dp)
                    )
                }

                Spacer(modifier = Modifier.width(10.dp))

                Column {
                    Text(
                        text = if (isHinglish) "Articles ko svabhavik roop se bolne ka abhyas" else if (isOdia) OdiaTranslations.getBilingualOdia("Practice Articles for Natural Fluency", "Articles ko svabhavik roop se bolne ka abhyas") else "Practice Articles for Natural Fluency",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Text(
                        text = if (isHinglish) "MCQ, rikt sthan, dhvniyan, batcheet evam 10-prashnon ka test" else if (isOdia) OdiaTranslations.getBilingualOdia("MCQs, Fill-in-the-blanks, Sound Drills, Dialogues & 10-Question Review", "MCQ, rikt sthan, dhvniyan, batcheet evam 10-prashnon ka test") else "MCQs, Fill-in-the-blanks, Sound Drills, Dialogues & 10-Question Review",
                        fontSize = 12.sp,
                        color = Color(0xFFA7F3D0)
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = if (isHinglish) {
                "sahi vikalp chunen, turant Apni samajh parkhen, batcheet ke daylog poore karein aur 10-prashnon ki mastar rivyoo kviz dekar Apna skor chek karein!"
            } else if (isOdia) {
                OdiaTranslations.getBilingualOdia("Practice choosing the right article across real conversation scenarios, test sound exceptions, complete dialogues, and check your score in the 10-Question Mixed Review!", "sahi vikalp chunen, turant Apni samajh parkhen, batcheet ke daylog poore karein aur 10-prashnon ki mastar rivyoo kviz dekar Apna skor chek karein!")
            } else {
                "Practice choosing the right article across real conversation scenarios, test sound exceptions, complete dialogues, and check your score in the 10-Question Mixed Review!"
            },
                fontSize = 12.5.sp,
                lineHeight = 18.sp,
                color = Color(0xFFECFDF5)
            )
        }
    }
}

// ══════════════════════════════════════════════════════════════════════════════
// SECTION 1: CHOOSE THE CORRECT ARTICLE
// ══════════════════════════════════════════════════════════════════════════
@Composable
private fun PartCSectionChooseArticle(isHinglish: Boolean) {
    Column(modifier = Modifier.fillMaxWidth()) {
        PartCSectionBanner(
            sectionNumber = "1",
            title = if (isHinglish) "1. sahi Article chunen (Choose the Correct Article)" else if (isOdia) OdiaTranslations.getBilingualOdia("1. Choose the Correct Article", "1. sahi Article chunen (Choose the Correct Article)") else "1. Choose the Correct Article",
            subtitle = if (isHinglish) "dainik jeevan ke vakyon mein sahi vikalp par taip karein" else if (isOdia) OdiaTranslations.getBilingualOdia("Tap the correct option for everyday sentences", "dainik jeevan ke vakyon mein sahi vikalp par taip karein") else "Tap the correct option for everyday sentences",
            themeColor = Color(0xFF0D9488),
            themeBg = Color(0xFFF0FDFA),
            icon = Icons.Default.Quiz
        )

        Spacer(modifier = Modifier.height(12.dp))

        ArticlesPartCData.chooseCorrectArticleQuestions.forEach { question ->
            InteractiveMCQCard(
                question = question,
                isHinglish = isHinglish,
                themeColor = Color(0xFF0D9488)
            )
            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}

// ══════════════════════════════════════════════════════════════════════════════
// SECTION 2: FILL IN THE BLANKS
// ══════════════════════════════════════════════════════════════════════════
@Composable
private fun PartCSectionFillInBlanks(isHinglish: Boolean) {
    Column(modifier = Modifier.fillMaxWidth()) {
        PartCSectionBanner(
            sectionNumber = "2",
            title = if (isHinglish) "2. khalee sthan bhren (Fill in the Blanks)" else if (isOdia) OdiaTranslations.getBilingualOdia("2. Fill in the Blanks", "2. khalee sthan bhren (Fill in the Blanks)") else "2. Fill in the Blanks",
            subtitle = if (isHinglish) "rozamarra ke vakyon mein sahi Article chunakar vaky poora karein" else if (isOdia) OdiaTranslations.getBilingualOdia("Complete everyday sentences with the natural article", "rozamarra ke vakyon mein sahi Article chunakar vaky poora karein") else "Complete everyday sentences with the natural article",
            themeColor = Color(0xFF2563EB),
            themeBg = Color(0xFFEFF6FF),
            icon = Icons.Default.EditNote
        )

        Spacer(modifier = Modifier.height(12.dp))

        ArticlesPartCData.fillInBlanksItems.forEach { item ->
            FillInBlankCard(item = item, isHinglish = isHinglish)
            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}

@Composable
private fun FillInBlankCard(
    item: ArticleFillBlankItem,
    isHinglish: Boolean
) {
    var selectedOption by remember { mutableStateOf<String?>(null) }
    var isRevealed by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth().testTag("fib_card_${item.id}"),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, Color(0xFFE2E8F0))
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            // Sentence Display with Highlighted Blank
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${item.sentenceBeforeBlank} ",
                    fontSize = 13.5.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )

                Box(
                    modifier = Modifier.clip(RoundedCornerShape(4.dp)).background(
                            when {
                                selectedOption == null -> Color(0xFFE2E8F0)
                                selectedOption == item.correctArticle -> Color(0xFFDCFCE7)
                                else -> Color(0xFFFEE2E2)
                            }
                        ).padding(horizontal = 8.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = selectedOption?: item.blankPlaceholder,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = when {
                            selectedOption == null -> TextMuted
                            selectedOption == item.correctArticle -> Color(0xFF166534)
                            else -> Color(0xFF991B1B)
                        }
                    )
                }

                Text(
                    text = " ${item.sentenceAfterBlank}",
                    fontSize = 13.5.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
            }

            if (isHinglish) {
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = if (isOdia) OdiaTranslations.getBilingualOdia("", item.hindiMeaning) else item.hindiMeaning,
                    fontSize = 11.5.sp,
                    color = TextSecondary
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Option Chips
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item.options.forEach { opt ->
                    val isChosen = selectedOption == opt
                    val isCorrect = opt == item.correctArticle

                    Box(
                        modifier = Modifier.weight(1f).clip(RoundedCornerShape(8.dp)).background(
                                when {!isRevealed && isChosen -> PrimaryBlue
                                    isRevealed && isCorrect -> Color(0xFF16A34A)
                                    isRevealed && isChosen &&!isCorrect -> Color(0xFFDC2626)
                                    else -> Color(0xFFF8FAFC)
                                }
                            ).border(
                                1.dp,
                                when {!isRevealed && isChosen -> PrimaryBlue
                                    isRevealed && isCorrect -> Color(0xFF16A34A)
                                    isRevealed && isChosen &&!isCorrect -> Color(0xFFDC2626)
                                    else -> Color(0xFFCBD5E1)
                                },
                                RoundedCornerShape(8.dp)
                            ).clickable {
                                selectedOption = opt
                                isRevealed = true
                            }.padding(vertical = 8.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = opt,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = when {
                                (!isRevealed && isChosen) || (isRevealed && (isCorrect || isChosen)) -> Color.White
                                else -> TextPrimary
                            }
                        )
                    }
                }
            }

            // Explanation Display
            AnimatedVisibility(visible = isRevealed) {
                Column {
                    Spacer(modifier = Modifier.height(8.dp))
                    Box(
                        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(6.dp)).background(
                                if (selectedOption == item.correctArticle) Color(0xFFF0FDF4) else Color(0xFFFEF2F2)
                            ).border(
                                1.dp,
                                if (selectedOption == item.correctArticle) Color(0xFFBBF7D0) else Color(0xFFFECACA),
                                RoundedCornerShape(6.dp)
                            ).padding(8.dp)
                    ) {
                        Text(
                            text = if (selectedOption == item.correctArticle) "✅ Correct! ${item.explanation}" else "❌ Correct answer is '${item.correctArticle}'. ${item.explanation}",
                            fontSize = 11.sp,
                            color = if (selectedOption == item.correctArticle) Color(0xFF166534) else Color(0xFF991B1B),
                            lineHeight = 15.sp
                        )
                    }
                }
            }
        }
    }
}

// ══════════════════════════════════════════════════════════════════════════════
// SECTION 3: A vs AN SOUND PRACTICE
// ══════════════════════════════════════════════════════════════════════════
@Composable
private fun PartCSectionSoundDrills(isHinglish: Boolean) {
    Column(modifier = Modifier.fillMaxWidth()) {
        PartCSectionBanner(
            sectionNumber = "3",
            title = if (isHinglish) "3. A vs AN dhvniyon ka abhyas (Sound Drills)" else if (isOdia) OdiaTranslations.getBilingualOdia("3. A vs AN Sound Drills", "3. A vs AN dhvniyon ka abhyas (Sound Drills)") else "3. A vs AN Sound Drills",
            subtitle = if (isHinglish) "speling nahi, balki uchcharan ki aavaz ke aadhar par 'A' ya 'AN' chunen" else if (isOdia) OdiaTranslations.getBilingualOdia("Practice choosing A or AN purely based on spoken phonetic sounds", "speling nahi, balki uchcharan ki aavaz ke aadhar par 'A' ya 'AN' chunen") else "Practice choosing A or AN purely based on spoken phonetic sounds",
            themeColor = Color(0xFF7C3AED),
            themeBg = Color(0xFFF5F3FF),
            icon = Icons.Default.Hearing
        )

        Spacer(modifier = Modifier.height(12.dp))

        ArticlesPartCData.soundDrillItems.forEach { drill ->
            SoundDrillCard(drill = drill, isHinglish = isHinglish)
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
private fun SoundDrillCard(
    drill: SoundDrillItem,
    isHinglish: Boolean
) {
    var userChoice by remember { mutableStateOf<String?>(null) }
    var revealed by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth().testTag("sound_drill_${drill.id}"),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, Color(0xFFE2E8F0))
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    if (drill.isException) {
                        Box(
                            modifier = Modifier.clip(RoundedCornerShape(4.dp)).background(Color(0xFFD97706)).padding(horizontal = 5.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = "Exception",
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                        Spacer(modifier = Modifier.width(6.dp))
                    }

                    Text(
                        text = "____ ${drill.wordOrPhrase}",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF0F172A)
                    )
                }

                // Interactive Buttons: [ a ] [ an ]
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    listOf("a", "an").forEach { option ->
                        val isSelected = userChoice == option
                        val isCorrect = option == drill.correctArticle

                        Box(
                            modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(
                                    when {!revealed && isSelected -> Color(0xFF7C3AED)
                                        revealed && isCorrect -> Color(0xFF16A34A)
                                        revealed && isSelected &&!isCorrect -> Color(0xFFDC2626)
                                        else -> Color(0xFFF1F5F9)
                                    }
                                ).border(
                                    1.dp,
                                    when {!revealed && isSelected -> Color(0xFF7C3AED)
                                        revealed && isCorrect -> Color(0xFF16A34A)
                                        revealed && isSelected &&!isCorrect -> Color(0xFFDC2626)
                                        else -> Color(0xFFCBD5E1)
                                    },
                                    RoundedCornerShape(6.dp)
                                ).clickable {
                                    userChoice = option
                                    revealed = true
                                }.padding(horizontal = 12.dp, vertical = 5.dp)
                        ) {
                            Text(
                                text = option.uppercase(),
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isSelected || (revealed && isCorrect)) Color.White else Color(0xFF334155)
                            )
                        }
                    }
                }
            }

            AnimatedVisibility(visible = revealed) {
                Column {
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = if (isHinglish) "💡 ${drill.phoneticClue} (${drill.hindiSound})" else if (isOdia) "💡 ${OdiaTranslations.getBilingualOdia(drill.phoneticClue, drill.phoneticClue)} (${OdiaTranslations.getOdiaSound(drill.hindiSound)})" else "💡 ${drill.phoneticClue}",
                            fontSize = 11.sp,
                            color = Color(0xFF6B21A8),
                            fontWeight = FontWeight.Medium
                        )
                    }
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = "Sentence: “${drill.exampleSentence}”",
                        fontSize = 11.sp,
                        color = Color(0xFF475569)
                    )
                }
            }
        }
    }
}

// ══════════════════════════════════════════════════════════════════════════════
// SECTION 4: A/AN vs THE CONTRAST PRACTICE
// ══════════════════════════════════════════════════════════════════════════
@Composable
private fun PartCSectionContrastPractice(isHinglish: Boolean) {
    Column(modifier = Modifier.fillMaxWidth()) {
        PartCSectionBanner(
            sectionNumber = "4",
            title = if (isHinglish) "4. A/AN vs THE ka antar (Contrast Scenarios)" else if (isOdia) OdiaTranslations.getBilingualOdia("4. A/AN vs THE Contrast Scenarios", "4. A/AN vs THE ka antar (Contrast Scenarios)") else "4. A/AN vs THE Contrast Scenarios",
            subtitle = if (isHinglish) "pristhiti ke anusar chunen ki samany vastu chahiye ya khas" else if (isOdia) OdiaTranslations.getBilingualOdia("Choose between any general item vs a specific identified item", "pristhiti ke anusar chunen ki samany vastu chahiye ya khas") else "Choose between any general item vs a specific identified item",
            themeColor = Color(0xFFD97706),
            themeBg = Color(0xFFFFFBEB),
            icon = Icons.Default.CompareArrows
        )

        Spacer(modifier = Modifier.height(12.dp))

        ArticlesPartCData.contrastPracticeItems.forEach { item ->
            ContrastPracticeCard(item = item, isHinglish = isHinglish)
            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}

@Composable
private fun ContrastPracticeCard(
    item: ContrastPracticeItem,
    isHinglish: Boolean
) {
    var selectedOption by remember { mutableStateOf<String?>(null) }
    var isRevealed by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth().testTag("contrast_card_${item.id}"),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, Color(0xFFFDE68A))
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            // Scenario Box
            Box(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(Color(0xFFFFFBEB)).padding(8.dp)
            ) {
                Text(
                    text = item.scenarioPrompt,
                    fontSize = 11.5.sp,
                    color = Color(0xFF92400E),
                    lineHeight = 16.sp
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = item.quizQuestion,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Option A Button
            ContrastOptionButton(
                letter = "A",
                sentence = item.sentenceA,
                meaning = item.meaningA,
                isSelected = selectedOption == "A",
                isCorrect = item.correctChoice == "A",
                isRevealed = isRevealed,
                onClick = {
                    selectedOption = "A"
                    isRevealed = true
                }
            )

            Spacer(modifier = Modifier.height(6.dp))

            // Option B Button
            ContrastOptionButton(
                letter = "B",
                sentence = item.sentenceB,
                meaning = item.meaningB,
                isSelected = selectedOption == "B",
                isCorrect = item.correctChoice == "B",
                isRevealed = isRevealed,
                onClick = {
                    selectedOption = "B"
                    isRevealed = true
                }
            )

            AnimatedVisibility(visible = isRevealed) {
                Column {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "📌 ${item.explanation}",
                        fontSize = 11.sp,
                        color = Color(0xFFB45309),
                        lineHeight = 15.sp
                    )
                }
            }
        }
    }
}

@Composable
private fun ContrastOptionButton(
    letter: String,
    sentence: String,
    meaning: String,
    isSelected: Boolean,
    isCorrect: Boolean,
    isRevealed: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(
                when {!isRevealed && isSelected -> Color(0xFFFEF3C7)
                    isRevealed && isCorrect -> Color(0xFFDCFCE7)
                    isRevealed && isSelected &&!isCorrect -> Color(0xFFFEE2E2)
                    else -> Color(0xFFF8FAFC)
                }
            ).border(
                1.dp,
                when {!isRevealed && isSelected -> Color(0xFFD97706)
                    isRevealed && isCorrect -> Color(0xFF16A34A)
                    isRevealed && isSelected &&!isCorrect -> Color(0xFFDC2626)
                    else -> Color(0xFFCBD5E1)
                },
                RoundedCornerShape(8.dp)
            ).clickable { onClick() }.padding(10.dp)
    ) {
        Column {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier.size(20.dp).clip(CircleShape).background(
                            when {
                                isRevealed && isCorrect -> Color(0xFF16A34A)
                                isRevealed && isSelected &&!isCorrect -> Color(0xFFDC2626)
                                else -> Color(0xFF64748B)
                            }
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = letter,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = sentence,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF0F172A)
                )
            }
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = meaning,
                fontSize = 11.sp,
                color = TextSecondary,
                modifier = Modifier.padding(start = 28.dp)
            )
        }
    }
}

// ══════════════════════════════════════════════════════════════════════════════
// SECTION 5: NO ARTICLE PRACTICE
// ══════════════════════════════════════════════════════════════════════════
@Composable
private fun PartCSectionZeroArticlePractice(isHinglish: Boolean) {
    Column(modifier = Modifier.fillMaxWidth()) {
        PartCSectionBanner(
            sectionNumber = "5",
            title = if (isHinglish) "5. No Article (Ø) ka abhyas" else if (isOdia) OdiaTranslations.getBilingualOdia("5. Zero Article (Ø) Practice", "5. No Article (Ø) ka abhyas") else "5. Zero Article (Ø) Practice",
            subtitle = if (isHinglish) "bhuvachan, bhojan, bhashaen, khel evam aganneey sanjnyaon mein Article n lgane ka niyam" else if (isOdia) OdiaTranslations.getBilingualOdia("General Plurals, Meals, Languages, Sports, and Uncountable Nouns", "bhuvachan, bhojan, bhashaen, khel evam aganneey sanjnyaon mein Article n lgane ka niyam") else "General Plurals, Meals, Languages, Sports, and Uncountable Nouns",
            themeColor = Color(0xFF059669),
            themeBg = Color(0xFFECFDF5),
            icon = Icons.Default.Block
        )

        Spacer(modifier = Modifier.height(12.dp))

        ArticlesPartCData.zeroArticlePracticeItems.forEach { item ->
            ZeroArticleCard(item = item, isHinglish = isHinglish)
            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}

@Composable
private fun ZeroArticleCard(
    item: ZeroArticlePracticeItem,
    isHinglish: Boolean
) {
    var userSelection by remember { mutableStateOf<String?>(null) }
    var isRevealed by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth().testTag("zero_article_card_${item.id}"),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, Color(0xFFE2E8F0))
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            // Category Badge
            Box(
                modifier = Modifier.clip(RoundedCornerShape(4.dp)).background(Color(0xFFECFDF5)).padding(horizontal = 6.dp, vertical = 2.dp)
            ) {
                Text(
                    text = item.categoryTag,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF059669)
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = item.sentenceWithBlank,
                fontSize = 13.5.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )

            if (isHinglish) {
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = if (isOdia) OdiaTranslations.getBilingualOdia("", item.hindiMeaning) else item.hindiMeaning,
                    fontSize = 11.5.sp,
                    color = TextSecondary
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Options Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                item.options.forEach { opt ->
                    val isChosen = userSelection == opt
                    val isCorrect = opt == item.correctOption

                    Box(
                        modifier = Modifier.weight(1f).clip(RoundedCornerShape(6.dp)).background(
                                when {!isRevealed && isChosen -> Color(0xFF059669)
                                    isRevealed && isCorrect -> Color(0xFF16A34A)
                                    isRevealed && isChosen &&!isCorrect -> Color(0xFFDC2626)
                                    else -> Color(0xFFF8FAFC)
                                }
                            ).border(
                                1.dp,
                                when {!isRevealed && isChosen -> Color(0xFF059669)
                                    isRevealed && isCorrect -> Color(0xFF16A34A)
                                    isRevealed && isChosen &&!isCorrect -> Color(0xFFDC2626)
                                    else -> Color(0xFFCBD5E1)
                                },
                                RoundedCornerShape(6.dp)
                            ).clickable {
                                userSelection = opt
                                isRevealed = true
                            }.padding(vertical = 7.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = opt,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (isChosen || (isRevealed && isCorrect)) Color.White else TextPrimary
                        )
                    }
                }
            }

            AnimatedVisibility(visible = isRevealed) {
                Column {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "💡 ${item.whyZeroArticle}",
                        fontSize = 11.sp,
                        color = Color(0xFF047857),
                        lineHeight = 15.sp
                    )
                }
            }
        }
    }
}

// ══════════════════════════════════════════════════════════════════════════════
// SECTION 6: CORRECT THE MISTAKE
// ══════════════════════════════════════════════════════════════════════════
@Composable
private fun PartCSectionCorrectMistakes(isHinglish: Boolean) {
    Column(modifier = Modifier.fillMaxWidth()) {
        PartCSectionBanner(
            sectionNumber = "6",
            title = if (isHinglish) "6. galtiyan pahchanen aur sudharen (Correct the Mistake)" else if (isOdia) OdiaTranslations.getBilingualOdia("6. Correct the Mistake", "6. galtiyan pahchanen aur sudharen (Correct the Mistake)") else "6. Correct the Mistake",
            subtitle = if (isHinglish) "aksar bolee jaane valee galtiyon ka sahi roop dekhen aur bolakar abhyas karein" else if (isOdia) OdiaTranslations.getBilingualOdia("Spot common spoken mistakes and practice natural corrections", "aksar bolee jaane valee galtiyon ka sahi roop dekhen aur bolakar abhyas karein") else "Spot common spoken mistakes and practice natural corrections",
            themeColor = Color(0xFFDC2626),
            themeBg = Color(0xFFFEF2F2),
            icon = Icons.Default.ErrorOutline
        )

        Spacer(modifier = Modifier.height(12.dp))

        ArticlesPartCData.correctMistakeItems.forEach { mistake ->
            CorrectMistakeCard(item = mistake, isHinglish = isHinglish)
            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}

@Composable
private fun CorrectMistakeCard(
    item: CorrectMistakePracticeItem,
    isHinglish: Boolean
) {
    var isRevealed by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth().testTag("cm_card_${item.id}"),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, Color(0xFFFECACA))
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Box(
                    modifier = Modifier.clip(RoundedCornerShape(4.dp)).background(Color(0xFFFEF2F2)).padding(horizontal = 6.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = "Focus: ${item.errorFocus}",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFDC2626)
                    )
                }

                Box(
                    modifier = Modifier.clip(RoundedCornerShape(4.dp)).background(if (isRevealed) Color(0xFFEFF6FF) else Color(0xFFF1F5F9)).clickable { isRevealed =!isRevealed }.padding(horizontal = 8.dp, vertical = 3.dp)
                ) {
                    Text(
                        text = if (isRevealed) "Hide Fix" else "Reveal Fix",
                        fontSize = 10.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (isRevealed) PrimaryBlue else Color(0xFF475569)
                    )
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Wrong Sentence
            Row(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(6.dp)).background(Color(0xFFFEF2F2)).padding(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = null,
                    tint = Color(0xFFDC2626),
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = item.incorrectSentence,
                    fontSize = 12.5.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF991B1B)
                )
            }

            AnimatedVisibility(visible = isRevealed) {
                Column {
                    Spacer(modifier = Modifier.height(6.dp))
                    // Correct Sentence
                    Row(
                        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(6.dp)).background(Color(0xFFECFDF5)).padding(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.CheckCircle,
                            contentDescription = null,
                            tint = Color(0xFF059669),
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = item.correctSentence,
                            fontSize = 12.5.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF065F46)
                        )
                    }

                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "💡 ${item.whyWrong}",
                        fontSize = 11.sp,
                        color = Color(0xFF334155),
                        lineHeight = 15.sp
                    )

                    Spacer(modifier = Modifier.height(3.dp))
                    Text(
                        text = "🗣️ Tip: ${item.correctionTip}",
                        fontSize = 10.5.sp,
                        color = PrimaryBlue,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
    }
}

// ══════════════════════════════════════════════════════════════════════════════
// SECTION 7: COMPLETE THE CONVERSATION (DIALOGUES)
// ══════════════════════════════════════════════════════════════════════════
@Composable
private fun PartCSectionDialogues(isHinglish: Boolean) {
    Column(modifier = Modifier.fillMaxWidth()) {
        PartCSectionBanner(
            sectionNumber = "7",
            title = if (isHinglish) "7. batcheet pooree karein (Complete the Conversation)" else if (isOdia) OdiaTranslations.getBilingualOdia("7. Complete the Conversation", "7. batcheet pooree karein (Complete the Conversation)") else "7. Complete the Conversation",
            subtitle = if (isHinglish) "restran, ghar aur office ki batcheet mein sahi Article bhren" else if (isOdia) OdiaTranslations.getBilingualOdia("Fill in natural articles in real-life conversational dialogues", "restran, ghar aur office ki batcheet mein sahi Article bhren") else "Fill in natural articles in real-life conversational dialogues",
            themeColor = Color(0xFF0284C7),
            themeBg = Color(0xFFF0F9FF),
            icon = Icons.Default.Chat
        )

        Spacer(modifier = Modifier.height(12.dp))

        ArticlesPartCData.dialogueCompletionItems.forEach { dlg ->
            DialogueCompletionCard(item = dlg, isHinglish = isHinglish)
            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}

@Composable
private fun DialogueCompletionCard(
    item: DialogueCompletionItem,
    isHinglish: Boolean
) {
    var userChoice by remember { mutableStateOf<String?>(null) }
    var isRevealed by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth().testTag("dlg_card_${item.id}"),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, Color(0xFFBAE6FD))
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Text(
                text = item.contextTitle,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF0284C7)
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Speaker 1 Bubble
            Box(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(Color(0xFFF1F5F9)).padding(8.dp)
            ) {
                Row {
                    Text(
                        text = "${item.speaker1}: ",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF334155)
                    )
                    Text(
                        text = "“${item.line1}”",
                        fontSize = 12.sp,
                        color = Color(0xFF0F172A)
                    )
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Speaker 2 Bubble with Blank
            Box(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(Color(0xFFE0F2FE)).padding(8.dp)
            ) {
                Row {
                    Text(
                        text = "${item.speaker2}: ",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF0369A1)
                    )
                    Text(
                        text = if (isRevealed) "“${item.line2Completed}”" else "“${item.line2WithBlank}”",
                        fontSize = 12.sp,
                        fontWeight = if (isRevealed) FontWeight.Bold else FontWeight.Normal,
                        color = if (isRevealed) Color(0xFF0C4A6E) else Color(0xFF0F172A)
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Options Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                item.options.forEach { opt ->
                    val isChosen = userChoice == opt
                    val isCorrect = opt == item.correctOption

                    Box(
                        modifier = Modifier.weight(1f).clip(RoundedCornerShape(6.dp)).background(
                                when {!isRevealed && isChosen -> Color(0xFF0284C7)
                                    isRevealed && isCorrect -> Color(0xFF16A34A)
                                    isRevealed && isChosen &&!isCorrect -> Color(0xFFDC2626)
                                    else -> Color(0xFFF8FAFC)
                                }
                            ).border(
                                1.dp,
                                when {!isRevealed && isChosen -> Color(0xFF0284C7)
                                    isRevealed && isCorrect -> Color(0xFF16A34A)
                                    isRevealed && isChosen &&!isCorrect -> Color(0xFFDC2626)
                                    else -> Color(0xFFCBD5E1)
                                },
                                RoundedCornerShape(6.dp)
                            ).clickable {
                                userChoice = opt
                                isRevealed = true
                            }.padding(vertical = 7.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = opt,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (isChosen || (isRevealed && isCorrect)) Color.White else TextPrimary
                        )
                    }
                }
            }

            AnimatedVisibility(visible = isRevealed) {
                Column {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "💡 ${item.explanation}",
                        fontSize = 11.sp,
                        color = Color(0xFF0369A1),
                        lineHeight = 15.sp
                    )
                }
            }
        }
    }
}

// ══════════════════════════════════════════════════════════════════════════════
// SECTION 8: MEANING COMPARISON PRACTICE
// ══════════════════════════════════════════════════════════════════════════
@Composable
private fun PartCSectionMeaningComparison(isHinglish: Boolean) {
    Column(modifier = Modifier.fillMaxWidth()) {
        PartCSectionBanner(
            sectionNumber = "8",
            title = if (isHinglish) "8. arth ka antar samjhen (Meaning Comparison)" else if (isOdia) OdiaTranslations.getBilingualOdia("8. Meaning Comparison", "8. arth ka antar samjhen (Meaning Comparison)") else "8. Meaning Comparison",
            subtitle = if (isHinglish) "Article badalte hi vaky ka arth kaise badal jaata hai" else if (isOdia) OdiaTranslations.getBilingualOdia("Explore how changing an article dramatically shifts context", "Article badalte hi vaky ka arth kaise badal jaata hai") else "Explore how changing an article dramatically shifts context",
            themeColor = Color(0xFF9333EA),
            themeBg = Color(0xFFFAF5FF),
            icon = Icons.Default.CompareArrows
        )

        Spacer(modifier = Modifier.height(12.dp))

        ArticlesPartCData.meaningComparisonItems.forEach { item ->
            MeaningComparisonCard(item = item, isHinglish = isHinglish)
            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}

@Composable
private fun MeaningComparisonCard(
    item: MeaningComparisonPracticeItem,
    isHinglish: Boolean
) {
    var isRevealed by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth().testTag("meaning_card_${item.id}"),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, Color(0xFFE9D5FF))
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Text(
                text = item.pairTitle,
                fontSize = 13.5.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF7E22CE)
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Sentence 1 Box
            Box(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(6.dp)).background(Color(0xFFF5F3FF)).padding(8.dp)
            ) {
                Column {
                    Text(
                        text = item.sentence1,
                        fontSize = 12.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF6B21A8)
                    )
                    Text(
                        text = "Meaning: ${item.meaning1}",
                        fontSize = 11.sp,
                        color = Color(0xFF4C1D95)
                    )
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Sentence 2 Box
            Box(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(6.dp)).background(Color(0xFFEFF6FF)).padding(8.dp)
            ) {
                Column {
                    Text(
                        text = item.sentence2,
                        fontSize = 12.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1E40AF)
                    )
                    Text(
                        text = "Meaning: ${item.meaning2}",
                        fontSize = 11.sp,
                        color = Color(0xFF1E3A8A)
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Prompt Box
            Box(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(6.dp)).background(Color(0xFFFAF5FF)).border(1.dp, Color(0xFFDDD6FE), RoundedCornerShape(6.dp)).padding(8.dp)
            ) {
                Column {
                    Text(
                        text = "❓ ${item.interactivePrompt}",
                        fontSize = 11.5.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color(0xFF581C87)
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    if (!isRevealed) {
                        Text(
                            text = "Tap here to check answer",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF9333EA),
                            modifier = Modifier.clickable { isRevealed = true }
                        )
                    } else {
                        Text(
                            text = "👉 Answer: ${item.promptAnswer}",
                            fontSize = 11.5.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF16A34A)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "📌 ${item.keyTakeaway}",
                fontSize = 10.5.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF6B21A8)
            )
        }
    }
}

// ══════════════════════════════════════════════════════════════════════════════
// SECTION 9: MIXED PRACTICE
// ══════════════════════════════════════════════════════════════════════════
@Composable
private fun PartCSectionMixedPractice(isHinglish: Boolean) {
    Column(modifier = Modifier.fillMaxWidth()) {
        PartCSectionBanner(
            sectionNumber = "9",
            title = if (isHinglish) "9. mishrit abhyas (Mixed Practice: A, AN, THE & Ø)" else if (isOdia) OdiaTranslations.getBilingualOdia("9. Mixed Practice (A, AN, THE & Ø)", "9. mishrit abhyas (Mixed Practice: A, AN, THE & Ø)") else "9. Mixed Practice (A, AN, THE & Ø)",
            subtitle = if (isHinglish) "ek saath kaee Articles vale jtil vakyon ka abhyas karein" else if (isOdia) OdiaTranslations.getBilingualOdia("Challenge yourself with multi-article sentences combining all 4 rules", "ek saath kaee Articles vale jtil vakyon ka abhyas karein") else "Challenge yourself with multi-article sentences combining all 4 rules",
            themeColor = Color(0xFFEA580C),
            themeBg = Color(0xFFFFF7ED),
            icon = Icons.Default.AutoAwesome
        )

        Spacer(modifier = Modifier.height(12.dp))

        ArticlesPartCData.mixedPracticeItems.forEach { question ->
            InteractiveMCQCard(
                question = question,
                isHinglish = isHinglish,
                themeColor = Color(0xFFEA580C)
            )
            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}

// ══════════════════════════════════════════════════════════════════════════════
// SECTION 10: 10-QUESTION MIXED REVIEW QUIZ (Master Test)
// ══════════════════════════════════════════════════════════════════════════
@Composable
private fun PartCSectionMixedReviewQuiz(
    isHinglish: Boolean,
    userAnswers: Map<String, String>,
    isSubmitted: Boolean,
    onAnswerSelected: (String, String) -> Unit,
    onSubmit: () -> Unit,
    onReset: () -> Unit
) {
    val totalQuestions = ArticlesPartCData.tenQuestionMixedReview.size
    val answeredCount = userAnswers.size
    val correctCount = ArticlesPartCData.tenQuestionMixedReview.count { q ->
        userAnswers[q.id] == q.correctOption
    }

    Column(modifier = Modifier.fillMaxWidth()) {
        PartCSectionBanner(
            sectionNumber = "10",
            title = if (isHinglish) "10. 10-prashnon ki mastar smeeksha kviz" else if (isOdia) OdiaTranslations.getBilingualOdia("10. 10-Question Mixed Review", "10. 10-prashnon ki mastar smeeksha kviz") else "10. 10-Question Mixed Review",
            subtitle = if (isHinglish) "Sabhi niymon (A, AN, THE, Ø) par aadharit antim preeksha" else if (isOdia) OdiaTranslations.getBilingualOdia("Comprehensive test covering all rules with instant scoring & feedback", "Sabhi niymon (A, AN, THE, Ø) par aadharit antim preeksha") else "Comprehensive test covering all rules with instant scoring & feedback",
            themeColor = Color(0xFF16A34A),
            themeBg = Color(0xFFF0FDF4),
            icon = Icons.Default.TaskAlt
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Quiz Dashboard Header Card
        Card(
            modifier = Modifier.fillMaxWidth().testTag("quiz_dashboard_header"),
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(
                containerColor = if (isSubmitted) Color(0xFF0F172A) else Color(0xFFF8FAFC)
            ),
            border = BorderStroke(1.dp, if (isSubmitted) Color(0xFF334155) else Color(0xFFCBD5E1))
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                if (!isSubmitted) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Progress: $answeredCount / $totalQuestions answered",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        )
                        Text(
                            text = "${(answeredCount * 100) / totalQuestions}%",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = PrimaryBlue
                        )
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    LinearProgressIndicator(
                        progress = { answeredCount.toFloat() / totalQuestions },
                        modifier = Modifier.fillMaxWidth().height(6.dp).clip(RoundedCornerShape(3.dp)),
                        color = PrimaryBlue,
                        trackColor = Color(0xFFE2E8F0),
                        strokeCap = StrokeCap.Round
                    )
                } else {
                    // Result Celebration View
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text(
                                text = if (correctCount >= 8) "🎉 Outstanding Mastery!" else if (correctCount >= 5) "👍 Good Effort!" else "📚 Keep Practicing!",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                            Text(
                                text = "Your Score: $correctCount / $totalQuestions (${(correctCount * 100) / totalQuestions}%)",
                                fontSize = 13.sp,
                                color = Color(0xFF38BDF8),
                                fontWeight = FontWeight.SemiBold
                            )
                        }

                        OutlinedButton(
                            onClick = onReset,
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White),
                            border = BorderStroke(1.dp, Color(0xFF38BDF8)),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Refresh,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Retake", fontSize = 12.sp)
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // 10 Questions List
        ArticlesPartCData.tenQuestionMixedReview.forEachIndexed { index, q ->
            val userAnswer = userAnswers[q.id]
            val isCorrect = userAnswer == q.correctOption

            Card(
                modifier = Modifier.fillMaxWidth().testTag("quiz_review_q_${q.id}"),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(
                    1.dp,
                    when {
                        isSubmitted && isCorrect -> Color(0xFF86EFAC)
                        isSubmitted &&!isCorrect -> Color(0xFFFECACA)
                        userAnswer!= null -> PrimaryBlue.copy(alpha = 0.5f)
                        else -> Color(0xFFE2E8F0)
                    }
                )
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier.clip(RoundedCornerShape(4.dp)).background(Color(0xFFF1F5F9)).padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = q.ruleCategory,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF475569)
                            )
                        }

                        if (isSubmitted) {
                            Text(
                                text = if (isCorrect) "✅ +1 Pt" else "❌ 0 Pt",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isCorrect) Color(0xFF16A34A) else Color(0xFFDC2626)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = q.sentenceWithBlank,
                        fontSize = 13.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )

                    if (isHinglish) {
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = if (isOdia) OdiaTranslations.getTranslation("", q.hindiTranslation) else q.hindiTranslation,
                            fontSize = 11.5.sp,
                            color = TextSecondary
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Option Buttons Grid (2x2)
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        q.options.chunked(2).forEach { rowOptions ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                rowOptions.forEach { opt ->
                                    val isSelected = userAnswer == opt
                                    val isTheCorrectOne = opt == q.correctOption

                                    Box(
                                        modifier = Modifier.weight(1f).clip(RoundedCornerShape(8.dp)).background(
                                                when {!isSubmitted && isSelected -> PrimaryBlue
                                                    isSubmitted && isTheCorrectOne -> Color(0xFF16A34A)
                                                    isSubmitted && isSelected &&!isTheCorrectOne -> Color(0xFFDC2626)
                                                    else -> Color(0xFFF8FAFC)
                                                }
                                            ).border(
                                                1.dp,
                                                when {!isSubmitted && isSelected -> PrimaryBlue
                                                    isSubmitted && isTheCorrectOne -> Color(0xFF16A34A)
                                                    isSubmitted && isSelected &&!isTheCorrectOne -> Color(0xFFDC2626)
                                                    else -> Color(0xFFCBD5E1)
                                                },
                                                RoundedCornerShape(8.dp)
                                            ).clickable(enabled =!isSubmitted) {
                                                onAnswerSelected(q.id, opt)
                                            }.padding(horizontal = 8.dp, vertical = 8.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = opt,
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = when {!isSubmitted && isSelected -> Color.White
                                                isSubmitted && (isTheCorrectOne || isSelected) -> Color.White
                                                else -> TextPrimary
                                            }
                                        )
                                    }
                                }
                            }
                        }
                    }

                    // Explanation displayed after submission
                    AnimatedVisibility(visible = isSubmitted) {
                        Column {
                            Spacer(modifier = Modifier.height(8.dp))
                            Box(
                                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(6.dp)).background(Color(0xFFF8FAFC)).border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(6.dp)).padding(8.dp)
                            ) {
                                Text(
                                    text = if (isHinglish) "💡 ${q.explanationHi}" else if (isOdia) OdiaTranslations.getBilingualOdia("💡 ${q.explanationEn}", "💡 ${q.explanationHi}") else "💡 ${q.explanationEn}",
                                    fontSize = 11.sp,
                                    color = Color(0xFF334155),
                                    lineHeight = 15.sp
                                )
                            }
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
        }

        // Submit Quiz Button
        if (!isSubmitted) {
            Spacer(modifier = Modifier.height(6.dp))
            Button(
                onClick = onSubmit,
                modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp).testTag("submit_mixed_review_quiz_button"),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF16A34A)),
                enabled = answeredCount > 0
            ) {
                Icon(
                    imageVector = Icons.Default.TaskAlt,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = if (answeredCount == totalQuestions) "Submit Final Quiz" else "Submit ($answeredCount/$totalQuestions answered)",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

// ══════════════════════════════════════════════════════════════════════════════
// INTERACTIVE MCQ CARD COMPONENT (Used in Sec 1 & Sec 9)
// ══════════════════════════════════════════════════════════════════════════
@Composable
private fun InteractiveMCQCard(
    question: ArticleQuizQuestion,
    isHinglish: Boolean,
    themeColor: Color
) {
    var selectedOption by remember { mutableStateOf<String?>(null) }
    var isAnswerRevealed by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth().testTag("mcq_card_${question.id}"),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, Color(0xFFE2E8F0))
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            // Category Badge
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Box(
                    modifier = Modifier.clip(RoundedCornerShape(4.dp)).background(Color(0xFFF1F5F9)).padding(horizontal = 6.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = question.ruleCategory,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF475569)
                    )
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = question.sentenceWithBlank,
                fontSize = 13.5.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )

            if (isHinglish) {
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = if (isOdia) OdiaTranslations.getTranslation("", question.hindiTranslation) else question.hindiTranslation,
                    fontSize = 11.5.sp,
                    color = TextSecondary
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            // 2x2 or 4x1 Option Grid
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                question.options.forEach { opt ->
                    val isChosen = selectedOption == opt
                    val isCorrect = opt == question.correctOption

                    Box(
                        modifier = Modifier.weight(1f).clip(RoundedCornerShape(8.dp)).background(
                                when {!isAnswerRevealed && isChosen -> themeColor
                                    isAnswerRevealed && isCorrect -> Color(0xFF16A34A)
                                    isAnswerRevealed && isChosen &&!isCorrect -> Color(0xFFDC2626)
                                    else -> Color(0xFFF8FAFC)
                                }
                            ).border(
                                1.dp,
                                when {!isAnswerRevealed && isChosen -> themeColor
                                    isAnswerRevealed && isCorrect -> Color(0xFF16A34A)
                                    isAnswerRevealed && isChosen &&!isCorrect -> Color(0xFFDC2626)
                                    else -> Color(0xFFCBD5E1)
                                },
                                RoundedCornerShape(8.dp)
                            ).clickable {
                                selectedOption = opt
                                isAnswerRevealed = true
                            }.padding(vertical = 8.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = opt,
                            fontSize = 11.5.sp,
                            fontWeight = FontWeight.Bold,
                            color = when {
                                (!isAnswerRevealed && isChosen) || (isAnswerRevealed && (isCorrect || isChosen)) -> Color.White
                                else -> TextPrimary
                            }
                        )
                    }
                }
            }

            // Explanation box
            AnimatedVisibility(visible = isAnswerRevealed) {
                Column {
                    Spacer(modifier = Modifier.height(8.dp))
                    Box(
                        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(6.dp)).background(
                                if (selectedOption == question.correctOption) Color(0xFFF0FDF4) else Color(0xFFFEF2F2)
                            ).border(
                                1.dp,
                                if (selectedOption == question.correctOption) Color(0xFFBBF7D0) else Color(0xFFFECACA),
                                RoundedCornerShape(6.dp)
                            ).padding(8.dp)
                    ) {
                        Text(
                            text = if (isHinglish) "💡 ${question.explanationHi}" else if (isOdia) OdiaTranslations.getBilingualOdia("💡 ${question.explanationEn}", "💡 ${question.explanationHi}") else "💡 ${question.explanationEn}",
                            fontSize = 11.sp,
                            color = if (selectedOption == question.correctOption) Color(0xFF166534) else Color(0xFF991B1B),
                            lineHeight = 15.sp
                        )
                    }
                }
            }
        }
    }
}

// ══════════════════════════════════════════════════════════════════════════════
// SECTION BANNER HELPER
// ══════════════════════════════════════════════════════════════════════════
@Composable
private fun PartCSectionBanner(
    sectionNumber: String,
    title: String,
    subtitle: String,
    themeColor: Color,
    themeBg: Color,
    icon: ImageVector
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = themeBg),
        border = BorderStroke(1.2.dp, themeColor.copy(alpha = 0.35f))
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Box(
                    modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(Color.White).padding(horizontal = 7.dp, vertical = 3.dp)
                ) {
                    Text(
                        text = "PART C • MODULE $sectionNumber OF 10",
                        fontSize = 9.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = themeColor,
                        letterSpacing = 0.5.sp
                    )
                }

                Box(
                    modifier = Modifier.size(26.dp).clip(CircleShape).background(themeColor),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(15.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = title,
                fontSize = 14.5.sp,
                fontWeight = FontWeight.Bold,
                color = themeColor,
                lineHeight = 20.sp
            )

            Spacer(modifier = Modifier.height(2.dp))

            Text(
                text = subtitle,
                fontSize = 11.5.sp,
                color = TextSecondary,
                lineHeight = 16.sp
            )
        }
    }
}

@Composable
private fun ArticlePartCFilterChip(
    title: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    activeColor: Color,
    testTag: String
) {
    Box(
        modifier = Modifier.testTag(testTag).clip(RoundedCornerShape(20.dp)).background(if (isSelected) activeColor else Color.White).border(
                1.dp,
                if (isSelected) activeColor else Color(0xFFCBD5E1),
                RoundedCornerShape(20.dp)
            ).clickable { onClick() }.padding(horizontal = 12.dp, vertical = 6.dp)
    ) {
        Text(
            text = title,
            color = if (isSelected) Color.White else TextPrimary,
            fontSize = 12.sp,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
        )
    }
}
