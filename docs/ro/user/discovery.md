---
title: Descoperirea locală a mesh-ului
parent: Ghidul utilizatorului
nav_order: 12
last_updated: 2026-11-20
description: Explore your mesh network — the Local Mesh Discovery scanner, traceroute paths, neighbor maps, and node discovery tools.
aliases:
  - discovery
  - local-mesh-discovery
  - mesh-discovery
  - local-discovery
  - network-scan
  - traceroute
  - neighbor-info
---

# Descoperirea locală a mesh-ului

Instrumentele de descoperire vă ajută să înțelegeți **cum** este conectată rețeaua dvs. mesh — care noduri se pot auzi între ele, ce drumuri urmează mesajele și unde există blocaje sau legături slabe.

Aplicația oferă două abordări complementare:

- **Descoperirea locală a mesh-ului (Scanerul)** — un mod automat care trece nodul conectat prin diferite prefixe LoRa, ascultă pe fiecare și clasifică prefixul care funcționează cel mai bine la locația dvs.
- **Explorarea manuală** — traceroute, Informațiile despre vecini și lista de noduri, pe care le puteți folosi oricând pentru a investiga anumite drumuri și topologia.

## Descoperirea locală a mesh-ului (Scanerul)

Descoperirea locală a mesh-ului este un mod dedicat de scanare, care vă ajută să găsiți cel mai bun prefix de modem LoRa pentru locația dvs. și să vedeți ce noduri sunt active pe fiecare prefix. Trece nodul conectat prin unul sau mai multe prefixe alese de dvs., rămâne pe fiecare un timp fix — ascultă un anumit interval — pentru a colecta pachete, apoi analizează și clasifică rezultatele.

Conectați nodul, apoi deschideți **Setări → Avansat → Descoperirea locală a mesh-ului**. Pe Android, secțiunea **Avansat** apare doar pentru un nod conectat local, niciodată prin administrarea de la distanță, și rămâne estompată până când aplicația termină de citit configurația nodului. Pe un dispozitiv administrat, intrările sale sunt dezactivate, cu excepția **Panoului de depanare**, care citește jurnalele locale ale aplicației și rămâne disponibil. Pe desktop, Descoperirea locală a mesh-ului are propria intrare pe ecranul Setări, fără această restricție.

Descoperirea schimbă setările LoRa ale nodului cât timp scanează, apoi restabilește configurația inițială când se termină.

Fiecare prefix este scanat pe mesh-ul public: slotul de frecvență implicit pentru acel prefix, decodat cu canalul public implicit. Dacă nodul dvs. folosește un slot de frecvență personalizat, scanarea folosește slotul implicit și vă readuce slotul la final. Dacă canalul principal are un nume sau o cheie personalizată, scanarea trece pe canalul public implicit înainte de prima schimbare de prefix și vă restabilește canalul când scanarea se încheie — fie că se termină, fie că o opriți, fie că eșuează. Schimbările de canal nu repornesc nodul, deci se întâmplă imediat, la începutul și la sfârșitul scanării.

### Configurarea unei scanări

Înainte de pornire, configurați aceste comenzi:

| Comandă | Descriere |
|---------|-------------|
| **Prefixe LoRa** | Selectați unul sau mai multe prefixe de scanat. Descoperirea rămâne pe fiecare prefix selectat, pe rând. |
| **Durata ascultării** | Timpul de ascultare pe fiecare prefix. Alegeți din 1, 5, 15, 30, 45, 60, 90, 120 sau 180 de minute. Duratele mai lungi colectează mai multe pachete și oferă o imagine mai clară, dar durează mai mult. |
| **Păstrați ecranul treaz** | Menține ecranul aprins pe durata scanării. Scanarea în sine ține o blocare de trezire a procesorului pe toată durata și afișează o notificare **Scanarea prefixelor LoRa…**, deci continuă să colecteze cu ecranul stins sau cu aplicația în fundal. |

