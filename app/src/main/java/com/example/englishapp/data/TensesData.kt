package com.example.englishapp.data

data class TenseStructure(
    val typeNameEn: String,
    val typeNameHi: String,
    val formula: String,
    val examples: List<TenseExample>
)

data class TenseExample(
    val english: String,
    val hindi: String,
    val note: String? = null
)

data class TenseRuleChartRow(
    val subjectGroup: String,
    val helpingVerb: String,
    val mainVerbForm: String,
    val tip: String? = null
)

data class TenseInfo(
    val id: String,
    val number: Int,
    val timeCategory: String, // Present, Past, Future
    val nameEn: String,
    val nameHi: String,
    val definitionEn: String,
    val definitionHi: String,
    val usagePointersEn: List<String>,
    val usagePointersHi: List<String>,
    val chartTitleEn: String,
    val chartTitleHi: String,
    val chartRows: List<TenseRuleChartRow>,
    val specialRuleNoteEn: String? = null,
    val specialRuleNoteHi: String? = null,
    val structures: List<TenseStructure>,
    val quickSummaryFormula: String,
    val goldenExample: String
)

data class TenseSummaryRow(
    val number: Int,
    val time: String,
    val form: String,
    val nameEn: String,
    val nameHi: String,
    val helpingVerb: String,
    val verbForm: String,
    val exampleEn: String,
    val exampleHi: String
)

object TensesRepository {

    val summaryChartList: List<TenseSummaryRow> = listOf(
        TenseSummaryRow(
            number = 1,
            time = "Present",
            form = "Simple",
            nameEn = "Present Simple",
            nameHi = "samany vartman",
            helpingVerb = "do / does (Neg/Q)",
            verbForm = "V1 (s/es in Aff)",
            exampleEn = "I play cricket.",
            exampleHi = "Main cricket khelta hoon."
        ),
        TenseSummaryRow(
            number = 2,
            time = "Present",
            form = "Continuous",
            nameEn = "Present Continuous",
            nameHi = "apoorn vartman",
            helpingVerb = "is / am / are",
            verbForm = "V1 + ing",
            exampleEn = "I am playing cricket.",
            exampleHi = "Main cricket khel raha hoon."
        ),
        TenseSummaryRow(
            number = 3,
            time = "Present",
            form = "Perfect",
            nameEn = "Present Perfect",
            nameHi = "poorn vartman",
            helpingVerb = "has / have",
            verbForm = "V3 (Past Participle)",
            exampleEn = "I have played cricket.",
            exampleHi = "Maine cricket khel liya hai."
        ),
        TenseSummaryRow(
            number = 4,
            time = "Present",
            form = "Perfect Continuous",
            nameEn = "Present Perf. Continuous",
            nameHi = "poornapoorn vartman",
            helpingVerb = "has / have been",
            verbForm = "V1 + ing (+ since/for)",
            exampleEn = "I have been playing since morning.",
            exampleHi = "Main subah se khel raha hoon."
        ),
        TenseSummaryRow(
            number = 5,
            time = "Past",
            form = "Simple",
            nameEn = "Past Simple",
            nameHi = "samany bhootkal",
            helpingVerb = "did (Neg/Q only)",
            verbForm = "V2 (Aff) / V1 (with did)",
            exampleEn = "I played cricket yesterday.",
            exampleHi = "Maine kal cricket khela."
        ),
        TenseSummaryRow(
            number = 6,
            time = "Past",
            form = "Continuous",
            nameEn = "Past Continuous",
            nameHi = "apoorn bhootkal",
            helpingVerb = "was / were",
            verbForm = "V1 + ing",
            exampleEn = "I was playing cricket.",
            exampleHi = "Main cricket khel raha tha."
        ),
        TenseSummaryRow(
            number = 7,
            time = "Past",
            form = "Perfect",
            nameEn = "Past Perfect",
            nameHi = "poorn bhootkal",
            helpingVerb = "had",
            verbForm = "V3",
            exampleEn = "I had played cricket.",
            exampleHi = "Main cricket khel chuka tha."
        ),
        TenseSummaryRow(
            number = 8,
            time = "Past",
            form = "Perfect Continuous",
            nameEn = "Past Perf. Continuous",
            nameHi = "poornapoorn bhootkal",
            helpingVerb = "had been",
            verbForm = "V1 + ing (+ since/for)",
            exampleEn = "I had been playing for 2 hours.",
            exampleHi = "Main 2 ghante se khel raha tha."
        ),
        TenseSummaryRow(
            number = 9,
            time = "Future",
            form = "Simple",
            nameEn = "Future Simple",
            nameHi = "samany bhvishykal",
            helpingVerb = "will",
            verbForm = "V1 (Base form)",
            exampleEn = "I will play cricket tomorrow.",
            exampleHi = "Main kal cricket khelunga."
        ),
        TenseSummaryRow(
            number = 10,
            time = "Future",
            form = "Continuous",
            nameEn = "Future Continuous",
            nameHi = "apoorn bhvishykal",
            helpingVerb = "will be",
            verbForm = "V1 + ing",
            exampleEn = "I will be playing cricket.",
            exampleHi = "Main cricket khel raha hoonga."
        ),
        TenseSummaryRow(
            number = 11,
            time = "Future",
            form = "Perfect",
            nameEn = "Future Perfect",
            nameHi = "poorn bhvishykal",
            helpingVerb = "will have",
            verbForm = "V3",
            exampleEn = "I will have played cricket by 5 PM.",
            exampleHi = "Main 5 baje tak cricket khel chuka hoonga."
        ),
        TenseSummaryRow(
            number = 12,
            time = "Future",
            form = "Perfect Continuous",
            nameEn = "Future Perf. Continuous",
            nameHi = "poornapoorn bhvishykal",
            helpingVerb = "will have been",
            verbForm = "V1 + ing (+ for/by)",
            exampleEn = "I will have been playing for 2 hours.",
            exampleHi = "Main 2 ghante se khel raha hoonga."
        )
    )

