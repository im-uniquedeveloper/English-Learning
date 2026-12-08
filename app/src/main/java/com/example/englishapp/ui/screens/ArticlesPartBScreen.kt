package com.example.englishapp.ui.screens

import com.example.englishapp.data.isOdia

import com.example.englishapp.data.LanguageMode

import com.example.englishapp.data.OdiaTranslations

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
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.CompareArrows
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.Filter1
import androidx.compose.material.icons.filled.Hearing
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.TableChart
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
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
import com.example.englishapp.data.ArticlesPartBData
import com.example.englishapp.data.DetailedComparisonItem
import com.example.englishapp.data.PartBMistakeItem
import com.example.englishapp.data.ProfessionItem
import com.example.englishapp.data.SoundMatrixCategory
import com.example.englishapp.data.SoundMatrixItem
import com.example.englishapp.data.TheMasterCategory
import com.example.englishapp.data.ZeroArticleDeepCategory
import com.example.englishapp.ui.theme.PrimaryBlue
import com.example.englishapp.ui.theme.PrimaryBlueLight
import com.example.englishapp.ui.theme.PrimaryContainer
import com.example.englishapp.ui.theme.TextMuted
import com.example.englishapp.ui.theme.TextPrimary
import com.example.englishapp.ui.theme.TextSecondary

enum class ArticlePartBSubFilter {
    ALL,
    SEC_1_SOUNDS_AND_JOBS,
    SEC_2_THE_MASTER,
    SEC_3_ZERO_ARTICLE_DEEP,
    SEC_4_DETAILED_COMPARISONS,
    SEC_5_MISTAKES_DASHBOARD
}

