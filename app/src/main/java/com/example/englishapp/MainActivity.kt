package com.example.englishapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.example.englishapp.data.LanguageMode
import com.example.englishapp.data.LocalLanguageMode
import com.example.englishapp.ui.AppDestination
import com.example.englishapp.ui.MainViewModel
import com.example.englishapp.ui.PartsOfSpeechTab
import com.example.englishapp.ui.SentenceTab
import com.example.englishapp.ui.TensesTab
import com.example.englishapp.ui.components.AppBottomNavigationBar
import com.example.englishapp.ui.components.BottomNavTab
import com.example.englishapp.ui.screens.ArticlesScreen
import com.example.englishapp.ui.screens.BasicAdvancedScreen
import com.example.englishapp.ui.screens.BeVerbScreen
import com.example.englishapp.ui.screens.ConjunctionsScreen
import com.example.englishapp.ui.screens.CoreScreen
import com.example.englishapp.ui.screens.DailyNotesScreen
import com.example.englishapp.ui.screens.DoVerbScreen
import com.example.englishapp.ui.screens.FoundationScreen
import com.example.englishapp.ui.screens.GrammarScreen
import com.example.englishapp.ui.screens.HaveVerbScreen
import com.example.englishapp.ui.screens.HomeScreen
import com.example.englishapp.ui.screens.ImperativesScreen
import com.example.englishapp.ui.screens.ModalsScreen
import com.example.englishapp.ui.screens.OnboardingScreen
import com.example.englishapp.ui.screens.PartsOfSpeechScreen
import com.example.englishapp.ui.screens.PracticeScreen
import com.example.englishapp.ui.screens.PrepositionsScreen
import com.example.englishapp.ui.screens.SentenceStructureScreen
import com.example.englishapp.ui.screens.SpokenScreen
import com.example.englishapp.ui.screens.SubjectVerbAgreementScreen
import com.example.englishapp.ui.screens.TensesScreen
import com.example.englishapp.ui.screens.WhQuestionsScreen
import com.example.englishapp.ui.theme.EnglishAppTheme

class MainActivity : ComponentActivity() {

    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            EnglishAppTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    val uiState by viewModel.uiState.collectAsState()
                    CompositionLocalProvider(LocalLanguageMode provides uiState.languageMode) {
                        EnglishAppMain(viewModel = viewModel)
                    }
                }
            }
        }
    }
}

