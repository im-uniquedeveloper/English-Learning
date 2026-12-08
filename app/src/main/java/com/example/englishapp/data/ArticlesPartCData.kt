package com.example.englishapp.data

data class ArticleQuizQuestion(
    val id: String,
    val sentenceWithBlank: String,
    val options: List<String>,
    val correctOption: String,
    val hindiTranslation: String,
    val explanationEn: String,
    val explanationHi: String,
    val ruleCategory: String
)

data class ArticleFillBlankItem(
    val id: String,
    val sentenceBeforeBlank: String,
    val blankPlaceholder: String = "____",
    val sentenceAfterBlank: String,
    val correctArticle: String, // "a", "an", "the", "Ø (No Article)"
    val options: List<String>,
    val hindiMeaning: String,
    val explanation: String
)

data class SoundDrillItem(
    val id: String,
    val wordOrPhrase: String,
    val correctArticle: String, // "a" or "an"
    val phoneticClue: String,
    val hindiSound: String,
    val isException: Boolean = false,
    val exampleSentence: String
)

data class ContrastPracticeItem(
    val id: String,
    val scenarioPrompt: String,
    val sentenceA: String,
    val meaningA: String,
    val sentenceB: String,
    val meaningB: String,
    val quizQuestion: String,
    val correctChoice: String, // "A" or "B"
    val explanation: String
)

data class ZeroArticlePracticeItem(
    val id: String,
    val sentenceWithBlank: String,
    val options: List<String>,
    val correctOption: String,
    val categoryTag: String, // "General Plural", "Meal", "Language", "Sport", "Uncountable"
    val hindiMeaning: String,
    val whyZeroArticle: String
)

data class CorrectMistakePracticeItem(
    val id: String,
    val incorrectSentence: String,
    val correctSentence: String,
    val errorFocus: String,
    val whyWrong: String,
    val correctionTip: String
)

data class DialogueCompletionItem(
    val id: String,
    val contextTitle: String,
    val speaker1: String,
    val line1: String,
    val speaker2: String,
    val line2WithBlank: String,
    val options: List<String>,
    val correctOption: String,
    val line2Completed: String,
    val explanation: String
)

data class MeaningComparisonPracticeItem(
    val id: String,
    val pairTitle: String,
    val sentence1: String,
    val meaning1: String,
    val sentence2: String,
    val meaning2: String,
    val interactivePrompt: String,
    val promptAnswer: String,
    val keyTakeaway: String
)

object ArticlesPartCData {

