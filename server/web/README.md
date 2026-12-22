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

## Wymagane: https

USB i Bluetooth działają w przeglądarce tylko przez `https` (albo `localhost`). Przed serwerem postaw serwer pośredniczący z certyfikatem, np. Caddy:

```
aplikacja.example.pl {
    reverse_proxy 127.0.0.1:8766
}
```

Gdy strona ma być pod ścieżką (np. `example.pl/aplikacja/`), pośrednik ma obciąć przedrostek (`handle_path /aplikacja/*` w Caddy).

## Logi

`logs/RRRR-MM-DD.log`, trzymane 30 dni. Tylko ostrzeżenia i błędy od osób, które się zgodziły, po usunięciu adresów, nazw, pozycji i kluczy. Adresy IP nie są zapisywane (pamiętaj, żeby wyłączyć dzienniki wejść także w serwerze pośredniczącym).

## Przeglądarki

- USB i Bluetooth: Chrome, Edge, Opera. Nie działa w Firefoksie, Safari ani na iPhonie/iPadzie.
- Połączenie po adresie IP: komputer w tej samej sieci co urządzenie; przeglądarka zapyta o dostęp do sieci lokalnej.
