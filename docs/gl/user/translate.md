---
title: Traducir a aplicación
parent: Guía de usuario
nav_order: 17
last_updated: 2026-10-21
description: How the app and its documentation are translated via Crowdin, and guidelines for contributing translations.
aliases:
  - translate
  - crowdin
  - localization
---

# Traducir a aplicación

A aplicación e a súa documentación integrada tradúcense en Crowdin; esta páxina explica como colaborar. A aplicación usa [Crowdin](https://crowdin.com/) para xestionar as traducións da comunidade tanto da interface como da documentación integrada.

## Que se traduce

| Recurso | Lugar de orixe | Notas |
|---|---|---|
| Textos da interface | `core/resources/composeResources/values/strings.xml` | Botóns, etiquetas, mensaxes e todo o texto visible para o usuario |
| Nomes dos axustes | `core/resources/composeResources/values/schema_strings.xml` | Nomes e descricións dos axustes do nodo, xerados desde os protobufs da malla |
| Páxinas da guía de usuario | `docs/en/user/*.md` | Documentación integrada que se mostra en Axuda e documentación |
| Metadatos de Fastlane | `fastlane/metadata/android/en-US/` | Título, descrición e novidades da ficha de Google Play |

> ℹ️ **Nota:** As páxinas da guía de desenvolvemento só están en inglés. A documentación centrada no código para colaboradores non se traduce.

## Como colaborar

1. **Visita o proxecto de Crowdin.** Abre o [proxecto de Crowdin da aplicación orixinal](https://crowdin.com/project/meshtastic-android), inicia sesión ou crea unha conta gratuíta.
2. **Elixe o teu idioma.** Selecciona un idioma existente ou pide un novo abrindo unha incidencia no proxecto orixinal en [GitHub](https://github.com/meshtastic/Meshtastic-Android/issues/new) (as traducións fanse no proxecto da aplicación orixinal; para cousas de MT_SW en si, infórmaas a nós: Axustes → Informar dun erro ou idea).
3. **Traduce os textos.** Crowdin mostra o texto orixinal en inglés á esquerda e a túa tradución á dereita. Traduce cada texto e gárdao.
4. **Revisa o contexto.** Moitos textos inclúen capturas ou comentarios de contexto: comproba estes para entender onde aparece o texto na aplicación. Unha tarefa programada descarga as traducións de Crowdin e abre unha solicitude de integración; chegan á aplicación cando un mantedor a aproba e sae unha nova versión.

> 💡 **Consello:** Mantén as traducións curtas. Os textos da interface adoitan aparecer en botóns, etiquetas ou columnas estreitas. Se unha tradución é moito máis longa que o orixinal en inglés, considera abreviala sempre que o sentido siga claro.

## Engadir un idioma novo

Se o teu idioma non aparece en Crowdin:

1. Abre unha incidencia no proxecto orixinal en [GitHub](https://github.com/meshtastic/Meshtastic-Android/issues/new) pedindo a nova localización.
2. Un mantedor engade o idioma ao proxecto de Crowdin.
3. Cando estea engadido, podes empezar a traducir. A aplicación ofrece todos os idiomas que teñen cartafol de textos, así que a primeira sincronización que o traia engádeo á aplicación.

## Como se organizan as traducións

A aplicación de Android usa **recursos de Compose Multiplatform** para todos os textos visibles para o usuario:

```text
core/resources/composeResources/
├── values/              ← inglés (predeterminado)
│   └── strings.xml
├── values-de/           ← alemán
│   └── strings.xml
├── values-fr/           ← francés
│   └── strings.xml
└── ...
```

A documentación integrada segue un patrón parecido dentro de `docs/`:

```text
docs/
├── en/user/             ← orixe en inglés (predeterminado)
│   ├── onboarding.md
│   └── ...
├── fr/user/             ← francés
│   ├── onboarding.md
│   └── ...
├── de/user/             ← alemán
│   └── ...
└── ...
```

Os textos da aplicación e as páxinas de documentación usan os mesmos códigos de idioma, así que `values-de` e `docs/de` conteñen o mesmo idioma. A maioría son un código de idioma simple, que cobre todas as rexións dese idioma. Algúns indican unha rexión ou un alfabeto cando o idioma o necesita: `pt-rBR` (portugués do Brasil), `zh-rTW` (chinés tradicional, mentres que `zh` simple é simplificado), e `b+sr+Latn` para o serbio en alfabeto latino, mentres que `sr` simple é cirílico. Os textos da aplicación en serbio latino están en suspenso de momento; as súas páxinas de documentación tradúcense como de costume. O norueguès bokmål é `nb`.

A aplicación segue o idioma do teu teléfono, a non ser que elixas un en **Idioma** nos axustes da aplicación.

Unha páxina que vén de Crowdin aparece con etiqueta **Tradución comunitaria** debaixo do título na aplicación. Se unha páxina non ten tradución en Crowdin para o teu idioma, a versión Google de Android traduce automaticamente o texto en inglés ao vuelo e a etiqueta **Tradución automática**; as versións FOSS e de escritorio mostran a páxina en inglés. A túa tradución de Crowdin substitúe a automática en canto chega.

## Pautas de tradución

- **Non traduzas** termos técnicos como «LoRa», «MQTT», «BLE», «TAK», «SNR» ou «RSSI»: son universais.
- **Mantén intactos os marcadores.** Textos como `%1$s` ou `%d` énchense en tempo de execución. Non os borres nin cambies a orde, a non ser que a gramática do teu idioma o necesite.
- **Usa o mesmo tono.** A aplicación usa unha voz amable e directa. Evita a linguaxe demasiado formal.
- **Proba se é posible.** Cambia o idioma do teu teléfono e abre a aplicación para ver como quedan as traducións no seu contexto.

## Dúbidas?

Se tes dúbidas sobre o contexto dun texto concreto ou necesitas axuda para empezar, abre un debate na páxina de [GitHub Discussions](https://github.com/orgs/meshtastic/discussions) do proxecto orixinal.

Grazas por axudar a ampliar o alcance de MT_SW.

## Temas relacionados

- [Unidades e idioma](units-and-locale) — como a aplicación elixe os formatos de número, data e unidade para a túa rexión
- [Axuda e documentación](help-and-docs) — o navegador de documentación da aplicación onde se publican estas páxinas
- [Primeiros pasos](onboarding) — onde un usuario novo ve por primeira vez os textos traducidos
