---
title: Mapa i punkty trasy
parent: Przewodnik użytkownika
nav_order: 6
last_updated: 2026-11-16
description: Podgląd pozycji węzłów na mapie, tworzenie i udostępnianie punktów trasy, zarządzanie warstwami mapy, Site Planner i badania sygnału oraz kontrola udostępniania pozycji i prywatności.
aliases:
  - map
  - waypoints
  - gps
  - location
  - site-planner
  - signal-survey
  - map-layers
  - geojson
  - kml
---

# Mapa i punkty trasy

Ekran mapy pokazuje położenie geograficzne węzłów w Twojej sieci mesh oraz udostępnione punkty trasy.

## Widok mapy

Mapa wyświetla:
- **Pozycje węzłów** — kolorowe znaczniki dla każdego węzła, który podaje swoją lokalizację
- **Punkty trasy** — udostępnione miejsca warte uwagi
- **Twoja pozycja** — Twoja bieżąca lokalizacja GPS

### Znaczniki węzłów

Każdy węzeł, który podaje pozycję, jest pokazany jako znacznik **chip węzła** z krótką nazwą węzła. Chip ma kolor tożsamości węzła (stały kolor wyliczany z numeru węzła) — ten sam chip jest używany na liście węzłów, więc węzeł wygląda wszędzie tak samo. Kolor znacznika **nie** oznacza statusu online/offline. Gdy pozycja węzła aktualizuje się na żywo, jego znacznik na chwilę pulsuje. Znaczniki blisko siebie są grupowane po oddaleniu widoku. Dotknięcie grupy przybliża ją, a grupa, w której wszystkie węzły są w tym samym miejscu, pokazuje ich listę.

### Sterowanie mapą

- **Powiększanie** — szczypnięcie dwoma palcami lub przyciski +/-
- **Przesuwanie** — przeciągnij, aby przeglądać mapę
- **Wyśrodkowanie** — dotknij przycisku lokalizacji, aby mapa podążała za Twoją pozycją
- **Dotknięcie węzła** — dotknij znacznika węzła, aby zobaczyć szczegóły

Pływający pasek narzędzi daje szybki dostęp do kompasu, wyboru typu mapy i warstw, filtrów węzłów, Site Planner i śledzenia lokalizacji. Dotknij kompasu, aby ustawić mapę północą do góry, lub przycisku lokalizacji, aby mapa podążała za Twoją bieżącą pozycją. Gdy mapa za Tobą podąża, kompas zamiast tego włącza i wyłącza blokadę kierunku, czyli mapa obraca się razem z telefonem. W wersjach **Google Play** obok nich pojawia się przycisk odświeżania, gdy widoczna jest warstwa sieciowa; w wersjach **F-Droid** i **Desktop** odświeżaj warstwę sieciową z jej własnego wiersza w arkuszu warstw.

![Pływający pasek narzędzi mapy z kompasem, filtrem, odświeżaniem i przyciskami lokalizacji](../../assets/screenshots/map_controls_overlay.png)

### Filtrowanie mapy

Dotknij przycisku filtra na pływającym pasku narzędzi, aby otworzyć **Filtruj mapę**. Sekcja **Wyświetlacz** określa, co jest rysowane: **Tylko ulubione**, **Pokaż punkty trasy**, **Pokaż okręgi precyzji** oraz suwak, który ukrywa węzły niesłyszane od dłuższego czasu. **Role węzłów** to chip dla każdej roli urządzenia oraz **Wszystkie**, aby pokazać każdą rolę; zaznaczony chip oznacza, że ta rola jest widoczna. Sekcja **Węzeł** zawęża zestaw dalej opcjami **Schowaj nieaktywne węzły**, **Pokaż tylko bezpośrednie węzły**, **Pokaż tylko podpisane węzły**, **Pokaż tylko szyfrowane węzły**, **Wyklucz MQTT**, **Pokaż ignorowane węzły** i **Pokaż nierozpoznane** — to te same zasady co w [przełącznikach filtrów](nodes) listy węzłów.

Kropka na przycisku filtra oznacza, że co najmniej jeden filtr ukrywa węzły — sprawdź to, zanim uznasz, że w sieci jest cicho. Wyłączenie **Pokaż punkty trasy** ukrywa wszystkie punkty trasy, także Twoje własne. **Pokaż ignorowane węzły** dodaje je do mapy, a nie pokazuje wyłącznie ich — inaczej niż **Pokaż tylko ignorowane węzły** na liście węzłów.