    // ══════════════════════════════════════════════════════════════════════════
    // SECTION 1: CHOOSE THE CORRECT ARTICLE (6 Core Questions)
    // ══════════════════════════════════════════════════════════════════════════
    val chooseCorrectArticleQuestions = listOf(
        ArticleQuizQuestion(
            id = "cca_1",
            sentenceWithBlank = "She wants to buy ____ new laptop for her college classes.",
            options = listOf("a", "an", "the", "Ø (No Article)"),
            correctOption = "a",
            hindiTranslation = "Woh apni college classes ke liye ek naya laptop khareedna chahti hai.",
            explanationEn = "'New' begins with consonant sound /n/. She wants any single laptop.",
            explanationHi = "'New' ka sound consonant 'n' se shuru hota hai aur woh koi bhi ek laptop khareedna chahti hai, isliye 'a' aayega.",
            ruleCategory = "Indefinite 'A'"
        ),
        ArticleQuizQuestion(
            id = "cca_2",
            sentenceWithBlank = "Could you please turn off ____ light before leaving the room?",
            options = listOf("a", "an", "the", "Ø (No Article)"),
            correctOption = "the",
            hindiTranslation = "Kamre se bahar jaane se pehle kya aap kripya light band kar sakte hain?",
            explanationEn = "Both speaker and listener know the specific light in this room.",
            explanationHi = "Kamre mein maujood woh khaas light jiske baare mein dono jaante hain, isliye 'the' lagega.",
            ruleCategory = "Specific 'THE'"
        ),
        ArticleQuizQuestion(
            id = "cca_3",
            sentenceWithBlank = "My uncle is ____ honest police officer in Delhi.",
            options = listOf("a", "an", "the", "Ø (No Article)"),
            correctOption = "an",
            hindiTranslation = "Mere uncle Delhi mein ek imaandar police officer hain.",
            explanationEn = "'Honest' has a silent 'H' and starts with the vowel sound /ɒ/ (onest).",
            explanationHi = "'Honest' mein 'H' silent hai aur aawaaz vowel 'o' se nikalti hai, isliye 'an' lagega.",
            ruleCategory = "Vowel Sound 'AN'"
        ),
        ArticleQuizQuestion(
            id = "cca_4",
            sentenceWithBlank = "____ dogs are faithful and loving companions.",
            options = listOf("A", "An", "The", "Ø (No Article)"),
            correctOption = "Ø (No Article)",
            hindiTranslation = "Kutte wafadaar aur pyare sathi hote hain.",
            explanationEn = "Talking about all dogs in general (plural generalization takes zero article).",
            explanationHi = "Poori duniya ke kutton ki general baat (General Plural) ho rahi hai, isliye koi Article nahi lagega.",
            ruleCategory = "General Plural (Ø)"
        ),
        ArticleQuizQuestion(
            id = "cca_5",
            sentenceWithBlank = "We enjoyed having ____ lunch together at the new cafe.",
            options = listOf("a", "an", "the", "Ø (No Article)"),
            correctOption = "Ø (No Article)",
            hindiTranslation = "Humne naye cafe mein ek sath lunch karne ka aanand liya.",
            explanationEn = "Routine daily meals (breakfast, lunch, dinner) take zero article.",
            explanationHi = "Regular meals (Breakfast, Lunch, Dinner) se pehle koi Article nahi lagaya jaata.",
            ruleCategory = "Meals (Ø)"
        ),
        ArticleQuizQuestion(
            id = "cca_6",
            sentenceWithBlank = "Rohan is ____ tallest boy in our school basketball squad.",
            options = listOf("a", "an", "the", "Ø (No Article)"),
            correctOption = "the",
            hindiTranslation = "Rohan hamare school ki basketball team ka sabse lamba ladka hai.",
            explanationEn = "Superlative degree adjectives (tallest, best, smartest) always take 'THE'.",
            explanationHi = "Superlative degree (tallest) se pehle hamesha 'THE' lagana zaroori hai.",
            ruleCategory = "Superlative 'THE'"
        )
    )

    // ══════════════════════════════════════════════════════════════════════════
    // SECTION 2: FILL IN THE BLANKS (Everyday Sentences)
    // ══════════════════════════════════════════════════════════════════════════
    val fillInBlanksItems = listOf(
        ArticleFillBlankItem(
            id = "fib_1",
            sentenceBeforeBlank = "I waited for you for nearly",
            sentenceAfterBlank = "hour at the metro station.",
            correctArticle = "an",
            options = listOf("a", "an", "the", "Ø (No Article)"),
            hindiMeaning = "Maine metro station par lagbhag ek ghante tak aapka wait kiya.",
            explanation = "Silent 'H' in 'hour' -> vowel sound /aʊ/ -> 'an hour'."
        ),
        ArticleFillBlankItem(
            id = "fib_2",
            sentenceBeforeBlank = "Can you pass me",
            sentenceAfterBlank = "salt shaker from the dining table?",
            correctArticle = "the",
            options = listOf("a", "an", "the", "Ø (No Article)"),
            hindiMeaning = "Kya aap mujhe dining table se namak pass kar sakte hain?",
            explanation = "Shared physical context -> the specific salt shaker on the table."
        ),
        ArticleFillBlankItem(
            id = "fib_3",
            sentenceBeforeBlank = "Priya wants to study at",
            sentenceAfterBlank = "European university next year.",
            correctArticle = "a",
            options = listOf("a", "an", "the", "Ø (No Article)"),
            hindiMeaning = "Priya agle saal ek European university mein padhai karna chahti hai.",
            explanation = "'European' starts with consonant sound /j/ ('Yu' - consonant) -> 'a European'."
        ),
        ArticleFillBlankItem(
            id = "fib_4",
            sentenceBeforeBlank = "My mother usually drinks",
            sentenceAfterBlank = "tea without any sugar.",
            correctArticle = "Ø (No Article)",
            options = listOf("a", "an", "the", "Ø (No Article)"),
            hindiMeaning = "Meri maa aamtaur par bina cheeni ke chai peeti hain.",
            explanation = "General uncountable liquid (tea) in daily routine -> Zero article."
        ),
        ArticleFillBlankItem(
            id = "fib_5",
            sentenceBeforeBlank = "This is",
            sentenceAfterBlank = "first time I have ever seen snowfall.",
            correctArticle = "the",
            options = listOf("a", "an", "the", "Ø (No Article)"),
            hindiMeaning = "Yeh pehli baar hai jab maine snowfall dekhi hai.",
            explanation = "Ordinal numbers (first, second, next, last) always take 'THE'."
        )
    )

