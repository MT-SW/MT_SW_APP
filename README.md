# MT_SW_APP — osobisty fork Meshtastic-Android

Fork oficjalnej aplikacji [Meshtastic-Android](https://github.com/meshtastic/Meshtastic-Android) rozwijany na potrzeby sieci mesh radiowej **Świętokrzyskie** (mt-sw.pl). Bazuje na architekturze KMP/Compose Multiplatform oryginału (warianty `fdroid`/`google`, moduł desktopowy) i dokłada zestaw lokalnych funkcji, poprawek i personalizacji, których nie ma w wersji upstream.

Stan roboczy — repo służy głównie do własnego użytku i testów z niewielką grupą osób, niekoniecznie buduje się na bieżąco.

**Działa na:** Androidzie, telewizorze z Androidem (jeszcze nie wydajemy), komputerze (Windows, macOS, Linux), iPhonie i iPadzie oraz w przeglądarce. Gotowe pliki są na [stronie wydań](https://github.com/MT-SW/MT_SW_APP/releases).

**Spis treści:** [iPhone i iPad](#iphone-i-ipad) · [Więcej funkcji](#więcej-funkcji) · [Węzły i sieć](#zarządzanie-węzłami-i-siecią-mesh) · [Mapa](#mapa) · [Komputer](#ustawienia-desktopowe) · [Zdrowie sieci](#ekran-zdrowie-sieci) · [Diagnostyka](#diagnostyka-na-żądanie-ondemand) · [Sniffer](#sniffer) · [Komunikator](#komunikator) · [Mesh Link Planer](#mesh-link-planer) · [Przeglądarka](#wersja-w-przeglądarce) · [Telewizor](#telewizor-android-tv--google-tv) · [Licencje](#licencja-nazwa-i-cudze-treści)

## iPhone i iPad

Oryginalna aplikacja Meshtastic-Android nie ma wersji na iOS. Ten fork ma własną aplikację na **iPhone'a i iPada**, zbudowaną w tym samym repozytorium z tego samego kodu co wersja na Androida i na komputer (Kotlin + Compose Multiplatform). Dzięki temu wygląd i działanie są takie same na każdym urządzeniu, a nowa funkcja dodana raz pojawia się wszędzie. Projekt Xcode jest w folderze `iosApp`, a wspólna część w module `iosShared`.

- **Co działa:** ekran powitalny, zakładki (węzły, wiadomości, mapa, połączenia, ustawienia), zapis ustawień i bazy, połączenie z radiem przez Bluetooth i Wi-Fi (z automatycznym wyszukiwaniem w sieci), powiadomienia, GPS, kompas, barometr, linki `meshtastic://` (kanały, kontakty), otwieranie linków i map oraz udostępnianie tekstu, wybór i zapis zdjęć i plików, mikrofon, skala interfejsu, ikona i nazwa aplikacji MT_SW_APP.
- **Nasze funkcje na iOS:** Funkcje MT_SW w ustawieniach, „Zdrowie sieci”, Sniffer i diagnostyka na żądanie, Mesh Link Planer, widok panoramy terenu i widok sieci z aparatem (AR), widok 3D urządzeń z żywym ekranem radia, ikony urządzeń z poprawnymi kolorami, lokalny serwer TAK (mTLS na 127.0.0.1:8089, jak na Androidzie i komputerze), asystent AI, tłumacz wiadomości i dyktowanie działające na urządzeniu (modele pobierane w aplikacji), aktualizacja firmware radia z iPhone'a (pobranie, rozpakowanie, wgranie) oraz przycisk „Wymuś zatrzymanie aplikacji” taki sam jak na Androidzie i komputerze.
- **Praca w tle:** system iOS usypia aplikację, której nie ma na ekranie, i zrywa połączenie z radiem przez Wi-Fi/TCP (także przez Tailscale). Ustawienie **Funkcje MT_SW → Praca w tle → Działaj w tle** (domyślnie wyłączone) utrzymuje aplikację w tle dzięki lokalizacji w tle, tak jak robi to oryginalna aplikacja na urządzenia Apple. Wymaga zgody na lokalizację „Zawsze”; pozycja nigdzie nie jest wysyłana. Bluetooth wraca po zamknięciu aplikacji samo (odtwarzanie stanu).
- **Odświeżanie w tle:** Funkcje MT_SW → Praca w tle: system co jakiś czas budzi aplikację na chwilę, bez zgody na lokalizację. Domyślnie włączone; porę wybiera system. To pomoc dla osób, które nie chcą włączać „Działaj w tle”; nie jest to stałe połączenie.
- **Kolory:** iOS i komputer nie mają kolorów z tapety, więc stała paleta wyglądała blado. Dlatego są motywy „Nasycony” i „Bardzo nasycony” (jasny/ciemny jak w systemie, jasny, ciemny): ta sama paleta z mocniejszymi kolorami we wszystkich barwach. „Nasycony” jest domyślny na iPhonie, iPadzie i komputerze; na Androidzie też do wyboru.
- **Ikona aplikacji:** w Funkcje MT_SW wybierasz styl ikony (Automatycznie, Standardowa, Ciemna, Przezroczysta, Jednokolorowa); na iPhonie „Automatycznie” podąża za stylem ikon z systemu.
- **Widżet statystyk (iPhone/iPad):** widżet 4x2 z tymi samymi statystykami co stałe powiadomienie na Androidzie; zastępuje powiadomienie adaptacyjne.
- **Nowości w aplikacji:** po aktualizacji okno z listą zmian od ostatniej stabilnej wersji, a dla nowej instalacji (po zgodzie i konfiguracji) cała lista od początku, w grupach: nowe funkcje, ulepszenia, naprawione błędy, zmiany względem oryginału.
- **Osobne okno dla urządzenia (komputer i przeglądarka):** pod kartą urządzenia innego niż wyświetlane w „Połącz” — cała aplikacja z tym urządzeniem w osobnym oknie lub karcie,
  z własnymi ustawieniami i historią (można skopiować z głównego). Jedno urządzenie naraz tylko w jednym oknie; otwartego osobno nie da się wybrać gdzie indziej. Modele AI, teren i budynki są wspólne.
- **Alarm po odebraniu SOS (wszystkie wersje):** SOS z innej kopii aplikacji (ma ukryty znacznik, więc zwykły tekst ze słowem SOS nic nie uruchamia) otwiera rozmowę, zakrywa cały ekran wielkim napisem SOS i dzwoni w kółko, dopóki go nie potwierdzisz (Android i iPhone/iPad także przy zablokowanym telefonie: syrena w pętli, wibracja, latarka; gotowe odpowiedzi do nadawcy i „Pokaż na mapie” w oknie alarmu). Przycisk SOS na górnym pasku trzeba przytrzymać co najmniej 2 s. Na komputerze jest też „Start w zasobniku” przy uruchamianiu z komputerem.
- **SOS: wybrane węzły, ciche godziny, historia (wszystkie wersje):** pełny alarm można ograniczyć do wybranych węzłów i ustawić ciche godziny; odebrane SOS zapisują się w historii (ostatnie 50, z przyciskami „Otwórz rozmowę” i „Pokaż na mapie”), a przycisk „Wyślij SOS ponownie” powtarza alarm, gdy nikt nie potwierdził; ciche godziny mają własną listę wyjątków, dla każdego węzła z listy wybierzesz sygnał (syrena, dzwonek, cichy), historię zapiszesz do pliku CSV, a powtarzanie można ustawić „Bez limitu” (do potwierdzenia); opcjonalnie alarm dopiero po drugim SOS, u nadawcy lista „Kto potwierdził SOS”, osobna treść dla kanału lub węzła, automatyczne czyszczenie historii, zatrzymanie powtarzania i powiadomienie, gdy ktoś odpowie, zapis listy potwierdzeń do pliku, przyciski odpowiedzi w powiadomieniu i kółka na mapie przy węzłach, które odpowiedziały (dotknięcie otwiera węzeł); węzeł, który odpowiedział, nie dostaje już powtórzeń.
- **Widżety z oryginału (Android, iPhone/iPad):** obok naszych są Statystyki lokalne, Śledzenie węzła i Telemetria (na iPhonie w prostszej postaci, wzorowane też na Meshtastic-Apple, GPL-3.0).
- **Łagodne pojawianie się mapy** (wszystkie wersje): zamiast białego błysku mapa wyłania się z tła w kolorze motywu.
- **Widżety Wiadomości, Trasa i Mapa węzłów** (Android, iPhone/iPad), przyciski w szybkich ustawieniach i Centrum sterowania, a na iPhonie także Live Activity (karta na ekranie blokady i Dynamic Island, z przełącznikiem w Ustawieniach → Powiadomienia) i mapy MBTiles (wzorowane na Meshtastic-Apple, GPL-3.0).
- **Widżet SOS (Android, iPhone/iPad):** czerwona płytka z żółtą obwódką; alarm wysyła się kilkoma szybkimi dotknięciami pod rząd (liczbę, od 3, ustawisz w ekranie SOS). Na iPhonie także na ekran blokady.
- **Uzupełnij z sieci (wszystkie wersje):** wiadomości, których radio nie odebrało, można dociągnąć ze stron zapisujących ruch (MT_SW, lorastats.pl, MeshView, MeshMap, PotatoMesh) albo z własnego bufora MQTT (domyślnie wyłączony). Sam wybierasz, jak daleko wstecz; bufor trzyma od 1 do 24 godzin. Dopisywane są tylko brakujące, z oznaczeniem „z internetu”; po przerwie w połączeniu pojawia się pasek z propozycją. „Sprawdź w sieci” pokazuje bramki, które odebrały wiadomość.
- **Strażnik powrotu (wszystkie wersje):** ustawiasz godzinę powrotu; aplikacja przypomina przed czasem i o czasie, a bez potwierdzenia po 10 minutach sama wysyła SOS.
- **Wyślij później (wszystkie wersje):** przy pisaniu obok „Przetłumacz” jest przycisk z zegarem: wyślij o wybranym dniu i godzinie, a w rozmowie z osobą także wtedy, gdy będzie dostępna. Czekająca wiadomość stoi na dole rozmowy jako dymek ze statusem „Zaplanowana” i terminem; anulujesz ją krzyżykiem w dymku. „Automatyczne ponawianie” w menu ⋮ rozmowy wysyła nieudane wiadomości ponownie, po jednej: po 2 odebranych z sieci pakietach, po kolejnych nieudanych próbach po 5, 10 i dalej zawsze 15. Gdy system uśpi aplikację, wiadomość wyjdzie po obudzeniu.
- **Gierki (wszystkie wersje):** Łowca pakietów (także przy wgrywaniu MT_SW_FIRMWARE), Meshowy wąż i Łącznik, w Funkcjach MT_SW; przy planszy legenda z instrukcją, a Łącznik ma 12 poziomów. Gry ruchome ruszają po „Start” i dają się zatrzymać, przy wyniku widać rekord, a postęp każdej gry można skasować.
- **Synchronizacja statystyk urządzeń:** statystyki węzłów wspólnych dla baz różnych radii na jednym telefonie (automatycznie albo przyciskiem), bez kopiowania węzłów znanych tylko jednej bazie.
- **Dołącz dane z kopii:** statystyki węzłów wspólnych z plikiem kopii (z dowolnego systemu), bez dodawania nowych węzłów; całą bazę na nowy telefon przenosi „Przywróć dane aplikacji”.
- **Uruchamianie z komputerem:** opcjonalny start aplikacji po zalogowaniu (macOS, Windows, Linux).
- **Czcionki:** w Funkcje MT_SW można wybrać czcionkę spośród wszystkich zainstalowanych w urządzeniu, ustawić suwakiem jej pogrubienie (na bieżąco) i rozmiar tekstu od 50% we wszystkich wersjach, a tytułom i nagłówkom dać osobną czcionkę i grubość; pomaga to na iPhonie, gdzie domyślna czcionka wygląda grubiej niż na Androidzie. W motywach nasyconych tła zostają szare, a kolory urządzeń są mocniejsze.
- **iPad:** ten sam plik aplikacji działa na iPhonie i iPadzie, w pionie i w poziomie. Ekrany z wykresami mają wykres u góry, a listę pod spodem, także na dużych ekranach.
- **Czego nie ma:** przechowywania haseł w Keychain (na razie prywatny folder aplikacji). Bluetooth nie działa w symulatorze, do niego potrzebny jest prawdziwy iPhone lub iPad.
- **Budowanie (Mac z Xcode):** `xcodegen` w folderze `iosApp` i otwarcie `module.xcodeproj`; część w Kotlinie buduje się sama (`./kotlin`). Szczegóły w [iosApp/README.md](iosApp/README.md).
- **Instalacja bez płatnego konta Apple:** `./scripts/build-ios-ipa.sh` tworzy jeden plik `.ipa` bez podpisu na iPhone'a i iPada (`build/MT_SW_APP-iOS_<wersja>.ipa`; można go też zbudować na GitHubie w „Build Binaries (Manual)”), który podpisuje własnym Apple ID program AltStore lub Sideloadly. Na darmowym Apple ID aplikacja działa 7 dni, potem trzeba ją wgrać ponownie. Mac nie jest potrzebny do samej instalacji.

## Więcej funkcji

Większość tych rzeczy znajdziesz w **Ustawienia → Funkcje MT_SW**. Dokładniejsze opisy są w aplikacji: Pomoc i dokumentacja → „Funkcje MT_SW”.

### Kilka urządzeń

- **Centrum połączeń:** do trzech zapisanych urządzeń, z każdym stałe połączenie, także w tle. Lista w górnym pasku przełącza widok i niczego nie rozłącza; każde urządzenie ma własną bazę, a w tle zbiera wiadomości, węzły, pozycje i telemetrię.
- **Multiplexer TCP/BT:** inne programy łączą się z aplikacją jak z urządzeniem (sieć lub Bluetooth); domyślnie wyłączony, z ograniczeniami (tylko odczyt, blokada administrowania i wiadomości).
- **Porównanie urządzeń** (karty obok siebie) i **Konsola** z prostymi poleceniami po polsku.

### Wiadomości i bezpieczeństwo w terenie

- **Ekran SOS:** duży przycisk, alarm z Twoją pozycją na wybrane kanały i do wybranych węzłów; przycisk SOS także na górnym pasku.
- **Archiwum wiadomości:** kopia w wybranym folderze (tekst, CSV, Markdown), opcjonalnie zaszyfrowana hasłem, z możliwością przywrócenia.
- **Odebrane z 24 godzin:** wiadomości zapisane w chwili przyjścia, do podejrzenia także po awarii.
- **Zdjęcie z aparatu** w rozmowie (Android, iPhone/iPad).

### Mapa, teren i anteny

- **Wędrówki:** nagrywanie trasy ze zdjęciami, statystyki, zapis zasięgu po drodze, odtwarzanie i udostępnianie linkiem.
- **Pomiary zasięgu:** trasa kolorowana siłą sygnału, porównanie dwóch tras, eksport do KML, wirtualny spacer po trasie w 3D; osobno nagrywanie trasy z eksportem GPX.
- **Warstwy:** przybliżone zasięgi węzłów i „Propagacja (prognoza pogody)”.
- **Panorama terenu** i **kalkulator anten** (wiele typów anten z rysunkiem, wymiarami i stratami toru).

### Pilnowanie sieci

- **Strażnik węzła** (powiadomienie, gdy węzeł zamilknie) i historia dostępności węzła.
- **Status aktywności** przy węźle: czy ktoś jest z nim połączony.
- **Raport tygodniowy sieci** (domyślnie wyłączony).

### Asystent, tłumacz i dyktowanie

Działają na urządzeniu; modele pobiera się w aplikacji. Lista modeli i dostępność zależą od wersji (w przeglądarce wybór jest mniejszy).

### Aktualizacja oprogramowania radia

- Wybór „Oryginalne” albo „Nasze MT_SW”; MT_SW_FIRMWARE pobiera się z naszych wydań z kontrolą sumy i można go zapisać na później, do wgrania bez internetu.
- Kopia ustawień urządzenia przed aktualizacją (z przywracaniem) oraz ustawienia aktualizacji nRF52 przez Bluetooth na słabe łącze.

### Wygląd, dane i języki

- Jeden ekran **Wygląd**: motywy i jaskrawość kolorów, czcionki, ikona, pływający dolny pasek.
- **Częstość danych** (odczyty co 1–60 minut) i log z ostatnich 24 godzin, zawsze włączony.
- Aplikacja jest przetłumaczona na wiele języków; poza polskim i angielskim tłumaczenia są w dużej części maszynowe.

## Zarządzanie węzłami i siecią mesh

- **Info o sąsiadach — interwał z listy godzin** — w ustawieniach modułu „Info o sąsiadach” interwał aktualizacji wybiera się z listy (6, 8, 10, 12, 18 i 24 godziny) zamiast wpisywać sekundy.

- **Zgłaszanie błędów i pomysłów w ustawieniach** — pozycja „Zgłoś błąd lub pomysł” otwiera okno „Masz pomysł albo znalazłeś błąd?” z klikalnymi odnośnikami do naszego serwera Discord oraz grup WhatsApp i Signal, informacją, że można napisać do nas przez samą sieć mesh w województwie świętokrzyskim, i podpowiedzią, co podać przy zgłaszaniu błędu.

- **Aktualizacja ESP32 przez USB** (Android i komputer) — zwykły plik wgrywa tylko aplikację; pliki factory i full po włączeniu pełnej instalacji; tryb zaawansowany: własny adres, kilka plików, czyszczenie pamięci, szybsze wgrywanie. Niesprawdzone jeszcze na urządzeniu.
- **Więcej opcji ESP32 przez USB.** Pod zębatką ESP32 doszły: kompresja przy wgrywaniu (domyślnie włączona), prędkość do 921600, gotowe adresy dla dodatkowych plików i czyszczenie pamięci z potwierdzeniem. Rozmiar pamięci jest odczytywany z układu. Niesprawdzone na urządzeniu.
- **Aktualizacja bez połączenia** (wszystkie wersje) — gdy żadne urządzenie nie jest połączone (np. po nieudanym wgraniu albo na pustym układzie), ekran aktualizacji pokazuje porty kabla (Windows: COM, macOS: cu., Linux: /dev/tty, Android: urządzenia USB); po wskazaniu portu można wgrać własny lub fabryczny plik ESP32 bez względu na to, co jest w urządzeniu. Skrót: Ustawienia → Funkcje MT_SW. Przed zapisem ładowarka ESP32 dostaje teraz rozmiar pamięci flash, jak w esptool. Do tego wybór modelu urządzenia i wersji z pełnej listy (stabilne, alfa/beta, starsze – jak w web-flasherze) oraz wgrywanie po Bluetooth urządzenia nRF52 znalezionego w trybie aktualizacji. Na górze ekranu aktualizacji są dwie zakładki: „Podłączone urządzenie” i „Inne urządzenie” (USB / Bluetooth), więc jedno urządzenie zostaje podłączone, a drugie (np. jeszcze nie w sieci) dostaje firmware; podłączone nie jest przy tym restartowane. Lista modeli jest podzielona nagłówkami marek (Heltec, LILYGO, RAK…), a lista wersji nagłówkami serii (2.8, 2.7…), w naszym wyglądzie menu, z wyszukiwarką i paskiem przewijania na komputerze. Zakładki na górze („Podłączone urządzenie” z przechylonym łańcuchem, „Inne urządzenie” z naszym radiem i lupą) mają własne ikony, w wersji z obrysem rysowane cienką linią. Urządzenia w trybie aktualizacji przez Bluetooth są też widoczne na macOS, iPhonie i iPadzie (tam system podaje własny identyfikator zamiast adresu); na iPhonie i iPadzie, gdzie nie ma kabla, to jedyna droga, więc ekran pokazuje tylko ją. Wybór urządzenia przez Bluetooth: oprócz urządzeń w trybie aktualizacji lista pokazuje też urządzenia pracujące normalnie (sparowane z tym urządzeniem lub w zasięgu, także z innych sieci); aktualizacja idzie wprost przez Bluetooth, bez łączenia z aplikacją (najwyżej następuje sparowanie). Na ekranie wyboru na górze jest przełącznik USB / Bluetooth, widoczny na każdym urządzeniu; niedostępny sposób jest wyszarzony z informacją, że urządzenie go nie obsługuje. MT_SW_FIRMWARE instalujesz prosto z ekranu aktualizacji (dla podłączonego i innego urządzenia): wybierasz wersję z listy albo pobierasz plik z naszego repozytorium z linku w komunikacie i wgrywasz go jako „Plik lokalny”. Przy pliku lokalnym nie wybiera się wersji ani modelu: plik trafia na podłączone urządzenie, a model innego wskazujesz w zakładce „Inne urządzenie”.
- **Narzędzia ESP32 (Android i komputer).** Automatyczna kopia ustawień przed wgraniem (można wyłączyć), kontrola czy plik mieści się w partycji, kopia całej pamięci do pliku, informacje o układzie i monitor portu. Niesprawdzone na urządzeniu.
- **Czysta instalacja z wydania przez USB.** Przy włączonej pełnej instalacji aplikacja sama pobiera plik .factory.bin dla urządzenia. Niesprawdzone na urządzeniu.
- **Wesprzyj projekt** — pozycja „Wesprzyj projekt” w „Funkcje MT_SW” i w „O aplikacji” otwiera w przeglądarce stronę dewelopera (Ko-fi), gdzie można dobrowolnie wesprzeć utrzymanie i rozwój MT_SW. Wpłaty trafiają na konto dewelopera aplikacji (spontanicznemajsterkowanie), który rozdziela je na potrzeby całej ekipy (cheaterenator – MT_SW_FIRMWARE, kamkom21 – lokalny bot). Aplikacja zawsze zostaje darmowa. Działa tak samo na Androidzie, komputerze, iPhonie i iPadzie.

- **Powiadomienia o nowych wersjach aplikacji** — aplikacja dwa razy dziennie sprawdza na GitHubie (MT-SW/MT_SW_APP), czy wyszło nowsze wydanie, i pokazuje powiadomienie z linkiem do listy wydań, gdzie można przeczytać, co się zmieniło. Powiadomienie przychodzi od razu po wyjściu nowej wersji, a potem przypomina się co dwa dni, dopóki nie zaktualizujesz. Wersje testowe (pre-release) są pomijane, chyba że w Ustawieniach włączysz „Także wersje testowe”; całość można wyłączyć przełącznikiem „Powiadamiaj o nowych wersjach”. Działa na telefonie i na komputerze; na komputerze pierwsze sprawdzenie jest minutę po uruchomieniu, a kliknięcie w powiadomienie otwiera aplikację z oknem i przyciskiem „Pokaż listę wydań”.
- **Zdrowie sieci** — nowa karta „Kondycja sieci” z pierścieniem, kolorami aplikacji (złoty, czerwony, fioletowy, biały), filtrem „Tylko problemy” i opisem kolorów pod przyciskiem (i). Poziom baterii na liście węzłów też w tych kolorach.
- **Podsumowanie sieci** — wykresy kołowe i słupkowe, kafelki, rankingi z paskami oraz zapis do PDF, HTML, Markdown, tekstu i CSV. Szczegóły węzła mają nową kartę z wartością w kolorze oceny i wykresem trendu.
- **Odwrócenie wskazania zasilania / baterii** — osobny przełącznik w oknie informacji metryk urządzenia, osobno dla każdego węzła; dla modułu pomiarowego podłączonego odwrotnie zamienia „zasilanie” z procentem baterii (procent szacowany z napięcia).
- **Odwrócenie znaku prądu** — przełącznik w oknie informacji statystyk zasilania i pogody (jak LNA), osobno dla każdego węzła; poprawia pokazywanie prądu ładowania, gdy czujnik jest podłączony odwrotnie (lista, szczegóły, Zdrowie sieci). Zmienia tylko znak wyświetlanego prądu.
- **Diagnostyka na żądanie i szczegóły węzła** — przegląd możliwości z licznikiem sprawdzonych zapytań, zapis i udostępnianie wyników (PDF, HTML, Markdown, tekst, CSV), wyniki w kolorach (kafelki, wskaźniki, wykresy), wykresy węzła w kilku widokach, kafelki dla GPIO, szybkich komend i zdalnego zarządzania z opisami.
- **Okna informacyjne** — okna z informacjami w aplikacji pojawiają się rzadziej i w losowych odstępach, a ich termin jest zapamiętywany nawet po zamknięciu aplikacji. Przy zdalnej konfiguracji urządzenia pokazuje się osobne okno, zależne od lokalizacji.
  Teksty okien są spokojniejsze i bardziej informacyjne. Okno powitalne wraca około raz na dwa dni, o losowej porze.
- **Pomoc i dokumentacja po polsku** — cała dokumentacja w aplikacji (Przewodnik użytkownika i Przewodnik dewelopera) jest przetłumaczona na polski, razem z nazwami stron.
  Wielkość tekstu na stronach pomocy zmienisz przyciskami „A−” / „A+” w górnym pasku.

- **Windows: aktualizacja bez odinstalowywania** — instalator (.msi/.exe) ma w środku wyższy numer przy każdej zmianie kodu, więc nową wersję instaluje się na starą bez odinstalowywania. Aplikacja i nazwa pliku instalatora dalej pokazują zwykłą wersję (np. 2.8.3); wyższy numer widzi tylko Windows w liście aplikacji.

- **Przesunięcie częstotliwości w ustawieniach LoRa** — pole „Przesunięcie częstotliwości (kHz)”: wpisujesz przesunięcie w kHz, aplikacja przelicza je na MHz (tak jak oczekuje radio). Przydatne np. do korekty błędu kwarcu.

- **Coding rate 4/5 dla presetów Narrow** — presety Narrow (Fast/Slow) i Tiny Slow, które domyślnie mają 4/6, mają na liście wyboru także 4/5 (wymaga firmware, które przyjmuje niższy coding rate niż preset).

- **Zdalne sterowanie GPIO** — na ekranie szczegółów węzła (moduł Remote Hardware) można wpisać numer pinu, aplikacja sama liczy maskę bitową i wysyła `WRITE_GPIOS`/`READ_GPIOS` do zdalnego węzła. Przyciski aktywne tylko gdy klucze PKC z węzłem zostały wymienione. W nagłówku karty GPIO jest ikona informacji, która otwiera opis krok po kroku, jak to skonfigurować (moduł Remote Hardware i dostępne piny na węźle docelowym, kanał „gpio” na pozycji 1 z tym samym kluczem na obu urządzeniach).
- **Zdalne ulubione/ignorowanie węzłów** przez sieć LoRa (nie tylko lokalnie) — z prawdziwym potwierdzeniem doręczenia opartym o routing ACK z mesh, zamiast tylko zmiany po stronie telefonu. Węzły wybierasz z własnej listy (z wyszukiwaniem, wiele naraz); można je też dodać jako kontakt zdalnego urządzenia albo usunąć z jego listy węzłów.
- **Ręczne dodawanie kontaktu przez ID węzła** — zarówno lokalnie, jak i zdalnie, z ujednoliconym formatem `!a1b2c3d4` (hex) wszędzie w aplikacji.
- **Pasywne zbieranie NeighborInfo** — log sąsiadów pokazuje teraz też podsłuchane rozgłoszenia innych węzłów, nie tylko odpowiedzi na własne zapytania; naprawiony też przypadek żądania Neighbor Info dla własnego, lokalnie podłączonego urządzenia (wcześniej nic nie zwracał).
- **Przyciski szybkich komend** (`/ping`, `/hello`, `/test`) na ekranie węzła — wysyłają wiadomość prywatną nawet do węzłów, których rola normalnie blokuje ręczne wiadomości; przydatne do szybkiego testowania nowych buildów firmware na urządzeniach w terenie.
- **Lista węzłów pośredniczących (relay) w dostarczeniu wiadomości** — dialog "Status doręczenia" pokazuje pełną listę nazw wszystkich węzłów biorących udział w retransmisji (nie tylko licznik ani jedną nazwę jak w oryginale), łącznie z poprawkami po stronie firmware, żeby te dane w ogóle docierały do aplikacji.
- **Nazwa węzła pośredniczącego (relay) widoczna wprost na liście węzłów i w szczegółach węzła** — nie trzeba już otwierać dialogu "Status doręczenia", żeby zobaczyć przez kogo dany węzeł się łączy.
- Przywrócony ekran konfiguracji **Traffic Management** (w pewnym momencie usunięty w upstreamie).
- **Naprawiony nieaktualny czas ostatniej pozycji dla węzłów ze stałą (ręcznie wpisaną) lokalizacją** — firmware nie odświeża czasu przy retransmisji tej samej pozycji, aplikacja pokazuje teraz realny czas ostatniego kontaktu z węzłem zamiast zamrożonej daty sprzed dni.
- **Ukryte nieaktualne role urządzenia** (REPEATER, ROUTER_CLIENT) na liście wyboru roli w konfiguracji urządzenia — firmware ich już nie wspiera, więc nie da się ich przez pomyłkę wybrać.
- **Spolszczone nazwy ról urządzeń** — aplikacja wcześniej pokazywała surową, angielską nazwę techniczną roli (np. `ROUTER_LATE`) wszędzie: w ustawieniach, na liście węzłów, w szczegółach węzła i w telemetrii; teraz każda rola ma właściwą polską nazwę (np. "Router pomocniczy"), a opisy ról też odwołują się do nich po polsku zamiast po angielsku.
- **Nowa sekcja "Role" w oknie pomocy listy węzłów** — pełny opis wszystkich ról urządzenia (ikona, nazwa, znaczenie) dostępny bezpośrednio z listy węzłów.
- **Nowe sekcje "Bezpieczeństwo" i "Połączenie" w oknie pomocy listy węzłów** — legenda wszystkich stanów ikony bezpieczeństwa węzła (kolory, ikony, znaczenie) oraz stanów i kolorów sygnalizacji połączenia z urządzeniem (status, miganie przy nadawaniu/odbieraniu), dostępna bezpośrednio z listy węzłów.
- Poprawiony wygląd czasu działania (uptime) na liście węzłów — dodana ikonka odróżniająca go wizualnie od czasu ostatniego kontaktu.
- **Automatyczne czyszczenie bazy węzłów** — na ekranie "Wyczyść bazę węzłów" można włączyć automatyczne usuwanie nieaktywnych węzłów: suwak progu nieaktywności (1–90 dni) i suwak częstotliwości sprawdzania (1–30 dni). Działa zarówno na Androidzie (WorkManager), jak i na desktopie (własna pętla sprawdzająca co godzinę, z zapamiętanym czasem ostatniego uruchomienia, żeby przetrwać restart aplikacji); domyślnie wyłączone, węzły ulubione i ignorowane nigdy nie są usuwane automatycznie.
- **Czyszczenie bazy węzłów dopracowane** — usuwanie węzłów z radia przez Bluetooth działa teraz do końca (polecenia idą po kolei i są ponawiane, więc węzły nie wracają po ponownym połączeniu), jest przełącznik „Ignoruj datę” dla wszystkich nieznanych węzłów bez klucza, przełącznik „Tylko węzły z niezgodnym kluczem” (usuwa je z aplikacji i z radia) oraz osobny przycisk czyszczenia samej bazy w aplikacji (także bez połączenia, z opcją zachowania ulubionych albo wyczyszczenia do zera).
- **Naprawione gubienie/przestawianie znaków w polu wyszukiwania listy węzłów** — gdy lista była przewinięta niżej, wpisywanie tekstu w trakcie przeliczania przewijania mogło przestawiać kolejność wpisywanych znaków; pole ma teraz własny, natychmiastowy stan wpisywania niezależny od odświeżania listy.
- **Wyszukiwanie węzłów bez nakładki** — pole wyszukiwania na liście węzłów to zwykłe pole nad listą, które od razu filtruje tę samą listę; nie otwiera się już drugie okno z kopią listy (na desktopie nakładało się na listę i bardzo spowalniało przewijanie).
- **Trasa: ostatni przekaźnik z bazy węzłów** — gdy ostatni węzeł przed nami nie wpisał się do trasy (np. jest na innym kanale), a pasuje do niego dokładnie jeden znany węzeł, okno trasy i historia pokazują go jako „Prawdopodobnie: Nazwa” zamiast „Nieznany skok”. Naprawiono też „%d skoki” w historii tras.
- **Pasek przewijania na desktopie jak w Windowsie** — widoczny tor, kliknięcie w tor przewija w to miejsce, a suwak ma stały rozmiar zależny od ilości treści i tylko się przesuwa.
- **Wgrywanie firmware: własne pliki i nieznane urządzenia** — własny plik (np. OTA) można wgrać także na urządzenie spoza listy sprzętu, z wyraźnymi ostrzeżeniami o ryzyku; odzyskiwanie urządzenia zablokowanego w trybie DFU działa także po wgraniu własnego pliku.
- **Płynne przewijanie i powiększanie mapy z dużą liczbą węzłów** — mapa przestała co chwilę przebudowywać dane i warstwy: z danych węzłów na mapie usunięto pola „ostatnio słyszany” i „online” (zmieniały się ciągle i wymuszały odświeżenie wszystkich węzłów, a lista węzłów i tak je pokazuje), węzły są ponownie przekazywane do mapy dopiero gdy zmieni się to, co faktycznie na niej widać (pozycja, nazwa, ikona), animacja pulsowania obejmuje tylko widoczne węzły i odświeża się w 15 krokach zamiast ciągle, obszar „widocznych węzłów” nie jest przeliczany przy każdym drobnym ruchu, a obrazki plakietek są zapamiętywane zamiast rysowane od nowa. Efekt potwierdzony na telefonie (Snapdragon 8 Gen 3): koniec zacinania przy doczytywaniu mapy.
- **Płynne animacje w całej aplikacji** — ekrany, karty, rozwijane części, paski, banery i przełączniki poruszają się łagodnie, w jednym tempie; styl i szybkość (aż do wyłączenia) wybierasz w Ustawienia → Wygląd.

### Zdalne kontakty, ulubione i ignorowanie: nasze rozwiązanie i oryginał

W szczegółach zdalnego węzła mamy własny panel zdalnych list (w tej postaci co najmniej od 14.10.2026, commit 987e7a4ef6). 25.11.2026 oryginał (Meshtastic-Android, commit 3147011b87, #8251) dodał własny ekran „Kontakty i ulubione” do tego samego celu. Po migracji zostaje nasz panel, a z oryginału przejęliśmy tylko to, co było w nim lepsze. Porównanie opiera się na kodzie i dokumentacji obu wersji; oryginału nie testowaliśmy na sprzęcie.

- **Zostaje nasze:** wybór wielu węzłów naraz z własnej listy (z wyszukiwarką) oraz ręczne wpisanie ID węzła, którego nie mamy w bazie. W oryginale węzły wybiera się pojedynczo z listy własnego radia (albo wkleja link kontaktu), a kontakt węzła bez zaufanego klucza publicznego nie może zostać wysłany.
- **Przejęte z oryginału:** (1) pytanie o potwierdzenie przed „Ignoruj” (dodaliśmy je też przed dodaniem do ulubionych), (2) w urządzeniu z rolą Client Base ulubione ustawiane jest dopiero po potwierdzeniu kontaktu, (3) poprawka eksportu kontaktu (np. do kodu QR), tak aby niósł poprawny klucz.
- **Przejęte w zmienionej postaci:** oryginał nie wysyła kontaktu bez klucza publicznego, bo mógłby on nadpisać klucz zapisany w zdalnym urządzeniu. U nas węzeł z naszej bazy idzie z kluczem, a węzeł wpisany ręcznie po ID idzie bez klucza, żeby ręczne dodawanie nadal działało.
- **Nieprzejęte:** osobny ekran w Ustawieniach zdalnego węzła i lista wyników pod każdym węzłem.
- **Odczyt list (tylko u nas):** z MT_SW_FIRMWARE v3 i kluczem administratora panel pokazuje, kto jest na zdalnych listach ulubionych i ignorowanych.

## Mapa

- **Mapy offline działają też dla OpenStreetMap** — w oknie warstw mapy pobieranie widocznego obszaru działa teraz także dla domyślnej mapy OpenStreetMap i pozostałych map rastrowych (wcześniej tylko dla stylów wektorowych). Uwaga: serwer OSM nie lubi masowego pobierania, więc pobieraj małe obszary.

Silnik mapy korzysta teraz ze współdzielonej, natywnie renderowanej biblioteki **MapLibre** — przyjętej z upstreamu zamiast wcześniejszego, własnoręcznie napisanego renderera (osmdroid na Androidzie, autorski renderer kafelków OSM na Compose Canvas na desktopie). Powody tej zmiany: wydajniejsze natywne renderowanie (GPU) i brak konieczności utrzymywania osobnego silnika mapy przy każdej synchronizacji z upstreamem.

Od wersji v6 silnik mapy jest przebudowany na nowo (maplibre-compose 0.22) i jest wspólny dla Androida, telewizora, komputera, iPhone’a/iPada i przeglądarki; nasze warstwy, gesty i wygląd mapy zostały do niego przeniesione.

Co to oznacza w praktyce:

- **Desktop ma teraz mapę "za darmo"** — wcześniej zakładka "Mapa" na desktopie była pustym placeholderem, potem dorobiona jako własny renderer od zera; teraz korzysta z tego samego współdzielonego komponentu co Android, więc funkcje typu import warstw GeoJSON/KML, pobieranie kafelków offline czy filtry mapy pochodzą już ze wspólnego modułu, a nie z osobnej implementacji tylko dla desktopu.
- **Mesh Link Planer** (symulacja zasięgu radiowego) działa teraz natywnie w aplikacji, we wszystkich wersjach — opis w sekcji „Mesh Link Planer" poniżej.
- Mini-mapa w szczegółach węzła, mapa trasy pozycji i główny ekran mapy korzystają z tego samego, wspólnego komponentu na każdej platformie.
- Kliknięcie węzła na mapie desktopowej nadal otwiera najpierw listę węzłów, potem szczegóły — to zachowanie przetrwało przejście na nowy silnik mapy.
- **Domyślnie włączone nakładki terenu i pogody** — nakładka cieniowania rzeźby terenu (hillshade, przydatna do oceny zasięgu LoRa ograniczonego ukształtowaniem terenu) oraz radar pogodowy NOAA są teraz zaznaczone od razu po otwarciu mapy, zamiast wymagać ręcznego włączenia w warstwach.
- **Mniejsze plakietki węzłów z ogonkiem wskazującym dokładną pozycję** — plakietka jest teraz kompaktowa, z małym zaokrąglonym ogonkiem pod spodem wskazującym dokładny punkt GPS węzła, zamiast być wyśrodkowana na nim.
- **Węzły na tej samej pozycji GPS są od siebie subtelnie odsunięte** — kilka urządzeń zgłaszających identyczną (np. ustawioną na sztywno) lokalizację jest teraz rozstawionych o kilka metrów w rzeczywistości: niewidoczne przy oddaleniu, ale pozwalające zobaczyć i tapnąć każde z osobna po zbliżeniu, oraz rozbić taki klaster zoomem zamiast utykać na liście.
- **Mapa zawsze otwiera się dopasowana do wszystkich węzłów** — zamiast wracać do ostatnio zapamiętanej pozycji i przybliżenia.
- **Filtr mapy: skoki i odległość** — w filtrach mapy można ograniczyć węzły do maks. liczby skoków (0–7) i maks. odległości od własnego węzła (1–250 km). Dotknięcie kilku węzłów w tym samym miejscu otwiera listę do wyboru.
- **„Pokaż na mapie” w szczegółach węzła** — przycisk pod pozycją węzła (obok kompasu i Planera) przenosi na główną mapę, przybliża do tego węzła i rysuje go na wierzchu, ponad innymi węzłami stojącymi w tym samym miejscu (z obrączką wokół dokładnej pozycji). Węzeł jest pokazany nawet wtedy, gdy filtry mapy by go ukryły.
- **Ekran powitalny i dokumentacja o funkcjach MT_SW** — po ekranie powitalnym przy pierwszym uruchomieniu jest teraz druga karta z naszymi funkcjami (zdalne sterowanie GPIO, zdalne dodawanie urządzeń do bazy, ulubione i ignorowanie, Zdrowie sieci, mapa z połączeniami i planerem, diagnostyka i Sniffer, skalowanie aplikacji). Wersja na komputer też ma teraz ekran powitalny przy pierwszym uruchomieniu (bez ekranów uprawnień, których komputer nie potrzebuje); pokazuje się raz, a w Ustawienia → Informacja jest pozycja „Wprowadzenie”, która pokazuje go ponownie jak na telefonie. W Pomocy i dokumentacji jest nowa strona „Funkcje MT_SW” (po polsku i po angielsku) z opisem tych funkcji i miejscem, gdzie je znaleźć.
- **Zdrowie sieci — chowająca się karta podsumowania** — przesunięcie listy palcem w górę najpierw zwija kartę „Kondycja sieci”, zostawiając wyszukiwanie, zakładki, sortowanie i listę węzłów (więcej miejsca na listę; działa też na komputerze, kółkiem myszy); przesunięcie w dół do samej góry rozwija ją z powrotem. Kartę można też przesuwać, chwytając za nią samą lub za wiersz sortowania (nie tylko za listę). Domyślnie ukrywanie jest zablokowane; włącza się je w oknie informacji („i” u góry) przełącznikiem „Blokuj ukrywanie kondycji sieci przy przesuwaniu listy”.
- **Skalowanie aplikacji** — nowe ustawienie (Ustawienia → Wygląd): rozmiar tekstu i elementów tylko w tej aplikacji, niezależnie od czcionki i rozmiaru ekranu ustawionych w telefonie (50–200%). Domyślnie „Zgodnie z telefonem”, czyli bez zmian wyglądu. Działa też w wersji na komputer (Ustawienia → ustawienia aplikacji). Wybranie wartości (np. 100%) przywraca domyślny rozmiar telefonu, gdy ktoś ma w systemie powiększone elementy.
- **Połączenia między węzłami na mapie** — cienkie linie łączą węzły, które wymieniają pakiety, w kolorze jakości sygnału (SNR) jak na liście węzłów. Źródła: raporty sąsiadów (NeighborInfo), wyniki traceroute z ostatniej doby oraz węzły słyszane bezpośrednio przez podłączone radio (te cieńsze i bledsze). Gdy ta sama para jest znana z kilku źródeł, pokazywane jest najpewniejsze. Domyślnie włączone, wyłącza się w filtrach mapy („Pokaż połączenia między węzłami”). Linie są pod węzłami i odświeżają się dopiero po chwili spokoju.
- **Ostrzejsze kafelki map rastrowych (np. OSM)** — naprawiony błąd powodujący rozmycie przez błędny domyślny rozmiar kafelka.
- **Dostrojone klastrowanie węzłów na mapie** — małe grupki węzłów nie zlewają się już w jeden bąbel z liczbą; grupowanie zaczyna się dopiero przy realnie gęstym skupisku.
- **Naprawiona migająca liczba w bąblu klastra** — liczba zgrupowanych węzłów potrafiła pojawić się na chwilę i zniknąć, wracając dopiero przy kolejnym przeliczeniu etykiet (sama bąbelkowa otoczka zawsze zostawała widoczna) — to efekt domyślnej kolizyjnej obsługi etykiet w MapLibre; liczba jest teraz zawsze widoczna niezależnie od kolizji z innymi plakietkami.
- **Domyślna mapa bazowa zmieniona na OpenStreetMap** — zamiast wektorowego stylu MapLibre Liberty, aplikacja startuje teraz z rastrowymi kafelkami OSM.
- **Trasa traceroute na mapie z siłą sygnału** — przycisk „Pokaż na mapie” przy wyniku traceroute jest dostępny tylko wtedy, gdy wszystkie węzły na trasie mają lokalizację (w przeciwnym razie okno wyjaśnia, dlaczego). Na mapie widoczne są tylko węzły z trasy; każdy skok to osobna linia w kolorze jakości sygnału (te same progi i kolory co wskaźniki sygnału w aplikacji) ze strzałką na końcu (w kierunku przejścia pakietu) i wartością SNR w dB opisaną wzdłuż linii. Linie kończą się tuż przed węzłem, a sam węzeł jest oznaczony punktem pod plakietką jak na głównej mapie. Oba kierunki (tam i z powrotem, także przy trasie bezpośredniej albo powrocie tą samą drogą) są rysowane osobno, tuż obok siebie, symetrycznie względem osi między węzłami; skok bez odczytu SNR jest szary z opisem „?”. Legenda pokazuje cztery kolory jakości. Gdy trasy nie da się pokazać, okno ma jeden przycisk OK i podaje powód.
- **Mini-mapa w szczegółach węzła mniej przybliżona** (poziom 13 zamiast 15) oraz naprawiony wyjątek przy selektorze zakresu czasu (24h/7d/30d).

## Ustawienia desktopowe

- **Naprawiony import/eksport konfiguracji urządzenia** — wcześniej przycisk działał, ale nie tworzył żadnego pliku (błąd w parsowaniu ścieżki na Windowsie, cichy błąd bez informacji dla użytkownika).
- Przywrócony brakujący przełącznik **automatyczne ładowanie obrazków w czacie** (zgubiony przy jednym z merge'y z upstreamem).
- **Trzecia kolumna widoku węzła (metryki/traceroute) na desktopie teraz podąża za wybranym węzłem** — wcześniej po kliknięciu innego węzła na liście trzecia kolumna (np. otwarte metryki urządzenia) zostawała przy poprzednio wybranym węźle; teraz przełącza się na ten sam typ ekranu dla nowo wybranego węzła.
- **Pasek szybkiego przewijania na desktopie** — każda dłuższa lista w aplikacji (węzły, wiadomości, kontakty, ekrany metryk/logów węzła, logi aplikacji, panel debugowania, konfiguracja radia/modułów, główne menu Ustawień, ekran "Zdrowie sieci") ma teraz przeciągany pasek przy prawej krawędzi do szybkiego skoku w dowolne miejsce listy — przydatny na desktopie, gdzie nawigacja jest tylko myszką/kółkiem, bez dotykowego przewijania jak na telefonie. Widoczny wyłącznie na desktopie — na Androidzie/iOS lista działa bez zmian (dotyk/swipe).
- **Naprawiona brakująca mapa w spakowanej wersji desktopowej (MSI/instalator)** — działała normalnie po uruchomieniu z kodu, ale w spakowanej wersji renderer mapy (LWJGL/Vulkan) w ogóle się nie odpalał, bo ProGuard usuwał klasy LWJGL wybierane w czasie działania przez refleksję (`Class.forName`), skoro nic nie odwoływało się do nich bezpośrednio w bajtkodzie — aplikacja nie umiała zbudować backendu pamięci LWJGL i mapa nigdy nie narysowała pierwszej ramki. Dodane odpowiednie reguły ProGuard naprawiają to bez wpływu na rozmiar czy działanie aplikacji poza samym renderowaniem mapy.
- **Dodane natywne biblioteki macOS (ARM64) do desktopowego jara** — build robiony na Windowsie domyślnie pakuje tylko biblioteki graficzne (Skiko) pod system, na którym jest budowany, więc uruchomienie tego samego jara na Macu kończyło się brakiem `libskiko-macos-arm64.dylib` i aplikacja w ogóle nie rysowała okna; teraz jeden build zbudowany na Windowsie zawiera też komplet bibliotek dla Apple Silicon.

## Ekran "Zdrowie sieci"

Osobna zakładka w dolnej nawigacji (za Węzłami), której nie ma w oryginalnej aplikacji:

- **7 kategorii metryk** per węzeł: zasilanie (bateria/napięcie/prąd), sygnał (SNR/RSSI/poziom szumu, z fallbackiem na liczbę przeskoków gdy brak bezpośrednich odczytów), sieć (kanał/eter), środowisko (temperatura/wilgotność/ciśnienie), **zasoby** (CPU/pamięć/flash/PSRAM hosta węzła — wymaga customowego firmware z rozszerzoną telemetrią), ruch (TX/RX/duplikaty/przekazane/uszkodzone) i sąsiedzi.
- **Filtr po ocenie** — kliknięcie w liczbę w karcie „Kondycja sieci” (np. „3 Źle”) pokazuje tylko węzły z tą oceną; każda zakładka pamięta swój filtr osobno, a ponowne kliknięcie go zdejmuje.
- **Widżet na pulpit Androida "Local Stats"** — pokazuje na żywo CPU/Flash/PSRAM hosta, z zachowaniem wartości między restartami aplikacji.
- Lista węzłów z sortowaniem, przypinaniem ulubionych na górze, ukrywaniem pustych wpisów i wyszukiwarką; szczegóły każdej metryki jako wykres w oknie 1 h / 24 h / 2 dni / 7 dni / 2 tygodnie / 30 dni / wszystko.
- **Ekran "Podsumowanie"** — karty z rankingami top-3: najcichsze węzły, najlepszy sygnał, najwięcej wysłanych pozycji, fizycznie najbliższe węzły, najwięcej danych telemetrii, najwięcej wiadomości (tydzień/dziś) i inne — wszystkie poprawnie wykluczają lokalnie podłączone urządzenie z rankingów, żeby nie zaburzało wyników.
- Architektura danych: wszystko dekodowane na żywo z istniejącego logu zdarzeń mesh przy każdym odczycie ekranu — żadne dane nie są duplikowane w osobnej tabeli, więc statystyki są zawsze aktualne i nie zajmują dodatkowego miejsca w bazie.

## Diagnostyka na żądanie (OnDemand)

Osobny ekran dostępny z ekranu szczegółów węzła (Administracja → "Diagnostyka na żądanie"), niezależny od zdalnego sterowania GPIO. Pozwala odpytać dowolny węzeł w zasięgu o bieżące statystyki na żądanie, zamiast czekać na okresowe rozgłoszenia telemetrii. Od MT_SW_FIRMWARE v3 jest też zapytanie „Statystyki sieci LAN” (adres IP węzła w Wi-Fi lub Ethernet, UDP w sieci lokalnej, MQTT i połączenie z brokerem).

- **11 typów zapytań**: statystyki węzła (bateria, czas pracy, CPU/heap/flash/PSRAM, liczniki floodu i nexthop, blokady limitem hopów), ping (RSSI/SNR), lista węzłów online, historia błędów routingu, liczniki użycia portów, aktywność eteru, log ostatnich wymian pakietów, historia średniego czasu odbioru, historia liczby odebranych pakietów, wersja MT_SW_FIRMWARE oraz (od v3) statystyki sieci LAN.
- Odpowiedzi przychodzą na dedykowanym porcie protokołu (354) i są dekodowane na żywo z istniejącego logu zdarzeń mesh — ten sam wzorzec danych co ekran "Zdrowie sieci", nic nie jest dodatkowo zapisywane.
- **Wymaga customowego firmware z modułem OnDemand** — protokół zdefiniowany we własnym module `ondemand.proto` dołączonym bezpośrednio do aplikacji (wcześniej żył w osobnym forku protobufów, [MT_SW_PROTOBUFS](https://github.com/MT-SW/MT_SW_PROTOBUFS)); na starszym lub oficjalnym firmware przyciski wysyłają zapytanie, ale węzeł na nie nie odpowiada.
- **Pochodzenie funkcji** — zaadaptowana z historycznego forka firmware (`musznik/firmware`, gałąź `trunk-io/update-trunk`).

## Sniffer

- **Stan snifera po ponownym połączeniu** — po każdym połączeniu z radiem stan jest odczytywany od nowa: aplikacja ignoruje stare odpowiedzi z poprzedniego połączenia i dopytuje radio kilka razy, aż odpowie.
- **Sniffer „Radio” pamięta ramki po wyłączeniu radia** (znikają dopiero po kliknięciu kosza) oraz ma opcję „Ukryj ramki własnego węzła” w ustawieniach.
- **Wybór „Radio” w snifferze tylko po potwierdzeniu przez radio** — zapamiętany wybór jest wierzony dopiero, gdy podłączone radio potwierdzi w tym połączeniu, że sniffer działa; po resecie radia, zmianie urządzenia lub przy firmware bez snifera panel od razu się wyłącza.

Tryb pokazujący ruch w eterze, który normalnie by zniknął — wszystkie pakiety usłyszane przez węzeł, łącznie z ruchem broadcastowym (wiadomości na kanałach, telemetria), są przekazywane surowo do telefonu zamiast po prostu odrzucane. Aplikacja ma dwa źródła snifera — **radiowy** (LoRa) i **MQTT** (ruch na skonfigurowanym brokerze) — pokazywane na jednym, wspólnym ekranie logu.

- **Jeden wspólny ekran "Sniffer" w Ustawienia → Advanced** zamiast dwóch osobnych — z menu ustawień (ikona koła zębatego) wybiera się aktywne źródło: Wyłączony / Radio / MQTT, tylko jedno naraz. Każde włączenie pyta osobno o potwierdzenie: Radio ostrzega, że może opóźniać lub gubić część wiadomości czatu bądź telemetrii (dzielą tę samą kolejkę transmisji do telefonu); MQTT ostrzega, że otwiera własne połączenie z brokerem i przerwie na czas swojego działania "Proxy MQTT na tym telefonie", bo aplikacja obsługuje tylko jedno aktywne połączenie MQTT naraz.
- **Log zostaje na ekranie po wyłączeniu snifera** — znika dopiero po ręcznym kliknięciu ikony kosza albo przy realnej zmianie aktywnego źródła (Radio↔MQTT), co czyści widok i zaczyna zbierać od nowa.
- **Naprawiony log snifera pokazujący stare wpisy mimo wyłączenia** — log filtrował się tylko wizualnie (znacznik czasu ostatniego wyczyszczenia), ale samo zapytanie do bazy nie miało żadnego ograniczenia czasowego i czytało całą, współdzieloną tabelę logów aplikacji (do 5000 wpisów, nie tylko ze snifera) — stąd wrażenie, że po włączeniu radia pokazują się logi sprzed dnia mimo wyłączonego snifera. Teraz zapytanie jest związane z tym samym znacznikiem co widok (ustawianym automatycznie przy pierwszym włączeniu źródła, jeśli nikt wcześniej nie kliknął kosza), więc log pokazuje wyłącznie to, co sniffer faktycznie zebrał od ostatniego uruchomienia/wyczyszczenia — nic więcej, i mniej pracy przy dekodowaniu przy każdym odświeżeniu.
- **Licznik zapełnienia bufora w pasku górnym** (np. „1530/5000") — pokazuje, ile pakietów jest już w buforze na żywo względem limitu (patrz „Gdy bufor jest pełny" w ustawieniach snifera); widoczny tylko przy aktywnym źródle Radio/MQTT, nie przy przeglądaniu wczytanego pliku.
- **Grupowanie duplikatów** — ten sam pakiet usłyszany więcej niż raz (przez kilka bramek MQTT albo przekazany przez różne węzły pośredniczące w sieci radiowej) pokazuje się jako jeden wiersz z pełną listą źródeł ("Widziane przez bramki: ..." / "Przekazane przez: ..."), zamiast osobnego wpisu dla każdej kopii. Włącznik w ustawieniach snifera.
- **Kopiowanie pakietu w Snifferze obejmuje teraz wszystkie odebrane kopie, nie tylko jedną** — po kliknięciu ikony kopiowania na zgrupowanej karcie do schowka trafia treść każdej odebranej kopii danego pakietu (od najstarszej), oddzielonych nagłówkami "--- Copy X/N ---", zamiast tylko tej jednej wybranej do wyświetlenia — przydatne przy diagnozowaniu rozbieżności między kopiami tego samego pakietu.
- **Poprawiony wybór "reprezentanta" przy grupowaniu duplikatów** — aplikacja wcześniej pokazywała kopię z najdłuższą zdekodowaną treścią, zakładając że dłuższa lista skoków w trasie traceroute oznacza pełniejszy obraz; w praktyce jest odwrotnie — routing zalewowy (flooding) w sieci mesh pozwala kilku węzłom osobno usłyszeć i dalej retransmitować tę samą, wciąż wędrującą odpowiedź, doklejając siebie do trasy, mimo że pakiet dotarł do celu krótszą drogą już wcześniej; taka dłuższa kopia jest więc bardziej zaśmiecona nadmiarowymi skokami, nie bardziej kompletna. Aplikacja wybiera teraz najkrótszą poprawnie zdekodowaną kopię.
- **Automatyczne przewijanie i próba deszyfrowania jako osobne przełączniki** w ustawieniach snifera — pierwszy decyduje, czy lista ma skakać do najnowszego pakietu; drugi, czy zaszyfrowana zawartość ma być automatycznie odkodowywana znanymi kluczami kanałów aplikacji, czy pokazywana jako surowy hex.
- **Zapis i wczytywanie logu** — ikona zapisu w pasku górnym eksportuje aktualnie wyświetlany log do pliku (txt/JSON/CSV do wyboru w ustawieniach), a z menu ustawień można wczytać wcześniej zapisany log JSON z powrotem do podglądu (np. do analizy offline albo przesłania komuś innemu).
- **Ekran logu pokazuje na żywo** nadawcę/odbiorcę (z krótką nazwą węzła obok numeru ID, gdy jest znana), kanał, liczbę przeskoków, RSSI/SNR i port pakietu (dla MQTT dodatkowo temat na brokerze). Zawartość pakietu dekoduje się dopiero po kliknięciu w niego — tym samym mechanizmem co Panel Debugowania (trasa traceroute z nazwami węzłów, pozycja, telemetria, NodeInfo itd., a dla nieznanych/zaszyfrowanych danych surowy hex jako fallback). Kliknięty pakiet można skopiować do schowka (z tą samą redakcją danych wrażliwych co Panel Debugowania); znacznik czasu pokazuje sekundy.
- **Pakiety, których węzeł nie potrafił rozszyfrować (bo telefon nie zna klucza danego kanału), są widoczne w logu** — wcześniej takie pakiety były po cichu pomijane jeszcze przed zapisem do bazy, zamiast trafiać na listę z surowym hexem jak reszta nieznanych danych; poprawka dotyczy też ogólnego Panelu Debugowania, bo korzysta z tego samego logu.
- **Log radiowy pokazuje kompletny, nieprzefiltrowany ruch** — łącznie z pakietami, które sam wysyłasz, i odpowiedziami adresowanymi do Twojego węzła, nie tylko podsłuchany ruch obcy i broadcastowy. Dzięki temu pełna para żądanie/odpowiedź — np. traceroute z rozwiązaną trasą — jest widoczna w jednym miejscu.
- **Podsłuchane odpowiedzi traceroute adresowane do innych węzłów nie są już mylnie pokazywane jako wynik własnego zapytania o trasę.**
- **Naprawione podwójne wpisy przy własnym traceroute** — aplikacja filtruje duplikaty po ID pakietu.
- **Naprawiona trasa powrotna podsłuchanego traceroute (brak SNR i o jeden skok za długo)** — aplikacja decydowała, czy doliczyć węzły początkowy/końcowy do trasy powrotnej, patrząc na wersję firmware nadawcy (pola `hop_start`/bitfield); te pola bywają ustawione niekonsekwentnie, zwłaszcza w pakietach sniffowanych przez MQTT z innych węzłów, więc aplikacja czasem doliczała końce trasy, mimo że dane SNR wcale nie miały odpowiadającej im liczby wpisów — stąd trasa wygląda o jeden skok dłużej niż w rzeczywistości, a na powrocie brak sygnału mimo że pakiet go zawierał. Aplikacja rozpoznaje to teraz wyłącznie po samej długości listy SNR (musi być dokładnie o jeden dłuższa niż lista węzłów pośrednich), więc trasa i sygnał odpowiadają temu, co faktycznie jest w pakiecie.
- **Sniffer radiowy działa wyłącznie lokalnie** — pokazuje tylko to, co fizycznie usłyszy radiem węzeł aktualnie podłączony do telefonu; sniffer MQTT słyszy tyle, ile publikuje broker, niezależnie od tego, który węzeł go zasila.
- **Naprawione migotanie odszyfrowanej treści z powrotem na "Zaszyfrowany"** — przy grupowaniu duplikatów tego samego pakietu aplikacja zawsze wybierała kopię najnowszą wg czasu odbioru, nawet jeśli akurat ta konkretna kopia nie dała się rozszyfrować; wcześniej pokazana treść potrafiła więc na chwilę zniknąć. Teraz preferowana jest najnowsza kopia, która faktycznie się rozszyfrowała.
- **Naprawiony wybór kanału przy deszyfrowaniu w Snifferze** — aplikacja próbowała znanych kluczy kanałów w kolejności ich konfiguracji w aplikacji, zamiast najpierw sprawdzić kanał, którego hash faktycznie pasuje do pakietu (to samo pole, które wykorzystuje firmware); przy skonfigurowanym więcej niż jednym kanale mogło się zdarzyć, że inny, niewłaściwy klucz "przypadkiem" rozszyfrowywał bajty na wyglądającą sensownie, ale całkowicie błędną treść (np. zmyśloną trasę traceroute), zanim aplikacja w ogóle doszła do właściwego, posiadanego klucza. Teraz najpierw próbowany jest kanał, którego hash zgadza się z pakietem.
- **Naprawiona błędna kategoria "Nieznany" dla pakietów odszyfrowanych po stronie aplikacji** — numer portu (decydujący o etykiecie "Trasa"/"Telemetria"/itd.) był odczytywany wyłącznie z pakietu już rozszyfrowanego przez firmware; dla pakietów, które aplikacja musiała sama rozszyfrować znanym kluczem kanału (typowe dla trybu Sniffer), pole to zawsze zostawało puste mimo poprawnie zdekodowanej treści — aplikacja pokazywała więc "Nieznany" zamiast prawdziwej kategorii pakietu.
- **Telemetria zasilania (Power Metrics) i statystyki węzła (Local Stats) widoczne od razu na widoku ogólnym** — te dwa warianty ramki telemetrii wcześniej nie miały żadnego podsumowania na liście i trzeba było kliknąć w pakiet, żeby cokolwiek zobaczyć; teraz widok ogólny pokazuje od razu napięcie/prąd na każdym kanale zasilania oraz uptime, liczbę węzłów online, pakiety TX/RX i zajętość pamięci.
- **Sniffer MQTT działa teraz też na desktopie** — wersja desktopowa miała podstawioną atrapę zamiast prawdziwego połączenia MQTT, więc mimo włączonego MQTT na węźle sniffer nigdy nawet nie próbował się połączyć i wisiał na statusie "Nieaktywny"; desktop korzysta teraz z tej samej implementacji co Android i łączy się bezpośrednio z komputera z brokerem skonfigurowanym w Ustawienia radia → MQTT, niezależnie od telefonu.
- **Naprawione wykrywanie stanu snifera radiowego po (re)połączeniu z tym samym węzłem** — aplikacja pytała węzeł o aktualny stan snifera tylko wtedy, gdy zmienił się numer podłączonego węzła, więc przy zwykłym ponownym połączeniu z tym samym urządzeniem (np. po jego resecie) zapytanie nigdy nie wychodziło od nowa; do tego pierwsze zapytanie bywało wysyłane, zanim transport był w ogóle gotowy przyjąć pakiety, więc było po cichu odrzucane i nigdy nie powtórzone. W efekcie ekran mógł pokazywać stan zapamiętany z poprzedniej sesji aplikacji, a nie faktyczny stan snifera na urządzeniu po resecie. Zapytanie wysyła się teraz przy każdym realnym połączeniu, z kilkoma ponowieniami w razie chwilowego odrzucenia przez kolejkę.
- **Wymaga customowego firmware z modułem snifera radiowego** — sterowanie snifera radiowego przeniesiono na protokół OnDemand (port 354): aplikacja po połączeniu pyta węzeł o stan snifera i czeka na odpowiedź; firmware, które nie obsługuje tego zapytania, po prostu nigdy nie odpowiada, a aplikacja wyszarza przełącznik po przekroczeniu limitu czasu, zamiast czekać w nieskończoność. Jeśli mimo to spróbujesz aktywnie włączyć Radio (np. zanim aplikacja zdąży wykryć brak wsparcia), a urządzenie nie odpowie na czas, wybór cofa się na "Wyłączony" i pojawia się komunikat o nieudanym włączeniu, zamiast zostawiać przełącznik w mylącym, pozornie aktywnym stanie. Sniffer MQTT nie wymaga customowego firmware, tylko skonfigurowanego brokera.
- **Pochodzenie funkcji** — sniffer radiowy zaadaptowany z historycznego forka firmware (`musznik/firmware`, gałąź `trunk-io/update-trunk`).

## Komunikator 

- **Zdjęcia w czacie przez link** — aplikacja nie wysyła surowych bajtów zdjęcia przez LoRa (za mała przepustowość), tylko uploaduje je anonimowo na zewnętrzny serwer i wysyła sam link jako wiadomość tekstową; odbiorca widzi automatyczny podgląd. Przed wysyłką pojawia się dialog ostrzegający, że serwer hostingu jest publiczny.
- **Zapis zdjęcia z podglądu na cały ekran** — po otwarciu zdjęcia z czatu na cały ekran pojawia się ikona zapisu, która pobiera oryginalny plik i zapisuje go na urządzeniu przez systemowe okno zapisu (tak jak przy eksporcie logów).
- **Podgląd obrazków wklejonych jako link** — sterowany osobnym przełącznikiem w Ustawienia → Prywatność (domyślnie wyłączone), dostępny zarówno na Androidzie, jak i w wersji desktopowej.
- **Desktop: Enter = nowa linijka, Ctrl+Enter = wyślij** — zamiast wymuszonego wysyłania samym Enterem, zachowanie typowe dla komunikatorów na komputerze; na telefonie wysyłanie zostaje osobnym przyciskiem obok pola tekstowego.
- **Domyślne szablony w Szybkim Czacie (Quick Chat)** — aplikacja wcześniej startowała z pustą listą szablonów wiadomości; teraz przy pierwszym uruchomieniu automatycznie wypełnia ją zestawem własnych komend sieciowych (np. `scyzoryk pomoc`, `scyzoryk test`, `scyzoryk range`, `scyzoryk pogoda`, `scyzoryk info`, `scyzoryk aktualnosci`).
- **Długie wiadomości dzielone na części i składane na bieżąco** — tekst, który nie mieści się w jednym pakiecie, jest dzielony po słowach na kilka pakietów, a każdy dostaje na początku widoczny znacznik w rodzaju `[k9 2/4] ` (dwuznakowy identyfikator grupy, numer części i liczba części). Odbiorca z tym forkiem widzi jedną, złożoną wiadomość z informacją, ile części już dotarło; po 3 minutach bez brakujących części aplikacja przestaje czekać i pokazuje to, co przyszło. Inni klienci widzą kolejne części jako osobne wiadomości ze znacznikiem. Podgląd na liście kontaktów i status wysyłania/odbierania uwzględniają kierunek.
- **Wyciszanie urządzenia na kanale** — przytrzymaj wiadomość, otwórz „Więcej działań” i wybierz „Wycisz wiadomości od tego urządzenia na tym kanale”. Wiadomości nadal się zapisują; wyłączone są tylko powiadomienia i dźwięk, tylko na tym jednym kanale, a przy nazwie pojawia się mała ikona głośnika. Wyciszenie przetrwa restart i można je cofnąć tym samym menu.
- **Jednolite czasy wyciszenia** — wszędzie (rozmowy prywatne, kanały, urządzenie na kanale) te same: 1 godzina, 24 godziny, 2 dni, 1 tydzień, 2 tygodnie, 1 miesiąc, na zawsze.
- **Ikona (i) na liście rozmów** — opisuje przytrzymanie, wyciszanie i klikalne etykiety dostarczenia (ile urządzeń przekazało wiadomość i które; ten szczegół jest tylko w tej aplikacji).

## Jakość sygnału i korekta LNA

- **Korekta wzmocnienia LNA** — w Ustawienia → LoRa jest pole „Wzmocnienie LNA (dB)” dla własnego urządzenia. Wyświetlany poziom szumu i RSSI są pomniejszane o tę wartość (np. 20 dB: −98 dBm pokaże się jako −118 dBm); korekta dotyczy też RSSI wszystkich pakietów odbieranych przez to urządzenie. Wartość jest pamiętana na telefonie osobno dla każdego urządzenia, także po restarcie.
- **Korekta szumu obcych węzłów** — w szczegółach węzła jest własne pole wzmocnienia LNA, które koryguje wyłącznie poziom szumu zgłaszany przez ten węzeł. RSSI pakietów od innych urządzeń jest korygowane wzmocnieniem własnego urządzenia.
- **Tylko przy wyświetlaniu** — korekta jest liczona w momencie pokazywania, więc obejmuje też historię, wykresy i tabelę w „Jakości sygnału”; surowe dane w bazie zostają bez zmian. Ocena jakości używa tych samych wartości po korekcie, które są wyświetlane.
- **Ocena jakości sygnału (SNR)** — jak w oryginale: względem limitu SNR trybu modemu (dobry: powyżej limitu, wystarczający: do 5,5 dB poniżej, słaby: do 7,5 dB poniżej, reszta: brak); RSSI (zapas nad poziomem szumu) może tylko obniżyć ocenę. Tryby Narrow mają stałe progi −3 / −7 / −12 dB, a tryby Lite −5 / −10 / −15 dB.
- **Kolory jak w statusach połączenia** — dobry = złoty, wystarczający = czerwony, słaby = fioletowy, brak = biały. Te same kolory mają wyróżnienia SNR w logach sąsiadów i traceroute oraz ekran pomocy.
- **Progi w opisie zależne od presetu** — ekran pomocy pokazuje rzeczywiste progi SNR dla aktualnie wybranego presetu modemu (zmieniają się razem z nim) oraz progi RSSI wspólne dla wszystkich presetów (−115 / −120 / −126 dBm). SNR i RSSI mają kolor zależny od własnej wartości (RSSI po korekcie LNA), a ikona z opisem to ocena łączna.
- **Korekcja LNA obcych węzłów tylko w szczegółach węzła** — pole wzmocnienia jest wyłącznie w panelu jakości sygnału węzła; ekran Zdrowie sieci już go nie ma, ale automatycznie używa ustawionej tam korekcji (szum i RSSI).
- **Logi urządzenia w panelu debug** — trzecia karta „Logi urządzenia” pokazuje na żywo logi wysyłane przez radio (te same, co na porcie szeregowym), z wyszukiwaniem, kolorami poziomów i eksportem. Wymaga włączenia „Logi debugowania” w ustawieniach zabezpieczeń urządzenia. Przez Wi-Fi i USB logi docierają tylko z firmware MT_SW.
- **Czas z ramki w snifferze** — karty pozycji i telemetrii pokazują czas zapisany przez nadawcę w samej ramce; czas niemożliwy (sprzed 2020 r. lub o ponad dobę w przyszłości) jest oznaczony jako błędny.
- **Wymuś zatrzymanie aplikacji** — przycisk w ekranie Połączenia (z potwierdzeniem) rozłącza urządzenie, zatrzymuje usługę w tle i zamyka cały proces aplikacji, tak jak „Wymuś zatrzymanie” w ustawieniach systemu.
- **Statusy wiadomości** — dostarczenie do sieci na czacie i potwierdzenie odbioru na priv są złote; na priv samo „dostarczono do sieci” (bez potwierdzenia odbiorcy) jest czerwone; błąd wysyłania jest fioletowy. Tarcza podpisanej wiadomości jest złota.
- **Sygnał WiFi samego urządzenia** — gdy firmware wysyła pola WiFi, „Jakość sygnału” pokazuje na wykresie osobną linię WiFi RSSI, a w liście karty z siłą sygnału, liczbą zerwań łącza od startu i powodem ostatniego zerwania (np. „utracono punkt dostępowy (200)”, „nie znaleziono sieci (201)”); brak siły sygnału oznacza, że WiFi jest właśnie rozłączone. „Zdrowie sieci” (zakładka Sygnał, szczegóły węzła) ma wykresy „WiFi RSSI” i „Zerwania WiFi”, a „Diagnostyka na żądanie” te same wartości w statystykach węzła. Procesor i pamięć zostają w statystykach hosta.

## Bezpieczeństwo

- **Warunki korzystania i zgoda na dane** — przy pierwszym uruchomieniu (po instalacji, po aktualizacji i po wyczyszczeniu danych) pojawia się okno z warunkami: dane węzłów i wiadomości mogą być publicznie widoczne w Internecie, autorzy ich nie zbierają i nie odpowiadają za ich użycie. „Zgadzam się” odblokowuje się po przewinięciu tekstu do końca i 10 sekundach; „Nie zgadzam się” zamyka aplikację. Datę zgody i przycisk „Wyczyść wszystkie dane aplikacji” znajdziesz w „O aplikacji”.
- **Kopia danych aplikacji** — jeden plik z danymi radia, ustawieniami i wszystkim, co trzymasz w aplikacji: wędrówki ze zdjęciami, zapamiętane wyniki planera, historię urządzeń, zapisane obszary propagacji, zaimportowane warstwy mapy oraz rozmowy i pamięć asystenta (Ustawienia → Kopia zapasowa i przywracanie).
- **Kopia kluczy także na desktopie** — w Ustawieniach → Zabezpieczenia są przyciski „Kopia kluczy”, „Przywróć klucze” i „Usuń kopię kluczy” (tak jak na telefonie); kopia trafia do szyfrowanego magazynu aplikacji.

- **Wybór koloru węzła przy generowaniu klucza** — na ekranie Zabezpieczenia, obok pola klucza prywatnego, dostępny jest wybór koloru z palety; aplikacja miele losowe klucze X25519 lokalnie na telefonie (kilka równoległych wątków, z suwakiem tolerancji dopasowania) aż trafi kolor węzła zbliżony do wybranego. Ponieważ tolerancja dopuszcza pewien rozrzut, aplikacja pokazuje obok siebie wybrany kolor i faktyczny wynik przed wpisaniem klucza — można go zaakceptować albo szukać dalej; klucz trafia do pola dopiero po potwierdzeniu, bez automatycznego zapisu. Wymaga customowego firmware wyprowadzającego numer węzła z klucza publicznego (od wersji 2.8) — na starszym firmware przycisk potwierdzenia jest wyszarzony i pokazuje komunikat o wymaganej aktualizacji zamiast mielić klucz, który i tak nie dałby oczekiwanego koloru po połączeniu z urządzeniem.

## Branding i personalizacja

- **Przyciski po lewej (dla leworęcznych)** — Funkcje MT_SW → Wygląd. Domyślnie przyciski są po prawej; po włączeniu na lewą stronę przechodzą przyciski w oknach i na kartach, pływające przyciski, krzyżyki zamykania, przełączniki i pola zaznaczania (tekst jest wtedy po prawej), przyciski i ikony w wierszach list oraz liczniki „−/+”, na wszystkich wersjach. Na mapie przyciski przybliżania, strzałki i informacja o mapie przechodzą na lewo, a to, co było po lewej, na prawo. Rzeczy wyśrodkowane (także pasek u góry mapy) zostają na miejscu. Ustawienie jest w kopii ustawień.
- **Ciemna mapa** — przy ciemnym motywie domyślna mapa jest ciemna, dopóki nie wybierzesz innej z listy („OpenStreetMap – ciemna” też tam jest).
- **Szybki powrót na mapę (iPhone i iPad)** — po pierwszym otwarciu mapa zostaje w pamięci (bez rysowania w tle) i wraca bez czekania; przy braku pamięci telefonu jest zwalniana.
- **Spokojny napis „Nowe wiadomości poniżej”** — wjeżdża razem z wiadomością, zostaje chwilę po przeczytaniu i powoli zanika.
- **Listy wyboru rozwijają się spod przycisku (wszystkie wersje)** — Lista ma szerokość przycisku i wysuwa się spod niego wolniej, tak że widać rozwijanie; przy zamykaniu zwija się z powrotem. Gdy tekst się nie mieści, lista płynnie rozszerza się z szerokości przycisku. Długie listy się przewijają i nie wychodzą poza ekran.
- **Spokojne przewijanie list (wszystkie wersje):** Ponowne naciśnięcie zakładki węzłów lub wiadomości przewija listę na górę jednym płynnym ruchem, bez przeskoków; im dalej od góry, tym trochę dłużej, z wyraźnym hamowaniem na końcu. Machnięcie palcem w dół ma ograniczoną prędkość. Szybkość ustawisz suwakiem „Szybkość przewijania list” w Funkcje MT_SW → Wygląd.
- Własny `applicationId`, dzięki czemu aplikacja instaluje się obok oryginalnej aplikacji bez konfliktu (osobne dane, można mieć obie naraz).
- **Pełny rebranding wizualny** — aplikacja i wersja desktopowa mają teraz własną tożsamość: nazwa MT_SW_APP wszędzie w interfejsie i powiadomieniach, autorska ikona (kontur województwa świętokrzyskiego + wordmark "MT_SW", w miejsce wcześniejszego tymczasowego oznaczenia "MS+"), oraz własna paleta kolorów (złoto/granat zamiast domyślnego zielonego brandingu oryginału) zastosowana w ikonie połączenia, tarczy podpisanego węzła i czasie ostatniego kontaktu w aplikacji.
- **Ujednolicona kolorystyka wskaźników bezpieczeństwa węzła** — złoty (kolor brandingu aplikacji) dla każdego stanu oznaczającego zaufanie: własne urządzenie, ręcznie zweryfikowany kontakt, podpisany węzeł (firmware 2.8+) i klucz publiczny na starszym firmware; czerwony (ten sam co ikona rozłączonego urządzenia) dla niezgodności klucza; niebieski dla węzła, od którego nie dotarły jeszcze dane (NodeInfo); fioletowy dla świadomego braku klucza publicznego na starszym firmware.
- Osobna ikona w zasobniku systemowym (tray) wersji desktopowej, spójna z resztą brandingu.
- **Ekran "O aplikacji"** wskazuje na repozytorium tego forka (nie oryginalnego projektu) i pokazuje jawny disclaimer "nieoficjalny fork, niezwiązany z Meshtastic LLC" — zgodnie z licencją GPL-3.0 i polityką znaku towarowego Meshtastic LLC.
- **Naprawiony zbyt ostry dźwięk powiadomień Alert (SOS)** — kanał alertów miał własny, dedykowany plik dźwiękowy odtwarzany w trybie alarmowym; aplikacja używa teraz domyślnego dźwięku systemowego, tak jak pozostałe kanały powiadomień.
- **Kolorowa ikona statusu połączenia z urządzeniem** — złoty gdy połączony, biały podczas łączenia/ponownego łączenia, czerwony gdy rozłączony, fioletowy gdy urządzenie śpi; dodatkowo krótki błysk samej ikony i poświaty na zielono przy nadawaniu danych i na niebiesko przy odbiorze.
- Wersja desktopowa ma tę samą nazwę co aplikacja mobilna (zamiast nazwy z oryginału), z uzupełnioną sekcją Prywatności w ustawieniach (wcześniej niedostępną na desktopie mimo że logika już istniała).
- Rozpoznawanie niestandardowej edycji firmware używanej w sieci Świętokrzyskiej — aplikacja pokazuje czytelną nazwę zamiast surowej wartości technicznej.
- Wygenerowany plik tłumaczeń PL uzupełniający ok. 1000 wcześniej brakujących stringów (aplikacja była przetłumaczona na polski w ok. 43%).

## Etykiety, tryb przezroczysty, kłódka klucza kanału (v6)

- Druk etykiet z kodem QR na Niimbot D110 i B1: Android, komputer, iPhone/iPad (w oryginale tylko Android).
- Ostrzeżenie o trybie przezroczystym i wstrzymanie wysyłania.
- Czerwona otwarta kłódka przy odpowiedzi zaszyfrowanej kluczem kanału.

## Łączność Bluetooth

- **Naprawiona zawodność ponownego łączenia z już sparowanym urządzeniem** — na części telefonów (potwierdzone na Xiaomi/MIUI) aplikacja potrafiła nie połączyć się ponownie z węzłem po tym, jak ten na chwilę zniknął z zasięgu lub się wyłączył, mimo że urządzenie pozostawało sparowane; jedynym działającym obejściem było ręczne odparowanie i sparowanie od nowa. Naprawione poprzez: odświeżanie cache usług GATT przy każdym połączeniu (a nie tylko reaktywnie, po wykryciu problemu), samodzielną negocjację MTU z automatycznym ponowieniem próby zamiast pojedynczej próby wystrzelonej natychmiast po odkryciu usług, oraz dodatkowe mechanizmy wykrywania i odzyskiwania połączenia działające również wtedy, gdy ręczne przerwanie i ponowienie łączenia zerowałoby licznik nieudanych prób.
- **Naprawione niewykrywanie węzła po Bluetooth na desktopie (Windows)** — aplikacja skanowała bez końca, nie znajdując żadnego urządzenia, mimo że telefon widział ten sam węzeł bez problemu. Przyczyna: aktualizacja biblioteki Kable (0.44.3 → 0.45.0) przyniosła nowszą wersję Rustowego `btleplug`, która na Windowsie/WinRT bezwarunkowo włącza `SetAllowExtendedAdvertisements`, co u części adapterów BT czyni je całkowicie niewidocznymi dla skanowania (potwierdzony błąd w upstreamie btleplug). Naprawione przez przypięcie Kable z powrotem do 0.44.3. Od 28.11.2026 jest Kable 0.46.1 z nowszym `btleplug`; skanowanie na Windows jest jeszcze do sprawdzenia.
- **Lista ostatnio używanych urządzeń sieciowych (WiFi/TCP) pamięta do 20 wpisów** zamiast 3. Lista Bluetooth nie miała limitu — pokazuje wszystkie urządzenia sparowane w systemie.

## Mesh Link Planer

Natywny **Mesh Link Planer** (symulacja zasięgu radiowego, dostępny we wszystkich wersjach) zastępuje dawny zewnętrzny Site Planner — działa w całości w aplikacji, bez przeglądarki i bez serwera.

- **Dwa niezależne punkty A i B** — każdy można ustawić z listy węzłów, kliknięciem w mapę, wpisanymi współrzędnymi albo z podłączonej stacji.
- **Teren z modelu DEM Mapterhorn** — wysokość terenu pod punktem jest ustalana automatycznie albo wpisywana ręcznie.
- **Parametry osobno dla każdej strony** — moc nadawania, zysk anteny, wysokość zawieszenia anteny i tłumienie feedera (ręcznie w dB albo dokładnym kreatorem: złącza 0–8 oraz odcinki kabla z bazy opartej na kartach katalogowych — RG174 … LMR-600, Ecoflex, Aircell, kable semi-rigid; złącza od U.FL do 7/16).
- **Pasma** — wszystkie pasma amatorskie od 169 MHz do 2,4 GHz oraz dowolna częstotliwość 20 MHz–20 GHz.
- **Model ITM / Longley-Rice** (port NTIA ITM na Kotlin), krzywizna Ziemi ze współczynnikiem k, pierwsza strefa Fresnela oraz wykres przekroju terenu.
- **Bilans łącza** — czułość odbiornika wyliczana z szerokości pasma, SF i współczynnika szumów (obsługiwane presety Narrow/Lite).
- **Namiary i kąty anten** — azymuty (względem północy rzeczywistej) oraz kąty elewacji anten w obu kierunkach.
- **Porównanie predykcji z ostatnim pomiarem** SNR/RSSI (z korektą LNA).
- **Widoczność na pierwszy rzut oka** — nad wynikiem łącza jest ocena: widoczność czysta, strefa Fresnela częściowo zasłonięta albo teren zasłania; przeszkody są zaznaczone na wykresie. Router i przekaźnik dostają maszt 25 m, stacja bazowa 10 m, pozostałe węzły 2 m (wysokość wpisana przez Ciebie zostaje). Żadnego punktu planer nie wybiera sam — także po wejściu ze szczegółów węzła wybierasz A i B ręcznie. Teren pobrany do liczenia łącza zostaje na urządzeniu, a zapisany teren działa bez internetu w całym swoim obszarze, także po przesunięciu. Bez danych terenu planer i tak liczy odległość, kierunki, straty w otwartej przestrzeni, zapas bez przeszkód, strefę Fresnela i wypukłość Ziemi i pisze, czego brakuje; z terenem zapisanym wcześniej (Panorama terenu → Zapisz teren) daje pełny wynik, przy dalekich trasach mniej dokładny.
- **Opcjonalne warunki propagacji z pogody na żywo** (Open-Meteo) — współczynnik k, refrakcja, wskaźnik ducting; bez sieci używane jest k=4/3.
- **Zasięg dookólny wzdłuż promieni** oraz presety zabudowy/roślinności (clutter).
- **Opcjonalne dokładne odwzorowanie terenu (OpenStreetMap)** — pole wyboru „Dokładne odwzorowanie terenu"; planer pobiera prawdziwe budynki i lasy z OpenStreetMap (Overpass API) i podnosi o ich wysokość teren na trasie (oraz w obliczeniach zasięgu w promieniu wybieranym z menu: 5 / 10 / 15 / 30 / 50 / 100 km od środka, domyślnie 30 km). Domyślnie wyłączone — wtedy działa dotychczasowy wybór przeszkód (preset). Opcja zwiększa dokładność, ale wymaga internetu, mocniej obciąża urządzenie i wydłuża czas obliczeń; zasięg powyżej 10 km jest pobierany kawałkami (z paskiem postępu, przy zajętym serwerze z cierpliwym czekaniem i z zapasowymi serwerami Overpass), więc działa także dla 100 km, choć może potrwać kilka minut; w razie błędu pobierania albo zbyt dużej ilości danych planer pokazuje komunikat z przyczyną (np. przeciążony serwer, brak internetu) i wraca do presetu. Wysokości budynków pochodzą z tagów `height` / `building:levels` (3 m na kondygnację plus dach), a lasów i budynków bez danych — z ustawianych wartości domyślnych.
- **Eksport** do PDF, CSV, KML, GeoJSON i PNG; wszędzie dostępne okna informacyjne „i".
- **Najlepsze miejsce na węzeł** — aplikacja wskazuje miejsca o największym zasięgu (do wyboru 1, 3, 5 lub 8) jako ponumerowane pinezki na mapie z listą, o ile lepiej niż teraz: wokół wybranego punktu albo Twojej lokalizacji (do 20 km) oraz przy węźle z przycisku w jego szczegółach (100 m–1 km). Wejście także z „Funkcje MT_SW”. Bierze pod uwagę sam teren.
- **Domyślne ustawienia i warstwy** — domyślnie preset Narrow Fast i częstotliwość 869,44165 MHz; wybór pasma lub zmiana presetu ustawia odpowiednią częstotliwość i szerokość kanału (2,4 GHz jako szeroki LoRa, pierwszy slot dla 433 i 470 MHz). Zasięg jest rysowany jako gęsty raster z płynną skalą kolorów (styl MeshMap Planner) i suwakiem krycia; menu warstw ma listę u góry z przewijaniem, licznik na ikonie i limit 9 warstw, a warstwy zasięgu nie są zapamiętywane po restarcie. Nagłówek: „Mesh Link Planer (by MT_SW)”.

## Wersja w przeglądarce

- Te same funkcje w przeglądarce; USB i Bluetooth działają w Chrome, Edge i Operze, tylko przez https albo na localhost.
- Bluetooth w przeglądarce: nieudane łączenie, odczyt i zapis są ponawiane (pomaga przy słabszych kartach Bluetooth). Parowanie i wielkość paczek ustala sam system.
- W przeglądarce kopia kluczy urządzenia i zapamiętywanie haseł blokady nie są dostępne ze względów bezpieczeństwa; aplikacja mówi o tym w tych miejscach.
- Obejrzane kawałki mapy i terenu działają bez internetu (bez pobierania całego obszaru na zapas). Warstwy KML, KMZ i GeoJSON zostają po odświeżeniu strony.
- Także w przeglądarce: syrena SOS, kilka zdjęć i zdjęcie z kamerki, odsłuch dzwonka, drukowanie etykiet, widok z kamery z nakładką sieci (telefon i tablet), aktualizacja urządzenia przez USB i Bluetooth, synchronizacja statystyk między radiami, obracany model 3D urządzenia z żywym ekranem radia (tak samo jak na Androidzie, komputerze i iPhonie/iPadzie).
- Dziennik: panel debugowania w aplikacji albo adres strony z dopiskiem `?log` (pobiera plik także wtedy, gdy aplikacja się nie uruchamia). Zostaje tylko w przeglądarce.
- „Zgłoś błąd lub pomysł” (Funkcje MT_SW) pobiera plik z opisem i dziennikiem do dołączenia w grupie.
- Symulacja łącza i panorama pobierają teren przez serwer strony, więc potrzebny jest `server.py` z tej samej wersji.
- Uruchomienie serwera: [server/web/README.md](server/web/README.md).

## Telewizor (Android TV / Google TV)

> Wersja na telewizor została poprawiona, ale nie jest jeszcze przetestowana i na razie jej nie wydajemy.

- Instalujesz zwykłą wersję APK z mapami bez usług Google (fdroid): pobierz plik na telewizor i uruchom. Nowszą wersję instalujesz tak samo, na starej; dane zostają. O nowej wersji aplikacja mówi oknem po uruchomieniu.
- Obsługa pilotem: także gry i Chirpy Hop (OK to start i stop), alarm SOS, mapa (strzałki obok powiększania), ekran radia i widok horyzontu.
- Czego telewizor nie pozwala: nie pokazuje powiadomień (wiadomości i SOS widać przy otwartej aplikacji), zwykle nie ma aparatu ani NFC (kodów QR i znaczników nie odczytasz; linki pojawiają się jako kod QR dla telefonu), a wybór plików i folderów działa tylko, gdy telewizor ma do tego okno. To samo opisuje Ustawienia → „Na telewizorze”.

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

- To osobisty, roboczy fork — część zmian jest zweryfikowana buildem i przetestowana na urządzeniu, część czeka na potwierdzenie w terenie.
- Wydania i wersje testowe są na [stronie wydań](https://github.com/MT-SW/MT_SW_APP/releases); bieżące zmiany na gałęzi `main`.
- Pełna lista zmian forka: [CHANGELOG.md](CHANGELOG.md) (sekcja „MT_SW — zmiany forka”).
- Fork korzysta z tej samej licencji GPL-3.0 co projekt macierzysty.

---
*Bazuje na [meshtastic/Meshtastic-Android](https://github.com/meshtastic/Meshtastic-Android). Nieoficjalny, niezwiązany z Meshtastic LLC.*



____________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________



# MT_SW_APP — personal Meshtastic-Android fork

A fork of the official [Meshtastic-Android](https://github.com/meshtastic/Meshtastic-Android) app, developed for the **Świętokrzyskie** mesh radio network (mt-sw.pl). Builds on the upstream KMP/Compose Multiplatform architecture (`fdroid`/`google` flavors, desktop module) and adds a set of local features, fixes, and customizations not found in the upstream version.

Work in progress — this repo is mainly for personal use and testing with a small group of people; it doesn't necessarily build cleanly at all times.

**Runs on:** Android, Android TV (not released yet), desktop (Windows, macOS, Linux), iPhone and iPad, and the web browser. Ready files are on the [releases page](https://github.com/MT-SW/MT_SW_APP/releases).

**Contents:** [iPhone and iPad](#iphone-and-ipad) · [More features](#more-features) · [Nodes and network](#node-and-mesh-network-management) · [Map](#map) · [Desktop](#desktop-settings) · [Network Health](#network-health-screen) · [Diagnostics](#on-demand-diagnostics-ondemand) · [Sniffer](#sniffer-1) · [Messaging](#messaging) · [Mesh Link Planner](#mesh-link-planner) · [Browser](#browser-version) · [TV](#tv-android-tv--google-tv) · [Licence](#licence-name-and-third-party-content)

## iPhone and iPad

The original Meshtastic-Android app has no iOS version. This fork has its own app for **iPhone and iPad**, built in the same repository from the same code as the Android and desktop versions (Kotlin + Compose Multiplatform). That keeps the look and behaviour identical on every device, and a feature added once appears everywhere. The Xcode project is in the `iosApp` folder and the shared part is in the `iosShared` module.

- **What works:** the welcome screen, tabs (nodes, messages, map, connections, settings), saved settings and database, the radio link over Bluetooth and Wi-Fi (with automatic network search), notifications, GPS, compass, barometer, `meshtastic://` links (channels, contacts), opening links and maps and sharing text, picking and saving pictures and files, the microphone, interface scale, the MT_SW_APP icon and name.
- **Our features on iOS:** MT_SW features in settings, Network Health, Sniffer and on-demand diagnostics, Mesh Link Planner, the terrain panorama view and the camera (AR) mesh view, the 3D device view with the live radio screen, device icons with correct colours, the AI assistant, message translator and dictation running on the device (models are downloaded in the app), radio firmware update from the iPhone (download, unpack, flash) and the same "Force stop app" button as on Android and desktop.
- **Work in the background:** iOS suspends an app that is not on screen and cuts the Wi-Fi/TCP link to the radio (also over Tailscale). The setting **MT_SW features → Work in the background → Keep running in the background** (off by default) keeps the app running with background location, the way the original app for Apple does. It needs the "Always" location permission; the position is not sent anywhere. Bluetooth comes back on its own after the app was closed (state restoration).
- **Background refresh:** MT_SW features → Work in the background: the system wakes the app now and then for a short while, without the location permission. On by default; the system chooses when. It helps those who do not want "Keep running in the background"; it is not a permanent connection.
- **Colours:** iOS and the computer have no wallpaper colours, so the fixed palette looked pale. That is why there are "Saturated" and "Very saturated" themes (like the system, light, dark): the same palette with stronger colours in every hue. "Saturated" is the default on iPhone, iPad and the computer; on Android it is a choice too.
- **iPad:** the same app file runs on iPhone and iPad, in portrait and landscape. Screens with charts put the chart on top and the list below, also on large screens.
- **What's new in the app:** after an update a window with the list of changes since the last stable version, and for a new installation (after the consent and the setup) the whole list from the start, in groups: new features, improvements, fixed bugs, changes against the original.
- **A separate window for a device (computer and browser):** under the card of any device but the shown one in “Connect” — the whole app with that device in its own window or tab,
  with its own settings and history (can be copied from the main one). One device in one window at a time; while open separately it cannot be chosen elsewhere. AI models, terrain and buildings are shared.
- **Alarm when an SOS is received (all versions):** an SOS from another copy of the app (it has a hidden mark, so an ordinary text with the word SOS starts nothing) opens the conversation, covers the whole screen with a big SOS and rings again and again until you confirm it (Android and iPhone/iPad also on a locked phone: a siren in a loop, vibration, the torch; ready answers to the sender and "Show on the map" in the alarm window). The SOS button in the top bar has to be held for at least 2 s. On the computer there is also "Start in the tray" for the start with the computer.
- **SOS: chosen nodes, quiet hours, history (all versions):** the full alarm can be limited to chosen nodes and quiet hours can be set; received SOS are saved in the history (the last 50, with "Open the conversation" and "Show on the map" buttons), and the "Send SOS again" button repeats the alarm when nobody confirmed; the quiet hours have a list of exceptions of their own, for each node in the list you can choose the sound (siren, bell, silent), the history can be saved to a CSV file, and repeating can be set to "No limit" (until confirmed); optionally the alarm only after a second SOS, on the sender's side a "Who confirmed the SOS" list, a separate text for a channel or node, automatic cleaning of the history, stopping the repeating and a notification when someone answers, saving the list of confirmations to a file, answer buttons in the notification and rings on the map round the nodes that answered (a tap opens the node); a node that answered gets no more repeats.
- **Widgets of the original app (Android, iPhone/iPad):** local stats, node tracker and telemetry are back next to ours (simpler on iPhone, also modelled on Meshtastic-Apple, GPL-3.0).
- **The map appears gently** (all versions): instead of a white flash it fades in from the theme's background.
- **Messages, traceroute and node map widgets** (Android, iPhone/iPad), buttons in quick settings and Control Center, and on iPhone also a Live Activity (card on the lock screen and Dynamic Island, with a switch in Settings → Notifications) and MBTiles maps (modelled on Meshtastic-Apple, GPL-3.0).
- **SOS widget (Android, iPhone/iPad):** a red plate with a yellow border; the alarm is sent by several quick taps in a row (set the number, from 3, in the SOS screen). On iPhone also for the lock screen.
- **Fill in from the internet (all versions):** messages the radio missed can be fetched from sites that record traffic (MT_SW, lorastats.pl, MeshView, MeshMap, PotatoMesh) or from your own MQTT buffer (off by default). You choose how far back; the buffer keeps 1 to 24 hours. Only missing ones are added, marked “from the internet”; after a break in the connection a bar offers it. “Check on the internet” shows the gateways that received a message.
- **Return guard (all versions):** set your return time; the app reminds you before and at that time, and without a confirmation it sends an SOS 10 minutes later.
- **Send later (all versions):** while typing, a clock button sits beside “Translate”: send at a chosen day and hour, and in a direct chat also when the person is reachable. A waiting message stands at the bottom of the chat as a bubble marked “Scheduled” with its time; the cross in the bubble cancels it. “Automatic retry” in the chat’s ⋮ menu sends failed messages again, one at a time: after 2 packets received from the mesh, and after further failures after 5, 10 and then always 15. If the system puts the app to sleep, the message goes out after it wakes.
- **Games (all versions):** Packet Catcher (also while MT_SW_FIRMWARE is being written), Mesh Snake and Linker, in MT_SW features, with a legend and instructions beside the board; Linker has 12 levels. The moving games begin on Start and can be stopped, the best score is shown beside the current one, and each game's progress can be deleted.
- **What is missing:** Keychain storage of secrets (for now the app's private folder). Bluetooth does not work in the simulator; a real iPhone or iPad is needed for it.
- **Building (Mac with Xcode):** run `xcodegen` in the `iosApp` folder and open `module.xcodeproj`; the Kotlin part builds itself (`./kotlin`). Details in [iosApp/README.md](iosApp/README.md).
- **Installing without a paid Apple account:** `./scripts/build-ios-ipa.sh` creates one unsigned `.ipa` for iPhone and iPad (`build/MT_SW_APP-iOS_<version>.ipa`; it can also be built on GitHub in "Build Binaries (Manual)") that AltStore or Sideloadly signs with the installer's own Apple ID. With a free Apple ID the app works for 7 days and must then be installed again. A Mac is not needed for the installation itself.

## More features

Most of these are in **Settings → MT_SW features**. Fuller descriptions are in the app: Help and documentation → "MT_SW features".

### Several devices

- **Connection center:** up to three saved devices, each with a permanent connection, in the background too. The chooser in the top bar switches the view and disconnects nothing; every device has its own database and keeps collecting messages, nodes, positions and telemetry in the background.
- **Multiplexer TCP/BT:** other programs connect to the app as if it were the device (network or Bluetooth); off by default, with restrictions (read only, blocking administration and messages).
- **Device comparison** (cards side by side) and a **Console** with simple commands.

### Messages and safety in the field

- **SOS screen:** a big button, an alarm with your position to chosen channels and nodes; the SOS button is also in the top bar.
- **Message archive:** a copy in a chosen folder (text, CSV, Markdown), optionally encrypted with a password, with restoring.
- **Received in 24 hours:** messages saved the moment they arrive, readable even after a crash.
- **Photo from the camera** in a chat (Android, iPhone/iPad).

### Map, terrain and antennas

- **Hikes:** route recording with photos, statistics, coverage logging on the way, playback and sharing by link.
- **Signal measurements:** a route coloured by signal strength, comparison of two routes, KML export, a virtual 3D walk along the route; separately, route recording with GPX export.
- **Layers:** approximate node coverage and "Propagation (weather forecast)".
- **Terrain panorama** and **antenna calculator** (many antenna types with a drawing, dimensions and feed-line losses).

### Keeping an eye on the network

- **Node watch** (a notification when a node goes silent) and the node availability history.
- **Activity status** next to a node: whether someone is connected to it.
- **Weekly network report** (off by default).

### Assistant, translator and dictation

They run on the device; models are downloaded in the app. The list of models and availability depend on the version (the browser has fewer).

### Radio firmware update

- Choose "Original" or "Our MT_SW"; MT_SW_FIRMWARE is downloaded from our releases with a checksum check and can be saved for later, to be flashed without internet.
- A copy of the device settings before an update (with restore) and nRF52 Bluetooth update settings for a weak link.

### Look, data and languages

- One **Look** screen: themes and colour intensity, fonts, icon, the floating bottom bar.
- **Data interval** (readings every 1–60 minutes) and an always-on log of the last 24 hours.
- The app is translated into many languages; apart from Polish and English the translations are largely machine-made.

## Node and mesh network management

- **Neighbor info — interval picked from a list of hours** — in the "Neighbor info" module settings the update interval is chosen from a list (6, 8, 10, 12, 18 and 24 hours) instead of typing seconds.

- **Reporting bugs and ideas in the settings** — the "Report a bug or idea" entry opens a "Got an idea or found a bug?" window with clickable links to our Discord server and the WhatsApp and Signal groups, a note that you can write to us over the mesh network itself in the Świętokrzyskie region, and a hint on what to include in a bug report.

- **ESP32 update over USB** (Android and desktop) — a plain file writes only the application; factory and full files need full install; advanced mode: own address, several files, flash erase, faster writing. Not yet tried on a device.
- **More ESP32 USB options.** Behind the ESP32 gear: compressed upload (on by default), speed up to 921600, ready addresses for extra files and memory erase with confirmation. The flash size is read from the chip. Not tried on a device.
- **Update without a connection** (all versions) — when no device is connected (for example after a failed flash, or on a blank chip), the update screen lists the cable ports (Windows: COM, macOS: cu., Linux: /dev/tty, Android: USB devices); after picking a port, your own or a factory ESP32 file can be written whatever is on the device. Shortcut: Settings → MT_SW features. Before a write the ESP32 loader is now told the flash size, as esptool does. Also: choose the device model and a version from the full list (stable, alpha/beta, older, like the web flasher) and update over Bluetooth an nRF52 device found in its update mode. The top of the update screen has two tabs, "Connected device" and "Other device" (USB / Bluetooth), so one device stays connected while another (for example one not yet in the network) gets its firmware; the connected one is not rebooted. The model list is divided by maker headings (Heltec, LILYGO, RAK…) and the version list by series headings (2.8, 2.7…), in our menu look, with a search box and the scroll bar on the computer. The tabs at the top (“Connected device” with a tilted chain, “Other device” with our radio and a magnifier) have their own icons, drawn with a thin line in the outline style. Devices in their Bluetooth update mode are also listed on macOS, iPhone and iPad (the system gives its own identifier there instead of an address); on iPhone and iPad, which have no cable, this is the only way, so the screen shows only it. Picking a device over Bluetooth: besides devices in update mode the list also shows devices that work as usual (paired with this device or in range, also from other networks); the update goes straight over Bluetooth with no connection to the app (at most the devices get paired). The choice screen has a USB / Bluetooth switch at the top, shown on every device; a way the device lacks is greyed out with a note. MT_SW_FIRMWARE is installed straight from the update screen (for the connected and for another device): pick a version from the list, or download a file from our repository via the link in the note and install it as a “Local file”. A local file has no version or model choice: it goes to the connected device, and the model of another one is picked in the “Other device” tab.
- **ESP32 tools (Android and desktop).** Automatic settings backup before flashing (can be turned off), check that the file fits the partition, full memory backup to a file, chip information and a serial monitor. Not tried on a device.
- **Clean install from a release over USB.** With full install on, the app downloads the device's .factory.bin itself. Not tried on a device.
- **Support the project** — the "Support the project" entry in "MT_SW features" and in "About" opens the developer's page (Ko-fi) in the browser, where you can voluntarily support the maintenance and development of MT_SW. Donations go to the account of the app developer (spontanicznemajsterkowanie), who shares them among the needs of the whole team (cheaterenator – MT_SW_FIRMWARE, kamkom21 – local bot). The app always stays free. It works the same on Android, desktop, iPhone and iPad.

- **New app version notifications** — twice a day the app checks GitHub (MT-SW/MT_SW_APP) for a newer release and shows a notification with a link to the list of releases, where you can read what changed. The notification comes right when a new version is out, then reminds you every two days until you update. Test (pre-release) versions are skipped unless you turn on "Include test versions" in Settings; everything can be switched off with "Notify about new versions". Works on the phone and on the desktop; on the desktop the first check is a minute after start, and clicking the notification opens the app with a window and a "Show releases" button.
- **Network Health** — a new “Network condition” card with a ring, the app's colors (gold, red, purple, white), a “Problems only” filter and a color legend under the (i) button. Battery level on the node list uses the same colors.
- **Network summary** — donut and bar charts, tiles, bar rankings and export to PDF, HTML, Markdown, text and CSV. Node details have a new card with the value in the verdict color and a trend chart.
- **Swap powered / battery indication** — a separate switch in the device metrics info window, per node; for a monitor wired backwards it swaps “powered” and the battery percent (percent estimated from the voltage).
- **Reverse current sign** — a switch in the info window of the power and environment statistics (like LNA), per node; fixes the charging current display when a sensor is wired backwards (list, details, Network Health). Only the sign of the displayed current changes.
- **On-demand diagnostics and node details** — an overview of capabilities with a counter of checked queries, saving and sharing results (PDF, HTML, Markdown, text, CSV), colored results (tiles, gauges, charts), node charts in several views, tiles for GPIO, quick commands and remote management with descriptions.
- **Information windows** — the information windows in the app now appear less often and at random intervals, and their schedule is remembered even after the app is closed. When configuring a device remotely, a separate, location-dependent window is shown.
  The window texts are calmer and more informative. The welcome window comes back about once every two days, at a random time.
- **Help and documentation in Polish** — all in-app documentation (User Guide and Developer Guide) is translated into Polish, including page names.
  The text size on help pages can be changed with the “A−” / “A+” buttons in the top bar.

- **Windows: update without uninstalling** — the installer (.msi/.exe) gets a higher version number inside with every code change, so a new version installs over the old one without uninstalling. The app and the installer file name still show the normal version (e.g. 2.8.3); only Windows' app list shows the higher number.

- **Frequency offset in the LoRa settings** — a "Frequency offset (kHz)" field: you enter the offset in kHz and the app converts it to MHz (what the radio expects). Useful for correcting a crystal error, for example.

- **Coding rate 4/5 for Narrow presets** — the Narrow (Fast/Slow) and Tiny Slow presets, which default to 4/6, also offer 4/5 in the list (needs firmware that accepts a coding rate lower than the preset's).

- **Remote GPIO control** — on the node detail screen (Remote Hardware module) you can enter a pin number; the app computes the bitmask itself and sends `WRITE_GPIOS`/`READ_GPIOS` to the remote node. Buttons are only enabled once PKC keys have been exchanged with that node. The GPIO card header has an info icon that opens a step-by-step guide on how to set it up (Remote Hardware module and available pins on the target node, a "gpio" channel at position 1 with the same key on both devices).
- **Remote favorite/ignore over the LoRa mesh** (not just locally) — with real delivery confirmation based on mesh routing ACKs, instead of only a local, phone-side change. Nodes are picked from your own list (with a search, many at once); they can also be added as a contact of the remote device or removed from its node list.
- **Manual contact add by node ID** — both locally and remotely, with a unified `!a1b2c3d4` (hex) format used everywhere in the app.
- **Passive NeighborInfo collection** — the neighbor log now also shows overheard broadcasts from other nodes, not just responses to your own requests; also fixes requesting Neighbor Info for your own, locally connected device (previously returned nothing).
- **Quick command buttons** (`/ping`, `/hello`, `/test`) on the node screen — send a private message even to nodes whose role normally hides the manual message option; useful for quickly testing new firmware builds on devices in the field.
- **Full list of relay nodes for message delivery** — the "Delivery status" dialog shows the full list of node names involved in relaying a message (not just a count or a single name like upstream), including firmware-side fixes so that data actually reaches the app.
- **Relay node name shown directly in the node list and node detail** — no need to open the "Delivery status" dialog anymore to see which node a given node relays through.
- Restored the **Traffic Management** configuration screen (removed from upstream at one point).
- **Fixed a stale last-position timestamp for nodes with a manually configured fixed position** — firmware doesn't refresh the timestamp when retransmitting the same position, so the app now shows the node's actual last-heard time instead of a frozen date from days ago.
- **Hid outdated device roles** (REPEATER, ROUTER_CLIENT) from the role picker in device configuration — firmware no longer supports them, so they can't be selected by mistake anymore.
- **Localized device role names** — the app used to show the raw, English technical role name (e.g. `ROUTER_LATE`) everywhere: settings, node list, node detail, and telemetry; every role now has a proper localized name (e.g. "Router pomocniczy" in Polish), and the role descriptions reference them the same way instead of the raw English name.
- **New "Roles" section in the node list help sheet** — a full reference of every device role (icon, name, meaning) available directly from the node list.
- **New "Security" and "Connection" sections in the node list help sheet** — a legend of every node security indicator state (colors, icons, meaning) and every device connection status and blink color (transmit/receive), available directly from the node list.
- Cleaned up the uptime display in the node list — added an icon to visually separate it from the last-heard time.
- **Automatic node-database cleanup** — the "Clean Node Database" screen now has a toggle for automatically removing inactive nodes, with sliders for the inactivity threshold (1–90 days) and how often the check runs (1–30 days). Works on both Android (WorkManager) and desktop (a lightweight hourly check loop with the last run persisted so timing survives app restarts); off by default, and favorited/ignored nodes are never auto-deleted.
- **Node-database cleanup improved** — removing nodes from the radio over Bluetooth now completes (commands are sent in order and retried, so nodes no longer return after reconnecting), there is an "Ignore the date" switch for all unknown nodes without a key, an "Only nodes with a mismatched key" switch (removes them from the app and the radio), and a separate button that clears only the app's own database (also while disconnected, keeping favorites or emptying it completely).
- **Fixed the node list search field losing/reordering characters while typing** — when the list was scrolled down, typing in the search field while the list recalculated its scroll position could scramble the order of the characters you typed; the field now keeps its own immediate local typing state, independent of the list's scroll recalculation.
- **Node search without an overlay** — the node list search is a plain field above the list that filters that same list at once; a second window with a duplicate list no longer opens (on desktop it overlapped the list and made scrolling very slow).
- **Traceroute: last relay from the node database** — when the last node before us did not add itself to the route (e.g. it is on another channel) and exactly one known node matches, the route window and the history show it as "Probably: Name" instead of "Unknown hop". The raw "%d skoki" in the route history is fixed as well.
- **Windows-like scrollbar on desktop** — visible track, clicking the track scrolls to that spot, and the thumb keeps one size based on the amount of content and only moves.
- **Firmware update: own files and unknown devices** — an own file (e.g. OTA) can also be flashed to a device missing from the hardware list, with clear risk warnings; recovering a device stuck in DFU mode also works after flashing an own file.
- **Smooth panning and zooming with many nodes** — the map no longer keeps rebuilding its data and layers: the "last heard" and "online" fields were removed from the node data sent to the map (they changed constantly, forcing every node to refresh, and the node list shows them anyway); nodes are handed to the map again only when something actually visible changes (position, name, icon); the pulse animation covers visible nodes only and runs in 15 steps; the "visible nodes" area is not recalculated on every small movement; and chip images are cached instead of redrawn. Confirmed on a phone (Snapdragon 8 Gen 3): no more stutter while the map loads.
- **Smooth animations across the app** — screens, cards, expanding parts, bars, banners and switches move gently at one pace; the style and speed (or none at all) are chosen in Settings → Look.

### Remote contacts, favorites and ignoring: our solution and the original

The node details of a remote node hold our own panel of remote lists (in this form since at least 14 October 2026, commit 987e7a4ef6). On 25 November 2026 the original (Meshtastic-Android, commit 3147011b87, #8251) added its own "Contacts and favorites" screen for the same purpose. After the migration our panel stays, and from the original we took only what was better there. The comparison rests on the code and documentation of both versions; the original was not tested on hardware.

- **Ours stays:** picking many nodes at once from your own list (with a search) and typing in the ID of a node that is not in our database. In the original nodes are picked one at a time from the list of your own radio (or a contact link is pasted), and the contact of a node without a trusted public key cannot be sent.
- **Taken from the original:** (1) the confirmation before "Ignore" (we also added it before adding to favorites), (2) on a device with the Client Base role the favorite is set only after the contact is confirmed, (3) a fix of the contact export (for example to a QR code) so that it carries a correct key.
- **Taken in a changed form:** the original does not send a contact without a public key, because it could overwrite the key stored in the remote device. Ours sends a node from our database with its key, and a node typed in by its ID without a key, so that manual adding keeps working.
- **Not taken:** the separate screen in the settings of the remote node and the result list under each node.
- **Reading the lists (only ours):** with MT_SW_FIRMWARE v3 and an admin key the panel shows who is on the remote favorites and ignored lists.

## Map

- **Offline maps also work for OpenStreetMap** — in the map layers sheet, downloading the visible area now also works for the default OpenStreetMap and the other raster basemaps (before, only vector styles). Note: the OSM server dislikes bulk downloads, so download small areas.

The map engine now uses the shared, natively rendered **MapLibre** library — adopted from upstream in place of the earlier, hand-written renderer (osmdroid on Android, a custom OSM tile renderer on Compose Canvas on desktop). Reasons for the switch: faster native (GPU) rendering, and no longer having to maintain a separate map engine on every sync with upstream.

Since v6 the map engine is rebuilt (maplibre-compose 0.22) and shared by Android, TV, desktop, iPhone/iPad and the web; our map layers, gestures and look were moved onto it.

What this means in practice:

- **Desktop gets a map "for free" now** — the desktop "Map" tab used to be an empty placeholder, then a from-scratch custom renderer; it now uses the same shared component as Android, so features like GeoJSON/KML layer import, offline tile downloads, and map filters come from the shared module rather than a desktop-only implementation.
- **Mesh Link Planner** (radio coverage simulation) now runs natively inside the app on every version — see the "Mesh Link Planner" section below.
- The node-detail mini-map, the position-track map, and the main map screen all use the same shared component on every platform.
- Clicking a node on the desktop map still opens the node list first, then details — that behavior survived the switch to the new map engine.
- **Terrain and weather overlays enabled by default** — the hillshade overlay (useful for judging LoRa range limited by terrain) and the NOAA weather radar overlay are now checked as soon as the map opens, instead of requiring a manual toggle in the layers menu.
- **Smaller node chips with a tail pointing at the exact GPS position** — the chip badge is now more compact, with a small rounded tail underneath pointing at the node's precise coordinate instead of being centered over it.
- **Nodes reporting an identical GPS position are nudged slightly apart** — several devices reporting an identical (e.g. fixed) position are now spread a few metres apart in real space: invisible when zoomed out, but letting each one be seen and tapped individually once zoomed in, and letting such a cluster break apart by zooming instead of getting stuck.
- **Map always opens framed on all nodes** — instead of reopening at the last remembered position and zoom.
- **Map filter: hops and distance** — the map filters can limit nodes to a maximum number of hops (0-7) and a maximum distance from your own node (1-250 km). Tapping several nodes on the same spot opens a list to pick from.
- **“Show on map” in the node details** — a button under the node's position (next to the compass and the Planner) opens the main map, zooms to that node and draws it on top of any other nodes standing on the same spot (with a ring around its exact position). The node is shown even when the map filters would hide it.
- **Welcome screen and documentation about MT_SW features** — after the welcome screen on first launch there is now a second card with our features (remote GPIO control, adding devices to a node's database remotely, favourites and ignore, Network health, the map with links and the planner, diagnostics and Sniffer, app scale). The desktop version now also has a welcome screen on first launch (without the permission screens, which the desktop does not need); it is shown once, and Settings → Info has a "Show Introduction" item that shows it again, as on the phone. Help and documentation has a new "MT_SW features" page (in Polish and English) describing them and where to find them.
- **Network health — collapsing summary card** — scrolling the list up first folds away the "Network health" card, leaving search, tabs, sorting and the node list (more room for the list; works on desktop too, with the mouse wheel); scrolling back down to the top unfolds it again. The card can also be dragged by grabbing the card itself or the sorting row (not only the list). Folding is locked by default; turn it on with the "Lock hiding of network health when scrolling" switch in the info window ("i" at the top).
- **App scale** — new setting (Settings → Appearance): size of text and elements in this app only, independent of the phone's font and display size (50–200%). Default is "Follow the phone", so nothing changes. Also available on desktop (Settings → app settings). Picking a value (e.g. 100%) restores the phone's default size for someone who enlarged items in system settings.
- **Links between nodes on the map** — thin lines connect nodes that exchange packets, coloured by signal quality (SNR) like in the node list. Sources: neighbour reports (NeighborInfo), traceroute results of the last day and nodes the connected radio hears directly (those are thinner and fainter). When the same pair is known from several sources, the most certain one is shown. On by default, switched off in the map filters (“Show links between nodes”). The lines are drawn under the nodes and refresh only after a moment of quiet.
- **Sharper raster basemap tiles (e.g. OSM)** — fixed a bug causing blur from an incorrect default tile size.
- **Tuned node clustering on the map** — small groups of nodes no longer collapse into a single numbered bubble; clustering now only kicks in for a genuinely dense cluster.
- **Fixed a flickering count inside the cluster bubble** — the number of grouped nodes could show for a moment then vanish, only coming back on the next label-placement pass (the bubble itself always stayed visible throughout) — caused by MapLibre's default label collision handling; the count is now always shown regardless of collisions with other chips.
- **Default basemap changed to OpenStreetMap** — instead of MapLibre's vector Liberty style, the app now starts with raster OSM tiles by default.
- **Traceroute on the map with signal strength** — the "View on map" button on a traceroute result is available only when every node on the route has a position (otherwise the dialog explains why). Only the nodes of the route are shown; each hop is its own line in the colour of its signal quality (same bands and colours as the signal indicators in the app), with an arrowhead at its end (the way the packet travelled) and the SNR in dB written along the line. Lines stop just short of the node, and each node is marked with a dot under its chip, as on the main map. Both directions (there and back, including a direct link or a return along the same path) are drawn separately, right next to each other, symmetric about the axis between the nodes; a hop with no SNR reading is grey and labelled "?". The legend shows the four quality colours. When the route cannot be shown, the dialog has a single OK button and gives the reason.
- **Node-detail mini-map less zoomed in** (level 13 instead of 15) and a fixed crash in the time-range selector (24h/7d/30d).

## Desktop settings

- **Fixed device configuration import/export** — the button worked but silently failed to create any file (a URI-parsing bug on Windows, with no error shown to the user).
- Restored the missing **auto-load chat images** toggle (lost during an upstream merge).
- **The node detail third column (metrics/traceroute) on desktop now follows the selected node** — previously, clicking a different node in the list left the third column (e.g. an open Device Metrics view) showing the previously selected node; it now switches to the same screen type for the newly selected node.
- **Fast-scroll sidebar on desktop** — every long list in the app (nodes, messages, contacts, node metrics/log screens, app logs, the debug panel, radio/module config screens, the main Settings menu, the "Network Health" screen) now has a draggable thumb along the right edge to jump straight to any point in the list — useful on desktop, where navigation is mouse/wheel-only, unlike a phone's touch scrolling. Desktop-only — Android/iOS lists behave exactly as before (touch/swipe).
- **Fixed the map not rendering at all in the packaged desktop build (the MSI installer)** — worked fine when run from the source, but in the packaged build the map renderer's LWJGL/Vulkan backend never came up at all, because ProGuard stripped LWJGL classes that get picked at runtime via reflection (`Class.forName`), since nothing referenced them directly in bytecode — the app couldn't build LWJGL's memory backend and the map never drew a first frame. Added the matching ProGuard keep rules; no effect on size or behavior outside map rendering.
- **Added macOS (ARM64) native libraries to the desktop jar** — a build made on Windows only bundles the graphics (Skiko) libraries for whatever OS it is built on, so running that same jar on a Mac failed with a missing `libskiko-macos-arm64.dylib` and the app never drew a window at all; one build made on Windows now also includes the full Apple Silicon libraries.

## "Network Health" screen

A separate tab in the bottom navigation (after Nodes) that doesn't exist in the original app:

- **7 metric categories** per node: power (battery/voltage/current), signal (SNR/RSSI/noise floor, with a hop-count fallback when there are no direct readings), network (channel/air utilization), environment (temperature/humidity/pressure), **resources** (node host CPU/memory/flash/PSRAM — requires custom firmware with extended telemetry), traffic (TX/RX/duplicates/relayed/corrupted), and neighbors.
- **Filter by rating** — tapping a count in the "Network condition" card (e.g. "3 Bad") lists only the nodes with that rating; every tab keeps its own filter, and a second tap clears it.
- **Android home-screen "Local Stats" widget** — shows live host CPU/Flash/PSRAM, persisted across app restarts.
- Node list with sorting, pinning favorites to the top, hiding empty entries, and search; each metric's detail view is a chart over a 1 h / 24 h / 2 days / 7 days / 2 weeks / 30 days / all window.
- **"Summary" screen** — cards with top-3 rankings: quietest nodes, best signal, most positions sent, physically closest nodes, most telemetry data, most messages (week/today), and more — all correctly exclude the locally connected device from the rankings so it doesn't skew results.
- Data architecture: everything is decoded live from the existing mesh event log every time the screen is read — nothing is duplicated into a separate table, so the stats are always current and take no extra database space.

## On-demand diagnostics (OnDemand)

A dedicated screen reachable from the node detail screen (Administration → "On-Demand Diagnostics"), separate from remote GPIO control. Lets you query any node in range for current stats on demand, instead of waiting for periodic telemetry broadcasts.

- **11 query types**: node stats (battery, uptime, CPU/heap/flash/PSRAM, flood and nexthop counters, hop-limit blocks), ping (RSSI/SNR), nodes online, routing error history, port usage counters, air activity, recent packet exchange log, average RX time history, RX packet count history, the MT_SW_FIRMWARE version and, from MT_SW_FIRMWARE v3, the LAN statistics (the node's IP address on Wi-Fi or Ethernet, UDP on the local network, MQTT and the broker connection).
- Responses arrive on a dedicated protocol port (354) and are decoded live from the existing mesh event log — the same data pattern as the "Network Health" screen, nothing is persisted separately.
- **Requires custom firmware with the OnDemand module** — the protocol is defined in a small `ondemand.proto` Wire module bundled directly with the app (it used to live in a separate protobufs fork, [MT_SW_PROTOBUFS](https://github.com/MT-SW/MT_SW_PROTOBUFS)); on older or stock firmware the buttons send the request, but the node never responds.
- **Feature origin** — adapted from a historical firmware fork (`musznik/firmware`, `trunk-io/update-trunk` branch).

## Sniffer

- **Sniffer state after a reconnect** — after every connection to the radio the state is read again: the app ignores old answers from the previous connection and asks the radio several times until it answers.
- **"Radio" sniffer selection only after the radio confirms it** — a remembered selection is trusted only once the connected radio confirms during this connection that its sniffer is on; after a radio reset, a device change, or firmware without a sniffer the panel turns off at once.

A mode that surfaces air traffic that would normally just vanish — every packet the node overhears, including broadcast traffic (channel messages, telemetry), is forwarded raw to the phone instead of being dropped. The app has two sniffer sources — **Radio** (LoRa) and **MQTT** (traffic on the configured broker) — shown on one shared log screen.

- **One shared "Sniffer" screen in Settings → Advanced** instead of two separate ones — the settings menu (gear icon) picks the active source: Off / Radio / MQTT, only one at a time. Enabling either one prompts for confirmation separately: Radio warns it can delay or drop some chat messages or telemetry (sniffed traffic shares the same queue to the phone); MQTT warns that it opens its own connection to the broker and will interrupt "MQTT proxy on this phone" for as long as it runs, since the app only supports one active MQTT connection at a time.
- **The log stays on screen after the sniffer is turned off** — it only clears when you tap the trash icon, or when the active source actually changes (Radio↔MQTT), which resets the view and starts collecting fresh.
- **Fixed the sniffer log showing stale entries even when off** — the log was only filtered visually (a last-cleared watermark); the underlying database query itself had no time bound and read the entire, app-wide log table (up to 5000 entries, not sniffer-specific) — hence logs from the previous day showing up right after turning the radio on, despite the sniffer being off. The query is now tied to the same watermark as the view (auto-set the first time a source is ever turned on, if the trash icon was never clicked before), so the log shows only what the sniffer has actually collected since the last activation/clear — nothing else, and less decode work on every refresh.
- **Buffer-fill counter in the top bar** (e.g. "1530/5000") — shows how many packets are already in the live buffer against the limit (see "When the buffer is full" in the sniffer settings); only shown with an active Radio/MQTT source, not while viewing a loaded file.
- **Duplicate grouping** — the same packet heard more than once (via several MQTT gateways, or relayed through different nodes on the radio mesh) shows as a single row with the full list of sources ("Seen via gateways: ..." / "Relayed via: ...") instead of a separate entry per copy. Toggle in the sniffer settings.
- **Copying a packet in the Sniffer now includes every received copy, not just one** — tapping the copy icon on a grouped card now puts every reception of that packet (oldest first) on the clipboard, separated by "--- Copy X/N ---" headers, instead of only the single copy chosen for display — useful for diagnosing discrepancies between copies of the same packet.
- **Fixed which copy gets picked as the "representative" when grouping duplicates** — the app used to show whichever copy had the longest decoded content, assuming a longer traceroute hop list meant a more complete picture; in practice it's the opposite — flood routing in a mesh lets several nodes independently hear and further relay the same still-travelling response, appending themselves to the route, even though the packet already reached its destination by a shorter path earlier — so a longer copy is more cluttered with redundant hops, not more complete. The app now picks the shortest successfully-decoded copy instead.
- **Auto-scroll and attempt-decryption as separate toggles** in the sniffer settings — the first decides whether the list jumps to the newest packet; the second whether encrypted content is automatically decoded with this app's known channel keys, or shown as raw hex.
- **Save and load a log** — the save icon in the top bar exports the currently displayed log to a file (txt/JSON/CSV, chosen in settings), and the settings menu can load a previously saved JSON log back in for viewing (e.g. for offline analysis or sharing with someone else).
- **The log screen shows live** sender/receiver (with a short node name next to the ID when known), channel, hop count, RSSI/SNR, and the packet's port (for MQTT, also the broker topic). The packet's content only decodes once you tap on it — using the same decoder as the Debug Panel (traceroute path with node names, position, telemetry, NodeInfo, etc., falling back to raw hex for unknown or still-encrypted data). A tapped packet can be copied to the clipboard (with the same sensitive-data redaction as the Debug Panel); the timestamp shows seconds.
- **Packets the node couldn't decrypt (because the phone doesn't know that channel's key) are visible in the log** — previously such packets were silently dropped before being persisted, instead of showing up in the list with a raw-hex fallback like other unknown data; the fix also applies to the general Debug Panel, since it reads from the same log.
- **The radio log shows the complete, unfiltered traffic** — including packets you send yourself and responses addressed to your node, not just overheard foreign and broadcast traffic. This means a full request/response pair — e.g. a traceroute with its resolved route — is visible together in one place.
- **Sniffed traceroute responses addressed to other nodes no longer show up as if they were the result of your own traceroute request.**
- **Fixed duplicate entries for your own traceroute** — the app filters duplicates by packet ID.
- **Fixed the sniffed-traceroute return path (missing SNR, and one hop too long)** — the app decided whether to add the start/end nodes to the return path by looking at the sender's firmware version (the `hop_start`/bitfield fields); those fields are set inconsistently, especially in packets sniffed via MQTT from other nodes, so the app sometimes added the endpoints even though the SNR data didn't actually have a matching number of entries — making the route look one hop longer than it really is, and showing no signal on the way back even though the packet had it. The app now decides this purely from the SNR list's own length (it must be exactly one longer than the intermediate-hop list), so the route and its signal match what the packet actually carries.
- **The Radio sniffer is local only** — it surfaces only what the node currently connected to the phone physically hears over the radio; the MQTT sniffer hears whatever the broker publishes, regardless of which node feeds it.
- **Fixed decoded content flickering back to "Encrypted"** — when grouping duplicate copies of the same packet, the app always picked the newest copy by receive time, even if that particular copy happened to fail decryption; previously shown content could briefly disappear as a result. It now prefers the newest copy that actually decrypted successfully.
- **Fixed channel selection during Sniffer decryption** — the app tried known channel keys in the order they're configured in the app, instead of first checking the channel whose hash actually matches the packet (the same field firmware itself uses); with more than one channel configured, a different, wrong key could "accidentally" decrypt the bytes into plausible-looking but completely wrong content (e.g. a fabricated traceroute route) before the app ever reached the correct, known key. The channel whose hash matches the packet is now tried first.
- **Fixed packets decrypted by the app itself showing the wrong "Unknown" category** — the port number (which decides the "Route"/"Telemetry"/etc. label) was only ever read from a packet firmware had already decrypted; for a packet the app had to decrypt itself with a known channel key (typical in Sniffer mode), that field always stayed empty even though the content decoded correctly — so the app showed "Unknown" instead of the packet's real category.
- **Power Metrics and Local Stats telemetry now show up right on the general view** — these two telemetry frame variants previously had no summary at all in the list, requiring a tap to see anything; the general view now shows voltage/current per power channel, plus uptime, online node count, TX/RX packet counts, and heap usage.
- **The MQTT sniffer now also works on desktop** — the desktop build had a stand-in stub instead of a real MQTT connection, so even with MQTT enabled on the node, the sniffer never even attempted to connect and stayed stuck on "Inactive"; desktop now uses the same implementation as Android and connects directly from the computer to the broker configured under Radio Configuration → MQTT, independent of the phone.
- **Fixed detecting the radio sniffer's state after (re)connecting to the same node** — the app only asked the node for the current sniffer state when the connected node's number changed, so an ordinary reconnect to the *same* device (e.g. after it reset) never re-asked at all; on top of that, the very first request could fire before the transport was even ready to accept packets, get silently rejected, and never retried. As a result the screen could keep showing whatever state this session last knew about instead of the sniffer's actual state after the reset. The request now fires on every real connection, with a few retries if the queue rejects it momentarily.
- **Requires custom firmware for the radio sniffer module** — control for the radio sniffer runs over the OnDemand protocol (port 354): on connect, the app asks the node for the sniffer's current state and waits for a reply; firmware that doesn't support the request simply never answers, and the app grays out the toggle once the timeout passes instead of waiting forever. If you actively try to enable Radio anyway (e.g. before the app has had a chance to detect the lack of support) and the device doesn't respond in time, the selection reverts to Off with a message about the failed enable, instead of being left looking selected while nothing is actually happening. The MQTT sniffer needs no custom firmware, just a configured broker.
- **Feature origin** — the radio sniffer is adapted from a historical firmware fork (`musznik/firmware`, `trunk-io/update-trunk` branch).

## Messaging

- **Photos in chat via link** — the app doesn't send raw photo bytes over LoRa (not enough bandwidth); instead it anonymously uploads the photo to an external server and sends just the link as a text message, with the recipient seeing an automatic preview. A confirmation dialog appears before sending, warning that the hosting server is public.
- **Save a photo from the full-screen viewer** — opening a chat photo full-screen now shows a save icon that downloads the original file and saves it to the device through the system's own save-file dialog (the same as log export).
- **Preview for images pasted as links** — controlled by a separate toggle in Settings → Privacy (off by default), available on both Android and the desktop version.
- **Desktop: Enter = new line, Ctrl+Enter = send** — instead of forcing a send on plain Enter, matching the behavior people expect from desktop chat apps; on the phone, sending stays a separate button next to the text field.
- **Default Quick Chat templates** — the app's Quick Chat template list used to start out empty; now on first launch it's automatically seeded with a set of custom network commands (e.g. `scyzoryk pomoc`, `scyzoryk test`, `scyzoryk range`, `scyzoryk pogoda`, `scyzoryk info`, `scyzoryk aktualnosci`).
- **Long messages are split into parts and reassembled live** — text that does not fit in one packet is split on word boundaries into several packets, each starting with a visible tag such as `[k9 2/4] ` (a two-character group id, the part number and the part count). A receiver running this fork sees one merged message with a note on how many parts have arrived; after 3 minutes with parts still missing the app stops waiting and shows what came. Other clients see the parts as separate messages with the tag. The contact list preview and the sending/receiving status are direction-aware.
- **Muting a device on a channel** — long-press a message, open "More actions" and choose "Mute messages from this device on this channel". Messages are still saved; only notifications and sound are off, only on that one channel, and a small speaker icon appears by the name. The mute survives a restart and can be undone from the same menu.
- **One set of mute lengths** — the same everywhere (private chats, channels, a device on a channel): 1 hour, 24 hours, 2 days, 1 week, 2 weeks, 1 month, always.
- **(i) icon on the conversation list** — explains touch & hold, muting and the tappable delivery labels (how many devices relayed the message and which; this detail exists only in this app).

## Signal quality and LNA correction

- **LNA gain correction** — Settings → LoRa has an "LNA gain (dB)" field for your own device. The displayed noise floor and RSSI are reduced by this value (e.g. 20 dB: −98 dBm is shown as −118 dBm); it also corrects the RSSI of every packet received by that device. The value is remembered on the phone per device, including after a restart.
- **Per-node noise correction** — node details have their own LNA gain field that corrects only the noise floor reported by that node. The RSSI of packets from other devices is corrected using your own device's gain.
- **Display-time only** — the correction is applied when values are shown, so it also covers history, charts and the table in "Signal quality"; raw database data is unchanged. The quality rating uses the same corrected values that are displayed.
- **Signal quality rating (SNR)** — as in the original: relative to the SNR limit of the modem preset (good: above the limit, sufficient: up to 5.5 dB below, weak: up to 7.5 dB below, otherwise none); RSSI (margin over the noise floor) can only lower the rating. Narrow presets use fixed bands of −3 / −7 / −12 dB and Lite presets −5 / −10 / −15 dB.
- **Colors match the connection statuses** — good = gold, sufficient = red, weak = purple, none = white. The SNR highlights in the neighbor and traceroute logs and the help screen use the same colors.
- **Thresholds in the description follow the preset** — the help screen shows the actual SNR thresholds for the currently selected modem preset (they change with it) and the RSSI thresholds shared by all presets (−115 / −120 / −126 dBm). SNR and RSSI are colored by their own value (RSSI after LNA correction), while the icon with the label is the combined rating.
- **Remote-node LNA correction only in node details** — the gain field lives only in the node's signal quality panel; the Network Health screen no longer has it but automatically uses the correction set there (noise floor and RSSI).
- **Device logs in the debug panel** — a third "Device logs" tab shows the logs the radio streams live (the same as on its serial port), with search, level colors and export. Requires "Debug Logs" to be enabled in the device security settings. Over Wi-Fi and USB the logs arrive only from MT_SW firmware.
- **Frame time in the sniffer** — position and telemetry cards show the time the sender wrote into the frame itself; an impossible time (before 2020 or more than a day ahead) is flagged as wrong.
- **Force stop the app** — a button on the Connections screen (with confirmation) disconnects the device, stops the background service and ends the whole app process, like "Force stop" in the system settings.
- **Message statuses** — delivered to the network in a channel and acknowledged by the recipient in a DM are gold; a DM that was only delivered to the network (no recipient ack) is red; a send error is purple. The signed-message shield is gold.
- **The device's own WiFi signal** — when the firmware sends the WiFi fields, "Signal quality" shows a separate WiFi RSSI line on the chart and list cards with the strength, the number of link drops since start and the reason of the last drop (e.g. "access point lost (200)", "network not found (201)"); a missing strength means WiFi is disconnected right now. "Network Health" (Signal tab, node detail) has "WiFi RSSI" and "WiFi drops" charts, and "On-demand diagnostics" shows the same values in the node statistics. CPU and memory stay in the host statistics.

## Security

- **Terms of use and data consent** — on first start (after installing, after updating and after erasing the data) a window with the terms appears: node and message data may be publicly visible on the Internet, the authors do not collect it and are not responsible for its use. “I agree” unlocks after the text is scrolled to the end and 10 seconds; “I do not agree” closes the app. The date of consent and the “Erase all app data” button are in “About”.
- **App data backup** — one file with the radio's data, the settings and everything you keep in the app: the hikes with their photos, the remembered planner results, the device history, the saved propagation areas, the imported map layers and the assistant's conversations and memory (Settings → Backup and restore).
- **Key backup on desktop too** — Settings → Security has "Back up keys", "Restore keys" and "Delete key backup" buttons (as on the phone); the backup goes to the app's encrypted store.

- **Node color picker when generating a key** — on the Security screen, next to the private key field, there's a color picker; the app grinds random X25519 keys locally on the phone (a few parallel threads, with a tolerance slider) until it finds one whose resulting node color is close enough to the chosen one. Since the tolerance allows some spread, the app shows the chosen color next to the actual result before the key is applied — you can accept it or search again; the key only goes into the field once confirmed, with no auto-save. Requires custom firmware that derives the node number from the public key (firmware 2.8+) — on older firmware the confirm button is grayed out and shows a message about the required update instead of grinding a key that wouldn't produce the expected color once connected to the device anyway.

## Branding and customization

- **Buttons on the left (left-handed)** — MT_SW features → Look. Buttons are on the right by default; when turned on, the buttons of windows and cards, the floating buttons, close crosses, switches and tick boxes (the text is then on the right), buttons and icons in list rows and the “−/+” counters move to the left, on every version. On the map the zoom buttons, the arrows and the map credit move to the left, and what was on the left moves to the right. Centred things (also the bar at the top of the map) stay where they are. The setting is in the settings backup.
- **Dark map** — in a dark theme the default map is dark until you pick another from the list (“OpenStreetMap – dark” is there too).
- **A quick return to the map (iPhone and iPad)** — after the first opening the map stays in memory (nothing is drawn in the background) and comes back without waiting; it is released when the phone runs short of memory.
- **A calm “New messages below” line** — it comes in with the message, stays a moment after it is read and fades slowly.
- **Lists unroll from under their button (all versions)** — A list is as wide as its button and slides out from under it more slowly, so the unrolling is visible; on closing it rolls back. When a text does not fit, the list widens smoothly from the width of the button. Long lists scroll and never leave the screen.
- **Calm list scrolling (all versions):** Pressing the node or message tab again now takes the list back to the top in one smooth motion, with no skips; the farther down you are, the slightly longer it takes, braking visibly at the end. A downward flick has a speed limit. Set the speed with the “List scrolling speed” slider in MT_SW features → Look.
- **Color-coded device connection status icon** — gold when connected, white while connecting/reconnecting, red when disconnected, purple when the device is asleep; plus a brief flash of the icon itself and a matching glow, green when transmitting and blue when receiving data.
- A custom `applicationId`, so the app installs side by side with the original app without conflicting (separate data, both can be installed at once).
- **Full visual rebrand** — the app and desktop build now have their own identity: the name MT_SW_APP everywhere in the UI and notifications, a custom icon (Świętokrzyskie voivodeship outline + "MT_SW" wordmark, replacing the earlier placeholder "MS+" mark), and a custom color palette (gold/navy instead of the original green branding) applied to the connection icon, the signed-node shield, and the last-heard time indicator throughout the app.
- **Unified node security indicator colors** — gold (the app's brand color) for every state that signals trust: the local device itself, a manually verified contact, a signed node (firmware 2.8+), and a public key on file on older firmware; red (matching the disconnected-device color) for a key mismatch; blue for a node whose info (NodeInfo) hasn't arrived yet; purple for a node on older firmware with no public key on file at all.
- A dedicated system-tray icon for the desktop build, matching the rest of the branding.
- The **"About" screen** now points to this fork's own repository (not the upstream project) and shows an explicit "unofficial fork, not affiliated with Meshtastic LLC" disclaimer — in line with the GPL-3.0 license and Meshtastic LLC's trademark policy.
- **Fixed an overly harsh Alert (SOS) notification sound** — the alert channel had its own dedicated sound file played in alarm mode; the app now uses the default system notification sound, matching every other notification channel.
- The desktop build renamed to match the mobile app's name, with a Privacy section added to its settings (previously missing on desktop even though the underlying logic already existed).
- Detection of the custom firmware edition used on the Świętokrzyskie network — the app shows a readable name instead of the raw technical value.
- A generated PL translation file filling in roughly 1,000 previously untranslated strings (the app was only about 43% translated into Polish).

## Labels, transparent mode, channel key lock (v6)

- QR code labels on a Niimbot D110 and B1: Android, desktop, iPhone/iPad (Android only in the original).
- Transparent mode warning, with sending held.
- Red open lock on a reply encrypted with a channel key.

## Bluetooth connectivity

- **Fixed unreliable reconnection to an already-paired device** — on some phones (confirmed on Xiaomi/MIUI) the app could fail to reconnect to a node after it briefly went out of range or powered off, even though the device remained paired; the only working workaround was manually unpairing and re-pairing. Fixed by: refreshing the GATT service cache on every connect (not just reactively after a detected problem), negotiating MTU explicitly with an automatic retry instead of a single attempt fired immediately after service discovery, and additional detection/recovery mechanisms that keep working even when a manual stop-and-retry would otherwise reset the failure counter.
- **Fixed BLE device discovery not working on desktop (Windows)** — the app would scan indefinitely without ever finding a device, even though the phone saw the same node fine. Root cause: a Kable library bump (0.44.3 → 0.45.0) pulled in a newer version of the Rust `btleplug` backend that unconditionally enables `SetAllowExtendedAdvertisements` on Windows/WinRT, which makes some BT adapters completely invisible to scanning (a confirmed upstream btleplug bug). Fixed by pinning Kable back to 0.44.3. Since 28 November 2026 the app uses Kable 0.46.1 with a newer `btleplug`; Windows scanning is still to be checked.
- **The list of recently used network (WiFi/TCP) devices remembers up to 20 entries** instead of 3. The Bluetooth list had no limit — it shows every device paired in the system.

## Mesh Link Planner

The native **Mesh Link Planner** (radio coverage simulation, available on every version) replaces the former hosted Site Planner — it runs entirely inside the app, with no browser and no server.

- **Two independent points A and B** — each can be set from the node list, by tapping the map, by typed coordinates, or from the connected station.
- **Terrain from the Mapterhorn DEM** — ground altitude under a point is determined automatically or entered manually.
- **Per-side parameters** — TX power, antenna gain, antenna height and feeder loss (manual dB or the exact builder: connectors 0–8 and cable sections from a datasheet-based database — RG174 … LMR-600, Ecoflex, Aircell, semi-rigid; connectors from U.FL to 7/16).
- **Bands** — all amateur bands from 169 MHz to 2.4 GHz plus any free frequency 20 MHz–20 GHz.
- **ITM / Longley-Rice model** (Kotlin port of NTIA ITM), Earth curvature with k-factor, first Fresnel zone and a terrain cross-section chart.
- **Link budget** — receiver sensitivity computed from bandwidth, SF and noise figure (Narrow/Lite presets supported).
- **Bearings and antenna angles** — azimuths (true north) and antenna elevation angles in both directions.
- **Prediction vs. last measured** SNR/RSSI comparison (LNA-corrected).
- **Optional live-weather propagation conditions** (Open-Meteo) — k-factor, refractivity, ducting indicator; offline fallback is k=4/3.
- **Omnidirectional coverage along radials** and clutter presets.
- **Optional detailed terrain (OpenStreetMap)** — a "Detailed terrain" checkbox; the planner downloads real buildings and forests from OpenStreetMap (Overpass API) and raises the terrain along the path by their height (and in coverage calculations within a radius chosen from a menu (5 / 10 / 15 / 30 / 50 / 100 km from the centre, 30 km by default)). Off by default, in which case the existing obstacle presets apply. The option improves accuracy but needs an internet connection, loads the device more and takes longer to calculate; a range above 10 km is downloaded in pieces (with a progress bar, patiently waiting when the server is busy and using backup Overpass servers), so it also works for 100 km, although it can take a few minutes; if the download fails or there is too much data, the planner shows a message with the reason (e.g. overloaded server, no internet) and falls back to the preset. Building heights come from the `height` / `building:levels` tags (3 m per level plus roof); forests and buildings without data use adjustable defaults.
- **Exports** to PDF, CSV, KML, GeoJSON and PNG; info "i" dialogs everywhere.
- **Best place for a node** — the app shows the spots with the widest reach (1, 3, 5 or 8) as numbered pins on the map with a list saying how much better each is: around a chosen point or your location (up to 20 km), or near a node from the button in its details (100 m–1 km). Also listed in MT_SW features. Terrain only.
- **The view at a glance** — above the link result there is a verdict: the view is clear, the Fresnel zone is partly blocked, or terrain blocks the view; the ground in the way is marked on the chart. A router or repeater gets a 25 m mast, a base station 10 m, other nodes 2 m (a height you typed stays). The planner picks no point by itself — also when opened from node details you choose A and B yourself. Terrain fetched for a link stays on the device, and saved terrain works offline everywhere within its area, also after moving. Without terrain data the planner still works out the distance, bearings, free-space loss, margin without obstacles, Fresnel zone and earth bulge, and says what is missing; with terrain saved earlier (Terrain panorama → Save terrain) it gives the full result, less precise on long routes.
- **Defaults and layers** — the default is the Narrow Fast preset and 869.44165 MHz; choosing a band or changing the preset sets the matching frequency and channel width (2.4 GHz as wide LoRa, first slot for 433 and 470 MHz). Coverage is drawn as a dense raster with a smooth colour scale (MeshMap Planner style) and an opacity slider; the layer menu has a list on top with scrolling, a counter on the icon and a limit of 9 layers, and coverage layers are not remembered after a restart. Header: "Mesh Link Planer (by MT_SW)".

## Browser version

- The same features in a browser; USB and Bluetooth work in Chrome, Edge and Opera, only over https or on localhost.
- Bluetooth in a browser: a failed connect, read or write is tried again (helps with weaker Bluetooth adapters). Pairing and the packet size are up to the system.
- In the browser the backup of the device keys and remembering lockdown passphrases are not available for security reasons; the app says so in those places.
- Map and terrain already looked at work without internet (no downloading of a whole area ahead). KML, KMZ and GeoJSON layers stay after a reload.
- Also in the browser: SOS siren, several photos and a photo from the camera, ringtone preview, label printing, camera view with the mesh overlay (phone and tablet), device update over USB and Bluetooth, statistics sync between radios, the 3D device model you can turn, with the live radio screen (the same as on Android, computer and iPhone/iPad).
- Log: the debug panel in the app, or the page address with `?log` (saves a file even when the app does not start). It stays in the browser.
- "Report a bug or idea" (MT_SW features) downloads one file with the note and the log, to attach in the group.
- The link planner and the panorama fetch terrain through the page's server, so use the `server.py` of the same version.
- Running the server: [server/web/README.md](server/web/README.md).

## TV (Android TV / Google TV)

> The TV version has been improved, but it is not tested yet and we are not releasing it for now.

- Install the ordinary APK with maps without Google services (fdroid): download the file to the TV and open it. A newer version is installed the same way, over the old one; data stays. The app announces a new version in a window at start.
- Remote control: also the games and Chirpy Hop (OK starts and stops), the SOS alarm, the map (arrows next to zoom), the radio screen and the horizon view.
- What a TV does not allow: it shows no notifications (messages and SOS are seen with the app open), it usually has no camera or NFC (QR codes and tags cannot be read; links appear as a QR code for your phone), and choosing files and folders works only if the TV has a window for it. Settings → "On a TV" says the same.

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

- This is a personal, work-in-progress fork — some changes are build-verified and tested on-device, others are still awaiting confirmation in the field.
- Releases and test versions are on the [releases page](https://github.com/MT-SW/MT_SW_APP/releases); current changes are on the `main` branch.
- Full list of fork changes: [CHANGELOG.md](CHANGELOG.md) (section “MT_SW — fork changes”).
- The fork uses the same GPL-3.0 license as the upstream project.

---
*Based on [meshtastic/Meshtastic-Android](https://github.com/meshtastic/Meshtastic-Android). Unofficial, not affiliated with Meshtastic LLC.*
