package com.example.englishapp.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.HelpCenter
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Key
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.QuestionMark
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Tag
import androidx.compose.material.icons.filled.Tune
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

/**
 * Data structures for Topic 03: WH-Questions.
 * Part A provides the complete, finalized introduction to core WH words,
 * usage contexts, daily communication examples, comparisons, and quick revision chart.
 */

data class WhWordItem(
    val id: String,
    val word: String,
    val hindiMeaning: String,
    val askingForEn: String,
    val askingForHi: String,
    val explanationEn: String,
    val explanationHi: String,
    val icon: ImageVector,
    val badgeColor: Color,
    val badgeBg: Color,
    val examples: List<WhExample>,
    val specialNoteEn: String? = null,
    val specialNoteHi: String? = null
)

data class WhExample(
    val english: String,
    val hindi: String,
    val contextTag: String
)

data class WhComparisonItem(
    val title: String,
    val hindiTitle: String,
    val item1Word: String,
    val item1RoleEn: String,
    val item1RoleHi: String,
    val item1ExampleEn: String,
    val item1ExampleHi: String,
    val item2Word: String,
    val item2RoleEn: String,
    val item2RoleHi: String,
    val item2ExampleEn: String,
    val item2ExampleHi: String,
    val keyDifferenceEn: String,
    val keyDifferenceHi: String
)

data class WhRevisionItem(
    val targetTypeEn: String,
    val targetTypeHi: String,
    val whWord: String,
    val hindiTrigger: String,
    val sampleQuestion: String,
    val sampleAnswer: String,
    val color: Color
)

object WhQuestionsRepository {

