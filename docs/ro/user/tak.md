---
title: Integrarea TAK
parent: Ghidul utilizatorului
nav_order: 10
last_updated: 2026-11-15
description: Interoperate with ATAK and WinTAK — CoT position sharing, TAK roles, and plugin setup.
aliases:
  - tak
  - atak
  - team-awareness-kit
---

# Integrarea TAK

MT_SW se integrează cu ecosistemul Team Awareness Kit (TAK), permițând interoperabilitatea între nodurile mesh și aplicațiile TAK precum ATAK și WinTAK.

## Prezentare generală

Modulul TAK permite nodurilor mesh să:
- Partajeze date de poziție în formatul CoT (Cursor on Target), compatibil cu TAK
- Apară ca membri ai echipei pe hărțile TAK
- Primească mesaje PLI (Position Location Information) din TAK

## Configurare

### Cerințe preliminare

- ATAK (Android Team Awareness Kit), iTAK sau WinTAK instalat
- **Rolul dispozitivului** (din configurarea dispozitivului) setat pe nodul dvs. la **TAK** sau **TAK Tracker** — doar așa apare modulul TAK în Configurarea modulului
- Firmware 2.8.0 sau mai nou pe nod. Firmware-urile mai vechi acceptă o scriere a configurației TAK, dar nu o stochează niciodată, deci aplicația ascunde intrarea modulului TAK sub această versiune, chiar dacă rolul este setat corect. Consultați [Actualizările firmware-ului](firmware)

> ⚠️ **Avertisment:** Vechiul **plugin ATAK** nu mai face parte din acest drum și nu poate funcționa. Făcea legătura prin API-ul AIDL între procese, care a fost eliminat în aplicația 2.8.0;
> serviciul mesh rulează doar în proces. Nu-l instalați.
> Interoperarea se face prin propriul server TAK local al aplicației și prin Convertorul Mesh în CoT,
> descrise în secțiunile următoare, cu ATAK standard pe același telefon sau cu WinTAK pe același calculator.

### Configurare

Accesați **Setări → Configurare modul → TAK (ATAK)**. Setările modulului sunt identitatea dvs. TAK — nu există aici un comutator separat de activare, deoarece **Rolul dispozitivului** din configurarea dispozitivului este cel care activează TAK. Nodul dvs. transmite această identitate, care apare pe hărțile TAK.

| Setare | Descriere | Implicit |
|---------|-------------|---------|
| Rol | Rolul dvs. operațional în echipă: Membru al echipei, Lider de echipă, Sediu, Lunetist, Medic, Observator înainte, RTO sau K9 | Implicit (Membru al echipei) |
| Echipă | Culoarea echipei dvs. pe harta TAK, una dintre cele 14 culori standard TAK, de exemplu Albastru, Roșu, Cyan sau Verde | Implicit (Cyan) |

Indicativul dvs. TAK nu este o setare separată. Firmware-ul folosește numele lung al nodului dvs.

Culorile echipelor sunt cele standard TAK, deci coordonați-vă cu echipa TAK pentru a folosi atribuiri de echipă consecvente.

### Server TAK local

Aplicația poate rula și un **server TAK local**, astfel încât ATAK de pe **același telefon**, WinTAK de pe același calculator care rulează aplicația de desktop sau ATAK/iTAK de pe același iPhone sau iPad se pot conecta direct, fără un server TAK la distanță. Serverul se leagă doar la localhost (`127.0.0.1:8089`) și folosește TLS cu autentificare reciprocă a certificatelor (mTLS), deci nu este accesibil din alte dispozitive din rețea.

Deschideți **Setări → Avansat → Server TAK**. Acestea sunt setări ale aplicației, salvate pe acest telefon, de aceea se află lângă **Actualizarea firmware-ului** și **Panoul de depanare**, și nu sub configurarea modulului TAK — și de aceea nu au nevoie nici de un rol TAK, nici de firmware 2.8.0. Pe Android 17 și versiunile mai noi, pornirea serverului cere permisiunea de rețea locală de care are nevoie pentru a-și deschide socket-ul și explică mai întâi motivul, dacă ați refuzat o dată. Dacă Android nu mai întreabă, aplicația oprește din nou serverul și vă oferă să deschideți setările aplicației:

