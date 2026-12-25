# MT_SW_APP w przeglądarce — serwer

Na serwerze są tylko pliki aplikacji i logi diagnostyczne. Baza, wiadomości, ustawienia i kopie zostają w przeglądarce użytkownika.

## Dwie strony

| Strona | Folder ze stroną | Port |
|---|---|---|
| testowa | `test/site` | 8765 |
| publiczna | `public/site` | 8766 |

Po zbudowaniu (menu Android Studio: `webRelease`) zawartość `build/web` trafia do folderu `site` strony testowej, a po sprawdzeniu — publicznej.

```bash
python3 server.py --site test/site --logs test/logs --port 8765
```

```bash
python3 server.py --site public/site --logs public/logs --port 8766
```

## Szybkość i boty

Przy starcie serwer tworzy w folderze strony skompresowane kopie plików (`.gz`); po wgraniu nowej wersji uruchom go ponownie. Folder strony musi być dla niego do zapisu, inaczej wydaje pliki bez kompresji. Połączenia są utrzymywane, więc przeglądarka nie łączy się od nowa dla każdego pliku.

Przeciw botom: naraz pobierane są najwyżej 4 pliki firmware (kolejne dostają błąd i trzeba spróbować za chwilę), inne witryny nie mogą pobierać przez ten serwer, a diagnostyki przyjmowanych jest najwyżej 60 zgłoszeń na minutę.

## Wymagane: https

USB i Bluetooth działają w przeglądarce tylko przez `https` (albo `localhost`). Przed serwerem postaw serwer pośredniczący z certyfikatem, np. Caddy:

```
aplikacja.example.pl {
    reverse_proxy 127.0.0.1:8766
}
```

Gdy strona ma być pod ścieżką (np. `example.pl/aplikacja/`), pośrednik ma obciąć przedrostek (`handle_path /aplikacja/*` w Caddy).

## Radio w sieci bez serwera WWW (tylko lokalnie)

Przeglądarka nie łączy się sama z portem 4403. Serwer uruchomiony na własnym komputerze z `--radio-relay` pośredniczy: w aplikacji wystarczy wpisać adres IP radia i zostawić port pusty. Niczego nie zapisuje, łączy tylko z adresami sieci domowej i nie jest dla strony wystawionej publicznie (nie dodawaj tej opcji na serwerze). Tak uruchamia go `webRun`.

## Testy na Windowsie

Po rozpakowaniu paczki z `webZip` kliknij dwa razy `server\web\start-windows.bat`. Uruchomi serwer na tym komputerze (z pośrednictwem do radia) i otworzy `http://localhost:8765`. Potrzebny Python 3.10 lub nowszy. Zatrzymanie: zamknij okno. Logi trafiają do `build\web-logs`.

## Testy w sieci domowej po adresie IP (Linux bez ekranu)

Bez domeny i bez dodatkowych programów (potrzebne `python3` i `openssl`). Po rozpakowaniu paczki, w jej folderze:

```bash
python3 server/web/server.py --site build/web --logs logs --https --radio-relay
```

Serwer wypisze adres, np. `https://192.168.1.50:8765`. Przeglądarka ostrzeże o certyfikacie: „Zaawansowane”, potem „Przejdź dalej”. Z takim certyfikatem nie działają powiadomienia ani praca bez sieci. Z `--radio-relay` każde urządzenie w sieci domowej może przez tę stronę łączyć się z radiami w tej sieci, więc tylko w zaufanej sieci i nigdy z dostępem z internetu.

## Logi

`logs/RRRR-MM-DD.log`, trzymane 30 dni. Tylko ostrzeżenia i błędy od osób, które się zgodziły, po usunięciu adresów, nazw, pozycji i kluczy. Adresy IP nie są zapisywane (pamiętaj, żeby wyłączyć dzienniki wejść także w serwerze pośredniczącym).

## Przeglądarki

- USB i Bluetooth: Chrome, Edge, Opera. Nie działa w Firefoksie, Safari ani na iPhonie/iPadzie.
- Połączenie po adresie IP: komputer w tej samej sieci co urządzenie; przeglądarka zapyta o dostęp do sieci lokalnej.