    val whWordsList: List<WhWordItem> = listOf(
        WhWordItem(
            id = "what",
            word = "What",
            hindiMeaning = "kya (Things / Actions / Info)",
            askingForEn = "Things, activities, names, professions, or general information",
            askingForHi = "cheezon, kamon, naam, peshe ya samany jankaree ke baare mein poochhne ke liye",
            explanationEn = "Use 'What' when you want to ask for specific information about an object, an activity, someone's profession, a situation, or a definition.",
            explanationHi = "jab Aapko Kisi vastu, gtividhi, Kisi ke kaam, sthiti ya pribhasha ke baare mein jankaree chahiye, tab 'What' ka pryog karte hain.",
            icon = Icons.Default.Info,
            badgeColor = Color(0xFF0284C7),
            badgeBg = Color(0xFFE0F2FE),
            examples = listOf(
                WhExample(
                    english = "What is your name?",
                    hindi = "Aapka naam kya hai?",
                    contextTag = "Introduction"
                ),
                WhExample(
                    english = "What are you doing right now?",
                    hindi = "Aap abhi kya kar rahe hain?",
                    contextTag = "Daily Activity"
                ),
                WhExample(
                    english = "What do you want for dinner?",
                    hindi = "Aap raat ke khane mein kya lena chahte hain?",
                    contextTag = "Food & Preferences"
                ),
                WhExample(
                    english = "What happened at the office today?",
                    hindi = "aaj office mein kya huaa?",
                    contextTag = "Workplace"
                ),
                WhExample(
                    english = "What does this English word mean?",
                    hindi = "is English shabd ka kya arth hai?",
                    contextTag = "Learning"
                )
            )
        ),
        WhWordItem(
            id = "where",
            word = "Where",
            hindiMeaning = "kahan / kidhar (Place & Location)",
            askingForEn = "Places, locations, destinations, or origins",
            askingForHi = "sthan, jagah, pte, manjil ya disha ke baare mein poochhne ke liye",
            explanationEn = "Use 'Where' to ask about the location or position of a person, place, or thing, or the destination someone is traveling to.",
            explanationHi = "jab Aap Kisi vyakti, vastu ke sthan, ya Kisi jagah/manjil ke baare mein poochna chahte hain, tab 'Where' ka pryog karte hain.",
            icon = Icons.Default.Place,
            badgeColor = Color(0xFF059669),
            badgeBg = Color(0xFFD1FAE5),
            examples = listOf(
                WhExample(
                    english = "Where do you live?",
                    hindi = "Aap kahan rehte hain?",
                    contextTag = "Personal Info"
                ),
                WhExample(
                    english = "Where is my phone? I can't find it.",
                    hindi = "Mera phone kahan hai? Mujhe mil nahi raha.",
                    contextTag = "Daily Life"
                ),
                WhExample(
                    english = "Where are you going this evening?",
                    hindi = "Aap aaj shaam kahan jaa rahe hain?",
                    contextTag = "Plans"
                ),
                WhExample(
                    english = "Where can we meet tomorrow for coffee?",
                    hindi = "Hum kal coffee ke liye kahan mil sakte hain?",
                    contextTag = "Social Meet"
                ),
                WhExample(
                    english = "Where is the nearest metro station?",
                    hindi = "sabse nazdeekee metro station kahan hai?",
                    contextTag = "Travel & Navigation"
                )
            )
        ),
        WhWordItem(
            id = "when",
            word = "When",
            hindiMeaning = "kab (Time & Occasions)",
            askingForEn = "Time, dates, schedules, occasions, or moments",
            askingForHi = "samay, tareekh, karyakram ya avasron ke baare mein poochhne ke liye",
            explanationEn = "Use 'When' to ask about the time an event happens, someone's arrival or departure, or general schedules and deadlines.",
            explanationHi = "jab Aap Kisi ghatna ke hone ke samay, tareekh, Kisi ke aane-jaane ya samany samay-sarnee ke baare mein poochna chahte hain, tab 'When' ka pryog karte hain.",
            icon = Icons.Default.AccessTime,
            badgeColor = Color(0xFFD97706),
            badgeBg = Color(0xFFFEF3C7),
            examples = listOf(
                WhExample(
                    english = "When does the grocery store open?",
                    hindi = "kirane ki dukaan kab khultee hai?",
                    contextTag = "Shopping"
                ),
                WhExample(
                    english = "When are you leaving for the airport?",
                    hindi = "Aap airport ke liye kab nikal rahe hain?",
                    contextTag = "Travel"
                ),
                WhExample(
                    english = "When will you call me back?",
                    hindi = "Aap Mujhe vapas kab kol krenge?",
                    contextTag = "Communication"
                ),
                WhExample(
                    english = "When is your birthday celebration?",
                    hindi = "Aapka janmdin ka jashn kab hai?",
                    contextTag = "Personal"
                ),
                WhExample(
                    english = "When did you complete your college degree?",
                    hindi = "aapne Apni college ki digree kab pooree ki?",
                    contextTag = "Background"
                )
            )
        ),
        WhWordItem(
            id = "who",
            word = "Who",
            hindiMeaning = "kaun / Kisne (People - Subject & Everyday Object)",
            askingForEn = "Identity of a person or group of people",
            askingForHi = "Kisi vyakti ya logon ki pahchan ke baare mein poochhne ke liye",
            explanationEn = "Use 'Who' to ask which person did an action, or who a person is. In modern everyday English, 'Who' is also universally used for people in both subject and object positions.",
            explanationHi = "jab Aap janna chahte hain ki Koi kaam Kisne kiya, ya saamne vala vyakti kaun hai, tab 'Who' ka pryog karte hain. aam bolchal mein Yeh sabse jyada istemal hota hai.",
            icon = Icons.Default.AccountCircle,
            badgeColor = Color(0xFF7C3AED),
            badgeBg = Color(0xFFEDE9FE),
            examples = listOf(
                WhExample(
                    english = "Who is standing at the front door?",
                    hindi = "mukhy darvaje par kaun khada hai?",
                    contextTag = "Observation"
                ),
                WhExample(
                    english = "Who is calling you on WhatsApp?",
                    hindi = "Aapko vhatsaep par kaun kol kar raha hai?",
                    contextTag = "Phone Call"
                ),
                WhExample(
                    english = "Who is your favorite cricket player?",
                    hindi = "Aapka pasandeeda kriket khiladee kaun hai?",
                    contextTag = "Preferences"
                ),
                WhExample(
                    english = "Who won the football match yesterday?",
                    hindi = "kal phutbol maich Kisne jeeta?",
                    contextTag = "Sports"
                ),
                WhExample(
                    english = "Who did you go to the market with?",
                    hindi = "Aap bajar Kiske saath gaye the?",
                    contextTag = "Casual Conversation"
                )
            )
        ),
        WhWordItem(
            id = "whom",
            word = "Whom",
            hindiMeaning = "Kise / Kisko (Formal Object for People)",
            askingForEn = "The person receiving the action (Formal/Official contexts)",
            askingForHi = "jis vyakti par kriya ka prbhav pad raha ho (aupcharik v aadhikarik batcheet)",
            explanationEn = "Use 'Whom' strictly in formal writing, official emails, legal documents, or formal job interviews when asking about the object of a verb or preposition.",
            explanationHi = "'Whom' ka pryog aupcharik lekhan, aadhikarik eemels ya intaravyoo mein us vyakti ke liye hota hai jo kriya prapt kar raha ho.",
            icon = Icons.Default.Badge,
            badgeColor = Color(0xFF475569),
            badgeBg = Color(0xFFF1F5F9),
            specialNoteEn = "⭐ Spoken English Reality: In casual daily conversations, native and fluent English speakers rarely use 'Whom'. Saying \"Who did you invite?\" is 100% natural and accepted, whereas \"Whom did you invite?\" sounds very stiff.",
            specialNoteHi = "⭐ batcheet ka niyam: rozamarra ki bolchal mein 'Whom' bohot kam bola jaata hai. aam batcheet mein 'Who' bolna hi sabse svabhavik mana jaata hai (jaise: \"Who were you talking to?\"). 'Whom' kewal phormal email ya intaravyoo mein istemal hota hai.",
            examples = listOf(
                WhExample(
                    english = "To whom should I send this job application?",
                    hindi = "Mujhe Yeh naukree ka aavedan Kise bhejna chahiye?",
                    contextTag = "Formal Email"
                ),
                WhExample(
                    english = "Whom did the manager select for the team lead role?",
                    hindi = "mainejar ne teem leed ke pad ke liye Kise chuna?",
                    contextTag = "Official / Office"
                ),
                WhExample(
                    english = "With whom were you speaking during the meeting?",
                    hindi = "meeting ke dauran Aap Kis-se baat kar rahe the?",
                    contextTag = "Formal Interview"
                )
            )
        ),
        WhWordItem(
            id = "whose",
            word = "Whose",
            hindiMeaning = "Kiska / Kiski / Kiske (Ownership & Possession)",
            askingForEn = "Possession, ownership, or responsibility",
            askingForHi = "malikana hak, adhikar ya vastu Kiski hai Yeh janne ke liye",
            explanationEn = "Use 'Whose' to ask who owns an item, or who is responsible for a turn or duty.",
            explanationHi = "jab Aap Yeh janna chahte hain ki Koi vastu Kiski hai ya Kisi kaam ki baree Kiski hai, tab 'Whose' ka pryog karte hain.",
            icon = Icons.Default.Key,
            badgeColor = Color(0xFFEA580C),
            badgeBg = Color(0xFFFFEDD5),
            examples = listOf(
                WhExample(
                    english = "Whose laptop bag is left on the chair?",
                    hindi = "kursi par Yeh laptop bag Kiska chhoota huaa hai?",
                    contextTag = "Office / School"
                ),
                WhExample(
                    english = "Whose turn is it to pay the bill?",
                    hindi = "bil bharne ki baree Kiski hai?",
                    contextTag = "Friends / Dining"
                ),
                WhExample(
                    english = "Whose car is parked in front of our gate?",
                    hindi = "Hamare get ke saamne Kiski car khadi hai?",
                    contextTag = "Neighborhood"
                ),
                WhExample(
                    english = "Whose signature is needed on this document?",
                    hindi = "is dastavez par Kiske hastakshar ki aavashyakta hai?",
                    contextTag = "Official"
                )
            )
        ),
        WhWordItem(
            id = "which",
            word = "Which",
            hindiMeaning = "kaun sa / kaun see (Choice among limited options)",
            askingForEn = "Choice between specific or limited items/options",
            askingForHi = "seemit vikalpon mein se Kisi ek ko chunne ke liye",
            explanationEn = "Use 'Which' when there is a fixed, visible, or limited set of options to choose from (e.g., between two shirts, three routes, or a specific list).",
            explanationHi = "jab Aapke saamne Kuch gine-chune vikalp hon aur unmen se Kisi ek ko chunna ho, tab 'Which' ka pryog karte hain.",
            icon = Icons.Default.Tune,
            badgeColor = Color(0xFF2563EB),
            badgeBg = Color(0xFFDBEAFE),
            examples = listOf(
                WhExample(
                    english = "Which color do you prefer: blue or black?",
                    hindi = "Aapko kaun sa rang pasand hai: neela ya kala?",
                    contextTag = "Shopping Choice"
                ),
                WhExample(
                    english = "Which bus goes directly to Rajiv Chowk?",
                    hindi = "kaun see bus seedhe rajeev chauk jaati hai?",
                    contextTag = "Commute"
                ),
                WhExample(
                    english = "Which movie do you want to watch tonight?",
                    hindi = "aaj raat Aap kaun see movie dekhna chahte hain?",
                    contextTag = "Entertainment"
                ),
                WhExample(
                    english = "Which one of these two jackets is warmer?",
                    hindi = "in dono jaikets mein se kaun see adhik garm hai?",
                    contextTag = "Comparison"
                )
            )
        ),
        WhWordItem(
            id = "why",
            word = "Why",
            hindiMeaning = "kyon / kisliye (Reason & Explanation)",
            askingForEn = "Reasons, causes, purposes, or explanations",
            askingForHi = "kaaran, vajah, uddeshy ya spashteekaran janne ke liye",
            explanationEn = "Use 'Why' to ask for the reason behind an action, an emotion, a decision, or an occurrence.",
            explanationHi = "jab Aap Kisi kary, nirnay, bhavna ya ghatna ke peeche ka kaaran ya vajah janna chahte hain, tab 'Why' ka pryog karte hain.",
            icon = Icons.Default.Lightbulb,
            badgeColor = Color(0xFFDC2626),
            badgeBg = Color(0xFFFEE2E2),
            examples = listOf(
                WhExample(
                    english = "Why are you late to the team meeting?",
                    hindi = "Aap teem meeting ke liye let kyon hain?",
                    contextTag = "Office Meeting"
                ),
                WhExample(
                    english = "Why did you decide to change your job?",
                    hindi = "aapne Apni naukree badalne ka phaisla kyon kiya?",
                    contextTag = "Career Discussion"
                ),
                WhExample(
                    english = "Why is the market closed on Tuesday?",
                    hindi = "mangalvar ko bajar kyon band hai?",
                    contextTag = "General Inquiry"
                ),
                WhExample(
                    english = "Why do you want to learn fluent English?",
                    hindi = "Aap pharratedar English kyon seekhna chahte hain?",
                    contextTag = "Motivation"
                ),
                WhExample(
                    english = "Why are you looking so stressed today?",
                    hindi = "Aap aaj itne tnav mein kyon dikh rahe hain?",
                    contextTag = "Caring & Empathy"
                )
            )
        ),
        WhWordItem(
            id = "how",
            word = "How",
            hindiMeaning = "kaise / kaisa / kis prkar (Manner, Method & State)",
            askingForEn = "Manner, process, method, condition, or well-being",
            askingForHi = "kaam karne ka treeka, prakriya, svasthy ya sthiti janne ke liye",
            explanationEn = "Use 'How' to ask about the way something is done (method/process) or the state/condition/health of a person or experience.",
            explanationHi = "jab Aap Kisi kaam ko karne ka treeka (prakriya) ya Kisi vyakti/cheej ki sthiti ya hal-chal janna chahte hain, tab 'How' ka pryog karte hain.",
            icon = Icons.Default.Build,
            badgeColor = Color(0xFF0D9488),
            badgeBg = Color(0xFFCCFBF1),
            specialNoteEn = "📌 Note on the 'How-Family': In Part A, we focus on core 'How' (manner & condition). The full extended family—like 'How much' (quantity), 'How many' (count), 'How often' (frequency), 'How long' (duration), and 'How far' (distance)—will be thoroughly mastered in Part B!",
            specialNoteHi = "📌 'How-parivaar' par not: Part A mein Hum mukhy 'How' (treeka aur hal-chal) seekh rahe hain. Iske vistrit parivaar (jaise How much, How many, How often, How long, How far) ko Hum Part B mein vistar se seekhenge!",
            examples = listOf(
                WhExample(
                    english = "How do you make this ginger tea so tasty?",
                    hindi = "Aap Yeh adarak valee chai itnee svadisht kaise bnate hain?",
                    contextTag = "Recipe / Method"
                ),
                WhExample(
                    english = "How was your interview today?",
                    hindi = "aaj Aapka intaravyoo kaisa raha?",
                    contextTag = "Experience Check"
                ),
                WhExample(
                    english = "How are you feeling after taking medicine?",
                    hindi = "dawa lene ke baad ab Aap kaisa mahsoos kar rahe hain?",
                    contextTag = "Health & Care"
                ),
                WhExample(
                    english = "How does this automated coffee machine work?",
                    hindi = "Yeh otomaitik coffee msheen kaise kaam karti hai?",
                    contextTag = "Instructions"
                ),
                WhExample(
                    english = "How can I improve my English speaking confidence?",
                    hindi = "Main Apne English bolne ke aatmvishvas ko kaise sudhar sakta hoon?",
                    contextTag = "Self-Growth"
                )
            )
        )
    )

