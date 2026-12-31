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
import org.meshtastic.core.resources.traffic_01
import org.meshtastic.core.resources.traffic_02
import org.meshtastic.core.resources.traffic_03
import org.meshtastic.core.resources.traffic_04
import org.meshtastic.core.resources.traffic_05
import org.meshtastic.core.resources.traffic_06
import org.meshtastic.core.resources.traffic_07
import org.meshtastic.core.resources.traffic_08
import org.meshtastic.core.resources.traffic_09
import org.meshtastic.core.resources.traffic_10
import org.meshtastic.core.resources.traffic_11
import org.meshtastic.core.resources.traffic_12
import org.meshtastic.core.resources.traffic_13
import org.meshtastic.core.resources.traffic_14
import org.meshtastic.core.resources.traffic_15
import org.meshtastic.core.resources.traffic_16
import org.meshtastic.core.resources.traffic_17
import org.meshtastic.core.resources.traffic_18
import org.meshtastic.core.resources.traffic_19
import org.meshtastic.core.resources.traffic_20
import org.meshtastic.core.resources.traffic_21
import org.meshtastic.core.resources.traffic_22
import org.meshtastic.core.resources.traffic_23
import org.meshtastic.core.resources.traffic_24
import org.meshtastic.core.resources.traffic_25
import org.meshtastic.core.resources.traffic_26
import org.meshtastic.core.resources.traffic_27
import org.meshtastic.core.resources.traffic_28
import org.meshtastic.core.resources.traffic_29
import org.meshtastic.core.resources.traffic_30
import org.meshtastic.core.resources.traffic_31
import org.meshtastic.core.resources.traffic_32
import org.meshtastic.core.resources.traffic_33
import org.meshtastic.core.resources.traffic_34
import org.meshtastic.core.resources.traffic_35
import org.meshtastic.core.resources.traffic_36
import org.meshtastic.core.resources.traffic_37
import org.meshtastic.core.resources.traffic_38
import org.meshtastic.core.resources.traffic_39
import org.meshtastic.core.resources.traffic_40
import org.meshtastic.core.resources.traffic_41
import org.meshtastic.core.resources.traffic_42
import org.meshtastic.core.resources.traffic_43
import org.meshtastic.core.resources.traffic_44
import org.meshtastic.core.resources.traffic_45
import org.meshtastic.core.resources.traffic_46
import org.meshtastic.core.resources.traffic_47
import org.meshtastic.core.resources.traffic_48
import org.meshtastic.core.resources.traffic_49
import org.meshtastic.core.resources.traffic_50
import org.meshtastic.core.resources.traffic_51
import org.meshtastic.core.resources.traffic_52
import org.meshtastic.core.resources.traffic_53
import org.meshtastic.core.resources.traffic_54
import org.meshtastic.core.resources.traffic_55
import org.meshtastic.core.resources.traffic_56
import org.meshtastic.core.resources.traffic_57
import org.meshtastic.core.resources.traffic_58
import org.meshtastic.core.resources.traffic_59
import org.meshtastic.core.resources.traffic_60
import org.meshtastic.core.resources.traffic_61
import org.meshtastic.core.resources.traffic_62
import org.meshtastic.core.resources.traffic_63
import org.meshtastic.core.resources.traffic_64
import org.meshtastic.core.resources.traffic_65
import org.meshtastic.core.resources.traffic_66
import org.meshtastic.core.resources.traffic_67
import org.meshtastic.core.resources.traffic_68
import org.meshtastic.core.resources.traffic_69
import org.meshtastic.core.resources.traffic_70
import org.meshtastic.core.resources.traffic_71
import org.meshtastic.core.resources.traffic_72
import org.meshtastic.core.resources.traffic_73
import org.meshtastic.core.resources.traffic_74
import org.meshtastic.core.resources.traffic_75
import org.meshtastic.core.resources.traffic_76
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
        "Na minutę" to Res.string.traffic_01,
        "Na godzinę" to Res.string.traffic_02,
        "Na dobę" to Res.string.traffic_03,
        "%1\$s/min" to Res.string.traffic_04,
        "%1\$s/godz." to Res.string.traffic_05,
        "%1\$s/dobę" to Res.string.traffic_06,
        "Odebrane pakiety" to Res.string.traffic_07,
        "Teraz" to Res.string.traffic_08,
        "Średnio" to Res.string.traffic_09,
        "Ostatnia godzina" to Res.string.traffic_10,
        "Dzisiaj" to Res.string.traffic_11,
        "Ostatnie 24 godziny" to Res.string.traffic_12,
        "W wybranym zakresie" to Res.string.traffic_13,
        "Liczniki od uruchomienia radia" to Res.string.traffic_14,
        "Tendencje ruchu" to Res.string.traffic_15,
        "Według godziny" to Res.string.traffic_16,
        "Według pory dnia" to Res.string.traffic_17,
        "Według dnia tygodnia" to Res.string.traffic_18,
        "Noc (0–6)" to Res.string.traffic_19,
        "Rano (6–12)" to Res.string.traffic_20,
        "Po południu (12–18)" to Res.string.traffic_21,
        "Wieczór (18–24)" to Res.string.traffic_22,
        "pon." to Res.string.traffic_23,
        "wt." to Res.string.traffic_24,
        "śr." to Res.string.traffic_25,
        "czw." to Res.string.traffic_26,
        "pt." to Res.string.traffic_27,
        "sob." to Res.string.traffic_28,
        "niedz." to Res.string.traffic_29,
        "Najwięcej ruchu: %1\$s" to Res.string.traffic_30,
        "Najmniej ruchu: %1\$s" to Res.string.traffic_31,
        "W weekend ruch większy o %1\$s" to Res.string.traffic_32,
        "W weekend ruch mniejszy o %1\$s" to Res.string.traffic_33,
        "W weekend ruch podobny jak w tygodniu" to Res.string.traffic_34,
        "Ostatnio ruch rośnie o %1\$s" to Res.string.traffic_35,
        "Ostatnio ruch maleje o %1\$s" to Res.string.traffic_36,
        "Ostatnio ruch bez większych zmian" to Res.string.traffic_37,
        "Tendencje pokażą się po odczytach z co najmniej dwóch dni." to Res.string.traffic_38,
        "Dni tygodnia pokażą się po tygodniu odczytów." to Res.string.traffic_39,
        "Średnie z dostępnych odczytów, w przybliżeniu." to Res.string.traffic_40,
        "Odczyty od" to Res.string.traffic_41,
        "Za rzadkie odczyty, żeby policzyć tempo." to Res.string.traffic_42,
        "od startu" to Res.string.traffic_43,
        "średnio z 24 h" to Res.string.traffic_44,
        "Tendencja" to Res.string.traffic_45,
        "Ruch według pory dnia" to Res.string.traffic_46,
        "Ruch według dnia tygodnia" to Res.string.traffic_47,
        "Ruch według godziny" to Res.string.traffic_48,
        "Okres" to Res.string.traffic_49,
        "Urządzenia w okresie" to Res.string.traffic_50,
        "Słyszane urządzenia" to Res.string.traffic_51,
        "Nowe" to Res.string.traffic_52,
        "Zniknęły" to Res.string.traffic_53,
        "Stali bywalcy" to Res.string.traffic_54,
        "Co jakiś czas" to Res.string.traffic_55,
        "Tylko na chwilę" to Res.string.traffic_56,
        "Średnio dziennie" to Res.string.traffic_57,
        "Najwięcej urządzeń: %1\$s (%2\$s)" to Res.string.traffic_58,
        "Zwykle są przez ok. %1\$s" to Res.string.traffic_59,
        "Zwykle znikają na ok. %1\$s" to Res.string.traffic_60,
        "Urządzenia według godziny" to Res.string.traffic_61,
        "Urządzenia według dnia tygodnia" to Res.string.traffic_62,
        "%1\$s godz." to Res.string.traffic_63,
        "%1\$s z %2\$s dni" to Res.string.traffic_64,
        "%1\$s z %2\$s godzin" to Res.string.traffic_65,
        "zwykle: %1\$s" to Res.string.traffic_66,
        "jest ok. %1\$s" to Res.string.traffic_67,
        "znika na ok. %1\$s" to Res.string.traffic_68,
        "Nasłuch: %1\$s godz., od %2\$s" to Res.string.traffic_69,
        "Za mało danych z tego okresu." to Res.string.traffic_70,
        "Za krótka historia, żeby wskazać nowe i te, które zniknęły." to Res.string.traffic_71,
        "Okres dotyczy ruchu i urządzeń poniżej; reszta kart pokazuje stan obecny." to Res.string.traffic_72,
        "„Teraz” to średnia z %1\$s, do %2\$s." to Res.string.traffic_73,
        "Ostatnia godzina (≈) to szacunek z tej średniej." to Res.string.traffic_74,
        "Przy rzadkich odczytach wykres pokazuje równą linię: to średnia z całego czasu między nimi." to
            Res.string.traffic_75,
        "Odczyty są za rzadkie, by dzielić je na pory dnia i dni tygodnia." to Res.string.traffic_76,
    )

/** Fills the table of texts for the health screens in the language of the app. */
@Composable
internal fun ProvideHealthTexts() {
    ProvidePlTexts(healthTexts)
}
