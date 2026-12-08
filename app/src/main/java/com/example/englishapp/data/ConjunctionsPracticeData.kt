package com.example.englishapp.data

// ══════════════════════════════════════════════════════════════════════════
// DATA MODELS FOR CONJUNCTIONS PART C PRACTICE
// ══════════════════════════════════════════════════════════════════════════

data class SentenceJoiningExercise(
    val id: String,
    val sentence1En: String,
    val sentence1Hi: String,
    val sentence2En: String,
    val sentence2Hi: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanationEn: String,
    val explanationHi: String,
    val conjunctionTag: String
)

data class ChooseConjunctionExercise(
    val id: String,
    val sentencePromptEn: String,
    val sentencePromptHi: String,
    val options: List<String>,
    val correctIndex: Int,
    val fullSentenceEn: String,
    val fullSentenceHi: String,
    val explanationEn: String,
    val explanationHi: String,
    val ruleTag: String
)

data class FillInTheBlankExercise(
    val id: String,
    val beforeBlank: String,
    val afterBlank: String,
    val hindiMeaning: String,
    val options: List<String>,
    val correctIndex: Int,
    val fullSentenceEn: String,
    val explanationEn: String,
    val explanationHi: String,
    val tip: String
)

data class ConversationCompletionExercise(
    val id: String,
    val situation: String,
    val speakerA: String,
    val lineAEn: String,
    val lineAHi: String,
    val speakerB: String,
    val beforeBlankB: String,
    val afterBlankB: String,
    val options: List<String>,
    val correctIndex: Int,
    val fullLineBEn: String,
    val fullLineBHi: String,
    val explanationEn: String,
    val explanationHi: String,
    val spokenTip: String
)

data class ConjunctionMistakeItem(
    val id: String,
    val incorrectSentence: String,
    val correctSentence: String,
    val hindiMeaning: String,
    val mistakeExplanationEn: String,
    val mistakeExplanationHi: String,
    val ruleTitle: String,
    val alternativeOption: String? = null
)

data class ConjunctionQuizQuestion(
    val id: String,
    val questionEn: String,
    val questionHi: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanationEn: String,
    val explanationHi: String,
    val category: String
)

// ══════════════════════════════════════════════════════════════════════════
// PRACTICE DATA OBJECT
// ══════════════════════════════════════════════════════════════════════════

object ConjunctionsPracticeData {

