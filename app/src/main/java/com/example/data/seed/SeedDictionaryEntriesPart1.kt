package com.example.data.seed

import com.example.data.local.DictionaryCodec
import com.example.data.local.DictionaryEntryEntity
import com.example.data.model.ContextualExample
import com.example.data.model.LarousseSense

internal fun makeEntry(
    id: Int,
    kanji: String,
    kana: String,
    romaji: String,
    frenchHeadword: String,
    partOfSpeech: String,
    jlptLevel: String,
    category: String,
    radicals: List<String>,
    kanjiChars: List<String>,
    senses: List<LarousseSense>,
    examples: List<ContextualExample>,
    etymologyNote: String,
    illustrationType: String,
    isFeatured: Boolean = false
): DictionaryEntryEntity {
    val searchTokens = buildString {
        append(kanji).append(' ')
        append(kana).append(' ')
        append(romaji.lowercase()).append(' ')
        append(frenchHeadword.lowercase()).append(' ')
        append(category.lowercase()).append(' ')
        senses.forEach { append(it.definitionRichText.lowercase()).append(' ') }
    }
    return DictionaryEntryEntity(
        id = id,
        kanji = kanji,
        kana = kana,
        romaji = romaji,
        frenchHeadword = frenchHeadword,
        partOfSpeech = partOfSpeech,
        jlptLevel = jlptLevel,
        category = category,
        radicalsCsv = radicals.joinToString(","),
        kanjiCharsCsv = kanjiChars.joinToString(","),
        searchTokens = searchTokens,
        sensesJson = DictionaryCodec.encodeSenses(senses),
        examplesJson = DictionaryCodec.encodeExamples(examples),
        etymologyNote = etymologyNote,
        illustrationType = illustrationType,
        isFeatured = isFeatured
    )
}