@Composable
fun ArticlesPartBContent(
    isHinglish: Boolean,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()
    var selectedSubFilter by remember { mutableStateOf(ArticlePartBSubFilter.ALL) }

    Column(
        modifier = modifier.fillMaxSize().verticalScroll(scrollState).padding(horizontal = 16.dp, vertical = 14.dp)
    ) {
        // Hero Intro Card for Part B
        ArticlesPartBHeroCard(isHinglish = isHinglish)

        Spacer(modifier = Modifier.height(14.dp))

        // Sub-filter Navigation Chips
        Text(
            text = if (isHinglish) "Part B khand chunen (Select Section):" else if (isOdia) OdiaTranslations.getBilingualOdia("Explore Part B Sections:", "Part B khand chunen (Select Section):") else "Explore Part B Sections:",
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = TextSecondary
        )

        Spacer(modifier = Modifier.height(6.dp))

        Row(
            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            ArticlePartBFilterChip(
                title = if (isHinglish) "Sabhi khand (All 5)" else if (isOdia) OdiaTranslations.getBilingualOdia("All Sections", "Sabhi khand (All 5)") else "All Sections",
                isSelected = selectedSubFilter == ArticlePartBSubFilter.ALL,
                onClick = { selectedSubFilter = ArticlePartBSubFilter.ALL },
                activeColor = PrimaryBlue,
                testTag = "filter_part_b_all"
            )

            ArticlePartBFilterChip(
                title = if (isHinglish) "khand 1: A vs AN & dhvniyan" else if (isOdia) OdiaTranslations.getBilingualOdia("Sec 1: Sounds & Jobs", "khand 1: A vs AN & dhvniyan") else "Sec 1: Sounds & Jobs",
                isSelected = selectedSubFilter == ArticlePartBSubFilter.SEC_1_SOUNDS_AND_JOBS,
                onClick = { selectedSubFilter = ArticlePartBSubFilter.SEC_1_SOUNDS_AND_JOBS },
                activeColor = Color(0xFF0D9488),
                testTag = "filter_part_b_sec_1"
            )

            ArticlePartBFilterChip(
                title = if (isHinglish) "khand 2: THE mastar" else if (isOdia) OdiaTranslations.getBilingualOdia("Sec 2: The Master", "khand 2: THE mastar") else "Sec 2: The Master",
                isSelected = selectedSubFilter == ArticlePartBSubFilter.SEC_2_THE_MASTER,
                onClick = { selectedSubFilter = ArticlePartBSubFilter.SEC_2_THE_MASTER },
                activeColor = Color(0xFF2563EB),
                testTag = "filter_part_b_sec_2"
            )

            ArticlePartBFilterChip(
                title = if (isHinglish) "khand 3: No Article niyam" else if (isOdia) OdiaTranslations.getBilingualOdia("Sec 3: Zero Article", "khand 3: No Article niyam") else "Sec 3: Zero Article",
                isSelected = selectedSubFilter == ArticlePartBSubFilter.SEC_3_ZERO_ARTICLE_DEEP,
                onClick = { selectedSubFilter = ArticlePartBSubFilter.SEC_3_ZERO_ARTICLE_DEEP },
                activeColor = Color(0xFF7C3AED),
                testTag = "filter_part_b_sec_3"
            )

            ArticlePartBFilterChip(
                title = if (isHinglish) "khand 4: vistrit tulnaen" else if (isOdia) OdiaTranslations.getBilingualOdia("Sec 4: Comparisons", "khand 4: vistrit tulnaen") else "Sec 4: Comparisons",
                isSelected = selectedSubFilter == ArticlePartBSubFilter.SEC_4_DETAILED_COMPARISONS,
                onClick = { selectedSubFilter = ArticlePartBSubFilter.SEC_4_DETAILED_COMPARISONS },
                activeColor = Color(0xFFD97706),
                testTag = "filter_part_b_sec_4"
            )

            ArticlePartBFilterChip(
                title = if (isHinglish) "khand 5: 12 aam galtiyan" else if (isOdia) OdiaTranslations.getBilingualOdia("Sec 5: 12 Mistakes", "khand 5: 12 aam galtiyan") else "Sec 5: 12 Mistakes",
                isSelected = selectedSubFilter == ArticlePartBSubFilter.SEC_5_MISTAKES_DASHBOARD,
                onClick = { selectedSubFilter = ArticlePartBSubFilter.SEC_5_MISTAKES_DASHBOARD },
                activeColor = Color(0xFFDC2626),
                testTag = "filter_part_b_sec_5"
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // ══════════════════════════════════════════════════════════════════════
        // SECTION 1: A vs AN – SOUND MATRIX & PROFESSIONS
        // ══════════════════════════════════════════════════════════════════════
        if (selectedSubFilter == ArticlePartBSubFilter.ALL || selectedSubFilter == ArticlePartBSubFilter.SEC_1_SOUNDS_AND_JOBS) {
            PartBSection1Content(isHinglish = isHinglish)
            Spacer(modifier = Modifier.height(20.dp))
        }

        // ══════════════════════════════════════════════════════════════════════
        // SECTION 2: THE – SPECIFICITY, 2ND MENTION, SUPERLATIVES, ORDINALS
        // ══════════════════════════════════════════════════════════════════════
        if (selectedSubFilter == ArticlePartBSubFilter.ALL || selectedSubFilter == ArticlePartBSubFilter.SEC_2_THE_MASTER) {
            PartBSection2Content(isHinglish = isHinglish)
            Spacer(modifier = Modifier.height(20.dp))
        }

        // ══════════════════════════════════════════════════════════════════════
        // SECTION 3: NO ARTICLE (ZERO ARTICLE Ø) DEEP DIVE
        // ══════════════════════════════════════════════════════════════════════
        if (selectedSubFilter == ArticlePartBSubFilter.ALL || selectedSubFilter == ArticlePartBSubFilter.SEC_3_ZERO_ARTICLE_DEEP) {
            PartBSection3Content(isHinglish = isHinglish)
            Spacer(modifier = Modifier.height(20.dp))
        }

        // ══════════════════════════════════════════════════════════════════════
        // SECTION 4: IN-DEPTH REAL-LIFE COMPARISONS (A vs THE vs Ø)
        // ══════════════════════════════════════════════════════════════════════
        if (selectedSubFilter == ArticlePartBSubFilter.ALL || selectedSubFilter == ArticlePartBSubFilter.SEC_4_DETAILED_COMPARISONS) {
            PartBSection4Content(isHinglish = isHinglish)
            Spacer(modifier = Modifier.height(20.dp))
        }

        // ══════════════════════════════════════════════════════════════════════
        // SECTION 5: COMMON MISTAKES DASHBOARD (12 High-Frequency Cases)
        // ══════════════════════════════════════════════════════════════════════
        if (selectedSubFilter == ArticlePartBSubFilter.ALL || selectedSubFilter == ArticlePartBSubFilter.SEC_5_MISTAKES_DASHBOARD) {
            PartBSection5Content(isHinglish = isHinglish)
            Spacer(modifier = Modifier.height(20.dp))
        }

        // Quick Master Reference Table
        PartBQuickMasterCheatSheet(isHinglish = isHinglish)

        Spacer(modifier = Modifier.height(30.dp))
    }
}

// ══════════════════════════════════════════════════════════════════════════════
// PART B HERO INTRO CARD
// ══════════════════════════════════════════════════════════════════════════════
@Composable
private fun ArticlesPartBHeroCard(isHinglish: Boolean) {
    Card(
        modifier = Modifier.fillMaxWidth().testTag("articles_part_b_hero_card"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF0F172A)
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Top Badge Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Box(
                    modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(Color(0xFF334155)).padding(horizontal = 8.dp, vertical = 3.dp)
                ) {
                    Text(
                        text = if (isHinglish) "Part B • vistrit upyog & dharaprvah bolchal" else if (isOdia) OdiaTranslations.getBilingualOdia("PART B • DETAILED USAGE & COMMUNICATION", "Part B • vistrit upyog & dharaprvah bolchal") else "PART B • DETAILED USAGE & COMMUNICATION",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF38BDF8),
                        letterSpacing = 0.5.sp
                    )
                }

                Box(
                    modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(Color(0xFF1E293B)).padding(horizontal = 8.dp, vertical = 3.dp)
                ) {
                    Text(
                        text = if (isHinglish) "Beginner → Intermediate" else if (isOdia) OdiaTranslations.getBilingualOdia("Level: Practical Fluency", "Beginner → Intermediate") else "Level: Practical Fluency",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color(0xFF94A3B8)
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier.size(36.dp).clip(CircleShape).background(Color(0xFF38BDF8)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.AutoAwesome,
                        contentDescription = null,
                        tint = Color(0xFF0F172A),
                        modifier = Modifier.size(20.dp)
                    )
                }

                Spacer(modifier = Modifier.width(10.dp))

                Column {
                    Text(
                        text = if (isHinglish) "Articles ki sookshm bareekiyan aur sahi uchcharan" else if (isOdia) OdiaTranslations.getBilingualOdia("Mastering Articles in Real English", "Articles ki sookshm bareekiyan aur sahi uchcharan") else "Mastering Articles in Real English",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Text(
                        text = if (isHinglish) "dhvniyon ka achook niyam, naukriyon ke naam, aur sandarbh" else if (isOdia) OdiaTranslations.getBilingualOdia("Phonetic sounds, job titles, superlatives & clear contrasts", "dhvniyon ka achook niyam, naukriyon ke naam, aur sandarbh") else "Phonetic sounds, job titles, superlatives & clear contrasts",
                        fontSize = 12.sp,
                        color = Color(0xFF94A3B8)
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = if (isHinglish) {
                "Part B mein Aap seekhenge ki speling ke dhokhe se kaise bchen (jaise 'an hour' aur 'a university'), naukriyon ke saath Articles kyon zaroori hain, Superlatives & Ordinals ke saath 'THE' ka niyam, aur 12 sabse aam galtiyan jinhen bolne mein turant sudharna hai."
            } else if (isOdia) {
                OdiaTranslations.getBilingualOdia("In Part B, dive into the exact phonetic sound rules (e.g. 'an hour' vs 'a university'), mandatory articles for professions, narrative storytelling transitions with 'THE', ordinal positions, and 12 high-frequency fixes.", "Part B mein Aap seekhenge ki speling ke dhokhe se kaise bchen (jaise 'an hour' aur 'a university'), naukriyon ke saath Articles kyon zaroori hain, Superlatives & Ordinals ke saath 'THE' ka niyam, aur 12 sabse aam galtiyan jinhen bolne mein turant sudharna hai.")
            } else {
                "In Part B, dive into the exact phonetic sound rules (e.g. 'an hour' vs 'a university'), mandatory articles for professions, narrative storytelling transitions with 'THE', ordinal positions, and 12 high-frequency fixes."
            },
                fontSize = 12.5.sp,
                lineHeight = 18.sp,
                color = Color(0xFFCBD5E1)
            )
        }
    }
}

// ══════════════════════════════════════════════════════════════════════════════
// SECTION 1: A vs AN – SOUND MATRIX & PROFESSIONS
// ══════════════════════════════════════════════════════════════════════════
@Composable
private fun PartBSection1Content(isHinglish: Boolean) {
    Column(modifier = Modifier.fillMaxWidth()) {
        // Section Banner
        PartBSectionBanner(
            sectionNumber = "1",
            title = if (isHinglish) "A vs AN: dhvniyon ka chart & pesha (Professions)" else if (isOdia) OdiaTranslations.getBilingualOdia("Section 1: A vs AN & Professions", "A vs AN: dhvniyon ka chart & pesha (Professions)") else "Section 1: A vs AN & Professions",
            subtitle = if (isHinglish) "Vowel Sounds bnam Consonant Sounds ke saath dher sare udaharan" else if (isOdia) OdiaTranslations.getBilingualOdia("Phonetic Sounds, Exceptions, and Mandatory Articles for Jobs", "Vowel Sounds bnam Consonant Sounds ke saath dher sare udaharan") else "Phonetic Sounds, Exceptions, and Mandatory Articles for Jobs",
            themeColor = Color(0xFF0D9488),
            themeBg = Color(0xFFF0FDFA),
            icon = Icons.Default.Hearing
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Sound Rules: Vowel sounds and Consonant sounds boxes
        ArticlesPartBData.soundMatrixCategories.forEach { category ->
            SoundMatrixCategoryCard(category = category, isHinglish = isHinglish)
            Spacer(modifier = Modifier.height(12.dp))
        }

        // PROFESSIONS SPOTLIGHT CARD
        Card(
            modifier = Modifier.fillMaxWidth().testTag("professions_spotlight_card"),
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.5.dp, Color(0xFF2563EB).copy(alpha = 0.35f))
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier.size(28.dp).clip(CircleShape).background(Color(0xFF2563EB)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Work,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(16.dp)
                            )
                        }

                        Spacer(modifier = Modifier.width(8.dp))

                        Column {
                            Text(
                                text = if (isHinglish) "pesha aur naukree (Professions Rule)" else if (isOdia) OdiaTranslations.getBilingualOdia("Professions & Occupations Rule", "pesha aur naukree (Professions Rule)") else "Professions & Occupations Rule",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF1E40AF)
                            )
                            Text(
                                text = if (isHinglish) "ekavachan pad se pehle A/AN lgana 100% anivary hai" else if (isOdia) OdiaTranslations.getBilingualOdia("Mandatory A/AN before singular job titles", "ekavachan pad se pehle A/AN lgana 100% anivary hai") else "Mandatory A/AN before singular job titles",
                                fontSize = 11.sp,
                                color = TextSecondary
                            )
                        }
                    }

                    Box(
                        modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(Color(0xFFEFF6FF)).padding(horizontal = 6.dp, vertical = 3.dp)
                    ) {
                        Text(
                            text = "Crucial Rule",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF2563EB)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = if (isHinglish) {
                "hindee mein Hum kahte hain 'Woh doctor hai' (bina 'ek' lgae), lekin English mein 'He is doctor' bolna galat hai! Aapko hamesha 'He is a doctor' ya 'She is an engineer' bolna hoga."
            } else if (isOdia) {
                OdiaTranslations.getBilingualOdia("Unlike Hindi, you CANNOT omit the article before a singular job title. Always say 'She is an architect', 'He is a doctor', or 'I am a software engineer'.", "hindee mein Hum kahte hain 'Woh doctor hai' (bina 'ek' lgae), lekin English mein 'He is doctor' bolna galat hai! Aapko hamesha 'He is a doctor' ya 'She is an engineer' bolna hoga.")
            } else {
                "Unlike Hindi, you CANNOT omit the article before a singular job title. Always say 'She is an architect', 'He is a doctor', or 'I am a software engineer'."
            },
                    fontSize = 12.sp,
                    color = TextPrimary,
                    lineHeight = 17.sp
                )

                Spacer(modifier = Modifier.height(10.dp))

                // Profession examples list
                ArticlesPartBData.professionsList.forEach { prof ->
                    ProfessionItemRow(item = prof, isHinglish = isHinglish)
                    Spacer(modifier = Modifier.height(6.dp))
                }
            }
        }
    }
}

