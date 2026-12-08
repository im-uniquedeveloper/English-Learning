package com.example.englishapp.data

data class PrepositionFillBlankItem(
    val id: String,
    val sentenceWithBlank: String,
    val sentenceHindi: String,
    val options: List<String>,
    val correctOption: String,
    val explanationEn: String,
    val explanationHi: String,
    val categoryTag: String
)

data class ChooseNaturalItem(
    val id: String,
    val sentenceWithBlank: String,
    val options: List<String>,
    val correctOption: String,
    val sentenceHindi: String,
    val whyNaturalEn: String,
    val whyNaturalHi: String,
    val categoryTag: String
)

data class PrepositionErrorCorrectionItem(
    val id: String,
    val wrongSentence: String,
    val correctSentence: String,
    val errorWord: String,
    val correctWord: String,
    val reasonEn: String,
    val reasonHi: String,
    val hindiMeaning: String,
    val ruleTag: String
)

data class PrepositionMiniConversationItem(
    val id: String,
    val titleEn: String,
    val titleHi: String,
    val situation: String,
    val speakerA: String,
    val speakerAText: String,
    val speakerATextHi: String,
    val speakerB: String,
    val speakerBWithBlank: String,
    val speakerBFull: String,
    val speakerBTextHi: String,
    val options: List<String>,
    val correctOption: String,
    val speakingTipEn: String,
    val speakingTipHi: String
)

data class PrepositionMixedReviewQuestion(
    val id: String,
    val questionEn: String,
    val questionHi: String,
    val options: List<String>,
    val correctOption: String,
    val explanationEn: String,
    val explanationHi: String,
    val ruleCovered: String
)

object PrepositionsPracticeData {

