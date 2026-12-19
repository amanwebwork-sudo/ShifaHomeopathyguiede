package com.example.data.model

enum class AppLanguage(val label: String, val shortLabel: String) {
    ENGLISH("English", "EN"),
    URDU_NASTALIQ("اردو (Nastaliq)", "اردو"),
    ROMAN_URDU("Roman Urdu", "RU")
}

enum class RemedyOrigin(val labelEn: String, val labelUrdu: String, val labelUrduScript: String) {
    PLANT("Botanical / Plant", "Nabatati (Poday)", "نباتاتی (پودے)"),
    MINERAL("Mineral", "Madani (Namkiyat)", "معدنی"),
    ANIMAL("Animal / Biological", "Haiwani", "حیوانی"),
    TISSUE_SALT("Biochemic Tissue Salt", "Biochemic Namak", "بائیوکیمک نمک"),
    CHEMICAL_ACID("Acids & Nosodes", "Tezab / Khas", "تیزابی و خاص")
}

enum class MmpVolume(val label: String, val shortCode: String) {
    VOL_1("MMP Vol. I", "Vol I"),
    VOL_2("MMP Vol. II", "Vol II"),
    VOL_3("MMP Vol. III", "Vol III"),
    VOL_4("MMP Vol. IV", "Vol IV"),
    VOL_5("MMP Vol. V", "Vol V"),
    VOL_6("MMP Vol. VI", "Vol VI")
}

enum class ClassicalSource(val labelEn: String, val labelUrduScript: String, val labelUrdu: String) {
    HAHNEMANN_MMP("Hahnemann MMP", "ہانیمن میٹیریا میڈیکا", "Hahnemann MMP"),
    CHRONIC_DISEASES("Chronic Diseases", "امراضِ مزمنہ", "Chronic Diseases"),
    BOERICKE_ALLEN("Boericke & Allen", "بوریک و ایلن", "Boericke & Allen"),
    BIOCHEMIC("12 Tissue Salts", "ٹشو سالٹس", "Tissue Salts"),
    ACUTE_KIT("Acute & First Aid", "فرسٹ ایڈ", "First Aid")
}

enum class BodySystem(
    val id: String,
    val titleEn: String,
    val titleUrdu: String,
    val titleUrduScript: String,
    val subtitleEn: String,
    val subtitleUrdu: String,
    val subtitleUrduScript: String
) {
    MIND_HEAD(
        id = "mind_head",
        titleEn = "Head, Mind & Headache",
        titleUrdu = "Sir Dard aur Zehni Sukoon",
        titleUrduScript = "سر درد اور ذہنی سکون",
        subtitleEn = "Migraine, vertigo, grief, exam stress",
        subtitleUrdu = "Adhe sir ka dard, chakkar, gham aur tension",
        subtitleUrduScript = "آدھے سر کا درد، چکر، غم اور ذہنی دباؤ"
    ),
    FEVER_IMMUNE(
        id = "fever_immune",
        titleEn = "Fever, Flu & Chills",
        titleUrdu = "Bukhar, Nazla aur Zukam",
        titleUrduScript = "بخار، نزلہ اور زکام",
        subtitleEn = "Sudden high fever, body ache, viral chills",
        subtitleUrdu = "Tez bukhar, jism dard, thand lagna",
        subtitleUrduScript = "تیز بخار، جسم درد، سردی لگنا"
    ),
    RESPIRATORY(
        id = "respiratory",
        titleEn = "Cough, Throat & Chest",
        titleUrdu = "Khansi, Gala aur Seena",
        titleUrduScript = "کھانسی، گلا اور سینہ",
        subtitleEn = "Dry cough, sore throat, sinus, wheezing",
        subtitleUrdu = "Khushk khansi, gala kharab, balgham aur saans",
        subtitleUrduScript = "خشک کھانسی، گلا خراب، بلغم اور سانس"
    ),
    DIGESTIVE(
        id = "digestive",
        titleEn = "Stomach, Gas & Acidity",
        titleUrdu = "Maida, Tezabiyat aur Hazma",
        titleUrduScript = "معدہ، تیزابیت اور ہاضمہ",
        subtitleEn = "Acidity, food poisoning, colic, constipation",
        subtitleUrdu = "Seene ki jalan, qabz, maror aur badhazmi",
        subtitleUrduScript = "سینے کی جلن، قبض، مروڑ اور بدہضمی"
    ),
    MUSCLES_JOINTS(
        id = "muscles_joints",
        titleEn = "Joints, Pain & Injury",
        titleUrdu = "Joroon ka Dard aur Chot",
        titleUrduScript = "جوڑوں کا درد اور چوٹ",
        subtitleEn = "Sprains, bruises, arthritis, backache",
        subtitleUrdu = "Moch, neel parna, kamar aur joroon ka dard",
        subtitleUrduScript = "موچ، نیل پڑنا، کمر اور جوڑوں کا درد"
    ),
    SKIN_BURNS(
        id = "skin_burns",
        titleEn = "Skin, Burns & Bites",
        titleUrdu = "Jild, Jalna aur Keere Katna",
        titleUrduScript = "جلد، جلنا اور کیڑے کاٹنا",
        subtitleEn = "Minor burns, cuts, itching, hives, boils",
        subtitleUrdu = "Jalne ke zakhm, kharish, phode aur katna",
        subtitleUrduScript = "جلنے کے زخم، خارش، پھوڑے اور کاٹنا"
    ),
    WOMEN_CHILD(
        id = "women_child",
        titleEn = "Children & Family Care",
        titleUrdu = "Bachon aur Khawateen ke Masail",
        titleUrduScript = "بچوں اور خواتین کے مسائل",
        subtitleEn = "Teething, colic, menstrual cramps, weakness",
        subtitleUrdu = "Dant nikalna, pet dard aur kamzori",
        subtitleUrduScript = "دانت نکلنا، پیٹ درد اور کمزوری"
    ),
    SLEEP_STRESS(
        id = "sleep_stress",
        titleEn = "Sleep, Nerves & Fatigue",
        titleUrdu = "Neend, Asabi Kamzori aur Thakan",
        titleUrduScript = "نیند، اعصابی کمزوری اور تھکن",
        subtitleEn = "Insomnia, nerve strain, mental exhaustion",
        subtitleUrdu = "Be-khwabi, dimaghi thakan aur ghabrahat",
        subtitleUrduScript = "بے خوابی، دماغی تھکن اور گھبراہٹ"
    )
}

