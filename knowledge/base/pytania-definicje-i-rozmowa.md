# Podstawowe pytania: definicje i krótkie instrukcje

### Co to jest NodeInfo?
NodeInfo to pakiet, w którym węzeł przedstawia się innym: podaje swoją nazwę długą i krótką, model sprzętu, rolę i klucz publiczny. Dzięki niemu inni widzą Twój węzeł na liście z nazwą zamiast samego numeru. Węzeł rozgłasza NodeInfo co jakiś czas sam, a inni mogą o niego poprosić. Jeśli ktoś w sieci widzi Twój węzeł tylko jako numer, to znaczy, że jego NodeInfo jeszcze do niego nie dotarł.
Słowa: NodeInfo, node info, informacje o węźle, nazwa węzła, przedstawienie węzła, co to NodeInfo, węzeł bez nazwy
Źródło: Baza wiedzy: podstawy Meshtastic (opracowanie własne, 2026-10)

### Co to jest traceroute (wyznaczanie trasy)?
Traceroute, po polsku wyznaczanie trasy, pokazuje drogę, jaką pakiet przechodzi przez sieć mesh od Twojego węzła do wybranego: przez które węzły-przekaźniki przeszedł i jaki był sygnał (SNR) na kolejnych odcinkach. Używasz go, gdy chcesz zobaczyć, którędy docierają wiadomości albo który odcinek trasy jest najsłabszy. Trasa wyznaczona raz nie musi być taka sama następnym razem, bo sieć wybiera drogę na bieżąco.
Słowa: traceroute, wyznaczanie trasy, trasa pakietu, przekaźniki, skoki, którędy idą pakiety, co to traceroute
Źródło: Baza wiedzy: podstawy Meshtastic (opracowanie własne, 2026-10)

### Jak zmienić nazwę mojego węzła?
Nazwę swojego węzła ustawiasz w ustawieniach radia, w sekcji użytkownika: Długa nazwa (wyświetlana, do 24 bajtów w firmware 2.8 lub nowszym) i Krótka nazwa (kilka znaków, widoczna na awatarze). Po zapisaniu radio rozgłasza nową nazwę innym. Jeśli chcesz zmienić nazwę cudzego węzła tylko u siebie, na liście węzłów nadaj mu nazwę własną: to zmienia nazwę tylko w Twojej aplikacji.
Słowa: zmienić nazwę węzła, długa nazwa, krótka nazwa, nazwa własna, user, nazwa mojego węzła, awatar
Źródło: Dokumentacja aplikacji: ustawienia radia, użytkownik (sprawdzono 2026-10)

### Jak wysłać logi twórcom?
Logi zbierzesz w Panelu debugowania (Ustawienia → Zaawansowane → Panel debugowania). Ma zakładki: Pakiety, Dzienniki aplikacji i Logi urządzenia, a każda ma własny przycisk eksportu, który tworzy plik .txt. Wyeksportowany plik dołącz do zgłoszenia przez Ustawienia → Zgłoś błąd lub pomysł (nasz Discord, grupy i sieć mesh). Na GitHub zgłaszasz tylko błędy, które występują także w oryginalnej aplikacji Meshtastic.
Słowa: logi, wysłać logi, eksport logów, panel debugowania, zgłoszenie błędu, dzienniki aplikacji, logi twórcom
Źródło: Dokumentacja aplikacji: dzienniki debugowania (sprawdzono 2026-10)

### Jak pobrać model AI?
Modele nie pobierają się same. Włącz wybraną funkcję AI (asystent, tłumacz albo dyktowanie) w Ustawienia → Funkcje MT_SW. Pod przełącznikiem pojawi się mały czerwony napis „Wybierz model do zainstalowania”. Stuknij go, wybierz model na liście na dole ekranu (osobne zakładki: Asystent, Tłumacz, Dyktowanie) i pobierz. Pobranie wymaga internetu, a potem funkcja działa na urządzeniu bez internetu. Przy modelach są podane rozmiary i zalecana pamięć, a dla asystenta polecamy rodzinę Gemma.
Słowa: pobrać model, model AI, instalacja modelu, wybierz model do zainstalowania, asystent, tłumacz, dyktowanie, Gemma
Źródło: Dokumentacja aplikacji: Funkcje MT_SW, inteligentne funkcje (sprawdzono 2026-10)

### Jak ustawić pozycję ręcznie?
Jeśli węzeł nie ma GPS albo stoi w jednym miejscu, możesz dać mu stałą pozycję (fixed position). W ustawieniach pozycji włącz stałą pozycję i wpisz szerokość oraz długość geograficzną albo użyj aktualnej pozycji telefonu. Węzeł rozgłasza wtedy zapisane współrzędne, a GPS (jeśli jest) może działać według swojego interwału.
Słowa: pozycja ręcznie, stała pozycja, fixed position, współrzędne, bez GPS, ustawić pozycję, szerokość, długość geograficzna
Źródło: Baza wiedzy: ustawienia zasilania i GPS (sprawdzono 2026-10)

