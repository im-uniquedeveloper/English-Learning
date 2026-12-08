package com.example.englishapp.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Block
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CompareArrows
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.Filter1
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.Star
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

data class ArticleIntroItem(
    val titleEn: String,
    val titleHi: String,
    val descriptionEn: String,
    val descriptionHi: String,
    val exampleEn: String,
    val exampleHi: String
)

data class ArticleRuleExample(
    val english: String,
    val hindi: String,
    val highlight: String,
    val note: String
)

data class SoundRuleCase(
    val titleEn: String,
    val titleHi: String,
    val ruleEn: String,
    val ruleHi: String,
    val soundSymbol: String,
    val examples: List<String>,
    val exceptions: List<String>,
    val badgeColor: Color,
    val badgeBg: Color
)

data class ArticleSectionItem(
    val id: String,
    val titleEn: String,
    val titleHi: String,
    val articleWord: String,
    val meaningEn: String,
    val meaningHi: String,
    val whenToUseEn: String,
    val whenToUseHi: String,
    val keyPoints: List<String>,
    val dailyLine: String,
    val dailyLineHindi: String,
    val dailyLineContext: String,
    val examples: List<ArticleRuleExample>,
    val badgeColor: Color,
    val badgeBg: Color,
    val icon: ImageVector
)

data class ArticleComparison(
    val id: String,
    val topicTitle: String,
    val optionA: String,
    val optionAMeaning: String,
    val optionAHindi: String,
    val optionB: String,
    val optionBMeaning: String,
    val optionBHindi: String,
    val keyTakeaway: String
)

data class ArticleMistake(
    val id: String,
    val wrong: String,
    val correct: String,
    val explanationEn: String,
    val explanationHi: String,
    val tip: String
)

object ArticlesData {

    val introPoints = listOf(
        ArticleIntroItem(
            titleEn = "Gives Immediate Clarity",
            titleHi = "Clarity aur Sandarbh (Spashtata)",
            descriptionEn = "Articles (A, An, The) tell the listener whether you are talking about any general item or one specific item.",
            descriptionHi = "Articles batate hain ki aap kisi aam cheez ki baat kar rahe hain ya kisi khaas cheez ki.",
            exampleEn = "\"I need a pen.\" (Any pen) vs \"I need the blue pen.\" (Specific pen)",
            exampleHi = "\"Mujhe ek pen chahiye\" (koi bhi) vs \"Mujhe woh neela pen chahiye\" (khaas)"
        ),
        ArticleIntroItem(
            titleEn = "Prevents Broken English",
            titleHi = "Tooti-Phooti English se Bachav",
            descriptionEn = "Saying 'I saw car' sounds incomplete. Saying 'I saw a car' or 'I saw the car' makes you sound natural and fluent.",
            descriptionHi = "'I saw car' bolna adhoora lagta hai. 'I saw a car' bolne se aapki English natural lagti hai.",
            exampleEn = "\"She is doctor.\" ❌ -> \"She is a doctor.\" ✅",
            exampleHi = "Singular profession batane ke liye 'a/an' lagana zaroori hai."
        )
    )