## Widok AR sieci

Widok AR rysuje węzły i punkty trasy na obrazie z aparatu telefonu — każdy w kierunku i na wysokości, na której się znajduje, z odległością i wiekiem jego pozycji. Potrzebuje tylnego aparatu i czujnika orientacji, więc pojawia się tylko na telefonach z Androidem, które mają oba, zarówno w wersji Google Play, jak i F-Droid. Nie ma go na Desktopie. Po otwarciu prosi o dostęp do aparatu, a potem do lokalizacji.

Dotknij przycisku widoku sieci (**Otwórz widok sieci**) wśród przycisków mapy, obok planera, aby zobaczyć całą sieć. Widok otwiera się najpierw jako **panorama terenu**: sylwetka terenu dookoła widziana z miejsca, w którym stoi Twój węzeł (z jego pozycją i wysokością), z węzłami naniesionymi na nią. Miejsce zmieniasz przyciskiem „Z miejsca”: Twój węzeł (domyślnie), ten telefon, dowolny inny węzeł z pozycją albo własna pozycja wpisana ręcznie. Wysokość anteny jest domyślnie liczona z wysokości węzła (przycisk „Z węzła”) i można ją ustawić ręcznie (2, 5, 10, 20, 30 m). Węzły są rysowane jak na mapie (kolorowa plakietka z krótką nazwą) z **zieloną** obwódką, gdy stoją nad grzbietem przed nimi, albo **czerwoną**, gdy grzbiet je zasłania. Przesuwasz palcem, żeby obracać widok, wybierasz zasięg terenu (2, 5, 15, 25, 40, 80 lub 100 km; ładuje tylko teren) oraz osobno „Węzły do” (25, 50, 100, 200, 500 lub 1000 km; domyślnie 100 km, węzły dalej niż zasięg terenu są rysowane, a zasłaniają je tylko wzniesienia z załadowanego terenu), a dotknięcie węzła otwiera jego szczegóły. W „Opcjach” ustawisz wysokość anten oglądanych węzłów, współczynnik horyzontu radiowego (4/3 lub 1, czyli czysto geometryczny), pole widzenia (60°–360°), pokazywanie tylko widocznych węzłów i nazw. W „Opcjach” można też włączyć **Budynki** (domyślnie wyłączone): linia horyzontu podnosi się o budynki z OpenStreetMap. Budynki pobierasz raz („Pobierz budynki”, wokół Twojego podłączonego węzła: do 15 km wszystkie, 25, 50 lub 100 km tylko wysokie, od 8 pięter lub 20 m) i są czytane z urządzenia, więc otwieranie panoramy się nie wydłuża; usuwasz je przyciskiem „Usuń pobrane budynki”. To tylko geometria: węzeł w zasięgu wzroku może mimo to być poza zasięgiem radia, a rozstrzyga o tym profil łącza w planerze. Teren pochodzi z tego samego źródła co planer (potrzebny jest internet), a metoda z widoku Horizon programu MeshRF (GPL-3.0). Ikona aparatu na górze przełącza na widok z aparatem opisany niżej, a strzałka wstecz z aparatu wraca do panoramy. Ślad i trasa traceroute otwierają się od razu w widoku z aparatem. Widok filtruje te same ustawienia **Filtruj mapę** co mapa. Widok otwierają też: menu po dotknięciu i przytrzymaniu na liście węzłów, strona szczegółów węzła, jego arkusz kompasu, dziennik pozycji i mapa traceroute. Otwarty z węzła pokazuje tylko ten węzeł oraz ślad lub trasę, z której przyszedłeś. Panorama obraca się razem z telefonem (przycisk **Kompas**; dotknięcie widoku palcem wyłącza kompas, żeby rozejrzeć się ręcznie). Przyciskiem **Przesuń** pokazujesz tę samą mapę co główna (podkład, przybliżanie, węzły jako kolorowe plakietki) z krzyżykiem pośrodku: przesuń ją palcem i puść, a panorama narysuje się z nowego miejsca, w dowolnym punkcie okolicy (**Wróć do mojego węzła** przywraca domyślne miejsce). Przełącznik **Tylko ulubione** w „Opcjach” pokazuje tylko ulubione węzły. Węzły, które nie podają dokładnej pozycji, mają **okręgi dokładności**: na mapie przesuwania okrąg na ziemi, w panoramie owal o rozmiarze niepewności; wyłączasz je w „Opcjach”. Zasięg, wysokości anten, współczynnik horyzontu i zasięg węzłów są zapamiętywane. Kolory widoku są takie same jak w reszcie aplikacji. W „Opcjach” jest też **Teren offline**: przycisk „Zapisz teren” zapisuje na urządzeniu teren wokół miejsca, z którego patrzysz, dla wszystkich zasięgów aż do wybranego w „Ile terenu zapisać” (2, 5, 15, 25, 40, 80 lub 100 km; domyślnie 100 km) (zajmuje kilkanaście do kilkudziesięciu MB, widać ile). Zapisany teren działa bez internetu i korzystają z niego także panorama i planer łączy; „Usuń zapisany teren” go kasuje. Wygląd terenu (wygładzone grzbiety, mgła w dolinach, tekstura skały, lasy, ciepłe światło niskiego słońca) zależy od ustawienia **Jakość panoramy** w „Więcej opcji”: _Automatycznie_ (domyślnie: zaczyna od najlepszej i samo schodzi niżej, gdy obraz się zacina), _Najlepsza_, _Bardzo dobra_ lub _Dobra_ (lekka). Ręczny wybór wyłącza automat. Grzbiety mają szklany gradient z jasnym obrysem; teksturę skał i lasu (ziarno i ciemny las na zboczach) włączasz osobno ustawieniem **Tekstura skał i lasu** (domyślnie wyłączona).

