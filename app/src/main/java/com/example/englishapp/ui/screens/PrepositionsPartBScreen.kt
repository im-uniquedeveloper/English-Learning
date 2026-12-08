package com.example.englishapp.ui.screens

import com.example.englishapp.data.isOdia
import com.example.englishapp.data.isHinglish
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
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DirectionsWalk
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.Star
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
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.englishapp.data.DialogueLine
import com.example.englishapp.data.MiniConversationItem
import com.example.englishapp.data.MovementTravelItem
import com.example.englishapp.data.PeopleThingsItem
import com.example.englishapp.data.PrepositionExample
import com.example.englishapp.data.PrepositionsPartBData
import com.example.englishapp.data.RealLifeSituationItem
import com.example.englishapp.data.SituationalPlaceItem
import com.example.englishapp.data.SpokenCollocationItem
import com.example.englishapp.data.TimeInActionItem
import com.example.englishapp.ui.theme.AccentAmber
import com.example.englishapp.ui.theme.AccentAmberContainer
import com.example.englishapp.ui.theme.AccentAmberDark
import com.example.englishapp.ui.theme.DeclarativeBg
import com.example.englishapp.ui.theme.DeclarativeColor
import com.example.englishapp.ui.theme.ErrorContainer
import com.example.englishapp.ui.theme.ErrorRed
import com.example.englishapp.ui.theme.OnAccentAmberContainer
import com.example.englishapp.ui.theme.OnErrorContainer
import com.example.englishapp.ui.theme.OnPrimaryContainer
import com.example.englishapp.ui.theme.OnSuccessContainer
import com.example.englishapp.ui.theme.PrimaryBlue
import com.example.englishapp.ui.theme.PrimaryBlueDark
import com.example.englishapp.ui.theme.PrimaryBlueLight
import com.example.englishapp.ui.theme.PrimaryContainer
import com.example.englishapp.ui.theme.SuccessContainer
import com.example.englishapp.ui.theme.SuccessGreen
import com.example.englishapp.ui.theme.SurfaceLight
import com.example.englishapp.ui.theme.TextMuted
import com.example.englishapp.ui.theme.TextPrimary
import com.example.englishapp.ui.theme.TextSecondary

enum class PrepositionsPartBSubFilter {
    ALL,
    PLACES,
    TIME,
    MOVEMENT,
    PEOPLE_THINGS,
    COLLOCATIONS,
    SITUATIONS,
    CONVERSATIONS
}

