package com.example.englishapp.data

enum class SentenceType(val title: String, val hindiTitle: String, val punctuation: String) {
    DECLARATIVE("Declarative", "vidhanvachak (Statement)", "."),
    INTERROGATIVE("Interrogative", "prashnvachak (Question)", "?"),
    IMPERATIVE("Imperative", "aadesh/request (Command/Request)", ". /!"),
    EXCLAMATORY("Exclamatory", "vismyadibodhak (Strong Emotion)", "!")
}

data class SentenceExample(
    val english: String,
    val translation: String,
    val note: String = ""
)

data class SentenceExampleDetail(
    val id: Int,
    val english: String,
    val translation: String,
    val type: SentenceType,
    val explanationEn: String,
    val explanationHinglish: String
)

data class SentenceTypeDetail(
    val type: SentenceType,
    val descriptionEn: String,
    val descriptionHinglish: String,
    val ruleEn: String,
    val ruleHinglish: String,
    val examples: List<SentenceExample>
)

data class QuizQuestion(
    val id: Int,
    val sentence: String,
    val correctType: SentenceType,
    val explanationEn: String,
    val explanationHinglish: String,
    val translation: String = ""
)

object SentenceRepository {

    // PART A: Exactly unchanged
    val sentenceDefinitionEn =
        "A sentence is a group of words that expresses a complete thought. It always begins with a capital letter and ends with a punctuation mark (full stop., question mark?, or exclamation mark!)."

    val sentenceDefinitionHinglish =
        "Sentence shabdon ka aisa group hota hai jiska ek poora aur saaf matlab banta hai. Ye humesha Capital letter se start hota hai aur full stop (.), question mark (?), ya exclamation mark (!) par end hota hai."

    val sentenceRuleKeyPointsEn = listOf(
        "Capital Letter: Always starts with a capital letter (e.g., 'T' in 'The cat slept.').",
        "Complete Meaning: It must make sense on its own without missing parts.",
        "Punctuation Mark: Must finish with.,?, or! depending on the intention."
    )

    val sentenceRuleKeyPointsHinglish = listOf(
        "Capital Letter: Har sentence hamesha bade akshar (Capital letter) se shuru hota hai.",
        "Complete Thought: Iska matlab adhoora nahi hota, poori baat samajh aati hai.",
        "Punctuation Mark: End me full stop (.), question mark (?), ya exclamation mark (!) lagta hai."
    )

