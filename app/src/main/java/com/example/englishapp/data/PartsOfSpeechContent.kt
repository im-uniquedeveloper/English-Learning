package com.example.englishapp.data

enum class PartOfSpeechType(
    val title: String,
    val hindiTitle: String,
    val shortLabel: String
) {
    NOUN("Noun", "sanjnya (Naming word)", "Noun"),
    PRONOUN("Pronoun", "sarvnam (Replaces noun)", "Pronoun"),
    VERB("Verb", "kriya (Action / State)", "Verb"),
    ADJECTIVE("Adjective", "visheshan (Describing word)", "Adjective"),
    ADVERB("Adverb", "kriya visheshan (Modifies verb/adj)", "Adverb"),
    PREPOSITION("Preposition", "sanbandhbodhak (Position/Time)", "Preposition"),
    CONJUNCTION("Conjunction", "smuchchaybodhak (Joining word)", "Conjunction"),
    INTERJECTION("Interjection", "vismyadibodhak (Emotion word)", "Interjection")
}

// -----------------------------------------------------------------
// PART A MODELS: 8 Parts as clickable cards with definition + 2 short example sentences
// -----------------------------------------------------------------
data class PosSentencePair(
    val sentence: String,
    val keyWord: String,
    val translation: String
)

data class PosPartACardData(
    val type: PartOfSpeechType,
    val shortDefinitionEn: String,
    val shortDefinitionHinglish: String,
    val example1: PosSentencePair,
    val example2: PosSentencePair
)

// -----------------------------------------------------------------
// PART B MODELS: Common Words and Meanings (English + Hindi/Hinglish)
// -----------------------------------------------------------------
data class PosWordMeaning(
    val word: String,
    val hindiMeaning: String,
    val hinglishMeaning: String,
    val subCategory: String? = null // For Nouns: "Person", "Place", "Thing", "Idea"
)

// -----------------------------------------------------------------
// PART C MODELS: Sentence Examples (Exactly 10 per part = 80 total)
// -----------------------------------------------------------------
data class PosSentenceExample(
    val id: Int,
    val type: PartOfSpeechType,
    val sentence: String,
    val targetWord: String,
    val targetRole: String,
    val translation: String,
    val difficulty: String = "Easy" // "Easy", "Medium", "Slightly Hard"
)

// -----------------------------------------------------------------
// PART D MODELS: Practice Questions (Mixed Types, 10 per session)
// -----------------------------------------------------------------
enum class PosQuizType {
    IDENTIFY_UNDERLINED,
    CLASSIFY_SENTENCE_WORDS
}

data class PosWordSlot(
    val word: String,
    val correctType: PartOfSpeechType,
    val roleHint: String = ""
)

sealed class PosQuizQuestion(
    open val id: Int,
    open val quizType: PosQuizType,
    open val explanationEn: String,
    open val explanationHinglish: String,
    open val translation: String
)

data class PosPhase1Question(
    override val id: Int,
    val sentence: String,
    val targetWord: String,
    val correctType: PartOfSpeechType,
    override val explanationEn: String,
    override val explanationHinglish: String,
    override val translation: String
) : PosQuizQuestion(id, PosQuizType.IDENTIFY_UNDERLINED, explanationEn, explanationHinglish, translation)

data class PosPhase2Question(
    override val id: Int,
    val fullSentence: String,
    val slots: List<PosWordSlot>,
    override val explanationEn: String,
    override val explanationHinglish: String,
    override val translation: String
) : PosQuizQuestion(id, PosQuizType.CLASSIFY_SENTENCE_WORDS, explanationEn, explanationHinglish, translation)

data class PosQuestionResult(
    val questionId: Int,
    val sentenceDisplay: String,
    val userAnswerSummary: String,
    val correctAnswerSummary: String,
    val isCorrect: Boolean,
    val explanation: String
)

// -----------------------------------------------------------------
// REPOSITORY
// -----------------------------------------------------------------
object PartsOfSpeechRepository {

    val posDefinitionEn =
        "Parts of speech are the fundamental building blocks of English sentences. Every word plays a specific grammatical role."

    val posDefinitionHinglish =
        "Parts of speech English bhasha ke mukhya building blocks hote hain. Har shabd sentence me ek nishchit role play karta hai."

    // =================================================================
    // PART A: 8 Parts of Speech Cards (Definition + 2 Example Sentences)
    // NO long word lists here!
    // =================================================================
    val partACards: List<PosPartACardData> = listOf(
        PosPartACardData(
            type = PartOfSpeechType.NOUN,
            shortDefinitionEn = "A noun is a word that names a person, a place, a thing, or an idea.",
            shortDefinitionHinglish = "Noun (sanjnya) kisi vyakti (person), jagah (place), cheez (thing), ya vichar/bhav (idea) ke naam ko kehte hain.",
            example1 = PosSentencePair(
                sentence = "The cat is sleeping on the mat.",
                keyWord = "cat, mat",
                translation = "Billi chatai par so rahi hai."
            ),
            example2 = PosSentencePair(
                sentence = "Rahul loves to read books.",
                keyWord = "Rahul, books",
                translation = "Rahul ko kitabein padhna pasand hai."
            )
        ),
        PosPartACardData(
            type = PartOfSpeechType.PRONOUN,
            shortDefinitionEn = "A pronoun replaces a noun so we do not have to repeat the same name repeatedly.",
            shortDefinitionHinglish = "Pronoun (sarvnam) noun ki jagah use hota hai taaki naam baar-baar repeat na karna pade.",
            example1 = PosSentencePair(
                sentence = "He helped me when I was in trouble.",
                keyWord = "He, me, I",
                translation = "Usne meri madad ki jab main pareshani me tha."
            ),
            example2 = PosSentencePair(
                sentence = "She gave them books, and they thanked her.",
                keyWord = "She, them, they, her",
                translation = "Usne unhe kitabein di, aur unhone use dhanyawad diya."
            )
        ),
        PosPartACardData(
            type = PartOfSpeechType.VERB,
            shortDefinitionEn = "A verb is an action word that tells what someone or something does, feels, or experiences.",
            shortDefinitionHinglish = "Verb (kriya) kisi kaam (action), ghatna, ya sthiti ko darshata hai.",
            example1 = PosSentencePair(
                sentence = "Children play and laugh in the park.",
                keyWord = "play, laugh",
                translation = "Bachhe park me khelte aur hanste hain."
            ),
            example2 = PosSentencePair(
                sentence = "She reads books and writes stories.",
                keyWord = "reads, writes",
                translation = "Wah kitabein padhti hai aur kahaniyan likhti hai."
            )
        ),
        PosPartACardData(
            type = PartOfSpeechType.ADJECTIVE,
            shortDefinitionEn = "An adjective describes, identifies, or quantifies a noun or pronoun.",
            shortDefinitionHinglish = "Adjective (visheshan) kisi noun ya pronoun ki khasiyat, rang, aakar, ya gun batata hai.",
            example1 = PosSentencePair(
                sentence = "Ankit bought a bright yellow shirt.",
                keyWord = "bright, yellow",
                translation = "Ankit ne chamkili peeli shirt khareedi."
            ),
            example2 = PosSentencePair(
                sentence = "The tall man lives in a big house.",
                keyWord = "tall, big",
                translation = "Lamba aadmi ek bade ghar me rehta hai."
            )
        ),
        PosPartACardData(
            type = PartOfSpeechType.ADVERB,
            shortDefinitionEn = "An adverb modifies a verb, adjective, or another adverb (answers how, when, where, or how often).",
            shortDefinitionHinglish = "Adverb (kriya visheshan) batata hai ki koi kaam kaise (how), kab (when), ya kahan (where) hua.",
            example1 = PosSentencePair(
                sentence = "The leopard ran very quickly into the woods.",
                keyWord = "very, quickly",
                translation = "Tendua bohot tezi se jangal me daud gaya."
            ),
            example2 = PosSentencePair(
                sentence = "Priya always speaks politely.",
                keyWord = "always, politely",
                translation = "Priya hamesha vinamrata se bolti hai."
            )
        ),
        PosPartACardData(
            type = PartOfSpeechType.PREPOSITION,
            shortDefinitionEn = "A preposition shows the position, location, direction, or time connection of a noun.",
            shortDefinitionHinglish = "Preposition sthan (place), samay (time), ya disha (direction) ka sambandh jodta hai.",
            example1 = PosSentencePair(
                sentence = "The keys are on the desk near the door.",
                keyWord = "on, near",
                translation = "Chabiyan darwaze ke paas desk par hain."
            ),
            example2 = PosSentencePair(
                sentence = "The rabbit rested under the tree behind the fence.",
                keyWord = "under, behind",
                translation = "Khargosh baadh ke pichhe ped ke neeche baitha."
            )
        ),
        PosPartACardData(
            type = PartOfSpeechType.CONJUNCTION,
            shortDefinitionEn = "A conjunction connects words, phrases, or sentences together seamlessly.",
            shortDefinitionHinglish = "Conjunction (smuchchaybodhak) do shabdon, phrases ya sentences ko aapas me jodta hai.",
            example1 = PosSentencePair(
                sentence = "Ravi likes tea and coffee, but his sister prefers milk.",
                keyWord = "and, but",
                translation = "Ravi ko chai aur coffee pasand hai, lekin uski behen ko doodh pasand hai."
            ),
            example2 = PosSentencePair(
                sentence = "He ran fast because he was late, so he caught the train.",
                keyWord = "because, so",
                translation = "Wah tez dauda kyonki use deri ho rahi thi, isliye usne train pakad li."
            )
        ),
        PosPartACardData(
            type = PartOfSpeechType.INTERJECTION,
            shortDefinitionEn = "An interjection expresses sudden strong feelings, shock, excitement, or emotion.",
            shortDefinitionHinglish = "Interjection (vismyadibodhak) achanak nikli dil ki bhavnaon (khushi, dukh, hairani) ko darshata hai.",
            example1 = PosSentencePair(
                sentence = "Hurrah! Our school won the championship!",
                keyWord = "Hurrah",
                translation = "Hurrah! Hamari school team championship jeet gayi!"
            ),
            example2 = PosSentencePair(
                sentence = "Ouch! The sharp needle pricked my finger!",
                keyWord = "Ouch",
                translation = "Ouch! Tez suee meri ungli me chubh gayi!"
            )
        )
    )

