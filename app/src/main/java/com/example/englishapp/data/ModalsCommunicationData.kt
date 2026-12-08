package com.example.englishapp.data

enum class ModalToneType {
    COMMON,
    POLITE,
    MORE_POLITE,
    FORMAL,
    GENTLE,
    STRONG,
    SPECIAL
}

data class ModalUsageExample(
    val modalPattern: String,
    val labelEn: String,
    val labelHi: String,
    val toneType: ModalToneType,
    val explanationEn: String,
    val explanationHi: String,
    val examplesEn: List<String>,
    val examplesHi: List<String>
)

data class SpecialContrastNote(
    val titleEn: String,
    val titleHi: String,
    val item1En: String,
    val item1Hi: String,
    val item1MeaningEn: String,
    val item1MeaningHi: String,
    val item2En: String,
    val item2Hi: String,
    val item2MeaningEn: String,
    val item2MeaningHi: String
)

data class CommunicationPurposeItem(
    val id: String,
    val number: String,
    val titleEn: String,
    val titleHi: String,
    val subtitleEn: String,
    val subtitleHi: String,
    val descriptionEn: String,
    val descriptionHi: String,
    val comparisons: List<ModalUsageExample>,
    val specialContrast: SpecialContrastNote? = null,
    val communicationTipEn: String,
    val communicationTipHi: String
)

object ModalsCommunicationRepository {

