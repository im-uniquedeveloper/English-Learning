package com.example.englishapp.data

data class SituationalPlaceItem(
    val id: String,
    val category: String, // Home, Room, Office, Street, Shops, Directions
    val categoryHi: String,
    val locationTitle: String,
    val locationTitleHi: String,
    val preposition: String,
    val sentenceEn: String,
    val sentenceHi: String,
    val spokenContext: String,
    val whyThisPrep: String
)

data class TimeInActionItem(
    val id: String,
    val preposition: String,
    val usageType: String,
    val usageTypeHi: String,
    val sentenceEn: String,
    val sentenceHi: String,
    val dailyScenario: String,
    val speakingTip: String
)

data class MovementTravelItem(
    val id: String,
    val preposition: String,
    val movementType: String,
    val movementTypeHi: String,
    val sentenceEn: String,
    val sentenceHi: String,
    val travelContext: String,
    val visualClue: String
)

data class PeopleThingsItem(
    val id: String,
    val preposition: String,
    val relationshipType: String, // Friends & Family, Shopping & Gifts, Conversations, Food & Items
    val relationshipTypeHi: String,
    val sentenceEn: String,
    val sentenceHi: String,
    val realLifeContext: String,
    val keyTakeaway: String
)

data class SpokenCollocationItem(
    val id: String,
    val phrase: String,
    val hindiMeaning: String,
    val wrongHabit: String,
    val correctSentenceEn: String,
    val sentenceHi: String,
    val spokenTip: String
)

data class RealLifeSituationItem(
    val id: String,
    val situationTheme: String, // Home, Work, Shopping, Travel, Restaurant, Daily Routine
    val situationThemeHi: String,
    val iconTag: String,
    val sentences: List<PrepositionExample>,
    val practicalTip: String,
    val practicalTipHi: String
)

data class DialogueLine(
    val speaker: String,
    val textEn: String,
    val textHi: String,
    val highlightedPrepositions: List<String>
)

data class MiniConversationItem(
    val id: String,
    val scenarioTitle: String,
    val scenarioTitleHi: String,
    val contextTag: String,
    val dialogueLines: List<DialogueLine>,
    val learningFocus: String
)

object PrepositionsPartBData {

