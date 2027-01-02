---
title: Aktualizacje firmware
parent: Przewodnik użytkownika
nav_order: 13
last_updated: 2026-12-08
description: Aktualizuj firmware radia przez Bluetooth, Wi-Fi lub USB — proces OTA, kanały wersji, kontrole przed aktualizacją i odzyskiwanie.
aliases:
  - firmware
  - update
  - ota
  - flash
---

# Aktualizacje firmware

Utrzymuj firmware swojego radia w aktualnej wersji, aby mieć nowe funkcje, poprawki błędów i ulepszenia bezpieczeństwa.

## Sprawdzanie aktualizacji

1. Otwórz **Ustawienia** połączonego radia i w sekcji **Zaawansowane** dotknij **Aktualizacja oprogramowania**. Pozycja pojawia się tylko dla radiów obsługujących OTA.
2. Na górze ekranu jest karta urządzenia: zdjęcie, nazwa, zainstalowane firmware oraz porównanie z wybranym wydaniem: **Aktualne**, **Dostępna wersja X** albo **Wersja X jest starsza niż to oprogramowanie** (instalacja cofnie wersję). **Zaawansowane** na karcie pokazuje cel PlatformIO i architekturę.
3. Pod kartą wybierz kanał wydań. Informacje o wybranym wydaniu są pod przyciskiem **Aktualizuj**. Nowsza wersja jest od razu na górze i wybrana domyślnie, także w MT_SW_FIRMWARE, a nowe płytki z wydania pojawiają się na liście bez aktualizacji aplikacji.

Aplikacja mówi też, gdy połączone radio ma starsze firmware niż najnowsze wydanie stabilne. Zakładka **Połącz** pokazuje wtedy kartę **Dostępna aktualizacja firmware** z zainstalowaną i stabilną wersją, a powiadomienie mówi to samo raz dla każdego radia i wydania. Jej przycisk to **Aktualizuj**, gdy aplikacja może zaktualizować radio przez obecne połączenie, albo **Otwórz MT_SW_APP Flasher**, gdy nie może.

## Metody aktualizacji

Ekran aktualizacji sam wybiera metodę na podstawie tego, jak radio jest połączone, a przycisk **Aktualizuj** ma ikonę tej metody: Bluetooth, Wi-Fi lub USB.

| Połączenie | nRF52 | ESP32 | RP2040 |
|---|---|---|---|
| Bluetooth | BLE OTA | BLE OTA | — |
| Sieć | — | Wi-Fi OTA | — |
| USB | Transfer pliku przez USB | — | Transfer pliku przez USB |

