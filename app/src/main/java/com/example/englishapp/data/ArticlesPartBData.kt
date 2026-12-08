package com.example.englishapp.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Block
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CompareArrows
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.Hearing
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Work
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

data class SoundMatrixCategory(
    val titleEn: String,
    val titleHi: String,
    val soundSymbol: String,
    val hindiVowelEquiv: String,
    val ruleExplanationEn: String,
    val ruleExplanationHi: String,
    val items: List<SoundMatrixItem>,
    val badgeColor: Color,
    val badgeBg: Color
)

data class SoundMatrixItem(
    val phrase: String,
    val phoneticNote: String,
    val hindiMeaning: String,
    val isException: Boolean = false
)

data class ProfessionItem(
    val englishSentence: String,
    val hindiSentence: String,
    val jobTitle: String,
    val articleUsed: String,
    val phoneticReason: String
)

data class TheMasterCategory(
    val titleEn: String,
    val titleHi: String,
    val subtitleEn: String,
    val subtitleHi: String,
    val keyRule: String,
    val examples: List<TheMasterExample>,
    val badgeColor: Color,
    val badgeBg: Color,
    val icon: ImageVector
)

data class TheMasterExample(
    val english: String,
    val hindi: String,
    val highlightWord: String,
    val contextNote: String
)

data class ZeroArticleDeepCategory(
    val categoryNameEn: String,
    val categoryNameHi: String,
    val ruleSummaryEn: String,
    val ruleSummaryHi: String,
    val examples: List<ZeroArticleExamplePair>,
    val tagColor: Color,
    val tagBg: Color
)

data class ZeroArticleExamplePair(
    val naturalSentence: String,
    val hindiMeaning: String,
    val wrongVariant: String,
    val takeaway: String
)

data class DetailedComparisonItem(
    val topicTitleEn: String,
    val topicTitleHi: String,
    val optionA_Text: String,
    val optionA_Meaning: String,
    val optionA_Hindi: String,
    val optionB_Text: String,
    val optionB_Meaning: String,
    val optionB_Hindi: String,
    val optionC_Text: String? = null,
    val optionC_Meaning: String? = null,
    val optionC_Hindi: String? = null,
    val coreConcept: String
)

data class PartBMistakeItem(
    val id: String,
    val wrong: String,
    val correct: String,
    val errorTypeEn: String,
    val errorTypeHi: String,
    val explanationEn: String,
    val explanationHi: String,
    val speakingTip: String
)

object ArticlesPartBData {

    // ══════════════════════════════════════════════════════════════════════════
    // SECTION 1: A vs AN – SOUND MATRIX & PROFESSIONS
    // ══════════════════════════════════════════════════════════════════════════

    val soundMatrixCategories = listOf(
        SoundMatrixCategory(
            titleEn = "VOWEL SOUNDS → Use 'AN'",
            titleHi = "Vowel Sounds (Swar Dhwani) → 'AN' lagayein",
            soundSymbol = "/æ/, /e/, /ɪ/, /ɒ/, /ʌ/, /aʊ/ etc.",
            hindiVowelEquiv = "a, aa, i, ee, u, oo, e, ai, o, au",
            ruleExplanationEn = "Whenever the first spoken sound is a vowel sound (regardless of written spelling), always use 'AN'.",
            ruleExplanationHi = "Jab bhi bolne par pehli aawaaz vowel (a, e, i, o, u) ki aaye, toh bina spelling dekhe 'AN' lagayein.",
            items = listOf(
                SoundMatrixItem("an apple", "Starts with /æ/ (a) sound", "Ek seb"),
                SoundMatrixItem("an umbrella", "Starts with /ʌ/ (u) sound", "Ek chhaata"),
                SoundMatrixItem("an ice cream", "Starts with /aɪ/ (i) sound", "Ek ice cream"),
                SoundMatrixItem("an elephant", "Starts with /e/ (e) sound", "Ek haathi"),
                SoundMatrixItem("an orange", "Starts with /ɒ/ (o) sound", "Ek santra"),
                SoundMatrixItem("an eagle", "Starts with /iː/ (ee) sound", "Ek cheel / baaz"),
                SoundMatrixItem("an hour", "Silent 'H' → pronounced 'our'", "Ek ghanta", isException = true),
                SoundMatrixItem("an honest man", "Silent 'H' → pronounced 'onest'", "Ek imaandar aadmi", isException = true),
                SoundMatrixItem("an honor", "Silent 'H' → pronounced 'onor'", "Ek samman / gaurav", isException = true),
                SoundMatrixItem("an MBA graduate", "Letter 'M' pronounced as 'Em'", "Ek MBA graduate", isException = true),
                SoundMatrixItem("an MP (Member of Parliament)", "Letter 'M' pronounced as 'Em'", "Ek sansad (MP)", isException = true),
                SoundMatrixItem("an SMS / an OTP", "Letter 'S' / 'O' start with vowel sounds", "Ek SMS / ek OTP", isException = true),
                SoundMatrixItem("an FBI officer", "Letter 'F' pronounced as 'Ef'", "Ek FBI adhikari", isException = true)
            ),
            badgeColor = Color(0xFF0D9488),
            badgeBg = Color(0xFFF0FDFA)
        ),
        SoundMatrixCategory(
            titleEn = "CONSONANT SOUNDS → Use 'A'",
            titleHi = "Consonant Sounds (Vyanjan Dhwani) → 'A' lagayein",
            soundSymbol = "/b/, /k/, /d/, /f/, /g/, /j/, /w/ etc.",
            hindiVowelEquiv = "k, kh, g, ch, j, t, d, p, b, m, y, r, l, v",
            ruleExplanationEn = "Whenever the first spoken sound is a consonant sound (including 'yu' / 'wa'), always use 'A'.",
            ruleExplanationHi = "Jab bhi pehli aawaaz consonant ki nikle (jisme 'yu' aur 'wa' bhi shamil hain), toh 'A' lagayein.",
            items = listOf(
                SoundMatrixItem("a cat", "Starts with /k/ sound", "Ek billi"),
                SoundMatrixItem("a book", "Starts with /b/ sound", "Ek kitaab"),
                SoundMatrixItem("a doctor", "Starts with /d/ sound", "Ek doctor"),
                SoundMatrixItem("a laptop", "Starts with /l/ sound", "Ek laptop"),
                SoundMatrixItem("a pen", "Starts with /p/ sound", "Ek pen"),
                SoundMatrixItem("a house", "'H' is clearly pronounced /h/", "Ek ghar"),
                SoundMatrixItem("a hotel", "'H' is pronounced /h/", "Ek hotel"),
                SoundMatrixItem("a university", "Letter 'U' sounds like 'Yu' (Consonant!)", "Ek vishwavidyalaya", isException = true),
                SoundMatrixItem("a European country", "'Eu' sounds like 'Yu' (Consonant!)", "Ek European desh", isException = true),
                SoundMatrixItem("a uniform", "Starts with 'Yu' (Consonant!)", "Ek uniform", isException = true),
                SoundMatrixItem("a unique gift", "Starts with 'Yu' (Consonant!)", "Ek anokha gift", isException = true),
                SoundMatrixItem("a useful tip", "Starts with 'Yu' (Consonant!)", "Ek useful sujhav", isException = true),
                SoundMatrixItem("a one-rupee coin", "Letter 'O' sounds like 'Wa' (Consonant!)", "Ek rupaye ka sikka", isException = true),
                SoundMatrixItem("a one-way ticket", "Starts with 'Wa' (Consonant!)", "Ek tarfa ticket", isException = true)
            ),
            badgeColor = Color(0xFF2563EB),
            badgeBg = Color(0xFFEFF6FF)
        )
    )

