---
title: Notificări
parent: Ghidul utilizatorului
nav_order: 18
last_updated: 2026-12-22
description: What each MT_SW notification is for, how to silence one kind without the others, and what you can do from a message notification or a watch.
aliases:
  - notifications
  - notification-channels
  - wear-os
  - smartwatch
---

# Notificări

MT_SW afișează o notificare când ceva din rețeaua mesh are nevoie de dvs., iar aplicația nu este pe ecran: un mesaj, un nod nou, o baterie slabă sau o înștiințare de la nodul dvs. Fiecare tip este o categorie proprie de notificări Android, deci puteți dezactiva una și să le păstrați pe celelalte.

## Categoriile de notificări

Pentru a vedea categoriile, atingeți **Notificările aplicației** din secțiunea **Informații** a **Setărilor**. Se deschid setările de notificări Android pentru MT_SW, unde categoriile sunt grupate în trei secțiuni.

Pe iPhone/iPad, acest rând se numește **Notificări (în setările iPhone-ului)** și deschide pagina aplicației din Setările iPhone-ului. Acolo sunt setările de notificare ale sistemului (sunet, bannere, insignă, ecranul de blocare) și comutatoarele pentru evenimentele care afișează o notificare: mesaj direct, noduri noi, baterie scăzută, reacții, puncte de reper și sunetul cât timp aplicația este deschisă. O modificare în setările iPhone-ului se aplică imediat, iar modificările făcute chiar de aplicație (de exemplu oprirea automată a notificărilor pentru noduri noi la un eveniment) apar și ele acolo.

| Grup | Categorie | Se afișează pentru | Ce deschide atingerea |
|---|---|---|---|
| Mesaje | Notificări pentru mesaje directe | Un mesaj trimis direct către dvs. | Conversația |
| Mesaje | Notificări pentru mesaje difuzate | Un mesaj pe unul dintre canalele dvs. | Canalul |
| Mesaje | Notificări pentru reacții | O reacție cu emoji la un mesaj dintr-una dintre conversațiile dvs. | Conversația |
| Mesaje | Notificări pentru puncte de reper | Un punct de reper partajat în rețeaua mesh sau o trecere printr-o zonă virtuală (geofence) | Punctul de reper pe hartă |
| Mesaje | Notificări de alertă | O alertă critică de la un nod | Conversația |
| Rețea mesh | Notificări pentru noduri noi | Un nod auzit pentru prima dată | Detaliile nodului sau lista de noduri, când sunt mai multe noi |
| Rețea mesh | Supravegherea nodului | Un nod tăcut mai mult decât timpul stabilit pentru el în supraveghere | Detaliile nodului |
| Rețea mesh | Notificări de invitație în rețea | O invitație de a intra într-o rețea mesh din apropiere | Descoperirea locală a rețelei mesh |
| Rețea mesh | Notificări de baterie scăzută (noduri favorite) | Bateria unui nod favorit este aproape descărcată | Detaliile nodului |
| Dispozitiv | Notificări de serviciu | Conexiunea cu nodul dvs. cât timp aplicația rulează în fundal | Aplicația |
| Dispozitiv | Notificări de baterie scăzută | Bateria nodului dvs. este aproape descărcată | Detaliile nodului |
| Dispozitiv | Notificări ale dispozitivului radio | Înștiințări de la nodul dvs., cum ar fi cereri de verificare a cheilor și avertismente de securitate | Aplicația |
| Dispozitiv | Notificări de actualizare și conexiune | O actualizare de firmware pentru nodul dvs. sau o problemă la reconectarea la el | Actualizarea firmware-ului sau Conexiunile |

Implicit, mesajele directe, alertele și înștiințările de la nodul dvs. apar pe ecran, invitațiile în rețea mesh și notificarea de serviciu sosesc fără sunet, iar celelalte scot sunet. Android păstrează orice modificați la o categorie, iar aplicația nu o poate readuce la valoarea inițială.