@Composable
private fun SoundMatrixCategoryCard(
    category: SoundMatrixCategory,
    isHinglish: Boolean
) {
    Card(
        modifier = Modifier.fillMaxWidth().testTag("sound_category_${category.titleEn.take(10).lowercase().replace(" ", "_")}"),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.2.dp, category.badgeColor.copy(alpha = 0.35f))
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (isHinglish) category.titleHi else if (isOdia) OdiaTranslations.getBilingualOdia(category.titleEn, category.titleHi) else category.titleEn,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = category.badgeColor
                    )
                    Text(
                        text = if (isHinglish) "Hindi Phonetics: ${category.hindiVowelEquiv}" else if (isOdia) "Odia Phonetics: ${OdiaTranslations.getOdiaVowelEquiv(category.hindiVowelEquiv)}" else "Vowel Sound: ${category.soundSymbol}",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color(0xFF475569)
                    )
                }

                Box(
                    modifier = Modifier.clip(RoundedCornerShape(8.dp)).background(category.badgeBg).border(1.dp, category.badgeColor.copy(alpha = 0.4f), RoundedCornerShape(8.dp)).padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = category.soundSymbol,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = category.badgeColor
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = if (isHinglish) category.ruleExplanationHi else if (isOdia) OdiaTranslations.getBilingualOdia(category.ruleExplanationEn, category.ruleExplanationHi) else category.ruleExplanationEn,
                fontSize = 12.sp,
                color = TextSecondary,
                lineHeight = 17.sp
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = if (isHinglish) "udaharan evam vishesh apvad (Examples & Exceptions):" else if (isOdia) OdiaTranslations.getBilingualOdia("Examples & Phonetic Exceptions:", "udaharan evam vishesh apvad (Examples & Exceptions):") else "Examples & Phonetic Exceptions:",
                fontSize = 11.5.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )

            Spacer(modifier = Modifier.height(6.dp))

            // Grid / list of items
            category.items.forEach { item ->
                SoundMatrixItemRow(
                    item = item,
                    themeColor = category.badgeColor,
                    isHinglish = isHinglish
                )
                Spacer(modifier = Modifier.height(5.dp))
            }
        }
    }
}