    val professionsList = listOf(
        ProfessionItem(
            englishSentence = "She is an architect.",
            hindiSentence = "Woh ek architect (vastukaar) hai.",
            jobTitle = "architect",
            articleUsed = "an",
            phoneticReason = "Vowel sound /ɑːr/ -> 'an'"
        ),
        ProfessionItem(
            englishSentence = "My brother is a software engineer.",
            hindiSentence = "Mera bhai ek software engineer hai.",
            jobTitle = "software engineer",
            articleUsed = "a",
            phoneticReason = "'Software' starts with consonant /s/ -> 'a'"
        ),
        ProfessionItem(
            englishSentence = "He is an engineer.",
            hindiSentence = "Woh ek engineer hai.",
            jobTitle = "engineer",
            articleUsed = "an",
            phoneticReason = "'Engineer' starts with vowel /e/ -> 'an'"
        ),
        ProfessionItem(
            englishSentence = "Dr. Mehta is a renowned doctor.",
            hindiSentence = "Dr. Mehta ek prasiddh doctor hain.",
            jobTitle = "doctor",
            articleUsed = "a",
            phoneticReason = "Consonant /d/ -> 'a'"
        ),
        ProfessionItem(
            englishSentence = "She works as an accountant.",
            hindiSentence = "Woh ek accountant ke roop mein kaam karti hai.",
            jobTitle = "accountant",
            articleUsed = "an",
            phoneticReason = "Vowel sound /ə/ -> 'an'"
        ),
        ProfessionItem(
            englishSentence = "He wants to become a pilot.",
            hindiSentence = "Woh ek pilot banna chahta hai.",
            jobTitle = "pilot",
            articleUsed = "a",
            phoneticReason = "Consonant /p/ -> 'a'"
        ),
        ProfessionItem(
            englishSentence = "She is a lawyer in the High Court.",
            hindiSentence = "Woh High Court mein ek lawyer hai.",
            jobTitle = "lawyer",
            articleUsed = "a",
            phoneticReason = "Consonant /l/ -> 'a'"
        ),
        ProfessionItem(
            englishSentence = "His father is an honest officer.",
            hindiSentence = "Uske pita ek imaandar officer hain.",
            jobTitle = "officer",
            articleUsed = "an",
            phoneticReason = "Silent 'H' in honest -> vowel sound -> 'an'"
        )
    )

    // ══════════════════════════════════════════════════════════════════════════
    // SECTION 2: THE – SPECIFICITY, SECOND MENTION, SUPERLATIVES, ORDINALS
    // ══════════════════════════════════════════════════════════════════════════