    // Section 1: Sound Rules
    val soundRules = listOf(
        SoundRuleCase(
            titleEn = "Use 'AN' before VOWEL SOUNDS",
            titleHi = "Vowel Sound se pehle 'AN' lagayein",
            ruleEn = "Listen to the first SOUND, not the spelling! If it sounds like (a, e, i, o, u / a, aa, i, ee, u, oo, e, ai, o, au), use AN.",
            ruleHi = "Spelling nahi, aawaaz (Sound) sunein! Agar pehli aawaaz vowel (a, e, i, o, u) ki hai, toh 'AN' lagayein.",
            soundSymbol = "Vowel Sounds / Swar",
            examples = listOf("an apple", "an egg", "an ice cream", "an orange", "an umbrella"),
            exceptions = listOf(
                "an hour (Silent 'H' -> sounds like 'our')",
                "an honest man (Silent 'H' -> sounds like 'onest')",
                "an MBA student (Starts with 'em' sound)",
                "an MP / an FBI officer (Starts with 'em' / 'ef' vowel sounds)"
            ),
            badgeColor = Color(0xFF0D9488),
            badgeBg = Color(0xFFF0FDFA)
        ),
        SoundRuleCase(
            titleEn = "Use 'A' before CONSONANT SOUNDS",
            titleHi = "Consonant Sound se pehle 'A' lagayein",
            ruleEn = "If the first sound is a consonant sound (b, c, d, f, g, k, p, t, y, w), use A.",
            ruleHi = "Agar pehli aawaaz consonant sound ki hai, toh 'A' lagayein.",
            soundSymbol = "Consonant Sounds / Vyanjan",
            examples = listOf("a book", "a cat", "a doctor", "a laptop", "a house (H is pronounced)"),
            exceptions = listOf(
                "a university (Starts with 'yu' consonant sound, not vowel!)",
                "a European trip (Starts with 'yu' sound)",
                "a uniform (Starts with 'yu' sound)",
                "a one-rupee coin (Starts with 'wa' sound)"
            ),
            badgeColor = Color(0xFF2563EB),
            badgeBg = Color(0xFFEFF6FF)
        )
    )

    // Section 1: A and AN data
    val section1AandAn = ArticleSectionItem(
        id = "sec_a_an",
        titleEn = "Section 1: Indefinite Articles (A & AN)",
        titleHi = "Khand 1: A aur AN ka sahi use",
        articleWord = "A / AN",
        meaningEn = "Means 'one' or 'any' non-specific singular countable person or thing.",
        meaningHi = "Matlab: 'Ek' ya 'koi bhi' general singular countable cheez ya vyakti.",
        whenToUseEn = "Use with singular countable nouns when mentioning something for the first time or when it doesn't matter which exact one.",
        whenToUseHi = "Jab aap kisi singular cheez ka pehli baar zikr karte hain ya koi bhi ek cheez maangte hain.",
        keyPoints = listOf(
            "Only for SINGULAR Countable items (never say 'a books' or 'a water')",
            "Rule is 100% SOUND-BASED (An hour ✅, A university ✅)",
            "Mandatory before professions/jobs (He is a teacher ✅, She is an engineer ✅)"
        ),
        dailyLine = "I need a taxi.",
        dailyLineHindi = "Mujhe (koi bhi) ek taxi chahiye.",
        dailyLineContext = "Daily Speaking Line: You are outside and need any taxi, not a pre-booked specific one.",
        examples = listOf(
            ArticleRuleExample(
                english = "I bought a new phone yesterday.",
                hindi = "Maine kal ek naya phone khareeda.",
                highlight = "a new phone",
                note = "First mention, singular countable"
            ),
            ArticleRuleExample(
                english = "She ordered an apple juice.",
                hindi = "Usne ek apple juice order kiya.",
                highlight = "an apple",
                note = "Vowel sound ('a')"
            ),
            ArticleRuleExample(
                english = "He will arrive in an hour.",
                hindi = "Woh ek ghante mein pahuchega.",
                highlight = "an hour",
                note = "Silent 'H' makes vowel sound"
            ),
            ArticleRuleExample(
                english = "My brother is a software developer.",
                hindi = "Mera bhai ek software developer hai.",
                highlight = "a software developer",
                note = "Job/profession requires a/an"
            )
        ),
        badgeColor = Color(0xFF0D9488),
        badgeBg = Color(0xFFF0FDFA),
        icon = Icons.Default.Filter1
    )

