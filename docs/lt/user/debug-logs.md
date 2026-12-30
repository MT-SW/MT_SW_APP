---
title: Derinimo žurnalai
parent: Naudotojo vadovas
nav_order: 22
last_updated: 2026-12-27
description: View and export the app's own debug logs from inside the app, and attach a capture to a bug report to help diagnose bugs — no adb required.
aliases:
  - debug-logs
  - logcat
  - app-logs
  - bug-report
---

# Derinimo žurnalai

Kai kas nors veikia netinkamai, geriausia, ką galite pridėti prie klaidos pranešimo, – programos derinimo žurnalai. MT_SW gali juos surinkti **už jus, pačioje programoje** – jums nereikia `adb` ar jokių kompiuterio įrankių, kad juos surinktumėte.

Derinimo skydelį atverkite per **Nustatymai → Išplėstiniai → Derinimo skydelis**.

Jei teikiate pranešimą, eksportuokite žurnalus (žr. [Eksportavimas](#eksportavimas)) ir pridėkite `.txt` failą prie pranešimo: MT_SW klaidas praneškite per **Nustatymai → Pranešti apie klaidą ar idėją** (mūsų Discord, grupės ir mesh); tik tada, kai klaida pasireiškia ir originalioje programoje, galite ją pranešti [Meshtastic-Android problemų sekimo sistemoje](https://github.com/meshtastic/Meshtastic-Android/issues). Žurnalo įrašas, apimantis problemos momentą, paverčia „neveikia“ į kažką, ką kūrėjas iš tikrųjų gali atsekti.

## Trys skirtukai

Derinimo skydelyje yra keturios skirtukai (**Įrenginio žurnalai** – MT_SW papildymas):

- **Paketai** – iššifruotas mesh srautas, kurį jūsų mazgas išsiuntė ir gavo (protokolo lygio pranešimai). Naudinga diagnozuojant mesh ir maršrutizavimo elgesį.
- **Programos žurnalai** – paties programos diagnostikos žurnalas (Android *logcat*), įskaitant pačios programos įspėjimus, klaidas ir steko pėdsakus. Paprastai būtent to reikia klaidos pranešimui.
- **Įrenginio žurnalai** – tiesioginiai pačio įrenginio siunčiami žurnalai (tie patys, kaip jo nuoseklioje prievadoje), su paieška, lygių spalvomis ir eksportu. Pirmiausia įjunkite „Derinimo žurnalai“ įrenginio saugumo nustatymuose. Per Bluetooth jie veikia su bet kuria programine įranga; per Wi-Fi ir USB – tik su MT_SW programine įranga.
- **Veidrodis** – tiesioginis prijungto mazgo ekrano vaizdas su nuotoliniais valdikliais; žr. [Veidrodis](#veidrodis).

Skirtukuose **Paketai** ir **Programos žurnalai** yra po savo mygtuką **eksportuoti** ir kiekvienas sukuria savo failą, todėl galite paimti tą, kuris svarbus, – arba abu.

## Paketų peržiūra

Skirtuke **Packets** rodomas kiekvienas įrašytas paketas; paspauskite jį, kad išsiskleistų, įskaitant iššifruotą turinį, jei jis yra. Po jo tipu nurodoma, kaip prisijungė radijo modulis (**Bluetooth**, **Network**, **Serial** arba **Demo Mode**) ir kada prasidėjo ryšys, o paketui, kurį radijo modulis girdėjo prieš programai prisijungiant, rodoma **Replayed by the radio**. Įrašai, padaryti versija iki 2.8.7, šios informacijos neturi.

- **Paieška** – įrašykite **Ieškoti žurnaluose…**, kad paryškintumėte atitikmenis, ir juos peršokite rodyklėmis.
- **Filtrai** – pridėkite savo teksto filtrus arba pasirinkite iš **Parengtų filtrų**: savo mazgo ID, transliacijos adresą `!ffffffff`, `decoded`, šiandienos datą ir kiekvieno prievado pavadinimą. Atitikties jungiklis perjungia tarp atitikties bet kuriam filtrui ir atitikties visiems.
- **Settings** (Nustatymai) — krumpliaračio piktograma rodo **Packet log** (Paketų žurnalas): nuo vienos valandos iki metų, **Keep forever** (Laikyti visada) arba **Don't store** (Nesaugoti). Pasirinkus nesaugoti ir patvirtinus, ištrinami visų radijo modulių įrašyti paketai ir nauji nebeįrašomi. Pakartotinai pasirinkus laikotarpį žurnalas vėl įjungiamas. Mazgų grafikai, pozicijų takai ir traceroute sudaromi iš šio žurnalo.
- **Clear Logs** (Išvalyti žurnalus) — šiukšlinės piktograma pašalina visų radijo modulių įrašytus paketus, patvirtinus. Nauji paketai vis tiek įrašomi.

Android ir darbalaukio programose kiekvienas radijo modulis turi savo paketų žurnalą. **Clear Logs** ir **Don't store** išvalo visus. Trumpesnis laikotarpis iš karto taikomas radijo moduliui, kurį naudojate, o kito radijo modulio žurnalui – maždaug per valandą po perjungimo į jį.

## Programos žurnalų peržiūra

Skirtuke **Programos žurnalai** rodomos naujausios žurnalo eilutės tik **iš šios programos** – niekada iš kitų jūsų telefono programų.

- **Paieška** – įrašykite į paieškos lauką, kad filtruotumėte atitinkančias eilutes.
- **Lygio filtras** – žymos **V / D / I / W / E** perjungia Verbose, Debug, Info, Warn ir Error eilutes. Palieskite lygį, kad jį paslėptumėte; palieskite dar kartą, kad jį grąžintumėte. Fatal eilutės visada rodomos.
- **Atnaujinti** – atnaujinimo piktograma iš naujo nuskaito naujausius žurnalus.

Klaidų ir įspėjimų eilutės nuspalvintos, kad problemos išsiskirtų.

## Veidrodis

Skirtuke **Veidrodis** rodomas prijungto mazgo ekranas. Jei ryšio nėra, rodoma **Neprijungta prie įrenginio.**, o jei mazgas nepraneša apie ekraną, rodoma **Ekrano veidrodžiui reikia naujesnės programinės įrangos** – tokiu atveju D-pad vis tiek siunčia klavišus.

- **Veidrodis išjungtas / Rodoma** – jungiklis nuolat perduoda ekraną, o **Atnaujinti** paima vieną kadrą. Elektroninio popieriaus ekrane geriau naudoti **Atnaujinti**, nes ekranas atsinaujina lėtai.
- **D-pad** – rodyklių klavišai, **OK** ir **Atgal** paspaudžia mazgo mygtukus.
- **Klaviatūra** – žymė **Klaviatūra** perima klavišus: rodyklės naršo, Enter yra OK, Esc yra atgal, o įvestas tekstas pasiekia mazgą. Mazge be jutiklinio ekrano bakstelėjus veidrodinį vaizdą taip pat perjungiama ši funkcija. Mazge su jutikliniu ekranu bakstelėjimas arba paspaudimas ir laikymas siunčia palietimą, o perbraukimas siunčia vieną kryptį.

Veidrodis sustoja, kai išeinate iš skirtuko, o valdikliai išjungti valdomame mazge.

Veidrodžiui reikia programinės įrangos, naujesnės nei 2.8.2, mazge, kuriame veikia BaseUI. InkHUD mazgų negalima rodyti veidrodyje, o Meshtastic UI (MUI) mazgus – tik su programine įranga, sukurta su MUI veidrodžiu (to nejungia nė vienas leidimas), ir tik plokštėse, kurios gali veikti ir su BaseUI. MUI mazgas perduoda vaizdą vienu metu tik vienam ryšiui, todėl kita programa vaizdo negaus, kol pirmoji nesustos.

## Eksportavimas

Palieskite **atsisiuntimo** piktogramą, kad išsaugotumėte dabartinius žurnalus į failą. Programa pirmiausia parodo įspėjimą apie failo turinį – patvirtinkite jį, tada sistemos failų naršyklėje pasirinkite, kur failas bus išsaugotas. Failas pavadinamas laiko žyma (pavyzdžiui, `meshtastic_logcat_20260701_143312.txt`), todėl pakartotiniai eksportai niekada neperrašo vienas kito. Tas pats įspėjimas taikomas ir skirtuko **Paketai** eksportui. Po įspėjimo programa paklausia formato: tekstinio arba JSON (tie patys duomenys, be raktų ir slaptažodžių, struktūrizuota forma) paketų žurnalams, įrenginio žurnalams ir logcat.

Didelis paketų žurnalas įrašomas ilgokai. Jei **Packets** eksportas sustoja per vidurį, failas baigiasi eilute **Export stopped early: older entries are missing** (Eksportas nutrauktas anksti: trūksta senesnių įrašų). Eksportuokite dar kartą, kad gautumėte visą žurnalą.

Pridėkite tą failą prie pranešimo (žr. aukščiau, kur jį siųsti).

> 🔒 **Privatumas:** Eksportuojant automatiškai **paslepiami** privatūs raktai, administratoriaus raktai, sesijos slaptažodžiai ir kanalų PSK, o neapdoroti paketų baitai nerodomi. Viskas kita lieka – faile gali būti jūsų žinučių tekstas, tikslios vietos ir mazgų duomenys. Prieš viešai dalydamiesi perskaitykite jį, o jei abejojate – dalykitės privačiai.

## Darbalaukis

Darbalaukio programoje nėra sistemos logcat, todėl skirtuke **Programos žurnalai** rodomas pačios programos surinktas žurnalo išvestis. Paieška, filtravimas ir eksportas veikia taip pat. Leidimo versijos įrašo Info, Warn ir Error eilutes; Verbose ir Debug eilutės rodomos tik kūrimo versijose.

## Susijusios temos

- [Pagalba ir dokumentacija programoje](help-and-docs) – šios dokumentacijos skaitymas neprisijungus programoje
- [Ryšiai](connections) – jei problema yra prisijungimas prie jūsų mazgo iš pat pradžių
