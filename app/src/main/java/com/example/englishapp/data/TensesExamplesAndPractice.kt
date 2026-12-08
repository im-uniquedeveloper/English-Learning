package com.example.englishapp.data

enum class TenseQuestionType(val labelEn: String, val labelHi: String) {
    FILL_IN_BLANK("Fill in the Blank", "khalee sthan bhren"),
    HELPING_VERB("Helping Verb Choice", "sahi Helping Verb"),
    AFFIRMATIVE_TO_NEGATIVE("Convert to Negative", "nkaratmak mein badlen"),
    INTERROGATIVE_CONVERSION("Convert to Question", "prashnvachak mein badlen"),
    WH_CREATION("Make WH-Question", "WH prashn bnaen"),
    TENSE_IDENTIFICATION("Identify Tense", "Tense pahchanen"),
    MISTAKE_CORRECTION("Find & Correct Mistake", "galtee sudharen")
}

data class TensePracticeQuestion(
    val id: String,
    val tenseId: String,
    val tenseName: String,
    val type: TenseQuestionType,
    val contextSentence: String? = null,
    val promptEn: String,
    val promptHi: String = "",
    val options: List<String>,
    val correctIndex: Int,
    val explanationEn: String,
    val explanationHi: String
)

data class TenseExampleItem(
    val english: String,
    val hindi: String,
    val context: String? = null
)

data class FormExampleSet(
    val formNameEn: String,
    val formNameHi: String,
    val formula: String,
    val colorHex: Long,
    val examples: List<TenseExampleItem>
)

data class DetailedTenseExamples(
    val tenseId: String,
    val timeCategory: String, // Present, Past, Future
    val formCategory: String, // Simple, Continuous, Perfect, Perfect Continuous
    val titleEn: String,
    val titleHi: String,
    val quickDescriptionEn: String,
    val quickDescriptionHi: String,
    val keywordTips: List<String>,
    val affirmativeSet: FormExampleSet,
    val negativeSet: FormExampleSet,
    val interrogativeSet: FormExampleSet,
    val whQuestionSet: FormExampleSet
)

object TensesExamplesRepository {

