---
title: Vianetsintälokit
parent: Käyttöopas
nav_order: 22
last_updated: 2026-12-27
description: View and export the app's own debug logs from inside the app, and attach a capture to a bug report to help diagnose bugs — no adb required.
aliases:
  - debug-logs
  - logcat
  - app-logs
  - bug-report
---

# Vianetsintälokit

Kun jokin toimii väärin, sovelluksen vianetsintälokit ovat yksittäin hyödyllisin asia, jonka voit liittää virheilmoitukseen. MT_SW voi kerätä ne **puolestasi sovelluksen sisältä** — et tarvitse `adb`:tä tai mitään työpöytätyökaluja niiden keräämiseen.

Avaa **Vianetsintäpaneeli** kohdasta **Asetukset → Lisäasetukset → Vianetsintäpaneeli**.

Jos teet ilmoituksen, vie lokit (katso [Vienti](#vienti)) ja liitä `.txt`-tiedosto ilmoitukseesi: raportoi MT_SW:n virheet kohdasta **Asetukset → Ilmoita virheestä tai ideasta** (Discord, ryhmät ja mesh); Meshtastic-Android-ongelmaseurantaan [Meshtastic-Android-ongelmat](https://github.com/meshtastic/Meshtastic-Android/issues) voi ilmoittaa vain silloin, kun virhe esiintyy myös alkuperäisessä sovelluksessa. Lokitallenne, joka kattaa hetken, jolloin ongelma tapahtui, muuttaa "ei toimi" -ilmoituksen asiaksi, jonka kehittäjä voi oikeasti jäljittää.

## Kolme välilehteä

Vianetsintäpaneelissa on neljä välilehteä (**Laitelokit** on MT_SW:n lisäys):

- **Paketit** — solmusi lähettämät ja vastaanottamat dekoodatut mesh-liikenteen paketit (protokollatason viestit). Hyödyllinen mesh- ja reititysongelmien selvittämiseen.
- **Sovelluslokit** — sovelluksen oma diagnostiikkaloki (Android *logcat*), mukaan lukien varoitukset, virheet ja pinojäljet itse sovelluksesta. Tämä on yleensä se, mitä virheilmoitus tarvitsee.
- **Laitelokit** — radion itsensä lähettämät reaaliaikaiset lokit (sama kuin sen sarjaportissa), haulla, tasovärein ja viennillä. Ota ensin käyttöön „Vianetsintälokit” laitteen tietoturva-asetuksista. Bluetoothin yli se toimii minkä tahansa laiteohjelmiston kanssa; Wi-Fi:n ja USB:n yli vain MT_SW-laiteohjelmistolla.
- **Peili** — yhdistetyn solmun näytön reaaliaikainen näkymä kaukosäätimillä; katso [Peili](#peili).

Välilehdillä **Paketit** ja **Sovelluslokit** on kummallakin oma **vienti**-painike ja oma tiedosto, joten voit ottaa kumman tahansa tarvitset — tai molemmat.

## Pakettien katselu

**Paketit**-välilehti luettelee jokaisen kirjatun paketin; napauta yhtä laajentaaksesi sen, myös sen puretun sisällön, jos sellainen on. Tyypin alla merkintä näyttää, miten radio oli yhdistetty (**Bluetooth**, **Network**, **Serial** tai **Demo Mode**) ja milloin yhteys alkoi, sekä **Radio toisti uudelleen** -merkinnän paketille, jonka radio kuuli ennen kuin sovellus yhdistyi. Versiolla ennen 2.8.7 kirjatut merkinnät eivät näytä näitä.

- **Haku** — kirjoita kenttään **Hae lokeista…** korostaaksesi osumat ja siirry niiden välillä nuolilla.
- **Suodattimet** — lisää omia tekstisuodattimia tai valitse **Esiasetetut suodattimet**: oma solmutunnuksesi, yleislähetysosoite `!ffffffff`, `decoded`, tämän päivän päivämäärä ja jokainen porttinimi. Osumakytkin vaihtaa sen välillä, osuuko mikä tahansa suodatin vai kaikki.
- **Asetukset** — hammasratas-kuvake näyttää **Pakettiloki**: yhdestä tunnista vuoteen, **Säilytä ikuisesti** tai **Älä tallenna**, joka poistaa vahvistuksen jälkeen kaikkien radioiden tallennetut paketit eikä tallenna uusia. Jakson valitseminen uudelleen kytkee lokin takaisin päälle. Solmujen kaaviot, sijaintireitit ja traceroutet rakennetaan tästä lokista.
- **Tyhjennä lokit** — roskakori-kuvake poistaa vahvistuksen jälkeen kaikkien radioiden tallennetut paketit. Uudet paketit tallennetaan edelleen.

Android- ja työpöytäsovelluksissa jokaisella radiolla on oma pakettilokinsa. **Tyhjennä lokit** ja **Älä tallenna** tyhjentävät ne kaikki. Lyhyempi jakso koskee heti käytössä olevaa radiota ja toisen radion lokia noin tunnin sisällä siirtymisestä siihen.

## Sovellusten lokien katselu

Välilehti **Sovelluslokit** näyttää vain **tämän sovelluksen** viimeisimmät lokirivit — ei koskaan muiden sovellusten lokeja puhelimellasi.

- **Haku** — kirjoita hakukenttään suodattaaksesi osumat sisältävät rivit.
- **Tasosuodatin** — **V / D / I / W / E** -sirut kytkevät Verbose-, Debug-, Info-, Warn- ja Error-rivit päälle tai pois. Napauta tasoa piilottaaksesi sen; napauta uudelleen palauttaaksesi. Fatal-rivit näytetään aina.
- **Päivitä** — päivityskuvake lukee uusimmat lokit uudelleen.

Virhe- ja varoitusrivit on värjätty, jotta ongelmat erottuvat.

## Peili

Välilehti **Peili** näyttää yhdistetyn solmun näytön. Ilman yhteyttä se lukee **Ei yhdistettynä laitteeseen.** ja kun solmu ei ilmoita näyttöä, se lukee **Näyttöpeili vaatii uudemman laiteohjelmiston**; silloinkin D-padi lähettää näppäimiä.

- **Peili pois / Peilataan** — kytkin suoratoistaa näytön jatkuvasti, ja **Päivitä** hakee yhden kuvan. E-ink-näytöllä suosi **Päivitä**-painiketta, koska näyttö päivittyy hitaasti.
- **D-padi** — nuolinäppäimet, **OK** ja **Takaisin** painavat solmun painikkeita.
- **Näppäimistö** — **Näppäimistö**-siru sieppaa näppäimet: nuolet liikuttavat, Enter on OK, Esc on takaisin, ja kirjoitettu teksti menee solmuun. Solmussa ilman kosketusnäyttöä peilatun näytön napauttaminen vaihtaa myös sitä. Kosketusta tukevassa solmussa kuvan napautus tai pitkä painallus lähettää kosketuksen, ja pyyhkäisy lähettää yhden suunnan.

Peilaus pysähtyy, kun poistut välilehdeltä, ja säätimet ovat pois hallitussa solmussa.

Peilaus vaatii laiteohjelmiston uudemman kuin 2.8.2 solmussa, jossa on BaseUI. InkHUD-solmuja ei voi peilata, ja Meshtastic UI (MUI) -solmut vain laiteohjelmistolla, joka on koottu MUI-peilauksella (mitään julkaisua ei kytke sitä päälle), ja vain piirilevyillä, jotka voivat myös ajaa BaseUI:ta. MUI-solmu suoratoistaa yhteen yhteyteen kerrallaan, joten toinen sovellus ei saa kuvaa, ennen kuin ensimmäinen lopettaa.

## Vienti

Napauta **lataa**-kuvaketta tallentaaksesi nykyiset lokit tiedostoon. Sovellus näyttää ensin varoituksen siitä, mitä tiedosto sisältää — vahvista se, ja valitse sitten järjestelmän tiedostonvalitsimella, minne tiedosto menee. Tiedoston nimessä on aikaleima (esimerkiksi `meshtastic_logcat_20260701_143312.txt`), joten toistuvat viennit eivät koskaan ylikirjoita toisiaan. Sama varoitus suojaa **Paketit**-välilehden viennin. Varoituksen jälkeen sovellus kysyy muodon: teksti tai JSON (samat tiedot ilman avaimia ja salasanoja, jäsennellyssä muodossa), pakettilokeille, laitelokeille ja logcatille.

Suuri pakettiloki tallentuu hetken. Jos **Pakettien** vienti pysähtyy kesken, tiedosto päättyy riviin **Vienti pysähtyi ennenaikaisesti: vanhempia merkintöjä puuttuu**. Vie uudelleen, niin saat koko lokin.

Liitä tiedosto ilmoitukseesi (katso yllä, minne lähetetään).

> 🔒 **Yksityisyys:** Viennit **peittävät** automaattisesti yksityiset avaimet, ylläpitoavaimet, istunnon tunnussanat ja kanavien PSK:t sekä estävät raakojen pakettien tavut. Kaikki muu säilyy — tiedosto voi sisältää viestisi tekstin, tarkat sijainnit ja solmujen tiedot. Lue se ennen julkista jakamista, ja jaa yksityisesti, jos olet epävarma.

## Työpöytä

Työpöytäsovelluksessa ei ole järjestelmän logcat-lokia, joten välilehti **Sovelluslokit** näyttää sovelluksen oman tallennetun lokitulosteen. Haku, suodatus ja vienti toimivat samalla tavalla. Julkaisuversiot tallentavat Info-, Warn- ja Error-rivit; Verbose- ja Debug-rivit näkyvät vain kehitysversioissa.

## Aiheeseen liittyvää

- [Ohje ja sovelluksen sisäiset ohjeet](help-and-docs) — tämän dokumentaation lukeminen offline sovelluksen sisällä
- [Yhteydet](connections) — jos ongelma on yhteyden muodostaminen solmuun