    // ══════════════════════════════════════════════════════════════════════════
    // SECTION 3: A vs AN SOUND DRILL (Focusing on Spoken Sounds)
    // ══════════════════════════════════════════════════════════════════════════
    val soundDrillItems = listOf(
        SoundDrillItem(
            id = "sd_1",
            wordOrPhrase = "university",
            correctArticle = "a",
            phoneticClue = "Sounds like /ˌjuːnɪˈvɜːrsəti/ ('Yu' - consonant)",
            hindiSound = "Consonant Sound 'Yu'",
            isException = true,
            exampleSentence = "She is applying to a university in Canada."
        ),
        SoundDrillItem(
            id = "sd_2",
            wordOrPhrase = "umbrella",
            correctArticle = "an",
            phoneticClue = "Sounds like /ʌmˈbrelə/ ('Uh' - vowel)",
            hindiSound = "Vowel Sound 'Uh'",
            isException = false,
            exampleSentence = "Take an umbrella, it might rain today."
        ),
        SoundDrillItem(
            id = "sd_3",
            wordOrPhrase = "hour",
            correctArticle = "an",
            phoneticClue = "Silent 'H' -> /aʊər/ ('Our' - vowel)",
            hindiSound = "Vowel Sound 'Our'",
            isException = true,
            exampleSentence = "The meeting will start in an hour."
        ),
        SoundDrillItem(
            id = "sd_4",
            wordOrPhrase = "European country",
            correctArticle = "a",
            phoneticClue = "'Eu' sounds like /j/ ('Yu' - consonant)",
            hindiSound = "Consonant Sound 'Yu'",
            isException = true,
            exampleSentence = "France is a European country."
        ),
        SoundDrillItem(
            id = "sd_5",
            wordOrPhrase = "honest opinion",
            correctArticle = "an",
            phoneticClue = "Silent 'H' -> /ɒnɪst/ ('Onest' - vowel)",
            hindiSound = "Vowel Sound 'Onest'",
            isException = true,
            exampleSentence = "I just want an honest opinion from you."
        ),
        SoundDrillItem(
            id = "sd_6",
            wordOrPhrase = "one-way ticket",
            correctArticle = "a",
            phoneticClue = "Letter 'O' sounds like /w/ ('Wa' - consonant)",
            hindiSound = "Consonant Sound 'Wa'",
            isException = true,
            exampleSentence = "I booked a one-way ticket to Mumbai."
        ),
        SoundDrillItem(
            id = "sd_7",
            wordOrPhrase = "MBA graduate",
            correctArticle = "an",
            phoneticClue = "Letter 'M' pronounced 'Em' -> /e/ (vowel)",
            hindiSound = "Vowel Sound 'Em'",
            isException = true,
            exampleSentence = "He is an MBA graduate from IIM."
        ),
        SoundDrillItem(
            id = "sd_8",
            wordOrPhrase = "uniform",
            correctArticle = "a",
            phoneticClue = "Starts with 'Yu' -> /j/ (consonant)",
            hindiSound = "Consonant Sound 'Yu'",
            isException = true,
            exampleSentence = "All police officers wear a uniform."
        )
    )

