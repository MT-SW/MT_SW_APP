---
title: Noduri
parent: Ghidul utilizatorului
nav_order: 4
last_updated: 2026-12-22
description: Browse, filter, and sort mesh nodes — view details, signal quality, roles, and quick actions.
aliases:
  - node-list
  - mesh-nodes
  - peers
  - hop-histogram
  - remote-shell
  - terminal
---

# Noduri

Ecranul Noduri listează fiecare nod vizibil în rețeaua dvs. mesh.

## Lista nodurilor

Lista nodurilor arată fiecare nod pe care nodul dvs. l-a auzit, inclusiv:
- **Numele nodului** — numele lung al nodului sau numele afișat pe care i l-ați dat (vezi [Nume afișate](#nume-afișate))
- **Nume scurt** — identificator de 4 caractere
- **Calitatea semnalului** — SNR, RSSI și un cuvânt despre calitate, afișate doar pentru nodurile auzite direct de nodul dvs. În aspectul Complet, un nod atins printr-un releu arată aici numărul de hopuri; un nod auzit doar prin MQTT nu arată niciuna dintre acestea
- **Ultima auzire** — timpul trecut de la ultima comunicare
- **Distanța** — distanța estimată (dacă sunt partajate pozițiile)
- **Altitudinea** — altitudinea din ultima poziție a nodului, afișată doar când poziția o conține
- **Bateria** — nivelul bateriei nodului de la distanță (dacă telemetria este activată)

### Alegerea ce arată lista

Lista are două densități, setate la **Setări → Aspect noduri**. **Complet** arată fiecare câmp raportat de un nod și ascunde pe cele pe care nu le-a raportat. **Compact** încape mai multe noduri pe ecran și vă lasă să alegeți singur câmpurile — **Alimentare**, **Ora ultimei auzirii**, **Ora relativă a ultimei auzirii**, **Distanța și direcția**, **Hopuri distanță**, **Semnal (doar direct)**, **Canal** și **Dispozitiv și rol**. Comutatorul **Indicatori de mediu** se aplică la ambele densități. Deasupra comutatoarelor, o previzualizare arată efectul înainte să părăsiți ecranul.

### Date suplimentare sub un nod

Linia suplimentară de sub fiecare nod are trei părți, activate în **Setări → Aspect noduri**:

- **Indicatori de mediu** — tensiunea și curentul de la senzor (din pachetul de telemetrie de mediu sau de alimentare; tensiunea de lângă procentul bateriei nu se repetă) în partea de sus, iar sub ele toți senzorii meteo (temperatura, umiditatea, presiunea, vântul, ploaia, lumina, UV și alții). Ocupă atâtea rânduri câte sunt necesare.
- **Statistici suplimentare → Eter** — cu etichete scurte (fără ele, când este activat „Doar pictograme”). Un nod cu număr de hopuri arată aceste date doar ca pictograme, în partea dreaptă a rândului „Hopuri”, fără linie suplimentară: utilizarea canalului și timpul de emisie (pentru nodurile altele decât al dvs., deoarece al dvs. le arată deja mai sus) și nivelul de zgomot (cu corecția LNA, dacă este setată).
- **Statistici suplimentare → Pachete** — o linie separată la marginea dreaptă: TX, RX, B (eronat), D (duplicate) și Retr. (retransmise).
- **Statistici suplimentare → Hardware** — o linie separată la marginea dreaptă: CPU, memoria folosită (RAM), memoria flash și PSRAM, precum și intensitatea semnalului Wi-Fi al nodului.

Toate cele trei opțiuni de statistici sunt active implicit. Se afișează doar cele mai noi date din pachetele nodului, fără istoric și fără măsurători în timp real; dacă ultimul pachet nu avea o valoare, aceasta se ia dintr-un pachet anterior. Câmpurile pe care un nod nu le trimite sunt ascunse.

Afișare: **Pagini** (câte o pagină pe rând; paginile se schimbă singure, iar glisarea spre stânga sau dreapta le schimbă manual și oprește pentru o clipă schimbarea automată) sau **Toate deodată**. Comutatorul **Doar pictograme (fără etichete)** funcționează independent de aspect și elimină și etichetele sărturilor și canalului de pe cardul nodului (în aspectul complet); butonul (i) de lângă el explică pictogramele. Previzualizarea din setări reflectă toate comutatoarele deodată.

### Indicatoarele stării nodului

| Indicator | Înseamnă |
|-------|---------|
| Ora ultimei auzirii în verde | Nodul a fost auzit în ultimele 2 ore |
| Ora ultimei auzirii simplă | Nodul nu a fost auzit de peste 2 ore |
| Ora ultimei auzirii în portocaliu, cu pictograma semnalului tăiată | Nu a fost auzit de la schimbarea setărilor LoRa ale nodului dvs., deci nu poate fi atins de aici |
| Nume tăiat | Nod pe care l-ați ignorat |
| ⭐ Favorit | Nod pe care l-ați marcat ca favorit. |

Nu există un nivel separat pentru „plecat”, dar starea portocalie de neatins are prioritate față de cea verde: un nod poate fi online și totuși de neatins cu setările actuale. Nodurile cunoscute doar prin MQTT nu sunt niciodată arătate ca de neatins. Starea portocalie necesită ca nodul dvs. să ruleze firmware 2.8.1 sau mai nou, prima versiune care raportează ce noduri a auzit cu setările LoRa actuale.

### Culorile bateriei din listă

Nivelul bateriei din lista nodurilor este colorat, ca să vedeți din prima privire starea alimentării. Culorile sunt aceleași ca în restul aplicației:

| Culoare | Nivelul bateriei | Înseamnă |
|-------|---------------|---------|
| Auriu | 50% și peste (și alimentare externă) | Bun |
| Roșu | 20% până la 49% | Acceptabil: este timpul să vă gândiți la încărcare |
| Mov | sub 20% | Scăzut: nodul poate ieși curând din rețea |

Un nod alimentat extern (adaptor, panou solar) apare ca fiind complet încărcat.

### Sănătatea rețelei și culorile

Ecranul **Sănătatea rețelei** arată cum se descurcă toate nodurile deodată. Sus se află un inel cu proporția nodurilor în stare bună, numărul de noduri din fiecare stare și câte sunt online. Fiecare filă (Alimentare, Semnal, Eter, Mediu, Resurse, Trafic, Vecini) are o pictogramă în culoarea celui mai slab nod din filă.

| Culoare | Înseamnă |
|-------|---------|
| Auriu | Bun |
| Roșu | Acceptabil |
| Mov | Slab |
| Alb (negru pe o temă deschisă) | Foarte slab |
| Gri | Nu există date pentru evaluare |

Limitele din fiecare filă:

- **Alimentare**: bun: 50% sau mai mult, sau alimentare externă; acceptabil: 20-49%; slab: 5-19%; foarte slab: sub 5%.
- **Semnal**: culoarea unui nod urmează nivelul lui de zgomot (noise floor), după corecția LNA dacă este setată: bun sub -100 dBm; acceptabil între -100 și -90 dBm; slab între -90 și -80 dBm; foarte slab de la -80 dBm în sus. Numărul mare din listă este chiar acest nivel de zgomot. SNR (pe grafice, în sumar și în raport) se evaluează ca în lista nodurilor, după presetul și setările radioului, vezi [Cum funcționează măsurătorul semnalului MT_SW](signal-meter).
- **Eter** (utilizarea canalului): bun: sub 15%; acceptabil: 15-25%; slab: 25-40%; foarte slab: 40% și peste.
- **Vecini**: bun: 3 sau mai mulți; acceptabil: 2; slab: 1; foarte slab: 0.
- **Mediu, Resurse, Trafic**: fără verdict de culoare; cartela arată câte noduri raportează date.

Butonul **Doar probleme** păstrează doar nodurile judecate slabe sau foarte slabe. Butonul (i) din bara de sus vă reamintește aceste culori și limite pentru fila selectată.

Atingerea unui nod deschide detaliile sale. Acolo puteți vedea aceleași date în patru moduri: **Linie** (cu zone colorate), **Indicator**, **Bare** și **Hartă de căldură**, iar pentru baterie, SNR și utilizarea canalului și o bandă **Timp în fiecare stare**. Pictograma **Rezumat** din bara de sus deschide un rezumat general al rețelei cu grafice; îl puteți trimite sau salva ca PDF, pagină HTML, Markdown, text sau CSV.

### Rolurile nodurilor

Nodurile pot fi configurate cu roluri diferite, care influențează comportamentul lor în mesh:

| Rol | Descriere |
|------|-------------|
| Client | Nod standard pentru utilizator final |
| Client Base | Tratează traficul nodurilor favorite cu prioritate Router Late; tot celelalt trafic ca Client |
| Client Mute | Primește, dar nu retransmite |
| Client Hidden | Ca Client Mute, plus se ascunde din lista nodurilor |
| Router | Prioritizează redirecționarea mesajelor; rămâne treaz pentru a retransmite |
| Router Late | Nod de infrastructură care retransmite o singură dată, dar doar după toate celelalte moduri (asigură acoperire suplimentară) |
| ~~Router Client~~ | ⚠️ **Învechit** (eliminat în firmware 2.3.15) — nu mai poate fi selectat; folosiți Router sau Client |
| ~~Repeater~~ | ⚠️ **Învechit** (eliminat în firmware 2.7.11) — nu mai poate fi selectat; folosiți Router |
| Tracker | Optimizat pentru raportarea poziției la intervale regulate |
| Sensor | Optimizat pentru raportarea telemetriei |
| TAK | Funcționează împreună cu sistemele TAK (trimite/primește CoT) |
| TAK Tracker | Doar raportarea poziției TAK |
| Lost and Found | Trimite poziția sa pe canalul implicit ca mesaj text la intervale regulate, pentru a ajuta la recuperarea unui nod pierdut |

### Alegerea unui rol

Majoritatea utilizatorilor ar trebui să păstreze rolul implicit **Client**. Luați în considerare un alt rol când:

- **Router** — aveți un nod într-un loc fix, ridicat, cu alimentare sigură (acoperiș, deal). Routerele rămân treze permanent ca să retransmită mesajele altora și sunt esențiale pentru extinderea acoperirii mesh. Nu folosiți Router pe noduri portabile alimentate de baterie.
- **Router Late** — un nod de infrastructură care retransmite mereu pachetele o singură dată, dar doar după ce toate celelalte moduri de rutare și-au văzut rândul. Oferă acoperire suplimentară pentru grupurile locale, fără să concureze cu routerele principale.
- **Client Base** — tratează traficul de la și către nodurile dvs. favorite cu prioritate Router Late (asigurând că acele mesaje primesc acoperire suplimentară de retransmitere), iar tot restul îl tratează ca un Client obișnuit.
- **Client Mute** — doriți să primiți traficul mesh, dar fără să contribuiți la retransmitere. Util pentru noduri doar de monitorizare sau pentru a reduce aglomerarea în zonele dense.
- **Tracker** — un nod nesupravegheat al cărui unic scop este difuzarea poziției GPS (de exemplu, un vehicul, un animal de companie sau un bun). Intră în repaus între difuzări, ca să economisească bateria.
- **Sensor** — un nod nesupravegheat care raportează telemetrie de mediu (temperatură, umiditate, calitatea aerului). Are un profil de consum asemănător cu Tracker.
- **TAK / TAK Tracker** — necesare doar dacă funcționați împreună cu sisteme ATAK/WinTAK. Vezi [Integrarea TAK](tak) pentru detalii.

> 💡 **Sfat:** Mesh-ul funcționează cel mai bine când majoritatea nodurilor sunt **Client** sau **Router**. Prea multe noduri Client Mute reduc reziliența mesh-ului; prea multe routere într-o zonă densă pot cauza aglomerare. O regulă practică: un Router la 5–10 Clienți din zona dvs.

### Indicatoarele de securitate

Fiecare nod are o pictogramă de securitate lângă nume în lista nodurilor. Atingeți-o ca să citiți ce înseamnă și alegeți **Arată toate semnificațiile** din acea fereastră pentru legenda completă. Ecranul de detalii arată aceeași stare în cuvinte, ca un rând **Securitate** care deschide aceeași fereastră.

| Pictogramă | Înseamnă | Afișată pentru |
|------|-----------|-----------|
| Persoană cu scut bifat (verde) | **Contact verificat** — ați verificat cheia acestui nod față în față, schimbând coduri QR de contact, deci identitatea sa este confirmată. Cea mai puternică încredere arătată în listă. Nodul dvs. conectat o are și el | Orice versiune de firmware |
| Pictograma nodurilor cu scut bifat (verde) | **Nod semnat** — acest nod își semnează difuzările cu cheia sa de identitate, deci identitatea sa este consecventă în timp, dar nu ați verificat-o față în față. Pe firmware 2.8 pictograma apare doar din versiune, înainte de a fi auzită vreo difuzare semnată | Firmware 2.8 sau mai nou și orice nod a cărui difuzare semnată a verificat-o nodul dvs. |
| 🔒 Lacăt închis (verde) | **Criptare cu cheie publică**: o cheie publică este salvată și se potrivește, deci mesajele directe către acest nod sunt criptate, cu excepția cazului în care nodul dvs. este licențiat | Firmware înainte de 2.8 sau nicio versiune raportată |
| 🔓 Lacăt deschis (galben) | **Fără cheie publică**: nu a fost primită nicio cheie publică pentru acest nod, deci nu i se poate trimite mesaj direct decât dacă nodul dvs. este licențiat. Folosiți **Solicită informațiile utilizatorului** pe pagina de detalii a nodului ca să cereți una | Firmware înainte de 2.8 sau nicio versiune raportată |
| Cheie tăiată (roșu) | **Cheie publică nepotrivită** — după ce a fost salvată o cheie, a sosit pentru acest nod o altă cheie. Verificați înainte de a avea încredere | Orice versiune de firmware |

Fiecare nod cu firmware 2.8 sau mai nou își semnează difuzările, deci pe acel firmware starea semnată este cea de bază, iar lacătele nu se mai arată.

Mesajele directe folosesc criptarea cu cheie publică, deci nodul dvs. are nevoie de cheia publică a celuilalt nod înainte să poată trimite unul. Refuză trimiterea în loc să revină la criptarea de canal. Un nod licențiat (Ham) nu are nevoie de cheie: nu criptează niciodată, deci mesajele sale directe pleacă necriptate, iar doar un nod licențiat le acceptă. Cheile sosesc în informațiile nodului, de aceea un lacăt deschis se rezolvă de obicei singur, odată ce nodul respectiv este auzit corect.

O nepotrivire nu înlocuiește niciodată cheia pe care o aveți deja. Aplicația păstrează prima cheie înregistrată și o refuză pe cea nouă, așa cum face și firmware-ul, astfel încât o informație de nod rătăcită sau ostilă nu poate strica în tăcere mesajele criptate către un contact. Pagina de detalii a nodului arată ambele chei, **Cheia publică salvată** și **Cheie publică nouă**; țineți apăsat pe oricare ca să o copiați.

Pe firmware 2.8, numărul nodului este derivat din cheia publică, dar o cheie care produce un număr ales este ușor de generat, deci un număr care se potrivește nu dovedește nimic. Când ambele chei produc numărul nodului, avertismentul o spune.

Comparați ambele chei cu proprietarul înainte să aveți încredere în vreuna. Abia după ce proprietarul confirmă cheia nouă, de exemplu după resetarea unui nod cu firmware mai vechi de 2.8, țineți apăsat nodul cât timp sunteți conectat la dispozitivul dvs., alegeți **Șterge** și lăsați cele două noduri să schimbe din nou cheile. Dacă o ștergeți mai devreme, nodul dvs. va avea încredere în cheia pe care o aude prima, care poate să nu fie cheia proprietarului.

## Acțiuni rapide

Din lista nodurilor, puteți:
- **Atingeți** un nod ca să vedeți pagina sa de detalii
- **Apăsați și țineți** pentru acțiuni rapide:
  - **Mesaj**, ca să deschideți un mesaj direct
  - **Setează numele afișat**, ca să dați nodului un [nume local](#nume-afișate)
  - **Adaugă la favorite** sau **Scoate din favorite**
  - **Dezactivează notificările** sau **Activează notificările**, afișate doar când nodul dvs. a raportat firmware 2.7.18 sau mai nou
  - **Trasare rută**, care scrie **Trasare rută în** *N* **s** și rămâne dezactivată timp de 10 secunde după orice cerere de trasare a rutei
  - **Deschide busola**, pentru un nod cu poziție
  - **Deschide vederea mesh**, pentru un nod cu poziție, pe un telefon care acceptă [vederea mesh AR](map-and-waypoints#vizualizarea-mesh-ar)
  - **Ignoră** sau **Scoate din ignorate**
  - **Șterge**

Cât timp un nod este ignorat, acțiunile sale de favorit, mesaj, trasare a rutei și ștergere sunt dezactivate.

Dacă apăsați și țineți **propriul nod**, primiți un meniu al său, cu doar aceste acțiuni, fiecare afișată doar cât timp nodul este conectat:

- **Actualizează starea** deschide ecranul de setări Utilizator cu cursorul deja în câmpul Mesajul de stare. Necesită firmware 2.7.20 sau mai nou, cu modulul Mesaj de stare inclus. Vezi [Setări — Dispozitiv și utilizator](settings-radio-user) pentru câmpul în sine.
- **Modifică numele** deschide [Setări — Dispozitiv și utilizator](settings-radio-user), unde schimbați numele pe care nodul dvs. îl difuzează tuturor.
- **Trimite contactul** deschide [fereastra contactului](#trimiterea-unui-contact), pe firmware 2.6.8 sau mai nou.

## Trimiterea unui contact

Pe ecranul de detalii al unui nod, atingeți **Trimite contactul** ca să obțineți un link și un cod QR pentru acel nod. Din aceeași fereastră, **Trimite linkul** deschide foaia de partajare Android cu codul QR atașat ca imagine, astfel încât persoana căreia i-o trimiteți o poate scana de pe alt ecran (pe calculator, **Salvează codul QR** salvează codul ca PNG), **Scrie pe etichetă NFC** îl salvează pe o etichetă NFC inscriptibilă, iar **Copiază** îl pune în clipboard. Cât timp această fereastră este deschisă și în fața dvs., telefonul oferă același link și oricărui cititor NFC, deci cineva poate lua contactul apropiind telefonul de al dvs., fără nicio etichetă.

Trimiterea propriului contact în acest fel îl marchează ca verificat față în față, deci cine îl importă vede pictograma **Contact verificat**, nu pe cea de semnat. Retransmiterea contactului altcuiva transmite doar ce înregistrase deja aplicația dvs. despre acesta.

### Tipărirea unei etichete cu numele

Pe un telefon Android cu Bluetooth, **Tipărește eticheta** din aceeași fereastră tipărește contactul ca etichetă cu numele pe o imprimantă de etichete Niimbot D110, încărcată cu etichete decupate de 12 mm, sau pe un Niimbot B1, încărcat cu etichete decupate de 50 mm lățime. Eticheta conține codul QR al contactului, numele său scurt și lung și ID-ul nodului. Pe un D110, un nume scurt care este un singur emoji stă în dreapta ca un ac, iar numele lung devine linia mare.

Foaia de tipărire arată eticheta așa cum va fi tipărită. Alegeți **Lungime etichetă** ca să se potrivească rolei: 30 mm sau 40 mm pe un D110, unde o etichetă de 40 mm adaugă o bandă de antet, iar 30 mm, rotund de 50 mm sau 80 mm pe un B1. Un B1 tipărește un card cu o bandă de antet în partea de sus, numele și ID-ul nodului în stânga și codul QR în dreapta; cardul de 80 mm este același, doar mai mare. O etichetă rotundă are banda în partea de sus, numele scurt deasupra codului QR, iar numele lung și ID-ul nodului sub el. Foaia așază eticheta pentru D110 până când este conectată o imprimantă B1, iar de atunci pentru imprimanta folosită ultima dată. Porniți imprimanta, închideți aplicația Niimbot dacă este deschisă și atingeți imprimanta când apare sub **Imprimantă**, apoi atingeți **Tipărește**. Aplicația ține minte lungimea și imprimanta și se reconectează la acea imprimantă data următoare, când aceasta este pornită și foaia este deschisă. Imprimanta are propria conexiune Bluetooth, deci nodul dvs. rămâne conectat.

Un nume lung care ar face codul QR prea dens ca să fie scanat este scurtat doar în interiorul codului, nu pe etichetă. Un nume prea lung ca să încapă pe etichetă este tăiat cu puncte de suspensie (…). Când imprimanta se oprește, foaia spune de ce, de exemplu un capac deschis sau lipsa etichetelor.

Ca să adăugați contactul altcuiva, folosiți butonul de import din lista nodurilor și alegeți **Scanează codul QR al contactului**, **Scanează contactul prin NFC** sau **Introdu linkul contactului**. Aplicația vă cere să confirmați cu **Importați contactul?** și vă avertizează când contactul este deja al dvs.

## Nume afișate

Puteți da oricărui nod un nume afișat local, care înlocuiește numele său lung în lista nodurilor, în detaliile nodurilor, mesaje, notificări, hărți și în widgetul de urmărire a nodurilor. Setați-l din meniul nodului, apăsat lung (**Setează numele afișat**), sau din cartela **Nume afișat** din detaliile nodului. Salvarea unui nume gol îl șterge. Numele sunt limitate la 36 de octeți UTF-8, aceeași limită ca la aplicația Apple.

Avatarul arată mereu numele scurt difuzat al nodului. Cât timp este setat un nume afișat, detaliile nodului arată numele lung difuzat al nodului într-un rând **Nume lung** sub nume, astfel încât numele real să rămână vizibil.

Numele afișate sunt stocate doar pe acest dispozitiv. Nu sunt niciodată trimise prin mesh și nu sunt predate altei aplicații, astfel încât codurile QR, partajarea contactelor, deschiderea unei poziții într-o aplicație de hărți, precum și exporturile mesajelor, bazei de noduri și GPX folosesc toate numele reale ale nodului. Copiile de rezervă ale aplicației includ numele afișate, la fel ca notițele. Ștergerea unui nod șterge și numele său afișat.

Propriul nod poate avea și el un nume afișat, din cartela sa **Nume afișat**. Elementul **Modifică numele** din meniul apăsat lung al propriului nod face altceva: schimbă numele pe care nodul dvs. îl difuzează tuturor.

## Filtrare și sortare

### Căutare text

Scrieți în câmpul **Filtrează** ca să filtrați nodurile după numele lung, numele scurt, ID-ul nodului (în hexazecimal sau zecimal) sau mesajul de stare. Lista se actualizează pe măsură ce scrieți, iar rândul de deasupra câmpului numără nodurile online, afișate și în total.

### Comutatoare de filtrare

Butonul de sortare de la capătul câmpului de căutare deschide un meniu cu opțiunile de sortare sub **Sortează după** și aceste comutatoare sub **Filtrează după**.

| Filtru | Descriere |
|--------|-------------|
| **Ascunde nodurile offline** | Arată doar nodurile auzite în ultimele 2 ore |
| **Arată doar nodurile directe** | Arată doar nodurile auzite direct de nodul dvs. prin LoRa, fără niciun releu între ele. Nodurile auzite prin MQTT sunt lăsate afară |
| **Include necunoscute** | Arată nodurile care nu au trimis încă informațiile utilizatorului. **Activat implicit**, ca un nod auzit înainte să sosească informațiile sale să rămână vizibil; acestea au o insignă care marchează că sunt incomplete și nu li se poate trimite mesaj direct până când informațiile utilizatorului nu aduc o cheie publică, cu excepția cazului în care nodul dvs. este licențiat, iar atunci mesajul îl acceptă doar un nod licențiat |
| **Exclude infrastructura** | Ascunde nodurile cu rol de infrastructură (Router, Router Late, Client Base și nodurile vechi Repeater) și orice nod căruia nu i se poate trimite mesaj, indiferent de rol |
| **Exclude MQTT** | Ascunde nodurile auzite doar prin puntea MQTT de internet |
| **Ascunde nodurile nemaiauzite** | Ascunde nodurile pe care nodul dvs. nu le-a auzit de la schimbarea setărilor LoRa. Dezactivat implicit și nu face nimic dacă nodul dvs. nu rulează firmware 2.8.1 sau mai nou |
| **Doar semnate** | Arată doar nodurile ale căror difuzări semnate le-a auzit și verificat efectiv nodul dvs. Mai strict decât pictograma: un nod pe 2.8 apare semnat după versiunea sa de firmware înainte să sosească vreo difuzare semnată, iar un contact verificat față în față pe un firmware mai vechi nu este semnat deloc |
| **Doar criptate** | Arată nodurile pentru care există o cheie publică potrivită, cheia de care are nevoie un mesaj direct criptat. Un nod cu nepotrivire de chei este exclus |
| **Arată doar nodurile ignorate** | Înlocuiește lista cu nodurile pe care le-ați ignorat. Toate celelalte noduri sunt ascunse cât timp este activat, iar în partea de sus a listei apare un banner care vă duce înapoi |

### Noduri nemaiauzite cu setările curente

Când setările LoRa ale nodului dvs. se schimbă — un alt preset, regiune sau slot de frecvență — nodurile auzite cu setările vechi rămân în listă, dar nu mai pot fi atinse. Pe firmware 2.8.1 sau mai nou, aplicația le marchează cu ora ultimei auziri portocalie și cu pictograma semnalului tăiată și arată un banner în partea de sus a listei: **N noduri nemaiauzite cu setările LoRa actuale**. Numărul nu include favoritele dvs., nodul dvs. și nodurile auzite doar prin MQTT.

Bannerul oferă două acțiuni:

- **Păstrează** închide bannerul și lasă fiecare nod la locul său. Aplicația reține alegerea pentru fiecare dintre acele noduri, deci bannerul revine doar pentru nodurile pe care nu le-ați păstrat. Un nod păstrat pe care nodul dvs. îl aude din nou este uitat și este numărat din nou după o schimbare ulterioară a setărilor.
- **Șterge** vă cere confirmare, apoi șterge fiecare nod numărat de banner.

**Șterge** este o ștergere în masă și nu există anulare, deci folosiți **Păstrează** dacă așteptați să reveniți la setările vechi. Nodurile șterse reapar dacă nodul dvs. le aude din nou.

Filtrul **Ascunde nodurile nemaiauzite** face aceeași ascundere fără să șteargă nimic.

### Opțiuni de sortare

| Sortare | Descriere |
|------|-------------|
| **Ultima auzire** | Nodurile auzite cel mai recent primele |
| **A-Z** | Sortate după numele lung al nodului |
| **Distanță** | Nodurile cele mai apropiate primele (necesită partajarea pozițiilor) |
| **Hopuri distanță** | Cel mai puțin hopuri de releu primele |
| **Canal** | Grupate după indexul canalului |
| **prin MQTT** | Grupate după MQTT față de auzite de nod |
| **prin favorite** (implicit) | Nodurile favorite primele, apoi restul |

## Noduri pe hop

Atingeți pictograma histogramei de hopuri din bara de sus a listei nodurilor ca să deschideți **Noduri pe hop**, un grafic cu bare al câte noduri se află la fiecare distanță în hopuri (0 = direct, 1 = la un releu distanță, și așa mai departe). Filtrați graficul după o fereastră a ultimei auziri — **Toate**, **1 oră**, **8 ore** sau **24 h** — ca să comparați ultima oră cu o perioadă mai lungă și să evaluați cât de aglomerat și cât de întins este mesh-ul dvs. local.

## Detaliile nodului

Atingerea unui nod deschide vederea de detalii cu informații complete. Vezi [Măsurători ale nodului](node-metrics) pentru detalii complete despre măsurători și telemetrie.

Calitatea semnalului se evaluează în raport cu presetul modemului dvs. Același SNR poate fi bun pe un preset cu rază lungă și slab pe unul mai rapid. Culorile SNR din traseul rutei și din informațiile vecinilor folosesc și ele acel preset. Textul RSSI are propriile culori de intensitate; el influențează evaluarea calității doar când este disponibilă și o citire a nivelului de zgomot.

Cartela Detalii conține numele scurt al nodului, rolul, mesajul de stare, ID-urile, ora ultimei auziri, hopurile până la nod, timpul de funcționare, SNR și RSSI, transportul pe care a fost auzit ultima dată, starea sa de **Securitate** și cheia sa publică:

![Secțiunea detaliilor nodului](../../assets/screenshots/nodes_detail_section.png)

Indicatoarele de stare din linie arată principalele măsurători dintr-o privire:

| Indicator | Captură de ecran |
|-----------|------------|
| Calitatea semnalului | ![Semnal](../../assets/screenshots/nodes_signal_info.png) |
| Nivelul bateriei | ![Baterie](../../assets/screenshots/nodes_battery_info.png) |
| Numărul de hopuri | ![Hopuri](../../assets/screenshots/nodes_hops_info.png) |
| Ultima auzire | ![Ultima auzire](../../assets/screenshots/nodes_last_heard.png) |
| Distanța | ![Distanță](../../assets/screenshots/nodes_distance_info.png) |

### Starea suportului hardware

Când hardware-ul unui nod este recunoscut, vederea de detalii numește dispozitivul și marchează starea sa de suport, preluată din registrul de dispozitive al proiectului original, nu din aplicație:

| Marcaj | Înseamnă |
| --- | --- |
| Rozetă (verde) | **Suportat** — hardware pe care proiectul original îl susține activ |
| Cheie fixă (albastru deschis) | **Hardware al creatorilor independenți** — construit și testat de un creator independent, arătat ca o treaptă separată, indiferent dacă proiectul l-a promovat deja sau nu |
| Neverificat (roșu) | **Suportat de comunitate** — hardware pe care proiectul nu îl susține activ, inclusiv plăci vechi |

Eticheta însoțește mereu marcajul, deci starea nu este transmisă doar prin culoare.

### Model 3D al dispozitivului

Când programatorul web Meshtastic are un model 3D al hardware-ului nodului, imaginea dispozitivului de pe ecranul de detalii are o insignă 3D. Atingeți-o ca să deschideți modelul pe tot ecranul, unde o glisare îl rotește. Pe versiunile Google Play, **Vezi în spațiul tău** plasează modelul pe o suprafață reală, la dimensiune reală, prin ARCore, iar pe Android 10 și mai nou butonul de declanșare salvează vederea în Imagini/MT_SW. Versiunile FOSS și pentru calculator arată modelul fără vederea AR.

Modelul poate fi rotit și în browser și pe iPhone și iPad, tot fără vizualizarea AR.

Butonul banană (**Banană pentru comparație**) pune o banană de dimensiune reală lângă dispozitiv, în vizualizatorul de modele și în vederea AR. Banana are 185 mm (7,3 in) înălțime, deci arată cât de mare este dispozitivul. Se dezactivează de fiecare dată când deschideți modelul.

### Linkuri pentru dispozitive („Vreau unul”)

Când hardware-ul unui nod este recunoscut, vederea de detalii arată o secțiune pliabilă **„Vreau unul”** cu linkuri către locuri unde puteți cumpăra sau afla mai multe despre acel dispozitiv: pagina de produs a producătorului, variantele produsului și anunțurile din piețele regionale (precum AliExpress, Amazon și magazinele partenere), filtrate pentru țara dvs. Fiecare link se deschide prin serviciul de redirecționare `msh.to`. Dispozitivele fără linkuri potrivite nu afișează secțiunea.

Un catalog complet, care poate fi parcurs, cu toate linkurile este disponibil și la **Setări → Linkuri pentru dispozitive**. Elementul este ascuns cât timp aveți deschise Setările pentru un nod de la distanță.

Unele dintre aceste linkuri sunt linkuri de afiliere. Ambele locuri o spun deasupra linkurilor: linkurile de produse pot fi linkuri de afiliere, iar achizițiile pot aduce Meshtastic un comision.

### Shell de la distanță

**Deschide terminalul**, din cartela **Administrare** a nodului, deschide un shell pe un nod Linux care rulează `meshtasticd` 2.8.2 sau mai nou, transportat prin mesh. Nodul îl acceptă doar de la un nod a cărui cheie publică este în lista sa **Securitate → Cheie admin**, aceeași listă pe care o folosește administrarea de la distanță. Shell-ul este dezactivat până când operatorul nodului îl activează, cu `DMShell: true` sub `Security` în fișierul său `config.yaml`. Aplicația pornește mai întâi sesiunea de administrare dacă nu există una, iar titlul cartelei arată dacă este activă. Rândul poate apărea pe orice nod `meshtasticd` înainte ca aplicația să cunoască versiunea de firmware; un nod mai vechi refuză shell-ul când se deschide. Terminalul ocupă toată fereastra. Dacă nodul nu răspunde niciodată, ecranul o spune după un minut; un nod cu shell-ul dezactivat nu răspunde deloc.

Mesh-ul transportă câteva sute de octeți pe secundă, iar terminalul este construit în jurul acestui lucru:

- Odată ce nodul a repetat primul caracter al unei linii, ceea ce tastați apare **subliniat** la cursor până când nodul îl repetă înapoi. La un prompt care nu repetă, cum este o parolă, nu se arată nimic din ce tastați; în modul linie, caseta de comenzi își ascunde textul și îl ține departe de istoric.
- Subtitlul arată timpul de dus-întors măsurat. Când nodul încetează să răspundă, o linie din partea de sus a terminalului spune cât timp a trecut de la ultima auzire.
- Cele două rânduri de taste suplimentare oferă **ESC**, **TAB**, săgeți, **HOME**, **END**, **PGUP** și **PGDN**. **CTRL** și **ALT** sunt lipicioase: atingeți o dată ca să se aplice la următoarea tastă, de două ori ca să rămână blocate, a treia oară ca să se elibereze. **CTRL** apoi **c** întrerupe o comandă în curs. Ctrl și Alt de la o tastatură hardware funcționează ca de obicei.
- **Modul linie**, din meniul **⋮**, vă oferă o casetă de comenzi: fiecare comandă pleacă într-o singură transmisie, **↑** și **↓** reamintesc comenzile anterioare fără a întreba nodul, iar cipurile oferă comenzi frecvente pentru o gazdă `meshtasticd`. Este cea mai ieftină cale de a folosi shell-ul pe un mesh aglomerat.
- Meniul **⋮** lipește și din clipboard și schimbă dimensiunea textului.

Culorile, liniile de progres și `clear` se afișează ca într-un terminal de calculator. Programele pe tot ecranul, cum sunt `vi` sau `top`, redesenează tot ecranul la fiecare tastă, ceea ce mesh-ul nu poate transporta, deci terminalul arată în schimb o notificare.

## Când nu apare niciun nod

Lista rămâne goală până când nodul dvs. aude un alt nod.

- **Niciun dispozitiv conectat** — aplicația nu este conectată la un nod. Vezi [Conexiuni](connections).
- **Se caută noduri** — nodul este conectat și ascultă, dar încă nu a sosit nimic. Verificați că regiunea și presetul modemului se potrivesc cu mesh-ul din jurul dvs. și lăsați activat **Include necunoscute**, ca un nod care nu și-a trimis încă numele să apară totuși. Vezi [Setări — Dispozitiv și utilizator](settings-radio-user).
- Un nod pe care îl așteptați lipsește — verificați comutatoarele de filtrare. **Arată doar nodurile directe**, **Exclude MQTT** și **Exclude infrastructura** ascund fiecare o categorie întreagă de noduri.

## Subiecte înrudite

- [Măsurători ale nodului](node-metrics) — panouri detaliate de telemetrie pentru fiecare nod
- [Mesaje și canale](messages-and-channels) — trimiteți un mesaj direct unui nod
- [Hartă și repere](map-and-waypoints) — vedeți pozițiile nodurilor pe hartă
- [Descoperirea mesh-ului local](discovery) — trasarea rutei și informațiile despre vecini pentru explorarea topologiei
- [Măsurătorul semnalului](signal-meter) — înțelegeți ce înseamnă barele semnalului
