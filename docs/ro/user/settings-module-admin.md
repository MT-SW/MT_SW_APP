---
title: Setări — Module și administrare
parent: Ghidul utilizatorului
nav_order: 8
last_updated: 2026-11-20
description: Configure optional feature modules (MQTT, telemetry, canned messages, TAK, and more) and perform device administration.
aliases:
  - modules
  - module-config
  - administration
---

# Setări — Module și administrare

Configurați modulele opționale de funcționalități și efectuați administrarea dispozitivului. Modulele extind MT_SW cu capacități specializate — fiecare poate fi activat sau dezactivat independent.

Activați doar modulele pe care le folosiți. Dezactivarea modulelor neutilizate reduce timpul de emisie, economisește bateria și simplifică configurarea. Un modul pe care îl așteptați poate lipsi din trei motive: rolul nodului dvs. nu îl activează, firmware-ul este mai vechi decât versiunea care l-a adăugat sau build-ul de firmware exclude modulul pentru acest hardware.

Setările modulelor folosesc un aspect pe cartonașe, cu comutatoare, liste derulante, câmpuri de text și glisoare:

![Un comutator de setare în poziția activat](../../assets/screenshots/settings_switch.png)

![O setare cu listă derulantă, extinsă pentru a arăta lista de opțiuni](../../assets/screenshots/settings_dropdown.png)

![O setare cu câmp de text și o valoare introdusă](../../assets/screenshots/settings_text_field.png)

![Un cartonaș cu setările unui modul, cu titlul și comenzile grupate](../../assets/screenshots/settings_titled_card.png)

## Configurarea modulelor

Fiecare modul se află sub **Setări → Configurare modul**.

Salvarea unui ecran de modul repornește nodul: butonul se numește **Salvați și reporniți**, iar nodul nu este accesibil timp de câteva secunde după aceea. Notificarea externă și Mesh Beacon sunt excepțiile: butonul lor se numește **Salvați**. Notificarea externă poate totuși reporni nodul pentru unele modificări, în timp ce o modificare a Mesh Beacon se aplică fără repornire.

### Modulul MQTT

Leagă mesajele mesh de un broker MQTT, pentru conectivitate la internet. Așa vă extindeți mesh-ul dincolo de raza LoRa sau îl integrați cu sisteme de automatizare a casei.

| Setare | Descriere | Implicit |
|---------|-------------|---------|
| Adresă | Adresa brokerului MQTT | `mqtt.meshtastic.org` |
| Criptare activată | Publică pachetele încă criptate cu cheia canalului | Activat |
| Ieșire JSON activată | Publică și citește mesajele MQTT ca JSON. Apare doar pentru un nod cu firmware mai vechi de 2.8, care a eliminat suportul JSON, sau cât timp setarea este încă activată | Dezactivat |
| Raportarea pe hartă | Publică poziția pe harta publică — vedeți cartonașul de raportare pe hartă de mai jos | Dezactivat |
| Proxy client MQTT | Lasă aplicația conectată să transporte traficul MQTT al nodului, în loc ca nodul să ajungă singur la broker | Dezactivat |
| MQTT activat | Pornește puntea MQTT | Dezactivat |
| Proxy MQTT în această aplicație | Partea din aplicație a **Proxy-ului client MQTT**: dacă această aplicație funcționează ca releu. Arată dacă releul rulează și poate fi activat doar cât timp **MQTT activat** și **Proxy client MQTT** sunt ambele pornite. Consultați [MQTT](mqtt) | — |
| Parolă | Parola de autentificare | Cea a brokerului public |
| Subiect rădăcină | Calea de bază a subiectelor MQTT | `msh` |
| TLS activat | Folosește o conexiune securizată | Dezactivat |
| Nume de utilizator | Numele de utilizator pentru autentificare | Cel al brokerului public |

Când activați **Raportarea pe hartă**, apare un cartonaș de consimțământ cu titlul *Consimțământ pentru partajarea datelor necriptate ale nodului prin MQTT*, cu un comutator **Sunt de acord.** dedesubt. Restul cartonașului nu apare pe ecran până nu acceptați:

