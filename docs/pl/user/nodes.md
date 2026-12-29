---
title: Węzły
parent: Przewodnik użytkownika
nav_order: 4
last_updated: 2026-11-21
description: Przeglądaj, filtruj i sortuj węzły sieci mesh — szczegóły, jakość sygnału, role i szybkie akcje.
aliases:
  - node-list
  - mesh-nodes
  - peers
  - hop-histogram
  - remote-shell
  - terminal
---

# Węzły

Ekran Węzły wyświetla listę wszystkich węzłów widocznych w Twojej sieci mesh.

## Lista węzłów

Lista węzłów pokazuje każdy węzeł, który Twój węzeł usłyszał, w tym:
- **Nazwa węzła** — długa nazwa węzła albo nadana przez Ciebie nazwa własna (zobacz [Nazwy własne węzłów](#nazwy-własne-węzłów))
- **Nazwa skrócona** — 4-znakowy identyfikator
- **Jakość sygnału** — SNR, RSSI i określenie jakości, pokazywane tylko dla węzłów, które Twój węzeł usłyszał bezpośrednio. W układzie Pełnym węzeł osiągany przez przekaźnik pokazuje tutaj zamiast tego liczbę skoków; węzeł słyszany wyłącznie przez MQTT nie pokazuje żadnej z tych informacji
- **Ostatnio słyszany** — czas od ostatniej komunikacji
- **Odległość** — szacowana odległość (jeśli pozycje są udostępniane)
- **Wysokość** — wysokość z ostatniej pozycji węzła, pokazywana tylko wtedy, gdy ta pozycja ją zawiera
- **Bateria** — poziom baterii zdalnego węzła (jeśli telemetria jest włączona)

### Wybór tego, co pokazuje lista

Lista ma dwa poziomy szczegółowości, ustawiane w **Ustawienia → Układ węzła** (Node Layout). Układ **Pełny** pokazuje każde pole, które węzeł zgłosił, i ukrywa te, których nie zgłosił. Układ **Kompaktowy** mieści więcej węzłów na ekranie i pozwala samodzielnie wybrać pola — **Zasilanie**, **Czas ostatniej aktywności**, **Względny czas ostatniej aktywności**, **Odległość i kierunek**, **Skoków**, **Sygnał (tylko bezpośredni)**, **Kanał** oraz **Urządzenie i rola**. Przełącznik **Metryki środowiskowe** dotyczy obu układów. Podgląd nad przełącznikami pokazuje efekt, zanim opuścisz ekran.

### Dodatkowe dane przy węźle

Dodatkowa linia pod każdym węzłem składa się z trzech części, włączanych w **Ustawienia → Układ węzła**:

- **Metryki środowiskowe** — na górze napięcie i prąd z czujnika (z pakietu telemetrii środowiskowej lub zasilania; napięcie przy procencie baterii nie jest powtarzane), a pod nimi wszystkie czujniki pogody (temperatura, wilgotność, ciśnienie, wiatr, deszcz, światło, UV i inne). Zajmuje tyle linii, ile trzeba.
- **Dodatkowe statystyki → Eter** — z krótkimi podpisami (przy włączonym „Same ikony” bez podpisów). Węzeł z liczbą skoków pokazuje je jako same ikony od prawej strony w linii „Skoków”, bez dodatkowej linii: zajętość kanału i czas nadawania (dla węzłów innych niż Twój, bo Twój pokazuje je już wyżej) oraz szum tła (z korektą LNA, jeśli jest ustawiona).
- **Dodatkowe statystyki → Pakiety** — osobna linia przy prawej krawędzi: TX, RX, B (błędne), D (duplikaty) i Przek. (przekazane dalej).
- **Dodatkowe statystyki → Sprzęt** — osobna linia przy prawej krawędzi: procesor, zajęta pamięć (RAM), pamięć flash i PSRAM oraz siła sygnału Wi-Fi węzła.

Domyślnie wszystkie trzy opcje statystyk są włączone. Pokazywane są tylko najnowsze dane z pakietów węzła, bez historii i bez pomiarów na bieżąco; jeśli ostatni pakiet nie miał jakiejś wartości, brana jest ona z wcześniejszego. Pola, których węzeł nie wysyła, są ukryte.

Sposób pokazywania: **Strony** (jedna strona naraz; strony zmieniają się same, a przesunięcie palcem w lewo lub w prawo zmienia je ręcznie i na chwilę wstrzymuje automat) albo **Wszystko naraz**. Przełącznik **Same ikony (bez podpisów)** działa niezależnie od układu i zdejmuje też podpisy skoków i kanału na karcie węzła (w układzie pełnym); przycisk (i) obok niego pokazuje znaczenie ikon. Podgląd w ustawieniach od razu odzwierciedla wszystkie przełączniki.

### Wskaźniki stanu węzła

| Wskaźnik | Znaczenie |
|-------|---------|
| Zielony czas ostatniej aktywności | Węzeł usłyszany w ciągu ostatnich 2 godzin |
| Zwykły czas ostatniej aktywności | Węzeł nie był słyszany od ponad 2 godzin |
| Pomarańczowy czas ostatniej aktywności z przekreśloną ikoną sygnału | Nie był słyszany od zmiany ustawień LoRa Twojego węzła, więc nie można się z nim stąd połączyć |
| Przekreślona nazwa | Węzeł, który zignorowałeś |
| ⭐ Ulubiony | Węzeł oznaczony jako ulubiony. |

Nie ma osobnego poziomu „nieobecny”, ale pomarańczowy stan niedostępności ma pierwszeństwo przed
zielonym: węzeł może być online i mimo to niedostępny przy Twoich obecnych ustawieniach. Węzły znane
wyłącznie przez MQTT nigdy nie są pokazywane jako niedostępne. Pomarańczowy stan wymaga, aby Twój węzeł miał firmware 2.8.1 lub nowsze, czyli pierwsze wydanie, które zgłasza, jakie węzły usłyszał przy swoich obecnych ustawieniach LoRa.

### Kolory baterii na liście

Poziom baterii na liście węzłów ma kolor, który od razu mówi, jak jest z zasilaniem. Używamy tych samych kolorów co w całej aplikacji:

| Kolor | Poziom baterii | Znaczenie |
|-------|----------------|-----------|
| Złoty | 50% i więcej (oraz zasilanie zewnętrzne) | Dobrze |
| Czerwony | od 20% do 49% | Średnio — pora pomyśleć o ładowaniu |
| Fioletowy | poniżej 20% | Słabo — węzeł może wkrótce zniknąć z sieci |

Węzeł zasilany z zewnątrz (zasilacz, panel słoneczny) pokazuje się jako w pełni naładowany.

### Zdrowie sieci i kolory

Karta **Zdrowie sieci** pokazuje, jak radzą sobie wszystkie węzły naraz. Na górze jest pierścień z procentem węzłów w dobrym stanie, liczbą węzłów w każdym stanie i liczbą węzłów online. Każda zakładka (Zasilanie, Sygnał, Eter, Środowisko, Zasoby, Ruch, Sąsiedzi) ma ikonę w kolorze najgorszego węzła w tej zakładce.

| Kolor | Znaczenie |
|-------|-----------|
| Złoty | Dobrze |
| Czerwony | Średnio |
| Fioletowy | Źle |
| Biały (na jasnym motywie czarny) | Bardzo źle |
| Szary | Brak danych do oceny |

Limity w każdej zakładce:

- **Zasilanie** — dobrze: 50% lub więcej albo zasilanie zewnętrzne; średnio: 20–49%; źle: 5–19%; bardzo źle: poniżej 5%.
- **Sygnał** — kolor węzła wynika z poziomu szumu (noise floor), po korekcie LNA, jeśli jest ustawiona: dobrze poniżej −100 dBm; średnio od −100 do −90 dBm; źle od −90 do −80 dBm; bardzo źle od −80 dBm w górę. Duża liczba na liście to właśnie ten poziom szumu. SNR (na wykresach, w podsumowaniu i w raporcie) jest oceniany tak jak na liście węzłów, według presetu i ustawień radia — zobacz [Jak działa miernik sygnału](signal-meter).
- **Eter** (zajęcie kanału) — dobrze: poniżej 15%; średnio: 15–25%; źle: 25–40%; bardzo źle: 40% i więcej.
- **Sąsiedzi** — dobrze: 3 lub więcej; średnio: 2; źle: 1; bardzo źle: 0.
- **Środowisko, Zasoby, Ruch** — bez oceny kolorem; karta pokazuje, ile węzłów zgłasza dane.

Przycisk **Tylko problemy** zostawia na liście węzły ocenione na źle lub bardzo źle. Przycisk (i) w górnym pasku przypomina te kolory i limity dla wybranej zakładki.

Po dotknięciu węzła otwierają się jego szczegóły. Te same dane możesz tam zobaczyć na cztery sposoby — **Linia** (z kolorowymi strefami), **Zegar**, **Słupki** i **Mapa cieplna** — a dla baterii, SNR i zajęcia kanału także pasek **Czas w każdym stanie**. Ikona **Podsumowanie** w górnym pasku otwiera zbiorcze podsumowanie sieci z wykresami; można je udostępnić albo zapisać jako PDF, stronę HTML, Markdown, tekst lub CSV.

### Role węzłów

Węzły można skonfigurować z różnymi rolami, które wpływają na ich zachowanie w sieci mesh:

| Rola | Opis |
|------|-------------|
| Klient (Client) | Standardowy węzeł użytkownika końcowego |
| Klient bazowy (Client Base) | Traktuje ruch ulubionych węzłów z priorytetem Routera pomocniczego; cały pozostały ruch jak Klient |
| Klient pasywny (Client Mute) | Odbiera, ale nie retransmituje |
| Klient ukryty (Client Hidden) | Jak Klient pasywny, a dodatkowo ukrywa się na liście węzłów |
| Router | Priorytetowo przekazuje wiadomości; pozostaje wybudzony, aby przekazywać |
| Router pomocniczy (Router Late) | Węzeł infrastruktury, który retransmituje raz, ale dopiero po wszystkich pozostałych trybach (zapewnia dodatkowy zasięg) |
| ~~Router Klienta (Router Client)~~ | ⚠️ **Przestarzała** (usunięta w firmware 2.3.15) — nie można już jej wybrać; użyj Routera lub Klienta |
| ~~Repeater~~ | ⚠️ **Przestarzała** (usunięta w firmware 2.7.11) — nie można już jej wybrać; użyj Routera |
| Tracker | Zoptymalizowany pod raportowanie pozycji w regularnych odstępach |
| Czujnik (Sensor) | Zoptymalizowany pod raportowanie telemetrii |
| TAK | Współpracuje z systemami TAK (wysyła/odbiera CoT) |
| TAK Tracker | Tylko raportowanie pozycji TAK |
| Zgubiony i znaleziony (Lost and Found) | Wysyła swoją pozycję na kanał domyślny jako wiadomość tekstową w regularnych odstępach, aby pomóc odzyskać zgubiony węzeł |

### Wybór roli

Większość użytkowników powinna zostawić domyślną rolę **Klient**. Rozważ inną rolę, gdy:

- **Router** — Masz węzeł w stałym, wyniesionym miejscu z niezawodnym zasilaniem (dach, wzgórze). Routery pozostają stale wybudzone, aby przekazywać wiadomości innym, i są kluczowe dla rozszerzania zasięgu sieci mesh. Nie używaj roli Router w przenośnych węzłach zasilanych z baterii.
- **Router pomocniczy (Router Late)** — Węzeł infrastruktury, który zawsze retransmituje pakiety raz, ale dopiero po tym, jak wszystkie inne tryby routingu miały swoją kolej. Zapewnia dodatkowy zasięg dla lokalnych skupisk bez rywalizacji z głównymi routerami.
- **Klient bazowy (Client Base)** — Traktuje ruch od/do Twoich ulubionych węzłów z priorytetem Routera pomocniczego (dzięki czemu te wiadomości dostają dodatkowy zasięg przekazywania), a wszystko inne obsługuje jak zwykły Klient.
- **Klient pasywny (Client Mute)** — Chcesz odbierać ruch sieci mesh, ale nie uczestniczyć w jego przekazywaniu. Przydatne dla węzłów tylko do obserwacji albo do zmniejszenia zatłoczenia w gęstych obszarach.
- **Tracker** — Bezobsługowy węzeł, którego jedynym zadaniem jest nadawanie pozycji GPS (np. pojazd, zwierzę lub mienie). Śpi między transmisjami, aby oszczędzać baterię.
- **Czujnik (Sensor)** — Bezobsługowy węzeł raportujący telemetrię środowiskową (temperatura, wilgotność, jakość powietrza). Podobny profil zasilania jak Tracker.
- **TAK / TAK Tracker** — Potrzebne tylko przy współpracy z systemami ATAK/WinTAK. Szczegóły w [Integracja TAK](tak).

> 💡 **Wskazówka:** Sieć mesh działa najlepiej, gdy większość węzłów to **Klient** lub **Router**. Zbyt wiele węzłów Klient pasywny zmniejsza odporność sieci; zbyt wiele Routerów w gęstym obszarze może powodować zatłoczenie. Dobra zasada: jeden Router na 5–10 Klientów w Twojej okolicy.

## Nazwy własne węzłów

Każdemu węzłowi możesz nadać lokalną nazwę własną, która zastępuje jego długą nazwę na liście węzłów, w szczegółach węzła, w wiadomościach, powiadomieniach, na mapach i w widżecie śledzenia węzła. Ustawisz ją z menu długiego dotknięcia węzła (**Ustaw nazwę własną**) albo z karty **Nazwa własna** w szczegółach węzła. Zapisanie pustej nazwy ją usuwa. Nazwa może mieć do 36 bajtów UTF-8, tyle samo co w aplikacji na iPhone'a.

Awatar zawsze pokazuje krótką nazwę rozgłaszaną przez węzeł. Gdy nazwa własna jest ustawiona, szczegóły węzła pokazują rozgłaszaną długą nazwę w wierszu **Długa nazwa** pod nazwą, więc prawdziwa nazwa nadal jest widoczna.

Nazwy własne są zapisane tylko na tym urządzeniu. Nigdy nie są wysyłane przez sieć mesh ani przekazywane innej aplikacji, więc kody QR, udostępnianie kontaktu, otwieranie pozycji w aplikacji map oraz eksporty wiadomości, bazy węzłów i GPX używają prawdziwej nazwy węzła. Kopie zapasowe aplikacji zawierają nazwy własne, tak samo jak notatki. Usunięcie węzła usuwa też jego nazwę własną.

Własny węzeł też może mieć nazwę własną, z jego karty **Nazwa własna**. Pozycja **Edytuj nazwę** w menu długiego dotknięcia własnego węzła robi coś innego: zmienia nazwę, którą węzeł rozgłasza wszystkim.

### Wskaźniki bezpieczeństwa

Każdy węzeł ma jedną ikonę bezpieczeństwa obok nazwy na liście węzłów. Dotknij jej, aby przeczytać, co oznacza, i wybierz **Pokaż wszystkie znaczenia** (Show All Meanings) w tym oknie, aby zobaczyć pełną legendę. Ekran szczegółów pokazuje ten sam stan słowami, jako wiersz **Bezpieczeństwo**, który otwiera to samo okno.

| Ikona | Znaczenie | Pokazywana dla |
|------|---------|-----------|
| Osoba z tarczą z ptaszkiem (zielona) | **Zweryfikowany kontakt** — zweryfikowałeś klucz tego węzła osobiście, wymieniając się kodami QR kontaktu, więc jego tożsamość jest potwierdzona. Najsilniejsze zaufanie, jakie pokazuje lista. Twój własny podłączony węzeł też ją ma | Dowolna wersja firmware |
| Ikona węzłów z tarczą z ptaszkiem (zielona) | **Podpisany węzeł** — ten węzeł podpisuje swoje transmisje kluczem tożsamości, więc jego tożsamość jest spójna w czasie, ale nie zweryfikowałeś go osobiście. W firmware 2.8 ikona pojawia się już na podstawie samej wersji, zanim usłyszysz jakąkolwiek podpisaną transmisję | Firmware 2.8 lub nowsze oraz każdy węzeł, którego podpisaną transmisję Twój węzeł zweryfikował |
| 🔒 Zamknięta kłódka (zielona) | **Szyfrowanie kluczem publicznym**: klucz publiczny jest zapisany i zgadza się, więc wiadomości bezpośrednie do tego węzła są szyfrowane, chyba że Twój własny węzeł ma licencję | Firmware starsze niż 2.8 lub brak zgłoszonej wersji |
| 🔓 Otwarta kłódka (żółta) | **Brak klucza publicznego**: nie otrzymano klucza publicznego tego węzła, więc nie można wysyłać mu wiadomości bezpośrednich, chyba że Twój własny węzeł ma licencję. Użyj **Poproś o informacje użytkownika** na stronie szczegółów węzła, aby o niego poprosić | Firmware starsze niż 2.8 lub brak zgłoszonej wersji |
| Przekreślony klucz (czerwony) | **Niezgodność klucza publicznego** — po zapisaniu klucza dla tego węzła nadszedł inny klucz. Zbadaj sprawę, zanim zaufasz | Dowolna wersja firmware |

Każdy węzeł z firmware 2.8 lub nowszym podpisuje swoje transmisje, więc w tym firmware stan podpisany jest stanem podstawowym, a kłódki nie są pokazywane.

Wiadomości bezpośrednie używają szyfrowania kluczem publicznym, więc Twój węzeł potrzebuje klucza publicznego drugiego węzła, zanim będzie mógł wysłać wiadomość. Odmawia wysłania zamiast przechodzić na szyfrowanie kanału. Węzeł z licencją (Ham) nie potrzebuje klucza: nigdy nie szyfruje, więc jego wiadomości bezpośrednie wychodzą bez szyfrowania, a przyjmuje je tylko węzeł z licencją. Klucze przychodzą wewnątrz informacji o węźle, dlatego otwarta kłódka zwykle znika sama, gdy ten węzeł zostanie poprawnie usłyszany.

Niezgodność nigdy nie zastępuje klucza, który już masz. Aplikacja zachowuje pierwszy zapisany klucz i odrzuca nowy, tak jak robi to firmware, aby przypadkowa lub wroga informacja o węźle nie mogła po cichu zepsuć szyfrowanych wiadomości do kontaktu. Aby usunąć niezgodność, najpierw potwierdź innym zaufanym kanałem, że zmiana klucza była zamierzona — powoduje ją na przykład reset do ustawień fabrycznych. Następnie dotknij i przytrzymaj węzeł, wybierz **Usuń** i pozwól obu węzłom ponownie wymienić się kluczami, gdy Twój go usłyszy.

## Szybkie akcje

Z listy węzłów możesz:
- **Dotknąć** węzła, aby zobaczyć jego stronę szczegółów
- **Dotknąć i przytrzymać**, aby wywołać szybkie akcje:
  - **Ustaw nazwę własną**, aby nadać węzłowi [nazwę lokalną](#nazwy-własne-węzłów)
  - **Dodaj do ulubionych** lub **Usuń z ulubionych**
  - **Wycisz powiadomienia** lub **Włącz powiadomienia**, pokazywane dopiero wtedy, gdy Twój własny węzeł zgłosi firmware 2.7.18 lub nowsze
  - **Wiadomość**, aby otworzyć wiadomość bezpośrednią
  - **Śledzenie trasy**, które pokazuje **Trasa za** *N* **s** i jest wyłączone na 10 sekund po każdym żądaniu traceroute
  - **Otwórz kompas** (dla węzła z pozycją)
  - **Otwórz widok sieci** (dla węzła z pozycją, na telefonie, który go obsługuje) — zobacz [widok AR sieci](map-and-waypoints#widok-ar-sieci)
  - **Ignoruj** lub **Usuń z ignorowanych**
  - **Usuń**

Gdy węzeł jest ignorowany, jego akcje ulubionych, wiadomości, śledzenia trasy i usuwania są wyłączone.

Jeśli dotkniesz i przytrzymasz **własny węzeł**, dostaniesz osobne menu, tylko z tymi akcjami, z których każda pojawia się tylko wtedy, gdy węzeł jest połączony:

- **Status aktualizacji** otwiera ekran ustawień Użytkownika z kursorem już w polu Status Message. Wymaga firmware 2.7.20 lub nowszego z dołączonym modułem Status Message. Samo pole opisano w [Ustawienia — Radio i użytkownik](settings-radio-user).
- **Edytuj nazwę** otwiera [Ustawienia - Radio i użytkownik](settings-radio-user), gdzie zmieniasz nazwę, którą węzeł rozgłasza wszystkim.
- **Udostępnij kontakt** otwiera [okno kontaktu](#udostępnianie-kontaktu), na firmware 2.6.8 lub nowszym.

## Udostępnianie kontaktu

Na ekranie szczegółów węzła dotknij **Udostępnij kontakt**, aby uzyskać link i kod QR tego węzła. W tym samym oknie **Udostępnij link** otwiera systemowe menu udostępniania Androida z dołączonym obrazkiem kodu QR (na komputerze kod można zapisać jako plik PNG), **Zapisz na tagu NFC** zapisuje go na zapisywalnym tagu NFC, a **Kopiuj** umieszcza go w schowku. Gdy to okno jest otwarte i przed Tobą, telefon oferuje też ten sam link każdemu czytnikowi NFC, więc ktoś może przejąć kontakt, przykładając swój telefon do Twojego, bez żadnego tagu.

Udostępnienie w ten sposób własnego kontaktu oznacza go jako zweryfikowany osobiście, więc osoba, która go zaimportuje, zobaczy ikonę **Zweryfikowany kontakt**, a nie ikonę podpisanego węzła. Przekazanie cudzego kontaktu dalej przekazuje tylko to, co Twoja aplikacja już o nim zapisała.

Aby dodać cudzy kontakt, użyj przycisku importu na liście węzłów i wybierz **Skanuj kod QR udostępnionego kontaktu**, **Skanuj udostępniony kontakt (NFC)** albo **Wpisz URL udostępnionego kontaktu**. Aplikacja prosi o potwierdzenie przez **Zaimportować udostępniony kontakt?** i ostrzega, gdy kontakt jest już Twoim kontaktem.

### Drukowanie plakietki z nazwą

W tym samym oknie **Drukuj etykietę** drukuje kontakt jako plakietkę na drukarce Niimbot D110 (etykiety 12 mm) albo B1 (etykiety o szerokości 50 mm) (Android, komputer, iPhone/iPad). Na plakietce są kod QR, krótka i długa nazwa oraz identyfikator węzła. Przed drukiem widać podgląd; wybierz długość etykiety (D110: 30 albo 40 mm; B1: 30 mm, 50 mm okrągła albo 80 mm; układ dla B1 pojawia się po pierwszym połączeniu z tą drukarką), włącz drukarkę, zamknij aplikację Niimbot i wybierz drukarkę z listy. Zbyt długa nazwa jest przycinana.

## Filtrowanie i sortowanie

### Wyszukiwanie tekstowe

Wpisz tekst w polu **Filtr**, aby filtrować węzły według nazwy długiej, nazwy skróconej, identyfikatora węzła (szesnastkowo lub dziesiętnie) albo statusu. Lista aktualizuje się w trakcie pisania, a linia nad polem podaje liczbę węzłów online, pokazanych i wszystkich.

### Przełączniki filtrów

Przycisk sortowania na końcu pola wyszukiwania otwiera menu z opcjami sortowania pod **Sortuj według** i z tymi przełącznikami pod **Filtruj według**.

| Filtr | Opis |
|--------|-------------|
| **Schowaj nieaktywne węzły** | Pokazuje tylko węzły usłyszane w ciągu ostatnich 2 godzin |
| **Pokaż tylko bezpośrednie węzły** | Pokazuje tylko węzły, które Twój węzeł usłyszał bezpośrednio przez LoRa, bez przekaźnika pomiędzy. Węzły słyszane przez MQTT są pominięte |
| **Pokaż nierozpoznane** | Pokazuje węzły, które nie wysłały jeszcze informacji o użytkowniku. **Domyślnie włączone**, więc węzeł usłyszany przed nadejściem jego informacji pozostaje widoczny; takie węzły mają plakietkę oznaczającą niekompletność i nie można wysyłać im wiadomości bezpośrednich, dopóki ich informacje o użytkowniku nie przyniosą klucza publicznego |
| **Wyklucz infrastrukturę** | Ukrywa węzły o rolach infrastrukturalnych (Router, Router pomocniczy, Klient bazowy i dawne węzły Repeater) oraz każdy węzeł, któremu nie można wysłać wiadomości, niezależnie od roli |
| **Wyklucz MQTT** | Ukrywa węzły słyszane wyłącznie przez most internetowy MQTT |
| **Wyklucz nieusłyszane węzły** | Ukrywa węzły, których Twój węzeł nie słyszał od zmiany swoich ustawień LoRa. Domyślnie wyłączone i nie robi nic, dopóki Twój węzeł nie ma firmware 2.8.1 lub nowszego |
| **Pokaż tylko podpisane węzły** | Pokazuje tylko węzły, których podpisane transmisje Twój węzeł faktycznie usłyszał i zweryfikował. Bardziej rygorystyczne niż ikona: węzeł z firmware 2.8 jest pokazywany jako podpisany na podstawie wersji firmware, zanim nadejdzie jakakolwiek podpisana transmisja, a kontakt zweryfikowany osobiście na starszym firmware nie jest w ogóle podpisany |
| **Pokaż tylko szyfrowane węzły** | Pokazuje węzły z pasującym kluczem publicznym, którego potrzebuje zaszyfrowana wiadomość bezpośrednia. Węzeł z niezgodnością klucza jest wykluczony |
| **Pokaż tylko ignorowane węzły** | Zastępuje listę węzłami, które zignorowałeś. Wszystkie pozostałe węzły są ukryte, gdy to jest włączone, a u góry listy pojawia się baner umożliwiający powrót |

### Węzły nie słyszane przy Twoich obecnych ustawieniach

Gdy ustawienia LoRa Twojego węzła się zmieniają — inny preset, region lub slot częstotliwości — węzły
słyszane przy starych ustawieniach nadal są na liście, ale nie można się już z nimi połączyć. Przy firmware 2.8.1 lub nowszym aplikacja oznacza je
pomarańczowym czasem ostatniej aktywności i przekreśloną ikoną sygnału oraz pokazuje u góry listy baner:
**N węzłów nie słyszanych od zmiany ustawień**. Licznik pomija Twoje ulubione, Twój własny węzeł i węzły słyszane tylko przez MQTT.

Baner oferuje dwie akcje:

- **Zachowaj** zamyka baner i zostawia wszystkie węzły na miejscu. Aplikacja pamięta ten wybór dla każdego z tych węzłów, więc baner wraca tylko dla węzłów, których nie zachowałeś. Zachowany węzeł, który Twój węzeł znów usłyszy, jest zapominany i po późniejszej zmianie ustawień jest liczony od nowa.
- **Usuń** prosi o potwierdzenie, a potem kasuje każdy węzeł policzony przez baner.

**Usuń** to masowe usuwanie bez możliwości cofnięcia, więc użyj **Zachowaj**, jeśli spodziewasz się powrotu
do starych ustawień. Usunięte węzły pojawiają się ponownie, jeśli Twój węzeł znów je usłyszy.

Filtr **Wyklucz nieusłyszane węzły** ukrywa je w ten sam sposób, ale niczego nie usuwa.

### Opcje sortowania

| Sortowanie | Opis |
|------|-------------|
| **Aktywność** | Najpierw ostatnio słyszane węzły |
| **Nazwa** | Według długiej nazwy węzła |
| **Dystans** | Najpierw najbliższe węzły (wymaga udostępniania pozycji) |
| **Liczba skoków** | Najpierw najmniej skoków przez przekaźniki |
| **Kanał** | Pogrupowane według indeksu kanału |
| **Przez MQTT** | Pogrupowane: przez MQTT i słyszane przez węzeł |
| **Przez ulubione** (domyślne) | Najpierw ulubione węzły, potem reszta |

## Węzły na skok

Dotknij ikony histogramu skoków na pasku aplikacji listy węzłów, aby otworzyć **Węzły na skok**, wykres słupkowy pokazujący, ile węzłów znajduje się na każdej odległości w skokach (0 = bezpośrednio, 1 = jeden przekaźnik dalej itd.). Przefiltruj wykres do okna ostatnio słyszanych — **Wszystkie**, **1 godzina**, **8 godzin** lub **24H** — aby porównać ostatnią godzinę z dłuższym okresem i ocenić, jak ruchliwa i rozległa jest Twoja lokalna sieć mesh.

## Szczegóły węzła

Dotknięcie węzła otwiera widok szczegółów z pełnymi informacjami. Pełne informacje o metrykach i telemetrii znajdziesz w [Metryki węzła](node-metrics).

Jakość sygnału jest oceniana względem Twojego presetu modemu. Ten sam SNR może być dobry na presecie dalekiego zasięgu, a słaby na szybszym. Kolory SNR w traceroute i informacjach o sąsiadach również używają tego presetu. Tekst RSSI ma własne kolory siły sygnału; wpływa na ocenę jakości tylko wtedy, gdy dostępny jest też odczyt poziomu szumu.

Karta Szczegóły zawiera nazwę skróconą węzła, rolę, status, identyfikatory, czas ostatniej aktywności, liczbę skoków, czas pracy, SNR i RSSI, rodzaj łącza, którym był ostatnio słyszany, stan **Bezpieczeństwo** oraz klucz publiczny:

![Sekcja szczegółów węzła](../../assets/screenshots/nodes_detail_section.png)

Wbudowane wskaźniki stanu pokazują najważniejsze metryki na pierwszy rzut oka:

| Wskaźnik | Zrzut ekranu |
|-----------|------------|
| Jakość sygnału | ![Sygnał](../../assets/screenshots/nodes_signal_info.png) |
| Poziom baterii | ![Bateria](../../assets/screenshots/nodes_battery_info.png) |
| Liczba skoków | ![Skoki](../../assets/screenshots/nodes_hops_info.png) |
| Ostatnio słyszany | ![Ostatnio słyszany](../../assets/screenshots/nodes_last_heard.png) |
| Odległość | ![Odległość](../../assets/screenshots/nodes_distance_info.png) |

### Status wsparcia sprzętu

Gdy sprzęt węzła zostanie rozpoznany, widok szczegółów podaje nazwę urządzenia i oznacza jego status wsparcia, pobrany z rejestru urządzeń oryginału, a nie z aplikacji:

| Oznaczenie | Znaczenie |
| --- | --- |
| Rozeta (zielona) | **Wspierany** — sprzęt aktywnie wspierany przez projekt oryginału |
| Klucz francuski (błękitny) | **Sprzęt niezależnego producenta** — zbudowany i przetestowany przez niezależnego producenta, pokazywany jako osobny szczebel niezależnie od tego, czy projekt już go awansował |
| Niezweryfikowany (czerwony) | **Wspierany przez społeczność** — sprzęt, którego projekt aktywnie nie wspiera, w tym starsze płytki |

Etykieta zawsze towarzyszy oznaczeniu, więc status nigdy nie jest przekazywany samym kolorem.

### Model 3D urządzenia

Gdy internetowy flasher Meshtastic ma model 3D sprzętu węzła, obrazek urządzenia na ekranie szczegółów ma plakietkę 3D. Dotknij jej, aby otworzyć model na pełnym ekranie, gdzie przeciągnięcie go obraca. W wersjach Google Play **Zobacz w swojej przestrzeni** stawia model na prawdziwej powierzchni w prawdziwym rozmiarze przez ARCore, a na Androidzie 10 i nowszym przycisk migawki zapisuje widok w Pictures/MT_SW. Wersje F-Droid i na komputer pokazują model bez widoku AR.

Model można też obracać w przeglądarce oraz na iPhonie i iPadzie, również bez widoku AR.

Przycisk banana (**Banan dla porównania skali**) stawia obok urządzenia banana w prawdziwym rozmiarze, w przeglądarce modelu i w widoku AR. Banan ma 185 mm (7,3 cala) wysokości, więc pokazuje, jak duże jest urządzenie. Przy każdym otwarciu modelu jest wyłączony.

### Linki do urządzeń („Chcę taki”)

Gdy sprzęt węzła zostanie rozpoznany, widok szczegółów pokazuje zwijaną sekcję **„Chcę taki”** z linkami do miejsc, gdzie można kupić to urządzenie lub dowiedzieć się o nim więcej: strona produktu producenta, warianty produktu i oferty regionalnych sklepów (takich jak AliExpress, Amazon i wspierani sprzedawcy), przefiltrowane do Twojego kraju. Każdy link otwiera się przez usługę przekierowań `msh.to`. Urządzenia bez pasujących linków nie pokazują tej sekcji.

Pełny, przeglądalny katalog wszystkich linków jest też dostępny w **Ustawienia → Linki urządzenia**. Pozycja jest ukryta, gdy ustawienia są otwarte dla zdalnego węzła.

Niektóre z tych linków są linkami afiliacyjnymi. Oba miejsca informują o tym nad linkami: linki do produktów mogą być afiliacyjne, a zakupy mogą przynosić twórcom oryginału prowizję.

### Zdalny terminal

**Otwórz terminal**, w karcie **Zarządzanie** węzła, otwiera powłokę na węźle z Linuksem uruchamiającym `meshtasticd` 2.8.2 lub nowszy, przesyłaną przez sieć mesh. Węzeł akceptuje ją tylko od węzła, którego klucz publiczny jest na jego liście **Bezpieczeństwo → Klucz administratora**, tej samej, której używa zdalne zarządzanie. Aplikacja najpierw rozpoczyna tę sesję administracyjną, jeśli jej nie ma, a tytuł karty pokazuje, czy jest aktywna. Wiersz może się pojawić na każdym węźle `meshtasticd`, zanim aplikacja pozna jego wersję firmware; starszy węzeł odrzuca powłokę przy otwieraniu. Terminal zajmuje całe okno. Powłoka jest wyłączona, dopóki operator węzła jej nie włączy: `DMShell: true` w sekcji `Security` pliku `config.yaml`. Jeśli węzeł nigdy nie odpowie, ekran informuje o tym po minucie; węzeł z wyłączoną powłoką nie odpowiada wcale.

Sieć mesh przenosi kilkaset bajtów na sekundę i terminal jest zbudowany z myślą o tym:

- Gdy węzeł odeśle echem pierwszy znak wiersza, to, co wpisujesz, pojawia się **podkreślone** przy kursorze, dopóki węzeł nie odeśle echa. Przy znaku zachęty, który nie robi echa, np. przy haśle, nic z tego, co wpisujesz, nie jest pokazywane; w trybie liniowym pole poleceń maskuje tekst i nie zapisuje go w historii.
- Podtytuł pokazuje zmierzony czas odpowiedzi. Gdy węzeł przestaje odpowiadać, wiersz u góry terminala podaje, jak dawno był ostatnio słyszany.
- Dwa rzędy dodatkowych klawiszy dają **ESC**, **TAB**, strzałki, **HOME**, **END**, **PGUP** i **PGDN**. **CTRL** i **ALT** są lepkie: dotknij raz, aby zadziałały na następny klawisz, dwa razy, aby zablokować, trzeci raz, aby zwolnić. **CTRL** a potem **c** przerywa uruchomione polecenie. Ctrl i Alt klawiatury sprzętowej działają jak zwykle.
- **Tryb liniowy** (Line mode), w menu **⋮**, daje pole poleceń: każde polecenie jest wysyłane jedną transmisją, **↑** i **↓** przywołują wcześniejsze polecenia bez pytania węzła, a podpowiedzi oferują typowe polecenia dla hosta `meshtasticd`. To najtańszy sposób użycia powłoki w zajętej sieci mesh.
- Menu **⋮** pozwala też wklejać ze schowka i zmieniać rozmiar tekstu.

Kolory, wiersze postępu i `clear` wyświetlają się tak jak w terminalu na komputerze. Programy pełnoekranowe, takie jak `vi` czy `top`, przerysowują cały ekran przy każdym klawiszu, czego sieć mesh nie uniesie, więc terminal pokazuje wtedy komunikat.

## Gdy nie widać żadnych węzłów

Lista pozostaje pusta, dopóki Twój węzeł nie usłyszy innego węzła.

- **Brak podłączonych urządzeń** — aplikacja nie jest połączona z węzłem. Zobacz [Połączenia](connections).
- **Wyszukiwanie węzłów** — węzeł jest połączony i nasłuchuje, ale nic jeszcze nie dotarło. Sprawdź, czy jego region i preset modemu zgadzają się z siecią mesh wokół Ciebie, i zostaw włączone **Pokaż nierozpoznane**, aby węzeł, który nie wysłał jeszcze swojej nazwy, nadal się pojawiał. Zobacz [Ustawienia — Radio i użytkownik](settings-radio-user).
- Brakuje oczekiwanego węzła — sprawdź przełączniki filtrów. **Pokaż tylko bezpośrednie węzły**, **Wyklucz MQTT** i **Wyklucz infrastrukturę** ukrywają po całej kategorii węzłów.

## Zobacz także

- [Metryki węzła](node-metrics) — szczegółowe panele telemetrii każdego węzła
- [Wiadomości i kanały](messages-and-channels) — wyślij wiadomość bezpośrednią do węzła
- [Mapa i punkty trasy](map-and-waypoints) — zobacz pozycje węzłów na mapie
- [Odkrywanie lokalnej sieci mesh](discovery) — traceroute i informacje o sąsiadach do badania topologii
- [Miernik sygnału](signal-meter) — zrozum, co oznaczają paski sygnału