### Co zrobić, gdy węzeł nie łączy się z telefonem?
Sprawdź po kolei: czy Bluetooth jest włączony w telefonie i w ustawieniach radia, czy węzeł nie jest już połączony z innym telefonem lub komputerem, i czy aplikacja ma uprawnienia do Bluetooth i urządzeń w pobliżu. Potem zapomnij sparowane urządzenie w ustawieniach Bluetooth telefonu, zrestartuj radio i sparuj ponownie, wpisując PIN z ekranu radia. Gdy nadal nie działa, spróbuj połączenia przez USB albo Wi-Fi.
Słowa: nie łączy się, połączenie z telefonem, Bluetooth, parowanie, PIN, zapomnij urządzenie, restart radia, uprawnienia
Źródło: Baza wiedzy: Bluetooth i połączenie z radiem (opracowanie własne, 2026-10)

### Czy to normalne, że węzeł grzeje się podczas ładowania?
Lekkie ciepło podczas ładowania akumulatora jest normalne. Jeśli obudowa robi się gorąca, że nie da się jej trzymać, akumulator puchnie albo czuć zapach, od razu odłącz ładowanie i nie używaj tego akumulatora. Ładuj w miejscu, w którym nic się nie zapali, i nie zostawiaj ładującego się węzła bez nadzoru na całą noc.
Słowa: grzeje się, gorący, ładowanie, akumulator, Li-ion, puchnięcie, nagrzewanie, bezpieczeństwo baterii
Źródło: Baza wiedzy: akumulatory Li-ion (wiedza ogólna, opracowanie własne, 2026-10)

### Jak zmienić ikonę aplikacji?
W Ustawienia → Funkcje MT_SW jest wpis „Ikona aplikacji”. Do wyboru: Automatycznie (domyślnie), Standardowa (żółta), Ciemna (czarne tło, żółty obrys i napis), Przezroczysta i Jednokolorowa (zabarwiana). Dodatkowa opcja „Płaska ikona (bez 3D)” działa dla każdego stylu. Na iPhonie „Automatycznie” podąża za stylem ikon ustawionym w systemie; na Androidzie zmienia się ikona na ekranie głównym, a na komputerze ikona okna i Docka lub paska zadań. Przy zmianie ikony iPhone może pokazać komunikat systemu.
Słowa: ikona aplikacji, zmienić ikonę, ciemna ikona, czarna ikona, przezroczysta ikona, styl ikony, ikona na ekranie głównym
Źródło: Dokumentacja aplikacji: ikona aplikacji (sprawdzono 2026-11)

W Ustawienia → Funkcje MT_SW jest wpis „Widżet statystyk”. Widżet 4x2 na ekranie głównym iPhone'a/iPada pokazuje te same statystyki co stałe powiadomienie na Androidzie i je zastępuje; co pokazuje (cała sieć mesh albo jeden węzeł), wybiera się w wyświetlaniu adaptacyjnym na ekranie Połączenia. Dodanie: przytrzymaj ekran główny, +, „Statystyki MT_SW”. Na komputerze widżet jeszcze nie jest dostępny.
Słowa: widżet, widget, statystyki na ekranie głównym, powiadomienie stałe iPhone, ekran główny
Źródło: Dokumentacja aplikacji: widżet statystyk (sprawdzono 2026-11)

### Jak zsynchronizować statystyki między bazami różnych radii?

W Ustawienia → Funkcje MT_SW jest „Synchronizacja statystyk urządzeń”. Każde radio ma własną bazę danych; synchronizacja uaktualnia statystyki (telemetrię, pozycję) tylko tych węzłów, które znają obie bazy. Węzły znane jednej bazie nie są kopiowane do drugiej. Można ją włączyć automatycznie (działa przy łączeniu i rozłączaniu urządzenia oraz po zmianie pokazywanego) albo użyć przycisku „Synchronizuj teraz”.
Słowa: synchronizacja, synchronizować, bazy danych, statystyki węzłów, dwa radia, wiele radii

W Ustawienia → Kopia zapasowa i przywracanie jest „Dołącz dane z kopii”. Wybierasz plik kopii danych aplikacji (działa między Androidem, komputerem i iPhone/iPad); uzupełnia statystyki tylko węzłów, które zna aplikacja i kopia, bez restartu. Całą bazę na nowy telefon przenosisz przez „Przywróć dane aplikacji”.
Słowa: dołącz dane, kopia zapasowa, przenieść dane, nowy telefon, scalić bazy

W Ustawienia → Funkcje MT_SW (aplikacja na komputer) jest „Uruchamiaj z komputerem” — start aplikacji po zalogowaniu. Android startuje sam po restarcie telefonu; iPhone i iPad nie mogą.
Słowa: autostart, uruchamiaj z komputerem, start po zalogowaniu, rozruch, po restarcie

Aplikacja na komputer domyślnie działa w jednej kopii: drugie uruchomienie pokazuje okno pierwszej, więc dwie kopie nie biją się o dostęp do węzła. W Ustawienia → Funkcje MT_SW jest przełącznik „Pozwól na drugą kopię obok”, który pozwala uruchamiać kilka kopii naraz; zmiana działa od następnego uruchomienia.
Słowa: jedna kopia, druga kopia, dwie kopie, kilka kopii, drugie okno, ikona znika, bije się o węzeł, wiele instancji
Źródło: Dokumentacja aplikacji: synchronizacja statystyk urządzeń (sprawdzono 2026-11)