    // Section 2: THE data
    val section2The = ArticleSectionItem(
        id = "sec_the",
        titleEn = "Section 2: Definite Article (THE)",
        titleHi = "Khand 2: THE ka sateek use",
        articleWord = "THE",
        meaningEn = "Means 'that specific one' known to both the speaker and listener.",
        meaningHi = "Matlab: 'Woh khaas/specific' cheez jiske baare mein bolne aur sunne wale dono jaante hain.",
        whenToUseEn = "Use when the listener already knows which exact item you mean, for second mentions, for unique things, and superlatives.",
        whenToUseHi = "Jab sunne wale ko pata ho ki kis cheez ki baat ho rahi hai, second mention par, unique cheezon aur Superlatives ke liye.",
        keyPoints = listOf(
            "Shared Context: Both you and the listener know the item (e.g. 'the kitchen', 'the teacher')",
            "Second Mention: 'I saw a dog. The dog was hungry.' (Now specific!)",
            "Unique in Nature: the sun, the moon, the earth, the sky, the internet",
            "Superlatives: the best, the tallest, the most important"
        ),
        dailyLine = "Close the door, please.",
        dailyLineHindi = "Kripya darwaza band kar dijiye.",
        dailyLineContext = "Daily Speaking Line: The room has a specific door that both people can see.",
        examples = listOf(
            ArticleRuleExample(
                english = "Could you please turn off the light?",
                hindi = "Kya aap kripya light band kar sakte hain?",
                highlight = "the light",
                note = "Specific light in this room"
            ),
            ArticleRuleExample(
                english = "I met a man. The man was a famous singer.",
                hindi = "Main ek aadmi se mila. Woh aadmi ek famous singer tha.",
                highlight = "The man",
                note = "Second mention becomes specific"
            ),
            ArticleRuleExample(
                english = "The sun rises in the east.",
                hindi = "Suraj poorav mein ugta hai.",
                highlight = "The sun / the east",
                note = "Unique object in nature"
            ),
            ArticleRuleExample(
                english = "This is the best restaurant in town.",
                hindi = "Yeh shehar ka sabse behtareen restaurant hai.",
                highlight = "the best",
                note = "Superlative degree always takes 'the'"
            )
        ),
        badgeColor = Color(0xFF2563EB),
        badgeBg = Color(0xFFEFF6FF),
        icon = Icons.Default.Star
    )

    // Section 3: NO ARTICLE (Zero Article) data
    val section3NoArticle = ArticleSectionItem(
        id = "sec_no_article",
        titleEn = "Section 3: Zero Article (No Article)",
        titleHi = "Khand 3: Article kab nahi lagana (No Article)",
        articleWord = "NO ARTICLE (Ø)",
        meaningEn = "Speaking generally about plural items, uncountables, meals, sports, or proper names.",
        meaningHi = "General taur par plural, uncountable cheezon, meals, sports ya names ke liye.",
        whenToUseEn = "Leave out articles when generalizing about categories, regular daily meals, sports/hobbies, and people's names.",
        whenToUseHi = "Jab general category ki baat ho, daily meals, sports aur names ke sath koi Article na lagayein.",
        keyPoints = listOf(
            "General Plurals: 'Dogs are friendly.' (All dogs in general - NOT 'The dogs')",
            "General Uncountables: 'Water is life.' / 'I love music.' (NOT 'The water')",
            "Daily Meals: 'I had breakfast.' / 'Let's meet for dinner.' (NOT 'the breakfast')",
            "Sports & Games: 'I play cricket.' / 'She likes chess.' (NOT 'the cricket')",
            "Proper Names, Cities & Languages: 'Rahul lives in Mumbai and speaks English.'"
        ),
        dailyLine = "Dogs are friendly animals.",
        dailyLineHindi = "Kutte friendly jaanwar hote hain.",
        dailyLineContext = "Daily Speaking Line: General statement about all dogs in the world, so no article is used.",
        examples = listOf(
            ArticleRuleExample(
                english = "I had breakfast at 8:30 AM.",
                hindi = "Maine subah 8:30 baje breakfast kiya.",
                highlight = "had breakfast",
                note = "Daily meal routine -> No article"
            ),
            ArticleRuleExample(
                english = "Milk is good for children's bones.",
                hindi = "Doodh bachhon ki haddiyon ke liye achha hota hai.",
                highlight = "Milk is good",
                note = "Uncountable noun in general"
            ),
            ArticleRuleExample(
                english = "We play badminton every Sunday morning.",
                hindi = "Hum har Sunday subah badminton khelte hain.",
                highlight = "play badminton",
                note = "Sports and games take zero article"
            ),
            ArticleRuleExample(
                english = "Priya is studying Spanish in Madrid.",
                hindi = "Priya Madrid mein Spanish padh rahi hai.",
                highlight = "Spanish / Madrid",
                note = "Languages and cities take no article"
            )
        ),
        badgeColor = Color(0xFF7C3AED),
        badgeBg = Color(0xFFF5F3FF),
        icon = Icons.Default.Block
    )

