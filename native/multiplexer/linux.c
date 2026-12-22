// SPDX-License-Identifier: GPL-3.0-or-later
// Copyright (c) 2026 MT_SW
// The Bluetooth peripheral of the Linux app (BlueZ over D-Bus). It only moves bytes; the app decides what they are.
#include <gio/gio.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <unistd.h>

#define ROOT "/pl/sw/mt"
#define SERVICE ROOT "/service0"
#define TO_RADIO SERVICE "/char0"
#define FROM_RADIO SERVICE "/char1"
#define FROM_NUM SERVICE "/char2"
#define ADVERT ROOT "/advert"
#define AGENT ROOT "/agent"
#define SERVICE_UUID "6ba1b218-15a8-461f-9fa8-5dcae273eafd"

static const char *local_name = "MT_SW";

static const char *XML =
    "<node>"
    "<interface name='org.bluez.GattService1'><property name='UUID' type='s' access='read'/>"
    "<property name='Primary' type='b' access='read'/></interface>"
    "<interface name='org.bluez.GattCharacteristic1'>"
    "<method name='ReadValue'><arg type='a{sv}' direction='in'/><arg type='ay' direction='out'/></method>"
    "<method name='WriteValue'><arg type='ay' direction='in'/><arg type='a{sv}' direction='in'/></method>"
    "<method name='StartNotify'/><method name='StopNotify'/>"
    "<property name='UUID' type='s' access='read'/><property name='Service' type='o' access='read'/>"
    "<property name='Flags' type='as' access='read'/></interface>"
    "<interface name='org.bluez.LEAdvertisement1'><method name='Release'/>"
    "<property name='Type' type='s' access='read'/><property name='ServiceUUIDs' type='as' access='read'/>"
    "<property name='LocalName' type='s' access='read'/></interface>"
    "<interface name='org.bluez.Agent1'><method name='Release'/><method name='Cancel'/>"
    "<method name='RequestPinCode'><arg type='o' direction='in'/><arg type='s' direction='out'/></method>"
    "<method name='RequestPasskey'><arg type='o' direction='in'/><arg type='u' direction='out'/></method>"
    "<method name='RequestConfirmation'><arg type='o' direction='in'/><arg type='u' direction='in'/></method>"
    "<method name='RequestAuthorization'><arg type='o' direction='in'/></method>"
    "<method name='AuthorizeService'><arg type='o' direction='in'/><arg type='s' direction='in'/></method>"
    "</interface>"
    "<interface name='org.freedesktop.DBus.ObjectManager'><method name='GetManagedObjects'>"
    "<arg type='a{oa{sa{sv}}}' direction='out'/></method></interface>"
    "</node>";

static GDBusConnection *bus;
static GHashTable *pending; // request number -> invocation
static GHashTable *offsets; // invocation -> offset of the first part
static GHashTable *values;  // device -> last frame, for reads in parts
static guint next_request;
static GDBusMethodInvocation *pairing; // the pairing waiting for the user
static char *pairing_device;
static enum { ASK_YES_NO, ASK_PIN, ASK_PASSKEY } pairing_kind; // what BlueZ waits for
static GHashTable *paired; // devices the user has accepted while sharing
static GHashTable *centrals; // devices that read or wrote our service: only their leaving restarts advertising

// Asks the app; the answer comes back as "pairing device yes|no", or the PIN when the code asked for is "?".
static void ask_pairing(GDBusMethodInvocation *call, const char *device, const char *code) {
    if (pairing) g_dbus_method_invocation_return_dbus_error(pairing, "org.bluez.Error.Canceled", "replaced");
    g_free(pairing_device);
    pairing = call;
    pairing_kind = ASK_YES_NO;
    pairing_device = g_strdup(device);
    printf("pair %s %s\n", device, code);
    fflush(stdout);
}

