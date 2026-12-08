package com.example.englishapp.data

enum class HaveVerbPracticeType(val labelEn: String, val labelHi: String) {
    FILL_BLANK("Fill in the Blank", "khalee jagah bhren"),
    SENTENCE_TRANSFORMATION("Sentence Transformation", "vaky roopantaran"),
    SHORT_ANSWER("Short Answer", "sankshipt uttar"),
    WH_QUESTION("WH Question", "WH prashn"),
    VERB_CORRECTION("Choose Correct Verb", "sahi kriya roop chunen"),
    DAILY_COMMUNICATION("Daily Conversation", "dainik batcheet")
}

data class HaveVerbPracticeQuestion(
    val id: Int,
    val type: HaveVerbPracticeType,
    val promptEn: String,
    val promptHi: String,
    val contextSentence: String? = null,
    val options: List<String>,
    val correctIndex: Int,
    val explanationEn: String,
    val explanationHi: String,
    val tenseCategory: String // "Present", "Past", "Future", "Mixed"
)

data class HaveVerbExampleItem(
    val english: String,
    val hindi: String,
    val category: String, // "Present (Have/Has)", "Past (Had)", "Future (Will have)"
    val highlightWord: String
)

data class HaveVerbDialogueItem(
    val question: String,
    val answer: String,
    val questionHi: String,
    val answerHi: String,
    val tenseCategory: String
)

data class HaveVerbStructureRule(
    val typeName: String,
    val formula: String,
    val formulaHi: String,
    val exampleEn: String,
    val exampleHi: String
)

data class HaveVerbTenseNotes(
    val tenseTitle: String,
    val verbsList: String,
    val definitionEn: String,
    val definitionHi: String,
    val goldenRuleEn: String,
    val goldenRuleHi: String,
    val chartRows: List<Pair<String, String>>,
    val structures: List<HaveVerbStructureRule>
)

object HaveVerbRepository {

    // -------------------------------------------------------------
    // PART A: NOTES DATA
    // -------------------------------------------------------------

    val presentNotes = HaveVerbTenseNotes(
        tenseTitle = "Present (Have / Has)",
        verbsList = "have, has",
        definitionEn = "'Have' and 'Has' are used in the present tense to express possession (owning something), relationships (family, friends), experiences, illnesses (fever, headache), or meals (breakfast, tea).",
        definitionHi = "Present tense me 'Have' aur 'Has' ka upayog kisi cheez par adhikaar (possession), rishte (family), anubhav, bimari/lakshan (sir dard, bukhaar) ya khane-peene (tea, lunch) ke liye hota hai.",
        goldenRuleEn = "Golden Rule: With I, You, We, They and plural nouns, use 'HAVE'. With He, She, It and singular nouns, use 'HAS'. In negative sentences, use 'don't have' or 'doesn't have'. Notice: after 'doesn't', always use 'HAVE' (never 'doesn't has')!",
        goldenRuleHi = "Golden Rule: I, You, We, They aur plural ke saath 'HAVE' lagta hai. He, She, It aur singular naam ke saath 'HAS' lagta hai. Negative me 'don't have' ya 'doesn't have' lagta hai. Dhyaan dein: 'doesn't' ke baad hamesha 'have' hi aayega, 'doesn't has' bolna galat hai!",
        chartRows = listOf(
            "I" to "have  (e.g., I have a laptop / I don't have time)",
            "You" to "have  (e.g., You have a great smile / Do you have a pen?)",
            "We" to "have  (e.g., We have a meeting at 4 PM)",
            "They" to "have  (e.g., They have two cars / They don't have tickets)",
            "Multiple people / Plural" to "have  (e.g., My friends have my notebook)",
            "He" to "has  (e.g., He has a new phone / He doesn't have an umbrella)",
            "She" to "has  (e.g., She has an interview today / Does she have fever?)",
            "It" to "has  (e.g., It has a nice battery life / The dog has white fur)",
            "One person / Singular" to "has  (e.g., Rohan has a blue jacket / Priya has a fever)"
        ),
        structures = listOf(
            HaveVerbStructureRule(
                typeName = "Affirmative (+)",
                formula = "Subject + have / has + Object / Complement",
                formulaHi = "Subject + have/has + Object (kisi cheez ka hona)",
                exampleEn = "I have an important appointment today.",
                exampleHi = "Mera aaj ek zaroori appointment hai."
            ),
            HaveVerbStructureRule(
                typeName = "Negative (-)",
                formula = "Subject + don't / doesn't + have + Object",
                formulaHi = "Subject + do not (don't) / does not (doesn't) + have + Object",
                exampleEn = "She doesn't have any cash right now.",
                exampleHi = "Uske paas abhi bilkul cash nahi hai."
            ),
            HaveVerbStructureRule(
                typeName = "Interrogative (?)",
                formula = "Do / Does + Subject + have + Object?",
                formulaHi = "Do / Does + Subject + have + Object?",
                exampleEn = "Do you have a smartphone charger?",
                exampleHi = "Kya aapke paas smartphone ka charger hai?"
            ),
            HaveVerbStructureRule(
                typeName = "WH Question (WH +?)",
                formula = "WH-word + do / does + Subject + have?",
                formulaHi = "WH-word + do / does + Subject + have?",
                exampleEn = "How much cash do you have in your wallet?",
                exampleHi = "Aapke wallet me kitna cash hai?"
            )
        )
    )

    val pastNotes = HaveVerbTenseNotes(
        tenseTitle = "Past (Had)",
        verbsList = "had",
        definitionEn = "'Had' is used in the past tense to describe things you possessed, experienced, ate, or suffered from in the past. It applies to ALL subjects without any exception.",
        definitionHi = "Past tense me 'Had' ka prayog bhootkaal ki chizon, beeti baaton, purani bimariyon ya pehle khaye gaye khane ke liye hota hai. Yeh sabhi subjects ke saath ek jaisa lagta hai.",
        goldenRuleEn = "Golden Rule: 'Had' is used for every subject (I, you, he, she, we, they). In negative and questions with 'did', the verb changes back to base 'have'! Say 'I didn't have', NEVER 'I didn't had'.",
        goldenRuleHi = "Golden Rule: Sabhi subjects ke saath affirmative me 'had' hi lagta hai. Par negative aur questions me jab 'did' ya 'didn't' lagta hai, toh aage 'have' ban jata hai ('didn't have', na ki 'didn't had')!",
        chartRows = listOf(
            "I" to "had  (e.g., I had a fever yesterday / I didn't have breakfast)",
            "You" to "had  (e.g., You had the keys / Did you have a good trip?)",
            "We" to "had  (e.g., We had a lot of fun together)",
            "They" to "had  (e.g., They had a big house in Delhi)",
            "He" to "had  (e.g., He had an urgent meeting)",
            "She" to "had  (e.g., She had a bad cold last week)",
            "It" to "had  (e.g., The phone had a cracked screen)",
            "Any singular / plural" to "had  (e.g., Amit had a bike / The students had an exam)"
        ),
        structures = listOf(
            HaveVerbStructureRule(
                typeName = "Affirmative (+)",
                formula = "Subject + had + Object / Complement",
                formulaHi = "Subject + had + Object (bhootkaal me hona ya karna)",
                exampleEn = "We had a delicious South Indian breakfast today.",
                exampleHi = "Humne aaj swadisht South Indian breakfast kiya."
            ),
            HaveVerbStructureRule(
                typeName = "Negative (-)",
                formula = "Subject + didn't have + Object",
                formulaHi = "Subject + did not (didn't) + have + Object",
                exampleEn = "I didn't have my credit card with me.",
                exampleHi = "Mere paas mera credit card nahi tha."
            ),
            HaveVerbStructureRule(
                typeName = "Interrogative (?)",
                formula = "Did + Subject + have + Object?",
                formulaHi = "Did + Subject + have + Object?",
                exampleEn = "Did you have a good sleep last night?",
                exampleHi = "Kya aapko kal raat achhi neend aayi?"
            ),
            HaveVerbStructureRule(
                typeName = "WH Question (WH +?)",
                formula = "WH-word + did + Subject + have?",
                formulaHi = "WH-word + did + Subject + have?",
                exampleEn = "What did you have for dinner yesterday?",
                exampleHi = "Aapne kal raat dinner me kya khaya?"
            )
        )
    )

