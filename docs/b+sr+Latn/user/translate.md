---
title: Prevođenje aplikacije
parent: Uputstvo za korisnika
nav_order: 17
last_updated: 2026-10-21
description: How the app and its documentation are translated via Crowdin, and guidelines for contributing translations.
aliases:
  - translate
  - crowdin
  - localization
---

# Prevođenje aplikacije

Aplikacija i njena dokumentacija u aplikaciji prevode se na Crowdin-u — ova stranica pokazuje kako da doprinesete prevodima. Aplikacija koristi [Crowdin](https://crowdin.com/) za upravljanje prevodima zajednice za korisnički interfejs i dokumentaciju u aplikaciji.

## Šta se prevodi

| Resurs | Mesto izvora | Napomene |
|---|---|---|
| Tekstovi interfejsa | `core/resources/composeResources/values/strings.xml` | Dugmad, oznake, poruke i sav tekst vidljiv korisnicima |
| Nazivi podešavanja | `core/resources/composeResources/values/schema_strings.xml` | Nazivi i opisi podešavanja čvora, generisani iz mesh protobuf-a |
| Stranice uputstva za korisnike | `docs/en/user/*.md` | Dokumentacija u aplikaciji prikazana u Pomoći i dokumentaciji |
| Fastlane metapodaci | `fastlane/metadata/android/en-US/` | Naslov, opis i spisak promena za Google Play oglas |

> ℹ️ **Napomena:** Stranice vodiča za programere su samo na engleskom. Dokumentacija za programere koja je namenjena saradnicima se ne prevodi.

## Kako da doprinesete

1. **Posetite Crowdin projekat.** Otvorite [Crowdin projekat originalne aplikacije](https://crowdin.com/project/meshtastic-android) i prijavite se ili napravite besplatan nalog.
2. **Izaberite svoj jezik.** Izaberite postojeći jezik ili zatražite novi otvaranjem problema u originalnom projektu na [GitHub-u](https://github.com/meshtastic/Meshtastic-Android/issues/new) (prevodi se rade u projektu originalne aplikacije; za stvari o samom MT_SW-u prijavite nam: Podešavanja → Prijavi grešku ili ideju).
3. **Prevod tekstova.** Crowdin prikazuje engleski izvor s leve strane i vaš prevod s desne. Prevecite svaki tekst i sačuvajte.
4. **Proverite kontekst.** Mnogi tekstovi imaju snimke ekrana ili komentare o kontekstu — proverite ih da shvatite gde se tekst pojavljuje u aplikaciji. Zakazani posao preuzima prevode sa Crowdin-a i otvara zahtev za spajanje; oni se objavljuju kada održavalac to spoji i izađe nova izgradnja.

> 💡 **Savet:** Držite prevode kratkim. Tekstovi interfejsa često se pojavljuju u dugmadima, čipovima ili uskim kolonama. Ako je prevod znatno duži od engleskog originala, razmislite o skraćivanju tamo gde značenje ostaje jasno.

## Dodavanje novog jezika

Ako vašeg jezika nema na Crowdin-u:

1. Otvorite problem u originalnom projektu na [GitHub-u](https://github.com/meshtastic/Meshtastic-Android/issues/new) tražeći novu lokalizaciju.
2. Održavalac dodaje jezik u Crowdin projekat.
3. Kada je dodat, možete početi da prevodite. Aplikacija nudi svaki jezik koji ima fasciklu sa tekstovima, pa prva sinhronizacija koja donese vaš jezik dodaje ga u aplikaciju.

## Kako su prevodi organizovani

Android aplikacija za sve tekstove vidljive korisnicima koristi **Compose Multiplatform resurse**:

```text
core/resources/composeResources/
├── values/              ← engleski (podrazumevano)
│   └── strings.xml
├── values-de/           ← nemački
│   └── strings.xml
├── values-fr/           ← francuski
│   └── strings.xml
└── ...
```

Dokumentacija u aplikaciji prati sličan obrazac pod `docs/`:

```text
docs/
├── en/user/             ← engleski izvor (podrazumevano)
│   ├── onboarding.md
│   └── ...
├── fr/user/             ← francuski
│   ├── onboarding.md
│   └── ...
├── de/user/             ← nemački
│   └── ...
└── ...
```

Tekstovi aplikacije i stranice dokumentacije koriste iste nazive lokala, pa `values-de` i `docs/de` sadrže isti jezik. Većina su goli kodovi jezika, koji pokrivaju sve regije tog jezika. Neki nazivaju region ili pismo tamo gde jezik to zahteva: `pt-rBR` (portugalski, Brazil), `zh-rTW` (kineski, tradicionalni, gde je obični `zh` pojednostavljeni), i `b+sr+Latn` za srpski na latinici, gde je obični `sr` ćirilica. Tekstovi aplikacije na srpskoj latinici su za sada na čekanju; njene stranice dokumentacije se prevode kao i obično. Norveški bukmol je `nb`.

Aplikacija prati jezik vašeg telefona, osim ako izaberete drugi pod **Jezik** u podešavanjima aplikacije.

Stranica koja dolazi sa Crowdin-a je pod naslovom označena sa **Prevod zajednice**. Ako stranica nema Crowdin prevod za vaš jezik, Google verzija za Android mašinski prevodi engleski izvor na letu i označava ga sa **Automatski prevod**; FOSS i verzije za računar prikazuju englesku stranicu. Vaš Crowdin prevod zamenjuje mašinski čim se pojavi.

## Smernice za prevod

- **Ne prevodite** tehničke nazive kao što su „LoRa“, „MQTT“, „BLE“, „TAK“, „SNR“ ili „RSSI“ — oni su opšti.
- **Očuvajte popunjivače.** Tekstovi kao što su `%1$s` ili `%d` popunjavaju se u vreme rada. Ne uklanjajte ih niti menjajte redosled osim ako gramatika vašeg jezika to zahteva.
- **Prilagodite ton.** Aplikacija koristi prijatan, direktan glas. Izbegavajte preterano formalan jezik.
- **Isprobajte ako možete.** Promenite jezik telefona i otvorite aplikaciju da vidite kako prevodi izgledaju u kontekstu.

## Pitanja?

Ako imate pitanja o kontekstu određenog teksta ili vam treba pomoć da počnete, otvorite diskusiju na stranici [GitHub diskusija originalnog projekta](https://github.com/orgs/meshtastic/discussions).

Hvala vam što pomažete da MT_SW stigne do više ljudi.

## Povezane teme

- [Jedinice i lokalna podešavanja](units-and-locale) — kako aplikacija bira formate broja, datuma i jedinica za vaš region
- [Pomoć i dokumentacija](help-and-docs) — pregledač dokumentacije u aplikaciji u koji se ove stranice objavljuju
- [Prvi koraci](onboarding) — mesto gde novi korisnik prvi put susreće prevedene tekstove