    val allExamples: List<DetailedTenseExamples> = listOf(
        // 1. PRESENT SIMPLE
        DetailedTenseExamples(
            tenseId = "present_simple",
            timeCategory = "Present",
            formCategory = "Simple",
            titleEn = "Present Simple (Indefinite)",
            titleHi = "samany vartman kal",
            quickDescriptionEn = "Daily habits, routines, universal facts, and general truths.",
            quickDescriptionHi = "Rozana ki aadatein, daily routine aur sach baatein.",
            keywordTips = listOf("always", "usually", "every day", "never", "often", "sometimes"),
            affirmativeSet = FormExampleSet(
                formNameEn = "Affirmative (+)",
                formNameHi = "skaratmak (Positive)",
                formula = "Subject + V1 (+ s/es with He/She/It/Singular) + Object",
                colorHex = 0xFF16A34A,
                examples = listOf(
                    TenseExampleItem("I drink coffee every morning.", "Main har subah coffee peeta hoon.", "Morning routine"),
                    TenseExampleItem("She works at a bank in Mumbai.", "Woh Mumbai mein bank mein kaam karti hai.", "Job / Profession"),
                    TenseExampleItem("Rohan plays football on weekends.", "Rohan weekends par football khelta hai.", "Hobby"),
                    TenseExampleItem("The sun rises in the east.", "Suraj poorab se nikalta hai.", "Universal fact")
                )
            ),
            negativeSet = FormExampleSet(
                formNameEn = "Negative (-)",
                formNameHi = "nkaratmak (Negative)",
                formula = "Subject + do not (don't) / does not (doesn't) + V1 + Object",
                colorHex = 0xFFDC2626,
                examples = listOf(
                    TenseExampleItem("I do not (don't) like spicy food.", "Mujhe teekha khana pasand nahi hai.", "Personal taste"),
                    TenseExampleItem("She does not (doesn't) watch TV at night.", "Woh raat ko TV nahi dekhti hai.", "Habit"),
                    TenseExampleItem("They don't live in Delhi anymore.", "Ve ab Delhi mein nahi rehte hain.", "Fact"),
                    TenseExampleItem("Amit does not drink tea.", "Amit chai nahi peeta hai.", "Daily habit")
                )
            ),
            interrogativeSet = FormExampleSet(
                formNameEn = "Interrogative (?)",
                formNameHi = "prashnvachak (Yes/No Question)",
                formula = "Do / Does + Subject + V1 + Object?",
                colorHex = 0xFF2563EB,
                examples = listOf(
                    TenseExampleItem("Do you speak English?", "Kya aap English bolte hain?", "Direct question"),
                    TenseExampleItem("Does she know your address?", "Kya woh aapka pata jaanti hai?", "Singular subject check"),
                    TenseExampleItem("Do they open the shop on Sundays?", "Kya ve Ravivar ko dukan kholte hain?", "Routine query"),
                    TenseExampleItem("Does it rain often in July?", "Kya July mein aksar baarish hoti hai?", "Weather query")
                )
            ),
            whQuestionSet = FormExampleSet(
                formNameEn = "WH-Question (Wh-?)",
                formNameHi = "WH prashn (Information Question)",
                formula = "WH-word + do/does + Subject + V1 + Object?",
                colorHex = 0xFF9333EA,
                examples = listOf(
                    TenseExampleItem("Where do you live?", "Aap kahan rehte hain?", "Asking location"),
                    TenseExampleItem("What time does the train arrive?", "Train kis samay aati hai?", "Asking time"),
                    TenseExampleItem("Why do you wake up so early?", "Aap itni jaldi kyon jagte hain?", "Asking reason"),
                    TenseExampleItem("How often does she visit her doctor?", "Woh doctor ke paas kitni baar jaati hai?", "Asking frequency")
                )
            )
        ),

        // 2. PRESENT CONTINUOUS
        DetailedTenseExamples(
            tenseId = "present_continuous",
            timeCategory = "Present",
            formCategory = "Continuous",
            titleEn = "Present Continuous",
            titleHi = "apoorn vartman kal",
            quickDescriptionEn = "Actions happening right now at the moment of speaking or temporary situations.",
            quickDescriptionHi = "Jo kaam abhi is waqt chal raha hai.",
            keywordTips = listOf("now", "right now", "at the moment", "currently", "these days", "look!"),
            affirmativeSet = FormExampleSet(
                formNameEn = "Affirmative (+)",
                formNameHi = "skaratmak (Positive)",
                formula = "Subject + is / am / are + V1-ing + Object",
                colorHex = 0xFF16A34A,
                examples = listOf(
                    TenseExampleItem("I am writing an email to my manager.", "Main apne manager ko email likh raha hoon.", "Action happening right now"),
                    TenseExampleItem("Pooja is cooking delicious dinner in the kitchen.", "Pooja kitchen mein swadisht dinner bana rahi hai.", "Ongoing action"),
                    TenseExampleItem("The children are playing in the garden.", "Bachhe garden mein khel rahe hain.", "Plural subject"),
                    TenseExampleItem("It is raining heavily outside.", "Bahar tez baarish ho rahi hai.", "Current weather")
                )
            ),
            negativeSet = FormExampleSet(
                formNameEn = "Negative (-)",
                formNameHi = "nkaratmak (Negative)",
                formula = "Subject + is/am/are + not + V1-ing + Object",
                colorHex = 0xFFDC2626,
                examples = listOf(
                    TenseExampleItem("I am not attending today's meeting.", "Main aaj ki meeting attend nahi kar raha hoon.", "Current status"),
                    TenseExampleItem("He isn't studying right now; he is sleeping.", "Woh abhi padh nahi raha hai; woh so raha hai.", "Temporary state"),
                    TenseExampleItem("We are not going to the market today.", "Hum aaj bazaar nahi ja rahe hain.", "Planned action"),
                    TenseExampleItem("They aren't listening to the music.", "Ve sangeet nahi sun rahe hain.", "Ongoing activity")
                )
            ),
            interrogativeSet = FormExampleSet(
                formNameEn = "Interrogative (?)",
                formNameHi = "prashnvachak (Yes/No Question)",
                formula = "Is / Am / Are + Subject + V1-ing + Object?",
                colorHex = 0xFF2563EB,
                examples = listOf(
                    TenseExampleItem("Are you listening to me?", "Kya aap meri baat sun rahe hain?", "Checking attention"),
                    TenseExampleItem("Is it raining in your city?", "Kya aapke shahar mein baarish ho rahi hai?", "Weather query"),
                    TenseExampleItem("Is Priya preparing for the exam?", "Kya Priya exam ki taiyari kar rahi hai?", "Ongoing activity"),
                    TenseExampleItem("Are they waiting for the bus outside?", "Kya ve bahar bus ka intezar kar rahe hain?", "Plural question")
                )
            ),
            whQuestionSet = FormExampleSet(
                formNameEn = "WH-Question (Wh-?)",
                formNameHi = "WH prashn (Information Question)",
                formula = "WH-word + is/am/are + Subject + V1-ing + Object?",
                colorHex = 0xFF9333EA,
                examples = listOf(
                    TenseExampleItem("What are you doing right now?", "Aap abhi is waqt kya kar rahe hain?", "Current action"),
                    TenseExampleItem("Where are you going for lunch?", "Aap lunch ke liye kahan ja rahe hain?", "Destination"),
                    TenseExampleItem("Why is the baby crying loudly?", "Bachha itni zor se kyon ro raha hai?", "Reason"),
                    TenseExampleItem("Who is calling you on your phone?", "Aapke phone par kaun call kar raha hai?", "Person query")
                )
            )
        ),

        // 3. PRESENT PERFECT
        DetailedTenseExamples(
            tenseId = "present_perfect",
            timeCategory = "Present",
            formCategory = "Perfect",
            titleEn = "Present Perfect",
            titleHi = "poorn vartman kal",
            quickDescriptionEn = "Actions just completed with present results, or life experiences.",
            quickDescriptionHi = "Kaam pura ho chuka hai aur uska asar abhi bhi hai.",
            keywordTips = listOf("already", "just", "yet", "ever", "never", "recently", "so far"),
            affirmativeSet = FormExampleSet(
                formNameEn = "Affirmative (+)",
                formNameHi = "skaratmak (Positive)",
                formula = "Subject + has / have + V3 (Past Participle) + Object",
                colorHex = 0xFF16A34A,
                examples = listOf(
                    TenseExampleItem("I have completed my homework.", "Maine apna homework poora kar liya hai.", "Completed task"),
                    TenseExampleItem("She has already cooked the lunch.", "Woh pehle hi lunch bana chuki hai.", "With 'already'"),
                    TenseExampleItem("They have lived in Jaipur for 5 years.", "Ve 5 saal se Jaipur mein rahe hain.", "Experience / duration"),
                    TenseExampleItem("Rahul has lost his house keys.", "Rahul ne apne ghar ki chabi kho di hai.", "Present result")
                )
            ),
            negativeSet = FormExampleSet(
                formNameEn = "Negative (-)",
                formNameHi = "nkaratmak (Negative)",
                formula = "Subject + has/have + not (hasn't/haven't) + V3 + Object",
                colorHex = 0xFFDC2626,
                examples = listOf(
                    TenseExampleItem("I have not (haven't) seen this movie yet.", "Maine abhi tak yeh movie nahi dekhi hai.", "With 'yet'"),
                    TenseExampleItem("She has not received the parcel.", "Use parcel nahi mila hai.", "Incomplete action"),
                    TenseExampleItem("We haven't met our new neighbors yet.", "Hum abhi tak apne naye padosiyon se nahi mile hain.", "Social context"),
                    TenseExampleItem("Aman has not replied to my message.", "Aman ne mere message ka jawab nahi diya hai.", "Pending response")
                )
            ),
            interrogativeSet = FormExampleSet(
                formNameEn = "Interrogative (?)",
                formNameHi = "prashnvachak (Yes/No Question)",
                formula = "Has / Have + Subject + V3 + Object?",
                colorHex = 0xFF2563EB,
                examples = listOf(
                    TenseExampleItem("Have you taken your breakfast?", "Kya aapne breakfast kar liya hai?", "Daily routine check"),
                    TenseExampleItem("Has she arrived at the railway station?", "Kya woh railway station pahunch chuki hai?", "Arrival check"),
                    TenseExampleItem("Have they ever visited the Taj Mahal?", "Kya unhone kabhi Taj Mahal dekha hai?", "Life experience"),
                    TenseExampleItem("Have you checked your email inbox?", "Kya aapne apna email inbox check kiya hai?", "Task confirmation")
                )
            ),
            whQuestionSet = FormExampleSet(
                formNameEn = "WH-Question (Wh-?)",
                formNameHi = "WH prashn (Information Question)",
                formula = "WH-word + has/have + Subject + V3 + Object?",
                colorHex = 0xFF9333EA,
                examples = listOf(
                    TenseExampleItem("What have you decided about the plan?", "Aapne plan ke baare mein kya tay kiya hai?", "Decision query"),
                    TenseExampleItem("Where has Rohit gone for his vacation?", "Rohit chuttiyon ke liye kahan gaya hai?", "Location"),
                    TenseExampleItem("How many chapters have you studied today?", "Aapne aaj kitne chapters padhe hain?", "Quantity"),
                    TenseExampleItem("Why have they cancelled the meeting?", "Unhone meeting kyon cancel kar di hai?", "Reason")
                )
            )
        ),

        // 4. PRESENT PERFECT CONTINUOUS
        DetailedTenseExamples(
            tenseId = "present_perfect_continuous",
            timeCategory = "Present",
            formCategory = "Perfect Continuous",
            titleEn = "Present Perfect Continuous",
            titleHi = "poornapoorn vartman kal",
            quickDescriptionEn = "Actions that started in the past and are still continuing right now (with since/for).",
            quickDescriptionHi = "Jo kaam pehle shuru hua tha aur ab tak lagatar chal raha hai.",
            keywordTips = listOf("since (point of time)", "for (duration)", "all day", "how long", "lately"),
            affirmativeSet = FormExampleSet(
                formNameEn = "Affirmative (+)",
                formNameHi = "skaratmak (Positive)",
                formula = "Subject + has/have + been + V1-ing + Object + since/for + Time",
                colorHex = 0xFF16A34A,
                examples = listOf(
                    TenseExampleItem("I have been studying English since 7 AM.", "Main subah 7 baje se English padh raha hoon.", "Exact starting point (since)"),
                    TenseExampleItem("She has been working here for three years.", "Woh yahan 3 saal se kaam kar rahi hai.", "Duration of time (for)"),
                    TenseExampleItem("It has been raining all morning.", "Poori subah se baarish ho rahi hai.", "Continuous weather"),
                    TenseExampleItem("They have been playing cricket for two hours.", "Ve 2 ghante se cricket khel rahe hain.", "Sports duration")
                )
            ),
            negativeSet = FormExampleSet(
                formNameEn = "Negative (-)",
                formNameHi = "nkaratmak (Negative)",
                formula = "Subject + has/have + not + been + V1-ing + Object + since/for + Time",
                colorHex = 0xFFDC2626,
                examples = listOf(
                    TenseExampleItem("He has not been taking his medicines regularly.", "Woh niyamit roop se dawaiyan nahi le raha hai.", "Habit lapse"),
                    TenseExampleItem("I haven't been sleeping well for the past few days.", "Main pichle kuch dino se theek se nahi so raha hoon.", "Health state"),
                    TenseExampleItem("We haven't been practicing since last week.", "Hum pichle hafte se practice nahi kar rahe hain.", "Lapse in routine"),
                    TenseExampleItem("They haven't been talking to each other for months.", "Ve mahino se ek doosre se baat nahi kar rahe hain.", "Relationship")
                )
            ),
            interrogativeSet = FormExampleSet(
                formNameEn = "Interrogative (?)",
                formNameHi = "prashnvachak (Yes/No Question)",
                formula = "Has / Have + Subject + been + V1-ing + Object + since/for + Time?",
                colorHex = 0xFF2563EB,
                examples = listOf(
                    TenseExampleItem("Have you been waiting for me for a long time?", "Kya aap kafi der se mera intezar kar rahe hain?", "Waiting query"),
                    TenseExampleItem("Has she been living in this colony since 2019?", "Kya woh 2019 se is colony mein reh rahi hai?", "Duration inquiry"),
                    TenseExampleItem("Has it been raining continuously since yesterday?", "Kya kal se lagatar baarish ho rahi hai?", "Weather duration"),
                    TenseExampleItem("Have they been working on this project all week?", "Kya ve poore hafte se is project par kaam kar rahe hain?", "Work duration")
                )
            ),
            whQuestionSet = FormExampleSet(
                formNameEn = "WH-Question (Wh-?)",
                formNameHi = "WH prashn (Information Question)",
                formula = "How long / WH + has/have + Subject + been + V1-ing + Object?",
                colorHex = 0xFF9333EA,
                examples = listOf(
                    TenseExampleItem("How long have you been learning to drive?", "Aap kitne samay se drive karna seekh rahe hain?", "Duration asking"),
                    TenseExampleItem("What has he been doing since morning?", "Woh subah se kya kar raha hai?", "Activity query"),
                    TenseExampleItem("Where have you been living for the last two years?", "Aap pichle do saalon se kahan reh rahe hain?", "Residence inquiry"),
                    TenseExampleItem("Why have you been waiting here so long?", "Aap yahan itni der se kyon intezar kar rahe hain?", "Reason")
                )
            )
        ),

        // 5. PAST SIMPLE
        DetailedTenseExamples(
            tenseId = "past_simple",
            timeCategory = "Past",
            formCategory = "Simple",
            titleEn = "Past Simple",
            titleHi = "samany bhootkal",
            quickDescriptionEn = "Completed actions in the past at a specific or implied time.",
            quickDescriptionHi = "Bhootkaal mein poora hua koi kaam.",
            keywordTips = listOf("yesterday", "last night", "last year", "ago", "in 2020", "when"),
            affirmativeSet = FormExampleSet(
                formNameEn = "Affirmative (+)",
                formNameHi = "skaratmak (Positive)",
                formula = "Subject + V2 (Past Form) + Object",
                colorHex = 0xFF16A34A,
                examples = listOf(
                    TenseExampleItem("I met my school friend yesterday.", "Main kal apne school ke dost se mila.", "Past event"),
                    TenseExampleItem("She bought a new mobile phone last week.", "Usne pichle hafte ek naya mobile khareeda.", "Past action"),
                    TenseExampleItem("We watched a very interesting movie last night.", "Humne kal raat ek bahut dilchasp movie dekhi.", "Entertainment"),
                    TenseExampleItem("Rohan passed his driving test on Monday.", "Rohan ne Somvar ko driving test pass kiya.", "Achievement")
                )
            ),
            negativeSet = FormExampleSet(
                formNameEn = "Negative (-)",
                formNameHi = "nkaratmak (Negative)",
                formula = "Subject + did not (didn't) + V1 (Base Form) + Object",
                colorHex = 0xFFDC2626,
                examples = listOf(
                    TenseExampleItem("I did not (didn't) go to the office yesterday.", "Main kal office nahi gaya tha.", "Did + V1 rule"),
                    TenseExampleItem("She didn't call me back last night.", "Usne kal raat mujhe wapas call nahi kiya.", "Past negative"),
                    TenseExampleItem("They did not understand the instructions.", "Unhe nirdesh samajh mein nahi aaye.", "Comprehension"),
                    TenseExampleItem("Rahul didn't eat anything at the party.", "Rahul ne party mein kuch nahi khaya.", "Event detail")
                )
            ),
            interrogativeSet = FormExampleSet(
                formNameEn = "Interrogative (?)",
                formNameHi = "prashnvachak (Yes/No Question)",
                formula = "Did + Subject + V1 (Base Form) + Object?",
                colorHex = 0xFF2563EB,
                examples = listOf(
                    TenseExampleItem("Did you lock the main door?", "Kya aapne main darwaza band kiya tha?", "Checking past task"),
                    TenseExampleItem("Did she enjoy the birthday party?", "Kya use birthday party pasand aayi?", "Past experience"),
                    TenseExampleItem("Did they win the football match yesterday?", "Kya ve kal football match jeet gaye?", "Game result"),
                    TenseExampleItem("Did it rain heavily in your area last night?", "Kya kal raat aapke ilaqe mein tez baarish hui?", "Weather check")
                )
            ),
            whQuestionSet = FormExampleSet(
                formNameEn = "WH-Question (Wh-?)",
                formNameHi = "WH prashn (Information Question)",
                formula = "WH-word + did + Subject + V1 + Object?",
                colorHex = 0xFF9333EA,
                examples = listOf(
                    TenseExampleItem("Where did you go during the weekend?", "Aap weekend par kahan gaye the?", "Location query"),
                    TenseExampleItem("What time did you sleep last night?", "Aap kal raat kis samay soye the?", "Time query"),
                    TenseExampleItem("Why did you leave the meeting early?", "Aap meeting se jaldi kyon nikal gaye the?", "Reason"),
                    TenseExampleItem("How did you solve this math problem?", "Aapne is math problem ko kaise solve kiya?", "Method")
                )
            )
        ),

        // 6. PAST CONTINUOUS
        DetailedTenseExamples(
            tenseId = "past_continuous",
            timeCategory = "Past",
            formCategory = "Continuous",
            titleEn = "Past Continuous",
            titleHi = "apoorn bhootkal",
            quickDescriptionEn = "Actions that were continuing at a specific moment in the past.",
            quickDescriptionHi = "Bhootkaal mein kisi samay koi kaam chal raha tha.",
            keywordTips = listOf("while", "when", "at 8 PM yesterday", "all evening", "during that time"),
            affirmativeSet = FormExampleSet(
                formNameEn = "Affirmative (+)",
                formNameHi = "skaratmak (Positive)",
                formula = "Subject + was / were + V1-ing + Object",
                colorHex = 0xFF16A34A,
                examples = listOf(
                    TenseExampleItem("I was cooking dinner when you called me.", "Jab aapne call kiya tab main dinner bana raha tha.", "Interrupted past action"),
                    TenseExampleItem("She was reading a novel in the balcony.", "Woh balcony mein novel padh rahi thi.", "Ongoing past scene"),
                    TenseExampleItem("They were driving towards Chandigarh at 9 PM.", "Ve raat 9 baje Chandigarh ki taraf drive kar rahe the.", "Specific past time"),
                    TenseExampleItem("The kids were playing in the rain happily.", "Bachhe baarish mein khushi se khel rahe the.", "Past activity")
                )
            ),
            negativeSet = FormExampleSet(
                formNameEn = "Negative (-)",
                formNameHi = "nkaratmak (Negative)",
                formula = "Subject + was/were + not + V1-ing + Object",
                colorHex = 0xFFDC2626,
                examples = listOf(
                    TenseExampleItem("I wasn't sleeping when the alarm rang.", "Jab alarm baja tab main so nahi raha tha.", "Past state"),
                    TenseExampleItem("She wasn't paying attention to the lecture.", "Woh lecture par dhyan nahi de rahi thi.", "Inattention"),
                    TenseExampleItem("We weren't expecting any guests last evening.", "Hum kal shaam kisi mehmaan ki ummeed nahi kar rahe the.", "Expectation"),
                    TenseExampleItem("They weren't fighting; they were just joking.", "Ve lad nahi rahe the; bas mazaak kar rahe the.", "Clarification")
                )
            ),
            interrogativeSet = FormExampleSet(
                formNameEn = "Interrogative (?)",
                formNameHi = "prashnvachak (Yes/No Question)",
                formula = "Was / Were + Subject + V1-ing + Object?",
                colorHex = 0xFF2563EB,
                examples = listOf(
                    TenseExampleItem("Were you sleeping when I knocked on the door?", "Kya aap so rahe the jab maine darwaza khatkhataya?", "Past activity check"),
                    TenseExampleItem("Was Priya working at her desk at 5 PM?", "Kya Priya shaam 5 baje apni desk par kaam kar rahi thi?", "Singular check"),
                    TenseExampleItem("Were they traveling to Goa last Sunday?", "Kya ve pichle Ravivar Goa travel kar rahe the?", "Plural question"),
                    TenseExampleItem("Was it raining when you left the office?", "Kya baarish ho rahi thi jab aapne office chhoda?", "Weather check")
                )
            ),
            whQuestionSet = FormExampleSet(
                formNameEn = "WH-Question (Wh-?)",
                formNameHi = "WH prashn (Information Question)",
                formula = "WH-word + was/were + Subject + V1-ing + Object?",
                colorHex = 0xFF9333EA,
                examples = listOf(
                    TenseExampleItem("What were you doing at 10 PM yesterday?", "Aap kal raat 10 baje kya kar rahe the?", "Specific time query"),
                    TenseExampleItem("Where were they going so late in the evening?", "Ve shaam ko itni der se kahan ja rahe the?", "Destination query"),
                    TenseExampleItem("Why were you shouting at him?", "Aap uspar kyon chilla rahe the?", "Reason"),
                    TenseExampleItem("Who was driving the car during the trip?", "Trip ke dauran gaadi kaun chala raha tha?", "Subject query")
                )
            )
        ),

        // 7. PAST PERFECT
        DetailedTenseExamples(
            tenseId = "past_perfect",
            timeCategory = "Past",
            formCategory = "Perfect",
            titleEn = "Past Perfect",
            titleHi = "poorn bhootkal",
            quickDescriptionEn = "An action completed before another past action (the 'earlier past').",
            quickDescriptionHi = "Bhootkaal ke kisi doosre kaam se pehle jo kaam poora ho chuka tha.",
            keywordTips = listOf("before", "after", "already", "by the time", "had + V3"),
            affirmativeSet = FormExampleSet(
                formNameEn = "Affirmative (+)",
                formNameHi = "skaratmak (Positive)",
                formula = "Subject + had + V3 + Object (+ before + Past Simple)",
                colorHex = 0xFF16A34A,
                examples = listOf(
                    TenseExampleItem("The train had left before I reached the station.", "Mere station pahunchne se pehle train ja chuki thi.", "Earlier past action"),
                    TenseExampleItem("She had already cooked dinner when the guests arrived.", "Mehmaano ke aane se pehle woh dinner bana chuki thi.", "Completed prior action"),
                    TenseExampleItem("I had finished my degree by 2021.", "Maine 2021 tak apni degree poori kar li thi.", "Time benchmark"),
                    TenseExampleItem("They had lived in France before moving to India.", "India aane se pehle ve France mein reh chuke the.", "Background history")
                )
            ),
            negativeSet = FormExampleSet(
                formNameEn = "Negative (-)",
                formNameHi = "nkaratmak (Negative)",
                formula = "Subject + had not (hadn't) + V3 + Object",
                colorHex = 0xFFDC2626,
                examples = listOf(
                    TenseExampleItem("I had not seen such a beautiful garden before.", "Maine pehle kabhi itna khoobsurat garden nahi dekha tha.", "First-time experience"),
                    TenseExampleItem("She hadn't locked the door before leaving.", "Usne nikalne se pehle darwaza band nahi kiya tha.", "Omission"),
                    TenseExampleItem("They hadn't eaten anything before starting the trek.", "Trek shuru karne se pehle unhone kuch nahi khaya tha.", "Preparation"),
                    TenseExampleItem("Rohit hadn't informed us about his arrival.", "Rohit ne hume apne aane ke baare mein soochit nahi kiya tha.", "Communication lapse")
                )
            ),
            interrogativeSet = FormExampleSet(
                formNameEn = "Interrogative (?)",
                formNameHi = "prashnvachak (Yes/No Question)",
                formula = "Had + Subject + V3 + Object?",
                colorHex = 0xFF2563EB,
                examples = listOf(
                    TenseExampleItem("Had you already completed the project before Monday?", "Kya aapne Somvar se pehle hi project poora kar liya tha?", "Deadline check"),
                    TenseExampleItem("Had the doctor arrived before the patient reached?", "Kya mareez ke pahunchne se pehle doctor aa chuke the?", "Sequence check"),
                    TenseExampleItem("Had they visited Agra before yesterday's trip?", "Kya unhone kal ki trip se pehle kabhi Agra dekha tha?", "Prior visit"),
                    TenseExampleItem("Had she informed the manager before taking leave?", "Kya chutti lene se pehle usne manager ko bata diya tha?", "Permission check")
                )
            ),
            whQuestionSet = FormExampleSet(
                formNameEn = "WH-Question (Wh-?)",
                formNameHi = "WH prashn (Information Question)",
                formula = "WH-word + had + Subject + V3 + Object?",
                colorHex = 0xFF9333EA,
                examples = listOf(
                    TenseExampleItem("What had you prepared before the guests came?", "Mehmaano ke aane se pehle aapne kya taiyar kiya tha?", "Preparation inquiry"),
                    TenseExampleItem("Where had he hidden the confidential documents?", "Usne confidential documents kahan chhupaye the?", "Location query"),
                    TenseExampleItem("Why had the flight been delayed for three hours?", "Flight teen ghante kyon delay hui thi?", "Reason"),
                    TenseExampleItem("How many emails had you sent before lunchtime?", "Lunch se pehle aapne kitne emails bhej diye the?", "Quantity")
                )
            )
        ),

        // 8. PAST PERFECT CONTINUOUS
        DetailedTenseExamples(
            tenseId = "past_perfect_continuous",
            timeCategory = "Past",
            formCategory = "Perfect Continuous",
            titleEn = "Past Perfect Continuous",
            titleHi = "poornapoorn bhootkal",
            quickDescriptionEn = "An ongoing action in the past that continued up until another past moment.",
            quickDescriptionHi = "Bhootkaal mein koi kaam kisi samay se chal raha tha aur kisi doosre kaam tak chalta raha.",
            keywordTips = listOf("had been + V-ing", "for 2 hours before", "since morning when", "how long"),
            affirmativeSet = FormExampleSet(
                formNameEn = "Affirmative (+)",
                formNameHi = "skaratmak (Positive)",
                formula = "Subject + had been + V1-ing + Object + since/for + Time",
                colorHex = 0xFF16A34A,
                examples = listOf(
                    TenseExampleItem("I had been waiting for the bus for 45 minutes before it arrived.", "Bus aane se pehle main 45 minute se uska intezar kar raha tha.", "Duration leading to past event"),
                    TenseExampleItem("She had been working on that presentation since 9 AM.", "Woh subah 9 baje se us presentation par kaam kar rahi thi.", "Prolonged effort"),
                    TenseExampleItem("The players were tired because they had been practicing for 3 hours.", "Khiladi thake huye the kyonki ve 3 ghante se practice kar rahe the.", "Cause and effect in past"),
                    TenseExampleItem("It had been raining heavily before the match started.", "Match shuru hone se pehle tez baarish ho rahi thi.", "Pre-existing condition")
                )
            ),
            negativeSet = FormExampleSet(
                formNameEn = "Negative (-)",
                formNameHi = "nkaratmak (Negative)",
                formula = "Subject + had not been + V1-ing + Object + since/for + Time",
                colorHex = 0xFFDC2626,
                examples = listOf(
                    TenseExampleItem("He had not been feeling well for several days before seeing a doctor.", "Doctor ke paas jaane se pehle kai dino se uski tabiyat theek nahi thi.", "Health condition"),
                    TenseExampleItem("I hadn't been expecting any phone calls that afternoon.", "Mujhe us dopahar kisi phone call ki ummeed nahi thi.", "State of mind"),
                    TenseExampleItem("They hadn't been practicing regularly before the tournament.", "Tournament se pehle ve niyamit abhyas nahi kar rahe the.", "Lapse"),
                    TenseExampleItem("She hadn't been living in Pune for very long when we met.", "Jab hum mile tab use Pune mein rehte huye zyada samay nahi hua tha.", "Duration limitation")
                )
            ),
            interrogativeSet = FormExampleSet(
                formNameEn = "Interrogative (?)",
                formNameHi = "prashnvachak (Yes/No Question)",
                formula = "Had + Subject + been + V1-ing + Object + since/for + Time?",
                colorHex = 0xFF2563EB,
                examples = listOf(
                    TenseExampleItem("Had you been driving for a long time before taking a break?", "Break lene se pehle kya aap kafi der se drive kar rahe the?", "Drive duration"),
                    TenseExampleItem("Had she been studying in the library since morning?", "Kya woh subah se library mein padh rahi thi?", "Study duration"),
                    TenseExampleItem("Had they been waiting in the queue for over an hour?", "Kya ve ek ghante se zyada samay se line mein khade the?", "Queue query"),
                    TenseExampleItem("Had it been snowing before the roads were closed?", "Sadkein band hone se pehle kya barfbari ho rahi thi?", "Weather duration")
                )
            ),
            whQuestionSet = FormExampleSet(
                formNameEn = "WH-Question (Wh-?)",
                formNameHi = "WH prashn (Information Question)",
                formula = "How long / WH + had + Subject + been + V1-ing + Object?",
                colorHex = 0xFF9333EA,
                examples = listOf(
                    TenseExampleItem("How long had you been living in Mumbai before shifting to Delhi?", "Delhi shift hone se pehle aap kitne saal se Mumbai mein reh rahe the?", "Duration question"),
                    TenseExampleItem("What had he been working on before he got promoted?", "Promotion milne se pehle woh kis cheez par kaam kar raha tha?", "Project query"),
                    TenseExampleItem("Where had they been traveling before they returned home?", "Ghar lautne se pehle ve kahan travel kar rahe the?", "Travel history"),
                    TenseExampleItem("Why had the engine been making that strange noise?", "Engine se itni ajeeb aawaz kyon aa rahi thi?", "Diagnostic query")
                )
            )
        ),

        // 9. FUTURE SIMPLE
        DetailedTenseExamples(
            tenseId = "future_simple",
            timeCategory = "Future",
            formCategory = "Simple",
            titleEn = "Future Simple",
            titleHi = "samany bhvishykal",
            quickDescriptionEn = "Decisions made at the moment, predictions, promises, or planned future actions.",
            quickDescriptionHi = "Aane wale samay mein hone wala koi kaam ya faisla.",
            keywordTips = listOf("tomorrow", "next week", "soon", "in 2 days", "probably", "I think I will"),
            affirmativeSet = FormExampleSet(
                formNameEn = "Affirmative (+)",
                formNameHi = "skaratmak (Positive)",
                formula = "Subject + will + V1 (Base Form) + Object",
                colorHex = 0xFF16A34A,
                examples = listOf(
                    TenseExampleItem("I will help you with your project tomorrow.", "Main kal aapke project mein madad karunga.", "Promise / Offer"),
                    TenseExampleItem("She will attend the workshop next Monday.", "Woh agle Somvar ko workshop attend karegi.", "Future plan"),
                    TenseExampleItem("We will buy the train tickets this evening.", "Hum aaj shaam ko train ki tickets khareedenge.", "Planned action"),
                    TenseExampleItem("It will probably rain tomorrow afternoon.", "Shayad kal dopahar ko baarish hogi.", "Prediction")
                )
            ),
            negativeSet = FormExampleSet(
                formNameEn = "Negative (-)",
                formNameHi = "nkaratmak (Negative)",
                formula = "Subject + will not (won't) + V1 + Object",
                colorHex = 0xFFDC2626,
                examples = listOf(
                    TenseExampleItem("I will not (won't) disturb you while studying.", "Padhai ke dauran main aapko pareshan nahi karunga.", "Promise"),
                    TenseExampleItem("She won't come to the office tomorrow because of illness.", "Bimari ke karan woh kal office nahi aayegi.", "Future absence"),
                    TenseExampleItem("They will not agree to these terms.", "Ve in sharton par raazi nahi honge.", "Expectation"),
                    TenseExampleItem("The bus won't stop at this station.", "Bus is station par nahi rukegi.", "Schedule fact")
                )
            ),
            interrogativeSet = FormExampleSet(
                formNameEn = "Interrogative (?)",
                formNameHi = "prashnvachak (Yes/No Question)",
                formula = "Will + Subject + V1 + Object?",
                colorHex = 0xFF2563EB,
                examples = listOf(
                    TenseExampleItem("Will you join us for dinner tonight?", "Kya aap aaj raat dinner ke liye humare sath chalenge?", "Invitation / Request"),
                    TenseExampleItem("Will she complete the report by 5 PM?", "Kya woh shaam 5 baje tak report poori kar legi?", "Deadline check"),
                    TenseExampleItem("Will they travel by flight or train?", "Kya ve flight se travel karenge ya train se?", "Option query"),
                    TenseExampleItem("Will it be cold in Shimla next month?", "Kya agle mahine Shimla mein thand hogi?", "Weather prediction")
                )
            ),
            whQuestionSet = FormExampleSet(
                formNameEn = "WH-Question (Wh-?)",
                formNameHi = "WH prashn (Information Question)",
                formula = "WH-word + will + Subject + V1 + Object?",
                colorHex = 0xFF9333EA,
                examples = listOf(
                    TenseExampleItem("What will you order at the restaurant?", "Aap restaurant mein kya order karenge?", "Choice"),
                    TenseExampleItem("When will the online sale start?", "Online sale kab shuru hogi?", "Time inquiry"),
                    TenseExampleItem("Where will they stay in Goa?", "Ve Goa mein kahan thehrenge?", "Accommodation"),
                    TenseExampleItem("How will you reach the airport on time?", "Aap samay par airport kaise pahunchenge?", "Logistics")
                )
            )
        ),

        // 10. FUTURE CONTINUOUS
        DetailedTenseExamples(
            tenseId = "future_continuous",
            timeCategory = "Future",
            formCategory = "Continuous",
            titleEn = "Future Continuous",
            titleHi = "apoorn bhvishykal",
            quickDescriptionEn = "Actions that will be in progress at a specific time in the future.",
            quickDescriptionHi = "Bhavishya mein kisi nishchit samay par koi kaam chal raha hoga.",
            keywordTips = listOf("this time tomorrow", "at 10 AM tomorrow", "when you arrive", "will be + V-ing"),
            affirmativeSet = FormExampleSet(
                formNameEn = "Affirmative (+)",
                formNameHi = "skaratmak (Positive)",
                formula = "Subject + will be + V1-ing + Object",
                colorHex = 0xFF16A34A,
                examples = listOf(
                    TenseExampleItem("This time tomorrow, I will be flying to Mumbai.", "Kal is samay main Mumbai ke liye flight mein udd raha hoonga.", "Future in-progress action"),
                    TenseExampleItem("She will be studying in her room when you arrive.", "Jab aap aayenge tab woh apne kamre mein padh rahi hogi.", "Overlapping future actions"),
                    TenseExampleItem("They will be playing the final match at 4 PM.", "Ve shaam 4 baje final match khel rahe honge.", "Scheduled event"),
                    TenseExampleItem("We will be waiting for you at the airport exit.", "Hum airport ke exit par aapka intezar kar rahe honge.", "Meeting plan")
                )
            ),
            negativeSet = FormExampleSet(
                formNameEn = "Negative (-)",
                formNameHi = "nkaratmak (Negative)",
                formula = "Subject + will not be (won't be) + V1-ing + Object",
                colorHex = 0xFFDC2626,
                examples = listOf(
                    TenseExampleItem("I will not be (won't be) using my laptop this evening.", "Main aaj shaam ko apna laptop use nahi kar raha hoonga.", "Availability"),
                    TenseExampleItem("She won't be attending the meeting tomorrow afternoon.", "Woh kal dopahar meeting attend nahi kar rahi hogi.", "Absence"),
                    TenseExampleItem("They won't be working during the national holiday.", "Ve rashtriya chutti ke dauran kaam nahi kar rahe honge.", "Schedule"),
                    TenseExampleItem("We won't be staying at that hotel anymore.", "Hum ab us hotel mein nahi thehar rahe honge.", "Plan change")
                )
            ),
            interrogativeSet = FormExampleSet(
                formNameEn = "Interrogative (?)",
                formNameHi = "prashnvachak (Yes/No Question)",
                formula = "Will + Subject + be + V1-ing + Object?",
                colorHex = 0xFF2563EB,
                examples = listOf(
                    TenseExampleItem("Will you be coming to the office tomorrow?", "Kya aap kal office aa rahe honge?", "Polite schedule query"),
                    TenseExampleItem("Will she be driving the car to Delhi?", "Kya woh Delhi tak gaadi chala rahi hogi?", "Travel role"),
                    TenseExampleItem("Will they be having lunch at 1 PM?", "Kya ve dopahar 1 baje lunch kar rahe honge?", "Routine timing"),
                    TenseExampleItem("Will you be using this camera this weekend?", "Kya aap is weekend yeh camera use kar rahe honge?", "Borrowing request check")
                )
            ),
            whQuestionSet = FormExampleSet(
                formNameEn = "WH-Question (Wh-?)",
                formNameHi = "WH prashn (Information Question)",
                formula = "WH-word + will + Subject + be + V1-ing + Object?",
                colorHex = 0xFF9333EA,
                examples = listOf(
                    TenseExampleItem("What will you be doing this time next week?", "Agle hafte is samay aap kya kar rahe honge?", "Future imagination"),
                    TenseExampleItem("Where will they be staying during their trip to Jaipur?", "Jaipur trip ke dauran ve kahan thehar rahe honge?", "Lodging"),
                    TenseExampleItem("Why will you be leaving the city so early tomorrow?", "Aap kal itni jaldi shahar kyon chhod rahe honge?", "Reason"),
                    TenseExampleItem("Who will be hosting the annual award ceremony?", "Annual award ceremony ko kaun host kar raha hoga?", "Host inquiry")
                )
            )
        ),

        // 11. FUTURE PERFECT
        DetailedTenseExamples(
            tenseId = "future_perfect",
            timeCategory = "Future",
            formCategory = "Perfect",
            titleEn = "Future Perfect",
            titleHi = "poorn bhvishykal",
            quickDescriptionEn = "Actions that will be completed before a specific point of time in the future.",
            quickDescriptionHi = "Bhavishya mein kisi nirdharit samay se pehle koi kaam poora ho chuka hoga.",
            keywordTips = listOf("by next month", "by 5 PM tomorrow", "by the time you arrive", "by 2028"),
            affirmativeSet = FormExampleSet(
                formNameEn = "Affirmative (+)",
                formNameHi = "skaratmak (Positive)",
                formula = "Subject + will have + V3 (Past Participle) + Object + by [Time]",
                colorHex = 0xFF16A34A,
                examples = listOf(
                    TenseExampleItem("I will have finished my assignment by 6 PM today.", "Main aaj shaam 6 baje tak apna assignment poora kar chuka hoonga.", "Deadline completion"),
                    TenseExampleItem("She will have cooked the dinner by the time you arrive.", "Aapke aane tak woh dinner bana chuki hogi.", "Event benchmark"),
                    TenseExampleItem("They will have reached Delhi by tomorrow morning.", "Ve kal subah tak Delhi pahunch chuke honge.", "Journey completion"),
                    TenseExampleItem("We will have lived here for 10 years by 2027.", "2027 tak hume yahan rehte huye 10 saal ho chuke honge.", "Milestone")
                )
            ),
            negativeSet = FormExampleSet(
                formNameEn = "Negative (-)",
                formNameHi = "nkaratmak (Negative)",
                formula = "Subject + will not have (won't have) + V3 + Object + by [Time]",
                colorHex = 0xFFDC2626,
                examples = listOf(
                    TenseExampleItem("I will not have completed the book by tonight.", "Main aaj raat tak kitaab poori nahi kar chuka hoonga.", "Unfinished timeline"),
                    TenseExampleItem("They won't have received your parcel by tomorrow.", "Kal tak unhe aapka parcel nahi mila hoga.", "Delivery delay"),
                    TenseExampleItem("She will not have repaired the car by this afternoon.", "Dopahar tak usne gaadi theek nahi ki hogi.", "Repair estimation"),
                    TenseExampleItem("We won't have saved enough money by next month.", "Agle mahine tak humne paryapt paise nahi bachaye honge.", "Savings benchmark")
                )
            ),
            interrogativeSet = FormExampleSet(
                formNameEn = "Interrogative (?)",
                formNameHi = "prashnvachak (Yes/No Question)",
                formula = "Will + Subject + have + V3 + Object + by [Time]?",
                colorHex = 0xFF2563EB,
                examples = listOf(
                    TenseExampleItem("Will you have submitted your application by Friday?", "Kya aap Shukravar tak apna application submit kar chuke honge?", "Deadline confirmation"),
                    TenseExampleItem("Will she have graduated by next year?", "Kya agle saal tak uski graduation poori ho chuki hogi?", "Academic milestone"),
                    TenseExampleItem("Will the flight have landed before midnight?", "Kya aadhi raat se pehle flight land kar chuki hogi?", "Flight timing"),
                    TenseExampleItem("Will they have repaired the water pipe by evening?", "Kya shaam tak ve paani ka pipe theek kar chuke honge?", "Maintenance check")
                )
            ),
            whQuestionSet = FormExampleSet(
                formNameEn = "WH-Question (Wh-?)",
                formNameHi = "WH prashn (Information Question)",
                formula = "What / How much + will + Subject + have + V3 + Object + by [Time]?",
                colorHex = 0xFF9333EA,
                examples = listOf(
                    TenseExampleItem("How much money will you have saved by next year?", "Agle saal tak aap kitne paise bacha chuke honge?", "Savings calculation"),
                    TenseExampleItem("What will the company have achieved by the end of 2026?", "2026 ke ant tak company kya haasil kar chuki hogi?", "Goals query"),
                    TenseExampleItem("Where will they have reached by tomorrow noon?", "Kal dopahar tak ve kahan pahunch chuke honge?", "Location estimate"),
                    TenseExampleItem("How many chapters will you have finished by Sunday?", "Ravivar tak aap kitne chapters khatam kar chuke honge?", "Progress tracking")
                )
            )
        ),

        // 12. FUTURE PERFECT CONTINUOUS
        DetailedTenseExamples(
            tenseId = "future_perfect_continuous",
            timeCategory = "Future",
            formCategory = "Perfect Continuous",
            titleEn = "Future Perfect Continuous",
            titleHi = "poornapoorn bhvishykal",
            quickDescriptionEn = "Actions continuing up until a certain milestone point in the future (emphasizing duration).",
            quickDescriptionHi = "Bhavishya ke kisi bindu par kisi kaam ko chalte huye kitna samay ho chuka hoga.",
            keywordTips = listOf("will have been + V-ing", "for 5 years by 2028", "by next month for 2 years"),
            affirmativeSet = FormExampleSet(
                formNameEn = "Affirmative (+)",
                formNameHi = "skaratmak (Positive)",
                formula = "Subject + will have been + V1-ing + Object + for [Duration] + by [Time]",
                colorHex = 0xFF16A34A,
                examples = listOf(
                    TenseExampleItem("By next month, I will have been working here for five years.", "Agle mahine tak mujhe yahan kaam karte huye 5 saal ho chuke honge.", "Work milestone"),
                    TenseExampleItem("She will have been teaching for ten years by 2028.", "2028 tak use padhate huye 10 saal ho chuke honge.", "Career duration"),
                    TenseExampleItem("By 8 PM, they will have been playing football for three hours.", "Raat 8 baje tak ve teen ghante se football khel rahe honge.", "Sports duration"),
                    TenseExampleItem("We will have been living in this city for a decade next year.", "Agle saal hume is shahar mein rehte huye ek dashak ho chuka hoga.", "Living milestone")
                )
            ),
            negativeSet = FormExampleSet(
                formNameEn = "Negative (-)",
                formNameHi = "nkaratmak (Negative)",
                formula = "Subject + will not have been + V1-ing + Object + for [Duration]",
                colorHex = 0xFFDC2626,
                examples = listOf(
                    TenseExampleItem("He will not have been living here for very long by next year.", "Agle saal tak use yahan rehte huye kafi lamba samay nahi hua hoga.", "Duration context"),
                    TenseExampleItem("They won't have been practicing for very long when the coach arrives.", "Jab coach aayenge tab unhe practice karte huye zyada samay nahi hua hoga.", "Pre-condition"),
                    TenseExampleItem("I won't have been driving for that many hours by nightfall.", "Raat hone tak main itne ghante se gaadi nahi chala raha hoonga.", "Driver fatigue"),
                    TenseExampleItem("She won't have been studying for three hours straight without a break.", "Woh bina break ke lagatar teen ghante se nahi padh rahi hogi.", "Study habit")
                )
            ),
            interrogativeSet = FormExampleSet(
                formNameEn = "Interrogative (?)",
                formNameHi = "prashnvachak (Yes/No Question)",
                formula = "Will + Subject + have been + V1-ing + Object + for [Duration]?",
                colorHex = 0xFF2563EB,
                examples = listOf(
                    TenseExampleItem("Will you have been living in Pune for 2 years by next December?", "Kya agle December tak aap do saal se Pune mein reh rahe honge?", "Residence milestone check"),
                    TenseExampleItem("Will he have been driving for six hours by the time he reaches?", "Pahunchne tak kya woh 6 ghante se drive kar raha hoga?", "Journey check"),
                    TenseExampleItem("Will they have been working on this software for a full year by April?", "Kya April tak ve is software par poore ek saal se kaam kar rahe honge?", "Project duration"),
                    TenseExampleItem("Will she have been training for six months before the marathon?", "Marathon se pehle kya woh chhah mahine se training le rahi hogi?", "Athletic prep")
                )
            ),
            whQuestionSet = FormExampleSet(
                formNameEn = "WH-Question (Wh-?)",
                formNameHi = "WH prashn (Information Question)",
                formula = "How long + will + Subject + have been + V1-ing + Object + by [Time]?",
                colorHex = 0xFF9333EA,
                examples = listOf(
                    TenseExampleItem("How long will you have been learning English by next year?", "Agle saal tak aap kitne samay se English seekh rahe honge?", "Language journey"),
                    TenseExampleItem("Where will she have been working for the last three years by 2027?", "2027 tak woh pichle teen saalon se kahan kaam kar rahi hogi?", "Career location"),
                    TenseExampleItem("How many hours will the doctor have been operating by midnight?", "Aadhi raat tak doctor kitne ghante se surgery kar rahe honge?", "Medical duty"),
                    TenseExampleItem("Why will they have been staying at the camp for so many weeks?", "Ve itne hafton se camp mein kyon thehre huye honge?", "Camp stay reason")
                )
            )
        )
    )