    val comparisonsList: List<WhComparisonItem> = listOf(
        WhComparisonItem(
            title = "What vs. Which",
            hindiTitle = "What (aseemit vikalp) bnam Which (seemit vikalp)",
            item1Word = "What",
            item1RoleEn = "Open & unlimited choices (Any option in the world)",
            item1RoleHi = "khule aur aseemit vikalp (pooree duniya mein se Kuch bhi)",
            item1ExampleEn = "\"What is your favorite food?\"",
            item1ExampleHi = "(No list given — you can name anything)",
            item2Word = "Which",
            item2RoleEn = "Specific & limited choices (From a known/visible set)",
            item2RoleHi = "seemit aur nishchit vikalp (diye gaye vikalpon mein se)",
            item2ExampleEn = "\"Which dish do you want: Pasta or Pizza?\"",
            item2ExampleHi = "(Choice strictly between these two options)",
            keyDifferenceEn = "Rule of Thumb: If the listener can choose anything, use What. If choosing between 2 or 3 specific items, use Which.",
            keyDifferenceHi = "yad rakhne ka treeka: jab Koi bhi vikalp khula ho toh 'What' lgaen. jab 2-3 tay cheejon mein se chunna ho toh 'Which' lgaen."
        ),
        WhComparisonItem(
            title = "Whose vs. Who's",
            hindiTitle = "Whose (malikana hak) bnam Who's (Who is / Who has)",
            item1Word = "Whose",
            item1RoleEn = "Possessive word asking \"Who owns this?\" (No apostrophe)",
            item1RoleHi = "malikana hak poochhne vala shabd (bina epostrophee ke)",
            item1ExampleEn = "\"Whose car is parked outside?\"",
            item1ExampleHi = "(Kiski car bahar khadi hai?)",
            item2Word = "Who's",
            item2RoleEn = "Contraction / Short form for \"Who is\" or \"Who has\"",
            item2RoleHi = "\"Who is\" ya \"Who has\" ka sankshipt roop (epostrophee ke saath)",
            item2ExampleEn = "\"Who's (Who is) coming to the party?\"",
            item2ExampleHi = "(party mein kaun aa raha hai?)",
            keyDifferenceEn = "Rule of Thumb: If you can replace the word with \"Who is\", write Who's. If talking about ownership, write Whose.",
            keyDifferenceHi = "yad rakhne ka treeka: agar Aap 'Who is' bol sakte hain toh 'Who\'s' aaega. agar malikana hak btana hai toh 'Whose' aaega."
        ),
        WhComparisonItem(
            title = "When vs. What time",
            hindiTitle = "When (samany samay/tareekh) bnam What time (ghadi ka tay samay)",
            item1Word = "When",
            item1RoleEn = "General time, day, month, season, or occasion",
            item1RoleHi = "samany samay, din, tareekh, maheena ya Koi avasar",
            item1ExampleEn = "\"When is your vacation?\" -> \"Next month.\"",
            item1ExampleHi = "(\"Aapki chhuttiyan kab hain?\" -> \"agle mheene.\")",
            item2Word = "What time",
            item2RoleEn = "Exact, specific clock time (hours & minutes)",
            item2RoleHi = "ghadi ka nishchit samay (ghante aur minute mein)",
            item2ExampleEn = "\"What time is the flight?\" -> \"At 6:45 PM.\"",
            item2ExampleHi = "(\"phlait kitne bje hai?\" -> \"shaam 6:45 bje.\")",
            keyDifferenceEn = "Rule of Thumb: Use 'When' for broader time windows (days/weeks/years). Use 'What time' when you need the exact clock reading.",
            keyDifferenceHi = "yad rakhne ka treeka: 'When' vistrit samay (din/mheene) ke liye hota hai, jabki 'What time' ghadi ke pakke samay (kitne bje) ke liye hota hai."
        )
    )