Butonul **Porniți scanarea** rămâne dezactivat — cu o explicație a motivului — până când scanarea poate rula. Motivele obișnuite pentru care este dezactivat:

- Nodul **nu este conectat**.
- **Niciun prefix** nu a fost selectat pentru scanare.
- Prefixul selectat folosește **2,4 GHz**, pe care hardware-ul dvs. nu îl acceptă.

### Progresul în timp real

Cât timp rulează o scanare, Descoperirea afișează etapa curentă:

| Etapă | Ce se întâmplă |
|-------|------------------|
| **Pregătirea scanării** | Se salvează configurația LoRa actuală și canalul principal, iar aplicația se pregătește pentru scanare. |
| **Trecerea la <prefix>** | Nodul trece la următorul prefix de testat. |
| **Reconectare pe <prefix>** | Se restabilește conexiunea după schimbarea prefixului. |
| **Ascultare pe <prefix>** | Se ascultă pe prefixul curent pentru a colecta pachete, cu o numărătoare inversă până la pasul următor. |
| **Analiza rezultatelor** | Se prelucrează pachetele colectate și se clasifică prefixele. |
| **Restabilirea prefixului inițial** | Vă readuce configurația LoRa originală. |
| **Anularea scanării** | Ați atins **Oprește scanarea**; rezultatele parțiale se salvează înainte de restabilirea prefixului inițial. |
| **Scanare eșuată: <motiv>** | Scanarea nu a putut continua — cel mai adesea nodul nu a revenit în decurs de un minut de la o schimbare de prefix. Rezultatele adunate până atunci se salvează, iar prefixul original este restabilit automat. |

![Numărătoarea inversă a ascultării, cu timpul rămas pe prefixul curent](../../assets/screenshots/discovery_dwell_progress.png)

Dacă o scanare este întreruptă — aplicația se închide sau nodul dispare —, aplicația restabilește prefixul și canalul principal inițiale la următoarea reconectare la acel nod și vă anunță că a făcut acest lucru. Reconectați același nod pentru a permite acest lucru; până atunci, nodul rămâne pe prefixul și canalul pe care le-a lăsat scanarea.

### Citirea rezultatelor

Când scanarea se încheie, Descoperirea prezintă câte un card de rezultat pentru fiecare prefix testat, plus un rezumat general.

![Cardul de rezultat pentru un prefix, cu clasamentul și metricile colectate](../../assets/screenshots/discovery_preset_result.png)

Metricile includ:

| Metrică | Ce vă spune |
|--------|-------------------|
| Starea RF | Calitatea generală a mediului radio pe acel prefix. |
| Utilizarea canalului | Cât de aglomerate au fost undele radio în timpul ascultării. |
| Timpul de emisie | Timpul de transmisie observat. |
| Noduri directe și prin releu | Câte noduri mesh au fost auzite direct și câte prin releu. |
| Pachete greșite / duplicate | Numărul de pachete corupte și repetate, care indică aglomerare sau interferență. |

Funcții suplimentare disponibile din rezultate:

- **Istoricul scanărilor** — sesiuni salvate la care puteți reveni; vizualizați sau ștergeți scanările trecute.
- **Harta descoperirii** — o hartă a nodurilor găsite în timpul scanării.
- **Exportul raportului** — exportați un raport ca PDF pe Android sau ca text pe celelalte platforme.

Pe versiunile **Google Play**, Descoperirea poate genera un rezumat AI pe dispozitiv (Gemini Nano) al rezultatelor dvs. Versiunile FOSS folosesc mereu rezumatul algoritmic, deoarece această variantă nu include dependența proprietară ML Kit, astfel încât fiecare versiune oferă o interpretare ușor de citit a scanării.

## Mesh Beacon

Mesh Beacon permite nodurilor să invite alte noduri să se alăture mesh-ului lor. Un nod-far transmite periodic o invitație — opțional, anunțând un canal, o regiune și un prefix de modem — pe care o pot auzi nodurile din apropiere chiar înainte de a avea o configurație comună.

