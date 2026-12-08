package com.example.englishapp.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.AvTimer
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DirectionsRun
import androidx.compose.material.icons.filled.Error
import androidx.compose.material.icons.filled.FormatListNumbered
import androidx.compose.material.icons.filled.Help
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Paid
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Repeat
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

/**
 * Data structures for Topic 03: WH-Questions - Part B (Master WH-Questions).
 * Contains detailed How-Family, 5 Master Structures, Subject vs Object questions,
 * Preposition endings, Direct vs Polite indirect questions, Short Answers,
 * Common Pitfalls, and Quick Revision summary.
 */

data class HowFamilyItem(
    val id: String,
    val phrase: String,
    val hindiMeaning: String,
    val usageEn: String,
    val usageHi: String,
    val icon: ImageVector,
    val badgeColor: Color,
    val badgeBg: Color,
    val examples: List<WhExample>,
    val commonMistake: MistakePair
)

data class MistakePair(
    val wrong: String,
    val correct: String,
    val reasonEn: String,
    val reasonHi: String
)

data class WhMasterStructureItem(
    val structureNumber: Int,
    val title: String,
    val hindiTitle: String,
    val formula: String,
    val descriptionEn: String,
    val descriptionHi: String,
    val badgeColor: Color,
    val badgeBg: Color,
    val examples: List<WhExample>,
    val goldenRuleEn: String,
    val goldenRuleHi: String
)

data class SubjectVsObjectItem(
    val title: String,
    val type: String,
    val formula: String,
    val explanationEn: String,
    val explanationHi: String,
    val questionExample: String,
    val answerExample: String,
    val noteEn: String,
    val noteHi: String
)

data class PrepositionEndingItem(
    val naturalSpoken: String,
    val naturalHindi: String,
    val formalStiff: String,
    val preposition: String,
    val context: String
)

data class IndirectQuestionItem(
    val directQuestion: String,
    val politeIndirect: String,
    val hindiMeaning: String,
    val politePrefix: String,
    val explanationEn: String,
    val explanationHi: String
)

data class ShortAnswerItem(
    val question: String,
    val hindiQuestion: String,
    val naturalAnswer: String,
    val robotAnswer: String,
    val category: String
)

data class WhCommonError(
    val id: String,
    val titleEn: String,
    val titleHi: String,
    val wrongSentence: String,
    val correctSentence: String,
    val explanationEn: String,
    val explanationHi: String
)

object WhQuestionsMasterData {