static void answer_pairing(const char *device, const char *answer) {
    if (!pairing || strcmp(device, pairing_device)) return;
    if (strcmp(answer, "no")) {
        g_hash_table_add(paired, g_strdup(device));
        // A trusted device connects later without any question.
        g_dbus_connection_call(bus, "org.bluez", device, "org.freedesktop.DBus.Properties", "Set",
                               g_variant_new("(ssv)", "org.bluez.Device1", "Trusted", g_variant_new_boolean(TRUE)),
                               NULL, G_DBUS_CALL_FLAGS_NONE, -1, NULL, NULL, NULL);
        if (pairing_kind == ASK_PIN)
            g_dbus_method_invocation_return_value(pairing, g_variant_new("(s)", answer));
        else if (pairing_kind == ASK_PASSKEY)
            g_dbus_method_invocation_return_value(pairing, g_variant_new("(u)", (guint32) strtoul(answer, NULL, 10)));
        else
            g_dbus_method_invocation_return_value(pairing, NULL);
    } else {
        g_dbus_method_invocation_return_dbus_error(pairing, "org.bluez.Error.Rejected", "rejected by the user");
    }
    pairing = NULL;
}

static const char *uuid_of(const char *path) {
    if (!strcmp(path, SERVICE)) return SERVICE_UUID;
    if (!strcmp(path, TO_RADIO)) return "f75c76d2-129e-4dad-a1dd-7866124401e7";
    if (!strcmp(path, FROM_RADIO)) return "2c55e69e-4993-11ed-b878-0242ac120002";
    return "ed9da18c-a800-4f66-a670-aa7547e34453";
}

static GVariant *property(GDBusConnection *c, const gchar *sender, const gchar *path, const gchar *iface,
                          const gchar *name, GError **error, gpointer data) {
    if (!strcmp(name, "UUID")) return g_variant_new_string(uuid_of(path));
    if (!strcmp(name, "Primary")) return g_variant_new_boolean(TRUE);
    if (!strcmp(name, "Service")) return g_variant_new_object_path(SERVICE);
    if (!strcmp(name, "Type")) return g_variant_new_string("peripheral");
    if (!strcmp(name, "LocalName")) return g_variant_new_string(local_name);
    if (!strcmp(name, "ServiceUUIDs")) {
        const gchar *list[] = {SERVICE_UUID, NULL};
        return g_variant_new_strv(list, -1);
    }
    const gchar *write[] = {"write", NULL};
    const gchar *read[] = {"read", NULL};
    const gchar *number[] = {"read", "notify", NULL};
    return g_variant_new_strv(!strcmp(path, TO_RADIO) ? write : !strcmp(path, FROM_RADIO) ? read : number, -1);
}

static GVariant *properties_of(const char *path) {
    const char *names[] = {"UUID", "Primary", "Service", "Flags"};
    gboolean service = !strcmp(path, SERVICE);
    GVariantBuilder b;
    g_variant_builder_init(&b, G_VARIANT_TYPE("a{sv}"));
    for (int i = 0; i < 4; i++) {
        if (service ? i > 1 : i == 1) continue;
        g_variant_builder_add(&b, "{sv}", names[i], property(NULL, NULL, path, NULL, names[i], NULL, NULL));
    }
    return g_variant_builder_end(&b);
}

// "/org/bluez/hci0/dev_AA_BB" is a valid id without spaces.
static const char *device_of(GVariant *options, guint16 *offset) {
    const char *device = "unknown";
    g_variant_lookup(options, "device", "&o", &device);
    *offset = 0;
    g_variant_lookup(options, "offset", "q", offset);
    return device;
}

static void reply_bytes(GDBusMethodInvocation *call, GBytes *bytes, gsize offset) {
    gsize size = 0;
    const guchar *data = bytes ? g_bytes_get_data(bytes, &size) : NULL;
    if (offset > size) offset = size;
    GVariant *array = g_variant_new_fixed_array(G_VARIANT_TYPE_BYTE, size ? data + offset : NULL, size - offset, 1);
    g_dbus_method_invocation_return_value(call, g_variant_new("(@ay)", array));
}

