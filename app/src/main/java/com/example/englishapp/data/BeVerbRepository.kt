package com.example.englishapp.data

enum class BeVerbPracticeType(val labelEn: String, val labelHi: String) {
    FILL_BLANK("Fill in the Blank", "khalee jagah bhren"),
    CHOOSE_CORRECT("Choose Correct Sentence", "sahi vaky chunen"),
    CHANGE_NEGATIVE("Make Negative", "nkaratmak (Negative) bnaen"),
    CHANGE_QUESTION("Make Question", "prashn (Question) bnaen"),
    SHORT_ANSWER("Short Answer Practice", "sankshipt uttar (Short Answer)"),
    WH_QUESTION("WH Question", "WH prashn bnaen"),
    DAILY_COMMUNICATION("Daily Conversation", "dainik batcheet")
}

data class BeVerbPracticeQuestion(
    val id: Int,
    val type: BeVerbPracticeType,
    val promptEn: String,
    val promptHi: String,
    val contextSentence: String? = null,
    val options: List<String>,
    val correctIndex: Int,
    val explanationEn: String,
    val explanationHi: String,
    val tenseCategory: String // "Present", "Past", "Future", "Mixed"
)

data class BeVerbExampleItem(
    val english: String,
    val hindi: String,
    val category: String, // e.g., "Identity", "Feeling/State", "Location", "Affirmative", "Negative", "Question"
    val highlightWord: String
)

data class BeVerbDialogueItem(
    val question: String,
    val answer: String,
    val questionHi: String,
    val answerHi: String
)

data class BeVerbStructureRule(
    val typeName: String,
    val formula: String,
    val formulaHi: String,
    val exampleEn: String,
    val exampleHi: String
)

data class BeVerbTenseNotes(
    val tenseTitle: String,
    val verbsList: String,
    val definitionEn: String,
    val definitionHi: String,
    val chartRows: List<Pair<String, String>>, // e.g. "I" -> "am"
    val structures: List<BeVerbStructureRule>
)

object BeVerbRepository {

    // -------------------------------------------------------------
    // PART A: NOTES DATA
    // -------------------------------------------------------------

    val presentNotes = BeVerbTenseNotes(
        tenseTitle = "Present (am / is / are)",
        verbsList = "am, is, are",
        definitionEn = "In the present tense, 'Be' verbs (am, is, are) express identity, feelings or state of being, and location right now. There is no physical action verb.",
        definitionHi = "Present tense me 'Be' verbs (am, is, are) vartaman me kisi vyakti ya cheez ki pehchan (identity), sthiti (state/feelings), ya jagah (location) batate hain. Isme koi physical action nahi hota.",
        chartRows = listOf(
            "I" to "am",
            "He" to "is",
            "She" to "is",
            "It" to "is",
            "One person / thing (Singular)" to "is  (e.g., Rohan is, The bus is)",
            "You" to "are",
            "We" to "are",
            "They" to "are",
            "Multiple people / things (Plural)" to "are  (e.g., The boys are, Books are)"
        ),
        structures = listOf(
            BeVerbStructureRule(
                typeName = "Affirmative (+)",
                formula = "Subject + am/is/are + Complement",
                formulaHi = "Karta + am/is/are + anya shabd",
                exampleEn = "I am a student.",
                exampleHi = "Mai ek vidyarthi hoon."
            ),
            BeVerbStructureRule(
                typeName = "Negative (-)",
                formula = "Subject + am/is/are + not + Complement",
                formulaHi = "Karta + am/is/are + not + anya shabd",
                exampleEn = "I am not a student.",
                exampleHi = "Mai vidyarthi nahi hoon."
            ),
            BeVerbStructureRule(
                typeName = "Interrogative (?)",
                formula = "Am/Is/Are + Subject + Complement?",
                formulaHi = "Am/Is/Are + Karta + anya shabd?",
                exampleEn = "Am I a student?",
                exampleHi = "Kya mai vidyarthi hoon?"
            ),
            BeVerbStructureRule(
                typeName = "WH-Question (?)",
                formula = "WH-Word + am/is/are + Subject + Complement?",
                formulaHi = "WH-shabd + am/is/are + Karta + anya shabd?",
                exampleEn = "Where am I?",
                exampleHi = "Mai kahan hoon?"
            )
        )
    )

    val pastNotes = BeVerbTenseNotes(
        tenseTitle = "Past (was / were)",
        verbsList = "was, were",
        definitionEn = "In the past tense, 'Be' verbs (was, were) describe identity, condition, or location in the past (yesterday, earlier, etc.).",
        definitionHi = "Past tense me 'Be' verbs (was, were) beete hue samay (kal, pehle) me kisi vyakti ya cheez ki pehchan, sthiti ya sthan batate hain ('tha / the / thi').",
        chartRows = listOf(
            "I" to "was",
            "He" to "was",
            "She" to "was",
            "It" to "was",
            "One person / thing (Singular)" to "was  (e.g., Rohan was, The cat was)",
            "You" to "were",
            "We" to "were",
            "They" to "were",
            "Multiple people / things (Plural)" to "were  (e.g., Friends were, Doors were)"
        ),
        structures = listOf(
            BeVerbStructureRule(
                typeName = "Affirmative (+)",
                formula = "Subject + was/were + Complement",
                formulaHi = "Karta + was/were + anya shabd",
                exampleEn = "I was a student.",
                exampleHi = "Mai vidyarthi tha."
            ),
            BeVerbStructureRule(
                typeName = "Negative (-)",
                formula = "Subject + was/were + not + Complement",
                formulaHi = "Karta + was/were + not + anya shabd",
                exampleEn = "I was not a student.",
                exampleHi = "Mai vidyarthi nahi tha."
            ),
            BeVerbStructureRule(
                typeName = "Interrogative (?)",
                formula = "Was/Were + Subject + Complement?",
                formulaHi = "Was/Were + Karta + anya shabd?",
                exampleEn = "Was I a student?",
                exampleHi = "Kya mai vidyarthi tha?"
            ),
            BeVerbStructureRule(
                typeName = "WH-Question (?)",
                formula = "WH-Word + was/were + Subject + Complement?",
                formulaHi = "WH-shabd + was/were + Karta + anya shabd?",
                exampleEn = "Where was I?",
                exampleHi = "Mai kahan tha?"
            )
        )
    )

