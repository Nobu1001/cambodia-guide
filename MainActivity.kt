package com.example.cambodiaguide

import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

data class Spot(
    val name: String,
    val area: String,
    val category: String,
    val summary: String,
    val detail: String,
    val tip: String
)

class MainActivity : AppCompatActivity() {

    private val navy = Color.parseColor("#001964")
    private val beige = Color.parseColor("#F0EBE3")
    private val grey = Color.parseColor("#BFBFBF")

    private val categories = listOf("すべて", "遺跡", "都市・文化", "自然・ビーチ", "グルメ", "基本情報")
    private var selected = "すべて"

    private val spots = listOf(
        Spot("アンコールワット", "シェムリアップ", "遺跡",
            "世界最大級の宗教建築。カンボジア観光の象徴。",
            "12世紀にクメール王朝が建立したヒンドゥー教寺院で、後に仏教寺院に。国旗にも描かれる国の象徴です。第一回廊のレリーフ「乳海攪拌」と、中央祠堂からの眺めは必見。見学は2〜3時間が目安。",
            "朝日鑑賞は聖池前がベストポジション。5時頃到着が理想。チケット(Angkor Pass)は事前にオンライン購入可能。"),
        Spot("アンコールトム(バイヨン)", "シェムリアップ", "遺跡",
            "四面仏塔が林立する「クメールの微笑み」の都城。",
            "アンコールワットの北にある城塞都市跡。中心のバイヨン寺院には観世音菩薩の四面塔が54基並び、穏やかな微笑みで知られます。南大門の彫像群、象のテラス、ライ王のテラスも見どころ。",
            "午前中は逆光になりにくく写真向き。アンコールワットとセットで1日で回るのが定番。"),
        Spot("タ・プローム", "シェムリアップ", "遺跡",
            "巨大なガジュマルが遺跡を飲み込む神秘の寺院。",
            "映画『トゥームレイダー』のロケ地として有名。あえて樹木を除去せず保存しており、石と根が絡み合う姿は自然の力を実感させます。崩落箇所が多いので順路に沿って見学を。",
            "混雑しやすいので朝一番か夕方前が狙い目。木漏れ日の時間帯が最も幻想的。"),
        Spot("バンテアイ・スレイ", "シェムリアップ郊外", "遺跡",
            "「東洋のモナリザ」で名高い紅色砂岩の精緻な寺院。",
            "市街から車で約40分。小規模ながらクメール美術の最高峰と称され、深く彫り込まれたデバター(女神像)のレリーフは息を呑む美しさ。ピンクがかった砂岩が朝夕に映えます。",
            "遠いのでトゥクトゥクよりチャーター車が快適。地雷博物館と合わせて半日コースに。"),
        Spot("トンレサップ湖", "シェムリアップ近郊", "自然・ビーチ",
            "東南アジア最大の湖に浮かぶ水上生活の村。",
            "雨季には琵琶湖の10倍以上に拡大する巨大湖。水上家屋、水上学校、水上マーケットなど、湖と共に生きる人々の暮らしをボートツアーで見学できます。夕日クルーズも人気。",
            "ツアーは信頼できる会社経由で予約を。乾季(11〜4月)は水位が下がり景観が変わります。"),
        Spot("王宮・シルバーパゴダ", "プノンペン", "都市・文化",
            "黄金に輝く現役の王宮と銀の床のパゴダ。",
            "1866年建造のカンボジア王室の宮殿。敷地内のシルバーパゴダは床に約5,000枚の銀タイルが敷かれ、エメラルド仏や宝石をちりばめた黄金仏を安置しています。",
            "ノースリーブ・短パンは入場不可。肩と膝が隠れる服装で。午後は閉まる時間帯があるので午前推奨。"),
        Spot("トゥールスレン虐殺博物館", "プノンペン", "都市・文化",
            "ポル・ポト時代の歴史を伝える負の遺産。",
            "元高校を改装した政治犯収容所S-21の跡地。クメール・ルージュ時代の悲劇を今に伝える施設で、カンボジアの現代史を理解するうえで重要な場所です。日本語オーディオガイドあり。",
            "内容が重いため、心の準備を。キリング・フィールド(チュンエク)と合わせて訪れる人が多いです。"),
        Spot("ワットプノン", "プノンペン", "都市・文化",
            "プノンペン発祥の地とされる丘の上の寺院。",
            "「ペン夫人の丘」が街の名の由来。市内中心部の小高い丘に立つ仏教寺院で、地元の人々の憩いの場。周辺はコロニアル建築が残るエリアで散策にも向きます。",
            "夕方は地元の参拝客で賑わい、雰囲気が良い時間帯。リバーサイドの散歩とセットで。"),
        Spot("シアヌークビル&ロン島", "南部沿岸", "自然・ビーチ",
            "白砂のビーチが広がるカンボジア随一のリゾート。",
            "プノンペンからバスで約4〜5時間。沖合のロン島(コ・ロン)、ロンサレム島は透明度の高い海と白砂が魅力で、バンガロー滞在やシュノーケリングが楽しめます。夜光虫ツアーも有名。",
            "本土市街より離島泊がおすすめ。高速船は揺れるので酔い止めを。"),
        Spot("カンポット&ケップ", "南部", "自然・ビーチ",
            "世界的名産の胡椒の里と蟹の港町。",
            "フランス統治時代の面影が残るのんびりした川沿いの町カンポットと、蟹市場で有名な海辺の町ケップ。胡椒農園見学、ボッコール山、洞窟寺院など見どころが点在します。",
            "ケップの「カンポットペッパー蟹炒め」は必食。プノンペンから日帰りより1泊がゆったり。"),
        Spot("バッタンバン", "北西部", "都市・文化",
            "コロニアル建築とバンブートレインの古都。",
            "カンボジア第2の都市ながら素朴な雰囲気。名物は竹の台車で線路を走る「バンブートレイン」。夕暮れに数百万匹のコウモリが洞窟から飛び立つプノン・サンパウも圧巻です。",
            "シェムリアップからボートで行く川下りルートは雨季限定の絶景路線。"),
        Spot("アモック", "全国", "グルメ",
            "ココナッツ香るカンボジアを代表する蒸し料理。",
            "白身魚をココナッツミルクとクメールカレーペースト(クルーン)で和え、バナナの葉の器で蒸した国民食。辛さ控えめでまろやか、日本人の口にもよく合います。",
            "店によって蒸しタイプとカレー煮タイプがあり食べ比べが楽しい。相場は3〜6USDほど。"),
        Spot("クイティウ", "全国", "グルメ",
            "朝食の定番、あっさり米麺スープ。",
            "豚骨や牛骨の澄んだスープに米麺を合わせた麺料理。屋台や食堂で朝から食べられ、ライムと生もやしを加えて自分好みに調整するのが現地流です。1〜2USDと財布にも優しい。",
            "「チャー(炒め)」を頼むと焼きそば風に。屋台では氷入り飲料に注意。"),
        Spot("パブストリート&ナイトマーケット", "シェムリアップ", "グルメ",
            "遺跡観光の夜を彩る歓楽街と市場。",
            "シェムリアップ中心部の繁華街。レストラン、バー、マッサージ店が密集し、隣接するナイトマーケットでは雑貨や衣類の買い物が楽しめます。0.5USDの生ビールも名物。",
            "値段交渉は笑顔で半額スタートが目安。貴重品はしっかり管理を。"),
        Spot("ビザ・入国", "—", "基本情報",
            "日本人は観光ビザが必要(e-Visa推奨)。",
            "観光目的でもビザが必要です。事前にオンラインで取得できるe-Visa(約30USD+手数料、30日滞在可)が便利。到着ビザ(Visa on Arrival)も主要空港で取得可能。パスポート残存6か月以上が必要です。",
            "e-Visa公式サイト以外の代行サイトに注意。印刷した許可証を2部持参すると安心。"),
        Spot("通貨・両替", "—", "基本情報",
            "USドルがそのまま使える二重通貨制。",
            "現地通貨はリエル(KHR)ですが、実際は米ドルが広く流通。1USD未満のお釣りがリエルで返ってくるイメージです(目安 1USD≒4,100リエル)。クレジットカードは都市部のホテル・レストランで利用可。",
            "破れた・古いドル紙幣は受け取り拒否されがち。きれいな小額紙幣(1・5・10USD)を多めに。"),
        Spot("気候・ベストシーズン", "—", "基本情報",
            "ベストシーズンは乾季の11〜2月。",
            "熱帯モンスーン気候で年間を通じて高温。11〜2月は雨が少なく比較的涼しい観光のベストシーズン。3〜5月は酷暑期、6〜10月は雨季ですがスコール中心で観光は可能、緑が美しい時期です。",
            "遺跡巡りは帽子・水・日焼け止めが三種の神器。雨季は折り畳み傘より速乾サンダルが活躍。"),
        Spot("交通・移動", "—", "基本情報",
            "市内はトゥクトゥク、配車アプリも普及。",
            "市内移動はトゥクトゥクが定番。配車アプリ(GrabやPassApp)を使えば料金交渉不要で明朗会計です。都市間は長距離バスか国内線。シェムリアップ〜プノンペンはバスで約6時間。",
            "夜間の一人歩きとひったくりに注意。バッグは車道と反対側に持つ習慣を。")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        renderChips()
        renderCards()
    }