@Composable
fun PrepositionsPartBContent(
    isHinglish: Boolean,
    modifier: Modifier = Modifier
) {
    var selectedFilter by remember { mutableStateOf(PrepositionsPartBSubFilter.ALL) }
    var selectedPlaceCategory by remember { mutableStateOf("All") }
    val scrollState = rememberScrollState()

    Column(
        modifier = modifier.fillMaxSize().verticalScroll(scrollState).padding(bottom = 32.dp).testTag("prepositions_part_b_content")
    ) {
        // Hero Header Card
        PartBHeroHeader(isHinglish = isHinglish)

        Spacer(modifier = Modifier.height(16.dp))

        // Horizontal Category Filter Chips
        PartBFilterChips(
            selectedFilter = selectedFilter,
            onFilterSelected = { selectedFilter = it },
            isHinglish = isHinglish
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Section 1: Situational Places & Locations
        if (selectedFilter == PrepositionsPartBSubFilter.ALL || selectedFilter == PrepositionsPartBSubFilter.PLACES) {
            SituationalPlacesSection(
                selectedPlaceCategory = selectedPlaceCategory,
                onCategorySelected = { selectedPlaceCategory = it },
                isHinglish = isHinglish
            )
            Spacer(modifier = Modifier.height(24.dp))
        }

        // Section 2: Daily Time in Action
        if (selectedFilter == PrepositionsPartBSubFilter.ALL || selectedFilter == PrepositionsPartBSubFilter.TIME) {
            DailyTimeInActionSection(isHinglish = isHinglish)
            Spacer(modifier = Modifier.height(24.dp))
        }

        // Section 3: Movement & Travel in Action
        if (selectedFilter == PrepositionsPartBSubFilter.ALL || selectedFilter == PrepositionsPartBSubFilter.MOVEMENT) {
            MovementAndTravelSection(isHinglish = isHinglish)
            Spacer(modifier = Modifier.height(24.dp))
        }

        // Section 4: People & Things
        if (selectedFilter == PrepositionsPartBSubFilter.ALL || selectedFilter == PrepositionsPartBSubFilter.PEOPLE_THINGS) {
            PeopleAndThingsSection(isHinglish = isHinglish)
            Spacer(modifier = Modifier.height(24.dp))
        }

        // Section 5: Spoken Collocations & Fixed Phrases
        if (selectedFilter == PrepositionsPartBSubFilter.ALL || selectedFilter == PrepositionsPartBSubFilter.COLLOCATIONS) {
            SpokenCollocationsSection(isHinglish = isHinglish)
            Spacer(modifier = Modifier.height(24.dp))
        }

        // Section 6: Real-Life Situations
        if (selectedFilter == PrepositionsPartBSubFilter.ALL || selectedFilter == PrepositionsPartBSubFilter.SITUATIONS) {
            RealLifeSituationsSection(isHinglish = isHinglish)
            Spacer(modifier = Modifier.height(24.dp))
        }

        // Section 7: Mini Conversations & Natural Dialogues
        if (selectedFilter == PrepositionsPartBSubFilter.ALL || selectedFilter == PrepositionsPartBSubFilter.CONVERSATIONS) {
            MiniConversationsSection(isHinglish = isHinglish)
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

// ══════════════════════════════════════════════════════════════════════════
// HERO HEADER
// ══════════════════════════════════════════════════════════════════════════
@Composable
private fun PartBHeroHeader(
    isHinglish: Boolean,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp).testTag("part_b_hero_card"),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = PrimaryContainer),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(18.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    modifier = Modifier.size(40.dp).clip(CircleShape).background(PrimaryBlue),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.AutoAwesome,
                        contentDescription = "Part B Badge",
                        tint = Color.White,
                        modifier = Modifier.size(22.dp)
                    )
                }

                Column {
                    Text(
                        text = if (isHinglish) "Part B: sichueshans aur svabhavik bolchal" else if (isOdia) OdiaTranslations.getBilingualOdia("Part B: Prepositions in Context", "Part B: sichueshans aur svabhavik bolchal") else "Part B: Prepositions in Context",
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryBlueDark
                    )
                    Text(
                        text = if (isHinglish) "Home • Office • Street • Movement • Daily Dialogues" else if (isOdia) OdiaTranslations.getBilingualOdia("Real-Life Examples & Everyday Situations", "Home • Office • Street • Movement • Daily Dialogues") else "Real-Life Examples & Everyday Situations",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        color = PrimaryBlue
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = if (isHinglish) "part B mein Hum Prepositions ko niymon ki bajay vastvik zindgee (Home, Room, Office, Street, Travel, Cafe) ke saikadon udaharnon aur rozamarra ki batcheet se samjhenge taaki bolte samay sahi shabd Apne Aap nikle!" else if (isOdia) OdiaTranslations.getBilingualOdia("Part B brings prepositions alive through rich real-world situations—covering rooms at home, office desks, street directions, daily time schedules, road commute, and real conversational dialogues.", "part B mein Hum Prepositions ko niymon ki bajay vastvik zindgee (Home, Room, Office, Street, Travel, Cafe) ke saikadon udaharnon aur rozamarra ki batcheet se samjhenge taaki bolte samay sahi shabd Apne Aap nikle!") else "Part B brings prepositions alive through rich real-world situations—covering rooms at home, office desks, street directions, daily time schedules, road commute, and real conversational dialogues.",
                fontSize = 13.sp,
                color = TextPrimary,
                lineHeight = 19.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).background(Color.White.copy(alpha = 0.85f)).padding(10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Lightbulb,
                    contentDescription = "Speaking Pro Tip",
                    tint = AccentAmberDark,
                    modifier = Modifier.size(20.dp)
                )
                Text(
                    text = if (isHinglish) "speeking mantr: Preposition ko akele yad karne ke bajay poore phrez (at the bus stop, wait for me, on my way) ko ek saath bolen!" else if (isOdia) OdiaTranslations.getBilingualOdia("Speaking Golden Rule: Learn prepositions inside full natural phrases (at the bus stop, wait for me, on my way) rather than isolated rules!", "speeking mantr: Preposition ko akele yad karne ke bajay poore phrez (at the bus stop, wait for me, on my way) ko ek saath bolen!") else "Speaking Golden Rule: Learn prepositions inside full natural phrases (at the bus stop, wait for me, on my way) rather than isolated rules!",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    color = TextPrimary,
                    lineHeight = 16.sp
                )
            }
        }
    }
}

