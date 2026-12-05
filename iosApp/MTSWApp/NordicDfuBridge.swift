// Copyright (c) 2026 MT_SW
// SPDX-License-Identifier: GPL-3.0-or-later

import CoreBluetooth
import Foundation
import NordicDFU

/// Druga metoda aktualizacji firmware: biblioteka Nordic Semiconductor IOS-DFU-Library (BSD-3-Clause).
/// Kotlin (IosNordicDfuLibrary) rozmawia z tym mostem przez powiadomienia o tych samych nazwach.
final class NordicDfuBridge: NSObject, DFUServiceDelegate, DFUProgressDelegate {
    static let shared = NordicDfuBridge()

    private var controller: DFUServiceController?
    private var attemptsLeft = 0
    private var request: [AnyHashable: Any] = [:]
    private var installed = false

    func install() {
        guard !installed else { return }
        installed = true
        let center = NotificationCenter.default
        center.addObserver(forName: Notification.Name("MTSWNordicDfuStart"), object: nil, queue: .main) { note in
            self.request = note.userInfo ?? [:]
            self.attemptsLeft = Int(self.request["attempts"] as? String ?? "") ?? 1
            self.start()
        }
        center.addObserver(forName: Notification.Name("MTSWNordicDfuAbort"), object: nil, queue: .main) { _ in
            self.attemptsLeft = 0
            _ = self.controller?.abort()
        }
    }

    private func number(_ key: String) -> Int {
        Int(request[key] as? String ?? "") ?? 0
    }

    private func start() {
        attemptsLeft -= 1
        guard let zip = request["zip"] as? String,
              let address = request["address"] as? String,
              let identifier = UUID(uuidString: address)
        else {
            send(["type": "failed", "message": "wrong request"])
            return
        }
        let url = URL(string: zip).flatMap { $0.isFileURL ? $0 : nil } ?? URL(fileURLWithPath: zip)
        do {
            let firmware = try DFUFirmware(urlToZipFile: url)
            let initiator = DFUServiceInitiator()
            initiator.delegate = self
            initiator.progressDelegate = self
            initiator.packetReceiptNotificationParameter = UInt16(number("receipt"))
            initiator.dataObjectPreparationDelay = TimeInterval(number("dataDelayMillis")) / 1000
            initiator.connectionTimeout = TimeInterval(number("scanSeconds"))
            controller = initiator.with(firmware: firmware).start(targetWithIdentifier: identifier)
        } catch {
            send(["type": "failed", "message": error.localizedDescription])
        }
    }

    private func send(_ info: [String: String]) {
        NotificationCenter.default.post(name: Notification.Name("MTSWNordicDfuEvent"), object: nil, userInfo: info)
    }

    func dfuStateDidChange(to state: DFUState) {
        switch state {
        case .connecting: send(["type": "connecting"])
        case .enablingDfuMode: send(["type": "enteringDfu"])
        case .validating: send(["type": "validating"])
        case .completed: send(["type": "completed"])
        case .aborted: send(["type": "failed", "message": "aborted"])
        default: break
        }
    }

    func dfuError(_ error: DFUError, didOccurWithMessage message: String) {
        if attemptsLeft > 0 {
            DispatchQueue.main.asyncAfter(deadline: .now() + 2) {
                if self.attemptsLeft > 0 { self.start() }
            }
        } else {
            send(["type": "failed", "message": "\(message) (\(error.rawValue))"])
        }
    }

    func dfuProgressDidChange(for part: Int, outOf totalParts: Int, to progress: Int,
                              currentSpeedBytesPerSecond: Double, avgSpeedBytesPerSecond: Double) {
        send(["type": "progress", "percent": String(progress), "speed": String(Int(avgSpeedBytesPerSecond))])
    }
}
