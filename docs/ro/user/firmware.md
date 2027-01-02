---
title: Actualizări de firmware
parent: Ghidul utilizatorului
nav_order: 13
last_updated: 2026-12-18
description: Update your node's firmware over Bluetooth, Wi-Fi, or USB — OTA process, version channels, pre-flight checks, and recovery.
aliases:
  - firmware
  - update
  - ota
  - flash
---

# Actualizări de firmware

Mențineți nodul dvs. din rețeaua mesh la zi cu cel mai recent firmware, pentru funcții noi, corecturi de erori și îmbunătățiri de securitate.

## Verificarea actualizărilor

1. Deschideți **Setări** pentru nodul conectat și, sub **Avansate**, atingeți **Actualizare firmware**. Opțiunea apare doar pentru nodurile care pot fi actualizate OTA.
2. Ecranul se deschide cu un card pentru dispozitivul dvs.: imaginea și numele său, firmware-ul pe care rulează și cum se compară versiunea aleasă: **La zi**, **Versiunea X este disponibilă** sau **Versiunea X este mai veche decât acest firmware**, când instalarea ar readuce dispozitivul la o versiune mai veche. **Avansate** de pe card arată ținta PlatformIO și arhitectura, pentru suport.
3. Sub card, alegeți un canal de versiuni. Notele versiunii alese se află sub butonul **Actualizați**. O versiune mai nouă apare imediat sus și este aleasă implicit, și la MT_SW_FIRMWARE, iar plăcile noi dintr-o lansare apar în listă fără actualizarea aplicației.

![Cardul dispozitivului cu o actualizare disponibilă](../../assets/screenshots/firmware_radio_card.png)

Aplicația vă anunță și când nodul conectat este în urma ultimei versiuni stabile. Fila **Conectare** afișează un card **Actualizare firmware disponibilă**, cu versiunea instalată și versiunea stabilă, iar o notificare spune același lucru o dată pentru fiecare nod și versiune. Butonul său scrie **Actualizați** când aplicația poate actualiza nodul prin conexiunea curentă și deschide ecranul Actualizare firmware cu versiunea stabilă selectată. Scrie **Deschideți programatorul MT_SW_APP** când aplicația nu poate.

## Metode de actualizare

Ecranul Actualizare firmware alege metoda după modul în care este conectat nodul. Butonul său **Actualizați** are pictograma metodei: Bluetooth, Wi-Fi sau USB.

| Conexiune | nRF52 | ESP32 | RP2040 |
|---|---|---|---|
| Bluetooth | BLE OTA | BLE OTA | — |
| Rețea | — | Wi-Fi OTA | — |
| USB | Transfer de fișiere USB | — | Transfer de fișiere USB |