- **Dotknij** węzła, aby otworzyć jego szczegóły, albo punktu trasy, aby otworzyć jego informacje.
- **Przytrzymaj** węzeł lub punkt trasy, aby go znaleźć. Widok podpowiada, o ile obrócić i pochylić telefon, telefon tyka coraz szybciej w miarę zbliżania się, a gdy trafisz w cel, raz pulsuje.
- Węzeł, którego niepewność pozycji obejmuje Twoje miejsce, nie ma sensownego kierunku, więc trafia na radar na dole. Skieruj telefon w dół, aby powiększyć radar.
- Strefy punktów trasy są obrysowane, a widok informuje, gdy jesteś w jednej z nich.
- Sesje [badania sygnału](#badanie-sygnału) pokazane na mapie są rysowane na ziemi wokół Ciebie, w tych samych kolorach, do około 300 m. Gdy badanie nagrywa, widok mówi o tym i podaje liczbę odczytów, więc możesz iść trasą i patrzeć, jak zasięg się wypełnia.

Gdy pozycja telefonu nie ma wysokości, cele są na Twoim poziomie, a widok informuje, że wysokość jest przybliżona. Bez dostępu do aparatu lub gdy telefon jest zbyt gorący, widok działa dalej jako kompas.

W przeglądarce działają mapa, mapy węzłów, ślady, mapa traceroute, mapa wyszukiwania sieci, planer i warstwy mapy. Zaimportowane pliki i wyliczone zasięgi znikają po zamknięciu karty, a plików `.kmz` nie można importować. Mapy offline i pobieranie terenu są tylko na Androidzie i komputerze.

## Punkty trasy

Punkty trasy to udostępnione miejsca warte uwagi, widoczne dla wszystkich w Twojej sieci mesh.

### Tworzenie punktu trasy

Twój węzeł musi być połączony — mapa ignoruje dotknięcie i przytrzymanie, gdy nie jest, ponieważ zapisanie punktu trasy oznacza jego rozesłanie.

1. Dotknij i przytrzymaj mapę w wybranym miejscu.
2. Wpisz nazwę i opcjonalny opis.
3. Wybierz ikonę/emoji punktu trasy.
4. Dotknij **Wyślij**, aby udostępnić go w sieci mesh.

Punkty trasy są zawsze rozsyłane do całej sieci mesh na kanale podstawowym. W przeciwieństwie do wiadomości punktu trasy nie można skierować do jednego kanału ani wysłać jako wiadomości bezpośredniej.

### Właściwości punktu trasy

| Właściwość | Opis |
|----------|-------------|
| Nazwa | Krótki identyfikator (maks. 29 znaków) |
| Opis | Opcjonalny dłuższy opis |
| Ikona | Emoji będące znacznikiem na mapie |
| Zablokowany | Jeśli zablokowany, tylko twórca może go edytować lub usunąć |
| Wygasa | Opcjonalna data i godzina automatycznego usunięcia |
| Geofence | Opcjonalny obszar alertu wejścia/wyjścia — zobacz [Geofence punktów trasy](#waypoint-geofences) |

### Wygasanie punktu trasy

Punkt trasy pozostaje, dopóki go nie usuniesz, chyba że w edytorze punktu trasy włączysz **Wygasa**. Przełącznik ustawia wygaśnięcie na osiem godzin od teraz; zmienisz to selektorami **Data** i **Godzina**. Po upływie tego czasu punkt trasy jest usuwany, co pasuje do tymczasowych znaczników, takich jak punkty zbiórki, zagrożenia lub miejsca spotkań.

Wygasłe punkty trasy są automatycznie ukrywane na mapie, aby jej nie zaśmiecały. Odliczanie do wygaśnięcia opiera się na bezwzględnym czasie, który wybrałeś, a nie na czasie liczonym od utworzenia lub otrzymania punktu trasy.

### Geofence punktów trasy

Każdy punkt trasy może też określać **geofence** — obszar alertu — aby Ty lub inni otrzymywali powiadomienie, gdy węzeł wejdzie do niego lub go opuści:

1. Ustaw **promień geofence** za pomocą gotowych chipów (lub **Wyłączony**, aby wyłączyć) albo dotknij **Ustaw obszar na mapie**, a potem mapy w miejscu, do którego ma sięgać koło wokół pineski (własny promień).
2. Po ustawieniu obszaru włącz **Powiadom przy wejściu** i/lub **Powiadom przy wyjściu**.
3. Opcjonalnie włącz **Tylko ulubione**, aby ograniczyć alerty do węzłów dodanych do ulubionych.

Ponieważ punkty trasy (i ich geofence) są rozsyłane do całej sieci mesh, domyślnie alerty dostaje tylko **twórca**. Jeśli ktoś inny udostępni Ci punkt trasy z geofence, jego widok szczegółów oferuje opcję **Powiadamiaj mnie o przekroczeniach**, dzięki której możesz też otrzymywać alerty wejścia/wyjścia.

### Zarządzanie punktami trasy

- Dotknij punktu trasy, aby zobaczyć jego nazwę, opis i promień geofence. W wersjach **Google Play** pierwsze dotknięcie otwiera dymek informacyjny znacznika — dotknij dymka, aby otworzyć sam punkt trasy
- **Zablokowane punkty trasy** może zmieniać w sieci mesh tylko węzeł, który je zablokował
- Odblokowane punkty trasy może edytować każdy członek sieci mesh, gdy jest połączony z radiem — zapisanie ponownie rozsyła punkt trasy
- Potwierdzenie usunięcia usuwa tylko Twoją kopię. Aby usunąć go także z map wszystkich innych, wybierz **Usuń dla wszystkich** w oknie usuwania; to pole pojawia się tylko dla punktu trasy, który możesz zmieniać (odblokowanego lub zablokowanego przez Ciebie) i tylko gdy jesteś połączony

## Warstwy mapy

Dotknij ikony warstw na mapie, aby otworzyć **Zarządzaj warstwami map**. Pozwala ona zaimportować własne nakładki w formacie `.kml`, `.kmz` lub GeoJSON, w tym nakładki naziemne KMZ (obrazy z georeferencją, na przykład wyeksportowane kafelki topograficzne lub lotnicze), które są nakładane w podanych granicach. Dodaj nakładkę, wybierając plik przez **Dodaj warstwę**, otwierając plik w MT_SW_APP lub udostępniając go do aplikacji z innej aplikacji. Plik otwarty lub udostępniony w ten sposób jest odrzucany, jeśli ma ponad 50 MB (10 MB dla GeoJSON). **Dodaj warstwę sieciową** zamiast tego przyjmuje nazwę oraz adres URL `https://` wskazujący plik KML lub GeoJSON (`http://` też działa na Desktopie, a na Androidzie tylko dla `localhost`); taka warstwa ma wtedy w arkuszu własny przycisk odświeżania. Arkusz przewija się jako jedna strona, więc lista warstw pozostaje w zasięgu pod długą listą pobranych regionów. W wersjach **Google Play** przycisk odświeżania na pasku narzędzi pobiera ponownie wszystkie widoczne warstwy sieciowe naraz.

Rozmiar warstwy jest ograniczony, aby chronić pamięć: warstwa GeoJSON powyżej 10 MB oraz KML lub KMZ powyżej 50 MB są odrzucane przy imporcie i nie są rysowane, a plik `.json`, który nie jest GeoJSON, jest odrzucany. W wersjach **Google Play** warstwa z większą szczegółowością, niż mapa ma miejsca na narysowanie, zostaje nienarysowana, a komunikat podaje jej nazwę.

Zaimportowane warstwy są wymienione z przełącznikiem pokazywania/ukrywania każdej z nich i opcją usunięcia. Każda warstwa — zaimportowana lub wbudowana nakładka — ma własny suwak przezroczystości, gdy jest włączona, więc nakładkę można przyciemnić, a nie tylko wyłączyć. Działa to w wersji Google Play, wersji F-Droid i na **Desktopie**, który korzysta z tego samego magazynu warstw i selektora plików.

### Site Planner

**Site Planner** szacuje zasięg radiowy nadajnika i rysuje go na mapie jako kolorową nakładkę. Otwórz go przyciskiem Site Planner na pasku narzędzi mapy lub ze strony szczegółów węzła przez **Oszacuj zasięg** (pokazywane tylko dla węzłów ze znaną pozycją). Formularz ma cztery sekcje:

- **Miejsce / nadajnik**: nazwa, szerokość i długość geograficzna, **Moc TX (W)**, **Częstotliwość (MHz)**, **Wysokość anteny (m)** i **Zysk anteny (dBi)**. Chipy, takie jak **Użyj bieżącej lokalizacji węzła** i **Użyj środka mapy**, wypełniają współrzędne.
- **Odbiornik**: **Czułość odbiornika (dBm)** i **Wysokość odbiornika (m)**.
- **Opcje symulacji**: **Maksymalny zasięg (km)**, od 1 do 150.
- **Wyświetlanie**: **Paleta kolorów**.

Dotknij **Oszacuj zasięg**, aby uruchomić obliczenia. Aplikacja liczy oszacowanie sama, modelem propagacji ITU-R P.1812 na terenie z Mapterhorn — tak samo w Google Play, F-Droid i na Desktopie. Teren pobiera się przy pierwszym szacowaniu danego obszaru, więc ten krok wymaga połączenia z siecią; jeśli się nie uda, formularz wraca z uwagą, żeby sprawdzić połączenie. Gotowe oszacowanie jest dodawane w **Zarządzaj warstwami map** jako warstwa oszacowania zasięgu, a mapa przesuwa się do niego.

### Badanie sygnału

Site Planner przewiduje zasięg, a **Badanie sygnału** go mierzy. Włącz **Nagrywaj** na dole arkusza warstw, a potem idź lub jedź z radiem. Każdy pakiet, który radio usłyszy przez LoRa, jest zapisywany z siłą sygnału (RSSI i SNR) i lokalizacją telefonu w tej chwili. Badanie tylko słucha: nic nie wysyła do sieci mesh.

![Sterowanie badaniem sygnału nagrywającym sesję, z legendą kolorów, przełącznikiem mapy cieplnej i dwiema sesjami na liście](../../assets/screenshots/map_signal_survey.png)

Każde włączenie **Nagrywaj** zaczyna nową sesję, a wyłączenie ją kończy. Sesja rysuje się na mapie w trakcie nagrywania: kolorowe kwadraty wzdłuż Twojej trasy, z których każdy oznacza najlepszy odczyt wewnątrz niego. Kwadraty mają około 50 m na poziomie ulicy i rosną przy oddalaniu, więc badanie jest widoczne w skali miasta.

- **Kolory** oceniają najlepszy SNR kwadratu względem presetu modemu, na którym nagrano sesję, tak samo jak miernik sygnału: zielony to dobry, żółty średni, pomarańczowy zły, a czerwony za słaby, by na nim polegać. Zobacz [Jak działa miernik sygnału](signal-meter).
- **Dotknij kwadratu**, aby zobaczyć jego SNR i RSSI, ile odczytów zawiera, ile węzłów tam usłyszano i kiedy przyszedł ostatni. Linie biegną od kwadratu do każdego węzła słyszanego tam bezpośrednio, w kolorze sygnału tego węzła, więc widać, który węzeł pokrywa którą ulicę. Linia kończy się tam, gdzie węzeł zgłasza swoją pozycję, z dokładnością, którą udostępnia; węzeł bez udostępnionej pozycji nie ma linii.
- **Pokaż jako mapę cieplną** zamienia kwadraty na gładką poświatę w tych samych kolorach. Każdy kolor świeci tam, gdzie trasa przeszła przez kwadraty tej oceny, więc miejsce, w którym stałeś dłużej, świeci tak samo jak to, które minąłeś w aucie. Gdy widać mapę cieplną, kwadratów nie można dotykać.
- **W [widoku AR sieci](#widok-ar-sieci)** widoczne sesje są rysowane na ziemi wokół Ciebie.
- **Sesje** są wymienione pod przełącznikiem, od najnowszej. Oko pokazuje lub ukrywa sesję na mapie, przycisk pobierania eksportuje jej odczyty do CSV w wybranym pliku, a kosz ją usuwa.

Nagrywanie jest wyłączone, dopóki go nie włączysz, i trwa, dopóki go nie wyłączysz albo aplikacja się nie zamknie, więc używa lokalizacji także wtedy, gdy aplikacja działa w tle. Odczyty są przechowywane osobno dla każdego radia. Zostają na Twoim urządzeniu, chyba że je wyeksportujesz, i wchodzą do kopii zapasowej bazy danych. Odczyt jest umieszczany tam, gdzie jest radio: według własnego GPS radia, dopóki jego ostatnia pozycja ma mniej niż 15 sekund, a w przeciwnym razie według pozycji telefonu, jeśli ma mniej niż 15 sekund i dokładność do 50 m albo wcale nie podaje dokładności. Radio ze stałą pozycją albo z GPS zgłaszającym postój jest umieszczane w tej pozycji. Dla radia połączonego przez sieć pozycja telefonu jest używana tylko wtedy, gdy radio nie zgłasza własnej, bo może być gdzie indziej. Gdy nie ma żadnej, nic nie jest zapisywane; wiersz pod **Nagrywaj** mówi, czego brakuje, z przyciskiem do nadania dostępu albo otwarcia ustawień lokalizacji. Nagrywanie jest też wstrzymane, gdy żadne radio nie jest połączone, i przez pierwsze 15 sekund po połączeniu. Badanie sygnału działa na Androidzie, iPhonie/iPadzie i komputerze. Komputer nie ma własnej lokalizacji, więc używa tylko pozycji z GPS połączonego radia; gdy radio jeszcze jej nie podało, wiersz pod **Nagrywaj** mówi, że czeka na nią.

## Udostępnianie pozycji

### Włączanie udostępniania pozycji

Twój węzeł udostępnia pozycję GPS na podstawie:
- **Interwał transmisji** — udostępnianie pozycji według stałego zegara
- **Inteligentne Pozycjonowanie** — udostępnianie dopiero po przemieszczeniu się wystarczająco daleko; **Minimalny interwał** określa najkrótszy odstęp między transmisjami, a **Minimalny dystans** to, jak daleko musisz się przemieścić
- **Położenie stałe** — publikowanie wpisanej ręcznie szerokości, długości geograficznej i wysokości zamiast odczytu z GPS
- **Tryb GPS** — **Włączony**, **Wyłączony** lub **Nieobecny** w tym sprzęcie; dostępne tylko, gdy **Położenie stałe** jest wyłączone

Zachowanie pozycji skonfigurujesz w **Ustawienia → Konfiguracja urządzenia → Pozycjonowanie**, a zapisanie restartuje węzeł. Bez połączenia ekran otwiera się tylko do odczytu, z prośbą o połączenie przed zmianą czegokolwiek. Pełną listę pól znajdziesz w [Ustawienia — Radio i użytkownik](settings-radio-user).

### Kwestie prywatności

> 🔒 **Prywatność:** Dane o pozycji są rozsyłane do wszystkich węzłów na Twoim kanale. Jeśli nie chcesz udostępniać swojej lokalizacji, ustaw **Tryb GPS** na **Wyłączony** albo użyj **Położenia stałego** w innym miejscu. Aby nadal udostępniać pozycję, nie wskazując dokładnie swojego miejsca, edytuj kanał w **Ustawienia → Kanały**, wyłącz **Precyzyjna lokalizacja** i ustaw suwak pod nią — kanał będzie wtedy publikował przybliżony obszar, pokazany jako ± odległość, zamiast dokładnego punktu. Kanał, który nie jest bezpiecznie szyfrowany (klucz jednobajtowy, klucz domyślny albo brak klucza na kanale głównym lub na dodatkowym, którego głównym jest jeden z tych), nie może przenosić dokładnej lokalizacji: przełącznik jest wyłączony z napisem „Niedostępne na kanale, który nie jest bezpiecznie szyfrowany”, a suwak zatrzymuje się na 15 bitach.

## Źródła map

Każda wersja oferuje wybór mapy bazowej na pasku narzędzi mapy. Wersje **Google Play** otwierają się na własnych typach map Google; wersje **F-Droid** i **Desktop** otwierają się na stylach wektorowych MapLibre. Niżej w wyborze map bazowych wszystkie trzy oferują te same rastrowe mapy bazowe:

| Mapa bazowa | Uwagi |
| --- | --- |
| Normalna / Satelita / Terenowa / Hybrydowy | Tylko Google Play — własne typy map Google |
| Liberty | Domyślna w F-Droid i Desktop. Wektorowa mapa ulic |
| Positron | Tylko F-Droid i Desktop. Mapa wektorowa o niskim kontraście; znaczniki węzłów pozostają na niej czytelne |
| Dark | Tylko F-Droid i Desktop. Mapa wektorowa dopasowana do ciemnych motywów |
| OpenStreetMap | Klasyczne rastrowe kafelki ulic |
| OpenTopoMap | Rastrowa mapa topograficzna |
| USGS Topo / USGS Imagery | Tylko obszar USA |
| Esri Topo / Esri Imagery | Obrazy topograficzne i satelitarne |

Nakładki można włączać na wierzchu dowolnej mapy bazowej, z arkusza warstw:

- **Radar pogodowy** — odbiciowość NOAA NEXRAD (obszar USA)
- **Cieniowanie rzeźby terenu** — rzeźba terenu z internetowego źródła kafelków, tylko w **F-Droid** i **Desktop**; Google
  Play rysuje cieniowanie z pobranego terenu offline. Przydatne do zrozumienia, dlaczego łącze
  nie działa, bo zasięg LoRa jest ograniczony przez teren

### Dodawanie własnego źródła kafelków

Dowolny punkt końcowy kafelków XYZ można dodać jako mapę bazową, w każdej wersji i na desktopie. Otwórz **Zarządzaj niestandardowymi źródłami kafelków** na dole wyboru mapy bazowej i wklej szablon adresu URL używający `{z}`, `{x}` i `{y}`
— oraz `{s}`, jeśli dostawca używa rotujących subdomen. Na przykład krajowa służba mapowa:

```text
https://wmts.geo.admin.ch/1.0.0/ch.swisstopo.pixelkarte-farbe/default/current/3857/{z}/{x}/{y}.jpeg
```

Na **Androidzie** szablon musi używać `https://`; zwykłe `http://` działa tylko dla `localhost`.

Kafelki są buforowane na dysku, więc przesuwanie mapy nie pobiera ponownie tego, co przed chwilą oglądałeś.

Na **Androidzie** ten sam ekran importuje też lokalne archiwum `.mbtiles` do pełnego użytku offline.

W **F-Droid** najpierw wybierz wektorową mapę bazową — Liberty, Positron lub Dark — ponieważ pobieranie jest zdefiniowane względem stylu wektorowego, a **Rozpocznij pobieranie** pozostaje wyłączone na mapie rastrowej. Ustaw na ekranie obszar, który chcesz mieć, a następnie dotknij **Rozpocznij pobieranie** w sekcji **Menedżer pamięci podręcznej** arkusza warstw: powstanie wstrzymana paczka obejmująca bieżący poziom przybliżenia plus dwa poziomy głębiej. Naciśnij odtwarzanie w wierszu paczki, aby ją pobrać. Gdy baza danych offline się otwiera, sekcja pokazuje pasek postępu. Jeśli nie można jej otworzyć, sekcja pokazuje **Mapy offline są niedostępne na tym urządzeniu**, a **Rozpocznij pobieranie** pozostaje wyłączone. Jeśli nie da się zapisać obszaru, sekcja pokazuje **Nie udało się zapisać tego obszaru do użytku offline**.

W **Google Play** sekcja **Menedżer map offline** w arkuszu warstw pobiera zamiast tego własne regiony offline
— wodę, drogi i granice administracyjne wyodrębnione z publicznego zbioru danych Protomaps, rysowane
bezpośrednio jako kształty mapy, a nie kafelki rastrowe. Ustaw obszar, który chcesz mieć, dotknij **Rozpocznij pobieranie**, a po
zakończeniu włącz **Pokaż na mapie**, aby go narysować. Przełącznik jest domyślnie wyłączony, żeby pobranie nie zasłaniało
mapy na żywo bez Twojej wiedzy. Bez sieci nazywa też widoczne miejsca i zbiorniki wodne. **Desktop** nie ma pobierania map bazowych offline, choć
opisany niżej teren offline działa tam bez problemu.

### Teren offline

Cieniowanie rzeźby terenu i warstwice można również pobrać do użytku offline, aby pobrany obszar nadal
pokazywał, dlaczego łącze nie działa, gdy nie ma sieci. Dane terenu pochodzą z Mapterhorn i są wskazane jako źródło na
mapie. W **Google Play** każdy pobrany region na liście **Menedżer map offline** ma przycisk **Pobierz teren**. Teren jest dołączany do tego regionu i dzieli jego limit miejsca, a obszar
zbyt duży dla terenu prosi o przybliżenie lub wybranie mniejszego regionu. Gdy teren jest pobrany, przycisk ustępuje miejsca przełącznikom **Cieniowanie rzeźby terenu** i **Warstwice**, obu wyłączonym, dopóki ich nie włączysz. Cieniowanie rysuje się z pełną siłą do jednego poziomu przybliżenia poza najgłębszym pobranym terenem w danym miejscu, zanika do połowy siły dwa poziomy dalej, a trzy poziomy dalej znika; warstwice rysują się dalej. W **Google Play** włączenie **Cieniowania rzeźby terenu** oferuje też **Cieniowanie dolin**, domyślnie wyłączone, które przyciemnia doliny i wąwozy tym mocniej, im mniej nieba widzą, niezależnie od tego, w którą stronę są zwrócone do światła. W **F-Droid** i na **Desktopie** arkusz warstw ma własną sekcję **Teren offline**: ustaw obszar, dotknij **Rozpocznij pobieranie**, a cieniowanie rzeźby terenu i warstwice będą od tej pory rysowane automatycznie z pobranych kafelków, gdy pobrany obszar jest w widoku.

### Praca offline

Nad mapą pojawia się plakietka **Offline — pokazuję dane mapy z pamięci podręcznej**, gdy urządzenie nie ma połączenia z siecią. W wersjach **Google Play**,
jeśli zaimportowałeś lokalne archiwum `.mbtiles`, mapa przełącza się na nie automatycznie w chwili,
gdy sieć znika — bez przełącznika, o którym trzeba pamiętać — i wraca po odzyskaniu połączenia, o ile
w międzyczasie sam nie wybrałeś innej mapy bazowej. W **F-Droid** pobrany obszar offline nadal się
wyświetla sam; plakietka ma tam wyłącznie charakter informacyjny. **Desktop** pobiera teren offline, ale nie paczki map bazowych,
więc plakietka jest tam także tylko informacyjna.

## Powiązane tematy

- [Węzły](nodes) — podgląd i filtrowanie listy węzłów
- [Metryki węzła](node-metrics) — jakość sygnału i historia pozycji pojedynczych węzłów
- [Lokalne odkrywanie sieci mesh](discovery) — traceroute i informacje o sąsiadach do zrozumienia topologii sieci mesh
- [Jednostki i lokalizacja](units-and-locale) — formaty wyświetlania odległości i współrzędnych

## Warstwa propagacji

W ustawieniach warstw mapy jest sekcja **Propagacja (prognoza pogody)**: kolorowa warstwa pokazuje, gdzie pogoda wydłuża zasięg radia na Twoim paśmie. Ma wybór rodzaju, suwak przezroczystości, suwak godziny (prognoza na 24 godziny) i automatyczne odświeżanie. Opis: [Funkcje MT_SW](mt-sw-features). Dane: Open-Meteo.com (CC BY 4.0). Prognoza jest pobierana dla **obszarów**: możesz dodać kilka (do 8) mniejszych, większych, dokładniejszych albo mniej dokładnych (**Dodaj obszar z tego widoku** z wyborem dokładności: zwykły, dokładny, bardzo dokładny). Obszary mogą się nakładać; tam, gdzie się nakładają, na wierzchu jest ten z gęstszą siatką. Każdy obszar możesz nazwać (pole nazwy przy dodawaniu; bez nazwy jest „Obszar 1, 2…”), a gdy jest ich kilka, na mapie widać ich obrysy. Każdy obszar usuwasz osobno przyciskiem kosza, a **Aktualizuj wszystkie obszary** pobiera wszystkie naraz, każdy w swoich granicach. Obszary są zapisywane na urządzeniu; automatyczne odświeżanie aktualizuje je wszystkie razem, gdy najstarsza prognoza ma kilka godzin.