    val howFamilyList: List<HowFamilyItem> = listOf(
        HowFamilyItem(
            id = "how_base",
            phrase = "How",
            hindiMeaning = "kaise / kis tarah / kaisa (treeka, sthiti, vidhi - Manner & Method)",
            usageEn = "Used to ask about the way something happens, someone's condition/feelings, or instructions on doing something.",
            usageHi = "Kisi kaam ko karne ka treeka (Manner), vidhi (Method), ya vyakti/vastu ka hal-chal aur sthiti poochhne ke liye.",
            icon = Icons.Default.Help,
            badgeColor = Color(0xFF0D9488),
            badgeBg = Color(0xFFF0FDFA),
            examples = listOf(
                WhExample(
                    english = "How are you doing today?",
                    hindi = "aaj Aap kaise hain / kaisa chal raha hai?",
                    contextTag = "Greeting / Health"
                ),
                WhExample(
                    english = "How do you pronounce this word?",
                    hindi = "Aap is shabd ka uchcharan kaise karte hain?",
                    contextTag = "Pronunciation / Learning"
                ),
                WhExample(
                    english = "How does this machine work?",
                    hindi = "Yeh msheen kaise kaam karti hai?",
                    contextTag = "Function / Operation"
                ),
                WhExample(
                    english = "How was your interview yesterday?",
                    hindi = "kal Aapka intaravyoo kaisa raha?",
                    contextTag = "Experience / State"
                )
            ),
            commonMistake = MistakePair(
                wrong = "How does you go to office daily?",
                correct = "How do you go to office daily?",
                reasonEn = "With 'you', always use 'do', not 'does'. Also remember 'How' asks for the means of transport (By bus / On foot).",
                reasonHi = "'You' ke saath hamesha 'do' aata hai ('does' nahi). 'How' se jaane ka sadhan poochha jaa raha hai."
            )
        ),
        HowFamilyItem(
            id = "how_many",
            phrase = "How many",
            hindiMeaning = "kitne / kitni (sankhya - Countable Nouns)",
            usageEn = "Used with plural countable nouns to ask for numbers or quantity you can count.",
            usageHi = "ginne yogy (Plural Countable Nouns) cheezon aur logon ki sankhya poochhne ke liye.",
            icon = Icons.Default.FormatListNumbered,
            badgeColor = Color(0xFF2563EB),
            badgeBg = Color(0xFFEFF6FF),
            examples = listOf(
                WhExample(
                    english = "How many people are attending the workshop?",
                    hindi = "karyshala mein kitne log shamil ho rahe hain?",
                    contextTag = "Event / Count"
                ),
                WhExample(
                    english = "How many days will you stay in Mumbai?",
                    hindi = "Aap Mumbai mein kitne din rukenge?",
                    contextTag = "Travel"
                ),
                WhExample(
                    english = "How many brothers and sisters do you have?",
                    hindi = "Aapke kitne bhai-behen hain?",
                    contextTag = "Family"
                ),
                WhExample(
                    english = "How many cups of coffee do you drink daily?",
                    hindi = "Aap roz kitne kap coffee peete hain?",
                    contextTag = "Daily Habit"
                )
            ),
            commonMistake = MistakePair(
                wrong = "How much people came to the party?",
                correct = "How many people came to the party?",
                reasonEn = "People are countable (1 person, 2 people). Never use 'How much' with people.",
                reasonHi = "log (People) gine jaa sakte hain, isliye 'How much' nahi balki 'How many' aaega."
            )
        ),
        HowFamilyItem(
            id = "how_much",
            phrase = "How much",
            hindiMeaning = "kitna / kitni / kitne paise (matra & qeemat - Uncountable)",
            usageEn = "Used for uncountable nouns (water, time, milk, money) and for asking prices/cost.",
            usageHi = "jinhen gina nahi jaa sakta (Uncountable) jaise paani, paisa, samay aur vastuon ki keemat poochhne ke liye.",
            icon = Icons.Default.Paid,
            badgeColor = Color(0xFF059669),
            badgeBg = Color(0xFFECFDF5),
            examples = listOf(
                WhExample(
                    english = "How much does this leather jacket cost?",
                    hindi = "is chamade ki jaiket ki kya keemat hai?",
                    contextTag = "Price / Shopping"
                ),
                WhExample(
                    english = "How much sugar do you want in your tea?",
                    hindi = "Aapko Apni chai mein kitni cheeni chahiye?",
                    contextTag = "Food & Drink"
                ),
                WhExample(
                    english = "How much time do we have before the train departs?",
                    hindi = "train chhootne se pehle Hamare paas kitna samay hai?",
                    contextTag = "Time / Schedule"
                ),
                WhExample(
                    english = "How much water do you drink every day?",
                    hindi = "Aap har din kitna paani peete hain?",
                    contextTag = "Health"
                )
            ),
            commonMistake = MistakePair(
                wrong = "How many money do you need?",
                correct = "How much money do you need? (or 'How many rupees?')",
                reasonEn = "In English, 'money' is uncountable -> How much money. 'Rupees' or 'dollars' are countable -> How many rupees.",
                reasonHi = "English mein 'money' ankauntebal hai (How much money), jabki 'rupees/notes' kauntebal hain (How many rupees)."
            )
        ),
        HowFamilyItem(
            id = "how_long",
            phrase = "How long",
            hindiMeaning = "kitni der / kab se (samay ki avdhi - Duration)",
            usageEn = "Used to ask about the duration of an activity, stay, or event (hours, months, years).",
            usageHi = "Kisi kaam, yatra ya ghatna ki samay-avdhi (kitni der/kab se) poochhne ke liye.",
            icon = Icons.Default.AvTimer,
            badgeColor = Color(0xFFD97706),
            badgeBg = Color(0xFFFFFBEB),
            examples = listOf(
                WhExample(
                    english = "How long will the doctor's appointment take?",
                    hindi = "doctor ki apointment mein kitni der lgegee?",
                    contextTag = "Duration"
                ),
                WhExample(
                    english = "How long have you been working at this company?",
                    hindi = "Aap is kanpnee mein kab se kaam kar rahe hain?",
                    contextTag = "Career"
                ),
                WhExample(
                    english = "How long does the battery last on a single charge?",
                    hindi = "ek bar charj karne par baitree kitni der chaltee hai?",
                    contextTag = "Tech / Gadgets"
                ),
                WhExample(
                    english = "How long will you be away on vacation?",
                    hindi = "Aap chhuttiyon par kitne samay ke liye bahar rhenge?",
                    contextTag = "Vacation"
                )
            ),
            commonMistake = MistakePair(
                wrong = "How much time will you stay here?",
                correct = "How long will you stay here?",
                reasonEn = "While 'how much time' is understood, native speakers naturally say 'How long' for duration of stay or events.",
                reasonHi = "rehne ya Kisi kaam ki avdhi poochhne ke liye 'How much time' se kheen jyada svabhavik 'How long' bolna hai."
            )
        ),
        HowFamilyItem(
            id = "how_far",
            phrase = "How far",
            hindiMeaning = "kitni door (dooree - Distance)",
            usageEn = "Used to ask about the physical distance between two places.",
            usageHi = "do sthanon ke beech ki dooree (kilomeetar/meel) poochhne ke liye.",
            icon = Icons.Default.Place,
            badgeColor = Color(0xFF7C3AED),
            badgeBg = Color(0xFFF5F3FF),
            examples = listOf(
                WhExample(
                    english = "How far is the international airport from here?",
                    hindi = "yahan se antarrashtreey hvaee adda kitni door hai?",
                    contextTag = "Travel / Distance"
                ),
                WhExample(
                    english = "How far is your office from your home?",
                    hindi = "Aapke ghar se Aapka office kitni door hai?",
                    contextTag = "Daily Commute"
                ),
                WhExample(
                    english = "How far can you run without taking a rest?",
                    hindi = "Aap bina ruke kitni door daud sakte hain?",
                    contextTag = "Fitness"
                )
            ),
            commonMistake = MistakePair(
                wrong = "How much distance is the station from here?",
                correct = "How far is the station from here?",
                reasonEn = "Saying 'How much distance' sounds translated from Hindi. The standard natural English phrase is 'How far'.",
                reasonHi = "'How much distance' Hindi ka seedha anuvad lagta hai. prakritik English mein hamesha 'How far' bolen."
            )
        ),
        HowFamilyItem(
            id = "how_often",
            phrase = "How often",
            hindiMeaning = "kitni bar / kab-kab (frequency - Frequency)",
            usageEn = "Used to ask how repeatedly or regularly someone does an activity.",
            usageHi = "Koi kaam kitni bar ya kitne interval par kiya jaata hai (Frequency) Yeh poochhne ke liye.",
            icon = Icons.Default.Repeat,
            badgeColor = Color(0xFFDC2626),
            badgeBg = Color(0xFFFEF2F2),
            examples = listOf(
                WhExample(
                    english = "How often do you go to the gym?",
                    hindi = "Aap jim kitni bar jaate hain?",
                    contextTag = "Fitness Routine"
                ),
                WhExample(
                    english = "How often does this city bus run?",
                    hindi = "Yeh sitee bus kitni-kitni der mein chaltee hai?",
                    contextTag = "Public Transit"
                ),
                WhExample(
                    english = "How often should I take this medicine?",
                    hindi = "Mujhe Yeh dawa din mein kitni bar lenee chahiye?",
                    contextTag = "Medical"
                ),
                WhExample(
                    english = "How often do you visit your hometown?",
                    hindi = "Aap Apne paitrik ganv/shahar kitni bar jaate hain?",
                    contextTag = "Personal Life"
                )
            ),
            commonMistake = MistakePair(
                wrong = "How many times you go to the gym in a week?",
                correct = "How often do you go to the gym? (or 'How many times a week...')",
                reasonEn = "For routine habits, 'How often do you...' is the most natural and professional question pattern.",
                reasonHi = "niymit aadton ke liye 'How often do you...' sabse manak aur svabhavik sawal hai."
            )
        ),
        HowFamilyItem(
            id = "how_old",
            phrase = "How old",
            hindiMeaning = "kitni umr / kitna purana (Age & Longevity)",
            usageEn = "Used to ask someone's age or how long a building, object, or system has existed.",
            usageHi = "Kisi vyakti ki aayu ya Kisi imarat/vastu ke purane hone ke baare mein poochhne ke liye.",
            icon = Icons.Default.CalendarMonth,
            badgeColor = Color(0xFF0D9488),
            badgeBg = Color(0xFFF0FDFA),
            examples = listOf(
                WhExample(
                    english = "How old is your younger brother?",
                    hindi = "Aapke chhote bhai ki umr kya hai?",
                    contextTag = "People / Age"
                ),
                WhExample(
                    english = "How old is this historic monument?",
                    hindi = "Yeh aitihasik smarak kitna purana hai?",
                    contextTag = "History / Buildings"
                ),
                WhExample(
                    english = "How old were you when you learned to drive?",
                    hindi = "jab aapne gaadi chlana seekha tab Aap kitne saal ke the?",
                    contextTag = "Life Milestone"
                )
            ),
            commonMistake = MistakePair(
                wrong = "What is your age brother?",
                correct = "How old is your brother?",
                reasonEn = "In spoken English, 'How old are you / is your brother' is much more natural and polite than asking 'What is your age'.",
                reasonHi = "'What is your age' phorm bharne mein theek hai, lekin batcheet mein 'How old are you?' bolna sabse samany hai."
            )
        ),
        HowFamilyItem(
            id = "how_come",
            phrase = "How come",
            hindiMeaning = "aisa kaise / aisa kyon (Casual 'Why')",
            usageEn = "Casual spoken English alternative to 'Why', expressing friendly curiosity or surprise.",
            usageHi = "'Why' ka anaupcharik aur dostana roop, jo aashchary ya utsukta jtane ke liye bola jaata hai.",
            icon = Icons.Default.Lightbulb,
            badgeColor = Color(0xFFE11D48),
            badgeBg = Color(0xFFFFF1F2),
            examples = listOf(
                WhExample(
                    english = "How come you are not eating anything?",
                    hindi = "aisa kaise ki Tum Kuch khaa nahi rahe ho?",
                    contextTag = "Friends / Casual"
                ),
                WhExample(
                    english = "How come the lights are still on?",
                    hindi = "aisa kaise ki laiten abhi bhi jal rahi hain?",
                    contextTag = "Home / Surprise"
                ),
                WhExample(
                    english = "How come you know this secret?",
                    hindi = "Tumhein Yeh gupt baat kaise pta chlee?",
                    contextTag = "Curiosity"
                )
            ),
            commonMistake = MistakePair(
                wrong = "How come are you late today?",
                correct = "How come you are late today?",
                reasonEn = "Note: 'How come' takes normal sentence word order (Subject + Verb), NOT question inversion.",
                reasonHi = "dhyan den: 'How come' ke baad vaky seedha rehta hai (Subject + Verb), Ismein 'are you' nahi balki 'you are' aata hai."
            )
        ),
        HowFamilyItem(
            id = "how_fast",
            phrase = "How fast / How soon",
            hindiMeaning = "kitni tezee se / kitni jaldi (Speed & Immediacy)",
            usageEn = "Used to ask about velocity/speed (how fast) or immediate arrival/completion (how soon).",
            usageHi = "gti ya raftar (How fast) aur kaam ke jald poora hone (How soon) ke baare mein poochhne ke liye.",
            icon = Icons.Default.Speed,
            badgeColor = Color(0xFF4F46E5),
            badgeBg = Color(0xFFEEF2FF),
            examples = listOf(
                WhExample(
                    english = "How fast can this electric car accelerate?",
                    hindi = "Yeh ilektrik car kitni tezee se raphtar pakad sakti hai?",
                    contextTag = "Automobile / Speed"
                ),
                WhExample(
                    english = "How soon can you deliver this parcel to my address?",
                    hindi = "Aap Yeh parsal Mere pte par kitni jaldi dileevar kar sakte hain?",
                    contextTag = "Delivery / Urgent"
                ),
                WhExample(
                    english = "How fast can you type on a laptop keyboard?",
                    hindi = "Aap laptop keebord par kitni tezee se taip kar sakte hain?",
                    contextTag = "Skills"
                )
            ),
            commonMistake = MistakePair(
                wrong = "In how much fast can you finish this report?",
                correct = "How fast can you finish this report? (or 'How soon can you...')",
                reasonEn = "Do not add 'In' or 'much'. Directly say 'How fast can you...' or 'How soon can you...'.",
                reasonHi = "'In how much fast' galat hai. seedha 'How soon can you...' ya 'How fast can you...' bolen."
            )
        )
    )