    // =================================================================
    // PART B: Common Words and Meanings
    // Nouns split into Person, Place, Thing, Idea (5 words each = 20)
    // Pronouns ~20, Verbs 15-20, Adjectives ~15, Adverbs 10-15,
    // Prepositions 15-20, Conjunctions 10-15, Interjections ~10
    // =================================================================
    val partBWordsByPos: Map<PartOfSpeechType, List<PosWordMeaning>> = mapOf(
        // NOUNS: 5 Person, 5 Place, 5 Thing, 5 Idea = 20 words
        PartOfSpeechType.NOUN to listOf(
            // Person (5)
            PosWordMeaning("Teacher", "shikshak", "Padhane wala vyakti", "Person"),
            PosWordMeaning("Doctor", "chikitsak", "Ilaaj karne wala", "Person"),
            PosWordMeaning("Student", "vidyarthee / chhatr", "Padhne wala shishya", "Person"),
            PosWordMeaning("Mother", "maa / mata", "Mataji", "Person"),
            PosWordMeaning("Friend", "mitra / dost", "Saathi / Dost", "Person"),
            // Place (5)
            PosWordMeaning("School", "vidyalay", "Padhai ka sthan", "Place"),
            PosWordMeaning("Hospital", "aspatal", "Ilaaj ka sthan", "Place"),
            PosWordMeaning("City", "shahar", "Bada nagar", "Place"),
            PosWordMeaning("Park", "bgeecha / park", "Ghoomne ki khuli jagah", "Place"),
            PosWordMeaning("Market", "bazar", "Kharidari ka sthan", "Place"),
            // Thing (5)
            PosWordMeaning("Book", "kitab / pustak", "Padhne ki pustak", "Thing"),
            PosWordMeaning("Pen", "pen", "Likhne ka saadhan", "Thing"),
            PosWordMeaning("Table", "table", "Furniture / Table", "Thing"),
            PosWordMeaning("Phone", "phone / mobile", "Baat karne ka yantra", "Thing"),
            PosWordMeaning("Water", "paani / jal", "Peene ka paani", "Thing"),
            // Idea (5)
            PosWordMeaning("Freedom", "aazadee / svatantrta", "Mukti / Azaadi", "Idea"),
            PosWordMeaning("Happiness", "khushee / prasannta", "Aanand / Khushi", "Idea"),
            PosWordMeaning("Peace", "shanti / sukoon", "Shant vatavaran", "Idea"),
            PosWordMeaning("Courage", "sahas / himmat", "Darr na hona / Himmat", "Idea"),
            PosWordMeaning("Love", "prem / pyar", "Sneh / Pyar", "Idea")
        ),

        // PRONOUNS: 20 most common pronouns
        PartOfSpeechType.PRONOUN to listOf(
            PosWordMeaning("I", "Main", "Khud ke liye bolte samay"),
            PosWordMeaning("You", "Tum / Aap", "Samne wale vyakti ke liye"),
            PosWordMeaning("He", "Woh (purush)", "Ek purush / ladke ke liye"),
            PosWordMeaning("She", "Woh (stree)", "Ek stri / ladki ke liye"),
            PosWordMeaning("It", "Yeh / Woh", "Nirjiv vastu ya janwar ke liye"),
            PosWordMeaning("We", "Hum / Hum log", "Speaker aur unke sathi"),
            PosWordMeaning("They", "Ve / Woh log", "Anek logon ke liye"),
            PosWordMeaning("Me", "Mujhe / Mujhko", "Object roop me khud ke liye"),
            PosWordMeaning("Him", "Use (purush ko)", "Object roop me purush ke liye"),
            PosWordMeaning("Her", "Use (stree ko)", "Object roop me stri ke liye"),
            PosWordMeaning("Us", "Humein / hamko", "Object roop me hum logon ke liye"),
            PosWordMeaning("Them", "Unhein / Unko", "Object roop me dusre logon ke liye"),
            PosWordMeaning("My", "Mera / Meri", "Apni cheez darshate samay"),
            PosWordMeaning("Your", "Tumhara / Aapka", "Samne wale ki cheez"),
            PosWordMeaning("His", "Uska / Uske", "Purush ka adhikar"),
            PosWordMeaning("These", "Yeh / Yeh Sab", "Paas ki anek cheezon ke liye"),
            PosWordMeaning("Our", "Hamara / Hamari", "Hum sabhi ka"),
            PosWordMeaning("Their", "Unka / Unki", "Un logon ka"),
            PosWordMeaning("This", "Yeh", "Paas ki kisi ek cheez ke liye"),
            PosWordMeaning("That", "Woh", "Door ki kisi ek cheez ke liye")
        ),

        // VERBS: 18 common verbs
        PartOfSpeechType.VERB to listOf(
            PosWordMeaning("Run", "daudna", "Tez daudne ka kaam"),
            PosWordMeaning("Eat", "khana", "Bhojan karne ka kaam"),
            PosWordMeaning("Sleep", "sona", "Nind lene ka kaam"),
            PosWordMeaning("Read", "padhna", "Kitab ya text padhna"),
            PosWordMeaning("Write", "likhna", "Shabd kagaz par likhna"),
            PosWordMeaning("Speak", "bolna", "Baatcheet karna ya bolna"),
            PosWordMeaning("Play", "khelna", "Khel-kood me hissa lena"),
            PosWordMeaning("Think", "sochna", "Dimag me vichar karna"),
            PosWordMeaning("Walk", "chalna", "Paidal aage badhna"),
            PosWordMeaning("Help", "madad karna", "Kisi ki sahayata karna"),
            PosWordMeaning("Learn", "seekhna", "Naya gyan prapt karna"),
            PosWordMeaning("Buy", "khreedna", "Paisa dekar cheez lena"),
            PosWordMeaning("Go", "jaana", "Ek jagah se dusri jagah jana"),
            PosWordMeaning("Come", "aana", "Paas aana ya pahunchna"),
            PosWordMeaning("Watch", "dekhna", "Dhyan lagakar dekhna"),
            PosWordMeaning("Listen", "sunna", "Kaan dekar sunna"),
            PosWordMeaning("Make", "bnana", "Kisi cheez ka nirman karna"),
            PosWordMeaning("Give", "dena", "Kisi ko koi cheez saumpna")
        ),

        // ADJECTIVES: 15 common adjectives
        PartOfSpeechType.ADJECTIVE to listOf(
            PosWordMeaning("Big", "bada", "Aakar ya size me vishal"),
            PosWordMeaning("Small", "chhota", "Aakar me kam / chhota"),
            PosWordMeaning("Happy", "khush", "Prasanna aur santusht"),
            PosWordMeaning("Beautiful", "sundar", "Dekhne me manmohak"),
            PosWordMeaning("Fast", "tez", "Uchhi gati wala"),
            PosWordMeaning("Brave", "bhadur", "Himmatwar aur sahasik"),
            PosWordMeaning("Cold", "thanda", "Kam taapman wala"),
            PosWordMeaning("Hot", "garm", "Tez taapman wala"),
            PosWordMeaning("Kind", "dyalu", "Narm dil aur kripalu"),
            PosWordMeaning("Sweet", "meetha", "Madhur swad wala"),
            PosWordMeaning("Smart", "hoshiyar", "Chalaak aur buddhiman"),
            PosWordMeaning("Clean", "saaf", "Swachh aur nirmal"),
            PosWordMeaning("Strong", "majboot / balvan", "Takatwar aur balshali"),
            PosWordMeaning("Honest", "eemandar", "Sachha aur nishkapati"),
            PosWordMeaning("Simple", "saral / aasan", "Bina kisi uljhan ke")
        ),

        // ADVERBS: 12 common adverbs
        PartOfSpeechType.ADVERB to listOf(
            PosWordMeaning("Quickly", "tezee se", "Jaldi se / bina deri ke"),
            PosWordMeaning("Slowly", "dheere-dheere", "Mand gati se / aaram se"),
            PosWordMeaning("Carefully", "savdhanee se", "Dhyanpurvak bina chook ke"),
            PosWordMeaning("Loudly", "zor se", "Unchi aur spasht aawaz me"),
            PosWordMeaning("Always", "hamesha", "Sadaiv / har baar"),
            PosWordMeaning("Never", "kabhi nahi", "Kisi bhi samay nahi"),
            PosWordMeaning("Often", "aksar", "Baar-baar ya prayah"),
            PosWordMeaning("Today", "aaj", "Is vartaman din"),
            PosWordMeaning("Yesterday", "kal (beeta huaa)", "Pichhle din"),
            PosWordMeaning("Tomorrow", "kal (aane vala)", "Aane wale din"),
            PosWordMeaning("Here", "yahan", "Is vartaman sthan par"),
            PosWordMeaning("Very", "bohot", "Atyadhik matra ya star par")
        ),

        // PREPOSITIONS: 16 common prepositions
        PartOfSpeechType.PREPOSITION to listOf(
            PosWordMeaning("In", "mein / andar", "Kisi boundary ke andar"),
            PosWordMeaning("On", "par / upar", "Satah (surface) ke upar"),
            PosWordMeaning("At", "par", "Nishchit sthan ya samay par"),
            PosWordMeaning("Under", "neeche", "Kisi cheez ke tale"),
            PosWordMeaning("Behind", "peeche", "Kisi ke pichhli disha me"),
            PosWordMeaning("Between", "beech mein", "Do vastuon ya vyaktiyon ke madhya"),
            PosWordMeaning("Over", "upar se", "Bina chhue upar se nikalna"),
            PosWordMeaning("Into", "andar ki oor", "Gati ke sath andar pravesh"),
            PosWordMeaning("Through", "ke aar-par", "Ek sire se dusre sire tak"),
            PosWordMeaning("With", "saath mein", "Kisi ke sang ya sath"),
            PosWordMeaning("From", "se", "Kisi srot ya shuruati sthan se"),
            PosWordMeaning("Before", "pehle", "Kisi samay ya sthiti se purva"),
            PosWordMeaning("After", "baad mein", "Kisi samay ya ghatna ke pashchat"),
            PosWordMeaning("Near", "paas", "Samip ya nazdeek"),
            PosWordMeaning("Above", "upar", "Uchhe star par sthit"),
            PosWordMeaning("About", "ke baare mein", "Kisi vishay se sambandhit")
        ),

        // CONJUNCTIONS: 12 common conjunctions
        PartOfSpeechType.CONJUNCTION to listOf(
            PosWordMeaning("And", "aur / tatha", "Do cheezon ko jodna"),
            PosWordMeaning("But", "lekin / parantu", "Virodh ya contrast jatana"),
            PosWordMeaning("Or", "ya / athwa", "Vikalp (choice) darshana"),
            PosWordMeaning("So", "isliye", "Nateeja ya result batana"),
            PosWordMeaning("Because", "kyunki", "Karan (reason) batana"),
            PosWordMeaning("Although", "halanki / yadyapi", "Bavajood jatane ke liye"),
            PosWordMeaning("If", "agar / yadi", "Shart (condition) rakhna"),
            PosWordMeaning("While", "jab / us dauran", "Ek hi samay do ghatnayein"),
            PosWordMeaning("Since", "chunki / us samay se", "Karan ya shuruati samay"),
            PosWordMeaning("Unless", "jab tak ki nahi", "Bina is shart ke poore hue"),
            PosWordMeaning("Yet", "phir bhi / tab bhi", "Bavajood is baat ke"),
            PosWordMeaning("As", "jaise ki / jaisa", "Udaharan ya karan ke roop me")
        ),

        // INTERJECTIONS: 10 common interjections
        PartOfSpeechType.INTERJECTION to listOf(
            PosWordMeaning("Wow", "vah!", "Aashcharya aur tareef jatana"),
            PosWordMeaning("Ouch", "aauch!", "Achanak sharirik dard vyakt karna"),
            PosWordMeaning("Hurrah", "hurre!", "Jeet aur harsh ka ullas jatana"),
            PosWordMeaning("Oh", "oh!", "Hairani ya afsos jatana"),
            PosWordMeaning("Alas", "hay!", "Dukh aur shok prakat karna"),
            PosWordMeaning("Hey", "are / suno!", "Dhyan aakarshit karna"),
            PosWordMeaning("Oops", "uf!", "Chhoti galti hone par jatana"),
            PosWordMeaning("Bravo", "shabash!", "Kamaal ke pradarshan par taareef"),
            PosWordMeaning("Yay", "yey!", "Khushi aur jashn ka anubhav"),
            PosWordMeaning("Shh", "shant!", "Chup rehne ka aagrah")
        )
    )