    // ══════════════════════════════════════════════════════════════════════════
    // 1. FILL IN THE BLANKS EXERCISES (12 Real-World Practical Sentences)
    // ══════════════════════════════════════════════════════════════════════════
    val fillInTheBlanks = listOf(
        PrepositionFillBlankItem(
            id = "fib_1",
            sentenceWithBlank = "I will meet you ___ the airport near Gate 3.",
            sentenceHindi = "Main aapse airport par get 3 ke paas miloonga.",
            options = listOf("at", "on", "in", "to"),
            correctOption = "at",
            explanationEn = "Use 'at' for specific meeting points or transit hubs (at the airport, at the bus stop).",
            explanationHi = "Kisi nishchit milan sthal ya sthan ke liye 'at' ka pryog karte hain (at the airport).",
            categoryTag = "Specific Point"
        ),
        PrepositionFillBlankItem(
            id = "fib_2",
            sentenceWithBlank = "Her birthday is ___ the 15th of August.",
            sentenceHindi = "Uska janmdin 15 agast ko hai.",
            options = listOf("on", "in", "at", "by"),
            correctOption = "on",
            explanationEn = "Use 'on' for specific calendar dates and days (on Monday, on 15th August).",
            explanationHi = "nishchit tareekhon aur dinon se pehle 'on' lagta hai (on 15th August).",
            categoryTag = "Specific Date"
        ),
        PrepositionFillBlankItem(
            id = "fib_3",
            sentenceWithBlank = "Please put your phone ___ your backpack.",
            sentenceHindi = "kripya Apna phone Apne bag ke andar rakhein.",
            options = listOf("in", "on", "at", "to"),
            correctOption = "in",
            explanationEn = "Use 'in' for 3D enclosed spaces like bags, pockets, and boxes.",
            explanationHi = "Kisi band jagah ya bag/poket ke andar rakhne ke liye 'in' ka pryog hota hai.",
            categoryTag = "Enclosed Space"
        ),
        PrepositionFillBlankItem(
            id = "fib_4",
            sentenceWithBlank = "Are you listening ___ what the teacher is saying?",
            sentenceHindi = "kya Aap dhyan se sun rahe hain ki shikshak kya kah rahe hain?",
            options = listOf("to", "for", "at", "with"),
            correctOption = "to",
            explanationEn = "The verb 'listen' always pairs with 'to' when focused on an object/person (listen to me, listen to music).",
            explanationHi = "English mein 'listen' ke baad hamesha 'to' aata hai (listen to music, listen to someone).",
            categoryTag = "Fixed Collocation"
        ),
        PrepositionFillBlankItem(
            id = "fib_5",
            sentenceWithBlank = "The excited child jumped ___ the swimming pool.",
            sentenceHindi = "utsahit bachha sviming pool mein kood gaya.",
            options = listOf("into", "in", "onto", "at"),
            correctOption = "into",
            explanationEn = "Use 'into' to show dynamic movement from the outside into an enclosed space/water.",
            explanationHi = "bahar se andar ki taraf gti (movement) darshane ke liye 'into' ka pryog hota hai.",
            categoryTag = "Movement Inside"
        ),
        PrepositionFillBlankItem(
            id = "fib_6",
            sentenceWithBlank = "I usually wake up ___ 6:30 AM on weekdays.",
            sentenceHindi = "Main aam taur par karydivson mein subah 6:30 bje uthta hoon.",
            options = listOf("at", "on", "in", "by"),
            correctOption = "at",
            explanationEn = "Use 'at' for precise clock times (at 6:30 AM, at noon, at midnight).",
            explanationHi = "ghadi ke nishchit samay ke liye hamesha 'at' ka pryog hota hai (at 6:30 AM).",
            categoryTag = "Clock Time"
        ),
        PrepositionFillBlankItem(
            id = "fib_7",
            sentenceWithBlank = "The family picture is hanging ___ the living room wall.",
            sentenceHindi = "parivaar ki tasveer living room ki deewar par tangee hai.",
            options = listOf("on", "in", "at", "over"),
            correctOption = "on",
            explanationEn = "Use 'on' for vertical or horizontal surfaces (on the wall, on the table).",
            explanationHi = "deewar ya satah par Koi cheez lgee hone par 'on' ka upyog karte hain (on the wall).",
            categoryTag = "Surface"
        ),
        PrepositionFillBlankItem(
            id = "fib_8",
            sentenceWithBlank = "She is really good ___ mathematics and coding.",
            sentenceHindi = "Woh gnit aur koding mein bohot achhi (kushal) hai.",
            options = listOf("at", "in", "for", "with"),
            correctOption = "at",
            explanationEn = "Use 'good at / bad at' to describe skills, talents, and abilities.",
            explanationHi = "Kisi hunar, vishay ya kshamta mein achha hone ke liye 'good at' bolte hain, 'good in' nahi.",
            categoryTag = "Skill Adjective"
        ),
        PrepositionFillBlankItem(
            id = "fib_9",
            sentenceWithBlank = "We waited ___ the rain to stop before leaving.",
            sentenceHindi = "hamne nikalne se pehle baarish rukne ka intazar kiya.",
            options = listOf("for", "to", "until", "with"),
            correctOption = "for",
            explanationEn = "Use 'wait for' when waiting for someone or something to happen.",
            explanationHi = "Kisi vyakti ya ghatna ka intazar karne ke liye 'wait for' aata hai.",
            categoryTag = "Wait Phrase"
        ),
        PrepositionFillBlankItem(
            id = "fib_10",
            sentenceWithBlank = "He walked ___ the bridge to reach the other side of the river.",
            sentenceHindi = "Woh nadi ke doosri taraf phunchne ke liye pul ke aar-par chla.",
            options = listOf("across", "through", "into", "towards"),
            correctOption = "across",
            explanationEn = "Use 'across' for movement from one side to the other over a flat or open expanse (bridge, road, river).",
            explanationHi = "ek chhor se doosre chhor tak jaane ke liye 'across' ka pryog hota hai (across the bridge/road).",
            categoryTag = "Crossing"
        ),
        PrepositionFillBlankItem(
            id = "fib_11",
            sentenceWithBlank = "You must submit your assignment ___ Friday 5:00 PM.",
            sentenceHindi = "Aapko Apna asainment shukrvar shaam 5:00 bje tak jma karna hoga.",
            options = listOf("by", "until", "for", "since"),
            correctOption = "by",
            explanationEn = "Use 'by' to specify a deadline (meaning 'at or before that time').",
            explanationHi = "dedlain (antim seema) darshane ke liye 'by' ka pryog hota hai (shukrvar 5 bje tak ya Us-se pehle).",
            categoryTag = "Deadline"
        ),
        PrepositionFillBlankItem(
            id = "fib_12",
            sentenceWithBlank = "I have lived in this beautiful city ___ five years.",
            sentenceHindi = "Main is khoobsoorat shahar mein paanch saal se reh raha hoon.",
            options = listOf("for", "since", "from", "during"),
            correctOption = "for",
            explanationEn = "Use 'for' with a duration / length of time (for 5 years, for two hours).",
            explanationHi = "samay ki kul avdhi (duration) btane ke liye 'for' ka pryog karte hain (for five years).",
            categoryTag = "Duration"
        )
    )

