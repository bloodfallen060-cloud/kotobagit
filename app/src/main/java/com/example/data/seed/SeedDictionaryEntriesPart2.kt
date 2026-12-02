package com.example.data.seed

import com.example.data.local.DictionaryEntryEntity
import com.example.data.model.ContextualExample
import com.example.data.model.LarousseSense

object SeedDictionaryEntriesPart2 {
    fun getEntries(): List<DictionaryEntryEntity> = listOf(
        makeEntry(
            id = 29,
            kanji = "言葉",
            kana = "ことば",
            romaji = "kotoba",
            frenchHeadword = "mot ; parole ; langue ; expression",
            partOfSpeech = "n.m. / n.f.",
            jlptLevel = "N5",
            category = "Culture",
            radicals = listOf("言", "艹", "木"),
            kanjiChars = listOf("言"),
            senses = listOf(
                LarousseSense(
                    1, "(linguistique)", "Langage",
                    "**Mot, terme, vocable** ; par extension, **langue ou langage** (*kotoba*).",
                    synonyms = listOf("単語 (tango, mot isolé)", "言語 (gengo, langage)")
                ),
                LarousseSense(
                    2, "(litt.)", "Poésie",
                    "Littéralement « **feuille de parole** » (言 + 葉), métaphore poétique des paroles qui fleurissent comme le feuillage."
                )
            ),
            examples = listOf(
                ContextualExample("日本語の新しい言葉を覚えました。", "にほんごのあたらしいことばをおぼえました。", "Nihongo no atarashii kotoba o oboemashita.", "J'ai mémorisé de nouveaux **mots** japonais."),
                ContextualExample("優しい言葉をかけてくれてありがとう。", "やさしいことばをかけてくれてありがとう。", "Yasashii kotoba o kakete kurete arigatou.", "Merci pour ces **paroles** bienveillantes.")
            ),
            etymologyNote = "C'est ce même mot **Kotoba** qui donne son nom à votre dictionnaire ! La tradition poétique *waka* parlait de *koto no ha* (« feuilles des mots »).",
            illustrationType = "speech"
        ),
        makeEntry(
            id = 30,
            kanji = "お金",
            kana = "おかね",
            romaji = "okane",
            frenchHeadword = "argent ; monnaie ; métal précieux",
            partOfSpeech = "n.m.",
            jlptLevel = "N5",
            category = "Quotidien",
            radicals = listOf("金"),
            kanjiChars = listOf("金"),
            senses = listOf(
                LarousseSense(
                    1, "(courant)", "Économie",
                    "**Argent, monnaie** (*okane* avec le préfixe poli *o-*).",
                    synonyms = listOf("通貨 (tsuuka, devise)", "現金 (genkin, espèces)")
                ),
                LarousseSense(
                    2, "(minéral)", "Chimie",
                    "Lu **kin**, désigne l'**or** et **vendredi** (*kin'youbi*, 金曜日)."
                )
            ),
            examples = listOf(
                ContextualExample("旅行のためにお金を貯めています。", "りょこうのためにおかねをためています。", "Ryokou no tame ni okane o tamete imasu.", "J'économise de l'**argent** pour voyager."),
                ContextualExample("金メダルを取りました。", "きんめだるをとりました。", "Kin medaru o torimashita.", "Il a remporté la médaille d'**or**.")
            ),
            etymologyNote = "Au Japon, beaucoup de petits commerces et sanctuaires privilégient encore les paiements en espèces (*genkin*).",
            illustrationType = "gold"
        ),
        makeEntry(
            id = 31,
            kanji = "魚",
            kana = "さかな / ぎょ",
            romaji = "sakana / gyo",
            frenchHeadword = "poisson",
            partOfSpeech = "n.m.",
            jlptLevel = "N5",
            category = "Gastronomie",
            radicals = listOf("魚"),
            kanjiChars = listOf("魚"),
            senses = listOf(
                LarousseSense(
                    1, "(zoologie & cuisine)", "Alimentation",
                    "**Poisson** vivant ou cuisiné (*sakana*). Base essentielle de la gastronomie japonaise (*washoku*).",
                    synonyms = listOf("鮮魚 (sengyo, poisson frais)")
                )
            ),
            examples = listOf(
                ContextualExample("市場で新鮮な魚を買いました。", "いちばでしんせんなさかなをかいました。", "Ichiba de shinsen na sakana o kaimashita.", "J'ai acheté du **poisson** frais au marché."),
                ContextualExample("川の中に小さな魚が泳いでいる。", "かわのなかにちいさなさかながおよいでいる。", "Kawa no naka ni chiisana sakana ga oyoide iru.", "De petits **poissons** nagent dans la rivière.")
            ),
            etymologyNote = "Le mot *sakana* vient originellement de *sakana* (mets d'accompagnement du saké), avant de désigner le poisson lui-même.",
            illustrationType = "fish"
        ),
        makeEntry(
            id = 32,
            kanji = "竹",
            kana = "たけ / ちく",
            romaji = "take / chiku",
            frenchHeadword = "bambou",
            partOfSpeech = "n.m.",
            jlptLevel = "N4",
            category = "Nature",
            radicals = listOf("竹"),
            kanjiChars = listOf("竹"),
            senses = listOf(
                LarousseSense(
                    1, "(botanique)", "Nature",
                    "**Bambou** (*take*), symbole de résilience, de droiture et de souplesse face aux tempêtes.",
                    synonyms = listOf("バンブー (banbuu)")
                )
            ),
            examples = listOf(
                ContextualExample("京都の嵐山には美しい竹林があります。", "きょうとのあらしやまにはうつくしいちくりんがあります。", "Kyouto no Arashiyama ni wa utsukushii chikurin ga arimasu.", "À Arashiyama, à Kyoto, se trouve une magnifique forêt de **bambous**."),
                ContextualExample("竹で作った籠はとても丈夫です。", "たけでつくったかごはとてもじょうぶです。", "Take de tsukutta kago wa totemo joubu desu.", "Les paniers tressés en **bambou** sont très solides.")
            ),
            etymologyNote = "Le bambou fait partie des « Trois amis de l'hiver » (*Shouchikubai* : pin, bambou, prunier), motifs porte-bonheur du Nouvel An.",
            illustrationType = "bamboo"
        ),
        makeEntry(
            id = 33,
            kanji = "石",
            kana = "いし / せき",
            romaji = "ishi / seki",
            frenchHeadword = "pierre ; roche ; caillou",
            partOfSpeech = "n.f.",
            jlptLevel = "N4",
            category = "Nature",
            radicals = listOf("石"),
            kanjiChars = listOf("石"),
            senses = listOf(
                LarousseSense(
                    1, "(minéral)", "Nature",
                    "**Pierre, roche, galet** (*ishi*). Élément fondamental des jardins zen secs (*karesansui*).",
                    synonyms = listOf("岩 (iwa, rocher)")
                )
            ),
            examples = listOf(
                ContextualExample("庭に丸い石が並べられています。", "にわにまるいいしがならべられています。", "Niwa ni marui ishi ga naraberarete imasu.", "Des **pierres** rondes sont disposées dans le jardin."),
                ContextualExample("宝石のように光る石を見つけた。", "ほうせきのようにひかるいしをみつけた。", "Houseki no you ni hikaru ishi o mitsuketa.", "J'ai trouvé une **pierre** brillante comme un joyau.")
            ),
            etymologyNote = "Dans le jeu de go, les pions noirs et blancs s'appellent également *ishi* (pierres).",
            illustrationType = "mountain"
        ),
        makeEntry(
            id = 34,
            kanji = "手",
            kana = "て / しゅ",
            romaji = "te / shu",
            frenchHeadword = "main ; bras ; savoir-faire",
            partOfSpeech = "n.f.",
            jlptLevel = "N5",
            category = "Quotidien",
            radicals = listOf("手"),
            kanjiChars = listOf("手"),
            senses = listOf(
                LarousseSense(
                    1, "(anatomie)", "Corps",
                    "**Main** (*te*). Ex. : **te o arau**, {{se laver les mains}}."
                ),
                LarousseSense(
                    2, "(fig.)", "Compétence",
                    "**Habileté, méthode, coup de main** : **jouzu** (上手, {{doué}}), **heta** (下手, {{maladroit}})."
                )
            ),
            examples = listOf(
                ContextualExample("食事の前に手を洗いましょう。", "しょくじのまえにてをあらいましょう。", "Shokuji no mae ni te o araimashou.", "Lavons-nous les **mains** avant le repas."),
                ContextualExample("彼女は日本語がとても上手です。", "かのじょはにほんごがとてもじょうずです。", "Kanojo wa Nihongo ga totemo jouzu desu.", "Elle est très **douée** en japonais.")
            ),
            etymologyNote = "À gauche d'un kanji, 手 devient 扌 (*tehen*) et signale une action manuelle : 持つ (tenir), 打つ (frapper), 押す (pousser).",
            illustrationType = "person"
        ),
        makeEntry(
            id = 35,
            kanji = "愛",
            kana = "あい",
            romaji = "ai",
            frenchHeadword = "amour ; affection ; attachement",
            partOfSpeech = "n.m.",
            jlptLevel = "N3",
            category = "Sentiments",
            radicals = listOf("心"),
            kanjiChars = listOf("愛"),
            senses = listOf(
                LarousseSense(
                    1, "(sentiment)", "Affectivité",
                    "**Amour** profond, tendresse, dévouement envers un être ou une passion (*ai*).",
                    synonyms = listOf("愛情 (aijou)", "恋 (koi, amour passion)")
                )
            ),
            examples = listOf(
                ContextualExample("家族への愛はとても大切です。", "かぞくへのあいはとてもたいせつです。", "Kazoku e no ai wa totemo taisetsu desu.", "L'**amour** pour sa famille est très précieux."),
                ContextualExample("愛読している小説を持ち歩いています。", "あいどくしているしょうせつをもちあるいています。", "Aidoku shite iru shousetsu o mochiaruite imasu.", "J'emporte toujours le roman que **j'adore** lire.")
            ),
            etymologyNote = "Au centre exact du kanji 愛 trône le caractère 心 (cœur), entouré d'un mouvement protecteur.",
            illustrationType = "heart"
        ),
        makeEntry(
            id = 36,
            kanji = "道",
            kana = "みち / どう",
            romaji = "michi / dou",
            frenchHeadword = "chemin ; route ; voie spirituelle",
            partOfSpeech = "n.m. / n.f.",
            jlptLevel = "N4",
            category = "Culture",
            radicals = listOf("辶"),
            kanjiChars = listOf("道"),
            senses = listOf(
                LarousseSense(
                    1, "(courant)", "Espace",
                    "**Route, rue, sentier** (*michi*). Ex. : **michi ni mayou**, {{se perdre en chemin}}.",
                    synonyms = listOf("道路 (douro, chaussée)")
                ),
                LarousseSense(
                    2, "(culture)", "Arts",
                    "Suffixe **-dou** désignant une **voie d'accomplissement** : **shodou** (書道, {{calligraphie}}), **sadou** (茶道, {{cérémonie du thé}}), **juudou** (柔道)."
                )
            ),
            examples = listOf(
                ContextualExample("まっすぐこの道を行くと駅があります。", "まっすぐこのみちをいくとえきがあります。", "Massugu kono michi o iku to eki ga arimasu.", "Si vous suivez ce **chemin** tout droit, vous trouverez la gare."),
                ContextualExample("日本の書道を習い始めました。", "にほんのしょどうをならいはじめました。", "Nihon no shodou o narai hajimemashita.", "J'ai commencé à apprendre la **calligraphie** japonaise.")
            ),
            etymologyNote = "Dans les arts traditionnels japonais, le *-dou* (道) transforme une simple technique (*jutsu*) en chemin de maîtrise intérieure.",
            illustrationType = "path"
        ),
        makeEntry(
            id = 37,
            kanji = "桜",
            kana = "さくら",
            romaji = "sakura",
            frenchHeadword = "cerisier du Japon ; fleur de cerisier",
            partOfSpeech = "n.m. / n.f.",
            jlptLevel = "N4",
            category = "Nature",
            radicals = listOf("木", "女"),
            kanjiChars = listOf("木", "女"),
            senses = listOf(
                LarousseSense(
                    1, "(botanique)", "Printemps",
                    "**Cerisier ornemental** emblématique du Japon et ses fleurs rosées éphémères (*sakura*).",
                    synonyms = listOf("夜桜 (yozakura, cerisiers de nuit)")
                )
            ),
            examples = listOf(
                ContextualExample("四月になると桜が満開になります。", "しがつになるとさくらがまんかいになります。", "Shigatsu ni naru to sakura ga mankai ni narimasu.", "En avril, les **cerisiers** sont en pleine floraison."),
                ContextualExample("桜の木の下でお弁当を食べました。", "さくらのきのしたでおべんとうをたべました。", "Sakura no ki no shita de obentou o tabemashita.", "Nous avons pique-niqué sous un **cerisier en fleur**.")
            ),
            etymologyNote = "Symbole du *mono no aware* (la beauté poignante des choses éphémères), la floraison des sakura dure environ une semaine au printemps.",
            illustrationType = "flower"
        ),
        makeEntry(
            id = 38,
            kanji = "日本",
            kana = "にほん / にっぽん",
            romaji = "Nihon / Nippon",
            frenchHeadword = "Japon",
            partOfSpeech = "n. propre m.",
            jlptLevel = "N5",
            category = "Voyage",
            radicals = listOf("日", "木"),
            kanjiChars = listOf("日", "本"),
            senses = listOf(
                LarousseSense(
                    1, "(géographie)", "Pays",
                    "**Archipel et État d'Asie de l'Est** (*Nihon* dans la conversation courante, *Nippon* plus solennel ou sportif)."
                )
            ),
            examples = listOf(
                ContextualExample("来年、日本へ留学する予定です。", "らいねん、にほんへりゅうがくするよていです。", "Rainen, Nihon e ryuugaku suru yotei desu.", "L'année prochaine, je prévois d'étudier au **Japon**."),
                ContextualExample("日本の伝統文化に興味があります。", "にほんのでんとうぶんかにきょうみがあります。", "Nihon no dentou bunka ni kyoumi ga arimasu.", "Je m'intéresse à la culture traditionnelle du **Japon**.")
            ),
            etymologyNote = "Composé de 日 (soleil) et 本 (origine/racine) : « Là d'où naît le soleil ».",
            illustrationType = "sun"
        ),
        makeEntry(
            id = 39,
            kanji = "図書館",
            kana = "としょかん",
            romaji = "toshokan",
            frenchHeadword = "bibliothèque",
            partOfSpeech = "n.f.",
            jlptLevel = "N5",
            category = "Culture",
            radicals = listOf("口", "食"),
            kanjiChars = listOf("本"),
            senses = listOf(
                LarousseSense(
                    1, "(institution)", "Éducation",
                    "**Bibliothèque** municipale, universitaire ou scolaire où l'on consulte et emprunte des ouvrages (*toshokan*).",
                    synonyms = listOf("書店 (shoten, librairie)")
                )
            ),
            examples = listOf(
                ContextualExample("静かな図書館で試験の勉強をします。", "しずかなとしょかんでしけんのべんきょうをします。", "Shizuka na toshokan de shiken no benkyou o shimasu.", "J'étudie pour l'examen dans la **bibliothèque** silencieuse."),
                ContextualExample("この図書館は日曜日に閉まっています。", "このとしょかんはにちようびにしまっています。", "Kono toshokan wa nichiyoubi ni shimatte imasu.", "Cette **bibliothèque** est fermée le dimanche.")
            ),
            etymologyNote = "Décomposition : 図 (carte/schéma) + 書 (écrit/livre) + 館 (édifice public).",
            illustrationType = "book"
        ),
        makeEntry(
            id = 40,
            kanji = "時間",
            kana = "じかん",
            romaji = "jikan",
            frenchHeadword = "temps ; heure ; durée",
            partOfSpeech = "n.m. / n.f.",
            jlptLevel = "N5",
            category = "Temps",
            radicals = listOf("日", "門"),
            kanjiChars = listOf("日", "門"),
            senses = listOf(
                LarousseSense(
                    1, "(courant)", "Durée",
                    "**Temps disponible, durée** (*jikan ga nai*, {{je n'ai pas le temps}}).",
                    synonyms = listOf("時刻 (jikoku, heure précise)")
                ),
                LarousseSense(
                    2, "(compteur)", "Mesure",
                    "Sert à compter les **heures de durée** : *ichi-jikan* (1 heure), *ni-jikan* (2 heures)."
                )
            ),
            examples = listOf(
                ContextualExample("東京から京都まで新幹線で二時間かかります。", "とうきょうからきょうとまでしんかんせんでにじかんかかります。", "Toukyou kara Kyouto made Shinkansen de ni-jikan kakarimasu.", "Il faut deux **heures** en Shinkansen de Tokyo à Kyoto."),
                ContextualExample("自由な時間がもっと欲しいです。", "じゆうなじかんがもっとほしいです。", "Jiyuu na jikan ga motto hoshii desu.", "J'aimerais avoir plus de **temps** libre.")
            ),
            etymologyNote = "Notez la présence du soleil (日) dans 時 (heure/moment) et du soleil dans l'embrasure d'un portail (門+日=間, intervalle).",
            illustrationType = "gate"
        ),
        makeEntry(
            id = 41,
            kanji = "天気",
            kana = "てんき",
            romaji = "tenki",
            frenchHeadword = "temps (météo) ; climat du jour",
            partOfSpeech = "n.m.",
            jlptLevel = "N5",
            category = "Nature",
            radicals = listOf("一"),
            kanjiChars = listOf("空"),
            senses = listOf(
                LarousseSense(
                    1, "(météo)", "Atmosphère",
                    "**État du ciel et de l'atmosphère** (*tenki*). Ex. : **ii tenki**, {{beau temps}}.",
                    synonyms = listOf("気候 (kikou, climat)")
                )
            ),
            examples = listOf(
                ContextualExample("明日の天気予報を見ましたか。", "あしたのてんきよほうをみましたか。", "Ashita no tenki yohou o mimashita ka.", "As-tu regardé les prévisions **météo** de demain ?"),
                ContextualExample("今日はとてもいい天気ですね。", "きょうはとてもいいてんきですね。", "Kyou wa totemo ii tenki desu ne.", "Il fait vraiment un **temps magnifique** aujourd'hui.")
            ),
            etymologyNote = "Littéralement « souffle/énergie (気) du ciel (天) ».",
            illustrationType = "cloud"
        ),
        makeEntry(
            id = 42,
            kanji = "先生",
            kana = "せんせい",
            romaji = "sensei",
            frenchHeadword = "professeur ; maître ; docteur",
            partOfSpeech = "n.m. / n.f.",
            jlptLevel = "N5",
            category = "Culture",
            radicals = listOf("土", "人"),
            kanjiChars = listOf("人"),
            senses = listOf(
                LarousseSense(
                    1, "(titre)", "Respect",
                    "**Enseignant(e), professeur**, mais aussi **médecin, avocat ou maître d'art** (*sensei*). Ne s'utilise jamais pour parler de soi-même.",
                    synonyms = listOf("教師 (kyoushi, enseignant)")
                )
            ),
            examples = listOf(
                ContextualExample("佐藤先生はフランス語も話せます。", "さとうせんせいはふらんすごもはなせます。", "Satou sensei wa Furansugo mo hanasemasu.", "Le **professeur** Sato parle aussi français."),
                ContextualExample("分からない時は先生に質問してください。", "わからないときはせんせいにしつもんしてください。", "Wakaranai toki wa sensei ni shitsumon shite kudasai.", "Quand vous ne comprenez pas, posez la question au **professeur**.")
            ),
            etymologyNote = "Littéralement « celui qui est né avant (先 + 生) », donc celui qui possède l'expérience et transmet le savoir.",
            illustrationType = "person"
        ),
        makeEntry(
            id = 43,
            kanji = "飲む",
            kana = "のむ",
            romaji = "nomu",
            frenchHeadword = "boire ; avaler",
            partOfSpeech = "v. godan (tr.)",
            jlptLevel = "N5",
            category = "Gastronomie",
            radicals = listOf("食"),
            kanjiChars = listOf("食"),
            senses = listOf(
                LarousseSense(
                    1, "(courant)", "Boisson",
                    "**Boire** un liquide (eau, thé, café) ou **avaler** un comprimé (*kusuri o nomu*).",
                    antonyms = listOf("食べる (taberu, manger)")
                )
            ),
            examples = listOf(
                ContextualExample("毎朝熱い緑茶を飲みます。", "まいあさあついりょくちゃをのみます。", "Maiasa atsui ryokucha o nomimasu.", "Chaque matin, je **bois** du thé vert chaud."),
                ContextualExample("この薬を食後に飲んでください。", "このくすりをしょくごにのんでください。", "Kono kusuri o shokugo ni nonde kudasai.", "Veuillez **prendre** ce médicament après le repas.")
            ),
            etymologyNote = "Le kanji 飲 associe la clé de la nourriture/boisson (飠) à 欠 (bouche grande ouverte).",
            illustrationType = "food"
        ),
        makeEntry(
            id = 44,
            kanji = "読む",
            kana = "よむ",
            romaji = "yomu",
            frenchHeadword = "lire ; réciter ; déchiffrer",
            partOfSpeech = "v. godan (tr.)",
            jlptLevel = "N5",
            category = "Verbes",
            radicals = listOf("言"),
            kanjiChars = listOf("言"),
            senses = listOf(
                LarousseSense(
                    1, "(courant)", "Lecture",
                    "**Lire** un texte, un livre, un journal ou des kanji (*yomu*).",
                    synonyms = listOf("読書する (dokusho suru)")
                )
            ),
            examples = listOf(
                ContextualExample("電車の中で小説を読むのが好きです。", "でんしゃのなかでしょうせつをよむのがすきです。", "Densha no naka de shousetsu o yomu no ga suki desu.", "J'aime **lire** des romans dans le train."),
                ContextualExample("この漢字をどう読みますか。", "このかんじをどうよみますか。", "Kono kanji o dou yomimasu ka.", "Comment **lit-on** ce kanji ?")
            ),
            etymologyNote = "Contient la clé de la parole 言, rappelant que dans l'Antiquité la lecture se faisait principalement à voix haute.",
            illustrationType = "book"
        ),
        makeEntry(
            id = 45,
            kanji = "書く",
            kana = "かく",
            romaji = "kaku",
            frenchHeadword = "écrire ; tracer ; dessiner",
            partOfSpeech = "v. godan (tr.)",
            jlptLevel = "N5",
            category = "Verbes",
            radicals = listOf("日"),
            kanjiChars = listOf("日"),
            senses = listOf(
                LarousseSense(
                    1, "(courant)", "Écriture",
                    "**Écrire** des caractères, une lettre ou un article (*kaku*). Forme en -te : **kaite**.",
                    synonyms = listOf("記入する (kinyuu suru, remplir)")
                )
            ),
            examples = listOf(
                ContextualExample("ノートに漢字を十回書きました。", "のーとにかんじをじゅっかいかきました。", "Nooto ni kanji o jukkai kakimashita.", "J'ai **écrit** le kanji dix fois dans mon cahier."),
                ContextualExample("ここに名前を書いてください。", "ここになまえをかいてください。", "Koko ni namae o kaite kudasai.", "Veuillez **écrire** votre nom ici.")
            ),
            etymologyNote = "Le haut du kanji 書 représente une main tenant un pinceau droit au-dessus d'une feuille.",
            illustrationType = "speech"
        ),
        makeEntry(
            id = 46,
            kanji = "聞く",
            kana = "きく",
            romaji = "kiku",
            frenchHeadword = "écouter ; entendre ; demander",
            partOfSpeech = "v. godan (tr.)",
            jlptLevel = "N5",
            category = "Verbes",
            radicals = listOf("門"),
            kanjiChars = listOf("門"),
            senses = listOf(
                LarousseSense(
                    1, "(audition)", "Perception",
                    "**Écouter** attentivement de la musique ou quelqu'un parler (*kiku*)."
                ),
                LarousseSense(
                    2, "(question)", "Communication",
                    "**Demander, interroger** quelqu'un sur un renseignement (*kiku*)."
                )
            ),
            examples = listOf(
                ContextualExample("日本の音楽をよく聞きます。", "にほんのおんがくをよくききます。", "Nihon no ongaku o yoku kikimasu.", "J'**écoute** souvent de la musique japonaise."),
                ContextualExample("駅員さんに道を聞きました。", "えきいんさんにみちをききました。", "Ekiin-san ni michi o kikimashita.", "J'ai **demandé** mon chemin à l'employé de la gare.")
            ),
            etymologyNote = "Une oreille (耳) placée entre les deux battants d'un portail (門) : tendre l'oreille à la porte.",
            illustrationType = "gate"
        ),
        makeEntry(
            id = 47,
            kanji = "見る",
            kana = "みる",
            romaji = "miru",
            frenchHeadword = "voir ; regarder ; observer",
            partOfSpeech = "v. ichidan (tr.)",
            jlptLevel = "N5",
            category = "Verbes",
            radicals = listOf("目", "人"),
            kanjiChars = listOf("目"),
            senses = listOf(
                LarousseSense(
                    1, "(courant)", "Vision",
                    "**Regarder, contempler, visionner** un film ou un paysage (*miru*)."
                ),
                LarousseSense(
                    2, "(auxiliaire)", "Essai",
                    "Placé après une forme en -te (**tabete miru**), signifie **« essayer de... »**."
                )
            ),
            examples = listOf(
                ContextualExample("今夜、友達と映画を見ます。", "こんや、ともだちとえいがをみます。", "Kon'ya, tomodachi to eiga o mimasu.", "Ce soir, je **regarde** un film avec des amis."),
                ContextualExample("日本の着物を着てみたいです。", "にほんのきものをきてみたいです。", "Nihon no kimono o kite mitai desu.", "J'aimerais **essayer** de porter un kimono japonais.")
            ),
            etymologyNote = "Un grand œil (目) perché sur deux jambes : l'attention visuelle portée au monde.",
            illustrationType = "eye"
        ),
        makeEntry(
            id = 48,
            kanji = "行く",
            kana = "いく / ゆく",
            romaji = "iku / yuku",
            frenchHeadword = "aller ; se rendre ; partir",
            partOfSpeech = "v. godan (int.)",
            jlptLevel = "N5",
            category = "Voyage",
            radicals = listOf("人"),
            kanjiChars = listOf("人"),
            senses = listOf(
                LarousseSense(
                    1, "(mouvement)", "Déplacement",
                    "**Aller** d'un point vers un autre, s'éloigner du locuteur (*iku*). Forme passée irrégulière en -ta : **itta** (行った).",
                    antonyms = listOf("来る (kuru, venir)", "帰る (kaeru, rentrer)")
                )
            ),
            examples = listOf(
                ContextualExample("来週、新幹線で大阪へ行きます。", "らいしゅう、しんかんせんでおおさかへいきます。", "Raishuu, Shinkansen de Oosaka e ikimasu.", "La semaine prochaine, je **vais** à Osaka en Shinkansen."),
                ContextualExample("一緒に行きませんか。", "いっしょにいきませんか。", "Issho ni ikimasen ka.", "Voulez-vous y **aller** ensemble ?")
            ),
            etymologyNote = "Attention à la forme en -te exceptionnelle : bien que terminé en -ku, on dit **itte** (行って) et non *iite*.",
            illustrationType = "path"
        ),
        makeEntry(
            id = 49,
            kanji = "木漏れ日",
            kana = "こもれび",
            romaji = "komorebi",
            frenchHeadword = "lumière du soleil filtrant à travers les feuilles",
            partOfSpeech = "n.m.",
            jlptLevel = "N1",
            category = "Nature",
            radicals = listOf("木", "日", "水", "雨"),
            kanjiChars = listOf("木", "日"),
            senses = listOf(
                LarousseSense(
                    1, "(poétique)", "Esthétique",
                    "**Rayons du soleil** qui percent délicatement à travers la canopée des arbres et dansent sur le sol (*komorebi*). Mot emblématique souvent considéré sans équivalent direct en un seul mot français."
                )
            ),
            examples = listOf(
                ContextualExample("森の中で美しい木漏れ日を浴びました。", "もりのなかでうつくしいこもれびをあびました。", "Mori no naka de utsukushii komorebi o abimashita.", "Dans la forêt, nous nous sommes baignés dans une belle **lumière filtrée par les feuilles**."),
                ContextualExample("木漏れ日が静かな小道を照らしている。", "こもれびがしずかなこみちをてらしている。", "Komorebi ga shizuka na komichi o terashite iru.", "Les **rayons filtrant entre les branches** éclairent le petit sentier tranquille.")
            ),
            etymologyNote = "Composé de 木 (arbre), 漏れ (filtrer/s'échapper) et 日 (soleil). Un joyau poétique de la langue japonaise.",
            illustrationType = "forest",
            isFeatured = true
        ),
        makeEntry(
            id = 50,
            kanji = "和食",
            kana = "わしょく",
            romaji = "washoku",
            frenchHeadword = "cuisine traditionnelle japonaise",
            partOfSpeech = "n.f.",
            jlptLevel = "N3",
            category = "Gastronomie",
            radicals = listOf("口", "食"),
            kanjiChars = listOf("口", "食"),
            senses = listOf(
                LarousseSense(
                    1, "(gastronomie)", "Patrimoine",
                    "**Cuisine traditionnelle du Japon** (*washoku*), inscrite au patrimoine culturel immatériel de l'UNESCO, fondée sur l'harmonie des saisons, le riz, la soupe miso et le poisson.",
                    antonyms = listOf("洋食 (youshoku, cuisine occidentale)")
                )
            ),
            examples = listOf(
                ContextualExample("和食は季節の食材を大切にします。", "わしょくはきせつのしょくざいをたいせつにします。", "Washoku wa kisetsu no shokuzai o taisetsu ni shimasu.", "La **cuisine japonaise** accorde une grande importance aux ingrédients de saison."),
                ContextualExample("京都で本格的な和食を味わいました。", "きょうとでほんかくてきなわしょくをあじわいました。", "Kyouto de honkakuteki na washoku o ajiwaimashita.", "J'ai savouré une authentique **cuisine traditionnelle japonaise** à Kyoto.")
            ),
            etymologyNote = "Le kanji 和 (*wa*) signifie harmonie et désigne par excellence ce qui est japonais (ex. : *wafuku* vêtement japonais, *washitsu* pièce tatami).",
            illustrationType = "food"
        ),
        makeEntry(
            id = 51,
            kanji = "温泉",
            kana = "おんせん",
            romaji = "onsen",
            frenchHeadword = "source thermale ; bain thermal japonais",
            partOfSpeech = "n.f. / n.m.",
            jlptLevel = "N3",
            category = "Voyage",
            radicals = listOf("水", "日"),
            kanjiChars = listOf("水", "日"),
            senses = listOf(
                LarousseSense(
                    1, "(tourisme)", "Bien-être",
                    "**Source d'eau chaude volcanique** naturelle et établissement thermal (*onsen*), pilier du voyage et de la détente au Japon.",
                    synonyms = listOf("風呂 (furo, bain)")
                )
            ),
            examples = listOf(
                ContextualExample("箱根の温泉に入ってリラックスしました。", "はこねのおんせんにはいってりらっくすしました。", "Hakone no onsen ni haitte rirakkusu shimashita.", "Je me suis détendu(e) dans une **source thermale** de Hakone."),
                ContextualExample("雪を見ながら露天風呂の温泉を楽しみました。", "ゆきをみながらろてんぶろのおんせんをたのしみました。", "Yuki o minagara rotenburo no onsen o tanoshimimashita.", "J'ai profité d'un **bain thermal** en plein air tout en regardant la neige.")
            ),
            etymologyNote = "Indiqué sur les cartes japonaises par le symbole ♨ (un bassin d'où s'élèvent trois volutes de vapeur).",
            illustrationType = "water"
        ),
        makeEntry(
            id = 52,
            kanji = "新幹線",
            kana = "しんかんせん",
            romaji = "shinkansen",
            frenchHeadword = "train à grande vitesse japonais (Shinkansen)",
            partOfSpeech = "n.m.",
            jlptLevel = "N4",
            category = "Voyage",
            radicals = listOf("木"),
            kanjiChars = listOf("木"),
            senses = listOf(
                LarousseSense(
                    1, "(transport)", "Ferroviaire",
                    "**Réseau ferroviaire à grande vitesse** japonais (*shinkansen*), inauguré en 1964 entre Tokyo et Osaka, célèbre pour sa ponctualité exemplaire."
                )
            ),
            examples = listOf(
                ContextualExample("新幹線はとても静かで快適です。", "しんかんせんはとてもしずかでかいてきです。", "Shinkansen wa totemo shizuka de kaiteki desu.", "Le **Shinkansen** est très silencieux et confortable."),
                ContextualExample("新幹線の窓から富士山が見えました。", "しんかんせんのまどからふじさんがみえました。", "Shinkansen no mado kara Fujisan ga miemashita.", "On voyait le mont Fuji depuis la fenêtre du **Shinkansen**.")
            ),
            etymologyNote = "Littéralement « nouvelle (新) ligne principale (幹) ».",
            illustrationType = "wheel"
        ),
        makeEntry(
            id = 53,
            kanji = "約束",
            kana = "やくそく",
            romaji = "yakusoku",
            frenchHeadword = "promesse ; rendez-vous ; engagement",
            partOfSpeech = "n.f. / n.m.",
            jlptLevel = "N4",
            category = "Quotidien",
            radicals = listOf("糸", "木"),
            kanjiChars = listOf("木"),
            senses = listOf(
                LarousseSense(
                    1, "(courant)", "Engagement",
                    "**Promesse** faite à quelqu'un (*yakusoku o mamoru*, {{tenir sa promesse}})."
                ),
                LarousseSense(
                    2, "(social)", "Rencontre",
                    "**Rendez-vous** convenu à l'avance avec un ami ou un collègue."
                )
            ),
            examples = listOf(
                ContextualExample("明日の午後、友達と会う約束があります。", "あしたのごご、ともだちとあうやくそくがあります。", "Ashita no gogo, tomodachi to au yakusoku ga arimasu.", "J'ai **rendez-vous** avec un ami demain après-midi."),
                ContextualExample("約束の時間を必ず守ってください。", "やくそくのじかんをかならずまもってください。", "Yakusoku no jikan o kanarazu mamotte kudasai.", "Veillez à toujours respecter l'heure du **rendez-vous**.")
            ),
            etymologyNote = "Le kanji 約 comporte le fil de soie (糸) : lier deux personnes par la parole comme par un fil solide.",
            illustrationType = "heart"
        ),
        makeEntry(
            id = 54,
            kanji = "感謝",
            kana = "かんしゃ",
            romaji = "kansha",
            frenchHeadword = "gratitude ; reconnaissance ; remerciement",
            partOfSpeech = "n.f. / v. suru",
            jlptLevel = "N3",
            category = "Sentiments",
            radicals = listOf("心", "言"),
            kanjiChars = listOf("心", "言"),
            senses = listOf(
                LarousseSense(
                    1, "(soutenu)", "Sentiment",
                    "**Vive reconnaissance**, sentiment de gratitude exprimé avec sincérité (*kansha suru*, {{remercier chaleureusement}}).",
                    synonyms = listOf("お礼 (o-rei, remerciement)")
                )
            ),
            examples = listOf(
                ContextualExample("ご親切に深く感謝いたします。", "ごしんせつにふかくかんしゃいたします。", "Go-shinsetsu ni fukaku kansha itashimasu.", "Je vous exprime ma profonde **gratitude** pour votre amabilité."),
                ContextualExample("いつも支えてくれる家族に感謝している。", "いつもささえてくれるかぞくにかんしゃしている。", "Itsumo sasaete kureru kazoku ni kansha shite iru.", "Je suis **reconnaissant(e)** envers ma famille qui me soutient toujours.")
            ),
            etymologyNote = "Associe le cœur touché (感, radical 心) et les paroles d'excuse ou de merci (謝, radical 言).",
            illustrationType = "heart"
        ),
        makeEntry(
            id = 55,
            kanji = "一期一会",
            kana = "いちごいちえ",
            romaji = "ichigo-ichie",
            frenchHeadword = "une rencontre unique dans une vie",
            partOfSpeech = "expr. (yojijukugo)",
            jlptLevel = "N1",
            category = "Culture",
            radicals = listOf("一", "月", "人"),
            kanjiChars = listOf("一", "月"),
            senses = listOf(
                LarousseSense(
                    1, "(philosophie)", "Cérémonie du thé",
                    "**Expression proverbiale à quatre kanji** (*yojijukugo*) : chaque rencontre humaine est un instant irrépétible qu'il convient de chérir pleinement."
                )
            ),
            examples = listOf(
                ContextualExample("茶道では「一期一会」の心を大切にします。", "さどうでは「いちごいちえ」のこころをたいせつにします。", "Sadou de wa 'ichigo-ichie' no kokoro o taisetsu ni shimasu.", "Dans la cérémonie du thé, on chérit l'esprit d'**« une fois dans une vie »**."),
                ContextualExample("旅先での出会いはまさに一期一会だ。", "たびさきでのであいはまさにいちごいちえだ。", "Tabisaki de no deai wa masani ichigo-ichie da.", "Les rencontres en voyage sont véritablement des **instants uniques dans une vie**.")
            ),
            etymologyNote = "Devise popularisée au XVIe siècle par le grand maître de thé Sen no Rikyu : l'hôte comme l'invité doivent se consacrer à l'instant présent comme s'il ne devait jamais se reproduire.",
            illustrationType = "gate"
        ),
        makeEntry(
            id = 56,
            kanji = "静か",
            kana = "しずか",
            romaji = "shizuka",
            frenchHeadword = "calme ; silencieux ; paisible",
            partOfSpeech = "adj.-na",
            jlptLevel = "N5",
            category = "Sentiments",
            radicals = listOf("月"),
            kanjiChars = listOf("月"),
            senses = listOf(
                LarousseSense(
                    1, "(courant)", "Atmosphère",
                    "**Paisible, sans bruit, serein** en parlant d'un lieu, d'une nuit ou d'une personne.",
                    synonyms = listOf("穏やか (odayaka, doux)"),
                    antonyms = listOf("賑やか (nigiyaka, animé)", "うるさい (urusai, bruyant)")
                )
            ),
            examples = listOf(
                ContextualExample("夜の神社はとても静かでした。", "よるのじんじゃはとてもしずかでした。", "Yoru no jinja wa totemo shizuka deshita.", "Le sanctuaire la nuit était très **paisible**."),
                ContextualExample("静かな場所で本を読みたいです。", "しずかなばしょでほんをよみたいです。", "Shizuka na basho de hon o yomitai desu.", "J'aimerais lire un livre dans un endroit **calme**.")
            ),
            etymologyNote = "Adjectif en **-na** : devant un nom, il prend **na** (*shizuka na mori*, une forêt calme) ; avec un verbe, il prend **ni** (*shizuka ni aruku*, marcher silencieusement).",
            illustrationType = "moon"
        )
    )
}
