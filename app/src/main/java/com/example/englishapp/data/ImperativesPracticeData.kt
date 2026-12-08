package com.example.englishapp.data

// ══════════════════════════════════════════════════════════════════════════
// DATA MODELS FOR IMPERATIVES & REQUESTS PRACTICE (PART C)
// ══════════════════════════════════════════════════════════════════════════

// 1. Changing Commands to Polite Requests
data class CommandConverterItem(
    val id: String,
    val directCommand: String,
    val directCommandHi: String,
    val contextNote: String,
    val optionA: String,
    val optionB: String,
    val optionC: String,
    val correctIndex: Int,
    val bestPoliteForm: String,
    val explanationEn: String,
    val explanationHi: String
)

// 2. Choosing Correct Phrase / Formality Matcher
data class PhraseChoiceItem(
    val id: String,
    val promptSituationEn: String,
    val promptSituationHi: String,
    val contextTag: String,
    val optionA: String,
    val optionB: String,
    val optionC: String,
    val correctIndex: Int,
    val explanationEn: String,
    val explanationHi: String
)

// 3. Fill-in-the-Blanks
data class ImperativeFillBlankItem(
    val id: String,
    val sentenceWithBlank: String,
    val sentenceHi: String,
    val options: List<String>,
    val correctIndex: Int,
    val grammarRuleEn: String,
    val grammarRuleHi: String
)

// 4. Complete the Conversation
data class ConversationPracticeItem(
    val id: String,
    val situationTitleEn: String,
    val situationTitleHi: String,
    val speakerA: String,
    val promptEn: String,
    val promptHi: String,
    val speakerB: String,
    val options: List<String>,
    val correctIndex: Int,
    val conversationalTipEn: String,
    val conversationalTipHi: String
)

// 5. Permission vs. Request Practice
data class PermissionVsRequestItem(
    val id: String,
    val sentenceEn: String,
    val sentenceHi: String,
    val isPermission: Boolean, // true = Asking Permission (May I / Can I), false = Making a Request (Could you / Would you)
    val subjectDoingAction: String,
    val keyIndicatorEn: String,
    val keyIndicatorHi: String
)

// 6. Direct vs. Polite Identification
data class DirectVsPoliteItem(
    val id: String,
    val sentenceEn: String,
    val sentenceHi: String,
    val toneCategory: String, // "Direct Command", "Polite Request", "Very Polite / Formal"
    val suitableForEn: String,
    val suitableForHi: String
)

// 7. Identify the Function
data class IdentifyFunctionItem(
    val id: String,
    val sentenceEn: String,
    val sentenceHi: String,
    val functionType: String, // "Order / Command", "Polite Request", "Warning / Prohibition", "Friendly Invitation / Advice", "Permission"
    val explanationEn: String,
    val explanationHi: String
)

// 8. Error Correction Task
data class ImperativeErrorCorrectionItem(
    val id: String,
    val incorrectSentence: String,
    val correctSentence: String,
    val incorrectSentenceHi: String,
    val errorTag: String,
    val ruleEn: String,
    val ruleHi: String
)

// 9. Real-Life Speaking Situation Prompt
data class SpeakingSituationPrompt(
    val id: String,
    val scenarioTitleEn: String,
    val scenarioTitleHi: String,
    val situationSetupEn: String,
    val situationSetupHi: String,
    val yourGoalEn: String,
    val yourGoalHi: String,
    val modelPhraseEn: String,
    val modelPhraseHi: String,
    val proTipEn: String,
    val proTipHi: String
)

// 10. Mixed Review Quiz
data class ImperativesQuizQuestion(
    val id: String,
    val questionEn: String,
    val questionHi: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanationEn: String,
    val explanationHi: String,
    val conceptTag: String
)

// ══════════════════════════════════════════════════════════════════════════
// PRACTICE REPOSITORY
// ══════════════════════════════════════════════════════════════════════════

object ImperativesPracticeData {

    // ── 1. COMMAND TO POLITE REQUEST CONVERTER (8 Items) ────────────────────
    val commandConverters = listOf(
        CommandConverterItem(
            id = "conv_1",
            directCommand = "Shut the window.",
            directCommandHi = "khidki band karo.",
            contextNote = "In an office meeting with cool wind blowing",
            optionA = "Shut the window quickly!",
            optionB = "Could you please shut the window?",
            optionC = "You shut window now.",
            correctIndex = 1,
            bestPoliteForm = "Could you please shut the window? / Would you mind shutting the window?",
            explanationEn = "'Could you please + V1...?' is standard courteous professional English.",
            explanationHi = "office meeting mein 'Could you please shut the window?' sabse shaleen treeka hai."
        ),
        CommandConverterItem(
            id = "conv_2",
            directCommand = "Send me the bill.",
            directCommandHi = "Mujhe bil bhejo.",
            contextNote = "At a nice sit-down restaurant",
            optionA = "Could we have the bill, please?",
            optionB = "Bring me the bill immediately.",
            optionC = "Bill you give me now.",
            correctIndex = 0,
            bestPoliteForm = "Could we have the bill, please?",
            explanationEn = "In restaurants, 'Could we have the bill, please?' is the most natural polite expression.",
            explanationHi = "restran mein bil mangne ka sabse svabhavik aur sabhy treeka 'Could we have the bill, please?' hai."
        ),
        CommandConverterItem(
            id = "conv_3",
            directCommand = "Move your bag.",
            directCommandHi = "Apna bag htao.",
            contextNote = "On a crowded commuter bus or train",
            optionA = "Take your bag away now.",
            optionB = "Would you mind moving your bag a little so I can sit?",
            optionC = "Why your bag is here?",
            correctIndex = 1,
            bestPoliteForm = "Would you mind moving your bag, please?",
            explanationEn = "Use 'Would you mind + V-ing...' to ask a stranger to make an adjustment peacefully.",
            explanationHi = "ajanbee se seet ya bag khiskane ka request 'Would you mind moving...' se sarvottam hota hai."
        ),
        CommandConverterItem(
            id = "conv_4",
            directCommand = "Wait for me.",
            directCommandHi = "Mera intazar karo.",
            contextNote = "To a coworker walking to the cafeteria",
            optionA = "Could you wait for me for a minute, please?",
            optionB = "You must wait for me!",
            optionC = "Don't walk without me.",
            correctIndex = 0,
            bestPoliteForm = "Could you wait for me for a minute, please?",
            explanationEn = "'Could you wait for me...?' is friendly, warm, and polite.",
            explanationHi = "sahakarmee ko rukne ke liye kahne ka aadarneey aur sahaj treeka 'Could you wait...?' hai."
        ),
        CommandConverterItem(
            id = "conv_5",
            directCommand = "Repeat what you said.",
            directCommandHi = "jo kha Use dohrao.",
            contextNote = "On an international Zoom call with audio glitch",
            optionA = "Repeat that again.",
            optionB = "Would you mind repeating that last sentence, please?",
            optionC = "Say again louder.",
            correctIndex = 1,
            bestPoliteForm = "Would you mind repeating that, please?",
            explanationEn = "'Would you mind repeating that...?' sounds professional and non-blaming.",
            explanationHi = "kol par baat n sunaee dene par 'Would you mind repeating...' bohot hi sammanajanak lagta hai."
        ),
        CommandConverterItem(
            id = "conv_6",
            directCommand = "Give me your pen.",
            directCommandHi = "Mujhe Apna pen do.",
            contextNote = "At a bank counter while filling a deposit slip",
            optionA = "Excuse me, could I borrow your pen for a moment?",
            optionB = "Pen give to me please.",
            optionC = "Give pen now.",
            correctIndex = 0,
            bestPoliteForm = "Could I borrow your pen for a moment, please?",
            explanationEn = "Instead of 'give me', native speakers politely ask 'Could I borrow your pen?'.",
            explanationHi = "pen mangte samay 'Give me' ki jagah 'Could I borrow your pen?' bolna uchch shishtachar hai."
        ),
        CommandConverterItem(
            id = "conv_7",
            directCommand = "Sign here.",
            directCommandHi = "yahan hastakshar karo.",
            contextNote = "A courier executive handing over a parcel",
            optionA = "Could you please sign right here?",
            optionB = "You must sign fast.",
            optionC = "Put signature now.",
            correctIndex = 0,
            bestPoliteForm = "Could you please sign here?",
            explanationEn = "'Could you please sign here?' delivers professional customer service.",
            explanationHi = "grahak se hastakshar karvate samay 'Could you please sign here?' sarvottam hai."
        ),
        CommandConverterItem(
            id = "conv_8",
            directCommand = "Stop talking so loudly.",
            directCommandHi = "itnee tez bolna band karo.",
            contextNote = "In a quiet hospital waiting room or library",
            optionA = "Be quiet now!",
            optionB = "Would you mind lowering your voice a bit, please?",
            optionC = "Shut up your mouth.",
            correctIndex = 1,
            bestPoliteForm = "Would you mind lowering your voice, please?",
            explanationEn = "Asking someone to lower their voice with 'Would you mind lowering...' prevents unnecessary confrontation.",
            explanationHi = "shanti bnae rakhne ke liye tokte samay 'Would you mind lowering your voice...' sabse sabhy hai."
        )
    )