Acolo unde tabelul nu are o metodă, ecranul spune că actualizările de firmware nu sunt acceptate prin această conexiune. Conectați-vă altfel sau folosiți [Programatorul web](https://flasher.meshtastic.org).

### OTA (Over-The-Air) prin Bluetooth

Cea mai frecventă metodă de actualizare pentru utilizatorii Android:

> ⚠️ **Avertisment:** Întreruperea unei actualizări de firmware poate face nodul imposibil de pornit. Țineți telefonul sau computerul aproape și ambele dispozitive alimentate până se termină actualizarea.

1. Asigurați-vă că nodul este conectat prin Bluetooth.
2. Mergeți la ecranul Actualizare firmware.
3. Alegeți **Stabil**, **Alpha**, **Nightly** sau **Fișier local**, apoi selectați versiunea de firmware dorită.
4. Verificați lista **Înainte de actualizare, asigurați-vă că:** de deasupra butonului: dispozitivul este încărcat sau conectat la priză, telefonul sau computerul rămâne aproape de el, iar aplicația rămâne deschisă până se termină. Prin Wi-Fi, al doilea rând spune „telefonul sau computerul și dispozitivul rămân în aceeași rețea”, iar prin USB „cablul rămâne conectat”.
5. Atingeți **Actualizați**. Actualizarea pornește imediat. Dacă **Ștergeți dispozitivul în timpul actualizării** este activat, întrebarea **Ștergeți și actualizați?** apare mai întâi. Pentru **Fișier local**, butonul scrie **Selectați fișierul local** și deschide selectorul de fișiere.
6. Așteptați să se termine actualizarea. Ecranul arată pasul în care se află: **Pregătirea dispozitivului**, apoi **Trimiterea firmware-ului**, apoi **Repornirea dispozitivului**. Cât timp aplicația vorbește cu dispozitivul, **Detalii** arată ce face în acel moment.

![Lista de verificare de deasupra butonului Actualizați](../../assets/screenshots/firmware_checklist.png)

![Trimiterea firmware-ului, cu progresul transferului](../../assets/screenshots/firmware_sending.png)

Cât timp actualizarea se descarcă, se procesează, se trimite sau se verifică, ecranul rămâne aprins. În timpul actualizării, inclusiv al verificării bootloader-ului, butonul înapoi al sistemului sau gestul și săgeata din bara de sus cer **Opriți actualizarea?** cu butoanele **Oprire** și **Continuați**. Un nod aflat în mijlocul actualizării rămâne în modul de actualizare până o terminați sau o recuperați. Puteți atinge și **Porniți Chirpy Hop** pentru a juca un joc scurt de alergare: atingeți pentru a sări, trageți în jos pentru a vă ghemui. Progresul actualizării rămâne vizibil deasupra jocului, iar butonul înapoi vă readuce la ecranul de actualizare. Când actualizarea se termină sau eșuează, jocul se oprește și oferă **Înapoi la actualizare**. Cel mai bun scor se păstrează pe acest dispozitiv.

![Firmware-ul verifică dacă există actualizări](../../assets/screenshots/firmware_checking.png)

Unele plăci sunt livrate cu un bootloader care nu poate primi o actualizare prin Bluetooth. Pentru acestea, ecranul arată un card de avertizare înainte de pornire, cu o indicație pentru placă, unde există una. **Nu mai afișa pentru acest dispozitiv** o ascunde pentru acel nod. Când bootloader-ul nRF standard limitează viteza transferului, ecranul spune acest lucru în timpul transferului și din nou pe ecranul de succes, cu un link către Bootloader-ul Meshtastic nRF52, care face actualizările Bluetooth mult mai rapide.

#### Ștergeți dispozitivul în timpul actualizării

Acolo unde aplicația o oferă, deasupra butonului de actualizare apare comutatorul **Ștergeți dispozitivul în timpul actualizării**. Este o opțiune activată la fiecare actualizare în parte și nu se reține niciodată.

| Metodă | Ce face ștergerea |
|---|---|
| BLE / Wi-Fi OTA | Resetează dispozitivul la setările din fabrică după ce actualizarea este verificată. Toate setările și asocierile Bluetooth sunt eliminate. |
| USB | Șterge complet memoria flash a dispozitivului, apoi instalează firmware-ul ales de la zero. |

Nu se oferă pentru un fișier de firmware local sau în timpul unei actualizări de recuperare; ștergerea prin USB rulează secvența de întreținere de mai jos (Android și computer). Prin USB se oferă doar pentru nodurile nRF52 și RP2040, iar când aplicația nu poate șterge un nod în siguranță, comutatorul apare dezactivat, cu motivul. După aceea, dispozitivul trebuie configurat din nou și asociat din nou.

### Hardware necunoscut: alegerea tipului

Când aplicația nu poate spune ce hardware este (o placă făcută acasă / PRIVATE_HW, sau un port ori un dispozitiv ales fără conexiune), ecranul de actualizare afișează butoanele **ESP32**, **nRF52** și **RP2040**. Alegerea decide ce program de instalare se folosește; apoi alegeți propriul fișier. Un tip care nu poate fi scris prin conexiunea curentă apare estompat. Toate versiunile (prin cablu acolo unde sistemul o permite). Fără conexiune, butoanele apar doar după ce alegeți **Nu este pe listă (DIY sau altul)** la sfârșitul listei de modele. Întrebarea și această intrare apar doar cu fișierul local, deoarece pentru o astfel de placă nu există nimic de descărcat.

### ESP32 prin Bluetooth fără conexiune la aplicație

Un ESP32 funcțional care nu este conectat la aplicație poate fi ales din lista de dispozitive Bluetooth (fila „Alt dispozitiv”), i se poate indica modelul și poate fi scris cu un fișier. Aplicația trimite apoi dispozitivului comanda pentru modul OTA direct și scrie fișierul prin Bluetooth.

Funcționează doar dacă dispozitivul are deja o partiție OTA (aceasta depinde de modul în care a fost instalat; aplicația nu o poate schimba). Fără ea, dispozitivul refuză și nu se schimbă nimic. Nu funcționează nici pe un dispozitiv cu modul gestionat activat. Dacă nu există partiție OTA, conectați dispozitivul cu un cablu și faceți o instalare completă în aplicație (fișier din fabrică / complet, inclusiv propriul fișier complet din distribuția noastră). O instalare completă șterge setările, canalele și cheile, deci salvați mai întâi o copie de rezervă a datelor. După ea, partiția OTA există.

### OTA prin Wi-Fi (ESP32 conectat la rețea)

Când un nod ESP32 este conectat prin rețea, nu prin Bluetooth, aplicația oferă **Wi-Fi OTA**, care trimite aceeași actualizare prin TCP:

1. Conectați-vă la nod prin rețea (consultați [Conexiuni](connections)).
2. Deschideți ecranul Actualizare firmware și alegeți o versiune.
3. Atingeți **Actualizați**. Mențineți nodul și telefonul sau computerul în aceeași rețea pe toată durata transferului.

Wi-Fi OTA instalează imaginea aplicației ESP32, un fișier `.bin`, nu fișierul `.uf2` folosit la actualizarea prin USB. Aplicația alege singură fișierul potrivit din versiune.

#### Prima dată pe un ESP32 cu firmware MT_SW: fișierul complet (`-full.bin`)

Actualizarea prin aer (OTA) din această aplicație funcționează pe un ESP32 doar după ce ați scris o dată un fișier complet special (`-full.bin`).

- Scrieți fișierul de pe o pagină web: programatorul web original sau altul. Scrierea lui din această aplicație nu va funcționa.
- **Avertisment:** fișierul șterge toate setările dispozitivului. Mai întâi faceți o copie de rezervă a setărilor, apoi scrieți fișierul, apoi restaurați setările.
- După aceea, fiecare următoare actualizare prin Wi-Fi funcționează din această aplicație.
- Dacă ați scris deja firmware-ul original cu programatorul web și ați folosit opțiunea de ștergere, aveți deja acest pas și puteți actualiza imediat.
- Dacă aveți nevoie de un `-full.bin` pentru dispozitivul dvs., cereți echipei MT_SW și spuneți-le ce hardware aveți.

Aceleași informații apar pe ecranul Actualizare firmware când alegeți **Fișier local** pentru un ESP32.

### ESP32 prin USB (Android și computer)

**Alegere și unelte:** „Actualizare software” sau „Instalare completă”; setările avansate sunt în spatele roții dințate.

**Unelte ESP32 (Android și computer).** Copie automată de rezervă a setărilor înainte de scriere (se poate dezactiva), verificarea că fișierul încape în partiție, copie completă a memoriei într-un fișier, informații despre cip și un monitor serial. Nu s-a testat pe un dispozitiv. Copiile de rezervă conțin cheile dispozitivului; nu le distribuiți.

**Opțiuni suplimentare ESP32 prin USB.** În spatele roții dințate ESP32: încărcare comprimată (activată implicit), viteză de până la 921600, adrese gata făcute pentru fișiere suplimentare și ștergerea memoriei cu confirmare. Dimensiunea memoriei flash se citește din cip. Nu s-a testat pe un dispozitiv.

**Instalare curată dintr-o versiune prin USB.** Când instalarea completă este activată, aplicația descarcă singură fișierul .factory.bin al dispozitivului. Nu s-a testat pe un dispozitiv.

Conectați dispozitivul cu un cablu și conectați-vă la el prin USB. Un fișier simplu de aplicație scrie doar aplicația. Fișierele din fabrică și cele complete necesită „Instalare completă”. Modul avansat permite o adresă, mai multe fișiere, ștergerea memoriei flash (doar la instalarea completă) și scriere mai rapidă. iPhone/iPad nu permit asta.

### Actualizare USB în aplicație

Când nodul dvs. nRF52 sau RP2040 este conectat prin **USB/serial** (nu prin Bluetooth), ecranul Actualizare firmware oferă **Transfer de fișiere USB**. Aplicația repornește dispozitivul în modul de actualizare, apoi afișează **Actualizare prin USB** ca pași numerotați: primul, trecerea dispozitivului în modul de actualizare, este deja făcut, iar **Alegeți unitatea** cere unitatea dispozitivului, după care aplicația scrie pe ea fișierul `.uf2`. Pe computer, pasul se numește **Salvați firmware-ul** și salvează fișierul printr-un selector de fișiere. Această opțiune apare doar pe o conexiune USB/serial. Nu este disponibilă prin Bluetooth, iar nodurile ESP32 nu au o cale de actualizare prin USB în aplicație.

![Actualizare prin USB ca pași numerotați, cum o arată computerul](../../assets/screenshots/firmware_usb_steps.png)

Aplicația web face aceeași actualizare prin Web Serial: repornește nodul în modul DFU și salvează `.uf2` prin fereastra de salvare a browserului; alegeți acolo unitatea DFU a nodului. Dacă browserul nu are fereastră de salvare, fișierul ajunge ca descărcare, iar actualizarea se termină abia când îl copiați pe unitatea respectivă. Este singura actualizare pe care o oferă aplicația web; actualizările Bluetooth și nodurile ESP32 au nevoie de aplicația pentru Android sau computer, sau de [Programatorul web](https://flasher.meshtastic.org). Lista versiunilor se descarcă doar de pe site-urile permise de serverul de firmware, deci o copie proprie a aplicației web se actualizează dintr-un fișier local.

Un bootloader nRF al producătorului, livrat ca fișier `.zip` (de exemplu RAK WisBlock RAK4631), nu poate fi copiat pe unitate. Folosiți actualizarea bootloader-ului din aplicație sau scrieți `.zip` cu un instrument serial DFU, cum este `adafruit-nrfutil`. Un bootloader livrat ca `update-....uf2` **poate** fi instalat copiindu-l pe unitate; așa funcționează și actualizarea bootloader-ului din aplicație. Aplicația afișează o indicație când se aplică varianta doar prin serial.

### Ștergerea din fabrică și actualizarea bootloader-ului

Pe o conexiune **USB/serial**, dispozitivele nRF52 și RP2040 pot fi șterse ca parte a unei actualizări — aceasta este opțiunea **Ștergeți dispozitivul în timpul actualizării** descrisă mai sus, pe această pagină. Dispozitivele nRF52 oferă în plus **Actualizați bootloader-ul** acolo unde pentru placă există un bootloader actualizat; dispozitivele RP2040 nu folosesc un bootloader Adafruit, deci nu îl văd niciodată. Actualizarea instalează versiunea [Bootloader-ul Meshtastic nRF52](https://github.com/meshtastic/nRF52_Bootloader) numită pe card.

Ambele funcționează pe Android și pe computer (pe computer alegeți folderul unității dispozitivului). iPhone/iPad nu le au — folosiți [Programatorul web](https://flasher.meshtastic.org) pe un computer.

Înainte de oricare dintre ele, selectați o versiune de firmware: aplicația ascunde ambele opțiuni până când este aleasă o versiune, pentru că firmware-ul se reinstalează după ce dispozitivul este șters sau după ce se scrie noul bootloader.

Atât o ștergere prin USB, cât și o actualizare a bootloader-ului scriu pe rând două fișiere, deci vi se cere să alegeți unitatea de actualizare a dispozitivului de două ori: prima dată pentru imaginea de ștergere sau de bootloader, apoi din nou pentru firmware. Fiecare trecere arată pașii săi numerotați. Ștergerea începe imediat ce atingeți **Alegeți unitatea** și selectați unitatea; o actualizare a bootloader-ului arată mai întâi versiunile instalată și cea mai recentă, iar nimic nu se scrie până nu atingeți **Instalați bootloader-ul**. **Omiteți** reinstalează firmware-ul fără el.

Aplicația citește `INFO_UF2.TXT` de pe unitatea selectată ca să confirme că este într-adevăr unitatea de actualizare a dispozitivului și ca să identifice placa înainte de a scrie ceva.

Pentru o actualizare a bootloader-ului, aplicația citește și versiunea instalată a bootloader-ului din `INFO_UF2.TXT` și o afișează lângă cea mai recentă versiune, înainte de a scrie ceva. Când firmware-ul care rulează nu raportează bootloader-ul, versiunea instalată apare abia după ce dispozitivul a repornit în modul de actualizare. Dacă cele două se potrivesc, bootloader-ul rămâne neschimbat: atingeți **Înainte** pentru a reinstala firmware-ul. În caz contrar, alegeți **Instalați bootloader-ul** pentru a-l scrie sau **Omiteți** pentru a reinstala firmware-ul fără a-l schimba.

![Bootloader-ul instalat și cel mai recent, înainte de a scrie ceva](../../assets/screenshots/firmware_bootloader_review.png)

Pe nRF52, aplicația trebuie să știe deja ce stivă Bluetooth folosește dispozitivul înainte de a porni, pentru că nu poate citi bootloader-ul până când dispozitivul nu a repornit. Dacă nu poate confirma stiva, refuză ștergerea și vă trimite la [Programatorul web](https://flasher.meshtastic.org). În Programatorul web, alegerea greșită a stivei Bluetooth poate lăsa nodul recuperabil doar cu un programator hardware.

Odată ce unitatea poate fi citită, ștergerea unui dispozitiv nRF52 depinde de bootloader-ul său:

- **Bootloader-ele mai noi se șterg singure.** Un bootloader care anunță în `INFO_UF2.TXT` suportul pentru ștergere din fabrică (OTAFIX 2.4 și mai nou) primește un singur fișier de ștergere, independent de placă. Bootloader-ul șterge singur setările, canalele, cheile și lista de noduri stocată, lasă firmware-ul instalat la locul lui și revine ca unitate de actualizare după una-două secunde, pentru fișierul de firmware. Pe această cale nu există nicio alegere de stivă Bluetooth care să poată fi greșită.
- **Bootloader-ele mai vechi cer o ștergere specifică stivei Bluetooth.** La acestea, aplicația scrie un program mic de ștergere potrivit stivei Bluetooth a dispozitivului, apoi îl pornește prin portul serial. Dacă unitatea raportează o stivă diferită de cea așteptată, aplicația refuză în loc să ghicească.

Aplicația alege calea după ce raportează unitatea; dvs. nu o alegeți.

Ca prin Bluetooth, **Actualizați bootloader-ul** întreabă ce bootloader să instaleze (vezi mai jos) și ce să puneți la loc: **propriul fișier .uf2** sau versiunea oficială, care se scrie doar dacă o alegeți, după o avertizare.

### Versiunea bootloader-ului și actualizarea prin Bluetooth

Un nod nRF52 cu firmware care raportează versiunea bootloader-ului o afișează cât timp rulează. Cardul dispozitivului de pe ecranul firmware-ului arată apoi un rând **Bootloader** cu cea mai recentă versiune alături, indiferent de conexiune. Toate bootloader-ele mai vechi de 2.6.0 raportează aceeași valoare, deci acestea apar ca **Bootloader: mai vechi de 2.6.0**. Un nod care nu raportează nicio versiune nu afișează niciun rând.

Ecranul oferă **Actualizați bootloader-ul** prin Bluetooth când sunt îndeplinite toate aceste condiții:

- nodul este conectat prin Bluetooth

După ce atingeți butonul, alegeți **ce bootloader** să instalați:

- **Ultima versiune** (implicit). Dacă dispozitivul o are deja, nu se scrie nimic.
- **Altă versiune**, inclusiv cele mai vechi, din lista de versiuni citită de pe internet; descărcarea este verificată prin suma sa de control.
- **Fișierul propriului bootloader**: `.zip` prin Bluetooth, `.uf2` prin USB.

Ultimul pachet de bootloader descărcat rămâne în aplicație: același poate fi instalat din nou fără internet, iar lista versiunilor din ultima descărcare rămâne disponibilă. Firmware-ul original se descarcă în continuare de pe internet.

Pe ecranul de actualizare, **Bootloadere salvate** păstrează pachete pentru până la 5 modele (câte o versiune pentru fiecare model), pentru locuri fără internet. Un pachet salvat se folosește automat. Când apare o versiune mai nouă, **Actualizați** o descarcă pentru modelele salvate, **Înlocuiți** schimbă un model cu altul, iar **Ștergeți** eliberează un loc. Aduceți propriul fișier de firmware.

La salvare alegeți **modelul și versiunea**. Când apare una mai nouă, ecranul de actualizare întreabă dacă o descarcă pentru toate modelele salvate, pentru unul singur sau deloc acum. **Bootloader manual** (o placă nRF52 făcută acasă sau fără model cunoscut) vă lasă să alegeți un model și o versiune, să o descărcați o dată sau să o salvați și să o instalați cu propriul fișier de firmware. Numele modelului nu se verifică atunci: o alegere greșită poate strica dispozitivul.

**nRF prin cablu** (Android și computer): pentru un dispozitiv nRF52, conectat sau ales din listă, ecranul de actualizare oferă **Actualizați bootloader-ul** și **Ștergeți** (doar ștergere sau ștergere și instalare a firmware-ului). Aplicația repornește singură dispozitivul în modul de actualizare (conectat sau ales din lista porturilor); dacă nu apare nicio unitate, apăsați RESET de două ori. Apoi alegeți unitatea. Prin Bluetooth, un bootloader se poate instala și pe un dispozitiv ales fără conexiune (**Actualizați bootloader-ul**).

**Ștergerea nRF52 prin Bluetooth (toate versiunile).** Butonul **Ștergeți** funcționează și prin Bluetooth, și pe iPhone/iPad, și fără internet: aplicația trimite propriul său program mic, care șterge setările, canalele, cheile, lista de noduri și asocierile de pe un nRF52840, apoi instalează firmware-ul sau lasă dispozitivul în modul de actualizare. Bootloader-ul nu se atinge; memoria externă nu se șterge. Înainte de orice ștergere (și prin cablu) aplicația întreabă a doua oară, iar dvs. trebuie să bifați o căsuță. Nu s-a testat pe un dispozitiv.

Actualizare: un dispozitiv care repornește în timpul scrierii pe unitate nu mai este raportat ca eșec; o indicație vă cere să scoateți USB-ul în timpul actualizării bootloader-ului. Calitatea aerului: indicii VOC și NOx.

Până la 5 versiuni oficiale de firmware pot fi salvate pentru teren sub roata dințată din ecranul de actualizare; prin cablu, aplicația oferă să instaleze firmware-ul după bootloader.

Fișierele de ștergere se salvează împreună cu bootloader-ele sub roata dințată.

Ecranul are un singur buton **Actualizați bootloader-ul**; alegerea manuală a modelului și a versiunii se deschide din fereastra lui (imediat prin Bluetooth). **Ștergeți** apare estompat când nu poate fi folosit.

Prin Bluetooth, butonul **Actualizați bootloader-ul** repornește singur dispozitivul în modul de actualizare (toate versiunile).

Bootloader-ele salvate se deschid din **roata dințată** din bara de sus a ecranului de actualizare, cu orice dispozitiv (și ESP32) sau fără niciunul.

**Avertisment:** un bootloader greșit, deteriorat sau mai vechi poate strica definitiv dispozitivul. O altă versiune sau un fișier propriu cere „Înțeleg riscul”. Aplicația nu poate verifica dacă fișierul dvs. se potrivește cu placa.

Aplicația întreabă și ce să instaleze după bootloader: **propriul fișier .zip OTA** sau versiunea originală. Originalul se instalează doar când îl alegeți, după o avertizare că alt firmware (de exemplu MT_SW_FIRMWARE) ar pierde unele funcții. Când dispozitivul rulează un firmware mai nou decât cele oficiale, se oferă doar propriul fișier.

Scoateți cablul USB înainte de a porni. Cu un cablu conectat, noul bootloader apare ca unitate de actualizare, nu prin Bluetooth, iar aplicația nu poate trimite firmware-ul.

Aplicația trimite noul bootloader prin Bluetooth, apoi instalează fișierul dvs. sau versiunea originală, pentru că scrierea bootloader-ului îl șterge. Întreaga actualizare durează cam 10 minute. După aceea, rândul **Bootloader** arată cea mai recentă versiune.

Înainte de scriere, aplicația verifică descărcarea și citește numele plăcii din bootloader. Dacă pachetul nu trece verificarea, nu se scrie nimic. Prin Bluetooth, actualizarea funcționează doar pe un bootloader care folosește Legacy DFU. La orice alt bootloader, actualizarea se oprește fără să scrie nimic, iar aplicația încearcă să readucă nodul la firmware-ul său. Dacă rămâne în modul de actualizare, consultați [Actualizare blocată](#actualizare-blocată). Dacă bootloader-ul numește altă placă sau niciuna, nu se scrie nimic, iar nodul repornește în firmware-ul său.

Un nod care nu revine prin Bluetooth după ce bootloader-ul a fost scris poate fi terminat în oricare dintre moduri: instalați firmware-ul de pe unitatea sa de actualizare prin USB sau scoateți-l din priză, resetați-l și folosiți **Reluați actualizarea firmware-ului** din fila **Conectare**.

### Ce face bootloader-ul nRF52

Versiunea 2.6.0 și mai nouă a Bootloader-ului Meshtastic nRF52 face următoarele cât timp unitatea de actualizare este activă.

- **Copie de rezervă.** `CURRENT.UF2` de pe unitate este o copie a firmware-ului instalat. Copiați-l în altă parte pentru rezervă sau înapoi pe unitate pentru a reinstala.
- **Ecran.** Pe un nod cu ecran, titlul scrie BOOTLOADER, ERASE, WRONG FILE sau NO FIRMWARE, iar o bară de progres arată copierea.
- **Raport de defecțiune.** După o defecțiune, bootloader-ul o înregistrează o singură dată, iar aplicația afișează **Bootloader-ul a raportat o defecțiune:** cu valorile `id`, `pc` și `info` prima dată când citește unitatea în timpul unei actualizări prin USB.
- **Fișier greșit.** Un fișier de firmware pe care placa nu îl poate primi este refuzat ca WRONG FILE.
- **Copiere întreruptă.** Dacă cablul este scos în timpul copierii, nodul nu are firmware. Conectați-l din nou și copiați din nou firmware-ul o dată.
- **Inactivitate.** După 6 minute fără activitate de actualizare, un nod cu firmware îl pornește. Un nod fără firmware continuă să aștepte.
- **Plăci cu un singur buton.** T1000-E și MeshTracker X1 nu au buton de resetare. Țineți butonul apăsat aproximativ 3 secunde în timp ce nodul se pornește, ca să intre în modul de actualizare. Ejectați unitatea din computer ca să ieșiți fără să copiați un fișier. Actualizarea USB din aplicație nu are nevoie de niciun buton.

### Alte opțiuni de scriere

Pentru recuperare sau când nu sunt disponibile nici OTA, nici actualizarea USB din aplicație:
- Folosiți [Programatorul web Meshtastic](https://flasher.meshtastic.org)
- Sau [instrumentul CLI Meshtastic](https://meshtastic.org/docs/getting-started/flashing-firmware) de pe computer

## Canale de versiuni

| Canal | Descriere |
|---------|-------------|
| Stabil | Recomandat pentru majoritatea utilizatorilor; versiuni testate |
| Alpha | Versiuni de previzualizare; pot conține erori |
| Fișier local | Scrie un fișier de firmware ales de dvs., în loc de o versiune descărcată. Butonul scrie **Selectați fișierul local**, iar aplicația cere să confirmați numele fișierului înainte de scriere |

## Lista de verificare înainte de actualizare

Înainte de actualizare:
- [ ] Bateria peste 50%, recomandat. Aplicația refuză să pornească o actualizare doar când nodul raportează 10% sau mai puțin
- [ ] O conexiune stabilă prin metoda cu care actualizați: Bluetooth, Wi-Fi sau USB
- [ ] Notați setările curente (se pot reseta la schimbările de versiune majoră)
- [ ] Verificați notele versiunii pentru modificări incompatibile
- [ ] Actualizați aplicația MT_SW, înainte sau odată cu firmware-ul, pentru compatibilitate

## După actualizare

După ce firmware-ul este scris, aplicația verifică actualizarea și așteaptă ca dispozitivul să revină online:

![Repornirea dispozitivului în timp ce aplicația așteaptă reconectarea](../../assets/screenshots/firmware_verifying.png)

Când actualizarea reușește:
- Nodul repornește automat
- Conexiunea Bluetooth se restabilește
- Verificați că setările au rămas intacte
- Confirmați noua versiune pe cardul dispozitivului din partea de sus a ecranului Actualizare firmware — este afișată și pe pagina de detalii a nodului și pe ecranul Conexiuni

![Actualizare de firmware reușită](../../assets/screenshots/firmware_success.png)

## Depanare

### Actualizare blocată

Dacă actualizarea pare înghețată:
- Așteptați un minut. După scrierea imaginii, aplicația așteaptă până la **60 de secunde** ca nodul să revină și să raporteze noua versiune, deci o pauză la pasul de verificare este normală.
- Dacă este blocată și după aceea, opriți și porniți nodul.
- Reîncercați actualizarea.

Mesajul **Verificarea a expirat. Dispozitivul nu s-a reconectat la timp.** înseamnă că imaginea a fost scrisă, dar nodul nu a revenit în intervalul respectiv. **Încercați din nou** așteaptă din nou nodul, fără să scrie nimic, iar **Gata** închide ecranul. Dacă nodul tot nu revine, opriți-l și porniți-l, apoi redeschideți ecranul Actualizare firmware și verificați versiunea de pe cardul dispozitivului înainte de a relua actualizarea.

### Actualizarea nu s-a terminat

Când o actualizare se oprește, ecranul scrie **Actualizarea nu s-a terminat**, cu ce trebuie făcut în continuare. Când singura explicație este o eroare tehnică, spune că actualizarea s-a oprit înainte de final, iar **Detalii** arată eroarea. **Încercați din nou** verifică din nou nodul; când o actualizare prin Bluetooth l-a lăsat să aștepte în modul de actualizare, ecranul oferă în schimb actualizarea de recuperare.

![Eroare la actualizarea de firmware](../../assets/screenshots/firmware_error.png)

### Dispozitivul dvs. nu a intrat în modul de actualizare

Un dispozitiv nRF52 cu un bootloader mai vechi de 2.6.0 se repornește adesea direct în firmware-ul său când o actualizare prin Bluetooth îi cere să aștepte în modul de actualizare. Ecranul spune acest lucru când sunt îndeplinite toate aceste condiții: dispozitivul a primit cererea de repornire a actualizării prin Bluetooth, nicio căutare nu l-a găsit apoi în modul de actualizare, bootloader-ul său este mai vechi de 2.6.0 sau nu este raportat, iar aplicația are un bootloader mai nou pentru acea placă. Actualizați bootloader-ul prin USB, apoi încercați din nou actualizarea prin Bluetooth: pe Android, conectați dispozitivul la aplicație cu un cablu și atingeți **Actualizați bootloader-ul** din **Actualizări de firmware**; de pe computer, urmați [Actualizarea bootloader-ului nRF52](https://meshtastic.org/docs/getting-started/flashing-firmware/nrf52/update-nrf52-bootloader/), ghidul pe care îl deschide **Aflați mai multe**. Dacă bootloader-ul este deja la zi, uitați dispozitivul în setările Bluetooth ale telefonului, asociați-l din nou și reîncercați: o asociere veche poate împiedica și ea intrarea în modul de actualizare.

### Dispozitivul nu pornește după actualizare

O actualizare prin Bluetooth care se oprește la jumătate poate lăsa nodul să aștepte în modul bootloader. Cât timp aplicația este deconectată, fila **Conectare** afișează atunci un card **Terminați actualizarea** cu numele nodului. Atingeți **Reluați actualizarea firmware-ului** și păstrați nodul aproape, ca aplicația să-l poată scrie din nou, sau închideți cardul dacă actualizarea nu poate fi terminată de pe telefon.

Dacă aplicația v-a spus că actualizarea prin Bluetooth nu a putut fi terminată, urmați instrucțiunea pe care v-a dat-o: conectați nodul prin USB și salvați firmware-ul pe unitatea sa de actualizare. Un instrument serial DFU, cum este `adafruit-nrfutil`, funcționează și de pe computer. Un bootloader nRF standard nu poate termina în mod sigur o actualizare prin aer întreruptă.

Pe Bootloader-ul Meshtastic nRF52 2.6.0 și mai nou, o actualizare Bluetooth întreruptă poate porni de la capăt, iar locul unde așteaptă nodul depinde de alimentare:

- Pe baterie, așteaptă actualizarea prin Bluetooth, deci **Reluați actualizarea firmware-ului** poate ajunge la el.
- Conectat la un computer, afișează NO FIRMWARE și apare ca unitatea sa de actualizare, nu prin Bluetooth. Copiați fișierul `.uf2` al firmware-ului plăcii pe unitate sau folosiți [Programatorul web](https://flasher.meshtastic.org). Scoateți-l din priză pentru a relua prin Bluetooth. Actualizarea USB din aplicație nu poate porni aici.

În caz contrar, dacă nodul nu pornește:
1. Încercați conectarea prin USB la un computer
2. Folosiți programatorul web în modul de recuperare/DFU
3. Scrieți o versiune de firmware despre care știți că funcționează
4. Verificați Discord-ul proiectului original pentru pașii de recuperare specifici dispozitivului

### Avertismente de compatibilitate

La conectare, aplicația compară firmware-ul nodului cu două praguri și reacționează diferit la fiecare:

| Versiunea firmware | Ce vedeți | Ce se întâmplă |
|---|---|---|
| Sub **2.3.15** | **Este necesară actualizarea firmware-ului.** | Aplicația se deconectează de la nod. Nu funcționează cu un firmware atât de vechi. |
| De la **2.3.15** până la, dar fără, **2.5.14** | **Este necesară actualizarea firmware-ului** | Nodul rămâne conectat, dar fereastra blochează restul aplicației până când firmware-ul este actualizat. Indică versiunile instalată, minimă și cea stabilă cea mai recentă. **Actualizați firmware-ul** deschide ecranul Actualizare firmware; **Deconectați** oprește nodul. |
| **2.5.14** sau mai nou | Nimic | — |

O versiune pe care aplicația nu o poate citi este ignorată, nu tratată ca fiind prea veche, deci o citire trecătoare nu deconectează un nod care funcționează.

## Subiecte înrudite

- [Conexiuni](connections) — reconectarea după o actualizare de firmware
- [Ghidul de scriere a firmware-ului](https://meshtastic.org/docs/getting-started/flashing-firmware) — parcursul complet al scrierii firmware-ului pe meshtastic.org
- [Dispozitive acceptate](https://meshtastic.org/docs/hardware/devices) — verificați compatibilitatea firmware-ului pe dispozitiv
- [Întrebări frecvente](https://meshtastic.org/docs/faq/) — întrebări comune pe meshtastic.org
