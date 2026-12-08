package com.example.englishapp.data

// ══════════════════════════════════════════════════════════════════════════
// DATA MODELS FOR IMPERATIVES & REQUESTS (PART A & B)
// ══════════════════════════════════════════════════════════════════════════

enum class ImperativeCategory {
    BASIC_COMMAND,
    NEGATIVE_COMMAND,
    POLITE_PLEASE,
    CAN_COULD_REQUEST,
    WOULD_MIND_REQUEST,
    PERMISSION_PATTERN
}

enum class FormalityLevel {
    DIRECT,         // Close friends, urgent warnings, clear instructions
    SEMI_POLITE,    // Daily conversational, coworkers, friends
    POLITE,         // Office, strangers, customer service
    VERY_POLITE     // Senior management, formal letters, delicate favors
}

data class ImperativePatternItem(
    val id: String,
    val patternTitle: String,
    val patternTitleHi: String,
    val formula: String,
    val formality: FormalityLevel,
    val purposeEn: String,
    val purposeHi: String,
    val explanationEn: String,
    val explanationHi: String,
    val example1En: String,
    val example1Hi: String,
    val example2En: String,
    val example2Hi: String,
    val spokenTipEn: String,
    val spokenTipHi: String,
    val category: ImperativeCategory
)

data class FormalityScaleItem(
    val id: String,
    val situationContext: String,
    val situationContextHi: String,
    val directCommand: String,
    val directCommandHi: String,
    val semiPolite: String,
    val semiPoliteHi: String,
    val polite: String,
    val politeHi: String,
    val veryPolite: String,
    val veryPoliteHi: String,
    val bestContextEn: String,
    val bestContextHi: String
)

data class ImperativeSituationItem(
    val id: String,
    val situationNameEn: String,
    val situationNameHi: String,
    val contextDescriptionEn: String,
    val contextDescriptionHi: String,
    val tag: String,
    val examples: List<SituationSentenceExample>,
    val dialogue: SituationDialogueItem
)

data class SituationSentenceExample(
    val sentenceEn: String,
    val sentenceHi: String,
    val patternUsed: String,
    val toneNoteEn: String,
    val toneNoteHi: String
)

data class SituationDialogueItem(
    val titleEn: String,
    val titleHi: String,
    val speakerA: String,
    val lineAEn: String,
    val lineAHi: String,
    val speakerB: String,
    val lineBEn: String,
    val lineBHi: String,
    val speakerA2: String? = null,
    val lineA2En: String? = null,
    val lineA2Hi: String? = null,
    val takeawayEn: String,
    val takeawayHi: String
)

// ══════════════════════════════════════════════════════════════════════════
// MASTER DATA OBJECT FOR IMPERATIVES & REQUESTS
// ══════════════════════════════════════════════════════════════════════════

object ImperativesData {