    // ── 2. CHOOSE THE CORRECT PHRASE / FORMALITY MATCHER (8 Items) ──────────
    val phraseChoices = listOf(
        PhraseChoiceItem(
            id = "phr_1",
            promptSituationEn = "You are meeting the CEO of a multinational client. You want to ask for 5 minutes of their time.",
            promptSituationHi = "Aap Kisi badi kanpnee ke CEO se mil rahe hain aur unse 5 minute ka samay mangna chahte hain.",
            contextTag = "High Formal",
            optionA = "Give me 5 minutes.",
            optionB = "Could you spare five minutes of your time, please?",
            optionC = "Can you talk to me?",
            correctIndex = 1,
            explanationEn = "'Could you spare five minutes...?' conveys maximum professional decorum and respect.",
            explanationHi = "vrishth prabandhan se samay mangne ke liye 'Could you spare five minutes...?' sabse aadarneey hai."
        ),
        PhraseChoiceItem(
            id = "phr_2",
            promptSituationEn = "You are at home with your younger brother and want him to pass the TV remote.",
            promptSituationHi = "Aap ghar par chhote bhai ke saath hain aur teevee ka rimot mangna chahte hain.",
            contextTag = "Casual / Home",
            optionA = "Would you be kind enough to grant me the remote controller?",
            optionB = "Can you pass the remote, please?",
            optionC = "May I request the television device?",
            correctIndex = 1,
            explanationEn = "Overly formal phrasing sounds robotic with siblings. A casual 'Can you pass... please?' is natural.",
            explanationHi = "ghar mein atydhik aupcharik bolna ajeeb lagta hai. 'Can you pass the remote, please?' bilkul svabhavik hai."
        ),
        PhraseChoiceItem(
            id = "phr_3",
            promptSituationEn = "Someone is standing in front of the exit door on a train and you need to get off.",
            promptSituationHi = "train ke darvaze ke saamne Koi khada hai aur Aapko neeche utarna hai.",
            contextTag = "Transit",
            optionA = "Excuse me, could you let me through, please?",
            optionB = "Get out of the way!",
            optionC = "Why you stand here?",
            correctIndex = 0,
            explanationEn = "'Excuse me, could you let me through, please?' is polite and swift.",
            explanationHi = "raasta mangne ke liye 'Excuse me, could you let me through, please?' sarvottam hai."
        ),
        PhraseChoiceItem(
            id = "phr_4",
            promptSituationEn = "You are answering a phone call at work and need to check a file for 30 seconds.",
            promptSituationHi = "Aap office mein kol par hain aur fail dekhne ke liye 30 sekand ka samay chahte hain.",
            contextTag = "Phone Etiquette",
            optionA = "Stop speaking, I am busy.",
            optionB = "Could you please hold the line for a moment?",
            optionC = "Wait there.",
            correctIndex = 1,
            explanationEn = "'Could you please hold the line for a moment?' is the global gold standard for phone etiquette.",
            explanationHi = "phone par kolar ko hold karne ke liye 'Could you please hold the line...' manak vaky hai."
        ),
        PhraseChoiceItem(
            id = "phr_5",
            promptSituationEn = "A child is about to touch a burning hot cooking pan on the stove.",
            promptSituationHi = "ek bachha choolhe par jalte hue garm pain ko chhoone jaa raha hai.",
            contextTag = "Urgent Safety",
            optionA = "Would you mind not touching that pan, please?",
            optionB = "Don't touch that! It's burning hot!",
            optionC = "Could you kindly avoid touching?",
            correctIndex = 1,
            explanationEn = "In safety emergencies, use direct, instant negative imperatives ('Don't touch that!'). Politeness is not used in emergencies!",
            explanationHi = "aapatkal aur suraksha ke samay shishtachar nahi, balki turant 'Don't touch!' jaisa seedha aadesh diya jaata hai!"
        ),
        PhraseChoiceItem(
            id = "phr_6",
            promptSituationEn = "You are at a hotel reception and want to ask if late check-out is possible.",
            promptSituationHi = "Aap hotal risepshan par hain aur der se chek-aaut ki suvidha ke baare mein poochna chahte hain.",
            contextTag = "Hospitality",
            optionA = "Could we possibly arrange a late check-out tomorrow?",
            optionB = "We will leave late, understand?",
            optionC = "Give late check-out now.",
            correctIndex = 0,
            explanationEn = "'Could we possibly arrange...' is polite, diplomatic, and courteous.",
            explanationHi = "hotal mein vishesh suvidha mangne ke liye 'Could we possibly arrange...' aadarsh hai."
        ),
        PhraseChoiceItem(
            id = "phr_7",
            promptSituationEn = "You want to enter an office room where an interview is in progress.",
            promptSituationHi = "Aap aise kamre mein prvesh karna chahte hain jahan intaravyoo chal raha hai.",
            contextTag = "Permission",
            optionA = "May I come in, sir?",
            optionB = "Could you come in?",
            optionC = "I will enter now.",
            correctIndex = 0,
            explanationEn = "Asking permission for yourself uses 'May I...' (not 'Could you...').",
            explanationHi = "Khud andar jaane ki anumti ke liye 'May I come in?' sahi hai."
        ),
        PhraseChoiceItem(
            id = "phr_8",
            promptSituationEn = "You are in an airplane and the passenger ahead of you reclined their seat fully during meal service.",
            promptSituationHi = "viman mein bhojan ke samay aage vale yatree ne Apni seet pooree peeche jhuka rkhee hai.",
            contextTag = "Polite Adjustment",
            optionA = "Put your seat straight right now!",
            optionB = "Would you mind putting your seat forward during meal service, please?",
            optionC = "Your seat is hitting me.",
            correctIndex = 1,
            explanationEn = "'Would you mind putting your seat forward...' resolves the issue gracefully without causing an argument.",
            explanationHi = "viman mein seet seedhee karne ka request 'Would you mind putting your seat forward...' se atyant shaleenta se hota hai."
        )
    )