// ══════════════════════════════════════════════════════════════════════════
// FILTER CHIPS
// ══════════════════════════════════════════════════════════════════════════
@Composable
private fun PartBFilterChips(
    selectedFilter: PrepositionsPartBSubFilter,
    onFilterSelected: (PrepositionsPartBSubFilter) -> Unit,
    isHinglish: Boolean,
    modifier: Modifier = Modifier
) {
    val filters = listOf(
        PrepositionsPartBSubFilter.ALL to (if (isHinglish) "🌟 Sabhi (All)" else if (isOdia) OdiaTranslations.getBilingualOdia("🌟 All", "🌟 Sabhi (All)") else "🌟 All"),
        PrepositionsPartBSubFilter.PLACES to (if (isHinglish) "🏠 sthan (Places)" else if (isOdia) OdiaTranslations.getBilingualOdia("🏠 Places", "🏠 sthan (Places)") else "🏠 Places"),
        PrepositionsPartBSubFilter.TIME to (if (isHinglish) "⏰ samay (Time)" else if (isOdia) OdiaTranslations.getBilingualOdia("⏰ Time", "⏰ samay (Time)") else "⏰ Time"),
        PrepositionsPartBSubFilter.MOVEMENT to (if (isHinglish) "🚇 gti (Movement)" else if (isOdia) OdiaTranslations.getBilingualOdia("🚇 Movement", "🚇 gti (Movement)") else "🚇 Movement"),
        PrepositionsPartBSubFilter.PEOPLE_THINGS to (if (isHinglish) "👥 log v cheezen" else if (isOdia) OdiaTranslations.getBilingualOdia("👥 People & Things", "👥 log v cheezen") else "👥 People & Things"),
        PrepositionsPartBSubFilter.COLLOCATIONS to (if (isHinglish) "🗣️ aam phrezes" else if (isOdia) OdiaTranslations.getBilingualOdia("🗣️ Collocations", "🗣️ aam phrezes") else "🗣️ Collocations"),
        PrepositionsPartBSubFilter.SITUATIONS to (if (isHinglish) "🎯 dainik sthitiyan" else if (isOdia) OdiaTranslations.getBilingualOdia("🎯 Situations", "🎯 dainik sthitiyan") else "🎯 Situations"),
        PrepositionsPartBSubFilter.CONVERSATIONS to (if (isHinglish) "💬 batcheet (Dialogues)" else if (isOdia) OdiaTranslations.getBilingualOdia("💬 Dialogues", "💬 batcheet (Dialogues)") else "💬 Dialogues")
    )

    Row(
        modifier = modifier.fillMaxWidth().horizontalScroll(rememberScrollState()).padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        filters.forEach { (filter, label) ->
            val isSelected = selectedFilter == filter
            Box(
                modifier = Modifier.clip(RoundedCornerShape(20.dp)).background(
                        if (isSelected) PrimaryBlue else MaterialTheme.colorScheme.surface
                    ).border(
                        width = 1.dp,
                        color = if (isSelected) PrimaryBlue else MaterialTheme.colorScheme.outlineVariant,
                        shape = RoundedCornerShape(20.dp)
                    ).clickable { onFilterSelected(filter) }.padding(horizontal = 14.dp, vertical = 8.dp).testTag("filter_partb_${filter.name.lowercase()}")
            ) {
                Text(
                    text = label,
                    fontSize = 12.sp,
                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                    color = if (isSelected) Color.White else TextPrimary
                )
            }
        }
    }
}