    // ── 1. JOINING TWO SENTENCES (8 items) ──────────────────────────────────
    val joiningExercises = listOf(
        SentenceJoiningExercise(
            id = "join_1",
            sentence1En = "I was very thirsty.",
            sentence1Hi = "Mujhe bohot pyas lgee thi.",
            sentence2En = "I drank two glasses of cold water.",
            sentence2Hi = "mainne do gilas thanda paani piya.",
            options = listOf(
                "I was very thirsty, so I drank two glasses of cold water.",
                "I was very thirsty, but I drank two glasses of cold water.",
                "I was very thirsty or I drank two glasses of cold water."
            ),
            correctIndex = 0,
            explanationEn = "Drinking water is the logical result (consequence) of being thirsty, so we use 'so'.",
            explanationHi = "paani peena pyas lagne ka seedha prinam (nteeja) hai, isliye 'so' (isliye) sahi jod hai.",
            conjunctionTag = "so (Result)"
        ),
        SentenceJoiningExercise(
            id = "join_2",
            sentence1En = "He ran as fast as possible.",
            sentence1Hi = "Woh jitnee tezee se ho sake dauda.",
            sentence2En = "He missed the morning bus.",
            sentence2Hi = "Uski subah ki bus chhoot gayi.",
            options = listOf(
                "He ran as fast as possible, because he missed the bus.",
                "He ran as fast as possible, but he missed the morning bus.",
                "He ran as fast as possible, so he missed the bus."
            ),
            correctIndex = 1,
            explanationEn = "Missing the bus is an unexpected opposite result to running fast, so we use 'but' to show contrast.",
            explanationHi = "tez daudne ke bavjood bus ka chhootna vipreet prinam hai, isliye 'but' (lekin) sahi hai.",
            conjunctionTag = "but (Contrast)"
        ),
        SentenceJoiningExercise(
            id = "join_3",
            sentence1En = "We cancelled our outdoor trip.",
            sentence1Hi = "hamne Apni aautdor trip radd kar di.",
            sentence2En = "It was raining heavily outside.",
            sentence2Hi = "bahar bohot tez baarish ho rahi thi.",
            options = listOf(
                "We cancelled our outdoor trip because it was raining heavily outside.",
                "We cancelled our outdoor trip, but it was raining heavily outside.",
                "We cancelled our outdoor trip or it was raining heavily outside."
            ),
            correctIndex = 0,
            explanationEn = "The rain was the reason/cause for cancelling the trip, so 'because' introduces the explanation.",
            explanationHi = "baarish trip radd hone ki aslee vajah (kaaran) hai, isliye 'because' (kyunki) sahi hai.",
            conjunctionTag = "because (Reason)"
        ),
        SentenceJoiningExercise(
            id = "join_4",
            sentence1En = "You can take the express metro.",
            sentence1Hi = "Aap eksapres metro le sakte hain.",
            sentence2En = "You can book an online cab.",
            sentence2Hi = "Aap onlain kaib buk kar sakte hain.",
            options = listOf(
                "You can take the express metro, although you can book an online cab.",
                "You can take the express metro, or you can book an online cab.",
                "You can take the express metro because you can book a cab."
            ),
            correctIndex = 1,
            explanationEn = "Both represent equal travel options/alternatives, so 'or' connects the choices.",
            explanationHi = "Yeh dono yatra ke do vikalp hain, isliye 'or' (ya) sahi vikalp prastut karta hai.",
            conjunctionTag = "or (Choice)"
        ),
        SentenceJoiningExercise(
            id = "join_5",
            sentence1En = "The laptop is old.",
            sentence1Hi = "laptop purana hai.",
            sentence2En = "It works remarkably fast and smooth.",
            sentence2Hi = "Yeh aashcharyajanak roop se tez aur sucharoo kaam karta hai.",
            options = listOf(
                "Although the laptop is old, it works remarkably fast and smooth.",
                "Because the laptop is old, it works remarkably fast.",
                "The laptop is old, so it works remarkably fast."
            ),
            correctIndex = 0,
            explanationEn = "An old laptop working smoothly is an unexpected positive surprise, so 'Although' introduces the concession.",
            explanationHi = "purana hone ke bavjood tez chalna ek sukhad aashchary hai, isliye 'Although' (halanki) sahi hai.",
            conjunctionTag = "Although (Concession)"
        ),
        SentenceJoiningExercise(
            id = "join_6",
            sentence1En = "You finish your breakfast.",
            sentence1Hi = "Aap Apna breakfast khatm kar len.",
            sentence2En = "We will leave for the museum.",
            sentence2Hi = "Hum myoojiyam ke liye niklenge.",
            options = listOf(
                "When you finish your breakfast, we will leave for the museum.",
                "While you finish your breakfast, we will leave for the museum.",
                "You finish your breakfast, but we will leave for the museum."
            ),
            correctIndex = 0,
            explanationEn = "'When' establishes the exact completed time condition when departure will take place.",
            explanationHi = "'When' (jab) us nishchit samay ko bandhta hai jab prasthan hoga.",
            conjunctionTag = "When (Time Condition)"
        ),
        SentenceJoiningExercise(
            id = "join_7",
            sentence1En = "Priya was chopping vegetables in the kitchen.",
            sentence1Hi = "priya rasoi mein sabziyan kat rahi thi.",
            sentence2En = "Her brother was setting the dining table.",
            sentence2Hi = "Uska bhai daining table sja raha tha.",
            options = listOf(
                "Priya was chopping vegetables while her brother was setting the dining table.",
                "Priya was chopping vegetables before her brother was setting the dining table.",
                "Priya was chopping vegetables so her brother was setting the dining table."
            ),
            correctIndex = 0,
            explanationEn = "Both continuous actions were happening simultaneously at the exact same moment, so 'while' is ideal.",
            explanationHi = "dono kaam ek hi samay mein saath-saath chal rahe the, isliye 'while' (usee dauran) bilkul sahi hai.",
            conjunctionTag = "while (Simultaneous Action)"
        ),
        SentenceJoiningExercise(
            id = "join_8",
            sentence1En = "Turn off the gas stove and main lights.",
            sentence1Hi = "gais ka choolha aur mukhy laiten band kar den.",
            sentence2En = "You lock the front door and leave.",
            sentence2Hi = "Aap mukhy darwaza band karke niklen.",
            options = listOf(
                "Turn off the gas stove and lights before you lock the door and leave.",
                "Turn off the gas stove and lights after you lock the door and leave.",
                "Turn off the gas stove and lights because you lock the door."
            ),
            correctIndex = 0,
            explanationEn = "Turning off appliances must occur chronologically first before locking up and leaving.",
            explanationHi = "ghar chhodne aur tala lgane se pehle upakaran band karna zaroori hai, isliye 'before' sahi hai.",
            conjunctionTag = "before (Precedence)"
        )
    )