    // ── 3. FILL IN THE BLANKS (10 Items) ────────────────────────────────────
    val fillInTheBlanks = listOf(
        ImperativeFillBlankItem(
            id = "fill_1",
            sentenceWithBlank = "Would you mind ________ the door when you step out?",
            sentenceHi = "bahar jaate samay kya Aap darwaza band karne ka kasht krenge?",
            options = listOf("close", "closing", "to close", "closed"),
            correctIndex = 1,
            grammarRuleEn = "Rule: After 'Would you mind / Do you mind', always use the Gerund (-ing form).",
            grammarRuleHi = "niyam: 'Would you mind' ke baad hamesha kriya ka -ing roop (closing) aata hai."
        ),
        ImperativeFillBlankItem(
            id = "fill_2",
            sentenceWithBlank = "________ make any noise; the baby is sleeping soundly.",
            sentenceHi = "shor mat karo; bachha gahree neend mein so raha hai.",
            options = listOf("Not", "No", "Don't", "Doesn't"),
            correctIndex = 2,
            grammarRuleEn = "Rule: Negative imperatives begin with 'Don't + Base Verb'. Never use 'No' or 'Not'.",
            grammarRuleHi = "niyam: nkaratmak aadesh hamesha 'Don't + V1' se shuroo hote hain. 'No make' ya 'Not make' galat hai."
        ),
        ImperativeFillBlankItem(
            id = "fill_3",
            sentenceWithBlank = "Could you please ________ me the salt?",
            sentenceHi = "kya Aap kripya Mujhe namak pakada sakte hain?",
            options = listOf("pass", "passing", "to pass", "passed"),
            correctIndex = 0,
            grammarRuleEn = "Rule: Modal verbs like 'Could you' are followed directly by the base verb (V1) without 'to'.",
            grammarRuleHi = "niyam: 'Could you' ke baad hamesha kriya ka mool roop V1 (pass) aata hai."
        ),
        ImperativeFillBlankItem(
            id = "fill_4",
            sentenceWithBlank = "________ I use your mobile phone for an emergency call, please?",
            sentenceHi = "kya Main aapatkaleen kol ke liye Aapka mobile istemal kar sakta hoon?",
            options = listOf("May", "Would you", "Do you", "Mind"),
            correctIndex = 0,
            grammarRuleEn = "Rule: Asking permission for YOURSELF uses 'May I' or 'Could I'.",
            grammarRuleHi = "niyam: Khud ke liye anumti mangne mein 'May I' ya 'Could I' lagta hai."
        ),
        ImperativeFillBlankItem(
            id = "fill_5",
            sentenceWithBlank = "________ forget to lock the main gate before going to sleep.",
            sentenceHi = "sone se pehle mukhy dvar band karna mat bhoolna.",
            options = listOf("Never", "Not", "No", "Didn't"),
            correctIndex = 0,
            grammarRuleEn = "Rule: 'Never' + Base Verb is used for strong, permanent advice or prohibitions.",
            grammarRuleHi = "niyam: pakke niyam ya chetavnee ke liye 'Never + V1' ka pryog hota hai."
        ),
        ImperativeFillBlankItem(
            id = "fill_6",
            sentenceWithBlank = "Please ________ your shoes outside the prayer room.",
            sentenceHi = "kripya prarthna kaksh ke bahar Apne joote utaren.",
            options = listOf("take off", "taking off", "took off", "to take off"),
            correctIndex = 0,
            grammarRuleEn = "Rule: 'Please' is followed by the base form of the verb (V1).",
            grammarRuleHi = "niyam: 'Please' ke baad kriya ka pehla roop (take off) aata hai."
        ),
        ImperativeFillBlankItem(
            id = "fill_7",
            sentenceWithBlank = "\"Would you mind waiting here for 5 minutes?\" — \"________, I'd be happy to!\"",
            sentenceHi = "\"kya Aap yahan 5 minute intazar karne ka kasht krenge?\" — \"bilkul nahi (Koi aapatti nahi), Mujhe khushee hogi!\"",
            options = listOf("Not at all", "Yes of course", "I do mind", "Yes sure"),
            correctIndex = 0,
            grammarRuleEn = "Rule: To AGREE to a 'Would you mind' request, answer negatively: 'Not at all!' or 'No problem!'.",
            grammarRuleHi = "niyam: 'Would you mind' ka skaratmak jawab 'Not at all!' (Mujhe Koi aapatti nahi) se diya jaata hai."
        ),
        ImperativeFillBlankItem(
            id = "fill_8",
            sentenceWithBlank = "________ you please turn down the air conditioner slightly?",
            sentenceHi = "kya Aap kripya eyar kandeeshanar ka tapman thoda dheema kar denge?",
            options = listOf("Would", "Should", "Shall", "Must"),
            correctIndex = 0,
            grammarRuleEn = "Rule: 'Would you please...' is a polite request pattern for making physical adjustments.",
            grammarRuleHi = "niyam: nivedan karne ke liye 'Would you please...' ka pryog kiya jaata hai."
        ),
        ImperativeFillBlankItem(
            id = "fill_9",
            sentenceWithBlank = "________ left at the petrol pump and then drive straight.",
            sentenceHi = "petrol panp se baen muden aur phir seedha chlen.",
            options = listOf("Turn", "Turning", "Turned", "To turn"),
            correctIndex = 0,
            grammarRuleEn = "Rule: Giving directions uses basic imperatives starting with Base Verb (Turn left).",
            grammarRuleHi = "niyam: disha ya nirdesh dene ke liye seedhe V1 (Turn) se vaky shuroo hota hai."
        ),
        ImperativeFillBlankItem(
            id = "fill_10",
            sentenceWithBlank = "Could I ________ a glass of warm water, please?",
            sentenceHi = "kya Mujhe kripya ek gilas gunguna paani mil sakta hai?",
            options = listOf("have", "having", "had", "to have"),
            correctIndex = 0,
            grammarRuleEn = "Rule: 'Could I have...?' is the polite formula for requesting food, drinks, or items.",
            grammarRuleHi = "niyam: 'Could I have...?' vastu ya pey mangne ka manak vinamr sootr hai."
        )
    )

