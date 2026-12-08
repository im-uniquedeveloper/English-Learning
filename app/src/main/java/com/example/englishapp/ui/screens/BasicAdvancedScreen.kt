package com.example.englishapp.ui.screens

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
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.Assignment
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CallSplit
import androidx.compose.material.icons.filled.CompareArrows
import androidx.compose.material.icons.filled.Link
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.QuestionAnswer
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.Shuffle
import androidx.compose.material.icons.filled.Transform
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
import com.example.englishapp.data.OdiaTranslations
import com.example.englishapp.data.isOdia
import com.example.englishapp.ui.components.LanguageToggle
import com.example.englishapp.ui.theme.PrimaryBlue
import com.example.englishapp.ui.theme.PrimaryBlueLight
import com.example.englishapp.ui.theme.PrimaryContainer
import com.example.englishapp.ui.theme.TextMuted
import com.example.englishapp.ui.theme.TextPrimary
import com.example.englishapp.ui.theme.TextSecondary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BasicAdvancedScreen(
    currentLanguageMode: LanguageMode,
    onLanguageToggle: (LanguageMode) -> Unit,
    onTopicClick: (String) -> Unit = {},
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
                            text = if (isHinglish) "Basic-Advanced (vyakaran)" else if (isOdia) OdiaTranslations.getBilingualOdia("Basic-Advanced Grammar", "Basic-Advanced (vyakaran)") else "Basic-Advanced Grammar",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        )
                        Text(
                            text = if (isHinglish) "10 Topics • Chunein aur padhein" else if (isOdia) OdiaTranslations.getBilingualOdia("10 Topics • Tap to explore", "10 Topics • Chunein aur padhein") else "10 Topics • Tap to explore",
                            fontSize = 12.sp,
                            color = TextMuted
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("basic_adv_back_button")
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
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp, vertical = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Overview Hero Card
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 600.dp)
                        .testTag("basic_adv_overview_card"),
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
                            modifier = Modifier
                                .size(46.dp)
                                .clip(CircleShape)
                                .background(PrimaryBlue),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Psychology,
                                contentDescription = "Basic-Advanced Pillar",
                                tint = Color.White,
                                modifier = Modifier.size(24.dp)
                            )
                        }

                        Spacer(modifier = Modifier.width(14.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = if (isHinglish) "Basic-Advanced Fluency Mastery" else if (isOdia) OdiaTranslations.getBilingualOdia("Basic-Advanced Fluency Mastery", "Basic-Advanced Fluency Mastery") else "Basic-Advanced Fluency Mastery",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = PrimaryBlue
                            )
                            Spacer(modifier = Modifier.height(3.dp))
                            Text(
                                text = if (isHinglish) "Apni English ko next level par le jaane ke 10 zaroori topics: Comparatives, Adverbs, Gerunds, Conditionals, Relative Clauses, Question Tags, Passive Voice, Reported Speech, Phrasal Verbs aur Spoken Patterns." else if (isOdia) OdiaTranslations.getBilingualOdia("Elevate your English from intermediate to confident fluency with 10 practical topics: Comparatives, Adverbs, Gerunds, Conditionals, Relative Clauses, Question Tags, Passive Voice, Reported Speech, Phrasal Verbs, and Spoken Communication Patterns.", "Apni English ko next level par le jaane ke 10 zaroori topics: Comparatives, Adverbs, Gerunds, Conditionals, Relative Clauses, Question Tags, Passive Voice, Reported Speech, Phrasal Verbs aur Spoken Patterns.") else "Elevate your English from intermediate to confident fluency with 10 practical topics: Comparatives, Adverbs, Gerunds, Conditionals, Relative Clauses, Question Tags, Passive Voice, Reported Speech, Phrasal Verbs, and Spoken Communication Patterns.",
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
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 600.dp)
                        .padding(horizontal = 4.dp, vertical = 2.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (isHinglish) "Basic-Advanced Topics (10 vishay)" else if (isOdia) OdiaTranslations.getBilingualOdia("Basic-Advanced Topics (10 Topics)", "Basic-Advanced Topics (10 vishay)") else "Basic-Advanced Topics (10 Topics)",
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Topic 1: Comparatives and Superlatives
                BasicAdvancedTopicCard(
                    topicNumber = "TOPIC 01",
                    title = "Comparatives and Superlatives",
                    subtitle = if (isHinglish) "tulna karne wale niyam (-er, -est, more, most)" else if (isOdia) OdiaTranslations.getBilingualOdia("Comparing people, things, and situations", "tulna karne wale niyam (-er, -est, more, most)") else "Comparing people, things, and situations",
                    description = if (isHinglish) "Cheezon aur logon ki tulna karne ke niyam: -er/-est, more/most, as...as, irregular forms (good/better/best) aur real-life comparison structures." else if (isOdia) OdiaTranslations.getBilingualOdia("Master comparison rules, regular and irregular forms (good/better/best), equal comparisons (as...as), and double comparatives for natural speaking.", "Cheezon aur logon ki tulna karne ke niyam: -er/-est, more/most, as...as, irregular forms (good/better/best) aur real-life comparison structures.") else "Master comparison rules, regular and irregular forms (good/better/best), equal comparisons (as...as), and double comparatives for natural speaking.",
                    icon = Icons.Default.CompareArrows,
                    iconBgColor = Color(0xFFE0F2FE),
                    iconTintColor = Color(0xFF0284C7),
                    statusBadgeText = if (isHinglish) "Ready • shuroo karein" else if (isOdia) OdiaTranslations.getBilingualOdia("Ready", "Ready • shuroo karein") else "Ready",
                    statusBadgeBgColor = Color(0xFFDCFCE7),
                    statusBadgeTextColor = Color(0xFF15803D),
                    testTag = "basic_adv_topic_comparatives",
                    onClick = { onTopicClick("comparatives") },
                    isHinglish = isHinglish,
                    isOdia = isOdia
                )

                Spacer(modifier = Modifier.height(14.dp))

                // Topic 2: Adverbs for natural speaking
                BasicAdvancedTopicCard(
                    topicNumber = "TOPIC 02",
                    title = "Adverbs for natural speaking",
                    subtitle = if (isHinglish) "kriya visheshan (actually, honestly, really, rarely)" else if (isOdia) OdiaTranslations.getBilingualOdia("Frequency, manner, degree & sentence adverbs", "kriya visheshan (actually, honestly, really, rarely)") else "Frequency, manner, degree & sentence adverbs",
                    description = if (isHinglish) "Frequency, manner, degree aur sentence adverbs (actually, frankly, totally, suddenly) ka natural bolne mein sahi upayog." else if (isOdia) OdiaTranslations.getBilingualOdia("Enhance sentence fluency with adverbs that add natural tone, clarity, precision, and native flow to spoken conversation.", "Frequency, manner, degree aur sentence adverbs (actually, frankly, totally, suddenly) ka natural bolne mein sahi upayog.") else "Enhance sentence fluency with adverbs that add natural tone, clarity, precision, and native flow to spoken conversation.",
                    icon = Icons.AutoMirrored.Filled.Chat,
                    iconBgColor = Color(0xFFEDE9FE),
                    iconTintColor = Color(0xFF7C3AED),
                    statusBadgeText = if (isHinglish) "Ready" else if (isOdia) OdiaTranslations.getBilingualOdia("Ready", "Ready") else "Ready",
                    statusBadgeBgColor = Color(0xFFEDE9FE),
                    statusBadgeTextColor = Color(0xFF7C3AED),
                    testTag = "basic_adv_topic_adverbs",
                    onClick = { onTopicClick("adverbs") },
                    isHinglish = isHinglish,
                    isOdia = isOdia
                )

                Spacer(modifier = Modifier.height(14.dp))

                // Topic 3: Gerunds and Infinitives
                BasicAdvancedTopicCard(
                    topicNumber = "TOPIC 03",
                    title = "Gerunds and Infinitives",
                    subtitle = if (isHinglish) "Verb + -ing vs To + Verb (enjoy doing vs want to do)" else if (isOdia) OdiaTranslations.getBilingualOdia("Verb + -ing vs to + Verb", "Verb + -ing vs To + Verb (enjoy doing vs want to do)") else "Verb + -ing vs to + Verb",
                    description = if (isHinglish) "Kab -ing lagayein aur kab 'to + verb' use karein. Enjoy, avoid, want, decide, hope ke saath niyam aur daily examples." else if (isOdia) OdiaTranslations.getBilingualOdia("Learn when to use gerunds (-ing) and when to use infinitives (to + verb) after specific verbs, adjectives, and prepositions with clear rules.", "Kab -ing lagayein aur kab 'to + verb' use karein. Enjoy, avoid, want, decide, hope ke saath niyam aur daily examples.") else "Learn when to use gerunds (-ing) and when to use infinitives (to + verb) after specific verbs, adjectives, and prepositions with clear rules.",
                    icon = Icons.Default.Transform,
                    iconBgColor = Color(0xFFFEF3C7),
                    iconTintColor = Color(0xFFD97706),
                    statusBadgeText = if (isHinglish) "Ready" else if (isOdia) OdiaTranslations.getBilingualOdia("Ready", "Ready") else "Ready",
                    statusBadgeBgColor = Color(0xFFFEF3C7),
                    statusBadgeTextColor = Color(0xFFD97706),
                    testTag = "basic_adv_topic_gerunds",
                    onClick = { onTopicClick("gerunds") },
                    isHinglish = isHinglish,
                    isOdia = isOdia
                )

                Spacer(modifier = Modifier.height(14.dp))

                // Topic 4: Conditionals for real situations
                BasicAdvancedTopicCard(
                    topicNumber = "TOPIC 04",
                    title = "Conditionals for real situations",
                    subtitle = if (isHinglish) "shart wale vakya (Zero, 1st, 2nd & 3rd Conditionals)" else if (isOdia) OdiaTranslations.getBilingualOdia("Real possibilities, hypotheticals & regrets", "shart wale vakya (Zero, 1st, 2nd & 3rd Conditionals)") else "Real possibilities, hypotheticals & regrets",
                    description = if (isHinglish) "If / Unless / In case ka prayog: Asli facts, future possibilities, kalpanik baatein aur past ke pachtave ke easy structures." else if (isOdia) OdiaTranslations.getBilingualOdia("Express real possibilities, future plans, hypothetical dreams, and past regrets with practical conditional formulas.", "If / Unless / In case ka prayog: Asli facts, future possibilities, kalpanik baatein aur past ke pachtave ke easy structures.") else "Express real possibilities, future plans, hypothetical dreams, and past regrets with practical conditional formulas.",
                    icon = Icons.Default.CallSplit,
                    iconBgColor = Color(0xFFEEF2FF),
                    iconTintColor = Color(0xFF4F46E5),
                    statusBadgeText = if (isHinglish) "Ready" else if (isOdia) OdiaTranslations.getBilingualOdia("Ready", "Ready") else "Ready",
                    statusBadgeBgColor = Color(0xFFEEF2FF),
                    statusBadgeTextColor = Color(0xFF4F46E5),
                    testTag = "basic_adv_topic_conditionals",
                    onClick = { onTopicClick("conditionals") },
                    isHinglish = isHinglish,
                    isOdia = isOdia
                )

                Spacer(modifier = Modifier.height(14.dp))

                // Topic 5: Relative Clauses
                BasicAdvancedTopicCard(
                    topicNumber = "TOPIC 05",
                    title = "Relative Clauses",
                    subtitle = if (isHinglish) "vakya jodna (who, which, that, where, whose)" else if (isOdia) OdiaTranslations.getBilingualOdia("Who, Which, That, Where, Whose for combining sentences", "vakya jodna (who, which, that, where, whose)") else "Who, Which, That, Where, Whose for combining sentences",
                    description = if (isHinglish) "Do vakyoon ko jodkar bina shabdon ko dohraye natural sentences banana: Who, Which, That, Where, Whose ke niyam." else if (isOdia) OdiaTranslations.getBilingualOdia("Connect thoughts smoothly and describe people, objects, and places without repeating words using defining and non-defining clauses.", "Do vakyoon ko jodkar bina shabdon ko dohraye natural sentences banana: Who, Which, That, Where, Whose ke niyam.") else "Connect thoughts smoothly and describe people, objects, and places without repeating words using defining and non-defining clauses.",
                    icon = Icons.Default.Link,
                    iconBgColor = Color(0xFFFCE7F3),
                    iconTintColor = Color(0xFFDB2777),
                    statusBadgeText = if (isHinglish) "Ready" else if (isOdia) OdiaTranslations.getBilingualOdia("Ready", "Ready") else "Ready",
                    statusBadgeBgColor = Color(0xFFFCE7F3),
                    statusBadgeTextColor = Color(0xFFDB2777),
                    testTag = "basic_adv_topic_relative_clauses",
                    onClick = { onTopicClick("relative_clauses") },
                    isHinglish = isHinglish,
                    isOdia = isOdia
                )

                Spacer(modifier = Modifier.height(14.dp))

                // Topic 6: Question Tags and Past Habits
                BasicAdvancedTopicCard(
                    topicNumber = "TOPIC 06",
                    title = "Question Tags and Past Habits",
                    subtitle = if (isHinglish) "isn't it?, don't you? & used to / would" else if (isOdia) OdiaTranslations.getBilingualOdia("Question tags & past habit structures", "isn't it?, don't you? & used to / would") else "Question tags & past habit structures",
                    description = if (isHinglish) "Baat ko aage badhane wale Question Tags (haina?) aur beete kal ki aadaton ke liye 'used to' aur 'would' ka prayog." else if (isOdia) OdiaTranslations.getBilingualOdia("Check information, keep conversations flowing with question tags, and talk comfortably about past routines with used to and would.", "Baat ko aage badhane wale Question Tags (haina?) aur beete kal ki aadaton ke liye 'used to' aur 'would' ka prayog.") else "Check information, keep conversations flowing with question tags, and talk comfortably about past routines with used to and would.",
                    icon = Icons.Default.QuestionAnswer,
                    iconBgColor = Color(0xFFCCFBF1),
                    iconTintColor = Color(0xFF0F766E),
                    statusBadgeText = if (isHinglish) "Ready" else if (isOdia) OdiaTranslations.getBilingualOdia("Ready", "Ready") else "Ready",
                    statusBadgeBgColor = Color(0xFFCCFBF1),
                    statusBadgeTextColor = Color(0xFF0F766E),
                    testTag = "basic_adv_topic_question_tags",
                    onClick = { onTopicClick("question_tags") },
                    isHinglish = isHinglish,
                    isOdia = isOdia
                )

                Spacer(modifier = Modifier.height(14.dp))

                // Topic 7: Practical Passive Voice
                BasicAdvancedTopicCard(
                    topicNumber = "TOPIC 07",
                    title = "Practical Passive Voice",
                    subtitle = if (isHinglish) "karm pradhan vakya (is done, was made, will be built)" else if (isOdia) OdiaTranslations.getBilingualOdia("Focus on action and outcome over the subject", "karm pradhan vakya (is done, was made, will be built)") else "Focus on action and outcome over the subject",
                    description = if (isHinglish) "Karta (Subject) se zyada kaam (Action) par dhyan dena: News, office reports aur daily spoken English mein passive structures." else if (isOdia) OdiaTranslations.getBilingualOdia("Master when and how to use passive structures in real-life contexts like news, office reports, recipes, and everyday situations.", "Karta (Subject) se zyada kaam (Action) par dhyan dena: News, office reports aur daily spoken English mein passive structures.") else "Master practical passive structures where the action or result matters more than who did it.",
                    icon = Icons.Default.Assignment,
                    iconBgColor = Color(0xFFFFEDD5),
                    iconTintColor = Color(0xFFC2410C),
                    statusBadgeText = if (isHinglish) "Ready" else if (isOdia) OdiaTranslations.getBilingualOdia("Ready", "Ready") else "Ready",
                    statusBadgeBgColor = Color(0xFFFFEDD5),
                    statusBadgeTextColor = Color(0xFFC2410C),
                    testTag = "basic_adv_topic_passive_voice",
                    onClick = { onTopicClick("passive_voice") },
                    isHinglish = isHinglish,
                    isOdia = isOdia
                )

                Spacer(modifier = Modifier.height(14.dp))

                // Topic 8: Practical Reported Speech
                BasicAdvancedTopicCard(
                    topicNumber = "TOPIC 08",
                    title = "Practical Reported Speech",
                    subtitle = if (isHinglish) "doosron ki baat batana (He said that..., She asked if...)" else if (isOdia) OdiaTranslations.getBilingualOdia("Reporting statements, questions & requests", "doosron ki baat batana (He said that..., She asked if...)") else "Reporting statements, questions & requests",
                    description = if (isHinglish) "Kisi ki kahi hui baat ko aage batana: Tenses, pronouns aur time words ko badalne ke rules daily conversation mein." else if (isOdia) OdiaTranslations.getBilingualOdia("Share what others said accurately by shifting tenses, pronouns, and time words in everyday conversations and office meetings.", "Kisi ki kahi hui baat ko aage batana: Tenses, pronouns aur time words ko badalne ke rules daily conversation mein.") else "Share what others said accurately by shifting tenses, pronouns, and time words in everyday conversations and office meetings.",
                    icon = Icons.Default.RecordVoiceOver,
                    iconBgColor = Color(0xFFF3E8FF),
                    iconTintColor = Color(0xFF9333EA),
                    statusBadgeText = if (isHinglish) "Ready" else if (isOdia) OdiaTranslations.getBilingualOdia("Ready", "Ready") else "Ready",
                    statusBadgeBgColor = Color(0xFFF3E8FF),
                    statusBadgeTextColor = Color(0xFF9333EA),
                    testTag = "basic_adv_topic_reported_speech",
                    onClick = { onTopicClick("reported_speech") },
                    isHinglish = isHinglish,
                    isOdia = isOdia
                )

                Spacer(modifier = Modifier.height(14.dp))

                // Topic 9: Phrasal Verbs with Conversation Connectors
                BasicAdvancedTopicCard(
                    topicNumber = "TOPIC 09",
                    title = "Phrasal Verbs with Conversation Connectors",
                    subtitle = if (isHinglish) "everyday multi-word verbs & connecting phrases" else if (isOdia) OdiaTranslations.getBilingualOdia("Everyday multi-word verbs & linking phrases", "everyday multi-word verbs & connecting phrases") else "Everyday multi-word verbs & linking phrases",
                    description = if (isHinglish) "Roz ke common phrasal verbs (look after, give up, figure out) aur baat ko smoothly connect karne wale phrases (by the way, anyway)." else if (isOdia) OdiaTranslations.getBilingualOdia("Understand common high-frequency phrasal verbs alongside spoken discourse markers to sound fluent and spontaneous.", "Roz ke common phrasal verbs (look after, give up, figure out) aur baat ko smoothly connect karne wale phrases (by the way, anyway).") else "Understand common high-frequency phrasal verbs alongside spoken discourse markers to sound fluent and spontaneous.",
                    icon = Icons.Default.Shuffle,
                    iconBgColor = Color(0xFFE0E7FF),
                    iconTintColor = Color(0xFF3730A3),
                    statusBadgeText = if (isHinglish) "Ready" else if (isOdia) OdiaTranslations.getBilingualOdia("Ready", "Ready") else "Ready",
                    statusBadgeBgColor = Color(0xFFE0E7FF),
                    statusBadgeTextColor = Color(0xFF3730A3),
                    testTag = "basic_adv_topic_phrasal_verbs",
                    onClick = { onTopicClick("phrasal_verbs") },
                    isHinglish = isHinglish,
                    isOdia = isOdia
                )

                Spacer(modifier = Modifier.height(14.dp))

                // Topic 10: Spoken Communication Patterns
                BasicAdvancedTopicCard(
                    topicNumber = "TOPIC 10",
                    title = "Spoken Communication Patterns",
                    subtitle = if (isHinglish) "daily speaking templates & fluency softeners" else if (isOdia) OdiaTranslations.getBilingualOdia("Daily conversational templates & softeners", "daily speaking templates & fluency softeners") else "Daily conversational templates & softeners",
                    description = if (isHinglish) "Confidence ke saath baat karne ke patterns: Polite requests, agreeing/disagreeing, clarification lene aur daily situation dialogues." else if (isOdia) OdiaTranslations.getBilingualOdia("Practical sentence frames, polite softeners, agreement/disagreement phrases, and spoken patterns for confident conversations.", "Confidence ke saath baat karne ke patterns: Polite requests, agreeing/disagreeing, clarification lene aur daily situation dialogues.") else "Practical sentence frames, polite softeners, agreement/disagreement phrases, and spoken patterns for confident real-world conversations.",
                    icon = Icons.Default.AutoAwesome,
                    iconBgColor = Color(0xFFFEF9C3),
                    iconTintColor = Color(0xFFA16207),
                    statusBadgeText = if (isHinglish) "Ready" else if (isOdia) OdiaTranslations.getBilingualOdia("Ready", "Ready") else "Ready",
                    statusBadgeBgColor = Color(0xFFFEF9C3),
                    statusBadgeTextColor = Color(0xFFA16207),
                    testTag = "basic_adv_topic_spoken_patterns",
                    onClick = { onTopicClick("spoken_patterns") },
                    isHinglish = isHinglish,
                    isOdia = isOdia
                )

                Spacer(modifier = Modifier.height(28.dp))
            }
        }
    }
}