data class HomeopathyRemedy(
    val id: String,
    val name: String,
    val nameUrduScript: String,
    val latinName: String,
    val commonName: String,
    val romanUrduSummary: String,
    val origin: RemedyOrigin,
    val systems: List<BodySystem>,
    val keynoteEn: String,
    val keynoteUrdu: String,
    val keynoteUrduScript: String,
    val primarySymptomsEn: List<String>,
    val primarySymptomsUrdu: List<String>,
    val mentalEmotionalEn: String,
    val mentalEmotionalUrdu: String,
    val betterByEn: List<String>,
    val betterByUrdu: List<String>,
    val worseByEn: List<String>,
    val worseByUrdu: List<String>,
    val recommendedPotency: String,
    val dosageAdultEn: String,
    val dosageAdultUrdu: String,
    val dosageChildEn: String,
    val dosageChildUrdu: String,
    val complementaryIds: List<String> = emptyList(),
    val antidoteIds: List<String> = emptyList(),
    val isFirstAid: Boolean = false,
    val isTissueSalt: Boolean = false,
    val tissueSaltNumber: String? = null,
    val mmpVolume: MmpVolume? = null,
    val classicalSource: ClassicalSource? = null,
    val provingNoteEn: String? = null,
    val provingNoteUrdu: String? = null,
    val searchKeywords: List<String> = emptyList()
) {
    val effectiveSource: ClassicalSource
        get() = classicalSource ?: when {
            mmpVolume != null -> ClassicalSource.HAHNEMANN_MMP
            isTissueSalt -> ClassicalSource.BIOCHEMIC
            else -> ClassicalSource.ACUTE_KIT
        }
}

data class RemedyMatch(
    val remedyId: String,
    val indicationEn: String,
    val indicationUrdu: String,
    val potency: String
)

data class AilmentRepertoryEntry(
    val id: String,
    val system: BodySystem,
    val titleEn: String,
    val titleUrdu: String,
    val titleUrduScript: String,
    val summaryEn: String,
    val summaryUrdu: String,
    val matches: List<RemedyMatch>
)

data class PotencyGuideItem(
    val code: String,
    val titleEn: String,
    val titleUrdu: String,
    val dilutionRatio: String,
    val scopeEn: String,
    val scopeUrdu: String,
    val repetitionEn: String,
    val repetitionUrdu: String,
    val noteEn: String,
    val noteUrdu: String
)

data class FirstAidScenario(
    val id: String,
    val titleEn: String,
    val titleUrdu: String,
    val urgencyNoteEn: String,
    val urgencyNoteUrdu: String,
    val primaryRemedyId: String,
    val backupRemedyId: String,
    val actionStepsEn: List<String>,
    val actionStepsUrdu: List<String>
)