| Setare | Descriere |
|---------|-------------|
| Sunt de acord. | Consimțământul explicit de a transmite datele nodului, inclusiv o poziție aproximativă, necriptate. Raportarea pe hartă nu pornește fără el |
| Intervalul de publicare pe hartă | Cât de des se raportează. O listă derulantă cu intervale fixe, de la 1 oră la 72 de ore — nu se oferă nimic mai scurt |
| Glisorul de precizie | Glisorul nu are o etichetă proprie. Stabilește cât de grosier se publică poziția dvs., de la 12 la 15; linia de sub el arată *±* distanța rezultată, în unitățile dvs. |

Consultați [MQTT](mqtt) pentru un ghid detaliat de utilizare, inclusiv criptare, confidențialitate și configurarea brokerului.

### Modulul serial

Activează comunicarea prin portul serial pentru integrări cu dispozitive externe (module GPS, senzori sau hardware personalizat). Când este activat, portul serial al nodului poate trimite și primi date protobuf sau text, permițând microcontrolerelor sau calculatoarelor externe să interacționeze cu mesh-ul.

| Setare | Descriere | Implicit |
|---------|-------------|---------|
| Viteză (baud) | Viteza portului, de la **110 Baud** la **921600 Baud** | Implicit |
| Ecou | Trimite înapoi prin portul serial pachetele pe care le trimiteți | Dezactivat |
| Mod | Ce protocol vorbește portul: **Implicit**, **Simplu**, **Protobufs**, **Mesaj text**, **Poziții NMEA** sau **CalTopo**, plus `WS85`, `VE_DIRECT`, `MS_CONFIG`, `LOG` și `LOGTEXT` sub numele lor din firmware | Implicit |
| Suprascrie portul serial al consolei | Preia portul pe care îl folosește în mod normal consola de depanare | Dezactivat |
| Pinul GPIO pentru date primite (rxd) / Pinul GPIO pentru date transmise (txd) | Pinii GPIO pentru conexiunea serială | 0 |
| Serial activat | Pornește comunicarea serială | Dezactivat |
| Timeout | Cât se așteaptă înainte de a trata datele primite ca pachet complet. 0 înseamnă 250 ms | 0 |

### Modulul Notificare externă

Controlează alertele cu buzzer, LED sau vibrație de pe hardware-ul nodului. Util pentru dispozitive care trebuie să semnaleze fizic sosirea unui mesaj — mai ales pentru instalările nesupravegheate sau în aer liber.

Există doi declanșatori independenți — un **mesaj** primit și un caracter **clopoțel** primit — și fiecare poate acționa separat LED-ul, buzzer-ul și motorul de vibrații, adică șase comutatoare. Firmware-ul pornește modulul și alege ieșirile pe hardware-ul care are buzzer, motor de vibrații sau LED de notificare; în rest, totul pornește dezactivat.

| Setare | Descriere |
|---------|-------------|
| Activ | Dacă pinul LED-ului este activ pe nivel înalt sau scăzut. Apare după ce este setat **Pinul GPIO de ieșire** |
| Alertă la primirea unui clopoțel / Alertă GPIO buzzer la primirea unui clopoțel / Alertă GPIO motor de vibrații la primirea unui clopoțel | Ce ieșiri se activează la primirea unui caracter clopoțel |
| Alertă la primirea unui mesaj / Alertă GPIO buzzer la primirea unui mesaj / Alertă motor de vibrații | Ce ieșiri se activează la un mesaj primit |
| Notificare externă activată | Comutatorul general al modulului |
| Durata ieșirii GPIO | Cât durează o singură alertă |
| Timeout de reamintire | Repetă alerta atâta timp cât nu este confirmată. **Nesetat** dezactivează reamintirea |
| Pinul GPIO de ieșire | Pinul la care este conectat LED-ul |
| Pinul GPIO al buzzer-ului de ieșire | Pinul la care este conectat buzzer-ul |
| Pinul GPIO al motorului de vibrații de ieșire | Pinul la care este conectat motorul de vibrații |
| Ton de apel | Tonul redat pe un buzzer PWM, în RTTTL. Poate fi importat dintr-un fișier |
| Folosește I2S ca buzzer | Trimite alerta printr-o ieșire audio I2S |
| Folosește buzzer PWM | Acționează buzzer-ul cu PWM, ceea ce permite tonuri, nu doar o singură înălțime. Apare după ce este setat **Pinul GPIO al buzzer-ului de ieșire** |