    val futureNotes = BeVerbTenseNotes(
        tenseTitle = "Future (will be)",
        verbsList = "will be",
        definitionEn = "In the future tense, 'will be' is used with all subjects to describe identity, state, or location that will happen in the coming time (tomorrow, later, etc.).",
        definitionHi = "Future tense me 'will be' aane wale samay (kal, baad me) me kisi ki pehchan, sthiti ya sthan batane ke liye sabhi subjects ke sath use hota hai ('hoga / honge / hogi').",
        chartRows = listOf(
            "I / We" to "will be  (Note: 'shall be' is also correct formally)",
            "He / She / It" to "will be",
            "You" to "will be",
            "They" to "will be",
            "Singular & Plural Subjects" to "will be  (e.g., Rohan will be, Guests will be)"
        ),
        structures = listOf(
            BeVerbStructureRule(
                typeName = "Affirmative (+)",
                formula = "Subject + will be + Complement",
                formulaHi = "Karta + will be + anya shabd",
                exampleEn = "I will be a doctor.",
                exampleHi = "Mai ek doctor banunga / hounga."
            ),
            BeVerbStructureRule(
                typeName = "Negative (-)",
                formula = "Subject + will not be + Complement",
                formulaHi = "Karta + will not be + anya shabd",
                exampleEn = "I will not be late.",
                exampleHi = "Mujhe der nahi hogi."
            ),
            BeVerbStructureRule(
                typeName = "Interrogative (?)",
                formula = "Will + Subject + be + Complement?",
                formulaHi = "Will + Karta + be + anya shabd?",
                exampleEn = "Will you be ready?",
                exampleHi = "Kya aap taiyar honge?"
            ),
            BeVerbStructureRule(
                typeName = "WH-Question (?)",
                formula = "WH-Word + will + Subject + be + Complement?",
                formulaHi = "WH-shabd + will + Karta + be + anya shabd?",
                exampleEn = "Where will you be?",
                exampleHi = "Aap kahan honge?"
            )
        )
    )

    // -------------------------------------------------------------
    // PART B: EXAMPLES DATA
    // -------------------------------------------------------------

    val presentExamples = listOf(
        // Identity
        BeVerbExampleItem("I am a college student.", "Mai college ka student hoon.", "Identity", "am"),
        BeVerbExampleItem("She is our new English teacher.", "Woh hamari nayi English teacher hain.", "Identity", "is"),
        BeVerbExampleItem("They are software engineers.", "Woh software engineer hain.", "Identity", "are"),
        // Feelings / State
        BeVerbExampleItem("I am very happy today.", "Mai aaj bahut khush hoon.", "State / Feeling", "am"),
        BeVerbExampleItem("He is tired after a long day.", "Woh lambe din ke baad thaka hua hai.", "State / Feeling", "is"),
        BeVerbExampleItem("We are very hungry right now.", "Hume abhi bahut bhookh lagi hai.", "State / Feeling", "are"),
        // Location
        BeVerbExampleItem("I am at home right now.", "Mai abhi ghar par hoon.", "Location", "am"),
        BeVerbExampleItem("My brother is at his office.", "Mera bhai apne office me hai.", "Location", "is"),
        BeVerbExampleItem("The car keys are on the dining table.", "Car ki chabhiyan dining table par hain.", "Location", "are"),
        // Affirmative, Negative, Questions
        BeVerbExampleItem("She is ready for the meeting.", "Woh meeting ke liye taiyar hai.", "Affirmative", "is"),
        BeVerbExampleItem("He is not busy right now.", "Woh abhi vyast nahi hai.", "Negative", "is not"),
        BeVerbExampleItem("Are you free this evening?", "Kya aap aaj shaam ko free hain?", "Yes/No Question", "Are"),
        BeVerbExampleItem("Where is your laptop?", "Aapka laptop kahan hai?", "WH Question", "is"),
        BeVerbExampleItem("Why are they so happy?", "Woh itne khush kyon hain?", "WH Question", "are")
    )

    val pastExamples = listOf(
        // Identity
        BeVerbExampleItem("He was our school principal last year.", "Woh pichhle saal hamare school principal the.", "Identity", "was"),
        BeVerbExampleItem("They were good classmates in college.", "Woh college me acche sahpati the.", "Identity", "were"),
        // Feelings / State
        BeVerbExampleItem("I was nervous before the interview.", "Mai interview se pehle ghabraya hua tha.", "State / Feeling", "was"),
        BeVerbExampleItem("She was sick yesterday.", "Woh kal bimar thi.", "State / Feeling", "was"),
        BeVerbExampleItem("The weather was very cold in January.", "January me mausam bahut thanda tha.", "State / Feeling", "was"),
        // Location
        BeVerbExampleItem("I was at the library all afternoon.", "Mai poori dopahar library me tha.", "Location", "was"),
        BeVerbExampleItem("They were at the railway station.", "Woh railway station par the.", "Location", "were"),
        BeVerbExampleItem("We were not in Delhi last weekend.", "Hum pichhle weekend Delhi me nahi the.", "Negative", "were not"),
        // Questions
        BeVerbExampleItem("Were you busy yesterday evening?", "Kya aap kal shaam ko busy the?", "Yes/No Question", "Were"),
        BeVerbExampleItem("Was he at the meeting on Monday?", "Kya woh somvaar ko meeting me tha?", "Yes/No Question", "Was"),
        BeVerbExampleItem("Where were you yesterday at 5 PM?", "Aap kal shaam 5 baje kahan the?", "WH Question", "were"),
        BeVerbExampleItem("Why was the shop closed?", "Dukaan kyon band thi?", "WH Question", "was")
    )

    val futureExamples = listOf(
        BeVerbExampleItem("I will be ready in ten minutes.", "Mai das minute me taiyar ho jaunga.", "Daily Routine", "will be"),
        BeVerbExampleItem("She will be at the clinic tomorrow morning.", "Woh kal subah clinic par hogi.", "Location", "will be"),
        BeVerbExampleItem("We will be very happy to meet you.", "Hume aapse milkar bahut khushi hogi.", "Feeling", "will be"),
        BeVerbExampleItem("He will not be at home this Sunday.", "Woh is ravivaar ghar par nahi hoga.", "Negative", "will not be"),
        BeVerbExampleItem("The final cricket match will be exciting.", "Final cricket match romanchak hoga.", "State", "will be"),
        BeVerbExampleItem("Will you be free tomorrow at 4 PM?", "Kya aap kal dopahar 4 baje free honge?", "Yes/No Question", "Will... be"),
        BeVerbExampleItem("Where will you be next Monday?", "Aap agle somvaar kahan honge?", "WH Question", "will... be"),
        BeVerbExampleItem("How will the weather be tomorrow?", "Kal mausam kaisa hoga?", "WH Question", "will... be")
    )

