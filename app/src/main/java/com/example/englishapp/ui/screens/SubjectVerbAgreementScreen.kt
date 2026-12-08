package com.example.englishapp.ui.screens

import com.example.englishapp.data.isOdia
import com.example.englishapp.data.OdiaTranslations
import com.example.englishapp.ui.components.AudioSpeakerButton

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.HelpOutline
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Forum
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.englishapp.data.LanguageMode
import com.example.englishapp.data.SVAExampleItem
import com.example.englishapp.data.SVAPracticeQuestion
import com.example.englishapp.data.SVARuleSection
import com.example.englishapp.data.SubjectVerbAgreementRepository
import com.example.englishapp.ui.components.LanguageToggle
import com.example.englishapp.ui.theme.ErrorContainer
import com.example.englishapp.ui.theme.ErrorRed
import com.example.englishapp.ui.theme.PrimaryBlue
import com.example.englishapp.ui.theme.PrimaryContainer
import com.example.englishapp.ui.theme.SuccessContainer
import com.example.englishapp.ui.theme.SuccessGreen
import com.example.englishapp.ui.theme.TextMuted
import com.example.englishapp.ui.theme.TextPrimary
import com.example.englishapp.ui.theme.TextSecondary

enum class SVAPart {
    PART_A,
    PART_B,
    PART_C
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SubjectVerbAgreementScreen(
    currentLanguageMode: LanguageMode,
    onLanguageToggle: (LanguageMode) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isHinglish = currentLanguageMode == LanguageMode.HINGLISH
    val isOdia = currentLanguageMode == LanguageMode.ODIA
    var currentTab by remember { mutableStateOf(SVAPart.PART_A) }

    // Intercept back button to return to home foundation
    BackHandler(enabled = true) {
        onBack()
    }

    Surface(
        modifier = modifier
            .fillMaxSize()
            .statusBarsPadding()
            .navigationBarsPadding(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Top App Bar
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "Subject–Verb Agreement",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        )
                        Text(
                            text = when (currentTab) {
                                SVAPart.PART_A -> if (isHinglish) "Part A: Karta aur Kriya ke Niyam" else if (isOdia) OdiaTranslations.getBilingualOdia("Part A: Notes & Rules", "Part A: Karta aur Kriya ke Niyam") else "Part A: Notes & Rules"
                                SVAPart.PART_B -> if (isHinglish) "Part B: Rozmarra ke Udaharan" else if (isOdia) OdiaTranslations.getBilingualOdia("Part B: Real-Life Examples", "Part B: Rozmarra ke Udaharan") else "Part B: Real-Life Examples"
                                SVAPart.PART_C -> if (isHinglish) "Part C: Abhyas Prashna" else if (isOdia) OdiaTranslations.getBilingualOdia("Part C: Practice Questions", "Part C: Abhyas Prashna") else "Part C: Practice Questions"
                            },
                            fontSize = 12.sp,
                            color = TextMuted
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("sva_screen_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Go Back",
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

            // Horizontal Tabs directly under header (Part A – Notes, Part B – Examples, Part C – Practice Questions)
            val tabList = listOf(
                Pair(SVAPart.PART_A, "Part A – Notes"),
                Pair(SVAPart.PART_B, "Part B – Examples"),
                Pair(SVAPart.PART_C, "Part C – Practice")
            )

            val selectedTabIndex = when (currentTab) {
                SVAPart.PART_A -> 0
                SVAPart.PART_B -> 1
                SVAPart.PART_C -> 2
            }

            ScrollableTabRow(
                selectedTabIndex = selectedTabIndex,
                containerColor = MaterialTheme.colorScheme.surface,
                contentColor = PrimaryBlue,
                edgePadding = 16.dp,
                indicator = { tabPositions ->
                    if (selectedTabIndex < tabPositions.size) {
                        TabRowDefaults.SecondaryIndicator(
                            modifier = Modifier.tabIndicatorOffset(tabPositions[selectedTabIndex]),
                            color = PrimaryBlue,
                            height = 3.dp
                        )
                    }
                }
            ) {
                tabList.forEachIndexed { index, pair ->
                    Tab(
                        selected = selectedTabIndex == index,
                        onClick = { currentTab = pair.first },
                        modifier = Modifier.testTag("sva_tab_${pair.first.name.lowercase()}"),
                        text = {
                            Text(
                                text = pair.second,
                                fontWeight = if (selectedTabIndex == index) FontWeight.Bold else FontWeight.Medium,
                                fontSize = 13.sp,
                                textAlign = TextAlign.Center,
                                color = if (selectedTabIndex == index) PrimaryBlue else TextSecondary,
                                maxLines = 1
                            )
                        }
                    )
                }
            }

            // Direct Tab Body Content (Part A active by default, switches to Part B or Part C on click)
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .weight(1f)
            ) {
                when (currentTab) {
                    SVAPart.PART_A -> {
                        SVAPartAScreen(
                            isHinglish = isHinglish,
                            onGoToPartB = { currentTab = SVAPart.PART_B }
                        )
                    }
                    SVAPart.PART_B -> {
                        SVAPartBScreen(
                            isHinglish = isHinglish,
                            onGoToPartC = { currentTab = SVAPart.PART_C }
                        )
                    }
                    SVAPart.PART_C -> {
                        SVAPartCScreen(isHinglish = isHinglish)
                    }
                }
            }
        }
    }
}

// ---------------------------------------------------------------------
// PART A: NOTES & CHARTS (Beginner Rules)
// ---------------------------------------------------------------------
@Composable
private fun SVAPartAScreen(
    isHinglish: Boolean,
    onGoToPartB: () -> Unit
) {
    val scrollState = rememberScrollState()
    var expandedRuleIndex by remember { mutableIntStateOf(0) } // First rule open by default

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Intro Banner Card
        val svaDefText = if (isHinglish) {
            "Subject-Verb Agreement ka seedha niyam: Karta (Subject) aur Kriya (Verb) ek jaise hone chahiye. Ekvachan karta ke sath ekvachan kriya aur bahuvachan karta ke sath bahuvachan kriya."
        } else if (isOdia) {
            OdiaTranslations.getBilingualOdia("The fundamental rule of English: The subject and verb must agree in number. A singular subject requires a singular verb, and a plural subject requires a plural verb.", "Subject-Verb Agreement ka seedha niyam: Karta (Subject) aur Kriya (Verb) ek jaise hone chahiye. Ekvachan karta ke sath ekvachan kriya aur bahuvachan karta ke sath bahuvachan kriya.")
        } else {
            "The fundamental rule of English: The subject and verb must agree in number. A singular subject requires a singular verb, and a plural subject requires a plural verb."
        }
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 500.dp),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFEFF6FF)),
            border = BorderStroke(1.dp, Color(0xFFBFDBFE))
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = if (isHinglish) "Part A – Notes & Core Rules" else if (isOdia) OdiaTranslations.getBilingualOdia("Part A – Notes & Core Rules", "Part A – Notes & Core Rules") else "Part A – Notes & Core Rules",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryBlue
                    )
                    AudioSpeakerButton(
                        textToSpeak = svaDefText,
                        tint = PrimaryBlue,
                        size = 30.dp,
                        iconSize = 16.dp,
                        testTag = "audio_sva_intro"
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = svaDefText,
                    fontSize = 12.5.sp,
                    color = TextSecondary,
                    lineHeight = 17.sp
                )
            }
        }

        // Quick Glance Cheat Sheet Card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 500.dp),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, Color(0xFFE2E8F0))
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Text(
                    text = if (isHinglish) "⚡ Quick Verb Matching Chart" else if (isOdia) OdiaTranslations.getBilingualOdia("⚡ Quick Verb Matching Chart", "⚡ Quick Verb Matching Chart") else "⚡ Quick Verb Matching Chart",
                    fontSize = 13.5.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    // Singular box
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(8.dp))
                            .background(Color(0xFFFEF3C7))
                            .padding(8.dp)
                    ) {
                        Column {
                            Text(
                                text = if (isHinglish) "Singular (Ekvachan)" else if (isOdia) OdiaTranslations.getBilingualOdia("Singular Subject", "Singular (Ekvachan)") else "Singular Subject",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFFB45309)
                            )
                            Spacer(modifier = Modifier.height(3.dp))
                            Text(
                                text = "• is / was\n• has / does\n• plays / writes\n(ends in -s / -es)",
                                fontSize = 11.5.sp,
                                color = Color(0xFF78350F),
                                lineHeight = 16.sp
                            )
                        }
                    }

                    // Plural box
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(8.dp))
                            .background(Color(0xFFDCFCE7))
                            .padding(8.dp)
                    ) {
                        Column {
                            Text(
                                text = if (isHinglish) "Plural (Bahuvachan)" else if (isOdia) OdiaTranslations.getBilingualOdia("Plural Subject", "Plural (Bahuvachan)") else "Plural Subject",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF15803D)
                            )
                            Spacer(modifier = Modifier.height(3.dp))
                            Text(
                                text = "• are / were\n• have / do\n• play / write\n(base verb without -s)",
                                fontSize = 11.5.sp,
                                color = Color(0xFF166534),
                                lineHeight = 16.sp
                            )
                        }
                    }
                }
            }
        }

        // 6 Expandable Rule Cards
        SubjectVerbAgreementRepository.rulesList.forEachIndexed { index, rule ->
            SVARuleExpandableCard(
                rule = rule,
                isHinglish = isHinglish,
                isExpanded = expandedRuleIndex == index,
                onToggle = {
                    expandedRuleIndex = if (expandedRuleIndex == index) -1 else index
                }
            )
        }

        Spacer(modifier = Modifier.height(4.dp))

        // Button to move to Part B
        Button(
            onClick = onGoToPartB,
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 500.dp)
                .heightIn(min = 46.dp)
                .testTag("sva_go_to_part_b_button"),
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue)
        ) {
            Text(
                text = if (isHinglish) "Agla: Part B – Examples Dekhein" else if (isOdia) OdiaTranslations.getBilingualOdia("Next: Part B – View Examples", "Agla: Part B – Examples Dekhein") else "Next: Part B – View Examples",
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(modifier = Modifier.width(8.dp))
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                contentDescription = null,
                modifier = Modifier.size(16.dp)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Composable
private fun SVARuleExpandableCard(
    rule: SVARuleSection,
    isHinglish: Boolean,
    isExpanded: Boolean,
    onToggle: () -> Unit
) {
    val rotationAngle by animateFloatAsState(
        targetValue = if (isExpanded) 180f else 0f,
        animationSpec = tween(durationMillis = 200),
        label = "arrowRotation"
    )

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .widthIn(max = 500.dp)
            .clickable { onToggle() },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, if (isExpanded) PrimaryBlue else Color(0xFFE2E8F0)),
        elevation = CardDefaults.cardElevation(defaultElevation = if (isExpanded) 2.dp else 0.dp)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            // Header Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Box(
                        modifier = Modifier
                            .size(28.dp)
                            .clip(CircleShape)
                            .background(PrimaryContainer),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "${rule.ruleNumber}",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = PrimaryBlue
                        )
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = if (isHinglish) rule.ruleTitleHi else if (isOdia) OdiaTranslations.getBilingualOdia(rule.ruleTitleEn, rule.ruleTitleHi) else rule.ruleTitleEn,
                        fontSize = 13.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                }

                Icon(
                    imageVector = Icons.Default.KeyboardArrowDown,
                    contentDescription = if (isExpanded) "Collapse" else "Expand",
                    tint = TextSecondary,
                    modifier = Modifier
                        .size(22.dp)
                        .rotate(rotationAngle)
                )
            }

            AnimatedVisibility(
                visible = isExpanded,
                enter = fadeIn() + expandVertically(),
                exit = fadeOut() + shrinkVertically()
            ) {
                Column(modifier = Modifier.padding(top = 12.dp)) {
                    HorizontalDivider(color = Color(0xFFF1F5F9), thickness = 1.dp)
                    Spacer(modifier = Modifier.height(10.dp))

                    // Simple Explanation Note
                    val ruleNoteText = if (isHinglish) rule.shortNoteHi else if (isOdia) OdiaTranslations.getBilingualOdia(rule.shortNoteEn, rule.shortNoteHi) else rule.shortNoteEn
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.Top,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = ruleNoteText,
                            fontSize = 12.5.sp,
                            color = TextSecondary,
                            lineHeight = 18.sp,
                            modifier = Modifier.weight(1f)
                        )
                        AudioSpeakerButton(
                            textToSpeak = ruleNoteText,
                            tint = PrimaryBlue,
                            size = 28.dp,
                            iconSize = 15.dp,
                            modifier = Modifier.padding(start = 8.dp),
                            testTag = "audio_sva_rule_${rule.ruleNumber}"
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Golden Tip Callout
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(8.dp))
                            .background(Color(0xFFFEF9C3))
                            .border(1.dp, Color(0xFFFDE047), RoundedCornerShape(8.dp))
                            .padding(10.dp)
                    ) {
                        Row(verticalAlignment = Alignment.Top) {
                            Icon(
                                imageVector = Icons.Default.Lightbulb,
                                contentDescription = "Golden Tip",
                                tint = Color(0xFFCA8A04),
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = if (isHinglish) rule.goldenTipHi else if (isOdia) OdiaTranslations.getBilingualOdia(rule.goldenTipEn, rule.goldenTipHi) else rule.goldenTipEn,
                                fontSize = 11.5.sp,
                                color = Color(0xFF713F12),
                                lineHeight = 16.sp
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Subject-Verb Agreement Chart
                    Text(
                        text = if (isHinglish) "📊 Subject–Verb Chart:" else if (isOdia) OdiaTranslations.getBilingualOdia("📊 Subject–Verb Chart:", "📊 Subject–Verb Chart:") else "📊 Subject–Verb Chart:",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryBlue
                    )
                    Spacer(modifier = Modifier.height(6.dp))

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(8.dp))
                            .background(Color(0xFFF8FAFC))
                            .border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(8.dp))
                    ) {
                        rule.chartRows.forEachIndexed { rIdx, (subject, verb) ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(if (rIdx % 2 == 0) Color.Transparent else Color(0xFFF1F5F9))
                                    .padding(horizontal = 10.dp, vertical = 7.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = subject,
                                    fontSize = 11.5.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = TextPrimary,
                                    modifier = Modifier.weight(1f)
                                )
                                Text(
                                    text = "➔",
                                    fontSize = 11.sp,
                                    color = Color(0xFF94A3B8),
                                    modifier = Modifier.padding(horizontal = 4.dp)
                                )
                                Text(
                                    text = verb,
                                    fontSize = 11.5.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF0369A1),
                                    modifier = Modifier.weight(1.2f),
                                    textAlign = TextAlign.End
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Examples
                    Text(
                        text = if (isHinglish) "📝 Examples in Sentences:" else if (isOdia) OdiaTranslations.getBilingualOdia("📝 Examples in Sentences:", "📝 Examples in Sentences:") else "📝 Examples in Sentences:",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                    Spacer(modifier = Modifier.height(6.dp))

                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        rule.examples.forEach { (en, hi) ->
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(Color(0xFFF1F5F9))
                                    .padding(8.dp)
                            ) {
                                Column {
                                    Text(
                                        text = en,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = TextPrimary
                                    )
                                    if (isHinglish) {
                                        Text(
                                            text = hi,
                                            fontSize = 10.5.sp,
                                            color = TextMuted
                                        )
                                    } else if (isOdia) {
                                        Text(
                                            text = OdiaTranslations.getTranslation(en, hi),
                                            fontSize = 10.5.sp,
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

// ---------------------------------------------------------------------
// PART B: REAL-LIFE EXAMPLES & MINI Q&A CONVERSATIONS
// ---------------------------------------------------------------------
@Composable
private fun SVAPartBScreen(
    isHinglish: Boolean,
    onGoToPartC: () -> Unit
) {
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Section Header Card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 500.dp),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFDCFCE7)),
            border = BorderStroke(1.dp, Color(0xFFBBF7D0))
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Text(
                    text = if (isHinglish) "Part B – Rozmarra ke Udaharan & Baat-Cheet" else if (isOdia) OdiaTranslations.getBilingualOdia("Part B – Real-Life Examples & Dialogues", "Part B – Rozmarra ke Udaharan & Baat-Cheet") else "Part B – Real-Life Examples & Dialogues",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF15803D)
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = if (isHinglish) {
                "Niyam ratne ki zaroorat nahi hai! Rozmarra ke sentences aur mini conversations me sahi Subject-Verb Agreement ka flow dekhein."
            } else if (isOdia) {
                OdiaTranslations.getBilingualOdia("Observe how native speakers naturally balance subjects and verbs in daily life sentences and rapid Q&A dialogues without overthinking rules.", "Niyam ratne ki zaroorat nahi hai! Rozmarra ke sentences aur mini conversations me sahi Subject-Verb Agreement ka flow dekhein.")
            } else {
                "Observe how native speakers naturally balance subjects and verbs in daily life sentences and rapid Q&A dialogues without overthinking rules."
            },
                    fontSize = 12.5.sp,
                    color = TextSecondary,
                    lineHeight = 17.sp
                )
            }
        }

        // Section 1: Basic Singular vs Plural
        SVACategoryBlock(
            title = if (isHinglish) "1. Basic Singular vs Plural Sentences" else if (isOdia) OdiaTranslations.getBilingualOdia("1. Basic Singular vs Plural Sentences", "1. Basic Singular vs Plural Sentences") else "1. Basic Singular vs Plural Sentences",
            badgeText = "Core",
            items = SubjectVerbAgreementRepository.basicExamples,
            isHinglish = isHinglish
        )

        // Section 2: Indefinite Pronouns (Everyone, Each, Nobody)
        SVACategoryBlock(
            title = if (isHinglish) "2. Everyone, Each, Nobody (Singular Verbs)" else if (isOdia) OdiaTranslations.getBilingualOdia("2. Everyone, Each & Nobody", "2. Everyone, Each, Nobody (Singular Verbs)") else "2. Everyone, Each & Nobody",
            badgeText = "Always Singular",
            items = SubjectVerbAgreementRepository.pronounExamples,
            isHinglish = isHinglish
        )

        // Section 3: Confusing Nouns (Police, News, People, Physics)
        SVACategoryBlock(
            title = if (isHinglish) "3. Confusing Nouns (Police, News, People, Physics)" else if (isOdia) OdiaTranslations.getBilingualOdia("3. Confusing Nouns", "3. Confusing Nouns (Police, News, People, Physics)") else "3. Confusing Nouns",
            badgeText = "Tricky Words",
            items = SubjectVerbAgreementRepository.confusingExamples,
            isHinglish = isHinglish
        )

        // Section 4: Compound Subjects & Measurements
        SVACategoryBlock(
            title = if (isHinglish) "4. 'And' / 'Or' & Measurement Units" else if (isOdia) OdiaTranslations.getBilingualOdia("4. 'And', 'Or' & Measurement Units", "4. 'And' / 'Or' & Measurement Units") else "4. 'And', 'Or' & Measurement Units",
            badgeText = "Units & Pairs",
            items = SubjectVerbAgreementRepository.compoundExamples,
            isHinglish = isHinglish
        )

        // Section 5: Mini Q&A Dialogues
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 500.dp),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, Color(0xFFE2E8F0))
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Forum,
                            contentDescription = null,
                            tint = PrimaryBlue,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = if (isHinglish) "Rozmarra ki Baat-Cheet (Q&A)" else if (isOdia) OdiaTranslations.getBilingualOdia("Daily Communication Dialogues", "Rozmarra ki Baat-Cheet (Q&A)") else "Daily Communication Dialogues",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        )
                    }

                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .background(Color(0xFFEDE9FE))
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = "8 Dialogues",
                            fontSize = 10.5.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF7C3AED)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                SubjectVerbAgreementRepository.dialoguesList.forEachIndexed { dIdx, d ->
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(8.dp))
                            .background(Color(0xFFF8FAFC))
                            .border(1.dp, Color(0xFFF1F5F9), RoundedCornerShape(8.dp))
                            .padding(10.dp)
                    ) {
                        // Question
                        Row(verticalAlignment = Alignment.Top) {
                            Text(
                                text = "Q: ",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = PrimaryBlue
                            )
                            Text(
                                text = d.question,
                                fontSize = 12.5.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = TextPrimary
                            )
                        }
                        if (isHinglish) {
                            Text(
                                text = "(${d.questionHi})",
                                fontSize = 10.5.sp,
                                color = TextMuted,
                                modifier = Modifier.padding(start = 18.dp)
                            )
                        } else if (isOdia) {
                            Text(
                                text = "(${OdiaTranslations.getTranslation(d.question, d.questionHi)})",
                                fontSize = 10.5.sp,
                                color = TextMuted,
                                modifier = Modifier.padding(start = 18.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(6.dp))

                        // Answer
                        Row(verticalAlignment = Alignment.Top) {
                            Text(
                                text = "A: ",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF15803D)
                            )
                            Text(
                                text = d.answer,
                                fontSize = 12.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF15803D)
                            )
                        }
                        if (isHinglish) {
                            Text(
                                text = "(${d.answerHi})",
                                fontSize = 10.5.sp,
                                color = TextMuted,
                                modifier = Modifier.padding(start = 18.dp)
                            )
                        } else if (isOdia) {
                            Text(
                                text = "(${OdiaTranslations.getTranslation(d.answer, d.answerHi)})",
                                fontSize = 10.5.sp,
                                color = TextMuted,
                                modifier = Modifier.padding(start = 18.dp)
                            )
                        }
                    }

                    if (dIdx < SubjectVerbAgreementRepository.dialoguesList.size - 1) {
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(4.dp))

        // Button to move to Part C
        Button(
            onClick = onGoToPartC,
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 500.dp)
                .heightIn(min = 46.dp)
                .testTag("sva_go_to_part_c_button"),
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue)
        ) {
            Text(
                text = if (isHinglish) "Agla: Part C – Practice Questions Shuru Karein" else if (isOdia) OdiaTranslations.getBilingualOdia("Next: Part C – Start Practice Questions", "Agla: Part C – Practice Questions Shuru Karein") else "Next: Part C – Start Practice Questions",
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(modifier = Modifier.width(8.dp))
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                contentDescription = null,
                modifier = Modifier.size(16.dp)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Composable
private fun SVACategoryBlock(
    title: String,
    badgeText: String,
    items: List<SVAExampleItem>,
    isHinglish: Boolean
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .widthIn(max = 500.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, Color(0xFFE2E8F0))
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = title,
                    fontSize = 13.5.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .background(Color(0xFFE0F2FE))
                        .padding(horizontal = 6.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = badgeText,
                        fontSize = 10.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF0369A1)
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items.forEach { item ->
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(8.dp))
                            .background(Color(0xFFF8FAFC))
                            .border(1.dp, Color(0xFFF1F5F9), RoundedCornerShape(8.dp))
                            .padding(10.dp)
                    ) {
                        Column {
                            Text(
                                text = item.english,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = TextPrimary
                            )
                            if (isHinglish || isOdia) {
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = if (isOdia) OdiaTranslations.getTranslation(item.english, item.hindi) else item.hindi,
                                    fontSize = 11.sp,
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

// ---------------------------------------------------------------------
// PART C: PRACTICE QUESTIONS (Random 10 Questions from 56-Item Bank)
// ---------------------------------------------------------------------
@Composable
private fun SVAPartCScreen(isHinglish: Boolean) {
    var questions by remember { mutableStateOf(SubjectVerbAgreementRepository.getRandomPracticeQuestions(10)) }
    var currentIndex by remember { mutableIntStateOf(0) }
    var selectedOptionIndex by remember { mutableStateOf<Int?>(null) }
    var hasAnsweredCurrent by remember { mutableStateOf(false) }
    var correctAnswersCount by remember { mutableIntStateOf(0) }
    var wrongAnswersCount by remember { mutableIntStateOf(0) }
    var isQuizCompleted by remember { mutableStateOf(false) }

    fun resetQuiz() {
        questions = SubjectVerbAgreementRepository.getRandomPracticeQuestions(10)
        currentIndex = 0
        selectedOptionIndex = null
        hasAnsweredCurrent = false
        correctAnswersCount = 0
        wrongAnswersCount = 0
        isQuizCompleted = false
    }

    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        if (isQuizCompleted) {
            // Final Score Card
            SVAQuizResultCard(
                totalQuestions = questions.size,
                correctCount = correctAnswersCount,
                wrongCount = wrongAnswersCount,
                isHinglish = isHinglish,
                onTryAgain = { resetQuiz() }
            )
        } else {
            val currentQuestion = questions.getOrNull(currentIndex)
            if (currentQuestion != null) {
                // Header & Progress Indicator
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 500.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Question ${currentIndex + 1} of ${questions.size}",
                        fontSize = 13.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryBlue
                    )

                    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(4.dp))
                                .background(Color(0xFFEDE9FE))
                                .padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = if (isHinglish) currentQuestion.type.labelHi else if (isOdia) OdiaTranslations.getBilingualOdia(currentQuestion.type.labelEn, currentQuestion.type.labelHi) else currentQuestion.type.labelEn,
                                fontSize = 10.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF7C3AED)
                            )
                        }

                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(4.dp))
                                .background(Color(0xFFE0F2FE))
                                .padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = currentQuestion.ruleCategory,
                                fontSize = 10.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF0284C7)
                            )
                        }
                    }
                }

                LinearProgressIndicator(
                    progress = { (currentIndex + 1).toFloat() / questions.size.toFloat() },
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 500.dp)
                        .height(6.dp)
                        .clip(RoundedCornerShape(3.dp)),
                    color = PrimaryBlue,
                    trackColor = Color(0xFFE2E8F0),
                    strokeCap = StrokeCap.Round
                )

                // Prompt Card
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 500.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, Color(0xFFCBD5E1))
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        currentQuestion.contextSentence?.let { ctx ->
                            Text(
                                text = ctx,
                                fontSize = 11.5.sp,
                                color = TextMuted,
                                fontWeight = FontWeight.Medium
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                        }

                        Text(
                            text = currentQuestion.promptEn,
                            fontSize = 14.5.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary,
                            lineHeight = 20.sp
                        )

                        if (isHinglish) {
                            Spacer(modifier = Modifier.height(3.dp))
                            Text(
                                text = currentQuestion.promptHi,
                                fontSize = 12.sp,
                                color = TextMuted
                            )
                        } else if (isOdia) {
                            Spacer(modifier = Modifier.height(3.dp))
                            Text(
                                text = OdiaTranslations.getBilingualOdia(currentQuestion.promptEn, currentQuestion.promptHi),
                                fontSize = 12.sp,
                                color = TextMuted
                            )
                        }
                    }
                }

                // Options List
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 500.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    currentQuestion.options.forEachIndexed { optIndex, optionText ->
                        val isSelected = selectedOptionIndex == optIndex
                        val isCorrect = optIndex == currentQuestion.correctIndex

                        val containerColor by animateColorAsState(
                            targetValue = when {
                                !hasAnsweredCurrent -> if (isSelected) PrimaryContainer else Color.White
                                isCorrect -> SuccessContainer
                                isSelected -> ErrorContainer
                                else -> Color.White
                            },
                            animationSpec = tween(250),
                            label = "optionColor"
                        )

                        val borderColor by animateColorAsState(
                            targetValue = when {
                                !hasAnsweredCurrent -> if (isSelected) PrimaryBlue else Color(0xFFE2E8F0)
                                isCorrect -> SuccessGreen
                                isSelected -> ErrorRed
                                else -> Color(0xFFE2E8F0)
                            },
                            animationSpec = tween(250),
                            label = "optionBorderColor"
                        )

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("sva_quiz_option_${optIndex}")
                                .clickable(enabled = !hasAnsweredCurrent) {
                                    selectedOptionIndex = optIndex
                                    hasAnsweredCurrent = true
                                    if (optIndex == currentQuestion.correctIndex) {
                                        correctAnswersCount++
                                    } else {
                                        wrongAnswersCount++
                                    }
                                },
                            shape = RoundedCornerShape(10.dp),
                            colors = CardDefaults.cardColors(containerColor = containerColor),
                            border = BorderStroke(1.5.dp, borderColor)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 12.dp, vertical = 11.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(24.dp)
                                        .clip(CircleShape)
                                        .background(
                                            when {
                                                !hasAnsweredCurrent -> if (isSelected) PrimaryBlue else Color(0xFFF1F5F9)
                                                isCorrect -> SuccessGreen
                                                isSelected -> ErrorRed
                                                else -> Color(0xFFF1F5F9)
                                            }
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = ('A' + optIndex).toString(),
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = when {
                                            !hasAnsweredCurrent -> if (isSelected) Color.White else TextSecondary
                                            isCorrect || isSelected -> Color.White
                                            else -> TextSecondary
                                        }
                                    )
                                }

                                Spacer(modifier = Modifier.width(10.dp))

                                Text(
                                    text = optionText,
                                    fontSize = 13.5.sp,
                                    fontWeight = if (isSelected || (hasAnsweredCurrent && isCorrect)) FontWeight.Bold else FontWeight.Medium,
                                    color = TextPrimary,
                                    modifier = Modifier.weight(1f)
                                )

                                if (hasAnsweredCurrent) {
                                    if (isCorrect) {
                                        Icon(
                                            imageVector = Icons.Default.CheckCircle,
                                            contentDescription = "Correct",
                                            tint = SuccessGreen,
                                            modifier = Modifier.size(18.dp)
                                        )
                                    } else if (isSelected) {
                                        Icon(
                                            imageVector = Icons.Default.Close,
                                            contentDescription = "Wrong",
                                            tint = ErrorRed,
                                            modifier = Modifier.size(18.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // Instant Feedback Box
                if (hasAnsweredCurrent) {
                    val wasCorrect = selectedOptionIndex == currentQuestion.correctIndex
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 500.dp),
                        shape = RoundedCornerShape(10.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (wasCorrect) SuccessContainer else ErrorContainer
                        ),
                        border = BorderStroke(1.dp, if (wasCorrect) SuccessGreen else ErrorRed)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = if (wasCorrect) Icons.Default.CheckCircle else Icons.Default.Close,
                                    contentDescription = null,
                                    tint = if (wasCorrect) SuccessGreen else ErrorRed,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = if (wasCorrect) {
                                        if (isHinglish) "Sahi Jawab! (Correct)" else if (isOdia) OdiaTranslations.getBilingualOdia("Correct!", "Sahi Jawab! (Correct)") else "Correct!"
                                    } else {
                                        if (isHinglish) "Galat! Sahi jawab: ${currentQuestion.options[currentQuestion.correctIndex]}" else if (isOdia) OdiaTranslations.getBilingualOdia("Incorrect! Correct answer: ${currentQuestion.options[currentQuestion.correctIndex]}", "Galat! Sahi jawab: ${currentQuestion.options[currentQuestion.correctIndex]}") else "Incorrect! Correct answer: ${currentQuestion.options[currentQuestion.correctIndex]}"
                                    },
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (wasCorrect) Color(0xFF166534) else Color(0xFF991B1B)
                                )
                            }

                            Spacer(modifier = Modifier.height(4.dp))

                            Text(
                                text = if (isHinglish) currentQuestion.explanationHi else if (isOdia) OdiaTranslations.getBilingualOdia(currentQuestion.explanationEn, currentQuestion.explanationHi) else currentQuestion.explanationEn,
                                fontSize = 12.sp,
                                color = TextPrimary,
                                lineHeight = 16.sp
                            )
                        }
                    }

                    // Next / Finish Button
                    Button(
                        onClick = {
                            if (currentIndex < questions.size - 1) {
                                currentIndex++
                                selectedOptionIndex = null
                                hasAnsweredCurrent = false
                            } else {
                                isQuizCompleted = true
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 500.dp)
                            .heightIn(min = 48.dp)
                            .testTag("sva_quiz_next_button"),
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue)
                    ) {
                        Text(
                            text = if (currentIndex < questions.size - 1) {
                                if (isHinglish) "Agla Prashna (Next)" else if (isOdia) OdiaTranslations.getBilingualOdia("Next Question", "Agla Prashna (Next)") else "Next Question"
                            } else {
                                if (isHinglish) "Result Dekhein" else if (isOdia) OdiaTranslations.getBilingualOdia("View Final Results", "Result Dekhein") else "View Final Results"
                            },
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
    }
}