    // ── 2. CHOOSING THE CORRECT CONJUNCTION (8 items) ───────────────────────
    val chooseExercises = listOf(
        ChooseConjunctionExercise(
            id = "choose_1",
            sentencePromptEn = "She was smiling brightly ___ she got selected for the dream job.",
            sentencePromptHi = "Woh khilkhilakar muskura rahi thi ___ Uska manapasand naukree mein chayan ho gaya tha.",
            options = listOf("so", "because", "although"),
            correctIndex = 1,
            fullSentenceEn = "She was smiling brightly because she got selected for the dream job.",
            fullSentenceHi = "Woh khilkhilakar muskura rahi thi kyunki Uska chayan ho gaya tha.",
            explanationEn = "Getting the job is the direct cause (reason) for her smile, so 'because' is required.",
            explanationHi = "naukree milna Uski muskan ki aslee vajah (kaaran) hai, isliye 'because' aaega.",
            ruleTag = "Because vs So"
        ),
        ChooseConjunctionExercise(
            id = "choose_2",
            sentencePromptEn = "The room was extremely dark, ___ I switched on the bedside lamp.",
            sentencePromptHi = "kamre mein bohot andhera tha, ___ mainne laimp chaloo kar diya.",
            options = listOf("so", "because", "or"),
            correctIndex = 0,
            fullSentenceEn = "The room was extremely dark, so I switched on the bedside lamp.",
            fullSentenceHi = "kamre mein bohot andhera tha, isliye mainne laimp chaloo kiya.",
            explanationEn = "Switching on the lamp is the result of the darkness. 'So' links cause to result.",
            explanationHi = "laimp jlana andhera hone ka prinam (nteeja) hai, isliye 'so' (isliye) sahi hai.",
            ruleTag = "Result with So"
        ),
        ChooseConjunctionExercise(
            id = "choose_3",
            sentencePromptEn = "___ he woke up late, he managed to catch the morning conference on time.",
            sentencePromptHi = "___ Woh der se utha, phir bhi Woh samay par subah ka sammelan pakadne mein saphal raha.",
            options = listOf("Although", "Because", "So"),
            correctIndex = 0,
            fullSentenceEn = "Although he woke up late, he managed to catch the morning conference on time.",
            fullSentenceHi = "halanki Woh der se utha, phir bhi Woh sammelan mein samay par phunch gaya.",
            explanationEn = "Making it on time despite waking up late is an unexpected surprise, so 'Although' is correct.",
            explanationHi = "der se uthne ke bavjood samay par phunchna apratyashit hai, isliye 'Although' (halanki) lgega.",
            ruleTag = "Although Concession"
        ),
        ChooseConjunctionExercise(
            id = "choose_4",
            sentencePromptEn = "Always wash your fresh fruits thoroughly ___ peeling or eating them.",
            sentencePromptHi = "taze phlon ko chheelne ya khane se ___ hamesha achhi tarah dho len.",
            options = listOf("before", "after", "while"),
            correctIndex = 0,
            fullSentenceEn = "Always wash your fresh fruits thoroughly before peeling or eating them.",
            fullSentenceHi = "phlon ko chheelne ya khane se pehle Unhein achhi tarah dhoen.",
            explanationEn = "Washing must take place prior in time before eating.",
            explanationHi = "dhone ka kaam khane se pehle hona chahiye, isliye 'before' sahi hai.",
            ruleTag = "Time Sequence"
        ),
        ChooseConjunctionExercise(
            id = "choose_5",
            sentencePromptEn = "Please send me a text message ___ you land at Mumbai airport.",
            sentencePromptHi = "jab Aap Mumbai airport par utar jaen ___ Mujhe ek message bhej deejiega.",
            options = listOf("when", "if", "while"),
            correctIndex = 0,
            fullSentenceEn = "Please send me a text message when you land at Mumbai airport.",
            fullSentenceHi = "jab Aap Mumbai airport utren toh Mujhe message bhejen.",
            explanationEn = "We expect the flight to land safely at a certain time, so 'when' indicates the definite moment.",
            explanationHi = "udan ka utarna nishchit hai, isliye nishchit samay bindu ke liye 'when' pryog hoga.",
            ruleTag = "When vs If"
        ),
        ChooseConjunctionExercise(
            id = "choose_6",
            sentencePromptEn = "I am not sure if we can go tracking. ___ it rains heavily, the forest trails will be shut.",
            sentencePromptHi = "Mujhe pakka nahi pta. ___ tez baarish hotee hai, toh jangal ke raste band ho jaenge.",
            options = listOf("If", "When", "Although"),
            correctIndex = 0,
            fullSentenceEn = "If it rains heavily, the forest trails will be shut.",
            fullSentenceHi = "agar tez baarish hotee hai, toh jangal ke raste band ho jaenge.",
            explanationEn = "Rain is an uncertain condition, so 'If' introduces the hypothetical condition.",
            explanationHi = "baarish hona ek anishchit shart hai, isliye 'If' (agar) sahi hai.",
            ruleTag = "Conditional If"
        ),
        ChooseConjunctionExercise(
            id = "choose_7",
            sentencePromptEn = "Rohit was reading the newspaper ___ his daughter was doing her drawing homework.",
            sentencePromptHi = "rohit akhbar padh raha tha ___ Uski betee Apni draing ka homavark kar rahi thi.",
            options = listOf("while", "because", "so"),
            correctIndex = 0,
            fullSentenceEn = "Rohit was reading the newspaper while his daughter was doing her drawing homework.",
            fullSentenceHi = "rohit akhbar padh raha tha jab Uski betee draing kar rahi thi.",
            explanationEn = "Both actions occurred continuously during the same timeframe.",
            explanationHi = "dono kaam ek hi samay mein saath-saath chal rahe the, isliye 'while' (usee dauran) sahi hai.",
            ruleTag = "Simultaneous While"
        ),
        ChooseConjunctionExercise(
            id = "choose_8",
            sentencePromptEn = "We loved the hotel ambiance. ___, the room service was slightly delayed.",
            sentencePromptHi = "Humein hotal ka mahaul pasand aaya. ___, room sarvis mein thodi deree thi.",
            options = listOf("However", "Because", "Or"),
            correctIndex = 0,
            fullSentenceEn = "We loved the hotel ambiance. However, the room service was slightly delayed.",
            fullSentenceHi = "Humein mahaul pasand aaya. halanki, room sarvis thodi dheemee thi.",
            explanationEn = "'However' introduces a polite, balanced contrast starting a new sentence with a pause.",
            explanationHi = "'However' naye vaky ki shuruaat mein grimamay dhang se vipreet baat rakhne ke liye sabse upyukt hai.",
            ruleTag = "Spoken Connector However"
        )
    )

