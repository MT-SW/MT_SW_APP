---
title: Mesaje și canale
parent: Ghidul utilizatorului
nav_order: 3
last_updated: 2026-12-30
description: Send and receive messages, manage channels, configure encryption, search conversations, and use quick chat, reactions, and message actions.
aliases:
  - channels
  - direct-messages
  - messaging
  - conversations
---

# Mesaje și canale

MT_SW acceptă două moduri de comunicare: **difuzări pe canal** și **mesaje directe**.

## Canale

Canalele sunt grupuri comune de comunicare. Toate nodurile configurate cu aceeași cheie de canal pot citi și trimite mesaje pe acel canal.

### Canalul implicit

Fiecare nod mesh vine cu canalul implicit **LongFast**. Este criptat cu o cheie implicită cunoscută, deci oricine din același preset îl poate citi.

### Securitatea canalului

Fiecare canal are o pictogramă de lacăt care arată cât de bine este protejat. Atingeți pictograma ca să vedeți aceeași explicație în aplicație.

| Pictogramă | Ce înseamnă |
|------|---------------|
| Lacăt închis verde | Canalul este criptat în mod sigur, cu o cheie AES de 128 sau 256 de biți. |
| Lacăt deschis galben | Canalul nu este criptat în mod sigur — nu folosește nicio cheie sau o cheie cunoscută de un bajt — și nu transportă locația precisă. |
| Lacăt deschis roșu | Nu este criptat în mod sigur, iar canalul transportă date de locație precisă. |
| Lacăt deschis roșu cu insignă de avertizare | Nu este criptat în mod sigur, transportă date de locație precisă și trimite aceste date pe internet prin MQTT. |

Lungimea cheii nu schimbă singură pictograma: o cheie de 128 de biți și una de 256 de biți afișează amândouă lacătul verde.

> 🔒 **Securitate:** Configurați întotdeauna o cheie PSK unică pentru comunicațiile private. Canalul implicit este deschis în mod intenționat, ca utilizatorii noi să poată descoperi mesh-ul — dar pentru orice informație sensibilă creați un canal separat, criptat.

### Adăugarea unui canal

