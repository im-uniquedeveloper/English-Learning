package com.example.englishapp.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.Forum
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.LocalHospital
import androidx.compose.material.icons.filled.NearMe
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

/**
 * Data structures for Topic 03: WH-Questions - Part C (Practice and Communication).
 * Covers:
 * 1. Fill-in-the-blanks
 * 2. Choosing the correct WH-word
 * 3. Making Questions (Scrambled words & Question framing)
 * 4. Practice Giving Natural Answers (Robotic vs Spoken)
 * 5. Spot and Correct the Mistake
 * 6. Mini Conversations / Real-life Dialogues
 * 7. Mixed WH Practice Quiz
 * 8. Final Communication Mastery Test
 */

data class WhFillBlankQuestion(
    val id: String,
    val sentenceWithBlank: String,
    val hindiMeaning: String,
    val answerHint: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanationEn: String,
    val explanationHi: String,
    val category: String
)

data class WhChoiceQuestion(
    val id: String,
    val scenarioEn: String,
    val scenarioHi: String,
    val contextClue: String,
    val options: List<String>,
    val correctIndex: Int,
    val completeQuestion: String,
    val explanationEn: String,
    val explanationHi: String
)

data class WhScrambledQuestion(
    val id: String,
    val promptEn: String,
    val promptHi: String,
    val scrambledWords: List<String>,
    val correctOrder: List<String>,
    val fullSentence: String,
    val hindiMeaning: String,
    val structureTag: String
)

data class WhNaturalAnswerPractice(
    val id: String,
    val questionEn: String,
    val questionHi: String,
    val scenario: String,
    val options: List<NaturalAnswerOption>,
    val explanationEn: String,
    val explanationHi: String
)

data class NaturalAnswerOption(
    val text: String,
    val isNatural: Boolean,
    val feedback: String
)

data class WhSpotErrorQuestion(
    val id: String,
    val wrongSentence: String,
    val hindiMeaning: String,
    val options: List<String>,
    val correctIndex: Int,
    val ruleExplainedEn: String,
    val ruleExplainedHi: String
)

data class MiniDialogueTurn(
    val speaker: String,
    val text: String,
    val hindi: String,
    val isUserTurn: Boolean = false
)

data class WhMiniDialogueScenario(
    val id: String,
    val title: String,
    val hindiTitle: String,
    val icon: ImageVector,
    val badgeColor: Color,
    val badgeBg: Color,
    val situationEn: String,
    val situationHi: String,
    val dialogueTurns: List<MiniDialogueTurn>,
    val userOptions: List<String>,
    val correctUserOptionIndex: Int,
    val takeAwayEn: String,
    val takeAwayHi: String
)

data class WhComprehensiveQuizQuestion(
    val id: String,
    val questionText: String,
    val hindiPrompt: String,
    val options: List<String>,
    val correctOptionIndex: Int,
    val explanationEn: String,
    val explanationHi: String,
    val skillType: String // e.g. "How Family", "Preposition Ending", "Modal Structure", "Subject/Object"
)

object WhQuestionsPracticeData {

