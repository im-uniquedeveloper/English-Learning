package com.example.englishapp.data

/**
 * Comprehensive English + Odia (ଓଡ଼ିଆ) Bilingual Learning Engine.
 * 
 * Provides natural Odia script translations, definitions, explanations,
 * grammar rules, tips, helper texts, and notes for all sections of EnglishApp.
 * 
 * In Odia mode:
 * - Target English learning words, formulas, and example sentences stay in English.
 * - All meanings, definitions, translations, notes, tips, and explanations
 *   are presented in natural Odia script (ଓଡ଼ିଆ).
 * - Hinglish is completely eliminated.
 */
object OdiaTranslations {

    private val trimChars = charArrayOf('"', '\'', '“', '”', '’', '→', ' ', '•')

    /**
     * Translates explanations, headings, labels, tips, and notes into natural Odia bilingual format.
     */
    fun getBilingualOdia(english: String, hinglish: String = ""): String {
        val cleanEn = english.trim().trim { it in trimChars }
        val cleanHi = hinglish.trim().trim { it in trimChars }

        if (cleanEn.isBlank() && cleanHi.isBlank()) return ""

        // 1. Direct match in Foundation and Core domain catalogs
        OdiaFoundationTranslations.getBilingual(cleanEn, cleanHi)?.let { return it }
        OdiaCoreTranslations.getBilingual(cleanEn, cleanHi)?.let { return it }

        // 2. Direct dictionary match for English
        if (cleanEn.isNotBlank()) {
            EXACT_MAP[cleanEn]?.let { return it }
        }

        // 3. Direct dictionary match for Hinglish
        if (cleanHi.isNotBlank()) {
            EXACT_MAP[cleanHi]?.let { return it }
        }

        // 4. Case-insensitive search
        for ((k, v) in EXACT_MAP) {
            if ((cleanEn.isNotBlank() && k.equals(cleanEn, ignoreCase = true)) ||
                (cleanHi.isNotBlank() && k.equals(cleanHi, ignoreCase = true))
            ) {
                return v
            }
        }

        // 5. Smart Prefix Decomposition (e.g., "💡 Rule: ...", "Why: ...", "Spoken Tip: ...")
        handlePrefixes(cleanEn, cleanHi)?.let { return it }

        // 6. Dynamic translation with vocabulary replacements and Hinglish cleansing
        val source = if (cleanEn.isNotBlank()) cleanEn else cleanHi
        return sanitizeOdia(translateBilingual(source))
    }

    private fun handlePrefixes(cleanEn: String, cleanHi: String): String? {
        val prefixes = listOf(
            Triple("💡 Rule: ", "💡 niyam: ", "💡 ନିୟମ: "),
            Triple("💡 Tone: ", "💡 ton: ", "💡 ସ୍ୱର (Tone): "),
            Triple("💡 ", "💡 ", "💡 "),
            Triple("Why: ", "kaaran: ", "କାରଣ: "),
            Triple("Spoken Tip: ", "bolchal ki tip: ", "କଥାବାର୍ତ୍ତା ଟିପ୍ସ: "),
            Triple("💬 Natural Mini Dialogue: ", "💬 laiv batcheet: ", "💬 ଜୀବନ୍ତ କଥାବାର୍ତ୍ତା: "),
            Triple("Incorrect! Correct answer: ", "Galat! Sahi jawab: ", "ଭୁଲ୍! ସଠିକ୍ ଉତ୍ତର: "),
            Triple("Correct! ", "Sahi! ", "ସଠିକ୍! "),
            Triple("Review ", "galtiyan dekhen ", "ଭୁଲ୍ ଦେଖନ୍ତୁ ")
        )

        for ((enPre, hiPre, odiaPre) in prefixes) {
            if (cleanEn.startsWith(enPre, ignoreCase = true)) {
                val remainderEn = cleanEn.substring(enPre.length).trim()
                val remainderHi = if (cleanHi.startsWith(hiPre, ignoreCase = true)) {
                    cleanHi.substring(hiPre.length).trim()
                } else ""
                val inner = getBilingualOdia(remainderEn, remainderHi)
                return odiaPre + inner
            }
            if (cleanHi.startsWith(hiPre, ignoreCase = true)) {
                val remainderHi = cleanHi.substring(hiPre.length).trim()
                val inner = getBilingualOdia("", remainderHi)
                return odiaPre + inner
            }
        }

        // Dynamic Pattern: "Why '...' is correct:"
        val whyMatch = Regex("(?i)Why '(.*)' is correct:").find(cleanEn)
        if (whyMatch != null) {
            val opt = whyMatch.groupValues[1]
            return "ସଠିକ୍ ଉତ୍ତର '$opt' କାହିଁକି ଅଟେ:"
        }
        val whyMatchHi = Regex("(?i)sahi uttar '(.*)' kyon hai:").find(cleanHi)
        if (whyMatchHi != null) {
            val opt = whyMatchHi.groupValues[1]
            return "ସଠିକ୍ ଉତ୍ତର '$opt' କାହିଁକି ଅଟେ:"
        }

        // Dynamic Pattern: "Question X of Y"
        val qMatch = Regex("(?i)Question (\\d+) of (\\d+)").find(cleanEn)
        if (qMatch != null) {
            return "ପ୍ରଶ୍ନ ${qMatch.groupValues[1]} / ${qMatch.groupValues[2]}"
        }
        val qMatchHi = Regex("(?i)(?:Sawal|prashn) (\\d+) (?:of|/) (\\d+)").find(cleanHi)
        if (qMatchHi != null) {
            return "ପ୍ରଶ୍ନ ${qMatchHi.groupValues[1]} / ${qMatchHi.groupValues[2]}"
        }

        // Dynamic Pattern: "Progress: X / Y Answered"
        val pMatch = Regex("(?i)Progress: (\\d+) / (\\d+) Answered").find(cleanEn)
        if (pMatch != null) {
            return "ଅଗ୍ରଗତି: ${pMatch.groupValues[1]} / ${pMatch.groupValues[2]} ଉତ୍ତର ଦିଆଗଲା"
        }
        val pMatchHi = Regex("(?i)pragti: (\\d+) / (\\d+) uttar diye").find(cleanHi)
        if (pMatchHi != null) {
            return "ଅଗ୍ରଗତି: ${pMatchHi.groupValues[1]} / ${pMatchHi.groupValues[2]} ଉତ୍ତର ଦିଆଗଲା"
        }

        // Dynamic Pattern: "Fill all slots (X/Y)"
        val fMatch = Regex("(?i)Fill all slots \\((\\d+)/(\\d+)\\)").find(cleanEn)
        if (fMatch != null) {
            return "ସମସ୍ତ ଖାଲି ସ୍ଥାନ ପୂରଣ କରନ୍ତୁ (${fMatch.groupValues[1]}/${fMatch.groupValues[2]})"
        }
        val fMatchHi = Regex("(?i)Sabhi blanks bharein \\((\\d+)/(\\d+)\\)").find(cleanHi)
        if (fMatchHi != null) {
            return "ସମସ୍ତ ଖାଲି ସ୍ଥାନ ପୂରଣ କରନ୍ତୁ (${fMatchHi.groupValues[1]}/${fMatchHi.groupValues[2]})"
        }

        // Dynamic Pattern: "Review X Mistakes"
        val rMatch = Regex("(?i)Review (\\d+) Mistakes").find(cleanEn)
        if (rMatch != null) {
            return "${rMatch.groupValues[1]}ଟି ଭୁଲ୍ ଦେଖନ୍ତୁ (Review Mistakes)"
        }
        val rMatchHi = Regex("(?i)galtiyan dekhen \\((\\d+) Mistakes\\)").find(cleanHi)
        if (rMatchHi != null) {
            return "${rMatchHi.groupValues[1]}ଟି ଭୁଲ୍ ଦେଖନ୍ତୁ (Review Mistakes)"
        }

        return null
    }

    /**
     * Translates an English example sentence or phrase into natural Odia script (ଓଡ଼ିଆ).
     */
    fun getTranslation(english: String, hinglishFallback: String = ""): String {
        val cleanEn = english.trim().trim { it in trimChars }
        val cleanHi = hinglishFallback.trim().trim { it in trimChars }

        // 1. Check Foundation and Core domain sentence catalogs
        OdiaFoundationTranslations.getSentence(cleanEn, cleanHi)?.let { return it }
        OdiaCoreTranslations.getSentence(cleanEn, cleanHi)?.let { return it }

        if (cleanEn.isNotBlank()) {
            EXACT_SENTENCE_MAP[cleanEn]?.let { return it }
            for ((k, v) in EXACT_SENTENCE_MAP) {
                if (k.equals(cleanEn, ignoreCase = true)) return v
            }
        }

        if (cleanHi.isNotBlank()) {
            EXACT_SENTENCE_MAP[cleanHi]?.let { return it }
            EXACT_MAP[cleanHi]?.let { return it }
            for ((k, v) in EXACT_SENTENCE_MAP) {
                if (k.equals(cleanHi, ignoreCase = true)) return v
            }
            return sanitizeOdia(translateBilingual(cleanHi))
        }

        return getBilingualOdia(english, hinglishFallback)
    }

    fun getOdiaDefinition(english: String, hinglishFallback: String = ""): String {
        return getBilingualOdia(english, hinglishFallback)
    }

    fun getOdiaExplanation(english: String, hinglishFallback: String = ""): String {
        return getBilingualOdia(english, hinglishFallback)
    }

    fun getOdiaVowelEquiv(hindiVowel: String): String {
        var res = hindiVowel
        for ((h, o) in VOWEL_MAP) {
            res = res.replace(h, o)
        }
        return res
    }

    fun getOdiaSound(sound: String): String {
        var res = sound
        res = res.replace("स्वर", "ସ୍ୱର").replace("ध्वनि", "ଧ୍ୱନି").replace("व्यंजन", "ବ୍ୟଞ୍ଜନ")
        res = res.replace("vowel sound", "ସ୍ୱର ଧ୍ୱନି").replace("consonant sound", "ବ୍ୟଞ୍ଜନ ଧ୍ୱନି")
        return sanitizeOdia(res)
    }

    /**
     * Dynamic bilingual translation replacing Hinglish/English grammatical terms with natural Odia.
     */
    fun translateBilingual(sourceText: String): String {
        var text = sourceText

        // Check common multi-word phrases first
        for ((phrase, odiaPhrase) in COMMON_PHRASES) {
            if (text.contains(phrase, ignoreCase = true)) {
                text = text.replace(Regex("(?i)" + Regex.escape(phrase)), odiaPhrase)
            }
        }

        // Replace individual vocabulary words using proper regex word boundary
        for ((word, odiaWord) in VOCAB_MAP) {
            text = text.replace(Regex("(?i)\\b" + Regex.escape(word) + "\\b"), odiaWord)
        }

        return sanitizeOdia(text)
    }

    /**
     * Sanitizes any leftover Romanized Hinglish words into natural Odia script.
     */
    fun sanitizeOdia(input: String): String {
        var text = input
        for ((hiWord, odiaWord) in HINGLISH_CLEANUP_MAP) {
            text = text.replace(Regex("(?i)\\b" + Regex.escape(hiWord) + "\\b"), odiaWord)
        }
        return text
    }

    // -------------------------------------------------------------------------
    // Vowel Equivalence Map (Hindi -> Odia Script)
    // -------------------------------------------------------------------------
    private val VOWEL_MAP = listOf(
        "अ" to "ଅ", "आ" to "ଆ", "इ" to "ଇ", "ई" to "ଈ",
        "उ" to "ଉ", "ऊ" to "ଊ", "ए" to "ଏ", "ऐ" to "ଐ",
        "ओ" to "ଓ", "औ" to "ଔ", "अं" to "ଅଂ", "अः" to "ଅଃ"
    )

