package com.example.translator.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.translator.model.Language;
import com.example.translator.repository.LanguageRepository;

import jakarta.annotation.PostConstruct;

@Service
public class LanguageService {

    @Autowired
    private LanguageRepository languageRepository;

    /**
     * Initialize database with languages and translations
     */
    @PostConstruct
    @Transactional
    public void initializeLanguages() {
        // Only initialize if database is empty
        if (languageRepository.count() == 0) {
            // Add Indian Languages
            addIndianLanguages();

            // Add Foreign Languages
            addForeignLanguages();

            System.out.println("✅ Languages initialized successfully!");
        }
    }

    /**
     * Add all Indian languages to database
     */
    private void addIndianLanguages() {
        // Hindi
        Language hindi = new Language("hi", "Hindi", "हिन्दी", "🇮🇳");
        hindi.setRegion("Indian");
        Map<String, String> hiDict = new HashMap<>();
        hiDict.put("hello", "नमस्ते");
        hiDict.put("how are you", "आप कैसे हैं");
        hiDict.put("my name is", "मेरा नाम");
        hiDict.put("thank you", "धन्यवाद");
        hiDict.put("good morning", "सुप्रभात");
        hiDict.put("good night", "शुभ रात्रि");
        hiDict.put("where", "कहाँ");
        hiDict.put("what", "क्या");
        hiDict.put("when", "कब");
        hiDict.put("why", "क्यों");
        hiDict.put("how", "कैसे");
        hiDict.put("eat", "खाना खाएं");
        hiDict.put("dinner", "रात का खाना");
        hiDict.put("lunch", "दोपहर का भोजन");
        hiDict.put("breakfast", "नाश्ता");
        hiDict.put("restaurant", "रेस्तरां");
        hiDict.put("food", "खाना");
        hiDict.put("water", "पानी");
        hiDict.put("place", "जगह");
        hiDict.put("where should i eat dinner", "मुझे रात का खाना कहाँ खाना चाहिए");
        hiDict.put("in this place", "इस जगह में");
        hindi.setDictionary(hiDict);
        languageRepository.save(hindi);

        // Bengali
        Language bengali = new Language("bn", "Bengali", "বাংলা", "🇮🇳");
        bengali.setRegion("Indian");
        Map<String, String> bnDict = new HashMap<>();
        bnDict.put("hello", "নমস্কার");
        bnDict.put("how are you", "আপনি কেমন আছেন");
        bnDict.put("my name is", "আমার নাম");
        bnDict.put("thank you", "ধন্যবাদ");
        bnDict.put("good morning", "সুপ্রভাত");
        bnDict.put("good night", "শুভ রাত্রি");
        bnDict.put("where", "কোথায়");
        bnDict.put("what", "কী");
        bnDict.put("when", "কখন");
        bnDict.put("why", "কেন");
        bnDict.put("how", "কেমন");
        bnDict.put("eat", "খাওয়া");
        bnDict.put("dinner", "রাতের খাবার");
        bnDict.put("lunch", "দুপুরের খাবার");
        bnDict.put("breakfast", "সকালের নাস্তা");
        bnDict.put("food", "খাবার");
        bnDict.put("water", "পানি");
        bnDict.put("place", "জায়গা");
        bnDict.put("where should i eat dinner", "আমি কোথায় রাতের খাবার খাব");
        bengali.setDictionary(bnDict);
        languageRepository.save(bengali);

        // Telugu
        Language telugu = new Language("te", "Telugu", "తెలుగు", "🇮🇳");
        telugu.setRegion("Indian");
        Map<String, String> teDict = new HashMap<>();
        teDict.put("hello", "హలో");
        teDict.put("how are you", "మీరు ఎలా ఉన్నారు");
        teDict.put("my name is", "నా పేరు");
        teDict.put("thank you", "ధన్యవాదాలు");
        teDict.put("good morning", "శుభోదయం");
        teDict.put("good night", "శుభ రాత్రి");
        teDict.put("where", "ఎక్కడ");
        teDict.put("what", "ఏమిటి");
        teDict.put("when", "ఎప్పుడు");
        teDict.put("why", "ఎందుకు");
        teDict.put("how", "ఎలా");
        teDict.put("eat", "తినండి");
        teDict.put("dinner", "రాత్రి భోజనం");
        teDict.put("lunch", "మధ్యాహ్న భోజనం");
        teDict.put("breakfast", "అల్పాహారం");
        teDict.put("food", "ఆహారం");
        teDict.put("water", "నీరు");
        teDict.put("place", "స్థలం");
        teDict.put("where should i eat dinner", "నేను రాత్రి భోజనం ఎక్కడ చేయాలి");
        telugu.setDictionary(teDict);
        languageRepository.save(telugu);

        // Marathi
        Language marathi = new Language("mr", "Marathi", "मराठी", "🇮🇳");
        marathi.setRegion("Indian");
        Map<String, String> mrDict = new HashMap<>();
        mrDict.put("hello", "नमस्कार");
        mrDict.put("how are you", "तू कसा आहेस");
        mrDict.put("my name is", "माझे नाव");
        mrDict.put("thank you", "धन्यवाद");
        mrDict.put("good morning", "शुभ प्रभात");
        mrDict.put("good night", "शुभ रात्री");
        mrDict.put("where", "कुठे");
        mrDict.put("what", "काय");
        mrDict.put("when", "केव्हा");
        mrDict.put("why", "का");
        mrDict.put("how", "कसे");
        mrDict.put("eat", "खा");
        mrDict.put("dinner", "रात्रीचे जेवण");
        mrDict.put("lunch", "दुपारचे जेवण");
        mrDict.put("breakfast", "नाश्ता");
        mrDict.put("food", "अन्न");
        mrDict.put("water", "पाणी");
        mrDict.put("place", "जागा");
        mrDict.put("where should i eat dinner", "मी रात्रीचे जेवण कुठे करावे");
        marathi.setDictionary(mrDict);
        languageRepository.save(marathi);

        // Tamil
        Language tamil = new Language("ta", "Tamil", "தமிழ்", "🇮🇳");
        tamil.setRegion("Indian");
        Map<String, String> taDict = new HashMap<>();
        taDict.put("hello", "வணக்கம்");
        taDict.put("how are you", "நீங்கள் எப்படி இருக்கிறீர்கள்");
        taDict.put("my name is", "என் பெயர்");
        taDict.put("thank you", "நன்றி");
        taDict.put("good morning", "காலை வணக்கம்");
        taDict.put("good night", "இரவு வணக்கம்");
        taDict.put("where", "எங்கே");
        taDict.put("what", "என்ன");
        taDict.put("when", "எப்போது");
        taDict.put("why", "ஏன்");
        taDict.put("how", "எப்படி");
        taDict.put("eat", "சாப்பிடு");
        taDict.put("dinner", "இரவு உணவு");
        taDict.put("lunch", "மதிய உணவு");
        taDict.put("breakfast", "காலை உணவு");
        taDict.put("food", "உணவு");
        taDict.put("water", "தண்ணீர்");
        taDict.put("place", "இடம்");
        taDict.put("where should i eat dinner", "நான் இரவு உணவை எங்கே சாப்பிட வேண்டும்");
        tamil.setDictionary(taDict);
        languageRepository.save(tamil);

        // Gujarati
        Language gujarati = new Language("gu", "Gujarati", "ગુજરાતી", "🇮🇳");
        gujarati.setRegion("Indian");
        Map<String, String> guDict = new HashMap<>();
        guDict.put("hello", "નમસ્તે");
        guDict.put("how are you", "તમે કેમ છો");
        guDict.put("my name is", "મારું નામ");
        guDict.put("thank you", "આભાર");
        guDict.put("good morning", "સુપ્રભાત");
        guDict.put("good night", "શુભ રાત્રિ");
        guDict.put("where", "ક્યાં");
        guDict.put("what", "શું");
        guDict.put("when", "ક્યારે");
        guDict.put("why", "કેમ");
        guDict.put("how", "કેવી રીતે");
        guDict.put("eat", "ખાવું");
        guDict.put("dinner", "રાત્રિભોજન");
        guDict.put("lunch", "બપોરનું ભોજન");
        guDict.put("breakfast", "નાસ્તો");
        guDict.put("food", "ખોરાક");
        guDict.put("water", "પાણી");
        guDict.put("place", "સ્થળ");
        guDict.put("where should i eat dinner", "મારે રાત્રિભોજન ક્યાં કરવું જોઈએ");
        gujarati.setDictionary(guDict);
        languageRepository.save(gujarati);

        // Kannada
        Language kannada = new Language("kn", "Kannada", "ಕನ್ನಡ", "🇮🇳");
        kannada.setRegion("Indian");
        Map<String, String> knDict = new HashMap<>();
        knDict.put("hello", "ನಮಸ್ಕಾರ");
        knDict.put("how are you", "ನೀವು ಹೇಗಿದ್ದೀರಿ");
        knDict.put("my name is", "ನನ್ನ ಹೆಸರು");
        knDict.put("thank you", "ಧನ್ಯವಾದಗಳು");
        knDict.put("good morning", "ಶುಭೋದಯ");
        knDict.put("good night", "ಶುಭ ರಾತ್ರಿ");
        knDict.put("where", "ಎಲ್ಲಿ");
        knDict.put("what", "ಏನು");
        knDict.put("when", "ಯಾವಾಗ");
        knDict.put("why", "ಏಕೆ");
        knDict.put("how", "ಹೇಗೆ");
        knDict.put("eat", "ತಿನ್ನಿರಿ");
        knDict.put("dinner", "ರಾತ್ರಿ ಊಟ");
        knDict.put("lunch", "ಮಧ್ಯಾಹ್ನ ಊಟ");
        knDict.put("breakfast", "ಉಪಹಾರ");
        knDict.put("food", "ಆಹಾರ");
        knDict.put("water", "ನೀರು");
        knDict.put("place", "ಸ್ಥಳ");
        knDict.put("where should i eat dinner", "ನಾನು ರಾತ್ರಿ ಊಟ ಎಲ್ಲಿ ಮಾಡಬೇಕು");
        kannada.setDictionary(knDict);
        languageRepository.save(kannada);

        // Malayalam
        Language malayalam = new Language("ml", "Malayalam", "മലയാളം", "🇮🇳");
        malayalam.setRegion("Indian");
        Map<String, String> mlDict = new HashMap<>();
        mlDict.put("hello", "ഹലോ");
        mlDict.put("how are you", "സുഖമാണോ");
        mlDict.put("my name is", "എന്റെ പേര്");
        mlDict.put("thank you", "നന്ദി");
        mlDict.put("good morning", "ശുഭോദയം");
        mlDict.put("good night", "ശുഭ രാത്രി");
        mlDict.put("where", "എവിടെ");
        mlDict.put("what", "എന്ത്");
        mlDict.put("when", "എപ്പോൾ");
        mlDict.put("why", "എന്തുകൊണ്ട്");
        mlDict.put("how", "എങ്ങനെ");
        mlDict.put("eat", "കഴിക്കുക");
        mlDict.put("dinner", "അത്താഴം");
        mlDict.put("lunch", "ഉച്ചഭക്ഷണം");
        mlDict.put("breakfast", "പ്രഭാത ഭക്ഷണം");
        mlDict.put("food", "ഭക്ഷണം");
        mlDict.put("water", "വെള്ളം");
        mlDict.put("place", "സ്ഥലം");
        mlDict.put("where should i eat dinner", "ഞാൻ എവിടെ അത്താഴം കഴിക്കണം");
        malayalam.setDictionary(mlDict);
        languageRepository.save(malayalam);

        // Odia
        Language odia = new Language("or", "Odia", "ଓଡ଼ିଆ", "🇮🇳");
        odia.setRegion("Indian");
        Map<String, String> orDict = new HashMap<>();
        orDict.put("hello", "ନମସ୍କାର");
        orDict.put("how are you", "କେମିତି ଅଛନ୍ତି");
        orDict.put("my name is", "ମୋର ନାମ");
        orDict.put("thank you", "ଧନ୍ୟବାଦ");
        orDict.put("good morning", "ସୁପ୍ରଭାତ");
        orDict.put("good night", "ଶୁଭ ରାତ୍ରି");
        orDict.put("where", "କେଉଁଠାରେ");
        orDict.put("what", "କଣ");
        orDict.put("when", "କେବେ");
        orDict.put("why", "କାହିଁକି");
        orDict.put("how", "କେମିତି");
        orDict.put("eat", "ଖାଆନ୍ତୁ");
        orDict.put("dinner", "ରାତ୍ରି ଭୋଜନ");
        orDict.put("lunch", "ମଧ୍ୟାହ୍ନ ଭୋଜନ");
        orDict.put("breakfast", "ଜଳଖିଆ");
        orDict.put("food", "ଖାଦ୍ୟ");
        orDict.put("water", "ପାଣି");
        orDict.put("place", "ସ୍ଥାନ");
        orDict.put("where should i eat dinner", "ମୁଁ ରାତ୍ରି ଭୋଜନ କେଉଁଠାରେ କରିବି");
        odia.setDictionary(orDict);
        languageRepository.save(odia);

        // Punjabi
        Language punjabi = new Language("pa", "Punjabi", "ਪੰਜਾਬੀ", "🇮🇳");
        punjabi.setRegion("Indian");
        Map<String, String> paDict = new HashMap<>();
        paDict.put("hello", "ਸਤ ਸ੍ਰੀ ਅਕਾਲ");
        paDict.put("how are you", "ਤੁਸੀਂ ਕਿਵੇਂ ਹੋ");
        paDict.put("my name is", "ਮੇਰਾ ਨਾਮ");
        paDict.put("thank you", "ਧੰਨਵਾਦ");
        paDict.put("good morning", "ਸ਼ੁਭ ਸਵੇਰ");
        paDict.put("good night", "ਸ਼ੁਭ ਰਾਤ");
        paDict.put("where", "ਕਿੱਥੇ");
        paDict.put("what", "ਕੀ");
        paDict.put("when", "ਕਦੋਂ");
        paDict.put("why", "ਕਿਉਂ");
        paDict.put("how", "ਕਿਵੇਂ");
        paDict.put("eat", "ਖਾਓ");
        paDict.put("dinner", "ਰਾਤ ਦਾ ਖਾਣਾ");
        paDict.put("lunch", "ਦੁਪਹਿਰ ਦਾ ਖਾਣਾ");
        paDict.put("breakfast", "ਨਾਸ਼ਤਾ");
        paDict.put("food", "ਭੋਜਨ");
        paDict.put("water", "ਪਾਣੀ");
        paDict.put("place", "ਜਗ੍ਹਾ");
        paDict.put("where should i eat dinner", "ਮੈਨੂੰ ਰਾਤ ਦਾ ਖਾਣਾ ਕਿੱਥੇ ਖਾਣਾ ਚਾਹੀਦਾ ਹੈ");
        punjabi.setDictionary(paDict);
        languageRepository.save(punjabi);

        // Urdu
        Language urdu = new Language("ur", "Urdu", "اردو", "🇮🇳");
        urdu.setRegion("Indian");
        Map<String, String> urDict = new HashMap<>();
        urDict.put("hello", "السلام علیکم");
        urDict.put("how are you", "آپ کیسے ہیں");
        urDict.put("my name is", "میرا نام");
        urDict.put("thank you", "شکریہ");
        urDict.put("good morning", "صبح بخیر");
        urDict.put("good night", "شب بخیر");
        urDict.put("where", "کہاں");
        urDict.put("what", "کیا");
        urDict.put("when", "کب");
        urDict.put("why", "کیوں");
        urDict.put("how", "کیسے");
        urDict.put("eat", "کھائیں");
        urDict.put("dinner", "رات کا کھانا");
        urDict.put("lunch", "دوپہر کا کھانا");
        urDict.put("breakfast", "ناشتہ");
        urDict.put("food", "کھانا");
        urDict.put("water", "پانی");
        urDict.put("place", "جگہ");
        urDict.put("where should i eat dinner", "مجھے رات کا کھانا کہاں کھانا چاہیے");
        urdu.setDictionary(urDict);
        languageRepository.save(urdu);
    }