@Composable
private fun SoundMatrixItemRow(
    item: SoundMatrixItem,
    themeColor: Color,
    isHinglish: Boolean
) {
    Box(
        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(if (item.isException) Color(0xFFFFFBEB) else Color(0xFFF8FAFC)).border(
                1.dp,
                if (item.isException) Color(0xFFFDE68A) else Color(0xFFE2E8F0),
                RoundedCornerShape(8.dp)
            ).padding(horizontal = 10.dp, vertical = 7.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                if (item.isException) {
                    Box(
                        modifier = Modifier.clip(RoundedCornerShape(4.dp)).background(Color(0xFFD97706)).padding(horizontal = 5.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = "Special",
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                    Spacer(modifier = Modifier.width(6.dp))
                }

                Column {
                    Text(
                        text = item.phrase,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (item.isException) Color(0xFF92400E) else Color(0xFF0F172A)
                    )
                    Text(
                        text = item.phoneticNote,
                        fontSize = 10.5.sp,
                        color = if (item.isException) Color(0xFFB45309) else Color(0xFF64748B)
                    )
                }
            }

            if (isHinglish) {
                Text(
                    text = if (isOdia) OdiaTranslations.getBilingualOdia("", item.hindiMeaning) else item.hindiMeaning,
                    fontSize = 11.5.sp,
                    color = TextMuted
                )
            }
        }
    }
}

@Composable
private fun ProfessionItemRow(
    item: ProfessionItem,
    isHinglish: Boolean
) {
    Box(
        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(Color(0xFFF8FAFC)).border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(8.dp)).padding(9.dp)
    ) {
        Column {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = item.englishSentence,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF0F172A)
                )

                Box(
                    modifier = Modifier.clip(RoundedCornerShape(4.dp)).background(Color(0xFFEFF6FF)).padding(horizontal = 6.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = item.articleUsed.uppercase(),
                        fontSize = 10.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF2563EB)
                    )
                }
            }

            if (isHinglish) {
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = if (isOdia) OdiaTranslations.getTranslation("", item.hindiSentence) else item.hindiSentence,
                    fontSize = 11.5.sp,
                    color = TextSecondary
                )
            }

            Spacer(modifier = Modifier.height(3.dp))
            Text(
                text = "Reason: ${item.phoneticReason}",
                fontSize = 10.5.sp,
                color = Color(0xFF0D9488),
                fontWeight = FontWeight.Medium
            )
        }
    }
}

