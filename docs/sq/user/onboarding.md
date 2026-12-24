---
title: Si të filloni
parent: Udhëzuesi i përdoruesit
nav_order: 1
last_updated: 2026-12-18
description: Konfigurimi i nisjes së parë — lejet, rrjedha e fillimit dhe hapat e radhës pasi të lidhni nyjën tuaj.
aliases:
  - first-launch
  - setup
  - intro
---

# Si të filloni

Kjo faqe mbulon rrjedhën e nisjes së parë të aplikacionit Android MT_SW, çfarë shërben secila leje dhe si t'i rishikoni më vonë.

## Nisja e parë

Kur hapni aplikacionin për herë të parë, ai ju udhëheq përmes një rrjedhe hyrëse që konfiguron lejet dhe cilësimet thelbësore. Plotësoni çdo hap me radhë ose kaloni — asgjë këtu nuk është një ofertë që vlen vetëm një herë. Çdo leje mund të shqyrtohet dhe të jepet më vonë nga seksioni **Lejet** i **Cilësimeve** brenda aplikacionit.

### Ekrani i mirëseardhjes

Ekrani i mirëseardhjes e prezanton MT_SW me tre rreshta veçorish:

| | |
|---|---|
| **Qëndroni të lidhur kudo** | Komunikoni jashtë rrjetit me miqtë dhe komunitetin tuaj pa shërbim celular. |
| **Krijoni rrjetet tuaja** | Ngrini lehtësisht rrjete mesh private për komunikim të sigurt dhe të besueshëm në zona të largëta. |
| **Gjurmoni dhe ndani vendndodhjet** | Ndani vendndodhjen tuaj në kohë reale dhe mbajeni grupin tuaj të koordinuar me veçoritë e integruara GPS. |

Prekni **Fillo** për të kaluar nëpër rrjedhën e konfigurimit.

![Ekrani i mirëseardhjes](../../assets/screenshots/onboarding_welcome.png)

## Lejet

Aplikacioni kërkon disa leje gjatë konfigurimit. Secila shërben një qëllim të caktuar, dhe disa janë të domosdoshme për funksionimin bazë.

### Leja e Bluetooth

Bluetooth është mënyra kryesore e lidhjes mes telefonit tuaj dhe një nyjeje mesh. Ekrani **Bluetooth** tregon çfarë ju jep kjo leje:
- **Zbulimi** — gjen dhe identifikon pajisjet MT_SW afër jush.
- **Konfigurimi** — menaxhoni pa tel cilësimet dhe kanalet e pajisjes suaj.

Në Android 12 dhe më të ri, Android pyet një herë, për **Pajisjet afër**, dhe ky një leje mbulon si skanimin ashtu edhe lidhjen. Pa të, do t'ju duhet të përdorni lidhje USB ose TCP. Në harduer pa Bluetooth LE, konfigurimi e kalon këtë ekran.

### Leja e vendndodhjes

> ℹ️ **Shënim:** Vendndodhja nuk kërkohet për Bluetooth në Android 12 dhe më të ri. **Android 11 dhe më të vjetër** shfaqin një hap vendndodhjeje, te ekrani i Bluetooth, në vend të dy — ato versione e trajtojnë skanimin Bluetooth si aftësi vendndodhjeje, prandaj aplikacioni kërkon Vendndodhjen në vend të "Pajisjeve afër". Pyetja dy herë do t'ju shtynte drejt pikës ku Android ndalon së shfaquri dialogun fare (refuzimi i dytë në Android 11; kutia "Mos pyet përsëri" në Android 10 dhe më të vjetër). Në **Android 12 dhe më të ri** të dyja janë të ndara: "Pajisjet afër" është deklaruar si `neverForLocation`, dhe refuzimi i Vendndodhjes nuk ju pengon të gjeni ose të lidheni me një nyjë.

MT_SW e përdor gjithashtu vendndodhjen tuaj për:
- Shfaqjen e pozicionit tuaj në hartën e rrjetit mesh
- Llogaritjen e distancave deri te nyjat e tjera
- Ndarjen e koordinatave tuaja GPS me anëtarët e tjerë të rrjetit (nëse aktivizohet)

