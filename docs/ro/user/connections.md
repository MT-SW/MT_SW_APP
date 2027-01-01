---
title: Conexiuni
parent: Ghidul utilizatorului
nav_order: 2
last_updated: 2027-01-01
description: Connect your phone, desktop or browser to a mesh node over Bluetooth, USB, TCP/IP or WebSocket.
aliases:
  - bluetooth
  - usb
  - tcp
  - websocket
  - pairing
---

# Conexiuni

MT_SW acceptă mai multe metode de transport pentru a comunica între telefonul sau computerul dvs. și un nod.

## Bluetooth (BLE)

Bluetooth Low Energy este metoda implicită și cea mai frecventă de conectare pe Android.

### Asocierea unui dispozitiv

1. Porniți nodul. Majoritatea nodurilor anunță prezența prin Bluetooth imediat după pornire, deci nu există un mod de asociere de activat. Nodurile cu ecran tactil color sunt livrate cu Bluetooth oprit, așa că activați-l mai întâi din meniul de pe ecranul nodului.
2. Deschideți aplicația și mergeți la fila **Conectare**.
3. Atingeți **Căutați dispozitive Bluetooth**. Nodurile MT_SW din apropiere apar în listă.
4. Selectați nodul dvs. din listă.
5. Android vă cere să asociați dispozitivele. Dacă nodul are ecran, afișează un PIN de șase cifre. Introduceți-l în fereastra Android. Dacă nodul nu are ecran, PIN-ul este `123456`.

![Căutarea dispozitivelor Bluetooth, cu un nod descoperit în listă](../../assets/screenshots/connections_bluetooth_scan.png)

### Conectarea prin cod QR sau etichetă NFC

Unele noduri vin cu un cod de conectare, tipărit pe o etichetă sau afișat pe ecranul nodului. Scanați-l cu camera telefonului sau deschideți butonul plutitor din fila **Conectare**, atingeți **Scanați codul QR de conectare** și îndreptați camera spre cod. Același buton acceptă și linkul lipit ca adresă URL. Un cod poate veni și de pe o etichetă NFC: apropiați telefonul de eticheta care conține forma `meshtastic://meshtastic/connections` a linkului sau alegeți mai întâi **Scanați eticheta NFC de conectare** din buton. Aplicația întreabă dacă să se conecteze și arată adresa nodului, plus PIN-ul de asociere, dacă codul îl conține. Atingeți **Conectare**, iar aplicația copiază PIN-ul și asociază dispozitivele. Până la Android 16, aplicația introduce singură PIN-ul, iar dacă Android refuză, fereastra de asociere vă cere să-l introduceți. Pe Android 17, fereastra de asociere vă cere PIN-ul, iar dvs. îl lipiți. Opțiune MT_SW: dacă ați activat meniul de import din bara de sus (Setări, Funcțiile MT_SW), același meniu apare ca buton cu semnul plus în partea de sus a filei **Conectare**, în loc de butonul plutitor. Pe iPhone/iPad, meniul scanează cu camera (iOS cere permisiunea pentru cameră) sau primește linkul ca adresă URL; etichetele NFC nu sunt disponibile acolo.

Un cod scanat care nu este un cod de conectare MT_SW sau care are o adresă pe care aplicația nu o poate folosi afișează mesajul „Acest cod nu este un cod de conectare mesh.” și nu conectează la nimic. O adresă de rețea are nevoie de un nume de gazdă, iar o adresă USB are nevoie de un nume de port. Un PIN din cod care nu are șase cifre între 100000 și 999999 (deci fără zero în față) este ignorat, iar asocierea îl va cere ca de obicei.