    // ── 1. CORE PATTERNS & NOTES (PART A) ───────────────────────────────────
    val patternsList = listOf(
        ImperativePatternItem(
            id = "imp_basic_v1",
            patternTitle = "1. Basic Imperatives (Base Verb / V1)",
            patternTitleHi = "1. mool aadesh evam nirdesh (Base Verb / V1)",
            formula = "Verb (V1) + Object / Complement",
            formality = FormalityLevel.DIRECT,
            purposeEn = "Direct orders, instructions, steps, urgent warnings, invitations.",
            purposeHi = "seedha aadesh, nirdesh, resipee ke kadam, aapatkaleen chetavnee ya nimantran dene ke liye.",
            explanationEn = "Imperative sentences start directly with the base verb (V1). The subject 'You' is always understood and omitted.",
            explanationHi = "Imperative vakyon ki shuruaat seedhe kriya ke pehle roop (V1) se hotee hai. Ismein karta 'You' chhupa rehta hai.",
            example1En = "Open the door and let some fresh air in.",
            example1Hi = "darwaza kholo aur tazee hawa andar aane do.",
            example2En = "Turn right at the crossroads and take the highway.",
            example2Hi = "chaurahe se daen muden aur haeeve pakaden.",
            spokenTipEn = "Use a neutral, clear voice for instructions. In English, direct imperatives can sound harsh or bossy with strangers unless softened with 'please'.",
            spokenTipHi = "ajanbiyon ya vrishthon ke saath kewal V1 bolna rookha lag sakta hai. vinamrta ke liye 'Please' ya 'Could you' joden.",
            category = ImperativeCategory.BASIC_COMMAND
        ),
        ImperativePatternItem(
            id = "imp_negative",
            patternTitle = "2. Negative Imperatives (Don't / Never + V1)",
            patternTitleHi = "2. nkaratmak nirdesh v mnahee (Don't / Never + V1)",
            formula = "Don't + Verb (V1)  /  Never + Verb (V1)",
            formality = FormalityLevel.DIRECT,
            purposeEn = "Prohibiting an action, safety warnings, and strong advice.",
            purposeHi = "Kisi kaam ko karne se mna karne, chetavnee dene ya mazboot salah ke liye.",
            explanationEn = "Always start with 'Don't' (or 'Never' for permanent rules) followed by the base form of the verb.",
            explanationHi = "hamesha 'Don't' (ya hamesha ki mnahee ke liye 'Never') ke baad kriya ka pehla roop (V1) lgaen.",
            example1En = "Don't touch the iron plate; it is extremely hot!",
            example1Hi = "lohe ki plet ko mat chhuo; Yeh bohot garm hai!",
            example2En = "Never share your banking OTP or passwords with anyone.",
            example2Hi = "Apna bainking OTP ya password kabhi Kisi ke saath sajha n karein.",
            spokenTipEn = "Common Error: Never say 'No do this' or 'Not touch'. Always use 'Don't do this' or 'Don't touch'.",
            spokenTipHi = "galtee se bchen: 'No do' ya 'Not open' galat hai. hamesha 'Don't open' ya 'Never touch' bolen.",
            category = ImperativeCategory.NEGATIVE_COMMAND
        ),
        ImperativePatternItem(
            id = "imp_please",
            patternTitle = "3. Adding 'Please' (Softened Request)",
            patternTitleHi = "3. 'Please' jodakar nivedan bnana",
            formula = "Please + Verb (V1)  OR  Verb (V1) +..., please.",
            formality = FormalityLevel.SEMI_POLITE,
            purposeEn = "Simple everyday polite requests at home, fast food counters, and with friends.",
            purposeHi = "ghar, kauntar, doston ya rozamarra ki batcheet mein saral vinamr nivedan.",
            explanationEn = "Adding 'please' transforms a commanding imperative into a courteous request. It can go at the very start or end.",
            explanationHi = "'Please' lgane se aadesh ek vinamr request mein badal jaata hai. Ise vaky ki shuruaat ya ant mein lga sakte hain.",
            example1En = "Please have a seat and make yourself comfortable.",
            example1Hi = "kripya baith jaie aur aaram se rhie.",
            example2En = "Pass me the water bottle, please.",
            example2Hi = "kripya Mujhe paani ki botal pakada deejie.",
            spokenTipEn = "When placing 'please' at the end of a sentence, add a small spoken pause before it (e.g. 'Pass the salt... please.').",
            spokenTipHi = "jab vaky ke ant mein 'please' aae, toh Us-se pehle ek halka poj (pause) len.",
            category = ImperativeCategory.POLITE_PLEASE
        ),
        ImperativePatternItem(
            id = "imp_can_you",
            patternTitle = "4. Casual Request: 'Can you + V1...?'",
            patternTitleHi = "4. anaupcharik nivedan: 'Can you + V1...?'",
            formula = "Can you + Verb (V1) + Object + (please)?",
            formality = FormalityLevel.SEMI_POLITE,
            purposeEn = "Everyday requests with friends, family members, classmates, and close peers.",
            purposeHi = "doston, parivaar, sahpathiyon aur kreebee logon se rozamarra ke kaam ka request.",
            explanationEn = "'Can you...' is friendly and informal. It asks about someone's willingness or practical ability to do a task.",
            explanationHi = "'Can you...' dostana aur anaupcharik hota hai. Iska upyog apnon aur doston ke saath kiya jaata hai.",
            example1En = "Can you pick up some groceries on your way home?",
            example1Hi = "kya Tum ghar aate samay Kuch kirane ka saman la sakte ho?",
            example2En = "Can you help me move this table for a minute, please?",
            example2Hi = "kya Tum ek minute ke liye is table ko khiskane mein Meri madad kar sakte ho?",
            spokenTipEn = "In natural spoken speech, 'Can you' sounds like /kən jə/. Use it when you are in a casual environment.",
            spokenTipHi = "Yeh dostana mahaul ke liye upyukt hai. aupcharik ya seeniyar ke saamne 'Could you' zyada behatar hai.",
            category = ImperativeCategory.CAN_COULD_REQUEST
        ),
        ImperativePatternItem(
            id = "imp_could_you",
            patternTitle = "5. Polite Request: 'Could you + V1...?'",
            patternTitleHi = "5. vinamr nivedan: 'Could you + V1...?'",
            formula = "Could you + (please) + Verb (V1) + Object?",
            formality = FormalityLevel.POLITE,
            purposeEn = "Office communication, asking strangers, customer service, meetings, and public spaces.",
            purposeHi = "karyalay, ajanbiyon se baat, kastamar sarvis, meetings aur sarvajnik sthanon par vinamr nivedan.",
            explanationEn = "'Could you...' is the standard polite request pattern in English. It sounds much softer and more respectful than 'Can you...'.",
            explanationHi = "'Could you...' English ka sabse lokapriy vinamr treeka hai. Yeh 'Can you' ki tulna mein kheen adhik aadarneey lagta hai.",
            example1En = "Could you please email me the latest project presentation?",
            example1Hi = "kya Aap kripya Mujhe nveenatam project prejenteshan email kar sakte hain?",
            example2En = "Could you tell me how to get to the nearest metro station?",
            example2Hi = "kya Aap Mujhe bta sakte hain ki nikatatam metro station kaise phunchen?",
            spokenTipEn = "Even though 'could' is past form of can, in requests it refers to the PRESENT moment with higher politeness!",
            spokenTipHi = "dhyan den: request karte samay 'Could' bhootkal nahi, balki vartman ka atyant vinamr roop hota hai!",
            category = ImperativeCategory.CAN_COULD_REQUEST
        ),
        ImperativePatternItem(
            id = "imp_would_you",
            patternTitle = "6. Formal Request: 'Would you / Would you please...?'",
            patternTitleHi = "6. aupcharik v aadarneey nivedan: 'Would you / Would you please...?'",
            formula = "Would you + (please) + Verb (V1) + Object?",
            formality = FormalityLevel.POLITE,
            purposeEn = "Formal office correspondence, asking customers, senior management, and formal invitations.",
            purposeHi = "aupcharik patrachar, grahkon se batcheet, vrishth adhikariyon aur aupcharik aayojnon mein.",
            explanationEn = "'Would you...' asks for willingness with high respect and courteous decorum.",
            explanationHi = "'Would you...' Kisi ki sahamti ya sahayata bohot aadar aur samman ke saath mangta hai.",
            example1En = "Would you please sign the document at the bottom of the page?",
            example1Hi = "kya Aap kripya prishth ke neeche dastavez par hastakshar krenge?",
            example2En = "Would you hold the elevator for a second, please?",
            example2Hi = "kya Aap kripya ek sekand ke liye lipht rokenge?",
            spokenTipEn = "Common pairing: 'Would you mind...' is even softer. See next pattern for the gold standard of politeness.",
            spokenTipHi = "aupcharik batcheet mein 'Would you' bohot hi shisht aur sammanit sunaee deta hai.",
            category = ImperativeCategory.WOULD_MIND_REQUEST
        ),
        ImperativePatternItem(
            id = "imp_would_you_mind",
            patternTitle = "7. Ultra-Polite: 'Would you mind + V-ing...?'",
            patternTitleHi = "7. sarvochch vinamrta: 'Would you mind + V-ing...?'",
            formula = "Would you mind + Verb (-ing) + Object?  /  Do you mind + Verb (-ing)...?",
            formality = FormalityLevel.VERY_POLITE,
            purposeEn = "Asking big favors, requesting someone to adjust, asking people to lower volume or open a window.",
            purposeHi = "badi madad mangne, Kisi ko asuvidha phunchae bina badlav ka nivedan karne ke liye (khidki kholna, aavaz dheemee karna).",
            explanationEn = "Literally means 'Will it trouble/bother you if you do this?'. Crucial Rule: Always use the -ing form of the verb after 'mind'.",
            explanationHi = "Iska arth hai: 'kya Aapko bura toh nahi lgega yadi Aap...?'. svarn niyam: 'mind' ke baad hamesha kriya mein -ing lagta hai!",
            example1En = "Would you mind closing the window? There is a cold draft.",
            example1Hi = "kya Aap khidki band karne ka kasht krenge? thandee hawa aa rahi hai.",
            example2En = "Would you mind repeating that last sentence, please?",
            example2Hi = "kya Aap kripya Woh aakhiree vaky dobara dohrane ka kasht krenge?",
            spokenTipEn = "CRITICAL ANSWERING RULE: If you AGREE to help, you say 'No, not at all!' or 'Sure, I'd be happy to!'. Saying 'Yes' means 'Yes, I mind (I refuse)!'",
            spokenTipHi = "jawab dene ka zaroori niyam: madad ke liye taiyar hone par khen 'No, not at all!' (Mujhe Koi aapatti nahi). 'Yes' kahne ka matalab hoga 'haan, Mujhe aapatti hai'!",
            category = ImperativeCategory.WOULD_MIND_REQUEST
        ),
        ImperativePatternItem(
            id = "imp_may_i",
            patternTitle = "8. Asking Permission: 'May I / Could I / Can I...?'",
            patternTitleHi = "8. anumti mangna: 'May I / Could I / Can I...?'",
            formula = "May I / Could I / Can I + Verb (V1) + Object?",
            formality = FormalityLevel.POLITE,
            purposeEn = "Asking permission for yourself to do something (vs. asking someone else to do something).",
            purposeHi = "Swayam Kuch karne ke liye anumti mangna (n ki doosre se kaam karvana).",
            explanationEn = "Permission uses 'I' (May I sit here?), whereas Requests use 'You' (Could you sit down?). 'May I' is formal, 'Could I' is polite, 'Can I' is casual.",
            explanationHi = "anumti (Permission) mein 'I' aata hai (May I come in?), jabki nivedan (Request) mein 'You' aata hai (Could you help me?).",
            example1En = "May I ask a quick question regarding the project timeline?",
            example1Hi = "kya Main project ki samay seema ke sanbandh mein ek tvrit prashn poochh sakta hoon?",
            example2En = "Could I borrow your charger for thirty minutes, please?",
            example2Hi = "kya Main kripya tees minute ke liye Aapka charjar le sakta hoon?",
            spokenTipEn = "Remember the golden distinction: 'May I / Could I' = ME doing it (Permission). 'Could you / Would you' = YOU doing it (Request).",
            spokenTipHi = "antar yad rakhein: 'May I / Can I' = Main kroon (anumti). 'Could you / Would you' = Aap karein (request).",
            category = ImperativeCategory.PERMISSION_PATTERN
        )
    )