object SeedDictionaryEntriesPart1 {
    fun getEntries(): List<DictionaryEntryEntity> = listOf(
        makeEntry(
            id = 1,
            kanji = "山",
            kana = "やま",
            romaji = "yama",
            frenchHeadword = "montagne ; mont ; tas, sommet",
            partOfSpeech = "n.f.",
            jlptLevel = "N5",
            category = "Nature",
            radicals = listOf("山"),
            kanjiChars = listOf("山"),
            senses = listOf(
                LarousseSense(
                    1, "(général)", "Géographie",
                    "**Élévation naturelle** importante du terrain ; {{massif montagneux}} ou volcan. Se lit **san** dans les noms propres comme *Fuji-san*.",
                    synonyms = listOf("岳 (take)", "峰 (mine)"),
                    antonyms = listOf("谷 (tani, vallée)", "海 (umi, mer)")
                ),
                LarousseSense(
                    2, "(fig.)", "Sens étendu",
                    "**Amas, pile** importante d'objets (ex. : *une montagne de dossiers*) ; {{point culminant}} ou moment critique d'une action."
                )
            ),
            examples = listOf(
                ContextualExample("日本の山はとても美しいです。", "にほんのやまはとてもうつくしいです。", "Nihon no yama wa totemo utsukushii desu.", "Les **montagnes** du Japon sont très {{belles}}."),
                ContextualExample("週末に富士山へ登ります。", "しゅうまつにふじさんへのぼります。", "Shuumatsu ni Fujisan e noborimasu.", "Ce week-end, je fais l'ascension du **mont Fuji**."),
                ContextualExample("机の上に本の山がある。", "つくえのうえにほんのやまがある。", "Tsukue no ue ni hon no yama ga aru.", "Il y a une **pile de livres** sur le bureau.")
            ),
            etymologyNote = "Au Japon, plus de 70 % du territoire est montagneux. Dans la tradition shintoïste, de nombreuses montagnes sont vénérées comme des demeures sacrées des divinités (kami).",
            illustrationType = "mountain",
            isFeatured = true
        ),
        makeEntry(
            id = 2,
            kanji = "川",
            kana = "かわ",
            romaji = "kawa",
            frenchHeadword = "rivière ; fleuve ; cours d'eau",
            partOfSpeech = "n.f. / n.m.",
            jlptLevel = "N5",
            category = "Nature",
            radicals = listOf("川"),
            kanjiChars = listOf("川"),
            senses = listOf(
                LarousseSense(
                    1, "(courant)", "Hydronymie",
                    "**Cours d'eau naturel** s'écoulant vers la mer ou un lac. En japonais, on ne distingue pas strictement *fleuve* et *rivière*.",
                    synonyms = listOf("河 (kawa, grand fleuve)"),
                    antonyms = listOf("山 (yama)")
                ),
                LarousseSense(
                    2, "(litt.)", "Composés",
                    "En composition après un nom propre, se sonorise souvent en **-gawa** (ex. : *Tamagawa*, la rivière Tama)."
                )
            ),
            examples = listOf(
                ContextualExample("家の近くにきれいな川が流れている。", "いえのちかくにきれいなかわがながれている。", "Ie no chikaku ni kirei na kawa ga nagarete iru.", "Une **rivière limpide** coule près de la maison."),
                ContextualExample("夏に子どもたちが川で遊びます。", "なつにこどもたちがかわであそびます。", "Natsu ni kodomotachi ga kawa de asobimasu.", "En été, les enfants jouent dans la **rivière**.")
            ),
            etymologyNote = "Trois traits verticaux issus du dessin archaïque d'une eau vive serpentant entre deux rives.",
            illustrationType = "river"
        ),
        makeEntry(
            id = 3,
            kanji = "日",
            kana = "ひ / にち",
            romaji = "hi / nichi",
            frenchHeadword = "soleil ; jour ; journée",
            partOfSpeech = "n.m.",
            jlptLevel = "N5",
            category = "Temps",
            radicals = listOf("日"),
            kanjiChars = listOf("日"),
            senses = listOf(
                LarousseSense(
                    1, "(courant)", "Astronomie",
                    "**Astre du jour**, lumière solaire (*hi*). Ex. : **hi ga noboru**, {{le soleil se lève}}.",
                    synonyms = listOf("太陽 (taiyou)")
                ),
                LarousseSense(
                    2, "(courant)", "Chronologie",
                    "**Journée**, durée de 24 heures ou {{date du calendrier}} (*nichi* / *-ka*). Base des jours de la semaine."
                )
            ),
            examples = listOf(
                ContextualExample("今日はとてもいい日ですね。", "きょうはとてもいいひですね。", "Kyou wa totemo ii hi desu ne.", "C'est vraiment une **belle journée** aujourd'hui."),
                ContextualExample("毎日日本語を勉強しています。", "まいにちにほんごをべんきょうしています。", "Mainichi Nihongo o benkyou shite imasu.", "J'étudie le japonais **tous les jours**.")
            ),
            etymologyNote = "Le Japon s'appelle 日本 (**Nihon**, littéralement « l'origine du soleil »), d'où son surnom d'Empire du Soleil-Levant.",
            illustrationType = "sun"
        ),
        makeEntry(
            id = 4,
            kanji = "月",
            kana = "つき / げつ",
            romaji = "tsuki / getsu",
            frenchHeadword = "lune ; mois",
            partOfSpeech = "n.f. / n.m.",
            jlptLevel = "N5",
            category = "Temps",
            radicals = listOf("月"),
            kanjiChars = listOf("月"),
            senses = listOf(
                LarousseSense(
                    1, "(courant)", "Astronomie",
                    "**Satellite naturel** de la Terre (*tsuki*). Célébrée lors du festival automnal **O-tsukimi**.",
                    synonyms = listOf("お月さま (o-tsukisama)")
                ),
                LarousseSense(
                    2, "(courant)", "Calendrier",
                    "**Mois de l'année** (*-gatsu*) : janvier se dit *ichigatsu*, février *nigatsu*, etc."
                )
            ),
            examples = listOf(
                ContextualExample("今夜は満月がとても美しい。", "こんやはまんげつがとてもうつくしい。", "Kon'ya wa mangetsu ga totemo utsukushii.", "Ce soir, la **pleine lune** est magnifique."),
                ContextualExample("来月京都へ旅行します。", "らいげつきょうとへりょこうします。", "Raigetsu Kyouto e ryokou shimasu.", "Le **mois prochain**, je voyage à Kyoto.")
            ),
            etymologyNote = "Comme en français où « mois » et « lune » sont liés historiquement, le kanji 月 unit le cycle lunaire et la division de l'année.",
            illustrationType = "moon"
        ),
        makeEntry(
            id = 5,
            kanji = "木",
            kana = "き / もく",
            romaji = "ki / moku",
            frenchHeadword = "arbre ; bois (matériau)",
            partOfSpeech = "n.m.",
            jlptLevel = "N5",
            category = "Nature",
            radicals = listOf("木"),
            kanjiChars = listOf("木"),
            senses = listOf(
                LarousseSense(
                    1, "(botanique)", "Nature",
                    "**Végétal ligneux** de grande taille comportant un tronc et des branches (*ki*).",
                    synonyms = listOf("樹木 (jumoku)")
                ),
                LarousseSense(
                    2, "(matière)", "Artisanat",
                    "**Bois d'œuvre**, matière végétale utilisée en architecture et menuiserie traditionnelle."
                )
            ),
            examples = listOf(
                ContextualExample("公園に大きな木がたくさんあります。", "こうえんにおおきなきがたくさんあります。", "Kouen ni ookina ki ga takusan arimasu.", "Il y a beaucoup de grands **arbres** dans le parc."),
                ContextualExample("この家は木で作られています。", "このいえはきでつくられています。", "Kono ie wa ki de tsukurarete imasu.", "Cette maison est construite en **bois**.")
            ),
            etymologyNote = "Clé fondamentale (部首) servant à former des centaines de caractères liés aux plantes et au bois : 林 (bosquet), 森 (forêt), 桜 (cerisier).",
            illustrationType = "tree"
        ),
        makeEntry(
            id = 6,
            kanji = "水",
            kana = "みず / すい",
            romaji = "mizu / sui",
            frenchHeadword = "eau ; liquide frais",
            partOfSpeech = "n.f.",
            jlptLevel = "N5",
            category = "Nature",
            radicals = listOf("水"),
            kanjiChars = listOf("水"),
            senses = listOf(
                LarousseSense(
                    1, "(courant)", "Élément",
                    "**Eau potable** ou naturelle à température ambiante ou fraîche (*mizu*). Pour l'eau chaude, on emploie **お湯 (o-yu)**.",
                    antonyms = listOf("火 (hi, feu)", "お湯 (o-yu, eau chaude)")
                ),
                LarousseSense(
                    2, "(composé)", "Calendrier",
                    "Évoque la **fluidité**, la mer ou **mercredi** (*suiyoubi*, jour de l'élément eau)."
                )
            ),
            examples = listOf(
                ContextualExample("冷たい水をください。", "つめたいみずをください。", "Tsumetai mizu o kudasai.", "De l'**eau fraîche**, s'il vous plaît."),
                ContextualExample("植物に毎日水をあげます。", "しょくぶつにまいにちみずをあげます。", "Shokubutsu ni mainichi mizu o agemasu.", "J'arrose les plantes avec de l'**eau** tous les jours.")
            ),
            etymologyNote = "Lorsqu'il sert de radical à gauche d'un kanji, 水 se transforme en trois gouttes appelées **sanzui** (氵), comme dans 海 (mer) ou 泳 (nager).",
            illustrationType = "water"
        ),
        makeEntry(
            id = 7,
            kanji = "火",
            kana = "ひ / か",
            romaji = "hi / ka",
            frenchHeadword = "feu ; flamme ; incendie",
            partOfSpeech = "n.m.",
            jlptLevel = "N5",
            category = "Nature",
            radicals = listOf("火"),
            kanjiChars = listOf("火"),
            senses = listOf(
                LarousseSense(
                    1, "(courant)", "Élément",
                    "**Combustion** produisant chaleur et lumière (*hi*). Ex. : **hi o tsukeru**, {{allumer le feu}}.",
                    synonyms = listOf("炎 (honoo, flamme)"),
                    antonyms = listOf("水 (mizu, eau)")
                ),
                LarousseSense(
                    2, "(composé)", "Usage",
                    "Dans **kaji** (火事), désigne un **incendie** ; dans **kazan** (火山), un **volcan**."
                )
            ),
            examples = listOf(
                ContextualExample("キャンプで暖かい火を囲みました。", "キャンプであたたかいひをかこみました。", "Kyanpu de atatakai hi o kakomimashita.", "Au camping, nous nous sommes réunis autour d'un bon **feu**."),
                ContextualExample("火の取り扱いに注意してください。", "ひのとりあつかいにちゅういしてください。", "Hi no toriatsukai ni chuui shite kudasai.", "Veuillez faire attention en manipulant le **feu**.")
            ),
            etymologyNote = "Représente des flammes dansantes. Au bas d'un caractère, ce radical devient quatre points (**rekka**, 灬).",
            illustrationType = "fire"
        ),
        makeEntry(
            id = 8,
            kanji = "人",
            kana = "ひと / じん",
            romaji = "hito / jin",
            frenchHeadword = "personne ; être humain ; individu",
            partOfSpeech = "n.f. / n.m.",
            jlptLevel = "N5",
            category = "Quotidien",
            radicals = listOf("人"),
            kanjiChars = listOf("人"),
            senses = listOf(
                LarousseSense(
                    1, "(général)", "Société",
                    "**Être humain** en général, quelqu'un (*hito*). Ex. : **yasashii hito**, {{une personne bienveillante}}.",
                    synonyms = listOf("人間 (ningen, humanité)", "方 (kata, poli)")
                ),
                LarousseSense(
                    2, "(suffixe)", "Nationalité",
                    "Suffixe **-jin** indiquant l'origine ou la nationalité : **Furansu-jin** ({{Français}}), **Nihon-jin** ({{Japonais}})."
                )
            ),
            examples = listOf(
                ContextualExample("あの人はとても親切な先生です。", "あのひとはとてもしんせつなせんせいです。", "Ano hito wa totemo shinsetsu na sensei desu.", "Cette **personne** est un professeur très aimable."),
                ContextualExample("私はフランス人です。", "わたしはふらんすじんです。", "Watashi wa Furansu-jin desu.", "Je suis **Français(e)**.")
            ),
            etymologyNote = "Deux traits qui s'appuient l'un sur l'autre : une image souvent citée au Japon pour rappeler que l'être humain n'existe qu'en s'entraidant.",
            illustrationType = "person"
        ),
        makeEntry(
            id = 9,
            kanji = "口",
            kana = "くち / こう",
            romaji = "kuchi / kou",
            frenchHeadword = "bouche ; entrée ; ouverture",
            partOfSpeech = "n.f.",
            jlptLevel = "N5",
            category = "Quotidien",
            radicals = listOf("口"),
            kanjiChars = listOf("口"),
            senses = listOf(
                LarousseSense(
                    1, "(anatomie)", "Corps humain",
                    "**Cavité buccale** permettant de parler et de manger (*kuchi*)."
                ),
                LarousseSense(
                    2, "(fig.)", "Signalisation",
                    "**Entrée ou sortie** d'un lieu, notamment dans les gares : **deguchi** (出口, {{sortie}}), **iriguchi** (入口, {{entrée}})."
                )
            ),
            examples = listOf(
                ContextualExample("駅の東口で待ち合わせしましょう。", "えきのひがしぐちでまちあわせしましょう。", "Eki no higashiguchi de machiawase shimashou.", "Retrouvons-nous à la **sortie est** de la gare."),
                ContextualExample("大きい口を開けてください。", "おおきいくちをあけてください。", "Ookii kuchi o akete kudasai.", "Veuillez ouvrir grand la **bouche**.")
            ),
            etymologyNote = "Le radical 口 apparaît dans de nombreux kanji liés à la parole, au chant, ou à l'alimentation (唱, 味, 問).",
            illustrationType = "mouth"
        ),
        makeEntry(
            id = 10,
            kanji = "目",
            kana = "め / もく",
            romaji = "me / moku",
            frenchHeadword = "œil ; regard ; point de vue",
            partOfSpeech = "n.m.",
            jlptLevel = "N5",
            category = "Quotidien",
            radicals = listOf("目"),
            kanjiChars = listOf("目"),
            senses = listOf(
                LarousseSense(
                    1, "(anatomie)", "Corps",
                    "**Organe de la vision** (*me*). Au pluriel, les yeux.",
                    synonyms = listOf("瞳 (hitomi, pupille)")
                ),
                LarousseSense(
                    2, "(suffixe)", "Ordinal",
                    "Placé après un compteur, forme un **adjectif ordinal** : **ichiban-me** ({{le premier}}), **futsuka-me** ({{le deuxième jour}})."
                )
            ),
            examples = listOf(
                ContextualExample("猫の目が暗闇で光っています。", "ねこのめがくらやみでひかっています。", "Neko no me ga kurayami de hikatte imasu.", "Les **yeux** du chat brillent dans l'obscurité."),
                ContextualExample("これは私の二番目の本です。", "これはわたしのにばんめのほんです。", "Kore wa watashi no niban-me no hon desu.", "C'est mon **deuxième** livre.")
            ),
            etymologyNote = "Redressé verticalement à l'époque des sceaux pour s'intégrer dans un carré harmonieux.",
            illustrationType = "eye"
        ),
        makeEntry(
            id = 11,
            kanji = "心",
            kana = "こころ / しん",
            romaji = "kokoro / shin",
            frenchHeadword = "cœur ; esprit ; âme ; intention",
            partOfSpeech = "n.m.",
            jlptLevel = "N4",
            category = "Sentiments",
            radicals = listOf("心"),
            kanjiChars = listOf("心"),
            senses = listOf(
                LarousseSense(
                    1, "(psychologie)", "Intériorité",
                    "**Siège des sentiments**, de la sensibilité et de la conscience (*kokoro*). Ex. : **kokoro ga atatakai**, {{avoir bon cœur}}.",
                    synonyms = listOf("気持ち (kimochi)", "精神 (seishin)")
                ),
                LarousseSense(
                    2, "(fig.)", "Centre",
                    "**Cœur ou centre** d'une chose (*chuu-shin*, 中心, le centre)."
                )
            ),
            examples = listOf(
                ContextualExample("美しい音楽が心に響きます。", "うつくしいおんがくがこころにひびきます。", "Utsukushii ongaku ga kokoro ni hibikimasu.", "Une belle musique résonne dans le **cœur**."),
                ContextualExample("心から感謝しています。", "こころからかんしゃしています。", "Kokoro kara kansha shite imasu.", "Je vous remercie du **fond du cœur**.")
            ),
            etymologyNote = "Notion culturelle clé au Japon : *kokoro* unit le cœur affectif et l'esprit rationnel en un seul concept.",
            illustrationType = "heart"
        ),
        makeEntry(
            id = 12,
            kanji = "女",
            kana = "おんな / じょ",
            romaji = "onna / jo",
            frenchHeadword = "femme ; féminin",
            partOfSpeech = "n.f.",
            jlptLevel = "N5",
            category = "Quotidien",
            radicals = listOf("女"),
            kanjiChars = listOf("女"),
            senses = listOf(
                LarousseSense(
                    1, "(courant)", "Personne",
                    "**Femme**, personne de sexe féminin. Pour être poli, on dit **josei** (女性) ou **onna no hito**.",
                    synonyms = listOf("女性 (josei)"),
                    antonyms = listOf("男 (otoko, homme)")
                )
            ),
            examples = listOf(
                ContextualExample("あの女の人は有名な作家です。", "あのおんなのひとはゆうめいなさっかです。", "Ano onna no hito wa yuumei na sakka desu.", "Cette **femme** est une écrivaine célèbre."),
                ContextualExample("女の子が公園で笑っている。", "おんなのこがこうえんでわらっている。", "Onna no ko ga kouen de waratte iru.", "Une **petite fille** rit dans le parc.")
            ),
            etymologyNote = "Sert de radical à des kanji évoquant la grâce, la famille et l'affection, comme 好 (aimer) ou 安 (paix, sérénité).",
            illustrationType = "woman"
        ),
        makeEntry(
            id = 13,
            kanji = "子",
            kana = "こ / し",
            romaji = "ko / shi",
            frenchHeadword = "enfant ; petit (d'un animal)",
            partOfSpeech = "n.m. / n.f.",
            jlptLevel = "N5",
            category = "Quotidien",
            radicals = listOf("子"),
            kanjiChars = listOf("子"),
            senses = listOf(
                LarousseSense(
                    1, "(courant)", "Famille",
                    "**Enfant**, garçon ou fille (*kodomo*, 子供). Ex. : **ko-neko** (子猫, {{chaton}}).",
                    synonyms = listOf("子ども (kodomo)")
                ),
                LarousseSense(
                    2, "(suffixe)", "Prénoms",
                    "Terminaison classique **-ko** dans de nombreux prénoms féminins japonais (*Hanako*, *Yuko*)."
                )
            ),
            examples = listOf(
                ContextualExample("子どもたちが元気に走っている。", "こどもたちがげんきにはしっている。", "Kodomotachi ga genki ni hashitte iru.", "Les **enfants** courent avec énergie."),
                ContextualExample("庭に可愛い子犬がいます。", "にわにかわいいこいぬがいます。", "Niwa ni kawaii koinu ga imasu.", "Il y a un mignon **chiot** dans le jardin.")
            ),
            etymologyNote = "Combiné avec 女 (mère), forme 好 (aimer) ; combiné avec un toit 宀, forme 字 (caractère, lettre).",
            illustrationType = "child"
        ),
        makeEntry(
            id = 14,
            kanji = "土",
            kana = "つち / ど",
            romaji = "tsuchi / do",
            frenchHeadword = "terre ; sol ; argile",
            partOfSpeech = "n.f.",
            jlptLevel = "N5",
            category = "Nature",
            radicals = listOf("土"),
            kanjiChars = listOf("土"),
            senses = listOf(
                LarousseSense(
                    1, "(courant)", "Matière",
                    "**Terre végétale**, sol ou argile (*tsuchi*). Utilisée notamment en poterie japonaise.",
                    synonyms = listOf("地面 (jimen, sol)")
                ),
                LarousseSense(
                    2, "(composé)", "Calendrier",
                    "Désigne **samedi** (*doyoubi*, 土曜日) et le territoire (*tochi*, 土地)."
                )
            ),
            examples = listOf(
                ContextualExample("柔らかい土に種をまきました。", "やわらかいつちにたねをまきました。", "Yawarakai tsuchi ni tane o makimashita.", "J'ai semé des graines dans la **terre** meuble."),
                ContextualExample("土曜日に友達と会います。", "どようびにともだちとあいます。", "Doyoubi ni tomodachi to aimasu.", "Je retrouve mes amis **samedi**.")
            ),
            etymologyNote = "Le trait inférieur plus long symbolise le socle terrestre ; à ne pas confondre avec 士 (samouraï / érudit) dont le trait supérieur est plus long.",
            illustrationType = "earth"
        ),
        makeEntry(
            id = 15,
            kanji = "田",
            kana = "た / でん",
            romaji = "ta / den",
            frenchHeadword = "rizière ; champ inondé",
            partOfSpeech = "n.f.",
            jlptLevel = "N5",
            category = "Nature",
            radicals = listOf("田"),
            kanjiChars = listOf("田"),
            senses = listOf(
                LarousseSense(
                    1, "(agriculture)", "Campagne",
                    "**Rizière** cultivée et irriguée (*ta* ou *tanbo*). Élément central du paysage rural japonais.",
                    synonyms = listOf("田んぼ (tanbo)")
                ),
                LarousseSense(
                    2, "(patronymie)", "Noms",
                    "Très fréquent dans les noms de famille japonais : **Tanaka** (田中, milieu des rizières), **Yamada** (山田)."
                )
            ),
            examples = listOf(
                ContextualExample("春に田んぼに水が張られます。", "はるにたんぼにみずがはられます。", "Haru ni tanbo ni mizu ga hararemasu.", "Au printemps, les **rizières** sont remplies d'eau."),
                ContextualExample("田中さんは親切な同僚です。", "たなかさんはしんせつなどうりょうです。", "Tanaka-san wa shinsetsu na douryou desu.", "M. **Tanaka** est un collègue aimable.")
            ),
            etymologyNote = "Représente directement le quadrillage géométrique des diguettes retenant l'eau dans les rizières en terrasses.",
            illustrationType = "field"
        ),
        makeEntry(
            id = 16,
            kanji = "雨",
            kana = "あめ / う",
            romaji = "ame / u",
            frenchHeadword = "pluie ; averse",
            partOfSpeech = "n.f.",
            jlptLevel = "N5",
            category = "Nature",
            radicals = listOf("雨"),
            kanjiChars = listOf("雨"),
            senses = listOf(
                LarousseSense(
                    1, "(météo)", "Climat",
                    "**Précipitation d'eau** tombant des nuages (*ame*). Ex. : **ame ga furu**, {{il pleut}}.",
                    antonyms = listOf("晴れ (hare, beau temps)")
                ),
                LarousseSense(
                    2, "(litt.)", "Saisons",
                    "La saison des pluies en juin-juillet au Japon porte le nom poétique de **tsuyu** (梅雨, pluie des prunes)."
                )
            ),
            examples = listOf(
                ContextualExample("朝から雨が降っています。", "あさからあめがふっています。", "Asa kara ame ga futte imasu.", "Il tombe de la **pluie** depuis ce matin."),
                ContextualExample("雨がやんだら散歩に行きましょう。", "あめがやんだらさんぽにいきましょう。", "Ame ga yandara sanpo ni ikimashou.", "Allons nous promener quand la **pluie** cessera.")
            ),
            etymologyNote = "Le radical 雨 coiffe tous les phénomènes météorologiques : 雪 (neige), 雲 (nuage), 雷 (tonnerre), 霧 (brouillard).",
            illustrationType = "rain"
        ),
        makeEntry(
            id = 17,
            kanji = "花",
            kana = "はな / か",
            romaji = "hana / ka",
            frenchHeadword = "fleur ; floraison ; beauté éphémère",
            partOfSpeech = "n.f.",
            jlptLevel = "N5",
            category = "Nature",
            radicals = listOf("艹"),
            kanjiChars = listOf("花"),
            senses = listOf(
                LarousseSense(
                    1, "(botanique)", "Nature",
                    "**Fleur** d'une plante ou d'un arbre (*hana*). Ex. : **hana ga saku**, {{les fleurs éclosent}}.",
                    synonyms = listOf("草花 (kusabana)")
                ),
                LarousseSense(
                    2, "(culture)", "Tradition",
                    "Sans précision, évoque souvent les fleurs de **cerisier** ou l'art floral (**ikebana**, 生け花)."
                )
            ),
            examples = listOf(
                ContextualExample("春になると綺麗な花が咲きます。", "はるになるときれいなはながさきます。", "Haru ni naru to kirei na hana ga sakimasu.", "Au printemps, de jolies **fleurs** s'épanouissent."),
                ContextualExample("誕生日に花束を贈りました。", "たんじょうびにはなたばをおくりました。", "Tanjoubi ni hanataba o okurimashita.", "J'ai offert un **bouquet de fleurs** pour son anniversaire.")
            ),
            etymologyNote = "On retrouve 花 dans **hanami** (花見, contemplation des fleurs au printemps) et **hanabi** (花火, litt. « fleurs de feu », feu d'artifice).",
            illustrationType = "flower"
        ),
        makeEntry(
            id = 18,
            kanji = "本",
            kana = "ほん / もと",
            romaji = "hon / moto",
            frenchHeadword = "livre ; origine ; vérité",
            partOfSpeech = "n.m. / n.f.",
            jlptLevel = "N5",
            category = "Culture",
            radicals = listOf("木"),
            kanjiChars = listOf("本"),
            senses = listOf(
                LarousseSense(
                    1, "(courant)", "Lecture",
                    "**Livre, ouvrage** imprimé (*hon*). Ex. : **hon o yomu**, {{lire un livre}}.",
                    synonyms = listOf("書物 (shomotsu)", "書籍 (shoseki)")
                ),
                LarousseSense(
                    2, "(abstrait)", "Étymologie",
                    "**Origine, base, racine** (*moto*) ; sert aussi à dire « authentique » (**hontou**, 本当) et à compter les objets longs (*ippon, nihon*)."
                )
            ),
            examples = listOf(
                ContextualExample("図書館で面白い本を借りました。", "としょかんでおもしろいほんをかりました。", "Toshokan de omoshiroi hon o karimashita.", "J'ai emprunté un **livre** passionnant à la bibliothèque."),
                ContextualExample("この本は日本語で書かれています。", "このほんはにほんごでかかれています。", "Kono hon wa Nihongo de kakarete imasu.", "Ce **livre** est écrit en japonais.")
            ),
            etymologyNote = "Un trait à la base de l'arbre 木 indique les racines — ce qui est fondamental, puis le recueil de savoir fondamental : le livre.",
            illustrationType = "book"
        ),
        makeEntry(
            id = 19,
            kanji = "林",
            kana = "はやし / りん",
            romaji = "hayashi / rin",
            frenchHeadword = "bosquet ; petit bois",
            partOfSpeech = "n.m.",
            jlptLevel = "N4",
            category = "Nature",
            radicals = listOf("木"),
            kanjiChars = listOf("林"),
            senses = listOf(
                LarousseSense(
                    1, "(géographie)", "Paysage",
                    "**Petit bois**, ensemble clairsemé d'arbres, plus modeste qu'une grande forêt (**mori**, 森).",
                    synonyms = listOf("森 (mori, grande forêt)")
                )
            ),
            examples = listOf(
                ContextualExample("村の後ろに静かな林があります。", "むらのうしろにしずかなはやしがあります。", "Mura no ushiro ni shizuka na hayashi ga arimasu.", "Derrière le village se trouve un **bosquet** paisible."),
                ContextualExample("竹林の中を歩くのは気持ちいい。", "ちくりんのなかをあるくのはきもちいい。", "Chikurin no naka o aruku no wa kimochi ii.", "Il est agréable de marcher dans une **bambouseraie**.")
            ),
            etymologyNote = "Progression visuelle remarquable : 木 (1 arbre) → 林 (2 arbres, bosquet) → 森 (3 arbres, forêt dense).",
            illustrationType = "forest"
        ),
        makeEntry(
            id = 20,
            kanji = "森",
            kana = "もり / しん",
            romaji = "mori / shin",
            frenchHeadword = "forêt dense ; bois sacré",
            partOfSpeech = "n.f.",
            jlptLevel = "N4",
            category = "Nature",
            radicals = listOf("木"),
            kanjiChars = listOf("森"),
            senses = listOf(
                LarousseSense(
                    1, "(nature)", "Écologie",
                    "**Grande forêt** dense et ombragée (*mori*), souvent associée aux sanctuaires shinto (*chinju no mori*).",
                    synonyms = listOf("森林 (shinrin, forêt)")
                )
            ),
            examples = listOf(
                ContextualExample("深い森の中で小鳥が歌っています。", "ふかいもりのなかでことりがうたっています。", "Fukai mori no naka de kotori ga utatte imasu.", "Au cœur de la **forêt profonde**, les petits oiseaux chantent."),
                ContextualExample("日本の森林を大切に守りましょう。", "にほんのしんりんをたいせつにまもりましょう。", "Nihon no shinrin o taisetsu ni mamorimashou.", "Protégeons précieusement les **forêts** du Japon.")
            ),
            etymologyNote = "L'architecture japonaise traditionnelle valorise le lien spirituel entre les sanctuaires et la forêt ancienne qui les entoure.",
            illustrationType = "forest"
        ),
        makeEntry(
            id = 21,
            kanji = "明るい",
            kana = "あかるい",
            romaji = "akarui",
            frenchHeadword = "lumineux ; clair ; joyeux",
            partOfSpeech = "adj.-i",
            jlptLevel = "N5",
            category = "Sentiments",
            radicals = listOf("日", "月"),
            kanjiChars = listOf("明"),
            senses = listOf(
                LarousseSense(
                    1, "(physique)", "Lumière",
                    "**Bien éclairé**, lumineux, éclatant.",
                    antonyms = listOf("暗い (kurai, sombre)")
                ),
                LarousseSense(
                    2, "(fig.)", "Caractère",
                    "**Enjoué, optimiste, jovial** en parlant d'une personne ou d'une atmosphère."
                )
            ),
            examples = listOf(
                ContextualExample("この部屋は南向きでとても明るいです。", "このへやはみなみむきでとてもあかるいです。", "Kono heya wa minamimuki de totemo akarui desu.", "Cette pièce exposée au sud est très **lumineuse**."),
                ContextualExample("彼女はいつも明るい笑顔を見せます。", "かのじょはいつもあかるいえがおをみせます。", "Kanojo wa itsumo akarui egao o misemasu.", "Elle affiche toujours un sourire **radieux**.")
            ),
            etymologyNote = "Le kanji 明 réunit le Soleil (日) et la Lune (月) : la lumière ininterrompue.",
            illustrationType = "sun"
        ),
        makeEntry(
            id = 22,
            kanji = "休む",
            kana = "やすむ",
            romaji = "yasumu",
            frenchHeadword = "se reposer ; faire une pause ; s'absenter",
            partOfSpeech = "v. godan (int./tr.)",
            jlptLevel = "N5",
            category = "Verbes",
            radicals = listOf("人", "木"),
            kanjiChars = listOf("休"),
            senses = listOf(
                LarousseSense(
                    1, "(courant)", "Repos",
                    "**Prendre du repos**, cesser un effort, dormir.",
                    synonyms = listOf("休憩する (kyuukei suru)"),
                    antonyms = listOf("働く (hataraku, travailler)")
                ),
                LarousseSense(
                    2, "(scolaire / prof.)", "Absence",
                    "**Manquer** un cours ou une journée de travail (*gakkou o yasumu*, {{s'absenter de l'école}})."
                )
            ),
            examples = listOf(
                ContextualExample("少し疲れたので、ベンチで休みましょう。", "すこしつかれたので、ベンチでやすみましょう。", "Sukoshi tsukareta node, benchi de yasumimashou.", "Je suis un peu fatigué, **reposons-nous** sur un banc."),
                ContextualExample("今日はゆっくり休んでください。", "きょうはゆっくりやすんでください。", "Kyou wa yukkuri yasunde kudasai.", "**Reposez-vous** bien aujourd'hui.")
            ),
            etymologyNote = "Forme polie du soir : **O-yasumi nasai** (お休みなさい, « bonne nuit / reposez-vous bien »).",
            illustrationType = "person"
        ),
        makeEntry(
            id = 23,
            kanji = "好き",
            kana = "すき",
            romaji = "suki",
            frenchHeadword = "aimer bien ; apprécier ; favori",
            partOfSpeech = "adj.-na",
            jlptLevel = "N5",
            category = "Sentiments",
            radicals = listOf("女", "子"),
            kanjiChars = listOf("好"),
            senses = listOf(
                LarousseSense(
                    1, "(courant)", "Goûts",
                    "En japonais, *aimer* une chose ou une activité se construit avec cet **adjectif-na** et la particule **が (ga)**.",
                    synonyms = listOf("大好き (daisuki, adorer)"),
                    antonyms = listOf("嫌い (kirai, détester)")
                )
            ),
            examples = listOf(
                ContextualExample("私は日本の料理が大好きです。", "わたしはにほんのりょうりがだいすきです。", "Watashi wa Nihon no ryouri ga daisuki desu.", "**J'adore** la cuisine japonaise."),
                ContextualExample("どんな音楽が好きですか。", "どんなおんがくがすきですか。", "Donna ongaku ga suki desu ka.", "Quel genre de musique **aimez-vous** ?")
            ),
            etymologyNote = "Attention grammaticale : on ne dit pas *suki o suru*, mais bien *[Objet] ga suki desu*.",
            illustrationType = "heart"
        ),
        makeEntry(
            id = 24,
            kanji = "海",
            kana = "うみ / かい",
            romaji = "umi / kai",
            frenchHeadword = "mer ; océan ; plage",
            partOfSpeech = "n.f. / n.m.",
            jlptLevel = "N5",
            category = "Nature",
            radicals = listOf("水"),
            kanjiChars = listOf("海"),
            senses = listOf(
                LarousseSense(
                    1, "(géographie)", "Nature",
                    "**Vaste étendue d'eau salée** (*umi*), mer ou océan. Par extension, le **bord de mer**.",
                    synonyms = listOf("海洋 (kaiyou, océan)"),
                    antonyms = listOf("山 (yama, montagne)")
                )
            ),
            examples = listOf(
                ContextualExample("夏休みに青い海で泳ぎました。", "なつやすみにあおいうみでおよぎました。", "Natsuyasumi ni aoi umi de oyogimashita.", "Pendant les vacances d'été, j'ai nagé dans la **mer** bleue."),
                ContextualExample("窓から穏やかな海が見えます。", "まどからおだやかなうみがみえます。", "Mado kara odayaka na umi ga miemasu.", "On aperçoit la **mer** calme depuis la fenêtre.")
            ),
            etymologyNote = "L'expression *kaigai* (海外, « au-delà des mers ») signifie l'étranger.",
            illustrationType = "water"
        ),
        makeEntry(
            id = 25,
            kanji = "空",
            kana = "そら / くう",
            romaji = "sora / kuu",
            frenchHeadword = "ciel ; atmosphère ; vide",
            partOfSpeech = "n.m.",
            jlptLevel = "N5",
            category = "Nature",
            radicals = listOf("一"),
            kanjiChars = listOf("空"),
            senses = listOf(
                LarousseSense(
                    1, "(nature)", "Ciel",
                    "**Voûte céleste**, espace au-dessus de la terre (*sora*). Ex. : **aozora** (青空, {{ciel bleu}})."
                ),
                LarousseSense(
                    2, "(autre lecture)", "Espace",
                    "Lu *kara* ou *aku*, signifie **vide** (ex. : *karate* 空手, litt. « main vide »)."
                )
            ),
            examples = listOf(
                ContextualExample("今日は雲一つない青い空です。", "きょうはくもひとつないあおいそらです。", "Kyou wa kumo hitotsu nai aoi sora desu.", "Aujourd'hui, c'est un **ciel bleu** sans un seul nuage."),
                ContextualExample("飛行機が空高く飛んでいます。", "ひこうきがそらたかくとんでいます。", "Hikouki ga sora takaku tonde imasu.", "L'avion vole haut dans le **ciel**.")
            ),
            etymologyNote = "On retrouve 空 dans **kuukou** (空港, aéroport — litt. « port du ciel »).",
            illustrationType = "cloud"
        ),
        makeEntry(
            id = 26,
            kanji = "食べる",
            kana = "たべる",
            romaji = "taberu",
            frenchHeadword = "manger ; se nourrir ; prendre un repas",
            partOfSpeech = "v. ichidan (tr.)",
            jlptLevel = "N5",
            category = "Gastronomie",
            radicals = listOf("食"),
            kanjiChars = listOf("食"),
            senses = listOf(
                LarousseSense(
                    1, "(courant)", "Alimentation",
                    "**Manger, ingérer** un aliment solide (*taberu*). Forme polie : **tabemasu** ; forme polie honorifique : **meshiagaru**.",
                    synonyms = listOf("召し上がる (meshiagaru, hon.)", "いただく (itadaku, modeste)"),
                    antonyms = listOf("飲む (nomu, boire)")
                )
            ),
            examples = listOf(
                ContextualExample("朝ご飯にパンと果物を食べます。", "あさごはんにぱんとくだものをたべます。", "Asagohan ni pan to kudamono o tabemasu.", "Au petit-déjeuner, je **mange** du pain et des fruits."),
                ContextualExample("美味しいお寿司を食べたいです。", "おいしいおすしをたべたいです。", "Oishii o-sushi o tabetai desu.", "J'ai envie de **manger** de délicieux sushis.")
            ),
            etymologyNote = "Avant de manger, les Japonais disent **Itadakimasu** (« je reçois humblement »), en signe de gratitude envers la nature et ceux qui ont préparé le repas.",
            illustrationType = "food"
        ),
        makeEntry(
            id = 27,
            kanji = "門",
            kana = "もん / かど",
            romaji = "mon / kado",
            frenchHeadword = "porte ; portail ; entrée d'un temple",
            partOfSpeech = "n.f. / n.m.",
            jlptLevel = "N4",
            category = "Culture",
            radicals = listOf("門"),
            kanjiChars = listOf("門"),
            senses = listOf(
                LarousseSense(
                    1, "(architecture)", "Patrimoine",
                    "**Grand portail** d'entrée d'un temple bouddhiste, d'un château ou d'une demeure traditionnelle (*mon*).",
                    synonyms = listOf("入口 (iriguchi)")
                ),
                LarousseSense(
                    2, "(fig.)", "Spécialité",
                    "Dans **senmon** (専門), désigne une **spécialité** ou un domaine d'expertise."
                )
            ),
            examples = listOf(
                ContextualExample("お寺の大きな赤い門をくぐりました。", "おてらのおおきなあかいもんをくぐりました。", "O-tera no ookina akai mon o kugurimashita.", "Nous avons franchi le grand **portail** rouge du temple."),
                ContextualExample("私の専門は日本文学です。", "わたしのせんもんはにほんぶんがくです。", "Watashi no senmon wa Nihon bungaku desu.", "Ma **spécialité** est la littérature japonaise.")
            ),
            etymologyNote = "Le radical 門 encadre symboliquement de nombreux kanji liés à l'ouverture ou à l'écoute : 開 (ouvrir), 閉 (fermer), 聞 (écouter), 間 (intervalle).",
            illustrationType = "gate"
        ),
        makeEntry(
            id = 28,
            kanji = "車",
            kana = "くるま / しゃ",
            romaji = "kuruma / sha",
            frenchHeadword = "voiture ; automobile ; roue",
            partOfSpeech = "n.f.",
            jlptLevel = "N5",
            category = "Voyage",
            radicals = listOf("車"),
            kanjiChars = listOf("車"),
            senses = listOf(
                LarousseSense(
                    1, "(transport)", "Mobilité",
                    "**Voiture, automobile** (*kuruma* ou *jidousha* 自動車).",
                    synonyms = listOf("自動車 (jidousha)")
                ),
                LarousseSense(
                    2, "(suffixe)", "Véhicules",
                    "Se lit **-sha** dans **densha** (電車, {{train}}), **jitensha** (自転車, {{vélo}})."
                )
            ),
            examples = listOf(
                ContextualExample("駅まで車で行きましょう。", "えきまでくるまでいきましょう。", "Eki made kuruma de ikimashou.", "Allons jusqu'à la gare en **voiture**."),
                ContextualExample("東京では電車がとても便利です。", "とうきょうではでんしゃがとてもべんりです。", "Toukyou de wa densha ga totemo benri desu.", "À Tokyo, le **train** est très pratique.")
            ),
            etymologyNote = "Le dessin d'un char vu d'en haut sert aujourd'hui à nommer aussi bien la bicyclette que le train à grande vitesse.",
            illustrationType = "wheel"
        )
    )
}
