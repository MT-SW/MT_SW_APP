---
title: Widżet ekranu głównego
parent: Przewodnik użytkownika
nav_order: 20
last_updated: 2026-11-16
description: Dodaj na ekran główny widżety Statystyki MT_SW, SOS, Statystyki lokalne, Śledzenie węzła i Telemetria, aby widzieć swój węzeł i sieć jednym spojrzeniem.
aliases:
  - widget
  - home-screen-widget
  - mesh-status-widget
  - sos-widget
---

# Widżet ekranu głównego

Na Androidzie oraz na iPhonie i iPadzie MT_SW udostępnia **widżety** ekranu głównego:

- **Statystyki MT_SW** pokazuje te same statystyki co stałe powiadomienie: stan całej sieci mesh albo jednego śledzonego węzła.
- **SOS** wysyła alarm po kilku szybkich dotknięciach pod rząd.
- **Statystyki lokalne** (z oryginału): bateria, użycie kanału i czasu antenowego, węzły online, czas pracy i pakiety podłączonego urządzenia.
- **Śledzenie węzła** (z oryginału): jeden wybrany węzeł — ostatnia aktywność, bateria, skoki i sygnał.
- **Telemetria** (z oryginału): odczyty otoczenia, powietrza i zasilania z jednego węzła.
- **Wiadomości**: ostatnie rozmowy i liczba nieprzeczytanych.
- **Trasa**: ostatnia sprawdzona trasa (traceroute) tam i z powrotem, z sygnałem.
- **Mapa węzłów**: najbliższe węzły wokół Twojej pozycji (bez podkładu mapy), północ u góry.

Szybkie przyciski **Wiadomości** i **Mapa** dodasz w szybkich ustawieniach Androida, a **Wiadomości**, **Połącz** i **Mapa** w Centrum sterowania iPhone’a (iOS 18). Na iPhonie, gdy radio jest połączone, stan widać też na ekranie blokady (Live Activity; wyłączysz go w ustawieniach iPhone’a dla aplikacji).

W dwóch ostatnich węzeł wybierasz przy dodawaniu widżetu (na iPhonie przez „Edytuj widżet”). Na iPhonie i iPadzie widżety te są prostsze niż na Androidzie: pokazują listę odczytów.

Widżet statystyk pokazuje odczyty, które aplikacja już zapisała, więc działa bez połączenia z radiem i nigdy niczego nie wysyła przez sieć mesh.

## Statystyki MT_SW

Widżet pokazuje węzły online, nieprzeczytane wiadomości, baterię, czas pracy, obciążenie kanału, ruch i resztę, co zgłasza radio. Co pokazuje (całą sieć mesh albo jeden wybrany węzeł), ustawiasz w wyświetlaniu adaptacyjnym na ekranie **Połączenia**. Gdy śledzi całą sieć, co minutę przełącza się między węzłami.

## SOS

Alarm wysyła się kilkoma szybkimi dotknięciami widżetu pod rząd (odstęp między dotknięciami najwyżej 2,5 s). Przytrzymanie nie działa, bo launcher wtedy zaczyna edycję widżetu. Liczbę dotknięć ustawisz w ekranie **SOS** w sekcji „Widżet na ekranie głównym”: od 3 (domyślnie 3), żeby kieszeń nie wysłała alarmu przypadkiem. W trakcie widżet pokazuje „Dotknij jeszcze N”, a po wysłaniu „Wysłano”; dotknięcie wtedy otwiera ekran SOS z odpowiedziami. Wiadomość, kanały i węzły opisuje [SOS](mt-sw-features). Na iPhonie/iPadzie ostatnie dotknięcie otwiera aplikację, która wysyła alarm.

## Dodawanie widżetu

1. Przytrzymaj pusty obszar ekranu głównego Androida.
2. Dotknij **Widżety** i znajdź na liście **MT_SW**.
3. Przeciągnij wybrany widżet na ekran główny.
4. W razie potrzeby zmień rozmiar — układ dopasowuje się do dostępnego miejsca.

> ℹ️ **Uwaga:** Na iPhonie i iPadzie widżety dodajesz przyciskiem **+** na ekranie głównym. Na komputerze statystyki są w ikonie w zasobniku i w oknie głównym.

## Powiązane tematy

- [Węzły](nodes) — ulubione, ostatnio słyszane i szczegóły węzła
- [Połączenia](connections) — połącz się z węzłem, żeby widżet miał dane
- [Lokalne odkrywanie sieci](discovery) — obciążenie kanału i czasu antenowego w całej sieci