    // ══════════════════════════════════════════════════════════════════════════
    // SECTION 4: A/AN vs THE CONTRAST PRACTICE
    // ══════════════════════════════════════════════════════════════════════════
    val contrastPracticeItems = listOf(
        ContrastPracticeItem(
            id = "cp_1",
            scenarioPrompt = "Scenario: You are stranded on a highway and your phone battery died. You need to make one emergency call.",
            sentenceA = "I need a phone.",
            meaningA = "Any working phone from anyone nearby to make a quick call.",
            sentenceB = "I need the phone.",
            meaningB = "The specific smartphone that was left in the glove compartment.",
            quizQuestion = "Which sentence naturally fits asking a stranger for any phone?",
            correctChoice = "A",
            explanation = "'A phone' means any phone in existence. 'The phone' refers to a specific one already known."
        ),
        ContrastPracticeItem(
            id = "cp_2",
            scenarioPrompt = "Scenario: You ordered a hot latte at Starbucks 10 minutes ago, and the barista calls out that it is ready on the counter.",
            sentenceA = "I ordered a coffee.",
            meaningA = "General action of ordering one cup of beverage.",
            sentenceB = "The coffee is ready.",
            meaningB = "The exact cup of coffee you ordered and paid for.",
            quizQuestion = "Which sentence refers to the specific cup sitting on the pickup counter?",
            correctChoice = "B",
            explanation = "'The coffee' identifies the specific cup prepared for your order."
        ),
        ContrastPracticeItem(
            id = "cp_3",
            scenarioPrompt = "Scenario: You have a terrible toothache and want to schedule an appointment with your family dentist.",
            sentenceA = "I need to see a dentist.",
            meaningA = "Any general dental doctor.",
            sentenceB = "I am visiting the dentist tomorrow.",
            meaningB = "My specific regular family dentist.",
            quizQuestion = "Which sentence implies you are going to your regular, known family dentist?",
            correctChoice = "B",
            explanation = "'The dentist' refers to your regular personal dental practitioner."
        )
    )

    // ══════════════════════════════════════════════════════════════════════════
    // SECTION 5: NO ARTICLE PRACTICE (Plurals, Uncountables, Meals, Languages)
    // ══════════════════════════════════════════════════════════════════════════
    val zeroArticlePracticeItems = listOf(
        ZeroArticlePracticeItem(
            id = "zap_1",
            sentenceWithBlank = "____ dogs are known for their loyalty to humans.",
            options = listOf("The", "A", "An", "Ø (No Article)"),
            correctOption = "Ø (No Article)",
            categoryTag = "General Plural",
            hindiMeaning = "Kutte insano ke prati apni wafadaari ke liye jaane jaate hain.",
            whyZeroArticle = "All dogs on earth in general -> Plural without 'THE'."
        ),
        ZeroArticlePracticeItem(
            id = "zap_2",
            sentenceWithBlank = "I usually have ____ breakfast at 8:30 AM before leaving for office.",
            options = listOf("a", "the", "an", "Ø (No Article)"),
            correctOption = "Ø (No Article)",
            categoryTag = "Daily Meal",
            hindiMeaning = "Main aamtaur par office jaane se pehle subah 8:30 baje breakfast karta hoon.",
            whyZeroArticle = "Regular daily routine meals take zero article."
        ),
        ZeroArticlePracticeItem(
            id = "zap_3",
            sentenceWithBlank = "She is learning to speak ____ Spanish and French.",
            options = listOf("the", "a", "an", "Ø (No Article)"),
            correctOption = "Ø (No Article)",
            categoryTag = "Language",
            hindiMeaning = "Woh Spanish aur French bolna seekh rahi hai.",
            whyZeroArticle = "Names of languages never take an article."
        ),
        ZeroArticlePracticeItem(
            id = "zap_4",
            sentenceWithBlank = "____ water is essential for the survival of all living beings.",
            options = listOf("The", "A", "Some", "Ø (No Article)"),
            correctOption = "Ø (No Article)",
            categoryTag = "Uncountable",
            hindiMeaning = "Paani sabhi jeevit praniyon ke jeevit rehne ke liye zaroori hai.",
            whyZeroArticle = "General uncountable noun as universal truth -> Zero article."
        ),
        ZeroArticlePracticeItem(
            id = "zap_5",
            sentenceWithBlank = "We play ____ cricket every Sunday morning in the local park.",
            options = listOf("the", "a", "an", "Ø (No Article)"),
            correctOption = "Ø (No Article)",
            categoryTag = "Sport",
            hindiMeaning = "Hum har Sunday subah local park mein cricket khelte hain.",
            whyZeroArticle = "Sports, ball games, and board games take zero article."
        )
    )

