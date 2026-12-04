// SPDX-License-Identifier: GPL-3.0-or-later
// Copyright (c) 2026 MT_SW
// The Bluetooth peripheral of the Windows app. It only moves bytes; the app decides what they are.
using System.Collections.Concurrent;
using System.Runtime.InteropServices.WindowsRuntime;
using Windows.Devices.Bluetooth.GenericAttributeProfile;

var output = new object();
void Say(string line)
{
    lock (output) { Console.Out.WriteLine(line); Console.Out.Flush(); }
}

// Whatever ends the helper has to reach the log of the app.
AppDomain.CurrentDomain.UnhandledException += (_, args) =>
{
    var error = (Exception)args.ExceptionObject;
    Say($"log failed 0x{error.HResult:x8} {error.GetType().Name}: {error.Message.ReplaceLineEndings(" ")}");
    Environment.Exit(1);
};

var adapter = await Windows.Devices.Bluetooth.BluetoothAdapter.GetDefaultAsync();
if (adapter == null)
{
    Say("log failed noadapter");
    return;
}
Say($"log adapter lowEnergy={adapter.IsLowEnergySupported} peripheralRole={adapter.IsPeripheralRoleSupported}");
if (!adapter.IsPeripheralRoleSupported)
{
    Say("log failed unsupported");
    return;
}

var serviceId = Guid.Parse("6ba1b218-15a8-461f-9fa8-5dcae273eafd");
var created = await GattServiceProvider.CreateAsync(serviceId);
if (created.Error != Windows.Devices.Bluetooth.BluetoothError.Success)
{
    Say($"log service {created.Error}");
    return;
}
var provider = created.ServiceProvider;

async Task<GattLocalCharacteristic> Make(string uuid, GattCharacteristicProperties properties)
{
    var parameters = new GattLocalCharacteristicParameters
    {
        CharacteristicProperties = properties,
        ReadProtectionLevel = GattProtectionLevel.Plain,
        WriteProtectionLevel = GattProtectionLevel.Plain,
    };
    var result = await provider.Service.CreateCharacteristicAsync(Guid.Parse(uuid), parameters);
    return result.Characteristic;
}

var toRadio = await Make("f75c76d2-129e-4dad-a1dd-7866124401e7", GattCharacteristicProperties.Write);
var fromRadio = await Make("2c55e69e-4993-11ed-b878-0242ac120002", GattCharacteristicProperties.Read);
var fromNum = await Make(
    "ed9da18c-a800-4f66-a670-aa7547e34453",
    GattCharacteristicProperties.Read | GattCharacteristicProperties.Notify);

var pending = new ConcurrentDictionary<int, TaskCompletionSource<byte[]>>();
var reading = new ConcurrentDictionary<string, byte[]>();
var subscribed = new ConcurrentDictionary<string, GattSubscribedClient>();
var nextRequest = 0;

// One failed request (the other side has just gone) must not end the helper.
async Task Guard(string what, Func<Task> work)
{
    try { await work(); }
    catch (Exception error) { Say($"log {what} 0x{error.HResult:x8} {error.Message.ReplaceLineEndings(" ")}"); }
}

async void Read(GattLocalCharacteristic characteristic, GattReadRequestedEventArgs args) =>
    await Guard("read", () => Answer(characteristic, args));

async Task Answer(GattLocalCharacteristic characteristic, GattReadRequestedEventArgs args)
{
    using var deferral = args.GetDeferral();
    var id = args.Session.DeviceId.Id;
    var request = await args.GetRequestAsync();
    if (request == null) return;
    Say($"central {id}");
    var offset = (int)request.Offset;
    var value = new byte[4];
    if (characteristic.Uuid == fromRadio.Uuid)
    {
        if (offset == 0)
        {
            var number = Interlocked.Increment(ref nextRequest);
            var wait = new TaskCompletionSource<byte[]>();
            pending[number] = wait;
            Say($"read {number} {id}");
            var done = await Task.WhenAny(wait.Task, Task.Delay(2000));
            pending.TryRemove(number, out _);
            reading[id] = done == wait.Task ? wait.Task.Result : Array.Empty<byte>();
        }
        value = reading.TryGetValue(id, out var kept) ? kept : Array.Empty<byte>();
    }
    request.RespondWithValue(value.Skip(offset).ToArray().AsBuffer());
}

fromRadio.ReadRequested += Read;
fromNum.ReadRequested += Read;

toRadio.WriteRequested += async (_, args) => await Guard("write", async () =>
{
    using var deferral = args.GetDeferral();
    var id = args.Session.DeviceId.Id;
    var request = await args.GetRequestAsync();
    if (request == null) return;
    Say($"central {id}");
    Say($"write {id} {Convert.ToHexString(request.Value.ToArray()).ToLowerInvariant()}");
    if (request.Option == GattWriteOption.WriteWithResponse) request.Respond();
});

fromNum.SubscribedClientsChanged += (characteristic, _) =>
{
    var now = characteristic.SubscribedClients.ToDictionary(c => c.Session.DeviceId.Id);
    foreach (var id in subscribed.Keys.Where(id => !now.ContainsKey(id)).ToList())
    {
        subscribed.TryRemove(id, out var _);
        Say($"gone {id}");
    }
    foreach (var entry in now)
    {
        subscribed[entry.Key] = entry.Value;
        Say($"central {entry.Key}");
    }
};

provider.AdvertisementStatusChanged += (_, args) =>
    Say($"log advertisement {args.Status} {args.Error}");

provider.StartAdvertising(new GattServiceProviderAdvertisingParameters { IsConnectable = true, IsDiscoverable = true });
Say("log published");

// A line from the app: "value request hex" or "notify id number". The end of the input ends the program.
while (Console.In.ReadLine() is { } line)
{
    var parts = line.Split(' ', 3);
    if (parts.Length < 3) continue;
    if (parts[0] == "value" && int.TryParse(parts[1], out var key) && pending.TryGetValue(key, out var wait))
    {
        wait.TrySetResult(Convert.FromHexString(parts[2]));
    }
    else if (parts[0] == "notify" && subscribed.TryGetValue(parts[1], out var client)
             && uint.TryParse(parts[2], out var count))
    {
        // Not awaited: a slow notification must not hold back the answers to reads waiting in the input.
        _ = Guard("notify", async () => await fromNum.NotifyValueAsync(BitConverter.GetBytes(count).AsBuffer(), client));
    }
}
provider.StopAdvertising();