    val sentenceTypes: List<SentenceTypeDetail> = listOf(
        SentenceTypeDetail(
            type = SentenceType.DECLARATIVE,
            descriptionEn = "Tells information, shares facts, or makes statements. This is the most common sentence type.",
            descriptionHinglish = "Ye simple statements hote hain jo koi baat, fact, ya jankari batate hain. Ye sabse zyada use hone wala sentence type hai.",
            ruleEn = "Ends with a period (full stop.)",
            ruleHinglish = "Hamesha full stop (.) par khatam hota hai.",
            examples = listOf(
                SentenceExample(
                    english = "The sun rises in the east.",
                    translation = "Suraj poorav se nikalta hai.",
                    note = "Fact (tathy)"
                ),
                SentenceExample(
                    english = "I am learning English everyday.",
                    translation = "Main roz English seekh raha hoon.",
                    note = "Statement (baat)"
                ),
                SentenceExample(
                    english = "Rohan loves playing cricket with his friends.",
                    translation = "Rohan ko doston ke sath cricket khelna pasand hai.",
                    note = "Opinion/Fact"
                )
            )
        ),
        SentenceTypeDetail(
            type = SentenceType.INTERROGATIVE,
            descriptionEn = "Asks a direct question to get information. Often starts with Who, What, Where, When, Why, How, or auxiliary verbs like Is, Are, Do, Can.",
            descriptionHinglish = "Ye sawal (questions) poochhne ke liye use hota hai. Aksar What, Where, How, Do, Did, Can se shuru hota hai.",
            ruleEn = "Always ends with a question mark (?)",
            ruleHinglish = "Hamesha question mark (?) par khatam hota hai.",
            examples = listOf(
                SentenceExample(
                    english = "Where do you live?",
                    translation = "Aap kahan rehte hain?",
                    note = "Direct question"
                ),
                SentenceExample(
                    english = "Did you complete your homework?",
                    translation = "Kya aapne apna homework poora kiya?",
                    note = "Yes/No question"
                ),
                SentenceExample(
                    english = "What time does the train leave?",
                    translation = "Train kitne baje nikalti hai?",
                    note = "Information question"
                )
            )
        ),
        SentenceTypeDetail(
            type = SentenceType.IMPERATIVE,
            descriptionEn = "Gives a command, polite request, invitation, or helpful advice. In many imperative sentences, the subject 'You' is understood.",
            descriptionHinglish = "Iska use aadesh (order), request (kripya bolkar), ya achhi salah (advice) dene ke liye hota hai. Isme aksar 'Please' ya verb direct aati hai.",
            ruleEn = "Ends with a period (.) or sometimes an exclamation mark (!) for urgent orders.",
            ruleHinglish = "Full stop (.) ya urgent order me exclamation mark (!) par end hota hai.",
            examples = listOf(
                SentenceExample(
                    english = "Please open the window.",
                    translation = "Kripya khidki kholein.",
                    note = "Polite Request (request)"
                ),
                SentenceExample(
                    english = "Turn off the lights before leaving.",
                    translation = "Jane se pehle batti band kar dein.",
                    note = "Command/Instruction (nirdesh)"
                ),
                SentenceExample(
                    english = "Drive slowly and carefully.",
                    translation = "Gaadi dheere aur savdhani se chalayein.",
                    note = "Advice (salah)"
                )
            )
        ),
        SentenceTypeDetail(
            type = SentenceType.EXCLAMATORY,
            descriptionEn = "Expresses strong emotions such as deep joy, shock, excitement, wonder, or pain.",
            descriptionHinglish = "Ye dil ki gehri bhavnayein, jaise hairani (surprise), badi khushi ya aashcharya express karta hai.",
            ruleEn = "Always ends with an exclamation mark (!)",
            ruleHinglish = "Hamesha exclamation mark (!) par khatam hota hai.",
            examples = listOf(
                SentenceExample(
                    english = "What a beautiful rainbow in the sky!",
                    translation = "Aasman me kitna sundar indradhanush hai!",
                    note = "Wonder / Khushi"
                ),
                SentenceExample(
                    english = "Hurrah, we won the cricket match!",
                    translation = "Balle balle, hum cricket match jeet gaye!",
                    note = "Celebration / Excitement"
                ),
                SentenceExample(
                    english = "I am so proud of your hard work!",
                    translation = "Mujhe aapki mehnat par bohot garv hai!",
                    note = "Warm praise / Emotion"
                )
            )
        )
    )

