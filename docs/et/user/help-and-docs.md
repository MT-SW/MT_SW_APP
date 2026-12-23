---
title: Abi ja rakendusesisesed dokumendid
parent: Kasutusjuhend
nav_order: 21
last_updated: 2026-10-21
description: Browse this documentation inside the app, search it, and ask Chirpy — the on-device AI assistant — questions about MT_SW.
aliases:
  - help
  - docs-browser
  - chirpy
  - assistant
---

# Abi ja rakendusesisesed dokumendid

See sama kasutusjuhend on lisatud **rakenduse sisse**, nii et saad seda lugeda võrguühenduseta, lahkumata MT_SW-st. Ava see menüüst **Seaded → Abi ja dokumentatsioon**.

## Sirvimine

Dokumentide sirvija loetleb iga kasutusjuhendi lehe. Puuduta lehte, et seda lugeda; pildid ja ristlingid töötavad nii nagu siin.

![Rakendusesisese dokumentatsiooni sirvija sisukord](../../assets/screenshots/docs-browser_toc.png)

### Otsing

Puuduta dokumentide sirvija ülaosas otsinguväljale, et avada täisekraanil otsinguvaade. Kirjuta, et filtreerida lehti pealkirja ja märksõnade järgi — tulemused uuenevad kirjutamise ajal samas väljas. Tagasinool või klaviatuuri otsinguklahv sulgeb vaate. Väli peidetakse, kui kerid lehtede loendis alla, ja ilmub uuesti, kui kerid üles.

![Rakendusesisese dokumentatsiooni otsing](../../assets/screenshots/docs-browser_search.png)

Sirvijas avatud leht:

![Rakenduses kuvatud dokumentatsioonileht](../../assets/screenshots/docs-browser_page.png)

### Lehed sinu keeles

Kui rakendus on seadistatud mõnele muule keelele kui inglise keel, avaneb leht, millel on kogukonna tõlge, selles keeles ja selle pealkirja all on märge **Kogukonna tõlge**. Google-versiooni Androidi ehituses avaneb leht, millel pole kogukonna tõlget, inglise keeles ja tõlgitakse seejärel telefonis masintõlkega, märgitult **Automaattõlge**. FOSS- ja töölaua ehitused näitavad sellist lehte inglise keeles.

## Chirpy — tehisintellekti assistent

**Chirpy** vastab lihtsas keeles küsimustele MT_SW kohta, kasutades allikana seda kaasasolevat dokumentatsiooni. Puuduta dokumentide sirvijas nuppu Chirpy, kirjuta küsimus ja see vastab vastusega ning lingib asjakohastele lehtedele.

![Chirpy tehisintellekti assistent vastamas küsimusele lehtede linkidega](../../assets/screenshots/docs-browser_chirpy.png)

Chirpy on ainult Google-versiooni Android. FOSS- ja töölaua ehitustes assistendi nuppu üldse ei ole — sama on telefonis, mille riistvara ei suuda seadmesisest mudelit käitada. Sirvimine ja dokumentide sirvija enda otsing töötavad igal platvormil tavapäraselt.

> 🔒 **Privaatsus:** Toetatud telefonides Google-versiooni ehitusega töötab Chirpy **seadmes** Gemini Nano abil — sinu küsimused ei lahku kunagi telefonist. Väike mudel laaditakse alla esimesel kasutamisel.

## Seotud teemad

- [Rakenduse tõlkimine](translate) — kuidas need lehed teistesse keeltesse lokaliseeritakse
- [Rakenduse funktsioonid](app-functions) — eraldi süsteemi-AI liides (erinev Chirpy-st)