    val masterStructuresList: List<WhMasterStructureItem> = listOf(
        WhMasterStructureItem(
            structureNumber = 1,
            title = "WH + BE Verbs (is / am / are / was / were)",
            hindiTitle = "sanrachna 1: sthiti, pahchan ya sthan poochhne ke liye",
            formula = "WH-Word  +  is / am / are / was / were  +  Subject  +  (Complement / Place)?",
            descriptionEn = "Used when asking about someone's condition, feelings, profession, identity, or location. There is NO main action verb in this structure because the BE-verb itself is the main verb.",
            descriptionHi = "jab Aap Kisi vyakti ya vastu ki sthiti, bhavna, pahchan ya sthan ke baare mein poochhte hain. Ismein Koi alag ekshan kriya nahi hotee, BE-verb hi mukhy kriya hotee hai.",
            badgeColor = Color(0xFF2563EB),
            badgeBg = Color(0xFFEFF6FF),
            examples = listOf(
                WhExample(
                    english = "Where is your car key?",
                    hindi = "Aapki car ki chabee kahan hai?",
                    contextTag = "Location"
                ),
                WhExample(
                    english = "Why are you upset today?",
                    hindi = "Aap aaj preshan kyon hain?",
                    contextTag = "Emotions"
                ),
                WhExample(
                    english = "Who was that person at the reception?",
                    hindi = "risepshan par Woh vyakti kaun tha?",
                    contextTag = "Past Identity"
                ),
                WhExample(
                    english = "How were your exam results?",
                    hindi = "Aapke preeksha prinam kaise rahe?",
                    contextTag = "Past Outcome"
                )
            ),
            goldenRuleEn = "Golden Rule: Never add 'do/does' when a BE verb is already the main verb. ❌ \"Where do you are?\" -> ✅ \"Where are you?\"",
            goldenRuleHi = "svarn niyam: jab BE verb ho toh 'do/does' kabhi n joden. ❌ \"Where do you are?\" -> ✅ \"Where are you?\""
        ),
        WhMasterStructureItem(
            structureNumber = 2,
            title = "WH + DO / DOES (Present Routines & Facts)",
            hindiTitle = "sanrachna 2: roz ki aadten aur samany tathy poochhne ke liye",
            formula = "WH-Word  +  do / does  +  Subject  +  Base Verb (V1)  +...?",
            descriptionEn = "Used for asking about daily routines, work habits, general facts, and ongoing lifestyles. Use 'does' for he/she/it/singular, and 'do' for I/you/we/they/plural.",
            descriptionHi = "rozamarra ki dinacharya, kaam, pasand-napasand aur samany sachchaee poochhne ke liye. Singular ke saath 'does' aur Plural/I/You ke saath 'do' aata hai.",
            badgeColor = Color(0xFF059669),
            badgeBg = Color(0xFFECFDF5),
            examples = listOf(
                WhExample(
                    english = "Where do you work currently?",
                    hindi = "Aap vartman mein kahan kaam karte hain?",
                    contextTag = "Job / Routine"
                ),
                WhExample(
                    english = "What does your father do?",
                    hindi = "Aapke pitajee kya karte hain?",
                    contextTag = "Profession"
                ),
                WhExample(
                    english = "When do they usually arrive at the office?",
                    hindi = "Ve aamtaur par office kab phunchte hain?",
                    contextTag = "Office Timing"
                ),
                WhExample(
                    english = "Why does this software crash so often?",
                    hindi = "Yeh softveyar itnee bar kraish kyon hota hai?",
                    contextTag = "Troubleshooting"
                )
            ),
            goldenRuleEn = "Golden Rule: With 'does', the main verb ALWAYS stays in pure V1 (never add s/es). ❌ \"What does he wants?\" -> ✅ \"What does he want?\"",
            goldenRuleHi = "svarn niyam: 'does' lagne ke baad mukhy kriya mein 's/es' kabhi nahi lagta. ❌ \"What does he wants?\" -> ✅ \"What does he want?\""
        ),
        WhMasterStructureItem(
            structureNumber = 3,
            title = "WH + DID (Past Completed Actions)",
            hindiTitle = "sanrachna 3: bhootkal ki beetee huee ghatnaen poochhne ke liye",
            formula = "WH-Word  +  did  +  Subject  +  Base Verb (V1)  +...?",
            descriptionEn = "Used for asking about completed past events (yesterday, last month, earlier). Because 'did' already carries the past tense, the main action verb MUST be in its simple base form (V1).",
            descriptionHi = "beete hue samay (kal, pichhle hafte, pehle) mein hue kamon ke baare mein poochhne ke liye. kyunki 'did' pehle hi past bta raha hai, isliye mukhy kriya hamesha V1 (pehla roop) mein rehti hai.",
            badgeColor = Color(0xFFD97706),
            badgeBg = Color(0xFFFFFBEB),
            examples = listOf(
                WhExample(
                    english = "When did you purchase this new mobile?",
                    hindi = "aapne Yeh naya mobile kab khreeda?",
                    contextTag = "Past Action"
                ),
                WhExample(
                    english = "Where did you go for the weekend trip?",
                    hindi = "Aap veekend trip ke liye kahan gaye the?",
                    contextTag = "Travel"
                ),
                WhExample(
                    english = "Why did the manager reject the proposal?",
                    hindi = "mainejar ne prastav ko kyon kharij kar diya?",
                    contextTag = "Business Decision"
                ),
                WhExample(
                    english = "How did you solve this difficult math problem?",
                    hindi = "aapne Yeh kathin gniteey samasya kaise hal ki?",
                    contextTag = "Method / Past"
                )
            ),
            goldenRuleEn = "Golden Rule: Never double the past tense! ❌ \"Where did you went?\" -> ✅ \"Where did you go?\"",
            goldenRuleHi = "svarn niyam: 'did' ke saath kabhi V2 (second form) n lgaen! ❌ \"Where did you went?\" -> ✅ \"Where did you go?\""
        ),
        WhMasterStructureItem(
            structureNumber = 4,
            title = "WH + HAVE / HAS (Life Experience & Recent Action)",
            hindiTitle = "sanrachna 4: haliya kaam aur jeevan ke anubhav poochhne ke liye",
            formula = "WH-Word  +  have / has  +  Subject  +  Past Participle (V3)  +...?",
            descriptionEn = "Used to ask about actions completed recently with results visible now, or lifetime experiences. Use 'has' with he/she/it, and 'have' with I/you/we/they.",
            descriptionHi = "hal hi mein poore hue kamon (jinka prbhav abhi hai) ya jeevan ke anubhvon ke baare mein poochhne ke liye. hamesha kriya ki teesri phorm (V3) istemal karein.",
            badgeColor = Color(0xFF7C3AED),
            badgeBg = Color(0xFFF5F3FF),
            examples = listOf(
                WhExample(
                    english = "What have you decided about your higher studies?",
                    hindi = "aapne Apni uchch shiksha ke baare mein kya nirnay liya hai?",
                    contextTag = "Life Decision"
                ),
                WhExample(
                    english = "Where has the project manager gone?",
                    hindi = "project mainejar kahan gaye hain?",
                    contextTag = "Recent Location"
                ),
                WhExample(
                    english = "Why have they changed the meeting schedule?",
                    hindi = "Unhone meeting ka samay kyon badal diya hai?",
                    contextTag = "Official Update"
                ),
                WhExample(
                    english = "How many countries have you visited so far?",
                    hindi = "Aap ab tak kitne deshon ki yatra kar chuke hain?",
                    contextTag = "Experience"
                )
            ),
            goldenRuleEn = "Golden Rule: Always pair 'have/has' with V3 (done, seen, gone, eaten, learned). ❌ \"What have you do?\" -> ✅ \"What have you done?\"",
            goldenRuleHi = "svarn niyam: 'have/has' ke saath hamesha V3 lgaen. ❌ \"What have you do?\" -> ✅ \"What have you done?\""
        ),
        WhMasterStructureItem(
            structureNumber = 5,
            title = "WH + MODAL (can / could / should / would / will)",
            hindiTitle = "sanrachna 5: kshamta, salah, request aur bhvishy poochhne ke liye",
            formula = "WH-Word  +  Modal (can / should / would / will / could)  +  Subject  +  Base Verb (V1)  +...?",
            descriptionEn = "Used to ask for permissions (can/may), advice (should), polite requests/preferences (could/would), or future plans (will). Modals are followed directly by the pure base verb.",
            descriptionHi = "madad (can), salah (should), vinamr nivedan/pasand (could/would) ya bhvishy ki yojnaon (will) ke baare mein poochhne ke liye.",
            badgeColor = Color(0xFF0D9488),
            badgeBg = Color(0xFFF0FDFA),
            examples = listOf(
                WhExample(
                    english = "How can I assist you today, sir?",
                    hindi = "sar, aaj Main Aapki kya madad kar sakta hoon?",
                    contextTag = "Customer Care / Can"
                ),
                WhExample(
                    english = "Which course should I choose after 12th grade?",
                    hindi = "12veen ke baad Mujhe kaun sa kors chunna chahiye?",
                    contextTag = "Advice / Should"
                ),
                WhExample(
                    english = "What would you prefer to drink: tea or coffee?",
                    hindi = "Aap kya peena pasand krenge: chai ya coffee?",
                    contextTag = "Polite Offer / Would"
                ),
                WhExample(
                    english = "When will the courier be delivered to my home?",
                    hindi = "kooriyar Mere ghar kab dileevar hoga?",
                    contextTag = "Future / Will"
                )
            ),
            goldenRuleEn = "Golden Rule: Modals take the raw base verb V1 without 'to' (except ought to). ❌ \"Where should we to go?\" -> ✅ \"Where should we go?\"",
            goldenRuleHi = "svarn niyam: Modals ke baad kriya se pehle 'to' n lgaen. ❌ \"Where should we to go?\" -> ✅ \"Where should we go?\""
        )
    )