    val allTenses: List<TenseInfo> = listOf(
        // 1. Present Simple
        TenseInfo(
            id = "present_simple",
            number = 1,
            timeCategory = "Present",
            nameEn = "Present Simple (Present Indefinite)",
            nameHi = "Present Simple (samany vartman kal)",
            definitionEn = "Used for daily routines, regular habits, universal truths, and general facts that are true in general or happen repeatedly.",
            definitionHi = "Daily routine (dinacharya), regular aadat (aadten), universal sach (prakritik saty) aur general facts batane ke liye use hota hai jo aamtaur par hote hain.",
            usagePointersEn = listOf(
                "Daily Routines: 'I wake up at 6 AM.'",
                "Regular Habits: 'She drinks tea every morning.'",
                "Universal Truths: 'The Sun rises in the East.'"
            ),
            usagePointersHi = listOf(
                "Rozana ki aadat: 'I wake up at 6 AM.' (Main subah 6 baje uthta hoon.)",
                "Niyamit kaam: 'She drinks tea every morning.' (Woh roz subah chai peeti hai.)",
                "Kudrati sach: 'The Sun rises in the East.' (Suraj poorva se nikalta hai.)"
            ),
            chartTitleEn = "Subject & Verb / do-does Chart",
            chartTitleHi = "Subject, s/es aur do/does ka niyam",
            chartRows = listOf(
                TenseRuleChartRow(
                    subjectGroup = "He / She / It / Singular Noun (Rahul, Boy)",
                    helpingVerb = "does (in Negative & Questions)",
                    mainVerbForm = "V1 + s/es (in Affirmative)",
                    tip = "Add -es if verb ends in -ch, -sh, -ss, -x, -o (e.g. watches, goes)."
                ),
                TenseRuleChartRow(
                    subjectGroup = "I / You / We / They / Plural Noun (Students)",
                    helpingVerb = "do (in Negative & Questions)",
                    mainVerbForm = "Base V1 (No s/es)",
                    tip = "No s/es is ever added to the verb with I, You, We, They."
                )
            ),
            specialRuleNoteEn = "Important: Affirmative sentences do not take 'do/does'. In Negative and Question sentences, when 'do/does' is used, the main verb ALWAYS stays in base form (V1) without s/es!",
            specialRuleNoteHi = "Dhyan dein: Affirmative mein 'do/does' nahi lagta, sidha V1 ya V1+s/es lagta hai. Negative aur Questions mein jab 'do/does' lag jaye, toh verb hamesha base V1 rehti hai (s/es hat jata hai)!",
            structures = listOf(
                TenseStructure(
                    typeNameEn = "1. Affirmative (Positive)",
                    typeNameHi = "1. skaratmak (Affirmative)",
                    formula = "Subject + V1 (s/es) + Object",
                    examples = listOf(
                        TenseExample(
                            english = "I drink tea every morning.",
                            hindi = "Main roz subah chai peeta hoon."
                        ),
                        TenseExample(
                            english = "She speaks English fluently.",
                            hindi = "Woh dharaprwah English bolti hai.",
                            note = "Subject 'She' is singular, so 'speak' becomes 'speaks'."
                        )
                    )
                ),
                TenseStructure(
                    typeNameEn = "2. Negative",
                    typeNameHi = "2. nkaratmak (Negative)",
                    formula = "Subject + do/does + not + V1 + Object",
                    examples = listOf(
                        TenseExample(
                            english = "I do not eat junk food.",
                            hindi = "Main junk food nahi khata hoon."
                        ),
                        TenseExample(
                            english = "He does not watch television.",
                            hindi = "Woh television nahi dekhta hai.",
                            note = "'does' already has -es, so 'watch' stays V1."
                        )
                    )
                ),
                TenseStructure(
                    typeNameEn = "3. Interrogative (Yes/No Question)",
                    typeNameHi = "3. prashnvachak (Interrogative)",
                    formula = "Do/Does + Subject + V1 + Object?",
                    examples = listOf(
                        TenseExample(
                            english = "Do you learn English daily?",
                            hindi = "Kya aap roz English seekhte hain?"
                        ),
                        TenseExample(
                            english = "Does he live in Delhi?",
                            hindi = "Kya woh Delhi mein rehta hai?"
                        )
                    )
                ),
                TenseStructure(
                    typeNameEn = "4. WH-Question",
                    typeNameHi = "4. WH-prashn (WH-Question)",
                    formula = "WH-word + do/does + Subject + V1 + Object?",
                    examples = listOf(
                        TenseExample(
                            english = "Where do you work?",
                            hindi = "Aap kahan kaam karte hain?"
                        ),
                        TenseExample(
                            english = "Why does she wake up so early?",
                            hindi = "Woh itni subah kyun uthti hai?"
                        )
                    )
                )
            ),
            quickSummaryFormula = "S + V1(s/es) + O | S + do/does + not + V1",
            goldenExample = "I speak English. / She speaks English."
        ),

        // 2. Present Continuous
        TenseInfo(
            id = "present_continuous",
            number = 2,
            timeCategory = "Present",
            nameEn = "Present Continuous (Progressive)",
            nameHi = "Present Continuous (apoorn vartman kal)",
            definitionEn = "Used for an action that is currently happening right now at the time of speaking, or temporary activities ongoing in current days.",
            definitionHi = "Jo kaam bolte waqt abhi is pal chal raha hai ('raha hai / rahi hai / rahe hain'), ya in dino temporary roop se jari hai.",
            usagePointersEn = listOf(
                "Happening right now: 'I am reading a book.'",
                "Temporary ongoing situation: 'He is staying with his friend this week.'"
            ),
            usagePointersHi = listOf(
                "Is waqt chal raha kaam: 'I am reading a book.' (Main kitaab padh raha hoon.)",
                "Temporary ongoing kaam: 'He is learning guitar this month.' (Woh is mahine guitar seekh raha hai.)"
            ),
            chartTitleEn = "Subject & Helping Verb (is / am / are) Chart",
            chartTitleHi = "is / am / are + V-ing ka niyam",
            chartRows = listOf(
                TenseRuleChartRow(
                    subjectGroup = "I",
                    helpingVerb = "am",
                    mainVerbForm = "V1 + ing (eating, speaking)",
                    tip = "Only 'I' uses 'am'."
                ),
                TenseRuleChartRow(
                    subjectGroup = "He / She / It / Singular (Aman, Girl)",
                    helpingVerb = "is",
                    mainVerbForm = "V1 + ing (working, cooking)",
                    tip = "Singular subjects take 'is'."
                ),
                TenseRuleChartRow(
                    subjectGroup = "You / We / They / Plural (Friends)",
                    helpingVerb = "are",
                    mainVerbForm = "V1 + ing (playing, learning)",
                    tip = "Plural subjects and 'You' take 'are'."
                )
            ),
            specialRuleNoteEn = "Important: Always add '-ing' to the 1st form of the verb (V1). For verbs ending in 'e', drop the 'e' before adding -ing (write -> writing).",
            specialRuleNoteHi = "Dhyan dein: Helping verb (is/am/are) ke saath hamesha V1 + ing lagta hai. Agar verb 'e' par khatam ho toh 'e' hatakar -ing lagayein (write -> writing).",
            structures = listOf(
                TenseStructure(
                    typeNameEn = "1. Affirmative",
                    typeNameHi = "1. skaratmak (Affirmative)",
                    formula = "Subject + is/am/are + V1-ing + Object",
                    examples = listOf(
                        TenseExample(
                            english = "I am writing a letter.",
                            hindi = "Main ek patra likh raha hoon."
                        ),
                        TenseExample(
                            english = "They are playing football in the ground.",
                            hindi = "Ve maidan mein football khel rahe hain."
                        )
                    )
                ),
                TenseStructure(
                    typeNameEn = "2. Negative",
                    typeNameHi = "2. nkaratmak (Negative)",
                    formula = "Subject + is/am/are + not + V1-ing + Object",
                    examples = listOf(
                        TenseExample(
                            english = "I am not sleeping.",
                            hindi = "Main so nahi raha hoon."
                        ),
                        TenseExample(
                            english = "She is not cooking food today.",
                            hindi = "Woh aaj khana nahi bana rahi hai."
                        )
                    )
                ),
                TenseStructure(
                    typeNameEn = "3. Interrogative",
                    typeNameHi = "3. prashnvachak (Interrogative)",
                    formula = "Is/Am/Are + Subject + V1-ing + Object?",
                    examples = listOf(
                        TenseExample(
                            english = "Are you listening to music?",
                            hindi = "Kya aap sangeet sun rahe hain?"
                        ),
                        TenseExample(
                            english = "Is it raining outside?",
                            hindi = "Kya bahar baarish ho rahi hai?"
                        )
                    )
                ),
                TenseStructure(
                    typeNameEn = "4. WH-Question",
                    typeNameHi = "4. WH-prashn (WH-Question)",
                    formula = "WH-word + is/am/are + Subject + V1-ing + Object?",
                    examples = listOf(
                        TenseExample(
                            english = "What are you doing right now?",
                            hindi = "Aap abhi kya kar rahe hain?"
                        ),
                        TenseExample(
                            english = "Where is he going?",
                            hindi = "Woh kahan ja raha hai?"
                        )
                    )
                )
            ),
            quickSummaryFormula = "S + is/am/are + V-ing + O",
            goldenExample = "I am learning English."
        ),

        // 3. Present Perfect
        TenseInfo(
            id = "present_perfect",
            number = 3,
            timeCategory = "Present",
            nameEn = "Present Perfect",
            nameHi = "Present Perfect (poorn vartman kal)",
            definitionEn = "Used for an action that has just finished recently, or a past experience whose result/impact is connected to the present.",
            definitionHi = "Jo kaam abhi-abhi haal hi mein pura hua hai ('chuka hai / liya hai / kiya hai'), ya past ka anubhav jiska asar abhi present mein hai.",
            usagePointersEn = listOf(
                "Just finished recently: 'I have eaten lunch.' (Not hungry now)",
                "Life experience: 'She has visited Mumbai twice.'",
                "Recent completed action: 'They have arrived.'"
            ),
            usagePointersHi = listOf(
                "Abhi haal mein pura hua kaam: 'I have eaten lunch.' (Maine lunch kar liya hai.)",
                "Zindagi ka anubhav: 'Have you seen this film?' (Kya aapne yeh film dekhi hai?)"
            ),
            chartTitleEn = "Subject & Helping Verb (has / have) Chart",
            chartTitleHi = "has / have + V3 ka niyam",
            chartRows = listOf(
                TenseRuleChartRow(
                    subjectGroup = "He / She / It / Singular Noun",
                    helpingVerb = "has",
                    mainVerbForm = "V3 (Past Participle)",
                    tip = "Example verbs: gone, written, seen, finished, bought."
                ),
                TenseRuleChartRow(
                    subjectGroup = "I / You / We / They / Plural Noun",
                    helpingVerb = "have",
                    mainVerbForm = "V3 (Past Participle)",
                    tip = "Always use the 3rd form of the verb (V3) after has/have."
                )
            ),
            specialRuleNoteEn = "Important: Whenever 'has' or 'have' is used as a helping verb in perfect tense, the main verb MUST be in its 3rd form (V3), never V1 or V2!",
            specialRuleNoteHi = "Dhyan dein: Present Perfect mein has/have ke baad hamesha Verb ki 3rd form (V3) lagti hai (go -> gone, finish -> finished).",
            structures = listOf(
                TenseStructure(
                    typeNameEn = "1. Affirmative",
                    typeNameHi = "1. skaratmak (Affirmative)",
                    formula = "Subject + has/have + V3 + Object",
                    examples = listOf(
                        TenseExample(
                            english = "I have finished my homework.",
                            hindi = "Maine apna homework pura kar liya hai."
                        ),
                        TenseExample(
                            english = "She has reached the office safely.",
                            hindi = "Woh surakshit office pahunch chuki hai."
                        )
                    )
                ),
                TenseStructure(
                    typeNameEn = "2. Negative",
                    typeNameHi = "2. nkaratmak (Negative)",
                    formula = "Subject + has/have + not + V3 + Object",
                    examples = listOf(
                        TenseExample(
                            english = "I have not seen that new movie.",
                            hindi = "Maine woh nayi movie nahi dekhi hai."
                        ),
                        TenseExample(
                            english = "He has not received the email yet.",
                            hindi = "Use abhi tak email nahi mila hai."
                        )
                    )
                ),
                TenseStructure(
                    typeNameEn = "3. Interrogative",
                    typeNameHi = "3. prashnvachak (Interrogative)",
                    formula = "Has/Have + Subject + V3 + Object?",
                    examples = listOf(
                        TenseExample(
                            english = "Have you eaten dinner?",
                            hindi = "Kya aapne dinner kar liya hai?"
                        ),
                        TenseExample(
                            english = "Has she locked the door?",
                            hindi = "Kya usne darwaza lock kar diya hai?"
                        )
                    )
                ),
                TenseStructure(
                    typeNameEn = "4. WH-Question",
                    typeNameHi = "4. WH-prashn (WH-Question)",
                    formula = "WH-word + has/have + Subject + V3 + Object?",
                    examples = listOf(
                        TenseExample(
                            english = "Where have you parked the car?",
                            hindi = "Aapne car kahan park ki hai?"
                        ),
                        TenseExample(
                            english = "What has he decided?",
                            hindi = "Usne kya faisla kiya hai?"
                        )
                    )
                )
            ),
            quickSummaryFormula = "S + has/have + V3 + O",
            goldenExample = "I have completed the lesson."
        ),

        // 4. Present Perfect Continuous
        TenseInfo(
            id = "present_perfect_continuous",
            number = 4,
            timeCategory = "Present",
            nameEn = "Present Perfect Continuous",
            nameHi = "Present Perfect Continuous (poornapoorn vartman kal)",
            definitionEn = "Used for an action that started in the past and is still continuing right now in the present, usually mentioning time with 'since' or 'for'.",
            definitionHi = "Aisa kaam jo past mein shuru hua tha aur abhi present mein bhi lagatar chal raha hai (samay ke saath 'se' batane ke liye since/for lagta hai).",
            usagePointersEn = listOf(
                "Ongoing duration: 'I have been studying for 2 hours.'",
                "Started at specific point: 'She has been working here since morning.'"
            ),
            usagePointersHi = listOf(
                "Samay ki lambai (Duration): 'for 2 hours' (2 ghante se)",
                "Shuruwat ka bindu (Point of time): 'since morning' (subah se)"
            ),
            chartTitleEn = "Helping Verb & Time (Since vs For) Chart",
            chartTitleHi = "has/have been aur Since / For ka niyam",
            chartRows = listOf(
                TenseRuleChartRow(
                    subjectGroup = "He / She / It / Singular",
                    helpingVerb = "has been",
                    mainVerbForm = "V1 + ing",
                    tip = "Use with singular subjects."
                ),
                TenseRuleChartRow(
                    subjectGroup = "I / You / We / They / Plural",
                    helpingVerb = "have been",
                    mainVerbForm = "V1 + ing",
                    tip = "Use with plural subjects and 'I', 'You'."
                ),
                TenseRuleChartRow(
                    subjectGroup = "Since vs For Rule",
                    helpingVerb = "Since = Point of Time",
                    mainVerbForm = "For = Period of Time",
                    tip = "Since morning, since 2020, since 4 PM vs For 2 hours, for 5 days, for 3 years."
                )
            ),
            specialRuleNoteEn = "Important: 'Since' is used for exact starting points (since 9 AM, since Monday). 'For' is used for a counted duration of time (for 3 hours, for 10 minutes).",
            specialRuleNoteHi = "Dhyan dein: 'Since' shuruwat ke pakke samay ke liye lagta hai (since 9 AM, since Monday, since 2021). 'For' ginti wale samay (duration) ke liye lagta hai (for 3 hours, for 5 days).",
            structures = listOf(
                TenseStructure(
                    typeNameEn = "1. Affirmative",
                    typeNameHi = "1. skaratmak (Affirmative)",
                    formula = "Subject + has/have been + V1-ing + Object + since/for + Time",
                    examples = listOf(
                        TenseExample(
                            english = "I have been studying English since morning.",
                            hindi = "Main subah se English padh raha hoon."
                        ),
                        TenseExample(
                            english = "She has been working here for two years.",
                            hindi = "Woh yahan do saal se kaam kar rahi hai."
                        )
                    )
                ),
                TenseStructure(
                    typeNameEn = "2. Negative",
                    typeNameHi = "2. nkaratmak (Negative)",
                    formula = "Subject + has/have + not + been + V1-ing + Object + since/for + Time",
                    examples = listOf(
                        TenseExample(
                            english = "It has not been raining since yesterday.",
                            hindi = "Kal se baarish nahi ho rahi hai."
                        ),
                        TenseExample(
                            english = "They have not been playing for an hour.",
                            hindi = "Ve ek ghante se nahi khel rahe hain."
                        )
                    )
                ),
                TenseStructure(
                    typeNameEn = "3. Interrogative",
                    typeNameHi = "3. prashnvachak (Interrogative)",
                    formula = "Has/Have + Subject + been + V1-ing + Object + since/for + Time?",
                    examples = listOf(
                        TenseExample(
                            english = "Have you been waiting for a long time?",
                            hindi = "Kya aap kafi der se intezar kar rahe hain?"
                        ),
                        TenseExample(
                            english = "Has he been reading since 3 PM?",
                            hindi = "Kya woh dopahar 3 baje se padh raha hai?"
                        )
                    )
                ),
                TenseStructure(
                    typeNameEn = "4. WH-Question",
                    typeNameHi = "4. WH-prashn (WH-Question)",
                    formula = "WH-word + has/have + Subject + been + V1-ing + Object + since/for + Time?",
                    examples = listOf(
                        TenseExample(
                            english = "How long have you been living in this city?",
                            hindi = "Aap is shahar mein kab se reh rahe hain?"
                        ),
                        TenseExample(
                            english = "Why has she been crying for ten minutes?",
                            hindi = "Woh das minute se kyun ro rahi hai?"
                        )
                    )
                )
            ),
            quickSummaryFormula = "S + has/have been + V-ing + O + since/for + Time",
            goldenExample = "I have been reading since 8 AM."
        ),

        // 5. Past Simple
        TenseInfo(
            id = "past_simple",
            number = 5,
            timeCategory = "Past",
            nameEn = "Past Simple (Past Indefinite)",
            nameHi = "Past Simple (samany bhootkal)",
            definitionEn = "Used for completed actions that happened at a specific time in the past.",
            definitionHi = "Beete hue samay mein jo kaam khatam/pura ho gaya ('aaya, gaya, dekha, bola').",
            usagePointersEn = listOf(
                "Completed past action: 'I watched a film yesterday.'",
                "Past series of actions: 'He woke up, brushed his teeth, and left.'",
                "Past habit: 'We played football in school.'"
            ),
            usagePointersHi = listOf(
                "Beete samay ka kaam: 'I called him yesterday.' (Maine kal use phone kiya tha.)",
                "Bita hua din: 'She bought a bag last week.' (Usne pichle hafte bag khareeda.)"
            ),
            chartTitleEn = "Subject, V2, and 'did' Chart",
            chartTitleHi = "V2 aur 'did' ka niyam",
            chartRows = listOf(
                TenseRuleChartRow(
                    subjectGroup = "Affirmative Sentences (All Subjects)",
                    helpingVerb = "None (No helping verb!)",
                    mainVerbForm = "V2 (Second form of verb)",
                    tip = "Example: go -> went, see -> saw, play -> played, buy -> bought."
                ),
                TenseRuleChartRow(
                    subjectGroup = "Negative & Questions (All Subjects)",
                    helpingVerb = "did (for all: I, You, He, She, They)",
                    mainVerbForm = "Base V1 (Verb reverts to 1st form!)",
                    tip = "Once 'did' comes, the verb ALWAYS becomes base V1 (e.g. didn't go, NOT didn't went)."
                )
            ),
            specialRuleNoteEn = "Golden Rule: 'did' is already in the past form! When 'did' appears in a sentence, the main verb ALWAYS reverts to its base form (V1). Never say 'did went' or 'did saw'!",
            specialRuleNoteHi = "Golden Rule: 'did' pehle se hi past form hai! Sentence mein 'did' aate hi verb hamesha 1st form (V1) ho jati hai. Kabhi bhi 'did went' ya 'did called' na kahein!",
            structures = listOf(
                TenseStructure(
                    typeNameEn = "1. Affirmative",
                    typeNameHi = "1. skaratmak (Affirmative)",
                    formula = "Subject + V2 + Object",
                    examples = listOf(
                        TenseExample(
                            english = "I watched a movie yesterday.",
                            hindi = "Maine kal ek movie dekhi."
                        ),
                        TenseExample(
                            english = "She called me last night.",
                            hindi = "Usne kal raat mujhe call kiya tha."
                        )
                    )
                ),
                TenseStructure(
                    typeNameEn = "2. Negative",
                    typeNameHi = "2. nkaratmak (Negative)",
                    formula = "Subject + did + not + V1 + Object",
                    examples = listOf(
                        TenseExample(
                            english = "I did not receive your message.",
                            hindi = "Mujhe aapka message nahi mila."
                        ),
                        TenseExample(
                            english = "He did not go to school yesterday.",
                            hindi = "Woh kal school nahi gaya.",
                            note = "Notice 'go' is V1 because 'did' is present."
                        )
                    )
                ),
                TenseStructure(
                    typeNameEn = "3. Interrogative",
                    typeNameHi = "3. prashnvachak (Interrogative)",
                    formula = "Did + Subject + V1 + Object?",
                    examples = listOf(
                        TenseExample(
                            english = "Did you lock the door?",
                            hindi = "Kya aapne darwaza lock kiya tha?"
                        ),
                        TenseExample(
                            english = "Did they win the match?",
                            hindi = "Kya unhone match jeeta?"
                        )
                    )
                ),
                TenseStructure(
                    typeNameEn = "4. WH-Question",
                    typeNameHi = "4. WH-prashn (WH-Question)",
                    formula = "WH-word + did + Subject + V1 + Object?",
                    examples = listOf(
                        TenseExample(
                            english = "Where did you go yesterday?",
                            hindi = "Aap kal kahan gaye the?"
                        ),
                        TenseExample(
                            english = "Why did he leave so early?",
                            hindi = "Woh itni jaldi kyun nikal gaya?"
                        )
                    )
                )
            ),
            quickSummaryFormula = "S + V2 + O | S + did not + V1",
            goldenExample = "I saw him. / I did not see him."
        ),

        // 6. Past Continuous
        TenseInfo(
            id = "past_continuous",
            number = 6,
            timeCategory = "Past",
            nameEn = "Past Continuous (Progressive)",
            nameHi = "Past Continuous (apoorn bhootkal)",
            definitionEn = "Used for an action that was in progress or continuing at a particular moment in the past.",
            definitionHi = "Beete hue samay mein koi kaam kisi tay waqt par chal raha tha ('raha tha / rahi thi / rahe the').",
            usagePointersEn = listOf(
                "Ongoing action in the past: 'I was sleeping at 10 PM.'",
                "Interrupted action: 'I was cooking when the phone rang.'"
            ),
            usagePointersHi = listOf(
                "Beete waqt chal raha kaam: 'I was studying at 8 PM.' (Main raat 8 baje padh raha tha.)",
                "Jab koi doosra kaam hua: 'They were playing when it started raining.' (Jab baarish hui tab ve khel rahe the.)"
            ),
            chartTitleEn = "Subject & Helping Verb (was / were) Chart",
            chartTitleHi = "was / were + V-ing ka niyam",
            chartRows = listOf(
                TenseRuleChartRow(
                    subjectGroup = "I / He / She / It / Singular (Rohit)",
                    helpingVerb = "was",
                    mainVerbForm = "V1 + ing (was reading, was sleeping)",
                    tip = "Singular subjects and 'I' use 'was'."
                ),
                TenseRuleChartRow(
                    subjectGroup = "You / We / They / Plural (Friends)",
                    helpingVerb = "were",
                    mainVerbForm = "V1 + ing (were playing, were talking)",
                    tip = "Plural subjects and 'You' use 'were'."
                )
            ),
            specialRuleNoteEn = "Important: When two actions happen in the past, the ongoing long action takes Past Continuous (was/were + V-ing) while the short interruption takes Past Simple (V2).",
            specialRuleNoteHi = "Dhyan dein: Jab past mein do kaam jude hon, toh lambe samay se chal rahe kaam mein Past Continuous (was/were + ing) aur achanak hue kaam mein Past Simple (V2) lagta hai.",
            structures = listOf(
                TenseStructure(
                    typeNameEn = "1. Affirmative",
                    typeNameHi = "1. skaratmak (Affirmative)",
                    formula = "Subject + was/were + V1-ing + Object",
                    examples = listOf(
                        TenseExample(
                            english = "I was reading a book at 8 PM.",
                            hindi = "Main raat 8 baje kitaab padh raha tha."
                        ),
                        TenseExample(
                            english = "They were playing in the rain.",
                            hindi = "Ve baarish mein khel rahe the."
                        )
                    )
                ),
                TenseStructure(
                    typeNameEn = "2. Negative",
                    typeNameHi = "2. nkaratmak (Negative)",
                    formula = "Subject + was/were + not + V1-ing + Object",
                    examples = listOf(
                        TenseExample(
                            english = "I was not sleeping when you called.",
                            hindi = "Jab aapne call kiya tab main so nahi raha tha."
                        ),
                        TenseExample(
                            english = "She was not driving fast.",
                            hindi = "Woh gaadi tez nahi chala rahi thi."
                        )
                    )
                ),
                TenseStructure(
                    typeNameEn = "3. Interrogative",
                    typeNameHi = "3. prashnvachak (Interrogative)",
                    formula = "Was/Were + Subject + V1-ing + Object?",
                    examples = listOf(
                        TenseExample(
                            english = "Were you studying yesterday afternoon?",
                            hindi = "Kya aap kal dopahar ko padh rahe the?"
                        ),
                        TenseExample(
                            english = "Was he watching television at that time?",
                            hindi = "Kya woh us waqt TV dekh raha tha?"
                        )
                    )
                ),
                TenseStructure(
                    typeNameEn = "4. WH-Question",
                    typeNameHi = "4. WH-prashn (WH-Question)",
                    formula = "WH-word + was/were + Subject + V1-ing + Object?",
                    examples = listOf(
                        TenseExample(
                            english = "What were you doing yesterday evening?",
                            hindi = "Aap kal shaam kya kar rahe the?"
                        ),
                        TenseExample(
                            english = "Where were they going?",
                            hindi = "Ve kahan ja rahe the?"
                        )
                    )
                )
            ),
            quickSummaryFormula = "S + was/were + V-ing + O",
            goldenExample = "I was working. / They were working."
        ),

        // 7. Past Perfect
        TenseInfo(
            id = "past_perfect",
            number = 7,
            timeCategory = "Past",
            nameEn = "Past Perfect",
            nameHi = "Past Perfect (poorn bhootkal)",
            definitionEn = "Used when talking about two events in the past, to show which event happened first (earlier past) before the other past event.",
            definitionHi = "Beete hue samay mein do ghatnaon mein se jo kaam pehle ho chuka tha ('chuka tha / liya tha'), uske liye Past Perfect lagta hai.",
            usagePointersEn = listOf(
                "Earlier past action: 'The train had left before I reached the station.'",
                "Action completed before a past time: 'I had finished my work by 6 PM.'"
            ),
            usagePointersHi = listOf(
                "Pehle hua kaam: 'The train had left before I reached.' (Mere pahunchne se pehle train ja chuki thi.)",
                "Dhyan: Jo kaam pehle hua usme 'had + V3', jo baad mein hua usme 'V2' lagta hai."
            ),
            chartTitleEn = "Subject & Helping Verb (had + V3) Chart",
            chartTitleHi = "had + V3 ka niyam",
            chartRows = listOf(
                TenseRuleChartRow(
                    subjectGroup = "All Subjects (I / You / We / They / He / She / It / Singular / Plural)",
                    helpingVerb = "had (same for every subject!)",
                    mainVerbForm = "V3 (Past Participle form)",
                    tip = "Every subject uses 'had' — simple and easy!"
                )
            ),
            specialRuleNoteEn = "Important: When two events happened in the past, the 1st action (earlier) uses Past Perfect (had + V3), and the 2nd action (later) uses Past Simple (V2).",
            specialRuleNoteHi = "Dhyan dein: Past ki do ghatnaon mein: 1st action (jo pehle hua) = had + V3; 2nd action (jo baad mein hua) = V2.",
            structures = listOf(
                TenseStructure(
                    typeNameEn = "1. Affirmative",
                    typeNameHi = "1. skaratmak (Affirmative)",
                    formula = "Subject + had + V3 + Object",
                    examples = listOf(
                        TenseExample(
                            english = "The train had left before I reached the station.",
                            hindi = "Mere station pahunchne se pehle train ja chuki thi."
                        ),
                        TenseExample(
                            english = "She had already cooked food when guests arrived.",
                            hindi = "Mehmanon ke aane se pehle woh khana bana chuki thi."
                        )
                    )
                ),
                TenseStructure(
                    typeNameEn = "2. Negative",
                    typeNameHi = "2. nkaratmak (Negative)",
                    formula = "Subject + had + not + V3 + Object",
                    examples = listOf(
                        TenseExample(
                            english = "I had not seen him before that conference.",
                            hindi = "Maine us conference se pehle use nahi dekha tha."
                        ),
                        TenseExample(
                            english = "They had not prepared for the exam.",
                            hindi = "Unhone exam ke liye taiyari nahi ki thi."
                        )
                    )
                ),
                TenseStructure(
                    typeNameEn = "3. Interrogative",
                    typeNameHi = "3. prashnvachak (Interrogative)",
                    formula = "Had + Subject + V3 + Object?",
                    examples = listOf(
                        TenseExample(
                            english = "Had you finished your homework before going out?",
                            hindi = "Kya bahar jane se pehle aapne homework pura kar liya tha?"
                        ),
                        TenseExample(
                            english = "Had the doctor arrived before the patient died?",
                            hindi = "Kya mareez ke marne se pehle doctor aa chuka tha?"
                        )
                    )
                ),
                TenseStructure(
                    typeNameEn = "4. WH-Question",
                    typeNameHi = "4. WH-prashn (WH-Question)",
                    formula = "WH-word + had + Subject + V3 + Object?",
                    examples = listOf(
                        TenseExample(
                            english = "Why had you not informed me earlier?",
                            hindi = "Aapne mujhe pehle suchit kyun nahi kiya tha?"
                        ),
                        TenseExample(
                            english = "What had she told you before leaving?",
                            hindi = "Nikalne se pehle usne aapko kya bataya tha?"
                        )
                    )
                )
            ),
            quickSummaryFormula = "S + had + V3 + O",
            goldenExample = "I had left before it rained."
        ),

        // 8. Past Perfect Continuous
        TenseInfo(
            id = "past_perfect_continuous",
            number = 8,
            timeCategory = "Past",
            nameEn = "Past Perfect Continuous",
            nameHi = "Past Perfect Continuous (poornapoorn bhootkal)",
            definitionEn = "Used for an action that had been continuing in the past for some duration before another past action occurred.",
            definitionHi = "Beete hue samay mein koi kaam kisi samay se lagatar chal raha tha aur kisi doosri ghatna ke hone tak jari tha.",
            usagePointersEn = listOf(
                "Ongoing duration before past event: 'He had been waiting for two hours before the bus came.'",
                "Cause of a past condition: 'Her eyes were tired because she had been reading since morning.'"
            ),
            usagePointersHi = listOf(
                "Past mein samay se chal raha kaam: 'He had been waiting for two hours.' (Woh 2 ghante se intezar kar raha tha.)"
            ),
            chartTitleEn = "Subject & Helping Verb (had been) Chart",
            chartTitleHi = "had been + V-ing ka niyam",
            chartRows = listOf(
                TenseRuleChartRow(
                    subjectGroup = "All Subjects (I, You, We, They, He, She, It)",
                    helpingVerb = "had been",
                    mainVerbForm = "V1 + ing (+ since/for)",
                    tip = "Used with 'since' (point of time) or 'for' (duration of time)."
                )
            ),
            specialRuleNoteEn = "Important: Highlights the continuous duration of an action that was going on before another past event took place.",
            specialRuleNoteHi = "Dhyan dein: Past Perfect Continuous is baat par zor deta hai ki koi kaam past mein kitne samay se lagatar chal raha tha.",
            structures = listOf(
                TenseStructure(
                    typeNameEn = "1. Affirmative",
                    typeNameHi = "1. skaratmak (Affirmative)",
                    formula = "Subject + had been + V1-ing + Object + since/for + Time",
                    examples = listOf(
                        TenseExample(
                            english = "He had been waiting for two hours before the bus arrived.",
                            hindi = "Bus aane se pehle woh do ghante se intezar kar raha tha."
                        ),
                        TenseExample(
                            english = "I had been working there since 2018.",
                            hindi = "Main wahan 2018 se kaam kar raha tha."
                        )
                    )
                ),
                TenseStructure(
                    typeNameEn = "2. Negative",
                    typeNameHi = "2. nkaratmak (Negative)",
                    formula = "Subject + had + not + been + V1-ing + Object + since/for + Time",
                    examples = listOf(
                        TenseExample(
                            english = "She had not been sleeping well for several days.",
                            hindi = "Woh kayi dino se theek se so nahi rahi thi."
                        ),
                        TenseExample(
                            english = "They had not been practicing regularly before the match.",
                            hindi = "Match se pehle ve niyamit abhyas nahi kar rahe the."
                        )
                    )
                ),
                TenseStructure(
                    typeNameEn = "3. Interrogative",
                    typeNameHi = "3. prashnvachak (Interrogative)",
                    formula = "Had + Subject + been + V1-ing + Object + since/for + Time?",
                    examples = listOf(
                        TenseExample(
                            english = "Had you been living there for long before moving?",
                            hindi = "Shift hone se pehle kya aap wahan kafi samay se reh rahe the?"
                        ),
                        TenseExample(
                            english = "Had it been raining heavily since morning?",
                            hindi = "Kya subah se bhari baarish ho rahi thi?"
                        )
                    )
                ),
                TenseStructure(
                    typeNameEn = "4. WH-Question",
                    typeNameHi = "4. WH-prashn (WH-Question)",
                    formula = "WH-word + had + Subject + been + V1-ing + Object + since/for + Time?",
                    examples = listOf(
                        TenseExample(
                            english = "How long had you been studying before taking a break?",
                            hindi = "Break lene se pehle aap kab se padh rahe the?"
                        ),
                        TenseExample(
                            english = "Why had he been shouting for ten minutes?",
                            hindi = "Woh das minute se kyun chilla raha tha?"
                        )
                    )
                )
            ),
            quickSummaryFormula = "S + had been + V-ing + O + since/for + Time",
            goldenExample = "I had been waiting for an hour."
        ),

        // 9. Future Simple
        TenseInfo(
            id = "future_simple",
            number = 9,
            timeCategory = "Future",
            nameEn = "Future Simple (Future Indefinite)",
            nameHi = "Future Simple (samany bhvishykal)",
            definitionEn = "Used for actions that will happen in the future, spontaneous decisions made right now, promises, or predictions.",
            definitionHi = "Aane wale samay mein jo kaam hoga ('karega / jayega / aayega'), achanak liya gaya faisla ya anuman.",
            usagePointersEn = listOf(
                "Decisions made now: 'I will help you.'",
                "Predictions: 'It will rain tomorrow.'",
                "Promises & Offers: 'I will call you tonight.'"
            ),
            usagePointersHi = listOf(
                "Aane wale kal ka kaam: 'I will call you tomorrow.' (Main kal aapko phone karunga.)",
                "Madad ya wada: 'I will help you.' (Main aapki madad karunga.)"
            ),
            chartTitleEn = "Subject & Helping Verb (will) Chart",
            chartTitleHi = "will + V1 ka niyam",
            chartRows = listOf(
                TenseRuleChartRow(
                    subjectGroup = "All Subjects (I / You / We / They / He / She / It)",
                    helpingVerb = "will (Modern English uses 'will' for all)",
                    mainVerbForm = "Base V1 (First form of verb)",
                    tip = "Short form: will not = won't."
                )
            ),
            specialRuleNoteEn = "Important: In modern English, 'will' is universally used with all subjects (I will, you will, he will, they will). Always use base verb V1 after 'will'!",
            specialRuleNoteHi = "Dhyan dein: Modern English mein sabhi subjects ke saath 'will' lagta hai. 'will' ke baad hamesha base verb V1 aati hai (will go, will call).",
            structures = listOf(
                TenseStructure(
                    typeNameEn = "1. Affirmative",
                    typeNameHi = "1. skaratmak (Affirmative)",
                    formula = "Subject + will + V1 + Object",
                    examples = listOf(
                        TenseExample(
                            english = "I will help you tomorrow.",
                            hindi = "Main kal aapki madad karunga."
                        ),
                        TenseExample(
                            english = "She will pass the exam easily.",
                            hindi = "Woh aasani se exam pass kar legi."
                        )
                    )
                ),
                TenseStructure(
                    typeNameEn = "2. Negative",
                    typeNameHi = "2. nkaratmak (Negative)",
                    formula = "Subject + will + not + V1 + Object",
                    examples = listOf(
                        TenseExample(
                            english = "I will not (won't) forget your advice.",
                            hindi = "Main aapki salah nahi bhoolunga."
                        ),
                        TenseExample(
                            english = "He will not attend tomorrow's class.",
                            hindi = "Woh kal ki class attend nahi karega."
                        )
                    )
                ),
                TenseStructure(
                    typeNameEn = "3. Interrogative",
                    typeNameHi = "3. prashnvachak (Interrogative)",
                    formula = "Will + Subject + V1 + Object?",
                    examples = listOf(
                        TenseExample(
                            english = "Will you come to my party?",
                            hindi = "Kya aap meri party mein aayenge?"
                        ),
                        TenseExample(
                            english = "Will they support our proposal?",
                            hindi = "Kya ve hamare prastav ka samarthan karenge?"
                        )
                    )
                ),
                TenseStructure(
                    typeNameEn = "4. WH-Question",
                    typeNameHi = "4. WH-prashn (WH-Question)",
                    formula = "WH-word + will + Subject + V1 + Object?",
                    examples = listOf(
                        TenseExample(
                            english = "When will you return from Delhi?",
                            hindi = "Aap Delhi se kab lautenge?"
                        ),
                        TenseExample(
                            english = "Where will we meet tomorrow?",
                            hindi = "Hum kal kahan milenge?"
                        )
                    )
                )
            ),
            quickSummaryFormula = "S + will + V1 + O",
            goldenExample = "I will learn English."
        ),

        // 10. Future Continuous
        TenseInfo(
            id = "future_continuous",
            number = 10,
            timeCategory = "Future",
            nameEn = "Future Continuous (Progressive)",
            nameHi = "Future Continuous (apoorn bhvishykal)",
            definitionEn = "Used for an action that will be in progress / continuing at a specific moment in the future.",
            definitionHi = "Aane wale samay mein kisi tay waqt par koi kaam lagatar chal raha hoga ('raha hoga / rahi hogi / rahe honge').",
            usagePointersEn = listOf(
                "In progress at future time: 'I will be waiting for you at 5 PM.'",
                "Planned routine in future: 'She will be flying to London tomorrow.'"
            ),
            usagePointersHi = listOf(
                "Bhavishya mein chal raha kaam: 'I will be waiting at 5 PM.' (Main 5 baje intezar kar raha hoonga.)"
            ),
            chartTitleEn = "Subject & Helping Verb (will be) Chart",
            chartTitleHi = "will be + V-ing ka niyam",
            chartRows = listOf(
                TenseRuleChartRow(
                    subjectGroup = "All Subjects (I, You, We, They, He, She, It)",
                    helpingVerb = "will be",
                    mainVerbForm = "V1 + ing",
                    tip = "will be + learning, will be + travelling, will be + sleeping."
                )
            ),
            specialRuleNoteEn = "Important: Notice that 'be' is used alongside 'will', followed by V-ing. In negatives, 'not' comes between will and be: 'will not be' (won't be).",
            specialRuleNoteHi = "Dhyan dein: 'will be' ke saath V-ing lagta hai. Negative mein 'not' will aur be ke beech aata hai: 'will not be' (won't be).",
            structures = listOf(
                TenseStructure(
                    typeNameEn = "1. Affirmative",
                    typeNameHi = "1. skaratmak (Affirmative)",
                    formula = "Subject + will be + V1-ing + Object",
                    examples = listOf(
                        TenseExample(
                            english = "I will be waiting for you at 5 PM.",
                            hindi = "Main shaam 5 baje aapka intezar kar raha hoonga."
                        ),
                        TenseExample(
                            english = "They will be travelling tomorrow morning.",
                            hindi = "Ve kal subah safar kar rahe honge."
                        )
                    )
                ),
                TenseStructure(
                    typeNameEn = "2. Negative",
                    typeNameHi = "2. nkaratmak (Negative)",
                    formula = "Subject + will + not + be + V1-ing + Object",
                    examples = listOf(
                        TenseExample(
                            english = "I will not be using the car tonight.",
                            hindi = "Main aaj raat car use nahi kar raha hoonga."
                        ),
                        TenseExample(
                            english = "She will not be working this Sunday.",
                            hindi = "Woh is ravivaar kaam nahi kar rahi hogi."
                        )
                    )
                ),
                TenseStructure(
                    typeNameEn = "3. Interrogative",
                    typeNameHi = "3. prashnvachak (Interrogative)",
                    formula = "Will + Subject + be + V1-ing + Object?",
                    examples = listOf(
                        TenseExample(
                            english = "Will you be attending tomorrow's meeting?",
                            hindi = "Kya aap kal ki meeting attend kar rahe honge?"
                        ),
                        TenseExample(
                            english = "Will he be staying here tonight?",
                            hindi = "Kya woh aaj raat yahan thehar raha hoga?"
                        )
                    )
                ),
                TenseStructure(
                    typeNameEn = "4. WH-Question",
                    typeNameHi = "4. WH-prashn (WH-Question)",
                    formula = "WH-word + will + Subject + be + V1-ing + Object?",
                    examples = listOf(
                        TenseExample(
                            english = "What will you be doing this weekend?",
                            hindi = "Aap is weekend kya kar rahe honge?"
                        ),
                        TenseExample(
                            english = "Where will they be staying in Goa?",
                            hindi = "Goa mein ve kahan thehar rahe honge?"
                        )
                    )
                )
            ),
            quickSummaryFormula = "S + will be + V-ing + O",
            goldenExample = "I will be studying at 8 PM."
        ),

        // 11. Future Perfect
        TenseInfo(
            id = "future_perfect",
            number = 11,
            timeCategory = "Future",
            nameEn = "Future Perfect",
            nameHi = "Future Perfect (poorn bhvishykal)",
            definitionEn = "Used for an action that will be completed before a specific point in time or deadline in the future.",
            definitionHi = "Bhavishya mein kisi tay samay ya deadline se pehle jo kaam pura ho chuka hoga ('chuka hoga / kar liya hoga').",
            usagePointersEn = listOf(
                "Completed before future deadline: 'I will have finished the report by 5 PM.'",
                "Target reached by a date: 'By next year, he will have graduated.'"
            ),
            usagePointersHi = listOf(
                "Samay se pehle pura kaam: 'I will have finished by 5 PM.' (Main 5 baje tak pura kar chuka hoonga.)"
            ),
            chartTitleEn = "Subject & Helping Verb (will have) Chart",
            chartTitleHi = "will have + V3 ka niyam",
            chartRows = listOf(
                TenseRuleChartRow(
                    subjectGroup = "All Subjects (I, You, We, They, He, She, It)",
                    helpingVerb = "will have (always 'have', never 'has'!)",
                    mainVerbForm = "V3 (Past Participle)",
                    tip = "Even for He/She/It, use 'will have' (NOT will has)."
                )
            ),
            specialRuleNoteEn = "Important: After modal 'will', always use 'have', never 'has' (even for He/She/It: 'He will have arrived', not 'He will has'). Verb is always in 3rd form (V3).",
            specialRuleNoteHi = "Dhyan dein: 'will' ke baad hamesha 'have' hi lagta hai, 'has' kabhi nahi lagta (He will have, She will have). Verb hamesha 3rd form (V3) hoti hai.",
            structures = listOf(
                TenseStructure(
                    typeNameEn = "1. Affirmative",
                    typeNameHi = "1. skaratmak (Affirmative)",
                    formula = "Subject + will have + V3 + Object + by [time]",
                    examples = listOf(
                        TenseExample(
                            english = "I will have completed the project by Monday.",
                            hindi = "Main somvaar tak project pura kar chuka hoonga."
                        ),
                        TenseExample(
                            english = "She will have reached Delhi by 8 PM.",
                            hindi = "Woh raat 8 baje tak Delhi pahunch chuki hogi."
                        )
                    )
                ),
                TenseStructure(
                    typeNameEn = "2. Negative",
                    typeNameHi = "2. nkaratmak (Negative)",
                    formula = "Subject + will + not + have + V3 + Object + by [time]",
                    examples = listOf(
                        TenseExample(
                            english = "They will not have finished the work by noon.",
                            hindi = "Ve dopahar tak kaam khatam nahi kar chuke honge."
                        ),
                        TenseExample(
                            english = "He won't have arrived before lunch.",
                            hindi = "Woh lunch se pehle nahi pahuncha hoga."
                        )
                    )
                ),
                TenseStructure(
                    typeNameEn = "3. Interrogative",
                    typeNameHi = "3. prashnvachak (Interrogative)",
                    formula = "Will + Subject + have + V3 + Object + by [time]?",
                    examples = listOf(
                        TenseExample(
                            english = "Will you have submitted the report by 5 PM?",
                            hindi = "Kya aap shaam 5 baje tak report jama kar chuke honge?"
                        ),
                        TenseExample(
                            english = "Will she have left before I arrive?",
                            hindi = "Kya mere aane se pehle woh ja chuki hogi?"
                        )
                    )
                ),
                TenseStructure(
                    typeNameEn = "4. WH-Question",
                    typeNameHi = "4. WH-prashn (WH-Question)",
                    formula = "WH-word + will + Subject + have + V3 + Object?",
                    examples = listOf(
                        TenseExample(
                            english = "When will you have finished your course?",
                            hindi = "Aap apna course kab tak pura kar chuke honge?"
                        ),
                        TenseExample(
                            english = "How much money will they have saved by next year?",
                            hindi = "Agle saal tak unhone kitne paise bacha liye honge?"
                        )
                    )
                )
            ),
            quickSummaryFormula = "S + will have + V3 + O + by [time]",
            goldenExample = "I will have finished by 5 PM."
        ),

        // 12. Future Perfect Continuous
        TenseInfo(
            id = "future_perfect_continuous",
            number = 12,
            timeCategory = "Future",
            nameEn = "Future Perfect Continuous",
            nameHi = "Future Perfect Continuous (poornapoorn bhvishykal)",
            definitionEn = "Used to show that an ongoing action will continue up until a specific point or duration in the future, emphasizing the continuous length of time.",
            definitionHi = "Bhavishya mein kisi tay samay tak koi kaam kisi waqt se lagatar jari raha hoga (duration/samay ki lambai par zor hota hai).",
            usagePointersEn = listOf(
                "Duration up to future point: 'By next month, I will have been working here for 5 years.'"
            ),
            usagePointersHi = listOf(
                "Bhavishya mein samay ki lambai: 'By 2028, she will have been teaching for 10 years.' (2028 tak use padhate huye 10 saal ho chuke honge.)"
            ),
            chartTitleEn = "Subject & Helping Verb (will have been) Chart",
            chartTitleHi = "will have been + V-ing ka niyam",
            chartRows = listOf(
                TenseRuleChartRow(
                    subjectGroup = "All Subjects (I, You, We, They, He, She, It)",
                    helpingVerb = "will have been",
                    mainVerbForm = "V1 + ing (+ for/by)",
                    tip = "Used with a duration (for 5 years) and a future time benchmark (by 2028)."
                )
            ),
            specialRuleNoteEn = "Important: Shows an action continuing into the future and reaching a specific milestone of time.",
            specialRuleNoteHi = "Dhyan dein: Yeh tense batata hai ki bhavishya ke kisi bindu par kisi kaam ko chalte huye kitna samay ho chuka hoga.",
            structures = listOf(
                TenseStructure(
                    typeNameEn = "1. Affirmative",
                    typeNameHi = "1. skaratmak (Affirmative)",
                    formula = "Subject + will have been + V1-ing + Object + for [duration]",
                    examples = listOf(
                        TenseExample(
                            english = "By next month, I will have been working here for five years.",
                            hindi = "Agle mahine tak mujhe yahan kaam karte huye 5 saal ho chuke honge."
                        ),
                        TenseExample(
                            english = "She will have been teaching for ten years by 2028.",
                            hindi = "2028 tak woh das saal se padha rahi hogi."
                        )
                    )
                ),
                TenseStructure(
                    typeNameEn = "2. Negative",
                    typeNameHi = "2. nkaratmak (Negative)",
                    formula = "Subject + will + not + have been + V1-ing + Object + for [duration]",
                    examples = listOf(
                        TenseExample(
                            english = "He will not have been living here for that long.",
                            hindi = "Woh itne lambe samay se yahan nahi reh raha hoga."
                        ),
                        TenseExample(
                            english = "They won't have been practicing for very long by then.",
                            hindi = "Tab tak ve kafi samay se abhyas nahi kar rahe honge."
                        )
                    )
                ),
                TenseStructure(
                    typeNameEn = "3. Interrogative",
                    typeNameHi = "3. prashnvachak (Interrogative)",
                    formula = "Will + Subject + have been + V1-ing + Object + for [duration]?",
                    examples = listOf(
                        TenseExample(
                            english = "Will you have been living in Pune for 2 years by next December?",
                            hindi = "Kya agle December tak aap do saal se Pune mein reh rahe honge?"
                        ),
                        TenseExample(
                            english = "Will he have been driving for six hours by nightfall?",
                            hindi = "Kya raat hone tak woh 6 ghante se drive kar raha hoga?"
                        )
                    )
                ),
                TenseStructure(
                    typeNameEn = "4. WH-Question",
                    typeNameHi = "4. WH-prashn (WH-Question)",
                    formula = "WH-word + will + Subject + have been + V1-ing + Object?",
                    examples = listOf(
                        TenseExample(
                            english = "How long will you have been learning English by next year?",
                            hindi = "Agle saal tak aap kitne samay se English seekh rahe honge?"
                        ),
                        TenseExample(
                            english = "Where will she have been working for the last three years?",
                            hindi = "Pichle teen saalon se woh kahan kaam kar rahi hogi?"
                        )
                    )
                )
            ),
            quickSummaryFormula = "S + will have been + V-ing + O + for [duration]",
            goldenExample = "By next year, I will have been studying for 2 years."
        )
    )
}
