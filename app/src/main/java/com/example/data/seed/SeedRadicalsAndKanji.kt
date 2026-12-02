package com.example.data.seed

import com.example.data.local.DictionaryCodec
import com.example.data.local.KanjiItemEntity
import com.example.data.local.RadicalEntity
import com.example.data.model.KanjiStroke

object SeedRadicalsAndKanji {

    fun getRadicals(): List<RadicalEntity> = listOf(
        RadicalEntity("一", "Un / Ligne", "いち (ichi)", 1, ""),
        RadicalEntity("人", "Personne", "ひと (hito / ninben)", 2, "亻"),
        RadicalEntity("口", "Bouche", "くち (kuchi)", 3, ""),
        RadicalEntity("土", "Terre", "つち (tsuchi)", 3, ""),
        RadicalEntity("女", "Femme", "おんな (onna)", 3, ""),
        RadicalEntity("子", "Enfant", "こ (ko)", 3, ""),
        RadicalEntity("山", "Montagne", "やま (yama)", 3, ""),
        RadicalEntity("川", "Rivière", "かわ (kawa)", 3, ""),
        RadicalEntity("艹", "Herbe / Plante", "くさかんむり (kusakanmuri)", 3, "艸"),
        RadicalEntity("辶", "Chemin / Marche", "しんにゅう (shinnyuu)", 3, "辵"),
        RadicalEntity("心", "Cœur / Esprit", "こころ (kokoro)", 4, "忄"),
        RadicalEntity("手", "Main", "て (te / tehen)", 4, "扌"),
        RadicalEntity("日", "Soleil / Jour", "ひ (hi)", 4, ""),
        RadicalEntity("月", "Lune / Mois", "つき (tsuki)", 4, ""),
        RadicalEntity("木", "Arbre / Bois", "き (ki)", 4, ""),
        RadicalEntity("水", "Eau", "みず (mizu / sanzui)", 4, "氵"),
        RadicalEntity("火", "Feu", "ひ (hi / rekka)", 4, "灬"),
        RadicalEntity("田", "Rizière", "た (ta)", 5, ""),
        RadicalEntity("目", "Œil", "め (me)", 5, ""),
        RadicalEntity("石", "Pierre", "いし (ishi)", 5, ""),
        RadicalEntity("竹", "Bambou", "たけ (take)", 6, "⺮"),
        RadicalEntity("糸", "Fil / Soie", "いと (ito)", 6, ""),
        RadicalEntity("言", "Parole", "ごんべん (gonben)", 7, ""),
        RadicalEntity("車", "Voiture / Roue", "くるま (kuruma)", 7, ""),
        RadicalEntity("金", "Or / Métal", "かね (kane)", 8, ""),
        RadicalEntity("門", "Portail", "もん (mon)", 8, ""),
        RadicalEntity("雨", "Pluie", "あめ (ame)", 8, ""),
        RadicalEntity("食", "Nourriture", "しょく (shoku)", 9, "飠"),
        RadicalEntity("馬", "Cheval", "うま (uma)", 10, ""),
        RadicalEntity("魚", "Poisson", "うお (uo)", 11, "")
    )

    private fun k(
        char: String,
        meaning: String,
        on: String,
        kun: String,
        romaji: String,
        strokesCount: Int,
        radical: String,
        radicalNameFr: String,
        jlpt: String,
        summary: String,
        stages: String,
        pictographType: String,
        relatedEntryId: Int,
        strokes: List<KanjiStroke>
    ): KanjiItemEntity = KanjiItemEntity(
        character = char,
        frenchMeaning = meaning,
        onYomi = on,
        kunYomi = kun,
        romaji = romaji,
        strokeCount = strokesCount,
        radical = radical,
        radicalNameFr = radicalNameFr,
        jlptLevel = jlpt,
        pictographSummary = summary,
        evolutionStagesPipe = stages,
        pictographType = pictographType,
        strokePathsEncoded = DictionaryCodec.encodeStrokes(strokes),
        relatedEntryId = relatedEntryId
    )

    private fun s(vararg pts: Pair<Float, Float>): KanjiStroke = KanjiStroke(pts.toList())