    val theMasterCategories = listOf(
        TheMasterCategory(
            titleEn = "1. Specific Objects & Shared Context",
            titleHi = "1. Khaas cheezein aur Shared Context (Known to Both)",
            subtitleEn = "When both speaker and listener know the exact object in the immediate surroundings.",
            subtitleHi = "Jab bolne aur sunne wale dono ko samne maujood khaas cheez ka pata ho.",
            keyRule = "The object is visible or obviously understood in that physical location.",
            examples = listOf(
                TheMasterExample("Close the door, please.", "Kripya darwaza band kar dijiye.", "the door", "The specific door of the room you are in."),
                TheMasterExample("Could you please pass the salt?", "Kya aap woh namak pass kar sakte hain?", "the salt", "The salt shaker on the dining table."),
                TheMasterExample("Please turn off the light before leaving.", "Jaane se pehle kripya light band kar dein.", "the light", "The light switch in this room."),
                TheMasterExample("I left my car keys on the table.", "Maine apni car ki chabiyan table par chhod di.", "the table", "The known table in the living room."),
                TheMasterExample("The boss wants to see you in his cabin.", "Boss aapko apne cabin mein bulana chahte hain.", "The boss", "Your company's specific boss.")
            ),
            badgeColor = Color(0xFF2563EB),
            badgeBg = Color(0xFFEFF6FF),
            icon = Icons.Default.Star
        ),
        TheMasterCategory(
            titleEn = "2. Second Mention (Narrative Continuity)",
            titleHi = "2. Dobara Zikr (First Mention 'A' → Second Mention 'THE')",
            subtitleEn = "First mention introduces a general thing (a/an). Any second mention refers back to that exact item (the).",
            subtitleHi = "Pehli baar cheez ka parichay 'a/an' se hota hai. Dobara usi cheez ki baat ho toh woh specific (The) ban jaati hai.",
            keyRule = "Formula: 'I saw a [Noun]. The [Noun] was...'",
            examples = listOf(
                TheMasterExample(
                    english = "I bought a jacket and a shirt. The jacket was blue, but the shirt was white.",
                    hindi = "Maine ek jacket aur ek shirt khareedi. Woh jacket neeli thi, lekin shirt safed thi.",
                    highlightWord = "The jacket / the shirt",
                    contextNote = "First sentence introduces them (a jacket); second sentence specifies them (the jacket)."
                ),
                TheMasterExample(
                    english = "A woman walked into the store. The woman asked for the manager.",
                    hindi = "Ek mahila dukan mein aayi. Us mahila ne manager ke baare mein poocha.",
                    highlightWord = "The woman",
                    contextNote = "Second mention identifies that specific woman."
                ),
                TheMasterExample(
                    english = "We stayed at a hotel in Goa. The hotel had an amazing swimming pool.",
                    hindi = "Hum Goa ke ek hotel mein thehre. Us hotel mein ek shaandar swimming pool tha.",
                    highlightWord = "The hotel",
                    contextNote = "Refers back to the Goa hotel mentioned."
                ),
                TheMasterExample(
                    english = "He ordered a burger and french fries. The burger was freshly prepared.",
                    hindi = "Usne ek burger aur french fries order kiye. Woh burger taaza bana hua tha.",
                    highlightWord = "The burger",
                    contextNote = "The specific burger that was ordered."
                )
            ),
            badgeColor = Color(0xFF0D9488),
            badgeBg = Color(0xFFF0FDFA),
            icon = Icons.Default.AutoAwesome
        ),
        TheMasterCategory(
            titleEn = "3. Superlative Adjectives (Always 'THE')",
            titleHi = "3. Sarvashreshth Degree (Superlatives: -est / most)",
            subtitleEn = "Whenever you describe the highest, lowest, or most extreme quality, 'THE' is mandatory.",
            subtitleHi = "Jab kisi gun mein sabse shreshth ya charam sthiti batayein, toh 'THE' anivarya hai.",
            keyRule = "Rule: 'the + superlative adjective' (the best, the tallest, the most important).",
            examples = listOf(
                TheMasterExample("She is the smartest student in our university.", "Woh hamari university ki sabse smart chhatra hai.", "the smartest", "Highest intellect in the entire group."),
                TheMasterExample("This is the best movie I have ever watched.", "Yeh meri ab tak ki sabse behtareen film hai.", "the best", "Number one comparison."),
                TheMasterExample("Mount Everest is the highest mountain peak on Earth.", "Mount Everest Prithvi ki sabse oonchi parvat choti hai.", "the highest", "Absolute top altitude."),
                TheMasterExample("He solved the most difficult coding challenge.", "Usne sabse mushkil coding challenge solve kar diya.", "the most difficult", "Superlative with 'most'."),
                TheMasterExample("Today is the hottest day of the summer.", "Aaj garmiyon ka sabse garm din hai.", "the hottest", "Extreme weather day.")
            ),
            badgeColor = Color(0xFF7C3AED),
            badgeBg = Color(0xFFF5F3FF),
            icon = Icons.Default.Star
        ),
        TheMasterCategory(
            titleEn = "4. Ordinal Numbers & Sequential Positions",
            titleHi = "4. Kramsutra Sankhyayein (Ordinals: First, Second, Last)",
            subtitleEn = "Ordinal numbers point to one exact position in a sequence, so they always take 'THE'.",
            subtitleHi = "Kram batane wale shabd (pehla, doosra, aakhri, agla) specific position batate hain, isliye 'THE' lete hain.",
            keyRule = "the first, the second, the third, the next, the last, the only, the following.",
            examples = listOf(
                TheMasterExample("This is the first time I am visiting London.", "Yeh pehli baar hai jab main London aa raha hoon.", "the first time", "Ordinal position #1."),
                TheMasterExample("He won the second prize in the debate competition.", "Usne debate competition mein doosra prize jeeta.", "the second prize", "Exact rank in contest."),
                TheMasterExample("Please turn to the next page of your textbook.", "Kripya apni textbook ka agla page paltein.", "the next page", "Exact sequential page."),
                TheMasterExample("She was the last person to leave the meeting room.", "Woh meeting room chhodne wali aakhri vyakti thi.", "the last person", "Final position in sequence."),
                TheMasterExample("He is the only doctor available in the clinic tonight.", "Woh aaj raat clinic mein uplabdh ekmaatra doctor hain.", "the only doctor", "Single exclusive entity.")
            ),
            badgeColor = Color(0xFFD97706),
            badgeBg = Color(0xFFFFFBEB),
            icon = Icons.Default.Category
        ),
        TheMasterCategory(
            titleEn = "5. Unique Celestial & Environmental Realities",
            titleHi = "5. Unique Entities (Nature aur World ki Unique cheezein)",
            subtitleEn = "Things of which there is only one in the entire world or universe.",
            subtitleHi = "Poori duniya ya brahmaand mein jo cheez sirf ek hi hai.",
            keyRule = "the sun, the moon, the sky, the world, the earth, the equator, the internet.",
            examples = listOf(
                TheMasterExample("The sun rises in the east and sets in the west.", "Suraj poorav mein ugta hai aur pashchim mein doobta hai.", "The sun / the east / the west", "One sun and specific directions."),
                TheMasterExample("The moon is shining brightly through the clouds.", "Chand badalon ke beech chamak raha hai.", "The moon", "Only one natural moon."),
                TheMasterExample("We need to take urgent action to protect the environment.", "Hamein environment ki suraksha ke liye turant kadam uthane honge.", "the environment", "Global biosphere."),
                TheMasterExample("I looked up information on the internet.", "Maine internet par jankari search ki.", "the internet", "Global interconnected network.")
            ),
            badgeColor = Color(0xFF0284C7),
            badgeBg = Color(0xFFF0F9FF),
            icon = Icons.Default.Public
        )
    )