    // ══════════════════════════════════════════════════════════════════════════
    // 2. CHOOSE THE NATURAL PREPOSITION (Common Tricky Pairs / Trios)
    // ══════════════════════════════════════════════════════════════════════════
    val naturalPrepositionChoices = listOf(
        ChooseNaturalItem(
            id = "nat_1",
            sentenceWithBlank = "I was sitting ___ an armchair reading a novel.",
            options = listOf("in", "on", "at"),
            correctOption = "in",
            sentenceHindi = "Main ek aaramdayak aarmcheyar mein baithakar upanyas padh raha tha.",
            whyNaturalEn = "Deep armchairs with sides enclose your body, so native speakers say 'sit in an armchair', whereas hard flat chairs or benches take 'sit on a chair/bench'.",
            whyNaturalHi = "aarmcheyar chaaro taraf se ghertee hai isliye 'in an armchair' svabhavik hai, jabki spat kursi/sophe ke liye 'on a sofa' bolte hain.",
            categoryTag = "Furniture: in vs on"
        ),
        ChooseNaturalItem(
            id = "nat_2",
            sentenceWithBlank = "I am going to work ___ the metro today.",
            options = listOf("by", "in", "on"),
            correctOption = "by",
            sentenceHindi = "Main aaj metro se kaam par jaa raha hoon.",
            whyNaturalEn = "When stating the mode of travel directly without 'the/a', say 'by metro / by bus / by car'. But with 'the metro', both 'by the metro' (mode) and 'on the metro' (onboard) are spoken, with 'by' being standard for transit mode.",
            whyNaturalHi = "sadhan btane ke liye 'by metro / by bus' sabse svabhavik madhyam hai.",
            categoryTag = "Transport Mode"
        ),
        ChooseNaturalItem(
            id = "nat_3",
            sentenceWithBlank = "She is travelling ___ London for an international conference.",
            options = listOf("to", "for", "towards"),
            correctOption = "to",
            sentenceHindi = "Woh ek antarrashtreey sammelan ke liye landan jaa rahi hai.",
            whyNaturalEn = "Destination uses 'to' (travel to London, go to school, fly to Paris).",
            whyNaturalHi = "manzil (Destination) ke liye hamesha 'to' ka pryog hota hai (travel to London).",
            categoryTag = "Destination"
        ),
        ChooseNaturalItem(
            id = "nat_4",
            sentenceWithBlank = "The coffee shop is right ___ the corner of 5th Street.",
            options = listOf("on", "in", "with"),
            correctOption = "on",
            sentenceHindi = "coffee shop theek 5th street ke mod par sthit hai.",
            whyNaturalEn = "In natural English, street intersections use 'on the corner' or 'at the corner'.",
            whyNaturalHi = "sadak ke mod ya nukkad ke liye 'on the corner' ya 'at the corner' bola jaata hai.",
            categoryTag = "Street Location"
        ),
        ChooseNaturalItem(
            id = "nat_5",
            sentenceWithBlank = "We stayed up talking ___ 2:00 AM last night.",
            options = listOf("until", "by", "for"),
            correctOption = "until",
            sentenceHindi = "Hum kal raat 2:00 bje tak baatein karte rahe.",
            whyNaturalEn = "Use 'until' (or 'till') for an action continuing non-stop up to a specific point in time.",
            whyNaturalHi = "jab Koi kaam lgatar Kisi samay tak chalta rahe, toh 'until' (tak) ka pryog karte hain.",
            categoryTag = "Continuous Action"
        ),
        ChooseNaturalItem(
            id = "nat_6",
            sentenceWithBlank = "He cut the birthday cake ___ a sharp silver knife.",
            options = listOf("with", "by", "from"),
            correctOption = "with",
            sentenceHindi = "Usne ek tez dhar vale chandee ke chakoo se barthde kek kata.",
            whyNaturalEn = "Use 'with' for hand-held tools and instruments (with a knife, with a pen, with a hammer). Use 'by' for the agent or automated process.",
            whyNaturalHi = "hath ke aujar ya upakaran ke liye 'with' ka pryog hota hai (with a knife/pen). 'by' nahi!",
            categoryTag = "Tools & Instruments"
        ),
        ChooseNaturalItem(
            id = "nat_7",
            sentenceWithBlank = "I bought this lovely souvenir ___ my mother.",
            options = listOf("for", "to", "with"),
            correctOption = "for",
            sentenceHindi = "mainne Yeh sundar smriti-chihn Apni maa ke liye khreeda.",
            whyNaturalEn = "Use 'for' to indicate the beneficiary or recipient of an action/gift (bought for someone).",
            whyNaturalHi = "Kisi ke liye Kuch khreedne ya labh phunchane par 'for' ka pryog hota hai (bought for my mother).",
            categoryTag = "Beneficiary"
        ),
        ChooseNaturalItem(
            id = "nat_8",
            sentenceWithBlank = "She is very proud ___ her daughter's achievements.",
            options = listOf("of", "for", "with"),
            correctOption = "of",
            sentenceHindi = "Use Apni betee ki upalabdhiyon par bohot garv hai.",
            whyNaturalEn = "The adjective 'proud' naturally pairs with 'of' (proud of you, proud of my work).",
            whyNaturalHi = "garv mahsoos karne ke liye 'proud of' phiks phrez hai (proud of someone/something).",
            categoryTag = "Feeling Collocation"
        )
    )

