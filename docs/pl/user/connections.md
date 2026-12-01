---
title: Połączenia
parent: Przewodnik użytkownika
nav_order: 2
last_updated: 2026-11-21
description: Połącz telefon lub komputer z radiem przez Bluetooth, USB, TCP/IP lub WebSocket.
aliases:
  - bluetooth
  - usb
  - tcp
  - websocket
  - pairing
---

# Połączenia

MT_SW_APP obsługuje kilka metod komunikacji między telefonem lub komputerem a radiem.

## Bluetooth (BLE)

Bluetooth Low Energy to domyślna i najczęstsza metoda połączenia na Androidzie.

### Parowanie radia

1. Włącz radio. Większość radiów ogłasza się przez Bluetooth zaraz po uruchomieniu — nie trzeba wchodzić w żaden tryb parowania. Radia z kolorowym ekranem dotykowym są dostarczane z wyłączonym Bluetooth, więc najpierw włącz go z menu na ekranie samego radia.
2. Otwórz aplikację i przejdź do zakładki **Połącz**.
3. Dotknij **Skanuj w poszukiwaniu urządzeń Bluetooth** — pobliskie radia MT_SW pojawią się na liście.
4. Wybierz swoje radio z listy.
5. Android poprosi o sparowanie. Jeśli Twoje radio ma ekran, pokaże on sześciocyfrowy PIN — wpisz go w oknie Androida. Jeśli radio nie ma ekranu, PIN to `123456`.

![Skanowanie urządzeń Bluetooth, z wykrytym radiem na liście](../../assets/screenshots/connections_bluetooth_scan.png)

### Łączenie z kodu QR lub tagu NFC

Niektóre węzły mają kod połączenia, wydrukowany na naklejce albo pokazany na ekranie węzła. Zeskanuj go aparatem telefonu albo otwórz przycisk pływający na karcie **Połącz**, dotknij **Zeskanuj kod połączenia (kod QR)** i skieruj aparat na kod. Tym samym przyciskiem można też wkleić link jako adres URL. Kod może pochodzić także z tagu NFC: przyłóż telefon do tagu z linkiem w postaci `meshtastic://meshtastic/connections` albo najpierw wybierz z przycisku **Zeskanuj kod połączenia (NFC)**. Aplikacja zapyta, czy się połączyć, i pokaże adres węzła oraz jego PIN do parowania, jeśli kod go zawiera. Dotknij **Połącz**, a aplikacja skopiuje PIN i sparuje urządzenia. Do Androida 16 aplikacja sama wpisuje PIN, a jeśli Android to odrzuci, o PIN pyta okno parowania; na Androidzie 17 okno parowania o niego prosi i trzeba go wkleić. Opcja MT_SW: jeśli włączysz menu importu w górnym pasku (Ustawienia, Funkcje MT_SW), to samo menu jest przyciskiem plus u góry karty **Połącz** zamiast przycisku pływającego. Na iPhonie/iPadzie menu skanuje aparatem (iOS poprosi o zgodę na aparat) albo przyjmuje link wklejony jako adres URL; tagów NFC tam nie ma.

Zeskanowany kod, który nie jest kodem połączenia mesh, albo kod z adresem nieobsługiwanym przez aplikację, pokazuje „Ten kod nie jest kodem połączenia mesh.” i nie połączy z niczym. Adres sieciowy musi mieć nazwę hosta, a adres USB nazwę portu. PIN w kodzie, który nie jest sześcioma cyframi od 100000 do 999999 (czyli bez zera na początku), jest pomijany, a parowanie pyta o niego jak zwykle.