Tam, gdzie w tabeli nie ma metody, ekran mówi, że aktualizacja firmware nie jest obsługiwana przez to połączenie. Połącz się inaczej albo użyj [Web Flashera](https://flasher.meshtastic.org).

### OTA (Over-The-Air) przez Bluetooth

Najczęstsza metoda aktualizacji dla użytkowników Androida:

> ⚠️ **Ostrzeżenie:** Przerwanie aktualizacji firmware może sprawić, że radio nie uruchomi się. Trzymaj telefon lub komputer w pobliżu, a oba urządzenia zasilane aż do zakończenia aktualizacji.

1. Upewnij się, że radio jest połączone przez Bluetooth.
2. Przejdź do ekranu Aktualizacja oprogramowania.
3. Wybierz żądaną wersję firmware.
4. Sprawdź listę **Przed aktualizacją upewnij się, że:** nad przyciskiem: urządzenie jest naładowane lub podłączone do zasilania, telefon lub komputer będzie blisko niego, a aplikacja będzie otwarta do końca. Przez Wi-Fi druga pozycja mówi o tej samej sieci, przez USB o kablu, który zostaje podłączony. Dotknij **Aktualizuj** — aktualizacja rusza od razu (przy włączonym kasowaniu urządzenia najpierw pyta **Skasować i zaktualizować?**). Ekran podaje etap: **Przygotowanie urządzenia**, **Wysyłanie oprogramowania**, **Ponowne uruchamianie urządzenia**, a w **Szczegółach** widać, co aplikacja robi w tej chwili.
5. Poczekaj na zakończenie aktualizacji. Nie rozłączaj w trakcie aktualizacji.

Gdy aktualizacja jest pobierana, przetwarzana, wgrywana lub weryfikowana, ekran pozostaje włączony. Systemowy przycisk lub gest wstecz podczas aktualizacji, także przy przeglądzie bootloadera, pyta **Zatrzymać aktualizację?** z wyborem **Zatrzymaj** i **Kontynuuj**. Strzałka na górnym pasku wychodzi bez pytania. Węzeł w trakcie aktualizacji zostaje w trybie aktualizacji, dopóki jej nie dokończysz lub go nie odzyskasz. Możesz też dotknąć **Zagraj w Chirpy Hop**, aby zagrać w krótką grę biegową: dotknij, aby skoczyć, przesuń w dół, aby się schylić. Postęp aktualizacji pozostaje widoczny nad grą, a przycisk wstecz wraca do ekranu aktualizacji. Gdy aktualizacja się zakończy lub nie powiedzie, gra się zatrzymuje i oferuje **Wróć do aktualizacji**. Twój najlepszy wynik jest zapisywany na tym urządzeniu.

![Firmware — sprawdzanie aktualizacji](../../assets/screenshots/firmware_checking.png)

Niektóre płyty mają bootloader, który nie przyjmie aktualizacji przez Bluetooth. Dla nich ekran pokazuje przed startem kartę z ostrzeżeniem, a dla niektórych płyt także podpowiedź. **Nie pokazuj ponownie dla tego urządzenia** ukrywa ją dla tego radia. Gdy zwykły bootloader nRF ogranicza szybkość wysyłania, ekran mówi o tym podczas wysyłania i jeszcze raz na ekranie sukcesu, z linkiem do bootloadera nRF52 (MT), dzięki któremu aktualizacje przez Bluetooth są dużo szybsze.

#### Wykasuj urządzenie podczas aktualizacji

Tam, gdzie aplikacja to oferuje, nad przyciskiem aktualizacji pojawia się przełącznik **Wykasuj urządzenie podczas aktualizacji**. Jest to zgoda dla pojedynczej aktualizacji i nigdy nie jest zapamiętywana.

| Metoda | Co robi kasowanie |
|---|---|
| BLE / Wi-Fi OTA | Przywraca ustawienia fabryczne urządzenia po zweryfikowaniu aktualizacji. Wszystkie ustawienia i parowanie Bluetooth zostają usunięte. |
| USB | Całkowicie kasuje pamięć flash urządzenia, a następnie instaluje wybrane firmware od nowa. |

Nie jest oferowane dla lokalnego pliku firmware, ani podczas aktualizacji odzyskiwania; kasowanie przez USB uruchamia opisaną niżej sekwencję serwisową (Android i komputer). Przez USB jest oferowane tylko dla radiów nRF52 i RP2040, a gdy aplikacja nie może bezpiecznie wykasować któregoś z nich, przełącznik jest wyszarzony i podaje powód. Potem urządzenie wymaga ponownej konfiguracji — i sparowania.

### Nieznany sprzęt: wybór rodzaju

Gdy aplikacja nie wie, co to za sprzęt (płytka własnej produkcji / PRIVATE_HW, port albo urządzenie wybrane bez połączenia), na ekranie aktualizacji są przyciski **ESP32**, **nRF52** i **RP2040**. Wybór decyduje, który instalator zostanie użyty; potem wskazujesz własny plik. Rodzaj, którego nie da się wgrać przez obecne połączenie, jest wyszarzony. Wszystkie wersje (kabel tam, gdzie go obsługuje system). Bez połączenia z aplikacją przyciski pojawiają się dopiero po wybraniu na końcu listy modeli pozycji **Nie ma na liście (DIY lub inny)**. Pytanie i ta pozycja są tylko przy pliku lokalnym, bo dla takiej płytki nie ma wersji do pobrania.

### ESP32 przez Bluetooth bez połączenia z aplikacją

Pracujące urządzenie ESP32, które nie jest połączone z aplikacją, można wybrać na liście urządzeń przez Bluetooth (zakładka „Inne urządzenie”), wskazać jego model i wgrać plik. Aplikacja wysyła wtedy urządzeniu wprost polecenie uruchomienia trybu OTA i wgrywa plik przez Bluetooth.

Zadziała tylko wtedy, gdy urządzenie ma już partycję OTA (zależy to od sposobu jego instalacji; aplikacja nie może tego zmienić). Bez niej urządzenie odmówi i nic się nie zmieni. Nie zadziała też na urządzeniu z włączonym trybem zarządzanym. Jeśli nie ma partycji OTA, podłącz urządzenie kablem i zrób w aplikacji pełną instalację (plik factory / full, także własny plik full z naszej dystrybucji). Pełna instalacja kasuje ustawienia, kanały i klucze, więc najpierw zapisz kopię danych. Po niej partycja OTA już jest.

### OTA przez Wi-Fi (ESP32 podłączony do sieci)

Gdy radio ESP32 jest połączone przez sieć, a nie przez Bluetooth, aplikacja oferuje **WiFi OTA**, które przesyła tę samą aktualizację przez TCP:

1. Połącz się z radiem przez sieć (zobacz [Połączenia](connections)).
2. Otwórz ekran Aktualizacja oprogramowania i wybierz wersję.
3. Dotknij **Aktualizuj**. Trzymaj radio oraz telefon lub komputer w tej samej sieci przez cały czas transferu.

WiFi OTA instaluje obraz aplikacji ESP32, czyli plik `.bin`, a nie plik `.uf2` używany przy aktualizacji przez USB. Aplikacja sama wybiera właściwy plik z wydania.

#### Pierwszy raz na ESP32 z firmware MT_SW: pełny plik (`-full.bin`)

Aktualizacja przez OTA z tej aplikacji działa na ESP32 dopiero po jednorazowym wgraniu specjalnego pełnego pliku (`-full.bin`).

- Wgraj ten plik przez stronę internetową: oryginalny flasher Meshtastic albo inny. Wgranie go przez tę aplikację nie zadziała.
- **Uwaga:** ten plik kasuje wszystkie ustawienia urządzenia. Najpierw zrób kopię ustawień, potem wgraj plik, potem przywróć ustawienia.
- Po tym każda kolejna aktualizacja przez Wi-Fi działa z tej aplikacji.
- Jeśli wcześniej wgrywałeś oryginalne oprogramowanie przez stronę flashera i użyłeś wymazywania, to masz to już załatwione i możesz od razu aktualizować.
- Jeśli potrzebujesz pliku `-full.bin` dla swojego urządzenia, napisz do zespołu MT_SW i podaj, jaki masz sprzęt.

Ta sama informacja pojawia się na ekranie aktualizacji, gdy wybierzesz **Plik lokalny** dla ESP32.

### ESP32 przez USB (Android i komputer)

**Wybór i narzędzia:** „Aktualizacja oprogramowania” albo „Pełna instalacja”; ustawienia zaawansowane są pod zębatką.

**Narzędzia ESP32 (Android i komputer).** Automatyczna kopia ustawień przed wgraniem (można wyłączyć), kontrola czy plik mieści się w partycji, kopia całej pamięci do pliku, informacje o układzie i monitor portu. Niesprawdzone na urządzeniu. Kopie zawierają klucze urządzenia, nie udostępniaj ich.

**Więcej opcji ESP32 przez USB.** Pod zębatką ESP32 doszły: kompresja przy wgrywaniu (domyślnie włączona), prędkość do 921600, gotowe adresy dla dodatkowych plików i czyszczenie pamięci z potwierdzeniem. Rozmiar pamięci jest odczytywany z układu. Niesprawdzone na urządzeniu.

**Czysta instalacja z wydania przez USB.** Przy włączonej pełnej instalacji aplikacja sama pobiera plik .factory.bin dla urządzenia. Niesprawdzone na urządzeniu.

Podłącz urządzenie kablem i połącz się z nim przez USB. Zwykły plik aplikacji zapisuje tylko aplikację. Pliki factory i full wymagają włączenia „Pełnej instalacji”. W trybie zaawansowanym można podać adres, dodać kolejne pliki, wyczyścić pamięć (tylko przy pełnej instalacji) i przyspieszyć wgrywanie. Na iPhonie/iPadzie system na to nie pozwala.

### Aktualizacja USB w aplikacji

Gdy radio nRF52 lub RP2040 jest połączone przez **USB/port szeregowy** (a nie Bluetooth), ekran Aktualizacja oprogramowania oferuje **Transfer pliku przez USB**. Aplikacja uruchamia urządzenie w trybie aktualizacji i pokazuje **Aktualizacja przez USB** jako ponumerowane kroki: pierwszy (tryb aktualizacji) jest już wykonany, a **Wybierz dysk** prosi o dysk urządzenia i zapisuje na nim plik `.uf2`. Na komputerze ten przycisk to **Zapisz firmware**. Ta opcja pojawia się tylko przy połączeniu USB/szeregowym. Nie jest dostępna przez Bluetooth, a ESP32 ma osobną drogę przez USB, opisaną wyżej.

Bootloadera nRF od producenta dostarczanego jako `.zip` (np. RAK WisBlock RAK4631) nie można skopiować na dysk. Użyj aktualizacji bootloadera w aplikacji albo wgraj ten `.zip` narzędziem szeregowego DFU, takim jak `adafruit-nrfutil`. Bootloader dostarczany jako `update-....uf2` **można** zainstalować, kopiując go na dysk; tak działa aktualizacja bootloadera w samej aplikacji. Gdy dotyczy to drogi tylko przez port szeregowy, aplikacja wyświetla podpowiedź.

### Kasowanie fabryczne i aktualizacja bootloadera

Przy połączeniu **USB/szeregowym** urządzenia nRF52 i RP2040 można wykasować w ramach aktualizacji — to zgoda **Wykasuj urządzenie podczas aktualizacji** opisana wcześniej na tej stronie. Urządzenia nRF52 dodatkowo oferują **Zaktualizuj bootloader**, gdy dla danej płyty opublikowano zaktualizowany bootloader; urządzenia RP2040 nie mają bootloadera Adafruit, więc nigdy go nie widzą. Domyślnie instaluje najnowsze wydanie [Meshtastic nRF52 Bootloader](https://github.com/meshtastic/nRF52_Bootloader).

Po dotknięciu przycisku wybierasz też, jak przy Bluetooth, **który bootloader** wgrać (zobacz niżej) i co wgrać potem: **własny plik .uf2** albo oryginalne wydanie. Oryginał jest wgrywany tylko po jego wybraniu, po ostrzeżeniu.

### Wersja bootloadera i aktualizacja przez Bluetooth

Węzeł nRF52 z firmware, które zgłasza wersję bootloadera, pokazuje ją podczas pracy. Karta urządzenia na ekranie firmware pokazuje wtedy wiersz **Bootloader** z najnowszym wydaniem obok, przy dowolnym połączeniu. Każdy bootloader sprzed 2.6.0 zgłasza tę samą wartość, więc takie węzły pokazują **Bootloader: starszy niż 2.6.0**. Węzeł, który nie zgłasza wersji, nie ma tego wiersza.

Ekran oferuje **Zaktualizuj bootloader** przez Bluetooth, gdy spełnione jest wszystko naraz:

- węzeł jest połączony przez Bluetooth

Po dotknięciu przycisku wybierasz **który bootloader** wgrać:

- **Najnowsza wersja** (domyślnie). Jeśli urządzenie już ją ma, nic nie jest zapisywane.
- **Inna wersja**, także starsza, z listy wydań pobieranej z internetu; pobrany plik jest sprawdzany sumą kontrolną.
- **Własny plik bootloadera**: `.zip` przez Bluetooth, `.uf2` przez USB.

Ostatnia pobrana paczka bootloadera zostaje w aplikacji: tę samą można wgrać ponownie bez internetu, a lista wersji z ostatniego pobrania też jest dostępna. Oryginalne oprogramowanie nadal pobiera się z internetu.

Na ekranie aktualizacji, pod **Zapisane bootloadery**, można zapisać paczki dla maksymalnie 5 modeli (jedna wersja na model) przed wyjściem w teren bez internetu. Przy aktualizacji zapisana paczka jest używana sama. Gdy wyjdzie nowsza wersja, **Aktualizuj** pobiera ją dla zapisanych modeli, **Zamień** podmienia model na inny, a **Usuń** zwalnia miejsce. Oprogramowanie weź własne.

Przy zapisywaniu wybierasz **model i wersję**. Gdy wyjdzie nowsza, ekran aktualizacji pyta, czy pobrać ją dla wszystkich zapisanych modeli, dla jednego, czy nie teraz. **Ręczny wybór bootloadera** (urządzenie nRF52 własnej produkcji albo bez znanego modelu) pozwala wybrać model i wersję, pobrać jednorazowo albo zapisać, i wgrać z własnym plikiem oprogramowania. Nazwa modelu nie jest wtedy sprawdzana: zły wybór może unieruchomić urządzenie.

**nRF przez kabel** (Android i komputer): po wybraniu urządzenia nRF52, podłączonego albo z listy, na ekranie aktualizacji są opcje **Aktualizuj bootloader** i **Wyczyść** (samo czyszczenie albo czyszczenie i wgranie oprogramowania). Aplikacja sama przełącza urządzenie w tryb aktualizacji (połączone albo wybrane z listy portów); jeśli dysk się nie pojawi, naciśnij dwa razy RESET. Potem wskaż dysk. Przez Bluetooth bootloader można też wgrać urządzeniu wybranemu bez połączenia (**Aktualizuj bootloader**).

**Czyszczenie nRF52 przez Bluetooth (wszystkie wersje).** Przycisk **Wyczyść** działa też przez Bluetooth, także na iPhonie/iPadzie i bez internetu: aplikacja wysyła własny mały program, który czyści ustawienia, kanały, klucze, listę węzłów i parowania w nRF52840, a potem wgrywa oprogramowanie albo zostawia urządzenie w trybie aktualizacji. Bootloader nie jest ruszany; zewnętrzna pamięć nie jest czyszczona. Przed każdym czyszczeniem (także przez kabel) aplikacja pyta drugi raz i trzeba zaznaczyć pole. Niesprawdzone na urządzeniu.

Aktualizacja: restart urządzenia w trakcie zapisu na dysk nie jest już zgłaszany jako błąd; podpowiedź o odłączeniu USB przy aktualizacji bootloadera. Jakość powietrza: indeksy VOC i NOx.

Pod zębatką na ekranie aktualizacji można zapisać do 5 oryginalnych wydań oprogramowania na teren; przez kabel po bootloaderze aplikacja proponuje wgranie oprogramowania.

Pliki czyszczące zapisują się razem z bootloaderami pod kółkiem.

Na ekranie jest jeden przycisk **Aktualizuj bootloader**; ręczny wybór modelu i wersji otwiera się z jego okna (przez Bluetooth od razu). **Wyczyść** jest wyszarzone, gdy nie da się go użyć.

Przez Bluetooth przycisk **Aktualizuj bootloader** sam przełącza urządzenie w tryb aktualizacji (wszystkie wersje).

Pobrane bootloadery otwiera **kółko zębate** w górnym pasku ekranu aktualizacji, przy każdym urządzeniu (także ESP32) i bez urządzenia.

**Uwaga:** zły, uszkodzony albo starszy bootloader może trwale unieruchomić urządzenie. Inna wersja i własny plik wymagają zaznaczenia „Rozumiem ryzyko”. Aplikacja nie sprawdzi, czy własny plik pasuje do płytki.

Aplikacja pyta też, co wgrać po bootloaderze: **własny plik OTA .zip** albo oryginalne wydanie. Oryginał jest wgrywany tylko po jego wybraniu, po ostrzeżeniu, że przy innym oprogramowaniu (np. MT_SW_FIRMWARE) straci się część funkcji. Gdy urządzenie ma oprogramowanie nowsze od oficjalnych, zostaje tylko własny plik.

Przed startem odłącz kabel USB. Przy podłączonym kablu nowy bootloader uruchamia się jako dysk aktualizacji, a nie przez Bluetooth, i aplikacja nie może wysłać firmware.

Aplikacja wysyła nowy bootloader przez Bluetooth, a potem instaluje wybrany plik albo oryginalne wydanie, bo zapis bootloadera je kasuje. Cała aktualizacja trwa około 10 minut. Potem wiersz **Bootloader** pokazuje najnowsze wydanie.

Przed zapisem aplikacja sprawdza pobrany pakiet i odczytuje z bootloadera nazwę płyty. Jeśli pakiet nie przejdzie weryfikacji, nic nie jest zapisywane. Przez Bluetooth aktualizacja działa tylko na bootloaderze używającym Legacy DFU. Na każdym innym aktualizacja się zatrzymuje, nic nie jest zapisywane, a aplikacja próbuje przywrócić węzeł do jego firmware. Jeśli zostaje w trybie aktualizacji, zobacz [Aktualizacja się zawiesiła](#aktualizacja-się-zawiesiła). Jeśli bootloader podaje inną płytę albo żadnej, nic nie jest zapisywane, a węzeł uruchamia się ponownie w swoim firmware.

Węzeł, który po zapisie bootloadera nie wraca przez Bluetooth, można dokończyć na dwa sposoby: zainstalować firmware z jego dysku aktualizacji przez USB albo odłączyć go, zresetować i użyć **Wznów aktualizację firmware** w zakładce **Połącz**.

### Co robi bootloader nRF52

Wersja 2.6.0 i nowsze Meshtastic nRF52 Bootloader robi poniższe, gdy dysk aktualizacji jest widoczny.

- **Kopia zapasowa.** `CURRENT.UF2` na dysku to kopia zainstalowanego firmware. Skopiuj go, aby zrobić kopię zapasową, albo skopiuj z powrotem na dysk, aby zainstalować ponownie.
- **Ekran.** W węźle z ekranem tytuł brzmi BOOTLOADER, ERASE, WRONG FILE lub NO FIRMWARE, a pasek postępu pokazuje kopiowanie.
- **Raport o błędzie.** Po awarii bootloader zapisuje ją jednokrotnie, a aplikacja przy pierwszym odczycie dysku podczas aktualizacji przez USB pokazuje **Bootloader zgłosił błąd:** z wartościami `id`, `pc` i `info`.
- **Zły plik.** Plik firmware, którego płyta nie przyjmie, jest odrzucany jako WRONG FILE.
- **Przerwane kopiowanie.** Jeśli kabel zostanie wyciągnięty w trakcie kopiowania, węzeł nie ma firmware. Podłącz go ponownie i skopiuj firmware jeszcze raz.
- **Bezczynność.** Po 6 minutach bez aktywności aktualizacji węzeł z firmware uruchamia je. Węzeł bez firmware dalej czeka.
- **Płyty z jednym przyciskiem.** T1000-E i MeshTracker X1 nie mają przycisku reset. Przytrzymaj przycisk przez około 3 sekundy podczas włączania węzła, aby wejść w tryb aktualizacji. Wysuń dysk z komputera, aby wyjść bez kopiowania pliku. Aktualizacja USB w aplikacji nie wymaga przycisku.

W Meshtastic nRF52 Bootloader 2.6.0 i nowszym przerwana aktualizacja przez Bluetooth może zacząć się od nowa, a miejsce, w którym węzeł czeka, zależy od zasilania:

- Na baterii czeka na aktualizację przez Bluetooth, więc **Wznów aktualizację firmware** może go osiągnąć.
- Podłączony do komputera pokazuje NO FIRMWARE i pojawia się jako dysk aktualizacji, a nie przez Bluetooth. Skopiuj na dysk plik `.uf2` firmware swojej płyty albo użyj [Web Flashera](https://flasher.meshtastic.org). Odłącz go, aby wznowić przez Bluetooth. Aktualizacja USB w aplikacji nie może tu wystartować.


Obie funkcje działają na Androidzie i na komputerze (na komputerze wskazujesz folder dysku urządzenia). Na iPhonie/iPadzie ich nie ma — tam użyj [Web Flashera](https://flasher.meshtastic.org) na komputerze.

Wybierz wersję firmware przed którąkolwiek z nich: aplikacja ukrywa obie, dopóki nie zostanie wybrane wydanie, ponieważ firmware jest instalowane ponownie po wykasowaniu urządzenia lub zapisaniu nowego bootloadera.

Zarówno kasowanie przez USB, jak i aktualizacja bootloadera zapisują po kolei dwa pliki, więc dysk urządzenia wskazujesz dwa razy: raz dla pliku kasującego lub bootloadera, a potem dla firmware. Każde przejście pokazuje ponumerowane kroki. Kasowanie zaczyna się od razu po wskazaniu dysku, a bootloader jest zapisywany dopiero po dotknięciu **Zainstaluj bootloader**. **Pomiń** wgrywa ponownie firmware bez niego.

Aplikacja odczytuje `INFO_UF2.TXT` z wybranego dysku, aby potwierdzić, że to naprawdę dysk aktualizacji urządzenia, i rozpoznać płytę przed zapisaniem czegokolwiek.

Przy aktualizacji bootloadera aplikacja odczytuje też zainstalowaną wersję bootloadera z `INFO_UF2.TXT` i pokazuje ją obok najnowszego wydania przed zapisaniem czegokolwiek. Gdy działające firmware nie zgłasza swojego bootloadera, zainstalowana wersja pojawia się dopiero po restarcie urządzenia w tryb aktualizacji. Jeśli obie wersje są takie same, bootloader zostaje bez zmian, a aplikacja przechodzi od razu do ponownej instalacji firmware. W przeciwnym razie wybierz **Zaktualizuj bootloader**, aby go zapisać, lub **Pomiń**, aby ponownie zainstalować firmware bez zmiany bootloadera.

W nRF52 aplikacja musi już znać stos Bluetooth używany przez Twoje urządzenie, zanim zacznie, ponieważ nie może odczytać bootloadera, dopóki urządzenie się nie zrestartuje. Jeśli nie może potwierdzić stosu, odmawia kasowania i kieruje Cię do [Web Flashera](https://flasher.meshtastic.org). W Web Flasherze wybranie złego stosu Bluetooth może sprawić, że radio da się odzyskać tylko programatorem sprzętowym.

Gdy dysk jest już czytelny, sposób kasowania urządzenia nRF52 zależy od jego bootloadera:

- **Nowsze bootloadery kasują się same.** Bootloader, który w `INFO_UF2.TXT` zgłasza obsługę kasowania fabrycznego (OTAFIX 2.4 i nowsze), przyjmuje jeden, uniwersalny dla płyt plik kasujący. Bootloader sam wymazuje Twoje ustawienia, kanały, klucze i zapisaną listę węzłów, zostawia zainstalowane firmware na miejscu i po sekundzie lub dwóch wraca jako dysk aktualizacji, czekając na plik firmware. Na tej ścieżce nie ma wyboru stosu Bluetooth, w którym można się pomylić.
- **Starsze bootloadery wymagają kasowania właściwego dla stosu Bluetooth.** Na nich aplikacja zapisuje mały program kasujący dopasowany do stosu Bluetooth Twojego urządzenia, a następnie uruchamia go przez port szeregowy. Jeśli dysk zgłasza inny stos niż oczekiwany, aplikacja odmawia zamiast zgadywać.

Aplikacja wybiera ścieżkę na podstawie tego, co zgłasza dysk; nie wybierasz jej Ty.

### Inne opcje flashowania

Do odzyskiwania lub gdy nie jest dostępne ani OTA, ani USB w aplikacji:
- Użyj [Meshtastic Web Flasher](https://flasher.meshtastic.org)
- Albo [narzędzia CLI Meshtastic](https://meshtastic.org/docs/getting-started/flashing-firmware) na komputerze

Plik bootloadera dostarczony przez producenta jako `.zip` (na przykład RAK WisBlock RAK4631) nie da się skopiować na dysk radia. Użyj aktualizacji bootloadera w aplikacji albo wgraj plik `.zip` narzędziem szeregowym DFU, takim jak `adafruit-nrfutil`. Bootloader dostarczony jako `update-....uf2` **da się** zainstalować, kopiując go na dysk radia; tak działa aktualizacja bootloadera w samej aplikacji. Gdy dotyczy to tylko drogi przez port szeregowy, aplikacja pokazuje podpowiedź.

## Kanały wersji

| Kanał | Opis |
|---------|-------------|
| Stabilna | Zalecana dla większości użytkowników; przetestowane wydania |
| Alpha | Wydania podglądowe; mogą zawierać błędy |
| Plik lokalny | Wgraj plik firmware, który wybierzesz sam, zamiast pobranego wydania. Przycisk nazywa się **Wybierz plik lokalny**, a aplikacja prosi o potwierdzenie nazwy pliku przed wgraniem |

## Lista kontrolna przed aktualizacją

Przed aktualizacją:
- [ ] Bateria powyżej 50% (zalecane). Sama aplikacja odmawia startu aktualizacji tylko wtedy, gdy radio zgłasza 10% lub mniej
- [ ] Stabilne połączenie metodą, którą aktualizujesz: Bluetooth, Wi-Fi lub USB
- [ ] Zanotuj swoje obecne ustawienia (mogą się zresetować przy zmianie wersji głównej)
- [ ] Sprawdź informacje o wydaniu pod kątem zmian łamiących zgodność
- [ ] Zaktualizuj samą aplikację przed aktualizacją firmware lub razem z nią, aby zapewnić zgodność

## Po aktualizacji

Po zapisaniu firmware aplikacja weryfikuje aktualizację i czeka, aż urządzenie wróci online:

![Weryfikowanie aktualizacji i oczekiwanie na ponowne połączenie urządzenia](../../assets/screenshots/firmware_verifying.png)

Gdy aktualizacja się powiedzie:
- Radio restartuje się automatycznie
- Połączenie Bluetooth zostaje nawiązane ponownie
- Sprawdź, czy Twoje ustawienia są nienaruszone
- Potwierdź nową wersję w karcie urządzenia na ekranie Aktualizacja oprogramowania — jest ona także pokazana na stronie szczegółów węzła i na ekranie Połączenia

![Aktualizacja firmware zakończona sukcesem](../../assets/screenshots/firmware_success.png)

## Rozwiązywanie problemów

### Aktualizacja się zawiesiła

Jeśli aktualizacja wygląda na zamarzniętą:
- Daj jej minutę. Po zapisaniu obrazu aplikacja czeka do **60 sekund**, aż radio wróci i zgłosi swoją nową wersję, więc pauza na etapie weryfikacji jest oczekiwana.
- Jeśli po tym czasie nadal się zawiesza, wyłącz i włącz zasilanie radia.
- Spróbuj aktualizacji ponownie.

Komunikat **Upłynął limit czasu weryfikacji. Urządzenie nie podłączyło się ponownie w czasie.** oznacza, że obraz został zapisany, ale radio nie wróciło w tym oknie czasowym. **Ponów próbę** czeka na radio jeszcze raz, niczego nie zapisując, a **Wykonano** zamyka ekran. Jeśli radio nadal nie wraca, wyłącz i włącz jego zasilanie i sprawdź wersję w karcie urządzenia, zanim ponowisz aktualizację.

![Błąd aktualizacji firmware](../../assets/screenshots/firmware_error.png)

### Urządzenie nie weszło w tryb aktualizacji

Urządzenie nRF52 z bootloaderem starszym niż 2.6.0 często od razu wraca do firmware, gdy aktualizacja przez Bluetooth każe mu czekać w trybie aktualizacji. Ekran mówi o tym, gdy urządzenie przyjęło prośbę o restart, nie zostało potem znalezione w trybie aktualizacji, jego bootloader jest starszy niż 2.6.0 albo nieznany, a aplikacja ma nowszy dla tej płytki. Zaktualizuj bootloader przez USB (na Androidzie: **Zaktualizuj bootloader** przy połączeniu kablem) i spróbuj ponownie. Jeśli bootloader jest aktualny, usuń urządzenie z ustawień Bluetooth telefonu i sparuj je od nowa.

### Radio nie uruchamia się po aktualizacji

Aktualizacja przez Bluetooth, która urwie się w połowie, może zostawić radio czekające w trybie bootloadera. Gdy aplikacja jest rozłączona, zakładka **Połącz** pokazuje wtedy kartę **Dokończ aktualizację** z nazwą radia. Dotknij **Wznów aktualizację firmware** i trzymaj radio w pobliżu, aby aplikacja wgrała je ponownie, albo zamknij kartę, jeśli aktualizacji nie da się dokończyć z telefonu.

Jeśli aplikacja poinformowała, że aktualizacji przez Bluetooth nie udało się dokończyć, postępuj zgodnie z podaną instrukcją: podłącz radio przez USB i zapisz firmware na jego dysku aktualizacji (z komputera zadziała też narzędzie szeregowe DFU, takie jak `adafruit-nrfutil`). Standardowy bootloader nRF nie potrafi niezawodnie dokończyć przerwanej aktualizacji bezprzewodowej.

W przeciwnym razie, jeśli Twoje radio się nie uruchamia:
1. Spróbuj połączyć się z komputerem przez USB
2. Użyj web flashera w trybie odzyskiwania/DFU
3. Wgraj sprawdzoną wersję firmware
4. Sprawdź Discorda oryginalnego projektu, aby znaleźć kroki odzyskiwania dla konkretnego urządzenia

### Ostrzeżenia o zgodności

Po połączeniu aplikacja porównuje firmware radia z dwoma progami i na każdy reaguje inaczej:

| Wersja firmware | Co widzisz | Co się dzieje |
|---|---|---|
| Poniżej **2.3.15** | **Wymagana aktualizacja firmware'u.** | Aplikacja rozłącza się z radiem. Nie działa z tak starym firmware. |
| **2.3.15** do, ale bez, **2.5.14** | **Wymagana aktualizacja firmware** | Radio zostaje połączone, ale okno blokuje resztę aplikacji, dopóki firmware nie zostanie zaktualizowane. Podaje zainstalowaną, minimalną i najnowszą stabilną wersję. **Aktualizuj firmware** otwiera ekran aktualizacji, a **Rozłącz** odłącza radio. |
| **2.5.14** lub nowsza | Nic | — |

Ciąg wersji, którego aplikacja nie potrafi sparsować, jest ignorowany, a nie traktowany jako zbyt stary, więc chwilowy błąd odczytu nigdy nie rozłączy działającego radia.

## Powiązane tematy

- [Połączenia](connections) — ponowne łączenie po aktualizacji firmware
- [Przewodnik flashowania firmware](https://meshtastic.org/docs/getting-started/flashing-firmware) — pełny opis flashowania firmware na meshtastic.org
- [Obsługiwane urządzenia](https://meshtastic.org/docs/hardware/devices) — sprawdź zgodność firmware według urządzenia
- [FAQ](https://meshtastic.org/docs/faq/) — częste pytania na meshtastic.org
