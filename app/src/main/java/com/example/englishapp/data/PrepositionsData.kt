package com.example.englishapp.data

data class PrepositionExample(
    val english: String,
    val hindi: String,
    val highlightWord: String = ""
)

data class PrepositionItem(
    val preposition: String,
    val hindiMeaning: String,
    val shortDefinition: String,
    val shortDefinitionHi: String,
    val whenToUse: String,
    val whenToUseHi: String,
    val examples: List<PrepositionExample>,
    val dailyLifeLine: String,
    val dailyLifeLineHi: String,
    val dailyLifeContext: String
)

data class SpeakingCombination(
    val id: String,
    val verbWithPrep: String,
    val englishMeaning: String,
    val hindiMeaning: String,
    val exampleEn: String,
    val exampleHi: String,
    val dailyLine: String,
    val dailyLineHi: String,
    val speakingTip: String
)

data class ConfusionItem(
    val prepWord: String,
    val ruleLabel: String,
    val ruleLabelHi: String,
    val exampleSentence: String,
    val exampleHindi: String,
    val memoryTrick: String
)

data class PrepositionConfusion(
    val id: String,
    val titleEn: String,
    val titleHi: String,
    val overviewEn: String,
    val overviewHi: String,
    val items: List<ConfusionItem>,
    val speakingSummary: String
)

data class PrepositionMistake(
    val id: String,
    val incorrectSentence: String,
    val correctSentence: String,
    val errorCategory: String,
    val whyWrongEn: String,
    val whyWrongHi: String,
    val speakingTip: String
)

object PrepositionsData {

