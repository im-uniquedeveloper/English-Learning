package com.example.englishapp.ui.screens

import com.example.englishapp.data.isOdia
import com.example.englishapp.data.OdiaTranslations
import com.example.englishapp.ui.components.AudioSpeakerButton

import androidx.activity.compose.BackHandler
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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Block
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CompareArrows
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.Filter1
import androidx.compose.material.icons.filled.Hearing
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.TableChart
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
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
import com.example.englishapp.data.ArticleComparison
import com.example.englishapp.data.ArticleMistake
import com.example.englishapp.data.ArticleRuleExample
import com.example.englishapp.data.ArticleSectionItem
import com.example.englishapp.data.ArticlesData
import com.example.englishapp.data.LanguageMode
import com.example.englishapp.data.SoundRuleCase
import com.example.englishapp.ui.components.LanguageToggle
import com.example.englishapp.ui.theme.PrimaryBlue
import com.example.englishapp.ui.theme.PrimaryBlueLight
import com.example.englishapp.ui.theme.PrimaryContainer
import com.example.englishapp.ui.theme.TextMuted
import com.example.englishapp.ui.theme.TextPrimary
import com.example.englishapp.ui.theme.TextSecondary

enum class ArticlesTab {
    PART_A,
    PART_B,
    PART_C
}

enum class ArticlePartASubFilter {
    ALL,
    SEC_1_A_AN,
    SEC_2_THE,
    SEC_3_NO_ARTICLE,
    SEC_4_COMPARISONS,
    SEC_5_MISTAKES
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ArticlesScreen(
    currentLanguageMode: LanguageMode,
    onLanguageToggle: (LanguageMode) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isHinglish = currentLanguageMode == LanguageMode.HINGLISH
    val isOdia = currentLanguageMode == LanguageMode.ODIA
    var currentTab by remember { mutableStateOf(ArticlesTab.PART_A) }
    var selectedSubFilter by remember { mutableStateOf(ArticlePartASubFilter.ALL) }

    // Intercept system back press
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
                            text = if (isHinglish) "Articles (A, An, The)" else if (isOdia) OdiaTranslations.getBilingualOdia("Articles (A, An, The)", "Articles (A, An, The)") else "Articles (A, An, The)",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        )
                        Text(
                            text = if (isHinglish) "Topic 04 • upapad evam svabhavik bolchal" else if (isOdia) OdiaTranslations.getBilingualOdia("Core Grammar • Topic 04", "Topic 04 • upapad evam svabhavik bolchal") else "Core Grammar • Topic 04",
                            fontSize = 12.sp,
                            color = TextMuted
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("articles_back_button")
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
                        onModeSelected = onLanguageToggle,
                        modifier = Modifier.padding(end = 12.dp)
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )

            // Part Tabs (Part A, Part B, Part C)
            ScrollableTabRow(
                selectedTabIndex = currentTab.ordinal,
                edgePadding = 16.dp,
                containerColor = MaterialTheme.colorScheme.surface,
                contentColor = PrimaryBlue,
                indicator = { tabPositions ->
                    TabRowDefaults.SecondaryIndicator(
                        Modifier.tabIndicatorOffset(tabPositions[currentTab.ordinal]),
                        color = PrimaryBlue,
                        height = 3.dp
                    )
                }
            ) {
                Tab(
                    selected = currentTab == ArticlesTab.PART_A,
                    onClick = { currentTab = ArticlesTab.PART_A },
                    text = {
                        Text(
                            text = if (isHinglish) "Part A: aadhar & niyam" else if (isOdia) OdiaTranslations.getBilingualOdia("Part A: Essentials", "Part A: aadhar & niyam") else "Part A: Essentials",
                            fontWeight = if (currentTab == ArticlesTab.PART_A) FontWeight.Bold else FontWeight.Medium,
                            fontSize = 13.sp
                        )
                    },
                    modifier = Modifier.testTag("tab_articles_part_a")
                )

                Tab(
                    selected = currentTab == ArticlesTab.PART_B,
                    onClick = { currentTab = ArticlesTab.PART_B },
                    text = {
                        Text(
                            text = if (isHinglish) "Part B: vistrit upyog" else if (isOdia) OdiaTranslations.getBilingualOdia("Part B: Detailed Usage", "Part B: vistrit upyog") else "Part B: Detailed Usage",
                            fontWeight = if (currentTab == ArticlesTab.PART_B) FontWeight.Bold else FontWeight.Medium,
                            fontSize = 13.sp
                        )
                    },
                    modifier = Modifier.testTag("tab_articles_part_b")
                )

                Tab(
                    selected = currentTab == ArticlesTab.PART_C,
                    onClick = { currentTab = ArticlesTab.PART_C },
                    text = {
                        Text(
                            text = if (isHinglish) "Part C: abhyas & kviz" else if (isOdia) OdiaTranslations.getBilingualOdia("Part C: Practice", "Part C: abhyas & kviz") else "Part C: Practice",
                            fontWeight = if (currentTab == ArticlesTab.PART_C) FontWeight.Bold else FontWeight.Medium,
                            fontSize = 13.sp
                        )
                    },
                    modifier = Modifier.testTag("tab_articles_part_c")
                )
            }

            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

            // Content Area based on Tab
            when (currentTab) {
                ArticlesTab.PART_A -> {
                    ArticlesPartAContent(
                        selectedSubFilter = selectedSubFilter,
                        onSubFilterSelected = { selectedSubFilter = it },
                        isHinglish = isHinglish
                    )
                }
                ArticlesTab.PART_B -> {
                    ArticlesPartBContent(
                        isHinglish = isHinglish
                    )
                }
                ArticlesTab.PART_C -> {
                    ArticlesPartCContent(
                        isHinglish = isHinglish
                    )
                }
            }
        }
    }
}

