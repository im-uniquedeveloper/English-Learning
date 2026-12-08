package com.example.englishapp.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.englishapp.data.LanguageMode
import com.example.englishapp.data.OdiaTranslations
import com.example.englishapp.data.SentenceProgress
import com.example.englishapp.ui.components.LanguageToggle
import com.example.englishapp.ui.theme.PrimaryBlue
import com.example.englishapp.ui.theme.PrimaryBlueLight
import com.example.englishapp.ui.theme.PrimaryContainer
import com.example.englishapp.ui.theme.TextMuted
import com.example.englishapp.ui.theme.TextPrimary
import com.example.englishapp.ui.theme.TextSecondary

@Composable
fun GrammarScreen(
    username: String = "",
    currentLanguageMode: LanguageMode,
    sentenceProgress: SentenceProgress = SentenceProgress(),
    posProgress: SentenceProgress = SentenceProgress(),
    onLanguageToggle: (LanguageMode) -> Unit,
    onOpenFoundation: () -> Unit,
    onOpenCore: () -> Unit = {},
    onOpenBasicAdvanced: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val isHinglish = currentLanguageMode == LanguageMode.HINGLISH
    val isOdia = currentLanguageMode == LanguageMode.ODIA

    Surface(
        modifier = modifier
            .fillMaxSize()
            .statusBarsPadding()
            .navigationBarsPadding(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp, vertical = 14.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Top Header Section with Responsive Spacing & Alignment
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 500.dp)
                    .padding(bottom = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    modifier = Modifier
                        .weight(1f)
                        .padding(end = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(PrimaryContainer),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.AutoStories,
                            contentDescription = "Grammar Hub",
                            tint = PrimaryBlue,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Column(
                        modifier = Modifier.weight(1f, fill = false)
                    ) {
                        Text(
                            text = if (isHinglish) "Grammar" else if (isOdia) OdiaTranslations.getBilingualOdia("Grammar", "Grammar") else "Grammar Hub",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = if (isHinglish) "Complete Modules" else if (isOdia) OdiaTranslations.getBilingualOdia("Complete Modules", "Complete Modules") else "Complete Grammar Modules",
                            fontSize = 11.5.sp,
                            color = TextMuted,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                // Language toggle with fixed alignment
                LanguageToggle(
                    currentMode = currentLanguageMode,
                    onModeSelected = onLanguageToggle
                )
            }

            // 1. Foundation Card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 500.dp)
                    .testTag("foundation_card")
                    .clickable(onClick = onOpenFoundation),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                border = BorderStroke(1.dp, PrimaryBlueLight.copy(alpha = 0.25f))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp)
                ) {
                    // Badge & status row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(PrimaryContainer)
                                .padding(horizontal = 10.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = if (isHinglish) "buniyadee vyakaran • 5 Topics" else if (isOdia) OdiaTranslations.getBilingualOdia("Foundation • 5 Topics", "buniyadee vyakaran • 5 Topics") else "Foundation • 5 Topics",
                                color = PrimaryBlue,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(Color(0xFFDCFCE7))
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = if (isHinglish) "Ready • shuroo karein" else if (isOdia) OdiaTranslations.getBilingualOdia("Available • Ready", "Ready • shuroo karein") else "Available • Ready",
                                color = Color(0xFF15803D),
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(50.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .background(PrimaryContainer),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Layers,
                                contentDescription = "Foundation Category",
                                tint = PrimaryBlue,
                                modifier = Modifier.size(28.dp)
                            )
                        }

                        Spacer(modifier = Modifier.width(14.dp))

                        Column {
                            Text(
                                text = if (isOdia) OdiaTranslations.getBilingualOdia("Foundation", "buniyadee vyakaran") else "Foundation",
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                color = TextPrimary
                            )
                            Text(
                                text = if (isHinglish) "buniyadee vyakaran (Core Building Blocks)" else if (isOdia) OdiaTranslations.getBilingualOdia("Grammar Foundations & Rules", "buniyadee vyakaran (Core Building Blocks)") else "Grammar Foundations & Rules",
                                fontSize = 13.sp,
                                color = TextMuted
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = if (isHinglish) "English bolne aur likhne ki buniyad! Sentence Structure, Parts of Speech, Helping Verbs (Be, Have) aur Subject-Verb Agreement ke sabhi niyam aur practice yahan seekhein." else if (isOdia) OdiaTranslations.getBilingualOdia("The essential building blocks of English: master sentence structure, parts of speech, auxiliary verbs (be, have), and subject-verb agreement.", "English bolne aur likhne ki buniyad! Sentence Structure, Parts of Speech, Helping Verbs (Be, Have) aur Subject-Verb Agreement ke sabhi niyam aur practice yahan seekhein.") else "The essential building blocks of English: master sentence structure, parts of speech, auxiliary verbs (be, have), and subject-verb agreement.",
                        fontSize = 13.5.sp,
                        color = TextSecondary,
                        lineHeight = 19.sp
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    Button(
                        onClick = onOpenFoundation,
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 46.dp)
                            .testTag("start_foundation_learning_button"),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue)
                    ) {
                        Text(
                            text = if (isHinglish) "Start Learning (seekhna shuroo karein)" else if (isOdia) OdiaTranslations.getBilingualOdia("Start Learning", "Start Learning (seekhna shuroo karein)") else "Start Learning",
                            fontSize = 14.5.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = "Start Learning",
                            tint = Color.White,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // 2. Core Card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 500.dp)
                    .testTag("core_card")
                    .clickable(onClick = onOpenCore),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                border = BorderStroke(1.dp, PrimaryBlueLight.copy(alpha = 0.25f))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(PrimaryContainer)
                                .padding(horizontal = 10.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = if (isHinglish) "Core • 7 Topics" else if (isOdia) OdiaTranslations.getBilingualOdia("Core • 7 Topics", "Core • 7 Topics") else "Core • 7 Topics",
                                color = PrimaryBlue,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(Color(0xFFDCFCE7))
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = if (isHinglish) "Ready • shuroo karein" else if (isOdia) OdiaTranslations.getBilingualOdia("Available • Ready", "Ready • shuroo karein") else "Available • Ready",
                                color = Color(0xFF15803D),
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(50.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .background(PrimaryContainer),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Schedule,
                                contentDescription = "Core - Tenses",
                                tint = PrimaryBlue,
                                modifier = Modifier.size(28.dp)
                            )
                        }

                        Spacer(modifier = Modifier.width(14.dp))

                        Column {
                            Text(
                                text = if (isOdia) OdiaTranslations.getBilingualOdia("Core", "Core") else "Core",
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                color = TextPrimary
                            )
                            Text(
                                text = if (isHinglish) "Tenses, Modals, Articles, Prepositions & more" else if (isOdia) OdiaTranslations.getBilingualOdia("Tenses, Modals, Articles, Prepositions & more", "Tenses, Modals, Articles, Prepositions & more") else "Tenses, Modals, Articles, Prepositions & more",
                                fontSize = 13.sp,
                                color = TextMuted
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = if (isHinglish) "Tenses, Modals, WH-Questions, Articles, Prepositions, Conjunctions aur Imperatives ke 7 core topics ke niyam aur structures." else if (isOdia) OdiaTranslations.getBilingualOdia("Master Tenses, Modals, WH-Questions, Articles, Prepositions, Conjunctions, and Imperatives with rules, examples, and practice.", "Tenses, Modals, WH-Questions, Articles, Prepositions, Conjunctions aur Imperatives ke 7 core topics ke niyam aur structures.") else "Master Tenses, Modals, WH-Questions, Articles, Prepositions, Conjunctions, and Imperatives with rules, examples, and practice.",
                        fontSize = 13.5.sp,
                        color = TextSecondary,
                        lineHeight = 19.sp
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    Button(
                        onClick = onOpenCore,
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 46.dp)
                            .testTag("start_core_learning_button"),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue)
                    ) {
                        Text(
                            text = if (isHinglish) "Start Learning (seekhna shuroo karein)" else if (isOdia) OdiaTranslations.getBilingualOdia("Start Learning", "Start Learning (seekhna shuroo karein)") else "Start Learning",
                            fontSize = 14.5.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = "Start Learning",
                            tint = Color.White,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // 3. Basic-Advanced Card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 500.dp)
                    .testTag("basic_advanced_card")
                    .clickable(onClick = onOpenBasicAdvanced),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                border = BorderStroke(1.dp, PrimaryBlueLight.copy(alpha = 0.25f))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(PrimaryContainer)
                                .padding(horizontal = 10.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = if (isHinglish) "Basic-Advanced • 10 Topics" else if (isOdia) OdiaTranslations.getBilingualOdia("Basic-Advanced • 10 Topics", "Basic-Advanced • 10 Topics") else "Basic-Advanced • 10 Topics",
                                color = PrimaryBlue,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(Color(0xFFDCFCE7))
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = if (isHinglish) "Ready • shuroo karein" else if (isOdia) OdiaTranslations.getBilingualOdia("Available • Ready", "Ready • shuroo karein") else "Available • Ready",
                                color = Color(0xFF15803D),
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(50.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .background(PrimaryContainer),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Psychology,
                                contentDescription = "Basic-Advanced Category",
                                tint = PrimaryBlue,
                                modifier = Modifier.size(28.dp)
                            )
                        }

                        Spacer(modifier = Modifier.width(14.dp))

                        Column {
                            Text(
                                text = if (isOdia) OdiaTranslations.getBilingualOdia("Basic-Advanced", "Basic-Advanced") else "Basic-Advanced",
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                color = TextPrimary
                            )
                            Text(
                                text = if (isHinglish) "Comparatives, Conditionals, Passive & more" else if (isOdia) OdiaTranslations.getBilingualOdia("10 Topics for Natural & Fluent Speaking", "Comparatives, Conditionals, Passive & more") else "10 Topics for Natural & Fluent Speaking",
                                fontSize = 13.sp,
                                color = TextMuted
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = if (isHinglish) "Comparatives & Superlatives, Adverbs, Gerunds & Infinitives, Conditionals, Relative Clauses, Question Tags, Passive Voice, Reported Speech, Phrasal Verbs aur Spoken Patterns ke 10 intermediate topics." else if (isOdia) OdiaTranslations.getBilingualOdia("Master 10 essential topics: Comparatives, Adverbs, Gerunds & Infinitives, Conditionals, Relative Clauses, Question Tags, Passive Voice, Reported Speech, Phrasal Verbs, and Spoken Patterns.", "Comparatives & Superlatives, Adverbs, Gerunds & Infinitives, Conditionals, Relative Clauses, Question Tags, Passive Voice, Reported Speech, Phrasal Verbs aur Spoken Patterns ke 10 intermediate topics.") else "Master 10 essential topics: Comparatives, Adverbs, Gerunds & Infinitives, Conditionals, Relative Clauses, Question Tags, Passive Voice, Reported Speech, Phrasal Verbs, and Spoken Patterns.",
                        fontSize = 13.5.sp,
                        color = TextSecondary,
                        lineHeight = 19.sp
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    Button(
                        onClick = onOpenBasicAdvanced,
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 46.dp)
                            .testTag("start_basic_adv_learning_button"),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue)
                    ) {
                        Text(
                            text = if (isHinglish) "Start Learning (seekhna shuroo karein)" else if (isOdia) OdiaTranslations.getBilingualOdia("Start Learning", "Start Learning (seekhna shuroo karein)") else "Start Learning",
                            fontSize = 14.5.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = "Start Learning",
                            tint = Color.White,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(28.dp))
        }
    }
}
