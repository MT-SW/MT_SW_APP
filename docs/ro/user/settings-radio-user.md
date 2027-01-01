---
title: Setări — Dispozitiv și utilizator
parent: Ghidul utilizatorului
nav_order: 7
last_updated: 2026-12-18
description: Configure your node hardware, LoRa presets, user profile, position sharing, power management, and security.
aliases:
  - settings
  - radio-config
  - user-config
  - lora
---

# Setări — Dispozitiv și utilizator

Configurați identitatea utilizatorului nodului dvs., regiunea și parametrii LoRa, comportamentul poziției și al alimentării, conectivitatea de rețea și Bluetooth, precum și setările de securitate.

## Cum funcționează aceste ecrane

Totul se află pe ecranul **Setări**. **Utilizator**, **LoRa**, **Canale** și **Securitate** sunt listate direct acolo, sub **Configurare**. **Dispozitiv**, **Poziție**, **Alimentare**, **Rețea**, **Afișaj** și **Bluetooth** sunt cu un nivel mai jos, sub **Setări → Configurația dispozitivului**. **Rețea** apare doar pe noduri cu Wi-Fi sau Ethernet, iar **Bluetooth** doar pe noduri cu Bluetooth.

Câmpul **Caută în setări** din partea de sus a ecranului **Setări** găsește o setare după numele ei, descrierea sa sau un termen înrudit, cum este *ttl* pentru **Limita de hopuri**. Alegerea unui rezultat deschide ecranul care conține setarea, derulează până la ea și o evidențiază pentru o clipă. Cât timp administrați un nod de la distanță, rezultatele lasă afară setările aplicației de pe acest telefon.

Fără niciun nod conectat, ecranele se deschid în continuare și arată setările citite ultima dată de la propriul nod, sub rândul *Conectați-vă la un dispozitiv ca să modificați aceste setări.* Comenzile rămân dezactivate până se conectează un nod.

Setările folosesc comenzile standard de preferințe — liste derulante, comutatoare și glisoare:

| Comandă | Captură de ecran |
|---------|------------|
| Listă derulantă | ![O setare de tip listă derulantă, extinsă pentru a arăta lista opțiunilor](../../assets/screenshots/settings_dropdown.png) |
| Comutator | ![O setare de tip comutator în poziția pornit](../../assets/screenshots/settings_switch.png) |
| Glisor | ![O setare de tip glisor cu valoarea sa numerică actuală afișată](../../assets/screenshots/settings_slider.png) |

## Setările utilizatorului

### Profilul utilizatorului

La **Setări → Utilizator**. Ecranul arată și **ID-ul nodului** și **Modelul hardware**, doar pentru citire.