    // ── 3. FILL IN THE BLANKS (10 items) ────────────────────────────────────
    val fillBlanks = listOf(
        FillInTheBlankExercise(
            id = "fb_1",
            beforeBlank = "I wanted to attend the wedding,",
            afterBlank = "I was feeling unwell.",
            hindiMeaning = "Main shadee mein jaana chahta tha, lekin Main asvasth mahsoos kar raha tha.",
            options = listOf("but", "and", "so", "or"),
            correctIndex = 0,
            fullSentenceEn = "I wanted to attend the wedding, but I was feeling unwell.",
            explanationEn = "'But' shows the contrast between the desire to go and feeling unwell.",
            explanationHi = "'But' (lekin) ichchha aur tbeeyat khrab hone ke vipreet sanbandh ko jodta hai.",
            tip = "Use 'but' to link two contrasting realities."
        ),
        FillInTheBlankExercise(
            id = "fb_2",
            beforeBlank = "We were stuck in traffic",
            afterBlank = "a major highway bridge was under maintenance.",
            hindiMeaning = "Hum traifik mein phans gaye the kyunki haeeve ke ek bade pul ki marammat chal rahi thi.",
            options = listOf("because", "so", "although", "or"),
            correctIndex = 0,
            fullSentenceEn = "We were stuck in traffic because a major highway bridge was under maintenance.",
            explanationEn = "Bridge maintenance was the underlying reason for the traffic jam.",
            explanationHi = "pul ki marammat traifik jam ki aslee vajah (Reason) thi, isliye 'because' sahi hai.",
            tip = "'Because' introduces the reason for the delay."
        ),
        FillInTheBlankExercise(
            id = "fb_3",
            beforeBlank = "The battery was completely drained,",
            afterBlank = "he plugged the phone into the fast charger.",
            hindiMeaning = "baitree pooree tarah khatm ho gayi thi, isliye Usne phone ko charjar mein lgaya.",
            options = listOf("so", "because", "but", "although"),
            correctIndex = 0,
            fullSentenceEn = "The battery was completely drained, so he plugged the phone into the fast charger.",
            explanationEn = "Plugging in the phone was the natural action taken as a result of the dead battery.",
            explanationHi = "phone charj par lgana baitree khatm hone ka seedha prinam (Result) hai.",
            tip = "'So' introduces the resulting action."
        ),
        FillInTheBlankExercise(
            id = "fb_4",
            beforeBlank = "Would you like to pay with cash",
            afterBlank = "would you prefer a credit card tap?",
            hindiMeaning = "kya Aap nakad bhugtan karna chahenge ya kredit kard taip pasand krenge?",
            options = listOf("or", "and", "so", "but"),
            correctIndex = 0,
            fullSentenceEn = "Would you like to pay with cash or would you prefer a credit card tap?",
            explanationEn = "'Or' presents the two payment choices.",
            explanationHi = "'Or' (ya) dono bhugtan vikalpon mein se ek chunne ke liye pryukt hota hai.",
            tip = "Use 'or' for choosing between alternatives."
        ),
        FillInTheBlankExercise(
            id = "fb_5",
            beforeBlank = "___ the price was slightly steep,",
            afterBlank = "we decided to buy the laptop because of its outstanding durability.",
            hindiMeaning = "halanki keemat thodi zyada thi, phir bhi hamne laptop khreedne ka phaisla kiya.",
            options = listOf("Although", "Because", "So", "Or"),
            correctIndex = 0,
            fullSentenceEn = "Although the price was slightly steep, we decided to buy the laptop.",
            explanationEn = "'Although' introduces the drawback that didn't stop the final decision.",
            explanationHi = "'Although' (halanki) us badha ko darshata hai jiske bavjood khreedaree ki gayi.",
            tip = "'Although' sets up a contrast with the main outcome."
        ),
        FillInTheBlankExercise(
            id = "fb_6",
            beforeBlank = "Always inspect the apartment lease agreement carefully",
            afterBlank = "signing the official contract.",
            hindiMeaning = "anubandh par hastakshar karne se pehle hamesha leej egreement ki savdhanee se janch karein.",
            options = listOf("before", "after", "while", "so"),
            correctIndex = 0,
            fullSentenceEn = "Always inspect the apartment lease agreement carefully before signing the contract.",
            explanationEn = "Inspection must happen in time prior to signing.",
            explanationHi = "hastakshar karne se pehle dastavez padhna zaroori hai, isliye 'before' sahi hai.",
            tip = "'Before + -ing verb' indicates prior action."
        ),
        FillInTheBlankExercise(
            id = "fb_7",
            beforeBlank = "We rested and enjoyed hot chai",
            afterBlank = "finishing our long mountain trek.",
            hindiMeaning = "lanbee phadee chadhaee pooree karne ke baad hamne aaram kiya aur garm chai ka aanand liya.",
            options = listOf("after", "before", "while", "although"),
            correctIndex = 0,
            fullSentenceEn = "We rested and enjoyed hot chai after finishing our long mountain trek.",
            explanationEn = "Rest and tea followed the completion of the trek.",
            explanationHi = "trek khatm hone ke baad chai aur aaram kiya gaya, isliye 'after' sahi hai.",
            tip = "'After' indicates an event following completion."
        ),
        FillInTheBlankExercise(
            id = "fb_8",
            beforeBlank = "She fell asleep on the couch",
            afterBlank = "she was watching the late-night documentary.",
            hindiMeaning = "Woh sofe par so gayi jab Woh der raat ki dokyoomentree dekh rahi thi.",
            options = listOf("while", "before", "because", "so"),
            correctIndex = 0,
            fullSentenceEn = "She fell asleep on the couch while she was watching the late-night documentary.",
            explanationEn = "Falling asleep occurred during the continuous process of watching TV.",
            explanationHi = "dokyoomentree dekhte-dekhte usee dauran neend aa gayi, isliye 'while' upyukt hai.",
            tip = "'While' connects simultaneous continuous actions."
        ),
        FillInTheBlankExercise(
            id = "fb_9",
            beforeBlank = "___, I thought the store was closed today, but the lights are on!",
            afterBlank = "",
            hindiMeaning = "asal mein, Mujhe lga tha ki aaj dukaan band hai, lekin laiten jal rahi hain!",
            options = listOf("Actually", "Finally", "Then", "Before"),
            correctIndex = 0,
            fullSentenceEn = "Actually, I thought the store was closed today, but the lights are on!",
            explanationEn = "'Actually' is used to state a fact or surprising realization.",
            explanationHi = "'Actually' (asal mein) ka pryog Kisi sachchaee ya ahsas ko vyakt karne ke liye hota hai.",
            tip = "Use 'Actually' to introduce a correction or surprising truth."
        ),
        FillInTheBlankExercise(
            id = "fb_10",
            beforeBlank = "The discussion went on for three hours. ___, we reached an agreement.",
            afterBlank = "",
            hindiMeaning = "charcha teen ghante tak chlee. aakhirkar, Hum ek samjhaute par phunche.",
            options = listOf("Finally", "First", "Because", "Or"),
            correctIndex = 0,
            fullSentenceEn = "The discussion went on for three hours. Finally, we reached an agreement.",
            explanationEn = "'Finally' denotes the long-awaited positive conclusion.",
            explanationHi = "'Finally' (aakhirkar) lanbe intazar ya charcha ke baad antim nteeje ko darshata hai.",
            tip = "Use 'Finally' to mark the end of a long process."
        )
    )