    // ══════════════════════════════════════════════════════════════════════════
    // SECTION 1: PLACE AND LOCATION (in, on, at, near, next to, behind, in front of, between, opposite)
    // ══════════════════════════════════════════════════════════════════════════
    val placeAndLocationItems = listOf(
        PrepositionItem(
            preposition = "in",
            hindiMeaning = "andar / mein",
            shortDefinition = "Inside an enclosed space, room, building, city, or country.",
            shortDefinitionHi = "Kisi band jagah, kamre, imarat, shahar ya desh ke bheetar.",
            whenToUse = "Use 'in' when something is surrounded by boundaries (in a room, in Delhi, in the box).",
            whenToUseHi = "jab Koi cheez Kisi seema ke andar ho (kamre mein, shahar mein, bag mein).",
            examples = listOf(
                PrepositionExample("She's in the kitchen.", "Woh rasoi mein hai.", "in"),
                PrepositionExample("I live in Delhi.", "Main Delhi mein rehta hoon.", "in"),
                PrepositionExample("The keys are in my backpack.", "chabiyan Mere bag mein hain.", "in")
            ),
            dailyLifeLine = "I'm in my room right now.",
            dailyLifeLineHi = "Main abhi Apne kamre mein hoon.",
            dailyLifeContext = "Location at home"
        ),
        PrepositionItem(
            preposition = "on",
            hindiMeaning = "satah par / upar",
            shortDefinition = "Resting on a physical surface, floor, or screen.",
            shortDefinitionHi = "Kisi satah (table, wall, screen, floor) ke upar tach karte hue.",
            whenToUse = "Use 'on' when an object touches and rests upon a surface.",
            whenToUseHi = "jab Koi vastu Kisi satah par rkhee ho ya skreen/deewar par ho.",
            examples = listOf(
                PrepositionExample("The phone is on the table.", "phone table par hai.", "on"),
                PrepositionExample("He is sitting on the sofa.", "Woh sophe par baitha hai.", "on"),
                PrepositionExample("The menu is displayed on the wall.", "menyoo deewar par lga hai.", "on")
            ),
            dailyLifeLine = "Your keys are on the dining table.",
            dailyLifeLineHi = "Aapki chabiyan khane ki table par rkhee hain.",
            dailyLifeContext = "Finding everyday items"
        ),
        PrepositionItem(
            preposition = "at",
            hindiMeaning = "par / Kisi nishchit bindu par",
            shortDefinition = "At a specific point, exact location, or place of activity.",
            shortDefinitionHi = "Kisi nishchit bindu, pte ya gtividhi ke sthan par.",
            whenToUse = "Use 'at' for precise points or general functional spots (at the bus stop, at work, at school).",
            whenToUseHi = "vishisht pte, bus stop, prvesh dvar ya kaam ki jagah ke liye.",
            examples = listOf(
                PrepositionExample("I'm waiting at the bus stop.", "Main bus stop par intazar kar raha hoon.", "at"),
                PrepositionExample("She is at the bank right now.", "Woh abhi bank mein/par hai.", "at"),
                PrepositionExample("Meet me at the main entrance.", "mujhse mukhy dvar par milen.", "at")
            ),
            dailyLifeLine = "I'm waiting for you at the front gate.",
            dailyLifeLineHi = "Main mukhy get par Aapka intazar kar raha hoon.",
            dailyLifeContext = "Meeting someone"
        ),
        PrepositionItem(
            preposition = "near",
            hindiMeaning = "ke paas / nazdeek",
            shortDefinition = "A short distance away from something.",
            shortDefinitionHi = "Kisi cheez se thodi hi dooree par, nazdeek.",
            whenToUse = "Use 'near' when describing something close by without touching.",
            whenToUseHi = "aas-paas ki jagah ya thodi dooree btane ke liye.",
            examples = listOf(
                PrepositionExample("The metro station is near my house.", "metro station Mere ghar ke paas hai.", "near"),
                PrepositionExample("Is there a pharmacy near here?", "kya yahan paas mein Koi medikal stor hai?", "near"),
                PrepositionExample("We sat near the window.", "Hum khidki ke paas baithe.", "near")
            ),
            dailyLifeLine = "I live near the city hospital.",
            dailyLifeLineHi = "Main sitee hospital ke paas rehta hoon.",
            dailyLifeContext = "Giving directions"
        ),
        PrepositionItem(
            preposition = "next to",
            hindiMeaning = "ke theek bagal mein",
            shortDefinition = "Immediately beside someone or something.",
            shortDefinitionHi = "Kisi ke theek brabar mein ya bilkul bagal mein.",
            whenToUse = "Use 'next to' (or 'beside') when two objects or people are side by side.",
            whenToUseHi = "jab do log ya vastuen bilkul agal-bagal hon.",
            examples = listOf(
                PrepositionExample("They're standing next to the car.", "Ve car ke theek bagal mein khade hain.", "next to"),
                PrepositionExample("Please sit next to me.", "kripya Mere theek bagal mein baithein.", "next to"),
                PrepositionExample("The coffee shop is next to the bank.", "coffee shop bank ke theek bagal mein hai.", "next to")
            ),
            dailyLifeLine = "The charger is plugged next to the bed.",
            dailyLifeLineHi = "charjar bistar ke theek bagal mein lga hai.",
            dailyLifeContext = "Finding devices at home"
        ),
        PrepositionItem(
            preposition = "behind",
            hindiMeaning = "ke peeche",
            shortDefinition = "At the back of someone or something.",
            shortDefinitionHi = "Kisi vyakti ya vastu ke peeche ki oor.",
            whenToUse = "Use 'behind' to indicate being at the rear side of an object.",
            whenToUseHi = "Kisi cheez ke pichhle hisse ya peeche ki sthiti btane ke liye.",
            examples = listOf(
                PrepositionExample("The garden is behind our house.", "bgeecha Hamare ghar ke peeche hai.", "behind"),
                PrepositionExample("Who is standing behind you?", "Aapke peeche kaun khada hai?", "behind"),
                PrepositionExample("The cat is hiding behind the curtain.", "Billi parde ke peeche chhip rahi hai.", "behind")
            ),
            dailyLifeLine = "I parked my scooter behind the building.",
            dailyLifeLineHi = "mainne Apna skootar bilding ke peeche park kiya hai.",
            dailyLifeContext = "Parking location"
        ),
        PrepositionItem(
            preposition = "in front of",
            hindiMeaning = "ke saamne / aage",
            shortDefinition = "Directly ahead or facing the front side.",
            shortDefinitionHi = "saamne ki oor ya theek aage.",
            whenToUse = "Use 'in front of' when someone/something is positioned ahead of you.",
            whenToUseHi = "jab Koi cheez Aapke theek saamne ya aage maujood ho.",
            examples = listOf(
                PrepositionExample("A taxi stopped in front of the gate.", "get ke saamne ek taxi rukee.", "in front of"),
                PrepositionExample("Don't park in front of my car.", "Meri car ke saamne park mat karo.", "in front of"),
                PrepositionExample("She was sitting in front of me.", "Woh Mere theek saamne baithee thi.", "in front of")
            ),
            dailyLifeLine = "I'm waiting right in front of the office.",
            dailyLifeLineHi = "Main theek office ke saamne intazar kar raha hoon.",
            dailyLifeContext = "Pickup coordination"
        ),
        PrepositionItem(
            preposition = "between",
            hindiMeaning = "do ke beech mein",
            shortDefinition = "In the middle space separating two people or objects.",
            shortDefinitionHi = "do vyaktiyon ya vastuon ke beech ki khalee jagah mein.",
            whenToUse = "Use 'between' specifically for TWO distinct items or entities.",
            whenToUseHi = "vishesh roop se do cheezon ya do vyaktiyon ke beech ki sthiti ke liye.",
            examples = listOf(
                PrepositionExample("Rohan is sitting between Amit and Rahul.", "rohan amit aur rahul ke beech mein baitha hai.", "between"),
                PrepositionExample("The pharmacy is between the clinic and bakery.", "dawa ki dukaan kleenik aur bekree ke beech mein hai.", "between"),
                PrepositionExample("I lost my pen between the sofa cushions.", "Mera pen sophe ke kushnon ke beech kho gaya.", "between")
            ),
            dailyLifeLine = "Put the lamp between the two chairs.",
            dailyLifeLineHi = "lainp ko dono kursiyon ke beech mein rakh do.",
            dailyLifeContext = "Arranging furniture"
        ),
        PrepositionItem(
            preposition = "opposite",
            hindiMeaning = "ke theek saamne (aamne-saamne)",
            shortDefinition = "Directly facing across a road, table, or open space.",
            shortDefinitionHi = "sadak ya table ke doosri par, theek aamne-saamne.",
            whenToUse = "Use 'opposite' when two things face each other across a gap (like across a street).",
            whenToUseHi = "jab do imarten ya log sadak ya table ke aar-par aamne-saamne hon.",
            examples = listOf(
                PrepositionExample("The bank is opposite the school.", "bank school ke theek saamne (sadak par) hai.", "opposite"),
                PrepositionExample("She sat opposite me at dinner.", "dinner par Woh Mere theek saamne baithee thi.", "opposite"),
                PrepositionExample("Our flat is opposite the metro exit.", "Hamara phlait metro get ke theek saamne hai.", "opposite")
            ),
            dailyLifeLine = "Our apartment is right opposite the supermarket.",
            dailyLifeLineHi = "Hamara apartment suparmarket ke theek saamne hai.",
            dailyLifeContext = "Giving home address"
        )
    )