    // -------------------------------------------------------------------------
    // Strict Cleanup Map to eliminate any stray Hinglish from Odia mode
    // -------------------------------------------------------------------------
    private val HINGLISH_CLEANUP_MAP = listOf(
        "magar" to "କିନ୍ତୁ",
        "taki" to "ଯେପରିକି",
        "jab" to "ଯେତେବେଳେ",
        "jahan" to "ଯେଉଁଠାରେ",
        "wahan" to "ସେଠାରେ",
        "yahan" to "ଏଠାରେ",
        "kahan" to "କେଉଁଠାରେ",
        "kab" to "କେତେବେଳେ",
        "kaise" to "କିପରି",
        "kaisa" to "କିପରି",
        "kaisi" to "କିପରି",
        "kyon" to "କାହିଁକି",
        "kyun" to "କାହିଁକି",
        "kya" to "କ'ଣ",
        "kaun" to "କିଏ",
        "kise" to "କାହାକୁ",
        "kisko" to "କାହାକୁ",
        "kiska" to "କାହାର",
        "kiski" to "କାହାର",
        "kiske" to "କାହାର",
        "konsa" to "କେଉଁଟି",
        "kounsa" to "କେଉଁଟି",
        "kaunsa" to "କେଉଁଟି",
        "kitna" to "କେତେ",
        "kitni" to "କେତେ",
        "kitne" to "କେତେ",
        "hoon" to "ଅଟେ",
        "ho" to "ଅଟ",
        "honge" to "ହେବେ",
        "karti" to "କରେ",
        "karte" to "କରନ୍ତି",
        "karna" to "କରିବା",
        "raha" to "ରହିଛି",
        "rahi" to "ରହିଛି",
        "rahe" to "ରହିଛନ୍ତି",
        "anivary" to "ବାଧ୍ୟତାମୂଳକ",
        "bataiye" to "କୁହନ୍ତୁ",
        "chunana" to "ବାଛିବା",
        "khatam" to "ଶେଷ",
        "poora" to "ସମ୍ପୂର୍ଣ୍ଣ",
        "poori" to "ସମ୍ପୂର୍ଣ୍ଣ",
        "poore" to "ସମ୍ପୂର୍ଣ୍ଣ",
        "main" to "ମୁଁ",
        "hum" to "ଆମେ",
        "aap" to "ଆପଣ",
        "tum" to "ତୁମେ",
        "tu" to "ତୁ",
        "yeh" to "ଏହା",
        "woh" to "ସେ",
        "ve" to "ସେମାନେ",
        "unka" to "ତାଙ୍କର",
        "unki" to "ତାଙ୍କର",
        "unke" to "ତାଙ୍କର",
        "uska" to "ତାହାର",
        "uski" to "ତାହାର",
        "uske" to "ତାହାର",
        "apna" to "ନିଜର",
        "apni" to "ନିଜର",
        "apne" to "ନିଜର",
        "meri" to "ମୋର",
        "mera" to "ମୋର",
        "mere" to "ମୋର",
        "tumhara" to "ତୁମର",
        "tumhari" to "ତୁମର",
        "tumhare" to "ତୁମର",
        "hamara" to "ଆମର",
        "hamari" to "ଆମର",
        "hamare" to "ଆମର",
        "paas" to "ପାଖରେ",
        "saath" to "ସହିତ",
        "sath" to "ସହିତ",
        "bina" to "ବିନା",
        "upar" to "ଉପରେ",
        "neeche" to "ତଳେ",
        "aage" to "ଆଗରେ",
        "peeche" to "ପଛରେ",
        "andar" to "ଭିତରେ",
        "bahar" to "ବାହାରେ",
        "beech" to "ମଝିରେ",
        "daayein" to "ଡାହାଣ",
        "baayein" to "ବାମ",
        "roz" to "ପ୍ରତିଦିନ",
        "ab" to "ଏବେ",
        "abhi" to "ବର୍ତ୍ତମାନ",
        "aaj" to "ଆଜି",
        "parso" to "ପରଦିନ",
        "subah" to "ସକାଳ",
        "shaam" to "ସନ୍ଧ୍ୟା",
        "raat" to "ରାତି",
        "dopahar" to "ମଧ୍ୟାହ୍ନ",
        "pehle" to "ପୂର୍ବରୁ",
        "baad" to "ପରେ",
        "zyada" to "ଅଧିକ",
        "kam" to "କମ୍",
        "bohot" to "ବହୁତ",
        "bahut" to "ବହୁତ",
        "sirf" to "କେବଳ",
        "keval" to "କେବଳ",
        "to" to "ତେବେ",
        "vakya" to "ବାକ୍ୟ",
        "galti" to "ଭୁଲ୍",
        "bolchal ki tip" to "କଥାବାର୍ତ୍ତା ଟିପ୍ସ",
        "bolchal" to "କଥାବାର୍ତ୍ତା",
        "laiv batcheet" to "ଜୀବନ୍ତ କଥାବାର୍ତ୍ତା",
        "batcheet ki seekh" to "କଥାବାର୍ତ୍ତାର ଶିକ୍ଷା",
        "sahi uttar" to "ସଠିକ୍ ଉତ୍ତର",
        "galat jawab" to "ଭୁଲ୍ ଉତ୍ତର",
        "agla prashna" to "ପରବର୍ତ୍ତୀ ପ୍ରଶ୍ନ",
        "agla prashn" to "ପରବର୍ତ୍ତୀ ପ୍ରଶ୍ନ",
        "sabhi blanks bharein" to "ସମସ୍ତ ଖାଲି ସ୍ଥାନ ପୂରଣ କରନ୍ତୁ",
        "galtiyan dekhen" to "ଭୁଲଗୁଡ଼ିକ ଦେଖନ୍ତୁ",
        "galtiyan" to "ଭୁଲଗୁଡ଼ିକ",
        "aapka uttar" to "ଆପଣଙ୍କ ଉତ୍ତର",
        "aapka" to "ଆପଣଙ୍କ",
        "uttar ଦିଆଗଲା" to "ଉତ୍ତର ଦିଆଗଲା",
        "shandar! aapne" to "ଚମତ୍କାର! ଆପଣ",
        "shandar" to "ଚମତ୍କାର",
        "skor kiya" to "ସ୍କୋର କଲେ",
        "skor" to "ସ୍କୋର",
        "achha pryas" to "ଭଲ ପ୍ରୟାସ",
        "achha prayas" to "ଭଲ ପ୍ରୟାସ",
        "pryas" to "ପ୍ରୟାସ",
        "kyon hai" to "କାହିଁକି ଅଟେ",
        "kyun hai" to "କାହିଁକି ଅଟେ",
        "ke baad" to "ପରେ",
        "vaky seedha" to "ବାକ୍ୟ ସିଧା",
        "rehta hai" to "ରହେ",
        "rehta" to "ରହେ",
        "jaisa ulta nahi hota" to "ପରି ଓଲଟା ହୁଏ ନାହିଁ",
        "ulta" to "ଓଲଟା",
        "seedha" to "ସିଧା",
        "seekh" to "ଶିକ୍ଷା",
        "ton" to "ସ୍ୱର (Tone)",
        "kaaran" to "କାରଣ",
        "sawal" to "ପ୍ରଶ୍ନ",
        "prashn" to "ପ୍ରଶ୍ନ",
        "prashna" to "ପ୍ରଶ୍ନ",
        "blanks" to "ଖାଲି ସ୍ଥାନ",
        "bharein" to "ପୂରଣ କରନ୍ତୁ",
        "dekhen" to "ଦେଖନ୍ତୁ",
        "wartman" to "ବର୍ତ୍ତମାନ",
        "vartman" to "ବର୍ତ୍ତମାନ",
        "bhvishykal" to "ଭବିଷ୍ୟତ",
        "bhavishykal" to "ଭବିଷ୍ୟତ",

        "karta" to "କର୍ତ୍ତା",
        "kriya" to "କ୍ରିୟା",
        "karm" to "କର୍ମ",
        "sabhi" to "ସମସ୍ତ",
        "ke sath" to "ସହିତ",
        "ke saath" to "ସହିତ",
        "ke liye" to "ପାଇଁ",
        "ke baare mein" to "ବିଷୟରେ",
        "ke bare me" to "ବିଷୟରେ",
        "arth" to "ଅର୍ଥ",
        "matlab" to "ଅର୍ଥ",
        "matalab" to "ଅର୍ଥ",
        "yaad rakhein" to "ମନେ ରଖନ୍ତୁ",
        "yaad rakhe" to "ମନେ ରଖନ୍ତୁ",
        "dhyan dein" to "ଧ୍ୟାନ ଦିଅନ୍ତୁ",
        "hoga" to "ହେବ",
        "hogi" to "ହେବ",
        "hoge" to "ହେବେ",
        "hota hai" to "ହୋଇଥାଏ",
        "hoti hai" to "ହୋଇଥାଏ",
        "hote hain" to "ହୋଇଥାନ୍ତି",
        "nahi hota" to "ହୁଏ ନାହିଁ",
        "nahi hoti" to "ହୁଏ ନାହିଁ",
        "nahin hota" to "ହୁଏ ନାହିଁ",
        "padhein" to "ପଢ଼ନ୍ତୁ",
        "padhe" to "ପଢ଼ନ୍ତୁ",
        "seekhein" to "ଶିଖନ୍ତୁ",
        "seekhe" to "ଶିଖନ୍ତୁ",
        "karein" to "କରନ୍ତୁ",
        "karo" to "କରନ୍ତୁ",
        "kare" to "କରନ୍ତୁ",
        "chunein" to "ବାଛନ୍ତୁ",
        "chunen" to "ବାଛନ୍ତୁ",
        "chune" to "ବାଛନ୍ତୁ",
        "likhein" to "ଲେଖନ୍ତୁ",
        "likhe" to "ଲେଖନ୍ତୁ",
        "samjhein" to "ବୁଝନ୍ତୁ",
        "samjhe" to "ବୁଝନ୍ତୁ",
        "dekhein" to "ଦେଖନ୍ତୁ",
        "dekhe" to "ଦେଖନ୍ତୁ",
        "batayein" to "ଜଣାନ୍ତୁ",
        "bataye" to "ଜଣାନ୍ତୁ",
        "bhi" to "ମଧ୍ୟ",
        "lekin" to "କିନ୍ତୁ",
        "parantu" to "କିନ୍ତୁ",
        "kyunki" to "କାରଣ",
        "kyonki" to "କାରଣ",
        "isliye" to "ତେଣୁ",
        "agar" to "ଯଦି",
        "yadi" to "ଯଦି",
        "toh" to "ତେବେ",
        "tab" to "ତେବେ",
        "shuru" to "ଆରମ୍ଭ",
        "ant" to "ଶେଷ",
        "ଆରମ୍ଭ" to "ଆରମ୍ଭ",
        "vyakti" to "ବ୍ୟକ୍ତି",
        "vastu" to "ବସ୍ତୁ",
        "jagah" to "ସ୍ଥାନ",
        "sthan" to "ସ୍ଥାନ",
        "sthiti" to "ସ୍ଥିତି",
        "bhavna" to "ଅନୁଭୂତି",
        "rozmarra" to "ଦୈନନ୍ଦିନ",
        "rozana" to "ପ୍ରତିଦିନ",
        "daily" to "ଦୈନନ୍ଦିନ",
        "baatcheet" to "କଥାବାର୍ତ୍ତା",
        "batcheet" to "କଥାବାର୍ତ୍ତା",
        "sanvad" to "ସଂଳାପ",
        "sawal" to "ପ୍ରଶ୍ନ",
        "jawab" to "ଉତ୍ତର",
        "sahayak" to "ସହାୟକ",
        "mukhya" to "ମୁଖ୍ୟ",
        "prayog" to "ବ୍ୟବହାର",
        "istemaal" to "ବ୍ୟବହାର",
        "upayog" to "ବ୍ୟବହାର",
        "ka prayog" to "ର ବ୍ୟବହାର",
        "ka upyog" to "ର ବ୍ୟବହାର",
        "pahchan" to "ଚିହ୍ନଟ",
        "pehchan" to "ଚିହ୍ନଟ",
        "pahchanein" to "ଚିହ୍ନଟ କରନ୍ତୁ",
        "sahi" to "ସଠିକ୍",
        "galat" to "ଭୁଲ୍",
        "aasan" to "ସହଜ",
        "saral" to "ସରଳ",
        "kathin" to "କଠିନ",
        "mahatvapurna" to "ଗୁରୁତ୍ୱପୂର୍ଣ୍ଣ",
        "zaroori" to "ଜରୁରୀ",
        "udaharan" to "ଉଦାହରଣ",
        "niyam" to "ନିୟମ",
        "abhyas" to "ଅଭ୍ୟାସ",
        "prashn" to "ପ୍ରଶ୍ନ",
        "uttar" to "ଉତ୍ତର",
        "vaky" to "ବାକ୍ୟ",
        "shabd" to "ଶବ୍ଦ",
        "kal" to "କାଳ",
        "vartaman" to "ବର୍ତ୍ତମାନ",
        "bhootkal" to "ଅତୀତ",
        "bhavishyat" to "ଭବିଷ୍ୟତ",
        "aadesh" to "ଆଦେଶ",
        "nivedan" to "ଅନୁରୋଧ",
        "vinamr" to "ବିନମ୍ର",
        "sambandh" to "ସମ୍ପର୍କ",
        "disha" to "ଦିଗ",
        "samay" to "ସମୟ",
        "hamesha" to "ସର୍ବଦା",
        "kabhi" to "କେବେ",
        "nahin" to "ନାହିଁ",
        "nahi" to "ନାହିଁ",
        "sakte" to "ପାରିବେ",
        "sakta" to "ପାରିବେ",
        "sakti" to "ପାରିବେ",
        "chahiye" to "ଉଚିତ",
        "hai" to "ଅଟେ",
        "hain" to "ଅଟନ୍ତି",
        "tha" to "ଥିଲା",
        "the" to "ଥିଲେ",
        "thi" to "ଥିଲା",
        "aur" to "ଏବଂ",
        "ya" to "କିମ୍ବା",
        "par" to "ଉପରେ",
        "mein" to "ଭିତରେ",
        "me" to "ରେ",
        "se" to "ଠାରୁ / ରୁ",
        "ko" to "କୁ",
        "ka" to "ର",
        "ki" to "ର",
        "ke" to "ର"
    )