1. Conectați-vă la nodul dvs. Rândul **Canale** rămâne cenușiu până când aplicația are o conexiune — vezi [Conexiuni](connections).
2. Deschideți **Setări**, apoi atingeți **Canale** din secțiunea **Configurare**.
3. Atingeți butonul **+** ca să adăugați un canal. Editorul se deschide pe noua intrare.
4. Setați numele canalului și **PSK**, apoi alegeți dacă canalul folosește legătura MQTT în sus și în jos. Când dați un nume canalului nou, aplicația generează pentru dvs. o cheie nouă de 256 de biți; pictograma de reîmprospătare de lângă **PSK** generează alta.
5. Atingeți **Salvează** ca să închideți editorul. Modificarea există încă doar pe telefonul dvs.
6. Atingeți **Trimite** din partea de jos a listei de canale ca să scrieți modificările pe nod. **Anulează**, sau părăsirea ecranului fără să atingeți **Trimite**, le aruncă.
7. Opțional: partajați canalele cu persoanele care au nevoie de acces — vezi [Partajarea și importul canalelor](#partajarea-și-importul-canalelor).

Atingerea unui canal existent deschide același editor, unde puteți schimba numele, PSK, legătura MQTT în sus și în jos și precizia poziției. Pe un canal care nu este criptat în mod sigur, **Locație precisă** este dezactivată, iar glisorul de precizie se oprește la 15 biți. La firmware 2.7.13 sau mai nou, editorul are și **Oprește pe dispozitiv**, pentru nodul dvs. și prin administrarea de la distanță. Opțiunea oprește pe dispozitiv alertele sonore, LED-ul și alertele de ecran ale canalului și, în toate aplicațiile conectate la el, notificările sale — cu excepția unei alerte critice sau a unui mesaj care vă menționează. Un mesaj cu caracterul clopoțel tot declanșează alertele cu clopoțel ale dispozitivului, dacă sunt pornite. Pe fila **Mesaje**, un astfel de canal arată pictograma de oprire, iar dialogul său **Oprește notificările** spune că este oprit pe dispozitiv. Un cod de canal partajat nu transportă niciodată oprirea, iar importul păstrează opririle pe care aplicația le-a citit ultima dată de pe nodul dvs. Fiecare modificare de pe acest ecran — adăugarea, editarea, ștergerea sau mutarea unui canal într-o altă ordine — așteaptă **Trimite** în același fel.

### Partajarea și importul canalelor

Pe ecranul **Canale**, atingeți **Partajează canalele** ca să afișați un cod QR și un link pentru canalele nodului dvs. Pe Android, trimiterea linkului atașează și codul QR ca imagine. Pe desktop, **Salvează codul QR** îl salvează ca PNG, la fel ca într-un browser care nu poate trimite text. Alegeți ce face codul pe nodul celeilalte persoane, înainte să-l dați mai departe:

- **Înlocuiește** suprascrie fiecare canal de pe nodul ei cu ale dvs. și aplică setările LoRa ale dvs.
- **Adaugă** păstrează canalele și setările LoRa ale ei și adaugă ale dvs. la final.

Pe un telefon Android cu Bluetooth, **Tipărește eticheta** din acest dialog tipărește codul ca etichetă de canal pe imprimanta de etichete Niimbot D110 sau B1, la fel cum se [tipărește un contact ca insignă](nodes#tipărirea-unei-etichete-cu-numele). Eticheta arată numele primului canal, regiunea și presetul și spune dacă scanarea ei adaugă canale sau le înlocuiește. Un set de canale al cărui cod QR este prea dens ca să fie scanat de pe etichetă nu se tipărește; partajați mai puține canale ca să tipăriți una.

Ca să preluați canalele altcuiva, folosiți butonul de import de pe același ecran: **Scanează codul QR al canalelor partajate**, **Introdu URL-ul canalelor partajate** sau, pe un telefon cu NFC, **Scanează canalele partajate prin NFC**. Dialogul **Importă canale** listează canalele primite. Un cod făcut cu **Înlocuiește** se deschide cu **Înlocuiește** selectat, iar un cod făcut cu **Adaugă** oferă doar **Adaugă**. Comutatorul **Înlocuiește** și **Adaugă** doar alege modul: nimic nu se schimbă pe nodul dvs. până nu atingeți **Înlocuiește canalele** sau **Adaugă canale**. Un canal care trimite mesaje spre sau dinspre MQTT, sau care partajează locația, o spune pe rândul său.

- **Înlocuiește** șterge canalele de pe nodul dvs., apoi listează fiecare setare LoRa care se va schimba. Modificările trimiterii și primirii, de exemplu oprirea transmisiei, vin primele, în grupul lor.
- **Adaugă** păstrează canalele și setările LoRa ale nodului dvs., vă lasă să selectați canalele primite pe care le vreți și arată câte locuri de canal sunt ocupate. Dacă selecția nu încape, o linie spune câte canale noi trebuie debifate. Doar când nodul dvs. este plin puteți debifa un canal deja existent ca să faceți loc, iar o linie roșie spune câte dintre canalele dvs. vor fi șterse. Un canal primit cu același nume ca unul de-al dvs., dar cu altă cheie, este marcat pe rândul său.

Titlul și butoanele **Anulează** și de confirmare rămân vizibile în timp ce lista se derulează. Dacă importul eșuează, de exemplu pentru că nodul s-a deconectat, un mesaj o spune și are un buton **Reîncearcă**. Până când aplicația citește canalele nodului dvs., dialogul o spune și niciunul dintre butoanele de confirmare nu se poate atinge.

Un link de canal partajat în MT_SW dintr-o altă aplicație, singur, deschide același dialog **Importă canale**. Orice alt text partajat se deschide ca mesaj de trimis.

### Canale arhivate

O conversație aparține canalului pe care a avut loc, nu locului pe care l-a ocupat acel canal. Când un canal iese de pe nodul dvs. — scanați alt cod QR de canal, înlocuiți cheia unui canal sau schimbați presetul modemului — conversația lui este **arhivată**, nu ștearsă și nici unită cu ceea ce ocupă acum locul.

O conversație arhivată:

- rămâne în lista **Canale** sub numele pe care îl avea canalul, sub canalele de pe nodul dvs., marcată cu o pictogramă de istoric;
- își păstrează tot istoricul mesajelor, care se poate căuta ca de obicei;
- este doar pentru citire — nu puteți trimite, răspunde sau reacționa, pentru că canalul nu mai este pe nodul dvs. pe care să trimiteți, iar nu este oferită ca destinație de partajare;
- revine automat dacă readăugați exact acel canal, aducându-și mesajele înapoi în locul activ.

Schimbarea presetului modemului arhivează și canalul: presetul face parte din identitatea unui canal implicit, deci **LongFast** și **MediumFast** sunt canale diferite, chiar dacă nici numele, nici cheia nu s-au schimbat. Schimbarea doar a regiunii nu arhivează nimic.

Ca să ștergeți definitiv o conversație arhivată, glisați-o spre stânga în lista conversațiilor sau țineți apăsat pe ea și ștergeți-o din bara de acțiuni.

## Mesaje directe

Mesajele directe (DM) merg către un anumit nod. Când ambele noduri își dețin reciproc cheile publice, nodul dvs. criptează mesajul cu cheia publică a celuilalt nod, deci nimeni altcineva din mesh nu-l poate citi — nici nodurile care au același canal ca dvs. Un nod licențiat (Ham) nu criptează niciodată: mesajele sale directe pleacă necriptate, lizibile de oricine din raza de acțiune, iar doar un nod licențiat le acceptă.

Dacă nodul dvs. nu este licențiat, trebuie să aibă deja cheia publică a celuilalt nod înainte să poată trimite un mesaj direct. Cheile circulă în informațiile nodului, pe care nodurile le difuzează periodic, deci cheia ajunge de obicei singură după ce ați auzit de acel nod. Până atunci, un nod care are propria pereche de chei — implicit — refuză trimiterea, în loc să recurgă la criptarea canalului, iar mesajul arată **Cheia destinatarului nu este disponibilă**.

O conversație cu cheie publică are o pictogramă de criptare în bara de sus. Un lacăt verde închis înseamnă că mesajul direct este protejat prin criptare cu cheie publică; o cheie roșie tăiată înseamnă că cheia publică a nodului s-a schimbat și nu mai corespunde cu cea salvată de nodul dvs. Atingeți pictograma pentru detalii. Această pictogramă descrie criptarea conversației, deci păstrează lacătele la orice versiune de firmware, în loc să arate insignele semnat sau verificat din lista nodurilor. Un răspuns primit criptat cu o cheie de canal, în loc de criptarea cu cheie publică, rămâne în aceeași conversație și are un lacăt deschis galben lângă detaliile semnalului; oricine are acea cheie de canal îl poate citi. Țineți apăsat pe mesaj pentru detalii.

### Trimiterea unui mesaj direct

1. Deschideți fila **Mesaje** și selectați o conversație sau țineți apăsat pe un nod din lista nodurilor și alegeți **Mesaj**.
2. Scrieți mesajul și atingeți **Trimite**.

Pe o tastatură fizică, Enter trimite mesajul, iar Shift+Enter începe un rând nou. Tasta Enter de pe tastatura de pe ecran începe întotdeauna un rând nou.

### Gestionarea listei de conversații

Fila **Mesaje** listează conversațiile dvs. Fiecare rând arată ce aveți nevoie dintr-o privire și puteți acționa direct asupra lui:

- **Ciornele netrimise se păstrează.** Scrieți într-o conversație și plecați fără să trimiteți, iar textul rămâne acolo când vă întoarceți. Rândul îl arată ca `Ciornă: …` în locul ultimului mesaj — o ciornă netrimisă este lucrul pentru care rândul așteaptă *de la dvs.*.
- **Insigna necitite.** Un număr stă pe rând până deschideți conversația.
- **Glisați spre dreapta ca să opriți notificările** (glisați din nou ca să le reactivați) și **glisați spre stânga ca să ștergeți**. Un glisaj oprește notificările până le reactivați. Ștergerea cere confirmare; oprirea arată un mesaj scurt cu **Anulează**. Aceste opriri sunt ale telefonului; un canal oprit pe dispozitiv rămâne oprit până dezactivați **Oprește pe dispozitiv** din [editorul de canal](#adăugarea-unui-canal).
- **Țineți apăsat ca să selectați** una sau mai multe conversații, apoi folosiți bara de acțiuni ca să **Fixați**, **Marcați ca necitit**, să opriți notificările sau să ștergeți toate deodată. Oprirea din bara de acțiuni deschide **Oprește notificările**, unde alegeți **8 ore**, **1 săptămână** sau **Mereu**, ori **Reactivează**. Când toate conversațiile selectate sunt deja fixate, **Fixează** devine **Anulează fixarea**. Conversațiile fixate au un marcaj de fixare și urcă în capul **propriei secțiuni**.
- **Pictograma (i) din capul listei** deschide un scurt ghid: ce fac atingerea, apăsarea lungă și glisarea, cum se opresc notificările și ce înseamnă etichetele de livrare.
- **Duratele de oprire sunt aceleași peste tot:** 1 oră, 24 de ore, 2 zile, 1 săptămână, 2 săptămâni, 1 lună sau mereu (conversații private, canale și un dispozitiv pe un canal). Opririle vechi de 8 ore funcționează până expiră. Mesajele oprite se salvează în continuare; se opresc doar notificările și sunetul.
- **Lista este împărțită în Canale și Mesaje directe**, fiecare cu antet care se poate restrânge și fiecare sortată separat — deci un mesaj direct fixat urcă în propria secțiune, nu deasupra celei de Canale.

### Bulele conversațiilor

Pe Android 11 și mai nou, o notificare de mesaj poate fi deschisă ca o **bulă** plutitoare care rămâne deasupra a orice altceva faceți. Atingeți pictograma bulei de pe notificare ca să promovați o conversație; Android reține alegerea pentru fiecare conversație, iar setările sistemului pentru bule decid dacă sunt oferite deloc.

### Stările mesajului

O etichetă de stare apare doar sub **propriile** mesaje trimise (mesajele primite de la alții nu au etichetă de stare):

| Stare | Înseamnă |
|-------|---------|
| Se trimite... | În coadă sau deja predat nodului dvs., fără rezultat încă. Ambele etape au acest text, dar pictograma și culoarea se schimbă pe parcurs — un nor de încărcare galben cât timp e în coadă, o săgeată albastră după ce nodul dvs. l-a primit |
| Livrat destinatarului | A venit o confirmare pentru un mesaj direct |
| Livrat destinatarului · dovedit | Cea mai puternică confirmare. Confirmarea conținea o dovadă pe care doar destinatarul o putea produce. Necesită firmware 2.8.1 sau mai nou |
| Dovada livrării a eșuat | Ceva a confirmat mesajul fără cheia pe care o deține doar destinatarul, deci confirmarea nu arată că destinatarul l-a primit |
| Livrat în mesh | Pentru o difuzare pe canal, mesajul a ajuns în mesh (difuzările nu au confirmare pentru fiecare destinatar) |
| Retransmis, neconfirmat de destinatar | Pentru un mesaj direct, arătat cu o culoare de avertizare — mesajul a fost retransmis, dar nu a venit încă o confirmare |
| Se rutează prin lanțul SF++… | Rutat/reținut de lanțul Store & Forward Plus Plus |
| Confirmat pe lanțul SF++ | Livrat confirmat prin lanțul SF++ |
| Eroare | Livrarea a eșuat — atingeți starea pentru motivul exact (vezi [Erorile de livrare](#erorile-de-livrare)) |

Atingeți starea de sub orice mesaj trimis ca să deschideți detaliile livrării. Pentru un mesaj eșuat sau pentru un mesaj direct marcat **Retransmis, neconfirmat de destinatar**, alegeți **Retrimite** ca să-l trimiteți din nou. Mesajul își păstrează locul în conversație, iar starea o ia de la capăt. **Retrimite** nu se oferă pentru **Nepotrivire canal/cheie** sau **Mesajul este prea mare pentru a fi trimis**, pe care o a doua încercare nu le rezolvă, și nici într-o conversație arhivată.

Același dialog numește nodul care a retransmis: pentru un mesaj de canal, nodul care l-a retransmis, iar pentru un mesaj direct, nodul care a retransmis confirmarea înapoi, de exemplu **Confirmare retransmisă de Ridge (0x5A)**. Un pachet transportă doar ultimul octet din ID-ul nodului care retransmite, deci numele este cea mai bună potrivire a aplicației dintre nodurile pe care le cunoaște și poate fi greșit. Nu apare nicio linie când nu s-a înregistrat niciun releu, când confirmarea a venit direct de la destinatar sau când nodul dvs. a primit-o prin MQTT. O confirmare care a trecut printr-o punte MQTT și apoi a ajuns la nodul dvs. prin LoRa numește ultimul releu LoRa, dacă nodul dvs. rulează firmware 2.7.5 sau mai nou.

### Erorile de livrare

Când un mesaj nu se livrează, indicatorul de eroare arată ce nu a mers:

| Eroare | Înseamnă | Ce să faceți |
|-------|---------|------------|
| Nicio rută | Nu există cale până la nodul destinație | Destinatarul poate fi offline sau în afara razei mesh. Încercați mai târziu sau apropiați-vă |
| Nicio interfață radio | Nicio interfață radio disponibilă pentru trimitere | Verificați că nodul dvs. este conectat și disponibil. |
| Nu s-a livrat în mesh | Reîncercările s-au epuizat. Aceeași etichetă acoperă trei cauze — un releu care refuză (NAK), un simplu timeout și epuizarea retransmisiilor. Un mesaj pe care un releu l-a confirmat deja rămâne **Livrat în mesh** sau **Retransmis, neconfirmat de destinatar** când retransmisiile se termină | Apropiați-vă, îmbunătățiți semnalul sau așteptați ca lucrurile să se schimbe. Atingeți eroarea pentru cauza exactă. |
| Limitat de viteză | Mesh-ul vă limitează pentru că trimiteți prea repede | Așteptați înainte să trimiteți din nou. |
| Neautorizat | Destinatarul a refuzat cererea | Verificați că aveți canalul și cheile corecte pentru acel nod. |
| Destinatarul are nevoie de cheia dvs. | Criptarea mesajului direct nu a putut fi finalizată, pentru că celălalt nod nu are încă cheia dvs. publică | Schimbați informațiile nodului — cheia circulă cu ele. Frecvent la primul mesaj direct către un contact nou. |
| Cheia destinatarului nu este disponibilă | Nu aveți cheia publică a destinatarului | Așteptați să ajungă informațiile nodului lui sau cereți-i să le difuzeze. |
| Mesajul criptat nu a putut fi trimis | Criptarea a eșuat pentru acest mesaj direct | Verificați că ambele noduri și-au schimbat cheile și că au versiuni compatibile de firmware. |
| Sesiunea de administrare a expirat | O sesiune de administrare de la distanță a expirat | Redeschideți setările nodului de la distanță ca să începeți o sesiune nouă. |
| Cheia de administrare nu este autorizată | Nodul țintă nu acceptă cheia dvs. de administrare | Verificați că cheia de administrare este aceeași pe ambele noduri. |
| Nepotrivire canal/cheie | Canalul/cheia destinației nu se potrivesc | Verificați că ambele noduri au același canal și același PSK. |
| Mesajul este prea mare pentru a fi trimis | Mesajul depășește dimensiunea maximă a încărcăturii | Scurtați mesajul și încercați din nou. |
| Nu există răspuns de la aplicație | Aplicația sau modulul nu a răspuns cererii | Reîncercați sau verificați starea aplicației sau modulului destinație. |
| Limita ciclului de transmisie | S-a atins limita regională de timp în aer | Așteptați să se reseteze fereastra ciclului de transmisie. |
| Cerere invalidă | Cerere malformată sau invalidă | Reîncercați după ce actualizați sau reporniți aplicația, dacă problema persistă. |

> 💡 **Sfat:** Cele mai multe erori de livrare se rezolvă singure. Dacă un nod este accesibil intermitent, mesh-ul va reîncerca. Pentru erorile persistente **Nicio rută**, verificați că nodurile Router intermediare sunt online.

## Funcții pentru mesaje

### Chat rapid

Mesaje predefinite pentru comunicare rapidă, utile când scrisul nu este practic (mănuși, ecran mic, urgență):

- Rândul chat-ului rapid este ascuns până îl activați. Deschideți o conversație, atingeți meniul cu trei puncte din bara de sus, apoi atingeți **Arată meniul chat rapid**. **Ascunde meniul chat rapid** pune rândul la loc.
- Rândul are o intrare integrată, clopoțelul de alertă 🔔. Adaugă un mesaj de alertă care include caracterul clopoțel, pe care clienții care îl suportă îl marchează ca alertă. Fiecare alt buton de pe rând este unul pe care l-ați creat dumneavoastră.
- Adăugați, editați, reordonați și ștergeți propriile intrări din același meniu cu trei puncte — atingeți **Opțiuni chat rapid**.

![Opțiune de chat rapid](../../assets/screenshots/messages_quick_chat.png)

Fiecare intrare de chat rapid are un **Nume** — eticheta butonului, limitată la cinci caractere, scrisă cu majuscule și completată automat din textul mesajului — și **Mesajul** pe care îl transportă. Un comutator decide ce face atingerea butonului. O intrare nouă pornește pe **Trimite instant**, deci o atingere trimite mesajul direct; dezactivați comutatorul și eticheta devine **Adaugă la mesaj**, care pune textul în câmpul de scriere ca să-l editați înainte.

![Dialog nou de chat rapid cu nume, mesaj și comutatorul de trimitere instantă](../../assets/screenshots/messages_edit_quick_chat.png)

### Căutarea în mesaje

Căutarea acoperă tot istoricul oricărei conversații, din ecranul de chat:

1. Deschideți o conversație (un canal sau un mesaj direct).
2. Atingeți **pictograma de căutare** din bara de sus.
3. Scrieți în câmpul **Caută în mesaje…**. Căutarea rulează pe măsură ce scrieți, în toate mesajele salvate din conversația respectivă.
4. Folosiți contorul de rezultate **N / M** și săgețile **înapoi / înainte** ca să treceți între potriviri, care sunt evidențiate în conversație.

![Bara de căutare în mesaje cu contor de rezultate și săgeți înapoi/înainte](../../assets/screenshots/messages_search_bar.png)

Căutarea rămâne în conversația din care ați deschis-o și nu ajunge la alte canale sau contacte. Caută în mesajele salvate pe telefonul dvs., deci funcționează și offline.

### Filtrul de mesaje

Meniul cu trei puncte al conversației duce și la filtrul de mesaje, care ascunde mesajele ce conțin cuvinte pe care le enumerați. **Filtrul de mesaje** deschide setările lui, **Arată N filtrate** dezvăluie ce a ascuns în această conversație, iar **Dezactivează filtrul aici** îl oprește doar pentru această conversație. Vezi [Setări — Module și administrare](settings-module-admin) pentru lista de cuvinte.

### Baloanele mesajelor

Mesajele apar ca baloane de chat — mesajele trimise în dreapta, cele primite în stânga. Fiecare balon arată expeditorul, ora și starea livrării. Mesajele cu răspunsuri includ o previzualizare citată a mesajului original deasupra răspunsului.

### Formatarea textului

Mesajele acceptă **Markdown** inline, ușor. Mesajele primite afișează stilul fără caracterele de sintaxă:

| Tip | Sintaxă | Se afișează ca |
|------|--------|------------|
| Îngroșat | `**bold**` | **bold** |
| Cursiv | `*italic*` | *italic* |
| Tăiat | `~~strike~~` | ~~strike~~ |
| Cod inline | `` `code` `` | `code` monospațiat |
| Link | `[label](https://example.com)` | un **label** pe care se poate apăsa |

Când scrieți, atingeți câmpul de mesaj și tastați cel puțin trei caractere ca să apară o **bară de formatare** sub câmpul de scriere. Selectați text și atingeți un stil ca să-l încadrați (atingeți din nou ca să-l scoateți); fără selecție, un stil inserează o pereche goală, cu cursorul între marcaje. Butonul de link deschide un dialog în care introduceți un URL. Pe măsură ce scrieți, câmpul arată textul formatat, dar mesajul pe care îl trimiteți conține încă caracterele Markdown.

Formatarea se transmite în mesh ca simple caractere, aceiași octeți pe care îi trimite clientul Apple. Clienții care nu acceptă Markdown (aplicații mai vechi, clienți firmware simpli) afișează caracterele brute `**`/`~~`. URL-urile, adresele de e-mail și numerele de telefon sunt legate automat, indiferent dacă folosiți Markdown sau nu.

### Mențiunile

Scrieți `@` când compuneți un mesaj ca să menționați un nod — un selector sugerează contactele potrivite pe măsură ce scrieți. Într-un mesaj primit, o mențiune apare ca un cip evidențiat cu numele nodului; atingeți-l ca să mergeți direct la pagina de detalii a nodului.

### Reacțiile

Reacționați la mesaje cu emoji:
- **Țineți apăsat** pe un mesaj — sau atingeți-l de două ori — ca să ridicați deasupra balonului o bară de reacții rapide. Deschiderea barei nu trimite nimic.
- Bara se citește de la stânga: **Mai multe acțiuni pentru mesaj** (cele trei puncte), **Mai multe reacții** (adaugă), apoi emoji-urile dvs. cele mai folosite, cea mai folosită fiind chiar lângă butonul de adăugare.
- Atingeți un emoji din bară ca să-l trimiteți; atingeți **Mai multe reacții** ca să deschideți selectorul complet sau oriunde în afara barei ca s-o închideți fără să trimiteți nimic. O reacție este un pachet real din mesh, deci pleacă doar când alegeți un emoji.
- Reacțiile apar sub balonul mesajului
- Mai mulți utilizatori pot reacționa la același mesaj
- Puteți reacționa la propriile mesaje sau la ale altora
- Atingeți lung insigna unei reacții ca să deschideți aceeași bară
- Atingeți insigna unei reacții ca să vedeți cine a reacționat. O reacție primită numește nodul care a retransmis-o, iar detaliile livrării reacției dvs. numesc releul la fel cum o face pentru un mesaj trimis

![Insigne de reacții emoji afișate sub un mesaj](../../assets/screenshots/messages_reaction.png)

Reacțiile folosesc mai puțină lățime de bandă a mesh-ului decât mesajele text complete.

### Răspunsul

**Glisați un mesaj spre dreapta** ca să-i răspundeți — compunerea se deschide cu mesajul citat.
Trecerea pragului de răspuns activează acțiunea; dacă eliberați înainte de prag, revine fără să trimită nimic.
Răspunsul este și în foaia de acțiuni, la care ajungeți ținând apăsat, apoi atingând **Mai multe acțiuni pentru mesaj**.

### Separatorii de zile

Mesajele sunt grupate pe zile. Separatorul de deasupra primului mesaj al fiecărei zile arată **Azi** sau **Ieri** pentru cele două zile cele mai recente, iar pentru cele mai vechi, data în sine.

### Mergi la cel mai recent

Derularea înapoi printr-o conversație afișează un control de mergere la cel mai recent mesaj. Când sosesc mesaje cât timp sunteți derulat în sus, el numește ultimul expeditor și adaugă un număr al celorlalte mesaje necitite. Acest număr este de mesaje, nu de persoane: cinci mesaje necitite de la o singură persoană apar ca numele ei **+4**.

### Acțiunile asupra mesajului

Țineți apăsat sau atingeți de două ori un mesaj ca să deschideți bara rapidă de reacții, apoi atingeți **Mai multe acțiuni pentru mesaj** (pictograma cu trei puncte de pe bară) ca să deschideți foaia de acțiuni. Rândul de emoji rulează pe partea de sus a foii — acolo sunt reacțiile. Sub el apare **Semnat · verificat** pentru un mesaj a cărui semnătură nodul dvs. a verificat-o cu cheia expeditorului, iar **Livrare dovedită**, **Dovada livrării a eșuat** sau **Dovada livrării nu este verificată** apare când confirmarea mesajului dvs. conținea o dovadă de livrare. Urmează ora mesajului și starea livrării și, pentru un mesaj primit, nodul care vi l-a retransmis, de exemplu **Retransmis de Ridge (0x5A)**. Nu apare niciun releu pentru un mesaj auzit direct de la expeditor sau pentru unul pe care nodul dvs. l-a primit prin MQTT. Un mesaj care a trecut printr-o punte MQTT și apoi a ajuns la nodul dvs. prin LoRa arată ultimul releu LoRa, dacă nodul dvs. rulează firmware 2.7.5 sau mai nou. Apoi urmează aceste acțiuni:

- **Răspunde** — citează mesajul în răspunsul dvs.
- **Copiază** — copiază textul mesajului în clipboard
- **Traduce** — traduce un mesaj primit în limba dispozitivului dvs. și comută între textul original și cel tradus (doar pe compilația Google Play; folosește traducerea de pe dispozitiv). Prima traducere într-o limbă cere descărcarea unui model lingvistic o singură dată și vă spune dimensiunea lui, apoi traduce odată ce descărcarea se termină. Dacă descărcarea eșuează sau mesajul este deja în limba dvs., aplicația o spune în loc să traducă
- **Selectează** — pornește selecția multiplă, ca să acționați asupra mai multor mesaje deodată
- **Oprește mesajele de la acest dispozitiv pe acest canal** — (doar pe canale, nu pe propriile mesaje) alegeți o durată de oprire din listă. Mesajele se salvează și rămân vizibile; se opresc doar notificările și sunetul, și doar pe acel canal. Lângă numele dispozitivului oprit apare o pictogramă mică de difuzor, iar aceeași intrare din meniu devine **Reactivează acest dispozitiv pe acest canal**. Oprirea rămâne după o repornire a aplicației
- **Șterge** — șterge mesajul de pe acest telefon. Funcționează pentru orice mesaj din conversație, al dvs. sau nu, și nu îl șterge de pe nodul sau telefonul altcuiva

### Prioritatea mesajelor

Aplicația trimite fiecare mesaj pe care îl compuneți cu aceeași prioritate implicită — nu există un nivel de urgență sau de alertă de ales, iar nimic în aplicație nu ridică un mesaj direct deasupra unei difuzări pe canal. Orice prioritizare între ele se face în firmware, nu aici. (Aplicația marchează unele dintre traficele ei interne, precum pachetele de administrare și de traseu, ca fiind fiabile sau de fundal, dar asta nu este ceva ce controlați din compunerea mesajelor.)

### Limitele mesajelor

- **Lungime maximă:** 200 de octeți (aproximativ 200 de caractere pentru text ASCII)
- Limita de 200 de octeți se aplică compunerii din aplicație — limita încărcăturii din mesh este de 233 de octeți, deci mesajele altor expeditori (de exemplu, Funcțiile aplicației) pot sosi puțin mai lungi
- **Limitarea ratei:** mesh-ul asigură corectitudinea timpului în aer; un volum mare de mesaje poate fi limitat
- **Livrarea:** mesajele se reîncearcă automat dacă nu se primește nicio confirmare

## Bune practici

- Folosiți canalele pentru coordonarea grupului
- Folosiți mesajele directe pentru comunicarea privată, de la persoană la persoană
- Păstrați mesajele scurte — lățimea de bandă a mesh-ului este limitată
- Configurați criptarea pentru comunicările sensibile

## Teme conexe

- [Noduri](nodes) — atingeți un nod ca să începeți un mesaj direct
- [Setări — Dispozitiv și utilizator](settings-radio-user) — configurați criptarea canalelor și presetele
- [MQTT](mqtt) — trimiteți mesajele de canal pe internet prin punte
- [Configurarea canalelor](https://meshtastic.org/docs/configuration/radio/channels) — setări detaliate ale canalelor pe meshtastic.org
