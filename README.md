# MT_SW_APP — aplikacja sieci MT_SW

Aplikacja do sieci radiowej mesh LoRa, rozwijana dla sieci **Świętokrzyskie** ([mt-sw.pl](https://mt-sw.pl)), ale przydatna w każdej sieci tego typu. Łączy się z radiem przez Bluetooth, Wi-Fi lub USB i pozwala pisać wiadomości, widzieć węzły na mapie, sprawdzać stan sieci i ustawiać urządzenie. Jest to zmieniona, nieoficjalna wersja (fork) aplikacji [Meshtastic-Android](https://github.com/meshtastic/Meshtastic-Android): ma to, co oryginał, oraz opisane niżej dodatki.

**Działa na:** Androidzie, komputerze (Windows, macOS z procesorem Apple, Linux), iPhonie i iPadzie oraz w przeglądarce. Wersja na telewizor nie jest jeszcze wydawana. Pliki do pobrania są na [stronie wydań](https://github.com/MT-SW/MT_SW_APP/releases), a lista zmian w [CHANGELOG.md](CHANGELOG.md).

**Spis treści:** [Platformy](#platformy) · [Urządzenia](#łączenie-z-radiem-i-kilka-urządzeń) · [Wiadomości](#wiadomości) · [SOS](#sos-i-bezpieczeństwo-w-terenie) · [Węzły](#węzły) · [Zdalne zarządzanie](#zdalne-zarządzanie) · [Stan sieci](#zdrowie-sieci-i-diagnostyka) · [Sniffer](#sniffer) · [Mapa](#mapa-i-teren) · [Planer](#mesh-link-planer) · [Sygnał](#jakość-sygnału-i-korekta-lna) · [Oprogramowanie radia](#aktualizacja-oprogramowania-radia) · [Wygląd](#wygląd-i-wygoda) · [Dodatki](#widżety-asystent-i-gierki) · [Dane i prywatność](#dane-kopie-i-prywatność) · [Pomoc](#pomoc-zgłoszenia-i-wsparcie) · [Licencje](#licencja-nazwa-i-cudze-treści)

Większość naszych dodatków znajdziesz w **Ustawienia → Funkcje MT_SW**, a dokładniejsze opisy w aplikacji: Pomoc i dokumentacja → „Funkcje MT_SW”.

## Platformy

Wszystkie wersje powstają z jednego kodu (Kotlin i Compose Multiplatform), więc wyglądają i działają tak samo. Różnice wynikają z możliwości urządzenia.

### iPhone i iPad

Oryginalna aplikacja Meshtastic-Android nie ma wersji na iOS; nasza ma własną. Działa w pionie i w poziomie, łączy się z radiem przez Bluetooth i Wi-Fi (z wyszukiwaniem w sieci), korzysta z powiadomień, GPS, kompasu, barometru, mikrofonu i aparatu, otwiera linki `meshtastic://` (kanały, kontakty) i aktualizuje oprogramowanie radia.

- **Działaj w tle** (Funkcje MT_SW → Praca w tle, domyślnie wyłączone): utrzymuje połączenie przez Wi-Fi, także gdy aplikacji nie ma na ekranie. Wymaga zgody na lokalizację „Zawsze”; pozycja nie jest nigdzie wysyłana. Bluetooth wraca sam także po zamknięciu aplikacji.
- **Odświeżanie w tle** (domyślnie włączone, bez lokalizacji): system co jakiś czas na chwilę budzi aplikację.
- **Instalacja bez płatnego konta Apple:** plik `.ipa` podpisuje program AltStore lub Sideloadly własnym Apple ID. Przy darmowym Apple ID trzeba instalować ponownie co 7 dni. Budowanie ze źródeł opisuje [iosApp/README.md](iosApp/README.md).
- **Czego nie ma:** hasła są w prywatnym folderze aplikacji (nie w Keychain).
- Na iPhonie i iPadzie domyślny jest motyw „Nasycony”, a zamiast stałego powiadomienia ze statystykami jest widżet.

### Komputer

- Instalatory: Windows (.msi, .exe), macOS (.dmg), Linux (.deb, .rpm, AppImage). Nową wersję instaluje się na starą, bez odinstalowywania.
- Uruchamianie z komputerem, także schowane w zasobniku.
- Enter robi nową linię, Ctrl+Enter wysyła.
- Paski przewijania jak w Windows, trzecia kolumna widoku węzła idzie za wybranym węzłem.
- Zapis i wczytywanie konfiguracji urządzenia do pliku.

### Przeglądarka

- Te same funkcje bez instalowania. USB i Bluetooth działają w Chrome, Edge i Operze, przez https lub na localhost.
- Ze względów bezpieczeństwa nie ma kopii kluczy urządzenia ani zapamiętywania haseł blokady.
- Obejrzane kawałki mapy i terenu działają bez internetu.
- Dziennik: panel debugowania albo adres strony z dopiskiem `?log` (działa też, gdy aplikacja się nie uruchamia).
- Własny serwer: [server/web/README.md](server/web/README.md) (planer i panorama pobierają teren przez ten serwer).
- Także w przeglądarce: syrena SOS, zdjęcia z kamerki, drukowanie etykiet, aktualizacja radia; warstwy mapy zostają po odświeżeniu.

### Telewizor (Android TV / Google TV)

> Wersja na telewizor nie jest jeszcze przetestowana i na razie jej nie wydajemy.

Instaluje się zwykłe APK z mapami bez usług Google (fdroid). Obsługa pilotem, także gry, alarm SOS, mapa, ekran radia i widok horyzontu. Telewizor nie pokazuje powiadomień i zwykle nie ma aparatu ani NFC. Opis jest w Ustawieniach → „Na telewizorze”.

## Łączenie z radiem i kilka urządzeń

- **Centrum połączeń:** do trzech zapisanych urządzeń, z każdym stałe połączenie, także w tle. Przełącznik w górnym pasku zmienia tylko widok, niczego nie rozłącza. Każde urządzenie ma własną bazę, a te pokazywane w tle dalej zbierają wiadomości, węzły, pozycje i telemetrię.
- **Osobne okno dla urządzenia** (komputer i przeglądarka): cała aplikacja z drugim urządzeniem w osobnym oknie lub karcie, z własnymi ustawieniami i historią.
- **Multiplexer TCP/BT:** inne programy łączą się z aplikacją jak z urządzeniem (sieć lub Bluetooth). Domyślnie wyłączony; można ograniczyć do odczytu albo zablokować administrowanie i wiadomości.
- **Porównanie urządzeń** obok siebie oraz **Konsola** z prostymi poleceniami po polsku.
- Ikona połączenia zmienia kolor: złoty (połączone), biały (łączenie), czerwony (rozłączone), fioletowy (urządzenie śpi) i mruga przy nadawaniu i odbiorze.
- Rozpoznaje oprogramowanie radia MT_SW_FIRMWARE i pokazuje jego nazwę.
- **Model 3D urządzenia** z żywym ekranem radia.
- **Lokalny serwer TAK** dla programów ATAK i podobnych.
- Pewniejsze ponowne łączenie Bluetooth; lista ostatnich urządzeń sieciowych pamięta do 20 wpisów.
- **Wymuś zatrzymanie aplikacji:** rozłącza urządzenie i całkiem zamyka aplikację.

## Wiadomości

- **Długie wiadomości** są dzielone na części i składane u odbiorcy. Osoby z inną aplikacją widzą kolejne części ze znacznikiem.
- **Zdjęcia:** z galerii lub aparatu. Zdjęcie trafia na publiczny serwer, a przez radio idzie tylko link (aplikacja przed tym ostrzega). Zdjęcie z podglądu można zapisać. Podgląd obrazków z linków włącza się w ustawieniach prywatności.
- **Wyślij później:** o wybranej godzinie, a w rozmowie z osobą także wtedy, gdy będzie dostępna. **Automatyczne ponawianie** wysyła ponownie nieudane wiadomości.
- **Uzupełnij z sieci:** wiadomości, których radio nie odebrało, można dociągnąć ze stron zapisujących ruch albo z własnego bufora MQTT; są oznaczone „z internetu”.
- **Odebrane z 24 godzin:** wiadomości zapisane w chwili przyjścia, do podejrzenia także po awarii.
- **Archiwum wiadomości:** kopia w wybranym folderze (tekst, CSV, Markdown), opcjonalnie zaszyfrowana hasłem, z możliwością przywrócenia.
- **Wyciszanie:** rozmowy, kanału albo jednego urządzenia na kanale, na czas od godziny do „na zawsze”.
- **Kto przekazał wiadomość:** pełna lista węzłów pośredniczących w oknie „Status doręczenia”. Kolory statusów pokazują, czy wiadomość dotarła.
- Gotowe szybkie odpowiedzi sieciowe, opis kanału (własna notatka), czerwona otwarta kłódka przy odpowiedzi zaszyfrowanej tylko kluczem kanału.

## SOS i bezpieczeństwo w terenie

- **Wysyłanie SOS:** przycisk na górnym pasku (trzeba przytrzymać) i duży przycisk w ekranie SOS. Alarm z Twoją pozycją idzie na wybrane kanały i do wybranych węzłów.
- **Odebranie SOS:** ekran z wielkim napisem i syrena aż do potwierdzenia (na telefonie także przy zablokowanym ekranie, z wibracją i latarką), gotowe odpowiedzi i „Pokaż na mapie”. Alarm uruchamia tylko SOS wysłany z tej aplikacji, nie zwykły tekst.
- **Ustawienia alarmu:** wybrane węzły, ciche godziny z wyjątkami, różne sygnały, historia z zapisem do CSV, powtarzanie, lista potwierdzeń.
- **Widżet SOS:** alarm kilkoma szybkimi dotknięciami (na iPhonie także na ekranie blokady).
- **Strażnik powrotu:** ustawiasz godzinę; bez potwierdzenia aplikacja sama wysyła SOS.

## Węzły

- Wyszukiwarka filtrująca listę na bieżąco, nazwa węzła pośredniczącego („przez…”) i liczba skoków na liście.
- **Status aktywności:** czy ktoś jest połączony z danym węzłem.
- **Strażnik węzła** (powiadomienie, gdy węzeł zamilknie), historia dostępności, **raport tygodniowy sieci** (domyślnie wyłączony).
- **Czyszczenie bazy węzłów:** ręczne (także z radia) i automatyczne po wybranym czasie ciszy; ulubione i ignorowane zostają.
- Ręczne dodawanie kontaktu po ID węzła (`!a1b2c3d4`).
- **Przyciski `/ping`, `/hello`, `/test`** na ekranie węzła.
- Okna pomocy z opisem ról urządzeń, ikon bezpieczeństwa i połączenia; role mają polskie nazwy, nieaktualne są ukryte.
- **Kolor węzła przy generowaniu klucza:** aplikacja szuka klucza, który da wybrany kolor (firmware 2.8 lub nowszy).
- **Etykiety z kodem QR** na drukarkach Niimbot D110 i B1; zapis kodu QR do pliku.

## Zdalne zarządzanie

- **Zdalne GPIO:** odczyt i ustawianie pinów innego węzła (moduł Remote Hardware i wymienione klucze); instrukcja jest pod „i” na karcie GPIO.
- **Zdalne ulubione, ignorowane i kontakty** przez sieć LoRa, z potwierdzeniem doręczenia. Można wybrać wiele węzłów naraz albo wpisać ID węzła, którego nie masz na liście. Z MT_SW_FIRMWARE v3 i kluczem administratora widać zawartość zdalnych list.
- **Czym różni się to od oryginału:** oryginał ma własny ekran „Kontakty i ulubione”. U nas został nasz panel (wybór wielu węzłów, ręczne ID, odczyt list), a z oryginału przejęliśmy pytanie przed „Ignoruj” (i przed ulubionym), kolejność dla roli Client Base i poprawkę eksportu kontaktu.
- **Traffic Management:** przywrócony ekran konfiguracji.
- Przesunięcie częstotliwości w kHz, coding rate 4/5 w presetach Narrow, interwał „Informacji o sąsiadach” wybierany z listy.
- Ostrzeżenie o trybie przezroczystym (urządzenie tylko przekazuje sygnały innemu programowi).

## Zdrowie sieci i diagnostyka

**Zdrowie sieci** to osobna zakładka, której nie ma w oryginale:

- ocena węzłów z filtrem „Tylko problemy”, sortowaniem, przypinaniem i wyszukiwarką,
- kategorie: zasilanie, sygnał, obciążenie pasma, środowisko, zasoby węzła (CPU, pamięć), ruch i sąsiedzi,
- wykresy od 1 godziny do całej historii oraz rankingi „Podsumowanie”,
- raporty do PDF, HTML, Markdown, tekstu i CSV,
- odwrócenie znaku prądu i wskazania zasilania dla czujników podłączonych odwrotnie.

**Diagnostyka na żądanie** (w szczegółach węzła) odpytuje wybrany węzeł o bieżące dane: statystyki, ping, węzły w zasięgu, błędy routingu, użycie portów i eteru, ostatnie pakiety, historię odbioru, wersję MT_SW_FIRMWARE i (od v3) sieć LAN. Wymaga MT_SW_FIRMWARE z modułem OnDemand; inne oprogramowanie nie odpowie. Funkcja pochodzi z forka firmware `musznik/firmware`.

Poza tym: statystyki wspólne dla baz różnych radii, dołączanie statystyk z pliku kopii, **częstość danych** (co 1–60 minut) i informacja o sygnale Wi-Fi urządzenia.

## Sniffer

Pokazuje ruch w sieci, którego zwykle nie widać. Dwa źródła (naraz jedno): **Radio** (to, co słyszy podłączone urządzenie) i **MQTT** (ruch na brokerze).

- Nadawca, odbiorca, kanał, skoki, sygnał i treść pakietu po dotknięciu; odszyfrowywanie znanymi kluczami kanałów.
- Grupowanie kopii tego samego pakietu, licznik bufora, automatyczne przewijanie.
- Kopiowanie, zapis do pliku (tekst, JSON, CSV) i wczytywanie zapisu.
- Radio wymaga MT_SW_FIRMWARE (i może spowalniać zwykłe wiadomości); MQTT wymaga tylko skonfigurowanego brokera. Funkcja radiowa pochodzi z `musznik/firmware`.
- **Panel debugowania** ma też kartę z logami samego radia.

## Mapa i teren

- Mapa MapLibre, domyślnie OpenStreetMap; w ciemnym motywie ciemna. Otwiera się na wszystkich węzłach.
- **Mapy offline:** pobieranie obszaru (promień do 1000 km, wybór szczegółowości).
- Węzły w tym samym miejscu są rozsunięte, filtry po liczbie skoków i odległości, „Pokaż na mapie” w szczegółach węzła.
- **Połączenia i sąsiedzi** rysowane liniami w kolorze jakości sygnału.
- **Trasa (traceroute)** na mapie z siłą sygnału każdego skoku; gdy brakuje ostatniego przekaźnika, aplikacja podpowiada prawdopodobny.
- **Warstwy:** cieniowanie terenu, radar pogodowy, przybliżone zasięgi węzłów, prognoza propagacji z pogody, import KML, KMZ i GeoJSON.
- **Wędrówki:** nagrywanie trasy ze zdjęciami, statystyki, zapis zasięgu po drodze, odtwarzanie i udostępnianie linkiem.
- **Pomiar zasięgu:** trasa kolorowana sygnałem, porównanie dwóch tras, KML, wirtualny spacer w 3D; osobno nagrywanie trasy z eksportem GPX.
- **Panorama terenu**, widok 3D mapy i widok sieci przez aparat (AR).

## Mesh Link Planer

Planer zasięgu radiowego wbudowany w aplikację (model ITM / Longley-Rice).

- Łącze między punktami A i B: z listy węzłów, z mapy, ze współrzędnych lub ze stacji; przekrój terenu, strefa Fresnela i ocena widoczności.
- Parametry anten, mocy i kabli dla każdej strony, bilans łącza, kąty anten, porównanie z pomiarem.
- **Zasięg** wokół punktu i **najlepsze miejsce na węzeł**.
- Opcjonalnie budynki i lasy z OpenStreetMap oraz wpływ pogody.
- Eksport do PDF, CSV, KML, GeoJSON i PNG. Teren zapisany wcześniej działa bez internetu.
- **Kalkulator anten:** wymiary wielu typów anten z rysunkiem i stratami toru.

Wyniki to przewidywania, nie gwarancja zasięgu.

## Jakość sygnału i korekta LNA

- Ocena sygnału (SNR względem presetu, RSSI może ją obniżyć) w czterech kolorach: złoty (dobry), czerwony (wystarczający), fioletowy (słaby), biały (brak).
- **Korekta LNA:** jeśli masz wzmacniacz odbiorczy, wpisujesz jego wzmocnienie, a aplikacja poprawia pokazywany szum i RSSI. Osobno dla własnego urządzenia i dla innych węzłów; surowe dane zostają bez zmian.

## Aktualizacja oprogramowania radia

- Wybór **„Oryginalne” albo „Nasze MT_SW”**, z listą modeli i wersji. Nasze pobiera się z kontrolą sumy i można je zapisać, by wgrać bez internetu.
- Zakładki „Podłączone urządzenie” i „Inne urządzenie”; przez USB lub Bluetooth. Można wgrać własny plik, także na urządzenie spoza listy (z ostrzeżeniem).
- Gdy żadne urządzenie się nie łączy (nieudane wgranie, pusty układ), można wgrać plik przez kabel.
- **nRF52 przez Bluetooth:** ustawienia na słabe łącze, pomiar sygnału, ponawianie.
- **Kopia ustawień urządzenia** przed aktualizacją, z przywracaniem.
- **ESP32 przez USB** (Android i komputer): pełna instalacja, dodatkowe pliki, czyszczenie pamięci, kopia całej pamięci, informacje o układzie, monitor portu. Te narzędzia ESP32 nie są jeszcze sprawdzone na urządzeniu.

## Wygląd i wygoda

- Nazwa MT_SW_APP, własna ikona i paleta złoto/granat; instaluje się obok oryginalnej aplikacji.
- Jeden ekran **Wygląd**: motywy (także „Nasycony”), jaskrawość, czcionki, rozmiar interfejsu, ikona, pływający dolny pasek.
- **Przyciski po lewej** dla leworęcznych.
- Płynne animacje (styl i szybkość do wyboru, można wyłączyć) i spokojne przewijanie list.
- Komunikaty o nowych wersjach aplikacji i okno „Nowości w aplikacji”.
- Polski interfejs i pomoc (z powiększaniem tekstu); wiele innych języków, w dużej części tłumaczonych maszynowo.

## Widżety, asystent i gierki

- **Widżety** (Android, iPhone/iPad): statystyki MT_SW, SOS, statystyki lokalne, śledzenie węzła, telemetria, wiadomości, trasa, mapa węzłów; przyciski w szybkich ustawieniach i Centrum sterowania, Live Activity na iPhonie.
- **Asystent, tłumacz i dyktowanie** działają na urządzeniu; modele pobiera się w aplikacji. W przeglądarce wybór modeli jest mniejszy.
- **Gierki:** Łowca pakietów, Meshowy wąż i Łącznik.

## Dane, kopie i prywatność

- **Kopia danych aplikacji:** jeden plik z danymi radia, ustawieniami i tym, co trzymasz w aplikacji; osobno kopia samych ustawień lub wyglądu. Pliki działają na różnych platformach.
- **Kopia kluczy** urządzenia w szyfrowanym magazynie (poza przeglądarką).
- Przy pierwszym uruchomieniu okno z warunkami korzystania; w „O aplikacji” można wyczyścić wszystkie dane.
- Logi do zgłaszania błędów zostają u Ciebie, dopóki sam ich nie wyślesz. Aplikacja nie zbiera statystyk ani raportów o awariach ([PRIVACY.md](PRIVACY.md)).

## Pomoc, zgłoszenia i wsparcie

- **Zgłoś błąd lub pomysł** w ustawieniach: odnośniki do Discorda, WhatsApp i Signal.
- Ekran powitalny z opisem naszych funkcji i pełna dokumentacja po polsku w aplikacji.
- Okna z informacjami o sieci pokazują się od czasu do czasu, a przy zdalnej konfiguracji pojawia się osobne.
- **Wesprzyj projekt** (Ko-fi): dobrowolne wpłaty trafiają na konto dewelopera aplikacji (spontanicznemajsterkowanie), który dzieli je na potrzeby ekipy (cheaterenator – MT_SW_FIRMWARE, kamkom21 – lokalny bot).

## Licencje i podziękowania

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

## Podziękowania

- Za korektę tłumaczeń oraz część pomysłów na nowe funkcje odpowiada [cheaterenator](https://github.com/cheaterenator).

## Licencja, nazwa i cudze treści

Kod jest otwarty, na licencji GNU GPL v3 — możesz go używać, zmieniać i udostępniać dalej na jej zasadach. Prosimy o dobre praktyki:

- zmienioną lub cudzą wersję programu nazwij inaczej i zaznacz, że nie pochodzi od nas;
- nie przedstawiaj swojego produktu, strony ani grupy jako oficjalnego projektu naszego ani twórców oryginału, jeśli nim nie jest;
- nasze teksty, zrzuty ekranu i dokumentację możesz cytować z podaniem autora i źródła;
- jeśli chcesz napisać o projekcie lub sieci, odezwij się do nas wcześniej — pomożemy sprawdzić fakty; prosimy nie publikować prywatnych danych osób tworzących projekt.

Nie odpowiadamy za informacje, artykuły, filmy, strony ani wypowiedzi osób i podmiotów trzecich, w tym za błędne, nieaktualne lub niezwiązane z nami fakty. Odcinamy się od stron, struktur, grup i osób, które piszą lub mówią o nas bez kontaktu z nami i bez udziału w naszej społeczności i sieci. Rzetelne informacje o projekcie są w naszych własnych kanałach i repozytoriach (GitHub MT-SW, mt-sw.pl). Pytania i zgłaszanie błędów: przez nasze kanały (lokalne grupy, Discord/WhatsApp/Signal, sieć mesh).

Zgodność z GPL v3: pełny tekst licencji jest w pliku [LICENSE](LICENSE), a w aplikacji (ekran „O aplikacji” i „Podziękowania”) są informacje o prawach autorskich, brak gwarancji, odnośnik do licencji, lista cudzych projektów z ich licencjami (także silniki llama.cpp i whisper.cpp, ggml oraz model-viewer) i odnośnik do kodu źródłowego. Kod źródłowy każdej wersji jest w tym repozytorium pod odpowiednim znacznikiem lub commitem. Wpłaty (np. Ko-fi) są całkowicie dobrowolne, niczego w aplikacji nie odblokowują i nie warunkują żadnej funkcji; aplikacja zawsze zostaje darmowa.

**Prywatność:** [PRIVACY.md](PRIVACY.md) (PL i EN) opisuje, jakie dane przetwarza aplikacja; nie zbiera statystyk ani raportów o awariach. Informacja o zmodyfikowanej wersji i autorstwie: [NOTICE](NOTICE).

## Status i zastrzeżenia

- Wydania i wersje testowe są na [stronie wydań](https://github.com/MT-SW/MT_SW_APP/releases); bieżące zmiany na gałęzi `main`.
- Pełna lista zmian: [CHANGELOG.md](CHANGELOG.md) (sekcja „MT_SW — zmiany forka”).
- Fork korzysta z tej samej licencji GPL-3.0 co projekt macierzysty.

---
*Bazuje na [meshtastic/Meshtastic-Android](https://github.com/meshtastic/Meshtastic-Android). Nieoficjalny, niezwiązany z Meshtastic LLC.*



____________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________



# MT_SW_APP — the MT_SW network app

An app for LoRa mesh radio networks, developed for the **Świętokrzyskie** network ([mt-sw.pl](https://mt-sw.pl)) but useful in any network of this kind. It connects to a radio over Bluetooth, Wi-Fi or USB and lets you send messages, see nodes on a map, check the health of the network and configure the device. It is a modified, unofficial version (fork) of [Meshtastic-Android](https://github.com/meshtastic/Meshtastic-Android): it has what the original has, plus the additions described below.

**Runs on:** Android, desktop (Windows, macOS on Apple processors, Linux), iPhone and iPad, and the web browser. The TV version is not released yet. Downloads are on the [releases page](https://github.com/MT-SW/MT_SW_APP/releases), the list of changes is in [CHANGELOG.md](CHANGELOG.md).

**Contents:** [Platforms](#platforms) · [Devices](#connecting-and-several-devices) · [Messages](#messages) · [SOS](#sos-and-safety-in-the-field) · [Nodes](#nodes) · [Remote management](#remote-management) · [Network health](#network-health-and-diagnostics) · [Sniffer](#sniffer-1) · [Map](#map-and-terrain) · [Planner](#mesh-link-planner) · [Signal](#signal-quality-and-lna-correction) · [Radio firmware](#radio-firmware-update) · [Look](#look-and-comfort) · [Extras](#widgets-assistant-and-games) · [Data and privacy](#data-backups-and-privacy) · [Help](#help-reports-and-support) · [Licence](#licence-name-and-third-party-content)

Most of our additions are in **Settings → MT_SW features**; fuller descriptions are in the app: Help and documentation → "MT_SW features".

## Platforms

All versions are built from one code base (Kotlin and Compose Multiplatform), so they look and behave the same. Differences come from what the device can do.

### iPhone and iPad

The original Meshtastic-Android app has no iOS version; ours does. It works in portrait and landscape, connects to the radio over Bluetooth and Wi-Fi (with network search), uses notifications, GPS, compass, barometer, microphone and camera, opens `meshtastic://` links (channels, contacts) and updates the radio firmware.

- **Keep running in the background** (MT_SW features → Work in the background, off by default): keeps the Wi-Fi link while the app is not on screen. Needs the "Always" location permission; the position is not sent anywhere. Bluetooth comes back on its own even after the app was closed.
- **Background refresh** (on by default, no location): the system wakes the app now and then for a short while.
- **Installing without a paid Apple account:** AltStore or Sideloadly signs the `.ipa` file with your own Apple ID. With a free Apple ID it has to be installed again every 7 days. Building from source is described in [iosApp/README.md](iosApp/README.md).
- **Missing:** secrets are kept in the app's private folder (not in Keychain).
- On iPhone and iPad the "Saturated" theme is the default, and a widget replaces the permanent statistics notification.

### Desktop

- Installers: Windows (.msi, .exe), macOS (.dmg), Linux (.deb, .rpm, AppImage). A new version installs over the old one.
- Start with the computer, also hidden in the tray.
- Enter makes a new line, Ctrl+Enter sends.
- Windows-like scrollbars; the third column of the node view follows the selected node.
- Saving and loading the device configuration to a file.

### Browser

- The same features with nothing to install. USB and Bluetooth work in Chrome, Edge and Opera, over https or on localhost.
- For security reasons there is no backup of device keys and no remembering of lockdown passphrases.
- Map and terrain already looked at work without internet.
- Log: the debug panel, or the page address with `?log` (works even when the app does not start).
- Your own server: [server/web/README.md](server/web/README.md) (the planner and the panorama fetch terrain through it).
- Also in the browser: the SOS siren, webcam photos, label printing, radio update; map layers stay after a reload.

### TV (Android TV / Google TV)

> The TV version is not tested yet and we are not releasing it for now.

It is the ordinary APK with maps without Google services (fdroid). Remote control, also for the games, SOS alarm, map, radio screen and horizon view. A TV shows no notifications and usually has no camera or NFC. See Settings → "On a TV".

## Connecting and several devices

- **Connection center:** up to three saved devices, each with a permanent connection, in the background too. The chooser in the top bar only switches the view and disconnects nothing. Every device has its own database, and those in the background keep collecting messages, nodes, positions and telemetry.
- **A separate window for a device** (desktop and browser): the whole app with a second device in its own window or tab, with its own settings and history.
- **Multiplexer TCP/BT:** other programs connect to the app as if it were the device (network or Bluetooth). Off by default; can be limited to reading, or administration and messages can be blocked.
- **Device comparison** side by side and a **Console** with simple commands.
- The connection icon changes colour: gold (connected), white (connecting), red (disconnected), purple (device asleep), and blinks when sending and receiving.
- Recognizes the MT_SW_FIRMWARE radio firmware and shows its name.
- **3D model of the device** with the live radio screen.
- **Local TAK server** for ATAK and similar programs.
- More reliable Bluetooth reconnection; the list of recent network devices remembers up to 20 entries.
- **Force stop the app:** disconnects the device and closes the app completely.

## Messages

- **Long messages** are split into parts and put together by the receiver. People with other apps see the parts with a tag.
- **Photos:** from the gallery or the camera. The photo goes to a public server and only the link goes over radio (the app warns first). A photo from the viewer can be saved. Previews of images from links are switched on in privacy settings.
- **Send later:** at a chosen time, and in a direct chat also when the person is reachable. **Automatic retry** sends failed messages again.
- **Fill in from the internet:** messages the radio missed can be fetched from sites that record traffic or from your own MQTT buffer; they are marked "from the internet".
- **Received in 24 hours:** messages saved the moment they arrive, readable even after a crash.
- **Message archive:** a copy in a chosen folder (text, CSV, Markdown), optionally encrypted with a password, with restoring.
- **Muting:** a conversation, a channel or one device on a channel, from one hour to "always".
- **Who relayed a message:** the full list of relay nodes in "Delivery status". Status colours show whether it arrived.
- Ready network quick replies, a channel description (your own note), a red open lock on a reply encrypted only with a channel key.

## SOS and safety in the field

- **Sending SOS:** a button in the top bar (hold it) and a big button on the SOS screen. The alarm with your position goes to chosen channels and nodes.
- **Receiving SOS:** a screen with a big sign and a siren until you confirm (on a phone also when locked, with vibration and torch), ready answers and "Show on the map". Only an SOS sent from this app starts the alarm, not ordinary text.
- **Alarm settings:** chosen nodes, quiet hours with exceptions, different sounds, history with CSV export, repeating, list of confirmations.
- **SOS widget:** the alarm by several quick taps (on iPhone also on the lock screen).
- **Return guard:** set a time; without a confirmation the app sends an SOS by itself.

## Nodes

- A search that filters the list as you type, the relay node's name ("via…") and the hop count on the list.
- **Activity status:** whether someone is connected to a node.
- **Node watch** (a notification when a node goes silent), availability history, **weekly network report** (off by default).
- **Node database cleanup:** manual (also on the radio) and automatic after a chosen time of silence; favourites and ignored stay.
- Adding a contact by node ID (`!a1b2c3d4`).
- **`/ping`, `/hello`, `/test` buttons** on the node screen.
- Help sheets explaining device roles, security and connection icons; roles have localized names and outdated ones are hidden.
- **Node colour when generating a key:** the app searches for a key that gives the chosen colour (firmware 2.8 or newer).
- **QR code labels** on Niimbot D110 and B1 printers; saving a QR code to a file.

## Remote management

- **Remote GPIO:** read and set pins of another node (Remote Hardware module and exchanged keys); instructions are under "i" on the GPIO card.
- **Remote favourites, ignored and contacts** over the LoRa mesh, with delivery confirmation. Pick many nodes at once or type the ID of a node that is not on your list. With MT_SW_FIRMWARE v3 and an admin key you can see the remote lists.
- **How this differs from the original:** the original has its own "Contacts and favorites" screen. We kept our panel (many nodes at once, typed ID, reading the lists) and took over the confirmation before "Ignore" (and before favourite), the order for the Client Base role and a fix of the contact export.
- **Traffic Management:** the configuration screen is restored.
- Frequency offset in kHz, coding rate 4/5 for Narrow presets, the "Neighbor info" interval picked from a list.
- Transparent mode warning (the device only passes signals to another program).

## Network health and diagnostics

**Network health** is a separate tab that the original does not have:

- node ratings with a "Problems only" filter, sorting, pinning and search,
- categories: power, signal, air utilization, environment, node resources (CPU, memory), traffic and neighbours,
- charts from 1 hour to the whole history and "Summary" rankings,
- reports to PDF, HTML, Markdown, text and CSV,
- reversing the current sign and the powered indication for sensors wired backwards.

**On-demand diagnostics** (in node details) asks a chosen node for current data: statistics, ping, nodes in range, routing errors, port and air usage, recent packets, receive history, the MT_SW_FIRMWARE version and (from v3) the LAN. It needs MT_SW_FIRMWARE with the OnDemand module; other firmware does not answer. The feature comes from the `musznik/firmware` fork.

Also: statistics shared between the databases of different radios, attaching statistics from a backup file, the **data interval** (every 1–60 minutes) and the device's own Wi-Fi signal.

## Sniffer

Shows mesh traffic you normally do not see. Two sources (one at a time): **Radio** (what the connected device hears) and **MQTT** (traffic on the broker).

- Sender, receiver, channel, hops, signal and, on tap, the packet content; decryption with known channel keys.
- Grouping copies of the same packet, buffer counter, auto-scroll.
- Copying, saving to a file (text, JSON, CSV) and loading a saved log.
- Radio needs MT_SW_FIRMWARE (and can slow ordinary messages); MQTT needs only a configured broker. The radio feature comes from `musznik/firmware`.
- The **debug panel** also has a tab with the radio's own logs.

## Map and terrain

- A MapLibre map, OpenStreetMap by default, dark in a dark theme. It opens framed on all nodes.
- **Offline maps:** downloading an area (radius up to 1000 km, choice of detail).
- Nodes on the same spot are spread apart, filters by hops and distance, "Show on map" in node details.
- **Links and neighbours** drawn as lines coloured by signal quality.
- **Traceroute** on the map with the signal of every hop; when the last relay is missing the app suggests the likely one.
- **Layers:** terrain shading, weather radar, approximate node coverage, propagation forecast from the weather, KML, KMZ and GeoJSON import.
- **Hikes:** route recording with photos, statistics, coverage logging on the way, playback and sharing by link.
- **Signal measurement:** a route coloured by signal, comparison of two routes, KML, a virtual 3D walk; separately, route recording with GPX export.
- **Terrain panorama**, 3D map view and the camera (AR) mesh view.

## Mesh Link Planner

A radio coverage planner built into the app (ITM / Longley-Rice model).

- A link between points A and B: from the node list, the map, coordinates or the station; terrain cross-section, Fresnel zone and a visibility verdict.
- Antenna, power and cable settings for each side, link budget, antenna angles, comparison with a measurement.
- **Coverage** around a point and the **best place for a node**.
- Optionally buildings and forests from OpenStreetMap and the effect of weather.
- Export to PDF, CSV, KML, GeoJSON and PNG. Terrain saved earlier works without internet.
- **Antenna calculator:** dimensions of many antenna types with a drawing and feed-line losses.

Results are predictions, not guarantees of coverage.

## Signal quality and LNA correction

- A signal rating (SNR against the preset, RSSI can lower it) in four colours: gold (good), red (sufficient), purple (weak), white (none).
- **LNA correction:** if you have a receive amplifier, enter its gain and the app corrects the displayed noise and RSSI. Separately for your own device and other nodes; raw data is unchanged.

## Radio firmware update

- Choose **"Original" or "Our MT_SW"**, with lists of models and versions. Ours is downloaded with a checksum check and can be saved to be flashed without internet.
- "Connected device" and "Other device" tabs; over USB or Bluetooth. You can flash your own file, also to a device missing from the list (with a warning).
- When no device connects (a failed flash, a blank chip), a file can be written over the cable.
- **nRF52 over Bluetooth:** settings for a weak link, signal measurement, retries.
- **A copy of the device settings** before an update, with restore.
- **ESP32 over USB** (Android and desktop): full install, extra files, memory erase, full memory backup, chip information, serial monitor. These ESP32 tools are not yet tried on a device.

## Look and comfort

- The name MT_SW_APP, its own icon and a gold/navy palette; installs next to the original app.
- One **Look** screen: themes (also "Saturated"), colour intensity, fonts, interface size, icon, floating bottom bar.
- **Buttons on the left** for the left-handed.
- Smooth animations (style and speed selectable, can be off) and calm list scrolling.
- Notifications about new app versions and a "What's new" window.
- Polish interface and help (with larger text); many other languages, largely machine translated.

## Widgets, assistant and games

- **Widgets** (Android, iPhone/iPad): MT_SW statistics, SOS, local stats, node tracker, telemetry, messages, traceroute, node map; quick settings and Control Center buttons, a Live Activity on iPhone.
- **Assistant, translator and dictation** run on the device; models are downloaded in the app. The browser offers fewer models.
- **Games:** Packet Catcher, Mesh Snake and Linker.

## Data, backups and privacy

- **App data backup:** one file with the radio's data, the settings and what you keep in the app; separate backups of settings or look only. Files work across platforms.
- **Backup of device keys** in an encrypted store (not in the browser).
- On first start a window with the terms of use; "About" can erase all data.
- Logs for bug reports stay with you until you send them. The app collects no analytics or crash reports ([PRIVACY.md](PRIVACY.md)).

## Help, reports and support

- **Report a bug or idea** in settings: links to Discord, WhatsApp and Signal.
- A welcome screen describing our features and documentation inside the app.
- Information windows about the network appear now and then, with a separate one during remote configuration.
- **Support the project** (Ko-fi): voluntary donations go to the account of the app developer (spontanicznemajsterkowanie), who shares them among the team's needs (cheaterenator – MT_SW_FIRMWARE, kamkom21 – local bot).

## Licences and credits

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

## Credits

- Translation corrections and some new feature ideas courtesy of [cheaterenator](https://github.com/cheaterenator).

## Licence, name and third-party content

The code is open, under the GNU GPL v3 — you may use, modify and redistribute it under its terms. We kindly ask for good practice:

- please give a modified or third-party version a different name and state that it does not come from us;
- please do not present your product, website or group as an official project of ours or of the original authors if it is not;
- you may quote our texts, screenshots and documentation, naming the author and source;
- if you want to write about the project or the network, please contact us beforehand — we will help check the facts; please do not publish private data of the people behind the project.

We are not responsible for information, articles, videos, websites or statements made by third parties, including incorrect, outdated or unrelated facts about us. We distance ourselves from websites, structures, groups and persons who write or speak about us without any contact with us and without taking part in our community and network. Reliable information about the project is in our own channels and repositories (GitHub MT-SW, mt-sw.pl). Questions and bug reports: through our channels (local groups, Discord/WhatsApp/Signal, the mesh network).

GPL v3 compliance: the full license text is in the [LICENSE](LICENSE) file, and the app (the "About" and "Acknowledgements" screens) shows the copyright notice, the no-warranty statement, a link to the license, the list of third-party projects with their licenses (including the llama.cpp, whisper.cpp, ggml and model-viewer components) and a link to the source code. The source of every version is in this repository at the matching tag or commit. Donations (for example Ko-fi) are entirely voluntary, unlock nothing in the app and are not a condition of any feature; the app always stays free.

**Privacy:** [PRIVACY.md](PRIVACY.md) (PL and EN) describes what data the app handles; it collects no analytics or crash reports. Modified-version and authorship notice: [NOTICE](NOTICE).

## Status and caveats

- Releases and test versions are on the [releases page](https://github.com/MT-SW/MT_SW_APP/releases); current changes are on the `main` branch.
- Full list of changes: [CHANGELOG.md](CHANGELOG.md) (section “MT_SW — fork changes”).
- The fork uses the same GPL-3.0 license as the upstream project.

---
*Based on [meshtastic/Meshtastic-Android](https://github.com/meshtastic/Meshtastic-Android). Unofficial, not affiliated with Meshtastic LLC.*