// ══════════════════════════════════════════════════════════════════════════
// SECTION 1: SITUATIONAL PLACES & LOCATIONS
// ══════════════════════════════════════════════════════════════════════════
@Composable
private fun SituationalPlacesSection(
    selectedPlaceCategory: String,
    onCategorySelected: (String) -> Unit,
    isHinglish: Boolean,
    modifier: Modifier = Modifier
) {
    val categories = listOf("All", "Home", "Room", "Office", "Street", "Shops", "Directions")
    val items = if (selectedPlaceCategory == "All") {
        PrepositionsPartBData.situationalPlaceItems
    } else {
        PrepositionsPartBData.situationalPlaceItems.filter { it.category == selectedPlaceCategory }
    }

    Column(
        modifier = modifier.fillMaxWidth().padding(horizontal = 16.dp)
    ) {
        SectionTitleHeader(
            title = if (isHinglish) "1. sthan v dishaen (Home, Room, Office, Street, Shops)" else if (isOdia) OdiaTranslations.getBilingualOdia("1. Situational Places & Locations", "1. sthan v dishaen (Home, Room, Office, Street, Shops)") else "1. Situational Places & Locations",
            subtitle = if (isHinglish) "ghar, daftar, sadak aur dukanon mein Prepositions ka sahi pryog" else if (isOdia) OdiaTranslations.getBilingualOdia("Natural expressions for Home, Room, Office, Street, Shops & Directions", "ghar, daftar, sadak aur dukanon mein Prepositions ka sahi pryog") else "Natural expressions for Home, Room, Office, Street, Shops & Directions",
            icon = Icons.Default.LocationOn,
            badgeColor = PrimaryBlue
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Category Sub-chips
        Row(
            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            categories.forEach { cat ->
                val isSelected = selectedPlaceCategory == cat
                val label = when (cat) {
                    "All" -> if (isHinglish) "Sabhi" else if (isOdia) OdiaTranslations.getBilingualOdia("All", "Sabhi") else "All"
                    "Home" -> if (isHinglish) "🏠 Home" else if (isOdia) OdiaTranslations.getBilingualOdia("🏠 Home", "🏠 Home") else "🏠 Home"
                    "Room" -> if (isHinglish) "🛏️ Room" else if (isOdia) OdiaTranslations.getBilingualOdia("🛏️ Room", "🛏️ Room") else "🛏️ Room"
                    "Office" -> if (isHinglish) "💼 Office" else if (isOdia) OdiaTranslations.getBilingualOdia("💼 Office", "💼 Office") else "💼 Office"
                    "Street" -> if (isHinglish) "🛣️ Street" else if (isOdia) OdiaTranslations.getBilingualOdia("🛣️ Street", "🛣️ Street") else "🛣️ Street"
                    "Shops" -> if (isHinglish) "🛍️ Shops" else if (isOdia) OdiaTranslations.getBilingualOdia("🛍️ Shops", "🛍️ Shops") else "🛍️ Shops"
                    "Directions" -> if (isHinglish) "🧭 Directions" else if (isOdia) OdiaTranslations.getBilingualOdia("🧭 Directions", "🧭 Directions") else "🧭 Directions"
                    else -> cat
                }
                Box(
                    modifier = Modifier.clip(RoundedCornerShape(12.dp)).background(if (isSelected) PrimaryContainer else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)).border(
                            1.dp,
                            if (isSelected) PrimaryBlue else Color.Transparent,
                            RoundedCornerShape(12.dp)
                        ).clickable { onCategorySelected(cat) }.padding(horizontal = 10.dp, vertical = 6.dp)
                ) {
                    Text(
                        text = label,
                        fontSize = 11.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                        color = if (isSelected) PrimaryBlueDark else TextSecondary
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Place Cards
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items.forEach { item ->
                SituationalPlaceCard(item = item, isHinglish = isHinglish)
            }
        }
    }
}

@Composable
private fun SituationalPlaceCard(
    item: SituationalPlaceItem,
    isHinglish: Boolean,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(PrimaryContainer).padding(horizontal = 8.dp, vertical = 3.dp)
                    ) {
                        Text(
                            text = if (isHinglish) item.categoryHi else if (isOdia) OdiaTranslations.getBilingualOdia(item.category, item.categoryHi) else item.category,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = PrimaryBlueDark
                        )
                    }

                    Text(
                        text = if (isHinglish) item.locationTitleHi else if (isOdia) OdiaTranslations.getBilingualOdia(item.locationTitle, item.locationTitleHi) else item.locationTitle,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = TextPrimary
                    )
                }

                Box(
                    modifier = Modifier.clip(CircleShape).background(SuccessContainer).padding(horizontal = 9.dp, vertical = 3.dp)
                ) {
                    Text(
                        text = item.preposition,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = OnSuccessContainer
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // English sentence with highlighted preposition
            Text(
                text = buildAnnotatedString {
                    val parts = item.sentenceEn.split(" ")
                    parts.forEachIndexed { index, word ->
                        val cleanWord = word.trim(',', '.', '!', '?').lowercase()
                        if (cleanWord == item.preposition.lowercase() || item.preposition.split(" ").contains(cleanWord)) {
                            withStyle(
                                style = SpanStyle(
                                    color = PrimaryBlue,
                                    fontWeight = FontWeight.Bold,
                                    background = PrimaryBlueLight.copy(alpha = 0.3f)
                                )
                            ) {
                                append(word)
                            }
                        } else {
                            withStyle(style = SpanStyle(color = TextPrimary, fontWeight = FontWeight.Normal)) {
                                append(word)
                            }
                        }
                        if (index < parts.size - 1) append(" ")
                    }
                },
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                lineHeight = 20.sp
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = if (isHinglish) item.sentenceHi else if (isOdia) OdiaTranslations.getTranslation(item.sentenceEn, item.sentenceHi) else "",
                fontSize = 12.sp,
                color = TextSecondary,
                lineHeight = 17.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Why this prep badge
            Row(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)).padding(8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Lightbulb,
                    contentDescription = "Why",
                    tint = PrimaryBlue,
                    modifier = Modifier.size(15.dp)
                )
                Text(
                    text = item.whyThisPrep,
                    fontSize = 11.sp,
                    color = TextPrimary,
                    lineHeight = 15.sp
                )
            }
        }
    }
}

// ══════════════════════════════════════════════════════════════════════════
// SECTION 2: DAILY TIME IN ACTION (at, on, in, before, after, until, by)
// ══════════════════════════════════════════════════════════════════════════
@Composable
private fun DailyTimeInActionSection(
    isHinglish: Boolean,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth().padding(horizontal = 16.dp)
    ) {
        SectionTitleHeader(
            title = if (isHinglish) "2. samay ka pryog (at, on, in, before, after, until, by)" else if (isOdia) OdiaTranslations.getBilingualOdia("2. Daily Time in Action", "2. samay ka pryog (at, on, in, before, after, until, by)") else "2. Daily Time in Action",
            subtitle = if (isHinglish) "ghadi ke samay, din, tareekh, avdhi aur dedlain ke svabhavik udaharan" else if (isOdia) OdiaTranslations.getBilingualOdia("Mastering at, on, in, before, after, until, and by in everyday schedules", "ghadi ke samay, din, tareekh, avdhi aur dedlain ke svabhavik udaharan") else "Mastering at, on, in, before, after, until, and by in everyday schedules",
            icon = Icons.Default.AccessTime,
            badgeColor = OnSuccessContainer
        )

        Spacer(modifier = Modifier.height(12.dp))

        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            PrepositionsPartBData.timeInActionItems.forEach { item ->
                TimeInActionCard(item = item, isHinglish = isHinglish)
            }
        }
    }
}

