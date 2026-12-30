---
title: Hibakereső naplók
parent: Felhasználói útmutató
nav_order: 22
last_updated: 2026-12-27
description: View and export the app's own debug logs from inside the app, and attach a capture to a bug report to help diagnose bugs — no adb required.
aliases:
  - debug-logs
  - logcat
  - app-logs
  - bug-report
---

# Hibakereső naplók

Ha valami nem úgy működik, ahogy kellene, az alkalmazás hibakereső naplói a leghasznosabb dolog, amit csatolhatsz egy hibajelentéshez. Az MT_SW **az alkalmazáson belülről, helyetted** tudja rögzíteni őket — nincs szükséged `adb`-re vagy semmilyen asztali eszközre a gyűjtéshez.

Nyisd meg a **Hibakereső panelt** a **Beállítások → Speciális → Hibakereső panel** menüpontból.

Ha hibát jelentesz, exportáld a naplóidat (lásd [Exportálás](#exportálás)), és csatold a `.txt` fájlt a jelentésedhez: az MT_SW hibáit a **Beállítások → Hiba vagy ötlet jelentése** menüpontján keresztül jelezd (a Discordunkon, a csoportokban és a meshen); csak akkor jelentheted a [Meshtastic-Android hibakövetőjében](https://github.com/meshtastic/Meshtastic-Android/issues), ha a hiba az eredeti alkalmazásban is előfordul. Egy olyan naplórögzítés, amely lefedi a probléma pillanatát, a „nem működik” üzenetből olyan dolgot csinál, amit a fejlesztő valóban nyomon tud követni.

## A három fül

A Hibakereső panelnek négy füle van (az **Eszközök naplói** az MT_SW saját kiegészítése):

- **Csomagok** — a csomópontodnak küldött és tőle kapott dekódolt mesh-forgalom (protokollszintű üzenetek). Hasznos a mesh- és útvonalazási viselkedés hibáinak felderítéséhez.
- **Alkalmazásnaplók** — az alkalmazás saját diagnosztikai naplója (Android *logcat*), beleértve az alkalmazás figyelmeztetéseit, hibáit és veremkiíratásait. Ez általában az, amire egy hibajelentéshez szükség van.
- **Eszközök naplói** — az eszköz által küldött élő naplók (ugyanazok, mint a soros portján), kereséssel, szintszínekkel és exporttal. Először engedélyezd a „Hibakeresési naplók” opciót az eszköz biztonsági beállításaiban. Bluetoothon bármilyen firmware-rel működik; Wi-Fi-n és USB-n csak MT_SW firmware-rel.
- **Tükör** — a csatlakoztatott csomópont képernyőjének élő nézete távirányítással; lásd [Tükör](#tükör).

A **Csomagok** és az **Alkalmazásnaplók** fülnek saját **exportáló** gombjuk van, és külön fájlt készítenek, így azt töltheted le, ami fontos — vagy mindkettőt.

## Csomagok megtekintése

A **Csomagok** fül minden naplózott csomagot listáz; koppintson egyre a kinyitáshoz, beleértve a dekódolt tartalmat, ha van. A típusa alatt egy bejegyzés megmutatja, hogyan volt csatlakoztatva a rádió (**Bluetooth**, **Hálózat**, **Soros** vagy **Demó mód**), és mikor kezdődött a kapcsolat, valamint a **Rádió újrajátszotta** jelzést arra a csomagra, amelyet a rádió az alkalmazás csatlakozása előtt hallott. A 2.8.7 előtti verzió által naplózott bejegyzések ezeket nem mutatják.

- **Keresés** — írj a **Keresés a naplókban…** mezőbe a találatok kiemeléséhez, a nyilakkal pedig lépkedhetsz közöttük.
- **Szűrők** — adj hozzá saját szöveges szűrőket, vagy válassz a **Előre beállított szűrők** közül: a saját csomópontazonosítódat, a szórási címet `!ffffffff`, a `decoded` szót, a mai dátumot, és minden portnevet. Az egyező kapcsoló váltja, hogy bármelyik szűrőnek vagy az összesnek kell-e megfelelnie.
- **Beállítások** — a fogaskerék ikon a **Csomagnapló** beállítást mutatja: egy órától egy évig, **Örökké tárolja**, vagy **Ne tárolja**, ami a megerősítés után törli az összes rádió mentett csomagjait, és nem ment újakat. Az időszak újbóli kiválasztása visszakapcsolja a naplót. A csomópont-grafikonok, a pozícióútvonalak és a traceroute-ok ebből a naplóból készülnek.
- **Naplók törlése** — a törlés ikon a megerősítés után eltávolítja az összes rádió mentett csomagjait. Az új csomagok továbbra is mentődnek.

Az Android- és asztali alkalmazásban minden rádiónak saját csomagnaplója van. A **Naplók törlése** és a **Ne tárolja** mindet törli. A rövidebb időszak azonnal érvényes a használt rádióra, a másik rádió naplójára pedig a váltás után nagyjából egy órán belül.

## Alkalmazásnaplók megtekintése

Az **Alkalmazásnaplók** fül csak **ennek az alkalmazásnak** a legutóbbi naplósorait mutatja — a telefonodon lévő más alkalmazásokét soha.

- **Keresés** — írj a keresőmezőbe, hogy csak a megfelelő sorok maradjanak.
- **Szintszűrő** — a **V / D / I / W / E** gombok be- és kikapcsolják a Verbose, Debug, Info, Warn és Error sorokat. Koppints egy szintre, hogy elrejtsd; koppints újra, hogy visszakerüljön. A Fatal sorok mindig láthatók.
- **Frissítés** — a frissítés ikon újraolvassa a legfrissebb naplókat.

A hiba- és figyelmeztető sorok színezve vannak, hogy a problémák kiemelkedjenek.

## Tükör

A **Tükör** fül a csatlakoztatott csomópont képernyőjét mutatja. Ha nincs kapcsolat, a **Nincs csatlakoztatva eszközhöz.** üzenet látszik; ha a csomópont nem jelent kijelzőt, a **A képernyő-tükrözéshez újabb firmware kell** üzenet jelenik meg — ilyenkor is küldenek billentyűket az iránypad.

- **Tükör ki / Tükrözés** — a kapcsoló folyamatosan továbbítja a képernyőt, a **Frissítés** pedig egy képkockát hoz le. E-papír kijelzőn inkább a **Frissítés** gombot használd, mert a képernyő lassan frissül.
- **Iránypad** — a nyílbillentyűk, az **OK** és a **Vissza** a csomópont gombjait nyomják meg.
- **Billentyűzet** — a **Billentyűzet** gomb elfogja a billentyűket: a nyilak navigálnak, az Enter az OK, az Esc a vissza, és a begépelt szöveg eljut a csomóponthoz. Érintőpanel nélküli csomóponton a tükrözött képernyőre koppintva is ki-be kapcsolható. Érintésre képes csomóponton a képre koppintás vagy lenyomva tartás érintést küld, a húzás pedig egy irányt.

A tükrözés leáll, amint elhagyod a fület, és a vezérlők ki vannak kapcsolva felügyelt csomóponton.

A tükrözéshez a BaseUI-t futtató csomóponton 2.8.2-nél újabb firmware kell. Az InkHUD-csomópontokat nem lehet tükrözni, a Meshtastic UI (MUI) csomópontokat pedig csak olyan firmware-rel, amelyet MUI-tükrözéssel építettek, és amelyet egyetlen kiadás sem engedélyez, és csak olyan kártyákon, amelyek a BaseUI-t is tudják futtatni. Az MUI-csomópont egyszerre egy kapcsolaton keresztül továbbít, ezért egy második alkalmazás csak akkor kap képet, ha az első leáll.

## Exportálás

Koppints a **letöltés** ikonra az aktuális naplók fájlba mentéséhez. Az alkalmazás először figyelmeztetést mutat arról, mit tartalmaz a fájl — erősítsd meg, majd a rendszer fájlválasztóján keresztül válaszd ki, hová kerüljön a fájl. A fájl neve időbélyeget kap (például `meshtastic_logcat_20260701_143312.txt`), így az ismételt exportok sosem írják felül egymást. Ugyanez a figyelmeztetés védi a **Csomagok** fül exportját is. A figyelmeztetés után az alkalmazás a formátumot kérdezi: szöveg vagy JSON (ugyanazok az adatok, kulcsok és jelszavak nélkül, strukturált formában), a csomagnaplókhoz, az eszköznaplókhoz és a logcathez.

A nagy csomagnapló mentése eltarthat egy ideig. Ha a **Csomagok** exportálása félúton leáll, a fájl ezzel a sorral végződik: **Az export idő előtt leállt: a régebbi bejegyzések hiányoznak**. Exportálja újra, hogy a teljes napló megkapja.

Csatold ezt a fájlt a jelentésedhez (lásd fent, hova küldd).

> 🔒 **Adatvédelem:** Az exportok automatikusan **kitakarják** a privát kulcsokat, az adminkulcsokat, a munkamenet-jelszavakat és a csatorna-PSK-kat, és elnyomják a nyers csomagbájtokat. Minden más megmarad — a fájl tartalmazhatja az üzenetszövegeidet, a pontos helyeidet és a csomópontok adatait. Nyilvános megosztás előtt olvasd el, és ha bármi kétséges, csak privátban oszd meg.

## Asztali gép

Az asztali alkalmazásnak nincs rendszerszintű logcatje, ezért az **Alkalmazásnaplók** fül az alkalmazás saját rögzített naplókimenetét mutatja. A keresés, a szűrés és az export ugyanúgy működik. A kiadási verziók az Info, Warn és Error sorokat rögzítik; a Verbose és Debug sorok csak fejlesztői verziókban jelennek meg.

## Kapcsolódó témák

- [Súgó és beépített dokumentáció](help-and-docs) — ennek a dokumentációnak az offline olvasása az alkalmazáson belül
- [Csatlakozások](connections) — ha az a probléma, hogy egyáltalán nem tudsz csatlakozni a csomópontodhoz
