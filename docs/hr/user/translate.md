---
title: Prevođenje aplikacije
parent: Korisnički priručnik
nav_order: 17
last_updated: 2026-10-21
description: How the app and its documentation are translated via Crowdin, and guidelines for contributing translations.
aliases:
  - translate
  - crowdin
  - localization
---

# Prevođenje aplikacije

Aplikacija i njezina dokumentacija u aplikaciji prevode se na Crowdinu — ova stranica pokazuje kako sudjelovati. Aplikacija koristi [Crowdin](https://crowdin.com/) za upravljanje prijevodima zajednice, i za korisničko sučelje i za dokumentaciju u aplikaciji.

## Što se prevodi

| Izvor | Mjesto izvora | Napomene |
|---|---|---|
| Tekstovi sučelja | `core/resources/composeResources/values/strings.xml` | Gumbi, oznake, poruke i sav tekst vidljiv korisniku |
| Nazivi postavki | `core/resources/composeResources/values/schema_strings.xml` | Nazivi i opisi postavki čvora, generirani iz mesh protobufa |
| Stranice korisničkog vodiča | `docs/en/user/*.md` | Dokumentacija u aplikaciji prikazana u Pomoći i dokumentaciji |
| Fastlane metapodaci | `fastlane/metadata/android/en-US/` | Naslov, opis i bilješke o izdanju na Google Play popisu |

> ℹ️ **Napomena:** Stranice vodiča za razvojne programere su samo na engleskom. Dokumentacija usmjerena na kod za suradnike se ne prevodi.

## Kako sudjelovati

1. **Posjetite Crowdin projekt.** Otvorite [Crowdin projekt izvorne aplikacije](https://crowdin.com/project/meshtastic-android) i prijavite se ili otvorite besplatan račun.
2. **Odaberite jezik.** Odaberite postojeći jezik ili zatražite novi otvaranjem prijave u izvornom projektu na [GitHubu](https://github.com/meshtastic/Meshtastic-Android/issues/new) (prijevodi se vode u projektu izvorne aplikacije; za stvari o samom MT_SW prijavite nama: Postavke → Prijavi grešku ili ideju).
3. **Prevedite tekstove.** Crowdin lijevo prikazuje engleski izvornik, a vaš prijevod desno. Prevedite svaki tekst i spremite.
4. **Pregledajte kontekst.** Mnogi tekstovi imaju snimke zaslona ili komentare s kontekstom — provjerite ih da razumijete gdje se tekst pojavljuje u aplikaciji. Zakazani posao preuzima prijevode s Crowdina i otvara zahtjev za spajanje; prijevodi se isporučuju kad ih održavatelj spoji i izađe novo izdanje.

> 💡 **Savjet:** Držite prijevode kratkima. Tekstovi sučelja često se pojavljuju u gumbima, oznakama ili uskim stupcima. Ako je prijevod znatno duži od engleskog izvornika, po mogućnosti ga skratite tako da značenje ostane jasno.

## Dodavanje novog jezika

Ako vašeg jezika nema na Crowdinu:

1. Otvorite prijavu u izvornom projektu na [GitHubu](https://github.com/meshtastic/Meshtastic-Android/issues/new) i zatražite novi jezik.
2. Održavatelj dodaje jezik u Crowdin projekt.
3. Kad je dodan, možete početi prevoditi. Aplikacija nudi svaki jezik koji ima mapu s tekstovima, pa prva sinkronizacija koja donese vaš jezik dodaje ga u aplikaciju.

## Kako su prijevodi organizirani

Aplikacija na Androidu koristi **Compose Multiplatform resurse** za sve tekstove vidljive korisniku:

```text
core/resources/composeResources/
├── values/              ← English (default)
│   └── strings.xml
├── values-de/           ← German
│   └── strings.xml
├── values-fr/           ← French
│   └── strings.xml
└── ...
```

Dokumentacija u aplikaciji slijedi sličan obrazac pod `docs/`:

```text
docs/
├── en/user/             ← English source (default)
│   ├── onboarding.md
│   └── ...
├── fr/user/             ← French
│   ├── onboarding.md
│   └── ...
├── de/user/             ← German
│   └── ...
└── ...
```

Tekstovi aplikacije i stranice dokumentacije koriste ista oznake jezika, pa `values-de` i `docs/de` sadrže isti jezik. Većina su same jezične oznake, koje pokrivaju sve regije tog jezika. Nekoliko ih navodi regiju ili pismo gdje jezik to zahtijeva: `pt-rBR` (portugalski, Brazil), `zh-rTW` (kineski, tradicionalni, gdje je obični `zh` pojednostavljeni), i `b+sr+Latn` za srpski latinicom, gdje je obični `sr` ćirilica. Tekstovi aplikacije na srpskoj latinici za sada su na čekanju; njezine stranice dokumentacije prevode se uobičajeno. Norveški bokmål je `nb`.

Aplikacija prati jezik vašeg telefona, osim ako ne odaberete jezik pod **Jezik** u postavkama aplikacije.

Stranica koja dolazi s Crowdina u aplikaciji je označena s **Prevela zajednica** ispod naslova. Ako stranica nema Crowdin prijevod za vaš jezik, Android verzija s Google uslugama strojno prevodi engleski izvornik u letu i označava je s **Automatski preveden**; verzije FOSS i za računalo prikazuju englesku stranicu. Vaš Crowdin prijevod zamjenjuje strojni čim stigne.

## Smjernice za prevođenje

- **Ne prevodite** tehničke pojmove kao što su "LoRa", "MQTT", "BLE", "TAK", "SNR" ili "RSSI" — to su opći pojmovi.
- **Sačuvajte zamjenska mjesta.** Tekstovi poput `%1$s` ili `%d` popunjavaju se tijekom rada. Nemojte ih uklanjati niti mijenjati redoslijed osim ako to gramatika vašeg jezika zahtijeva.
- **Držite ton.** Aplikacija koristi prijateljski, izravan glas. Izbjegavajte pretjerano formalan jezik.
- **Testirajte ako možete.** Promijenite jezik telefona i otvorite aplikaciju da vidite kako prijevodi izgledaju u kontekstu.

## Pitanja?

Ako imate pitanja o kontekstu nekog teksta ili trebate pomoć za početak, otvorite raspravu na stranici [GitHub Discussions izvornog projekta](https://github.com/orgs/meshtastic/discussions).

Hvala što pomažete širiti doseg MT_SW.

## Srodne teme

- [Jedinice i lokalizacija](units-and-locale) — kako aplikacija bira format brojeva, datuma i jedinica za vašu regiju
- [Pomoć i dokumentacija](help-and-docs) — preglednik dokumentacije u aplikaciji u koji se ove stranice objavljuju
- [Početak rada](onboarding) — mjesto gdje novi korisnik prvi put susreće prevedene tekstove