// ══════════════════════════════════════════════════════════════════════════════
// SECTION 2: THE – SPECIFICITY, 2ND MENTION, SUPERLATIVES, ORDINALS
// ══════════════════════════════════════════════════════════════════════════
@Composable
private fun PartBSection2Content(isHinglish: Boolean) {
    Column(modifier = Modifier.fillMaxWidth()) {
        PartBSectionBanner(
            sectionNumber = "2",
            title = if (isHinglish) "THE: nishchit vastuen, dobara zikr, Superlatives & Ordinals" else if (isOdia) OdiaTranslations.getBilingualOdia("Section 2: THE Master Guide", "THE: nishchit vastuen, dobara zikr, Superlatives & Ordinals") else "Section 2: THE Master Guide",
            subtitle = if (isHinglish) "5 zaroori sthitiyan jahan 'THE' lgana zaroori hai" else if (isOdia) OdiaTranslations.getBilingualOdia("Specific Objects, Second Mention Transitions, Superlatives & Ordinals", "5 zaroori sthitiyan jahan 'THE' lgana zaroori hai") else "Specific Objects, Second Mention Transitions, Superlatives & Ordinals",
            themeColor = Color(0xFF2563EB),
            themeBg = Color(0xFFEFF6FF),
            icon = Icons.Default.Star
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Daily Life Line Banner
        DailySpeakingHighlightCard(
            lineEnglish = "Close the door, please.",
            lineHindi = "kripya darwaza band kar deejie.",
            contextNote = if (isHinglish) "kamre ka Woh khas darwaza jo dono ke saamne hai, isliye 'the door' bolenge." else if (isOdia) OdiaTranslations.getBilingualOdia("Specific door known to both speaker and listener.", "kamre ka Woh khas darwaza jo dono ke saamne hai, isliye 'the door' bolenge.") else "Specific door known to both speaker and listener.",
            themeColor = Color(0xFF2563EB),
            themeBg = Color(0xFFEFF6FF),
            badgeLabel = "Daily Speaking Line"
        )

        Spacer(modifier = Modifier.height(12.dp))

        ArticlesPartBData.theMasterCategories.forEach { masterCat ->
            TheMasterCategoryCard(masterCat = masterCat, isHinglish = isHinglish)
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
private fun TheMasterCategoryCard(
    masterCat: TheMasterCategory,
    isHinglish: Boolean
) {
    Card(
        modifier = Modifier.fillMaxWidth().testTag("the_category_${masterCat.titleEn.take(8).lowercase().replace(" ", "_")}"),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.2.dp, masterCat.badgeColor.copy(alpha = 0.35f))
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            // Header
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier.size(28.dp).clip(CircleShape).background(masterCat.badgeColor),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = masterCat.icon,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(16.dp)
                    )
                }

                Spacer(modifier = Modifier.width(8.dp))

                Column {
                    Text(
                        text = if (isHinglish) masterCat.titleHi else if (isOdia) OdiaTranslations.getBilingualOdia(masterCat.titleEn, masterCat.titleHi) else masterCat.titleEn,
                        fontSize = 13.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = masterCat.badgeColor
                    )
                    Text(
                        text = if (isHinglish) masterCat.subtitleHi else if (isOdia) OdiaTranslations.getBilingualOdia(masterCat.subtitleEn, masterCat.subtitleHi) else masterCat.subtitleEn,
                        fontSize = 11.sp,
                        color = TextSecondary
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Box(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(6.dp)).background(masterCat.badgeBg).padding(horizontal = 8.dp, vertical = 5.dp)
            ) {
                Text(
                    text = "Rule: ${masterCat.keyRule}",
                    fontSize = 11.5.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = masterCat.badgeColor
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            masterCat.examples.forEach { ex ->
                Box(
                    modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(Color(0xFFF8FAFC)).border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(8.dp)).padding(9.dp)
                ) {
                    Column {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = ex.english,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF0F172A),
                                modifier = Modifier.weight(1f)
                            )
                            Box(
                                modifier = Modifier.clip(RoundedCornerShape(4.dp)).background(Color.White).border(1.dp, masterCat.badgeColor.copy(alpha = 0.4f), RoundedCornerShape(4.dp)).padding(horizontal = 5.dp, vertical = 2.dp)
                            ) {
                                Text(
                                    text = ex.highlightWord,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = masterCat.badgeColor
                                )
                            }
                        }

                        if (isHinglish) {
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = if (isOdia) OdiaTranslations.getTranslation(ex.english, ex.hindi) else ex.hindi,
                                fontSize = 11.5.sp,
                                color = TextSecondary
                            )
                        }

                        Spacer(modifier = Modifier.height(3.dp))
                        Text(
                            text = "💡 ${ex.contextNote}",
                            fontSize = 10.5.sp,
                            color = Color(0xFF64748B)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(6.dp))
            }
        }
    }
}

