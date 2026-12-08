package com.example.englishapp.ui.screens

import com.example.englishapp.data.isOdia

import com.example.englishapp.data.OdiaTranslations

import androidx.activity.compose.BackHandler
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
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.FlashOn
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material.icons.filled.Link
import androidx.compose.material.icons.filled.NearMe
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.englishapp.data.LanguageMode
import com.example.englishapp.ui.components.LanguageToggle
import com.example.englishapp.ui.theme.PrimaryBlue
import com.example.englishapp.ui.theme.PrimaryBlueLight
import com.example.englishapp.ui.theme.PrimaryContainer
import com.example.englishapp.ui.theme.TextMuted
import com.example.englishapp.ui.theme.TextPrimary
import com.example.englishapp.ui.theme.TextSecondary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CoreScreen(
    currentLanguageMode: LanguageMode,
    onLanguageToggle: (LanguageMode) -> Unit,
    onOpenTenses: () -> Unit,
    onOpenModals: () -> Unit = {},
    onOpenWhQuestions: () -> Unit = {},
    onOpenArticles: () -> Unit = {},
    onOpenPrepositions: () -> Unit = {},
    onOpenConjunctions: () -> Unit = {},
    onOpenImperativesAndRequests: () -> Unit = {},
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isHinglish = currentLanguageMode == LanguageMode.HINGLISH
    val isOdia = currentLanguageMode == LanguageMode.ODIA

    // Intercept hardware/system back gesture to navigate back to Grammar (Home)
    BackHandler(enabled = true) {
        onBack()
    }

    Surface(
        modifier = modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Top App Bar with back button
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = if (isHinglish) "Core (kor vyakaran)" else if (isOdia) OdiaTranslations.getBilingualOdia("Core Grammar", "Core (kor vyakaran)") else "Core Grammar",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        )
                        Text(
                            text = if (isHinglish) "7 Core Topics • Chunein aur padhein" else if (isOdia) OdiaTranslations.getBilingualOdia("7 Core Topics • Tap to learn", "7 Core Topics • Chunein aur padhein") else "7 Core Topics • Tap to learn",
                            fontSize = 12.sp,
                            color = TextMuted
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("core_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back to Grammar",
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

            Column(
                modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 20.dp, vertical = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Overview Hero Card
                Card(
                    modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp).testTag("core_overview_card"),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = PrimaryContainer.copy(alpha = 0.55f)
                    ),
                    border = BorderStroke(1.dp, PrimaryBlueLight.copy(alpha = 0.25f))
                ) {
                    Row(
                        modifier = Modifier.padding(18.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier.size(46.dp).clip(CircleShape).background(PrimaryBlue),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Layers,
                                contentDescription = "Core Pillar",
                                tint = Color.White,
                                modifier = Modifier.size(24.dp)
                            )
                        }

                        Spacer(modifier = Modifier.width(14.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = if (isHinglish) "Core Grammar Mastery" else if (isOdia) OdiaTranslations.getBilingualOdia("Core Grammar Mastery", "Core Grammar Mastery") else "Core Grammar Mastery",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = PrimaryBlue
                            )
                            Spacer(modifier = Modifier.height(3.dp))
                            Text(
                                text = if (isHinglish) "Core section mein English ke 7 zaroori topics shamil hain: Tenses, Modals, WH-Questions, Articles, Prepositions, Conjunctions aur Imperatives." else if (isOdia) OdiaTranslations.getBilingualOdia("Master core English structures across 7 essential topics: Tenses, Modals, WH-Questions, Articles, Prepositions, Conjunctions, and Imperatives.", "Core section mein English ke 7 zaroori topics shamil hain: Tenses, Modals, WH-Questions, Articles, Prepositions, Conjunctions aur Imperatives.") else "Master core English structures across 7 essential topics: Tenses, Modals, WH-Questions, Articles, Prepositions, Conjunctions, and Imperatives.",
                                fontSize = 12.5.sp,
                                color = TextSecondary,
                                lineHeight = 17.sp
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Section Title
                Row(
                    modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp).padding(horizontal = 4.dp, vertical = 2.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (isHinglish) "Core Topics (7 vishay)" else if (isOdia) OdiaTranslations.getBilingualOdia("Core Topics (7 Topics)", "Core Topics (7 vishay)") else "Core Topics (7 Topics)",
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Topic 1: Tenses (Unchanged)
                CoreTopicCard(
                    topicNumber = "TOPIC 01",
                    title = "Tenses",
                    subtitle = if (isHinglish) "kal (Master All 12 Tenses)" else if (isOdia) OdiaTranslations.getBilingualOdia("Master All 12 Tenses", "kal (Master All 12 Tenses)") else "Master All 12 Tenses",
                    description = if (isHinglish) "Tense = Time + Action! Present, Past aur Future ke sabhi 12 tenses ke niyam, helping verbs, formulas aur daily structures aasaani se seekhein." else if (isOdia) OdiaTranslations.getBilingualOdia("Understand Tense = Time + Action. Master all 12 tenses across Present, Past, and Future with formulas, usage rules, and daily sentence structures.", "Tense = Time + Action! Present, Past aur Future ke sabhi 12 tenses ke niyam, helping verbs, formulas aur daily structures aasaani se seekhein.") else "Understand Tense = Time + Action. Master all 12 tenses across Present, Past, and Future with formulas, usage rules, and daily sentence structures.",
                    icon = Icons.Default.Schedule,
                    iconBgColor = Color(0xFFE0F2FE),
                    iconTintColor = Color(0xFF0284C7),
                    statusBadgeText = if (isHinglish) "Ready • shuroo karein" else if (isOdia) OdiaTranslations.getBilingualOdia("Ready to start", "Ready • shuroo karein") else "Ready to start",
                    statusBadgeBgColor = Color(0xFFDCFCE7),
                    statusBadgeTextColor = Color(0xFF15803D),
                    testTag = "core_topic_tenses",
                    onClick = onOpenTenses,
                    isHinglish = isHinglish,
                    isOdia = isOdia
                )

                Spacer(modifier = Modifier.height(14.dp))

                // Topic 2: Modals
                CoreTopicCard(
                    topicNumber = "TOPIC 02",
                    title = "Modals",
                    subtitle = if (isHinglish) "Modal Verbs (can, could, may, might, should...)" else if (isOdia) OdiaTranslations.getBilingualOdia("Modal Auxiliary Verbs & Usage", "Modal Verbs (can, could, may, might, should...)") else "Modal Auxiliary Verbs & Usage",
                    description = if (isHinglish) "Can, could, may, might, should, must, would, ought to ke rules, permission, ability aur advice ke structures." else if (isOdia) OdiaTranslations.getBilingualOdia("Master modal auxiliary verbs to express ability, permission, obligation, possibility, and advice with clear rules.", "Can, could, may, might, should, must, would, ought to ke rules, permission, ability aur advice ke structures.") else "Master modal auxiliary verbs to express ability, permission, obligation, possibility, and advice with clear rules.",
                    icon = Icons.Default.FlashOn,
                    iconBgColor = Color(0xFFEDE9FE),
                    iconTintColor = Color(0xFF7C3AED),
                    statusBadgeText = if (isHinglish) "Ready" else if (isOdia) OdiaTranslations.getBilingualOdia("Ready", "Ready") else "Ready",
                    statusBadgeBgColor = Color(0xFFEDE9FE),
                    statusBadgeTextColor = Color(0xFF7C3AED),
                    testTag = "core_topic_modals",
                    onClick = onOpenModals,
                    isHinglish = isHinglish,
                    isOdia = isOdia
                )

                Spacer(modifier = Modifier.height(14.dp))

                // Topic 3: WH-Question Family
                CoreTopicCard(
                    topicNumber = "TOPIC 03",
                    title = "WH-Question Family",
                    subtitle = if (isHinglish) "What, Why, Where, When, Who, How..." else if (isOdia) OdiaTranslations.getBilingualOdia("Question Words & Formations", "What, Why, Where, When, Who, How...") else "Question Words & Formations",
                    description = if (isHinglish) "What, Why, Where, When, Who, Whom, Whose, Which aur How se sawal banane ke niyam aur daily conversation structures." else if (isOdia) OdiaTranslations.getBilingualOdia("Learn to ask clear, effective questions using What, Why, Where, When, Who, Which, Whose, Whom, and How.", "What, Why, Where, When, Who, Whom, Whose, Which aur How se sawal banane ke niyam aur daily conversation structures.") else "Learn to ask clear, effective questions using What, Why, Where, When, Who, Which, Whose, Whom, and How.",
                    icon = Icons.Default.HelpOutline,
                    iconBgColor = Color(0xFFFEF3C7),
                    iconTintColor = Color(0xFFD97706),
                    statusBadgeText = if (isHinglish) "Ready" else if (isOdia) OdiaTranslations.getBilingualOdia("Ready", "Ready") else "Ready",
                    statusBadgeBgColor = Color(0xFFFEF3C7),
                    statusBadgeTextColor = Color(0xFFD97706),
                    testTag = "core_topic_wh_questions",
                    onClick = onOpenWhQuestions,
                    isHinglish = isHinglish,
                    isOdia = isOdia
                )

                Spacer(modifier = Modifier.height(14.dp))

                // Topic 4: Articles
                CoreTopicCard(
                    topicNumber = "TOPIC 04",
                    title = "Articles",
                    subtitle = if (isHinglish) "A, An, The & Zero Article ke Niyam" else if (isOdia) OdiaTranslations.getBilingualOdia("Definite & Indefinite Articles", "A, An, The & Zero Article ke Niyam") else "Definite & Indefinite Articles",
                    description = if (isHinglish) "A, An aur The ke prayog, vowel sounds, specific vs general cheezein aur Zero Article ke ahem niyam." else if (isOdia) OdiaTranslations.getBilingualOdia("Understand indefinite (A, An) and definite (The) articles, sound-based rules, and when not to use any article.", "A, An aur The ke prayog, vowel sounds, specific vs general cheezein aur Zero Article ke ahem niyam.") else "Understand indefinite (A, An) and definite (The) articles, sound-based rules, and when not to use any article.",
                    icon = Icons.Default.Description,
                    iconBgColor = Color(0xFFEEF2FF),
                    iconTintColor = Color(0xFF4F46E5),
                    statusBadgeText = if (isHinglish) "Ready" else if (isOdia) OdiaTranslations.getBilingualOdia("Ready", "Ready") else "Ready",
                    statusBadgeBgColor = Color(0xFFEEF2FF),
                    statusBadgeTextColor = Color(0xFF4F46E5),
                    testTag = "core_topic_articles",
                    onClick = onOpenArticles,
                    isHinglish = isHinglish,
                    isOdia = isOdia
                )

                Spacer(modifier = Modifier.height(14.dp))

                // Topic 5: Prepositions
                CoreTopicCard(
                    topicNumber = "TOPIC 05",
                    title = "Prepositions",
                    subtitle = if (isHinglish) "in, on, at, by, for, with, under..." else if (isOdia) OdiaTranslations.getBilingualOdia("Time, Place & Direction Prepositions", "in, on, at, by, for, with, under...") else "Time, Place & Direction Prepositions",
                    description = if (isHinglish) "Samay, sthan aur disha batane wale prepositions jaise in, on, at, into, onto, between, among ke niyam aur prayog." else if (isOdia) OdiaTranslations.getBilingualOdia("Master prepositions of time, place, direction, and motion with intuitive visual rules and practical examples.", "Samay, sthan aur disha batane wale prepositions jaise in, on, at, into, onto, between, among ke niyam aur prayog.") else "Master prepositions of time, place, direction, and motion with intuitive visual rules and practical examples.",
                    icon = Icons.Default.NearMe,
                    iconBgColor = Color(0xFFFCE7F3),
                    iconTintColor = Color(0xFFDB2777),
                    statusBadgeText = if (isHinglish) "Ready" else if (isOdia) OdiaTranslations.getBilingualOdia("Ready", "Ready") else "Ready",
                    statusBadgeBgColor = Color(0xFFFCE7F3),
                    statusBadgeTextColor = Color(0xFFDB2777),
                    testTag = "core_topic_prepositions",
                    onClick = onOpenPrepositions,
                    isHinglish = isHinglish,
                    isOdia = isOdia
                )

                Spacer(modifier = Modifier.height(14.dp))

                // Topic 6: Conjunctions
                CoreTopicCard(
                    topicNumber = "TOPIC 06",
                    title = "Conjunctions",
                    subtitle = if (isHinglish) "and, but, because, although, so..." else if (isOdia) OdiaTranslations.getBilingualOdia("Coordinating & Subordinating Connectors", "and, but, because, although, so...") else "Coordinating & Subordinating Connectors",
                    description = if (isHinglish) "Do shabdon ya vaakyon ko jodne wale connectors: and, but, so, because, although, either..or, neither..nor ke niyam." else if (isOdia) OdiaTranslations.getBilingualOdia("Connect words, phrases, and clauses smoothly using coordinating, subordinating, and correlative conjunctions.", "Do shabdon ya vaakyon ko jodne wale connectors: and, but, so, because, although, either..or, neither..nor ke niyam.") else "Connect words, phrases, and clauses smoothly using coordinating, subordinating, and correlative conjunctions.",
                    icon = Icons.Default.Link,
                    iconBgColor = Color(0xFFDCFCE7),
                    iconTintColor = Color(0xFF059669),
                    statusBadgeText = if (isHinglish) "Ready" else if (isOdia) OdiaTranslations.getBilingualOdia("Ready", "Ready") else "Ready",
                    statusBadgeBgColor = Color(0xFFDCFCE7),
                    statusBadgeTextColor = Color(0xFF15803D),
                    testTag = "core_topic_conjunctions",
                    onClick = onOpenConjunctions,
                    isHinglish = isHinglish,
                    isOdia = isOdia
                )

                Spacer(modifier = Modifier.height(14.dp))

                // Topic 7: Imperatives and Requests
                CoreTopicCard(
                    topicNumber = "TOPIC 07",
                    title = "Imperatives and Requests",
                    subtitle = if (isHinglish) "Aadhesh, sujhav aur nivedan (Orders, Requests)" else if (isOdia) OdiaTranslations.getBilingualOdia("Commands, Instructions & Polite Requests", "Aadhesh, sujhav aur nivedan (Orders, Requests)") else "Commands, Instructions & Polite Requests",
                    description = if (isHinglish) "Aadesh dena, nivedan karna, manahi (Don't), sujhav aur daily conversation ke direct expressions seekhein." else if (isOdia) OdiaTranslations.getBilingualOdia("Form direct commands, polite requests with Please/Could you, instructions, warnings, and suggestions effortlessly.", "Aadesh dena, nivedan karna, manahi (Don't), sujhav aur daily conversation ke direct expressions seekhein.") else "Form direct commands, polite requests with Please/Could you, instructions, warnings, and suggestions effortlessly.",
                    icon = Icons.Default.RecordVoiceOver,
                    iconBgColor = Color(0xFFFFEDD5),
                    iconTintColor = Color(0xFFEA580C),
                    statusBadgeText = if (isHinglish) "Ready" else if (isOdia) OdiaTranslations.getBilingualOdia("Ready", "Ready") else "Ready",
                    statusBadgeBgColor = Color(0xFFFFEDD5),
                    statusBadgeTextColor = Color(0xFFEA580C),
                    testTag = "core_topic_imperatives_and_requests",
                    onClick = onOpenImperativesAndRequests,
                    isHinglish = isHinglish,
                    isOdia = isOdia
                )

                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}

@Composable
private fun CoreTopicCard(
    topicNumber: String,
    title: String,
    subtitle: String,
    description: String,
    icon: ImageVector,
    iconBgColor: Color,
    iconTintColor: Color,
    statusBadgeText: String,
    statusBadgeBgColor: Color,
    statusBadgeTextColor: Color,
    testTag: String,
    onClick: () -> Unit,
    isHinglish: Boolean,
    isOdia: Boolean = false,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth().widthIn(max = 600.dp).testTag(testTag).clickable(onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        border = BorderStroke(1.dp, Color(0xFFE2E8F0))
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(18.dp)
        ) {
            // Top Tag & Badge Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (isOdia) topicNumber.replace("TOPIC", "ପାଠ").replace("01", "୦୧").replace("02", "୦୨").replace("03", "୦୩").replace("04", "୦୪").replace("05", "୦୫").replace("06", "୦୬").replace("07", "୦୭") else topicNumber,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = iconTintColor,
                    letterSpacing = 1.sp
                )

                Box(
                    modifier = Modifier.clip(RoundedCornerShape(8.dp)).background(statusBadgeBgColor).padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = statusBadgeText,
                        color = statusBadgeTextColor,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Icon + Title Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier.size(48.dp).clip(RoundedCornerShape(12.dp)).background(iconBgColor),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = "$title Icon",
                        tint = iconTintColor,
                        modifier = Modifier.size(26.dp)
                    )
                }

                Spacer(modifier = Modifier.width(14.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (isOdia) OdiaTranslations.getBilingualOdia(title, title) else title,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                    Text(
                        text = subtitle,
                        fontSize = 13.sp,
                        color = TextMuted
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Description
            Text(
                text = description,
                fontSize = 13.sp,
                color = TextSecondary,
                lineHeight = 19.sp
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Action Row: Clean "Open Topic" with arrow
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (isHinglish) "Topic padhein" else if (isOdia) OdiaTranslations.getBilingualOdia("Open Topic", "Topic padhein") else "Open Topic",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = PrimaryBlueLight
                )
                Spacer(modifier = Modifier.width(4.dp))
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = "Open $title",
                    tint = PrimaryBlueLight,
                    modifier = Modifier.size(16.dp)
                )
            }
        }
    }
}
