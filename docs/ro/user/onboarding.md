---
title: Primii pași
parent: Ghidul utilizatorului
nav_order: 1
last_updated: 2026-12-18
description: First-launch setup — permissions, onboarding flow, and next steps after connecting your node.
aliases:
  - first-launch
  - setup
  - intro
---

# Primii pași

Această pagină descrie fluxul de prima pornire a aplicației MT_SW pentru Android, la ce folosește fiecare permisiune și cum o puteți revedea mai târziu.

## Prima pornire

Când deschideți aplicația pentru prima dată, aceasta vă ghidează printr-un flux de introducere care configurează permisiunile și setările esențiale. Parcurgeți fiecare pas în ordine sau săriți peste el — nimic de aici nu este o ofertă unică. Fiecare permisiune poate fi verificată și acordată mai târziu din secțiunea **Permisiuni** din **Setări**, din aplicație.

### Ecranul de bun venit

Ecranul de bun venit prezintă MT_SW prin trei rânduri cu funcții:

| | |
|---|---|
| **Rămâneți conectat oriunde** | Comunicați fără rețea celulară cu prietenii și comunitatea, chiar și în zone fără acoperire. |
| **Creați propriile rețele** | Configurați ușor rețele mesh private, pentru o comunicare sigură și fiabilă în zone izolate. |
| **Urmăriți și partajați locațiile** | Partajați locația în timp real și mențineți grupul coordonat, cu ajutorul funcțiilor GPS integrate. |

Atingeți **Începeți** pentru a continua prin fluxul de configurare.

![Ecranul de bun venit](../../assets/screenshots/onboarding_welcome.png)

## Permisiuni

Aplicația solicită mai multe permisiuni în timpul configurării. Fiecare are un scop precis, iar unele sunt necesare pentru funcțiile de bază.

### Permisiunea Bluetooth

Bluetooth este principala metodă de conectare între telefonul dvs. și un nod mesh. Ecranul **Bluetooth** arată ce vă oferă permisiunea:
- **Descoperire** — găsiți și identificați dispozitivele MT_SW din apropiere.
- **Configurare** — gestionați fără fir setările și canalele dispozitivului dvs.

Pe Android 12 și versiunile mai noi, Android întreabă o singură dată, pentru **Dispozitive din apropiere**, iar această acordare acoperă atât scanarea, cât și conectarea. Fără ea, va trebui să folosiți conexiunile USB sau TCP/IP. Pe echipamentele fără Bluetooth LE, configurarea sare peste acest ecran.

### Permisiunea de locație

> ℹ️ **Notă:** Locația nu este necesară pentru Bluetooth pe Android 12 și versiunile mai noi. **Android 11 și versiunile mai vechi** afișează un singur pas de locație, pe ecranul Bluetooth, în loc de doi — aceste versiuni tratează scanarea Bluetooth ca pe o capacitate de locație, deci aplicația cere Locația în loc de „Dispozitive din apropiere”. Dacă ați cere de două ori, v-ați apropia de punctul în care Android nu mai afișează deloc dialogul (a doua refuzare pe Android 11; caseta „Nu mai întreba” pe Android 10 și versiunile mai vechi). Pe **Android 12 și versiunile mai noi** cele două sunt separate: „Dispozitive din apropiere” este declarată cu `neverForLocation`, iar refuzul locației nu vă împiedică să găsiți sau să vă conectați la un nod.

MT_SW folosește și locația dvs. pentru:
- Afișarea poziției dvs. pe harta mesh
- Calcularea distanțelor până la celelalte noduri
- Trimiterea coordonatelor GPS către ceilalți membri ai mesh-ului (dacă este activat)

Pe Android 12 și versiunile mai noi, alegeți **Precisă** pentru a vă partaja poziția în mesh: o locație aproximativă vă arată în continuare pe hartă, dar partajarea poziției necesită locație precisă.

Acordați **„Doar când folosiți aplicația”**. Aplicația nu cere locația în fundal — `ACCESS_BACKGROUND_LOCATION` nu se află în manifestul său — deci Android nu va oferi opțiunea „Întotdeauna”, iar actualizările de poziție au loc cât timp aplicația este în prim-plan sau rulează serviciul său de prim-plan.

Refuzul lasă restul aplicației să funcționeze: pe Android 12 și versiunile mai noi, Bluetooth nu este afectat, iar dezactivate sunt doar poziția pe hartă și partajarea poziției. Pe Android 11 și versiunile mai vechi, scanarea Bluetooth se oprește și ea, deoarece aceasta este permisiunea de care Android o condiționează — iar **Serviciile de locație** ale sistemului trebuie să fie și ele pornite, pentru ca scanarea să returneze ceva.

### Permisiunea pentru notificări

Notificările vă anunță despre:
- Mesajele primite din canale și mesajele directe
- Noduri noi care se alătură mesh-ului
- Baterie descărcată pe un nod îndepărtat

Preferințele pentru notificări pot fi ajustate ulterior din setările de sistem Android — aplicația creează un canal de notificări separat pentru fiecare categorie (plus câteva interne, precum serviciul de fundal), astfel încât le puteți activa sau dezactiva individual.

### Permisiunea pentru alerte critice

Alertele critice sunt notificări cu prioritate ridicată, care trec peste modul Nu deranja — pentru alerte de urgență din mesh și mesaje urgente.