    val dailyDialogues = listOf(
        BeVerbDialogueItem(
            question = "Are you ready?",
            answer = "Yes, I am completely ready!",
            questionHi = "Kya aap taiyar hain?",
            answerHi = "Haan, mai bilkul taiyar hoon!"
        ),
        BeVerbDialogueItem(
            question = "Are you free right now?",
            answer = "No, I am a bit busy with work.",
            questionHi = "Kya aap abhi free hain?",
            answerHi = "Nahi, mai kaam me thoda busy hoon."
        ),
        BeVerbDialogueItem(
            question = "Where are you right now?",
            answer = "I am at home having tea.",
            questionHi = "Aap abhi kahan hain?",
            answerHi = "Mai ghar par chai pee raha hoon."
        ),
        BeVerbDialogueItem(
            question = "Were you at school yesterday?",
            answer = "No, I was absent because I was sick.",
            questionHi = "Kya aap kal school me the?",
            answerHi = "Nahi, mai bimar tha isliye absent tha."
        ),
        BeVerbDialogueItem(
            question = "Was the movie good?",
            answer = "Yes, it was really fantastic!",
            questionHi = "Kya film acchi thi?",
            answerHi = "Haan, woh sach me shandar thi!"
        ),
        BeVerbDialogueItem(
            question = "Will you be at home tonight?",
            answer = "Yes, I will be home by 8 PM.",
            questionHi = "Kya aap aaj raat ghar par honge?",
            answerHi = "Haan, mai raat 8 baje tak ghar par hounga."
        ),
        BeVerbDialogueItem(
            question = "Is your father at the office?",
            answer = "Yes, he is in a meeting right now.",
            questionHi = "Kya aapke pitaji office me hain?",
            answerHi = "Haan, woh abhi ek meeting me hain."
        ),
        BeVerbDialogueItem(
            question = "Why were you late this morning?",
            answer = "Because the traffic was terrible.",
            questionHi = "Aap aaj subah late kyon the?",
            answerHi = "Kyonki traffic bahut kharab tha."
        )
    )

    // -------------------------------------------------------------
    // PART C: 56 DAILY COMMUNICATION PRACTICE QUESTIONS
    // -------------------------------------------------------------