Metodę parowania możesz zmienić, lub włączyć Bluetooth w radiu dostarczanym z wyłączonym, w **Ustawienia → Konfiguracja urządzenia → Bluetooth** — zobacz [Ustawienia — Radio i użytkownik](settings-radio-user). Więcej informacji znajdziesz w [konfiguracji Bluetooth](https://meshtastic.org/docs/configuration/radio/bluetooth) na meshtastic.org.

Użyj selektora transportu — rzędu przycisków segmentowych pod kartą połączenia — aby przełączać się między transportami Bluetooth, Sieć i USB (aktywny jest jeden naraz):

![Ekran połączeń z selektorem transportu pokazującym Bluetooth, Sieć i USB](../../assets/screenshots/connections_transport_filters.png)

Na sprzęcie bez Bluetooth LE w selektorze nie ma **Bluetooth**, a na sprzęcie bez hosta USB nie ma **USB**. Gdy zostaje tylko **Sieć**, selektor jest ukryty.

> 💡 **Wskazówka:** Jeśli Twoje radio się nie pojawia, sprawdź, czy nie jest już połączone z innym telefonem lub czy nie jest poza zasięgiem.

Ekran nazywa wszystko, co po stronie aplikacji blokuje skanowanie, i podaje sposób naprawy:

| Co widzisz | Co to znaczy |
|---|---|
| Karta z prośbą o **Pobliskie urządzenia** | Uprawnienie nie zostało przyznane. **Przyznaj uprawnienie** je zgłasza; gdy Android przestanie pytać, przycisk zmienia się na **Otwórz ustawienia**. |
| **Bluetooth jest wyłączony** | Adapter jest wyłączony — karta otwiera ustawienia Bluetooth. |
| **Skanowanie Bluetooth wymaga też usług lokalizacji** | Tylko Android 11 i starsze: uprawnienie jest nadane, ale systemowy przełącznik lokalizacji jest wyłączony. |
| Brak karty oraz **Nie widziano urządzeń Bluetooth** pod nagłówkiem | Nic po tej stronie nie blokuje skanowania. Radio jest poza zasięgiem, wyłączone lub już połączone gdzie indziej. |

Wyjaśnienie znajduje się na tej karcie, a nie w kontrolce skanowania: dotknięcie **Skanuj w poszukiwaniu urządzeń Bluetooth** po jednokrotnym odmówieniu ponownie pyta Androida bezpośrednio.

Kod połączenia dla urządzenia, z którym jesteś połączony, możesz wydrukować: na karcie połączenia dotknij **Drukuj etykietę**. Drukarka etykiet Niimbot D110 wydrukuje nazwy i identyfikator urządzenia obok kodu. Działa na Androidzie, komputerze i iPhonie/iPadzie dla urządzenia połączonego przez Bluetooth lub sieć; połączenie USB nie ma kodu do udostępnienia.

> 🔒 **Bezpieczeństwo:** jeśli urządzenie jest połączone przez Bluetooth i paruje się stałym PIN-em od 100000 do 999999, kod zawiera ten PIN i każdy, kto zeskanuje etykietę, może się sparować. Wyłącz **Dołącz PIN parowania**, aby wydrukować sam adres. PIN nigdy nie jest drukowany jako tekst, a aplikacja go nie ustawia ani nie zmienia.

### Tryb przezroczysty

Urządzenie w trybie przezroczystym jest radiem dla innego programu, np. meshtasticd. Przekazuje mu surowe ramki LoRa i nie robi nic więcej, więc wiadomości, pozycje, aktualizacje węzłów i zdalne zarządzanie z aplikacji nie działają.

<<<<<<< ours
Po połączeniu z takim urządzeniem aplikacja pokazuje komunikat z dwoma przyciskami:
||||||| base
| Icon | State              | Opis                                                                                                                    |
| ---- | ------------------ | ----------------------------------------------------------------------------------------------------------------------- |
| 🟢   | Połączony          | Active link to the node. The badge shows the transport in use: Bluetooth, Wi-Fi, or USB |
| 🟠   | Łączenie           | Handshake in progress                                                                                                   |
| 🔴   | Rozłączono         | No active connection. The app retries automatically, with a growing delay between attempts              |
| 🟡   | Urządzenie uśpione | The node is in light sleep. The app is waiting for it to wake and reconnect, not failing                |
=======
| Icon | State              | Opis                                                                                                                                  |
| ---- | ------------------ | ------------------------------------------------------------------------------------------------------------------------------------- |
| 🟢   | Połączony          | Active link to the node. The badge shows the transport in use: Bluetooth, Wi-Fi, or USB               |
| 🟠   | Łączenie           | Connecting, loading the node's config and node list, or reconnecting after a drop with a countdown to the next attempt                |
| 🔴   | Rozłączono         | No active connection, or the app stopped trying after a failure. Tap **Connect** to try again                         |
| 🟡   | Urządzenie uśpione | A power-saving node dropped its Bluetooth link to sleep. The app is waiting for it to wake and reconnect, not failing |
>>>>>>> up

- **Wyłącz** wyłącza tryb przezroczysty i nie zmienia innych ustawień LoRa. Program, który używał urządzenia jako radia, przestanie działać.
- **Zostaw włączony** zamyka komunikat. Na karcie **Połącz** zostaje informacja **Tryb przezroczysty jest włączony**; dotknij jej, aby otworzyć komunikat ponownie.

Przy włączonym trybie nie można wysyłać wiadomości ani reakcji. Ustawienie można też zmienić w **Ustawienia → LoRa**, na karcie ustawień zaawansowanych.

### Stan połączenia

<<<<<<< ours
Ikona zakładki **Połącz** na pasku nawigacji pokazuje stan połączenia kolorem:
||||||| base
Over Bluetooth, the status line names the step in progress: looking for the radio, pairing, connecting to the radio, checking the radio, setting up the connection, then loading its config and node list. A step that finishes in under half a second is skipped rather than flashed. When an attempt fails, a line under it says why, and the status line counts down to the next attempt:
=======
The status line names the step in progress: connecting to the radio, then loading its config and its node list. A step that lasts under half a second is skipped rather than flashed. After a drop it counts down to the next attempt. When an attempt fails, a line under it says why:
>>>>>>> up

| Ikona | Stan | Opis |
|------|-------|-------------|
| 🟢 | Połączony | Aktywne łącze z radiem. Znaczek pokazuje używany transport: Bluetooth, Wi-Fi lub USB |
| 🟠 | Łączenie | Trwa uzgadnianie połączenia |
| 🔴 | Rozłączono | Brak aktywnego połączenia. Aplikacja ponawia próby automatycznie, z rosnącym odstępem między próbami |
| 🟡 | Urządzenie śpi | Radio jest w lekkim uśpieniu — aplikacja czeka, aż się obudzi i połączy ponownie, a nie zawodzi |

To cztery stany, które modeluje aplikacja. „Urządzenie śpi” jest normalne w konfiguracjach oszczędzających energię i nie wymaga żadnego działania.

Podczas łączenia wskaźnik stanu pokazuje bieżący stan połączenia — dotknij **Zatrzymaj łączenie**, aby przerwać próbę:

![Stan łączenia](../../assets/screenshots/connections_connecting.png)

Przez Bluetooth wiersz stanu podaje, co aplikacja robi w danej chwili: szuka radia, paruje, łączy się z radiem, sprawdza radio, przygotowuje połączenie, a potem wczytuje ustawienia i listę węzłów. Krok, który trwa krócej niż pół sekundy, jest pomijany, żeby napis nie migał. Gdy próba się nie uda, linijka pod spodem mówi dlaczego, a wiersz stanu odlicza czas do następnej próby:

| Komunikat | Co zrobić |
|---|---|
| Nie znaleziono radia | Włącz radio i podejdź bliżej. |
| Nie udało się połączyć | Odłącz radio od innej aplikacji lub urządzenia. Jeśli to nie pomaga, podejdź bliżej albo usuń radio w ustawieniach Bluetooth i sparuj je od nowa. |
| Radio wymaga sparowania | Sparuj, gdy system o to poprosi, kodem PIN z ekranu radia albo jego stałym PIN-em, jeśli jest ustawiony. |
| Radio odrzuciło połączenie | Zwykle brakuje sparowania: spróbuj jeszcze raz i wpisz PIN, gdy zostaniesz o to poproszony. |
| Parowanie nie powiodło się | Sprawdź PIN i sparuj ponownie. |
| Połączenie zostało przerwane | Podejdź bliżej. Aplikacja próbuje dalej. |
| Bluetooth jest wyłączony | Włącz go. Na Androidzie 11 i starszym komunikat wspomina też o lokalizacji, której skanowanie tam potrzebuje. |

Systemowy tekst błędu trafia tylko do dziennika aplikacji, a nie na kartę.

Gdy radio jest połączone, karta połączenia pokazuje jego nazwę i wersję oprogramowania, siłę sygnału przez Bluetooth oraz ustawienie modemu LoRa i region, na przykład „Long Range - Fast · United States”. Radio z własnymi ustawieniami modemu pokazuje **Własne** zamiast ustawienia. Dotknij wiersza z ustawieniem, aby otworzyć ekran LoRa.

Gdy nie wybrano jeszcze radia, karta połączenia pokazuje **Nie wybrano urządzenia**. Panel, w którym nie ma czego wyświetlić, mówi o tym pod swoim nagłówkiem, z podpowiedzią:

| Panel | Co pokazuje |
|---|---|
| Bluetooth | **Nie widziano urządzeń Bluetooth** oraz „Upewnij się, że jesteś w zasięgu urządzenia.” Rozpocznij skanowanie z nagłówka. |
| Sieć | **Nie widziano urządzeń sieciowych** oraz „Upewnij się, że jesteś połączony z tą samą siecią co urządzenie.” Pokazywane tylko wtedy, gdy nic nie zostało wykryte, a **Ostatnie urządzenia sieciowe** są puste. **Dodaj urządzenie ręcznie…** pozostaje pod spodem. |
| USB | **Nie wykryto urządzeń USB** oraz „Podłącz urządzenie kablem danych USB, aby użyć portu szeregowego.” |

### Rozwiązywanie problemów z Bluetooth

- **Nie znaleziono radia:** Wyłącz Bluetooth i włącz go ponownie. W Androidzie 11 i starszych sprawdź też, czy systemowe usługi lokalizacji są włączone — te wersje nie zwracają wyników skanowania bez nich.
- **Nie udało się uruchomić skanowania Bluetooth:** Spróbuj ponownie, a jeśli problem się powtarza, wyłącz i włącz Bluetooth.
- **Połączenie się rozłącza:** Zbliż się do radia; sprawdź, czy nie ma zakłóceń.
- **Parowanie nie powiodło się lub nie zostało ukończone:** Sprawdź, czy uprawnienie **Pobliskie urządzenia** jest przyznane, a następnie sparuj ponownie.
- **Parowanie odrzucone:** Zapomnij urządzenie w ustawieniach Bluetooth Androida i spróbuj ponownie.
- **Nie udało się nawiązać stabilnego połączenia po wielokrotnych próbach:** Aplikacja przestała ponawiać po trzech nieudanych uzgodnieniach — radio, które tu ciągle zawodzi, zwykle zawiesza się przy ponownym połączeniu. Wyłącz i włącz zasilanie radia, a następnie dotknij go ponownie w zakładce **Połącz**, aby rozpocząć nową próbę.

## USB szeregowe

Połączenia USB to przewodowa alternatywa, przydatna na komputerze lub gdy Bluetooth jest niedostępny.

### Konfiguracja

1. Podłącz radio do telefonu kablem USB do transmisji danych. Kable tylko do ładowania nie mają linii danych, a radio na takim kablu nigdy nie pojawi się na liście.
2. Aplikacja poprosi o uprawnienie USB — dotknij **Zezwól**.
3. Połączenie zostanie nawiązane automatycznie.

> ℹ️ **Uwaga:** Połączenia USB wymagają obsługi OTG w urządzeniach z Androidem.

### Rozwiązywanie problemów z USB

- **Odmowa uprawnienia USB:** Odłącz radio i podłącz je ponownie — Android zapyta ponownie przy ponownym połączeniu.
- **Brak radia na liście:** Sprawdź, czy kabel przesyła dane, a nie tylko zasilanie, i czy telefon obsługuje OTG.

## TCP/IP (sieć)

Niektóre radia MT_SW obsługują łączność Wi-Fi/Ethernet, co pozwala na połączenia TCP w sieci lokalnej. Najpierw podłącz radio do swojej sieci. Połącz się z nim przez Bluetooth lub USB, otwórz **Ustawienia → Konfiguracja urządzenia → Sieć** i w **Opcje Wi-Fi** (Wi-Fi Options) włącz **WiFi włączone** oraz wpisz **SSID** i **Hasło**. Ekran Sieć pojawia się tylko dla radiów, których sprzęt obsługuje Wi-Fi lub Ethernet. Gdy radio dostanie adres, wróć i połącz się z nim przez sieć.

### Łączenie przez sieć

1. Upewnij się, że radio jest w tej samej sieci lokalnej co telefon/komputer.
2. W zakładce **Połącz** wybierz **Sieć** w selektorze transportu.
3. Wybierz radio na jeden z dwóch sposobów:
   - **Skanuj w poszukiwaniu urządzeń sieciowych** — włącz to, aby automatycznie wykrywać radia, które ogłaszają się w sieci lokalnej (mDNS / `_meshtastic._tcp`). Wykryte urządzenia pojawiają się na liście; dotknij jednego, aby się połączyć.
   - **Dodaj urządzenie ręcznie…** — wpisz adres IP radia (lub nazwę hosta) i port (domyślnie: `4403`) albo adres `ws://` lub `wss://`, aby połączyć się przez WebSocket (niżej).
4. Wcześniej używane adresy sieciowe są zapamiętywane w **Ostatnie urządzenia sieciowe** dla szybkiego ponownego połączenia (dotknij i przytrzymaj, aby usunąć).

### WebSocket

Radio, którego oprogramowanie udostępnia interfejs telefonu przez WebSocket, odpowiada pod adresem `/api/v1/ws`. Wydane oprogramowanie jeszcze go nie udostępnia. Wpisz adres jako link, na przykład `ws://192.168.1.50` albo `wss://meshtastic.local:9443`. Ścieżka domyślnie to `/api/v1/ws`, a port wpisuje się w linku, więc pole portu nie jest używane. Radia używają własnego certyfikatu, któremu aplikacja nie ufa, dlatego na Androidzie i komputerze łącz się przez `ws://`.

<<<<<<< ours
Jeśli węzeł nie ma nic pod `/api/v1/ws`, aplikacja podpowiada, że jego oprogramowanie nie obsługuje jeszcze połączeń WebSocket, i radzi je zaktualizować albo połączyć się przez TCP. Jeśli połączenie zostanie odrzucone z innego powodu albo adres ma inną ścieżkę, aplikacja podpowiada, żeby sprawdzić, czy ścieżka to `/api/v1/ws` i czy oprogramowanie węzła ma interfejs WebSocket. Adresy różniące się tylko wielkością liter w schemacie lub nazwie hosta albo domyślnym portem (`80` dla `ws://`, `443` dla `wss://`) to to samo urządzenie.
||||||| base
If the node has nothing at `/api/v1/ws`, the app says its firmware doesn't support WebSocket connections yet and to update the firmware or connect over TCP. If it refuses the connection for another reason, or the address has a different path, the app says to check that the path is `/api/v1/ws` and that the node's firmware has the WebSocket API. Addresses that differ only in the letter case of the scheme or host, or in a default port (`80` for `ws://`, `443` for `wss://`) are the same device.
=======
If the node has nothing at `/api/v1/ws`, the app says its firmware doesn't support WebSocket connections yet and to update the firmware or connect over TCP. If it refuses the connection for another reason, or the address has a different path, the app says to check that the path is `/api/v1/ws` and that the node's firmware has the WebSocket API. The app refuses a WebSocket address on port `4403`, the node's TCP API, and one whose scheme doesn't fit the port: `ws://` on `443` or `9443`, the ports firmware serves TLS on. Addresses that differ only in the letter case of the scheme or host, or in a default port (`80` for `ws://`, `443` for `wss://`) are the same device.
>>>>>>> up

Radio obsługuje jedno połączenie WebSocket naraz. Gdy zajmie je inna aplikacja albo radio zamknie je z powodu zbyt dużej wiadomości, aplikacja nie łączy się sama ponownie, nawet gdy wróci sieć. Połącz się znowu w zakładce **Połącz**, żeby odzyskać połączenie.

Wykrywanie w sieci używa mDNS, które działa tylko wtedy, gdy telefon i radio są w tej samej podsieci. Jeśli telefon w ogóle nie jest w sieci Wi-Fi, aplikacja ostrzega, że skanowanie sieci może nic nie znaleźć. W Androidzie 17 i nowszych aplikacja potrzebuje uprawnienia do sieci lokalnej (**Uprawnienie do sieci lokalnej**), aby w ogóle dotrzeć do radia w Twojej własnej sieci Wi-Fi — nie tylko je wykryć — więc ręczne wpisanie adresu nie omija odmówionego uprawnienia. Przyznaj je z karty w panelu Sieć lub z sekcji **Uprawnienia** w **Ustawienia**. Radio pod adresem publicznym lub osiągane przez VPN nie wymaga uprawnienia.

### Kiedy używać TCP

- Radio jest w tej samej sieci lokalnej
- Testy z symulowanym radiem
- Środowiska, w których Bluetooth ma problemy z zakłóceniami

### Konfiguracja Wi-Fi dla mPWRD-OS

**Ustawienia → Konfiguracja Wi-Fi dla mPWRD-OS** (Wi-Fi Provisioning for mPWRD-OS) to osobne, węższe narzędzie. Wysyła dane logowania do Wi-Fi przez Bluetooth wyłącznie do urządzeń **mPWRD-OS**, używając ich własnego protokołu — nie konfiguruje Wi-Fi w zwykłym radiu MT_SW. Jest dostępne na Androidzie, komputerze i iPhonie/iPadzie.

1. Otwórz ekran i poczekaj, aż aplikacja poszuka urządzeń przez Bluetooth, a potem dotknij swojego urządzenia na liście. Każdy wiersz pokazuje nazwę urządzenia i siłę sygnału oraz jego adres Bluetooth, jeśli system go podaje (Android i komputer z Linuksem). Na macOS i iPhonie/iPadzie system ukrywa adres, więc wybierasz po nazwie. Dotknij **Skanuj ponownie**, jeśli urządzenia nie ma na liście.
2. Link, który wskazuje urządzenie po adresie, najpierw pokazuje ten adres oraz przyciski **Połącz** i **Anuluj**. Porównaj adres z tym na urządzeniu, a potem dotknij **Połącz**. Tam, gdzie system nie podaje adresów, linku nie da się użyć: ekran to mówi, a urządzenie wybierasz sam.
3. Dotknij **Skanuj sieci**, a następnie wybierz sieć z **Dostępne sieci** — albo włącz **Sieć ukryta** i wpisz nazwę w **Nazwa sieci (SSID)**.
4. Wpisz **Hasło** i dotknij **Zastosuj**.

Gdy urządzenie dołączy do sieci, ekran pokazuje **Urządzenie połączone** z jego **Adresem IP** (**IP niedostępne**, gdy go nie podało) oraz kartę **Dokończ konfigurację urządzenia** z domyślnym logowaniem i przyciskiem **Otwórz klienta SSH**. Zaloguj się przez SSH, aby zmienić domyślną nazwę użytkownika i hasło.

Jeśli skanowanie zgłosi **Nie znaleziono sieci** lub całkowicie się nie powiedzie, zbliż telefon do urządzenia i zeskanuj ponownie. Jeśli wróci **Nie udało się zastosować konfiguracji WiFi**, sprawdź hasło i spróbuj ponownie.

## Po pierwszym połączeniu

Bycie połączonym nie oznacza możliwości nadawania.

Radio opuszcza fabrykę bez ustawionego regionu LoRa i nie nadaje, dopóki go nie ustawisz. Przy pierwszym połączeniu takiego radia aplikacja otwiera prowadzoną konfigurację, a zakładka **Połącz** pokazuje kartę **Wybierz swój region**, która otwiera ją ponownie. Konfiguracja zaczyna się od wprowadzenia (**Dalej**, albo **Nie teraz**, aby wyjść) i prowadzi przez cztery wybory przed podsumowaniem:

1. **Region.** Wyszukaj na liście region, w którym jesteś. Aplikacja podpowiada ten, który pasuje do ustawienia regionu w telefonie; potwierdź go albo wybierz inny. **Dalej** jest niedostępne, dopóki nie wybierzesz regionu.
2. **Preset.** Preset modemu ustala zasięg i szybkość sieci mesh, a wszyscy w jednej sieci używają tego samego. **Zapisz** zapisuje region i preset razem. Na firmware starszym niż 2.8 radio po zapisaniu restartuje się, a konfiguracja trwa dalej po ponownym połączeniu.
3. **Nazwa.** Wpisz nazwy, które inni widzą na swoich listach węzłów i mapach. Na firmware, który to oferuje, strona ma też **Wiadomość statusu**. **Zapisz** zapisuje nazwy, a **Pomiń** idzie dalej bez zapisywania. Licencjonowani operatorzy pomijają tę stronę.
4. **Pobliskie sieci.** Na węźle z modułem [Meshbeacon](discovery#mesh-beacon) włącz **Nasłuchuj pakietów meshbeacon**, aby zachować zaproszenia od pobliskich sieci, a potem dotknij **Dołącz** albo **Dodaj kanał** przy tej, którą usłyszałeś.

Konfiguracja zapisuje dane tylko do węzła, z którym jesteś połączony, i tylko dopóki trwa to połączenie. Jeśli zamkniesz konfigurację, aplikacja nie otworzy jej sama ponownie dla tego węzła. Po ustawieniu regionu karta nazywa się **Konfiguracja radia**, a ekran **Ustawienia** ma wiersz **Konfiguracja radia** dla własnego węzła.

Po ustawieniu regionu zakładka ostrzega też, jeśli radio jest tylko do odbioru: karta **Nadawanie jest wyłączone** z treścią „To urządzenie może odbierać, ale nie będzie niczego wysyłać przez LoRa.” Dotknij jej, aby otworzyć ekran LoRa i ponownie włączyć **Nadawanie włączone** (Transmit Enabled). Nieustawiony region sam w sobie zatrzymuje nadawanie radia, więc aplikacja wskazuje najpierw to i wstrzymuje kartę nadawania, dopóki nie ustawisz regionu.

Te karty pojawiają się tylko dla węzła, z którym jesteś połączony, gdy nie jest w trybie zarządzanym i jego ustawienia można zapisywać.

Więcej informacji znajdziesz w [Ustawienia — Radio i użytkownik](settings-radio-user#lora-config).

## Powiadomienia adaptacyjne

Na Androidzie 16 i nowszym w **Ustawieniach**, tuż nad sekcją informacji (obok zarządzania powiadomieniami aplikacji), jest wiersz **Powiadomienia adaptacyjne**. Umieszcza w pasku stanu i w powiadomieniu usługi jedną wybraną przez Ciebie rzecz:

- **Stan sieci:** wszystko o Twoim węźle — połączenie, ile węzłów jest online, nieprzeczytane wiadomości, bateria, czas pracy, obciążenie kanału i czas nadawania, ruch (wysłane, odebrane, uszkodzone, duplikaty, przekazane), poziom szumu oraz obciążenie sprzętu: procesor (CPU), RAM, flash, PSRAM i siła sygnału Wi‑Fi (to, co węzeł podaje). Pasek stanu pokazuje węzły online, na przykład `5/12`.
- **Śledzenie węzła:** bateria wybranego węzła, sygnał, rola, obciążenie kanału i czas nadawania, ruch oraz obciążenie procesora i pamięci (to, co ten węzeł ostatnio nadał), kiedy był ostatnio słyszany, liczba skoków i odległość od Twojego węzła. Pasek stanu pokazuje jego baterię albo, gdy węzeł nie podaje baterii, jak dawno był słyszany. Węzeł wybierasz z listy (najpierw ulubione, potem ostatnio słyszane) albo wyszukujesz po nazwie.

Dotknij wiersza, aby uruchomić jedną z tych funkcji, przełączyć się na drugą albo ją zatrzymać. Działa tylko jedna naraz i jest wyłączona, dopóki jej nie uruchomisz. W szczegółach węzła przycisk **Śledź w powiadomieniach adaptacyjnych** od razu zaczyna śledzić ten węzeł.

Gdy jedna z nich działa, wiersz mówi, co pokazuje, i ma przycisk **Zatrzymaj**, a samo powiadomienie usługi ma akcję **Zatrzymaj powiadomienia adaptacyjne**. Każda z nich kończy funkcję i zostawia radio połączone; powiadomienie wraca do zwykłego stanu połączenia i statystyk sieci.

Zerwane połączenie nie zatrzymuje funkcji i pokazuje stan połączenia, dopóki węzeł nie wróci. Rozłączenie, zmiana węzła albo usunięcie lub zignorowanie śledzonego węzła ją zatrzymuje. Jeśli wiersz informuje, że powiadomienia adaptacyjne są wyłączone dla MT_SW_APP, Android pokazuje je jako zwykłe powiadomienie, dopóki nie zezwolisz na nie w ustawieniach systemu.

## Ponowne łączenie

Aplikacja łączy się ponownie z ostatnio wybranym radiem przy uruchomieniu. Transporty możesz przełączać w zakładce **Połącz** w dowolnym momencie.

Aby się rozłączyć, dotknij przycisku rozłączania w zakładce **Połącz**:

![Rozłączanie od radia](../../assets/screenshots/connections_disconnect.png)

## Kafelek w szybkich ustawieniach

Na Androidzie możesz dodać kafelek **MT_SW_APP** do szybkich ustawień: rozwiń panel powiadomień, dotknij przycisku edycji (ołówek) i przeciągnij kafelek na miejsce.

- **Połączono** — kafelek jest włączony i pokazuje krótką nazwę Twojego węzła. Dotknięcie rozłącza, tak samo jak przycisk rozłączania w zakładce **Połącz**.
- **Łączenie** — kafelek jest włączony i pokazuje „Łączenie”. Dotknięcie anuluje.
- **Rozłączono** lub **Urządzenie śpi** — kafelek jest wyłączony. Dotknięcie łączy ponownie z ostatnio wybranym węzłem.
- **Nie wybrano urządzenia** — dotknięcie kafelka otwiera zakładkę **Połącz**, gdzie wybierasz węzeł.

Rozłączenie zapomina wybrany węzeł, więc po rozłączeniu kafelek otwiera zakładkę **Połącz**. Jeśli Android nie pozwala aplikacji połączyć się w tle, kafelek otwiera aplikację i połączenie zaczyna się stamtąd. Na zablokowanym telefonie kafelek najpierw prosi o odblokowanie.

## Połączenia na komputerze

Na komputerze (Linux/macOS/Windows) aplikacja obsługuje:
- **Bluetooth (BLE)** — przez bibliotekę Kable; działa na macOS, Linuksie i Windows
- **USB szeregowe** — główna metoda połączenia przewodowego
- **TCP/IP** — dla radiów podłączonych do sieci

Szczegóły dla poszczególnych platform i skróty klawiszowe znajdziesz w [Aplikacja na komputer](desktop).

## Powiązane tematy

<<<<<<< ours
- [Pierwsze kroki](onboarding) — konfiguracja przy pierwszym uruchomieniu i uprawnienia
- [Ustawienia — Radio i użytkownik](settings-radio-user) — konfiguracja Bluetooth, regionu i sieci
- [Wiadomości i kanały](messages-and-channels) — wyślij swoją pierwszą wiadomość, gdy radio jest połączone
- [Węzły](nodes) — zobacz, kto jeszcze jest w Twojej sieci mesh
- [Aplikacja na komputer](desktop) — szczegóły połączeń specyficzne dla komputera
- [Obsługiwane urządzenia](https://meshtastic.org/docs/hardware/devices) — pełna lista zgodnych radiów na meshtastic.org
||||||| base
Disconnecting forgets the selected node, so after a disconnect the tile opens the **Connect** tab. If Android does not let the app reconnect in the background, the tile opens the app instead and the connection starts from there. On a locked phone the tile asks you to unlock first.

## Desktop Connections

On Desktop (Linux/macOS/Windows), the app supports:

- **Bluetooth (BLE)** — via the Kable library; works on macOS, Linux, and Windows
- **USB Serial** — primary wired connection method
- **TCP/IP** — for network-connected nodes, or [WebSocket](#websocket) with a `ws://` URL

See [Desktop App](desktop) for platform-specific details and keyboard shortcuts.

## Web Connections

The web app reaches a radio through the browser's own Bluetooth and serial APIs, and over [WebSocket](#websocket) on the network, so what it offers depends on the browser:

| Transport  | Works in                                                                                                                                                                           |
| ---------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Bluetooth  | Chrome, Edge and Opera on Windows, macOS, ChromeOS and Android. Chrome on Linux needs `chrome://flags/#enable-experimental-web-platform-features`. |
| USB serial | Chrome, Edge and Opera on a computer.                                                                                                                              |
| Sieć       | Every browser, to a node that serves the WebSocket phone API. A browser cannot open the TCP connection on port `4403`.                             |

The selector shows only the transports this browser has, and a card names what is missing and which browsers have it. Firefox and Safari have neither Bluetooth nor serial, so they offer only **Network**.

- **Bluetooth:** **Scan for Bluetooth devices** opens the browser's device chooser. Picking a node there is the selection, and the app connects at once. A node that needs pairing makes the system ask for its PIN, the one on the node's screen or its fixed PIN.
- **USB serial:** the browser lists only the ports you have allowed this site to use, so a plugged-in node does not appear on its own. **Add serial device…** opens the browser's port chooser, filtered to the USB serial chips and boards Meshtastic nodes use, and connects to the port you pick. **Show all serial ports…** opens it unfiltered. A known board shows by name, such as RAK4631, and other ports by their chip or USB ID.
- **Network:** **Add device manually…** takes a `ws://` or `wss://` URL, or a bare host. A bare host on port `443` or `9443`, the ports firmware serves TLS on, connects with `wss://`; on any other port it uses `wss://` when the page itself was opened over `https://` and `ws://` otherwise. An IPv6 address goes in brackets, such as `[fd00::1]`. There is no network scan in a browser. When the web app itself was opened over `https://`, the browser blocks a `ws://` address, so use `wss://`. A `wss://` address needs the node's certificate accepted first: open `https://` and the node's address in a tab and accept the warning.

## Related Topics

- [Getting Started](onboarding) — first-launch setup and permissions
- [Settings — Radio & User](settings-radio-user) — Bluetooth, region, and network configuration
- [Messages & Channels](messages-and-channels) — send your first message once the node is connected
- [Nodes](nodes) — see who else is on your mesh
- [Desktop App](desktop) — desktop-specific connection details
- [Supported devices](https://meshtastic.org/docs/hardware/devices) — full list of compatible nodes on meshtastic.org
=======
Disconnecting forgets the selected node, so after a disconnect the tile opens the **Connect** tab. If Android does not let the app reconnect in the background, the tile opens the app instead and the connection starts from there. On a locked phone the tile asks you to unlock first.

## Desktop Connections

On Desktop (Linux/macOS/Windows), the app supports:

- **Bluetooth (BLE)** — via the Kable library; works on macOS, Linux, and Windows
- **USB Serial** — primary wired connection method
- **TCP/IP** — for network-connected nodes, or [WebSocket](#websocket) with a `ws://` URL

See [Desktop App](desktop) for platform-specific details and keyboard shortcuts.

## Web Connections

The web app reaches a radio through the browser's own Bluetooth and serial APIs, and over [WebSocket](#websocket) on the network, so what it offers depends on the browser:

| Transport  | Works in                                                                                                                                                                           |
| ---------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Bluetooth  | Chrome, Edge and Opera on Windows, macOS, ChromeOS and Android. Chrome on Linux needs `chrome://flags/#enable-experimental-web-platform-features`. |
| USB serial | Chrome, Edge and Opera on a computer.                                                                                                                              |
| Sieć       | Every browser, to a node that serves the WebSocket phone API. A browser cannot open the TCP connection on port `4403`.                             |

The selector shows only the transports this browser has, and a card names what is missing and which browsers have it. Firefox and Safari have neither Bluetooth nor serial, so they offer only **Network**.

- **Bluetooth:** **Scan for Bluetooth devices** opens the browser's device chooser. Picking a node there is the selection, and the app connects at once. A node that needs pairing makes the system ask for its PIN, the one on the node's screen or its fixed PIN.
- **USB serial:** the browser lists only the ports you have allowed this site to use, so a plugged-in node does not appear on its own. **Add serial device…** opens the browser's port chooser, filtered to the USB serial chips and boards Meshtastic nodes use, and connects to the port you pick. **Show all serial ports…** opens it unfiltered. A known board shows by name, such as RAK4631, and other ports by their chip or USB ID.
- **Network:** **Add device manually…** takes a `ws://` or `wss://` URL, or a bare host. A bare host on port `443` or `9443`, the ports firmware serves TLS on, connects with `wss://`, and on port `80` with `ws://`; on any other port it uses `wss://` when the page itself was opened over `https://` and `ws://` otherwise. On meshtasticd use port `9443`: its plain `HTTPPort` listens only on the node itself unless `HTTPBindAll` is set. An IPv6 address goes in brackets, such as `[fd00::1]`. There is no network scan in a browser. A `wss://` address needs the node's certificate accepted first: open `https://` and the node's address and port in a tab, such as `https://192.168.1.50:9443`, and accept the warning. Chrome asks to allow local network access the first time a page opened over `https://` reaches a node; some browsers block a `ws://` address from such a page, so use `wss://` there. A browser does not tell the page why a WebSocket failed, so the app's message lists what to check for the address it tried.

## Related Topics

- [Getting Started](onboarding) — first-launch setup and permissions
- [Settings — Radio & User](settings-radio-user) — Bluetooth, region, and network configuration
- [Messages & Channels](messages-and-channels) — send your first message once the node is connected
- [Nodes](nodes) — see who else is on your mesh
- [Desktop App](desktop) — desktop-specific connection details
- [Supported devices](https://meshtastic.org/docs/hardware/devices) — full list of compatible nodes on meshtastic.org
>>>>>>> up
