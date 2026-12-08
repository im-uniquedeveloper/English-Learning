package com.example.englishapp.ui.screens

import com.example.englishapp.data.isOdia
import com.example.englishapp.data.OdiaTranslations
import com.example.englishapp.ui.components.AudioSpeakerButton

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Stars
import androidx.compose.material.icons.filled.TableChart
import androidx.compose.material.icons.filled.Visibility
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
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.englishapp.data.DetailedTenseExamples
import com.example.englishapp.data.FormExampleSet
import com.example.englishapp.data.LanguageMode
import com.example.englishapp.data.TenseExampleItem
import com.example.englishapp.data.TenseInfo
import com.example.englishapp.data.TensePracticeQuestion
import com.example.englishapp.data.TenseQuestionType
import com.example.englishapp.data.TenseStructure
import com.example.englishapp.data.TenseSummaryRow
import com.example.englishapp.data.TensesExamplesRepository
import com.example.englishapp.data.TensesPracticeRepository
import com.example.englishapp.data.TensesRepository
import com.example.englishapp.ui.TensesTab
import com.example.englishapp.ui.components.LanguageToggle
import com.example.englishapp.ui.theme.AccentAmber
import com.example.englishapp.ui.theme.AccentAmberContainer
import com.example.englishapp.ui.theme.ErrorContainer
import com.example.englishapp.ui.theme.ErrorRed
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
fun TensesScreen(
    currentLanguageMode: LanguageMode,
    currentTab: TensesTab,
    onTabSelected: (TensesTab) -> Unit,
    onLanguageToggle: (LanguageMode) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isHinglish = currentLanguageMode == LanguageMode.HINGLISH
    val isOdia = currentLanguageMode == LanguageMode.ODIA

    BackHandler(enabled = true) {
        onBack()
    }

    Surface(
        modifier = modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Top App Bar
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = if (isHinglish) "Tenses (kal)" else if (isOdia) OdiaTranslations.getBilingualOdia("Tenses", "Tenses (kal)") else "Tenses",
                            fontSize = 19.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        )
                        Text(
                            text = if (isHinglish) "Tense = Time + Action" else if (isOdia) OdiaTranslations.getBilingualOdia("Core Grammar • 12 Tenses", "Tense = Time + Action") else "Core Grammar • 12 Tenses",
                            fontSize = 12.sp,
                            color = TextMuted
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("tenses_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = TextPrimary
                        )
                    }
                },
                actions = {
                    LanguageToggle(
                        currentMode = currentLanguageMode,
                        onModeSelected = onLanguageToggle
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )

            // Tabs: Part A - Notes, Part B - Examples, Part C - Practice
            ScrollableTabRow(
                selectedTabIndex = currentTab.ordinal,
                containerColor = MaterialTheme.colorScheme.surface,
                contentColor = PrimaryBlue,
                edgePadding = 16.dp,
                indicator = { tabPositions ->
                    if (currentTab.ordinal < tabPositions.size) {
                        TabRowDefaults.SecondaryIndicator(
                            modifier = Modifier.tabIndicatorOffset(tabPositions[currentTab.ordinal]),
                            color = PrimaryBlue,
                            height = 3.dp
                        )
                    }
                }
            ) {
                Tab(
                    selected = currentTab == TensesTab.PART_A,
                    onClick = { onTabSelected(TensesTab.PART_A) },
                    text = {
                        Text(
                            text = if (isHinglish) "Part A - Notes (nots)" else if (isOdia) OdiaTranslations.getBilingualOdia("Part A - Notes", "Part A - Notes (nots)") else "Part A - Notes",
                            fontWeight = if (currentTab == TensesTab.PART_A) FontWeight.Bold else FontWeight.Medium,
                            fontSize = 13.5.sp,
                            color = if (currentTab == TensesTab.PART_A) PrimaryBlue else TextMuted
                        )
                    },
                    modifier = Modifier.testTag("tenses_tab_part_a")
                )

                Tab(
                    selected = currentTab == TensesTab.PART_B,
                    onClick = { onTabSelected(TensesTab.PART_B) },
                    text = {
                        Text(
                            text = if (isHinglish) "Part B - Examples (udaharan)" else if (isOdia) OdiaTranslations.getBilingualOdia("Part B - Examples", "Part B - Examples (udaharan)") else "Part B - Examples",
                            fontWeight = if (currentTab == TensesTab.PART_B) FontWeight.Bold else FontWeight.Medium,
                            fontSize = 13.5.sp,
                            color = if (currentTab == TensesTab.PART_B) PrimaryBlue else TextMuted
                        )
                    },
                    modifier = Modifier.testTag("tenses_tab_part_b")
                )

                Tab(
                    selected = currentTab == TensesTab.PART_C,
                    onClick = { onTabSelected(TensesTab.PART_C) },
                    text = {
                        Text(
                            text = if (isHinglish) "Part C - Practice (abhyas)" else if (isOdia) OdiaTranslations.getBilingualOdia("Part C - Practice", "Part C - Practice (abhyas)") else "Part C - Practice",
                            fontWeight = if (currentTab == TensesTab.PART_C) FontWeight.Bold else FontWeight.Medium,
                            fontSize = 13.5.sp,
                            color = if (currentTab == TensesTab.PART_C) PrimaryBlue else TextMuted
                        )
                    },
                    modifier = Modifier.testTag("tenses_tab_part_c")
                )
            }

            HorizontalDivider(color = Color(0xFFE2E8F0), thickness = 1.dp)

            // Body content based on selected tab
            when (currentTab) {
                TensesTab.PART_A -> {
                    TensesPartANotes(
                        isHinglish = isHinglish,
                        modifier = Modifier.weight(1f)
                    )
                }
                TensesTab.PART_B -> {
                    TensesPartBExamples(
                        isHinglish = isHinglish,
                        modifier = Modifier.weight(1f)
                    )
                }
                TensesTab.PART_C -> {
                    TensesPartCPractice(
                        isHinglish = isHinglish,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}

@Composable
fun TensesPartANotes(
    isHinglish: Boolean,
    modifier: Modifier = Modifier
) {
    var selectedFilter by remember { mutableStateOf("ALL") }

    val allTenses = remember { TensesRepository.allTenses }
    val summaryRows = remember { TensesRepository.summaryChartList }

    val filteredTenses = remember(selectedFilter) {
        when (selectedFilter) {
            "PRESENT" -> allTenses.filter { it.timeCategory == "Present" }
            "PAST" -> allTenses.filter { it.timeCategory == "Past" }
            "FUTURE" -> allTenses.filter { it.timeCategory == "Future" }
            else -> allTenses
        }
    }

    Column(
        modifier = modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 16.dp, vertical = 14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // 1. Overview Section Card (Tense = Time + Action)
        TensesOverviewCard(isHinglish = isHinglish)

        Spacer(modifier = Modifier.height(18.dp))

        // Quick Category Filter Chips
        Row(
            modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp).horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FilterChipItem(
                label = if (isHinglish) "Sabhi (All 12)" else if (isOdia) OdiaTranslations.getBilingualOdia("All (12)", "Sabhi (All 12)") else "All (12)",
                isSelected = selectedFilter == "ALL",
                onClick = { selectedFilter = "ALL" }
            )
            FilterChipItem(
                label = if (isHinglish) "Present (vartman)" else if (isOdia) OdiaTranslations.getBilingualOdia("Present (4)", "Present (vartman)") else "Present (4)",
                isSelected = selectedFilter == "PRESENT",
                onClick = { selectedFilter = "PRESENT" }
            )
            FilterChipItem(
                label = if (isHinglish) "Past (bhootkal)" else if (isOdia) OdiaTranslations.getBilingualOdia("Past (4)", "Past (bhootkal)") else "Past (4)",
                isSelected = selectedFilter == "PAST",
                onClick = { selectedFilter = "PAST" }
            )
            FilterChipItem(
                label = if (isHinglish) "Future (bhvishykal)" else if (isOdia) OdiaTranslations.getBilingualOdia("Future (4)", "Future (bhvishykal)") else "Future (4)",
                isSelected = selectedFilter == "FUTURE",
                onClick = { selectedFilter = "FUTURE" }
            )
            FilterChipItem(
                label = if (isHinglish) "Summary Chart (chart)" else if (isOdia) OdiaTranslations.getBilingualOdia("Summary Chart", "Summary Chart (chart)") else "Summary Chart",
                isSelected = selectedFilter == "CHART",
                onClick = { selectedFilter = "CHART" }
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // If user chose CHART filter directly, show only the summary chart
        if (selectedFilter == "CHART") {
            TensesSummaryChartCard(
                isHinglish = isHinglish,
                summaryRows = summaryRows
            )
        } else {
            // Display tenses grouped with clear section dividers
            val presentList = filteredTenses.filter { it.timeCategory == "Present" }
            val pastList = filteredTenses.filter { it.timeCategory == "Past" }
            val futureList = filteredTenses.filter { it.timeCategory == "Future" }

            if (presentList.isNotEmpty()) {
                TenseCategoryHeader(
                    title = if (isHinglish) "1. PRESENT TENSES (vartman kal)" else if (isOdia) OdiaTranslations.getBilingualOdia("1. PRESENT TENSES", "1. PRESENT TENSES (vartman kal)") else "1. PRESENT TENSES",
                    subtitle = if (isHinglish) "Abhi ka samay (Happening now, habits & general facts)" else if (isOdia) OdiaTranslations.getBilingualOdia("Current time, routines, and ongoing actions", "Abhi ka samay (Happening now, habits & general facts)") else "Current time, routines, and ongoing actions",
                    badge = "4 Tenses",
                    color = Color(0xFF2563EB)
                )

                Spacer(modifier = Modifier.height(10.dp))

                presentList.forEach { tense ->
                    TenseDetailCard(tense = tense, isHinglish = isHinglish)
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }

            if (pastList.isNotEmpty()) {
                Spacer(modifier = Modifier.height(8.dp))

                TenseCategoryHeader(
                    title = if (isHinglish) "2. PAST TENSES (bhootkal)" else if (isOdia) OdiaTranslations.getBilingualOdia("2. PAST TENSES", "2. PAST TENSES (bhootkal)") else "2. PAST TENSES",
                    subtitle = if (isHinglish) "Beeta hua samay (Actions completed before now)" else if (isOdia) OdiaTranslations.getBilingualOdia("Actions that occurred before the present moment", "Beeta hua samay (Actions completed before now)") else "Actions that occurred before the present moment",
                    badge = "4 Tenses",
                    color = Color(0xFFD97706)
                )

                Spacer(modifier = Modifier.height(10.dp))

                pastList.forEach { tense ->
                    TenseDetailCard(tense = tense, isHinglish = isHinglish)
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }

            if (futureList.isNotEmpty()) {
                Spacer(modifier = Modifier.height(8.dp))

                TenseCategoryHeader(
                    title = if (isHinglish) "3. FUTURE TENSES (bhvishykal)" else if (isOdia) OdiaTranslations.getBilingualOdia("3. FUTURE TENSES", "3. FUTURE TENSES (bhvishykal)") else "3. FUTURE TENSES",
                    subtitle = if (isHinglish) "Aane wala samay (Actions expected after now)" else if (isOdia) OdiaTranslations.getBilingualOdia("Actions expected or planned to happen after now", "Aane wala samay (Actions expected after now)") else "Actions expected or planned to happen after now",
                    badge = "4 Tenses",
                    color = Color(0xFF059669)
                )

                Spacer(modifier = Modifier.height(10.dp))

                futureList.forEach { tense ->
                    TenseDetailCard(tense = tense, isHinglish = isHinglish)
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }

            // Always show the 12 Tenses Summary Chart at the end of Part A (when not in a specific filter or when All is active)
            Spacer(modifier = Modifier.height(12.dp))
            TensesSummaryChartCard(
                isHinglish = isHinglish,
                summaryRows = summaryRows
            )
        }

        Spacer(modifier = Modifier.height(32.dp))
    }
}

@Composable
fun FilterChipItem(
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val bg = if (isSelected) PrimaryBlue else MaterialTheme.colorScheme.surface
    val textCol = if (isSelected) Color.White else TextSecondary
    val borderCol = if (isSelected) PrimaryBlue else Color(0xFFCBD5E1)

    Box(
        modifier = Modifier.clip(RoundedCornerShape(20.dp)).background(bg).border(1.dp, borderCol, RoundedCornerShape(20.dp)).clickable(onClick = onClick).padding(horizontal = 14.dp, vertical = 7.dp)
    ) {
        Text(
            text = label,
            fontSize = 12.5.sp,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
            color = textCol
        )
    }
}

@Composable
fun TensesOverviewCard(isHinglish: Boolean) {
    Card(
        modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp).testTag("tenses_overview_card"),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        border = BorderStroke(1.dp, PrimaryBlueLight.copy(alpha = 0.25f))
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            // Header Badge
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier.clip(RoundedCornerShape(8.dp)).background(PrimaryContainer).padding(horizontal = 10.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = if (isHinglish) "TENSE KI BUNIYAD (avdharna)" else if (isOdia) OdiaTranslations.getBilingualOdia("TENSE CONCEPT", "TENSE KI BUNIYAD (avdharna)") else "TENSE CONCEPT",
                        color = PrimaryBlue,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Schedule,
                        contentDescription = null,
                        tint = PrimaryBlue,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "3 × 4 = 12 Tenses",
                        fontSize = 11.5.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = PrimaryBlue
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // The Golden Formula Box: Tense = Time + Action
            Box(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp)).background(Color(0xFFEFF6FF)).border(1.5.dp, PrimaryBlueLight, RoundedCornerShape(14.dp)).padding(vertical = 14.dp, horizontal = 16.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "Tense = Time + Action",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = PrimaryBlue
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = if (isHinglish) "kal = samay (Time) + kaam ki sthiti (State of Action)" else if (isOdia) OdiaTranslations.getBilingualOdia("Tense expresses when an action occurs and its state of completion.", "kal = samay (Time) + kaam ki sthiti (State of Action)") else "Tense expresses when an action occurs and its state of completion.",
                        fontSize = 12.5.sp,
                        color = TextSecondary
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            Text(
                text = if (isHinglish) "Tense do cheezon se milkar banta hai: 'Time' batata hai ki kaam kab hua (Present, Past, ya Future), aur 'Action' batata hai ki kaam kitna hua (Simple, Continuous, Perfect, ya Perfect Continuous)." else if (isOdia) OdiaTranslations.getBilingualOdia("Every tense is built on two coordinates: 'Time' establishes when the event occurs, and 'Action' describes the state or flow of that event.", "Tense do cheezon se milkar banta hai: 'Time' batata hai ki kaam kab hua (Present, Past, ya Future), aur 'Action' batata hai ki kaam kitna hua (Simple, Continuous, Perfect, ya Perfect Continuous).") else "Every tense is built on two coordinates: 'Time' establishes when the event occurs, and 'Action' describes the state or flow of that event.",
                fontSize = 13.sp,
                color = TextSecondary,
                lineHeight = 18.5.sp
            )

            Spacer(modifier = Modifier.height(14.dp))

            // 3 Times Breakdown
            Text(
                text = if (isHinglish) "3 Times (3 samay ke prkar):" else if (isOdia) OdiaTranslations.getBilingualOdia("The 3 Times:", "3 Times (3 samay ke prkar):") else "The 3 Times:",
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )
            Spacer(modifier = Modifier.height(6.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                TimePill(
                    label = if (isHinglish) "1. Present\n(vartman • Now)" else if (isOdia) OdiaTranslations.getBilingualOdia("1. Present\n(Current • Now)", "1. Present\n(vartman • Now)") else "1. Present\n(Current • Now)",
                    color = Color(0xFF2563EB),
                    bgColor = Color(0xFFEFF6FF),
                    modifier = Modifier.weight(1f)
                )
                TimePill(
                    label = if (isHinglish) "2. Past\n(bhootkal • Before)" else if (isOdia) OdiaTranslations.getBilingualOdia("2. Past\n(Before Now)", "2. Past\n(bhootkal • Before)") else "2. Past\n(Before Now)",
                    color = Color(0xFFD97706),
                    bgColor = Color(0xFFFEF3C7),
                    modifier = Modifier.weight(1f)
                )
                TimePill(
                    label = if (isHinglish) "3. Future\n(bhvishykal • After)" else if (isOdia) OdiaTranslations.getBilingualOdia("3. Future\n(After Now)", "3. Future\n(bhvishykal • After)") else "3. Future\n(After Now)",
                    color = Color(0xFF059669),
                    bgColor = Color(0xFFD1FAE5),
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            // 4 Action Forms Breakdown
            Text(
                text = if (isHinglish) "4 Action States (kaam ki 4 sthitiyan):" else if (isOdia) OdiaTranslations.getBilingualOdia("The 4 Action States (Forms):", "4 Action States (kaam ki 4 sthitiyan):") else "The 4 Action States (Forms):",
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )
            Spacer(modifier = Modifier.height(6.dp))

            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                ActionStateRow(
                    number = "1",
                    name = if (isHinglish) "Simple (Indefinite)" else if (isOdia) OdiaTranslations.getBilingualOdia("Simple (Indefinite)", "Simple (Indefinite)") else "Simple (Indefinite)",
                    desc = if (isHinglish) "Daily habits, routine aur universal sach (aadten / niyam)" else if (isOdia) OdiaTranslations.getBilingualOdia("Habits, facts, routines, and regular occurrences", "Daily habits, routine aur universal sach (aadten / niyam)") else "Habits, facts, routines, and regular occurrences"
                )
                ActionStateRow(
                    number = "2",
                    name = if (isHinglish) "Continuous (Progressive)" else if (isOdia) OdiaTranslations.getBilingualOdia("Continuous (Progressive)", "Continuous (Progressive)") else "Continuous (Progressive)",
                    desc = if (isHinglish) "Kaam abhi lagatar chal raha hai (jaree kaam)" else if (isOdia) OdiaTranslations.getBilingualOdia("Ongoing, currently unfolding action in progress", "Kaam abhi lagatar chal raha hai (jaree kaam)") else "Ongoing, currently unfolding action in progress"
                )
                ActionStateRow(
                    number = "3",
                    name = if (isHinglish) "Perfect" else if (isOdia) OdiaTranslations.getBilingualOdia("Perfect", "Perfect") else "Perfect",
                    desc = if (isHinglish) "Kaam pura ho chuka hai (poorn kaam)" else if (isOdia) OdiaTranslations.getBilingualOdia("Completed action, with connection to that time", "Kaam pura ho chuka hai (poorn kaam)") else "Completed action, with connection to that time"
                )
                ActionStateRow(
                    number = "4",
                    name = if (isHinglish) "Perfect Continuous" else if (isOdia) OdiaTranslations.getBilingualOdia("Perfect Continuous", "Perfect Continuous") else "Perfect Continuous",
                    desc = if (isHinglish) "Pehle shuru hua tha aur samay ke saath jari hai (samay se jaree)" else if (isOdia) OdiaTranslations.getBilingualOdia("Started earlier and continuing across a duration", "Pehle shuru hua tha aur samay ke saath jari hai (samay se jaree)") else "Started earlier and continuing across a duration"
                )
            }
        }
    }
}

@Composable
fun TimePill(
    label: String,
    color: Color,
    bgColor: Color,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.clip(RoundedCornerShape(10.dp)).background(bgColor).border(1.dp, color.copy(alpha = 0.35f), RoundedCornerShape(10.dp)).padding(vertical = 8.dp, horizontal = 6.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = label,
            color = color,
            fontSize = 11.5.sp,
            fontWeight = FontWeight.Bold,
            lineHeight = 15.sp,
            textAlign = androidx.compose.ui.text.style.TextAlign.Center
        )
    }
}

@Composable
fun ActionStateRow(
    number: String,
    name: String,
    desc: String
) {
    Row(
        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(Color(0xFFF8FAFC)).border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(8.dp)).padding(horizontal = 10.dp, vertical = 7.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier.size(22.dp).clip(CircleShape).background(PrimaryContainer),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = number,
                color = PrimaryBlue,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold
            )
        }
        Spacer(modifier = Modifier.width(10.dp))
        Column {
            Text(
                text = name,
                fontSize = 12.5.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )
            Text(
                text = desc,
                fontSize = 11.5.sp,
                color = TextSecondary
            )
        }
    }
}

@Composable
fun TenseCategoryHeader(
    title: String,
    subtitle: String,
    badge: String,
    color: Color
) {
    Row(
        modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp).padding(horizontal = 4.dp, vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text(
                text = title,
                fontSize = 16.5.sp,
                fontWeight = FontWeight.ExtraBold,
                color = color
            )
            Text(
                text = subtitle,
                fontSize = 11.5.sp,
                color = TextMuted
            )
        }

        Box(
            modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(color.copy(alpha = 0.12f)).padding(horizontal = 8.dp, vertical = 3.dp)
        ) {
            Text(
                text = badge,
                color = color,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun TenseDetailCard(
    tense: TenseInfo,
    isHinglish: Boolean
) {
    var isExpanded by remember { mutableStateOf(true) }

    Card(
        modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp).testTag("tense_card_${tense.id}"),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        border = BorderStroke(1.dp, Color(0xFFCBD5E1))
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            // Tense Title Bar with toggle
            Row(
                modifier = Modifier.fillMaxWidth().clickable { isExpanded =!isExpanded },
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Box(
                        modifier = Modifier.size(32.dp).clip(CircleShape).background(PrimaryContainer),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "${tense.number}",
                            color = PrimaryBlue,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.width(10.dp))

                    Column {
                        Text(
                            text = if (isHinglish) tense.nameHi else if (isOdia) OdiaTranslations.getBilingualOdia(tense.nameEn, tense.nameHi) else tense.nameEn,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        )
                        Text(
                            text = tense.quickSummaryFormula,
                            fontSize = 11.5.sp,
                            color = PrimaryBlueLight,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }

                IconButton(
                    onClick = { isExpanded =!isExpanded },
                    modifier = Modifier.size(32.dp)
                ) {
                    Icon(
                        imageVector = if (isExpanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                        contentDescription = if (isExpanded) "Collapse" else "Expand",
                        tint = TextSecondary
                    )
                }
            }

            AnimatedVisibility(visible = isExpanded) {
                Column {
                    Spacer(modifier = Modifier.height(14.dp))
                    HorizontalDivider(color = Color(0xFFF1F5F9))
                    Spacer(modifier = Modifier.height(12.dp))

                    // 1. Definition & Where it is used
                    val tenseDefText = if (isHinglish) tense.definitionHi else if (isOdia) OdiaTranslations.getBilingualOdia(tense.definitionEn, tense.definitionHi) else tense.definitionEn
                    Box(
                        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).background(Color(0xFFF8FAFC)).padding(12.dp)
                    ) {
                        Column {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(
                                    modifier = Modifier.weight(1f, fill = false),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Info,
                                        contentDescription = null,
                                        tint = PrimaryBlue,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = if (isHinglish) "Definition & Kahan Use Hota Hai:" else if (isOdia) OdiaTranslations.getBilingualOdia("Definition & Usage:", "Definition & Kahan Use Hota Hai:") else "Definition & Usage:",
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = TextPrimary
                                    )
                                }
                                AudioSpeakerButton(
                                    textToSpeak = tenseDefText,
                                    tint = PrimaryBlue,
                                    size = 28.dp,
                                    iconSize = 15.dp,
                                    testTag = "audio_tense_${tense.id}"
                                )
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = tenseDefText,
                                fontSize = 13.sp,
                                color = TextSecondary,
                                lineHeight = 18.sp
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            val pointers = if (isHinglish) tense.usagePointersHi else if (isOdia) tense.usagePointersEn.mapIndexed { idx, en -> OdiaTranslations.getBilingualOdia(en, tense.usagePointersHi.getOrElse(idx) { en }) } else tense.usagePointersEn
                            pointers.forEach { pointer ->
                                Row(
                                    modifier = Modifier.padding(vertical = 2.dp),
                                    verticalAlignment = Alignment.Top
                                ) {
                                    Text(text = "• ", color = PrimaryBlueLight, fontWeight = FontWeight.Bold)
                                    Text(
                                        text = pointer,
                                        fontSize = 12.sp,
                                        color = TextSecondary,
                                        lineHeight = 16.sp
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // 2. The Helping Verb / Usage Chart
                    Text(
                        text = if (isHinglish) tense.chartTitleHi else if (isOdia) OdiaTranslations.getBilingualOdia(tense.chartTitleEn, tense.chartTitleHi) else tense.chartTitleEn,
                        fontSize = 13.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                    Spacer(modifier = Modifier.height(6.dp))

                    Column(
                        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(10.dp))
                    ) {
                        tense.chartRows.forEachIndexed { index, row ->
                            Column(
                                modifier = Modifier.fillMaxWidth().background(if (index % 2 == 0) Color(0xFFFFFFFF) else Color(0xFFF8FAFC)).padding(horizontal = 12.dp, vertical = 9.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = row.subjectGroup,
                                        fontSize = 12.5.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = TextPrimary,
                                        modifier = Modifier.weight(1.3f)
                                    )
                                    Box(
                                        modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(PrimaryContainer).padding(horizontal = 7.dp, vertical = 2.dp)
                                    ) {
                                        Text(
                                            text = row.helpingVerb,
                                            fontSize = 11.5.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = PrimaryBlue
                                        )
                                    }
                                }
                                Spacer(modifier = Modifier.height(3.dp))
                                Text(
                                    text = "Verb Form: ${row.mainVerbForm}",
                                    fontSize = 12.sp,
                                    color = Color(0xFF0F766E),
                                    fontWeight = FontWeight.Medium
                                )
                                if (!row.tip.isNullOrBlank()) {
                                    Text(
                                        text = "Tip: ${row.tip}",
                                        fontSize = 11.sp,
                                        color = TextMuted,
                                        lineHeight = 14.sp
                                    )
                                }
                            }
                            if (index < tense.chartRows.size - 1) {
                                HorizontalDivider(color = Color(0xFFE2E8F0), thickness = 0.5.dp)
                            }
                        }
                    }

                    // Special Rule Note Callout (if any)
                    if (!tense.specialRuleNoteEn.isNullOrBlank()) {
                        Spacer(modifier = Modifier.height(10.dp))
                        Box(
                            modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(AccentAmberContainer).padding(horizontal = 10.dp, vertical = 8.dp)
                        ) {
                            Row(verticalAlignment = Alignment.Top) {
                                Icon(
                                    imageVector = Icons.Default.Lightbulb,
                                    contentDescription = null,
                                    tint = AccentAmber,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = if (isHinglish) tense.specialRuleNoteHi?: tense.specialRuleNoteEn else if (isOdia) OdiaTranslations.getBilingualOdia(tense.specialRuleNoteEn, tense.specialRuleNoteHi ?: "") else tense.specialRuleNoteEn,
                                    fontSize = 11.5.sp,
                                    color = OnAccentAmberContainer,
                                    lineHeight = 16.sp
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // 3. The 4 Structures: Affirmative, Negative, Interrogative, WH-question
                    Text(
                        text = if (isHinglish) "4 Core Structures (4 bnavten v sootr):" else if (isOdia) OdiaTranslations.getBilingualOdia("4 Core Structures & Formulas:", "4 Core Structures (4 bnavten v sootr):") else "4 Core Structures & Formulas:",
                        fontSize = 13.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                    Spacer(modifier = Modifier.height(8.dp))

                    tense.structures.forEach { structure ->
                        StructureBlock(structure = structure, isHinglish = isHinglish)
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                }
            }
        }
    }
}

@Composable
fun StructureBlock(
    structure: TenseStructure,
    isHinglish: Boolean
) {
    Column(
        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).background(Color(0xFFF8FAFC)).border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(10.dp)).padding(10.dp)
    ) {
        // Structure Name & Formula
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = if (isHinglish) structure.typeNameHi else if (isOdia) OdiaTranslations.getBilingualOdia(structure.typeNameEn, structure.typeNameHi) else structure.typeNameEn,
                fontSize = 12.5.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )
        }

        Spacer(modifier = Modifier.height(4.dp))

        // Formula pill
        Box(
            modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(6.dp)).background(Color(0xFFEEF2F6)).padding(horizontal = 8.dp, vertical = 4.dp)
        ) {
            Text(
                text = "Formula: ${structure.formula}",
                fontSize = 11.5.sp,
                fontWeight = FontWeight.SemiBold,
                color = PrimaryBlue
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Daily Examples
        structure.examples.forEachIndexed { idx, ex ->
            Column(
                modifier = Modifier.fillMaxWidth().padding(vertical = 3.dp)
            ) {
                Row(verticalAlignment = Alignment.Top) {
                    Text(
                        text = "Ex ${idx + 1}: ",
                        fontSize = 11.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF15803D)
                    )
                    Column {
                        Text(
                            text = ex.english,
                            fontSize = 12.5.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = TextPrimary
                        )
                        Text(
                            text = if (isOdia) OdiaTranslations.getTranslation(ex.english, ex.hindi) else ex.hindi,
                            fontSize = 11.5.sp,
                            color = TextMuted
                        )
                        if (!ex.note.isNullOrBlank()) {
                            Text(
                                text = "Note: ${ex.note}",
                                fontSize = 10.5.sp,
                                color = AccentAmber,
                                lineHeight = 13.sp
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun TensesSummaryChartCard(
    isHinglish: Boolean,
    summaryRows: List<TenseSummaryRow>
) {
    Card(
        modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp).testTag("tenses_12_summary_chart_card"),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        border = BorderStroke(1.5.dp, PrimaryBlueLight.copy(alpha = 0.4f))
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier.size(34.dp).clip(CircleShape).background(PrimaryContainer),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.TableChart,
                            contentDescription = null,
                            tint = PrimaryBlue,
                            modifier = Modifier.size(18.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(10.dp))

                    Column {
                        Text(
                            text = if (isHinglish) "12 Tenses Master Chart" else if (isOdia) OdiaTranslations.getBilingualOdia("12 Tenses Summary Chart", "12 Tenses Master Chart") else "12 Tenses Summary Chart",
                            fontSize = 16.5.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        )
                        Text(
                            text = if (isHinglish) "Ek nazaron mein sabhi 12 tenses" else if (isOdia) OdiaTranslations.getBilingualOdia("All 12 tenses at a single glance", "Ek nazaron mein sabhi 12 tenses") else "All 12 tenses at a single glance",
                            fontSize = 12.sp,
                            color = TextMuted
                        )
                    }
                }

                Box(
                    modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(Color(0xFFDCFCE7)).padding(horizontal = 8.dp, vertical = 3.dp)
                ) {
                    Text(
                        text = "12 Rows",
                        color = Color(0xFF15803D),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))
            HorizontalDivider(color = Color(0xFFE2E8F0))
            Spacer(modifier = Modifier.height(10.dp))

            // Rows
            summaryRows.forEachIndexed { index, row ->
                val timeColor = when (row.time) {
                    "Present" -> Color(0xFF2563EB)
                    "Past" -> Color(0xFFD97706)
                    else -> Color(0xFF059669)
                }

                Column(
                    modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).background(if (index % 2 == 0) Color(0xFFF8FAFC) else Color.White).border(0.8.dp, Color(0xFFE2E8F0), RoundedCornerShape(10.dp)).padding(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "#${row.number}",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = timeColor
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = if (isHinglish) row.nameHi else if (isOdia) OdiaTranslations.getBilingualOdia(row.nameEn, row.nameHi) else row.nameEn,
                                fontSize = 13.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = TextPrimary
                            )
                        }

                        Box(
                            modifier = Modifier.clip(RoundedCornerShape(4.dp)).background(timeColor.copy(alpha = 0.12f)).padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = row.time,
                                color = timeColor,
                                fontSize = 10.5.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Helping Verb:",
                                fontSize = 10.5.sp,
                                color = TextMuted
                            )
                            Text(
                                text = row.helpingVerb,
                                fontSize = 11.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = PrimaryBlue
                            )
                        }

                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Verb Form:",
                                fontSize = 10.5.sp,
                                color = TextMuted
                            )
                            Text(
                                text = row.verbForm,
                                fontSize = 11.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF0F766E)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    // Golden Example
                    Box(
                        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(6.dp)).background(Color(0xFFF1F5F9)).padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Column {
                            Text(
                                text = "Ex: ${row.exampleEn}",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = TextPrimary
                            )
                            Text(
                                text = if (isHinglish) row.exampleHi else if (isOdia) OdiaTranslations.getTranslation(row.exampleEn, row.exampleHi) else "",
                                fontSize = 11.sp,
                                color = TextMuted
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}

// ---------------------------------------------------------------------
// PART B: EXAMPLES SCREEN (Main Tabs: Present/Past/Future; Sub-Tabs: 4 Forms)
// ---------------------------------------------------------------------
@Composable
fun TensesPartBExamples(
    isHinglish: Boolean,
    modifier: Modifier = Modifier
) {
    var selectedTime by remember { mutableStateOf("Present") }
    var selectedForm by remember { mutableStateOf("Simple") }

    val currentTenseExamples = remember(selectedTime, selectedForm) {
        TensesExamplesRepository.getExamples(selectedTime, selectedForm)
    }

    Column(
        modifier = modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 16.dp, vertical = 14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Main Time Category Tabs: Present, Past, Future
        TabRow(
            selectedTabIndex = when (selectedTime) {
                "Present" -> 0
                "Past" -> 1
                "Future" -> 2
                else -> 0
            },
            containerColor = Color(0xFFF1F5F9),
            contentColor = PrimaryBlue,
            modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp).clip(RoundedCornerShape(12.dp)).border(1.dp, Color(0xFFCBD5E1), RoundedCornerShape(12.dp)),
            indicator = { tabPositions ->
                val tabIdx = when (selectedTime) {
                    "Present" -> 0
                    "Past" -> 1
                    "Future" -> 2
                    else -> 0
                }
                if (tabIdx < tabPositions.size) {
                    TabRowDefaults.SecondaryIndicator(
                        modifier = Modifier.tabIndicatorOffset(tabPositions[tabIdx]),
                        color = PrimaryBlue,
                        height = 3.dp
                    )
                }
            }
        ) {
            Tab(
                selected = selectedTime == "Present",
                onClick = { selectedTime = "Present" },
                text = {
                    Text(
                        text = if (isHinglish) "Present (vartman)" else if (isOdia) OdiaTranslations.getBilingualOdia("Present", "Present (vartman)") else "Present",
                        fontWeight = if (selectedTime == "Present") FontWeight.Bold else FontWeight.Medium,
                        fontSize = 13.sp,
                        color = if (selectedTime == "Present") PrimaryBlue else TextMuted
                    )
                },
                modifier = Modifier.testTag("tenses_time_tab_present")
            )
            Tab(
                selected = selectedTime == "Past",
                onClick = { selectedTime = "Past" },
                text = {
                    Text(
                        text = if (isHinglish) "Past (bhootkal)" else if (isOdia) OdiaTranslations.getBilingualOdia("Past", "Past (bhootkal)") else "Past",
                        fontWeight = if (selectedTime == "Past") FontWeight.Bold else FontWeight.Medium,
                        fontSize = 13.sp,
                        color = if (selectedTime == "Past") PrimaryBlue else TextMuted
                    )
                },
                modifier = Modifier.testTag("tenses_time_tab_past")
            )
            Tab(
                selected = selectedTime == "Future",
                onClick = { selectedTime = "Future" },
                text = {
                    Text(
                        text = if (isHinglish) "Future (bhvishykal)" else if (isOdia) OdiaTranslations.getBilingualOdia("Future", "Future (bhvishykal)") else "Future",
                        fontWeight = if (selectedTime == "Future") FontWeight.Bold else FontWeight.Medium,
                        fontSize = 13.sp,
                        color = if (selectedTime == "Future") PrimaryBlue else TextMuted
                    )
                },
                modifier = Modifier.testTag("tenses_time_tab_future")
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Sub-Tabs for 4 Tense Forms: Simple, Continuous, Perfect, Perfect Continuous
        Row(
            modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp).horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FilterChipItem(
                label = if (isHinglish) "1. Simple (samany)" else if (isOdia) OdiaTranslations.getBilingualOdia("Simple (Indefinite)", "1. Simple (samany)") else "Simple (Indefinite)",
                isSelected = selectedForm == "Simple",
                onClick = { selectedForm = "Simple" }
            )
            FilterChipItem(
                label = if (isHinglish) "2. Continuous (apoorn)" else if (isOdia) OdiaTranslations.getBilingualOdia("Continuous", "2. Continuous (apoorn)") else "Continuous",
                isSelected = selectedForm == "Continuous",
                onClick = { selectedForm = "Continuous" }
            )
            FilterChipItem(
                label = if (isHinglish) "3. Perfect (poorn)" else if (isOdia) OdiaTranslations.getBilingualOdia("Perfect", "3. Perfect (poorn)") else "Perfect",
                isSelected = selectedForm == "Perfect",
                onClick = { selectedForm = "Perfect" }
            )
            FilterChipItem(
                label = if (isHinglish) "4. Perf. Cont. (poornapoorn)" else if (isOdia) OdiaTranslations.getBilingualOdia("Perfect Continuous", "4. Perf. Cont. (poornapoorn)") else "Perfect Continuous",
                isSelected = selectedForm == "Perfect Continuous",
                onClick = { selectedForm = "Perfect Continuous" }
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (currentTenseExamples!= null) {
            // Tense Title & Overview Card
            Card(
                modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp).testTag("tense_examples_header_card"),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                border = BorderStroke(1.dp, PrimaryBlueLight.copy(alpha = 0.25f))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier.clip(RoundedCornerShape(8.dp)).background(PrimaryContainer).padding(horizontal = 10.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = "${currentTenseExamples.timeCategory.uppercase()} • ${currentTenseExamples.formCategory.uppercase()}",
                                color = PrimaryBlue,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Box(
                            modifier = Modifier.clip(RoundedCornerShape(8.dp)).background(Color(0xFFDCFCE7)).padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = "4 Sentence Forms",
                                color = Color(0xFF15803D),
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = currentTenseExamples.titleEn,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                    if (isHinglish) {
                        Text(
                            text = currentTenseExamples.titleHi,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Medium,
                            color = PrimaryBlue
                        )
                    } else if (isOdia) {
                        Text(
                            text = OdiaTranslations.getBilingualOdia(currentTenseExamples.titleEn, currentTenseExamples.titleHi),
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Medium,
                            color = PrimaryBlue
                        )
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = if (isHinglish) currentTenseExamples.quickDescriptionHi else if (isOdia) OdiaTranslations.getBilingualOdia(currentTenseExamples.quickDescriptionEn, currentTenseExamples.quickDescriptionHi) else currentTenseExamples.quickDescriptionEn,
                        fontSize = 12.5.sp,
                        color = TextSecondary,
                        lineHeight = 18.sp
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    // Keyword / Time Markers FlowRow
                    Text(
                        text = if (isHinglish) "Common Time Clues & Keywords:" else if (isOdia) OdiaTranslations.getBilingualOdia("Common Keywords & Time Markers:", "Common Time Clues & Keywords:") else "Common Keywords & Time Markers:",
                        fontSize = 11.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextMuted
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    OptInLayoutFlowRow(keywords = currentTenseExamples.keywordTips)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // 1. Affirmative (+) Examples
            SentenceFormExampleCard(
                formSet = currentTenseExamples.affirmativeSet,
                badgeLabel = "+ Positive",
                isHinglish = isHinglish
            )

            Spacer(modifier = Modifier.height(14.dp))

            // 2. Negative (-) Examples
            SentenceFormExampleCard(
                formSet = currentTenseExamples.negativeSet,
                badgeLabel = "- Negative",
                isHinglish = isHinglish
            )

            Spacer(modifier = Modifier.height(14.dp))

            // 3. Interrogative (?) Examples
            SentenceFormExampleCard(
                formSet = currentTenseExamples.interrogativeSet,
                badgeLabel = "? Yes/No",
                isHinglish = isHinglish
            )

            Spacer(modifier = Modifier.height(14.dp))

            // 4. WH-Question (Wh-?) Examples
            SentenceFormExampleCard(
                formSet = currentTenseExamples.whQuestionSet,
                badgeLabel = "Wh-? Question",
                isHinglish = isHinglish
            )
        }

        Spacer(modifier = Modifier.height(36.dp))
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun OptInLayoutFlowRow(keywords: List<String>) {
    FlowRow(
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        keywords.forEach { kw ->
            Box(
                modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(Color(0xFFF1F5F9)).border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(6.dp)).padding(horizontal = 8.dp, vertical = 3.dp)
            ) {
                Text(
                    text = kw,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF334155)
                )
            }
        }
    }
}

@Composable
private fun SentenceFormExampleCard(
    formSet: FormExampleSet,
    badgeLabel: String,
    isHinglish: Boolean
) {
    val accentColor = Color(formSet.colorHex)

    Card(
        modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        border = BorderStroke(1.dp, accentColor.copy(alpha = 0.25f))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Header Row: Form title and Formula pill
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier.size(10.dp).clip(CircleShape).background(accentColor)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Column {
                        Text(
                            text = formSet.formNameEn,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        )
                        if (isHinglish) {
                            Text(
                                text = formSet.formNameHi,
                                fontSize = 11.5.sp,
                                color = TextMuted
                            )
                        } else if (isOdia) {
                            Text(
                                text = OdiaTranslations.getBilingualOdia(formSet.formNameEn, formSet.formNameHi),
                                fontSize = 11.5.sp,
                                color = TextMuted
                            )
                        }
                    }
                }

                Box(
                    modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(accentColor.copy(alpha = 0.12f)).padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = badgeLabel,
                        fontSize = 10.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = accentColor
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Formula Box
            Box(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(Color(0xFFF8FAFC)).border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(8.dp)).padding(horizontal = 10.dp, vertical = 6.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "Formula: ",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryBlue
                    )
                    Text(
                        text = formSet.formula,
                        fontSize = 11.5.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = TextPrimary
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Examples List
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                formSet.examples.forEachIndexed { idx, item ->
                    Row(
                        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(Color(0xFFFAFAFA)).border(1.dp, Color(0xFFF1F5F9), RoundedCornerShape(8.dp)).padding(10.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Box(
                            modifier = Modifier.size(22.dp).clip(CircleShape).background(accentColor.copy(alpha = 0.15f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "${idx + 1}",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = accentColor
                            )
                        }

                        Spacer(modifier = Modifier.width(10.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            item.context?.let { ctx ->
                                Text(
                                    text = ctx,
                                    fontSize = 10.5.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = TextMuted
                                )
                                Spacer(modifier = Modifier.height(1.dp))
                            }
                            Text(
                                text = item.english,
                                fontSize = 13.5.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = TextPrimary,
                                lineHeight = 19.sp
                            )
                            if (isHinglish) {
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = if (isOdia) OdiaTranslations.getTranslation(item.english, item.hindi) else item.hindi,
                                    fontSize = 12.sp,
                                    color = TextSecondary,
                                    lineHeight = 17.sp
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
// PART C: PRACTICE SCREEN (10 Random Questions, Instant Feedback, Result & Review)
// ---------------------------------------------------------------------
@Composable
fun TensesPartCPractice(
    isHinglish: Boolean,
    modifier: Modifier = Modifier
) {
    var selectedFilter by remember { mutableStateOf("present_simple") }
    var questions by remember(selectedFilter) {
        mutableStateOf(TensesPracticeRepository.getRandomPracticeSet(10, selectedFilter))
    }
    var currentIndex by remember { mutableIntStateOf(0) }
    var selectedOptionIndex by remember { mutableStateOf<Int?>(null) }
    var hasAnsweredCurrent by remember { mutableStateOf(false) }
    var correctAnswersCount by remember { mutableIntStateOf(0) }
    var wrongAnswersCount by remember { mutableIntStateOf(0) }
    var isQuizCompleted by remember { mutableStateOf(false) }
    var isReviewMode by remember { mutableStateOf(false) }

    val userAnswers = remember { mutableStateMapOf<Int, Int>() }

    fun resetQuiz() {
        questions = TensesPracticeRepository.getRandomPracticeSet(10, selectedFilter)
        currentIndex = 0
        selectedOptionIndex = null
        hasAnsweredCurrent = false
        correctAnswersCount = 0
        wrongAnswersCount = 0
        isQuizCompleted = false
        isReviewMode = false
        userAnswers.clear()
    }

    val scrollState = rememberScrollState()

    Column(
        modifier = modifier.fillMaxSize().verticalScroll(scrollState).padding(horizontal = 16.dp, vertical = 14.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Filter Chips Row (Defaults to Present Simple)
        Row(
            modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp).horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FilterChipItem(
                label = if (isHinglish) "Present Simple (samany)" else if (isOdia) OdiaTranslations.getBilingualOdia("Present Simple", "Present Simple (samany)") else "Present Simple",
                isSelected = selectedFilter == "present_simple",
                onClick = {
                    selectedFilter = "present_simple"
                    resetQuiz()
                }
            )
            FilterChipItem(
                label = if (isHinglish) "Present Continuous" else if (isOdia) OdiaTranslations.getBilingualOdia("Present Continuous", "Present Continuous") else "Present Continuous",
                isSelected = selectedFilter == "present_continuous",
                onClick = {
                    selectedFilter = "present_continuous"
                    resetQuiz()
                }
            )
            FilterChipItem(
                label = if (isHinglish) "Present Perfect" else if (isOdia) OdiaTranslations.getBilingualOdia("Present Perfect", "Present Perfect") else "Present Perfect",
                isSelected = selectedFilter == "present_perfect",
                onClick = {
                    selectedFilter = "present_perfect"
                    resetQuiz()
                }
            )
            FilterChipItem(
                label = if (isHinglish) "Present Perf. Cont." else if (isOdia) OdiaTranslations.getBilingualOdia("Present Perf. Cont.", "Present Perf. Cont.") else "Present Perf. Cont.",
                isSelected = selectedFilter == "present_perfect_continuous",
                onClick = {
                    selectedFilter = "present_perfect_continuous"
                    resetQuiz()
                }
            )
            FilterChipItem(
                label = if (isHinglish) "Past Simple (bhootkal)" else if (isOdia) OdiaTranslations.getBilingualOdia("Past Simple", "Past Simple (bhootkal)") else "Past Simple",
                isSelected = selectedFilter == "past_simple",
                onClick = {
                    selectedFilter = "past_simple"
                    resetQuiz()
                }
            )
            FilterChipItem(
                label = if (isHinglish) "Past Continuous" else if (isOdia) OdiaTranslations.getBilingualOdia("Past Continuous", "Past Continuous") else "Past Continuous",
                isSelected = selectedFilter == "past_continuous",
                onClick = {
                    selectedFilter = "past_continuous"
                    resetQuiz()
                }
            )
            FilterChipItem(
                label = if (isHinglish) "Past Perfect" else if (isOdia) OdiaTranslations.getBilingualOdia("Past Perfect", "Past Perfect") else "Past Perfect",
                isSelected = selectedFilter == "past_perfect",
                onClick = {
                    selectedFilter = "past_perfect"
                    resetQuiz()
                }
            )
            FilterChipItem(
                label = if (isHinglish) "Future Simple (bhvishykal)" else if (isOdia) OdiaTranslations.getBilingualOdia("Future Simple", "Future Simple (bhvishykal)") else "Future Simple",
                isSelected = selectedFilter == "future_simple",
                onClick = {
                    selectedFilter = "future_simple"
                    resetQuiz()
                }
            )
            FilterChipItem(
                label = if (isHinglish) "Future Continuous" else if (isOdia) OdiaTranslations.getBilingualOdia("Future Continuous", "Future Continuous") else "Future Continuous",
                isSelected = selectedFilter == "future_continuous",
                onClick = {
                    selectedFilter = "future_continuous"
                    resetQuiz()
                }
            )
            FilterChipItem(
                label = if (isHinglish) "Sabhi (All 12 Tenses)" else if (isOdia) OdiaTranslations.getBilingualOdia("All 12 Tenses", "Sabhi (All 12 Tenses)") else "All 12 Tenses",
                isSelected = selectedFilter == "ALL",
                onClick = {
                    selectedFilter = "ALL"
                    resetQuiz()
                }
            )
        }

        if (isReviewMode) {
            // Review Mistakes Mode
            TensesReviewMistakesView(
                questions = questions,
                userAnswers = userAnswers,
                isHinglish = isHinglish,
                onBackToResults = { isReviewMode = false },
                onTryAgain = { resetQuiz() }
            )
        } else if (isQuizCompleted) {
            // Final Score Card
            TensesQuizResultCard(
                totalQuestions = questions.size,
                correctCount = correctAnswersCount,
                wrongCount = wrongAnswersCount,
                isHinglish = isHinglish,
                onTryAgain = { resetQuiz() },
                onReviewMistakes = { isReviewMode = true }
            )
        } else {
            val currentQuestion = questions.getOrNull(currentIndex)
            if (currentQuestion!= null) {
                // Header & Progress
                Row(
                    modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp),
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
                            modifier = Modifier.clip(RoundedCornerShape(4.dp)).background(Color(0xFFEDE9FE)).padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = if (isHinglish) currentQuestion.type.labelHi else if (isOdia) OdiaTranslations.getBilingualOdia(currentQuestion.type.labelEn, currentQuestion.type.labelHi) else currentQuestion.type.labelEn,
                                fontSize = 10.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF7C3AED)
                            )
                        }

                        Box(
                            modifier = Modifier.clip(RoundedCornerShape(4.dp)).background(Color(0xFFE0F2FE)).padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = currentQuestion.tenseName,
                                fontSize = 10.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF0284C7)
                            )
                        }
                    }
                }

                LinearProgressIndicator(
                    progress = { (currentIndex + 1).toFloat() / questions.size.toFloat() },
                    modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp).height(6.dp).clip(RoundedCornerShape(3.dp)),
                    color = PrimaryBlue,
                    trackColor = Color(0xFFE2E8F0),
                    strokeCap = StrokeCap.Round
                )

                // Question Prompt Card
                Card(
                    modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, Color(0xFFCBD5E1)),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        currentQuestion.contextSentence?.let { ctx ->
                            Text(
                                text = ctx,
                                fontSize = 12.sp,
                                color = TextMuted,
                                fontWeight = FontWeight.Medium
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                        }

                        Text(
                            text = currentQuestion.promptEn,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary,
                            lineHeight = 21.sp
                        )

                        if (isHinglish && currentQuestion.promptHi.isNotBlank()) {
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = currentQuestion.promptHi,
                                fontSize = 12.5.sp,
                                color = TextSecondary,
                                lineHeight = 18.sp
                            )
                        } else if (isOdia && (currentQuestion.promptEn.isNotBlank() || currentQuestion.promptHi.isNotBlank())) {
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = OdiaTranslations.getBilingualOdia(currentQuestion.promptEn, currentQuestion.promptHi),
                                fontSize = 12.5.sp,
                                color = TextSecondary,
                                lineHeight = 18.sp
                            )
                        }
                    }
                }

                // Options List
                Column(
                    modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    currentQuestion.options.forEachIndexed { optIndex, optionText ->
                        val isSelected = selectedOptionIndex == optIndex
                        val isCorrectOption = optIndex == currentQuestion.correctIndex

                        val containerColor by animateColorAsState(
                            targetValue = when {!hasAnsweredCurrent -> if (isSelected) PrimaryContainer else MaterialTheme.colorScheme.surface
                                isCorrectOption -> SuccessContainer
                                isSelected -> ErrorContainer
                                else -> MaterialTheme.colorScheme.surface
                            },
                            label = "tense_practice_opt_bg"
                        )

                        val borderColor = when {!hasAnsweredCurrent -> if (isSelected) PrimaryBlue else Color(0xFFCBD5E1)
                            isCorrectOption -> SuccessGreen
                            isSelected -> ErrorRed
                            else -> Color(0xFFE2E8F0)
                        }

                        Card(
                            modifier = Modifier.fillMaxWidth().clickable(enabled =!hasAnsweredCurrent) {
                                    selectedOptionIndex = optIndex
                                    hasAnsweredCurrent = true
                                    userAnswers[currentIndex] = optIndex
                                    if (optIndex == currentQuestion.correctIndex) {
                                        correctAnswersCount++
                                    } else {
                                        wrongAnswersCount++
                                    }
                                }.testTag("tenses_practice_opt_$optIndex"),
                            shape = RoundedCornerShape(10.dp),
                            colors = CardDefaults.cardColors(containerColor = containerColor),
                            border = BorderStroke(1.dp, borderColor)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth().padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = optionText,
                                    fontSize = 14.sp,
                                    fontWeight = if (isSelected || (hasAnsweredCurrent && isCorrectOption)) FontWeight.Bold else FontWeight.Normal,
                                    color = when {
                                        hasAnsweredCurrent && isCorrectOption -> SuccessGreen
                                        hasAnsweredCurrent && isSelected -> ErrorRed
                                        isSelected -> PrimaryBlue
                                        else -> TextPrimary
                                    },
                                    modifier = Modifier.weight(1f)
                                )

                                if (hasAnsweredCurrent) {
                                    if (isCorrectOption) {
                                        Icon(
                                            imageVector = Icons.Default.CheckCircle,
                                            contentDescription = "Correct",
                                            tint = SuccessGreen,
                                            modifier = Modifier.size(22.dp)
                                        )
                                    } else if (isSelected) {
                                        Icon(
                                            imageVector = Icons.Default.Close,
                                            contentDescription = "Incorrect",
                                            tint = ErrorRed,
                                            modifier = Modifier.size(22.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // Instant Feedback Banner
                if (hasAnsweredCurrent) {
                    val wasCorrect = selectedOptionIndex == currentQuestion.correctIndex
                    Box(
                        modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp).clip(RoundedCornerShape(10.dp)).background(if (wasCorrect) SuccessContainer else ErrorContainer).border(1.dp, if (wasCorrect) SuccessGreen else ErrorRed, RoundedCornerShape(10.dp)).padding(12.dp)
                    ) {
                        Column {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = if (wasCorrect) Icons.Default.Check else Icons.Default.Close,
                                    contentDescription = null,
                                    tint = if (wasCorrect) SuccessGreen else ErrorRed,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = if (wasCorrect) {
                                        if (isHinglish) "Sahi Javab! (Correct)" else if (isOdia) OdiaTranslations.getBilingualOdia("Correct!", "Sahi Javab! (Correct)") else "Correct!"
                                    } else {
                                        if (isHinglish) "Galat Javab (Incorrect)" else if (isOdia) OdiaTranslations.getBilingualOdia("Incorrect", "Galat Javab (Incorrect)") else "Incorrect"
                                    },
                                    fontSize = 13.5.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (wasCorrect) SuccessGreen else ErrorRed
                                )
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = if (isHinglish) currentQuestion.explanationHi else if (isOdia) OdiaTranslations.getBilingualOdia(currentQuestion.explanationEn, currentQuestion.explanationHi) else currentQuestion.explanationEn,
                                fontSize = 12.5.sp,
                                color = TextPrimary,
                                lineHeight = 17.5.sp
                            )
                        }
                    }

                    // Next Button
                    Button(
                        onClick = {
                            if (currentIndex + 1 < questions.size) {
                                currentIndex++
                                selectedOptionIndex = null
                                hasAnsweredCurrent = false
                            } else {
                                isQuizCompleted = true
                            }
                        },
                        modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp).heightIn(min = 48.dp).testTag("tenses_practice_next_button"),
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue)
                    ) {
                        Text(
                            text = if (currentIndex + 1 < questions.size) {
                                if (isHinglish) "Agla Prashna (Next)" else if (isOdia) OdiaTranslations.getBilingualOdia("Next Question", "Agla Prashna (Next)") else "Next Question"
                            } else {
                                if (isHinglish) "Score Dekhein (View Result)" else if (isOdia) OdiaTranslations.getBilingualOdia("View Final Score", "Score Dekhein (View Result)") else "View Final Score"
                            },
                            fontSize = 14.5.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(30.dp))
    }
}

@Composable
private fun TensesQuizResultCard(
    totalQuestions: Int,
    correctCount: Int,
    wrongCount: Int,
    isHinglish: Boolean,
    onTryAgain: () -> Unit,
    onReviewMistakes: () -> Unit
) {
    val percentage = if (totalQuestions > 0) (correctCount * 100) / totalQuestions else 0
    val isExcellent = percentage >= 80

    Card(
        modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp).testTag("tenses_quiz_result_card"),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.5.dp, if (isExcellent) PrimaryBlue else Color(0xFFCBD5E1)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Box(
                modifier = Modifier.size(60.dp).clip(CircleShape).background(if (isExcellent) Color(0xFFFEF3C7) else Color(0xFFE0F2FE)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = if (isExcellent) Icons.Default.EmojiEvents else Icons.Default.Stars,
                    contentDescription = "Trophy",
                    tint = if (isExcellent) Color(0xFFD97706) else PrimaryBlue,
                    modifier = Modifier.size(34.dp)
                )
            }

            Text(
                text = if (isHinglish) "Practice Poori Hui!" else if (isOdia) OdiaTranslations.getBilingualOdia("Practice Session Completed!", "Practice Poori Hui!") else "Practice Session Completed!",
                fontSize = 19.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )

            // Score Display
            Text(
                text = "$correctCount / $totalQuestions ($percentage%)",
                fontSize = 26.sp,
                fontWeight = FontWeight.ExtraBold,
                color = if (isExcellent) SuccessGreen else PrimaryBlue
            )

            Text(
                text = when {
                    percentage >= 90 -> if (isHinglish) "Shandar! Aapne Tenses par poori pakad bana li hai." else if (isOdia) OdiaTranslations.getBilingualOdia("Outstanding! You have exceptional mastery over English tenses.", "Shandar! Aapne Tenses par poori pakad bana li hai.") else "Outstanding! You have exceptional mastery over English tenses."
                    percentage >= 70 -> if (isHinglish) "Bahut badhiya! Tenses ke niyam aapko achhe se samajh aa gaye hain." else if (isOdia) OdiaTranslations.getBilingualOdia("Great Job! You have a strong, solid grasp of tenses.", "Bahut badhiya! Tenses ke niyam aapko achhe se samajh aa gaye hain.") else "Great Job! You have a strong, solid grasp of tenses."
                    percentage >= 50 -> if (isHinglish) "Achhi koshish! Niyamon ka abhyas jaari rakhein aur full accuracy paayein." else if (isOdia) OdiaTranslations.getBilingualOdia("Good Effort! Keep practicing to strengthen your accuracy.", "Achhi koshish! Niyamon ka abhyas jaari rakhein aur full accuracy paayein.") else "Good Effort! Keep practicing to strengthen your accuracy."
                    else -> if (isHinglish) "Koshish jaari rakhein! Notes dobara padhein aur fresh quiz try karein." else if (isOdia) OdiaTranslations.getBilingualOdia("Keep Learning! Review the Notes section and try the quiz again.", "Koshish jaari rakhein! Notes dobara padhein aur fresh quiz try karein.") else "Keep Learning! Review the Notes section and try the quiz again."
                },
                fontSize = 13.sp,
                color = TextSecondary,
                textAlign = TextAlign.Center,
                lineHeight = 18.sp
            )

            HorizontalDivider(color = Color(0xFFE2E8F0))

            // Score breakdown row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                TensesScoreStatItem(
                    label = if (isHinglish) "Kul Sawal" else if (isOdia) OdiaTranslations.getBilingualOdia("Total Qs", "Kul Sawal") else "Total Qs",
                    value = "$totalQuestions",
                    color = TextPrimary
                )
                TensesScoreStatItem(
                    label = if (isHinglish) "Sahi" else if (isOdia) OdiaTranslations.getBilingualOdia("Correct", "Sahi") else "Correct",
                    value = "$correctCount",
                    color = SuccessGreen
                )
                TensesScoreStatItem(
                    label = if (isHinglish) "Galat" else if (isOdia) OdiaTranslations.getBilingualOdia("Wrong", "Galat") else "Wrong",
                    value = "$wrongCount",
                    color = ErrorRed
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            // Try Again Button
            Button(
                onClick = onTryAgain,
                modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp).testTag("tenses_try_again_button"),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue)
            ) {
                Icon(
                    imageVector = Icons.Default.Refresh,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = if (isHinglish) "Naye Sawal Try Karein (Fresh Quiz)" else if (isOdia) OdiaTranslations.getBilingualOdia("Try Again (Fresh 10 Qs)", "Naye Sawal Try Karein (Fresh Quiz)") else "Try Again (Fresh 10 Qs)",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }

            // Review Mistakes Button
            OutlinedButton(
                onClick = onReviewMistakes,
                modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp).testTag("tenses_review_mistakes_button"),
                shape = RoundedCornerShape(10.dp),
                border = BorderStroke(1.dp, PrimaryBlue)
            ) {
                Icon(
                    imageVector = Icons.Default.Visibility,
                    contentDescription = null,
                    tint = PrimaryBlue,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = if (isHinglish) "Sawal aur Javab Check Karein (Review)" else if (isOdia) OdiaTranslations.getBilingualOdia("Review Questions & Mistakes", "Sawal aur Javab Check Karein (Review)") else "Review Questions & Mistakes",
                    fontSize = 13.5.sp,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryBlue
                )
            }
        }
    }
}

@Composable
private fun TensesReviewMistakesView(
    questions: List<TensePracticeQuestion>,
    userAnswers: Map<Int, Int>,
    isHinglish: Boolean,
    onBackToResults: () -> Unit,
    onTryAgain: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = if (isHinglish) "Review Questions & Answers" else if (isOdia) OdiaTranslations.getBilingualOdia("Review Questions & Explanations", "Review Questions & Answers") else "Review Questions & Explanations",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )

            OutlinedButton(
                onClick = onBackToResults,
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.heightIn(min = 36.dp)
            ) {
                Text(
                    text = if (isHinglish) "Score Card" else if (isOdia) OdiaTranslations.getBilingualOdia("Back to Score", "Score Card") else "Back to Score",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }

        questions.forEachIndexed { idx, q ->
            val userAns = userAnswers[idx]
            val wasCorrect = userAns == q.correctIndex

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, if (wasCorrect) SuccessGreen.copy(alpha = 0.5f) else ErrorRed.copy(alpha = 0.5f)),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    // Status Badge row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Question ${idx + 1} • ${q.tenseName}",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = PrimaryBlue
                        )

                        Box(
                            modifier = Modifier.clip(RoundedCornerShape(4.dp)).background(if (wasCorrect) SuccessContainer else ErrorContainer).padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = if (wasCorrect) "Correct" else "Incorrect",
                                fontSize = 10.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (wasCorrect) SuccessGreen else ErrorRed
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = q.promptEn,
                        fontSize = 13.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    // User selected
                    if (userAns!= null && userAns in q.options.indices) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "Your Answer: ",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Medium,
                                color = TextMuted
                            )
                            Text(
                                text = q.options[userAns],
                                fontSize = 12.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (wasCorrect) SuccessGreen else ErrorRed
                            )
                        }
                    }

                    // Correct answer
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "Correct Answer: ",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium,
                            color = TextMuted
                        )
                        Text(
                            text = q.options[q.correctIndex],
                            fontSize = 12.5.sp,
                            fontWeight = FontWeight.Bold,
                            color = SuccessGreen
                        )
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    // Explanation
                    Box(
                        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(6.dp)).background(Color(0xFFF8FAFC)).padding(8.dp)
                    ) {
                        Text(
                            text = if (isHinglish) q.explanationHi else if (isOdia) OdiaTranslations.getBilingualOdia(q.explanationEn, q.explanationHi) else q.explanationEn,
                            fontSize = 11.5.sp,
                            color = TextSecondary,
                            lineHeight = 16.sp
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = onTryAgain,
            modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp),
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue)
        ) {
            Icon(
                imageVector = Icons.Default.Refresh,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = if (isHinglish) "Naye Sawal Try Karein" else if (isOdia) OdiaTranslations.getBilingualOdia("Try Fresh 10 Questions", "Naye Sawal Try Karein") else "Try Fresh 10 Questions",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }
    }
}

@Composable
private fun TensesScoreStatItem(
    label: String,
    value: String,
    color: Color
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = value,
            fontSize = 17.sp,
            fontWeight = FontWeight.Bold,
            color = color
        )
        Text(
            text = label,
            fontSize = 11.sp,
            color = TextMuted
        )
    }
}

