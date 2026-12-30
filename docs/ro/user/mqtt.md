---
title: MQTT
parent: Ghidul utilizatorului
nav_order: 11
last_updated: 2026-12-26
description: Bridge your mesh to the internet — MQTT broker setup, encryption layers, and map reporting.
aliases:
  - mqtt
  - internet-bridge
  - broker
---

# MQTT

MQTT leagă rețeaua dvs. mesh de internet, permițând comunicarea pe distanțe mai mari decât raza radio.

## Prezentare generală

Modulul MQTT conectează nodul dvs. la un broker MQTT, permițând:
- Ajungerea mesajelor la noduri din mesh-uri fizice diferite, prin internet
- Integrarea cu sistemele de automatizare a casei și de monitorizare
- Publicarea pozițiilor nodurilor pe harta publică a mesh-ului
- Fluxuri de date personalizate pentru jurnalizare și alertare

## Cum funcționează

```text
[Nodul dvs.] → Radio → [Nod gateway cu Wi-Fi] → Broker MQTT → [Gateway de la distanță] → Radio → [Nod de la distanță]
```

Un nod gateway cu acces la internet (Wi-Fi sau Ethernet) publică mesajele mesh pe un subiect MQTT. Gateway-urile de la distanță abonate la același subiect introduc aceste mesaje în propriul lor mesh local.

## Configurare

### Activarea MQTT

1. Mergeți la **Setări → Configurația modulelor → MQTT**.
2. Activați **MQTT activat**.
3. Configurați conexiunea la broker:

