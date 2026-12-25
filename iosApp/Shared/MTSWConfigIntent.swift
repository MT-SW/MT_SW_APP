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

import AppIntents
import WidgetKit

// W kodzie wspólnym: aplikacja też musi znać to ustawienie, inaczej system zgłasza, że nie może go znaleźć.
/// Ustawienia widżetu: wybór (co pokazuje) jest w aplikacji i przychodzi razem ze statystykami.
struct MTSWConfigIntent: WidgetConfigurationIntent {
    static var title: LocalizedStringResource { "Statystyki MT_SW" }
    static var description: IntentDescription {
        IntentDescription("Wybierz, co pokazuje widżet. Średni: nasz węzeł albo ulubione albo cała sieć na zmianę. Duży: u góry nasz węzeł, niżej do wyboru ulubione lub cała sieć. Największy (4x6): nasz węzeł, ulubione i cała sieć.")
    }

    init() {}
}