    // -------------------------------------------------------------------------
    // Common Multi-word Phrases
    // -------------------------------------------------------------------------
    private val COMMON_PHRASES = listOf(
        "Fill in the Blanks" to "ଖାଲି ସ୍ଥାନ ପୂରଣ କରନ୍ତୁ",
        "Fill in the Blank" to "ଖାଲି ସ୍ଥାନ ପୂରଣ କରନ୍ତୁ",
        "Choose Correct Sentence" to "ସଠିକ୍ ବାକ୍ୟ ବାଛନ୍ତୁ",
        "Choose the Right Answer" to "ସଠିକ୍ ଉତ୍ତର ବାଛନ୍ତୁ",
        "Choose the correct option" to "ସଠିକ୍ ବିକଳ୍ପ ବାଛନ୍ତୁ",
        "Choose the correct answer" to "ସଠିକ୍ ଉତ୍ତର ବାଛନ୍ତୁ",
        "Real-Life Examples" to "ଦୈନନ୍ଦିନ ଜୀବନର ଉଦାହରଣ",
        "Real-Life Scenarios" to "ବାସ୍ତବିକ ପରିସ୍ଥିତି ଏବଂ ସଂଳାପ",
        "Practice Questions" to "ଅଭ୍ୟାସ ପ୍ରଶ୍ନ (Practice Quiz)",
        "Notes & Rules" to "ନିୟମ ଏବଂ Notes",
        "Notes & Core Rules" to "ନିୟମ ଏବଂ ମୁଖ୍ୟ Rules",
        "Notes & Patterns" to "ନିୟମ ଏବଂ Patterns",
        "Common Mistakes" to "ସାଧାରଣ ଭୁଲ୍ (Common Mistakes)",
        "Spoken Tip" to "ସ୍ପୋକେନ୍ ଟିପ୍ସ (Spoken Tip)",
        "Quick Summary" to "ଶୀଘ୍ର ସାରାଂଶ (Quick Summary)",
        "Sentence Structure" to "ବାକ୍ୟ ଗଠନ (Sentence Structure)",
        "Parts of Speech" to "ପଦ ପ୍ରକାର (Parts of Speech)",
        "Subject-Verb Agreement" to "କର୍ତ୍ତା ଏବଂ କ୍ରିୟାର ତାଳମେଳ (Subject-Verb Agreement)",
        "WH-Questions" to "WH-ପ୍ରଶ୍ନ (WH-Questions)",
        "Mini Dialogues" to "ଛୋଟ କଥାବାର୍ତ୍ତା (Mini Dialogues)",
        "Spot the Error" to "ଭୁଲ୍ ଚିହ୍ନଟ କରନ୍ତୁ (Spot the Error)",
        "Natural Choice" to "ସ୍ଵାଭାବିକ ବିକଳ୍ପ (Natural Choice)",
        "Your Learning Progress" to "ଆପଣଙ୍କ ଶିକ୍ଷଣ ଅଗ୍ରଗତି",
        "Tap to learn" to "ଶିଖିବା ପାଇଁ କ୍ଲିକ୍ କରନ୍ତୁ",
        "Tap to practice" to "ଅଭ୍ୟାସ ପାଇଁ କ୍ଲିକ୍ କରନ୍ତୁ",
        "Please enter your name" to "ଦୟାକରି ଆପଣଙ୍କ ନାମ ଲେଖନ୍ତୁ",
        "Let's get started" to "ଆସନ୍ତୁ ଆରମ୍ଭ କରିବା",
        "Master All 12 Tenses" to "ସମସ୍ତ ୧୨ଟି Tenses ଶିଖନ୍ତୁ",
        "11 Core Modals" to "୧୧ଟି ମୁଖ୍ୟ Modals",
        "9 Core WH-Words" to "୯ଟି ମୁଖ୍ୟ WH-ଶବ୍ଦ",
        "8 Core Topics" to "୮ଟି ମୁଖ୍ୟ ବିଷୟ",
        "6 Core Topics" to "୬ଟି ମୁଖ୍ୟ ବିଷୟ",
        "Review Mistakes" to "ଭୁଲ୍ ପୁନରାବଲୋକନ କରନ୍ତୁ",
        "Quiz Completed" to "କ୍ୱିଜ୍ ସମାପ୍ତ ହେଲା!",
        "Restart Quiz" to "କ୍ୱିଜ୍ ପୁନର୍ବାର ଆରମ୍ଭ କରନ୍ତୁ",
        "Next Question" to "ପରବର୍ତ୍ତୀ ପ୍ରଶ୍ନ",
        "Previous Question" to "ପୂର୍ବ ପ୍ରଶ୍ନ",
        "Submit Answer" to "ଉତ୍ତର ଦାଖଲ କରନ୍ତୁ",
        "Try Again" to "ପୁନର୍ବାର ଚେଷ୍ଟା କରନ୍ତୁ",
        "Review Sentences" to "ବାକ୍ୟଗୁଡ଼ିକ ଦେଖନ୍ତୁ",
        "Go Back" to "ଫେରି ଯାଆନ୍ତୁ",
        "Take Practice Quiz" to "ଅଭ୍ୟାସ କ୍ୱିଜ୍ ଦିଅନ୍ତୁ",
        "Review All Examples" to "ସମସ୍ତ ଉଦାହରଣ ଦେଖନ୍ତୁ",
        "Back to Home" to "ହୋମ୍ କୁ ଫେରନ୍ତୁ"
    )

    // -------------------------------------------------------------------------
    // Word Level Replacements
    // -------------------------------------------------------------------------
    private val VOCAB_MAP = listOf(
        "namaste" to "ନମସ୍କାର",
        "swagat" to "ସ୍ୱାଗତ",
        "vyakaran" to "ବ୍ୟାକରଣ",
        "buniyadee" to "ମୌଳିକ (Foundation)",
        "niyam" to "ନିୟମ (Rule)",
        "udaharan" to "ଉଦାହରଣ (Example)",
        "abhyas" to "ଅଭ୍ୟାସ (Practice)",
        "prashn" to "ପ୍ରଶ୍ନ (Question)",
        "uttar" to "ଉତ୍ତର (Answer)",
        "vaky" to "ବାକ୍ୟ (Sentence)",
        "shabd" to "ଶବ୍ଦ (Word)",
        "arth" to "ଅର୍ଥ (Meaning)",
        "karta" to "କର୍ତ୍ତା (Subject)",
        "kriya" to "କ୍ରିୟା (Verb)",
        "karm" to "କର୍ମ (Object)",
        "kal" to "କାଳ (Tense)",
        "vartaman" to "ବର୍ତ୍ତମାନ (Present)",
        "bhootkal" to "ଅତୀତ (Past)",
        "bhavishyat" to "ଭବିଷ୍ୟତ (Future)",
        "aadesh" to "ଆଦେଶ (Command)",
        "nivedan" to "ଅନୁରୋଧ (Request)",
        "vinamr" to "ବିନମ୍ର (Polite)",
        "sanvad" to "ସଂଳାପ (Dialogue)",
        "batcheet" to "କଥାବାର୍ତ୍ତା (Conversation)",
        "rozmarra" to "ଦୈନନ୍ଦିନ (Daily)",
        "vastvik" to "ବାସ୍ତବିକ (Real-life)",
        "sahi" to "ସଠିକ୍ (Correct)",
        "galat" to "ଭୁଲ୍ (Incorrect)",
        "sthiti" to "ସ୍ଥିତି (Situation/State)",
        "sthan" to "ସ୍ଥାନ (Place)",
        "samay" to "ସମୟ (Time)",
        "disha" to "ଦିଗ (Direction)",
        "parichay" to "ପରିଚୟ (Identity)",
        "sambandh" to "ସମ୍ବନ୍ଧ (Relation)",
        "ଆରମ୍ଭ" to "ଆରମ୍ଭ (Start)",
        "karo" to "କରନ୍ତୁ",
        "karein" to "କରନ୍ତୁ",
        "padhein" to "ପଢ଼ନ୍ତୁ",
        "seekhein" to "ଶିଖନ୍ତୁ",
        "chunein" to "ବାଛନ୍ତୁ",
        "chunen" to "ବାଛନ୍ତୁ",
        "bharen" to "ପୂରଣ କରନ୍ତୁ",
        "bhrein" to "ପୂରଣ କରନ୍ତୁ",
        "pahchanen" to "ଚିହ୍ନଟ କରନ୍ତୁ",
        "badlen" to "ପରିବର୍ତ୍ତନ କରନ୍ତୁ",
        "samjhein" to "ବୁଝନ୍ତୁ",
        "dhyan" to "ଧ୍ୟାନ (Focus)",
        "yaad" to "ମନେ (Remember)",
        "rakhein" to "ରଖନ୍ତୁ",
        "hamesha" to "ସର୍ବଦା (Always)",
        "kabhi" to "କେବେ",
        "nahin" to "ନାହିଁ",
        "sakte" to "ପାରିବେ",
        "chahiye" to "ଉଚିତ",
        "hoga" to "ହେବ",
        "hai" to "ଅଟେ",
        "hain" to "ଅଟନ୍ତି",
        "tha" to "ଥିଲା",
        "the" to "ଥିଲେ",
        "thi" to "ଥିଲା",
        "aur" to "ଏବଂ (and)",
        "ya" to "କିମ୍ବା (or)",
        "lekin" to "କିନ୍ତୁ (but)",
        "kyunki" to "କାରଣ (because)",
        "isliye" to "ତେଣୁ (so)",
        "agar" to "ଯଦି (if)",
        "toh" to "ତେବେ (then)",
        "par" to "ଉପରେ (on/at)",
        "mein" to "ରେ (in)",
        "se" to "ରୁ (from)",
        "ko" to "କୁ (to)",
        "ka" to "ର",
        "ki" to "ର",
        "ke" to "ର",
        "Main" to "ମୁଁ (I)",
        "Aap" to "ଆପଣ (You)",
        "Tum" to "ତୁମେ (You)",
        "Woh" to "ସେ (He/She)",
        "Hum" to "ଆମେ (We)",
        "Ve" to "ସେମାନେ (They)",
        "Yeh" to "ଏହା (This/It)"
    )

