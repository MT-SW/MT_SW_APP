---
title: Ilmoitukset
parent: Käyttöopas
nav_order: 18
last_updated: 2026-12-22
description: What each MT_SW notification is for, how to silence one kind without the others, and what you can do from a message notification or a watch.
aliases:
  - notifications
  - notification-channels
  - wear-os
  - smartwatch
---

# Ilmoitukset

MT_SW lähettää ilmoituksen, kun meshissä jokin tarvitsee sinua sovelluksen ollessa piilossa: viesti, uusi solmu, matala akku tai ilmoitus solmultasi. Jokainen tyyppi on oma Android-ilmoitusluokkansa, joten voit vaientaa yhden ja pitää muut.

## Ilmoitusluokat

Nähdäksesi luokat napauta **Sovelluksen ilmoitukset** kohdasta **Tiedot** **Asetuksissa**. Se avaa MT_SW:n Android-ilmoitusasetukset, joissa luokat ovat kolmessa ryhmässä.

iPhonessa ja iPadissa tämä rivi on nimeltään **Ilmoitukset (iPhonen asetuksissa)** ja avaa sovelluksen sivun iPhonen Asetuksissa. Siellä ovat järjestelmän ilmoitusasetukset (ääni, bannerit, merkki, lukitusnäyttö) sekä kytkimet siitä, mitkä tapahtumat näyttävät ilmoituksen: suora viesti, uudet solmut, matala akku, reaktiot, reittipisteet ja ääni sovelluksen ollessa auki. Muutos iPhonen asetuksissa toimii heti, ja sovelluksen itsensä tekemät muutokset (esimerkiksi uusien solmujen ilmoitusten automaattinen sammutus tapahtumassa) näkyvät siellä.

| Ryhmä | Luokka | Lähetetään kun | Napauttaminen avaa |
|---|---|---|---|
| Viestit | Suoraviestien ilmoitukset | Sinulle suoraan lähetetty viesti | Keskustelun |
| Viestit | Yleislähetysviestien ilmoitukset | Viesti jollakin kanavistasi | Kanavan |
| Viestit | Reaktioilmoitukset | Emoji-reaktio viestiin yhdessä keskusteluistasi | Keskustelun |
| Viestit | Reittipisteilmoitukset | Meshissä jaettu reittipiste tai geoaidan ylitys | Reittipisteen kartalla |
| Viestit | Hälytysilmoitukset | Solmun kriittinen hälytys | Keskustelun |
| Mesh | Uuden solmun ilmoitukset | Ensimmäisen kerran kuultu solmu | Solmun tiedot, tai solmuluettelo, kun useita on uusia |
| Mesh | Solmuvahti | Solmu on hiljaa pidempään kuin vahdissa sille asetettiin | Solmun tiedot |
| Mesh | Mesh-kutsun ilmoitukset | Kutsu liittyä lähellä olevaan meshiin | Paikallinen mesh-löytäminen |
| Mesh | Matalan akun ilmoitukset (suosikkisolmut) | Suosikkisolmun akku on vähissä | Solmun tiedot |
| Laite | Palveluilmoitukset | Yhteys solmuusi, kun sovellus toimii taustalla | Sovellus |
| Laite | Matalan akun ilmoitukset | Solmusi akku on vähissä | Solmun tiedot |
| Laite | Radioilmoitukset | Ilmoitukset solmultasi, kuten avaintarkistuspyynnöt ja turvavaroitukset | Sovellus |
| Laite | Päivitys- ja yhteysilmoitukset | Solmun laiteohjelmistopäivitys tai ongelma yhdistämisessä uudelleen | Laiteohjelmiston päivitys tai Yhteydet |

Oletuksena suorat viestit, hälytykset ja solmusi ilmoitukset ponnahtavat ruudulle, mesh-kutsut ja palveluilmoitus tulevat ilman ääntä, ja muut antavat äänen. Android säilyttää jokaisen luokan muutoksen, eikä sovellus voi palauttaa sitä takaisin.