// ══════════════════════════════════════════════════════════════════════════════
// SECTION 3: NO ARTICLE (ZERO ARTICLE Ø) DEEP DIVE
// ══════════════════════════════════════════════════════════════════════════
@Composable
private fun PartBSection3Content(isHinglish: Boolean) {
    Column(modifier = Modifier.fillMaxWidth()) {
        PartBSectionBanner(
            sectionNumber = "3",
            title = if (isHinglish) "No Article (Zero Article Ø): 6 mukhy shreniyan" else if (isOdia) OdiaTranslations.getBilingualOdia("Section 3: No Article Deep-Dive", "No Article (Zero Article Ø): 6 mukhy shreniyan") else "Section 3: No Article Deep-Dive",
            subtitle = if (isHinglish) "samany bhuvachan, aganneey sanjnyaen, bhashaen, niymit bhojan, khel v sansthan" else if (isOdia) OdiaTranslations.getBilingualOdia("General Plurals, Uncountables, Languages, Daily Meals, Sports, and Institutions", "samany bhuvachan, aganneey sanjnyaen, bhashaen, niymit bhojan, khel v sansthan") else "General Plurals, Uncountables, Languages, Daily Meals, Sports, and Institutions",
            themeColor = Color(0xFF7C3AED),
            themeBg = Color(0xFFF5F3FF),
            icon = Icons.Default.Block
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Daily Life Lines
        DailySpeakingHighlightCard(
            lineEnglish = "Dogs are friendly. / I had breakfast.",
            lineHindi = "Kutte milansar hote hain. / mainne breakfast kiya.",
            contextNote = if (isHinglish) "pooree duniya ke Kutton ki aam baat (General Plural) aur niymit breakfast—yahan 'the' nahi lagta." else if (isOdia) OdiaTranslations.getBilingualOdia("General plural facts and daily meal routines naturally drop 'THE'.", "pooree duniya ke Kutton ki aam baat (General Plural) aur niymit breakfast—yahan 'the' nahi lagta.") else "General plural facts and daily meal routines naturally drop 'THE'.",
            themeColor = Color(0xFF7C3AED),
            themeBg = Color(0xFFF5F3FF),
            badgeLabel = "Key Conversational Lines"
        )

        Spacer(modifier = Modifier.height(12.dp))

        ArticlesPartBData.zeroArticleDeepCategories.forEach { zeroCat ->
            ZeroArticleDeepCategoryCard(zeroCat = zeroCat, isHinglish = isHinglish)
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
private fun ZeroArticleDeepCategoryCard(
    zeroCat: ZeroArticleDeepCategory,
    isHinglish: Boolean
) {
    Card(
        modifier = Modifier.fillMaxWidth().testTag("zero_cat_${zeroCat.categoryNameEn.take(8).lowercase().replace(" ", "_")}"),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.2.dp, zeroCat.tagColor.copy(alpha = 0.35f))
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = if (isHinglish) zeroCat.categoryNameHi else if (isOdia) OdiaTranslations.getBilingualOdia(zeroCat.categoryNameEn, zeroCat.categoryNameHi) else zeroCat.categoryNameEn,
                    fontSize = 13.5.sp,
                    fontWeight = FontWeight.Bold,
                    color = zeroCat.tagColor,
                    modifier = Modifier.weight(1f)
                )

                Box(
                    modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(zeroCat.tagBg).padding(horizontal = 6.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = "ZERO ARTICLE (Ø)",
                        fontSize = 9.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = zeroCat.tagColor
                    )
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = if (isHinglish) zeroCat.ruleSummaryHi else if (isOdia) OdiaTranslations.getBilingualOdia(zeroCat.ruleSummaryEn, zeroCat.ruleSummaryHi) else zeroCat.ruleSummaryEn,
                fontSize = 11.5.sp,
                color = TextSecondary,
                lineHeight = 16.sp
            )

            Spacer(modifier = Modifier.height(10.dp))

            zeroCat.examples.forEach { pair ->
                Box(
                    modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(Color(0xFFF8FAFC)).border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(8.dp)).padding(9.dp)
                ) {
                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "✅ ${pair.naturalSentence}",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF047857)
                            )
                        }

                        if (isHinglish) {
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = if (isOdia) OdiaTranslations.getBilingualOdia("", pair.hindiMeaning) else pair.hindiMeaning,
                                fontSize = 11.5.sp,
                                color = TextSecondary
                            )
                        }

                        Spacer(modifier = Modifier.height(4.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(4.dp)).background(Color(0xFFFEF2F2)).padding(horizontal = 6.dp, vertical = 3.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = pair.wrongVariant,
                                fontSize = 11.sp,
                                color = Color(0xFFB91C1C),
                                fontWeight = FontWeight.Medium
                            )
                        }

                        Spacer(modifier = Modifier.height(3.dp))

                        Text(
                            text = "💡 ${pair.takeaway}",
                            fontSize = 10.5.sp,
                            color = Color(0xFF64748B)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(6.dp))
            }
        }
    }
}

