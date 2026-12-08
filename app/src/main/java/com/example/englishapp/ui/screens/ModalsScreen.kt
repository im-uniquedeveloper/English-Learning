package com.example.englishapp.ui.screens

import com.example.englishapp.data.isOdia
import com.example.englishapp.data.OdiaTranslations
import com.example.englishapp.ui.components.AudioSpeakerButton

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.ChatBubbleOutline
import androidx.compose.material.icons.filled.CheckCircleOutline
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.RemoveCircleOutline
import androidx.compose.material.icons.filled.Schema
import androidx.compose.material.icons.filled.School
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
import com.example.englishapp.data.CommunicationPurposeItem
import com.example.englishapp.data.LanguageMode
import com.example.englishapp.data.ModalDailyExample
import com.example.englishapp.data.ModalItem
import com.example.englishapp.data.ModalPracticeQuestion
import com.example.englishapp.data.ModalStructureForms
import com.example.englishapp.data.ModalToneType
import com.example.englishapp.data.ModalUsageExample
import com.example.englishapp.data.ModalsCommunicationRepository
import com.example.englishapp.data.ModalsPracticeRepository
import com.example.englishapp.data.ModalsRepository
import com.example.englishapp.data.SpecialContrastNote
import com.example.englishapp.ui.components.LanguageToggle
import com.example.englishapp.ui.theme.AccentAmber
import com.example.englishapp.ui.theme.AccentAmberContainer
import com.example.englishapp.ui.theme.PrimaryBlue
import com.example.englishapp.ui.theme.PrimaryBlueLight
import com.example.englishapp.ui.theme.PrimaryContainer
import com.example.englishapp.ui.theme.TextMuted
import com.example.englishapp.ui.theme.TextPrimary
import com.example.englishapp.ui.theme.TextSecondary
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Forum
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedButton

enum class ModalsTab {
    PART_A,
    PART_B,
    PART_C
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ModalsScreen(
    currentLanguageMode: LanguageMode,
    onLanguageToggle: (LanguageMode) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isHinglish = currentLanguageMode == LanguageMode.HINGLISH
    val isOdia = currentLanguageMode == LanguageMode.ODIA
    var currentTab by remember { mutableStateOf(ModalsTab.PART_A) }
    var selectedModalFilter by remember { mutableStateOf<String?>(null) }
    var selectedPurposeFilter by remember { mutableStateOf<String?>(null) }

    // Intercept hardware/system back gesture to return to Core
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
                            text = if (isHinglish) "Modals (roopatmak kriyaen)" else if (isOdia) OdiaTranslations.getBilingualOdia("Modal Auxiliary Verbs", "Modals (roopatmak kriyaen)") else "Modal Auxiliary Verbs",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        )
                        Text(
                            text = if (isHinglish) "Topic 02 • 11 Core Modals" else if (isOdia) OdiaTranslations.getBilingualOdia("Core Grammar • 11 Modals", "Topic 02 • 11 Core Modals") else "Core Grammar • 11 Modals",
                            fontSize = 12.sp,
                            color = TextMuted
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("modals_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back to Core",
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
                    selected = currentTab == ModalsTab.PART_A,
                    onClick = { currentTab = ModalsTab.PART_A },
                    text = {
                        Text(
                            text = if (isHinglish) "Part A - Notes (nots)" else if (isOdia) OdiaTranslations.getBilingualOdia("Part A - Notes", "Part A - Notes (nots)") else "Part A - Notes",
                            fontWeight = if (currentTab == ModalsTab.PART_A) FontWeight.Bold else FontWeight.Medium,
                            fontSize = 13.5.sp,
                            color = if (currentTab == ModalsTab.PART_A) PrimaryBlue else TextMuted
                        )
                    },
                    modifier = Modifier.testTag("modals_tab_part_a")
                )

                Tab(
                    selected = currentTab == ModalsTab.PART_B,
                    onClick = { currentTab = ModalsTab.PART_B },
                    text = {
                        Text(
                            text = if (isHinglish) "Part B - Examples (udaharan)" else if (isOdia) OdiaTranslations.getBilingualOdia("Part B - Examples", "Part B - Examples (udaharan)") else "Part B - Examples",
                            fontWeight = if (currentTab == ModalsTab.PART_B) FontWeight.Bold else FontWeight.Medium,
                            fontSize = 13.5.sp,
                            color = if (currentTab == ModalsTab.PART_B) PrimaryBlue else TextMuted
                        )
                    },
                    modifier = Modifier.testTag("modals_tab_part_b")
                )

                Tab(
                    selected = currentTab == ModalsTab.PART_C,
                    onClick = { currentTab = ModalsTab.PART_C },
                    text = {
                        Text(
                            text = if (isHinglish) "Part C - Practice (abhyas)" else if (isOdia) OdiaTranslations.getBilingualOdia("Part C - Practice", "Part C - Practice (abhyas)") else "Part C - Practice",
                            fontWeight = if (currentTab == ModalsTab.PART_C) FontWeight.Bold else FontWeight.Medium,
                            fontSize = 13.5.sp,
                            color = if (currentTab == ModalsTab.PART_C) PrimaryBlue else TextMuted
                        )
                    },
                    modifier = Modifier.testTag("modals_tab_part_c")
                )
            }

            // Tab Content
            when (currentTab) {
                ModalsTab.PART_A -> {
                    ModalsPartAContent(
                        isHinglish = isHinglish,
                        selectedFilter = selectedModalFilter,
                        onFilterSelected = { selectedModalFilter = it }
                    )
                }
                ModalsTab.PART_B -> {
                    ModalsPartBContent(
                        isHinglish = isHinglish,
                        selectedFilter = selectedPurposeFilter,
                        onFilterSelected = { selectedPurposeFilter = it }
                    )
                }
                ModalsTab.PART_C -> {
                    ModalsPartCContent(
                        isHinglish = isHinglish
                    )
                }
            }
        }
    }
}