    /**
     * Add foreign languages to database
     */
    private void addForeignLanguages() {
        // English
        Language english = new Language("en", "English", "English", "🇬🇧");
        english.setRegion("European");
        Map<String, String> enDict = new HashMap<>();
        enDict.put("hello", "hello");
        enDict.put("how are you", "how are you");
        enDict.put("thank you", "thank you");
        enDict.put("good morning", "good morning");
        enDict.put("good night", "good night");
        enDict.put("where", "where");
        enDict.put("what", "what");
        enDict.put("when", "when");
        enDict.put("why", "why");
        enDict.put("how", "how");
        enDict.put("eat", "eat");
        enDict.put("dinner", "dinner");
        english.setDictionary(enDict);
        languageRepository.save(english);

        // Spanish
        Language spanish = new Language("es", "Spanish", "Español", "🇪🇸");
        spanish.setRegion("European");
        Map<String, String> esDict = new HashMap<>();
        esDict.put("hello", "hola");
        esDict.put("how are you", "cómo estás");
        esDict.put("my name is", "me llamo");
        esDict.put("thank you", "gracias");
        esDict.put("good morning", "buenos días");
        esDict.put("good night", "buenas noches");
        esDict.put("where", "dónde");
        esDict.put("what", "qué");
        esDict.put("when", "cuándo");
        esDict.put("why", "por qué");
        esDict.put("how", "cómo");
        esDict.put("eat", "comer");
        esDict.put("dinner", "cena");
        esDict.put("lunch", "almuerzo");
        esDict.put("breakfast", "desayuno");
        esDict.put("food", "comida");
        esDict.put("water", "agua");
        esDict.put("place", "lugar");
        esDict.put("where should i eat dinner", "dónde debería cenar");
        spanish.setDictionary(esDict);
        languageRepository.save(spanish);

        // French
        Language french = new Language("fr", "French", "Français", "🇫🇷");
        french.setRegion("European");
        Map<String, String> frDict = new HashMap<>();
        frDict.put("hello", "bonjour");
        frDict.put("how are you", "comment allez-vous");
        frDict.put("my name is", "je m'appelle");
        frDict.put("thank you", "merci");
        frDict.put("good morning", "bonjour");
        frDict.put("good night", "bonne nuit");
        frDict.put("where", "où");
        frDict.put("what", "que");
        frDict.put("when", "quand");
        frDict.put("why", "pourquoi");
        frDict.put("how", "comment");
        frDict.put("eat", "manger");
        frDict.put("dinner", "dîner");
        frDict.put("lunch", "déjeuner");
        frDict.put("breakfast", "petit-déjeuner");
        frDict.put("food", "nourriture");
        frDict.put("water", "eau");
        frDict.put("place", "endroit");
        frDict.put("where should i eat dinner", "où devrais-je dîner");
        french.setDictionary(frDict);
        languageRepository.save(french);

        // German
        Language german = new Language("de", "German", "Deutsch", "🇩🇪");
        german.setRegion("European");
        Map<String, String> deDict = new HashMap<>();
        deDict.put("hello", "hallo");
        deDict.put("how are you", "wie geht es dir");
        deDict.put("my name is", "ich heiße");
        deDict.put("thank you", "danke");
        deDict.put("good morning", "guten Morgen");
        deDict.put("good night", "gute Nacht");
        deDict.put("where", "wo");
        deDict.put("what", "was");
        deDict.put("when", "wann");
        deDict.put("why", "warum");
        deDict.put("how", "wie");
        deDict.put("eat", "essen");
        deDict.put("dinner", "Abendessen");
        deDict.put("lunch", "Mittagessen");
        deDict.put("breakfast", "Frühstück");
        deDict.put("food", "Essen");
        deDict.put("water", "Wasser");
        deDict.put("place", "Ort");
        deDict.put("where should i eat dinner", "wo soll ich zu Abend essen");
        german.setDictionary(deDict);
        languageRepository.save(german);

        // Japanese
        Language japanese = new Language("ja", "Japanese", "日本語", "🇯🇵");
        japanese.setRegion("Asian");
        Map<String, String> jaDict = new HashMap<>();
        jaDict.put("hello", "こんにちは");
        jaDict.put("how are you", "お元気ですか");
        jaDict.put("my name is", "私の名前は");
        jaDict.put("thank you", "ありがとう");
        jaDict.put("good morning", "おはようございます");
        jaDict.put("good night", "おやすみなさい");
        jaDict.put("where", "どこ");
        jaDict.put("what", "何");
        jaDict.put("when", "いつ");
        jaDict.put("why", "なぜ");
        jaDict.put("how", "どのように");
        jaDict.put("eat", "食べる");
        jaDict.put("dinner", "夕食");
        jaDict.put("lunch", "昼食");
        jaDict.put("breakfast", "朝食");
        jaDict.put("food", "食べ物");
        jaDict.put("water", "水");
        jaDict.put("place", "場所");
        jaDict.put("where should i eat dinner", "どこで夕食を食べるべきですか");
        japanese.setDictionary(jaDict);
        languageRepository.save(japanese);

        // Chinese
        Language chinese = new Language("zh", "Chinese", "中文", "🇨🇳");
        chinese.setRegion("Asian");
        Map<String, String> zhDict = new HashMap<>();
        zhDict.put("hello", "你好");
        zhDict.put("how are you", "你好吗");
        zhDict.put("my name is", "我叫");
        zhDict.put("thank you", "谢谢");
        zhDict.put("good morning", "早上好");
        zhDict.put("good night", "晚安");
        zhDict.put("where", "哪里");
        zhDict.put("what", "什么");
        zhDict.put("when", "什么时候");
        zhDict.put("why", "为什么");
        zhDict.put("how", "怎么");
        zhDict.put("eat", "吃");
        zhDict.put("dinner", "晚餐");
        zhDict.put("lunch", "午餐");
        zhDict.put("breakfast", "早餐");
        zhDict.put("food", "食物");
        zhDict.put("water", "水");
        zhDict.put("place", "地方");
        zhDict.put("where should i eat dinner", "我应该在哪里吃晚餐");
        chinese.setDictionary(zhDict);
        languageRepository.save(chinese);

        // Arabic
        Language arabic = new Language("ar", "Arabic", "العربية", "🇸🇦");
        arabic.setRegion("Middle Eastern");
        Map<String, String> arDict = new HashMap<>();
        arDict.put("hello", "مرحبا");
        arDict.put("how are you", "كيف حالك");
        arDict.put("my name is", "اسمي");
        arDict.put("thank you", "شكرا");
        arDict.put("good morning", "صباح الخير");
        arDict.put("good night", "تصبح على خير");
        arDict.put("where", "أين");
        arDict.put("what", "ماذا");
        arDict.put("when", "متى");
        arDict.put("why", "لماذا");
        arDict.put("how", "كيف");
        arDict.put("eat", "أكل");
        arDict.put("dinner", "عشاء");
        arDict.put("lunch", "غداء");
        arDict.put("breakfast", "فطور");
        arDict.put("food", "طعام");
        arDict.put("water", "ماء");
        arDict.put("place", "مكان");
        arDict.put("where should i eat dinner", "أين يجب أن أتناول العشاء");
        arabic.setDictionary(arDict);
        languageRepository.save(arabic);

        // Russian
        Language russian = new Language("ru", "Russian", "Русский", "🇷🇺");
        russian.setRegion("European");
        Map<String, String> ruDict = new HashMap<>();
        ruDict.put("hello", "здравствуйте");
        ruDict.put("how are you", "как дела");
        ruDict.put("my name is", "меня зовут");
        ruDict.put("thank you", "спасибо");
        ruDict.put("good morning", "доброе утро");
        ruDict.put("good night", "спокойной ночи");
        ruDict.put("where", "где");
        ruDict.put("what", "что");
        ruDict.put("when", "когда");
        ruDict.put("why", "почему");
        ruDict.put("how", "как");
        ruDict.put("eat", "есть");
        ruDict.put("dinner", "ужин");
        ruDict.put("lunch", "обед");
        ruDict.put("breakfast", "завтрак");
        ruDict.put("food", "еда");
        ruDict.put("water", "вода");
        ruDict.put("place", "место");
        ruDict.put("where should i eat dinner", "где я должен поужинать");
        russian.setDictionary(ruDict);
        languageRepository.save(russian);
    }