static void method(GDBusConnection *c, const gchar *sender, const gchar *path, const gchar *iface,
                   const gchar *name, GVariant *args, GDBusMethodInvocation *call, gpointer data) {
    if (!strcmp(name, "GetManagedObjects")) {
        const char *paths[] = {SERVICE, TO_RADIO, FROM_RADIO, FROM_NUM};
        GVariantBuilder objects;
        g_variant_builder_init(&objects, G_VARIANT_TYPE("a{oa{sa{sv}}}"));
        for (int i = 0; i < 4; i++) {
            GVariantBuilder interfaces;
            g_variant_builder_init(&interfaces, G_VARIANT_TYPE("a{sa{sv}}"));
            g_variant_builder_add(&interfaces, "{s@a{sv}}",
                                  i == 0 ? "org.bluez.GattService1" : "org.bluez.GattCharacteristic1",
                                  properties_of(paths[i]));
            g_variant_builder_add(&objects, "{oa{sa{sv}}}", paths[i], &interfaces);
        }
        g_dbus_method_invocation_return_value(call, g_variant_new("(a{oa{sa{sv}}})", &objects));
    } else if (!strcmp(name, "RequestPinCode") || !strcmp(name, "RequestPasskey")) {
        // A radio with a PIN asks while the app connects to it: the user types the PIN in the app.
        const char *device;
        g_variant_get(args, "(&o)", &device);
        ask_pairing(call, device, "?");
        pairing_kind = !strcmp(name, "RequestPinCode") ? ASK_PIN : ASK_PASSKEY;
    } else if (!strcmp(name, "RequestConfirmation")) {
        const char *device;
        guint32 passkey;
        g_variant_get(args, "(&ou)", &device, &passkey);
        char code[16];
        snprintf(code, sizeof code, "%06u", passkey);
        ask_pairing(call, device, code);
    } else if (!strcmp(name, "RequestAuthorization")) {
        const char *device;
        g_variant_get(args, "(&o)", &device);
        ask_pairing(call, device, "-");
    } else if (!strcmp(name, "AuthorizeService")) {
        const char *device, *uuid;
        g_variant_get(args, "(&o&s)", &device, &uuid);
        if (g_hash_table_contains(paired, device))
            g_dbus_method_invocation_return_value(call, NULL);
        else
            g_dbus_method_invocation_return_dbus_error(call, "org.bluez.Error.Rejected", "not paired here");
    } else if (!strcmp(name, "Cancel")) {
        if (pairing) g_dbus_method_invocation_return_dbus_error(pairing, "org.bluez.Error.Canceled", "cancelled");
        pairing = NULL;
        printf("unpair -\n");
        g_dbus_method_invocation_return_value(call, NULL);
    } else if (!strcmp(name, "ReadValue")) {
        GVariant *options = g_variant_get_child_value(args, 0);
        guint16 offset;
        const char *device = device_of(options, &offset);
        g_hash_table_add(centrals, g_strdup(device));
        printf("central %s\n", device);
        if (strcmp(path, FROM_RADIO)) {
            static const guchar zero[4];
            GBytes *bytes = g_bytes_new(zero, 4);
            reply_bytes(call, bytes, offset);
            g_bytes_unref(bytes);
        } else if (offset > 0) {
            reply_bytes(call, g_hash_table_lookup(values, device), offset);
        } else {
            guint number = ++next_request;
            g_hash_table_insert(pending, GUINT_TO_POINTER(number), call);
            g_hash_table_insert(offsets, call, g_strdup(device));
            printf("read %u %s\n", number, device);
        }
        g_variant_unref(options);
    } else if (!strcmp(name, "WriteValue")) {
        GVariant *value = g_variant_get_child_value(args, 0);
        GVariant *options = g_variant_get_child_value(args, 1);
        guint16 offset;
        const char *device = device_of(options, &offset);
        g_hash_table_add(centrals, g_strdup(device));
        gsize size = 0;
        const guchar *bytes = g_variant_get_fixed_array(value, &size, 1);
        printf("central %s\nwrite %s ", device, device);
        for (gsize i = 0; i < size; i++) printf("%02x", bytes[i]);
        printf("\n");
        g_dbus_method_invocation_return_value(call, NULL);
        g_variant_unref(value);
        g_variant_unref(options);
    } else {
        g_dbus_method_invocation_return_value(call, NULL);
    }
    fflush(stdout);
}

