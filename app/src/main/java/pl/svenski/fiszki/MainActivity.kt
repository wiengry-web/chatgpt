package pl.svenski.fiszki

import android.os.Bundle
import android.speech.tts.TextToSpeech
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.random.Random

data class Word(val sv:String, val pl:String, val say:String, val group:String, val example:String = "")
private fun words(): List<Word> {
    val rows = listOf(
        // everyday
        arrayOf("Hej","Cześć","hej","Codzienny","Hej! Hur är läget?"),
        arrayOf("God morgon","Dzień dobry (rano)","gu mor-on","Codzienny"),
        arrayOf("God kväll","Dobry wieczór","gu kwel","Codzienny"),
        arrayOf("Tack så mycket","Dziękuję bardzo","tak so my-ket","Codzienny"),
        arrayOf("Varsågod","Proszę (podając coś)","war-szo-god","Codzienny"),
        arrayOf("Ursäkta","Przepraszam","ur-szek-ta","Codzienny"),
        arrayOf("Förlåt","Wybacz / przepraszam","fer-lot","Codzienny"),
        arrayOf("Hur mår du?","Jak się masz?","hyr mor dy","Codzienny"),
        arrayOf("Jag mår bra","Mam się dobrze","jag mor bra","Codzienny"),
        arrayOf("Vad heter du?","Jak się nazywasz?","wad he-ter dy","Codzienny"),
        arrayOf("Jag heter...","Nazywam się...","jag he-ter","Codzienny"),
        arrayOf("Var ligger...?","Gdzie znajduje się...?","war lig-er","Codzienny"),
        arrayOf("Hur mycket kostar det?","Ile to kosztuje?","hyr my-ket kos-tar de","Codzienny"),
        arrayOf("Jag förstår inte","Nie rozumiem","jag fer-sztor inte","Codzienny"),
        arrayOf("Kan du hjälpa mig?","Czy możesz mi pomóc?","kan dy jel-pa mej","Codzienny"),
        arrayOf("Jag skulle vilja...","Chciałbym / chciałabym...","jag skul-le wil-ja","Codzienny"),
        arrayOf("Det spelar ingen roll","To nie ma znaczenia","de spe-lar ingen rol","Codzienny"),
        arrayOf("Vi ses","Do zobaczenia","wi ses","Codzienny"),
        arrayOf("Ha en trevlig dag","Miłego dnia","ha en trew-lig dag","Codzienny"),
        arrayOf("Till vänster","W lewo","til wen-ster","Codzienny"),
        arrayOf("Till höger","W prawo","til her-jer","Codzienny"),
        arrayOf("Rakt fram","Prosto","rakt fram","Codzienny"),
        arrayOf("En arbetsplats","Miejsce pracy","en ar-bets-platss","Codzienny"),
        arrayOf("En kollega","Współpracownik","en ko-le-ga","Codzienny"),
        arrayOf("Ett möte","Spotkanie","et me-te","Codzienny"),
        arrayOf("En arbetsuppgift","Zadanie służbowe","en ar-bets-up-gift","Codzienny"),
        arrayOf("En deadline","Termin końcowy","en ded-lajn","Codzienny"),
        arrayOf("Att hinna","Zdążyć","at hin-na","Codzienny"),
        arrayOf("Att boka","Rezerwować","at bu-ka","Codzienny"),
        arrayOf("Att beställa","Zamawiać","at be-stel-la","Codzienny"),
        // engineering
        arrayOf("En ritning","Rysunek techniczny","en rit-ning","Inżynieria"),
        arrayOf("En sammanställningsritning","Rysunek złożeniowy","sam-man-stel-nings-rit-ning","Inżynieria"),
        arrayOf("En detaljritning","Rysunek wykonawczy detalu","de-talj-rit-ning","Inżynieria"),
        arrayOf("En konstruktion","Konstrukcja","en kon-struk-szun","Inżynieria"),
        arrayOf("En hållfasthet","Wytrzymałość materiałów","en hol-fast-het","Inżynieria"),
        arrayOf("En belastning","Obciążenie","en be-last-ning","Inżynieria"),
        arrayOf("En spänning","Naprężenie / napięcie","en spen-ning","Inżynieria"),
        arrayOf("En töjning","Odkształcenie względne","en tej-ning","Inżynieria"),
        arrayOf("En deformation","Odkształcenie","en de-for-ma-szun","Inżynieria"),
        arrayOf("En axel","Wał / oś","en ak-sel","Inżynieria"),
        arrayOf("Ett lager","Łożysko / magazyn","et la-ger","Inżynieria"),
        arrayOf("En kullager","Łożysko kulkowe","en kul-la-ger","Inżynieria"),
        arrayOf("En skruv","Śruba","en skryv","Inżynieria"),
        arrayOf("En mutter","Nakrętka","en my-ter","Inżynieria"),
        arrayOf("En bricka","Podkładka","en bri-ka","Inżynieria"),
        arrayOf("En svets","Spoina / spaw","en sweszt","Inżynieria"),
        arrayOf("Att svetsa","Spawać","at swes-ta","Inżynieria"),
        arrayOf("En fog","Złącze / spoina","en fug","Inżynieria"),
        arrayOf("En tolerans","Tolerancja wymiarowa","en to-le-rans","Inżynieria"),
        arrayOf("En ytjämnhet","Chropowatość powierzchni","en yt-jemn-het","Inżynieria"),
        arrayOf("En yta","Powierzchnia","en y-ta","Inżynieria"),
        arrayOf("En komponent","Komponent","en kom-po-nent","Inżynieria"),
        arrayOf("En montering","Montaż","en mon-te-ring","Inżynieria"),
        arrayOf("En demontering","Demontaż","en de-mon-te-ring","Inżynieria"),
        arrayOf("En underhållsplan","Plan konserwacji","en un-der-hols-plan","Inżynieria"),
        arrayOf("Ett flöde","Przepływ","et fle-de","Inżynieria"),
        arrayOf("Ett tryck","Ciśnienie","et tryk","Inżynieria"),
        arrayOf("En tryckgivare","Czujnik ciśnienia","en tryk-ji-wa-re","Inżynieria"),
        arrayOf("En temperaturgivare","Czujnik temperatury","en tem-pe-ra-tyr-ji-wa-re","Inżynieria"),
        arrayOf("En mätning","Pomiar","en met-ning","Inżynieria"),
        arrayOf("Ett mätinstrument","Przyrząd pomiarowy","et met-in-stru-ment","Inżynieria"),
        arrayOf("En ritningsrevision","Rewizja rysunku","en rit-nings-re-wi-szun","Inżynieria"),
        arrayOf("En kravspecifikation","Specyfikacja wymagań","en krav-spe-si-fi-ka-szun","Inżynieria"),
        arrayOf("En tillverkning","Produkcja / wytwarzanie","en til-werk-ning","Inżynieria"),
        arrayOf("En produktionslinje","Linia produkcyjna","en pro-duk-szuns-lin-je","Inżynieria"),
        arrayOf("En kvalitetssäkring","Zapewnienie jakości","en kwa-li-tets-se-kring","Inżynieria"),
        arrayOf("En avvikelse","Niezgodność / odchylenie","en aw-wi-kel-se","Inżynieria"),
        arrayOf("En felsökning","Diagnostyka usterek","en fel-sek-ning","Inżynieria"),
        arrayOf("En säkerhetsfaktor","Współczynnik bezpieczeństwa","en se-ker-hets-fak-tor","Inżynieria"),
        arrayOf("En materialutmattning","Zmęczenie materiału","en ma-te-ri-al-ut-mat-ning","Inżynieria"),
        arrayOf("En friktion","Tarcie","en frik-szun","Inżynieria"),
        // science
        arrayOf("En ekvation","Równanie","en e-kwa-szun","Ścisłe"),
        arrayOf("En variabel","Zmienna","en wa-ri-a-bel","Ścisłe"),
        arrayOf("En funktion","Funkcja","en funk-szun","Ścisłe"),
        arrayOf("En derivata","Pochodna","en de-ri-wa-ta","Ścisłe"),
        arrayOf("En integral","Całka","en in-te-gral","Ścisłe"),
        arrayOf("En sannolikhet","Prawdopodobieństwo","en san-no-lik-het","Ścisłe"),
        arrayOf("En kraft","Siła","en kraft","Ścisłe"),
        arrayOf("En hastighet","Prędkość","en has-tig-het","Ścisłe"),
        arrayOf("En acceleration","Przyspieszenie","en ak-se-le-ra-szun","Ścisłe"),
        arrayOf("En densitet","Gęstość","en den-si-tet","Ścisłe"),
        arrayOf("En massa","Masa","en mas-sa","Ścisłe"),
        arrayOf("En volym","Objętość","en wo-lym","Ścisłe"),
        arrayOf("En area","Pole powierzchni","en a-re-a","Ścisłe"),
        arrayOf("En omkrets","Obwód","en om-krets","Ścisłe"),
        arrayOf("En vinkel","Kąt","en wing-kel","Ścisłe"),
        arrayOf("En hypotenusa","Przeciwprostokątna","en hy-po-te-ny-sa","Ścisłe"),
        arrayOf("En medelvärde","Średnia wartość","en me-del-wer-de","Ścisłe"),
        arrayOf("En felmarginal","Margines błędu","en fel-mar-ji-nal","Ścisłe"),
        arrayOf("En mätosäkerhet","Niepewność pomiaru","en met-u-se-ker-het","Ścisłe"),
        arrayOf("En enhet","Jednostka","en en-het","Ścisłe"),
        arrayOf("En storhet","Wielkość fizyczna","en stor-het","Ścisłe"),
        arrayOf("En ledare","Przewodnik","en le-da-re","Ścisłe"),
        arrayOf("En resistans","Rezystancja","en re-zis-tans","Ścisłe"),
        arrayOf("En spänning","Napięcie elektryczne","en spen-ning","Ścisłe"),
        arrayOf("En ström","Prąd","en strom","Ścisłe"),
        arrayOf("En våglängd","Długość fali","en wog-lengd","Ścisłe"),
        arrayOf("En partikel","Cząstka","en par-ti-kel","Ścisłe"),
        arrayOf("En temperatur","Temperatura","en tem-pe-ra-tyr","Ścisłe"),
        arrayOf("En värmeledning","Przewodnictwo cieplne","en wer-me-led-ning","Ścisłe"),
        arrayOf("En energi","Energia","en e-ner-ji","Ścisłe"),
        // slang / spoken
        arrayOf("Fika","Przerwa na kawę i coś słodkiego","fi-ka","Potoczny"),
        arrayOf("Lugnt","Spokojnie / luz","lyngt","Potoczny"),
        arrayOf("Schysst","Spoko / w porządku","śyszt","Potoczny"),
        arrayOf("Fett!","Super! / ekstra!","fet","Potoczny"),
        arrayOf("Ingen fara","Nie ma sprawy","ing-en fa-ra","Potoczny"),
        arrayOf("Typ","Jakby / mniej więcej (wypełniacz)","typ","Potoczny"),
        arrayOf("Palla","Mieć siłę lub ochotę","pal-la","Potoczny"),
        arrayOf("Jobbigt","Męczące / uciążliwe","job-big(t)","Potoczny"),
        arrayOf("Vad nice!","Ale fajnie!","wad najs","Potoczny"),
        arrayOf("Det löser sig","Jakoś się ułoży","de le-ser sej","Potoczny"),
        arrayOf("Skitbra","Zajebiście dobrze (wulgarno-pot.)","śit-bra","Potoczny"),
        arrayOf("Snacka","Gadać / rozmawiać","snak-ka","Potoczny"),
        arrayOf("Orka","Mieć siłę / dawać radę","or-ka","Potoczny"),
        arrayOf("Japp","Jasne / tak","jap","Potoczny"),
        arrayOf("Nä","Nie (potocznie)","ne","Potoczny")
    )
    return rows.map { Word(it[0], it[1], it[2], it[3], if (it.size > 4) it[4] else "") }
}