### Modulul Store & Forward

Păstrează în memorie mesajele pentru nodurile care au fost temporar offline, apoi le redă când acele noduri se reconectează. Esențial pentru mesh-urile în care nodurile intră și ies din rază în mod regulat — asigură că mesajele nu se pierd în timpul deconectărilor scurte. Un server are nevoie de un ESP32 cu PSRAM sau de un nod Linux `meshtasticd`. Un nod cu rolul Router sau Router Late acționează ca server chiar dacă setarea de server este dezactivată.

| Setare | Descriere | Implicit |
|---------|-------------|---------|
| Limită de returnare a istoricului | Cele mai multe mesaje stocate returnate pe cerere. 0 înseamnă 25 | 0 |
| Fereastră de returnare a istoricului | Cât de în urmă, în minute, se returnează mesajele stocate. 0 înseamnă 240 | 0 |
| Numărul de înregistrări | Cele mai multe mesaje de stocat. 0 înseamnă trei sferturi din PSRAM-ul liber | 0 |
| Trimite pulsul | Anunță periodic că acest nod este un server de stocare și redirecționare | Dezactivat |
| Server | Acționează ca server de stocare și redirecționare pentru mesh | Dezactivat |
| Store and Forward activat | Pornește store and forward | Dezactivat |

### Modulul Test de rază

Instrument automat de testare a razei, pentru evaluarea calității legăturii dintre noduri. Când este activat, nodul transmite periodic mesaje de test cu contoare crescătoare. Un nod receptor înregistrează aceste mesaje, astfel încât puteți merge pe jos sau cu mașina și apoi să analizați la ce distanță au încetat să mai sosească mesajele.

Testul de rază funcționează doar pe un canal principal securizat. Cât timp canalul principal folosește cheia implicită, comenzile de interval și CSV rămân dezactivate — puteți totuși să opriți un modul deja activat — iar salvarea forțează dezactivarea modulului dacă canalul a revenit la public.

| Setare | Descriere | Implicit |
|---------|-------------|---------|
| Test de rază activat | Pornește testarea razei | Dezactivat |
| Salvează | Salvează datele primite ca CSV pe sistemul de fișiere al nodului. Doar pentru nodurile ESP32 | Dezactivat |
| Intervalul expeditorului | Timpul dintre transmisiile de test, ales dintr-o listă derulantă cu intervale fixe. **Nesetat** oprește trimiterea | Nesetat |

### Modulul Telemetrie

Controlează ce date de telemetrie partajează nodul dvs. cu mesh-ul. Telemetria include starea dispozitivului (baterie, timp de funcționare) și datele senzorilor de mediu (temperatură, umiditate, presiune).

Fiecare dintre cele patru grupuri de metrici are propriul comutator de activare și propriul interval, deci puteți raporta starea bateriei des și senzorii rar. Intervalele variază de la 30 de minute la 72 de ore.

| Setare | Descriere | Implicit |
|---------|-------------|---------|
| Metrici ai calității aerului activați | Raportează datele senzorilor de particule și CO₂ | Dezactivat |
| Intervalul metricilor calității aerului | Cât de des se raportează | — |
| Transmite metricile dispozitivului | Trimite metricile dispozitivului în mesh. Când este dezactivat, ajung doar la clienții conectați. Apare doar pe firmware 2.7.13 și mai nou | Dezactivat |
| Intervalul metricilor dispozitivului | Cât de des se raportează bateria, timpul de funcționare și utilizarea canalului | — |
| Afișează în Fahrenheit | Folosește °F pe ecranul dispozitivului. Este doar ecranul nodului — aplicația urmează limba telefonului dvs., vedeți [Unități și regiune](units-and-locale) | Dezactivat |
| Metrici de mediu activați | Raportează senzorii de mediu conectați | Dezactivat |
| Intervalul metricilor de mediu | Cât de des se raportează | — |
| Măsurarea puterii activată | Raportează citirile de tensiune și curent pe canal | Dezactivat |
| Intervalul metricilor de putere | Cât de des se raportează | — |
| Ecranul de putere | Afișează și citirile de putere pe ecranul dispozitivului | Dezactivat |
| Afișează calitatea aerului pe ecranul dispozitivului | Afișează și citirile calității aerului pe ecranul dispozitivului. Apare pentru firmware 2.7.18 și mai nou | Dezactivat |
| Afișează mediul pe ecranul dispozitivului | Afișează și citirile de mediu pe ecranul dispozitivului | Dezactivat |