    val allPurposes: List<CommunicationPurposeItem> = listOf(
        // 1. REQUESTS
        CommunicationPurposeItem(
            id = "requests",
            number = "01",
            titleEn = "Making Requests",
            titleHi = "nivedan / request karna (Requests)",
            subtitleEn = "Can you...? • Could you...? • Would you...?",
            subtitleHi = "sthiti aur rishte ke anusar sahi modal chunen",
            descriptionEn = "When asking someone to do something, choose between casual, polite, or formal phrasing depending on who you are speaking with.",
            descriptionHi = "Kisi se koi kaam karne ko kehte waqt samne wale vyakti ke sath sambandh aur situation ke mutabiq sahi modal chunein.",
            comparisons = listOf(
                ModalUsageExample(
                    modalPattern = "Can you...?",
                    labelEn = "Common",
                    labelHi = "aam bolchal (Common)",
                    toneType = ModalToneType.COMMON,
                    explanationEn = "Natural and direct for friends, family, and casual coworkers. Avoid in formal or sensitive settings.",
                    explanationHi = "Dosto, parivar aur aam sathiyon ke sath naturally use karein. Formal jagah par avoid karein.",
                    examplesEn = listOf(
                        "Can you pass me the salt, please?",
                        "Can you hold this bag for a second?",
                        "Can you send me that link on WhatsApp?"
                    ),
                    examplesHi = listOf(
                        "Kya tum namak aage badha sakte ho?",
                        "Kya tum ek second ke liye yeh bag pakad sakte ho?",
                        "Kya tum mujhe WhatsApp par woh link bhej sakte ho?"
                    )
                ),
                ModalUsageExample(
                    modalPattern = "Could you...?",
                    labelEn = "More polite",
                    labelHi = "adhik vinamr (More polite)",
                    toneType = ModalToneType.MORE_POLITE,
                    explanationEn = "Softer and more polite than 'Can you'. Perfect for strangers, customers, teachers, and offices.",
                    explanationHi = "'Can you' se zyada vinamr aur aadarpoorvak. Anjaan logo, office aur teachers se baat karte waqt best hai.",
                    examplesEn = listOf(
                        "Could you please repeat that?",
                        "Could you help me with this form?",
                        "Could you speak a little louder, please?"
                    ),
                    examplesHi = listOf(
                        "Kya aap kripya woh baat dohrayenge?",
                        "Kya aap is form mein meri madad kar sakte hain?",
                        "Kya aap kripya thoda tez bol sakte hain?"
                    )
                ),
                ModalUsageExample(
                    modalPattern = "Would you...?",
                    labelEn = "Polite (context-dependent)",
                    labelHi = "vinamr / sthiti anusar (Polite)",
                    toneType = ModalToneType.POLITE,
                    explanationEn = "Very polite when combined with 'mind' or used to ask for cooperation in daily and professional settings.",
                    explanationHi = "Bohot vinamr request ke liye. Aksar 'Would you mind...' ya cooperative requests mein bolte hain.",
                    examplesEn = listOf(
                        "Would you please close the window?",
                        "Would you mind waiting here for 5 minutes?",
                        "Would you give me a hand with this table?"
                    ),
                    examplesHi = listOf(
                        "Kya aap kripya khidki band kar denge?",
                        "Kya aapko yahan 5 minute wait karne mein koi pareshani to nahi?",
                        "Kya aap is table ko uthane mein thoda hath batayenge?"
                    )
                )
            ),
            communicationTipEn = "In daily English, adding 'please' with 'Could you...?' makes your request instantly sound friendly, warm, and respectful.",
            communicationTipHi = "Daily life mein 'Could you please...?' bolna sabse safe aur aadarpoorvak mana jata hai."
        ),

        // 2. PERMISSION
        CommunicationPurposeItem(
            id = "permission",
            number = "02",
            titleEn = "Asking & Giving Permission",
            titleHi = "anumti / ijazat mangna (Permission)",
            subtitleEn = "Can I...? • Could I...? • May I...?",
            subtitleHi = "aam se lekar aupcharik star tak ijazat mangna",
            descriptionEn = "Different modals allow you to move smoothly between relaxed everyday conversation and professional or official etiquette.",
            descriptionHi = "Aam dosto ki baat se lekar office ya interview tak alag-alag level ki ijazat lene ke liye sahi modal chunein.",
            comparisons = listOf(
                ModalUsageExample(
                    modalPattern = "Can I...?",
                    labelEn = "Common",
                    labelHi = "aam bolchal (Common)",
                    toneType = ModalToneType.COMMON,
                    explanationEn = "The most widely spoken form in daily modern English with peers, family, and shopkeepers.",
                    explanationHi = "Daily conversational English mein sabse aam. Dosto, parivar ya dukan par use hota hai.",
                    examplesEn = listOf(
                        "Can I use your pen for a minute?",
                        "Can I take a quick look at the menu?",
                        "Can I sit next to you?"
                    ),
                    examplesHi = listOf(
                        "Kya main ek minute ke liye aapka pen le sakta hoon?",
                        "Kya main menu dekh sakta hoon?",
                        "Kya main yahan aapke paas baith sakta hoon?"
                    )
                ),
                ModalUsageExample(
                    modalPattern = "Could I...?",
                    labelEn = "Softer / More polite",
                    labelHi = "komal / adhik vinamr (Softer)",
                    toneType = ModalToneType.MORE_POLITE,
                    explanationEn = "More cautious and gentle than 'Can I'. Ideal when speaking to senior colleagues, doctors, or new acquaintances.",
                    explanationHi = "'Can I' se thoda saumya aur respectful. Seniors, doctors ya naye logo se baat karte waqt useful hai.",
                    examplesEn = listOf(
                        "Could I ask you a quick question?",
                        "Could I leave 10 minutes early today?",
                        "Could I have a glass of water, please?"
                    ),
                    examplesHi = listOf(
                        "Kya main aapse ek chhota sa sawaal pooch sakta hoon?",
                        "Kya main aaj 10 minute pehle nikal sakta hoon?",
                        "Kya mujhe ek glass paani mil sakta hai, please?"
                    )
                ),
                ModalUsageExample(
                    modalPattern = "May I...?",
                    labelEn = "Formal",
                    labelHi = "aupcharik (Formal)",
                    toneType = ModalToneType.FORMAL,
                    explanationEn = "Standard formal etiquette. Used in classrooms, interviews, customer support, and official meetings.",
                    explanationHi = "Classroom, interview, court ya official meetings mein aadar ke sath ijazat maangne ka classic formal tareeka.",
                    examplesEn = listOf(
                        "May I come in, sir?",
                        "May I see your ID card, please?",
                        "May I speak to the manager?"
                    ),
                    examplesHi = listOf(
                        "Kya main andar aa sakta hoon, sir?",
                        "Kya main aapka ID card dekh sakta hoon?",
                        "Kya main manager se baat kar sakta hoon?"
                    )
                )
            ),
            communicationTipEn = "To give permission informally say 'Sure, go ahead' or 'Yes, you can'. In formal settings say 'Yes, certainly' or 'Yes, you may'.",
            communicationTipHi = "Ijazat dete waqt 'Sure, go ahead' (dosto ke sath) ya 'Certainly' (office mein) bolna bohot natural lagta hai."
        ),

        // 3. ADVICE & RECOMMENDATIONS
        CommunicationPurposeItem(
            id = "advice",
            number = "03",
            titleEn = "Giving Advice & Recommendations",
            titleHi = "salah aur margadarshan (Advice & Recommendations)",
            subtitleEn = "Could • Should • Must",
            subtitleHi = "halke vikalp se lekar kade nirdesh tak ki salah",
            descriptionEn = "Choose how strongly you want to guide someone: from offering an open possibility to giving direct, urgent direction.",
            descriptionHi = "Aap samne wale ko sirf ek vikalp de rahe hain ya zaroori salah, is hisab se modal chunein.",
            comparisons = listOf(
                ModalUsageExample(
                    modalPattern = "Could (Option / Gentle)",
                    labelEn = "Gentle",
                    labelHi = "halka vikalp (Gentle)",
                    toneType = ModalToneType.GENTLE,
                    explanationEn = "Presents an open suggestion or option without putting any pressure on the other person.",
                    explanationHi = "Bina kisi dabav ke ek aam idea ya option samne rakhna.",
                    examplesEn = listOf(
                        "You could try restarting your phone.",
                        "We could take the metro to avoid traffic.",
                        "You could call them before visiting."
                    ),
                    examplesHi = listOf(
                        "Aap phone restart karke dekh sakte hain.",
                        "Traffic se bachne ke liye hum metro se ja sakte hain.",
                        "Aap wahan jaane se pehle unhein call kar sakte hain."
                    )
                ),
                ModalUsageExample(
                    modalPattern = "Should (Best / Standard Advice)",
                    labelEn = "Common",
                    labelHi = "sabse aam salah (Common)",
                    toneType = ModalToneType.COMMON,
                    explanationEn = "The default modal for good ideas, health advice, everyday best practices, and constructive suggestions.",
                    explanationHi = "Kisi ko achhi aur sahi salah dene ka sabse common modal verb.",
                    examplesEn = listOf(
                        "You should drink more water during summer.",
                        "You should get at least 7 hours of sleep.",
                        "You shouldn't skip breakfast."
                    ),
                    examplesHi = listOf(
                        "Aapko garmiyon mein zyada paani peena chahiye.",
                        "Aapko kam se kam 7 ghante ki neend leni chahiye.",
                        "Aapko breakfast skip nahi karna chahiye."
                    )
                ),
                ModalUsageExample(
                    modalPattern = "Must (Strong necessity / Urgent)",
                    labelEn = "Strong necessity",
                    labelHi = "atyant aavashyak (Strong necessity)",
                    toneType = ModalToneType.STRONG,
                    explanationEn = "Reserved for critical safety, medical emergencies, strict rules, or urgent warnings.",
                    explanationHi = "Keval emergency, medical ya safety warnings ke liye jahan koi dusra vikalp na ho.",
                    examplesEn = listOf(
                        "You must see a doctor immediately.",
                        "You must wear a helmet on a two-wheeler.",
                        "You must not drive without a license."
                    ),
                    examplesHi = listOf(
                        "Aapko turant doctor ko dikhana hi chahiye.",
                        "Two-wheeler par helmet pehanna anivarya hai.",
                        "Bina license ke gaadi bilkul nahi chalani chahiye."
                    )
                )
            ),
            communicationTipEn = "Avoid using 'Must' for casual advice like movies or restaurants; use 'You should definitely try...' or 'You could check out...' instead.",
            communicationTipHi = "Aam baaton mein 'Must' bolna bohot katha lag sakta hai; wahan 'Should' ya 'Could' bolna natural hai."
        ),

        // 4. POSSIBILITY
        CommunicationPurposeItem(
            id = "possibility",
            number = "04",
            titleEn = "Expressing Possibility",
            titleHi = "sanbhavna jtana (Possibility)",
            subtitleEn = "Can • Could • May • Might",
            subtitleHi = "arth sandarbh aur batcheet ki sthiti par nirbhar karta hai",
            descriptionEn = "Modals express possibility based on real-world context, speaker confidence, and situations rather than fixed mathematical percentages.",
            descriptionHi = "Sambhavna kisi fixed percentage se nahi, balki bolne wale ke vishwas aur context ke anusaar tay hoti hai.",
            comparisons = listOf(
                ModalUsageExample(
                    modalPattern = "Can (General / Factual Possibility)",
                    labelEn = "General / Fact",
                    labelHi = "samany saty (General)",
                    toneType = ModalToneType.COMMON,
                    explanationEn = "Used for theoretical or general possibilities that can happen at any time as a matter of fact.",
                    explanationHi = "Aisi sambhavnaayein jo aamtaur par kabhi bhi sach ho sakti hain.",
                    examplesEn = listOf(
                        "Winters in Delhi can get very cold.",
                        "Learning a new language can be challenging.",
                        "Stress can affect your sleep cycle."
                    ),
                    examplesHi = listOf(
                        "Delhi mein sardiyan kaafi thandi ho sakti hain.",
                        "Nayi bhasha seekhna chunautipoorna ho sakta hai.",
                        "Tanaav aapki neend ko prabhavit kar sakta hai."
                    )
                ),
                ModalUsageExample(
                    modalPattern = "Could (Realistic Present / Future)",
                    labelEn = "Possible in context",
                    labelHi = "sanbhav (Contextual)",
                    toneType = ModalToneType.POLITE,
                    explanationEn = "Expresses a realistic possibility in a specific situation happening now or in the future.",
                    explanationHi = "Kisi vartaman ya aane wali sthiti mein koi kaam sambhav hone ka sanket.",
                    examplesEn = listOf(
                        "It could rain later, take an umbrella.",
                        "The train could be late due to fog.",
                        "That shop could be closed today."
                    ),
                    examplesHi = listOf(
                        "Baad mein baarish ho sakti hai, chhaata le lo.",
                        "Kohrre ki wajah se train late ho sakti hai.",
                        "Woh dukan aaj band ho sakti hai."
                    )
                ),
                ModalUsageExample(
                    modalPattern = "May (Likely / Fair Possibility)",
                    labelEn = "Likely in context",
                    labelHi = "uchit sanbhavna (Likely)",
                    toneType = ModalToneType.MORE_POLITE,
                    explanationEn = "Indicates a fair, reasonable possibility in professional and everyday communication.",
                    explanationHi = "Office ya daily context mein achhi khasi sambhavna dikhane ke liye.",
                    examplesEn = listOf(
                        "We may reach the venue before 6 PM.",
                        "The manager may join the call soon.",
                        "Prices may increase next month."
                    ),
                    examplesHi = listOf(
                        "Hum shaam 6 baje se pehle venue par pahunch sakte hain.",
                        "Manager jald hi call join kar sakte hain.",
                        "Agle mahine daam badh sakte hain."
                    )
                ),
                ModalUsageExample(
                    modalPattern = "Might (Uncertain / Hesitant)",
                    labelEn = "Uncertain / Hesitant",
                    labelHi = "anishchit / sankochpoorn (Uncertain)",
                    toneType = ModalToneType.GENTLE,
                    explanationEn = "Used when the speaker is less certain, hesitant, or presenting a less probable outcome.",
                    explanationHi = "Jab bolne wale ko thoda sandeh ho ya pakka vishwas na ho.",
                    examplesEn = listOf(
                        "I might stay home this weekend.",
                        "He might not remember my phone number.",
                        "They might delay the project launch."
                    ),
                    examplesHi = listOf(
                        "Shayad main is weekend ghar par hi rahoon.",
                        "Shayad use mera phone number yaad na ho.",
                        "Shayad woh project launch aage badha dein."
                    )
                )
            ),
            communicationTipEn = "Do not memorize rigid mathematical percentages (e.g. 50% vs 30%). In real conversations, tone, body language, and context convey your confidence level.",
            communicationTipHi = "Percentages yaad karne ki zaroorat nahi hai. Situation aur bolne ke tareeqe se sambhavna ka level samajh aata hai."
        ),

        // 5. OFFERS
        CommunicationPurposeItem(
            id = "offers",
            number = "05",
            titleEn = "Making Offers",
            titleHi = "madad ya cheez ki peshakash karna (Offers)",
            subtitleEn = "Can I...? • Shall I...? • Would you like...?",
            subtitleHi = "Kisi ko madad ya Kuch dene ki vinamr peshakash",
            descriptionEn = "When stepping up to help someone or offer food, drinks, or assistance, choose the phrase that best matches the atmosphere.",
            descriptionHi = "Kisi ki madad karne ya hospitality (chai/paani) offer karte waqt natural phrases use karein.",
            comparisons = listOf(
                ModalUsageExample(
                    modalPattern = "Can I...?",
                    labelEn = "Friendly & Direct",
                    labelHi = "dostana aur seedha (Friendly)",
                    toneType = ModalToneType.COMMON,
                    explanationEn = "Quick, everyday offer of assistance among friends, colleagues, or casual interactions.",
                    explanationHi = "Daily life mein turant madad offer karne ka quick tareeka.",
                    examplesEn = listOf(
                        "Can I help you carry those boxes?",
                        "Can I get you something cold to drink?",
                        "Can I give you a ride home?"
                    ),
                    examplesHi = listOf(
                        "Kya main un boxes ko uthane mein madad karoon?",
                        "Kya main aapke liye kuch thanda peene ko laaoon?",
                        "Kya main aapko ghar chhod doon?"
                    )
                ),
                ModalUsageExample(
                    modalPattern = "Shall I...?",
                    labelEn = "Helpful / Proactive",
                    labelHi = "shayak pahal (Proactive)",
                    toneType = ModalToneType.MORE_POLITE,
                    explanationEn = "Used with 'I' to proactively volunteer to do a helpful task for someone else.",
                    explanationHi = "Khud aage badhkar kisi ka kaam aasaan karne ki prastavana rakhna.",
                    examplesEn = listOf(
                        "Shall I turn on the fan for you?",
                        "Shall I email the meeting minutes to everyone?",
                        "Shall I call a taxi for you?"
                    ),
                    examplesHi = listOf(
                        "Kya main aapke liye pankha chala doon?",
                        "Kya main sabhi ko meeting minutes email kar doon?",
                        "Kya main aapke liye taxi book kar doon?"
                    )
                ),
                ModalUsageExample(
                    modalPattern = "Would you like...?",
                    labelEn = "Polite & Gracious",
                    labelHi = "ati vinamr (Polite & Gracious)",
                    toneType = ModalToneType.POLITE,
                    explanationEn = "The gold standard of hospitality, offering refreshments, services, and choices graciously.",
                    explanationHi = "Mehman-nawazi aur polite hospitality mein offer dene ka sabse best sentence structure.",
                    examplesEn = listOf(
                        "Would you like a cup of hot tea?",
                        "Would you like me to book your flight ticket?",
                        "Would you like some extra sauce with that?"
                    ),
                    examplesHi = listOf(
                        "Kya aap ek cup garam chai lena pasand karenge?",
                        "Kya aap chahenge ki main aapka flight ticket book kar doon?",
                        "Kya aapke liye thodi extra sauce laaoon?"
                    )
                )
            ),
            communicationTipEn = "To accept an offer warmly say 'Yes please, that would be lovely!' To decline politely say 'No thank you, I am fine.'",
            communicationTipHi = "Offer accept karte waqt 'Yes, please!' aur decline karte waqt 'No, thank you' zaroor bolein."
        ),

        // 6. INVITATIONS
        CommunicationPurposeItem(
            id = "invitations",
            number = "06",
            titleEn = "Invitations",
            titleHi = "nimantran / nyota dena (Invitations)",
            subtitleEn = "Would you like to...? • Can / Will you come...?",
            subtitleHi = "svabhavik aur vinamrta se nyota dena",
            descriptionEn = "Inviting someone out for lunch, coffee, or a weekend plan sounds most natural and polite with 'Would you like to...?'",
            descriptionHi = "Lunch, coffee ya event par invite karte waqt 'Would you like to...?' bolna sabse standard aur warm lagta hai.",
            comparisons = listOf(
                ModalUsageExample(
                    modalPattern = "Would you like to...? (Recommended)",
                    labelEn = "Natural & Polite",
                    labelHi = "svabhavik aur vinamr (Recommended)",
                    toneType = ModalToneType.POLITE,
                    explanationEn = "The most elegant and pressure-free way to invite anyone to join an activity.",
                    explanationHi = "Kisi ko bina dabav ke pyare aur vinamr dhang se invite karne ka natural formula.",
                    examplesEn = listOf(
                        "Would you like to join us for dinner tonight?",
                        "Would you like to grab a coffee this evening?",
                        "Would you like to come with us to the book fair?"
                    ),
                    examplesHi = listOf(
                        "Kya aap aaj raat hamare sath dinner par chalna pasand karenge?",
                        "Kya aap aaj shaam coffee peene chalenge?",
                        "Kya aap hamare sath book fair chalna chahenge?"
                    )
                ),
                ModalUsageExample(
                    modalPattern = "Can you come...? / Will you come...?",
                    labelEn = "Casual / Direct",
                    labelHi = "anaupcharik v seedha (Casual)",
                    toneType = ModalToneType.COMMON,
                    explanationEn = "Common in close-knit friend circles and casual text messages.",
                    explanationHi = "Pakke dosto aur family groups mein direct invite karne ke liye.",
                    examplesEn = listOf(
                        "Can you come to my birthday party on Sunday?",
                        "Will you be able to make it to the movie?",
                        "Can you join our group study session?"
                    ),
                    examplesHi = listOf(
                        "Kya tum Sunday ko meri birthday party mein aa sakte ho?",
                        "Kya tum movie dekhne aa paoge?",
                        "Kya tum hamari group study join kar sakte ho?"
                    )
                )
            ),
            communicationTipEn = "When inviting, using 'Would you like to join us for...' sounds much warmer and more inclusive than asking 'Are you free?'",
            communicationTipHi = "Dosto ya colleagues ko invite karte waqt 'Would you like to join us...' bolna bohot welcoming lagta hai."
        ),

        // 7. SUGGESTIONS
        CommunicationPurposeItem(
            id = "suggestions",
            number = "07",
            titleEn = "Making Suggestions",
            titleHi = "sujhav dena (Suggestions)",
            subtitleEn = "Could • Should • Shall we...?",
            subtitleHi = "doston aur teem ke saath milakar plan bnana",
            descriptionEn = "Suggestions range from exploring possible ideas, recommending a smart move, to rallying a group together.",
            descriptionHi = "Ideas explore karne se lekar group ke sath milkar plan execute karne tak alag-alag modals kaam aate hain.",
            comparisons = listOf(
                ModalUsageExample(
                    modalPattern = "Could (Exploring Ideas / Options)",
                    labelEn = "Gentle option",
                    labelHi = "halka vikalp (Gentle)",
                    toneType = ModalToneType.GENTLE,
                    explanationEn = "Presents one idea among several options during brainstorming or casual planning.",
                    explanationHi = "Planning karte waqt ek aam vikalp samne rakhna bina kisi compulsion ke.",
                    examplesEn = listOf(
                        "We could try that new Italian restaurant downtown.",
                        "You could take an online practice test first.",
                        "We could reschedule the meeting to Thursday."
                    ),
                    examplesHi = listOf(
                        "Hum market ke us naye Italian restaurant ko try kar sakte hain.",
                        "Aap pehle ek online practice test dekar dekh sakte hain.",
                        "Hum meeting ko Thursday ke liye reschedule kar sakte hain."
                    )
                ),
                ModalUsageExample(
                    modalPattern = "Should (Smart Recommendation)",
                    labelEn = "Common advice",
                    labelHi = "skaratmak sujhav (Recommendation)",
                    toneType = ModalToneType.COMMON,
                    explanationEn = "Signals that an idea is beneficial, practical, and highly recommended.",
                    explanationHi = "Yeh batata hai ki yeh idea kaafi accha aur faydemand rahega.",
                    examplesEn = listOf(
                        "We should leave early to beat the morning traffic.",
                        "You should save a copy of this file on cloud storage.",
                        "We should book the tickets today before they sell out."
                    ),
                    examplesHi = listOf(
                        "Subah ke traffic se bachne ke liye humein jaldi nikalna chahiye.",
                        "Aapko is file ki ek copy cloud par save kar leni chahiye.",
                        "Tickets khatam hone se pehle humein aaj hi book kar lena chahiye."
                    )
                ),
                ModalUsageExample(
                    modalPattern = "Shall we...? (Group Action / Invitation to Act)",
                    labelEn = "Cooperative",
                    labelHi = "smooh sahyog (Cooperative)",
                    toneType = ModalToneType.POLITE,
                    explanationEn = "Used with 'we' to invite collective consensus and move forward together as a group.",
                    explanationHi = "'We' ke sath milkar group mein ek sath aage badhne ya shuru karne ka vinamr prastav.",
                    examplesEn = listOf(
                        "Shall we start the presentation now?",
                        "Shall we take a short 10-minute break?",
                        "Shall we order some snacks for the team?"
                    ),
                    examplesHi = listOf(
                        "Kya hum ab presentation shuru karein?",
                        "Kya hum 10 minute ka chhota break le lein?",
                        "Kya hum team ke liye kuch snacks order karein?"
                    )
                )
            ),
            communicationTipEn = "In meetings and group hangouts, 'Shall we start?' is an energetic, polite way to transition into the main activity.",
            communicationTipHi = "Group meetings mein 'Shall we start?' bolkar session start karna bohot professional lagta hai."
        ),

        // 8. PROMISES & WILLINGNESS
        CommunicationPurposeItem(
            id = "promises",
            number = "08",
            titleEn = "Promises & Willingness",
            titleHi = "vada aur tatparta (Promises & Willingness)",
            subtitleEn = "Will • Would",
            subtitleHi = "seedhe vade aur kalpnik ya vinamr ichchha",
            descriptionEn = "Distinguish between immediate, real-world commitments and conditional or polite willingness.",
            descriptionHi = "Vastavik vachan/tatparta (Will) aur vinamr/kalpanik ichha (Would) ke beech ka farq samjhein.",
            comparisons = listOf(
                ModalUsageExample(
                    modalPattern = "Will (Direct Promise & Instant Willingness)",
                    labelEn = "Common & Direct",
                    labelHi = "seedha vada / tatparta (Common)",
                    toneType = ModalToneType.COMMON,
                    explanationEn = "Used for real-life firm promises, spontaneous decisions, and immediate willingness to help.",
                    explanationHi = "Pakka vada karne, turant faisla lene aur bina shart madad ke liye tayyar rehna.",
                    examplesEn = listOf(
                        "I will call you as soon as I land.",
                        "Don't worry, I will keep your secret safe.",
                        "I'll carry that heavy suitcase for you."
                    ),
                    examplesHi = listOf(
                        "Main land karte hi aapko call karunga.",
                        "Chinta mat karo, main tumhari baat secret rakhunga.",
                        "Main tumhare liye woh bhari suitcase utha loonga."
                    )
                ),
                ModalUsageExample(
                    modalPattern = "Would (Polite or Hypothetical Willingness)",
                    labelEn = "Polite / Hypothetical",
                    labelHi = "vinamr / kalpnik sandarbh (Hypothetical)",
                    toneType = ModalToneType.POLITE,
                    explanationEn = "Used for polite expressions of preference or imagined/conditional willingness ('if possible').",
                    explanationHi = "Kalpanik sthitiyon (agar sambhav ho) ya bohot vinamr dhang se apni ichha jatane ke liye.",
                    examplesEn = listOf(
                        "I would love to help you with that project.",
                        "I would be glad to attend your wedding.",
                        "If I had time, I would join you guys."
                    ),
                    examplesHi = listOf(
                        "Mujhe us project mein aapki madad karke bohot khushi hogi.",
                        "Mujhe aapki shaadi mein aakar behad anand hoga.",
                        "Agar mere paas samay hota, to main aap logo ke sath zaroor aata."
                    )
                )
            ),
            communicationTipEn = "Use 'I'll' (I will) for quick everyday promises like 'I'll be there in 5 minutes'. It sounds natural, crisp, and confident.",
            communicationTipHi = "Daily conversation mein 'I will' ki jagah short form 'I'll' (e.g., I'll be right back) use karein."
        ),

        // 9. NECESSITY & OBLIGATION
        CommunicationPurposeItem(
            id = "necessity",
            number = "09",
            titleEn = "Necessity & Obligation",
            titleHi = "zroorat aur anivaryta (Necessity & Obligation)",
            subtitleEn = "Have to • Must • Don't have to vs Mustn't",
            subtitleHi = "vyavharik zroorat, kanoonee niyam aur sakht mnahee",
            descriptionEn = "Understand the critical differences between practical situational necessities, personal obligations, and absolute prohibitions.",
            descriptionHi = "Sthitigat zaroorat (Have to), vyaktigat anivāryatā (Must), aur strict manahi (Mustn't) ke beech ka mahatvapurna antar samjhein.",
            comparisons = listOf(
                ModalUsageExample(
                    modalPattern = "Have to (Practical / External Necessity)",
                    labelEn = "Practical necessity",
                    labelHi = "vyavharik / bahree zroorat (Practical)",
                    toneType = ModalToneType.COMMON,
                    explanationEn = "Arises from daily routines, office rules, appointments, and external conditions beyond personal choice.",
                    explanationHi = "Daftar ke niyam, schedule, doctor appointment ya aam sthitiyon ki wajah se zaroori kaam.",
                    examplesEn = listOf(
                        "I have to wake up early tomorrow for my exam.",
                        "We have to submit the tax documents by Friday.",
                        "She has to renew her passport before traveling."
                    ),
                    examplesHi = listOf(
                        "Mujhe exam ke liye kal subah jaldi uthna padega.",
                        "Humein Friday tak tax documents submit karne hain.",
                        "Use travel karne se pehle apna passport renew karana padega."
                    )
                ),
                ModalUsageExample(
                    modalPattern = "Must (Strong / Personal Obligation)",
                    labelEn = "Strong obligation",
                    labelHi = "sakht / vyaktigat anivaryta (Strong)",
                    toneType = ModalToneType.STRONG,
                    explanationEn = "Comes from a strong internal feeling of duty, strict laws, or absolute moral imperatives.",
                    explanationHi = "Androoni pakka iraada ya kanooni roop se atyant anivarya niyam.",
                    examplesEn = listOf(
                        "I must finish this book tonight.",
                        "All passengers must fasten their seatbelts.",
                        "We must respect traffic rules."
                    ),
                    examplesHi = listOf(
                        "Mujhe aaj raat yeh kitaab khatam karni hi hai.",
                        "Sabhi yaatriyon ko seatbelt baandhna anivarya hai.",
                        "Humein traffic niyamon ka palan zaroor karna chahiye."
                    )
                )
            ),
            specialContrast = SpecialContrastNote(
                titleEn = "Critical Difference: Negative Forms",
                titleHi = "zaroori antar: Don't have to bnam Mustn't",
                item1En = "You don't have to go",
                item1Hi = "Tumhein jaane ki zroorat nahi hai (marjee Tumhari hai)",
                item1MeaningEn = "NO OBLIGATION: It is optional. You can go if you want, but you are not forced to go.",
                item1MeaningHi = "Koi dabav nahi hai; agar jana chahein to ja sakte hain, par zaroori nahi hai.",
                item2En = "You mustn't go",
                item2Hi = "Tumhein bilkul nahi jaana chahiye (sakht mnahee hai)",
                item2MeaningEn = "PROHIBITION: It is strictly forbidden / dangerous. You do not have permission to go.",
                item2MeaningHi = "Sakht manahi / kanoonan galat; bilkul bhi nahi jana hai."
            ),
            communicationTipEn = "Remember: 'Don't have to' means you have freedom of choice. 'Must not / Mustn't' means you have NO choice at all (forbidden).",
            communicationTipHi = "Dhyan rahe: 'Don't have to' = Vikalp hai (No pressure), 'Mustn't' = Bilkul mana hai (Strict prohibition)."
        )
    )
}
