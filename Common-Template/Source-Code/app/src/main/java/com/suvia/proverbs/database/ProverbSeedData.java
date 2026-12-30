package com.suvia.proverbs.database;

import android.content.ContentValues;
import android.database.Cursor;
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

        seedAdditionalProverbs(db);
    }

    public static void seedAdditionalProverbs(SQLiteDatabase db) {
        Map<String, Long> categoryIds = loadCategoryIds(db);
        long now = System.currentTimeMillis();

        // Wisdom (+7 -> 13)
        insertProverb(db, categoryIds.get("Wisdom"),
                "எண்ணும் எழுத்தும் கண்ணெனத் தகும்",
                "Ennum ezhuththum kannena thagum",
                "Numbers and letters are like two eyes.",
                "Reading and arithmetic are the foundation of wisdom.",
                "Basic literacy and numeracy guide us through every stage of life.",
                "எண் அறிவும் எழுத்தறிவும் மனிதனுக்கு இரு கண்களைப் போன்றவை.",
                "Parents encourage children to master both math and reading early.",
                1, now);
        insertProverb(db, categoryIds.get("Wisdom"),
                "நிறைகுடம் ததும்பாது",
                "Niraikudam thathumbaadhu",
                "A full pot does not spill over.",
                "Still waters run deep.",
                "Truly wise and knowledgeable people stay calm and humble.",
                "நிறைந்த அறிவுடையவர்கள் ஆரவாரமின்றி அமைதியாகவும் பணிவுடனும் இருப்பார்கள்.",
                "The senior professor listened quietly before giving the wisest advice.",
                2, now);
        insertProverb(db, categoryIds.get("Wisdom"),
                "ஆறிலும் சாவு நூறிலும் சாவு",
                "Aarilum saavu noorilum saavu",
                "Death may come at six or at a hundred.",
                "Courage is not the absence of fear.",
                "Do not let fear stop you from doing what is right and meaningful.",
                "எந்த வயதிலும் துணிவுடன் நல்ல செயல்களைச் செய்யத் தயங்கக் கூடாது.",
                "She spoke up boldly for her team despite the risk.",
                3, now);
        insertProverb(db, categoryIds.get("Wisdom"),
                "தொட்டில் பழக்கம் சுடுகாடு மட்டும்",
                "Thottil pazhakkam sudukaadu mattum",
                "A habit learned in the cradle lasts till the end.",
                "Old habits die hard.",
                "Habits formed in childhood stay deeply rooted throughout life.",
                "சிறு வயதில் பழகும் பழக்கங்கள் வாழ்நாள் முழுவதும் தொடரும்.",
                "His early habit of waking up at sunrise stayed with him for decades.",
                2, now);
        insertProverb(db, categoryIds.get("Wisdom"),
                "அரசன் அன்று கொல்வான், தெய்வம் நின்று கொல்லும்",
                "Arasan andru kolvaan, dheivam nindru kollum",
                "A king judges swiftly; justice prevails in time.",
                "The mills of God grind slowly, yet they grind exceeding small.",
                "Even if wrongdoing goes unnoticed today, justice catches up eventually.",
                "தவறு செய்தவர்களுக்கு உடனே இல்லாவிட்டாலும் காலப்போக்கில் தண்டனை நிச்சயம் கிடைக்கும்.",
                "The truth surfaced years later and restored the honest worker's name.",
                3, now);
        insertProverb(db, categoryIds.get("Wisdom"),
                "வெள்ளம் வருமுன் அணை போடு",
                "Vellam varumun anai podu",
                "Build the dam before the flood arrives.",
                "Prevention is better than cure.",
                "Prepare ahead of time rather than scrambling after a problem strikes.",
                "சிக்கல் வரும் முன்பே முன்னெச்சரிக்கையாகத் திட்டமிட்டுச் செயல்பட வேண்டும்.",
                "Backing up files weekly saved the whole project during a laptop crash.",
                1, now);
        insertProverb(db, categoryIds.get("Wisdom"),
                "யானைக்கும் அடி சறுக்கும்",
                "Yaanakkum adi sarukkum",
                "Even an elephant can slip.",
                "To err is human.",
                "Even the wisest and strongest people make mistakes sometimes.",
                "மிகப் பெரிய அறிவாளிகளும் சில நேரங்களில் தவறு செய்வது இயல்பே.",
                "Even a grandmaster can miss a simple chess move under pressure.",
                1, now);

        // Hard Work (+7 -> 13)
        insertProverb(db, categoryIds.get("Hard Work"),
                "உழுதுண்டு வாழ்வாரே வாழ்வார்",
                "Uzhudhandu vaazhvaare vaazhvaar",
                "Those who plow and live by honest labor truly live.",
                "Honest labor bears a lovely face.",
                "Dignified, self-earned work brings pride and independence.",
                "திருக்குறள் கருத்து: நேர்மையாக உழைத்து வாழ்பவர்களே சிறந்த வாழ்க்கை வாழ்வார்கள்.",
                "The village farmer took immense pride in feeding hundreds of families.",
                2, now);
        insertProverb(db, categoryIds.get("Hard Work"),
                "கைத்தொழில் ஒன்றைக் கற்றுக்கொள்",
                "Kaiththozhil ondrai katrukkol",
                "Learn at least one practical craft.",
                "A trade in hand finds gold in every land.",
                "Practical skills give you security and freedom anywhere in life.",
                "ஒரு கைத்தொழில் கற்றுக்கொண்டால் எங்கு சென்றாலும் கவலையின்றி வாழலாம்.",
                "Learning carpentry helped him support himself through college.",
                1, now);
        insertProverb(db, categoryIds.get("Hard Work"),
                "முள்ளை முள்ளால் எடு",
                "Mullai mullaal edu",
                "Remove a thorn with another thorn.",
                "Fight fire with fire.",
                "Use a clever, matching strategy to solve a stubborn challenge.",
                "ஒரு சிக்கலைத் தீர்க்க அதற்கேற்ற புத்திசாலித்தனமான உத்தியைப் பயன்படுத்த வேண்டும்.",
                "They solved the tricky bug by reproducing it with a targeted test.",
                2, now);
        insertProverb(db, categoryIds.get("Hard Work"),
                "காக்காய் உட்காரப் பனம்பழம் விழுந்தது போல",
                "Kaakkai utkaara panambazham vizhundhadhu pola",
                "Like a palmyra fruit falling just as a crow perched.",
                "A happy coincidence.",
                "Do not mistake luck or coincidence for real effort or skill.",
                "தற்செயலாக நடப்பதைத் திறமை என எண்ணி உழைப்பை நிறுத்தக் கூடாது.",
                "Winning once by luck reminded him to practice properly for the finals.",
                3, now);
        insertProverb(db, categoryIds.get("Hard Work"),
                "வித்தை இல்லா வீணன்",
                "Viththai illaa veenan",
                "Without skill, effort wanders aimlessly.",
                "Work smarter, not just harder.",
                "Continuous learning sharpens the impact of your daily effort.",
                "புதிய திறன்களைக் கற்றுக்கொண்டாலே உழைப்பு சிறந்த பயனைத் தரும்.",
                "Automating the report saved her three hours every Friday.",
                2, now);
        insertProverb(db, categoryIds.get("Hard Work"),
                "ஆசை இருக்கு தாசில் பண்ண அதிர்ஷ்டம் இருக்கு கழுதை மேய்க்க",
                "Aasai irukku thaasil panna adhirshtam irukku kazhudhai meikka",
                "Big dreams without matching effort lead nowhere.",
                "Actions must match ambitions.",
                "Grand goals require disciplined work, not mere daydreaming.",
                "பெரிய ஆசைகள் இருந்தால் மட்டும் போதாது; அதற்கேற்ற உழைப்பும் வேண்டும்.",
                "She turned her dream of opening a bakery into reality through night classes.",
                3, now);
        insertProverb(db, categoryIds.get("Hard Work"),
                "சும்மா கிடைத்தால் சந்தையில் அள்ளிப் போகலாமா",
                "Summaa kidaiththaal sandhaiyil alli pogalaamaa",
                "Never expect rewards without earning them.",
                "There is no free lunch.",
                "Value is earned through honest contribution and effort.",
                "உழைக்காமல் எதுவும் நிலையாகக் கிடைப்பதில்லை; உழைப்பே உண்மையான செல்வம்.",
                "He worked diligently for his promotion instead of seeking shortcuts.",
                2, now);

        // Unity (+7 -> 13)
        insertProverb(db, categoryIds.get("Unity"),
                "ஐவர் கூடினால் அசுரரும் தோற்பர்",
                "Aivar koodinaal asurarum thorpar",
                "When five unite, even giants lose.",
                "Teamwork makes the dream work.",
                "A united small group can overcome massive obstacles.",
                "சிறிய குழுவானாலும் ஒற்றுமையாகச் செயல்பட்டால் பெரிய சவால்களை வெல்லலாம்.",
                "Five classmates collaborated and built the winning robotics project.",
                1, now);
        insertProverb(db, categoryIds.get("Unity"),
                "அகழ்வாரைத் தாங்கும் நிலம் போல",
                "Agazhvaarai thaangum nilam pola",
                "Like the earth that bears even those who dig it.",
                "Strength lies in quiet tolerance.",
                "Harmony thrives when we stay steady and forgiving in community life.",
                "திருக்குறள் கருத்து: தன்னைத் தோண்டுபவரையும் தாங்கும் நிலத்தைப் போலப் பொறுமை வேண்டும்.",
                "She remained calm and cooperative even during tense team discussions.",
                3, now);
        insertProverb(db, categoryIds.get("Unity"),
                "வேலியே பயிரை மேய்ந்தது போல",
                "Veliye payirai meindhadhu pola",
                "Like the fence itself grazing on the crop.",
                "Betrayal by the protector.",
                "Community trust breaks when leaders fail to protect what they serve.",
                "பாதுகாக்க வேண்டியவர்களே தீங்கு செய்வது மிகத் தவறான செயல்.",
                "Fair leadership protects the team's resources rather than exploiting them.",
                2, now);
        insertProverb(db, categoryIds.get("Unity"),
                "குடும்பம் ஒரு கதம்பம்",
                "Kudumbam oru kadhambam",
                "A family is a garland of varied flowers.",
                "Variety is the spice of life.",
                "Different personalities united with love create beauty and warmth.",
                "பல குணங்கள் கொண்டவர்கள் அன்புடன் இணைந்து வாழ்வதே குடும்பத்தின் அழகு.",
                "Every family member brought a unique strength to the celebration.",
                1, now);
        insertProverb(db, categoryIds.get("Unity"),
                "பணம் பத்தும் செய்யும்",
                "Panam paththum seiyum",
                "Money accomplishes ten things, yet not everything.",
                "Money can't buy happiness.",
                "Wealth helps, but love, unity, and character matter far more.",
                "பணம் பல உதவிகளைச் செய்தாலும் அன்பையும் ஒற்றுமையையும் விட உயர்ந்ததல்ல.",
                "Spending time together mattered more than expensive gifts.",
                1, now);
        insertProverb(db, categoryIds.get("Unity"),
                "அன்னம் இடும் கை அழியாது",
                "Annam idum kai azhiyaadhu",
                "The hand that feeds others never perishes.",
                "No act of kindness is ever wasted.",
                "Helping others builds lasting goodwill across the whole community.",
                "பசித்தவர்களுக்கு உணவளிக்கும் கருணை உள்ளம் என்றும் வாழும்.",
                "Their neighborhood kitchen inspired volunteers across the entire town.",
                1, now);
        insertProverb(db, categoryIds.get("Unity"),
                "யாதும் ஊரே யாவரும் கேளிர்",
                "Yaadhum oore yaavarum kelir",
                "Every town is our home and everyone is our kin.",
                "We are all citizens of the world.",
                "Famous Sangam poem line teaching universal brotherhood and belonging.",
                "கணியன் பூங்குன்றனார் வாக்கு: உலகம் முழுவதும் நம் ஊர்; அனைவரும் நம் உறவினர்கள்.",
                "Travel taught her that kindness speaks every language.",
                2, now);

        // Patience (+7 -> 13)
        insertProverb(db, categoryIds.get("Patience"),
                "ஆறின கஞ்சி பழங்கஞ்சி",
                "Aarina kanji pazhangkanji",
                "Porridge that cools too long grows stale.",
                "Strike while the iron is hot.",
                "Balance patience with timely action so opportunities do not expire.",
                "பொறுமை அவசியம்; ஆனால் சரியான தருணத்தில் தயங்காமல் செயல்படவும் வேண்டும்.",
                "Once the feedback arrived, he updated the proposal right away.",
                2, now);
        insertProverb(db, categoryIds.get("Patience"),
                "அடி நாக்குல நஞ்சு நுனி நாக்குல அமுதம்",
                "Adi naakkula nanju nuni naakkula amudham",
                "Sweet words on the tip, bitterness underneath.",
                "A wolf in sheep's clothing.",
                "Stay patient and observant before trusting overly flattering words.",
                "வெளியே இனிமையாகப் பேசுபவர்களின் உண்மையான நோக்கத்தை நிதானமாக அறிய வேண்டும்.",
                "Take time to know people by their consistency, not flattery.",
                3, now);
        insertProverb(db, categoryIds.get("Patience"),
                "காலம் எல்லாவற்றையும் ஆற்றும்",
                "Kaalam ellaavatraiyum aatrum",
                "Time heals all things.",
                "Time heals all wounds.",
                "Give painful setbacks time and grace; brighter days follow.",
                "காலம் செல்லச் செல்லத் துன்பங்களும் மனக்காயங்களும் ஆறிவிடும்.",
                "After a tough year, she looked back with calm strength and gratitude.",
                1, now);
        insertProverb(db, categoryIds.get("Patience"),
                "துளித் துளியாய் பெய்தால்தான் பூமி குளிரும்",
                "Thuli thuliyaai peidhaalthaan boomi kulirum",
                "Only gentle, steady rain cools the earth.",
                "Easy does it.",
                "Calm, steady effort achieves deeper results than sudden bursts.",
                "அவசரப்படாமல் தொடர்ந்து செய்யும் முயற்சியே நிலையான பலனைத் தரும்.",
                "Thirty minutes of reading each night finished ten books in a year.",
                1, now);
        insertProverb(db, categoryIds.get("Patience"),
                "கோபம் உள்ள இடத்தில் குணம் இருக்கும்",
                "Kobam ulla idaththil gunam irukkum",
                "Behind a quick temper may lie a good heart.",
                "Forgive small tempers.",
                "Respond with patience and understanding instead of escalating conflict.",
                "சில நேரங்களில் கோபப்படும் நபர்களிடமும் நல்ல மனம் இருக்கலாம்; பொறுமை காக்க வேண்டும்.",
                "Giving her brother space calmed the disagreement in minutes.",
                2, now);
        insertProverb(db, categoryIds.get("Patience"),
                "காத்திருப்பவன் கையில் கனி கிடைக்கும்",
                "Kaaththiruppavan kaiyil kani kidaikkum",
                "The patient waiter receives the ripe fruit.",
                "Good things come to those who wait.",
                "Allow efforts to mature instead of harvesting too early.",
                "சரியான நேரம் வரும் வரை பொறுமையுடன் காத்திருப்பவன் சிறந்த பலனைப் பெறுவான்.",
                "Waiting for the harvest season made the mangoes twice as sweet.",
                1, now);
        insertProverb(db, categoryIds.get("Patience"),
                "மௌனம் சம்மதத்திற்கு அடையாளம்",
                "Maunam sammadhaththirku adaiyaalam",
                "Silence is a sign of consent.",
                "Silence gives consent.",
                "Calm silence can preserve peace, yet speak clearly when you disagree.",
                "பல நேரங்களில் அமைதி சம்மதமாகக் கருதப்படும்; தேவையானபோது தெளிவாகப் பேச வேண்டும்.",
                "During the vote, she calmly voiced her suggestion instead of staying silent.",
                2, now);

        // Friendship (+6 -> 12)
        insertProverb(db, categoryIds.get("Friendship"),
                "நல்ல நட்பு நலம் பயக்கும்",
                "Nalla natpu nalam payakkum",
                "Good friendship brings well-being.",
                "A good friend is a priceless treasure.",
                "True friends uplift your spirit and inspire your best self.",
                "நல்ல நண்பர்கள் நம் வாழ்க்கைக்கு மகிழ்ச்சியும் நல்ல வழிகாட்டுதலும் தருவார்கள்.",
                "Her childhood friend still cheers for every milestone she reaches.",
                1, now);
        insertProverb(db, categoryIds.get("Friendship"),
                "முகம் நக நட்பு நட்பன்று",
                "Mugam naga natpu natpandru",
                "A friendship of mere smiles is not true friendship.",
                "Fair-weather friends aren't true friends.",
                "Tirukkural wisdom: real friendship is rooted in sincere heart-to-heart care.",
                "திருக்குறள் கருத்து: வெறும் சிரிப்புடன் முடியும் பழக்கம் உண்மையான நட்பு அல்ல.",
                "True friends stay supportive even when things are inconvenient.",
                2, now);
        insertProverb(db, categoryIds.get("Friendship"),
                "ஒரு நண்பன் ஆயிரம் புத்தகங்களுக்குச் சமம்",
                "Oru nanban aayiram puththagangallukku samam",
                "One true friend equals a thousand books.",
                "A friend is a second self.",
                "A loyal companion offers wisdom, comfort, and honest perspective.",
                "நல்ல நண்பன் ஆயிரம் புத்தகங்களைப் போன்ற அறிவையும் ஆறுதலையும் தருவான்.",
                "One honest chat with his mentor cleared weeks of confusion.",
                1, now);
        insertProverb(db, categoryIds.get("Friendship"),
                "நட்பை வளர்க்க நற்சொல் பேசு",
                "Natpai valarkka narsol pesu",
                "Speak kind words to nurture friendship.",
                "Kind words cost nothing.",
                "Gentle, respectful speech keeps relationships strong and joyful.",
                "இனிமையான மற்றும் மதிப்பான வார்த்தைகள் நட்பை மேலும் வலுப்படுத்தும்.",
                "A simple word of encouragement kept his teammate motivated.",
                1, now);
        insertProverb(db, categoryIds.get("Friendship"),
                "சேர்க்கை சேர்வதால் சீர் கெடும்",
                "Serkkai servadhaal seer kedum",
                "Bad company spoils good character.",
                "Bad company corrupts good manners.",
                "Choose companions who respect honesty, kindness, and growth.",
                "தவறான நண்பர்களின் சேர்க்கை நம்முடைய நல்ல பழக்கங்களைக் கெடுத்துவிடும்.",
                "He moved away from gossip circles and focused on positive peers.",
                2, now);
        insertProverb(db, categoryIds.get("Friendship"),
                "பழைய நண்பனைப் புது நண்பனுக்காக விடாதே",
                "Pazhaiya nanbanai pudhu nanbanukkaaga vidaadhe",
                "Never abandon an old friend for a new one.",
                "Make new friends, keep the old.",
                "Treasure time-tested loyalty even as your circle grows.",
                "புதிய நட்புகள் வந்தாலும் பழைய உண்மையான நண்பர்களை மறக்கக் கூடாது.",
                "Years after graduating, they still meet for tea every holiday.",
                1, now);

        // Truth & Virtue (+6 -> 12)
        insertProverb(db, categoryIds.get("Truth & Virtue"),
                "அறம் செய விரும்பு",
                "Aram seiya virumbu",
                "Desire to do what is virtuous and good.",
                "Do good and be good.",
                "Avvaiyar's opening counsel: let kindness and ethics guide every choice.",
                "ஒளவையார் ஆத்திசூடி: எப்போதும் தர்மம் மற்றும் நற்செயல்களைச் செய்ய விரும்ப வேண்டும்.",
                "Starting each morning with one helpful act shapes a kinder life.",
                1, now);
        insertProverb(db, categoryIds.get("Truth & Virtue"),
                "சத்தியம் சுடர் விடும்",
                "Saththiyam sudar vidum",
                "Truth always shines like a flame.",
                "Truth will out.",
                "Lies eventually fade, while honesty radiates lasting trust.",
                "பொய் மறைந்தாலும் உண்மை எப்போதும் ஒளி வீசி வெளிப்படும்.",
                "Her transparent report immediately restored everyone's confidence.",
                1, now);
        insertProverb(db, categoryIds.get("Truth & Virtue"),
                "தீயதைச் சிந்திக்காதே, நன்மையைப் பரப்பு",
                "Theeyadhai sindhikkaadhe, nanmaiyai parappu",
                "Do not harbor harm; spread goodness.",
                "Be the change you wish to see.",
                "Positive thoughts and generous deeds uplift the people around you.",
                "தீய எண்ணங்களைத் தவிர்த்து எப்போதும் நன்மையைப் பரப்ப வேண்டும்.",
                "Sharing free study notes helped the entire class pass together.",
                1, now);
        insertProverb(db, categoryIds.get("Truth & Virtue"),
                "நேர்மையே நிலைத்து நிற்கும்",
                "Nermaiye nilaiththu nirkum",
                "Integrity alone stands firm.",
                "Character is destiny.",
                "Trust earned through honesty lasts longer than any shortcut.",
                "நேர்மையும் ஒழுக்கமுமே மனிதனுக்கு நிலையான மரியாதையைத் தரும்.",
                "Returning the lost wallet earned the student heartfelt gratitude.",
                1, now);
        insertProverb(db, categoryIds.get("Truth & Virtue"),
                "ஆறுவது சினம்",
                "Aaruvadhu sinam",
                "Anger should be cooled and calmed.",
                "He who controls anger controls everything.",
                "Avvaiyar's timeless advice: let cool reason replace sudden wrath.",
                "ஒளவையார் ஆத்திசூடி: கோபத்தைத் தணித்துக் கொண்டு அமைதியாகச் செயல்பட வேண்டும்.",
                "Taking three deep breaths helped him respond calmly instead of snapping.",
                1, now);
        insertProverb(db, categoryIds.get("Truth & Virtue"),
                "கொன்றன்ன இன்னா செயினும்",
                "Kondranna innaa seiyinum",
                "Even if hurt deeply, remember past goodness.",
                "Rise above vengeance.",
                "Tirukkural ideal: nobility chooses forgiveness over revenge.",
                "திருக்குறள் கருத்து: பிறர் தீங்கு செய்தாலும் அவர்களின் முந்தைய நன்மையை நினைவில் கொள்ள வேண்டும்.",
                "Choosing grace over resentment brought peace to both neighbors.",
                3, now);

        // Time (+6 -> 12)
        insertProverb(db, categoryIds.get("Time"),
                "வைகறைத் துயில் எழு",
                "Vaigarai thuyil ezhu",
                "Rise early at dawn.",
                "The early bird catches the worm.",
                "Fresh morning hours bring focus, calm energy, and clear thinking.",
                "ஒளவையார் ஆத்திசூடி: அதிகாலையில் எழுந்தால் ஆரோக்கியமும் சுறுசுறுப்பும் கிடைக்கும்.",
                "Studying at 6 a.m. gave him peaceful focus before the house woke up.",
                1, now);
        insertProverb(db, categoryIds.get("Time"),
                "நேரம் தவறாமை வெற்றியின் திறவுகோல்",
                "Neram thavaraamai vetriyin thiravukol",
                "Punctuality is the key to success.",
                "Punctuality is the soul of business.",
                "Respecting time builds trust, discipline, and professionalism.",
                "நேரத்தை மதித்துச் செயல்படுவது வெற்றிக்கு அடித்தளமாக அமையும்.",
                "Arriving ten minutes early made her interview calm and confident.",
                1, now);
        insertProverb(db, categoryIds.get("Time"),
                "காலத்தினால் செய்த நன்றி",
                "Kaalaththinaal seidha nandri",
                "A timely kindness done in the hour of need.",
                "A stitch in time saves nine.",
                "Tirukkural wisdom: timely help outweighs even a vast delayed gift.",
                "திருக்குறள் கருத்து: தக்க சமயத்தில் செய்த சிறு உதவியும் உலகை விடப் பெரியது.",
                "Sending the medicine immediately mattered more than anything else.",
                2, now);
        insertProverb(db, categoryIds.get("Time"),
                "காலம் மாறும் காட்சி மாறும்",
                "Kaalam maarum kaatchi maarum",
                "Times change and the scene transforms.",
                "This too shall pass.",
                "Neither hardship nor triumph lasts forever; stay grounded and hopeful.",
                "நல்ல காலமோ கெட்ட காலமோ எதுவும் நிரந்தரமல்ல; நம்பிக்கையுடன் முன்னேற வேண்டும்.",
                "After a slow season, the small bookshop blossomed into a favorite hub.",
                1, now);
        insertProverb(db, categoryIds.get("Time"),
                "நாளை என்று தள்ளுபவன் நட்டப்படுவான்",
                "Naalai endru thallubavan nattappaduvaan",
                "One who keeps saying tomorrow loses out.",
                "Procrastination is the thief of time.",
                "Delaying important tasks silently steals opportunities and peace.",
                "வேலைகளைத் தொடர்ந்து தள்ளிப் போடுபவர் பல நல்ல வாய்ப்புகளை இழப்பார்.",
                "Starting the assignment on Monday freed up her entire weekend.",
                1, now);
        insertProverb(db, categoryIds.get("Time"),
                "முன்னால் சென்றால் பின்னால் தோற்பான்",
                "Munnaal sendraal pinnaal thorpaan",
                "Act in due season rather than recklessly rushing.",
                "There is a time for everything.",
                "Wisdom knows both when to act swiftly and when to wait.",
                "ஒவ்வொரு செயலுக்கும் அதற்கான சரியான காலமும் நேரமும் உள்ளது.",
                "Planning the release carefully avoided last-minute bugs.",
                2, now);

        // Gratitude (+6 -> 12)
        insertProverb(db, categoryIds.get("Gratitude"),
                "தந்தை சொல் மிக்க மந்திரம் இல்லை",
                "Thandhai sol mikka manthiram illai",
                "There is no mantra greater than a father's wise counsel.",
                "Honor thy father and mother.",
                "Value the experience and quiet guidance of loving parents and elders.",
                "பெற்றோர்களின் நல்வழிகாட்டுதலும் ஆலோசனையும் மிக உயர்ந்த செல்வமாகும்.",
                "Listening to his father's advice helped him avoid a costly mistake.",
                1, now);
        insertProverb(db, categoryIds.get("Gratitude"),
                "மாதா பிதா குரு தெய்வம்",
                "Maadhaa pidhaa guru dheivam",
                "Mother, father, teacher, and the divine.",
                "Gratitude begins at home.",
                "Honor those who nurture, raise, educate, and guide us through life.",
                "தாய், தந்தை, ஆசிரியர் ஆகியோரை எப்போதும் நன்றியுடன் மதிக்க வேண்டும்.",
                "Every Teachers' Day, she visited her school to thank her mentors.",
                1, now);
        insertProverb(db, categoryIds.get("Gratitude"),
                "உதவி செய்தவரை என்றும் மறவாதே",
                "Udhavi seidhavarai endrum maravaadhe",
                "Never forget the one who helped you.",
                "Never forget a kindness.",
                "Carry heartfelt appreciation forward as you grow in life.",
                "கஷ்ட காலத்தில் உதவி செய்தவர்களை எப்போதும் நன்றியுடன் நினைவில் கொள்ள வேண்டும்.",
                "He credited his neighbor who lent him books during school exams.",
                1, now);
        insertProverb(db, categoryIds.get("Gratitude"),
                "போதும் என்ற மனமே பொன் செய்யும் மருந்து",
                "Podhum endra maname pon seiyum marundhu",
                "A contented heart is the golden elixir.",
                "Contentment is true wealth.",
                "Thankfulness for what you have brings richer peace than chasing excess.",
                "போதுமென்ற மனநிறைவே வாழ்க்கையில் உண்மையான மகிழ்ச்சியையும் அமைதியையும் தரும்.",
                "Appreciating simple home meals made every evening feel joyful.",
                1, now);
        insertProverb(db, categoryIds.get("Gratitude"),
                "சிறு உதவியும் பெரிய நன்றிக்கு உரியது",
                "Siru udhaviyum periya nandrikku uriyadhu",
                "Even a small help deserves great gratitude.",
                "Appreciate the little things.",
                "Thanking people for everyday kindness creates warmth everywhere.",
                "சிறிய உதவியையும் மனமாரப் பாராட்டி நன்றி சொல்லப் பழக வேண்டும்.",
                "Writing a short thank-you note brightened the volunteer's whole week.",
                1, now);
        insertProverb(db, categoryIds.get("Gratitude"),
                "விதைத்த நிலத்தை மறக்காதே",
                "Vidhaiththa nilaththai marakkaadhe",
                "Never forget the soil that nourished your seed.",
                "Remember your roots.",
                "Stay humble and grateful to your family, hometown, and beginnings.",
                "நம் வளர்ச்சிக்கு அடித்தளமாக இருந்த குடும்பத்தையும் ஊரையும் என்றும் மறக்கக் கூடாது.",
                "She funded a small scholarship for students from her village school.",
                2, now);
    }

    private static Map<String, Long> loadCategoryIds(SQLiteDatabase db) {
        Map<String, Long> map = new HashMap<>();
        try (Cursor cursor = db.query(
                SuviaDatabaseHelper.TABLE_CATEGORIES,
                new String[]{SuviaDatabaseHelper.COL_CAT_ID, SuviaDatabaseHelper.COL_CAT_NAME_EN},
                null, null, null, null, null)) {
            while (cursor.moveToNext()) {
                map.put(cursor.getString(1), cursor.getLong(0));
            }
        }
        return map;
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
        if (categoryId == null) {
            return;
        }
        // Avoid inserting duplicate Tamil proverbs
        try (Cursor cursor = db.query(
                SuviaDatabaseHelper.TABLE_PROVERBS,
                new String[]{SuviaDatabaseHelper.COL_PROV_ID},
                SuviaDatabaseHelper.COL_PROV_TAMIL + " = ?",
                new String[]{tamilText}, null, null, null, "1")) {
            if (cursor.moveToFirst()) {
                return;
            }
        }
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