@Composable
private fun BasicAdvancedTopicCard(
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
        modifier = modifier
            .fillMaxWidth()
            .widthIn(max = 600.dp)
            .testTag(testTag)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        border = BorderStroke(1.dp, PrimaryBlueLight.copy(alpha = 0.25f))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Top Row: Topic Number Badge & Status Pill
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .background(PrimaryContainer)
                        .padding(horizontal = 8.dp, vertical = 3.dp)
                ) {
                    Text(
                        text = if (isOdia) topicNumber.replace("TOPIC", "ପାଠ").replace("01", "୦୧").replace("02", "୦୨").replace("03", "୦୩").replace("04", "୦୪").replace("05", "୦୫").replace("06", "୦୬").replace("07", "୦୭").replace("08", "୦୮").replace("09", "୦୯").replace("10", "୧୦") else topicNumber,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryBlue
                    )
                }

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .background(statusBadgeBgColor)
                        .padding(horizontal = 8.dp, vertical = 3.dp)
                ) {
                    Text(
                        text = statusBadgeText,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = statusBadgeTextColor
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Main Content Row: Icon + Title & Subtitle
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(46.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(iconBgColor),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = title,
                        tint = iconTintColor,
                        modifier = Modifier.size(24.dp)
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (isOdia) OdiaTranslations.getBilingualOdia(title, title) else title,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = subtitle,
                        fontSize = 12.5.sp,
                        color = TextMuted,
                        lineHeight = 16.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Description
            Text(
                text = description,
                fontSize = 13.sp,
                color = TextSecondary,
                lineHeight = 18.sp
            )

            Spacer(modifier = Modifier.height(14.dp))

            // Action / Tap Indicator Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (isOdia) OdiaTranslations.getBilingualOdia("Tap to explore", "Topic padhein") else if (isHinglish) "Topic padhein" else "Tap to explore",
                    fontSize = 12.5.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = PrimaryBlue
                )
                Spacer(modifier = Modifier.width(4.dp))
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = null,
                    tint = PrimaryBlue,
                    modifier = Modifier.size(14.dp)
                )
            }
        }
    }
}