    // ══════════════════════════════════════════════════════════════════════════
    // SECTION 1: SITUATIONAL PLACES & LOCATIONS
    // (Home, Room, Office, Street, Shops, Directions)
    // ══════════════════════════════════════════════════════════════════════════
    val situationalPlaceItems = listOf(
        // Home
        SituationalPlaceItem(
            id = "sp_home_1",
            category = "Home",
            categoryHi = "ghar par",
            locationTitle = "In the Kitchen",
            locationTitleHi = "rasoi mein",
            preposition = "in",
            sentenceEn = "Mom is preparing tea in the kitchen.",
            sentenceHi = "mammee rasoi mein chai bna rahi hain.",
            spokenContext = "Telling someone where a family member is",
            whyThisPrep = "Use 'in' because a kitchen is an enclosed room."
        ),
        SituationalPlaceItem(
            id = "sp_home_2",
            category = "Home",
            categoryHi = "ghar par",
            locationTitle = "On the Balcony",
            locationTitleHi = "balaknee mein/par",
            preposition = "on",
            sentenceEn = "I like to read newspapers on the balcony.",
            sentenceHi = "Mujhe balaknee mein baithakar akhbar padhna pasand hai.",
            spokenContext = "Relaxing at home",
            whyThisPrep = "Use 'on' for open platforms like balconies and terraces."
        ),
        SituationalPlaceItem(
            id = "sp_home_3",
            category = "Home",
            categoryHi = "ghar par",
            locationTitle = "Behind the Door",
            locationTitleHi = "darvaze ke peeche",
            preposition = "behind",
            sentenceEn = "The umbrella is hanging behind the main door.",
            sentenceHi = "chhata mukhy darvaze ke peeche tanga huaa hai.",
            spokenContext = "Finding misplaced household items",
            whyThisPrep = "'Behind' indicates the rear side of the door."
        ),

        // Room
        SituationalPlaceItem(
            id = "sp_room_1",
            category = "Room",
            categoryHi = "kamre mein",
            locationTitle = "On My Desk",
            locationTitleHi = "table par",
            preposition = "on",
            sentenceEn = "Your laptop charger is lying on the study desk.",
            sentenceHi = "Tumhara laptop charjar stdee desk par pada hai.",
            spokenContext = "Locating everyday electronics",
            whyThisPrep = "Use 'on' because the charger is resting on the flat surface."
        ),
        SituationalPlaceItem(
            id = "sp_room_2",
            category = "Room",
            categoryHi = "kamre mein",
            locationTitle = "In the Drawer",
            locationTitleHi = "draz ke andar",
            preposition = "in",
            sentenceEn = "I keep my passport safely in the top drawer.",
            sentenceHi = "Main Apna pasport sabse upar valee draz mein surakshit rakhta hoon.",
            spokenContext = "Storing documents",
            whyThisPrep = "'In' specifies containment inside an enclosed compartment."
        ),
        SituationalPlaceItem(
            id = "sp_room_3",
            category = "Room",
            categoryHi = "kamre mein",
            locationTitle = "Between the Cushions",
            locationTitleHi = "kushnon ke beech",
            preposition = "between",
            sentenceEn = "The TV remote fell between the sofa cushions.",
            sentenceHi = "teevee ka rimot sophe ke kushnon ke beech mein gir gaya.",
            spokenContext = "Searching for the TV remote",
            whyThisPrep = "Use 'between' for the gap separating two items."
        ),

        // Office
        SituationalPlaceItem(
            id = "sp_off_1",
            category = "Office",
            categoryHi = "daftar mein",
            locationTitle = "At My Desk",
            locationTitleHi = "Apni seet/desk par",
            preposition = "at",
            sentenceEn = "I'll be at my desk if you need any help.",
            sentenceHi = "agar Aapko Koi madad chahiye toh Main Apni desk par hi hoon.",
            spokenContext = "Offering availability to a colleague",
            whyThisPrep = "'At' defines your specific workstation/point."
        ),
        SituationalPlaceItem(
            id = "sp_off_2",
            category = "Office",
            categoryHi = "daftar mein",
            locationTitle = "In Conference Room B",
            locationTitleHi = "konphrens room mein",
            preposition = "in",
            sentenceEn = "The team presentation is in Conference Room B.",
            sentenceHi = "teem ki prejenteshan konphrens room B mein hai.",
            spokenContext = "Directing to a meeting location",
            whyThisPrep = "Use 'in' for specific conference rooms and meeting cabins."
        ),
        SituationalPlaceItem(
            id = "sp_off_3",
            category = "Office",
            categoryHi = "daftar mein",
            locationTitle = "In Front of the Elevator",
            locationTitleHi = "lipht ke theek saamne",
            preposition = "in front of",
            sentenceEn = "Let's assemble in front of the elevator on the 3rd floor.",
            sentenceHi = "chlo teesri manzil par lipht ke saamne ikattha hote hain.",
            spokenContext = "Meeting teammates for lunch",
            whyThisPrep = "'In front of' points directly ahead of the elevator doors."
        ),

        // Street & Road
        SituationalPlaceItem(
            id = "sp_str_1",
            category = "Street",
            categoryHi = "sadak par",
            locationTitle = "On MG Road",
            locationTitleHi = "em.ji. road par",
            preposition = "on",
            sentenceEn = "There is heavy evening traffic on MG Road.",
            sentenceHi = "em.ji. road par shaam ko bharee traifik rehta hai.",
            spokenContext = "Giving real-time traffic updates",
            whyThisPrep = "Use 'on' with street and road names (on Main Street, on Park Avenue)."
        ),
        SituationalPlaceItem(
            id = "sp_str_2",
            category = "Street",
            categoryHi = "sadak par",
            locationTitle = "At the Traffic Signal",
            locationTitleHi = "traifik signal par",
            preposition = "at",
            sentenceEn = "Take a sharp right turn at the second traffic signal.",
            sentenceHi = "doosre traifik signal par turant daen muden.",
            spokenContext = "Guiding a driver / cab",
            whyThisPrep = "'At' marks a pinpoint junction or landmark."
        ),
        SituationalPlaceItem(
            id = "sp_str_3",
            category = "Street",
            categoryHi = "sadak par",
            locationTitle = "At the Bus Stop",
            locationTitleHi = "bus stop par",
            preposition = "at",
            sentenceEn = "A crowd is waiting patiently at the bus stop.",
            sentenceHi = "bus stop par bheed dhairypoorvak intazar kar rahi hai.",
            spokenContext = "Public transport waiting",
            whyThisPrep = "'At' is standard for functional transit points (at the station, at the stop)."
        ),

        // Shops & Markets
        SituationalPlaceItem(
            id = "sp_shop_1",
            category = "Shops",
            categoryHi = "dukanen aur bazar",
            locationTitle = "In the Supermarket",
            locationTitleHi = "suparmarket mein",
            preposition = "in",
            sentenceEn = "I'm in the supermarket buying fresh vegetables.",
            sentenceHi = "Main suparmarket mein tazee sabziyan khreed raha hoon.",
            spokenContext = "Answering a phone call while shopping",
            whyThisPrep = "'In' refers to being inside the shopping store."
        ),
        SituationalPlaceItem(
            id = "sp_shop_2",
            category = "Shops",
            categoryHi = "dukanen aur bazar",
            locationTitle = "At the Billing Counter",
            locationTitleHi = "biling kauntar par",
            preposition = "at",
            sentenceEn = "Please pay for your items at the billing counter.",
            sentenceHi = "kripya Apne saman ka bhugtan biling kauntar par karein.",
            spokenContext = "Store cashier instructions",
            whyThisPrep = "'At' indicates the exact service station in the shop."
        ),
        SituationalPlaceItem(
            id = "sp_shop_3",
            category = "Shops",
            categoryHi = "dukanen aur bazar",
            locationTitle = "Next to the Bakery",
            locationTitleHi = "bekree ke theek bagal mein",
            preposition = "next to",
            sentenceEn = "The organic juice stall is next to the bakery.",
            sentenceHi = "orgenik joos ka stol bekree ke theek bagal mein hai.",
            spokenContext = "Finding a specific shop",
            whyThisPrep = "'Next to' signifies side-by-side positioning."
        ),

        // Directions
        SituationalPlaceItem(
            id = "sp_dir_1",
            category = "Directions",
            categoryHi = "raasta aur disha",
            locationTitle = "Opposite the Metro Station",
            locationTitleHi = "metro station ke theek saamne (par)",
            preposition = "opposite",
            sentenceEn = "Our branch office is located right opposite the metro station.",
            sentenceHi = "Hamara shakha karyalay theek metro station ke saamne sthit hai.",
            spokenContext = "Guiding a visitor to your office",
            whyThisPrep = "'Opposite' means facing directly across the road."
        ),
        SituationalPlaceItem(
            id = "sp_dir_2",
            category = "Directions",
            categoryHi = "raasta aur disha",
            locationTitle = "Between the Bank and Clinic",
            locationTitleHi = "bank aur kleenik ke beech mein",
            preposition = "between",
            sentenceEn = "The stationery shop is situated between the bank and the dental clinic.",
            sentenceHi = "steshanree ki dukaan bank aur dental kleenik ke beech mein sthit hai.",
            spokenContext = "Explaining precise street directions",
            whyThisPrep = "'Between' specifies position flanked by two known landmarks."
        ),
        SituationalPlaceItem(
            id = "sp_dir_3",
            category = "Directions",
            categoryHi = "raasta aur disha",
            locationTitle = "Near the City Hospital",
            locationTitleHi = "sitee hospital ke nazdeek",
            preposition = "near",
            sentenceEn = "You will find convenient parking near the city hospital.",
            sentenceHi = "Aapko sitee hospital ke paas suvidhajanak parking mil jaegee.",
            spokenContext = "Finding parking near a landmark",
            whyThisPrep = "'Near' denotes close vicinity without requiring exact contact."
        )
    )