Në Android 12 dhe më të ri, zgjidhni **Të saktë** për të ndarë pozicionin tuaj me rrjetin: një leje e përafërt ju shfaq prapë në hartë, por ndarja e pozicionit kërkon vendndodhje të saktë.

Jepni **"Ndërsa përdorni aplikacionin"**. Aplikacioni nuk kërkon vendndodhje në sfond — `ACCESS_BACKGROUND_LOCATION` nuk është në manifestin e tij — kështu që Android nuk ofron opsionin "Gjithmonë", dhe përditësimet e pozicionit ndodhin ndërsa aplikacioni është në plan të parë ose po punon me shërbimin e tij në plan të parë.

Refuzimi e lë pjesën tjetër të aplikacionit të punojë: në Android 12 dhe më të ri, Bluetooth nuk preket dhe vetëm pozicioni në hartë dhe ndarja e pozicionit çaktivizohen. Në Android 11 dhe më të vjetër, skanimi Bluetooth ndalon gjithashtu, sepse ky është leja nën të cilën Android e kufizon atë — dhe **Shërbimet e vendndodhjes** të sistemit duhet të jenë gjithashtu të ndezura që një skanim të kthejë diçka.

### Leja e njoftimeve

Njoftimet ju njoftojnë për:
- Mesazhet që vijnë nga kanalet dhe mesazhet e drejtpërdrejta
- Nyjat e reja që hyjnë në rrjet
- Bateri të ulët në një nyjë të largët

Preferencat e njoftimeve mund të rregullohen më vonë te cilësimet e sistemit Android — aplikacioni krijon një kanal të veçantë njoftimi për çdo kategori (plus disa të brendshëm, si shërbimi në sfond), kështu që mund t'i aktivizoni ose heshtni një nga një.

### Leja e alarmeve kritike

Alarmet kritike janë njoftime me prioritet të lartë që kalojnë Mos shqetëso — për alarme urgjente të rrjetit mesh dhe mesazhe të ngutshme.

Ky hap nuk është një kërkesë leje gjatë punës. Nuk ka dialog pranimi/refuzimi: butoni hap faqen e cilësimeve të sistemit Android për kanalin **Njoftimet e alarmit** të aplikacionit, ku e ndizni vetë sjelljen e kalimit. Prekni **Konfiguro alarmet kritike** për të hapur atë faqe, ose **Kalo** për të vazhduar — mund ta arrini të njëjtën faqe më vonë nga cilësimet e njoftimeve të Android për MT_SW. Ky hap shfaqet vetëm nëse keni dhënë leje për njoftimet te ekrani i mëparshëm — nëse i kaloni ose i refuzoni, konfigurimi mbaron aty.

### Rishikimi i lejeve më vonë

Seksioni **Lejet** i **Cilësimeve** përmbledh gjendjen e secilës leje gjatë punës. Në Android 12 dhe më të ri lista ka pesë: **Leja për pajisjet afër** (Bluetooth), **Leja e vendndodhjes**, **Njoftimet e aplikacionit**, **Leja e kamerës** (për skanimin e kodeve QR të kanaleve, kontakteve dhe kodeve të lidhjes) dhe **Leja e rrjetit lokal** (për gjetjen dhe arritjen e nyjave në rrjetin tuaj Wi-Fi). Në harduer pa Bluetooth LE rreshti **Leja për pajisjet afër** mungon. Në Android 11 dhe më të vjetër një rresht i vetëm **Leja e vendndodhjes** mbulon Bluetooth dhe vendndodhjen, kështu që janë katër. Dy të fundit nuk kërkohen kurrë gjatë konfigurimit, por vetëm kur një veçori i nevojiten për herë të parë.

Seksioni shfaq *Të gjitha të lejuara* kur çdo leje është dhënë, *Asgjë nuk kërkon vëmendjen tuaj* kur disa nuk janë kërkuar ende kurrë, dhe emëron një numër kur një leje është refuzuar — në atë rast zgjerohet vetvetiu. Prekni rreshtin për ta zgjeruar ose mbyllur në çdo kohë:

| Gjendja | Çfarë bën prekja e rreshtit |
|---|---|
| **E lejuar** | Hap faqen e sistemit, që ta shqyrtoni ose ta revokoni |
| **Nuk është kërkuar ende** | E kërkon |
| **E refuzuar — prekni për ta lejuar** | Shpjegon për çfarë shërben leja, pastaj pyet sërish nëse pajtoheni |
| **E bllokuar — prekni për të hapur cilësimet e sistemit** | Android nuk do ta shfaqë më dialogun, ndaj kjo hap faqen ku mund ta ndizni përsëri |
| **Nuk kërkohet në këtë version të Android** | Asgjë — leja nuk ekziston në pajisjen tuaj |
| **Vetëm e përafërt** | Shfaqet te rreshti i vendndodhjes ndërsa ndarja e pozicionit është e ndezur dhe Android jep vetëm vendndodhje të përafërt. Ndarja kërkon vendndodhje të saktë |

Kjo ka rëndësi më së shumti për njoftimet. Nëse i refuzoni gjatë konfigurimit, ky rresht është rruga e kthimit: Android ndalon së shfaquri dialogun pasi ta refuzoni qartë (refuzim i dytë), dhe në atë pikë ky rresht kalon në **E bllokuar** dhe ju dërgon te faqja e cilësimeve të sistemit. Kërkesa për njoftime ekziston vetëm në Android 13 dhe më të ri — në versione më të vjetra njoftimet janë të ndezura si parazgjedhje dhe menaxhohen nga cilësimet e vetë Android.

## Pas konfigurimit

Pasi të jepni lejet, aplikacioni hap ndërfaqen kryesore. Veprimi juaj i parë duhet të jetë lidhja me një nyjë mesh — shih [Lidhjet](connections) për udhëzime të detajuara. Një nyjë që nuk ka ende rajon LoRa hap një konfigurim të udhëzuar herën e parë që e lidhni — shih [Pas lidhjes së parë](connections#pas-lidhjes-së-parë).

> 💡 **Këshillë:** Nëse keni kaluar ndonjë leje gjatë konfigurimit, hapni seksionin **Lejet** të **Cilësimeve** në aplikacion. Çdo leje gjatë punës listohet atje me gjendjen e saj aktuale dhe një rrugë kthimi — përfshirë njoftimet, për të cilat sistemi nuk do t'ju pyesë përsëri vetë.

Veçoritë pyesin edhe sipas kontekstit. Te skeda **Lidhu**, një kartelë mbi listën e pajisjeve shpjegon për çfarë shërben leja e Bluetooth dhe ofron **Jep lejen**; pasi Android të ndalojë së pyeturi, ky buton bëhet **Hap cilësimet**.

## Në Google TV

> Për momentin nuk e publikojmë versionin për televizor.

Aplikacioni instalohet në Google TV dhe punon vetëm me telekomandën. Konfigurimi mbaron pas hapit të Bluetooth. Fokusi shfaqet si unazë, dhe listat e nyjave dhe kontakteve hapen te rreshti i parë; **Mbrapa** nga përmbajtja e një ekrani të kthen te skeda aktive, dhe një **Mbrapa** i dytë të çon në fillim. Në hartë, **Zgjidh** fillon lëvizjen me D-pad, **Zgjidh** përsëri zmadhon, mbajtja e tij zvogëlon, dhe **Mbrapa** del. Te **Kanalet**, çdo kanal ka pranë vetes **Lëviz lart**, **Lëviz poshtë** dhe **Fshi**.

Të reja me rrjetet mesh? [Udhëzuesi për fillim](https://meshtastic.org/docs/getting-started) në meshtastic.org mbulon zgjedhjen e harduerit, konfigurimin fillestar të nyjës dhe konfigurimin tuaj të parë mesh.

## Tema të lidhura

- [Lidhjet](connections) — çiftoni nyjën tuaj të parë
- [Mesazhet dhe kanalet](messages-and-channels) — dërgoni mesazhin tuaj të parë
- [Nyjat](nodes) — shihni kush tjetër është në rrjetin tuaj mesh
- [Harta dhe pikat referuese](map-and-waypoints) — shihni pozicionet e nyjave
- [Cilësimet — Pajisja dhe përdoruesi](settings-radio-user) — konfiguroni nyjën dhe profilin tuaj të përdoruesit
