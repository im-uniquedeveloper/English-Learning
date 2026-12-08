package com.example.englishapp.data

enum class SVAPracticeType(val labelEn: String, val labelHi: String) {
    FILL_BLANK("Fill in the Blank", "khalee jagah bhren"),
    CHOOSE_VERB("Choose Correct Verb", "sahi kriya roop chunen"),
    ERROR_CORRECTION("Find Correct Sentence", "sahi vaky pahchanen"),
    DAILY_COMMUNICATION("Daily Q&A", "dainik batcheet")
}

data class SVAPracticeQuestion(
    val id: Int,
    val type: SVAPracticeType,
    val promptEn: String,
    val promptHi: String,
    val contextSentence: String? = null,
    val options: List<String>,
    val correctIndex: Int,
    val explanationEn: String,
    val explanationHi: String,
    val ruleCategory: String // "Singular vs Plural", "Indefinite Pronouns", "Compound Subjects", "Confusing Nouns", "Collective Nouns"
)

data class SVAExampleItem(
    val english: String,
    val hindi: String,
    val category: String,
    val highlightWord: String
)

data class SVADialogueItem(
    val question: String,
    val answer: String,
    val questionHi: String,
    val answerHi: String,
    val ruleCategory: String
)

data class SVARuleSection(
    val ruleNumber: Int,
    val ruleTitleEn: String,
    val ruleTitleHi: String,
    val shortNoteEn: String,
    val shortNoteHi: String,
    val goldenTipEn: String,
    val goldenTipHi: String,
    val chartRows: List<Pair<String, String>>,
    val examples: List<Pair<String, String>>
)

object SubjectVerbAgreementRepository {

    // -----------------------------------------------------------------
    // PART A: 6 CORE SVA RULES WITH CHARTS & SIMPLE EXPLANATIONS
    // -----------------------------------------------------------------