    // ══════════════════════════════════════════════════════════════════════════
    // SECTION 2: DAILY TIME IN ACTION (at, on, in, before, after, until, by)
    // ══════════════════════════════════════════════════════════════════════════
    val timeInActionItems = listOf(
        TimeInActionItem(
            id = "time_at_1",
            preposition = "at",
            usageType = "Exact Clock Time",
            usageTypeHi = "ghadi ka nishchit samay",
            sentenceEn = "Our morning team standup is at 9:30 AM sharp.",
            sentenceHi = "Hamari subah ki teem meeting theek 9:30 bje hotee hai.",
            dailyScenario = "Daily office schedule",
            speakingTip = "Always use 'at' with hours (at 7 AM, at 2:15 PM, at noon)."
        ),
        TimeInActionItem(
            id = "time_at_2",
            preposition = "at",
            usageType = "Night & Meal Times",
            usageTypeHi = "raat aur bhojan ka samay",
            sentenceEn = "I rarely drink coffee at night.",
            sentenceHi = "Main raat mein shayad hi kabhi coffee peeta hoon.",
            dailyScenario = "Personal lifestyle habit",
            speakingTip = "Notice: 'in the morning' vs 'at night' (special exception in English)."
        ),
        TimeInActionItem(
            id = "time_on_1",
            preposition = "on",
            usageType = "Days of the Week",
            usageTypeHi = "saptah ke din",
            sentenceEn = "Let's catch up over coffee on Saturday afternoon.",
            sentenceHi = "chlo shnivar dopahar ko coffee par milte hain.",
            dailyScenario = "Making weekend plans with friends",
            speakingTip = "Use 'on' for any day (on Monday, on Wednesday evening)."
        ),
        TimeInActionItem(
            id = "time_on_2",
            preposition = "on",
            usageType = "Specific Dates & Festivals",
            usageTypeHi = "tareekhen aur vishesh din",
            sentenceEn = "My sister is arriving on 24th October.",
            sentenceHi = "Meri behen 24 aktoobar ko aa rahi hai.",
            dailyScenario = "Family arrival dates",
            speakingTip = "Dates take 'on' (on Diwali day, on my birthday, on July 10th)."
        ),
        TimeInActionItem(
            id = "time_in_1",
            preposition = "in",
            usageType = "Parts of the Day & Months",
            usageTypeHi = "din ke hisse aur mheene",
            sentenceEn = "I prefer going for a brisk walk in the evening.",
            sentenceHi = "Main shaam ko tez tahalne jaana pasand karta hoon.",
            dailyScenario = "Evening fitness routine",
            speakingTip = "Use 'in' for long blocks: in the morning, in the afternoon, in the evening, in August."
        ),
        TimeInActionItem(
            id = "time_in_2",
            preposition = "in",
            usageType = "Future Time Duration",
            usageTypeHi = "itne samay ke bheetar",
            sentenceEn = "The delivery boy will reach your address in 15 minutes.",
            sentenceHi = "dileevree boy 15 minute mein Aapke pte par phunch jaega.",
            dailyScenario = "Food delivery tracking",
            speakingTip = "'In 10 minutes' means within/after 10 minutes from now."
        ),
        TimeInActionItem(
            id = "time_before_1",
            preposition = "before",
            usageType = "Prior to Event/Action",
            usageTypeHi = "Kisi kaam ya samay se pehle",
            sentenceEn = "Make sure to lock all windows before leaving the flat.",
            sentenceHi = "phlait se nikalne se pehle Sabhi khidkiyan band karna sunishchit karein.",
            dailyScenario = "Leaving home checklist",
            speakingTip = "Can be followed by a noun ('before lunch') or verb-ing ('before leaving')."
        ),
        TimeInActionItem(
            id = "time_after_1",
            preposition = "after",
            usageType = "Following an Event",
            usageTypeHi = "Kisi kaam ya samay ke baad",
            sentenceEn = "We can review the client contract after office hours.",
            sentenceHi = "Hum office ke ghanton ke baad klaint kontraikt ki smeeksha kar sakte hain.",
            dailyScenario = "Post-work discussions",
            speakingTip = "Common pairings: after breakfast, after 6 PM, after finishing the task."
        ),
        TimeInActionItem(
            id = "time_until_1",
            preposition = "until / till",
            usageType = "Duration Continuing Up To",
            usageTypeHi = "samay jaree rehne ki seema",
            sentenceEn = "Please wait here until the rain stops completely.",
            sentenceHi = "kripya baarish pooree tarah rukne tak yheen intazar karein.",
            dailyScenario = "Waiting out the rain",
            speakingTip = "'Until' means the action continues uninterrupted right up to that moment."
        ),
        TimeInActionItem(
            id = "time_by_1",
            preposition = "by",
            usageType = "Deadline / Latest Finish Time",
            usageTypeHi = "antim samay seema (dedlain)",
            sentenceEn = "Please email me your signed documents by 5:00 PM today.",
            sentenceHi = "kripya aaj shaam 5:00 bje tak Apne hastakshrit dastavez Mujhe email kar den.",
            dailyScenario = "Professional document submission",
            speakingTip = "'By 5 PM' means at 5 PM or ANY time before 5 PM (not later than 5 PM)."
        )
    )