Configurați-l din **Setări → Configurare modul → Mesh Beacon**. Intrarea apare doar pe nodurile cu firmware 2.8.0 sau mai nou. Un rând **Regiune** doar pentru citire, în partea de sus a ecranului, arată regiunea pe care o anunță balizajul: această regiune și prefixul sunt mereu cele folosite de nodul însuși, deci o baliză nu poate invita pe nimeni la setări pe care nodul dvs. nu le folosește.

- **Ascultă balizele** — primește invitațiile transmise de alte noduri.
- **Transmite o baliză** — anunță periodic acest mesh nodurilor din apropiere, cu un **Mesaj** opțional de până la 60 de octeți, un **Interval de transmitere** ales dintr-o listă de intervale fixe între 1 și 72 de ore și un **Canal oferit** ales din canalele propriului nod. Canalul oferit este obligatoriu și implicit este canalul principal. Prin administrarea de la distanță, selectorul oferă doar canalul principal.
- **Ținte de transmitere** — unde transmite efectiv balizajul. Lista are mereu cel puțin un rând: primul este chiar transmisia balizei, nu un rând în plus. Fiecare rând alege un **Canal** și un **Prefix de transmitere**. **Adaugă ținta** adaugă un rând, iar **Elimină ținta** șterge unul — eliminarea ultimului rând îl înlocuiește cu unul nou, implicit, în loc să golească lista.

Două condiții blochează configurarea balizei:

- **Nodul nu are o regiune setată.** Ecranul nu arată decât *Setați regiunea dispozitivului dvs. radio înainte de a configura o baliză.* Setați mai întâi regiunea în **Setări → LoRa**.
- **Nodul folosește setări LoRa personalizate.** O baliză anunță un prefix de modem pe care alții să se alăture, deci un nod cu **Folosește prefixul** dezactivat nu are un prefix standard de oferit. În această stare **Transmite o baliză** poate fi dezactivat, dar nu activat, iar setările de transmitere sunt doar pentru citire. Ascultarea balizelor nu este afectată.

Invitațiile primite apar ca cartonașe **Invitații mesh** pe ecranul Descoperirii. Fiecare card arată mesajul expeditorului, plus canalul oferit, regiunea, prefixul și calitatea semnalului, cu aceste acțiuni:

- **Alăturați-vă** — treceți pe canalul și prefixul oferite (reglează din nou nodul și îl repornește). Când oferta corespunde slotului dvs. de frecvență curent, o acțiune **Adaugă canalul** îl adaugă fără repornire.
- **Descoperiți** — porniți o scanare a Descoperirii cu prefixul oferit, ca să puteți cerceta acel mesh înainte de a vă alătura (apare doar când balizajul oferă un prefix).
- **Ignorați** — ignorați invitația.

Canalele anunțate de balize apar și în configurarea scanării, la **Canale de baliză** — selectați unul pentru a-l include ca țintă de scanare.

O invitație către un mesh pe care nodul dvs. este deja nu se afișează: nu apare card, nu apare notificare și nu apare intrarea **Canale de baliză**. Un canal este considerat deja al dvs. doar când atât numele, cât și cheia lui corespund unui canal de pe nodul dvs. — același nume cu altă cheie înseamnă alt mesh, deci acea invitație ajunge totuși la dvs.

## Explorarea manuală

Următoarele instrumente sunt disponibile oricând din listele de noduri și din ecranele de detalii ale nodurilor. Folosiți-le pentru a investiga anumite drumuri și a construi o imagine a topologiei, alături de sau în locul unei scanări complete.

### Traceroute

Traceroute arată drumul exact pe care îl parcurge un mesaj de la nodul dvs. până la oricare alt nod din mesh, ceea ce îl face primul instrument la care să apelați când depanați probleme de conectivitate.

#### Rularea unui traceroute