    // 1. Fill in the Blanks
    val fillInBlanksList: List<WhFillBlankQuestion> = listOf(
        WhFillBlankQuestion(
            id = "fib_1",
            sentenceWithBlank = "________ is your elder brother living nowadays?",
            hindiMeaning = "Aapke bade bhai aajakal kahan reh rahe hain?",
            answerHint = "Answer hint: He lives in Bengaluru. (Location)",
            options = listOf("When", "Where", "What", "Which"),
            correctIndex = 1,
            explanationEn = "We use 'Where' to ask for location, residence, or places.",
            explanationHi = "sthan, rehne ki jagah ya shahar poochhne ke liye 'Where' ka istemal hota hai.",
            category = "Location"
        ),
        WhFillBlankQuestion(
            id = "fib_2",
            sentenceWithBlank = "________ did you reach home so late last night?",
            hindiMeaning = "Aap kal raat ghar itnee der se kyon phunche?",
            answerHint = "Answer hint: Because of severe traffic jam. (Reason)",
            options = listOf("Why", "How many", "Whose", "Who"),
            correctIndex = 0,
            explanationEn = "'Why' is used to ask for reasons, causes, and explanations.",
            explanationHi = "kaaran, vajah ya spashteekaran poochhne ke liye 'Why' aata hai.",
            category = "Reason"
        ),
        WhFillBlankQuestion(
            id = "fib_3",
            sentenceWithBlank = "________ time does your morning flight take off?",
            hindiMeaning = "Aapki subah ki phlait kitne bje udan bhartee hai?",
            answerHint = "Answer hint: Exactly at 6:45 AM. (Clock time)",
            options = listOf("Which", "What", "How", "Whose"),
            correctIndex = 1,
            explanationEn = "We say 'What time' when asking for a specific clock time.",
            explanationHi = "ghadi ka nishchit samay poochhne ke liye 'What time' bola jaata hai.",
            category = "Time"
        ),
        WhFillBlankQuestion(
            id = "fib_4",
            sentenceWithBlank = "________ shirt looks better on me, the blue one or the black one?",
            hindiMeaning = "mujh par kaun see shart jyada achhi lag rahi hai, neelee ya kalee?",
            answerHint = "Answer hint: You are choosing between 2 specific options.",
            options = listOf("What", "Which", "Where", "Whom"),
            correctIndex = 1,
            explanationEn = "'Which' is used when choosing from a limited or specified set of options.",
            explanationHi = "seemit vikalpon (jaise neelee ya kalee) mein se chunav karne ke liye 'Which' ka pryog hota hai.",
            category = "Choice"
        ),
        WhFillBlankQuestion(
            id = "fib_5",
            sentenceWithBlank = "________ did you meet at the conference yesterday?",
            hindiMeaning = "kal sammelan mein Aap Kis-se mile the?",
            answerHint = "Answer hint: I met the marketing director. (Person/Object)",
            options = listOf("Who", "Why", "Where", "Whose"),
            correctIndex = 0,
            explanationEn = "'Who' (or formal 'Whom') is used to ask about people.",
            explanationHi = "vyaktiyon ke baare mein poochhne ke liye 'Who' ka upyog hota hai.",
            category = "Person"
        ),
        WhFillBlankQuestion(
            id = "fib_6",
            sentenceWithBlank = "________ car is parked in front of our main gate?",
            hindiMeaning = "Hamare mukhy get ke saamne Kiski car khadi hai?",
            answerHint = "Answer hint: It belongs to our neighbor. (Ownership)",
            options = listOf("Who's", "Whose", "Which", "What"),
            correctIndex = 1,
            explanationEn = "'Whose' asks about ownership and possession.",
            explanationHi = "malik ya adhikar (Kiska/Kiski) poochhne ke liye 'Whose' aata hai.",
            category = "Possession"
        ),
        WhFillBlankQuestion(
            id = "fib_7",
            sentenceWithBlank = "How ________ sugar would you like in your black coffee?",
            hindiMeaning = "Aap Apni blaik coffee mein kitni cheeni lena pasand krenge?",
            answerHint = "Answer hint: Sugar is uncountable.",
            options = listOf("many", "much", "long", "often"),
            correctIndex = 1,
            explanationEn = "'How much' is used for uncountable substances like sugar, milk, and water.",
            explanationHi = "cheeni ankauntebal hai, isliye 'How much' ka upyog hota hai.",
            category = "How Family"
        ),
        WhFillBlankQuestion(
            id = "fib_8",
            sentenceWithBlank = "How ________ have you lived in this apartment?",
            hindiMeaning = "Aap is apartment mein kitne samay se reh rahe hain?",
            answerHint = "Answer hint: For about 5 years. (Duration)",
            options = listOf("far", "often", "long", "many"),
            correctIndex = 2,
            explanationEn = "'How long' asks about the duration or length of time.",
            explanationHi = "samay ki avdhi (kitni der/kitne saal) poochhne ke liye 'How long' aata hai.",
            category = "How Family"
        )
    )