| Setare | Descriere | Implicit |
|---------|-------------|---------|
| **Adresă** | Numele de gazdă al brokerului MQTT. Gol înseamnă brokerul public | mqtt.meshtastic.org |
| **Nume de utilizator** | Autentificarea la broker | meshdev |
| **Parolă** | Autentificarea la broker | large4cats |
| **Criptare activată** | Pachetele publicate rămân criptate cu cheia canalului | Activat |
| **Ieșire JSON activată** | Apare doar pentru un nod cu firmware mai vechi de 2.8 sau cât timp setarea este încă pornită. Vezi [Formatele mesajelor](#formatele-mesajelor) | Dezactivat |
| **TLS activat** | Conexiune securizată la broker | Dezactivat |
| **Subiect rădăcină** | Subiectul de bază pentru mesaje. Literele din orice alfabet sunt acceptate. Un câmp gol folosește implicitul firmware-ului | `msh`, pe care nodul îl rescrie ca `msh/<REGION>` când setați o regiune cât timp folosește brokerul public |
| **Proxy client MQTT** | Retransmite MQTT prin aplicația conectată | Dezactivat |
| **Raportare pe hartă** | Raportează poziția pe harta publică | Dezactivat |

O rădăcină pe care nodul ar respinge-o face câmpul roșu și blochează **Salvează**: spații sau caractere de control, `+` sau `#`, o bară oblică la sfârșit, două bare oblice una după alta sau ultimul segment egal cu `2`. Câmpul acceptă cel mult 31 de octeți (æ, ø și å contează ca doi) și ignoră ce tastați după această limită.

### Starea conexiunii și Testează conexiunea

În partea de sus a ecranului de setări MQTT apare starea releului pe care îl rulează această aplicație: **Conectat**, **Se conectează…**, **Se reconectează…**, **Deconectat** sau **Inactiv**. Apare **Inactiv** ori de câte ori aplicația nu retransmite, ceea ce include cazul normal în care un nod ajunge la broker prin propriul Wi-Fi sau Ethernet. Conexiunea proprie a nodului la broker nu este raportată aici.

Când brokerul acceptă conexiunea, dar refuză o abonare, starea numește subiectele refuzate și motivul brokerului: *Conectat, dar brokerul a refuzat toate subiectele* când nu s-a acordat nimic, sau *Conectat, dar brokerul a refuzat* urmat de subiecte, când doar unele au fost refuzate. Cauza obișnuită este lista de control al accesului a brokerului.

**Testează conexiunea** verifică brokerul înainte să trimiteți setările către nod și deosebește cazurile de eșec: numele de gazdă care nu se rezolvă, conexiunea TCP refuzată, eșuarea TLS, expirarea încercării sau brokerul care respinge datele dvs. de autentificare, cu un motiv.

Pe calculator, un broker al cărui certificat vine de la o autoritate privată de certificare funcționează după ce sistemul de operare are încredere în acea autoritate. Reporniți aplicația după ce adăugați autoritatea.

În aplicația web, browserul ajunge la un broker doar prin WebSocket. Cu o adresă simplă de broker, inclusiv implicitul `mqtt.meshtastic.org`, **Testează conexiunea** și **Găsește subiecte lângă dvs.** se opresc cu mesajul „Un browser ajunge la MQTT doar prin WebSocket. Setați adresa brokerului la URL-ul său wss://.”, iar starea se oprește la fel odată ce **Proxy client MQTT** are aplicația ca releu; fără el, starea rămâne **Inactiv**. Aceasta acoperă doar ce se conectează aplicația însăși; un nod care ajunge la broker prin propriul Wi-Fi nu este afectat.

### Găsește subiecte lângă dvs.

Subiectul regiunii (`msh/US`) transportă fiecare gateway din regiune. **Găsește subiecte lângă dvs.**, sub câmpul subiectului rădăcină, ascultă brokerul timp de un minut și listează rădăcinile mai înguste folosite în jurul dvs., cu numărul de noduri auzite pe fiecare.

- **Lângă dvs.** listează regiunea, apoi țara, când brokerul o arată în folosință (`msh/EU_868/DE`), apoi statul sau provincia și orașul dvs., denumite după poziția nodului sau, în lipsa acesteia, după locația telefonului sau calculatorului pe care îl folosiți. Denumirile locurilor vin de la geocoderul acelui dispozitiv, acolo unde există unul (Android), care le poate căuta online; locația în sine nu ajunge niciodată la broker. Rădăcinile comunității al căror nume nu spune unde se află (`msh/US/DMV`) urmează când deservesc zona dvs., dintr-un director pe care aplicația îl reîmprospătează de la API-ul Meshtastic.
- **Subiecte active** listează fiecare altă rădăcină auzită. Rădăcinile din statul sau orașul dvs. vin primele, apoi cele din statele vecine, apoi restul.
- **Subiect personalizat** acceptă orice rădăcină pe care o acceptă nodul: până la 31 de octeți (literele precum æ, ø și å contează ca doi), fără bară oblică la sfârșit, fără `+` sau `#`. Sugestiile păstrează literele proprii ale locului dvs., deci o rădăcină precum `msh/EU_868/NO/Østlandet` este oferită și salvată așa cum este scrisă.

Căutătorul doar se abonează și nu publică nimic. Alegerea unui subiect completează câmpul subiectului rădăcină, iar nimic nu ajunge la nod până nu salvați. Are nevoie ca regiunea LoRa să fie setată. Fără o locație, sau pe calculator, încă listează regiunea și fiecare rădăcină pe care o aude.

### Proxy-ul MQTT în această aplicație

Dacă nodul dvs. nu are acces propriu la internet, poate folosi aplicația ca gateway MQTT. Activați **MQTT activat** și **Proxy client MQTT** în configurația modulului. Aplicația retransmite apoi traficul MQTT între nod și broker, prin conexiunea de internet a telefonului sau calculatorului dvs.

Comutatorul **Proxy MQTT în această aplicație** din partea de sus a ecranului de setări MQTT arată dacă acest releu rulează și vă lasă să-l opriți (sau să-l reporniți) imediat, fără să editați și să salvați din nou configurația MQTT a nodului. Un subiect rădăcină care conține `+` sau `#` oprește releul cu **MQTT oprit: subiectul rădăcină conține + sau #. Scoateți-l din setările MQTT.** Scoateți caracterul, salvați setările MQTT și porniți din nou releul după ce nodul se reconectează.

Pe Android, aplicația ține telefonul treaz cât timp releul este conectat la broker, astfel încât mesajele continuă să fie transmise cu ecranul stins. Aceasta consumă mai multă baterie. Opriți comutatorul când nu aveți nevoie de releu.

### Brokerul public implicit

Comunitatea întreține un broker public la `mqtt.meshtastic.org`. Este destinat utilizării generale și testării.

Când această aplicație retransmite MQTT pentru nod, conexiunile la acel broker folosesc mereu TLS pe portul 8883, chiar dacă **TLS activat** este dezactivat. Această trecere la TLS este a aplicației, iar comutatorul o spune. Un nod care ajunge la broker prin propriul Wi-Fi sau Ethernet nu forțează nimic: folosește **TLS activat** așa cum este salvat, deci activați-l singur, altfel nodul se conectează în clar, pe portul 1883. Pentru orice alt broker, comutatorul decide în ambele cazuri. Un port scris în adresă, ca în `broker.example.com:8884`, este păstrat; fără unul, TLS folosește portul 8883, iar conexiunile simple folosesc 1883.

> 🔒 **Confidențialitate:** Mesajele de pe brokerul public pot fi citite de oricine este abonat. Folosiți întotdeauna criptarea canalului pentru comunicări private.

### Broker privat

Pentru mai multă confidențialitate și control, puteți rula propriul broker MQTT:
- Mosquitto (ușor, open-source)
- HiveMQ
- EMQX

Configurați nodul să indice spre brokerul dvs. privat, cu datele de autentificare potrivite.

## Raportarea pe hartă

Când **Raportare pe hartă** este pornită, nodul dvs. publică periodic un raport de hartă către broker. Raportul pleacă necriptat, oricare ar fi cheile folosite de canalele dvs., și conține ID-ul nodului, numele lung și scurt, locația aproximativă, modelul hardware, rolul, versiunea firmware-ului, regiunea LoRa, presetul modemului și numele canalului principal.

Activarea deschide o cartelă de consimțământ. Activați **Sunt de acord.** și alegeți un **Interval de publicare pe hartă** de cel puțin o oră — ecranul nu salvează până nu faceți asta. Un glisor, fără etichetă proprie, stabilește precizia poziției de la 12 la 15, iar aplicația arată rezultatul ca distanță ±, ca să puteți publica o locație aproximativă, nu una exactă.

Rapoartele apar la [meshmap.net](https://meshmap.net) și la alte servicii de hărți ale comunității.

> 🔒 **Confidențialitate:** Un raport de hartă poate fi citit de oricine este abonat la broker. Lăsați **Raportare pe hartă** dezactivată dacă nu doriți să fie publicată locația dvs. aproximativă.

## Uplink și downlink

| Direcție | Descriere |
|-----------|-----------|
| **Uplink** | Mesaje din mesh → broker MQTT |
| **Downlink** | Mesaje din broker MQTT → mesh |

Uplink și downlink sunt setări pe canal, nu setări ale modulului MQTT. Deschideți **Setări → Canale**, atingeți canalul și folosiți **Uplink MQTT activat** și **Downlink MQTT activat**. Fiecare canal pe care doriți să-l legați spre exterior are nevoie de uplink pornit, iar fiecare canal în care doriți să introduceți traficul MQTT are nevoie de downlink pornit.

## Formatele mesajelor

Gateway-urile publică pachete ca protobuf-uri binare ale mesh-ului pe subiectul `/2/e/`, ceea ce folosește legătura mesh între noduri.

Firmware 2.7 și mai vechi pot publica și JSON citibil pentru omul de rând, pe subiectul `/2/json/`, pentru consumatori din afara mesh-ului, precum panourile de control și automatizarea casei, când `json_enabled` este pornit. Firmware 2.8 a eliminat suportul JSON și ignoră câmpul. Aplicația arată **Ieșire JSON activată** doar pentru un nod cu firmware mai vechi sau cât timp setarea este încă pornită, iar cât timp este pornită, proxy-ul MQTT al aplicației se abonează și el la subiectul `/2/json/` și decodează acele date.

## Criptare și confidențialitate

Înțelegerea modelului de criptare pe straturi:

1. **Criptarea canalului** are loc în mesh, *înainte* de MQTT. Dacă canalul dvs. are un PSK, sarcina utilă MQTT este deja criptată — brokerul și orice abonat văd doar textul cifrat.
2. **Criptare activată** (setarea modulului) decide ce copie a pachetului publică gateway-ul — nu este un strat în plus. Lăsată pornită, brokerul primește pachetul încă criptat cu cheia canalului dvs. Oprită, gateway-ul publică pachetul decriptat, deci oricine este abonat la subiect citește mesajele dvs. în clar. Opriți-o doar când dețineți brokerul și doriți sarcini utile în clar pentru un panou de control.
3. **TLS** criptează conexiunea TCP către broker, prevenind ascultarea la nivel de rețea.

> 🔒 **Securitate:** Canalul public implicit are o cheie bine cunoscută. Mesajele de pe canalul implicit trimise prin MQTT sunt practic **necriptate** — oricine le poate decoda. Folosiți întotdeauna un PSK propriu pentru comunicări private.

## Bune practici

- Folosiți criptarea la nivel de canal (PSK) pe canalele care se leagă la MQTT
- Nu activați MQTT pe un nod fără acces propriu la internet, decât dacă **Proxy client MQTT** este pornit (nodul așteaptă în coadă mesajele pe care nu le poate trimite și consumă memorie degeaba)
- Folosiți un broker privat pentru instalările sensibile
- Fiți atenți la timpul în aer când trimiteți mesaje în downlink din subiecte MQTT aglomerate — fiecare mesaj trimis în downlink consumă timp de emisie radio în mesh-ul dvs. local
- Luați în calcul activarea doar a uplink-ului, dacă vă trebuie doar monitorizarea de la distanță a mesh-ului, fără reintroducerea mesajelor

## Depanare

### MQTT nu se conectează

- **Verificați Wi-Fi-ul** — nodul gateway trebuie să aibă o conexiune activă la internet (Wi-Fi sau Ethernet). MQTT nu funcționează prin legătura radio LoRa în sine.
- **Verificați datele de autentificare** — cu date greșite, majoritatea brokerilor eșuează în tăcere — verificați dacă nu există spații la sfârșit.
- **Paravanul de protecție** — portul 1883 (MQTT) sau 8883 (MQTT prin TLS) trebuie să fie accesibil. Unele rețele permit doar trafic web (porturile 80 și 443).
- **Rezolvarea DNS** — dacă folosiți un nume de gazdă propriu pentru broker, verificați că nodul îl poate rezolva. Încercați direct adresa IP a brokerului.

### Mesajele nu sunt legate

- **Verificați setările uplink/downlink** — dacă este activat doar uplink-ul, mesajele merg din mesh spre MQTT, dar nu și înapoi. Activați downlink pe gateway-ul care primește.
- **Nepotrivire de canal** — ambele gateway-uri trebuie să folosească același canal cu același PSK. O nepotrivire înseamnă că mesajele sunt criptate cu chei diferite și apar ca gunoi.
- **Nepotrivire de subiect** — ambele gateway-uri trebuie să folosească exact aceeași rădăcină. Pe brokerul public, setarea unei regiuni rescrie o rădăcină implicită ca `msh/<REGION>` (de exemplu `msh/US`), deci gateway-urile din regiuni diferite nu se întâlnesc până nu dați ambelor aceeași rădăcină explicită. Firmware 2.8.0 și mai vechi rescriu și o rădăcină care începe cu `msh` pe un broker privat.
- **Ignoră MQTT este activat** — într-o regiune cu limită de ciclu de utilizare, nodul activează **Ignoră MQTT** (configurația LoRa, **Avansat**) când setați regiunea și apoi elimină orice pachet care a ajuns la el prin MQTT. Dezactivați-l pe nodurile care primesc, nu doar pe gateway.
- **OK pentru MQTT este dezactivat** — pe un broker public, un gateway trimite în uplink pachetele altor noduri doar când nodul expeditor are **OK pentru MQTT** (configurația LoRa, **Avansat**) activat. Propriul trafic se leagă oricum; traficul vecinilor nu se leagă până nu se alătură.

## Subiecte înrudite

- [Setări — Module și administrare](settings-module-admin) — referința configurației modulului MQTT
- [Mesaje și canale](messages-and-channels) — criptarea canalului și configurarea PSK
- [Ghidul de integrare MQTT](https://meshtastic.org/docs/software/integrations/mqtt) — documentația detaliată despre MQTT de pe meshtastic.org
