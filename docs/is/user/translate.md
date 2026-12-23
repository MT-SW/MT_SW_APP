---
title: Þýddu forritið
parent: Notendahandbók
nav_order: 17
last_updated: 2026-10-21
description: Hvernig forritið og skjölin þess eru þýdd á Crowdin, og leiðbeiningar um að leggja til þýðingar.
aliases:
  - translate
  - crowdin
  - localization
---

# Þýddu forritið

Forritið og skjölin í því eru þýdd á Crowdin — þessi síða sýnir hvernig þú leggur til þýðingar. Forritið notar [Crowdin](https://crowdin.com/) til að halda utan um þýðingar frá samfélaginu bæði á notendaviðmótinu og skjölunum í forritinu.

## Hvað er þýtt

| Gagnaskrá | Staðsetning frumkóða | Athugasemdir |
|---|---|---|
| Textar notendaviðmóts | `core/resources/composeResources/values/strings.xml` | Hnappar, merkimiðar, skilaboð og allur texti sem notandinn sér |
| Heiti stillinga | `core/resources/composeResources/values/schema_strings.xml` | Heiti og lýsingar á stillingum hnútsins, búið til úr mesh-protobuf-skilgreiningunum |
| Síður notendahandbókar | `docs/en/user/*.md` | Skjöl í forritinu sem birtast í Hjálp og skjölum |
| Lýsigögn Fastlane | `fastlane/metadata/android/en-US/` | Titill, lýsing og breytingaskrár á Google Play-skráningunni |

> ℹ️ **Athugasemd:** Síður þróunarhandbókarinnar eru aðeins á ensku. Skjöl sem eru fyrst og fremst fyrir þá sem leggja til í kóðanum eru ekki þýdd.

## Hvernig þú leggur til

1. **Farðu á Crowdin-verkefnið.** Opnaðu [Crowdin-verkefni upprunalega forritsins](https://crowdin.com/project/meshtastic-android) og skráðu þig inn eða stofnaðu ókeypis aðgang.
2. **Veldu tungumálið þitt.** Veldu tungumál sem er þegar til, eða biddu um nýtt með því að opna mál í upprunalega verkefninu á [GitHub](https://github.com/meshtastic/Meshtastic-Android/issues/new) (þýðingar fara fram í verkefni upprunalega forritsins; fyrir atriði sem snerta MT_SW sjálft, tilkynntu okkur: Stillingar → Tilkynna villu eða hugmynd).
3. **Þýddu textana.** Crowdin sýnir enska frumtextann vinstra megin og þína þýðingu hægra megin. Þýddu hvern texta og vistaðu.
4. **Skoðaðu samhengið.** Margir textar fylgja með skjámyndum eða athugasemdum um samhengi — athugaðu þetta til að skilja hvar textinn birtist í forritinu. Áætlað verk sækir þýðingar af Crowdin og opnar beiðni um sameiningu; þær fara út þegar umsjónarmaður samþykkir hana og ný útgáfa kemur út.

> 💡 **Ábending:** Hafðu þýðingar stuttar. Textar notendaviðmótsins birtast oft í hnöppum, flísum eða þröngum dálkum. Ef þýðing er verulega lengri en enski frumtextinn, styttu hana þar sem merkingin helst skýr.

## Að bæta við nýju tungumáli

Ef tungumálið þitt er ekki á Crowdin:

1. Opnaðu mál í upprunalega verkefninu á [GitHub](https://github.com/meshtastic/Meshtastic-Android/issues/new) og biddu um nýja tungumálið.
2. Umsjónarmaður bætir tungumálinu við Crowdin-verkefnið.
3. Þegar það er komið geturðu byrjað að þýða. Forritið býður öll tungumál sem hafa strengjamöppu, svo fyrsta samstilling sem sækir þitt tungumál bætir því við forritið.

## Hvernig þýðingarnar eru skipulagðar

Android-forritið notar **Compose Multiplatform-gögn** fyrir alla texta sem notandinn sér:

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

Skjöl í forritinu fylgja svipuðu mynstri undir `docs/`:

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

Textar forritsins og skjalasíður nota sömu tungumálaheiti, svo `values-de` og `docs/de` halda sama tungumáli. Flest eru hreint tungumálskóði, sem nær yfir öll svæði þess tungumáls. Fá tilgreina svæði eða skrift þar sem tungumálið þarfnast þess: `pt-rBR` (portúgalska, Brasilía), `zh-rTW` (kínverska, hefðbundin, þar sem venjulegt `zh` er einfölduð) og `b+sr+Latn` fyrir serbnesku með latnesku letri, þar sem venjulegt `sr` er kýrillískt. Serbnesku latnesku textar forritsins eru í bið í bili; skjalasíðurnar eru þýddar eins og venjulega. Norska bókmál er `nb`.

Forritið fylgir tungumáli símans þíns nema þú veljir annað undir **Tungumál** í stillingum forritsins.

Síða sem kemur frá Crowdin er merkt **Þýtt af samfélaginu** undir titlinum í forritinu. Ef síða er ekki þýdd á Crowdin á þínu tungumáli, þýðir útgáfan fyrir Android frá Google enska frumtextann sjálfkrafa á fluginu og merkir hann **Sjálfvirk þýðing** í staðinn; FOSS- og tölvuútgáfur sýna enska síðuna. Þýðingin þín frá Crowdin kemur í stað vélþýðingarinnar um leið og hún berst.

## Leiðbeiningar um þýðingar

- **Ekki þýða** tæknileg hugtök eins og „LoRa“, „MQTT“, „BLE“, „TAK“, „SNR“ eða „RSSI“ — þau eru alþjóðleg.
- **Haltu staðgengjum óbreyttum.** Strengir eins og `%1$s` eða `%d` eru fylltir inn við keyrslu. Ekki fjarlægja þá eða raða þeim upp á nýtt nema málfræði tungumálsins krefjist þess.
- **Haltu sama tóni.** Forritið notar vinalega og beina rödd. Forðastu of formlegt mál.
- **Prófaðu ef mögulegt.** Skiptu um tungumál símans og opnaðu forritið til að sjá hvernig þýðingarnar líta út í samhengi.

## Spurningar?

Ef þú hefur spurningar um samhengi tiltekins texta eða þarft aðstoð við að byrja, opnaðu umræðu á síðu [GitHub-umræðna](https://github.com/orgs/meshtastic/discussions) upprunalega verkefnisins.

Takk fyrir að hjálpa til við að auka útbreiðslu MT_SW.

## Tengd efni

- [Einingar og staðfærsla](units-and-locale) — hvernig forritið velur tölu-, dagsetningar- og einingasnið fyrir þitt svæði
- [Hjálp og skjöl](help-and-docs) — skjávafrinn í forritinu sem þessar síður eru birtar í
- [Byrjun](onboarding) — þar sem nýr notandi hittir þýddu textana fyrst
