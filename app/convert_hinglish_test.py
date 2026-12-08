#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
High-quality Devanagari Hindi to Natural Roman Hinglish Converter.
"""

import re
import glob

# Comprehensive vocabulary mapping for natural Hinglish spelling
WORD_MAP = {
    # Pronouns & determiners
    "वह": "Woh", "वो": "Woh", "यह": "Yeh", "ये": "Yeh", "वे": "Ve",
    "मैं": "Main", "मुझे": "Mujhe", "मुझको": "Mujhko", "मेरा": "Mera", "मेरी": "Meri", "मेरे": "Mere",
    "हम": "Hum", "हमें": "Humein", "हमारा": "Hamara", "हमारी": "Hamari", "हमारे": "Hamare",
    "आप": "Aap", "आपको": "Aapko", "आपका": "Aapka", "आपकी": "Aapki", "आपके": "Aapke",
    "तुम": "Tum", "तुम्हें": "Tumhein", "तुम्हारा": "Tumhara", "तुम्हारी": "Tumhari", "तुम्हारे": "Tumhare",
    "उसने": "Usne", "उसका": "Uska", "उसकी": "Uski", "उसके": "Uske", "उसे": "Use", "उसको": "Usko", "उसमें": "Usmein", "उससे": "Us-se",
    "इन्होंने": "Inhone", "उनका": "Unka", "उनकी": "Unki", "उनके": "Unke", "उन्हें": "Unhein", "उनको": "Unko", "उन्होंने": "Unhone",
    "इसने": "Isne", "इसका": "Iska", "इसकी": "Iski", "इसके": "Iske", "इसे": "Ise", "इसको": "Isko", "इसमें": "Ismein", "इससे": "Is-se",
    "किसने": "Kisne", "किसका": "Kiska", "किसकी": "Kiski", "किसके": "Kiske", "किसे": "Kise", "किसको": "Kisko", "किसमें": "Kismein", "किससे": "Kis-se",
    "सब": "Sab", "सभी": "Sabhi", "सबको": "Sabko", "सबका": "Sabka", "सबकी": "Sabki", "सबके": "Sabke",
    "कोई": "Koi", "कुछ": "Kuch", "किसी": "Kisi", "किसीको": "Kisiko", "किसीका": "Kisika",
    "खुद": "Khud", "स्वयं": "Swayam", "अपने": "Apne", "अपना": "Apna", "अपनी": "Apni", "आपस": "Aapas",

    # Prepositions & Postpositions
    "में": "mein", "पर": "par", "पे": "pe", "से": "se", "को": "ko", "के": "ke", "का": "ka", "की": "ki", "ने": "ne",
    "तक": "tak", "द्वारा": "dwara", "बिना": "bina", "साथ": "saath", "पास": "paas", "ऊपर": "upar", "नीचे": "neeche",
    "अंदर": "andar", "बाहर": "bahar", "आगे": "aage", "पीछे": "peeche", "सामने": "saamne", "बीच": "beech",
    "दौरान": "dauran", "तरफ": "taraf", "ओर": "oor", "बारे": "baare", "अनुसार": "anusar", "कारण": "kaaran",
    "बजाय": "bajay", "अलावा": "alawa", "सहित": "sahit", "हेतु": "hetu", "प्रति": "prati",

    # Conjunctions & Connectors
    "और": "aur", "तथा": "tatha", "एवं": "evam", "या": "ya", "अथवा": "athwa",
    "लेकिन": "lekin", "परन्तु": "parantu", "किन्तु": "kintu", "मगर": "magar", "बल्कि": "balki",
    "क्योंकि": "kyunki", "चूँकि": "chunki", "इसलिए": "isliye", "अतः": "atah", "ताकि": "taaki",
    "अगर": "agar", "यदि": "yadi", "तो": "toh", "यद्यपि": "yadyapi", "तथापि": "tathapi",
    "जब": "jab", "तब": "tab", "जैसे": "jaise", "वैसे": "waise", "जहाँ": "jahan", "वहाँ": "wahan",
    "जितना": "jitna", "उतना": "utna", "चाहे": "chahe", "मानो": "maano",

    # Auxiliary Verbs & Tense Markers
    "है": "hai", "हैं": "hain", "हूँ": "hoon", "हो": "ho",
    "था": "tha", "थी": "thi", "थे": "the",
    "होगा": "hoga", "होगी": "hogi", "होंगे": "honge", "होऊंगा": "hoonga", "होगी": "hogi",
    "रहा": "raha", "रही": "rahi", "रहे": "rahe",
    "गया": "gaya", "गई": "gayi", "गए": "gaye",
    "लिया": "liya", "ली": "lee", "लिए": "liye",
    "दिया": "diya", "दी": "dee", "दिए": "diye",
    "किया": "kiya", "की": "kee", "किए": "kiye",
    "सकता": "sakta", "सकती": "sakti", "सकते": "sakte", "सकूं": "sakun", "सके": "sake",
    "चाहिए": "chahiye", "पड़ता": "padta", "पड़ती": "padti", "पड़ते": "padte", "पड़ेगा": "padega",

    # Interrogatives (WH Questions)
    "क्या": "kya", "क्यों": "kyon", "कहाँ": "kahan", "कब": "kab", "कैसे": "kaise", "कौन": "kaun",
    "कितना": "kitna", "कितनी": "kitni", "कितने": "kitne", "किधर": "kidhar", "किसलिए": "kisliye",

    # Common Adverbs & Particles
    "भी": "bhi", "ही": "hi", "तो": "toh", "ना": "na", "नहीं": "nahi", "मत": "mat",
    "हाँ": "haan", "जी": "ji", "कृपया": "kripya", "ज़रूर": "zaroor", "शायद": "shayad",
    "हमेशा": "hamesha", "कभी": "kabhi", "अक्सर": "aksar", "रोज़": "roz", "प्रतिदिन": "pratidin",
    "जल्दी": "jaldi", "धीरे": "dheere", "ज़ोर": "zor", "बिल्कुल": "bilkul", "काफ़ी": "kaafi",
    "ज़्यादा": "zyada", "कम": "kam", "बहुत": "bohot", "थोड़ा": "thoda", "थोड़ी": "thodi",
    "सिर्फ़": "sirf", "केवल": "kewal", "अभी": "abhi", "आज": "aaj", "कल": "kal", "परसों": "parson",
    "अब": "ab", "फिर": "phir", "दोबारा": "dobara", "यहाँ": "yahan", "यहाँपर": "yahan par",
    "पहले": "pehle", "बाद": "baad", "तुरंत": "turant", "अचानक": "achanak",

    # Common Nouns & Adjectives
    "किताब": "kitab", "पुस्तक": "pustak", "कमरा": "kamra", "कमरे": "kamre", "कमरों": "kamron",
    "घर": "ghar", "दुकान": "dukaan", "गाड़ी": "gaadi", "कार": "car", "बस": "bus", "ट्रेन": "train",
    "स्टेशन": "station", "हवाई": "hawai", "अड्डा": "adda", "रास्ता": "raasta", "सड़क": "sadak",
    "स्कूल": "school", "कॉलेज": "college", "दफ़्तर": "daftar", "कार्यालय": "karyalay", "अस्पताल": "aspatal",
    "डॉक्टर": "doctor", "मरीज़": "mareez", "दवा": "dawa", "दवाइयाँ": "dawaiyaan", "इलाज": "ilaaj",
    "समय": "samay", "वक़्त": "waqt", "घंटा": "ghanta", "घंटे": "ghante", "मिनट": "minute", "दिन": "din",
    "रात": "raat", "सुबह": "subah", "शाम": "shaam", "दोपहर": "dopahar", "साल": "saal", "महीना": "maheena",
    "हफ़्ता": "hafta", "सप्ताह": "saptah", "मदद": "madad", "सहायता": "sahayata", "काम": "kaam", "कार्य": "karya",
    "सवाल": "sawal", "प्रश्न": "prashn", "जवाब": "jawab", "उत्तर": "uttar", "बात": "baat", "बातें": "baatein",
    "दोस्त": "dost", "मित्र": "mitra", "भाई": "bhai", "बहन": "behen", "माता": "mata", "पिता": "pita",
    "माँ": "maa", "पापा": "papa", "परिवार": "parivaar", "लोग": "log", "बच्चा": "bachha", "बच्चे": "bachhe",
    "लड़का": "ladka", "लड़की": "ladki", "आदमी": "aadmi", "महिला": "mahila", "औरत": "aurat",
    "पानी": "paani", "चाय": "chai", "कॉफ़ी": "coffee", "दूध": "doodh", "खाना": "khana", "भोजन": "bhojan",
    "नाश्ता": "nashta", "दोपहर का खाना": "lunch", "रात का खाना": "dinner", "फल": "phal", "सब्ज़ी": "sabzi",
    "सेब": "seb", "केला": "kela", "आम": "aam", "संतरा": "santra", "रोटी": "roti", "चावल": "chawal",
    "अच्छा": "achha", "अच्छी": "achhi", "अच्छे": "achhe", "बुरा": "bura", "बुरी": "buri", "बुरे": "bure",
    "बड़ा": "bada", "बड़ी": "badi", "बड़े": "bade", "छोटा": "chhota", "छोटी": "chhoti", "छोटे": "chhhote",
    "नया": "naya", "नई": "nayi", "नए": "naye", "पुराना": "purana", "पुरानी": "purani", "पुराने": "purane",
    "सुंदर": "sundar", "साफ़": "saaf", "गंदा": "ganda", "सही": "sahi", "गलत": "galat",
    "आसान": "aasan", "मुश्किल": "mushkil", "कठिन": "kathin", "महत्वपूर्ण": "mahatvapurna", "ज़रूरी": "zaroori",
    "पहला": "pehla", "पहली": "pehli", "पहले": "pehle", "दूसरा": "doosra", "दूसरी": "doosri", "दूसरे": "doosre",
    "तीसरा": "teesra", "तीसरी": "teesri", "तीसरे": "teesre", "आखिरी": "aakhiri", "अंतिम": "antim",
    "किचन": "kitchen", "रसोई": "rasoi", "मेज़": "table", "कुर्सी": "kursi", "दरवाज़ा": "darwaza", "खिड़की": "khidki",
    "पंखा": "pankha", "बत्ती": "light", "दीवार": "deewar", "छत": "chhat", "फर्श": "farsh", "बैग": "bag",
    "कलम": "pen", "कागज़": "kagaz", "पैसा": "paisa", "पैसे": "paise", "रुपया": "rupiya", "रुपये": "rupaye",
    "मोबाइल": "mobile", "फ़ोन": "phone", "कंप्यूटर": "computer", "लैपटॉप": "laptop",
}

# Devanagari character transliteration tables
DEVA_CONSONANTS = {
    'क': 'k', 'ख': 'kh', 'ग': 'g', 'घ': 'gh', 'ङ': 'ng',
    'च': 'ch', 'छ': 'chh', 'ज': 'j', 'झ': 'jh', 'ञ': 'ny',
    'ट': 't', 'ठ': 'th', 'ड': 'd', 'ढ': 'dh', 'ण': 'n',
    'त': 't', 'थ': 'th', 'द': 'd', 'ध': 'dh', 'न': 'n',
    'प': 'p', 'फ': 'ph', 'ब': 'b', 'भ': 'bh', 'म': 'm',
    'य': 'y', 'र': 'r', 'ल': 'l', 'व': 'v',
    'श': 'sh', 'ष': 'sh', 'स': 's', 'ह': 'h',
    'क़': 'q', 'ख़': 'kh', 'ग़': 'gh', 'ज़': 'z', 'ड़': 'd', 'ढ़': 'dh', 'फ़': 'f',
    'क्ष': 'ksh', 'त्र': 'tr', 'ज्ञ': 'gy'
}

DEVA_VOWELS = {
    'अ': 'a', 'आ': 'aa', 'इ': 'i', 'ई': 'ee', 'उ': 'u', 'ऊ': 'oo', 'ऋ': 'ri',
    'ए': 'e', 'ऐ': 'ai', 'ओ': 'o', 'औ': 'au', 'ऑ': 'o', 'ऍ': 'e'
}

DEVA_MATRAS = {
    'ा': 'a', 'ि': 'i', 'ी': 'ee', 'ु': 'u', 'ू': 'oo', 'ृ': 'ri',
    'े': 'e', 'ै': 'ai', 'ो': 'o', 'ौ': 'au', 'ॉ': 'o', 'ॅ': 'e'
}

def transliterate_devanagari_word(word):
    # Check direct dictionary lookup (case-insensitive key)
    clean_w = word.strip("।,?!:;\"'()[]{}")
    if clean_w in WORD_MAP:
        res = WORD_MAP[clean_w]
        # preserve case if word is followed/preceded by punctuation
        return word.replace(clean_w, res)
    
    # Handle composite transliteration
    out = []
    i = 0
    chars = list(word)
    n = len(chars)
    
    while i < n:
        c = chars[i]
        
        # Check two-char combinations with nukta
        if i + 1 < n and chars[i+1] == '़':
            comb = c + '़'
            if comb in DEVA_CONSONANTS:
                c = comb
                i += 1
        
        if c in DEVA_VOWELS:
            out.append(DEVA_VOWELS[c])
        elif c in DEVA_MATRAS:
            out.append(DEVA_MATRAS[c])
        elif c in DEVA_CONSONANTS:
            cons = DEVA_CONSONANTS[c]
            # Check next char
            next_c = chars[i+1] if i + 1 < n else None
            if next_c == '्':  # Halant / Virama
                out.append(cons)
                i += 1 # skip halant
            elif next_c in DEVA_MATRAS:
                out.append(cons)
            elif next_c in ('ं', 'ँ'):
                # Nasal vowel
                out.append(cons + 'a')
            elif next_c is None or not ('\u0900' <= next_c <= '\u097F'):
                # End of word consonant (schwa deletion)
                out.append(cons)
            elif i + 2 < n and chars[i+2] in DEVA_MATRAS and chars[i+1] in DEVA_CONSONANTS:
                # Schwa deletion in penultimate syllable (e.g. kamra, karta, bolta)
                out.append(cons)
            else:
                out.append(cons + 'a')
        elif c == 'ं' or c == 'ँ':
            # Anusvara / Chandrabindu
            if out and out[-1].endswith(('a', 'e', 'i', 'o', 'u')):
                out.append('n')
            else:
                out.append('an')
        elif c == 'ः':
            out.append('h')
        elif c == '।':
            out.append('.')
        elif c == '॥':
            out.append('.')
        else:
            out.append(c)
        i += 1
        
    res = "".join(out)
    # Fix double aa at end
    res = re.sub(r'aaa+', 'aa', res)
    res = re.sub(r'eee+', 'ee', res)
    res = re.sub(r'ooo+', 'oo', res)
    return res

def convert_sentence_to_hinglish(text):
    # Split text into tokens keeping punctuation and spaces
    tokens = re.split(r'([^\w\u0900-\u097F]+)', text)
    result_tokens = []
    for token in tokens:
        if re.search(r'[\u0900-\u097F]', token):
            result_tokens.append(transliterate_devanagari_word(token))
        elif token == '।':
            result_tokens.append('.')
        else:
            result_tokens.append(token)
    
    res = "".join(result_tokens)
    # Clean up formatting
    res = res.replace(" .", ".")
    res = res.replace(" ?", "?")
    res = res.replace(" !", "!")
    res = res.replace(" ,", ",")
    
    # Capitalize first letter of sentence if applicable
    if res and res[0].islower() and not text.startswith(" "):
        res = res[0].upper() + res[1:]
    return res

print("Converter loaded successfully")
