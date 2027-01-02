---
title: Masaüstü Uygulaması
parent: Kullanım Kılavuzu
nav_order: 14
last_updated: 2026-12-27
description: Install and use the MT_SW Desktop app on Linux, macOS, and Windows — connections, feature parity, and keyboard shortcuts.
aliases:
  - desktop
  - linux
  - macos
  - windows
  - jvm
---

# Masaüstü Uygulaması

Bu sayfa MT_SW masaüstü uygulamasının kurulumunu, bir düğüme bağlanmayı ve uygulamanın Android'den nasıl farklı olduğunu anlatır. Masaüstü uygulaması çekirdek kodunu Kotlin Multiplatform üzerinden Android ile paylaşır; bu yüzden çoğu özellik Linux, macOS ve Windows'ta aynı çalışır.

## Kurulum

### Linux

- `.deb`, `.rpm` veya `.AppImage` paketini [sürüm sayfasından](https://github.com/meshtastic/Meshtastic-Android/releases) indirin. Her biri x86_64 ve arm64 (aarch64) sürümleriyle gelir.
- `.deb` paketi `fonts-noto-color-emoji` paketini önerir. Emojiler sistemin yazı tiplerinden çizilir; bu yüzden Raspberry Pi OS gibi renkli emoji yazı tipi olmayan minimal bir masaüstünde bu paketi kurun, aksi halde emojiler kutu olarak görünür. Ayrıca masaüstü bildirimleri için gereken `libnotify4` paketini de önerir. `.rpm` ve `.AppImage` bu önerileri içermez.
- Veya Flathub'dan kurun: `flatpak install flathub org.meshtastic.MeshtasticDesktop`
- Veya kaynak kodundan derleyin: `./kotlin run -m desktopApp`

### macOS

- `.dmg` paketini [sürüm sayfasından](https://github.com/meshtastic/Meshtastic-Android/releases) indirin. Yalnızca Apple silikon için derlenmiştir.
- Veya kaynak kodundan derleyin

### Windows

- `.msi` veya `.exe` kurulum dosyasını [sürüm sayfasından](https://github.com/meshtastic/Meshtastic-Android/releases) indirin. İkisi de x64 sürümüdür.
- Veya kaynak kodundan derleyin

## Düğümünüzü bağlama

Üç bağlantı türünün hepsi, Android'deki gibi **Bağlan** sekmesinde bulunur. Taşıma seçiciyle birini seçin. Tam anlatım için bkz. [Bağlantılar](connections).

### USB seri (birincil)

Masaüstünde en güvenilir bağlantı yöntemi:

Düğümünüzü USB ile bağlayın, taşıma seçicide **USB**'yi seçin ve listedeki düğümün seri bağlantı noktasına tıklayın. Liste, bağlantı noktaları göründükçe ve kaybolduklarında kendiliğinden yenilenir.

### TCP/IP

Ağa bağlı düğümler için taşıma seçicide **Ağ**'ı seçin, sonra şunlardan birini yapın:

1. **Ağ cihazlarını tara**'yı açın ve tarama bulduğu bir düğüme tıklayın veya
2. **Cihazı elle ekle…** düğmesine tıklayın ve düğümün IP adresini ya da ana bilgisayar adını ve bağlantı noktasını girin (varsayılan: `4403`).

### Bluetooth (BLE)

Bluetooth Low Energy masaüstünde [Kable](https://github.com/JuulLabs/kable) kütüphanesi üzerinden desteklenir:

1. Sisteminizde bir Bluetooth adaptörü olduğundan emin olun ve taşıma seçicide **Bluetooth**'u seçin.
2. **Bluetooth cihazlarını tara**'ya tıklayın, sonra listeden düğümünüzü seçin.

## Özellik eşdeğerliği

| Özellik | Android | Masaüstü | Notlar |
|---------|---------|---------|-------|
| Mesajlaşma | ✓ | ✓ | Tam eşdeğerlik |
| Düğüm listesi | ✓ | ✓ | Tam eşdeğerlik |
| Harita | ✓ | ✓ | Altlık ve kaplama seçicileri ile özel karo kaynakları olan etkileşimli MapLibre haritası. Çevrimdışı arazi (gölgeli kabartma ve eş yükselti eğrileri) indirilebilir; çevrimdışı altlık paketleri ve yerel `.mbtiles` arşivleri indirilemez |
| Harita katmanları (`.kml`/`.kmz`/GeoJSON) | ✓ | ✓ | Android ile aynı katman deposu ve pencere; içe aktarılan dosyalar masaüstü haritasında çizilir |
| Saha Planlayıcı | ✓ | ✓ | Kapsama tahminini uygulama içinde hesaplar ve Android'deki gibi haritaya bir katman olarak ekler |
| Ayarlar | ✓ | ✓ | Tam eşdeğerlik |
| Bluetooth (BLE) | ✓ | ✓ | Masaüstünde Kable üzerinden |
| Firmware güncellemesi | ✓ | ✓ | Uygulama içi USB, BLE ve Wi-Fi (ESP32) güncellemesi Android ile aynı çalışır. USB bakım akışı — nRF52/RP2040 fabrika silme ve önyükleyici yükseltmesi — yalnızca Android'de vardır |
| Bildirimler | ✓ | ✓ | Yerel işletim sistemi bildirimleri |
| Pencere öğeleri (widget) | ✓ | ✗ | Yalnızca Android |
| Yapay zekâ asistanı (Chirpy) | ✓* | ✗ | Yalnızca Google sürümü Android |
| Uygulama İşlevleri (sistem yapay zekâsı) | ✓† | ✗ | Yalnızca Google sürümü Android |

*Chirpy yapay zekâsı, desteklenen donanımlı Google sürüm yapılarında Android 14 veya üzerini gerektirir.

†Uygulama İşlevleri, Google sürüm yapılarında uygulama eylemlerini Android sistem yapay zekâsına açar. Bkz. [Uygulama İşlevleri](app-functions).

## Arayüz farkları

Masaüstü uygulaması aynı Compose Multiplatform arayüzünü kullanır; daha büyük ekranlara ve masaüstü etkileşimine uyarlanmıştır.

### Klavye kısayolları

Kısayollarda macOS'ta **⌘** (Command), Windows ve Linux'ta **Ctrl** kullanılır. (Super / Windows tuşu atanmamıştır.)

| Kısayol | Eylem |
|----------|--------|
| **⌘/Ctrl+Q** | Uygulamadan çık |
| **⌘/Ctrl+,** | Ayarlar'ı aç |
| **⌘/Ctrl+1** | Mesajlar sekmesine geç |
| **⌘/Ctrl+2** | Düğümler sekmesine geç |
| **⌘/Ctrl+3** | Harita sekmesine geç |
| **⌘/Ctrl+4** | Bağlan sekmesine geç |
| **⌘/Ctrl+/** | Hakkında'yı aç |

### Pencere ve sistem tepsisi

- **Pencere boyutlandırma** — duyarlı düzen pencere boyutuna uyum sağlar
- **Sistem tepsisi** — pencereyi kapatmak, mesh işlemlerinin arka planda sürmesi için sistem tepsisine küçültür; tepsi simgesine tıklanarak pencerenin geri getirilebilmesi şartıyla. Linux'ta bunun için bir StatusNotifierItem tepsisi olan bir masaüstü ortamı gerekir. Böyle bir tepsi yoksa kapatma uygulamadan çıkar
- **Tepsi menüsü** — **MT_SW'yi göster** veya **Çık** için tepsi simgesine sağ tıklayın. Bir düğüm bağlıyken menüde ayrıca onun adı, okunmamış mesajları ve pil seviyesi görünür
- **Okunmamış sayısı** — macOS'ta Dock simgesi kaç mesajın okunmadığını gösterir
- **Daha fazla pencere** — **Pencere → Haritayı yeni pencerede aç** haritayı kendi penceresinde açar; bir sohbetin veya düğümün ayrıntılarının üstündeki **Panelde aç** aynısını o ekran için yapar
- **Sabitlenmiş panolar** — **Pencere → Pano sabitle**, **Telemetri**, **Düğüm izleyici** veya **Rota izleme**'yi diğer uygulamaların üstünde kalan küçük bir pencere olarak sabitler. Üstündeki düğmeler **Her zaman üstte** seçeneğini kapatır, saydamlığı %40'a kadar düşürür ve pencereyi kapatır
- **Hatırlanan düzen** — uygulamayı kapattığınızda açık olan pencereler ve panolar bir sonraki açılışta kaldıkları yerde geri gelir
- **Uyku** — bilgisayar bir firmware güncellemesi sırasında ve cihazı uyanık tutmak üzere ayarlanmış bir mesh keşif taramasında, tarama ekranı açık kaldığı sürece uyanık kalır
- **Fare etkileşimi** — üzerine gelme durumları ve standart masaüstü gezinmesi

### Bildirim tercihleri

Masaüstü uygulaması hangi bildirimlerin gösterileceğini denetlemek için uygulama içi anahtarlar sunar. Bunları Ayarlar ekranındaki **Uygulama bildirimleri** bölümünde bulursunuz: **Doğrudan mesaj bildirimleri**, **Yeni düğüm bildirimleri**, **Düşük pil bildirimleri**, **Tepki bildirimleri**, **İşaretçi bildirimleri**, **Düğüm bekçisi (bir düğüm sessiz)**, **Alarm bildirimleri** (zilli mesajlar), **Radyodan bildirimler** ve **Güncelleme bildirimleri**.

Windows ve macOS’ta mesaj bildirimleri konuşmaya göre gruplanır.

## Yerleşik belge tarayıcısı

Masaüstü uygulaması, yardım içeriğine uygulamadan çıkmadan hızlıca bakmak için yerleşik bir belge tarayıcısı içerir.

![İçindekiler tablosu olan belge tarayıcısı](../../assets/screenshots/docs-browser_toc.png)

Tarayıcı, tüm belgelerdeki sayfa başlıklarında ve anahtar kelimelerde arama yapar:

![Belge tarayıcısında arama](../../assets/screenshots/docs-browser_search.png)

Tek tek belge sayfaları tam biçimlendirmeyle gösterilir:

![Bir belge sayfası](../../assets/screenshots/docs-browser_page.png)

## Kaynak koddan derleme

```shell
git clone https://github.com/meshtastic/Meshtastic-Android.git
cd Meshtastic-Android
./kotlin run -m desktopApp
```

Gereksinimler:
- JDK için kurulacak bir şey yok: `./kotlin` sarmalayıcısı Kotlin Toolchain'i indirir ve kendi JDK'sını hazırlar
- Yalnızca masaüstü derlemeleri için Android SDK gerekmez

## Bilinen sınırlamalar

- Çevrimdışı altlık indirmeleri ve yerel `.mbtiles` arşivleri masaüstünde kullanılamaz. Çevrimdışı arazi kullanılabilir — bkz. [Harita ve İşaretçiler](map-and-waypoints).
- `.kml`/`.kmz`/GeoJSON katmanı içe aktarma çalışır — bkz.
  [Harita ve İşaretçiler](map-and-waypoints#harita-katmanları). Özel ağ karo kaynakları da çalışır —
  bkz. [Harita ve İşaretçiler](map-and-waypoints#kendi-döşeme-kaynağınızı-ekleme)
- USB bakım akışı — nRF52/RP2040 fabrika silme ve önyükleyici yükseltmesi — yalnızca Android'dedir; masaüstü uygulaması bunu sunmaz. Bunun yerine [Web Flasher](https://flasher.meshtastic.org) kullanın
- Bazı Android'e özgü özellikler (pencere öğeleri, belirli bildirim kanalları) kullanılamaz
- Düşük donanımlı makinelerde Compose Desktop'ta performans değişebilir. Uygulama, makinenin RAM'inin %90'ına kadar yığın belleği kullanabilir (asistanın modeli ve haritalar yer ister); JVM yalnızca gerçekten kullandığını alır
- Masaüstünde BLE eşleştirmesi (bağlama) desteklenmez (eşleştirme bağlama olmadan çalışır)

## Uygulama başlamazsa

Her başlatmada MT_SW veri klasörüne (uygulamanın verilerini tuttuğu klasör) yeni bir `startup.log` yazılır. Uygulama sürümünü, işletim sistemini ve uygulamanın ulaştığı başlangıç adımlarını listeler. Bir hata uygulamayı durdurursa bir mesaj nedeni ve dosyayı belirtir.

`startup.log` dosyasını [sorun takip sistemine](https://github.com/MT-SW/MT_SW_APP/issues) gönderdiğiniz rapora ekleyin. Uygulamayı yeniden başlatmadan önce kopyalayın, çünkü bir sonraki başlatma bu dosyanın yerini alır.

## İlgili konular

- [Bağlantılar](connections) — bağlantı yöntemlerine genel bakış
- [Firmware güncellemeleri](firmware) — uygulama içi USB, BLE ve Wi-Fi güncellemesi Android'deki gibi çalışır
- [Harita ve İşaretçiler](map-and-waypoints) — altlıklar, katmanlar, özel karo kaynakları ve masaüstü haritasının yapmadıkları
