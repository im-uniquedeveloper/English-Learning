package com.example.englishapp.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.example.englishapp.data.LanguageMode
import com.example.englishapp.data.PartOfSpeechType
import com.example.englishapp.data.PartsOfSpeechRepository
import com.example.englishapp.data.PosPhase1Question
import com.example.englishapp.data.PosPhase2Question
import com.example.englishapp.data.PosQuizQuestion
import com.example.englishapp.data.PreferencesManager
import com.example.englishapp.data.QuizQuestion
import com.example.englishapp.data.SentenceProgress
import com.example.englishapp.data.SentenceRepository
import com.example.englishapp.data.SentenceType
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

enum class AppDestination {
    ONBOARDING,
    HOME,
    GRAMMAR,
    SPOKEN,
    FOUNDATION,
    CORE,
    BASIC_ADVANCED,
    SENTENCE_STRUCTURE,
    PARTS_OF_SPEECH,
    BE_VERB,
    DO_VERB,
    HAVE_VERB,
    SUBJECT_VERB_AGREEMENT,
    TENSES,
    MODALS,
    WH_QUESTIONS,
    ARTICLES,
    PREPOSITIONS,
    CONJUNCTIONS,
    IMPERATIVES_AND_REQUESTS,
    PRACTICE,
    DAILY_NOTES
}

enum class SentenceTab {
    PART_A,
    PART_B,
    PART_C
}

enum class TensesTab {
    PART_A,
    PART_B,
    PART_C
}

enum class PartsOfSpeechTab {
    PART_A,
    PART_B,
    PART_C,
    PART_D
}

data class QuizState(
    val questions: List<QuizQuestion> = SentenceRepository.getRandomPracticeQuestions(10),
    val currentIndex: Int = 0,
    val selectedOption: SentenceType? = null,
    val hasAnsweredCurrent: Boolean = false,
    val isCorrect: Boolean = false,
    val currentScore: Int = 0,
    val isFinished: Boolean = false
) {
    val currentQuestion: QuizQuestion?
        get() = questions.getOrNull(currentIndex)

    val totalQuestions: Int
        get() = questions.size
}

data class PosQuizState(
    val questions: List<PosQuizQuestion> = PartsOfSpeechRepository.getRandomPracticeQuestions(10),
    val currentIndex: Int = 0,
    val selectedOption: PartOfSpeechType? = null,
    val selectedSlotIndex: Int = 0,
    val slotAnswers: Map<Int, PartOfSpeechType> = emptyMap(),
    val slotCorrectness: Map<Int, Boolean> = emptyMap(),
    val hasAnsweredCurrent: Boolean = false,
    val isCorrect: Boolean = false,
    val currentScore: Int = 0,
    val isFinished: Boolean = false,
    val questionResults: List<com.example.englishapp.data.PosQuestionResult> = emptyList()
) {
    val currentQuestion: PosQuizQuestion?
        get() = questions.getOrNull(currentIndex)

    val totalQuestions: Int
        get() = questions.size

    val isPhase1: Boolean
        get() = currentQuestion is PosPhase1Question

    val isPhase2: Boolean
        get() = currentQuestion is PosPhase2Question
}