Consultați [Telemetrie și senzori](telemetry-and-sensors) pentru senzorii acceptați și recomandările de configurare.

### Modulul Mesaje predefinite

Mesaje prestabilite, accesibile de la butoanele fizice ale nodului (pentru noduri cu encodere rotative, tastaturi sau alt hardware de intrare similar). Definiți o listă de mesaje de trimitere rapidă, care pot fi transmise fără telefon conectat — ideal pentru utilizarea în teren.

| Setare | Descriere | Implicit |
|---------|-------------|---------|
| Eveniment rotativ în sens orar / Eveniment rotativ în sens antiorar / Eveniment la apăsarea encoderului | Ce eveniment de tastă produce fiecare acțiune a encoderului: **Niciunul**, **Sus**, **Jos**, **Stânga**, **Dreapta**, **Selectare**, **Înapoi** sau **Anulare** | Niciunul |
| Mesaje | Listă de mesaje, câte unul pe linie | Gol |
| Pinul A / Pinul B / Pinul de apăsare | Cei trei pini la care este conectat encoderul rotativ | 0 |
| Encoder rotativ | Folosește un encoder rotativ ca dispozitiv de intrare | Dezactivat |
| Trimite clopoțel | Trimite un caracter clopoțel împreună cu mesajul, ca modulul Notificare externă al nodului receptor să poată suna | Dezactivat |
| Intrare Sus/Jos/Selectare | O schemă de intrare separată și mai simplă, cu butoane sus/jos/selectare, în loc de encoder | Dezactivat |

Unele plăci cu encodere sau taste integrate vin cu setările de intrare deja completate. Două câmpuri mai vechi, **Mesaje predefinite activate** și **Permite sursa de intrare**, apar doar pentru un nod cu firmware mai vechi de 2.7 sau cât timp au încă o valoare.

### Modulul Audio

Suport audio Codec2 pentru comunicarea vocală cu lățime de bandă redusă prin mesh. Aceasta este o funcție **experimentală**, care codifică vocea în pachete de date foarte mici folosind codecul Codec2. Necesită hardware specific, un microfon și un difuzor I2S, iar calitatea vocii este redusă.

| Setare | Descriere | Implicit |
|---------|-------------|---------|
| Rata de biți | Rata de biți Codec2, de la **450 bps** la **3200 bps**. Ratele mai mici folosesc mai puțină lățime de bandă și oferă un sunet mai slab | Implicit |
| Codec2 activat | Pornește modulul audio | Dezactivat |
| Pinul GPIO al ceasului I2S | Pinul GPIO pentru ceasul de biți I2S | 0 |
| Pinul GPIO pentru date I2S de intrare | Pinul GPIO pentru datele I2S de intrare | 0 |
| Pinul GPIO pentru date I2S de ieșire | Pinul GPIO pentru datele I2S de ieșire | 0 |
| Pinul GPIO de selectare a cuvântului I2S | Pinul GPIO pentru selectarea cuvântului I2S | 0 |
| Pinul PTT | Pinul GPIO pentru butonul de vorbire (apasă pentru a vorbi). 0 folosește GPIO 39 | 0 |

### Modulul Hardware de la distanță

Control GPIO prin rețeaua mesh. Permite unui nod de la distanță să citească sau să scrie pinii GPIO ai altui nod — util pentru activarea releelor, citirea comutatoarelor sau controlul hardware-ului extern de la distanță.

> ⚠️ **Avertisment:** Activarea **Permite accesul la pinii nedefiniți** le dă nodurilor de la distanță acces la toți pinii GPIO, ceea ce ar putea interfera cu hardware-ul propriu al nodului. Activați-o doar pe noduri GPIO dedicate.