### Jak zmienić czcionkę tytułów i nagłówków albo ich pogrubienie?
W ustawieniach wyglądu aplikacji, w „Czcionka” i „Pogrubienie czcionki”, osobno ustawiasz zwykłe i wyróżnione teksty. Domyślnie wyróżnione teksty mają tę samą czcionkę i grubość co zwykłe.
Słowa: czcionka tytułów, nagłówki, pogrubione napisy, grubość czcionki, wyróżnione teksty
Źródło: Dokumentacja aplikacji: czcionki

### Jak powiększyć interfejs aplikacji?
Rozmiar tekstu i elementów zmieniasz w ustawieniach aplikacji przez skalowanie aplikacji: od 50% do 200%, niezależnie od ustawień telefonu. Domyślnie jest „Zgodnie z systemem”. Skrót do skalowania jest też w Ustawienia → Funkcje MT_SW. Działa także w wersji na komputer.
Słowa: powiększyć interfejs, skalowanie aplikacji, rozmiar tekstu, rozmiar czcionki, wielkość czcionki, zmienić czcionkę, większa czcionka, zoom, mniejszy interfejs, skala
Źródło: Dokumentacja aplikacji: skalowanie aplikacji (sprawdzono 2026-10)

### Jak wyłączyć (lub włączyć) automatyczne ładowanie obrazków w czacie?
Podgląd obrazków z linków w czacie jest domyślnie wyłączony. Włączasz go i wyłączasz przełącznikiem w Ustawienia → Prywatność, a ten sam przełącznik jest też w Ustawienia → Funkcje MT_SW. Aplikacja nie wysyła zdjęć przez LoRa, tylko link: odbiorca widzi podgląd, jeśli ma tę funkcję włączoną. Przed wysłaniem zdjęcia jest ostrzeżenie, że serwer ze zdjęciem jest publiczny.
Słowa: obrazki w czacie, podgląd obrazków, automatyczne ładowanie obrazków, zdjęcia przez link, prywatność, wyłączyć podgląd
Źródło: Dokumentacja aplikacji: zdjęcia przez link, prywatność (sprawdzono 2026-10)

### Jak zmienić język aplikacji?
Język aplikacji wybierasz w ustawieniach aplikacji w pozycji Język (obok pozycji Motyw i Jednostki). Domyślnie aplikacja podąża za językiem telefonu. Jednostki zależą od regionu radia, a nie od języka wyświetlania.
Słowa: język aplikacji, zmienić język, język interfejsu, polski, angielski, język wyświetlania, language
Źródło: Dokumentacja aplikacji: ustawienia aplikacji, język (sprawdzono 2026-10)

### Jak podłączyć się do radia przez Wi-Fi (sieć)?
Najpierw podłącz radio do swojej sieci: połącz się z nim przez Bluetooth lub USB, otwórz Ustawienia → Konfiguracja urządzenia → Sieć i włącz Wi-Fi. Potem w zakładce Połącz wybierz Sieć. Radio znajdziesz przez skanowanie urządzeń w sieci lokalnej albo przez Dodaj urządzenie ręcznie: wpisz adres IP radia i port (domyślnie 4403). Telefon i radio muszą być w tej samej sieci lokalnej.
Słowa: Wi-Fi, WiFi, połączenie przez sieć, TCP, adres IP, port 4403, jak podłączyć przez Wi-Fi, sieć lokalna
Źródło: Dokumentacja aplikacji: połączenia, TCP/IP (sprawdzono 2026-10)

### Jak podłączyć się do radia przez USB?
Podłącz radio do telefonu kablem USB do transmisji danych: kable tylko do ładowania nie mają linii danych i radio się nie pojawi. Aplikacja poprosi o uprawnienie USB, dotknij Zezwól, a połączenie nawiąże się samo. Telefon musi obsługiwać OTG. Gdy uprawnienie zostało odrzucone, odłącz radio i podłącz je ponownie.
Słowa: USB, kabel USB, OTG, połączenie przez USB, uprawnienie USB, jak podłączyć przez USB, port szeregowy
Źródło: Dokumentacja aplikacji: połączenia, USB (sprawdzono 2026-10)

### Co to jest zdrowie sieci (Network Health)?
Zdrowie sieci to zakładka w dolnej nawigacji, między Węzłami a Mapą. Pokazuje w jednym miejscu, jak się mają wszystkie węzły: kartę Kondycja sieci z procentem węzłów w dobrym stanie, zakładki metryk (zasilanie, sygnał, eter, środowisko, zasoby, ruch, sąsiedzi) i kolory ocen (złoty dobrze, czerwony średnio, fioletowy źle, biały bardzo źle, niebieski brak danych). Jest wyszukiwanie, sortowanie, filtr Tylko problemy oraz podsumowanie sieci z rankingami, które można zapisać jako PDF, HTML, Markdown, tekst lub CSV.
Słowa: zdrowie sieci, Network Health, kondycja sieci, kolory ocen, ranking węzłów, podsumowanie sieci, zakładka zdrowie
Źródło: Dokumentacja aplikacji: Zdrowie sieci (sprawdzono 2026-10)