data class MainUiState(
    val currentDestination: AppDestination = AppDestination.ONBOARDING,
    val username: String = "",
    val languageMode: LanguageMode = LanguageMode.ENGLISH,
    val sentenceProgress: SentenceProgress = SentenceProgress(),
    val posProgress: SentenceProgress = SentenceProgress(),
    val currentSentenceTab: SentenceTab = SentenceTab.PART_A,
    val quizState: QuizState = QuizState(),
    val currentPartsOfSpeechTab: PartsOfSpeechTab = PartsOfSpeechTab.PART_A,
    val selectedPartOfSpeechIndex: Int = 0,
    val posQuizState: PosQuizState = PosQuizState(),
    val currentTensesTab: TensesTab = TensesTab.PART_A,
    val lastTopicDestination: AppDestination = AppDestination.SENTENCE_STRUCTURE,
    val lastTopicTitle: String = "Sentence Structure",
    val lastTopicModule: String = "Foundation",
    val isDailyPracticeCompleted: Boolean = false
)

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val prefs = PreferencesManager(application.applicationContext)

    private val _uiState = MutableStateFlow(
        MainUiState(
            currentDestination = if (prefs.getUsername().isNotBlank()) AppDestination.HOME else AppDestination.ONBOARDING,
            username = prefs.getUsername(),
            languageMode = prefs.getLanguageMode(),
            sentenceProgress = prefs.getSentenceProgress(),
            posProgress = prefs.getPartsOfSpeechProgress(),
            lastTopicDestination = parseDestination(prefs.getLastTopicDestination()),
            lastTopicTitle = prefs.getLastTopicTitle(),
            lastTopicModule = prefs.getLastTopicModule(),
            isDailyPracticeCompleted = prefs.isDailyPracticeCompleted()
        )
    )
    val uiState: StateFlow<MainUiState> = _uiState.asStateFlow()

    init {
        val currentSavedDest = prefs.getLastTopicDestination()
        val currentSavedTitle = prefs.getLastTopicTitle()
        if (currentSavedDest == "DO_VERB" || currentSavedTitle.contains("Do Verb", ignoreCase = true)) {
            prefs.saveLastTopic(AppDestination.BE_VERB.name, "Be Verbs (is/am/are/was/were)", "Foundation")
            _uiState.update {
                it.copy(
                    lastTopicDestination = AppDestination.BE_VERB,
                    lastTopicTitle = "Be Verbs (is/am/are/was/were)",
                    lastTopicModule = "Foundation"
                )
            }
        }
    }

    private fun isValidContinueTopic(dest: AppDestination): Boolean {
        return when (dest) {
            AppDestination.SENTENCE_STRUCTURE,
            AppDestination.PARTS_OF_SPEECH,
            AppDestination.BE_VERB,
            AppDestination.HAVE_VERB,
            AppDestination.SUBJECT_VERB_AGREEMENT,
            AppDestination.TENSES,
            AppDestination.MODALS,
            AppDestination.WH_QUESTIONS,
            AppDestination.ARTICLES,
            AppDestination.PREPOSITIONS,
            AppDestination.CONJUNCTIONS,
            AppDestination.IMPERATIVES_AND_REQUESTS -> true
            else -> false
        }
    }

    private fun parseDestination(destName: String): AppDestination {
        return try {
            val dest = AppDestination.valueOf(destName)
            if (isValidContinueTopic(dest)) dest else AppDestination.BE_VERB
        } catch (_: Exception) {
            AppDestination.BE_VERB
        }
    }

    private fun trackTopicOpened(dest: AppDestination, title: String, module: String) {
        if (!isValidContinueTopic(dest)) return
        prefs.saveLastTopic(dest.name, title, module)
        _uiState.update {
            it.copy(
                lastTopicDestination = dest,
                lastTopicTitle = title,
                lastTopicModule = module
            )
        }
    }

    fun toggleDailyPractice() {
        val next = !_uiState.value.isDailyPracticeCompleted
        prefs.setDailyPracticeCompleted(next)
        _uiState.update { it.copy(isDailyPracticeCompleted = next) }
    }

    fun resumeLastTopic() {
        val dest = if (isValidContinueTopic(_uiState.value.lastTopicDestination)) {
            _uiState.value.lastTopicDestination
        } else {
            AppDestination.BE_VERB
        }
        _uiState.update { it.copy(currentDestination = dest) }
    }

    fun toggleLanguageMode() {
        val nextMode = when (_uiState.value.languageMode) {
            LanguageMode.ENGLISH -> LanguageMode.HINGLISH
            LanguageMode.HINGLISH -> LanguageMode.ODIA
            LanguageMode.ODIA -> LanguageMode.ENGLISH
        }
        setLanguageMode(nextMode)
    }

    fun setLanguageMode(mode: LanguageMode) {
        prefs.saveLanguageMode(mode)
        _uiState.update { it.copy(languageMode = mode) }
    }

    fun saveNameAndContinue(name: String) {
        val trimmed = name.trim()
        if (trimmed.isNotBlank()) {
            prefs.saveUsername(trimmed)
            _uiState.update {
                it.copy(
                    username = trimmed,
                    currentDestination = AppDestination.HOME
                )
            }
        }
    }

    fun navigateToHome() {
        _uiState.update { it.copy(currentDestination = AppDestination.HOME) }
    }

    fun openGrammar() {
        _uiState.update { it.copy(currentDestination = AppDestination.GRAMMAR) }
    }

    fun openSpoken() {
        _uiState.update { it.copy(currentDestination = AppDestination.SPOKEN) }
    }

    fun openFoundation() {
        _uiState.update { it.copy(currentDestination = AppDestination.FOUNDATION) }
    }

    fun openCore() {
        _uiState.update { it.copy(currentDestination = AppDestination.CORE) }
    }

    fun openBasicAdvanced() {
        _uiState.update { it.copy(currentDestination = AppDestination.BASIC_ADVANCED) }
    }

    fun openSentenceStructure(initialTab: SentenceTab = SentenceTab.PART_A) {
        trackTopicOpened(AppDestination.SENTENCE_STRUCTURE, "Sentence Structure", "Foundation")
        _uiState.update {
            it.copy(
                currentDestination = AppDestination.SENTENCE_STRUCTURE,
                currentSentenceTab = initialTab
            )
        }
    }

    fun switchSentenceTab(tab: SentenceTab) {
        _uiState.update { state ->
            val updatedQuiz = if (tab == SentenceTab.PART_C && (state.quizState.questions.isEmpty() || state.quizState.isFinished)) {
                QuizState(questions = SentenceRepository.getRandomPracticeQuestions(10))
            } else {
                state.quizState
            }
            state.copy(currentSentenceTab = tab, quizState = updatedQuiz)
        }
    }

    fun openPartsOfSpeech(initialTab: PartsOfSpeechTab = PartsOfSpeechTab.PART_A) {
        trackTopicOpened(AppDestination.PARTS_OF_SPEECH, "Parts of Speech", "Foundation")
        _uiState.update {
            it.copy(
                currentDestination = AppDestination.PARTS_OF_SPEECH,
                currentPartsOfSpeechTab = initialTab
            )
        }
    }

    fun openBeVerb() {
        trackTopicOpened(AppDestination.BE_VERB, "Be Verbs (is/am/are/was/were)", "Foundation")
        _uiState.update { it.copy(currentDestination = AppDestination.BE_VERB) }
    }

    fun openDoVerb() {
        _uiState.update { it.copy(currentDestination = AppDestination.DO_VERB) }
    }

    fun openHaveVerb() {
        trackTopicOpened(AppDestination.HAVE_VERB, "Have Verbs (has/have/had)", "Foundation")
        _uiState.update { it.copy(currentDestination = AppDestination.HAVE_VERB) }
    }

    fun openSubjectVerbAgreement() {
        trackTopicOpened(AppDestination.SUBJECT_VERB_AGREEMENT, "Subject-Verb Agreement", "Foundation")
        _uiState.update { it.copy(currentDestination = AppDestination.SUBJECT_VERB_AGREEMENT) }
    }

    fun openTenses(initialTab: TensesTab = TensesTab.PART_A) {
        trackTopicOpened(AppDestination.TENSES, "Tenses (Past/Present/Future)", "Core")
        _uiState.update {
            it.copy(
                currentDestination = AppDestination.TENSES,
                currentTensesTab = initialTab
            )
        }
    }

    fun openModals() {
        trackTopicOpened(AppDestination.MODALS, "Modals (can/could/should/must)", "Core")
        _uiState.update { it.copy(currentDestination = AppDestination.MODALS) }
    }

    fun openWhQuestions() {
        trackTopicOpened(AppDestination.WH_QUESTIONS, "WH-Questions (What/Why/How)", "Core")
        _uiState.update { it.copy(currentDestination = AppDestination.WH_QUESTIONS) }
    }

    fun openArticles() {
        trackTopicOpened(AppDestination.ARTICLES, "Articles (a/an/the)", "Core")
        _uiState.update { it.copy(currentDestination = AppDestination.ARTICLES) }
    }

    fun openPrepositions() {
        trackTopicOpened(AppDestination.PREPOSITIONS, "Prepositions (in/on/at)", "Core")
        _uiState.update { it.copy(currentDestination = AppDestination.PREPOSITIONS) }
    }

    fun openConjunctions() {
        trackTopicOpened(AppDestination.CONJUNCTIONS, "Conjunctions (and/but/because)", "Core")
        _uiState.update { it.copy(currentDestination = AppDestination.CONJUNCTIONS) }
    }

    fun openImperativesAndRequests() {
        trackTopicOpened(AppDestination.IMPERATIVES_AND_REQUESTS, "Imperatives & Requests", "Core")
        _uiState.update { it.copy(currentDestination = AppDestination.IMPERATIVES_AND_REQUESTS) }
    }

    fun openPractice() {
        _uiState.update { it.copy(currentDestination = AppDestination.PRACTICE) }
    }

    fun openDailyNotes() {
        _uiState.update { it.copy(currentDestination = AppDestination.DAILY_NOTES) }
    }

    fun switchTensesTab(tab: TensesTab) {
        _uiState.update { it.copy(currentTensesTab = tab) }
    }

    fun switchPartsOfSpeechTab(tab: PartsOfSpeechTab) {
        _uiState.update { it.copy(currentPartsOfSpeechTab = tab) }
    }

    fun selectPartOfSpeechIndex(index: Int) {
        _uiState.update { it.copy(selectedPartOfSpeechIndex = index) }
    }

    fun selectQuizOption(option: SentenceType) {
        val currentQuiz = _uiState.value.quizState
        if (currentQuiz.hasAnsweredCurrent || currentQuiz.isFinished) return

        val question = currentQuiz.currentQuestion ?: return
        val isCorrect = (option == question.correctType)
        val newScore = if (isCorrect) currentQuiz.currentScore + 1 else currentQuiz.currentScore

        _uiState.update { state ->
            state.copy(
                quizState = currentQuiz.copy(
                    selectedOption = option,
                    hasAnsweredCurrent = true,
                    isCorrect = isCorrect,
                    currentScore = newScore
                )
            )
        }
    }

    fun nextQuestion() {
        val currentQuiz = _uiState.value.quizState
        val nextIndex = currentQuiz.currentIndex + 1

        if (nextIndex >= currentQuiz.totalQuestions) {
            // Finished quiz! Save progress
            val finalScore = currentQuiz.currentScore
            val total = currentQuiz.totalQuestions
            prefs.saveSentenceProgress(finalScore, total)
            val updatedProgress = prefs.getSentenceProgress()

            _uiState.update { state ->
                state.copy(
                    sentenceProgress = updatedProgress,
                    quizState = currentQuiz.copy(
                        isFinished = true,
                        hasAnsweredCurrent = false,
                        selectedOption = null
                    )
                )
            }
        } else {
            _uiState.update { state ->
                state.copy(
                    quizState = currentQuiz.copy(
                        currentIndex = nextIndex,
                        selectedOption = null,
                        hasAnsweredCurrent = false,
                        isCorrect = false
                    )
                )
            }
        }
    }

    fun restartQuiz() {
        // Reshuffle and present a new random set of 10 from the 40 question pool!
        _uiState.update { state ->
            state.copy(
                quizState = QuizState(
                    questions = SentenceRepository.getRandomPracticeQuestions(10)
                )
            )
        }
    }

    // --- PARTS OF SPEECH QUIZ METHODS ---
    fun selectPosPhase1Option(option: PartOfSpeechType) {
        val currentQuiz = _uiState.value.posQuizState
        if (currentQuiz.hasAnsweredCurrent || currentQuiz.isFinished) return

        val question = currentQuiz.currentQuestion as? PosPhase1Question ?: return
        val isCorrect = (option == question.correctType)
        val newScore = if (isCorrect) currentQuiz.currentScore + 1 else currentQuiz.currentScore

        val result = com.example.englishapp.data.PosQuestionResult(
            questionId = question.id,
            sentenceDisplay = question.sentence,
            userAnswerSummary = option.title,
            correctAnswerSummary = question.correctType.title,
            isCorrect = isCorrect,
            explanation = question.explanationEn
        )

        _uiState.update { state ->
            state.copy(
                posQuizState = currentQuiz.copy(
                    selectedOption = option,
                    hasAnsweredCurrent = true,
                    isCorrect = isCorrect,
                    currentScore = newScore,
                    questionResults = currentQuiz.questionResults + result
                )
            )
        }
    }

    fun selectPosPhase2Slot(slotIndex: Int) {
        val currentQuiz = _uiState.value.posQuizState
        if (currentQuiz.hasAnsweredCurrent || currentQuiz.isFinished) return
        _uiState.update { state ->
            state.copy(posQuizState = currentQuiz.copy(selectedSlotIndex = slotIndex))
        }
    }

    fun assignPosPhase2SlotAnswer(partOfSpeech: PartOfSpeechType) {
        val currentQuiz = _uiState.value.posQuizState
        if (currentQuiz.hasAnsweredCurrent || currentQuiz.isFinished) return
        val question = currentQuiz.currentQuestion as? PosPhase2Question ?: return

        val currentSlotIdx = currentQuiz.selectedSlotIndex
        val updatedAnswers = currentQuiz.slotAnswers + (currentSlotIdx to partOfSpeech)

        // Find next slot that isn't answered yet, or stay
        val nextUnfilled = question.slots.indices.firstOrNull { it != currentSlotIdx && !updatedAnswers.containsKey(it) }
            ?: currentSlotIdx

        _uiState.update { state ->
            state.copy(
                posQuizState = currentQuiz.copy(
                    slotAnswers = updatedAnswers,
                    selectedSlotIndex = nextUnfilled
                )
            )
        }
    }

    fun submitPosPhase2Answer() {
        val currentQuiz = _uiState.value.posQuizState
        if (currentQuiz.hasAnsweredCurrent || currentQuiz.isFinished) return
        val question = currentQuiz.currentQuestion as? PosPhase2Question ?: return

        // Check that all slots are answered
        if (currentQuiz.slotAnswers.size < question.slots.size) return

        val correctness = question.slots.mapIndexed { index, slot ->
            index to (currentQuiz.slotAnswers[index] == slot.correctType)
        }.toMap()

        val allCorrect = correctness.values.all { it }
        val newScore = if (allCorrect) currentQuiz.currentScore + 1 else currentQuiz.currentScore

        val userSummary = question.slots.mapIndexed { idx, s ->
            "${s.word} -> ${currentQuiz.slotAnswers[idx]?.title ?: "None"}"
        }.joinToString(", ")
        val correctSummary = question.slots.map { "${it.word} -> ${it.correctType.title}" }.joinToString(", ")

        val result = com.example.englishapp.data.PosQuestionResult(
            questionId = question.id,
            sentenceDisplay = question.fullSentence,
            userAnswerSummary = userSummary,
            correctAnswerSummary = correctSummary,
            isCorrect = allCorrect,
            explanation = question.explanationEn
        )

        _uiState.update { state ->
            state.copy(
                posQuizState = currentQuiz.copy(
                    hasAnsweredCurrent = true,
                    isCorrect = allCorrect,
                    slotCorrectness = correctness,
                    currentScore = newScore,
                    questionResults = currentQuiz.questionResults + result
                )
            )
        }
    }

    fun nextPosQuestion() {
        val currentQuiz = _uiState.value.posQuizState
        val nextIndex = currentQuiz.currentIndex + 1

        if (nextIndex >= currentQuiz.totalQuestions) {
            val finalScore = currentQuiz.currentScore
            val total = currentQuiz.totalQuestions
            prefs.savePartsOfSpeechProgress(finalScore, total)
            val updatedProgress = prefs.getPartsOfSpeechProgress()

            _uiState.update { state ->
                state.copy(
                    posProgress = updatedProgress,
                    posQuizState = currentQuiz.copy(
                        isFinished = true,
                        hasAnsweredCurrent = false,
                        selectedOption = null,
                        slotAnswers = emptyMap(),
                        slotCorrectness = emptyMap()
                    )
                )
            }
        } else {
            _uiState.update { state ->
                state.copy(
                    posQuizState = currentQuiz.copy(
                        currentIndex = nextIndex,
                        selectedOption = null,
                        selectedSlotIndex = 0,
                        slotAnswers = emptyMap(),
                        slotCorrectness = emptyMap(),
                        hasAnsweredCurrent = false,
                        isCorrect = false
                    )
                )
            }
        }
    }

    fun restartPosQuiz() {
        _uiState.update { state ->
            state.copy(
                posQuizState = PosQuizState(
                    questions = PartsOfSpeechRepository.getRandomPracticeQuestions(10)
                )
            )
        }
    }
}