    // ══════════════════════════════════════════════════════════════════════════
    // SECTION 3: NO ARTICLE (ZERO ARTICLE Ø) – DETAILED CATEGORIES
    // ══════════════════════════════════════════════════════════════════════════

    val zeroArticleDeepCategories = listOf(
        ZeroArticleDeepCategory(
            categoryNameEn = "1. General Plural Categories (All in General)",
            categoryNameHi = "1. General Plurals (Category ki aam baat)",
            ruleSummaryEn = "When making broad statements about all members of a plural group, DO NOT use 'The'.",
            ruleSummaryHi = "Jab aap kisi plural group ke sabhi members ki general baat karte hain, toh 'The' kabhi na lagayein.",
            examples = listOf(
                ZeroArticleExamplePair(
                    naturalSentence = "Dogs are friendly and loyal animals.",
                    hindiMeaning = "Kutte friendly aur loyal jaanwar hote hain.",
                    wrongVariant = "❌ \"The dogs are friendly animals.\"",
                    takeaway = "Talking about all dogs on Earth, so zero article is required."
                ),
                ZeroArticleExamplePair(
                    naturalSentence = "Teachers work very hard to educate students.",
                    hindiMeaning = "Teachers students ko padhane ke liye bohot mehnat karte hain.",
                    wrongVariant = "❌ \"The teachers work very hard.\"",
                    takeaway = "General statement about the teaching profession as a whole."
                ),
                ZeroArticleExamplePair(
                    naturalSentence = "Smartphones have changed human communication.",
                    hindiMeaning = "Smartphones ne insani communication ko badal diya hai.",
                    wrongVariant = "❌ \"The smartphones have changed...\"",
                    takeaway = "General technological category."
                ),
                ZeroArticleExamplePair(
                    naturalSentence = "Children need love, guidance, and patience.",
                    hindiMeaning = "Bachhon ko pyaar, guidance aur dhairya ki zaroorat hoti hai.",
                    wrongVariant = "❌ \"The children need love...\"",
                    takeaway = "All children everywhere."
                )
            ),
            tagColor = Color(0xFF7C3AED),
            tagBg = Color(0xFFF5F3FF)
        ),
        ZeroArticleDeepCategory(
            categoryNameEn = "2. Uncountable Nouns in General Sense",
            categoryNameHi = "2. General Uncountable Nouns",
            ruleSummaryEn = "Abstract concepts, liquids, and bulk materials in a general sense take zero article.",
            ruleSummaryHi = "Abstract concepts, liquids aur materials jab general sense mein aayein toh koi Article nahi lagta.",
            examples = listOf(
                ZeroArticleExamplePair(
                    naturalSentence = "Water is essential for all living creatures.",
                    hindiMeaning = "Paani sabhi jeevit praniyon ke liye zaroori hai.",
                    wrongVariant = "❌ \"The water is essential...\"",
                    takeaway = "General liquid requirement for biology."
                ),
                ZeroArticleExamplePair(
                    naturalSentence = "I love listening to music while working.",
                    hindiMeaning = "Mujhe kaam karte samay music sunna pasand hai.",
                    wrongVariant = "❌ \"I love listening to the music...\"",
                    takeaway = "General abstract hobby/art form."
                ),
                ZeroArticleExamplePair(
                    naturalSentence = "Knowledge gives people confidence and clarity.",
                    hindiMeaning = "Gyaan logon ko confidence aur clarity deta hai.",
                    wrongVariant = "❌ \"The knowledge gives...\"",
                    takeaway = "Abstract universal concept."
                ),
                ZeroArticleExamplePair(
                    naturalSentence = "Sugar dissolves quickly in hot tea.",
                    hindiMeaning = "Cheeni garm chai mein jaldi ghul jaati hai.",
                    wrongVariant = "❌ \"The sugar dissolves...\"",
                    takeaway = "General chemical behavior of sugar."
                )
            ),
            tagColor = Color(0xFF0D9488),
            tagBg = Color(0xFFF0FDFA)
        ),
        ZeroArticleDeepCategory(
            categoryNameEn = "3. Languages & Academic Subjects",
            categoryNameHi = "3. Bhashayein aur Subjects (Languages & Subjects)",
            ruleSummaryEn = "Names of languages and school/college subjects never take an article.",
            ruleSummaryHi = "Languages aur subjects ke naam se pehle Article nahi lagaya jaata.",
            examples = listOf(
                ZeroArticleExamplePair(
                    naturalSentence = "She speaks Spanish, German, and fluent English.",
                    hindiMeaning = "Woh Spanish, German aur fluent English bolti hai.",
                    wrongVariant = "❌ \"She speaks the English and the Spanish.\"",
                    takeaway = "Note: 'The English' means English people, NOT the language!"
                ),
                ZeroArticleExamplePair(
                    naturalSentence = "Priya is studying Mathematics and Physics.",
                    hindiMeaning = "Priya Mathematics aur Physics padh rahi hai.",
                    wrongVariant = "❌ \"Priya is studying the Mathematics.\"",
                    takeaway = "Academic disciplines take zero article."
                ),
                ZeroArticleExamplePair(
                    naturalSentence = "We have a History exam tomorrow morning.",
                    hindiMeaning = "Kal subah hamara History ka exam hai.",
                    wrongVariant = "❌ \"We have the History exam...\"",
                    takeaway = "Subject name takes zero article."
                )
            ),
            tagColor = Color(0xFF2563EB),
            tagBg = Color(0xFFEFF6FF)
        ),
        ZeroArticleDeepCategory(
            categoryNameEn = "4. Daily Regular Meals (Breakfast, Lunch, Dinner)",
            categoryNameHi = "4. Regular Daily Meals (Breakfast, Lunch, Dinner)",
            ruleSummaryEn = "Daily routine meal times take zero article (unless qualified by a specific adjective or party).",
            ruleSummaryHi = "Daily routine ke meals (nashta, lunch, dinner) se pehle Article nahi lagta.",
            examples = listOf(
                ZeroArticleExamplePair(
                    naturalSentence = "I had breakfast at 8:00 AM this morning.",
                    hindiMeaning = "Maine aaj subah 8:00 baje breakfast kiya.",
                    wrongVariant = "❌ \"I had the breakfast / a breakfast at 8:00 AM.\"",
                    takeaway = "Standard daily routine meal."
                ),
                ZeroArticleExamplePair(
                    naturalSentence = "What would you like to have for lunch?",
                    hindiMeaning = "Aap lunch mein kya lena pasand karenge?",
                    wrongVariant = "❌ \"What for the lunch?\"",
                    takeaway = "Daily meal inquiry."
                ),
                ZeroArticleExamplePair(
                    naturalSentence = "Dinner is served on the terrace tonight.",
                    hindiMeaning = "Aaj raat ka khana terrace par serve kiya gaya hai.",
                    wrongVariant = "❌ \"The dinner is served...\"",
                    takeaway = "Evening routine meal."
                )
            ),
            tagColor = Color(0xFFD97706),
            tagBg = Color(0xFFFFFBEB)
        ),
        ZeroArticleDeepCategory(
            categoryNameEn = "5. Sports, Games & Routine Activities",
            categoryNameHi = "5. Khel, Games aur Activities (Sports & Hobbies)",
            ruleSummaryEn = "Sports, ball games, and board games take zero article.",
            ruleSummaryHi = "Sports, ball games aur board games ke naam se pehle Article nahi lagta.",
            examples = listOf(
                ZeroArticleExamplePair(
                    naturalSentence = "They play cricket in the park every Sunday.",
                    hindiMeaning = "Ve har Sunday park mein cricket khelte hain.",
                    wrongVariant = "❌ \"They play the cricket in the park.\"",
                    takeaway = "Sports names take no article."
                ),
                ZeroArticleExamplePair(
                    naturalSentence = "Do you know how to play chess?",
                    hindiMeaning = "Kya aap jaante hain ki chess kaise khelte hain?",
                    wrongVariant = "❌ \"How to play the chess?\"",
                    takeaway = "Board game title."
                ),
                ZeroArticleExamplePair(
                    naturalSentence = "She plays badminton and table tennis regularly.",
                    hindiMeaning = "Woh regularly badminton aur table tennis khelti hai.",
                    wrongVariant = "❌ \"She plays the badminton...\"",
                    takeaway = "All racquet sports take zero article."
                )
            ),
            tagColor = Color(0xFF059669),
            tagBg = Color(0xFFECFDF5)
        ),
        ZeroArticleDeepCategory(
            categoryNameEn = "6. Primary Purpose of Institutions (School, Bed, Hospital)",
            categoryNameHi = "6. Sansthano ka mool uddeshya (School, Bed, Hospital, Prison)",
            ruleSummaryEn = "When you go to a place for its main intended purpose (study, sleep, medical care), drop 'THE'.",
            ruleSummaryHi = "Jab aap kisi jagah par uske main motive (padhai, sona, ilaaj) ke liye jaate hain, toh 'THE' hat jaata hai.",
            examples = listOf(
                ZeroArticleExamplePair(
                    naturalSentence = "I am very tired, I am going to bed.",
                    hindiMeaning = "Main bohot thak gaya hoon, main sone ja raha hoon.",
                    wrongVariant = "❌ \"I am going to the bed.\" (unless referring to furniture)",
                    takeaway = "'Go to bed' means to sleep."
                ),
                ZeroArticleExamplePair(
                    naturalSentence = "The children go to school by bus.",
                    hindiMeaning = "Bachhe bus se school (padhne) jaate hain.",
                    wrongVariant = "❌ \"Children go to the school...\"",
                    takeaway = "Going as students to learn -> No article."
                ),
                ZeroArticleExamplePair(
                    naturalSentence = "He was injured and taken to hospital.",
                    hindiMeaning = "Woh ghayal ho gaya aur use hospital (ilaaj ke liye) le jaya gaya.",
                    wrongVariant = "❌ \"Taken to the hospital\" (as patient)",
                    takeaway = "Primary purpose of medical care -> No article."
                )
            ),
            tagColor = Color(0xFFDC2626),
            tagBg = Color(0xFFFEF2F2)
        )
    )