### Czym różni się MT_SW_APP od oryginalnej aplikacji Meshtastic?
MT_SW_APP to aplikacja oparta na oryginalnej aplikacji Meshtastic: robi wszystko, co oryginał, i ma własne dodatki. Są to m.in. Zdrowie sieci, Mesh Link Planer, kalkulator anten, połączenia na mapie, zdalne sterowanie GPIO, diagnostyka na żądanie, Sniffer, dodatkowa telemetria (statystyki lokalne), panel debugowania z logami urządzenia, skalowanie aplikacji, motywy, wersja na komputer i opcjonalne funkcje AI: asystent, tłumacz i dyktowanie. Jest zgodna z główną siecią Meshtastic.
Słowa: czym różni się aplikacja, różnice od oryginału, oryginalna aplikacja, MT_SW_APP, nowe funkcje, dodatki, fork
Źródło: Dokumentacja aplikacji: Funkcje MT_SW (sprawdzono 2026-10)

### Czy Meshtastic działa bez internetu?
Tak. Meshtastic to sieć radiowa LoRa: węzły przekazują wiadomości między sobą drogą radiową i do tego nie potrzeba internetu ani sieci komórkowej. Internet jest potrzebny tylko do rzeczy dodatkowych, np. mostu MQTT albo pobrania aktualizacji. Telefon łączy się z węzłem przez Bluetooth, USB lub sieć lokalną.
Słowa: bez internetu, offline, brak zasięgu GSM, działa bez sieci komórkowej, internet nie jest potrzebny, Meshtastic bez internetu
Źródło: Baza wiedzy: podstawy Meshtastic (opracowanie własne, 2026-10)

### Jak podłączyć wyświetlacz OLED do własnego węzła?
Typowy wyświetlacz OLED (np. SSD1306 lub SH1106) łączy się po I2C czterema przewodami: zasilanie 3,3 V, masa, SDA i SCL do pinów I2C płytki. Firmware wykrywa wyświetlacz sam, a jego zachowanie ustawiasz w ustawieniach ekranu (czas wygaszania, karuzela, jednostki). W gotowych płytkach (np. Heltec, T-Beam) wyświetlacz jest już wlutowany.
Słowa: OLED, wyświetlacz, ekran, I2C, SDA, SCL, SSD1306, SH1106, podłączyć wyświetlacz
Źródło: Baza wiedzy: budowa własnych węzłów (wiedza ogólna, opracowanie własne, 2026-10)

### Czy MQTT jest bezpieczne?
MQTT w Meshtastic przesyła wiadomości przez internet do brokera, więc ruch przechodzi przez serwer, którego nie kontrolujesz. Dla bezpieczeństwa używaj szyfrowania TLS i własnego, zabezpieczonego hasłem brokera, a na kanałach współdzielonych przez MQTT nie wysyłaj nic poufnego. Publiczny broker społeczności jest przeznaczony do ogólnych zastosowań i testów; połączenie z nim jest szyfrowane TLS (port 8883).
Słowa: MQTT, bezpieczeństwo MQTT, broker, TLS, publiczny broker, szyfrowanie MQTT, czy MQTT jest bezpieczne
Źródło: Baza wiedzy: MQTT (sprawdzono 2026-10)

### Jak zrobić kopię zapasową konfiguracji węzła?
W aplikacji otwórz Ustawienia → Kopia zapasowa i przywracanie. Eksport konfiguracji zapisuje całą konfigurację połączonego węzła do pliku, a Import konfiguracji wczytuje zapisany plik z powrotem. Zrób kopię przed większymi zmianami albo przed aktualizacją firmware.
Słowa: kopia zapasowa, backup, eksport konfiguracji, import konfiguracji, przywrócić konfigurację, zapisać ustawienia do pliku
Źródło: Dokumentacja aplikacji: kopia zapasowa i przywracanie (sprawdzono 2026-10)

### Co to jest Meshtastic?
Meshtastic to otwartoźródłowy projekt łączności radiowej bez internetu. Małe tanie radia LoRa (węzły) przekazują sobie wiadomości tekstowe i pozycje drogą radiową, tworząc sieć kratową (mesh), a telefon łączy się z węzłem przez Bluetooth, USB lub sieć lokalną i służy za klawiaturę oraz ekran. Projekt powstał na początku 2020 roku, a jego twórcą jest Kevin Hester. Zasięg jednego łącza to zwykle od kilkuset metrów w mieście do kilkudziesięciu kilometrów w otwartym terenie.
Słowa: Meshtastic, co to jest Meshtastic, czym jest Meshtastic, projekt, sieć mesh, LoRa, łączność bez internetu, węzły
Źródło: Baza wiedzy: podstawy Meshtastic (opracowanie własne, 2026-10)

### Co to jest sieć mesh (kratowa)?
Sieć mesh (kratowa) to sieć, w której każdy węzeł może przekazać cudzą wiadomość dalej: pakiet przeskakuje z węzła na węzeł, aż dotrze do celu. Żaden pojedynczy węzeł nie jest niezbędny, a sieć sama się konfiguruje. Dzięki temu zasięg całej sieci jest większy niż zasięg jednego radia, ale każdy dodatkowy przeskok zajmuje czas antenowy, dlatego liczbę przeskoków (hop limit) się ogranicza.
Słowa: sieć mesh, sieć kratowa, mesh, przeskoki, hop limit, przekazywanie pakietów, co to jest mesh
Źródło: Baza wiedzy: podstawy Meshtastic (opracowanie własne, 2026-10)

