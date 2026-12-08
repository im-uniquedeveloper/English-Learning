package com.example.englishapp.data

/**
 * Difficulty level of the sentence
 */
enum class DifficultyLevel(
    val code: String,
    val titleEn: String,
    val titleHi: String,
    val titleOr: String
) {
    BEGINNER("beginner", "Beginner", "Aasan (Basic)", "ପ୍ରାରମ୍ଭିକ"),
    INTERMEDIATE("intermediate", "Intermediate", "Madhyam (Medium)", "ମାଧ୍ୟମିକ"),
    ADVANCED("advanced", "Advanced", "Uchcha (Advanced)", "ଉଚ୍ଚ ସ୍ତର");

    fun getDisplayName(mode: LanguageMode): String = when (mode) {
        LanguageMode.ENGLISH -> titleEn
        LanguageMode.HINGLISH -> titleHi
        LanguageMode.ODIA -> titleOr
    }
}

/**
 * Grammar Section classification
 */
enum class GrammarSection(
    val code: String,
    val titleEn: String,
    val titleHi: String,
    val titleOr: String
) {
    FOUNDATION("foundation", "Foundation", "Buniyad", "ମୂଳଦୁଆ"),
    CORE("core", "Core Grammar", "Mukhya Vyakaran", "ମୁଖ୍ୟ ବ୍ୟାକରଣ"),
    BASIC_ADVANCED("basic_advanced", "Basic-Advanced", "Basic se Advanced", "ଉନ୍ନତ ପ୍ରୟୋଗ");

    fun getDisplayName(mode: LanguageMode): String = when (mode) {
        LanguageMode.ENGLISH -> titleEn
        LanguageMode.HINGLISH -> titleHi
        LanguageMode.ODIA -> titleOr
    }
}

/**
 * Granular Grammar Topic mapping across all sections
 */
enum class GrammarTopic(
    val code: String,
    val section: GrammarSection,
    val titleEn: String,
    val titleHi: String,
    val titleOr: String,
    val defaultTags: List<String>
) {
    // Foundation Topics (5 active topics)
    SENTENCE_STRUCTURE("sentence_structure", GrammarSection.FOUNDATION, "Sentence Structure", "Vakya Sanrachna", "ବାକ୍ୟ ଗଠନ", listOf("foundation", "syntax", "word_order")),
    PARTS_OF_SPEECH("parts_of_speech", GrammarSection.FOUNDATION, "Parts of Speech", "Shabd Bhed", "ପଦ ପ୍ରକରଣ", listOf("foundation", "pos", "classification")),
    BE_VERB("be_verb", GrammarSection.FOUNDATION, "Be Verb (is/am/are/was/were)", "Be Kriya", "Be କ୍ରିୟା", listOf("foundation", "be_verb", "state_of_being")),
    HAVE_VERB("have_verb", GrammarSection.FOUNDATION, "Have Verb (has/have/had)", "Have Kriya", "Have କ୍ରିୟା", listOf("foundation", "have_verb", "possession")),
    SUBJECT_VERB_AGREEMENT("subject_verb_agreement", GrammarSection.FOUNDATION, "Subject-Verb Agreement", "Karta-Kriya Mel", "କର୍ତ୍ତା-କ୍ରିୟା ସଙ୍ଗତି", listOf("foundation", "agreement", "singular_plural")),

    // Core Topics & Future Integrations
    DO_VERB("do_verb", GrammarSection.CORE, "Do Verb (do/does/did)", "Do Kriya", "Do କ୍ରିୟା", listOf("core", "do_verb", "auxiliary", "tenses_questions")),
    TENSES("tenses", GrammarSection.CORE, "Tenses", "Kaal (Tenses)", "କାଳ", listOf("core", "tenses", "time_flow")),
    MODALS("modals", GrammarSection.CORE, "Modals (can/should/must)", "Modals Kriya", "ମୋଡାଲ୍ସ", listOf("core", "modals", "obligation", "possibility")),
    WH_QUESTIONS("wh_questions", GrammarSection.CORE, "Wh Questions", "Prashnavachak Vakya", "Wh ପ୍ରଶ୍ନ", listOf("core", "questions", "interrogative")),
    ARTICLES("articles", GrammarSection.CORE, "Articles (a/an/the)", "Articles Niyam", "ଆର୍ଟିକିଲ୍ସ", listOf("core", "articles", "determiners")),
    PREPOSITIONS("prepositions", GrammarSection.CORE, "Prepositions (in/on/at)", "Sthiti Suchak Shabd", "ଅବ୍ୟୟ", listOf("core", "prepositions", "location_time")),
    CONJUNCTIONS("conjunctions", GrammarSection.CORE, "Conjunctions (and/but/so)", "Yojak Shabd", "ସଂଯୋଜକ", listOf("core", "conjunctions", "linking")),
    IMPERATIVES_AND_REQUESTS("imperatives", GrammarSection.CORE, "Imperatives & Requests", "Aadesh aur Nivedan", "ଆଦେଶ ଓ ଅନୁରୋଧ", listOf("core", "imperatives", "requests", "commands")),

    // Basic-Advanced Topics
    COMPARATIVES("comparatives", GrammarSection.BASIC_ADVANCED, "Comparatives & Superlatives", "Tulnatmak Shabd", "ତୁଳନାତ୍ମକ ବିଶେଷଣ", listOf("advanced", "adjectives", "comparison")),
    CONDITIONALS("conditionals", GrammarSection.BASIC_ADVANCED, "Conditionals (If / When)", "Shart Wale Vakya", "ସର୍ତ୍ତମୂଳକ ବାକ୍ୟ", listOf("advanced", "conditionals", "if_clauses")),
    PASSIVE_VOICE("passive_voice", GrammarSection.BASIC_ADVANCED, "Passive Voice", "Karmavachya", "କର୍ମବାଚ୍ୟ", listOf("advanced", "passive_voice", "active_passive")),
    REPORTED_SPEECH("reported_speech", GrammarSection.BASIC_ADVANCED, "Reported Speech", "Pratyaksh-Apratyaksh", "ପରୋକ୍ଷ ଉକ୍ତି", listOf("advanced", "narration", "reported_speech"));

    fun getDisplayName(mode: LanguageMode): String = when (mode) {
        LanguageMode.ENGLISH -> titleEn
        LanguageMode.HINGLISH -> titleHi
        LanguageMode.ODIA -> titleOr
    }
}