    // ── 4. COMPLETE THE CONVERSATION (6 Dialogues) ──────────────────────────
    val conversationPractices = listOf(
        ConversationPracticeItem(
            id = "conv_dlg_1",
            situationTitleEn = "At a Hotel Front Desk",
            situationTitleHi = "hotal risepshan kauntar par",
            speakerA = "Guest",
            promptEn = "Excuse me, our room AC isn't cooling properly.",
            promptHi = "maf keejiega, Hamare kamre ka AC theek se thanda nahi kar raha hai.",
            speakerB = "Receptionist",
            options = listOf(
                "Go fix it yourself.",
                "Could you please give me your room number? I will send a technician immediately.",
                "Why didn't you check earlier?"
            ),
            correctIndex = 1,
            conversationalTipEn = "Front desk staff use 'Could you please give me...' to gather details politely and assure fast service.",
            conversationalTipHi = "risepshnist vinamrta se jankaree mangne ke liye 'Could you please give me...' ka pryog karte hain."
        ),
        ConversationPracticeItem(
            id = "conv_dlg_2",
            situationTitleEn = "Asking a Neighbor for Quiet during Exam",
            situationTitleHi = "preeksha ke dauran padosee se aavaz dheemee karne ka request",
            speakerA = "Student",
            promptEn = "Hi Uncle, I have my final board exam tomorrow morning.",
            promptHi = "namaste ankal, kal subah Meri antim bord preeksha hai.",
            speakerB = "Neighbor",
            options = listOf(
                "So what?",
                "Oh! Would you mind if we turn down the music right away? Best of luck!",
                "Don't disturb us."
            ),
            correctIndex = 1,
            conversationalTipEn = "'Would you mind if we turn down...' shows deep neighborhood courtesy and empathy.",
            conversationalTipHi = "padosiyon ke prati shishtachar dikhane ke liye Yeh atyant sabhy vaky hai."
        ),
        ConversationPracticeItem(
            id = "conv_dlg_3",
            situationTitleEn = "Working Late at the Office",
            situationTitleHi = "office mein der tak kaam karte samay",
            speakerA = "Colleague A",
            promptEn = "I am struggling to format this giant Excel spreadsheet before the morning deadline.",
            promptHi = "subah ki dedlain se pehle Mujhe is vishal eksel sheet ko phormet karne mein preshanee ho rahi hai.",
            speakerB = "Colleague B",
            options = listOf(
                "You must do your work.",
                "Could I help you with the formulas? We can finish it together faster.",
                "Don't talk to me."
            ),
            correctIndex = 1,
            conversationalTipEn = "Offering help uses 'Could I help you...?' or 'Can I give you a hand?'.",
            conversationalTipHi = "madad ki peshakash karne ke liye 'Could I help you...?' ka pryog kiya jaata hai."
        ),
        ConversationPracticeItem(
            id = "conv_dlg_4",
            situationTitleEn = "Boarding a Crowded Flight",
            situationTitleHi = "bheed bhree phlait mein chadhte samay",
            speakerA = "Passenger A",
            promptEn = "Excuse me, would you mind sliding over one seat so my husband and I can sit together?",
            promptHi = "maf keejiega, kya Aap ek seet aage khisakne ka kasht krenge taaki Main aur Mere pti saath baith sken?",
            speakerB = "Passenger B",
            options = listOf(
                "Not at all, I'd be happy to! Let me move my bag.",
                "Yes, I mind a lot.",
                "Sit somewhere else."
            ),
            correctIndex = 0,
            conversationalTipEn = "Remember: Answering 'Not at all!' means 'Sure, I have no objection!'",
            conversationalTipHi = "'Not at all!' ka arth hai 'bilkul, Mujhe Koi aapatti nahi hai!'."
        ),
        ConversationPracticeItem(
            id = "conv_dlg_5",
            situationTitleEn = "In a Library Study Room",
            situationTitleHi = "laibreree ke shant adhyayan kaksh mein",
            speakerA = "Librarian",
            promptEn = "Excuse me folks, please keep your conversation in a whisper.",
            promptHi = "maf keejiega doston, kripya phusphusakar hi baat karein.",
            speakerB = "Students",
            options = listOf(
                "We want to talk loudly.",
                "We are very sorry, we'll keep it quiet.",
                "No, we won't whisper."
            ),
            correctIndex = 1,
            conversationalTipEn = "Responding to an authority's polite request requires an apology and compliance.",
            conversationalTipHi = "sarvajnik nirdesh ka jawab hamesha vinamr kshmayachna aur sahamti se den."
        ),
        ConversationPracticeItem(
            id = "conv_dlg_6",
            situationTitleEn = "At a Coffee Shop Counter",
            situationTitleHi = "coffee shop kauntar par",
            speakerA = "Customer",
            promptEn = "Could I get an iced latte and a warm croissant, please?",
            promptHi = "kya Mujhe kripya ek aaisd late aur ek garm kroisain mil sakta hai?",
            speakerB = "Cashier",
            options = listOf(
                "Why do you want ice?",
                "Certainly! That will be $6.50. Please tap your card right here.",
                "Take it quickly."
            ),
            correctIndex = 1,
            conversationalTipEn = "Cashiers use 'Certainly!' and 'Please tap your card...' for efficient, polite service.",
            conversationalTipHi = "kaishiyar 'Certainly!' aur 'Please tap...' se sammanit seva prdan karte hain."
        )
    )