@Composable
private fun TimeInActionCard(
    item: TimeInActionItem,
    isHinglish: Boolean,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier.clip(CircleShape).background(PrimaryBlue).padding(horizontal = 10.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = item.preposition.uppercase(),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }

                    Text(
                        text = if (isHinglish) item.usageTypeHi else if (isOdia) OdiaTranslations.getBilingualOdia(item.usageType, item.usageTypeHi) else item.usageType,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = TextPrimary
                    )
                }

                Box(
                    modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(PrimaryContainer).padding(horizontal = 7.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = item.dailyScenario,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Medium,
                        color = PrimaryBlueDark
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = item.sentenceEn,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = TextPrimary,
                lineHeight = 20.sp
            )

            Spacer(modifier = Modifier.height(3.dp))

            Text(
                text = if (isHinglish) item.sentenceHi else if (isOdia) OdiaTranslations.getTranslation(item.sentenceEn, item.sentenceHi) else "",
                fontSize = 12.sp,
                color = TextSecondary,
                lineHeight = 17.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(SuccessContainer.copy(alpha = 0.5f)).padding(horizontal = 10.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = "Tip",
                    tint = OnSuccessContainer,
                    modifier = Modifier.size(15.dp)
                )
                Text(
                    text = item.speakingTip,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Medium,
                    color = OnSuccessContainer,
                    lineHeight = 15.sp
                )
            }
        }
    }
}

// ══════════════════════════════════════════════════════════════════════════
// SECTION 3: MOVEMENT & TRAVEL IN ACTION
// ══════════════════════════════════════════════════════════════════════════
@Composable
private fun MovementAndTravelSection(
    isHinglish: Boolean,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth().padding(horizontal = 16.dp)
    ) {
        SectionTitleHeader(
            title = if (isHinglish) "3. gti v safar (to, from, into, across, through, towards)" else if (isOdia) OdiaTranslations.getBilingualOdia("3. Movement & Travel in Action", "3. gti v safar (to, from, into, across, through, towards)") else "3. Movement & Travel in Action",
            subtitle = if (isHinglish) "sadak, metro, kaib aur paidal yatra mein gti darshane vale Prepositions" else if (isOdia) OdiaTranslations.getBilingualOdia("Road, metro, cab and travel situations with direction prepositions", "sadak, metro, kaib aur paidal yatra mein gti darshane vale Prepositions") else "Road, metro, cab and travel situations with direction prepositions",
            icon = Icons.Default.DirectionsWalk,
            badgeColor = AccentAmberDark
        )

        Spacer(modifier = Modifier.height(12.dp))

        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            PrepositionsPartBData.movementTravelItems.forEach { item ->
                MovementTravelCard(item = item, isHinglish = isHinglish)
            }
        }
    }
}

@Composable
private fun MovementTravelCard(
    item: MovementTravelItem,
    isHinglish: Boolean,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier.clip(RoundedCornerShape(8.dp)).background(AccentAmberContainer).padding(horizontal = 9.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = item.preposition.uppercase(),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = AccentAmberDark
                        )
                    }

                    Text(
                        text = if (isHinglish) item.movementTypeHi else if (isOdia) OdiaTranslations.getBilingualOdia(item.movementType, item.movementTypeHi) else item.movementType,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = TextPrimary
                    )
                }

                Box(
                    modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(MaterialTheme.colorScheme.surfaceVariant).padding(horizontal = 7.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = item.travelContext,
                        fontSize = 10.sp,
                        color = TextSecondary
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Visual clue diagram box
            Row(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(PrimaryContainer.copy(alpha = 0.6f)).padding(horizontal = 10.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    text = item.visualClue,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryBlueDark
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = item.sentenceEn,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = TextPrimary,
                lineHeight = 20.sp
            )

            Spacer(modifier = Modifier.height(3.dp))

            Text(
                text = if (isHinglish) item.sentenceHi else if (isOdia) OdiaTranslations.getTranslation(item.sentenceEn, item.sentenceHi) else "",
                fontSize = 12.sp,
                color = TextSecondary,
                lineHeight = 17.sp
            )
        }
    }
}