    val subjectVsObjectList: List<SubjectVsObjectItem> = listOf(
        SubjectVsObjectItem(
            title = "Subject Question (karta ke baare mein sawal)",
            type = "SUBJECT QUESTION",
            formula = "Who / What  +  Verb (Past/Present)  +  Object?",
            explanationEn = "You are asking: WHO performed the action? Because 'Who' is the subject doing the action, DO NOT use 'do / does / did' helping verbs!",
            explanationHi = "jab Aap poochhte hain ki kaam Kisne kiya? kyunki 'Who' Khud kaam karne vala (Subject) hai, isliye Ismein 'do/does/did' nahi lgaya jaata!",
            questionExample = "Who called you on the phone?",
            answerExample = "Rahul called me. (Rahul is the Subject who performed the action)",
            noteEn = "Notice: Regular verb is used directly without 'did' ('Who called you?', NOT 'Who did call you?').",
            noteHi = "dhyan den: kriya seedhe aati hai bina 'did' ke (Who called you?)."
        ),
        SubjectVsObjectItem(
            title = "Object Question (karm ke baare mein sawal)",
            type = "OBJECT QUESTION",
            formula = "Who / Whom  +  did/do/does  +  Subject  +  Base Verb (V1)?",
            explanationEn = "You already know who the subject is (e.g. 'you'). You are asking: WHO received the action? Helping verbs (do/does/did) ARE required!",
            explanationHi = "Aapko pta hai ki kaam karne vala kaun hai (jaise 'Aap'). Aap poochh rahe hain ki aapne Kisko kol kiya? isliye 'do/does/did' lgana anivary hai!",
            questionExample = "Who did you call on the phone?",
            answerExample = "I called Priya. (Priya is the Object who received your call)",
            noteEn = "Notice: 'You' is the subject, so 'did' is placed before 'you' ('Who did you call?').",
            noteHi = "dhyan den: 'You' karta hai, isliye 'did' Uske pehle aata hai (Who did you call?)."
        )
    )

