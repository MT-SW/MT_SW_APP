/*
 * Copyright (c) 2026 Meshtastic LLC
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */
package org.meshtastic.sdk.firmwareupdate.dfu

/** The two packages a BLE bootloader upgrade installs, in order: the bootloader, then the application again. */
class BootloaderUpgradeImages(val bootloader: DfuZipPackage, val application: DfuZipPackage)

/**
 * The bootloader a bootloader upgrade installs, and what the running bootloader must report before it is written.
 *
 * @property bleModel The board's own `BLEDIS_MODEL`.
 * @property acceptedModels Every `BLEDIS_MODEL` the package may replace: [bleModel] and the stock bootloaders that
 *   board ships with.
 * @property softDevice The SoftDevice the package carries, as the bootloader's DIS reports it (e.g. `6.1.1`).
 * @property version The package's release tag.
 * @property plainVersion [version] as an ordered version, or null when the tag is not a plain `x.y.z`.
 */
public class BootloaderTarget(
    public val bleModel: String,
    public val acceptedModels: Set<String>,
    public val softDevice: String,
    public val version: String,
    public val plainVersion: KotlinVersion?,
    /** The user picked this package from the list, so an up-to-date board is flashed again. */
    public val chosen: Boolean = false,
    /** The user picked the package by hand, so a different model is accepted. */
    public val forced: Boolean = false,
)

/** What one nRF52 DFU run installs. */
sealed interface DfuJob {
    /** The application, over whichever DFU protocol the bootloader speaks. */
    class Application(val pkg: DfuZipPackage) : DfuJob

    /** A new bootloader over Legacy DFU, then the application again, which staging the bootloader erased. */
    class BootloaderUpgrade(val images: BootloaderUpgradeImages, val target: BootloaderTarget) : DfuJob

    /**
     * The eraser over Legacy DFU, which wipes the device's data and returns to the update mode, then [application], if
     * any. [erasers] are keyed by the SoftDevice they were linked for; the bootloader says which one it has, and
     * [softDeviceHint] from the hardware list stands in when it says nothing.
     */
    class Erase(
        val erasers: Map<String, DfuZipPackage>,
        val softDeviceHint: String?,
        val application: DfuZipPackage?,
    ) : DfuJob
}