    // ══════════════════════════════════════════════════════════════════════════
    // SECTION 3: MOVEMENT & TRAVEL IN ACTION (Roads, Commute & Travel)
    // ══════════════════════════════════════════════════════════════════════════
    val movementTravelItems = listOf(
        MovementTravelItem(
            id = "mov_to_1",
            preposition = "to",
            movementType = "Heading to Destination",
            movementTypeHi = "manzil ki oor jaana",
            sentenceEn = "I take the express metro to work every morning.",
            sentenceHi = "Main har subah kaam par jaane ke liye eksapres metro leta hoon.",
            travelContext = "Daily morning commute",
            visualClue = "Person ───▶ Office (Destination)"
        ),
        MovementTravelItem(
            id = "mov_from_1",
            preposition = "from",
            movementType = "Origin & Starting Point",
            movementTypeHi = "jahan se safar shuroo huaa",
            sentenceEn = "The cab took 40 minutes from the airport to our hotel.",
            sentenceHi = "airport se Hamare hotal tak kaib ko 40 minute lge.",
            travelContext = "Airport arrival trip",
            visualClue = "Airport (Start) ───▶ Hotel"
        ),
        MovementTravelItem(
            id = "mov_into_1",
            preposition = "into",
            movementType = "Entering Inside (Movement)",
            movementTypeHi = "andar prvesh karne ki gti",
            sentenceEn = "Passengers quickly rushed into the metro coach when the doors opened.",
            sentenceHi = "darvaze khulte hi yatree tezee se metro koch ke andar chle gaye.",
            travelContext = "Boarding a crowded train",
            visualClue = "Platform ──(moves inside)──▶ Metro Coach"
        ),
        MovementTravelItem(
            id = "mov_out_1",
            preposition = "out of",
            movementType = "Exiting Outside (Movement)",
            movementTypeHi = "andar se bahar nikalne ki gti",
            sentenceEn = "Please step out of the cab carefully on the left side.",
            sentenceHi = "kripya baeen oor savdhanee se kaib se bahar niklen.",
            travelContext = "Getting out of a taxi",
            visualClue = "Inside Cab ──(exits)──▶ Sidewalk"
        ),
        MovementTravelItem(
            id = "mov_across_1",
            preposition = "across",
            movementType = "Crossing 2D Surface/Road",
            movementTypeHi = "sadak ya nadi ke us par jaana",
            sentenceEn = "Always look both ways before walking across the busy street.",
            sentenceHi = "vyast sadak ko par karne se pehle hamesha dono taraf dekhen.",
            travelContext = "Road crossing safety",
            visualClue = "Side A ════(Walks across road)════ Side B"
        ),
        MovementTravelItem(
            id = "mov_through_1",
            preposition = "through",
            movementType = "Passing 3D Volume/Tunnel",
            movementTypeHi = "surang ya bheed ke beech se nikalna",
            sentenceEn = "The expressway goes smoothly through a mountain tunnel.",
            sentenceHi = "eksapresve phadee surang ke beech se hokar aasanee se guzarta hai.",
            travelContext = "Highway mountain drive",
            visualClue = "Enter Tunnel ───[Passes Through]───▶ Exit Tunnel"
        ),
        MovementTravelItem(
            id = "mov_towards_1",
            preposition = "towards",
            movementType = "Heading in the Direction of",
            movementTypeHi = "Kisi disha ki taraf badhna",
            sentenceEn = "Follow the signboards and walk towards Platform 3.",
            sentenceHi = "sainbord dekhakar pletaform 3 ki disha mein aage badhen.",
            travelContext = "Finding platform at railway station",
            visualClue = "Walking ──▶ ──▶ (Direction of Platform 3)"
        )
    )