class MainActivity : ComponentActivity() {
    private var tts: TextToSpeech? = null
    private var ready = false
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        tts = TextToSpeech(this) { status ->
            if (status == TextToSpeech.SUCCESS) {
                val r = tts?.setLanguage(Locale.forLanguageTag("sv-SE"))
                ready = r != TextToSpeech.LANG_MISSING_DATA && r != TextToSpeech.LANG_NOT_SUPPORTED
            }
        }
        val prefs = getSharedPreferences("svenska_v2", MODE_PRIVATE)
        setContent {
            MaterialTheme(colorScheme = darkColorScheme(
                primary = Color(0xFF8BD3C7), secondary = Color(0xFFFFD166),
                background = Color(0xFF101A22), surface = Color(0xFF1C2A35)
            )) {
                SvenskaApp(
                    speak = { if (ready) tts?.speak(it, TextToSpeech.QUEUE_FLUSH, null, "sv_word") },
                    prefs = prefs
                )
            }
        }
    }
    override fun onDestroy() { tts?.stop(); tts?.shutdown(); super.onDestroy() }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SvenskaApp(speak:(String)->Unit, prefs: android.content.SharedPreferences) {
    val deck = remember { words() }
    var tab by remember { mutableIntStateOf(0) }
    var category by remember { mutableStateOf("Wszystkie") }
    var cardIndex by remember { mutableIntStateOf(0) }
    var revealed by remember { mutableStateOf(false) }
    var knownIds by remember {
    mutableStateOf(
        prefs.getStringSet("known", mutableSetOf<String>())
            ?.toSet() ?: emptySet()
    )
    }
    var xp by remember { mutableIntStateOf(prefs.getInt("xp", 0)) }
    var streak by remember { mutableIntStateOf(prefs.getInt("streak", 0)) }
    var lastDay by remember { mutableStateOf(prefs.getString("last_day", "") ?: "") }
    var quizIndex by remember { mutableIntStateOf(0) }
    var quizAnswered by remember { mutableStateOf(false) }
    var quizCorrect by remember { mutableStateOf(false) }
    var quizScore by remember { mutableIntStateOf(0) }
    val today = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())
    val dueIds = deck.indices.filter { id ->
        prefs.getLong("due_$id", 0L) <= System.currentTimeMillis()
    }
    val filtered = deck.withIndex().filter { category == "Wszystkie" || it.value.group == category }
    val card = filtered.getOrNull(cardIndex % filtered.size.coerceAtLeast(1))?.value ?: deck.first()
    val cardId = filtered.getOrNull(cardIndex % filtered.size.coerceAtLeast(1))?.index ?: 0
    val progress = knownIds.size.toFloat() / deck.size.coerceAtLeast(1)
    val level = when { xp >= 1000 -> "Mistrz"; xp >= 500 -> "Ekspert"; xp >= 200 -> "Inżynier"; xp >= 50 -> "Uczeń"; else -> "Nowicjusz" }

    fun award(amount:Int) {
        xp += amount
        prefs.edit().putInt("xp", xp).apply()
        if (lastDay != today) {
            val y = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date(System.currentTimeMillis()-86400000L))
            streak = if (lastDay == y) streak + 1 else 1
            lastDay = today
            prefs.edit().putInt("streak", streak).putString("last_day", today).apply()
        }
    }
    fun markKnown() {
        knownIds = knownIds + cardId.toString()
        prefs.edit().putStringSet("known", knownIds).putLong("due_$cardId", System.currentTimeMillis()+3L*86400000L).apply()
        award(10)
        cardIndex = (cardIndex + 1) % filtered.size.coerceAtLeast(1)
        revealed = false
    }
    fun markAgain() {
        prefs.edit().putLong("due_$cardId", System.currentTimeMillis()+10L*60L*1000L).apply()
        cardIndex = (cardIndex + 1) % filtered.size.coerceAtLeast(1)
        revealed = false
    }

    Scaffold(
        topBar = { TopAppBar(
            title = { Column { Text("SVENSKI", fontWeight = FontWeight.Bold); Text("SZTOKHOLM • SPRÅKLABB", style = MaterialTheme.typography.labelSmall) } },
            actions = { Text("$xp XP", color = Color(0xFFFFD166), modifier = Modifier.padding(end=16.dp), fontWeight=FontWeight.Bold) }
        ) },
        bottomBar = { NavigationBar {
            NavigationBarItem(selected=tab==0,onClick={tab=0},icon={Icon(Icons.Default.Style,null)},label={Text("Nauka")})
            NavigationBarItem(selected=tab==1,onClick={tab=1},icon={Icon(Icons.Default.Quiz,null)},label={Text("Test")})
            NavigationBarItem(selected=tab==2,onClick={tab=2},icon={Icon(Icons.Default.EmojiEvents,null)},label={Text("Nagrody")})
            NavigationBarItem(selected=tab==3,onClick={tab=3},icon={Icon(Icons.Default.MenuBook,null)},label={Text("Słownik")})
        } }
    ) { padding ->
        Column(Modifier.fillMaxSize().padding(padding).padding(horizontal=16.dp, vertical=10.dp), verticalArrangement=Arrangement.spacedBy(12.dp)) {
            when(tab) {
                0 -> {
                    Row(verticalAlignment=Alignment.CenterVertically, horizontalArrangement=Arrangement.SpaceBetween, modifier=Modifier.fillMaxWidth()) {
                        Column {
                            Text("Dzień dobry! Hej!", style=MaterialTheme.typography.titleLarge, fontWeight=FontWeight.Bold)
                            Text("Seria nauki: $streak dni  •  Do powtórki: ${dueIds.size}", style=MaterialTheme.typography.bodySmall, color=Color.LightGray)
                        }
                        AssistChip(onClick={category="Wszystkie";cardIndex=0},label={Text("Cel: 10 min")},leadingIcon={Icon(Icons.Default.Bolt,null)})
                    }
                    Row(verticalAlignment=Alignment.CenterVertically) {
                        LinearProgressIndicator(progress={progress.coerceIn(0f,1f)}, modifier=Modifier.weight(1f).height(8.dp))
                        Spacer(Modifier.width(10.dp)); Text("${(progress*100).toInt()}%")
                    }
                    Text("${knownIds.size}/${deck.size} opanowanych • poziom: $level", style=MaterialTheme.typography.labelSmall)
                    Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement=Arrangement.spacedBy(6.dp)) {
                        listOf("Wszystkie","Codzienny","Inżynieria","Ścisłe","Potoczny").forEach { c ->
                            FilterChip(selected=category==c,onClick={category=c;cardIndex=0;revealed=false},label={Text(c)})
                        }
                    }
                    Card(Modifier.fillMaxWidth().weight(1f).clickable { revealed=!revealed }, shape=RoundedCornerShape(26.dp),
                        colors=CardDefaults.cardColors(containerColor=Color(0xFF243746))) {
                        Column(Modifier.fillMaxSize().padding(22.dp), horizontalAlignment=Alignment.CenterHorizontally, verticalArrangement=Arrangement.Center) {
                            Text(card.group.uppercase(), color=Color(0xFF8BD3C7), style=MaterialTheme.typography.labelLarge)
                            Spacer(Modifier.height(18.dp))
                            Text(card.sv, style=MaterialTheme.typography.headlineMedium, fontWeight=FontWeight.Bold)
                            Spacer(Modifier.height(12.dp))
                            if (revealed) {
                                HorizontalDivider()
                                Spacer(Modifier.height(14.dp))
                                Text(card.pl, style=MaterialTheme.typography.titleLarge)
                                Spacer(Modifier.height(8.dp))
                                Text("Wymowa orientacyjna: ${card.say}", color=Color(0xFFFFD166))
                                if(card.example.isNotBlank()) { Spacer(Modifier.height(8.dp)); Text("„${card.example}”", color=Color.LightGray) }
                            } else Text("Dotknij, aby odkryć tłumaczenie", color=Color.LightGray)
                            Spacer(Modifier.height(18.dp))
                            FilledTonalButton(onClick={speak(card.sv)}) { Icon(Icons.Default.VolumeUp,null); Spacer(Modifier.width(6.dp)); Text("Posłuchaj sv-SE") }
                        }
                    }
                    Text("Fiszka ${cardIndex+1} z ${filtered.size}", style=MaterialTheme.typography.labelSmall)
                    Row(horizontalArrangement=Arrangement.spacedBy(8.dp)) {
                        OutlinedButton(modifier=Modifier.weight(1f),onClick={markAgain()}) { Text("Powtórz") }
                        Button(modifier=Modifier.weight(1f),onClick={markKnown()}) { Text("Znam +10 XP ✓") }
                    }
                }
                1 -> {
                    Text("Szybki test", style=MaterialTheme.typography.headlineMedium, fontWeight=FontWeight.Bold)
                    Text("Wybierz poprawne polskie tłumaczenie. Każda poprawna odpowiedź daje 5 XP.")
                    val q = deck[(quizIndex*7+3)%deck.size]
                    val options = remember(quizIndex) {
                        (listOf(q.pl) + deck.shuffled().filter { it.pl != q.pl }.take(3).map { it.pl }).shuffled()
                    }
                    Card(Modifier.fillMaxWidth(), colors=CardDefaults.cardColors(containerColor=Color(0xFF243746))) {
                        Column(Modifier.padding(20.dp), verticalArrangement=Arrangement.spacedBy(12.dp)) {
                            Text("Jak przetłumaczysz:", color=Color(0xFF8BD3C7))
                            Text(q.sv, style=MaterialTheme.typography.headlineMedium, fontWeight=FontWeight.Bold)
                            IconButton(onClick={speak(q.sv)}) { Icon(Icons.Default.VolumeUp,"Odsłuchaj") }
                        }
                    }
                    options.forEach { option ->
                        OutlinedButton(modifier=Modifier.fillMaxWidth(),onClick={
                            if(!quizAnswered) {
                                quizCorrect = option == q.pl
                                quizAnswered = true
                                if(quizCorrect) { quizScore++; award(5) }
                            }
                        }, enabled=!quizAnswered) { Text(option) }
                    }
                    if(quizAnswered) {
                        Text(if(quizCorrect) "Rätt! Dobrze! +5 XP" else "Nie tym razem. Poprawna odpowiedź: ${q.pl}",
                            color=if(quizCorrect) Color(0xFF8BD3C7) else Color(0xFFFFD166))
                        Button(onClick={quizIndex++;quizAnswered=false}) { Text("Następne pytanie") }
                    }
                    Text("Wynik tej sesji: $quizScore poprawnych", color=Color.LightGray)
                }
                2 -> {
                    Text("Osiągnięcia i nagrody", style=MaterialTheme.typography.headlineMedium, fontWeight=FontWeight.Bold)
                    Card { Column(Modifier.padding(18.dp), verticalArrangement=Arrangement.spacedBy(8.dp)) {
                        Text("🏅 $level", style=MaterialTheme.typography.titleLarge)
                        Text("$xp punktów doświadczenia")
                        Text("🔥 Seria: $streak dni")
                        LinearProgressIndicator(progress={(xp%200)/200f}, modifier=Modifier.fillMaxWidth())
                        Text("Następny poziom: ${200-(xp%200)} XP", style=MaterialTheme.typography.labelSmall)
                    } }
                    val achievements = listOf(
                        Triple("🌱 Pierwsze kroki","Opanuj 5 fiszek",knownIds.size>=5),
                        Triple("🧰 Technik","Opanuj 20 fiszek",knownIds.size>=20),
                        Triple("📐 Ścisły umysł","Opanuj 10 terminów nauk ścisłych",deck.withIndex().count{it.value.group=="Ścisłe" && knownIds.contains(it.index.toString())}>=10),
                        Triple("🏗️ Inżynier","Opanuj 20 terminów technicznych",deck.withIndex().count{it.value.group=="Inżynieria" && knownIds.contains(it.index.toString())}>=20),
                        Triple("🔥 Tydzień regularności","Ucz się 7 dni z rzędu",streak>=7),
                        Triple("👑 Kolekcjoner","Opanuj wszystkie fiszki",knownIds.size>=deck.size)
                    )
                    LazyColumn(verticalArrangement=Arrangement.spacedBy(6.dp)) {
                        items(achievements) { (name,desc,done) ->
                            ListItem(headlineContent={Text(name)},supportingContent={Text(desc)},
                                trailingContent={Text(if(done) "ODBLOKOWANO ✓" else "W TOKU",color=if(done) Color(0xFF8BD3C7) else Color.Gray)})
                            HorizontalDivider()
                        }
                    }
                }
                else -> {
                    Text("Słownik tematyczny", style=MaterialTheme.typography.headlineMedium, fontWeight=FontWeight.Bold)
                    Text("${deck.size} haseł • szwedzki używany w Szwecji", color=Color.LightGray)
                    LazyColumn(verticalArrangement=Arrangement.spacedBy(6.dp)) {
                        items(deck) { w ->
                            Card {
                                Row(Modifier.fillMaxWidth().padding(12.dp),verticalAlignment=Alignment.CenterVertically) {
                                    Column(Modifier.weight(1f)) {
                                        Text(w.sv,fontWeight=FontWeight.Bold)
                                        Text(w.pl)
                                        Text("${w.group} • /${w.say}/ (zapis orientacyjny)",style=MaterialTheme.typography.labelSmall,color=Color(0xFFFFD166))
                                    }
                                    IconButton(onClick={speak(w.sv)}) { Icon(Icons.Default.VolumeUp,"Odsłuchaj") }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
