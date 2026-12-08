package com.example.englishapp.data

/**
 * Central Sentence Bank Repository
 * Serves as the single unified, offline data source for all grammar practice and drills across the app.
 */
object SentenceBankRepository {

    /**
     * Central Sentence Store
     * Clean representative items across Foundation & Core topics with tags and multiple practice types.
     */
    val allSentences: List<SentenceBankItem> = listOf(
        // ==========================================
        // FOUNDATION: SENTENCE STRUCTURE (Topic 01)
        // ==========================================
        SentenceBankItem(
            id = "sent_struct_001",
            section = GrammarSection.FOUNDATION,
            topic = GrammarTopic.SENTENCE_STRUCTURE,
            sentence = "She drinks fresh milk every morning.",
            translation = BilingualTranslation(
                english = "She drinks fresh milk every morning.",
                hinglish = "Vah har subah taza doodh peeti hai.",
                odia = "ସେ ପ୍ରତିଦିନ ସକାଳେ ତାଜା କ୍ଷୀର ପିଏ।"
            ),
            level = DifficultyLevel.BEGINNER,
            tense = TenseCategory.PRESENT_SIMPLE,
            sentenceType = SentenceFormType.AFFIRMATIVE,
            practiceTypes = setOf(
                PracticeType.FILL_IN_THE_BLANKS,
                PracticeType.FILL_IN_THE_BLANK,
                PracticeType.MIXED_FINAL_TEST
            ),
            tags = setOf("foundation", "sentence_structure", "svo", "subject_verb_object", "daily_routine"),
            promptQuestion = BilingualTranslation(
                english = "Complete the sentence using the correct verb form for Subject 'She':",
                hinglish = "Subject 'She' ke sath sahi kriya chunein:",
                odia = "କର୍ତ୍ତା 'She' ପାଇଁ ସଠିକ କ୍ରିୟା ବାଛନ୍ତୁ:"
            ),
            blankedSentence = "She ___ fresh milk every morning.",
            options = listOf("drinks", "drink", "drinking", "drank"),
            correctIndex = 0,
            explanation = BilingualTranslation(
                english = "In Present Simple SVO, 3rd person singular (he/she/it) takes verb+s/es.",
                hinglish = "He/She/It ke sath kriya mein 's' ya 'es' lagta hai.",
                odia = "Present Simple ରେ He/She ସହିତ କ୍ରିୟାରେ s/es ଲାଗିଥାଏ।"
            ),
            ruleTip = BilingualTranslation(
                english = "Basic SVO rule: Subject + Verb(s/es) + Object.",
                hinglish = "Vakya niyam: Karta + Kriya + Karm.",
                odia = "ମୂଳ ଗଠନ: କର୍ତ୍ତା + କ୍ରିୟା + କର୍ମ।"
            )
        ),
        SentenceBankItem(
            id = "sent_struct_002",
            section = GrammarSection.FOUNDATION,
            topic = GrammarTopic.SENTENCE_STRUCTURE,
            sentence = "We do not waste our valuable time.",
            translation = BilingualTranslation(
                english = "We do not waste our valuable time.",
                hinglish = "Hum apna keemti samay barbad nahi karte hain.",
                odia = "ଆମେ ଆମର ମୂଲ୍ୟବାନ ସମୟ ନଷ୍ଟ କରୁନାହୁଁ।"
            ),
            level = DifficultyLevel.BEGINNER,
            tense = TenseCategory.PRESENT_SIMPLE,
            sentenceType = SentenceFormType.NEGATIVE,
            practiceTypes = setOf(
                PracticeType.TRANSLATION_AND_CONVERSION,
                PracticeType.TRANSLATION_PRACTICE,
                PracticeType.MIXED_FINAL_TEST
            ),
            tags = setOf("foundation", "sentence_structure", "negative_conversion", "syntax"),
            promptQuestion = BilingualTranslation(
                english = "Convert 'We waste our time' into a correct negative sentence:",
                hinglish = "'We waste our time' ko sahi negative vakya mein badlein:",
                odia = "'We waste our time' କୁ ସଠିକ ନାସ୍ତିସୂଚକ ବାକ୍ୟରେ ପରିଣତ କରନ୍ତୁ:"
            ),
            blankedSentence = "We ___ waste our valuable time.",
            options = listOf("do not", "does not", "is not", "are not"),
            correctIndex = 0,
            explanation = BilingualTranslation(
                english = "Use 'do not' + base verb with plural subjects (We/They/You/I).",
                hinglish = "We ke sath negative banane ke liye 'do not' ka prayog hota hai.",
                odia = "We ସହିତ ନାସ୍ତିସୂଚକ କରିବାକୁ 'do not' ବ୍ୟବହାର ହୁଏ।"
            )
        ),
        SentenceBankItem(
            id = "sent_struct_003",
            section = GrammarSection.FOUNDATION,
            topic = GrammarTopic.SENTENCE_STRUCTURE,
            sentence = "Where do you live in the city?",
            translation = BilingualTranslation(
                english = "Where do you live in the city?",
                hinglish = "Aap is shahar mein kahan rehte hain?",
                odia = "ଆପଣ ଏହି ସହରରେ କେଉଁଠାରେ ରୁହନ୍ତି?"
            ),
            level = DifficultyLevel.BEGINNER,
            tense = TenseCategory.PRESENT_SIMPLE,
            sentenceType = SentenceFormType.INTERROGATIVE,
            practiceTypes = setOf(
                PracticeType.QUESTION_AND_ANSWER,
                PracticeType.MIXED_FINAL_TEST
            ),
            tags = setOf("foundation", "sentence_structure", "wh_interrogative", "question_syntax"),
            promptQuestion = BilingualTranslation(
                english = "Which sentence has the correct Wh-Question word order?",
                hinglish = "Kaun sa prashna sahi kram (Wh + Helper + Sub + Verb) mein hai?",
                odia = "କେଉଁ ବାକ୍ୟରେ ପ୍ରଶ୍ନବାଚକ ଶବ୍ଦର ସଠିକ କ୍ରମ ଅଛି?"
            ),
            blankedSentence = "___ do you live in the city?",
            options = listOf("Where", "What", "Which", "Who"),
            correctIndex = 0,
            explanation = BilingualTranslation(
                english = "Asking for a place starts with 'Where' followed by helper + subject + verb.",
                hinglish = "Jagah poochne ke liye 'Where' lagta hai: Wh-word + Helper + Subject + Verb.",
                odia = "ସ୍ଥାନ ପଚାରିବା ପାଇଁ 'Where' ବ୍ୟବହାର ହୁଏ: Wh-ଶବ୍ଦ + ସହାୟକ କ୍ରିୟା + କର୍ତ୍ତା + ମୁଖ୍ୟ କ୍ରିୟା।"
            )
        ),
        SentenceBankItem(
            id = "sent_struct_004",
            section = GrammarSection.FOUNDATION,
            topic = GrammarTopic.SENTENCE_STRUCTURE,
            sentence = "He plays football in the evening.",
            translation = BilingualTranslation(
                english = "He plays football in the evening.",
                hinglish = "Vah shaam ko football khelta hai.",
                odia = "ସେ ସନ୍ଧ୍ୟାରେ ଫୁଟବଲ ଖେଳେ।"
            ),
            level = DifficultyLevel.BEGINNER,
            tense = TenseCategory.PRESENT_SIMPLE,
            sentenceType = SentenceFormType.AFFIRMATIVE,
            practiceTypes = setOf(
                PracticeType.SPOT_AND_FIX,
                PracticeType.ERROR_DETECTION,
                PracticeType.MIXED_FINAL_TEST
            ),
            tags = setOf("foundation", "sentence_structure", "spot_fix", "word_order_error"),
            promptQuestion = BilingualTranslation(
                english = "Spot & Fix: Identify the sentence with correct English word order (S-V-O-Time):",
                hinglish = "Galti Sudharein: S-V-O kram wala sahi vakya chunein:",
                odia = "ତ୍ରୁଟି ସଂଶୋଧନ: ସଠିକ ଶବ୍ଦ କ୍ରମ (S-V-O-Time) ଥିବା ବାକ୍ୟ ବାଛନ୍ତୁ:"
            ),
            options = listOf(
                "He plays football in the evening.",
                "He in the evening plays football.",
                "Football he plays in evening.",
                "Plays he football in evening."
            ),
            correctIndex = 0,
            explanation = BilingualTranslation(
                english = "Standard English syntax places time phrases at the end: Subject + Verb + Object + Time.",
                hinglish = "English mein samay (Time) aamtaur par vakya ke aakhir mein lagaya jata hai.",
                odia = "ଇଂରାଜୀ ବାକ୍ୟରେ ସମୟ ସାଧାରଣତଃ ଶେଷରେ ବସେ: କର୍ତ୍ତା + କ୍ରିୟା + କର୍ମ + ସମୟ।"
            )
        ),
        SentenceBankItem(
            id = "sent_struct_005",
            section = GrammarSection.FOUNDATION,
            topic = GrammarTopic.SENTENCE_STRUCTURE,
            sentence = "Speaker A: 'What are you doing?' Speaker B: 'I am preparing tea.'",
            translation = BilingualTranslation(
                english = "A: 'What are you doing?' B: 'I am preparing tea.'",
                hinglish = "A: 'Aap kya kar rahe hain?' B: 'Main chai bana raha hoon.'",
                odia = "A: 'ଆପଣ କ\'ଣ କରୁଛନ୍ତି?' B: 'ମୁଁ ଚାହା ତିଆରି କରୁଛି।'"
            ),
            level = DifficultyLevel.BEGINNER,
            tense = TenseCategory.PRESENT_CONTINUOUS,
            sentenceType = SentenceFormType.AFFIRMATIVE,
            practiceTypes = setOf(
                PracticeType.REAL_LIFE_DIALOGUES,
                PracticeType.MIXED_FINAL_TEST
            ),
            tags = setOf("foundation", "sentence_structure", "dialogue", "daily_conversation"),
            promptQuestion = BilingualTranslation(
                english = "Complete the dialogue response with proper Subject + Verb agreement:",
                hinglish = "Baatcheet ke uttar mein sahi Subject-Verb pura karein:",
                odia = "କଥୋପକଥନରେ ସଠିକ ଉତ୍ତର ପୂରଣ କରନ୍ତୁ:"
            ),
            blankedSentence = "Speaker A: 'What are you doing?'\nSpeaker B: 'I ___ preparing tea.'",
            options = listOf("am", "is", "are", "be"),
            correctIndex = 0,
            explanation = BilingualTranslation(
                english = "First person 'I' always pairs with 'am' in Present Continuous conversations.",
                hinglish = "Baatcheet mein 'I' ke sath hamesha 'am' lagta hai.",
                odia = "କଥୋପକଥନରେ 'I' ସହିତ ସର୍ବଦା 'am' ବ୍ୟବହାର ହୁଏ।"
            )
        ),
        SentenceBankItem(
            id = "sent_struct_006",
            section = GrammarSection.FOUNDATION,
            topic = GrammarTopic.SENTENCE_STRUCTURE,
            sentence = "Please close the door quietly.",
            translation = BilingualTranslation(
                english = "Please close the door quietly.",
                hinglish = "Kripya darwaza dheere se band karein.",
                odia = "ଦୟାକରି କବାଟଟି ଧୀରେ ବନ୍ଦ କରନ୍ତୁ।"
            ),
            level = DifficultyLevel.BEGINNER,
            sentenceType = SentenceFormType.IMPERATIVE,
            practiceTypes = setOf(
                PracticeType.FILL_IN_THE_BLANKS,
                PracticeType.TRANSLATION_AND_CONVERSION
            ),
            tags = setOf("foundation", "sentence_structure", "imperative", "polite_command"),
            promptQuestion = BilingualTranslation(
                english = "Select the base verb form for this polite request (Imperative):",
                hinglish = "Aadesh/Nivedan ke liye sahi base verb chunein:",
                odia = "ଅନୁରୋଧ ବାକ୍ୟ ପାଇଁ ସଠିକ କ୍ରିୟା ରୂପ ବାଛନ୍ତୁ:"
            ),
            blankedSentence = "Please ___ the door quietly.",
            options = listOf("close", "closing", "closed", "closes"),
            correctIndex = 0,
            explanation = BilingualTranslation(
                english = "Imperative sentences directly use the base form of the verb without inflections.",
                hinglish = "Imperative (Nivedan/Aadesh) mein verb ki base form (V1) lagti hai.",
                odia = "ଅନୁରୋଧ କିମ୍ବା ଆଦେଶସୂଚକ ବାକ୍ୟରେ କ୍ରିୟାର ମୂଳ ରୂପ ବ୍ୟବହାର ହୁଏ।"
            )
        ),
        SentenceBankItem(
            id = "sent_struct_007",
            section = GrammarSection.FOUNDATION,
            topic = GrammarTopic.SENTENCE_STRUCTURE,
            sentence = "How wonderful the weather is today!",
            translation = BilingualTranslation(
                english = "How wonderful the weather is today!",
                hinglish = "Aaj mausam kitna shaandar hai!",
                odia = "ଆଜି ପାଣିପାଗ କେତେ ସୁନ୍ଦର!"
            ),
            level = DifficultyLevel.BEGINNER,
            sentenceType = SentenceFormType.EXCLAMATORY,
            practiceTypes = setOf(
                PracticeType.TRANSLATION_AND_CONVERSION,
                PracticeType.MIXED_FINAL_TEST
            ),
            tags = setOf("foundation", "sentence_structure", "exclamatory", "emotion_structure"),
            promptQuestion = BilingualTranslation(
                english = "Choose the correct exclamatory word to show strong admiration:",
                hinglish = "Aashcharya ya prashansa darshane ke liye sahi shabd chunein:",
                odia = "ବିସ୍ମୟ ବା ପ୍ରଶଂସା ପ୍ରକାଶ ପାଇଁ ସଠିକ ଶବ୍ଦ ବାଛନ୍ତୁ:"
            ),
            blankedSentence = "___ wonderful the weather is today!",
            options = listOf("How", "What", "Which", "Why"),
            correctIndex = 0,
            explanation = BilingualTranslation(
                english = "Use 'How + Adjective' or 'What + a/an + Adjective + Noun' for exclamations.",
                hinglish = "'How + Adjective' se exclamatory vakya shuru hota hai.",
                odia = "'How + Adjective' ବିସ୍ମୟସୂଚକ ବାକ୍ୟ ଗଠନ ପାଇଁ ବ୍ୟବହାର ହୁଏ।"
            )
        ),

        // ==========================================
        // FOUNDATION: PARTS OF SPEECH (Topic 02)
        // ==========================================
        SentenceBankItem(
            id = "pos_001",
            section = GrammarSection.FOUNDATION,
            topic = GrammarTopic.PARTS_OF_SPEECH,
            sentence = "The clever fox jumped quickly over the fence.",
            translation = BilingualTranslation(
                english = "The clever fox jumped quickly over the fence.",
                hinglish = "Chalaak lomdi baadh ke upar se tezi se koodi.",
                odia = "ଚତୁର ଶିଆଳଟି ବାଡ଼ ଉପରେ ଦ୍ରୁତ ଗତିରେ ଡେଇଁଗଲା।"
            ),
            level = DifficultyLevel.BEGINNER,
            tense = TenseCategory.PAST_SIMPLE,
            sentenceType = SentenceFormType.AFFIRMATIVE,
            practiceTypes = setOf(
                PracticeType.FILL_IN_THE_BLANKS,
                PracticeType.MIXED_FINAL_TEST
            ),
            tags = setOf("foundation", "parts_of_speech", "adverb", "identification"),
            promptQuestion = BilingualTranslation(
                english = "What part of speech is the word 'quickly'?",
                hinglish = "'Quickly' shabd kaun sa Part of Speech hai?",
                odia = "'Quickly' ଶବ୍ଦଟି କେଉଁ ପଦ (Part of Speech) ଅଟେ?"
            ),
            options = listOf("Adverb", "Adjective", "Noun", "Preposition"),
            correctIndex = 0,
            explanation = BilingualTranslation(
                english = "'Quickly' modifies the action verb (jumped), so it is an Adverb of manner.",
                hinglish = "'Quickly' kriya (jumped) ki visheshata bata raha hai, isliye Adverb hai.",
                odia = "'Quickly' କ୍ରିୟା (jumped) ର ବିଶେଷତା ବର୍ଣ୍ଣନା କରୁଛି, ତେଣୁ ଏହା Adverb।"
            )
        ),
        SentenceBankItem(
            id = "pos_002",
            section = GrammarSection.FOUNDATION,
            topic = GrammarTopic.PARTS_OF_SPEECH,
            sentence = "Priya speaks English fluently with confidence.",
            translation = BilingualTranslation(
                english = "Priya speaks English fluently with confidence.",
                hinglish = "Priya aatmavishvas ke sath dharaprabah English bolti hai.",
                odia = "ପ୍ରିୟା ଆତ୍ମବିଶ୍ୱାସର ସହିତ ସ୍ପଷ୍ଟ ଇଂରାଜୀ କହେ।"
            ),
            level = DifficultyLevel.BEGINNER,
            tense = TenseCategory.PRESENT_SIMPLE,
            sentenceType = SentenceFormType.AFFIRMATIVE,
            practiceTypes = setOf(
                PracticeType.TRANSLATION_AND_CONVERSION,
                PracticeType.MIXED_FINAL_TEST
            ),
            tags = setOf("foundation", "parts_of_speech", "noun_adverb_conversion", "pos_drill"),
            promptQuestion = BilingualTranslation(
                english = "Fill the blank with the correct adverb form of 'fluent':",
                hinglish = "'Fluent' (adjective) ka sahi adverb roop chunein:",
                odia = "'Fluent' ର ସଠିକ କ୍ରିୟା ବିଶେଷଣ (Adverb) ରୂପ ବାଛନ୍ତୁ:"
            ),
            blankedSentence = "Priya speaks English ___ with confidence.",
            options = listOf("fluently", "fluent", "fluency", "fluentness"),
            correctIndex = 0,
            explanation = BilingualTranslation(
                english = "Most adjectives form adverbs by adding '-ly' (fluent -> fluently).",
                hinglish = "Adjective mein '-ly' lagakar aamtaur par adverb banta hai.",
                odia = "Adjective ରେ '-ly' ଯୋଗ କରି Adverb ଗଠନ କରାଯାଏ।"
            )
        ),
        SentenceBankItem(
            id = "pos_003",
            section = GrammarSection.FOUNDATION,
            topic = GrammarTopic.PARTS_OF_SPEECH,
            sentence = "Rahul forgot his bag, so we gave him another one.",
            translation = BilingualTranslation(
                english = "Rahul forgot his bag, so we gave him another one.",
                hinglish = "Rahul apna bag bhool gaya tha, isliye humne use doosra de diya.",
                odia = "ରାହୁଲ ନିଜ ବ୍ୟାଗ୍ ଭୁଲିଯାଇଥିଲା, ତେଣୁ ଆମେ ତାକୁ ଅନ୍ୟ ଏକ ବ୍ୟାଗ୍ ଦେଲୁ।"
            ),
            level = DifficultyLevel.BEGINNER,
            tense = TenseCategory.PAST_SIMPLE,
            sentenceType = SentenceFormType.AFFIRMATIVE,
            practiceTypes = setOf(
                PracticeType.QUESTION_AND_ANSWER,
                PracticeType.MIXED_FINAL_TEST
            ),
            tags = setOf("foundation", "parts_of_speech", "pronoun", "object_pronoun"),
            promptQuestion = BilingualTranslation(
                english = "Q&A: Which word in the sentence functions as an Object Pronoun?",
                hinglish = "Sawal: Is vakya mein Object Pronoun kaun sa shabd hai?",
                odia = "ପ୍ରଶ୍ନ: ଏହି ବାକ୍ୟରେ Object Pronoun କେଉଁ ଶବ୍ଦ ଅଟେ?"
            ),
            options = listOf("him", "Rahul", "bag", "another"),
            correctIndex = 0,
            explanation = BilingualTranslation(
                english = "'Him' replaces Rahul as the recipient object of the verb 'gave'.",
                hinglish = "'Him' Rahul ki jagah object ke roop mein istemal hua pronoun hai.",
                odia = "'Him' କର୍ମ (Object) ଭାବରେ ବ୍ୟବହୃତ ଏକ ସର୍ବନାମ (Pronoun) ଅଟେ।"
            )
        ),
        SentenceBankItem(
            id = "pos_004",
            section = GrammarSection.FOUNDATION,
            topic = GrammarTopic.PARTS_OF_SPEECH,
            sentence = "The cat slept peacefully under the wooden table.",
            translation = BilingualTranslation(
                english = "The cat slept peacefully under the wooden table.",
                hinglish = "Billi lakdi ki mez ke neeche shanti se so gayi.",
                odia = "ବିଲେଇଟି କାଠ ଟେବୁଲ ତଳେ ଶାନ୍ତିରେ ଶୋଇଥିଲା।"
            ),
            level = DifficultyLevel.BEGINNER,
            tense = TenseCategory.PAST_SIMPLE,
            sentenceType = SentenceFormType.AFFIRMATIVE,
            practiceTypes = setOf(
                PracticeType.SPOT_AND_FIX,
                PracticeType.MIXED_FINAL_TEST
            ),
            tags = setOf("foundation", "parts_of_speech", "preposition", "spot_fix"),
            promptQuestion = BilingualTranslation(
                english = "Spot & Fix: Choose the correct preposition showing location beneath an object:",
                hinglish = "Sahi Preposition chunein jo neeche ki sthiti bataye:",
                odia = "ତଳେ ଥିବା ସ୍ଥିତି ଦର୍ଶାଇବା ପାଇଁ ସଠିକ Preposition ବାଛନ୍ତୁ:"
            ),
            blankedSentence = "The cat slept peacefully ___ the wooden table.",
            options = listOf("under", "between", "among", "into"),
            correctIndex = 0,
            explanation = BilingualTranslation(
                english = "'Under' indicates directly below or covered by something.",
                hinglish = "Kisi cheez ke neeche hone ke liye 'under' lagta hai.",
                odia = "କୌଣସି ଜିନିଷ ତଳେ ଥିବା ବୁଝାଇବାକୁ 'under' ବସେ।"
            )
        ),
        SentenceBankItem(
            id = "pos_005",
            section = GrammarSection.FOUNDATION,
            topic = GrammarTopic.PARTS_OF_SPEECH,
            sentence = "Speaker A: 'Wow! That painting is amazing.' Speaker B: 'Yes, it really is!'",
            translation = BilingualTranslation(
                english = "A: 'Wow! That painting is amazing.' B: 'Yes, it really is!'",
                hinglish = "A: 'Arey wah! Yeh painting adbhut hai.' B: 'Haan, sach mein!'",
                odia = "A: 'ବାଃ! ସେହି ଚିତ୍ରକଳାଟି ଚମତ୍କାର।' B: 'ହଁ, ପ୍ରକୃତରେ!'"
            ),
            level = DifficultyLevel.BEGINNER,
            sentenceType = SentenceFormType.EXCLAMATORY,
            practiceTypes = setOf(
                PracticeType.REAL_LIFE_DIALOGUES,
                PracticeType.MIXED_FINAL_TEST
            ),
            tags = setOf("foundation", "parts_of_speech", "interjection", "dialogue"),
            promptQuestion = BilingualTranslation(
                english = "Identify the Interjection expressing sudden joy in this dialogue:",
                hinglish = "Is baatcheet mein achanak khushi jatane wala Interjection chunein:",
                odia = "ଏହି କଥୋପକଥନରେ ହଠାତ୍ ଖୁସି ପ୍ରକାଶ କରୁଥିବା Interjection ଚିହ୍ନଟ କରନ୍ତୁ:"
            ),
            options = listOf("Wow", "painting", "amazing", "really"),
            correctIndex = 0,
            explanation = BilingualTranslation(
                english = "'Wow' is an Interjection expressing sudden excitement or admiration.",
                hinglish = "'Wow' achanak bhavna jatane wala Interjection hai.",
                odia = "'Wow' ହେଉଛି ଭାବ ପ୍ରକାଶକ ଅବ୍ୟୟ (Interjection)।"
            )
        ),
        SentenceBankItem(
            id = "pos_006",
            section = GrammarSection.FOUNDATION,
            topic = GrammarTopic.PARTS_OF_SPEECH,
            sentence = "Honesty is always the best policy.",
            translation = BilingualTranslation(
                english = "Honesty is always the best policy.",
                hinglish = "Imaandari hamesha sabse acchi neeti hai.",
                odia = "ସାଧୁତା ସର୍ବଦା ସର୍ବୋତ୍ତମ ପନ୍ଥା।"
            ),
            level = DifficultyLevel.BEGINNER,
            sentenceType = SentenceFormType.AFFIRMATIVE,
            practiceTypes = setOf(
                PracticeType.QUESTION_AND_ANSWER,
                PracticeType.FILL_IN_THE_BLANKS
            ),
            tags = setOf("foundation", "parts_of_speech", "abstract_noun"),
            promptQuestion = BilingualTranslation(
                english = "What type of noun is 'Honesty'?",
                hinglish = "'Honesty' kaun sa Noun hai?",
                odia = "'Honesty' କେଉଁ ପ୍ରକାରର ବିଶେଷ୍ୟ (Noun) ଅଟେ?"
            ),
            options = listOf("Abstract Noun", "Proper Noun", "Collective Noun", "Material Noun"),
            correctIndex = 0,
            explanation = BilingualTranslation(
                english = "'Honesty' is an Abstract Noun representing an intangible quality.",
                hinglish = "'Honesty' ek gun ya vichar hai, isliye Abstract Noun (Bhavvachak) hai.",
                odia = "'Honesty' ଗୁଣ ବା ଭାବ ବୁଝାଉଥିବାରୁ ଏହା Abstract Noun (ଗୁଣବାଚକ ବିଶେଷ୍ୟ)।"
            )
        ),
        SentenceBankItem(
            id = "pos_007",
            section = GrammarSection.FOUNDATION,
            topic = GrammarTopic.PARTS_OF_SPEECH,
            sentence = "He worked hard but he failed the exam.",
            translation = BilingualTranslation(
                english = "He worked hard but he failed the exam.",
                hinglish = "Usne kadi mehnat ki lekin vah exam mein fail ho gaya.",
                odia = "ସେ କଠିନ ପରିଶ୍ରମ କରିଥିଲା କିନ୍ତୁ ପରୀକ୍ଷାରେ ଫେଲ୍ ହୋଇଗଲା।"
            ),
            level = DifficultyLevel.BEGINNER,
            tense = TenseCategory.PAST_SIMPLE,
            sentenceType = SentenceFormType.AFFIRMATIVE,
            practiceTypes = setOf(
                PracticeType.TRANSLATION_AND_CONVERSION,
                PracticeType.MIXED_FINAL_TEST
            ),
            tags = setOf("foundation", "parts_of_speech", "conjunction", "coordinating"),
            promptQuestion = BilingualTranslation(
                english = "Fill in the conjunction showing contrasting outcomes:",
                hinglish = "Virodhabhas darshane ke liye sahi Conjunction chunein:",
                odia = "ବିପରୀତ ଫଳାଫଳ ଦର୍ଶାଇବାକୁ ସଠିକ ସଂଯୋଜକ (Conjunction) ବାଛନ୍ତୁ:"
            ),
            blankedSentence = "He worked hard ___ he failed the exam.",
            options = listOf("but", "and", "so", "or"),
            correctIndex = 0,
            explanation = BilingualTranslation(
                english = "'But' is a coordinating conjunction connecting contrasting statements.",
                hinglish = "'But' do virodhi parinam ko jodne wala conjunction hai.",
                odia = "'But' ବିରୋଧାଭାସ ଥିବା ବାକ୍ୟକୁ ଯୋଡ଼ିଥାଏ।"
            )
        ),

        // ==========================================
        // FOUNDATION: BE VERB (Topic 03)
        // ==========================================
        SentenceBankItem(
            id = "be_verb_001",
            section = GrammarSection.FOUNDATION,
            topic = GrammarTopic.BE_VERB,
            sentence = "Rohan is very tired today.",
            translation = BilingualTranslation(
                english = "Rohan is very tired today.",
                hinglish = "Rohan aaj bahut thaka hua hai.",
                odia = "ରୋହନ ଆଜି ବହୁତ କ୍ଳାନ୍ତ ଅଛି।"
            ),
            level = DifficultyLevel.BEGINNER,
            tense = TenseCategory.PRESENT_SIMPLE,
            sentenceType = SentenceFormType.AFFIRMATIVE,
            practiceTypes = setOf(
                PracticeType.FILL_IN_THE_BLANKS,
                PracticeType.FILL_IN_THE_BLANK,
                PracticeType.MIXED_FINAL_TEST
            ),
            tags = setOf("foundation", "be_verb", "is_am_are", "singular_subject", "state_of_being"),
            promptQuestion = BilingualTranslation(
                english = "Fill in the blank with the correct present Be-verb for a singular noun:",
                hinglish = "Rohan (singular) ke sath sahi present Be-verb chunein:",
                odia = "ରୋହନ (ଏକବଚନ) ପାଇଁ ଉପଯୁକ୍ତ Be-verb ବାଛନ୍ତୁ:"
            ),
            blankedSentence = "Rohan ___ very tired today.",
            options = listOf("is", "are", "am", "were"),
            correctIndex = 0,
            explanation = BilingualTranslation(
                english = "Use 'is' for 3rd person singular subjects in present tense.",
                hinglish = "Ek-vachan vyakti (Singular) ke sath 'is' lagta hai.",
                odia = "ଏକବଚନ କର୍ତ୍ତା ସହିତ ବର୍ତ୍ତମାନ କାଳରେ 'is' ବ୍ୟବହାର ହୁଏ।"
            )
        ),
        SentenceBankItem(
            id = "be_verb_002",
            section = GrammarSection.FOUNDATION,
            topic = GrammarTopic.BE_VERB,
            sentence = "They were not at home yesterday evening.",
            translation = BilingualTranslation(
                english = "They were not at home yesterday evening.",
                hinglish = "Ve kal shaam ko ghar par nahi the.",
                odia = "ସେମାନେ ଗତକାଲି ସନ୍ଧ୍ୟାରେ ଘରେ ନ ଥିଲେ।"
            ),
            level = DifficultyLevel.BEGINNER,
            tense = TenseCategory.PAST_SIMPLE,
            sentenceType = SentenceFormType.NEGATIVE,
            practiceTypes = setOf(
                PracticeType.TRANSLATION_AND_CONVERSION,
                PracticeType.TRANSLATION_PRACTICE,
                PracticeType.MIXED_FINAL_TEST
            ),
            tags = setOf("foundation", "be_verb", "was_were", "past_state", "negative"),
            promptQuestion = BilingualTranslation(
                english = "Convert to past negative: Choose the correct past be-verb for 'They':",
                hinglish = "'They' ke sath past negative be-verb chunein:",
                odia = "'They' ପାଇଁ ଅତୀତ କାଳର ନାସ୍ତିସୂଚକ be-verb ବାଛନ୍ତୁ:"
            ),
            blankedSentence = "They ___ not at home yesterday evening.",
            options = listOf("were", "was", "are", "been"),
            correctIndex = 0,
            explanation = BilingualTranslation(
                english = "Plural subjects in past state use 'were'.",
                hinglish = "Past tense mein plural (They/We) ke sath 'were' lagta hai.",
                odia = "ଅତୀତ କାଳରେ ବହୁବଚନ ସହିତ 'were' ବ୍ୟବହାର ହୁଏ।"
            )
        ),
        SentenceBankItem(
            id = "be_verb_003",
            section = GrammarSection.FOUNDATION,
            topic = GrammarTopic.BE_VERB,
            sentence = "Are you interested in learning foreign languages?",
            translation = BilingualTranslation(
                english = "Are you interested in learning foreign languages?",
                hinglish = "Kya aap videshi bhashayein seekhne mein ruchi rakhte hain?",
                odia = "ଆପଣ ବିଦେଶୀ ଭାଷା ଶିଖିବାରେ ଆଗ୍ରହୀ କି?"
            ),
            level = DifficultyLevel.BEGINNER,
            tense = TenseCategory.PRESENT_SIMPLE,
            sentenceType = SentenceFormType.INTERROGATIVE,
            practiceTypes = setOf(
                PracticeType.QUESTION_AND_ANSWER,
                PracticeType.MIXED_FINAL_TEST
            ),
            tags = setOf("foundation", "be_verb", "question_formation", "be_questions"),
            promptQuestion = BilingualTranslation(
                english = "Q&A: Form a Yes/No question for the subject 'You':",
                hinglish = "Subject 'You' ke sath prashna banane ke liye sahi Be-verb chunein:",
                odia = "'You' ସହିତ ପ୍ରଶ୍ନ ଗଠନ ପାଇଁ ସଠିକ Be-verb ବାଛନ୍ତୁ:"
            ),
            blankedSentence = "___ you interested in learning foreign languages?",
            options = listOf("Are", "Is", "Am", "Do"),
            correctIndex = 0,
            explanation = BilingualTranslation(
                english = "Question with 'You' for state of being starts with 'Are you...?'",
                hinglish = "'You' ke sath prashna 'Are you...?' se shuru hota hai.",
                odia = "'You' ସହିତ ପ୍ରଶ୍ନ 'Are you...?' ରୁ ଆରମ୍ଭ ହୁଏ।"
            )
        ),
        SentenceBankItem(
            id = "be_verb_004",
            section = GrammarSection.FOUNDATION,
            topic = GrammarTopic.BE_VERB,
            sentence = "My parents were very proud of my achievements.",
            translation = BilingualTranslation(
                english = "My parents were very proud of my achievements.",
                hinglish = "Mere mata-pita ko meri uplabdhiyon par bahut garv tha.",
                odia = "ମୋ ବାପାମାଆ ମୋ ସଫଳତାରେ ବହୁତ ଗର୍ବିତ ଥିଲେ।"
            ),
            level = DifficultyLevel.BEGINNER,
            tense = TenseCategory.PAST_SIMPLE,
            sentenceType = SentenceFormType.AFFIRMATIVE,
            practiceTypes = setOf(
                PracticeType.SPOT_AND_FIX,
                PracticeType.MIXED_FINAL_TEST
            ),
            tags = setOf("foundation", "be_verb", "spot_fix", "plural_subject_past"),
            promptQuestion = BilingualTranslation(
                english = "Spot & Fix: 'My parents was proud...' -> Find the correct sentence:",
                hinglish = "Galti Sudharo: 'My parents was...' ko sahi karein:",
                odia = "ତ୍ରୁଟି ସଂଶୋଧନ: 'My parents was...' କୁ ସଠିକ କରନ୍ତୁ:"
            ),
            options = listOf(
                "My parents were very proud of my achievements.",
                "My parents was very proud of my achievements.",
                "My parents is very proud yesterday.",
                "My parents am very proud."
            ),
            correctIndex = 0,
            explanation = BilingualTranslation(
                english = "'Parents' is a plural noun, so it requires 'were' in past tense, not 'was'.",
                hinglish = "'Parents' plural hai, isliye past mein 'were' aayega, 'was' nahi.",
                odia = "'Parents' ବହୁବଚନ ହୋଇଥିବାରୁ ଅତୀତରେ 'were' ବସିବ।"
            )
        ),
        SentenceBankItem(
            id = "be_verb_005",
            section = GrammarSection.FOUNDATION,
            topic = GrammarTopic.BE_VERB,
            sentence = "Speaker A: 'How are you feeling today?' Speaker B: 'I am much better now.'",
            translation = BilingualTranslation(
                english = "A: 'How are you feeling today?' B: 'I am much better now.'",
                hinglish = "A: 'Aaj aap kaisa mehsoos kar rahe hain?' B: 'Main ab kafi behtar hoon.'",
                odia = "A: 'ଆଜି ଆପଣ କିପରି ଅନୁଭବ କରୁଛନ୍ତି?' B: 'ମୁଁ ଏବେ ବହୁତ ଭଲ ଅଛି।'"
            ),
            level = DifficultyLevel.BEGINNER,
            tense = TenseCategory.PRESENT_SIMPLE,
            sentenceType = SentenceFormType.AFFIRMATIVE,
            practiceTypes = setOf(
                PracticeType.REAL_LIFE_DIALOGUES,
                PracticeType.MIXED_FINAL_TEST
            ),
            tags = setOf("foundation", "be_verb", "dialogue", "greeting_drill"),
            promptQuestion = BilingualTranslation(
                english = "Complete the dialogue reply with the proper Be-verb:",
                hinglish = "Baatcheet ke uttar mein sahi Be-verb bharein:",
                odia = "କଥୋପକଥନରେ ଉପଯୁକ୍ତ Be-verb ପୂରଣ କରନ୍ତୁ:"
            ),
            blankedSentence = "Speaker A: 'How are you feeling today?'\nSpeaker B: 'I ___ much better now.'",
            options = listOf("am", "is", "are", "was"),
            correctIndex = 0,
            explanation = BilingualTranslation(
                english = "Present reply for subject 'I' is always 'I am...'",
                hinglish = "'I' ke sath vartaman mein 'am' lagta hai.",
                odia = "'I' ସହିତ ବର୍ତ୍ତମାନରେ 'am' ବ୍ୟବହାର ହୁଏ।"
            )
        ),
        SentenceBankItem(
            id = "be_verb_006",
            section = GrammarSection.FOUNDATION,
            topic = GrammarTopic.BE_VERB,
            sentence = "The library will be open tomorrow morning.",
            translation = BilingualTranslation(
                english = "The library will be open tomorrow morning.",
                hinglish = "Library kal subah khuli hogi.",
                odia = "ଲାଇବ୍ରେରୀ ଆସନ୍ତାକାଲି ସକାଳେ ଖୋଲା ରହିବ।"
            ),
            level = DifficultyLevel.BEGINNER,
            tense = TenseCategory.FUTURE_SIMPLE,
            sentenceType = SentenceFormType.AFFIRMATIVE,
            practiceTypes = setOf(
                PracticeType.FILL_IN_THE_BLANKS,
                PracticeType.TRANSLATION_AND_CONVERSION
            ),
            tags = setOf("foundation", "be_verb", "future_be", "will_be"),
            promptQuestion = BilingualTranslation(
                english = "Select the future Be-verb form:",
                hinglish = "Bhavishya (Future) ke liye Be-verb chunein:",
                odia = "ଭବିଷ୍ୟତ ସ୍ଥିତି ପାଇଁ Be-verb ବାଛନ୍ତୁ:"
            ),
            blankedSentence = "The library ___ open tomorrow morning.",
            options = listOf("will be", "is", "was", "has been"),
            correctIndex = 0,
            explanation = BilingualTranslation(
                english = "Future state of being uses 'will be' + adjective/state.",
                hinglish = "Bhavishyat mein sthiti darshane ke liye 'will be' lagta hai.",
                odia = "ଭବିଷ୍ୟତରେ କୌଣସି ସ୍ଥିତି ବୁଝାଇବାକୁ 'will be' ବ୍ୟବହାର ହୁଏ।"
            )
        ),
        SentenceBankItem(
            id = "be_verb_007",
            section = GrammarSection.FOUNDATION,
            topic = GrammarTopic.BE_VERB,
            sentence = "It is not difficult to speak English with practice.",
            translation = BilingualTranslation(
                english = "It is not difficult to speak English with practice.",
                hinglish = "Abhyas ke sath English bolna mushkil nahi hai.",
                odia = "ଅଭ୍ୟାସ ସହିତ ଇଂରାଜୀ କହିବା କଷ୍ଟକର ନୁହେଁ।"
            ),
            level = DifficultyLevel.BEGINNER,
            tense = TenseCategory.PRESENT_SIMPLE,
            sentenceType = SentenceFormType.NEGATIVE,
            practiceTypes = setOf(
                PracticeType.QUESTION_AND_ANSWER,
                PracticeType.MIXED_FINAL_TEST
            ),
            tags = setOf("foundation", "be_verb", "negative_state", "it_is_not"),
            promptQuestion = BilingualTranslation(
                english = "Choose the negative present be-verb form for 'It':",
                hinglish = "'It' ke sath negative present Be-verb chunein:",
                odia = "'It' ପାଇଁ ବର୍ତ୍ତମାନର ନାସ୍ତିସୂଚକ Be-verb ବାଛନ୍ତୁ:"
            ),
            blankedSentence = "It ___ difficult to speak English with practice.",
            options = listOf("is not", "are not", "am not", "were not"),
            correctIndex = 0,
            explanation = BilingualTranslation(
                english = "Singular pronoun 'It' uses 'is not' (isn't) in present tense.",
                hinglish = "'It' ke sath 'is not' (isn't) aata hai.",
                odia = "'It' ସହିତ ବର୍ତ୍ତମାନ କାଳରେ 'is not' ଲାଗେ।"
            )
        ),

        // ==========================================
        // FOUNDATION: HAVE VERB (Topic 04)
        // ==========================================
        SentenceBankItem(
            id = "have_verb_001",
            section = GrammarSection.FOUNDATION,
            topic = GrammarTopic.HAVE_VERB,
            sentence = "We have two extra tickets for the match.",
            translation = BilingualTranslation(
                english = "We have two extra tickets for the match.",
                hinglish = "Hamare paas match ke do extra ticket hain.",
                odia = "ଆମ ପାଖରେ ମ୍ୟାଚ୍ ପାଇଁ ଦୁଇଟି ଅତିରିକ୍ତ ଟିକେଟ୍ ଅଛି।"
            ),
            level = DifficultyLevel.BEGINNER,
            tense = TenseCategory.PRESENT_SIMPLE,
            sentenceType = SentenceFormType.AFFIRMATIVE,
            practiceTypes = setOf(
                PracticeType.FILL_IN_THE_BLANKS,
                PracticeType.FILL_IN_THE_BLANK,
                PracticeType.MIXED_FINAL_TEST
            ),
            tags = setOf("foundation", "have_verb", "possession", "has_have"),
            promptQuestion = BilingualTranslation(
                english = "Choose the correct possession verb for subject 'We':",
                hinglish = "'We' ke sath possession batane ke liye kriya chunein:",
                odia = "'We' ସହିତ ଅଧିକାର ଦର୍ଶାଇବା ପାଇଁ କ୍ରିୟା ବାଛନ୍ତୁ:"
            ),
            blankedSentence = "We ___ two extra tickets for the match.",
            options = listOf("have", "has", "having", "had got"),
            correctIndex = 0,
            explanation = BilingualTranslation(
                english = "Use 'have' for I/You/We/They to indicate possession in present tense.",
                hinglish = "I/We/You/They ke sath 'have' lagta hai.",
                odia = "I/We/You/They ସହିତ 'have' ବ୍ୟବହାର ହୁଏ।"
            )
        ),
        SentenceBankItem(
            id = "have_verb_002",
            section = GrammarSection.FOUNDATION,
            topic = GrammarTopic.HAVE_VERB,
            sentence = "He does not have enough cash right now.",
            translation = BilingualTranslation(
                english = "He does not have enough cash right now.",
                hinglish = "Uske paas abhi paryapt cash nahi hai.",
                odia = "ତାଙ୍କ ପାଖରେ ଏବେ ଯଥେଷ୍ଟ ଟଙ୍କା ନାହିଁ।"
            ),
            level = DifficultyLevel.BEGINNER,
            tense = TenseCategory.PRESENT_SIMPLE,
            sentenceType = SentenceFormType.NEGATIVE,
            practiceTypes = setOf(
                PracticeType.TRANSLATION_AND_CONVERSION,
                PracticeType.MIXED_FINAL_TEST
            ),
            tags = setOf("foundation", "have_verb", "negative_possession", "does_not_have"),
            promptQuestion = BilingualTranslation(
                english = "Choose the correct negative possession structure for 'He':",
                hinglish = "'He' ke sath negative possession ka sahi roop chunein:",
                odia = "'He' ପାଇଁ ସଠିକ ନାସ୍ତିସୂଚକ ଅଧିକାର ବାକ୍ୟ ବାଛନ୍ତୁ:"
            ),
            blankedSentence = "He ___ enough cash right now.",
            options = listOf("does not have", "has not", "do not have", "is not have"),
            correctIndex = 0,
            explanation = BilingualTranslation(
                english = "In modern English, negative possession uses 'does not have' for he/she/it.",
                hinglish = "He/She ke sath negative mein 'does not have' ka prayog hota hai.",
                odia = "He/She ସହିତ ନାସ୍ତିସୂଚକରେ 'does not have' ବ୍ୟବହୃତ ହୁଏ।"
            )
        ),
        SentenceBankItem(
            id = "have_verb_003",
            section = GrammarSection.FOUNDATION,
            topic = GrammarTopic.HAVE_VERB,
            sentence = "Do you have a blue pen that I could borrow?",
            translation = BilingualTranslation(
                english = "Do you have a blue pen that I could borrow?",
                hinglish = "Kya aapke paas neela pen hai jo main le sakun?",
                odia = "ଆପଣଙ୍କ ପାଖରେ ଏକ ନୀଳ ପେନ୍ ଅଛି କି?"
            ),
            level = DifficultyLevel.BEGINNER,
            tense = TenseCategory.PRESENT_SIMPLE,
            sentenceType = SentenceFormType.INTERROGATIVE,
            practiceTypes = setOf(
                PracticeType.QUESTION_AND_ANSWER,
                PracticeType.MIXED_FINAL_TEST
            ),
            tags = setOf("foundation", "have_verb", "question", "possession_inquiry"),
            promptQuestion = BilingualTranslation(
                english = "Q&A: Complete the question inquiring about possession:",
                hinglish = "Sawal: Possession poochne ke liye sahi phrase chunein:",
                odia = "ପ୍ରଶ୍ନ: କୌଣସି ଜିନିଷ ଅଛି କି ନାହିଁ ପଚାରିବାକୁ ସଠିକ ବାକ୍ୟାଂଶ ବାଛନ୍ତୁ:"
            ),
            blankedSentence = "___ you have a blue pen that I could borrow?",
            options = listOf("Do", "Are", "Have", "Has"),
            correctIndex = 0,
            explanation = BilingualTranslation(
                english = "Inquire possession using 'Do you have...?'",
                hinglish = "Kisi se kuch hone ke baare mein poochne ke liye 'Do you have...?' lagate hain.",
                odia = "କାହା ପାଖରେ କିଛି ଅଛି କି ପଚାରିବାକୁ 'Do you have...?' ବ୍ୟବହାର ହୁଏ।"
            )
        ),
        SentenceBankItem(
            id = "have_verb_004",
            section = GrammarSection.FOUNDATION,
            topic = GrammarTopic.HAVE_VERB,
            sentence = "She had a severe headache yesterday afternoon.",
            translation = BilingualTranslation(
                english = "She had a severe headache yesterday afternoon.",
                hinglish = "Kal dopahar ko use tej sar dard tha.",
                odia = "ଗତକାଲି ଅପରାହ୍ନରେ ତାଙ୍କର ପ୍ରବଳ ମୁଣ୍ଡବିନ୍ଧା ଥିଲା।"
            ),
            level = DifficultyLevel.BEGINNER,
            tense = TenseCategory.PAST_SIMPLE,
            sentenceType = SentenceFormType.AFFIRMATIVE,
            practiceTypes = setOf(
                PracticeType.SPOT_AND_FIX,
                PracticeType.MIXED_FINAL_TEST
            ),
            tags = setOf("foundation", "have_verb", "spot_fix", "past_experience_had"),
            promptQuestion = BilingualTranslation(
                english = "Spot & Fix: 'She has a headache yesterday...' -> Identify the corrected sentence:",
                hinglish = "Galti Sudharein: 'yesterday' ke sath sahi past have-verb chunein:",
                odia = "ତ୍ରୁଟି ସଂଶୋଧନ: 'yesterday' ଥିବାରୁ ସଠିକ ଅତୀତ have-verb ବାଛନ୍ତୁ:"
            ),
            options = listOf(
                "She had a severe headache yesterday afternoon.",
                "She has a severe headache yesterday afternoon.",
                "She is having headache yesterday.",
                "She have a headache yesterday."
            ),
            correctIndex = 0,
            explanation = BilingualTranslation(
                english = "Past illness or possession requires 'had' (past of has/have).",
                hinglish = "Beete huye kal (yesterday) ke liye 'had' lagta hai.",
                odia = "ଅତୀତର ଅନୁଭୂତି ବା ସମସ୍ୟା ପାଇଁ 'had' ବ୍ୟବହାର ହୁଏ।"
            )
        ),
        SentenceBankItem(
            id = "have_verb_005",
            section = GrammarSection.FOUNDATION,
            topic = GrammarTopic.HAVE_VERB,
            sentence = "Customer: 'Do you have change for 500 rupees?' Shopkeeper: 'Yes, I have change.'",
            translation = BilingualTranslation(
                english = "Customer: 'Do you have change for 500?' Shopkeeper: 'Yes, I have.'",
                hinglish = "Grahak: 'Kya 500 ke khule hain?' Dukaandar: 'Haan, mere paas hain.'",
                odia = "ଗ୍ରାହକ: '୫୦୦ ଟଙ୍କାର ଖୁଚୁରା ଅଛି କି?' ଦୋକାନୀ: 'ହଁ, ମୋ ପାଖରେ ଅଛି।'"
            ),
            level = DifficultyLevel.BEGINNER,
            tense = TenseCategory.PRESENT_SIMPLE,
            sentenceType = SentenceFormType.AFFIRMATIVE,
            practiceTypes = setOf(
                PracticeType.REAL_LIFE_DIALOGUES,
                PracticeType.MIXED_FINAL_TEST
            ),
            tags = setOf("foundation", "have_verb", "dialogue", "market_conversation"),
            promptQuestion = BilingualTranslation(
                english = "Complete the shopping dialogue with the correct verb:",
                hinglish = "Dukaan ki baatcheet mein sahi verb bharein:",
                odia = "ଦୋକାନ କଥୋପକଥନରେ ସଠିକ କ୍ରିୟା ପୂରଣ କରନ୍ତୁ:"
            ),
            blankedSentence = "Customer: 'Do you ___ change for 500 rupees?'\nShopkeeper: 'Yes, I have.'",
            options = listOf("have", "has", "having", "had"),
            correctIndex = 0,
            explanation = BilingualTranslation(
                english = "After helper 'Do', use the base form 'have'.",
                hinglish = "'Do' ke baad hamesha base form 'have' aati hai.",
                odia = "'Do' ପରେ ସର୍ବଦା ମୂଳ ରୂପ 'have' ବସେ।"
            )
        ),
        SentenceBankItem(
            id = "have_verb_006",
            section = GrammarSection.FOUNDATION,
            topic = GrammarTopic.HAVE_VERB,
            sentence = "She has a beautiful garden behind her house.",
            translation = BilingualTranslation(
                english = "She has a beautiful garden behind her house.",
                hinglish = "Uske ghar ke peeche ek sundar bagicha hai.",
                odia = "ତାଙ୍କ ଘର ପଛପଟେ ଏକ ସୁନ୍ଦର ବଗିଚା ଅଛି।"
            ),
            level = DifficultyLevel.BEGINNER,
            tense = TenseCategory.PRESENT_SIMPLE,
            sentenceType = SentenceFormType.AFFIRMATIVE,
            practiceTypes = setOf(
                PracticeType.FILL_IN_THE_BLANKS,
                PracticeType.TRANSLATION_AND_CONVERSION
            ),
            tags = setOf("foundation", "have_verb", "singular_has", "possession"),
            promptQuestion = BilingualTranslation(
                english = "Select the correct present verb for 3rd person singular 'She':",
                hinglish = "Subject 'She' ke sath possession kriya chunein:",
                odia = "'She' ସହିତ ବର୍ତ୍ତମାନର ଅଧିକାର କ୍ରିୟା ବାଛନ୍ତୁ:"
            ),
            blankedSentence = "She ___ a beautiful garden behind her house.",
            options = listOf("has", "have", "having", "is having"),
            correctIndex = 0,
            explanation = BilingualTranslation(
                english = "Third-person singular subjects (he/she/it/singular noun) take 'has'.",
                hinglish = "He/She/It ke sath 'has' lagta hai.",
                odia = "He/She/It ସହିତ 'has' ବ୍ୟବହାର ହୁଏ।"
            )
        ),
        SentenceBankItem(
            id = "have_verb_007",
            section = GrammarSection.FOUNDATION,
            topic = GrammarTopic.HAVE_VERB,
            sentence = "We will have a team meeting next Monday.",
            translation = BilingualTranslation(
                english = "We will have a team meeting next Monday.",
                hinglish = "Agli somwar ko hamari team meeting hogi.",
                odia = "ଆସନ୍ତା ସୋମବାର ଆମର ଏକ ଟିମ୍ ମିଟିଂ ହେବ।"
            ),
            level = DifficultyLevel.BEGINNER,
            tense = TenseCategory.FUTURE_SIMPLE,
            sentenceType = SentenceFormType.AFFIRMATIVE,
            practiceTypes = setOf(
                PracticeType.QUESTION_AND_ANSWER,
                PracticeType.MIXED_FINAL_TEST
            ),
            tags = setOf("foundation", "have_verb", "future_have", "events"),
            promptQuestion = BilingualTranslation(
                english = "Choose the future arrangement verb phrase:",
                hinglish = "Bhavishya mein aayojan ke liye sahi verb phrase chunein:",
                odia = "ଭବିଷ୍ୟତ କାର୍ଯ୍ୟକ୍ରମ ପାଇଁ ସଠିକ କ୍ରିୟା ବାଛନ୍ତୁ:"
            ),
            blankedSentence = "We ___ a team meeting next Monday.",
            options = listOf("will have", "had", "have had", "are having had"),
            correctIndex = 0,
            explanation = BilingualTranslation(
                english = "Future events use 'will have + noun'.",
                hinglish = "Bhavishya ke karyakram ke liye 'will have' lagta hai.",
                odia = "ଭବିଷ୍ୟତ କାର୍ଯ୍ୟକ୍ରମ ପାଇଁ 'will have' ବ୍ୟବହାର ହୁଏ।"
            )
        ),

        // ==========================================
        // FOUNDATION: SUBJECT-VERB AGREEMENT (Topic 05)
        // ==========================================
        SentenceBankItem(
            id = "sva_001",
            section = GrammarSection.FOUNDATION,
            topic = GrammarTopic.SUBJECT_VERB_AGREEMENT,
            sentence = "Each of the students has submitted the assignment.",
            translation = BilingualTranslation(
                english = "Each of the students has submitted the assignment.",
                hinglish = "Pratyek vidyarthi ne assignment jama kar diya hai.",
                odia = "ପ୍ରତ୍ୟେକ ଛାତ୍ର ଆସାଇନମେଣ୍ଟ ଦାଖଲ କରିଛନ୍ତି।"
            ),
            level = DifficultyLevel.INTERMEDIATE,
            tense = TenseCategory.PRESENT_PERFECT,
            sentenceType = SentenceFormType.AFFIRMATIVE,
            practiceTypes = setOf(
                PracticeType.FILL_IN_THE_BLANKS,
                PracticeType.FILL_IN_THE_BLANK,
                PracticeType.MIXED_FINAL_TEST
            ),
            tags = setOf("foundation", "subject_verb_agreement", "each_of", "singular_rule"),
            promptQuestion = BilingualTranslation(
                english = "Pick the verb that agrees with the singular pronoun 'Each':",
                hinglish = "'Each of the students' ke sath sahi singular verb chunein:",
                odia = "'Each of the students' ସହିତ ସଠିକ ଏକବଚନ କ୍ରିୟା ବାଛନ୍ତୁ:"
            ),
            blankedSentence = "Each of the students ___ submitted the assignment.",
            options = listOf("has", "have", "are", "were"),
            correctIndex = 0,
            explanation = BilingualTranslation(
                english = "'Each' is grammatically singular and takes a singular verb (has).",
                hinglish = "'Each' singular hota hai, isliye 'has' aayega, chahe 'students' plural ho.",
                odia = "'Each' ଏକବଚନ ହୋଇଥିବାରୁ ଏହା ସହିତ ଏକବଚନ କ୍ରିୟା (has) ବ୍ୟବହାର ହୁଏ।"
            )
        ),
        SentenceBankItem(
            id = "sva_002",
            section = GrammarSection.FOUNDATION,
            topic = GrammarTopic.SUBJECT_VERB_AGREEMENT,
            sentence = "Neither the teacher nor the students were present in the hall.",
            translation = BilingualTranslation(
                english = "Neither the teacher nor the students were present in the hall.",
                hinglish = "Na to shikshak aur na hi chatra hall mein upasthit the.",
                odia = "ନା ଶିକ୍ଷକ ନା ଛାତ୍ରମାନେ ହଲ୍‌ରେ ଉପସ୍ଥିତ ଥିଲେ।"
            ),
            level = DifficultyLevel.INTERMEDIATE,
            tense = TenseCategory.PAST_SIMPLE,
            sentenceType = SentenceFormType.NEGATIVE,
            practiceTypes = setOf(
                PracticeType.TRANSLATION_AND_CONVERSION,
                PracticeType.MIXED_FINAL_TEST
            ),
            tags = setOf("foundation", "subject_verb_agreement", "neither_nor", "proximity_rule"),
            promptQuestion = BilingualTranslation(
                english = "Apply the proximity rule for 'Neither...nor': Match verb with the closest subject 'students':",
                hinglish = "'Neither...nor' mein paas wale subject (students) ke anusar verb chunein:",
                odia = "'Neither...nor' ରେ ନିକଟବର୍ତ୍ତୀ କର୍ତ୍ତା (students) ଅନୁସାରେ କ୍ରିୟା ବାଛନ୍ତୁ:"
            ),
            blankedSentence = "Neither the teacher nor the students ___ present in the hall.",
            options = listOf("were", "was", "is", "has been"),
            correctIndex = 0,
            explanation = BilingualTranslation(
                english = "With 'neither...nor', the verb agrees with the subject closest to it (students -> were).",
                hinglish = "'Neither...nor' mein verb sabse nazdeeki subject (students) ke hisab se lagta hai.",
                odia = "'Neither...nor' ରେ କ୍ରିୟାଟି ତା'ର ନିକଟତମ କର୍ତ୍ତା ଅନୁସାରେ ବସେ।"
            )
        ),
        SentenceBankItem(
            id = "sva_003",
            section = GrammarSection.FOUNDATION,
            topic = GrammarTopic.SUBJECT_VERB_AGREEMENT,
            sentence = "The committee has reached a unanimous decision.",
            translation = BilingualTranslation(
                english = "The committee has reached a unanimous decision.",
                hinglish = "Samiti ek sarvasammat niranay par pahunch gayi hai.",
                odia = "କମିଟି ଏକ ସର୍ବସମ୍ମତ ନିଷ୍ପତ୍ତିରେ ପହଞ୍ଚିଛି।"
            ),
            level = DifficultyLevel.INTERMEDIATE,
            tense = TenseCategory.PRESENT_PERFECT,
            sentenceType = SentenceFormType.AFFIRMATIVE,
            practiceTypes = setOf(
                PracticeType.QUESTION_AND_ANSWER,
                PracticeType.MIXED_FINAL_TEST
            ),
            tags = setOf("foundation", "subject_verb_agreement", "collective_noun", "singular_unit"),
            promptQuestion = BilingualTranslation(
                english = "Q&A: When a collective noun acts as a single unified body, which verb is used?",
                hinglish = "Sawal: Jab collective noun ek ikai (single unit) ke roop mein kaam kare to kaun si verb lagti hai?",
                odia = "ପ୍ରଶ୍ନ: ଯେତେବେଳେ ସମଷ୍ଟିବାଚକ ବିଶେଷ୍ୟ ଗୋଟିଏ ଏକକ ଭାବେ କାର୍ଯ୍ୟ କରେ, କେଉଁ କ୍ରିୟା ବ୍ୟବହାର ହୁଏ?"
            ),
            blankedSentence = "The committee ___ reached a unanimous decision.",
            options = listOf("has", "have", "are", "were"),
            correctIndex = 0,
            explanation = BilingualTranslation(
                english = "A collective noun acting as one single unit takes a singular verb (has).",
                hinglish = "Ek jut hokar kaam karne par collective noun ke sath singular verb lagti hai.",
                odia = "ସମସ୍ତେ ମିଶି ଗୋଟିଏ ନିଷ୍ପତ୍ତି ନେଉଥିବାରୁ ଏକବଚନ କ୍ରିୟା (has) ବ୍ୟବହାର ହୁଏ।"
            )
        ),
        SentenceBankItem(
            id = "sva_004",
            section = GrammarSection.FOUNDATION,
            topic = GrammarTopic.SUBJECT_VERB_AGREEMENT,
            sentence = "Bread and butter is my favorite morning breakfast.",
            translation = BilingualTranslation(
                english = "Bread and butter is my favorite morning breakfast.",
                hinglish = "Bread aur butter mera pasandeeda nashta hai.",
                odia = "ବ୍ରେଡ୍ ଏବଂ ବଟର୍ ମୋର ପ୍ରିୟ ସକାଳ ଜଳଖିଆ।"
            ),
            level = DifficultyLevel.INTERMEDIATE,
            tense = TenseCategory.PRESENT_SIMPLE,
            sentenceType = SentenceFormType.AFFIRMATIVE,
            practiceTypes = setOf(
                PracticeType.SPOT_AND_FIX,
                PracticeType.MIXED_FINAL_TEST
            ),
            tags = setOf("foundation", "subject_verb_agreement", "spot_fix", "compound_unit_meal"),
            promptQuestion = BilingualTranslation(
                english = "Spot & Fix: 'Bread and butter are my favorite breakfast' -> Choose the grammatically correct sentence:",
                hinglish = "Galti Sudharein: Jab do shabd milkar ek single dish/idea banayein:",
                odia = "ତ୍ରୁଟି ସଂଶୋଧନ: ଦୁଇଟି ଶବ୍ଦ ମିଶି ଗୋଟିଏ ଖାଦ୍ୟ/ଭାବ ବୁଝାଇଲେ ସଠିକ ବାକ୍ୟ ବାଛନ୍ତୁ:"
            ),
            options = listOf(
                "Bread and butter is my favorite morning breakfast.",
                "Bread and butter are my favorite morning breakfast.",
                "Bread and butter were my favorite yesterday.",
                "Bread and butter being my breakfast."
            ),
            correctIndex = 0,
            explanation = BilingualTranslation(
                english = "When two nouns connected by 'and' represent a single concept/dish, use a singular verb (is).",
                hinglish = "Jab do noun milkar ek single dish banate hain, to singular verb (is) lagti hai.",
                odia = "ଯେତେବେଳେ ଦୁଇଟି ଶବ୍ଦ ଗୋଟିଏ ଖାଦ୍ୟକୁ ବୁଝାଏ, ସେତେବେଳେ ଏକବଚନ କ୍ରିୟା (is) ବସେ।"
            )
        ),
        SentenceBankItem(
            id = "sva_005",
            section = GrammarSection.FOUNDATION,
            topic = GrammarTopic.SUBJECT_VERB_AGREEMENT,
            sentence = "Speaker A: 'Is everyone ready for the trip?' Speaker B: 'Yes, everyone is ready.'",
            translation = BilingualTranslation(
                english = "A: 'Is everyone ready?' B: 'Yes, everyone is ready.'",
                hinglish = "A: 'Kya sabhi trip ke liye taiyar hain?' B: 'Haan, sabhi taiyar hain.'",
                odia = "A: 'ସମସ୍ତେ ଯାତ୍ରା ପାଇଁ ପ୍ରସ୍ତୁତ ଅଛନ୍ତି କି?' B: 'ହଁ, ସମସ୍ତେ ପ୍ରସ୍ତୁତ ଅଛନ୍ତି।'"
            ),
            level = DifficultyLevel.BEGINNER,
            tense = TenseCategory.PRESENT_SIMPLE,
            sentenceType = SentenceFormType.AFFIRMATIVE,
            practiceTypes = setOf(
                PracticeType.REAL_LIFE_DIALOGUES,
                PracticeType.MIXED_FINAL_TEST
            ),
            tags = setOf("foundation", "subject_verb_agreement", "dialogue", "everyone_singular"),
            promptQuestion = BilingualTranslation(
                english = "Complete the dialogue checking group readiness with the indefinite pronoun 'everyone':",
                hinglish = "'Everyone' ke sath baatcheet mein sahi verb bharein:",
                odia = "'Everyone' ସହିତ କଥୋପକଥନରେ ସଠିକ କ୍ରିୟା ବାଛନ୍ତୁ:"
            ),
            blankedSentence = "Speaker A: '___ everyone ready for the trip?'\nSpeaker B: 'Yes, everyone is ready.'",
            options = listOf("Is", "Are", "Were", "Do"),
            correctIndex = 0,
            explanation = BilingualTranslation(
                english = "'Everyone' is an indefinite pronoun that is treated as singular and pairs with 'is'.",
                hinglish = "'Everyone' ko hamesha singular mana jata hai, isliye 'is' lagta hai.",
                odia = "'Everyone' ସର୍ବଦା ଏକବଚନ ଭାବେ ଗଣାଯାଏ, ତେଣୁ 'is' ବ୍ୟବହାର ହୁଏ।"
            )
        ),
        SentenceBankItem(
            id = "sva_006",
            section = GrammarSection.FOUNDATION,
            topic = GrammarTopic.SUBJECT_VERB_AGREEMENT,
            sentence = "Physics is an interesting subject for science students.",
            translation = BilingualTranslation(
                english = "Physics is an interesting subject for science students.",
                hinglish = "Physics science ke chatron ke liye ek rochak vishay hai.",
                odia = "ପଦାର୍ଥ ବିଜ୍ଞାନ ବିଜ୍ଞାନ ଛାତ୍ରମାନଙ୍କ ପାଇଁ ଏକ ରୋଚକ ବିଷୟ।"
            ),
            level = DifficultyLevel.BEGINNER,
            sentenceType = SentenceFormType.AFFIRMATIVE,
            practiceTypes = setOf(
                PracticeType.FILL_IN_THE_BLANKS,
                PracticeType.QUESTION_AND_ANSWER
            ),
            tags = setOf("foundation", "subject_verb_agreement", "singular_subject_s", "academic_nouns"),
            promptQuestion = BilingualTranslation(
                english = "Nouns ending in '-s' representing academic subjects (Physics, Mathematics) take:",
                hinglish = "Physics/Mathematics jaise vishayon ke sath kaun si verb aati hai?",
                odia = "Physics ଭଳି ବିଷୟ ନାମ ସହିତ କେଉଁ କ୍ରିୟା ବସିବ?"
            ),
            blankedSentence = "Physics ___ an interesting subject for science students.",
            options = listOf("is", "are", "were", "have been"),
            correctIndex = 0,
            explanation = BilingualTranslation(
                english = "Names of academic fields ending in '-s' (Physics, Mathematics, Civics) are singular.",
                hinglish = "Vishayon ke naam '-s' par khatam hone ke bavjood singular hote hain (is).",
                odia = "ବିଷୟର ନାମ ଶେଷରେ 's' ଥିଲେ ମଧ୍ୟ ଏହା ଏକବଚନ ଅଟେ (is)।"
            )
        ),
        SentenceBankItem(
            id = "sva_007",
            section = GrammarSection.FOUNDATION,
            topic = GrammarTopic.SUBJECT_VERB_AGREEMENT,
            sentence = "There are many historical monuments in Delhi.",
            translation = BilingualTranslation(
                english = "There are many historical monuments in Delhi.",
                hinglish = "Delhi mein kai aitihasik smarak hain.",
                odia = "ଦିଲ୍ଲୀରେ ଅନେକ ଐତିହାସିକ ସ୍ମାରକୀ ଅଛି।"
            ),
            level = DifficultyLevel.BEGINNER,
            sentenceType = SentenceFormType.AFFIRMATIVE,
            practiceTypes = setOf(
                PracticeType.TRANSLATION_AND_CONVERSION,
                PracticeType.MIXED_FINAL_TEST
            ),
            tags = setOf("foundation", "subject_verb_agreement", "there_is_there_are", "plural_predicate"),
            promptQuestion = BilingualTranslation(
                english = "In sentences starting with 'There', the verb agrees with the true subject 'many monuments':",
                hinglish = "'There' wale vakya mein 'many monuments' (plural) ke anusar verb chunein:",
                odia = "'There' ବାକ୍ୟରେ 'many monuments' (ବହୁବଚନ) ଅନୁସାରେ କ୍ରିୟା ବାଛନ୍ତୁ:"
            ),
            blankedSentence = "There ___ many historical monuments in Delhi.",
            options = listOf("are", "is", "was", "has"),
            correctIndex = 0,
            explanation = BilingualTranslation(
                english = "In 'there' constructions, the verb agrees with the noun that follows (monuments -> are).",
                hinglish = "'There' ke baad aane wale noun ke anusar verb lagti hai (monuments plural hai -> are).",
                odia = "'There' ପରେ ଥିବା ବିଶେଷ୍ୟ ଅନୁସାରେ କ୍ରିୟା ବସେ (monuments ବହୁବଚନ -> are)।"
            )
        ),

        // ==========================================
        // CORE: DO VERB (Preserved for Tenses & Question Formation)
        // ==========================================
        SentenceBankItem(
            id = "do_verb_001",
            section = GrammarSection.CORE,
            topic = GrammarTopic.DO_VERB,
            sentence = "He does not like spicy food.",
            translation = BilingualTranslation(
                english = "He does not like spicy food.",
                hinglish = "Use masaledar khana pasand nahi hai.",
                odia = "ତାଙ୍କୁ ମସଲାଯୁକ୍ତ ଖାଦ୍ୟ ପସନ୍ଦ ନୁହେଁ।"
            ),
            level = DifficultyLevel.BEGINNER,
            tense = TenseCategory.PRESENT_SIMPLE,
            sentenceType = SentenceFormType.NEGATIVE,
            practiceTypes = setOf(
                PracticeType.FILL_IN_THE_BLANKS,
                PracticeType.FILL_IN_THE_BLANK,
                PracticeType.MULTIPLE_CHOICE
            ),
            tags = setOf("core", "do_verb", "does_not", "negative_habit", "tenses_questions"),
            promptQuestion = BilingualTranslation(
                english = "Select the correct auxiliary verb for subject 'He':",
                hinglish = "'He' ke sath negative banane ke liye auxiliary chunein:",
                odia = "'He' ସହିତ ନାସ୍ତିସୂଚକ ବାକ୍ୟ ପାଇଁ ସହାୟକ କ୍ରିୟା ବାଛନ୍ତୁ:"
            ),
            blankedSentence = "He ___ not like spicy food.",
            options = listOf("does", "do", "is", "did"),
            correctIndex = 0,
            explanation = BilingualTranslation(
                english = "'He/She/It' uses 'does not' + base verb in Present Simple.",
                hinglish = "He/She ke sath 'does not' ke baad kriya ka base form aata hai.",
                odia = "He/She ସହିତ 'does not' ବ୍ୟବହୃତ ହୁଏ।"
            )
        ),
        SentenceBankItem(
            id = "do_verb_002",
            section = GrammarSection.CORE,
            topic = GrammarTopic.DO_VERB,
            sentence = "Did they attend the meeting yesterday?",
            translation = BilingualTranslation(
                english = "Did they attend the meeting yesterday?",
                hinglish = "Kya unhone kal meeting attend ki thi?",
                odia = "ସେମାନେ ଗତକାଲି ମିଟିଂରେ ଯୋଗ ଦେଇଥିଲେ କି?"
            ),
            level = DifficultyLevel.BEGINNER,
            tense = TenseCategory.PAST_SIMPLE,
            sentenceType = SentenceFormType.INTERROGATIVE,
            practiceTypes = setOf(
                PracticeType.QUESTION_AND_ANSWER,
                PracticeType.TRANSLATION_AND_CONVERSION
            ),
            tags = setOf("core", "do_verb", "did_questions", "past_simple_auxiliary", "tenses_questions"),
            promptQuestion = BilingualTranslation(
                english = "Form a Past Simple question using the past auxiliary 'Did':",
                hinglish = "Past simple prashna banane ke liye auxiliary kriya chunein:",
                odia = "ଅତୀତ କାଳର ପ୍ରଶ୍ନ ପାଇଁ ସହାୟକ କ୍ରିୟା ବାଛନ୍ତୁ:"
            ),
            blankedSentence = "___ they attend the meeting yesterday?",
            options = listOf("Did", "Do", "Does", "Were"),
            correctIndex = 0,
            explanation = BilingualTranslation(
                english = "'Did + Subject + Base Verb' is the formula for Past Simple questions.",
                hinglish = "Past Simple mein prashna 'Did + Subject + Base Verb' se banta hai.",
                odia = "Past Simple ରେ ପ୍ରଶ୍ନ 'Did + କର୍ତ୍ତା + ମୂଳ କ୍ରିୟା' ନିୟମରେ ଗଠିତ ହୁଏ।"
            )
        ),

        // ==========================================
        // CORE: TENSES
        // ==========================================
        SentenceBankItem(
            id = "tenses_001",
            section = GrammarSection.CORE,
            topic = GrammarTopic.TENSES,
            sentence = "I have lived in this city since 2018.",
            translation = BilingualTranslation(
                english = "I have lived in this city since 2018.",
                hinglish = "Main 2018 se is shahar mein rah raha hoon.",
                odia = "ମୁଁ ୨୦୧୮ ମସିହାରୁ ଏହି ସହରରେ ରହିଆସୁଛି।"
            ),
            level = DifficultyLevel.INTERMEDIATE,
            tense = TenseCategory.PRESENT_PERFECT,
            sentenceType = SentenceFormType.AFFIRMATIVE,
            practiceTypes = setOf(
                PracticeType.MULTIPLE_CHOICE,
                PracticeType.FILL_IN_THE_BLANK,
                PracticeType.SPEAKING_DRILL
            ),
            tags = setOf("core", "tenses", "present_perfect", "since_for", "duration"),
            promptQuestion = BilingualTranslation(
                english = "Choose the correct tense form to show action continuing from the past:",
                hinglish = "Past se abhi tak chalne wale action ke liye tense chunein:",
                odia = "ଅତୀତରୁ ଆରମ୍ଭ ହୋଇ ଏବେ ମଧ୍ୟ ଚାଲୁଥିବା କାର୍ଯ୍ୟ ପାଇଁ କାଳ ବାଛନ୍ତୁ:"
            ),
            blankedSentence = "I ___ in this city since 2018.",
            options = listOf("have lived", "am living", "lived", "was living"),
            correctIndex = 0,
            explanation = BilingualTranslation(
                english = "Present Perfect (have + V3) with 'since' connects the past start point to the present.",
                hinglish = "'Since' ke sath past se vartaman tak jodne ke liye Present Perfect lagta hai.",
                odia = "ଅତୀତର ସମୟରୁ ଆଜି ଯାଏଁ ସଂଯୋଗ ଦର୍ଶାଇବାକୁ Present Perfect ବ୍ୟବହାର ହୁଏ।"
            )
        ),
        SentenceBankItem(
            id = "tenses_002",
            section = GrammarSection.CORE,
            topic = GrammarTopic.TENSES,
            sentence = "While it was raining, the children were playing inside.",
            translation = BilingualTranslation(
                english = "While it was raining, the children were playing inside.",
                hinglish = "Jab barish ho rahi thi, tab bacche andar khel rahe the.",
                odia = "ଯେତେବେଳେ ବର୍ଷା ହେଉଥିଲା, ପିଲାମାନେ ଘର ଭିତରେ ଖେଳୁଥିଲେ।"
            ),
            level = DifficultyLevel.INTERMEDIATE,
            tense = TenseCategory.PAST_CONTINUOUS,
            sentenceType = SentenceFormType.AFFIRMATIVE,
            practiceTypes = setOf(
                PracticeType.MULTIPLE_CHOICE,
                PracticeType.SENTENCE_REORDERING
            ),
            tags = setOf("core", "tenses", "past_continuous", "simultaneous_actions", "while_clause"),
            promptQuestion = BilingualTranslation(
                english = "Select the verb form for simultaneous past background action:",
                hinglish = "Past continuous action ke liye sahi option chunein:",
                odia = "ଅତୀତରେ ଏକସଙ୍ଗେ ଚାଲୁଥିବା କାର୍ଯ୍ୟ ପାଇଁ କ୍ରିୟା ବାଛନ୍ତୁ:"
            ),
            blankedSentence = "While it was raining, the children ___ inside.",
            options = listOf("were playing", "played", "are playing", "have played"),
            correctIndex = 0,
            explanation = BilingualTranslation(
                english = "Past Continuous (were + V-ing) describes an ongoing scene in the past.",
                hinglish = "Past mein kisi samay chal rahe kaam ke liye Past Continuous lagta hai.",
                odia = "ଅତୀତରେ ଚାଲୁରହିଥିବା କାମ ପାଇଁ Past Continuous (were playing) ଲାଗେ।"
            )
        ),

        // ==========================================
        // CORE: MODALS
        // ==========================================
        SentenceBankItem(
            id = "modals_001",
            section = GrammarSection.CORE,
            topic = GrammarTopic.MODALS,
            sentence = "You should drink plenty of water during hot weather.",
            translation = BilingualTranslation(
                english = "You should drink plenty of water during hot weather.",
                hinglish = "Aapko garmi ke mausam mein khoob paani peena chahiye.",
                odia = "ଗ୍ରୀଷ୍ମ ଋତୁରେ ଆପଣଙ୍କୁ ପ୍ରଚୁର ପାଣି ପିଇବା ଉଚିତ୍।"
            ),
            level = DifficultyLevel.BEGINNER,
            sentenceType = SentenceFormType.AFFIRMATIVE,
            practiceTypes = setOf(
                PracticeType.MULTIPLE_CHOICE,
                PracticeType.FILL_IN_THE_BLANK,
                PracticeType.SPEAKING_DRILL
            ),
            tags = setOf("core", "modals", "should", "advice", "health_recommendation"),
            promptQuestion = BilingualTranslation(
                english = "Choose the best modal verb for friendly advice:",
                hinglish = "Salah (advice) dene ke liye sahi modal chunein:",
                odia = "ଉପଦେଶ ଦେବା ପାଇଁ ଉପଯୁକ୍ତ ମୋଡାଲ୍ କ୍ରିୟା ବାଛନ୍ତୁ:"
            ),
            blankedSentence = "You ___ drink plenty of water during hot weather.",
            options = listOf("should", "might", "could", "shall"),
            correctIndex = 0,
            explanation = BilingualTranslation(
                english = "'Should' is used to express general advice and best practices.",
                hinglish = "Acchi salah ya sujhav dene ke liye 'should' ka prayog hota hai.",
                odia = "ସାଧାରଣ ଉପଦେଶ ବା ପରାମର୍ଶ ପାଇଁ 'should' ବ୍ୟବହୃତ ହୁଏ।"
            )
        ),
        SentenceBankItem(
            id = "modals_002",
            section = GrammarSection.CORE,
            topic = GrammarTopic.MODALS,
            sentence = "Could you please pass me the salt?",
            translation = BilingualTranslation(
                english = "Could you please pass me the salt?",
                hinglish = "Kya aap kripya mujhe namak pakda denge?",
                odia = "ଦୟାକରି ମୋତେ ଲୁଣଟିକେ ବଢ଼ାଇ ଦେଇପାରିବେ କି?"
            ),
            level = DifficultyLevel.BEGINNER,
            sentenceType = SentenceFormType.INTERROGATIVE,
            practiceTypes = setOf(
                PracticeType.MULTIPLE_CHOICE,
                PracticeType.TRANSLATION_PRACTICE,
                PracticeType.SPEAKING_DRILL
            ),
            tags = setOf("core", "modals", "could", "polite_request", "dining_etiquette"),
            promptQuestion = BilingualTranslation(
                english = "Which modal makes the request polite and courteous?",
                hinglish = "Binamra nivedan (polite request) ke liye modal chunein:",
                odia = "ନମ୍ର ଅନୁରୋଧ ପାଇଁ ସଠିକ ମୋଡାଲ୍ ବାଛନ୍ତୁ:"
            ),
            blankedSentence = "___ you please pass me the salt?",
            options = listOf("Could", "Must", "Should", "Shall"),
            correctIndex = 0,
            explanation = BilingualTranslation(
                english = "'Could you...' is standard polite phrasing for courteous requests.",
                hinglish = "'Could you...' polite request ke liye sabse natural hota hai.",
                odia = "'Could you...' ଅତ୍ୟନ୍ତ ନମ୍ର ଅନୁରୋଧ ପାଇଁ ବ୍ୟବହାର ହୁଏ।"
            )
        ),

        // ==========================================
        // CORE: PREPOSITIONS
        // ==========================================
        SentenceBankItem(
            id = "prep_001",
            section = GrammarSection.CORE,
            topic = GrammarTopic.PREPOSITIONS,
            sentence = "The flight arrives at 7:30 PM on Monday.",
            translation = BilingualTranslation(
                english = "The flight arrives at 7:30 PM on Monday.",
                hinglish = "Flight somwar ko shaam 7:30 baje aayegi.",
                odia = "ଫ୍ଲାଇଟ୍ ସୋମବାର ସନ୍ଧ୍ୟା ୭:୩୦ ରେ ପହଞ୍ଚିବ।"
            ),
            level = DifficultyLevel.BEGINNER,
            tense = TenseCategory.PRESENT_SIMPLE,
            sentenceType = SentenceFormType.AFFIRMATIVE,
            practiceTypes = setOf(
                PracticeType.MULTIPLE_CHOICE,
                PracticeType.FILL_IN_THE_BLANK
            ),
            tags = setOf("core", "prepositions", "time", "at_time", "on_day"),
            promptQuestion = BilingualTranslation(
                english = "Choose the correct prepositions for clock time and day of week:",
                hinglish = "Samay aur din ke liye sahi prepositions chunein:",
                odia = "ସମୟ ଏବଂ ବାର ପାଇଁ ସଠିକ Preposition ବାଛନ୍ତୁ:"
            ),
            blankedSentence = "The flight arrives ___ 7:30 PM ___ Monday.",
            options = listOf("at, on", "in, at", "on, in", "at, in"),
            correctIndex = 0,
            explanation = BilingualTranslation(
                english = "Use 'at' with exact clock times and 'on' with days of the week.",
                hinglish = "Nishchit samay ke liye 'at' aur dino ke naam ke aage 'on' lagta hai.",
                odia = "ନିର୍ଦ୍ଦିଷ୍ଟ ସମୟ ପାଇଁ 'at' ଏବଂ ଦିନ/ବାର ପାଇଁ 'on' ଲାଗେ।"
            )
        ),

        // ==========================================
        // CORE: ARTICLES
        // ==========================================
        SentenceBankItem(
            id = "articles_001",
            section = GrammarSection.CORE,
            topic = GrammarTopic.ARTICLES,
            sentence = "He is an honest police officer.",
            translation = BilingualTranslation(
                english = "He is an honest police officer.",
                hinglish = "Vah ek imaandar police adhikari hai.",
                odia = "ସେ ଜଣେ ସଚ୍ଚୋଟ ପୋଲିସ୍ ଅଧିକାରୀ।"
            ),
            level = DifficultyLevel.BEGINNER,
            sentenceType = SentenceFormType.AFFIRMATIVE,
            practiceTypes = setOf(
                PracticeType.MULTIPLE_CHOICE,
                PracticeType.FILL_IN_THE_BLANK
            ),
            tags = setOf("core", "articles", "vowel_sound", "silent_h", "an_rule"),
            promptQuestion = BilingualTranslation(
                english = "Choose the correct article based on the initial vowel sound:",
                hinglish = "Vowel sound ke aadhar par sahi article chunein:",
                odia = "ସ୍ୱର ଧ୍ୱନି (Vowel sound) ଆଧାରରେ ଉପଯୁକ୍ତ Article ବାଛନ୍ତୁ:"
            ),
            blankedSentence = "He is ___ honest police officer.",
            options = listOf("an", "a", "the", "no article"),
            correctIndex = 0,
            explanation = BilingualTranslation(
                english = "'Honest' begins with a silent 'h' and vowel sound /ɒ/, requiring 'an'.",
                hinglish = "'Honest' mein 'h' silent hai aur swar (vowel sound) ki aawaz aati hai, isliye 'an' lagega.",
                odia = "'Honest' ରେ 'h' ଉଚ୍ଚାରଣ ହୁଏ ନାହିଁ, ସ୍ୱର ଧ୍ୱନି ବାହାରୁଥିବାରୁ 'an' ବସିବ।"
            )
        ),

        // ==========================================
        // CORE: CONJUNCTIONS
        // ==========================================
        SentenceBankItem(
            id = "conj_001",
            section = GrammarSection.CORE,
            topic = GrammarTopic.CONJUNCTIONS,
            sentence = "Although it was very cold, we enjoyed our evening walk.",
            translation = BilingualTranslation(
                english = "Although it was very cold, we enjoyed our evening walk.",
                hinglish = "Halanki bahut thand thi, phir bhi humne shaam ki walk ka anand liya.",
                odia = "ଯଦିଓ ବହୁତ ଥଣ୍ଡା ଥିଲା, ତଥାପି ଆମେ ସନ୍ଧ୍ୟା ଭ୍ରମଣ ଉପଭୋଗ କଲୁ।"
            ),
            level = DifficultyLevel.INTERMEDIATE,
            sentenceType = SentenceFormType.AFFIRMATIVE,
            practiceTypes = setOf(
                PracticeType.MULTIPLE_CHOICE,
                PracticeType.FILL_IN_THE_BLANK
            ),
            tags = setOf("core", "conjunctions", "contrast", "although", "complex_sentences"),
            promptQuestion = BilingualTranslation(
                english = "Choose the subordinating conjunction showing contrast:",
                hinglish = "Virodhabhas (contrast) darshane wala conjunction chunein:",
                odia = "ବିପରୀତ ଭାବ (Contrast) ଦର୍ଶାଉଥିବା ସଂଯୋଜକ ବାଛନ୍ତୁ:"
            ),
            blankedSentence = "___ it was very cold, we enjoyed our evening walk.",
            options = listOf("Although", "Because", "Unless", "Therefore"),
            correctIndex = 0,
            explanation = BilingualTranslation(
                english = "'Although' connects two contrasting clauses.",
                hinglish = "'Although' do virodhi baaton ko jodne ke liye prayog hota hai.",
                odia = "'Although' (ଯଦିଓ) ବିରୋଧାଭାସ ଥିବା ଦୁଇଟି ବାକ୍ୟାଂଶକୁ ଯୋଡ଼େ।"
            )
        ),

        // ==========================================
        // CORE: WH QUESTIONS
        // ==========================================
        SentenceBankItem(
            id = "wh_001",
            section = GrammarSection.CORE,
            topic = GrammarTopic.WH_QUESTIONS,
            sentence = "Why did you choose this particular course?",
            translation = BilingualTranslation(
                english = "Why did you choose this particular course?",
                hinglish = "Aapne yahi course kyon chuna?",
                odia = "ଆପଣ ଏହି ନିର୍ଦ୍ଦିଷ୍ଟ କୋର୍ସ କାହିଁକି ବାଛିଲେ?"
            ),
            level = DifficultyLevel.BEGINNER,
            tense = TenseCategory.PAST_SIMPLE,
            sentenceType = SentenceFormType.INTERROGATIVE,
            practiceTypes = setOf(
                PracticeType.MULTIPLE_CHOICE,
                PracticeType.SENTENCE_REORDERING
            ),
            tags = setOf("core", "wh_questions", "why", "past_simple_question", "reason"),
            promptQuestion = BilingualTranslation(
                english = "Select the question word used to ask for a reason:",
                hinglish = "Karan poochne ke liye Wh-word chunein:",
                odia = "କାରଣ ଜାଣିବା ପାଇଁ ବ୍ୟବହୃତ Wh-ଶବ୍ଦ ବାଛନ୍ତୁ:"
            ),
            blankedSentence = "___ did you choose this particular course?",
            options = listOf("Why", "Where", "Who", "Whose"),
            correctIndex = 0,
            explanation = BilingualTranslation(
                english = "'Why' is used to inquire about the reason or motive for an action.",
                hinglish = "Karan (Reason) poochne ke liye 'Why' ka prayog hota hai.",
                odia = "କାରଣ ପଚାରିବା ପାଇଁ 'Why' ବ୍ୟବହାର ହୁଏ।"
            )
        ),

        // ==========================================
        // CORE: IMPERATIVES
        // ==========================================
        SentenceBankItem(
            id = "imp_001",
            section = GrammarSection.CORE,
            topic = GrammarTopic.IMPERATIVES_AND_REQUESTS,
            sentence = "Please turn off the lights before leaving the room.",
            translation = BilingualTranslation(
                english = "Please turn off the lights before leaving the room.",
                hinglish = "Kamre se nikalne se pehle kripya batti band kar dein.",
                odia = "ଦୟାକରି କୋଠରୀ ଛାଡ଼ିବା ପୂର୍ବରୁ ଆଲୁଅ ବନ୍ଦ କରନ୍ତୁ।"
            ),
            level = DifficultyLevel.BEGINNER,
            sentenceType = SentenceFormType.IMPERATIVE,
            practiceTypes = setOf(
                PracticeType.MULTIPLE_CHOICE,
                PracticeType.SPEAKING_DRILL
            ),
            tags = setOf("core", "imperatives", "polite_instruction", "daily_routines"),
            promptQuestion = BilingualTranslation(
                english = "Select the correct base verb form for this polite instruction:",
                hinglish = "Adesh ya nivedan ke liye base verb chunein:",
                odia = "ନମ୍ର ନିର୍ଦ୍ଦେଶ ପାଇଁ ମୂଳ କ୍ରିୟା ରୂପ ବାଛନ୍ତୁ:"
            ),
            blankedSentence = "Please ___ off the lights before leaving the room.",
            options = listOf("turn", "turning", "turned", "turns"),
            correctIndex = 0,
            explanation = BilingualTranslation(
                english = "Imperatives always start with the base form of the verb.",
                hinglish = "Imperative vakya mein hamesha verb ki first (base) form lagti hai.",
                odia = "ଆଦେଶ ବା ଅନୁରୋଧ ବାକ୍ୟରେ କ୍ରିୟାର ପ୍ରଥମ (Base) ରୂପ ବସିଥାଏ।"
            )
        )
    )