    val rulesList = listOf(
        // Rule 1: The Fundamental Rule (Singular vs Plural)
        SVARuleSection(
            ruleNumber = 1,
            ruleTitleEn = "1. The Golden Rule: Singular Subject = Singular Verb",
            ruleTitleHi = "1. mool niyam: ekavachan karta = ekavachan kriya, bhuvachan karta = bhuvachan kriya",
            shortNoteEn = "A singular subject takes a singular verb (verbs ending in -s or -es in simple present, or is/was/has/does). A plural subject takes a plural verb (base form of verb, or are/were/have/do).",
            shortNoteHi = "Agar Subject ekvachan (singular) hai toh Verb bhi singular hogi (present simple me verb me s/es lagta hai, jaise plays, reads, is, was, has, does). Agar Subject bahuvachan (plural) hai toh Verb me s/es nahi lagta (base form, jaise play, read, are, were, have, do).",
            goldenTipEn = "Golden Rule: Nouns become plural by adding -s (boy → boys), but Verbs become SINGULAR by adding -s (he plays, she speaks)! 'I' and 'You' are special: 'I' takes am/was/have/do/write; 'You' always takes plural verbs (are/were/have/do/write).",
            goldenTipHi = "Golden Tip: Noun me 's' lagane se wo plural banta hai (cat → cats), par Verb me 's' lagane se wo singular banti hai (he runs, she writes)! 'I' aur 'You' ke niyam dhyan rakhein: 'You' ke sath hamesha plural verb aati hai.",
            chartRows = listOf(
                "He / She / It / One Person" to "is, was, has, does, plays, writes",
                "We / They / Plural Nouns" to "are, were, have, do, play, write",
                "I (First Person)" to "am, was, have, do, play, write",
                "You (Singular & Plural)" to "are, were, have, do, play, write",
                "The boy (Singular)" to "plays football every evening",
                "The boys (Plural)" to "play football every evening"
            ),
            examples = listOf(
                "My brother lives in Mumbai." to "Mera bhai Mumbai me rehta hai. ('brother' is singular → 'lives')",
                "My brothers live in Mumbai." to "Mere bhai Mumbai me rehte hain. ('brothers' is plural → 'live')",
                "The teacher is explaining the lesson." to "Shikshak paath samjha rahe hain. ('teacher' is singular → 'is')",
                "The students are listening quietly." to "Chhatra shanti se sun rahe hain. ('students' is plural → 'are')"
            )
        ),

        // Rule 2: Subjects Joined by "AND" vs "OR / NOR"
        SVARuleSection(
            ruleNumber = 2,
            ruleTitleEn = "2. Compound Subjects ('And' vs 'Or / Nor')",
            ruleTitleHi = "2. 'And' aur 'Or / Nor' se jude subjects",
            shortNoteEn = "Two subjects joined by 'and' usually make a plural subject and take a plural verb. BUT when subjects are joined by 'or', 'nor', 'either...or', or 'neither...nor', the verb agrees with the subject CLOSEST to it (Proximity Rule).",
            shortNoteHi = "Jab do subjects 'and' se judte hain, toh wo aamtaur par plural ban jate hain aur plural verb lete hain. Par jab 'or', 'nor', 'either...or' ya 'neither...nor' ho, toh verb apne sabse paas wale subject ke anusaar aati hai.",
            goldenTipEn = "Golden Rule: With 'and' → Plural (Rohan and Mohan ARE friends). With 'or / nor' → Look at the nearest subject: 'Either Rohan or his friends ARE coming', but 'Either his friends or Rohan IS coming'. Also note: Bread and butter IS my favorite breakfast (treated as one single meal idea!).",
            goldenTipHi = "Golden Rule: 'And' ke sath aamtaur par Plural (Rohan and Mohan are). 'Or / Nor' me verb ke sabse paas wala karta dekhein: 'Neither Rohan nor his friends ARE' vs 'Neither his friends nor Rohan IS'.",
            chartRows = listOf(
                "Subject 1 AND Subject 2" to "Plural Verb  (Rohan and Amit ARE ready)",
                "Either A OR B (B is plural)" to "Plural Verb  (Either Amit or his friends ARE coming)",
                "Either A OR B (B is singular)" to "Singular Verb  (Either his friends or Amit IS coming)",
                "Neither A NOR B (B is plural)" to "Plural Verb  (Neither he nor they HAVE tickets)",
                "Neither A NOR B (B is singular)" to "Singular Verb  (Neither they nor he HAS tickets)",
                "Single Food / Concept Pair" to "Singular Verb  (Bread and butter IS a simple breakfast)"
            ),
            examples = listOf(
                "Rohan and Priya work at Google." to "Rohan aur Priya Google me kaam karte hain. ('and' → plural 'work')",
                "Either the manager or the assistants are responsible." to "Ya toh manager ya sahayak zimmedar hain. ('assistants' is nearest → 'are')",
                "Neither the students nor the teacher was present." to "Na chhatra aur na shikshak upasthit the. ('teacher' is nearest → 'was')",
                "Rajma and chawal is my comfort food." to "Rajma chawal mera pasandeeda khana hai. (one combined dish → 'is')"
            )
        ),

        // Rule 3: Indefinite Pronouns (Everyone, Nobody, Each, Either, Neither)
        SVARuleSection(
            ruleNumber = 3,
            ruleTitleEn = "3. Indefinite Pronouns are ALWAYS Singular",
            ruleTitleHi = "3. Everyone, Nobody, Each, Neither hamesha Singular hote hain",
            shortNoteEn = "Words like everyone, everybody, someone, somebody, anyone, anybody, no one, nobody, each, either, and neither refer to individuals one by one, so they ALWAYS take a singular verb.",
            shortNoteHi = "Everyone, everybody, someone, nobody, each, neither jaisi shabdon ka matlab har ek vyakti alag-alag hota hai, isliye inke sath HAMESHA ekvachan (singular) verb aati hai (is, was, has, does, plays).",
            goldenTipEn = "Golden Rule: Never say 'Everyone are happy'! Say 'Everyone IS happy'. Even though 'everyone' refers to a group of people, grammatically it is 100% singular. Similarly: 'Each of the boys HAS a bicycle' (not have).",
            goldenTipHi = "Golden Rule: Kabhi 'Everyone are' mat bolein! Hamesha 'Everyone is' bolna chahiye. 'Each of the students HAS' hota hai, kyonki mukhyakarta 'Each' (ek) hai, na ki students.",
            chartRows = listOf(
                "Everyone / Everybody" to "is / was / has / works  (e.g., Everyone is ready)",
                "Someone / Somebody" to "is / was / has / knows  (e.g., Somebody has my pen)",
                "Anyone / Anybody" to "is / was / has / wants  (e.g., Does anyone have a question?)",
                "No one / Nobody" to "is / was / has / likes  (e.g., Nobody knows the answer)",
                "Each / Every" to "is / was / has / reads  (e.g., Each student has a badge)",
                "Either of / Neither of" to "is / was / has / lives  (e.g., Neither of them is guilty)"
            ),
            examples = listOf(
                "Everyone in the hall was clapping loudly." to "Hall me har koi zor se taliyaan baja raha tha. ('everyone' → 'was')",
                "Each of the answers is correct." to "Uttaron me se har ek sahi hai. ('Each' is singular → 'is')",
                "Neither of my brothers lives in Delhi." to "Mere bhaiyon me se koi bhi Delhi me nahi rehta. ('Neither' → 'lives')",
                "Does anyone have an extra pen?" to "Kya kisi ke paas extra pen hai? ('anyone' → 'Does... have')"
            )
        ),

        // Rule 4: Confusing Words (News, Mathematics, People, Police, Children)
        SVARuleSection(
            ruleNumber = 4,
            ruleTitleEn = "4. Confusing Singular & Plural Nouns",
            ruleTitleHi = "4. Bhramit karne wale Nouns (News, Police, People, Maths)",
            shortNoteEn = "Some nouns look plural because they end in '-s', but are SINGULAR in meaning (News, Mathematics, Physics, Politics). Other nouns don't end in '-s', but are always PLURAL (Police, People, Children, Cattle, Men, Women).",
            shortNoteHi = "Kuch shabdon ke aakhir me 's' hota hai par wo ekvachan (singular) hote hain (News, Mathematics, Physics). Wahi dusri taraf kuch shabdon me 's' nahi hota par wo bahuvachan (plural) hote hain (Police, People, Children, Feet).",
            goldenTipEn = "Golden Rule: 'The news is good' (singular), 'Mathematics is easy' (singular). But 'The police are coming' (plural!), 'The people are waiting' (plural!), and 'The children are playing' (plural!). Never say 'police is' or 'people is'!",
            goldenTipHi = "Golden Rule: 'The news is' (ekvachan), 'Physics is' (ekvachan). Par 'Police are' (bahuvachan!), 'People are' (bahuvachan!), 'Children are' (bahuvachan!). 'Police is' bolna common mistake hai.",
            chartRows = listOf(
                "News, Information, Advice" to "Singular  (The news IS shocking / His advice WAS helpful)",
                "Mathematics, Physics, Civics" to "Singular  (Mathematics IS my favorite subject)",
                "Police, People, Cattle" to "Plural  (The police ARE investigating / People ARE kind)",
                "Children, Men, Women, Feet" to "Plural  (The children ARE asleep / Men ARE working)",
                "Scissors, Pants, Glasses, Trousers" to "Plural  (These scissors ARE sharp / My glasses ARE new)",
                "A pair of scissors / glasses" to "Singular  (A pair of scissors IS on the table)"
            ),
            examples = listOf(
                "The news about the storm is true." to "Toofan ki khabar sach hai. ('news' is singular → 'is')",
                "The police are patrolling the street tonight." to "Police aaj raat gali me gashth laga rahi hai. ('police' is plural → 'are')",
                "Mathematics requires regular daily practice." to "Ganit me rozana abhyas ki zaroorat hoti hai. ('mathematics' → 'requires')",
                "The children were playing hide and seek in the park." to "Bachhe park me aankh-micholi khel rahe the. ('children' is plural → 'were')"
            )
        ),

        // Rule 5: Collective Nouns (Team, Family, Class, Committee)
        SVARuleSection(
            ruleNumber = 5,
            ruleTitleEn = "5. Collective Nouns (Team, Family, Crowd, Class)",
            ruleTitleHi = "5. Collective Nouns (Samuhik sangya - Team, Family, Class)",
            shortNoteEn = "A collective noun names a group of people or things acting together as one single unit (team, family, class, audience, jury, crowd). In general everyday English, it takes a SINGULAR verb.",
            shortNoteHi = "Jab koi group ya samuh ek ikai (single unit) ke roop me kaam karta hai (jaise hamari team, mera parivaar, class, crowd), toh aam bolchaal me uske sath Singular verb (is, has, was) aati hai.",
            goldenTipEn = "Golden Rule: 'My family is very supportive' (family = 1 unit). 'The Indian team has won the match' (team = 1 unit). If individual members act separately with disagreement, British English sometimes uses plural, but standard beginner usage treats them as singular.",
            goldenTipHi = "Golden Rule: 'My family is' (poora parivar ek unit), 'The team is playing well' (team ek sath khel rahi hai). Aam English me inke sath singular verb hi lagti hai.",
            chartRows = listOf(
                "My family" to "is / has / lives  (e.g., My family is supportive)",
                "The team" to "is / has / plays  (e.g., The team is practicing now)",
                "The class" to "is / was / has  (e.g., The class is very quiet today)",
                "The committee" to "has / decides  (e.g., The committee has approved the plan)",
                "The audience" to "is / was / enjoys  (e.g., The audience was cheering loudly)",
                "The crowd" to "is / was / gathers  (e.g., A huge crowd is outside the stadium)"
            ),
            examples = listOf(
                "The cricket team is traveling to London tomorrow." to "Cricket team kal London ja rahi hai. ('team' as a unit → 'is')",
                "My family lives in Chandigarh." to "Mera parivaar Chandigarh me rehta hai. ('family' as a unit → 'lives')",
                "The jury has reached an unanimous verdict." to "Jury ne sarvasammati se faisla suna diya hai. ('jury' → 'has')",
                "The audience was amazed by the magician's trick." to "Darshak jaadugar ke kartab se hairaan the. ('audience' → 'was')"
            )
        ),

        // Rule 6: Prepositional Interrupters & Distance / Money / Time Units
        SVARuleSection(
            ruleNumber = 6,
            ruleTitleEn = "6. Interrupters & Measurement Units",
            ruleTitleHi = "6. Beech me aane wale shabdon ka niyam aur Map-Taul/Rupaye",
            shortNoteEn = "1. Words that come between the subject and verb (like 'of', 'with', 'as well as', 'in') do NOT change the subject! 2. Units of distance, money, periods of time, and measurements take a SINGULAR verb when thought of as a single total amount.",
            shortNoteHi = "1. Subject aur Verb ke beech me agar koi prepositional phrase ho (jaise 'of these apples', 'along with his friends'), toh mukhyakarta nahi badalta! 2. Doori, paise, samay aur wazan jab ek kul maatra (single total) bante hain, toh singular verb lagti hai.",
            goldenTipEn = "Golden Rule: 'The box of mangoes IS sweet' (subject is 'box', not 'mangoes'!). 'Ten kilometers IS a long distance' (one total distance). 'Fifty thousand rupees IS a lot of money' (one total sum).",
            goldenTipHi = "Golden Rule: 'The box of mangoes is fresh' (karta 'box' hai, mangoes nahi!). 'Ten kilometers is a long walk' (poori doori ek hai, isliye 'is'). 'Five hundred rupees is not enough' (kul rashi ek hai).",
            chartRows = listOf(
                "The box of chocolates" to "is sweet  (Subject is 'box', singular!)",
                "The quality of these apples" to "is high  (Subject is 'quality', singular!)",
                "The teacher, along with the students," to "is coming  (Subject is 'teacher', singular!)",
                "Ten kilometers" to "is a long walk  (Single unit of distance)",
                "Fifty thousand rupees" to "is a large sum  (Single unit of money)",
                "Three years" to "is a long time to wait  (Single period of time)"
            ),
            examples = listOf(
                "The smell of these fresh flowers is wonderful." to "In taze phoolon ki khushbu lajawab hai. (subject 'smell' is singular → 'is')",
                "The captain, along with his players, was rewarded." to "Kaptan ko uske khiladiyon ke sath sammanit kiya gaya. (subject 'captain' → 'was')",
                "Five hundred rupees is enough for lunch today." to "Aaj lunch ke liye paanch sau rupaye kaafi hain. (single amount → 'is')",
                "Two hours is not enough time to finish this exam." to "Is exam ko poora karne ke liye do ghante kaafi nahi hain. (single period → 'is')"
            )
        )
    )

