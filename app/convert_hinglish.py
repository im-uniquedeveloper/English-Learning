#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Devanagari Hindi to Natural Roman Hinglish Converter for EnglishApp.
"""

import os
import re
import glob

# Comprehensive vocabulary mapping
VOCAB = {
    # Pronouns & Determiners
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

    # Auxiliary Verbs & Tenses
    "है": "hai", "हैं": "hain", "हूँ": "hoon", "हो": "ho",
    "था": "tha", "थी": "thi", "थे": "the",
    "होगा": "hoga", "होगी": "hogi", "होंगे": "honge", "होऊंगा": "hoonga", "हूँगी": "hoongi",
    "रहा": "raha", "रही": "rahi", "रहे": "rahe",
    "गया": "gaya", "गई": "gayi", "गए": "gaye",
    "लिया": "liya", "ली": "li", "लिए": "liye",
    "दिया": "diya", "दी": "di", "दिए": "diye",
    "किया": "kiya", "की": "ki", "किए": "kiye",
    "सकता": "sakta", "सकती": "sakti", "सकते": "sakte", "सकूं": "sakun", "सके": "sake",
    "चाहिए": "chahiye", "पड़ता": "padta", "पड़ती": "padti", "पड़ते": "padte", "पड़ेगा": "padega",
    "चाहता": "chahta", "चाहती": "chahti", "चाहते": "chahte",
    "जानता": "jaanta", "जानती": "jaanti", "जानते": "jaante",
    "देखता": "dekhta", "देखती": "dekhti", "देखते": "dekhte", "देखा": "dekha", "देखी": "dekhi", "देखे": "dekhe",
    "करता": "karta", "करती": "karti", "करते": "karte", "कर": "kar", "करना": "karna", "करने": "karne",
    "जाता": "jaata", "जाती": "jaati", "जाते": "jaate", "जा": "jaa", "जाना": "jaana", "जाने": "jaane",
    "आता": "aata", "आती": "aati", "आते": "aate", "आ": "aa", "आना": "aana", "आने": "aane",
    "खाता": "khata", "खाती": "khati", "खाते": "khate", "खा": "khaa", "खाना": "khana", "खाने": "khane",
    "पीता": "peeta", "पीती": "peeti", "पीते": "peete", "पी": "pee", "पीना": "peena", "पीने": "peene",
    "सोता": "sota", "सोती": "soti", "सोते": "sote", "सो": "so", "सोना": "sona", "सोने": "sone",
    "बोलता": "bolta", "बोलती": "bolti", "बोलते": "bolte", "बोल": "bol", "बोलना": "bolna", "बोलने": "bolne",
    "लिखता": "likhta", "लिखती": "likhti", "लिखते": "likhte", "लिख": "likh", "लिखना": "likhna", "लिखने": "likhne",
    "पढ़ता": "padhta", "पढ़ती": "padhti", "पढ़ते": "padhte", "पढ़": "padh", "पढ़ना": "padhna", "पढ़ने": "padhne",
    "सीखता": "seekhta", "सीखती": "seekhti", "सीखते": "seekhte", "सीख": "seekh", "सीखना": "seekhna", "सीखने": "seekhne",
    "रहता": "rehta", "रहती": "rehti", "रहते": "rehte", "रह": "reh", "रहना": "rehna", "रहने": "rehne",
    "पूछना": "poochna", "पूछते": "poochhte", "पूछ": "poochh", "पूछा": "poochha",
    "रखो": "rakho", "रखें": "rakhein", "रखना": "rakhna", "रख": "rakh",
    "बैठो": "baitho", "बैठें": "baithein", "बैठिए": "baithiye", "बैठना": "baithna",
    "खड़े": "khade", "खड़ा": "khada", "खड़ी": "khadi",
    "खोलो": "kholo", "खोलें": "kholein", "खोलिए": "kholiye",
    "बंद": "band", "करो": "karo", "करें": "karein", "कीजिए": "kijiye",
    "सुनो": "suno", "सुनें": "sunein", "सुनिए": "suniye",
    "बताओ": "batao", "बताएं": "batayein", "बताइए": "bataiye",

    # Interrogatives (WH Questions)
    "क्या": "kya", "क्यों": "kyon", "कहाँ": "kahan", "कब": "kab", "कैसे": "kaise", "कौन": "kaun",
    "कितना": "kitna", "कितनी": "kitni", "कितने": "kitne", "किधर": "kidhar", "किसलिए": "kisliye",

    # Particles & Adverbs
    "भी": "bhi", "ही": "hi", "ना": "na", "नहीं": "nahi", "मत": "mat",
    "हाँ": "haan", "जी": "ji", "कृपया": "kripya", "ज़रूर": "zaroor", "शायद": "shayad",
    "हमेशा": "hamesha", "कभी": "kabhi", "अक्सर": "aksar", "रोज़": "roz", "प्रतिदिन": "pratidin",
    "जल्दी": "jaldi", "धीरे": "dheere", "ज़ोर": "zor", "बिल्कुल": "bilkul", "काफ़ी": "kaafi",
    "ज़्यादा": "zyada", "कम": "kam", "बहुत": "bohot", "थोड़ा": "thoda", "थोड़ी": "thodi",
    "सिर्फ़": "sirf", "केवल": "kewal", "अभी": "abhi", "आज": "aaj", "कल": "kal", "परसों": "parson",
    "अब": "ab", "फिर": "phir", "दोबारा": "dobara", "यहाँ": "yahan", "वहाँ": "wahan",
    "पहले": "pehle", "बाद": "baad", "तुरंत": "turant", "अचानक": "achanak",

    # Common Nouns & Objects
    "किचन": "kitchen", "रसोई": "rasoi", "मेज़": "table", "टेबल": "table", "कुर्सी": "kursi", "चेयर": "chair",
    "दरवाज़ा": "darwaza", "दरवाजा": "darwaza", "खिड़की": "khidki",
    "पंखा": "pankha", "बत्ती": "light", "लाइट": "light", "दीवार": "deewar", "छत": "chhat", "फर्श": "farsh", "बैग": "bag",
    "कलम": "pen", "पेन": "pen", "कागज़": "kagaz", "पैसा": "paisa", "पैसे": "paise", "रुपया": "rupiya", "रुपये": "rupaye",
    "मोबाइल": "mobile", "फ़ोन": "phone", "फोन": "phone", "कंप्यूटर": "computer", "लैपटॉप": "laptop",
    "ऑफिस": "office", "दफ़्तर": "daftar", "कार्यालय": "karyalay", "स्कूल": "school", "कॉलेज": "college",
    "अस्पताल": "aspatal", "हॉस्पिटल": "hospital", "डॉक्टर": "doctor", "मरीज़": "mareez", "दवा": "dawa", "दवाइयाँ": "dawaiyaan",
    "स्टेशन": "station", "हवाई अड्डा": "airport", "एयरपोर्ट": "airport", "मेट्रो": "metro",
    "ट्रेन": "train", "रेलगाड़ी": "train", "बस": "bus", "कार": "car", "गाड़ी": "gaadi", "ऑटो": "auto", "टैक्सी": "taxi",
    "ट्रैफिक": "traffic", "सिग्नल": "signal", "सड़क": "sadak", "रोड": "road", "रास्ता": "raasta",
    "नाश्ता": "breakfast", "ब्रेकफास्ट": "breakfast", "लंच": "lunch", "डिनर": "dinner",
    "चाय": "chai", "कॉफ़ी": "coffee", "कॉफी": "coffee", "दूध": "doodh", "पानी": "paani",
    "खाना": "khana", "भोजन": "bhojan", "रोटी": "roti", "चावल": "chawal", "सब्ज़ी": "sabzi", "फल": "phal",
    "सेब": "seb", "केला": "kela", "आम": "aam", "संतरा": "santra",
    "पार्टी": "party", "मीटिंग": "meeting", "प्रोजेक्ट": "project", "पार्क": "park", "बैंक": "bank", "मॉल": "mall",
    "फिल्म": "movie", "मूवी": "movie", "सिनेमा": "cinema", "थिएटर": "theater",
    "मैसेज": "message", "ईमेल": "email", "इंटरनेट": "internet", "वेबसाइट": "website", "पासवर्ड": "password",
    "नमक": "namak", "नमकदानी": "salt shaker", "चीनी": "cheeni", "बर्फ": "ice", "बर्फबारी": "snowfall",
    "घड़ी": "ghadi", "वॉच": "watch", "समय": "samay", "वक़्त": "waqt", "घंटा": "ghanta", "घंटे": "ghante", "मिनट": "minute",
    "दिन": "din", "रात": "raat", "सुबह": "subah", "शाम": "shaam", "दोपहर": "dopahar", "साल": "saal", "महीना": "maheena", "हफ़्ता": "hafta",
    "दोस्त": "dost", "मित्र": "mitra", "भाई": "bhai", "बहन": "behen", "माता": "mata", "पिता": "pita", "माँ": "maa", "पापा": "papa",
    "परिवार": "parivaar", "लोग": "log", "बच्चा": "bachha", "बच्चे": "bachhe", "लड़का": "ladka", "लड़की": "ladki", "आदमी": "aadmi", "महिला": "mahila", "औरत": "aurat",
    "नाम": "naam", "काम": "kaam", "बात": "baat", "बातें": "baatein", "सवाल": "sawal", "प्रश्न": "prashn", "जवाब": "jawab", "उत्तर": "uttar",
    "मदद": "madad", "सहायता": "sahayata", "सलाह": "salah", "आदेश": "aadesh", "अनुरोध": "request",
    "अच्छा": "achha", "अच्छी": "achhi", "अच्छे": "achhe", "बुरा": "bura", "बुरी": "buri", "बुरे": "bure",
    "बड़ा": "bada", "बड़ी": "badi", "बड़े": "bade", "छोटा": "chhota", "छोटी": "chhoti", "छोटे": "chhote",
    "नया": "naya", "नई": "nayi", "नए": "naye", "पुराना": "purana", "पुरानी": "purani", "पुराने": "purane",
    "सुंदर": "sundar", "साफ़": "saaf", "गंदा": "ganda", "सही": "sahi", "गलत": "galat",
    "आसान": "aasan", "मुश्किल": "mushkil", "कठिन": "kathin", "ज़रूरी": "zaroori", "महत्वपूर्ण": "zaroori",
    "पहला": "pehla", "पहली": "pehli", "दूसरे": "doosre", "दूसरा": "doosra", "दूसरी": "doosri", "तीसरा": "teesra", "तीसरी": "teesri", "तीसरे": "teesre", "आखिरी": "aakhiri",
    "दिल्ली": "Delhi", "जयपुर": "Jaipur", "मुंबई": "Mumbai", "भारत": "Bharat", "अंग्रेज़ी": "English", "अंग्रेजी": "English",
    "हिंदी": "Hindi", "फ्रेंच": "French", "स्पैनिश": "Spanish", "जर्मन": "German",
    "कुत्ते": "Kutte", "कुत्ता": "Kutta", "कुत्तों": "Kutton", "बिल्ली": "Billi", "बिल्लियाँ": "Billiyan",
    "पेड़": "ped", "पेड़ों": "pedon", "पौधा": "paudha", "पौधे": "paudhe", "फूल": "phool", "पत्ती": "patti", "पत्तियाँ": "pattiyan",
    "नदी": "nadi", "नदियों": "nadiyon", "समुद्र": "samudra", "पहाड़": "pahaad", "पर्वत": "parvat",
    "सूरज": "Suraj", "चाँद": "Chaand", "तारे": "Taare", "आसमान": "Aasman", "पृथ्वी": "Prithvi", "दुनिया": "duniya",
    "हवा": "hawa", "बारिश": "baarish", "मौसम": "mausam", "गर्मी": "garmi", "सर्दी": "sardi",
    "कपड़े": "kapde", "दुकानदार": "dukaandar", "कीमत": "keemat", "नाप": "naap", "दुकान": "dukaan",
    "पर्ची": "parchi", "अंतराल": "interval", "आवृत्ति": "frequency", "गोली": "goli", "गोलियाँ": "goliyan",
    "दो": "do", "तीन": "teen", "चार": "chaar", "पाँच": "paanch", "छह": "chheh", "सात": "saat", "आठ": "aath", "नौ": "nau", "दस": "das",
    "एक": "ek", "दोनों": "dono", "तीनों": "teeno", "चारों": "chaaro",
}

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

def transliterate_token(token):
    clean = token.strip("।,?!:;\"'\u201c\u201d()[]{}—–/-*")
    if not clean:
        return token
    if clean in VOCAB:
        return token.replace(clean, VOCAB[clean])
    
    out = []
    chars = list(clean)
    n = len(chars)
    i = 0
    while i < n:
        c = chars[i]
        if i + 1 < n and chars[i+1] == "़":
            comb = c + "़"
            if comb in DEVA_CONSONANTS:
                c = comb
                i += 1
        
        if c in DEVA_VOWELS:
            out.append(DEVA_VOWELS[c])
        elif c in DEVA_MATRAS:
            out.append(DEVA_MATRAS[c])
        elif c in DEVA_CONSONANTS:
            cons = DEVA_CONSONANTS[c]
            next_c = chars[i+1] if i + 1 < n else None
            if next_c == "्":
                out.append(cons)
                i += 1
            elif next_c in DEVA_MATRAS:
                out.append(cons)
            elif next_c in ("ं", "ँ"):
                out.append(cons + "a")
            elif next_c is None:
                out.append(cons)
            elif i + 2 < n and chars[i+2] in DEVA_MATRAS and chars[i+1] in DEVA_CONSONANTS:
                out.append(cons)
            else:
                out.append(cons + "a")
        elif c in ("ं", "ँ"):
            if out and out[-1].endswith(("a", "e", "i", "o", "u", "ee", "oo", "ai", "au")):
                out.append("n")
            else:
                out.append("an")
        elif c == "ः":
            out.append("h")
        else:
            out.append(c)
        i += 1
    
    res = "".join(out)
    res = re.sub(r"aaa+", "aa", res)
    res = re.sub(r"eee+", "ee", res)
    res = re.sub(r"ooo+", "oo", res)
    return token.replace(clean, res)

def convert_full_text(text):
    text = text.replace("।", ".")
    text = text.replace("॥", ".")
    def repl(m):
        return transliterate_token(m.group(0))
    result = re.sub(r"[\u0900-\u097F]+", repl, text)
    result = re.sub(r"\s+\.", ".", result)
    result = re.sub(r"\s+\?", "?", result)
    result = re.sub(r"\s+!", "!", result)
    result = re.sub(r"\s+,", ",", result)
    return result

def process_all_files():
    pattern = re.compile(r"[\u0900-\u097F]")
    files = glob.glob("app/src/main/**/*.kt", recursive=True)
    converted_count = 0
    
    for fpath in files:
        with open(fpath, "r", encoding="utf-8") as fp:
            content = fp.read()
        
        if pattern.search(content):
            new_content = convert_full_text(content)
            with open(fpath, "w", encoding="utf-8") as fp:
                fp.write(new_content)
            print(f"Processed: {fpath}")
            converted_count += 1
            
    print(f"Successfully converted {converted_count} files.")

if __name__ == "__main__":
    process_all_files()