    // 2. Choosing the correct WH-word
    val choiceQuestionsList: List<WhChoiceQuestion> = listOf(
        WhChoiceQuestion(
            id = "choice_1",
            scenarioEn = "You are in a restaurant looking at the menu with 4 dessert choices and want to ask your friend's pick.",
            scenarioHi = "Aap restorent mein menoo dekh rahe hain jahan 4 mithaiyon ke vikalp hain aur Aap dost ki pasand poochna chahte hain.",
            contextClue = "Limited choice from given menu",
            options = listOf("What dessert do you want?", "Which dessert do you want?", "Where dessert do you want?", "How dessert do you want?"),
            correctIndex = 1,
            completeQuestion = "Which dessert do you want?",
            explanationEn = "When selecting from a visible, limited set of items, 'Which' is the most accurate choice.",
            explanationHi = "jab saamne seemit vikalp maujood hon, toh 'Which' sabse sahi aur steek shabd hai."
        ),
        WhChoiceQuestion(
            id = "choice_2",
            scenarioEn = "You want to ask a colleague how frequently they attend client meetings in a month.",
            scenarioHi = "Aap Kisi sahakarmee se poochna chahte hain ki Ve mheene mein kitni bar klaint meeting mein jaate hain.",
            contextClue = "Frequency / Routine repetition",
            options = listOf("How far do you attend meetings?", "How long do you attend meetings?", "How often do you attend meetings?", "How many do you attend meetings?"),
            correctIndex = 2,
            completeQuestion = "How often do you attend client meetings?",
            explanationEn = "'How often' is used to ask about the frequency of habits or recurring events.",
            explanationHi = "Kisi kaam ki frequency (kitni bar) poochhne ke liye 'How often' bola jaata hai."
        ),
        WhChoiceQuestion(
            id = "choice_3",
            scenarioEn = "You found an unattended smartphone on the office desk and want to find its owner.",
            scenarioHi = "Aapko office desk par lavaris phone mila aur Aap Uske malik ka pta lgana chahte hain.",
            contextClue = "Possession / Ownership",
            options = listOf("Who's phone is this?", "Whose phone is this?", "Which phone is this?", "What phone is this?"),
            correctIndex = 1,
            completeQuestion = "Whose phone is this?",
            explanationEn = "'Whose' indicates possession ('Kiska'). 'Who's' is a contraction for 'Who is'.",
            explanationHi = "malik poochhne ke liye 'Whose' sahi vartnee hai ('Who\'s' ka arth 'Who is' hota hai)."
        ),
        WhChoiceQuestion(
            id = "choice_4",
            scenarioEn = "You want to politely ask a tourist in your city where their original hometown/country is.",
            scenarioHi = "Aap Kisi paryatak se vinamrta se poochna chahte hain ki Ve kis desh/shahar se sanbandh rakhte hain.",
            contextClue = "Origin with preposition ending",
            options = listOf("Where are you coming from?", "Where do you come from?", "From where are you?", "Both A and B are natural"),
            correctIndex = 3,
            completeQuestion = "Where are you coming from? / Where do you come from?",
            explanationEn = "Both 'Where are you coming from?' and 'Where do you come from?' are natural spoken English sentences.",
            explanationHi = "dono hi vaky prakritik bolchal mein bohot aam aur sahi hain."
        ),
        WhChoiceQuestion(
            id = "choice_5",
            scenarioEn = "You want to ask a friend casually and playfully why they arrived without an umbrella in heavy rain.",
            scenarioHi = "Aap dost se anaupcharik v dostana andaz mein poochna chahte hain ki Ve baarish mein chhate ke bina kaise aae.",
            contextClue = "Casual conversational surprise",
            options = listOf("How come you don't have an umbrella?", "How come don't you have an umbrella?", "Why you don't have an umbrella?", "Where is your umbrella come?"),
            correctIndex = 0,
            completeQuestion = "How come you don't have an umbrella?",
            explanationEn = "'How come' is followed by normal sentence order ('you don't have'), without inverting the verb.",
            explanationHi = "'How come' ke baad seedha vaky aata hai (you don't have)."
        )
    )