    // ══════════════════════════════════════════════════════════════════════════
    // SECTION 4: PEOPLE & THINGS (Friends, Family, Shopping & Food)
    // ══════════════════════════════════════════════════════════════════════════
    val peopleThingsItems = listOf(
        // WITH
        PeopleThingsItem(
            id = "pt_with_1",
            preposition = "with",
            relationshipType = "Friends & Family",
            relationshipTypeHi = "dost aur parivaar",
            sentenceEn = "I'm going to watch a movie with my college friends.",
            sentenceHi = "Main Apne college ke doston ke saath movie dekhne jaa raha hoon.",
            realLifeContext = "Weekend cinema plan",
            keyTakeaway = "Use 'with' when accompanied by someone."
        ),
        PeopleThingsItem(
            id = "pt_with_2",
            preposition = "with",
            relationshipType = "Payment & Tools",
            relationshipTypeHi = "bhugtan ka sadhan v auzar",
            sentenceEn = "Can I pay with UPI or a credit card?",
            sentenceHi = "kya Main yoopeeaaee ya kredit kard se bhugtan kar sakta hoon?",
            realLifeContext = "Billing at a retail shop",
            keyTakeaway = "Use 'with' for instruments or modes of transaction."
        ),

        // FOR
        PeopleThingsItem(
            id = "pt_for_1",
            preposition = "for",
            relationshipType = "Shopping & Gifts",
            relationshipTypeHi = "shoping aur tohafe",
            sentenceEn = "I bought this warm jacket for my father.",
            sentenceHi = "mainne Yeh garam jaiket Apne pita ji ke liye khreedee hai.",
            realLifeContext = "Winter shopping gift",
            keyTakeaway = "Use 'for' to indicate the intended beneficiary/receiver."
        ),
        PeopleThingsItem(
            id = "pt_for_2",
            preposition = "for",
            relationshipType = "Purpose & Reason",
            relationshipTypeHi = "uddeshy aur kaaran",
            sentenceEn = "We booked a table for four people at 8:00 PM.",
            sentenceHi = "hamne raat 8:00 bje chaar logon ke liye table buk ki hai.",
            realLifeContext = "Restaurant table reservation",
            keyTakeaway = "Use 'for' to state the exact purpose or count."
        ),

        // ABOUT
        PeopleThingsItem(
            id = "pt_about_1",
            preposition = "about",
            relationshipType = "Conversations & Plans",
            relationshipTypeHi = "batcheet aur yojnaen",
            sentenceEn = "We were just talking about our upcoming trip to Manali.",
            sentenceHi = "Hum abhi Apni aagamee mnalee trip ke baare mein hi baat kar rahe the.",
            realLifeContext = "Casual chat among friends",
            keyTakeaway = "Use 'about' to introduce the topic or subject matter."
        ),
        PeopleThingsItem(
            id = "pt_about_2",
            preposition = "about",
            relationshipType = "Feelings & Concerns",
            relationshipTypeHi = "bhavnaen aur chinta",
            sentenceEn = "Don't worry about the bill, it's my treat today!",
            sentenceHi = "bil ki chinta mat karo, aaj Meri taraf se treet hai!",
            realLifeContext = "Treating a friend at a cafe",
            keyTakeaway = "Pair 'worry about', 'excited about', 'nervous about'."
        ),

        // OF
        PeopleThingsItem(
            id = "pt_of_1",
            preposition = "of",
            relationshipType = "Food, Drinks & Quantity",
            relationshipTypeHi = "khan-pan aur matra",
            sentenceEn = "Could you please bring a bottle of mineral water?",
            sentenceHi = "kya Aap kripya minaral vatar ki ek botal la sakte hain?",
            realLifeContext = "Ordering drinks at a dining table",
            keyTakeaway = "Use 'of' for units of measurement (a cup of tea, a slice of cake)."
        ),
        PeopleThingsItem(
            id = "pt_of_2",
            preposition = "of",
            relationshipType = "Shopping & Clothing",
            relationshipTypeHi = "shoping aur kapde",
            sentenceEn = "I want to try on this pair of running shoes.",
            sentenceHi = "Main rning shooz ki Yeh jodee pahanakar dekhna chahta hoon.",
            realLifeContext = "Shoe store trial",
            keyTakeaway = "Use 'a pair of shoes / glasses / pants'."
        )
    )