| Setare | Descriere | Implicit |
|---------|-------------|---------|
| Permite accesul la pinii nedefiniți | Permite accesul la orice pin GPIO (risc de securitate) | Dezactivat |
| Pinii disponibili | Până la 4 pini GPIO pe care nodul îi expune pentru citire/scriere de la distanță | Niciunul |
| Hardware de la distanță activat | Pornește accesul GPIO de la distanță | Dezactivat |

### Modulul Informații despre vecini

Transmite informații despre vecinii auziți direct, permițând cartografierea topologiei mesh-ului. Fiecare nod activat transmite periodic o listă a celorlalte noduri pe care le poate auzi și calitatea semnalului lor.

| Setare | Descriere | Implicit |
|---------|-------------|---------|
| Informații despre vecini activate | Pornește transmiterea informațiilor despre vecini | Dezactivat |
| Transmite prin LoRa | Transmite informațiile despre vecini și prin LoRa, nu doar prin MQTT și aplicația conectată. Nu este disponibil pe un canal cu cheia și numele implicite | Dezactivat |
| Interval de actualizare | Cât de des se transmite lista de vecini, în secunde. Minimum 4 ore | 0 (implicitul firmware-ului) |

Consultați [Descoperirea locală a mesh-ului](discovery) pentru cum se folosesc datele despre vecini la explorarea topologiei mesh-ului.

### Modulul Iluminare ambientală

Controlează LED-urile RGB adresabile NeoPixel sau alte LED-uri de pe hardware compatibil. Pot fi folosite ca indicatoare vizuale de stare, lumini de notificare sau efecte decorative.

Alegeți culoarea cu rândul **Culori predefinite** al mostrei sau cu glisoarele **Roșu**, **Verde** și **Albastru**. **Avansat** deschide câmpuri numerice pentru aceleași trei valori.

| Setare | Descriere | Implicit |
|---------|-------------|---------|
| Curent | Curentul de alimentare al LED-ului, de la 0 la 31 | 10 |
| Starea LED-ului | Pornește sau oprește LED-ul | Dezactivat |
| Roșu / Verde / Albastru | Valorile individuale ale canalelor de culoare, de la 0 la 255 | Calculate din numărul nodului |

### Modulul Senzor de detecție

Transformă nodul dvs. într-un sistem de alertă pentru senzor de mișcare sau de ușă. Când un pin GPIO detectează o schimbare de stare (mișcare detectată, ușă deschisă), nodul transmite un mesaj de alertă în mesh.

| Setare | Descriere | Implicit |
|---------|-------------|---------|
| Senzor de detecție activat | Pornește senzorul de detecție. Trebuie să fie activat și pentru nodurile care primesc alertele sale sau care reprezintă grafic jurnalul său | Dezactivat |
| Pinul GPIO de monitorizat | Pinul GPIO conectat la senzor. 0 dezactivează modulul | 0 |
| Timpul minim între transmiterile de detecție | Timpul minim între transmiterile de alertă | 0, pe care firmware-ul îl tratează ca 1 oră (12 ore pe rolurile Router) |
| Nume | Nume personalizat pentru acest senzor, folosit în mesajele sale | Gol |
| Trimite clopoțel | Include un caracter clopoțel în alerte | Dezactivat |
| Intervalul de transmitere a stării | Cât de des se trimite starea senzorului, indiferent dacă s-a detectat ceva. **Nesetat** trimite doar la detecție | Nesetat |
| Tip de declanșare | Cum se mapează starea pinului pe un eveniment de detecție: **Sus**, **Jos**, **Front ascendent**, **Front descendent**, **Ambele fronturi, sus** sau **Ambele fronturi, jos** | Sus |
| Folosește rezistența internă de tracțiune în sus | Activează rezistența internă de tracțiune în sus a pinului | Dezactivat |

### Modulul Paxcounter

Contor de persoane care folosește cererile de sondare Wi-Fi și BLE. Numără dispozitivele din apropiere ascultând pasiv cererile de sondare pe care le emit telefoanele și laptopurile când caută rețele. Disponibil doar pe dispozitive ESP32. Numărările sunt aproximative, deoarece o persoană poate avea mai multe dispozitive, deci modulul este potrivit pentru estimarea traficului de persoane la trasee sau la locuri de evenimente.