    // 3. Making Questions (Scrambled Words)
    val scrambledQuestionsList: List<WhScrambledQuestion> = listOf(
        WhScrambledQuestion(
            id = "scramble_1",
            promptEn = "Form a past tense question asking where someone bought their shoes.",
            promptHi = "Yeh poochhne ke liye sawal bnaen ki Unhone Apne joote kahan se khreede.",
            scrambledWords = listOf("did", "Where", "these shoes?", "you", "buy"),
            correctOrder = listOf("Where", "did", "you", "buy", "these shoes?"),
            fullSentence = "Where did you buy these shoes?",
            hindiMeaning = "aapne Yeh joote kahan se khreede?",
            structureTag = "WH + DID + Subject + V1"
        ),
        WhScrambledQuestion(
            id = "scramble_2",
            promptEn = "Form a polite question asking for help with a heavy bag.",
            promptHi = "bharee bag uthane mein madad mangne ke liye ek vinamr sawal bnaen.",
            scrambledWords = listOf("me", "How", "can", "with this bag?", "you", "help"),
            correctOrder = listOf("How", "can", "you", "help", "me", "with this bag?"),
            fullSentence = "How can you help me with this bag?",
            hindiMeaning = "Aap is bag mein Meri kya madad kar sakte hain?",
            structureTag = "WH + Modal + Subject + V1"
        ),
        WhScrambledQuestion(
            id = "scramble_3",
            promptEn = "Form a question asking who received the phone call.",
            promptHi = "Yeh poochhne ke liye sawal bnaen ki aapne Kisko phone kiya tha.",
            scrambledWords = listOf("call", "Who", "did", "last night?", "you"),
            correctOrder = listOf("Who", "did", "you", "call", "last night?"),
            fullSentence = "Who did you call last night?",
            hindiMeaning = "aapne kal raat Kise phone kiya tha?",
            structureTag = "Object Question (With DID)"
        ),
        WhScrambledQuestion(
            id = "scramble_4",
            promptEn = "Form a natural question ending with a preposition.",
            promptHi = "Preposition par khatm hone vala prakritik sawal bnaen.",
            scrambledWords = listOf("for?", "are", "Who", "waiting", "you"),
            correctOrder = listOf("Who", "are", "you", "waiting", "for?"),
            fullSentence = "Who are you waiting for?",
            hindiMeaning = "Aap Kiska intazar kar rahe hain?",
            structureTag = "Preposition at End"
        ),
        WhScrambledQuestion(
            id = "scramble_5",
            promptEn = "Form a question asking how long the journey takes.",
            promptHi = "safar mein kitna samay lgega Yeh poochhne ka sawal bnaen.",
            scrambledWords = listOf("will", "How", "the flight", "take?", "long"),
            correctOrder = listOf("How", "long", "will", "the flight", "take?"),
            fullSentence = "How long will the flight take?",
            hindiMeaning = "phlait mein kitni der lgegee?",
            structureTag = "How Long + Will + V1"
        )
    )

    // 4. Practice Giving Natural Answers (Robotic vs Spoken)
    val naturalAnswerList: List<WhNaturalAnswerPractice> = listOf(
        WhNaturalAnswerPractice(
            id = "nat_1",
            questionEn = "Where are you heading right now?",
            questionHi = "Aap abhi kahan jaa rahe hain?",
            scenario = "Your neighbor sees you walking in the hallway and asks friendly.",
            options = listOf(
                NaturalAnswerOption(
                    text = "I am heading to the local supermarket to buy groceries right now.",
                    isNatural = false,
                    feedback = "Too long and robotic. In casual spoken English, nobody repeats the entire question."
                ),
                NaturalAnswerOption(
                    text = "Just to the supermarket.",
                    isNatural = true,
                    feedback = "Perfect! Natural, crisp, and common in real-life English."
                )
            ),
            explanationEn = "Native speakers reply with concise phrases rather than complete full grammatical sentences.",
            explanationHi = "svabhavik batcheet mein log poora vaky dohrane ki jagah chhota aur steek jawab dete hain."
        ),
        WhNaturalAnswerPractice(
            id = "nat_2",
            questionEn = "Why did you miss yesterday's team standup meeting?",
            questionHi = "Aap kal ki teem meeting mein kyon nahi aae the?",
            scenario = "Your team leader asks you during a morning coffee break.",
            options = listOf(
                NaturalAnswerOption(
                    text = "I had a sudden doctor's appointment.",
                    isNatural = true,
                    feedback = "Excellent! Direct, polite, and completely natural."
                ),
                NaturalAnswerOption(
                    text = "I missed yesterday's team standup meeting because I had a doctor appointment.",
                    isNatural = false,
                    feedback = "Sounds like a written school exam answer rather than spoken dialogue."
                )
            ),
            explanationEn = "State your reason directly without parroting the question back.",
            explanationHi = "sawal ko dohrae bina seedhe Apna kaaran batayein."
        ),
        WhNaturalAnswerPractice(
            id = "nat_3",
            questionEn = "Who prepared this awesome biryani?",
            questionHi = "Yeh shandar biryanee Kisne bnaee?",
            scenario = "At a family dinner gathering.",
            options = listOf(
                NaturalAnswerOption(
                    text = "My sister did. / My sister.",
                    isNatural = true,
                    feedback = "Spot on! Using the auxiliary 'did' or just the person's name is the most natural way."
                ),
                NaturalAnswerOption(
                    text = "My sister prepared this awesome biryani for us.",
                    isNatural = false,
                    feedback = "Overly repetitive."
                )
            ),
            explanationEn = "For 'Who' subject questions, answer with '[Person] did' or just the name.",
            explanationHi = "'Who' vale svalon mein '[vyakti] did' ya kewal naam bolna sabse svabhavik treeka hai."
        ),
        WhNaturalAnswerPractice(
            id = "nat_4",
            questionEn = "How long have you been studying English?",
            questionHi = "Aap kitne samay se English seekh rahe hain?",
            scenario = "During an English speaking interview or class intro.",
            options = listOf(
                NaturalAnswerOption(
                    text = "For about six months now.",
                    isNatural = true,
                    feedback = "Great! Short prepositional phrase with time duration is standard."
                ),
                NaturalAnswerOption(
                    text = "I have been studying English for about six months now in my institute.",
                    isNatural = false,
                    feedback = "Understandable but overly stiff for normal conversation."
                )
            ),
            explanationEn = "'For [duration]' or 'Since [point in time]' is the crisp standard response.",
            explanationHi = "'For [samay]' ya 'Since [shuruaat]' se chhota jawab dena sabse behatar hai."
        )
    )

