---
title: Telemetri ve sensörler
parent: Kullanım Kılavuzu
nav_order: 9
last_updated: 2026-11-15
description: Sensor data on the mesh — supported environment, air quality, and power sensors, plus configuration and viewing guides.
aliases:
  - sensors
  - environment
  - weather
  - power-metrics
---

# Telemetri ve sensörler

Mesh düğümleri, sensör verilerini mesh ağı üzerinde toplayıp paylaşabilir. Telemetri, sensörlü düğümlerin çevresel, güç ve cihaz sağlığı bilgilerini yayımlamasına izin verir; bu bilgiler düğüm ayrıntı ekranında görünür ve zaman içinde günlüğe kaydedilir.

## Cihaz telemetrisi

Tüm mesh düğümleri temel cihaz telemetrisi bildirir:

| Ölçüm | Açıklama | Tipik aralık |
|--------|-------------|---------------|
| Pil seviyesi | Şarj yüzdesi | 0–100% |
| Gerilim | Pil gerilimi | 3.0–4.2 V (LiPo) |
| ChUtil | Yerel hava süresinin kullanım yüzdesi | 0–100% |
| AirUtil | Bu düğümün son bir saatin ne kadarını iletimde geçirdiğinin yüzdesi | 0–100% |
| Çalışma süresi | Son açılıştan bu yana geçen saniye | Değişken |

## Ortam sensörleri

Desteklenen çevre sensörleri:

### Sıcaklık ve nem

| Sensör | Sıcaklık | Nem | Basınç | Notlar |
|--------|-------------|----------|----------|-------|
| BME280 | ✓ | ✓ | ✓ | Önerilen hepsi bir arada |
| BME680 | ✓ | ✓ | ✓ | Gaz direnci/IAQ ekler |
| SHT31 | ✓ | ✓ | — | Yüksek doğruluk |
| MCP9808 | ✓ | — | — | Hassas sıcaklık |
| LPS22 | — | — | ✓ | Yalnızca basınç |

### Hava kalitesi

