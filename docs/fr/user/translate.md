---
title: Traduire l'application
parent: Guide de l'utilisateur
nav_order: 17
last_updated: 2026-10-21
description: Comment l'application et sa documentation sont traduites via Crowdin, et règles pour contribuer aux traductions.
aliases:
  - translate
  - crowdin
  - localization
---

# Traduire l'application

L'application et sa documentation intégrée sont traduites sur Crowdin. Cette page explique comment contribuer. L'application utilise [Crowdin](https://crowdin.com/) pour gérer les traductions de la communauté, à la fois pour l'interface et pour la documentation intégrée.

## Ce qui est traduit

| Ressource | Emplacement source | Remarques |
|---|---|---|
| Textes de l'interface | `core/resources/composeResources/values/strings.xml` | Boutons, libellés, messages et tout texte visible par l'utilisateur |
| Noms des réglages | `core/resources/composeResources/values/schema_strings.xml` | Noms et descriptions des réglages du nœud, générés à partir des protobufs du mesh |
| Pages du guide utilisateur | `docs/en/user/*.md` | Documentation intégrée, affichée dans Aide et documentation |
| Métadonnées Fastlane | `fastlane/metadata/android/en-US/` | Titre, description et journaux des modifications de la fiche Google Play |

> ℹ️ **Remarque :** Les pages du guide développeur sont uniquement en anglais. La documentation technique destinée aux contributeurs n'est pas traduite.

## Comment contribuer

1. **Visitez le projet Crowdin.** Ouvrez le [projet Crowdin de l'application d'origine](https://crowdin.com/project/meshtastic-android) et connectez-vous ou créez un compte gratuit.
2. **Choisissez votre langue.** Sélectionnez une langue existante ou demandez une nouvelle langue en ouvrant un ticket dans le projet d'origine sur [GitHub](https://github.com/meshtastic/Meshtastic-Android/issues/new) (les traductions sont gérées dans le projet de l'application d'origine ; pour tout ce qui concerne MT_SW lui-même, signalez-le-nous : Paramètres → Signaler un bug ou une idée).
3. **Traduisez les textes.** Crowdin affiche le texte anglais source à gauche et votre traduction à droite. Traduisez chaque texte puis enregistrez.
4. **Consultez le contexte.** Beaucoup de textes comportent des captures d'écran ou des commentaires de contexte. Vérifiez-les pour comprendre où le texte apparaît dans l'application. Une tâche programmée récupère les traductions depuis Crowdin et ouvre une demande de fusion ; elles sont livrées une fois qu'un responsable l'a fusionnée et qu'une nouvelle version est publiée.

> 💡 **Astuce :** Gardez les traductions courtes. Les textes de l'interface apparaissent souvent dans des boutons, des puces ou des colonnes étroites. Si une traduction est nettement plus longue que l'original anglais, raccourcissez-la si le sens reste clair.

## Ajouter une nouvelle langue

Si votre langue ne figure pas sur Crowdin :

1. Ouvrez un ticket dans le projet d'origine sur [GitHub](https://github.com/meshtastic/Meshtastic-Android/issues/new) pour demander la nouvelle langue.
2. Un responsable ajoute la langue au projet Crowdin.
3. Une fois ajoutée, vous pouvez commencer à traduire. L'application propose toutes les langues qui ont un dossier de textes, donc la première synchronisation qui apporte la vôtre l'ajoute à l'application.

## Organisation des traductions

L'application Android utilise les **ressources Compose Multiplatform** pour tous les textes visibles par l'utilisateur :

```text
core/resources/composeResources/
├── values/              ← anglais (par défaut)
│   └── strings.xml
├── values-de/           ← allemand
│   └── strings.xml
├── values-fr/           ← français
│   └── strings.xml
└── ...
```

La documentation intégrée suit un schéma semblable dans `docs/` :

```text
docs/
├── en/user/             ← source anglaise (par défaut)
│   ├── onboarding.md
│   └── ...
├── fr/user/             ← français
│   ├── onboarding.md
│   └── ...
├── de/user/             ← allemand
│   └── ...
└── ...
```

Les textes de l'application et les pages de documentation utilisent les mêmes noms de locale, donc `values-de` et `docs/de` contiennent la même langue. La plupart sont un simple code de langue, qui couvre toutes les régions de cette langue. Quelques-uns précisent une région ou un script lorsque la langue l'exige : `pt-rBR` (portugais, Brésil), `zh-rTW` (chinois traditionnel, alors que `zh` seul désigne le chinois simplifié) et `b+sr+Latn` pour le serbe en alphabet latin, alors que `sr` seul désigne le cyrillique. Les textes de l'application en serbe latin sont pour l'instant suspendus ; ses pages de documentation sont traduites normalement. Le norvégien bokmål est `nb`.

L'application suit la langue de votre téléphone, sauf si vous en choisissez une dans **Langue** dans les paramètres de l'application.

Une page venue de Crowdin porte la mention **Traduit par la communauté** sous son titre dans l'application. Si une page n'a pas de traduction Crowdin dans votre langue, la version Google de l'application Android traduit automatiquement la source anglaise à la volée et affiche la mention **Traduit automatiquement** à la place ; les versions FOSS et bureau affichent la page en anglais. Votre traduction Crowdin remplace la traduction automatique dès qu'elle est disponible.

## Règles de traduction

- **Ne traduisez pas** les termes techniques comme « LoRa », « MQTT », « BLE », « TAK », « SNR » ou « RSSI » : ce sont des termes universels.
- **Conservez les espaces réservés.** Les textes comme `%1$s` ou `%d` sont remplis à l'exécution. Ne les supprimez pas et ne les réordonnez pas, sauf si la grammaire de votre langue l'exige.
- **Respectez le ton.** L'application utilise un ton amical et direct. Évitez un langage trop formel.
- **Testez si possible.** Changez la langue de votre téléphone et ouvrez l'application pour voir comment les traductions s'affichent en contexte.

## Des questions ?

Si vous avez des questions sur le contexte d'un texte précis ou besoin d'aide pour commencer, ouvrez une discussion sur la page [GitHub Discussions](https://github.com/orgs/meshtastic/discussions) du projet d'origine.

Merci d'aider à faire connaître MT_SW.

## Sujets associés

- [Unités et paramètres régionaux](units-and-locale) : comment l'application choisit les formats de nombre, de date et d'unité selon votre région
- [Aide et documentation](help-and-docs) : le navigateur de documentation intégré dans lequel ces pages sont publiées
- [Prise en main](onboarding) : où un nouvel utilisateur rencontre pour la première fois les textes traduits