    // 5. Spot and Correct the Mistake
    val spotErrorsList: List<WhSpotErrorQuestion> = listOf(
        WhSpotErrorQuestion(
            id = "err_1",
            wrongSentence = "Where did you went on Sunday?",
            hindiMeaning = "Aap rvivar ko kahan gaye the?",
            options = listOf(
                "Where did you go on Sunday?",
                "Where you went on Sunday?",
                "Where did you gone on Sunday?",
                "Where were you go on Sunday?"
            ),
            correctIndex = 0,
            ruleExplainedEn = "Because 'did' is already in the past tense, the main verb MUST be in base form (go, NOT went).",
            ruleExplainedHi = "'did' pehle se hi bhootkal bta raha hai, isliye mukhy kriya hamesha V1 (go) hogi."
        ),
        WhSpotErrorQuestion(
            id = "err_2",
            wrongSentence = "Why you are not attending the lecture today?",
            hindiMeaning = "aaj Aap lekchar mein kyon shamil nahi ho rahe hain?",
            options = listOf(
                "Why are you not attending the lecture today?",
                "Why you do not attending the lecture today?",
                "Why did you not attending the lecture today?",
                "Why you aren't attend the lecture today?"
            ),
            correctIndex = 0,
            ruleExplainedEn = "In WH questions, the helping verb 'are' must come BEFORE the subject 'you'.",
            ruleExplainedHi = "WH prashnon mein Helping verb 'are' karta 'you' se pehle aata hai (Why are you...)."
        ),
        WhSpotErrorQuestion(
            id = "err_3",
            wrongSentence = "Can you tell me where is the reception desk?",
            hindiMeaning = "kya Aap Mujhe bta sakte hain ki risepshan desk kahan hai?",
            options = listOf(
                "Can you tell me where the reception desk is?",
                "Can you tell me where does the reception desk is?",
                "Can you tell me where the reception desk?",
                "Can you tell me where is situated reception desk?"
            ),
            correctIndex = 0,
            ruleExplainedEn = "In indirect polite questions starting with 'Can you tell me...', the inner clause follows normal Subject + Verb order.",
            ruleExplainedHi = "vinamr Indirect svalon mein 'where' ke baad seedha kram (the reception desk + is) aata hai."
        ),
        WhSpotErrorQuestion(
            id = "err_4",
            wrongSentence = "How much students passed the final exam?",
            hindiMeaning = "kitne chhatron ne antim preeksha paas ki?",
            options = listOf(
                "How many students passed the final exam?",
                "How long students passed the final exam?",
                "How often students passed the final exam?",
                "How far students passed the final exam?"
            ),
            correctIndex = 0,
            ruleExplainedEn = "Students are countable nouns. Always use 'How many' for countable people or items.",
            ruleExplainedHi = "chhatr gine jaa sakte hain (Countable), isliye 'How many' aaega."
        ),
        WhSpotErrorQuestion(
            id = "err_5",
            wrongSentence = "Who did paint this beautiful landscape?",
            hindiMeaning = "Yeh sundar pridrishy Kisne chitrit kiya?",
            options = listOf(
                "Who painted this beautiful landscape?",
                "Who does paint this beautiful landscape?",
                "Who did painted this beautiful landscape?",
                "Whom did paint this beautiful landscape?"
            ),
            correctIndex = 0,
            ruleExplainedEn = "In subject questions asking who performed the action, DO NOT use 'did'. Use the past verb directly ('Who painted...?').",
            ruleExplainedHi = "jab 'Who' Khud karta (kaam karne vala) ho, toh 'did' nahi lagta, seedhe V2 (Who painted) aata hai."
        )
    )