    val futureNotes = HaveVerbTenseNotes(
        tenseTitle = "Future (Will have)",
        verbsList = "will have",
        definitionEn = "'Will have' is used to express things you will possess, experience, celebrate, or receive at a future time. It remains 'will have' for all subjects.",
        definitionHi = "Bhavishya (future) me kisi cheez ke paas hone, kisi karyakram/meeting hone ya anubhav ke liye 'Will have' ka prayog hota hai. Yeh sabhi subjects ke liye 'will have' hi rehta hai.",
        goldenRuleEn = "Golden Rule: 'Will have' stays the same for all subjects (I will have, she will have). Never write 'will has'! In negative sentences, use 'won't have' (will not have).",
        goldenRuleHi = "Golden Rule: Sabhi subjects ke saath 'will have' lagta hai. Kabhi bhi 'will has' mat likhein! Negative me 'won't have' (will not have) ka upayog hota hai.",
        chartRows = listOf(
            "I" to "will have  (e.g., I will have a day off tomorrow / I won't have time)",
            "You" to "will have  (e.g., You will have access to the dashboard)",
            "We" to "will have  (e.g., We will have dinner together at 8 PM)",
            "They" to "will have  (e.g., They will have their results on Monday)",
            "He / She / It" to "will have  (e.g., He will have his final interview next week)",
            "Any singular / plural" to "will have  (e.g., The team will have a celebration on Friday)"
        ),
        structures = listOf(
            HaveVerbStructureRule(
                typeName = "Affirmative (+)",
                formula = "Subject + will have + Object / Complement",
                formulaHi = "Subject + will have + Object (aane wale samay me hona)",
                exampleEn = "I will have some free time this Sunday.",
                exampleHi = "Is ravivar mere paas thoda free time hoga."
            ),
            HaveVerbStructureRule(
                typeName = "Negative (-)",
                formula = "Subject + won't have + Object",
                formulaHi = "Subject + will not (won't) + have + Object",
                exampleEn = "We won't have any classes tomorrow due to holiday.",
                exampleHi = "Chhutti ki wajah se kal hamari koi class nahi hogi."
            ),
            HaveVerbStructureRule(
                typeName = "Interrogative (?)",
                formula = "Will + Subject + have + Object?",
                formulaHi = "Will + Subject + have + Object?",
                exampleEn = "Will you have enough space in your car for luggage?",
                exampleHi = "Kya aapki car me samaan ke liye kaafi jagah hogi?"
            ),
            HaveVerbStructureRule(
                typeName = "WH Question (WH +?)",
                formula = "WH-word + will + Subject + have?",
                formulaHi = "WH-word + will + Subject + have?",
                exampleEn = "When will we have our lunch break?",
                exampleHi = "Hamara lunch break kab hoga?"
            )
        )
    )

    // -------------------------------------------------------------
    // PART B: REAL-LIFE EXAMPLES & DIALOGUE CONVERSATIONS
    // -------------------------------------------------------------

    val examplesList = listOf(
        // Present (Have / Has)
        HaveVerbExampleItem(
            english = "I have two elder brothers and one sister.",
            hindi = "Mere do bade bhai aur ek behen hain.",
            category = "Present (Have/Has)",
            highlightWord = "have"
        ),
        HaveVerbExampleItem(
            english = "She has an appointment with the dentist at 5 PM.",
            hindi = "Uska shaam 5 baje dentist ke saath appointment hai.",
            category = "Present (Have/Has)",
            highlightWord = "has"
        ),
        HaveVerbExampleItem(
            english = "We have a lot of work to complete before Monday.",
            hindi = "Somvaar se pehle humare paas khatam karne ke liye bohot kaam hai.",
            category = "Present (Have/Has)",
            highlightWord = "have"
        ),
        HaveVerbExampleItem(
            english = "He doesn't have a driver's license yet.",
            hindi = "Uske paas abhi driving license nahi hai.",
            category = "Present (Have/Has)",
            highlightWord = "doesn't have"
        ),
        HaveVerbExampleItem(
            english = "Do you have any change for a five-hundred rupee note?",
            hindi = "Kya aapke paas paanch sau rupaye ka khulla hai?",
            category = "Present (Have/Has)",
            highlightWord = "Do you have"
        ),
        HaveVerbExampleItem(
            english = "My laptop has a long battery life.",
            hindi = "Mere laptop ki battery life bohot achhi hai.",
            category = "Present (Have/Has)",
            highlightWord = "has"
        ),
        HaveVerbExampleItem(
            english = "I don't have enough balance on my metro card.",
            hindi = "Mere metro card me kaafi balance nahi hai.",
            category = "Present (Have/Has)",
            highlightWord = "don't have"
        ),
        HaveVerbExampleItem(
            english = "Rohan has a mild cold and a slight headache.",
            hindi = "Rohan ko halka zukaam aur sir dard hai.",
            category = "Present (Have/Has)",
            highlightWord = "has"
        ),

        // Past (Had)
        HaveVerbExampleItem(
            english = "I had a busy morning at the office yesterday.",
            hindi = "Kal office me meri subah bohot vyast (busy) thi.",
            category = "Past (Had)",
            highlightWord = "had"
        ),
        HaveVerbExampleItem(
            english = "Did you have a safe journey to Jaipur?",
            hindi = "Kya Jaipur tak aapka safar surakshit raha?",
            category = "Past (Had)",
            highlightWord = "Did you have"
        ),
        HaveVerbExampleItem(
            english = "She didn't have her ID card, so she couldn't enter.",
            hindi = "Uske paas uska ID card nahi tha, isliye wo andar nahi ja saki.",
            category = "Past (Had)",
            highlightWord = "didn't have"
        ),
        HaveVerbExampleItem(
            english = "We had Chinese food for dinner last night.",
            hindi = "Humne kal raat dinner me Chinese khana khaya.",
            category = "Past (Had)",
            highlightWord = "had"
        ),
        HaveVerbExampleItem(
            english = "He had a lot of doubts during the physics class.",
            hindi = "Physics class ke dauran uske paas bohot saare doubts the.",
            category = "Past (Had)",
            highlightWord = "had"
        ),
        HaveVerbExampleItem(
            english = "Why didn't you have your medicines on time?",
            hindi = "Aapne samay par apni davaiyan kyu nahi li?",
            category = "Past (Had)",
            highlightWord = "didn't you have"
        ),

        // Future (Will have)
        HaveVerbExampleItem(
            english = "I will have a video call with my client tomorrow morning.",
            hindi = "Kal subah mere client ke saath meri video call hogi.",
            category = "Future (Will have)",
            highlightWord = "will have"
        ),
        HaveVerbExampleItem(
            english = "Will you have some free time around 4 PM today?",
            hindi = "Kya aaj shaam 4 baje ke aas-paas aapke paas thoda free time hoga?",
            category = "Future (Will have)",
            highlightWord = "Will you have"
        ),
        HaveVerbExampleItem(
            english = "We won't have any electricity tomorrow from 10 AM to 2 PM.",
            hindi = "Kal subah 10 se dopehar 2 baje tak bijli nahi hogi.",
            category = "Future (Will have)",
            highlightWord = "won't have"
        ),
        HaveVerbExampleItem(
            english = "She will have her flight tickets booked by this evening.",
            hindi = "Aaj shaam tak uski flight tickets book ho jayengi.",
            category = "Future (Will have)",
            highlightWord = "will have"
        )
    )