@Composable
private fun ModalsPartAContent(
    isHinglish: Boolean,
    selectedFilter: String?,
    onFilterSelected: (String?) -> Unit
) {
    val scrollState = rememberScrollState()
    val allModals = ModalsRepository.allModals
    val displayedModals = if (selectedFilter == null) {
        allModals
    } else {
        allModals.filter { it.id == selectedFilter }
    }

    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(scrollState).padding(horizontal = 16.dp, vertical = 14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Overview Hero Banner
        Card(
            modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp).testTag("modals_overview_card"),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = PrimaryContainer.copy(alpha = 0.5f)
            ),
            border = BorderStroke(1.dp, PrimaryBlueLight.copy(alpha = 0.25f))
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier.size(46.dp).clip(CircleShape).background(PrimaryBlue),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.School,
                        contentDescription = "Modals Overview",
                        tint = Color.White,
                        modifier = Modifier.size(24.dp)
                    )
                }

                Spacer(modifier = Modifier.width(14.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (isHinglish) "11 Modal Auxiliary Verbs (shayak kriyaen)" else if (isOdia) OdiaTranslations.getBilingualOdia("11 Core Modal Auxiliary Verbs", "11 Modal Auxiliary Verbs (shayak kriyaen)") else "11 Core Modal Auxiliary Verbs",
                        fontSize = 15.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryBlue
                    )
                    Spacer(modifier = Modifier.height(3.dp))
                    Text(
                        text = if (isHinglish) "Modals aisi helping verbs hoti hain jo kshamata (ability), anumat (permission), salah (advice), zaroorat (obligation) aur sambhavna (possibility) vyakt karti hain." else if (isOdia) OdiaTranslations.getBilingualOdia("Modal auxiliary verbs express ability, permission, advice, obligation, possibility, and polite requests in everyday communication.", "Modals aisi helping verbs hoti hain jo kshamata (ability), anumat (permission), salah (advice), zaroorat (obligation) aur sambhavna (possibility) vyakt karti hain.") else "Modal auxiliary verbs express ability, permission, advice, obligation, possibility, and polite requests in everyday communication.",
                        fontSize = 12.5.sp,
                        color = TextSecondary,
                        lineHeight = 17.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Quick Jump / Filter Chips Bar
        Row(
            modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp).horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // "All" chip
            ModalFilterChip(
                text = if (isHinglish) "All (Sabhi 11)" else if (isOdia) OdiaTranslations.getBilingualOdia("All 11 Modals", "All (Sabhi 11)") else "All 11 Modals",
                isSelected = selectedFilter == null,
                onClick = { onFilterSelected(null) }
            )

            // Individual modal chips
            allModals.forEach { modal ->
                ModalFilterChip(
                    text = modal.name,
                    isSelected = selectedFilter == modal.id,
                    onClick = {
                        onFilterSelected(if (selectedFilter == modal.id) null else modal.id)
                    }
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // List of Modals Cards
        displayedModals.forEachIndexed { index, modal ->
            ModalDetailCard(
                modal = modal,
                isHinglish = isHinglish,
                modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp)
            )

            if (index < displayedModals.size - 1) {
                Spacer(modifier = Modifier.height(20.dp))
            }
        }

        Spacer(modifier = Modifier.height(28.dp))
    }
}

@Composable
private fun ModalFilterChip(
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val bg = if (isSelected) PrimaryBlue else MaterialTheme.colorScheme.surface
    val textColor = if (isSelected) Color.White else TextPrimary
    val border = if (isSelected) null else BorderStroke(1.dp, Color(0xFFE2E8F0))

    Box(
        modifier = Modifier.clip(RoundedCornerShape(20.dp)).background(bg).then(if (border!= null) Modifier.border(border, RoundedCornerShape(20.dp)) else Modifier).clickable(onClick = onClick).padding(horizontal = 14.dp, vertical = 7.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            fontSize = 12.5.sp,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
            color = textColor
        )
    }
}

@Composable
private fun ModalDetailCard(
    modal: ModalItem,
    isHinglish: Boolean,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.testTag("modal_card_${modal.id}"),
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
            // Header: Tag, Pronunciation & Number
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier.clip(RoundedCornerShape(8.dp)).background(Color(0xFFEDE9FE)).padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = "MODAL ${modal.number}",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF7C3AED),
                            letterSpacing = 0.5.sp
                        )
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    Box(
                        modifier = Modifier.clip(RoundedCornerShape(8.dp)).background(Color(0xFFF1F5F9)).padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = modal.pronunciation,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color(0xFF64748B)
                        )
                    }
                }

                Box(
                    modifier = Modifier.clip(RoundedCornerShape(8.dp)).background(Color(0xFFDCFCE7)).padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = modal.tag,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color(0xFF15803D)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Title
            Text(
                text = modal.name,
                fontSize = 22.sp,
                fontWeight = FontWeight.ExtraBold,
                color = TextPrimary
            )

            Text(
                text = if (isHinglish) modal.hindiTitle else if (isOdia) OdiaTranslations.getBilingualOdia(modal.name, modal.hindiTitle) else "",
                fontSize = 13.5.sp,
                fontWeight = FontWeight.SemiBold,
                color = PrimaryBlue
            )

            Spacer(modifier = Modifier.height(14.dp))
            HorizontalDivider(color = Color(0xFFF1F5F9), thickness = 1.dp)
            Spacer(modifier = Modifier.height(14.dp))

            // 1. Definition Section
            val modalDefSpoken = if (isHinglish) modal.definitionHi else if (isOdia) OdiaTranslations.getBilingualOdia(modal.definitionEn, modal.definitionHi) else modal.definitionEn
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                SectionHeaderRow(
                    icon = Icons.Default.Info,
                    titleEn = "Definition",
                    titleHi = "pribhasha (Definition)",
                    isHinglish = isHinglish,
                    accentColor = Color(0xFF0284C7)
                )
                AudioSpeakerButton(
                    textToSpeak = modalDefSpoken,
                    tint = Color(0xFF0284C7),
                    size = 28.dp,
                    iconSize = 15.dp,
                    testTag = "audio_modal_${modal.id}"
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = modal.definitionEn,
                fontSize = 13.5.sp,
                fontWeight = FontWeight.Normal,
                color = TextPrimary,
                lineHeight = 19.sp
            )

            if (isHinglish) {
                Spacer(modifier = Modifier.height(6.dp))
                Box(
                    modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).background(Color(0xFFF0F9FF)).padding(10.dp)
                ) {
                    Text(
                        text = modal.definitionHi,
                        fontSize = 12.5.sp,
                        color = Color(0xFF0369A1),
                        lineHeight = 18.sp
                    )
                }
            } else if (isOdia) {
                Spacer(modifier = Modifier.height(6.dp))
                Box(
                    modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).background(Color(0xFFF0F9FF)).padding(10.dp)
                ) {
                    Text(
                        text = OdiaTranslations.getBilingualOdia(modal.definitionEn, modal.definitionHi),
                        fontSize = 12.5.sp,
                        color = Color(0xFF0369A1),
                        lineHeight = 18.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // 2. Main Uses Section
            SectionHeaderRow(
                icon = Icons.Default.AutoAwesome,
                titleEn = "Main Uses",
                titleHi = "mukhy upyog (Main Uses)",
                isHinglish = isHinglish,
                accentColor = Color(0xFFD97706)
            )

            Spacer(modifier = Modifier.height(8.dp))

            val uses = if (isHinglish) modal.mainUsesHi else if (isOdia) modal.mainUsesEn.mapIndexed { idx, en -> OdiaTranslations.getBilingualOdia(en, modal.mainUsesHi.getOrElse(idx) { en }) } else modal.mainUsesEn
            uses.forEach { useText ->
                Row(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 3.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Box(
                        modifier = Modifier.padding(top = 6.dp).size(6.dp).clip(CircleShape).background(Color(0xFFD97706))
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = useText,
                        fontSize = 13.sp,
                        color = TextSecondary,
                        lineHeight = 18.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // 3. Sentence Structure Section (Affirmative, Negative, Question separated)
            SectionHeaderRow(
                icon = Icons.Default.Schema,
                titleEn = "Sentence Structure",
                titleHi = "vaky rachna (3 Structures)",
                isHinglish = isHinglish,
                accentColor = Color(0xFF7C3AED)
            )

            Spacer(modifier = Modifier.height(10.dp))

            StructureBlock(
                typeLabel = if (isHinglish) "Affirmative (skaratmak)" else if (isOdia) OdiaTranslations.getBilingualOdia("Affirmative (Positive)", "skaratmak") else "Affirmative (Positive)",
                formula = modal.structures.affirmativeFormula,
                exampleEn = modal.structures.affirmativeExampleEn,
                exampleHi = modal.structures.affirmativeExampleHi,
                indicatorColor = Color(0xFF16A34A),
                indicatorIcon = Icons.Default.CheckCircleOutline,
                isHinglish = isHinglish
            )

            Spacer(modifier = Modifier.height(8.dp))

            StructureBlock(
                typeLabel = if (isHinglish) "Negative (nkaratmak)" else if (isOdia) OdiaTranslations.getBilingualOdia("Negative", "nkaratmak") else "Negative",
                formula = modal.structures.negativeFormula,
                exampleEn = modal.structures.negativeExampleEn,
                exampleHi = modal.structures.negativeExampleHi,
                indicatorColor = Color(0xFFDC2626),
                indicatorIcon = Icons.Default.RemoveCircleOutline,
                isHinglish = isHinglish
            )

            Spacer(modifier = Modifier.height(8.dp))

            StructureBlock(
                typeLabel = if (isHinglish) "Question / Interrogative (prashnvachak)" else if (isOdia) OdiaTranslations.getBilingualOdia("Question / Interrogative", "prashnvachak") else "Question / Interrogative",
                formula = modal.structures.questionFormula,
                exampleEn = modal.structures.questionExampleEn,
                exampleHi = modal.structures.questionExampleHi,
                indicatorColor = Color(0xFF2563EB),
                indicatorIcon = Icons.Default.HelpOutline,
                isHinglish = isHinglish
            )

            Spacer(modifier = Modifier.height(18.dp))

            // 4. Daily-Life Examples Section
            SectionHeaderRow(
                icon = Icons.Default.ChatBubbleOutline,
                titleEn = "Daily-Life Communication Examples",
                titleHi = "dainik jeevan ke udaharan (Daily Examples)",
                isHinglish = isHinglish,
                accentColor = Color(0xFF059669)
            )

            Spacer(modifier = Modifier.height(10.dp))

            modal.dailyExamples.forEach { item ->
                DailyExampleCard(
                    example = item,
                    isHinglish = isHinglish,
                    modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
                )
            }
        }
    }
}

@Composable
private fun SectionHeaderRow(
    icon: ImageVector,
    titleEn: String,
    titleHi: String,
    isHinglish: Boolean,
    accentColor: Color
) {
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = accentColor,
            modifier = Modifier.size(18.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = if (isHinglish) titleHi else if (isOdia) OdiaTranslations.getBilingualOdia(titleEn, titleHi) else titleEn,
            fontSize = 14.5.sp,
            fontWeight = FontWeight.Bold,
            color = TextPrimary
        )
    }
}

@Composable
private fun StructureBlock(
    typeLabel: String,
    formula: String,
    exampleEn: String,
    exampleHi: String,
    indicatorColor: Color,
    indicatorIcon: ImageVector,
    isHinglish: Boolean
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFF8FAFC)
        ),
        border = BorderStroke(1.dp, Color(0xFFE2E8F0))
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(12.dp)
        ) {
            // Type header
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = indicatorIcon,
                    contentDescription = null,
                    tint = indicatorColor,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = typeLabel,
                    fontSize = 12.5.sp,
                    fontWeight = FontWeight.Bold,
                    color = indicatorColor
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Formula pill
            Box(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(Color.White).border(BorderStroke(1.dp, Color(0xFFCBD5E1)), RoundedCornerShape(8.dp)).padding(horizontal = 10.dp, vertical = 6.dp)
            ) {
                Text(
                    text = formula,
                    fontSize = 12.5.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF0F172A),
                    fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Example Sentence
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Top
            ) {
                Text(
                    text = "e.g. ",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryBlueLight
                )
                Column {
                    Text(
                        text = "\"$exampleEn\"",
                        fontSize = 13.5.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = TextPrimary
                    )
                    if (isHinglish && exampleHi.isNotEmpty()) {
                        Text(
                            text = exampleHi,
                            fontSize = 12.sp,
                            color = TextMuted
                        )
                    } else if (isOdia && exampleHi.isNotEmpty()) {
                        Text(
                            text = OdiaTranslations.getTranslation(exampleEn, exampleHi),
                            fontSize = 12.sp,
                            color = TextMuted
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun DailyExampleCard(
    example: ModalDailyExample,
    isHinglish: Boolean,
    modifier: Modifier = Modifier
) {
    val tagBg = when (example.formType) {
        "Affirmative" -> Color(0xFFDCFCE7)
        "Negative" -> Color(0xFFFEE2E2)
        else -> Color(0xFFDBEAFE)
    }
    val tagText = when (example.formType) {
        "Affirmative" -> Color(0xFF15803D)
        "Negative" -> Color(0xFFB91C1C)
        else -> Color(0xFF1D4ED8)
    }

    Card(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFF8FAFC)
        ),
        border = BorderStroke(1.dp, Color(0xFFE2E8F0))
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(12.dp)
        ) {
            // Context badge & Form pill
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (isHinglish) example.contextHi else if (isOdia) OdiaTranslations.getBilingualOdia(example.contextEn, example.contextHi) else example.contextEn,
                    fontSize = 11.5.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = PrimaryBlue
                )

                Box(
                    modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(tagBg).padding(horizontal = 6.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = example.formType,
                        fontSize = 10.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = tagText
                    )
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = example.sentenceEn,
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                color = TextPrimary
            )

            if (isHinglish) {
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = example.sentenceHi,
                    fontSize = 12.5.sp,
                    color = TextMuted
                )
            } else if (isOdia) {
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = OdiaTranslations.getTranslation(example.sentenceEn, example.sentenceHi),
                    fontSize = 12.5.sp,
                    color = TextMuted
                )
            }
        }
    }
}

