---
title: Uygulama İşlevleri
parent: Kullanım Kılavuzu
nav_order: 19
last_updated: 2026-10-21
description: MT_SW özelliklerini Android sistemine ve Gemini gibi cihaz üzerindeki yapay zekâ asistanlarına açın; uygulamayı açmadan ağ iş akışlarını çalıştırabilsinler.
aliases:
  - app-functions
  - system-ai
  - gemini
  - assistant
---

# Uygulama İşlevleri

Uygulama işlevleri, MT_SW özelliklerini Android App Functions API üzerinden Android sistemine ve Gemini gibi cihaz üzerindeki yapay zekâ asistanlarına açar. Bunlar açıkken asistan sizin yerinize ağ iş akışlarını bulup çalıştırabilir; örneğin mesaj göndermek ya da ağ durumunuzu kontrol etmek gibi. Uygulamayı açmanız gerekmez. Uygulama işlevleri **yalnızca Google sürümündeki Android yapılarında** kullanılabilir.

> ℹ️ **Not:** Bu, uygulama içindeki **Chirpy** asistanından ayrıdır. Uygulama işlevleri *sistemin* yapay zekâ asistanının ağınızda işlem yapmasına izin verir; Chirpy ise MT_SW uygulamasının içindeki sohbet asistanıdır.

## Uygulama işlevlerini açma

Uygulama işlevlerini **Ayarlar → Sistem yapay zekâsı** bölümünden yönetin. Ekranda şunlar bulunur:

- **"Yapay zekâya erişime izin ver"** etiketli bir **ana anahtar**, altyazısı *"Sistem yapay zekâ asistanlarının (ör. Gemini) ağ işlevlerini bulmasına ve kullanmasına izin verin"*. Kapalıyken sisteme hiçbir işlev açılmaz.
- **Her işlev için ayrı bir anahtar**; böylece yalnızca istediğiniz özellikleri açabilirsiniz.

> ⚠️ **Önemli:** Uygulama işlevleri açık olarak gelir. Google sürümündeki Android yapısında ana anahtar ve her işlev, **Mesaj gönder** dahil, baştan açık başlar. Bu yüzden **Yapay zekâya erişime izin ver** seçeneğini kapatana kadar asistan ağ verilerinizi okuyabilir ve ağınıza mesaj gönderebilir.

İşlevler iki bölümde gruplanmıştır: ağınızda bir şeyi değiştiren ya da ağa veri gönderen **Yazma işlevleri** ve yalnızca bilgi döndüren **Okuma işlevleri**.

![Ana ve işlev anahtarlarını gösteren uygulama işlevleri ekranı](../../assets/screenshots/app-functions_settings.png)

Ekran görüntüsünde işlev başına denetimi göstermek için **Mesaj gönder** ve **Son mesajları al** kapalıdır; temiz kurulumda tüm anahtarlar açık görünür.

### Yazma işlevleri

| İşlev | Ne yapar |
|----------|--------------|
| **Mesaj gönder** | Bir kişiye (doğrudan mesaj) ya da bir kanala metin mesajı gönderir. 228 bayttan uzun metni reddeder ve dakikada en fazla beş mesaj gönderir; bu yüzden asistanın yazdığı mesajları kısa tutun. |

### Okuma işlevleri

| İşlev | Ne döndürür |
|-----------------|-----------------|
| **Ağ durumunu al** | Bir düğüme bağlı olup olmadığınız ve kaç düğümün çevrimiçi olduğu. |
| **Düğüm listesini al** | Ağınızdaki düğümlerin listesi. |
| **Kanal bilgisini al** | Kanallarınız hakkında bilgi. |
| **Cihaz durumunu al** | Bağlı düğümünüzün durumu. |
| **Düğüm ayrıntılarını al** | Belirli bir düğüm hakkında ayrıntılı bilgi. |
| **Ağ ölçümlerini al** | Ağınızdan gelen telemetri ve ölçümler. |
| **Son mesajları al** | Sohbetlerinizdeki son mesajlar. |
| **Okunmamış özetini al** | Okunmamış mesajların özeti. |

## Gizlilik

> 🔒 **Gizlilik:** **Mesaj gönder** işlevi, asistanın sizin adınıza ağınıza mesaj göndermesine izin verir; okuma işlevleri ise düğüm, mesaj ve ölçüm verilerini asistana açar. Hepsi baştan açık başladığı için burada yapacağınız seçim, neyi açacağınızdan çok neyi kapatacağınızdır. Her işlevin kendi anahtarı vardır ve **Yapay zekâya erişime izin ver** hepsini bir anda kapatır.

## İlgili konular

- [Mesajlar ve kanallar](messages-and-channels) — uygulamada doğrudan mesaj gönderme
- [Düğümler](nodes) — okuma işlevlerinin kullandığı düğüm listesi
- [Düğüm ölçümleri](node-metrics) — "Ağ ölçümlerini al" işlevinin arkasındaki telemetri