    // ══════════════════════════════════════════════════════════════════════════
    // 3. ERROR CORRECTION (Spot & Fix Real High-Frequency Mistakes)
    // ══════════════════════════════════════════════════════════════════════════
    val errorCorrections = listOf(
        PrepositionErrorCorrectionItem(
            id = "err_1",
            wrongSentence = "She is very good in English.",
            correctSentence = "She is very good at English.",
            errorWord = "in",
            correctWord = "at",
            reasonEn = "In English, talents, skills, and subjects take 'good at', 'bad at', or 'excellent at'.",
            reasonHi = "hunar ya vishay mein achha/khrab btane ke liye 'good at' ya 'bad at' aata hai, 'in' galat hai.",
            hindiMeaning = "Woh English mein bohot achhi hai.",
            ruleTag = "Skill Adjective"
        ),
        PrepositionErrorCorrectionItem(
            id = "err_2",
            wrongSentence = "Please wait me for five minutes.",
            correctSentence = "Please wait for me for five minutes.",
            errorWord = "wait me",
            correctWord = "wait for me",
            reasonEn = "'Wait' is an intransitive verb and requires the preposition 'for' before the object/person.",
            reasonHi = "Wait ke baad hamesha 'for' aata hai jab Kisi vyakti ya vastu ka intazar ho (Wait for me).",
            hindiMeaning = "kripya Mera panch minute intazar karein.",
            ruleTag = "Transitive vs Intransitive"
        ),
        PrepositionErrorCorrectionItem(
            id = "err_3",
            wrongSentence = "Why are you so angry on me?",
            correctSentence = "Why are you so angry with me?",
            errorWord = "on me",
            correctWord = "with me",
            reasonEn = "Hindi speakers often translate 'mujh par gussa' as 'angry on'. In English, you are 'angry with (or at) a person', never 'on'.",
            reasonHi = "Hindi mein 'mujh par' ka anuvad 'on me' nahi hota. Kisi vyakti se narazgee ke liye 'angry with me' bolte hain.",
            hindiMeaning = "Tum mujhse itne naraz kyon ho?",
            ruleTag = "Hindi Translation Trap"
        ),
        PrepositionErrorCorrectionItem(
            id = "err_4",
            wrongSentence = "She has been married with a doctor for 5 years.",
            correctSentence = "She has been married to a doctor for 5 years.",
            errorWord = "with",
            correctWord = "to",
            reasonEn = "In English, marital connection uses 'married to someone', never 'married with'.",
            reasonHi = "shadee ke sanbandh ke liye 'married to' bola jaata hai, 'married with' galat hai.",
            hindiMeaning = "Uski shadee ek doctor se huee hai.",
            ruleTag = "Relationship Fixed Phrase"
        ),
        PrepositionErrorCorrectionItem(
            id = "err_5",
            wrongSentence = "Let's discuss about the new project proposal.",
            correctSentence = "Let's discuss the new project proposal.",
            errorWord = "about",
            correctWord = "(no preposition)",
            reasonEn = "The verb 'discuss' already means 'talk about'. Adding 'about' is redundant and incorrect.",
            reasonHi = "Discuss shabd ka arth hi 'talk about' hai, isliye discuss ke baad 'about' nahi lgaya jaata.",
            hindiMeaning = "aaie naye project prastav par charcha karein.",
            ruleTag = "Unnecessary Preposition"
        ),
        PrepositionErrorCorrectionItem(
            id = "err_6",
            wrongSentence = "Hey, listen me carefully!",
            correctSentence = "Hey, listen to me carefully!",
            errorWord = "listen me",
            correctWord = "listen to me",
            reasonEn = "Unlike 'hear' which takes a direct object, 'listen' must always take 'to' before the listener's target.",
            reasonHi = "Listen ke baad hamesha 'to' aata hai (Listen to me / Listen to this).",
            hindiMeaning = "are, Meri baat dhyan se suno!",
            ruleTag = "Missing Preposition"
        ),
        PrepositionErrorCorrectionItem(
            id = "err_7",
            wrongSentence = "I met Rohan in the bus this morning.",
            correctSentence = "I met Rohan on the bus this morning.",
            errorWord = "in the bus",
            correctWord = "on the bus",
            reasonEn = "Large public vehicles where passengers can stand and walk (bus, train, plane, ship) take 'on'. Cars and taxis take 'in'.",
            reasonHi = "bus, train aur plen mein jahan chal-phir sakte hain 'on' lagta hai (on the bus/train). car/taxi mein 'in' lagta hai.",
            hindiMeaning = "Main aaj subah bus mein rohan se mila.",
            ruleTag = "Public Transport Rule"
        ),
        PrepositionErrorCorrectionItem(
            id = "err_8",
            wrongSentence = "I prefer coffee than tea in the morning.",
            correctSentence = "I prefer coffee to tea in the morning.",
            errorWord = "than",
            correctWord = "to",
            reasonEn = "The verb 'prefer' takes the preposition 'to' for comparison (prefer A to B), not 'than'.",
            reasonHi = "Prefer ke saath tulna karne ke liye 'than' nahi balki 'to' ka pryog hota hai (prefer coffee to tea).",
            hindiMeaning = "Mujhe subah chai se jyada coffee pasand hai.",
            ruleTag = "Comparison Preposition"
        )
    )