    // ── 2. FORMALITY & TONE COMPARISON SCALE ────────────────────────────────
    val formalityScale = listOf(
        FormalityScaleItem(
            id = "scale_water",
            situationContext = "Asking for a glass of water",
            situationContextHi = "paani ka ek gilas mangna",
            directCommand = "Give me water.",
            directCommandHi = "Mujhe paani do. (kthor/aadesh)",
            semiPolite = "Give me some water, please.",
            semiPoliteHi = "kripya Mujhe thoda paani den. (ghar/doston mein)",
            polite = "Could you please give me a glass of water?",
            politeHi = "kya Aap kripya Mujhe ek gilas paani de sakte hain? (sabhy/office)",
            veryPolite = "Would you mind getting me a glass of water, please?",
            veryPoliteHi = "kya Aap Mujhe ek gilas paani dene ka kasht krenge? (atyant vinamr)",
            bestContextEn = "Use 'Could you please...' for standard polite English in restaurants and offices.",
            bestContextHi = "restran aur karyalyon mein 'Could you please...' sabse santulit aur aadarsh vaky hai."
        ),
        FormalityScaleItem(
            id = "scale_window",
            situationContext = "Asking someone to open a window in a crowded room",
            situationContextHi = "bheed bhre kamre mein khidki kholne ka nivedan",
            directCommand = "Open the window.",
            directCommandHi = "khidki kholo. (seedha nirdesh)",
            semiPolite = "Can you open the window, please?",
            semiPoliteHi = "kya Tum khidki khol sakte ho? (dostana)",
            polite = "Could you please open the window?",
            politeHi = "kya Aap kripya khidki khol denge? (sabhy)",
            veryPolite = "Would you mind opening the window? It's a bit warm here.",
            veryPoliteHi = "kya Aapko khidki kholne mein Koi aapatti toh nahi? (atyant aadarneey)",
            bestContextEn = "Use 'Would you mind opening...' when the other person is sitting closer to the window.",
            bestContextHi = "jab doosra vyakti khidki ke paas baitha ho toh 'Would you mind opening...' sabse sammanajanak hai."
        ),
        FormalityScaleItem(
            id = "scale_email",
            situationContext = "Asking a colleague for an updated report",
            situationContextHi = "sahakarmee se apdeted riport mangna",
            directCommand = "Send me the report now.",
            directCommandHi = "Mujhe riport abhi bhejo. (bosee)",
            semiPolite = "Please send me the report today.",
            semiPoliteHi = "kripya aaj Mujhe riport bhej den. (sadharan email)",
            polite = "Could you send me the updated report when ready?",
            politeHi = "taiyar hone par kya Aap Mujhe apdeted riport bhej skenge?",
            veryPolite = "Would you be kind enough to share the report at your earliest convenience?",
            veryPoliteHi = "kya Aap Apni suvidhanusar riport sajha karne ki kripa krenge? (aupcharik)",
            bestContextEn = "In corporate emails, 'Could you please send...' achieves great cooperation without sounding pushy.",
            bestContextHi = "karyalyeen email mein 'Could you please send...' bina dbav bnae bohot prbhavee hota hai."
        )
    )

