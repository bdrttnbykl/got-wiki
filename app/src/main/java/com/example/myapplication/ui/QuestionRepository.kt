package com.example.myapplication.ui

object QuestionRepository {

    fun getQuestions(house: String): List<Question> {
        return when (house.lowercase()) {
            "stark" -> stark()
            "lannister" -> lannister()
            "targaryen" -> targaryen()
            "baratheon" -> baratheon()
            "martell" -> martell()
            "arryn" -> arryn()
            "greyjoy" -> greyjoy()
            "tyrell" -> tyrell()
            "tully" -> tully()
            "velaryon" -> velaryon()
            else -> emptyList()
        }
    }

    // 🐺 STARK (10)
    private fun stark() = listOf(
        q("Stark mottosu nedir?", listOf("Winter is Coming","Fire and Blood","Hear Me Roar","Ours is the Fury"), 0),
        q("Winterfell nerededir?", listOf("North","Dorne","Reach","Vale"), 0),
        q("Stark simgesi nedir?", listOf("Kurt","Aslan","Ejderha","Geyik"), 0),
        q("Ned Stark’ın lakabı?", listOf("Hand of the King","Kingslayer","The Hound","Young Wolf"), 0),
        q("Stark hanesinin kılıcı?", listOf("Ice","Longclaw","Oathkeeper","Heartsbane"), 0),
        q("Arya Stark’ın eğitmeni kim?", listOf("Syrio Forel","Bronn","Jaime","Barristan"), 0),
        q("Starklar hangi tanrıya inanır?", listOf("Old Gods","Seven","Lord of Light","Drowned God"), 0),
        q("Robb Stark’ın lakabı?", listOf("Young Wolf","White Wolf","Blackfish","Crow"), 0),
        q("Stark kalesi?", listOf("Winterfell","Casterly Rock","Highgarden","Storm’s End"), 0),
        q("Jon Snow’un Starklardaki yeri?", listOf("Piç","Lord","Kral","Şövalye"), 0)
    )

    // 🦁 LANNISTER (10)
    private fun lannister() = listOf(
        q("Lannister simgesi?", listOf("Aslan","Kurt","Ejderha","Geyik"), 0),
        q("Lannister mottosu?", listOf("Hear Me Roar","Winter is Coming","Fire and Blood","Growing Strong"), 0),
        q("Casterly Rock nerededir?", listOf("Westerlands","North","Vale","Dorne"), 0),
        q("Ünlü Lannister sözü?", listOf("Always pays his debts","Ours is the Fury","As High as Honor","Unbroken"), 0),
        q("Jaime’nin lakabı?", listOf("Kingslayer","Young Wolf","The Hound","Crow"), 0),
        q("Tyrion’un lakabı?", listOf("Imp","Kingslayer","Spider","Viper"), 0),
        q("Cersei kiminle evliydi?", listOf("Robert Baratheon","Ned Stark","Rhaegar","Stannis"), 0),
        q("Lannisterların gücü ne?", listOf("Altın","Ejderha","Büyü","Donanma"), 0),
        q("Lannister rengi?", listOf("Kırmızı","Siyah","Mavi","Yeşil"), 0),
        q("Casterly Rock ne tür yer?", listOf("Kale","Tapınak","Ada","Çöl"), 0)
    )

    // 🐉 TARGARYEN (10)
    private fun targaryen() = listOf(
        q("Targaryen mottosu?", listOf("Fire and Blood","Winter is Coming","Growing Strong","Hear Me Roar"), 0),
        q("Targaryen simgesi?", listOf("Ejderha","Aslan","Kurt","Gül"), 0),
        q("Kökenleri neresi?", listOf("Valyria","Braavos","Westeros","Qarth"), 0),
        q("Daenerys’in lakabı?", listOf("Mother of Dragons","Kingslayer","Young Wolf","Spider"), 0),
        q("Kaç ejderhası vardı?", listOf("3","1","2","4"), 0),
        q("Ejderha isimlerinden biri?", listOf("Drogon","Ghost","Nymeria","Ice"), 0),
        q("Targaryen saç rengi?", listOf("Beyaz","Siyah","Kahverengi","Kızıl"), 0),
        q("Aerys II lakabı?", listOf("Mad King","Young King","Fire King","Red King"), 0),
        q("Targaryen yönetim tarzı?", listOf("Monarşi","Demokrasi","Cumhuriyet","Teokrasi"), 0),
        q("Targaryenlerin gücü?", listOf("Ejderhalar","Altın","Donanma","Büyü"), 0)
    )

