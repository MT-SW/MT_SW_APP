---
title: Översätt appen
parent: User Guide
nav_order: 17
last_updated: 2026-10-21
description: Hur appen och dess dokumentation översätts via Crowdin, och riktlinjer för att bidra med översättningar.
aliases:
  - translate
  - crowdin
  - localization
---

# Översätt appen

Appen och dess dokumentation i appen översätts på Crowdin. Den här sidan visar hur du bidrar. Appen använder [Crowdin](https://crowdin.com/) för att hantera gemenskapens översättningar av både användargränssnittet och dokumentationen i appen.

## Vad som översätts

| Resurs | Källplats | Anmärkningar |
|---|---|---|
| Textsträngar i gränssnittet | `core/resources/composeResources/values/strings.xml` | Knappar, etiketter, meddelanden och all text som användaren ser |
| Namn på inställningar | `core/resources/composeResources/values/schema_strings.xml` | Namn och beskrivningar av nodens inställningar, genererade från mesh-protobufarna |
| Sidor i användarguiden | `docs/en/user/*.md` | Dokumentation i appen, visas under Hjälp och dokumentation |
| Metadata för Fastlane | `fastlane/metadata/android/en-US/` | Titel, beskrivning och ändringslistor för Google Play-listan |

> ℹ️ **Obs:** Sidorna i utvecklarguiden finns bara på engelska. Kodinriktad dokumentation för bidragsgivare översätts inte.

## Så bidrar du

1. **Besök Crowdin-projektet.** Öppna [det ursprungliga appens Crowdin-projekt](https://crowdin.com/project/meshtastic-android) och logga in eller skapa ett gratis konto.
2. **Välj ditt språk.** Välj ett befintligt språk eller begär ett nytt genom att öppna ett ärende i det ursprungliga projektet på [GitHub](https://github.com/meshtastic/Meshtastic-Android/issues/new). Översättningarna körs i det ursprungliga appens projekt. För sådant som gäller MT_SW själv, rapportera till oss: Inställningar → Rapportera fel eller idé.
3. **Översätt textsträngarna.** Crowdin visar den engelska källtexten till vänster och din översättning till höger. Översätt varje sträng och spara.
4. **Granska sammanhanget.** Många strängar har skärmbilder eller kommentarer om sammanhanget. Kontrollera dessa för att förstå var texten syns i appen. Ett schemalagt jobb hämtar översättningar från Crowdin och öppnar en pull request. De kommer ut när en underhållare har godkänt den och en ny version har släppts.

> 💡 **Tips:** Håll översättningarna korta. Gränssnittstexter syns ofta i knappar, chips eller smala kolumner. Om en översättning är betydligt längre än den engelska originaltexten kan du förkorta den, så länge betydelsen är tydlig.

## Lägga till ett nytt språk

Om ditt språk inte finns på Crowdin:

1. Öppna ett ärende i det ursprungliga projektet på [GitHub](https://github.com/meshtastic/Meshtastic-Android/issues/new) och begär den nya språkversionen.
2. En underhållare lägger till språket i Crowdin-projektet.
3. När språket har lagts till kan du börja översätta. Appen erbjuder alla språk som har en mapp med textsträngar, så den första synkroniseringen som tar med ditt språk lägger till det i appen.

## Så är översättningarna ordnade

Android-appen använder **Compose Multiplatform-resurser** för all text som användaren ser:

```text
core/resources/composeResources/
├── values/              ← engelska (standard)
│   └── strings.xml
├── values-de/           ← tyska
│   └── strings.xml
├── values-fr/           ← franska
│   └── strings.xml
└── ...
```

Dokumentationen i appen följer ett liknande mönster under `docs/`:

```text
docs/
├── en/user/             ← engelsk källtext (standard)
│   ├── onboarding.md
│   └── ...
├── fr/user/             ← franska
│   ├── onboarding.md
│   └── ...
├── de/user/             ← tyska
│   └── ...
└── ...
```

Textsträngarna i appen och sidorna i dokumentationen använder samma språkkoder, så `values-de` och `docs/de` innehåller samma språk. De flesta är en ren språkkod, som täcker alla regioner för språket. Några anger en region eller ett skriftsystem där språket kräver det: `pt-rBR` (portugisiska, Brasilien), `zh-rTW` (kinesiska, traditionell, där vanlig `zh` är förenklad) och `b+sr+Latn` för serbiska med latinsk skrift, där vanlig `sr` är kyrilliska. Serbisk latinsk text i appen är pausad just nu. Dess dokumentationssidor översätts som vanligt. Norsk bokmål är `nb`.

Appen följer telefonens språk om du inte väljer ett under **Språk** i appens inställningar.

En sida som kommer från Crowdin har etiketten **Översatt av gemenskapen** under sin titel i appen. Om en sida saknar Crowdin-översättning för ditt språk, översätter Google-versionen av Android-appen den engelska källtexten automatiskt när sidan öppnas, och etiketten blir **Automatiskt översatt**. FOSS- och skrivbordsversionerna visar den engelska sidan. Din Crowdin-översättning ersätter den maskinöversatta texten så snart den kommer ut.

## Riktlinjer för översättning

- **Översätt inte** tekniska termer som "LoRa", "MQTT", "BLE", "TAK", "SNR" eller "RSSI". De är allmänt använda.
- **Behåll platshållarna.** Strängar som `%1$s` eller `%d` fylls i vid körning. Ta inte bort eller ändra ordningen på dem, om inte språkets grammatik kräver det.
- **Håll tonen.** Appen använder en vänlig och rak ton. Undvik alltför formellt språk.
- **Testa om det går.** Byt språk på telefonen och öppna appen för att se hur översättningarna ser ut i sitt sammanhang.

## Frågor?

Om du har frågor om sammanhanget för en viss sträng eller behöver hjälp att komma igång, öppna en diskussion på det ursprungliga projektets sida [GitHub Discussions](https://github.com/orgs/meshtastic/discussions).

Tack för att du hjälper till att sprida MT_SW längre.

## Relaterade ämnen

- [Enheter och språkinställningar](units-and-locale) — hur appen väljer format för tal, datum och enheter för din region
- [Hjälp och dokumentation](help-and-docs) — dokumentationsläsaren i appen där dessa sidor publiceras
- [Kom igång](onboarding) — där en ny användare först möter de översatta texterna
