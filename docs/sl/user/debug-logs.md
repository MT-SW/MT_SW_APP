---
title: Dnevniki za odpravljanje napak
parent: Uporabniški priročnik
nav_order: 22
last_updated: 2026-12-27
description: View and export the app's own debug logs from inside the app, and attach a capture to a bug report to help diagnose bugs — no adb required.
aliases:
  - debug-logs
  - logcat
  - app-logs
  - bug-report
---

# Dnevniki za odpravljanje napak

Ko nekaj ne deluje prav, so dnevniki aplikacije za odpravljanje napak najkoristnejša stvar, ki jo lahko priložite poročilu o napaki. MT_SW jih lahko zbere **za vas, znotraj aplikacije** — za zbiranje ne potrebujete `adb` ali kakršnih koli orodij za računalnik.

Odprite **Podatkovno ploščo** prek **Nastavitve → Napredno → Podatkovna plošča**.

Če prijavljate težavo, izvozite dnevnike (glejte [Izvoz](#izvoz)) in datoteko `.txt` priložite poročilu: napake MT_SW prijavite prek **Nastavitve → Prijavi napako ali idejo** (naš Discord, skupine in mesh); napako prijavite v [sledilniku težav Meshtastic-Android](https://github.com/meshtastic/Meshtastic-Android/issues) samo, kadar se napaka pojavi tudi v izvirni aplikaciji. Zajem dnevnika, ki zajame trenutek, ko je težava nastala, spremeni „ne deluje“ v nekaj, kar razvijalec lahko dejansko sledi.

## Trije zavihki

Podatkovna plošča ima štiri zavihke (**Dnevniki naprave** je dodatek MT_SW):

- **Paketi** — dekodirani promet mesha, ki ga je vaše vozlišče poslalo in prejelo (sporočila na ravni protokola). Uporabno za odpravljanje težav z mesh in usmerjanjem.
- **Dnevniki aplikacije** — dnevnik diagnostike same aplikacije (Android *logcat*), vključno z opozorili, napakami in skladi klicev iz same aplikacije. To je običajno tisto, kar poročilo o napaki potrebuje.
- **Dnevniki naprave** — sprotni dnevniki, ki jih pošilja sam radio (enako kot na njegovih serijskih vratih), z iskanjem, barvami stopenj in izvozom. Najprej vklopite „Dnevnike za odpravljanje napak“ v varnostnih nastavitvah naprave. Prek Bluetootha deluje z vsakim firmwareom; prek Wi-Fi in USB samo z firmwareom MT_SW.
- **Zrcalo** — sprotni pogled na zaslon povezanega vozlišča z daljinskimi kontrolniki; glejte [Zrcalo](#zrcalo).

Zavihka **Paketi** in **Dnevniki aplikacije** imata vsak svoj gumb **izvozi** in ustvarita vsak svojo datoteko, tako da vzamete tisto, ki je pomembna — ali obe.

## Ogled paketov

Zavihek **Packets** (Paketi) prikazuje vsak zabeleženi paket; tapnite ga, da se razširi, vključno z dekodirano vsebino, če jo ima. Pod njegovo vrsto vnos pokaže, kako je bil radio povezan (**Bluetooth**, **Network**, **Serial** ali **Demo Mode**) in kdaj se je povezava začela, pri paketu, ki ga je radio slišal, preden se je aplikacija povezala, pa **Replayed by the radio**. Vnosi, zabeleženi z različico pred 2.8.7, teh podatkov ne prikazujejo.

- **Iskanje** — vpišite v **Iskanje v dnevnikih…**, da označite zadetke, in se med njimi premikate s puščicami.
- **Filtri** — dodajte lastne besedilne filtre ali izberite iz **Prednastavljenih filtrov**: ID vašega vozlišča, oddajni naslov `!ffffffff`, `decoded`, današnji datum in vsako ime vrat. Stikalo za ujemanje preklaplja med ujemanjem katerega koli filtra in ujemanjem vseh.
- **Settings** (Nastavitve) — ikona zobnika prikaže **Packet log** (Dnevnik paketov): od ene ure do enega leta, **Keep forever** (Hrani za vedno) ali **Don't store** (Ne shranjuj). Slednja po potrditvi izbriše shranjene pakete vseh radijev in ne shranjuje novih. Ponovna izbira obdobja dnevnik znova vklopi. Iz tega dnevnika nastajajo grafi vozlišč, sledi položaja in traceroute.
- **Clear Logs** (Počisti dnevnike) — ikona koša po potrditvi izbriše shranjene pakete vseh radijev. Novi paketi se še vedno shranjujejo.

V aplikacijah za Android in namizje ima vsak radio svoj dnevnik paketov. **Clear Logs** in **Don't store** jih izbrišeta vse. Krajše obdobje se takoj uporabi za radio, ki ga uporabljate, za dnevnik drugega radia pa v približno eni uri po preklopu nanj.

## Ogled dnevnikov aplikacije

Zavihek **Dnevniki aplikacije** prikaže najnovejše vrstice dnevnika samo **te aplikacije** — nikoli drugih aplikacij v vašem telefonu.

- **Iskanje** — vpišite v polje za iskanje, da filtrirate na ustrezne vrstice.
- **Filter stopenj** — čipi **V / D / I / W / E** preklapljajo vrstice Verbose, Debug, Info, Warn in Error. Tapnite stopnjo, da jo skrijete; tapnite znova, da se vrne. Vrstice Fatal so vedno prikazane.
- **Osveži** — ikona osveževanja znova prebere najnovejše dnevnike.

Vrstice z napakami in opozorili so obarvane, da težave izstopajo.

## Zrcalo

Zavihek **Zrcalo** prikaže zaslon povezanega vozlišča. Brez povezave piše **Ni povezave z napravo.**, kadar vozlišče ne sporoča zaslona, pa **Zrcaljenje zaslona zahteva novejši firmware**; smerni gumbi tudi v tem primeru pošiljajo tipke.

- **Zrcalo izklopljeno / Zrcaljenje** — stikalo zrcali zaslon neprekinjeno, **Osveži** pa pridobi en okvir. Na zaslonu e-tinte raje uporabite **Osveži**, ker se zaslon počasi posodablja.
- **Smerni gumbi** — puščice, **V redu** in **Nazaj** pritisnejo gumbe vozlišča.
- **Tipkovnica** — čip **Tipkovnica** zajame tipke: puščice se premikajo po meniju, Enter je V redu, Esc je nazaj, vtipkano besedilo pa pride do vozlišča. Na vozlišču brez dotikalne plošče tapnitev zrcaljenega zaslona prav tako preklopi način. Na vozlišču s podporo za dotik tapnitev ali dotik in držanje slike pošlje dotik, poteza pa pošlje eno smer.

Zrcaljenje se ustavi, ko zapustite zavihek, kontrolniki pa so na vozlišču v upravljanem načinu izklopljeni.

Zrcaljenje zahteva firmware novejši od 2.8.2 na vozlišču, ki poganja BaseUI. Vozlišča InkHUD se ne dajo zrcaliti, vozlišča Meshtastic UI (MUI) pa samo z firmwareom, zgrajenim z zrcaljenjem MUI, ki ga nobena izdaja ne vklopi, in samo na ploščah, ki lahko poganjajo tudi BaseUI. Vozlišče MUI pretaka prek ene povezave naenkrat, zato druga aplikacija ne dobi slike, dokler se prva ne ustavi.

## Izvoz

Tapnite ikono **prenos**, da shranite trenutne dnevnike v datoteko. Aplikacija najprej prikaže opozorilo o tem, kaj datoteka vsebuje — potrdite ga, nato izberite, kam datoteka gre, prek sistemskega izbirnika datotek. Datoteka je poimenovana s časovno oznako (na primer `meshtastic_logcat_20260701_143312.txt`), zato se ponovljeni izvozi nikoli ne prepišejo. Isto opozorilo varuje tudi izvoz zavihka **Paketi**. Po opozorilu aplikacija vpraša za obliko: besedilo ali JSON (isti podatki, brez ključev in gesel, v strukturirani obliki), za dnevnike paketov, dnevnike naprave in logcat.

Velik dnevnik paketov se shranjuje nekaj časa. Če se izvoz **Packets** ustavi na pol poti, se datoteka konča z **Export stopped early: older entries are missing** (Izvoz se je prezgodaj ustavil: manjkajo starejši vnosi). Izvozite znova, da dobite celoten dnevnik.

Datoteko priložite poročilu (glejte zgoraj, kam jo poslati).

> 🔒 **Zasebnost:** Izvozi samodejno **redigirajo** zasebne ključe, skrbniške ključe, seje z geslom in ključe PSK kanalov ter izpustijo surove bajte paketov. Vse drugo ostane — datoteka lahko vsebuje besedilo vaših sporočil, natančne lokacije in podrobnosti vozlišč. Pred javno delitvijo jo preberite in pri dvomu delite zasebno.

## Računalnik

Namizna aplikacija nima sistemskega logcata, zato zavihek **Dnevniki aplikacije** namesto tega prikaže dnevniški izpis, ki ga zajame sama aplikacija. Iskanje, filtriranje in izvoz delujejo enako. Izdaje zajemajo vrstice Info, Warn in Error; vrstice Verbose in Debug se pojavijo samo v razvojnih izdajah.

## Sorodne teme

- [Pomoč in dokumentacija v aplikaciji](help-and-docs) — branje te dokumentacije brez povezave znotraj aplikacije
- [Povezave](connections) — če je težava že pri povezavi z vozliščem