    // 🦌 BARATHEON (10)
    private fun baratheon() = listOf(
        q("Baratheon mottosu?", listOf("Ours is the Fury","Fire and Blood","Winter is Coming","Growing Strong"), 0),
        q("Baratheon simgesi?", listOf("Geyik","Aslan","Ejderha","Kurt"), 0),
        q("Robert neydi?", listOf("Kral","Lord","Şövalye","Rahip"), 0),
        q("Stannis hangi tanrıya inandı?", listOf("Lord of Light","Seven","Old Gods","Drowned God"), 0),
        q("Storm’s End kimin?", listOf("Baratheon","Stark","Lannister","Tyrell"), 0),
        q("Baratheon rengi?", listOf("Sarı","Kırmızı","Siyah","Yeşil"), 0),
        q("Renly neydi?", listOf("Lord","Kral","Rahip","Komutan"), 0),
        q("Hanedanın gücü?", listOf("Askeri güç","Altın","Ejderha","Büyü"), 0),
        q("Storm’s End nedir?", listOf("Kale","Şehir","Ada","Tapınak"), 0),
        q("Baratheon kökeni?", listOf("Stormlands","North","Dorne","Reach"), 0)
    )

    // ☀️ MARTELL (10)
    private fun martell() = listOf(
        q("Martell mottosu?", listOf("Unbowed, Unbent, Unbroken","Fire and Blood","Growing Strong","Ours is the Fury"), 0),
        q("Martell simgesi?", listOf("Güneş ve mızrak","Aslan","Ejderha","Gül"), 0),
        q("Martell bölgesi?", listOf("Dorne","Reach","North","Vale"), 0),
        q("Oberyn lakabı?", listOf("Red Viper","Kingslayer","Imp","Spider"), 0),
        q("Dorne iklimi?", listOf("Çöl","Soğuk","Ilıman","Dağlık"), 0),
        q("Martell rengi?", listOf("Turuncu","Siyah","Mavi","Yeşil"), 0),
        q("Martell yönetimi?", listOf("Prenslik","Krallık","Cumhuriyet","İmparatorluk"), 0),
        q("Ellaria kim?", listOf("Oberyn’in sevgilisi","Kraliçe","Rahibe","Komutan"), 0),
        q("Dorne savaş stili?", listOf("Gerilla","Deniz","Büyü","Kuşatma"), 0),
        q("Martell gücü?", listOf("Zehir","Altın","Ejderha","Donanma"), 0)
    )

    // 🦅 ARRYN (10)
    private fun arryn() = listOf(
        q("Arryn mottosu?", listOf("As High as Honor","Winter is Coming","Fire and Blood","Growing Strong"), 0),
        q("Arryn simgesi?", listOf("Kartal","Aslan","Ejderha","Kurt"), 0),
        q("Arryn kalesi?", listOf("Eyrie","Winterfell","Casterly Rock","Highgarden"), 0),
        q("Arryn bölgesi?", listOf("Vale","North","Dorne","Reach"), 0),
        q("Lysa kiminle evliydi?", listOf("Jon Arryn","Ned Stark","Tywin","Robert"), 0),
        q("Eyrie nerede?", listOf("Dağ","Çöl","Ada","Orman"), 0),
        q("Arryn rengi?", listOf("Mavi","Kırmızı","Siyah","Yeşil"), 0),
        q("Arryn gücü?", listOf("Savunma","Altın","Ejderha","Donanma"), 0),
        q("Robin Arryn kim?", listOf("Lord","Kral","Şövalye","Rahip"), 0),
        q("Arryn sadakati?", listOf("Onur","Korku","Altın","Güç"), 0)
    )