| Setare | Descriere | Implicit |
|---------|-------------|---------|
| Radioamator licențiat (Ham) | Activați dacă dețineți o licență de radioamator. Activarea trece printr-o fereastră de confirmare, deoarece modul licențiat elimină cheile de criptare a canalului și trimite tot traficul în clar. Pe firmware care semnează pachetele, rezumatul adaugă că un NodeInfo semnat leagă indicativul dvs. de cheia nodului, fără să dovedească că dețineți licența, și că semnarea detectează modificările, dar nu face traficul privat și nu oprește reluarea. Pe nodul dvs., apoi, **Nume lung** devine **Indicativ** (până la 7 caractere) și apare un câmp separat, opțional, **Nume lung**, adăugat după indicativ. Prin administrarea de la distanță, câmpul rămâne **Nume lung** | Dezactivat |
| Nume lung | Numele pe care nodul dvs. îl difuzează. Până la 24 de octeți pe firmware 2.8 sau mai nou și 39 pe firmware mai vechi. Ca să redenumiți un alt nod doar pe acest dispozitiv, vezi [Nume afișate](nodes#nume-afișate) | Setat de firmware |
| Nume scurt | Până la patru caractere | Setat de firmware |
| Mesaj de stare | O stare scurtă, publică, cu text liber, pe care alte noduri o afișează lângă nodul dvs., până la 80 de octeți, ștearsă cu **✕** din câmp. Nodul o difuzează în mesh când o schimbați și din nou la fiecare 12 ore. Necesită firmware 2.7.20 sau mai nou și lipsește în rest | Gol |
| Nu se poate trimite mesaj | Marchează nodul ca nemonitorizat sau de infrastructură, unul căruia nimeni nu ar trebui să-i trimită mesaje. Această aplicație îl arată cu o pictogramă în lista nodurilor. Pentru a-l schimba este necesar firmware 2.6.9 sau mai nou | Dezactivat |

### Aplicarea modificărilor

Bara de jos apare imediat ce schimbați ceva. **Renunță** aruncă modificarea, iar celălalt buton o scrie pe nod: se numește **Salvează și repornește** pe ecranele pe care firmware-ul le aplică printr-o repornire — Poziție, Rețea, Bluetooth, Securitate și majoritatea ecranelor de module — și **Salvează** peste tot în rest.

Mesajul de stare se salvează cu același buton **Salvează**, dar nu repornește niciodată nodul — și, ca restul acestui ecran, poate fi modificat pe un nod de la distanță pe care îl administrați. Pentru propriul nod există o scurtătură cât timp este conectat: țineți apăsat nodul dvs. în [lista nodurilor](nodes.md) și alegeți **Actualizează starea**. Firmware-ul mai vechi și un nod deconectat nu au scurtătură — câmpul în sine rămâne calea de acces.

## Configurația dispozitivului

La **Setări → Configurația dispozitivului → Dispozitiv**. Aceste setări stabilesc rolul nodului în mesh și comportamentul său hardware local.

| Setare | Descriere | Implicit |
|---------|-------------|---------|
| GPIO buton / GPIO buzzer | Avansat: de ce pini sunt conectați butonul utilizatorului și buzzer-ul PWM | 0 (implicit al plăcii) |
| Rol dispozitiv | Comportamentul nodului: **Client**, **Client Mute**, **Client Hidden**, **Client Base**, **Router**, **Router Late**, **Tracker**, **Sensor**, **TAK**, **TAK Tracker** sau **Lost and Found**. Descrierea rolului selectat apare sub câmp. Alegerea **Router** sau **Router Late** deschide o fereastră în care confirmați că ați citit ghidul privind rolurile dispozitivului, înainte ca **Accept** să fie activat | Client |
| Dezactivează pulsul LED | Controlează LED-ul de stare care clipește. În ciuda denumirii, comutatorul este pornit cât timp LED-ul clipește | Pornit (LED-ul clipește) |
| Atingere dublă ca buton | Tratează o atingere dublă pe un accelerometru acceptat ca apăsare de buton | Dezactivat |
| Interval de difuzare a informațiilor nodului | Cât de des își anunță din nou nodul prezența. O listă cu intervale fixe: **Nesetat**, apoi de la 3 la 72 de ore | 3 ore |
| Mod de retransmitere | Ce pachete retransmite nodul: **Toate**, **Toate fără decodare**, **Doar local**, **Doar cunoscute**, **Niciunul** sau **Doar portnum-urile de bază**. Descrierea modului selectat apare sub câmp. **Niciunul** nu este permis cu rolurile Router | Toate |
| Fus orar | Șir de fus orar POSIX pentru datele de pe ecranul nodului și din jurnalul său. **Folosiți fusul orar al acestui dispozitiv** îl completează de pe telefonul sau calculatorul pe care rulează aplicația, iar **✕** îl șterge | Gol |
| Ping ad-hoc la triplu clic | Trimite o poziție pe canalul principal când butonul utilizatorului este apăsat de trei ori | Pornit |

## Configurația LoRa

La **Setări → LoRa**. Aceste setări decid unde și cum transmite nodul. Regiunea, presetul și setările manuale ale modemului se află pe cartela **Opțiuni**. Restul se află la **Avansat**.

> ⚠️ **Important:** Funcționarea fără regiunea corectă poate încălca reglementările radio locale. Vezi [ghidul de configurare a regiunii](https://meshtastic.org/docs/getting-started/initial-config) de pe meshtastic.org pentru detalii.

| Setare | Descriere | Implicit |
|---------|-------------|---------|
| Lățime de bandă (kHz) | Doar în modul manual: lățimea de bandă a canalului în kHz, scrisă direct. Pe regiunea de 2,4 GHz, aplicația oferă în schimb o listă cu lățimile de bandă pe care le acceptă nodul dvs., în frunte cu **Implicit (812,5 kHz)**. O valoare salvată care nu se află pe acea listă apare ca *Neacceptată* și blochează salvarea până alegeți una acceptată | Din preset |
| Rată de codare | Doar în modul manual: de la 5 la 8, numitorul lui 4/n. Mai multă redundanță înseamnă mai mult timp în aer | Din preset |
| Suprascriere rată de codare | Doar în modul preset, firmware 2.7.18 sau mai nou: ridică rata de codare a presetului pentru mai multă corectare a erorilor, păstrând lățimea sa de bandă și factorul de împrăștiere. Se oferă doar ratele peste cea a presetului, iar un preset deja la 4/8 nu are niciuna. Nodurile de pe același preset se aud încă între ele, dar fiecare pachet durează mai mult în aer și folosește mai mult din ciclul de utilizare. Trecerea la un preset care deja îndeplinește suprascrierea o resetează la implicitul presetului | Implicitul presetului |
| Suprascriere frecvență | Înlocuiește direct frecvența de funcționare calculată, în MHz. Nu adaugă un decalaj la valoarea calculată. Cât timp este 0, câmpul arată frecvența calculată cu **Auto** alături | 0 (se folosește cea calculată) |
| Slot de frecvență | Ce slot din banda regiunii să se folosească. La 0, regiunea alege slotul, de obicei după numele canalului principal, iar câmpul arată acel slot cu **Auto** alături | 0 (automat) |
| Limita de hopuri | De câte ori poate fi repetat un mesaj înainte să nu mai fie retransmis, de la 0 la 7 | 3 |
| Ignoră MQTT | Elimină pachetele sosite prin MQTT, nu prin aer. Firmware-ul activează asta automat ori de câte ori alegeți o regiune cu limită de ciclu de utilizare — benzile UE, Thailanda și Ucraina 433 | Dezactivat, până alegeți o regiune cu limită de ciclu de utilizare |
| OK pentru MQTT | Permite ca pachetele dvs. să fie retransmise către MQTT de către gateway-uri | Dezactivat |
| Suprascrie ciclul de utilizare | Ignoră limita ciclului de utilizare a regiunii. Ilegal în majoritatea regiunilor; activați-l doar acolo unde licența dvs. o permite | Dezactivat |
| Ventilatorul PA dezactivat | Oprește ventilatorul amplificatorului de putere. Apare doar pe hardware care are unul | Dezactivat |
| Presetări | Compromisul dintre viteză și rază, listat cu numele complet, de exemplu **Long Range - Fast**. Vezi [Presetările modemului](#presetările-modemului) | Long Fast. Când un nod cu firmware 2.8 sau mai nou este setat prima dată la regiunea Statele Unite, aplicația alege Long Turbo |
| Regiune | Regiunea de reglementare pentru benzile de frecvență. Trebuie setată înainte de transmitere. Pe firmware 2.8 sau mai nou, prima regiune setată creează și cheia de identitate a nodului și îi dă un număr de nod nou | Nesetată (trebuie configurată) |
| Câștig RX amplificat | Câștig suplimentar la recepție pe radiourile SX126x; consumă puțin curent | Pornit |
| Factor de împrăștiere | Doar în modul manual: de la 5 la 12. Un număr mai mare acoperă mai mult, dar mai lent. Pe radiourile SX127x (RF95) firmware-ul nu acceptă 5 sau 6 și folosește 11 în schimb | Din preset |
| Transmisie activată | Dezactivarea face nodul doar de recepție | Pornit |
| Putere de transmisie | În dBm. 0 folosește cea mai mare putere legală în regiune, ceea ce se potrivește majorității nodurilor | 0 (maximul regiunii) |
| Mod transparent | Transformă nodul într-un modem LoRa brut pentru un alt program, cum este meshtasticd. Aplicația cere confirmare înainte de activare, deoarece mesajele, pozițiile, actualizările nodurilor și administrarea de la distanță încetează să funcționeze din aplicație cât timp este pornit. Îl puteți schimba doar pe nodul la care sunteți conectat; un nod de la distanță care îl are pornit se arată doar pentru citire, deoarece administrarea de la distanță nu ajunge la un nod în mod transparent. Firmware-ul care nu îl acceptă ignoră setarea, iar salvarea o spune. Vezi [Modul transparent](connections#mod-transparent) | Dezactivat |
| Folosește presetul | Dezactivați-l ca să setați manual **Factorul de împrăștiere**, **Rata de codare** și **Lățimea de bandă**, în loc să le luați din presetul modemului | Pornit |

Lista presetărilor este filtrată și după ce permite legal regiunea dvs., deci un preset permis într-o regiune nu apare în alta. Schimbarea regiunii poate face deci presetul actual ilegal — aplicația îl repară pentru dvs., trecând la implicitul regiunii, în loc să lase o setare nefolosibilă. Lista regiunilor în sine este filtrată după ce acceptă firmware-ul dvs., deci regiunile adăugate în 2.8 apar doar pe 2.8 sau mai nou, alături de regiunea pe care nodul o are deja setată.

Unele regiuni sunt alocări pentru radioamatori, ale căror presetări pot fi folosite doar de operatori licențiați. Pe firmware 2.8 sau mai nou, aplicația știe care sunt aceste regiuni și estompează întreaga listă **Presetări** până când **Radioamator licențiat (Ham)** este activat pentru nodul pe care îl configurați; textul de sub câmp o spune cât timp este estompată.

### Presetările modemului

Presetările Lite, Narrow, Medium Turbo și Tiny necesită firmware 2.8 sau mai nou — aplicația le ascunde pe nodurile mai vechi.

Acest tabel folosește numele scurte. Lista **Presetări** scrie fiecare nume complet, de exemplu **Long Range - Fast**, **Short Range - Turbo** și **Lite - Slow**.

Valorile **Limita SNR** sunt negative intenționat. LoRa poate decoda semnale *sub* nivelul de zgomot, deci o limită mai negativă înseamnă că presetul tolerează un semnal mai slab și mai zgomotos (mai multă rază). Vezi [Cum funcționează măsurătorul semnalului](signal-meter) pentru explicația completă.

| Preset | Rază | Viteză | Limita SNR | Cel mai potrivit pentru |
|--------|-------|-------|-----------|----------|
| Short Turbo | ~1 km | 21,9 kbps | −7,5 dB | Urban dens cu vizibilitate directă; aplicații cu mult trafic de date |
| Short Fast | ~3 km | 10,9 kbps | −7,5 dB | Cartiere urbane; clădiri la câteva străzi |
| Short Slow | ~5 km | 6,25 kbps | −10 dB | Rază scurtă în periferie; densitate moderată de clădiri |
| Medium Fast | ~5 km | 3,52 kbps | −12,5 dB | Zone periferice; densitate moderată de clădiri |
| Medium Slow | ~8 km | 1,95 kbps | −15 dB | Periferie/rural; rază moderată cu viteză mai mică |
| Long Turbo | ~10 km | 1,34 kbps | −17,5 dB | Rază similară cu Long Fast, dar cu lățime de bandă de 500 kHz; debit mai mare |
| Long Fast | ~10 km | 1,1 kbps | −17,5 dB | **Utilizare generală (implicit)** — rază și viteză echilibrate |
| Long Moderate | ~20 km | 0,34 kbps | −17,5 dB | Rural cu relief; utilizare ocazională |
| Lite Fast | ~5 km | 1,76 kbps | −12,5 dB | Banda SRD de 866 MHz din UE (lățime de bandă 125 kHz); comparabil cu Medium Fast |
| Lite Slow | ~10 km | 0,98 kbps | −15 dB | Banda SRD de 866 MHz din UE (lățime de bandă 125 kHz); comparabil cu Long Fast |
| Narrow Fast | ~5 km | 2,28 kbps | −7,5 dB | Banda de 868 MHz din UE (lățime de bandă 62,5 kHz); evită interferența cu alte dispozitive |
| Narrow Slow | ~10 km | 1,30 kbps | −10 dB | Banda de 868 MHz din UE (lățime de bandă 62,5 kHz); comparabil cu Long Fast |
| Medium Turbo | ~5 km | 7,0 kbps | −12,5 dB | Ca Medium Fast, dar cu lățime de bandă de 500 kHz; nu este legal în fiecare regiune. Necesită firmware 2.8 sau mai nou |
| Tiny Fast | ~10 km | 0,68 kbps | −7,5 dB | Benzi de radioamatori care limitează lățimea de bandă ocupată; aceste presetări folosesc 15,6 kHz. Necesită firmware 2.8 sau mai nou, un radio SX126x sau SX127x și un TCXO de ±5 ppm sau mai bun |
| Tiny Slow | ~20 km | 0,33 kbps | −10 dB | Aceleași restricții de bandă ca la Tiny Fast, rază mai mare. Aceleași cerințe de firmware, nod și TCXO |
| Long Slow | ~30 km | 0,18 kbps | −20 dB | Învechit. Încă selectabil, dar poate fi eliminat într-o versiune viitoare de firmware |
| Very Long Slow | ~40+ km | 0,09 kbps | −20 dB | Învechit. Firmware 2.6.5 și mai nou nu îl mai acceptă |

#### Alegerea unui preset al modemului

Presetul modemului controlează compromisul fundamental dintre **rază** și **debitul de date**:

- **Presetările mai lente** folosesc mai multă împrăștiere, făcând semnalele decodabile la niveluri de semnal mai slabe (limită SNR mai mică). Aceasta înseamnă rază mai mare, dar mai puțini octeți pe secundă.
- **Presetările mai rapide** împachetează mai multe date la fiecare transmisie, dar au nevoie de un semnal mai puternic pentru a fi decodate.

**Îndrumare practică:**

- **Mesh urban (multe noduri, distanțe scurte):** Folosiți **Long Fast** (implicit) sau **Short Fast**. Viteza mai mare înseamnă mai puțină aglomerare în aer când multe noduri împart canalul.
- **Mesh rural/rar (puține noduri, distanțe mari):** Folosiți **Long Moderate**. Raza contează mai mult decât viteza când nodurile sunt departe unul de altul.
- **Conformitate cu reglementările UE 866/868 MHz:** Folosiți **Lite Fast**, **Lite Slow**, **Narrow Fast** sau **Narrow Slow** — acestea sunt optimizate pentru benzile SRD/868 MHz din UE, cu lățimi de bandă mai înguste.
- **Legături fixe de infrastructură:** Folosiți **Short Turbo** sau **Long Turbo** pentru legături punct la punct dedicate, cu antene bune și vizibilitate directă.
- **Medii mixte:** Rămâneți la **Long Fast** — este implicitul comunității și asigură compatibilitatea cu ceilalți din zona dvs.

Toate nodurile de pe același canal trebuie să folosească același preset al modemului. Nodurile cu presetări diferite nu pot comunica, chiar dacă împart aceeași frecvență și aceeași cheie de criptare.

Estimările de rază din tabelul [Presetările modemului](#presetările-modemului) presupun relief plat și antene modeste. Avantajul altitudinii (deal, acoperiș) crește mult raza efectivă. Un Router bine plasat cu Long Fast poate adesea să depășească un nod de la sol cu Long Slow.

## Configurația afișajului

La **Setări → Configurația dispozitivului → Afișaj**. Acestea controlează **ecranul nodului**, nu cel al aplicației.

| Setare | Descriere | Implicit |
|---------|-------------|---------|
| Ceas pe 12 ore | Afișează ceasul nodului pe 12 ore, nu pe 24 | Dezactivat |
| Arată întotdeauna nordul | Apare doar pentru un nod cu firmware mai vechi de 2.7.1 sau cât timp setarea este încă pornită. Firmware 2.7.1 și mai nou o ignoră: stilul busolei se alege pe nod, în meniul său **Busolă** | Dezactivat |
| Titlu îngroșat | Desenează textul titlului ecranului îngroșat | Dezactivat |
| Interval de carusel | Cât de des trece nodul singur la următorul ecran: **Nesetat** (niciodată) sau de la 15 secunde la 15 minute | Nesetat |
| Orientarea busolei | Decalaj de rotație pentru rozeta busolei: **0°**, **90°**, **180°** sau **270°**, fiecare cu o variantă **Inversat** | 0° |
| Mod afișaj | Aspectul ecranului: **Aspect implicit 128x64**, **Optimizat pentru afișaje cu 2 culori**, **Bara de sus inversată pentru afișaje cu 2 culori** sau **Afișaje TFT cu culori complete** | Implicit, sau culoare la noduri cu ecran color |
| Unități de afișare | **Metric** sau **Imperial** pe ecranul nodului | Metric |
| Răsturnează ecranul | Răsturnează afișajul pentru un montaj inversat | Dezactivat |
| Nume lungi ale nodurilor | Afișează numele complete ale nodurilor pe ecranul nodului, în loc de cele scurte. Apare pentru firmware 2.7.13 și mai nou | Dezactivat |
| Baloane de mesaje | Desenează mesajele de pe ecranul nodului ca baloane. Apare pentru firmware 2.7.19 și mai nou | Pornit pentru un ecran color de 200 de pixeli sau mai mare, altfel dezactivat |
| Tip OLED | Înlocuiește detectarea automată a OLED-ului: **Detectează automat**, **SSD1306**, **SH1106**, **SH1107**, **SH1107 128x128** sau **SH1107 rotit** | Detectează automat |
| Ecran aprins pentru | Cât timp rămâne aprins afișajul după o apăsare de buton sau un mesaj primit: de la 15 secunde la 1 oră, sau **Mereu aprins** | 10 minute |
| Trezește ecranul la atingere sau mișcare | Aprinde ecranul când nodul este atins sau mutat. Necesită un accelerometru | Dezactivat |

## Configurația poziției

La **Setări → Configurația dispozitivului → Poziție**. Aceste setări decid de unde vine poziția nodului și cât de des este partajată.

| Setare | Descriere | Implicit |
|---------|-------------|---------|
| Interval de difuzare | Cel mai lung timp în care nodul nu își difuzează poziția: **Nesetat**, sau de la 1 minut la 72 de ore | 1 oră |
| Poziție fixă | Difuzează o **Latitudine**, **Longitudine** și **Altitudine** introduse manual, în loc de un fix GPS în timp real. **Setează din locația acestui dispozitiv** le completează de pe telefonul sau browserul care rulează aplicația. Pe Android, când aplicația nu are acces la locația precisă, mai întâi îl cere, iar dumneavoastră alegeți precisă sau aproximativă. Butonul care stabilește poziția fixă din locația dumneavoastră funcționează acum și pe computer. | Dezactivat |
| GPS Enable GPIO / GPS Receive GPIO / GPS Transmit GPIO | Avansat: pinii la care este conectat un modul GPS adăugat. Ascunse pe plăcile la care producătorul a conectat GPS-ul, dacă un pin nu are deja o valoare | 0 |
| Mod GPS | **Activat**, **Dezactivat** sau **Nu este prezent**. Ascuns cât timp **Poziție fixă** este pornit | Depinde de hardware |
| Distanța minimă | În metri. Cu **Poziție inteligentă** pornit, cât de mult trebuie să vă mutați înainte ca o difuzare să fie luată în considerare | 100 m |
| Intervalul minim | Cu **Poziție inteligentă** pornit, cel mai scurt interval între difuzări, odată ce distanța este atinsă | 5 minute |
| Indicatorii poziției | Un grup de casete de bifat care aleg ce câmpuri merg împreună cu o poziție, cum sunt altitudinea, referința și precizia sa, sateliții vizibili și marca de timp | **Altitudine**, **Altitudinea este nivelul mării**, **Viteza vehiculului**, **Direcția vehiculului**, **DOP**, **Numărul de sateliți** |
| Poziție inteligentă | Difuzare bazată pe mișcare, nu doar pe ceas | Pornit |
| Interval de actualizare | Cât de des cere nodul fixul de la GPS-ul său. Ascuns cât timp **Poziție fixă** este pornit | 2 minute |

## Configurația alimentării

La **Setări → Configurația dispozitivului → Alimentare**. Aceste setări fac compromisul dintre autonomia bateriei și disponibilitate.

| Setare | Descriere | Implicit |
|---------|-------------|---------|
| Suprascriere multiplicator ADC | Activează o corecție manuală pentru citirile tensiunii bateriei | Dezactivat |
| Suprascriere ADC | Factorul de corecție în sine, arătat doar cât timp suprascrierea este activă | — |
| Adresa I2C INA_2XX a bateriei | Adresa unui senzor extern de putere din seria INA, dacă este montat | 0 |
| Timp minim de trezire | Cel mai scurt timp în care nodul rămâne treaz după ce a fost trezit | 10 secunde |
| Economisire energie | Doarme cât mai mult posibil. La rolurile Tracker și Sensor include și radioul LoRa. Nu este pentru un nod pe care îl folosiți cu aplicația, sau pentru unul fără buton de utilizator | Dezactivat |
| Oprire la pierderea alimentării | Cât timp după ce alimentarea externă este scoasă nodul se oprește. **Nesetat** o dezactivează, iar valorile sub 30 de secunde se ridică la 30 | Nesetat |
| Durata somnului super profund | Cât timp durează cea mai adâncă stare de somn | — |
| Timp de așteptare Bluetooth | Cât timp așteaptă conectarea unui telefon înainte de a intra în somn | 1 minut |

## Configurația rețelei

La **Setări → Configurația dispozitivului → Rețea**, pe noduri cu Wi-Fi sau Ethernet. Când nodul este pe o rețea, o cartelă **Conexiuni actuale:** din partea de sus arată **IP Wi-Fi:** sau **IP Ethernet:**.

> ⚠️ **Atenție:** Activarea **Wi-Fi activat** sau **Ethernet activat** încheie conexiunea Bluetooth dintre telefonul dvs. și nod. Reconectați-vă ulterior prin rețea din ecranul [Conexiuni](connections), sau dezactivați din nou Wi-Fi din ecranul nodului sau prin USB. Salvarea acestui ecran repornește întotdeauna și nodul.

| Setare | Descriere | Implicit |
|---------|-------------|---------|
| Mod adresă | **DHCP**, sau **Static** cu cele patru câmpuri de adresă care urmează | DHCP |
| Ethernet activat | Folosește o conexiune prin cablu. Apare doar pe hardware care are Ethernet | Dezactivat |
| IP / Gateway / Subrețea / DNS | Adresa statică, arătată doar când **Mod adresă** este **Static** | — |
| Server NTP | Serverul de sincronizare a orei | `meshtastic.pool.ntp.org` |
| Parolă | Parola rețelei. Apare doar după ce **Wi-Fi activat** este pornit | — |
| Server Rsyslog | Server de jurnalizare la distanță | — |
| SSID | Numele rețelei la care se conectează. Apare doar după ce **Wi-Fi activat** este pornit. **Alegeți o rețea Wi-Fi din listă** arată rețelele de 2,4 GHz din jurul telefonului sau calculatorului (rețeaua actuală este în frunte, un lacăt marchează rețelele cu parolă). După ce alegeți o rețea cu parolă, o fereastră separată o cere, iar după **Conectează** radioul primește rețeaua și parola deodată și se alătură (ca la **Trimite**); o rețea fără parolă se conectează imediat. Aplicația nu citește niciodată parolele salvate ale telefonului. **Scanează codul QR Wi-Fi** completează acest câmp și **Parola** dintr-un cod QR Wi-Fi standard; pe Android, ținerea telefonului lipit de o etichetă NFC Wi-Fi cât timp este deschis acest ecran le completează la fel, iar aplicația oferă să deschidă setările sistemului dacă NFC este dezactivat | — |
| Difuzare UDP | Partajează traficul mesh cu alte noduri prin rețeaua locală | Dezactivat |
| Wi-Fi activat | Conectează nodul la Wi-Fi | Dezactivat |

![Configurația rețelei cu o adresă IPv4 statică introdusă](../../assets/screenshots/settings_ipv4_field.png)

## Configurația Bluetooth

La **Setări → Configurația dispozitivului → Bluetooth**, pe noduri cu Bluetooth.

| Setare | Descriere | Implicit |
|---------|-------------|---------|
| Bluetooth activat | Pornește sau oprește Bluetooth-ul nodului | Pornit, cu excepția unor noduri cu ecran color |
| PIN fix | Codul PIN pentru asociere, folosit cu **PIN fix**. Trebuie să aibă șase cifre, de la 100000 la 999999, deci un zero de la început nu este permis. Câmpul devine roșu și **Salvează** rămâne dezactivat când ați editat PIN-ul într-unul nevalid sau când **Mod asociere** este **PIN fix** și PIN-ul este nevalid | 123456 |
| Mod asociere | **PIN aleatoriu**, **PIN fix** sau **Fără PIN (Just Works)** | **PIN aleatoriu** la noduri cu ecran, **PIN fix** la cele fără |

## Configurația securității

La **Setări → Securitate**. Ecranul este grupat în cartele: **Autenticitatea pachetelor**, **Cheia pentru mesaje directe** (perechea de chei a nodului dvs.), **Chei de administrare**, **Jurnale** și **Administrare**.

| Setare | Descriere | Implicit |
|---------|-------------|---------|
| Cheie de administrare | Chei publice autorizate să administreze de la distanță acest nod, până la trei | Niciuna |
| Chei de rezervă | Salvează pe acest telefon o copie de rezervă criptată a cheilor nodului. Doar pentru propriul nod și nu în aplicația pentru calculator | — |
| Jurnale de depanare | Trimite jurnalizarea de depanare în timp real pe serial și vizualizează și exportă, prin Bluetooth, jurnalele nodului cu pozițiile ascunse | Dezactivat |
| Șterge copia de rezervă a cheilor | Elimină de pe acest telefon copia de rezervă stocată a cheilor | — |
| Dispozitiv administrat | Blochează întreaga listă Configurație, nu doar canalele — fiecare setare a nodului devine doar pentru citire și doar un administrator poate schimba ceva. Poate fi selectat doar după ce o **Cheie de administrare** are o cheie de 32 de octeți, iar salvarea fără nicio cheie de administrare de 32 de octeți o dezactivează. Aplicația verifică doar lungimea, deci confirmați că un dispozitiv administrator deține cheia privată corespunzătoare înainte să activați asta. Dacă toate cheile de administrare sunt pierdute, singura recuperare este ștergerea nodului cu [Web Flasher](https://flasher.meshtastic.org) | Dezactivat |
| Cheie privată | Cheia privată a nodului dvs. (de tratat cu grijă). Apare ascunsă când vizualizați alt nod prin administrarea de la distanță — firmware-ul nu o trimite | Generată de nod |
| Nivel de protecție | Cum sunt tratate pachetele nesemnate: **Strict — Cere autentificare**, **Echilibrat — Preferă autentificate** sau **Compatibil — Acceptă nesemnate**. Necesită firmware care acceptă semnarea pachetelor; **Strict** cere confirmare | Compatibil |
| Cheie publică | Cheia publică a nodului dvs. (doar pentru citire) | Derivată din cheia privată |
| Regenerează cheia privată | Emite o nouă pereche de chei pentru acest nod, după o confirmare. Fiecare partener care vă cunoștea cheia veche trebuie să afle cea nouă | — |
| Restaurează cheile | Scrie înapoi pe nod cheile salvate (disponibil după ce există o copie de rezervă) | — |
| Consolă serială | Consolă serială prin API-ul Stream | Pornit |

### Modul de blocare

Blocarea criptează stocarea dispozitivului și cere o parolă pentru fiecare conexiune. Necesită firmware care o acceptă; rândul nu apare altfel.

> ⚠️ **Atenție:** Nu există recuperare a parolei. Dacă o pierdeți, singura cale de a recăpăta accesul este ștergerea dispozitivului,
> ceea ce îi distruge cheile, canalele și setările.

Activarea vă cere să setați și să confirmați o parolă și să confirmați că **blochează portul de depanare (SWD) pe hardware-ul unde blocarea intră în vigoare**. Această parte nu se poate anula din aplicație. Dezactivarea ulterioară a blocării decriptează stocarea și repornește dispozitivul, dar portul rămâne blocat. Redeschiderea lui cere o ștergere completă a cipului cu o sondă de depanare, care distruge tot ce se află pe dispozitiv.

Pe lângă parolă, setați limitele care încheie automat o sesiune:

| Câmp | Ce face |
|---|---|
| Porniri rămase | De câte porniri ale dispozitivului supraviețuiește starea deblocată. Începe de la 50 |
| Ore până la expirare | Durata de viață, după ceasul de perete, a stării deblocate |
| Limită de sesiune (minute) | O limită de timp de funcționare pe fiecare pornire pentru starea deblocată. 0, implicitul, înseamnă fără limită |

Odată activ, rândul arată *Activ — stocare criptată, această conexiune autentificată* când este deblocat, sau *Activ — introduceți parola ca să deblocați această conexiune* când nu este. **Blochează acum** încheie imediat sesiunea curentă. Parolele greșite repetate sunt limitate la o frecvență, cu o pauză înainte să puteți încerca din nou.

## Subiecte înrudite

- [Setări — Module și administrare](settings-module-admin) — module opționale de funcții și administrarea dispozitivului
- [Măsurătorul semnalului](signal-meter) — cum influențează presetările modemului pragurile calității semnalului
- [Configurația LoRa](https://meshtastic.org/docs/configuration/radio/lora) — referința detaliată a setărilor LoRa de pe meshtastic.org
- [Configurația inițială](https://meshtastic.org/docs/getting-started/initial-config) — ghidul de configurare a regiunii de pe meshtastic.org
