---
title: Sporočila in kanali
parent: Uporabniški priročnik
nav_order: 3
last_updated: 2026-12-30
description: Send and receive messages, manage channels, configure encryption, search conversations, and use quick chat, reactions, and message actions.
aliases:
  - channels
  - direct-messages
  - messaging
  - conversations
---

# Sporočila in kanali

MT_SW podpira dva načina komunikacije: **oddajanje po kanalih** in **neposredna sporočila**.

## Kanali

Kanali so skupne komunikacijske skupine. Vsa vozlišča, nastavljena z istim ključem kanala, lahko berejo in pošiljajo sporočila v tem kanalu.

### Privzeti kanal

Vsako vozlišče mesh ima privzeti kanal **LongFast**. Šifriran je z znanim privzetim ključem, zato ga lahko bere vsak na isti prednastavitvi.

### Varnost kanala

Vsak kanal ima ikono ključavnice, ki kaže, kako dobro je zaščiten. Tapnite ikono, da v aplikaciji vidite isto razlago.

| Ikona | Kaj pomeni |
|------|---------------|
| Zelena zaprta ključavnica | Kanal je varno šifriran, s 128-bitnim ali 256-bitnim ključem AES. |
| Rumena odprta ključavnica | Kanal ni varno šifriran — nima nobenega ključa ali uporablja znan enobajtni ključ — in ne prenaša natančnega položaja. |
| Rdeča odprta ključavnica | Ni varno šifriran, kanal pa prenaša natančne podatke o položaju. |
| Rdeča odprta ključavnica z opozorilno značko | Ni varno šifriran, prenaša natančne podatke o položaju in te podatke po MQTT pošilja v internet. |

Sama dolžina ključa ne spremeni ikone: 128-bitni in 256-bitni ključ prikazujeta enako zeleno ključavnico.

> 🔒 **Varnost:** Za zasebno komunikacijo vedno nastavite edinstven PSK. Privzeti kanal je namenoma odprt, da se novi uporabniki lahko seznanijo z mrežo — za vse občutljivo pa ustvarite ločen šifriran kanal.

### Dodajanje kanala