@Composable
private fun ModalsPartBContent(
    isHinglish: Boolean,
    selectedFilter: String?,
    onFilterSelected: (String?) -> Unit
) {
    val scrollState = rememberScrollState()
    val allPurposes = ModalsCommunicationRepository.allPurposes
    val displayedPurposes = if (selectedFilter == null) {
        allPurposes
    } else {
        allPurposes.filter { it.id == selectedFilter }
    }

    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(scrollState).padding(horizontal = 16.dp, vertical = 14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Overview Hero Banner
        Card(
            modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp).testTag("modals_part_b_overview_card"),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFFF0FDF4)
            ),
            border = BorderStroke(1.dp, Color(0xFFBBF7D0))
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier.size(46.dp).clip(CircleShape).background(Color(0xFF16A34A)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Forum,
                        contentDescription = "Communication Modals",
                        tint = Color.White,
                        modifier = Modifier.size(24.dp)
                    )
                }

                Spacer(modifier = Modifier.width(14.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = if (isHinglish) "Part B • batcheet ke uddeshy" else if (isOdia) OdiaTranslations.getBilingualOdia("Part B • Real-Life Communication", "Part B • batcheet ke uddeshy") else "Part B • Real-Life Communication",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF15803D),
                            modifier = Modifier.weight(1f, fill = false).padding(end = 6.dp)
                        )
                        Box(
                            modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(Color(0xFFDCFCE7)).padding(horizontal = 8.dp, vertical = 3.dp)
                        ) {
                            Text(
                                text = if (isHinglish) "9 mukhy sthitiyan" else if (isOdia) OdiaTranslations.getBilingualOdia("9 Key Situations", "9 mukhy sthitiyan") else "9 Key Situations",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF15803D),
                                maxLines = 1
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(3.dp))

                    Text(
                        text = if (isHinglish) "request, anumti, salah, sanbhavna, madad, nyota, sujhav, vade aur zroorat ke aadhar par modals ki spasht tulna." else if (isOdia) OdiaTranslations.getBilingualOdia("Compare modals side-by-side by communication purpose with everyday examples & quick speaking tips.", "request, anumti, salah, sanbhavna, madad, nyota, sujhav, vade aur zroorat ke aadhar par modals ki spasht tulna.") else "Compare modals side-by-side by communication purpose with everyday examples & quick speaking tips.",
                        fontSize = 12.5.sp,
                        color = TextSecondary,
                        lineHeight = 17.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Horizontal Quick Filter Chips
        Row(
            modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp).horizontalScroll(rememberScrollState()).padding(vertical = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            ModalFilterChip(
                text = if (isHinglish) "All (Sabhi 9)" else if (isOdia) OdiaTranslations.getBilingualOdia("All 9 Purposes", "All (Sabhi 9)") else "All 9 Purposes",
                isSelected = selectedFilter == null,
                onClick = { onFilterSelected(null) }
            )

            allPurposes.forEach { purpose ->
                val chipLabel = when (purpose.id) {
                    "requests" -> if (isHinglish) "Requests (request)" else if (isOdia) OdiaTranslations.getBilingualOdia("Requests", "Requests (request)") else "Requests"
                    "permission" -> if (isHinglish) "Permission (ijazat)" else if (isOdia) OdiaTranslations.getBilingualOdia("Permission", "Permission (ijazat)") else "Permission"
                    "advice" -> if (isHinglish) "Advice (salah)" else if (isOdia) OdiaTranslations.getBilingualOdia("Advice", "Advice (salah)") else "Advice"
                    "possibility" -> if (isHinglish) "Possibility (sanbhavna)" else if (isOdia) OdiaTranslations.getBilingualOdia("Possibility", "Possibility (sanbhavna)") else "Possibility"
                    "offers" -> if (isHinglish) "Offers (peshakash)" else if (isOdia) OdiaTranslations.getBilingualOdia("Offers", "Offers (peshakash)") else "Offers"
                    "invitations" -> if (isHinglish) "Invitations (nyota)" else if (isOdia) OdiaTranslations.getBilingualOdia("Invitations", "Invitations (nyota)") else "Invitations"
                    "suggestions" -> if (isHinglish) "Suggestions (sujhav)" else if (isOdia) OdiaTranslations.getBilingualOdia("Suggestions", "Suggestions (sujhav)") else "Suggestions"
                    "promises" -> if (isHinglish) "Promises (vade)" else if (isOdia) OdiaTranslations.getBilingualOdia("Promises", "Promises (vade)") else "Promises"
                    "necessity" -> if (isHinglish) "Necessity (zroorat)" else if (isOdia) OdiaTranslations.getBilingualOdia("Necessity", "Necessity (zroorat)") else "Necessity"
                    else -> purpose.titleEn
                }
                ModalFilterChip(
                    text = chipLabel,
                    isSelected = selectedFilter == purpose.id,
                    onClick = {
                        onFilterSelected(if (selectedFilter == purpose.id) null else purpose.id)
                    }
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Render each purpose card
        displayedPurposes.forEach { purpose ->
            CommunicationPurposeCard(
                purpose = purpose,
                isHinglish = isHinglish,
                modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp).padding(bottom = 20.dp)
            )
        }

        Spacer(modifier = Modifier.height(32.dp))
    }
}

@Composable
private fun CommunicationPurposeCard(
    purpose: CommunicationPurposeItem,
    isHinglish: Boolean,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.testTag("purpose_card_${purpose.id}"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(1.dp, Color(0xFFE2E8F0)),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(16.dp)
        ) {
            // Header: Number + Title + Subtitle
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier.size(36.dp).clip(CircleShape).background(PrimaryBlue),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = purpose.number,
                        color = Color.White,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (isHinglish) purpose.titleHi else if (isOdia) OdiaTranslations.getBilingualOdia(purpose.titleEn, purpose.titleHi) else purpose.titleEn,
                        fontSize = 16.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                    Text(
                        text = if (isHinglish) purpose.subtitleHi else if (isOdia) OdiaTranslations.getBilingualOdia(purpose.subtitleEn, purpose.subtitleHi) else purpose.subtitleEn,
                        fontSize = 12.sp,
                        color = PrimaryBlue,
                        fontWeight = FontWeight.Medium
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Brief description
            val purposeDesc = if (isHinglish) purpose.descriptionHi else if (isOdia) OdiaTranslations.getBilingualOdia(purpose.descriptionEn, purpose.descriptionHi) else purpose.descriptionEn
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = purposeDesc,
                    fontSize = 13.sp,
                    color = TextSecondary,
                    lineHeight = 18.sp,
                    modifier = Modifier.weight(1f).padding(end = 8.dp)
                )
                AudioSpeakerButton(
                    textToSpeak = purposeDesc,
                    tint = PrimaryBlue,
                    size = 28.dp,
                    iconSize = 15.dp,
                    testTag = "audio_modal_purpose_${purpose.id}"
                )
            }

            Spacer(modifier = Modifier.height(14.dp))
            HorizontalDivider(color = Color(0xFFF1F5F9))
            Spacer(modifier = Modifier.height(14.dp))

            // Modal Comparisons Header
            Text(
                text = if (isHinglish) "tulna aur udaharan (Modals Comparison)" else if (isOdia) OdiaTranslations.getBilingualOdia("Modals Comparison & Usage", "tulna aur udaharan (Modals Comparison)") else "Modals Comparison & Usage",
                fontSize = 13.5.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Render each comparison item
            purpose.comparisons.forEach { comparison ->
                ModalComparisonItemView(
                    comparison = comparison,
                    isHinglish = isHinglish,
                    modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)
                )
            }

            // Special Contrast Note (e.g. You don't have to go vs You mustn't go)
            if (purpose.specialContrast!= null) {
                Spacer(modifier = Modifier.height(4.dp))
                SpecialContrastCard(
                    contrast = purpose.specialContrast,
                    isHinglish = isHinglish,
                    modifier = Modifier.fillMaxWidth().padding(bottom = 14.dp)
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            // Quick Communication Tip Box
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFFFFBEB)
                ),
                border = BorderStroke(1.dp, Color(0xFFFDE68A))
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Icon(
                        imageVector = Icons.Default.Lightbulb,
                        contentDescription = "Tip",
                        tint = Color(0xFFD97706),
                        modifier = Modifier.size(20.dp).padding(top = 1.dp)
                    )

                    Spacer(modifier = Modifier.width(10.dp))

                    Column {
                        Text(
                            text = if (isHinglish) "Quick Communication Tip (batcheet ki tip)" else if (isOdia) OdiaTranslations.getBilingualOdia("Quick Communication Tip", "Quick Communication Tip (batcheet ki tip)") else "Quick Communication Tip",
                            fontSize = 12.5.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF92400E)
                        )

                        Spacer(modifier = Modifier.height(3.dp))

                        Text(
                            text = purpose.communicationTipEn,
                            fontSize = 12.5.sp,
                            color = Color(0xFF78350F),
                            lineHeight = 17.sp,
                            fontWeight = FontWeight.Normal
                        )

                        if (isHinglish) {
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = purpose.communicationTipHi,
                                fontSize = 12.sp,
                                color = Color(0xFF92400E),
                                lineHeight = 16.sp,
                                fontWeight = FontWeight.Medium
                            )
                        } else if (isOdia) {
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = OdiaTranslations.getBilingualOdia(purpose.communicationTipEn, purpose.communicationTipHi),
                                fontSize = 12.sp,
                                color = Color(0xFF92400E),
                                lineHeight = 16.sp,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ModalComparisonItemView(
    comparison: ModalUsageExample,
    isHinglish: Boolean,
    modifier: Modifier = Modifier
) {
    val (badgeBg, badgeText) = when (comparison.toneType) {
        ModalToneType.COMMON -> Color(0xFFDCFCE7) to Color(0xFF15803D)
        ModalToneType.POLITE -> Color(0xFFEDE9FE) to Color(0xFF6D28D9)
        ModalToneType.MORE_POLITE -> Color(0xFFDBEAFE) to Color(0xFF1D4ED8)
        ModalToneType.FORMAL -> Color(0xFFFEF3C7) to Color(0xFFB45309)
        ModalToneType.GENTLE -> Color(0xFFCCFBF1) to Color(0xFF0F766E)
        ModalToneType.STRONG -> Color(0xFFFEE2E2) to Color(0xFFB91C1C)
        ModalToneType.SPECIAL -> Color(0xFFF3E8FF) to Color(0xFF7E22CE)
    }

    Card(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFF8FAFC)
        ),
        border = BorderStroke(1.dp, Color(0xFFE2E8F0))
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(12.dp)
        ) {
            // Pattern header + Tone Label Badge
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = comparison.modalPattern,
                    fontSize = 14.5.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary,
                    modifier = Modifier.weight(1f, fill = false).padding(end = 8.dp)
                )

                Box(
                    modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(badgeBg).padding(horizontal = 8.dp, vertical = 3.dp)
                ) {
                    Text(
                        text = if (isHinglish) comparison.labelHi else if (isOdia) OdiaTranslations.getBilingualOdia(comparison.labelEn, comparison.labelHi) else comparison.labelEn,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = badgeText,
                        maxLines = 1
                    )
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            // Explanation
            Text(
                text = comparison.explanationEn,
                fontSize = 12.5.sp,
                color = TextSecondary,
                lineHeight = 17.sp
            )

            if (isHinglish) {
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = comparison.explanationHi,
                    fontSize = 12.sp,
                    color = TextMuted,
                    lineHeight = 16.sp
                )
            } else if (isOdia) {
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = OdiaTranslations.getBilingualOdia(comparison.explanationEn, comparison.explanationHi),
                    fontSize = 12.sp,
                    color = TextMuted,
                    lineHeight = 16.sp
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Examples list
            Column(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(Color.White).padding(horizontal = 10.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                comparison.examplesEn.forEachIndexed { index, exampleEn ->
                    val exampleHi = comparison.examplesHi.getOrNull(index) ?: ""
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.Top
                    ) {
                        Text(
                            text = "•",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = PrimaryBlue,
                            modifier = Modifier.padding(end = 6.dp)
                        )
                        Column {
                            Text(
                                text = "\"$exampleEn\"",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = TextPrimary
                            )
                            if (isHinglish && exampleHi.isNotEmpty()) {
                                Text(
                                    text = exampleHi,
                                    fontSize = 11.5.sp,
                                    color = TextMuted
                                )
                            } else if (isOdia && exampleHi.isNotEmpty()) {
                                Text(
                                    text = OdiaTranslations.getTranslation(exampleEn, exampleHi),
                                    fontSize = 11.5.sp,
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

@Composable
private fun SpecialContrastCard(
    contrast: SpecialContrastNote,
    isHinglish: Boolean,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFF1F5F9)
        ),
        border = BorderStroke(1.dp, Color(0xFFCBD5E1))
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.Info,
                    contentDescription = "Contrast",
                    tint = PrimaryBlue,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = if (isHinglish) contrast.titleHi else if (isOdia) OdiaTranslations.getBilingualOdia(contrast.titleEn, contrast.titleHi) else contrast.titleEn,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryBlue
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Item 1: Don't have to (Optional / Green-ish tint)
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFECFDF5)
                ),
                border = BorderStroke(1.dp, Color(0xFFA7F3D0))
            ) {
                Column(modifier = Modifier.padding(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "\"${contrast.item1En}\"",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF065F46),
                            modifier = Modifier.weight(1f, fill = false).padding(end = 6.dp)
                        )
                        Box(
                            modifier = Modifier.clip(RoundedCornerShape(4.dp)).background(Color(0xFFD1FAE5)).padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = if (isHinglish) "marjee hai (Optional)" else if (isOdia) OdiaTranslations.getBilingualOdia("OPTIONAL", "marjee hai (Optional)") else "OPTIONAL",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF047857),
                                maxLines = 1
                            )
                        }
                    }
                    if (isHinglish) {
                        Text(
                            text = contrast.item1Hi,
                            fontSize = 11.5.sp,
                            color = Color(0xFF047857)
                        )
                    } else if (isOdia) {
                        Text(
                            text = OdiaTranslations.getTranslation(contrast.item1En, contrast.item1Hi),
                            fontSize = 11.5.sp,
                            color = Color(0xFF047857)
                        )
                    }
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = if (isHinglish) contrast.item1MeaningHi else if (isOdia) OdiaTranslations.getBilingualOdia(contrast.item1MeaningEn, contrast.item1MeaningHi) else contrast.item1MeaningEn,
                        fontSize = 11.5.sp,
                        color = Color(0xFF064E3B),
                        fontWeight = FontWeight.Medium
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Item 2: Mustn't (Forbidden / Red-ish tint)
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFFEF2F2)
                ),
                border = BorderStroke(1.dp, Color(0xFFFECACA))
            ) {
                Column(modifier = Modifier.padding(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "\"${contrast.item2En}\"",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF991B1B),
                            modifier = Modifier.weight(1f, fill = false).padding(end = 6.dp)
                        )
                        Box(
                            modifier = Modifier.clip(RoundedCornerShape(4.dp)).background(Color(0xFFFEE2E2)).padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = if (isHinglish) "sakht mna (Forbidden)" else if (isOdia) OdiaTranslations.getBilingualOdia("FORBIDDEN", "sakht mna (Forbidden)") else "FORBIDDEN",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFFB91C1C),
                                maxLines = 1
                            )
                        }
                    }
                    if (isHinglish) {
                        Text(
                            text = contrast.item2Hi,
                            fontSize = 11.5.sp,
                            color = Color(0xFFB91C1C)
                        )
                    } else if (isOdia) {
                        Text(
                            text = OdiaTranslations.getTranslation(contrast.item2En, contrast.item2Hi),
                            fontSize = 11.5.sp,
                            color = Color(0xFFB91C1C)
                        )
                    }
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = if (isHinglish) contrast.item2MeaningHi else if (isOdia) OdiaTranslations.getBilingualOdia(contrast.item2MeaningEn, contrast.item2MeaningHi) else contrast.item2MeaningEn,
                        fontSize = 11.5.sp,
                        color = Color(0xFF7F1D1D),
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }
}