    val prepositionEndingsList: List<PrepositionEndingItem> = listOf(
        PrepositionEndingItem(
            naturalSpoken = "Who are you waiting for?",
            naturalHindi = "Aap Kiska intazar kar rahe hain?",
            formalStiff = "For whom are you waiting? (Stiff/Rare in daily talk)",
            preposition = "for",
            context = "Waiting for someone"
        ),
        PrepositionEndingItem(
            naturalSpoken = "Where are you coming from?",
            naturalHindi = "Aap kahan se aa rahe hain?",
            formalStiff = "From where are you coming? (Literal translation)",
            preposition = "from",
            context = "Origin / Travel"
        ),
        PrepositionEndingItem(
            naturalSpoken = "What are you talking about?",
            naturalHindi = "Aap kis baare mein baat kar rahe hain?",
            formalStiff = "About what are you speaking? (Old-fashioned)",
            preposition = "about",
            context = "Topic of conversation"
        ),
        PrepositionEndingItem(
            naturalSpoken = "Who did you go to the movie with?",
            naturalHindi = "Aap Kiske saath film dekhne gaye the?",
            formalStiff = "With whom did you go to the movie? (Formal)",
            preposition = "with",
            context = "Companionship"
        ),
        PrepositionEndingItem(
            naturalSpoken = "Which company do you work for?",
            naturalHindi = "Aap kis kanpnee ke liye kaam karte hain?",
            formalStiff = "For which company do you work?",
            preposition = "for",
            context = "Employment"
        ),
        PrepositionEndingItem(
            naturalSpoken = "What is this tool used for?",
            naturalHindi = "Yeh auzar kis kaam ke liye istemal hota hai?",
            formalStiff = "For what purpose is this tool utilized?",
            preposition = "for",
            context = "Utility & Purpose"
        )
    )

