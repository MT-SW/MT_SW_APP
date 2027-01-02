---
title: Firmware Updates
parent: User Guide
nav_order: 13
last_updated: 2026-12-18
description: Update your node's firmware over Bluetooth, Wi-Fi, or USB — OTA process, version channels, pre-flight checks, and recovery.
aliases:
  - firmware
  - update
  - ota
  - flash
---

# Firmware Updates

Keep your mesh node up to date with the latest firmware for new features, bug fixes, and security improvements.

## Checking for Updates

1. Open **Settings** for the connected node and, under **Advanced**, tap **Firmware Update**. The entry appears only for OTA-capable nodes.
2. The screen opens with a card for your radio: its picture and name, the firmware it runs, and how the selected release compares: **Up to date**, **Version X is available**, or **Version X is older than this firmware** when installing it would downgrade the radio. **Advanced** on the card shows the PlatformIO target and architecture, for support.
3. Below the card, pick a release channel. The selected release's notes sit under the **Update** button. A newer version is at the top and picked by default right away, also for MT_SW_FIRMWARE, and new boards of a release appear in the list without an app update.

![The radio card with an update available](../../assets/screenshots/firmware_radio_card.png)

The app also tells you when the connected node is behind the latest stable release. The **Connect** tab shows a **Firmware update available** card naming the installed and the stable version, and a notification says the same once per node and release. Its button reads **Update** when the app can update the node over the current connection, and opens the Firmware Update screen with the stable release selected. It reads **Open MT_SW_APP Flasher** when the app can't.

## Update Methods

The Firmware Update screen picks the method from how the node is connected. Its **Update** button carries the method's icon: Bluetooth, Wi-Fi or USB.

| Connection | nRF52 | ESP32 | RP2040 |
|---|---|---|---|
| Bluetooth | BLE OTA | BLE OTA | — |
| Network | — | Wi-Fi OTA | — |
| USB | USB File Transfer | — | USB File Transfer |