    fun getKanji(): List<KanjiItemEntity> = listOf(
        k(
            "山", "Montagne, mont", "サン (san)", "やま (yama)", "yama / san", 3,
            "山", "Montagne", "N5",
            "Pictogramme représentant trois sommets montagneux dressés vers le ciel, le pic central dominant les deux crêtes latérales.",
            "3 pics gravés|Silhouette triangulaire|Sceau stylisé|Kanji moderne",
            "mountain", 1,
            listOf(
                s(0.50f to 0.16f, 0.50f to 0.78f),
                s(0.22f to 0.42f, 0.22f to 0.78f, 0.78f to 0.76f),
                s(0.78f to 0.36f, 0.78f to 0.84f)
            )
        ),
        k(
            "川", "Rivière, fleuve", "セン (sen)", "かわ (kawa)", "kawa / sen", 3,
            "川", "Rivière", "N5",
            "Trois lignes ondulantes figurant un cours d'eau s'écoulant librement entre ses berges.",
            "Flots sinueux|Courant vertical|Trois filets droits|Kanji moderne",
            "river", 2,
            listOf(
                s(0.26f to 0.20f, 0.26f to 0.58f, 0.16f to 0.84f),
                s(0.50f to 0.22f, 0.50f to 0.74f),
                s(0.76f to 0.16f, 0.76f to 0.86f)
            )
        ),
        k(
            "日", "Soleil, jour", "ニチ, ジツ", "ひ, か", "hi / nichi", 4,
            "日", "Soleil", "N5",
            "Disque solaire rond marqué d'un point lumineux au centre, progressivement équarri par le tracé au pinceau sur bambou.",
            "Disque & point|Cercle aplati|Rectangle fendu|Kanji moderne",
            "sun", 3,
            listOf(
                s(0.26f to 0.18f, 0.26f to 0.84f),
                s(0.26f to 0.18f, 0.74f to 0.18f, 0.74f to 0.84f),
                s(0.26f to 0.50f, 0.74f to 0.50f),
                s(0.26f to 0.80f, 0.74f to 0.80f)
            )
        ),
        k(
            "月", "Lune, mois", "ゲツ, ガツ", "つき (tsuki)", "tsuki / getsu", 4,
            "月", "Lune", "N5",
            "Croissant lunaire élancé contenant une ombre intérieure, redressé verticalement dans la calligraphie classique.",
            "Croissant fin|Croissant épais|Arche double|Kanji moderne",
            "moon", 4,
            listOf(
                s(0.32f to 0.16f, 0.32f to 0.56f, 0.20f to 0.86f),
                s(0.32f to 0.16f, 0.72f to 0.16f, 0.72f to 0.86f, 0.60f to 0.78f),
                s(0.32f to 0.40f, 0.72f to 0.40f),
                s(0.32f to 0.62f, 0.72f to 0.62f)
            )
        ),
        k(
            "木", "Arbre, bois", "モク, ボク", "き, こ", "ki / moku", 4,
            "木", "Arbre", "N5",
            "Un tronc droit surmonté de branches déployées vers le ciel et ancré par des racines s'enfonçant dans la terre.",
            "Branches & racines|Croix ramifiée|Symbole équilibré|Kanji moderne",
            "tree", 5,
            listOf(
                s(0.18f to 0.36f, 0.82f to 0.36f),
                s(0.50f to 0.14f, 0.50f to 0.88f),
                s(0.50f to 0.36f, 0.18f to 0.76f),
                s(0.50f to 0.36f, 0.82f to 0.76f)
            )
        ),
        k(
            "水", "Eau", "スイ (sui)", "みず (mizu)", "mizu / sui", 4,
            "水", "Eau", "N5",
            "Un courant principal central flanqué de gouttelettes et tourbillons jaillissant de chaque côté.",
            "Onde & gouttes|Flux central|Filets anguleux|Kanji moderne",
            "water", 6,
            listOf(
                s(0.50f to 0.14f, 0.50f to 0.86f, 0.40f to 0.76f),
                s(0.18f to 0.42f, 0.38f to 0.42f, 0.16f to 0.74f),
                s(0.78f to 0.28f, 0.54f to 0.48f),
                s(0.50f to 0.44f, 0.84f to 0.78f)
            )
        ),
        k(
            "火", "Feu, flamme", "カ (ka)", "ひ (hi)", "hi / ka", 4,
            "火", "Feu", "N5",
            "Langues de flammes s'élevant d'un foyer ardent avec des étincelles projetées de part et d'autre.",
            "Flammes vives|Braises & pointe|Triptyque igné|Kanji moderne",
            "fire", 7,
            listOf(
                s(0.24f to 0.34f, 0.30f to 0.52f),
                s(0.78f to 0.30f, 0.62f to 0.48f),
                s(0.50f to 0.16f, 0.50f to 0.54f, 0.18f to 0.84f),
                s(0.50f to 0.52f, 0.84f to 0.84f)
            )
        ),
        k(
            "人", "Être humain, personne", "ジン, ニン", "ひと (hito)", "hito / jin", 2,
            "人", "Personne", "N5",
            "Silhouette d'une personne marchant de profil, deux jambes se soutenant mutuellement (symbole d'entraide).",
            "Profil debout|Arc penché|Deux appuis|Kanji moderne",
            "person", 8,
            listOf(
                s(0.52f to 0.16f, 0.42f to 0.54f, 0.18f to 0.84f),
                s(0.46f to 0.44f, 0.84f to 0.84f)
            )
        ),
        k(
            "口", "Bouche, ouverture", "コウ, ク", "くち (kuchi)", "kuchi / kou", 3,
            "口", "Bouche", "N5",
            "Croquis direct d'une bouche entrouverte aux coins relevés, simplifié en un carré solide.",
            "Lèvres courbes|Ovale gravé|Cadre carré|Kanji moderne",
            "mouth", 9,
            listOf(
                s(0.22f to 0.24f, 0.26f to 0.78f),
                s(0.22f to 0.24f, 0.78f to 0.24f, 0.72f to 0.76f),
                s(0.26f to 0.76f, 0.74f to 0.76f)
            )
        ),
        k(
            "目", "Œil, regard", "モク, ボク", "め (me)", "me / moku", 5,
            "目", "Œil", "N5",
            "Un œil dessiné horizontalement avec son iris central, pivoté à la verticale pour s'aligner dans les colonnes d'écriture.",
            "Œil horizontal|Pupille marquée|Bascule verticale|Kanji moderne",
            "eye", 10,
            listOf(
                s(0.30f to 0.16f, 0.30f to 0.86f),
                s(0.30f to 0.16f, 0.70f to 0.16f, 0.70f to 0.86f),
                s(0.30f to 0.38f, 0.70f to 0.38f),
                s(0.30f to 0.60f, 0.70f to 0.60f),
                s(0.30f to 0.82f, 0.70f to 0.82f)
            )
        ),
        k(
            "心", "Cœur, esprit, sentiment", "シン (shin)", "こころ (kokoro)", "kokoro / shin", 4,
            "心", "Cœur", "N4",
            "Représentation anatomique stylisée du cœur humain et de ses cavités battantes, siège des émotions et de la pensée.",
            "Cœur & artères|Vaisseau courbe|Quatre battements|Kanji moderne",
            "heart", 11,
            listOf(
                s(0.18f to 0.56f, 0.14f to 0.72f),
                s(0.34f to 0.44f, 0.36f to 0.78f, 0.72f to 0.78f, 0.74f to 0.64f),
                s(0.50f to 0.26f, 0.56f to 0.44f),
                s(0.80f to 0.42f, 0.88f to 0.60f)
            )
        ),
        k(
            "女", "Femme, féminin", "ジョ, ニョ", "おんな (onna)", "onna / jo", 3,
            "女", "Femme", "N5",
            "Une femme agenouillée avec grâce, les bras croisés devant elle en signe de respect et de sérénité.",
            "Figure agenouillée|Bras croisés|Courbe élégante|Kanji moderne",
            "woman", 12,
            listOf(
                s(0.46f to 0.14f, 0.30f to 0.56f, 0.74f to 0.82f),
                s(0.68f to 0.34f, 0.54f to 0.66f, 0.22f to 0.84f),
                s(0.14f to 0.36f, 0.86f to 0.36f)
            )
        ),
        k(
            "子", "Enfant, petit", "シ, ス", "こ (ko)", "ko / shi", 3,
            "子", "Enfant", "N5",
            "Un nouveau-né emmailloté tendant ses deux petits bras sur les côtés.",
            "Tête & langes|Bras ouverts|Profil droit|Kanji moderne",
            "child", 13,
            listOf(
                s(0.28f to 0.20f, 0.72f to 0.20f, 0.50f to 0.40f),
                s(0.50f to 0.40f, 0.54f to 0.84f, 0.40f to 0.76f),
                s(0.16f to 0.52f, 0.86f to 0.52f)
            )
        ),
        k(
            "土", "Terre, sol", "ド, ト", "つち (tsuchi)", "tsuchi / do", 3,
            "土", "Terre", "N5",
            "Un monticule d'argile ou de terre fertile dressé au-dessus de la ligne du sol.",
            "Motte de terre|Tertre dressé|Croix ancrée|Kanji moderne",
            "earth", 14,
            listOf(
                s(0.26f to 0.44f, 0.74f to 0.44f),
                s(0.50f to 0.16f, 0.50f to 0.80f),
                s(0.16f to 0.80f, 0.84f to 0.80f)
            )
        ),
        k(
            "田", "Rizière, champ", "デン (den)", "た (ta)", "ta / den", 5,
            "田", "Rizière", "N5",
            "Vue aérienne d'une rizière irriguée découpée en quatre parcelles par des diguettes en croix.",
            "Parcelles rondes|Cadre divisé|Grille carrée|Kanji moderne",
            "field", 15,
            listOf(
                s(0.20f to 0.22f, 0.22f to 0.80f),
                s(0.20f to 0.22f, 0.80f to 0.22f, 0.78f to 0.80f),
                s(0.50f to 0.22f, 0.50f to 0.78f),
                s(0.22f to 0.50f, 0.78f to 0.50f),
                s(0.22f to 0.78f, 0.78f to 0.78f)
            )
        ),
        k(
            "雨", "Pluie", "ウ (u)", "あめ, あま", "ame / u", 8,
            "雨", "Pluie", "N5",
            "Sous le trait du ciel et la voûte d'un nuage sombre tombent quatre gouttes de pluie régulières.",
            "Nuage & gouttes|Voûte céleste|Averse cadrée|Kanji moderne",
            "rain", 16,
            listOf(
                s(0.22f to 0.20f, 0.78f to 0.20f),
                s(0.18f to 0.36f, 0.18f to 0.84f),
                s(0.18f to 0.36f, 0.82f to 0.36f, 0.82f to 0.84f, 0.72f to 0.76f),
                s(0.50f to 0.20f, 0.50f to 0.84f),
                s(0.28f to 0.48f, 0.38f to 0.56f),
                s(0.28f to 0.66f, 0.38f to 0.74f),
                s(0.62f to 0.48f, 0.72f to 0.56f),
                s(0.62f to 0.66f, 0.72f to 0.74f)
            )
        ),
        k(
            "花", "Fleur, floraison", "カ (ka)", "はな (hana)", "hana / ka", 7,
            "艹", "Herbe / Plante", "N5",
            "Idéogramme composé de la clé de l'herbe (艹) au sommet et du caractère 化 (transformation), évoquant la plante qui éclot en fleur.",
            "Tige fleurie|Pétales & bourgeon|Clé herbe + 化|Kanji moderne",
            "flower", 17,
            listOf(
                s(0.16f to 0.26f, 0.84f to 0.26f),
                s(0.36f to 0.14f, 0.36f to 0.38f),
                s(0.66f to 0.14f, 0.62f to 0.38f),
                s(0.38f to 0.44f, 0.16f to 0.68f),
                s(0.30f to 0.56f, 0.30f to 0.86f),
                s(0.78f to 0.52f, 0.56f to 0.66f),
                s(0.54f to 0.44f, 0.54f to 0.82f, 0.82f to 0.82f, 0.84f to 0.70f)
            )
        ),
        k(
            "本", "Livre, origine, racine", "ホン (hon)", "もと (moto)", "hon / moto", 5,
            "木", "Arbre", "N5",
            "L'arbre (木) souligné d'un trait horizontal à sa base pour désigner ses racines profondes — d'où le sens d'origine, puis de livre fondamental.",
            "Arbre + racine|Base marquée|Trait fondateur|Kanji moderne",
            "book", 18,
            listOf(
                s(0.18f to 0.32f, 0.82f to 0.32f),
                s(0.50f to 0.14f, 0.50f to 0.88f),
                s(0.50f to 0.32f, 0.16f to 0.74f),
                s(0.50f to 0.32f, 0.84f to 0.74f),
                s(0.30f to 0.68f, 0.70f to 0.68f)
            )
        ),
        k(
            "林", "Bosquet, petit bois", "リン (rin)", "はやし (hayashi)", "hayashi / rin", 8,
            "木", "Arbre", "N4",
            "Deux arbres (木) côte à côte formant un petit bois lumineux.",
            "Deux arbres|Bosquet double|Paire symétrique|Kanji moderne",
            "forest", 19,
            listOf(
                s(0.12f to 0.36f, 0.44f to 0.36f),
                s(0.30f to 0.16f, 0.30f to 0.86f),
                s(0.30f to 0.36f, 0.12f to 0.74f),
                s(0.30f to 0.42f, 0.44f to 0.62f),
                s(0.52f to 0.36f, 0.88f to 0.36f),
                s(0.68f to 0.16f, 0.68f to 0.86f),
                s(0.68f to 0.36f, 0.48f to 0.76f),
                s(0.68f to 0.36f, 0.90f to 0.78f)
            )
        ),
        k(
            "森", "Forêt profonde", "シン (shin)", "もり (mori)", "mori / shin", 12,
            "木", "Arbre", "N4",
            "Trois arbres (木) rassemblés : la densité du feuillage évoque la forêt dense et sacrée.",
            "Trois arbres|Cime & sous-bois|Triangle boisé|Kanji moderne",
            "forest", 20,
            listOf(
                s(0.28f to 0.24f, 0.72f to 0.24f),
                s(0.50f to 0.10f, 0.50f to 0.46f),
                s(0.50f to 0.24f, 0.24f to 0.42f),
                s(0.50f to 0.24f, 0.76f to 0.42f),
                s(0.12f to 0.60f, 0.44f to 0.60f),
                s(0.30f to 0.48f, 0.30f to 0.88f),
                s(0.30f to 0.60f, 0.12f to 0.84f),
                s(0.30f to 0.64f, 0.44f to 0.78f),
                s(0.54f to 0.60f, 0.88f to 0.60f),
                s(0.70f to 0.48f, 0.70f to 0.88f),
                s(0.70f to 0.60f, 0.52f to 0.84f),
                s(0.70f to 0.60f, 0.88f to 0.84f)
            )
        ),
        k(
            "明", "Lumineux, clair, demain", "メイ, ミョウ", "あかり, あかるい", "akarui / mei", 8,
            "日", "Soleil", "N4",
            "L'union du Soleil (日) et de la Lune (月) : la lumière absolue qui éclaire le jour comme la nuit.",
            "Soleil + Lune|Clarté céleste|Sceau binaire|Kanji moderne",
            "sun", 21,
            listOf(
                s(0.16f to 0.24f, 0.16f to 0.76f),
                s(0.16f to 0.24f, 0.42f to 0.24f, 0.42f to 0.76f),
                s(0.16f to 0.50f, 0.42f to 0.50f),
                s(0.16f to 0.74f, 0.42f to 0.74f),
                s(0.56f to 0.18f, 0.56f to 0.58f, 0.44f to 0.86f),
                s(0.56f to 0.18f, 0.84f to 0.18f, 0.84f to 0.86f, 0.74f to 0.78f),
                s(0.56f to 0.40f, 0.84f to 0.40f),
                s(0.56f to 0.60f, 0.84f to 0.60f)
            )
        ),
        k(
            "休", "Se reposer, pause", "キュウ (kyuu)", "やすむ (yasumu)", "yasumu / kyuu", 6,
            "人", "Personne", "N5",
            "Une personne (亻) adossée contre un arbre (木) pour se reposer à l'ombre.",
            "Homme + Arbre|Ombre bienfaisante|Appui latéral|Kanji moderne",
            "person", 22,
            listOf(
                s(0.34f to 0.16f, 0.16f to 0.54f),
                s(0.28f to 0.36f, 0.28f to 0.86f),
                s(0.40f to 0.38f, 0.86f to 0.38f),
                s(0.62f to 0.14f, 0.62f to 0.88f),
                s(0.62f to 0.38f, 0.36f to 0.76f),
                s(0.62f to 0.38f, 0.88f to 0.76f)
            )
        ),
        k(
            "好", "Aimer, apprécier, bon", "コウ (kou)", "すき, このむ", "suki / kou", 6,
            "女", "Femme", "N4",
            "Une mère (女) tenant tendrement son enfant (子) dans ses bras : l'image universelle de l'affection.",
            "Mère & enfant|Tendresse gravée|Couple harmonieux|Kanji moderne",
            "heart", 23,
            listOf(
                s(0.32f to 0.18f, 0.22f to 0.56f, 0.46f to 0.78f),
                s(0.42f to 0.34f, 0.34f to 0.64f, 0.16f to 0.82f),
                s(0.14f to 0.38f, 0.48f to 0.34f),
                s(0.54f to 0.22f, 0.82f to 0.22f, 0.68f to 0.38f),
                s(0.68f to 0.38f, 0.70f to 0.84f, 0.58f to 0.76f),
                s(0.48f to 0.52f, 0.88f to 0.52f)
            )
        ),
        k(
            "海", "Mer, océan", "カイ (kai)", "うみ (umi)", "umi / kai", 9,
            "水", "Eau", "N4",
            "La clé de l'eau (氵) associée à 每 (chaque / mère), l'immensité marine nourricière d'où vient toute eau.",
            "Vagues & mère|Mer féconde|Clé eau + 每|Kanji moderne",
            "water", 24,
            listOf(
                s(0.16f to 0.22f, 0.26f to 0.30f),
                s(0.14f to 0.46f, 0.24f to 0.54f),
                s(0.16f to 0.84f, 0.28f to 0.62f),
                s(0.50f to 0.14f, 0.38f to 0.36f),
                s(0.46f to 0.24f, 0.86f to 0.24f),
                s(0.46f to 0.40f, 0.42f to 0.72f, 0.82f to 0.76f),
                s(0.46f to 0.40f, 0.78f to 0.40f, 0.72f to 0.84f, 0.62f to 0.78f),
                s(0.36f to 0.56f, 0.88f to 0.56f),
                s(0.58f to 0.44f, 0.58f to 0.70f)
            )
        ),
        k(
            "空", "Ciel, vide", "クウ (kuu)", "そら, あく", "sora / kuu", 8,
            "一", "Un / Ligne", "N5",
            "Une grotte ou voûte (穴) au-dessus d'un espace ouvré (工) : l'immense voûte céleste.",
            "Voûte céleste|Cavité & air|Voile + 工|Kanji moderne",
            "cloud", 25,
            listOf(
                s(0.50f to 0.12f, 0.50f to 0.22f),
                s(0.20f to 0.24f, 0.16f to 0.36f),
                s(0.20f to 0.24f, 0.82f to 0.24f, 0.76f to 0.34f),
                s(0.40f to 0.32f, 0.24f to 0.48f),
                s(0.60f to 0.30f, 0.60f to 0.42f, 0.78f to 0.42f),
                s(0.28f to 0.56f, 0.72f to 0.56f),
                s(0.50f to 0.56f, 0.50f to 0.82f),
                s(0.18f to 0.82f, 0.82f to 0.82f)
            )
        ),
        k(
            "食", "Manger, nourriture", "ショク (shoku)", "たべる (taberu)", "taberu / shoku", 9,
            "食", "Nourriture", "N5",
            "Un couvercle posé sur un bol généreux rempli de grains de riz fumants.",
            "Bol couvert|Vase à riz|Toit & bol|Kanji moderne",
            "food", 26,
            listOf(
                s(0.50f to 0.12f, 0.16f to 0.42f),
                s(0.50f to 0.12f, 0.84f to 0.42f),
                s(0.50f to 0.26f, 0.50f to 0.34f),
                s(0.32f to 0.36f, 0.68f to 0.36f, 0.68f to 0.58f),
                s(0.32f to 0.46f, 0.68f to 0.46f),
                s(0.32f to 0.58f, 0.68f to 0.58f),
                s(0.32f to 0.36f, 0.32f to 0.84f, 0.54f to 0.74f),
                s(0.74f to 0.58f, 0.58f to 0.70f),
                s(0.48f to 0.62f, 0.82f to 0.86f)
            )
        ),
        k(
            "門", "Porte, portail", "モン (mon)", "かど (kado)", "mon / kado", 8,
            "門", "Portail", "N4",
            "Deux battants de porte en bois encadrant l'entrée d'un temple ou d'une demeure.",
            "Double battant|Porte de bois|Arche jumelle|Kanji moderne",
            "gate", 27,
            listOf(
                s(0.20f to 0.18f, 0.20f to 0.86f),
                s(0.20f to 0.18f, 0.44f to 0.18f, 0.44f to 0.46f),
                s(0.20f to 0.32f, 0.44f to 0.32f),
                s(0.20f to 0.46f, 0.44f to 0.46f),
                s(0.56f to 0.18f, 0.56f to 0.46f),
                s(0.56f to 0.18f, 0.80f to 0.18f, 0.80f to 0.86f, 0.70f to 0.78f),
                s(0.56f to 0.32f, 0.80f to 0.32f),
                s(0.56f to 0.46f, 0.80f to 0.46f)
            )
        ),
        k(
            "車", "Voiture, roue, char", "シャ (sha)", "くるま (kuruma)", "kuruma / sha", 7,
            "車", "Voiture", "N5",
            "Vue de dessus d'un char antique à deux grandes roues reliées par un essieu central.",
            "Char & roues|Essieu vertical|Roue cadrée|Kanji moderne",
            "wheel", 28,
            listOf(
                s(0.22f to 0.20f, 0.78f to 0.20f),
                s(0.24f to 0.34f, 0.24f to 0.60f),
                s(0.24f to 0.34f, 0.76f to 0.34f, 0.76f to 0.60f),
                s(0.24f to 0.46f, 0.76f to 0.46f),
                s(0.24f to 0.60f, 0.76f to 0.60f),
                s(0.16f to 0.74f, 0.84f to 0.74f),
                s(0.50f to 0.12f, 0.50f to 0.88f)
            )
        ),
        k(
            "言", "Parole, dire, mot", "ゲン, ゴン", "いう, こと", "iu / gen", 7,
            "言", "Parole", "N4",
            "Une bouche (口) d'où s'échappent des ondes sonores vers le haut : le langage articulé.",
            "Bouche & sons|Flûte vocale|Traits & 口|Kanji moderne",
            "speech", 29,
            listOf(
                s(0.48f to 0.12f, 0.52f to 0.22f),
                s(0.18f to 0.28f, 0.82f to 0.28f),
                s(0.28f to 0.42f, 0.72f to 0.42f),
                s(0.28f to 0.54f, 0.72f to 0.54f),
                s(0.28f to 0.66f, 0.28f to 0.86f),
                s(0.28f to 0.66f, 0.72f to 0.66f, 0.72f to 0.86f),
                s(0.28f to 0.84f, 0.72f to 0.84f)
            )
        ),
        k(
            "金", "Or, métal, argent", "キン, コン", "かね, かな", "kane / kin", 8,
            "金", "Or / Métal", "N5",
            "Pépites d'or enfouies dans la terre (土) sous un toit protecteur : la richesse minérale.",
            "Toit & pépites|Lingots enfouis|Clé métal|Kanji moderne",
            "gold", 30,
            listOf(
                s(0.50f to 0.14f, 0.16f to 0.46f),
                s(0.50f to 0.14f, 0.84f to 0.46f),
                s(0.32f to 0.40f, 0.68f to 0.40f),
                s(0.24f to 0.56f, 0.76f to 0.56f),
                s(0.50f to 0.40f, 0.50f to 0.84f),
                s(0.28f to 0.66f, 0.36f to 0.76f),
                s(0.72f to 0.64f, 0.62f to 0.76f),
                s(0.18f to 0.84f, 0.82f to 0.84f)
            )
        ),
        k(
            "魚", "Poisson", "ギョ (gyo)", "うお, さかな", "sakana / gyo", 11,
            "魚", "Poisson", "N4",
            "Silhouette claire d'un poisson : tête pointue en haut, corps à écailles au centre et nageoire caudale en bas.",
            "Poisson nageant|Écailles gravées|Corps & queue|Kanji moderne",
            "fish", 31,
            listOf(
                s(0.46f to 0.12f, 0.24f to 0.34f),
                s(0.42f to 0.18f, 0.64f to 0.18f, 0.52f to 0.32f),
                s(0.26f to 0.34f, 0.26f to 0.66f),
                s(0.26f to 0.34f, 0.74f to 0.34f, 0.74f to 0.66f),
                s(0.50f to 0.34f, 0.50f to 0.64f),
                s(0.26f to 0.48f, 0.74f to 0.48f),
                s(0.26f to 0.64f, 0.74f to 0.64f),
                s(0.22f to 0.74f, 0.16f to 0.86f),
                s(0.38f to 0.74f, 0.40f to 0.86f),
                s(0.58f to 0.74f, 0.62f to 0.86f),
                s(0.76f to 0.74f, 0.84f to 0.86f)
            )
        ),
        k(
            "竹", "Bambou", "チク (chiku)", "たけ (take)", "take / chiku", 6,
            "竹", "Bambou", "N4",
            "Deux tiges de bambou souples et leurs feuilles retombantes se balançant dans le vent.",
            "Feuilles tombantes|Double tige|Nœuds élancés|Kanji moderne",
            "bamboo", 32,
            listOf(
                s(0.30f to 0.16f, 0.16f to 0.48f),
                s(0.24f to 0.34f, 0.46f to 0.34f),
                s(0.36f to 0.34f, 0.36f to 0.84f),
                s(0.64f to 0.16f, 0.52f to 0.46f),
                s(0.58f to 0.34f, 0.86f to 0.34f),
                s(0.72f to 0.34f, 0.72f to 0.86f, 0.62f to 0.78f)
            )
        ),
        k(
            "石", "Pierre, roche", "セキ, シャク", "いし (ishi)", "ishi / seki", 5,
            "石", "Pierre", "N4",
            "Un bloc de roche (口) reposant au pied d'une falaise abrupte.",
            "Falaise & roc|Roche carrée|Angle & 口|Kanji moderne",
            "mountain", 33,
            listOf(
                s(0.18f to 0.24f, 0.82f to 0.24f),
                s(0.42f to 0.24f, 0.18f to 0.66f),
                s(0.36f to 0.48f, 0.36f to 0.82f),
                s(0.36f to 0.48f, 0.76f to 0.48f, 0.76f to 0.82f),
                s(0.36f to 0.80f, 0.76f to 0.80f)
            )
        ),
        k(
            "手", "Main", "シュ (shu)", "て, た", "te / shu", 4,
            "手", "Main", "N5",
            "Une paume ouverte avec ses cinq doigts étendus, simplifiée en quatre traits fluides.",
            "Cinq doigts|Paume ouverte|Trois barres & crochet|Kanji moderne",
            "person", 34,
            listOf(
                s(0.70f to 0.16f, 0.26f to 0.26f),
                s(0.22f to 0.42f, 0.78f to 0.42f),
                s(0.14f to 0.60f, 0.86f to 0.60f),
                s(0.50f to 0.22f, 0.52f to 0.86f, 0.38f to 0.78f)
            )
        ),
        k(
            "愛", "Amour, affection profonde", "アイ (ai)", "いとしい, まな", "ai", 13,
            "心", "Cœur", "N3",
            "Un cœur (心) enveloppé d'un geste protecteur et d'un élan vers l'autre : le sentiment d'amour attentif.",
            "Cœur offert|Geste & cœur|Élan tendre|Kanji moderne",
            "heart", 35,
            listOf(
                s(0.68f to 0.12f, 0.28f to 0.20f),
                s(0.26f to 0.24f, 0.30f to 0.32f),
                s(0.48f to 0.22f, 0.50f to 0.30f),
                s(0.74f to 0.20f, 0.66f to 0.32f),
                s(0.20f to 0.34f, 0.16f to 0.44f),
                s(0.20f to 0.34f, 0.82f to 0.34f, 0.78f to 0.44f),
                s(0.28f to 0.48f, 0.24f to 0.60f),
                s(0.38f to 0.44f, 0.40f to 0.62f, 0.66f to 0.62f),
                s(0.50f to 0.40f, 0.54f to 0.48f),
                s(0.72f to 0.44f, 0.78f to 0.54f),
                s(0.42f to 0.66f, 0.24f to 0.84f),
                s(0.40f to 0.70f, 0.68f to 0.70f, 0.26f to 0.88f),
                s(0.34f to 0.74f, 0.78f to 0.88f)
            )
        ),
        k(
            "道", "Chemin, voie, art", "ドウ, トウ", "みち (michi)", "michi / dou", 12,
            "辶", "Chemin", "N4",
            "Une tête (首) qui avance sur une route sinueuse (辶) : la voie physique autant que la discipline spirituelle (judo, shodo).",
            "Tête en marche|Sentier & pas|Radical 辶 + 首|Kanji moderne",
            "path", 36,
            listOf(
                s(0.46f to 0.14f, 0.52f to 0.22f),
                s(0.72f to 0.12f, 0.64f to 0.24f),
                s(0.36f to 0.26f, 0.84f to 0.26f),
                s(0.58f to 0.26f, 0.52f to 0.36f),
                s(0.44f to 0.36f, 0.44f to 0.74f),
                s(0.44f to 0.36f, 0.78f to 0.36f, 0.78f to 0.74f),
                s(0.44f to 0.48f, 0.78f to 0.48f),
                s(0.44f to 0.60f, 0.78f to 0.60f),
                s(0.44f to 0.72f, 0.78f to 0.72f),
                s(0.18f to 0.22f, 0.26f to 0.30f),
                s(0.14f to 0.46f, 0.26f to 0.46f, 0.20f to 0.68f, 0.26f to 0.76f),
                s(0.14f to 0.80f, 0.32f to 0.78f, 0.86f to 0.86f)
            )
        )
    )
}