    val presentExamples get() = examplesList.filter { it.category.startsWith("Present") }
    val pastExamples get() = examplesList.filter { it.category.startsWith("Past") }
    val futureExamples get() = examplesList.filter { it.category.startsWith("Future") }

    val dialoguesList = listOf(
        HaveVerbDialogueItem(
            question = "Do you have an extra pen I can borrow?",
            answer = "Yes, I have one in my pencil pouch.",
            questionHi = "Kya aapke paas ek extra pen hai jo mai le sakta hoon?",
            answerHi = "Haan, mere pencil pouch me ek pen hai.",
            tenseCategory = "Present"
        ),
        HaveVerbDialogueItem(
            question = "Does Priya have a smartphone?",
            answer = "No, she doesn't. She uses a basic keypad phone.",
            questionHi = "Kya Priya ke paas smartphone hai?",
            answerHi = "Nahi, uske paas nahi hai. Wo ek simple phone use karti hai.",
            tenseCategory = "Present"
        ),
        HaveVerbDialogueItem(
            question = "Do they have tickets for the cricket match?",
            answer = "Yes, they have VIP pass tickets!",
            questionHi = "Kya unke paas cricket match ke tickets hain?",
            answerHi = "Haan, unke paas VIP pass tickets hain!",
            tenseCategory = "Present"
        ),
        HaveVerbDialogueItem(
            question = "What do you have in this heavy parcel?",
            answer = "I have some sweets and books sent by my parents.",
            questionHi = "Is bhaari parcel me aapke paas kya hai?",
            answerHi = "Isme mere mata-pita dwara bheji gayi mithai aur kitabein hain.",
            tenseCategory = "Present"
        ),
        HaveVerbDialogueItem(
            question = "Did you have breakfast before coming to work?",
            answer = "Yes, I had poha and a cup of ginger tea.",
            questionHi = "Kya kaam par aane se pehle aapne breakfast kiya?",
            answerHi = "Haan, maine poha aur ek cup adrak wali chai li thi.",
            tenseCategory = "Past"
        ),
        HaveVerbDialogueItem(
            question = "Did she have any fever last night?",
            answer = "No, she didn't have any fever after taking the syrup.",
            questionHi = "Kya kal raat use bukhaar tha?",
            answerHi = "Nahi, syrup lene ke baad use bilkul bukhaar nahi tha.",
            tenseCategory = "Past"
        ),
        HaveVerbDialogueItem(
            question = "Where did you have lunch yesterday?",
            answer = "We had lunch at a Punjabi restaurant near the office.",
            questionHi = "Aapne kal dopehar ka khana kahan khaya tha?",
            answerHi = "Humne office ke paas ek Punjabi restaurant me khaya tha.",
            tenseCategory = "Past"
        ),
        HaveVerbDialogueItem(
            question = "Will you have time to review my report tomorrow?",
            answer = "Sure, I will have an hour free after lunch.",
            questionHi = "Kya kal aapke paas meri report dekhne ka samay hoga?",
            answerHi = "Zaroor, lunch ke baad mere paas ek ghanta free hoga.",
            tenseCategory = "Future"
        ),
        HaveVerbDialogueItem(
            question = "Will they have enough chairs for all the guests?",
            answer = "Don't worry, we will have 50 extra chairs arranged.",
            questionHi = "Kya sabhi mehmaano ke liye unke paas kaafi kursiyan hongi?",
            answerHi = "Chinta mat karein, hum 50 extra chairs ka intezam karenge.",
            tenseCategory = "Future"
        ),
        HaveVerbDialogueItem(
            question = "When will she have her final medical checkup?",
            answer = "She will have it next Tuesday at 11 AM.",
            questionHi = "Uska final medical checkup kab hoga?",
            answerHi = "Agli mangalwar subah 11 baje uska checkup hoga.",
            tenseCategory = "Future"
        )
    )

    // -------------------------------------------------------------
    // PART C: 56 PRACTICE QUESTIONS BANK
    // -------------------------------------------------------------