Where the table has no method, the screen says firmware updates are not supported over this connection. Connect another way, or use the [Web Flasher](https://flasher.meshtastic.org).

### OTA (Over-The-Air) via Bluetooth

The most common update method for Android users:

> ⚠️ **Warning:** Interrupting a firmware update can leave the node unable to boot. Keep the phone or computer nearby and both devices powered until the update completes.

1. Ensure your node is connected via Bluetooth.
2. Navigate to the Firmware Update screen.
3. Pick **Stable**, **Alpha**, **Nightly** or **Local File**, then select the desired firmware version.
4. Check the **Before you update, make sure that:** list above the button: the radio is charged or plugged in, your phone or computer stays close to it, and the app stays open until it finishes. Over Wi-Fi the second line reads "your phone or computer and the device stay on the same network", over USB "the cable stays plugged in".
5. Tap **Update**. The update starts right away. With **Erase device during update** on, **Erase and update?** asks first. For **Local File** the button reads **Select Local File** and opens the file picker.
6. Wait for the update to complete. The screen names the step it is on: **Getting your radio ready**, **Sending firmware**, then **Restarting your radio**. While the app is talking to the radio, **Details** shows what it is doing at that moment.

![The checklist above the Update button](../../assets/screenshots/firmware_checklist.png)

![Sending firmware, with the transfer's progress](../../assets/screenshots/firmware_sending.png)

While the update downloads, processes, uploads or verifies, the screen stays on. During an update, including the bootloader review, the system back button or gesture and the arrow in the top bar ask **Stop update?** with **Stop** and **Keep going**. A node that is mid-update stays in update mode until you finish or recover it. You can also tap **Play Chirpy Hop** to play a short runner game: tap to jump, swipe down to crouch. The update's progress stays visible above the game, and back returns to the update screen. When the update finishes or fails, the game stops and offers **Back to update**. Your best score is kept on this device.

![Firmware checking for updates](../../assets/screenshots/firmware_checking.png)

Some boards ship with a bootloader that cannot take a Bluetooth update. For these, the screen shows a warning card before you start, with a hint for the board where one exists. **Don't show again for this device** hides it for that node. When a stock nRF bootloader limits how fast the upload can run, the screen says so during the upload, and again on the success screen, with a link to the Meshtastic nRF52 Bootloader, which makes Bluetooth updates much faster.

#### Erase device during update

Where the app offers it, an **Erase device during update** switch appears above the update button. It is a per-update opt-in and is never remembered.

| Method | What erasing does |
|---|---|
| BLE / Wi-Fi OTA | Factory-resets the device once the update is verified. All settings and Bluetooth pairing are removed. |
| USB | Wipes the device's flash completely, then installs the selected firmware from scratch. |

It is not offered for a local firmware file or during a recovery update; the USB erase runs the maintenance sequence below (Android and desktop). Over USB it is offered for nRF52 and RP2040 nodes only, and when the app can't erase one safely, the switch is shown disabled with the reason. Afterwards the device needs setting up — and pairing — again.

### Unknown hardware: choosing the kind

When the app cannot tell what the hardware is (a home-made board / PRIVATE_HW, or a port or device picked without a connection), the update screen shows **ESP32**, **nRF52** and **RP2040** buttons. The choice decides which installer is used; then you pick your own file. A kind that cannot be flashed over the current connection is greyed out. All versions (cable where the system supports it). Without a connection the buttons appear only after choosing **Not on the list (DIY or other)** at the end of the model list. The question and that entry appear only with the local file, as there is nothing to download for such a board.

### ESP32 over Bluetooth with no connection to the app

A working ESP32 that is not connected to the app can be picked in the Bluetooth device list ("Other device" tab), given its model, and flashed with a file. The app then sends the device the OTA-mode command directly and writes the file over Bluetooth.

It works only if the device already has an OTA partition (this depends on how it was installed; the app cannot change it). Without it the device refuses and nothing is changed. It also does not work on a device with managed mode turned on. If there is no OTA partition, connect the device with a cable and do a full install in the app (factory / full file, also your own full file from our distribution). A full install erases settings, channels and keys, so save a backup of your data first. After it the OTA partition is there.

### OTA via Wi-Fi (network-connected ESP32)

When an ESP32 node is connected over the network rather than Bluetooth, the app offers **Wi-Fi OTA**, which pushes the same update over TCP:

1. Connect to the node over the network (see [Connections](connections)).
2. Open the Firmware Update screen and pick a version.
3. Tap **Update**. Keep the node and your phone or computer on the same network for the whole transfer.

Wi-Fi OTA installs the ESP32 app image, a `.bin` file, rather than the `.uf2` a USB update uses. The app selects the right file from the release for you.

#### First time on an ESP32 with MT_SW firmware: the full file (`-full.bin`)

Updating over the air (OTA) from this app works on an ESP32 only after you have flashed a special full file (`-full.bin`) once.

- Flash that file from a web page: the original web flasher or another one. Flashing it from this app will not work.
- **Warning:** the file erases all settings of the device. First make a backup of the settings, then flash the file, then restore the settings.
- After that, every next update over Wi-Fi works from this app.
- If you have already flashed the original firmware with the web flasher and used the erase option, you have this covered and can update right away.
- If you need a `-full.bin` for your device, ask the MT_SW team and tell them which hardware you have.

The same information is shown on the Firmware Update screen when you choose **Local File** for an ESP32.

### ESP32 over USB (Android and desktop)

**Choice and tools:** “Software update” or “Full install”; advanced settings are behind the gear.

**ESP32 tools (Android and desktop).** Automatic settings backup before flashing (can be turned off), check that the file fits the partition, full memory backup to a file, chip information and a serial monitor. Not tried on a device. Backups contain the device keys, do not share them.

**More ESP32 USB options.** Behind the ESP32 gear: compressed upload (on by default), speed up to 921600, ready addresses for extra files and memory erase with confirmation. The flash size is read from the chip. Not tried on a device.

**Clean install from a release over USB.** With full install on, the app downloads the device's .factory.bin itself. Not tried on a device.

Connect the device with a cable and connect to it over USB. A plain application file writes only the application. Factory and full files need "Full install". Advanced mode allows an address, more files, erasing the flash (full install only) and faster writing. iPhone/iPad do not allow this.

### In-App USB Update

When your nRF52 or RP2040 node is connected over **USB/serial** (rather than Bluetooth), the Firmware Update screen offers **USB File Transfer**. The app restarts the device into update mode, then shows **Update over USB** as numbered steps: the first, putting the radio in update mode, is already done, and **Choose drive** asks for the device's drive, then the app writes the `.uf2` file onto it. On desktop that step reads **Save firmware** and saves the file through a file picker. This option appears only on a USB/serial connection. It is not available over Bluetooth, and ESP32 nodes have no USB update path in the app.

![Update over USB as numbered steps, as desktop shows them](../../assets/screenshots/firmware_usb_steps.png)

The web app runs the same update over Web Serial: it reboots the node into DFU mode and saves the `.uf2` through the browser's save dialog; pick the node's DFU drive there. Where the browser has no save dialog the file arrives as a download instead, and the update finishes only once you copy it to that drive. It is the only update the web app offers; Bluetooth updates and ESP32 nodes need the Android or desktop app, or the [Web Flasher](https://flasher.meshtastic.org). The release list downloads only on sites the firmware host allows, so a self-hosted copy of the web app updates from a local file.

A vendor nRF bootloader supplied as a `.zip` (e.g. RAK WisBlock RAK4631) can't be copied to the drive. Use the app's bootloader upgrade, or flash the `.zip` with a serial DFU tool such as `adafruit-nrfutil`. A bootloader supplied as an `update-....uf2` **can** be installed by copying it to the drive; that is how the app's own bootloader upgrade works. The app surfaces a hint when the serial-only route applies.

### Factory Erase and Bootloader Upgrade

On a **USB/serial** connection, nRF52 and RP2040 devices can be wiped as part of an update — that is the **Erase device during update** opt-in described earlier on this page. nRF52 devices additionally offer **Upgrade bootloader** where an upgraded bootloader is published for the board; RP2040 devices run no Adafruit bootloader, so they never see it. The upgrade installs the [Meshtastic nRF52 Bootloader](https://github.com/meshtastic/nRF52_Bootloader) release named on the card.

Both work on Android and desktop (on desktop you pick the device drive's folder). iPhone/iPad do not have them — use the [Web Flasher](https://flasher.meshtastic.org) on a computer.

Select a firmware version before either one: the app hides both until a release is chosen, because the firmware is reinstalled after the device is wiped or the new bootloader is written.

Both a USB erase and a bootloader upgrade write two files in turn, so you are asked to choose the device's update drive twice: once for the erase or bootloader image, then again for the firmware. Each pass shows its numbered steps. An erase starts as soon as you tap **Choose drive** and pick the drive; a bootloader upgrade first shows the installed and latest versions, and nothing is written until you tap **Install bootloader**. **Skip** reinstalls the firmware without it.

The app reads `INFO_UF2.TXT` from the drive you select to confirm it really is the device's update drive and to identify the board before writing anything.

For a bootloader upgrade, the app also reads the installed bootloader version from `INFO_UF2.TXT` and shows it next to the latest release before writing anything. When the running firmware doesn't report its bootloader, the installed version appears only once the device has restarted into update mode. If the two match, the bootloader is left as it is: tap **Next** to reinstall the firmware. Otherwise choose **Install bootloader** to write it, or **Skip** to reinstall the firmware without changing it.

![The installed and latest bootloader before anything is written](../../assets/screenshots/firmware_bootloader_review.png)

On nRF52 the app must already know which Bluetooth stack your device uses before it starts, because it can't read the bootloader until the device has rebooted. If it can't confirm the stack, it refuses to erase and points you at the [Web Flasher](https://flasher.meshtastic.org) instead. In the Web Flasher, choosing the wrong Bluetooth stack can leave the node recoverable only with a hardware programmer.

Once the drive is readable, how an nRF52 device is erased depends on its bootloader:

- **Newer bootloaders erase themselves.** A bootloader that advertises factory-erase support in `INFO_UF2.TXT` (OTAFIX 2.4 and later) takes a single, board-agnostic erase file. The bootloader wipes your settings, channels, keys and the stored node list itself, leaves the installed firmware in place, and comes back as an update drive a second or two later for the firmware file. There is no Bluetooth-stack choice to get wrong on this path.
- **Older bootloaders need a Bluetooth-stack-specific erase.** On these the app writes a small erase program matched to your device's Bluetooth stack, then starts it over the serial port. If the drive reports a different stack than expected, the app refuses rather than guessing.

The app picks the path from what the drive reports; you don't choose it.

As over Bluetooth, **Upgrade bootloader** asks which bootloader to install (see below) and what to put back: **your own .uf2 file** or the official release, which is written only when you choose it, after a warning.

### Bootloader version and upgrade over Bluetooth

An nRF52 node on firmware that reports its bootloader version shows it while it runs. The device card on the firmware screen then shows a **Bootloader** row with the latest release beside it, on any connection. Every bootloader before 2.6.0 reports the same value, so those read **Bootloader: older than 2.6.0**. A node that reports no version shows no row.

The screen offers **Upgrade bootloader** over Bluetooth when all of these hold:

- the node is connected over Bluetooth

After tapping the button you choose **which bootloader** to install:

- **Latest version** (default). If the device already has it, nothing is written.
- **Other version**, older ones included, from the release list read from the internet; the download is checked against its checksum.
- **Own bootloader file**: `.zip` over Bluetooth, `.uf2` over USB.

The last downloaded bootloader package stays in the app: the same one can be installed again without internet, and the version list from the last download stays available. The original firmware is still downloaded from the internet.

On the update screen, **Saved bootloaders** keeps packages for up to 5 models (one version per model) for places without internet. A saved package is used automatically. When a newer version comes out, **Update** downloads it for the saved models, **Replace** swaps a model for another one and **Delete** frees a place. Bring your own firmware file.

When saving you choose the **model and version**. When a newer one comes out, the update screen asks whether to download it for all saved models, for one, or not now. **Bootloader by hand** (a home-made nRF52 board or one without a known model) lets you pick a model and version, download once or save it, and install it with your own firmware file. The model name is not checked then: a wrong choice can brick the device.

**nRF by cable** (Android and desktop): with an nRF52 device, connected or picked from the list, the update screen offers **Update bootloader** and **Erase** (erase only, or erase and install the firmware). The app restarts the device into update mode by itself (connected, or picked from the port list); if no drive appears press RESET twice. Then pick the drive. Over Bluetooth a bootloader can also be installed on a device picked without a connection (**Update bootloader**).

**nRF52 erase over Bluetooth (all versions).** The **Erase** button works over Bluetooth too, also on iPhone/iPad and without internet: the app sends its own small program, which wipes settings, channels, keys, the node list and pairings on an nRF52840, then installs the firmware or leaves the device in update mode. The bootloader is not touched; external memory is not erased. Before any erase (by cable too) the app asks a second time and you have to tick a box. Not tried on a device.

Update: a device restarting during a drive write is no longer reported as a failure; a hint to unplug USB during a bootloader update. Air quality: VOC and NOx indices.

Up to 5 official firmware releases can be saved for the field under the gear on the update screen; by cable the app offers to install the firmware after the bootloader.

Erase files are saved with the bootloaders under the gear.

The screen has one **Update bootloader** button; picking model and version by hand opens from its window (at once over Bluetooth). **Erase** is greyed out when it cannot be used.

Over Bluetooth the **Update bootloader** button restarts the device into update mode by itself (all versions).

Saved bootloaders open from the **gear** in the update screen top bar, with any device (ESP32 too) or none.

**Warning:** a wrong, damaged or older bootloader can permanently brick the device. Another version or an own file needs "I understand the risk". The app cannot check that your own file fits the board.

The app also asks what to install after the bootloader: **your own OTA .zip file** or the original release. The original is installed only when you pick it, after a warning that other firmware (e.g. MT_SW_FIRMWARE) would lose some functions. When the device runs firmware newer than the official ones, only your own file is offered.

Unplug the USB cable before starting. With a cable attached, the new bootloader comes up as an update drive, not over Bluetooth, and the app cannot send the firmware.

The app sends the new bootloader over Bluetooth, then installs your file or the original release, because writing the bootloader erases it. The whole upgrade takes about 10 minutes. Afterward the **Bootloader** row shows the latest release.

Before writing, the app verifies the download and reads the board name from the bootloader. If the package fails verification, nothing is written. Over Bluetooth the upgrade works only on a bootloader that uses Legacy DFU. On any other the update stops with nothing written and the app tries to return the node to its firmware. If it stays in update mode, see [Update Stuck](#update-stuck). If the bootloader names a different board or none, nothing is written and the node restarts into its firmware.

A node that doesn't come back over Bluetooth after the bootloader is written can be finished either way: install the firmware from its update drive over USB, or unplug it, reset it, and use **Resume firmware update** on the **Connect** tab.

### What the nRF52 bootloader does

Version 2.6.0 and later of the Meshtastic nRF52 Bootloader does the following while the update drive is up.

- **Backup.** `CURRENT.UF2` on the drive is a copy of the installed firmware. Copy it off to back up, or back onto the drive to reinstall.
- **Screen.** On a node with a screen, the title reads BOOTLOADER, ERASE, WRONG FILE or NO FIRMWARE, and a progress bar shows the copy.
- **Fault report.** After a fault the bootloader records it once, and the app shows **Bootloader reported a fault:** with the `id`, `pc` and `info` values the first time it reads the drive during a USB update.
- **Wrong file.** A firmware file the board cannot take is refused as WRONG FILE.
- **Interrupted copy.** If the cable is pulled mid-copy, the node has no firmware. Plug it in again and copy the firmware once more.
- **Idle.** After 6 minutes with no update activity, a node with firmware boots it. A node with no firmware keeps waiting.
- **Single-button boards.** The T1000-E and the MeshTracker X1 have no reset button. Hold the button for about 3 seconds while the node powers on to enter update mode. Eject the drive from the computer to leave without copying a file. The app's USB update needs no button.

### Other Flashing Options

For recovery or when neither OTA nor in-app USB is available:
- Use the [Meshtastic Web Flasher](https://flasher.meshtastic.org)
- Or the [Meshtastic CLI tool](https://meshtastic.org/docs/getting-started/flashing-firmware) on desktop

## Version Channels

| Channel | Description |
|---------|-------------|
| Stable | Recommended for most users; tested releases |
| Alpha | Preview releases; may contain bugs |
| Local File | Flash a firmware file you select yourself, instead of a downloaded release. The button reads **Select Local File**, and the app asks you to confirm the file name before flashing |

## Pre-Update Checklist

Before updating:
- [ ] Battery above 50%, recommended. The app itself refuses to start an update only when the node reports 10% or less
- [ ] A stable connection over the method you're updating with: Bluetooth, Wi-Fi, or USB
- [ ] Note your current settings (they may reset on major version changes)
- [ ] Check the release notes for breaking changes
- [ ] Update the MT_SW app itself, before or alongside firmware updates, to ensure compatibility

## Post-Update

After the firmware is written, the app verifies the update and waits for the device to come back online:

![Restarting your radio while the app waits for it to reconnect](../../assets/screenshots/firmware_verifying.png)

Once the update succeeds:
- The node reboots automatically
- The Bluetooth connection re-establishes
- Verify your settings are intact
- Confirm the new version on the radio card at the top of the Firmware Update screen — it's also shown on the node's detail page and the Connections screen

![Firmware update success](../../assets/screenshots/firmware_success.png)

## Troubleshooting

### Update Stuck

If the update appears frozen:
- Give it a minute. After writing the image the app waits up to **60 seconds** for the node to come back and report its new version, so a pause at the verify step is expected.
- If it is still stuck after that, power-cycle the node.
- Attempt the update again.

The message **Verification timed out. Device did not reconnect in time.** means the image was written but the node did not come back within that window. **Try again** waits for the node again without writing anything, and **Done** leaves the screen. If the node still doesn't return, power-cycle it, then reopen the Firmware Update screen and check the version on the radio card before re-running the update.

### The update didn't finish

When an update stops, the screen reads **The update didn't finish** with what to do next. Where the only explanation is a technical error, it says the update stopped before it finished, and **Details** shows that error. **Try again** checks the node again; when a Bluetooth update left it waiting in update mode, the screen offers the recovery update instead.

![Firmware update error](../../assets/screenshots/firmware_error.png)

### Your radio didn't go into update mode

An nRF52 radio on a bootloader older than 2.6.0 often restarts straight back into its firmware when a Bluetooth update asks it to wait in update mode. The screen says so when all of these hold: the radio took the Bluetooth update's restart request, no scan then found it in update mode, its bootloader is older than 2.6.0 or unreported, and the app has a newer bootloader for that board. Update the bootloader over USB, then try the Bluetooth update again: on Android, connect the radio to the app with a cable and tap **Upgrade bootloader** on **Firmware Updates**; from a computer, follow [Update the nRF52 bootloader](https://meshtastic.org/docs/getting-started/flashing-firmware/nrf52/update-nrf52-bootloader/), the guide **Learn more** opens. If the bootloader is already current, forget the radio in the phone's Bluetooth settings, pair it again and retry: a stale pairing can also keep it from going into update mode.

### Radio Won't Boot After Update

A Bluetooth update that stops partway can leave the node waiting in bootloader mode. While the app is disconnected, the **Connect** tab then shows a **Finish updating** card naming the node. Tap **Resume firmware update** and keep the node nearby so the app can re-flash it, or dismiss the card if the update can't be finished from the phone.

If the app told you the Bluetooth update could not be finished, follow the instruction it gave: connect the node over USB and save the firmware onto its update drive. A serial DFU tool such as `adafruit-nrfutil` also works from a computer. A stock nRF bootloader cannot reliably complete an interrupted over-the-air update.

On the Meshtastic nRF52 Bootloader 2.6.0 and later, a dropped Bluetooth update can start over, and where the node waits depends on its power:

- On battery, it waits for the Bluetooth update, so **Resume firmware update** can reach it.
- Plugged into a computer, it shows NO FIRMWARE and comes up as its update drive, not over Bluetooth. Copy your board's firmware `.uf2` onto the drive, or use the [Web Flasher](https://flasher.meshtastic.org). Unplug it to resume over Bluetooth. The app's USB update cannot start here.

Otherwise, if your node fails to boot:
1. Try connecting via USB to a computer
2. Use the web flasher in recovery/DFU mode
3. Flash a known-good firmware version
4. Check the original project's Discord for device-specific recovery steps

### Compatibility Warnings

On connecting, the app compares the node's firmware against two thresholds and reacts differently to each:

| Firmware version | What you see | What happens |
|---|---|---|
| Below **2.3.15** | **Firmware update required.** | The app disconnects from the node. It does not operate against firmware this old. |
| **2.3.15** up to, but not including, **2.5.14** | **Firmware update required** | The node stays connected, but the dialog blocks the rest of the app until the firmware is updated. It names the installed, minimum, and latest stable versions. **Update firmware** opens the Firmware Update screen; **Disconnect** drops the node. |
| **2.5.14** or newer | Nothing | — |

A version string the app cannot parse is ignored rather than treated as too old, so a transient read never disconnects a working node.

## Related Topics

- [Connections](connections) — reconnecting after a firmware update
- [Flashing firmware guide](https://meshtastic.org/docs/getting-started/flashing-firmware) — full firmware flashing walkthrough on meshtastic.org
- [Supported devices](https://meshtastic.org/docs/hardware/devices) — check firmware compatibility by device
- [FAQ](https://meshtastic.org/docs/faq/) — common questions on meshtastic.org