    private fun renderChips() {
        val row = findViewById<LinearLayout>(R.id.chipRow)
        row.removeAllViews()
        categories.forEach { cat ->
            val chip = TextView(this).apply {
                text = cat
                textSize = 13f
                setPadding(dp(14), dp(8), dp(14), dp(8))
                val active = cat == selected
                setTextColor(if (active) Color.WHITE else navy)
                background = roundedBg(if (active) navy else Color.WHITE, if (active) navy else grey)
                setOnClickListener {
                    selected = cat
                    renderChips()
                    renderCards()
                }
            }
            val lp = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT
            )
            lp.setMargins(dp(4), 0, dp(4), 0)
            row.addView(chip, lp)
        }
    }

    private fun renderCards() {
        val list = findViewById<LinearLayout>(R.id.cardList)
        list.removeAllViews()
        spots.filter { selected == "すべて" || it.category == selected }.forEach { spot ->
            val card = CardView(this).apply {
                radius = dp(12).toFloat()
                cardElevation = dp(2).toFloat()
                setCardBackgroundColor(Color.WHITE)
                setOnClickListener { showDetail(spot) }
            }
            val inner = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(dp(16), dp(14), dp(16), dp(14))
            }
            val titleRow = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
                gravity = Gravity.CENTER_VERTICAL
            }
            titleRow.addView(TextView(this).apply {
                text = spot.name
                textSize = 16f
                setTypeface(null, Typeface.BOLD)
                setTextColor(Color.BLACK)
            }, LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f))
            titleRow.addView(TextView(this).apply {
                text = spot.category
                textSize = 11f
                setTextColor(Color.WHITE)
                setPadding(dp(8), dp(3), dp(8), dp(3))
                background = roundedBg(navy, navy)
            })
            inner.addView(titleRow)
            inner.addView(TextView(this).apply {
                text = spot.area
                textSize = 12f
                setTextColor(Color.parseColor("#666666"))
                setPadding(0, dp(2), 0, dp(4))
            })
            inner.addView(TextView(this).apply {
                text = spot.summary
                textSize = 14f
                setTextColor(Color.parseColor("#333333"))
            })
            card.addView(inner)
            val lp = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT
            )
            lp.setMargins(dp(4), dp(6), dp(4), dp(6))
            list.addView(card, lp)
        }
    }

    private fun showDetail(spot: Spot) {
        val body = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(12), dp(20), dp(8))
        }
        body.addView(TextView(this).apply {
            text = spot.area + "|" + spot.category
            textSize = 12f
            setTextColor(Color.parseColor("#666666"))
            setPadding(0, 0, 0, dp(10))
        })
        body.addView(TextView(this).apply {
            text = spot.detail
            textSize = 14f
            setTextColor(Color.BLACK)
            setLineSpacing(0f, 1.25f)
        })
        body.addView(TextView(this).apply {
            text = "💡 " + spot.tip
            textSize = 13f
            setTextColor(navy)
            setPadding(dp(12), dp(10), dp(12), dp(10))
            background = roundedBg(beige, beige)
            val lp = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT
            )
            lp.setMargins(0, dp(14), 0, 0)
            layoutParams = lp
        })
        AlertDialog.Builder(this)
            .setTitle(spot.name)
            .setView(body)
            .setPositiveButton("閉じる", null)
            .show()
    }

    private fun roundedBg(fill: Int, stroke: Int) =
        android.graphics.drawable.GradientDrawable().apply {
            cornerRadius = dp(20).toFloat()
            setColor(fill)
            setStroke(dp(1), stroke)
        }

    private fun dp(v: Int): Int = (v * resources.displayMetrics.density).toInt()
}