    // ==========================================
    // FILTERING & QUERY METHODS
    // ==========================================

    /**
     * Get isolated practice for a Foundation topic with optional practice type filtering.
     * Guarantees strict topic isolation: topics NEVER mix.
     */
    fun getFoundationPractice(
        topic: GrammarTopic,
        practiceType: PracticeType? = null
    ): List<SentenceBankItem> {
        val topicItems = allSentences.filter { it.topic == topic && it.section == GrammarSection.FOUNDATION }
        if (practiceType == null || practiceType == PracticeType.MIXED_FINAL_TEST) {
            return topicItems
        }
        return topicItems.filter { it.practiceTypes.contains(practiceType) }
    }

    /**
     * Slices the sentence bank according to any complex query filter.
     */
    fun filter(filter: SentenceFilter): List<SentenceBankItem> {
        return allSentences.filter { filter.matches(it) }
    }

    /**
     * Get all sentences for a specific Grammar Topic with optional practice type and level constraints.
     */
    fun getByTopic(
        topic: GrammarTopic,
        practiceType: PracticeType? = null,
        level: DifficultyLevel? = null
    ): List<SentenceBankItem> {
        return allSentences.filter { item ->
            item.topic == topic &&
                    (practiceType == null || item.practiceTypes.contains(practiceType)) &&
                    (level == null || item.level == level)
        }
    }