// ══════════════════════════════════════════════════════════════════════════
// SECTION 4: PEOPLE & THINGS (with, for, about, of)
// ══════════════════════════════════════════════════════════════════════════
@Composable
private fun PeopleAndThingsSection(
    isHinglish: Boolean,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth().padding(horizontal = 16.dp)
    ) {
        SectionTitleHeader(
            title = if (isHinglish) "4. log aur vastuen (with, for, about, of)" else if (isOdia) OdiaTranslations.getBilingualOdia("4. People & Things in Action", "4. log aur vastuen (with, for, about, of)") else "4. People & Things in Action",
            subtitle = if (isHinglish) "dost, parivaar, shoping aur khan-pan mein Prepositions ka pryog" else if (isOdia) OdiaTranslations.getBilingualOdia("Friends, family, shopping, payment, food, and discussions", "dost, parivaar, shoping aur khan-pan mein Prepositions ka pryog") else "Friends, family, shopping, payment, food, and discussions",
            icon = Icons.Default.Groups,
            badgeColor = PrimaryBlueDark
        )

        Spacer(modifier = Modifier.height(12.dp))

        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            PrepositionsPartBData.peopleThingsItems.forEach { item ->
                PeopleThingsCard(item = item, isHinglish = isHinglish)
            }
        }
    }
}

@Composable
private fun PeopleThingsCard(
    item: PeopleThingsItem,
    isHinglish: Boolean,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier.clip(CircleShape).background(PrimaryBlueLight).padding(horizontal = 10.dp, vertical = 3.dp)
                    ) {
                        Text(
                            text = item.preposition.uppercase(),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = PrimaryBlueDark
                        )
                    }

                    Text(
                        text = if (isHinglish) item.relationshipTypeHi else if (isOdia) OdiaTranslations.getBilingualOdia(item.relationshipType, item.relationshipTypeHi) else item.relationshipType,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = TextPrimary
                    )
                }

                Box(
                    modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f)).padding(horizontal = 7.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = item.realLifeContext,
                        fontSize = 10.sp,
                        color = TextSecondary
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = item.sentenceEn,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = TextPrimary,
                lineHeight = 20.sp
            )

            Spacer(modifier = Modifier.height(3.dp))

            Text(
                text = if (isHinglish) item.sentenceHi else if (isOdia) OdiaTranslations.getTranslation(item.sentenceEn, item.sentenceHi) else "",
                fontSize = 12.sp,
                color = TextSecondary,
                lineHeight = 17.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(PrimaryContainer.copy(alpha = 0.5f)).padding(horizontal = 10.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Lightbulb,
                    contentDescription = "Takeaway",
                    tint = PrimaryBlue,
                    modifier = Modifier.size(15.dp)
                )
                Text(
                    text = item.keyTakeaway,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Medium,
                    color = PrimaryBlueDark,
                    lineHeight = 15.sp
                )
            }
        }
    }
}

// ══════════════════════════════════════════════════════════════════════════
// SECTION 5: COMMON SPEAKING COLLOCATIONS & FIXED PHRASES
// ══════════════════════════════════════════════════════════════════════════
@Composable
private fun SpokenCollocationsSection(
    isHinglish: Boolean,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth().padding(horizontal = 16.dp)
    ) {
        SectionTitleHeader(
            title = if (isHinglish) "5. aam bolchal ke phrezes (Fixed Collocations)" else if (isOdia) OdiaTranslations.getBilingualOdia("5. Common Speaking Collocations", "5. aam bolchal ke phrezes (Fixed Collocations)") else "5. Common Speaking Collocations",
            subtitle = if (isHinglish) "wait for me, listen to me, talk to, look at, ask for, good at jaisee aadten" else if (isOdia) OdiaTranslations.getBilingualOdia("Fixed preposition pairings you must use naturally in English speech", "wait for me, listen to me, talk to, look at, ask for, good at jaisee aadten") else "Fixed preposition pairings you must use naturally in English speech",
            icon = Icons.Default.RecordVoiceOver,
            badgeColor = PrimaryBlue
        )

        Spacer(modifier = Modifier.height(12.dp))

        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            PrepositionsPartBData.spokenCollocations.forEach { item ->
                SpokenCollocationCard(item = item, isHinglish = isHinglish)
            }
        }
    }
}

@Composable
private fun SpokenCollocationCard(
    item: SpokenCollocationItem,
    isHinglish: Boolean,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "🌟 \"${item.phrase}\"",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryBlue
                )

                Text(
                    text = if (isOdia) OdiaTranslations.getBilingualOdia("", item.hindiMeaning) else item.hindiMeaning,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Medium,
                    color = TextSecondary
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Comparison row: Wrong vs Correct
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Wrong side
                Column(
                    modifier = Modifier.weight(1f).clip(RoundedCornerShape(8.dp)).background(ErrorContainer).padding(8.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Wrong",
                            tint = OnErrorContainer,
                            modifier = Modifier.size(13.dp)
                        )
                        Text(
                            text = if (isHinglish) "aam ghaltee" else if (isOdia) OdiaTranslations.getBilingualOdia("Wrong Habit", "aam ghaltee") else "Wrong Habit",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = OnErrorContainer
                        )
                    }
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = item.wrongHabit,
                        fontSize = 11.sp,
                        color = OnErrorContainer,
                        lineHeight = 15.sp
                    )
                }

                // Correct side
                Column(
                    modifier = Modifier.weight(1f).clip(RoundedCornerShape(8.dp)).background(SuccessContainer).padding(8.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.CheckCircle,
                            contentDescription = "Correct",
                            tint = OnSuccessContainer,
                            modifier = Modifier.size(13.dp)
                        )
                        Text(
                            text = if (isHinglish) "sahi treeka" else if (isOdia) OdiaTranslations.getBilingualOdia("Natural Spoken", "sahi treeka") else "Natural Spoken",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = OnSuccessContainer
                        )
                    }
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = item.correctSentenceEn,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = OnSuccessContainer,
                        lineHeight = 15.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = if (isHinglish) "arth: " + item.sentenceHi else if (isOdia) "ଅର୍ଥ: " + OdiaTranslations.getTranslation(item.correctSentenceEn, item.sentenceHi) else "",
                fontSize = 12.sp,
                color = TextSecondary,
                lineHeight = 17.sp
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "💡 " + item.spokenTip,
                fontSize = 11.sp,
                color = TextMuted,
                lineHeight = 15.sp
            )
        }
    }
}