    // ══════════════════════════════════════════════════════════════════════════
    // SECTION 2: TIME (at, on, in, before, after, until, by)
    // ══════════════════════════════════════════════════════════════════════════
    val timeItems = listOf(
        PrepositionItem(
            preposition = "at",
            hindiMeaning = "par / (nishchit samay)",
            shortDefinition = "Exact clock times, precise moments, and night.",
            shortDefinitionHi = "ghadi ka nishchit samay, raat, aur tyoharon ke samay.",
            whenToUse = "Use 'at' with specific clock hours (at 7:00, at noon, at midnight, at night).",
            whenToUseHi = "ghadi ke samay (7 bje, 5:30 par) aur 'night' ke saath 'at' lgaen.",
            examples = listOf(
                PrepositionExample("I wake up at 7:00 AM.", "Main subah 7:00 bje uthta hoon.", "at"),
                PrepositionExample("Let's meet at 5:30 PM.", "chlo shaam 5:30 bje milte hain.", "at"),
                PrepositionExample("I usually sleep at night.", "Main aamtaur par raat ko sota hoon.", "at")
            ),
            dailyLifeLine = "The meeting starts at 10:00 AM sharp.",
            dailyLifeLineHi = "meeting theek subah 10:00 bje shuroo hogi.",
            dailyLifeContext = "Work scheduling"
        ),
        PrepositionItem(
            preposition = "on",
            hindiMeaning = "ko / (din ya tareekh)",
            shortDefinition = "Days of the week, calendar dates, and special specific days.",
            shortDefinitionHi = "saptah ke din, tareekhen, aur vishesh din (jaise janmdin).",
            whenToUse = "Use 'on' with days (on Monday) and full calendar dates (on 15th August).",
            whenToUseHi = "dinon (somvar ko) aur tareekhon (15 agast ko) se pehle 'on' lgaen.",
            examples = listOf(
                PrepositionExample("I'll call you on Monday.", "Main Aapko somvar ko kol kroonga.", "on"),
                PrepositionExample("My birthday is on 15th August.", "Mera janmdin 15 agast ko hai.", "on"),
                PrepositionExample("We have a team party on Friday.", "shukrvar ko Hamari teem party hai.", "on")
            ),
            dailyLifeLine = "I'm completely free on Sunday.",
            dailyLifeLineHi = "Main rvivar ko pooree tarah khalee hoon.",
            dailyLifeContext = "Planning weekend plans"
        ),
        PrepositionItem(
            preposition = "in",
            hindiMeaning = "mein / (lanba samay ya samyavdhi)",
            shortDefinition = "Months, years, seasons, decades, parts of the day, and future duration.",
            shortDefinitionHi = "mheene, saal, mausam, subah/shaam, aur bhvishy ka samay (10 minute mein).",
            whenToUse = "Use 'in' for longer timeframes (in July, in 2024, in the morning, in 5 minutes).",
            whenToUseHi = "mheenon, salon, subah/dopahar/shaam aur 'itne samay ke bheetar' ke liye.",
            examples = listOf(
                PrepositionExample("I was born in 2002.", "Mera janm 2002 mein huaa tha.", "in"),
                PrepositionExample("We travel to hills in June.", "Hum joon mein phadon par jaate hain.", "in"),
                PrepositionExample("I exercise in the morning.", "Main subah kasarat karta hoon.", "in")
            ),
            dailyLifeLine = "I'll be ready in 5 minutes.",
            dailyLifeLineHi = "Main 5 minute mein taiyar ho jaoonga.",
            dailyLifeContext = "Getting ready quickly"
        ),
        PrepositionItem(
            preposition = "before",
            hindiMeaning = "se pehle",
            shortDefinition = "Earlier than a particular time, event, or action.",
            shortDefinitionHi = "Kisi samay, ghatna ya kaam se pehle.",
            whenToUse = "Use 'before' when something happens earlier than a reference point.",
            whenToUseHi = "jab Koi kaam Kisi tay samay ya ghatna se pehle hona ho.",
            examples = listOf(
                PrepositionExample("Please arrive before 9:00 AM.", "kripya subah 9:00 bje se pehle phunchen.", "before"),
                PrepositionExample("Wash your hands before eating.", "khana khane se pehle hath dhoen.", "before"),
                PrepositionExample("Call me before you leave.", "nikalne se pehle Mujhe kol karna.", "before")
            ),
            dailyLifeLine = "Call me before you leave home.",
            dailyLifeLineHi = "ghar se nikalne se pehle Mujhe phone karna.",
            dailyLifeContext = "Leaving home"
        ),
        PrepositionItem(
            preposition = "after",
            hindiMeaning = "ke baad",
            shortDefinition = "Later than a specific time, meal, or event.",
            shortDefinitionHi = "Kisi samay, bhojan ya ghatna ke baad.",
            whenToUse = "Use 'after' when an action takes place following another event.",
            whenToUseHi = "jab Koi kaam Kisi any ghatna ke baad ghtit hota hai.",
            examples = listOf(
                PrepositionExample("Call me after lunch.", "lunch ke baad Mujhe kol karna.", "after"),
                PrepositionExample("We went for a walk after dinner.", "Hum dinner ke baad tahalne gaye.", "after"),
                PrepositionExample("I will rest after 6:00 PM.", "Main shaam 6:00 bje ke baad aaram kroonga.", "after")
            ),
            dailyLifeLine = "Let's discuss this after the meeting.",
            dailyLifeLineHi = "meeting ke baad is par baat karte hain.",
            dailyLifeContext = "Work conversation"
        ),
        PrepositionItem(
            preposition = "until / till",
            hindiMeaning = "tak (samay jaree rehne ki seema)",
            shortDefinition = "Up to a point in time, indicating continuous duration.",
            shortDefinitionHi = "Kisi nishchit samay tak lgatar Koi kaam jaree rehna.",
            whenToUse = "Use 'until' to show how long an continuous action or state lasts.",
            whenToUseHi = "jab Koi kaam us samay tak lgatar chalta rhega.",
            examples = listOf(
                PrepositionExample("I will work until 6:00 PM.", "Main shaam 6:00 bje tak kaam kroonga.", "until"),
                PrepositionExample("Wait here until I come back.", "Mere vapas aane tak yahan intazar karo.", "until"),
                PrepositionExample("The shop is open until 10 PM.", "dukaan raat 10 bje tak khulee hai.", "until")
            ),
            dailyLifeLine = "I'm at the office until 7:00 PM today.",
            dailyLifeLineHi = "Main aaj shaam 7:00 bje tak office mein hoon.",
            dailyLifeContext = "Office availability"
        ),
        PrepositionItem(
            preposition = "by",
            hindiMeaning = "tak (antim samay seema / Deadline)",
            shortDefinition = "Not later than a specific deadline or target time.",
            shortDefinitionHi = "us samay se pehle ya us samay tak (dedlain / antim seema).",
            whenToUse = "Use 'by' to express a deadline (latest finish time).",
            whenToUseHi = "jab Kisi kaam ko poora karne ki antim seema (Deadline) btanee ho.",
            examples = listOf(
                PrepositionExample("Submit the report by Friday.", "shukrvar tak riport jma kar den.", "by"),
                PrepositionExample("I will reach home by 8:00 PM.", "Main 8:00 bje tak ghar phunch jaoonga.", "by"),
                PrepositionExample("Please pay the bill by tomorrow.", "kripya kal tak bil bhar den.", "by")
            ),
            dailyLifeLine = "Please send the file by 5:00 PM.",
            dailyLifeLineHi = "kripya shaam 5:00 bje tak fail bhej den.",
            dailyLifeContext = "Professional deadline"
        )
    )

