---
title: Traduir l'aplicació
parent: Guia d'usuari
nav_order: 17
last_updated: 2026-10-21
description: How the app and its documentation are translated via Crowdin, and guidelines for contributing translations.
aliases:
  - translate
  - crowdin
  - localization
---

# Traduir l'aplicació

L'aplicació i la seva documentació integrada es tradueixen a Crowdin — aquesta pàgina explica com contribuir-hi. L'aplicació fa servir [Crowdin](https://crowdin.com/) per gestionar les traduccions de la comunitat, tant de la interfície com de la documentació integrada.

## Què es tradueix

| Recurs | Ubicació del text original | Notes |
|---|---|---|
| Textos de la interfície | `core/resources/composeResources/values/strings.xml` | Botons, etiquetes, missatges i tot el text visible per a l'usuari |
| Noms dels ajustos | `core/resources/composeResources/values/schema_strings.xml` | Noms i descripcions dels ajustos del node, generats a partir dels protobufs de la malla |
| Pàgines de la guia d'usuari | `docs/en/user/*.md` | Documentació integrada que es mostra a Ajuda i documentació |
| Metadades de Fastlane | `fastlane/metadata/android/en-US/` | Títol, descripció i novetats de la fitxa de Google Play |

> ℹ️ **Nota:** Les pàgines de la guia per a desenvolupadors només són en anglès. La documentació tècnica dirigida als col·laboradors no es tradueix.

## Com contribuir

1. **Visiteu el projecte de Crowdin.** Obriu el [projecte de Crowdin de l'aplicació original](https://crowdin.com/project/meshtastic-android) i inicieu sessió o creeu un compte gratuït.
2. **Trieu el vostre idioma.** Seleccioneu un idioma existent o demaneu-ne un de nou obrint una incidència al projecte original a [GitHub](https://github.com/meshtastic/Meshtastic-Android/issues/new) (les traduccions es fan al projecte de l'aplicació original; per a temes de MT_SW mateix, informeu-los a nosaltres: Configuració → Informa d'un error o una idea).
3. **Traduïu els textos.** Crowdin mostra el text original en anglès a l'esquerra i la vostra traducció a la dreta. Traduïu cada text i deseu-lo.
4. **Reviseu el context.** Molts textos inclouen captures de pantalla o comentaris de context — comproveu-los per entendre on apareix el text a l'aplicació. Una tasca programada recull les traduccions de Crowdin i obre una sol·licitud de canvi; arriben a l'aplicació quan un responsable l'aprova i surt una compilació nova.

> 💡 **Consell:** Manteniu les traduccions curtes. Els textos de la interfície sovint apareixen en botons, etiquetes o columnes estretes. Si una traducció és molt més llarga que l'original en anglès, considereu abreujar-la sempre que el significat es mantingui clar.

## Afegir un idioma nou

Si el vostre idioma no és a Crowdin:

1. Obriu una incidència al projecte original a [GitHub](https://github.com/meshtastic/Meshtastic-Android/issues/new) per demanar la nova configuració regional.
2. Un responsable afegeix l'idioma al projecte de Crowdin.
3. Un cop afegit, podeu començar a traduir. L'aplicació ofereix tots els idiomes que tenen una carpeta de textos, així que la primera sincronització que n'incorpori el vostre l'afegeix a l'aplicació.

## Com s'organitzen les traduccions

L'aplicació Android fa servir **recursos de Compose Multiplatform** per a tots els textos visibles per a l'usuari:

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

La documentació integrada segueix un patró semblant sota `docs/`:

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

Els textos de l'aplicació i les pàgines de documentació fan servir els mateixos noms de configuració regional, així que `values-de` i `docs/de` contenen el mateix idioma. La majoria són només un codi d'idioma, que cobreix totes les regions d'aquell idioma. Alguns indiquen una regió o un sistema d'escriptura quan l'idioma ho necessita: `pt-rBR` (portuguès del Brasil), `zh-rTW` (xinès tradicional, mentre que `zh` simple és el simplificat), i `b+sr+Latn` per al serbi en alfabet llatí, mentre que `sr` simple és ciríl·lic. Els textos de l'aplicació en serbi llatí estan en pausa de moment; les seves pàgines de documentació es tradueixen com de costum. El noruec bokmål és `nb`.

L'aplicació segueix l'idioma del vostre telèfon tret que n'escolliu un a **Idioma** a la configuració de l'aplicació.

Una pàgina que ve de Crowdin es marca amb **Traduït per la comunitat** sota el títol a l'aplicació. Si una pàgina no té traducció de Crowdin per al vostre idioma, la versió Android de Google la tradueix automàticament al moment a partir de l'original en anglès i la marca com a **Traduït automàticament**; les versions FOSS i d'escriptori mostren la pàgina en anglès. La vostra traducció de Crowdin substitueix la automàtica tan bon punt arriba.

## Pautes de traducció

- **No traduïu** termes tècnics com «LoRa», «MQTT», «BLE», «TAK», «SNR» o «RSSI» — són universals.
- **Mantingueu intactes els marcadors de posició.** Textos com `%1$s` o `%d` s'omplen durant l'execució. No els elimineu ni els reordeneu tret que la gramàtica del vostre idioma ho requereixi.
- **Adeqüeu el to.** L'aplicació fa servir un to amable i directe. Eviteu un llenguatge massa formal.
- **Proveu-ho si és possible.** Canvieu l'idioma del telèfon i obriu l'aplicació per veure com es veuen les traduccions en context.

## Algun dubte?

Si teniu dubtes sobre el context d'un text concret o necessiteu ajuda per començar, obriu una discussió a la pàgina de [Discussions de GitHub](https://github.com/orgs/meshtastic/discussions) del projecte original.

Gràcies per ajudar a estendre l'abast de MT_SW.

## Temes relacionats

- [Unitats i idioma](units-and-locale) — com l'aplicació tria els formats de nombre, data i unitats per a la vostra regió
- [Ajuda i documentació de l'aplicació](help-and-docs) — el navegador de documentació integrat on es publiquen aquestes pàgines
- [Primers passos](onboarding) — on un usuari nou troba per primera vegada els textos traduïts