Hälytysilmoitukset soittavat hälytysäänen. Jos haluat, että ne läpäisevät myös Älä häiritse -tilan, avaa luokka ja salli sen ohittaa Älä häiritse -tila. Sen askeleen tarjoaa [Aloitus](onboarding#critical-alerts-permission) asennuksen aikana.

Uudet solmut jakavat yhden ilmoituksen, joka laskee ne ja listaa uusimmat viisi. Se hälyttää enintään kerran 15 minuutissa ja päivittyy väliaikoina ilman ääntä.

Palveluilmoitus pysyy ilmoitusvarjossa, kun MT_SW on yhdistettynä taustalla. Se näyttää yhteyden tilan, ja se näyttää myös edistymisen laiteohjelmistopäivityksen tai esiasetushaun aikana. Androidilla 16 ja uudemmilla voit muuttaa sen [mukautuvaksi ilmoitukseksi](connections#adaptive-notifications), joka näyttää meshisi tai yhden solmun tilapalkissa.

TV:llä sovellus katkaisee yhteyden solmuun, kun poistut siitä, kun mahdollinen laiteohjelmistopäivitys tai esiasetushaku on valmis, ja yhdistää uudelleen, kun avaat sen.

> ℹ️ **Huomio:** Työpöytäsovelluksessa ei ole ilmoitusluokkia. Se kytkee ilmoitukset omista asetuksistaan, kuten kohdassa [Ilmoitusasetukset](desktop#notification-preferences) kuvataan.

## Milloin viesti ilmoittaa sinulle

Yksi ilmoitus kerää kunkin keskustelun viimeisimmät viestit. Se, lisääkö uusi viesti siihen, riippuu siitä, missä olet:

- **Luet kyseistä keskustelua:** mitään ei lähetetä, koska viesti on jo ruudulla.
- **Sovelluksessa muulla näytöllä:** ilmoitus päivittyy ilman ääntä.
- **Muualla:** ilmoitus päivittyy ja hälyttää sinua luokkansa asetuksen mukaan.

Keskustelun tai kanavan mykistäminen lopettaa sen ilmoitukset, paitsi viestin, joka mainitsee sinut. Solmun mykistäminen lopettaa sen ilmoitukset, vaikka se mainitsisi sinut. Mykistämisen ohjeet ovat kohdassa [Viestit ja kanavat](messages-and-channels). Kriittinen hälytys hälyttää sinua silti, kun luet sen keskustelua, ja vain mykistäminen hiljentää sen. Kanava, joka on mykistetty radiolla, on hiljaa myös puhelimessa, paitsi kriittinen hälytys tai viesti, joka mainitsee sinut.

## Toiminta ilmoituksesta

Viesti-ilmoituksessa on kolme toimintoa:

- **Vastaa** lähettää viestin kyseiseen keskusteluun avaamatta sovellusta. Ilmoitus päivittyy näyttämään vastauksesi.
- **Merkitse luetuksi** tyhjentää keskustelun lukemattomien määrän ja sulkee ilmoituksen.
- **👍** reagoi uusimpaan viestiin peukalolla.

Androidilla 11 ja uudemmilla viesti-ilmoitus voi avautua myös kelluvana kuplana, josta kerrotaan kohdassa [Keskustelukuplat](messages-and-channels#conversation-bubbles).

## Kellossa

Puhelimeen yhdistetty Wear OS -kello näyttää kaikki MT_SW:n ilmoitukset paitsi palveluilmoituksen, jonka Android pitää puhelimella, koska se ei koskaan katoa. Viesti-ilmoitus säilyttää toimintonsa kellossa, ja **Vastaa** siellä voi tarjota ehdotettuja vastauksia. Kellon omat ilmoitusasetukset päättävät, näkyykö MT_SW kellossa lainkaan.

## Testi-ilmoitukset

Asetuksissa (työpöytä ja puhelin) on kolme testipainiketta: „Testi-hälytys (SOS)”, „Testi-ilmoitus radiosta” ja „Testi uuden solmun ilmoitus”. Ne näyttävät heti, miltä nämä ilmoitukset näyttävät ja saavatko ne perille, odottamatta oikeaa tapahtumaa. Tyyppi, joka on pois päältä asetuksissa, ei tule perille testinäkään. Solmuvahdin testi on solmun tiedoissa.

## Aiheeseen liittyvää

- [Viestit ja kanavat](messages-and-channels) — keskustelujen ja solmujen mykistäminen, kuplat ja viestien tilat
- [Aloitus](onboarding) — asennuksen ilmoitus- ja kriittisten hälytysten vaiheet
- [Laiteohjelmiston päivitykset](firmware) — näyttö, jonka päivitysilmoitus avaa
- [Paikallinen mesh-löytäminen](discovery) — mitä mesh-kutsu tarjoaa