    fun getExamples(timeCategory: String, formCategory: String): DetailedTenseExamples? {
        return allExamples.find {
            it.timeCategory.equals(timeCategory, ignoreCase = true) &&
                    it.formCategory.equals(formCategory, ignoreCase = true)
        }
    }
}

object TensesPracticeRepository {

    val questions: List<TensePracticeQuestion> = listOf(
        // ================= PRESENT SIMPLE =================
        TensePracticeQuestion(
            id = "ps_1",
            tenseId = "present_simple",
            tenseName = "Present Simple",
            type = TenseQuestionType.FILL_IN_BLANK,
            contextSentence = "Daily routine of an office employee:",
            promptEn = "Rohan _____ (drink) green tea every morning before going to work.",
            promptHi = "Rohan har subah kaam par jaane se pehle green tea peeta hai.",
            options = listOf("drinks", "drink", "drinking", "is drink"),
            correctIndex = 0,
            explanationEn = "With third-person singular subjects (He, She, It, Rohan), we add '-s' or '-es' to the base verb (drink -> drinks) in Present Simple affirmative sentences.",
            explanationHi = "He/She/Rohan jaise singular subject ke sath Present Simple me verb me 's' ya 'es' lagta hai (drink -> drinks)."
        ),
        TensePracticeQuestion(
            id = "ps_2",
            tenseId = "present_simple",
            tenseName = "Present Simple",
            type = TenseQuestionType.HELPING_VERB,
            contextSentence = "Talking about personal habits:",
            promptEn = "Pooja and Neha _____ not eat junk food during weekdays.",
            promptHi = "Pooja aur Neha weekdays par junk food nahi khaati hain.",
            options = listOf("do", "does", "are", "have"),
            correctIndex = 0,
            explanationEn = "Plural subjects (Pooja and Neha / They) use the helping verb 'do' (do not / don't) in Present Simple negative sentences.",
            explanationHi = "Plural subjects (Pooja and Neha) ke sath Present Simple negative me 'do not' ka prayog hota hai."
        ),
        TensePracticeQuestion(
            id = "ps_3",
            tenseId = "present_simple",
            tenseName = "Present Simple",
            type = TenseQuestionType.AFFIRMATIVE_TO_NEGATIVE,
            contextSentence = "Convert the affirmative statement to negative:",
            promptEn = "Affirmative: 'He speaks fluent German.' -> Negative: '_____'",
            promptHi = "Ise negative me badlein: 'He speaks fluent German.'",
            options = listOf(
                "He does not speak fluent German.",
                "He does not speaks fluent German.",
                "He not speaks fluent German.",
                "He is not speak fluent German."
            ),
            correctIndex = 0,
            explanationEn = "In negative form with 'does not', the main verb reverts to base form V1 ('speak', without 's').",
            explanationHi = "'Does not' aane ke baad main verb se 's/es' hat jaata hai aur basic V1 (speak) rehta hai."
        ),
        TensePracticeQuestion(
            id = "ps_4",
            tenseId = "present_simple",
            tenseName = "Present Simple",
            type = TenseQuestionType.INTERROGATIVE_CONVERSION,
            contextSentence = "Turn the sentence into a Yes/No question:",
            promptEn = "Statement: 'They live near the metro station.' -> Question: '_____'",
            promptHi = "Ise prashna me badlein: 'They live near the metro station.'",
            options = listOf(
                "Do they live near the metro station?",
                "Does they live near the metro station?",
                "Are they live near the metro station?",
                "Have they live near the metro station?"
            ),
            correctIndex = 0,
            explanationEn = "We use 'Do + Subject (they) + V1 (live)' to form interrogative questions for plural subjects.",
            explanationHi = "'They' ke sath prashna banane ke liye shuru me 'Do' lagta hai: 'Do they live...?'"
        ),
        TensePracticeQuestion(
            id = "ps_5",
            tenseId = "present_simple",
            tenseName = "Present Simple",
            type = TenseQuestionType.WH_CREATION,
            contextSentence = "Ask about the frequency/timing:",
            promptEn = "Make a WH question asking when the train arrives:",
            promptHi = "Train kab aati hai, iska sahi WH question chunein:",
            options = listOf(
                "What time does the train arrive?",
                "What time is the train arrive?",
                "What time do the train arrives?",
                "What time does the train arrived?"
            ),
            correctIndex = 0,
            explanationEn = "Formula: WH-word (What time) + does + Subject (the train) + V1 (arrive)?",
            explanationHi = "WH word + does + Singular Subject + V1 (arrive). Does ke sath V1 use hota hai."
        ),
        TensePracticeQuestion(
            id = "ps_6",
            tenseId = "present_simple",
            tenseName = "Present Simple",
            type = TenseQuestionType.MISTAKE_CORRECTION,
            contextSentence = "Spot and fix the grammatical error:",
            promptEn = "Incorrect: 'She don't likes cold coffee.' -> Correct: '_____'",
            promptHi = "Sahi sentence chunein: 'She don't likes cold coffee.'",
            options = listOf(
                "She doesn't like cold coffee.",
                "She don't like cold coffee.",
                "She doesn't likes cold coffee.",
                "She is not likes cold coffee."
            ),
            correctIndex = 0,
            explanationEn = "'She' takes 'doesn't' (not 'don't'), and the main verb must be 'like' without 's'.",
            explanationHi = "She ke sath 'doesn't' lagta hai aur verb 'like' V1 form me aati hai."
        ),

        // ================= PRESENT CONTINUOUS =================
        TensePracticeQuestion(
            id = "pc_1",
            tenseId = "present_continuous",
            tenseName = "Present Continuous",
            type = TenseQuestionType.FILL_IN_BLANK,
            contextSentence = "Action happening right now:",
            promptEn = "Look outside! The children _____ (play) football in the garden.",
            promptHi = "Bahar dekho! Bachhe garden mein football khel rahe hain.",
            options = listOf("are playing", "is playing", "play", "are played"),
            correctIndex = 0,
            explanationEn = "Plural subject 'The children' requires helping verb 'are' + V1-ing ('playing').",
            explanationHi = "'The children' plural subject hai, isliye 'are playing' sahi hai."
        ),
        TensePracticeQuestion(
            id = "pc_2",
            tenseId = "present_continuous",
            tenseName = "Present Continuous",
            type = TenseQuestionType.HELPING_VERB,
            contextSentence = "Talking about current activity:",
            promptEn = "I _____ currently reading an interesting book on psychology.",
            promptHi = "Main abhi psychology par ek dilchasp kitaab padh raha hoon.",
            options = listOf("am", "is", "are", "have"),
            correctIndex = 0,
            explanationEn = "The subject 'I' always pairs with the helping verb 'am' in Present Continuous.",
            explanationHi = "'I' ke sath Present Continuous me hamesha 'am' lagta hai (I am reading)."
        ),
        TensePracticeQuestion(
            id = "pc_3",
            tenseId = "present_continuous",
            tenseName = "Present Continuous",
            type = TenseQuestionType.TENSE_IDENTIFICATION,
            contextSentence = "Identify the tense used in this sentence:",
            promptEn = "Sentence: 'Why is the baby crying so loudly right now?'",
            promptHi = "Is vakya ka Tense pehchanein:",
            options = listOf(
                "Present Continuous",
                "Present Simple",
                "Past Continuous",
                "Present Perfect Continuous"
            ),
            correctIndex = 0,
            explanationEn = "'is + V1-ing (crying)' with time clue 'right now' indicates Present Continuous tense.",
            explanationHi = "'is' + verb-ing (crying) aur 'right now' batata hai ki yeh Present Continuous Tense hai."
        ),
        TensePracticeQuestion(
            id = "pc_4",
            tenseId = "present_continuous",
            tenseName = "Present Continuous",
            type = TenseQuestionType.MISTAKE_CORRECTION,
            contextSentence = "Find the correct sentence:",
            promptEn = "Incorrect: 'They is not watching television right now.'",
            promptHi = "Sahi sentence chunein:",
            options = listOf(
                "They are not watching television right now.",
                "They does not watching television right now.",
                "They are not watch television right now.",
                "They not watching television right now."
            ),
            correctIndex = 0,
            explanationEn = "'They' is plural, so it requires 'are not watching'.",
            explanationHi = "'They' ke sath 'is' nahi balki 'are' lagta hai: 'They are not watching...'."
        ),

        // ================= PRESENT PERFECT =================
        TensePracticeQuestion(
            id = "pp_1",
            tenseId = "present_perfect",
            tenseName = "Present Perfect",
            type = TenseQuestionType.FILL_IN_BLANK,
            contextSentence = "Task finished just a moment ago:",
            promptEn = "Aman _____ (already finish) his lunch, so he is not hungry now.",
            promptHi = "Aman pehle hi apna lunch khatam kar chuka hai.",
            options = listOf("has already finished", "have already finished", "already finished", "is already finish"),
            correctIndex = 0,
            explanationEn = "Singular third-person subject 'Aman' takes 'has' + V3 ('finished').",
            explanationHi = "Singular noun (Aman) ke sath 'has' + V3 (finished) lagta hai."
        ),
        TensePracticeQuestion(
            id = "pp_2",
            tenseId = "present_perfect",
            tenseName = "Present Perfect",
            type = TenseQuestionType.HELPING_VERB,
            contextSentence = "Asking about life experience:",
            promptEn = "_____ you ever visited the Taj Mahal in Agra?",
            promptHi = "Kya aapne kabhi Agra me Taj Mahal dekha hai?",
            options = listOf("Have", "Has", "Did", "Do"),
            correctIndex = 0,
            explanationEn = "With the subject 'you' in Present Perfect questions, we use 'Have' + V3 ('visited').",
            explanationHi = "'You' ke sath experience poochne ke liye 'Have you ever visited...?' use hota hai."
        ),
        TensePracticeQuestion(
            id = "pp_3",
            tenseId = "present_perfect",
            tenseName = "Present Perfect",
            type = TenseQuestionType.AFFIRMATIVE_TO_NEGATIVE,
            contextSentence = "Make this statement negative:",
            promptEn = "Affirmative: 'I have received the parcel.' -> Negative: '_____'",
            promptHi = "Ise negative me badlein: 'I have received the parcel.'",
            options = listOf(
                "I have not received the parcel yet.",
                "I did not received the parcel yet.",
                "I has not received the parcel yet.",
                "I am not receive the parcel yet."
            ),
            correctIndex = 0,
            explanationEn = "Present Perfect negative is formed with 'have not + V3 (received) + yet'.",
            explanationHi = "'I' ke sath 'have not + V3 (received)' lagta hai."
        ),
        TensePracticeQuestion(
            id = "pp_4",
            tenseId = "present_perfect",
            tenseName = "Present Perfect",
            type = TenseQuestionType.TENSE_IDENTIFICATION,
            contextSentence = "Classify the tense of the sentence:",
            promptEn = "Sentence: 'She has lost her car keys and cannot find them.'",
            promptHi = "Is vakya ka Tense pehchanein:",
            options = listOf(
                "Present Perfect",
                "Past Simple",
                "Present Simple",
                "Past Perfect"
            ),
            correctIndex = 0,
            explanationEn = "'has + lost (V3)' shows a completed action with present impact, which is Present Perfect.",
            explanationHi = "'has + V3 (lost)' Present Perfect Tense ki pehchan hai."
        ),

        // ================= PRESENT PERFECT CONTINUOUS =================
        TensePracticeQuestion(
            id = "ppc_1",
            tenseId = "present_perfect_continuous",
            tenseName = "Present Perfect Continuous",
            type = TenseQuestionType.FILL_IN_BLANK,
            contextSentence = "Action continuing over a duration:",
            promptEn = "Suman _____ (study) in this college for three years.",
            promptHi = "Suman is college mein teen saal se padh rahi hai.",
            options = listOf("has been studying", "have been studying", "is studying", "was studying"),
            correctIndex = 0,
            explanationEn = "Singular subject 'Suman' with duration clue 'for three years' takes 'has been studying'.",
            explanationHi = "Singular subject ke sath time duration 'for 3 years' aane par 'has been + V-ing' lagta hai."
        ),
        TensePracticeQuestion(
            id = "ppc_2",
            tenseId = "present_perfect_continuous",
            tenseName = "Present Perfect Continuous",
            type = TenseQuestionType.HELPING_VERB,
            contextSentence = "Weather continuing from past into present:",
            promptEn = "It _____ been raining continuously since yesterday evening.",
            promptHi = "Kal shaam se lagatar baarish ho rahi hai.",
            options = listOf("has", "have", "is", "was"),
            correctIndex = 0,
            explanationEn = "The dummy subject 'It' takes 'has been raining' when paired with 'since yesterday'.",
            explanationHi = "'It' singular subject hai, isliye 'has been raining' use hota hai."
        ),
        TensePracticeQuestion(
            id = "ppc_3",
            tenseId = "present_perfect_continuous",
            tenseName = "Present Perfect Continuous",
            type = TenseQuestionType.WH_CREATION,
            contextSentence = "Ask about the duration of language learning:",
            promptEn = "Create a question to ask someone how long they have been learning English:",
            promptHi = "Aap kitne samay se English seekh rahe hain, iska sahi question chunein:",
            options = listOf(
                "How long have you been learning English?",
                "How long are you learning English?",
                "How long do you learn English?",
                "How long had you learning English?"
            ),
            correctIndex = 0,
            explanationEn = "Formula: How long + have + you + been + V1-ing (learning)?",
            explanationHi = "Duration poochne ke liye 'How long have you been learning...?' formula lagta hai."
        ),

        // ================= PAST SIMPLE =================
        TensePracticeQuestion(
            id = "pst_1",
            tenseId = "past_simple",
            tenseName = "Past Simple",
            type = TenseQuestionType.FILL_IN_BLANK,
            contextSentence = "Action completed yesterday:",
            promptEn = "We _____ (watch) a thrilling cricket match on TV yesterday evening.",
            promptHi = "Humne kal shaam TV par ek romanchak cricket match dekha.",
            options = listOf("watched", "watch", "was watching", "have watched"),
            correctIndex = 0,
            explanationEn = "In Past Simple affirmative, we use the second form of the verb V2 ('watched') with past time marker 'yesterday'.",
            explanationHi = "Past time marker 'yesterday' ke sath Past Simple me V2 form (watched) lagti hai."
        ),
        TensePracticeQuestion(
            id = "pst_2",
            tenseId = "past_simple",
            tenseName = "Past Simple",
            type = TenseQuestionType.HELPING_VERB,
            contextSentence = "Negative past statement:",
            promptEn = "Kavita _____ not attend the meeting yesterday because of fever.",
            promptHi = "Kavita kal bukhar ki wajah se meeting mein shamil nahi hui.",
            options = listOf("did", "does", "was", "has"),
            correctIndex = 0,
            explanationEn = "In Past Simple negative and interrogative sentences, the helping verb is 'did' for all subjects.",
            explanationHi = "Past Simple negative me sabhi subjects ke sath 'did not' ka prayog hota hai."
        ),
        TensePracticeQuestion(
            id = "pst_3",
            tenseId = "past_simple",
            tenseName = "Past Simple",
            type = TenseQuestionType.MISTAKE_CORRECTION,
            contextSentence = "Find the correct sentence with did:",
            promptEn = "Incorrect: 'I did not went to the market yesterday.'",
            promptHi = "Sahi sentence chunein:",
            options = listOf(
                "I did not go to the market yesterday.",
                "I did not goes to the market yesterday.",
                "I not went to the market yesterday.",
                "I was not go to the market yesterday."
            ),
            correctIndex = 0,
            explanationEn = "Golden Rule: Whenever 'did' or 'didn't' is used, the main verb MUST be in base form V1 ('go', never 'went').",
            explanationHi = "Golden Rule: 'Did' ya 'Didn't' ke sath hamesha V1 (go) aati hai, V2 (went) kabhi nahi aati."
        ),
        TensePracticeQuestion(
            id = "pst_4",
            tenseId = "past_simple",
            tenseName = "Past Simple",
            type = TenseQuestionType.INTERROGATIVE_CONVERSION,
            contextSentence = "Change into a past question:",
            promptEn = "Statement: 'She locked the front door.' -> Question: '_____'",
            promptHi = "Ise prashna me badlein: 'She locked the front door.'",
            options = listOf(
                "Did she lock the front door?",
                "Did she locked the front door?",
                "Does she locked the front door?",
                "Was she locked the front door?"
            ),
            correctIndex = 0,
            explanationEn = "Formula: Did + Subject (she) + V1 (lock) + Object?",
            explanationHi = "Did + Subject + V1 (lock). Did ke baad verb ka base form 'lock' aayega."
        ),

        // ================= PAST CONTINUOUS =================
        TensePracticeQuestion(
            id = "pcont_1",
            tenseId = "past_continuous",
            tenseName = "Past Continuous",
            type = TenseQuestionType.FILL_IN_BLANK,
            contextSentence = "Past action in progress when something else happened:",
            promptEn = "I _____ (cook) dinner when the doorbell suddenly rang.",
            promptHi = "Jab doorbell baji tab main dinner bana raha tha.",
            options = listOf("was cooking", "were cooking", "cooked", "am cooking"),
            correctIndex = 0,
            explanationEn = "The subject 'I' pairs with 'was' + V1-ing ('was cooking') to show a past background action.",
            explanationHi = "'I' singular ke sath past continuous me 'was cooking' lagta hai."
        ),
        TensePracticeQuestion(
            id = "pcont_2",
            tenseId = "past_continuous",
            tenseName = "Past Continuous",
            type = TenseQuestionType.HELPING_VERB,
            contextSentence = "Plural subject past ongoing action:",
            promptEn = "The workers _____ repairing the pipeline all afternoon yesterday.",
            promptHi = "Mazdoor kal poori dopahar pipeline theek kar rahe the.",
            options = listOf("were", "was", "are", "have"),
            correctIndex = 0,
            explanationEn = "Plural subject 'The workers' takes the past helping verb 'were'.",
            explanationHi = "'The workers' plural subject hai, isliye past me 'were repairing' aayega."
        ),
        TensePracticeQuestion(
            id = "pcont_3",
            tenseId = "past_continuous",
            tenseName = "Past Continuous",
            type = TenseQuestionType.TENSE_IDENTIFICATION,
            contextSentence = "Identify the tense used:",
            promptEn = "Sentence: 'What were you doing at 9 PM last night?'",
            promptHi = "Is sentence ka Tense batayein:",
            options = listOf(
                "Past Continuous",
                "Past Simple",
                "Present Continuous",
                "Past Perfect Continuous"
            ),
            correctIndex = 0,
            explanationEn = "'were + V1-ing (doing)' with past time clue 'last night' is Past Continuous.",
            explanationHi = "'were' + verb-ing (doing) Past Continuous Tense ko darshata hai."
        ),

        // ================= PAST PERFECT =================
        TensePracticeQuestion(
            id = "pprf_1",
            tenseId = "past_perfect",
            tenseName = "Past Perfect",
            type = TenseQuestionType.FILL_IN_BLANK,
            contextSentence = "Earlier of two past events:",
            promptEn = "The train _____ (already leave) before we reached the railway station.",
            promptHi = "Humare station pahunchne se pehle train nikal chuki thi.",
            options = listOf("had already left", "has already left", "already left", "was already leaving"),
            correctIndex = 0,
            explanationEn = "The earlier action that happened before another past action takes Past Perfect: 'had' + V3 ('left').",
            explanationHi = "Bhootkaal ke do kaamo me jo pehle hua usme Past Perfect (had + V3 left) lagta hai."
        ),
        TensePracticeQuestion(
            id = "pprf_2",
            tenseId = "past_perfect",
            tenseName = "Past Perfect",
            type = TenseQuestionType.HELPING_VERB,
            contextSentence = "Past prior completion:",
            promptEn = "She told me that she _____ never seen snow in her life before.",
            promptHi = "Usne mujhe bataya ki usne pehle kabhi barf nahi dekhi thi.",
            options = listOf("had", "has", "have", "was"),
            correctIndex = 0,
            explanationEn = "All subjects use the helping verb 'had' in Past Perfect.",
            explanationHi = "Past Perfect me sabhi subjects ke sath 'had' ka use hota hai."
        ),
        TensePracticeQuestion(
            id = "pprf_3",
            tenseId = "past_perfect",
            tenseName = "Past Perfect",
            type = TenseQuestionType.TENSE_IDENTIFICATION,
            contextSentence = "Identify the tense:",
            promptEn = "Sentence: 'He had locked all windows before leaving for the airport.'",
            promptHi = "Is vakya ka Tense pehchanein:",
            options = listOf(
                "Past Perfect",
                "Past Simple",
                "Present Perfect",
                "Past Continuous"
            ),
            correctIndex = 0,
            explanationEn = "'had + locked (V3)' is the distinctive formula of the Past Perfect tense.",
            explanationHi = "'had + V3 (locked)' Past Perfect Tense ki pehchan hai."
        ),

        // ================= PAST PERFECT CONTINUOUS =================
        TensePracticeQuestion(
            id = "ppc_1",
            tenseId = "past_perfect_continuous",
            tenseName = "Past Perfect Continuous",
            type = TenseQuestionType.FILL_IN_BLANK,
            contextSentence = "Ongoing duration before a past milestone:",
            promptEn = "They were exhausted because they _____ (hike) in the hills for five hours.",
            promptHi = "Ve thak gaye the kyonki ve pahadon mein 5 ghante se hike kar rahe the.",
            options = listOf("had been hiking", "have been hiking", "were hiking", "was hiking"),
            correctIndex = 0,
            explanationEn = "Shows an action that had been going on for a duration up to that past point: 'had been hiking'.",
            explanationHi = "Bhootkaal mein kisi samay tak lagatar chal rahe kaam ke liye 'had been + V-ing' use hota hai."
        ),

        // ================= FUTURE SIMPLE =================
        TensePracticeQuestion(
            id = "fs_1",
            tenseId = "future_simple",
            tenseName = "Future Simple",
            type = TenseQuestionType.FILL_IN_BLANK,
            contextSentence = "Making a promise / future offer:",
            promptEn = "Don't worry! I _____ (help) you with your computer setup tomorrow.",
            promptHi = "Chinta mat karo! Main kal aapke computer setup mein madad karunga.",
            options = listOf("will help", "helping", "helped", "am help"),
            correctIndex = 0,
            explanationEn = "We use 'will + V1 (help)' to express future promises and decisions.",
            explanationHi = "Bhavishya ke vaade ya faisle ke liye 'will + V1 (help)' lagta hai."
        ),
        TensePracticeQuestion(
            id = "fs_2",
            tenseId = "future_simple",
            tenseName = "Future Simple",
            type = TenseQuestionType.AFFIRMATIVE_TO_NEGATIVE,
            contextSentence = "Turn into a future negative:",
            promptEn = "Affirmative: 'She will attend the seminar.' -> Negative: '_____'",
            promptHi = "Ise negative me badlein: 'She will attend the seminar.'",
            options = listOf(
                "She will not (won't) attend the seminar.",
                "She does not will attend the seminar.",
                "She will not attending the seminar.",
                "She not will attend the seminar."
            ),
            correctIndex = 0,
            explanationEn = "Future Simple negative is formed with 'will not' or contraction 'won't' + V1 ('attend').",
            explanationHi = "'will not (won't) + V1 (attend)' Future Simple ka negative structure hai."
        ),
        TensePracticeQuestion(
            id = "fs_3",
            tenseId = "future_simple",
            tenseName = "Future Simple",
            type = TenseQuestionType.INTERROGATIVE_CONVERSION,
            contextSentence = "Form a future question:",
            promptEn = "Statement: 'They will join the online class.' -> Question: '_____'",
            promptHi = "Ise prashna me badlein: 'They will join the online class.'",
            options = listOf(
                "Will they join the online class?",
                "Do they will join the online class?",
                "Will they joining the online class?",
                "Are they will join the online class?"
            ),
            correctIndex = 0,
            explanationEn = "Formula: Will + Subject (they) + V1 (join) + Object?",
            explanationHi = "'Will' ko sentence ke shuru me lagakar prashna banate hain: 'Will they join...?'"
        ),

        // ================= FUTURE CONTINUOUS =================
        TensePracticeQuestion(
            id = "fc_1",
            tenseId = "future_continuous",
            tenseName = "Future Continuous",
            type = TenseQuestionType.FILL_IN_BLANK,
            contextSentence = "Action in progress at a specific future moment:",
            promptEn = "This time tomorrow, we _____ (fly) over the Himalayas.",
            promptHi = "Kal is samay hum Himalayas ke upar ud rahe honge.",
            options = listOf("will be flying", "will flying", "are flying", "will fly"),
            correctIndex = 0,
            explanationEn = "Formula for Future Continuous is 'will be + V1-ing (flying)'.",
            explanationHi = "Bhavishya me kisi nishchit samay par chal rahe kaam ke liye 'will be + V-ing' lagta hai."
        ),
        TensePracticeQuestion(
            id = "fc_2",
            tenseId = "future_continuous",
            tenseName = "Future Continuous",
            type = TenseQuestionType.TENSE_IDENTIFICATION,
            contextSentence = "Identify the tense:",
            promptEn = "Sentence: 'She will be studying in the library at 4 PM tomorrow.'",
            promptHi = "Is vakya ka Tense pehchanein:",
            options = listOf(
                "Future Continuous",
                "Future Simple",
                "Present Continuous",
                "Future Perfect"
            ),
            correctIndex = 0,
            explanationEn = "'will be + studying (V-ing)' indicates Future Continuous tense.",
            explanationHi = "'will be + verb-ing' Future Continuous Tense ki pehchan hai."
        ),

        // ================= FUTURE PERFECT =================
        TensePracticeQuestion(
            id = "fp_1",
            tenseId = "future_perfect",
            tenseName = "Future Perfect",
            type = TenseQuestionType.FILL_IN_BLANK,
            contextSentence = "Completion expected before a future deadline:",
            promptEn = "By 6 PM today, engineer Rajiv _____ (repair) the main server.",
            promptHi = "Aaj shaam 6 baje tak engineer Rajiv main server theek kar chuka hoga.",
            options = listOf("will have repaired", "will repair", "will have repair", "will be repaired"),
            correctIndex = 0,
            explanationEn = "Formula: will have + V3 ('repaired') when paired with deadline 'By 6 PM'.",
            explanationHi = "Bhavishya ki deadline 'By 6 PM' ke sath 'will have + V3 (repaired)' lagta hai."
        ),
        TensePracticeQuestion(
            id = "fp_2",
            tenseId = "future_perfect",
            tenseName = "Future Perfect",
            type = TenseQuestionType.HELPING_VERB,
            contextSentence = "Future milestone check:",
            promptEn = "By 2028, our team _____ have built the new community hospital.",
            promptHi = "2028 tak humari team naya hospital bana chuki hogi.",
            options = listOf("will", "shall", "is", "has"),
            correctIndex = 0,
            explanationEn = "'will have + V3' forms the Future Perfect tense.",
            explanationHi = "'will have + V3' Future Perfect Tense banata hai."
        ),

        // ================= FUTURE PERFECT CONTINUOUS =================
        TensePracticeQuestion(
            id = "fpc_1",
            tenseId = "future_perfect_continuous",
            tenseName = "Future Perfect Continuous",
            type = TenseQuestionType.FILL_IN_BLANK,
            contextSentence = "Future duration milestone:",
            promptEn = "By next month, Dr. Mehra _____ (work) in this hospital for ten years.",
            promptHi = "Agle mahine tak Dr. Mehra ko is hospital mein kaam karte huye 10 saal ho chuke honge.",
            options = listOf("will have been working", "will be working", "will have worked", "has been working"),
            correctIndex = 0,
            explanationEn = "Formula: will have been + V1-ing (working) + for [duration] + by [time].",
            explanationHi = "Bhavishya me kisi samay tak duration batane ke liye 'will have been + V-ing' lagta hai."
        ),
        TensePracticeQuestion(
            id = "fpc_2",
            tenseId = "future_perfect_continuous",
            tenseName = "Future Perfect Continuous",
            type = TenseQuestionType.TENSE_IDENTIFICATION,
            contextSentence = "Identify the tense:",
            promptEn = "Sentence: 'By next December, they will have been living in Canada for five years.'",
            promptHi = "Is vakya ka Tense batayein:",
            options = listOf(
                "Future Perfect Continuous",
                "Future Perfect",
                "Future Continuous",
                "Present Perfect Continuous"
            ),
            correctIndex = 0,
            explanationEn = "'will have been + living' combined with duration 'for 5 years' and benchmark 'by next December' is Future Perfect Continuous.",
            explanationHi = "'will have been + V-ing' aur 'for 5 years by next December' Future Perfect Continuous Tense hai."
        )
    )

    fun getRandomPracticeSet(count: Int = 10, filterTenseId: String? = null): List<TensePracticeQuestion> {
        val pool = if (filterTenseId.isNullOrBlank() || filterTenseId == "ALL") {
            questions
        } else if (filterTenseId == "PRESENT") {
            questions.filter { it.tenseId.startsWith("present") }
        } else if (filterTenseId == "PAST") {
            questions.filter { it.tenseId.startsWith("past") }
        } else if (filterTenseId == "FUTURE") {
            questions.filter { it.tenseId.startsWith("future") }
        } else {
            val specific = questions.filter { it.tenseId.equals(filterTenseId, ignoreCase = true) }
            if (specific.isNotEmpty()) specific else questions
        }

        // Shuffle options inside each question as well for variety
        return pool.shuffled().take(count).map { q ->
            val originalCorrectText = q.options[q.correctIndex]
            val shuffledOptions = q.options.shuffled()
            val newCorrectIndex = shuffledOptions.indexOf(originalCorrectText)
            q.copy(
                options = shuffledOptions,
                correctIndex = newCorrectIndex
            )
        }
    }
}