    // ══════════════════════════════════════════════════════════════════════════
    // SECTION 6: CORRECT THE MISTAKE (Wrong -> Correct Practice)
    // ══════════════════════════════════════════════════════════════════════════
    val correctMistakeItems = listOf(
        CorrectMistakePracticeItem(
            id = "cm_1",
            incorrectSentence = "She is engineer at Google.",
            correctSentence = "She is an engineer at Google.",
            errorFocus = "Singular Profession / Job",
            whyWrong = "Singular professions must always have 'a' or 'an'. 'Engineer' starts with vowel sound /e/.",
            correctionTip = "Always say: \"He is a doctor\", \"She is an engineer\", \"I am a student\"."
        ),
        CorrectMistakePracticeItem(
            id = "cm_2",
            incorrectSentence = "He is a honest police officer.",
            correctSentence = "He is an honest police officer.",
            errorFocus = "Silent 'H' Sound",
            whyWrong = "'Honest' starts with the vowel sound /ɒ/ ('Onest'). Letter 'H' is silent.",
            correctionTip = "Use 'AN' with silent H: an hour, an honest man, an honor."
        ),
        CorrectMistakePracticeItem(
            id = "cm_3",
            incorrectSentence = "She studies in an university in Delhi.",
            correctSentence = "She studies in a university in Delhi.",
            errorFocus = "Consonant 'Yu' Sound",
            whyWrong = "'University' begins with the consonant sound /juː/ ('Yu' - consonant), requiring 'A'.",
            correctionTip = "Use 'A' with 'Yu' sound: a university, a uniform, a European country."
        ),
        CorrectMistakePracticeItem(
            id = "cm_4",
            incorrectSentence = "I had the lunch with my manager.",
            correctSentence = "I had lunch with my manager.",
            errorFocus = "Daily Meals",
            whyWrong = "Regular daily meals (breakfast, lunch, dinner) take zero article.",
            correctionTip = "Say: \"Let's have lunch\", \"Dinner is ready\", \"I skipped breakfast\"."
        ),
        CorrectMistakePracticeItem(
            id = "cm_5",
            incorrectSentence = "He is tallest student in our class.",
            correctSentence = "He is the tallest student in our class.",
            errorFocus = "Superlative Adjective",
            whyWrong = "Superlatives (tallest, best, highest) specify the unique top rank and need 'THE'.",
            correctionTip = "Always say: \"the best\", \"the fastest\", \"the tallest\"."
        )
    )