    private val masterQuestionBank: List<BeVerbPracticeQuestion> = listOf(
        // 1. Present Fill Blank
        BeVerbPracticeQuestion(
            id = 1,
            type = BeVerbPracticeType.FILL_BLANK,
            promptEn = "Complete the sentence: 'I ___ at home right now.'",
            promptHi = "Vakya poora karein: 'I ___ at home right now.'",
            contextSentence = "Situation: Telling someone your current location.",
            options = listOf("am", "is", "are", "was"),
            correctIndex = 0,
            explanationEn = "With the subject 'I' in the present tense, we always use 'am'.",
            explanationHi = "Present tense me 'I' ke sath hamesha 'am' lagta hai.",
            tenseCategory = "Present"
        ),
        BeVerbPracticeQuestion(
            id = 2,
            type = BeVerbPracticeType.FILL_BLANK,
            promptEn = "Complete the sentence: 'She ___ ready for the interview.'",
            promptHi = "Vakya poora karein: 'She ___ ready for the interview.'",
            contextSentence = "Situation: Describing someone's current readiness.",
            options = listOf("am", "is", "are", "were"),
            correctIndex = 1,
            explanationEn = "With third-person singular subjects (He, She, It, one person), use 'is'.",
            explanationHi = "He, She, It aur ek vyakti ke sath present me 'is' lagta hai.",
            tenseCategory = "Present"
        ),
        BeVerbPracticeQuestion(
            id = 3,
            type = BeVerbPracticeType.FILL_BLANK,
            promptEn = "Complete the sentence: 'They ___ our new neighbors.'",
            promptHi = "Vakya poora karein: 'They ___ our new neighbors.'",
            contextSentence = "Situation: Introducing plural people.",
            options = listOf("is", "am", "are", "was"),
            correctIndex = 2,
            explanationEn = "With plural subjects like 'They' or 'We', use 'are'.",
            explanationHi = "Plural subjects jaise 'They' ya 'We' ke sath 'are' lagta hai.",
            tenseCategory = "Present"
        ),
        BeVerbPracticeQuestion(
            id = 4,
            type = BeVerbPracticeType.FILL_BLANK,
            promptEn = "Complete the sentence: 'You ___ very kind and helpful.'",
            promptHi = "Vakya poora karein: 'You ___ very kind and helpful.'",
            contextSentence = "Situation: Giving a compliment to the listener.",
            options = listOf("is", "are", "am", "was"),
            correctIndex = 1,
            explanationEn = "'You' always takes 'are' in the present tense, whether singular or plural.",
            explanationHi = "'You' ke sath present me hamesha 'are' ka prayog hota hai.",
            tenseCategory = "Present"
        ),
        // 5. Past Fill Blank
        BeVerbPracticeQuestion(
            id = 5,
            type = BeVerbPracticeType.FILL_BLANK,
            promptEn = "Complete the sentence: 'I ___ very busy yesterday.'",
            promptHi = "Vakya poora karein: 'I ___ very busy yesterday.'",
            contextSentence = "Situation: Talking about yesterday's schedule.",
            options = listOf("am", "was", "were", "is"),
            correctIndex = 1,
            explanationEn = "In the past tense with 'I', use 'was'.",
            explanationHi = "Past tense me 'I' ke sath 'was' lagta hai (mai kal vyast tha).",
            tenseCategory = "Past"
        ),
        BeVerbPracticeQuestion(
            id = 6,
            type = BeVerbPracticeType.FILL_BLANK,
            promptEn = "Complete the sentence: 'We ___ in Mumbai last week.'",
            promptHi = "Vakya poora karein: 'We ___ in Mumbai last week.'",
            contextSentence = "Situation: Describing past location of a group.",
            options = listOf("was", "were", "are", "is"),
            correctIndex = 1,
            explanationEn = "With plural subjects like 'We' in the past, use 'were'.",
            explanationHi = "Past tense me 'We' ke sath 'were' lagta hai (hum Mumbai me the).",
            tenseCategory = "Past"
        ),
        BeVerbPracticeQuestion(
            id = 7,
            type = BeVerbPracticeType.FILL_BLANK,
            promptEn = "Complete the sentence: 'The weather ___ pleasant yesterday.'",
            promptHi = "Vakya poora karein: 'The weather ___ pleasant yesterday.'",
            contextSentence = "Situation: Discussing yesterday's climate.",
            options = listOf("was", "were", "is", "are"),
            correctIndex = 0,
            explanationEn = "'The weather' is singular uncountable, so use 'was'.",
            explanationHi = "'The weather' singular hai, isliye past me 'was' aayega.",
            tenseCategory = "Past"
        ),
        BeVerbPracticeQuestion(
            id = 8,
            type = BeVerbPracticeType.FILL_BLANK,
            promptEn = "Complete the sentence: 'Where ___ you yesterday morning?'",
            promptHi = "Vakya poora karein: 'Where ___ you yesterday morning?'",
            contextSentence = "Situation: Asking a friend about past location.",
            options = listOf("was", "were", "are", "is"),
            correctIndex = 1,
            explanationEn = "With 'you' in past questions, always use 'were' (Where were you?).",
            explanationHi = "'you' ke sath past question me 'were' use hota hai (Where were you?).",
            tenseCategory = "Past"
        ),
        // 9. Future Fill Blank
        BeVerbPracticeQuestion(
            id = 9,
            type = BeVerbPracticeType.FILL_BLANK,
            promptEn = "Complete the sentence: 'I ___ free tomorrow evening.'",
            promptHi = "Vakya poora karein: 'I ___ free tomorrow evening.'",
            contextSentence = "Situation: Planning future availability.",
            options = listOf("will be", "will", "am", "was"),
            correctIndex = 0,
            explanationEn = "For state or availability in the future, use 'will be'.",
            explanationHi = "Bhavishya me uplabdh hone ke liye 'will be' ka prayog hota hai.",
            tenseCategory = "Future"
        ),
        BeVerbPracticeQuestion(
            id = 10,
            type = BeVerbPracticeType.FILL_BLANK,
            promptEn = "Complete the sentence: 'She ___ at the airport at 6 PM.'",
            promptHi = "Vakya poora karein: 'She ___ at the airport at 6 PM.'",
            contextSentence = "Situation: Confirming future location.",
            options = listOf("will be", "is", "was be", "will is"),
            correctIndex = 0,
            explanationEn = "Future be verb for all persons is 'will be'.",
            explanationHi = "Future me sabhi subjects ke sath 'will be' lagta hai.",
            tenseCategory = "Future"
        ),
        // 11. Choose Correct Sentence
        BeVerbPracticeQuestion(
            id = 11,
            type = BeVerbPracticeType.CHOOSE_CORRECT,
            promptEn = "Which sentence is grammatically correct?",
            promptHi = "Kaun sa vakya vyakaranik roop se sahi hai?",
            options = listOf(
                "They is very happy today.",
                "They are very happy today.",
                "They am very happy today.",
                "They was very happy today."
            ),
            correctIndex = 1,
            explanationEn = "'They' is plural and requires 'are' in the present tense.",
            explanationHi = "'They' bahuvachan hai, isliye present me 'are' lagta hai.",
            tenseCategory = "Present"
        ),
        BeVerbPracticeQuestion(
            id = 12,
            type = BeVerbPracticeType.CHOOSE_CORRECT,
            promptEn = "Which sentence is grammatically correct?",
            promptHi = "Kaun sa vakya vyakaranik roop se sahi hai?",
            options = listOf(
                "He was not at school yesterday.",
                "He were not at school yesterday.",
                "He was no at school yesterday.",
                "He are not at school yesterday."
            ),
            correctIndex = 0,
            explanationEn = "Singular subject 'He' takes 'was not' for past negative statements.",
            explanationHi = "'He' ke sath past negative me 'was not' lagta hai.",
            tenseCategory = "Past"
        ),
        BeVerbPracticeQuestion(
            id = 13,
            type = BeVerbPracticeType.CHOOSE_CORRECT,
            promptEn = "Which question is grammatically correct?",
            promptHi = "Kaun sa prashna bilkul sahi hai?",
            options = listOf(
                "Are you ready for lunch?",
                "Is you ready for lunch?",
                "Am you ready for lunch?",
                "You are ready for lunch?"
            ),
            correctIndex = 0,
            explanationEn = "Questions with 'you' begin with 'Are' (Are you ready?).",
            explanationHi = "'You' ke sath sawal poochte waqt 'Are' aage aata hai (Are you ready?).",
            tenseCategory = "Present"
        ),
        BeVerbPracticeQuestion(
            id = 14,
            type = BeVerbPracticeType.CHOOSE_CORRECT,
            promptEn = "Which sentence is grammatically correct for future?",
            promptHi = "Future ke liye kaun sa vakya sahi hai?",
            options = listOf(
                "We will be at your house by 7 PM.",
                "We will are at your house by 7 PM.",
                "We will is at your house by 7 PM.",
                "We be will at your house by 7 PM."
            ),
            correctIndex = 0,
            explanationEn = "'will be' is the correct future be verb structure.",
            explanationHi = "Sahi future form 'will be' hota hai (We will be at your house).",
            tenseCategory = "Future"
        ),
        // 15. Change to Negative
        BeVerbPracticeQuestion(
            id = 15,
            type = BeVerbPracticeType.CHANGE_NEGATIVE,
            promptEn = "Change to negative: 'He is busy today.'",
            promptHi = "Negative me badlein: 'He is busy today.'",
            options = listOf(
                "He is not busy today.",
                "He does not busy today.",
                "He not is busy today.",
                "He was not busy today."
            ),
            correctIndex = 0,
            explanationEn = "For 'Be' verbs, simply add 'not' after 'is': 'He is not busy today.'",
            explanationHi = "Be verb me 'is' ke turant baad 'not' lagate hain: 'He is not busy today.'",
            tenseCategory = "Present"
        ),
        BeVerbPracticeQuestion(
            id = 16,
            type = BeVerbPracticeType.CHANGE_NEGATIVE,
            promptEn = "Change to negative: 'I was tired last night.'",
            promptHi = "Negative me badlein: 'I was tired last night.'",
            options = listOf(
                "I was not tired last night.",
                "I did not tired last night.",
                "I not was tired last night.",
                "I am not tired last night."
            ),
            correctIndex = 0,
            explanationEn = "Add 'not' after 'was': 'I was not tired last night.'",
            explanationHi = "'was' ke baad 'not' lagayein: 'I was not tired last night.'",
            tenseCategory = "Past"
        ),
        BeVerbPracticeQuestion(
            id = 17,
            type = BeVerbPracticeType.CHANGE_NEGATIVE,
            promptEn = "Change to negative: 'They were in the office.'",
            promptHi = "Negative me badlein: 'They were in the office.'",
            options = listOf(
                "They were not in the office.",
                "They did not in the office.",
                "They are not in the office.",
                "They were no in the office."
            ),
            correctIndex = 0,
            explanationEn = "Plural past negative: 'They were not in the office.'",
            explanationHi = "'were' ke baad 'not' lagta hai: 'They were not in the office.'",
            tenseCategory = "Past"
        ),
        BeVerbPracticeQuestion(
            id = 18,
            type = BeVerbPracticeType.CHANGE_NEGATIVE,
            promptEn = "Change to negative: 'She will be late.'",
            promptHi = "Negative me badlein: 'She will be late.'",
            options = listOf(
                "She will not be late.",
                "She will be not late.",
                "She not will be late.",
                "She does not will be late."
            ),
            correctIndex = 0,
            explanationEn = "In future sentences, 'not' comes between 'will' and 'be': 'will not be'.",
            explanationHi = "Future me 'not' 'will' aur 'be' ke beech lagta hai: 'will not be late'.",
            tenseCategory = "Future"
        ),
        // 19. Change to Question
        BeVerbPracticeQuestion(
            id = 19,
            type = BeVerbPracticeType.CHANGE_QUESTION,
            promptEn = "Change to a question: 'You are ready.'",
            promptHi = "Prashna banayein: 'You are ready.'",
            options = listOf(
                "Are you ready?",
                "Do you ready?",
                "Is you ready?",
                "You are ready?"
            ),
            correctIndex = 0,
            explanationEn = "Move the be verb 'Are' to the front: 'Are you ready?'",
            explanationHi = "Be verb 'Are' ko vakya ke shuru me layein: 'Are you ready?'",
            tenseCategory = "Present"
        ),
        BeVerbPracticeQuestion(
            id = 20,
            type = BeVerbPracticeType.CHANGE_QUESTION,
            promptEn = "Change to a question: 'She is at home.'",
            promptHi = "Prashna banayein: 'She is at home.'",
            options = listOf(
                "Is she at home?",
                "Does she at home?",
                "Are she at home?",
                "She is at home?"
            ),
            correctIndex = 0,
            explanationEn = "Move 'Is' to the beginning: 'Is she at home?'",
            explanationHi = "'Is' ko shuru me lagayein: 'Is she at home?'",
            tenseCategory = "Present"
        ),
        BeVerbPracticeQuestion(
            id = 21,
            type = BeVerbPracticeType.CHANGE_QUESTION,
            promptEn = "Change to a question: 'He was angry yesterday.'",
            promptHi = "Prashna banayein: 'He was angry yesterday.'",
            options = listOf(
                "Was he angry yesterday?",
                "Did he was angry yesterday?",
                "Were he angry yesterday?",
                "Is he angry yesterday?"
            ),
            correctIndex = 0,
            explanationEn = "Move 'Was' to the beginning: 'Was he angry yesterday?'",
            explanationHi = "'Was' ko aage layein: 'Was he angry yesterday?'",
            tenseCategory = "Past"
        ),
        BeVerbPracticeQuestion(
            id = 22,
            type = BeVerbPracticeType.CHANGE_QUESTION,
            promptEn = "Change to a question: 'You will be free tomorrow.'",
            promptHi = "Prashna banayein: 'You will be free tomorrow.'",
            options = listOf(
                "Will you be free tomorrow?",
                "Will be you free tomorrow?",
                "Are you will be free tomorrow?",
                "Do you will be free tomorrow?"
            ),
            correctIndex = 0,
            explanationEn = "In future questions, put 'Will' first, followed by subject, then 'be': 'Will you be free tomorrow?'",
            explanationHi = "Sawal me 'Will' aage aata hai, phir subject, phir 'be': 'Will you be free tomorrow?'",
            tenseCategory = "Future"
        ),
        // 23. Short Answer Practice
        BeVerbPracticeQuestion(
            id = 23,
            type = BeVerbPracticeType.SHORT_ANSWER,
            promptEn = "Question: 'Are you tired?' Choose the natural positive short answer:",
            promptHi = "Prashna: 'Are you tired?' Sahi natural short answer chunein:",
            contextSentence = "Dialogue: Asking about physical state.",
            options = listOf(
                "Yes, I am.",
                "Yes, I do.",
                "Yes, I was.",
                "Yes, I will."
            ),
            correctIndex = 0,
            explanationEn = "In response to 'Are you...?', answer 'Yes, I am.' or 'No, I am not.'",
            explanationHi = "'Are you...?' ka javab 'Yes, I am.' ya 'No, I am not.' hota hai.",
            tenseCategory = "Present"
        ),
        BeVerbPracticeQuestion(
            id = 24,
            type = BeVerbPracticeType.SHORT_ANSWER,
            promptEn = "Question: 'Is Rahul at home?' Choose the correct negative short answer:",
            promptHi = "Prashna: 'Is Rahul at home?' Sahi negative short answer chunein:",
            options = listOf(
                "No, he isn't.",
                "No, he doesn't.",
                "No, he wasn't.",
                "No, he not."
            ),
            correctIndex = 0,
            explanationEn = "To answer 'Is he...?', use 'No, he isn't' (or 'No, he is not').",
            explanationHi = "'Is he...?' ka negative short answer 'No, he isn't' hota hai.",
            tenseCategory = "Present"
        ),
        BeVerbPracticeQuestion(
            id = 25,
            type = BeVerbPracticeType.SHORT_ANSWER,
            promptEn = "Question: 'Were you busy yesterday?' Choose the correct positive short answer:",
            promptHi = "Prashna: 'Were you busy yesterday?' Sahi positive short answer chunein:",
            options = listOf(
                "Yes, I was.",
                "Yes, I were.",
                "Yes, I did.",
                "Yes, I am."
            ),
            correctIndex = 0,
            explanationEn = "When asked 'Were you...?', reply about yourself in the past: 'Yes, I was.'",
            explanationHi = "Kal ke baare me poochne par khud ke liye bolenge: 'Yes, I was.'",
            tenseCategory = "Past"
        ),
        BeVerbPracticeQuestion(
            id = 26,
            type = BeVerbPracticeType.SHORT_ANSWER,
            promptEn = "Question: 'Will you be available at 5 PM?' Choose the natural short answer:",
            promptHi = "Prashna: 'Will you be available at 5 PM?' Sahi short answer chunein:",
            options = listOf(
                "Yes, I will.",
                "Yes, I am.",
                "Yes, I do.",
                "Yes, I was."
            ),
            correctIndex = 0,
            explanationEn = "For future 'Will you...?' questions, the short answer is 'Yes, I will.'",
            explanationHi = "'Will you...?' prashna ka short javab 'Yes, I will.' hota hai.",
            tenseCategory = "Future"
        ),
        // 27. WH Questions
        BeVerbPracticeQuestion(
            id = 27,
            type = BeVerbPracticeType.WH_QUESTION,
            promptEn = "Complete the WH question: 'Where ___ my glasses?'",
            promptHi = "WH prashna poora karein: 'Where ___ my glasses?'",
            contextSentence = "'Glasses' (chashma) is considered grammatically plural.",
            options = listOf("are", "is", "am", "was"),
            correctIndex = 0,
            explanationEn = "'Glasses' is plural in English, so use 'are': 'Where are my glasses?'",
            explanationHi = "English me 'glasses' bahuvachan mana jata hai, isliye 'are' aayega.",
            tenseCategory = "Present"
        ),
        BeVerbPracticeQuestion(
            id = 28,
            type = BeVerbPracticeType.WH_QUESTION,
            promptEn = "Complete the WH question: 'Why ___ you absent yesterday?'",
            promptHi = "WH prashna poora karein: 'Why ___ you absent yesterday?'",
            contextSentence = "Situation: Asking a student why they missed class yesterday.",
            options = listOf("were", "was", "are", "did"),
            correctIndex = 0,
            explanationEn = "With 'you' in past tense, the correct form is 'were': 'Why were you absent?'",
            explanationHi = "'you' ke sath past me 'were' aayega: 'Why were you absent yesterday?'",
            tenseCategory = "Past"
        ),
        BeVerbPracticeQuestion(
            id = 29,
            type = BeVerbPracticeType.WH_QUESTION,
            promptEn = "Complete the WH question: 'Who ___ that person with you yesterday?'",
            promptHi = "WH prashna poora karein: 'Who ___ that person with you yesterday?'",
            contextSentence = "Situation: Inquiring about a single individual from yesterday.",
            options = listOf("was", "were", "is", "are"),
            correctIndex = 0,
            explanationEn = "'That person' is singular in the past, so use 'was'.",
            explanationHi = "'That person' ek vyakti hai, past me 'was' lagta hai.",
            tenseCategory = "Past"
        ),
        BeVerbPracticeQuestion(
            id = 30,
            type = BeVerbPracticeType.WH_QUESTION,
            promptEn = "Complete the WH question: 'When ___ the meeting tomorrow?'",
            promptHi = "WH prashna poora karein: 'When ___ the meeting tomorrow?'",
            contextSentence = "Situation: Inquiring about tomorrow's scheduled time.",
            options = listOf("will be", "is be", "was", "were"),
            correctIndex = 0,
            explanationEn = "For future events, use 'will be': 'When will the meeting be?' or 'When will be...'",
            explanationHi = "Future timing poochne ke liye 'will be' ka prayog hota hai.",
            tenseCategory = "Future"
        ),
        // 31. Daily Communication
        BeVerbPracticeQuestion(
            id = 31,
            type = BeVerbPracticeType.DAILY_COMMUNICATION,
            promptEn = "You want to say 'Mai raste me hoon' in English. Which sentence is correct?",
            promptHi = "Aapko kehna hai 'Mai raste me hoon'. Sahi English kya hai?",
            options = listOf(
                "I am on the way.",
                "I was on the way.",
                "I on the way.",
                "I will on the way."
            ),
            correctIndex = 0,
            explanationEn = "'I am on the way' is the natural phrase for expressing that you are currently traveling.",
            explanationHi = "Abhi raste me hone ke liye 'I am on the way' bola jata hai.",
            tenseCategory = "Present"
        ),
        BeVerbPracticeQuestion(
            id = 32,
            type = BeVerbPracticeType.DAILY_COMMUNICATION,
            promptEn = "How do you ask someone 'Kya aap naraz hain?' in natural English?",
            promptHi = "'Kya aap naraz hain?' ko natural English me kaise poochenge?",
            options = listOf(
                "Are you upset?",
                "Do you upset?",
                "Is you upset?",
                "Were you upset?"
            ),
            correctIndex = 0,
            explanationEn = "'Are you upset?' uses the present be verb to ask about current feelings.",
            explanationHi = "Vartaman bhavna poochne ke liye 'Are you upset?' sahi hai.",
            tenseCategory = "Present"
        ),
        BeVerbPracticeQuestion(
            id = 33,
            type = BeVerbPracticeType.DAILY_COMMUNICATION,
            promptEn = "Your friend asks: 'Was the food spicy?' You want to say 'Nahi, bilkul nahi tha.'",
            promptHi = "Aapke dost ne pucha: 'Was the food spicy?' Aapko kehna hai 'Nahi, bilkul nahi tha.'",
            options = listOf(
                "No, it was not spicy at all.",
                "No, it is not spicy at all.",
                "No, it does not spicy.",
                "No, it will not spicy."
            ),
            correctIndex = 0,
            explanationEn = "Since the question is in the past ('Was the food...'), answer in the past: 'it was not...'",
            explanationHi = "Sawal past me tha ('Was the food...'), isliye javab bhi past me hoga: 'it was not...'",
            tenseCategory = "Past"
        ),
        BeVerbPracticeQuestion(
            id = 34,
            type = BeVerbPracticeType.DAILY_COMMUNICATION,
            promptEn = "You want to reassure a colleague: 'Chinta mat karo, sab theek ho jayega.' Which is correct?",
            promptHi = "'Chinta mat karo, sab theek ho jayega' ke liye sahi vakya chunein:",
            options = listOf(
                "Don't worry, everything will be fine.",
                "Don't worry, everything is be fine.",
                "Don't worry, everything will fine.",
                "Don't worry, everything was fine."
            ),
            correctIndex = 0,
            explanationEn = "'Everything will be fine' is the standard future reassurance phrase.",
            explanationHi = "Bhavishya ke liye 'everything will be fine' bola jata hai.",
            tenseCategory = "Future"
        ),
        // 35 to 56: Additional Daily Communication Practice
        BeVerbPracticeQuestion(
            id = 35,
            type = BeVerbPracticeType.FILL_BLANK,
            promptEn = "Complete: 'My parents ___ very proud of me.'",
            promptHi = "Vakya poora karein: 'My parents ___ very proud of me.'",
            contextSentence = "'Parents' refers to mother and father (plural).",
            options = listOf("are", "is", "am", "was"),
            correctIndex = 0,
            explanationEn = "'Parents' is plural, so use 'are'.",
            explanationHi = "'Parents' plural hota hai (mata-pita), isliye 'are' aayega.",
            tenseCategory = "Present"
        ),
        BeVerbPracticeQuestion(
            id = 36,
            type = BeVerbPracticeType.FILL_BLANK,
            promptEn = "Complete: 'The train ___ late today.'",
            promptHi = "Vakya poora karein: 'The train ___ late today.'",
            contextSentence = "Situation: Station announcement right now.",
            options = listOf("is", "are", "am", "were"),
            correctIndex = 0,
            explanationEn = "'The train' is singular, so use 'is'.",
            explanationHi = "'The train' singular hai, isliye 'is' lagega.",
            tenseCategory = "Present"
        ),
        BeVerbPracticeQuestion(
            id = 37,
            type = BeVerbPracticeType.FILL_BLANK,
            promptEn = "Complete: 'Both of my brothers ___ doctors.'",
            promptHi = "Vakya poora karein: 'Both of my brothers ___ doctors.'",
            options = listOf("are", "is", "am", "was"),
            correctIndex = 0,
            explanationEn = "'Both of my brothers' indicates two people (plural), so use 'are'.",
            explanationHi = "Do bhaiyon (plural) ki baat ho rahi hai, isliye 'are' aayega.",
            tenseCategory = "Present"
        ),
        BeVerbPracticeQuestion(
            id = 38,
            type = BeVerbPracticeType.FILL_BLANK,
            promptEn = "Complete: 'It ___ very hot yesterday afternoon.'",
            promptHi = "Vakya poora karein: 'It ___ very hot yesterday afternoon.'",
            options = listOf("was", "were", "is", "are"),
            correctIndex = 0,
            explanationEn = "With dummy subject 'It' in the past, use 'was'.",
            explanationHi = "Mausam ke liye 'It' ke sath past me 'was' lagta hai.",
            tenseCategory = "Past"
        ),
        BeVerbPracticeQuestion(
            id = 39,
            type = BeVerbPracticeType.FILL_BLANK,
            promptEn = "Complete: 'All the shops ___ closed last Sunday.'",
            promptHi = "Vakya poora karein: 'All the shops ___ closed last Sunday.'",
            options = listOf("were", "was", "are", "is"),
            correctIndex = 0,
            explanationEn = "'All the shops' is plural in the past, so use 'were'.",
            explanationHi = "Sabhi dukaanein (plural) kal band thi, isliye 'were' aayega.",
            tenseCategory = "Past"
        ),
        BeVerbPracticeQuestion(
            id = 40,
            type = BeVerbPracticeType.FILL_BLANK,
            promptEn = "Complete: 'The test ___ very easy tomorrow.'",
            promptHi = "Vakya poora karein: 'The test ___ very easy tomorrow.'",
            options = listOf("will be", "is", "was", "will"),
            correctIndex = 0,
            explanationEn = "Predicting the state of tomorrow's test requires 'will be'.",
            explanationHi = "Kal ke test ke liye 'will be' ka prayog hoga.",
            tenseCategory = "Future"
        ),
        BeVerbPracticeQuestion(
            id = 41,
            type = BeVerbPracticeType.CHOOSE_CORRECT,
            promptEn = "Which sentence correctly describes past location?",
            promptHi = "Past location batane ke liye kaun sa vakya sahi hai?",
            options = listOf(
                "We were at the hospital yesterday.",
                "We was at the hospital yesterday.",
                "We are at the hospital yesterday.",
                "We be at the hospital yesterday."
            ),
            correctIndex = 0,
            explanationEn = "'We' takes 'were' in the past tense.",
            explanationHi = "'We' ke sath past me 'were' ka prayog hota hai.",
            tenseCategory = "Past"
        ),
        BeVerbPracticeQuestion(
            id = 42,
            type = BeVerbPracticeType.CHOOSE_CORRECT,
            promptEn = "Which sentence correctly uses 'am'?",
            promptHi = "'am' ka sahi prayog kaun se vakya me hai?",
            options = listOf(
                "I am interested in learning English.",
                "He am interested in learning English.",
                "They am interested in learning English.",
                "You am interested in learning English."
            ),
            correctIndex = 0,
            explanationEn = "'am' is strictly used only with the subject 'I'.",
            explanationHi = "'am' sirf aur sirf 'I' ke sath lagta hai.",
            tenseCategory = "Present"
        ),
        BeVerbPracticeQuestion(
            id = 43,
            type = BeVerbPracticeType.CHANGE_NEGATIVE,
            promptEn = "Make negative: 'The keys are in my pocket.'",
            promptHi = "Negative banayein: 'The keys are in my pocket.'",
            options = listOf(
                "The keys are not in my pocket.",
                "The keys do not in my pocket.",
                "The keys is not in my pocket.",
                "The keys were not in my pocket."
            ),
            correctIndex = 0,
            explanationEn = "Add 'not' after 'are': 'The keys are not in my pocket.'",
            explanationHi = "'are' ke baad 'not' lagayein: 'The keys are not in my pocket.'",
            tenseCategory = "Present"
        ),
        BeVerbPracticeQuestion(
            id = 44,
            type = BeVerbPracticeType.CHANGE_NEGATIVE,
            promptEn = "Make negative: 'I will be at the party tonight.'",
            promptHi = "Negative banayein: 'I will be at the party tonight.'",
            options = listOf(
                "I will not be at the party tonight.",
                "I will be not at the party tonight.",
                "I not will be at the party tonight.",
                "I am not be at the party tonight."
            ),
            correctIndex = 0,
            explanationEn = "The negative of 'will be' is 'will not be'.",
            explanationHi = "'will be' ka negative roop 'will not be' hota hai.",
            tenseCategory = "Future"
        ),
        BeVerbPracticeQuestion(
            id = 45,
            type = BeVerbPracticeType.CHANGE_QUESTION,
            promptEn = "Change to question: 'The doctor is in the clinic.'",
            promptHi = "Question banayein: 'The doctor is in the clinic.'",
            options = listOf(
                "Is the doctor in the clinic?",
                "Does the doctor in the clinic?",
                "Are the doctor in the clinic?",
                "The doctor is in the clinic?"
            ),
            correctIndex = 0,
            explanationEn = "Invert the subject and verb: 'Is the doctor in the clinic?'",
            explanationHi = "'Is' ko shuru me layein: 'Is the doctor in the clinic?'",
            tenseCategory = "Present"
        ),
        BeVerbPracticeQuestion(
            id = 46,
            type = BeVerbPracticeType.CHANGE_QUESTION,
            promptEn = "Change to question: 'They were happy with the results.'",
            promptHi = "Question banayein: 'They were happy with the results.'",
            options = listOf(
                "Were they happy with the results?",
                "Did they were happy with the results?",
                "Are they happy with the results?",
                "Was they happy with the results?"
            ),
            correctIndex = 0,
            explanationEn = "Bring 'Were' to the front: 'Were they happy with the results?'",
            explanationHi = "'Were' ko aage layein: 'Were they happy with the results?'",
            tenseCategory = "Past"
        ),
        BeVerbPracticeQuestion(
            id = 47,
            type = BeVerbPracticeType.SHORT_ANSWER,
            promptEn = "Question: 'Is your phone switched off?' Choose the correct short answer:",
            promptHi = "Prashna: 'Is your phone switched off?' Sahi short answer chunein:",
            options = listOf(
                "Yes, it is.",
                "Yes, he is.",
                "Yes, it was.",
                "Yes, it does."
            ),
            correctIndex = 0,
            explanationEn = "For an object like 'phone', use 'it': 'Yes, it is.'",
            explanationHi = "Vastu (phone) ke liye 'it' lagate hain: 'Yes, it is.'",
            tenseCategory = "Present"
        ),
        BeVerbPracticeQuestion(
            id = 48,
            type = BeVerbPracticeType.SHORT_ANSWER,
            promptEn = "Question: 'Were the students noisy?' Choose the natural short answer:",
            promptHi = "Prashna: 'Were the students noisy?' Sahi short answer chunein:",
            options = listOf(
                "Yes, they were.",
                "Yes, they was.",
                "Yes, they are.",
                "Yes, they did."
            ),
            correctIndex = 0,
            explanationEn = "'Students' is plural in the past, so answer: 'Yes, they were.'",
            explanationHi = "Plural students ke liye past me javab hoga: 'Yes, they were.'",
            tenseCategory = "Past"
        ),
        BeVerbPracticeQuestion(
            id = 49,
            type = BeVerbPracticeType.WH_QUESTION,
            promptEn = "Complete: 'How ___ your exam yesterday?'",
            promptHi = "Poora karein: 'How ___ your exam yesterday?'",
            contextSentence = "Situation: Asking a friend how yesterday's paper went.",
            options = listOf("was", "were", "is", "are"),
            correctIndex = 0,
            explanationEn = "'Your exam' is singular in the past, so use 'was'.",
            explanationHi = "'Your exam' singular hai aur kal ki baat hai, isliye 'was' aayega.",
            tenseCategory = "Past"
        ),
        BeVerbPracticeQuestion(
            id = 50,
            type = BeVerbPracticeType.WH_QUESTION,
            promptEn = "Complete: 'Where ___ the nearest metro station?'",
            promptHi = "Poora karein: 'Where ___ the nearest metro station?'",
            contextSentence = "Situation: Asking for current directions on the street.",
            options = listOf("is", "are", "am", "was"),
            correctIndex = 0,
            explanationEn = "'Nearest metro station' is singular in the present, so use 'is'.",
            explanationHi = "Singular jagah ke baare me poochne ke liye 'is' lagta hai.",
            tenseCategory = "Present"
        ),
        BeVerbPracticeQuestion(
            id = 51,
            type = BeVerbPracticeType.DAILY_COMMUNICATION,
            promptEn = "Someone knocks on the door and asks 'Who is it?' What is the most natural reply?",
            promptHi = "Koi darwaza khatkhatata hai aur poochta hai 'Who is it?' Sabse natural javab kya hai?",
            options = listOf(
                "It is me, Rahul.",
                "I am is Rahul.",
                "It was me, Rahul.",
                "Me am Rahul."
            ),
            correctIndex = 0,
            explanationEn = "'It is me' (or 'It's me, [Name]') is the universal natural spoken response.",
            explanationHi = "Darwaza kholte waqt bolte hain: 'It is me, Rahul.'",
            tenseCategory = "Present"
        ),
        BeVerbPracticeQuestion(
            id = 52,
            type = BeVerbPracticeType.DAILY_COMMUNICATION,
            promptEn = "You want to say 'Mai kal poora din ghar par tha.' Which is correct?",
            promptHi = "'Mai kal poora din ghar par tha' ke liye sahi vakya kaun sa hai?",
            options = listOf(
                "I was at home all day yesterday.",
                "I were at home all day yesterday.",
                "I am at home all day yesterday.",
                "I was be at home all day yesterday."
            ),
            correctIndex = 0,
            explanationEn = "'I was at home all day yesterday' accurately combines subject 'I' with past 'was'.",
            explanationHi = "'I' ke sath beete kal ke liye 'was' lagta hai.",
            tenseCategory = "Past"
        ),
        BeVerbPracticeQuestion(
            id = 53,
            type = BeVerbPracticeType.DAILY_COMMUNICATION,
            promptEn = "You want to tell someone 'Aap kal kahan honge?' Which is correct?",
            promptHi = "'Aap kal kahan honge?' ke liye sahi English sentence chunein:",
            options = listOf(
                "Where will you be tomorrow?",
                "Where will be you tomorrow?",
                "Where you will be tomorrow?",
                "Where are you be tomorrow?"
            ),
            correctIndex = 0,
            explanationEn = "In future WH questions: WH-Word + will + subject + be: 'Where will you be tomorrow?'",
            explanationHi = "Future WH question ka structure: Where + will + you + be tomorrow?",
            tenseCategory = "Future"
        ),
        BeVerbPracticeQuestion(
            id = 54,
            type = BeVerbPracticeType.DAILY_COMMUNICATION,
            promptEn = "How do you ask 'Kya aap kal meeting me the?'",
            promptHi = "'Kya aap kal meeting me the?' kaise poochenge?",
            options = listOf(
                "Were you at the meeting yesterday?",
                "Was you at the meeting yesterday?",
                "Did you at the meeting yesterday?",
                "Are you at the meeting yesterday?"
            ),
            correctIndex = 0,
            explanationEn = "With 'you' in past tense, always use 'Were': 'Were you at the meeting yesterday?'",
            explanationHi = "'you' ke sath past question me 'Were' aage aayega.",
            tenseCategory = "Past"
        ),
        BeVerbPracticeQuestion(
            id = 55,
            type = BeVerbPracticeType.FILL_BLANK,
            promptEn = "Complete: 'The price of these apples ___ very high.'",
            promptHi = "Vakya poora karein: 'The price of these apples ___ very high.'",
            contextSentence = "Note: The subject is 'The price' (singular), not 'apples'.",
            options = listOf("is", "are", "am", "were"),
            correctIndex = 0,
            explanationEn = "The head noun of the subject is 'The price' (singular), so the verb is 'is'.",
            explanationHi = "Mukhya subject 'The price' (keemat) hai jo ekvachan hai, isliye 'is' lagega.",
            tenseCategory = "Present"
        ),
        BeVerbPracticeQuestion(
            id = 56,
            type = BeVerbPracticeType.DAILY_COMMUNICATION,
            promptEn = "Someone asks: 'Will the shop be open on Sunday?' What is the correct positive answer?",
            promptHi = "Sawal: 'Will the shop be open on Sunday?' Sahi affirmative answer chunein:",
            options = listOf(
                "Yes, it will be open.",
                "Yes, it is be open.",
                "Yes, it will open be.",
                "Yes, it was open."
            ),
            correctIndex = 0,
            explanationEn = "'Yes, it will be open' correctly uses future 'will be'.",
            explanationHi = "Future ke liye 'Yes, it will be open' sahi javab hai.",
            tenseCategory = "Future"
        )
    )

    /**
     * Returns a randomized set of 10 questions mixing Present, Past, and Future.
     */
    fun getRandomPracticeSet(count: Int = 10): List<BeVerbPracticeQuestion> {
        return masterQuestionBank.shuffled().take(count)
    }
}
