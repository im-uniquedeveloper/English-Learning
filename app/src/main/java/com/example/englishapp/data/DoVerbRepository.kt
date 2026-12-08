package com.example.englishapp.data

enum class DoVerbPracticeType(val labelEn: String, val labelHi: String) {
    FILL_BLANK("Fill in the Blank", "khalee jagah bhren"),
    SENTENCE_TRANSFORMATION("Sentence Transformation", "vaky roopantaran"),
    SHORT_ANSWER("Short Answer", "sankshipt uttar"),
    WH_QUESTION("WH Question", "WH prashn"),
    VERB_CORRECTION("Choose Correct Verb", "sahi kriya roop chunen"),
    DAILY_COMMUNICATION("Daily Conversation", "dainik batcheet")
}

data class DoVerbPracticeQuestion(
    val id: Int,
    val type: DoVerbPracticeType,
    val promptEn: String,
    val promptHi: String,
    val contextSentence: String? = null,
    val options: List<String>,
    val correctIndex: Int,
    val explanationEn: String,
    val explanationHi: String,
    val tenseCategory: String // "Present", "Past", "Future", "Mixed"
)

data class DoVerbExampleItem(
    val english: String,
    val hindi: String,
    val category: String, // "Present (Do/Does)", "Past (Did)", "Future (Will do)"
    val highlightWord: String
)

data class DoVerbDialogueItem(
    val question: String,
    val answer: String,
    val questionHi: String,
    val answerHi: String,
    val tenseCategory: String
)

data class DoVerbStructureRule(
    val typeName: String,
    val formula: String,
    val formulaHi: String,
    val exampleEn: String,
    val exampleHi: String
)

data class DoVerbTenseNotes(
    val tenseTitle: String,
    val verbsList: String,
    val definitionEn: String,
    val definitionHi: String,
    val goldenRuleEn: String,
    val goldenRuleHi: String,
    val chartRows: List<Pair<String, String>>,
    val structures: List<DoVerbStructureRule>
)

object DoVerbRepository {

    // -------------------------------------------------------------
    // PART A: NOTES DATA
    // -------------------------------------------------------------

    val presentNotes = DoVerbTenseNotes(
        tenseTitle = "Present (Do / Does)",
        verbsList = "do, does",
        definitionEn = "'Do' and 'Does' are used in the present tense for daily habits, general facts, and routines. They act as helping verbs for negative sentences and questions, or as main verbs meaning to perform an action.",
        definitionHi = "Present tense me 'Do' aur 'Does' ka upayog aam aadat (routine), rojana ke kaamon aur sachchi baaton ke liye hota hai. Yeh Negative aur Question vaakyoon me Helping Verb bante hain, ya mukhy kriya (main action) ke roop me kaam karte hain.",
        goldenRuleEn = "Golden Rule: When 'does' is used in negative or questions, the main verb stays in base form (V1). Never add -s or -es to the main verb after does/doesn't! (e.g. 'He does not know', NOT 'He does not knows').",
        goldenRuleHi = "Golden Rule: Jab negative ya question me 'does' ya 'doesn't' lagta hai, toh aage aane wali main verb hamesha 1st form (V1) me rehti hai. Kriya me dubara -s ya -es mat lagayein! ('He does not know', na ki 'knows').",
        chartRows = listOf(
            "I" to "do  (e.g., I do my best / I don't know)",
            "You" to "do  (e.g., Do you understand?)",
            "We" to "do  (e.g., We don't live here)",
            "They" to "do  (e.g., They do not agree)",
            "Plural Nouns (e.g., Friends, Boys)" to "do  (e.g., My friends do not eat meat)",
            "He" to "does  (e.g., He does his job / He doesn't go)",
            "She" to "does  (e.g., She doesn't speak French)",
            "It" to "does  (e.g., Does it work properly?)",
            "Singular Noun (e.g., Rahul, The bus)" to "does  (e.g., Rahul does not drive)"
        ),
        structures = listOf(
            DoVerbStructureRule(
                typeName = "Affirmative (+)",
                formula = "Subject + do/does + work/Complement  (OR Subject + V1/V1+s/es)",
                formulaHi = "Karta + do/does + anya shabd  (ya Karta + V1/V1+s)",
                exampleEn = "I do yoga every morning. / He does his homework.",
                exampleHi = "Mai roz subah yoga karta hoon. / Woh apna homework karta hai."
            ),
            DoVerbStructureRule(
                typeName = "Negative (-)",
                formula = "Subject + do not / does not (don't / doesn't) + V1 (base verb)",
                formulaHi = "Karta + don't / doesn't + V1 (base verb) + anya shabd",
                exampleEn = "I don't drink coffee. / She doesn't eat sweets.",
                exampleHi = "Mai coffee nahi peeta. / Woh meetha nahi khati."
            ),
            DoVerbStructureRule(
                typeName = "Interrogative (?)",
                formula = "Do / Does + Subject + V1 (base verb) + Complement?",
                formulaHi = "Do / Does + Karta + V1 (base verb) + anya shabd?",
                exampleEn = "Do you speak English? / Does he live in Mumbai?",
                exampleHi = "Kya aap English bolte hain? / Kya woh Mumbai me rehta hai?"
            ),
            DoVerbStructureRule(
                typeName = "WH Question (WH +?)",
                formula = "WH Word + do / does + Subject + V1 (base verb)?",
                formulaHi = "WH Shabd + do / does + Karta + V1 (base verb)?",
                exampleEn = "Where do you work? / What does she do?",
                exampleHi = "Aap kahan kaam karte hain? / Woh kya karti hai?"
            )
        )
    )

    val pastNotes = DoVerbTenseNotes(
        tenseTitle = "Past (Did)",
        verbsList = "did",
        definitionEn = "'Did' is the past form of 'do' and 'does'. It applies to ALL subjects (singular and plural) for past events, asking about completed actions, or making past negative statements.",
        definitionHi = "'Did' do aur does ka bhootkaal (past form) hai. Yeh sabhi subjects (I, you, he, she, they, singular, plural) ke saath lagta hai. Beete hue kal ke kaamon ko poochhne ya mana karne ke liye iska prayog hota hai.",
        goldenRuleEn = "Golden Rule: Whenever 'did' or 'didn't' appears in a sentence, the main verb MUST be in base form (V1), NEVER in past form (V2)! (e.g. 'Did you call him?', NOT 'Did you called him?').",
        goldenRuleHi = "Golden Rule: Sentence me jab bhi 'did' ya 'didn't' aa jaye, toh main kriya hamesha pehle roop (V1) me aati hai, V2 me nahi! ('Did you go?', na ki 'Did you went?').",
        chartRows = listOf(
            "I" to "did  (e.g., I did my homework / I didn't see you)",
            "You" to "did  (e.g., Did you finish on time?)",
            "We" to "did  (e.g., We didn't expect this)",
            "They" to "did  (e.g., What did they say?)",
            "He" to "did  (e.g., He didn't come yesterday)",
            "She" to "did  (e.g., She did her best)",
            "It" to "did  (e.g., Did it rain last night?)",
            "Singular & Plural Nouns" to "did  (e.g., Rahul didn't know / The boys did well)"
        ),
        structures = listOf(
            DoVerbStructureRule(
                typeName = "Affirmative (+)",
                formula = "Subject + did + noun/object  (OR Subject + V2 past verb)",
                formulaHi = "Karta + did + anya shabd  (ya Karta + V2 past verb)",
                exampleEn = "I did my chores in the morning.",
                exampleHi = "Maine subah apne ghar ke kaam kiye."
            ),
            DoVerbStructureRule(
                typeName = "Negative (-)",
                formula = "Subject + did not (didn't) + V1 (base verb) + Complement",
                formulaHi = "Karta + didn't + V1 (base verb) + anya shabd",
                exampleEn = "I didn't receive your message. / He didn't come to office.",
                exampleHi = "Mujhe aapka message nahi mila. / Woh office nahi aaya."
            ),
            DoVerbStructureRule(
                typeName = "Interrogative (?)",
                formula = "Did + Subject + V1 (base verb) + Complement?",
                formulaHi = "Did + Karta + V1 (base verb) + anya shabd?",
                exampleEn = "Did you lock the door? / Did she call you?",
                exampleHi = "Kya aapne darwaza lock kiya tha? / Kya usne aapko call kiya tha?"
            ),
            DoVerbStructureRule(
                typeName = "WH Question (WH +?)",
                formula = "WH Word + did + Subject + V1 (base verb)?",
                formulaHi = "WH Shabd + did + Karta + V1 (base verb)?",
                exampleEn = "When did you arrive? / Why didn't you tell me?",
                exampleHi = "Aap kab pahuche? / Aapne mujhe kyon nahi bataya?"
            )
        )
    )

