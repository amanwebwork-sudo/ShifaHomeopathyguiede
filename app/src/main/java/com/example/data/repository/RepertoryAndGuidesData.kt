package com.example.data.repository

import com.example.data.model.AilmentRepertoryEntry
import com.example.data.model.BodySystem
import com.example.data.model.FirstAidScenario
import com.example.data.model.PotencyGuideItem
import com.example.data.model.RemedyMatch

internal val repertoryEntries: List<AilmentRepertoryEntry> = listOf(
    AilmentRepertoryEntry(
        id = "headache_migraine",
        system = BodySystem.MIND_HEAD,
        titleEn = "Headaches & Migraines",
        titleUrdu = "Sir Dard aur Adhe Sir ka Dard",
        titleUrduScript = "سر درد اور آدھے سر کا درد",
        summaryEn = "Match the headache trigger and sensation — throbbing, sun heat, tension, or eye strain.",
        summaryUrdu = "Dard ki noiyat aur wajah ke mutabiq dawa chunein — dhadakta dard, dhoop, tension ya aankhon ki thakan.",
        matches = listOf(
            RemedyMatch("belladonna", "Violent throbbing headache, red face, worse light & noise", "Dhadakta tez dard, surkh chehra, roshni aur shor se izafa", "30C"),
            RemedyMatch("nat_mur", "Hammering headache from sun heat or held-in grief", "Tez dhoop ya gham ke baad hathode jaisa sir dard", "30C"),
            RemedyMatch("nux_vomica", "Morning headache from late nights, work stress, or acidity", "Der raat jagne, stress ya tezabiyat se subah sir dard", "30C"),
            RemedyMatch("spigelia", "Left-sided neuralgic eye headache peaking at noon", "Bayin aankh par suraj ke sath barhne wala dard", "30C"),
            RemedyMatch("gelsemium", "Dull heavy pain at back of head relieved by urination", "Sir ke pichhle hisse mein bhari dard, peshab ke baad aaram", "30C"),
            RemedyMatch("glonoinum", "Bursting throbbing headache from sunstroke or intense heat", "Tez dhoop ya loo lagne se sir phatne jaisa dharakta dard", "30C"),
            RemedyMatch("sanguinaria", "Right-sided migraine rising from neck to right eye", "Gardan se uth kar dayein aankh par jamnay wala dard", "30C"),
            RemedyMatch("iris_versicolor", "Periodic weekend migraine with blurry vision & acid vomiting", "Chhutti ke din dhundli nazar aur tezabi qai ke sath migraine", "30C"),
            RemedyMatch("ruta", "Frontal ache from screen glare and fine reading", "Screen ya parhai ki wajah se aankhon aur mathe mein dard", "30C")
        )
    ),
    AilmentRepertoryEntry(
        id = "grief_anxiety",
        system = BodySystem.MIND_HEAD,
        titleEn = "Emotional Shock & Acute Panic",
        titleUrdu = "Zehni Sadma aur Achanak Ghabrahat",
        titleUrduScript = "ذہنی صدمہ اور اچانک گھبراہٹ",
        summaryEn = "Supportive remedies for sudden fright, bereavement, or anticipatory nervousness.",
        summaryUrdu = "Achanak khauf, kisi sadme ya imtihan se pehle ki ghabrahat ke liye.",
        matches = listOf(
            RemedyMatch("ignatia", "Acute grief, lump in throat, sighing and sobbing", "Taza gham, gale mein guthli aur bar bar aah bharna", "200C"),
            RemedyMatch("aconite", "Sudden panic, fear, restlessness after fright", "Achanak dar ya hadse ke baad shadeed ghabrahat", "200C"),
            RemedyMatch("gelsemium", "Exam nerves, stage fright, trembling weakness", "Imtihan ya stage ka khauf aur kamzori", "30C"),
            RemedyMatch("argentum_nitricum", "Anticipatory panic & diarrhea before exams or flights", "Imtihan ya safar se pehle ghabrahat aur fori dast", "30C"),
            RemedyMatch("staphisagria", "Ailments from suppressed anger or humiliation", "Gussa ya ranj dil mein dabane ke baad ki takleef", "30C")
        )
    ),
    AilmentRepertoryEntry(
        id = "acute_fever",
        system = BodySystem.FEVER_IMMUNE,
        titleEn = "Sudden & Gradual Fevers",
        titleUrdu = "Achanak aur Sust Bukhar",
        titleUrduScript = "اچانک اور سست بخار",
        summaryEn = "Differentiate sudden chill fevers from slow heavy viral fevers.",
        summaryUrdu = "Tez shuru hone wale bukhar aur sust flu wale bukhar mein farq karein.",
        matches = listOf(
            RemedyMatch("aconite", "Sudden fever after cold dry wind, thirsty & restless", "Thandi hawa ke baad achanak tez bukhar, pyaas aur bechaini", "30C"),
            RemedyMatch("belladonna", "High radiating heat, red face, cold hands and feet", "Garam sir, lal chehra aur haath paon thande", "30C"),
            RemedyMatch("china", "Periodic fever with drenching night sweats & weakness", "Waqfe se aane wala bukhar aur kamzori", "30C"),
            RemedyMatch("gelsemium", "Gradual flu with chills, heavy limbs, zero thirst", "Aahista barhne wala flu, jism bhari aur pyaas bilkul nahi", "30C"),
            RemedyMatch("eupatorium_perf", "Severe bone-breaking ache in dengue or viral fever", "Dengue ya viral bukhar mein haddiyan tootnay jaisa dard", "30C"),
            RemedyMatch("ferrum_phos", "Mild early-stage fever with rosy cheeks and no clear keynote", "Halka shuruati bukhar jab koi khas alamat wazeh na ho", "6X")
        )
    ),
    AilmentRepertoryEntry(
        id = "colds_sinus",
        system = BodySystem.RESPIRATORY,
        titleEn = "Colds, Sneezing & Sinusitis",
        titleUrdu = "Zukam, Cheenkein aur Sinus",
        titleUrduScript = "زکام، چھینکیں اور سائنس",
        summaryEn = "Select by nasal discharge quality — watery, burning, white, or thick yellow.",
        summaryUrdu = "Naak ke pani ki qisam ke mutabiq dawa chunein — patla, jalane wala, safed ya peela.",
        matches = listOf(
            RemedyMatch("nat_mur", "Sneezing fits with clear egg-white watery discharge", "Subah cheenkein aur naak se safed pani behna", "6X / 30C"),
            RemedyMatch("sabadilla", "Spasmodic sneezing fits with itching roof of mouth", "Lagatar cheenkein aur taalu mein kharish", "30C"),
            RemedyMatch("euphrasia", "Burning hot tears with bland watery nasal drip", "Aankhon se jalane wale aansu aur sada nazla", "30C"),
            RemedyMatch("arsenicum", "Thin, hot, burning nasal drip with restlessness", "Patla aur naak ko chhilne wala garam pani", "30C"),
            RemedyMatch("pulsatilla", "Thick bland yellow-green mucus, blocked in warm room", "Garha peela zukam, garam kamre mein naak band", "30C"),
            RemedyMatch("allium_cepa", "Acrid watery nasal drip burning upper lip, bland tears", "Naak se tez jalta pani aur ankhon se sada aansoo", "30C"),
            RemedyMatch("kali_bichromicum", "Tough stringy sinus mucus & pain at root of nose", "Sinus mein taar ki tarah khinchne wala garha risha", "30C"),
            RemedyMatch("kali_mur", "Blocked ears and thick white sinus congestion", "Kaan band hona aur safed garha balgham", "6X")
        )
    ),
    AilmentRepertoryEntry(
        id = "cough_throat",
        system = BodySystem.RESPIRATORY,
        titleEn = "Cough & Sore Throat",
        titleUrdu = "Khansi aur Gala Kharab",
        titleUrduScript = "کھانسی اور گلا خراب",
        summaryEn = "Dry barking cough vs loose rattling phlegm vs splinter throat pain.",
        summaryUrdu = "Khushk khansi, balghami khansi ya gale mein chubhan ke liye.",
        matches = listOf(
            RemedyMatch("aconite", "Sudden dry barking cough around midnight", "Raat ko achanak khushk aur bhari khansi", "30C"),
            RemedyMatch("spongia", "Dry sawing croup cough relieved by warm drinks", "Aari jaisi khushk khansi jo garam pani se kam ho", "30C"),
            RemedyMatch("drosera", "Violent midnight coughing fits on lying down", "Lette hi daure wali khansi", "30C"),
            RemedyMatch("bryonia", "Dry painful cough; holds chest, worse any motion", "Khushk khansi jis mein seena dukhe, harkat se barhe", "30C"),
            RemedyMatch("hepar_sulph", "Splinter-like throat pain & croupy cough worse cold air", "Gale mein kanta chubhna aur thandi hawa se khansi", "30C"),
            RemedyMatch("ipecac", "Rattling chest mucus with persistent nausea/gagging", "Seene mein balgham aur khansi ke sath matli", "30C")
        )
    ),
    AilmentRepertoryEntry(
        id = "acidity_indigestion",
        system = BodySystem.DIGESTIVE,
        titleEn = "Acidity, Bloating & Constipation",
        titleUrdu = "Tezabiyat, Gas aur Qabz",
        titleUrduScript = "تیزابیت، گیس اور قبض",
        summaryEn = "Remedies for rich-meal indigestion, acid reflux, and sluggish bowels.",
        summaryUrdu = "Bhari khane ke baad seene ki jalan, khatte dakar aur qabz ke liye.",
        matches = listOf(
            RemedyMatch("nux_vomica", "Heartburn, bloating & constipation after spicy food/coffee", "Masaledar khane se tezabiyat, gas aur qabz", "30C"),
            RemedyMatch("carbo_vegetabilis", "Upper stomach gas relieved by belching; wants fanning", "Oopri pait mein gas jo dakar se halka ho", "30C"),
            RemedyMatch("china", "Entire belly bloated with gas; belching gives no relief", "Poora pait gas se phoola aur kamzori", "30C"),
            RemedyMatch("nat_phos", "Sour belching, acid reflux, yellow tongue base", "Khatte dakar aur seene ki jalan", "6X"),
            RemedyMatch("pulsatilla", "Heavy stomach after ice cream, butter, or pastries", "Malai, chiknai ya ice cream se badhazmi", "30C"),
            RemedyMatch("lycopodium", "Bloating after small meals, worse 4–8 PM, craves sweets", "Thora khate hi gas, shaam 4–8 baje izafa", "30C"),
            RemedyMatch("bryonia", "Hard dry stools with dry lips and big thirst", "Sakht khushk qabz aur thande pani ki pyaas", "30C")
        )
    ),
    AilmentRepertoryEntry(
        id = "food_poisoning_nausea",
        system = BodySystem.DIGESTIVE,
        titleEn = "Food Poisoning, Nausea & Colic",
        titleUrdu = "Food Poisoning, Matli aur Pet Maror",
        titleUrduScript = "فوڈ پوائزننگ، متلی اور پیٹ مروڑ",
        summaryEn = "Acute digestive distress with vomiting, diarrhea, or cramping.",
        summaryUrdu = "Qay, dast, musalsal matli aur pet ke maror ke liye.",
        matches = listOf(
            RemedyMatch("arsenicum", "Vomiting & diarrhea together, burning pain, sips of warm water", "Qay aur dast ek sath, jalan aur bechaini", "30C"),
            RemedyMatch("veratrum_album", "Severe vomiting/diarrhea with cold forehead sweat", "Tez qay dast aur mathe par thanda paseena", "30C"),
            RemedyMatch("colocynthis", "Twisting colic relieved by bending double & hard pressure", "Dohra ho kar dabane se kam hone wala maror", "30C"),
            RemedyMatch("ipecac", "Constant nausea not relieved by vomiting, clean tongue", "Musalsal matli jo ulti ke baad bhi na ruke", "30C"),
            RemedyMatch("mag_phos", "Cramping colic sharply eased by hot-water bottle", "Pet ka maror jo garam sekai se kam ho", "6X")
        )
    ),
    AilmentRepertoryEntry(
        id = "sprains_joints",
        system = BodySystem.MUSCLES_JOINTS,
        titleEn = "Sprains, Bruises & Joint Stiffness",
        titleUrdu = "Moch, Chot aur Joroon ka Dard",
        titleUrduScript = "موچ، چوٹ اور جوڑوں کا درد",
        summaryEn = "Match injury type: blunt bruise, nerve pinch, tendon strain, or stiff joints.",
        summaryUrdu = "Chot ki qisam dekhein — neel, nas ki chot, patthon ka khichao ya joroon ki jakdan.",
        matches = listOf(
            RemedyMatch("arnica", "Blunt trauma, muscle soreness, bruises and falls", "Girne ya lagne ki chot, neel aur pathon ka dard", "30C / 200C"),
            RemedyMatch("rhus_tox", "Joint stiffness worst on first move, better continued motion", "Subah uthte waqt jakdan jo chalne phirne se khule", "30C"),
            RemedyMatch("ruta", "Wrist/ankle ligament sprains and tendonitis", "Kalai ya takhne ke patthon ki moch aur khichao", "30C"),
            RemedyMatch("symphytum", "Accelerates fracture healing & eyeball blunt trauma", "Tooti haddi jorne aur aankh ki chot ke liye", "30C"),
            RemedyMatch("hypericum", "Crushed fingers, tailbone falls, shooting nerve pain", "Ungli dabna ya reedh ki haddi ka nerve pain", "30C / 200C")
        )
    ),
    AilmentRepertoryEntry(
        id = "skin_wounds_burns",
        system = BodySystem.SKIN_BURNS,
        titleEn = "Cuts, Burns, Bites & Itching",
        titleUrdu = "Zakhm, Jalna, Keere Katna aur Kharish",
        titleUrduScript = "زخم، جلنا، کیڑے کاٹنا اور خارش",
        summaryEn = "First-aid skin care for minor burns, open cuts, insect stings, and itchy rashes.",
        summaryUrdu = "Jalne, katne, keere ke katne aur kharishdar jild ke liye.",
        matches = listOf(
            RemedyMatch("calendula", "Open cuts, scrapes, and abrasions for clean healing", "Katte zakhm aur chhilne ke liye antiseptic madad", "Q / 30C"),
            RemedyMatch("cantharis", "Minor thermal burns, scalds, and blisters", "Garam pani ya aag se mamooli jalna aur chhale", "30C"),
            RemedyMatch("apis", "Bee stings, puffy hives better with ice-cold compresses", "Makkhi katna aur barf se kam hone wali soojan", "30C"),
            RemedyMatch("ledum", "Puncture wounds, thorns, mosquito bites, black eye", "Keel/kanta chubhna aur aankh ka neel", "30C"),
            RemedyMatch("thuja", "Cauliflower warts, skin tags, oily skin", "Masse (warts) aur chikni jild", "30C"),
            RemedyMatch("sulphur", "Dry itchy eruptions worse from bed warmth and bathing", "Bistar ki garmi se barhne wali khushk kharish", "30C")
        )
    ),
    AilmentRepertoryEntry(
        id = "teething_women",
        system = BodySystem.WOMEN_CHILD,
        titleEn = "Teething, Cramps & Growth",
        titleUrdu = "Dant Nikalna, Mahwari aur Nashonuma",
        titleUrduScript = "دانت نکلنا، ماہواری اور نشوونما",
        summaryEn = "Gentle remedies for infant teething distress, menstrual cramps, and childhood growth.",
        summaryUrdu = "Bachon ke dant nikalne, mahwari ke dard aur kamzori ke liye.",
        matches = listOf(
            RemedyMatch("chamomilla", "Teething pain with screaming, wants to be carried", "Dant nikalne mein chirchirapan aur rona", "30C"),
            RemedyMatch("cina", "Worm irritation, teeth grinding, nose picking", "Pet ke keede aur neend mein dant peesna", "30C"),
            RemedyMatch("mag_phos", "Menstrual cramps eased by warm compresses", "Mahwari ka maror jo garam sekai se kam ho", "6X"),
            RemedyMatch("calc_phos", "Slow teething, growing pains in legs, post-illness recovery", "Der se dant nikalna aur tangon mein barhne ka dard", "6X"),
            RemedyMatch("pulsatilla", "Delayed periods with gentle tearful mood", "Mahwari mein rukawat aur jazbati kaifiyat", "30C")
        )
    ),
    AilmentRepertoryEntry(
        id = "sleep_nerves",
        system = BodySystem.SLEEP_STRESS,
        titleEn = "Insomnia, Burnout & Nerve Fatigue",
        titleUrdu = "Be-khwabi, Dimaghi Thakan aur Stress",
        titleUrduScript = "بے خوابی، دماغی تھکن اور ذہنی دباؤ",
        summaryEn = "Calm overworked minds, 3 AM waking, and study or caregiving fatigue.",
        summaryUrdu = "Zehni thakan, raat 3 baje neend tootna aur asabi kamzori ke liye.",
        matches = listOf(
            RemedyMatch("kali_phos", "Brain fatigue, exam burnout, and nervous sleeplessness", "Dimaghi thakan aur tension se neend na aana", "6X"),
            RemedyMatch("phosphoricum_acidum", "Deep mental exhaustion and apathy from long grief or study", "Parhai ya purane gham ke baad zehni thakan", "30C"),
            RemedyMatch("nux_vomica", "Waking at 3–4 AM thinking about work and deadlines", "Subah 3–4 baje aankh khulna aur kaam ki fikar", "30C"),
            RemedyMatch("cocculus", "Exhaustion & dizziness from losing sleep while caregiving", "Kam neend aur safar se thakan", "30C"),
            RemedyMatch("passiflora", "Gentle calming sleep tonic for overactive tired minds", "Dimaghi thakan aur be-khwabi mein pur-sukoon neend", "Q"),
            RemedyMatch("stramonium", "Night terrors in children needing light and company", "Andhere se dar aur raat ko darawne khwab", "30C")
        )
    )
)