    // =================================================================
    // PART C: Sentence Examples (Exactly 10 per Part of Speech = 80 Total)
    // Graded: Easy -> Medium -> Slightly Hard
    // Key word underlined, short Hinglish meaning below
    // =================================================================
    val sentenceExamples: List<PosSentenceExample> = listOf(
        // --- NOUN (10 Sentences) ---
        PosSentenceExample(
            id = 1,
            type = PartOfSpeechType.NOUN,
            sentence = "The fluffy cat drank all the fresh milk.",
            targetWord = "cat, milk",
            targetRole = "Nouns (Animal & Substance)",
            translation = "Ruyidaar billi sara taaza doodh pee gayi.",
            difficulty = "Easy"
        ),
        PosSentenceExample(
            id = 2,
            type = PartOfSpeechType.NOUN,
            sentence = "My mother bakes delicious cookies every Sunday.",
            targetWord = "mother, cookies, Sunday",
            targetRole = "Nouns (Person, Thing & Day)",
            translation = "Meri maa har ravivar swadist cookies banati hain.",
            difficulty = "Easy"
        ),
        PosSentenceExample(
            id = 3,
            type = PartOfSpeechType.NOUN,
            sentence = "The children love running in the green park.",
            targetWord = "children, park",
            targetRole = "Nouns (People & Place)",
            translation = "Bachhon ko hare-bhare park me daudna pasand hai.",
            difficulty = "Easy"
        ),
        PosSentenceExample(
            id = 4,
            type = PartOfSpeechType.NOUN,
            sentence = "This book contains fascinating moral stories.",
            targetWord = "book, stories",
            targetRole = "Nouns (Object & Tales)",
            translation = "Is kitab me rochak naitik kahaniyan hain.",
            difficulty = "Easy"
        ),
        PosSentenceExample(
            id = 5,
            type = PartOfSpeechType.NOUN,
            sentence = "A skilled doctor treated the patient with great care.",
            targetWord = "doctor, patient, care",
            targetRole = "Nouns (People & Quality)",
            translation = "Ek kushal doctor ne mariz ka bohot dhyan se ilaaj kiya.",
            difficulty = "Medium"
        ),
        PosSentenceExample(
            id = 6,
            type = PartOfSpeechType.NOUN,
            sentence = "Clean drinking water is essential for good health.",
            targetWord = "water, health",
            targetRole = "Nouns (Substance & State)",
            translation = "Saaf peene ka paani acche swasthya ke liye zaroori hai.",
            difficulty = "Medium"
        ),
        PosSentenceExample(
            id = 7,
            type = PartOfSpeechType.NOUN,
            sentence = "Mumbai is a vibrant and bustling financial city.",
            targetWord = "Mumbai, city",
            targetRole = "Nouns (Proper & Common Place)",
            translation = "Mumbai ek tezi se badhta aur halchal bhara shahar hai.",
            difficulty = "Medium"
        ),
        PosSentenceExample(
            id = 8,
            type = PartOfSpeechType.NOUN,
            sentence = "True freedom brings great responsibility with it.",
            targetWord = "freedom, responsibility",
            targetRole = "Nouns (Abstract Concepts)",
            translation = "Sachi azaadi apne sath badi zimmedari lati hai.",
            difficulty = "Medium"
        ),
        PosSentenceExample(
            id = 9,
            type = PartOfSpeechType.NOUN,
            sentence = "The soldier received a medal for his incredible courage.",
            targetWord = "soldier, medal, courage",
            targetRole = "Nouns (Person, Object & Idea)",
            translation = "Sainik ko uske adbhut sahas ke liye medal mila.",
            difficulty = "Slightly Hard"
        ),
        PosSentenceExample(
            id = 10,
            type = PartOfSpeechType.NOUN,
            sentence = "Inner happiness comes from helping people in need.",
            targetWord = "happiness, people, need",
            targetRole = "Nouns (Idea, Persons & State)",
            translation = "Aantrik khushi zarooratmand logon ki madad karne se milti hai.",
            difficulty = "Slightly Hard"
        ),

        // --- PRONOUN (10 Sentences) ---
        PosSentenceExample(
            id = 11,
            type = PartOfSpeechType.PRONOUN,
            sentence = "He is my younger brother and he helps me.",
            targetWord = "He, my, he, me",
            targetRole = "Pronouns (Subject, Possessive & Object)",
            translation = "Wah mera chhota bhai hai aur wah meri madad karta hai.",
            difficulty = "Easy"
        ),
        PosSentenceExample(
            id = 12,
            type = PartOfSpeechType.PRONOUN,
            sentence = "She told us that she sings every morning.",
            targetWord = "She, us",
            targetRole = "Pronouns (Subject & Object)",
            translation = "Usne hume bataya ki wah har subah gaati hai.",
            difficulty = "Easy"
        ),
        PosSentenceExample(
            id = 13,
            type = PartOfSpeechType.PRONOUN,
            sentence = "They invited us to play with them in the field.",
            targetWord = "They, us, them",
            targetRole = "Pronouns (Subject & Object Plural)",
            translation = "Unhone hume maidan me unke sath khelne ke liye bulaya.",
            difficulty = "Easy"
        ),
        PosSentenceExample(
            id = 14,
            type = PartOfSpeechType.PRONOUN,
            sentence = "We completed our science homework together.",
            targetWord = "We, our",
            targetRole = "Pronouns (Subject & Possessive)",
            translation = "Humne apna science ka homework sath me poora kiya.",
            difficulty = "Easy"
        ),
        PosSentenceExample(
            id = 15,
            type = PartOfSpeechType.PRONOUN,
            sentence = "Give me the blue notebook from your bag.",
            targetWord = "me, your",
            targetRole = "Pronouns (Object & Possessive)",
            translation = "Mujhe apne bag se neeli notebook do.",
            difficulty = "Medium"
        ),
        PosSentenceExample(
            id = 16,
            type = PartOfSpeechType.PRONOUN,
            sentence = "The principal praised him for his honest behavior.",
            targetWord = "him, his",
            targetRole = "Pronouns (Object & Possessive)",
            translation = "Principal ne uske imandar vyavhar ke liye uski tareef ki.",
            difficulty = "Medium"
        ),
        PosSentenceExample(
            id = 17,
            type = PartOfSpeechType.PRONOUN,
            sentence = "The coach gave us advice, and we thanked him.",
            targetWord = "us, we, him",
            targetRole = "Pronouns (Object & Subject)",
            translation = "Coach ne hume salah di, aur humne unhe dhanyawad diya.",
            difficulty = "Medium"
        ),
        PosSentenceExample(
            id = 18,
            type = PartOfSpeechType.PRONOUN,
            sentence = "All of us invited them to join us at the feast.",
            targetWord = "us, them",
            targetRole = "Pronouns (Object Plural)",
            translation = "Hum sabhi ne unhe bhoj me shamil hone ke liye aamantrit kiya.",
            difficulty = "Medium"
        ),
        PosSentenceExample(
            id = 19,
            type = PartOfSpeechType.PRONOUN,
            sentence = "This is our favorite park, and that is our school.",
            targetWord = "This, our, that",
            targetRole = "Pronouns (Demonstrative & Possessive)",
            translation = "Yeh hamara pasandida park hai, aur wah hamara school hai.",
            difficulty = "Slightly Hard"
        ),
        PosSentenceExample(
            id = 20,
            type = PartOfSpeechType.PRONOUN,
            sentence = "Nobody told him that someone was waiting for him.",
            targetWord = "Nobody, him, someone",
            targetRole = "Pronouns (Indefinite & Object)",
            translation = "Kisi ne use nahi bataya ki koi uska intezar kar raha tha.",
            difficulty = "Slightly Hard"
        ),

        // --- VERB (10 Sentences) ---
        PosSentenceExample(
            id = 21,
            type = PartOfSpeechType.VERB,
            sentence = "Birds fly and chirp high in the morning sky.",
            targetWord = "fly, chirp",
            targetRole = "Action Verbs",
            translation = "Pakshi subah ke aasman me unche udte aur chahchahate hain.",
            difficulty = "Easy"
        ),
        PosSentenceExample(
            id = 22,
            type = PartOfSpeechType.VERB,
            sentence = "I wash the fresh fruits and eat them.",
            targetWord = "wash, eat",
            targetRole = "Action Verbs",
            translation = "Main taaza fal dhota hoon aur unhein khata hoon.",
            difficulty = "Easy"
        ),
        PosSentenceExample(
            id = 23,
            type = PartOfSpeechType.VERB,
            sentence = "Dogs bark and growl when a stranger approaches.",
            targetWord = "bark, growl, approaches",
            targetRole = "Action Verbs",
            translation = "Kutte bhaunkte aur gurrate hain jab koi anjaan aata hai.",
            difficulty = "Easy"
        ),
        PosSentenceExample(
            id = 24,
            type = PartOfSpeechType.VERB,
            sentence = "She exercises daily and sleeps peacefully at night.",
            targetWord = "exercises, sleeps",
            targetRole = "Action Verbs",
            translation = "Wah roz vyayam karti hai aur raat me shanti se soti hai.",
            difficulty = "Easy"
        ),
        PosSentenceExample(
            id = 25,
            type = PartOfSpeechType.VERB,
            sentence = "Amit reads poetry and writes poems in his diary.",
            targetWord = "reads, writes",
            targetRole = "Action Verbs",
            translation = "Amit kavita padhta hai aur apni diary me kavitayein likhta hai.",
            difficulty = "Medium"
        ),
        PosSentenceExample(
            id = 26,
            type = PartOfSpeechType.VERB,
            sentence = "We listen attentively and learn English grammar rules.",
            targetWord = "listen, learn",
            targetRole = "Action Verbs",
            translation = "Hum dhyan se sunte hain aur English grammar ke niyam seekhte hain.",
            difficulty = "Medium"
        ),
        PosSentenceExample(
            id = 27,
            type = PartOfSpeechType.VERB,
            sentence = "My parents bought a new television and watched the news.",
            targetWord = "bought, watched",
            targetRole = "Past Tense Action Verbs",
            translation = "Mere mata-pita ne naya television khareeda aur samachar dekhe.",
            difficulty = "Medium"
        ),
        PosSentenceExample(
            id = 28,
            type = PartOfSpeechType.VERB,
            sentence = "Volunteers help senior citizens and guide them.",
            targetWord = "help, guide",
            targetRole = "Action Verbs",
            translation = "Sevak buzurgon ki madad karte hain aur unka margdarshan karte hain.",
            difficulty = "Medium"
        ),
        PosSentenceExample(
            id = 29,
            type = PartOfSpeechType.VERB,
            sentence = "The chef prepared ingredients and cooked a delicious meal.",
            targetWord = "prepared, cooked",
            targetRole = "Past Tense Action Verbs",
            translation = "Bawarchi ne samagri taiyar ki aur lajawab bhojan pakaya.",
            difficulty = "Slightly Hard"
        ),
        PosSentenceExample(
            id = 30,
            type = PartOfSpeechType.VERB,
            sentence = "The professor explained the theory and answered questions.",
            targetWord = "explained, answered",
            targetRole = "Past Tense Action Verbs",
            translation = "Professor ne sidhant samjhaya aur sawalon ke uttar diye.",
            difficulty = "Slightly Hard"
        ),

        // --- ADJECTIVE (10 Sentences) ---
        PosSentenceExample(
            id = 31,
            type = PartOfSpeechType.ADJECTIVE,
            sentence = "The elephant is a huge wild animal.",
            targetWord = "huge, wild",
            targetRole = "Adjectives (Size & Nature)",
            translation = "Haathi ek vishalkay jangli janwar hai.",
            difficulty = "Easy"
        ),
        PosSentenceExample(
            id = 32,
            type = PartOfSpeechType.ADJECTIVE,
            sentence = "She wore a beautiful red silk dress.",
            targetWord = "beautiful, red, silk",
            targetRole = "Descriptive Adjectives",
            translation = "Usne ek sundar laal reshmi dress pehni thi.",
            difficulty = "Easy"
        ),
        PosSentenceExample(
            id = 33,
            type = PartOfSpeechType.ADJECTIVE,
            sentence = "Ice cream is always cold and sweet.",
            targetWord = "cold, sweet",
            targetRole = "Adjectives (Temperature & Taste)",
            translation = "Ice cream hamesha thandi aur meethi hoti hai.",
            difficulty = "Easy"
        ),
        PosSentenceExample(
            id = 34,
            type = PartOfSpeechType.ADJECTIVE,
            sentence = "The small puppy jumped into the brown cardboard box.",
            targetWord = "small, brown, cardboard",
            targetRole = "Adjectives (Size, Color & Material)",
            translation = "Chhota pilla bhure gatte ke dibbe me kood gaya.",
            difficulty = "Easy"
        ),
        PosSentenceExample(
            id = 35,
            type = PartOfSpeechType.ADJECTIVE,
            sentence = "An honest and kind man is respected everywhere.",
            targetWord = "honest, kind",
            targetRole = "Character Adjectives",
            translation = "Ek imandar aur dayalu vyakti ka har jagah aadar hota hai.",
            difficulty = "Medium"
        ),
        PosSentenceExample(
            id = 36,
            type = PartOfSpeechType.ADJECTIVE,
            sentence = "The cheetah is a fast and powerful land animal.",
            targetWord = "fast, powerful",
            targetRole = "Descriptive Adjectives",
            translation = "Cheetah ek tez aur shaktishali janwar hai.",
            difficulty = "Medium"
        ),
        PosSentenceExample(
            id = 37,
            type = PartOfSpeechType.ADJECTIVE,
            sentence = "Grandfather told us a funny and exciting story.",
            targetWord = "funny, exciting",
            targetRole = "Descriptive Adjectives",
            translation = "Dadaji ne hume ek mazedar aur romanchak kahani sunai.",
            difficulty = "Medium"
        ),
        PosSentenceExample(
            id = 38,
            type = PartOfSpeechType.ADJECTIVE,
            sentence = "We enjoyed drinking hot and spicy soup in winter.",
            targetWord = "hot, spicy",
            targetRole = "Descriptive Adjectives (Temperature & Taste)",
            translation = "Humne sardiyon me garam aur masaledar soup ka aanand liya.",
            difficulty = "Medium"
        ),
        PosSentenceExample(
            id = 39,
            type = PartOfSpeechType.ADJECTIVE,
            sentence = "The mountain climbers faced harsh and snowy weather.",
            targetWord = "harsh, snowy",
            targetRole = "Descriptive Adjectives",
            translation = "Pahad chadhne walon ko kathor aur barafili mausam ka samna karna pada.",
            difficulty = "Slightly Hard"
        ),
        PosSentenceExample(
            id = 40,
            type = PartOfSpeechType.ADJECTIVE,
            sentence = "A brilliant scientist discovered a clean and renewable energy source.",
            targetWord = "brilliant, clean, renewable",
            targetRole = "Descriptive Adjectives",
            translation = "Ek pratibhashali vaigyanik ne swachh aur navikarniya urja khoji.",
            difficulty = "Slightly Hard"
        ),

        // --- ADVERB (10 Sentences) ---
        PosSentenceExample(
            id = 41,
            type = PartOfSpeechType.ADVERB,
            sentence = "The rabbit ran quickly and quietly into the green field.",
            targetWord = "quickly, quietly",
            targetRole = "Adverbs of Manner",
            translation = "Khargosh tezi se aur shanti se hare khet me daud gaya.",
            difficulty = "Easy"
        ),
        PosSentenceExample(
            id = 42,
            type = PartOfSpeechType.ADVERB,
            sentence = "The old man walked very slowly with his wooden cane.",
            targetWord = "very, slowly",
            targetRole = "Adverb of Degree & Manner",
            translation = "Buzurg aadmi apni lakdi ki lathi se bohot dheere chale.",
            difficulty = "Easy"
        ),
        PosSentenceExample(
            id = 43,
            type = PartOfSpeechType.ADVERB,
            sentence = "Rohan always finishes his assigned tasks early.",
            targetWord = "always, early",
            targetRole = "Adverbs of Frequency & Time",
            translation = "Rohan hamesha apna diya hua kaam jaldi poora karta hai.",
            difficulty = "Easy"
        ),
        PosSentenceExample(
            id = 44,
            type = PartOfSpeechType.ADVERB,
            sentence = "The thunder rumbled loudly and suddenly during the storm.",
            targetWord = "loudly, suddenly",
            targetRole = "Adverbs of Manner",
            translation = "Toofan ke dauran bijli zor se aur achanak garji.",
            difficulty = "Easy"
        ),
        PosSentenceExample(
            id = 45,
            type = PartOfSpeechType.ADVERB,
            sentence = "Please write your exam answers neatly and clearly on paper.",
            targetWord = "neatly, clearly",
            targetRole = "Adverbs of Manner",
            translation = "Kripya apne pariksha ke uttar kagaz par saaf aur spasht likhein.",
            difficulty = "Medium"
        ),
        PosSentenceExample(
            id = 46,
            type = PartOfSpeechType.ADVERB,
            sentence = "The baby slept peacefully and soundly in the soft cradle.",
            targetWord = "peacefully, soundly",
            targetRole = "Adverbs of Manner",
            translation = "Bachha narm palne me shanti aur gahri neend me so gaya.",
            difficulty = "Medium"
        ),
        PosSentenceExample(
            id = 47,
            type = PartOfSpeechType.ADVERB,
            sentence = "We rarely go outside and seldom see shooting stars.",
            targetWord = "rarely, seldom",
            targetRole = "Adverbs of Frequency",
            translation = "Hum bahar bohot kam jaate hain aur shayad hi kabhi toot-te taare dekhte hain.",
            difficulty = "Medium"
        ),
        PosSentenceExample(
            id = 48,
            type = PartOfSpeechType.ADVERB,
            sentence = "You should always cross the busy highway carefully.",
            targetWord = "always, carefully",
            targetRole = "Adverbs of Frequency & Manner",
            translation = "Aapko vyast highway hamesha savdhani se paar karna chahiye.",
            difficulty = "Medium"
        ),
        PosSentenceExample(
            id = 49,
            type = PartOfSpeechType.ADVERB,
            sentence = "The dancer moved gracefully and effortlessly across the stage.",
            targetWord = "gracefully, effortlessly",
            targetRole = "Adverbs of Manner",
            translation = "Nartaki manch par bohot aakarshak aur aasaani se thirki.",
            difficulty = "Slightly Hard"
        ),
        PosSentenceExample(
            id = 50,
            type = PartOfSpeechType.ADVERB,
            sentence = "The scientist patiently and thoroughly observed the reaction.",
            targetWord = "patiently, thoroughly",
            targetRole = "Adverbs of Manner",
            translation = "Vaigyanik ne dherya se aur poori tarah se pratikriya ka nireekshan kiya.",
            difficulty = "Slightly Hard"
        ),

        // --- PREPOSITION (10 Sentences) ---
        PosSentenceExample(
            id = 51,
            type = PartOfSpeechType.PREPOSITION,
            sentence = "The cat is sitting on the sofa near the window.",
            targetWord = "on, near",
            targetRole = "Prepositions of Place",
            translation = "Billi khidki ke paas sofa par baithi hai.",
            difficulty = "Easy"
        ),
        PosSentenceExample(
            id = 52,
            type = PartOfSpeechType.PREPOSITION,
            sentence = "The slippers are kept under the bed beside the table.",
            targetWord = "under, beside",
            targetRole = "Prepositions of Place",
            translation = "Chappal mez ke paas bistar ke neeche rakhi hain.",
            difficulty = "Easy"
        ),
        PosSentenceExample(
            id = 53,
            type = PartOfSpeechType.PREPOSITION,
            sentence = "Milk is stored in the refrigerator behind the juice bottle.",
            targetWord = "in, behind",
            targetRole = "Prepositions of Place",
            translation = "Doodh juice ki botal ke pichhe fridge me rakha hai.",
            difficulty = "Easy"
        ),
        PosSentenceExample(
            id = 54,
            type = PartOfSpeechType.PREPOSITION,
            sentence = "We reached the bus station at seven o'clock in the morning.",
            targetWord = "at, in",
            targetRole = "Prepositions of Time",
            translation = "Hum subah saat baje bus station pahunch gaye.",
            difficulty = "Easy"
        ),
        PosSentenceExample(
            id = 55,
            type = PartOfSpeechType.PREPOSITION,
            sentence = "The playful dog hid behind the green curtain under the desk.",
            targetWord = "behind, under",
            targetRole = "Prepositions of Place",
            translation = "Nathkhat kutta desk ke neeche hare parde ke pichhe chhip gaya.",
            difficulty = "Medium"
        ),
        PosSentenceExample(
            id = 56,
            type = PartOfSpeechType.PREPOSITION,
            sentence = "The river flows between two mountains through the quiet valley.",
            targetWord = "between, through",
            targetRole = "Prepositions of Place & Direction",
            translation = "Nadi shant ghati ke beech se do pahadon ke beech behti hai.",
            difficulty = "Medium"
        ),
        PosSentenceExample(
            id = 57,
            type = PartOfSpeechType.PREPOSITION,
            sentence = "A colorful bird flew over our rooftop into the green garden.",
            targetWord = "over, into",
            targetRole = "Prepositions of Movement & Direction",
            translation = "Ek rang-biranga pakshi hamari chhat ke upar se hare bagiche me udd gaya.",
            difficulty = "Medium"
        ),
        PosSentenceExample(
            id = 58,
            type = PartOfSpeechType.PREPOSITION,
            sentence = "The swimmer dived into the lake from the high wooden deck.",
            targetWord = "into, from",
            targetRole = "Prepositions of Direction & Source",
            translation = "Tairak ne unche lakdi ke manch se jheel me chhalang lagai.",
            difficulty = "Medium"
        ),
        PosSentenceExample(
            id = 59,
            type = PartOfSpeechType.PREPOSITION,
            sentence = "The train travelled through the tunnel towards the station.",
            targetWord = "through, towards",
            targetRole = "Prepositions of Direction",
            translation = "Train surang ke beech se station ki taraf badhi.",
            difficulty = "Slightly Hard"
        ),
        PosSentenceExample(
            id = 60,
            type = PartOfSpeechType.PREPOSITION,
            sentence = "Always wash your hands before meals and after outdoor games.",
            targetWord = "before, after",
            targetRole = "Prepositions of Time",
            translation = "Bhojan se pehle aur bahar khelne ke baad hamesha haath dhoyen.",
            difficulty = "Slightly Hard"
        ),

        // --- CONJUNCTION (10 Sentences) ---
        PosSentenceExample(
            id = 61,
            type = PartOfSpeechType.CONJUNCTION,
            sentence = "Aman likes apples and oranges, but he dislikes bananas.",
            targetWord = "and, but",
            targetRole = "Coordinating Conjunctions",
            translation = "Aman ko seb aur santre pasand hain, lekin kele napasand hain.",
            difficulty = "Easy"
        ),
        PosSentenceExample(
            id = 62,
            type = PartOfSpeechType.CONJUNCTION,
            sentence = "He worked hard but failed, yet he did not lose hope.",
            targetWord = "but, yet",
            targetRole = "Coordinating Conjunctions (Contrast)",
            translation = "Usne kadi mehnat ki lekin asafal raha, fir bhi usne ummeed nahi chhodi.",
            difficulty = "Easy"
        ),
        PosSentenceExample(
            id = 63,
            type = PartOfSpeechType.CONJUNCTION,
            sentence = "You can drink hot tea or cold coffee, and eat snacks.",
            targetWord = "or, and",
            targetRole = "Coordinating Conjunctions (Choice & Addition)",
            translation = "Aap garam chai ya thandi coffee pee sakte hain, aur snacks kha sakte hain.",
            difficulty = "Easy"
        ),
        PosSentenceExample(
            id = 64,
            type = PartOfSpeechType.CONJUNCTION,
            sentence = "It was raining outside, so we stayed indoors and talked.",
            targetWord = "so, and",
            targetRole = "Coordinating Conjunctions (Result & Addition)",
            translation = "Bahar baarish ho rahi thi, isliye hum andar hi rahe aur baat ki.",
            difficulty = "Easy"
        ),
        PosSentenceExample(
            id = 65,
            type = PartOfSpeechType.CONJUNCTION,
            sentence = "We could not play because the ground was wet and muddy.",
            targetWord = "because, and",
            targetRole = "Subordinating & Coordinating Conjunctions",
            translation = "Hum khel nahi paye kyonki maidan geela aur keechad bhara tha.",
            difficulty = "Medium"
        ),
        PosSentenceExample(
            id = 66,
            type = PartOfSpeechType.CONJUNCTION,
            sentence = "You will succeed if you practice daily and stay focused.",
            targetWord = "if, and",
            targetRole = "Subordinating & Coordinating Conjunctions",
            translation = "Aap safal honge agar aap roz abhyas karenge aur dhyan kendrit rakhenge.",
            difficulty = "Medium"
        ),
        PosSentenceExample(
            id = 67,
            type = PartOfSpeechType.CONJUNCTION,
            sentence = "Although he was tired, he completed his project and submitted it.",
            targetWord = "Although, and",
            targetRole = "Subordinating & Coordinating Conjunctions",
            translation = "Halanki wah thaka hua tha, usne apna project poora kiya aur jama kiya.",
            difficulty = "Medium"
        ),
        PosSentenceExample(
            id = 68,
            type = PartOfSpeechType.CONJUNCTION,
            sentence = "She listened to music while cooking dinner, since she was home alone.",
            targetWord = "while, since",
            targetRole = "Subordinating Conjunctions (Time & Reason)",
            translation = "Usne dinner banate samay sangeet suna, kyonki wah ghar par akeli thi.",
            difficulty = "Medium"
        ),
        PosSentenceExample(
            id = 69,
            type = PartOfSpeechType.CONJUNCTION,
            sentence = "Do not start the test unless the bell rings and the teacher permits.",
            targetWord = "unless, and",
            targetRole = "Subordinating & Coordinating Conjunctions",
            translation = "Pariksha tab tak shuru na karein jab tak ki ghanti na baje aur shikshak anumati na de.",
            difficulty = "Slightly Hard"
        ),
        PosSentenceExample(
            id = 70,
            type = PartOfSpeechType.CONJUNCTION,
            sentence = "He was quite exhausted, yet he helped his friend because he is kind.",
            targetWord = "yet, because",
            targetRole = "Coordinating & Subordinating Conjunctions",
            translation = "Wah thaka hua tha, fir bhi usne dost ki madad ki kyonki wah dayalu hai.",
            difficulty = "Slightly Hard"
        ),

        // --- INTERJECTION (10 Sentences) ---
        PosSentenceExample(
            id = 71,
            type = PartOfSpeechType.INTERJECTION,
            sentence = "Wow! That sunset over the sea looks magical!",
            targetWord = "Wow",
            targetRole = "Interjection of Wonder",
            translation = "Wow! Samundar par suryast kitna jadu-bhara lag raha hai!",
            difficulty = "Easy"
        ),
        PosSentenceExample(
            id = 72,
            type = PartOfSpeechType.INTERJECTION,
            sentence = "Ouch! Ah, I pinched my thumb in the door!",
            targetWord = "Ouch, Ah",
            targetRole = "Interjections of Pain",
            translation = "Ouch! Ah, darwaze me mera angutha dab gaya!",
            difficulty = "Easy"
        ),
        PosSentenceExample(
            id = 73,
            type = PartOfSpeechType.INTERJECTION,
            sentence = "Hurrah! Yay! Tomorrow is a national holiday!",
            targetWord = "Hurrah, Yay",
            targetRole = "Interjections of Joy & Celebration",
            translation = "Hurrah! Yay! Kal rashtriya chhutti hai!",
            difficulty = "Easy"
        ),
        PosSentenceExample(
            id = 74,
            type = PartOfSpeechType.INTERJECTION,
            sentence = "Oh! Alas, I completely forgot to bring my blue pen!",
            targetWord = "Oh, Alas",
            targetRole = "Interjections of Surprise & Regret",
            translation = "Oh! Afsos, main apna neela pen lana bilkul bhool gaya!",
            difficulty = "Easy"
        ),
        PosSentenceExample(
            id = 75,
            type = PartOfSpeechType.INTERJECTION,
            sentence = "Alas! The poor stray puppy broke its front leg.",
            targetWord = "Alas",
            targetRole = "Interjection of Sorrow",
            translation = "Alas! Us bechare lawaris pille ka aage ka pair toot gaya.",
            difficulty = "Medium"
        ),
        PosSentenceExample(
            id = 76,
            type = PartOfSpeechType.INTERJECTION,
            sentence = "Hey! Hello, please wait for me at the front gate!",
            targetWord = "Hey, Hello",
            targetRole = "Interjections of Calling & Greeting",
            translation = "Hey! Hello, kripya mere liye aage ke gate par ruko!",
            difficulty = "Medium"
        ),
        PosSentenceExample(
            id = 77,
            type = PartOfSpeechType.INTERJECTION,
            sentence = "Oops! Oh, I spilled a few drops of water on the desk!",
            targetWord = "Oops, Oh",
            targetRole = "Interjections for a Mistake & Surprise",
            translation = "Oops! Oh, mujhse desk par paani ki kuch boondein gir gayin!",
            difficulty = "Medium"
        ),
        PosSentenceExample(
            id = 78,
            type = PartOfSpeechType.INTERJECTION,
            sentence = "Bravo! Wow, you performed exceptionally well on stage!",
            targetWord = "Bravo, Wow",
            targetRole = "Interjections of Praise & Wonder",
            translation = "Bravo! Wow, aapne stage par lajawab pradarshan kiya!",
            difficulty = "Medium"
        ),
        PosSentenceExample(
            id = 79,
            type = PartOfSpeechType.INTERJECTION,
            sentence = "Yay! Hurrah, our family is flying to Goa this weekend!",
            targetWord = "Yay, Hurrah",
            targetRole = "Interjections of Celebration & Joy",
            translation = "Yay! Hurrah, hamara parivar is weekend Goa ja raha hai!",
            difficulty = "Slightly Hard"
        ),
        PosSentenceExample(
            id = 80,
            type = PartOfSpeechType.INTERJECTION,
            sentence = "Shh! Hush, the newborn baby is sleeping in the next room!",
            targetWord = "Shh, Hush",
            targetRole = "Interjections for Silence & Quiet",
            translation = "Shh! Hush, agle kamre me navjaat shishu so raha hai!",
            difficulty = "Slightly Hard"
        ),
    )