| Setare | Descriere | Implicit |
|---------|-------------|---------|
| Prag BLE (dBm) | Aceeași limită pentru anunțurile BLE | 0, pe care firmware-ul îl tratează ca −80 dBm |
| Contor PAX activat | Pornește numărarea persoanelor. Wi-Fi și Bluetooth trebuie să fie ambele dezactivate pe nod ca să funcționeze | Dezactivat |
| Interval de actualizare | Cât de des se raportează numărările | — |
| Prag Wi-Fi (dBm) | Ignoră sondele Wi-Fi mai slabe decât această valoare, ca dispozitivele îndepărtate să nu fie numărate | 0, pe care firmware-ul îl tratează ca −80 dBm |

### Modulul Mesaj de stare

Mesajul de stare nu are un ecran de modul. Se editează împreună cu restul identității nodului, în [Setări — Dispozitiv și utilizator](settings-radio-user#profilul-utilizatorului).

### Modulul Mesh Beacon

Transmite o invitație către mesh-ul dvs. și primește invitații de la alții. Intrarea apare doar pe nodurile cu firmware 2.8.0 sau mai nou. Consultați [Descoperirea locală a mesh-ului](discovery) pentru ghidul complet.

### Modulul TAK

Integrarea Team Awareness Kit pentru interoperabilitatea cu ATAK și WinTAK. Intrarea se numește **TAK (ATAK)**. Două condiții trebuie să fie îndeplinite înainte ca ea să apară în lista de module: nodul rulează firmware 2.8.0 sau mai nou, iar **Rolul dispozitivului** din **Setări → Configurarea dispozitivului → Dispozitiv** este setat la **TAK** sau **TAK Tracker**. Consultați [Integrarea TAK](tak) pentru configurarea și utilizarea detaliată.

## Administrare

### Administrarea de la distanță

Administrarea de la distanță modifică setările altui nod prin mesh. Nodul-țintă trebuie să treacă cheia publică a nodului dvs. printre intrările sale **Cheie de administrator**, setate pe ecranul său **Setări → Securitate**.

1. Atingeți nodul-țintă din lista de noduri pentru a deschide ecranul său de detalii.
2. În cartonașul **Administrare**, atingeți **Administrare de la distanță**. Aplicația stabilește mai întâi o sesiune cu nodul, afișând *Se stabilește sesiunea de la distanță…*, apoi deschide **Setările** sale.
3. Modificați configurația.
4. Atingeți **Salvați** sau **Salvați și reporniți**. Modificările sunt trimise prin mesh.

### Acțiuni asupra dispozitivului

**Setări → Administrare** conține acțiuni unice, fiecare în spatele unui dialog de confirmare:

| Acțiune | Ce face |
|---|---|
| Setează ora | Trimite ceasul telefonului dvs. către nod |
| Repornire | Repornește nodul |
| Repornire în modul DFU | Repornește un nod nRF52 în bootloader, unde rămâne în afara mesh-ului până când se încarcă firmware nou sau până când este resetat. Pe bootloader 2.6.0 și mai nou, pornește firmware-ul instalat după 6 minute fără activitate de actualizare. Apare doar pentru nodurile nRF52 |
| Oprire | Oprește nodul |
| Resetare din fabrică | Readuce fiecare setare la valoarea implicită din fabrică |
| Resetarea bazei de date a nodurilor | Șterge baza de date a nodurilor. Acest dialog are un comutator **Păstrați favoritele?** |

> ⚠️ **Avertisment:** Resetarea din fabrică șterge toate setările, canalele și cheile și nu poate fi anulată. Înainte de resetare, folosiți **Exportați configurația** pentru a salva setările nodului și **Salvați cheile** de pe ecranul Securitate pentru a salva cheile, ca să le puteți readuce după aceea.

### Backup și restaurare

**Setări → Backup și restaurare** scrie întreaga configurație a nodului conectat într-un fișier cu **Exportați configurația**, iar un fișier salvat este citit înapoi cu **Importați configurația**. Setările Managementului traficului sunt exportate, dar nu sunt aplicate la import. Exportați înainte de o resetare din fabrică sau pentru a copia configurația unui nod pe altul. Secțiunea apare doar pentru propriul dvs. nod, nu prin administrarea de la distanță.

Aceeași secțiune face backup și pentru datele proprii ale aplicației pentru un nod: mesajele și nodurile sale, așa cum sunt stocate în aplicație, nu setările nodului.

- **Salvați datele aplicației** salvează aceste date într-un fișier care poartă numele nodului și data. Include și drumețiile cu fotografiile lor, rezultatele reținute ale planificatorului, istoricul dispozitivelor, zonele de propagare salvate, straturile de hartă importate și conversațiile și memoria asistentului. Restaurarea le adaugă înapoi și nu șterge celelalte (lista rezultatelor planificatorului și istoricul aceluiași dispozitiv sunt luate din copie). Hărțile descărcate, terenul, clădirile și modelele rămân în afara copiei.
- **Restaurați datele aplicației** înlocuiește mesajele și nodurile aplicației pentru acel nod cu un backup, după confirmare. Acceptă doar un backup nealterat, făcut de o aplicație cu aceeași versiune a bazei de date. Restaurarea are efect după ce reporniți aplicația și reconectați nodul.

Ambele opțiuni deconectează mai întâi nodul, după ce întreabă, și acționează asupra datelor nodului care era conectat. Dacă niciun nod nu este conectat, acționează asupra celui conectat cel mai recent. Rămân dezactivate, cu mesajul *Conectați-vă mai întâi la un dispozitiv radio. Nu există încă date ale aplicației de salvat sau restaurat.*, până când aplicația a stocat date pentru un nod.

### Avansat

**Setări → Avansat** adună instrumentele care citesc sau rescriu starea locală și sunt afișate la fel doar pentru propriul dvs. nod: **Actualizarea firmware-ului** pe hardware compatibil cu OTA, **Curățarea bazei de date a nodurilor**, **Server TAK**, **Descoperirea locală a mesh-ului** și **Panoul de depanare**.

#### Curățarea bazei de date a nodurilor

Elimină noduri din baza de date a nodurilor — din copia aplicației *și* din cea a nodului, deci nu este o simplă curățare de afișare. Cele două filtre se combină, în loc să acționeze separat; ecranul o spune astfel: *Selecțiile se adună.*

- **Curățați nodurile văzute ultima dată mai demult de N zile** — se aplică mereu. Glisorul merge de la 7 zile la 365 și pornește de la 30; cu **Curățați doar nodurile necunoscute** activat, limita inferioară scade la 0.
- **Curățați doar nodurile necunoscute** — restrânge aceeași curățare la nodurile care nu și-au trimis niciodată informațiile despre utilizator. Limita de vechime se aplică în continuare pe deasupra.

Ecranul listează nodurile puse în coadă pentru ștergere pe măsură ce modificați filtrele. **Curățați acum** duce curățarea până la capăt, după încă o confirmare, și nu poate fi anulată. Nodurile favorite, nodurile ignorate și nodurile cu o cheie publică auzite în ultimele șapte zile nu sunt niciodată eliminate, indiferent de filtre — de aceea lista din coadă poate fi mai scurtă decât vă așteptați.

#### Panoul de depanare

Deschide filele **Pachete** și **Jurnalele aplicației** pentru vizualizarea, filtrarea și exportul ieșirii de diagnostic. Consultați [Jurnalele de depanare](debug-logs) pentru ghidul complet.

### Setările aplicației

Secțiunea **Aplicație** din ecranul **Setări** configurează aplicația, nu nodul, și apare doar când este selectat propriul dvs. nod. Conține, în ordine:

- **Permiteți analize și raportarea erorilor.** — acceptați sau refuzați diagnosticarea. Doar versiunea Google Play.
- **Trimiteți locația telefonului în mesh** — partajează poziția acestui telefon când nodul nu are fix GPS. Are nevoie de locație precisă: cu locația aproximativă permisă, activarea cere locație precisă. Cât timp telefonul stă nemișcat, GPS-ul său se odihnește: după trei fixuri consecutive în aceeași zonă, la precizia cu care nodul dvs. își partajează poziția, aplicația încetează să mai ceară locația până când telefonul se mișcă, iar nodul continuă să transmită ultima poziție. GPS-ul rămâne pornit când niciun canal nu partajează o poziție, la precizie maximă, pe rolul Pierdut și găsit sau pe un telefon fără senzor de mișcare.
- **Codificare compactă pentru chirilic** — cum sunt tratate caracterele asemănătoare din nume.
- **Limba**, **Tema** și **Unitățile**. Pe lângă luminos, întunecat și dinamic, **Tema** are două teme **alb-negru** (luminos: fond alb și text închis; întunecat: fond negru și text luminos). În ele, întregul interior al aplicației este în nuanțe de gri, inclusiv semnalul, graficele, culorile nodurilor și harta. Dialogurile și meniurile pot afișa încă câteva culori. **Unitățile** sunt metrice, imperiale sau urmează sistemul și sunt intrarea către care vă trimite [Unități și regiune](units-and-locale).
- **Afișează marcajele de timp complete ale mesajelor**.
- **Limita cache-ului bazei de date a dispozitivului**, care stabilește cât istoric se păstrează.
- **Exportă pachetele test de rază**, **Exportă toate pachetele** și **Exportă baza de date a nodurilor**.
- **Aspectul nodurilor** — cât detaliu arată fiecare rând din lista de noduri.
- **Configurarea Wi-Fi pentru mPWRD-OS** — consultați [Conexiuni](connections).
- **Filtrul de mesaje** — ascunde mesajele primite care conțin cuvinte pe care le enumerați. Fără cuvinte configurate, nu face nimic.
- **AI de sistem** — apare doar acolo unde funcțiile aplicației sunt disponibile; consultați [Funcțiile aplicației](app-functions).

O secțiune **Permisiuni** stă deasupra **Aplicației**, ca un utilizator care a omis o permisiune la configurare să poată reveni la ea. **Informații** stă sub ea, cu **Afișează introducerea**, **Notificările aplicației**, **Setările sistemului**, **Despre**, versiunea aplicației și **Chirpy Hop**, jocul de alergare. **Ajutor și documentație** încheie ecranul.

### Despre

**Setări → Despre** conține identitatea aplicației, nu a nodului, în trei secțiuni:

- **Ce este MT_SW?** — o scurtă descriere a proiectului.
- **Aplicații** — se deschide cu **Ai nevoie de hardware?**, o prezentare rotativă a unor dispozitive populare, care duce la locul unde îl puteți cumpăra. Listează și depozitul GitHub, versiunea aplicației care rulează și **Mulțumiri** (vedeți secțiunea următoare).
- **Informații despre proiect** — leagă la site-ul web, la această documentație și la licența GNU GPL v3 sub care este lansată aplicația.

Subsolul indică drepturile de autor și faptul că aplicația este software liber, fără garanție, pe care îl puteți redistribui sub aceeași licență.

### Mulțumiri

Accesat din **Despre**, acesta listează fiecare bibliotecă open-source livrată de aplicație, cu licența sa, generată la compilare de AboutLibraries.

### Depanarea administrării de la distanță

- **„Nu s-a putut contacta nodul — încercați din nou sau apropiați-vă.”** Ținta poate fi în afara razei sau offline ori nu trece cheia publică a nodului dvs. printre cheile de administrator. Verificați intrările **Cheie de administrator** de pe nodul-țintă.
- **„Conectați-vă la un dispozitiv radio pentru a administra nodurile de la distanță.”** Propriul dvs. nod nu este conectat. Reconectați-l din ecranul [Conexiuni](connections).
- **Modificările nu se aplică** — unele setări necesită o repornire pentru a avea efect. Încercați acțiunea Repornire după salvare.

## Subiecte înrudite

- [Setări — Dispozitiv și utilizator](settings-radio-user) — setările de bază ale nodului și profilul de utilizator
- [Referința modulelor de configurare](https://meshtastic.org/docs/configuration/module) — documentația detaliată a modulelor pe meshtastic.org
- [FAQ](https://meshtastic.org/docs/faq/) — întrebări frecvente pe meshtastic.org