    // -----------------------------------------------------------------
    // PART B: REAL-LIFE EXAMPLES & SHORT CONVERSATIONAL DIALOGUES
    // -----------------------------------------------------------------

    val examplesList = listOf(
        // Basic Singular vs Plural
        SVAExampleItem(
            english = "My father works in a nationalized bank.",
            hindi = "Mere pitaji ek rashtriya bank me kaam karte hain.",
            category = "Basic Singular/Plural",
            highlightWord = "works"
        ),
        SVAExampleItem(
            english = "Both of my brothers work from home on Fridays.",
            hindi = "Mere dono bhai shukrawaar ko ghar se kaam karte hain.",
            category = "Basic Singular/Plural",
            highlightWord = "work"
        ),
        SVAExampleItem(
            english = "The baby sleeps peacefully in the afternoon.",
            hindi = "Bachha dopehar me shanti se sota hai.",
            category = "Basic Singular/Plural",
            highlightWord = "sleeps"
        ),
        SVAExampleItem(
            english = "Babies need extra care and gentle attention.",
            hindi = "Bachhon ko khaas dekhbhal aur sneh ki zaroorat hoti hai.",
            category = "Basic Singular/Plural",
            highlightWord = "need"
        ),
        SVAExampleItem(
            english = "She speaks fluent English and conversational French.",
            hindi = "Wo dharaprvaah English aur baat-cheet wali French bolti hai.",
            category = "Basic Singular/Plural",
            highlightWord = "speaks"
        ),

        // Indefinite Pronouns
        SVAExampleItem(
            english = "Everyone in the office wants this project to succeed.",
            hindi = "Office me har koi chahta hai ki yeh project kamiyab ho.",
            category = "Indefinite Pronouns",
            highlightWord = "wants"
        ),
        SVAExampleItem(
            english = "Each of the candidates has a scheduled interview slot.",
            hindi = "Umeedwaron me se har ek ka nirdharit interview slot hai.",
            category = "Indefinite Pronouns",
            highlightWord = "has"
        ),
        SVAExampleItem(
            english = "Nobody knows where the spare office keys are kept.",
            hindi = "Kisi ko nahi pata ki office ki extra chabiyaan kahan rakhi hain.",
            category = "Indefinite Pronouns",
            highlightWord = "knows"
        ),
        SVAExampleItem(
            english = "Neither of the two phones is working right now.",
            hindi = "Dono phones me se koi bhi abhi kaam nahi kar raha hai.",
            category = "Indefinite Pronouns",
            highlightWord = "is"
        ),

        // Confusing Nouns (Police, People, News, Maths)
        SVAExampleItem(
            english = "The news about the metro expansion was announced today.",
            hindi = "Metro vistar ke baare me khabar aaj ghoshit ki gayi.",
            category = "Confusing Nouns",
            highlightWord = "was"
        ),
        SVAExampleItem(
            english = "The police are verifying CCTV footage of the street.",
            hindi = "Police sadak ke CCTV footage ki jaanch kar rahi hai.",
            category = "Confusing Nouns",
            highlightWord = "are"
        ),
        SVAExampleItem(
            english = "People are waiting patiently in the passport line.",
            hindi = "Log passport line me shanti se intezar kar rahe hain.",
            category = "Confusing Nouns",
            highlightWord = "are"
        ),
        SVAExampleItem(
            english = "Physics is a challenging subject for many students.",
            hindi = "Bhotiki (Physics) kai chhatron ke liye chunautipurna vishay hai.",
            category = "Confusing Nouns",
            highlightWord = "is"
        ),
        SVAExampleItem(
            english = "These scissors are too blunt to cut cardboard.",
            hindi = "Yeh kainchi cardboard kaatne ke liye bohot dhaar-heen hai.",
            category = "Confusing Nouns",
            highlightWord = "are"
        ),

        // Compound Subjects & Prepositions
        SVAExampleItem(
            english = "Rohan and his sister attend the same coaching institute.",
            hindi = "Rohan aur uski behen ek hi coaching institute jaate hain.",
            category = "Compound Subjects",
            highlightWord = "attend"
        ),
        SVAExampleItem(
            english = "Either Amit or his brothers are bringing the sound system.",
            hindi = "Ya toh Amit ya uske bhai sound system la rahe hain.",
            category = "Compound Subjects",
            highlightWord = "are"
        ),
        SVAExampleItem(
            english = "The quality of these cotton shirts is outstanding.",
            hindi = "In sooti shirts ki quality behtareen hai.",
            category = "Interrupters",
            highlightWord = "is"
        ),
        SVAExampleItem(
            english = "Ten kilometers is a convenient commute on the metro.",
            hindi = "Metro se das kilometer ka safar suvidhajanak hota hai.",
            category = "Measurements",
            highlightWord = "is"
        )
    )

    val basicExamples get() = examplesList.filter { it.category == "Basic Singular/Plural" }
    val pronounExamples get() = examplesList.filter { it.category == "Indefinite Pronouns" }
    val confusingExamples get() = examplesList.filter { it.category == "Confusing Nouns" }
    val compoundExamples get() = examplesList.filter { it.category == "Compound Subjects" || it.category == "Interrupters" || it.category == "Measurements" }