    // =================================================================
    // PART D: PRACTICE QUESTIONS POOL
    // Based ONLY on content from A to C!
    // Mixed Types:
    // Type 1: Identify Part of Speech for underlined word
    // Type 2: Matching/Classifying words from a sentence
    // Returns 10 random questions per session
    // =================================================================
    val practiceQuestionsPool: List<PosQuizQuestion> = listOf(
        // --- TYPE 1: Identify Underlined Word ---
        PosPhase1Question(
            id = 101,
            sentence = "The energetic puppy played in the green garden.",
            targetWord = "played",
            correctType = PartOfSpeechType.VERB,
            translation = "Chanchal pilla hare-bhare bagiche me khela.",
            explanationEn = "'played' is an action verb telling what the puppy did.",
            explanationHinglish = "'played' ek kriya (verb) hai jo batata hai puppy ne kya kaam kiya."
        ),
        PosPhase1Question(
            id = 102,
            sentence = "She walked slowly along the quiet river.",
            targetWord = "slowly",
            correctType = PartOfSpeechType.ADVERB,
            translation = "Wah shant nadi ke kinare dheere-dheere chali.",
            explanationEn = "'slowly' describes HOW she walked, modifying the verb 'walked'.",
            explanationHinglish = "'slowly' chalne ke dhang (manner) ko batata hai, isliye ye adverb hai."
        ),
        PosPhase1Question(
            id = 103,
            sentence = "A skilled doctor treated the sick patient.",
            targetWord = "doctor",
            correctType = PartOfSpeechType.NOUN,
            translation = "Ek kushal doctor ne bimar mariz ka ilaaj kiya.",
            explanationEn = "'doctor' names a person, making it a noun.",
            explanationHinglish = "'doctor' ek vyakti ka naam hai, isliye yeh noun hai."
        ),
        PosPhase1Question(
            id = 104,
            sentence = "The principal praised him for his honesty.",
            targetWord = "him",
            correctType = PartOfSpeechType.PRONOUN,
            translation = "Principal ne uski imandari ke liye uski taareef ki.",
            explanationEn = "'him' replaces a boy's name, functioning as an object pronoun.",
            explanationHinglish = "'him' ladke ke naam ki jagah aaya hai, isliye pronoun hai."
        ),
        PosPhase1Question(
            id = 105,
            sentence = "An honest man is respected everywhere.",
            targetWord = "honest",
            correctType = PartOfSpeechType.ADJECTIVE,
            translation = "Ek imandar vyakti ka har jagah aadar hota hai.",
            explanationEn = "'honest' describes the quality of the man (noun), so it is an adjective.",
            explanationHinglish = "'honest' vyakti (noun) ke gun ko describe karta hai, isliye adjective hai."
        ),
        PosPhase1Question(
            id = 106,
            sentence = "The cat is sitting under the wooden bed.",
            targetWord = "under",
            correctType = PartOfSpeechType.PREPOSITION,
            translation = "Billi lakdi ke palang ke neeche baithi hai.",
            explanationEn = "'under' shows the spatial position of the cat relative to the bed.",
            explanationHinglish = "'under' sthan (place) ka sambandh batata hai, isliye preposition hai."
        ),
        PosPhase1Question(
            id = 107,
            sentence = "He worked hard but did not win the prize.",
            targetWord = "but",
            correctType = PartOfSpeechType.CONJUNCTION,
            translation = "Usne kadi mehnat ki lekin inaam nahi jeeta.",
            explanationEn = "'but' connects two contrasting clauses together as a conjunction.",
            explanationHinglish = "'but' do clauses ko jodne ka kaam kar raha hai, isliye conjunction hai."
        ),
        PosPhase1Question(
            id = 108,
            sentence = "Hurrah! Tomorrow is a national holiday!",
            targetWord = "Hurrah",
            correctType = PartOfSpeechType.INTERJECTION,
            translation = "Hurrah! Kal rashtriya chhutti hai!",
            explanationEn = "'Hurrah' expresses spontaneous joy and celebration.",
            explanationHinglish = "'Hurrah' khushi aur utsah vyakt karne wala interjection hai."
        ),
        PosPhase1Question(
            id = 109,
            sentence = "Clean drinking water is essential for health.",
            targetWord = "water",
            correctType = PartOfSpeechType.NOUN,
            translation = "Saaf peene ka paani swasthya ke liye zaroori hai.",
            explanationEn = "'water' is a material noun naming a vital liquid substance.",
            explanationHinglish = "'water' padarth ka naam hai, isliye ye noun hai."
        ),
        PosPhase1Question(
            id = 110,
            sentence = "They are playing cricket in the field.",
            targetWord = "They",
            correctType = PartOfSpeechType.PRONOUN,
            translation = "Wo log maidan me cricket khel rahe hain.",
            explanationEn = "'They' is a subject pronoun referring to a group of people.",
            explanationHinglish = "'They' logon ke group ki jagah aane wala pronoun hai."
        ),
        PosPhase1Question(
            id = 111,
            sentence = "Amit writes beautiful poems in his diary.",
            targetWord = "writes",
            correctType = PartOfSpeechType.VERB,
            translation = "Amit apni diary me sundar kavitayein likhta hai.",
            explanationEn = "'writes' expresses the action Amit is performing.",
            explanationHinglish = "'writes' likhne ki kriya (action verb) hai."
        ),
        PosPhase1Question(
            id = 112,
            sentence = "The cheetah is the fastest land animal.",
            targetWord = "fastest",
            correctType = PartOfSpeechType.ADJECTIVE,
            translation = "Cheetah zameen par sabse tez janwar hai.",
            explanationEn = "'fastest' describes the speed characteristic of the animal (noun).",
            explanationHinglish = "'fastest' janwar ke gun (speed) ko describe karta hai, isliye adjective hai."
        ),
        PosPhase1Question(
            id = 113,
            sentence = "You should cross the busy road carefully.",
            targetWord = "carefully",
            correctType = PartOfSpeechType.ADVERB,
            translation = "Aapko sadak savdhani se paar karni chahiye.",
            explanationEn = "'carefully' describes HOW one should cross (modifies verb 'cross').",
            explanationHinglish = "'carefully' batata hai sadak kaise paar karni hai, isliye adverb hai."
        ),
        PosPhase1Question(
            id = 114,
            sentence = "A colorful bird flew over the rooftop.",
            targetWord = "over",
            correctType = PartOfSpeechType.PREPOSITION,
            translation = "Ek rang-biranga pakshi chhat ke upar se udd gaya.",
            explanationEn = "'over' indicates movement above without physical contact.",
            explanationHinglish = "'over' chhat ke upar se nikalne ki disha darshata hai, isliye preposition hai."
        ),
        PosPhase1Question(
            id = 115,
            sentence = "We could not play because it rained.",
            targetWord = "because",
            correctType = PartOfSpeechType.CONJUNCTION,
            translation = "Hum khel nahi paye kyonki baarish hui.",
            explanationEn = "'because' joins two clauses by showing the reason.",
            explanationHinglish = "'because' karan jodkar batane wala conjunction hai."
        ),
        PosPhase1Question(
            id = 116,
            sentence = "Ouch! The sharp needle pricked my thumb!",
            targetWord = "Ouch",
            correctType = PartOfSpeechType.INTERJECTION,
            translation = "Ouch! Tez suee mere anguthe me chubh gayi!",
            explanationEn = "'Ouch' expresses a sudden feeling of physical pain.",
            explanationHinglish = "'Ouch' achanak hue dard ko vyakt karne wala interjection hai."
        ),

        // --- TYPE 2: Classify / Label Words from a Sentence ---
        PosPhase2Question(
            id = 201,
            fullSentence = "Brave dogs bark loudly.",
            slots = listOf(
                PosWordSlot("Brave", PartOfSpeechType.ADJECTIVE, "Describes the dogs"),
                PosWordSlot("dogs", PartOfSpeechType.NOUN, "Names the animals"),
                PosWordSlot("bark", PartOfSpeechType.VERB, "Action they do"),
                PosWordSlot("loudly", PartOfSpeechType.ADVERB, "How they bark")
            ),
            translation = "Bahadur kutte zor se bhaunkte hain.",
            explanationEn = "Brave (Adjective) describes dogs (Noun); bark (Verb) is the action; loudly (Adverb) describes how they bark.",
            explanationHinglish = "Brave = Adjective, dogs = Noun, bark = Verb, loudly = Adverb."
        ),
        PosPhase2Question(
            id = 202,
            fullSentence = "He eats sweet apples.",
            slots = listOf(
                PosWordSlot("He", PartOfSpeechType.PRONOUN, "Replaces boy's name"),
                PosWordSlot("eats", PartOfSpeechType.VERB, "Action of eating"),
                PosWordSlot("sweet", PartOfSpeechType.ADJECTIVE, "Describes apples"),
                PosWordSlot("apples", PartOfSpeechType.NOUN, "Names the fruit")
            ),
            translation = "Wah meethe seb khata hai.",
            explanationEn = "He (Pronoun) does the action eats (Verb); sweet (Adjective) describes apples (Noun).",
            explanationHinglish = "He = Pronoun, eats = Verb, sweet = Adjective, apples = Noun."
        ),
        PosPhase2Question(
            id = 203,
            fullSentence = "We rested under trees.",
            slots = listOf(
                PosWordSlot("We", PartOfSpeechType.PRONOUN, "Subject pronoun"),
                PosWordSlot("rested", PartOfSpeechType.VERB, "Action of resting"),
                PosWordSlot("under", PartOfSpeechType.PREPOSITION, "Position relation"),
                PosWordSlot("trees", PartOfSpeechType.NOUN, "Names the plants")
            ),
            translation = "Humne pedon ke neeche aaram kiya.",
            explanationEn = "We (Pronoun), rested (Verb), under (Preposition of location), trees (Noun).",
            explanationHinglish = "We = Pronoun, rested = Verb, under = Preposition, trees = Noun."
        ),
        PosPhase2Question(
            id = 204,
            fullSentence = "Rohan ran fast and won.",
            slots = listOf(
                PosWordSlot("Rohan", PartOfSpeechType.NOUN, "Person's name"),
                PosWordSlot("ran", PartOfSpeechType.VERB, "Action verb"),
                PosWordSlot("fast", PartOfSpeechType.ADVERB, "Manner of running"),
                PosWordSlot("and", PartOfSpeechType.CONJUNCTION, "Connects actions"),
                PosWordSlot("won", PartOfSpeechType.VERB, "Action of winning")
            ),
            translation = "Rohan tez dauda aur jeet gaya.",
            explanationEn = "Rohan (Noun), ran (Verb), fast (Adverb), and (Conjunction), won (Verb).",
            explanationHinglish = "Rohan = Noun, ran = Verb, fast = Adverb, and = Conjunction, won = Verb."
        ),
        PosPhase2Question(
            id = 205,
            fullSentence = "She speaks kind words.",
            slots = listOf(
                PosWordSlot("She", PartOfSpeechType.PRONOUN, "Subject pronoun"),
                PosWordSlot("speaks", PartOfSpeechType.VERB, "Action of speaking"),
                PosWordSlot("kind", PartOfSpeechType.ADJECTIVE, "Describes the words"),
                PosWordSlot("words", PartOfSpeechType.NOUN, "Names the speech units")
            ),
            translation = "Wah vinamra shabd bolti hai.",
            explanationEn = "She (Pronoun), speaks (Verb), kind (Adjective), words (Noun).",
            explanationHinglish = "She = Pronoun, speaks = Verb, kind = Adjective, words = Noun."
        ),
        PosPhase2Question(
            id = 206,
            fullSentence = "Children learn quickly in school.",
            slots = listOf(
                PosWordSlot("Children", PartOfSpeechType.NOUN, "Names the people"),
                PosWordSlot("learn", PartOfSpeechType.VERB, "Action of learning"),
                PosWordSlot("quickly", PartOfSpeechType.ADVERB, "How they learn"),
                PosWordSlot("in", PartOfSpeechType.PREPOSITION, "Location preposition"),
                PosWordSlot("school", PartOfSpeechType.NOUN, "Names the place")
            ),
            translation = "Bachhe school me jaldi seekhte hain.",
            explanationEn = "Children (Noun), learn (Verb), quickly (Adverb), in (Preposition), school (Noun).",
            explanationHinglish = "Children = Noun, learn = Verb, quickly = Adverb, in = Preposition, school = Noun."
        ),
        PosPhase2Question(
            id = 207,
            fullSentence = "Cats sleep on soft tables.",
            slots = listOf(
                PosWordSlot("Cats", PartOfSpeechType.NOUN, "Names the animals"),
                PosWordSlot("sleep", PartOfSpeechType.VERB, "Action of sleeping"),
                PosWordSlot("on", PartOfSpeechType.PREPOSITION, "Position on surface"),
                PosWordSlot("soft", PartOfSpeechType.ADJECTIVE, "Describes tables"),
                PosWordSlot("tables", PartOfSpeechType.NOUN, "Names the furniture")
            ),
            translation = "Billiyan narm tables par soti hain.",
            explanationEn = "Cats (Noun), sleep (Verb), on (Preposition), soft (Adjective), tables (Noun).",
            explanationHinglish = "Cats = Noun, sleep = Verb, on = Preposition, soft = Adjective, tables = Noun."
        ),
        PosPhase2Question(
            id = 208,
            fullSentence = "They walk slowly but steadily.",
            slots = listOf(
                PosWordSlot("They", PartOfSpeechType.PRONOUN, "Subject pronoun"),
                PosWordSlot("walk", PartOfSpeechType.VERB, "Action of walking"),
                PosWordSlot("slowly", PartOfSpeechType.ADVERB, "How they walk"),
                PosWordSlot("but", PartOfSpeechType.CONJUNCTION, "Connects adverbs"),
                PosWordSlot("steadily", PartOfSpeechType.ADVERB, "Manner adverb")
            ),
            translation = "Wo log dheere lekin lagatar chalte hain.",
            explanationEn = "They (Pronoun), walk (Verb), slowly (Adverb), but (Conjunction), steadily (Adverb).",
            explanationHinglish = "They = Pronoun, walk = Verb, slowly = Adverb, but = Conjunction, steadily = Adverb."
        )
    )

    /**
     * Returns exactly 10 random questions per session:
     * Mixed types (Type 1 identify word, and Type 2 classify words), shuffled.
     */
    fun getRandomPracticeQuestions(count: Int = 10): List<PosQuizQuestion> {
        val type1 = practiceQuestionsPool.filterIsInstance<PosPhase1Question>().shuffled()
        val type2 = practiceQuestionsPool.filterIsInstance<PosPhase2Question>().shuffled()

        // Combine balanced mix: 6 of Type 1 and 4 of Type 2 (or up to count)
        val selected = (type1.take(6) + type2.take(4)).shuffled()
        return if (selected.size >= count) selected.take(count) else practiceQuestionsPool.shuffled().take(count)
    }

    // Default 10 questions for initial state
    val defaultQuizQuestions: List<PosQuizQuestion> by lazy {
        getRandomPracticeQuestions(10)
    }
}
