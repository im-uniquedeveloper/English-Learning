package com.example.englishapp.data

import android.content.Context
import android.content.SharedPreferences
import androidx.compose.runtime.Composable
import androidx.compose.runtime.compositionLocalOf

enum class LanguageMode(val displayName: String, val shortName: String) {
    ENGLISH("English", "EN"),
    HINGLISH("Hinglish", "HN"),
    ODIA("Odia", "OD")
}

val LocalLanguageMode = compositionLocalOf { LanguageMode.ENGLISH }

val isOdia: Boolean
    @Composable
    get() = LocalLanguageMode.current == LanguageMode.ODIA

val isHinglish: Boolean
    @Composable
    get() = LocalLanguageMode.current == LanguageMode.HINGLISH


class PreferencesManager(context: Context) {
    private val prefs: SharedPreferences =
        context.getSharedPreferences("english_learning_prefs", Context.MODE_PRIVATE)

    companion object {
        private const val KEY_USERNAME = "user_name"
        private const val KEY_LANGUAGE = "language_mode"
        private const val KEY_SENTENCE_COMPLETED = "sentence_completed"
        private const val KEY_SENTENCE_SCORE = "sentence_score"
        private const val KEY_SENTENCE_TOTAL = "sentence_total"
        private const val KEY_POS_COMPLETED = "pos_completed"
        private const val KEY_POS_SCORE = "pos_score"
        private const val KEY_POS_TOTAL = "pos_total"
        private const val KEY_LAST_TOPIC_DEST = "last_topic_dest"
        private const val KEY_LAST_TOPIC_TITLE = "last_topic_title"
        private const val KEY_LAST_TOPIC_MODULE = "last_topic_module"
        private const val KEY_DAILY_PRACTICE_COMPLETED = "daily_practice_completed"
    }

    fun getLastTopicDestination(): String {
        val dest = prefs.getString(KEY_LAST_TOPIC_DEST, "BE_VERB") ?: "BE_VERB"
        return if (dest == "DO_VERB") "BE_VERB" else dest
    }

    fun getLastTopicTitle(): String {
        val title = prefs.getString(KEY_LAST_TOPIC_TITLE, "Be Verbs (is/am/are/was/were)") ?: "Be Verbs (is/am/are/was/were)"
        return if (title.contains("Do Verb", ignoreCase = true) || title.contains("do/does/did", ignoreCase = true)) {
            "Be Verbs (is/am/are/was/were)"
        } else {
            title
        }
    }

    fun getLastTopicModule(): String {
        return prefs.getString(KEY_LAST_TOPIC_MODULE, "Foundation") ?: "Foundation"
    }

    fun saveLastTopic(dest: String, title: String, module: String) {
        prefs.edit()
            .putString(KEY_LAST_TOPIC_DEST, dest)
            .putString(KEY_LAST_TOPIC_TITLE, title)
            .putString(KEY_LAST_TOPIC_MODULE, module)
            .apply()
    }

    fun isDailyPracticeCompleted(): Boolean {
        return prefs.getBoolean(KEY_DAILY_PRACTICE_COMPLETED, false)
    }

    fun setDailyPracticeCompleted(completed: Boolean) {
        prefs.edit().putBoolean(KEY_DAILY_PRACTICE_COMPLETED, completed).apply()
    }

    fun getUsername(): String {
        return prefs.getString(KEY_USERNAME, "") ?: ""
    }

    fun saveUsername(name: String) {
        prefs.edit().putString(KEY_USERNAME, name.trim()).apply()
    }

    fun getLanguageMode(): LanguageMode {
        val raw = prefs.getString(KEY_LANGUAGE, LanguageMode.ENGLISH.name)
        return try {
            LanguageMode.valueOf(raw ?: LanguageMode.ENGLISH.name)
        } catch (_: Exception) {
            LanguageMode.ENGLISH
        }
    }

    fun saveLanguageMode(mode: LanguageMode) {
        prefs.edit().putString(KEY_LANGUAGE, mode.name).apply()
    }

    fun getSentenceProgress(): SentenceProgress {
        val completed = prefs.getBoolean(KEY_SENTENCE_COMPLETED, false)
        val score = prefs.getInt(KEY_SENTENCE_SCORE, 0)
        val total = prefs.getInt(KEY_SENTENCE_TOTAL, 0)
        return SentenceProgress(completed = completed, score = score, total = total)
    }

    fun saveSentenceProgress(score: Int, total: Int) {
        prefs.edit()
            .putBoolean(KEY_SENTENCE_COMPLETED, true)
            .putInt(KEY_SENTENCE_SCORE, score)
            .putInt(KEY_SENTENCE_TOTAL, total)
            .apply()
    }

    fun getPartsOfSpeechProgress(): SentenceProgress {
        val completed = prefs.getBoolean(KEY_POS_COMPLETED, false)
        val score = prefs.getInt(KEY_POS_SCORE, 0)
        val total = prefs.getInt(KEY_POS_TOTAL, 0)
        return SentenceProgress(completed = completed, score = score, total = total)
    }

    fun savePartsOfSpeechProgress(score: Int, total: Int) {
        prefs.edit()
            .putBoolean(KEY_POS_COMPLETED, true)
            .putInt(KEY_POS_SCORE, score)
            .putInt(KEY_POS_TOTAL, total)
            .apply()
    }

    fun clearAll() {
        prefs.edit().clear().apply()
    }
}

data class SentenceProgress(
    val completed: Boolean = false,
    val score: Int = 0,
    val total: Int = 0
) {
    val percentage: Int
        get() = if (total > 0) ((score.toFloat() / total) * 100).toInt() else 0
}