    // -------------------------------------------------------------------------
    // Exact UI Headers, Titles, Badges, Explanations, Rules & Notes
    // -------------------------------------------------------------------------
    private val EXACT_MAP: Map<String, String> = mapOf(
        // Home & Navigation
        "Namaste," to "ନମସ୍କାର,",
        "Welcome," to "ସ୍ୱାଗତ,",
        "Welcome" to "ସ୍ୱାଗତ",
        "Hello," to "ନମସ୍କାର,",
        "Home" to "ହୋମ୍",
        "Grammar" to "ବ୍ୟାକରଣ",
        "Spoken" to "ସ୍ପୋକେନ୍",
        "Practice" to "ଅଭ୍ୟାସ",
        "Daily Notes" to "ଦୈନନ୍ଦିନ ନୋଟ୍ସ",
        "Grammar Hub" to "ବ୍ୟାକରଣ କେନ୍ଦ୍ର (Grammar Hub)",
        "Complete Modules" to "ସମସ୍ତ ବ୍ୟାକରଣ ମଡ୍ୟୁଲ୍",
        "Complete Grammar Modules" to "ସମସ୍ତ ବ୍ୟାକରଣ ମଡ୍ୟୁଲ୍",
        "Structured English Learning" to "ଶୃଙ୍ଖଳିତ ଇଂରାଜୀ ଶିକ୍ଷା",
        "Foundation" to "ମୌଳିକ ବ୍ୟାକରଣ (Foundation)",
        "Core" to "ମୁଖ୍ୟ ବ୍ୟାକରଣ (Core)",
        "Basic-Advanced" to "ମୌଳିକ-ଉନ୍ନତ (Basic-Advanced)",
        "Foundation • 6 Topics" to "Foundation • ୬ଟି ମୌଳିକ ବିଷୟ",
        "Core • 7 Topics" to "Core • ୭ଟି ମୁଖ୍ୟ ବିଷୟ",
        "Basic-Advanced • 10 Topics" to "Basic-Advanced • ୧୦ଟି ଉନ୍ନତ ବିଷୟ",
        "Available • Ready" to "ଉପଲବ୍ଧ • ପ୍ରସ୍ତୁତ",
        "Ready • shuroo karein" to "ଉପଲବ୍ଧ • ଆରମ୍ଭ କରନ୍ତୁ",
        "Ready to start" to "ଆରମ୍ଭ ପାଇଁ ପ୍ରସ୍ତୁତ",
        "Start karein" to "ଆରମ୍ଭ କରନ୍ତୁ",
        "Ready" to "ପ୍ରସ୍ତୁତ",
        "Done ✓" to "ସମ୍ପୂର୍ଣ୍ଣ ✓",
        "Completed" to "ସମ୍ପୂର୍ଣ୍ଣ ହୋଇଛି",
        "Mark Done" to "ସମାପ୍ତ କରନ୍ତୁ",
        "Mark as Done" to "ସମାପ୍ତ ବୋଲି ଚିହ୍ନଟ କରନ୍ତୁ",
        "View Tip" to "ଟିପ୍ସ ଦେଖନ୍ତୁ",
        "Hide Tip" to "ଟିପ୍ସ ଲୁଚାନ୍ତୁ",
        "Continue" to "ଆଗକୁ ବଢ଼ନ୍ତୁ",
        "Continue Learning" to "ଶିକ୍ଷା ଜାରି ରଖନ୍ତୁ",
        "Aapki Padhai Jari Rakhein" to "ଆପଣଙ୍କ ଶିକ୍ଷା ଜାରି ରଖନ୍ତୁ",
        "Resume Topic" to "ଶିକ୍ଷା ଜାରି ରଖନ୍ତୁ",
        "Resume (Jari Rakhein)" to "ଶିକ୍ଷା ଜାରି ରଖନ୍ତୁ",
        "Resume" to "ଶିକ୍ଷା ଜାରି ରଖନ୍ତୁ",
        "Quick Access" to "ଶୀଘ୍ର ପ୍ରବେଶ (Quick Access)",
        "Quick Access (Jaldi Pahunchein)" to "ଶୀଘ୍ର ପ୍ରବେଶ (Quick Access)",
        "Today's Practice" to "ଆଜିର ଅଭ୍ୟାସ (Today's Practice)",
        "Aaj Ki Practice" to "ଆଜିର ଅଭ୍ୟାସ (Today's Practice)",
        "Daily Short Task" to "ଦୈନନ୍ଦିନ ଛୋଟ ଅଭ୍ୟାସ",
        "Ready to practice your English today?" to "ଆଜି ଇଂରାଜୀ ଅଭ୍ୟାସ କରିବା ପାଇଁ ପ୍ରସ୍ତୁତ ତ?",
        "Aaj aap kya seekhna chahte hain?" to "ଆଜି ଆପଣ କଣ ଶିଖିବାକୁ ଚାହାନ୍ତି?",
        "Resume right where you left off in your grammar journey." to "ଆପଣଙ୍କର ଶେଷ ଅଧ୍ୟାୟରୁ ପୁଣି ଶିକ୍ଷା ଜାରି ରଖନ୍ତୁ।",
        "Pichhla topic jahan chhoda tha, wahin se shuroo karein." to "ଆପଣଙ୍କର ଶେଷ ଅଧ୍ୟାୟରୁ ପୁଣି ଶିକ୍ଷା ଜାରି ରଖନ୍ତୁ।",
        "Task: Translate and speak this sentence in English:" to "କାର୍ଯ୍ୟ: ଏହି ବାକ୍ୟକୁ ଇଂରାଜୀରେ କୁହନ୍ତୁ ଏବଂ ବୁଝନ୍ତୁ:",
        "Task: Is vakya ko English mein bole aur samjhein:" to "କାର୍ଯ୍ୟ: ଏହି ବାକ୍ୟକୁ ଇଂରାଜୀରେ କୁହନ୍ତୁ ଏବଂ ବୁଝନ୍ତୁ:",
        "Sentence Breakdown" to "ବାକ୍ୟ ଗଠନ ବିଶ୍ଳେଷଣ",
        "Structure Note" to "ଗଠନ ନିୟମ",
        "Rules & Hub" to "ନିୟମ ଓ ଅଧ୍ୟାୟ",
        "Niyam & Rules" to "ନିୟମ ଓ ଅଧ୍ୟାୟ",
        "Speaking Flow" to "କଥାବାର୍ତ୍ତା ଅଭ୍ୟାସ",
        "Bolne Ka Abhyas" to "କଥାବାର୍ତ୍ତା ଅଭ୍ୟାସ",
        "Quizzes & Drills" to "କ୍ୱିଜ୍ ଓ ପ୍ରଶ୍ନୋତ୍ତର",
        "Quiz & Questions" to "କ୍ୱିଜ୍ ଓ ପ୍ରଶ୍ନୋତ୍ତର",
        "Saved Notes" to "ସଂରକ୍ଷିତ ନୋଟ୍ସ",
        "Apne Notes" to "ସଂରକ୍ଷିତ ନୋଟ୍ସ",
        "Let's get started" to "ଆସନ୍ତୁ ଆରମ୍ଭ କରିବା",
        "Aapka Shubh Naam?" to "ଆପଣଙ୍କ ଶୁଭ ନାମ?",
        "Enter your name" to "ଆପଣଙ୍କ ନାମ ଲେଖନ୍ତୁ",
        "Apna naam likhein" to "ଆପଣଙ୍କ ନାମ ଲେଖନ୍ତୁ",
        "Please enter your name to continue." to "ଦୟାକରି ଆଗକୁ ବଢ଼ିବା ପାଇଁ ଆପଣଙ୍କ ନାମ ଲେଖନ୍ତୁ।",
        "Kripya aage badhne ke liye apna naam likhein." to "ଦୟାକରି ଆଗକୁ ବଢ଼ିବା ପାଇଁ ଆପଣଙ୍କ ନାମ ଲେଖନ୍ତୁ।",
        "Sentences & 4 Core Types" to "ବାକ୍ୟ ଏବଂ ଏହାର ୪ଟି ମୁଖ୍ୟ ପ୍ରକାର",
        "The 8 Parts of Speech" to "୮ଟି ପଦ ପ୍ରକରଣ (Parts of Speech)",
        "shabd-bhed (The 8 Parts of Speech)" to "୮ଟି ପଦ ପ୍ରକରଣ (Parts of Speech)",
        "Present, Past & Future Be Verbs" to "ବର୍ତ୍ତମାନ, ଅତୀତ ଓ ଭବିଷ୍ୟତ Be Verbs",
        "Actions, Habits & Auxiliary Do" to "କାର୍ଯ୍ୟ, ଅଭ୍ୟାସ ଓ ସହାୟକ Do Verbs",
        "Possession, Relations & Experience" to "ଅଧିକାର, ସମ୍ପର୍କ ଓ ଅନୁଭୂତି Have Verbs",
        "Understand what a sentence is and master the 4 core sentence types with everyday examples." to "ବାକ୍ୟ କଣ ଜାଣନ୍ତୁ ଏବଂ ଦୈନନ୍ଦିନ ଉଦାହରଣ ସହିତ ୪ଟି ମୁଖ୍ୟ ବାକ୍ୟ ପ୍ରକାର ଶିଖନ୍ତୁ।",
        "Master all 8 parts of speech with interactive cards, vocabulary lists, and 80 curated real-life sentences." to "୮ଟି ପଦ ପ୍ରକରଣ, ଶବ୍ଦକୋଷ ଏବଂ ୮୦ଟି ବାସ୍ତବିକ ବାକ୍ୟ ସହିତ ସମ୍ପୂର୍ଣ୍ଣ ଶିଖନ୍ତୁ।",
        "Master identity, state, condition, and location across present (am/is/are), past (was/were), and future (will be)." to "ବର୍ତ୍ତମାନ (am/is/are), ଅତୀତ (was/were) ଏବଂ ଭବିଷ୍ୟତ (will be) ର ବ୍ୟବହାର ଶିଖନ୍ତୁ।",
        "Master actions, habits, routines, negative statements, question formations, and emphatic sentences." to "ନିୟମିତ କାର୍ଯ୍ୟ, ଅଭ୍ୟାସ, ନାସ୍ତିସୂଚକ ବାକ୍ୟ ଏବଂ ପ୍ରଶ୍ନ ଗଠନ ଶିଖନ୍ତୁ।",
        "Express possession, ownership, relationships, health, and experiences in present, past, and future." to "ମାଲିକାନା, ସମ୍ପର୍କ, ସ୍ୱାସ୍ଥ୍ୟ ଏବଂ ଅନୁଭୂତି ପ୍ରକାଶ କରିବା ଶିଖନ୍ତୁ।",
        "Sentence Structure" to "ବାକ୍ୟ ଗଠନ (Sentence Structure)",
        "Parts of Speech" to "ପଦ ପ୍ରକରଣ (Parts of Speech)",
        "Be Verb" to "Be Verb (ହେବା କ୍ରିୟା)",
        "Do Verb" to "Do Verb (କରିବା କ୍ରିୟା)",
        "Have Verb" to "Have Verb (ପାଖରେ ଥିବା କ୍ରିୟା)",
        "Subject-Verb Agreement" to "କର୍ତ୍ତା-କ୍ରିୟା ତାଳମେଳ (Subject-Verb Agreement)",
        "Tenses" to "କାଳ (Tenses)",
        "Modals" to "ମୋଡାଲ୍ସ (Modals)",
        "WH-Questions" to "ପ୍ରଶ୍ନବାଚକ ଶବ୍ଦ (WH-Questions)",
        "Articles" to "ଆର୍ଟିକିଲ୍ସ (Articles: A, An, The)",
        "Prepositions" to "ସମ୍ବନ୍ଧସୂଚକ ଅବ୍ୟୟ (Prepositions)",
        "Conjunctions" to "ସଂଯୋଜକ ଅବ୍ୟୟ (Conjunctions)",
        "Imperatives & Requests" to "ଆଦେଶ ଓ ଅନୁରୋଧ (Imperatives)",
        "Open Topic" to "ଅଧ୍ୟାୟ ଖୋଲନ୍ତୁ",
        "Topic padhein" to "ଅଧ୍ୟାୟ ପଢ଼ନ୍ତୁ",
        "Back to Grammar" to "ବ୍ୟାକରଣକୁ ଫେରନ୍ତୁ",
        "Back" to "ପଛକୁ ଫେରନ୍ତୁ",
        "Score" to "ସ୍କୋର",
        "Score:" to "ସ୍କୋର:",
        "Grammar Foundations & Rules" to "ମୌଳିକ ବ୍ୟାକରଣ ନିୟମାବଳୀ",
        "buniyadee vyakaran (Core Building Blocks)" to "ମୌଳିକ ବ୍ୟାକରଣ (Core Building Blocks)",
        "The essential building blocks of English: master sentence structure, parts of speech, auxiliary verbs (be, do, have), and subject-verb agreement." to "ଇଂରାଜୀର ଅତ୍ୟାବଶ୍ୟକ ମୂଳଦୁଆ: ବାକ୍ୟ ଗଠନ, ପଦ ପ୍ରକରଣ, କ୍ରିୟାପଦ (be, do, have) ଏବଂ କର୍ତ୍ତା-କ୍ରିୟା ସମ୍ବନ୍ଧ ଶିଖନ୍ତୁ।",
        "English bolne aur likhne ki buniyad! Sentence Structure, Parts of Speech, Helping Verbs (Be, Do, Have) aur Subject-Verb Agreement ke sabhi niyam aur practice yahan seekhein." to "ଇଂରାଜୀର ଅତ୍ୟାବଶ୍ୟକ ମୂଳଦୁଆ: ବାକ୍ୟ ଗଠନ, ପଦ ପ୍ରକରଣ, କ୍ରିୟାପଦ (be, do, have) ଏବଂ କର୍ତ୍ତା-କ୍ରିୟା ସମ୍ବନ୍ଧ ଶିଖନ୍ତୁ।",
        "Tenses, Modals, Articles, Prepositions & more" to "Tenses, Modals, Articles, Prepositions ଓ ଅନ୍ୟାନ୍ୟ",
        "Master Tenses, Modals, WH-Questions, Articles, Prepositions, Conjunctions, and Imperatives with rules, examples, and practice." to "ନିୟମ, ଉଦାହରଣ ଏବଂ ଅଭ୍ୟାସ ସହିତ Tenses, Modals, WH-Questions, Articles, Prepositions, Conjunctions ଏବଂ Imperatives ଶିଖନ୍ତୁ।",
        "Tenses, Modals, WH-Questions, Articles, Prepositions, Conjunctions aur Imperatives ke 7 core topics ke niyam aur structures." to "ନିୟମ, ଉଦାହରଣ ଏବଂ ଅଭ୍ୟାସ ସହିତ Tenses, Modals, WH-Questions, Articles, Prepositions, Conjunctions ଏବଂ Imperatives ଶିଖନ୍ତୁ।",
        "10 Topics for Natural & Fluent Speaking" to "ସ୍ୱାଭାବିକ ଓ ସ୍ପଷ୍ଟ କହିବା ପାଇଁ ୧୦ଟି ବିଷୟ",
        "Comparatives, Conditionals, Passive & more" to "Comparatives, Conditionals, Passive ଓ ଅନ୍ୟାନ୍ୟ",
        "Master 10 essential topics: Comparatives, Adverbs, Gerunds & Infinitives, Conditionals, Relative Clauses, Question Tags, Passive Voice, Reported Speech, Phrasal Verbs, and Spoken Patterns." to "୧୦ଟି ଜରୁରୀ ବିଷୟ: Comparatives, Adverbs, Gerunds & Infinitives, Conditionals, Relative Clauses, Question Tags, Passive Voice, Reported Speech, Phrasal Verbs ଏବଂ Spoken Patterns ଶିଖନ୍ତୁ।",
        "Comparatives & Superlatives, Adverbs, Gerunds & Infinitives, Conditionals, Relative Clauses, Question Tags, Passive Voice, Reported Speech, Phrasal Verbs aur Spoken Patterns ke 10 intermediate topics." to "୧୦ଟି ଜରୁରୀ ବିଷୟ: Comparatives, Adverbs, Gerunds & Infinitives, Conditionals, Relative Clauses, Question Tags, Passive Voice, Reported Speech, Phrasal Verbs ଏବଂ Spoken Patterns ଶିଖନ୍ତୁ।",
        "Master the 6 foundation topics below. Tap any topic to explore its structured Notes, Real-Life Examples, and Practice." to "ତଳେ ଥିବା ୬ଟି ମୌଳିକ ବିଷୟ ଶିଖନ୍ତୁ। ପ୍ରତ୍ୟେକ ବିଷୟର ନୋଟ୍ସ, ବାସ୍ତବିକ ଉଦାହରଣ ଏବଂ ଅଭ୍ୟାସ ଦେଖନ୍ତୁ।",
        "Niche gaye 6 buniyadi topics ko ek-ek karke padhein. Har topic ke andar Notes, Udaharan aur Practice questions milenge." to "ତଳେ ଥିବା ୬ଟି ମୌଳିକ ବିଷୟ ଶିଖନ୍ତୁ। ପ୍ରତ୍ୟେକ ବିଷୟର ନୋଟ୍ସ, ବାସ୍ତବିକ ଉଦାହରଣ ଏବଂ ଅଭ୍ୟାସ ଦେଖନ୍ତୁ।",
        "Niche diye gaye 6 buniyadi topics ko ek-ek karke padhein. Har topic ke andar Notes, Udaharan aur Practice questions milenge." to "ତଳେ ଥିବା ୬ଟି ମୌଳିକ ବିଷୟ ଶିଖନ୍ତୁ। ପ୍ରତ୍ୟେକ ବିଷୟର ନୋଟ୍ସ, ବାସ୍ତବିକ ଉଦାହରଣ ଏବଂ ଅଭ୍ୟାସ ଦେଖନ୍ତୁ।",
        "Foundation Topics (6 Topics)" to "Foundation Topics (୬ଟି ମୌଳିକ ବିଷୟ)",
        "Core Topics (7 Topics)" to "Core Topics (୭ଟି ମୁଖ୍ୟ ବିଷୟ)",
        "Basic-Advanced Topics (10 Topics)" to "Basic-Advanced Topics (୧୦ଟି ଉନ୍ନତ ବିଷୟ)",
        "Foundation Grammar" to "Foundation Grammar (ମୌଳିକ ବ୍ୟାକରଣ)",
        "Aapki Seekh Ki Progress" to "ଆପଣଙ୍କ ଶିକ୍ଷଣ ଅଗ୍ରଗତି (Your Learning Progress)",
        "Your Learning Progress" to "ଆପଣଙ୍କ ଶିକ୍ଷଣ ଅଗ୍ରଗତି (Your Learning Progress)",
        "Foundation (buniyadee vyakaran)" to "Foundation (ମୌଳିକ ବ୍ୟାକରଣ)",
        "Foundation English" to "Foundation English (ମୌଳିକ ଇଂରାଜୀ)",
        "Core English Grammar" to "Core Grammar (ମୁଖ୍ୟ ବ୍ୟାକରଣ)",
        "Grammar (vyakaran)" to "Grammar (ମୁଖ୍ୟ ବ୍ୟାକରଣ)",
        "Core Building Blocks" to "ମୁଖ୍ୟ ଶିକ୍ଷଣ ବିଷୟ (Core Blocks)",
        "Foundation Topics (6 vishay)" to "Foundation Topics (୬ଟି ମୌଳିକ ବିଷୟ)",
        "Core Grammar Topics (8 vishay)" to "Core Grammar Topics (୮ଟି ମୁଖ୍ୟ ବିଷୟ)",
        "6 Core Topics • Chunein aur padhein" to "୬ଟି ମୌଳିକ ବିଷୟ • ବାଛି ପଢ଼ନ୍ତୁ",
        "6 Core Topics • Tap to learn" to "୬ଟି ମୌଳିକ ବିଷୟ • ଶିଖିବା ପାଇଁ କ୍ଲିକ୍ କରନ୍ତୁ",
        "8 Core Topics • Tap to learn" to "୮ଟି ମୁଖ୍ୟ ବିଷୟ • ଶିଖିବା ପାଇଁ କ୍ଲିକ୍ କରନ୍ତୁ",
        "Topic 01 • vaky aur Uske 4 prkar" to "Topic 01 • ବାକ୍ୟ ଏବଂ ଏହାର ୪ଟି ପ୍ରକାର",
        "Topic 02 • 8 Parts of Speech" to "Topic 02 • ୮ଟି Parts of Speech (ପଦ ପ୍ରକାର)",
        "Topic 03 • Be Verbs (am, is, are, was, were)" to "Topic 03 • Be Verbs (Am, Is, Are, Was, Were)",
        "Topic 04 • Do Verbs (do, does, did)" to "Topic 04 • Do Verbs (Do, Does, Did)",
        "Topic 05 • Have Verbs (have, has, had)" to "Topic 05 • Have Verbs (Have, Has, Had)",
        "Topic 06 • Subject-Verb Agreement" to "Topic 06 • Subject-Verb Agreement (କର୍ତ୍ତା-କ୍ରିୟା ତାଳମେଳ)",
        "Topic 01 • Tenses (12 Kal ke Formats)" to "Topic 01 • Tenses (୧୨ଟି କାଳ ରୂପ)",
        "Topic 02 • Modals (Can, Could, Should, Must...)" to "Topic 02 • Modals (Can, Could, Should, Must...)",
        "Topic 03 • WH-Questions (Sawal Puchhna)" to "Topic 03 • WH-Questions (ପ୍ରଶ୍ନ ପଚାରିବା ଶିଖନ୍ତୁ)",
        "Topic 04 • Articles (A, An, The)" to "Topic 04 • Articles (A, An, ଥିଲେ ର ନିୟମ)",
        "Topic 05 • Prepositions (In, On, At, Under...)" to "Topic 05 • Prepositions (ସମ୍ବନ୍ଧସୂଚକ ଅବ୍ୟୟ)",
        "Topic 06 • Conjunctions (And, But, Because...)" to "Topic 06 • Conjunctions (ସଂଯୋଜକ ଶବ୍ଦ)",
        "Topic 07 • Imperatives & Requests" to "Topic 07 • Imperatives & Requests (ଆଦେଶ ଓ ଅନୁରୋଧ)",

        // Onboarding
        "Welcome to Spoken English" to "Spoken English ଶିକ୍ଷାରେ ଆପଣଙ୍କୁ ସ୍ୱାଗତ!",
        "Spoken English me Swagat Hai!" to "Spoken English ଶିକ୍ଷାରେ ଆପଣଙ୍କୁ ସ୍ୱାଗତ!",
        "Learn step-by-step with zero tension" to "କୌଣସି ଚାପ ନ ନେଇ ସହଜରେ ଇଂରାଜୀ ଶିଖନ୍ତୁ।",
        "Bina tension ke aasan bhasha me English seekhein" to "କୌଣସି ଚାପ ନ ନେଇ ସହଜରେ ଇଂରାଜୀ ଶିଖନ୍ତୁ।",
        "Apna Shubh Naam Batayein" to "ଆପଣଙ୍କ ଶୁଭ ନାମ ଲେଖନ୍ତୁ",
        "Enter your full name" to "ଆପଣଙ୍କ ପୂରା ନାମ ଲେଖନ୍ତୁ",
        "Choose Your Language" to "ଆପଣଙ୍କ ଶିକ୍ଷଣ ଭାଷା ବାଛନ୍ତୁ",
        "Sikhne ki Bhasha Chunein" to "ଆପଣଙ୍କ ଶିକ୍ଷଣ ଭାଷା ବାଛନ୍ତୁ",
        "English + Odia" to "English + ଓଡ଼ିଆ (Bilingual)",
        "English Only" to "English Only (କେବଳ ଇଂରାଜୀ)",
        "English + Hinglish" to "English + Hinglish (ହିନ୍ଦୀ ମିଶ୍ରିତ)",
        "Start Learning" to "ଶିକ୍ଷା ଆରମ୍ଭ କରନ୍ତୁ",
        "Padhai Shuru Karein" to "ଶିକ୍ଷା ଆରମ୍ଭ କରନ୍ତୁ",

        // Topic 1: Sentence Structure
        "Part A: 4 Sentence Types" to "Part A: ୪ଟି ବାକ୍ୟ ପ୍ରକାର (4 Sentence Types)",
        "Part A: 4 Vaky ke Prkar" to "Part A: ୪ଟି ବାକ୍ୟ ପ୍ରକାର (4 Sentence Types)",
        "Part B: Real-Life Examples" to "Part B: ଦୈନନ୍ଦିନ ଉଦାହରଣ (Real-Life Examples)",
        "Part B: Rozmarra ke Udaharan" to "Part B: ଦୈନନ୍ଦିନ ଉଦାହରଣ (Real-Life Examples)",
        "Part C: Practice Questions" to "Part C: ଅଭ୍ୟାସ ପ୍ରଶ୍ନ (Practice Quiz)",
        "Part C: Abhyas Prashn" to "Part C: ଅଭ୍ୟାସ ପ୍ରଶ୍ନ (Practice Quiz)",
        "Declarative Sentence" to "ବିବରଣାତ୍ମକ ବାକ୍ୟ (Declarative Sentence)",
        "Bayan ya Jankari dene wala vaky" to "ବିବରଣୀ ବା ସୂଚନା ଦେଉଥିବା ବାକ୍ୟ",
        "Interrogative Sentence" to "ପ୍ରଶ୍ନବାଚକ ବାକ୍ୟ (Interrogative Sentence)",
        "Sawal puchhne wala vaky" to "ପ୍ରଶ୍ନ ପଚାରୁଥିବା ବାକ୍ୟ",
        "Imperative Sentence" to "ଆଦେଶ ବା ଅନୁରୋଧସୂଚକ ବାକ୍ୟ (Imperative Sentence)",
        "Aadesh ya Nivedan wala vaky" to "ଆଦେଶ ବା ଅନୁରୋଧ କରୁଥିବା ବାକ୍ୟ",
        "Exclamatory Sentence" to "ଭାବପ୍ରକାଶକ ବାକ୍ୟ (Exclamatory Sentence)",
        "Hairani ya Bhavna vyakt karne wala vaky" to "ଆଶ୍ଚର୍ଯ୍ୟ ବା ତୀବ୍ର ଭାବନା ପ୍ରକାଶ କରୁଥିବା ବାକ୍ୟ",
        "Subject (Karta)" to "Subject (କର୍ତ୍ତା - ଯିଏ କାର୍ଯ୍ୟ କରେ)",
        "Verb (Kriya)" to "Verb (କ୍ରିୟା - କାର୍ଯ୍ୟ ବା ଅବସ୍ଥା)",
        "Object (Karm)" to "Object (କର୍ମ - ଯାହା ଉପରେ କାର୍ଯ୍ୟର ପ୍ରଭାବ ପଡ଼େ)",
        "S + V + O Pattern" to "S + V + O ବାକ୍ୟ ଗଠନ (Subject + Verb + Object)",

        // Topic 2: Parts of Speech
        "Noun (Sangya)" to "Noun (ବିଶେଷ୍ୟ - ନାମବାଚକ ଶବ୍ଦ)",
        "Pronoun (Sarvanam)" to "Pronoun (ସର୍ବନାମ - ନାମ ବଦଳରେ ବ୍ୟବହୃତ)",
        "Verb (Kriya)" to "Verb (କ୍ରିୟା - କାର୍ଯ୍ୟ ବା ଅବସ୍ଥା)",
        "Adjective (Visheshan)" to "Adjective (ବିଶେଷଣ - ଗୁଣ ପ୍ରକାଶକ)",
        "Adverb (Kriya Visheshan)" to "Adverb (କ୍ରିୟା ବିଶେଷଣ)",
        "Preposition (Sambandh Bodhak)" to "Preposition (ସମ୍ବନ୍ଧସୂଚକ ଅବ୍ୟୟ)",
        "Conjunction (Samuchchay Bodhak)" to "Conjunction (ସଂଯୋଜକ ଅବ୍ୟୟ)",
        "Interjection (Vismayadibodhak)" to "Interjection (ଭାବପ୍ରକାଶକ ଅବ୍ୟୟ)",

        // Topic 3: Be Verbs
        "Part A – Be Verb Notes & Rules" to "Part A – Be Verb ନିୟମ ଏବଂ ଚାର୍ଟ",
        "Part A – Be Verb Notes & Subject Charts" to "Part A – Be Verb ନିୟମ ଏବଂ ଚାର୍ଟ",
        "Present (am / is / are)" to "Present Tense (Am / Is / Are ର ବ୍ୟବହାର)",
        "Past (was / were)" to "Past Tense (Was / Were ର ବ୍ୟବହାର)",
        "Future (will be)" to "Future Tense (Will be ର ବ୍ୟବହାର)",
        "Affirmative (Sakaratmak)" to "ହଁ-ବାଚକ ବାକ୍ୟ (Affirmative)",
        "Negative (Nakaratmak)" to "ନାସ୍ତିସୂଚକ ବାକ୍ୟ (Negative)",
        "Interrogative (Sawal)" to "ପ୍ରଶ୍ନବାଚକ ବାକ୍ୟ (Interrogative)",
        "Interrogative Negative" to "ନାସ୍ତିସୂଚକ ପ୍ରଶ୍ନ (Negative Question)",
        "Short Definition" to "ସଂକ୍ଷିପ୍ତ ସଂଜ୍ଞା (Definition)",
        "Short Definition (Pribhasha)" to "ସଂକ୍ଷିପ୍ତ ସଂଜ୍ଞା (Definition)",
        "4 Core Structures & Examples:" to "୪ଟି ମୁଖ୍ୟ ବାକ୍ୟ ଗଠନ ଓ ଉଦାହରଣ:",
        "4 Mukhya Structures & Udaharan:" to "୪ଟି ମୁଖ୍ୟ ବାକ୍ୟ ଗଠନ ଓ ଉଦାହରଣ:",
        "Daily Communication Q&A Examples" to "ଦୈନନ୍ଦିନ କଥାବାର୍ତ୍ତାର ପ୍ରଶ୍ନୋତ୍ତର ଉଦାହରଣ",

        // Topic 4: Do Verbs
        "Part A – Do Verb Notes & Rules" to "Part A – Do Verb ନିୟମ ଏବଂ ଚାର୍ଟ",
        "Do / Does (Present)" to "Do / Does (ବର୍ତ୍ତମାନ କାଳ)",
        "Did (Past)" to "Did (ଅତୀତ କାଳ)",
        "Emphatic Do (Zor Dena)" to "Emphatic Do (ଜୋର୍ ଦେଇ କହିବା)",

        // Topic 5: Have Verbs
        "Part A – Have Verb Notes & Rules" to "Part A – Have Verb ନିୟମ ଏବଂ ଚାର୍ଟ",
        "Possession (Khas Adhikar)" to "ଅଧିକାର ବା ମାଲିକାନା (Possession)",
        "Experience & Relationship" to "ଅନୁଭୂତି ଏବଂ ସମ୍ପର୍କ (Experience & Relation)",
        "Have / Has (Present)" to "Have / Has (ବର୍ତ୍ତମାନ କାଳ)",
        "Had (Past)" to "Had (ଅତୀତ କାଳ)",

        // Topic 6: Subject-Verb Agreement
        "Part A: Karta aur Kriya ke Niyam" to "Part A: କର୍ତ୍ତା ଏବଂ କ୍ରିୟାର ନିୟମ (Notes & Rules)",
        "Part B: Rozmarra ke Udaharan" to "Part B: ଦୈନନ୍ଦିନ ଜୀବନର ଉଦାହରଣ (Examples)",
        "Part C: Abhyas Prashna" to "Part C: ଅଭ୍ୟାସ ପ୍ରଶ୍ନୋତ୍ତର (Practice)",
        "Singular Subject = Singular Verb" to "ଏକବଚନ କର୍ତ୍ତା = ଏକବଚନ କ୍ରିୟା",
        "Plural Subject = Plural Verb" to "ବହୁବଚନ କର୍ତ୍ତା = ବହୁବଚନ କ୍ରିୟା",
        "Rule 1: Singular Subject = Singular Verb" to "ନିୟମ ୧: ଏକବଚନ କର୍ତ୍ତା ସହିତ ଏକବଚନ କ୍ରିୟା",
        "Rule 2: Plural Subject = Plural Verb" to "ନିୟମ ୨: ବହୁବଚନ କର୍ତ୍ତା ସହିତ ବହୁବଚନ କ୍ରିୟା",
        "Rule 3: And se Jude Do Nouns" to "ନିୟମ ୩: 'And' ଦ୍ୱାରା ଯୋଡ଼ା ହୋଇଥିବା ଦୁଇଟି Noun",
        "Rule 4: Either... Or / Neither... Nor" to "ନିୟମ ୪: Either... Or / Neither... Nor ର ନିୟମ",
        "Rule 5: Each / Every / Everyone" to "ନିୟମ ୫: Each / Every ସର୍ବଦା ଏକବଚନ",
        "Golden Tip:" to "ମୁଖ୍ୟ ଟିପ୍ସ (Golden Tip):",
        "Short Rule Note:" to "ନିୟମ ସାରାଂଶ:",

        // Core Topics: Tenses
        "Simple Present (Roz ke Kaam)" to "Simple Present Tense (ଦୈନନ୍ଦିନ କାର୍ଯ୍ୟ)",
        "Present Continuous (Abhi Ho Raha Hai)" to "Present Continuous Tense (ବର୍ତ୍ତମାନ ଚାଲୁଥିବା କାର୍ଯ୍ୟ)",
        "Present Perfect (Abhi Pura Hua Hai)" to "Present Perfect Tense (ସଦ୍ୟ ଶେଷ ହୋଇଥିବା କାର୍ଯ୍ୟ)",
        "Present Perfect Continuous" to "Present Perfect Continuous Tense (ପୂର୍ବରୁ ଆରମ୍ଭ ହୋଇ ଚାଲୁଥିବା)",
        "Simple Past (Bita Hua Kal)" to "Simple Past Tense (ଅତୀତର ଘଟଣା)",
        "Past Continuous (Pahle Ho Raha Tha)" to "Past Continuous Tense (ଅତୀତରେ ଚାଲୁଥିବା କାର୍ଯ୍ୟ)",
        "Past Perfect (Pahle Hi Ho Chuka Tha)" to "Past Perfect Tense (ଅତୀତରେ ସମ୍ପୂର୍ଣ୍ଣ ହୋଇସାରିଥିବା)",
        "Past Perfect Continuous" to "Past Perfect Continuous Tense (ଅତୀତରେ କିଛି ସମୟ ଧରି ଚାଲୁଥିବା)",
        "Simple Future (Aage Hoga)" to "Simple Future Tense (ଭବିଷ୍ୟତର କାର୍ଯ୍ୟ)",
        "Future Continuous (Aage Ho Raha Hoga)" to "Future Continuous Tense (ଭବିଷ୍ୟତରେ ଚାଲୁ ରହିବ)",
        "Future Perfect (Aage Pura Ho Chuka Hoga)" to "Future Perfect Tense (ଭବିଷ୍ୟତରେ ଶେଷ ହୋଇଯାଇଥିବ)",
        "Future Perfect Continuous" to "Future Perfect Continuous Tense (ଭବିଷ୍ୟତରେ ନିର୍ଦ୍ଦିଷ୍ଟ ସମୟ ଯାଏଁ ଚାଲିବ)",

        // Modals
        "Can (Yogyata / Ability)" to "Can (କ୍ଷମତା ବା ସାମର୍ଥ୍ୟ - Ability)",
        "Could (Atit ki Yogyata / Polite Request)" to "Could (ଅତୀତର ସାମର୍ଥ୍ୟ / ବିନମ୍ର ଅନୁରୋଧ)",
        "May (Anumati / Sambhavna)" to "May (ଅନୁମତି / ସମ୍ଭାବନା)",
        "Might (Kam Sambhavna)" to "Might (କମ୍ ସମ୍ଭାବନା - Low Possibility)",
        "Must (Pakka Zaroori)" to "Must (ଅତ୍ୟନ୍ତ ଜରୁରୀ / ବାଧ୍ୟତାମୂଳକ)",
        "Should (Salah / Advice)" to "Should (ଉପଦେଶ / ପରାମର୍ଶ - Advice)",
        "Would (Vinamr Nivedan / Past Habit)" to "Would (ବିନମ୍ର ଅନୁରୋଧ / ଅତୀତର ଅଭ୍ୟାସ)",
        "Ought to (Naitik Kartavya)" to "Ought to (ନୈତିକ କର୍ତ୍ତବ୍ୟ)",
        "Need to (Zaroorat)" to "Need to (ଆବଶ୍ୟକତା)",

        // WH Questions
        "Who (Kaun - Vyakti)" to "Who (କିଏ - ବ୍ୟକ୍ତି ବିଷୟରେ ପଚାରିବା)",
        "What (Kya - Vastu ya Baat)" to "What (କଣ - ବସ୍ତୁ ବା ଘଟଣା ବିଷୟରେ)",
        "Where (Kahan - Jagah)" to "Where (କେଉଁଠି - ସ୍ଥାନ ବିଷୟରେ)",
        "When (Kab - Samay)" to "When (କେତେବେଳେ / କେବେ - ସମୟ ବିଷୟରେ)",
        "Why (Kyun - Karan)" to "Why (କାହିଁକି - କାରଣ ବିଷୟରେ)",
        "Which (Kaun sa - Chayan)" to "Which (କେଉଁଟି - ପସନ୍ଦ ବା ବାଛିବା)",
        "Whose (Kiska - Adhikar)" to "Whose (କାହାର - ମାଲିକାନା ବିଷୟରେ)",
        "Whom (Kisko - Karmik Vyakti)" to "Whom (କାହାକୁ - ବ୍ୟକ୍ତି ବିଷୟରେ)",
        "How (Kaise - Tarika ya Halat)" to "How (କିପରି - ଉପାୟ ବା ଅବସ୍ଥା)",
        "How Much (Kitna - Aganya)" to "How Much (କେତେ - ଅଗଣନୀୟ ପରିମାଣ)",
        "How Many (Kitne - Ganya)" to "How Many (କେତେଟି - ଗଣନୀୟ ସଂଖ୍ୟା)",
        "How Far (Kitni Door)" to "How Far (କେତେ ଦୂର)",
        "How Long (Kitna Samay)" to "How Long (କେତେ ସମୟ)",
        "How Often (Kitni Baar)" to "How Often (କେତେ ଥର)",

        // Articles
        "Indefinite Article: A" to "Indefinite Article: A (ବ୍ୟଞ୍ଜନ ଧ୍ୱନି ପୂର୍ବରୁ)",
        "Indefinite Article: An" to "Indefinite Article: An (ସ୍ୱର ଧ୍ୱନି ପୂର୍ବରୁ)",
        "Definite Article: The" to "Definite Article: ଥିଲେ (ନିର୍ଦ୍ଦିଷ୍ଟ ବସ୍ତୁ ବା ବ୍ୟକ୍ତି ପାଇଁ)",
        "Zero Article (No Article)" to "Zero Article (କୌଣସି Article ବ୍ୟବହାର ହୁଏ ନାହିଁ)",
        "Vowel Sounds vs Letters" to "ସ୍ୱର ଧ୍ୱନି ବନାମ ଅକ୍ଷର (Sounds vs Letters)",

        // Prepositions
        "Prepositions of Place (Sthan)" to "ସ୍ଥାନସୂଚକ ଅବ୍ୟୟ (Prepositions of Place)",
        "Prepositions of Time (Samay)" to "ସମୟସୂଚକ ଅବ୍ୟୟ (Prepositions of Time)",
        "Prepositions of Direction (Disha)" to "ଦିଗସୂଚକ ଅବ୍ୟୟ (Prepositions of Direction)",
        "In vs On vs At" to "In, On ଏବଂ At ର ସଠିକ୍ ପାର୍ଥକ୍ୟ",
        "Between vs Among" to "Between (ଦୁଇଜଣ) ବନାମ Among (ଅନେକଙ୍କ ମଧ୍ୟରେ)",

        // Conjunctions
        "Coordinating Conjunctions" to "Coordinating Conjunctions (ସମାନ ଶ୍ରେଣୀର ପଦ ଯୋଡ଼ିବା)",
        "Subordinating Conjunctions" to "Subordinating Conjunctions (ମୁଖ୍ୟ ଓ ଆଶ୍ରିତ ବାକ୍ୟ ଯୋଡ଼ିବା)",
        "Correlative Conjunctions" to "Correlative Conjunctions (ଯୋଡ଼ି ଶବ୍ଦ: Either..or, Neither..nor)",

        // Imperatives
        "Direct Commands (Aadesh)" to "ପ୍ରତ୍ୟକ୍ଷ ଆଦେଶ (Direct Commands)",
        "Polite Requests (Vinamr Nivedan)" to "ବିନମ୍ର ଅନୁରୋଧ (Polite Requests)",
        "Suggestions with Let's" to "ପ୍ରସ୍ତାବ ଏବଂ ପରାମର୍ଶ (Suggestions with Let's)",
        "Warnings & Instructions" to "ସତର୍କତା ଏବଂ ନିର୍ଦ୍ଦେଶାବଳୀ (Warnings & Instructions)"
    )