    /**
     * Get all languages
     */
    public List<Language> getAllLanguages() {
        return languageRepository.findAll();
    }

    /**
     * Get Indian languages
     */
    public List<Language> getIndianLanguages() {
        return languageRepository.findIndianLanguages();
    }

    /**
     * Get language by code
     */
    public Optional<Language> getLanguageByCode(String code) {
        return languageRepository.findByCode(code);
    }

    /**
     * Add new word to dictionary
     */
    @Transactional
    public boolean addWordToDictionary(String languageCode, String englishWord, String translatedWord) {
        Optional<Language> langOpt = languageRepository.findByCode(languageCode);
        if (langOpt.isPresent()) {
            Language lang = langOpt.get();
            lang.getDictionary().put(englishWord.toLowerCase(), translatedWord);
            languageRepository.save(lang);
            return true;
        }
        return false;
    }

    /**
     * Add multiple words to dictionary
     */
    @Transactional
    public boolean addBulkWords(String languageCode, Map<String, String> words) {
        Optional<Language> langOpt = languageRepository.findByCode(languageCode);
        if (langOpt.isPresent()) {
            Language lang = langOpt.get();
            for (Map.Entry<String, String> entry : words.entrySet()) {
                lang.getDictionary().put(entry.getKey().toLowerCase(), entry.getValue());
            }
            languageRepository.save(lang);
            return true;
        }
        return false;
    }

    /**
     * Get translation for a word
     */
    public Optional<String> getTranslation(String languageCode, String word) {
        return languageRepository.getTranslation(languageCode, word.toLowerCase());
    }

    /**
     * Get language statistics
     */
    public Map<String, Object> getLanguageStats() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalLanguages", languageRepository.count());
        stats.put("indianLanguages", languageRepository.findIndianLanguages().size());
        return stats;
    }
}