    // ══════════════════════════════════════════════════════════════════════════
    // SECTION 5: COMMON SPEAKING COLLOCATIONS & FIXED PHRASES
    // ══════════════════════════════════════════════════════════════════════════
    val spokenCollocations = listOf(
        SpokenCollocationItem(
            id = "col_1",
            phrase = "wait for me",
            hindiMeaning = "Mera intazar karna",
            wrongHabit = "❌ \"Please wait me at the gate.\"",
            correctSentenceEn = "Please wait for me at the entrance gate.",
            sentenceHi = "kripya prvesh dvar par Mera intazar karein.",
            spokenTip = "English requires 'FOR' after wait. Say: 'Wait for me', 'Waiting for the bus'."
        ),
        SpokenCollocationItem(
            id = "col_2",
            phrase = "listen to me",
            hindiMeaning = "Meri baat dhyan se sunna",
            wrongHabit = "❌ \"Why are you not listening me?\"",
            correctSentenceEn = "Please listen to me carefully for one minute.",
            sentenceHi = "kripya ek minute ke liye Meri baat dhyan se sunein.",
            spokenTip = "Never omit 'TO'. Say: 'Listen to music', 'Listen to your parents'."
        ),
        SpokenCollocationItem(
            id = "col_3",
            phrase = "talk to / speak to",
            hindiMeaning = "Kisi se batcheet karna",
            wrongHabit = "❌ \"I will talk him tomorrow.\"",
            correctSentenceEn = "I need to talk to the store manager regarding this refund.",
            sentenceHi = "Mujhe is riphand ke sanbandh mein stor mainejar se baat karnee hai.",
            spokenTip = "Use 'talk to someone' (or 'talk with someone') to indicate the recipient."
        ),
        SpokenCollocationItem(
            id = "col_4",
            phrase = "look at",
            hindiMeaning = "Kisi cheez ki taraf dhyan se dekhna",
            wrongHabit = "❌ \"Look this picture on my phone.\"",
            correctSentenceEn = "Look at this amazing sunset over the hills!",
            sentenceHi = "phadiyon ke upar is shandar sooryast ko dekho!",
            spokenTip = "'Look' alone means to seem; 'look AT' means focusing your eyes."
        ),
        SpokenCollocationItem(
            id = "col_5",
            phrase = "ask for",
            hindiMeaning = "Koi cheez ya madad mangna",
            wrongHabit = "❌ \"Did you ask the bill?\"",
            correctSentenceEn = "Excuse me, can we ask for an extra plate?",
            sentenceHi = "maf kijiye, kya Hum ek atirikt plet mang sakte hain?",
            spokenTip = "'Ask someone' = to inquire; 'ask FOR something' = to request an item."
        ),
        SpokenCollocationItem(
            id = "col_6",
            phrase = "good at",
            hindiMeaning = "Kisi kaam mein mahir ya achha hona",
            wrongHabit = "❌ \"She is very good in English speaking.\"",
            correctSentenceEn = "She is exceptionally good at public speaking.",
            sentenceHi = "Woh sarvajnik roop se bolne mein behad achhi hai.",
            spokenTip = "Use 'good AT' for skills/talents: 'good at cooking', 'good at math'."
        ),
        SpokenCollocationItem(
            id = "col_7",
            phrase = "interested in",
            hindiMeaning = "Kisi cheez mein ruchi hona",
            wrongHabit = "❌ \"I am interested for this marketing role.\"",
            correctSentenceEn = "Are you interested in learning Spanish this summer?",
            sentenceHi = "kya Aap is garmi mein Spanish seekhne mein ruchi rakhte hain?",
            spokenTip = "Always 'interested IN', never 'interested for' or 'interested about'."
        ),
        SpokenCollocationItem(
            id = "col_8",
            phrase = "depend on",
            hindiMeaning = "Kisi baat ya pristhiti par nirbhar hona",
            wrongHabit = "❌ \"Our plans depend of the weather.\"",
            correctSentenceEn = "Our weekend plan depends on my office schedule.",
            sentenceHi = "Hamara veekend plan Mere office ke shedyool par nirbhar karta hai.",
            spokenTip = "Always say 'depend ON' (or 'depends on')."
        )
    )

