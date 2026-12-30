---
title: Jurnalele de depanare
parent: Ghidul utilizatorului
nav_order: 22
last_updated: 2026-12-27
description: View and export the app's own debug logs from inside the app, and attach a capture to a bug report to help diagnose bugs — no adb required.
aliases:
  - debug-logs
  - logcat
  - app-logs
  - bug-report
---

# Jurnalele de depanare

Când ceva nu funcționează corect, jurnalele de depanare ale aplicației sunt cel mai util lucru pe care îl puteți atașa unui raport de eroare. MT_SW le poate strânge **pentru dvs., din interiorul aplicației** — nu aveți nevoie de `adb` sau de alte unelte de computer ca să le adunați.

Deschideți **Panoul de depanare** din **Setări → Avansate → Panoul de depanare**.

Dacă deschideți o sesizare, exportați jurnalele (consultați [Exportarea](#exportarea)) și atașați fișierul `.txt` la raport: raportați erorile MT_SW prin **Setări → Raportați o eroare sau o idee** (serverul nostru Discord, grupurile și rețeaua mesh); doar dacă eroarea apare și în aplicația originală o puteți raporta pe [lista de probleme Meshtastic-Android](https://github.com/meshtastic/Meshtastic-Android/issues). O captură de jurnal care acoperă momentul problemei transformă „nu funcționează” într-o problemă pe care un dezvoltator o poate urmări efectiv.

## Cele trei file

Panoul de depanare are patru file (**Jurnalele dispozitivului** este o adăugire MT_SW):

- **Pachete** — traficul mesh decodat pe care nodul l-a trimis și primit (mesaje la nivel de protocol). Util pentru depanarea comportamentului rețelei mesh și al rutării.
- **Jurnalele aplicației** — jurnalul de diagnostic al aplicației (*logcat* pe Android), inclusiv avertismentele, erorile și urmele de stivă ale aplicației. De obicei acesta este ce trebuie unui raport de eroare.
- **Jurnalele dispozitivului** — jurnale în timp real trimise chiar de dispozitivul radio (aceleași ca pe portul său serial), cu căutare, culori pe niveluri și export. Activați mai întâi „Jurnale de depanare” în setările de securitate ale dispozitivului. Prin Bluetooth funcționează cu orice firmware; prin Wi-Fi și USB doar cu firmware MT_SW.
- **Oglindă** — o vizualizare în timp real a ecranului nodului conectat, cu comenzi de la distanță; consultați [Oglinda](#oglinda).

Filele **Pachete** și **Jurnalele aplicației** au fiecare propriul buton de **export** și produc fiecare propriul fișier, deci puteți lua oricare este relevant — sau pe amândouă.

## Vizualizarea pachetelor

Fila **Packets** listează fiecare pachet înregistrat; atingeți unul pentru a-l extinde, inclusiv conținutul decodat, dacă există. Sub tipul lui, o intrare arată cum a fost conectat radioul (**Bluetooth**, **Network**, **Serial** sau **Demo Mode**) și când a început conexiunea, iar pentru un pachet auzit de radio înainte de conectarea aplicației apare **Replayed by the radio**. Intrările înregistrate de o versiune anterioară 2.8.7 nu afișează aceste date.

- **Căutare** — scrieți în **Căutați în jurnale…** pentru a evidenția potrivirile și treceți între ele cu săgețile.
- **Filtre** — adăugați propriile filtre de text sau alegeți din **Filtre prestabilite**: ID-ul propriului nod, adresa de difuzare `!ffffffff`, `decoded`, data de azi și fiecare nume de port. Comutatorul de potrivire alternează între a se potrivi cu oricare filtru și a se potrivi cu toate.
- **Settings** (Setări) — pictograma roată arată **Packet log** (Jurnal pachete): de la o oră la un an, **Keep forever** (Păstrează mereu) sau **Don't store** (Nu stoca). Aceasta din urmă șterge, după confirmare, pachetele salvate ale tuturor radiourilor și nu mai salvează altele noi. Alegerea din nou a unei perioade reactivează jurnalul. Graficele nodurilor, traseele de poziție și traceroute-urile se construiesc din acest jurnal.
- **Clear Logs** (Șterge jurnalele) — pictograma de gunoi șterge, după confirmare, pachetele salvate ale tuturor radiourilor. Pachetele noi se salvează în continuare.

În aplicațiile Android și desktop, fiecare radio are propriul jurnal de pachete. **Clear Logs** și **Don't store** le șterg pe toate. O perioadă mai scurtă se aplică imediat radioului pe care îl folosiți și jurnalului altui radio, în aproximativ o oră de la trecerea la el.

## Vizualizarea jurnalelor aplicației

Fila **Jurnalele aplicației** arată cele mai recente linii din jurnal doar ale **acestei aplicații** — niciodată ale altor aplicații de pe telefon.

- **Căutare** — scrieți în caseta de căutare pentru a filtra liniile potrivite.
- **Filtru după nivel** — cipurile **V / D / I / W / E** activează sau dezactivează liniile Verbose, Debug, Info, Warn și Error. Atingeți un nivel pentru a-l ascunde; atingeți din nou pentru a-l readuce. Liniile Fatal se afișează mereu.
- **Reîmprospătare** — pictograma de reîmprospătare recitește cele mai recente jurnale.

Liniile de eroare și avertisment sunt colorate, ca problemele să iasă în evidență.

## Oglinda

Fila **Oglinda** arată ecranul nodului conectat. Scrie **Nu sunteți conectat la un dispozitiv.** când nu există conexiune și **Oglindirea ecranului necesită un firmware mai nou** când nodul nu raportează un afișaj; în acest caz, D-pad-ul trimite totuși tastele.

- **Oglindă oprită / Se oglindește** — comutatorul transmite ecranul continuu, iar **Reîmprospătați** aduce un singur cadru. Pe un afișaj e-ink, preferați **Reîmprospătați**, pentru că ecranul se actualizează lent.
- **D-pad** — tastele săgeată, **OK** și **Înapoi** apasă butoanele nodului.
- **Tastatura** — cipul **Tastatura** capturează tastele: săgețile navighează, Enter este OK, Esc este înapoi, iar textul scris ajunge la nod. Pe un nod fără panou tactil, atingerea ecranului oglindit îl comută și pe acesta. Pe un nod cu ecran tactil, o atingere sau o apăsare prolungată pe imagine trimite o atingere, iar un gest de glisare trimite o direcție.

Oglindirea se oprește când părăsiți fila, iar comenzile sunt dezactivate pe un nod gestionat.

Oglindirea necesită un firmware mai nou de 2.8.2 pe un nod care rulează BaseUI. Nodurile InkHUD nu pot fi oglindite, iar nodurile Meshtastic UI (MUI) doar cu firmware compilat cu oglindire MUI, pe care nicio versiune nu o activează, și doar pe plăci care pot rula și BaseUI. Un nod MUI transmite către o singură conexiune la un moment dat, deci o a doua aplicație nu primește imagine până nu se oprește prima.

## Exportarea

Atingeți pictograma **descărcare** pentru a salva jurnalele curente într-un fișier. Aplicația afișează mai întâi un avertisment despre conținutul fișierului — confirmați-l, apoi alegeți unde se salvează fișierul prin selectorul de fișiere al sistemului. Fișierul are un nume cu data și ora (de exemplu `meshtastic_logcat_20260701_143312.txt`), ca exporturile repetate să nu se suprascrie niciodată. Același avertisment protejează și exportul din fila **Pachete**. După avertisment, aplicația cere formatul: text sau JSON (aceleași date, fără chei și parole, într-o formă structurată), pentru jurnalele de pachete, jurnalele dispozitivului și logcat.

Un jurnal mare de pachete durează ceva până se salvează. Dacă un export **Packets** se oprește la jumătate, fișierul se termină cu **Export stopped early: older entries are missing** (Export oprit devreme: lipsesc intrările mai vechi). Exportați din nou pentru a obține tot jurnalul.

Atașați acel fișier la raport (vezi mai sus unde să-l trimiteți).

> 🔒 **Confidențialitate:** Exporturile **ascund automat** cheile private, cheile de administrare, parolele de sesiune și PSK-urile canalelor și elimină octeții brut ai pachetelor. Restul rămâne — fișierul poate conține textul mesajelor dvs., locații exacte și detalii despre noduri. Citiți-l înainte de a-l distribui public și trimiteți-l în privat dacă aveți vreo îndoială.

## Computer

Aplicația pentru computer nu are logcat-ul sistemului, deci fila **Jurnalele aplicației** arată în schimb ieșirea jurnalului capturat de aplicație. Căutarea, filtrarea și exportul funcționează la fel. Versiunile de lansare captează liniile Info, Warn și Error; liniile Verbose și Debug apar doar în versiunile de dezvoltare.

## Subiecte înrudite

- [Ajutor și documentație în aplicație](help-and-docs) — citirea acestei documentații offline, în aplicație
- [Conexiuni](connections) — dacă problema este conectarea la nodul dvs. în primul rând