static const GDBusInterfaceVTable TABLE = {method, property, NULL, {0}};

// BlueZ sends a notification to the subscribed devices when the Value property changes.
static void notify_number(guint32 count) {
    guchar little[4] = {count & 255, (count >> 8) & 255, (count >> 16) & 255, (count >> 24) & 255};
    GVariantBuilder changed;
    g_variant_builder_init(&changed, G_VARIANT_TYPE("a{sv}"));
    g_variant_builder_add(&changed, "{sv}", "Value", g_variant_new_fixed_array(G_VARIANT_TYPE_BYTE, little, 4, 1));
    g_dbus_connection_emit_signal(bus, NULL, FROM_NUM, "org.freedesktop.DBus.Properties", "PropertiesChanged",
                                  g_variant_new("(sa{sv}as)", "org.bluez.GattCharacteristic1", &changed, NULL),
                                  NULL);
}

static void advertise_again(void);

static void device_changed(GDBusConnection *c, const gchar *sender, const gchar *path, const gchar *iface,
                           const gchar *signal, GVariant *args, gpointer data) {
    GVariant *changed = g_variant_get_child_value(args, 1);
    gboolean connected = TRUE;
    // The radios the app itself connects to as a client also leave this way; only a device that used our service
    // may restart the advertising, or every radio link ending would unregister and register it again.
    if (g_variant_lookup(changed, "Connected", "b", &connected) && !connected && g_hash_table_contains(centrals, path)) {
        printf("gone %s\n", path);
        fflush(stdout);
        g_hash_table_remove(values, path);
        g_hash_table_remove(centrals, path);
        advertise_again();
    }
    g_variant_unref(changed);
}

// A line from the app: "value request hex" or "notify id number".
static gboolean line_from_app(GIOChannel *channel, GIOCondition condition, gpointer loop) {
    gchar *line = NULL;
    if (g_io_channel_read_line(channel, &line, NULL, NULL, NULL) != G_IO_STATUS_NORMAL) {
        g_main_loop_quit(loop);
        return FALSE;
    }
    gchar **parts = g_strsplit(g_strchomp(line), " ", 3);
    if (g_strv_length(parts) >= 2 && !strcmp(parts[0], "value")) {
        gpointer key = GUINT_TO_POINTER((guint) strtoul(parts[1], NULL, 10));
        GDBusMethodInvocation *call = g_hash_table_lookup(pending, key);
        if (call) {
            const char *hex = parts[2] ? parts[2] : "";
            gsize size = strlen(hex) / 2;
            guchar *data = g_malloc(size + 1);
            for (gsize i = 0; i < size; i++)
                data[i] = (guchar) (g_ascii_xdigit_value(hex[2 * i]) * 16 + g_ascii_xdigit_value(hex[2 * i + 1]));
            GBytes *bytes = g_bytes_new_take(data, size);
            g_hash_table_insert(values, g_strdup(g_hash_table_lookup(offsets, call)), g_bytes_ref(bytes));
            g_hash_table_remove(offsets, call);
            g_hash_table_remove(pending, key);
            reply_bytes(call, bytes, 0);
            g_bytes_unref(bytes);
        }
    } else if (g_strv_length(parts) == 3 && !strcmp(parts[0], "pairing")) {
        answer_pairing(parts[1], parts[2]);
    } else if (g_strv_length(parts) == 3 && !strcmp(parts[0], "notify")) {
        notify_number((guint32) strtoul(parts[2], NULL, 10));
    }
    g_strfreev(parts);
    g_free(line);
    return TRUE;
}

static void registered(GObject *source, GAsyncResult *result, gpointer what) {
    GError *error = NULL;
    GVariant *reply = g_dbus_connection_call_finish(bus, result, &error);
    printf("log %s %s\n", (const char *) what, error ? error->message : "ok");
    fflush(stdout);
    if (reply) g_variant_unref(reply);
    g_clear_error(&error);
}