| Sensör | Ölçüm | Notlar |
|--------|--------|-------|
| BME680 | Gaz direnci / IAQ | Uçucu organik bileşikler |
| PMSA003I | PM1.0, PM2.5, PM10 | Bkz. [Hava kalitesi ölçümleri](#hava-kalitesi-ölçümleri) |
| SEN55 | PM, VOC, NOx, Sıcaklık, Nem | Çoklu sensör. VOC ve NOx indeksleri kart ve grafik serisi olarak görünür |
| SEN6x | PM, CO₂, Sıcaklık, Nem | Durum kaydı her zaman dışa aktarılır; bir arıza bildirdiğinde (fan, RH&T, gaz, CO₂, HCHO ya da PM), arıza adları bir Sensör durumu kartı olarak ve her Hava kalitesi günlük girişinde görünür |

### Toprak

| Ölçüm | Birim | Notlar |
|--------|------|-------|
| Toprak sıcaklığı | °C / °F | Toprak nemiyle birlikte toprak sondaları tarafından bildirilir |
| Toprak nemi | % | Hacimsel su içeriği |

İkisi de düğüm ayrıntı ekranında, diğer çevre okumalarının yanında bilgi kartları olarak görünür.

Toprak sondası ve su kalitesi sondası kimyası (pH, iletkenlik, tuzluluk, NPK, çözünmüş oksijen, ORP, bulanıklık, nitrat, amonyum, oksijen talebi, güneş ışınımı), bir düğüm bunlardan herhangi birini bildirdiğinde ayrıntı ekranında bir **Toprak ve su** satırı altında bilgi kartları olarak görünür ve düğüm veritabanı dışa aktarımına dahil edilir. Bu satırın grafik ya da günlük ekranı yoktur ve satırda istek düğmesi bulunmaz.

### Işık ve UV

| Sensör | Ölçüm |
|--------|--------|
| OPT3001 | Ortam ışığı (lüks) |
| VEML7700 | Ortam ışığı (lüks) |
| LTR390 | UV indeksi |

### Hava durumu ve diğer okumalar

| Ölçüm | Birim | Nerede görünür |
|--------|------|------------------|
| Rüzgâr hızı | km/h ya da mph | Kart ve grafik. Sensörler metre/saniye bildirir; uygulama bunu birim ayarınıza uyacak şekilde çevirir ve grafik karttaki birimi kullanır |
| Rüzgâr yönü, ani rüzgâr ve sakinlik | derece, km/h ya da mph | Ortam ölçümleri ekranında her okumayla birlikte listelenir; grafiğe dökülmez |
| Yağış, son bir saat ve son 24 saat | mm ya da in | Ortam ölçümleri ekranında her okumayla birlikte listelenir; grafiğe dökülmez |
| Şimşek, son bir saatteki çarpmalar ve fırtına mesafesi | sayı, km ya da mi | Kart ve Ortam ölçümleri ekranında her okumayla birlikte listelenir; grafiğe dökülmez. Bir AS3935 dedektöründen gelir. Fırtına mesafesi her zaman km ya da mi cinsindendir, çünkü dedektör tam kilometreleri çözer |
| Radyasyon | µR/h | Kart ve grafik |
| Ağırlık | kg ya da lb | Yalnızca kart — yük hücreleri, örneğin bir arı kovanı tartısı |
| Mesafe | mm ya da in | Yalnızca kart — su seviyesi, bir mesafe sensöründen |
| Çiy noktası | °C ya da °F | Yalnızca kart — sıcaklık ve nemden hesaplanır |
| 1-Wire sıcaklık | °C ya da °F | Kart ve grafik, en fazla sekiz DS18B20 benzeri sonda |
| ADC gerilimi | V | Kart ve grafik, en fazla sekiz ham analog kanal |

## Güç ölçümleri

INA serisi güç sensörü olan düğümler şunları bildirebilir:

| Ölçüm | Açıklama |
|--------|-------------|
| Gerilim | Kanal başına gerilim okuması |
| Akım | Kanal başına akım çekişi, mA cinsinden |

Düğüm ayrıntı ekranı, veri bildiren her kanal için — en fazla sekiz — yalnızca okunabilir kartlar gösterir. **Güç ölçümleri** satırındaki grafik düğmesini kullanarak grafik ekranını açın; bu ekran veri bildiren her kanal için bir çip listeler — en fazla sekiz — ve seçtiğiniz kanalı çizer. Çiplerin altındaki etiket alanında kanalı Güneş ya da Pil gibi bir adla yeniden adlandırın. Ayrı bir watt okuması yoktur; uygulama gerilimi ve akımı çizer, bunlardan güç hesaplamaz.

Güneş şarjını ya da uzak düğümlerdeki pil sağlığını izlemek için kullanışlıdır.

## Telemetriyi yapılandırma

1. **Ayarlar → Modül yapılandırması → Telemetri** bölümüne gidin.
2. Her ölçüm grubunun kendi açma/kapama anahtarı ve kendi aralığı vardır:
   - **Cihaz ölçümleri** — pil, gerilim, çalışma süresi, ChUtil ve AirUtil. Anahtarı **Cihaz ölçümlerini yayımla** yalnızca yazılım 2.7.13 ve sonrasında görünür. Kapalıyken düğüm bu ölçümleri mesh'e yayımlamayı durdurur, ama yine de bağlı uygulamaya gönderir; daha eski yazılımda aralığı değiştirebilirsiniz ama yayını durduramazsınız
   - **Ortam ölçümleri** — sıcaklık, nem, basınç ve diğer sensör okumaları
   - **Hava kalitesi ölçümleri** — partikül ve CO₂ okumaları
   - **Güç ölçümleri** — kanal başına gerilim ve akım okumaları

   Ortamda, sensör okumalarını düğümün kendi ekranında göstermek için ek bir **Ekranda göster** anahtarı ve sıcaklıklarını orada Fahrenheit olarak göstermek için **Fahrenheit göster** anahtarı vardır. Güçte aynı amaç için **Güç ekranı** bulunur.

### Aralık seçimi

Bunlar nominal değerlerdir, sabit zamanlamalar değildir. Yoğun bir mesh'te yazılım, çevrimiçi düğüm sayısına göre aralıkları otomatik olarak daha uzun aralıklara geri çeker; bu nedenle mesh boyutuna göre elle ayar yapmanız gerekmez. Bu aralıkları yalnızca pil tasarrufu için bilinçli olarak uzatın.


## Hava kalitesi ölçümleri

Partikül madde ya da CO₂ sensörü olan düğümler hava kalitesi verisi bildirir:

| Ölçüm | Birim | Açıklama |
|--------|------|-------------|
| PM1.0 | µg/m³ | Ultra ince partikül madde |
| PM2.5 | µg/m³ | İnce partikül madde |
| PM10 | µg/m³ | Kaba partikül madde |
| VOC İndeksi | 1–500 | Uçucu organik bileşikler; bir Sensirion SGP40, SGP41 ya da SEN5x'ten |
| NOx İndeksi | 1–500 | Azot oksitleri; bir Sensirion SGP41 ya da SEN5x'ten |
| CO₂ | ppm | Karbondioksit konsantrasyonu |

SCD4x gibi CO₂ sensörleri kendi sıcaklık ve nem değerlerini de bildirir; bunlar yukarıdaki okumaların yanında görünür. PM2.5 geçmişinden uygulama ek olarak bir **EPA NowCast AQI** değeri de türetir.

CO₂ okuması önem derecesine göre renklendirilir (İyi → Havasız → Kötü → Güvensiz → Tahliye). Tam ppm aralıkları, renkler ve AQI ayrıntıları için [Düğüm ölçümleri — Hava kalitesi](node-metrics#hava-kalitesi-ölçümleri) sayfasına bakın.

Hava kalitesi verisi düğüm ayrıntı ekranında bilgi kartları olarak görüntülenebilir, zaman içinde grafiğe dökülebilir ve CSV olarak dışa aktarılabilir.

## Telemetriyi görüntüleme

1. **Düğümler** bölümüne gidin ve bir düğüm seçin.
2. **Telemetri** bölümü her ölçüm türü için bir satır listeler — Cihaz, Ortam, Hava kalitesi, Güç, Ana bilgisayar, PAX ve diğerleri — bu düğüm bunu bildirmiş olsun ya da olmasın. Satır okumalarla dolar ve bu düğüm o türden telemetri gönderdikten sonra bir grafik düğmesi kazanır. Boş bir satır, hiçbir şeyin ulaşmadığı anlamına gelir; sensörün eksik olduğu anlamına gelmez. **Toprak ve su** istisnadır: satırı yalnızca düğüm toprak ya da su okumaları bildirdikten sonra görünür.
3. Bir satırdaki grafik düğmesini kullanarak o ölçümün geçmişini açın ve bir zaman aralığı seçin. Cihaz, Ortam, Hava kalitesi, Güç, Sinyal kalitesi ve Konum ekranları okumalarını CSV olarak da dışa aktarır.

![Grafik eylem menüsü açık düğüm ayrıntı ekranı](../../assets/screenshots/node-metrics_telemetric_actions.png)

## Sorun giderme

- **Ortam verisi görünmüyor mu?** Uzak düğüme fiziksel bir sensör bağlı olmalı (örneğin I2C üzerinde bir BME280). Cihaz telemetrisi (pil, çalışma süresi) her zaman kullanılabilirdir, ama ortam ölçümleri donanım gerektirir.
- **Okumalar eski mi?** Bildirim aralığını kontrol edin — çok uzun aralıklar (7200 sn ve üzeri) verinin seyrek güncellendiği anlamına gelir. Ayrıca uzak düğümün hâlâ çevrimiçi olduğunu doğrulayın.
- **I2C veriyolunda sensör çakışması mı var?** Bazı sensörler aynı I2C adreslerini paylaşır. Aynı veriyolunda birden fazla sensörünüz varsa, düğümün seri hata ayıklama çıktısında adres çakışmalarını kontrol edin.

## İlgili konular

- [Düğüm ölçümleri](node-metrics) — düğüm ayrıntı ekranında telemetri verisini görüntüleyin
- [Ayarlar — Modüller ve Yönetim](settings-module-admin) — telemetri modülü yapılandırması
- [Birimler ve yerel ayar](units-and-locale) — sıcaklık ve basınç gösterim birimleri
