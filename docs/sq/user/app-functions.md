---
title: Funksionet e aplikacionit
parent: Udhëzuesi i përdoruesit
nav_order: 19
last_updated: 2026-10-21
description: Expose mesh capabilities to the Android system and on-device AI assistants such as Gemini, so they can run mesh workflows without opening the app.
aliases:
  - app-functions
  - system-ai
  - gemini
  - assistant
---

# Funksionet e aplikacionit

Funksionet e aplikacionit i ekspozojnë aftësitë e MT_SW sistemit Android dhe asistentëve të AI-së në pajisje (si Gemini) përmes API-t të Funksioneve të aplikacionit të Android. Kur janë të aktivizuara, një asistent mund të zbulojë dhe nisë për ju punë mesh — për shembull dërgimin e një mesazhi ose kontrollimin e statusit të mesh-it tuaj — pa e hapur aplikacionin. Funksionet e aplikacionit janë të disponueshme **vetëm në versionet Android me stilin Google**.

> ℹ️ **Shënim:** Kjo është e ndarë nga asistenti **Chirpy** brenda aplikacionit. Funksionet e aplikacionit e lejojnë AI-në *e sistemit* të veprojë në mesh-in tuaj; Chirpy është një asistent bisedor brenda vetë aplikacionit MT_SW.

## Aktivizimi i funksioneve të aplikacionit

Funksionet e aplikacionit i kontrolloni nga **Cilësimet → AI e sistemit**. Ekrani ka:

- Një **ndërrues kryesor** me etiketën **"Lejo qasjen e AI"**, me nëntitullin *"Lejo asistentët e AI-së të sistemit (p.sh. Gemini) të zbulojnë dhe përdorin funksionet e mesh-it"*. Kur është i fikur, asnjë funksion nuk ekspozohet te sistemi.
- Një **ndërrues individual për çdo funksion**, që të ekspozoni vetëm aftësitë që doni.

> ⚠️ **E rëndësishme:** Funksionet e aplikacionit dalin të ndezura. Në versionin me stilin Google, ndërruesi kryesor dhe çdo funksion individual, përfshirë **Dërgo mesazh**, fillojnë të aktivizuar — kështu që një asistent mund të lexojë të dhënat tuaja të mesh-it dhe të dërgojë mesazhe në mesh-in tuaj deri sa ta fikni **Lejo qasjen e AI**.

Funksionet janë grupuar në seksionin **Funksionet e shkrimit** (funksione që ndryshojnë diçka ose dërgojnë të dhëna në mesh-in tuaj) dhe seksionin **Funksionet e leximit** (funksione që kthejnë vetëm informacion).

![Ekrani i Funksioneve të aplikacionit me ndërruesin kryesor dhe ata për secilin funksion](../../assets/screenshots/app-functions_settings.png)

Pamja ka **Dërgo mesazh** dhe **Merr mesazhet e fundit** të fikura, për të ilustruar kontrollin për çdo funksion; një instalim i ri shfaq çdo ndërrues të ndezur.

### Funksionet e shkrimit

| Funksioni | Çfarë bën |
|----------|--------------|
| **Dërgo mesazh** | Dërgon një mesazh tekst te një kontakt (mesazh direkt) ose te një kanal. Refuzon tekstin mbi 228 bajt, dhe dërgon më së shumti pesë mesazhe në minutë, prandaj mbajini mesazhet e shkruara nga asistenti të shkurtra. |

### Funksionet e leximit

| Funksioni | Çfarë kthen |
|----------|-----------------|
| **Merr statusin e mesh-it** | Nëse jeni lidhur me një nyje, dhe sa nyje janë në linjë. |
| **Merr listën e nyjeve** | Lista e nyjeve në mesh-in tuaj. |
| **Merr informacionin e kanaleve** | Informacion për kanalet tuaja. |
| **Merr statusin e pajisjes** | Statusi i nyjes suaj të lidhur. |
| **Merr detajet e nyjes** | Informacion i detajuar për një nyje të caktuar. |
| **Merr matjet e mesh-it** | Telemetria dhe matjet nga mesh-i juaj. |
| **Merr mesazhet e fundit** | Mesazhet e fundit nga bisedat tuaja. |
| **Merr përmbledhjen e palexuarve** | Një përmbledhje e mesazheve të palexuara. |

## Privatësia

> 🔒 **Privatësia:** Funksioni **Dërgo mesazh** i lejon një asistenti të dërgojë mesazhe në mesh-in tuaj në emrin tuaj, dhe funksionet e leximit ia ekspozojnë të dhënat e nyjeve, mesazheve dhe matjeve. Meqenëse të gjitha fillojnë të aktivizuara, zgjedhja që bëni këtu është ajo që fikni, jo ajo që ndezni. Çdo funksion ka ndërruesin e vet, dhe **Lejo qasjen e AI** i fik të gjitha njëherësh.

## Tema të lidhura

- [Mesazhet dhe kanalet](messages-and-channels) — dërgimi i mesazheve drejtpërdrejt në aplikacion
- [Nyjet](nodes) — lista e nyjeve nga e cila lexojnë funksionet e leximit
- [Matjet e nyjes](node-metrics) — telemetria pas "Merr matjet e mesh-it"