    // ══════════════════════════════════════════════════════════════════════════
    // SECTION 3: MOVEMENT AND DIRECTION (to, from, into, out of, across, through, towards)
    // ══════════════════════════════════════════════════════════════════════════
    val movementItems = listOf(
        PrepositionItem(
            preposition = "to",
            hindiMeaning = "ki oor / ko (manzil ki taraf)",
            shortDefinition = "Movement heading towards a destination or recipient.",
            shortDefinitionHi = "Kisi manzil, sthan ya vyakti ki oor jaane ki gti.",
            whenToUse = "Use 'to' when moving with an intended final destination in mind.",
            whenToUseHi = "jab Aap Kisi manzil (office, school, market) ki taraf jaa rahe hon.",
            examples = listOf(
                PrepositionExample("I'm going to work.", "Main kaam par jaa raha hoon.", "to"),
                PrepositionExample("Let's go to the market.", "chlo bazar chalte hain.", "to"),
                PrepositionExample("She sent a parcel to London.", "Usne landan ek parsal bheja.", "to")
            ),
            dailyLifeLine = "I'm heading to the gym now.",
            dailyLifeLineHi = "Main abhi jim jaa raha hoon.",
            dailyLifeContext = "Daily commute"
        ),
        PrepositionItem(
            preposition = "from",
            hindiMeaning = "se (shuruaatee bindu / srot)",
            shortDefinition = "Starting point, origin, or source of movement.",
            shortDefinitionHi = "shuruaatee jagah, udgam ya jahan se chalakar aae hain.",
            whenToUse = "Use 'from' to indicate the point of origin or departure.",
            whenToUseHi = "jahan se Koi safar ya gtividhi shuroo huee ho.",
            examples = listOf(
                PrepositionExample("I just came back from the office.", "Main abhi office se vapas aaya hoon.", "from"),
                PrepositionExample("Where are you from?", "Aap kahan se hain?", "from"),
                PrepositionExample("The train runs from Delhi to Agra.", "train Delhi se aagra tak chaltee hai.", "from")
            ),
            dailyLifeLine = "I'm coming straight from work.",
            dailyLifeLineHi = "Main seedha kaam se aa raha hoon.",
            dailyLifeContext = "Arriving somewhere"
        ),
        PrepositionItem(
            preposition = "into",
            hindiMeaning = "ke andar (gti ke saath)",
            shortDefinition = "Movement from the outside to the interior of an enclosed space.",
            shortDefinitionHi = "bahar se Kisi band jagah ke andar jaane ki gti.",
            whenToUse = "Use 'into' (not just 'in') when there is active movement entering a space.",
            whenToUseHi = "jab Koi cheez bahar se andar prvesh kar rahi ho.",
            examples = listOf(
                PrepositionExample("He walked into the conference room.", "Woh konphrens room ke andar gaya.", "into"),
                PrepositionExample("Put the milk into the fridge.", "doodh ko phrij ke andar rakh do.", "into"),
                PrepositionExample("She jumped into the swimming pool.", "Usne sviming pool mein chhlang lgaee.", "into")
            ),
            dailyLifeLine = "Step into the office, please.",
            dailyLifeLineHi = "kripya office ke andar aa jaie.",
            dailyLifeContext = "Welcoming a guest"
        ),
        PrepositionItem(
            preposition = "out of",
            hindiMeaning = "se bahar (gti ke saath)",
            shortDefinition = "Movement from inside an enclosed space to the outside.",
            shortDefinitionHi = "andar se bahar nikalne ki gti.",
            whenToUse = "Use 'out of' when exiting a room, car, bag, or building.",
            whenToUseHi = "jab Koi vyakti ya cheez Kisi jagah se bahar nikaltee hai.",
            examples = listOf(
                PrepositionExample("She took her keys out of the bag.", "Usne Apne bag se chabiyan nikaleen.", "out of"),
                PrepositionExample("Please get out of the car.", "kripya car se bahar niklie.", "out of"),
                PrepositionExample("He looked out of the window.", "Usne khidki se bahar dekha.", "out of")
            ),
            dailyLifeLine = "I just stepped out of the meeting.",
            dailyLifeLineHi = "Main abhi-abhi meeting se bahar nikla hoon.",
            dailyLifeContext = "Answering a missed call"
        ),
        PrepositionItem(
            preposition = "across",
            hindiMeaning = "ke par / aar-par",
            shortDefinition = "Movement from one side of an area, road, or river to the other.",
            shortDefinitionHi = "sadak, nadi ya maidan ke ek chhor se doosre chhor tak jaana.",
            whenToUse = "Use 'across' for 2D surface crossings (across the street, across the bridge).",
            whenToUseHi = "jab Aap Kisi sadak ya nadi ko par karke doosri taraf jaate hain.",
            examples = listOf(
                PrepositionExample("Walk across the road carefully.", "sadak ko dhyan se par karein.", "across"),
                PrepositionExample("There is a footbridge across the river.", "nadi ke upar ek paidal pul hai.", "across"),
                PrepositionExample("She ran across the lawn.", "Woh lon ke par daudee.", "across")
            ),
            dailyLifeLine = "Be careful when walking across the street.",
            dailyLifeLineHi = "sadak par karte samay savdhan rhen.",
            dailyLifeContext = "Street safety advice"
        ),
        PrepositionItem(
            preposition = "through",
            hindiMeaning = "ke beech se hokar / aar-par (3D spes)",
            shortDefinition = "Movement entering at one end and exiting at the other end of an enclosed 3D volume.",
            shortDefinitionHi = "Kisi surang, jangal, darvaze ya 3D jagah ke bheetar se guzarna.",
            whenToUse = "Use 'through' when passing through a tunnel, forest, pipe, or crowd.",
            whenToUseHi = "jab Aap Kisi surang, park ya bheed ke beech se hokar guzarte hain.",
            examples = listOf(
                PrepositionExample("The train went through the tunnel.", "train surang ke beech se hokar guzree.", "through"),
                PrepositionExample("We walked through the central park.", "Hum sentral park se hokar chle.", "through"),
                PrepositionExample("Sunlight came through the window.", "khidki se hokar dhoop andar aaee.", "through")
            ),
            dailyLifeLine = "Drive straight through the city center.",
            dailyLifeLineHi = "shahar ke kendr se hote hue seedhe gaadi chlaen.",
            dailyLifeContext = "Navigation directions"
        ),
        PrepositionItem(
            preposition = "towards",
            hindiMeaning = "ki disha mein / ki taraf",
            shortDefinition = "Moving in the general direction of someone or something (not necessarily arriving).",
            shortDefinitionHi = "Kisi ki disha ya taraf aage badhna (manzil tak phunchna zaroori nahi).",
            whenToUse = "Use 'towards' to show the facing direction of motion.",
            whenToUseHi = "jab Aap Kisi disha ki taraf kadam badha rahe hon.",
            examples = listOf(
                PrepositionExample("He is walking towards the bus stop.", "Woh bus stop ki taraf jaa raha hai.", "towards"),
                PrepositionExample("She turned towards me and smiled.", "Woh Meri taraf mudee aur muskuraee.", "towards"),
                PrepositionExample("The storm is moving towards the coast.", "toofan tat ki disha mein badh raha hai.", "towards")
            ),
            dailyLifeLine = "I'm walking towards the metro station now.",
            dailyLifeLineHi = "Main abhi metro station ki taraf jaa raha hoon.",
            dailyLifeContext = "Real-time location update"
        )
    )