    val futureNotes = DoVerbTenseNotes(
        tenseTitle = "Future (Will do)",
        verbsList = "will do",
        definitionEn = "'Will do' refers to actions you promise, decide, or plan to carry out in the future. 'Will' combines with base verb 'do' for all subjects without any variation.",
        definitionHi = "'Will do' ka prayog bhavishya (future) me kisi kaam ko karne, faisla lene ya vaada karne ke liye hota hai. Sabhi subjects ke saath 'will do' hi rehta hai.",
        goldenRuleEn = "Golden Rule: 'Will' is a modal auxiliary, so it is always followed by the bare base form 'do'. In negative, say 'will not do' or 'won't do'.",
        goldenRuleHi = "Golden Rule: 'Will' ke baad hamesha base form 'do' lagta hai. Negative me 'will not do' ya sankshipt me 'won't do' kehte hain.",
        chartRows = listOf(
            "I" to "will do  (e.g., I will do it right away)",
            "You" to "will do  (e.g., Will you do this for me?)",
            "We" to "will do  (e.g., We will do our part)",
            "They" to "will do  (e.g., They won't do anything reckless)",
            "He / She / It" to "will do  (e.g., She will do her internship next month)",
            "All Nouns" to "will do  (e.g., The team will do their best)"
        ),
        structures = listOf(
            DoVerbStructureRule(
                typeName = "Affirmative (+)",
                formula = "Subject + will do + Complement",
                formulaHi = "Karta + will do + anya shabd",
                exampleEn = "I will do my project tomorrow.",
                exampleHi = "Mai kal apna project karunga."
            ),
            DoVerbStructureRule(
                typeName = "Negative (-)",
                formula = "Subject + will not do (won't do) + Complement",
                formulaHi = "Karta + won't do + anya shabd",
                exampleEn = "I won't do this again.",
                exampleHi = "Mai yeh dobara nahi karunga."
            ),
            DoVerbStructureRule(
                typeName = "Interrogative (?)",
                formula = "Will + Subject + do + Complement?",
                formulaHi = "Will + Karta + do + anya shabd?",
                exampleEn = "Will you do me a favor?",
                exampleHi = "Kya aap mere liye ek kaam karenge?"
            ),
            DoVerbStructureRule(
                typeName = "WH Question (WH +?)",
                formula = "What / How + will + Subject + do?",
                formulaHi = "WH Shabd + will + Karta + do?",
                exampleEn = "What will you do next weekend?",
                exampleHi = "Aap agle weekend par kya karenge?"
            )
        )
    )

    // -------------------------------------------------------------
    // PART B: REAL-LIFE EXAMPLES & DIALOGUES
    // -------------------------------------------------------------

    val presentExamples = listOf(
        DoVerbExampleItem(
            english = "I don't drink tea in the evening.",
            hindi = "Mai shaam ko chai nahi peeta hoon.",
            category = "Present (Do/Does)",
            highlightWord = "don't drink"
        ),
        DoVerbExampleItem(
            english = "Do you have two minutes to talk?",
            hindi = "Kya aapke paas baat karne ke liye do minute hain?",
            category = "Present (Do/Does)",
            highlightWord = "Do you have"
        ),
        DoVerbExampleItem(
            english = "She doesn't eat spicy food.",
            hindi = "Woh teekha khana nahi khati hai.",
            category = "Present (Do/Does)",
            highlightWord = "doesn't eat"
        ),
        DoVerbExampleItem(
            english = "Does he commute by metro every day?",
            hindi = "Kya woh roz metro se aana-jaana karta hai?",
            category = "Present (Do/Does)",
            highlightWord = "Does he commute"
        ),
        DoVerbExampleItem(
            english = "We do our groceries on Sunday.",
            hindi = "Hum ravivar ko ration ki khareedari karte hain.",
            category = "Present (Do/Does)",
            highlightWord = "do our groceries"
        ),
        DoVerbExampleItem(
            english = "Where do you live in this city?",
            hindi = "Aap is shahar me kahan rehte hain?",
            category = "Present (Do/Does)",
            highlightWord = "Where do you live"
        ),
        DoVerbExampleItem(
            english = "He does his work with great care.",
            hindi = "Woh apna kaam bahut dhyan se karta hai.",
            category = "Present (Do/Does)",
            highlightWord = "does his work"
        ),
        DoVerbExampleItem(
            english = "They don't know the exact address.",
            hindi = "Unhe sahi pata nahi maloom hai.",
            category = "Present (Do/Does)",
            highlightWord = "don't know"
        )
    )

    val pastExamples = listOf(
        DoVerbExampleItem(
            english = "I didn't receive your email this morning.",
            hindi = "Mujhe aaj subah aapka email nahi mila.",
            category = "Past (Did)",
            highlightWord = "didn't receive"
        ),
        DoVerbExampleItem(
            english = "Did you lock the main gate?",
            hindi = "Kya aapne main gate lock kiya tha?",
            category = "Past (Did)",
            highlightWord = "Did you lock"
        ),
        DoVerbExampleItem(
            english = "She did her presentation very confidently.",
            hindi = "Usne apna presentation bahut aatmavishwas ke saath diya.",
            category = "Past (Did)",
            highlightWord = "did her presentation"
        ),
        DoVerbExampleItem(
            english = "He didn't wake up on time yesterday.",
            hindi = "Kal woh samay par nahi jaga tha.",
            category = "Past (Did)",
            highlightWord = "didn't wake up"
        ),
        DoVerbExampleItem(
            english = "What did the doctor say?",
            hindi = "Doctor ne kya kaha tha?",
            category = "Past (Did)",
            highlightWord = "What did the doctor say"
        ),
        DoVerbExampleItem(
            english = "Why did you leave the meeting early?",
            hindi = "Aapne meeting jaldi kyon chhod di thi?",
            category = "Past (Did)",
            highlightWord = "Why did you leave"
        ),
        DoVerbExampleItem(
            english = "We didn't notice the sudden weather change.",
            hindi = "Humne mausam ka achanak badlav notice nahi kiya tha.",
            category = "Past (Did)",
            highlightWord = "didn't notice"
        ),
        DoVerbExampleItem(
            english = "Did they reach home safely?",
            hindi = "Kya woh ghar surakshit pahunch gaye the?",
            category = "Past (Did)",
            highlightWord = "Did they reach"
        )
    )