    // ⚓ GREYJOY (10)
    private fun greyjoy() = listOf(
        q("Greyjoy mottosu?", listOf("We Do Not Sow","Fire and Blood","Winter is Coming","Growing Strong"), 0),
        q("Greyjoy simgesi?", listOf("Kraken","Aslan","Ejderha","Geyik"), 0),
        q("Greyjoy bölgesi?", listOf("Iron Islands","Dorne","North","Reach"), 0),
        q("Drowned God kimin tanrısı?", listOf("Greyjoy","Stark","Tyrell","Arryn"), 0),
        q("Theon kim?", listOf("Rehine","Kral","Rahip","Lord"), 0),
        q("Greyjoy savaş stili?", listOf("Deniz","Kuşatma","Büyü","Atlı"), 0),
        q("Balon Greyjoy neydi?", listOf("Lord","Kral","Rahip","Şövalye"), 0),
        q("Greyjoy rengi?", listOf("Siyah","Kırmızı","Yeşil","Mavi"), 0),
        q("Greyjoy gücü?", listOf("Donanma","Altın","Ejderha","Büyü"), 0),
        q("Iron Islands neresi?", listOf("Ada","Çöl","Dağ","Orman"), 0)
    )

    // 🌹 TYRELL (10)
    private fun tyrell() = listOf(
        q("Tyrell mottosu?", listOf("Growing Strong","Winter is Coming","Fire and Blood","Ours is the Fury"), 0),
        q("Tyrell simgesi?", listOf("Gül","Aslan","Ejderha","Kurt"), 0),
        q("Tyrell bölgesi?", listOf("Reach","North","Dorne","Vale"), 0),
        q("Highgarden kimin?", listOf("Tyrell","Stark","Lannister","Arryn"), 0),
        q("Margaery neydi?", listOf("Kraliçe","Rahibe","Komutan","Prenses"), 0),
        q("Tyrell rengi?", listOf("Yeşil","Siyah","Kırmızı","Mavi"), 0),
        q("Tyrell gücü?", listOf("Tarım","Donanma","Ejderha","Büyü"), 0),
        q("Olenna lakabı?", listOf("Queen of Thorns","Red Viper","Imp","Spider"), 0),
        q("Reach neyle ünlü?", listOf("Verimli toprak","Altın","Ejderha","Buz"), 0),
        q("Tyrell yönetimi?", listOf("Lordluk","Krallık","Cumhuriyet","İmparatorluk"), 0)
    )

    // 🌊 TULLY (10)
    private fun tully() = listOf(
        q("Tully mottosu?", listOf("Family, Duty, Honor","Fire and Blood","Winter is Coming","Growing Strong"), 0),
        q("Tully simgesi?", listOf("Alabalık","Aslan","Ejderha","Geyik"), 0),
        q("Tully bölgesi?", listOf("Riverlands","North","Dorne","Reach"), 0),
        q("Riverrun kimin?", listOf("Tully","Stark","Lannister","Arryn"), 0),
        q("Catelyn’in ailesi?", listOf("Tully","Stark","Tyrell","Arryn"), 0),
        q("Tully rengi?", listOf("Mavi","Kırmızı","Yeşil","Siyah"), 0),
        q("Riverlands özelliği?", listOf("Nehirler","Çöl","Dağ","Ada"), 0),
        q("Tully gücü?", listOf("Savunma","Altın","Ejderha","Donanma"), 0),
        q("Edmure kim?", listOf("Lord","Kral","Rahip","Şövalye"), 0),
        q("Tully sadakati?", listOf("Aile","Korku","Altın","Güç"), 0)
    )

    // 🌊🐉 VELARYON (10)
    private fun velaryon() = listOf(
        q("Velaryon hangi haneye yakındır?", listOf("Targaryen","Stark","Lannister","Baratheon"), 0),
        q("Velaryon simgesi?", listOf("Deniz yılanı","Aslan","Ejderha","Gül"), 0),
        q("Velaryon bölgesi?", listOf("Driftmark","Dorne","North","Reach"), 0),
        q("Corlys lakabı?", listOf("Sea Snake","Red Viper","Kingslayer","Imp"), 0),
        q("Velaryon gücü?", listOf("Donanma","Altın","Ejderha","Büyü"), 0),
        q("Velaryon rengi?", listOf("Gümüş","Kırmızı","Yeşil","Siyah"), 0),
        q("Driftmark nedir?", listOf("Ada","Çöl","Dağ","Orman"), 0),
        q("Velaryon soyu?", listOf("Valyria","Westeros","Braavos","Qarth"), 0),
        q("Velaryon sadakati?", listOf("Targaryen","Stark","Lannister","Baratheon"), 0),
        q("Velaryon ünü?", listOf("Denizcilik","Tarım","Büyü","Altın"), 0)
    )

    // helper
    private fun q(text: String, options: List<String>, correct: Int) =
        Question(text, options, correct)
}