internal val potencyGuideItems: List<PotencyGuideItem> = listOf(
    PotencyGuideItem(
        code = "Q",
        titleEn = "Mother Tincture (Q)",
        titleUrdu = "Mother Tincture (Q / Asal Qatre)",
        dilutionRatio = "Crude botanical extract (1:10 base)",
        scopeEn = "Used primarily for external washes (like Calendula Q for wounds) or gentle physiological support as directed.",
        scopeUrdu = "Zyada tar bahari istemal (jaise zakhm dhone ke liye Calendula Q) ya tabeeb ke mashware se qatron mein.",
        repetitionEn = "External wash: 10 drops in 1 cup boiled cooled water. Internal Q only under practitioner advice.",
        repetitionUrdu = "Bahari dhulai: 10 qatre 1 cup pani mein. Andaruni istemal sirf mashware se karein.",
        noteEn = "Never apply undiluted strong tinctures to open eyes or deep wounds.",
        noteUrdu = "Tez tincture ko bina pani milaye gehre zakhm ya aankh mein na lagayein."
    ),
    PotencyGuideItem(
        code = "6X / 12X",
        titleEn = "Decimal Biochemic (6X, 12X)",
        titleUrdu = "Decimal Biochemic (6X, 12X)",
        dilutionRatio = "1:10 serial dilution (6 or 12 steps)",
        scopeEn = "Standard potencies for Schüssler's 12 Biochemic Tissue Salts supporting mineral balance, cramps, and gradual recovery.",
        scopeUrdu = "12 Biochemic Tissue Salts ke liye standard taqat — namkiyat ki kami, maror aur jism ki bahali ke liye.",
        repetitionEn = "4 tablets (adults) or 2 tablets (children) dissolved under tongue 3–4 times daily.",
        repetitionUrdu = "Baligh: 4 goliyan, Bachay: 2 goliyan zubaan ke neeche din mein 3–4 bar.",
        noteEn = "Dissolve tablets on a clean tongue away from food; Mag Phos 6X works fast in warm water.",
        noteUrdu = "Khane se 20 minute pehle ya baad mein zubaan par chusein."
    ),
    PotencyGuideItem(
        code = "6C",
        titleEn = "Low Centesimal (6C)",
        titleUrdu = "Halki Taqat (6C)",
        dilutionRatio = "1:100 serial dilution (6 steps)",
        scopeEn = "Gentle physical-level action for sensitive individuals, infants, or frequent repetition in mild local complaints.",
        scopeUrdu = "Narm aur halki taqat — hasas afraad, chhote bachon aur rozana ki mamooli takleef ke liye.",
        repetitionEn = "3–4 globules 3 times daily for mild physical symptoms.",
        repetitionUrdu = "3–4 goliyan din mein 3 martaba.",
        noteEn = "Ideal starting potency when you want gentle physical tissue support.",
        noteUrdu = "Shuruati aur narm asar ke liye behtareen."
    ),
    PotencyGuideItem(
        code = "30C",
        titleEn = "Standard Acute (30C)",
        titleUrdu = "Aam Gharelu Taqat (30C)",
        dilutionRatio = "1:100 serial dilution (30 steps)",
        scopeEn = "The classic home-kit workhorse! Effective for acute colds, fevers, headaches, stomach upsets, sprains, and first aid.",
        scopeUrdu = "Ghar ke First-Aid box ki sab se mashhoor aur mufeed taqat — bukhar, zukam, sir dard, badhazmi aur chot ke liye.",
        repetitionEn = "Acute: every 1–3 hours for 3–5 doses, then taper to 3x daily and stop upon clear improvement.",
        repetitionUrdu = "Tez takleef mein har 1–3 ghante baad (3–5 khurak), aaram aane par waqfa barha kar band kar dein.",
        noteEn = "Do not continue repeating indefinitely once symptoms have resolved.",
        noteUrdu = "Behtari mukammal hote hi dawa band kar dein."
    ),
    PotencyGuideItem(
        code = "200C",
        titleEn = "High Acute / Shock (200C)",
        titleUrdu = "Tez Taqat (200C)",
        dilutionRatio = "1:100 serial dilution (200 steps)",
        scopeEn = "Deeper, faster action for sudden intense shock, blunt trauma (Arnica), acute grief (Ignatia), or severe sudden fever.",
        scopeUrdu = "Gehra aur tez asar — achanak shadeed chot, sadma, gham ya tez bukhar ke aaghaz mein.",
        repetitionEn = "1 dose (4 globules), wait and observe; repeat only after 6–12 hours if improvement stalls.",
        repetitionUrdu = "Sirf 1 khurak dein aur asar dekhein; zaroorat par 6–12 ghante baad dohraein.",
        noteEn = "Use sparingly; avoid daily mindless repetition of 200C.",
        noteUrdu = "200C ko rozana bar bar na dohraein."
    ),
    PotencyGuideItem(
        code = "1M",
        titleEn = "Constitutional High (1M)",
        titleUrdu = "Ala Mizaji Taqat (1M)",
        dilutionRatio = "1:100 serial dilution (1,000 steps)",
        scopeEn = "Deep constitutional potency typically prescribed as a single infrequent dose by a qualified homeopathic physician.",
        scopeUrdu = "Bohat gehri taqat jo aam taur par mahir homeopathic doctor purani ya mizaji bemariyon mein sirf 1 khurak dete hain.",
        repetitionEn = "Practitioner-guided single dose; not for routine self-repetition.",
        repetitionUrdu = "Sirf doctor ke mashware se ek khurak; khud bar bar istemal na karein.",
        noteEn = "Always consult a qualified homeopath before taking 1M or higher potencies.",
        noteUrdu = "1M ya is se zyada taqat ke liye hamesha tabeeb se mashwara karein."
    )
)