    // ── 3. REAL-LIFE SITUATIONS & MINI DIALOGUES (PART B) ────────────────────
    val realLifeSituations = listOf(
        ImperativeSituationItem(
            id = "sit_home",
            situationNameEn = "1. Home & Family",
            situationNameHi = "1. ghar aur parivaar (Home & Family)",
            contextDescriptionEn = "Chores, dinner table requests, waking up, sharing gadgets, and helping parents.",
            contextDescriptionHi = "ghreloo kaam, khane ki table, subah uthna, upakaran sajha karna aur mata-pita ki madad.",
            tag = "Home",
            examples = listOf(
                SituationSentenceExample(
                    sentenceEn = "Please pass the salt and pepper across the table.",
                    sentenceHi = "kripya table par se namak aur kalee mirch idhar badha deejie.",
                    patternUsed = "Please + V1",
                    toneNoteEn = "Standard polite mealtime etiquette.",
                    toneNoteHi = "bhojan ke samay ka manak shishtachar."
                ),
                SituationSentenceExample(
                    sentenceEn = "Don't forget to turn off the water heater before you leave.",
                    sentenceHi = "nikalne se pehle geezar band karna mat bhoolna.",
                    patternUsed = "Don't + V1",
                    toneNoteEn = "Helpful reminder for family safety and energy saving.",
                    toneNoteHi = "suraksha aur bijlee bchane ke liye parivaar ka zaroori rimaindar."
                ),
                SituationSentenceExample(
                    sentenceEn = "Can you lower the TV volume a little bit, please?",
                    sentenceHi = "kya Tum teevee ki aavaz thodi kam kar sakte ho, pleej?",
                    patternUsed = "Can you + V1...?",
                    toneNoteEn = "Casual, polite request to siblings or family.",
                    toneNoteHi = "bhai-bahnon ya parivaar se sahaj vinamr request."
                )
            ),
            dialogue = SituationDialogueItem(
                titleEn = "Morning Chores Before Leaving",
                titleHi = "ghar se nikalne se pehle subah ke kaam",
                speakerA = "Mother",
                lineAEn = "Rohan, please finish your breakfast quickly, and don't leave your wet towel on the bed.",
                lineAHi = "rohan, kripya Apna breakfast jaldi khatm karo, aur Apna geela tauliya bistar par mat chhodna.",
                speakerB = "Rohan",
                lineBEn = "Sure Mom, I will hang it up right now. Could you pack an extra apple in my lunchbox, please?",
                lineBHi = "zaroor maa, Main Ise abhi tang deta hoon. kya Aap kripya Mere lanchboks mein ek atirikt seb rakh dengee?",
                speakerA2 = "Mother",
                lineA2En = "Of course dear. Also, remember to lock the front balcony door before you head out.",
                lineA2Hi = "zaroor beta. Iske alawa, bahar nikalne se pehle saamne ki balaknee ka darwaza lok karna yad rakhna.",
                takeawayEn = "Notice how the mother combines a direct instruction with 'please' and 'don't', while Rohan uses 'Could you... please?' to ask a sweet favor.",
                takeawayHi = "dekhen kaise maa ne 'please' aur 'don't' ke saath nirdesh diya, aur rohan ne 'Could you... please?' se vinamrta se atirikt seb manga."
            )
        ),
        ImperativeSituationItem(
            id = "sit_work",
            situationNameEn = "2. Workplace & Office",
            situationNameHi = "2. karyasthal aur karyalay (Workplace & Office)",
            contextDescriptionEn = "Meetings, deadlines, scheduling calls, requesting documents, and collaborating with team members.",
            contextDescriptionHi = "meetings, dedlain, kol shedyool karna, dastavez mangna aur teem ke saath kaam karna.",
            tag = "Workplace",
            examples = listOf(
                SituationSentenceExample(
                    sentenceEn = "Could you please review the attached proposal before the client call?",
                    sentenceHi = "kya Aap kripya klaint kol se pehle sanlagn prastav ki smeeksha kar sakte hain?",
                    patternUsed = "Could you please + V1...?",
                    toneNoteEn = "Professional, non-imposing request to a colleague.",
                    toneNoteHi = "sahakarmee se kaam karvane ka peshevar aur aadarneey treeka."
                ),
                SituationSentenceExample(
                    sentenceEn = "Would you mind joining our quick sync five minutes early?",
                    sentenceHi = "kya Aap Hamari tvrit meeting mein paanch minute pehle judne ka kasht krenge?",
                    patternUsed = "Would you mind + V-ing...?",
                    toneNoteEn = "Ultra-polite request asking someone to adjust their time.",
                    toneNoteHi = "samay mein halka badlav karne ke liye bohot hi shisht request."
                ),
                SituationSentenceExample(
                    sentenceEn = "Please mute your microphone while the speaker is presenting.",
                    sentenceHi = "jab vakta prastuti de rahe hon toh kripya Apna maik myoot rakhein.",
                    patternUsed = "Please + V1",
                    toneNoteEn = "Standard meeting house-rule directive.",
                    toneNoteHi = "onlain meeting ka samany aur spasht nirdesh."
                )
            ),
            dialogue = SituationDialogueItem(
                titleEn = "Collaborating on Project Deadline",
                titleHi = "project dedlain par sahakarmiyon ki charcha",
                speakerA = "Neha",
                lineAEn = "Hi Vikram, could you please send me the final financial charts by 3:00 PM?",
                lineAHi = "namaste vikram, kya Aap kripya dopahar 3:00 bje tak Mujhe antim vitteey chart bhej sakte hain?",
                speakerB = "Vikram",
                lineBEn = "I am finalizing the last column right now. Would you mind checking the introductory slides in the meantime?",
                lineBHi = "Main abhi antim kolam poora kar raha hoon. kya Aap is beech shuruaatee slaids ki janch karne ka kasht krengee?",
                speakerA2 = "Neha",
                lineA2En = "Not at all, I'd be happy to! Please ping me as soon as the numbers are ready.",
                lineA2Hi = "bilkul nahi (Mujhe Koi aapatti nahi), Mujhe khushee hogi! jaise hi aankade taiyar hon kripya Mujhe message kar deejiega.",
                takeawayEn = "CRITICAL: When Vikram asked 'Would you mind checking...', Neha replied 'Not at all!' (meaning 'Yes, I will gladly check it').",
                takeawayHi = "zaroori: jab vikram ne 'Would you mind checking...' poochha, toh neha ne 'Not at all!' kha (arthat 'Mujhe bilkul bura nahi lgega, Main khushee se dekhoongee')."
            )
        ),
        ImperativeSituationItem(
            id = "sit_travel",
            situationNameEn = "3. Travel & Transit",
            situationNameHi = "3. yatra aur aavagaman (Travel & Transit)",
            contextDescriptionEn = "Airport check-in, asking directions, train seat adjustments, and luggage assistance.",
            contextDescriptionHi = "airport chek-in, raasta poochna, train seet badalna aur saman uthane mein madad.",
            tag = "Travel",
            examples = listOf(
                SituationSentenceExample(
                    sentenceEn = "Excuse me, could you tell me where platform number 4 is?",
                    sentenceHi = "maf keejiega, kya Aap Mujhe bta sakte hain ki pletaform nanbar 4 kahan hai?",
                    patternUsed = "Could you tell me...?",
                    toneNoteEn = "Polite inquiry to station staff or fellow commuter.",
                    toneNoteHi = "yatree ya station staf se vinamr poochhtachh."
                ),
                SituationSentenceExample(
                    sentenceEn = "Would you mind swapping seats so my child can sit next to me?",
                    sentenceHi = "kya Aap seet badalne ka kasht krenge taaki Mera bachha Mere bagal mein baith sake?",
                    patternUsed = "Would you mind + V-ing...?",
                    toneNoteEn = "Polite request to a stranger on an airplane or train.",
                    toneNoteHi = "viman ya train mein sahyatree se seet badalne ka shisht nivedan."
                ),
                SituationSentenceExample(
                    sentenceEn = "Please keep your boarding pass and national ID ready.",
                    sentenceHi = "kripya Apna bording paas aur pahchan patr taiyar rakhein.",
                    patternUsed = "Please + V1",
                    toneNoteEn = "Official airport announcement instruction.",
                    toneNoteHi = "airport suraksha ghoshna ka spasht nirdesh."
                )
            ),
            dialogue = SituationDialogueItem(
                titleEn = "Placing Heavy Luggage in Overhead Bin",
                titleHi = "oopree kebin mein bharee saman rakhna",
                speakerA = "Priya",
                lineAEn = "Excuse me, could you give me a hand with this heavy trolley bag, please?",
                lineAHi = "maf keejiega, kya Aap kripya is bharee trolee bag ko uthane mein Meri thodi madad kar sakte hain?",
                speakerB = "Co-passenger",
                lineBEn = "Sure, absolutely! Let me lift it up for you.",
                lineBHi = "zaroor, bilkul! Main Ise Aapke liye upar rakh deta hoon.",
                speakerA2 = "Priya",
                lineA2En = "Thank you so much, that's very kind of you!",
                lineA2Hi = "Aapka bohot-bohot dhanyvad, Aapki bohot meharbanee!",
                takeawayEn = "Starting with 'Excuse me' followed by 'Could you give me a hand, please?' is the most natural way to ask strangers for a quick physical favor.",
                takeawayHi = "ajanbiyon se madad mangne ke liye 'Excuse me' ke saath 'Could you give me a hand, please?' sabse svabhavik aur shisht treeka hai."
            )
        ),
        ImperativeSituationItem(
            id = "sit_shopping",
            situationNameEn = "4. Shopping & Dining",
            situationNameHi = "4. khreedaree aur restran (Shopping & Dining)",
            contextDescriptionEn = "Ordering meals, asking for menu items, checking clothing sizes, asking for the bill, and requesting bills/receipts.",
            contextDescriptionHi = "khana ordar karna, menyoo poochna, kapadon ka saiz dekhna, bil mangna aur rseed lena.",
            tag = "Shopping",
            examples = listOf(
                SituationSentenceExample(
                    sentenceEn = "Could we have the bill, please?",
                    sentenceHi = "kya Humein bil mil sakta hai, pleej?",
                    patternUsed = "Could we have...?",
                    toneNoteEn = "The #1 native phrase for asking for the check at restaurants.",
                    toneNoteHi = "restran mein bil mangne ka sabse lokapriy aur svabhavik vaky."
                ),
                SituationSentenceExample(
                    sentenceEn = "Can I try this shirt on in size Medium?",
                    sentenceHi = "kya Main meediyam saiz mein Yeh shart pahanakar dekh sakta hoon?",
                    patternUsed = "Can I + V1...?",
                    toneNoteEn = "Customer asking permission in a retail store fitting room.",
                    toneNoteHi = "dukaan mein trayal room mein kapde aazmane ki anumti mangna."
                ),
                SituationSentenceExample(
                    sentenceEn = "Please make the soup less spicy and don't add extra butter.",
                    sentenceHi = "kripya soop ko kam teekha bnaen aur atirikt makkhan n dalen.",
                    patternUsed = "Please + V1 and Don't + V1",
                    toneNoteEn = "Polite dietary customization instruction to a waiter.",
                    toneNoteHi = "vetar ko bhojan taiyar karne ke sanbandh mein vishesh nirdesh."
                )
            ),
            dialogue = SituationDialogueItem(
                titleEn = "Ordering at a Cafe",
                titleHi = "kaife mein coffee ka ordar dena",
                speakerA = "Customer",
                lineAEn = "Hi, could I get a large cappuccino with oat milk, please?",
                lineAHi = "namaste, kya Mujhe kripya ot milk ke saath ek larj kaipucheeno mil sakta hai?",
                speakerB = "Barista",
                lineBEn = "Sure thing! Would you like that with sugar or caramel syrup?",
                lineBHi = "bilkul! kya Aap Ise cheeni ya karmel sirap ke saath pasand krenge?",
                speakerA2 = "Customer",
                lineA2En = "Just a little caramel, please. Also, could you warm up this blueberry muffin for me?",
                lineA2Hi = "bus thoda sa karmel, pleej. Iske alawa, kya Aap Mere liye is mafin ko halka garm kar sakte hain?",
                takeawayEn = "In cafes, use 'Could I get... please?' to order politely and 'Could you warm up...?' for a special service request.",
                takeawayHi = "kaife ya restran mein ordar karne ke liye 'Could I get... please?' aur seva ke liye 'Could you...?' sabse steek hai."
            )
        ),
        ImperativeSituationItem(
            id = "sit_phone",
            situationNameEn = "5. Phone Calls & Reception",
            situationNameHi = "5. phone kol aur risepshan (Phone Calls & Reception)",
            contextDescriptionEn = "Holding the line, speaking slowly, leaving messages, transferring calls, and network clarifications.",
            contextDescriptionHi = "hold par rakhna, dheere bolne ka request, sandesh chhodna, kol transaphar aur aavaz n aane par kahna.",
            tag = "Phone",
            examples = listOf(
                SituationSentenceExample(
                    sentenceEn = "Could you please hold the line for a moment while I check the file?",
                    sentenceHi = "fail dekhte samay kya Aap kripya ek kshan ke liye lain par bne rhenge?",
                    patternUsed = "Could you please + V1...?",
                    toneNoteEn = "Professional telephone customer handling phrase.",
                    toneNoteHi = "phone par grahak ko hold par rakhne ka peshevar treeka."
                ),
                SituationSentenceExample(
                    sentenceEn = "Could you speak a little louder, please? The connection is breaking up.",
                    sentenceHi = "kya Aap kripya thoda tez bol sakte hain? netavark kat raha hai.",
                    patternUsed = "Could you + V1...?",
                    toneNoteEn = "Polite solution to poor mobile reception.",
                    toneNoteHi = "khrab netavark par aavaz saph sunne ka vinamr request."
                ),
                SituationSentenceExample(
                    sentenceEn = "Would you mind asking Mr. Sharma to call me back when he is free?",
                    sentenceHi = "kya Aap sharma ji se phree hone par Mujhe vapas kol karne ke liye kah denge?",
                    patternUsed = "Would you mind + V-ing...?",
                    toneNoteEn = "Leaving a polite callback message with an assistant.",
                    toneNoteHi = "shayak ya risepshnist ke paas kolbaik sandesh chhodna."
                )
            ),
            dialogue = SituationDialogueItem(
                titleEn = "Calling the Doctor's Clinic",
                titleHi = "doctor ke klinik mein phone karna",
                speakerA = "Patient",
                lineAEn = "Hello, could I schedule an appointment with Dr. Mehta for tomorrow afternoon, please?",
                lineAHi = "namaste, kya Main kal dopahar ke liye do. mehta ke saath apointment le sakta hoon?",
                speakerB = "Receptionist",
                lineBEn = "Certainly! Could you please hold on for thirty seconds while I open the schedule calendar?",
                lineBHi = "zaroor! jab tak Main kailendar kholtee hoon, kya Aap kripya tees sekand ke liye hold krenge?",
                speakerA2 = "Patient",
                lineA2En = "Sure, no problem at all. Take your time.",
                lineA2Hi = "haan, bilkul Koi baat nahi. Aap aaram se samay leejie.",
                takeawayEn = "Use 'Could I schedule...?' (permission/request for yourself) and 'Could you hold on...?' (asking the caller to wait courteously).",
                takeawayHi = "apointment lene ke liye 'Could I...?' aur kolar ko intazar krane ke liye 'Could you hold on...?' ka pryog karein."
            )
        ),
        ImperativeSituationItem(
            id = "sit_public",
            situationNameEn = "6. Daily Public Situations & Courtesies",
            situationNameHi = "6. sarvajnik sthan aur samany shishtachar (Public Courtesies)",
            contextDescriptionEn = "Queue management, asking strangers for a pen, elevator etiquette, and library silence.",
            contextDescriptionHi = "ktar mein vyavastha, ajanbiyon se pen mangna, lipht shishtachar aur laibreree mein shanti.",
            tag = "Public",
            examples = listOf(
                SituationSentenceExample(
                    sentenceEn = "Excuse me, could I borrow your pen for just a second to sign this form?",
                    sentenceHi = "maf keejiega, kya Main is phorm par hastakshar ke liye bus ek sekand Aapka pen le sakta hoon?",
                    patternUsed = "Could I borrow...?",
                    toneNoteEn = "Quick courtesy when filling bank or courier forms.",
                    toneNoteHi = "bank ya kooriyar phorm bharte samay pen mangne ka shisht treeka."
                ),
                SituationSentenceExample(
                    sentenceEn = "Please stand behind the yellow safety line.",
                    sentenceHi = "kripya peelee suraksha rekha ke peeche khade rhen.",
                    patternUsed = "Please + V1",
                    toneNoteEn = "Public metro / railway safety directive.",
                    toneNoteHi = "metro station ki sarvajnik suraksha ka nirdesh."
                ),
                SituationSentenceExample(
                    sentenceEn = "Would you mind stepping inside the elevator so others can fit?",
                    sentenceHi = "kya Aap lipht mein thoda andar hone ka kasht krenge taaki doosre bhi aa sken?",
                    patternUsed = "Would you mind + V-ing...?",
                    toneNoteEn = "Polite request in crowded elevators or buses.",
                    toneNoteHi = "bheed bhree lipht ya bus mein jagah bnane ka atyant aadarneey treeka."
                )
            ),
            dialogue = SituationDialogueItem(
                titleEn = "Queue at the Bank Counter",
                titleHi = "bank kauntar par ktar",
                speakerA = "Customer A",
                lineAEn = "Excuse me sir, please maintain a single queue so everyone gets served in turn.",
                lineAHi = "maf keejiega mhoday, kripya ek hi ktar bnae rakhein taaki Sabhi ki baree aa sake.",
                speakerB = "Customer B",
                lineBEn = "Oh, I apologize! I didn't realize the queue started back there. Let me step behind.",
                lineBHi = "are, Mujhe khed hai! Mujhe nahi pta tha ki ktar peeche se shuroo ho rahi hai. Main peeche aa jaata hoon.",
                speakerA2 = "Customer A",
                lineA2En = "Thank you very much. We appreciate your cooperation!",
                lineA2Hi = "bohot-bohot dhanyvad. Aapke sahyog ki Hum srahna karte hain!",
                takeawayEn = "Firm yet polite public reminders work best when framed with 'Excuse me, please...' rather than harsh direct commands.",
                takeawayHi = "sarvajnik sthanon par Kisi ko tokte samay 'Excuse me, please...' kahne se vivad nahi hota aur kaam ban jaata hai."
            )
        )
    )
}