    // ══════════════════════════════════════════════════════════════════════════
    // SECTION 7: COMPLETE THE CONVERSATION (Daily Life Dialogues)
    // ══════════════════════════════════════════════════════════════════════════
    val dialogueCompletionItems = listOf(
        DialogueCompletionItem(
            id = "dc_1",
            contextTitle = "Dialogue 1: In a Restaurant",
            speaker1 = "Waiter",
            line1 = "Good evening! Are you ready to order your main course?",
            speaker2 = "Customer",
            line2WithBlank = "Yes, please. I would like ____ vegetable pasta and a fresh lime soda.",
            options = listOf("a", "the", "an", "Ø (No Article)"),
            correctOption = "the",
            line2Completed = "Yes, please. I would like the vegetable pasta and a fresh lime soda.",
            explanation = "'The vegetable pasta' refers to the specific pasta item listed on the restaurant's menu."
        ),
        DialogueCompletionItem(
            id = "dc_2",
            contextTitle = "Dialogue 2: In the Living Room",
            speaker1 = "Mother",
            line1 = "It's getting very chilly in here.",
            speaker2 = "Son",
            line2WithBlank = "Don't worry, I will close ____ door right away.",
            options = listOf("a", "an", "the", "Ø (No Article)"),
            correctOption = "the",
            line2Completed = "Don't worry, I will close the door right away.",
            explanation = "Physical shared context: the specific door of the room they are in."
        ),
        DialogueCompletionItem(
            id = "dc_3",
            contextTitle = "Dialogue 3: Meeting a Colleague",
            speaker1 = "Aman",
            line1 = "What does your sister do for a living?",
            speaker2 = "Rohit",
            line2WithBlank = "She is ____ architect. She designs modern eco-friendly homes.",
            options = listOf("a", "an", "the", "Ø (No Article)"),
            correctOption = "an",
            line2Completed = "She is an architect. She designs modern eco-friendly homes.",
            explanation = "'Architect' starts with vowel sound /ɑːr/ -> 'an architect'."
        )
    )

    // ══════════════════════════════════════════════════════════════════════════
    // SECTION 8: MEANING COMPARISON PRACTICE
    // ══════════════════════════════════════════════════════════════════════════
    val meaningComparisonItems = listOf(
        MeaningComparisonPracticeItem(
            id = "mc_1",
            pairTitle = "A Phone vs. The Phone",
            sentence1 = "“I need a phone.”",
            meaning1 = "Any phone will do (general tool to make a call).",
            sentence2 = "“I need the phone.”",
            meaning2 = "That specific phone we were talking about (e.g., my phone or the shared desk phone).",
            interactivePrompt = "If your friend asks: 'Which phone are you looking for?', which phrase fits?",
            promptAnswer = "“I need the phone.”",
            keyTakeaway = "'A' = General/Any | 'THE' = Specific/Identified"
        ),
        MeaningComparisonPracticeItem(
            id = "mc_2",
            pairTitle = "A Taxi vs. The Taxi",
            sentence1 = "“Let's take a taxi.”",
            meaning1 = "Let's hail any available cab passing by.",
            sentence2 = "“The taxi is waiting outside.”",
            meaning2 = "The specific Uber/cab that was booked earlier.",
            interactivePrompt = "When the Uber app notifies you that the driver is at the gate, say:",
            promptAnswer = "“The taxi has arrived.”",
            keyTakeaway = "First mention / general idea = 'a taxi' -> Once booked/known = 'the taxi'."
        ),
        MeaningComparisonPracticeItem(
            id = "mc_3",
            pairTitle = "Dogs (Ø) vs. The Dogs",
            sentence1 = "“Dogs are friendly.”",
            meaning1 = "All dogs in the world in general.",
            sentence2 = "“The dogs are barking loudly.”",
            meaning2 = "The specific dogs in our street right now.",
            interactivePrompt = "Making a general scientific statement about canine behavior:",
            promptAnswer = "“Dogs are loyal animals.” (Zero Article)",
            keyTakeaway = "General plural = Zero Article (Ø) | Specific local group = 'THE'."
        )
    )