/**
 * Tense classification
 */
enum class TenseCategory(
    val code: String,
    val titleEn: String
) {
    PRESENT_SIMPLE("present_simple", "Present Simple"),
    PRESENT_CONTINUOUS("present_continuous", "Present Continuous"),
    PRESENT_PERFECT("present_perfect", "Present Perfect"),
    PRESENT_PERFECT_CONTINUOUS("present_perfect_continuous", "Present Perfect Continuous"),
    PAST_SIMPLE("past_simple", "Past Simple"),
    PAST_CONTINUOUS("past_continuous", "Past Continuous"),
    PAST_PERFECT("past_perfect", "Past Perfect"),
    PAST_PERFECT_CONTINUOUS("past_perfect_continuous", "Past Perfect Continuous"),
    FUTURE_SIMPLE("future_simple", "Future Simple"),
    FUTURE_CONTINUOUS("future_continuous", "Future Continuous"),
    FUTURE_PERFECT("future_perfect", "Future Perfect"),
    FUTURE_PERFECT_CONTINUOUS("future_perfect_continuous", "Future Perfect Continuous")
}

/**
 * Sentence structure type
 */
enum class SentenceFormType(
    val code: String,
    val titleEn: String,
    val titleHi: String,
    val titleOr: String
) {
    AFFIRMATIVE("affirmative", "Affirmative (Positive)", "Sakaratmak", "ହଁ-ସୂଚକ ବାକ୍ୟ"),
    NEGATIVE("negative", "Negative", "Nakaratmak", "ନାହିଁ-ସୂଚକ ବାକ୍ୟ"),
    INTERROGATIVE("interrogative", "Interrogative (Question)", "Prashnavachak", "ପ୍ରଶ୍ନବାଚକ ବାକ୍ୟ"),
    IMPERATIVE("imperative", "Imperative (Command/Request)", "Aadesh / Anurodh", "ଆଦେଶ/ଅନୁରୋଧ"),
    EXCLAMATORY("exclamatory", "Exclamatory", "Vismayadi", "ବିସ୍ମୟସୂଚକ ବାକ୍ୟ");

    fun getDisplayName(mode: LanguageMode): String = when (mode) {
        LanguageMode.ENGLISH -> titleEn
        LanguageMode.HINGLISH -> titleHi
        LanguageMode.ODIA -> titleOr
    }
}

/**
 * Practice modes for a sentence across Foundation and Core grammar
 */