    // ══════════════════════════════════════════════════════════════════════════
    // SECTION 6: REAL-LIFE SITUATIONS
    // (Home, Work, Shopping, Travel, Restaurant, Daily Routine)
    // ══════════════════════════════════════════════════════════════════════════
    val realLifeSituations = listOf(
        RealLifeSituationItem(
            id = "sit_home",
            situationTheme = "Home & Living",
            situationThemeHi = "ghar aur dainik jeevan",
            iconTag = "🏠",
            sentences = listOf(
                PrepositionExample("The keys are on the kitchen counter.", "chabiyan kitchen kauntar par rkhee hain.", "on"),
                PrepositionExample("Mom is relaxing in the living room.", "mammee living room mein aaram kar rahi hain.", "in"),
                PrepositionExample("The broom is behind the door.", "jhadoo darvaze ke peeche hai.", "behind"),
                PrepositionExample("I'll clean the bathroom before taking a bath.", "nhane se pehle Main bathroom saaf kroonga.", "before")
            ),
            practicalTip = "At home, surfaces take 'on' (on the table, on the bed), rooms take 'in' (in my room), and hidden spots take 'behind' or 'under'.",
            practicalTipHi = "ghar mein satah ke liye 'on', kamre ke liye 'in' aur chhupee jagah ke liye 'behind' ya 'under' istemal karein."
        ),
        RealLifeSituationItem(
            id = "sit_work",
            situationTheme = "Work & Office",
            situationThemeHi = "daftar aur kaam",
            iconTag = "💼",
            sentences = listOf(
                PrepositionExample("I am at my desk right now.", "Main abhi Apni desk par hoon.", "at"),
                PrepositionExample("The manager is in a meeting until 4:00 PM.", "mainejar shaam 4:00 bje tak meeting mein hain.", "until"),
                PrepositionExample("Please send the final slides by 5:00 PM.", "kripya shaam 5:00 bje tak antim slaids bhej den.", "by"),
                PrepositionExample("We will discuss this after the presentation.", "Hum prejenteshan ke baad is par charcha krenge.", "after")
            ),
            practicalTip = "In office English, use 'at' for desks/stations, 'in' for meetings/cabins, 'by' for deadlines, and 'until' for ongoing busy hours.",
            practicalTipHi = "office mein desk ke liye 'at', meeting ke liye 'in', dedlain ke liye 'by' aur vyastta ke liye 'until' ka pryog karein."
        ),
        RealLifeSituationItem(
            id = "sit_shopping",
            situationTheme = "Shopping & Mall",
            situationThemeHi = "shoping aur bazar",
            iconTag = "🛍️",
            sentences = listOf(
                PrepositionExample("This new clothing store is on the second floor.", "kapadon ki Yeh nayi dukaan doosri manzil par hai.", "on"),
                PrepositionExample("I bought a gift for my sister's birthday.", "mainne Apni behen ke janmdin ke liye ek uphar khreeda.", "for"),
                PrepositionExample("Can I pay for this with my debit card?", "kya Main Iske liye Apne debit kard se bhugtan kar sakta hoon?", "with"),
                PrepositionExample("The fitting room is next to the cashier.", "trayal room kaishiyar ke theek bagal mein hai.", "next to")
            ),
            practicalTip = "While shopping, floors take 'on' (on the 2nd floor), products take 'pay for', payment modes take 'with', and beneficiaries take 'for'.",
            practicalTipHi = "shoping mein manzil ke liye 'on', saman ke liye 'pay for', pement mod ke liye 'with' aur tohafe ke liye 'for' lgaen."
        ),
        RealLifeSituationItem(
            id = "sit_travel",
            situationTheme = "Travel & Commute",
            situationThemeHi = "safar aur aavagaman",
            iconTag = "🚇",
            sentences = listOf(
                PrepositionExample("I'm waiting for the cab at the pickup point.", "Main pikaap point par kaib ka intazar kar raha hoon.", "at"),
                PrepositionExample("The train is moving towards New Delhi Station.", "train nayi Delhi station ki disha mein badh rahi hai.", "towards"),
                PrepositionExample("Please step into the coach quickly.", "kripya koch ke andar jaldi se kadam rakhein.", "into"),
                PrepositionExample("Walk across the pedestrian bridge to reach Platform 2.", "pletaform 2 par phunchne ke liye paidal pul ko par karein.", "across")
            ),
            practicalTip = "For transit, use 'at' for spots, 'towards' for direction, 'into' for entering vehicles, and 'across' for bridges and roads.",
            practicalTipHi = "safar ke dauran stop ke liye 'at', disha ke liye 'towards', vahan mein chadhne ke liye 'into' aur pul par karne ke liye 'across' bolen."
        ),
        RealLifeSituationItem(
            id = "sit_restaurant",
            situationTheme = "Restaurant & Cafe",
            situationThemeHi = "restran aur coffee shop",
            iconTag = "☕",
            sentences = listOf(
                PrepositionExample("We have a table reserved for four people at 8:00 PM.", "Hamare paas raat 8:00 bje chaar logon ke liye table aarakshit hai.", "for"),
                PrepositionExample("Could we get two cups of masala chai?", "kya Humein do kap msala chai mil sakti hai?", "of"),
                PrepositionExample("Let's sit at the table near the window.", "chlo khidki ke paas valee table par baithte hain.", "near"),
                PrepositionExample("Excuse me, could you ask for the dessert menu?", "maf kijiye, kya Aap dezart menyoo mangva sakte hain?", "for")
            ),
            practicalTip = "At dining places, use 'table for [number]', 'cup of [beverage]', 'near the window/corner', and 'ask for the bill'.",
            practicalTipHi = "khane ki jaghon par 'table for 4', 'cup of tea', 'near the window' aur 'ask for the bill' jaise phrez kaam aate hain."
        ),
        RealLifeSituationItem(
            id = "sit_routine",
            situationTheme = "Daily Routine",
            situationThemeHi = "dainik dinacharya",
            iconTag = "⏰",
            sentences = listOf(
                PrepositionExample("I wake up at 6:30 AM every morning.", "Main har subah 6:30 bje uthta hoon.", "at"),
                PrepositionExample("I read a book in bed before going to sleep.", "sone se pehle Main bistar par kitab padhta hoon.", "before"),
                PrepositionExample("I go for jogging in the park after sunrise.", "Suraj ugne ke baad Main park mein joging ke liye jaata hoon.", "after"),
                PrepositionExample("I'm usually busy until 7:00 PM on weekdays.", "kamkajee dinon mein Main aamtaur par shaam 7:00 bje tak vyast rehta hoon.", "until")
            ),
            practicalTip = "For daily routines, build the structure: Wake up AT (time) -> In the morning -> Before / After (activity) -> Until (evening finish).",
            practicalTipHi = "dinacharya btane ke liye: Wake up AT (samay) -> In the morning -> Before/After (kaam) -> Until (shaam ka samay) ka dhancha apnaen."
        )
    )

