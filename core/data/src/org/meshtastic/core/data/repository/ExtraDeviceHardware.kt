/*
 * Copyright (c) 2026 MT_SW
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
package org.meshtastic.core.data.repository

import org.meshtastic.core.model.NetworkDeviceHardware
import org.meshtastic.proto.HardwareModel

/**
 * MT_SW: boards with released firmware files that the server's device list does not have. They live in the code, not in
 * the database, so a list refresh or a database migration cannot remove them; a server entry for the same model or
 * target wins. Target and architecture are the ones of the firmware's `platformio.ini`; the updater needs nothing more
 * than these two to pick the file. None has a SoftDevice set, so erasing an nRF52 one stays refused.
 */
internal val EXTRA_DEVICE_HARDWARE: List<NetworkDeviceHardware> =
    listOf(
        extra(HardwareModel.CHATTER_2, "chatter2", "esp32", "CircuitMess Chatter 2", "chatter-2"),
        extra(HardwareModel.HELTEC_HRU_3601, "heltec-hru-3601", "esp32-c3", "Heltec HRU-3601"),
        extra(
            HardwareModel.HELTEC_CAPSULE_SENSOR_V3,
            "heltec_capsule_sensor_v3",
            "esp32-s3",
            "Heltec Capsule Sensor V3",
        ),
        extra(HardwareModel.HELTEC_SENSOR_HUB, "heltec_sensor_hub", "esp32-s3", "Heltec Sensor Hub"),
        extra(HardwareModel.M5STACK_CORES3, "m5stack-cores3", "esp32-s3", "M5Stack CoreS3"),
        extra(HardwareModel.T_ETH_ELITE, "t-eth-elite", "esp32-s3", "LILYGO T-ETH Elite"),
        // Their firmware reports PRIVATE_HW, so only the target of the connected radio tells them apart.
        extra(HardwareModel.PRIVATE_HW, "hackaday-communicator", "esp32-s3", "Hackaday Communicator"),
        extra(HardwareModel.PRIVATE_HW, "thinknode_g3", "esp32-s3", "ELECROW ThinkNode G3"),
        extra(HardwareModel.PRIVATE_HW, "feather_diy", "nrf52840", "Feather DIY (nRF52840)", "feather_diy"),
        // Released targets the list lacks: by hand they could not be picked. Their model may be listed already.
        extra(HardwareModel.M5STACK, "m5stack-coreink", "esp32", "M5Stack CoreInk"),
        extra(HardwareModel.RADIOMASTER_900_BANDIT, "radiomaster_900_bandit", "esp32", "RadioMaster 900 Bandit"),
        extra(
            HardwareModel.RADIOMASTER_900_BANDIT_NANO,
            "radiomaster_900_bandit_micro",
            "esp32",
            "RadioMaster 900 Bandit Micro",
            "radiomaster_900_bandit_micro",
        ),
        extra(HardwareModel.TLORA_V2_1_1P6, "tlora-v3-3-0-tcxo", "esp32", "LILYGO T-LoRa V2.1-1.6 TCXO"),
        extra(HardwareModel.WIO_WM1110, "wio-sdk-wm1110", "nrf52840", "Seeed Wio-WM1110 Dev Kit"),
    )

private fun extra(
    model: HardwareModel,
    target: String,
    architecture: String,
    name: String,
    picture: String = target.replace('_', '-'),
) = NetworkDeviceHardware(
    activelySupported = true,
    architecture = architecture,
    displayName = name,
    hwModel = model.value,
    hwModelSlug = model.name,
    images = listOf("$picture.svg"),
    platformioTarget = target,
)

/**
 * MT_SW: the extra board with this [target], else the one with this [hwModel]. A model shared by many boards
 * (PRIVATE_HW) never matches on its own.
 */
internal fun extraDeviceHardware(hwModel: Int, target: String?): NetworkDeviceHardware? =
    EXTRA_DEVICE_HARDWARE.find { it.platformioTarget.equals(target, ignoreCase = true) }
        ?: EXTRA_DEVICE_HARDWARE.find { it.hwModel == hwModel && hwModel != HardwareModel.PRIVATE_HW.value }
