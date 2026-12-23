---
title: Funcțiile aplicației
parent: Ghidul utilizatorului
nav_order: 19
last_updated: 2026-10-21
description: Expose mesh capabilities to the Android system and on-device AI assistants such as Gemini, so they can run mesh workflows without opening the app.
aliases:
  - app-functions
  - system-ai
  - gemini
  - assistant
---

# Funcțiile aplicației

Funcțiile aplicației expun capacitățile MT_SW către sistemul Android și către asistenții AI de pe dispozitiv (precum Gemini), prin API-ul App Functions al Android. Când sunt activate, un asistent poate descoperi și declanșa fluxuri de lucru din rețeaua mesh în locul dvs. — de exemplu trimiterea unui mesaj sau verificarea stării rețelei mesh — fără să deschideți aplicația. Funcțiile aplicației sunt disponibile **doar pe versiunile Android de tip Google**.

> ℹ️ **Notă:** Acestea sunt separate de asistentul **Chirpy** din aplicație. Funcțiile aplicației permit asistentului AI al *sistemului* să acționeze asupra rețelei dvs. mesh; Chirpy este un asistent conversațional în interiorul aplicației MT_SW.

## Activarea funcțiilor aplicației

Controlați funcțiile aplicației din **Setări → AI-ul sistemului**. Ecranul conține:

- Un **comutator general** cu eticheta **„Permiteți accesul AI”**, cu subtitlul *„Lăsați asistenții AI ai sistemului (de exemplu Gemini) să descopere și să folosească funcțiile rețelei mesh”*. Când este oprit, nicio funcție nu este expusă sistemului.
- Un **comutator individual pentru fiecare funcție**, ca să expuneți doar capacitățile dorite.

> ⚠️ **Important:** Funcțiile aplicației sunt livrate pornite. Pe versiunea Google, comutatorul general și fiecare funcție individuală, inclusiv **Trimiteți mesaj**, pornesc activate — deci un asistent poate citi datele rețelei dvs. mesh și poate trimite mesaje în rețea până când opriți **Permiteți accesul AI**.

Funcțiile sunt grupate în secțiunea **Funcții de scriere** (funcții care schimbă ceva sau trimit date în rețeaua dvs. mesh) și secțiunea **Funcții de citire** (funcții care doar returnează informații).

![Ecranul Funcțiilor aplicației cu comutatorul general și cele individuale](../../assets/screenshots/app-functions_settings.png)

Captura de ecran are **Trimiteți mesaj** și **Obțineți mesajele recente** oprite, pentru a ilustra controlul individual al fiecărei funcții; la o instalare nouă, toate comutatoarele sunt pornite.

### Funcții de scriere

| Funcție | Ce face |
|----------|--------------|
| **Trimiteți mesaj** | Trimite un mesaj text unui contact (mesaj direct) sau unui canal. Refuză textul de peste 228 de octeți și trimite cel mult cinci mesaje pe minut, deci păstrați scurte mesajele compuse de asistent. |

### Funcții de citire

| Funcție | Ce returnează |
|----------|-----------------|
| **Obțineți starea rețelei mesh** | Dacă sunteți conectat la un nod și câte noduri sunt online. |
| **Obțineți lista de noduri** | Lista nodurilor din rețeaua dvs. mesh. |
| **Obțineți informații despre canale** | Informații despre canalele dvs. |
| **Obțineți starea dispozitivului** | Starea nodului dvs. conectat. |
| **Obțineți detaliile nodului** | Informații detaliate despre un anumit nod. |
| **Obțineți măsurătorile rețelei mesh** | Telemetria și măsurătorile din rețeaua dvs. mesh. |
| **Obțineți mesajele recente** | Mesajele recente din conversațiile dvs. |
| **Obțineți rezumatul necitite** | Un rezumat al mesajelor necitite. |

## Confidențialitate

> 🔒 **Confidențialitate:** Funcția **Trimiteți mesaj** permite unui asistent să trimită mesaje în rețeaua dvs. mesh în numele dvs., iar funcțiile de citire expun asistentului date despre noduri, mesaje și măsurători. Pentru că toate pornesc activate, alegerea pe care o faceți aici este ce trebuie oprit, nu ce trebuie pornit. Fiecare funcție are propriul comutator, iar **Permiteți accesul AI** le oprește pe toate deodată.

## Subiecte înrudite

- [Mesaje și canale](messages-and-channels) — trimiterea directă a mesajelor în aplicație
- [Noduri](nodes) — lista de noduri din care trag funcțiile de citire
- [Măsurătorile nodului](node-metrics) — telemetria din spatele funcției Obțineți măsurătorile rețelei mesh