    // ── 4. COMPLETING SHORT CONVERSATIONS (6 items) ─────────────────────────
    val conversationExercises = listOf(
        ConversationCompletionExercise(
            id = "conv_1",
            situation = "Ordering Dinner with a Friend",
            speakerA = "Rahul",
            lineAEn = "Should we order butter chicken or do you want to try the tandoori platter?",
            lineAHi = "kya Humein batar chikan mangana chahiye ya Tum tandooree plaitar aazmana chahte ho?",
            speakerB = "Amit",
            beforeBlankB = "___, let's order the tandoori platter",
            afterBlankB = "it is lighter and less oily.",
            options = listOf(
                "Actually / because",
                "Finally / although",
                "However / so"
            ),
            correctIndex = 0,
            fullLineBEn = "Actually, let's order the tandoori platter because it is lighter and less oily.",
            fullLineBHi = "asal mein, chlie tandooree plaitar mangate hain kyunki Yeh halka aur kam teleey hai.",
            explanationEn = "'Actually' expresses a polite preference, and 'because' explains the health reason.",
            explanationHi = "'Actually' Apni ray vinamrta se rakhta hai, aur 'because' svasthy ka kaaran btata hai.",
            spokenTip = "Pairing 'Actually' + 'because' makes spoken suggestions sound very natural."
        ),
        ConversationCompletionExercise(
            id = "conv_2",
            situation = "Office Team Standup",
            speakerA = "Manager",
            lineAEn = "Can we release the new mobile app update to users this evening?",
            lineAHi = "kya Hum aaj shaam upyogakartaon ke liye naya mobile aip apdet jaree kar sakte hain?",
            speakerB = "Developer",
            beforeBlankB = "The core features are tested; ___, we must fix one small payment bug",
            afterBlankB = "launching it publicly.",
            options = listOf(
                "however / before",
                "so / although",
                "because / after"
            ),
            correctIndex = 0,
            fullLineBEn = "The core features are tested; however, we must fix one small payment bug before launching it publicly.",
            fullLineBHi = "mukhy pheechars test ho chuke hain; halanki, Humein sarvajnik roop se lonch karne se pehle ek bag theek karna hoga.",
            explanationEn = "'However' introduces the remaining hurdle politely, and 'before' specifies the timing precedence.",
            explanationHi = "'However' badha ko grima se btata hai, aur 'before' lonch se pehle kaam poora karne ka kram tay karta hai.",
            spokenTip = "Using 'however' and 'before' is the gold standard for professional status updates."
        ),
        ConversationCompletionExercise(
            id = "conv_3",
            situation = "Catching Up After a Long Time",
            speakerA = "Pooja",
            lineAEn = "It was wonderful meeting you after two whole years!",
            lineAHi = "poore do saal baad aapse milakar bohot achha lga!",
            speakerB = "Sneha",
            beforeBlankB = "Same here! ___, let's stay in touch regularly,",
            afterBlankB = "please send my regards to your family.",
            options = listOf(
                "Anyway / and",
                "Because / but",
                "Although / or"
            ),
            correctIndex = 0,
            fullLineBEn = "Same here! Anyway, let's stay in touch regularly, and please send my regards to your family.",
            fullLineBHi = "Mujhe bhi! khair, chlie niymit sanpark mein rehte hain, aur parivaar ko Mera prnam khiega.",
            explanationEn = "'Anyway' gracefully prepares the conversation for wrapping up, and 'and' adds the warm greeting.",
            explanationHi = "'Anyway' baat ko smetne ke liye aadarsh hai, aur 'and' shubhkamna jodne ka kaam karta hai.",
            spokenTip = "'Anyway' is great to conclude friendly catchups smoothly."
        ),
        ConversationCompletionExercise(
            id = "conv_4",
            situation = "Shopping for Headphones",
            speakerA = "Customer",
            lineAEn = "Does this pair have active noise cancellation for office calls?",
            lineAHi = "kya is hedafon mein ofis kols ke liye ektiv noiz kainsileshan hai?",
            speakerB = "Sales Rep",
            beforeBlankB = "Yes! ___, the battery lasts over 40 hours on a single charge.",
            afterBlankB = "You can take it in matte black ___ silver.",
            options = listOf(
                "Also / or",
                "Although / and",
                "However / but"
            ),
            correctIndex = 0,
            fullLineBEn = "Yes! Also, the battery lasts over 40 hours on a single charge. You can take it in matte black or silver.",
            fullLineBHi = "haan! Iske alawa, baitree ek charj mein 40 ghante se adhik chaltee hai. Aap Ise mait blaik ya silvar mein le sakte hain.",
            explanationEn = "'Also' adds an impressive extra feature, and 'or' presents the available color choices.",
            explanationHi = "'Also' (Iske alawa) atirikt khoobee jodta hai, aur 'or' rangon ka vikalp deta hai.",
            spokenTip = "Use 'Also' to stack positive benefits when highlighting features."
        ),
        ConversationCompletionExercise(
            id = "conv_5",
            situation = "Cooking a New Recipe",
            speakerA = "Son",
            lineAEn = "Mom, how do I make this pasta sauce taste authentic?",
            lineAHi = "maa, Main is pasta sos ko aslee jaisa svadisht kaise bnaoon?",
            speakerB = "Mom",
            beforeBlankB = "___ sauté the garlic in olive oil,",
            afterBlankB = "add the pureed tomatoes and simmer on low flame.",
            options = listOf(
                "First / and then",
                "Although / because",
                "If / while"
            ),
            correctIndex = 0,
            fullLineBEn = "First sauté the garlic in olive oil, and then add the pureed tomatoes and simmer on low flame.",
            fullLineBHi = "pehle jaitoon ke tel mein lahsun bhoonen, aur phir pisa huaa tmatar dalakar dheemee aanch par pkaen.",
            explanationEn = "'First' and 'and then' create a crystal-clear step-by-step recipe sequence.",
            explanationHi = "'First' (pehle) aur 'and then' (aur phir) resipee ke kadmon ko spasht kram mein bandhte hain.",
            spokenTip = "Chronological instructions always shine with 'First... and then...'."
        ),
        ConversationCompletionExercise(
            id = "conv_6",
            situation = "Weekend Travel Weather",
            speakerA = "Kiran",
            lineAEn = "Are we still driving up to the hill station this Saturday?",
            lineAHi = "kya Hum abhi bhi is shnivar hil station jaa rahe hain?",
            speakerB = "Deepak",
            beforeBlankB = "___ the forecast predicts light drizzle,",
            afterBlankB = "we will definitely go ___ the mountain roads remain open.",
            options = listOf(
                "Although / if",
                "Because / when",
                "So / while"
            ),
            correctIndex = 0,
            fullLineBEn = "Although the forecast predicts light drizzle, we will definitely go if the mountain roads remain open.",
            fullLineBHi = "halanki boondabandee ka anuman hai, phir bhi Hum zaroor jaenge agar phadee sadken khulee rheen.",
            explanationEn = "'Although' counters the rain forecast, and 'if' establishes the crucial road safety condition.",
            explanationHi = "'Although' boondabandee ki chinta ko sanbhalta hai, aur 'if' sadak khulee hone ki shart tay karta hai.",
            spokenTip = "Combine 'Although' for concessions and 'if' for conditional dependencies."
        )
    )