@Composable
private fun ArticlesPartAContent(
    selectedSubFilter: ArticlePartASubFilter,
    onSubFilterSelected: (ArticlePartASubFilter) -> Unit,
    isHinglish: Boolean,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()

    Column(
        modifier = modifier.fillMaxSize().verticalScroll(scrollState).padding(horizontal = 16.dp, vertical = 14.dp)
    ) {
        // Hero Intro: Why Articles Matter
        ArticlesIntroHeroCard(isHinglish = isHinglish)

        Spacer(modifier = Modifier.height(14.dp))

        // Sub-filter Navigation Chips
        Text(
            text = if (isHinglish) "khand chunen (Select Section):" else if (isOdia) OdiaTranslations.getBilingualOdia("Explore Part A Sections:", "khand chunen (Select Section):") else "Explore Part A Sections:",
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = TextSecondary
        )

        Spacer(modifier = Modifier.height(6.dp))

        Row(
            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            ArticleFilterChip(
                title = if (isHinglish) "Sabhi khand (All 5)" else if (isOdia) OdiaTranslations.getBilingualOdia("All Sections", "Sabhi khand (All 5)") else "All Sections",
                isSelected = selectedSubFilter == ArticlePartASubFilter.ALL,
                onClick = { onSubFilterSelected(ArticlePartASubFilter.ALL) },
                activeColor = PrimaryBlue,
                testTag = "filter_part_a_all"
            )

            ArticleFilterChip(
                title = if (isHinglish) "khand 1: A & AN" else if (isOdia) OdiaTranslations.getBilingualOdia("Sec 1: A & AN", "khand 1: A & AN") else "Sec 1: A & AN",
                isSelected = selectedSubFilter == ArticlePartASubFilter.SEC_1_A_AN,
                onClick = { onSubFilterSelected(ArticlePartASubFilter.SEC_1_A_AN) },
                activeColor = Color(0xFF0D9488),
                testTag = "filter_sec_1"
            )

            ArticleFilterChip(
                title = if (isHinglish) "khand 2: THE" else if (isOdia) OdiaTranslations.getBilingualOdia("Sec 2: THE", "khand 2: THE") else "Sec 2: THE",
                isSelected = selectedSubFilter == ArticlePartASubFilter.SEC_2_THE,
                onClick = { onSubFilterSelected(ArticlePartASubFilter.SEC_2_THE) },
                activeColor = Color(0xFF2563EB),
                testTag = "filter_sec_2"
            )

            ArticleFilterChip(
                title = if (isHinglish) "khand 3: No Article" else if (isOdia) OdiaTranslations.getBilingualOdia("Sec 3: No Article", "khand 3: No Article") else "Sec 3: No Article",
                isSelected = selectedSubFilter == ArticlePartASubFilter.SEC_3_NO_ARTICLE,
                onClick = { onSubFilterSelected(ArticlePartASubFilter.SEC_3_NO_ARTICLE) },
                activeColor = Color(0xFF7C3AED),
                testTag = "filter_sec_3"
            )

            ArticleFilterChip(
                title = if (isHinglish) "khand 4: tulnaen" else if (isOdia) OdiaTranslations.getBilingualOdia("Sec 4: Comparisons", "khand 4: tulnaen") else "Sec 4: Comparisons",
                isSelected = selectedSubFilter == ArticlePartASubFilter.SEC_4_COMPARISONS,
                onClick = { onSubFilterSelected(ArticlePartASubFilter.SEC_4_COMPARISONS) },
                activeColor = Color(0xFFD97706),
                testTag = "filter_sec_4"
            )

            ArticleFilterChip(
                title = if (isHinglish) "khand 5: aam galtiyan" else if (isOdia) OdiaTranslations.getBilingualOdia("Sec 5: Mistakes", "khand 5: aam galtiyan") else "Sec 5: Mistakes",
                isSelected = selectedSubFilter == ArticlePartASubFilter.SEC_5_MISTAKES,
                onClick = { onSubFilterSelected(ArticlePartASubFilter.SEC_5_MISTAKES) },
                activeColor = Color(0xFFDC2626),
                testTag = "filter_sec_5"
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // ══════════════════════════════════════════════════════════════════════
        // SECTION 1: A & AN (Indefinite Articles + Sound Rule)
        // ══════════════════════════════════════════════════════════════════════
        if (selectedSubFilter == ArticlePartASubFilter.ALL || selectedSubFilter == ArticlePartASubFilter.SEC_1_A_AN) {
            Section1AandAnContent(isHinglish = isHinglish)
            Spacer(modifier = Modifier.height(20.dp))
        }

        // ══════════════════════════════════════════════════════════════════════
        // SECTION 2: THE (Definite Article + Specific Situations)
        // ══════════════════════════════════════════════════════════════════════
        if (selectedSubFilter == ArticlePartASubFilter.ALL || selectedSubFilter == ArticlePartASubFilter.SEC_2_THE) {
            Section2TheContent(isHinglish = isHinglish)
            Spacer(modifier = Modifier.height(20.dp))
        }

        // ══════════════════════════════════════════════════════════════════════
        // SECTION 3: NO ARTICLE (Zero Article Ø)
        // ══════════════════════════════════════════════════════════════════════
        if (selectedSubFilter == ArticlePartASubFilter.ALL || selectedSubFilter == ArticlePartASubFilter.SEC_3_NO_ARTICLE) {
            Section3NoArticleContent(isHinglish = isHinglish)
            Spacer(modifier = Modifier.height(20.dp))
        }

        // ══════════════════════════════════════════════════════════════════════
        // SECTION 4: REAL-LIFE COMPARISONS (A vs THE vs ZERO)
        // ══════════════════════════════════════════════════════════════════════
        if (selectedSubFilter == ArticlePartASubFilter.ALL || selectedSubFilter == ArticlePartASubFilter.SEC_4_COMPARISONS) {
            Section4ComparisonsContent(isHinglish = isHinglish)
            Spacer(modifier = Modifier.height(20.dp))
        }

        // ══════════════════════════════════════════════════════════════════════
        // SECTION 5: COMMON MISTAKES DASHBOARD
        // ══════════════════════════════════════════════════════════════════════
        if (selectedSubFilter == ArticlePartASubFilter.ALL || selectedSubFilter == ArticlePartASubFilter.SEC_5_MISTAKES) {
            Section5MistakesContent(isHinglish = isHinglish)
            Spacer(modifier = Modifier.height(20.dp))
        }

        // Quick Revision Cheat Sheet at bottom
        ArticlePartAQuickCheatSheet(isHinglish = isHinglish)

        Spacer(modifier = Modifier.height(30.dp))
    }
}

// ══════════════════════════════════════════════════════════════════════════════
// INTRO HERO CARD
// ══════════════════════════════════════════════════════════════════════════════
@Composable
private fun ArticlesIntroHeroCard(isHinglish: Boolean) {
    val articleIntroDefText = if (isHinglish) {
        "English mein sirph 3 Articles hain: 'A', 'AN', aur 'THE'. Yeh chhote shabd sunne vale ko turant btate hain ki Aap Kisi bhi aam cheez ki baat kar rahe hain ya Kisi khas/nishchit cheez ki."
    } else if (isOdia) {
        OdiaTranslations.getBilingualOdia("English has just 3 articles: 'A', 'AN', and 'THE'. These small words instantly signal to the listener whether you are talking about any general item or one specific, known item.", "English mein sirph 3 Articles hain: 'A', 'AN', aur 'THE'. Yeh chhote shabd sunne vale ko turant btate hain ki Aap Kisi bhi aam cheez ki baat kar rahe hain ya Kisi khas/nishchit cheez ki.")
    } else {
        "English has just 3 articles: 'A', 'AN', and 'THE'. These small words instantly signal to the listener whether you are talking about any general item or one specific, known item."
    }
    Card(
        modifier = Modifier.fillMaxWidth().testTag("articles_intro_hero_card"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = PrimaryContainer.copy(alpha = 0.65f)
        ),
        border = BorderStroke(1.dp, PrimaryBlueLight.copy(alpha = 0.35f))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Box(
                        modifier = Modifier.size(38.dp).clip(CircleShape).background(PrimaryBlue),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.AutoAwesome,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(22.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Column {
                        Text(
                            text = if (isHinglish) "Part A • Articles ki shuruaat" else if (isOdia) OdiaTranslations.getBilingualOdia("Part A • Introduction to Articles", "Part A • Articles ki shuruaat") else "Part A • Introduction to Articles",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = PrimaryBlue
                        )
                        Text(
                            text = if (isHinglish) "Articles kyon itne zaroori hain?" else if (isOdia) OdiaTranslations.getBilingualOdia("Why Articles Matter in Daily English", "Articles kyon itne zaroori hain?") else "Why Articles Matter in Daily English",
                            fontSize = 12.sp,
                            color = TextSecondary
                        )
                    }
                }

                AudioSpeakerButton(
                    textToSpeak = articleIntroDefText,
                    tint = PrimaryBlue,
                    size = 30.dp,
                    iconSize = 16.dp,
                    testTag = "audio_articles_intro"
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = articleIntroDefText,
                fontSize = 13.sp,
                lineHeight = 19.sp,
                color = TextPrimary
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Two core reasons
            ArticlesData.introPoints.forEach { point ->
                Box(
                    modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).background(Color.White).border(1.dp, PrimaryBlueLight.copy(alpha = 0.25f), RoundedCornerShape(10.dp)).padding(10.dp)
                ) {
                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.CheckCircle,
                                contentDescription = null,
                                tint = PrimaryBlue,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = if (isHinglish) point.titleHi else if (isOdia) OdiaTranslations.getBilingualOdia(point.titleEn, point.titleHi) else point.titleEn,
                                fontSize = 12.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = PrimaryBlue
                            )
                        }

                        Spacer(modifier = Modifier.height(3.dp))

                        Text(
                            text = if (isHinglish) point.descriptionHi else if (isOdia) OdiaTranslations.getBilingualOdia(point.descriptionEn, point.descriptionHi) else point.descriptionEn,
                            fontSize = 11.5.sp,
                            color = TextSecondary,
                            lineHeight = 16.sp
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Box(
                            modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(6.dp)).background(Color(0xFFF1F5F9)).padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = point.exampleEn,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color(0xFF0F172A)
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}

// ══════════════════════════════════════════════════════════════════════════════
// SECTION 1: A AND AN CONTENT
// ══════════════════════════════════════════════════════════════════════════════
@Composable
private fun Section1AandAnContent(isHinglish: Boolean) {
    val sec = ArticlesData.section1AandAn

    Column(modifier = Modifier.fillMaxWidth()) {
        // Section Header Banner
        ArticleSectionMasterBanner(
            sectionBadge = if (isHinglish) "khand 1 • anishchit upapad" else if (isOdia) OdiaTranslations.getBilingualOdia("SECTION 1 OF 5 • INDEFINITE ARTICLES", "khand 1 • anishchit upapad") else "SECTION 1 OF 5 • INDEFINITE ARTICLES",
            title = if (isHinglish) "A aur AN (Indefinite Articles)" else if (isOdia) OdiaTranslations.getBilingualOdia("Section 1: A and AN", "A aur AN (Indefinite Articles)") else "Section 1: A and AN",
            subtitle = if (isHinglish) "arth, upyog, aavaz ka achook niyam aur dainik udaharan" else if (isOdia) OdiaTranslations.getBilingualOdia("Meaning, Usage, Sound-Based Rule, and Daily Examples", "arth, upyog, aavaz ka achook niyam aur dainik udaharan") else "Meaning, Usage, Sound-Based Rule, and Daily Examples",
            themeColor = sec.badgeColor,
            themeBg = sec.badgeBg,
            icon = sec.icon,
            overviewText = if (isHinglish) {
                "'A' aur 'AN' ka arth hota hai 'ek' ya 'Koi bhi ek'. inka pryog sirph ekavachan aur ginne yogy (Singular Countable) cheezon ke saath hota hai."
            } else if (isOdia) {
                OdiaTranslations.getBilingualOdia("'A' and 'AN' both mean 'one' or 'any single item'. Use them only with singular countable nouns when mentioning something non-specific for the first time.", "'A' aur 'AN' ka arth hota hai 'ek' ya 'Koi bhi ek'. inka pryog sirph ekavachan aur ginne yogy (Singular Countable) cheezon ke saath hota hai.")
            } else {
                "'A' and 'AN' both mean 'one' or 'any single item'. Use them only with singular countable nouns when mentioning something non-specific for the first time."
            }
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Daily Life Line Highlight Card (I need a taxi)
        DailySpeakingHighlightCard(
            lineEnglish = sec.dailyLine,
            lineHindi = sec.dailyLineHindi,
            contextNote = if (isHinglish) "dainik bolchal: Aapko Koi bhi ek taxi chahiye, pehle se tay Koi khas taxi nahi." else if (isOdia) "ଦୈନନ୍ଦିନ ବାର୍ତ୍ତାଳାପ: ଆପଣଙ୍କୁ ଯେକୌଣସି ଗୋଟିଏ ଟ୍ୟାକ୍ସି ଦରକାର, ପୂର୍ବରୁ ସ୍ଥିର କୌଣସି ନିର୍ଦ୍ଦିଷ୍ଟ ଟ୍ୟାକ୍ସି ନୁହେଁ।" else sec.dailyLineContext,
            themeColor = sec.badgeColor,
            themeBg = sec.badgeBg,
            badgeLabel = "Daily Life Line",
            isHinglish = isHinglish,
            isOdia = isOdia
        )

        Spacer(modifier = Modifier.height(14.dp))

        // THE SOUND-BASED RULE (NOT SPELLING)
        Card(
            modifier = Modifier.fillMaxWidth().testTag("sound_rule_card"),
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            ),
            border = BorderStroke(1.5.dp, Color(0xFF0D9488).copy(alpha = 0.4f))
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier.size(30.dp).clip(CircleShape).background(Color(0xFF0D9488)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Hearing,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(18.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    Column {
                        Text(
                            text = if (isHinglish) "sabse bada niyam: speling nahi, aavaz (Sound) dekhen!" else if (isOdia) OdiaTranslations.getBilingualOdia("The Golden Rule: Sound, Not Spelling!", "sabse bada niyam: speling nahi, aavaz (Sound) dekhen!") else "The Golden Rule: Sound, Not Spelling!",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF0F766E)
                        )
                        Text(
                            text = if (isHinglish) "A vs AN ka faisla pehli dhvni karti hai" else if (isOdia) OdiaTranslations.getBilingualOdia("The first audible sound decides A vs AN", "A vs AN ka faisla pehli dhvni karti hai") else "The first audible sound decides A vs AN",
                            fontSize = 11.sp,
                            color = TextSecondary
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = if (isHinglish) {
                "aksar log sochte hain ki A, E, I, O, U akshar dekhte hi 'AN' lga do—Yeh 100% galat hai! Aapko dekhna hai ki shabd bolne par pehli aavaz svar ki nikal rahi hai ya vyanjan ki."
            } else if (isOdia) {
                OdiaTranslations.getBilingualOdia("Do not blindly look at written vowels (A, E, I, O, U). You must listen to the very first spoken sound that comes out of your mouth!", "aksar log sochte hain ki A, E, I, O, U akshar dekhte hi 'AN' lga do—Yeh 100% galat hai! Aapko dekhna hai ki shabd bolne par pehli aavaz svar ki nikal rahi hai ya vyanjan ki.")
            } else {
                "Do not blindly look at written vowels (A, E, I, O, U). You must listen to the very first spoken sound that comes out of your mouth!"
            },
                    fontSize = 12.sp,
                    color = TextPrimary,
                    lineHeight = 17.sp
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Two Sound Cases
                ArticlesData.soundRules.forEach { soundCase ->
                    SoundRuleDetailBox(soundCase = soundCase, isHinglish = isHinglish)
                    Spacer(modifier = Modifier.height(10.dp))
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Short Practical Examples
        Text(
            text = if (isHinglish) "dainik batcheet ke chhote udaharan:" else if (isOdia) OdiaTranslations.getBilingualOdia("Conversational Examples:", "dainik batcheet ke chhote udaharan:") else "Conversational Examples:",
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            color = TextPrimary
        )

        Spacer(modifier = Modifier.height(6.dp))

        sec.examples.forEach { example ->
            ArticleExampleCard(example = example, isHinglish = isHinglish)
            Spacer(modifier = Modifier.height(6.dp))
        }
    }
}

// ══════════════════════════════════════════════════════════════════════════════
// SECTION 2: THE CONTENT
// ═══════════════════════════════════════════════════════════════════════
@Composable
private fun Section2TheContent(isHinglish: Boolean) {
    val sec = ArticlesData.section2The

    Column(modifier = Modifier.fillMaxWidth()) {
        // Section Header Banner
        ArticleSectionMasterBanner(
            sectionBadge = if (isHinglish) "khand 2 • nishchit upapad" else if (isOdia) OdiaTranslations.getBilingualOdia("SECTION 2 OF 5 • DEFINITE ARTICLE", "khand 2 • nishchit upapad") else "SECTION 2 OF 5 • DEFINITE ARTICLE",
            title = if (isHinglish) "THE (Definite Article)" else if (isOdia) OdiaTranslations.getBilingualOdia("Section 2: THE", "THE (Definite Article)") else "Section 2: THE",
            subtitle = if (isHinglish) "arth, 4 mukhy sthitiyan aur svabhavik bolchal" else if (isOdia) OdiaTranslations.getBilingualOdia("Meaning, 4 Key Situations, and Conversational Usage", "arth, 4 mukhy sthitiyan aur svabhavik bolchal") else "Meaning, 4 Key Situations, and Conversational Usage",
            themeColor = sec.badgeColor,
            themeBg = sec.badgeBg,
            icon = sec.icon,
            overviewText = if (isHinglish) {
                "'THE' ka arth hota hai 'Woh khas' ya 'vhee nishchit cheez'. Iska pryog tab hota hai jab bolne vale aur sunne vale dono ko theek-theek pta ho ki kis cheez ki baat ho rahi hai."
            } else if (isOdia) {
                OdiaTranslations.getBilingualOdia("'THE' points to a specific, unique, or previously mentioned item that both the speaker and listener already know.", "'THE' ka arth hota hai 'Woh khas' ya 'vhee nishchit cheez'. Iska pryog tab hota hai jab bolne vale aur sunne vale dono ko theek-theek pta ho ki kis cheez ki baat ho rahi hai.")
            } else {
                "'THE' points to a specific, unique, or previously mentioned item that both the speaker and listener already know."
            }
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Daily Life Line Highlight Card (Close the door)
        DailySpeakingHighlightCard(
            lineEnglish = sec.dailyLine,
            lineHindi = sec.dailyLineHindi,
            contextNote = if (isHinglish) "dainik bolchal: kamre ka Woh khas darwaza jo dono ke saamne hai, isliye 'the door' bolenge." else if (isOdia) "ଦୈନନ୍ଦିନ ବାର୍ତ୍ତାଳାପ: ରୁମ୍‌ର ସେହି ନିର୍ଦ୍ଦିଷ୍ଟ କବାଟ ଯାହା ଉଭୟଙ୍କ ସାମ୍ନାରେ ଅଛି, ସେଥିପାଇଁ 'the door' କହିବା।" else sec.dailyLineContext,
            themeColor = sec.badgeColor,
            themeBg = sec.badgeBg,
            badgeLabel = "Daily Life Line",
            isHinglish = isHinglish,
            isOdia = isOdia
        )

        Spacer(modifier = Modifier.height(14.dp))

        // 4 Core Situations for THE
        Text(
            text = if (isHinglish) "THE kab lgaen? (4 mukhy sthitiyan):" else if (isOdia) OdiaTranslations.getBilingualOdia("When to Use 'THE' (4 Key Situations):", "THE kab lgaen? (4 mukhy sthitiyan):") else "When to Use 'THE' (4 Key Situations):",
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            color = TextPrimary
        )

        Spacer(modifier = Modifier.height(8.dp))

        TheSituationBox(
            number = "1",
            title = if (isHinglish) "sajha sandarbh (Both Know Which One)" else if (isOdia) OdiaTranslations.getBilingualOdia("1. Shared Context / Known to Listener", "sajha sandarbh (Both Know Which One)") else "1. Shared Context / Known to Listener",
            desc = if (isHinglish) "kamre mein ek hi pankha ya light hai: \"Turn off the fan.\" / \"I parked the car outside.\"" else if (isOdia) OdiaTranslations.getBilingualOdia("The object is physically present or obvious: \"Pass the salt\", \"Turn on the TV\".", "kamre mein ek hi pankha ya light hai: \"Turn off the fan.\" / \"I parked the car outside.\"") else "The object is physically present or obvious: \"Pass the salt\", \"Turn on the TV\".",
            example = "\"Could you please open the window?\""
        )
        Spacer(modifier = Modifier.height(8.dp))

        TheSituationBox(
            number = "2",
            title = if (isHinglish) "doosri bar zikr (Second Mention)" else if (isOdia) OdiaTranslations.getBilingualOdia("2. Second Mention (Now Specific)", "doosri bar zikr (Second Mention)") else "2. Second Mention (Now Specific)",
            desc = if (isHinglish) "pehli bar 'a/an', lekin dobara vhee cheez aae toh 'the' ban jaati hai." else if (isOdia) OdiaTranslations.getBilingualOdia("First mention is 'a/an'; repeating the noun turns it into 'the'.", "pehli bar 'a/an', lekin dobara vhee cheez aae toh 'the' ban jaati hai.") else "First mention is 'a/an'; repeating the noun turns it into 'the'.",
            example = "\"I met a man. The man was very helpful.\""
        )
        Spacer(modifier = Modifier.height(8.dp))

        TheSituationBox(
            number = "3",
            title = if (isHinglish) "prkriti mein adviteey (Unique in Existence)" else if (isOdia) OdiaTranslations.getBilingualOdia("3. Unique in Nature & World", "prkriti mein adviteey (Unique in Existence)") else "3. Unique in Nature & World",
            desc = if (isHinglish) "pooree duniya mein jo cheez kewal ek hi hai (the sun, the moon, the sky, the internet)." else if (isOdia) OdiaTranslations.getBilingualOdia("Things where only one exists: the sun, the moon, the earth, the sky.", "pooree duniya mein jo cheez kewal ek hi hai (the sun, the moon, the sky, the internet).") else "Things where only one exists: the sun, the moon, the earth, the sky.",
            example = "\"The sun is shining brightly today.\""
        )
        Spacer(modifier = Modifier.height(8.dp))

        TheSituationBox(
            number = "4",
            title = if (isHinglish) "sarvashreshth digree (Superlatives)" else if (isOdia) OdiaTranslations.getBilingualOdia("4. Superlatives & Ordinals", "sarvashreshth digree (Superlatives)") else "4. Superlatives & Ordinals",
            desc = if (isHinglish) "sabse achha, sabse lanba, pehla ya aakhiri (the best, the tallest, the first)." else if (isOdia) OdiaTranslations.getBilingualOdia("Superlative adjectives always take 'the' (the best, the highest, the only).", "sabse achha, sabse lanba, pehla ya aakhiri (the best, the tallest, the first).") else "Superlative adjectives always take 'the' (the best, the highest, the only).",
            example = "\"He is the fastest runner in our team.\""
        )

        Spacer(modifier = Modifier.height(14.dp))

        // Short Practical Examples
        Text(
            text = if (isHinglish) "dainik batcheet ke udaharan:" else if (isOdia) OdiaTranslations.getBilingualOdia("Conversational Examples:", "dainik batcheet ke udaharan:") else "Conversational Examples:",
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            color = TextPrimary
        )

        Spacer(modifier = Modifier.height(6.dp))

        sec.examples.forEach { example ->
            ArticleExampleCard(example = example, isHinglish = isHinglish)
            Spacer(modifier = Modifier.height(6.dp))
        }
    }
}

// ══════════════════════════════════════════════════════════════════════════════
// SECTION 3: NO ARTICLE CONTENT
// ══════════════════════════════════════════════════════════════════════════════
@Composable
private fun Section3NoArticleContent(isHinglish: Boolean) {
    val sec = ArticlesData.section3NoArticle

    Column(modifier = Modifier.fillMaxWidth()) {
        // Section Header Banner
        ArticleSectionMasterBanner(
            sectionBadge = if (isHinglish) "khand 3 • Koi upapad nahi" else if (isOdia) OdiaTranslations.getBilingualOdia("SECTION 3 OF 5 • ZERO ARTICLE (Ø)", "khand 3 • Koi upapad nahi") else "SECTION 3 OF 5 • ZERO ARTICLE (Ø)",
            title = if (isHinglish) "No Article (Zero Article Ø)" else if (isOdia) OdiaTranslations.getBilingualOdia("Section 3: No Article", "No Article (Zero Article Ø)") else "Section 3: No Article",
            subtitle = if (isHinglish) "Article kab chhodna hai—samany bhuvachan, bhojan, khel v naam" else if (isOdia) OdiaTranslations.getBilingualOdia("When to Drop Articles: General Plurals, Meals, Sports, and Names", "Article kab chhodna hai—samany bhuvachan, bhojan, khel v naam") else "When to Drop Articles: General Plurals, Meals, Sports, and Names",
            themeColor = sec.badgeColor,
            themeBg = sec.badgeBg,
            icon = sec.icon,
            overviewText = if (isHinglish) {
                "English mein har shabd ke aage 'a' ya 'the' nahi lagta. jab Aap pooree shrenee ki samany baat karte hain ya khel, niymit bhojan aur naam bolte hain, toh Koi Article nahi lagta."
            } else if (isOdia) {
                OdiaTranslations.getBilingualOdia("Never force 'a' or 'the' everywhere. General plural categories, regular meals, sports, languages, and personal names naturally take zero article.", "English mein har shabd ke aage 'a' ya 'the' nahi lagta. jab Aap pooree shrenee ki samany baat karte hain ya khel, niymit bhojan aur naam bolte hain, toh Koi Article nahi lagta.")
            } else {
                "Never force 'a' or 'the' everywhere. General plural categories, regular meals, sports, languages, and personal names naturally take zero article."
            }
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Daily Life Line Highlight Card (Dogs are friendly & I had breakfast)
        DailySpeakingHighlightCard(
            lineEnglish = "Dogs are friendly. / I had breakfast.",
            lineHindi = "Kutte milansar hote hain. / mainne breakfast kiya.",
            contextNote = if (isHinglish) "dainik bolchal: pooree duniya ke Kutton ki samany baat aur rozana ka breakfast—yahan 'the' nahi lgega." else if (isOdia) "ଦୈନନ୍ଦିନ ବାର୍ତ୍ତାଳାପ: ସମଗ୍ର ବିଶ୍ୱର କୁକୁରମାନଙ୍କ ସାଧାରଣ କଥା ଏବଂ ଦୈନନ୍ଦିନ ଜଳଖିଆ—ଏଠାରେ 'the' ଲାଗିବ ନାହିଁ।" else sec.dailyLineContext,
            themeColor = sec.badgeColor,
            themeBg = sec.badgeBg,
            badgeLabel = "Daily Life Lines",
            isHinglish = isHinglish,
            isOdia = isOdia
        )

        Spacer(modifier = Modifier.height(14.dp))

        // 5 Core Zero Article Categories
        Text(
            text = if (isHinglish) "Article kab nahi lgega? (5 mukhy niyam):" else if (isOdia) OdiaTranslations.getBilingualOdia("When to Use No Article (5 Core Rules):", "Article kab nahi lgega? (5 mukhy niyam):") else "When to Use No Article (5 Core Rules):",
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            color = TextPrimary
        )

        Spacer(modifier = Modifier.height(8.dp))

        ZeroArticleRuleBox(
            category = if (isHinglish) "1. samany bhuvachan (General Plurals)" else if (isOdia) OdiaTranslations.getBilingualOdia("1. General Plural Categories", "1. samany bhuvachan (General Plurals)") else "1. General Plural Categories",
            wrong = "❌ \"The dogs are friendly.\"",
            correct = "✅ \"Dogs are friendly.\"",
            note = if (isHinglish) "jab duniya ke Sabhi Kutton ki baat ho toh 'Dogs' bolen, 'The dogs' nahi." else if (isOdia) OdiaTranslations.getBilingualOdia("Talking about all dogs in general, not specific dogs.", "jab duniya ke Sabhi Kutton ki baat ho toh 'Dogs' bolen, 'The dogs' nahi.") else "Talking about all dogs in general, not specific dogs."
        )
        Spacer(modifier = Modifier.height(8.dp))

        ZeroArticleRuleBox(
            category = if (isHinglish) "2. samany aganneey vastuen (General Uncountables)" else if (isOdia) OdiaTranslations.getBilingualOdia("2. General Uncountable Nouns", "2. samany aganneey vastuen (General Uncountables)") else "2. General Uncountable Nouns",
            wrong = "❌ \"The milk is good for health.\"",
            correct = "✅ \"Milk is good for health.\"",
            note = if (isHinglish) "paani, doodh, chai, sangeet samany arth mein bina article ke aate hain." else if (isOdia) OdiaTranslations.getBilingualOdia("Water, milk, tea, music, sugar in general take zero article.", "paani, doodh, chai, sangeet samany arth mein bina article ke aate hain.") else "Water, milk, tea, music, sugar in general take zero article."
        )
        Spacer(modifier = Modifier.height(8.dp))

        ZeroArticleRuleBox(
            category = if (isHinglish) "3. dainik bhojan (Daily Meals)" else if (isOdia) OdiaTranslations.getBilingualOdia("3. Daily Regular Meals", "3. dainik bhojan (Daily Meals)") else "3. Daily Regular Meals",
            wrong = "❌ \"I had the breakfast / the lunch.\"",
            correct = "✅ \"I had breakfast / lunch.\"",
            note = if (isHinglish) "Breakfast, Lunch, Dinner se pehle 'the' nahi lagta." else if (isOdia) OdiaTranslations.getBilingualOdia("Regular meals take zero article (e.g. \"Dinner is ready\").", "Breakfast, Lunch, Dinner se pehle 'the' nahi lagta.") else "Regular meals take zero article (e.g. \"Dinner is ready\")."
        )
        Spacer(modifier = Modifier.height(8.dp))

        ZeroArticleRuleBox(
            category = if (isHinglish) "4. khel aur gtividhiyan (Sports & Games)" else if (isOdia) OdiaTranslations.getBilingualOdia("4. Sports and Games", "4. khel aur gtividhiyan (Sports & Games)") else "4. Sports and Games",
            wrong = "❌ \"I play the cricket / the chess.\"",
            correct = "✅ \"I play cricket / chess.\"",
            note = if (isHinglish) "kriket, phutbol, ches ke saath kabhi 'the' n lgaen." else if (isOdia) OdiaTranslations.getBilingualOdia("Sports never take articles (cricket, football, tennis, chess).", "kriket, phutbol, ches ke saath kabhi 'the' n lgaen.") else "Sports never take articles (cricket, football, tennis, chess)."
        )
        Spacer(modifier = Modifier.height(8.dp))

        ZeroArticleRuleBox(
            category = if (isHinglish) "5. naam, shahar v bhashaen (Names, Cities & Languages)" else if (isOdia) OdiaTranslations.getBilingualOdia("5. Proper Names, Cities & Languages", "5. naam, shahar v bhashaen (Names, Cities & Languages)") else "5. Proper Names, Cities & Languages",
            wrong = "❌ \"He lives in the Delhi and speaks the English.\"",
            correct = "✅ \"He lives in Delhi and speaks English.\"",
            note = if (isHinglish) "vyaktiyon ke naam, shahron aur bhashaon ke aage article nahi lagta." else if (isOdia) OdiaTranslations.getBilingualOdia("People, cities, and languages take no article.", "vyaktiyon ke naam, shahron aur bhashaon ke aage article nahi lagta.") else "People, cities, and languages take no article."
        )

        Spacer(modifier = Modifier.height(14.dp))

        // Short Practical Examples
        Text(
            text = if (isHinglish) "dainik batcheet ke udaharan:" else if (isOdia) OdiaTranslations.getBilingualOdia("Conversational Examples:", "dainik batcheet ke udaharan:") else "Conversational Examples:",
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            color = TextPrimary
        )

        Spacer(modifier = Modifier.height(6.dp))

        sec.examples.forEach { example ->
            ArticleExampleCard(example = example, isHinglish = isHinglish)
            Spacer(modifier = Modifier.height(6.dp))
        }
    }
}

// ══════════════════════════════════════════════════════════════════════════════
// SECTION 4: COMPARISONS CONTENT
// ══════════════════════════════════════════════════════════════════════════════
@Composable
private fun Section4ComparisonsContent(isHinglish: Boolean) {
    Column(modifier = Modifier.fillMaxWidth()) {
        // Section Header Banner
        ArticleSectionMasterBanner(
            sectionBadge = if (isHinglish) "khand 4 • aamne-saamne tulna" else if (isOdia) OdiaTranslations.getBilingualOdia("SECTION 4 OF 5 • PRACTICAL COMPARISONS", "khand 4 • aamne-saamne tulna") else "SECTION 4 OF 5 • PRACTICAL COMPARISONS",
            title = if (isHinglish) "tulnaen (A vs THE vs Zero Article)" else if (isOdia) OdiaTranslations.getBilingualOdia("Section 4: Comparisons", "tulnaen (A vs THE vs Zero Article)") else "Section 4: Comparisons",
            subtitle = if (isHinglish) "ek Article badalne se baat ka poora arth kaise badal jaata hai" else if (isOdia) OdiaTranslations.getBilingualOdia("How Switching Articles Completely Changes Meaning in Real Life", "ek Article badalne se baat ka poora arth kaise badal jaata hai") else "How Switching Articles Completely Changes Meaning in Real Life",
            themeColor = Color(0xFFD97706),
            themeBg = Color(0xFFFFFBEB),
            icon = Icons.Default.CompareArrows,
            overviewText = if (isHinglish) {
                "bolchal mein 'I need a phone' aur 'I need the phone' ke beech ka antar samajhna sabse zyada zaroori hai. yahan 5 prmukh udaharan dekhen:"
            } else if (isOdia) {
                OdiaTranslations.getBilingualOdia("Understanding the subtle difference between 'I need a phone' and 'I need the phone' is key to speaking precise, confident English.", "bolchal mein 'I need a phone' aur 'I need the phone' ke beech ka antar samajhna sabse zyada zaroori hai. yahan 5 prmukh udaharan dekhen:")
            } else {
                "Understanding the subtle difference between 'I need a phone' and 'I need the phone' is key to speaking precise, confident English."
            }
        )

        Spacer(modifier = Modifier.height(14.dp))

        ArticlesData.comparisonsList.forEach { comp ->
            ArticleComparisonCard(comp = comp, isHinglish = isHinglish)
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

// ══════════════════════════════════════════════════════════════════════════════
// SECTION 5: MISTAKES CONTENT
// ══════════════════════════════════════════════════════════════════════════════
@Composable
private fun Section5MistakesContent(isHinglish: Boolean) {
    Column(modifier = Modifier.fillMaxWidth()) {
        // Section Header Banner
        ArticleSectionMasterBanner(
            sectionBadge = if (isHinglish) "khand 5 • aam galtiyan & sudhar" else if (isOdia) OdiaTranslations.getBilingualOdia("SECTION 5 OF 5 • COMMON MISTAKES", "khand 5 • aam galtiyan & sudhar") else "SECTION 5 OF 5 • COMMON MISTAKES",
            title = if (isHinglish) "aam galtiyan aur sahi treeke (Common Mistakes)" else if (isOdia) OdiaTranslations.getBilingualOdia("Section 5: Common Mistakes & Fixes", "aam galtiyan aur sahi treeke (Common Mistakes)") else "Section 5: Common Mistakes & Fixes",
            subtitle = if (isHinglish) "galat (Wrong) bnam sahi (Correct) udaharnon ke saath samjhen" else if (isOdia) OdiaTranslations.getBilingualOdia("Wrong vs. Correct Examples with Simple Speaking Tips", "galat (Wrong) bnam sahi (Correct) udaharnon ke saath samjhen") else "Wrong vs. Correct Examples with Simple Speaking Tips",
            themeColor = Color(0xFFDC2626),
            themeBg = Color(0xFFFEF2F2),
            icon = Icons.Default.ErrorOutline,
            overviewText = if (isHinglish) {
                "shuruaatee English seekhne vale aksar Silent H, University, naukriyon ke naam aur samany bhuvachnon mein galtee karte hain. in 8 sudharon ko yad rakhein:"
            } else if (isOdia) {
                OdiaTranslations.getBilingualOdia("Beginners frequently stumble over Silent H, university pronunciation, jobs, and meals. Review these 8 high-frequency fixes:", "shuruaatee English seekhne vale aksar Silent H, University, naukriyon ke naam aur samany bhuvachnon mein galtee karte hain. in 8 sudharon ko yad rakhein:")
            } else {
                "Beginners frequently stumble over Silent H, university pronunciation, jobs, and meals. Review these 8 high-frequency fixes:"
            }
        )

        Spacer(modifier = Modifier.height(14.dp))

        ArticlesData.commonMistakesList.forEach { mistake ->
            ArticleMistakeCard(mistake = mistake, isHinglish = isHinglish)
            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}

// ══════════════════════════════════════════════════════════════════════════════
// HELPER REUSABLE COMPONENTS
// ══════════════════════════════════════════════════════════════════════════════
@Composable
private fun ArticleSectionMasterBanner(
    sectionBadge: String,
    title: String,
    subtitle: String,
    themeColor: Color,
    themeBg: Color,
    icon: ImageVector,
    overviewText: String
) {
    Card(
        modifier = Modifier.fillMaxWidth().testTag("article_banner_${title.take(10).lowercase().replace(" ", "_")}"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = themeBg
        ),
        border = BorderStroke(1.5.dp, themeColor.copy(alpha = 0.35f))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Top Section Tag Pill
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Box(
                    modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(Color.White).border(1.dp, themeColor.copy(alpha = 0.35f), RoundedCornerShape(6.dp)).padding(horizontal = 9.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = sectionBadge,
                        fontSize = 10.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = themeColor,
                        letterSpacing = 0.5.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Main Title & Subtitle with Icon Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier.size(40.dp).clip(CircleShape).background(themeColor),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(22.dp)
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = title,
                        fontSize = 17.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = themeColor
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = subtitle,
                        fontSize = 12.sp,
                        color = TextSecondary,
                        lineHeight = 16.sp
                    )
                }

                AudioSpeakerButton(
                    textToSpeak = overviewText,
                    tint = themeColor,
                    size = 28.dp,
                    iconSize = 15.dp,
                    testTag = "audio_articles_sec_banner"
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = overviewText,
                fontSize = 12.5.sp,
                lineHeight = 18.sp,
                color = TextPrimary
            )
        }
    }
}

@Composable
private fun DailySpeakingHighlightCard(
    lineEnglish: String,
    lineHindi: String,
    contextNote: String,
    themeColor: Color,
    themeBg: Color,
    badgeLabel: String,
    isHinglish: Boolean,
    isOdia: Boolean
) {
    Box(
        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp)).background(Color.White).border(1.5.dp, themeColor, RoundedCornerShape(12.dp)).padding(14.dp)
    ) {
        Column {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.RecordVoiceOver,
                        contentDescription = null,
                        tint = themeColor,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (isHinglish) "dainik bolchal ki lain (Daily Life Line)" else if (isOdia) "ଦୈନନ୍ଦିନ ବାର୍ତ୍ତାଳାପ ଧାଡ଼ି (Daily Life Line)" else "Daily Life Line",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = themeColor
                    )
                }

                Box(
                    modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(themeBg).padding(horizontal = 7.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = badgeLabel,
                        fontSize = 9.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = themeColor
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "💬 \"$lineEnglish\"",
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF0F172A)
            )

            val displayLine = if (isHinglish) lineHindi else if (isOdia) OdiaTranslations.getTranslation(lineEnglish, lineHindi) else ""
            if (displayLine.isNotBlank()) {
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "👉 $displayLine",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    color = TextSecondary
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "💡 $contextNote",
                fontSize = 11.sp,
                color = themeColor,
                lineHeight = 15.sp
            )
        }
    }
}

@Composable
private fun SoundRuleDetailBox(
    soundCase: SoundRuleCase,
    isHinglish: Boolean
) {
    Box(
        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).background(soundCase.badgeBg).border(1.dp, soundCase.badgeColor.copy(alpha = 0.3f), RoundedCornerShape(10.dp)).padding(12.dp)
    ) {
        Column {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = if (isHinglish) soundCase.titleHi else if (isOdia) OdiaTranslations.getBilingualOdia(soundCase.titleEn, soundCase.titleHi) else soundCase.titleEn,
                    fontSize = 12.5.sp,
                    fontWeight = FontWeight.Bold,
                    color = soundCase.badgeColor,
                    modifier = Modifier.weight(1f)
                )

                Box(
                    modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(Color.White).padding(horizontal = 6.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = soundCase.soundSymbol,
                        fontSize = 9.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = soundCase.badgeColor
                    )
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = if (isHinglish) soundCase.ruleHi else if (isOdia) OdiaTranslations.getBilingualOdia(soundCase.ruleEn, soundCase.ruleHi) else soundCase.ruleEn,
                fontSize = 11.5.sp,
                color = TextPrimary,
                lineHeight = 16.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Standard Examples
            Text(
                text = "niymit udaharan (Standard):",
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = soundCase.badgeColor
            )
            Text(
                text = soundCase.examples.joinToString("  •  "),
                fontSize = 11.5.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF0F172A)
            )

            Spacer(modifier = Modifier.height(6.dp))

            // Crucial Pronunciation Nuances / Exceptions
            Box(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(6.dp)).background(Color.White).border(1.dp, soundCase.badgeColor.copy(alpha = 0.2f), RoundedCornerShape(6.dp)).padding(8.dp)
            ) {
                Column {
                    Text(
                        text = "⚡ vishesh dhyan den (Crucial Sound Nuances):",
                        fontSize = 10.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = soundCase.badgeColor
                    )
                    soundCase.exceptions.forEach { exc ->
                        Text(
                            text = "• $exc",
                            fontSize = 11.sp,
                            color = Color(0xFF334155),
                            lineHeight = 15.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun TheSituationBox(
    number: String,
    title: String,
    desc: String,
    example: String
) {
    Box(
        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).background(Color(0xFFF8FAFC)).border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(10.dp)).padding(10.dp)
    ) {
        Column {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier.size(22.dp).clip(CircleShape).background(Color(0xFF2563EB)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = number,
                        color = Color.White,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = title,
                    fontSize = 12.5.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1E3A8A)
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = desc,
                fontSize = 11.5.sp,
                color = TextSecondary,
                lineHeight = 16.sp
            )

            Spacer(modifier = Modifier.height(4.dp))

            Box(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(6.dp)).background(Color(0xFFEFF6FF)).padding(horizontal = 8.dp, vertical = 4.dp)
            ) {
                Text(
                    text = example,
                    fontSize = 11.5.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF1D4ED8)
                )
            }
        }
    }
}

@Composable
private fun ZeroArticleRuleBox(
    category: String,
    wrong: String,
    correct: String,
    note: String
) {
    Box(
        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).background(Color(0xFFF8FAFC)).border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(10.dp)).padding(10.dp)
    ) {
        Column {
            Text(
                text = category,
                fontSize = 12.5.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF6B21A8)
            )

            Spacer(modifier = Modifier.height(4.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = wrong,
                    fontSize = 11.5.sp,
                    color = Color(0xFFB91C1C),
                    fontWeight = FontWeight.Medium
                )
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = correct,
                    fontSize = 11.5.sp,
                    color = Color(0xFF15803D),
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(2.dp))

            Text(
                text = "👉 $note",
                fontSize = 11.sp,
                color = TextMuted,
                lineHeight = 15.sp
            )
        }
    }
}

@Composable
private fun ArticleExampleCard(
    example: ArticleRuleExample,
    isHinglish: Boolean
) {
    Box(
        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(Color(0xFFFAFAFA)).border(1.dp, Color(0xFFF1F5F9), RoundedCornerShape(8.dp)).padding(horizontal = 10.dp, vertical = 6.dp)
    ) {
        Column {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = example.english,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = TextPrimary,
                    modifier = Modifier.weight(1f, fill = false)
                )

                Box(
                    modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(Color(0xFFE2E8F0)).padding(horizontal = 6.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = example.highlight,
                        fontSize = 9.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF334155),
                        maxLines = 1
                    )
                }
            }

            Spacer(modifier = Modifier.height(2.dp))

            Text(
                text = if (isOdia) OdiaTranslations.getTranslation(example.english, example.hindi) else example.hindi,
                fontSize = 11.5.sp,
                color = TextMuted
            )

            Text(
                text = "💡 ${example.note}",
                fontSize = 10.5.sp,
                color = Color(0xFF2563EB),
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Composable
private fun ArticleComparisonCard(
    comp: ArticleComparison,
    isHinglish: Boolean
) {
    Card(
        modifier = Modifier.fillMaxWidth().testTag("comp_card_${comp.id}"),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Text(
                text = comp.topicTitle,
                fontSize = 13.5.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFB45309)
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Option A Box
            Box(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(Color(0xFFF0FDFA)).border(1.dp, Color(0xFFCCFBF1), RoundedCornerShape(8.dp)).padding(8.dp)
            ) {
                Column {
                    Text(
                        text = comp.optionA,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF0F766E)
                    )
                    Text(
                        text = if (isHinglish) comp.optionAHindi else if (isOdia) OdiaTranslations.getBilingualOdia(comp.optionAMeaning, comp.optionAHindi) else comp.optionAMeaning,
                        fontSize = 11.5.sp,
                        color = Color(0xFF115E59)
                    )
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Option B Box
            Box(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(Color(0xFFEFF6FF)).border(1.dp, Color(0xFFDBEAFE), RoundedCornerShape(8.dp)).padding(8.dp)
            ) {
                Column {
                    Text(
                        text = comp.optionB,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1D4ED8)
                    )
                    Text(
                        text = if (isHinglish) comp.optionBHindi else if (isOdia) OdiaTranslations.getBilingualOdia(comp.optionBMeaning, comp.optionBHindi) else comp.optionBMeaning,
                        fontSize = 11.5.sp,
                        color = Color(0xFF1E40AF)
                    )
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = if (isHinglish) "⚡ mukhy antar: ${comp.keyTakeaway}" else if (isOdia) "⚡ ମୁଖ୍ୟ ପାର୍ଥକ୍ୟ: ${OdiaTranslations.getBilingualOdia(comp.keyTakeaway, comp.keyTakeaway)}" else "⚡ Key Difference: ${comp.keyTakeaway}",
                fontSize = 11.sp,
                fontWeight = FontWeight.Medium,
                color = TextSecondary,
                lineHeight = 15.sp
            )
        }
    }
}

@Composable
private fun ArticleMistakeCard(
    mistake: ArticleMistake,
    isHinglish: Boolean
) {
    Card(
        modifier = Modifier.fillMaxWidth().testTag("mistake_card_${mistake.id}"),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            // Wrong
            Box(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(Color(0xFFFEF2F2)).padding(horizontal = 8.dp, vertical = 5.dp)
            ) {
                Text(
                    text = "❌ " + mistake.wrong,
                    fontSize = 12.5.sp,
                    color = Color(0xFFB91C1C),
                    fontWeight = FontWeight.SemiBold
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            // Correct
            Box(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(Color(0xFFF0FDF4)).padding(horizontal = 8.dp, vertical = 5.dp)
            ) {
                Text(
                    text = "✅ " + mistake.correct,
                    fontSize = 12.5.sp,
                    color = Color(0xFF15803D),
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = if (isHinglish) mistake.explanationHi else if (isOdia) OdiaTranslations.getBilingualOdia(mistake.explanationEn, mistake.explanationHi) else mistake.explanationEn,
                fontSize = 11.sp,
                color = TextSecondary,
                lineHeight = 15.sp
            )

            Spacer(modifier = Modifier.height(2.dp))

            Text(
                text = "💡 ${mistake.tip}",
                fontSize = 10.5.sp,
                color = Color(0xFF2563EB),
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Composable
private fun ArticlePartAQuickCheatSheet(isHinglish: Boolean) {
    Card(
        modifier = Modifier.fillMaxWidth().testTag("article_cheat_sheet_card"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFF8FAFC)
        ),
        border = BorderStroke(1.5.dp, PrimaryBlueLight)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.TableChart,
                    contentDescription = null,
                    tint = PrimaryBlue,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = if (isHinglish) "Part A saransh: Quick Articles Guide" else if (isOdia) OdiaTranslations.getBilingualOdia("Part A Summary: Quick Articles Guide", "Part A saransh: Quick Articles Guide") else "Part A Summary: Quick Articles Guide",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryBlue
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            ArticlesData.quickRevisionSummary.forEach { (word, condition, usage) ->
                Box(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp).clip(RoundedCornerShape(8.dp)).background(Color.White).border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(8.dp)).padding(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier.size(34.dp).clip(RoundedCornerShape(6.dp)).background(PrimaryContainer),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = word,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = PrimaryBlue
                            )
                        }

                        Spacer(modifier = Modifier.width(10.dp))

                        Column {
                            Text(
                                text = condition,
                                fontSize = 11.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = TextPrimary
                            )
                            Text(
                                text = usage,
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

@Composable
private fun ArticleFilterChip(
    title: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    activeColor: Color,
    testTag: String
) {
    val bgColor = if (isSelected) activeColor else Color(0xFFF1F5F9)
    val textColor = if (isSelected) Color.White else TextPrimary
    val borderColor = if (isSelected) activeColor else Color(0xFFCBD5E1)

    Box(
        modifier = Modifier.testTag(testTag).clip(RoundedCornerShape(20.dp)).background(bgColor).border(1.dp, borderColor, RoundedCornerShape(20.dp)).clickable(onClick = onClick).padding(horizontal = 14.dp, vertical = 7.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = title,
            color = textColor,
            fontSize = 12.sp,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
        )
    }
}