    val futureExamples = listOf(
        DoVerbExampleItem(
            english = "I will do my laundry this evening.",
            hindi = "Mai aaj shaam kapde dhoonga.",
            category = "Future (Will do)",
            highlightWord = "will do my laundry"
        ),
        DoVerbExampleItem(
            english = "Will you do me a small favor?",
            hindi = "Kya aap mere liye ek chhota sa kaam karenge?",
            category = "Future (Will do)",
            highlightWord = "Will you do"
        ),
        DoVerbExampleItem(
            english = "She won't do anything without asking her parents.",
            hindi = "Woh apne parents se pooche bina kuch nahi karegi.",
            category = "Future (Will do)",
            highlightWord = "won't do anything"
        ),
        DoVerbExampleItem(
            english = "We will do our best in the final exam.",
            hindi = "Hum final exam me apna sarvashreshth pradarshan karenge.",
            category = "Future (Will do)",
            highlightWord = "will do our best"
        ),
        DoVerbExampleItem(
            english = "What will you do after graduation?",
            hindi = "Aap graduation ke baad kya karenge?",
            category = "Future (Will do)",
            highlightWord = "What will you do"
        ),
        DoVerbExampleItem(
            english = "I will do the dishes after dinner.",
            hindi = "Mai dinner ke baad bartan saaf kar dunga.",
            category = "Future (Will do)",
            highlightWord = "will do the dishes"
        )
    )

    val dailyDialogues = listOf(
        DoVerbDialogueItem(
            question = "Do you drink milk before sleeping?",
            answer = "No, I don't. I prefer warm water.",
            questionHi = "Kya aap sone se pehle doodh peete hain?",
            answerHi = "Nahi, mai nahi peeta. Mujhe gunguna paani pasand hai.",
            tenseCategory = "Present"
        ),
        DoVerbDialogueItem(
            question = "Does Rahul speak fluent English?",
            answer = "Yes, he does. He speaks very clearly.",
            questionHi = "Kya Rahul achhi English bolta hai?",
            answerHi = "Haan, bolta hai. Woh bahut saaf bolta hai.",
            tenseCategory = "Present"
        ),
        DoVerbDialogueItem(
            question = "Did you call the plumber yesterday?",
            answer = "Yes, I did. He will come this afternoon.",
            questionHi = "Kya kal aapne plumber ko call kiya tha?",
            answerHi = "Haan, kiya tha. Woh aaj dopahar aayega.",
            tenseCategory = "Past"
        ),
        DoVerbDialogueItem(
            question = "Where did you buy this jacket from?",
            answer = "I bought it from a local market nearby.",
            questionHi = "Aapne yeh jacket kahan se khareedi thi?",
            answerHi = "Maine yeh paas ke local market se khareedi thi.",
            tenseCategory = "Past"
        ),
        DoVerbDialogueItem(
            question = "Why didn't you attend the online class?",
            answer = "I didn't attend because my internet connection was down.",
            questionHi = "Aapne online class kyon attend nahi ki thi?",
            answerHi = "Mera internet band tha, isliye maine attend nahi ki thi.",
            tenseCategory = "Past"
        ),
        DoVerbDialogueItem(
            question = "Will you do this urgent task today?",
            answer = "Yes, I will do it before 5 PM.",
            questionHi = "Kya aap yeh zaroori kaam aaj kar lenge?",
            answerHi = "Haan, mai ise shaam 5 baje se pehle kar dunga.",
            tenseCategory = "Future"
        ),
        DoVerbDialogueItem(
            question = "What will you do if it rains tomorrow?",
            answer = "I will stay at home and read a book.",
            questionHi = "Agar kal baarish hui toh aap kya karenge?",
            answerHi = "Mai ghar par hi rahunga aur kitaab padhunga.",
            tenseCategory = "Future"
        ),
        DoVerbDialogueItem(
            question = "Do you need any help with your bags?",
            answer = "No, thank you. I can manage them easily.",
            questionHi = "Kya aapko bag uthane me madad chahiye?",
            answerHi = "Nahi, shukriya. Mai aasaani se sambhaal lunga.",
            tenseCategory = "Present"
        )
    )

    // -------------------------------------------------------------
    // PART C: COMPREHENSIVE PRACTICE QUESTION BANK (56 Questions)
    // -------------------------------------------------------------

