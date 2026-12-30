---
title: Villuskrár
parent: Notendahandbók
nav_order: 22
last_updated: 2026-12-27
description: Skoðaðu og fluttu út villuskrár forritsins sjálfs úr forritinu, og festu upptöku við villutilkynningu til að greina villur — án adb.
aliases:
  - debug-logs
  - logcat
  - app-logs
  - bug-report
---

# Villuskrár

Þegar eitthvað hegðar sér illa eru villuskrár forritsins það gagnlegasta sem þú getur fest við villutilkynningu. MT_SW getur safnað þeim **fyrir þig, úr forritinu** — þú þarft hvorki `adb` né nein verkfæri á tölvu til að safna þeim.

Opnaðu **Villuspjaldið** úr **Stillingar → Ítarlegt → Villuspjald**.

Ef þú ert að skrá mál, fluttu út skrárnar þínar (sjá [Útflutningur](#útflutningur)) og festu `.txt`-skrána við tilkynninguna: tilkynntu MT_SW-villur í gegnum **Stillingar → Tilkynna villu eða hugmynd** (Discord okkar, hópar og mesh); aðeins þegar villan kemur líka fram í upprunalega forritinu má tilkynna hana í [Meshtastic-Android málaskránni](https://github.com/meshtastic/Meshtastic-Android/issues). Skráning sem nær yfir augnablikið þegar vandamálið kom upp breytir „virkar ekki“ í eitthvað sem forritari getur raunverulega rakið.

## Flipar þrír

Villuspjaldið hefur fjóra flipa (**Skrár tækis** er viðbót frá MT_SW):

- **Pakkar** — afkóðuð mesh-umferð sem hnúturinn þinn hefur sent og tekið á móti (skilaboð á samskiptareglustigi). Gagnlegt til að greina hegðun mesh og leiðingar.
- **Forritsskrár** — eigin greiningarskrá forritsins (Android *logcat*), þar með talin aðvörun, villur og slóðir villna frá forritinu sjálfu. Þetta er venjulega það sem villutilkynning þarf.
- **Skrár tækis** — lifandi skrár sem tækið sjálft sendir (það sama og á raðtenginu þess), með leit, litum eftir stigi og útflutningi. Kveiktu fyrst á „Villuskrár“ í öryggisstillingum tækisins. Um Bluetooth virkar það með hvaða fastbúnaði sem er; um Wi-Fi og USB aðeins með MT_SW-fastbúnaði.
- **Spegill** — lifandi sýn á skjá tengda hnútsins með fjarstýringum; sjá [Spegill](#spegill).

Flipinn **Pakkar** og **Forritsskrár** hafa hvor sinn hnapp **útflutningur** og búa til sína eigin skrá, svo þú getur náð í það sem á við — eða bæði.

## Skoða pakka

Flipinn **Pakkar** sýnir hvern skráðan pakka; pikkaðu á einn til að opna hann, þar með talið afkóðað innihald ef það er til staðar. Undir gerð hans sýnir færsla hvernig útvarpið var tengt (**Bluetooth**, **Net**, **Raðtenging** eða **Kynningarhamur**) og hvenær sú tenging hófst, og **Endurspilað af útvarpinu** á pakka sem útvarpið heyrði áður en forritið tengdist. Færslur skráðar í útgáfu fyrir 2.8.7 sýna ekki þetta.

- **Leit** — skrifaðu í **Leita í skrám…** til að draga fram samsvaranir, og farðu á milli þeirra með örvunum.
- **Síur** — bættu við þínum eigin textasíum, eða veldu úr **Forstilltum síum**: þitt eigið hnútaauðkenni, útsendingarvistfangið `!ffffffff`, `decoded`, dagsetning dagsins og hvert heiti gáttar. Samsvörunarrofinn skiptir á milli þess að samsvara einhverri síu og þess að samsvara öllum.
- **Stillingar** — tannhjólstáknið sýnir **Pakkaskrá**: frá einni klukkustund upp í eitt ár, **Geyma að eilífu**, eða **Ekki geyma**, sem eyðir, eftir staðfestingu, geymdum pökkum allra útvarpa og vistar enga nýja. Ef þú velur tímabil aftur kveikir það á skránni aftur. Hnútatöflur, staðsetningarslóðir og traceroute eru byggðar á þessari skrá.
- **Hreinsa skrár** — eyðingartáknið fjarlægir, eftir staðfestingu, geymda pakka allra útvarpa. Nýir pakkar eru áfram vistaðir.

Í Android- og skjáborðsforritunum hefur hvert útvarp sína eigin pakkaskrá. **Hreinsa skrár** og **Ekki geyma** hreinsa þær allar. Styttra tímabil gildir strax um útvarpið sem þú notar og um skrá annars útvarps innan u.þ.b. klukkustundar frá því að þú skiptir yfir í það.

## Skoða forritsskrár

Flipinn **Forritsskrár** sýnir nýjustu skráalínurnar frá **þessu forriti eingöngu** — aldrei öðrum forritum í símanum þínum.

- **Leit** — skrifaðu í leitarreitinn til að sía niður í samsvarandi línur.
- **Stigasía** — **V / D / I / W / E** flísarnar kveikja og slökkva á Verbose-, Debug-, Info-, Warn- og Error-línum. Ýttu á stig til að fela það; ýttu aftur til að sýna það. Línur af gerðinni Fatal eru alltaf sýndar.
- **Endurnýja** — endurnýjunartáknið les nýjustu skrárnar aftur.

Villu- og aðvörunarlínur eru lituð svo vandamál skeri sig úr.

## Spegill

Flipinn **Spegill** sýnir skjá tengda hnútsins. Hann segir **Ekki tengt við tæki.** án tengingar, og **Skjáspeglun þarf nýrri fastbúnað** þegar hnútur skilar ekki skjá; D-púðinn sendir takkana samt í því tilfelli.

- **Spegill slökkt / Speglar** — rofinn streymir skjánum stöðugt, og **Endurnýja** sækir einn ramma. Á e-ink-skjá er betra að nota **Endurnýja**, því skjárinn uppfærist hægt.
- **D-púði** — örvatakkar, **OK** og **Til baka** ýta á hnappa hnútsins.
- **Lyklaborð** — **Lyklaborð**-flísin nær í takka: örvarnar fletta, Enter er OK, Esc er til baka, og skrifaður texti berst til hnútsins. Á hnúti án snertiskjás kveikir það líka á skjánum þegar ýtt er á speglaðan skjáinn. Á hnúti sem getur snert, sendir snerting eða ýtt og haldið á myndina snertingu, og strok sendir eina átt.

Speglun stöðvast þegar þú ferð úr flipanum, og stýringarnar eru óvirkar á stýrðum hnúti.

Speglun þarf fastbúnað nýrri en 2.8.2 á hnúti sem keyrir BaseUI. InkHUD-hnúta er ekki hægt að spegla, og Meshtastic UI (MUI) hnúta aðeins á fastbúnaði sem er smíðaður með MUI-speglun, sem engin útgáfa virkjar, og aðeins á borðum sem geta líka keyrt BaseUI. MUI-hnútur streymir til einnar tengingar í einu, svo annað forrit fær enga mynd fyrr en það fyrsta hættir.

## Útflutningur

Ýttu á **niðurhal**-táknið til að vista núverandi skrár í skrá. Forritið sýnir fyrst aðvörun um hvað skráin inniheldur — staðfestu hana, og veldu síðan hvar skráin á að vera í gegnum skráarval kerfisins. Skráin fær nafn með tímastimpli (til dæmis `meshtastic_logcat_20260701_143312.txt`) svo endurteknir útflutningar skrifi aldrei hver yfir annan. Sama aðvörun gætir útflutnings af flipanum **Pakkar**. Eftir aðvörunina spyr forritið um sniðið: texta eða JSON (sömu gögn, án lykla og lykilorða, á skipulögðu formi), fyrir pakkaskrárnar, skrár tækisins og logcat.

Stór pakkaskrá tekur tíma að vista. Ef útflutningur á **Pakkar** stöðvast á miðri leið endar skráin á **Útflutningi hætt of snemma: eldri færslur vantar**. Fluttu út aftur til að fá alla skrána.

Festu þá skrá við tilkynninguna þína (sjá hér fyrir ofan hvert á að senda hana).

> 🔒 **Friðhelgi:** Útflutningar **afmá** sjálfkrafa einkalykla, stjórnlykla, setulykilorð og PSK-lykla rása, og fela hrá pakkabæti. Allt annað helst — skráin getur innihaldið textann í skilaboðunum þínum, nákvæmar staðsetningar og upplýsingar um hnúta. Lestu hana áður en þú deilir henni opinberlega, og deildu henni í einrúmi ef þú efast.

## Tölva

Skjáforrit á tölvu hefur enga logcat í kerfinu, svo flipinn **Forritsskrár** sýnir þess í stað úttak þess eigin skráðra skráa. Leit, síun og útflutningur virka eins. Útgáfur fyrir dreifingu skrá Info-, Warn- og Error-línur; Verbose- og Debug-línur birtast aðeins í þróunarútgáfum.

## Tengd efni

- [Hjálp og skjöl í forritinu](help-and-docs) — lestu þessi skjöl án nets inni í forritinu
- [Tengingar](connections) — ef vandamálið er að komast yfirhöfuð í tengingu við hnútinn þinn
