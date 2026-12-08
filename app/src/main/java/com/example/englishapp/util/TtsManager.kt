package com.example.englishapp.util

import android.content.Context
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.speech.tts.Voice
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Locale

/**
 * Natural, patient English classroom teacher Text-To-Speech engine.
 *
 * Provides clear, articulate delivery with a neutral, easy-on-the-ear Indian English accent.
 * - Strips UI labels, bullet points, and markdown prefixes so it sticks directly to the core definition.
 * - Replaces technical shortcuts (e.g. S + V + O, V1, V2, V-ing, e.g., i.e.) with natural spoken teacher phrasing.
 * - Completely silences punctuation reading (no "comma", "bracket", "quote", "colon", "hyphen").
 * - Paced steadily at 0.86x for patient, classroom-like clarity.
 */
object TtsManager {
    private var tts: TextToSpeech? = null
    private var isInitialized = false
    private var pendingSpeechText: String? = null

    private var teacherVoice: Voice? = null

    private val _currentlyPlayingText = MutableStateFlow<String?>(null)
    val currentlyPlayingText: StateFlow<String?> = _currentlyPlayingText.asStateFlow()

    fun init(context: Context) {
        if (tts != null) return
        val appContext = context.applicationContext
        tts = TextToSpeech(appContext) { status ->
            if (status == TextToSpeech.SUCCESS) {
                isInitialized = true
                discoverBestTeacherVoice()

                tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                    override fun onStart(utteranceId: String?) {}

                    override fun onDone(utteranceId: String?) {
                        _currentlyPlayingText.value = null
                    }

                    @Deprecated("Deprecated in Java")
                    override fun onError(utteranceId: String?) {
                        _currentlyPlayingText.value = null
                    }

                    override fun onError(utteranceId: String?, errorCode: Int) {
                        _currentlyPlayingText.value = null
                    }
                })

                pendingSpeechText?.let { text ->
                    speakEnglishText(text)
                    pendingSpeechText = null
                }
            }
        }
    }

    private fun discoverBestTeacherVoice() {
        val engine = tts ?: return
        try {
            val voices = engine.voices ?: return

            // Look for high-quality neutral Indian English voices (en-IN / en_IN)
            teacherVoice = voices.firstOrNull { voice ->
                val loc = voice.locale
                (loc.language.equals("en", ignoreCase = true) && loc.country.equals("IN", ignoreCase = true)) &&
                        !voice.isNetworkConnectionRequired &&
                        (voice.name.contains("local", ignoreCase = true) || voice.quality >= Voice.QUALITY_HIGH)
            } ?: voices.firstOrNull { voice ->
                val loc = voice.locale
                (loc.language.equals("en", ignoreCase = true) && loc.country.equals("IN", ignoreCase = true)) &&
                        !voice.isNetworkConnectionRequired
            } ?: voices.firstOrNull { voice ->
                val loc = voice.locale
                loc.language.equals("en", ignoreCase = true) && loc.country.equals("IN", ignoreCase = true)
            } ?: voices.firstOrNull { voice ->
                voice.name.contains("en-in", ignoreCase = true) || voice.name.contains("en_in", ignoreCase = true)
            } ?: voices.firstOrNull { voice ->
                voice.locale.language.equals("en", ignoreCase = true) && !voice.isNetworkConnectionRequired
            } ?: voices.firstOrNull { voice ->
                voice.locale.language.equals("en", ignoreCase = true)
            }
        } catch (_: Exception) {
            // Fallback gracefully
        }
    }

    /**
     * Checks whether text contains Odia characters (Unicode Oriya block U+0B00..U+0B7F).
     */
    fun hasOdiaCharacters(text: String): Boolean {
        for (char in text) {
            val block = Character.UnicodeBlock.of(char)
            if (block == Character.UnicodeBlock.ORIYA || (char.code in 0x0B00..0x0B7F)) {
                return true
            }
        }
        return false
    }

    /**
     * Checks if the text has Devanagari characters (Unicode Devanagari block).
     */
    fun hasDevanagariCharacters(text: String): Boolean {
        for (char in text) {
            val block = Character.UnicodeBlock.of(char)
            if (block == Character.UnicodeBlock.DEVANAGARI) {
                return true
            }
        }
        return false
    }

    /**
     * Determines whether the given text is valid, speakable English definition text.
     * Rejects all Odia text, Odia languages, and non-English scripts.
     */
    fun isSpeakableText(rawText: String, languageCode: String? = null): Boolean {
        if (rawText.isBlank()) return false

        // Disallow Odia language or Odia script
        if (languageCode?.equals("or", ignoreCase = true) == true ||
            languageCode?.equals("odia", ignoreCase = true) == true ||
            languageCode?.equals("ori", ignoreCase = true) == true ||
            hasOdiaCharacters(rawText)
        ) {
            return false
        }

        // Disallow Devanagari Hindi (since Hindi audio is disabled)
        if (languageCode?.equals("hi", ignoreCase = true) == true ||
            languageCode?.equals("hin", ignoreCase = true) == true ||
            hasDevanagariCharacters(rawText)
        ) {
            return false
        }

        // Must contain at least one English/Latin letter
        var hasLatinLetter = false
        for (char in rawText) {
            if ((char in 'a'..'z') || (char in 'A'..'Z')) {
                hasLatinLetter = true
                break
            }
        }

        return hasLatinLetter
    }

    /**
     * Speaks the definition text using a clear, patient teacher voice.
     */
    fun speak(context: Context, rawText: String, languageCode: String? = null) {
        if (!isSpeakableText(rawText, languageCode)) {
            return
        }

        // Toggle off if already playing the exact text
        if (_currentlyPlayingText.value == rawText) {
            stop()
            return
        }

        if (tts == null || !isInitialized) {
            init(context)
            pendingSpeechText = rawText
            return
        }

        speakEnglishText(rawText)
    }

    private fun speakEnglishText(rawText: String) {
        val engine = tts ?: return
        try {
            val localeIn = Locale("en", "IN")

            // Assign best teacher voice
            if (teacherVoice != null) {
                try { engine.voice = teacherVoice } catch (_: Exception) {}
            }

            if (engine.isLanguageAvailable(localeIn) >= TextToSpeech.LANG_AVAILABLE) {
                engine.language = localeIn
            } else {
                engine.language = Locale.ENGLISH
            }

            // Steady, patient, classroom-like pace with natural, warm pitch
            engine.setSpeechRate(0.86f)
            engine.setPitch(1.0f)

            val conversationalText = preparePatientTeacherExplanation(rawText)

            _currentlyPlayingText.value = rawText
            engine.stop()
            engine.speak(
                conversationalText,
                TextToSpeech.QUEUE_FLUSH,
                null,
                "eng_teacher_${System.currentTimeMillis()}"
            )
        } catch (e: Exception) {
            _currentlyPlayingText.value = null
        }
    }

    fun stop() {
        try {
            tts?.stop()
        } catch (_: Exception) {
            // ignore
        }
        _currentlyPlayingText.value = null
    }

    fun shutdown() {
        try {
            tts?.stop()
            tts?.shutdown()
            tts = null
            isInitialized = false
            _currentlyPlayingText.value = null
        } catch (_: Exception) {
            // ignore
        }
    }

    /**
     * Cleans UI labels, symbols, and formatting, turning raw definitions into
     * clear, smooth, natural teacher explanations.
     */
    fun preparePatientTeacherExplanation(text: String): String {
        var clean = text

        // 1. Remove emojis and visual icons
        clean = clean.replace(Regex("[\\p{So}\\p{Cn}\\uD83C-\\uDBFF\\uDC00-\\uDFFF\\u2600-\\u26FF\\u2700-\\u27BF\\uFE00-\\uFE0F]"), " ")
        clean = clean.replace(Regex("[💡👉📌✨⭐❌✅💬🎯🌟🔥🔍•▪▫★☆▶◀✔✕]"), " ")

        // 2. Strip UI labels and prefixes at the start of text or lines
        clean = clean.replace(Regex("(?i)^(Definition|Meaning|Role|Explanation|Rule|Pattern|Formula|Note|Tip|Usage|Key Point|Concept)\\s*:\\s*"), "")
        clean = clean.replace(Regex("(?i)\\b(Rule|Pattern|Step|Tip|Point)\\s+\\d+\\s*:\\s*"), "")
        clean = clean.replace(Regex("(?i)^(Q|Question)\\s*\\d*\\s*:\\s*"), "")

        // 3. Expand grammar and structural shortcuts for effortless listening
        clean = clean.replace(Regex("(?i)\\bS\\s*\\+\\s*V\\s*\\+\\s*O\\b"), "Subject plus Verb plus Object")
        clean = clean.replace(Regex("(?i)\\bS\\s*\\+\\s*V\\b"), "Subject plus Verb")
        clean = clean.replace(Regex("(?i)\\bV1\\b"), "base verb")
        clean = clean.replace(Regex("(?i)\\bV2\\b"), "past tense verb")
        clean = clean.replace(Regex("(?i)\\bV3\\b"), "past participle")
        clean = clean.replace(Regex("(?i)\\bV-ing\\b|\\bVing\\b"), "verb ending in ing")
        clean = clean.replace(Regex("(?i)\\be\\.g\\.\\b|\\bex\\.\\b|\\beg\\.\\b"), " for example, ")
        clean = clean.replace(Regex("(?i)\\bi\\.e\\.\\b"), " that is, ")
        clean = clean.replace(Regex("(?i)\\betc\\.?\\b"), " and so on ")
        clean = clean.replace(Regex("(?i)\\bvs\\.?\\b"), " versus ")
        clean = clean.replace(Regex("(?i)\\bw/o\\b"), " without ")
        clean = clean.replace(Regex("(?i)\\bw/\\b"), " with ")
        clean = clean.replace(Regex("(?i)\\bb/w\\b"), " between ")
        clean = clean.replace("❌", " incorrect ")
        clean = clean.replace("✅", " correct ")
        clean = clean.replace("+", " plus ")
        clean = clean.replace("/", " or ")
        clean = clean.replace("&", " and ")
        clean = clean.replace("→", " becomes ")
        clean = clean.replace("->", " becomes ")
        clean = clean.replace("=", " equals ")

        // 4. Replace brackets, parentheses, and braces with gentle natural breath pauses (commas)
        clean = clean.replace(Regex("[\\(\\[\\{]"), ", ")
        clean = clean.replace(Regex("[\\)\\]\\}]"), ", ")

        // 5. Replace colons and semicolons with pauses so TTS never says "colon" or "semicolon"
        clean = clean.replace(":", ", ")
        clean = clean.replace(";", ", ")

        // 6. Remove quotation marks, asterisks, hashtags, underscores, tildes, backslashes, pipes
        clean = clean.replace(Regex("[\"\'“”‘’`*#_~|\\\\^]"), " ")

        // 7. Replace dashes, hyphens, bullet markers with natural pauses
        clean = clean.replace(Regex("[—–-]"), " ")

        // 8. Normalize repeated punctuation
        clean = clean.replace(Regex("\\.{2,}"), ".")
        clean = clean.replace(Regex(",{2,}"), ",")
        clean = clean.replace(Regex("!{2,}"), "!")
        clean = clean.replace(Regex("\\?{2,}"), "?")

        // 9. Format spacing around punctuation for natural, unhurried teacher pauses
        clean = clean.replace(Regex("\\s+,\\s*"), ", ")
        clean = clean.replace(Regex("\\s+\\.\\s*"), ". ")
        clean = clean.replace(Regex("\\s+\\?\\s*"), "? ")
        clean = clean.replace(Regex("\\s+!\\s*"), "! ")
        clean = clean.replace(Regex(",\\s*,"), ",")
        clean = clean.replace(Regex(",\\s*\\."), ".")
        clean = clean.replace(Regex("\\s+"), " ").trim()

        return clean
    }
}
