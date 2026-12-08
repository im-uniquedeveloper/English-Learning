package com.example.englishapp.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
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
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CheckCircleOutline
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Today
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.englishapp.data.LanguageMode
import com.example.englishapp.data.OdiaTranslations
import com.example.englishapp.ui.components.LanguageToggle
import com.example.englishapp.ui.theme.BorderLight
import com.example.englishapp.ui.theme.PrimaryBlue
import com.example.englishapp.ui.theme.PrimaryBlueLight
import com.example.englishapp.ui.theme.PrimaryContainer
import com.example.englishapp.ui.theme.SuccessContainer
import com.example.englishapp.ui.theme.SuccessGreen
import com.example.englishapp.ui.theme.TextMuted
import com.example.englishapp.ui.theme.TextPrimary
import com.example.englishapp.ui.theme.TextSecondary
import com.example.englishapp.util.TtsManager

@Composable
fun HomeScreen(
    username: String,
    currentLanguageMode: LanguageMode,
    lastTopicTitle: String,
    lastTopicModule: String,
    isDailyPracticeCompleted: Boolean,
    onLanguageToggle: (LanguageMode) -> Unit,
    onResumeLastTopic: () -> Unit,
    onOpenGrammar: () -> Unit,
    onOpenSpoken: () -> Unit,
    onOpenPractice: () -> Unit,
    onOpenDailyNotes: () -> Unit,
    onToggleDailyPractice: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val isHinglish = currentLanguageMode == LanguageMode.HINGLISH
    val isOdia = currentLanguageMode == LanguageMode.ODIA

    val currentlyPlayingText by TtsManager.currentlyPlayingText.collectAsState()
    var showExplanation by remember { mutableStateOf(false) }

    val safeTopicTitle = if (lastTopicTitle.contains("Do Verb", ignoreCase = true) || lastTopicTitle.contains("do/does/did", ignoreCase = true)) {
        "Be Verbs (is/am/are/was/were)"
    } else {
        lastTopicTitle
    }
    val safeTopicModule = if (lastTopicTitle.contains("Do Verb", ignoreCase = true)) {
        "Foundation"
    } else {
        lastTopicModule
    }

    val dailyEnglishSentence = "I learn new words every day."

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
                .padding(horizontal = 18.dp, vertical = 14.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // 1. Clean, Simple Welcome Greeting with Language Toggle
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 500.dp)
                    .padding(bottom = 18.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(end = 8.dp)
                ) {
                    Text(
                        text = if (isOdia) {
                            if (username.isNotBlank()) "ନମସ୍କାର, $username! 👋" else "ସ୍ୱାଗତ! 👋"
                        } else if (username.isNotBlank()) {
                            "Hello, $username! 👋"
                        } else {
                            "Welcome! 👋"
                        },
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = if (isHinglish) {
                            "Aaj aap kya seekhna chahte hain?"
                        } else if (isOdia) {
                            OdiaTranslations.getBilingualOdia(
                                "Ready to practice your English today?",
                                "Aaj aap kya seekhna chahte hain?"
                            )
                        } else {
                            "Ready to practice your English today?"
                        },
                        fontSize = 12.5.sp,
                        color = TextMuted,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                LanguageToggle(
                    currentMode = currentLanguageMode,
                    onModeSelected = onLanguageToggle
                )
            }

            // 2. Continue Learning Card (Jumps back into the last topic)
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 500.dp)
                    .testTag("continue_learning_card")
                    .clickable(onClick = onResumeLastTopic),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                border = BorderStroke(1.dp, PrimaryBlueLight.copy(alpha = 0.25f))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(34.dp)
                                    .clip(CircleShape)
                                    .background(PrimaryContainer),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.School,
                                    contentDescription = "Continue Learning",
                                    tint = PrimaryBlue,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = if (isHinglish) "Aapki Padhai Jari Rakhein" else if (isOdia) OdiaTranslations.getBilingualOdia("Continue Learning", "Aapki Padhai Jari Rakhein") else "Continue Learning",
                                fontSize = 14.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = TextPrimary
                            )
                        }

                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(PrimaryContainer)
                                .padding(horizontal = 8.dp, vertical = 3.dp)
                        ) {
                            Text(
                                text = if (isOdia) OdiaTranslations.getBilingualOdia(safeTopicModule, safeTopicModule) else safeTopicModule,
                                color = PrimaryBlue,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = if (isOdia) OdiaTranslations.getBilingualOdia(safeTopicTitle, safeTopicTitle) else safeTopicTitle,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryBlue
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = if (isHinglish) {
                            "Pichhla topic jahan chhoda tha, wahin se shuroo karein."
                        } else if (isOdia) {
                            OdiaTranslations.getBilingualOdia(
                                "Resume right where you left off in your grammar journey.",
                                "Pichhla topic jahan chhoda tha, wahin se shuroo karein."
                            )
                        } else {
                            "Resume right where you left off in your grammar journey."
                        },
                        fontSize = 12.5.sp,
                        color = TextSecondary,
                        lineHeight = 17.sp
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    Button(
                        onClick = onResumeLastTopic,
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 44.dp)
                            .testTag("resume_last_topic_button"),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue)
                    ) {
                        Text(
                            text = if (isHinglish) "Resume (Jari Rakhein)" else if (isOdia) OdiaTranslations.getBilingualOdia("Resume Topic", "Resume (Jari Rakhein)") else "Resume Topic",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = "Resume Topic",
                            tint = Color.White,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // 3. Quick Access Cards (Grammar, Spoken, Practice, Daily Notes)
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 500.dp)
            ) {
                Text(
                    text = if (isHinglish) "Quick Access (Jaldi Pahunchein)" else if (isOdia) OdiaTranslations.getBilingualOdia("Quick Access", "Quick Access (Jaldi Pahunchein)") else "Quick Access",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary,
                    modifier = Modifier.padding(bottom = 12.dp)
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    QuickAccessCard(
                        title = if (isHinglish) "Grammar" else if (isOdia) OdiaTranslations.getBilingualOdia("Grammar", "Grammar") else "Grammar",
                        subtitle = if (isHinglish) "Niyam & Rules" else if (isOdia) "ନିୟମ ଓ ଅଧ୍ୟାୟ" else "Rules & Hub",
                        icon = Icons.Default.AutoStories,
                        iconBgColor = PrimaryContainer,
                        iconTint = PrimaryBlue,
                        testTag = "quick_access_grammar",
                        onClick = onOpenGrammar,
                        modifier = Modifier.weight(1f)
                    )

                    QuickAccessCard(
                        title = if (isHinglish) "Spoken" else if (isOdia) OdiaTranslations.getBilingualOdia("Spoken", "Spoken") else "Spoken",
                        subtitle = if (isHinglish) "Bolne Ka Abhyas" else if (isOdia) "କଥାବାର୍ତ୍ତା ଅଭ୍ୟାସ" else "Speaking Flow",
                        icon = Icons.Default.Mic,
                        iconBgColor = Color(0xFFEDE9FE),
                        iconTint = Color(0xFF6D28D9),
                        testTag = "quick_access_spoken",
                        onClick = onOpenSpoken,
                        modifier = Modifier.weight(1f)
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    QuickAccessCard(
                        title = if (isHinglish) "Practice" else if (isOdia) OdiaTranslations.getBilingualOdia("Practice", "Practice") else "Practice",
                        subtitle = if (isHinglish) "Quiz & Questions" else if (isOdia) "କ୍ୱିଜ୍ ଓ ପ୍ରଶ୍ନୋତ୍ତର" else "Quizzes & Drills",
                        icon = Icons.Default.Psychology,
                        iconBgColor = Color(0xFFFEF3C7),
                        iconTint = Color(0xFFD97706),
                        testTag = "quick_access_practice",
                        onClick = onOpenPractice,
                        modifier = Modifier.weight(1f)
                    )

                    QuickAccessCard(
                        title = if (isHinglish) "Daily Notes" else if (isOdia) OdiaTranslations.getBilingualOdia("Daily Notes", "Daily Notes") else "Daily Notes",
                        subtitle = if (isHinglish) "Apne Notes" else if (isOdia) "ସଂରକ୍ଷିତ ନୋଟ୍ସ" else "Saved Notes",
                        icon = Icons.Default.BookmarkBorder,
                        iconBgColor = Color(0xFFDCFCE7),
                        iconTint = Color(0xFF15803D),
                        testTag = "quick_access_daily_notes",
                        onClick = onOpenDailyNotes,
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(22.dp))

            // 4. Today's Practice Section (One short, simple daily English task)
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 500.dp)
                    .testTag("todays_practice_card"),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                border = BorderStroke(1.dp, BorderLight)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp)
                ) {
                    // Header row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(34.dp)
                                    .clip(CircleShape)
                                    .background(if (isDailyPracticeCompleted) SuccessContainer else Color(0xFFFEF3C7)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = if (isDailyPracticeCompleted) Icons.Default.CheckCircle else Icons.Default.Today,
                                    contentDescription = "Today's Task",
                                    tint = if (isDailyPracticeCompleted) SuccessGreen else Color(0xFFD97706),
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text(
                                    text = if (isHinglish) "Aaj Ki Practice" else if (isOdia) OdiaTranslations.getBilingualOdia("Today's Practice", "Aaj Ki Practice") else "Today's Practice",
                                    fontSize = 14.5.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = TextPrimary
                                )
                                Text(
                                    text = if (isHinglish) "Daily Short Task" else if (isOdia) OdiaTranslations.getBilingualOdia("Daily Short Task", "Daily Short Task") else "Daily Short Task",
                                    fontSize = 11.sp,
                                    color = TextMuted
                                )
                            }
                        }

                        if (isDailyPracticeCompleted) {
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(SuccessContainer)
                                    .padding(horizontal = 8.dp, vertical = 3.dp)
                            ) {
                                Text(
                                    text = if (isOdia) "ସମ୍ପୂର୍ଣ୍ଣ ✓" else "Done ✓",
                                    color = SuccessGreen,
                                    fontSize = 11.5.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // Task prompt
                    Text(
                        text = if (isHinglish) {
                            "Task: Is vakya ko English mein bole aur samjhein:"
                        } else if (isOdia) {
                            OdiaTranslations.getBilingualOdia(
                                "Task: Translate and speak this sentence in English:",
                                "Task: Is vakya ko English mein bole aur samjhein:"
                            )
                        } else {
                            "Task: Translate and speak this sentence in English:"
                        },
                        fontSize = 12.5.sp,
                        color = TextSecondary
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    // Regional Prompt Box
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
                            .padding(horizontal = 14.dp, vertical = 10.dp)
                    ) {
                        Text(
                            text = if (isOdia) {
                                "“ମୁଁ ପ୍ରତିଦିନ ନୂଆ ଶବ୍ଦ ଶିଖେ।”"
                            } else if (isHinglish) {
                                "“Main har din naye shabd seekhta hoon.”"
                            } else {
                                "“I acquire new vocabulary every single day.”"
                            },
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium,
                            color = TextPrimary
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Target English Sentence with Teacher Audio
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(PrimaryContainer.copy(alpha = 0.6f))
                            .padding(start = 14.dp, end = 6.dp, top = 8.dp, bottom = 8.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = dailyEnglishSentence,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                color = PrimaryBlue,
                                modifier = Modifier.weight(1f)
                            )

                            IconButton(
                                onClick = {
                                    TtsManager.speak(context, dailyEnglishSentence)
                                },
                                modifier = Modifier
                                    .size(38.dp)
                                    .testTag("play_daily_audio_button")
                            ) {
                                Icon(
                                    imageVector = if (currentlyPlayingText == dailyEnglishSentence) Icons.AutoMirrored.Filled.VolumeUp else Icons.Filled.PlayArrow,
                                    contentDescription = "Listen to Pronunciation",
                                    tint = PrimaryBlue,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                    }

                    // Explanation Toggle & Content
                    AnimatedVisibility(
                        visible = showExplanation,
                        enter = fadeIn() + expandVertically(),
                        exit = fadeOut() + shrinkVertically()
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 10.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .background(Color(0xFFF1F5F9))
                                .padding(12.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Default.Lightbulb,
                                    contentDescription = "Tip",
                                    tint = Color(0xFFD97706),
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = if (isHinglish) "Structure Note" else if (isOdia) "ବାକ୍ୟ ଗଠନ ବିଶ୍ଳେଷଣ" else "Sentence Breakdown",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = TextPrimary
                                )
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = if (isOdia) {
                                    "କର୍ତ୍ତା (I) + ମୁଖ୍ୟ କ୍ରିୟା (learn) + କର୍ମ (new words) + ସମୟସୂଚକ (every day)।"
                                } else {
                                    "Subject (I) + Base Verb (learn) + Object (new words) + Time Expression (every day)."
                                },
                                fontSize = 12.sp,
                                color = TextSecondary,
                                lineHeight = 16.sp
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Actions row: Toggle Breakdown & Mark Completed
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedButton(
                            onClick = { showExplanation = !showExplanation },
                            modifier = Modifier
                                .weight(1f)
                                .heightIn(min = 40.dp)
                                .testTag("toggle_explanation_button"),
                            shape = RoundedCornerShape(10.dp),
                            border = BorderStroke(1.dp, PrimaryBlueLight.copy(alpha = 0.5f))
                        ) {
                            Text(
                                text = if (showExplanation) {
                                    if (isOdia) "ଟିପ୍ସ ଲୁଚାନ୍ତୁ" else "Hide Tip"
                                } else {
                                    if (isOdia) "ଟିପ୍ସ ଦେଖନ୍ତୁ" else "View Tip"
                                },
                                fontSize = 12.5.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = PrimaryBlue
                            )
                        }

                        Button(
                            onClick = onToggleDailyPractice,
                            modifier = Modifier
                                .weight(1.2f)
                                .heightIn(min = 40.dp)
                                .testTag("toggle_daily_practice_button"),
                            shape = RoundedCornerShape(10.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (isDailyPracticeCompleted) SuccessGreen else PrimaryBlue
                            )
                        ) {
                            Icon(
                                imageVector = if (isDailyPracticeCompleted) Icons.Default.CheckCircle else Icons.Default.CheckCircleOutline,
                                contentDescription = "Complete Daily Practice",
                                tint = Color.White,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = if (isDailyPracticeCompleted) {
                                    if (isOdia) "ସମ୍ପୂର୍ଣ୍ଣ ହୋଇଛି" else "Completed"
                                } else {
                                    if (isOdia) "ସମାପ୍ତ କରନ୍ତୁ" else "Mark Done"
                                },
                                fontSize = 12.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(28.dp))
        }
    }
}

@Composable
private fun QuickAccessCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    iconBgColor: Color,
    iconTint: Color,
    testTag: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .testTag(testTag)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        border = BorderStroke(1.dp, BorderLight)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(38.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(iconBgColor),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = iconTint,
                    modifier = Modifier.size(20.dp)
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = title,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Text(
                text = subtitle,
                fontSize = 11.sp,
                color = TextMuted,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