1. Povežite se z vozliščem. Vrstica **Kanali** ostane zatemnjena, dokler aplikacija nima povezave — glejte [Povezave](connections).
2. Pojdite v **Nastavitve**, nato tapnite **Kanali** pod **Konfiguracija**.
3. Tapnite gumb **+**, da dodate kanal. Urejevalnik se odpre na novem vnosu.
4. Nastavite ime kanala in **PSK** ter izberite, ali kanal uporablja uplink in downlink MQTT. Ko poimenujete nov kanal, aplikacija zanj ustvari nov 256-bitni ključ; ikona za osvežitev poleg **PSK** ustvari novega.
5. Tapnite **Shrani**, da zaprete urejevalnik. Sprememba je še vedno samo v vašem telefonu.
6. Tapnite **Pošlji** na dnu seznama kanalov, da spremembe zapišete v vozlišče. **Prekliči** ali zapustitev zaslona brez tapa na **Pošlji** jih zavrže.
7. Po želji delite kanale z ljudmi, ki potrebujejo dostop — glejte [Deljenje in uvoz kanalov](#deljenje-in-uvoz-kanalov).

Tap na obstoječi kanal odpre isti urejevalnik, kjer lahko spremenite ime, PSK, uplink in downlink MQTT ter natančnost položaja. Pri kanalu, ki ni varno šifriran, je **Natančna lokacija** onemogočena, drsnik natančnosti pa se ustavi pri 15 bitih. Pri programski opremi 2.7.13 ali novejši urejevalnik ima tudi **Utišaj na radiu** za vaše vozlišče in prek oddaljenega skrbništva. Utiša zvočne, LED in zaslonske opozorila kanala na radiu ter njegova obvestila v vseh aplikacijah, povezanih z njim, razen kritičnega opozorila ali sporočila, ki vas omenja. Sporočilo z znakom zvonca še vedno sproži opozorila zvonca na radiu, če so ta vklopljena. Na zavihku **Sporočila** tak kanal prikazuje ikono utišanja, njegovo pogovorno okno **Utišaj obvestila** pa pove, da je na radiu utišan. Skupna koda kanala utišanja nikoli ne prenese, uvoz pa ohrani utišanja, ki jih je aplikacija nazadnje prebrala z vašega vozlišča. Vsaka sprememba na tem zaslonu — dodajanje, urejanje, brisanje ali vlečenje kanala v nov vrstni red — na enak način čaka na **Pošlji**.

### Deljenje in uvoz kanalov

Na zaslonu **Kanali** tapnite **Deli kanale**, da prikažete QR kodo in povezavo za kanale na vašem vozlišču. Na Androidu deljenje povezave priloži tudi QR kodo kot sliko. Na namizju **Shrani QR kodo** shrani kodo kot PNG, tako kot v brskalniku, ki ne more deliti besedila. Preden jo oddate, izberite, kaj naj koda naredi na vozlišču druge osebe:

- **Zamenjaj** prepiše vse kanale na njihovem vozlišču z vašimi in uporabi vaše nastavitve LoRa.
- **Dodaj** ohrani njihove kanale in nastavitve LoRa ter dodane vaše.

Na telefonu Android z Bluetooth **Natisni nalepko** v tem pogovornem oknu natisne kodo kot nalepko kanala na tiskalniku nalepk Niimbot D110 ali B1, enako kot se [stik natisne kot ime značke](nodes#tiskanje-imenske-značke). Nalepka navaja prvi kanal, njegovo regijo in prednastavitev ter pove, ali skeniranje doda kanale ali jih zamenja. Niz kanalov, katerega QR koda je za branje z nalepke pregosta, se ne natisne; za tisk delite manj kanalov.

Za sprejem tujih kanalov uporabite gumb za uvoz na istem zaslonu: **Skeniraj QR kodo deljenih kanalov**, **Vnesi URL deljenih kanalov** ali, na telefonu z NFC, **Skeniraj deljene kanale NFC**. Pogovorno okno **Uvozi kanale** našteje prihajajoče kanale. Koda, narejena z **Zamenjaj**, se odpre z izbranim **Zamenjaj**, koda, narejena z **Dodaj**, pa ponudi samo **Dodaj**. Kontrola **Zamenjaj** in **Dodaj** samo izbere način: na vašem vozlišču se nič ne spremeni, dokler ne tapnete **Zamenjaj kanale** ali **Dodaj kanale**. Kanal, ki posreduje sporočila v MQTT ali iz njega ali deli vašo lokacijo, to pove v svoji vrstici.

- **Zamenjaj** odstrani kanale na vašem vozlišču, nato našteje vsako nastavitev LoRa, ki se bo spremenila. Spremembe pošiljanja in sprejemanja, na primer izklop oddajanja, so najprej v svoji skupini.
- **Dodaj** ohrani kanale in nastavitve LoRa vašega vozlišča, omogoča izbiro prihajajočih kanalov, ki jih želite, in prikaže, koliko kanalnih mest je zasedenih. Če izbor ne gre v prostor, vrstica pove, koliko novih kanalov je treba odkljukati. Samo kadar je vaše vozlišče polno, lahko odkljukate kanal, ki je že na njem, da naredite prostor; rdeča vrstica nato pove, koliko vaših kanalov bo odstranjenih. Prihajajoči kanal z istim imenom kot eden od vaših, a z drugačnim ključem, je označen v svoji vrstici.

Naslov ter gumba **Prekliči** in potrditve ostanejo vidni, medtem ko se seznam pomika. Če uvoz ne uspe, na primer zato, ker se je vozlišče odklopilo, sporočilo to pove in ponudi gumb **Poskusi znova**. Dokler aplikacija ne prebere kanalov vašega vozlišča, pogovorno okno to pove in nobenega potrditvenega gumba ni mogoče tapniti.

Povezava do kanala, deljena v MT_SW iz druge aplikacije, sama po sebi odpre isto pogovorno okno **Uvozi kanale**. Vsako drugo deljeno besedilo se odpre kot sporočilo za pošiljanje.

### Arhivirani kanali

Pogovor pripada kanalu, na katerem je potekal, ne mestu, ki ga je ta kanal zasedal. Ko kanal zapusti vaše vozlišče — skenirate drugo QR kodo kanala, zamenjate ključ kanala ali spremenite prednastavitev modema —, se njegov pogovor **arhivira**, ne izbriše in ne združi s tem, kar zasede to mesto.

Arhiviran pogovor:

- ostane na seznamu **Kanali** pod imenom, ki ga je kanal imel, pod kanali na vašem vozlišču, označen z ikono zgodovine;
- ohrani celotno zgodovino sporočil, po kateri je mogoče iskati kot običajno;
- je samo za branje — ne morete poslati, odgovoriti ali se odzvati, ker kanal ni več na vozlišču, da bi po njem pošiljali, in ni ponujen kot cilj za deljenje;
- se samodejno vrne, če znova dodate prav ta kanal, pri čemer njegova sporočila vrnete v živi mesto.

Sprememba prednastavitve modema prav tako arhivira kanal: prednastavitev je del identitete privzetega kanala, zato sta **LongFast** in **MediumFast** različna kanala, čeprav se ime in ključ nista spremenila. Sama sprememba regije ničesar ne arhivira.

Za trajno odstranitev arhiviranega pogovora ga potegnite v levo na seznamu pogovorov ali pridržite dotik in ga izbrišite iz vrstice dejanj.

## Neposredna sporočila

Neposredna sporočila (DM) gredo enemu določenemu vozlišču. Ko imata obe vozlišči javne ključe drug drugega, vaše vozlišče sporočilo šifrira z javnim ključem drugega vozlišča, zato ga nihče drug v mreži ne more brati — niti vozlišča, ki delijo vaš kanal. Licencirano (ham) vozlišče nikoli ne šifrira: njegova neposredna sporočila gredo nešifrirana, bere jih lahko vsakdo v dosegu, sprejme pa jih samo licencirano vozlišče.

Če vaše vozlišče ni licencirano, mora najprej imeti javni ključ drugega vozlišča, preden lahko pošlje neposredno sporočilo. Ključi potujejo znotraj informacij o vozlišču, ki jih vozlišča občasno oddajajo, zato ključ ponavadi pride sam, ko ste nekaj slišali od tistega vozlišča. Dokler ne pride, vozlišče, ki ima svoj par ključev — privzeto —, pošiljanje zavrne, namesto da bi se vrnilo na šifriranje kanala, sporočilo pa kaže **Ključ prejemnika ni na voljo**.

Pogovor z javnim ključem ima v zgornji vrstici ikono šifriranja. Zelena zaprta ključavnica pomeni, da je neposredno sporočilo zaščiteno z javnim šifriranjem; rdeč prečrtan ključ pomeni, da se je javni ključ vozlišča spremenil in ne ustreza več tistemu, ki ga je vaše vozlišče shranilo. Tapnite ikono za podrobnosti. Ta ikona opisuje šifriranje pogovora, zato ohrani ključavnice pri vsaki različici programske opreme in ne prikazuje značk podpisano ali preverjeno s seznama vozlišč. Odgovor, ki prispe šifriran s ključem kanala namesto z javnim šifriranjem, ostane v istem pogovoru in ima ob podatkih o signalu rumeno odprto ključavnico; kdor ima ključ kanala, ga lahko bere. Pridržite sporočilo za podrobnosti.

### Pošiljanje neposrednega sporočila

1. Odprite zavihek **Sporočila** in izberite pogovor ali pridržite dotik vozlišča na seznamu vozlišč ter izberite **Sporočilo**.
2. Napišite sporočilo in tapnite **Pošlji**.

Na fizični tipkovnici Enter pošlje sporočilo, Shift+Enter pa začne novo vrstico. Tipka Enter na zaslonski tipkovnici vedno začne novo vrstico.

### Upravljanje seznama pogovorov

Zavihek **Sporočila** navaja vaše pogovore. Vsaka vrstica pokaže, kar potrebujete na prvi pogled, in lahko nanjo takoj ukrepate:

- **Neposlani osnutki ostanejo.** Vpišite v pogovor in odidite brez pošiljanja, besedilo bo še tam, ko se vrnete. Vrstica ga prikaže kot `Draft: …` namesto zadnjega sporočila — neposlani osnutek je tisto, na kar vrstica čaka *vas*.
- **Značka neprebranih.** Število sedi na vrstici, dokler ne odprete pogovora.
- **Povlecite v desno za utišanje** (ponovno povlecite za vklop obvestil) in **povlecite v levo za brisanje**. Potezo utišanja velja, dokler ga ne prekličete. Brisanje najprej vpraša; utišanje prikaže vrstico **Razveljavi**. Ta utišanja so telefonova; kanal, utišan na radiu, ostane utišan, dokler ne izklopite **Utišaj na radiu** v [urejevalniku kanalov](#dodajanje-kanala).
- **Pridržite dotik za izbiro** enega ali več pogovorov, nato z vrstico dejanj **Pripni**, **Označi kot neprebrano**, utišajte ali izbrišite skupaj. Gumb za utišanje v vrstici dejanj odpre **Utišaj obvestila**, kjer izberete **8 ur**, **1 teden** ali **Vedno**, ali **Vklopi obvestila**. Ko so vsi izbrani pogovori že pripeti, se **Pripni** spremeni v **Odpni**. Pripeti pogovori imajo oznako pripetja in se dvignejo na vrh **svojega** razdelka.
- **Ikona (i) na vrhu seznama** odpre kratek vodič: kaj naredijo tap, pridržanje dotika in poteza, kako utišati in kaj pomenijo oznake dostave.
- **Dolžine utišanja so povsod enake:** 1 ura, 24 ur, 2 dni, 1 teden, 2 tedna, 1 mesec ali vedno (zasebni klepeti, kanali in naprava v kanalu). Starejša utišanja za 8 ur delujejo, dokler ne potečejo. Utišana sporočila se še vedno shranijo; izključeni so samo obvestila in zvok.
- **Seznam je razdeljen na Kanale in Neposredna sporočila**, vsak z zložljivo glavo in vsak urejen neodvisno — tako se pripeto neposredno sporočilo dvigne znotraj svojega razdelka, ne nad kanali.

### Mehurčki pogovorov

Na Androidu 11 in novejšem se obvestilo o sporočilu lahko odpre kot lebdeči **mehurček**, ki ostane nad vsem, kar počnete. Tapnite ikono mehurčka na obvestilu, da pogovor povzdignete; Android si izbiro zapomni za vsak pogovor, sistemske nastavitve mehurčkov pa določajo, ali so sploh ponujeni.

### Stanja sporočila

Oznaka stanja se prikaže pod **vašimi lastnimi** odhodnimi sporočili samo (dohodna sporočila drugih ne kažejo oznake stanja):

| Stanje | Pomen |
|-------|---------|
| Pošilja se... | V čakalni vrsti ali že predano vašemu vozlišču, še ni razrešeno. Obe fazi imata to besedilo, ikona in barva pa se spreminjata — rumeni oblak za nalaganje med čakanjem, modra puščica, ko ga ima vaše vozlišče |
| Dostavljeno prejemniku | Za neposredno sporočilo je prišla potrditev |
| Dostavljeno prejemniku · dokazano | Najmočnejša potrditev. Potrditev je nosila dokaz, ki ga je lahko ustvaril samo prejemnik. Potrebuje programsko opremo 2.8.1 ali novejšo |
| Dokaz dostave ni uspel | Nekaj je potrdilo sporočilo brez ključa, ki ga ima samo prejemnik, zato potrditev ne kaže, da ga je prejemnik prejel |
| Dostavljeno mreži | Pri oddaji po kanalu je sporočilo prispelo v mrežo (oddaje nimajo potrditve za posameznega prejemnika) |
| Posredovano, prejemnik ni potrdil | Pri neposrednem sporočilu, prikazano v opozorilni barvi — sporočilo je bilo posredovano, potrditev pa še ni prišla |
| Usmerjanje prek verige SF++… | Verižni sistem Store & Forward Plus Plus ga usmerja ali začasno hrani |
| Potrjeno na verigi SF++ | Dostava potrjena prek verige SF++ |
| Napaka | Dostava ni uspela — tapnite stanje za določen razlog (glejte [Napake dostave](#napake-dostave)) |

Tapnite stanje pod katerim koli sporočilom, ki ste ga poslali, da odprete podrobnosti dostave. Za neuspelo sporočilo ali neposredno sporočilo, označeno z **Posredovano, prejemnik ni potrdil**, izberite **Pošlji znova**, da ga pošljete še enkrat. Sporočilo ohrani svoje mesto v pogovoru, njegovo stanje pa se začne znova. **Pošlji znova** ni ponujeno pri **Neskladje kanala/ključa** ali **Sporočilo je preveliko za pošiljanje**, ki drugega poskusa ne moreta popraviti, in ne v arhiviranem pogovoru.

Isto pogovorno okno navede posredniško vozlišče: pri kanalskem sporočilu vozlišče, ki ga je posredovalo, pri neposrednem sporočilu pa vozlišče, ki je potrditev posredovalo nazaj, na primer **Potrditev posredoval Ridge (0x5A)**. Paket nosi samo zadnji bajt ID-ja vozlišča posrednika, zato je ime najboljši zadetek aplikacije med vozlišči, ki jih pozna, in je lahko napačno. Vrstice ni, kadar posrednik ni bil zabeležen, kadar je potrditev prišla naravnost od prejemnika ali kadar je vaše vozlišče dobilo sporočilo prek MQTT. Potrditev, ki je prečkala most MQTT in nato prek LoRa dosegla vaše vozlišče, navede svoj zadnji posrednik LoRa, če vaše vozlišče uporablja programsko opremo 2.7.5 ali novejšo.

### Napake dostave

Ko sporočilo ni dostavljeno, indikator napake pokaže, kaj je šlo narobe:

| Napaka | Pomen | Kaj storiti |
|-------|---------|------------|
| Ni poti | Do cilja vozlišča ni poti | Prejemnik je morda brez povezave ali zunaj dosega mreže. Poskusite pozneje ali se približajte. |
| Ni radijskega vmesnika | Za pošiljanje ni na voljo radijskega vmesnika | Preverite, ali je vaše vozlišče povezano in na voljo. |
| Dostava v mrežo ni uspela | Poskusi so porabljeni. Ista oznaka zajema tri vzroke — posrednik zavrne (NAK), navaden časovni zamik in porabljene ponovne prenose. Sporočilo, ki ga je posrednik že potrdil, ohrani **Dostavljeno mreži** ali **Posredovano, prejemnik ni potrdil**, ko se ponovni prenosi porabijo | Približajte se, izboljšajte signal ali počakajte, da se razmere izboljšajo. Tapnite napako za točen vzrok. |
| Omejitev hitrosti | Mreža vas omejuje, ker pošiljate prehitro | Počakajte, preden znova pošljete. |
| Ni pooblastila | Cilj je zavrnil zahtevo | Preverite, ali imate pravi kanal in ključe za to vozlišče. |
| Prejemnik potrebuje vaš ključ | Šifriranje neposrednega sporočila ni bilo mogoče dokončati, ker drugo vozlišče še nima vašega javnega ključa | Izmenjajte informacije o vozlišču — ključ potuje z njimi. Pogosto pri prvem neposrednem sporočilu novemu stiku. |
| Ključ prejemnika ni na voljo | Nimate javnega ključa prejemnika | Počakajte, da prispejo informacije o njegovem vozlišču, ali ga prosite, naj jih oddaja. |
| Šifriranega sporočila ni bilo mogoče poslati | Šifriranje za to neposredno sporočilo ni uspelo | Preverite, ali sta si obe vozlišči izmenjali ključe in imata združljivo programsko opremo. |
| Skrbniška seja je potekla | Seja oddaljenega skrbništva je potekla | Znova odprite nastavitve oddaljenega vozlišča, da začnete novo sejo. |
| Skrbniški ključ ni pooblaščen | Ciljno vozlišče ne sprejme vašega skrbniškega ključa | Preverite, ali se skrbniški ključ ujema na obeh vozliščih. |
| Neskladje kanala/ključa | Cilj kanal/ključ se ne ujema | Preverite, ali obe vozlišči delita isti kanal in PSK. |
| Sporočilo je preveliko za pošiljanje | Sporočilo presega največjo velikost tovora | Skrajšajte sporočilo in poskusite znova. |
| Ni odziva aplikacije | Aplikacija ali vtičnik se na zahtevo ni odzval | Poskusite znova ali preverite stanje ciljne aplikacije ali modula. |
| Omejitev delovnega cikla | Dosežena je regionalna omejitev oddajnega časa | Počakajte, da se okno delovnega cikla ponastavi. |
| Neveljavna zahteva | Napačna ali neveljavna zahteva | Če težava ostane, poskusite znova po posodobitvi ali ponovnem zagonu aplikacije. |

> 💡 **Nasvet:** Večina napak pri dostavi se sama razreši. Če je vozlišče občasno dosegljivo, bo mreža poskusila znova. Pri stalnih napakah **Ni poti** preverite, ali so vmesni usmerjevalniki (Router) na spletu.

## Funkcije sporočil

### Hitri klepet

Vnaprej nastavljena sporočila za hitro komunikacijo, uporabna, kadar tipkanje ni praktično (rokavice, majhen zaslon, nujnost):

- Vrstica hitrega klepeta je skrita, dokler je ne vklopite. Odprite pogovor, tapnite meni s tremi pikami v zgornji vrstici in nato tapnite **Pokaži meni hitrega klepeta**. **Skrij meni hitrega klepeta** vrstico spet odloži.
- Vrstica ima en vgrajen vnos, zvonec 🔔 za opozorilo. Doda sporočilo opozorila, ki vsebuje znak zvonca; odjemalci, ki to podpirajo, ga označijo kot opozorilo. Vsak drug gumb v vrstici ste ustvarili sami.
- Lastne vnose dodajate, urejate, premikate in brišete iz istega menija s tremi pikami — tapnite **Možnosti hitrega klepeta**.

![Možnost hitrega klepeta](../../assets/screenshots/messages_quick_chat.png)

Vsak vnos hitrega klepeta ima **Ime** — oznako gumba, omejeno na pet znakov, vedno z velikimi črkami in samodejno izpolnjeno iz besedila sporočila — ter **Sporočilo**, ki ga nosi. Stikalo določa, kaj naredi tap na gumb. Nov vnos začne z **Takoj pošlji**, tako tap pošlje sporočilo takoj; če stikalo izklopite, se oznaka spremeni v **Dodaj k sporočilu**, kar da besedilo v polje za vnos, da ga prej uredite.

![Novo pogovorno okno hitrega klepeta z imenom, sporočilom in preklopnikom za takojšnje pošiljanje](../../assets/screenshots/messages_edit_quick_chat.png)

### Iskanje sporočil

Iskanje zajema celotno zgodovino katerega koli pogovora z zaslona klepeta:

1. Odprite pogovor (kanal ali neposredno sporočilo).
2. Tapnite **ikono iskanja** v zgornji vrstici.
3. Pišite v polje **Iskanje sporočil…**. Iskanje teče sproti, medtem ko tipkate, po vseh shranjenih sporočilih v tem pogovoru.
4. Uporabite števec rezultatov **N / M** in **puščici naprej/nazaj**, da skočite med zadetki, ki so označeni v pogovoru.

![Vrstica iskanja sporočil s števcem rezultatov in puščicama naprej in nazaj](../../assets/screenshots/messages_search_bar.png)

Iskanje ostane v pogovoru, iz katerega ste ga odprli, in ne seže do drugih kanalov ali stikov. Išče po sporočilih, shranjenih v vašem telefonu, zato deluje tudi brez povezave.

### Filter sporočil

Meni s tremi pikami v pogovoru vodi tudi do filtra sporočil, ki skrije sporočila z besedami, ki jih navedete. **Filter sporočil** odpre njegove nastavitve, **Pokaži N filtriranih** pokaže, kaj je skril v tem pogovoru, **Onemogoči filter tukaj** pa ga izklopi samo za ta pogovor. Seznam besed poiščite v [Nastavitve — moduli in skrbništvo](settings-module-admin).

### Mehurčki sporočil

Sporočila so prikazana kot klepetalni mehurčki — poslana na desni, prejeta na levi. Vsak mehurček prikazuje pošiljatelja, čas in stanje dostave. Sporočila z odgovori vključujejo citirani predogled izvirnega sporočila nad odgovorom.

### Oblikovanje besedila

Sporočila podpirajo lahek vrstični **Markdown**. Prejeta sporočila prikažejo slog brez sintaksnih znakov:

| Vrsta | Sintaksa | Prikaz |
|------|------------|--------|
| Krepko | `**bold**` | **krepko** |
| Ležeče | `*italic*` | *ležeče* |
| Prečrtano | `~~strike~~` | ~~prečrtano~~ |
| Vrstična koda | `` `code` `` | enakomerna pisava `code` |
| Povezava | `[label](https://example.com)` | klikljiva **oznaka** |

Ko pišete, se v polje postavite in vpišite vsaj tri znake, da se pod vnosom prikaže **orodna vrstica oblikovanja**. Označite besedilo in tapnite slog, da ga ovijete (ponovni tap ga odstrani); brez označbe slog vstavi prazen par z kazalcem med oznakama. Gumb povezave odpre pogovorno okno za vnos naslova URL. Medtem ko tipkate, polje prikazuje oblikovano besedilo, sporočilo, ki ga pošljete, pa še vedno vsebuje znake Markdown.

Oblikovanje gre na mrežo kot dobesedni znaki, enaki bajti, kot jih pošilja odjemalec za Apple. Odjemalci, ki Markdowna ne podpirajo (starejše aplikacije, navadni odjemalci programske opreme), prikažejo surove znake `**`/`~~`. Naslovi URL, e-poštni naslovi in telefonske številke se samodejno povežejo, ne glede na to, ali uporabljate Markdown.

### Omembe

Med sestavljanjem vtipkajte `@`, da omenite vozlišče — izbirnik med tipkanjem predlaga ustrezne stike. V prejetem sporočilu je omemba prikazana kot označen čip z imenom vozlišča; tapnite ga, da takoj skočite na stran podrobnosti tega vozlišča.

### Odzivi

Na sporočila se odzovite z emotikoni:
- **Pridržite dotik** sporočila — ali se ga dvakrat dotaknite — da nad mehurčkom dvignete vrstico hitrega odziva. Odprtje vrstice ne pošlje ničesar.
- Vrstica se bere od leve: **Več dejanj s sporočilom** (tri pike), **Več odzivov** (dodaj), nato vaši najbolj uporabljeni emotikoni, najbolj uporabljeni tik ob gumbu za dodajanje.
- Tapnite emotikon v vrstici, da ga pošljete; tapnite **Več odzivov**, da odprete celoten izbirnik, ali kjerkoli zunaj vrstice, da jo zavrnete, ne da bi kaj poslali. Odziv je pravi paket mreže, zato odide šele, ko izberete emotikon.
- Odzivi se prikažejo pod mehurčkom sporočila
- Na isto sporočilo se lahko odzove več uporabnikov
- Odzovete se lahko na svoja sporočila ali na sporočila drugih
- Pritisnite in pridržite značko odziva, da odprete isto vrstico
- Tapnite značko odziva, da vidite, kdo se je odzval. Prejeti odziv imenuje vozlišče, ki ga je posredovalo, podrobnosti dostave vašega odziva pa ga imenujejo na enak način kot poslano sporočilo.

![Značke emotikonskih odzivov pod sporočilom](../../assets/screenshots/messages_reaction.png)

Odzivi porabijo manj pasovne širine mreže kot polna besedilna sporočila.

### Odgovarjanje

**Potegnite sporočilo v desno**, da mu odgovorite — sestavljalnik se odpre s tem sporočilom citiranim. Če potegnete čez prag za odgovor, se dejanje sproži; če spustite prej, se vrne nazaj in nič se ne pošlje. Odgovor je tudi v listu dejanj, do katerega pridete s pridržanim dotikom in tapom na **Več dejanj s sporočilom**.

### Ločila dni

Sporočila so razvrščena po dnevih. Ločilo nad prvim sporočilom vsakega dneva prebere **Danes** ali **Včeraj** za dva najnovejša dneva, za starejše pa sam datum.

### Skok na najnovejše

Če se pomikate nazaj skozi pogovor, se pojavi kontrola za skok na najnovejše. Ko sporočila prispejo, medtem ko ste pomaknjeni navzgor, imenuje zadnjega pošiljatelja in doda število drugih neprebranih sporočil. To število so sporočila, ne osebe — pet neprebranih od ene osebe se prikaže kot njeno ime **+4**.

### Dejanja s sporočilom

Pridržite dotik ali se dvakrat dotaknite sporočila, da odprete vrstico hitrega odziva, nato tapnite **Več dejanj s sporočilom** (ikona s pikami na tej vrstici), da odprete list dejanj. Vrsta emotikonov teče čez vrh lista — tam so odzivi. Pod njo se pojavi **Podpisano · preverjeno**, kadar je vaše vozlišče preverilo podpis sporočila z ključem pošiljatelja, ter **Dostava dokazana**, **Dokaz dostave ni uspel** ali **Dokaz dostave ni preverjen**, kadar je potrditev vašega sporočila nosila dokaz dostave. Nato sledita časovna oznaka in stanje dostave sporočila ter pri prejetem sporočilu vozlišče, ki vam ga je posredovalo, na primer **Posredoval Ridge (0x5A)**. Brez posrednika se ne prikaže pri sporočilu, ki ga je neposredno slišal pošiljatelj, ali pri tistem, ki ga je vaše vozlišče dobilo prek MQTT. Sporočilo, ki je prečkalo most MQTT in nato prek LoRa dosegla vaše vozlišče, prikaže svoj zadnji posrednik LoRa, če vaše vozlišče uporablja programsko opremo 2.7.5 ali novejšo. Nato so tu ta dejanja:

- **Odgovori** — citirajte sporočilo v svojem odgovoru
- **Kopiraj** — kopira besedilo sporočila v odložišče
- **Prevedi** — prevede prejeto sporočilo v jezik vaše naprave in preklaplja med izvirnim in prevedenim besedilom (samo gradnja za Google Play; uporablja prevajanje v napravi). Prvi prevod v jezik zahteva prenos enkratnega jezikovnega modela in pove njegovo velikost, nato pa prevede, ko se prenos konča. Če prenos ne uspe ali je sporočilo že v vašem jeziku, aplikacija to pove, namesto da bi prevajala
- **Izberi** — začne večkratni izbor, da lahko naenkrat ukrepate pri več sporočilih
- **Utišaj sporočila s te naprave na tem kanalu** — (samo za kanale, ne pri lastnih sporočilih) izberite dolžino utišanja s seznama. Sporočila se še vedno shranjujejo in so vidna; izključeni so samo obvestila in zvok, in to samo na tem enem kanalu. Ob imenu utišane naprave se pojavi majhna ikona zvočnika, isti vnos menija pa se spremeni v **Vklopi to napravo na tem kanalu**. Utišanje preživi ponovni zagon aplikacije
- **Izbriši** — odstrani sporočilo s tega telefona. Deluje na katerem koli sporočilu v pogovoru, vašem ali ne, in ga ne odstrani z vozlišča ali telefona kogar koli drugega

### Prednost sporočila

Aplikacija pošlje vsako sporočilo, ki ga sestavite, z enako, privzeto prioriteto — ni stopnje za nujnost ali opozorilo, ki bi jo izbrali, in nič v aplikaciji ne dvigne neposrednega sporočila nad oddajo po kanalu. Kakršno koli razvrščanje med njima se zgodi v vdelani programski opremi, ne tukaj. (Aplikacija nekatera lastna interna sporočila, na primer pakete skrbništva in usmerjevalnika poti, označi kot zanesljiva ali v ozadju, vendar tega ne nadzorujete v sestavljalniku sporočil.)

### Omejitve sporočil

- **Največja dolžina:** 200 bajtov (približno 200 znakov za besedilo ASCII)
- Omejitev 200 bajtov velja za sestavljalnik v aplikaciji — sam tovor mreže je 233 bajtov, zato lahko sporočila drugih pošiljateljev (npr. funkcije aplikacije) prispejo malo daljša
- **Omejevanje hitrosti:** mreža uravnava čas oddajanja; velika količina sporočil je lahko omejena
- **Dostava:** sporočila se samodejno ponovijo, če potrditev ne pride

## Priporočila

- Za usklajevanje skupine uporabljajte kanale
- Za zasebno komunikacijo med dvema osebama uporabljajte neposredna sporočila
- Sporočila naj bodo kratka — pasovna širina mreže je omejena
- Za občutljivo komunikacijo nastavite šifriranje

## Sorodne teme

- [Vozlišča](nodes) — tapnite vozlišče, da začnete neposredno sporočilo
- [Nastavitve — radio in uporabnik](settings-radio-user) — nastavite šifriranje kanala in prednastavitve
- [MQTT](mqtt) — povežite sporočila kanala z internetom
- [Konfiguracija kanala](https://meshtastic.org/docs/configuration/radio/channels) — podrobne nastavitve kanala na meshtastic.org