    // ══════════════════════════════════════════════════════════════════════════
    // SECTION 4: PEOPLE AND THINGS (with, for, about, of)
    // ══════════════════════════════════════════════════════════════════════════
    val peopleAndThingsItems = listOf(
        PrepositionItem(
            preposition = "with",
            hindiMeaning = "ke saath / ke dwara (sadhan)",
            shortDefinition = "Accompanied by a person, or using an instrument/tool.",
            shortDefinitionHi = "Kisi vyakti ke saath, ya Kisi auzar/sadhan ka istemal karte hue.",
            whenToUse = "Use 'with' for company (with my friend) or instruments (with a pen).",
            whenToUseHi = "Kisi ke saath hone par ya Kisi cheez se Koi kaam karne par.",
            examples = listOf(
                PrepositionExample("I'm going with my friend.", "Main Apne dost ke saath jaa raha hoon.", "with"),
                PrepositionExample("Please write with a blue pen.", "kripya neele pen se likhen.", "with"),
                PrepositionExample("Are you coming with us?", "kya Aap Hamare saath aa rahe hain?", "with")
            ),
            dailyLifeLine = "I'm having dinner with my family tonight.",
            dailyLifeLineHi = "aaj raat Main Apne parivaar ke saath dinner kar raha hoon.",
            dailyLifeContext = "Evening plans"
        ),
        PrepositionItem(
            preposition = "for",
            hindiMeaning = "ke liye / ke vaste",
            shortDefinition = "Indicating a purpose, intended recipient, or reason.",
            shortDefinitionHi = "Kisi uddeshy, praptakarta (Kiske liye hai), ya kaaran ke liye.",
            whenToUse = "Use 'for' to show beneficiary (for you) or purpose (for learning).",
            whenToUseHi = "jab Koi cheez Kisi vyakti ke labh ya uddeshy ke liye ho.",
            examples = listOf(
                PrepositionExample("This is for you.", "Yeh Aapke liye hai.", "for"),
                PrepositionExample("I bought a gift for my mother.", "mainne Apni maa ke liye ek uphar khreeda.", "for"),
                PrepositionExample("This room is for meetings.", "Yeh kamra meetings ke liye hai.", "for")
            ),
            dailyLifeLine = "I ordered some extra coffee for you.",
            dailyLifeLineHi = "mainne Aapke liye Kuch atirikt coffee mangvaee hai.",
            dailyLifeContext = "Kind gesture at work"
        ),
        PrepositionItem(
            preposition = "about",
            hindiMeaning = "ke baare mein / ke vishay mein",
            shortDefinition = "Regarding, on the subject of, or concerning someone/something.",
            shortDefinitionHi = "Kisi vishay, vyakti ya baat ke sandarbh ya sanbandh mein.",
            whenToUse = "Use 'about' to describe the topic of a conversation, movie, or thought.",
            whenToUseHi = "jab Aap Kisi vishay ya mudde par baat ya vichar kar rahe hon.",
            examples = listOf(
                PrepositionExample("What are you talking about?", "Aap kis baare mein baat kar rahe hain?", "about"),
                PrepositionExample("Tell me about your new job.", "Mujhe Apni nayi naukree ke baare mein batao.", "about"),
                PrepositionExample("I am worried about the exam.", "Mujhe preeksha ke baare mein chinta hai.", "about")
            ),
            dailyLifeLine = "Don't worry about anything, it's fine.",
            dailyLifeLineHi = "Kisi baat ki chinta mat karo, Sab theek hai.",
            dailyLifeContext = "Reassuring a friend"
        ),
        PrepositionItem(
            preposition = "of",
            hindiMeaning = "ka / ki / ke (sanbandh ya matra)",
            shortDefinition = "Belonging to, made from, or expressing an exact quantity.",
            shortDefinitionHi = "sanbandh (ka/ki/ke), Kisi cheez ka hissa, ya matra btane ke liye.",
            whenToUse = "Use 'of' for possession/part (a piece of cake, the capital of India, friend of mine).",
            whenToUseHi = "matra (a glass of water) ya sanbandh (capital of India) btane ke liye.",
            examples = listOf(
                PrepositionExample("May I have a glass of water?", "kya Mujhe ek gilas paani mil sakta hai?", "of"),
                PrepositionExample("New Delhi is the capital of India.", "nayi Delhi Bharat ki rajdhanee hai.", "of"),
                PrepositionExample("He is a close friend of mine.", "Woh Mera ek ghnishth mitra hai.", "of")
            ),
            dailyLifeLine = "Could I get a cup of hot tea?",
            dailyLifeLineHi = "kya Mujhe ek kap garam chai mil sakti hai?",
            dailyLifeContext = "Ordering at a cafe"
        )
    )