internal val firstAidScenarios: List<FirstAidScenario> = listOf(
    FirstAidScenario(
        id = "fa_bruise",
        titleEn = "Falls, Bumps & Bruises",
        titleUrdu = "Girna, Chot aur Neel Parna",
        urgencyNoteEn = "Check for concussion, loss of consciousness, or bone fracture before self-care.",
        urgencyNoteUrdu = "Sir par chot, behoshi ya haddi tootne ka shuba ho to foran hospital jayein.",
        primaryRemedyId = "arnica",
        backupRemedyId = "hypericum",
        actionStepsEn = listOf(
            "Rest the injured area and apply a cold cloth pack for 15 minutes",
            "Give Arnica 30C or 200C (4 globules) promptly after blunt trauma",
            "Switch to Hypericum if sharp shooting nerve pain is present"
        ),
        actionStepsUrdu = listOf(
            "Chot wali jagah ko aaram dein aur 15 minute thandi patti rakhein",
            "Foran Arnica 30C ya 200C ki 4 goliyan dein",
            "Agar nas mein bijli jaisa teekha dard ho to Hypericum dein"
        )
    ),
    FirstAidScenario(
        id = "fa_burn",
        titleEn = "Minor Kitchen Burns & Scalds",
        titleUrdu = "Mamooli Jalna aur Chhale",
        urgencyNoteEn = "Seek urgent medical care for large, deep, facial, or electrical/chemical burns.",
        urgencyNoteUrdu = "Gehre, bade ya chehre ke jalne par foran emergency doctor se ruju karein.",
        primaryRemedyId = "cantharis",
        backupRemedyId = "calendula",
        actionStepsEn = listOf(
            "Hold under cool (not ice-cold) running water for 15–20 minutes immediately",
            "Give Cantharis 30C every 30–60 minutes to calm stinging heat",
            "Do not pop blisters; cover loosely with clean sterile gauze"
        ),
        actionStepsUrdu = listOf(
            "Foran 15–20 minute tak saaf thande (barfeela nahi) chalte pani ke neeche rakhein",
            "Jalan kam karne ke liye Cantharis 30C har 30–60 minute baad dein",
            "Chhalon ko bilkul na phodein aur saaf patti se halke se dhanp dein"
        )
    ),
    FirstAidScenario(
        id = "fa_cut",
        titleEn = "Cuts, Scrapes & Minor Wounds",
        titleUrdu = "Katna aur Chhilne ke Zakhm",
        urgencyNoteEn = "Apply firm direct pressure if bleeding is heavy; get stitches/tetanus care when needed.",
        urgencyNoteUrdu = "Zyada khoon behne par dabao rakhein aur gehre zakhm ke liye tankon/tetanus ka khayal rakhein.",
        primaryRemedyId = "calendula",
        backupRemedyId = "ledum",
        actionStepsEn = listOf(
            "Rinse gently with clean cool water and mild diluted Calendula solution",
            "Use Calendula 30C orally to support clean tissue repair",
            "Use Ledum 30C (plus medical tetanus review) for deep nail/thorn punctures"
        ),
        actionStepsUrdu = listOf(
            "Saaf pani aur pani mein mile Calendula Q se zakhm ko narmi se dhoein",
            "Jaldi bharne ke liye Calendula 30C khane ke liye dein",
            "Agar keel ya kanta chubha ho to Ledum 30C dein aur tetanus check karwayein"
        )
    ),
    FirstAidScenario(
        id = "fa_sting",
        titleEn = "Insect Stings, Bee Bites & Hives",
        titleUrdu = "Makkhi Katna aur Jild par Soojan",
        urgencyNoteEn = "Call emergency services immediately if throat/tongue swells or breathing becomes hard.",
        urgencyNoteUrdu = "Agar saans phoolay ya gala soojay to foran emergency hospital le jayein.",
        primaryRemedyId = "apis",
        backupRemedyId = "ledum",
        actionStepsEn = listOf(
            "Scrape out stinger gently without squeezing venom sac; apply cold ice pack",
            "Give Apis Mellifica 30C for hot, rosy, puffy stinging swelling",
            "Give Ledum 30C if bite area feels cold or numb"
        ),
        actionStepsUrdu = listOf(
            "Dank ko aahista khurach kar nikalein aur barf ki patti rakhein",
            "Surkh aur chubhne wali soojan par Apis Mellifica 30C dein",
            "Agar katne ki jagah thandi mehsoos ho to Ledum 30C dein"
        )
    ),
    FirstAidScenario(
        id = "fa_stomach",
        titleEn = "Sudden Food Poisoning & Cramps",
        titleUrdu = "Food Poisoning aur Tez Maror",
        urgencyNoteEn = "Prioritize Oral Rehydration Salts (ORS); seek care if severe dehydration or blood occurs.",
        urgencyNoteUrdu = "Pani aur namkiyat (ORS) pilate rahein; shadeed kamzori par doctor ko dikhayein.",
        primaryRemedyId = "arsenicum",
        backupRemedyId = "mag_phos",
        actionStepsEn = listOf(
            "Sip oral rehydration fluids slowly every few minutes",
            "Give Arsenicum Album 30C for vomiting/diarrhea with burning and restlessness",
            "Give Mag Phos 6X in warm water if spasmodic cramping dominates"
        ),
        actionStepsUrdu = listOf(
            "Thoda thoda kar ke ORS ya saaf pani pilate rahein",
            "Qay/dast aur jalan mein Arsenicum Album 30C dein",
            "Tez maror hone par Mag Phos 6X neem-garam pani mein dein"
        )
    )
)
