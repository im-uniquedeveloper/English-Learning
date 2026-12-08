package com.example.englishapp.data

// ══════════════════════════════════════════════════════════════════════════
// DATA MODELS FOR CONJUNCTIONS PART A & B
// ══════════════════════════════════════════════════════════════════════════

data class ConjunctionItem(
    val id: String,
    val word: String,
    val roleEn: String,
    val roleHi: String,
    val meaningEn: String,
    val meaningHi: String,
    val formula: String,
    val example1En: String,
    val example1Hi: String,
    val example2En: String,
    val example2Hi: String,
    val spokenTipEn: String,
    val spokenTipHi: String,
    val category: ConjunctionCategory
)

enum class ConjunctionCategory {
    BASIC,
    USEFUL,
    SPOKEN_CONNECTOR
}

data class ConjunctionComparison(
    val id: String,
    val pairTitle: String,
    val pairTitleHi: String,
    val item1Name: String,
    val item1RoleEn: String,
    val item1RoleHi: String,
    val item1ExampleEn: String,
    val item1ExampleHi: String,
    val item2Name: String,
    val item2RoleEn: String,
    val item2RoleHi: String,
    val item2ExampleEn: String,
    val item2ExampleHi: String,
    val keyDifferenceEn: String,
    val keyDifferenceHi: String,
    val goldenRuleEn: String,
    val goldenRuleHi: String
)

data class ConjunctionSituationItem(
    val id: String,
    val situationNameEn: String,
    val situationNameHi: String,
    val contextDescriptionEn: String,
    val contextDescriptionHi: String,
    val tag: String,
    val examples: List<SituationExample>,
    val dialogue: SituationDialogue
)

data class SituationExample(
    val sentenceEn: String,
    val sentenceHi: String,
    val conjunctionUsed: String,
    val roleNoteEn: String,
    val roleNoteHi: String
)