    // ══════════════════════════════════════════════════════════════════════════
    // SECTION 5: COMMON SPEAKING COMBINATIONS (Fixed Preposition Pairs)
    // ══════════════════════════════════════════════════════════════════════════
    val speakingCombinations = listOf(
        SpeakingCombination(
            id = "sc_1",
            verbWithPrep = "wait for",
            englishMeaning = "To stay in a place until someone/something arrives",
            hindiMeaning = "Kisi ka intazar karna",
            exampleEn = "Please wait for me near the metro gate.",
            exampleHi = "kripya metro get ke paas Mera intazar karein.",
            dailyLine = "I'm waiting for the lift.",
            dailyLineHi = "Main lipht ka intazar kar raha hoon.",
            speakingTip = "Never say 'wait me'; always say 'wait FOR me'."
        ),
        SpeakingCombination(
            id = "sc_2",
            verbWithPrep = "listen to",
            englishMeaning = "To pay active auditory attention to someone/something",
            hindiMeaning = "Kisi ki baat dhyan se sunna",
            exampleEn = "You should listen to your doctor's advice.",
            exampleHi = "Aapko Apne doctor ki salah sunnee chahiye.",
            dailyLine = "Please listen to this audio note.",
            dailyLineHi = "kripya is odiyo sandesh ko dhyan se sunein.",
            speakingTip = "Always say 'listen TO me', never 'listen me'."
        ),
        SpeakingCombination(
            id = "sc_3",
            verbWithPrep = "talk to / speak to",
            englishMeaning = "To converse with a person",
            hindiMeaning = "Kisi se batcheet karna",
            exampleEn = "I need to talk to the manager right now.",
            exampleHi = "Mujhe abhi mainejar se baat karnee hai.",
            dailyLine = "Can I talk to you for two minutes?",
            dailyLineHi = "kya Main aapse do minute baat kar sakta hoon?",
            speakingTip = "Use 'talk to' or 'speak with' when initiating a chat."
        ),
        SpeakingCombination(
            id = "sc_4",
            verbWithPrep = "look at",
            englishMeaning = "To direct your eyes towards something",
            hindiMeaning = "Kisi cheez ki taraf dekhna",
            exampleEn = "Look at the presentation on the screen.",
            exampleHi = "skreen par prejenteshan ko dekhie.",
            dailyLine = "Look at this picture I took yesterday!",
            dailyLineHi = "Yeh foto dekho jo mainne kal li thi!",
            speakingTip = "'Look' alone means appearance; 'look AT' means focusing your eyes."
        ),
        SpeakingCombination(
            id = "sc_5",
            verbWithPrep = "pay for",
            englishMeaning = "To give money in exchange for an item or meal",
            hindiMeaning = "Kisi cheez ya khane ke paise chukana",
            exampleEn = "I will pay for our lunch today.",
            exampleHi = "aaj ke lunch ke paise Main doonga.",
            dailyLine = "Let me pay for the cab ride.",
            dailyLineHi = "taxi ka kiraya Mujhe dene deejie.",
            speakingTip = "You pay a person ('pay him'), but you pay FOR a product ('pay for coffee')."
        ),
        SpeakingCombination(
            id = "sc_6",
            verbWithPrep = "agree with",
            englishMeaning = "To share the same opinion with someone",
            hindiMeaning = "Kisi vyakti ke vichar se sahamat hona",
            exampleEn = "I completely agree with your suggestion.",
            exampleHi = "Main Aapke sujhav se pooree tarah sahamat hoon.",
            dailyLine = "I agree with you 100%.",
            dailyLineHi = "Main aapse 100% sahamat hoon.",
            speakingTip = "Say 'agree with a person', but 'agree on a decision'."
        ),
        SpeakingCombination(
            id = "sc_7",
            verbWithPrep = "depend on",
            englishMeaning = "To be determined or conditioned by something",
            hindiMeaning = "Kisi cheez par nirbhar hona",
            exampleEn = "Our weekend trip depends on the weather.",
            exampleHi = "Hamari veekend trip mausam par nirbhar karti hai.",
            dailyLine = "It all depends on the evening traffic.",
            dailyLineHi = "Yeh Sab shaam ke traifik par nirbhar karta hai.",
            speakingTip = "Never say 'depend of'; always say 'depend ON'."
        ),
        SpeakingCombination(
            id = "sc_8",
            verbWithPrep = "ask for",
            englishMeaning = "To request something from someone",
            hindiMeaning = "Kisi se Koi cheez ya madad mangna",
            exampleEn = "Don't hesitate to ask for help.",
            exampleHi = "madad mangne mein sankoch n karein.",
            dailyLine = "Did you ask for the bill?",
            dailyLineHi = "kya aapne bil mangvaya?",
            speakingTip = "'Ask someone' = to question; 'ask FOR something' = to request an item."
        )
    )