1. Accesați **Noduri** și atingeți nodul pe care doriți să-l urmăriți.
2. Pe ecranul de detalii al nodului, găsiți **Traceroute** în secțiunea **Telemetrie** și atingeți butonul de solicitare. Odată ce sosește un rezultat, un al doilea buton de pe același rând deschide jurnalul traceroute, unde fiecare hop este listat cu calitatea semnalului său.

#### Citirea rezultatelor

Un rezultat traceroute arată astfel:

```text
Route traced toward destination:

■ Your Node (YOUR)
⇊ 8.5 dB
■ Relay Node (RLAY)
⇊ -8.75 dB
■ Target Node (TGT1)
```

Fiecare linie `⇊` dintre două noduri este un hop de releu, iar SNR-ul de pe linie este calitatea doar a acelui segment. Aplicația o colorează față de pragul de demodulare al prefixului folosit, nu față de un număr fix: verde peste prag, galben la până la 5,5 dB sub prag, portocaliu la până la 7,5 dB și roșu dincolo de asta. Pragul este −7,5 dB pe Short Fast și se îmbunătățește cu 2,5 dB la fiecare pas de factor de împrăștiere, deci este −17,5 dB pe Long Fast — același SNR se citește diferit pe prefixe diferite. Consultați [Indicatorul de semnal](signal-meter). O cerere la care primește și un răspuns adaugă un al doilea bloc sub **Ruta trasată înapoi spre noi:**.

| Ce trebuie să căutați | Ce înseamnă |
|------------------|---------------|
| Toate hop-urile au SNR bun (verde) | Drum sănătos — mesajele circulă sigur |
| Un hop are SNR slab (portocaliu sau roșu) | Legătură slabă — acest segment de releu este fragil |
| Multe hop-uri (4+) | Drum lung — luați în considerare mutarea unui nod pentru a-l scurta |
| Drum diferit la o reîncercare | Mesh-ul se adaptează — există mai multe rute, semn de redundanță |

Rulați traceroute de mai multe ori, de-a lungul câtorva minute, așteptând pauza de 10 secunde dintre cereri. Dacă drumul se schimbă, mesh-ul are rute redundante, semn al unei rețele bine conectate. Un releu care nu s-a înregistrat singur în rută apare ca **Hop necunoscut**.

#### Depanarea cu Traceroute

- **Fără răspuns** — traceroute nu a primit nimic înapoi. Nodul-țintă poate fi offline, în afara razei sau pe alt canal. Verificați că ambele noduri au cel puțin un canal comun, cu aceeași cheie de criptare.
- **Limită de frecvență** — nodul dvs. a refuzat cererea, deoarece trimite un traceroute la fiecare 10 secunde. Inelul de pe butonul de traceroute numără invers până la următoarea cerere permisă.
- **Traceroute expiră** — drumul poate fi prea lung (depășește limita de hop-uri) sau un nod de releu este aglomerat. Încercați să măriți limita de hop-uri în **Setări → LoRa**.
- **Nu se poate afișa harta traceroute pentru că nodul de start sau cel de destinație nu are informații de poziție** — drumul a fost urmărit, dar unul dintre capete nu a partajat niciodată o poziție.
- **Drumuri asimetrice** — un traceroute de la A la B poate urma un drum diferit față de B la A. Acest lucru este normal — propagarea radio nu este mereu simetrică.

### Informații despre vecini

Modulul Informații despre vecini permite fiecărui nod să transmită o listă a nodurilor pe care le poate **auzi direct** (dintr-un singur salt). Când mai mulți noduri își partajează listele de vecini, puteți reconstitui o hartă a topologiei întregului mesh.

#### Activarea Informațiilor despre vecini

1. Accesați **Setări → Configurare modul → Informații despre vecini**.
2. Activați modulul.
3. Setați **Interval de actualizare**. Aplicația acceptă orice valoare tastați; firmware-ul își impune propriul minim și resetează o valoare sub acesta.
4. Activați **Transmite prin LoRa**. Fără această opțiune, lista dvs. de vecini ajunge doar la MQTT și la această aplicație, niciodată prin aer.