    // ══════════════════════════════════════════════════════════════════════════
    // SECTION 4: IN-DEPTH COMPARISONS (A vs THE vs ZERO)
    // ══════════════════════════════════════════════════════════════════════════

    val detailedComparisons = listOf(
        DetailedComparisonItem(
            topicTitleEn = "1. Phone: Any Device vs. That Specific Device",
            topicTitleHi = "1. Phone: Koi bhi phone vs. wahi khaas phone",
            optionA_Text = "\"I need a phone.\"",
            optionA_Meaning = "Any working phone will do. I just need to make an urgent call or check an OTP.",
            optionA_Hindi = "Mujhe (koi bhi) ek phone chahiye call karne ke liye.",
            optionB_Text = "\"I need the phone.\"",
            optionB_Meaning = "The specific phone (e.g. my own lost handset or the office phone we share).",
            optionB_Hindi = "Mujhe woh khaas phone chahiye (jiski hum baat kar rahe the).",
            coreConcept = "'A' asks for any general tool; 'THE' demands a specific, identified unit."
        ),
        DetailedComparisonItem(
            topicTitleEn = "2. Taxi: Street Hail vs. App Booking",
            topicTitleHi = "2. Taxi: Sadak par koi taxi vs. book ki hui taxi",
            optionA_Text = "\"Let's take a taxi.\"",
            optionA_Meaning = "Let's wave down any passing taxi on the road (general option).",
            optionA_Hindi = "Chalo koi taxi le lete hain.",
            optionB_Text = "\"The taxi has arrived.\"",
            optionB_Meaning = "The specific Uber/Ola cab we booked 5 minutes ago is waiting outside.",
            optionB_Hindi = "(Hamari book ki hui) woh taxi aa gayi hai.",
            coreConcept = "Once booked or identified, 'a taxi' immediately becomes 'the taxi'."
        ),
        DetailedComparisonItem(
            topicTitleEn = "3. Doctor: Medical Advice vs. Family Physician",
            topicTitleHi = "3. Doctor: Koi bhi doctor vs. apne regular doctor",
            optionA_Text = "\"She needs to see a doctor.\"",
            optionA_Meaning = "She is sick and needs any qualified medical practitioner.",
            optionA_Hindi = "Use kisi doctor ko dikhane ki zaroorat hai.",
            optionB_Text = "\"She is at the doctor.\"",
            optionB_Meaning = "She has an appointment with her specific family doctor/clinic.",
            optionB_Hindi = "Woh (apne regular) doctor ke clinic par hai.",
            coreConcept = "'A doctor' = profession/any physician; 'The doctor' = regular personal doctor."
        ),
        DetailedComparisonItem(
            topicTitleEn = "4. Apples: General Fruit vs. Specific Basket",
            topicTitleHi = "4. Apples: Fruit ki general category vs. basket ke specific seb",
            optionA_Text = "\"Apples are rich in fiber and vitamins.\"",
            optionA_Meaning = "All apples in the world (General category -> Zero article Ø).",
            optionA_Hindi = "Seb fiber aur vitamins se bharpoor hote hain (general facts).",
            optionB_Text = "\"The apples in this basket are sweet.\"",
            optionB_Meaning = "Only the specific batch of apples sitting right here on the table.",
            optionB_Hindi = "Is basket wale (khaas) seb bohot meethe hain.",
            coreConcept = "General species = Zero article; Localized specific set = 'THE'."
        ),
        DetailedComparisonItem(
            topicTitleEn = "5. Coffee: General Drink vs. Single Cup vs. The Brewed Cup",
            topicTitleHi = "5. Coffee: General beverage vs. ek cup vs. woh khaas cup",
            optionA_Text = "\"I love coffee.\" (Zero Article Ø)",
            optionA_Meaning = "General preference: I like the beverage in general.",
            optionA_Hindi = "Mujhe coffee pasand hai (general aadat).",
            optionB_Text = "\"I ordered a coffee.\" ('A')",
            optionB_Meaning = "Single countable order: I ordered one cup of coffee at the cafe.",
            optionB_Hindi = "Maine (ek cup) coffee order ki.",
            optionC_Text = "\"The coffee was too cold.\" ('THE')",
            optionC_Meaning = "The specific cup served to my table.",
            optionC_Hindi = "Woh (serve ki gayi) coffee thandi thi.",
            coreConcept = "Drink type = Ø | One cup order = 'A' | That served cup = 'THE'."
        ),
        DetailedComparisonItem(
            topicTitleEn = "6. School: Student Purpose vs. Parent Visitor",
            topicTitleHi = "6. School: Student ke roop mein vs. visitor ke roop mein",
            optionA_Text = "\"Rohan goes to school at 7:30 AM.\"",
            optionA_Meaning = "He attends school as a student for studying (primary purpose = Ø).",
            optionA_Hindi = "Rohan subah 7:30 baje school jaata hai (padhai karne).",
            optionB_Text = "\"His father went to the school for PTM.\"",
            optionB_Meaning = "His father visited the school building as an adult visitor.",
            optionB_Hindi = "Uske pita PTM ke liye school (building) gaye.",
            coreConcept = "Institutions for education/sleep = Ø | Visiting the physical premises = 'THE'."
        )
    )

