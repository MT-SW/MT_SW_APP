# Jak zebrać logi / How to collect logs

## Po polsku

1. Otwórz **Ustawienia → Zaawansowane → Panel debugowania**.
2. Powtórz błąd.
3. Na karcie logów aplikacji dotknij ikony pobierania i dołącz plik do [zgłoszenia](https://github.com/MT-SW/MT_SW_APP/issues/new/choose).

W przeglądarce, gdy aplikacja się nie uruchamia, dopisz do adresu strony `?log`. Na Androidzie z komputerem można też użyć `adb logcat`. Przed wysłaniem sprawdź, czy w pliku nie ma danych, których nie chcesz udostępniać. Aplikacja sama niczego nie wysyła.

## English

1. Open **Settings → Advanced → Debug Panel**.
2. Reproduce the problem.
3. On the app logs tab tap the download icon and attach the file to your [issue](https://github.com/MT-SW/MT_SW_APP/issues/new/choose).

In the browser, when the app does not start, add `?log` to the page address. On Android with a computer you can also use `adb logcat`. Before sending, check the file holds nothing you do not want to share. The app sends nothing by itself.