    val revisionChartList: List<WhRevisionItem> = listOf(
        WhRevisionItem(
            targetTypeEn = "Person (Subject / General)",
            targetTypeHi = "vyakti (karta / samany)",
            whWord = "Who",
            hindiTrigger = "kaun / Kisne",
            sampleQuestion = "Who is calling you?",
            sampleAnswer = "Rahul is calling.",
            color = Color(0xFF7C3AED)
        ),
        WhRevisionItem(
            targetTypeEn = "Person (Formal Object)",
            targetTypeHi = "vyakti (aupcharik karm)",
            whWord = "Whom",
            hindiTrigger = "Kise / Kisko",
            sampleQuestion = "Whom should I contact?",
            sampleAnswer = "Contact the HR manager.",
            color = Color(0xFF475569)
        ),
        WhRevisionItem(
            targetTypeEn = "Possession / Ownership",
            targetTypeHi = "malikana hak / adhikar",
            whWord = "Whose",
            hindiTrigger = "Kiska / Kiski",
            sampleQuestion = "Whose keys are these?",
            sampleAnswer = "These are Priya's keys.",
            color = Color(0xFFEA580C)
        ),
        WhRevisionItem(
            targetTypeEn = "Things / Activities / Info",
            targetTypeHi = "cheezen / gtividhiyan / jankaree",
            whWord = "What",
            hindiTrigger = "kya",
            sampleQuestion = "What do you need?",
            sampleAnswer = "I need a glass of water.",
            color = Color(0xFF0284C7)
        ),
        WhRevisionItem(
            targetTypeEn = "Limited Set of Choices",
            targetTypeHi = "seemit vikalpon mein se chunav",
            whWord = "Which",
            hindiTrigger = "kaun sa / kaun see",
            sampleQuestion = "Which train goes to Delhi?",
            sampleAnswer = "The Shatabdi Express.",
            color = Color(0xFF2563EB)
        ),
        WhRevisionItem(
            targetTypeEn = "Place / Location / Direction",
            targetTypeHi = "sthan / jagah / pta",
            whWord = "Where",
            hindiTrigger = "kahan / kidhar",
            sampleQuestion = "Where is the library?",
            sampleAnswer = "It is on the second floor.",
            color = Color(0xFF059669)
        ),
        WhRevisionItem(
            targetTypeEn = "Time / Date / Occasion",
            targetTypeHi = "samay / tareekh / avasar",
            whWord = "When",
            hindiTrigger = "kab",
            sampleQuestion = "When will the meeting start?",
            sampleAnswer = "Tomorrow at 10 AM.",
            color = Color(0xFFD97706)
        ),
        WhRevisionItem(
            targetTypeEn = "Reason / Purpose / Motive",
            targetTypeHi = "kaaran / vajah / spashteekaran",
            whWord = "Why",
            hindiTrigger = "kyon / kisliye",
            sampleQuestion = "Why are you waiting here?",
            sampleAnswer = "Because it is raining outside.",
            color = Color(0xFFDC2626)
        ),
        WhRevisionItem(
            targetTypeEn = "Manner / Method / State",
            targetTypeHi = "treeka / prakriya / sthiti",
            whWord = "How",
            hindiTrigger = "kaise / kaisa / kis tarah",
            sampleQuestion = "How did you fix this error?",
            sampleAnswer = "I restarted the computer.",
            color = Color(0xFF0D9488)
        )
    )
}