    // ══════════════════════════════════════════════════════════════════════════
    // SECTION 5: COMMON MISTAKES & EXPLANATIONS (12 High-Frequency Cases)
    // ══════════════════════════════════════════════════════════════════════════

    val partBMistakesList = listOf(
        PartBMistakeItem(
            id = "pm_engineer",
            wrong = "She is engineer.",
            correct = "She is an engineer.",
            errorTypeEn = "Missing article before singular job/profession",
            errorTypeHi = "Job ya profession se pehle article na lagana",
            explanationEn = "In English, singular professions always require 'a' or 'an'. Since 'engineer' starts with a vowel sound /e/, use 'an'.",
            explanationHi = "English mein singular profession batane ke liye 'a' ya 'an' lagana zaroori hai. 'Engineer' ka sound vowel 'e' se shuru hota hai, isliye 'an' lagega.",
            speakingTip = "Always say: \"I am a student\", \"She is an engineer\", \"He is a manager\"."
        ),
        PartBMistakeItem(
            id = "pm_honest",
            wrong = "He is a honest police officer.",
            correct = "He is an honest police officer.",
            errorTypeEn = "Letter vs Sound confusion (Silent 'H')",
            errorTypeHi = "Silent 'H' ke kaaran sound pehchanne mein bhool",
            explanationEn = "The letter 'H' in 'honest' is completely silent. The word begins with the vowel sound /ɒ/ (like 'onest'), so it takes 'AN'.",
            explanationHi = "'Honest' mein 'H' silent hota hai, sound 'onest' (vowel) se shuru hota hai, isliye 'AN' lagega.",
            speakingTip = "Remember: an hour, an honest man, an honor, an heir."
        ),
        PartBMistakeItem(
            id = "pm_university",
            wrong = "She got admission in an university.",
            correct = "She got admission in a university.",
            errorTypeEn = "Spelling vowel 'U' with consonant sound 'Yu'",
            errorTypeHi = "Akshar 'U' ka sound consonant 'Yu' hona",
            explanationEn = "The word 'university' starts with the consonant sound /juː/ (sounds like 'you' / 'y'). Therefore, it takes 'A', not 'AN'.",
            explanationHi = "'University' ki spelling bhale 'U' se ho, par bolne mein aawaaz 'yu' (consonant 'y') ki aati hai, isliye 'A' lagega.",
            speakingTip = "Rule: a university, a European trip, a uniform, a unique design."
        ),
        PartBMistakeItem(
            id = "pm_dogs_plural",
            wrong = "The dogs are very faithful animals.",
            correct = "Dogs are very faithful animals.",
            errorTypeEn = "Overusing 'THE' on general plural statements",
            errorTypeHi = "General plural statements par galti se 'THE' lagana",
            explanationEn = "When you talk about a category in general (all dogs everywhere), use plural with zero article. 'The dogs' refers only to specific dogs.",
            explanationHi = "Duniya ke sabhi kutton ki general baat ho toh 'Dogs' bolein. 'The dogs' bolne se kisi specific gali ya ghar ke kutton ka matlab nikalta hai.",
            speakingTip = "General facts: \"Cats hate water\", \"Children love sweets\", \"Birds fly\"."
        ),
        PartBMistakeItem(
            id = "pm_dinner",
            wrong = "I had the dinner at 9 PM.",
            correct = "I had dinner at 9 PM.",
            errorTypeEn = "Adding 'THE' before routine daily meals",
            errorTypeHi = "Routine meals (Breakfast, Lunch, Dinner) se pehle 'THE' lagana",
            explanationEn = "Routine daily meals take zero article unless there is a specific adjective or a special anniversary party banquet.",
            explanationHi = "Rozmarra ke meals (Breakfast, Lunch, Dinner) se pehle koi Article nahi lagta.",
            speakingTip = "Say: \"Let's eat dinner\", \"Have you had breakfast?\", \"Lunch is ready\"."
        ),
        PartBMistakeItem(
            id = "pm_language",
            wrong = "She speaks the fluent English very well.",
            correct = "She speaks fluent English very well.",
            errorTypeEn = "Adding 'THE' before language names",
            errorTypeHi = "Languages ke naam se pehle 'THE' lagana",
            explanationEn = "Names of languages take zero article. Note that 'The English' refers to English people/nation, not the spoken language.",
            explanationHi = "Languages ke naam (English, Hindi, Spanish) se pehle Article nahi lagta. 'The English' ka matlab English log hota hai, bhasha nahi!",
            speakingTip = "Say: \"I am learning German\", \"He speaks Hindi fluently\"."
        ),
        PartBMistakeItem(
            id = "pm_sports",
            wrong = "We play the cricket every Sunday morning.",
            correct = "We play cricket every Sunday morning.",
            errorTypeEn = "Adding 'THE' before sports and games",
            errorTypeHi = "Sports aur games ke naam se pehle 'THE' lagana",
            explanationEn = "Sports, ball games, and board games take zero article (football, cricket, chess, tennis).",
            explanationHi = "Cricket, football, chess ya kisi bhi khel ke naam se pehle 'the' nahi lagta.",
            speakingTip = "Say: \"I love playing badminton\", \"She is good at chess\"."
        ),
        PartBMistakeItem(
            id = "pm_uncountable_liquid",
            wrong = "Please give me a water.",
            correct = "Please give me some water / a glass of water.",
            errorTypeEn = "Placing 'a/an' directly on uncountable liquids",
            errorTypeHi = "Uncountable liquids par seedhe 'a' lagana",
            explanationEn = "Uncountable substances (water, tea, milk, coffee) cannot be counted as 1, 2, 3 directly. Add a quantifier unit like 'a glass of' or 'some'.",
            explanationHi = "Paani ko seedhe count nahi kiya ja sakta, isliye 'a water' galat hai. 'some water' ya 'a glass of water' bolein.",
            speakingTip = "Say: \"a cup of tea\", \"a bottle of water\", \"a slice of cheese\"."
        ),
        PartBMistakeItem(
            id = "pm_ordinal_the",
            wrong = "He won first prize in the singing contest.",
            correct = "He won the first prize in the singing contest.",
            errorTypeEn = "Omitting 'THE' before ordinal ranking numbers",
            errorTypeHi = "Ordinal numbers (First, Second, Last) se pehle 'THE' chhodna",
            explanationEn = "Ordinal numbers (first, second, third, next, last) point to an exact position, so 'THE' is required.",
            explanationHi = "Order batane wale shabdon (first, second, last, next) se pehle hamesha 'THE' lagana zaroori hai.",
            speakingTip = "Say: \"the first time\", \"the second floor\", \"the last row\", \"the next stop\"."
        ),
        PartBMistakeItem(
            id = "pm_second_mention",
            wrong = "I bought a new laptop. A laptop is very fast.",
            correct = "I bought a new laptop. The laptop is very fast.",
            errorTypeEn = "Failing to switch to 'THE' on second mention",
            errorTypeHi = "Second mention hone par 'THE' mein na badalna",
            explanationEn = "When you introduce something, use 'a/an'. When you talk about the same item again, the listener now knows it, so switch to 'THE'.",
            explanationHi = "Pehli baar zikr par 'a laptop' bola jaata hai. Dobara usi laptop ki baat karte samay woh specific ho chuka hota hai, isliye 'The laptop' bolein.",
            speakingTip = "Formula: Introduce with 'A' → Continue story with 'THE'."
        ),
        PartBMistakeItem(
            id = "pm_superlative",
            wrong = "He is tallest boy in our basketball team.",
            correct = "He is the tallest boy in our basketball team.",
            errorTypeEn = "Omitting 'THE' before superlative adjectives",
            errorTypeHi = "Superlative degree se pehle 'THE' chhodna",
            explanationEn = "Superlative adjectives (-est or most) specify the unique extreme entity, so they must always have 'THE'.",
            explanationHi = "Sabse ooncha, sabse tez ya sabse achha batate samay 'the' lagana zaroori hai (the tallest, the best, the most expensive).",
            speakingTip = "Say: \"the best player\", \"the fastest car\", \"the most important factor\"."
        ),
        PartBMistakeItem(
            id = "pm_country",
            wrong = "She is traveling to the Canada next month.",
            correct = "She is traveling to Canada next month.",
            errorTypeEn = "Adding 'THE' before standard individual country names",
            errorTypeHi = "Standard country names se pehle galti se 'THE' lagana",
            explanationEn = "Individual countries (India, Canada, Japan, Germany) take no article. Only plural nations or those with 'Kingdom/States/Republic' take 'the' (the USA, the UK, the Netherlands).",
            explanationHi = "General country names se pehle 'the' nahi lagta (India, Canada, Japan, France). Sirf the USA, the UK, the UAE jaise countries mein 'the' lagta hai.",
            speakingTip = "Say: \"in India\", \"in Canada\", \"in France\" vs \"in the USA\", \"in the UK\"."
        )
    )

    val quickMasterSummary = listOf(
        Pair("A vs AN", "100% SOUND-BASED: 'AN' for vowel sounds (an hour, an MBA), 'A' for consonant sounds (a university, a European trip)."),
        Pair("Professions", "Mandatory before singular jobs: \"She is an engineer\", \"He is a doctor\", \"I am a lawyer\"."),
        Pair("THE (Specific)", "Used for shared context (\"close the door\"), 2nd mentions, superlatives (\"the best\"), ordinals (\"the first\"), and unique nature (\"the sun\")."),
        Pair("ZERO (Ø)", "No article for general plurals (\"Dogs are friendly\"), uncountables (\"Water is life\"), daily meals (\"had breakfast\"), sports (\"play cricket\"), and languages.")
    )
}