Pentru a crea un cod de conectare pentru nodul la care sunteți conectat, atingeți **Print label** (Tipărire etichetă) pe cardul de conexiune. Se tipărește o etichetă de conectare pe o imprimantă de etichete Niimbot D110 sau B1, la fel ca [un contact tipărit ca ecuson](nodes#printing-a-name-tag), cu numele nodului lângă cod, sub o bandă SCAN TO CONNECT, la orice lungime de etichetă. Linia de jos arată cum se conectează scanarea (Bluetooth, Wi-Fi sau Ethernet, cu „PIN” dacă codul îl conține) și adaugă ID-ul nodului acolo unde încape; cardul unui B1 are ID-ul nodului pe un rând separat, iar eticheta de 70 mm arată cum se conectează scanarea sub numele scurt, cu ID-ul nodului în banda de jos. Butonul apare pe un telefon Android cu Bluetooth, pentru un nod conectat prin Bluetooth sau rețea; o conexiune USB nu are cod de partajat.

> 🔒 **Securitate:** Când nodul este conectat prin Bluetooth și se asociază cu un PIN fix de la 100000 la 999999, codul conține acest PIN, iar oricine scanează eticheta se poate asocia cu nodul. Dezactivați **Includeți PIN-ul de asociere** în fișa de tipărire pentru a tipări doar adresa. PIN-ul nu se tipărește niciodată ca text, iar aplicația nu îl setează și nu îl schimbă niciodată. Un nod conectat prin rețea sau unul care se asociază cu un PIN aleatoriu ori fără PIN primește un cod fără PIN.

Pentru a schimba metoda de asociere sau pentru a activa Bluetooth pe un nod la care este oprit, deschideți **Setări → Configurare dispozitiv → Bluetooth**. Consultați [Setări — Dispozitiv și utilizator](settings-radio-user). Pentru mai multe informații, consultați [Configurarea Bluetooth](https://meshtastic.org/docs/configuration/radio/bluetooth) pe meshtastic.org.

Folosiți selectorul de transport — un rând de butoane sub cardul conexiunii — pentru a comuta între transporturile Bluetooth, Rețea și USB (unul este activ în fiecare moment):

![Ecranul Conexiuni cu selectorul de transport care arată Bluetooth, Rețea și USB](../../assets/screenshots/connections_transport_filters.png)

Pe hardware fără Bluetooth LE, selectorul nu include **Bluetooth**, iar pe hardware fără gazdă USB nu include **USB**. Când **Rețea** este singurul transport rămas, selectorul este ascuns.

> 💡 **Sfat:** Dacă nodul nu apare, verificați că nu este deja conectat la alt telefon sau că nu se află în afara razei de acțiune.

Ecranul indică orice blochează o căutare din partea aplicației, împreună cu remedierea:

| Ce vedeți | Ce înseamnă |
|---|---|
| Un card care cere **Dispozitive din apropiere** | Permisiunea nu a fost acordată. **Acordați permisiunea** o cere; după ce Android nu mai întreabă, butonul devine **Deschideți setările**. |
| **Bluetooth este oprit** | Adaptorul este dezactivat — cardul deschide setările Bluetooth. |
| **Căutarea Bluetooth necesită și serviciile de localizare** | Doar Android 11 și mai vechi: permisiunea este acordată, dar comutatorul de localizare din sistem este oprit. |
| Fără card și **Nu s-au văzut dispozitive Bluetooth** sub titlu | Nimic de pe partea aplicației nu blochează căutarea. Nodul este în afara razei, oprit sau deja conectat în altă parte. |

Explicația apare în acel card, nu în butonul de căutare: atingerea **Căutați dispozitive Bluetooth** după ce ați refuzat o dată cere din nou permisiunea direct de la Android.

### Starea conexiunii

Pictograma filei **Conectare** din bara de navigare arată starea conexiunii prin culoare:

| Pictogramă | Stare | Descriere |
|------|-------|-------------|
| 🟢 | Conectat | Legătură activă cu nodul. Insigna arată transportul folosit: Bluetooth, Wi-Fi sau USB |
| 🟠 | Se conectează | Se conectează, încarcă configurația nodului și lista de noduri sau se reconectează după o întrerupere, cu un numărător până la următoarea încercare |
| 🔴 | Deconectat | Nicio conexiune activă sau aplicația a încetat să mai încerce după o eroare. Atingeți **Conectare** pentru a încerca din nou |
| 🟡 | Dispozitiv în repaus | Un nod cu economie de energie și-a întrerupt legătura Bluetooth ca să doarmă. Aplicația așteaptă să se trezească și să se reconecteze, nu eșuează |

Acestea sunt cele patru stări pe care le modelează aplicația. „Dispozitiv în repaus” este normal pe configurațiile cu economie de energie și nu necesită nicio acțiune.

Când se conectează, un indicator arată starea curentă a conexiunii — atingeți **Opriți conectarea** pentru a renunța la încercare:

![Starea de conectare](../../assets/screenshots/connections_connecting.png)

Linia de stare arată pasul în desfășurare: conectarea la dispozitiv, apoi încărcarea configurației și a listei de noduri. Un pas care durează sub o jumătate de secundă este sărit, nu afișat clipit. După o întrerupere, aplicația numără până la următoarea încercare. **Se așteaptă conectarea** înseamnă că altă parte a aplicației folosește conexiunea, de exemplu o actualizare de firmware prin USB; conexiunea începe când se termină aceasta. Când o încercare eșuează, o linie de sub ea spune motivul:

| Mesaj | Ce trebuie făcut |
|---|---|
| Dispozitivul nu a fost găsit | Porniți nodul și apropiați-vă de el. |
| Nu s-a putut conecta | Deconectați nodul de la orice altă aplicație sau dispozitiv. Altfel, apropiați-vă de el sau uitați nodul în setările Bluetooth și asociați-l din nou. |
| Dispozitivul are nevoie de asociere | Asociați-l când sistemul o cere, cu PIN-ul de pe ecranul nodului sau cu PIN-ul fix, dacă este setat unul. |
| Dispozitivul a respins conexiunea | De obicei lipsește asocierea: încercați din nou și introduceți PIN-ul când vi se cere. |
| Asocierea a eșuat | Verificați PIN-ul și asociați-l din nou. |
| Conexiunea s-a întrerupt | Apropiați-vă de nod. Aplicația continuă să încerce. |
| Bluetooth este oprit | Porniți-l. Pe Android 11 și mai vechi, mesajul menționează și serviciile de localizare, de care are nevoie căutarea pe acele versiuni. |

Textul de eroare al platformei merge în jurnalul aplicației, nu în card.

Odată conectat, cardul conexiunii arată numele nodului și versiunea firmware-ului, intensitatea semnalului prin Bluetooth și presetarea modemului LoRa și regiunea, de exemplu „Rază lungă - Rapid · Statele Unite”. Un nod cu setări personalizate ale modemului afișează **Personalizat** în locul presetării. Atingeți rândul cu presetarea pentru a deschide ecranul LoRa.

Dacă nu a fost aleasă încă niciun nod, cardul conexiunii afișează **Niciun dispozitiv selectat**. Un panou fără nimic de listat spune acest lucru sub titlu, cu un indiciu:

| Panou | Ce afișează |
|---|---|
| Bluetooth | **Nu s-au văzut dispozitive Bluetooth** și „Asigurați-vă că sunteți în raza dispozitivului.” Porniți o căutare din titlu. |
| Rețea | **Nu s-au văzut dispozitive de rețea** și „Asigurați-vă că sunteți conectat la aceeași rețea ca dispozitivul.” Apare doar cât timp nu s-a descoperit nimic și lista **Dispozitive recente de rețea** este goală. **Adăugați dispozitiv manual…** rămâne sub el. |
| USB | **Nu s-au detectat dispozitive USB** și „Conectați un dispozitiv cu un cablu de date USB pentru a folosi portul serial.” Într-un browser: **Nu s-au adăugat dispozitive seriale**, cu indicație spre **Adăugați dispozitiv serial…**. |

### Depanarea Bluetooth

- **Nodul nu a fost găsit:** Opriți Bluetooth și porniți-l din nou. Pe Android 11 și mai vechi, verificați și că serviciile de localizare din sistem sunt pornite. Aceste versiuni nu returnează rezultate de căutare fără ele.
- **Căutarea Bluetooth nu a putut porni:** Încercați din nou și, dacă se repetă, opriți și porniți Bluetooth.
- **Conexiunea se întrerupe:** Apropiați-vă de nod; verificați dacă există interferențe.
- **Asocierea a eșuat sau nu s-a încheiat:** Verificați că permisiunea **Dispozitive din apropiere** este acordată, apoi asociați din nou.
- **Asocierea a fost refuzată:** Uitați dispozitivul în setările Bluetooth ale Android și încercați din nou.
- **Nu s-a putut stabili o conexiune stabilă după încercări repetate:** Aplicația a încetat să mai încerce după trei strângeri de mână eșuate. Un nod care eșuează constant aici se blochează de obicei la reconectare. Opriți și porniți nodul, apoi atingeți-l din nou în fila **Conectare** pentru a începe o încercare nouă.

## Serial USB

Conexiunile USB oferă o alternativă prin cablu, utilă pe computer sau când Bluetooth nu este disponibil.

### Configurare

1. Conectați nodul la telefon cu un cablu USB de date. Cablurile doar de încărcare nu au fire de date, iar un nod conectat printr-un astfel de cablu nu apare niciodată în listă.
2. Aplicația cere permisiunea USB. Atingeți **Permite**.
3. Conexiunea se stabilește automat.

> ℹ️ **Notă:** Conexiunile USB necesită suport OTG pe dispozitivele Android.

### Depanarea USB

- **Permisiunea USB a fost refuzată:** Scoateți nodul și conectați-l din nou. Android cere din nou permisiunea la reconectare.
- **Niciun nod în listă:** Verificați că cablul transportă date, nu doar energie, și că telefonul acceptă OTG.

## TCP/IP (Rețea)

Unele noduri MT_SW acceptă conectivitate Wi-Fi/Ethernet, permițând conexiuni bazate pe TCP prin rețeaua locală. Mai întâi aduceți nodul în rețeaua dvs. Conectați-vă la el prin Bluetooth sau USB, deschideți **Setări → Configurare dispozitiv → Rețea** și, sub **Opțiuni Wi-Fi**, activați **WiFi activat** și introduceți **SSID** și **Parola**. Ecranul Rețea apare doar pentru nodurile al căror hardware acceptă Wi-Fi sau Ethernet. Când nodul are o adresă, reveniți și conectați-vă la el prin rețea.

### Conectarea prin rețea

1. Asigurați-vă că nodul se află în aceeași rețea locală cu telefonul sau computerul dvs.
2. În fila **Conectare**, selectați **Rețea** în selectorul de transport.
3. Alegeți nodul în unul din două moduri:
   - **Căutați dispozitive de rețea**: activați această opțiune pentru descoperirea automată a nodurilor care se anunță în rețeaua locală (mDNS / `_meshtastic._tcp`). Dispozitivele descoperite apar în listă; atingeți unul pentru a vă conecta.
   - **Adăugați dispozitiv manual…**: introduceți adresa IP (sau numele gazdei) și portul nodului (implicit: `4403`), sau o adresă `ws://` ori `wss://` pentru a ajunge la nod prin WebSocket (mai jos).
4. Adresele de rețea folosite anterior sunt reținute sub **Dispozitive recente de rețea** pentru reconectare (țineți apăsat pentru a elimina una).

### WebSocket

Un nod al cărui firmware servește API-ul WebSocket pentru telefon răspunde la `/api/v1/ws`. Firmware-ul lansat nu îl servește încă. Introduceți adresa sa ca URL, de exemplu `ws://192.168.1.50` sau `wss://meshtastic.local:9443`. Calea implicită este `/api/v1/ws`, iar portul merge în URL, deci câmpul pentru port nu se folosește. Nodurile folosesc un certificat autosemnat, pe care aplicația nu îl acceptă, așa că pe Android și pe computer conectați-vă cu `ws://`.

Dacă nodul nu are nimic la `/api/v1/ws`, aplicația spune că firmware-ul său nu acceptă încă conexiuni WebSocket și că trebuie actualizat firmware-ul sau că trebuie conectat prin TCP. Dacă refuză conexiunea din alt motiv sau adresa are altă cale, aplicația spune să verificați că mai există calea `/api/v1/ws` și că firmware-ul nodului are API-ul WebSocket. Aplicația refuză o adresă WebSocket pe portul `4403`, API-ul TCP al nodului, și una a cărei schemă nu se potrivește cu portul: `ws://` pe `443` sau `9443`, porturile pe care firmware-ul servește TLS. Adresele care diferă doar prin majuscule în schemă sau gazdă, ori printr-un port implicit (`80` pentru `ws://`, `443` pentru `wss://`), reprezintă același dispozitiv.

Descoperirea prin rețea folosește mDNS, care funcționează doar când telefonul și nodul sunt în aceeași subrețea. Dacă telefonul nu este deloc pe Wi-Fi, aplicația avertizează că o căutare în rețea poate să nu găsească nimic. Pe Android 17 și mai nou, aplicația are nevoie de **Permisiunea rețelei locale** pentru a ajunge la un nod din propriul Wi-Fi, nu doar pentru a-l descoperi, deci introducerea adresei manual nu ocolește o permisiune refuzată. Acordați-o din cardul de pe panoul Rețea sau din secțiunea **Permisiuni** a **Setărilor**. Un nod cu adresă publică sau accesat printr-un VPN nu are nevoie de permisiune.

### Când să folosiți TCP

- Nodul se află în aceeași rețea locală
- Testarea cu un nod simulat
- Medii în care Bluetooth are probleme de interferență

### Configurarea Wi-Fi pentru mPWRD-OS

**Setări → Configurarea Wi-Fi pentru mPWRD-OS** este un instrument separat și mai restrâns. Trimite datele Wi-Fi prin Bluetooth doar către dispozitive **mPWRD-OS**, folosind protocolul lor. Nu configurează Wi-Fi pe un nod MT_SW obișnuit. Este disponibil pe Android, computer și web.

1. Deschideți ecranul și așteptați cât aplicația caută prin Bluetooth, apoi atingeți dispozitivul în listă. Fiecare rând arată numele dispozitivului și intensitatea semnalului, plus adresa Bluetooth, acolo unde platforma o raportează (Android și computerul cu Linux). Pe macOS, iOS și în browser, platforma ascunde adresa, deci alegeți după nume. Atingeți **Căutați din nou** dacă dispozitivul nu apare în listă. Într-un browser, **Alegeți dispozitivul** deschide lista proprie a browserului.
2. Un link care numește un dispozitiv printr-o adresă arată mai întâi adresa și butoanele **Conectare** și **Anulare**. Comparați adresa cu cea de pe dispozitiv, apoi atingeți **Conectare**. Acolo unde platforma nu raportează adrese, linkul nu poate fi folosit: ecranul o spune, iar dvs. alegeți dispozitivul.
3. Atingeți **Căutați rețele**, apoi alegeți o rețea din **Rețele disponibile** sau activați **Rețea ascunsă** și scrieți numele în **Numele rețelei (SSID)**.
4. Introduceți **Parola** și atingeți **Aplicați**.
Când dispozitivul se alătură rețelei, ecranul afișează **Dispozitiv conectat** cu **Adresa IP** a acestuia (**IP indisponibil** dacă nu a raportat una) și un card **Finalizați configurarea dispozitivului** cu autentificarea implicită și un buton **Deschideți clientul SSH**. Autentificați-vă prin SSH pentru a schimba numele de utilizator și parola implicite.

Dacă scanarea raportează **Nu s-au găsit rețele** sau eșuează complet, apropiați telefonul de dispozitiv și scanați din nou. Dacă apare **Configurația Wi-Fi nu a putut fi aplicată**, verificați parola și încercați din nou.

## După prima conectare

A fi conectat nu înseamnă și a putea transmite.

Un nod iese din fabrică fără regiune LoRa setată și nu transmite până nu setați una. Prima dată când conectați un astfel de nod, aplicația deschide o configurare ghidată, iar fila **Conectare** afișează un card **Setați regiunea**, care redeschide configurarea. Configurarea începe cu o introducere (**Înainte**, sau **Nu acum** pentru a ieși) și vă poartă prin patru alegeri înainte de rezumat:

1. **Regiunea.** Căutați în listă regiunea în care vă aflați. Aplicația sugerează cea care se potrivește cu setările de limbă și regiune; confirmați-o sau alegeți alta. **Înainte** rămâne indisponibil până când alegeți o regiune.
2. **Presetarea.** Presetarea modemului stabilește raza și viteza rețelei mesh, iar toți din rețea folosesc aceeași. **Salvați** scrie împreună regiunea și presetarea. Pe firmware mai vechi de 2.8, nodul repornește după salvare, iar configurarea continuă când se reconectează.
3. **Numele.** Introduceți numele pe care le văd ceilalți în listele de noduri și pe hărțile lor. Pe firmware-ul care o oferă, pagina are și un **Mesaj de stare**. **Salvați** scrie numele, iar **Omiteți** trece mai departe fără salvare. Operatorii autorizați omit această pagină.
4. **Rețele din apropiere.** Pe un nod cu modulul [Semnal Mesh](discovery#mesh-beacon), activați **Ascultați semnalele** pentru a primi invitații de la rețelele din apropiere, apoi atingeți **Alăturați-vă** sau **Adăugați canal** la una pe care ați auzit-o.

Configurarea scrie doar pe nodul la care sunteți conectat și doar cât timp conexiunea se menține. Dacă închideți configurarea, aplicația nu o mai deschide singură pentru acel nod. Odată setată regiunea, cardul nu mai apare. Ecranul **Setări** are un rând pentru propriul nod, care afișează **Configurați dispozitivul** până când regiunea este setată și **Modificați setările dispozitivului** după aceea.

Odată setată regiunea, fila vă avertizează și dacă nodul este doar de recepție: un card **Transmiterea este dezactivată**, cu textul „Acest dispozitiv poate primi, dar nu va trimite nimic prin LoRa.” Atingeți-l pentru a deschide ecranul LoRa și reactivați **Transmitere activată**. O regiune nesetată oprește deja transmisia nodului, deci aplicația menționează mai întâi acest lucru și nu afișează cardul de transmisie până nu setați o regiune.

Aceste carduri apar doar pentru nodul la care sunteți conectat, când nu este în modul gestionat și când setările sale pot fi modificate.

Pentru mai multe informații, consultați [Setări — Dispozitiv și utilizator](settings-radio-user#configurația-lora).

### Mod transparent

Un nod în modul transparent este dispozitivul radio pentru alt program, cum ar fi meshtasticd. Transmite cadrele LoRa brute către acel program și nu face altceva, deci mesajele, pozițiile, actualizările nodurilor și administrarea de la distanță nu funcționează din aplicație.

Când vă conectați la un nod cu modul transparent activat, aplicația afișează o notificare cu două alegeri:

- **Dezactivați** scoate modul transparent și lasă neschimbată orice altă setare LoRa. Aceasta oprește orice gazdă care folosește nodul ca dispozitiv radio. Aplicația raportează succesul după ce nodul confirmă că setarea este oprită. Dacă nodul încă raportează că este pornită sau nu răspunde, notificarea spune acest lucru și oferă **Reîncercați**.
- **Lăsați activat** închide notificarea. Un card **Modul transparent este activat** rămâne în fila **Conexiuni** pe toată durata conexiunii; atingeți-l pentru a deschide din nou notificarea. Notificarea revine și la următoarea conectare la nod.

Cât timp modul transparent este activat, editorul de mesaje este înlocuit cu o linie care spune că trimiterea este dezactivată, iar o retrimitere sau o reacție este refuzată din același motiv. Un răspuns scris într-o notificare de mesaj este refuzat și el, iar notificarea spune de ce.

Puteți schimba setarea și în **Setări → LoRa**, pe cardul **Avansate**, pentru nodul la care sunteți conectat. Dezactivarea de acolo se confirmă în același mod: notificarea citește setarea înapoi și raportează rezultatul. Activarea se confirmă și ea: salvarea se încheie după ce nodul raportează modul transparent activat. Firmware-ul care nu acceptă modul transparent ignoră setarea, iar salvarea o spune.

Înlocuirea canalelor dintr-un link sau cod QR, sau importul unui fișier de configurare, lasă modul transparent neschimbat pe nod.

## Notificări adaptive

Pe Android 16 și mai nou, **Setările** au un rând **Notificări adaptive** chiar deasupra secțiunii de informații (lângă gestionarea notificărilor aplicației). Acesta pune în bara de stare și în notificarea de serviciu un singur lucru pe care îl alegeți:

- **Starea rețelei mesh:** tot ce ține de nodul dvs. — conexiunea, câte noduri sunt online, mesajele necitite, bateria, timpul de funcționare, încărcarea canalului și timpul de emisie, traficul (trimise, primite, defecte, duplicate, retransmise), nivelul de zgomot și încărcarea hardware: procesorul (CPU), RAM-ul, memoria flash, PSRAM și intensitatea semnalului Wi-Fi (orice raportează nodul). Bara de stare arată nodurile online, de exemplu `5/12`.
- **Urmărirea unui nod:** bateria, semnalul, rolul, încărcarea și timpul de emisie ale nodului ales, traficul, încărcarea procesorului și a memoriei (ce a trimis ultima dată nodul), când a fost auzit ultima dată, numărul de hop-uri și distanța față de nodul dvs. Bara de stare arată bateria sau de cât timp a fost auzit, când nu raportează baterie. Alegeți nodul dintr-o listă cu favoritele primele, apoi cele auzite cel mai recent, sau căutați-l după nume.

Atingeți rândul pentru a porni una, a trece la cealaltă sau a o opri. Rulează doar una în același timp, iar ea este oprită până o porniți. Pe detaliile unui nod, **Urmăriți în notificările adaptive** începe urmărirea acelui nod direct.

Cât timp rulează una, rândul spune ce afișează și are un buton **Opriți**, iar notificarea de serviciu are ea însăși acțiunea **Opriți notificările adaptive**. Oricare o oprește și lasă dispozitivul radio conectat; notificarea revine la starea obișnuită a conexiunii și la statisticile rețelei mesh.

O legătură întreruptă o menține în funcțiune și afișează starea conexiunii până când nodul revine. Deconectarea, schimbarea nodului sau ștergerea ori ignorarea nodului urmărit o oprește. Dacă rândul spune că notificările adaptive sunt dezactivate pentru aplicație, Android o afișează ca pe o notificare obișnuită până le permiteți în setările sistemului.

## Comportamentul la reconectare

Aplicația se reconectează la ultimul nod selectat la pornire. Puteți schimba transportul din fila **Conectare** oricând.

Un nod servește o singură conexiune WebSocket la un moment dat. Când altă aplicație o preia („Altă aplicație a preluat conexiunea WebSocket a acestui dispozitiv radio”), sau când nodul o închide din cauza unui mesaj prea mare, aplicația nu se mai reconectează singură, chiar dacă rețeaua revine. Conectați-vă din nou din fila **Conectare** pentru a o relua.

Pentru a vă deconecta, atingeți butonul de deconectare din fila **Conectare**:

![Deconectarea de la nod](../../assets/screenshots/connections_disconnect.png)

## Cardul din Setări rapide

Pe Android puteți adăuga un card **MT_SW_APP** în Setările rapide: trageți în jos umbrela de notificări, atingeți butonul de editare (creionul) și trageți cardul la locul dorit.

- **Conectat** — cardul este activ și afișează numele scurt al nodului. Atingeți-l pentru a vă deconecta, la fel ca butonul de deconectare din fila **Conectare**.
- **Se conectează** — cardul este activ și scrie „Se conectează”. Atingeți-l pentru a anula.
- **Deconectat** sau **Dispozitiv în repaus** — cardul este inactiv. Atingeți-l pentru a vă reconecta la ultimul nod selectat.
- **Niciun dispozitiv selectat** — atingeți cardul pentru a deschide fila **Conectare** și a alege un nod.

Deconectarea uită nodul selectat, deci după deconectare cardul deschide fila **Conectare**. Dacă Android nu permite aplicației să se reconecteze în fundal, cardul deschide aplicația, iar conexiunea pornește de acolo. Pe un telefon blocat, cardul vă cere mai întâi să-l deblocați.

## Conexiuni pe computer

Pe computer (Linux/macOS/Windows), aplicația acceptă:
- **Bluetooth (BLE)** — prin biblioteca Kable; funcționează pe macOS, Linux și Windows
- **USB Serial** — metoda principală de conexiune prin cablu
- **TCP/IP** — pentru noduri conectate la rețea, sau [WebSocket](#websocket) cu o adresă `ws://`

Consultați [Aplicația pentru computer](desktop) pentru detaliile specifice fiecărei platforme și scurtăturile de tastatură.

## Conexiuni web

Aplicația web ajunge la un dispozitiv radio prin API-urile proprii ale browserului pentru Bluetooth și port serial și prin [WebSocket](#websocket) în rețea, deci ce oferă depinde de browser:

| Transport | Funcționează în |
|---|---|
| Bluetooth | Chrome, Edge și Opera pe Windows, macOS, ChromeOS și Android. Chrome pe Linux are nevoie de `chrome://flags/#enable-experimental-web-platform-features`. |
| USB serial | Chrome, Edge și Opera pe computer. |
| Rețea | Orice browser, către un nod care servește API-ul WebSocket pentru telefon. Un browser nu poate deschide conexiunea TCP pe portul `4403`. |

Selectorul arată doar transporturile pe care le are acest browser, iar un card spune ce lipsește și ce browsere îl au. Firefox și Safari nu au nici Bluetooth, nici port serial, deci oferă doar **Rețea**.

- **Bluetooth:** **Căutați dispozitive Bluetooth** deschide selectorul de dispozitive al browserului. Alegerea unui nod acolo reprezintă selecția, iar aplicația se conectează imediat. Un nod care cere asociere face sistemul să ceară PIN-ul, cel de pe ecranul nodului sau PIN-ul fix.
- **USB serial:** browserul listează doar porturile pe care ați permis acestui site să le folosească, deci un nod conectat nu apare singur. **Adăugați dispozitiv serial…** deschide selectorul de porturi al browserului, filtrat la cipurile și plăcile USB serial folosite de nodurile mesh, și se conectează la portul ales. **Arătați toate porturile seriale…** îl deschide nefiltrat. O placă cunoscută apare după nume, de exemplu RAK4631, iar celelalte porturi după cip sau ID-ul USB.
- **Rețea:** **Adăugați dispozitiv manual…** acceptă o adresă `ws://` sau `wss://`, sau doar o gazdă. O gazdă simplă pe portul `443` sau `9443`, porturile pe care firmware-ul servește TLS, se conectează cu `wss://`, iar pe portul `80` cu `ws://`; pe orice alt port folosește `wss://` când pagina a fost deschisă prin `https://` și `ws://` în celelalte cazuri. Pe meshtasticd folosiți portul `9443`: `HTTPPort` simplu ascultă doar pe nodul însuși, dacă nu este setat `HTTPBindAll`. O adresă IPv6 se scrie între paranteze drepte, de exemplu `[fd00::1]`. Într-un browser nu există căutare în rețea. O adresă `wss://` necesită mai întâi acceptarea certificatului nodului: deschideți într-un tab `https://` și adresa și portul nodului, de exemplu `https://192.168.1.50:9443`, și acceptați avertizarea. Chrome cere permisiunea de acces la rețeaua locală prima dată când o pagină deschisă prin `https://` ajunge la un nod; unele browsere blochează o adresă `ws://` dintr-o astfel de pagină, deci folosiți acolo `wss://`. Browserul nu spune paginii de ce a eșuat un WebSocket, deci mesajul aplicației listează ce să verificați pentru adresa încercată.

## Subiecte înrudite

- [Începerea utilizării](onboarding) — configurarea la prima pornire și permisiunile
- [Setări — Dispozitiv și utilizator](settings-radio-user) — configurarea Bluetooth, a regiunii și a rețelei
- [Mesaje și canale](messages-and-channels) — trimiteți primul mesaj după ce nodul este conectat
- [Noduri](nodes) — vedeți cine mai este în rețeaua dvs. mesh
- [Aplicația pentru computer](desktop) — detalii de conectare specifice computerului
- [Dispozitive acceptate](https://meshtastic.org/docs/hardware/devices) — lista completă a nodurilor compatibile pe meshtastic.org