Acest pas nu este o cerere de permisiune la rulare. Nu există dialog de acordare sau refuz: butonul deschide pagina setărilor de sistem pentru canalul de **Alerte de notificare** al aplicației, unde activați singur comportamentul de trecere. Atingeți **Configurați alertele critice** pentru a deschide pagina respectivă sau **Omiteți** pentru a continua — aceeași pagină o puteți deschide ulterior din setările de notificări Android pentru MT_SW. Acest pas apare doar dacă ați acordat notificările pe ecranul anterior — dacă le omiteți sau le refuzați, configurarea se încheie aici.

### Revederea permisiunilor mai târziu

Secțiunea **Permisiuni** din **Setări** arată starea fiecărei permisiuni la rulare. Pe Android 12 și versiunile mai noi listează cinci: **Permisiunea pentru dispozitive din apropiere** (Bluetooth), **Permisiunea de locație**, **Notificările aplicației**, **Permisiunea pentru cameră** (scanarea codurilor QR de canal, de contact și de conectare) și **Permisiunea pentru rețeaua locală** (găsirea și accesarea nodurilor din rețeaua dvs. Wi-Fi). Pe echipamentele fără Bluetooth LE, rândul **Permisiunea pentru dispozitive din apropiere** lipsește. Pe Android 11 și versiunile mai vechi, un singur rând **Permisiunea de locație** acoperă Bluetooth și locația, deci sunt patru. Ultimele două nu se cer niciodată în timpul configurării, ci doar atunci când o funcție le necesită prima dată.

Secțiunea arată *Toate permisiunile sunt acordate* când toate sunt acordate, *Nimic nu necesită atenția dvs.* când unele nu au fost cerute niciodată, și numără câte sunt refuzate — caz în care se extinde singură. Atingeți rândul pentru a-l extinde sau restrânge oricând:

| Stare | Ce face atingerea rândului |
|---|---|
| **Acordată** | Deschide pagina sistemului, ca să o verificați sau să o revocați |
| **Nesolicitată încă** | O solicită |
| **Refuzată — atingeți pentru a permite** | Explică la ce folosește permisiunea, apoi întreabă din nou dacă sunteți de acord |
| **Blocată — atingeți pentru a deschide setările sistemului** | Android nu mai afișează dialogul, deci aceasta deschide pagina unde o puteți reactiva |
| **Nu este necesară în această versiune de Android** | Nimic — permisiunea nu există pe dispozitivul dvs. |
| **Doar aproximativă** | Apare pe rândul locației cât timp partajarea poziției este activată și Android acordă doar locația aproximativă. Partajarea necesită locație precisă |

Acest lucru contează mai ales pentru notificări. Dacă le refuzați în timpul configurării, acest rând este calea de întoarcere: Android nu mai afișează dialogul după ce ați refuzat ferm (a doua refuzare), moment în care rândul trece în **Blocată** și vă trimite la pagina setărilor de sistem. Solicitarea pentru notificări există doar pe Android 13 și versiunile mai noi — pe versiunile mai vechi notificările sunt active implicit și se gestionează din setările Android.

## După configurare

După ce acordați permisiunile, aplicația deschide interfața principală. Prima acțiune ar trebui să fie conectarea la un nod mesh — consultați [Conexiuni](connections) pentru instrucțiuni detaliate. Un nod care nu are încă o regiune LoRa deschide la prima conectare o configurare ghidată — consultați [După prima conexiune](connections#după-prima-conectare).

> 💡 **Sfat:** Dacă ați omis unele permisiuni în timpul configurării, deschideți secțiunea **Permisiuni** din **Setări**, din aplicație. Fiecare permisiune la rulare este listată acolo, cu starea actuală și o cale de revenire — inclusiv notificările, pentru care sistemul nu va mai întreba din nou singur.

Funcțiile cer permisiuni și din context. Pe fila **Conectare**, un card de deasupra listei de dispozitive explică la ce folosește permisiunea Bluetooth și oferă butonul **Acordați permisiunea**; după ce Android nu mai solicită, butonul devine **Deschideți setările**.

## Pe Google TV

> Deocamdată nu publicăm versiunea pentru televizor.

Aplicația se instalează pe Google TV și funcționează doar cu telecomanda. Configurarea se termină după pasul Bluetooth. Focalizarea apare ca un inel, iar listele de noduri și de contacte se deschid pe primul rând; **Înapoi** din conținutul unui ecran duce la fila activă, iar un al doilea **Înapoi** duce la pagina principală. Pe hartă, **Selectare** începe deplasarea cu tasta direcțională, o nouă **Selectare** mărește, ținerea apăsată micșorează, iar **Înapoi** iese. În **Canale**, fiecare canal are lângă el butoanele **Mutați în sus**, **Mutați în jos** și **Ștergeți**.

Sunteți nou în rețelele mesh? [Ghidul de început](https://meshtastic.org/docs/getting-started) de pe meshtastic.org acoperă alegerea echipamentului, configurarea inițială a nodului și prima dvs. rețea mesh.

## Subiecte înrudite

- [Conexiuni](connections) — asociați primul dvs. nod
- [Mesaje și canale](messages-and-channels) — trimiteți primul mesaj
- [Noduri](nodes) — vedeți cine mai este în mesh-ul dvs.
- [Hartă și repere](map-and-waypoints) — vedeți pozițiile nodurilor
- [Setări — Dispozitiv și utilizator](settings-radio-user) — configurați nodul și profilul dvs. de utilizator
