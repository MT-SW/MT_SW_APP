// SPDX-License-Identifier: GPL-3.0-or-later
// Copyright (c) 2026 MT_SW
// The Bluetooth peripheral of the macOS app. It only moves bytes; the app decides what they are.
import CoreBluetooth
import Foundation

func say(_ line: String) {
    print(line)
    fflush(stdout)
}

extension Data {
    var hex: String { map { String(format: "%02x", $0) }.joined() }

    init(hex: Substring) {
        var bytes = [UInt8]()
        var index = hex.startIndex
        while index < hex.endIndex, let next = hex.index(index, offsetBy: 2, limitedBy: hex.endIndex) {
            bytes.append(UInt8(hex[index..<next], radix: 16) ?? 0)
            index = next
        }
        self.init(bytes)
    }
}

final class Peripheral: NSObject, CBPeripheralManagerDelegate {
    private let serviceId = CBUUID(string: "6ba1b218-15a8-461f-9fa8-5dcae273eafd")
    private let toRadio = CBUUID(string: "f75c76d2-129e-4dad-a1dd-7866124401e7")
    private let fromRadio = CBUUID(string: "2c55e69e-4993-11ed-b878-0242ac120002")
    private let fromNum = CBUUID(string: "ed9da18c-a800-4f66-a670-aa7547e34453")
    private var manager: CBPeripheralManager!
    private var number: CBMutableCharacteristic!
    private var centrals = [String: CBCentral]()
    private var pending = [Int: CBATTRequest]()
    private var reading = [String: Data]()
    private var nextRequest = 0

    override init() {
        super.init()
        manager = CBPeripheralManager(delegate: self, queue: nil)
    }

    func peripheralManagerDidUpdateState(_ peripheral: CBPeripheralManager) {
        guard peripheral.state == .poweredOn else {
            say("log state \(peripheral.state.rawValue)")
            return
        }
        let write = CBMutableCharacteristic(type: toRadio, properties: .write, value: nil, permissions: .writeable)
        let read = CBMutableCharacteristic(type: fromRadio, properties: .read, value: nil, permissions: .readable)
        number = CBMutableCharacteristic(
            type: fromNum, properties: [.read, .notify], value: nil, permissions: .readable)
        let service = CBMutableService(type: serviceId, primary: true)
        service.characteristics = [write, read, number]
        peripheral.removeAllServices()
        peripheral.add(service)
        peripheral.startAdvertising([
            CBAdvertisementDataServiceUUIDsKey: [serviceId],
            CBAdvertisementDataLocalNameKey: CommandLine.arguments.count > 1 ? CommandLine.arguments[1] : "MT_SW",
        ])
    }

    func peripheralManagerDidStartAdvertising(_ peripheral: CBPeripheralManager, error: Error?) {
        say(error.map { "log failed \($0.localizedDescription)" } ?? "log published")
    }

    private func seen(_ central: CBCentral) -> String {
        let id = central.identifier.uuidString
        centrals[id] = central
        say("central \(id)")
        return id
    }

    func peripheralManager(
        _ peripheral: CBPeripheralManager, central: CBCentral, didSubscribeTo characteristic: CBCharacteristic
    ) {
        _ = seen(central)
    }

    func peripheralManager(
        _ peripheral: CBPeripheralManager, central: CBCentral, didUnsubscribeFrom characteristic: CBCharacteristic
    ) {
        let id = central.identifier.uuidString
        centrals[id] = nil
        reading[id] = nil
        say("gone \(id)")
    }

    private func answer(_ request: CBATTRequest, _ value: Data) {
        guard request.offset <= value.count else {
            manager.respond(to: request, withResult: .invalidOffset)
            return
        }
        request.value = value.subdata(in: request.offset..<value.count)
        manager.respond(to: request, withResult: .success)
    }

    func peripheralManager(_ peripheral: CBPeripheralManager, didReceiveRead request: CBATTRequest) {
        let id = seen(request.central)
        if request.characteristic.uuid != fromRadio {
            answer(request, Data(count: 4))
        } else if request.offset > 0 {
            answer(request, reading[id] ?? Data())
        } else {
            nextRequest += 1
            pending[nextRequest] = request
            say("read \(nextRequest) \(id)")
        }
    }

    func peripheralManager(_ peripheral: CBPeripheralManager, didReceiveWrite requests: [CBATTRequest]) {
        var values = [String: Data]()
        for request in requests {
            values[seen(request.central), default: Data()].append(request.value ?? Data())
        }
        if let first = requests.first { peripheral.respond(to: first, withResult: .success) }
        for (id, value) in values { say("write \(id) \(value.hex)") }
    }

    // A line from the app: "value request hex" or "notify id number".
    func handle(_ line: String) {
        let parts = line.split(separator: " ", maxSplits: 2, omittingEmptySubsequences: false)
        guard parts.count == 3 else { return }
        if parts[0] == "value", let key = Int(parts[1]), let request = pending.removeValue(forKey: key) {
            let value = Data(hex: parts[2])
            reading[request.central.identifier.uuidString] = value
            answer(request, value)
        } else if parts[0] == "notify", let central = centrals[String(parts[1])], let count = UInt32(parts[2]) {
            var little = count.littleEndian
            let data = Data(bytes: &little, count: 4)
            _ = manager.updateValue(data, for: number, onSubscribedCentrals: [central])
        }
    }
}

let peripheral = Peripheral()
DispatchQueue.global().async {
    while let line = readLine() { DispatchQueue.main.async { peripheral.handle(line) } }
    // The app closed the pipe.
    exit(0)
}
dispatchMain()