    // ── 5. PERMISSION VS. REQUEST PRACTICE (8 Items) ────────────────────────
    val permissionVsRequestList = listOf(
        PermissionVsRequestItem(
            id = "pvr_1",
            sentenceEn = "Could you please explain this question once more?",
            sentenceHi = "kya Aap kripya is prashn ko ek bar aur samjha sakte hain?",
            isPermission = false,
            subjectDoingAction = "YOU (The listener is asked to explain)",
            keyIndicatorEn = "Request (Asking YOU to do something)",
            keyIndicatorHi = "nivedan (Request - Aap samjhaen)"
        ),
        PermissionVsRequestItem(
            id = "pvr_2",
            sentenceEn = "May I leave fifteen minutes early today for a dental appointment?",
            sentenceHi = "kya Main aaj danton ke doctor ke paas jaane ke liye pandrah minute pehle nikal sakta hoon?",
            isPermission = true,
            subjectDoingAction = "I (The speaker is asking for themselves)",
            keyIndicatorEn = "Permission (Asking for ME to leave)",
            keyIndicatorHi = "anumti (Permission - Main jaoon)"
        ),
        PermissionVsRequestItem(
            id = "pvr_3",
            sentenceEn = "Can I borrow your notebook over the weekend?",
            sentenceHi = "kya Main saptahant mein Aapki notbuk udhar le sakta hoon?",
            isPermission = true,
            subjectDoingAction = "I (The speaker wants to borrow)",
            keyIndicatorEn = "Permission (Asking for ME to borrow)",
            keyIndicatorHi = "anumti (Permission - Main loon)"
        ),
        PermissionVsRequestItem(
            id = "pvr_4",
            sentenceEn = "Would you mind forwarding me the meeting link?",
            sentenceHi = "kya Aap Mujhe meeting ka link bhejne ka kasht krenge?",
            isPermission = false,
            subjectDoingAction = "YOU (The listener is asked to forward)",
            keyIndicatorEn = "Request (Asking YOU to forward)",
            keyIndicatorHi = "nivedan (Request - Aap bhejen)"
        ),
        PermissionVsRequestItem(
            id = "pvr_5",
            sentenceEn = "Could I see your ID card, please?",
            sentenceHi = "kya Main kripya Aapka pahchan patr dekh sakta hoon?",
            isPermission = true,
            subjectDoingAction = "I (The security guard asks to see)",
            keyIndicatorEn = "Permission / Courteous Access (Asking for ME to inspect)",
            keyIndicatorHi = "anumti (Permission - Main dekhoon)"
        ),
        PermissionVsRequestItem(
            id = "pvr_6",
            sentenceEn = "Can you pick me up from the train station at 6 PM?",
            sentenceHi = "kya Tum shaam 6 bje Mujhe relve station se le sakte ho?",
            isPermission = false,
            subjectDoingAction = "YOU (The friend is asked to drive)",
            keyIndicatorEn = "Request (Asking YOU to pick up)",
            keyIndicatorHi = "nivedan (Request - Aap pik karein)"
        ),
        PermissionVsRequestItem(
            id = "pvr_7",
            sentenceEn = "May I suggest an alternative marketing strategy?",
            sentenceHi = "kya Main ek vaikalpik marketing ranneeti ka sujhav de sakta hoon?",
            isPermission = true,
            subjectDoingAction = "I (The speaker wants to offer a suggestion)",
            keyIndicatorEn = "Permission (Asking for ME to speak/suggest)",
            keyIndicatorHi = "anumti (Permission - Main sujhav doon)"
        ),
        PermissionVsRequestItem(
            id = "pvr_8",
            sentenceEn = "Would you please water the plants while I am away on vacation?",
            sentenceHi = "jab Main chhuttiyon par bahar rhoon toh kya Aap kripya paudhon ko paani denge?",
            isPermission = false,
            subjectDoingAction = "YOU (The neighbor is asked to water)",
            keyIndicatorEn = "Request (Asking YOU to help)",
            keyIndicatorHi = "nivedan (Request - Aap paani den)"
        )
    )

    // ── 6. DIRECT VS. POLITE PRACTICE (8 Items) ─────────────────────────────
    val directVsPoliteList = listOf(
        DirectVsPoliteItem(
            id = "dvp_1",
            sentenceEn = "Pass the sugar.",
            sentenceHi = "cheeni pakadao.",
            toneCategory = "Direct Command",
            suitableForEn = "Informal, blunt, or urgent situations only.",
            suitableForHi = "kewal bohot anaupcharik ya seedhe nirdesh mein."
        ),
        DirectVsPoliteItem(
            id = "dvp_2",
            sentenceEn = "Could you please pass the sugar?",
            sentenceHi = "kya Aap kripya cheeni pakada denge?",
            toneCategory = "Polite Request",
            suitableForEn = "Great for dinner tables, guests, and cafes.",
            suitableForHi = "mehmanon, bhojan ki table aur kaife ke liye aadarsh."
        ),
        DirectVsPoliteItem(
            id = "dvp_3",
            sentenceEn = "Would you mind passing the sugar, please?",
            sentenceHi = "kya Aap kripya cheeni badhane ka kasht krenge?",
            toneCategory = "Very Polite / Formal",
            suitableForEn = "Formal dinners, senior company, and high decorum.",
            suitableForHi = "aupcharik bhojan aur uchch shishtachar ke liye."
        ),
        DirectVsPoliteItem(
            id = "dvp_4",
            sentenceEn = "Sign this document now.",
            sentenceHi = "is dastavez par abhi dastakhat karo.",
            toneCategory = "Direct Command",
            suitableForEn = "Sounds bossy unless in emergency legal contexts.",
            suitableForHi = "bosee sunaee deta hai, samany batcheet mein bchen."
        ),
        DirectVsPoliteItem(
            id = "dvp_5",
            sentenceEn = "Would you please sign this document at your earliest convenience?",
            sentenceHi = "kya Aap Apni suvidhanusar is dastavez par hastakshar karne ki kripa krenge?",
            toneCategory = "Very Polite / Formal",
            suitableForEn = "Professional corporate emails and executive correspondence.",
            suitableForHi = "korporet email aur aadhikarik patrachar ke liye."
        ),
        DirectVsPoliteItem(
            id = "dvp_6",
            sentenceEn = "Don't park your car in front of our gate.",
            sentenceHi = "Hamare get ke saamne Apni gaadi park mat karo.",
            toneCategory = "Direct Command (Negative)",
            suitableForEn = "Signboards, legal notices, and property warnings.",
            suitableForHi = "sainbord, chetavnee aur nishedh ke liye."
        ),
        DirectVsPoliteItem(
            id = "dvp_7",
            sentenceEn = "Could you please park slightly to the side so our gate remains clear?",
            sentenceHi = "kya Aap kripya gaadi thodi said mein park krenge taaki Hamara get khula rahe?",
            toneCategory = "Polite Request",
            suitableForEn = "Polite verbal request to a neighbor to maintain good terms.",
            suitableForHi = "padosee se achhe sanbandh bnae rakhne hetu vinamr batcheet."
        ),
        DirectVsPoliteItem(
            id = "dvp_8",
            sentenceEn = "Would you mind not parking in front of the gate, please?",
            sentenceHi = "kya Aap get ke saamne gaadi park n karne ka kasht krenge?",
            toneCategory = "Very Polite / Formal",
            suitableForEn = "Gentle diplomatic request resolving neighborhood parking friction.",
            suitableForHi = "shaleenta se vivad suljhane hetu upyukt."
        )
    )