    // ══════════════════════════════════════════════════════════════════════════
    // SECTION 9: MIXED PRACTICE (A, AN, THE, and Ø together)
    // ══════════════════════════════════════════════════════════════════════════
    val mixedPracticeItems = listOf(
        ArticleQuizQuestion(
            id = "mp_1",
            sentenceWithBlank = "Yesterday, I bought ____ camera and a tripod. ____ camera works smoothly.",
            options = listOf("a / The", "the / A", "an / The", "a / A"),
            correctOption = "a / The",
            hindiTranslation = "Kal maine ek camera aur ek tripod khareeda. Woh camera bohot achha kaam karta hai.",
            explanationEn = "1st mention introduces it ('a camera'); 2nd mention makes it specific ('The camera').",
            explanationHi = "Pehli baar zikr par 'a camera', aur dobara usi camera ki baat hone par 'The camera' lagega.",
            ruleCategory = "1st Mention -> 2nd Mention"
        ),
        ArticleQuizQuestion(
            id = "mp_2",
            sentenceWithBlank = "She is ____ honest person who speaks ____ fluent French.",
            options = listOf("an / Ø", "a / the", "an / the", "a / Ø"),
            correctOption = "an / Ø",
            hindiTranslation = "Woh ek imaandar vyakti hai jo fluent French bolti hai.",
            explanationEn = "'Honest' has silent H ('an'), and languages take zero article (Ø).",
            explanationHi = "'Honest' mein silent H hai ('an'), aur language ke naam se pehle koi Article nahi lagta (Ø).",
            ruleCategory = "Silent H + Language"
        ),
        ArticleQuizQuestion(
            id = "mp_3",
            sentenceWithBlank = "____ sun gives heat and light to ____ Earth.",
            options = listOf("The / the", "A / the", "The / an", "Ø / the"),
            correctOption = "The / the",
            hindiTranslation = "Suraj Prithvi ko heat aur light deta hai.",
            explanationEn = "Unique celestial entities (sun, earth, moon) always take 'THE'.",
            explanationHi = "Universe mein unique cheezon (sun, earth) se pehle hamesha 'THE' lagta hai.",
            ruleCategory = "Unique Entities"
        ),
        ArticleQuizQuestion(
            id = "mp_4",
            sentenceWithBlank = "We usually have ____ dinner after watching ____ evening news.",
            options = listOf("Ø / the", "the / an", "a / the", "Ø / an"),
            correctOption = "Ø / the",
            hindiTranslation = "Hum aamtaur par evening news dekhne ke baad dinner karte hain.",
            explanationEn = "Daily routine dinner takes zero article (Ø), while the evening news is specific ('the').",
            explanationHi = "Daily meal (dinner) se pehle Ø, aur specific evening news ke liye 'the' lagega.",
            ruleCategory = "Meal (Ø) + Specific Noun"
        )
    )