// ══════════════════════════════════════════════════════════════════════════
// SECTION 6: REAL-LIFE SITUATIONS (Home, Work, Shopping, Travel, etc.)
// ══════════════════════════════════════════════════════════════════════════
@Composable
private fun RealLifeSituationsSection(
    isHinglish: Boolean,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth().padding(horizontal = 16.dp)
    ) {
        SectionTitleHeader(
            title = if (isHinglish) "6. dainik jeevan ki sthitiyan (Real-Life Situations)" else if (isOdia) OdiaTranslations.getBilingualOdia("6. Real-Life Situations", "6. dainik jeevan ki sthitiyan (Real-Life Situations)") else "6. Real-Life Situations",
            subtitle = if (isHinglish) "Home, Work, Shopping, Travel, Restaurant aur Daily Routine ke udaharan" else if (isOdia) OdiaTranslations.getBilingualOdia("Situational collections grouped by daily environments and practical tasks", "Home, Work, Shopping, Travel, Restaurant aur Daily Routine ke udaharan") else "Situational collections grouped by daily environments and practical tasks",
            icon = Icons.Default.Star,
            badgeColor = OnSuccessContainer
        )

        Spacer(modifier = Modifier.height(12.dp))

        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            PrepositionsPartBData.realLifeSituations.forEach { item ->
                RealLifeSituationCard(item = item, isHinglish = isHinglish)
            }
        }
    }
}