    // ── 7. IDENTIFY THE FUNCTION (8 Items) ──────────────────────────────────
    val identifyFunctions = listOf(
        IdentifyFunctionItem(
            id = "func_1",
            sentenceEn = "Watch out! The floor is slippery!",
            sentenceHi = "dhyan se! farsh par phisalan hai!",
            functionType = "Warning / Safety Alert",
            explanationEn = "Direct imperative used for immediate safety awareness.",
            explanationHi = "suraksha ke liye turant schet karne vala seedha nirdesh."
        ),
        IdentifyFunctionItem(
            id = "func_2",
            sentenceEn = "Could you email me the quarterly review report?",
            sentenceHi = "kya Aap Mujhe traimasik smeeksha riport email kar sakte hain?",
            functionType = "Polite Request",
            explanationEn = "Using 'Could you...' to ask someone to perform a task.",
            explanationHi = "kaam karvane ke liye 'Could you...' se kiya gaya vinamr nivedan."
        ),
        IdentifyFunctionItem(
            id = "func_3",
            sentenceEn = "Have another slice of homemade cake!",
            sentenceHi = "ghar ke bne kek ka ek aur tukada leejie!",
            functionType = "Warm Invitation / Hospitality",
            explanationEn = "Imperative verb (Have...) used as friendly hospitable offering.",
            explanationHi = "mehmananvazee aur apnapan jtane ke liye diya gaya nimantran."
        ),
        IdentifyFunctionItem(
            id = "func_4",
            sentenceEn = "Never share your secret PIN with strangers.",
            sentenceHi = "ajanbiyon ke saath Apna gupt pin kabhi sajha n karein.",
            functionType = "Prohibition / Strong Advice",
            explanationEn = "'Never + V1' establishes a firm safety rule.",
            explanationHi = "'Never + V1' se suraksha ka sakht niyam btaya gaya hai."
        ),
        IdentifyFunctionItem(
            id = "func_5",
            sentenceEn = "May I use your restroom, please?",
            sentenceHi = "kya Main Aapka voshroom istemal kar sakta hoon?",
            functionType = "Asking Permission",
            explanationEn = "'May I + V1...?' formally asks permission for the speaker.",
            explanationHi = "Swayam ke liye anumti mangne ka aupcharik vaky."
        ),
        IdentifyFunctionItem(
            id = "func_6",
            sentenceEn = "Take two tablets after dinner daily.",
            sentenceHi = "rozana raat ke khane ke baad do goliyan len.",
            functionType = "Medical Instruction / Prescription",
            explanationEn = "Imperative starting with Base Verb (Take...) giving health instructions.",
            explanationHi = "dawa lene ke sanbandh mein doctor ka spasht nirdesh."
        ),
        IdentifyFunctionItem(
            id = "func_7",
            sentenceEn = "Would you mind turning down the heater a bit?",
            sentenceHi = "kya Aap heetar ko thoda dheema karne ka kasht krenge?",
            functionType = "Ultra-Polite Request",
            explanationEn = "'Would you mind + V-ing...' minimizes imposition on the listener.",
            explanationHi = "asuvidha kam karne ke liye kiya gaya ati-vinamr request."
        ),
        IdentifyFunctionItem(
            id = "func_8",
            sentenceEn = "Try putting ice on your sprained ankle; it really helps.",
            sentenceHi = "moch vale takhne par ice lgakar dekhen; Is-se bohot rahat miltee hai.",
            functionType = "Friendly Advice / Suggestion",
            explanationEn = "Imperative (Try...) used to suggest a practical solution.",
            explanationHi = "madadgar upay ya ghreloo salah dene ke liye pryog."
        )
    )

    // ── 8. ERROR CORRECTION TASKS (8 Items) ──────────────────────────────────
    val errorCorrections = listOf(
        ImperativeErrorCorrectionItem(
            id = "err_1",
            incorrectSentence = "Would you mind to close the window?",
            correctSentence = "Would you mind closing the window?",
            incorrectSentenceHi = "kya Aap khidki band karne ka kasht krenge?",
            errorTag = "Wrong Verb Form after 'Mind'",
            ruleEn = "After 'mind', never use the infinitive 'to close'. Always use the gerund (-ing): 'Would you mind closing'.",
            ruleHi = "'mind' ke baad 'to + verb' nahi aata. hamesha -ing roop (closing) aata hai."
        ),
        ImperativeErrorCorrectionItem(
            id = "err_2",
            incorrectSentence = "Please you open the door.",
            correctSentence = "Please open the door.  /  Could you open the door, please?",
            incorrectSentenceHi = "kripya Aap darwaza kholein.",
            errorTag = "Unnecessary 'You' in Imperatives",
            ruleEn = "In English imperatives, never say 'Please you do'. The subject 'you' is omitted: 'Please open the door'.",
            ruleHi = "Imperatives mein 'Please you do' bolna galat hai. 'You' htakar seedhe 'Please open the door' bolen."
        ),
        ImperativeErrorCorrectionItem(
            id = "err_3",
            incorrectSentence = "Can you to help me with this box?",
            correctSentence = "Can you help me with this box?",
            incorrectSentenceHi = "kya Aap is dibbe mein Meri madad kar sakte hain?",
            errorTag = "No 'to' after Modal Auxiliaries",
            ruleEn = "Modals (can, could, would, may) are followed directly by Base Verb (V1), NEVER with 'to'.",
            ruleHi = "Can, Could, Would ke baad 'to' nahi lagta. seedhe 'Can you help' bolen."
        ),
        ImperativeErrorCorrectionItem(
            id = "err_4",
            incorrectSentence = "No touch the electric wire!",
            correctSentence = "Don't touch the electric wire!",
            incorrectSentenceHi = "bijlee ke tar ko mat chhuo!",
            errorTag = "No 'No + Verb'",
            ruleEn = "Negative imperatives must use 'Don't + Verb' (or 'Never + Verb'). 'No touch' is broken English.",
            ruleHi = "mnahee ke liye 'No touch' galat hai; hamesha 'Don't touch' ya 'Never touch' bolen."
        ),
        ImperativeErrorCorrectionItem(
            id = "err_5",
            incorrectSentence = "\"Would you mind helping me?\" — \"Yes, sure!\" (when intending to help)",
            correctSentence = "\"Would you mind helping me?\" — \"No, not at all! / Sure, I'd be happy to!\"",
            incorrectSentenceHi = "\"kya Aap Meri madad karne ka kasht krenge?\" — \"bilkul nahi (madad zaroor kroonga)!\"",
            errorTag = "Answering 'Would you mind' Trap",
            ruleEn = "Because 'mind' means 'object to', answering 'Yes' literally means 'Yes, I mind (I refuse)'. Say 'Not at all!' to agree.",
            ruleHi = "'Would you mind' ka arth hai 'kya Aapko bura lgega?'. madad karne ke liye khen 'Not at all!' (bilkul bura nahi lgega)."
        ),
        ImperativeErrorCorrectionItem(
            id = "err_6",
            incorrectSentence = "Could you please to send the report?",
            correctSentence = "Could you please send the report?",
            incorrectSentenceHi = "kya Aap kripya riport bhej sakte hain?",
            errorTag = "'To' after 'Please' in Modal Request",
            ruleEn = "Say 'Could you please send...', not 'Could you please to send...'.",
            ruleHi = "'Could you please' ke baad seedhe kriya ka pehla roop (send) aata hai, 'to send' nahi."
        ),
        ImperativeErrorCorrectionItem(
            id = "err_7",
            incorrectSentence = "May you pass me the salt?",
            correctSentence = "Could you pass me the salt?  /  Can you pass me the salt?",
            incorrectSentenceHi = "kya Aap Mujhe namak pakada sakte hain?",
            errorTag = "'May you' Error in Requests",
            ruleEn = "'May' is used for asking permission for 'I' (May I...?). It is NOT used with 'you' to make requests.",
            ruleHi = "doosron se request ke liye 'May you' nahi bolte. hamesha 'Could you' ya 'Can you' bolen."
        ),
        ImperativeErrorCorrectionItem(
            id = "err_8",
            incorrectSentence = "Don't to worry about the delay.",
            correctSentence = "Don't worry about the delay.",
            incorrectSentenceHi = "deree ki chinta mat karo.",
            errorTag = "No 'to' after 'Don't'",
            ruleEn = "'Don't' is directly followed by the base verb: 'Don't worry'.",
            ruleHi = "'Don't' ke baad 'to' nahi lagta; seedhe 'Don't worry' bola jaata hai."
        )
    )