    // ══════════════════════════════════════════════════════════════════════════
    // 4. MINI CONVERSATIONS (Interactive Spoken Preposition Exchanges)
    // ══════════════════════════════════════════════════════════════════════════
    val miniConversations = listOf(
        PrepositionMiniConversationItem(
            id = "conv_1",
            titleEn = "Meeting at the Metro Station",
            titleHi = "metro station par mulaqat",
            situation = "Calling a friend when arriving at a meetup point",
            speakerA = "Priya",
            speakerAText = "Hey Aman! Where are you? I have already arrived.",
            speakerATextHi = "are aman! Tum kahan ho? Main toh phunch bhi gayi.",
            speakerB = "Aman",
            speakerBWithBlank = "I am waiting for you ___ the customer care desk near Exit 2.",
            speakerBFull = "I am waiting for you at the customer care desk near Exit 2.",
            speakerBTextHi = "Main egzit 2 ke paas kastamar keyar desk par Tumhara intazar kar raha hoon.",
            options = listOf("at", "on", "in"),
            correctOption = "at",
            speakingTipEn = "Use 'at' for precise pinpoint locations inside large public spaces (at the desk, at the counter, at Gate 4).",
            speakingTipHi = "bade steshnon ya mall mein Kisi khas kauntar ya pvoint ke liye 'at' bolen."
        ),
        PrepositionMiniConversationItem(
            id = "conv_2",
            titleEn = "Workplace Project Deadline",
            titleHi = "office mein project dedlain",
            situation = "Discussing urgent deliverable with manager",
            speakerA = "Manager",
            speakerAText = "When will the client presentation deck be completed?",
            speakerATextHi = "klaint prejenteshan dek kab tak taiyar ho jaega?",
            speakerB = "Rahul",
            speakerBWithBlank = "I will share the final slides ___ 3:00 PM today for your review.",
            speakerBFull = "I will share the final slides by 3:00 PM today for your review.",
            speakerBTextHi = "Main Aapke rivyoo ke liye aaj dopahar 3:00 bje tak fainal slaids sheyar kar doonga.",
            options = listOf("by", "until", "for"),
            correctOption = "by",
            speakingTipEn = "When giving a deadline for an action to finish, always say 'by [time]' (not 'until').",
            speakingTipHi = "jab Koi kaam Kisi samay se pehle khatm karke saunpna ho toh 'by' ka pryog karein."
        ),
        PrepositionMiniConversationItem(
            id = "conv_3",
            titleEn = "Sunday Morning Routine",
            titleHi = "rvivar subah ki yojna",
            situation = "Casual weekend chat between roommates",
            speakerA = "Karan",
            speakerAText = "What are your plans for the weekend?",
            speakerATextHi = "veekend par Tumhara kya plan hai?",
            speakerB = "Vikas",
            speakerBWithBlank = "I usually go for a cycling ride ___ Sunday mornings.",
            speakerBFull = "I usually go for a cycling ride on Sunday mornings.",
            speakerBTextHi = "Main aamtaur par rvivar ki subah saikil chlane jaata hoon.",
            options = listOf("on", "in", "at"),
            correctOption = "on",
            speakingTipEn = "Specific days and day-parts (on Sunday mornings, on Friday night) always take 'on'.",
            speakingTipHi = "din aur samay ke hisse (on Sunday morning / on Monday evening) ke liye 'on' lagta hai."
        ),
        PrepositionMiniConversationItem(
            id = "conv_4",
            titleEn = "Finding Lost Car Keys",
            titleHi = "khoee huee car ki chabiyan khojna",
            situation = "Looking for misplaced essentials at home",
            speakerA = "Sneha",
            speakerAText = "Have you seen my car keys anywhere? I'm getting late!",
            speakerATextHi = "kya tumne Meri car ki chabiyan kheen dekhi hain? Mujhe der ho rahi hai!",
            speakerB = "Arjun",
            speakerBWithBlank = "Yes, you left them ___ the dining table next to the vase.",
            speakerBFull = "Yes, you left them on the dining table next to the vase.",
            speakerBTextHi = "haan, tumne Unhein phooldan ke paas khane ki table par chhod diya tha.",
            options = listOf("on", "in", "at"),
            correctOption = "on",
            speakingTipEn = "Objects resting flat on furniture surfaces take 'on the table / on the desk'.",
            speakingTipHi = "table ya desk ki satah par rkhee cheezon ke liye 'on the table' bola jaata hai."
        ),
        PrepositionMiniConversationItem(
            id = "conv_5",
            titleEn = "Interview Preparation",
            titleHi = "intaravyoo ki taiyaree",
            situation = "Talking about confidence in speaking",
            speakerA = "Simran",
            speakerAText = "Are you nervous about your upcoming job interview?",
            speakerATextHi = "kya Tum Apne aane vale job intaravyoo ko lekar narvas ho?",
            speakerB = "Deepak",
            speakerBWithBlank = "Not really, I feel quite confident because I am good ___ problem solving.",
            speakerBFull = "Not really, I feel quite confident because I am good at problem solving.",
            speakerBTextHi = "zyada nahi, Main aatmvishvasee mahsoos kar raha hoon kyunki Main problam solving mein achha hoon.",
            options = listOf("at", "in", "for"),
            correctOption = "at",
            speakingTipEn = "In job interviews and professional bios, always say 'I am good at [skill]'.",
            speakingTipHi = "Apne skils btate samay 'I am good at teamwork / coding' bolen."
        ),
        PrepositionMiniConversationItem(
            id = "conv_6",
            titleEn = "Commute by Public Transport",
            titleHi = "safar mein batcheet",
            situation = "Checking friend's live location",
            speakerA = "Amit",
            speakerAText = "Where are you right now? The movie starts in 20 minutes!",
            speakerATextHi = "Tum abhi kahan ho? film 20 minute mein shuroo ho rahi hai!",
            speakerB = "Sameer",
            speakerBWithBlank = "Don't worry, I am already ___ the train, reaching in 5 minutes.",
            speakerBFull = "Don't worry, I am already on the train, reaching in 5 minutes.",
            speakerBTextHi = "chinta mat karo, Main train mein hoon, 5 minute mein phunch raha hoon.",
            options = listOf("on", "in", "at"),
            correctOption = "on",
            speakingTipEn = "Whenever traveling inside a train, bus, or airplane, say 'I am on the train'.",
            speakingTipHi = "chaltee train, bus ya plen mein hone par hamesha 'on the train/bus' khen."
        )
    )

