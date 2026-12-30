package com.suvia.proverbs.database;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;

import java.util.HashMap;
import java.util.Map;

public final class ProverbSeedData {
    private ProverbSeedData() {
    }

    public static void seedDatabase(SQLiteDatabase db) {
        Map<String, Long> categoryIds = new HashMap<>();
        categoryIds.put("Wisdom", insertCategory(db, "Wisdom", "அறிவு", "wisdom"));
        categoryIds.put("Hard Work", insertCategory(db, "Hard Work", "உழைப்பு", "work"));
        categoryIds.put("Unity", insertCategory(db, "Unity", "ஒற்றுமை", "unity"));
        categoryIds.put("Patience", insertCategory(db, "Patience", "பொறுமை", "patience"));
        categoryIds.put("Friendship", insertCategory(db, "Friendship", "நட்பு", "friendship"));
        categoryIds.put("Truth & Virtue", insertCategory(db, "Truth & Virtue", "வாய்மை", "truth"));
        categoryIds.put("Time", insertCategory(db, "Time", "காலம்", "time"));
        categoryIds.put("Gratitude", insertCategory(db, "Gratitude", "நன்றி", "gratitude"));

        long now = System.currentTimeMillis();

        // Wisdom (6)
        insertProverb(db, categoryIds.get("Wisdom"),
                "கற்றது கைமண்ணளவு, கல்லாதது உலகளவு",
                "Katrathu kaimannalavu, kallathathu ulagalavu",
                "What one has learned is a handful of sand; what remains unlearned is the size of the world.",
                "The more you learn, the more you realize how little you know.",
                "True wisdom begins with humility and lifelong curiosity.",
                "நாம் கற்றுக்கொண்டது மிகக் குறைவு; கற்றுக்கொள்ள வேண்டியது கடல் போலப் பெரியது.",
                "After winning the science fair, Meera remembered she still had much more to learn.",
                1, now);
        insertProverb(db, categoryIds.get("Wisdom"),
                "அறிவே ஆற்றல்",
                "Arive aatral",
                "Knowledge itself is strength.",
                "Knowledge is power.",
                "Education and understanding empower people to solve problems wisely.",
                "கல்வியும் அறிவும் மனிதனுக்கு மிகப்பெரிய வலிமையைத் தரும்.",
                "Before starting the business, he studied the market because knowledge is power.",
                1, now);
        insertProverb(db, categoryIds.get("Wisdom"),
                "மின்னுவதெல்லாம் பொன்னல்ல",
                "Minnuvathellam ponnalla",
                "Not everything that sparkles is gold.",
                "All that glitters is not gold.",
                "Appearances can be deceiving; judge value by substance, not shine.",
                "வெளியே அழகாகத் தோன்றும் அனைத்தும் உண்மையில் உயர்ந்தவை அல்ல.",
                "The cheap gadget looked luxurious online, proving all that glitters is not gold.",
                1, now);
        insertProverb(db, categoryIds.get("Wisdom"),
                "ஆழம் தெரியாமல் காலை விடாதே",
                "Aazham theriyaamal kaalai vidaadhe",
                "Do not step into water without knowing its depth.",
                "Look before you leap.",
                "Understand the risks thoroughly before committing to an action.",
                "ஒரு செயலின் விளைவுகளை அறியாமல் அதில் இறங்கக் கூடாது.",
                "Read the contract carefully before signing—look before you leap.",
                2, now);
        insertProverb(db, categoryIds.get("Wisdom"),
                "குரைக்கும் நாய் கடிக்காது",
                "Kuraikkum naai kadikkaathu",
                "A dog that barks does not bite.",
                "Barking dogs seldom bite.",
                "People who make loud threats rarely carry them out.",
                "அதிகம் கத்தி மிரட்டுபவர்கள் பெரும்பாலும் பெரிய தீங்கு செய்வதில்லை.",
                "Ignore his angry threats during the debate; barking dogs seldom bite.",
                1, now);
        insertProverb(db, categoryIds.get("Wisdom"),
                "அகத்தின் அழகு முகத்தில் தெரியும்",
                "Agaththin azhagu mugaththil theriyum",
                "The beauty of the heart shows on the face.",
                "The face is the index of the mind.",
                "Inner kindness, calm, or worry naturally reflects in one's expression.",
                "மனதில் இருக்கும் எண்ணங்களும் குணமும் முகத்தில் பிரதிபலிக்கும்.",
                "Her warm smile reflected her generous spirit—the face is the index of the mind.",
                2, now);

        // Hard Work (6)
        insertProverb(db, categoryIds.get("Hard Work"),
                "சிறு துளி பெரு வெள்ளம்",
                "Siru thuli peru vellam",
                "Small drops gather to form a mighty flood.",
                "Little drops make the mighty ocean.",
                "Consistent small efforts or savings accumulate into great results.",
                "சிறிய முயற்சிகளும் சேமிப்புகளும் தொடர்ந்து சேர்ந்தால் பெரிய வெற்றி தரும்.",
                "Saving a little every week funded her college trip—little drops make the mighty ocean.",
                1, now);
        insertProverb(db, categoryIds.get("Hard Work"),
                "முயற்சி திருவினையாக்கும்",
                "Muyarchi thiruvinaiyaakkum",
                "Effort brings prosperity and blessing.",
                "Where there is a will, there is a way.",
                "Dedicated effort turns difficult goals into achievable success.",
                "தொடர்ந்து முயற்சி செய்தால் எந்தத் தடையையும் தாண்டி வெற்றி பெறலாம்.",
                "He practiced coding daily until he landed his first job.",
                1, now);
        insertProverb(db, categoryIds.get("Hard Work"),
                "தன் கையே தனக்கு உதவி",
                "Than kaiye thanakku udhavi",
                "One's own hand is one's best help.",
                "God helps those who help themselves.",
                "Self-reliance is the most dependable path to solving your challenges.",
                "மற்றவர்களை நம்பாமல் நாமே முயற்சி செய்வது சிறந்த வழியாகும்.",
                "Instead of waiting for favors, she learned to fix the bike herself.",
                1, now);
        insertProverb(db, categoryIds.get("Hard Work"),
                "சித்திரமும் கைப்பழக்கம் செந்தமிழும் நாப்பழக்கம்",
                "Chiththiramum kaipazhakkam senthamizhum naappazhakkam",
                "Art is mastered by hand practice; fine Tamil by tongue practice.",
                "Practice makes perfect.",
                "Mastery in any skill comes only through steady, repeated practice.",
                "எந்தக் கலையும் திறமையும் தொடர் பயிற்சியால் மட்டுமே கைகூடும்.",
                "She spoke fluent Tamil after months of daily conversation practice.",
                2, now);
        insertProverb(db, categoryIds.get("Hard Work"),
                "உழைப்பே உயர்வு தரும்",
                "Uzhaippe uyarvu tharum",
                "Hard work alone lifts one higher.",
                "No pain, no gain.",
                "Meaningful achievement requires sincere effort and perseverance.",
                "கடின உழைப்புதான் வாழ்க்கையில் உண்மையான முன்னேற்றத்தைத் தரும்.",
                "Training early every morning brought him the marathon medal.",
                1, now);
        insertProverb(db, categoryIds.get("Hard Work"),
                "அடி மேல் அடி வைத்தால் அம்மியும் நகரும்",
                "Adi mel adi vaiththaal ammiyum nagarum",
                "Strike repeatedly and even a grinding stone will move.",
                "Slow and steady wins the race.",
                "Persistent effort can overcome even the heaviest obstacles.",
                "விடாமுயற்சியுடன் செயல்பட்டால் மிகப் பெரிய சவால்களையும் வெல்லலாம்.",
                "Day by day, steady revision turned a tough subject into her strongest.",
                2, now);

        // Unity (6)
        insertProverb(db, categoryIds.get("Unity"),
                "ஒன்றுபட்டால் உண்டு வாழ்வு",
                "Ondrupattaal undu vaazhvu",
                "When united, life thrives.",
                "United we stand, divided we fall.",
                "Cooperation and unity bring strength, safety, and progress.",
                "ஒற்றுமையாக இருந்தால் மட்டுமே அனைவரும் வளமாக வாழ முடியும்.",
                "The neighbors cleaned the entire lake together in a single weekend.",
                1, now);
        insertProverb(db, categoryIds.get("Unity"),
                "கூடி வாழ்ந்தால் கோடி நன்மை",
                "Koodi vaazhnthaal kodi nanmai",
                "Living together brings countless blessings.",
                "Unity is strength.",
                "Shared effort and harmony multiply benefits for everyone.",
                "அனைவரும் இணைந்து செயல்பட்டால் பல மடங்கு நன்மை கிடைக்கும்.",
                "Sharing tools and skills helped the whole village harvest on time.",
                1, now);
        insertProverb(db, categoryIds.get("Unity"),
                "தனி மரம் தோப்பாகாது",
                "Thani maram thoppaagaathu",
                "A single tree cannot make a grove.",
                "No man is an island.",
                "One person alone cannot achieve what a supportive team can build.",
                "ஒருவரால் மட்டும் பெரிய மாற்றத்தை ஏற்படுத்த முடியாது; குழு ஒற்றுமை அவசியம்.",
                "Building the school library required teachers, parents, and students alike.",
                1, now);
        insertProverb(db, categoryIds.get("Unity"),
                "அளவுக்கு மிஞ்சினால் அமுதமும் நஞ்சு",
                "Alavukku minjinaal amudhamum nanju",
                "Even nectar turns poisonous in excess.",
                "Too much of anything is good for nothing.",
                "Balance and moderation keep good things harmonious and healthy.",
                "நல்ல விஷயமாயினும் அளவுக்கு மீறிப் போனால் தீமையாக மாறும்.",
                "Even studying needs healthy breaks to stay productive.",
                2, now);
        insertProverb(db, categoryIds.get("Unity"),
                "ஊர் கூடி தேர் இழுக்க வேண்டும்",
                "Oor koodi ther izhukka vendum",
                "The whole village must gather to pull the temple chariot.",
                "Many hands make light work.",
                "Big community tasks succeed when everyone contributes their share.",
                "பெரிய பணிகளைச் செய்ய அனைவரும் சேர்ந்து பங்கெடுக்க வேண்டும்.",
                "With twenty volunteers helping, the festival hall was ready in an hour.",
                2, now);
        insertProverb(db, categoryIds.get("Unity"),
                "பகிர்ந்து உண்ணும் பழக்கம்",
                "Pagirnthu unnum pazhakkam",
                "The habit of sharing a meal.",
                "Sharing is caring.",
                "Generosity strengthens community bonds and mutual trust.",
                "நம்மிடம் இருப்பதை மற்றவர்களுடன் பகிர்ந்து கொள்வது அன்பை வளர்க்கும்.",
                "He always packed extra lunch for classmates who forgot theirs.",
                1, now);

        // Patience (6)
        insertProverb(db, categoryIds.get("Patience"),
                "அவசரக்காரனுக்கு புத்தி மட்டு",
                "Avasarakkaaranukku puththi mattu",
                "A hurried person loses clear judgment.",
                "Haste makes waste.",
                "Rushing leads to avoidable mistakes and regrets.",
                "அவசரப்பட்டுச் செய்யும் செயல்களில் தவறுகள் அதிகம் ஏற்படும்.",
                "He rushed the math test and missed easy marks—haste makes waste.",
                1, now);
        insertProverb(db, categoryIds.get("Patience"),
                "பொறுத்தார் பூமி ஆள்வார்",
                "Poruththaar boomi aalvaar",
                "Those who are patient will rule the earth.",
                "Patience is a virtue.",
                "Calm endurance wins lasting rewards where anger fails.",
                "பொறுமையுடன் காத்திருப்பவர்கள் நிச்சயம் உயர்ந்த நிலையை அடைவார்கள்.",
                "Waiting calmly for the right opening helped her lead the team.",
                1, now);
        insertProverb(db, categoryIds.get("Patience"),
                "நிதானம் பிரதானம்",
                "Nidhaanam pradhaanam",
                "Composure is paramount.",
                "Slow down and stay calm.",
                "Steady focus under pressure prevents careless errors.",
                "எந்தச் சூழலிலும் பதற்றமடையாமல் நிதானமாகச் செயல்பட வேண்டும்.",
                "During the emergency drill, the captain kept everyone safe with composure.",
                1, now);
        insertProverb(db, categoryIds.get("Patience"),
                "கரைப்பார் கரைத்தால் கல்லும் கரையும்",
                "Karaippaar karaiththaal kallum karaiyum",
                "With patient persistence, even stone dissolves.",
                "Constant dripping wears away a stone.",
                "Gentle persistence achieves results that force cannot.",
                "பொறுமையான தொடர் முயற்சி கடினமான உள்ளத்தையும் மாற்றும்.",
                "Her patient mentoring gradually built confidence in the shy student.",
                3, now);
        insertProverb(db, categoryIds.get("Patience"),
                "பதறாத காரியம் சிதறாது",
                "Padharaadha kaariyam sidharaadhu",
                "Work done without panic never falls apart.",
                "More haste, less speed.",
                "Calm planning yields neat, dependable outcomes.",
                "பதற்றமின்றித் திட்டமிட்டுச் செய்யும் செயல் என்றும் தோற்காது.",
                "She organized her presentation calmly and delivered it smoothly.",
                2, now);
        insertProverb(db, categoryIds.get("Patience"),
                "மரத்தை வைத்தவன் தண்ணீர் ஊற்றுவான்",
                "Maraththai vaiththavan thanneer ootruvaan",
                "The one who planted the tree will water it.",
                "Every cloud has a silver lining.",
                "Stay hopeful and patient through tough seasons; help arrives in time.",
                "நம்பிக்கையோடும் பொறுமையோடும் இருந்தால் நமக்கான வழி திறக்கும்.",
                "Even after setbacks, he stayed patient until the opportunity returned.",
                2, now);

        // Friendship (6)
        insertProverb(db, categoryIds.get("Friendship"),
                "ஆபத்தில் உதவுபவனே உண்மையான நண்பன்",
                "Aabaththil udhavubavane unmaiyaana nanban",
                "He who helps in danger is the true friend.",
                "A friend in need is a friend indeed.",
                "Genuine friendship is proven during difficult times, not just celebrations.",
                "துன்ப காலத்தில் துணை நிற்பவனே உண்மையான நண்பன்.",
                "When his car broke down in the rain, Arun drove an hour to help.",
                1, now);
        insertProverb(db, categoryIds.get("Friendship"),
                "பூவோடு சேர்ந்த நாரும் மணக்கும்",
                "Poovodu serntha naarum manakkum",
                "Even the thread tied to flowers acquires fragrance.",
                "A man is known by the company he keeps.",
                "Good companions elevate our habits, values, and reputation.",
                "நல்லவர்களோடு பழகினால் நாமும் நல்ல குணங்களைப் பெறுவோம்.",
                "Joining a disciplined study group transformed his daily routine.",
                1, now);
        insertProverb(db, categoryIds.get("Friendship"),
                "உடுக்கை இழந்தவன் கைபோல",
                "Udukkai izhandhavan kaipola",
                "Like the hand rushing to hold a slipping garment.",
                "True friends stand by you instinctively.",
                "Inspired by Tirukkural: true friendship acts quickly to protect a friend.",
                "திருக்குறள் கருத்து: நண்பனின் துன்பத்தை உடனே தீர்க்க முன்வருவதே சிறந்த நட்பு.",
                "Before she even asked for help, her friend offered to proofread her thesis.",
                3, now);
        insertProverb(db, categoryIds.get("Friendship"),
                "நட்புக்கு வயதில்லை",
                "Natpukku vayadhillai",
                "Friendship has no age.",
                "True friendship knows no bounds.",
                "Kindness and mutual respect unite people across generations.",
                "உண்மையான நட்பிற்கு வயதோ எல்லையோ தடையாக இருப்பதில்லை.",
                "The retired teacher and his young neighbor became close chess partners.",
                1, now);
        insertProverb(db, categoryIds.get("Friendship"),
                "சொல்வதை விட செய்வது மேல்",
                "Solvadhai vida seivadhu mel",
                "Doing is better than merely speaking.",
                "Actions speak louder than words.",
                "Loyalty and care are shown through deeds, not empty promises.",
                "வெறும் வார்த்தைகளை விடச் செயல்களே ஒருவரின் உண்மையான அன்பைக் காட்டும்.",
                "Instead of saying 'get well soon', she brought homemade soup.",
                1, now);
        insertProverb(db, categoryIds.get("Friendship"),
                "எதிரிக்கும் இரக்கம் காட்டு",
                "Ethirikkum irakkam kaattu",
                "Show compassion even to an adversary.",
                "Forgive and forget.",
                "Mercy and forgiveness heal divisions and bring peace of mind.",
                "தவறு செய்தவர்களையும் மன்னிக்கும் குணம் மன அமைதியைத் தரும்.",
                "They apologized after the argument and rebuilt a stronger friendship.",
                2, now);

        // Truth & Virtue (6)
        insertProverb(db, categoryIds.get("Truth & Virtue"),
                "வாய்மையே வெல்லும்",
                "Vaaimaiye vellum",
                "Truth alone triumphs.",
                "Honesty is the best policy.",
                "Integrity may take longer, yet truth always endures in the end.",
                "எந்தச் சூழலிலும் உண்மையே இறுதியில் வெற்றி பெறும்.",
                "He admitted his mistake honestly and earned his manager's respect.",
                1, now);
        insertProverb(db, categoryIds.get("Truth & Virtue"),
                "தீதும் நன்றும் பிறர் தர வாரா",
                "Theedhum nandrum pirar thara vaaraa",
                "Neither good nor evil comes to us solely from others.",
                "As you sow, so shall you reap.",
                "Our own choices and actions shape the life we experience.",
                "நம்முடைய செயல்களின் விளைவுகளே நன்மை, தீமைகளாக நம்மை வந்தடைகின்றன.",
                "She chose kindness daily and built a circle of supportive peers.",
                2, now);
        insertProverb(db, categoryIds.get("Truth & Virtue"),
                "வினை விதைத்தவன் வினை அறுப்பான்",
                "Vinai vidhaiththavan vinai aruppaan",
                "One who sows deeds harvests deeds.",
                "What goes around comes around.",
                "Every action carries a corresponding consequence over time.",
                "நாம் செய்யும் செயலுக்கு ஏற்பவே பலன்கள் நம்மைத் தேடி வரும்.",
                "Treating customers fairly brought years of loyal business.",
                2, now);
        insertProverb(db, categoryIds.get("Truth & Virtue"),
                "புலி பசித்தாலும் புல்லைத் தின்னாது",
                "Puli pasiththaalum pullai thinnaadhu",
                "Even if starving, a tiger will not eat grass.",
                "A leopard cannot change its spots.",
                "A person of strong principles will not compromise their character.",
                "உயர்ந்த குணம் கொண்டவர்கள் எவ்வளவு கஷ்டத்திலும் நேர்மையை விட மாட்டார்கள்.",
                "Even under pressure, she refused to falsify the test results.",
                3, now);
        insertProverb(db, categoryIds.get("Truth & Virtue"),
                "கல்லாதவரே கண் இல்லாதவர்",
                "Kallaathavare kan illaathavar",
                "Those without learning are like those without sight.",
                "Education is the key to life.",
                "Learning opens our eyes to truth, empathy, and opportunity.",
                "கல்வி மனிதனுக்கு உலகைப் பார்க்கும் அறிவுக் கண்ணைத் திறந்து வைக்கிறது.",
                "Evening literacy classes opened new doors for the entire community.",
                2, now);
        insertProverb(db, categoryIds.get("Truth & Virtue"),
                "அன்பே சிவம்",
                "Anbe sivam",
                "Love itself is divine.",
                "Love conquers all.",
                "Compassion and selfless love are the highest virtues.",
                "அனைத்து உயிர்களிடமும் காட்டும் அன்பே மிக உயர்ந்த அறமாகும்.",
                "Caring for stray animals brought warmth and joy to the street.",
                1, now);

        // Time (6)
        insertProverb(db, categoryIds.get("Time"),
                "காற்றுள்ளபோதே தூற்றிக்கொள்",
                "Kaatrullapodhe thootrikkol",
                "Winnow the grain while the wind is blowing.",
                "Make hay while the sun shines.",
                "Seize favorable opportunities before they pass away.",
                "சரியான வாய்ப்புக் கிடைக்கும்போதே அதனைப் பயன்படுத்திக் கொள்ள வேண்டும்.",
                "He applied for the scholarship as soon as applications opened.",
                1, now);
        insertProverb(db, categoryIds.get("Time"),
                "காலம் பொன் போன்றது",
                "Kaalam pon pondrathu",
                "Time is like gold.",
                "Time is money.",
                "Every moment is precious; spend time thoughtfully on what matters.",
                "காலம் விலைமதிப்பற்றது; அதனை வீணடிக்காமல் பயனுள்ள வகையில் செலவிட வேண்டும்.",
                "Using a simple study schedule saved her hours every week.",
                1, now);
        insertProverb(db, categoryIds.get("Time"),
                "ஐந்தில் வளையாதது ஐம்பதில் வளையாது",
                "Aindhil valaiyaadhadhu aimbadhil valaiyaadhu",
                "What does not bend at five will not bend at fifty.",
                "Bend the twig while it is young.",
                "Good habits formed early remain strong throughout adulthood.",
                "சிறு வயதில் பழகும் நல்ல பழக்கங்களே வாழ்க்கை முழுவதும் நிலைத்திருக்கும்.",
                "Teaching children to read daily builds a lifelong love of books.",
                2, now);
        insertProverb(db, categoryIds.get("Time"),
                "கெட்டாலும் மேன்மக்கள் மேன்மக்களே",
                "Kettaalum menmakkal menmakkale",
                "Even in hard times, noble people remain noble.",
                "Tough times don't last, tough people do.",
                "True dignity and goodness endure even when circumstances change.",
                "வறுமை அல்லது துன்பம் வந்தாலும் நல்லவர்களின் பண்பு குறைவதில்லை.",
                "Even after losing his job, he stayed generous and encouraged others.",
                3, now);
        insertProverb(db, categoryIds.get("Time"),
                "கடந்த காலம் திரும்பாது",
                "Kadandha kaalam thirumbaadhu",
                "Time that has passed never returns.",
                "Time and tide wait for no man.",
                "Do not postpone meaningful work; act wisely today.",
                "கடந்து போன நேரத்தை மீண்டும் பெற முடியாது; இன்றே செயல்பட வேண்டும்.",
                "He stopped procrastinating and completed the draft ahead of the deadline.",
                1, now);
        insertProverb(db, categoryIds.get("Time"),
                "இன்றைய வேலையை நாளை தள்ளாதே",
                "Indraiya velaiyai naalai thallaadhe",
                "Do not push today's work to tomorrow.",
                "Never put off till tomorrow what you can do today.",
                "Completing tasks promptly keeps stress low and progress steady.",
                "இன்று செய்ய வேண்டிய பணிகளைத் தள்ளிப் போடாமல் உடனே முடிக்க வேண்டும்.",
                "She finished her lab notes right after class so her weekend stayed free.",
                1, now);

        // Gratitude (6)
        insertProverb(db, categoryIds.get("Gratitude"),
                "உப்பிட்டவரை உள்ளளவும் நினை",
                "Uppittavarai ullalavum ninai",
                "Remember those who fed you salt for as long as you live.",
                "Gratitude is the memory of the heart.",
                "Always remember and appreciate even the smallest kindness shown to you.",
                "நமக்குச் சிறு உதவி செய்தவர்களையும் வாழ்நாள் முழுவதும் நன்றியுடன் நினைக்க வேண்டும்.",
                "Even after succeeding abroad, he wrote every year to thank his first teacher.",
                2, now);
        insertProverb(db, categoryIds.get("Gratitude"),
                "நன்றி மறப்பது நன்றன்று",
                "Nandri marappadhu nandrandru",
                "Forgetting a kindness is never good.",
                "Ingratitude is the worst of vices.",
                "Cherish help received and pass kindness forward to others.",
                "திருக்குறள் கருத்து: ஒருவர் செய்த உதவியை மறப்பது சரியானது அல்ல.",
                "She thanked everyone who mentored her during her graduation speech.",
                1, now);
        insertProverb(db, categoryIds.get("Gratitude"),
                "இல்லாததை நினைத்து வருந்தாமல் இருப்பதைக் கொண்டு மகிழ்",
                "Illaadhadhai ninaiththu varundhaamal iruppadhai kondu magizh",
                "Do not grieve over what is missing; rejoice in what you have.",
                "Count your blessings.",
                "Contentment turns simple moments into lasting happiness.",
                "நம்மிடம் இல்லாததை எண்ணி வருந்தாமல் இருப்பதை நினைத்து மகிழ்ச்சி அடைய வேண்டும்.",
                "Keeping a gratitude journal helped him feel calmer every evening.",
                1, now);
        insertProverb(db, categoryIds.get("Gratitude"),
                "தாயிற் சிறந்த கோவிலுமில்லை",
                "Thaayir sirandha kovilumillai",
                "There is no temple greater than a mother.",
                "A mother's love is priceless.",
                "Honor the selfless love and sacrifices of parents and caregivers.",
                "தாயின் அன்பிற்கும் தியாகத்திற்கும் இணையான தெய்வம் வேறில்லை.",
                "He spent Sunday cooking his mother's favorite meal to thank her.",
                1, now);
        insertProverb(db, categoryIds.get("Gratitude"),
                "ஏழைக்கு இரங்குபவன்",
                "Ezhaikku irangubavan",
                "One who shows mercy to the poor.",
                "A little kindness goes a long way.",
                "Small compassionate acts brighten someone's entire day.",
                "தேவைப்படுபவர்களுக்குச் செய்யும் சிறு உதவியும் பெரிய ஆறுதலைத் தரும்.",
                "Donating warm blankets made winter safer for dozens of families.",
                1, now);
        insertProverb(db, categoryIds.get("Gratitude"),
                "உண்ட வீட்டுக்கு இரண்டகம் நினைக்காதே",
                "Unda veettukku irandagam ninaikkaadhe",
                "Do not plot harm against the house that fed you.",
                "Never bite the hand that feeds you.",
                "Be loyal and thankful to those who have supported and trusted you.",
                "நமக்கு ஆதரவு அளித்தவர்களுக்கு என்றும் துரோகம் செய்யக் கூடாது.",
                "He stayed loyal to the small shop that gave him his first opportunity.",
                2, now);
    }