    // ── 9. REAL-LIFE SPEAKING SITUATIONS (6 Cards) ──────────────────────────
    val speakingSituations = listOf(
        SpeakingSituationPrompt(
            id = "spk_1",
            scenarioTitleEn = "At a Busy Restaurant",
            scenarioTitleHi = "bheed bhre restran mein",
            situationSetupEn = "The waiter brought your pasta, but forgot to give you a fork and spoon.",
            situationSetupHi = "vetar pasta le aaya, lekin chammach aur kanta dena bhool gaya.",
            yourGoalEn = "Politely request cutlery without sounding angry.",
            yourGoalHi = "bina naraz hue shaleenta se chammach aur kanta mangna.",
            modelPhraseEn = "\"Excuse me, could you bring us a fork and spoon, please?\"",
            modelPhraseHi = "\"maf keejiega, kya Aap kripya Hamare liye ek kanta aur chammach la sakte hain?\"",
            proTipEn = "Start with 'Excuse me' to grab attention gently, then use 'Could you bring... please?'.",
            proTipHi = "'Excuse me' se dhyan aakarshit karein aur 'Could you bring... please?' bolen."
        ),
        SpeakingSituationPrompt(
            id = "spk_2",
            scenarioTitleEn = "Joining a Virtual Zoom / Teams Meeting",
            scenarioTitleHi = "onlain zoom ya teems meeting mein judna",
            situationSetupEn = "A colleague forgot that their microphone is on while typing loudly.",
            situationSetupHi = "sahakarmee taiping karte samay Apna maik myoot karna bhool gaya hai.",
            yourGoalEn = "Ask them to mute politely so everyone can hear the presenter.",
            yourGoalHi = "Unhein pyar se myoot karne ke liye kahna taaki Sab vakta ko sun sken.",
            modelPhraseEn = "\"Hi Rohan, would you mind muting your mic while you type, please?\"",
            modelPhraseHi = "\"namaste rohan, kya Aap taip karte samay Apna maik myoot karne ka kasht krenge?\"",
            proTipEn = "Using 'Would you mind muting...' keeps the tone friendly and avoids putting them on the spot.",
            proTipHi = "'Would you mind muting...' se baat dostana rehti hai aur saamne vale ko bura nahi lagta."
        ),
        SpeakingSituationPrompt(
            id = "spk_3",
            scenarioTitleEn = "Airport Security Line",
            scenarioTitleHi = "airport suraksha janch ktar",
            situationSetupEn = "You are carrying a laptop and need to know if it must be taken out of the bag.",
            situationSetupHi = "Aapke paas laptop hai aur Aap poochna chahte hain ki kya Ise bag se bahar nikalna hoga.",
            yourGoalEn = "Ask the security officer clearly.",
            yourGoalHi = "suraksha adhikaree se spashtta se poochna.",
            modelPhraseEn = "\"Excuse me officer, should I take my laptop out of the bag?\"",
            modelPhraseHi = "\"maf keejiega adhikaree mhoday, kya Mujhe laptop bag se bahar nikalna chahiye?\"",
            proTipEn = "Keep it concise and respectful in official security lines.",
            proTipHi = "suraksha chaukiyon par sankshipt aur aadarneey bhasha bolen."
        ),
        SpeakingSituationPrompt(
            id = "spk_4",
            scenarioTitleEn = "In a Cinema Hall / Theater",
            scenarioTitleHi = "cinema hol ya theater mein",
            situationSetupEn = "The person sitting right in front of you is wearing a tall hat or holding up a phone that blocks your view.",
            situationSetupHi = "aage baitha vyakti Apna phone upar uthakar veediyo bna raha hai jisse Aapka drishy ruk raha hai.",
            yourGoalEn = "Request them to lower the phone gracefully.",
            yourGoalHi = "shaleenta se phone neeche karne ka request karna.",
            modelPhraseEn = "\"Excuse me, would you mind lowering your phone a bit? I can't see the screen.\"",
            modelPhraseHi = "\"maf keejiega, kya Aap Apna phone thoda neeche karne ka kasht krenge? Mujhe skreen nahi dikh rahi hai.\"",
            proTipEn = "Stating the reason ('I can't see') after the polite request ensures immediate cooperation.",
            proTipHi = "vinamr request ke baad kaaran ('I can't see') btane se turant sahyog milta hai."
        ),
        SpeakingSituationPrompt(
            id = "spk_5",
            scenarioTitleEn = "Asking for a Ride / Carpool",
            scenarioTitleHi = "sahakarmee se car mein lipht mangna",
            situationSetupEn = "Your car broke down and a coworker lives in the same neighborhood.",
            situationSetupHi = "Aapki gaadi khrab ho gayi hai aur sahakarmee Aapke hi ilake mein rehta hai.",
            yourGoalEn = "Ask if they can give you a ride home today.",
            yourGoalHi = "poochna ki kya Ve aaj Aapko ghar tak lipht de sakte hain.",
            modelPhraseEn = "\"Hey Priya, if you are heading home now, could you drop me near the metro station, please?\"",
            modelPhraseHi = "\"are priya, agar Tum abhi ghar jaa rahi ho, toh kya Tum Mujhe metro station ke paas chhod sakti ho?\"",
            proTipEn = "Adding 'if you are heading...' makes it easy for them to decline without feeling pressured.",
            proTipHi = "'if you are heading...' jodne se saamne vale par anavashyak dbav nahi banta."
        ),
        SpeakingSituationPrompt(
            id = "spk_6",
            scenarioTitleEn = "At a Busy Hotel Buffet",
            scenarioTitleHi = "hotal bufe kauntar par",
            situationSetupEn = "You need the serving tongs that another guest is currently using.",
            situationSetupHi = "Aapko Woh sarving chimta chahiye jo doosra mehman istemal kar raha hai.",
            yourGoalEn = "Ask for it when they are finished.",
            yourGoalHi = "Unke smapt karne par chimta mangna.",
            modelPhraseEn = "\"Could you pass the tongs when you are done, please?\"",
            modelPhraseHi = "\"jab Aapka kaam ho jae toh kya Aap kripya chimta idhar badha denge?\"",
            proTipEn = "'...when you are done' shows you respect their turn and won't rush them.",
            proTipHi = "'...when you are done' Yeh darshata hai ki Aap Unki baree ka samman kar rahe hain."
        )
    )