static void register_at(const char *iface, const char *method_name, const char *path) {
    GVariantBuilder options;
    g_variant_builder_init(&options, G_VARIANT_TYPE("a{sv}"));
    g_dbus_connection_call(bus, "org.bluez", "/org/bluez/hci0", iface, method_name,
                           g_variant_new("(oa{sv})", path, &options), NULL, G_DBUS_CALL_FLAGS_NONE, -1, NULL,
                           registered, (gpointer) method_name);
}

// Some adapters stay silent after a connection ends, so the advertisement is registered anew.
static void advertise_again(void) {
    g_dbus_connection_call(bus, "org.bluez", "/org/bluez/hci0", "org.bluez.LEAdvertisingManager1",
                           "UnregisterAdvertisement", g_variant_new("(o)", ADVERT), NULL, G_DBUS_CALL_FLAGS_NONE, -1,
                           NULL, registered, (gpointer) "UnregisterAdvertisement");
    register_at("org.bluez.LEAdvertisingManager1", "RegisterAdvertisement", ADVERT);
}

int main(int argc, char **argv) {
    if (argc > 1) local_name = argv[1];
    bus = g_bus_get_sync(G_BUS_TYPE_SYSTEM, NULL, NULL);
    if (!bus) return 1;
    pending = g_hash_table_new(NULL, NULL);
    offsets = g_hash_table_new_full(NULL, NULL, NULL, g_free);
    values = g_hash_table_new_full(g_str_hash, g_str_equal, g_free, (GDestroyNotify) g_bytes_unref);
    paired = g_hash_table_new_full(g_str_hash, g_str_equal, g_free, NULL);
    centrals = g_hash_table_new_full(g_str_hash, g_str_equal, g_free, NULL);
    GDBusNodeInfo *info = g_dbus_node_info_new_for_xml(XML, NULL);
    const char *paths[] = {ROOT, SERVICE, TO_RADIO, FROM_RADIO, FROM_NUM, ADVERT};
    const char *interfaces[] = {"org.freedesktop.DBus.ObjectManager", "org.bluez.GattService1",
                                "org.bluez.GattCharacteristic1", "org.bluez.GattCharacteristic1",
                                "org.bluez.GattCharacteristic1", "org.bluez.LEAdvertisement1"};
    for (int i = 0; i < 6; i++)
        g_dbus_connection_register_object(bus, paths[i], g_dbus_node_info_lookup_interface(info, interfaces[i]),
                                          &TABLE, NULL, NULL, NULL);
    g_dbus_connection_signal_subscribe(bus, "org.bluez", "org.freedesktop.DBus.Properties", "PropertiesChanged",
                                       NULL, "org.bluez.Device1", G_DBUS_SIGNAL_FLAGS_NONE, device_changed, NULL,
                                       NULL);
    g_dbus_connection_register_object(bus, AGENT, g_dbus_node_info_lookup_interface(info, "org.bluez.Agent1"),
                                      &TABLE, NULL, NULL, NULL);
    // The default agent while the helper runs; BlueZ drops it when the helper ends.
    g_dbus_connection_call(bus, "org.bluez", "/org/bluez", "org.bluez.AgentManager1", "RegisterAgent",
                           g_variant_new("(os)", AGENT, "KeyboardDisplay"), NULL, G_DBUS_CALL_FLAGS_NONE, -1, NULL,
                           registered, (gpointer) "RegisterAgent");
    g_dbus_connection_call(bus, "org.bluez", "/org/bluez", "org.bluez.AgentManager1", "RequestDefaultAgent",
                           g_variant_new("(o)", AGENT), NULL, G_DBUS_CALL_FLAGS_NONE, -1, NULL, registered,
                           (gpointer) "RequestDefaultAgent");
    register_at("org.bluez.GattManager1", "RegisterApplication", ROOT);
    register_at("org.bluez.LEAdvertisingManager1", "RegisterAdvertisement", ADVERT);
    GMainLoop *loop = g_main_loop_new(NULL, FALSE);
    GIOChannel *input = g_io_channel_unix_new(STDIN_FILENO);
    g_io_add_watch(input, G_IO_IN | G_IO_HUP, line_from_app, loop);
    g_main_loop_run(loop);
    return 0;
}