    val practiceBank = listOf(
        // 1
        HaveVerbPracticeQuestion(
            id = 1,
            type = HaveVerbPracticeType.FILL_BLANK,
            promptEn = "I ___ an important interview tomorrow morning.",
            promptHi = "Mera kal subah ek mahatvapurna interview hai.",
            options = listOf("have", "has", "having", "had been"),
            correctIndex = 0,
            explanationEn = "With the first-person subject 'I', we use 'have' in the present tense.",
            explanationHi = "Subject 'I' ke saath present tense me 'have' ka prayog hota hai.",
            tenseCategory = "Present"
        ),
        // 2
        HaveVerbPracticeQuestion(
            id = 2,
            type = HaveVerbPracticeType.FILL_BLANK,
            promptEn = "She ___ two cats and a golden retriever puppy.",
            promptHi = "Uske paas do billiyan aur ek kutte ka bachha hai.",
            options = listOf("have", "has", "is having", "haves"),
            correctIndex = 1,
            explanationEn = "With third-person singular 'She', we use 'has'.",
            explanationHi = "Third-person singular 'She' ke saath 'has' lagta hai.",
            tenseCategory = "Present"
        ),
        // 3
        HaveVerbPracticeQuestion(
            id = 3,
            type = HaveVerbPracticeType.FILL_BLANK,
            promptEn = "Rohan doesn't ___ enough money to buy the tickets.",
            promptHi = "Rohan ke paas tickets khareedne ke liye kaafi paise nahi hain.",
            options = listOf("has", "have", "had", "having"),
            correctIndex = 1,
            explanationEn = "After 'doesn't', always use the base form 'have' (never 'doesn't has').",
            explanationHi = "'Doesn't' ke baad hamesha base form 'have' aati hai ('doesn't has' galat hai).",
            tenseCategory = "Present"
        ),
        // 4
        HaveVerbPracticeQuestion(
            id = 4,
            type = HaveVerbPracticeType.FILL_BLANK,
            promptEn = "___ you have a spare charger I can use?",
            promptHi = "Kya aapke paas koi extra charger hai jo mai use kar sakoon?",
            options = listOf("Do", "Does", "Has", "Have"),
            correctIndex = 0,
            explanationEn = "For question with subject 'you', use helping verb 'Do': 'Do you have...?'",
            explanationHi = "Subject 'you' ke prashna me helping verb 'Do' aati hai: 'Do you have...?'",
            tenseCategory = "Present"
        ),
        // 5
        HaveVerbPracticeQuestion(
            id = 5,
            type = HaveVerbPracticeType.FILL_BLANK,
            promptEn = "___ she have any fever this morning?",
            promptHi = "Kya use aaj subah bukhaar hai?",
            options = listOf("Do", "Does", "Has", "Have"),
            correctIndex = 1,
            explanationEn = "For third-person singular 'she', use helping verb 'Does': 'Does she have...?'",
            explanationHi = "Singular subject 'she' ke prashna me 'Does' lagta hai: 'Does she have...?'",
            tenseCategory = "Present"
        ),
        // 6
        HaveVerbPracticeQuestion(
            id = 6,
            type = HaveVerbPracticeType.FILL_BLANK,
            promptEn = "We ___ a lot of fun at the water park yesterday.",
            promptHi = "Humne kal water park me bohot maza kiya.",
            options = listOf("have", "has", "had", "will have"),
            correctIndex = 2,
            explanationEn = "For past events ('yesterday'), use the past form 'had'.",
            explanationHi = "Bhootkaal ke anubhav ('yesterday') ke liye 'had' ka prayog hota hai.",
            tenseCategory = "Past"
        ),
        // 7
        HaveVerbPracticeQuestion(
            id = 7,
            type = HaveVerbPracticeType.FILL_BLANK,
            promptEn = "I didn't ___ any breakfast today because I was getting late.",
            promptHi = "Maine aaj breakfast nahi kiya kyonki mujhe der ho rahi thi.",
            options = listOf("had", "have", "has", "having"),
            correctIndex = 1,
            explanationEn = "After 'didn't', the verb reverts to base form 'have': 'didn't have'.",
            explanationHi = "'Didn't' ke baad verb 1st form 'have' ban jati hai: 'didn't have'.",
            tenseCategory = "Past"
        ),
        // 8
        HaveVerbPracticeQuestion(
            id = 8,
            type = HaveVerbPracticeType.FILL_BLANK,
            promptEn = "Did you ___ a safe journey back home?",
            promptHi = "Kya ghar wapsi par aapka safar surakshit raha?",
            options = listOf("had", "have", "has", "having"),
            correctIndex = 1,
            explanationEn = "In a past question with 'Did', the verb reverts to 'have': 'Did you have...?'",
            explanationHi = "'Did' se shuru hone wale prashna me 'have' lagta hai: 'Did you have...?'",
            tenseCategory = "Past"
        ),
        // 9
        HaveVerbPracticeQuestion(
            id = 9,
            type = HaveVerbPracticeType.FILL_BLANK,
            promptEn = "Don't worry, we ___ a holiday this Friday.",
            promptHi = "Chinta mat karo, is shukrawaar hamari chhutti hogi.",
            options = listOf("will have", "will has", "had", "have been"),
            correctIndex = 0,
            explanationEn = "For future time ('this Friday'), use 'will have'. Never say 'will has'!",
            explanationHi = "Bhavishya ke liye 'will have' lagta hai. Kabhi 'will has' nahi hota.",
            tenseCategory = "Future"
        ),
        // 10
        HaveVerbPracticeQuestion(
            id = 10,
            type = HaveVerbPracticeType.FILL_BLANK,
            promptEn = "They won't ___ any problem finding our address.",
            promptHi = "Unhe hamara pata dhoondhne me koi pareshani nahi hogi.",
            options = listOf("has", "have", "had", "having"),
            correctIndex = 1,
            explanationEn = "After modal 'won't' (will not), use base form 'have'.",
            explanationHi = "'Won't' ke baad hamesha base form 'have' aati hai.",
            tenseCategory = "Future"
        ),
        // 11
        HaveVerbPracticeQuestion(
            id = 11,
            type = HaveVerbPracticeType.VERB_CORRECTION,
            promptEn = "Select the grammatically correct sentence:",
            promptHi = "Vyakaran ki drishti se sahi vakya chunein:",
            options = listOf(
                "He doesn't has any brother.",
                "He don't have any brother.",
                "He doesn't have any brother.",
                "He has not any brother."
            ),
            correctIndex = 2,
            explanationEn = "'He' takes 'doesn't', and after 'doesn't' we use 'have': 'He doesn't have'.",
            explanationHi = "'He' ke saath 'doesn't' lagta hai aur uske baad 'have': 'He doesn't have'.",
            tenseCategory = "Present"
        ),
        // 12
        HaveVerbPracticeQuestion(
            id = 12,
            type = HaveVerbPracticeType.VERB_CORRECTION,
            promptEn = "Which sentence correctly asks about someone's phone?",
            promptHi = "Kisi ke phone ke baare me poochne ke liye sahi vakya kaun sa hai?",
            options = listOf(
                "Do you have a smartphone?",
                "Are you having a smartphone?",
                "Has you a smartphone?",
                "Do you has a smartphone?"
            ),
            correctIndex = 0,
            explanationEn = "For possession, 'Do you have...?' is the standard and correct English formulation.",
            explanationHi = "Possession ke liye 'Do you have...?' sahi v shuddh prayog hai.",
            tenseCategory = "Present"
        ),
        // 13
        HaveVerbPracticeQuestion(
            id = 13,
            type = HaveVerbPracticeType.SENTENCE_TRANSFORMATION,
            promptEn = "Convert to negative: 'Priya has a laptop.'",
            promptHi = "Negative me badlein: 'Priya has a laptop.'",
            options = listOf(
                "Priya don't have a laptop.",
                "Priya doesn't has a laptop.",
                "Priya doesn't have a laptop.",
                "Priya hasn't a laptop."
            ),
            correctIndex = 2,
            explanationEn = "Singular 'Priya' requires 'doesn't have'.",
            explanationHi = "Singular naam ke saath 'doesn't have' lagta hai.",
            tenseCategory = "Present"
        ),
        // 14
        HaveVerbPracticeQuestion(
            id = 14,
            type = HaveVerbPracticeType.SENTENCE_TRANSFORMATION,
            promptEn = "Convert to question: 'They have a big garden.'",
            promptHi = "Prashna me badlein: 'They have a big garden.'",
            options = listOf(
                "Do they have a big garden?",
                "Does they have a big garden?",
                "Have they a big garden?",
                "Are they have a big garden?"
            ),
            correctIndex = 0,
            explanationEn = "'They' takes 'Do' in question form: 'Do they have a big garden?'",
            explanationHi = "Subject 'They' ke saath 'Do' lagta hai: 'Do they have...?'",
            tenseCategory = "Present"
        ),
        // 15
        HaveVerbPracticeQuestion(
            id = 15,
            type = HaveVerbPracticeType.SHORT_ANSWER,
            promptEn = "'Do you have any pets at home?' - Choose the natural short answer:",
            promptHi = "Sahi v aam baat-cheet wala chhota uttar chunein:",
            contextSentence = "Question: Do you have any pets at home?",
            options = listOf(
                "Yes, I have.",
                "Yes, I do.",
                "Yes, I am.",
                "Yes, I has."
            ),
            correctIndex = 1,
            explanationEn = "Questions starting with 'Do you have...?' are naturally answered with 'Yes, I do' or 'No, I don't'.",
            explanationHi = "'Do you have...?' ka aam bolchaal me uttar 'Yes, I do' ya 'No, I don't' hota hai.",
            tenseCategory = "Present"
        ),
        // 16
        HaveVerbPracticeQuestion(
            id = 16,
            type = HaveVerbPracticeType.SHORT_ANSWER,
            promptEn = "'Does she have an umbrella?' - 'No, she ___.'",
            promptHi = "Sahi short negative answer pura karein:",
            options = listOf("doesn't", "don't", "hasn't", "isn't"),
            correctIndex = 0,
            explanationEn = "The negative short answer for 'Does she...?' is 'No, she doesn't'.",
            explanationHi = "'Does she...?' ka short answer 'No, she doesn't' hota hai.",
            tenseCategory = "Present"
        ),
        // 17
        HaveVerbPracticeQuestion(
            id = 17,
            type = HaveVerbPracticeType.DAILY_COMMUNICATION,
            promptEn = "You are at a shop. How do you politely ask for change?",
            promptHi = "Dukan par khulle paise poochne ka sahi tarika kya hai?",
            options = listOf(
                "Do you have change for 500 rupees?",
                "You having 500 rupees change?",
                "Has you change of 500?",
                "Do you has 500 rupees change?"
            ),
            correctIndex = 0,
            explanationEn = "'Do you have change for...?' is the polite, standard everyday phrase.",
            explanationHi = "'Do you have change for...?' rozmarra ki baatcheet ka sahi v vinamra vakya hai.",
            tenseCategory = "Present"
        ),
        // 18
        HaveVerbPracticeQuestion(
            id = 18,
            type = HaveVerbPracticeType.DAILY_COMMUNICATION,
            promptEn = "You feel unwell. How do you say you have a headache?",
            promptHi = "Sir dard batane ke liye kya kahenge?",
            options = listOf(
                "I am having a headache.",
                "I have a severe headache.",
                "I has a headache.",
                "My head is headache."
            ),
            correctIndex = 1,
            explanationEn = "In English, physical symptoms are expressed with 'I have a headache'.",
            explanationHi = "Sir dard ya bukhaar batane ke liye 'I have a headache' kaha jata hai.",
            tenseCategory = "Present"
        ),
        // 19
        HaveVerbPracticeQuestion(
            id = 19,
            type = HaveVerbPracticeType.FILL_BLANK,
            promptEn = "My parents ___ three bank accounts in SBI.",
            promptHi = "Mere mata-pita ke SBI me teen bank accounts hain.",
            options = listOf("has", "have", "having", "had been"),
            correctIndex = 1,
            explanationEn = "'My parents' is a plural subject, so we use 'have'.",
            explanationHi = "'My parents' plural subject hai, isliye 'have' aayega.",
            tenseCategory = "Present"
        ),
        // 20
        HaveVerbPracticeQuestion(
            id = 20,
            type = HaveVerbPracticeType.FILL_BLANK,
            promptEn = "This phone ___ an excellent camera and stereo speakers.",
            promptHi = "Is phone me ek behtareen camera aur stereo speakers hain.",
            options = listOf("have", "has", "haves", "is having"),
            correctIndex = 1,
            explanationEn = "'This phone' is singular (it), so it takes 'has'.",
            explanationHi = "'This phone' singular hai, isliye 'has' lagega.",
            tenseCategory = "Present"
        ),
        // 21
        HaveVerbPracticeQuestion(
            id = 21,
            type = HaveVerbPracticeType.WH_QUESTION,
            promptEn = "Complete the question: 'How many brothers ___ you have?'",
            promptHi = "Prashna pura karein: 'Aapke kitne bhai hain?'",
            options = listOf("do", "does", "are", "have"),
            correctIndex = 0,
            explanationEn = "With subject 'you', use 'do': 'How many brothers do you have?'",
            explanationHi = "Subject 'you' ke saath 'do' lagta hai.",
            tenseCategory = "Present"
        ),
        // 22
        HaveVerbPracticeQuestion(
            id = 22,
            type = HaveVerbPracticeType.WH_QUESTION,
            promptEn = "Complete the question: 'What kind of car ___ he have?'",
            promptHi = "Prashna pura karein: 'Uske paas kis tarah ki car hai?'",
            options = listOf("do", "does", "is", "has"),
            correctIndex = 1,
            explanationEn = "With subject 'he', use 'does': 'What kind of car does he have?'",
            explanationHi = "Subject 'he' ke saath 'does' lagta hai.",
            tenseCategory = "Present"
        ),
        // 23
        HaveVerbPracticeQuestion(
            id = 23,
            type = HaveVerbPracticeType.FILL_BLANK,
            promptEn = "Last night, I ___ a strange dream about flying.",
            promptHi = "Kal raat maine udne ke baare me ek ajeeb sapna dekha.",
            options = listOf("have", "has", "had", "will have"),
            correctIndex = 2,
            explanationEn = "'Last night' points to past, so use 'had'.",
            explanationHi = "'Last night' bhootkaal darshata hai, isliye 'had' lagega.",
            tenseCategory = "Past"
        ),
        // 24
        HaveVerbPracticeQuestion(
            id = 24,
            type = HaveVerbPracticeType.FILL_BLANK,
            promptEn = "We ___ lunch at a highway dhaba on our way to Delhi.",
            promptHi = "Humne Delhi jate hue highway ke dhaba par lunch kiya.",
            options = listOf("have", "had", "has", "will have"),
            correctIndex = 1,
            explanationEn = "Describing a completed past meal, use 'had'.",
            explanationHi = "Beete samay ke khane ke liye 'had' aayega.",
            tenseCategory = "Past"
        ),
        // 25
        HaveVerbPracticeQuestion(
            id = 25,
            type = HaveVerbPracticeType.VERB_CORRECTION,
            promptEn = "Find the error: 'I didn't had my keys so I waited outside.'",
            promptHi = "Galati pehchanein: 'I didn't had my keys...'",
            options = listOf(
                "'didn't had' should be 'didn't have'",
                "'waited' should be 'wait'",
                "'outside' should be 'in outside'",
                "No error in this sentence"
            ),
            correctIndex = 0,
            explanationEn = "After 'didn't', always use 'have', never 'had'!",
            explanationHi = "'Didn't' ke baad hamesha 'have' aata hai, 'had' nahi!",
            tenseCategory = "Past"
        ),
        // 26
        HaveVerbPracticeQuestion(
            id = 26,
            type = HaveVerbPracticeType.FILL_BLANK,
            promptEn = "Did they ___ any difficulty getting the visa?",
            promptHi = "Kya unhe visa milne me koi kathinai hui?",
            options = listOf("had", "have", "has", "having"),
            correctIndex = 1,
            explanationEn = "In a past question with 'Did', the verb is 'have'.",
            explanationHi = "'Did' wale prashna me kriya 'have' hoti hai.",
            tenseCategory = "Past"
        ),
        // 27
        HaveVerbPracticeQuestion(
            id = 27,
            type = HaveVerbPracticeType.SENTENCE_TRANSFORMATION,
            promptEn = "Convert to negative: 'Rahul had a fever yesterday.'",
            promptHi = "Negative me badlein: 'Rahul had a fever yesterday.'",
            options = listOf(
                "Rahul didn't had a fever yesterday.",
                "Rahul didn't have a fever yesterday.",
                "Rahul doesn't have a fever yesterday.",
                "Rahul hadn't a fever yesterday."
            ),
            correctIndex = 1,
            explanationEn = "Past negative is formed with 'didn't have'.",
            explanationHi = "Past negative 'didn't have' se banta hai.",
            tenseCategory = "Past"
        ),
        // 28
        HaveVerbPracticeQuestion(
            id = 28,
            type = HaveVerbPracticeType.DAILY_COMMUNICATION,
            promptEn = "How do you ask a colleague about their weekend on Monday morning?",
            promptHi = "Monday ko colleague se unka weekend kaisa raha, yeh kaise poochenge?",
            options = listOf(
                "Did you have a good weekend?",
                "Had you a good weekend?",
                "Were you having good weekend?",
                "Do you have a good weekend yesterday?"
            ),
            correctIndex = 0,
            explanationEn = "'Did you have a good weekend?' is the natural office greeting.",
            explanationHi = "'Did you have a good weekend?' office me poochne ka aam aur sahi tarika hai.",
            tenseCategory = "Past"
        ),
        // 29
        HaveVerbPracticeQuestion(
            id = 29,
            type = HaveVerbPracticeType.WH_QUESTION,
            promptEn = "Complete: 'Where did you ___ dinner last night?'",
            promptHi = "Prashna pura karein: 'Kal raat aapne dinner kahan kiya tha?'",
            options = listOf("had", "have", "has", "having"),
            correctIndex = 1,
            explanationEn = "After 'did', use the base verb 'have': 'Where did you have...?'",
            explanationHi = "'Did' ke baad verb 'have' aayegi: 'Where did you have...?'",
            tenseCategory = "Past"
        ),
        // 30
        HaveVerbPracticeQuestion(
            id = 30,
            type = HaveVerbPracticeType.FILL_BLANK,
            promptEn = "Next month, she ___ her final medical board exams.",
            promptHi = "Agle mahine uske final medical board exams honge.",
            options = listOf("will has", "will have", "had", "have"),
            correctIndex = 1,
            explanationEn = "For future time ('Next month'), use 'will have'. 'Will has' does not exist.",
            explanationHi = "Bhavishya ke liye 'will have' lagega. 'Will has' kabhi nahi hota.",
            tenseCategory = "Future"
        ),
        // 31
        HaveVerbPracticeQuestion(
            id = 31,
            type = HaveVerbPracticeType.FILL_BLANK,
            promptEn = "I ___ time to meet you tomorrow afternoon.",
            promptHi = "Kal dopehar mere paas aapse milne ka samay hoga.",
            options = listOf("will have", "will has", "had", "am having"),
            correctIndex = 0,
            explanationEn = "Future intention uses 'will have'.",
            explanationHi = "Aane wale samay ke liye 'will have' lagta hai.",
            tenseCategory = "Future"
        ),
        // 32
        HaveVerbPracticeQuestion(
            id = 32,
            type = HaveVerbPracticeType.FILL_BLANK,
            promptEn = "We ___ any classes tomorrow because of Diwali holiday.",
            promptHi = "Diwali ki chhutti ki wajah se kal hamari koi class nahi hogi.",
            options = listOf("won't have", "won't has", "didn't had", "not have"),
            correctIndex = 0,
            explanationEn = "Future negative is 'won't have' (will not have).",
            explanationHi = "Future negative 'won't have' hota hai.",
            tenseCategory = "Future"
        ),
        // 33
        HaveVerbPracticeQuestion(
            id = 33,
            type = HaveVerbPracticeType.FILL_BLANK,
            promptEn = "___ you have any free time this evening for a cup of coffee?",
            promptHi = "Kya aaj shaam aapke paas coffee ke liye thoda free time hoga?",
            options = listOf("Will", "Do", "Are", "Have"),
            correctIndex = 0,
            explanationEn = "Asking about future availability ('this evening'), use 'Will you have...?'",
            explanationHi = "Bhavishya ke samay ke liye 'Will you have...?' lagta hai.",
            tenseCategory = "Future"
        ),
        // 34
        HaveVerbPracticeQuestion(
            id = 34,
            type = HaveVerbPracticeType.VERB_CORRECTION,
            promptEn = "Which sentence correctly uses future have verb?",
            promptHi = "Future have verb ka sahi upayog kis vakya me hai?",
            options = listOf(
                "She will has a new car next week.",
                "She will have a new car next week.",
                "She will having a new car next week.",
                "She wills have a new car next week."
            ),
            correctIndex = 1,
            explanationEn = "Always use 'will have' for all subjects, never 'will has'.",
            explanationHi = "Sabhi subjects ke saath 'will have' hi lagta hai, 'will has' galat hai.",
            tenseCategory = "Future"
        ),
        // 35
        HaveVerbPracticeQuestion(
            id = 35,
            type = HaveVerbPracticeType.DAILY_COMMUNICATION,
            promptEn = "Your friend is going for an exam. What do you say?",
            promptHi = "Aapka dost exam dene ja raha hai. Aap kya kahenge?",
            options = listOf(
                "Have a great day!",
                "Has a good luck!",
                "Had good exam!",
                "Having great time!"
            ),
            correctIndex = 0,
            explanationEn = "'Have a great day!' or 'Have a good exam!' is the standard wish using 'have'.",
            explanationHi = "Shubhkaamna dene ke liye 'Have a great day!' kaha jata hai.",
            tenseCategory = "Daily"
        ),
        // 36
        HaveVerbPracticeQuestion(
            id = 36,
            type = HaveVerbPracticeType.DAILY_COMMUNICATION,
            promptEn = "At a hotel or party, how do you politely tell someone to enjoy their meal?",
            promptHi = "Kisi ko khana enjoy karne ke liye kya kahenge?",
            options = listOf(
                "Have a nice meal!",
                "Has a good food!",
                "Did have your food!",
                "Having delicious meal!"
            ),
            correctIndex = 0,
            explanationEn = "'Have a nice meal!' is the common polite expression.",
            explanationHi = "Vinamrata se 'Have a nice meal!' kaha jata hai.",
            tenseCategory = "Daily"
        ),
        // 37
        HaveVerbPracticeQuestion(
            id = 37,
            type = HaveVerbPracticeType.FILL_BLANK,
            promptEn = "Everyone in our class ___ a student ID card.",
            promptHi = "Hamari class me har kisi ke paas ek student ID card hai.",
            options = listOf("have", "has", "having", "are having"),
            correctIndex = 1,
            explanationEn = "'Everyone' is treated as a singular subject, so it takes 'has'.",
            explanationHi = "'Everyone' ko singular maana jata hai, isliye 'has' aayega.",
            tenseCategory = "Present"
        ),
        // 38
        HaveVerbPracticeQuestion(
            id = 38,
            type = HaveVerbPracticeType.FILL_BLANK,
            promptEn = "Neither of them ___ a valid passport.",
            promptHi = "Unme se kisi ke paas bhi valid passport nahi hai.",
            options = listOf("have", "has", "are having", "were having"),
            correctIndex = 1,
            explanationEn = "'Neither of them' takes singular verb 'has'.",
            explanationHi = "'Neither' ke saath singular verb 'has' lagta hai.",
            tenseCategory = "Present"
        ),
        // 39
        HaveVerbPracticeQuestion(
            id = 39,
            type = HaveVerbPracticeType.FILL_BLANK,
            promptEn = "Both of my sisters ___ black hair.",
            promptHi = "Meri dono behnon ke kale baal hain.",
            options = listOf("has", "have", "is having", "haves"),
            correctIndex = 1,
            explanationEn = "'Both of my sisters' is plural, so it takes 'have'.",
            explanationHi = "'Both' plural subject hai, isliye 'have' lagega.",
            tenseCategory = "Present"
        ),
        // 40
        HaveVerbPracticeQuestion(
            id = 40,
            type = HaveVerbPracticeType.FILL_BLANK,
            promptEn = "Excuse me, ___ you have a minute to talk?",
            promptHi = "Maaf kijiyega, kya aapke paas baat karne ke liye ek minute hai?",
            options = listOf("do", "does", "are", "have"),
            correctIndex = 0,
            explanationEn = "'Do you have a minute...?' is the polite everyday conversational opener.",
            explanationHi = "'Do you have a minute...?' baat shuru karne ka polite tarika hai.",
            tenseCategory = "Present"
        ),
        // 41
        HaveVerbPracticeQuestion(
            id = 41,
            type = HaveVerbPracticeType.WH_QUESTION,
            promptEn = "Complete: 'Why ___ she have so many bags with her?'",
            promptHi = "Prashna pura karein: 'Uske paas itne saare bags kyu hain?'",
            options = listOf("do", "does", "is", "has"),
            correctIndex = 1,
            explanationEn = "With singular subject 'she', use 'does': 'Why does she have...?'",
            explanationHi = "Singular 'she' ke saath 'does' lagta hai: 'Why does she have...?'",
            tenseCategory = "Present"
        ),
        // 42
        HaveVerbPracticeQuestion(
            id = 42,
            type = HaveVerbPracticeType.FILL_BLANK,
            promptEn = "We ___ pizza for lunch yesterday.",
            promptHi = "Humne kal lunch me pizza khaya tha.",
            options = listOf("have", "had", "has", "will have"),
            correctIndex = 1,
            explanationEn = "For yesterday's meal, use 'had'.",
            explanationHi = "Kal ke khane ke liye 'had' aayega.",
            tenseCategory = "Past"
        ),
        // 43
        HaveVerbPracticeQuestion(
            id = 43,
            type = HaveVerbPracticeType.FILL_BLANK,
            promptEn = "She didn't ___ any problem understanding the lesson.",
            promptHi = "Use lesson samajhne me koi pareshani nahi hui.",
            options = listOf("had", "have", "has", "having"),
            correctIndex = 1,
            explanationEn = "After 'didn't', always use 'have'.",
            explanationHi = "'Didn't' ke baad hamesha 'have' aata hai.",
            tenseCategory = "Past"
        ),
        // 44
        HaveVerbPracticeQuestion(
            id = 44,
            type = HaveVerbPracticeType.FILL_BLANK,
            promptEn = "Did Amit ___ a meeting with the manager yesterday?",
            promptHi = "Kya kal Amit ki manager ke saath meeting thi?",
            options = listOf("had", "have", "has", "having"),
            correctIndex = 1,
            explanationEn = "With 'Did', the verb reverts to 'have': 'Did Amit have...?'",
            explanationHi = "'Did' ke saath 'have' ka prayog hota hai.",
            tenseCategory = "Past"
        ),
        // 45
        HaveVerbPracticeQuestion(
            id = 45,
            type = HaveVerbPracticeType.SENTENCE_TRANSFORMATION,
            promptEn = "Change to past: 'I have a sore throat.'",
            promptHi = "Past me badlein: 'I have a sore throat.'",
            options = listOf(
                "I has a sore throat.",
                "I had a sore throat.",
                "I was having sore throat.",
                "I did have sore throat."
            ),
            correctIndex = 1,
            explanationEn = "The past tense of 'have' is 'had'.",
            explanationHi = "'Have' ka past roop 'had' hota hai.",
            tenseCategory = "Past"
        ),
        // 46
        HaveVerbPracticeQuestion(
            id = 46,
            type = HaveVerbPracticeType.SENTENCE_TRANSFORMATION,
            promptEn = "Change to future: 'She has a test today.'",
            promptHi = "Future me badlein: 'She has a test today.'",
            options = listOf(
                "She will has a test tomorrow.",
                "She will have a test tomorrow.",
                "She is having test tomorrow.",
                "She would have test tomorrow."
            ),
            correctIndex = 1,
            explanationEn = "The future tense is 'will have'.",
            explanationHi = "Future tense me 'will have' lagta hai.",
            tenseCategory = "Future"
        ),
        // 47
        HaveVerbPracticeQuestion(
            id = 47,
            type = HaveVerbPracticeType.FILL_BLANK,
            promptEn = "Tomorrow at 7 PM, they ___ dinner with their grandparents.",
            promptHi = "Kal shaam 7 baje ve apne dada-dadi ke saath dinner karenge.",
            options = listOf("will have", "will has", "had", "have had"),
            correctIndex = 0,
            explanationEn = "For scheduled future dinner, use 'will have'.",
            explanationHi = "Bhavishya ke dinner ke liye 'will have' lagta hai.",
            tenseCategory = "Future"
        ),
        // 48
        HaveVerbPracticeQuestion(
            id = 48,
            type = HaveVerbPracticeType.SHORT_ANSWER,
            promptEn = "'Did you have enough time to finish the exam?' - 'No, I ___.'",
            promptHi = "Short negative answer pura karein:",
            options = listOf("didn't", "don't", "hadn't", "wasn't"),
            correctIndex = 0,
            explanationEn = "Short negative answer to 'Did you...?' is 'No, I didn't'.",
            explanationHi = "'Did you...?' ka chhota negative uttar 'No, I didn't' hota hai.",
            tenseCategory = "Past"
        ),
        // 49
        HaveVerbPracticeQuestion(
            id = 49,
            type = HaveVerbPracticeType.FILL_BLANK,
            promptEn = "Our city ___ three major railway stations.",
            promptHi = "Hamare shahar me teen bade railway stations hain.",
            options = listOf("have", "has", "is having", "haves"),
            correctIndex = 1,
            explanationEn = "'Our city' is singular (it), so it takes 'has'.",
            explanationHi = "'Our city' singular hai, isliye 'has' aayega.",
            tenseCategory = "Present"
        ),
        // 50
        HaveVerbPracticeQuestion(
            id = 50,
            type = HaveVerbPracticeType.FILL_BLANK,
            promptEn = "Do these apartments ___ 24-hour water supply?",
            promptHi = "Kya in flats me 24 ghante paani ki suvidha hai?",
            options = listOf("has", "have", "had", "having"),
            correctIndex = 1,
            explanationEn = "Subject 'these apartments' is plural, and after 'Do' we use 'have'.",
            explanationHi = "Plural subject aur 'Do' ke baad 'have' lagta hai.",
            tenseCategory = "Present"
        ),
        // 51
        HaveVerbPracticeQuestion(
            id = 51,
            type = HaveVerbPracticeType.VERB_CORRECTION,
            promptEn = "Identify the correct negative sentence:",
            promptHi = "Sahi negative vakya pehchanein:",
            options = listOf(
                "We don't have enough sugar for tea.",
                "We doesn't have enough sugar for tea.",
                "We haven't enough sugar for tea.",
                "We don't has enough sugar for tea."
            ),
            correctIndex = 0,
            explanationEn = "With 'We', use 'don't have': 'We don't have enough sugar'.",
            explanationHi = "'We' ke saath 'don't have' lagta hai.",
            tenseCategory = "Present"
        ),
        // 52
        HaveVerbPracticeQuestion(
            id = 52,
            type = HaveVerbPracticeType.DAILY_COMMUNICATION,
            promptEn = "How do you ask a friend if they have any plans for tonight?",
            promptHi = "Dost se aaj raat ka plan poochne ka sahi vakya kya hai?",
            options = listOf(
                "Do you have any plans for tonight?",
                "Are you have plans tonight?",
                "Has you any plan tonight?",
                "Do you has plans tonight?"
            ),
            correctIndex = 0,
            explanationEn = "'Do you have any plans for tonight?' is the natural everyday conversational question.",
            explanationHi = "'Do you have any plans for tonight?' baat-cheet ka bilkul sahi aur natural vakya hai.",
            tenseCategory = "Present"
        ),
        // 53
        HaveVerbPracticeQuestion(
            id = 53,
            type = HaveVerbPracticeType.FILL_BLANK,
            promptEn = "I'm feeling much better today. I don't ___ any fever now.",
            promptHi = "Mai aaj behtar mehsoos kar raha hoon. Ab mujhe bukhaar nahi hai.",
            options = listOf("has", "have", "had", "having"),
            correctIndex = 1,
            explanationEn = "After 'don't', use base form 'have'.",
            explanationHi = "'Don't' ke baad 'have' lagta hai.",
            tenseCategory = "Present"
        ),
        // 54
        HaveVerbPracticeQuestion(
            id = 54,
            type = HaveVerbPracticeType.WH_QUESTION,
            promptEn = "Complete: 'When will they ___ their result?'",
            promptHi = "Prashna pura karein: 'Unka result kab aayega?'",
            options = listOf("have", "has", "had", "having"),
            correctIndex = 0,
            explanationEn = "After modal 'will', always use base form 'have'.",
            explanationHi = "'Will' ke baad hamesha base form 'have' aati hai.",
            tenseCategory = "Future"
        ),
        // 55
        HaveVerbPracticeQuestion(
            id = 55,
            type = HaveVerbPracticeType.DAILY_COMMUNICATION,
            promptEn = "Someone offers you tea, but you just had some. How do you politely decline?",
            promptHi = "Kisi ne chai offer ki par aap abhi pee chuke hain. Vinamrata se kya kahenge?",
            options = listOf(
                "No thanks, I just had a cup of tea.",
                "No thanks, I just have a cup of tea.",
                "No thanks, I am having tea before.",
                "No thanks, I had tea now."
            ),
            correctIndex = 0,
            explanationEn = "'I just had a cup of tea' refers to an action completed moments ago.",
            explanationHi = "Abhi-abhi hue karya ke liye 'I just had...' ka prayog hota hai.",
            tenseCategory = "Past"
        ),
        // 56
        HaveVerbPracticeQuestion(
            id = 56,
            type = HaveVerbPracticeType.FILL_BLANK,
            promptEn = "Pooja and Sneha ___ tickets for the Arijit Singh concert.",
            promptHi = "Pooja aur Sneha ke paas Arijit Singh concert ke tickets hain.",
            options = listOf("has", "have", "is having", "haves"),
            correctIndex = 1,
            explanationEn = "Two people joined by 'and' form a plural subject, requiring 'have'.",
            explanationHi = "'Pooja and Sneha' plural subject hai, isliye 'have' lagega.",
            tenseCategory = "Present"
        )
    )

    fun getRandomPracticeQuestions(count: Int = 10): List<HaveVerbPracticeQuestion> {
        return practiceBank.shuffled().take(count)
    }
}
