---
title: Birimler, ölçüler ve yerel ayar
parent: Kullanım Kılavuzu
nav_order: 16
last_updated: 2026-10-21
description: How the app formats temperature, distance, speed, and other measurements based on your device locale.
aliases:
  - measurement
  - units
  - locale
  - metric
  - imperial
---

# Birimler, ölçüler ve yerel ayar

MT_SW uygulaması sıcaklıkları, mesafeleri, hızları ve zamanları, cihazınızın kullanmak üzere ayarlandığı birimlerle otomatik olarak gösterir. Cihazınızın ayarları istediğiniz birimleri ifade edemiyorsa, uygulama içindeki **Birimler** ayarı bunların yerini alır.

## Nasıl çalışır

Mesh düğümleri verileri her zaman **metrik birimlerle** (metre, °C, m/s, hPa vb.) iletir. Uygulama bu verileri aldığında, değerleri cihazınızın yerel ayarının belirlediği birim sisteminde dönüştürüp gösterir.

Android'de ölçü tercihleriniz sistemin **Dil ve bölge** ayarlarına göre belirlenir. Masaüstünde (JVM) uygulama JVM'nin varsayılan `Locale` değerini kullanır.

Birimler uygulamanın görüntüleme dilini değil, cihazınızın **bölgesini** izler. Uygulamanın kendi Dil ayarındaki **İngilizce** ya da Android'in uygulama başına dil seçimi gibi düz diller, cihazınızda ayarlı olan bölgeyi korur. **İngilizce (Kanada)** gibi kendi bölgesini adlandıran bir seçim ise bunun yerine geçer ve o bölgenin birimlerini de beraberinde getirir. Android 16 ve üzerinde, sistem genelindeki **Ölçü sistemi** tercihi mesafe, hız ve diğer ölçümler için bölgenin yerine geçer — ama sıcaklık için geçmez; sıcaklık bölgeyi izlemeye devam eder.

> 💡 **İpucu:** Varsayılan olarak yapılandırılacak bir şey yoktur — sistem ölçü tercihlerinizi değiştirin, MT_SW'deki her ekran otomatik olarak güncellenir. Cihazınız çalışan bir bölge ya da ölçü ayarı sunmuyorsa (bazı üretici sürümlerinde böyledir), bunun yerine uygulamada **Ayarlar → Birimler** seçeneğini ayarlayın.

## Düğümün kendi ekranı ayrıdır