Notificările de alertă redau un sunet de alarmă. Ca să treacă prin Nu deranja și în acest caz, deschideți categoria și permiteți-i să treacă peste Nu deranja; acesta este pasul pe care îl propune [Începerea utilizării](onboarding#permisiunea-pentru-alerte-critice) în timpul configurării.

Nodurile noi împart o singură notificare, care le numără și listează cele mai noi cinci. Ea sună cel mult o dată la 15 minute și se actualizează fără sunet între timp.

Notificarea de serviciu rămâne în bara de notificări cât timp MT_SW este conectat în fundal. Arată starea conexiunii și arată progresul cât timp rulează o actualizare de firmware sau o scanare de presetări. Pe Android 16 și mai nou, o puteți transforma într-o [notificare adaptivă](connections#notificări-adaptive) care arată rețeaua mesh sau un nod în bara de stare.

Pe un televizor, aplicația se deconectează de la nodul dvs. când îl părăsiți, după ce s-a încheiat orice actualizare de firmware sau scanare de presetări, și se reconectează când o deschideți din nou.

> ℹ️ **Notă:** Aplicația pentru computer nu are categorii de notificări. În schimb, comută notificările din propriile setări, descrise în [Preferințele de notificare](desktop#preferințele-de-notificare).

## Când un mesaj vă notifică

O singură notificare strânge mesajele recente ale fiecărei conversații. Dacă un mesaj nou se adaugă la ea depinde de locul în care sunteți:

- **Citiți acea conversație:** nu se afișează nimic, deoarece mesajul este deja pe ecran.
- **În aplicație, pe alt ecran:** notificarea se actualizează fără sunet.
- **În alt loc:** notificarea se actualizează și vă alertează, conform setării categoriei sale.

Dezactivarea unei conversații sau a unui canal oprește notificările lor, cu excepția unui mesaj care vă menționează. Dezactivarea unui nod oprește notificările sale chiar și când vă menționează. Cum dezactivați este explicat în [Mesaje și canale](messages-and-channels). O alertă critică vă alertează și când citiți conversația ei, iar doar dezactivarea o poate reduce la tăcere. Un canal dezactivat pe dispozitivul radio este redus la tăcere și pe telefon, cu excepția unei alerte critice sau a unui mesaj care vă menționează.

## Acțiuni din notificare

O notificare de mesaj are trei acțiuni:

- **Răspundeți** trimite un mesaj în acea conversație fără să deschideți aplicația. Notificarea se actualizează apoi și arată răspunsul dvs.
- **Marcați ca citit** șterge numărul de necitite al conversației și închide notificarea.
- **👍** reacționează la cel mai nou mesaj cu un deget mare în sus.

Pe Android 11 și mai nou, o notificare de mesaj se poate deschide și ca un balon plutitor, descris în [Baloanele de conversație](messages-and-channels#bulele-conversațiilor).

## Pe un ceas

Un ceas Wear OS asociat cu telefonul dvs. afișează toate notificările MT_SW, cu excepția notificării de serviciu, pe care Android o păstrează pe telefon, deoarece nu dispare niciodată. O notificare de mesaj își păstrează acțiunile și pe ceas, iar **Răspundeți** de acolo poate oferi răspunsuri sugerate. Setările de notificare ale ceasului decid dacă MT_SW apare pe el.

## Notificări de test

În Setări (computer și telefon) există trei butoane de test: „Test alarmă (SOS)”, „Test înștiințare de la dispozitivul radio” și „Test notificare pentru nod nou”. Ele arată imediat cum arată aceste notificări și dacă ajung, fără să așteptați un eveniment real. Un tip dezactivat în setări nu ajunge nici ca test. Testul pentru supravegherea nodului se află în detaliile nodului.

## Subiecte înrudite

- [Mesaje și canale](messages-and-channels) — dezactivarea conversațiilor și a nodurilor, baloanele și stările mesajelor
- [Începerea utilizării](onboarding) — pașii de configurare pentru notificări și alerte critice
- [Actualizări de firmware](firmware) — ecranul pe care îl deschide o notificare de actualizare
- [Descoperirea locală a rețelei mesh](discovery) — ce oferă o invitație în rețea mesh
