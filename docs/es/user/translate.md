---
title: Traducir la app
parent: Guía de usuario
nav_order: 17
last_updated: 2026-10-21
description: Cómo se traducen la app y su documentación mediante Crowdin, y pautas para aportar traducciones.
aliases:
  - translate
  - crowdin
  - localization
---

# Traducir la app

La app y su documentación integrada se traducen en Crowdin; esta página muestra cómo contribuir. La app usa [Crowdin](https://crowdin.com/) para gestionar las traducciones de la comunidad, tanto de la interfaz como de la documentación integrada.

## Qué se traduce

| Recurso | Ubicación del original | Notas |
|---|---|---|
| Textos de la interfaz | `core/resources/composeResources/values/strings.xml` | Botones, etiquetas, mensajes y todo texto visible para el usuario |
| Nombres de ajustes | `core/resources/composeResources/values/schema_strings.xml` | Nombres y descripciones de los ajustes del nodo, generados a partir de los protobuf de la malla |
| Páginas de la Guía de usuario | `docs/en/user/*.md` | Documentación integrada que se muestra en Ayuda y documentación |
| Metadatos de Fastlane | `fastlane/metadata/android/en-US/` | Título, descripción y novedades de la ficha de Google Play |

> ℹ️ **Nota:** Las páginas de la Guía para desarrolladores están solo en inglés. La documentación técnica dirigida a colaboradores no se traduce.

## Cómo contribuir

1. **Visita el proyecto de Crowdin.** Abre el [proyecto de Crowdin de la app original](https://crowdin.com/project/meshtastic-android) e inicia sesión o crea una cuenta gratuita.
2. **Elige tu idioma.** Selecciona un idioma existente o pide uno nuevo abriendo una incidencia en el proyecto original en [GitHub](https://github.com/meshtastic/Meshtastic-Android/issues/new) (las traducciones se gestionan en el proyecto de la app original; para asuntos de MT_SW en sí, repórtalos a nosotros: Ajustes → Informar de un error o idea).
3. **Traduce los textos.** Crowdin muestra el original en inglés a la izquierda y tu traducción a la derecha. Traduce cada texto y guárdalo.
4. **Revisa el contexto.** Muchos textos incluyen capturas o comentarios de contexto: revísalos para entender dónde aparece el texto en la app. Una tarea programada descarga las traducciones de Crowdin y abre una solicitud de cambios; se publican cuando un responsable la aprueba y sale una nueva compilación.

> 💡 **Consejo:** Mantén las traducciones breves. Los textos de la interfaz suelen aparecer en botones, etiquetas o columnas estrechas. Si una traducción es bastante más larga que el original inglés, considera abreviarla siempre que el significado siga siendo claro.

## Añadir un idioma nuevo

Si tu idioma no aparece en Crowdin:

1. Abre una incidencia en el proyecto original en [GitHub](https://github.com/meshtastic/Meshtastic-Android/issues/new) pidiendo el nuevo idioma.
2. Un responsable añade el idioma al proyecto de Crowdin.
3. Una vez añadido, puedes empezar a traducir. La app ofrece todos los idiomas que tienen una carpeta de textos, así que la primera sincronización que traiga el tuyo lo añade a la app.

## Cómo se organizan las traducciones

La app para Android usa **recursos de Compose Multiplatform** para todos los textos visibles para el usuario:

```text
core/resources/composeResources/
├── values/              ← Inglés (predeterminado)
│   └── strings.xml
├── values-de/           ← Alemán
│   └── strings.xml
├── values-fr/           ← Francés
│   └── strings.xml
└── ...
```

La documentación integrada sigue un patrón similar bajo `docs/`:

```text
docs/
├── en/user/             ← Original en inglés (predeterminado)
│   ├── onboarding.md
│   └── ...
├── fr/user/             ← Francés
│   ├── onboarding.md
│   └── ...
├── de/user/             ← Alemán
│   └── ...
└── ...
```

Los textos de la app y las páginas de documentación usan los mismos nombres de locale, así que `values-de` y `docs/de` contienen el mismo idioma. La mayoría son solo un código de idioma, que cubre todas las regiones de ese idioma. Algunos nombran una región o un sistema de escritura cuando el idioma lo necesita: `pt-rBR` (portugués de Brasil), `zh-rTW` (chino tradicional, donde `zh` a secas es simplificado) y `b+sr+Latn` para serbio en alfabeto latino, donde `sr` a secas es cirílico. Los textos de la app en serbio latino están en pausa por ahora; sus páginas de documentación se traducen como de costumbre. El noruego bokmål es `nb`.

La app sigue el idioma de tu teléfono, salvo que elijas otro en **Idioma** en los ajustes de la app.

Una página que viene de Crowdin aparece marcada como **Traducida por la comunidad** bajo su título en la app. Si una página no tiene traducción de Crowdin para tu idioma, la compilación Android de la versión Google traduce automáticamente el original en inglés al vuelo y la marca como **Traducida automáticamente**; las compilaciones FOSS y de escritorio muestran la página en inglés. Tu traducción de Crowdin sustituye a la automática en cuanto se publica.

## Pautas de traducción

- **No traduzcas** términos técnicos como «LoRa», «MQTT», «BLE», «TAK», «SNR» o «RSSI»: son universales.
- **Conserva los marcadores.** Textos como `%1$s` o `%d` se rellenan en tiempo de ejecución. No los elimines ni cambies su orden salvo que la gramática de tu idioma lo exija.
- **Mantén el tono.** La app usa una voz cercana y directa. Evita un lenguaje demasiado formal.
- **Prueba si puedes.** Cambia el idioma de tu teléfono y abre la app para ver cómo quedan las traducciones en contexto.

## ¿Preguntas?

Si tienes dudas sobre el contexto de un texto concreto o necesitas ayuda para empezar, abre un debate en las [Discusiones de GitHub del proyecto original](https://github.com/orgs/meshtastic/discussions).

Gracias por ayudar a ampliar el alcance de MT_SW.

## Temas relacionados

- [Unidades y configuración regional](units-and-locale) — cómo la app elige los formatos de número, fecha y unidades para tu región
- [Ayuda y documentación](help-and-docs) — el navegador de documentación integrado donde se publican estas páginas
- [Primeros pasos](onboarding) — donde un usuario nuevo encuentra por primera vez los textos traducidos
