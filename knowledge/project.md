# MT_SW – cały projekt / the whole project

PL: MT_SW to regionalny projekt sieci mesh LoRa dla Świętokrzyskiego (strona: mt-sw.pl). Autorzy: Spontaniczne Majsterkowanie i cheaterenator. Projekt ma trzy własne części w organizacji MT-SW na GitHubie: aplikację (MT_SW_APP, ta aplikacja – fork aplikacji Meshtastic na Androida i komputer), firmware (MT_SW_FIRMWARE – fork oficjalnego firmware Meshtastic) oraz integrację z Home Assistant (MT_SW_INTEGRATION). Protobufów (MT_SW_PROTOBUFS) na razie nie rozwijamy: korzystamy z oryginalnych. MT_SW nie omija głównej sieci Meshtastic: stawia na niektóre własne rozwiązania, ale dba też o pełną kompatybilność z główną siecią, więc urządzenia i aplikacje MT_SW normalnie współpracują z oficjalnymi. Szczegóły części są w kolejnych dokumentach: firmware, integration, a o aplikacji w instrukcji i liście zmian.

EN: MT_SW is a regional LoRa mesh project for the Świętokrzyskie region (site: mt-sw.pl). Authors: Spontaniczne Majsterkowanie and cheaterenator. It has three parts of its own in the MT-SW GitHub organisation: the app (MT_SW_APP, this app – a fork of the Meshtastic Android and desktop app), the firmware (MT_SW_FIRMWARE – a fork of the official Meshtastic firmware) and the Home Assistant integration (MT_SW_INTEGRATION). The protobufs (MT_SW_PROTOBUFS) are not developed for now: the original ones are used. MT_SW does not bypass the main Meshtastic network: it bets on some solutions of its own but also keeps full compatibility with the main network, so MT_SW devices and apps work normally with the official ones. Details of the parts are in the following documents: firmware, integration; the app is described by the user guide and the change list.

PL: Ustawienia sieci mesh w województwie świętokrzyskim: oficjalny preset Narrow Fast, region EU_N_868, częstotliwość 869,44165 MHz. MT_SW nie ma własnego presetu ani regionu – to oficjalne ustawienia Meshtastic. Firmware MT_SW domyślnie startuje z presetem Narrow Fast, ale region trzeba wybrać.

EN: Settings of the mesh network in the Świętokrzyskie region: the official Narrow Fast preset, region EU_N_868, frequency 869.44165 MHz. MT_SW has no preset or region of its own – these are official Meshtastic settings. MT_SW firmware starts with the Narrow Fast preset by default, but the region still has to be chosen.

## Nowości v6 (2.8.6)

- Etykiety z kodem QR na drukarce Niimbot D110 lub B1 (Bluetooth): przycisk „Drukuj etykietę” przy udostępnianiu kontaktu i kanałów oraz na karcie połączonego urządzenia. Android, komputer, iPhone/iPad. Źródło: kod aplikacji.
- Tryb przezroczysty (urządzenie jako surowy modem LoRa dla innego programu): aplikacja ostrzega, nie wysyła wiadomości i pozwala wyłączyć tryb. Źródło: kod aplikacji.
- Czerwona otwarta kłódka przy wiadomości prywatnej: przyszła zaszyfrowana kluczem kanału, nie kluczem publicznym. Źródło: kod aplikacji.