enum class PracticeType(
    val code: String,
    val titleEn: String,
    val titleHi: String,
    val titleOr: String
) {
    // Primary 6 Practice Types
    FILL_IN_THE_BLANKS("fill_in_the_blanks", "Fill in the Blanks", "Khali Jagah Bharein", "ଶୂନ୍ୟସ୍ଥାନ ପୂରଣ"),
    TRANSLATION_AND_CONVERSION("translation_conversion", "Translation & Conversion", "Anuvad aur Conversion", "ଅନୁବାଦ ଓ ରୂପାନ୍ତରଣ"),
    QUESTION_AND_ANSWER("qa", "Q&A", "Sawal-Jawab (Q&A)", "ପ୍ରଶ୍ନୋତ୍ତର"),
    SPOT_AND_FIX("spot_fix", "Spot & Fix", "Galti Dhoondo aur Sudharo", "ତ୍ରୁଟି ଖୋଜ ଓ ସଂଶୋଧନ କର"),
    REAL_LIFE_DIALOGUES("dialogues", "Real-Life Dialogues", "Asli Baatcheet (Dialogues)", "ବାସ୍ତବ କଥୋପକଥନ"),
    MIXED_FINAL_TEST("mixed_test", "Mixed Final Test", "Mishrit Final Test", "ମିଶ୍ରିତ ଅନ୍ତିମ ପରୀକ୍ଷା"),

    // Secondary / Legacy Practice Modes for compatibility
    MULTIPLE_CHOICE("mcq", "Multiple Choice", "Vikalp Chunein", "ବହୁବିକଳ୍ପ ପ୍ରଶ୍ନ"),
    FILL_IN_THE_BLANK("fill_blank", "Fill in the Blank", "Khali Jagah Bharein", "ଶୂନ୍ୟସ୍ଥାନ ପୂରଣ"),
    SENTENCE_REORDERING("reorder", "Sentence Building", "Vakya Banayein", "ବାକ୍ୟ ପୁନର୍ଗଠନ"),
    TRANSLATION_PRACTICE("translation", "Translation Practice", "Anuvad Abhyas", "ଅନୁବାଦ ଅଭ୍ୟାସ"),
    ERROR_DETECTION("error_fix", "Error Correction", "Galti Sudharein", "ତ୍ରୁଟି ସଂଶୋଧନ"),
    SPEAKING_DRILL("speaking", "Speaking Flow", "Bolne Ka Abhyas", "କଥନ ଅଭ୍ୟାସ");

    fun getDisplayName(mode: LanguageMode): String = when (mode) {
        LanguageMode.ENGLISH -> titleEn
        LanguageMode.HINGLISH -> titleHi
        LanguageMode.ODIA -> titleOr
    }

    companion object {
        val foundationPracticeTypes = listOf(
            FILL_IN_THE_BLANKS,
            TRANSLATION_AND_CONVERSION,
            QUESTION_AND_ANSWER,
            SPOT_AND_FIX,
            REAL_LIFE_DIALOGUES,
            MIXED_FINAL_TEST
        )
    }
}

/**
 * Multi-language translation representation
 */
data class BilingualTranslation(
    val english: String,
    val hinglish: String,
    val odia: String
) {
    fun getText(mode: LanguageMode): String = when (mode) {
        LanguageMode.ENGLISH -> english
        LanguageMode.HINGLISH -> hinglish
        LanguageMode.ODIA -> odia
    }
}

/**
 * Central Sentence Bank item model
 */
data class SentenceBankItem(
    val id: String,
    val section: GrammarSection,
    val topic: GrammarTopic,
    val sentence: String,
    val translation: BilingualTranslation,
    val level: DifficultyLevel = DifficultyLevel.BEGINNER,
    val tense: TenseCategory? = null,
    val sentenceType: SentenceFormType = SentenceFormType.AFFIRMATIVE,
    val practiceTypes: Set<PracticeType> = setOf(PracticeType.MULTIPLE_CHOICE, PracticeType.FILL_IN_THE_BLANK),
    val tags: Set<String> = emptySet(),
    
    // Optional practice metadata for direct practice rendering
    val promptQuestion: BilingualTranslation? = null,
    val blankedSentence: String? = null,
    val options: List<String> = emptyList(),
    val correctIndex: Int = 0,
    val explanation: BilingualTranslation? = null,
    val ruleTip: BilingualTranslation? = null
) {
    /**
     * Helper to verify if the item contains a given tag
     */
    fun hasTag(tag: String): Boolean = tags.any { it.equals(tag, ignoreCase = true) }

    /**
     * Helper to verify if the item contains any of the provided tags
     */
    fun hasAnyTag(queryTags: Collection<String>): Boolean =
        queryTags.any { q -> tags.any { it.equals(q, ignoreCase = true) } }

    /**
     * Helper to verify if the item contains all of the provided tags
     */
    fun hasAllTags(queryTags: Collection<String>): Boolean =
        queryTags.all { q -> tags.any { it.equals(q, ignoreCase = true) } }
}

/**
 * Query filter for searching and slicing the Central Sentence Bank
 */
data class SentenceFilter(
    val section: GrammarSection? = null,
    val topic: GrammarTopic? = null,
    val level: DifficultyLevel? = null,
    val tense: TenseCategory? = null,
    val sentenceType: SentenceFormType? = null,
    val practiceType: PracticeType? = null,
    val tags: Set<String> = emptySet(),
    val matchAllTags: Boolean = false,
    val searchQuery: String? = null
) {
    fun matches(item: SentenceBankItem): Boolean {
        if (section != null && item.section != section) return false
        if (topic != null && item.topic != topic) return false
        if (level != null && item.level != level) return false
        if (tense != null && item.tense != tense) return false
        if (sentenceType != null && item.sentenceType != sentenceType) return false
        if (practiceType != null && !item.practiceTypes.contains(practiceType)) return false

        if (tags.isNotEmpty()) {
            val tagMatch = if (matchAllTags) item.hasAllTags(tags) else item.hasAnyTag(tags)
            if (!tagMatch) return false
        }

        if (!searchQuery.isNullOrBlank()) {
            val q = searchQuery.trim().lowercase()
            val textMatch = item.sentence.lowercase().contains(q) ||
                    item.translation.hinglish.lowercase().contains(q) ||
                    item.translation.odia.lowercase().contains(q) ||
                    item.tags.any { it.lowercase().contains(q) }
            if (!textMatch) return false
        }

        return true
    }
}