**Ayarlar → Cihaz yapılandırması → Ekran → Ekran birimleri**, uygulamayı değil düğümün ekranını yapılandırır. **12 saat saat** ayarı da aynısını yapar ve ikisi de yalnızca düğümün ekranına uygulanır. Bu ekrandaki sıcaklığın kendi ayarı vardır, **Fahrenheit göster**, düğümün Telemetri modülünde. Bkz. meshtastic.org üzerindeki [Telemetri modülü başvurusu](https://meshtastic.org/docs/configuration/module/telemetry#display-fahrenheit).

Düğüm listeniz mil gösterirken düğümün ekranı kilometre gösteriyorsa, nedeni budur: ikisi farklı yerlerde ayarlanır. Düğümün ayarını değiştirmek uygulamanın gösterdiklerini asla değiştirmez. Cihaz tarafındaki seçenekler için meshtastic.org üzerindeki [Ekran yapılandırması](https://meshtastic.org/docs/configuration/radio/display) rehberine bakın.

## Sıcaklık

Çevre sensörlerinden gelen sıcaklık değerleri **°C** olarak iletilir ve cihazınızın sıcaklık birimi tercihine göre gösterilir.

![Sıcaklık içeren çevre ölçümleri](../../assets/screenshots/nodes_environment_metrics.png)

| Ayarınız | Gördüğünüz |
|---|---|
| Santigrat | 22°C |
| Fahrenheit | 72°F |

Bu, uygulamanın her yerindeki tüm sıcaklık gösterimlerini etkiler: düğümün çevre telemetrisi, toprak sıcaklığı, çiğ noktası ve telemetri grafiklerinin eksenleri.

Sıcaklık, yerel ayarınızın **sıcaklık tercihini** izler; mesafe sisteminden bağımsızdır. Karışık sistemler kullanan yerel ayarlar doğru çalışır — bir İngiltere telefonu mesafe için mil, sıcaklık için **°C** gösterir. Android 14 ve üzerinde, **Sıcaklık** bölgesel tercihi (Ayarlar → Sistem → Diller → Bölgesel tercihler) yerel ayarın varsayılanının yerine geçer.

## Mesafe ve yükseklik

Düğümler arasındaki mesafeler ve GPS yükseklikleri **metre** olarak iletilir ve otomatik olarak ölçeklenir ve dönüştürülür.

![Mesafe bilgisi gösterimi](../../assets/screenshots/nodes_distance_info.png)

| Ayarınız | Kısa mesafe | Uzun mesafe | Yükseklik |
|---|---|---|---|
| Metrik | 350 m | 2,5 km | 1.200 m |
| Emperyal (ABD) | 1.148 ft | 1,6 mi | 3.937 ft |

Uygulama doğal ölçeklendirme kullanır — kısa mesafeler metre ya da feet olarak kalır, uzun mesafeler otomatik olarak kilometreye ya da mile geçer.

### Bunların göründüğü yerler

- **Düğüm listesi** — her düğüme olan mesafe ve yön
- **Düğüm ayrıntısı** — yükseklik, konumunuza olan mesafe
- **Harita** — nokta mesafeleri, rota izleme atlama mesafeleri
- **Pusula** — seçili düğüme olan mesafe

## Hız

GPS yer hızı, yerel ayarınızın tercih ettiği hız biriminde gösterilir.

| Ayarınız | Gördüğünüz |
|---|---|
| Metrik | 12 km/s |
| Emperyal (ABD) | 7 mph |

## Rüzgâr

Rüzgâr hızı, savrulma ve durulma sensör tarafından **m/s** olarak iletilir ve gösterim için dönüştürülür — uygulama, hava tahminlerinin bölgenizde kullandığı birimi gösterir, sensörün ham birimini değil.

| Ayarınız | Gördüğünüz |
|---|---|
| Metrik | 18,0 km/s |
| Emperyal (ABD) | 11,2 mph |

Üçü de göründükleri her yerde aynı birimle okunur: Düğüm ayrıntısındaki çevre bölümü, Çevre telemetri günlüğü ve grafikler.

## Ağırlık

Bağlı bir tartıdan gelen okumalar **kg** olarak iletilir ve gösterim için dönüştürülür.

| Ayarınız | Gördüğünüz |
|---|---|
| Metrik | 1,50 kg |
| Emperyal (ABD) | 3,31 lb |

## Yağış

Yağış ölçümleri (1 saatlik ve 24 saatlik toplamlar) **mm** olarak iletilir ve gösterim için dönüştürülür.

| Ayarınız | Gördüğünüz |
|---|---|
| Metrik | 12,0 mm |
| Emperyal (ABD) | 0,47 in |

## Asla değişmeyen birimler

Bazı birimler uluslararası standartlardır ve yerel ayarınızdan bağımsız olarak aynı şekilde gösterilir:

| Ölçüm | Birim | Neden |
|---|---|---|
| Barometrik basınç | hPa | Uluslararası meteorolojik standart |
| Yön / azimut | ° (derece) | Evrensel navigasyon kuralı |
| Radyasyon | µR/s | Standart dozimetri birimi |
| GPS koordinatları | ondalık derece | Evrensel coğrafi standart |
| Nem, pil, toprak nemi | % | Evrensel |
| Veri boyutları ve aktarım hızları | B, kB, MB, GB (ondalık: 1 MB, 1.000.000 bayttır) | Android'in gösterdiği depolama değerleriyle eşleşir; sayının kendisi yerel ayarınızın biçimlendirmesini izler |

## Tarih ve saat

Uygulamadaki tüm zaman damgaları — son duyulma, mesaj zamanları, telemetri günlükleri, grafik eksenleri — cihazınızın tarih ve saat tercihlerini izler.

| Ayar | Ne kontrol eder | Örnek |
|---|---|---|
| **24 saatlik saat** | Saat biçimi | 14:30 ya da 2:30 PM |
| **Tarih biçimi** | Tarih sıralaması | 09/05/2026 ya da 05/09/2026 |

Uygulama, mantıklı olduğu yerlerde **göreli zaman** da kullanır — örneğin düğüm listesinde "5 dk önce" ya da "2 saat önce" — ve bu, cihaz dilinize otomatik olarak çevrilir.

## Ölçü sisteminizi değiştirme

Varsayılan olarak uygulama cihazınızı izler ve ölçü sisteminiz (metrik ya da emperyal) bölge ayarınıza bağlıdır:

1. **Android Ayarları → Sistem → Dil ve bölge** yolunu açın
2. **Bölge** ayarını değiştirin
3. MT_SW'ye dönün — değerler hemen güncellenir

Android 16 ve üzerinde, sistem genelindeki **Ölçü sistemi** tercihi mesafe, hız ve diğer ölçümler için bölgenin yerine geçer — ama sıcaklık için geçmez. Sıcaklık ayrıca çözülür; Android 14 ve üzerinde onu **Bölgesel tercihler → Sıcaklık** altında tek başına değiştirirsiniz.

Her İngilizce bölge tamamen metrik değildir. **İngilizce (Birleşik Krallık)** mesafe için mil ve feet kullanır, bu yüzden düğüm listesi mil ve yüksekliği feet olarak gösterir. Metrik mesafeler için uygulamanın **Birimler** ayarını Metrik olarak yapın (bkz. [Uygulamada birimleri geçersiz kılma](#uygulamada-birimleri-geçersiz-kılma)) ya da İngilizce (Kanada), İngilizce (İrlanda) ya da İngilizce (Yeni Zelanda) gibi tamamen metrik bir bölge seçin.

Bazı telefonlarda **Bölgesel tercihler** menüsü hiç yoktur ve yalnızca İngilizce (Amerika Birleşik Devletleri) listelenir. Bu cihazlarda uygulamanın **Birimler** ayarını kullanın (bkz. [Uygulamada birimleri geçersiz kılma](#uygulamada-birimleri-geçersiz-kılma)).

### Uygulamada birimleri geçersiz kılma

Her cihaz her tercihi ifade edemez — bazı üretici sürümleri hiç bölgesel tercih sunmaz, bazıları yalnızca
tek bir İngilizce varyantı sunar ve İngiliz bölgeleri mesafe için emperyaldir, siz yükseklikleri
metre olarak okumayı tercih etseniz bile. Bu durumlar için uygulamanın kendi anahtarı vardır:

1. MT_SW içinde **Ayarlar → Birimler** yolunu açın
2. **Sistem varsayılanı**, **Metrik** ya da **Emperyal** seçin
3. Her ekran hemen güncellenir — yeniden başlatma gerekmez

**Sistem varsayılanı**, telefonunuzun ya da bilgisayarınızın bölge ve ölçü ayarlarını izler. **Metrik**
ya da **Emperyal**'i zorlamak her şeye uygulanır, sıcaklık dahil (metrik → °C, emperyal → °F); sistemin
kendi bölgesel tercihleri başka bir şey söylese bile. Bu ayar hem Android'de hem masaüstünde mevcuttur.

## İlgili konular

- [Düğüm ölçümleri](node-metrics) — sıcaklığın, mesafenin ve sensör değerlerinin nerede gösterildiği
- [Telemetri ve sensörler](telemetry-and-sensors) — bu ölçümleri üreten sensörler
- [Ölçü ve biçimlendirme](../developer/measurement) — biçimlendirme yardımcıları için geliştirici başvurusu
- [Ayarlar — Cihaz ve Kullanıcı](settings-radio-user) — düğümün kendi ekranında birimleri ayarlayan Ekran yapılandırması
- [Ekran yapılandırması](https://meshtastic.org/docs/configuration/radio/display) — düğümün kendi ekranı için birimler, saat ve pusula ayarları, meshtastic.org üzerinde