### Co to jest LoRa?
LoRa to technika radiowa dalekiego zasięgu i bardzo małego poboru prądu: sygnał jest rozpraszany w widmie, dzięki czemu odbiornik słyszy go nawet wtedy, gdy jest słabszy od szumu. Kosztem jest mała prędkość (od setek bitów do kilku kilobitów na sekundę), więc nadaje się do krótkich wiadomości i danych z czujników, a nie do zdjęć czy rozmów. Meshtastic używa LoRa w paśmie 868 MHz w Europie.
Słowa: LoRa, co to jest LoRa, spreading factor, zasięg, małe prędkości, pasmo 868, modulacja LoRa
Źródło: Baza wiedzy: parametry LoRa (opracowanie własne, 2026-10)

### Jakie komendy obsługuje bot scyzoryk?
Bot scyzoryk to bot działający w naszej sieci na kanale MT_SW (widać go jako węzeł bot_scyzoryk, który m.in. wysyła komunikaty z pogodą). Odpowiada na wiadomości zaczynające się od słowa „scyzoryk”. Komendy, które aplikacja ma w Szybkim Czacie (przyciski S_P, S_T, S_R, S_W, S_I, S_A), to: scyzoryk pomoc, scyzoryk test, scyzoryk range, scyzoryk pogoda, scyzoryk info i scyzoryk aktualnosci. Co dokładnie zwraca każda z nich, opisuje sam bot: wyślij „scyzoryk pomoc”. To nie są komendy /ping, /test i /hello: te należą do wbudowanego ReplyBota w MT_SW_FIRMWARE, czyli do firmware radia, a nie do bota scyzoryk.
Słowa: bot scyzoryk, scyzoryk, komendy bota, scyzoryk pomoc, scyzoryk test, scyzoryk range, scyzoryk pogoda, scyzoryk info, scyzoryk aktualnosci, bot_scyzoryk, Szybki Czat, Quick Chat
Źródło: Aplikacja: domyślne szablony Szybkiego Czatu (sprawdzono 2026-10)

### Jakie komendy czatu obsługuje firmware MT_SW_FIRMWARE (ReplyBot)?
W MT_SW_FIRMWARE jest włączony ReplyBot, który odpowiada na trzy komendy wysłane do węzła: /ping (odpowiedź „pong!” z liczbą skoków, RSSI i SNR), /test (odpowiedź po polsku z odnośnikiem do komendy „scyzoryk pomoc”, bez diagnostyki sygnału) i /hello (powitanie po polsku z linkiem do mt-sw.pl). Dodatkowo węzeł odpowiada na wiadomość !!Test!! informacją o liczbie przeskoków albo o RSSI i SNR. To odpowiedzi samego radia, a nie bot scyzoryk.
Słowa: ReplyBot, /ping, /test, /hello, !!Test!!, komendy czatu, odpowiedzi automatyczne, MT_SW_FIRMWARE, pong
Źródło: MT_SW firmware: Komendy czatu i odpowiedzi automatyczne (sprawdzono 2026-10)

### Jak wyłączyć automatyczne przewijanie rozmowy z asystentem?
W asystencie dotknij ikony „i” w górnym pasku: w oknie informacji jest przełącznik „Automatyczne przewijanie do najnowszych wiadomości”. Po jego wyłączeniu nowe wiadomości pojawiają się niżej, a rozmowa zostaje tam, gdzie czytasz; przewija się tylko po wysłaniu Twojej własnej wiadomości.
Słowa: przewijanie, autoprzewijanie, przewijać samo, rozmowa skacze, nowe wiadomości, asystent, ikona i, okno informacji
Źródło: Dokumentacja aplikacji: Funkcje MT_SW, asystent (sprawdzono 2026-10)

### Jak zrobić zewnętrzny węzeł na maszcie?
Węzeł na maszcie składa się z kilku części. Radio w szczelnej obudowie (najlepiej IP65 lub lepszej) z dławikami kablowymi na każdym przejściu kabla. Antena na samym szczycie, jak najwyżej i z dala od metalowych elementów, połączona możliwie krótkim kablem dobrej jakości, bo kabel tłumi sygnał (cienki RG-58 znacznie więcej niż LMR-400). Ochrona odgromowa i uziemienie masztu oraz przepięciówka na kablu antenowym. Zasilanie z panelu słonecznego z akumulatorem i regulatorem ładowania albo kablem. Przy montażu pamiętaj o zasadach pracy na wysokości: asekuracja, dobra pogoda i nigdy podczas burzy.
Słowa: maszt, węzeł na maszcie, węzeł zewnętrzny, montaż na dachu, obudowa IP65, antena na maszcie, ochrona odgromowa, praca na wysokości
Źródło: Baza wiedzy: montaż, ochrona odgromowa, zasilanie solarne i praca na wysokości (opracowanie własne z wpisów bazy, 2026-10)