    // ══════════════════════════════════════════════════════════════════════════
    // 5. 10-QUESTION MIXED REVIEW TEST (Comprehensive Mastery Test)
    // ══════════════════════════════════════════════════════════════════════════
    val mixedReviewQuestions = listOf(
        PrepositionMixedReviewQuestion(
            id = "rev_1",
            questionEn = "1. I have an important team meeting ___ 10:30 AM tomorrow.",
            questionHi = "Meri kal subah 10:30 bje ek zaroori teem meeting hai.",
            options = listOf("at", "on", "in", "by"),
            correctOption = "at",
            explanationEn = "Clock times (e.g. 10:30 AM, 3:00 PM, noon) strictly take 'at'.",
            explanationHi = "ghadi ke samay (clock time) se pehle hamesha 'at' ka pryog kiya jaata hai.",
            ruleCovered = "Time: Specific Clock Time (at)"
        ),
        PrepositionMixedReviewQuestion(
            id = "rev_2",
            questionEn = "2. The notice board is hanging ___ the corridor wall.",
            questionHi = "notis bord koridor ki deewar par tanga huaa hai.",
            options = listOf("on", "in", "at", "to"),
            correctOption = "on",
            explanationEn = "Surfaces such as walls, boards, tables, and screens use 'on'.",
            explanationHi = "deewar, bord, table ya skreen jaisee sathon ke liye 'on' ka pryog hota hai.",
            ruleCovered = "Place: Surface Contact (on)"
        ),
        PrepositionMixedReviewQuestion(
            id = "rev_3",
            questionEn = "3. The manager walked ___ the conference room with the documents.",
            questionHi = "mainejar dastavejon ke saath konphrens room ke andar chla gaya.",
            options = listOf("into", "in", "onto", "at"),
            correctOption = "into",
            explanationEn = "Dynamic movement transitioning from outside to inside takes 'into'.",
            explanationHi = "bahar se andar ki oor gti (motion into an enclosure) darshane ke liye 'into' aata hai.",
            ruleCovered = "Movement: Enclosure (into)"
        ),
        PrepositionMixedReviewQuestion(
            id = "rev_4",
            questionEn = "4. Don't forget to listen ___ the recorded audio lecture tonight.",
            questionHi = "aaj raat rikorded odiyo lekchar dhyan se sunna mat bhoolna.",
            options = listOf("to", "for", "with", "at"),
            correctOption = "to",
            explanationEn = "'Listen' is a fixed verb pairing that requires 'to' when directed at an audio/speaker.",
            explanationHi = "'Listen' kriya ke baad hamesha 'to' aata hai (listen to the lecture).",
            ruleCovered = "Fixed Collocation: listen to"
        ),
        PrepositionMixedReviewQuestion(
            id = "rev_5",
            questionEn = "5. Please make sure the project report is submitted ___ Friday evening.",
            questionHi = "kripya sunishchit karein ki project riport shukrvar shaam tak jma ho jae.",
            options = listOf("by", "until", "for", "in"),
            correctOption = "by",
            explanationEn = "'By' sets an absolute deadline meaning 'at or before that specified time'.",
            explanationHi = "dedlain ya antim samay seema darshane ke liye 'by' (tak / Us-se pehle) lgate hain.",
            ruleCovered = "Time: Deadline (by)"
        ),
        PrepositionMixedReviewQuestion(
            id = "rev_6",
            questionEn = "6. Anjali is exceptionally talented and very good ___ playing the guitar.",
            questionHi = "anjli behad prtibhashalee hai aur gitar bjane mein bohot achhi hai.",
            options = listOf("at", "in", "with", "for"),
            correctOption = "at",
            explanationEn = "Adjectives denoting proficiency (good at, brilliant at, bad at) always take 'at'.",
            explanationHi = "Kisi bhi kla, hunar ya khel mein nipunta ke liye 'good at' ka pryog hota hai.",
            ruleCovered = "Adjective: Ability & Skill (good at)"
        ),
        PrepositionMixedReviewQuestion(
            id = "rev_7",
            questionEn = "7. Many tech startups have their main headquarters ___ Bengaluru.",
            questionHi = "kaee tek startaaps ke mukhy mukhyalay bengluru mein hain.",
            options = listOf("in", "at", "on", "to"),
            correctOption = "in",
            explanationEn = "Cities, states, and countries are geographic regions and take 'in'.",
            explanationHi = "shahron, rajyon aur deshon ke naam se pehle 'in' ka pryog hota hai (in Bengaluru).",
            ruleCovered = "Place: Cities & Countries (in)"
        ),
        PrepositionMixedReviewQuestion(
            id = "rev_8",
            questionEn = "8. We have been practicing this dance choreography ___ three weeks.",
            questionHi = "Hum teen hafton se is dans koriyographee ka abhyas kar rahe hain.",
            options = listOf("for", "since", "from", "during"),
            correctOption = "for",
            explanationEn = "A duration of time (three weeks, 10 days, 2 hours) requires 'for'.",
            explanationHi = "samay ki kul avdhi (period of time) ke liye 'for' ka pryog kiya jaata hai.",
            ruleCovered = "Time: Duration (for vs since)"
        ),
        PrepositionMixedReviewQuestion(
            id = "rev_9",
            questionEn = "9. I was reading a book while traveling ___ the express train.",
            questionHi = "Main eksapres train mein safar karte hue ek kitab padh raha tha.",
            options = listOf("on", "in", "at", "by"),
            correctOption = "on",
            explanationEn = "Large transit vehicles with passenger walkways (train, bus, plane) take 'on'.",
            explanationHi = "train, bus ya hvaee jhaz mein svar hone ke liye 'on the train/bus' ka pryog hota hai.",
            ruleCovered = "Transport: Boarding (on the train)"
        ),
        PrepositionMixedReviewQuestion(
            id = "rev_10",
            questionEn = "10. Your parents must be extremely proud ___ your outstanding success!",
            questionHi = "Aapke mata-pita ko Aapki shandar saphalta par bohot garv hoga!",
            options = listOf("of", "for", "with", "about"),
            correctOption = "of",
            explanationEn = "The emotional adjective 'proud' pairs with 'of' (proud of someone/something).",
            explanationHi = "'Proud' shabd ke baad hamesha 'of' aata hai (proud of your success).",
            ruleCovered = "Adjective: Emotion / Feeling (proud of)"
        )
    )
}