private data class AnswerRecord(
    val question: ModalPracticeQuestion,
    val selectedOptionIndex: Int,
    val isCorrect: Boolean
)

private data class ScoreToneFeedback(
    val bgColor: Color,
    val textColor: Color,
    val headlineEn: String,
    val headlineHi: String
)

@Composable
private fun ModalsPartCContent(
    isHinglish: Boolean
) {
    var selectedCategory by remember { mutableStateOf("mixed") }
    var questions by remember(selectedCategory) {
        mutableStateOf(ModalsPracticeRepository.getQuestionsForCategory(selectedCategory, count = 10))
    }
    var currentIndex by remember(selectedCategory, questions) { mutableStateOf(0) }
    var selectedOptionIndex by remember(currentIndex, selectedCategory, questions) { mutableStateOf<Int?>(null) }
    var score by remember(selectedCategory, questions) { mutableStateOf(0) }
    var isQuizCompleted by remember(selectedCategory, questions) { mutableStateOf(false) }
    var answeredRecords by remember(selectedCategory, questions) {
        mutableStateOf(listOf<AnswerRecord>())
    }
    var showMistakesOnly by remember(selectedCategory, questions) { mutableStateOf(false) }

    val categories = listOf(
        "mixed" to ("Mixed (Sabhi 11)" to "Mixed (All 11)"),
        "can" to ("Can (Ability/Ask)" to "Can"),
        "could" to ("Could (Polite/Past)" to "Could"),
        "may" to ("May (Formal/Chance)" to "May"),
        "might" to ("Might (Uncertain)" to "Might"),
        "will" to ("Will (Promise/Plan)" to "Will"),
        "would" to ("Would (Polite/Offer)" to "Would"),
        "shall" to ("Shall (Suggestion)" to "Shall"),
        "should" to ("Should (Advice)" to "Should"),
        "must" to ("Must (Urgent/Law)" to "Must"),
        "have_to" to ("Have to (Necessity)" to "Have to"),
        "ought_to" to ("Ought to (Duty)" to "Ought to")
    )

    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(scrollState).padding(horizontal = 16.dp, vertical = 14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Hero Card
        Card(
            modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp).testTag("modals_part_c_hero_card"),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFFEFF6FF)
            ),
            border = BorderStroke(1.dp, Color(0xFFBFDBFE))
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier.size(46.dp).clip(CircleShape).background(PrimaryBlue),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.ChatBubbleOutline,
                        contentDescription = "Practice",
                        tint = Color.White,
                        modifier = Modifier.size(24.dp)
                    )
                }

                Spacer(modifier = Modifier.width(14.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = if (isHinglish) "Part C • dainik batcheet abhyas" else if (isOdia) OdiaTranslations.getBilingualOdia("Part C • Daily Communication Practice", "Part C • dainik batcheet abhyas") else "Part C • Daily Communication Practice",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = PrimaryBlue,
                            modifier = Modifier.weight(1f, fill = false).padding(end = 6.dp)
                        )
                        Box(
                            modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(PrimaryBlue.copy(alpha = 0.15f)).padding(horizontal = 8.dp, vertical = 3.dp)
                        ) {
                            Text(
                                text = "10 Questions",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = PrimaryBlue,
                                maxLines = 1
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(3.dp))

                    Text(
                        text = if (isHinglish) "dukaan, office, college, safar aur doston ke saath batcheet ki 10 daynamik chunautiyon ka abhyas karein." else if (isOdia) OdiaTranslations.getBilingualOdia("Test real-life communicative intuition across workplace, dining, travel, and casual scenarios.", "dukaan, office, college, safar aur doston ke saath batcheet ki 10 daynamik chunautiyon ka abhyas karein.") else "Test real-life communicative intuition across workplace, dining, travel, and casual scenarios.",
                        fontSize = 12.5.sp,
                        color = TextSecondary,
                        lineHeight = 17.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Horizontal Category Filter Chips
        Row(
            modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp).horizontalScroll(rememberScrollState()).padding(vertical = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            categories.forEach { (catId, labels) ->
                val (labelHi, labelEn) = labels
                ModalFilterChip(
                    text = if (isHinglish) labelHi else if (isOdia) OdiaTranslations.getBilingualOdia(labelEn, labelHi) else labelEn,
                    isSelected = selectedCategory == catId,
                    onClick = {
                        if (selectedCategory!= catId) {
                            selectedCategory = catId
                            questions = ModalsPracticeRepository.getQuestionsForCategory(catId, count = 10)
                            currentIndex = 0
                            selectedOptionIndex = null
                            score = 0
                            isQuizCompleted = false
                            answeredRecords = emptyList()
                            showMistakesOnly = false
                        }
                    }
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        if (questions.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxWidth().padding(32.dp),
                contentAlignment = Alignment.Center
            ) {
                Text("No questions found for this category.", color = TextMuted)
            }
        } else if (!isQuizCompleted) {
            val currentQ = questions.getOrNull(currentIndex)?: questions[0]
            val isAnswered = selectedOptionIndex!= null

            Card(
                modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp).testTag("practice_active_card"),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, Color(0xFFE2E8F0)),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(16.dp)
                ) {
                    // Header: Question counter & Linear Progress
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = if (isHinglish) "prashn ${currentIndex + 1} / ${questions.size}" else if (isOdia) OdiaTranslations.getBilingualOdia("Question ${currentIndex + 1} of ${questions.size}", "prashn ${currentIndex + 1} / ${questions.size}") else "Question ${currentIndex + 1} of ${questions.size}",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = PrimaryBlue
                        )

                        Box(
                            modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(Color(0xFFFEF3C7)).padding(horizontal = 8.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = if (isHinglish) currentQ.scenarioTypeHi else if (isOdia) OdiaTranslations.getBilingualOdia(currentQ.scenarioType, currentQ.scenarioTypeHi) else currentQ.scenarioType,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color(0xFFB45309)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    LinearProgressIndicator(
                        progress = { (currentIndex + 1) / questions.size.toFloat() },
                        modifier = Modifier.fillMaxWidth().height(6.dp).clip(RoundedCornerShape(3.dp)),
                        color = PrimaryBlue,
                        trackColor = Color(0xFFE2E8F0)
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    // Real-Life Situation Card
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(10.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFF8FAFC)),
                        border = BorderStroke(1.dp, Color(0xFFE2E8F0))
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                text = if (isHinglish) "sthiti (Situation Context):" else if (isOdia) OdiaTranslations.getBilingualOdia("Situation Context:", "sthiti (Situation Context):") else "Situation Context:",
                                fontSize = 11.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = TextMuted
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = currentQ.situationContextEn,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Medium,
                                color = TextPrimary,
                                lineHeight = 18.sp
                            )
                            if (isHinglish && currentQ.situationContextHi.isNotEmpty()) {
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = currentQ.situationContextHi,
                                    fontSize = 12.sp,
                                    color = TextMuted,
                                    lineHeight = 16.sp
                                )
                            } else if (isOdia && currentQ.situationContextHi.isNotEmpty()) {
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = OdiaTranslations.getBilingualOdia(currentQ.situationContextEn, currentQ.situationContextHi),
                                    fontSize = 12.sp,
                                    color = TextMuted,
                                    lineHeight = 16.sp
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // Main Dialogue / Sentence Prompt
                    Text(
                        text = currentQ.questionEn,
                        fontSize = 16.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary,
                        lineHeight = 23.sp
                    )

                    if (isHinglish && currentQ.questionHi.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = currentQ.questionHi,
                            fontSize = 13.sp,
                            color = TextSecondary,
                            lineHeight = 18.sp
                        )
                    } else if (isOdia && currentQ.questionHi.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = OdiaTranslations.getTranslation(currentQ.questionEn, currentQ.questionHi),
                            fontSize = 13.sp,
                            color = TextSecondary,
                            lineHeight = 18.sp
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Options A, B, C, D
                    currentQ.options.forEachIndexed { optIndex, optionText ->
                        val isSelected = selectedOptionIndex == optIndex
                        val isCorrectOpt = currentQ.correctIndex == optIndex

                        val (containerBg, borderCol, textCol) = when {!isAnswered -> Triple(Color(0xFFF8FAFC), Color(0xFFE2E8F0), TextPrimary)
                            isCorrectOpt -> Triple(Color(0xFFDCFCE7), Color(0xFF86EFAC), Color(0xFF15803D))
                            isSelected &&!isCorrectOpt -> Triple(Color(0xFFFEE2E2), Color(0xFFFCA5A5), Color(0xFFB91C1C))
                            else -> Triple(Color(0xFFF8FAFC).copy(alpha = 0.5f), Color(0xFFE2E8F0).copy(alpha = 0.5f), TextMuted)
                        }

                        Card(
                            modifier = Modifier.fillMaxWidth().padding(vertical = 5.dp).clip(RoundedCornerShape(12.dp)).clickable(enabled =!isAnswered) {
                                    selectedOptionIndex = optIndex
                                    val isCorrect = optIndex == currentQ.correctIndex
                                    if (isCorrect) score += 1
                                    answeredRecords = answeredRecords + AnswerRecord(
                                        question = currentQ,
                                        selectedOptionIndex = optIndex,
                                        isCorrect = isCorrect
                                    )
                                }.testTag("option_card_${optIndex}"),
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(containerColor = containerBg),
                            border = BorderStroke(1.dp, borderCol)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier.size(28.dp).clip(CircleShape).background(
                                            when {
                                                isAnswered && isCorrectOpt -> Color(0xFF16A34A)
                                                isAnswered && isSelected &&!isCorrectOpt -> Color(0xFFDC2626)
                                                else -> Color(0xFFE2E8F0)
                                            }
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    val letter = ('A' + optIndex).toString()
                                    if (isAnswered && isCorrectOpt) {
                                        Icon(Icons.Default.Check, contentDescription = "Correct", tint = Color.White, modifier = Modifier.size(16.dp))
                                    } else if (isAnswered && isSelected &&!isCorrectOpt) {
                                        Icon(Icons.Default.Close, contentDescription = "Wrong", tint = Color.White, modifier = Modifier.size(16.dp))
                                    } else {
                                        Text(letter, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                                    }
                                }

                                Spacer(modifier = Modifier.width(12.dp))

                                Text(
                                    text = optionText,
                                    fontSize = 15.sp,
                                    fontWeight = if (isSelected || (isAnswered && isCorrectOpt)) FontWeight.Bold else FontWeight.Medium,
                                    color = textCol,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }

                    // Explanation Box (Shown immediately upon answering)
                    if (isAnswered) {
                        val isCorrect = selectedOptionIndex == currentQ.correctIndex
                        Spacer(modifier = Modifier.height(14.dp))

                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = if (isCorrect) Color(0xFFF0FDF4) else Color(0xFFFEF2F2)
                            ),
                            border = BorderStroke(1.dp, if (isCorrect) Color(0xFFBBF7D0) else Color(0xFFFECACA))
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = if (isCorrect) Icons.Default.CheckCircle else Icons.Default.Cancel,
                                        contentDescription = if (isCorrect) "Correct" else "Incorrect",
                                        tint = if (isCorrect) Color(0xFF16A34A) else Color(0xFFDC2626),
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = if (isCorrect) {
                                            if (isHinglish) "shandar! sahi jawab" else if (isOdia) OdiaTranslations.getBilingualOdia("Correct Answer!", "shandar! sahi jawab") else "Correct Answer!"
                                        } else {
                                            val correctWord = currentQ.options[currentQ.correctIndex]
                                            if (isHinglish) "sahi uttar: $correctWord" else if (isOdia) OdiaTranslations.getBilingualOdia("Correct Answer: $correctWord", "sahi uttar: $correctWord") else "Correct Answer: $correctWord"
                                        },
                                        fontSize = 13.5.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (isCorrect) Color(0xFF15803D) else Color(0xFFB91C1C)
                                    )
                                }

                                Spacer(modifier = Modifier.height(6.dp))

                                Text(
                                    text = currentQ.explanationEn,
                                    fontSize = 12.5.sp,
                                    color = TextPrimary,
                                    lineHeight = 17.sp
                                )

                                if (isHinglish && currentQ.explanationHi.isNotEmpty()) {
                                    Spacer(modifier = Modifier.height(3.dp))
                                    Text(
                                        text = currentQ.explanationHi,
                                        fontSize = 12.sp,
                                        color = TextSecondary,
                                        lineHeight = 16.sp
                                    )
                                } else if (isOdia && currentQ.explanationHi.isNotEmpty()) {
                                    Spacer(modifier = Modifier.height(3.dp))
                                    Text(
                                        text = OdiaTranslations.getBilingualOdia(currentQ.explanationEn, currentQ.explanationHi),
                                        fontSize = 12.sp,
                                        color = TextSecondary,
                                        lineHeight = 16.sp
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        // Next Question / Finish Button
                        Button(
                            onClick = {
                                if (currentIndex + 1 < questions.size) {
                                    currentIndex += 1
                                    selectedOptionIndex = null
                                } else {
                                    isQuizCompleted = true
                                }
                            },
                            modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp).testTag("practice_next_button"),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue)
                        ) {
                            Text(
                                text = if (currentIndex + 1 < questions.size) {
                                    if (isHinglish) "agla prashn (Next Question) →" else if (isOdia) OdiaTranslations.getBilingualOdia("Next Question →", "agla prashn (Next Question) →") else "Next Question →"
                                } else {
                                    if (isHinglish) "prinam dekhen (See Results) 🏆" else if (isOdia) OdiaTranslations.getBilingualOdia("See Final Results 🏆", "prinam dekhen (See Results) 🏆") else "See Final Results 🏆"
                                },
                                fontSize = 14.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                    }
                }
            }
        } else {
            // Results & Review Screen (After Q10)
            QuizResultsView(
                score = score,
                totalQuestions = questions.size,
                answeredRecords = answeredRecords,
                isHinglish = isHinglish,
                showMistakesOnly = showMistakesOnly,
                onToggleMistakes = { showMistakesOnly =!showMistakesOnly },
                onTryAgain = {
                    questions = ModalsPracticeRepository.getQuestionsForCategory(selectedCategory, count = 10)
                    currentIndex = 0
                    selectedOptionIndex = null
                    score = 0
                    isQuizCompleted = false
                    answeredRecords = emptyList()
                    showMistakesOnly = false
                },
                modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp)
            )
        }

        Spacer(modifier = Modifier.height(32.dp))
    }
}

@Composable
private fun QuizResultsView(
    score: Int,
    totalQuestions: Int,
    answeredRecords: List<AnswerRecord>,
    isHinglish: Boolean,
    showMistakesOnly: Boolean,
    onToggleMistakes: () -> Unit,
    onTryAgain: () -> Unit,
    modifier: Modifier = Modifier
) {
    val percentage = if (totalQuestions > 0) ((score.toFloat() / totalQuestions.toFloat()) * 100).toInt() else 0
    val mistakesCount = totalQuestions - score

    val feedback = when {
        percentage >= 90 -> ScoreToneFeedback(
            bgColor = Color(0xFFDCFCE7),
            textColor = Color(0xFF15803D),
            headlineEn = "Outstanding Communicator!",
            headlineHi = "adbhut! Aapki English batcheet ki pakad bohot majboot hai."
        )
        percentage >= 70 -> ScoreToneFeedback(
            bgColor = Color(0xFFDBEAFE),
            textColor = Color(0xFF1D4ED8),
            headlineEn = "Great Performance!",
            headlineHi = "shandar! Aap rozamarra ki pristhitiyon mein sahi Modals chun rahe hain."
        )
        percentage >= 50 -> ScoreToneFeedback(
            bgColor = Color(0xFFFEF3C7),
            textColor = Color(0xFFB45309),
            headlineEn = "Good Effort!",
            headlineHi = "achha pryas! thoda aur abhyas karne se aatmvishvas badhega."
        )
        else -> ScoreToneFeedback(
            bgColor = Color(0xFFFEE2E2),
            textColor = Color(0xFFB91C1C),
            headlineEn = "Keep Practicing!",
            headlineHi = "abhyas jaree rakhein! Part A aur Part B ke udaharan dobara dekhen."
        )
    }

    Column(modifier = modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        // Result Score Card
        Card(
            modifier = Modifier.fillMaxWidth().testTag("practice_results_card"),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, Color(0xFFE2E8F0)),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth().padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier.size(64.dp).clip(CircleShape).background(feedback.bgColor),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.EmojiEvents,
                        contentDescription = "Trophy",
                        tint = feedback.textColor,
                        modifier = Modifier.size(36.dp)
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = if (isHinglish) feedback.headlineHi else if (isOdia) OdiaTranslations.getBilingualOdia(feedback.headlineEn, feedback.headlineHi) else feedback.headlineEn,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "$score / $totalQuestions Correct ($percentage%)",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = feedback.textColor
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Score Stat Pills
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    ResultStatPill(
                        label = if (isHinglish) "kul prashn" else if (isOdia) OdiaTranslations.getBilingualOdia("Questions", "kul prashn") else "Questions",
                        value = "$totalQuestions",
                        color = PrimaryBlue
                    )
                    ResultStatPill(
                        label = if (isHinglish) "sahi (Correct)" else if (isOdia) OdiaTranslations.getBilingualOdia("Correct", "sahi (Correct)") else "Correct",
                        value = "$score",
                        color = Color(0xFF16A34A)
                    )
                    ResultStatPill(
                        label = if (isHinglish) "galat (Mistakes)" else if (isOdia) OdiaTranslations.getBilingualOdia("Mistakes", "galat (Mistakes)") else "Mistakes",
                        value = "$mistakesCount",
                        color = if (mistakesCount > 0) Color(0xFFDC2626) else TextMuted
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Action Buttons
                Button(
                    onClick = onTryAgain,
                    modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp).testTag("practice_try_again_button"),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue)
                ) {
                    Icon(
                        imageVector = Icons.Default.Refresh,
                        contentDescription = "Try Again",
                        tint = Color.White,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (isHinglish) "Try Again (naye 10 prashn)" else if (isOdia) OdiaTranslations.getBilingualOdia("Try Again (New 10 Questions)", "Try Again (naye 10 prashn)") else "Try Again (New 10 Questions)",
                        fontSize = 14.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }

                if (mistakesCount > 0) {
                    Spacer(modifier = Modifier.height(10.dp))
                    OutlinedButton(
                        onClick = onToggleMistakes,
                        modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp).testTag("practice_review_mistakes_button"),
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, Color(0xFFCBD5E1))
                    ) {
                        Text(
                            text = if (showMistakesOnly) {
                                if (isHinglish) "galtiyan chhupaen (Hide Mistakes)" else if (isOdia) OdiaTranslations.getBilingualOdia("Hide Mistakes Review", "galtiyan chhupaen (Hide Mistakes)") else "Hide Mistakes Review"
                            } else {
                                if (isHinglish) "galtiyan dekhen ($mistakesCount Mistakes)" else if (isOdia) OdiaTranslations.getBilingualOdia("Review $mistakesCount Mistakes", "galtiyan dekhen ($mistakesCount Mistakes)") else "Review $mistakesCount Mistakes"
                            },
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = PrimaryBlue
                        )
                    }
                }
            }
        }

        // Mistakes Review List
        if (showMistakesOnly && mistakesCount > 0) {
            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = if (isHinglish) "galtiyon ka vishleshan (Mistakes Review)" else if (isOdia) OdiaTranslations.getBilingualOdia("Mistakes Review & Explanations", "galtiyon ka vishleshan (Mistakes Review)") else "Mistakes Review & Explanations",
                fontSize = 14.5.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary,
                modifier = Modifier.fillMaxWidth().padding(horizontal = 4.dp)
            )

            Spacer(modifier = Modifier.height(8.dp))

            answeredRecords.filter {!it.isCorrect }.forEachIndexed { idx, record ->
                Card(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF7ED)),
                    border = BorderStroke(1.dp, Color(0xFFFED7AA))
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = "Mistake #${idx + 1} • ${record.question.scenarioType}",
                            fontSize = 11.5.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFFC2410C)
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = record.question.questionEn,
                            fontSize = 14.5.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = if (isHinglish) "Aapka uttar: " else if (isOdia) OdiaTranslations.getBilingualOdia("Your answer: ", "Aapka uttar: ") else "Your answer: ",
                                fontSize = 12.sp,
                                color = TextMuted
                            )
                            Text(
                                text = record.question.options.getOrNull(record.selectedOptionIndex)?: "",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFFDC2626)
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Text(
                                text = if (isHinglish) "sahi uttar: " else if (isOdia) OdiaTranslations.getBilingualOdia("Correct: ", "sahi uttar: ") else "Correct: ",
                                fontSize = 12.sp,
                                color = TextMuted
                            )
                            Text(
                                text = record.question.options[record.question.correctIndex],
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF16A34A)
                            )
                        }

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = record.question.explanationEn,
                            fontSize = 12.sp,
                            color = TextSecondary,
                            lineHeight = 16.sp
                        )

                        if (isHinglish && record.question.explanationHi.isNotEmpty()) {
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = record.question.explanationHi,
                                fontSize = 11.5.sp,
                                color = TextMuted,
                                lineHeight = 15.sp
                            )
                        } else if (isOdia && record.question.explanationHi.isNotEmpty()) {
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = OdiaTranslations.getBilingualOdia(record.question.explanationEn, record.question.explanationHi),
                                fontSize = 11.5.sp,
                                color = TextMuted,
                                lineHeight = 15.sp
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ResultStatPill(
    label: String,
    value: String,
    color: Color
) {
    Card(
        shape = RoundedCornerShape(10.dp),
        colors = CardDefaults.cardColors(containerColor = color.copy(alpha = 0.08f)),
        border = BorderStroke(1.dp, color.copy(alpha = 0.2f))
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = value, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = color)
            Text(text = label, fontSize = 11.sp, color = TextMuted)
        }
    }
}

