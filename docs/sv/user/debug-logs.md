---
title: Felsökningsloggar
parent: Användarguide
nav_order: 22
last_updated: 2026-12-27
description: Visa och exportera appens egna felsökningsloggar inifrån appen, och bifoga en inspelning till en felrapport för att diagnostisera fel — utan adb.
aliases:
  - debug-logs
  - logcat
  - app-logs
  - bug-report
---

# Felsökningsloggar

När något beter sig fel är appens felsökningsloggar det enskilt mest användbara du kan bifoga till en felrapport. MT_SW kan spela in dem **åt dig, inifrån appen** — du behöver inte `adb` eller några verktyg på datorn för att samla in dem.

Öppna **Felsökningspanelen** under **Inställningar → Avancerat → Felsökningspanel**.

Om du skapar ett ärende, exportera dina loggar (se [Exportera](#exportera)) och bifoga `.txt`-filen till din rapport: rapportera MT_SW-fel via **Inställningar → Rapportera fel eller idé** (vår Discord, grupper och meshet); bara när felet även uppstår i den ursprungliga appen kan du rapportera det i [Meshtastic-Androids ärendelista](https://github.com/meshtastic/Meshtastic-Android/issues). En loggfångst som täcker ögonblicket då problemet uppstod gör att "det fungerar inte" blir något en utvecklare faktiskt kan spåra.

## De tre flikarna

Felsökningspanelen har fyra flikar (**Enhetsloggar** är ett tillägg från MT_SW):

- **Paket** — den avkodade meshtrafiken som din nod har skickat och tagit emot (meddelanden på protokollnivå). Användbart för att diagnostisera mesh- och routingbeteende.
- **Applogg** — appens egen diagnostiska logg (Android *logcat*), inklusive varningar, fel och stackspårningar från appen själv. Det är oftast vad en felrapport behöver.
- **Enhetsloggar** — direkta loggar som skickas av radion själv (samma som på dess seriella port), med sökning, nivåfärger och export. Aktivera "Felsökningsloggar" i enhetens säkerhetsinställningar först. Via Bluetooth fungerar det med alla firmwareversioner; via Wi-Fi och USB bara med MT_SW-firmware.
- **Spegel** — en direktvy av den anslutna nodens skärm med fjärrkontroll; se [Spegel](#spegel).

Flikarna **Paket** och **Applogg** har var sin exportknapp och skapar var sin fil, så du kan hämta den som är relevant — eller båda.

## Visa paket

Fliken **Packets** listar varje loggat paket; tryck på ett för att expandera det, inklusive dess avkodade innehåll där sådant finns. Under dess typ visar en post hur radion var ansluten (**Bluetooth**, **Network**, **Serial** eller **Demo Mode**) och när den anslutningen startade, och **Replayed by the radio** på ett paket som radion hörde innan appen anslöt. Poster som loggats av en version före 2.8.7 visar inte dessa.

- **Sök** — skriv i **Sök i loggar…** för att markera träffar, och bläddra mellan dem med pilarna.
- **Filter** — lägg till egna textfilter, eller välj bland **Förinställda filter**: ditt eget nod-ID, sändningsadressen `!ffffffff`, `decoded`, dagens datum och varje portnamn. Matchningsväxeln byter mellan att matcha något av filtren och att matcha alla.
- **Settings** — kugghjulsikonen visar **Packet log**: från en timme till ett år, **Keep forever** eller **Don't store**, som tar bort de sparade paketen för alla radioer, efter att du bekräftat, och inte sparar några nya. Om du väljer en period igen slås loggen på igen. Nodgrafer, positionsspår och traceroute byggs från den här loggen.
- **Clear Logs** — papperskorgsikonen tar bort de sparade paketen för alla radioer, efter att du bekräftat. Nya paket sparas fortfarande.

I Android- och skrivbordsappen har varje radio sin egen paketlogg. **Clear Logs** och **Don't store** rensar alla. En kortare period gäller direkt för radion du använder, och för en annan radios logg inom ungefär en timme efter att du bytt till den.

## Visa applogg

Fliken **Applogg** visar de senaste loggraderna från **bara den här appen** — aldrig andra appar i din telefon.

- **Sök** — skriv i sökrutan för att filtrera till matchande rader.
- **Nivåfilter** — markeringarna **V / D / I / W / E** slår av och på Verbose, Debug, Info, Warn och Error. Tryck på en nivå för att dölja den; tryck igen för att visa den. Fatal-rader visas alltid.
- **Uppdatera** — uppdateringsikonen läser om de senaste loggarna.

Fel- och varningsrader färgas så att problemen syns.

## Spegel

Fliken **Spegel** visar skärmen på den anslutna noden. Den visar **Inte ansluten till en enhet.** utan anslutning, och **Skärmspegling kräver nyare firmware** när noden inte rapporterar någon display; styrkorset skickar fortfarande tangenter i det fallet.

- **Spegel av / Speglar** — växeln strömmar skärmen kontinuerligt, och **Uppdatera** hämtar en bildruta. På en e-papper-skärm, använd helst **Uppdatera**, eftersom skärmen uppdateras långsamt.
- **Styrkors** — piltangenterna, **OK** och **Tillbaka** trycker på nodens knappar.
- **Tangentbord** — markeringen **Tangentbord** fångar tangenter: pilarna navigerar, Enter är OK, Esc är tillbaka, och skriven text når noden. På en nod utan pekskärm växlar även ett tryck på den speglade skärmen den. På en pekkapabel nod skickar ett tryck eller att trycka och hålla på bilden en beröring, och ett svep skickar en riktning.

Spegling stoppas när du lämnar fliken, och kontrollerna är avstängda på en hanterad nod.

Spegling kräver firmware nyare än 2.8.2 på en nod som kör BaseUI. InkHUD-noder kan inte speglas, och Meshtastic UI (MUI)-noder bara med firmware byggd med MUI-spegling, som ingen utgåva aktiverar, och bara på kort som också kan köra BaseUI. En MUI-nod strömmar till en anslutning åt gången, så en andra app får ingen bild förrän den första slutar.

## Exportera

Tryck på **nedladdnings**-ikonen för att spara de aktuella loggarna till en fil. Appen visar först en varning om vad filen innehåller — bekräfta den, och välj sedan var filen ska sparas med systemets filväljare. Filen namnges med en tidsstämpel (till exempel `meshtastic_logcat_20260701_143312.txt`) så att upprepade exporter aldrig skriver över varandra. Samma varning skyddar exporten på fliken **Paket**. Efter varningen frågar appen efter formatet: text eller JSON (samma data, utan nycklar och lösenord, i strukturerad form), för paketloggarna, enhetsloggarna och logcat.

En stor paketlogg tar en stund att spara. Om en export av **Packets** stannar halvvägs slutar filen med **Export stopped early: older entries are missing**. Exportera igen för att få hela loggen.

Bifoga filen till din rapport (se ovan var du skickar den).

> 🔒 **Integritet:** Exporter **maskerar** automatiskt privata nycklar, administratörsnycklar, sessionspasskoder och kanal-PSK:er, och undertrycker råa paketbyte. Allt annat finns kvar — filen kan innehålla din meddelandetext, exakta platser och nodinformation. Läs igenom den innan du delar den offentligt, och dela den privat om du tvekar.

## Skrivbord

Skrivbordsappen har ingen systemlogcat, så fliken **Applogg** visar i stället appens egen fångade loggutdata. Sök, filtrering och export fungerar på samma sätt. Utgåvebyggen fångar Info-, Warn- och Error-rader; Verbose- och Debug-rader visas bara i utvecklingsbyggen.

## Relaterade ämnen

- [Hjälp och dokumentation i appen](help-and-docs) — läs den här dokumentationen offline inne i appen
- [Anslutningar](connections) — om problemet är att få kontakt med din nod över huvud taget