    val dialoguesList = listOf(
        SVADialogueItem(
            question = "Does everyone have their train ticket ready?",
            answer = "Yes, everyone is holding their confirmed ticket.",
            questionHi = "Kya sabhi ke paas unka train ticket taiyar hai?",
            answerHi = "Haan, sabhi ne apna confirm ticket hath me liya hua hai.",
            ruleCategory = "Everyone is"
        ),
        SVADialogueItem(
            question = "Where are the children playing right now?",
            answer = "The children are playing badminton in the courtyard.",
            questionHi = "Bachhe abhi kahan khel rahe hain?",
            answerHi = "Bachhe aangan me badminton khel rahe hain.",
            ruleCategory = "Children are"
        ),
        SVADialogueItem(
            question = "Why are the police standing near the main gate?",
            answer = "The police are managing the VIP traffic route.",
            questionHi = "Police mukhya dwar ke paas kyu khadi hai?",
            answerHi = "Police VIP traffic route ka prabandhan kar rahi hai.",
            ruleCategory = "Police are"
        ),
        SVADialogueItem(
            question = "Is the news about tomorrow's holiday true?",
            answer = "Yes, the news is completely true. School is closed.",
            questionHi = "Kya kal ki chhutti ki khabar sach hai?",
            answerHi = "Haan, khabar poori tarah sach hai. School band hai.",
            ruleCategory = "News is"
        ),
        SVADialogueItem(
            question = "Do your parents live with you in Gurgaon?",
            answer = "No, my parents live in our ancestral home in Jaipur.",
            questionHi = "Kya aapke mata-pita aapke sath Gurgaon me rehte hain?",
            answerHi = "Nahi, mere mata-pita Jaipur ke paitrik ghar me rehte hain.",
            ruleCategory = "Parents live"
        ),
        SVADialogueItem(
            question = "Which of these two shirts fits me better?",
            answer = "Neither of them fits properly; try a smaller size.",
            questionHi = "In dono shirts me se kaun si mujh par zyada achhi lagti hai?",
            answerHi = "Dono me se koi bhi theek se fit nahi baithti; chhota size dekhein.",
            ruleCategory = "Neither fits"
        ),
        SVADialogueItem(
            question = "Is fifty thousand rupees enough for this laptop?",
            answer = "Yes, fifty thousand rupees is more than enough for everyday use.",
            questionHi = "Kya is laptop ke liye 50,000 rupaye kaafi hain?",
            answerHi = "Haan, rozmarra ke upayog ke liye 50,000 rupaye kaafi se zyada hain.",
            ruleCategory = "Money is"
        ),
        SVADialogueItem(
            question = "Has the committee made any final decision?",
            answer = "Yes, the committee has unanimously approved the budget.",
            questionHi = "Kya committee ne koi aakhri faisla liya hai?",
            answerHi = "Haan, committee ne sarvasammati se budget pass kiya hai.",
            ruleCategory = "Committee has"
        )
    )

    // -----------------------------------------------------------------
    // PART C: 56 DAILY COMMUNICATION PRACTICE QUESTIONS BANK
    // -----------------------------------------------------------------