### Jakie komendy ma tłumacz i gdzie jest jego historia?
Tłumacz ma jedną komendę, którą wpisuje się w polu tekstu (z polskimi literami lub bez): /tłumacz uruchamia test tłumaczeń (te same zdania dla każdego modelu, nazwy, liczby i linki muszą zostać bez zmian). Pozostałe komendy i testy (/test, /sprzęt) są tylko w asystencie. W górnym pasku karty Tłumacz jest ikona „i” z opisem tłumacza i komendy oraz ikona zegara z historią: każda sesja (tłumaczenia razem z wynikami komend) zapisuje się na urządzeniu i można ją otworzyć, usunąć albo zacząć nową.
Słowa: tłumacz, komendy tłumacza, /tłumacz, /tlumacz, historia tłumaczeń, sesja, ikona i, zegar, test tłumaczeń
Źródło: Dokumentacja aplikacji: Funkcje MT_SW, tłumacz (sprawdzono 2026-11)

### Jak zgłosić błąd i co to jest test zgodności asystenta?
Zgłoszenie błędu lub pomysłu jest wśród funkcji MT_SW. Aplikacja sama trzyma logi z ostatnich 24 godzin. W oknie zgłoszenia wybierasz Discord, WhatsApp albo Signal i klikasz „Wyślij”: aplikacja składa paczkę z logami i na telefonie otwiera wybraną aplikację z plikiem i linkiem do grupy, a na komputerze zapisuje zip, otwiera folder i grupę. Plik wysyłasz w grupie sam. Po pierwszym pobraniu modelu asystent pyta o zgodę na test zgodności: jedno krótkie pytanie, raport /sprzęt i sprawdzenie dyktowania. Wynik trafia do jednej paczki w oknie zgłoszenia, nic nie jest wysyłane samo; test można powtórzyć z ikony „i” asystenta.
Słowa: zgłoś błąd, zgłoszenie, logi 24 godziny, paczka, test zgodności, test asystenta, dyktowanie, Discord, WhatsApp, Signal
Źródło: Dokumentacja aplikacji: Funkcje MT_SW (sprawdzono 2026-11)