    // ══════════════════════════════════════════════════════════════════════════
    // SECTION 6: COMMON CONFUSIONS (in/on/at, to/for comparisons)
    // ══════════════════════════════════════════════════════════════════════════
    val commonConfusions = listOf(
        PrepositionConfusion(
            id = "conf_1",
            titleEn = "IN vs. ON vs. AT for Location",
            titleHi = "sthan ke liye IN, ON aur AT mein antar",
            overviewEn = "Think of a funnel: IN is big/enclosed, ON is a surface/street, AT is a specific point/address.",
            overviewHi = "keep (Funnel) ki tarah samjhen: IN = bada kshetr ya band kamra, ON = satah ya sadak, AT = nishchit bindu ya pta.",
            items = listOf(
                ConfusionItem(
                    prepWord = "IN",
                    ruleLabel = "Enclosed Area / Big Space (3D)",
                    ruleLabelHi = "chaaro taraf se ghiree jagah ya shahar/desh",
                    exampleSentence = "She is in Mumbai / She is in the kitchen.",
                    exampleHindi = "Woh Mumbai mein hai / Woh rasoi mein hai.",
                    memoryTrick = "Inside a room, city, country, or container."
                ),
                ConfusionItem(
                    prepWord = "ON",
                    ruleLabel = "Surface / Line (2D)",
                    ruleLabelHi = "satah, farsh, sadak ya skreen",
                    exampleSentence = "The laptop is on the desk / on MG Road.",
                    exampleHindi = "laptop desk par hai / emjee road par.",
                    memoryTrick = "Touching the top of a surface or along a road."
                ),
                ConfusionItem(
                    prepWord = "AT",
                    ruleLabel = "Specific Point / Address",
                    ruleLabelHi = "nishchit bindu, dukaan, ya sahi pta",
                    exampleSentence = "Meet me at Starbucks / at the entrance.",
                    exampleHindi = "mujhse starabaks par milen / prvesh dvar par.",
                    memoryTrick = "A pin drop on a map (exact point)."
                )
            ),
            speakingSummary = "Summary: Live IN Delhi -> Walking ON Park Street -> Meeting AT the cafe."
        ),
        PrepositionConfusion(
            id = "conf_2",
            titleEn = "IN vs. ON vs. AT for Time",
            titleHi = "samay ke liye IN, ON aur AT mein antar",
            overviewEn = "From broad to narrow: IN (months/years/centuries), ON (days/dates), AT (exact clock hours).",
            overviewHi = "bade se chhote ki oor: IN = mheene, saal, mausam | ON = din aur tareekhen | AT = ghadi ka nishchit samay.",
            items = listOf(
                ConfusionItem(
                    prepWord = "IN",
                    ruleLabel = "Longer Periods & Future Time",
                    ruleLabelHi = "mheene, saal, mausam, aur samyavdhi (in 10 mins)",
                    exampleSentence = "In July / In 2024 / In the morning / In 10 minutes.",
                    exampleHindi = "julaee mein / 2024 mein / subah / 10 minute mein.",
                    memoryTrick = "Long time frame."
                ),
                ConfusionItem(
                    prepWord = "ON",
                    ruleLabel = "Days & Specific Dates",
                    ruleLabelHi = "saptah ke din aur panchang ki tareekhen",
                    exampleSentence = "On Monday / On 15th August / On my birthday.",
                    exampleHindi = "somvar ko / 15 agast ko / Mere janmdin par.",
                    memoryTrick = "Single calendar days."
                ),
                ConfusionItem(
                    prepWord = "AT",
                    ruleLabel = "Exact Clock Time & Night",
                    ruleLabelHi = "ghadi ka steek samay aur raat",
                    exampleSentence = "At 7:30 AM / At noon / At night / At midnight.",
                    exampleHindi = "subah 7:30 bje / dopahar 12 bje / raat ko.",
                    memoryTrick = "Exact pinpoint on the clock."
                )
            ),
            speakingSummary = "Summary: Born IN 2000 -> Celebration ON Sunday -> Party AT 8:00 PM."
        ),
        PrepositionConfusion(
            id = "conf_3",
            titleEn = "TO vs. FOR (Destination vs. Benefit/Purpose)",
            titleHi = "TO aur FOR mein antar (disha bnam uddeshy/labh)",
            overviewEn = "'TO' expresses movement towards a destination or recipient. 'FOR' expresses the reason, benefit, or recipient's advantage.",
            overviewHi = "'TO' manzil ya vyakti ki taraf gti dikhata hai. 'FOR' uddeshy, kaaran ya Kisi ke labh ko darshata hai.",
            items = listOf(
                ConfusionItem(
                    prepWord = "TO",
                    ruleLabel = "Destination / Recipient of Action",
                    ruleLabelHi = "manzil ya kriya ko prapt karne vala",
                    exampleSentence = "I sent a message to Rahul / Going to the market.",
                    exampleHindi = "mainne rahul ko sandesh bheja / bazar jaa raha hoon.",
                    memoryTrick = "Direction -> moving towards a point."
                ),
                ConfusionItem(
                    prepWord = "FOR",
                    ruleLabel = "Purpose / Benefit / Reason",
                    ruleLabelHi = "uddeshy, kaaran ya Kisi ke fayde ke liye",
                    exampleSentence = "I bought flowers for Rahul / Exercise is good for health.",
                    exampleHindi = "mainne rahul ke liye phool khreede / vyayam sehat ke liye achha hai.",
                    memoryTrick = "For your benefit / purpose."
                )
            ),
            speakingSummary = "Compare: 'Give this TO him' (hand over) vs. 'I bought this FOR him' (as a gift)."
        )
    )