    // Section 4: Practical Comparisons
    val comparisonsList = listOf(
        ArticleComparison(
            id = "comp_phone",
            topicTitle = "General Need vs. Specific Device",
            optionA = "\"I need a phone.\"",
            optionAMeaning = "Any phone will do. I just need to make an emergency call.",
            optionAHindi = "Mujhe (koi bhi) phone chahiye call karne ke liye.",
            optionB = "\"I need the phone.\"",
            optionBMeaning = "The specific phone (e.g., my phone or the one we just talked about).",
            optionBHindi = "Mujhe woh khaas phone chahiye.",
            keyTakeaway = "'A' asks for any available item; 'THE' points to one known object."
        ),
        ArticleComparison(
            id = "comp_coffee",
            topicTitle = "General Drink vs. Specific Cup",
            optionA = "\"I ordered a coffee.\"",
            optionAMeaning = "One cup of coffee at a cafe (first mention / single order).",
            optionAHindi = "Maine ek coffee order ki.",
            optionB = "\"The coffee was too hot.\"",
            optionBMeaning = "The specific cup of coffee I just received and tasted.",
            optionBHindi = "Woh coffee bohot garam thi.",
            keyTakeaway = "First mention uses 'A'; once both know the coffee, switch to 'THE'."
        ),
        ArticleComparison(
            id = "comp_dogs",
            topicTitle = "All Dogs (General) vs. Specific Dogs",
            optionA = "\"Dogs are loyal.\"",
            optionAMeaning = "All dogs in the world (General category / Zero article).",
            optionAHindi = "Kutte loyal/wafaadar hote hain (poori prajati).",
            optionB = "\"The dogs in my street are barking.\"",
            optionBMeaning = "Only the specific dogs living on my street right now.",
            optionBHindi = "Meri gali ke (woh khaas) kutte bhaunk rahe hain.",
            keyTakeaway = "Never say 'The dogs' when making a general statement about all dogs."
        ),
        ArticleComparison(
            id = "comp_water",
            topicTitle = "General Thirst vs. Specific Container",
            optionA = "\"I need water.\"",
            optionAMeaning = "I am thirsty (uncountable general liquid, no article).",
            optionAHindi = "Mujhe paani chahiye (pyaas lagi hai).",
            optionB = "\"Please pass the water.\"",
            optionBMeaning = "The specific jug or bottle of water sitting on our dinner table.",
            optionBHindi = "Kripya woh (samne rakha) paani ka jug pass kijiye.",
            keyTakeaway = "Zero article for general thirst; 'THE' for the specific bottle nearby."
        ),
        ArticleComparison(
            id = "comp_school",
            topicTitle = "Purpose (Student) vs. Physical Location (Visitor)",
            optionA = "\"He goes to school.\"",
            optionAMeaning = "He is a student attending classes (primary purpose = No article).",
            optionAHindi = "Woh school jaata hai (padhai karne ke liye).",
            optionB = "\"His mother went to the school.\"",
            optionBMeaning = "She went to the school building as a visitor/parent for a meeting.",
            optionBHindi = "Uski maa school (building) gayi.",
            keyTakeaway = "Places (school, hospital, prison, bed) take zero article for their main purpose."
        )
    )