data class SituationDialogue(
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
// CONJUNCTIONS DATA OBJECT
// ══════════════════════════════════════════════════════════════════════════

object ConjunctionsData {

    // ── 1. BASIC CONJUNCTIONS (and, but, or, because, so) ───────────────────
    val basicConjunctions = listOf(
        ConjunctionItem(
            id = "conj_and",
            word = "and",
            roleEn = "Addition (jodne ke liye)",
            roleHi = "do sman vicharon, vastuon ya vakyon ko jodne ke liye",
            meaningEn = "Connects two related ideas, items, or actions.",
            meaningHi = "'aur' / 'tatha' — do cheezon ya baton ko saath mein btane ke liye.",
            formula = "Idea 1 + and + Idea 2",
            example1En = "I bought some fresh apples and oranges.",
            example1Hi = "mainne Kuch taze seb aur santre khreede.",
            example2En = "She finished her dinner and went for a brisk walk.",
            example2Hi = "Usne raat ka khana khaya aur tahalne chlee gayi.",
            spokenTipEn = "In fast natural speech, 'and' is often shortened to a quick 'n' sound (e.g. 'rock 'n' roll', 'apples 'n' bananas').",
            spokenTipHi = "bolte samay 'and' ko aksar halka aur tez bola jaata hai (jaise 'bread 'n' butter').",
            category = ConjunctionCategory.BASIC
        ),
        ConjunctionItem(
            id = "conj_but",
            word = "but",
            roleEn = "Contrast (virodh ya ultee baat)",
            roleHi = "do vipreet ya apratyashit baton ko jodne ke liye",
            meaningEn = "Introduces a contrasting or surprising statement.",
            meaningHi = "'lekin' / 'parantu' — jab doosri baat pehli baat se alag ya vipreet ho.",
            formula = "Statement + but + Opposite / Surprising statement",
            example1En = "He studied hard, but he still found the exam tricky.",
            example1Hi = "Usne kadee mehanat ki, lekin phir bhi preeksha kathin lgee.",
            example2En = "I really wanted to attend the party, but I was exhausted.",
            example2Hi = "Main party mein jaana chahta tha, lekin Main bohot thka huaa tha.",
            spokenTipEn = "Use 'but' right in the middle to link two independent clauses with a slight pause before it.",
            spokenTipHi = "bolte samay 'but' se pehle ek chhota sa poj (pause) len jisse sunne vale ko vipreet baat ka ahsas ho.",
            category = ConjunctionCategory.BASIC
        ),
        ConjunctionItem(
            id = "conj_or",
            word = "or",
            roleEn = "Choice & Alternative (vikalp chunne ke liye)",
            roleHi = "do ya adhik vikalpon mein se ek chunne ke liye",
            meaningEn = "Presents alternatives, choices, or possibilities.",
            meaningHi = "'ya' / 'athwa' — jab Kisi ek vikalp ko chunna ho.",
            formula = "Option 1 + or + Option 2",
            example1En = "Would you like hot tea or cold coffee?",
            example1Hi = "kya Aap garm chai pasand krenge ya kold coffee?",
            example2En = "We can go to the cinema tonight, or we can just order pizza at home.",
            example2Hi = "Hum aaj raat cinema jaa sakte hain, ya ghar par pijja manga sakte hain.",
            spokenTipEn = "In question choices, raise your voice pitch slightly on Option 1 and drop it on Option 2 ('Tea ↗ or coffee ↘?').",
            spokenTipHi = "vikalp poochhte samay pehle shabd par aavaz halkee uthtee hai aur doosre par girtee hai ('chai ↗ ya coffee ↘?').",
            category = ConjunctionCategory.BASIC
        ),
        ConjunctionItem(
            id = "conj_because",
            word = "because",
            roleEn = "Reason (kaaran btane ke liye)",
            roleHi = "Kisi kaam ya ghatna ki vajah (Reason) btane ke liye",
            meaningEn = "Explains the cause or reason behind an action or situation.",
            meaningHi = "'kyunki' — Kisi baat ki vajah ya vajah ka jawab dene ke liye.",
            formula = "Result / Action + because + Reason (kaaran)",
            example1En = "I took an umbrella because it was pouring outside.",
            example1Hi = "mainne chhata liya kyunki bahar tez baarish ho rahi thi.",
            example2En = "She was smiling brightly because she passed her driving test.",
            example2Hi = "Woh khilkhilakar muskura rahi thi kyunki Usne draiving test paas kar liya tha.",
            spokenTipEn = "In informal spoken English, 'because' is frequently contracted to 'cuz' / 'cos'. Remember: 'because' introduces the REASON.",
            spokenTipHi = "bolchal mein 'because' ko aksar 'cuz' bhi bol diya jaata hai. dhyan rahe: 'because' ke baad hamesha kaaran aata hai.",
            category = ConjunctionCategory.BASIC
        ),
        ConjunctionItem(
            id = "conj_so",
            word = "so",
            roleEn = "Result (prinam ya nteeja)",
            roleHi = "Kisi kaaran ka kya asar ya prinam huaa Yeh btane ke liye",
            meaningEn = "Shows the result, consequence, or outcome of a previous fact.",
            meaningHi = "'isliye' / 'toh' — pehle huee baat ka kya prinam huaa.",
            formula = "Reason (kaaran) + so + Result (prinam)",
            example1En = "It was pouring outside, so I took an umbrella.",
            example1Hi = "bahar tez baarish ho rahi thi, isliye mainne chhata le liya.",
            example2En = "The flight was delayed by two hours, so we had lunch at the airport.",
            example2Hi = "udan do ghante let thi, isliye hamne airport par lunch kar liya.",
            spokenTipEn = "'So' is the direct mirror of 'because'. (Because gives reason second, So gives result second).",
            spokenTipHi = "'So' ka pryog 'isliye' ke roop mein hota hai. pehle kaaran aata hai, phir 'so', phir nteeja.",
            category = ConjunctionCategory.BASIC
        )
    )

    // ── 2. MORE USEFUL CONJUNCTIONS (although, if, when, while, before, after) ──
    val usefulConjunctions = listOf(
        ConjunctionItem(
            id = "conj_although",
            word = "although / though",
            roleEn = "Concession & Surprise (halanki / ke bavjood)",
            roleHi = "Kisi rukavat ya vipreet pristhiti ke bavjood kaam hone par",
            meaningEn = "Shows an unexpected contrast or concession (even though something was true).",
            meaningHi = "'halanki' / 'yadyapi' — rukavat ya mushkil ke bavjood kaam poora hona.",
            formula = "Although + Fact +, + Unexpected Result",
            example1En = "Although it was freezing outside, he went for his morning jog.",
            example1Hi = "halanki bahar kadake ki thand thi, phir bhi Woh subah ki daud par gaya.",
            example2En = "I enjoyed the movie, though it was slightly too long.",
            example2Hi = "Mujhe movie achhi lgee, halanki Yeh thodi zyada lanbee thi.",
            spokenTipEn = "'Though' is much more common in conversational spoken English, often placed at the very end of a sentence (e.g. 'It's nice, I like it though.').",
            spokenTipHi = "bolchal mein 'though' ko aksar vaky ke ant mein bhi lgaya jaata hai (jaise: 'The food was spicy. It was delicious though!').",
            category = ConjunctionCategory.USEFUL
        ),
        ConjunctionItem(
            id = "conj_if",
            word = "if",
            roleEn = "Condition (shart - agar / yadi)",
            roleHi = "jab Koi kaam Kisi shart ke poora hone par hi sanbhav ho",
            meaningEn = "Sets a condition that must be met for something else to happen.",
            meaningHi = "'agar' / 'yadi' — jab ek kriya doosri shart par nirbhar kre.",
            formula = "If + Condition (Present tense) +, + Result (will / can + Verb)",
            example1En = "If you leave right now, you will catch the 8:00 AM train.",
            example1Hi = "agar Aap abhi niklenge, toh subah 8:00 bje ki train pakad lenge.",
            example2En = "Let me know if you need any assistance with this file.",
            example2Hi = "agar Aapko is fail mein Koi madad chahiye toh Mujhe btaiega.",
            spokenTipEn = "Common Error: Do NOT use 'will' in the 'if' clause! Say 'If it rains...' NOT 'If it will rain...'.",
            spokenTipHi = "zaroori niyam: 'If' vale hisse mein 'will' nahi lgaya jaata (If you come..., n ki If you will come).",
            category = ConjunctionCategory.USEFUL
        ),
        ConjunctionItem(
            id = "conj_when",
            word = "when",
            roleEn = "Specific Time Point (jab - nishchit samay par)",
            roleHi = "jab Kisi nishchit samay ya ghatna ke ghtit hone ki baat ho",
            meaningEn = "Refers to a specific time or moment an event happens.",
            meaningHi = "'jab' — Kisi tay samay ya ghatna ke ghatte samay.",
            formula = "When + Event 1 +, + Event 2",
            example1En = "Please call me when you reach home safely.",
            example1Hi = "jab Aap surakshit ghar phunch jaen toh Mujhe phone keejiega.",
            example2En = "When the alarm rang at 6:00 AM, everyone woke up immediately.",
            example2Hi = "jab subah 6:00 bje alarm bja, toh Sab turant uth gaye.",
            spokenTipEn = "Unlike 'if' (which is uncertain), 'when' implies you are certain the event will definitely happen.",
            spokenTipHi = "'When' ka upyog tab karte hain jab Aap aashvast hain ki Yeh ghatna zaroor hogi ('jab Main phunchoonga').",
            category = ConjunctionCategory.USEFUL
        ),
        ConjunctionItem(
            id = "conj_while",
            word = "while",
            roleEn = "Simultaneous Action (usee dauran / jab do kaam ek saath hon)",
            roleHi = "jab ek hi samay par do kaam saath-saath chal rahe hon",
            meaningEn = "Indicates that two continuous actions are occurring at the same time.",
            meaningHi = "'ke dauran' / 'jab tak' — do kaam ek hi samay mein jaree hona.",
            formula = "Continuous Action 1 + while + Continuous Action 2",
            example1En = "He was listening to a podcast while cooking dinner.",
            example1Hi = "Woh raat ka khana bnate samay ek podkast sun raha tha.",
            example2En = "While we were waiting in the queue, it started to drizzle.",
            example2Hi = "jab Hum ktar mein intazar kar rahe the, tbhee boondabandee shuroo ho gayi.",
            spokenTipEn = "'While' is usually followed by continuous (-ing) verbs (e.g. while walking, while eating).",
            spokenTipHi = "'While' ke saath aksar continuous tense (-ing) ka istemal hota hai (jaise: while driving, while studying).",
            category = ConjunctionCategory.USEFUL
        ),
        ConjunctionItem(
            id = "conj_before",
            word = "before",
            roleEn = "Earlier in Time (se pehle)",
            roleHi = "Kisi kaam ya samay se pehle hone valee kriya darshane ke liye",
            meaningEn = "Shows that an action occurs prior to another event or time.",
            meaningHi = "'se pehle' — Koi kaam doosre kaam se pehle ghtit hona.",
            formula = "Action 1 + before + Action 2 / Time",
            example1En = "Always wash your hands thoroughly before eating food.",
            example1Hi = "khana khane se pehle hamesha Apne hath achhi tarah dhoen.",
            example2En = "She double-checked her presentation slides before the meeting started.",
            example2Hi = "meeting shuroo hone se pehle Usne Apni prejenteshan slaids dobara jancheen.",
            spokenTipEn = "When followed directly by a verb, use the '-ing' form: 'before leaving', 'before sleeping'.",
            spokenTipHi = "agar 'before' ke turant baad Koi kriya aae toh Usmein '-ing' lagta hai (jaise 'before leaving').",
            category = ConjunctionCategory.USEFUL
        ),
        ConjunctionItem(
            id = "conj_after",
            word = "after",
            roleEn = "Later in Time (ke baad)",
            roleHi = "Kisi kaam ya samay ke smapt hone ke baad hone valee kriya",
            meaningEn = "Shows that an action happens following another event or time.",
            meaningHi = "'ke baad' — ek ghatna pooree hone ke uprant doosri ghatna hona.",
            formula = "Action 2 + after + Action 1 / Time",
            example1En = "We went for coffee after the long movie ended.",
            example1Hi = "lanbee movie khatm hone ke baad Hum coffee peene gaye.",
            example2En = "After finishing his homework, Rohan played video games with his brother.",
            example2Hi = "Apna homavark khatm karne ke baad, rohan ne Apne bhai ke saath veediyo gem khela.",
            spokenTipEn = "Like 'before', 'after' also takes the '-ing' form when followed directly by a verb: 'after reaching', 'after graduating'.",
            spokenTipHi = "'After' ke turant baad kriya aane par '-ing' ka pryog hota hai (jaise 'after eating', 'after coming back').",
            category = ConjunctionCategory.USEFUL
        )
    )

    // ── 3. SPOKEN CONNECTORS (actually, also, however, then, first, finally, anyway, by the way)
    val spokenConnectors = listOf(
        ConjunctionItem(
            id = "conn_actually",
            word = "actually",
            roleEn = "Truth / Gentle Correction (vastav mein / asal mein)",
            roleHi = "sachchaee btane ya Kisi galataphahmee ko vinamrta se sudharne ke liye",
            meaningEn = "Used in spoken conversation to state a surprising fact or politely correct someone.",
            meaningHi = "'asal mein' / 'vastav mein' — sach btane ya pyar se sudhar karne ke liye.",
            formula = "Actually + [Surprising fact / Polished correction]",
            example1En = "Actually, the meeting is scheduled for 4:00 PM, not 3:00 PM.",
            example1Hi = "asal mein, meeting 3:00 bje nahi, balki shaam 4:00 bje rkhee gayi hai.",
            example2En = "I thought I lost my glasses, but actually they were on my head!",
            example2Hi = "Mujhe lga Mera chashma kho gaya, lekin asal mein Woh Mere sir par hi tha!",
            spokenTipEn = "Start with 'Actually...' when you want to soften a correction without sounding rude.",
            spokenTipHi = "Kisi ki baat ko vinamrta se sudharne ke liye 'Actually...' se shuruaat karein.",
            category = ConjunctionCategory.SPOKEN_CONNECTOR
        ),
        ConjunctionItem(
            id = "conn_also",
            word = "also",
            roleEn = "Adding Information (bhi / Iske alawa)",
            roleHi = "pehle se maujood jankaree mein Koi aur baat jodne ke liye",
            meaningEn = "Adds an extra related point or item to what was already said.",
            meaningHi = "'bhi' / 'Iske alawa' — ek aur atirikt baat shamil karna.",
            formula = "Statement 1. Also, + Statement 2",
            example1En = "He speaks fluent English. He also knows basic French.",
            example1Hi = "Woh dharaprvah English bolta hai. Woh besik French bhi jaanta hai.",
            example2En = "Please buy some milk. Also, grab a loaf of brown bread if available.",
            example2Hi = "kripya thoda doodh le aana. Iske alawa, agar mile toh braun bred bhi le lena.",
            spokenTipEn = "In spoken English, 'Also,' is great for opening a new sentence to add an afterthought.",
            spokenTipHi = "batcheet mein Koi nayi atirikt baat yad aane par vaky ki shuruaat 'Also,' se karein.",
            category = ConjunctionCategory.SPOKEN_CONNECTOR
        ),
        ConjunctionItem(
            id = "conn_however",
            word = "however",
            roleEn = "Polished Spoken Contrast (halanki / phir bhi)",
            roleHi = "batcheet ya aupcharik sanvad mein ek susanskrit mod ya vipreet baat rakhne ke liye",
            meaningEn = "Introduces a contrasting point in a polite, balanced, and professional tone.",
            meaningHi = "'halanki' / 'tathapi' — grimamay dhang se vipreet vichar prakat karna.",
            formula = "Sentence 1. However, + Sentence 2",
            example1En = "We loved the location. However, the rent was slightly beyond our budget.",
            example1Hi = "Humein lokeshan bohot pasand aaee. halanki, kiraya Hamare bajat se thoda bahar tha.",
            example2En = "The team worked overtime; however, they couldn't meet the tight deadline.",
            example2Hi = "teem ne atirikt samay tak kaam kiya; phir bhi Ve kathin dedlain pooree nahi kar sake.",
            spokenTipEn = "Always follow 'However' with a brief spoken pause (or comma in writing). It sounds more mature and professional than repeating 'but' constantly.",
            spokenTipHi = "bar-bar 'but' bolne ke bajay 'however' ka pryog Aapki English ko profeshanal aur maichyor bnata hai.",
            category = ConjunctionCategory.SPOKEN_CONNECTOR
        ),
        ConjunctionItem(
            id = "conn_then",
            word = "then",
            roleEn = "Sequence of Events (phir / Uske baad)",
            roleHi = "ek ke baad ek hone vale kadmon ya ghatnaon ka kram btane ke liye",
            meaningEn = "Indicates what happened next in a sequence of time or logic.",
            meaningHi = "'phir' / 'Uske baad' — samay ya ghatnakram ka agla kadam.",
            formula = "Event 1, and then + Event 2",
            example1En = "We finished our shopping, and then we went to the rooftop cafe.",
            example1Hi = "hamne Apni khreedaree pooree ki, aur phir Hum roophtop kaife gaye.",
            example2En = "First click 'Save', then restart the computer.",
            example2Hi = "pehle 'Save' par klik karein, phir computer reestart karein.",
            spokenTipEn = "'And then...' is the single most common spoken bridge for storytelling and narrating daily routines.",
            spokenTipHi = "Apni dinacharya ya Koi kissa sunate samay 'and then...' sabse aasan aur svabhavik brij hai.",
            category = ConjunctionCategory.SPOKEN_CONNECTOR
        ),
        ConjunctionItem(
            id = "conn_first",
            word = "first",
            roleEn = "Starting Step (sabse pehle)",
            roleHi = "Kisi prakriya, yojna ya khanee ki pehli shuruaat darshane ke liye",
            meaningEn = "Introduces the initial action or priority item in an ordered sequence.",
            meaningHi = "'sabse pehle' — Kisi kary soochee ya prakriya ka pehla kadam.",
            formula = "First, + Step 1",
            example1En = "First, let's review the customer feedback before making changes.",
            example1Hi = "sabse pehle, badlav karne se pehle aaie grahkon ka feedbaik dekh len.",
            example2En = "First heat the olive oil, and then add chopped garlic.",
            example2Hi = "pehle jaitoon ka tel garm karein, aur phir kta huaa lahsun dalen.",
            spokenTipEn = "Pair 'First' with 'Then' and 'Finally' for clear step-by-step spoken explanations.",
            spokenTipHi = "Kisi ko Koi treeka samjhate samay 'First... Then... Finally...' ki trimoorti ka pryog karein.",
            category = ConjunctionCategory.SPOKEN_CONNECTOR
        ),
        ConjunctionItem(
            id = "conn_finally",
            word = "finally",
            roleEn = "Conclusion & Relief (aakhirkar / ant mein)",
            roleHi = "lanbe intazar ya kaee kadmon ke baad aakhiree prinam tak phunchne par",
            meaningEn = "Marks the final step or a long-awaited conclusion with a sense of completion.",
            meaningHi = "'aakhirkar' / 'antatah' — jab lanbe pryas ya intazar ke baad kaam poora ho.",
            formula = "Finally, + Ultimate Outcome",
            example1En = "After searching for two hours, we finally found a parking spot!",
            example1Hi = "do ghante tlashne ke baad, aakhirkar Humein parking ki jagah mil gayi!",
            example2En = "Finally, sign at the bottom of the form to submit your application.",
            example2Hi = "ant mein, Apna aavedan jma karne ke liye phorm ke neeche hastakshar karein.",
            spokenTipEn = "Saying 'Finally!' on its own expresses joyful relief when something delayed happens.",
            spokenTipHi = "akele 'Finally!' bolne se rahat aur khushee ka bhav vyakt hota hai (jaise 'Finally! You're here!').",
            category = ConjunctionCategory.SPOKEN_CONNECTOR
        ),
        ConjunctionItem(
            id = "conn_anyway",
            word = "anyway",
            roleEn = "Topic Reset & Moving On (khair / waise bhi)",
            roleHi = "batcheet ko bhatkav se vapas mukhy bindu par lane ya smapan ki oor le jaane ke liye",
            meaningEn = "Used to resume the main topic, change direction, or gracefully end a conversation.",
            meaningHi = "'khair' / 'waise bhi' — baat ko smetne ya mukhy vishay par lautne ke liye.",
            formula = "Anyway, + [Main point / Next topic]",
            example1En = "It was getting dark outside. Anyway, let's talk about our weekend trip.",
            example1Hi = "bahar andhera ho raha tha. khair, chlie Hamari veekend trip ke baare mein baat karte hain.",
            example2En = "Anyway, I must head out now, otherwise I'll be stuck in traffic.",
            example2Hi = "khair, Mujhe ab nikalna hoga, nahi toh Main traifik mein phans jaoonga.",
            spokenTipEn = "'Anyway' is the #1 spoken conversational transition word to steer a conversation back on track.",
            spokenTipHi = "batcheet mein vishay badalne ya vida lene ke liye 'Anyway,...' sabse lokapriy shabd hai.",
            category = ConjunctionCategory.SPOKEN_CONNECTOR
        ),
        ConjunctionItem(
            id = "conn_by_the_way",
            word = "by the way",
            roleEn = "Side Note & Topic Shift (waise / ek baat batao)",
            roleHi = "achanak Koi prasangik nayi jankaree yad aane ya halka vishay badalne par",
            meaningEn = "Introduces incidental information or a friendly new topic in casual speech.",
            meaningHi = "'waise' / 'ek baat aur' — batcheet ke beech mein Koi nayi baat jodne ke liye.",
            formula = "By the way, + [New topic / Quick question]",
            example1En = "By the way, did you receive the email I sent yesterday?",
            example1Hi = "waise, kya Aapko Woh email mila jo mainne kal bheja tha?",
            example2En = "The dinner was delicious! By the way, where did you buy that dessert?",
            example2Hi = "dinner bohot svadisht tha! waise, aapne Woh mithaee kahan se khreedee thi?",
            spokenTipEn = "Commonly abbreviated in text messages as 'BTW'. Perfect for asking casual questions.",
            spokenTipHi = "dostana aur anaupcharik batcheet mein sawal ya atirikt jankaree jodne ke liye 'By the way' bolen.",
            category = ConjunctionCategory.SPOKEN_CONNECTOR
        )
    )

    // ── 4. CRUCIAL COMPARISONS ──────────────────────────────────────────────
    val comparisons = listOf(
        ConjunctionComparison(
            id = "comp_because_vs_so",
            pairTitle = "Because vs. So",
            pairTitleHi = "Because (kaaran) bnam So (prinam)",
            item1Name = "Because",
            item1RoleEn = "Introduces the CAUSE / REASON (kaaran)",
            item1RoleHi = "Iske baad kaaran (Reason) aata hai",
            item1ExampleEn = "I took an umbrella because it was raining. (Rain = reason)",
            item1ExampleHi = "mainne chhata liya kyunki baarish ho rahi thi. (baarish = vajah)",
            item2Name = "So",
            item2RoleEn = "Introduces the RESULT / OUTCOME (prinam)",
            item2RoleHi = "Iske baad prinam ya nteeja (Result) aata hai",
            item2ExampleEn = "It was raining, so I took an umbrella. (Umbrella = result)",
            item2ExampleHi = "baarish ho rahi thi, isliye mainne chhata liya. (chhata = nteeja)",
            keyDifferenceEn = "Because looks backwards to explain WHY. So looks forwards to explain WHAT HAPPENED NEXT.",
            keyDifferenceHi = "Because 'kyon huaa' (vajah) btata hai. So 'aage kya nteeja nikla' (nteeja) btata hai.",
            goldenRuleEn = "Golden Rule: Never combine both in the same sentence! ❌ 'Because it was raining, so I stayed home.' ➔ ✅ 'Because it was raining, I stayed home.' OR 'It was raining, so I stayed home.'",
            goldenRuleHi = "svarn niyam: ek hi vaky mein Because aur So dono ek saath kabhi n lgaen!"
        ),
        ConjunctionComparison(
            id = "comp_but_vs_although",
            pairTitle = "But vs. Although / Though",
            pairTitleHi = "But (seedha virodh) bnam Although (halanki / ke bavjood)",
            item1Name = "But",
            item1RoleEn = "Coordinating conjunction: joins two equal independent clauses with direct contrast.",
            item1RoleHi = "do svatantr vakyon ke beech mein seedha 'lekin' jodne ke liye.",
            item1ExampleEn = "He was tired, but he finished the report.",
            item1ExampleHi = "Woh thka huaa tha, lekin Usne riport pooree ki.",
            item2Name = "Although / Though",
            item2RoleEn = "Subordinating conjunction: introduces a condition or obstacle that didn't stop the outcome.",
            item2RoleHi = "vaky ki shuruaat ya beech mein 'halanki' / 'ke bavjood' ka bhav dene ke liye.",
            item2ExampleEn = "Although he was tired, he finished the report.",
            item2ExampleHi = "halanki Woh thka huaa tha, phir bhi Usne riport pooree ki.",
            keyDifferenceEn = "'But' always sits in the middle between two sentences. 'Although' can comfortably start the sentence or sit in the middle.",
            keyDifferenceHi = "'But' hamesha dono vakyon ke beech mein aata hai. 'Although' vaky ki shuruaat mein bhi aa sakta hai.",
            goldenRuleEn = "Golden Rule: Never use 'although' and 'but' together! ❌ 'Although he was tired, but he worked.' ➔ ✅ 'Although he was tired, he worked.'",
            goldenRuleHi = "svarn niyam: 'Although' aur 'but' ko kabhi ek saath n joden! (ek hi kaphee hai)."
        ),
        ConjunctionComparison(
            id = "comp_if_vs_when",
            pairTitle = "If vs. When",
            pairTitleHi = "If (sanbhavna / shart) bnam When (nishchit samay)",
            item1Name = "If",
            item1RoleEn = "Uncertainty & Condition (Might happen or might not).",
            item1RoleHi = "anishchitta aur shart — ho bhi sakta hai aur nahi bhi (agar).",
            item1ExampleEn = "If it rains tomorrow, we will cancel the picnic. (Might not rain)",
            item1ExampleHi = "agar kal baarish huee, toh Hum piknik radd kar denge. (anishchit)",
            item2Name = "When",
            item2RoleEn = "Certainty & Specific Timing (Definite occurrence).",
            item2RoleHi = "nishchitta — jab Yeh ghatna pakke taur par ghtegee (jab).",
            item2ExampleEn = "When the sun sets, the temperature drops quickly. (100% certain)",
            item2ExampleHi = "jab Suraj dhalta hai, toh tapman tezee se girta hai. (nishchit)",
            keyDifferenceEn = "Use 'If' when you are not sure it will happen. Use 'When' when you know it's a matter of time.",
            keyDifferenceHi = "jab Koi baat anishchit ho toh 'If' lgaen. jab samay nishchit ho toh 'When' lgaen.",
            goldenRuleEn = "Speaking Tip: Say 'Call me when you reach' (assuming they will reach), not 'if you reach' (which implies they might get lost!).",
            goldenRuleHi = "bolchal ki tip: 'phunchne par phone karna' ke liye 'when you reach' bolen, 'if' nahi."
        ),
        ConjunctionComparison(
            id = "comp_before_vs_after",
            pairTitle = "Before vs. After",
            pairTitleHi = "Before (se pehle) bnam After (ke baad)",
            item1Name = "Before",
            item1RoleEn = "Action happened prior to another point.",
            item1RoleHi = "ek ghatna se pehle hone valee kriya.",
            item1ExampleEn = "Check your passport before heading to the airport.",
            item1ExampleHi = "airport ke liye nikalne se pehle Apna pasport janch len.",
            item2Name = "After",
            item2RoleEn = "Action happened following another point.",
            item2RoleHi = "ek ghatna pooree hone ke baad hone valee kriya.",
            item2ExampleEn = "We felt energized after drinking morning tea.",
            item2ExampleHi = "subah ki chai peene ke baad hamne oorjavan mahsoos kiya.",
            keyDifferenceEn = "Both establish clear time sequences. Watch the chronological order of the two events carefully.",
            keyDifferenceHi = "dono samay ka kram (Time Sequence) spasht karte hain. pehli ghatna aur doosri ghatna ke kram ka dhyan rakhein.",
            goldenRuleEn = "Grammar Rule: When followed directly by a verb without a subject, both take the '-ing' gerund form: 'before leaving', 'after reaching'.",
            goldenRuleHi = "vyakaran niyam: inke turant baad kriya aane par '-ing' ka pryog hota hai (jaise 'before leaving', 'after finishing')."
        )
    )

    // ══════════════════════════════════════════════════════════════════════════
    // PART B: REAL-LIFE SITUATIONS & NATURAL MINI DIALOGUES (6 Categories)
    // ══════════════════════════════════════════════════════════════════════════
    val situations = listOf(
        ConjunctionSituationItem(
            id = "sit_home",
            situationNameEn = "1. Home & Family",
            situationNameHi = "1. ghar aur parivaar (Home & Family)",
            contextDescriptionEn = "Morning routines, kitchen chores, family plans, and household conversations.",
            contextDescriptionHi = "subah ki dinacharya, rasoi ke kaam, parivarik yojnaen aur ghreloo batcheet.",
            tag = "Home Life",
            examples = listOf(
                SituationExample(
                    sentenceEn = "I wanted to make tea, but we ran out of fresh milk.",
                    sentenceHi = "Main chai bnana chahta tha, lekin Hamare paas taza doodh khatm ho gaya tha.",
                    conjunctionUsed = "but",
                    roleNoteEn = "Expresses contrast between intention and reality.",
                    roleNoteHi = "irade aur vastvikta ke beech antar prakat karta hai."
                ),
                SituationExample(
                    sentenceEn = "Please clean your room before the guests arrive.",
                    sentenceHi = "mehmanon ke aane se pehle kripya Apna kamra saaf kar len.",
                    conjunctionUsed = "before",
                    roleNoteEn = "Sets a time boundary for completing a chore.",
                    roleNoteHi = "kaam poora karne ke liye samay seema tay karta hai."
                ),
                SituationExample(
                    sentenceEn = "My mother was listening to devotional songs while preparing breakfast.",
                    sentenceHi = "Meri maa breakfast bnate samay bhajan sun rahi theen.",
                    conjunctionUsed = "while",
                    roleNoteEn = "Two actions happening simultaneously in the morning.",
                    roleNoteHi = "subah ke do kaam ek saath hone ko darshata hai."
                )
            ),
            dialogue = SituationDialogue(
                titleEn = "Planning Weekend Dinner",
                titleHi = "saptahant ke bhojan ki yojna",
                speakerA = "Mom",
                lineAEn = "Should we cook paneer curry tonight, or would you like to order food from outside?",
                lineAHi = "kya aaj raat Humein pneer ki sabzi bnanee chahiye, ya Aap bahar se khana mangana pasand krenge?",
                speakerB = "Son",
                lineBEn = "Actually, let's cook at home because everyone has been eating outside food all week.",
                lineBHi = "asal mein, chlie ghar par hi pkate hain kyunki sabne poore haphte bahar ka khana khaya hai.",
                speakerA2 = "Mom",
                lineA2En = "Great idea! First chop the onions, and then I will start the gravy.",
                lineA2Hi = "bohot badhiya vichar! pehle pyaz kat do, aur phir Main grevee bnana shuroo karti hoon.",
                takeawayEn = "Notice how 'or' presents the choice, 'actually' gives a polite preference, 'because' explains the health reason, and 'first/then' sequences the kitchen steps.",
                takeawayHi = "dhyan den ki kaise 'or' vikalp deta hai, 'actually' vinamr ray rakhta hai, 'because' vajah btata hai aur 'first/then' rasoi ke kadmon ka kram bandhta hai."
            )
        ),
        ConjunctionSituationItem(
            id = "sit_work",
            situationNameEn = "2. Work & Office",
            situationNameHi = "2. karyasthal aur karyalay (Work & Office)",
            contextDescriptionEn = "Meetings, project updates, client communications, deadlines, and polite negotiations.",
            contextDescriptionHi = "meetings, project apdet, klaint se batcheet, dedlain aur aupcharik charcha.",
            tag = "Workplace",
            examples = listOf(
                SituationExample(
                    sentenceEn = "We worked overtime, so we managed to deliver the project on time.",
                    sentenceHi = "hamne atirikt samay tak kaam kiya, isliye Hum samay par project dileevar karne mein saphal rahe.",
                    conjunctionUsed = "so",
                    roleNoteEn = "Links extra effort (cause) to successful delivery (result).",
                    roleNoteHi = "mehanat (kaaran) ko samay par dileevree (prinam) se jodta hai."
                ),
                SituationExample(
                    sentenceEn = "The presentation was compelling; however, the client asked for cost revisions.",
                    sentenceHi = "prejenteshan bohot prbhavshalee thi; halanki klaint ne lagat mein badlav ki mang ki.",
                    conjunctionUsed = "however",
                    roleNoteEn = "Professional connector introducing a balanced hurdle.",
                    roleNoteHi = "vyavsayik roop se badha ya sanshodhan ko vyakt karta hai."
                ),
                SituationExample(
                    sentenceEn = "If you approve the draft today, we can initiate the campaign tomorrow.",
                    sentenceHi = "agar Aap aaj drapht ko manzooree de dete hain, toh Hum kal abhiyan shuroo kar sakte hain.",
                    conjunctionUsed = "if",
                    roleNoteEn = "Conditional timeline for project launch.",
                    roleNoteHi = "project lonch ke liye shart aur samay rekha tay karta hai."
                )
            ),
            dialogue = SituationDialogue(
                titleEn = "Project Review with Team Lead",
                titleHi = "teem leed ke saath project ki smeeksha",
                speakerA = "Team Lead",
                lineAEn = "Is the quarterly analytics report ready, or are there pending numbers?",
                lineAHi = "kya timahee enalitiks riport taiyar hai, ya abhi Kuch aankade bakee hain?",
                speakerB = "Pooja",
                lineBEn = "Although the marketing figures are complete, we are waiting for final sales confirmation.",
                lineBHi = "halanki marketing ke aankade poore ho chuke hain, phir bhi Hum antim bikree pushti ka intazar kar rahe hain.",
                speakerA2 = "Team Lead",
                lineA2En = "Understood. Please email the draft to me as soon as you receive them, so I can review it before the board meeting.",
                lineA2Hi = "samajh gaya. jaise hi Aapko Ve milen, kripya Mujhe drapht email kar den taaki Main bord meeting se pehle Iski smeeksha kar skoon.",
                takeawayEn = "'Although' gracefully highlights partial completion, while 'so' and 'before' clarify the urgency and workflow sequence.",
                takeawayHi = "'Although' adhooree sthiti ko grima se btata hai, aur 'so' tatha 'before' kary ke mahatv aur kram ko spasht karte hain."
            )
        ),
        ConjunctionSituationItem(
            id = "sit_shopping",
            situationNameEn = "3. Shopping & Markets",
            situationNameHi = "3. khreedaree aur bazar (Shopping & Markets)",
            contextDescriptionEn = "Comparing products, asking about sizes, bargaining, payment modes, and store inquiries.",
            contextDescriptionHi = "utpadon ki tulna, saiz poochna, molbhav, bhugtan ke treeke aur dukaan par poochhtachh.",
            tag = "Shopping",
            examples = listOf(
                SituationExample(
                    sentenceEn = "I really liked the blue jacket, but they didn't have my size in stock.",
                    sentenceHi = "Mujhe Woh neelee jaiket bohot pasand aaee, lekin Unke paas Mera saiz stok mein nahi tha.",
                    conjunctionUsed = "but",
                    roleNoteEn = "Contrasts desire with stock availability.",
                    roleNoteHi = "pasand aur upalabdhta ke beech antar darshata hai."
                ),
                SituationExample(
                    sentenceEn = "Will you pay by cash or via UPI scanner?",
                    sentenceHi = "kya Aap nakad bhugtan krenge ya UPI skainar ke zrie?",
                    conjunctionUsed = "or",
                    roleNoteEn = "Standard payment method choice at checkout.",
                    roleNoteHi = "chekaaut par bhugtan vikalp prastut karta hai."
                ),
                SituationExample(
                    sentenceEn = "This brand is slightly expensive, but the fabric quality is exceptional.",
                    sentenceHi = "Yeh brand thoda mahanga hai, lekin kapde ki gunavatta asadharan hai.",
                    conjunctionUsed = "but",
                    roleNoteEn = "Balancing price objection with high quality.",
                    roleNoteHi = "keemat ki tulna uchch gunavatta se karta hai."
                )
            ),
            dialogue = SituationDialogue(
                titleEn = "Buying Running Shoes",
                titleHi = "daudne vale joote khreedna",
                speakerA = "Customer",
                lineAEn = "I want lightweight running shoes, but they must also offer solid arch support.",
                lineAHi = "Mujhe halke rning joote chahiye, lekin unmen achha aarch sport bhi hona chahiye.",
                speakerB = "Salesperson",
                lineBEn = "This model is perfect because it uses memory foam cushioning. Also, it has a 20% festival discount today.",
                lineBHi = "Yeh modal bilkul sahi hai kyunki Ismein memoree phom kushning hai. Iske alawa, aaj is par 20% ka phestiv diskaunt bhi hai.",
                speakerA2 = "Customer",
                lineA2En = "By the way, does it come in grey, or is black the only color available?",
                lineA2Hi = "waise, kya Yeh gre rang mein bhi aata hai, ya sirph kala rang hi upalabdh hai?",
                takeawayEn = "Notice the natural transitions: 'but' sets the requirement, 'because' gives product benefits, 'also' adds a bonus discount, and 'by the way' transitions to color inquiry.",
                takeawayHi = "svabhavik mod dekhen: 'but' shart rakhta hai, 'because' khoobee btata hai, 'also' diskaunt jodta hai aur 'by the way' rang ki poochhtachh par le jaata hai."
            )
        ),
        ConjunctionSituationItem(
            id = "sit_travel",
            situationNameEn = "4. Travel & Transit",
            situationNameHi = "4. yatra aur safar (Travel & Transit)",
            contextDescriptionEn = "Airport check-ins, metro commutes, navigation, weather delays, and hotel reservations.",
            contextDescriptionHi = "airport chek-in, metro safar, raasta khojna, mausam ke kaaran deree aur hotal buking.",
            tag = "Travel",
            examples = listOf(
                SituationExample(
                    sentenceEn = "Although there was heavy morning traffic, we reached the airport in time.",
                    sentenceHi = "halanki subah bharee traifik tha, phir bhi Hum samay par airport phunch gaye.",
                    conjunctionUsed = "although",
                    roleNoteEn = "Expresses relief despite transit hurdles.",
                    roleNoteHi = "traifik ki rukavat ke bavjood samay par phunchne ki rahat."
                ),
                SituationExample(
                    sentenceEn = "Please buckle your seatbelt before the aircraft takes off.",
                    sentenceHi = "kripya viman ke udan bharne se pehle Apni seetbelt bandh len.",
                    conjunctionUsed = "before",
                    roleNoteEn = "Essential safety instruction indicating precedence.",
                    roleNoteHi = "udan se poorv suraksha nirdesh ka kram btata hai."
                ),
                SituationExample(
                    sentenceEn = "We were exploring the old town while waiting for our hotel room to be ready.",
                    sentenceHi = "jab Hum Apne hotal ka kamra taiyar hone ka intazar kar rahe the, tab Hum purane shahar ko ghoom rahe the.",
                    conjunctionUsed = "while",
                    roleNoteEn = "Two activities happening concurrently during travel.",
                    roleNoteHi = "safar ke dauran do kaam ek saath jaree rehna."
                )
            ),
            dialogue = SituationDialogue(
                titleEn = "Catching the Express Train",
                titleHi = "eksapres train pakadna",
                speakerA = "Vikram",
                lineAEn = "Our train departs at 5:15 PM, so we must book a cab right away.",
                lineAHi = "Hamari train shaam 5:15 bje chhoottee hai, isliye Humein turant kaib buk karnee hogi.",
                speakerB = "Anand",
                lineBEn = "Actually, let's take the metro because roads near the central station are completely jammed.",
                lineBHi = "asal mein, chlie metro lete hain kyunki sentral station ke paas ki sadken pooree tarah jam hain.",
                speakerA2 = "Vikram",
                lineA2En = "Good call! First let's grab our luggage, and then we'll walk to the metro gate.",
                lineA2Hi = "sahi phaisla! pehle Apna saman lete hain, aur phir metro get ki taraf chalte hain.",
                takeawayEn = "Conjunctions like 'so' (action consequence), 'actually' (smart suggestion), 'because' (reason for avoiding road), and 'first/then' make travel decisions clear and natural.",
                takeawayHi = "'So' (prinam), 'actually' (behatar sujhav), 'because' (jam ka kaaran) aur 'first/then' yatra ke nirnyon ko spasht bnate hain."
            )
        ),
        ConjunctionSituationItem(
            id = "sit_friends",
            situationNameEn = "5. Friends & Social Hangouts",
            situationNameHi = "5. dost aur mulaqaten (Friends & Social Hangouts)",
            contextDescriptionEn = "Making weekend plans, catching up over coffee, sharing gossip, and deciding activities.",
            contextDescriptionHi = "veekend ki yojna bnana, coffee par milna, baatein sheyar karna aur plan tay karna.",
            tag = "Social",
            examples = listOf(
                SituationExample(
                    sentenceEn = "I was feeling bored, so I called my best friend for a chat.",
                    sentenceHi = "Main bor mahsoos kar raha tha, isliye mainne batcheet ke liye Apne sabse achhe dost ko phone kiya.",
                    conjunctionUsed = "so",
                    roleNoteEn = "Simple everyday cause-and-effect social habit.",
                    roleNoteHi = "dostee mein kaaran aur kriya ka sahaj sanbandh."
                ),
                SituationExample(
                    sentenceEn = "We can watch the cricket match at my place, or we can go to a sports cafe.",
                    sentenceHi = "Hum Mere ghar par kriket maich dekh sakte hain, ya Hum Kisi sports kaife jaa sakte hain.",
                    conjunctionUsed = "or",
                    roleNoteEn = "Casual hangout options with friends.",
                    roleNoteHi = "doston ke saath mauj-mastee ke vikalp prastut karta hai."
                ),
                SituationExample(
                    sentenceEn = "He didn't answer his phone because his battery died during the hike.",
                    sentenceHi = "Usne phone nahi uthaya kyunki haik ke dauran Uski baitree khatm ho gayi thi.",
                    conjunctionUsed = "because",
                    roleNoteEn = "Friendly explanation for an unanswered call.",
                    roleNoteHi = "kol n uthane ki vastvik vajah btata hai."
                )
            ),
            dialogue = SituationDialogue(
                titleEn = "Deciding Weekend Plans",
                titleHi = "veekend ka plan bnana",
                speakerA = "Kavita",
                lineAEn = "Hey! Are you free this Saturday, or do you have family commitments?",
                lineAHi = "are! kya Tum is shnivar phree ho, ya Tumhare parivarik kaam hain?",
                speakerB = "Meera",
                lineBEn = "I have a morning dental appointment, but I'm completely free after 2:00 PM.",
                lineBHi = "subah Mera dentist ka apointment hai, lekin dopahar 2:00 bje ke baad Main bilkul phree hoon.",
                speakerA2 = "Kavita",
                lineA2En = "Awesome! Anyway, let's meet at the new bakery, and then we can explore the art gallery.",
                lineA2Hi = "bohot badhiya! khair, chlie nayi bekree par milte hain, aur phir Hum aart gailree ghoom sakte hain.",
                takeawayEn = "Notice how 'or' asks availability, 'but' sets time limits, 'anyway' moves the plan forward, and 'and then' sequences the hangout.",
                takeawayHi = "dekhen kaise 'or' upalabdhta poochhta hai, 'but' samay ki seema btata hai, 'anyway' plan ko aage badhata hai aur 'and then' kram tay karta hai."
            )
        ),
        ConjunctionSituationItem(
            id = "sit_routine",
            situationNameEn = "6. Daily Routine & Habits",
            situationNameHi = "6. dainik dinacharya aur aadten (Daily Routine & Habits)",
            contextDescriptionEn = "Morning alarms, study sessions, workouts, commuting, evening relaxation, and bedtime habits.",
            contextDescriptionHi = "subah ka alarm, padhaee, kasarat, aavagaman, shaam ka aaram aur sone ki aadten.",
            tag = "Daily Routine",
            examples = listOf(
                SituationExample(
                    sentenceEn = "First I drink a glass of warm lemon water, then I do 20 minutes of yoga.",
                    sentenceHi = "pehle Main ek gilas gunguna neenboo paani peeta hoon, phir 20 minute yog karta hoon.",
                    conjunctionUsed = "first / then",
                    roleNoteEn = "Classic chronological sequence for healthy morning habits.",
                    roleNoteHi = "subah ki svasth aadton ka sahi samay kram."
                ),
                SituationExample(
                    sentenceEn = "I always read a book for 15 minutes before going to sleep.",
                    sentenceHi = "Main sone jaane se pehle hamesha 15 minute ek kitab padhta hoon.",
                    conjunctionUsed = "before",
                    roleNoteEn = "Bedtime habit establishing relaxing precedence.",
                    roleNoteHi = "raat ko sone se pehle ki aadat ka samay kram."
                ),
                SituationExample(
                    sentenceEn = "After finishing my workday, I go for a walk in the community park.",
                    sentenceHi = "kaam ka din khatm karne ke baad, Main sosaitee ke park mein tahalne jaata hoon.",
                    conjunctionUsed = "after",
                    roleNoteEn = "Transition from work to evening leisure.",
                    roleNoteHi = "kaam khatm hone ke baad shaam ke aaram ki shuruaat."
                )
            ),
            dialogue = SituationDialogue(
                titleEn = "Sharing Productivity Secrets",
                titleHi = "utpadakta ke rahasy sajha karna",
                speakerA = "Aman",
                lineAEn = "How do you manage to exercise consistently every single day?",
                lineAHi = "Tum rozana niymit roop se kasarat kaise kar lete ho?",
                speakerB = "Rohan",
                lineBEn = "If I wake up at 6:00 AM, I immediately put on my workout shoes before checking social media.",
                lineBHi = "agar Main subah 6:00 bje uthta hoon, toh soshal meediya dekhne se pehle turant Apne varkaaut shooz pahan leta hoon.",
                speakerA2 = "Aman",
                lineA2En = "That makes total sense! Finally, I understand why my morning routine kept failing.",
                lineA2Hi = "Yeh bilkul samajh mein aata hai! aakhirkar, Mujhe samajh aaya ki Meri subah ki dinacharya kyon asaphal ho rahi thi.",
                takeawayEn = "'If' sets the trigger, 'before' prevents distraction, and 'finally' expresses the breakthrough realization.",
                takeawayHi = "'If' shuruaat ki shart bandhta hai, 'before' bhatkav rokta hai aur 'finally' antatah samajh aane ka bhav dikhata hai."
            )
        )
    )
}
