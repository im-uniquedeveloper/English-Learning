package com.example.englishapp.data

data class ModalStructureForms(
    val affirmativeFormula: String,
    val affirmativeExampleEn: String,
    val affirmativeExampleHi: String,
    val negativeFormula: String,
    val negativeExampleEn: String,
    val negativeExampleHi: String,
    val questionFormula: String,
    val questionExampleEn: String,
    val questionExampleHi: String
)

data class ModalDailyExample(
    val sentenceEn: String,
    val sentenceHi: String,
    val contextEn: String,
    val contextHi: String,
    val formType: String // "Affirmative", "Negative", "Question"
)

data class ModalItem(
    val id: String,
    val number: String,
    val name: String,
    val hindiTitle: String,
    val tag: String,
    val pronunciation: String,
    val definitionEn: String,
    val definitionHi: String,
    val mainUsesEn: List<String>,
    val mainUsesHi: List<String>,
    val structures: ModalStructureForms,
    val dailyExamples: List<ModalDailyExample>
)

object ModalsRepository {

    val allModals: List<ModalItem> = listOf(
        // 1. CAN
        ModalItem(
            id = "can",
            number = "01",
            name = "Can",
            hindiTitle = "sakna (yogyta / anaupcharik anumti)",
            tag = "Ability & Permission",
            pronunciation = "/kæn/",
            definitionEn = "'Can' is used to express present ability, general possibility, informal permission, and friendly requests.",
            definitionHi = "'Can' ka prayog vartaman mein kisi kaam ko karne ki yogyata (ability), aam sambhavna (possibility), ya dosto ke sath anumat (permission) lene-dene ke liye hota hai.",
            mainUsesEn = listOf(
                "Present Ability: To show what someone is able to do right now.",
                "Informal Permission: Asking or giving permission in casual situations (friends/family).",
                "Informal Requests: Asking someone to do something in everyday conversations.",
                "General Possibility: Describing things that are generally possible."
            ),
            mainUsesHi = listOf(
                "Vartaman ki Yogyata (Ability): Jo kaam aap abhi kar sakte hain (jaise: I can speak English).",
                "Informal Anumat (Permission): Dosto ya parivaar se aam baatcheet mein ijazat lena/dena.",
                "Casual Nivedan (Request): Daily life mein kisi se aam request karna.",
                "Aam Sambhavna (Possibility): Aisi ghatnaayein jo aamtaur par sambhav hoti hain."
            ),
            structures = ModalStructureForms(
                affirmativeFormula = "Subject + can + V1 (Base Verb) + Object",
                affirmativeExampleEn = "I can speak English.",
                affirmativeExampleHi = "Main English bol sakta hoon.",
                negativeFormula = "Subject + cannot / can't + V1 + Object",
                negativeExampleEn = "I cannot speak English.",
                negativeExampleHi = "Main English nahi bol sakta hoon.",
                questionFormula = "Can + Subject + V1 + Object?",
                questionExampleEn = "Can you speak English?",
                questionExampleHi = "Kya aap English bol sakte hain?"
            ),
            dailyExamples = listOf(
                ModalDailyExample(
                    sentenceEn = "I can drive a car smoothly.",
                    sentenceHi = "Main aasaani se car chala sakta hoon.",
                    contextEn = "Expressing Ability",
                    contextHi = "Kshamata Batana",
                    formType = "Affirmative"
                ),
                ModalDailyExample(
                    sentenceEn = "She can't come to the party tonight.",
                    sentenceHi = "Woh aaj raat party mein nahi aa sakti.",
                    contextEn = "Negative Ability / Inability",
                    contextHi = "Asamarth-ta Batana",
                    formType = "Negative"
                ),
                ModalDailyExample(
                    sentenceEn = "Can you pass the water bottle, please?",
                    sentenceHi = "Kya aap paani ki bottle aage badha sakte hain?",
                    contextEn = "Casual Request",
                    contextHi = "Aam Nivedan",
                    formType = "Question"
                ),
                ModalDailyExample(
                    sentenceEn = "You can use my laptop for your study.",
                    sentenceHi = "Aap apni padhai ke liye mera laptop istemal kar sakte hain.",
                    contextEn = "Giving Permission",
                    contextHi = "Ijazat Dena",
                    formType = "Affirmative"
                )
            )
        ),

        // 2. COULD
        ModalItem(
            id = "could",
            number = "02",
            name = "Could",
            hindiTitle = "ska / sakta tha (bhootkal yogyta / vinamr nivedan)",
            tag = "Past Ability & Polite Request",
            pronunciation = "/kʊd/",
            definitionEn = "'Could' is the past form of 'can' for past ability. In present tense, it is widely used for polite requests and weak possibility.",
            definitionHi = "'Could' ka prayog bhootkaal ki kshamata (past ability) batane ke liye hota hai. Saath hi vartaman mein kisi se vinamra nivedan (polite request) karne ke liye yeh sabse behtareen shabd hai.",
            mainUsesEn = listOf(
                "Past Ability: What someone was able to do in the past.",
                "Polite Requests & Permissions: Asking someone nicely in the present (more polite than 'can').",
                "Weak Possibility: Talking about something that is possible but not guaranteed.",
                "Hypothetical Situations: Describing what is theoretically possible."
            ),
            mainUsesHi = listOf(
                "Bhootkaal ki Kshamata (Past Ability): Purane samay mein aap kya kar paate the.",
                "Vinamra Nivedan (Polite Request): Vartaman mein aadar ke sath nivedan karna (jaise: Could you help me?).",
                "Kamzor Sambhavna (Weak Possibility): Shayad aisa ho sakta hai.",
                "Narm Anumat (Polite Permission): Kripya kya main yeh kar sakta hoon."
            ),
            structures = ModalStructureForms(
                affirmativeFormula = "Subject + could + V1 (Base Verb) + Object",
                affirmativeExampleEn = "I could run very fast when I was a child.",
                affirmativeExampleHi = "Jab main baccha tha, tab main bahut tez daud sakta tha.",
                negativeFormula = "Subject + could not / couldn't + V1 + Object",
                negativeExampleEn = "He could not attend the meeting yesterday.",
                negativeExampleHi = "Woh kal meeting mein shamil nahi ho saka.",
                questionFormula = "Could + Subject + V1 + Object?",
                questionExampleEn = "Could you please help me with this?",
                questionExampleHi = "Kya aap kripya isme meri madad kar sakte hain?"
            ),
            dailyExamples = listOf(
                ModalDailyExample(
                    sentenceEn = "Could you speak a little louder?",
                    sentenceHi = "Kya aap thoda aur zor se bol sakte hain?",
                    contextEn = "Polite Request",
                    contextHi = "Vinamra Nivedan",
                    formType = "Question"
                ),
                ModalDailyExample(
                    sentenceEn = "I couldn't hear your voice properly.",
                    sentenceHi = "Main aapki aawaaz theek se nahi sun saka.",
                    contextEn = "Past Inability",
                    contextHi = "Peechli Asamarth-ta",
                    formType = "Negative"
                ),
                ModalDailyExample(
                    sentenceEn = "She could read and write at the age of four.",
                    sentenceHi = "Woh 4 saal ki umar mein padh aur likh sakti thi.",
                    contextEn = "Past Ability",
                    contextHi = "Pehle ki Yogyata",
                    formType = "Affirmative"
                ),
                ModalDailyExample(
                    sentenceEn = "It could rain later, so take an umbrella.",
                    sentenceHi = "Baad mein barish ho sakti hai, isliye chhata le lo.",
                    contextEn = "Possibility",
                    contextHi = "Sambhavna",
                    formType = "Affirmative"
                )
            )
        ),

        // 3. MAY
        ModalItem(
            id = "may",
            number = "03",
            name = "May",
            hindiTitle = "sakna (aupcharik anumti / 50% sanbhavna)",
            tag = "Formal Permission & Possibility",
            pronunciation = "/meɪ/",
            definitionEn = "'May' is used for formal permission (teachers, office, elders), expressing medium/strong possibility (around 50%), and giving blessings.",
            definitionHi = "'May' ka prayog formal mahol (office, teachers, badon ke sath) mein ijazat mangne ya dene, lagbhag 50% sambhavna batane aur shubhkaamnaayein dene ke liye hota hai.",
            mainUsesEn = listOf(
                "Formal Permission: Respectful asking or giving of permission (e.g. in school, office).",
                "Medium Possibility (50%): When an event has a realistic chance of happening.",
                "Wishes & Blessings: Expressing good wishes, prayers, or hopes.",
                "Formal Prohibition (May not): Formal rules stating something is disallowed."
            ),
            mainUsesHi = listOf(
                "Formal Ijazat (Permission): School ya office mein aadar se permission lena (May I come in?).",
                "50% Sambhavna (Possibility): Shayad aisa ho sakta hai.",
                "Dua ya Shubhkaamna (Wishes): May God bless you jaisi shubhkaamnaayein.",
                "Niyam aur Rukaavat (Formal Prohibition): Exam hall ya office rules batane ke liye."
            ),
            structures = ModalStructureForms(
                affirmativeFormula = "Subject + may + V1 (Base Verb) + Object",
                affirmativeExampleEn = "She may join our team for lunch today.",
                affirmativeExampleHi = "Woh aaj lunch ke liye hamare sath jud sakti hai.",
                negativeFormula = "Subject + may not + V1 + Object",
                negativeExampleEn = "You may not leave the examination hall early.",
                negativeExampleHi = "Aap examination hall se jaldi bahar nahi ja sakte.",
                questionFormula = "May + Subject + V1 + Object?",
                questionExampleEn = "May I come in, sir?",
                questionExampleHi = "Kya main andar aa sakta hoon, sir?"
            ),
            dailyExamples = listOf(
                ModalDailyExample(
                    sentenceEn = "May I ask a quick question?",
                    sentenceHi = "Kya main ek chhota sawal pooch sakta hoon?",
                    contextEn = "Formal Asking",
                    contextHi = "Aadar se Poochna",
                    formType = "Question"
                ),
                ModalDailyExample(
                    sentenceEn = "The flight may arrive on time today.",
                    sentenceHi = "Aaj flight samay par aa sakti hai.",
                    contextEn = "50% Possibility",
                    contextHi = "Sambhavna",
                    formType = "Affirmative"
                ),
                ModalDailyExample(
                    sentenceEn = "Visitors may not enter this area without a pass.",
                    sentenceHi = "Pass ke bina aagantuk is kshetra mein pravesh nahi kar sakte.",
                    contextEn = "Formal Rule",
                    contextHi = "Karyalaya Niyam",
                    formType = "Negative"
                ),
                ModalDailyExample(
                    sentenceEn = "May you succeed in all your goals!",
                    sentenceHi = "Aap apne sabhi lakshyon mein safal hon!",
                    contextEn = "Blessing / Wish",
                    contextHi = "Shubhkaamna",
                    formType = "Affirmative"
                )
            )
        ),

        // 4. MIGHT
        ModalItem(
            id = "might",
            number = "04",
            name = "Might",
            hindiTitle = "shayad hi (kamazor sanbhavna / 20-30%)",
            tag = "Weak Possibility & Tentative Suggestions",
            pronunciation = "/maɪt/",
            definitionEn = "'Might' expresses low or weak possibility (about 20-30% chance). It means something is possible, but not very likely.",
            definitionHi = "'Might' ka prayog bahut kam sambhavna (lagbhag 20-30% chance) darshane ke liye hota hai. Iska matlab hai 'shayad hi aisa ho'.",
            mainUsesEn = listOf(
                "Weak Possibility: Something might happen, but the chance is low.",
                "Hesitant Suggestion: Suggesting something very gently without being forceful.",
                "Reported Speech: Past form of 'may' in indirect sentences."
            ),
            mainUsesHi = listOf(
                "Kamzor Sambhavna (Weak Chance): Jab kisi baat ka hona pakka na ho aur chance kam ho.",
                "Halka Sujhav (Tentative Suggestion): Dheere se sujhav dena bina dabav ke.",
                "Indirect Speech: May ke bhootkaal roop mein."
            ),
            structures = ModalStructureForms(
                affirmativeFormula = "Subject + might + V1 (Base Verb) + Object",
                affirmativeExampleEn = "It might rain today, but the sky looks clear.",
                affirmativeExampleHi = "Aaj shayad barish ho sakti hai, par aasmaan saaf lag raha hai.",
                negativeFormula = "Subject + might not + V1 + Object",
                negativeExampleEn = "They might not come to the party tonight.",
                negativeExampleHi = "Shayad woh aaj raat party mein na aayein.",
                questionFormula = "Might + Subject + V1 + Object?",
                questionExampleEn = "Might I suggest a different restaurant?",
                questionExampleHi = "Kya main ek doosra restaurant sujhane ki anumati le sakta hoon?"
            ),
            dailyExamples = listOf(
                ModalDailyExample(
                    sentenceEn = "I might call him later if I get free time.",
                    sentenceHi = "Agar mujhe fursat mili toh main shayad use baad mein call karunga.",
                    contextEn = "Weak Possibility",
                    contextHi = "Kam Chance",
                    formType = "Affirmative"
                ),
                ModalDailyExample(
                    sentenceEn = "She might not know about the schedule change.",
                    sentenceHi = "Shayad use samay ke badlaav ke baare mein na pata ho.",
                    contextEn = "Negative Uncertainty",
                    contextHi = "Anishchit-ta",
                    formType = "Negative"
                ),
                ModalDailyExample(
                    sentenceEn = "We might visit Jaipur next month if tickets are available.",
                    sentenceHi = "Agar tickets mile toh hum agle mahine Jaipur ja sakte hain.",
                    contextEn = "Conditional Possibility",
                    contextHi = "Shartiya Sambhavna",
                    formType = "Affirmative"
                )
            )
        ),

        // 5. WILL
        ModalItem(
            id = "will",
            number = "05",
            name = "Will",
            hindiTitle = "ga / ge / gee (dridh sankalp / tatkal nirnay / pakka vada)",
            tag = "Future & Decision & Promise",
            pronunciation = "/wɪl/",
            definitionEn = "'Will' is used for instant decisions made right now, firm promises, commitments, predictions, and expressing willingness.",
            definitionHi = "'Will' ka prayog baatcheet ke dauran turant liye gaye faislon (instant decisions), pakke vaadon (promises), bhavishyavani (predictions) aur dridh sankalp ke liye hota hai.",
            mainUsesEn = listOf(
                "Instant Decisions: Decisions made at the very moment of speaking.",
                "Promises & Commitments: Giving someone your firm word.",
                "Future Predictions: Stating facts or confident beliefs about the future.",
                "Offers & Willingness: Willingly offering to help someone."
            ),
            mainUsesHi = listOf(
                "Turant Liya Gaya Faisla (Instant Decision): Bolte waqt liya gaya nirnay (jaise: I'll answer the door).",
                "Pakka Vaada (Promise): Kisi ko bharosa dilana (I will help you).",
                "Bhavishya ki Baatein (Future Facts): Aage hone wali ghatnaayein.",
                "Sahyog ki Ichha (Willingness): Khud aage badhkar madad karna."
            ),
            structures = ModalStructureForms(
                affirmativeFormula = "Subject + will + V1 (Base Verb) + Object",
                affirmativeExampleEn = "I will help you with your project.",
                affirmativeExampleHi = "Main aapke project mein aapki madad karunga.",
                negativeFormula = "Subject + will not / won't + V1 + Object",
                negativeExampleEn = "I will not repeat this mistake.",
                negativeExampleHi = "Main yeh galti dobara nahi dohraunga.",
                questionFormula = "Will + Subject + V1 + Object?",
                questionExampleEn = "Will you join us for dinner tonight?",
                questionExampleHi = "Kya aap aaj raat hamare sath dinner mein shamil honge?"
            ),
            dailyExamples = listOf(
                ModalDailyExample(
                    sentenceEn = "I will call you as soon as I reach home.",
                    sentenceHi = "Ghar pahunchte hi main aapko call karunga.",
                    contextEn = "Promise / Assurance",
                    contextHi = "Vaada / Bharosa",
                    formType = "Affirmative"
                ),
                ModalDailyExample(
                    sentenceEn = "The phone is ringing; I will answer it.",
                    sentenceHi = "Phone baj raha hai; main uthata hoon.",
                    contextEn = "Instant Decision",
                    contextHi = "Turant Nirnay",
                    formType = "Affirmative"
                ),
                ModalDailyExample(
                    sentenceEn = "He won't agree to this condition.",
                    sentenceHi = "Woh is shart par sehmat nahi hoga.",
                    contextEn = "Negative Refusal / Prediction",
                    contextHi = "Inkar ya Bhavishyavani",
                    formType = "Negative"
                ),
                ModalDailyExample(
                    sentenceEn = "Will you please send the file by evening?",
                    sentenceHi = "Kya aap kripya shaam tak file bhej denge?",
                    contextEn = "Polite Request / Question",
                    contextHi = "Sawal / Nivedan",
                    formType = "Question"
                )
            )
        ),

        // 6. WOULD
        ModalItem(
            id = "would",
            number = "06",
            name = "Would",
            hindiTitle = "ta / te / tee (vinamr request / purani aadat / kalpnik sthiti)",
            tag = "Polite Request & Hypothetical & Past Habit",
            pronunciation = "/wʊd/",
            definitionEn = "'Would' is used for polite offers ('Would you like...?'), polite requests, past habitual actions, and hypothetical situations.",
            definitionHi = "'Would' ka prayog behad vinamra nivedan (polite request/offer), bhootkaal ki aadat (past habit - kiya karte the), aur kalpanik sthitiyon (hypothetical situations) ke liye hota hai.",
            mainUsesEn = listOf(
                "Polite Offers & Invitations: 'Would you like some tea?'",
                "Polite Requests: 'Would you please close the door?'",
                "Past Habitual Action: Things someone repeatedly did in the past.",
                "Hypothetical Conditionals: Imagining unreal situations (If I had time, I would learn Spanish)."
            ),
            mainUsesHi = listOf(
                "Vinamra Prastav (Polite Offer): Mehmano se aadar se poochna (Would you like tea?).",
                "Vinamra Nivedan (Polite Request): Kripya kya aap yeh kar denge.",
                "Peechli Aadat (Past Habit): Hum bachpan mein aisa kiya karte the.",
                "Kalpanik Baatein (Imaginary/Hypothetical): Agar aisa hota toh main waisa karta."
            ),
            structures = ModalStructureForms(
                affirmativeFormula = "Subject + would + V1 (Base Verb) + Object",
                affirmativeExampleEn = "I would love to learn conversational English.",
                affirmativeExampleHi = "Mujhe conversational English seekhna bahut pasand aayega.",
                negativeFormula = "Subject + would not / wouldn't + V1 + Object",
                negativeExampleEn = "I wouldn't worry too much about that minor error.",
                negativeExampleHi = "Main us chhoti galti ke baare mein zyada chinta nahi karta.",
                questionFormula = "Would + Subject + V1 + Object?",
                questionExampleEn = "Would you like a cup of hot tea?",
                questionExampleHi = "Kya aap ek cup garam chai lena pasand karenge?"
            ),
            dailyExamples = listOf(
                ModalDailyExample(
                    sentenceEn = "Would you mind closing the window, please?",
                    sentenceHi = "Kya aap kripya khidki band kar denge?",
                    contextEn = "Polite Request",
                    contextHi = "Vinamra Nivedan",
                    formType = "Question"
                ),
                ModalDailyExample(
                    sentenceEn = "When we were kids, we would play cricket every evening.",
                    sentenceHi = "Jab hum bacche the, hum roz shaam cricket khela karte the.",
                    contextEn = "Past Habit",
                    contextHi = "Bhootkaal ki Aadat",
                    formType = "Affirmative"
                ),
                ModalDailyExample(
                    sentenceEn = "I would help him, but I am extremely busy right now.",
                    sentenceHi = "Main uski madad karta, lekin abhi main behad vyast hoon.",
                    contextEn = "Hypothetical Willingness",
                    contextHi = "Kalpanik Ichha",
                    formType = "Affirmative"
                ),
                ModalDailyExample(
                    sentenceEn = "She wouldn't listen to anyone's advice yesterday.",
                    sentenceHi = "Kal usne kisi ki salah nahi suni.",
                    contextEn = "Past Refusal",
                    contextHi = "Inkar",
                    formType = "Negative"
                )
            )
        ),

        // 7. SHALL
        ModalItem(
            id = "shall",
            number = "07",
            name = "Shall",
            hindiTitle = "chlen? / kya Main kroon? (sujhav / peshakash / aupcharik niyam)",
            tag = "Suggestions & Offers with 'I' and 'We'",
            pronunciation = "/ʃæl/",
            definitionEn = "'Shall' is primarily used with 'I' and 'We' in questions to make polite offers and suggestions. In formal documents, it denotes legal obligation.",
            definitionHi = "'Shall' ka prayog mukhya roop se 'I' aur 'We' ke sath sawal poochte waqt vinamra sujhav (suggestions) aur sahyog ki peshkash (offers) ke liye hota hai. Official niyam ke liye bhi yeh prayog hota hai.",
            mainUsesEn = listOf(
                "Polite Suggestions: Making group suggestions with 'We' (Shall we go?).",
                "Polite Offers: Offering personal help with 'I' (Shall I carry your bag?).",
                "Asking for Directions/Advice: 'Where shall we meet?'",
                "Formal / Legal Rules: Written laws and contracts (The tenant shall pay on time)."
            ),
            mainUsesHi = listOf(
                "Sujhav Dena (Suggestion with We): Chalein? Kya hum shuru karein? (Shall we start?).",
                "Madad ki Peshkash (Offer with I): Kya main aapka bag utha loon? (Shall I carry this?).",
                "Rasta ya Rai Maangna: Ab hum kahan chalein? (Where shall we go?).",
                "Kanooni Niyam (Legal Obligation): Official contracts aur rules mein."
            ),
            structures = ModalStructureForms(
                affirmativeFormula = "Subject (I/We) + shall + V1 (Base Verb) + Object",
                affirmativeExampleEn = "We shall overcome all difficulties with consistent practice.",
                affirmativeExampleHi = "Hum lagatar abhyas se sabhi mushkilon ko paar kar lenge.",
                negativeFormula = "Subject + shall not / shan't + V1 + Object",
                negativeExampleEn = "We shall not forget your support during tough times.",
                negativeExampleHi = "Hum mushkil samay mein aapke sahyog ko nahi bhulenge.",
                questionFormula = "Shall + Subject (I/We) + V1 + Object?",
                questionExampleEn = "Shall we start the practice session now?",
                questionExampleHi = "Kya hum ab practice session shuru karein?"
            ),
            dailyExamples = listOf(
                ModalDailyExample(
                    sentenceEn = "Shall I make a cup of fresh coffee for you?",
                    sentenceHi = "Kya main aapke liye ek cup taaza coffee bana doon?",
                    contextEn = "Polite Offer",
                    contextHi = "Madad ki Peshkash",
                    formType = "Question"
                ),
                ModalDailyExample(
                    sentenceEn = "Shall we take a short break now?",
                    sentenceHi = "Kya hum ab ek chhota break le lein?",
                    contextEn = "Group Suggestion",
                    contextHi = "Group Sujhav",
                    formType = "Question"
                ),
                ModalDailyExample(
                    sentenceEn = "Where shall we go for dinner this weekend?",
                    sentenceHi = "Is weekend hum dinner ke liye kahan chalein?",
                    contextEn = "Asking Preference",
                    contextHi = "Rai Poochna",
                    formType = "Question"
                )
            )
        ),

        // 8. SHOULD
        ModalItem(
            id = "should",
            number = "08",
            name = "Should",
            hindiTitle = "chahiye (salah / kartavy / uchit vyavhar)",
            tag = "Advice & Recommendation & Duty",
            pronunciation = "/ʃʊd/",
            definitionEn = "'Should' is used to give friendly advice, make recommendations, express moral duty, and state logical expectations.",
            definitionHi = "'Should' ka seedha matlab 'chahiye' hota hai. Iska prayog kisi ko acchi salah (advice) dene, sahi sujhav (recommendation) dene aur naitik kartavya batane ke liye hota hai.",
            mainUsesEn = listOf(
                "Giving Advice: Telling someone what is good or best for them.",
                "Asking for Advice: Asking what you ought to do.",
                "Moral Duty & Good Habits: Things everyone ought to follow.",
                "Logical Expectation: Expecting something to happen based on plans (He should be here soon)."
            ),
            mainUsesHi = listOf(
                "Salah Dena (Giving Advice): Aapko aisa karna chahiye (You should sleep early).",
                "Salah Maangna (Asking Advice): Mujhe ab kya karna chahiye? (What should I do?).",
                "Kartavya aur Acchi Aadatein: Humein bado ka aadar karna chahiye.",
                "Swabhavik Ummeed (Expectation): Use ab tak yahan hona chahiye."
            ),
            structures = ModalStructureForms(
                affirmativeFormula = "Subject + should + V1 (Base Verb) + Object",
                affirmativeExampleEn = "You should practice speaking English every day.",
                affirmativeExampleHi = "Aapko har roz English bolne ka abhyas karna chahiye.",
                negativeFormula = "Subject + should not / shouldn't + V1 + Object",
                negativeExampleEn = "You should not skip your breakfast.",
                negativeExampleHi = "Aapko apna naashta nahi chhodna chahiye.",
                questionFormula = "Should + Subject + V1 + Object?",
                questionExampleEn = "Should I apply for this new job opportunity?",
                questionExampleHi = "Kya mujhe is naye job avasar ke liye apply karna chahiye?"
            ),
            dailyExamples = listOf(
                ModalDailyExample(
                    sentenceEn = "You look exhausted; you should take some rest.",
                    sentenceHi = "Aap thake hue lag rahe hain; aapko thoda aaram karna chahiye.",
                    contextEn = "Caring Advice",
                    contextHi = "Salah",
                    formType = "Affirmative"
                ),
                ModalDailyExample(
                    sentenceEn = "We should drink at least two litres of water daily.",
                    sentenceHi = "Humein rozana kam se kam 2 litre paani peena chahiye.",
                    contextEn = "Health Recommendation",
                    contextHi = "Swasthya Sujhav",
                    formType = "Affirmative"
                ),
                ModalDailyExample(
                    sentenceEn = "You shouldn't use your phone while charging.",
                    sentenceHi = "Charging ke dauran aapko phone ka prayog nahi karna chahiye.",
                    contextEn = "Safety Warning",
                    contextHi = "Suraksha Salah",
                    formType = "Negative"
                ),
                ModalDailyExample(
                    sentenceEn = "Should we book the train tickets in advance?",
                    sentenceHi = "Kya humein train tickets pehle se book kar lene chahiye?",
                    contextEn = "Seeking Advice",
                    contextHi = "Sujhav Maangna",
                    formType = "Question"
                )
            )
        ),

        // 9. MUST
        ModalItem(
            id = "must",
            number = "09",
            name = "Must",
            hindiTitle = "zaroor chahiye / anivary (kada niyam / 100% pakka anuman)",
            tag = "Strong Obligation & Certainty",
            pronunciation = "/mʌst/",
            definitionEn = "'Must' expresses strong necessity, personal conviction, 100% logical certainty, and strict prohibition ('must not').",
            definitionHi = "'Must' ka prayog behad zaroori kaam (strong necessity), niji pakke irade (strong obligation), 100% pakke anumaan (certainty) aur sakht manahi ('must not') ke liye hota hai.",
            mainUsesEn = listOf(
                "Strong Necessity / Urgent Need: Something you personally feel is 100% necessary.",
                "Strict Prohibition (Must not): Complete ban or dangerous action.",
                "Logical Deduction / High Certainty: Reaching a firm conclusion based on clear evidence.",
                "Strong Recommendation: Insisting someone try something wonderful."
            ),
            mainUsesHi = listOf(
                "Pakki Zaroorat (Strong Obligation): Yeh kaam zaroor karna hi hoga (I must study).",
                "Sakht Manahi (Strict Prohibition): Must not - aisa bilkul nahi karna hai (You must not smoke here).",
                "Pakka Anumaan (Logical Deduction): 100% pakka nishkarsh (He worked all day; he must be tired).",
                "Bhari Sifarish (Strong Recommendation): Yeh mithai zaroor try karo (You must try this!)."
            ),
            structures = ModalStructureForms(
                affirmativeFormula = "Subject + must + V1 (Base Verb) + Object",
                affirmativeExampleEn = "You must follow all traffic safety rules.",
                affirmativeExampleHi = "Aapko traffic suraksha ke sabhi niyamon ka paalan zaroor karna chahiye.",
                negativeFormula = "Subject + must not / mustn't + V1 + Object",
                negativeExampleEn = "You must not share your bank password with anyone.",
                negativeExampleHi = "Aapko apna bank password kisi ke sath share bilkul nahi karna chahiye.",
                questionFormula = "Must + Subject + V1 + Object?",
                questionExampleEn = "Must I submit the assignment before 5 PM today?",
                questionExampleHi = "Kya mera aaj shaam 5 baje se pehle assignment jama karna zaroori hai?"
            ),
            dailyExamples = listOf(
                ModalDailyExample(
                    sentenceEn = "I must wake up early tomorrow because my flight is at 7 AM.",
                    sentenceHi = "Mujhe kal subah jaldi uthna hi hoga kyunki meri flight subah 7 baje hai.",
                    contextEn = "Urgent Necessity",
                    contextHi = "Pakki Zaroorat",
                    formType = "Affirmative"
                ),
                ModalDailyExample(
                    sentenceEn = "He has been driving for ten hours; he must be exhausted.",
                    sentenceHi = "Woh das ghante se gaadi chala raha hai; woh pakka thak chuka hoga.",
                    contextEn = "Logical Certainty",
                    contextHi = "Pakka Anumaan",
                    formType = "Affirmative"
                ),
                ModalDailyExample(
                    sentenceEn = "You must not touch high voltage electric wires.",
                    sentenceHi = "Aapko high voltage bijli ke taaron ko bilkul nahi chhoona chahiye.",
                    contextEn = "Prohibition / Danger",
                    contextHi = "Sakht Manahi",
                    formType = "Negative"
                ),
                ModalDailyExample(
                    sentenceEn = "You must try this delicious homemade sweet!",
                    sentenceHi = "Aapko yeh swadisht ghar ki bani mithai zaroor chakhni chahiye!",
                    contextEn = "Enthusiastic Recommendation",
                    contextHi = "Dil Se Sifarish",
                    formType = "Affirmative"
                )
            )
        ),

        // 10. HAVE TO
        ModalItem(
            id = "have_to",
            number = "10",
            name = "Have to",
            hindiTitle = "karna padta hai / karna hai (bahree niyam / majbooree)",
            tag = "External Obligation & Necessity",
            pronunciation = "/hæv tuː/",
            definitionEn = "'Have to' expresses external obligations, rules, laws, and duties imposed by others or circumstances rather than personal choice.",
            definitionHi = "'Have to' ka prayog bahari niyamon (external rules), kanoon ya sthitiyon ke karan padne wali zaroorat ke liye hota hai. Iska matlab hai 'karna padta hai' ya 'karna hai'.",
            mainUsesEn = listOf(
                "External Rules & Laws: Requirements set by company, school, or government.",
                "Daily Situational Necessity: Tasks that must be done due to circumstances.",
                "Lack of Obligation (Don't have to): When something is not required / optional.",
                "Past & Future Flexibility: Used easily in past ('had to') and future ('will have to')."
            ),
            mainUsesHi = listOf(
                "Bahari Niyam (External Rule): Company ya school dwara tay niyam (We have to wear ID cards).",
                "Halaat ki Majboori (Necessity): Jo kaam karna hi padta hai.",
                "Zaroorat Na Hona (Don't have to): Jab koi kaam anivarya na ho (You don't have to pay).",
                "Past/Future mein Prayog: 'Had to' (karna pada) aur 'Will have to' (karna padega)."
            ),
            structures = ModalStructureForms(
                affirmativeFormula = "Subject + have to / has to + V1 + Object",
                affirmativeExampleEn = "I have to reach the office by 9:30 AM every morning.",
                affirmativeExampleHi = "Mujhe roz subah 9:30 baje tak office pahunchna padta hai.",
                negativeFormula = "Subject + do/does not have to + V1 + Object",
                negativeExampleEn = "You do not have to come to the office on Sundays.",
                negativeExampleHi = "Aapko ravivaar ko office aane ki zaroorat nahi hai.",
                questionFormula = "Do / Does + Subject + have to + V1 + Object?",
                questionExampleEn = "Do you have to travel a lot for your work?",
                questionExampleHi = "Kya aapko apne kaam ke liye kaafi yatra karni padti hai?"
            ),
            dailyExamples = listOf(
                ModalDailyExample(
                    sentenceEn = "She has to complete her homework before dinner.",
                    sentenceHi = "Use dinner se pehle apna homework poora karna hai.",
                    contextEn = "Requirement / Duty",
                    contextHi = "Anivarya Kaam",
                    formType = "Affirmative"
                ),
                ModalDailyExample(
                    sentenceEn = "We don't have to rush; the train is delayed by one hour.",
                    sentenceHi = "Humein jaldbazi karne ki zaroorat nahi hai; train ek ghanta late hai.",
                    contextEn = "No Obligation / Relaxation",
                    contextHi = "Chhoot / Zaroorat Nahi",
                    formType = "Negative"
                ),
                ModalDailyExample(
                    sentenceEn = "Do I have to bring the original documents tomorrow?",
                    sentenceHi = "Kya mujhe kal mool dastaawez lana anivarya hai?",
                    contextEn = "Checking Rule",
                    contextHi = "Niyam Poochna",
                    formType = "Question"
                ),
                ModalDailyExample(
                    sentenceEn = "Yesterday, I had to work late to meet the project deadline.",
                    sentenceHi = "Kal project deadline ke karan mujhe der tak kaam karna pada.",
                    contextEn = "Past Necessity (Had to)",
                    contextHi = "Peechli Majboori",
                    formType = "Affirmative"
                )
            )
        ),

        // 11. OUGHT TO
        ModalItem(
            id = "ought_to",
            number = "11",
            name = "Ought to",
            hindiTitle = "chahiye (naitik kartavy / samajik zimmedaree)",
            tag = "Moral Duty & Social Responsibility",
            pronunciation = "/ɔːt tuː/",
            definitionEn = "'Ought to' expresses moral duty, ethical principles, social responsibility, and what is the right or noble thing to do.",
            definitionHi = "'Ought to' ka prayog naitik farz (moral duty), samajik jimmedari (social duty) aur sahi aacharan batane ke liye hota hai. Iska matlab hai 'naitik roop se karna chahiye'.",
            mainUsesEn = listOf(
                "Moral Duty & Ethics: Doing what is morally right and just.",
                "Social Responsibility: Keeping surroundings clean, respecting laws and fellow citizens.",
                "Strong Advice on Principles: Advising someone to apologize or do the right thing.",
                "High Probability: Expecting something naturally based on logic or conditions."
            ),
            mainUsesHi = listOf(
                "Naitik Farz (Moral Duty): Bado ki izzat aur mata-pita ki seva karna (We ought to respect elders).",
                "Samajik Jimmedari (Social Duty): Desh aur samaj ke prati jimmedari nibhana.",
                "Sahi Aacharan ki Salah: Apni galti par maafi mangna (You ought to apologize).",
                "Swabhavik Sambhavna: Sab theek hone par aam ummeed."
            ),
            structures = ModalStructureForms(
                affirmativeFormula = "Subject + ought to + V1 (Base Verb) + Object",
                affirmativeExampleEn = "We ought to help our neighbors in times of need.",
                affirmativeExampleHi = "Humein zaroorat ke samay apne padosiyon ki madad karni chahiye.",
                negativeFormula = "Subject + ought not to + V1 + Object",
                negativeExampleEn = "You ought not to speak disrespectfully to anyone.",
                negativeExampleHi = "Aapko kisi se bhi anadar se baat nahi karni chahiye.",
                questionFormula = "Ought + Subject + to + V1 + Object?",
                questionExampleEn = "Ought we to inform the authorities about this issue?",
                questionExampleHi = "Kya humein is samasya ke baare mein adhikariyon ko suchit karna chahiye?"
            ),
            dailyExamples = listOf(
                ModalDailyExample(
                    sentenceEn = "We ought to keep our public parks and streets clean.",
                    sentenceHi = "Humein apne public parks aur sadkon ko saaf rakhna chahiye.",
                    contextEn = "Civic Duty",
                    contextHi = "Nagrik Kartavya",
                    formType = "Affirmative"
                ),
                ModalDailyExample(
                    sentenceEn = "You made an honest mistake; you ought to apologize sincerely.",
                    sentenceHi = "Aapse anjaane mein galti hui; aapko dil se maafi maangni chahiye.",
                    contextEn = "Ethical Advice",
                    contextHi = "Naitik Salah",
                    formType = "Affirmative"
                ),
                ModalDailyExample(
                    sentenceEn = "Drivers ought not to use mobile phones while driving.",
                    sentenceHi = "Gaadi chalate samay drivers ko mobile phone ka prayog nahi karna chahiye.",
                    contextEn = "Safety & Civic Rule",
                    contextHi = "Suraksha Niyam",
                    formType = "Negative"
                ),
                ModalDailyExample(
                    sentenceEn = "The weather ought to clear up by this afternoon.",
                    sentenceHi = "Dopahar tak mausam saaf ho jana chahiye.",
                    contextEn = "Natural Probability",
                    contextHi = "Swabhavik Ummeed",
                    formType = "Affirmative"
                )
            )
        )
    )
}