@Composable
private fun RealLifeSituationCard(
    item: RealLifeSituationItem,
    isHinglish: Boolean,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(text = item.iconTag, fontSize = 20.sp)
                Column {
                    Text(
                        text = if (isHinglish) item.situationThemeHi else if (isOdia) OdiaTranslations.getBilingualOdia(item.situationTheme, item.situationThemeHi) else item.situationTheme,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                    Text(
                        text = "${item.sentences.size} spoken examples",
                        fontSize = 11.sp,
                        color = TextMuted
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Sentences list
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                item.sentences.forEach { ex ->
                    Row(
                        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f)).padding(8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Box(
                            modifier = Modifier.clip(CircleShape).background(PrimaryBlueLight).padding(horizontal = 7.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = ex.highlightWord,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }

                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = ex.english,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Medium,
                                color = TextPrimary
                            )
                            Text(
                                text = if (isOdia) OdiaTranslations.getTranslation(ex.english, ex.hindi) else ex.hindi,
                                fontSize = 11.sp,
                                color = TextSecondary
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Practical Tip
            Row(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(PrimaryContainer.copy(alpha = 0.5f)).padding(horizontal = 10.dp, vertical = 7.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Lightbulb,
                    contentDescription = "Tip",
                    tint = PrimaryBlue,
                    modifier = Modifier.size(15.dp)
                )
                Text(
                    text = if (isHinglish) item.practicalTipHi else if (isOdia) OdiaTranslations.getBilingualOdia(item.practicalTip, item.practicalTipHi) else item.practicalTip,
                    fontSize = 11.sp,
                    color = PrimaryBlueDark,
                    lineHeight = 15.sp
                )
            }
        }
    }
}

// ══════════════════════════════════════════════════════════════════════════
// SECTION 7: MINI CONVERSATIONS & NATURAL DIALOGUES
// ══════════════════════════════════════════════════════════════════════════
@Composable
private fun MiniConversationsSection(
    isHinglish: Boolean,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth().padding(horizontal = 16.dp)
    ) {
        SectionTitleHeader(
            title = if (isHinglish) "7. svabhavik batcheet (Daily Mini Conversations)" else if (isOdia) OdiaTranslations.getBilingualOdia("7. Natural Daily Conversations", "7. svabhavik batcheet (Daily Mini Conversations)") else "7. Natural Daily Conversations",
            subtitle = if (isHinglish) "dekhen ki batcheet mein Prepositions svabhavik roop se kahan aur kaise phit hote hain" else if (isOdia) OdiaTranslations.getBilingualOdia("See how prepositions naturally integrate into fluid everyday English dialogues", "dekhen ki batcheet mein Prepositions svabhavik roop se kahan aur kaise phit hote hain") else "See how prepositions naturally integrate into fluid everyday English dialogues",
            icon = Icons.AutoMirrored.Filled.Chat,
            badgeColor = PrimaryBlue
        )

        Spacer(modifier = Modifier.height(12.dp))

        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            PrepositionsPartBData.miniConversations.forEach { conv ->
                MiniConversationCard(item = conv, isHinglish = isHinglish)
            }
        }
    }
}

@Composable
private fun MiniConversationCard(
    item: MiniConversationItem,
    isHinglish: Boolean,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.Chat,
                        contentDescription = "Chat",
                        tint = PrimaryBlue,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = if (isHinglish) item.scenarioTitleHi else if (isOdia) OdiaTranslations.getBilingualOdia(item.scenarioTitle, item.scenarioTitleHi) else item.scenarioTitle,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                }

                Box(
                    modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(PrimaryContainer).padding(horizontal = 8.dp, vertical = 3.dp)
                ) {
                    Text(
                        text = item.contextTag,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = PrimaryBlueDark
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Chat lines
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                item.dialogueLines.forEachIndexed { idx, line ->
                    val isSpeakerOne = idx % 2 == 0
                    DialogueBubble(
                        line = line,
                        isSpeakerOne = isSpeakerOne,
                        isHinglish = isHinglish,
                        isOdia = isOdia
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Learning Focus
            Row(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(SuccessContainer.copy(alpha = 0.5f)).padding(horizontal = 10.dp, vertical = 7.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = "Key Prepositions",
                    tint = OnSuccessContainer,
                    modifier = Modifier.size(15.dp)
                )
                Column {
                    Text(
                        text = if (isHinglish) "is batcheet mein pryukt mukhy Prepositions:" else if (isOdia) OdiaTranslations.getBilingualOdia("Key Preposition Phrasings:", "is batcheet mein pryukt mukhy Prepositions:") else "Key Preposition Phrasings:",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = OnSuccessContainer
                    )
                    Text(
                        text = item.learningFocus,
                        fontSize = 11.sp,
                        color = TextPrimary,
                        lineHeight = 15.sp
                    )
                }
            }
        }
    }
}

@Composable
private fun DialogueBubble(
    line: DialogueLine,
    isSpeakerOne: Boolean,
    isHinglish: Boolean,
    isOdia: Boolean,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = if (isSpeakerOne) Arrangement.Start else Arrangement.End
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(0.92f).clip(
                    RoundedCornerShape(
                        topStart = 12.dp,
                        topEnd = 12.dp,
                        bottomStart = if (isSpeakerOne) 2.dp else 12.dp,
                        bottomEnd = if (isSpeakerOne) 12.dp else 2.dp
                    )
                ).background(
                    if (isSpeakerOne)
                        PrimaryContainer.copy(alpha = 0.5f)
                    else
                        MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f)
                ).border(
                    width = 1.dp,
                    color = if (isSpeakerOne) PrimaryBlueLight else MaterialTheme.colorScheme.outlineVariant,
                    shape = RoundedCornerShape(
                        topStart = 12.dp,
                        topEnd = 12.dp,
                        bottomStart = if (isSpeakerOne) 2.dp else 12.dp,
                        bottomEnd = if (isSpeakerOne) 12.dp else 2.dp
                    )
                ).padding(10.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Box(
                    modifier = Modifier.size(18.dp).clip(CircleShape).background(if (isSpeakerOne) PrimaryBlue else AccentAmberDark),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = line.speaker.first().toString(),
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }

                Text(
                    text = line.speaker,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (isSpeakerOne) PrimaryBlueDark else TextPrimary
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            // English Text with highlights
            Text(
                text = line.textEn,
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium,
                color = TextPrimary,
                lineHeight = 18.sp
            )

            Spacer(modifier = Modifier.height(2.dp))

            // Hindi Text
            Text(
                text = if (isHinglish) line.textHi else if (isOdia) OdiaTranslations.getTranslation(line.textEn, line.textHi) else "",
                fontSize = 11.sp,
                color = TextSecondary,
                lineHeight = 15.sp
            )
        }
    }
}

// ══════════════════════════════════════════════════════════════════════════
// HELPER COMPOSABLES
// ══════════════════════════════════════════════════════════════════════════
@Composable
private fun SectionTitleHeader(
    title: String,
    subtitle: String,
    icon: ImageVector,
    badgeColor: Color,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Box(
            modifier = Modifier.size(34.dp).clip(CircleShape).background(badgeColor.copy(alpha = 0.15f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = badgeColor,
                modifier = Modifier.size(20.dp)
            )
        }

        Column {
            Text(
                text = title,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )
            Text(
                text = subtitle,
                fontSize = 11.sp,
                color = TextMuted,
                lineHeight = 15.sp
            )
        }
    }
}
