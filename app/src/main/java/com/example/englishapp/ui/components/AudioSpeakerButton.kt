package com.example.englishapp.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.englishapp.ui.theme.PrimaryBlueLight
import com.example.englishapp.util.TtsManager

/**
 * A clean, compact speaker button for playing English definition text aloud.
 * If the definition is in Odia or contains non-English scripts, this Composable
 * gracefully renders nothing to avoid dead or non-functional buttons.
 */
@Composable
fun AudioSpeakerButton(
    textToSpeak: String,
    modifier: Modifier = Modifier,
    languageCode: String? = null,
    tint: Color = PrimaryBlueLight,
    backgroundColor: Color = tint.copy(alpha = 0.12f),
    activeColor: Color = MaterialTheme.colorScheme.primary,
    activeBgColor: Color = MaterialTheme.colorScheme.primary.copy(alpha = 0.22f),
    size: Dp = 34.dp,
    iconSize: Dp = 18.dp,
    testTag: String = "audio_speaker_button"
) {
    // If text is not speakable (e.g. Odia text or blank), do not render any button
    if (!TtsManager.isSpeakableText(textToSpeak, languageCode)) {
        return
    }

    val context = LocalContext.current
    val currentlyPlaying by TtsManager.currentlyPlayingText.collectAsState()
    val isPlaying = currentlyPlaying == textToSpeak && textToSpeak.isNotBlank()

    val currentTint by animateColorAsState(
        targetValue = if (isPlaying) activeColor else tint,
        animationSpec = tween(200),
        label = "speaker_tint"
    )
    val currentBg by animateColorAsState(
        targetValue = if (isPlaying) activeBgColor else backgroundColor,
        animationSpec = tween(200),
        label = "speaker_bg"
    )

    Box(
        modifier = modifier
            .size(size)
            .clip(CircleShape)
            .background(currentBg)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = ripple(bounded = true, radius = size / 2),
                role = Role.Button,
                onClick = {
                    TtsManager.speak(context, textToSpeak, languageCode)
                }
            )
            .testTag(testTag),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = if (isPlaying) Icons.Default.GraphicEq else Icons.AutoMirrored.Filled.VolumeUp,
            contentDescription = if (isPlaying) "Stop audio" else "Play definition audio",
            tint = currentTint,
            modifier = Modifier.size(iconSize)
        )
    }
}
