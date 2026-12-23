---
title: Aide et documentation intégrée
parent: Guide de l'utilisateur
nav_order: 21
last_updated: 2026-10-21
description: Parcourir cette documentation dans l'application, la rechercher et poser des questions à Chirpy — l'assistant IA embarqué — sur MT_SW.
aliases:
  - help
  - docs-browser
  - chirpy
  - assistant
---

# Aide et documentation intégrée

Cette même documentation utilisateur est **intégrée à l'application**, donc vous pouvez la lire hors ligne sans quitter MT_SW. Ouvrez-la depuis **Réglages → Aide et documentation**.

## Parcourir

Le navigateur de documentation liste chaque page du guide utilisateur. Appuyez sur une page pour la lire ; les images et les liens internes fonctionnent comme ici.

![Table des matières du navigateur de documentation intégré](../../assets/screenshots/docs-browser_toc.png)

### Recherche

Appuyez sur le champ de recherche en haut du navigateur de documentation pour ouvrir une vue de recherche en plein écran. Tapez pour filtrer les pages par titre et mots-clés — les résultats se mettent à jour pendant que vous tapez, sous le même champ. La flèche retour, ou l'action de recherche du clavier, ferme la vue. Le champ se masque lorsque vous faites défiler la liste des pages vers le bas, et réapparaît lorsque vous remontez.

![Recherche dans la documentation intégrée](../../assets/screenshots/docs-browser_search.png)

Une page ouverte dans le navigateur :

![Une page de documentation affichée dans l'application](../../assets/screenshots/docs-browser_page.png)

### Pages dans votre langue

Lorsque l'application est réglée sur une langue autre que l'anglais, une page qui a une traduction communautaire s'ouvre dans cette langue, avec la mention **Traduit par la communauté** sous son titre. Sur la version Android Google, une page sans traduction communautaire s'ouvre en anglais, puis est traduite automatiquement sur le téléphone, avec la mention **Traduit automatiquement**. Les versions FOSS et ordinateur affichent ces pages en anglais.

## Chirpy — l'assistant IA

**Chirpy** répond aux questions en langage courant sur MT_SW, en utilisant cette documentation intégrée comme source. Appuyez sur le bouton Chirpy dans le navigateur de documentation, tapez une question, et il répond avec une réponse et des liens vers les pages concernées.

![Assistant IA Chirpy répondant à une question avec des liens vers les pages](../../assets/screenshots/docs-browser_chirpy.png)

Chirpy n'existe que sur la version Android Google. Sur les versions FOSS et ordinateur, le bouton de l'assistant n'apparaît pas du tout — il en va de même sur un téléphone dont le matériel ne peut pas exécuter le modèle embarqué. La navigation et la recherche du navigateur de documentation fonctionnent normalement sur toutes les plateformes.

> 🔒 **Confidentialité :** Sur les téléphones compatibles avec la version Google, Chirpy fonctionne **sur l'appareil** grâce à Gemini Nano — vos questions ne quittent jamais votre téléphone. Un petit modèle se télécharge à la première utilisation.

## Sujets connexes

- [Traduire l'application](translate) — comment ces pages sont localisées dans d'autres langues
- [Fonctions de l'application](app-functions) — l'intégration de l'IA système, distincte de Chirpy