@Composable
fun EnglishAppMain(
    viewModel: MainViewModel,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsState()

    // Handle system back press
    BackHandler(enabled = uiState.currentDestination != AppDestination.HOME && uiState.currentDestination != AppDestination.ONBOARDING) {
        when (uiState.currentDestination) {
            AppDestination.GRAMMAR,
            AppDestination.SPOKEN,
            AppDestination.PRACTICE,
            AppDestination.DAILY_NOTES -> viewModel.navigateToHome()
            AppDestination.FOUNDATION,
            AppDestination.CORE,
            AppDestination.BASIC_ADVANCED -> viewModel.openGrammar()
            AppDestination.SENTENCE_STRUCTURE,
            AppDestination.PARTS_OF_SPEECH,
            AppDestination.BE_VERB,
            AppDestination.DO_VERB,
            AppDestination.HAVE_VERB,
            AppDestination.SUBJECT_VERB_AGREEMENT -> viewModel.openFoundation()
            AppDestination.TENSES,
            AppDestination.MODALS,
            AppDestination.WH_QUESTIONS,
            AppDestination.ARTICLES,
            AppDestination.PREPOSITIONS,
            AppDestination.CONJUNCTIONS,
            AppDestination.IMPERATIVES_AND_REQUESTS -> viewModel.openCore()
            else -> viewModel.navigateToHome()
        }
    }

    CompositionLocalProvider(LocalLanguageMode provides uiState.languageMode) {
        Scaffold(
            bottomBar = {
                if (uiState.currentDestination != AppDestination.ONBOARDING) {
                    AppBottomNavigationBar(
                        currentDestination = uiState.currentDestination,
                        onTabSelected = { tab ->
                            when (tab) {
                                BottomNavTab.HOME -> viewModel.navigateToHome()
                                BottomNavTab.GRAMMAR -> {
                                    // If already inside Grammar or its subtopics, navigate to Grammar hub
                                    viewModel.openGrammar()
                                }
                                BottomNavTab.SPOKEN -> viewModel.openSpoken()
                                BottomNavTab.PRACTICE -> viewModel.openPractice()
                                BottomNavTab.DAILY_NOTES -> viewModel.openDailyNotes()
                            }
                        }
                    )
                }
            },
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            modifier = modifier.fillMaxSize()
        ) { paddingValues ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(bottom = paddingValues.calculateBottomPadding())
            ) {
                AnimatedContent(
                    targetState = uiState.currentDestination,
                    transitionSpec = {
                        fadeIn() togetherWith fadeOut()
                    },
                    label = "screen_transition",
                    modifier = Modifier.fillMaxSize()
                ) { destination ->
                    when (destination) {
                        AppDestination.ONBOARDING -> {
                            OnboardingScreen(
                                currentLanguageMode = uiState.languageMode,
                                onLanguageToggle = { viewModel.setLanguageMode(it) },
                                onContinue = { viewModel.saveNameAndContinue(it) },
                                initialName = uiState.username
                            )
                        }
                        AppDestination.HOME -> {
                            HomeScreen(
                                username = uiState.username,
                                currentLanguageMode = uiState.languageMode,
                                lastTopicTitle = uiState.lastTopicTitle,
                                lastTopicModule = uiState.lastTopicModule,
                                isDailyPracticeCompleted = uiState.isDailyPracticeCompleted,
                                onLanguageToggle = { viewModel.setLanguageMode(it) },
                                onResumeLastTopic = { viewModel.resumeLastTopic() },
                                onOpenGrammar = { viewModel.openGrammar() },
                                onOpenSpoken = { viewModel.openSpoken() },
                                onOpenPractice = { viewModel.openPractice() },
                                onOpenDailyNotes = { viewModel.openDailyNotes() },
                                onToggleDailyPractice = { viewModel.toggleDailyPractice() }
                            )
                        }
                        AppDestination.GRAMMAR -> {
                            GrammarScreen(
                                username = uiState.username,
                                currentLanguageMode = uiState.languageMode,
                                sentenceProgress = uiState.sentenceProgress,
                                posProgress = uiState.posProgress,
                                onLanguageToggle = { viewModel.setLanguageMode(it) },
                                onOpenFoundation = { viewModel.openFoundation() },
                                onOpenCore = { viewModel.openCore() },
                                onOpenBasicAdvanced = { viewModel.openBasicAdvanced() }
                            )
                        }
                        AppDestination.SPOKEN -> {
                            SpokenScreen()
                        }
                        AppDestination.PRACTICE -> {
                            PracticeScreen()
                        }
                        AppDestination.DAILY_NOTES -> {
                            DailyNotesScreen()
                        }
                        AppDestination.FOUNDATION -> {
                            FoundationScreen(
                                currentLanguageMode = uiState.languageMode,
                                sentenceProgress = uiState.sentenceProgress,
                                posProgress = uiState.posProgress,
                                onLanguageToggle = { viewModel.setLanguageMode(it) },
                                onOpenSentenceStructure = { viewModel.openSentenceStructure() },
                                onOpenPartsOfSpeech = { viewModel.openPartsOfSpeech() },
                                onOpenBeVerb = { viewModel.openBeVerb() },
                                onOpenDoVerb = { viewModel.openDoVerb() },
                                onOpenHaveVerb = { viewModel.openHaveVerb() },
                                onOpenSubjectVerbAgreement = { viewModel.openSubjectVerbAgreement() },
                                onBack = { viewModel.openGrammar() }
                            )
                        }
                        AppDestination.CORE -> {
                            CoreScreen(
                                currentLanguageMode = uiState.languageMode,
                                onLanguageToggle = { viewModel.setLanguageMode(it) },
                                onOpenTenses = { viewModel.openTenses() },
                                onOpenModals = { viewModel.openModals() },
                                onOpenWhQuestions = { viewModel.openWhQuestions() },
                                onOpenArticles = { viewModel.openArticles() },
                                onOpenPrepositions = { viewModel.openPrepositions() },
                                onOpenConjunctions = { viewModel.openConjunctions() },
                                onOpenImperativesAndRequests = { viewModel.openImperativesAndRequests() },
                                onBack = { viewModel.openGrammar() }
                            )
                        }
                        AppDestination.BASIC_ADVANCED -> {
                            BasicAdvancedScreen(
                                currentLanguageMode = uiState.languageMode,
                                onLanguageToggle = { viewModel.setLanguageMode(it) },
                                onBack = { viewModel.openGrammar() }
                            )
                        }
                        AppDestination.SENTENCE_STRUCTURE -> {
                            SentenceStructureScreen(
                                currentLanguageMode = uiState.languageMode,
                                currentTab = uiState.currentSentenceTab,
                                quizState = uiState.quizState,
                                onLanguageToggle = { viewModel.setLanguageMode(it) },
                                onTabSelected = { viewModel.switchSentenceTab(it) },
                                onBack = { viewModel.openFoundation() },
                                onOptionSelected = { viewModel.selectQuizOption(it) },
                                onNextQuestion = { viewModel.nextQuestion() },
                                onRestartQuiz = { viewModel.restartQuiz() }
                            )
                        }
                        AppDestination.PARTS_OF_SPEECH -> {
                            PartsOfSpeechScreen(
                                currentLanguageMode = uiState.languageMode,
                                currentTab = uiState.currentPartsOfSpeechTab,
                                selectedPosIndex = uiState.selectedPartOfSpeechIndex,
                                quizState = uiState.posQuizState,
                                onLanguageToggle = { viewModel.setLanguageMode(it) },
                                onTabSelected = { viewModel.switchPartsOfSpeechTab(it) },
                                onPosSelected = { viewModel.selectPartOfSpeechIndex(it) },
                                onSelectPhase1Option = { viewModel.selectPosPhase1Option(it) },
                                onSelectPhase2Slot = { viewModel.selectPosPhase2Slot(it) },
                                onAssignPhase2Answer = { viewModel.assignPosPhase2SlotAnswer(it) },
                                onSubmitPhase2Answer = { viewModel.submitPosPhase2Answer() },
                                onNextQuestion = { viewModel.nextPosQuestion() },
                                onRestartQuiz = { viewModel.restartPosQuiz() },
                                onBack = { viewModel.openFoundation() }
                            )
                        }
                        AppDestination.BE_VERB -> {
                            BeVerbScreen(
                                currentLanguageMode = uiState.languageMode,
                                onLanguageToggle = { viewModel.setLanguageMode(it) },
                                onBack = { viewModel.openFoundation() }
                            )
                        }
                        AppDestination.DO_VERB -> {
                            DoVerbScreen(
                                currentLanguageMode = uiState.languageMode,
                                onLanguageToggle = { viewModel.setLanguageMode(it) },
                                onBack = { viewModel.openFoundation() }
                            )
                        }
                        AppDestination.HAVE_VERB -> {
                            HaveVerbScreen(
                                currentLanguageMode = uiState.languageMode,
                                onLanguageToggle = { viewModel.setLanguageMode(it) },
                                onBack = { viewModel.openFoundation() }
                            )
                        }
                        AppDestination.SUBJECT_VERB_AGREEMENT -> {
                            SubjectVerbAgreementScreen(
                                currentLanguageMode = uiState.languageMode,
                                onLanguageToggle = { viewModel.setLanguageMode(it) },
                                onBack = { viewModel.openFoundation() }
                            )
                        }
                        AppDestination.TENSES -> {
                            TensesScreen(
                                currentLanguageMode = uiState.languageMode,
                                currentTab = uiState.currentTensesTab,
                                onTabSelected = { viewModel.switchTensesTab(it) },
                                onLanguageToggle = { viewModel.setLanguageMode(it) },
                                onBack = { viewModel.openCore() }
                            )
                        }
                        AppDestination.MODALS -> {
                            ModalsScreen(
                                currentLanguageMode = uiState.languageMode,
                                onLanguageToggle = { viewModel.setLanguageMode(it) },
                                onBack = { viewModel.openCore() }
                            )
                        }
                        AppDestination.WH_QUESTIONS -> {
                            WhQuestionsScreen(
                                currentLanguageMode = uiState.languageMode,
                                onLanguageToggle = { viewModel.setLanguageMode(it) },
                                onBack = { viewModel.openCore() }
                            )
                        }
                        AppDestination.ARTICLES -> {
                            ArticlesScreen(
                                currentLanguageMode = uiState.languageMode,
                                onLanguageToggle = { viewModel.setLanguageMode(it) },
                                onBack = { viewModel.openCore() }
                            )
                        }
                        AppDestination.PREPOSITIONS -> {
                            PrepositionsScreen(
                                currentLanguageMode = uiState.languageMode,
                                onLanguageToggle = { viewModel.setLanguageMode(it) },
                                onBack = { viewModel.openCore() }
                            )
                        }
                        AppDestination.CONJUNCTIONS -> {
                            ConjunctionsScreen(
                                currentLanguageMode = uiState.languageMode,
                                onLanguageToggle = { viewModel.setLanguageMode(it) },
                                onBack = { viewModel.openCore() }
                            )
                        }
                        AppDestination.IMPERATIVES_AND_REQUESTS -> {
                            ImperativesScreen(
                                currentLanguageMode = uiState.languageMode,
                                onLanguageToggle = { viewModel.setLanguageMode(it) },
                                onBack = { viewModel.openCore() }
                            )
                        }
                    }
                }
            }
        }
    }
}