// ---------------------------------------------------------------------
// QUIZ RESULT CARD (Displays final score like "8 / 10", breakdown, & Try Again)
// ---------------------------------------------------------------------
@Composable
private fun SVAQuizResultCard(
    totalQuestions: Int,
    correctCount: Int,
    wrongCount: Int,
    isHinglish: Boolean,
    onTryAgain: () -> Unit
) {
    val percentage = if (totalQuestions > 0) (correctCount * 100) / totalQuestions else 0

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .widthIn(max = 500.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        border = BorderStroke(1.dp, Color(0xFFE2E8F0))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Trophy or Star badge
            Box(
                modifier = Modifier
                    .size(60.dp)
                    .clip(CircleShape)
                    .background(
                        if (percentage >= 70) Color(0xFFDCFCE7) else Color(0xFFFEF3C7)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = if (percentage >= 70) Icons.Default.EmojiEvents else Icons.Default.Star,
                    contentDescription = null,
                    tint = if (percentage >= 70) SuccessGreen else Color(0xFFD97706),
                    modifier = Modifier.size(32.dp)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = if (isHinglish) "Practice Session Samapt!" else if (isOdia) OdiaTranslations.getBilingualOdia("Practice Session Completed!", "Practice Session Samapt!") else "Practice Session Completed!",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )

            Text(
                text = if (percentage >= 80) {
                    if (isHinglish) "Shaandar! Subject–Verb Agreement par aapki pakad bohot achhi hai." else if (isOdia) OdiaTranslations.getBilingualOdia("Outstanding! You have mastered Subject–Verb Agreement rules.", "Shaandar! Subject–Verb Agreement par aapki pakad bohot achhi hai.") else "Outstanding! You have mastered Subject–Verb Agreement rules."
                } else if (percentage >= 60) {
                    if (isHinglish) "Achha prayas! Kuch tricky rules (news, police, each) par thoda dhyan dein." else if (isOdia) OdiaTranslations.getBilingualOdia("Good effort! Revise tricky words like police, news, and indefinite pronouns.", "Achha prayas! Kuch tricky rules (news, police, each) par thoda dhyan dein.") else "Good effort! Revise tricky words like police, news, and indefinite pronouns."
                } else {
                    if (isHinglish) "Part A ke rules dobara padhein aur nayi practice shuru karein." else if (isOdia) OdiaTranslations.getBilingualOdia("Review Part A notes and charts, then try a fresh quiz!", "Part A ke rules dobara padhein aur nayi practice shuru karein.") else "Review Part A notes and charts, then try a fresh quiz!"
                },
                fontSize = 12.5.sp,
                color = TextSecondary,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(top = 4.dp, bottom = 16.dp)
            )

            // Final score display (e.g. 8 / 10)
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .background(PrimaryContainer)
                    .padding(horizontal = 24.dp, vertical = 12.dp)
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = if (isHinglish) "Aapka Final Score" else if (isOdia) OdiaTranslations.getBilingualOdia("Your Final Score", "Aapka Final Score") else "Your Final Score",
                        fontSize = 11.5.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = PrimaryBlue
                    )
                    Text(
                        text = "$correctCount / $totalQuestions",
                        fontSize = 30.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = PrimaryBlue
                    )
                    Text(
                        text = "$percentage% Accuracy",
                        fontSize = 11.sp,
                        color = TextSecondary
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Stat breakdown
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                // Total
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "$totalQuestions",
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                    Text(
                        text = if (isHinglish) "Kul Prashna" else if (isOdia) OdiaTranslations.getBilingualOdia("Total", "Kul Prashna") else "Total",
                        fontSize = 11.sp,
                        color = TextMuted
                    )
                }

                // Correct
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "$correctCount",
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold,
                        color = SuccessGreen
                    )
                    Text(
                        text = if (isHinglish) "Sahi (Correct)" else if (isOdia) OdiaTranslations.getBilingualOdia("Correct", "Sahi (Correct)") else "Correct",
                        fontSize = 11.sp,
                        color = TextMuted
                    )
                }

                // Wrong
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "$wrongCount",
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold,
                        color = ErrorRed
                    )
                    Text(
                        text = if (isHinglish) "Galat (Wrong)" else if (isOdia) OdiaTranslations.getBilingualOdia("Wrong", "Galat (Wrong)") else "Wrong",
                        fontSize = 11.sp,
                        color = TextMuted
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Try Again Button (generates fresh randomized 10 questions)
            Button(
                onClick = onTryAgain,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 46.dp)
                    .testTag("sva_try_again_button"),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue)
            ) {
                Icon(
                    imageVector = Icons.Default.Refresh,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = if (isHinglish) "Naye 10 Prashna Khele (Try Again)" else if (isOdia) OdiaTranslations.getBilingualOdia("Try Fresh 10 Questions", "Naye 10 Prashna Khele (Try Again)") else "Try Fresh 10 Questions",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}
