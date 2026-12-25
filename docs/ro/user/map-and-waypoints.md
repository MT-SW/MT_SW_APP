---
title: Harta și waypoint-urile
parent: Ghidul utilizatorului
nav_order: 6
last_updated: 2026-12-22
description: View node positions on the map, create and share waypoints, manage map layers, Site Planner and signal surveys, and control position sharing and privacy.
aliases:
  - map
  - waypoints
  - gps
  - location
  - site-planner
  - signal-survey
  - map-layers
  - geojson
  - kml
---

# Harta și waypoint-urile

Ecranul Hartă arată pozițiile geografice ale nodurilor din mesh-ul dvs., împreună cu waypoint-urile partajate.

În aplicația web, harta, hărțile nodurilor, traseele, harta traceroute și harta descoperirii funcționează pe MapLibre, iar [Planificatorul de site-uri](#planificatorul-de-site-uri) și [straturile hărții](#straturile-hărții) funcționează și ele acolo. Fișierele importate și estimările acoperirii rămân până când reîncărcați sau închideți fila browserului, iar fișierele `.kmz` nu pot fi importate. Hărțile offline și descărcările de teren sunt disponibile doar în aplicațiile Android și desktop.

## Vizualizarea hărții

Harta afișează:
- **Pozițiile nodurilor** — markere colorate pentru fiecare nod care raportează locația
- **Waypoint-urile** — puncte de interes partajate
- **Poziția dvs.** — locația GPS curentă

### Markerele nodurilor

Fiecare nod care raportează o poziție apare ca un marker de tip **cip de nod**, care afișează numele scurt al nodului. Cipul are culoarea identității nodului (o culoare stabilă, derivată din numărul nodului) — același cip folosit în lista nodurilor, deci un nod arată la fel peste tot. Culoarea markerului **nu** codifică starea online/offline. Când poziția unui nod se actualizează în timp real, markerul său pulsează scurt. Atingerea unui cip deschide detaliile nodului.

### Comenzile hărții

- **Zoom** — ciupiți sau folosiți butoanele +/-
- **Deplasare** — trageți ca să explorați
- **Centrare** — atingeți butonul de locație ca să urmăriți poziția dvs.
- **Atingerea unui nod** — atingeți markerul unui nod ca să vedeți detaliile

Bara flotantă oferă acces rapid la busolă, la selectoarele tipului de hartă și al straturilor, la filtrele de noduri, la Planificatorul de site-uri și la urmărirea locației. Atingeți busola ca să reorientați harta cu nordul în sus sau butonul de locație ca să urmăriți poziția curentă. Cât timp harta vă urmărește, busola pornește și oprește blocarea orientării, astfel încât harta se rotește odată cu telefonul. Pe compilațiile **Google Play**, un buton de reîmprospătare se adaugă la acestea cât timp se afișează un strat de rețea; pe **FOSS** și **Desktop**, reîmprospătați un strat de rețea din propriul rând din panoul straturilor.

![Bara flotantă a hărții cu busolă, filtru, reîmprospătare și comenzi de locație](../../assets/screenshots/map_controls_overlay.png)

### Filtrarea hărții

Atingeți butonul de filtru din bara flotantă ca să deschideți **Filtrează harta**. **Afișare** controlează ce se desenează: **Doar favoritele**, **Arată waypoint-urile**, **Arată cercurile de precizie** și un glisor care ascunde nodurile de la care nu s-a mai primit nimic de curând. **Roluri de nod** are câte un cip pentru fiecare rol de dispozitiv, plus **Toate**, ca să arate fiecare rol; un cip selectat înseamnă că rolul respectiv se arată. **Noduri** restrânge setul mai departe, cu **Ascunde nodurile offline**, **Arată doar nodurile directe**, **Doar semnate**, **Doar criptate**, **Exclude MQTT**, **Arată nodurile ignorate** și **Include necunoscute** — aceleași reguli ca [comutatoarele de filtrare](nodes) din lista nodurilor.

Un punct pe butonul de filtru înseamnă că cel puțin un filtru ascunde noduri — verificați-l înainte să concluzionați că mesh-ul este liniștit. Dezactivarea **Arată waypoint-urile** ascunde toate waypoint-urile, inclusiv pe ale dvs. **Arată nodurile ignorate** adaugă nodurile ignorate pe hartă, în loc să arate doar pe ele — spre deosebire de **Arată doar nodurile ignorate** din lista nodurilor.

## Vizualizarea mesh AR

Vizualizarea mesh desenează nodurile și waypoint-urile peste camera telefonului, fiecare în direcția și la înălțimea la care se află, cu distanța sa și vechimea poziției sale. Are nevoie de camera din spate și de un senzor de orientare, deci apare doar pe telefoanele Android care au ambele, atât pe compilațiile Google Play, cât și pe cele FOSS. Nu este disponibilă pe Desktop. La deschidere cere acces la cameră, apoi la locație.

Atingeți butonul vizualizării mesh (**Deschide vizualizarea mesh**) printre butoanele hărții, lângă planificator, ca să vedeți întregul mesh. Vizualizarea se deschide întâi ca **panoramă a terenului**: linia orizontului în toate direcțiile, așa cum se vede din locul unde se află nodul dvs. (poziția și înălțimea sa), cu nodurile așezate în fața ei. Schimbați locul cu butonul „De la”: nodul dvs. (implicit), acest telefon, orice alt nod cu o poziție sau o poziție introdusă manual. Înălțimea antenei se calculează implicit din altitudinea nodului („De la nod”) și poate fi setată manual (2, 5, 10, 20, 30 m). Nodurile se desenează ca pe hartă (o insignă colorată cu numele scurt), cu contur **verde** când se află deasupra crestei din fața lor și **roșu** când o creastă le ascunde. Trageți ca să întoarceți vizualizarea, alegeți raza terenului (2, 5, 15, 25, 40, 80 sau 100 km; ea doar încarcă terenul) și, separat, „Noduri până la” (25, 50, 100, 200, 500 sau 1000 km; implicit 100 km). Nodurile dincolo de raza terenului se desenează în continuare, iar sunt ascunse doar de dealurile din terenul încărcat. Atingeți un nod ca să-i deschideți detaliile. „Opțiuni” setează înălțimea antenelor nodurilor afișate, factorul orizontului radio (4/3 sau 1 pentru unul pur geometric), câmpul vizual (60°–360°), precum și afișarea doar a nodurilor din vizibilitate și a numelor. În „Opțiuni” puteți porni și **Clădiri** (dezactivat implicit): linia orizontului se ridică din cauza clădirilor din OpenStreetMap. Le descărcați o singură dată („Descarcă clădirile”, în jurul dispozitivului dvs. conectat: toate clădirile până la 15 km, doar cele înalte — opt etaje sau 20 m și mai mult — la 25, 50 sau 100 km) și sunt citite de pe dispozitiv, deci deschiderea panoramei rămâne rapidă; „Șterge clădirile salvate” le elimină. Este doar geometrie: un nod vizibil poate fi totuși în afara razei radio, lucru pe care îl decide profilul legăturii din planificator. Terenul vine din aceeași sursă ca planificatorul (este nevoie de internet), iar metoda din vizualizarea Horizon a MeshRF (GPL-3.0). Pictograma camerei de sus comută la vizualizarea cu cameră descrisă mai jos, iar din cameră reveniți la panoramă. O urmă sau un traceroute se deschid direct în vizualizarea cu cameră. Vizualizarea este filtrată de aceleași setări din **Filtrează harta** ca harta. Meniul de ținere apăsată din lista nodurilor, pagina de detalii a unui nod, foaia sa de busolă, jurnalul său de poziții și o hartă traceroute deschid și ei vizualizarea. Deschisă dintr-un nod, arată doar acel nod, plus urma sau ruta din care ați venit. Panorama se rotește odată cu telefonul (butonul **Busolă**; atingerea vizualizării oprește busola, ca să priviți cu mâna). Butonul **Mută** arată aceeași hartă ca cea principală (fundal, zoom, noduri ca insigne colorate), cu o cruce în mijloc: mutați-o și lăsați-o, iar panorama se redesenează din noul loc, oriunde în zonă (**Înapoi la nodul meu** restabilește locul implicit). Comutatorul **Doar favorite** din „Opțiuni” arată doar nodurile favorite. Nodurile care nu raportează o poziție exactă primesc **cercuri de precizie**: un cerc pe sol pe harta de mutat, un oval de mărimea incertitudinii în panoramă; le opriți din „Opțiuni”. Raza, înălțimile antenelor, factorul orizontului radio și raza nodurilor se rețin. Vizualizarea folosește aceleași culori ca restul aplicației. „Opțiuni” conține și **Teren offline**: butonul „Salvează terenul” salvează pe dispozitiv terenul din jurul locului din care priviți, pentru fiecare rază până la cea aleasă în „Cât teren să se salveze” (2, 5, 15, 25, 40, 80 sau 100 km; implicit 100 km) (ocupă între circa zece și câteva zeci de MB, iar dimensiunea se arată). Terenul salvat funcționează fără internet, iar panorama și planificatorul de legături îl folosesc pe amândouă; „Șterge terenul salvat” îl elimină. Aspectul terenului (crestele netezite, ceața din văi, textura stâncii, pădurile, lumina caldă a soarelui jos) depinde de setarea **Calitatea panoramei** din „Mai multe opțiuni”: _Automată_ (implicit: pornește de la cea mai bună și coboară singură când imaginea se bâlbâie), _Cea mai bună_, _Foarte bună_ sau _Bună_ (ușoară). Alegerea manuală oprește modul automat. Crestele au un gradient de sticlă cu un contur luminos; textura stâncii și a pădurii (granulație și pădure întunecată pe pante) se pornește separat din setarea **Textura stâncii și a pădurii** (dezactivată implicit).

- **Atingeți** un nod ca să-i deschideți pagina de detalii, sau un waypoint ca să-i deschideți informațiile.
- **Țineți apăsat** pe un nod sau un waypoint ca să-l găsiți. Vizualizarea spune cât să întoarceți și să înclinați, telefonul bate din ce în ce mai des pe măsură ce vă apropiați, iar când sunteți pe țintă pulsează o dată.
- Un nod a cărui incertitudine de poziție acoperă propriul dvs. loc nu are o direcție utilă, deci apare pe radarul de jos. Îndreptați telefonul în jos ca să măriți radarul.
- Geofence-urile waypoint-urilor sunt conturate, iar vizualizarea spune când vă aflați în interiorul unuia.
- Sesiunile de [măsurare a semnalului](#măsurarea-semnalului) afișate pe hartă sunt pictate pe sol în jurul dvs., în aceleași culori, până la circa 300 m. Cât timp o măsurătoare înregistrează, vizualizarea o spune cu numărul de citiri, ca să puteți parcurge un traseu și să urmăriți cum se umple acoperirea.

Când telefonul dvs. nu are altitudine, țintele sunt la nivelul dvs., iar vizualizarea spune că elevația este aproximativă. Fără acces la cameră sau când telefonul este prea fierbinte, vizualizarea continuă ca o busolă.

## Waypoint-uri

Waypoint-urile sunt puncte de interes partajate, vizibile pentru toți din mesh-ul dvs.

### Crearea unui waypoint

Nodul dvs. trebuie să fie conectat — harta ignoră atingerea și ținerea apăsată cât timp nu este, pentru că salvarea unui waypoint înseamnă difuzarea lui.

1. Țineți apăsat pe hartă, în locul dorit.
2. Introduceți un nume și, opțional, o descriere.
3. Alegeți o pictogramă sau un emoji pentru waypoint.
4. Atingeți **Trimite** ca să-l partajați în mesh.

Waypoint-urile se difuzează întotdeauna către întregul mesh, pe canalul principal. Spre deosebire de un mesaj, un waypoint nu poate fi adresat unui singur canal și nu poate fi trimis ca mesaj direct.

### Proprietățile waypoint-ului

| Proprietate | Descriere |
|----------|-------------|
| Nume | Identificator scurt (cel mult 29 de caractere) |
| Descriere | Descriere opțională, mai lungă |
| Pictogramă | Emoji-ul marker vizual de pe hartă |
| Blocat | Dacă este blocat, doar creatorul îl poate edita sau șterge |
| Expirare | Dată și oră opționale de eliminare automată |
| Geofence | Zonă opțională de alertă la intrare/ieșire — vezi [Geofence-urile waypoint-urilor](#geofence-urile-waypoint-urilor) |

### Expirarea waypoint-urilor

Un waypoint rămâne până este șters, dacă nu porniți **Expiră** în editorul de waypoint-uri. Comutatorul pornește expirarea la opt ore distanță; o schimbați cu selectoarele **Data** și **Ora**. Când trece acel moment, waypoint-ul se elimină, ceea ce se potrivește markerelor temporare, precum punctele de adunare, pericolele sau locurile de întâlnire.

Waypoint-urile expirate se ascund automat de pe hartă, ca să nu încurce afișarea. Numărătoarea inversă a expirării se bazează pe ora absolută pe care ați ales-o, nu pe o durată de la momentul creării sau primirii waypoint-ului.

### Geofence-urile waypoint-urilor

Orice waypoint poate defini și un **geofence** — o zonă de alertă — astfel încât dvs. sau alții să fiți anunțați când un nod intră în ea sau iese din ea:

1. Setați o **rază a geofence-ului** din cipurile predefinite (sau **Oprit**, ca să-l dezactivați), ori atingeți **Setează zona pe hartă** și apoi harta în punctul până unde trebuie să ajungă cercul din jurul acului (o rază proprie).
2. Odată ce o regiune este setată, activați **Anunță la intrare** și/sau **Anunță la ieșire**.
3. Opțional, activați **Doar favorite** ca să limitați alertele la nodurile dvs. favorite.

Deoarece waypoint-urile (și geofence-urile lor) se difuzează către întregul mesh, doar **creatorul** este alertat implicit. Dacă altcineva vă partajează un waypoint cu geofence, detaliile sale vă oferă o opțiune **Anunță-mă la treceri**, ca să primiți și dvs. alertele de intrare/ieșire pentru el.

### Gestionarea waypoint-urilor

- Atingeți un waypoint ca să vedeți numele, descrierea și raza geofence-ului. Pe compilațiile **Google Play**, prima atingere deschide balonul de informații al markerului — atingeți balonul ca să deschideți chiar waypoint-ul
- **Waypoint-urile blocate** pot fi schimbate în mesh doar de nodul care le-a blocat
- Waypoint-urile deblocate pot fi editate de orice membru al mesh-ului, cât timp este conectat la un nod — salvarea le difuzează din nou
- Confirmarea unei ștergeri elimină propria copie. Ca să-l eliminați și de pe harta tuturor celorlalți, selectați **Șterge pentru toți** în dialogul de ștergere; această casetă apare doar pentru un waypoint pe care îl puteți modifica (deblocat sau blocat de dvs.) și doar cât timp sunteți conectat

## Straturile hărții

Atingeți pictograma straturilor de pe hartă ca să deschideți **Gestionează straturile hărții**. Aici importați propriile suprapuneri în format `.kml`, `.kmz` sau GeoJSON, inclusiv suprapuneri la sol KMZ (imagini georeferențiate, precum hărți topografice sau aeriene exportate), care se întind la limitele declarate. Adăugați unul alegând un fișier cu **Adaugă strat**, deschizând un fișier cu MT_SW sau trimițând fișierul în aplicație dintr-o altă aplicație. Un fișier deschis sau trimis astfel este refuzat dacă are peste 50 MB (10 MB pentru GeoJSON). **Adaugă strat de rețea** cere în schimb un nume și un URL `https://` care indică un fișier KML sau GeoJSON (`http://` funcționează și pe Desktop, dar pe Android doar pentru `localhost`); acel strat are apoi propriul buton de reîmprospătare în panou. Panoul se derulează ca o singură pagină, deci lista straturilor rămâne accesibilă sub o listă lungă de regiuni descărcate. Pe compilațiile **Google Play**, butonul de reîmprospătare din bara de instrumente reîncarcă simultan toate straturile de rețea vizibile.

Dimensiunea unui strat este limitată pentru a proteja memoria: un strat GeoJSON de peste 10 MB și un KML sau KMZ de peste 50 MB sunt refuzate la import și nu se desenează, iar un fișier `.json` care nu este GeoJSON este refuzat. Pe compilațiile **Google Play**, un strat cu mai mult detaliu decât poate desena harta nu se desenează, iar un mesaj îi numește stratul.

Straturile importate sunt listate cu un comutator pentru a arăta sau ascunde fiecare și cu o opțiune de eliminare. Fiecare strat — importat sau suprapunere integrată — are propriul glisor de opacitate cât timp este pornit, deci o suprapunere poate fi estompată, nu doar oprită. Funcționează pe compilația Google Play, pe compilația FOSS și pe **Desktop**, care folosește același depozit de straturi și același selector de fișiere.

### Planificatorul de site-uri

**Planificatorul de site-uri** estimează acoperirea RF pentru un emițător și o desenează pe hartă ca o suprapunere colorată. Deschideți-l din butonul Planificatorului de site-uri din bara hărții sau din pagina de detalii a unui nod, cu **Estimează acoperirea** (afișat doar pentru nodurile cu poziție cunoscută). Formularul are patru secțiuni:

- **Site / Emițător**: nume, latitudine și longitudine, **Puterea TX (W)**, **Frecvența (MHz)**, **Înălțimea antenei (m)** și **Câștigul antenei (dBi)**. Cipuri precum **Folosește locația nodului curent** și **Folosește centrul hărții** completează coordonatele.
- **Receptor**: **Sensibilitatea receptorului (dBm)** și **Înălțimea receptorului (m)**.
- **Opțiuni de simulare**: **Raza maximă (km)**, de la 1 la 150.
- **Afișare**: **Paleta de culori**.

Atingeți **Estimează acoperirea** ca să o rulați. Aplicația calculează singură estimarea, folosind modelul de propagare ITU-R P.1812 peste terenul Mapterhorn, pe Google Play, FOSS, Desktop și aplicația web deopotrivă. Terenul se descarcă prima dată când se estimează o zonă, deci pasul acesta are nevoie de conexiune la rețea; dacă eșuează, formularul revine cu o notă care vă cere să verificați conexiunea. Estimarea terminată se adaugă sub **Gestionează straturile hărții** ca strat de estimare a acoperirii, iar harta se mută la ea.

### Măsurarea semnalului

Planificatorul de site-uri prezice acoperirea; **Măsurarea semnalului** o măsoară. Porniți **Înregistrare** la baza panoului straturilor, apoi mergeți pe jos sau cu mașina cu dispozitivul dvs. Fiecare pachet pe care dispozitivul îl aude prin LoRa se înregistrează cu intensitatea sa (RSSI și SNR) și cu locația telefonului dvs. în acel moment. Măsurătoarea doar ascultă: nu trimite nimic în mesh.

![Comenzile măsurării semnalului înregistrând o sesiune, cu legenda culorilor, comutatorul hărții de căldură și două sesiuni listate](../../assets/screenshots/map_signal_survey.png)

Fiecare dată când porniți **Înregistrare** începe o sesiune nouă, iar oprirea ei o încheie. Sesiunea se desenează pe hartă pe măsură ce înregistrează: pătrate colorate de-a lungul traseului dvs., fiecare reprezentând cea mai bună citire luată în interiorul lui. Pătratele au circa 50 m pe latura lor la nivelul străzii și cresc pe măsură ce micșorați, astfel încât o măsurătoare rămâne vizibilă la scara orașului.

- **Culorile** evaluează cel mai bun SNR al pătratului în raport cu presetul modemului pe care a fost înregistrată sesiunea, aceeași evaluare pe care o folosește indicatorul de semnal: verde este bun, galben acceptabil, portocaliu slab și roșu prea slab ca să te bazezi pe el. Vezi [Cum funcționează indicatorul de semnal](signal-meter).
- **Atingeți un pătrat** pentru SNR-ul și RSSI-ul său, câte citiri conține, câte noduri au fost auzite acolo și când a sosit ultima. Liniile pornesc din pătrat spre fiecare nod auzit direct acolo, în culoarea semnalului acelui nod, ca să vedeți ce nod acoperă ce stradă. O linie se termină acolo unde nodul își raportează poziția, la precizia pe care o partajează; un nod care nu partajează nicio poziție nu primește nicio linie.
- **Arată ca hartă de căldură** înlocuiește pătratele cu o strălucire netedă, în aceleași culori. Fiecare culoare strălucește acolo unde traseul a trecut prin pătrate de acea evaluare, deci un loc la care ați stat mult nu strălucește mai tare decât unul pe lângă care ați trecut cu mașina. Pătratele nu pot fi atinse cât timp este afișată harta de căldură.
- **În [vizualizarea mesh AR](#vizualizarea-mesh-ar)** sesiunile vizibile sunt pictate pe sol în jurul dvs.
- **Sesiunile** sunt listate sub comutator, cele mai noi primele. Ochiul arată sau ascunde o sesiune pe hartă, butonul de descărcare exportă citirile ca CSV într-un fișier ales de dvs., iar coșul de gunoi o șterge.

Înregistrarea este oprită până o porniți și rămâne pornită până o opriți sau până se închide aplicația, deci continuă să folosească locația cât timp aplicația rulează în fundal. Citirile se păstrează pe dispozitiv: rămân pe telefonul dvs. dacă nu le exportați și sunt incluse într-o copie de rezervă a bazei de date. O citire se plasează acolo unde este dispozitivul: prin GPS-ul propriu al dispozitivului, cât timp ultima sa poziție are mai puțin de 15 secunde, altfel prin poziția telefonului dvs., dacă aceasta are mai puțin de 15 secunde și este precisă la 50 m sau nu raportează deloc precizie. Un dispozitiv cu poziție fixă, sau un GPS care raportează că stă pe loc, este plasat la acea poziție. Pentru un dispozitiv conectat prin rețea, locația telefonului se folosește doar cât timp dispozitivul nu raportează o poziție proprie, pentru că acesta poate fi în altă parte. Fără niciuna, nimic nu se înregistrează; linia de sub **Înregistrare** spune ce lipsește, cu un buton ca să acordați accesul sau să deschideți setările locației. Înregistrarea este și pusă pe pauză cât timp niciun dispozitiv nu este conectat și în primele 15 secunde după conectare. Măsurarea semnalului funcționează pe Android, iPhone/iPad și desktop. Un calculator nu are locație proprie, deci folosește doar poziția GPS a dispozitivului conectat; până când dispozitivul a raportat una, linia de sub **Înregistrare** spune că o așteaptă.

## Partajarea poziției

### Activarea partajării poziției

Nodul dvs. își partajează poziția GPS pe baza:
- **Intervalului de difuzare** — partajează poziția la un cronometru fix
- **Poziție inteligentă** — partajează doar după ce v-ați deplasat suficient; **Interval minim** stabilește cea mai scurtă pauză între difuzări, iar **Distanța minimă** cât trebuie să vă deplasați
- **Poziție fixă** — publică o latitudine, longitudine și altitudine pe care le introduceți manual, în loc de citirea GPS
- **Modul GPS** — **Activat**, **Dezactivat** sau **Nu este prezent** pe acest hardware; oferit doar cât timp **Poziția fixă** este oprită

Configurați comportamentul poziției în **Setări → Configurarea dispozitivului → Poziție**, iar salvarea ei repornește nodul. Fără conexiune, ecranul se deschide doar pentru citire, cu un mesaj care vă cere să vă conectați înainte să schimbați ceva. Pentru lista completă a câmpurilor, vezi [Setări — Dispozitiv și utilizator](settings-radio-user).

### Considerații privind confidențialitatea

> 🔒 **Confidențialitate:** Datele de poziție se difuzează către toate nodurile de pe canalul dvs. Dacă nu doriți să vi se partajeze locația, setați **Modul GPS** pe **Dezactivat** sau folosiți o **Poziție fixă** în altă parte. Ca să continuați să partajați o poziție fără să vă localizați exact, editați canalul în **Setări → Canale**, dezactivați **Locație precisă** și setați glisorul de sub ea — canalul publică atunci o zonă aproximativă, arătată ca ± o distanță, în loc de un punct exact. Un canal care nu este criptat în mod sigur (o cheie de un bajt, cheia implicită sau fără cheie pe canalul principal sau pe unul secundar al cărui principal este una dintre acestea) nu poate transporta locația precisă: comutatorul este dezactivat cu mesajul „Indisponibil pe un canal care nu este criptat în mod sigur”, iar glisorul se oprește la 15 biți.

## Sursele hărții

Fiecare compilație oferă un selector de hartă de bază din bara hărții. Compilațiile **Google Play** se deschid pe tipurile de hartă ale Google; compilațiile **FOSS** și **Desktop** se deschid pe stilurile vectoriale MapLibre. Mai jos în selectorul hărții de bază, toate trei oferă aceleași hărți de bază raster:

| Harta de bază | Observații |
| --- | --- |
| Normal / Satelit / Teren / Hibrid | Doar Google Play — tipurile de hartă ale Google |
| Liberty | Implicită pe FOSS și Desktop. Hartă stradală vectorială |
| Positron | Doar FOSS și Desktop. Hartă vectorială cu contrast redus; păstrează markerele nodurilor lizibile peste ea |
| Dark | Doar FOSS și Desktop. Hartă vectorială potrivită temelor întunecate |
| OpenStreetMap | Dale stradale raster clasice |
| OpenTopoMap | Raster topografic |
| USGS Topo / USGS Imagery | Doar acoperire din SUA |
| Esri Topo / Esri Imagery | Imagini topografice și din satelit |

Suprapunerile se pot comuta peste orice hartă de bază, din panoul straturilor:

- **Radar meteo** — reflectivitate NOAA NEXRAD (acoperire din SUA)
- **Umbrire de relief** — relieful terenului dintr-o sursă online de dale, doar pe **FOSS** și **Desktop**; Google Play desenează umbrirea din terenul offline descărcat. Util ca să înțelegeți de ce eșuează o legătură, pentru că raza LoRa este limitată de teren

### Adăugarea propriei surse de dale

Orice punct final de dale XYZ poate fi adăugat ca hartă de bază, pe fiecare variantă și pe desktop. Deschideți **Gestionează sursele personalizate de dale**, de la baza selectorului hărții de bază, și lipiți un șablon de URL care folosește `{z}`, `{x}` și `{y}` — plus `{s}` dacă furnizorul folosește subdomenii rotative. De exemplu, un serviciu cartografic național:

```text
https://wmts.geo.admin.ch/1.0.0/ch.swisstopo.pixelkarte-farbe/default/current/3857/{z}/{x}/{y}.jpeg
```

Pe **Android**, șablonul trebuie să folosească `https://`; `http://` simplu funcționează doar pentru `localhost`.

Dalele se păstrează în cache pe disc, deci deplasarea nu redescarcă ce tocmai ați văzut.

Pe **Android**, același ecran importă și o arhivă locală `.mbtiles`, pentru utilizare complet offline.

Pe compilațiile **FOSS**, selectați mai întâi o hartă de bază vectorială — Liberty, Positron sau Dark — deoarece o descărcare este definită pentru un stil vectorial, iar **Începe descărcarea** rămâne dezactivat peste o hartă raster. Încadrați zona dorită pe ecran, apoi atingeți **Începe descărcarea** din secțiunea **Gestionarea cache-ului** a panoului straturilor: se creează un pachet în pauză care acoperă zoom-ul curent plus două niveluri mai adânci. Apăsați play pe rândul pachetului ca să-l descărcați. În timp ce baza de date offline se deschide, secțiunea arată o bară de progres. Dacă nu poate fi deschisă, secțiunea afișează **Hărțile offline nu sunt disponibile pe acest dispozitiv**, iar **Începe descărcarea** rămâne dezactivat. Dacă zona nu poate fi salvată, secțiunea afișează **Nu s-a putut salva această zonă pentru utilizare offline**.

Pe **Google Play**, secțiunea **Gestionarul offline** din panoul straturilor descarcă propriile regiuni offline — ape, drumuri și limite administrative extrase din setul public de date de hartă Protomaps, desenate direct ca forme pe hartă, nu ca dale raster. Încadrați zona dorită, atingeți **Începe descărcarea** și, când se termină, porniți **Arată pe hartă** ca s-o desenați. Comutatorul este dezactivat implicit, deci o descărcare nu acoperă niciodată harta live fără să fi cerut. Fără rețea, numește și locurile și apele vizibile. **Desktop** nu are descărcări de hărți de bază offline, deși terenul offline descris mai jos funcționează și acolo.

### Terenul offline

Umbrirea de relief și curbele de nivel pot fi descărcate și pentru utilizare offline, deci o zonă descărcată arată în continuare de ce eșuează o legătură când nu există rețea. Datele de teren vin de la Mapterhorn și sunt creditate pe hartă. Pe **Google Play**, fiecare regiune descărcată din lista **Gestionarul offline** are un buton **Descarcă terenul**. Terenul se atașează acelei regiuni și împarte limita ei de stocare, iar o zonă prea mare pentru teren vă cere să măriți sau să alegeți o regiune mai mică. Odată descărcat terenul, butonul cedează locul comutatoarelor **Umbrire de relief** și **Curbe de nivel**, ambele dezactivate până le porniți. Umbrirea se desenează la intensitate maximă cu un nivel de zoom peste cel mai adânc teren descărcat pentru acel loc, scade la jumătate de intensitate la două niveluri peste și dispare la trei; curbele de nivel continuă să se deseneze. Pe **Google Play**, pornirea **Umbririi de relief** oferă și **Umbrește văile**, dezactivat implicit, care întunecă văile și defileurile după cât cer văzut au, indiferent în ce parte sunt orientate față de lumină. Pe compilațiile **FOSS** și **Desktop**, panoul straturilor are o secțiune proprie **Teren offline**: încadrați zona, atingeți **Începe descărcarea**, iar umbrirea și curbele de nivel se desenează automat de atunci, ori de câte ori zona descărcată este pe ecran.

### Lucrul offline

Un indicator care spune **Offline — se afișează datele hărții din cache** apare peste hartă ori de câte ori dispozitivul nu are conexiune la rețea. Pe compilațiile **Google Play**, dacă ați importat o arhivă locală `.mbtiles`, harta trece automat pe ea în momentul în care rețeaua cade — fără comutator de ținut minte — și revine când vă reconectați, atâta timp cât între timp nu ați ales singur o altă hartă de bază. Pe compilațiile **FOSS**, o zonă offline descărcată se randează singură; indicatorul are acolo doar rol informativ. **Desktop** descarcă terenul offline, dar nu pachete de hartă de bază, deci indicatorul este și acolo doar informativ.

## Teme conexe

- [Noduri](nodes) — vizualizați și filtrați lista nodurilor
- [Metrici ale nodurilor](node-metrics) — calitatea semnalului și istoricul pozițiilor pentru noduri individuale
- [Descoperirea mesh locală](discovery) — traceroute și informații despre vecini, pentru a înțelege topologia mesh-ului
- [Unități și regiune](units-and-locale) — formatele afișării distanțelor și coordonatelor

## Stratul de propagare

Setările straturilor hărții au o secțiune **Propagare (prognoza meteo)**: un strat colorat arată unde prognoza meteo extinde raza benzii radio. Are o alegere a tipului, un glisor de transparență, un glisor de oră (o prognoză pe 24 de ore) și reîmprospătare automată. Descriere: [Funcțiile MT_SW](mt-sw-features). Date: Open-Meteo.com (CC BY 4.0). Prognoza se descarcă pentru **zone**: puteți adăuga mai multe (până la 8), mai mici, mai mari, mai multe sau mai puțin detaliate (**Adaugă zonă pentru această vizualizare**, cu o alegere a detaliului: normal, detaliat, foarte detaliat). Zonele pot să se suprapună; acolo unde se suprapun, cea cu grila mai fină se desenează deasupra. Fiecare zonă poate avea un nume (un câmp de nume la adăugare; cele fără nume sunt „Zona 1, 2…”), iar când sunt mai multe, conturul lor se desenează pe hartă. Fiecare zonă se elimină separat, cu butonul ei de coș, iar **Actualizează toate zonele** le descarcă pe toate deodată, fiecare în limitele ei. Zonele se salvează pe dispozitiv; reîmprospătarea automată le actualizează pe toate împreună, odată ce cea mai veche prognoză are câteva ore.