![Setările serverului TAK local cu comutatorul de activare și opțiunea de export](../../assets/screenshots/tak_server_enabled.png)

- **Activați serverul TAK local** — pornește serverul mTLS, accesibil doar pe bucla locală, pe portul **8089**, pentru conexiunile ATAK de pe același dispozitiv. **Convertorul Mesh în CoT**, **Canalul mesh TAK**, **Exportul** și **Regenerarea certificatelor** apar doar cât timp este activat.
- **Starea** — sub comutator: *Oprit*, *Pornirea serverului TAK*, *Ascultă pe 127.0.0.1:8089 — se așteaptă ATAK*, numărul conexiunilor locale ale clienților, *Serverul TAK nu rulează* sau *Serverul TAK nu a putut porni. Opriți-l și porniți-l din nou pentru a reîncerca.* Dacă un client este respins pentru că certificatul său nu aparține acestei instalări, sub stare apare un avertisment; exportați din nou pachetul de date și importați-l în ATAK.
- **Convertorul Mesh în CoT** — dezactivat implicit. Cu serverul pornit, acesta creează un contact CoT pentru fiecare nod din baza dvs. de noduri, astfel încât nodurile mesh obișnuite apar ca contacte pe harta ATAK. **Aceasta a înlocuit vizibilitatea nodurilor din vechiul plugin** — fără ea, apar doar nodurile cu rol TAK. Când nodul conectat rulează firmware mai vechi de 2.8.0 și comutatorul este activat, sub el apare o notificare care spune că spre ATAK se transmit doar poziția și mesajele de chat.
- **Canalul mesh TAK** — alege pe ce canal mesh se trimite traficul TAK de ieșire (implicit: canalul principal, indexul 0). Traficul TAK de intrare este acceptat de pe orice canal. Corespunde setării echivalente de pe iOS și din vechiul plugin ATAK.
- **Exportați pachetul de date TAK** — generează un pachet de date `.zip` pe care ATAK îl poate importa pentru a se conecta la acest server. Pictograma de partajare din bara de sus face același lucru. Certificatele din pachet sunt unice pentru această instalare.
- **Regenerați certificatele** — emite o nouă identitate pentru server și client, după confirmare. Toate pachetele exportate anterior încetează să funcționeze, deci exportați-le din nou și reimportați-le în ATAK.
## Roluri TAK

Nodurile configurate cu roluri legate de TAK se comportă diferit față de clienții standard:

| Rol | Descriere |
|------|------|
| **TAK** | Pentru un nod asociat unui dispozitiv ATAK. Oprește multe transmisii de rutină, pentru a favoriza fluxul de pachete CoT. |
| **TAK Tracker** | Transmite automat PLI TAK, la intervalul setat în configurarea poziției, și oprește multe transmisii de rutină. Potrivit pentru balize de poziție nesupravegheate, precum vehicule și echipamente. |

> 💡 **Sfat:** Folosiți **TAK Tracker** pentru dispozitive care trebuie doar să raporteze poziția (de exemplu un nod montat într-un vehicul). Folosiți **TAK** pentru dispozitive la care utilizatorii participă activ la operațiunile TAK.

### Formatul CoT (Cursor on Target)

Mesajele TAK folosesc formatul XML Cursor on Target — un standard militar pentru partajarea datelor de conștientizare a situației. MT_SW convertește mesajele sale protobuf interne în format CoT atunci când face legătura cu sistemele TAK, deci nu este nevoie de nicio conversie manuală a formatului.

## Format de transport (V1 / V2)

MT_SW acceptă două formate de transport TAK, alese automat în funcție de firmware-ul nodului conectat — fără nicio configurare manuală:

| Format | Compatibilitate | Funcții |
|--------|--------------|----------|
| V1 (vechi) | Firmware 2.7.x și mai vechi | Codificare protobuf simplă pe portul 72. Acceptă doar partajarea poziției (PLI) și chatul (GeoChat) — formele, markerele, rutele și celelalte evenimente CoT tipizate sunt eliminate |
| V2 (actual) | Firmware 2.8.0+ | Codificare compactă, comprimată cu zstd, pe portul 78. Adaugă forme, markere, rute, aeronave, casevac, urgențe și tipurile de sarcini CoT, pe lângă tot ce acceptă V1 |

Un nod transmite în continuare mai departe pachetele V1 vechi de la nodurile mai vechi, chiar dacă rulează el însuși V2, astfel încât rețelele mesh cu firmware amestecat continuă să funcționeze.

## Utilizarea cu ATAK

Odată configurat:
- nodurile mesh apar ca markere pe harta ATAK, cu etichete de indicativ
- mesajele de chat pot face legătura între rețelele mesh și TAK
- actualizările de poziție circulă în ambele sensuri între MT_SW și TAK
- nodurile TAK Tracker transmit automat PLI — pozițiile lor apar pe hărțile ATAK fără nicio configurare în ATAK
- Pe Android, rutele primite din mesh se salvează și ca pachet de date (`.zip`) în **Descărcări**; importați-l în ATAK pentru a adăuga ruta. O rută pe care expeditorul a trebuit să o scurteze este salvată cu „(incomplete)” în nume, iar o rută cu un punct în afara coordonatelor valide sau cu mai mult de 64 de puncte nu este salvată. O actualizare a aceleiași rute suprascrie fișierul ei, în loc să adauge o copie. După reinstalarea aplicației, prima actualizare a unei rute salvează o copie redenumită, iar actualizările următoare o suprascriu pe aceasta. Pe Android 9 și versiunile mai vechi, fișierul merge în folderul propriu al aplicației din `Android/data`. Aplicația de desktop nu salvează fișiere de rută

> ℹ️ **Notă:** Integrarea TAK necesită roluri specifice pentru noduri. Nodurile client standard nu participă automat la operațiunile TAK — deși, cu **Convertorul Mesh în CoT** activat, apar în continuare pe harta ATAK ca contacte.

## Depanare

| Problemă | Cauză | Soluție |
|---------|-------|---------|
| Nodul nu apare pe harta ATAK | Rol greșit al dispozitivului sau Convertorul Mesh în CoT dezactivat | Setați **Rolul dispozitivului** al nodului la TAK sau TAK Tracker. Pentru ca nodurile obișnuite (fără rol TAK) să apară, activați și **Convertorul Mesh în CoT** din **Setări → Avansat → Server TAK** |
| Actualizările de poziție sunt vechi | Fix GPS pierdut sau interval prea lung | Verificați starea GPS; reduceți intervalul de transmitere a poziției din configurarea poziției |
| ATAK arată „deconectat” | Serverul TAK local este oprit sau ATAK este îndreptat în altă parte | Verificați că **Activați serverul TAK local** este pornit și că ATAK se conectează la `127.0.0.1:8089` — reimportați pachetul de date exportat dacă nu sunteți sigur |
| Formele, markerele sau rutele nu sunt transmise | Nodul emițător rulează pe V1 vechi (firmware 2.7.x sau mai vechi) | Actualizați firmware-ul nodului emițător la 2.8.0+ pentru formatul de transport V2 |
| Datele CoT nu circulă | Canal nepotrivit | Toate nodurile TAK trebuie să fie pe același canal, cu aceeași cheie de criptare |

## Considerații de securitate

> 🔒 **Confidențialitate:** Datele TAK vă partajează poziția și informațiile despre indicativ. Modulul TAK respectă
> aceeași criptare de canal ca celelalte mesaje mesh — în medii sensibile, folosiți
> un canal cu o cheie care nu este cea implicită.

## Subiecte înrudite

- [Setări — Module și administrare](settings-module-admin) — configurarea modulului TAK
- [Noduri](nodes) — rolurile TAK și TAK Tracker în lista de noduri
- [Hartă și repere](map-and-waypoints) — pozițiile nodurilor pe hartă