    // ── 5. ERROR CORRECTION TASKS (8 high-frequency spoken mistakes) ────────
    val errorCorrectionList = listOf(
        ConjunctionMistakeItem(
            id = "err_1",
            incorrectSentence = "Because I was very tired, so I slept early.",
            correctSentence = "Because I was very tired, I slept early.  (OR: I was very tired, so I slept early.)",
            hindiMeaning = "kyunki Main bohot thka huaa tha, isliye Main jaldi so gaya.",
            mistakeExplanationEn = "Redundancy Error: Never use 'Because' and 'so' together in the same sentence. One subordinating/coordinating conjunction is enough!",
            mistakeExplanationHi = "atirek ki galtee: 'Because' aur 'so' dono ka pryog ek hi vaky mein kabhi n karein. kewal ek hi shabd kaphee hota hai.",
            ruleTitle = "Double Conjunction Trap: Because + So",
            alternativeOption = "I was very tired, so I slept early."
        ),
        ConjunctionMistakeItem(
            id = "err_2",
            incorrectSentence = "Although it was raining heavily, but we went out.",
            correctSentence = "Although it was raining heavily, we went out.  (OR: It was raining heavily, but we went out.)",
            hindiMeaning = "halanki tez baarish ho rahi thi, lekin Hum bahar gaye.",
            mistakeExplanationEn = "Redundancy Error: Never pair 'Although' with 'but'. 'Although' already establishes the contrast.",
            mistakeExplanationHi = "galtee: 'Although' ke saath 'but' kabhi n lgaen. 'Although' pehle se hi virodh (contrast) ka bhav poora kar deta hai.",
            ruleTitle = "Double Concession Trap: Although + But",
            alternativeOption = "It was raining heavily, but we went out."
        ),
        ConjunctionMistakeItem(
            id = "err_3",
            incorrectSentence = "I will call you if I will reach Delhi.",
            correctSentence = "I will call you when I reach Delhi.  (OR:...if I reach Delhi.)",
            hindiMeaning = "jab Main Delhi phunchoonga toh Aapko phone kroonga.",
            mistakeExplanationEn = "Tense Error: Do NOT use future tense ('will') inside the 'if / when' clause. Use Simple Present ('reach', not 'will reach').",
            mistakeExplanationHi = "kal ki galtee: 'If' ya 'When' vale hisse mein 'will' nahi lgaya jaata. wahan Simple Present (reach) ka pryog karein.",
            ruleTitle = "No 'Will' in If/When Clause",
            alternativeOption = "I will call you when I reach Delhi."
        ),
        ConjunctionMistakeItem(
            id = "err_4",
            incorrectSentence = "He didn't study for the exam, because he failed.",
            correctSentence = "He didn't study for the exam, so he failed.  (OR: He failed because he didn't study.)",
            hindiMeaning = "Usne padhaee nahi ki, isliye Woh phel ho gaya.",
            mistakeExplanationEn = "Logic Reversal: Failing was the result, not the cause! 'So' belongs before the result, or put 'because' before the lack of study.",
            mistakeExplanationHi = "tark ulatne ki galtee: phel hona nteeja hai, vajah nahi! nteeje se pehle 'so' aata hai ('so he failed').",
            ruleTitle = "Cause vs Result Logic Reversal",
            alternativeOption = "He failed because he didn't study."
        ),
        ConjunctionMistakeItem(
            id = "err_5",
            incorrectSentence = "I like tea also coffee.",
            correctSentence = "I like tea and also coffee.  (OR: I like both tea and coffee.)",
            hindiMeaning = "Mujhe chai aur coffee dono pasand hain.",
            mistakeExplanationEn = "'Also' is an adverb, not a pure coordinating conjunction for joining nouns. Use 'and also' or 'and'.",
            mistakeExplanationHi = "'Also' seedhe do sanjnyaon ko nahi jod sakta. 'and' ya 'and also' ka pryog karein.",
            ruleTitle = "Joining Nouns with 'And', Not Just 'Also'",
            alternativeOption = "I like both tea and coffee."
        ),
        ConjunctionMistakeItem(
            id = "err_6",
            incorrectSentence = "Before to leave the house, lock the windows.",
            correctSentence = "Before leaving the house, lock the windows.  (OR: Before you leave the house...)",
            hindiMeaning = "ghar se nikalne se pehle khidkiyan band kar den.",
            mistakeExplanationEn = "Preposition/Conjunction Verb Form: 'Before' takes a gerund (-ing) when followed directly by a verb, never 'to + verb'.",
            mistakeExplanationHi = "'Before' ke turant baad kriya aane par 'to leave' nahi, balki gerund 'leaving' (-ing) lagta hai.",
            ruleTitle = "Before / After + Gerund (-ing)",
            alternativeOption = "Before you leave the house, lock the windows."
        ),
        ConjunctionMistakeItem(
            id = "err_7",
            incorrectSentence = "He was talking on the phone during he was driving.",
            correctSentence = "He was talking on the phone while he was driving.",
            hindiMeaning = "Woh gaadi chlate samay phone par baat kar raha tha.",
            mistakeExplanationEn = "'During' is followed by a NOUN (e.g. 'during the journey'), while 'while' is used with a CLAUSE (subject + verb, e.g. 'while he was driving').",
            mistakeExplanationHi = "'During' ke baad Noun aata hai ('during the trip'), jabki 'while' ke baad poora vaky (Subject + Verb) aata hai.",
            ruleTitle = "While (Clause) vs During (Noun)",
            alternativeOption = "He was talking on the phone during his drive."
        ),
        ConjunctionMistakeItem(
            id = "err_8",
            incorrectSentence = "Call me if you will finish your work.",
            correctSentence = "Call me when you finish your work.",
            hindiMeaning = "jab Aap Apna kaam khatm kar len toh Mujhe kol karein.",
            mistakeExplanationEn = "Use 'when' (definite timing) and simple present ('finish'), not 'if you will finish'.",
            mistakeExplanationHi = "kaam khatm hone ke nishchit samay ke liye 'when' aur Simple Present ('finish') ka pryog karein.",
            ruleTitle = "When + Present Tense for Future Timing",
            alternativeOption = "Call me as soon as you finish your work."
        )
    )

