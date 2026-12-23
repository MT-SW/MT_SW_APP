---
title: Rakenduse tõlkimine
parent: Kasutusjuhend
nav_order: 17
last_updated: 2026-10-21
description: How the app and its documentation are translated via Crowdin, and guidelines for contributing translations.
aliases:
  - translate
  - crowdin
  - localization
---

# Rakenduse tõlkimine

Rakendus ja selle sisseehitatud dokumentatsioon tõlgitakse Crowdinis — see leht näitab, kuidas tõlkimisele kaasa aidata. Rakendus kasutab [Crowdin](https://crowdin.com/) platvormi nii kasutajaliidese kui sisseehitatud dokumentatsiooni kogukonnatõlgete haldamiseks.

## Mis tõlgitakse

| Ressurss | Allikas | Märkused |
|---|---|---|
| Kasutajaliidese tekstid | `core/resources/composeResources/values/strings.xml` | Nupud, sildid, teated ja kogu kasutajale nähtav tekst |
| Seadete nimed | `core/resources/composeResources/values/schema_strings.xml` | Sõlme seadete nimed ja kirjeldused, genereeritud mesh-i protobuf'idest |
| Kasutusjuhendi lehed | `docs/en/user/*.md` | Sisseehitatud dokumentatsioon, mida kuvatakse Abi ja dokumentatsioonis |
| Fastlane'i metaandmed | `fastlane/metadata/android/en-US/` | Google Play loendi pealkiri, kirjeldus ja muudatuste logid |

> ℹ️ **Märkus:** Arendaja juhendi lehed on ainult inglise keeles. Kaasautoritele mõeldud koodikeskset dokumentatsiooni ei tõlgita.

## Kuidas kaasa aidata

1. **Külasta Crowdini projekti.** Ava [algse rakenduse Crowdini projekt](https://crowdin.com/project/meshtastic-android) ja logi sisse või loo tasuta konto.
2. **Vali oma keel.** Vali olemasolev keel või palu uut, avades probleemi algses projektis [GitHubis](https://github.com/meshtastic/Meshtastic-Android/issues/new) (tõlkeid haldab algse rakenduse projekt; MT_SW enda asjade kohta teata meile: Seaded → Teata veast või ideest).
3. **Tõlgi tekstid.** Crowdin näitab vasakul inglisekeelset algteksti ja paremal sinu tõlget. Tõlgi iga tekst ja salvesta.
4. **Vaata kontekst üle.** Paljud tekstid sisaldavad ekraanipilte või kontekstikommentaare — vaata neid, et mõista, kus tekst rakenduses ilmub. Ajastatud töö toob tõlked Crowdinist ja avab pull requesti; need jõuavad väljalaskesse, kui haldaja selle ühendab ja uus ehitus välja läheb.

> 💡 **Nõuanne:** Hoia tõlked lühikesed. Kasutajaliidese tekstid ilmuvad sageli nuppudes, siltides või kitsastes veergudes. Kui tõlge on inglisekeelsest originaalist oluliselt pikem, lühenda seda, kui tähendus jääb selgeks.

## Uue keele lisamine

Kui sinu keelt Crowdinis pole:

1. Ava algses projektis [GitHubis](https://github.com/meshtastic/Meshtastic-Android/issues/new) probleem, mis palub uut lokaati.
2. Haldaja lisab keele Crowdini projekti.
3. Kui keel on lisatud, saad hakata tõlkima. Rakendus pakub iga keelt, millel on tekstikaust, seega esimene sünkroonimine, mis sinu keele toob, lisab selle rakendusse.

## Kuidas tõlked on korraldatud

Androidi rakendus kasutab kõigi kasutajale nähtavate tekstide jaoks **Compose Multiplatformi ressursse**:

```text
core/resources/composeResources/
├── values/              ← inglise (vaikimisi)
│   └── strings.xml
├── values-de/           ← saksa
│   └── strings.xml
├── values-fr/           ← prantsuse
│   └── strings.xml
└── ...
```

Sisseehitatud dokumentatsioon järgib sarnast mustrit kaustas `docs/`:

```text
docs/
├── en/user/             ← inglise algallikas (vaikimisi)
│   ├── onboarding.md
│   └── ...
├── fr/user/             ← prantsuse
│   ├── onboarding.md
│   └── ...
├── de/user/             ← saksa
│   └── ...
└── ...
```

Rakenduse tekstid ja dokumendilehed kasutavad samu lokaadinimesid, seega `values-de` ja `docs/de` hoiavad sama keelt. Enamik on paljas keelekood, mis katab selle keele kõik piirkonnad. Mõned nimetavad piirkonna või kirjasüsteemi, kui keel seda vajab: `pt-rBR` (portugali, Brasiilia), `zh-rTW` (hiina, traditsiooniline; tavaline `zh` on lihtsustatud) ning `b+sr+Latn` serbia ladina kirjas, kui tavaline `sr` on kirillitsa. Serbia ladina kirja rakenduse tekstid on praegu ootel; selle dokumendilehti tõlgitakse tavapäraselt. Norra bokmål on `nb`.

Rakendus järgib sinu telefoni keelt, välja arvatud juhul, kui valid selle rakenduse seadetes jaotises **Keel**.

Crowdinist pärit leht on pealkirja all märgitud **Kogukonna tõlge**. Kui lehel pole sinu keele Crowdini tõlget, tõlgib Google-versiooni Androidi ehitus inglisekeelse algteksti kohapeal masintõlkega ja märgib selle **Automaattõlge**; FOSS- ja töölaua ehitused näitavad inglisekeelset lehte. Sinu Crowdini tõlge asendab masintõlke niipea, kui see jõuab kohale.

## Tõlkimise juhised

- **Ära tõlgi** tehnilisi termineid nagu "LoRa", "MQTT", "BLE", "TAK", "SNR" või "RSSI" — need on üldised.
- **Hoia kohatäiteid puutumatuna.** Sõned nagu `%1$s` või `%d` täidetakse käitusajal. Ära eemalda neid ega muuda nende järjekorda, kui sinu keele grammatika seda ei nõua.
- **Hoia ühtset tooni.** Rakendus kasutab sõbralikku ja otsekohest keelt. Väldi liiga ametlikku väljendust.
- **Testi, kui võimalik.** Vaheta telefoni keelt ja ava rakendus, et näha, kuidas tõlked kontekstis välja näevad.

## Küsimused?

Kui sul on küsimusi konkreetse teksti konteksti kohta või vajad abi alustamisel, ava arutelu algse projekti [GitHubi arutelude](https://github.com/orgs/meshtastic/discussions) lehel.

Aitäh, et aitad MT_SW-d laiemalt tuntuks teha.

## Seotud teemad

- [Ühikud ja keel](units-and-locale) — kuidas rakendus valib sinu piirkonna arvu-, kuupäeva- ja ühikuvormingud
- [Abi ja dokumentatsioon](help-and-docs) — rakendusesisene dokumentide sirvija, kuhu need lehed avaldatakse
- [Alustamine](onboarding) — koht, kus uus kasutaja esimest korda tõlgitud tekstidega kokku puutub