    // ==========================================================
    // PART B: EXACTLY 40 EXAMPLES
    // 10 Declarative, 10 Interrogative, 10 Imperative, 10 Exclamatory
    // ==========================================================
    val fortyExamples: List<SentenceExampleDetail> = listOf(
        // --- 10 DECLARATIVE SENTENCES ---
        SentenceExampleDetail(
            id = 1,
            english = "The sun rises in the east every morning.",
            translation = "Suraj har subah poorav se nikalta hai.",
            type = SentenceType.DECLARATIVE,
            explanationEn = "States a universal scientific fact and ends with a full stop (.).",
            explanationHinglish = "Ye ek universal fact (tathya) batata hai aur full stop (.) par khatam hota hai."
        ),
        SentenceExampleDetail(
            id = 2,
            english = "Rohan loves playing cricket with his friends.",
            translation = "Rohan ko doston ke sath cricket khelna pasand hai.",
            type = SentenceType.DECLARATIVE,
            explanationEn = "Expresses a clear statement about a personal interest.",
            explanationHinglish = "Ye ek aam statement hai jo Rohan ki pasand batati hai."
        ),
        SentenceExampleDetail(
            id = 3,
            english = "New Delhi is the capital city of India.",
            translation = "Nayi Dilli Bharat ki rajdhani hai.",
            type = SentenceType.DECLARATIVE,
            explanationEn = "Declares a factual geographic truth ending with a period.",
            explanationHinglish = "Ye Bharat ki rajdhani ke baare me factual statement de raha hai."
        ),
        SentenceExampleDetail(
            id = 4,
            english = "I am learning English everyday on my phone.",
            translation = "Main apne phone par roz English seekh raha hoon.",
            type = SentenceType.DECLARATIVE,
            explanationEn = "Shares information about an ongoing daily routine.",
            explanationHinglish = "Ye daily activity ki jankari (statement) de raha hai."
        ),
        SentenceExampleDetail(
            id = 5,
            english = "Cows give us nutritious and healthy milk.",
            translation = "Gaaye humein paushtik aur healthy doodh deti hai.",
            type = SentenceType.DECLARATIVE,
            explanationEn = "Tells a widely known fact about animals.",
            explanationHinglish = "Ye ek aam fact (sach) batata hai."
        ),
        SentenceExampleDetail(
            id = 6,
            english = "My mother cooks delicious food for our family.",
            translation = "Meri maa hamare parivar ke liye swadist khana banati hain.",
            type = SentenceType.DECLARATIVE,
            explanationEn = "Declares positive information ending with a full stop.",
            explanationHinglish = "Ye parivar ke baare me ek sweet statement hai."
        ),
        SentenceExampleDetail(
            id = 7,
            english = "Honesty is widely known as the best policy.",
            translation = "Imaandari ko sabse achhi neeti mana jata hai.",
            type = SentenceType.DECLARATIVE,
            explanationEn = "States an established moral truth and general wisdom.",
            explanationHinglish = "Ye ek prasiddh vichar aur satya bayan karta hai."
        ),
        SentenceExampleDetail(
            id = 8,
            english = "Water boils at one hundred degrees Celsius.",
            translation = "Paani sau degree Celsius par ubalta hai.",
            type = SentenceType.DECLARATIVE,
            explanationEn = "Provides clear scientific knowledge ending with a full stop.",
            explanationHinglish = "Ye vigyan ka ek pakka niyam (fact) batata hai."
        ),
        SentenceExampleDetail(
            id = 9,
            english = "Trees provide fresh oxygen and shade during summer.",
            translation = "Pedh humein taazi oxygen aur garmiyon me chhaya dete hain.",
            type = SentenceType.DECLARATIVE,
            explanationEn = "Describes the natural role of trees as a factual statement.",
            explanationHinglish = "Ye prakriti ke baare me ek sachi baat batata hai."
        ),
        SentenceExampleDetail(
            id = 10,
            english = "Ankit bought a new bicycle yesterday.",
            translation = "Ankit ne kal ek nayi cycle kharidi.",
            type = SentenceType.DECLARATIVE,
            explanationEn = "Reports a past completed event as a simple statement.",
            explanationHinglish = "Ye beete hue kal ki ek ghatna (statement) batata hai."
        ),

        // --- 10 INTERROGATIVE SENTENCES ---
        SentenceExampleDetail(
            id = 11,
            english = "Where do you live in India?",
            translation = "Aap Bharat me kahan rehte hain?",
            type = SentenceType.INTERROGATIVE,
            explanationEn = "Asks for place information and ends with a question mark (?).",
            explanationHinglish = "Ye jagah poochhne ke liye 'Where' se sawal karta hai aur '?' par end hota hai."
        ),
        SentenceExampleDetail(
            id = 12,
            english = "What time does the morning train depart?",
            translation = "Subah ki train kitne baje nikalti hai?",
            type = SentenceType.INTERROGATIVE,
            explanationEn = "Direct question inquiring about railway departure timing.",
            explanationHinglish = "Ye samay poochhne wala sawal hai aur '?' par end hota hai."
        ),
        SentenceExampleDetail(
            id = 13,
            english = "Did you finish your school homework?",
            translation = "Kya aapne apna school homework poora kiya?",
            type = SentenceType.INTERROGATIVE,
            explanationEn = "Asks a direct Yes/No question starting with the helping verb 'Did'.",
            explanationHinglish = "Ye 'Did' se shuru hone wala direct sawal hai jiska jawab haan ya na hota hai."
        ),
        SentenceExampleDetail(
            id = 14,
            english = "Can you speak English fluently?",
            translation = "Kya aap dharapravah English bol sakte hain?",
            type = SentenceType.INTERROGATIVE,
            explanationEn = "Inquires about capability and ends with a question mark.",
            explanationHinglish = "Ye ability/yogyata ke baare me sawal poochh raha hai."
        ),
        SentenceExampleDetail(
            id = 15,
            english = "Why are you looking so worried today?",
            translation = "Aap aaj itne pareshan kyon dikh rahe hain?",
            type = SentenceType.INTERROGATIVE,
            explanationEn = "Asks for the reason of an emotional state with 'Why'.",
            explanationHinglish = "Karan janne ke liye 'Why' se sawal kiya gaya hai."
        ),
        SentenceExampleDetail(
            id = 16,
            english = "Who is your favourite sports player?",
            translation = "Aapka pasandeeda khiladi kaun hai?",
            type = SentenceType.INTERROGATIVE,
            explanationEn = "Asks about a person using 'Who' and finishes with '?'.",
            explanationHinglish = "'Who' ka use karke pasandeeda khiladi ke baare me poochha gaya hai."
        ),
        SentenceExampleDetail(
            id = 17,
            english = "How much water should we drink each day?",
            translation = "Humein rozana kitna paani peena chahiye?",
            type = SentenceType.INTERROGATIVE,
            explanationEn = "Inquires about quantity using 'How much' and ends with '?'.",
            explanationHinglish = "Matra (quantity) janne ke liye sawal poochha gaya hai."
        ),
        SentenceExampleDetail(
            id = 18,
            english = "Will it rain heavily in Mumbai tomorrow?",
            translation = "Kya kal Mumbai me tez baarish hogi?",
            type = SentenceType.INTERROGATIVE,
            explanationEn = "Asks about future weather possibilities ending with '?'.",
            explanationHinglish = "Mausam ke baare me aane wale kal ka sawal hai."
        ),
        SentenceExampleDetail(
            id = 19,
            english = "Which book are you currently reading?",
            translation = "Aap abhi kaunsi kitab padh rahe hain?",
            type = SentenceType.INTERROGATIVE,
            explanationEn = "Asks a specific question requiring selection with 'Which'.",
            explanationHinglish = "Kitabon me se choice poochhne ke liye sawal hai."
        ),
        SentenceExampleDetail(
            id = 20,
            english = "Do you enjoy listening to classical music?",
            translation = "Kya aapko classical sangeet sunna pasand hai?",
            type = SentenceType.INTERROGATIVE,
            explanationEn = "Direct question beginning with 'Do' and ending with '?'.",
            explanationHinglish = "Sidha 'Do' se poochha gaya sawal jiska jawab haan/na me ho."
        ),

        // --- 10 IMPERATIVE SENTENCES ---
        SentenceExampleDetail(
            id = 21,
            english = "Please pass me the bottle of water.",
            translation = "Kripya mujhe paani ki botal de dijiye.",
            type = SentenceType.IMPERATIVE,
            explanationEn = "Expresses a polite request using the word 'Please'.",
            explanationHinglish = "'Please' bolkar vinamra anurodh (polite request) kiya gaya hai."
        ),
        SentenceExampleDetail(
            id = 22,
            english = "Turn off the lights before you leave the room.",
            translation = "Kamre se bahar jane se pehle batti band kar dein.",
            type = SentenceType.IMPERATIVE,
            explanationEn = "Gives a practical command and instruction.",
            explanationHinglish = "Batti band karne ka direct nirdesh (command) diya gaya hai."
        ),
        SentenceExampleDetail(
            id = 23,
            english = "Wear a helmet whenever you ride a bike.",
            translation = "Jab bhi bike chalayein, helmet zaroor pehnein.",
            type = SentenceType.IMPERATIVE,
            explanationEn = "Offers vital safety advice and instructions to the listener.",
            explanationHinglish = "Suraksha ke liye zaroori salah (advice) di gayi hai."
        ),
        SentenceExampleDetail(
            id = 24,
            english = "Always speak the truth in every situation.",
            translation = "Har haal me hamesha sach bolein.",
            type = SentenceType.IMPERATIVE,
            explanationEn = "Instructs and counsels moral behavior without naming a subject.",
            explanationHinglish = "Achhe aacharan ke liye di gayi salah (instruction) hai."
        ),
        SentenceExampleDetail(
            id = 25,
            english = "Don't touch the electric socket with wet hands.",
            translation = "Gele haathon se bijli ke socket ko mat chhuein.",
            type = SentenceType.IMPERATIVE,
            explanationEn = "Issues an urgent warning and negative command ('Don't').",
            explanationHinglish = "'Don't' bolkar khatre se bachne ka nirdesh (negative command) hai."
        ),
        SentenceExampleDetail(
            id = 26,
            english = "Open your textbook and read page twenty-five.",
            translation = "Apni kitab kholein aur page pachees padhein.",
            type = SentenceType.IMPERATIVE,
            explanationEn = "A direct classroom instruction directed at the student.",
            explanationHinglish = "Padhne ke liye diya gaya direct classroom order/instruction hai."
        ),
        SentenceExampleDetail(
            id = 27,
            english = "Take these prescribed medicines after your meals.",
            translation = "Khana khane ke baad ye dawaiyan lein.",
            type = SentenceType.IMPERATIVE,
            explanationEn = "Delivers medical advice and directions for wellness.",
            explanationHinglish = "Doctor ya health ki tarah di gayi dawai ki salah hai."
        ),
        SentenceExampleDetail(
            id = 28,
            english = "Listen carefully to what the teacher is saying.",
            translation = "Dhyan se sunein jo teacher keh rahe hain.",
            type = SentenceType.IMPERATIVE,
            explanationEn = "Directs attention and focus with a firm command.",
            explanationHinglish = "Dhyan lagane ke liye direct bolne wala sentence hai."
        ),
        SentenceExampleDetail(
            id = 29,
            english = "Keep your city clean and green.",
            translation = "Apne shahar ko saaf aur hara-bhara rakhein.",
            type = SentenceType.IMPERATIVE,
            explanationEn = "Civic appeal and helpful social instruction.",
            explanationHinglish = "Samajik bhalai ke liye anurodh aur nirdesh hai."
        ),
        SentenceExampleDetail(
            id = 30,
            english = "Drink warm water with honey for your throat.",
            translation = "Gale ke liye shahad ke sath gunguna paani piyein.",
            type = SentenceType.IMPERATIVE,
            explanationEn = "Gives caring health advice and recommendations.",
            explanationHinglish = "Gale ke aaram ke liye ek acchi home remedy ki salah hai."
        ),

        // --- 10 EXCLAMATORY SENTENCES ---
        SentenceExampleDetail(
            id = 31,
            english = "What a wonderful and pleasant surprise!",
            translation = "Kitna adbhut aur sukhad surprise hai!",
            type = SentenceType.EXCLAMATORY,
            explanationEn = "Expresses sudden joy and ends with an exclamation mark (!).",
            explanationHinglish = "Khushi aur aashcharya bayan karta hai aur '!' par end hota hai."
        ),
        SentenceExampleDetail(
            id = 32,
            english = "Hurrah, our cricket team won the championship!",
            translation = "Balle balle, hamari cricket team championship jeet gayi!",
            type = SentenceType.EXCLAMATORY,
            explanationEn = "Celebrates an energetic triumph with high excitement.",
            explanationHinglish = "Jeet ki zabardast khushi express kar raha hai."
        ),
        SentenceExampleDetail(
            id = 33,
            english = "How breathtaking the sunset looks from this hill!",
            translation = "Is pahadi se suryast kitna khoobsurat dikh raha hai!",
            type = SentenceType.EXCLAMATORY,
            explanationEn = "Shows deep admiration and amazement for nature's beauty.",
            explanationHinglish = "Khoobsurti dekh kar dil se nikli hairani aur prashansa hai."
        ),
        SentenceExampleDetail(
            id = 34,
            english = "Alas, our pet dog is severely injured!",
            translation = "Afsos, hamara pet dog bohot ghayal hai!",
            type = SentenceType.EXCLAMATORY,
            explanationEn = "Expresses grief, deep sadness, and emotional pain with '!'.",
            explanationHinglish = "Dard aur afsos (sorrow) express karne wala sentence hai."
        ),
        SentenceExampleDetail(
            id = 35,
            english = "What a brilliant idea you have shared!",
            translation = "Aapne kitna shaandaar idea share kiya hai!",
            type = SentenceType.EXCLAMATORY,
            explanationEn = "Conveys passionate appreciation and praise ending with '!'.",
            explanationHinglish = "Kisi ki soch ki taareef me nikli bhavna hai."
        ),
        SentenceExampleDetail(
            id = 36,
            english = "Oh no, I accidentally deleted the entire document!",
            translation = "Oh nahi, maine galti se poora document delete kar diya!",
            type = SentenceType.EXCLAMATORY,
            explanationEn = "Demonstrates sudden shock and anxious distress.",
            explanationHinglish = "Achanak huye nuksan par jhatka aur ghabrahat express hui hai."
        ),
        SentenceExampleDetail(
            id = 37,
            english = "How bravely the little child stood up to the danger!",
            translation = "Chhote bachhe ne kitni bahaduri se khatre ka samna kiya!",
            type = SentenceType.EXCLAMATORY,
            explanationEn = "Expresses sincere reverence and astonishment at bravery.",
            explanationHinglish = "Bachhe ki himmat dekh kar hairani aur garv vyakt kiya gaya hai."
        ),
        SentenceExampleDetail(
            id = 38,
            english = "What a tasty and mouth-watering biryani this is!",
            translation = "Ye kitni lajawab aur swadist biryani hai!",
            type = SentenceType.EXCLAMATORY,
            explanationEn = "Expresses lively delight about delicious food.",
            explanationHinglish = "Lajawab khane par khushi aur utsaah express kiya gaya hai."
        ),
        SentenceExampleDetail(
            id = 39,
            english = "Wow, you solved this difficult puzzle so quickly!",
            translation = "Wah, aapne itni mushkil paheli itni jaldi suljha li!",
            type = SentenceType.EXCLAMATORY,
            explanationEn = "Highlights joyful amazement at someone's quick wit.",
            explanationHinglish = "Tez dimag dekh kar aashcharya aur taareef '!' ke sath."
        ),
        SentenceExampleDetail(
            id = 40,
            english = "How fast the years have flown by!",
            translation = "Kitni jaldi ye saal guzar gaye!",
            type = SentenceType.EXCLAMATORY,
            explanationEn = "Shows nostalgic wonder at the speed of time.",
            explanationHinglish = "Waqt ki raftar par heran hokar boli gayi baat hai."
        )
    )

    // ==========================================================
    // PART C: PRACTICE QUESTIONS (POOLED FROM THE 40 SENTENCES)
    // ==========================================================
    val allPracticeQuestions: List<QuizQuestion> = fortyExamples.map { example ->
        QuizQuestion(
            id = example.id,
            sentence = example.english,
            correctType = example.type,
            explanationEn = example.explanationEn,
            explanationHinglish = example.explanationHinglish,
            translation = example.translation
        )
    }

    /**
     * Picks a random set of questions (default 10) from the 40 questions pool.
     */
    fun getRandomPracticeQuestions(count: Int = 10): List<QuizQuestion> {
        return allPracticeQuestions.shuffled().take(count)
    }

    val practiceQuestions: List<QuizQuestion>
        get() = allPracticeQuestions.take(10)
}
