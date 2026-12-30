---
title: Regjistrat e debugimit
parent: Udhëzuesi i përdoruesit
nav_order: 22
last_updated: 2026-12-27
description: View and export the app's own debug logs from inside the app, and attach a capture to a bug report to help diagnose bugs — no adb required.
aliases:
  - debug-logs
  - logcat
  - app-logs
  - bug-report
---

# Regjistrat e debugimit

Kur diçka nuk punon siç duhet, regjistrat e debugimit të aplikacionit janë gjëja më e dobishme që mund t'i bashkëngjitni një raporti gabimi. MT_SW mund t'i mbledhë **për ju, nga brenda aplikacionit** — nuk ju duhet `adb` ose ndonjë mjet në kompjuter për t'i mbledhur.

Hapni **Panelin e debugimit** nga **Cilësimet → Të avancuara → Paneli i debugimit**.

Nëse po dërgoni një problem, eksportoni regjistrat tuaj (shihni [Eksportimi](#eksportimi)) dhe bashkëngjitni skedarin `.txt` te raporti juaj: raportoni gabimet e MT_SW përmes **Cilësimet → Raporto një gabim ose ide** (Discord-i ynë, grupet dhe mesh-i); vetëm kur gabimi ndodh edhe në aplikacionin origjinal, mund ta raportoni te [gjurmuesi i problemeve të Meshtastic-Android](https://github.com/meshtastic/Meshtastic-Android/issues). Një regjistrim që mbulon momentin kur ndodhi problemi e kthen "nuk punon" në diçka që një zhvillues realisht mund ta gjurmojë.

## Tre skedat

Paneli i debugimit ka katër skeda (**Regjistrat e pajisjes** është shtesë e MT_SW):

- **Paketat** — trafiku i dekoduar i mesh-it që nyja juaj ka dërguar dhe marrë (mesazhe në nivel protokolli). Është e dobishme për diagnostikimin e sjelljes së mesh-it dhe të drejtimit.
- **Regjistrat e aplikacionit** — regjistri diagnostikues i vetë aplikacionit (Android *logcat*), përfshirë paralajmërimet, gabimet dhe gjurmët e gabimeve nga vetë aplikacioni. Zakonisht kjo është ajo që i duhet një raporti gabimi.
- **Regjistrat e pajisjes** — regjistra të drejtpërdrejtë që dërgon vetë pajisja (njëlloj si në portën e saj serike), me kërkim, ngjyra sipas nivelit dhe eksport. Së pari aktivizoni "Regjistrat e debugimit" te cilësimet e sigurisë së pajisjes. Përmes Bluetooth punon me çdo firmware; përmes Wi-Fi dhe USB vetëm me firmware të MT_SW.
- **Pasqyrimi** — pamje e drejtpërdrejtë e ekranit të nyjes së lidhur me kontrolle nga larg; shihni [Pasqyrimi](#pasqyrimi).

Skedat **Paketat** dhe **Regjistrat e aplikacionit** kanë secila butonin e vet **eksporto** dhe krijojnë skedarin e tyre, kështu që mund të merrni atë që ju intereson — ose të dyja.

## Shikimi i paketave

Skeda **Packets** liston çdo paketë të regjistruar; prekni një për ta zgjeruar, duke përfshirë ngarkesën e dekoduar kur ka një të tillë. Nën llojin e saj, një hyrje tregon si ishte lidhur radioja (**Bluetooth**, **Network**, **Serial** ose **Demo Mode**) dhe kur filloi ajo lidhje, dhe **Replayed by the radio** te një paketë që radioja e dëgjoi para se aplikacioni të lidhej. Hyrjet e regjistruara nga një version para 2.8.7 nuk i shfaqin këto.

- **Kërkimi** — shkruani te **Kërko në regjistra…** për të theksuar përputhjet, dhe kaloni mes tyre me shigjetat.
- **Filtrat** — shtoni filtrat tuaj me tekst, ose zgjidhni nga **Filtrat e gatshëm**: ID-në e nyjes tuaj, adresën e transmetimit `!ffffffff`, `decoded`, datën e sotme, dhe çdo emër porte. Ndërrimi i përputhjes kalon nga përputhja me çdo filtër te përputhja me të gjithë.
- **Settings** — ikona e ingranazhit tregon **Packet log**: nga një orë deri në një vit, **Keep forever** ose **Don't store**, që fshin paketat e ruajtura të çdo radioje, pasi ta konfirmoni, dhe nuk ruan asnjë të re. Zgjedhja e një periudhe përsëri e ndez regjistrin. Grafikët e nyjeve, gjurmët e pozicionit dhe traceroute-et ndërtohen nga ky regjistër.
- **Clear Logs** — ikona e fshirjes heq paketat e ruajtura të çdo radioje, pasi ta konfirmoni. Paketat e reja ruhen akoma.

Në aplikacionet Android dhe desktop, çdo radio ka regjistrin e vet të paketave. **Clear Logs** dhe **Don't store** i pastrojnë të gjitha. Një periudhë më e shkurtër zbatohet menjëherë për radion që po përdorni, dhe për regjistrin e një radioje tjetër brenda rreth një ore pasi ndërroni te ajo.

## Shikimi i regjistrave të aplikacionit

Skeda **Regjistrat e aplikacionit** shfaq rreshtat më të fundit të regjistrit **vetëm nga ky aplikacion** — kurrë nga aplikacionet e tjera në telefonin tuaj.

- **Kërkimi** — shkruani në kutinë e kërkimit për të filtruar rreshtat që përputhen.
- **Filtri i nivelit** — çipat **V / D / I / W / E** ndërrojnë rreshtat Verbose, Debug, Info, Warn dhe Error. Prekni një nivel për ta fshehur; prekeni përsëri për ta kthyer. Rreshtat Fatal shfaqen gjithmonë.
- **Rifresko** — ikona e rifreskimit lexon sërish regjistrat më të fundit.

Rreshtat e gabimeve dhe paralajmërimeve janë me ngjyrë, që problemet të dallohen.

## Pasqyrimi

Skeda **Pasqyrimi** shfaq ekranin e nyjes së lidhur. Shfaq **Nuk jeni lidhur me një pajisje.** kur nuk ka lidhje, dhe **Pasqyrimi i ekranit kërkon firmware më të ri** kur nyja nuk raporton një ekran; në atë rast tastierat e drejtimit ende dërgojnë tastet.

- **Pasqyrimi i fikur / Pasqyrohet** — ndërruesi transmeton ekranin vazhdimisht, dhe **Rifresko** merr një kornizë. Në një ekran e-ink preferoni **Rifresko**, sepse ekrani përditësohet ngadalë.
- **Tastiera e drejtimit** — tastet me shigjeta, **OK** dhe **Prapa** shtypin butonat e nyjes.
- **Tastiera** — çipi **Tastiera** kap tastet: shigjetat lëvizin, Enter është OK, Esc është prapa, dhe teksti i shkruar arrin te nyja. Te një nyje pa panel prekës, prekja e ekranit të pasqyruar e ndez ose e fik edhe ajo. Te një nyje me prekje, një prekje ose prekje e mbajtur mbi imazh dërgon një prekje, dhe një lëvizje me gisht dërgon një drejtim.

Pasqyrimi ndalet kur largoheni nga skeda, dhe kontrollet janë të fikura te një nyje e menaxhuar.

Pasqyrimi kërkon firmware më të ri se 2.8.2 në një nyje që punon me BaseUI. Nyjet InkHUD nuk mund të pasqyrohen, dhe nyjet Meshtastic UI (MUI) vetëm me firmware të ndërtuar me pasqyrim MUI, që asnjë publikim nuk e aktivizon, dhe vetëm në pllaka që mund të punojnë edhe me BaseUI. Një nyje MUI transmeton në një lidhje në një kohë, prandaj një aplikacion i dytë nuk merr imazh derisa i pari të ndalet.

## Eksportimi

Prekni ikonën **shkarko** për të ruajtur regjistrat aktualë në një skedar. Aplikacioni së pari shfaq një paralajmërim për atë që përmban skedari — konfirmojeni, pastaj zgjidhni ku shkon skedari përmes zgjedhësit të skedarëve të sistemit. Skedari emërohet me një vulë kohore (për shembull `meshtastic_logcat_20260701_143312.txt`), kështu që eksportimet e përsëritura nuk e mbishkruajnë njëri-tjetrin. I njëjti paralajmërim mbron edhe eksportin e skedës **Paketat**. Pas paralajmërimit aplikacioni pyet për formatin: tekst ose JSON (të njëjtat të dhëna, pa çelësa dhe fjalëkalime, në formë të strukturuar), për regjistrat e paketave, regjistrat e pajisjes dhe logcat.

Një regjistër i madh paketash ruhet për një kohë. Nëse një eksportim **Packets** ndalon në mes, skedari mbaron me **Export stopped early: older entries are missing**. Eksportojeni përsëri për të marrë regjistrin e plotë.

Bashkëngjitni atë skedar te raporti juaj (shihni më lart ku ta dërgoni).

> 🔒 **Privatësia:** Eksportet **heqin automatikisht** çelësat private, çelësat e administratorit, kodet e sesionit dhe PSK-të e kanaleve, dhe pengojnë bajtet e papërpunuara të paketave. Gjithçka tjetër mbetet — skedari mund të përmbajë tekstin e mesazheve tuaja, vendndodhje të sakta dhe të dhëna për nyjet. Lexojeni para se ta ndani publikisht, dhe ndajeni privatisht nëse keni dyshim.

## Kompjuteri

Aplikacioni për kompjuter nuk ka logcat të sistemit, prandaj skeda **Regjistrat e aplikacionit** shfaq në vend të tij daljen e regjistrit të vetë aplikacionit. Kërkimi, filtrimi dhe eksporti funksionojnë në të njëjtën mënyrë. Versionet e publikuara regjistrojnë rreshtat Info, Warn dhe Error; rreshtat Verbose dhe Debug shfaqen vetëm në versionet e zhvillimit.

## Tema të lidhura

- [Ndihma dhe dokumentacioni brenda aplikacionit](help-and-docs) — leximi i kësaj dokumentacioni jashtë linje, brenda aplikacionit
- [Lidhjet](connections) — nëse problemi është që të lidheni fare me nyjen tuaj
