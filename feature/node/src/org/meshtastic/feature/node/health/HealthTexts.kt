/*
 * Copyright (c) 2025-2026 Meshtastic LLC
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
package org.meshtastic.feature.node.health

import androidx.compose.runtime.Composable
import org.jetbrains.compose.resources.StringResource
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.hl_001
import org.meshtastic.core.resources.hl_002
import org.meshtastic.core.resources.hl_003
import org.meshtastic.core.resources.hl_004
import org.meshtastic.core.resources.hl_005
import org.meshtastic.core.resources.hl_006
import org.meshtastic.core.resources.hl_007
import org.meshtastic.core.resources.hl_008
import org.meshtastic.core.resources.hl_009
import org.meshtastic.core.resources.hl_010
import org.meshtastic.core.resources.hl_011
import org.meshtastic.core.resources.hl_012
import org.meshtastic.core.resources.hl_013
import org.meshtastic.core.resources.hl_014
import org.meshtastic.core.resources.hl_015
import org.meshtastic.core.resources.hl_016
import org.meshtastic.core.resources.hl_017
import org.meshtastic.core.resources.hl_018
import org.meshtastic.core.resources.hl_019
import org.meshtastic.core.resources.hl_020
import org.meshtastic.core.resources.hl_021
import org.meshtastic.core.resources.hl_022
import org.meshtastic.core.resources.hl_023
import org.meshtastic.core.resources.hl_024
import org.meshtastic.core.resources.hl_025
import org.meshtastic.core.resources.hl_026
import org.meshtastic.core.resources.hl_027
import org.meshtastic.core.resources.hl_028
import org.meshtastic.core.resources.hl_029
import org.meshtastic.core.resources.hl_030
import org.meshtastic.core.resources.hl_031
import org.meshtastic.core.resources.hl_032
import org.meshtastic.core.resources.hl_033
import org.meshtastic.core.resources.hl_034
import org.meshtastic.core.resources.hl_035
import org.meshtastic.core.resources.hl_036
import org.meshtastic.core.resources.hl_037
import org.meshtastic.core.resources.hl_038
import org.meshtastic.core.resources.hl_039
import org.meshtastic.core.resources.hl_040
import org.meshtastic.core.resources.hl_041
import org.meshtastic.core.resources.hl_042
import org.meshtastic.core.resources.hl_043
import org.meshtastic.core.resources.hl_044
import org.meshtastic.core.resources.hl_045
import org.meshtastic.core.resources.hl_046
import org.meshtastic.core.resources.hl_047
import org.meshtastic.core.resources.hl_048
import org.meshtastic.core.resources.hl_049
import org.meshtastic.core.resources.hl_050
import org.meshtastic.core.resources.hl_051
import org.meshtastic.core.resources.hl_052
import org.meshtastic.core.resources.hl_053
import org.meshtastic.core.resources.hl_054
import org.meshtastic.core.resources.hl_055
import org.meshtastic.core.resources.hl_056
import org.meshtastic.core.resources.hl_057
import org.meshtastic.core.resources.hl_058
import org.meshtastic.core.resources.hl_059
import org.meshtastic.core.resources.hl_060
import org.meshtastic.core.resources.hl_061
import org.meshtastic.core.resources.hl_062
import org.meshtastic.core.resources.hl_063
import org.meshtastic.core.resources.hl_064
import org.meshtastic.core.resources.hl_065
import org.meshtastic.core.resources.hl_066
import org.meshtastic.core.resources.hl_067
import org.meshtastic.core.resources.hl_068
import org.meshtastic.core.resources.hl_069
import org.meshtastic.core.resources.hl_070
import org.meshtastic.core.resources.hl_071
import org.meshtastic.core.resources.hl_072
import org.meshtastic.core.resources.hl_073
import org.meshtastic.core.resources.hl_074
import org.meshtastic.core.resources.hl_075
import org.meshtastic.core.resources.hl_076
import org.meshtastic.core.resources.hl_077
import org.meshtastic.core.resources.hl_078
import org.meshtastic.core.resources.hl_079
import org.meshtastic.core.resources.hl_080
import org.meshtastic.core.resources.hl_081
import org.meshtastic.core.resources.hl_082
import org.meshtastic.core.resources.hl_083
import org.meshtastic.core.resources.hl_084
import org.meshtastic.core.resources.hl_085
import org.meshtastic.core.resources.hl_086
import org.meshtastic.core.resources.hl_087
import org.meshtastic.core.resources.hl_088
import org.meshtastic.core.resources.hl_089
import org.meshtastic.core.resources.hl_090
import org.meshtastic.core.resources.hl_091
import org.meshtastic.core.resources.hl_092
import org.meshtastic.core.resources.hl_093
import org.meshtastic.core.resources.hl_094
import org.meshtastic.core.resources.hl_095
import org.meshtastic.core.resources.hl_096
import org.meshtastic.core.resources.hl_097
import org.meshtastic.core.resources.hl_098
import org.meshtastic.core.resources.hl_099
import org.meshtastic.core.resources.hl_100
import org.meshtastic.core.resources.hl_101
import org.meshtastic.core.resources.hl_102
import org.meshtastic.core.resources.hl_103
import org.meshtastic.core.resources.hl_104
import org.meshtastic.core.resources.hl_105
import org.meshtastic.core.resources.hl_106
import org.meshtastic.core.resources.hl_107
import org.meshtastic.core.resources.hl_108
import org.meshtastic.core.resources.hl_109
import org.meshtastic.core.resources.hl_110
import org.meshtastic.core.resources.hl_111
import org.meshtastic.core.resources.hl_112
import org.meshtastic.core.resources.hl_113
import org.meshtastic.core.resources.hl_114
import org.meshtastic.core.resources.hl_115
import org.meshtastic.core.resources.hl_116
import org.meshtastic.core.resources.hl_117
import org.meshtastic.core.resources.hl_118
import org.meshtastic.core.resources.hl_119
import org.meshtastic.core.resources.hl_120
import org.meshtastic.core.resources.hl_121
import org.meshtastic.core.resources.hl_122
import org.meshtastic.core.resources.network_health
import org.meshtastic.core.ui.util.ProvidePlTexts

/** Texts of the network health screens, found by their Polish wording (see [org.meshtastic.core.ui.util.tr]). */
private val healthTexts: Map<String, StringResource> =
    mapOf(
        "Linia" to Res.string.hl_001,
        "Zegar" to Res.string.hl_002,
        "Słupki" to Res.string.hl_003,
        "średnio" to Res.string.hl_004,
        "źle" to Res.string.hl_005,
        "bardzo źle" to Res.string.hl_006,
        "Czas w każdym stanie" to Res.string.hl_007,
        "Wg wartości" to Res.string.hl_008,
        "Wg aktywności" to Res.string.hl_009,
        "Szukaj węzła…" to Res.string.hl_010,
        "Ogólne" to Res.string.hl_011,
        "Zasilanie" to Res.string.hl_012,
        "Średnia bateria" to Res.string.hl_013,
        "Słaba bateria" to Res.string.hl_014,
        "Zasilanie zewnętrzne" to Res.string.hl_015,
        "Sygnał" to Res.string.hl_016,
        "Słaby sygnał (węzły)" to Res.string.hl_017,
        "Średni szum" to Res.string.hl_018,
        "Najlepszy sygnał" to Res.string.hl_019,
        "Eter" to Res.string.hl_020,
        "Średnie zajęcie kanału" to Res.string.hl_021,
        "Największe zajęcie kanału" to Res.string.hl_022,
        "Średni czas nadawania" to Res.string.hl_023,
        "Ruch" to Res.string.hl_024,
        "Pakiety wysłane (TX)" to Res.string.hl_025,
        "Najwięcej przekazał" to Res.string.hl_026,
        "Aktywność" to Res.string.hl_027,
        "Podają stan aktywności" to Res.string.hl_028,
        "Historia aktywności (ostatnie zmiany)" to Res.string.hl_029,
        "Sąsiedzi" to Res.string.hl_030,
        "Węzły z raportem" to Res.string.hl_031,
        "Średnio sąsiadów" to Res.string.hl_032,
        "Lista węzłów (od ostatnio słyszanych)" to Res.string.hl_033,
        "Położenie węzłów (schemat, północ u góry)" to Res.string.hl_034,
        "Najdłużej działające węzły" to Res.string.hl_035,
        "Najwięcej pozycji" to Res.string.hl_036,
        "Najbliżej" to Res.string.hl_037,
        "Najwięcej danych (telemetria)" to Res.string.hl_038,
        "Najwięcej danych (wszystkie pakiety)" to Res.string.hl_039,
        "Wiadomości" to Res.string.hl_040,
        "Tydzień" to Res.string.hl_041,
        "Dziś" to Res.string.hl_042,
        "Najaktywniejsi (tydzień)" to Res.string.hl_043,
        "Najaktywniejsi (dziś)" to Res.string.hl_044,
        "sygnał %1\$s" to Res.string.hl_045,
        "nie słyszany" to Res.string.hl_046,
        "Średnio" to Res.string.hl_047,
        "Źle" to Res.string.hl_048,
        "Bardzo źle" to Res.string.hl_049,
        "Zajęcie kanału" to Res.string.hl_050,
        "Szum (średnio)" to Res.string.hl_051,
        "Wiadomości dziś" to Res.string.hl_052,
        "Z %1\$s węzłów stan aktywności podaje %2\$s." to Res.string.hl_053,
        "Słaba bateria: %1\$s, zasilanie zewnętrzne: %2\$s" to Res.string.hl_054,
        "Węzły ze słabym sygnałem: %1\$s" to Res.string.hl_055,
        "węzłów z raportem" to Res.string.hl_056,
        "średnio sąsiadów" to Res.string.hl_057,
        "dziś" to Res.string.hl_058,
        "Według kanałów (tydzień)" to Res.string.hl_059,
        "Kanał %1\$s" to Res.string.hl_060,
        "Najdłużej milczą" to Res.string.hl_061,
        "Sieć w liczbach" to Res.string.hl_062,
        "Online: %1\$s z %2\$s węzłów" to Res.string.hl_063,
        "%1\$s słaba bateria" to Res.string.hl_064,
        "Wysłane: %1\$s" to Res.string.hl_065,
        "Najwięcej przekazał: %1\$s (%2\$s)" to Res.string.hl_066,
        "Bateria %1\$s%" to Res.string.hl_067,
        "Słaby sygnał: %1\$s" to Res.string.hl_068,
        "Wysokie zajęcie kanału: %1\$s" to Res.string.hl_069,
        "Brak danych w tym zakresie — wróć za jakiś czas." to Res.string.hl_070,
        "Szum tła" to Res.string.hl_071,
        "Za mało pomiarów do wykresu — wróć za jakiś czas." to Res.string.hl_072,
        "ostatnia" to Res.string.hl_073,
        "Przeskoki" to Res.string.hl_074,
        "Środowisko" to Res.string.hl_075,
        "Zasoby" to Res.string.hl_076,
        "Mapa cieplna" to Res.string.hl_077,
        "2 dni" to Res.string.hl_078,
        "7 dni" to Res.string.hl_079,
        "2 tyg." to Res.string.hl_080,
        "30 dni" to Res.string.hl_081,
        "Wszystko" to Res.string.hl_082,
        "dobrze" to Res.string.hl_083,
        "Dobrze" to Res.string.hl_084,
        "Brak danych" to Res.string.hl_085,
        "Bateria" to Res.string.hl_086,
        "Napięcie" to Res.string.hl_087,
        "Prąd" to Res.string.hl_088,
        "RSSI Wi-Fi" to Res.string.hl_089,
        "Zerwania WiFi" to Res.string.hl_090,
        "RSSI Bluetooth" to Res.string.hl_091,
        "Czas nadawania" to Res.string.hl_092,
        "Temperatura" to Res.string.hl_093,
        "Wilgotność" to Res.string.hl_094,
        "Ciśnienie" to Res.string.hl_095,
        "Duplikaty" to Res.string.hl_096,
        "Przekazane" to Res.string.hl_097,
        "Uszkodzone" to Res.string.hl_098,
        "Podsumowanie sieci mesh" to Res.string.hl_099,
        "Podsumowanie" to Res.string.hl_100,
        "Zapisz jako PDF" to Res.string.hl_101,
        "Zapisz jako strona HTML" to Res.string.hl_102,
        "Zapisz jako Markdown" to Res.string.hl_103,
        "Zapisz jako tekst" to Res.string.hl_104,
        "Zapisz jako CSV (arkusz)" to Res.string.hl_105,
        "Wymaga uwagi" to Res.string.hl_106,
        "Pakiety odebrane (RX)" to Res.string.hl_107,
        "Aktywne" to Res.string.hl_108,
        "Nieobecne" to Res.string.hl_109,
        "aktywny od %1\$s" to Res.string.hl_110,
        "nieobecny od %1\$s" to Res.string.hl_111,
        "zasilanie zewn." to Res.string.hl_112,
        "bateria %1\$s" to Res.string.hl_113,
        "%1\$s min temu" to Res.string.hl_114,
        "%1\$s h temu" to Res.string.hl_115,
        "%1\$s d temu" to Res.string.hl_116,
        "sekcja" to Res.string.hl_117,
        "pozycja" to Res.string.hl_118,
        "wartość" to Res.string.hl_119,
        "Online" to Res.string.hl_120,
        "Offline" to Res.string.hl_121,
        "Blokuj ukrywanie kondycji sieci przy przesuwaniu listy" to Res.string.hl_122,
        "Zdrowie sieci" to Res.string.network_health,
    )

/** Fills the table of texts for the health screens in the language of the app. */
@Composable
internal fun ProvideHealthTexts() {
    ProvidePlTexts(healthTexts)
}