    val indirectQuestionsList: List<IndirectQuestionItem> = listOf(
        IndirectQuestionItem(
            directQuestion = "Where is the nearest ATM?",
            politeIndirect = "Could you tell me where the nearest ATM is?",
            hindiMeaning = "kya Aap Mujhe bta sakte hain ki sabse nazdeekee eteem kahan hai?",
            politePrefix = "Could you tell me...",
            explanationEn = "Notice: 'where is the ATM' becomes 'where the ATM is' (Subject + Verb order, no question inversion!).",
            explanationHi = "dhyan den: 'where is the ATM' badalakar 'where the ATM is' ban jaata hai (Subject pehle, Verb baad mein)."
        ),
        IndirectQuestionItem(
            directQuestion = "What time does the supermarket open?",
            politeIndirect = "Do you know what time the supermarket opens?",
            hindiMeaning = "kya Aapko pta hai ki suparmarket kitne bje khulta hai?",
            politePrefix = "Do you know...",
            explanationEn = "Notice: 'does the supermarket open' becomes normal statement order: 'the supermarket opens'.",
            explanationHi = "dhyan den: 'does... open' hatakar samany roop 'the supermarket opens' mein badal jaata hai."
        ),
        IndirectQuestionItem(
            directQuestion = "How much does this smartphone cost?",
            politeIndirect = "May I ask how much this smartphone costs?",
            hindiMeaning = "kya Main poochh sakta hoon ki is smartphon ki kya keemat hai?",
            politePrefix = "May I ask...",
            explanationEn = "Great for polite retail and business shopping without sounding demanding.",
            explanationHi = "dukaandar ya selsaparsan se vinamrta se keemat poochhne ka sabse shreshth treeka."
        ),
        IndirectQuestionItem(
            directQuestion = "Why was the flight delayed?",
            politeIndirect = "Do you have any idea why the flight was delayed?",
            hindiMeaning = "kya Aapko Kuch andaza hai ki flait mein deree kyon huee?",
            politePrefix = "Do you have any idea...",
            explanationEn = "Notice: 'was the flight' becomes 'the flight was'.",
            explanationHi = "dhyan den: 'was the flight' badalakar 'the flight was' ban jaata hai."
        )
    )