    // 6. Mini Conversations / Real-Life Scenarios
    val miniDialoguesList: List<WhMiniDialogueScenario> = listOf(
        WhMiniDialogueScenario(
            id = "dialogue_cafe",
            title = "At a Coffee Shop (kaiphe mein ordar dena)",
            hindiTitle = "dost ke saath kaiphe mein batcheet",
            icon = Icons.Default.Restaurant,
            badgeColor = Color(0xFFD97706),
            badgeBg = Color(0xFFFFFBEB),
            situationEn = "You and your friend are at the counter deciding what to order.",
            situationHi = "Aap aur Aapka dost kauntar par khade hain aur ordar tay kar rahe hain.",
            dialogueTurns = listOf(
                MiniDialogueTurn(speaker = "Friend", text = "The menu has so many special cold brews!", hindi = "menoo mein bohot sare speshal kold broo hain!"),
                MiniDialogueTurn(speaker = "You (Complete)", text = "???", hindi = "Aap kya poochhenge?", isUserTurn = true),
                MiniDialogueTurn(speaker = "Friend", text = "I think I'll have the hazelnut frappe.", hindi = "Mujhe lagta hai Main hezalanat phraipe loonga.")
            ),
            userOptions = listOf(
                "Which one would you recommend or prefer?",
                "Where are you drinking coffee?",
                "Why coffee is sweet?"
            ),
            correctUserOptionIndex = 0,
            takeAwayEn = "Use 'Which one would you prefer?' when choosing among distinct menu options.",
            takeAwayHi = "menoo mein se pasand poochhte samay 'Which one would you prefer?' bolna sabse prakritik hai."
        ),
        WhMiniDialogueScenario(
            id = "dialogue_hotel",
            title = "Hotel Check-In & Inquiries (hotal mein poochhtachh)",
            hindiTitle = "hotal risepshan par samay poochna",
            icon = Icons.Default.Forum,
            badgeColor = Color(0xFF2563EB),
            badgeBg = Color(0xFFEFF6FF),
            situationEn = "You just checked into your hotel room and want to know breakfast timings.",
            situationHi = "aapne hotal mein chek-in kiya hai aur subah ke nashte ka samay janna chahte hain.",
            dialogueTurns = listOf(
                MiniDialogueTurn(speaker = "Receptionist", text = "Welcome to Grand Palace Hotel, sir. Here are your key cards.", hindi = "hotal mein Aapka svagat hai sar. Yeh Aapke ki-kards hain."),
                MiniDialogueTurn(speaker = "You (Complete)", text = "???", hindi = "Aap nashte ka samay kaise poochhenge?", isUserTurn = true),
                MiniDialogueTurn(speaker = "Receptionist", text = "Complimentary breakfast is served from 7:00 AM to 10:30 AM on the 1st floor.", hindi = "breakfast subah 7:00 se 10:30 bje tak pehli manjil par prosa jaata hai.")
            ),
            userOptions = listOf(
                "Could you tell me what time breakfast is served tomorrow morning?",
                "What is breakfast time now?",
                "Why do you serve breakfast?"
            ),
            correctUserOptionIndex = 0,
            takeAwayEn = "Use polite indirect question 'Could you tell me what time...' at hotels and customer service.",
            takeAwayHi = "hotal ya risepshan par 'Could you tell me what time...' se poochna atydhik peshevar aur vinamr hai."
        ),
        WhMiniDialogueScenario(
            id = "dialogue_shopping",
            title = "Clothing Store Shopping (kapadon ki dukaan par)",
            hindiTitle = "dukaandar se keemat aur naap poochna",
            icon = Icons.Default.ShoppingBag,
            badgeColor = Color(0xFF059669),
            badgeBg = Color(0xFFECFDF5),
            situationEn = "You like a cotton jacket and want to ask the sales assistant for its cost.",
            situationHi = "Aapko ek kotan jaiket pasand aaee hai aur Aap selsmain se Uski keemat poochna chahte hain.",
            dialogueTurns = listOf(
                MiniDialogueTurn(speaker = "Sales Assistant", text = "Good evening! May I help you find something specific?", hindi = "shubh sandhya! kya Main Aapki Kuch madad kar sakta hoon?"),
                MiniDialogueTurn(speaker = "You (Complete)", text = "???", hindi = "Aap keemat kaise poochhenge?", isUserTurn = true),
                MiniDialogueTurn(speaker = "Sales Assistant", text = "This one is ₹2,499 after a 20% festive discount.", hindi = "Yeh 20% chhoot ke baad ₹2,499 ki hai.")
            ),
            userOptions = listOf(
                "How much does this cotton jacket cost?",
                "How many rupee is this jacket?",
                "What is price cost jacket?"
            ),
            correctUserOptionIndex = 0,
            takeAwayEn = "'How much does this [item] cost?' is the standard and polite way to inquire about prices.",
            takeAwayHi = "keemat poochhne ke liye 'How much does this... cost?' sabse manak treeka hai."
        ),
        WhMiniDialogueScenario(
            id = "dialogue_doctor",
            title = "At the Clinic (doctor ke paas)",
            hindiTitle = "dawa ki frequency ke baare mein poochna",
            icon = Icons.Default.LocalHospital,
            badgeColor = Color(0xFFDC2626),
            badgeBg = Color(0xFFFEF2F2),
            situationEn = "The doctor hands you a prescription with tablets.",
            situationHi = "doctor ne Aapko parchi di aur Aap dawa lene ka interval poochna chahte hain.",
            dialogueTurns = listOf(
                MiniDialogueTurn(speaker = "Doctor", text = "Take these two tablets for the next 5 days.", hindi = "agle 5 dinon tak Yeh do goliyan len."),
                MiniDialogueTurn(speaker = "You (Complete)", text = "???", hindi = "Aap kitni bar lenee hai Yeh kaise poochhenge?", isUserTurn = true),
                MiniDialogueTurn(speaker = "Doctor", text = "Twice a day, once after breakfast and once after dinner.", hindi = "din mein do bar, ek nashte ke baad aur ek raat ke khane ke baad.")
            ),
            userOptions = listOf(
                "How often should I take these tablets?",
                "How many days should I tablet?",
                "Where is the tablet taken?"
            ),
            correctUserOptionIndex = 0,
            takeAwayEn = "Ask 'How often should I take this?' for frequency of medications and dosages.",
            takeAwayHi = "dawaiyaan kitni bar lenee hain, Iske liye 'How often should I take this?' bolen."
        )
    )