    val practiceBank = listOf(
        // 1
        SVAPracticeQuestion(
            id = 1,
            type = SVAPracticeType.FILL_BLANK,
            promptEn = "My brother ___ in an IT firm in Bengaluru.",
            promptHi = "Mera bhai Bengaluru ki ek IT company me kaam karta hai.",
            options = listOf("work", "works", "working", "are working"),
            correctIndex = 1,
            explanationEn = "'My brother' is a singular subject (he), so the verb in present simple takes -s: 'works'.",
            explanationHi = "'My brother' ekvachan (singular) karta hai, isliye verb me 's' lagega: 'works'.",
            ruleCategory = "Singular vs Plural"
        ),
        // 2
        SVAPracticeQuestion(
            id = 2,
            type = SVAPracticeType.FILL_BLANK,
            promptEn = "Both of my brothers ___ software developers.",
            promptHi = "Mere dono bhai software developers hain.",
            options = listOf("is", "are", "was", "am"),
            correctIndex = 1,
            explanationEn = "'Both of my brothers' is a plural subject (they), so it takes 'are'.",
            explanationHi = "'Both of my brothers' bahuvachan (plural) hai, isliye 'are' aayega.",
            ruleCategory = "Singular vs Plural"
        ),
        // 3
        SVAPracticeQuestion(
            id = 3,
            type = SVAPracticeType.FILL_BLANK,
            promptEn = "Everyone in our office ___ very friendly and helpful.",
            promptHi = "Hamare office me har koi bohot milansar aur madadgaar hai.",
            options = listOf("is", "are", "were", "have"),
            correctIndex = 0,
            explanationEn = "'Everyone' is an indefinite pronoun and is always treated as singular. Use 'is'.",
            explanationHi = "'Everyone' hamesha singular hota hai, isliye 'is' lagega ('Everyone are' galat hai).",
            ruleCategory = "Indefinite Pronouns"
        ),
        // 4
        SVAPracticeQuestion(
            id = 4,
            type = SVAPracticeType.FILL_BLANK,
            promptEn = "The police ___ investigating the traffic accident near the flyover.",
            promptHi = "Police flyover ke paas hue traffic haadse ki jaanch kar rahi hai.",
            options = listOf("is", "are", "was", "has"),
            correctIndex = 1,
            explanationEn = "'Police' is always plural in English and takes plural verbs ('are', 'were').",
            explanationHi = "'Police' ko English me hamesha plural maana jata hai, isliye 'are' lagega.",
            ruleCategory = "Confusing Nouns"
        ),
        // 5
        SVAPracticeQuestion(
            id = 5,
            type = SVAPracticeType.FILL_BLANK,
            promptEn = "The news about the sudden train delay ___ shocking to all passengers.",
            promptHi = "Train ki achanak deri ki khabar sabhi yatriyon ke liye aashcharyajanak thi.",
            options = listOf("were", "was", "are", "have been"),
            correctIndex = 1,
            explanationEn = "'News' ends in -s but is strictly singular in English. Use 'was'.",
            explanationHi = "'News' ke aakhir me 's' hota hai par yeh ekvachan hai. Isliye 'was' aayega.",
            ruleCategory = "Confusing Nouns"
        ),
        // 6
        SVAPracticeQuestion(
            id = 6,
            type = SVAPracticeType.CHOOSE_VERB,
            promptEn = "Each of the students ___ received an official certificate.",
            promptHi = "Chhatron me se har ek ko official certificate mila hai.",
            options = listOf("have", "has", "are", "were"),
            correctIndex = 1,
            explanationEn = "'Each' is the singular subject, so it takes 'has' (not 'have').",
            explanationHi = "Yahan mukhyakarta 'Each' (har ek) hai jo singular hai, isliye 'has' aayega.",
            ruleCategory = "Indefinite Pronouns"
        ),
        // 7
        SVAPracticeQuestion(
            id = 7,
            type = SVAPracticeType.FILL_BLANK,
            promptEn = "Rohan and Priya ___ English every evening together.",
            promptHi = "Rohan aur Priya har shaam ek sath English ka abhyas karte hain.",
            options = listOf("practices", "practice", "is practicing", "practicing"),
            correctIndex = 1,
            explanationEn = "Two subjects joined by 'and' form a plural subject, so use the base verb 'practice'.",
            explanationHi = "'And' se jude do vyakti plural bante hain, isliye base verb 'practice' aayega.",
            ruleCategory = "Compound Subjects"
        ),
        // 8
        SVAPracticeQuestion(
            id = 8,
            type = SVAPracticeType.FILL_BLANK,
            promptEn = "Neither of the two candidates ___ suitable for this managerial role.",
            promptHi = "Dono umeedwaron me se koi bhi is manager post ke liye upyukt nahi hai.",
            options = listOf("is", "are", "were", "have"),
            correctIndex = 0,
            explanationEn = "'Neither' of two takes a singular verb: 'is'.",
            explanationHi = "'Neither of' ke sath singular verb 'is' lagti hai.",
            ruleCategory = "Indefinite Pronouns"
        ),
        // 9
        SVAPracticeQuestion(
            id = 9,
            type = SVAPracticeType.FILL_BLANK,
            promptEn = "The children ___ playing quietly on the swings in the park.",
            promptHi = "Bachhe park me jhoolon par shanti se khel rahe hain.",
            options = listOf("is", "are", "was", "has"),
            correctIndex = 1,
            explanationEn = "'Children' is the plural form of 'child', so it takes 'are'.",
            explanationHi = "'Children' plural shabd hai (child ka bahuvachan), isliye 'are' lagega.",
            ruleCategory = "Confusing Nouns"
        ),
        // 10
        SVAPracticeQuestion(
            id = 10,
            type = SVAPracticeType.FILL_BLANK,
            promptEn = "Ten kilometers ___ not a very long distance by car.",
            promptHi = "Car se das kilometer koi bohot lambi doori nahi hai.",
            options = listOf("is", "are", "were", "have"),
            correctIndex = 0,
            explanationEn = "Units of total distance ('Ten kilometers') are treated as a single measurement, taking 'is'.",
            explanationHi = "Kul doori ki ikai ('Ten kilometers') ko ek maana jata hai, isliye 'is' aayega.",
            ruleCategory = "Measurements"
        ),
        // 11
        SVAPracticeQuestion(
            id = 11,
            type = SVAPracticeType.ERROR_CORRECTION,
            promptEn = "Select the grammatically correct sentence:",
            promptHi = "Vyakaran ki drishti se sahi vakya chunein:",
            options = listOf(
                "Everyone are ready for the morning meeting.",
                "Everyone is ready for the morning meeting.",
                "Everyone were ready for the morning meeting.",
                "Everyone have ready for the morning meeting."
            ),
            correctIndex = 1,
            explanationEn = "'Everyone' is singular and agrees with 'is', never 'are'.",
            explanationHi = "'Everyone' ke sath hamesha singular verb 'is' aati hai.",
            ruleCategory = "Indefinite Pronouns"
        ),
        // 12
        SVAPracticeQuestion(
            id = 12,
            type = SVAPracticeType.ERROR_CORRECTION,
            promptEn = "Find the correct sentence describing police action:",
            promptHi = "Police ki karwayi ke baare me sahi vakya chunein:",
            options = listOf(
                "The police is chasing the reckless driver.",
                "The police are chasing the reckless driver.",
                "The police has chasing the reckless driver.",
                "The police was chasing the reckless driver."
            ),
            correctIndex = 1,
            explanationEn = "'Police' is a plural noun and takes 'are chasing'.",
            explanationHi = "'Police' plural noun hai, isliye 'are chasing' sahi hai.",
            ruleCategory = "Confusing Nouns"
        ),
        // 13
        SVAPracticeQuestion(
            id = 13,
            type = SVAPracticeType.FILL_BLANK,
            promptEn = "The box of ripe sweet mangoes ___ kept in the refrigerator.",
            promptHi = "Pake meethe aamo ka dabba fridge me rakha hai.",
            options = listOf("is", "are", "were", "have been"),
            correctIndex = 0,
            explanationEn = "The subject is 'The box' (singular), not 'mangoes'. Therefore, use 'is'.",
            explanationHi = "Mukhyakarta 'box' (dabba) hai jo singular hai, na ki aam. Isliye 'is' aayega.",
            ruleCategory = "Interrupters"
        ),
        // 14
        SVAPracticeQuestion(
            id = 14,
            type = SVAPracticeType.FILL_BLANK,
            promptEn = "Mathematics ___ a subject that requires logical thinking.",
            promptHi = "Ganit ek aisa vishay hai jisme tarksangat soch ki zaroorat hoti hai.",
            options = listOf("is", "are", "were", "have"),
            correctIndex = 0,
            explanationEn = "Names of academic subjects (Mathematics, Physics, Civics) are singular and take 'is'.",
            explanationHi = "Vishayon ke naam (Mathematics, Physics) ekvachan hote hain, isliye 'is' lagega.",
            ruleCategory = "Confusing Nouns"
        ),
        // 15
        SVAPracticeQuestion(
            id = 15,
            type = SVAPracticeType.FILL_BLANK,
            promptEn = "Either Rahul or his friends ___ going to pick up the groceries.",
            promptHi = "Ya toh Rahul ya uske dost ration ka samaan lene ja rahe hain.",
            options = listOf("is", "are", "was", "has"),
            correctIndex = 1,
            explanationEn = "With 'Either...or', the verb agrees with the closest subject ('his friends', which is plural → 'are').",
            explanationHi = "'Either...or' me verb ke sabse paas wala karta dekhte hain ('his friends' plural hai → 'are').",
            ruleCategory = "Compound Subjects"
        ),
        // 16
        SVAPracticeQuestion(
            id = 16,
            type = SVAPracticeType.FILL_BLANK,
            promptEn = "Either his friends or Rahul ___ going to pick up the groceries.",
            promptHi = "Ya toh uske dost ya Rahul ration ka samaan lene ja raha hai.",
            options = listOf("is", "are", "were", "have"),
            correctIndex = 0,
            explanationEn = "The closest subject to the verb is 'Rahul' (singular), so the verb is 'is'.",
            explanationHi = "Yahan verb ke sabse paas 'Rahul' (singular) hai, isliye 'is' aayega.",
            ruleCategory = "Compound Subjects"
        ),
        // 17
        SVAPracticeQuestion(
            id = 17,
            type = SVAPracticeType.DAILY_COMMUNICATION,
            promptEn = "'Does somebody ___ the password to the office Wi-Fi?'",
            promptHi = "'Kya kisi ko office Wi-Fi ka password pata hai?'",
            options = listOf("know", "knows", "knowing", "knew"),
            correctIndex = 0,
            explanationEn = "After the helping verb 'Does', the main verb reverts to base form 'know'.",
            explanationHi = "'Does' ke aane ke baad main verb apni 1st base form 'know' me rehti hai.",
            ruleCategory = "Indefinite Pronouns"
        ),
        // 18
        SVAPracticeQuestion(
            id = 18,
            type = SVAPracticeType.DAILY_COMMUNICATION,
            promptEn = "Somebody ___ knocking on our front door.",
            promptHi = "Koi hamare mukhya darwaze par dastak de raha hai.",
            options = listOf("is", "are", "were", "have"),
            correctIndex = 0,
            explanationEn = "'Somebody' is singular, so use 'is knocking'.",
            explanationHi = "'Somebody' ekvachan hai, isliye 'is knocking' lagega.",
            ruleCategory = "Indefinite Pronouns"
        ),
        // 19
        SVAPracticeQuestion(
            id = 19,
            type = SVAPracticeType.FILL_BLANK,
            promptEn = "Bread and butter ___ a wholesome morning breakfast.",
            promptHi = "Bread aur butter ek paushtik subah ka nashta hai.",
            options = listOf("is", "are", "were", "have"),
            correctIndex = 0,
            explanationEn = "When two items express a single combined concept/meal, they take a singular verb 'is'.",
            explanationHi = "Jab do cheezein milkar ek nashta ya vichar banti hain, toh singular verb 'is' aati hai.",
            ruleCategory = "Compound Subjects"
        ),
        // 20
        SVAPracticeQuestion(
            id = 20,
            type = SVAPracticeType.FILL_BLANK,
            promptEn = "My family ___ very supportive of my career decisions.",
            promptHi = "Mera parivaar mere career ke faislon me bohot madadgaar hai.",
            options = listOf("is", "are", "were", "have"),
            correctIndex = 0,
            explanationEn = "Collective noun 'family' acting as a single cohesive unit takes singular 'is'.",
            explanationHi = "'Family' ek samuhik ikai hai, isliye aam bolchaal me 'is' lagta hai.",
            ruleCategory = "Collective Nouns"
        ),
        // 21
        SVAPracticeQuestion(
            id = 21,
            type = SVAPracticeType.FILL_BLANK,
            promptEn = "The Indian cricket team ___ practicing under the lights right now.",
            promptHi = "Bhartiya cricket team abhi floodlights ke neeche practice kar rahi hai.",
            options = listOf("is", "are", "were", "have"),
            correctIndex = 0,
            explanationEn = "'Team' as a single collective unit takes singular verb 'is'.",
            explanationHi = "'Team' ek sangathan ke roop me singular hoti hai, isliye 'is' lagega.",
            ruleCategory = "Collective Nouns"
        ),
        // 22
        SVAPracticeQuestion(
            id = 22,
            type = SVAPracticeType.CHOOSE_VERB,
            promptEn = "Fifty thousand rupees ___ a reasonable budget for a good laptop.",
            promptHi = "Ek achhe laptop ke liye pachaas hazaar rupaye ek uchit budget hai.",
            options = listOf("is", "are", "were", "have"),
            correctIndex = 0,
            explanationEn = "A specific amount of money thought of as a single total sum takes singular 'is'.",
            explanationHi = "Kul rashi ko ek maana jata hai, isliye 'is' lagta hai.",
            ruleCategory = "Measurements"
        ),
        // 23
        SVAPracticeQuestion(
            id = 23,
            type = SVAPracticeType.FILL_BLANK,
            promptEn = "The people in this apartment building ___ very friendly.",
            promptHi = "Is apartment building ke log bohot milansar hain.",
            options = listOf("is", "are", "was", "has"),
            correctIndex = 1,
            explanationEn = "'People' is a plural noun and takes 'are'.",
            explanationHi = "'People' (log) bahuvachan hai, isliye 'are' aayega.",
            ruleCategory = "Confusing Nouns"
        ),
        // 24
        SVAPracticeQuestion(
            id = 24,
            type = SVAPracticeType.FILL_BLANK,
            promptEn = "These scissors ___ sharp enough to cut through thick paper.",
            promptHi = "Yeh kainchi mote kagaz ko kaatne ke liye kaafi tez hai.",
            options = listOf("is", "are", "was", "has"),
            correctIndex = 1,
            explanationEn = "Nouns with two paired parts (scissors, pants, glasses) take plural verbs: 'are'.",
            explanationHi = "Do hisso wali vastuayein (scissors, glasses) plural hoti hain, isliye 'are' aayega.",
            ruleCategory = "Confusing Nouns"
        ),
        // 25
        SVAPracticeQuestion(
            id = 25,
            type = SVAPracticeType.FILL_BLANK,
            promptEn = "A pair of scissors ___ lying on the study table.",
            promptHi = "Study table par ek kainchi rakhi hui hai.",
            options = listOf("is", "are", "were", "have"),
            correctIndex = 0,
            explanationEn = "When 'A pair of' precedes the noun, the subject is 'pair' (singular), taking 'is'.",
            explanationHi = "Jab 'A pair of' lagta hai, toh mukhyakarta 'pair' (ek jodi) hota hai, isliye 'is' aayega.",
            ruleCategory = "Confusing Nouns"
        ),
        // 26
        SVAPracticeQuestion(
            id = 26,
            type = SVAPracticeType.FILL_BLANK,
            promptEn = "Nobody ___ the answer to this tricky puzzle.",
            promptHi = "Is mushkil paheli ka jawab kisi ko nahi pata.",
            options = listOf("know", "knows", "are knowing", "knowing"),
            correctIndex = 1,
            explanationEn = "'Nobody' is singular, so it takes the -s form of the verb: 'knows'.",
            explanationHi = "'Nobody' ekvachan hota hai, isliye verb me 's' lagega: 'knows'.",
            ruleCategory = "Indefinite Pronouns"
        ),
        // 27
        SVAPracticeQuestion(
            id = 27,
            type = SVAPracticeType.FILL_BLANK,
            promptEn = "The teacher, along with all her students, ___ visiting the museum today.",
            promptHi = "Shikshika apne sabhi chhatron ke sath aaj sangrahalaya dekhne ja rahi hain.",
            options = listOf("is", "are", "were", "have"),
            correctIndex = 0,
            explanationEn = "Phrases like 'along with' do not change the subject. The subject is 'The teacher' (singular) → 'is'.",
            explanationHi = "'Along with' aane se karta nahi badalta. Mukhya karta 'The teacher' (singular) hai → 'is'.",
            ruleCategory = "Interrupters"
        ),
        // 28
        SVAPracticeQuestion(
            id = 28,
            type = SVAPracticeType.ERROR_CORRECTION,
            promptEn = "Identify the grammatically correct statement:",
            promptHi = "Sahi vyakaran wala vakya pehchanein:",
            options = listOf(
                "Neither of my parents are on social media.",
                "Neither of my parents is on social media.",
                "Neither of my parents were on social media.",
                "Neither of my parents have on social media."
            ),
            correctIndex = 1,
            explanationEn = "'Neither' of two is strictly singular and takes 'is'.",
            explanationHi = "'Neither of' ke sath singular verb 'is' aati hai.",
            ruleCategory = "Indefinite Pronouns"
        ),
        // 29
        SVAPracticeQuestion(
            id = 29,
            type = SVAPracticeType.FILL_BLANK,
            promptEn = "Two hours ___ enough time to revise the entire chapter.",
            promptHi = "Poore chapter ko revise karne ke liye do ghante kaafi samay hai.",
            options = listOf("is", "are", "were", "have"),
            correctIndex = 0,
            explanationEn = "A period of time regarded as a single total unit takes singular verb 'is'.",
            explanationHi = "Samay ki ek avadhi ko ek maana jata hai, isliye 'is' lagta hai.",
            ruleCategory = "Measurements"
        ),
        // 30
        SVAPracticeQuestion(
            id = 30,
            type = SVAPracticeType.FILL_BLANK,
            promptEn = "Neither the manager nor the employees ___ aware of the sudden change.",
            promptHi = "Na manager aur na karmachari is achanak badlav se avgat the.",
            options = listOf("was", "were", "is", "has"),
            correctIndex = 1,
            explanationEn = "The nearest subject to the verb is 'the employees' (plural), so use 'were'.",
            explanationHi = "Verb ke sabse kareeb 'the employees' (plural) hai, isliye 'were' aayega.",
            ruleCategory = "Compound Subjects"
        ),
        // 31
        SVAPracticeQuestion(
            id = 31,
            type = SVAPracticeType.FILL_BLANK,
            promptEn = "Neither the employees nor the manager ___ aware of the sudden change.",
            promptHi = "Na karmachari aur na manager is achanak badlav se avgat tha.",
            options = listOf("was", "were", "are", "have"),
            correctIndex = 0,
            explanationEn = "The nearest subject to the verb is 'the manager' (singular), so use 'was'.",
            explanationHi = "Verb ke sabse kareeb 'the manager' (singular) hai, isliye 'was' aayega.",
            ruleCategory = "Compound Subjects"
        ),
        // 32
        SVAPracticeQuestion(
            id = 32,
            type = SVAPracticeType.CHOOSE_VERB,
            promptEn = "Every student in the class ___ a notebook and pen.",
            promptHi = "Class ke har vidyarthi ke paas notebook aur pen hai.",
            options = listOf("have", "has", "are having", "were having"),
            correctIndex = 1,
            explanationEn = "'Every student' is singular, so it takes 'has'.",
            explanationHi = "'Every student' ekvachan hota hai, isliye 'has' aayega.",
            ruleCategory = "Indefinite Pronouns"
        ),
        // 33
        SVAPracticeQuestion(
            id = 33,
            type = SVAPracticeType.FILL_BLANK,
            promptEn = "The quality of these handmade woolen carpets ___ commendable.",
            promptHi = "In haath se bani ooni kaleeno ki gunwatta prashansaniya hai.",
            options = listOf("is", "are", "were", "have"),
            correctIndex = 0,
            explanationEn = "The true subject is 'The quality' (singular), not 'carpets'. Use 'is'.",
            explanationHi = "Asli karta 'quality' (singular) hai, kaleenein nahi. Isliye 'is' lagega.",
            ruleCategory = "Interrupters"
        ),
        // 34
        SVAPracticeQuestion(
            id = 34,
            type = SVAPracticeType.DAILY_COMMUNICATION,
            promptEn = "How do you ask if all people agree in a meeting?",
            promptHi = "Meeting me sabhi ki sehmati poochne ka sahi tarika kya hai?",
            options = listOf(
                "Does everyone agree with this proposal?",
                "Do everyone agree with this proposal?",
                "Are everyone agree with this proposal?",
                "Is everyone agree with this proposal?"
            ),
            correctIndex = 0,
            explanationEn = "'Everyone' takes singular auxiliary verb 'Does': 'Does everyone agree...?'",
            explanationHi = "'Everyone' ke sath helping verb 'Does' lagti hai: 'Does everyone agree...?'",
            ruleCategory = "Indefinite Pronouns"
        ),
        // 35
        SVAPracticeQuestion(
            id = 35,
            type = SVAPracticeType.FILL_BLANK,
            promptEn = "Physics ___ difficult for me, but Chemistry is easy.",
            promptHi = "Physics mere liye kathin hai, lekin Chemistry aasan hai.",
            options = listOf("is", "are", "were", "have"),
            correctIndex = 0,
            explanationEn = "Names of single subjects like Physics take singular 'is'.",
            explanationHi = "Vishay ka naam 'Physics' ekvachan hota hai, isliye 'is' lagega.",
            ruleCategory = "Confusing Nouns"
        ),
        // 36
        SVAPracticeQuestion(
            id = 36,
            type = SVAPracticeType.FILL_BLANK,
            promptEn = "The cattle ___ grazing in the green open meadow.",
            promptHi = "Maveshi (cattle) hari khuli ghas ke maidan me char rahe hain.",
            options = listOf("is", "are", "was", "has"),
            correctIndex = 1,
            explanationEn = "'Cattle' is always plural in English and takes 'are'.",
            explanationHi = "'Cattle' (maveshi/pashu) hamesha plural hota hai, isliye 'are' lagta hai.",
            ruleCategory = "Confusing Nouns"
        ),
        // 37
        SVAPracticeQuestion(
            id = 37,
            type = SVAPracticeType.FILL_BLANK,
            promptEn = "One of my closest friends ___ living in Canada.",
            promptHi = "Mere sabse kareebi doston me se ek Canada me rehta hai.",
            options = listOf("is", "are", "were", "have"),
            correctIndex = 0,
            explanationEn = "The subject is 'One' (singular) of my friends, so it takes 'is'.",
            explanationHi = "Karta 'One' (ek dost) hai, isliye 'is' lagega ('One of my friends is').",
            ruleCategory = "Interrupters"
        ),
        // 38
        SVAPracticeQuestion(
            id = 38,
            type = SVAPracticeType.CHOOSE_VERB,
            promptEn = "Select the correct form: 'The committee ___ divided on the new policy.'",
            promptHi = "Sahi roop chunein: Committee ke sadasya aapas me bante hue hain.",
            options = listOf("was", "were", "is", "has"),
            correctIndex = 1,
            explanationEn = "When collective noun members act separately or with division, plural 'were' is used.",
            explanationHi = "Jab collective noun ke sadasya alag-alag mat rakhte hain, toh plural 'were' lagta hai.",
            ruleCategory = "Collective Nouns"
        ),
        // 39
        SVAPracticeQuestion(
            id = 39,
            type = SVAPracticeType.FILL_BLANK,
            promptEn = "Slow and steady ___ the race.",
            promptHi = "Dheeme aur lagatar chalne wala hi race jeetta hai.",
            options = listOf("win", "wins", "are winning", "winning"),
            correctIndex = 1,
            explanationEn = "Proverbial pair expressing one single quality/idea takes singular 'wins'.",
            explanationHi = "Yeh kahawat ek hi vichar ko darshati hai, isliye singular 'wins' lagta hai.",
            ruleCategory = "Compound Subjects"
        ),
        // 40
        SVAPracticeQuestion(
            id = 40,
            type = SVAPracticeType.FILL_BLANK,
            promptEn = "My glasses ___ scratched during the cricket game.",
            promptHi = "Cricket khelte samay mere chashme par kharoch aa gayi.",
            options = listOf("was", "were", "is", "has"),
            correctIndex = 1,
            explanationEn = "'Glasses' (spectacles) is plural and takes 'were'.",
            explanationHi = "'Glasses' (chashma) plural hota hai, isliye 'were' lagega.",
            ruleCategory = "Confusing Nouns"
        ),
        // 41
        SVAPracticeQuestion(
            id = 41,
            type = SVAPracticeType.DAILY_COMMUNICATION,
            promptEn = "'Where ___ my blue trousers?'",
            promptHi = "'Mera neela pant/trousers kahan hai?'",
            options = listOf("is", "are", "was", "has"),
            correctIndex = 1,
            explanationEn = "'Trousers' is plural and takes 'are'.",
            explanationHi = "'Trousers' do hisso wala kapda hai, isliye 'are' lagega.",
            ruleCategory = "Confusing Nouns"
        ),
        // 42
        SVAPracticeQuestion(
            id = 42,
            type = SVAPracticeType.FILL_BLANK,
            promptEn = "A number of students ___ absent due to the rain.",
            promptHi = "Barish ki wajah se kai vidyarthi anupasthit hain.",
            options = listOf("is", "are", "was", "has"),
            correctIndex = 1,
            explanationEn = "'A number of' means 'many' and takes a plural verb 'are'. (Contrast with 'The number of' which takes singular).",
            explanationHi = "'A number of' ka arth 'kai saare' hota hai, isliye plural 'are' aayega.",
            ruleCategory = "Singular vs Plural"
        ),
        // 43
        SVAPracticeQuestion(
            id = 43,
            type = SVAPracticeType.FILL_BLANK,
            promptEn = "The number of visitors ___ increasing steadily this month.",
            promptHi = "Is mahine aagantuko (visitors) ki sankhya lagatar badh rahi hai.",
            options = listOf("is", "are", "were", "have"),
            correctIndex = 0,
            explanationEn = "'The number of' refers to the specific number (singular) and takes 'is'.",
            explanationHi = "'The number of' sankhya ki baat karta hai jo singular hoti hai, isliye 'is' aayega.",
            ruleCategory = "Singular vs Plural"
        ),
        // 44
        SVAPracticeQuestion(
            id = 44,
            type = SVAPracticeType.ERROR_CORRECTION,
            promptEn = "Find the error in this sentence: 'The news on TV are depressing.'",
            promptHi = "Galati pehchanein: 'The news on TV are depressing.'",
            options = listOf(
                "'news' should be 'newses'",
                "'are' should be 'is'",
                "'depressing' should be 'depressed'",
                "No error in this sentence"
            ),
            correctIndex = 1,
            explanationEn = "'News' is singular, so it must take 'is depressing', not 'are'.",
            explanationHi = "'News' singular hai, isliye 'are' ki jagah 'is' aana chahiye.",
            ruleCategory = "Confusing Nouns"
        ),
        // 45
        SVAPracticeQuestion(
            id = 45,
            type = SVAPracticeType.FILL_BLANK,
            promptEn = "Either coffee or tea ___ served after the dinner.",
            promptHi = "Dinner ke baad ya toh coffee ya chai parosi jati hai.",
            options = listOf("is", "are", "were", "have"),
            correctIndex = 0,
            explanationEn = "Both subjects are singular ('coffee', 'tea') joined by 'or', so the verb is singular 'is'.",
            explanationHi = "'Or' se jude dono shabda singular hain, isliye 'is' lagega.",
            ruleCategory = "Compound Subjects"
        ),
        // 46
        SVAPracticeQuestion(
            id = 46,
            type = SVAPracticeType.FILL_BLANK,
            promptEn = "The bouquet of yellow roses ___ pleasant fragrance.",
            promptHi = "Peele gulabon ke guldaste me suhana sugandh hai.",
            options = listOf("has", "have", "are having", "were having"),
            correctIndex = 0,
            explanationEn = "The subject is 'bouquet' (singular), so it takes 'has'.",
            explanationHi = "Karta 'bouquet' (guldasta) hai jo singular hai, isliye 'has' aayega.",
            ruleCategory = "Interrupters"
        ),
        // 47
        SVAPracticeQuestion(
            id = 47,
            type = SVAPracticeType.FILL_BLANK,
            promptEn = "Many people in our city ___ metro for daily commute.",
            promptHi = "Hamare shahar ke kai log daily aane-jaane ke liye metro use karte hain.",
            options = listOf("use", "uses", "is using", "using"),
            correctIndex = 0,
            explanationEn = "'Many people' is plural, so it takes the base verb 'use'.",
            explanationHi = "'Many people' plural hai, isliye base verb 'use' lagega.",
            ruleCategory = "Confusing Nouns"
        ),
        // 48
        SVAPracticeQuestion(
            id = 48,
            type = SVAPracticeType.FILL_BLANK,
            promptEn = "Somebody ___ left an umbrella in the conference room.",
            promptHi = "Kisi ne conference room me chhatri chhod di hai.",
            options = listOf("has", "have", "is", "are"),
            correctIndex = 0,
            explanationEn = "'Somebody' is singular and takes 'has'.",
            explanationHi = "'Somebody' singular hai, isliye 'has' aayega.",
            ruleCategory = "Indefinite Pronouns"
        ),
        // 49
        SVAPracticeQuestion(
            id = 49,
            type = SVAPracticeType.DAILY_COMMUNICATION,
            promptEn = "'Are the audience ___ the music performance?'",
            promptHi = "Kya darshak sangeet ka aanand le rahe hain?",
            options = listOf("enjoying", "enjoys", "enjoy", "enjoyed"),
            correctIndex = 0,
            explanationEn = "With 'Are', the present continuous form 'enjoying' completes the sentence naturally.",
            explanationHi = "'Are' ke baad continuous form 'enjoying' aayegi.",
            ruleCategory = "Collective Nouns"
        ),
        // 50
        SVAPracticeQuestion(
            id = 50,
            type = SVAPracticeType.FILL_BLANK,
            promptEn = "Civics ___ taught in high school social studies.",
            promptHi = "High school me samajik vigyan me Civics padhaya jata hai.",
            options = listOf("is", "are", "were", "have"),
            correctIndex = 0,
            explanationEn = "'Civics' is a school subject name and is singular: 'is taught'.",
            explanationHi = "'Civics' ek vishay hai jo singular hota hai, isliye 'is' lagega.",
            ruleCategory = "Confusing Nouns"
        ),
        // 51
        SVAPracticeQuestion(
            id = 51,
            type = SVAPracticeType.FILL_BLANK,
            promptEn = "Neither of the solutions ___ practically feasible.",
            promptHi = "Samadhanon me se koi bhi vyavaharik roop se sambhav nahi hai.",
            options = listOf("is", "are", "were", "have"),
            correctIndex = 0,
            explanationEn = "'Neither of' takes a singular verb: 'is'.",
            explanationHi = "'Neither of' ke sath singular verb 'is' aati hai.",
            ruleCategory = "Indefinite Pronouns"
        ),
        // 52
        SVAPracticeQuestion(
            id = 52,
            type = SVAPracticeType.FILL_BLANK,
            promptEn = "All of the cake ___ eaten by the kids.",
            promptHi = "Saara cake bachhon dwara kha liya gaya.",
            options = listOf("was", "were", "are", "have"),
            correctIndex = 0,
            explanationEn = "'Cake' is uncountable here, so 'All of the cake' takes singular 'was'.",
            explanationHi = "'Cake' yahan ek uncountable maatra hai, isliye 'was' aayega.",
            ruleCategory = "Singular vs Plural"
        ),
        // 53
        SVAPracticeQuestion(
            id = 53,
            type = SVAPracticeType.FILL_BLANK,
            promptEn = "All of the cookies ___ eaten by the kids.",
            promptHi = "Saari cookies bachhon dwara kha li gayi.",
            options = listOf("were", "was", "is", "has"),
            correctIndex = 0,
            explanationEn = "'Cookies' is countable plural, so 'All of the cookies' takes 'were'.",
            explanationHi = "'Cookies' countable bahuvachan hai, isliye 'were' aayega.",
            ruleCategory = "Singular vs Plural"
        ),
        // 54
        SVAPracticeQuestion(
            id = 54,
            type = SVAPracticeType.ERROR_CORRECTION,
            promptEn = "Which sentence has correct subject-verb agreement?",
            promptHi = "Kis vakya me subject aur verb ka sahi mel hai?",
            options = listOf(
                "The children is enjoying the magic show.",
                "The children are enjoying the magic show.",
                "The child are enjoying the magic show.",
                "The childrens are enjoying the magic show."
            ),
            correctIndex = 1,
            explanationEn = "'Children' is the correct plural of 'child' and agrees with 'are'. ('Childrens' is wrong).",
            explanationHi = "'Children' bahuvachan hai aur uske sath 'are' lagta hai ('childrens' bolna galat hai).",
            ruleCategory = "Confusing Nouns"
        ),
        // 55
        SVAPracticeQuestion(
            id = 55,
            type = SVAPracticeType.FILL_BLANK,
            promptEn = "The prime minister, together with his cabinet, ___ arrived at the venue.",
            promptHi = "Pradhan mantri apne mantrimandal ke sath sthal par pahunch gaye hain.",
            options = listOf("has", "have", "are", "were"),
            correctIndex = 0,
            explanationEn = "'Together with' does not change the singular subject 'The prime minister', so use 'has'.",
            explanationHi = "'Together with' se mukhya karta nahi badalta. 'The prime minister' singular hai → 'has'.",
            ruleCategory = "Interrupters"
        ),
        // 56
        SVAPracticeQuestion(
            id = 56,
            type = SVAPracticeType.DAILY_COMMUNICATION,
            promptEn = "'Do you think fifty kilometers ___ too far for a cycling trip?'",
            promptHi = "'Kya aapko lagta hai ki cycling ke liye 50 km bohot door hai?'",
            options = listOf("is", "are", "were", "have"),
            correctIndex = 0,
            explanationEn = "Total distance ('fifty kilometers') takes singular verb 'is'.",
            explanationHi = "Kul doori ke liye singular verb 'is' ka upayog hota hai.",
            ruleCategory = "Measurements"
        )
    )

    fun getRandomPracticeQuestions(count: Int = 10): List<SVAPracticeQuestion> {
        return practiceBank.shuffled().take(count)
    }
}