Odată activat și transmițând prin LoRa, nodul dvs. transmite periodic lista sa de vecini. Celelalte noduri cu Informațiile despre vecini activate fac la fel.

#### Vizualizarea datelor despre vecini

- Deschideți ecranul de detalii al unui nod și găsiți **Informații despre vecini** în secțiunea **Telemetrie**. Rândul apare odată ce aplicația a primit lista de vecini a acelui nod sau cât timp modulul este activat pentru nodul dvs. conectat. Butonul său de solicitare cere nodului o listă nouă și apare doar cât timp nodul dvs. conectat are modulul activat, pentru că firmware-ul elimină informațiile despre vecini de pe un nod care le are dezactivate. Butonul său de jurnal deschide [jurnalul Informațiilor despre vecini](node-metrics#informații-despre-vecini) al nodului.
- Fiecare intrare de vecin arată nodul auzit direct și calitatea semnalului său.
- Combinați datele despre vecini de la mai multe noduri pentru a înțelege topologia completă a mesh-ului.

> ℹ️ **Notă:** Informațiile despre vecini cresc utilizarea timpului de emisie, deoarece fiecare nod activat transmite periodic lista sa de vecini. Firmware-ul nu acceptă un interval mai scurt de 14400 de secunde (4 ore) din acest motiv; pe mesh-urile aglomerate, lăsați-l la valoarea implicită de 21600 de secunde sau măriți-l și mai mult.

### Lista de noduri ca instrument de descoperire

Filtrarea și sortarea listei de noduri o fac un instrument de descoperire în sine.

#### Găsirea nodurilor noi

- Sortați după **Auzit ultima dată** pentru a vedea nodurile cele mai active în vârf.
- Activați **Include necunoscute** pentru a vedea nodurile care au apărut în mesh, dar nu au trimis încă informații despre utilizator — acestea sunt adesea noduri nou pornite.

#### Evaluarea conectivității

- Sortați după **Hop-uri depărtare** pentru a vedea care noduri sunt accesibile direct (0 hop-uri) și care sunt prin releu.
- Sortați după **Distanță** pentru a găsi noduri din apropiere și a verifica dacă sunt accesibile.
- Folosiți **Exclude MQTT** pentru a vă concentra pe nodurile accesibile prin LoRa (nu prin puntea de internet).

#### Auditul infrastructurii

- Dezactivați **Exclude infrastructura** pentru a vedea nodurile Router, Router Late și Client Base.
- Verificați calitatea semnalului și orele ultimei auziri, pentru a confirma că nodurile de infrastructură funcționează bine.

Consultați [Noduri](nodes) pentru detalii complete despre opțiunile de filtrare și sortare.

## Sfaturi pentru explorarea mesh-ului

- **Începeți cu traceroute** — vă dă imediat informații utile despre un anumit drum.
- **Activați Informațiile despre vecini pe nodurile-cheie** — mai ales pe routere, pentru a contura coloana vertebrală a rețelei.
- **Verificați harta** — pozițiile nodurilor de pe [Hartă](map-and-waypoints), combinate cu datele despre semnal, vă ajută să înțelegeți de ce unele legături sunt puternice și altele slabe.
- **Comparați semnalul în timp** — folosiți ghidul [Indicatorul de semnal](signal-meter) pentru a interpreta corect valorile SNR și RSSI.

## Subiecte înrudite

- [Noduri](nodes) — lista de noduri pe care o completează aceste scanări
- [Hartă și repere](map-and-waypoints) — vedeți nodurile descoperite geografic
- [Indicatorul de semnal](signal-meter) — interpretați SNR și RSSI raportate de o scanare
- [Setări — Module și administrare](settings-module-admin) — configurați modulele Mesh Beacon și Informații despre vecini
- [Mesaje și canale](messages-and-channels) — alăturați-vă unui mesh găsit și începeți să comunicați