    private static long insertCategory(SQLiteDatabase db, String nameEn, String nameTa, String iconKey) {
        ContentValues values = new ContentValues();
        values.put(SuviaDatabaseHelper.COL_CAT_NAME_EN, nameEn);
        values.put(SuviaDatabaseHelper.COL_CAT_NAME_TA, nameTa);
        values.put(SuviaDatabaseHelper.COL_CAT_ICON_KEY, iconKey);
        return db.insert(SuviaDatabaseHelper.TABLE_CATEGORIES, null, values);
    }

    private static void insertProverb(
            SQLiteDatabase db,
            Long categoryId,
            String tamilText,
            String transliteration,
            String englishLiteral,
            String englishEquivalent,
            String meaningEn,
            String meaningTa,
            String exampleUsage,
            int difficulty,
            long createdAt
    ) {
        ContentValues values = new ContentValues();
        values.put(SuviaDatabaseHelper.COL_PROV_CATEGORY_ID, categoryId);
        values.put(SuviaDatabaseHelper.COL_PROV_TAMIL, tamilText);
        values.put(SuviaDatabaseHelper.COL_PROV_TRANSLIT, transliteration);
        values.put(SuviaDatabaseHelper.COL_PROV_LITERAL, englishLiteral);
        values.put(SuviaDatabaseHelper.COL_PROV_EQUIVALENT, englishEquivalent);
        values.put(SuviaDatabaseHelper.COL_PROV_MEANING_EN, meaningEn);
        values.put(SuviaDatabaseHelper.COL_PROV_MEANING_TA, meaningTa);
        values.put(SuviaDatabaseHelper.COL_PROV_EXAMPLE, exampleUsage);
        values.put(SuviaDatabaseHelper.COL_PROV_DIFFICULTY, difficulty);
        values.put(SuviaDatabaseHelper.COL_PROV_FAVORITE, 0);
        values.put(SuviaDatabaseHelper.COL_PROV_LEARNED, 0);
        values.put(SuviaDatabaseHelper.COL_PROV_CUSTOM, 0);
        values.put(SuviaDatabaseHelper.COL_PROV_CREATED_AT, createdAt);
        db.insert(SuviaDatabaseHelper.TABLE_PROVERBS, null, values);
    }
}