    // ══════════════════════════════════════════════════════════════════════════
    // SECTION 10: 10-QUESTION MIXED REVIEW QUIZ (Master Test)
    // ══════════════════════════════════════════════════════════════════════════
    val tenQuestionMixedReview = listOf(
        ArticleQuizQuestion(
            id = "rev_1",
            sentenceWithBlank = "1. My sister wants to become ____ pilot.",
            options = listOf("a", "an", "the", "Ø (No Article)"),
            correctOption = "a",
            hindiTranslation = "Meri behen ek pilot banna chahti hai.",
            explanationEn = "Singular profession with consonant sound /p/ -> 'a pilot'.",
            explanationHi = "Singular profession 'pilot' consonant sound 'p' se shuru hota hai, isliye 'a' aayega.",
            ruleCategory = "Professions"
        ),
        ArticleQuizQuestion(
            id = "rev_2",
            sentenceWithBlank = "2. We stayed at ____ hotel in Jaipur. ____ hotel was very clean.",
            options = listOf("a / The", "the / A", "a / A", "the / The"),
            correctOption = "a / The",
            hindiTranslation = "Hum Jaipur ke ek hotel mein thehre. Woh hotel bohot saaf tha.",
            explanationEn = "First mention uses 'a'; second mention uses 'the'.",
            explanationHi = "Pehli baar zikr par 'a', aur doosri baar usi hotel ke liye 'The' lagega.",
            ruleCategory = "Second Mention"
        ),
        ArticleQuizQuestion(
            id = "rev_3",
            sentenceWithBlank = "3. He gave me ____ useful advice before my interview.",
            options = listOf("a piece of", "an", "a", "the"),
            correctOption = "a piece of",
            hindiTranslation = "Unhone mere interview se pehle mujhe ek useful salah di.",
            explanationEn = "'Advice' is uncountable in English. We say 'a piece of advice' or 'advice', never 'an advice'.",
            explanationHi = "'Advice' uncountable hai, isliye 'an advice' galat hai; 'a piece of advice' sahi hai.",
            ruleCategory = "Uncountable Noun"
        ),
        ArticleQuizQuestion(
            id = "rev_4",
            sentenceWithBlank = "4. Please pass me ____ water bottle on the counter.",
            options = listOf("the", "a", "an", "Ø (No Article)"),
            correctOption = "the",
            hindiTranslation = "Kripya counter par rakhi woh paani ki bottle mujhe dijiye.",
            explanationEn = "Specific water bottle located on the counter -> 'the'.",
            explanationHi = "Counter par rakhi woh khaas bottle, isliye 'the' lagega.",
            ruleCategory = "Shared Specific Item"
        ),
        ArticleQuizQuestion(
            id = "rev_5",
            sentenceWithBlank = "5. She completed her master's degree at ____ European institute.",
            options = listOf("a", "an", "the", "Ø (No Article)"),
            correctOption = "a",
            hindiTranslation = "Usne ek European institute se apni master's degree poori ki.",
            explanationEn = "'European' starts with consonant sound /j/ ('Yu' - consonant) -> 'a European'.",
            explanationHi = "'European' ka sound 'yu' (consonant) se hota hai, isliye 'a' lagega.",
            ruleCategory = "Sound Rule (Yu)"
        ),
        ArticleQuizQuestion(
            id = "rev_6",
            sentenceWithBlank = "6. ____ breakfast is the most important meal of the day.",
            options = listOf("Ø (No Article)", "The", "A", "An"),
            correctOption = "Ø (No Article)",
            hindiTranslation = "Breakfast din ka sabse important meal hai.",
            explanationEn = "Routine daily meal in a general statement takes zero article.",
            explanationHi = "Daily meal (breakfast) ki general baat mein koi Article nahi lagta.",
            ruleCategory = "Meal (Ø)"
        ),
        ArticleQuizQuestion(
            id = "rev_7",
            sentenceWithBlank = "7. Mount Everest is ____ highest mountain in the world.",
            options = listOf("the", "a", "an", "Ø (No Article)"),
            correctOption = "the",
            hindiTranslation = "Mount Everest duniya ka sabse ooncha parvat hai.",
            explanationEn = "Superlative degree ('highest') takes 'the'.",
            explanationHi = "Superlative degree ('highest') se pehle 'the' lagana zaroori hai.",
            ruleCategory = "Superlative"
        ),
        ArticleQuizQuestion(
            id = "rev_8",
            sentenceWithBlank = "8. Can you speak ____ German fluently?",
            options = listOf("Ø (No Article)", "the", "a", "an"),
            correctOption = "Ø (No Article)",
            hindiTranslation = "Kya aap fluent German bol sakte hain?",
            explanationEn = "Languages take zero article (unless followed by the word 'language').",
            explanationHi = "Languages ke naam se pehle koi Article nahi lagta.",
            ruleCategory = "Language (Ø)"
        ),
        ArticleQuizQuestion(
            id = "rev_9",
            sentenceWithBlank = "9. The train will arrive in half ____ hour.",
            options = listOf("an", "a", "the", "Ø (No Article)"),
            correctOption = "an",
            hindiTranslation = "Train aadhe ghante mein aa jayegi.",
            explanationEn = "'Hour' has silent 'H' -> vowel sound -> 'an hour'.",
            explanationHi = "'Hour' mein 'H' silent hai, isliye 'an hour' hoga.",
            ruleCategory = "Silent H"
        ),
        ArticleQuizQuestion(
            id = "rev_10",
            sentenceWithBlank = "10. This is ____ second time you have called me today.",
            options = listOf("the", "a", "an", "Ø (No Article)"),
            correctOption = "the",
            hindiTranslation = "Yeh doosri baar hai jab aapne mujhe aaj call kiya hai.",
            explanationEn = "Ordinal numbers (first, second, third) take 'the'.",
            explanationHi = "Ordinal numbers (first, second, last) hamesha 'the' lete hain.",
            ruleCategory = "Ordinal Number"
        )
    )
}