    // ══════════════════════════════════════════════════════════════════════════
    // SECTION 7: NATURAL DAILY DIALOGUES (Mini Conversations)
    // ══════════════════════════════════════════════════════════════════════════
    val miniConversations = listOf(
        MiniConversationItem(
            id = "conv_1",
            scenarioTitle = "Meeting & Commute Status",
            scenarioTitleHi = "milne aur raste ki sthiti",
            contextTag = "Commute / Phone Call",
            dialogueLines = listOf(
                DialogueLine("Rohan", "Hey Amit! Where are you right now?", "are amit! Tum abhi kahan ho?", emptyList()),
                DialogueLine("Amit", "I'm waiting at the bus stop on MG Road.", "Main em.ji. road par bus stop par intazar kar raha hoon.", listOf("at", "on")),
                DialogueLine("Rohan", "Are you going to the office today?", "kya Tum aaj office jaa rahe ho?", listOf("to")),
                DialogueLine("Amit", "Yes, I'm on my way. I'll reach there in 15 minutes!", "haan, Main raste mein hoon. Main 15 minute mein wahan phunch jaoonga!", listOf("on", "in"))
            ),
            learningFocus = "'at the bus stop', 'on MG Road', 'going to the office', 'on my way', 'in 15 minutes'."
        ),
        MiniConversationItem(
            id = "conv_2",
            scenarioTitle = "At Home: Finding Lost Keys",
            scenarioTitleHi = "ghar par: khoee huee chabiyan dhoondhna",
            contextTag = "Living Room Chat",
            dialogueLines = listOf(
                DialogueLine("Priya", "Rahul, have you seen my car keys anywhere?", "rahul, kya tumne Meri car ki chabiyan kheen dekhi hain?", emptyList()),
                DialogueLine("Rahul", "Look on the dining table, next to your laptop.", "daining table par dekho, Tumhare laptop ke theek bagal mein.", listOf("on", "next to")),
                DialogueLine("Priya", "I checked there. They're not on the table.", "mainne wahan dekha. Ve table par nahi hain.", listOf("on")),
                DialogueLine("Rahul", "Wait, check inside your handbag behind the sofa!", "ruko, sophe ke peeche Apne haindbaig ke andar chek karo!", listOf("inside", "behind"))
            ),
            learningFocus = "'on the dining table', 'next to your laptop', 'behind the sofa'."
        ),
        MiniConversationItem(
            id = "conv_3",
            scenarioTitle = "Cafe Ordering & Preferences",
            scenarioTitleHi = "kaife mein ordar aur pasand",
            contextTag = "Coffee Shop",
            dialogueLines = listOf(
                DialogueLine("Waiter", "Welcome! What can I get for you today?", "svagat hai! aaj Main Aapke liye kya la sakta hoon?", listOf("for")),
                DialogueLine("Customer", "Could you bring a cup of cappuccino for me and green tea for my friend?", "kya Aap Mere liye ek kap kaipucheeno aur Mere dost ke liye green tee la sakte hain?", listOf("of", "for", "for")),
                DialogueLine("Waiter", "Sure! Would you like to sit at the table near the garden?", "zaroor! kya Aap bgeeche ke paas valee table par baithna chahenge?", listOf("at", "near")),
                DialogueLine("Customer", "Yes, please. We'll pay with credit card after the drinks.", "haan, kripya. Hum drinks ke baad kredit kard se bhugtan krenge.", listOf("with", "after"))
            ),
            learningFocus = "'for you', 'cup of cappuccino', 'for my friend', 'at the table', 'near the garden', 'pay with card', 'after the drinks'."
        ),
        MiniConversationItem(
            id = "conv_4",
            scenarioTitle = "Office Work & Urgent Deadlines",
            scenarioTitleHi = "daftar ka kaam aur dedlain",
            contextTag = "Workplace Discussion",
            dialogueLines = listOf(
                DialogueLine("Manager", "Neha, can you finish the quarterly report by 4:00 PM today?", "neha, kya Aap aaj shaam 4:00 bje tak timahee riport pooree kar sakti hain?", listOf("by")),
                DialogueLine("Neha", "I'm working on it right now. I'll email it to you before lunch!", "Main abhi isee par kaam kar rahi hoon. Main lunch se pehle Aapko Yeh email kar doongee!", listOf("on", "to", "before")),
                DialogueLine("Manager", "Great! We have an executive meeting in Conference Room A at 4:30.", "bohot badhiya! 4:30 bje konphrens room A mein Hamari ek karykaree baithak hai.", listOf("in", "at")),
                DialogueLine("Neha", "Understood. I will wait for you in the lobby before the meeting starts.", "samajh gayi. meeting shuroo hone se pehle Main lobee mein Aapka intazar kroongee.", listOf("for", "in", "before"))
            ),
            learningFocus = "'by 4:00 PM', 'working on it', 'send to you', 'before lunch', 'in Conference Room A', 'at 4:30', 'wait for you in the lobby'."
        ),
        MiniConversationItem(
            id = "conv_5",
            scenarioTitle = "Asking Directions on the Street",
            scenarioTitleHi = "sadak par raasta poochna",
            contextTag = "City Street Directions",
            dialogueLines = listOf(
                DialogueLine("Tourist", "Excuse me! How do I get to the nearest pharmacy?", "maf kijiye! Mujhe nazdeekee medikal stor kaise milega?", listOf("to")),
                DialogueLine("Local Citizen", "Walk across the road and go into the market lane opposite the metro exit.", "sadak par karein aur metro nikas ke theek saamne valee bazar ki glee mein jaen.", listOf("across", "into", "opposite")),
                DialogueLine("Tourist", "Is it far from here?", "kya Yeh yahan se bohot door hai?", listOf("from")),
                DialogueLine("Local Citizen", "No, it's right between the bakery and the bank. You'll reach in 3 minutes.", "nahi, Yeh bilkul bekree aur bank ke beech mein hai. Aap 3 minute mein phunch jaenge.", listOf("between", "in"))
            ),
            learningFocus = "'get to the pharmacy', 'walk across the road', 'go into the lane', 'opposite the exit', 'between bakery and bank', 'in 3 minutes'."
        ),
        MiniConversationItem(
            id = "conv_6",
            scenarioTitle = "Shopping at the Mall",
            scenarioTitleHi = "mall mein khreedaree",
            contextTag = "Shopping Mall",
            dialogueLines = listOf(
                DialogueLine("Aarti", "Look at those jackets on the display mannequin!", "disple putle par lgee un jaiketon ko dekho!", listOf("at", "on")),
                DialogueLine("Kavita", "They look stylish! Let's step into the showroom.", "Ve bohot stailish lag rahi hain! chlo shoroom ke andar chalte hain.", listOf("into")),
                DialogueLine("Aarti", "I'm looking for a gift for my brother's birthday on Sunday.", "Main rvivar ko Apne bhai ke janmdin ke liye ek uphar dhoondh rahi hoon.", listOf("for", "for", "on")),
                DialogueLine("Kavita", "Let's ask the salesperson for available sizes.", "chlo selsaparsan se upalabdh saiz ke baare mein poochhte hain.", listOf("for"))
            ),
            learningFocus = "'look at', 'on display', 'into the showroom', 'gift for my brother', 'on Sunday', 'ask for sizes'."
        )
    )
}
