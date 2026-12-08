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
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.FlashOn
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Work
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
import com.example.englishapp.data.SentenceProgress
import com.example.englishapp.ui.components.LanguageToggle
import com.example.englishapp.ui.theme.AccentAmberContainer
import com.example.englishapp.ui.theme.OnAccentAmberContainer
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
fun FoundationScreen(
    currentLanguageMode: LanguageMode,
    sentenceProgress: SentenceProgress,
    posProgress: SentenceProgress = SentenceProgress(),
    onLanguageToggle: (LanguageMode) -> Unit,
    onOpenSentenceStructure: () -> Unit,
    onOpenPartsOfSpeech: () -> Unit,
    onOpenBeVerb: () -> Unit,
    onOpenDoVerb: () -> Unit = {},
    onOpenHaveVerb: () -> Unit,
    onOpenSubjectVerbAgreement: () -> Unit,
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
                            text = if (isHinglish) "Foundation (buniyadee vyakaran)" else if (isOdia) OdiaTranslations.getBilingualOdia("Foundation Grammar", "Foundation (buniyadee vyakaran)") else "Foundation Grammar",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        )
                        Text(
                            text = if (isHinglish) "5 Core Topics • Chunein aur padhein" else if (isOdia) OdiaTranslations.getBilingualOdia("5 Core Topics • Tap to learn", "5 Core Topics • Chunein aur padhein") else "5 Core Topics • Tap to learn",
                            fontSize = 12.sp,
                            color = TextMuted
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("foundation_back_button")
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
                    modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp).testTag("foundation_overview_card"),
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
                                contentDescription = "Foundation Pillar",
                                tint = Color.White,
                                modifier = Modifier.size(24.dp)
                            )
                        }

                        Spacer(modifier = Modifier.width(14.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = if (isHinglish) "Core Building Blocks" else if (isOdia) OdiaTranslations.getBilingualOdia("Core Building Blocks", "Core Building Blocks") else "Core Building Blocks",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = PrimaryBlue
                            )
                            Spacer(modifier = Modifier.height(3.dp))
                            Text(
                                text = if (isHinglish) "Niche diye gaye 5 buniyadi topics ko ek-ek karke padhein. Har topic ke andar Notes, Udaharan aur Practice questions milenge." else if (isOdia) OdiaTranslations.getBilingualOdia("Master the 5 foundation topics below. Tap any topic to explore its structured Notes, Real-Life Examples, and Practice.", "Niche diye gaye 5 buniyadi topics ko ek-ek karke padhein. Har topic ke andar Notes, Udaharan aur Practice questions milenge.") else "Master the 5 foundation topics below. Tap any topic to explore its structured Notes, Real-Life Examples, and Practice.",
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
                        text = if (isHinglish) "Foundation Topics (5 vishay)" else if (isOdia) OdiaTranslations.getBilingualOdia("Foundation Topics (5 Topics)", "Foundation Topics (5 vishay)") else "Foundation Topics (5 Topics)",
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Topic 1: Sentence Structure
                FoundationTopicCard(
                    topicNumber = "TOPIC 01",
                    title = "Sentence Structure",
                    subtitle = if (isHinglish) "vaky aur Uske 4 prkar" else if (isOdia) OdiaTranslations.getBilingualOdia("Sentences & 4 Core Types", "vaky aur Uske 4 prkar") else "Sentences & 4 Core Types",
                    description = if (isHinglish) "Janein sentence kya hota hai aur Declarative, Interrogative, Imperative aur Exclamatory sentences ko daily life ke saath seekhein." else if (isOdia) OdiaTranslations.getBilingualOdia("Understand what a sentence is and master the 4 core sentence types with everyday examples.", "Janein sentence kya hota hai aur Declarative, Interrogative, Imperative aur Exclamatory sentences ko daily life ke saath seekhein.") else "Understand what a sentence is and master the 4 core sentence types with everyday examples.",
                    icon = Icons.Default.School,
                    iconBgColor = PrimaryContainer,
                    iconTintColor = PrimaryBlueLight,
                    statusBadgeText = if (sentenceProgress.completed) {
                        "Score: ${sentenceProgress.score}/${sentenceProgress.total}"
                    } else {
                        if (isHinglish) "Start karein" else if (isOdia) OdiaTranslations.getBilingualOdia("Ready to start", "Start karein") else "Ready to start"
                    },
                    statusBadgeBgColor = if (sentenceProgress.completed) SuccessContainer else AccentAmberContainer,
                    statusBadgeTextColor = if (sentenceProgress.completed) SuccessGreen else OnAccentAmberContainer,
                    testTag = "foundation_topic_sentence_structure",
                    onClick = onOpenSentenceStructure,
                    isHinglish = isHinglish,
                    isOdia = isOdia
                )

                Spacer(modifier = Modifier.height(14.dp))

                // Topic 2: Parts of Speech
                FoundationTopicCard(
                    topicNumber = "TOPIC 02",
                    title = "Parts of Speech",
                    subtitle = if (isHinglish) "shabd-bhed (The 8 Parts of Speech)" else if (isOdia) OdiaTranslations.getBilingualOdia("The 8 Parts of Speech", "shabd-bhed (The 8 Parts of Speech)") else "The 8 Parts of Speech",
                    description = if (isHinglish) "Noun, Pronoun, Verb, Adjective, Adverb, Preposition, Conjunction aur Interjection ke rules, shabdkosh aur udaharan." else if (isOdia) OdiaTranslations.getBilingualOdia("Master all 8 parts of speech with interactive cards, vocabulary lists, and 80 curated real-life sentences.", "Noun, Pronoun, Verb, Adjective, Adverb, Preposition, Conjunction aur Interjection ke rules, shabdkosh aur udaharan.") else "Master all 8 parts of speech with interactive cards, vocabulary lists, and 80 curated real-life sentences.",
                    icon = Icons.Default.Category,
                    iconBgColor = Color(0xFFEDE9FE),
                    iconTintColor = Color(0xFF7C3AED),
                    statusBadgeText = if (posProgress.completed) {
                        "Score: ${posProgress.score}/${posProgress.total}"
                    } else {
                        if (isHinglish) "Ready" else if (isOdia) OdiaTranslations.getBilingualOdia("Ready", "Ready") else "Ready"
                    },
                    statusBadgeBgColor = if (posProgress.completed) SuccessContainer else Color(0xFFEDE9FE),
                    statusBadgeTextColor = if (posProgress.completed) SuccessGreen else Color(0xFF7C3AED),
                    testTag = "foundation_topic_parts_of_speech",
                    onClick = onOpenPartsOfSpeech,
                    isHinglish = isHinglish,
                    isOdia = isOdia
                )

                Spacer(modifier = Modifier.height(14.dp))

                // Topic 3: Be Verb
                FoundationTopicCard(
                    topicNumber = "TOPIC 03",
                    title = "Be Verb",
                    subtitle = if (isHinglish) "am, is, are | was, were | will be" else if (isOdia) OdiaTranslations.getBilingualOdia("Present, Past & Future Be Verbs", "am, is, are | was, were | will be") else "Present, Past & Future Be Verbs",
                    description = if (isHinglish) "Identity, sthiti ya jagah batane wale Be Verbs ke rules, real-life dialogues aur communication practice." else if (isOdia) OdiaTranslations.getBilingualOdia("Master identity, state, condition, and location across present (am/is/are), past (was/were), and future (will be).", "Identity, sthiti ya jagah batane wale Be Verbs ke rules, real-life dialogues aur communication practice.") else "Master identity, state, condition, and location across present (am/is/are), past (was/were), and future (will be).",
                    icon = Icons.Default.MenuBook,
                    iconBgColor = Color(0xFFE0F2FE),
                    iconTintColor = Color(0xFF0284C7),
                    statusBadgeText = if (isHinglish) "Ready" else if (isOdia) OdiaTranslations.getBilingualOdia("Ready", "Ready") else "Ready",
                    statusBadgeBgColor = Color(0xFFE0F2FE),
                    statusBadgeTextColor = Color(0xFF0284C7),
                    testTag = "foundation_topic_be_verb",
                    onClick = onOpenBeVerb,
                    isHinglish = isHinglish,
                    isOdia = isOdia
                )

                Spacer(modifier = Modifier.height(14.dp))

                // Topic 4: Have Verb
                FoundationTopicCard(
                    topicNumber = "TOPIC 04",
                    title = "Have Verb",
                    subtitle = if (isHinglish) "have, has | had | will have" else if (isOdia) OdiaTranslations.getBilingualOdia("Possession, Relations & Experience", "have, has | had | will have") else "Possession, Relations & Experience",
                    description = if (isHinglish) "Possession (paas hona), rishtedaari, bimaari aur daily experiences express karne ke rules aur practice." else if (isOdia) OdiaTranslations.getBilingualOdia("Express possession, ownership, relationships, health, and experiences in present, past, and future.", "Possession (paas hona), rishtedaari, bimaari aur daily experiences express karne ke rules aur practice.") else "Express possession, ownership, relationships, health, and experiences in present, past, and future.",
                    icon = Icons.Default.Work,
                    iconBgColor = Color(0xFFFEF3C7),
                    iconTintColor = Color(0xFFD97706),
                    statusBadgeText = if (isHinglish) "Ready" else if (isOdia) OdiaTranslations.getBilingualOdia("Ready", "Ready") else "Ready",
                    statusBadgeBgColor = Color(0xFFFEF3C7),
                    statusBadgeTextColor = Color(0xFFD97706),
                    testTag = "foundation_topic_have_verb",
                    onClick = onOpenHaveVerb,
                    isHinglish = isHinglish,
                    isOdia = isOdia
                )

                Spacer(modifier = Modifier.height(14.dp))

                // Topic 5: Subject–Verb Agreement
                FoundationTopicCard(
                    topicNumber = "TOPIC 05",
                    title = "Subject–Verb Agreement",
                    subtitle = if (isHinglish) "karta aur kriya ka sahi talmel" else if (isOdia) OdiaTranslations.getBilingualOdia("Singular & Plural Matching Rules", "karta aur kriya ka sahi talmel") else "Singular & Plural Matching Rules",
                    description = if (isHinglish) "Singular aur plural subjects ke saath sahi verb chunne ke niyam: everyone, nobody, police, bread & butter aur daily practice." else if (isOdia) OdiaTranslations.getBilingualOdia("Master subject-verb alignment: singular vs plural verbs, compound subjects, indefinite pronouns, and collective nouns.", "Singular aur plural subjects ke saath sahi verb chunne ke niyam: everyone, nobody, police, bread & butter aur daily practice.") else "Master subject-verb alignment: singular vs plural verbs, compound subjects, indefinite pronouns, and collective nouns.",
                    icon = Icons.Default.CheckCircle,
                    iconBgColor = Color(0xFFDCFCE7),
                    iconTintColor = Color(0xFF059669),
                    statusBadgeText = if (isHinglish) "Ready" else if (isOdia) OdiaTranslations.getBilingualOdia("Ready", "Ready") else "Ready",
                    statusBadgeBgColor = Color(0xFFDCFCE7),
                    statusBadgeTextColor = Color(0xFF15803D),
                    testTag = "foundation_topic_subject_verb_agreement",
                    onClick = onOpenSubjectVerbAgreement,
                    isHinglish = isHinglish,
                    isOdia = isOdia
                )

                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}

@Composable
private fun FoundationTopicCard(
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
                    text = if (isOdia) topicNumber.replace("TOPIC", "ପାଠ").replace("01", "୦୧").replace("02", "୦୨").replace("03", "୦୩").replace("04", "୦୪").replace("05", "୦୫").replace("06", "୦୬") else topicNumber,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = iconTintColor,
                    letterSpacing = 1.sp
                )

                Box(
                    modifier = Modifier.clip(RoundedCornerShape(8.dp)).background(statusBadgeBgColor).padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = if (isOdia && statusBadgeText.startsWith("Score:")) {
                            "ସ୍କୋର: ${statusBadgeText.removePrefix("Score:").trim()}"
                        } else {
                            statusBadgeText
                        },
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
