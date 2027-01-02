<div align="center">

<img src=".github/assets/mtsw-icon.png" alt="MT_SW" width="160">

# MT_SW_APP

**Aplikacja do sieci LoRa mesh · An app for LoRa mesh networks**

[![Wersja](https://img.shields.io/github/v/release/MT-SW/MT_SW_APP?label=wersja&color=F5C839)](https://github.com/MT-SW/MT_SW_APP/releases)
[![Platformy](https://img.shields.io/badge/Android%20%C2%B7%20Windows%20%C2%B7%20macOS%20%C2%B7%20Linux%20%C2%B7%20iOS%20%C2%B7%20Web-2C2D3C)](#pl-install)
[![Licencja](https://img.shields.io/badge/licencja-GPL--3.0-2C2D3C)](LICENSE)
[![Ko-fi](https://img.shields.io/badge/Ko--fi-wesprzyj-FF5E5B?logo=ko-fi&logoColor=white)](https://ko-fi.com/spontanicznemajsterkowanie)

[🇵🇱 **Po polsku**](#pl) · [🇬🇧 **English**](#en)

</div>

---

<a id="pl"></a>

# 🇵🇱 Po polsku

Aplikacja do sieci radiowej mesh LoRa, rozwijana dla sieci **Świętokrzyskie** ([mt-sw.pl](https://mt-sw.pl)), ale przydatna w każdej sieci tego typu. Łączy się z radiem przez Bluetooth, Wi-Fi lub USB i pozwala pisać wiadomości, widzieć węzły na mapie, sprawdzać stan sieci i ustawiać urządzenie. Jest to zmieniona, nieoficjalna wersja (fork) aplikacji [Meshtastic-Android](https://github.com/meshtastic/Meshtastic-Android): ma to, co oryginał, oraz opisane niżej dodatki.

**Działa na:** Androidzie, komputerze (Windows, macOS z procesorem Apple, Linux), iPhonie i iPadzie oraz w przeglądarce. Wersja na telewizor nie jest jeszcze wydawana. Pliki do pobrania są na [stronie wydań](https://github.com/MT-SW/MT_SW_APP/releases), a lista zmian w [CHANGELOG.md](CHANGELOG.md).

Większość naszych dodatków znajdziesz w **Ustawienia → Funkcje MT_SW**, a dokładniejsze opisy w aplikacji: Pomoc i dokumentacja → „Funkcje MT_SW”.

**Spis treści:** [Co potrafi](#pl-features) · [Instalacja](#pl-install) · [Wesprzyj projekt](#pl-help) · [Licencja](#pl-license) · [Lista zmian](CHANGELOG.md)

<a id="pl-features"></a>

## ✨ Co potrafi

| | Obszar | W skrócie |
|---|---|---|
| 💻 | [**Platformy**](#pl-platforms) | na czym działa |
| 📟 | [**Urządzenia**](#pl-devices) | do trzech radiów naraz, osobne okna |
| 💬 | [**Wiadomości**](#pl-messages) | wyślij później, uzupełnianie z sieci, tłumacz |
| 🆘 | [**SOS i bezpieczeństwo**](#pl-sos) | alarm z pozycją, strażnik powrotu |
| 📡 | [**Węzły**](#pl-nodes) | lista, strażnik węzła, czyszczenie, etykiety |
| 🎛️ | [**Zdalne zarządzanie**](#pl-remote) | GPIO, listy i kontakty przez sieć |
| ❤️ | [**Zdrowie sieci**](#pl-health) | ocena węzłów, wykresy, raporty |
| 🔍 | [**Sniffer**](#pl-sniffer) | podgląd ruchu z radia i MQTT |
| 🗺️ | [**Mapa i teren**](#pl-map) | offline, wędrówki, panorama, AR |
| 📐 | [**Mesh Link Planer**](#pl-planner) | łącza, zasięg, najlepsze miejsce, anteny |
| 📶 | [**Jakość sygnału**](#pl-signal) | kolory i korekta LNA |
| 🔧 | [**Aktualizacja radia**](#pl-firmware) | USB i Bluetooth, bez web flashera |
| 🎨 | [**Wygląd i wygoda**](#pl-look) | motywy, animacje, dla leworęcznych |
| 🧩 | [**Dodatki**](#pl-extras) | widżety, asystent, gierki |
| 🔐 | [**Dane i prywatność**](#pl-data) | kopie danych, bez zbierania statystyk |
| 🤝 | [**Pomoc i wsparcie**](#pl-help) | zgłoszenia i Ko-fi |

<a id="pl-install"></a>

## 📦 Instalacja i wymagania

Pliki są na [stronie wydań](https://github.com/MT-SW/MT_SW_APP/releases) (w danym wydaniu mogą nie być wszystkie).

| System | Plik | Wymagania i uwagi |
|---|---|---|
| Android | `.apk` (bez usług Google) | Android 8.0 lub nowszy; instaluje się obok oryginału, nowa wersja na starą |
| Windows | `.msi` lub `.exe` | 64-bitowy (x64) |
| macOS | `.dmg` | macOS 12 lub nowszy, tylko procesory Apple (M1 i nowsze) |
| Linux | `.flatpak` | x86_64; działa na większości dystrybucji |
| Linux | `.deb`, `.rpm` | x86_64; Debian/Ubuntu oraz Fedora i podobne |
| Linux | `.AppImage` | x86_64; jeden plik bez instalowania |
| iPhone, iPad | `.ipa` bez podpisu | iOS 17.5 lub nowszy; instaluje AltStore lub Sideloadly |
| Przeglądarka | paczka `.zip` z serwerem | Python 3.10 lub nowszy |

Instalatory na komputer nie mają płatnego podpisu, więc system może ostrzec przy pierwszym uruchomieniu.

Flatpak (w folderze z pobranym plikiem):

```bash
flatpak install --user MT_SW_APP-linux_*.flatpak
```

**Paczka przeglądarkowa:** po rozpakowaniu na Windows uruchom `server\web\start-windows.bat`, a na Macu i Linuksie:

```bash
python3 server/web/server.py --site build/web --logs logs --port 8765 --radio-relay
```

Potem otwórz `http://localhost:8765`. Serwer dostępny z sieci i przez https opisuje [server/web/README.md](server/web/README.md).

Budowanie ze źródeł: `./kotlin` (JDK pobiera się sam); Linux ARM64 można zbudować samodzielnie skryptem `scripts/desktop-release.sh`.

<details>
<summary><b>Instalacja na iPhonie i iPadzie krok po kroku</b></summary>

Potrzebne: iPhone lub iPad z iOS 17.5 albo nowszym, komputer (Windows lub Mac), kabel, własne Apple ID (wystarczy darmowe) i plik `.ipa` ze [strony wydań](https://github.com/MT-SW/MT_SW_APP/releases). Aplikacji nie ma w App Store.

**Sposób 1: AltStore Classic** (potrafi sam odnawiać podpis)

1. Windows: zainstaluj iTunes ze sklepu Microsoft. Pobierz [AltServer](https://altstore.io) i go uruchom. Mac: przenieś AltServer do folderu Programy i uruchom.
2. Podłącz telefon kablem, odblokuj go i potwierdź „Ufaj temu komputerowi”. Włącz w iTunes (Mac: w Finderze) synchronizację przez Wi-Fi.
3. Kliknij ikonę AltServer przy zegarze (Mac: na górnym pasku), wybierz **Install AltStore**, potem swój telefon, i podaj Apple ID z hasłem.
4. Na telefonie: **Ustawienia → Ogólne → VPN i zarządzanie urządzeniem** → swoje Apple ID → **Zaufaj**.
5. Na telefonie: **Ustawienia → Prywatność i ochrona → Tryb programisty** → włącz i uruchom telefon ponownie.
6. Zapisz plik `.ipa` w aplikacji Pliki na telefonie. Otwórz AltStore → **My Apps** → **+** i wskaż ten plik. Jeśli zapyta o rozszerzenia aplikacji, zostaw je, bo to widżety.

**Sposób 2: Sideloadly**

1. Zainstaluj [Sideloadly](https://sideloadly.io) na komputerze (w Windows potrzebny jest też iTunes).
2. Podłącz telefon kablem i potwierdź „Ufaj temu komputerowi”.
3. Przeciągnij plik `.ipa` do okna programu, wpisz Apple ID, naciśnij **Start** i podaj hasło.
4. Zrób na telefonie kroki 4 i 5 ze sposobu 1.

**Co warto wiedzieć**

- Z darmowym Apple ID aplikacja działa **7 dni**, potem trzeba odnowić podpis. AltStore robi to sam (albo przyciskiem przy aplikacji), gdy telefon i komputer z włączonym AltServer są w tej samej sieci Wi-Fi. W Sideloadly instaluje się ponownie.
- Darmowe Apple ID pozwala mieć naraz najwyżej 3 takie aplikacje (AltStore też się liczy).
- Aktualizacja: zainstaluj nowy `.ipa` tak samo, z tym samym Apple ID i **bez usuwania** starej aplikacji, to dane zostaną. Przed aktualizacją warto zrobić kopię danych w aplikacji.

</details>

<a id="pl-platforms"></a>

## 💻 Platformy

Wszystkie wersje powstają z jednego kodu (Kotlin i Compose Multiplatform), więc wyglądają i działają tak samo. Różnice wynikają z możliwości urządzenia.

<details>
<summary><b>iPhone i iPad</b></summary>

Oryginalna aplikacja Meshtastic-Android nie ma wersji na iOS; nasza ma własną. Działa w pionie i w poziomie, łączy się z radiem przez Bluetooth i Wi-Fi (z wyszukiwaniem w sieci), korzysta z powiadomień, GPS, kompasu, barometru, mikrofonu i aparatu, otwiera linki `meshtastic://` (kanały, kontakty) i aktualizuje oprogramowanie radia.

- **Działaj w tle** (Funkcje MT_SW → Praca w tle, domyślnie wyłączone): utrzymuje połączenie przez Wi-Fi, także gdy aplikacji nie ma na ekranie. Wymaga zgody na lokalizację „Zawsze”; pozycja nie jest nigdzie wysyłana. Bluetooth wraca sam także po zamknięciu aplikacji.
- **Odświeżanie w tle** (domyślnie włączone, bez lokalizacji): system co jakiś czas na chwilę budzi aplikację.
- **Instalacja bez płatnego konta Apple:** plik `.ipa` podpisuje program AltStore lub Sideloadly własnym Apple ID. Przy darmowym Apple ID trzeba instalować ponownie co 7 dni. Instrukcja krok po kroku jest w części „Instalacja i wymagania”. Budowanie ze źródeł opisuje [iosApp/README.md](iosApp/README.md).
- **Czego nie ma:** hasła są w prywatnym folderze aplikacji (nie w Keychain).
- Na iPhonie i iPadzie domyślny jest motyw „Nasycony”, a zamiast stałego powiadomienia ze statystykami jest widżet.
- Kody QR (skaner), udostępnianie tekstu, zdjęcia i pliki, mapy offline (także MBTiles), szybki powrót na mapę bez ponownego wczytywania.
- Styl ikony aplikacji do wyboru (jasna, ciemna, przezroczysta, jednokolorowa lub jak w systemie). Ekrany z wykresami na iPadzie: wykres u góry, lista pod spodem.
- Do samej instalacji nie jest potrzebny Mac; Bluetooth nie działa w symulatorze.

</details>

<details>
<summary><b>Komputer</b></summary>

- Instalatory: Windows (.msi, .exe), macOS (.dmg), Linux (.flatpak, .deb, .rpm, AppImage). Nową wersję instaluje się na starą, bez odinstalowywania.
- Uruchamianie z komputerem, także schowane w zasobniku.
- Enter robi nową linię, Ctrl+Enter wysyła.
- Mapę, węzeł i czat można otworzyć w osobnym oknie.
- Paski przewijania jak w Windows, trzecia kolumna widoku węzła idzie za wybranym węzłem.
- Na Windows powiadomienia pokazuje sama aplikacja (pod nazwą MT_SW_APP), a kliknięcie otwiera rozmowę.
- Zapis i wczytywanie konfiguracji urządzenia do pliku.
- Jedna kopia programu, ikona w zasobniku, folder na dane do wyboru.

</details>

<details>
<summary><b>Przeglądarka</b></summary>

- Te same funkcje bez instalowania. USB i Bluetooth działają w Chrome, Edge i Operze, przez https lub na localhost.
- Ze względów bezpieczeństwa nie ma kopii kluczy urządzenia ani zapamiętywania haseł blokady.
- Obejrzane kawałki mapy i terenu działają bez internetu.
- Dziennik: panel debugowania albo adres strony z dopiskiem `?log` (działa też, gdy aplikacja się nie uruchamia).
- Własny serwer: [server/web/README.md](server/web/README.md) (planer i panorama pobierają teren przez ten serwer).
- Także w przeglądarce: syrena SOS, zdjęcia z kamerki, drukowanie etykiet, aktualizacja radia; warstwy mapy zostają po odświeżeniu.
- W przeglądarce przy urządzeniach sieciowych jest podpowiedź, co zrobić, gdy połączenie przez Wi-Fi nie działa.
- Także: kilka zdjęć naraz, odsłuch dzwonka, widok z kamery z nakładką sieci (telefon i tablet), synchronizacja statystyk między radiami.
- „Zgłoś błąd lub pomysł” pobiera plik z opisem i dziennikiem do dołączenia w grupie.

</details>

<details>
<summary><b>Telewizor (Android TV / Google TV)</b></summary>

> Wersja na telewizor nie jest jeszcze przetestowana i na razie jej nie wydajemy.

Instaluje się zwykłe APK z mapami bez usług Google (fdroid). Obsługa pilotem, także gry, alarm SOS, mapa, ekran radia i widok horyzontu. Telewizor nie pokazuje powiadomień i zwykle nie ma aparatu ani NFC. Opis jest w Ustawieniach → „Na telewizorze”.
Gra Chirpy Hop: OK to start i stop. Nową wersję instaluje się na starą (dane zostają), a aplikacja mówi o niej po uruchomieniu. Wybór plików działa tylko, gdy telewizor ma takie okno; linki pokazują się jako kod QR dla telefonu.

</details>

<a id="pl-devices"></a>

## 📟 Łączenie z radiem i kilka urządzeń

Do trzech radiów naraz, osobne okna.

<details>
<summary><b>Szczegóły</b></summary>

- **Stała pozycja z lokalizacji** (telefon, przeglądarka i komputer): jeden przycisk wpisuje w ustawieniach radia położenie urządzenia, na którym działa aplikacja.
- **Centrum połączeń:** do trzech zapisanych urządzeń, z każdym stałe połączenie, także w tle. Przełącznik w górnym pasku zmienia tylko widok, niczego nie rozłącza. Każde urządzenie ma własną bazę, a te pokazywane w tle dalej zbierają wiadomości, węzły, pozycje i telemetrię.
- **Osobne okno dla urządzenia** (komputer i przeglądarka): cała aplikacja z drugim urządzeniem w osobnym oknie lub karcie, z własnymi ustawieniami i historią.
- **Multiplexer TCP/BT:** inne programy łączą się z aplikacją jak z urządzeniem (sieć lub Bluetooth). Domyślnie wyłączony; można ograniczyć do odczytu albo zablokować administrowanie i wiadomości. Można ustawić hasło dostępu (domyślnie wyłączone).
- **Porównanie urządzeń** obok siebie oraz **Konsola** z prostymi poleceniami po polsku.
- **Wzmocnione szyfrowanie kanału** (use_aead): przełącznik w ustawieniach kanału i w Konsoli; muszą go włączyć wszyscy na kanale. Funkcja eksperymentalna, wymaga firmware 2.8.1 lub nowszego.
- Ikona połączenia zmienia kolor: złoty (połączone), biały (łączenie), czerwony (rozłączone), fioletowy (urządzenie śpi) i mruga przy nadawaniu i odbiorze.
- Rozpoznaje oprogramowanie radia MT_SW_FIRMWARE i pokazuje jego nazwę.
- **Lokalny serwer TAK** dla programów ATAK i podobnych.
- Pewniejsze ponowne łączenie Bluetooth; lista ostatnich urządzeń sieciowych pamięta do 20 wpisów.
- **Wymuś zatrzymanie aplikacji:** rozłącza urządzenie i całkiem zamyka aplikację.
- Zapisane urządzenia są łączone ponownie po zerwaniu; miejscami zarządza pierwsze okno, a nowe okno może skopiować ustawienia z głównego (modele AI, teren i budynki są wspólne).
- **Sieć Wi-Fi radia:** skanowanie sieci i wysłanie danych do radia z listy.
- Siła sygnału Bluetooth telefonu i Wi-Fi urządzenia (wykres, zerwania łącza i ich powód).

</details>

<a id="pl-messages"></a>

## 💬 Wiadomości

Wyślij później, uzupełnianie z sieci, tłumacz.

<details>
<summary><b>Szczegóły</b></summary>

- **Długie wiadomości** są dzielone na części i składane u odbiorcy. Osoby z inną aplikacją widzą kolejne części ze znacznikiem.
- **Zdjęcia:** z galerii lub aparatu. Zdjęcie trafia na publiczny serwer, a przez radio idzie tylko link (aplikacja przed tym ostrzega). Zdjęcie z podglądu można zapisać. Podgląd obrazków z linków włącza się w ustawieniach prywatności.
- **Wyślij później:** o wybranej godzinie, a w rozmowie z osobą także wtedy, gdy będzie dostępna. **Automatyczne ponawianie** wysyła ponownie nieudane wiadomości.
- **Uzupełnij z sieci:** wiadomości, których radio nie odebrało, można dociągnąć ze stron zapisujących ruch albo z własnego bufora MQTT; są oznaczone „z internetu”.
- **Odebrane z 24 godzin:** wiadomości zapisane w chwili przyjścia, do podejrzenia także po awarii.
- **Archiwum wiadomości:** kopia w wybranym folderze (tekst, CSV, Markdown), opcjonalnie zaszyfrowana hasłem, z możliwością przywrócenia.
- **Wyciszanie:** rozmowy, kanału albo jednego urządzenia na kanale, na czas od godziny do „na zawsze”.
- **Kto przekazał wiadomość:** pełna lista węzłów pośredniczących w oknie „Status doręczenia”. Kolory statusów pokazują, czy wiadomość dotarła.
- Gotowe szybkie odpowiedzi sieciowe, opis kanału (własna notatka), czerwona otwarta kłódka przy odpowiedzi zaszyfrowanej tylko kluczem kanału.
- „Wyślij później”: do tygodnia naprzód; czekającą wiadomość widać jako „Zaplanowana” i można ją anulować. Ponawianie po 2, 5, 10, a dalej 15 odebranych pakietach.
- Źródła uzupełniania: MT_SW, lorastats.pl, MeshView, MeshMap, PotatoMesh; bufor MQTT od 1 do 24 godzin. „Sprawdź w sieci” pokazuje bramki, które odebrały wiadomość; przy cudzej wystarczy dotknąć linijki z sygnałem lub skokami pod dymkiem.
- **Tłumacz:** wiadomość, tekst przed wysłaniem lub cały kanał; zapis tłumaczeń do pliku. **Dyktowanie:** przycisk „Dyktuj”. W przeglądarce wiadomość przetłumaczy też wbudowany tłumacz przeglądarki.

</details>

<a id="pl-sos"></a>

## 🆘 SOS i bezpieczeństwo w terenie

Alarm z pozycją, strażnik powrotu.

<details>
<summary><b>Szczegóły</b></summary>

- **Wysyłanie SOS:** przycisk na górnym pasku (trzeba przytrzymać) i duży przycisk w ekranie SOS. Alarm z Twoją pozycją idzie na wybrane kanały i do wybranych węzłów.
- **Odebranie SOS:** ekran z wielkim napisem i syrena aż do potwierdzenia (na telefonie także przy zablokowanym ekranie, z wibracją i latarką), gotowe odpowiedzi i „Pokaż na mapie”. Alarm uruchamia tylko SOS wysłany z tej aplikacji, nie zwykły tekst.
- **Ustawienia alarmu:** wybrane węzły, ciche godziny z wyjątkami, różne sygnały, historia z zapisem do CSV, powtarzanie, lista potwierdzeń.
- **Widżet SOS:** alarm kilkoma szybkimi dotknięciami (na iPhonie także na ekranie blokady).
- **Strażnik powrotu:** ustawiasz godzinę; bez potwierdzenia aplikacja sama wysyła SOS.
- Opcje: alarm dopiero po drugim SOS, osobna treść dla kanału lub węzła, dźwięk dla węzła (syrena, dzwonek, cichy), kto potwierdził, powiadomienie o odpowiedzi i zatrzymanie powtarzania, kółka na mapie przy węzłach, które odpowiedziały.
- Skróty: kafelek w szybkich ustawieniach Androida i skrót Siri „SOS MT_SW”.
- Strażnik powrotu przypomina przed czasem, a bez potwierdzenia wysyła SOS po 10 minutach.

</details>

<a id="pl-nodes"></a>

## 📡 Węzły

Lista, strażnik węzła, czyszczenie, etykiety.

<details>
<summary><b>Szczegóły</b></summary>

- Wyszukiwarka filtrująca listę na bieżąco, nazwa węzła pośredniczącego („przez…”) i liczba skoków na liście. Skoki pokazuje też rząd kresek, tak samo przy odebranych wiadomościach. „Same ikony” zdejmują podpisy skoków i kanału, a gdy brakuje miejsca, znikają one same.
- **Pytanie na wybranym kanale.** Przy dodatkowych kanałach przytrzymaj (lub kliknij prawym) odświeżanie danych, pozycji albo trasy węzła i wybierz kanał.
- **Klikalne plakietki węzłów.** Dotknięcie plakietki węzła prowadzi do szczegółów węzła: „przez…” na liście węzłów i przy wiadomościach, przekaźniki w oknie stanu wiadomości, bramki z „Sprawdź w sieci”, plakietka nad polem odpowiedzi i w historii odebranych z internetu. Gdy do końcówki numeru pasuje kilka węzłów, aplikacja pyta, który otworzyć.
- **Status aktywności:** czy ktoś jest połączony z danym węzłem.
- **Strażnik węzła** (powiadomienie, gdy węzeł zamilknie), historia dostępności, **raport tygodniowy sieci** (domyślnie wyłączony).
- **Czyszczenie bazy węzłów:** ręczne (także z radia) i automatyczne po wybranym czasie ciszy; ulubione i ignorowane zostają.
- Ręczne dodawanie kontaktu po ID węzła (`!a1b2c3d4`).
- **Przyciski `/ping`, `/hello`, `/test`** na ekranie węzła.
- Okna pomocy z opisem ról urządzeń, ikon bezpieczeństwa i połączenia; role mają polskie nazwy, nieaktualne są ukryte.
- **Kolor węzła przy generowaniu klucza:** aplikacja szuka klucza, który da wybrany kolor (firmware 2.8 lub nowszy).
- **Etykiety z kodem QR** na drukarkach Niimbot D110 i B1; zapis kodu QR do pliku.
- **Własne obrazki urządzeń** wbudowane w aplikację (nic nie jest pobierane z internetu); dotknięcie obrazka w szczegółach węzła pokazuje go na całym ekranie, gdzie powiększysz go przyciskami + i −, dwoma palcami lub kółkiem myszy, przesuniesz i zamkniesz przyciskiem X. Widać tam samo urządzenie, a przycisk z listą pokazuje opisy pinów i części, z uwagą, że są poglądowe i mogą się zdarzyć różnice lub błędy. Własny lub nieznany sprzęt ma obrazek nieznanego urządzenia. Węzły działające na Raspberry Pi lub innym komputerze z Linuksem mają rysunek Raspberry Pi 5 z nakładką LoRa; w szczegółach węzła powiększa się do płytek, złączy i pinów.
- **Aktualizacja firmware.** Nowsza wersja jest od razu na górze i wybrana domyślnie, także w MT_SW_FIRMWARE, a nowe płytki z wydania pojawiają się na liście bez aktualizacji aplikacji.
- **Aktualizacja oprogramowania** sama dobiera plik także dla urządzeń spoza listy serwera: CircuitMess Chatter 2, Heltec HRU-3601, Capsule Sensor V3, Sensor Hub, M5Stack CoreS3, LILYGO T-ETH Elite, Hackaday Communicator, ThinkNode G3.
- Ręcznie w aktualizacji można wybrać też: M5Stack CoreInk, RadioMaster 900 Bandit i Bandit Micro, T-LoRa V2.1-1.6 TCXO, Feather DIY i Wio-WM1110 Dev Kit.
- **Obrazki: w obudowie albo same płytki** do wyboru w ustawieniach wyglądu (RAK4631, Heltec V3, T114).
- Sortowanie „Według aktywności” i filtr „Tylko aktywni”, zapytania o status (ręczne i automatyczne), powiadomienia o aktywności.
- Dodatkowa linia na liście (pasmo, pakiety, napięcie, sprzęt), okno sąsiadów po dotknięciu ikony.
- Czyszczenie: próg 1–90 dni, sprawdzanie co 1–30 dni (domyślnie wyłączone), także węzły z niezgodnym kluczem.

</details>

<a id="pl-remote"></a>

## 🎛️ Zdalne zarządzanie

GPIO, listy i kontakty przez sieć.

<details>
<summary><b>Szczegóły</b></summary>

- **Zdalne GPIO:** odczyt i ustawianie pinów innego węzła (moduł Remote Hardware i wymienione klucze); instrukcja jest pod „i” na karcie GPIO.
- **Zdalne ulubione, ignorowane i kontakty** przez sieć LoRa, z potwierdzeniem doręczenia. Można wybrać wiele węzłów naraz albo wpisać ID węzła, którego nie masz na liście. Z MT_SW_FIRMWARE v3 i kluczem administratora widać zawartość zdalnych list.
- **Czym różni się to od oryginału:** oryginał ma własny ekran „Kontakty i ulubione”. U nas został nasz panel (wybór wielu węzłów, ręczne ID, odczyt list), a z oryginału przejęliśmy pytanie przed „Ignoruj” (i przed ulubionym), kolejność dla roli Client Base i poprawkę eksportu kontaktu.
- **Traffic Management:** przywrócony ekran konfiguracji.
- Przesunięcie częstotliwości w kHz, coding rate 4/5 w presetach Narrow, interwał „Informacji o sąsiadach” wybierany z listy.
- Ostrzeżenie o trybie przezroczystym (urządzenie tylko przekazuje sygnały innemu programowi).
- Przyciski GPIO działają po wymianie kluczy z węzłem; `/ping`, `/hello` i `/test` działają też dla węzłów, których rola blokuje zwykłe wiadomości.

</details>

<a id="pl-health"></a>

## ❤️ Zdrowie sieci i diagnostyka

Ocena węzłów, wykresy, raporty.

<details>
<summary><b>Szczegóły</b></summary>

**Zdrowie sieci** to osobna zakładka, której nie ma w oryginale:

- ocena węzłów z filtrem „Tylko problemy”, sortowaniem, przypinaniem i wyszukiwarką,
- kategorie: zasilanie, sygnał, obciążenie pasma, środowisko, zasoby węzła (CPU, pamięć), ruch i sąsiedzi,
- wykresy od 1 godziny do całej historii oraz rankingi „Podsumowanie” (domyślnie za 7 dni),
- ruch jako tempo (na minutę, godzinę lub dobę) z liczbami z godziny, dnia i 24 godzin oraz tendencjami według pory dnia, dni tygodnia i godzin,
- podsumowanie za wybrany okres (od doby do wszystkiego): urządzenia nowe i te, które zniknęły, stali bywalcy, krótkie wizyty, czasy obecności i nieobecności,
- raporty do PDF, HTML, Markdown, tekstu i CSV,
- odwrócenie znaku prądu i wskazania zasilania dla czujników podłączonych odwrotnie.

**Diagnostyka na żądanie** (w szczegółach węzła) odpytuje wybrany węzeł o bieżące dane: statystyki, ping, węzły w zasięgu, błędy routingu, użycie portów i eteru, ostatnie pakiety, historię odbioru, wersję MT_SW_FIRMWARE i (od v3) sieć LAN. Wymaga MT_SW_FIRMWARE z modułem OnDemand; inne oprogramowanie nie odpowie. Funkcja pochodzi z forka firmware `musznik/firmware`.

Poza tym: statystyki wspólne dla baz różnych radii, dołączanie statystyk z pliku kopii, **częstość danych** (co 1–60 minut) i informacja o sygnale Wi-Fi urządzenia.
- Filtr po ocenie (dotknięcie liczby, np. „Źle”), cztery widoki wykresu (linia, zegar, słupki, mapa cieplna), pomijanie odczytów ze złym czasem, chowana karta podsumowania.
- Zasoby węzła (CPU, pamięć) wymagają MT_SW_FIRMWARE. Wyniki diagnostyki można zapisać i udostępnić.

</details>

<a id="pl-sniffer"></a>

## 🔍 Sniffer

Podgląd ruchu z radia i MQTT.

<details>
<summary><b>Szczegóły</b></summary>

Pokazuje ruch w sieci, którego zwykle nie widać. Dwa źródła (naraz jedno): **Radio** (to, co słyszy podłączone urządzenie) i **MQTT** (ruch na brokerze).

- Nadawca, odbiorca, kanał, skoki, sygnał i treść pakietu po dotknięciu; odszyfrowywanie znanymi kluczami kanałów.
- Grupowanie kopii tego samego pakietu, licznik bufora, automatyczne przewijanie.
- Kopiowanie, zapis do pliku (tekst, JSON, CSV) i wczytywanie zapisu.
- Radio wymaga MT_SW_FIRMWARE (i może spowalniać zwykłe wiadomości); MQTT wymaga tylko skonfigurowanego brokera. Funkcja radiowa pochodzi z `musznik/firmware`.
- **Panel debugowania** ma też kartę z logami samego radia.
- Potwierdzenie przed włączeniem (MQTT przerywa na ten czas „Proxy MQTT na tym telefonie”), ukrywanie ramek własnego węzła, wczytany log zostaje do wyczyszczenia.

</details>

<a id="pl-map"></a>

## 🗺️ Mapa i teren

Offline, wędrówki, panorama, AR.

<details>
<summary><b>Szczegóły</b></summary>

- Mapa MapLibre, domyślnie OpenStreetMap; w ciemnym motywie ciemna. Otwiera się na wszystkich węzłach.
- **Mapy offline:** pobieranie obszaru (promień do 1000 km, wybór szczegółowości).
- Węzły w tym samym miejscu są rozsunięte, filtry po liczbie skoków i odległości, „Pokaż na mapie” w szczegółach węzła.
- **Połączenia i sąsiedzi** rysowane liniami w kolorze jakości sygnału.
- **Trasa (traceroute)** na mapie z siłą sygnału każdego skoku; gdy brakuje ostatniego przekaźnika, aplikacja podpowiada prawdopodobny.
- **Warstwy:** cieniowanie terenu, radar pogodowy, przybliżone zasięgi węzłów, prognoza propagacji z pogody, import KML, KMZ i GeoJSON.
- **Wędrówki:** nagrywanie trasy ze zdjęciami, statystyki, zapis zasięgu po drodze, odtwarzanie i udostępnianie linkiem.
- **Pomiar zasięgu:** trasa kolorowana sygnałem, porównanie dwóch tras, KML, wirtualny spacer w 3D; osobno nagrywanie trasy z eksportem GPX.
- **Panorama terenu**, widok 3D mapy i widok sieci przez aparat (AR).
- Filtry „Maks. liczba skoków” i „Maks. odległość”, przełącznik połączeń między węzłami, lista wyboru dla węzłów w jednym miejscu, plakietki z ogonkiem wskazującym dokładny punkt.
- Mapy offline odświeżane co 30 dni (lub przyciskiem); serwer OpenStreetMap nie lubi masowego pobierania, więc pobieraj małe obszary. Własne źródło kafelków i pliki MBTiles.
- Warstwy: propagacja dla kilku zapisanych obszarów, zasięgi węzłów z filtrem czasu i odległości.
- **Wędrówki** także: połączenie z Health Connect / Apple Zdrowie, zapis zasięgu z eksportem CSV i GeoJSON, wybór źródła pozycji, tryb ciszy, „Odtwórz wędrówkę” u odbiorcy. „Pokaż na mapie” pod wykresem zaznacza na trasie wybraną chwilę.
- **Panorama terenu:** budynki, lasy, jakość do wyboru, teren zapisywany do pracy bez internetu (do 100 km).

</details>

<a id="pl-planner"></a>

## 📐 Mesh Link Planer

Łącza, zasięg, najlepsze miejsce, anteny.

<details>
<summary><b>Szczegóły</b></summary>

Planer zasięgu radiowego wbudowany w aplikację (model ITM / Longley-Rice).

- Łącze między punktami A i B: z listy węzłów, z mapy, ze współrzędnych lub ze stacji; przekrój terenu, strefa Fresnela i ocena widoczności.
- Parametry anten, mocy i kabli dla każdej strony, bilans łącza, kąty anten, porównanie z pomiarem.
- **Zasięg** wokół punktu i **najlepsze miejsce na węzeł**.
- Opcjonalnie budynki i lasy z OpenStreetMap oraz wpływ pogody.
- Eksport do PDF, CSV, KML, GeoJSON i PNG. Teren zapisany wcześniej działa bez internetu.
- **Kalkulator anten:** wymiary wielu typów anten z rysunkiem i stratami toru.

Wyniki to przewidywania, nie gwarancja zasięgu.
- Pasma amatorskie od 169 MHz do 2,4 GHz i dowolna częstotliwość od 20 MHz do 20 GHz; domyślnie Narrow Fast, 869,44165 MHz.
- Kreator kabli i złączy, kierunek i pochylenie anteny, namiary; zasięg z uwzględnieniem zabudowy i roślinności; odbicia od ziemi.
- Porównanie wyników (do 12) i eksport także do JSON. Punkty A i B wybierasz samodzielnie; bez danych terenu wynik jest częściowy i planer to mówi.
- Kalkulator ma 13 typów anten, „Moje anteny”, „Użyj w planerze” i zapis wyniku.

</details>

<a id="pl-signal"></a>

## 📶 Jakość sygnału i korekta LNA

Kolory i korekta LNA.

<details>
<summary><b>Szczegóły</b></summary>

- Ocena sygnału (SNR względem presetu, RSSI może ją obniżyć) w czterech kolorach: złoty (dobry), czerwony (wystarczający), fioletowy (słaby), biały (brak).
- **Korekta LNA:** jeśli masz wzmacniacz odbiorczy, wpisujesz jego wzmocnienie, a aplikacja poprawia pokazywany szum i RSSI. Osobno dla własnego urządzenia i dla innych węzłów; surowe dane zostają bez zmian.
- Wartość szumu tła z własnymi progami kolorów, wykresy i historia z uwzględnioną korektą.

</details>

<a id="pl-firmware"></a>

## 🔧 Aktualizacja oprogramowania radia

USB i Bluetooth, bez web flashera.

<details>
<summary><b>Szczegóły</b></summary>

- Wybór **„Oryginalne” albo „Nasze MT_SW”**, z listą modeli i wersji. Nasze pobiera się z kontrolą sumy i można je zapisać, by wgrać bez internetu.
- Zakładki „Podłączone urządzenie” i „Inne urządzenie”; przez USB lub Bluetooth. Można wgrać własny plik, także na urządzenie spoza listy (z ostrzeżeniem).
- Gdy żadne urządzenie się nie łączy (nieudane wgranie, pusty układ), można wgrać plik przez kabel.
- **nRF52 przez Bluetooth:** ustawienia na słabe łącze, pomiar sygnału, ponawianie. Na Androidzie i iPhonie/iPadzie można też wybrać aktualizację biblioteką Nordic.
- **ESP32 przez Bluetooth:** także urządzenie pracujące normalnie, bez łączenia go z aplikacją (wymaga partycji OTA).
- **Kopia ustawień urządzenia** przed aktualizacją, z przywracaniem.
- **ESP32 przez USB** (Android i komputer): pełna instalacja, dodatkowe pliki, czyszczenie pamięci, kopia całej pamięci, informacje o układzie, monitor portu. Te narzędzia ESP32 nie są jeszcze sprawdzone na urządzeniu.
- **Bootloader:** wersja urządzenia, aktualizacja przez Bluetooth i USB (także własny plik), zapisane bootloadery i wydania do użycia w terenie; czyszczenie nRF52 przez Bluetooth; wybór rodzaju nieznanego sprzętu.
- Czysta instalacja ESP32 sama pobiera plik fabryczny; kompresja, prędkość do 921600, kontrola rozmiaru pliku.

</details>

<a id="pl-look"></a>

## 🎨 Wygląd i wygoda

Motywy, animacje, dla leworęcznych.

<details>
<summary><b>Szczegóły</b></summary>

- Nazwa MT_SW_APP, własna ikona i paleta złoto/granat; instaluje się obok oryginalnej aplikacji.
- Jeden ekran **Wygląd**: motywy (także „Nasycony”), jaskrawość, czcionki, rozmiar interfejsu, ikona, pływający dolny pasek.
- **Przyciski po lewej** dla leworęcznych.
- Płynne animacje (styl i szybkość do wyboru, można wyłączyć) i spokojne przewijanie list.
- Komunikaty o nowych wersjach aplikacji i okno „Nowości w aplikacji”.
- Polski interfejs i pomoc (z powiększaniem tekstu); 39 wersji językowych, wszystkie przetłumaczone do końca (poza polskim i angielskim w dużej części maszynowo).
- Przyciski szkło/klasyczne, style plakietek węzłów, skala interfejsu 50–200%, wybór czcionki i jej grubości (osobno tytuły), suwak szybkości przewijania list, „Nowe wiadomości poniżej”.
- Powiadomienia o nowych wersjach: sprawdzanie dwa razy dziennie, przypomnienie co dwa dni; wersje testowe opcjonalnie. Testowe powiadomienia.

</details>

<a id="pl-extras"></a>

## 🧩 Widżety, asystent i gierki

Widżety, asystent, gierki.

<details>
<summary><b>Szczegóły</b></summary>

- **Widżety** (Android, iPhone/iPad): statystyki MT_SW, SOS, statystyki lokalne, śledzenie węzła, telemetria, wiadomości, trasa, mapa węzłów; przyciski w szybkich ustawieniach i Centrum sterowania, Live Activity na iPhonie.
- **Asystent, tłumacz i dyktowanie** działają na urządzeniu; modele pobiera się w aplikacji. W przeglądarce wybór modeli jest mniejszy.
- **Gierki:** Łowca pakietów, Meshowy wąż i Łącznik.
- **Asystent** odpowiada na pytania o sieć i aplikację, liczy (np. długość dipola, EIRP, czas nadawania), szuka w wiadomościach, otwiera ekrany przyciskami, czyta na głos, pamięta rozmowy; internet tylko po włączeniu. Modele pobierasz i usuwasz osobno.
- **Gierki** mają instrukcje, rekordy i możliwość skasowania postępu; Łącznik ma 12 poziomów.

</details>

<a id="pl-data"></a>

## 🔐 Dane, kopie i prywatność

Kopie danych, bez zbierania statystyk.

<details>
<summary><b>Szczegóły</b></summary>

- **Kopia danych aplikacji:** jeden plik z danymi radia, ustawieniami i tym, co trzymasz w aplikacji; osobno kopia samych ustawień lub wyglądu. Pliki działają na różnych platformach.
- **Kopia kluczy** urządzenia w szyfrowanym magazynie (poza przeglądarką).
- Przy pierwszym uruchomieniu okno z warunkami korzystania; w „O aplikacji” można wyczyścić wszystkie dane.
- Logi do zgłaszania błędów zostają u Ciebie, dopóki sam ich nie wyślesz. Aplikacja nie zbiera statystyk ani raportów o awariach ([PRIVACY.md](PRIVACY.md)).
- Dane węzłów i wiadomości wysłane do sieci mogą być publicznie widoczne w Internecie — mówią o tym warunki przy pierwszym uruchomieniu; bez zgody aplikacja się zamyka.

</details>

<a id="pl-help"></a>

## 🤝 Pomoc, zgłoszenia i wsparcie

Zgłoszenia i Ko-fi.

<details>
<summary><b>Szczegóły</b></summary>

- **Zgłoś błąd lub pomysł** w ustawieniach: odnośniki do Discorda, WhatsApp i Signal.
- Ekran powitalny z opisem naszych funkcji i pełna dokumentacja po polsku w aplikacji.
- Okna z informacjami o sieci pokazują się od czasu do czasu, a przy zdalnej konfiguracji pojawia się osobne.
- **Wesprzyj projekt** (Ko-fi): dobrowolne wpłaty trafiają na konto dewelopera aplikacji (spontanicznemajsterkowanie), który dzieli je na potrzeby ekipy (cheaterenator – MT_SW_FIRMWARE, kamkom21 – lokalny bot).
- Do nas można też napisać przez samą sieć mesh w województwie świętokrzyskim.

</details>

<a id="pl-licences"></a>

## 📚 Licencje i podziękowania

<details>
<summary><b>Szczegóły</b></summary>

- Połączenie z urządzeniem: biblioteka Meshtastic SDK (org.meshtastic sdk), licencja GPL-3.0.
- **Mesh Link Planer – źródła i licencje:**
  - MeshMap Planner (ModerateWinGuy) – inspiracja podejściem i wartościami domyślnymi; licencja GPL v3; github.com/ModerateWinGuy/MeshMap-Planner
  - Meshtastic Site Planner – inspiracja podejściem i wartościami domyślnymi; licencja GPL-3.0; site.meshtastic.org
  - SPLAT! – John A. Magliacane, KD2BD; licencja GNU GPL; inspiracja dla obliczeń Longley-Rice
  - Model propagacji: NTIA/ITS Irregular Terrain Model (Longley-Rice); domena publiczna; port na Kotlin, zmodyfikowany (https://github.com/NTIA/itm)
  - Dane terenu: © Mapterhorn i źródła przez nią agregowane (mapterhorn.com/attribution); licencje źródeł wg strony projektu
  - Dane pogodowe (opcjonalne): Open-Meteo.com; licencja CC BY 4.0
  - Dane mapy i przeszkód (budynki, lasy; opcjonalnie, przez Overpass API): © współtwórcy OpenStreetMap; licencja ODbL (openstreetmap.org/copyright)
  - Dane kabli i złączy: karty katalogowe producentów (Times Microwave, Belden, Huber+Suhner, SSB-Electronic, CommScope/Andrew, Fairview Microwave i inni); wartości przybliżone są oznaczone w planerze — szczegóły w [docs/planner-cable-sources.md](docs/planner-cable-sources.md)
- Program na licencji GPL v3, bez żadnej gwarancji. Wyniki planera są predykcjami, a nie gwarancją zasięgu.

</details>

<a id="pl-credits"></a>

## 🙏 Podziękowania

- Za korektę tłumaczeń oraz część pomysłów na nowe funkcje odpowiada [cheaterenator](https://github.com/cheaterenator).

<a id="pl-license"></a>

## 📜 Licencja, nazwa i cudze treści

Kod jest otwarty, na licencji GNU GPL v3 — możesz go używać, zmieniać i udostępniać dalej na jej zasadach. Prosimy o dobre praktyki:

- zmienioną lub cudzą wersję programu nazwij inaczej i zaznacz, że nie pochodzi od nas;
- nie przedstawiaj swojego produktu, strony ani grupy jako oficjalnego projektu naszego ani twórców oryginału, jeśli nim nie jest;
- nasze teksty, zrzuty ekranu i dokumentację możesz cytować z podaniem autora i źródła;
- jeśli chcesz napisać o projekcie lub sieci, odezwij się do nas wcześniej — pomożemy sprawdzić fakty; prosimy nie publikować prywatnych danych osób tworzących projekt.

Nie odpowiadamy za informacje, artykuły, filmy, strony ani wypowiedzi osób i podmiotów trzecich, w tym za błędne, nieaktualne lub niezwiązane z nami fakty. Odcinamy się od stron, struktur, grup i osób, które piszą lub mówią o nas bez kontaktu z nami i bez udziału w naszej społeczności i sieci. Rzetelne informacje o projekcie są w naszych własnych kanałach i repozytoriach (GitHub MT-SW, mt-sw.pl). Pytania i zgłaszanie błędów: przez nasze kanały (lokalne grupy, Discord/WhatsApp/Signal, sieć mesh).

Zgodność z GPL v3: pełny tekst licencji jest w pliku [LICENSE](LICENSE), a w aplikacji (ekran „O aplikacji” i „Podziękowania”) są informacje o prawach autorskich, brak gwarancji, odnośnik do licencji, lista cudzych projektów z ich licencjami (także silniki llama.cpp i whisper.cpp, ggml) i odnośnik do kodu źródłowego. Kod źródłowy każdej wersji jest w tym repozytorium pod odpowiednim znacznikiem lub commitem. Wpłaty (np. Ko-fi) są całkowicie dobrowolne, niczego w aplikacji nie odblokowują i nie warunkują żadnej funkcji; aplikacja zawsze zostaje darmowa.

**Prywatność:** [PRIVACY.md](PRIVACY.md) (PL i EN) opisuje, jakie dane przetwarza aplikacja; nie zbiera statystyk ani raportów o awariach. Informacja o zmodyfikowanej wersji i autorstwie: [NOTICE](NOTICE).

**Znak towarowy:** Meshtastic® jest zarejestrowanym znakiem towarowym Meshtastic LLC. MT_SW_APP to zmodyfikowany fork aplikacji Meshtastic-Android; nie jest powiązany z projektem Meshtastic ani przez niego zatwierdzony.

<a id="pl-status"></a>

## ℹ️ Status i zastrzeżenia

- Wydania i wersje testowe są na [stronie wydań](https://github.com/MT-SW/MT_SW_APP/releases); bieżące zmiany na gałęzi `main`.
- Pełna lista zmian: [CHANGELOG.md](CHANGELOG.md) (sekcja „MT_SW — zmiany forka”).
- Fork korzysta z tej samej licencji GPL-3.0 co projekt macierzysty.

---
*Bazuje na [meshtastic/Meshtastic-Android](https://github.com/meshtastic/Meshtastic-Android). Nieoficjalny, niezwiązany z Meshtastic LLC.*

---

<a id="en"></a>

# 🇬🇧 English

An app for LoRa mesh radio networks, developed for the **Świętokrzyskie** network ([mt-sw.pl](https://mt-sw.pl)) but useful in any network of this kind. It connects to a radio over Bluetooth, Wi-Fi or USB and lets you send messages, see nodes on a map, check the health of the network and configure the device. It is a modified, unofficial version (fork) of [Meshtastic-Android](https://github.com/meshtastic/Meshtastic-Android): it has what the original has, plus the additions described below.

**Runs on:** Android, desktop (Windows, macOS on Apple processors, Linux), iPhone and iPad, and the web browser. The TV version is not released yet. Downloads are on the [releases page](https://github.com/MT-SW/MT_SW_APP/releases), the list of changes is in [CHANGELOG.md](CHANGELOG.md).

Most of our additions are in **Settings → MT_SW features**; fuller descriptions are in the app: Help and documentation → "MT_SW features".

**Contents:** [What it does](#en-features) · [Installation](#en-install) · [Support the project](#en-help) · [Licence](#en-license) · [Change list](CHANGELOG.md)

<a id="en-features"></a>

## ✨ What it does

| | Area | In short |
|---|---|---|
| 💻 | [**Platforms**](#en-platforms) | where it runs |
| 📟 | [**Devices**](#en-devices) | up to three radios at once, separate windows |
| 💬 | [**Messages**](#en-messages) | send later, fill in from the internet, translator |
| 🆘 | [**SOS and safety**](#en-sos) | alarm with your position, return guard |
| 📡 | [**Nodes**](#en-nodes) | list, node watch, cleanup, labels |
| 🎛️ | [**Remote management**](#en-remote) | GPIO, lists and contacts over the mesh |
| ❤️ | [**Network health**](#en-health) | node ratings, charts, reports |
| 🔍 | [**Sniffer**](#en-sniffer) | traffic from the radio and MQTT |
| 🗺️ | [**Map and terrain**](#en-map) | offline, hikes, panorama, AR |
| 📐 | [**Mesh Link Planner**](#en-planner) | links, coverage, best spot, antennas |
| 📶 | [**Signal quality**](#en-signal) | colours and LNA correction |
| 🔧 | [**Radio update**](#en-firmware) | USB and Bluetooth, no web flasher |
| 🎨 | [**Look and comfort**](#en-look) | themes, animations, left-handed layout |
| 🧩 | [**Extras**](#en-extras) | widgets, assistant, games |
| 🔐 | [**Data and privacy**](#en-data) | backups, no statistics collected |
| 🤝 | [**Help and support**](#en-help) | reports and Ko-fi |

<a id="en-install"></a>

## 📦 Installation and requirements

Files are on the [releases page](https://github.com/MT-SW/MT_SW_APP/releases) (a given release may not have all of them).

| System | File | Requirements and notes |
|---|---|---|
| Android | `.apk` (without Google services) | Android 8.0 or newer; installs next to the original, new version over old |
| Windows | `.msi` or `.exe` | 64-bit (x64) |
| macOS | `.dmg` | macOS 12 or newer, Apple processors only (M1 and later) |
| Linux | `.flatpak` | x86_64; works on most distributions |
| Linux | `.deb`, `.rpm` | x86_64; Debian/Ubuntu and Fedora-like |
| Linux | `.AppImage` | x86_64; one file, no installation |
| iPhone, iPad | unsigned `.ipa` | iOS 17.5 or newer; installed with AltStore or Sideloadly |
| Browser | `.zip` package with a server | Python 3.10 or newer |

The desktop installers have no paid signature, so the system may warn on first start.

Flatpak (in the folder with the downloaded file):

```bash
flatpak install --user MT_SW_APP-linux_*.flatpak
```

**Browser package:** after unpacking, on Windows run `server\web\start-windows.bat`, on Mac and Linux:

```bash
python3 server/web/server.py --site build/web --logs logs --port 8765 --radio-relay
```

Then open `http://localhost:8765`. Serving over the network with https is described in [server/web/README.md](server/web/README.md).

Building from source: `./kotlin` (the JDK is downloaded automatically); Linux ARM64 can be built yourself with `scripts/desktop-release.sh`.

<details>
<summary><b>Installing on iPhone and iPad, step by step</b></summary>

You need: an iPhone or iPad with iOS 17.5 or newer, a computer (Windows or Mac), a cable, your own Apple ID (a free one is enough) and the `.ipa` file from the [releases page](https://github.com/MT-SW/MT_SW_APP/releases). The app is not in the App Store.

**Way 1: AltStore Classic** (can renew the signature by itself)

1. Windows: install iTunes from the Microsoft Store. Download [AltServer](https://altstore.io) and start it. Mac: move AltServer to Applications and start it.
2. Connect the phone with a cable, unlock it and confirm "Trust This Computer". Turn on syncing over Wi-Fi in iTunes (Mac: in Finder).
3. Click the AltServer icon next to the clock (Mac: in the menu bar), choose **Install AltStore**, then your phone, and enter your Apple ID and password.
4. On the phone: **Settings → General → VPN & Device Management** → your Apple ID → **Trust**.
5. On the phone: **Settings → Privacy & Security → Developer Mode** → turn it on and restart the phone.
6. Save the `.ipa` file in the Files app on the phone. Open AltStore → **My Apps** → **+** and pick the file. If it asks about app extensions, keep them: they are the widgets.

**Way 2: Sideloadly**

1. Install [Sideloadly](https://sideloadly.io) on the computer (Windows also needs iTunes).
2. Connect the phone with a cable and confirm "Trust This Computer".
3. Drag the `.ipa` file into the program window, enter your Apple ID, press **Start** and give the password.
4. Do steps 4 and 5 of way 1 on the phone.

**Good to know**

- With a free Apple ID the app works for **7 days**, then the signature has to be renewed. AltStore does it by itself (or with the button next to the app) while the phone and the computer running AltServer are on the same Wi-Fi. With Sideloadly you install it again.
- A free Apple ID allows at most 3 such apps at a time (AltStore counts too).
- Updating: install the new `.ipa` the same way, with the same Apple ID and **without deleting** the old app, so the data stays. Make a data backup in the app first.

</details>

<a id="en-platforms"></a>

## 💻 Platforms

All versions are built from one code base (Kotlin and Compose Multiplatform), so they look and behave the same. Differences come from what the device can do.

<details>
<summary><b>iPhone and iPad</b></summary>

The original Meshtastic-Android app has no iOS version; ours does. It works in portrait and landscape, connects to the radio over Bluetooth and Wi-Fi (with network search), uses notifications, GPS, compass, barometer, microphone and camera, opens `meshtastic://` links (channels, contacts) and updates the radio firmware.

- **Keep running in the background** (MT_SW features → Work in the background, off by default): keeps the Wi-Fi link while the app is not on screen. Needs the "Always" location permission; the position is not sent anywhere. Bluetooth comes back on its own even after the app was closed.
- **Background refresh** (on by default, no location): the system wakes the app now and then for a short while.
- **Installing without a paid Apple account:** AltStore or Sideloadly signs the `.ipa` file with your own Apple ID. With a free Apple ID it has to be installed again every 7 days. Step-by-step instructions are under "Installation and requirements". Building from source is described in [iosApp/README.md](iosApp/README.md).
- **Missing:** secrets are kept in the app's private folder (not in Keychain).
- On iPhone and iPad the "Saturated" theme is the default, and a widget replaces the permanent statistics notification.
- QR code scanner, sharing text, photos and files, offline maps (also MBTiles), a quick return to the map without reloading.
- Choice of app icon style (light, dark, clear, tinted or as the system). Chart screens on iPad: chart on top, list below.
- A Mac is not needed for the installation itself; Bluetooth does not work in the simulator.

</details>

<details>
<summary><b>Desktop</b></summary>

- Installers: Windows (.msi, .exe), macOS (.dmg), Linux (.flatpak, .deb, .rpm, AppImage). A new version installs over the old one.
- Start with the computer, also hidden in the tray.
- Enter makes a new line, Ctrl+Enter sends.
- The map, a node and a chat can be opened in a separate window.
- Windows-like scrollbars; the third column of the node view follows the selected node.
- On Windows the app shows notifications itself (under the name MT_SW_APP); a tap opens the conversation.
- Saving and loading the device configuration to a file.
- One copy of the program, a tray icon, a data folder of your choice.

</details>

<details>
<summary><b>Browser</b></summary>

- The same features with nothing to install. USB and Bluetooth work in Chrome, Edge and Opera, over https or on localhost.
- For security reasons there is no backup of device keys and no remembering of lockdown passphrases.
- Map and terrain already looked at work without internet.
- Log: the debug panel, or the page address with `?log` (works even when the app does not start).
- Your own server: [server/web/README.md](server/web/README.md) (the planner and the panorama fetch terrain through it).
- Also in the browser: the SOS siren, webcam photos, label printing, radio update; map layers stay after a reload.
- In the browser, the network devices pane says what to do when a Wi-Fi connection does not work.
- Also: several photos at once, ringtone preview, camera view with the mesh overlay (phone and tablet), statistics sync between radios.
- "Report a bug or idea" downloads one file with the note and the log to attach in the group.

</details>

<details>
<summary><b>TV (Android TV / Google TV)</b></summary>

> The TV version is not tested yet and we are not releasing it for now.

It is the ordinary APK with maps without Google services (fdroid). Remote control, also for the games, SOS alarm, map, radio screen and horizon view. A TV shows no notifications and usually has no camera or NFC. See Settings → "On a TV".
The Chirpy Hop game: OK starts and stops. A new version installs over the old one (data stays) and the app announces it at start. Choosing files works only if the TV has a window for it; links appear as a QR code for your phone.

</details>

<a id="en-devices"></a>

## 📟 Connecting and several devices

Up to three radios at once, separate windows.

<details>
<summary><b>Details</b></summary>

- **Fixed position from your location** (phone, browser and computer): one button fills the radio’s position settings with the place of the device the app runs on.
- **Connection center:** up to three saved devices, each with a permanent connection, in the background too. The chooser in the top bar only switches the view and disconnects nothing. Every device has its own database, and those in the background keep collecting messages, nodes, positions and telemetry.
- **A separate window for a device** (desktop and browser): the whole app with a second device in its own window or tab, with its own settings and history.
- **Multiplexer TCP/BT:** other programs connect to the app as if it were the device (network or Bluetooth). Off by default; can be limited to reading, or administration and messages can be blocked. An access password can be set (off by default).
- **Device comparison** side by side and a **Console** with simple commands.
- **Stronger channel encryption** (use_aead): a switch in the channel settings and in the console; everyone on the channel needs it. Experimental feature, needs firmware 2.8.1 or newer.
- The connection icon changes colour: gold (connected), white (connecting), red (disconnected), purple (device asleep), and blinks when sending and receiving.
- Recognizes the MT_SW_FIRMWARE radio firmware and shows its name.
- **Local TAK server** for ATAK and similar programs.
- More reliable Bluetooth reconnection; the list of recent network devices remembers up to 20 entries.
- **Force stop the app:** disconnects the device and closes the app completely.
- Saved devices reconnect after a drop; the first window manages the places, and a new window can copy the settings from the main one (AI models, terrain and buildings are shared).
- **Radio Wi-Fi:** scan for networks and send the chosen one to the radio.
- Signal strength of the phone's Bluetooth and of the device's Wi-Fi (chart, link drops and their reason).

</details>

<a id="en-messages"></a>

## 💬 Messages

Send later, fill in from the internet, translator.

<details>
<summary><b>Details</b></summary>

- **Long messages** are split into parts and put together by the receiver. People with other apps see the parts with a tag.
- **Photos:** from the gallery or the camera. The photo goes to a public server and only the link goes over radio (the app warns first). A photo from the viewer can be saved. Previews of images from links are switched on in privacy settings.
- **Send later:** at a chosen time, and in a direct chat also when the person is reachable. **Automatic retry** sends failed messages again.
- **Fill in from the internet:** messages the radio missed can be fetched from sites that record traffic or from your own MQTT buffer; they are marked "from the internet".
- **Received in 24 hours:** messages saved the moment they arrive, readable even after a crash.
- **Message archive:** a copy in a chosen folder (text, CSV, Markdown), optionally encrypted with a password, with restoring.
- **Muting:** a conversation, a channel or one device on a channel, from one hour to "always".
- **Who relayed a message:** the full list of relay nodes in "Delivery status". Status colours show whether it arrived.
- Ready network quick replies, a channel description (your own note), a red open lock on a reply encrypted only with a channel key.
- "Send later": up to a week ahead; a waiting message shows as "Scheduled" and can be cancelled. Retries after 2, 5, 10, then 15 received packets.
- Sources for filling in: MT_SW, lorastats.pl, MeshView, MeshMap, PotatoMesh; MQTT buffer 1 to 24 hours. "Check on the internet" shows the gateways that received a message; for someone else’s, a tap on the signal or hops line under the bubble is enough.
- **Translator:** a message, text before sending or a whole channel; translations can be saved to a file. **Dictation:** the "Dictate" button. In the browser, messages can also be translated by the browser's built-in translator.

</details>

<a id="en-sos"></a>

## 🆘 SOS and safety in the field

Alarm with your position, return guard.

<details>
<summary><b>Details</b></summary>

- **Sending SOS:** a button in the top bar (hold it) and a big button on the SOS screen. The alarm with your position goes to chosen channels and nodes.
- **Receiving SOS:** a screen with a big sign and a siren until you confirm (on a phone also when locked, with vibration and torch), ready answers and "Show on the map". Only an SOS sent from this app starts the alarm, not ordinary text.
- **Alarm settings:** chosen nodes, quiet hours with exceptions, different sounds, history with CSV export, repeating, list of confirmations.
- **SOS widget:** the alarm by several quick taps (on iPhone also on the lock screen).
- **Return guard:** set a time; without a confirmation the app sends an SOS by itself.
- Options: alarm only after a second SOS, a separate text for a channel or node, sound per node (siren, bell, silent), who confirmed, a notification on an answer and stopping the repeating, rings on the map round nodes that answered.
- Shortcuts: an Android quick settings tile and the Siri shortcut "SOS MT_SW".
- The return guard reminds you before the time and sends an SOS 10 minutes after it without a confirmation.

</details>

<a id="en-nodes"></a>

## 📡 Nodes

List, node watch, cleanup, labels.

<details>
<summary><b>Details</b></summary>

- A search that filters the list as you type, the relay node's name ("via…") and the hop count on the list. Hops are also drawn as a row of dashes, on received messages too. "Icons only" removes the hops and channel labels, and they drop by themselves when space runs out.
- **Asking on a chosen channel.** With secondary channels, hold (or right-click) the refresh of a node's details, position or route and pick the channel.
- **Tappable node plates.** A tap on a node plate leads to the node's details: "via…" on the node list and in messages, the relays in the message status window, the gateways from "Check on the internet", the plate above the reply field and in the history received from the internet. When several nodes match the end of the number, the app asks which one to open.
- **Activity status:** whether someone is connected to a node.
- **Node watch** (a notification when a node goes silent), availability history, **weekly network report** (off by default).
- **Node database cleanup:** manual (also on the radio) and automatic after a chosen time of silence; favourites and ignored stay.
- Adding a contact by node ID (`!a1b2c3d4`).
- **`/ping`, `/hello`, `/test` buttons** on the node screen.
- Help sheets explaining device roles, security and connection icons; roles have localized names and outdated ones are hidden.
- **Node colour when generating a key:** the app searches for a key that gives the chosen colour (firmware 2.8 or newer).
- **QR code labels** on Niimbot D110 and B1 printers; saving a QR code to a file.
- **Our own device pictures** built into the app (nothing is downloaded from the internet); a tap on the picture in node details shows it on the whole screen, where you can enlarge it with the + and − buttons, two fingers or the mouse wheel, drag it around and close it with the X button. Nodes running on a Raspberry Pi or another Linux computer have a drawing of a Raspberry Pi 5 with a LoRa HAT; in the node details it enlarges to the boards, connectors and pins. On the whole screen the device is shown alone, and the list button brings up the pins and parts described, with a note that they are for guidance and may contain differences or mistakes.
- **Firmware update.** A newer version is at the top and picked by default right away, also for MT_SW_FIRMWARE, and new boards of a release appear in the list without an app update.
- **Firmware update** also picks the file for devices the server list lacks: CircuitMess Chatter 2, Heltec HRU-3601, Capsule Sensor V3, Sensor Hub, M5Stack CoreS3, LILYGO T-ETH Elite, Hackaday Communicator, ThinkNode G3.
- You can now also pick by hand in the firmware update: M5Stack CoreInk, RadioMaster 900 Bandit and Bandit Micro, T-LoRa V2.1-1.6 TCXO, Feather DIY and Wio-WM1110 Dev Kit.
- **Pictures in a case or bare boards**, your choice in Look settings (RAK4631, Heltec V3, T114). Private or unknown hardware shows an unknown-device picture.
- "By activity" sorting and an "Active only" filter, status queries (manual and automatic), activity notifications.
- An extra line on the list (air, packets, voltage, hardware), the neighbour window on tapping the icon.
- Cleanup: threshold 1–90 days, checked every 1–30 days (off by default), also nodes with a mismatched key.

</details>

<a id="en-remote"></a>

## 🎛️ Remote management

GPIO, lists and contacts over the mesh.

<details>
<summary><b>Details</b></summary>

- **Remote GPIO:** read and set pins of another node (Remote Hardware module and exchanged keys); instructions are under "i" on the GPIO card.
- **Remote favourites, ignored and contacts** over the LoRa mesh, with delivery confirmation. Pick many nodes at once or type the ID of a node that is not on your list. With MT_SW_FIRMWARE v3 and an admin key you can see the remote lists.
- **How this differs from the original:** the original has its own "Contacts and favorites" screen. We kept our panel (many nodes at once, typed ID, reading the lists) and took over the confirmation before "Ignore" (and before favourite), the order for the Client Base role and a fix of the contact export.
- **Traffic Management:** the configuration screen is restored.
- Frequency offset in kHz, coding rate 4/5 for Narrow presets, the "Neighbor info" interval picked from a list.
- Transparent mode warning (the device only passes signals to another program).
- GPIO buttons work after keys are exchanged with the node; `/ping`, `/hello` and `/test` also work for nodes whose role blocks ordinary messages.

</details>

<a id="en-health"></a>

## ❤️ Network health and diagnostics

Node ratings, charts, reports.

<details>
<summary><b>Details</b></summary>

**Network health** is a separate tab that the original does not have:

- node ratings with a "Problems only" filter, sorting, pinning and search,
- categories: power, signal, air utilization, environment, node resources (CPU, memory), traffic and neighbours,
- charts from 1 hour to the whole history and "Summary" rankings (7 days by default),
- traffic as a rate (per minute, hour or day) with counts of the last hour, today and 24 hours, and trends by time of day, day of the week and hour,
- a summary of a chosen period (from a day to everything): new and gone devices, regulars, short visits, times of presence and absence,
- reports to PDF, HTML, Markdown, text and CSV,
- reversing the current sign and the powered indication for sensors wired backwards.

**On-demand diagnostics** (in node details) asks a chosen node for current data: statistics, ping, nodes in range, routing errors, port and air usage, recent packets, receive history, the MT_SW_FIRMWARE version and (from v3) the LAN. It needs MT_SW_FIRMWARE with the OnDemand module; other firmware does not answer. The feature comes from the `musznik/firmware` fork.

Also: statistics shared between the databases of different radios, attaching statistics from a backup file, the **data interval** (every 1–60 minutes) and the device's own Wi-Fi signal.
- Filter by rating (tap a count, e.g. "Bad"), four chart views (line, gauge, bars, heat map), skipping readings with a wrong time, a collapsing summary card.
- Node resources (CPU, memory) need MT_SW_FIRMWARE. Diagnostic results can be saved and shared.

</details>

<a id="en-sniffer"></a>

## 🔍 Sniffer

Traffic from the radio and MQTT.

<details>
<summary><b>Details</b></summary>

Shows mesh traffic you normally do not see. Two sources (one at a time): **Radio** (what the connected device hears) and **MQTT** (traffic on the broker).

- Sender, receiver, channel, hops, signal and, on tap, the packet content; decryption with known channel keys.
- Grouping copies of the same packet, buffer counter, auto-scroll.
- Copying, saving to a file (text, JSON, CSV) and loading a saved log.
- Radio needs MT_SW_FIRMWARE (and can slow ordinary messages); MQTT needs only a configured broker. The radio feature comes from `musznik/firmware`.
- The **debug panel** also has a tab with the radio's own logs.
- Confirmation before enabling (MQTT interrupts "MQTT proxy on this phone" meanwhile), hiding your own node's frames, the log stays until cleared.

</details>

<a id="en-map"></a>

## 🗺️ Map and terrain

Offline, hikes, panorama, AR.

<details>
<summary><b>Details</b></summary>

- A MapLibre map, OpenStreetMap by default, dark in a dark theme. It opens framed on all nodes.
- **Offline maps:** downloading an area (radius up to 1000 km, choice of detail).
- Nodes on the same spot are spread apart, filters by hops and distance, "Show on map" in node details.
- **Links and neighbours** drawn as lines coloured by signal quality.
- **Traceroute** on the map with the signal of every hop; when the last relay is missing the app suggests the likely one.
- **Layers:** terrain shading, weather radar, approximate node coverage, propagation forecast from the weather, KML, KMZ and GeoJSON import.
- **Hikes:** route recording with photos, statistics, coverage logging on the way, playback and sharing by link.
- **Signal measurement:** a route coloured by signal, comparison of two routes, KML, a virtual 3D walk; separately, route recording with GPX export.
- **Terrain panorama**, 3D map view and the camera (AR) mesh view.
- "Max hops" and "Max distance" filters, a switch for links between nodes, a pick list for nodes on one spot, chips with a tail pointing at the exact position.
- Offline maps refresh every 30 days (or by button); the OpenStreetMap server dislikes bulk downloads, so take small areas. Your own tile source and MBTiles files.
- Layers: propagation for several saved areas, node coverage filtered by time and distance.
- **Hikes** also: Health Connect / Apple Health, coverage log with CSV and GeoJSON export, choice of position source, quiet mode, "Replay the hike" for the receiver. "Show on map" under a chart marks the chosen moment on the route.
- **Terrain panorama:** buildings, forests, selectable quality, terrain saved for offline use (up to 100 km).

</details>

<a id="en-planner"></a>

## 📐 Mesh Link Planner

Links, coverage, best spot, antennas.

<details>
<summary><b>Details</b></summary>

A radio coverage planner built into the app (ITM / Longley-Rice model).

- A link between points A and B: from the node list, the map, coordinates or the station; terrain cross-section, Fresnel zone and a visibility verdict.
- Antenna, power and cable settings for each side, link budget, antenna angles, comparison with a measurement.
- **Coverage** around a point and the **best place for a node**.
- Optionally buildings and forests from OpenStreetMap and the effect of weather.
- Export to PDF, CSV, KML, GeoJSON and PNG. Terrain saved earlier works without internet.
- **Antenna calculator:** dimensions of many antenna types with a drawing and feed-line losses.

Results are predictions, not guarantees of coverage.
- Amateur bands from 169 MHz to 2.4 GHz and any frequency from 20 MHz to 20 GHz; Narrow Fast and 869.44165 MHz by default.
- Cable and connector builder, antenna direction and tilt, bearings; coverage with buildings and vegetation; ground reflections.
- Comparison of results (up to 12) and export also to JSON. You choose points A and B yourself; without terrain data the result is partial and the planner says so.
- The calculator has 13 antenna types, "My antennas", "Use in the planner" and saving the result.

</details>

<a id="en-signal"></a>

## 📶 Signal quality and LNA correction

Colours and LNA correction.

<details>
<summary><b>Details</b></summary>

- A signal rating (SNR against the preset, RSSI can lower it) in four colours: gold (good), red (sufficient), purple (weak), white (none).
- **LNA correction:** if you have a receive amplifier, enter its gain and the app corrects the displayed noise and RSSI. Separately for your own device and other nodes; raw data is unchanged.
- The noise floor with its own colour thresholds; charts and history include the correction.

</details>

<a id="en-firmware"></a>

## 🔧 Radio firmware update

USB and Bluetooth, no web flasher.

<details>
<summary><b>Details</b></summary>

- Choose **"Original" or "Our MT_SW"**, with lists of models and versions. Ours is downloaded with a checksum check and can be saved to be flashed without internet.
- "Connected device" and "Other device" tabs; over USB or Bluetooth. You can flash your own file, also to a device missing from the list (with a warning).
- When no device connects (a failed flash, a blank chip), a file can be written over the cable.
- **nRF52 over Bluetooth:** settings for a weak link, signal measurement, retries. On Android and iPhone/iPad you can also choose to update with the Nordic library.
- **ESP32 over Bluetooth:** also a device that is running normally, without connecting it to the app (needs an OTA partition).
- **A copy of the device settings** before an update, with restore.
- **ESP32 over USB** (Android and desktop): full install, extra files, memory erase, full memory backup, chip information, serial monitor. These ESP32 tools are not yet tried on a device.
- **Bootloader:** the device's version, update over Bluetooth and USB (also your own file), saved bootloaders and releases for use in the field; nRF52 erase over Bluetooth; choosing the type of unknown hardware.
- A clean ESP32 install downloads the factory file itself; compression, speed up to 921600, file size check.

</details>

<a id="en-look"></a>

## 🎨 Look and comfort

Themes, animations, left-handed layout.

<details>
<summary><b>Details</b></summary>

- The name MT_SW_APP, its own icon and a gold/navy palette; installs next to the original app.
- One **Look** screen: themes (also "Saturated"), colour intensity, fonts, interface size, icon, floating bottom bar.
- **Buttons on the left** for the left-handed.
- Smooth animations (style and speed selectable, can be off) and calm list scrolling.
- Notifications about new app versions and a "What's new" window.
- Polish interface and help (with larger text); 39 language versions, all fully translated (largely by machine outside Polish and English).
- Glass or classic buttons, node chip styles, interface scale 50–200%, font and weight choice (titles separately), list scrolling speed slider, "New messages below".
- New version notifications: checked twice a day, reminder every two days; test versions optional. Test notifications.

</details>

<a id="en-extras"></a>

## 🧩 Widgets, assistant and games

Widgets, assistant, games.

<details>
<summary><b>Details</b></summary>

- **Widgets** (Android, iPhone/iPad): MT_SW statistics, SOS, local stats, node tracker, telemetry, messages, traceroute, node map; quick settings and Control Center buttons, a Live Activity on iPhone.
- **Assistant, translator and dictation** run on the device; models are downloaded in the app. The browser offers fewer models.
- **Games:** Packet Catcher, Mesh Snake and Linker.
- The **assistant** answers questions about the mesh and the app, calculates (e.g. dipole length, EIRP, airtime), searches messages, opens screens with buttons, reads aloud, keeps conversations; internet only when enabled. Models are downloaded and removed separately.
- **Games** have instructions, best scores and a way to delete progress; Linker has 12 levels.

</details>

<a id="en-data"></a>

## 🔐 Data, backups and privacy

Backups, no statistics collected.

<details>
<summary><b>Details</b></summary>

- **App data backup:** one file with the radio's data, the settings and what you keep in the app; separate backups of settings or look only. Files work across platforms.
- **Backup of device keys** in an encrypted store (not in the browser).
- On first start a window with the terms of use; "About" can erase all data.
- Logs for bug reports stay with you until you send them. The app collects no analytics or crash reports ([PRIVACY.md](PRIVACY.md)).
- Node data and messages sent into the mesh may be publicly visible on the Internet — the terms on first start say so; without consent the app closes.

</details>

<a id="en-help"></a>

## 🤝 Help, reports and support

Reports and Ko-fi.

<details>
<summary><b>Details</b></summary>

- **Report a bug or idea** in settings: links to Discord, WhatsApp and Signal.
- A welcome screen describing our features and documentation inside the app.
- Information windows about the network appear now and then, with a separate one during remote configuration.
- **Support the project** (Ko-fi): voluntary donations go to the account of the app developer (spontanicznemajsterkowanie), who shares them among the team's needs (cheaterenator – MT_SW_FIRMWARE, kamkom21 – local bot).
- You can also write to us over the mesh network itself in the Świętokrzyskie region.

</details>

<a id="en-licences"></a>

## 📚 Licences and credits

<details>
<summary><b>Details</b></summary>

- Connection to the device: the Meshtastic SDK library (org.meshtastic sdk), GPL-3.0 licence.
- **Mesh Link Planner – sources and licences:**
  - MeshMap Planner (ModerateWinGuy) – inspiration for the approach and defaults; GPL v3 licence; github.com/ModerateWinGuy/MeshMap-Planner
  - Meshtastic Site Planner – inspiration for the approach and defaults; GPL-3.0 licence; site.meshtastic.org
  - SPLAT! – John A. Magliacane, KD2BD; GNU GPL licence; inspiration for the Longley-Rice calculations
  - Propagation model: NTIA/ITS Irregular Terrain Model (Longley-Rice); public domain; modified Kotlin port (https://github.com/NTIA/itm)
  - Terrain data: © Mapterhorn and the sources it aggregates (mapterhorn.com/attribution); source licences as listed by the project
  - Weather data (optional): Open-Meteo.com; CC BY 4.0 licence
  - Map data and obstacles (buildings, forests; optional, via the Overpass API): © OpenStreetMap contributors; ODbL licence (openstreetmap.org/copyright)
  - Cable and connector data: manufacturers' data sheets (Times Microwave, Belden, Huber+Suhner, SSB-Electronic, CommScope/Andrew, Fairview Microwave and others); approximate values are marked in the planner — see [docs/planner-cable-sources.md](docs/planner-cable-sources.md)
- Released under GPL v3, with no warranty. Planner results are predictions, not guarantees of coverage.

</details>

<a id="en-credits"></a>

## 🙏 Credits

- Translation corrections and some new feature ideas courtesy of [cheaterenator](https://github.com/cheaterenator).

<a id="en-license"></a>

## 📜 Licence, name and third-party content

The code is open, under the GNU GPL v3 — you may use, modify and redistribute it under its terms. We kindly ask for good practice:

- please give a modified or third-party version a different name and state that it does not come from us;
- please do not present your product, website or group as an official project of ours or of the original authors if it is not;
- you may quote our texts, screenshots and documentation, naming the author and source;
- if you want to write about the project or the network, please contact us beforehand — we will help check the facts; please do not publish private data of the people behind the project.

We are not responsible for information, articles, videos, websites or statements made by third parties, including incorrect, outdated or unrelated facts about us. We distance ourselves from websites, structures, groups and persons who write or speak about us without any contact with us and without taking part in our community and network. Reliable information about the project is in our own channels and repositories (GitHub MT-SW, mt-sw.pl). Questions and bug reports: through our channels (local groups, Discord/WhatsApp/Signal, the mesh network).

GPL v3 compliance: the full license text is in the [LICENSE](LICENSE) file, and the app (the "About" and "Acknowledgements" screens) shows the copyright notice, the no-warranty statement, a link to the license, the list of third-party projects with their licenses (including the llama.cpp, whisper.cpp and ggml components) and a link to the source code. The source of every version is in this repository at the matching tag or commit. Donations (for example Ko-fi) are entirely voluntary, unlock nothing in the app and are not a condition of any feature; the app always stays free.

**Privacy:** [PRIVACY.md](PRIVACY.md) (PL and EN) describes what data the app handles; it collects no analytics or crash reports. Modified-version and authorship notice: [NOTICE](NOTICE).

**Trademark:** Meshtastic® is a registered trademark of Meshtastic LLC. MT_SW_APP is a modified fork of Meshtastic-Android; it is not affiliated with or endorsed by the Meshtastic project.

<a id="en-status"></a>

## ℹ️ Status and caveats

- Releases and test versions are on the [releases page](https://github.com/MT-SW/MT_SW_APP/releases); current changes are on the `main` branch.
- Full list of changes: [CHANGELOG.md](CHANGELOG.md) (section “MT_SW — fork changes”).
- The fork uses the same GPL-3.0 license as the upstream project.

---
*Based on [meshtastic/Meshtastic-Android](https://github.com/meshtastic/Meshtastic-Android). Unofficial, not affiliated with Meshtastic LLC.*