    val questionBank: List<DoVerbPracticeQuestion> = listOf(
        // --- Present: Do / Does (Questions 1 to 20) ---
        DoVerbPracticeQuestion(
            id = 1,
            type = DoVerbPracticeType.FILL_BLANK,
            promptEn = "Complete the question: \"______ you like spicy Indian food?\"",
            promptHi = "Khali jagah bharein: \"______ you like spicy Indian food?\"",
            options = listOf("Do", "Does", "Did", "Doing"),
            correctIndex = 0,
            explanationEn = "With the subject 'you' in present tense, we use 'Do' to form questions.",
            explanationHi = "Present tense me subject 'you' ke saath prashna banane ke liye 'Do' ka upayog hota hai.",
            tenseCategory = "Present"
        ),
        DoVerbPracticeQuestion(
            id = 2,
            type = DoVerbPracticeType.FILL_BLANK,
            promptEn = "Choose the correct helping verb: \"She ______ not know the answer.\"",
            promptHi = "Sahi helping verb chunein: \"She ______ not know the answer.\"",
            options = listOf("does", "do", "did", "is"),
            correctIndex = 0,
            explanationEn = "With third-person singular subjects ('she', 'he', 'it'), we use 'does not' in present tense.",
            explanationHi = "Singular subject 'she' ke saath present tense ke negative vakya me 'does not' lagta hai.",
            tenseCategory = "Present"
        ),
        DoVerbPracticeQuestion(
            id = 3,
            type = DoVerbPracticeType.VERB_CORRECTION,
            promptEn = "Which sentence correctly applies the 'does' base verb rule?",
            promptHi = "Kaun sa vakya 'does' ke niyam ka sahi palan karta hai?",
            options = listOf(
                "He does not plays cricket.",
                "He does not play cricket.",
                "He do not plays cricket.",
                "He does not played cricket."
            ),
            correctIndex = 1,
            explanationEn = "After 'does' or 'doesn't', the main verb must always be in base form without -s or -es ('play', not 'plays').",
            explanationHi = "'Does not' ke baad kriya ka base form (V1) lagta hai, usme dobara -s ya -es nahi lagate.",
            tenseCategory = "Present"
        ),
        DoVerbPracticeQuestion(
            id = 4,
            type = DoVerbPracticeType.SHORT_ANSWER,
            promptEn = "Reply correctly: \"Do you live near the metro station?\"",
            promptHi = "Sahi short answer chunein: \"Do you live near the metro station?\"",
            options = listOf(
                "Yes, I do.",
                "Yes, I does.",
                "Yes, I am live.",
                "Yes, I did."
            ),
            correctIndex = 0,
            explanationEn = "For a question starting with 'Do you...?', the affirmative short answer is 'Yes, I do.'",
            explanationHi = "'Do you...?' se shuru hone wale sawal ka sankshipt sakaratmak uttar 'Yes, I do.' hota hai.",
            tenseCategory = "Present"
        ),
        DoVerbPracticeQuestion(
            id = 5,
            type = DoVerbPracticeType.SHORT_ANSWER,
            promptEn = "Reply correctly in negative: \"Does your brother drive a car?\"",
            promptHi = "Nakarathmak short answer chunein: \"Does your brother drive a car?\"",
            options = listOf(
                "No, he doesn't.",
                "No, he don't.",
                "No, he isn't.",
                "No, he didn't."
            ),
            correctIndex = 0,
            explanationEn = "For singular third-person 'your brother' (he), the negative short answer is 'No, he doesn't.'",
            explanationHi = "'Your brother' (he) ke liye present negative short answer 'No, he doesn't.' hota hai.",
            tenseCategory = "Present"
        ),
        DoVerbPracticeQuestion(
            id = 6,
            type = DoVerbPracticeType.WH_QUESTION,
            promptEn = "Form a correct WH question: \"Where ______ they spend their summer vacations?\"",
            promptHi = "Sahi WH question banayein: \"Where ______ they spend their summer vacations?\"",
            options = listOf("do", "does", "did", "are"),
            correctIndex = 0,
            explanationEn = "With the plural subject 'they' in the present tense, the helping verb is 'do'.",
            explanationHi = "Plural subject 'they' ke saath present tense me helping verb 'do' lagti hai.",
            tenseCategory = "Present"
        ),
        DoVerbPracticeQuestion(
            id = 7,
            type = DoVerbPracticeType.WH_QUESTION,
            promptEn = "Choose the correct sentence: \"What time ______ the bus leave?\"",
            promptHi = "Khali jagah bharein: \"What time ______ the bus leave?\"",
            options = listOf("does", "do", "did", "is"),
            correctIndex = 0,
            explanationEn = "'The bus' is a singular noun (it), so it takes 'does' in present questions.",
            explanationHi = "'The bus' ek vachan (singular) subject hai, isliye iske saath 'does' aayega.",
            tenseCategory = "Present"
        ),
        DoVerbPracticeQuestion(
            id = 8,
            type = DoVerbPracticeType.SENTENCE_TRANSFORMATION,
            promptEn = "Change into negative: \"Rohan eats fast food every weekend.\"",
            promptHi = "Negative me badlein: \"Rohan eats fast food every weekend.\"",
            options = listOf(
                "Rohan does not eat fast food every weekend.",
                "Rohan do not eat fast food every weekend.",
                "Rohan does not eats fast food every weekend.",
                "Rohan not eat fast food every weekend."
            ),
            correctIndex = 0,
            explanationEn = "Rohan (singular) takes 'does not', and the main verb becomes base 'eat' (without 's').",
            explanationHi = "Rohan singular hai, isliye 'does not' aayega aur kriya 'eats' se badal kar 'eat' ban jayegi.",
            tenseCategory = "Present"
        ),
        DoVerbPracticeQuestion(
            id = 9,
            type = DoVerbPracticeType.SENTENCE_TRANSFORMATION,
            promptEn = "Change into negative: \"We understand this topic well.\"",
            promptHi = "Negative me badlein: \"We understand this topic well.\"",
            options = listOf(
                "We don't understand this topic well.",
                "We doesn't understand this topic well.",
                "We not understand this topic well.",
                "We didn't understood this topic well."
            ),
            correctIndex = 0,
            explanationEn = "With subject 'we', the present negative contraction is 'don't' (do not).",
            explanationHi = "'We' ke saath present tense me 'don't' (do not) lagta hai.",
            tenseCategory = "Present"
        ),
        DoVerbPracticeQuestion(
            id = 10,
            type = DoVerbPracticeType.FILL_BLANK,
            promptEn = "\"I ______ my exercises every morning before breakfast.\"",
            promptHi = "Khali jagah bharein: \"I ______ my exercises every morning before breakfast.\"",
            options = listOf("do", "does", "did", "doing"),
            correctIndex = 0,
            explanationEn = "Here 'do' is the main verb meaning to perform an action with subject 'I'.",
            explanationHi = "Yahan 'do' mukhy kriya ke roop me prayog ho raha hai, 'I' ke saath 'do' aayega.",
            tenseCategory = "Present"
        ),
        DoVerbPracticeQuestion(
            id = 11,
            type = DoVerbPracticeType.FILL_BLANK,
            promptEn = "\"My mother ______ all the household budgeting herself.\"",
            promptHi = "Khali jagah bharein: \"My mother ______ all the household budgeting herself.\"",
            options = listOf("does", "do", "doing", "did"),
            correctIndex = 0,
            explanationEn = "'My mother' is singular (she), so as a main verb we use 'does'.",
            explanationHi = "'My mother' singular subject hai, isliye main verb 'does' aayega.",
            tenseCategory = "Present"
        ),
        DoVerbPracticeQuestion(
            id = 12,
            type = DoVerbPracticeType.FILL_BLANK,
            promptEn = "\"______ it matter if we arrive 10 minutes late?\"",
            promptHi = "Khali jagah bharein: \"______ it matter if we arrive 10 minutes late?\"",
            options = listOf("Does", "Do", "Is", "Did"),
            correctIndex = 0,
            explanationEn = "With the impersonal subject 'it', we use 'Does' to ask present questions.",
            explanationHi = "Subject 'it' ke saath question banane ke liye 'Does' ka upayog hota hai.",
            tenseCategory = "Present"
        ),
        DoVerbPracticeQuestion(
            id = 13,
            type = DoVerbPracticeType.DAILY_COMMUNICATION,
            promptEn = "What is the natural English question to ask someone about their profession?",
            promptHi = "Kisi se unka kaam/pesha poochhne ke liye sabse natural sawal kaun sa hai?",
            options = listOf(
                "What do you do?",
                "What are you doing?",
                "What does you do?",
                "What did you do?"
            ),
            correctIndex = 0,
            explanationEn = "'What do you do?' is the standard conversational idiom meaning 'What is your job / profession?'.",
            explanationHi = "'What do you do?' ka arth hota hai 'Aap kya kaam karte hain?'. Yeh rozmarra ki batcheet me sabse aam hai.",
            tenseCategory = "Present"
        ),
        DoVerbPracticeQuestion(
            id = 14,
            type = DoVerbPracticeType.DAILY_COMMUNICATION,
            promptEn = "Friend asks: \"Do you want tea or coffee?\" How to decline both politely?",
            promptHi = "Dost ne poochha: \"Do you want tea or coffee?\" Dono ko mana karne ke liye kya bolein?",
            options = listOf(
                "I don't want either, thank you.",
                "I doesn't want either.",
                "I not want both.",
                "I did not want."
            ),
            correctIndex = 0,
            explanationEn = "With 'I', we use 'don't want'. 'Neither/either' politely expresses declining both.",
            explanationHi = "'I' ke saath 'don't want' lagta hai. Polite mana karne ke liye 'I don't want either, thank you' sahi hai.",
            tenseCategory = "Present"
        ),
        DoVerbPracticeQuestion(
            id = 15,
            type = DoVerbPracticeType.FILL_BLANK,
            promptEn = "\"Why ______ you always forget to charge your phone?\"",
            promptHi = "Khali jagah bharein: \"Why ______ you always forget to charge your phone?\"",
            options = listOf("do", "does", "did", "are"),
            correctIndex = 0,
            explanationEn = "The subject is 'you', so in present habitual questions we use 'do'.",
            explanationHi = "Subject 'you' hai, isliye present habitual sawal me 'do' aayega.",
            tenseCategory = "Present"
        ),
        DoVerbPracticeQuestion(
            id = 16,
            type = DoVerbPracticeType.VERB_CORRECTION,
            promptEn = "Select the grammatically correct question:",
            promptHi = "Sahi vyakaran wala question chunein:",
            options = listOf(
                "Does she knows your phone number?",
                "Does she know your phone number?",
                "Do she know your phone number?",
                "Is she knows your phone number?"
            ),
            correctIndex = 1,
            explanationEn = "After 'Does she', use the base verb 'know', not 'knows'.",
            explanationHi = "'Does she' ke baad base verb 'know' aati hai, 'knows' nahi.",
            tenseCategory = "Present"
        ),
        DoVerbPracticeQuestion(
            id = 17,
            type = DoVerbPracticeType.FILL_BLANK,
            promptEn = "\"These laptops ______ not support fast charging.\"",
            promptHi = "Khali jagah bharein: \"These laptops ______ not support fast charging.\"",
            options = listOf("do", "does", "did", "is"),
            correctIndex = 0,
            explanationEn = "'These laptops' is plural, so we use 'do not' in the present tense.",
            explanationHi = "'These laptops' bahuvachan (plural) hai, isliye 'do not' aayega.",
            tenseCategory = "Present"
        ),
        DoVerbPracticeQuestion(
            id = 18,
            type = DoVerbPracticeType.SENTENCE_TRANSFORMATION,
            promptEn = "Change into a question: \"You have a spare pen.\"",
            promptHi = "Prashna me badlein: \"You have a spare pen.\"",
            options = listOf(
                "Do you have a spare pen?",
                "Does you have a spare pen?",
                "Are you have a spare pen?",
                "Did you had a spare pen?"
            ),
            correctIndex = 0,
            explanationEn = "For subject 'you' with verb 'have', the question begins with 'Do you have...?'",
            explanationHi = "'You' ke saath simple present question 'Do you have...?' se banega.",
            tenseCategory = "Present"
        ),
        DoVerbPracticeQuestion(
            id = 19,
            type = DoVerbPracticeType.FILL_BLANK,
            promptEn = "\"How often ______ your train arrive late?\"",
            promptHi = "Khali jagah bharein: \"How often ______ your train arrive late?\"",
            options = listOf("does", "do", "did", "is"),
            correctIndex = 0,
            explanationEn = "'Your train' is singular (it), so we use 'does'.",
            explanationHi = "'Your train' ek vachan (it) hai, isliye 'does' aayega.",
            tenseCategory = "Present"
        ),
        DoVerbPracticeQuestion(
            id = 20,
            type = DoVerbPracticeType.SHORT_ANSWER,
            promptEn = "\"Do they agree with our proposal?\" Choose negative reply:",
            promptHi = "\"Do they agree with our proposal?\" Ka nakaratmak uttar chunein:",
            options = listOf(
                "No, they don't.",
                "No, they doesn't.",
                "No, they aren't.",
                "No, they didn't."
            ),
            correctIndex = 0,
            explanationEn = "For 'they' in the present tense, the negative short answer is 'No, they don't.'",
            explanationHi = "'They' ke saath present negative answer 'No, they don't.' hota hai.",
            tenseCategory = "Present"
        ),

        // --- Past: Did (Questions 21 to 38) ---
        DoVerbPracticeQuestion(
            id = 21,
            type = DoVerbPracticeType.FILL_BLANK,
            promptEn = "\"______ you receive the OTP on your mobile yesterday?\"",
            promptHi = "Khali jagah bharein: \"______ you receive the OTP on your mobile yesterday?\"",
            options = listOf("Did", "Do", "Does", "Were"),
            correctIndex = 0,
            explanationEn = "For past completed events marked by 'yesterday', we ask questions using 'Did'.",
            explanationHi = "Beete hue kal ('yesterday') ke prashna ke liye helping verb 'Did' lagti hai.",
            tenseCategory = "Past"
        ),
        DoVerbPracticeQuestion(
            id = 22,
            type = DoVerbPracticeType.VERB_CORRECTION,
            promptEn = "Identify the grammatically correct past question:",
            promptHi = "Vyakaran ki drishti se sahi past question pehchanein:",
            options = listOf(
                "Did you went to the market?",
                "Did you go to the market?",
                "Did you goes to the market?",
                "Do you went to the market?"
            ),
            correctIndex = 1,
            explanationEn = "Golden rule: After 'did', the main verb must always be in base form V1 ('go', never 'went').",
            explanationHi = "Golden rule: 'Did' ke baad aane wali main kriya hamesha 1st form (V1) me hoti hai ('go', na ki 'went').",
            tenseCategory = "Past"
        ),
        DoVerbPracticeQuestion(
            id = 23,
            type = DoVerbPracticeType.FILL_BLANK,
            promptEn = "\"I ______ not sleep well last night because of the noise.\"",
            promptHi = "Khali jagah bharein: \"I ______ not sleep well last night because of the noise.\"",
            options = listOf("did", "do", "does", "was"),
            correctIndex = 0,
            explanationEn = "For past negative statements ('last night'), we use 'did not' (didn't) with base verb 'sleep'.",
            explanationHi = "Peechli raat ('last night') ki baat hai, isliye negative me 'did not' aayega.",
            tenseCategory = "Past"
        ),
        DoVerbPracticeQuestion(
            id = 24,
            type = DoVerbPracticeType.SHORT_ANSWER,
            promptEn = "Reply to: \"Did she submit the assignment on time?\"",
            promptHi = "Sahi uttar chunein: \"Did she submit the assignment on time?\"",
            options = listOf(
                "Yes, she did.",
                "Yes, she does.",
                "Yes, she was.",
                "Yes, she do."
            ),
            correctIndex = 0,
            explanationEn = "A question starting with 'Did she...?' requires 'Yes, she did.' in the affirmative.",
            explanationHi = "'Did she...?' ka sankshipt uttar 'Yes, she did.' hota hai.",
            tenseCategory = "Past"
        ),
        DoVerbPracticeQuestion(
            id = 25,
            type = DoVerbPracticeType.SHORT_ANSWER,
            promptEn = "Reply to: \"Did you lock the main door before leaving?\"",
            promptHi = "Nakaratmak uttar chunein: \"Did you lock the main door before leaving?\"",
            options = listOf(
                "No, I didn't.",
                "No, I don't.",
                "No, I wasn't.",
                "No, I haven't."
            ),
            correctIndex = 0,
            explanationEn = "The question uses 'Did you', so the negative short answer is 'No, I didn't.'",
            explanationHi = "Sawal 'Did you' se hai, isliye negative answer 'No, I didn't.' hoga.",
            tenseCategory = "Past"
        ),
        DoVerbPracticeQuestion(
            id = 26,
            type = DoVerbPracticeType.WH_QUESTION,
            promptEn = "\"Where ______ you buy this stylish jacket from?\"",
            promptHi = "Khali jagah bharein: \"Where ______ you buy this stylish jacket from?\"",
            options = listOf("did", "do", "does", "were"),
            correctIndex = 0,
            explanationEn = "Asking about a past purchase requires 'did' followed by base verb 'buy'.",
            explanationHi = "Pehle khareedi hui cheez ke baare me poochhne ke liye 'did' aayega.",
            tenseCategory = "Past"
        ),
        DoVerbPracticeQuestion(
            id = 27,
            type = DoVerbPracticeType.WH_QUESTION,
            promptEn = "\"Why ______ he leave the office so early yesterday?\"",
            promptHi = "Khali jagah bharein: \"Why ______ he leave the office so early yesterday?\"",
            options = listOf("did", "does", "do", "was"),
            correctIndex = 0,
            explanationEn = "With past indicator 'yesterday', use 'did' with subject 'he' and base verb 'leave'.",
            explanationHi = "'Yesterday' ke karan past question me 'did' aayega aur kriya base form 'leave' rahegi.",
            tenseCategory = "Past"
        ),
        DoVerbPracticeQuestion(
            id = 28,
            type = DoVerbPracticeType.VERB_CORRECTION,
            promptEn = "Which sentence has NO grammatical error?",
            promptHi = "Kis vakya me koi vyakaran truti nahi hai?",
            options = listOf(
                "She didn't told me about the schedule.",
                "She didn't tell me about the schedule.",
                "She didn't tells me about the schedule.",
                "She not told me about the schedule."
            ),
            correctIndex = 1,
            explanationEn = "After 'didn't', the verb must be base 'tell', not past 'told'.",
            explanationHi = "'Didn't' ke saath kriya ki 1st form 'tell' aayegi, 2nd form 'told' nahi.",
            tenseCategory = "Past"
        ),
        DoVerbPracticeQuestion(
            id = 29,
            type = DoVerbPracticeType.SENTENCE_TRANSFORMATION,
            promptEn = "Change into negative: \"They caught the morning train.\"",
            promptHi = "Negative me badlein: \"They caught the morning train.\"",
            options = listOf(
                "They didn't catch the morning train.",
                "They didn't caught the morning train.",
                "They don't catch the morning train.",
                "They not caught the morning train."
            ),
            correctIndex = 0,
            explanationEn = "Past negative is 'didn't' + base verb 'catch' (the past 'caught' changes back to base).",
            explanationHi = "Past negative me 'didn't' lagta hai aur 'caught' vapas base form 'catch' ban jata hai.",
            tenseCategory = "Past"
        ),
        DoVerbPracticeQuestion(
            id = 30,
            type = DoVerbPracticeType.FILL_BLANK,
            promptEn = "\"I ______ my graduation project in 2023.\"",
            promptHi = "Khali jagah bharein: \"I ______ my graduation project in 2023.\"",
            options = listOf("did", "do", "does", "doing"),
            correctIndex = 0,
            explanationEn = "Here 'did' serves as the past main verb ('completed/performed') for the year 2023.",
            explanationHi = "2023 beeta hua samay hai, yahan 'did' mukhy kriya ke roop me aayega.",
            tenseCategory = "Past"
        ),
        DoVerbPracticeQuestion(
            id = 31,
            type = DoVerbPracticeType.DAILY_COMMUNICATION,
            promptEn = "Doctor asks: \"Did you take your medicine after breakfast?\" Patient replies in affirmative:",
            promptHi = "Doctor ne poochha: \"Did you take your medicine after breakfast?\" Mariz ka sakaratmak uttar kya hoga?",
            options = listOf(
                "Yes, I did.",
                "Yes, I do.",
                "Yes, I have.",
                "Yes, I tooked."
            ),
            correctIndex = 0,
            explanationEn = "'Yes, I did.' is the standard concise and polite confirmation for a 'Did you...?' question.",
            explanationHi = "'Did you...?' ke sawal ka sahi sakaratmak uttar 'Yes, I did.' hota hai.",
            tenseCategory = "Past"
        ),
        DoVerbPracticeQuestion(
            id = 32,
            type = DoVerbPracticeType.FILL_BLANK,
            promptEn = "\"How much ______ that new smartphone cost you?\"",
            promptHi = "Khali jagah bharein: \"How much ______ that new smartphone cost you?\"",
            options = listOf("did", "does", "is", "were"),
            correctIndex = 0,
            explanationEn = "To ask about the price of a past purchase, we say 'How much did... cost?'.",
            explanationHi = "Beete samay me khareedi cheez ki keemat poochhne ke liye 'How much did... cost?' kehte hain.",
            tenseCategory = "Past"
        ),
        DoVerbPracticeQuestion(
            id = 33,
            type = DoVerbPracticeType.VERB_CORRECTION,
            promptEn = "Choose the correct sentence:",
            promptHi = "Sahi vakya chunein:",
            options = listOf(
                "Did anyone saw my keys?",
                "Did anyone see my keys?",
                "Did anyone seen my keys?",
                "Does anyone saw my keys?"
            ),
            correctIndex = 1,
            explanationEn = "After 'Did', use base verb 'see', not 'saw' or 'seen'.",
            explanationHi = "'Did' ke baad hamesha base verb 'see' aati hai, 'saw' ya 'seen' nahi.",
            tenseCategory = "Past"
        ),
        DoVerbPracticeQuestion(
            id = 34,
            type = DoVerbPracticeType.SENTENCE_TRANSFORMATION,
            promptEn = "Change into a question: \"He called you last evening.\"",
            promptHi = "Prashna me badlein: \"He called you last evening.\"",
            options = listOf(
                "Did he call you last evening?",
                "Did he called you last evening?",
                "Does he call you last evening?",
                "Was he call you last evening?"
            ),
            correctIndex = 0,
            explanationEn = "Past question starts with 'Did' and changes 'called' back to base 'call'.",
            explanationHi = "Past question 'Did' se shuru hota hai aur 'called' badal kar 'call' ho jata hai.",
            tenseCategory = "Past"
        ),
        DoVerbPracticeQuestion(
            id = 35,
            type = DoVerbPracticeType.FILL_BLANK,
            promptEn = "\"We ______ not expect such heavy traffic on the highway.\"",
            promptHi = "Khali jagah bharein: \"We ______ not expect such heavy traffic on the highway.\"",
            options = listOf("did", "do", "does", "are"),
            correctIndex = 0,
            explanationEn = "For an unexpected past event on a trip, 'did not expect' is correct.",
            explanationHi = "Yatra ke dauran beeti hui ghatna ke liye 'did not expect' aayega.",
            tenseCategory = "Past"
        ),
        DoVerbPracticeQuestion(
            id = 36,
            type = DoVerbPracticeType.DAILY_COMMUNICATION,
            promptEn = "\"Why didn't you answer my phone call?\" Choose the most natural response:",
            promptHi = "\"Why didn't you answer my phone call?\" Ka natural uttar chunein:",
            options = listOf(
                "I didn't hear it because my phone was on silent.",
                "I don't hear it because my phone was on silent.",
                "I did not heard it.",
                "I wasn't heard it."
            ),
            correctIndex = 0,
            explanationEn = "'I didn't hear it' correctly uses past negative auxiliary with base verb 'hear'.",
            explanationHi = "Past me call na sun paane ke liye 'I didn't hear it' sahi vyakaran hai.",
            tenseCategory = "Past"
        ),
        DoVerbPracticeQuestion(
            id = 37,
            type = DoVerbPracticeType.FILL_BLANK,
            promptEn = "\"What ______ the teacher explain in the last lecture?\"",
            promptHi = "Khali jagah bharein: \"What ______ the teacher explain in the last lecture?\"",
            options = listOf("did", "does", "is", "do"),
            correctIndex = 0,
            explanationEn = "'Last lecture' denotes past time, so 'did' is the required auxiliary verb.",
            explanationHi = "'Last lecture' beeta hua samay darshata hai, isliye 'did' aayega.",
            tenseCategory = "Past"
        ),
        DoVerbPracticeQuestion(
            id = 38,
            type = DoVerbPracticeType.SHORT_ANSWER,
            promptEn = "\"Did you and Priya finish the presentation?\" Reply on behalf of both:",
            promptHi = "\"Did you and Priya finish the presentation?\" Dono ki taraf se uttar dein:",
            options = listOf(
                "Yes, we did.",
                "Yes, we do.",
                "Yes, we were.",
                "Yes, we are."
            ),
            correctIndex = 0,
            explanationEn = "For 'you and Priya' (we), the past affirmative short answer is 'Yes, we did.'",
            explanationHi = "'You and Priya' (we) ke liye past short answer 'Yes, we did.' hoga.",
            tenseCategory = "Past"
        ),

        // --- Future: Will do (Questions 39 to 48) ---
        DoVerbPracticeQuestion(
            id = 39,
            type = DoVerbPracticeType.FILL_BLANK,
            promptEn = "\"Don't worry, I ______ do this task first thing tomorrow.\"",
            promptHi = "Khali jagah bharein: \"Don't worry, I ______ do this task first thing tomorrow.\"",
            options = listOf("will", "did", "does", "am"),
            correctIndex = 0,
            explanationEn = "For a future promise with 'tomorrow', we use 'will' before the base verb 'do'.",
            explanationHi = "Kal ('tomorrow') ke vaade ke liye 'will' ke saath base verb 'do' lagti hai.",
            tenseCategory = "Future"
        ),
        DoVerbPracticeQuestion(
            id = 40,
            type = DoVerbPracticeType.DAILY_COMMUNICATION,
            promptEn = "Polite request: \"______ you do me a small favor?\"",
            promptHi = "Polite request: \"______ you do me a small favor?\"",
            options = listOf("Will", "Did", "Does", "Are"),
            correctIndex = 0,
            explanationEn = "'Will you do me a favor?' is a friendly and common way to ask for assistance.",
            explanationHi = "Madad maangne ke liye 'Will you do me a favor?' sabse prachalit vaakya hai.",
            tenseCategory = "Future"
        ),
        DoVerbPracticeQuestion(
            id = 41,
            type = DoVerbPracticeType.FILL_BLANK,
            promptEn = "\"We ______ not do anything that violates the company rules.\"",
            promptHi = "Khali jagah bharein: \"We ______ not do anything that violates the company rules.\"",
            options = listOf("will", "did", "does", "are"),
            correctIndex = 0,
            explanationEn = "Future commitment in negative uses 'will not do' (won't do).",
            explanationHi = "Bhavishya me niyam na todne ke sankalp ke liye 'will not do' aayega.",
            tenseCategory = "Future"
        ),
        DoVerbPracticeQuestion(
            id = 42,
            type = DoVerbPracticeType.WH_QUESTION,
            promptEn = "\"What ______ you do if the flight gets canceled?\"",
            promptHi = "Khali jagah bharein: \"What ______ you do if the flight gets canceled?\"",
            options = listOf("will", "did", "does", "are"),
            correctIndex = 0,
            explanationEn = "Asking about plans for a hypothetical future situation uses 'will you do'.",
            explanationHi = "Bhavishya ki yojana ke liye 'What will you do...?' poochhte hain.",
            tenseCategory = "Future"
        ),
        DoVerbPracticeQuestion(
            id = 43,
            type = DoVerbPracticeType.SHORT_ANSWER,
            promptEn = "\"Will you attend the workshop on Saturday?\"",
            promptHi = "Sahi short answer chunein: \"Will you attend the workshop on Saturday?\"",
            options = listOf(
                "Yes, I will.",
                "Yes, I do.",
                "Yes, I did.",
                "Yes, I am."
            ),
            correctIndex = 0,
            explanationEn = "A question starting with 'Will you...?' is answered with 'Yes, I will.'",
            explanationHi = "'Will you...?' sawal ka short answer 'Yes, I will.' hota hai.",
            tenseCategory = "Future"
        ),
        DoVerbPracticeQuestion(
            id = 44,
            type = DoVerbPracticeType.SHORT_ANSWER,
            promptEn = "\"Will she agree to our terms?\" Choose negative reply:",
            promptHi = "\"Will she agree to our terms?\" Ka nakaratmak uttar chunein:",
            options = listOf(
                "No, she won't.",
                "No, she doesn't.",
                "No, she didn't.",
                "No, she isn't."
            ),
            correctIndex = 0,
            explanationEn = "The future negative short answer is 'No, she won't.' ('won't' = will not).",
            explanationHi = "Future negative short answer 'No, she won't.' (will not) hota hai.",
            tenseCategory = "Future"
        ),
        DoVerbPracticeQuestion(
            id = 45,
            type = DoVerbPracticeType.FILL_BLANK,
            promptEn = "\"She ______ her master's degree starting next semester.\"",
            promptHi = "Khali jagah bharein: \"She ______ her master's degree starting next semester.\"",
            options = listOf("will do", "did", "does do", "is do"),
            correctIndex = 0,
            explanationEn = "Future plan 'next semester' requires 'will do'.",
            explanationHi = "Agle semester ke plan ke liye 'will do' aayega.",
            tenseCategory = "Future"
        ),
        DoVerbPracticeQuestion(
            id = 46,
            type = DoVerbPracticeType.DAILY_COMMUNICATION,
            promptEn = "Friend says: \"Who will wash the dishes tonight?\" You volunteer:",
            promptHi = "Dost ne poochha bartan kaun dhoyega, aap volunteering karte hue kya kahenge?",
            options = listOf(
                "I will do them.",
                "I did do them.",
                "I do do them.",
                "I doing them."
            ),
            correctIndex = 0,
            explanationEn = "'I will do them' is the natural way to volunteer for a chore in the immediate future.",
            explanationHi = "Kaam karne ki zimmedari lene ke liye 'I will do them' kahenge.",
            tenseCategory = "Future"
        ),
        DoVerbPracticeQuestion(
            id = 47,
            type = DoVerbPracticeType.SENTENCE_TRANSFORMATION,
            promptEn = "Change into negative: \"The mechanic will fix the brakes.\"",
            promptHi = "Negative me badlein: \"The mechanic will fix the brakes.\"",
            options = listOf(
                "The mechanic won't fix the brakes.",
                "The mechanic doesn't fix the brakes.",
                "The mechanic didn't fix the brakes.",
                "The mechanic not fix the brakes."
            ),
            correctIndex = 0,
            explanationEn = "Future negative of 'will fix' is 'won't fix' (will not fix).",
            explanationHi = "'Will fix' ka negative 'won't fix' (will not fix) hota hai.",
            tenseCategory = "Future"
        ),
        DoVerbPracticeQuestion(
            id = 48,
            type = DoVerbPracticeType.WH_QUESTION,
            promptEn = "\"How ______ we do this without an internet connection?\"",
            promptHi = "Khali jagah bharein: \"How ______ we do this without an internet connection?\"",
            options = listOf("will", "did", "does", "are"),
            correctIndex = 0,
            explanationEn = "Posing a question about completing an upcoming action requires 'will'.",
            explanationHi = "Aane wale kaam ko kaise karenge poochhne ke liye 'will' lagta hai.",
            tenseCategory = "Future"
        ),

        // --- Mixed & Daily Communication (Questions 49 to 56) ---
        DoVerbPracticeQuestion(
            id = 49,
            type = DoVerbPracticeType.DAILY_COMMUNICATION,
            promptEn = "\"Do you have the Wi-Fi password?\" Which answer is correct?",
            promptHi = "\"Do you have the Wi-Fi password?\" Ka sahi uttar chunein:",
            options = listOf(
                "Yes, I do. Let me write it down for you.",
                "Yes, I did yesterday.",
                "Yes, I does.",
                "Yes, I am having."
            ),
            correctIndex = 0,
            explanationEn = "Present tense question with 'Do you have' is naturally answered with 'Yes, I do.'",
            explanationHi = "'Do you have' ke sawal ka sahi uttar 'Yes, I do' hota hai.",
            tenseCategory = "Mixed"
        ),
        DoVerbPracticeQuestion(
            id = 50,
            type = DoVerbPracticeType.VERB_CORRECTION,
            promptEn = "Find the mistake: \"Does Rahul likes to drink green tea?\"",
            promptHi = "Galti pehchanein: \"Does Rahul likes to drink green tea?\"",
            options = listOf(
                "'likes' should be 'like'",
                "'Does' should be 'Do'",
                "'Rahul' should be 'Rahuls'",
                "No mistake in the sentence"
            ),
            correctIndex = 0,
            explanationEn = "Because 'Does' is already used, the main verb must drop the 's' and become 'like'.",
            explanationHi = "'Does' aane ke baad kriya 'likes' se 's' hatakar 'like' karna hoga.",
            tenseCategory = "Mixed"
        ),
        DoVerbPracticeQuestion(
            id = 51,
            type = DoVerbPracticeType.DAILY_COMMUNICATION,
            promptEn = "You want to politely ask your colleague if she finished the report yesterday. What do you ask?",
            promptHi = "Colleague se poochhna hai ki kya kal unhone report poori kar li thi. Sahi prashna chunein:",
            options = listOf(
                "Did you finish the report yesterday?",
                "Did you finished the report yesterday?",
                "Do you finish the report yesterday?",
                "Are you finish the report yesterday?"
            ),
            correctIndex = 0,
            explanationEn = "'Did you finish... yesterday?' uses 'Did' for past and base verb 'finish'.",
            explanationHi = "Kal ke kaam ke liye 'Did you finish...?' sahi vaakya hai.",
            tenseCategory = "Mixed"
        ),
        DoVerbPracticeQuestion(
            id = 52,
            type = DoVerbPracticeType.FILL_BLANK,
            promptEn = "\"He doesn't like noisy places, and neither ______ I.\"",
            promptHi = "Khali jagah bharein: \"He doesn't like noisy places, and neither ______ I.\"",
            options = listOf("do", "does", "did", "am"),
            correctIndex = 0,
            explanationEn = "In present agreement with subject 'I', we say 'neither do I'.",
            explanationHi = "Subject 'I' ke saath sahmat hone ke liye 'neither do I' kaha jata hai.",
            tenseCategory = "Mixed"
        ),
        DoVerbPracticeQuestion(
            id = 53,
            type = DoVerbPracticeType.FILL_BLANK,
            promptEn = "\"Why ______ you tell me earlier? I could have helped you.\"",
            promptHi = "Khali jagah bharein: \"Why ______ you tell me earlier? I could have helped you.\"",
            options = listOf("didn't", "don't", "doesn't", "won't"),
            correctIndex = 0,
            explanationEn = "'Earlier' refers to the past, so the negative question uses 'didn't you tell me'.",
            explanationHi = "'Earlier' beete samay ko darshata hai, isliye 'didn't' aayega.",
            tenseCategory = "Mixed"
        ),
        DoVerbPracticeQuestion(
            id = 54,
            type = DoVerbPracticeType.VERB_CORRECTION,
            promptEn = "Choose the sentence where 'do' is used for emphasis:",
            promptHi = "Woh vakya chunein jahan 'do' ka upayog baat par zor (emphasis) dene ke liye hua hai:",
            options = listOf(
                "I do believe you are telling the truth.",
                "I do my laundry on weekends.",
                "Do you know the way?",
                "What do you need?"
            ),
            correctIndex = 0,
            explanationEn = "'I do believe' uses emphatic 'do' before another verb to strongly affirm a feeling or belief.",
            explanationHi = "'I do believe' me 'do' kriya se pehle aakar baat par vishesh zor (emphasis) deta hai: 'Mai sach me vishwas karta hoon'.",
            tenseCategory = "Mixed"
        ),
        DoVerbPracticeQuestion(
            id = 55,
            type = DoVerbPracticeType.DAILY_COMMUNICATION,
            promptEn = "Stranger asks for directions: \"Do you know where the metro station is?\" You reply in negative:",
            promptHi = "Ajnabi ne rasta poochha, aapko nahi pata toh aap kya kahenge?",
            options = listOf(
                "I'm sorry, I don't know. I am new here too.",
                "I'm sorry, I doesn't know.",
                "I'm sorry, I didn't know yet.",
                "I'm sorry, I am not know."
            ),
            correctIndex = 0,
            explanationEn = "'I don't know' is the correct and polite standard response in present tense.",
            explanationHi = "'Mujhe nahi pata' ke liye 'I don't know' sahi aur shisht vakya hai.",
            tenseCategory = "Mixed"
        ),
        DoVerbPracticeQuestion(
            id = 56,
            type = DoVerbPracticeType.SHORT_ANSWER,
            promptEn = "\"Did it rain while you were coming to the office?\"",
            promptHi = "Sahi negative uttar chunein: \"Did it rain while you were coming to the office?\"",
            options = listOf(
                "No, it didn't.",
                "No, it doesn't.",
                "No, it wasn't.",
                "No, it won't."
            ),
            correctIndex = 0,
            explanationEn = "For a question starting with 'Did it...?', the negative short answer is 'No, it didn't.'",
            explanationHi = "'Did it...?' ka past negative short answer 'No, it didn't.' hota hai.",
            tenseCategory = "Mixed"
        )
    )

    fun getRandomPracticeQuestions(count: Int = 10): List<DoVerbPracticeQuestion> {
        return questionBank.shuffled().take(count)
    }
}