    // 7. Comprehensive Mixed Practice Quiz & Final Test
    val mixedQuizQuestions: List<WhComprehensiveQuizQuestion> = listOf(
        WhComprehensiveQuizQuestion(
            id = "q_1",
            questionText = "Which sentence is grammatically correct in everyday spoken English?",
            hindiPrompt = "rozamarra ki bolchal mein kaun sa vaky vyakaran ki drishti se sahi hai?",
            options = listOf(
                "Who are you waiting for?",
                "For whom are you waiting for?",
                "Who you are waiting for?",
                "Whom did you wait for?"
            ),
            correctOptionIndex = 0,
            explanationEn = "'Who are you waiting for?' is the natural modern English standard with the preposition at the end.",
            explanationHi = "aadhunik bolchal mein 'Who are you waiting for?' sabse svabhavik aur manak roop hai.",
            skillType = "Preposition Ending"
        ),
        WhComprehensiveQuizQuestion(
            id = "q_2",
            questionText = "Choose the correct question to ask about the distance between Delhi and Agra:",
            hindiPrompt = "Delhi aur aagra ke beech ki dooree poochhne ke liye sahi sawal chunen:",
            options = listOf(
                "How far is Agra from Delhi?",
                "How much distance is Agra from Delhi?",
                "How long is Agra from Delhi?",
                "How many kilometers Agra is from Delhi?"
            ),
            correctOptionIndex = 0,
            explanationEn = "We use 'How far' for physical distance between locations.",
            explanationHi = "sthanon ke beech ki dooree poochhne ke liye 'How far' ka pryog hota hai.",
            skillType = "How Family"
        ),
        WhComprehensiveQuizQuestion(
            id = "q_3",
            questionText = "Identify the correct Subject Question asking who baked the cake:",
            hindiPrompt = "Yeh poochhne ke liye sahi Subject Question pahchanen ki kek Kisne bnaya:",
            options = listOf(
                "Who did bake this cake?",
                "Who baked this cake?",
                "Who was bake this cake?",
                "Whom baked this cake?"
            ),
            correctOptionIndex = 1,
            explanationEn = "In Subject questions, 'Who' is the subject, so do not use 'did'. Use the past verb 'baked' directly.",
            explanationHi = "Subject Questions mein 'did' nahi lagta, seedhe bhootkal kriya 'baked' aati hai.",
            skillType = "Subject vs Object"
        ),
        WhComprehensiveQuizQuestion(
            id = "q_4",
            questionText = "Which is the most polite and natural way to ask for the train station's location?",
            hindiPrompt = "relve station ka pta poochhne ka sabse vinamr aur svabhavik treeka kaun sa hai?",
            options = listOf(
                "Where is the train station?",
                "Could you please tell me where the train station is?",
                "Could you please tell me where is the train station?",
                "Where station is located please?"
            ),
            correctOptionIndex = 1,
            explanationEn = "In indirect polite questions, the order flips to normal: '...where the train station is'.",
            explanationHi = "vinamr Indirect svalon mein shabd kram seedha rehta hai (...where the train station is).",
            skillType = "Polite Indirect"
        ),
        WhComprehensiveQuizQuestion(
            id = "q_5",
            questionText = "Complete the question: \"How ________ cups of tea have you had today?\"",
            hindiPrompt = "vaky poora karein: \"How ________ cups of tea have you had today?\"",
            options = listOf(
                "much",
                "many",
                "long",
                "often"
            ),
            correctOptionIndex = 1,
            explanationEn = "'Cups' are countable items (1 cup, 2 cups), so use 'How many'.",
            explanationHi = "'Cups' gine jaa sakte hain, isliye 'How many' aaega.",
            skillType = "How Family"
        ),
        WhComprehensiveQuizQuestion(
            id = "q_6",
            questionText = "How do you ask about someone's daily wake-up routine?",
            hindiPrompt = "Kisi ki roz subah uthne ki dinacharya ke baare mein kaise poochhenge?",
            options = listOf(
                "When do you usually wake up?",
                "When did you wake up daily?",
                "When are you waking up everyday?",
                "When you wake up?"
            ),
            correctOptionIndex = 0,
            explanationEn = "For daily routines and habits, use 'WH + do/does + Subject + V1' (Present Simple).",
            explanationHi = "roz ki aadton ke liye 'When do you usually wake up?' sahi sanrachna hai.",
            skillType = "Master Structure DO"
        ),
        WhComprehensiveQuizQuestion(
            id = "q_7",
            questionText = "What is the most natural native response to: \"Why are you packing your luggage?\"",
            hindiPrompt = "\"Why are you packing your luggage?\" ka sabse svabhavik uttar kya hai?",
            options = listOf(
                "I am packing my luggage because I have a flight to Goa tonight.",
                "Because I'm catching a flight to Goa tonight.",
                "Yes, I am packing.",
                "For what purpose."
            ),
            correctOptionIndex = 1,
            explanationEn = "In real life, starting directly with 'Because + reason' sounds immediate, fluent, and natural.",
            explanationHi = "svabhavik bolchal mein 'Because + kaaran' se shuruaat karna sabse steek aur phlooent lagta hai.",
            skillType = "Natural Short Answers"
        ),
        WhComprehensiveQuizQuestion(
            id = "q_8",
            questionText = "Spot the correct sentence with Modal auxiliary:",
            hindiPrompt = "Modal auxiliary ke saath sahi vaky chunen:",
            options = listOf(
                "What should I to do now?",
                "What should I do now?",
                "What should I doing now?",
                "What I should do now?"
            ),
            correctOptionIndex = 1,
            explanationEn = "Modals (should/can/could/would) take raw base verb V1 without 'to'.",
            explanationHi = "Modal (should) ke baad bina 'to' ke kriya ka pehla roop (do) aata hai.",
            skillType = "Modal Structure"
        )
    )
}
