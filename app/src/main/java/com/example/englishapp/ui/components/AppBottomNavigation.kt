package com.example.englishapp.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.StickyNote2
import androidx.compose.material.icons.outlined.AutoStories
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Psychology
import androidx.compose.material.icons.outlined.RecordVoiceOver
import androidx.compose.material.icons.outlined.StickyNote2
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.englishapp.data.LanguageMode
import com.example.englishapp.data.LocalLanguageMode
import com.example.englishapp.ui.AppDestination
import com.example.englishapp.ui.theme.PrimaryBlue
import com.example.englishapp.ui.theme.PrimaryContainer
import com.example.englishapp.ui.theme.TextMuted
import com.example.englishapp.ui.theme.TextPrimary

enum class BottomNavTab(
    val title: String,
    val odiaTitle: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
) {
    HOME(
        title = "Home",
        odiaTitle = "ହୋମ୍",
        selectedIcon = Icons.Filled.Home,
        unselectedIcon = Icons.Outlined.Home,
        testTag = "nav_tab_home"
    ),
    GRAMMAR(
        title = "Grammar",
        odiaTitle = "ବ୍ୟାକରଣ",
        selectedIcon = Icons.Filled.AutoStories,
        unselectedIcon = Icons.Outlined.AutoStories,
        testTag = "nav_tab_grammar"
    ),
    SPOKEN(
        title = "Spoken",
        odiaTitle = "ସ୍ପୋକେନ୍",
        selectedIcon = Icons.Filled.RecordVoiceOver,
        unselectedIcon = Icons.Outlined.RecordVoiceOver,
        testTag = "nav_tab_spoken"
    ),
    PRACTICE(
        title = "Practice",
        odiaTitle = "ଅଭ୍ୟାସ",
        selectedIcon = Icons.Filled.Psychology,
        unselectedIcon = Icons.Outlined.Psychology,
        testTag = "nav_tab_practice"
    ),
    DAILY_NOTES(
        title = "Daily Notes",
        odiaTitle = "ଦୈନନ୍ଦିନ ନୋଟ୍ସ",
        selectedIcon = Icons.Filled.StickyNote2,
        unselectedIcon = Icons.Outlined.StickyNote2,
        testTag = "nav_tab_daily_notes"
    );

    fun getLabel(languageMode: LanguageMode): String {
        return when (languageMode) {
            LanguageMode.ODIA -> odiaTitle
            else -> title
        }
    }
}

/**
 * Determines the active bottom navigation tab given the current application destination.
 */
fun getActiveBottomTab(destination: AppDestination): BottomNavTab {
    return when (destination) {
        AppDestination.HOME -> BottomNavTab.HOME
        AppDestination.SPOKEN -> BottomNavTab.SPOKEN
        AppDestination.PRACTICE -> BottomNavTab.PRACTICE
        AppDestination.DAILY_NOTES -> BottomNavTab.DAILY_NOTES
        AppDestination.ONBOARDING -> BottomNavTab.HOME
        else -> BottomNavTab.GRAMMAR // All grammar topics (Grammar, Foundation, Core, Basic-Advanced, Tenses, etc.) highlight Grammar
    }
}

/**
 * Clean, fixed, responsive bottom navigation bar with 5 tabs:
 * 1. Home
 * 2. Grammar
 * 3. Spoken
 * 4. Practice
 * 5. Daily Notes
 */
@Composable
fun AppBottomNavigationBar(
    currentDestination: AppDestination,
    onTabSelected: (BottomNavTab) -> Unit,
    modifier: Modifier = Modifier,
    currentLanguageMode: LanguageMode = LocalLanguageMode.current
) {
    val activeTab = getActiveBottomTab(currentDestination)

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .shadow(elevation = 8.dp, spotColor = Color(0x1A000000))
            .testTag("app_bottom_navigation_bar"),
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = 3.dp
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(62.dp)
                    .padding(horizontal = 6.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically
            ) {
                BottomNavTab.entries.forEach { tab ->
                    val isSelected = tab == activeTab

                    val iconTint by animateColorAsState(
                        targetValue = if (isSelected) PrimaryBlue else TextMuted,
                        animationSpec = tween(150),
                        label = "tab_icon_tint"
                    )

                    val textWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                    val textColor by animateColorAsState(
                        targetValue = if (isSelected) PrimaryBlue else TextMuted,
                        animationSpec = tween(150),
                        label = "tab_text_color"
                    )

                    val pillBgColor by animateColorAsState(
                        targetValue = if (isSelected) PrimaryContainer.copy(alpha = 0.65f) else Color.Transparent,
                        animationSpec = tween(150),
                        label = "tab_pill_bg"
                    )

                    val tabLabel = tab.getLabel(currentLanguageMode)

                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .height(54.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = ripple(bounded = true),
                                role = Role.Tab,
                                onClick = { onTabSelected(tab) }
                            )
                            .padding(vertical = 2.dp)
                            .testTag(tab.testTag),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        // Indicator pill around the icon
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(14.dp))
                                .background(pillBgColor)
                                .padding(horizontal = 12.dp, vertical = 2.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = if (isSelected) tab.selectedIcon else tab.unselectedIcon,
                                contentDescription = tabLabel,
                                tint = iconTint,
                                modifier = Modifier.size(22.dp)
                            )
                        }

                        Text(
                            text = tabLabel,
                            fontSize = 10.5.sp,
                            fontWeight = textWeight,
                            color = textColor,
                            textAlign = TextAlign.Center,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.padding(top = 2.dp)
                        )
                    }
                }
            }
        }
    }
}