    // Section 5: Common Mistakes
    val commonMistakesList = listOf(
        ArticleMistake(
            id = "mistake_honest",
            wrong = "He is a honest man.",
            correct = "He is an honest man.",
            explanationEn = "'Honest' starts with a silent 'H'. The first sound you hear is 'o' (vowel sound), so use 'AN'.",
            explanationHi = "'Honest' mein 'H' silent hota hai, sound 'o' (vowel) se shuru hota hai, isliye 'AN' lagega.",
            tip = "Rule: Always match the article to the pronunciation, never the spelling letter."
        ),
        ArticleMistake(
            id = "mistake_university",
            wrong = "She studies in an university.",
            correct = "She studies in a university.",
            explanationEn = "'University' starts with the 'yu' consonant sound (like 'you'), not a vowel sound.",
            explanationHi = "'University' ka pronunciation 'yu' (consonant 'y') se shuru hota hai, isliye 'A' lagega.",
            tip = "European, unique, unicorn, uniform all take 'A' because of the 'yu' sound."
        ),
        ArticleMistake(
            id = "mistake_job_profession",
            wrong = "My father is engineer.",
            correct = "My father is an engineer.",
            explanationEn = "In English, singular professions and jobs MUST always have 'a' or 'an' before them.",
            explanationHi = "English mein kisi ka profession ya post batate samay 'a' ya 'an' lagana zaroori hai.",
            tip = "\"I am a student\", \"She is a doctor\", \"He is an architect\"."
        ),
        ArticleMistake(
            id = "mistake_general_plural",
            wrong = "I love the cats.",
            correct = "I love cats.",
            explanationEn = "When you like animals or things in general, use plural with NO article. 'The cats' means specific cats.",
            explanationHi = "General taur par billi pasand hain toh 'cats' bolein. 'The cats' ka matlab kuch specific billiyan hoga.",
            tip = "General categories (Dogs, apples, cars) take zero article."
        ),
        ArticleMistake(
            id = "mistake_meals",
            wrong = "I had the lunch at 2 PM.",
            correct = "I had lunch at 2 PM.",
            explanationEn = "Regular daily meals (breakfast, lunch, dinner) take no article unless describing a special party.",
            explanationHi = "Daily meals (breakfast, lunch, dinner) se pehle 'the' nahi lagta.",
            tip = "Say: \"Let's have lunch\", \"Dinner is ready\"."
        ),
        ArticleMistake(
            id = "mistake_sports",
            wrong = "We play the cricket every evening.",
            correct = "We play cricket every evening.",
            explanationEn = "Names of sports, games, and activities take no article (football, cricket, chess, tennis).",
            explanationHi = "Sports aur games ke naam se pehle 'the' nahi lagaya jaata.",
            tip = "Say: \"I play football\", \"She loves tennis\"."
        ),
        ArticleMistake(
            id = "mistake_uncountable_a",
            wrong = "Please give me a water.",
            correct = "Please give me some water / a glass of water.",
            explanationEn = "Uncountable liquids (water, tea, coffee) cannot take 'a/an' directly. Use 'some' or add a container unit.",
            explanationHi = "Paani ko count nahi kiya ja sakta, isliye seedhe 'a water' nahi bolte; 'some water' ya 'a glass of water' bolein.",
            tip = "Uncountable items require quantifier units like 'a cup of', 'a bottle of', 'a piece of'."
        ),
        ArticleMistake(
            id = "mistake_countries",
            wrong = "He lives in the India.",
            correct = "He lives in India.",
            explanationEn = "Individual country and city names take no article, unless they are plural or have 'Kingdom/States/Republic'.",
            explanationHi = "Countries aur cities ke naam se pehle 'the' nahi lagta (Exceptions: the USA, the UK, the Netherlands).",
            tip = "India, Canada, Japan, Delhi, Paris take NO article."
        )
    )

    val quickRevisionSummary = listOf(
        Triple("A", "Singular + Consonant Sound (a car, a boy, a university)", "Any non-specific singular item"),
        Triple("AN", "Singular + Vowel Sound (an apple, an hour, an MBA)", "Any non-specific singular with vowel sound"),
        Triple("THE", "Specific / Known to listener (the door, the sun, the best)", "The exact one or unique in nature"),
        Triple("ZERO (Ø)", "General Plurals / Meals / Sports / Names (Dogs, lunch, cricket)", "General statements and proper categories")
    )
}