    // ── 10. MIXED REVIEW QUIZ (10 Questions) ────────────────────────────────
    val quizQuestions = listOf(
        ImperativesQuizQuestion(
            id = "q1",
            questionEn = "Which sentence is the MOST POLITE way to ask someone to turn down the music?",
            questionHi = "sangeet dheema karne ke liye kaun sa vaky sabse adhik vinamr hai?",
            options = listOf(
                "Turn down the music now.",
                "Turn down the music, please.",
                "Would you mind turning down the music, please?",
                "Don't play music loudly."
            ),
            correctIndex = 2,
            explanationEn = "'Would you mind + V-ing, please?' is the highest standard of politeness in conversational English.",
            explanationHi = "'Would you mind turning down...' uchchatam vinamrta ka manak vaky hai.",
            conceptTag = "Formality Levels"
        ),
        ImperativesQuizQuestion(
            id = "q2",
            questionEn = "Complete the sentence correctly: \"Would you mind ________ me with this heavy suitcase?\"",
            questionHi = "sahi vikalp chunen: \"Would you mind ________ me with this heavy suitcase?\"",
            options = listOf("help", "helping", "to help", "helped"),
            correctIndex = 1,
            explanationEn = "After 'mind', always use the gerund (-ing form): 'helping'.",
            explanationHi = "'mind' ke baad hamesha kriya ka -ing roop (helping) aata hai.",
            conceptTag = "Mind + V-ing Rule"
        ),
        ImperativesQuizQuestion(
            id = "q3",
            questionEn = "How should you correctly answer if someone asks: \"Would you mind holding the lift for me?\" (and you want to agree to hold it)?",
            questionHi = "yadi Koi poochhe \"Would you mind holding the lift?\" aur Aap lipht rokna chahte hain, toh sahi uttar kya hoga?",
            options = listOf(
                "Yes, I mind!",
                "Not at all, I've got it!",
                "Yes, I hold lift.",
                "I do mind holding."
            ),
            correctIndex = 1,
            explanationEn = "Answering 'Not at all!' means 'No, I have no objection (I will gladly hold it)'.",
            explanationHi = "'Not at all!' ka arth hai 'Mujhe Koi aapatti nahi hai, Main rok leta hoon!'.",
            conceptTag = "Answering Mind Requests"
        ),
        ImperativesQuizQuestion(
            id = "q4",
            questionEn = "Which of the following is an example of asking PERMISSION (not a request for someone else)?",
            questionHi = "inmen se kaun sa vaky Swayam ke liye 'anumti (Permission)' mangne ka udaharan hai?",
            options = listOf(
                "Could you send me the invoice?",
                "May I ask a quick question?",
                "Would you mind closing the door?",
                "Please call me back later."
            ),
            correctIndex = 1,
            explanationEn = "'May I ask...' asks permission for the SPEAKER (I). The others ask the listener (You) to do something.",
            explanationHi = "'May I ask...' Khud ke liye anumti hai. bakee Sab doosron se kaam karvane ke nivedan hain.",
            conceptTag = "Permission vs Request"
        ),
        ImperativesQuizQuestion(
            id = "q5",
            questionEn = "Identify the grammatically correct negative imperative:",
            questionHi = "vyakarnik roop se sahi nkaratmak nirdesh pahchanen:",
            options = listOf(
                "No step on the wet grass.",
                "Not step on the wet grass.",
                "Don't step on the wet grass.",
                "Doesn't step on the wet grass."
            ),
            correctIndex = 2,
            explanationEn = "Negative imperatives strictly use 'Don't + Base Verb': 'Don't step...'.",
            explanationHi = "nkaratmak nirdesh mein hamesha 'Don't + V1' (Don't step) aata hai.",
            conceptTag = "Negative Imperatives"
        ),
        ImperativesQuizQuestion(
            id = "q6",
            questionEn = "Which sentence contains a grammatical error?",
            questionHi = "kis vaky mein vyakarnik truti hai?",
            options = listOf(
                "Could you please explain this again?",
                "Can you to lend me ten dollars?",
                "Please take a seat.",
                "Never give up on your dreams."
            ),
            correctIndex = 1,
            explanationEn = "Error: 'Can you to lend' is incorrect. Modal auxiliaries take the bare infinitive: 'Can you lend'.",
            explanationHi = "truti: 'Can you to lend' galat hai. 'Can' ke baad seedhe V1 (lend) aata hai, 'to lend' nahi.",
            conceptTag = "Error Identification"
        ),
        ImperativesQuizQuestion(
            id = "q7",
            questionEn = "What is the function of the sentence: \"Take two deep breaths and drink some water.\"?",
            questionHi = "vaky \"Take two deep breaths and drink some water.\" ka mukhy kary kya hai?",
            options = listOf(
                "Formal Command",
                "Helpful Advice / Instruction",
                "Asking Permission",
                "Strict Prohibition"
            ),
            correctIndex = 1,
            explanationEn = "It uses base verbs (Take, drink) to offer soothing, practical advice and care.",
            explanationHi = "Yeh shant karne aur vyavharik salah dene ka ek dostana nirdesh hai.",
            conceptTag = "Function Identification"
        ),
        ImperativesQuizQuestion(
            id = "q8",
            questionEn = "How would you politely ask for the check at a sit-down restaurant?",
            questionHi = "restran mein bil mangne ka sabse svabhavik v sabhy treeka kya hai?",
            options = listOf(
                "Give me the bill immediately.",
                "Could we have the bill, please?",
                "You bring check now.",
                "Why the bill is not here?"
            ),
            correctIndex = 1,
            explanationEn = "'Could we have the bill, please?' is the standard natural dining phrase.",
            explanationHi = "'Could we have the bill, please?' restran mein bil mangne ka manak shisht vaky hai.",
            conceptTag = "Situational Dining"
        ),
        ImperativesQuizQuestion(
            id = "q9",
            questionEn = "What is the error in: \"Please you listen to the instructions carefully.\"?",
            questionHi = "\"Please you listen to the instructions carefully.\" mein kya galtee hai?",
            options = listOf(
                "The word 'carefully' is wrong.",
                "The subject 'you' should not be included in an imperative sentence.",
                "It should be 'listening'.",
                "It needs 'to' before listen."
            ),
            correctIndex = 1,
            explanationEn = "In English imperatives, the subject 'you' is understood and omitted: 'Please listen to the instructions'.",
            explanationHi = "Imperative vakyon mein 'you' bolna galat hai. seedhe 'Please listen...' bolna chahiye.",
            conceptTag = "Imperative Structure"
        ),
        ImperativesQuizQuestion(
            id = "q10",
            questionEn = "Which phrase is BEST when asking a senior manager for a delicate review of your document?",
            questionHi = "vrishth prabandhak se Apne dastavez ki smeeksha ka request karne ke liye kaun sa vakyansh sarvottam hai?",
            options = listOf(
                "Review this today.",
                "Would you be kind enough to review this document when you have a moment?",
                "You must look at this.",
                "Can you check fast?"
            ),
            correctIndex = 1,
            explanationEn = "'Would you be kind enough to review...' conveys supreme corporate politeness and respect.",
            explanationHi = "'Would you be kind enough to review...' uchch streey samman aur shishtta darshata hai.",
            conceptTag = "Professional Etiquette"
        )
    )
}
