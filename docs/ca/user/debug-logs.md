---
title: Registres de depuració
parent: Guia d'usuari
nav_order: 22
last_updated: 2026-12-27
description: View and export the app's own debug logs from inside the app, and attach a capture to a bug report to help diagnose bugs — no adb required.
aliases:
  - debug-logs
  - logcat
  - app-logs
  - bug-report
---

# Registres de depuració

Quan alguna cosa no funciona bé, els registres de depuració de l'aplicació són el més útil que podeu adjuntar a un informe d'error. MT_SW els pot capturar **per a vosaltres, des de dins de l'aplicació**: no cal `adb` ni cap eina d'ordinador per recollir-los.

Obriu el **Tauler de depuració** des de **Configuració → Avançat → Tauler de depuració**.

Si esteu obrint una incidència, exporteu els registres (vegeu [Exportació](#exportació)) i adjunteu el fitxer `.txt` a l'informe: els errors de MT_SW els informeu des de **Configuració → Informa d'un error o una idea** (el nostre Discord, grups i la malla); només quan l'error també passa a l'aplicació original el podeu informar al [seguidor d'incidències de Meshtastic-Android](https://github.com/meshtastic/Meshtastic-Android/issues). Una captura de registres que cobreix el moment del problema fa que «no funciona» es converteixi en quelcom que un desenvolupador pugui seguir de debò.

## Les tres pestanyes

El Tauler de depuració té quatre pestanyes (**Registres del dispositiu** és una addició de MT_SW):

- **Paquets** — el trànsit de la malla descodificat que el vostre node ha enviat i rebut (missatges a nivell de protocol). Útil per diagnosticar el comportament de la malla i l'encaminament.
- **Registres de l'aplicació** — el registre de diagnòstic propi de l'aplicació (*logcat* d'Android), inclosos avisos, errors i traces de pila de la mateixa aplicació. Normalment és el que necessita un informe d'error.
- **Registres del dispositiu** — registres en directe enviats pel mateix dispositiu de ràdio (els mateixos que pel seu port sèrie), amb cerca, colors per nivell i exportació. Activeu primer «Registres de depuració» a la configuració de seguretat del dispositiu. Per Bluetooth funciona amb qualsevol firmware; per Wi-Fi i USB només amb el firmware de MT_SW.
- **Mirall** — una vista en directe de la pantalla del node connectat amb controls remots; vegeu [Mirall](#mirall).

Les pestanyes **Paquets** i **Registres de l'aplicació** tenen cadascuna el seu botó **exporta** i generen el seu propi fitxer, així que podeu agafar el que us interessi, o tots dos.

## Veure paquets

La pestanya **Paquets** mostra cada paquet registrat; toqueu-ne un per desplegar-lo, inclosa la seva càrrega descodificada quan n’hi ha. Sota el seu tipus, una entrada mostra com s’ha connectat la ràdio (**Bluetooth**, **Network**, **Serial** o **Demo Mode**) i quan va començar aquella connexió, i **Reproduït per la ràdio** en un paquet que la ràdio va sentir abans que l’aplicació es connectés. Les entrades registrades per una versió anterior a la 2.8.7 no ho mostren.

- **Cerca** — escriviu a **Cerca als registres…** per ressaltar les coincidències, i passeu-hi amb les fletxes.
- **Filtres** — afegiu-hi els vostres propis filtres de text, o trieu dels **Filtres predefinits**: el vostre identificador de node, l'adreça de difusió `!ffffffff`, `decoded`, la data d'avui i cada nom de port. L'interruptor de coincidència alterna entre coincidir amb qualsevol filtre o amb tots.
- **Configuració** — la icona d’engranatge mostra **Registre de paquets**: d’una hora a un any, **Guarda-ho sempre** o **No guardis res**, que esborra els paquets guardats de totes les ràdios després de confirmar-ho i no en desa de nous. Triar un període de nou torna a activar el registre. Els gràfics dels nodes, els recorreguts de posició i els traceroutes es construeixen a partir d’aquest registre.
- **Esborra els registres** — la icona d’esborrar elimina els paquets guardats de totes les ràdios després de confirmar-ho. Els paquets nous es continuen desant.

A les aplicacions d’Android i d’escriptori, cada ràdio té el seu propi registre de paquets. **Esborra els registres** i **No guardis res** els esborren tots. Un període més curt s’aplica de seguida a la ràdio que feu servir, i al registre d’una altra ràdio en una hora aproximadament després de canviar-hi.

## Veure registres de l'aplicació

La pestanya **Registres de l'aplicació** mostra les línies de registre més recents **només d'aquesta aplicació** — mai d'altres aplicacions del telèfon.

- **Cerca** — escriviu al quadre de cerca per filtrar les línies coincidents.
- **Filtre per nivell** — les pastilles **V / D / I / W / E** activen o desactiven les línies Verbose, Debug, Info, Warn i Error. Toqueu un nivell per amagar-lo; torneu a tocar per recuperar-lo. Les línies Fatal sempre es mostren.
- **Actualitza** — la icona d'actualitzar torna a llegir els registres més recents.

Les línies d'error i d'avís es tenyeixen perquè els problemes destaquin.

## Mirall

La pestanya **Mirall** mostra la pantalla del node connectat. Diu **No connectat a cap dispositiu.** sense connexió, i **El mirall de pantalla necessita un firmware més nou** quan el node no informa d'una pantalla; en aquest cas la creu direccional igualment envia tecles.

- **Mirall apagat / Mirallant** — l'interruptor emet la pantalla de manera contínua, i **Actualitza** obté un sol fotograma. En una pantalla de tinta electrònica és millor **Actualitza**, perquè la pantalla s'actualitza a poc a poc.
- **Creu direccional** — les tecles de fletxa, **OK** i **Enrere** premen els botons del node.
- **Teclat** — la pastilla **Teclat** captura les tecles: les fletxes navegen, Enter és OK, Esc és enrere, i el text escrit arriba al node. En un node sense panell tàctil, tocar la pantalla reflectida també l'activa o desactiva. En un node amb tàctil, un toc o mantenir premut sobre la imatge envia un toc, i un lliscament envia una direcció.

El mirall s'atura quan sortiu de la pestanya, i els controls estan apagats en un node gestionat.

El mirall necessita un firmware més nou que 2.8.2 en un node que fa servir BaseUI. Els nodes InkHUD no es poden reflectir, i els nodes de la interfície de Meshtastic (MUI) només amb un firmware compilat amb el mirall de MUI, que cap publicació activa, i només en plaques que també poden executar BaseUI. Un node MUI emet a una sola connexió alhora, així que una segona aplicació no rep imatge fins que s'atura la primera.

## Exportació

Toqueu la icona de **descàrrega** per desar els registres actuals en un fitxer. L'aplicació mostra primer un avís sobre el que conté el fitxer — confirmeu-lo, i després trieu on va el fitxer amb el selector de fitxers del sistema. El fitxer porta com a nom una marca de temps (per exemple `meshtastic_logcat_20260701_143312.txt`), perquè les exportacions repetides mai no se sobreescriguin entre elles. El mateix avís protegeix l'exportació de la pestanya **Paquets**. Després de l'avís, l'aplicació demana el format: text o JSON (les mateixes dades, sense claus ni contrasenyes, en forma estructurada), per als registres de paquets, els registres del dispositiu i el logcat.

Un registre de paquets gran triga una mica a desar-se. Si una exportació de **Paquets** s’atura a mitges, el fitxer acaba amb **Exportació aturada abans d’hora: falten les entrades més antigues**. Torneu a exportar per obtenir el registre complet.

Adjunteu aquest fitxer a l'informe (vegeu més amunt on enviar-lo).

> 🔒 **Privacitat:** Les exportacions **censuren** automàticament les claus privades, les claus d'administració, les contrasenyes de sessió i les PSK dels canals, i suprimeixen els bytes bruts dels paquets. Tot el demés es queda — el fitxer pot contenir el text dels vostres missatges, ubicacions precises i dades dels nodes. Llegiu-lo abans de compartir-lo públicament, i compartiu-lo en privat si us queda cap dubte.

## Ordinador

L'aplicació d'escriptori no té logcat del sistema, així que la pestanya **Registres de l'aplicació** mostra en el seu lloc la sortida de registre capturada de la mateixa aplicació. La cerca, el filtratge i l'exportació funcionen de la mateixa manera. Les versions publicades capturen les línies Info, Warn i Error; les línies Verbose i Debug només apareixen en les versions de desenvolupament.

## Temes relacionats

- [Ajuda i documentació de l'aplicació](help-and-docs) — llegir aquesta documentació sense connexió dins de l'aplicació
- [Connexions](connections) — si el problema és connectar-se al node en primer lloc