### Jak wyłączyć zwijanie nagłówka w asystencie?
Ostrzeżenie i przyciski „Kopiuj całą rozmowę" i „Zapisz rozmowę" nad rozmową zwijają się, gdy przewijasz rozmowę palcem w górę, i wracają po przesunięciu w dół. Dzięki temu przy mocno powiększonym ekranie rozmowa ma miejsce. Zwijanie wyłączysz przełącznikiem w oknie informacji (ikona „i" w asystencie). Tam jest też przełącznik automatycznego przewijania rozmowy.
Słowa: nagłówek asystenta, zwijanie nagłówka, zwijany nagłówek, ikona i, przewijanie rozmowy, duży ekran, kopiuj rozmowę, zapisz rozmowę
Źródło: Dokumentacja aplikacji: Funkcje MT_SW, asystent (sprawdzono 2026-11)

### Co to jest panorama terenu w widoku sieci?
Widok sieci otwiera się najpierw jako panorama terenu: sylwetka terenu dookoła, widziana z miejsca, w którym stoisz, z naniesionymi węzłami. Domyślnie patrzy z Twojego węzła (z jego pozycją i wysokością), a przyciskiem „Z miejsca" wybierzesz telefon, inny węzeł albo własną pozycję. Węzły są rysowane jak na mapie (kolorowa plakietka z krótką nazwą): zielona obwódka oznacza węzeł nad grzbietem przed nim, czerwona – zasłonięty grzbietem. Panorama obraca się razem z telefonem (przycisk Kompas), a przyciskiem Przesuń przeciągasz mapę z góry i patrzysz z dowolnego miejsca okolicy. Przesuwasz palcem, żeby obracać widok, wybierasz zasięg (2, 5, 15, 25, 40, 80 lub 100 km) i wysokość swojej anteny; dotknięcie węzła otwiera jego szczegóły. To tylko geometria, więc węzeł w zasięgu wzroku może być poza zasięgiem radia; sprawdź to w planerze łącza. Przycisk widoku sieci jest wśród przycisków mapy, obok planera, a ikona aparatu na górze przełącza na widok z aparatem. Teren pobierany jest z internetu, ale w Opcjach panoramy (Teren offline) możesz zapisać go na urządzeniu, wybierając ile (do 100 km), wtedy panorama i planer łączy działają bez internetu.
Słowa: panorama terenu, widok sieci, horyzont, linia horyzontu, teren, węzły w zasięgu wzroku, zasłonięty węzeł, aparat, AR, Mesh HUD, widoczność węzła
Źródło: Dokumentacja aplikacji: Mapa i punkty trasy, widok sieci (sprawdzono 2026-11)

### Co to jest warstwa propagacji na mapie?
W ustawieniach warstw mapy (przycisk warstw) jest sekcja „Propagacja (prognoza pogody)”. Włączona rysuje na mapie kolorową warstwę, która pokazuje, gdzie aktualna pogoda wydłuża zasięg radia na Twoim paśmie: niebieski to normalnie, zielony trochę dalej, żółty do czerwonego dużo dalej, fioletowy to sygnał uwięziony w kanale w atmosferze. Wybierasz rodzaj (pełna skala, tylko wydłużony zasięg albo współczynnik k), ustawiasz przezroczystość suwakiem i godzinę w prognozie na 24 godziny. Prognoza jest pobierana dla obszarów: „Dodaj obszar z tego widoku” (do 8, z wyborem dokładności: zwykły, dokładny, bardzo dokładny) dodaje fragment widoczny na mapie. Obszary mogą się nakładać (na wierzchu jest dokładniejszy), każdy usuwasz osobno, „Aktualizuj wszystkie obszary” odświeża je naraz, a są zapisane na urządzeniu. „Odświeżaj automatycznie” pobiera wszystkie ponownie, gdy najstarsza prognoza ma ponad 3 godziny. To prognoza pogody, nie pomiar, i nie uwzględnia terenu ani anten; zasięg konkretnego łącza liczy planer. Dane pogodowe: Open-Meteo.com (CC BY 4.0).
Słowa: propagacja, warstwa propagacji, kanał troposferyczny, ducting, prognoza zasięgu, pogoda, refrakcja, współczynnik k, warstwy mapy
Źródło: Dokumentacja aplikacji: Funkcje MT_SW, Propagacja na mapie (sprawdzono 2026-11)

### Co planer pokazuje na mapie (budynki, odbicia od ziemi)?
Po dotknięciu „Pokaż na mapie” planer dodaje osobne warstwy, które można ukryć bez utraty planu: budynki wzdłuż trasy (szare, a te, które zasłaniają widok, na czerwono), budynki w zasięgu dla zasięgu wokół punktu (przy dużym promieniu tylko wysokie) oraz, gdy włączone są odbicia od ziemi, warstwę „Planer: odbicie od ziemi” z dwoma odcinkami odbitego promienia, punktem odbicia i zyskiem w dB. Budynki pochodzą z OpenStreetMap (© OpenStreetMap), a przełącznik „Budynki na mapie” jest w ustawieniach radia planera. Lasy i tereny zabudowane dla zasięgu zapisują się na urządzeniu, więc policzony raz zasięg działa potem bez internetu.
Słowa: planer, pokaż na mapie, budynki na mapie, odbicie od ziemi, warstwa odbicia, zasłaniające budynki, OpenStreetMap, zasięg offline, lasy
Źródło: Dokumentacja aplikacji: Funkcje MT_SW, Planer (sprawdzono 2026-11)

### Jak porównać wyniki łącza w planerze?
W planerze pod wynikiem jest karta „Porównanie wyników”. „Zapamiętaj ten wynik” zapisuje odległość, zapas w obu kierunkach, SF, częstotliwość i wysokości anten. Zmieniasz antenę, wysokość albo radio, zapamiętujesz kolejny wynik i widzisz je obok siebie. Lista ma do 12 pozycji i jest zapisana na urządzeniu, „Wyczyść listę” ją czyści.
Słowa: planer, porównanie wyników, zapamiętaj wynik, porównać anteny, porównać wysokości, zapas łącza
Źródło: Dokumentacja aplikacji: Funkcje MT_SW, Planer (sprawdzono 2026-11)

### Co nowego pokazuje panorama terenu (budynki, mgła, słońce)?
Panorama rysuje budynki z OpenStreetMap jako prawdziwe bryły: ściany widoczne pod kątem (węższe i ciemniejsze, gdy stoją bokiem), jasny dach i cienki obrys; dalsze budynki bledną jak teren. Teren ma gradient od jasnego grzbietu do ciemnej podstawy, cieniowane stoki, jasną linię grzbietu i mgłę dalszych pasm. Światło pada według prawdziwego położenia słońca w miejscu stacji (w nocy jest przygaszone). Dotknięcie grzbietu pokazuje jego odległość, wysokość n.p.m. i kąt nad horyzontem. Budynki trzeba wcześniej pobrać (opcja „Budynki” w panoramie); bez nich panorama rysuje słupki.
Słowa: panorama terenu, budynki w panoramie, bryły, mgła, słońce, grzbiet, wysokość grzbietu, cieniowanie, 3D
Źródło: Dokumentacja aplikacji: Mapa i punkty trasy, panorama terenu (sprawdzono 2026-11)

### Co pokazują karty węzłów w widżecie?
Widżet pokazuje w rogu plakietkę naszego węzła (kolor i krótka nazwa). Karty ulubionych i pozostałych węzłów przełączają się co minutę i mają po jednej stronie pełną nazwę, a po drugiej plakietkę węzła, a pod spodem baterię, sygnał, czas działania, użycie kanału, napięcie, czas od ostatniej aktywności, liczbę skoków oraz rolę i model urządzenia.
Słowa: widżet, karty węzłów, ulubione, plakietka, napięcie, skoki, ostatnia aktywność, rola, model, przełączanie
Źródło: Dokumentacja aplikacji: Funkcje MT_SW, Widżet statystyk (sprawdzono 2026-11)

### Dlaczego nie wysyła się zdjęcie w czacie (błąd 412 „uploads paused”)?
Zdjęcia w czacie idą na publiczny serwer zdjęć, nie przez LoRa. Błąd „412 uploads paused” znaczy, że główny serwer (catbox.moe) chwilowo nie przyjmuje plików. Aplikacja sama próbuje wtedy kolejnych serwisów (litterbox.catbox.moe, potem uguu.se). Zdjęcia z zapasowych serwisów wiszą krócej (72 godziny lub kilka godzin). Jeśli wszystkie serwisy odmówią, pokaże się powód i przycisk „Spróbuj ponownie”.
Słowa: 412, uploads paused, zdjęcie się nie wysyła, nie wysyła zdjęcia, catbox, litterbox, uguu, serwer zdjęć, błąd wysyłania zdjęcia
Źródło: Funkcje MT_SW: Zdjęcia przez link

### Co to jest okno „Warunki korzystania i zgoda na dane” i jak wycofać zgodę?
Przy pierwszym uruchomieniu (po instalacji, po aktualizacji i po wyczyszczeniu danych) aplikacja pokazuje okno z warunkami korzystania. Mówi ono, że dane węzłów, wiadomości, logi i statystyki mogą trafić do Internetu i być publicznie widoczne, że autorzy ich nie zbierają, nie odpowiadają za ich dalsze użycie, a zgoda oznacza zrzeczenie się roszczeń w zakresie dozwolonym prawem. Przycisk „Zgadzam się” odblokowuje się po przewinięciu tekstu do końca i 10-sekundowym odliczaniu; „Nie zgadzam się” zamyka aplikację. Datę zgody widać w „O aplikacji” → „Warunki i zgoda na dane” (tam też można przeczytać warunki ponownie; w Funkcje MT_SW jest skrót). Tekst warunków można skopiować, a po jego zmianie okno pokaże się ponownie. Zgodę wycofujesz przez „Wyczyść wszystkie dane aplikacji” w tej samej sekcji: usuwa to wszystko i zamyka aplikację.
Słowa: zgoda, warunki korzystania, regulamin, dane publiczne, odmowa zgody, wyczyść dane, reset aplikacji, wycofanie zgody, zrzeczenie roszczeń
Źródło: Funkcje MT_SW (opracowanie własne, 2026-11)

### Jak zdalnie dodać węzły do ulubionych, ignorowanych albo do listy węzłów innego urządzenia?
W szczegółach węzła, w zdalnej administracji (po nawiązaniu sesji), jest panel „Listy i kontakty na zdalnym urządzeniu”. Węzły wybierasz z własnej listy (przycisk „Wybierz z listy węzłów”, z wyszukiwaniem, wiele naraz) albo wpisujesz ID, na przykład !a1b2c3d4. Potem możesz dodać je do ulubionych lub ignorowanych zdalnego urządzenia, usunąć z tych list, zapisać jako kontakt (z nazwami z naszej listy) albo usunąć z listy węzłów zdalnego urządzenia. Aplikacja czeka na potwierdzenie z sieci. Kto już jest na zdalnych listach ulubionych i ignorowanych, widać w sekcji „Teraz na urządzeniu” (przycisk „Pobierz listy”), jeśli urządzenie ma MT_SW_FIRMWARE v3 i Twój klucz administratora.
Słowa: zdalne ulubione, zdalne ignorowane, zdalny kontakt, zdalna lista węzłów, usuń węzeł zdalnie, wybór z listy węzłów, zdalna administracja
Źródło: Dokumentacja aplikacji: Funkcje MT_SW (sprawdzono 2026-11)

### Jak pochylić mapę do widoku 3D?
Nad przyciskami powiększania i pomniejszania na mapie jest przycisk „Widok 3D”, który pochyla mapę, a dotknięty jeszcze raz prostuje ją („Widok płaski”). Mapę pochylisz też dwoma palcami przesuwanymi razem w górę lub w dół; na komputerze przeciągając z prawym przyciskiem myszy.
Słowa: widok 3D, pochylenie mapy, przechylić mapę, tryb 3D, mapa 3D, jak pochylić mapę
Źródło: Dokumentacja MT_SW_APP (opracowanie własne, 2026-11)

### Czy sterowanie GPIO w aplikacji wymaga kanału „gpio”?
W MT_SW_FIRMWARE v3 nie: sterowanie idzie przez zdalnego admina (klucze administratora), więc wystarczy włączony moduł „Zdalny sprzęt” na węźle docelowym i Twój klucz na liście kluczy administratora tego węzła. Na starszym oprogramowaniu potrzebny jest kanał „gpio” na pozycji 1 z tym samym kluczem na obu urządzeniach. W oryginalnym oprogramowaniu i starszych wersjach moduł zwraca stany pinów kanałem głównym, a nie kanałem „gpio” (znany, niepoprawiony błąd porzuconego modułu).
Słowa: GPIO, kanał gpio, zdalny sprzęt, Remote Hardware, klucz administratora, zdalny admin, MT_SW_FIRMWARE v3
Źródło: Dokumentacja MT_SW_APP (opracowanie własne, 2026-11)

### Do czego służy przycisk „Pobierz listę pinów” przy GPIO?
Pyta zdalnego admina węzła o listę pinów, które jego moduł Remote Hardware może sterować, i pokazuje je do wybrania zamiast wpisywania numeru z pamięci. Działa tylko z MT_SW_FIRMWARE v3; przy innym oprogramowaniu przycisk jest wyszarzony.
Słowa: lista pinów, GPIO, Remote Hardware, zdalny admin, MT_SW_FIRMWARE v3, dostępne piny
Źródło: Dokumentacja MT_SW_APP (opracowanie własne, 2026-11)
