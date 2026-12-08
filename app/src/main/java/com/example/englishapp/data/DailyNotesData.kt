package com.example.englishapp.data

enum class DailyNoteCategory(val displayName: String) {
    ALL("All"),
    GOLDEN_RULES("Golden Rules"),
    SPOKEN_PHRASES("Daily Spoken"),
    COMMON_MISTAKES("Mistakes & Fixes"),
    VOCABULARY("Vocabulary"),
    CHEAT_SHEETS("Cheat Sheets")
}

data class DailyNoteItem(
    val id: String,
    val category: DailyNoteCategory,
    val title: String,
    val ruleOrPhrase: String,
    val explanationEn: String,
    val explanationHi: String,
    val explanationOr: String,
    val exampleEn: String,
    val exampleMeaningHi: String,
    val exampleMeaningOr: String,
    val proTip: String? = null
)

object DailyNotesData {
    val notes: List<DailyNoteItem> = listOf(
        DailyNoteItem(
            id = "dn_1",
            category = DailyNoteCategory.GOLDEN_RULES,
            title = "Never Use 'Did' with Past Tense Verb",
            ruleOrPhrase = "Did + Base Verb (V1)",
            explanationEn = "When using 'did' in questions or negatives, always use the base verb (V1), never the past form (V2).",
            explanationHi = "'Did' ke saath hamesha verb ki 1st form lagti hai, past form (V2) nahi.",
            explanationOr = "'Did' ସହିତ ସର୍ବଦା base verb (V1) ବ୍ୟବହାର କରନ୍ତୁ, past form (V2) ନୁହେଁ।",
            exampleEn = "Did you see that movie? (NOT: Did you saw that movie?)",
            exampleMeaningHi = "Kya aapne woh movie dekhi?",
            exampleMeaningOr = "ଆପଣ ସେହି ଚଳଚ୍ଚିତ୍ର ଦେଖିଲେ କି?",
            proTip = "Remember: 'Did' already shows the past tense, so the main verb stays in base form."
        ),
        DailyNoteItem(
            id = "dn_2",
            category = DailyNoteCategory.SPOKEN_PHRASES,
            title = "Softening a Request Politely",
            ruleOrPhrase = "Could you possibly / Would you mind + V-ing",
            explanationEn = "Use 'Would you mind' or 'Could you possibly' to make requests sound gentle and courteous.",
            explanationHi = "Kisi se vinamrata se kuch kehne ke liye 'Would you mind' ka istemal karein.",
            explanationOr = "ଭଦ୍ର ଭାବରେ ଅନୁରୋଧ କରିବା ପାଇଁ 'Would you mind' ବ୍ୟବହାର କରନ୍ତୁ।",
            exampleEn = "Would you mind closing the window for a moment?",
            exampleMeaningHi = "Kya aap thodi der ke liye khidki band kar denge?",
            exampleMeaningOr = "ଆପଣ କିଛି ସମୟ ପାଇଁ ଝରକା ବନ୍ଦ କରିପାରିବେ କି?",
            proTip = "'Would you mind' is followed by a verb ending in -ing."
        ),
        DailyNoteItem(
            id = "dn_3",
            category = DailyNoteCategory.COMMON_MISTAKES,
            title = "Discuss vs Discuss About",
            ruleOrPhrase = "Discuss + Object (No 'About')",
            explanationEn = "'Discuss' already means to talk about something. Adding 'about' is redundant and incorrect.",
            explanationHi = "'Discuss' ke baad 'about' nahi lagaya jata.",
            explanationOr = "'Discuss' ପରେ 'about' ବ୍ୟବହାର କରନ୍ତୁ ନାହିଁ।",
            exampleEn = "We will discuss the project tomorrow. (NOT: discuss about the project)",
            exampleMeaningHi = "Hum kal project par charcha karenge.",
            exampleMeaningOr = "ଆମେ ଆସନ୍ତାକାଲି ପ୍ରୋଜେକ୍ଟ ଉପରେ ଆଲୋଚନା କରିବା।",
            proTip = "Similarly: 'Enter' (not enter into a room), 'Order' (not order for coffee)."
        ),
        DailyNoteItem(
            id = "dn_4",
            category = DailyNoteCategory.VOCABULARY,
            title = "High-Yield Phrasal Verb: 'Look forward to'",
            ruleOrPhrase = "Look forward to + V-ing / Noun",
            explanationEn = "Expresses eager excitement about a future event. Always followed by a noun or gerund (-ing).",
            explanationHi = "Bhavishya ki kisi baat ke liye utsuk hona. Iske baad verb mein -ing lagta hai.",
            explanationOr = "ଭବିଷ୍ୟତର ଘଟଣା ପାଇଁ ଉତ୍ସାହିତ ହେବା।",
            exampleEn = "I am really looking forward to meeting your family.",
            exampleMeaningHi = "Main aapke parivar se milne ke liye bahut utsuk hoon.",
            exampleMeaningOr = "ମୁଁ ଆପଣଙ୍କ ପରିବାରକୁ ଭେଟିବା ପାଇଁ ବହୁତ ଉତ୍ସାହିତ ଅଛି।",
            proTip = "Say: 'looking forward to hearing from you' (NOT: to hear)."
        ),
        DailyNoteItem(
            id = "dn_5",
            category = DailyNoteCategory.GOLDEN_RULES,
            title = "Subject-Verb: 'Each' and 'Every' are Singular",
            ruleOrPhrase = "Each / Every + Singular Verb",
            explanationEn = "'Each' and 'every' always take a singular verb and singular pronoun, even when referring to many people.",
            explanationHi = "'Each' aur 'Every' ke saath hamesha singular verb aati hai.",
            explanationOr = "'Each' ଏବଂ 'Every' ସହିତ ସର୍ବଦା singular verb ବ୍ୟବହାର ହୁଏ।",
            exampleEn = "Every student has completed the assignment on time.",
            exampleMeaningHi = "Har chhatra ne samay par assignment pura kiya hai.",
            exampleMeaningOr = "ପ୍ରତ୍ୟେକ ଛାତ୍ର ସମୟରେ ଅସାଇନମେଣ୍ଟ ଶେଷ କରିଛନ୍ତି।",
            proTip = "Use 'has' not 'have', 'is' not 'are'."
        ),
        DailyNoteItem(
            id = "dn_6",
            category = DailyNoteCategory.SPOKEN_PHRASES,
            title = "Polite Disagreement in Meetings",
            ruleOrPhrase = "I see your point, but / I respectfully disagree",
            explanationEn = "Acknowledge the other person's view first before presenting your alternative perspective.",
            explanationHi = "Pehle doosre ki baat samjhein, phir shishtata se apna point rakhein.",
            explanationOr = "ପ୍ରଥମେ ଅନ୍ୟର କଥାକୁ ସମ୍ମାନ ଦିଅନ୍ତୁ, ତା'ପରେ ନିଜ ମତ ପ୍ରକାଶ କରନ୍ତୁ।",
            exampleEn = "I see what you mean, but looking at our budget, we should reconsider.",
            exampleMeaningHi = "Aapki baat sahi hai, lekin budget ko dekhte hue humein punarvichar karna chahiye.",
            exampleMeaningOr = "ମୁଁ ଆପଣଙ୍କ କଥା ବୁଝୁଛି, କିନ୍ତୁ ବଜେଟ୍ ଦୃଷ୍ଟିରୁ ଆମେ ପୁନର୍ବିଚାର କରିବା ଉଚିତ।",
            proTip = "Using 'I see your point' removes defensive tension in discussions."
        ),
        DailyNoteItem(
            id = "dn_7",
            category = DailyNoteCategory.COMMON_MISTAKES,
            title = "Since vs For in Time Expressions",
            ruleOrPhrase = "Since + Starting Point | For + Duration",
            explanationEn = "Use 'since' for a specific starting point in time (2020, 9 AM, Monday). Use 'for' for a length of time (3 years, 2 hours).",
            explanationHi = "Shuruat ke samay ke liye 'since' aur samay ki avadhi ke liye 'for' lagta hai.",
            explanationOr = "ନିର୍ଦ୍ଦିଷ୍ଟ ସମୟ ପାଇଁ 'since' ଏବଂ ସମୟ ଅବଧି ପାଇଁ 'for' ବ୍ୟବହାର ହୁଏ।",
            exampleEn = "She has been working here for five years, since 2019.",
            exampleMeaningHi = "Woh yahan paanch saal se kaam kar rahi hai, 2019 se.",
            exampleMeaningOr = "ସେ ଏଠାରେ ପାଞ୍ଚ ବର୍ଷ ଧରି ୨୦୧୯ ମସିହାରୁ କାମ କରୁଛନ୍ତି।",
            proTip = "Since 10 AM (point) vs For 2 hours (duration)."
        ),
        DailyNoteItem(
            id = "dn_8",
            category = DailyNoteCategory.CHEAT_SHEETS,
            title = "Prepositions of Place: At vs On vs In",
            ruleOrPhrase = "At (Exact Spot) → On (Surface/Street) → In (Enclosed/City)",
            explanationEn = "'At' for specific points (at the door), 'On' for surfaces/streets (on the table, on Main St), 'In' for enclosed areas/cities/countries (in the room, in Delhi).",
            explanationHi = "At (nischit sthan) → On (satah/sadak) → In (band jagah/shahar/desh).",
            explanationOr = "At (ନିର୍ଦ୍ଦିଷ୍ଟ ବିନ୍ଦୁ) → On (ପୃଷ୍ଠଭୂମି/ରାସ୍ତା) → In (ଆବଦ୍ଧ ସ୍ଥାନ/ସହର/ଦେଶ)।",
            exampleEn = "I am waiting at the bus stop on MG Road in Bangalore.",
            exampleMeaningHi = "Main Bangalore mein MG Road par bus stop par intezar kar raha hoon.",
            exampleMeaningOr = "ମୁଁ ବାଙ୍ଗାଲୋରର ଏମଜି ରୋଡ୍ ସ୍ଥିତ ବସ୍ ଷ୍ଟପରେ ଅପେକ୍ଷା କରିଛି।",
            proTip = "Small to Large: At the corner → On the avenue → In the country."
        )
    )
}