    // ── 6. 10-QUESTION MIXED REVIEW QUIZ ────────────────────────────────────
    val reviewQuizQuestions = listOf(
        ConjunctionQuizQuestion(
            id = "quiz_1",
            questionEn = "I was feeling sleepy, ___ I washed my face with cold water.",
            questionHi = "Mujhe neend aa rahi thi, ___ mainne thande paani se munh dhoya.",
            options = listOf("so", "because", "although", "or"),
            correctIndex = 0,
            explanationEn = "Washing the face is the direct result (consequence) of feeling sleepy, so 'so' is correct.",
            explanationHi = "munh dhona neend aane ka seedha prinam hai, isliye 'so' (isliye) sahi hai.",
            category = "Basic: Result"
        ),
        ConjunctionQuizQuestion(
            id = "quiz_2",
            questionEn = "We didn't go to the beach ___ the weather forecast warned of heavy lightning.",
            questionHi = "Hum samudra tat par nahi gaye ___ mausam vibhag ne bharee aakasheey bijlee ki chetavnee di thi.",
            options = listOf("because", "so", "but", "while"),
            correctIndex = 0,
            explanationEn = "The weather warning was the direct cause (reason) for not going to the beach.",
            explanationHi = "mausam ki chetavnee n jaane ki aslee vajah (kaaran) thi, isliye 'because' aaega.",
            category = "Basic: Reason"
        ),
        ConjunctionQuizQuestion(
            id = "quiz_3",
            questionEn = "Which sentence is GRAMMATICALLY CORRECT?",
            questionHi = "kaun sa vaky vyakaran ki drishti se sahi hai?",
            options = listOf(
                "Because it was hot, so we turned on the AC.",
                "Because it was hot, we turned on the AC.",
                "Although it was hot, but we turned on the AC.",
                "Because it was hot and so we turned on the AC."
            ),
            correctIndex = 1,
            explanationEn = "Never use 'Because' and 'so' together in the same sentence. Option 2 is perfectly balanced.",
            explanationHi = "ek hi vaky mein 'Because' aur 'so' dono ek saath kabhi nahi aate. vikalp 2 bilkul sahi hai.",
            category = "Error Trap: Redundancy"
        ),
        ConjunctionQuizQuestion(
            id = "quiz_4",
            questionEn = "___ he has a busy schedule, he always finds time to exercise.",
            questionHi = "___ Uska shedyool bohot vyast rehta hai, phir bhi Woh kasarat ke liye samay nikal hi leta hai.",
            options = listOf("Although", "Because", "So", "Or"),
            correctIndex = 0,
            explanationEn = "Exercising despite a busy schedule is a positive concession, introduced by 'Although'.",
            explanationHi = "vyast dinacharya ke bavjood samay nikalna ek prashansneey rukavat ko par karna hai, isliye 'Although' (halanki) lgega.",
            category = "Useful: Concession"
        ),
        ConjunctionQuizQuestion(
            id = "quiz_5",
            questionEn = "Please make sure to back up all your project files ___ shutting down your computer.",
            questionHi = "computer band karne se ___ hamesha Apni Sabhi project failon ka baikaap lena sunishchit karein.",
            options = listOf("before", "after", "while", "since"),
            correctIndex = 0,
            explanationEn = "Backing up must happen chronologically prior to shutdown.",
            explanationHi = "baikaap lene ka kaam computer band karne se pehle hona chahiye, isliye 'before' sahi hai.",
            category = "Useful: Time Sequence"
        ),
        ConjunctionQuizQuestion(
            id = "quiz_6",
            questionEn = "She was taking detailed notes ___ the professor was explaining the experiment.",
            questionHi = "Woh vistrit nots le rahi thi ___ prophesar pryog samjha rahe the.",
            options = listOf("while", "during", "before", "because"),
            correctIndex = 0,
            explanationEn = "Both continuous actions were happening simultaneously. 'While' is followed by a clause (subject + verb).",
            explanationHi = "dono kaam ek hi samay mein saath-saath chal rahe the. 'While' ke baad poora vaky aata hai.",
            category = "Useful: Simultaneous Action"
        ),
        ConjunctionQuizQuestion(
            id = "quiz_7",
            questionEn = "I will message you ___ I arrive at the metro station.",
            questionHi = "jab Main metro station phunchoonga ___ Aapko message kroonga.",
            options = listOf("when", "if I will", "when I will", "during"),
            correctIndex = 0,
            explanationEn = "Use 'when' with simple present ('when I arrive'). Never use 'will' inside the when-clause!",
            explanationHi = "'When' ke saath Simple Present ('arrive') ka pryog karein. When-clause mein 'will' kabhi n lgaen.",
            category = "Grammar Rule: Future Time Clause"
        ),
        ConjunctionQuizQuestion(
            id = "quiz_8",
            questionEn = "\"I thought you were from Delhi!\" — \"___, I was born in Jaipur, but I grew up in Delhi.\"",
            questionHi = "\"Mujhe lga tha Aap Delhi se hain!\" — \"___, Mera janm Jaipur mein huaa tha, lekin Main Delhi mein pla-badha.\"",
            options = listOf("Actually", "Finally", "Then", "First"),
            correctIndex = 0,
            explanationEn = "'Actually' politely clarifies a friendly misconception with real facts.",
            explanationHi = "'Actually' (asal mein) ka pryog Kisi galataphahmee ko vinamrta se spasht karne ke liye kiya jaata hai.",
            category = "Spoken Connector: Actually"
        ),
        ConjunctionQuizQuestion(
            id = "quiz_9",
            questionEn = "We had a long discussion. ___, we agreed on the marketing budget.",
            questionHi = "Hamari lanbee charcha huee. ___, Hum marketing bajat par sahamat ho gaye.",
            options = listOf("Finally", "First", "Because", "Or"),
            correctIndex = 0,
            explanationEn = "'Finally' marks the positive conclusion of a prolonged process.",
            explanationHi = "'Finally' (aakhirkar) lanbee prakriya ke sukhad smapan ko darshata hai.",
            category = "Spoken Connector: Finally"
        ),
        ConjunctionQuizQuestion(
            id = "quiz_10",
            questionEn = "Choose the best connector to politely change topic or wrap up: \"___, I should get going now.\"",
            questionHi = "batcheet ko smetne ya vida lene ke liye sabse upyukt shabd chunen: \"___, Mujhe ab chalna chahiye.\"",
            options = listOf("Anyway", "Because", "Although", "While"),
            correctIndex = 0,
            explanationEn = "'Anyway' is the premier spoken transition for steering conversation or saying goodbye.",
            explanationHi = "'Anyway' (khair) baat ko smetne aur vida lene ka sabse svabhavik bolchal ka shabd hai.",
            category = "Spoken Connector: Anyway"
        )
    )
}