    val shortAnswersList: List<ShortAnswerItem> = listOf(
        ShortAnswerItem(
            question = "Where are you going right now?",
            hindiQuestion = "Aap abhi kahan jaa rahe hain?",
            naturalAnswer = "To the grocery store.",
            robotAnswer = "I am going to the grocery store.",
            category = "Location"
        ),
        ShortAnswerItem(
            question = "Why were you absent yesterday?",
            hindiQuestion = "kal Aap anupasthit kyon the?",
            naturalAnswer = "Because I wasn't feeling well.",
            robotAnswer = "I was absent yesterday because I was sick.",
            category = "Reason"
        ),
        ShortAnswerItem(
            question = "When is your flight departing?",
            hindiQuestion = "Aapki phlait kab chhoot rahi hai?",
            naturalAnswer = "At 7:30 tomorrow morning.",
            robotAnswer = "My flight is departing at 7:30 tomorrow morning.",
            category = "Time"
        ),
        ShortAnswerItem(
            question = "Who made this delicious cake?",
            hindiQuestion = "Yeh svadisht kek Kisne bnaya?",
            naturalAnswer = "My mother did. / My mom.",
            robotAnswer = "My mother made this delicious cake.",
            category = "Subject / Person"
        ),
        ShortAnswerItem(
            question = "Which shirt do you like more?",
            hindiQuestion = "Aapko kaun see shart jyada pasand hai?",
            naturalAnswer = "The dark blue one.",
            robotAnswer = "I like the dark blue shirt more.",
            category = "Choice"
        )
    )