    /**
     * Get all sentences for an entire Section (e.g. Foundation, Core).
     */
    fun getBySection(
        section: GrammarSection,
        practiceType: PracticeType? = null,
        level: DifficultyLevel? = null
    ): List<SentenceBankItem> {
        return allSentences.filter { item ->
            item.section == section &&
                    (practiceType == null || item.practiceTypes.contains(practiceType)) &&
                    (level == null || item.level == level)
        }
    }

    /**
     * Get all sentences containing a specific tag.
     */
    fun getByTag(tag: String): List<SentenceBankItem> {
        return allSentences.filter { it.hasTag(tag) }
    }

    /**
     * Get all sentences matching multiple tags (either any or all).
     */
    fun getByTags(tags: Collection<String>, matchAll: Boolean = false): List<SentenceBankItem> {
        if (tags.isEmpty()) return allSentences
        return allSentences.filter { item ->
            if (matchAll) item.hasAllTags(tags) else item.hasAnyTag(tags)
        }
    }

    /**
     * Get all sentences supporting a specific practice type.
     */
    fun getByPracticeType(practiceType: PracticeType): List<SentenceBankItem> {
        return allSentences.filter { it.practiceTypes.contains(practiceType) }
    }

    /**
     * Get all sentences of a specific tense.
     */
    fun getByTense(tense: TenseCategory): List<SentenceBankItem> {
        return allSentences.filter { it.tense == tense }
    }

    /**
     * Randomly samples sentences with an optional filter.
     */
    fun getRandomSample(count: Int, filter: SentenceFilter? = null): List<SentenceBankItem> {
        val pool = if (filter != null) filter(filter) else allSentences
        return pool.shuffled().take(count)
    }

    /**
     * Returns sentence count grouped by topic.
     */
    fun getSentenceCountByTopic(): Map<GrammarTopic, Int> {
        return allSentences.groupBy { it.topic }.mapValues { it.value.size }
    }

    /**
     * Returns all unique tags present across all sentences.
     */
    fun getAllTags(): Set<String> {
        return allSentences.flatMap { it.tags }.toSet()
    }

    /**
     * Returns all unique tags present for a given topic.
     */
    fun getTagsForTopic(topic: GrammarTopic): Set<String> {
        return allSentences.filter { it.topic == topic }.flatMap { it.tags }.toSet()
    }

    /**
     * Returns all distinct topics currently represented in a section.
     */
    fun getTopicsForSection(section: GrammarSection): List<GrammarTopic> {
        return GrammarTopic.entries.filter { it.section == section }
    }
}
