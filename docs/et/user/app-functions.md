---
title: Rakenduse funktsioonid
parent: Kasutusjuhend
nav_order: 19
last_updated: 2026-10-21
description: Expose mesh capabilities to the Android system and on-device AI assistants such as Gemini, so they can run mesh workflows without opening the app.
aliases:
  - app-functions
  - system-ai
  - gemini
  - assistant
---

# Rakenduse funktsioonid

Rakenduse funktsioonid avavad MT_SW võimalused Androidi süsteemile ja seadmesisestele tehisintellekti assistentidele (näiteks Gemini) Androidi App Functions API kaudu. Kui need on sisse lülitatud, saab assistent sinu eest leida mesh-i tegevused ja neid käivitada — näiteks sõnumi saata või mesh-i olekut kontrollida — ilma et sa rakendust avaksid. Rakenduse funktsioonid on saadaval **ainult Google-versiooni Androidi ehitustes**.

> ℹ️ **Märkus:** See on eraldi rakendusesisesest assistendist **Chirpy**. Rakenduse funktsioonid lubavad *süsteemi* tehisintellekti assistendil tegutseda sinu mesh-is; Chirpy on vestlev assistent MT_SW rakenduse sees.

## Rakenduse funktsioonide sisselülitamine

Rakenduse funktsioone juhid menüüst **Seaded → Süsteemi tehisintellekt**. Ekraanil on:

- **Peamine lüliti** nimega **"Luba tehisintellekti juurdepääs"** koos alapealkirjaga *"Luba süsteemi tehisintellekti assistentidel (nt Gemini) leida ja kasutada mesh-i funktsioone"*. Kui see on väljas, ei ole ükski funktsioon süsteemile nähtav.
- **Iga funktsiooni oma lüliti**, nii et saad avada ainult need võimalused, mida soovid.

> ⚠️ **Oluline:** Rakenduse funktsioonid on tarnimisel sisse lülitatud. Google-versioonis on peamine lüliti ja iga funktsioon, sealhulgas **Saada sõnum**, algselt sisse lülitatud — nii et assistent saab lugeda sinu mesh-i andmeid ja saata sõnumeid sinu mesh-i, kuni lülitad **Luba tehisintellekti juurdepääs** välja.

Funktsioonid on jaotatud rühmadesse **Kirjutusfunktsioonid** (funktsioonid, mis muudavad midagi või saadavad andmeid sinu mesh-i) ja **Lugemisfunktsioonid** (funktsioonid, mis ainult tagastavad teavet).

![Rakenduse funktsioonide ekraan peamise lüliti ja funktsioonide lülititega](../../assets/screenshots/app-functions_settings.png)

Ekraanipildil on **Saada sõnum** ja **Hangi hiljutised sõnumid** väljas, et näidata funktsioonide eraldi juhtimist; värske paigaldus näitab kõiki lüliteid sisselülitatuna.

### Kirjutusfunktsioonid

| Funktsioon | Mida see teeb |
|----------|--------------|
| **Saada sõnum** | Saadab tekstisõnumi kontaktile (otsesõnum) või kanalile. Keeldub üle 228 baidi pikkusest tekstist ja saadab kõige rohkem viis sõnumit minutis, seega hoia assistendi koostatud sõnumid lühikesed. |

### Lugemisfunktsioonid

| Funktsioon | Mida see tagastab |
|----------|-----------------|
| **Hangi mesh-i olek** | Kas oled sõlmega ühendatud ja mitu sõlme on võrgus. |
| **Hangi sõlmede loend** | Sinu mesh-i sõlmede loend. |
| **Hangi kanali teave** | Teave sinu kanalite kohta. |
| **Hangi seadme olek** | Ühendatud sõlme olek. |
| **Hangi sõlme üksikasjad** | Üksikasjalik teave konkreetse sõlme kohta. |
| **Hangi mesh-i mõõdikud** | Telemeetria ja mõõdikud sinu mesh-ist. |
| **Hangi hiljutised sõnumid** | Hiljutised sõnumid sinu vestlustest. |
| **Hangi lugemata kokkuvõte** | Kokkuvõte lugemata sõnumitest. |

## Privaatsus

> 🔒 **Privaatsus:** Funktsioon **Saada sõnum** lubab assistendil saata sinu nimel sõnumeid sinu mesh-i ning lugemisfunktsioonid avavad sellele sõlmede, sõnumite ja mõõdikute andmed. Kuna kõik on algselt sisse lülitatud, on siin tehtav valik see, mida välja lülitada, mitte see, mida sisse lülitada. Igal funktsioonil on oma lüliti ja **Luba tehisintellekti juurdepääs** lülitab need kõik korraga välja.

## Seotud teemad

- [Sõnumid ja kanalid](messages-and-channels) — sõnumite saatmine otse rakenduses
- [Sõlmed](nodes) — sõlmede loend, millest lugemisfunktsioonid andmeid võtavad
- [Sõlme mõõdikud](node-metrics) — telemeetria, mille põhjal töötab Hangi mesh-i mõõdikud