    val commonErrorsList: List<WhCommonError> = listOf(
        WhCommonError(
            id = "err_did_v2",
            titleEn = "Double Past Tense with DID",
            titleHi = "Did ke saath V2 (bhootkal kriya) lgana",
            wrongSentence = "❌ Where did you went yesterday?",
            correctSentence = "✅ Where did you go yesterday?",
            explanationEn = "'Did' is already in the past tense. The main action verb must always be in its raw base form (V1).",
            explanationHi = "'Did' pehle se hi past bta raha hai. Iske saath mukhy kriya hamesha V1 (go, see, buy) hi rhegee."
        ),
        WhCommonError(
            id = "err_missing_aux",
            titleEn = "Forgetting Helping Verb after WH-word",
            titleHi = "WH shabd ke turant baad Helping Verb bhool jaana",
            wrongSentence = "❌ Why you are looking so sad?",
            correctSentence = "✅ Why are you looking so sad?",
            explanationEn = "In standard English questions, the helping verb (are/is/do/did) must come BEFORE the subject.",
            explanationHi = "English mein sawal poochhte samay Helping verb (are/is/do) hamesha Subject se pehle aata hai."
        ),
        WhCommonError(
            id = "err_indirect_inversion",
            titleEn = "Double Inversion in Polite/Indirect Questions",
            titleHi = "vinamr (Indirect) svalon mein shabd kram galat karna",
            wrongSentence = "❌ Can you tell me where is the railway station?",
            correctSentence = "✅ Can you tell me where the railway station is?",
            explanationEn = "In indirect questions starting with 'Can you tell me...', the inner clause follows normal sentence order (Subject + Verb).",
            explanationHi = "'Can you tell me' ke baad andar ka vaky seedha rehta hai (pehle Subject 'the station', phir Verb 'is')."
        ),
        WhCommonError(
            id = "err_how_much_many",
            titleEn = "Mixing How Much and How Many",
            titleHi = "How much aur How many mein gadabadee",
            wrongSentence = "❌ How much friends do you have in college?",
            correctSentence = "✅ How many friends do you have in college?",
            explanationEn = "Friends can be counted individually (1 friend, 2 friends), so always use 'How many'.",
            explanationHi = "doston ko gina jaa sakta hai, isliye 'How much' nahi 'How many' aaega."
        ),
        WhCommonError(
            id = "err_whose_whois",
            titleEn = "Confusing Whose with Who's",
            titleHi = "Whose (Kiska) aur Who's (Who is) mein bhram",
            wrongSentence = "❌ Who's laptop charger is this?",
            correctSentence = "✅ Whose laptop charger is this?",
            explanationEn = "'Whose' indicates ownership. 'Who's' is short for 'Who is' (e.g., Who's coming?).",
            explanationHi = "malikana hak (Kiska) poochhne ke liye 'Whose' aata hai. 'Who\'s' ka matalab 'Who is' hota hai."
        ),
        WhCommonError(
            id = "err_why_because",
            titleEn = "Asking 'Why' and answering without 'Because'",
            titleHi = "Why ka jawab dete samay sahi svabhavik shuruaat",
            wrongSentence = "❌ Question: Why are you late? Answer: I was traffic.",
            correctSentence = "✅ Answer: Because of heavy traffic. (or 'Because there was traffic.')",
            explanationEn = "Use 'Because + clause' or 'Because of + noun' when directly stating a reason in spoken English.",
            explanationHi = "kaaran btate samay 'Because + vaky' ya 'Because of + sanjnya' ka svabhavik upyog karein."
        )
    )
}