    // ══════════════════════════════════════════════════════════════════════════
    // SECTION 7: COMMON MISTAKES (Wrong ❌ -> Correct ✅)
    // ══════════════════════════════════════════════════════════════════════════
    val commonMistakes = listOf(
        PrepositionMistake(
            id = "pm_1",
            incorrectSentence = "She is married with a doctor.",
            correctSentence = "She is married to a doctor.",
            errorCategory = "Marriage Partner",
            whyWrongEn = "In English, we say 'married TO someone', not 'married with'.",
            whyWrongHi = "English mein Kisi se shadeeshuda hone ke liye 'married TO' ka upyog hota hai, 'with' ka nahi.",
            speakingTip = "Always say: \"He is married to Sarah.\""
        ),
        PrepositionMistake(
            id = "pm_2",
            incorrectSentence = "I am good in English speaking.",
            correctSentence = "I am good at English speaking.",
            errorCategory = "Skill or Ability",
            whyWrongEn = "For skills, talents, and subjects, we use 'good AT' or 'bad AT'.",
            whyWrongHi = "Kisi hunar, kla ya vishay mein achhe hone ke liye 'good AT' bola jaata hai.",
            speakingTip = "Say: \"I am good at math\", \"She is good at cooking\"."
        ),
        PrepositionMistake(
            id = "pm_3",
            incorrectSentence = "Please listen me carefully.",
            correctSentence = "Please listen to me carefully.",
            errorCategory = "Active Listening",
            whyWrongEn = "The verb 'listen' always requires the preposition 'to' when followed by an object.",
            whyWrongHi = "'Listen' ke baad hamesha 'to' lgana anivary hai jab aage Koi vyakti ya sangeet ho.",
            speakingTip = "Say: \"Listen to music\", \"Listen to the teacher\"."
        ),
        PrepositionMistake(
            id = "pm_4",
            incorrectSentence = "We will discuss about the problem tomorrow.",
            correctSentence = "We will discuss the problem tomorrow.",
            errorCategory = "Redundant Preposition",
            whyWrongEn = "'Discuss' already means 'to talk about'. Adding 'about' is redundant.",
            whyWrongHi = "'Discuss' ka arth hi 'ke baare mein baat karna' hai, isliye Iske saath 'about' nahi lgaya jaata.",
            speakingTip = "Say: \"Let's discuss the budget\", \"We discussed the plan\"."
        ),
        PrepositionMistake(
            id = "pm_5",
            incorrectSentence = "Please wait me for 5 minutes.",
            correctSentence = "Please wait for me for 5 minutes.",
            errorCategory = "Waiting for Someone",
            whyWrongEn = "'Wait' needs 'for' before the person you are waiting for.",
            whyWrongHi = "jiska intazar kar rahe hain, Us-se pehle 'for' lgana zaroori hai ('wait for me').",
            speakingTip = "Say: \"I am waiting for my friend.\""
        ),
        PrepositionMistake(
            id = "pm_6",
            incorrectSentence = "I will meet you in Monday.",
            correctSentence = "I will meet you on Monday.",
            errorCategory = "Days of the Week",
            whyWrongEn = "Days of the week always take 'ON', never 'in'.",
            whyWrongHi = "saptah ke dinon (Monday, Sunday) se pehle hamesha 'ON' lagta hai.",
            speakingTip = "Say: \"See you on Friday\", \"The class is on Tuesday\"."
        ),
        PrepositionMistake(
            id = "pm_7",
            incorrectSentence = "I am going to home.",
            correctSentence = "I am going home.",
            errorCategory = "Going Home",
            whyWrongEn = "'Home' acts as an adverb of place with verbs of movement (go, come, drive), so no 'to'.",
            whyWrongHi = "'Home' ke saath gti valee kriyaon (go, come, reach) mein 'to' nahi lgaya jaata.",
            speakingTip = "Say: \"I am going home\", \"I reached home safely\"."
        ),
        PrepositionMistake(
            id = "pm_8",
            incorrectSentence = "She congratulated me for my new job.",
            correctSentence = "She congratulated me on my new job.",
            errorCategory = "Congratulations",
            whyWrongEn = "We congratulate someone 'ON' an achievement or event, not 'for'.",
            whyWrongHi = "Kisi ko upalabdhi ya saphalta par bdhaee dene ke liye 'congratulate ON' ka pryog hota hai.",
            speakingTip = "Say: \"Congratulations on your success!\""
        ),
        PrepositionMistake(
            id = "pm_9",
            incorrectSentence = "He is angry on me.",
            correctSentence = "He is angry with me.",
            errorCategory = "Emotional State with Person",
            whyWrongEn = "We are angry 'WITH' or 'AT' a person, never 'on' a person in standard English.",
            whyWrongHi = "Kisi vyakti se naraz hone par 'angry with me' bola jaata hai, 'on me' nahi.",
            speakingTip = "Say: \"Why are you angry with me?\""
        ),
        PrepositionMistake(
            id = "pm_10",
            incorrectSentence = "I will call you on tomorrow.",
            correctSentence = "I will call you tomorrow.",
            errorCategory = "Time Adverbs (Today/Tomorrow)",
            whyWrongEn = "Words like today, tomorrow, yesterday, tonight do not take prepositions (no 'on').",
            whyWrongHi = "Today, tomorrow, yesterday se pehle Koi Preposition (on, in, at) nahi lagta.",
            speakingTip = "Say: \"I am coming tomorrow\", \"She arrived yesterday\"."
        )
    )
}