// ══════════════════════════════════════════════════════════════════════════════
// SECTION 4: IN-DEPTH COMPARISONS
// ══════════════════════════════════════════════════════════════════════════
@Composable
private fun PartBSection4Content(isHinglish: Boolean) {
    Column(modifier = Modifier.fillMaxWidth()) {
        PartBSectionBanner(
            sectionNumber = "4",
            title = if (isHinglish) "vistrit tulnaen (Real-Life Meaning Comparisons)" else if (isOdia) OdiaTranslations.getBilingualOdia("Section 4: Meaning Comparisons", "vistrit tulnaen (Real-Life Meaning Comparisons)") else "Section 4: Meaning Comparisons",
            subtitle = if (isHinglish) "\"I need a phone\" vs \"I need the phone\" aur 5 any sthitiyan" else if (isOdia) OdiaTranslations.getBilingualOdia("How Switching Articles Changes Meaning in Real Scenarios", "\"I need a phone\" vs \"I need the phone\" aur 5 any sthitiyan") else "How Switching Articles Changes Meaning in Real Scenarios",
            themeColor = Color(0xFFD97706),
            themeBg = Color(0xFFFFFBEB),
            icon = Icons.Default.CompareArrows
        )

        Spacer(modifier = Modifier.height(12.dp))

        ArticlesPartBData.detailedComparisons.forEach { comp ->
            DetailedComparisonCard(item = comp, isHinglish = isHinglish)
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
private fun DetailedComparisonCard(
    item: DetailedComparisonItem,
    isHinglish: Boolean
) {
    Card(
        modifier = Modifier.fillMaxWidth().testTag("comp_card_${item.topicTitleEn.take(6).lowercase().replace(" ", "_")}"),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.2.dp, Color(0xFFD97706).copy(alpha = 0.35f))
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            // Header
            Text(
                text = if (isHinglish) item.topicTitleHi else if (isOdia) OdiaTranslations.getBilingualOdia(item.topicTitleEn, item.topicTitleHi) else item.topicTitleEn,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFB45309)
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Option A Box
            Box(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(Color(0xFFF0FDFA)).border(1.dp, Color(0xFF99F6E4), RoundedCornerShape(8.dp)).padding(9.dp)
            ) {
                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = item.optionA_Text,
                            fontSize = 13.5.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF0F766E)
                        )
                        Box(
                            modifier = Modifier.clip(RoundedCornerShape(4.dp)).background(Color(0xFF0D9488)).padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = "General",
                                fontSize = 9.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = item.optionA_Meaning,
                        fontSize = 11.5.sp,
                        color = Color(0xFF134E4A),
                        lineHeight = 16.sp
                    )
                    if (isHinglish) {
                        Text(
                            text = item.optionA_Hindi,
                            fontSize = 11.sp,
                            color = TextMuted
                        )
                    } else if (isOdia) {
                        Text(
                            text = OdiaTranslations.getTranslation(item.optionA_Meaning, item.optionA_Hindi),
                            fontSize = 11.sp,
                            color = TextMuted
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Option B Box
            Box(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(Color(0xFFEFF6FF)).border(1.dp, Color(0xFFBFDBFE), RoundedCornerShape(8.dp)).padding(9.dp)
            ) {
                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = item.optionB_Text,
                            fontSize = 13.5.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF1E40AF)
                        )
                        Box(
                            modifier = Modifier.clip(RoundedCornerShape(4.dp)).background(Color(0xFF2563EB)).padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = "Specific",
                                fontSize = 9.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = item.optionB_Meaning,
                        fontSize = 11.5.sp,
                        color = Color(0xFF1E3A8A),
                        lineHeight = 16.sp
                    )
                    if (isHinglish) {
                        Text(
                            text = item.optionB_Hindi,
                            fontSize = 11.sp,
                            color = TextMuted
                        )
                    } else if (isOdia) {
                        Text(
                            text = OdiaTranslations.getTranslation(item.optionB_Meaning, item.optionB_Hindi),
                            fontSize = 11.sp,
                            color = TextMuted
                        )
                    }
                }
            }

            // Optional Option C Box
            if (item.optionC_Text!= null && item.optionC_Meaning!= null) {
                Spacer(modifier = Modifier.height(8.dp))
                Box(
                    modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(Color(0xFFF5F3FF)).border(1.dp, Color(0xFFDDD6FE), RoundedCornerShape(8.dp)).padding(9.dp)
                ) {
                    Column {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = item.optionC_Text,
                                fontSize = 13.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF6D28D9)
                            )
                            Box(
                                modifier = Modifier.clip(RoundedCornerShape(4.dp)).background(Color(0xFF7C3AED)).padding(horizontal = 6.dp, vertical = 2.dp)
                            ) {
                                Text(
                                    text = "Distinct",
                                    fontSize = 9.5.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = item.optionC_Meaning,
                            fontSize = 11.5.sp,
                            color = Color(0xFF4C1D95),
                            lineHeight = 16.sp
                        )
                        if (isHinglish && item.optionC_Hindi!= null) {
                            Text(
                                text = item.optionC_Hindi,
                                fontSize = 11.sp,
                                color = TextMuted
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Concept summary
            Text(
                text = "📌 Takeaway: ${item.coreConcept}",
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF92400E)
            )
        }
    }
}

// ══════════════════════════════════════════════════════════════════════════════
// SECTION 5: COMMON MISTAKES DASHBOARD (12 High-Frequency Cases)
// ══════════════════════════════════════════════════════════════════════════
@Composable
private fun PartBSection5Content(isHinglish: Boolean) {
    Column(modifier = Modifier.fillMaxWidth()) {
        PartBSectionBanner(
            sectionNumber = "5",
            title = if (isHinglish) "aam galtiyan & tvrit sudhar (12 Mistakes & Fixes)" else if (isOdia) OdiaTranslations.getBilingualOdia("Section 5: Common Mistakes Dashboard", "aam galtiyan & tvrit sudhar (12 Mistakes & Fixes)") else "Section 5: Common Mistakes Dashboard",
            subtitle = if (isHinglish) "\"She is engineer\" ❌ → \"She is an engineer\" ✅ sahit 12 niyam" else if (isOdia) OdiaTranslations.getBilingualOdia("12 High-Frequency Spoken Mistakes with Explanations and Speaking Tips", "\"She is engineer\" ❌ → \"She is an engineer\" ✅ sahit 12 niyam") else "12 High-Frequency Spoken Mistakes with Explanations and Speaking Tips",
            themeColor = Color(0xFFDC2626),
            themeBg = Color(0xFFFEF2F2),
            icon = Icons.Default.ErrorOutline
        )

        Spacer(modifier = Modifier.height(12.dp))

        ArticlesPartBData.partBMistakesList.forEach { mistake ->
            PartBMistakeCard(mistake = mistake, isHinglish = isHinglish)
            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}

@Composable
private fun PartBMistakeCard(
    mistake: PartBMistakeItem,
    isHinglish: Boolean
) {
    Card(
        modifier = Modifier.fillMaxWidth().testTag("part_b_mistake_${mistake.id}"),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, Color(0xFFFECACA))
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            // Top Error Type Pill
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Box(
                    modifier = Modifier.clip(RoundedCornerShape(4.dp)).background(Color(0xFFFEF2F2)).padding(horizontal = 6.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = if (isHinglish) mistake.errorTypeHi else if (isOdia) OdiaTranslations.getBilingualOdia(mistake.errorTypeEn, mistake.errorTypeHi) else mistake.errorTypeEn,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFDC2626)
                    )
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Wrong Sentence
            Row(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(6.dp)).background(Color(0xFFFEF2F2)).padding(horizontal = 8.dp, vertical = 5.dp),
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
                    text = mistake.wrong,
                    fontSize = 12.5.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF991B1B)
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            // Correct Sentence
            Row(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(6.dp)).background(Color(0xFFECFDF5)).padding(horizontal = 8.dp, vertical = 5.dp),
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
                    text = mistake.correct,
                    fontSize = 12.5.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF065F46)
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = if (isHinglish) mistake.explanationHi else if (isOdia) OdiaTranslations.getBilingualOdia(mistake.explanationEn, mistake.explanationHi) else mistake.explanationEn,
                fontSize = 11.5.sp,
                color = TextPrimary,
                lineHeight = 16.sp
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "🗣️ ${mistake.speakingTip}",
                fontSize = 10.5.sp,
                color = Color(0xFF2563EB),
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

// ══════════════════════════════════════════════════════════════════════════════
// PART B SECTION BANNER HELPER
// ══════════════════════════════════════════════════════════════════════════════
@Composable
private fun PartBSectionBanner(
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
                        text = "PART B • SECTION $sectionNumber OF 5",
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
                fontSize = 15.sp,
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
private fun PartBQuickMasterCheatSheet(isHinglish: Boolean) {
    Card(
        modifier = Modifier.fillMaxWidth().testTag("part_b_master_cheat_sheet"),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.5.dp, PrimaryBlue.copy(alpha = 0.35f))
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.TableChart,
                    contentDescription = null,
                    tint = PrimaryBlue,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = if (isHinglish) "Part B mastar reevizan samree (Quick Cheat Sheet)" else if (isOdia) OdiaTranslations.getBilingualOdia("Part B Master Revision Cheat Sheet", "Part B mastar reevizan samree (Quick Cheat Sheet)") else "Part B Master Revision Cheat Sheet",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryBlue
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            ArticlesPartBData.quickMasterSummary.forEach { (topic, desc) ->
                Box(
                    modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(Color(0xFFF8FAFC)).border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(8.dp)).padding(9.dp)
                ) {
                    Column {
                        Text(
                            text = topic,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = PrimaryBlue
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = desc,
                            fontSize = 11.5.sp,
                            color = TextPrimary,
                            lineHeight = 16.sp
                        )
                    }
                }
                Spacer(modifier = Modifier.height(6.dp))
            }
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
    badgeLabel: String
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = themeBg),
        border = BorderStroke(1.dp, themeColor.copy(alpha = 0.35f))
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier.size(34.dp).clip(CircleShape).background(themeColor),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.RecordVoiceOver,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(18.dp)
                )
            }

            Spacer(modifier = Modifier.width(10.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = badgeLabel,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = themeColor
                    )
                }

                Spacer(modifier = Modifier.height(2.dp))

                Text(
                    text = "“$lineEnglish”",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF0F172A)
                )

                Text(
                    text = lineHindi,
                    fontSize = 12.sp,
                    color = TextSecondary
                )

                Spacer(modifier = Modifier.height(3.dp))

                Text(
                    text = contextNote,
                    fontSize = 10.5.sp,
                    color = Color(0xFF64748B),
                    lineHeight = 15.sp
                )
            }
        }
    }
}

@Composable
private fun ArticlePartBFilterChip(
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