    // -------------------------------------------------------------------------
    // Exact Example Sentences & Dialogues Map (English/Hinglish -> Pure Odia)
    // -------------------------------------------------------------------------
    private val EXACT_SENTENCE_MAP: Map<String, String> = mapOf(
        // Sentence Structure Examples
        "I learn English every day." to "ମୁଁ ପ୍ରତିଦିନ ଇଂରାଜୀ ଶିଖେ।",
        "Main roz English seekhta hoon." to "ମୁଁ ପ୍ରତିଦିନ ଇଂରାଜୀ ଶିଖେ।",
        "Do you speak English?" to "ଆପଣ କଣ ଇଂରାଜୀରେ କଥାବାର୍ତ୍ତା କରନ୍ତି?",
        "Kya aap English bolte hain?" to "ଆପଣ କଣ ଇଂରାଜୀରେ କଥାବାର୍ତ୍ତା କରନ୍ତି?",
        "Please open the door." to "ଦୟାକରି କବାଟଟି ଖୋଲନ୍ତୁ।",
        "Kripya darwaza kholein." to "ଦୟାକରି କବାଟଟି ଖୋଲନ୍ତୁ।",
        "What a beautiful day!" to "କି ସୁନ୍ଦର ଦିନଟିଏ!",
        "Kitna sundar din hai!" to "କି ସୁନ୍ଦର ଦିନଟିଏ!",
        "She drinks fresh milk." to "ସେ ସତେଜ କ୍ଷୀର ପିଏ।",
        "Woh taza doodh peeti hai." to "ସେ ସତେଜ କ୍ଷୀର ପିଏ।",
        "They play football on Sunday." to "ସେମାନେ ରବିବାର ଦିନ ଫୁଟବଲ୍ ଖେଳନ୍ତି।",
        "Ve ravivar ko football khelte hain." to "ସେମାନେ ରବିବାର ଦିନ ଫୁଟବଲ୍ ଖେଳନ୍ତି।",

        // Be Verbs Examples
        "I am ready." to "ମୁଁ ପ୍ରସ୍ତୁତ ଅଛି।",
        "Main taiyar hoon." to "ମୁଁ ପ୍ରସ୍ତୁତ ଅଛି।",
        "He is happy today." to "ସେ ଆଜି ବହୁତ ଖୁସି ଅଛି।",
        "Woh aaj khush hai." to "ସେ ଆଜି ବହୁତ ଖୁସି ଅଛି।",
        "She is at home." to "ସେ ଘରେ ଅଛି।",
        "Woh ghar par hai." to "ସେ ଘରେ ଅଛି।",
        "We are good friends." to "ଆମେ ଭଲ ସାଙ୍ଗ ଅଟୁ।",
        "Hum achhe dost hain." to "ଆମେ ଭଲ ସାଙ୍ଗ ଅଟୁ।",
        "They are tired." to "ସେମାନେ କ୍ଲାନ୍ତ ଅଛନ୍ତି।",
        "Ve thake hue hain." to "ସେମାନେ କ୍ଲାନ୍ତ ଅଛନ୍ତି।",
        "I was busy yesterday." to "ମୁଁ ଗତକାଲି ବ୍ୟସ୍ତ ଥିଲି।",
        "Main kal vyast tha." to "ମୁଁ ଗତକାଲି ବ୍ୟସ୍ତ ଥିଲି।",
        "They were in the market." to "ସେମାନେ ବଜାରରେ ଥିଲେ।",
        "Ve bazaar me the." to "ସେମାନେ ବଜାରରେ ଥିଲେ।",
        "We will be ready soon." to "ଆମେ ଶୀଘ୍ର ପ୍ରସ୍ତୁତ ହୋଇଯିବୁ।",
        "Hum jaldi taiyar honge." to "ଆମେ ଶୀଘ୍ର ପ୍ରସ୍ତୁତ ହୋଇଯିବୁ।",

        // Do Verbs Examples
        "I do my homework daily." to "ମୁଁ ପ୍ରତିଦିନ ମୋର ଗୃହକାର୍ଯ୍ୟ କରେ।",
        "Main roz apna homework karta hoon." to "ମୁଁ ପ୍ରତିଦିନ ମୋର ଗୃହକାର୍ଯ୍ୟ କରେ।",
        "He does not like coffee." to "ସେ କଫି ପସନ୍ଦ କରେ ନାହିଁ।",
        "ତାଙ୍କୁ coffee pasand nahi hai." to "ସେ କଫି ପସନ୍ଦ କରେ ନାହିଁ।",
        "Did you call me?" to "ତୁମେ କଣ ମୋତେ ଫୋନ୍ କରିଥିଲ?",
        "Kya aapne mujhe call kiya tha?" to "ତୁମେ କଣ ମୋତେ ଫୋନ୍ କରିଥିଲ?",
        "I do believe you." to "ମୁଁ ପ୍ରକୃତରେ ତୁମକୁ ବିଶ୍ୱାସ କରେ।",
        "Main sach me aap par vishwas karta hoon." to "ମୁଁ ପ୍ରକୃତରେ ତୁମକୁ ବିଶ୍ୱାସ କରେ।",

        // Have Verbs Examples
        "I have a new laptop." to "ମୋ ପାଖରେ ଗୋଟିଏ ନୂଆ ଲ୍ୟାପଟପ୍ ଅଛି।",
        "Mere paas ek naya laptop hai." to "ମୋ ପାଖରେ ଗୋଟିଏ ନୂଆ ଲ୍ୟାପଟପ୍ ଅଛି।",
        "She has two brothers." to "ତାଙ୍କର ଦୁଇଜଣ ଭାଇ ଅଛନ୍ତି।",
        "Uske do bhai hain." to "ତାଙ୍କର ଦୁଇଜଣ ଭାଇ ଅଛନ୍ତି।",
        "We had a great time." to "ଆମର ବହୁତ ଭଲ ସମୟ କଟିଥିଲା।",
        "Hamara ବହୁତ achha samay beeta." to "ଆମର ବହୁତ ଭଲ ସମୟ କଟିଥିଲା।",

        // Subject-Verb Agreement Examples
        "The dog barks at night." to "କୁକୁରଟି ରାତିରେ ଭୁକେ।",
        "Kutta raat ko bhaunkta hai." to "କୁକୁରଟି ରାତିରେ ଭୁକେ।",
        "The dogs bark at night." to "କୁକୁରମାନେ ରାତିରେ ଭୁକନ୍ତି।",
        "Kutte raat ko bhaunkte hain." to "କୁକୁରମାନେ ରାତିରେ ଭୁକନ୍ତି।",
        "Rahul and Priya are coming." to "ରାହୁଲ ଏବଂ ପ୍ରିୟା ଆସୁଛନ୍ତି।",
        "Rahul aur Priya aa rahe hain." to "ରାହୁଲ ଏବଂ ପ୍ରିୟା ଆସୁଛନ୍ତି।",
        "Either Ravi or his friends are responsible." to "ହୁଏତ ରବି କିମ୍ବା ତାଙ୍କ ସାଙ୍ଗମାନେ ଦାୟୀ।",
        "Ya toh Ravi ya uske dost zimmedar hain." to "ହୁଏତ ରବି କିମ୍ବା ତାଙ୍କ ସାଙ୍ଗମାନେ ଦାୟୀ।",
        "Each student has a book." to "ପ୍ରତ୍ୟେକ ଛାତ୍ରଙ୍କ ପାଖରେ ଗୋଟିଏ ବହି ଅଛି।",
        "Har chhatra ke paas ek kitaab hai." to "ପ୍ରତ୍ୟେକ ଛାତ୍ରଙ୍କ ପାଖରେ ଗୋଟିଏ ବହି ଅଛି।",

        // Tenses Examples
        "I drink water." to "ମୁଁ ପାଣି ପିଏ।",
        "Main paani peeta hoon." to "ମୁଁ ପାଣି ପିଏ।",
        "I am drinking water now." to "ମୁଁ ଏବେ ପାଣି ପିଉଛି।",
        "Main abhi paani pee raha hoon." to "ମୁଁ ଏବେ ପାଣି ପିଉଛି।",
        "I have finished my work." to "ମୁଁ ମୋର କାର୍ଯ୍ୟ ଶେଷ କରିସାରିଛି।",
        "Maine apna kaam khatam kar liya hai." to "ମୁଁ ମୋର କାର୍ଯ୍ୟ ଶେଷ କରିସାରିଛି।",
        "I called him yesterday." to "ମୁଁ ଗତକାଲି ତାଙ୍କୁ ଫୋନ୍ କରିଥିଲି।",
        "Maine kal ତାଙ୍କୁ call kiya tha." to "ମୁଁ ଗତକାଲି ତାଙ୍କୁ ଫୋନ୍ କରିଥିଲି।",
        "I will call you tomorrow." to "ମୁଁ ଆସନ୍ତାକାଲି ତୁମକୁ ଫୋନ୍ କରିବି।",
        "Main kal aapko call karunga." to "ମୁଁ ଆସନ୍ତାକାଲି ତୁମକୁ ଫୋନ୍ କରିବି।",

        // Modals Examples
        "I can speak English fluently." to "ମୁଁ ସହଜରେ ଏବଂ ସ୍ପଷ୍ଟ ଭାବେ ଇଂରାଜୀ କହିପାରେ।",
        "Main dharapravah English bol sakta hoon." to "ମୁଁ ସହଜରେ ଏବଂ ସ୍ପଷ୍ଟ ଭାବେ ଇଂରାଜୀ କହିପାରେ।",
        "Could you please help me?" to "ଆପଣ କଣ ଦୟାକରି ମୋତେ ସାହାଯ୍ୟ କରିପାରିବେ?",
        "Kya aap kripya meri madad kar sakte hain?" to "ଆପଣ କଣ ଦୟାକରି ମୋତେ ସାହାଯ୍ୟ କରିପାରିବେ?",
        "You should exercise every morning." to "ଆପଣ ପ୍ରତିଦିନ ସକାଳେ ବ୍ୟାୟାମ କରିବା ଉଚିତ।",
        "Aapko roz subah vyayam karna chahiye." to "ଆପଣ ପ୍ରତିଦିନ ସକାଳେ ବ୍ୟାୟାମ କରିବା ଉଚିତ।",
        "We must follow the traffic rules." to "ଆମକୁ ଟ୍ରାଫିକ୍ ନିୟମ ଅବଶ୍ୟ ମାନିବାକୁ ପଡ଼ିବ।",
        "Hamein traffic ke niyam zaroor manne chahiye." to "ଆମକୁ ଟ୍ରାଫିକ୍ ନିୟମ ଅବଶ୍ୟ ମାନିବାକୁ ପଡ଼ିବ।",

        // WH Questions Examples
        "What is your name?" to "ଆପଣଙ୍କ ନାମ କଣ?",
        "Aapka naam kya hai?" to "ଆପଣଙ୍କ ନାମ କଣ?",
        "Where do you live?" to "ଆପଣ କେଉଁଠାରେ ରୁହନ୍ତି?",
        "Aap kahan rehte hain?" to "ଆପଣ କେଉଁଠାରେ ରୁହନ୍ତି?",
        "Why are you late?" to "ଆପଣଙ୍କର କାହିଁକି ଡେରି ହେଲା?",
        "Aapko der kyun hui?" to "ଆପଣଙ୍କର କାହିଁକି ଡେରି ହେଲା?",
        "How are you feeling today?" to "ଆଜି ଆପଣ କିପରି ଅନୁଭବ କରୁଛନ୍ତି?",
        "Aap aaj kaisa mehsoos kar rahe hain?" to "ଆଜି ଆପଣ କିପରି ଅନୁଭବ କରୁଛନ୍ତି?",
        "Who is calling?" to "କିଏ ଫୋନ୍ କରୁଛନ୍ତି?",
        "Kaun call kar raha hai?" to "କିଏ ଫୋନ୍ କରୁଛନ୍ତି?",

        // Articles Examples
        "This is an honest man." to "ଏହା ଜଣେ ସଚ୍ଚୋଟ ବ୍ୟକ୍ତି।",
        "Yeh ek imandar vyakti hai." to "ଏହା ଜଣେ ସଚ୍ଚୋଟ ବ୍ୟକ୍ତି।",
        "I saw a university campus." to "ମୁଁ ଏକ ବିଶ୍ୱବିଦ୍ୟାଳୟ କ୍ୟାମ୍ପସ୍ ଦେଖିଲି।",
        "Maine ek university campus dekha." to "ମୁଁ ଏକ ବିଶ୍ୱବିଦ୍ୟାଳୟ କ୍ୟାମ୍ପସ୍ ଦେଖିଲି।",
        "The sun rises in the east." to "ସୂର୍ଯ୍ୟ ପୂର୍ବ ଦିଗରେ ଉଦୟ ହୁଅନ୍ତି।",
        "Sooraj poorab me ugta hai." to "ସୂର୍ଯ୍ୟ ପୂର୍ବ ଦିଗରେ ଉଦୟ ହୁଅନ୍ତି।",

        // Prepositions Examples
        "The book is on the table." to "ବହିଟି ଟେବୁଲ୍ ଉପରେ ଅଛି।",
        "Kitaab table par hai." to "ବହିଟି ଟେବୁଲ୍ ଉପରେ ଅଛି।",
        "He is waiting at the bus stop." to "ସେ ବସ୍ ଷ୍ଟପ୍ ରେ ଅପେକ୍ଷା କରୁଛନ୍ତି।",
        "Woh bus stop par intezar kar raha hai." to "ସେ ବସ୍ ଷ୍ଟପ୍ ରେ ଅପେକ୍ଷା କରୁଛନ୍ତି।",
        "She walked into the room." to "ସେ ରୁମ୍ ଭିତରକୁ ଗଲେ।",
        "Woh kamre ke andar aayi." to "ସେ ରୁମ୍ ଭିତରକୁ ଗଲେ।",

        // Conjunctions Examples
        "He is poor but honest." to "ସେ ଗରିବ କିନ୍ତୁ ସଚ୍ଚୋଟ।",
        "Woh gareeb hai lekin imandar hai." to "ସେ ଗରିବ କିନ୍ତୁ ସଚ୍ଚୋଟ।",
        "I was tired, so I slept early." to "ମୁଁ କ୍ଲାନ୍ତ ଥିଲି, ତେଣୁ ଶୀଘ୍ର ଶୋଇପଡ଼ିଲି।",
        "Main thaka tha, isliye jaldi so ଗଲା." to "ମୁଁ କ୍ଲାନ୍ତ ଥିଲି, ତେଣୁ ଶୀଘ୍ର ଶୋଇପଡ଼ିଲି।",
        "Work hard or you will fail." to "କଠିନ ପରିଶ୍ରମ କରନ୍ତୁ, ନଚେତ୍ ବିଫଳ ହେବେ।",
        "Mehnat karo warna fail ho jaoge." to "କଠିନ ପରିଶ୍ରମ କରନ୍ତୁ, ନଚେତ୍ ବିଫଳ ହେବେ।",

        // Imperatives Examples
        "Please listen carefully." to "ଦୟାକରି ଧ୍ୟାନ ଦେଇ ଶୁଣନ୍ତୁ।",
        "Kripya dhyan se sunein." to "ଦୟାକରି ଧ୍ୟାନ ଦେଇ ଶୁଣନ୍ତୁ।",
        "Do not touch the wire." to "ତାରଟିକୁ ଛୁଅଁନ୍ତୁ ନାହିଁ।",
        "Taar ko mat chhuo." to "ତାରଟିକୁ ଛୁଅଁନ୍ତୁ ନାହିଁ।",
        "Let's start the project now." to "ଆସନ୍ତୁ ଏବେ ପ୍ରୋଜେକ୍ଟ ଆରମ୍ଭ କରିବା।",
        "Aaiye abhi project shuru karte hain." to "ଆସନ୍ତୁ ଏବେ ପ୍ରୋଜେକ୍ଟ ଆରମ୍ଭ କରିବା।"
    )
}
