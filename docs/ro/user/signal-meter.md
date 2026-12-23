---
title: Cum funcționează măsurătorul semnalului MT_SW
parent: Ghidul utilizatorului
nav_order: 15
last_updated: 2026-10-21
description: How the Signal Meter rates quality from SNR relative to the LoRa modem preset — spread spectrum, presets, and what the bars really mean.
aliases:
  - signal
  - signal-meter
  - snr
  - rssi
---

# Cum funcționează măsurătorul semnalului MT_SW

Măsurătorul semnalului — barele sau culoarea stării de lângă un nod — se calculează altfel decât barele de pe un telefon mobil sau de pe un router Wi-Fi. Această pagină explică ce măsoară și de ce aceeași citire poate însemna altceva pe un alt preset.

## RSSI și SNR

De fiecare dată când radioul LoRa primește un mesaj, raportează două măsurători:

- **RSSI (Received Signal Strength Indicator)** — puterea brută care ajunge la antenă.
- **SNR (Signal-to-Noise Ratio)** — cât de mult se ridică semnalul deasupra zgomotului de fond.

> 💡 **Sfat:** Gândiți-vă la RSSI ca la cât de tare vorbește un prieten, iar la SNR ca la cât de ușor îi deosebiți vocea de zgomotul din cameră. Un prieten care strigă la un concert rock poate fi tare (RSSI mare), dar de neînțeles (SNR slab), în timp ce o șoaptă într-o bibliotecă liniștită este slabă (RSSI mic), dar perfect clară (SNR foarte bun).

## Decodarea sub nivelul zgomotului de fond

Radiourile obișnuite, precum FM sau Wi-Fi, pierd un semnal în zgomot odată ce zgomotul de fond este mai puternic decât el (un SNR negativ). Modulația cu spectru împrăștiat a LoRa permite radioului să scoată un semnal din zgomot chiar și când zgomotul este mai tare, deci valorile SNR negative sunt frecvente și normale pe LoRa — de exemplu, −10 dB înseamnă că semnalul este cu 10 decibeli mai slab decât zgomotul de fond.

Fiecare preset al modemului are o limită SNR: cel mai mic SNR la care acel preset mai poate decoda un mesaj. Presetele mai lente tolerează un semnal mai slab și mai zgomotos (o limită mai negativă, rază mai mare); presetele mai rapide au nevoie de un semnal mai puternic (o limită mai puțin negativă, rază mai mică).

## Evaluarea calității semnalului

Aplicația evaluează calitatea semnalului (Niciuna, Slabă, Acceptabilă sau Bună) după SNR, în raport cu limita SNR a presetului activ. Când sunt disponibile atât RSSI, cât și o citire a nivelului de zgomot de fond, evaluează și diferența dintre ele față de acea limită și folosește evaluarea mai slabă. Altfel, folosește doar SNR-ul.

Cu o configurație LoRa manuală (fără preset), pragul vine din factorul de împrăștiere (SF) al acelei configurații, ca pentru presetul cu același SF. Benzile narrow și lite au propriile limite (narrow de la -3/-7/-12 dB la SF7, lite de la -5/-10/-15 dB la SF9), coborâte cu 2,5 dB pentru fiecare SF mai mare.

Deoarece evaluarea este relativă la preset, același SNR se evaluează diferit pe presete diferite. Un SNR de −16 dB este evaluat Bun pe Long Fast (limita SNR −17,5 dB), dar Niciuna pe Short Fast (limita SNR −7,5 dB). Fie `limit` limita SNR a presetului activ:

| Nivel | Bare | Criterii | Înseamnă |
|-------|------|----------|---------|
| Bun | Toate | SNR peste `limit` | Confortabil peste pragul de demodulare — o conexiune sănătoasă. |
| Acceptabil | 3 | cu mai puțin de 5,5 dB sub `limit` | Poate fi decodat, dar se apropie de prag. |
| Slab | 2 | între 5,5 dB și 7,5 dB sub `limit` | La limita a ceea ce poate recupera presetul. |
| Niciuna | 1 | cu mai mult de 7,5 dB sub `limit` | Mult sub pragul presetului; pachetele următoare de la acest nod probabil se pierd. |

Pictograma nu rămâne niciodată goală, deci numărați atent barele: o singură bară înseamnă Niciuna, nu o legătură slabă, dar utilizabilă, iar Bun este o pană plină, nu un set de bare. O pictogramă gri cu trei bare, etichetată Necunoscut, este o stare diferită — pachetul nu avea nicio măsurătoare SNR, ceea ce nu este același lucru cu a măsura și a găsi că este prea slab.

> ℹ️ **Notă:** Culorile SNR din traseul rutei și din informațiile despre vecini folosesc și ele limitele presetului activ. Textul RSSI are culori separate de intensitate: verde peste −115 dBm, galben peste −120 dBm, portocaliu peste −126 dBm, iar roșu la −126 dBm sau sub.

## Diagnosticarea interferențelor locale

Un RSSI foarte bun împreună cu o evaluare de una sau două bare (Niciuna sau Slabă) indică interferență locală, nu distanță. O sursă de alimentare ieftină, un calculator zgomotos sau un emițător din apropiere pot crea suficient zgomot pentru a acoperi un semnal altfel puternic.

## Unde apar informațiile despre semnal

În aplicație, datele despre semnal apar în mai multe locuri:

- **Lista nodurilor** — o pictogramă cu bare de semnal, afișată doar pentru nodurile auzite direct de nodul dvs. prin LoRa. Un nod atins printr-un releu arată în schimb numărul său de hopuri, deoarece SNR-ul măsurat de nodul dvs. descrie ultimul hop, nu întreaga cale
- **Detaliile nodului** — SNR, RSSI și cuvântul despre calitate din cartela **Detalii** din partea de sus a ecranului
- **Traseul rutei** — calitatea semnalului pe fiecare hop, pentru fiecare nod releu
- **Calitatea semnalului** — datele istorice SNR și RSSI din graficele măsurătorilor

![Intrare în lista nodurilor cu o evaluare de semnal Bun: SNR 12,5 dB, RSSI −42 dBm și pictograma verde a intensității semnalului](../../assets/screenshots/nodes_signal_info.png)

## Subiecte înrudite

- [Noduri](nodes) — unde apar barele de semnal în lista nodurilor
- [Măsurătorile nodului](node-metrics) — istoricul SNR/RSSI și referința calității semnalului pentru fiecare nod
- [Setări — Dispozitiv și utilizator](settings-radio-user) — presetele modemului și limitele lor SNR
