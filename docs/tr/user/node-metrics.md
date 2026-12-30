---
title: Düğüm ölçümleri
parent: Kullanım Kılavuzu
nav_order: 5
last_updated: 2026-12-26
description: Telemetry dashboards for each mesh node — device health, environment sensors, air quality, signal quality, power, traceroute, and position history.
aliases:
  - metrics
  - telemetry
  - device-metrics
  - signal
---

# Düğüm ölçümleri

Düğüm ayrıntı ekranı, mesh'inizdeki her düğüm için kapsamlı telemetri ve ölçümler sunar.

## Ölçümleri görüntüleme

1. **Düğümler** bölümüne gidin.
2. İncelemek istediğiniz düğüme dokunun.
3. **Telemetri** bölümüne kaydırın ve istediğiniz kategoriyi bulun — **Sinyal kalitesi**, **Cihaz ölçümleri**, **Çevre ölçümleri**, **Hava kalitesi ölçümleri**, **Güç ölçümleri**, **Konum** ve diğerleri.
4. Bir satırdaki yenileme düğmesine dokunarak düğümden taze bir okuma isteyin. Yanındaki grafik düğmesi, o kategorinin geçmişini açar ve düğüm o tür telemetriyi bildirdikten sonra görünür.

![Düğüm ayrıntısı — yerel cihaz](../../assets/screenshots/nodes_detail_local.png)

**Konum** satırı, GPS paylaşan düğümler için konum verisini açar:

![Konum satır içi içerik](../../assets/screenshots/nodes_position.png)

> ℹ️ **Not:** Ölçümler yalnızca uzak düğüm tarafından bildirildiğinde kullanılabilir. Ölçümler, her düğümün telemetri ayarlarında yapılandırılmış aralıklarla güncellenir.

## Cihaz ölçümleri

Her düğümün bildirdiği temel çalışma bilgileri:

| Ölçüm | Açıklama |
|--------|-------------|
| Pil seviyesi | Geçerli pil yüzdesi |
| Gerilim | Pil gerilim okuması |
| ChUtil | Yerel hava süresinin kullanım yüzdesi |
| AirUtil | Bu düğümün son bir saatin ne kadarını iletimde geçirdiğinin yüzdesi |
| Çalışma süresi | Son yeniden başlatmadan bu yana geçen süre |

Cihaz ölçümlerinin düğüm ayrıntı ekranında kartı yoktur. Satırındaki grafik düğmesini kullanarak Cihaz ölçümleri ekranını açın; burada pil seviyesi, gerilim, ChUtil ve AirUtil zaman içinde çizilir ve her okuma — çalışma süresi dahil — altında zaman damgasıyla listelenir. Ekranın üstünden bir zaman aralığı seçin ve görünür geçmişi CSV olarak dışa aktarmak için uygulama çubuğundaki kaydet simgesini kullanın.

Telemetrinin grafikleri, listeleri ve dışa aktarımları, paket kaydının bir nod için tuttuğu en yeni 10.000 ölçümü kapsar. Bunun ötesinde **All** bu durumu zaman aralıklarının altında belirtir.

> 💡 **Tip:** Bir kategori kart gösterdiğinde — Environment, Air Quality ve Power — bir karta dokunup basılı tutarak değerini panoya kopyalayabilirsiniz. Bir grafik ekranında zaman eksenini yakınlaştırmak için iki parmakla çimdikleyin. Bir çizgideki kesinti, nodun olağandan uzun süre sustuğu anlamına gelir; nokta ise iki tarafında da kesinti olan bir ölçümdür.

## Ortam ölçümleri

Çevre sensörü verileri (uyumlu donanım gerektirir):

| Ölçüm | Örnek sensörler |
|--------|-----------------|
| Sıcaklık | BME280, BME680, SHT31 |
| Nem | BME280, BME680, SHT31 |
| Barometrik basınç | BME280, BMP280 |
| Gaz direnci | BME680 |
| IAQ (Hava kalitesi) | BME680 |

Ortam ölçümleri zamana göre grafiklenir; birim başına bir grafik, üst üste yerleşik olarak. Sıcaklık, nem, basınç ve nodun bildirdiği diğer her ölçüm kendi grafiğini alır; birim Y ekseninde gösterilir. Nem ve toprak nemi 0 ile %100 arasında değişir. Verisi olmayan bir birim grafik almaz. Gaz direnci kΩ cinsindendir; nod, ondan hesaplanan IAQ değerini bildirirken kapalı başlar. Göstermek için çipine dokunun.

BME680 **IAQ (İç Hava Kalitesi)** indeksi, gaz direncinden türetilen tek bir 0–500+ değeridir ve yedi bantlık bir ölçekte gösterilir. Her bandın bir rengi ve bir etiketi vardır:

| IAQ | Etiket |
|-----|-------|
| 0–50 | Mükemmel |
| 51–100 | İyi |
| 101–150 | Hafif kirli |
| 151–200 | Orta derecede kirli |
| 201–250 | Yoğun kirli |
| 251–350 | Ciddi derecede kirli |
| 351 ve üzeri | Aşırı derecede kirli |

IAQ grafiği, çizginin arkasında bu bantları gölgeler.

Düğümün ayrıntı ekranında **IAQ** kutucuğu, ortam okumalarının başında yer alır. Değeri bandının etiketiyle birlikte gösterir, örneğin **120 (Hafif kirli)**, bandın renginde; değerin ölçekte nerede durduğunu gösteren bir gradyan çubuğuyla birlikte. Açıklamayı görmek için dokunun.

![Yedi bandı renkleriyle listeleyen IAQ açıklaması](../../assets/screenshots/node-metrics_iaq_scale.png)

> 💡 **İpucu:** Ortam ölçümleri, uzak düğüme bağlı bir sensör gerektirir. Her düğüm çevre verisi bildirmez. Desteklenen sensörlerin tam listesi için [Telemetri ve sensörler](telemetry-and-sensors) sayfasına bakın.

## Hava kalitesi ölçümleri

Hava kalitesi, partikül maddesi, gaz indeksi ya da CO₂ sensörü takılı düğümler için ayrılmış bir ölçüm görünümüdür. Ortam ölçümleri altında listelenen BME680 IAQ okumasından **ayrıdır** — IAQ tek bir gaz direncinden türetilmiş indekstir, Hava kalitesi görünümü ise partikül, VOC, NOx ve CO₂ ölçümlerini çizer.

İndeksler önce gelir, sonra CO₂, ardından ham partikül okumaları: AQI, VOC İndeksi, NOx İndeksi, CO₂, PM2.5, PM1.0, PM10.

| Ölçüm | Birim | Açıklama |
|--------|------|-------------|
| AQI | EPA indeksi | Düğümün son PM2.5 geçmişinden hesaplanan EPA **NowCast** AQI; renk kodlu önem etiketi ve gradyan çubukla birlikte. Okumalar EPA'nın yaptığı gibi saat başına ortalanır ve AQI, son 3 saatin 2'sinde okuma olduğunda gösterilir. |
| VOC İndeksi | 1–500 | Sensirion VOC indeksi (SGP40, SGP41, SEN5x): 100'e kadar **Normal**, 250'ye kadar **Orta**, 400'e kadar **Yüksek**, bunun üzeri **Çok yüksek**, gradyan çubukla birlikte |
| NOx İndeksi | 1–500 | Sensirion NOx indeksi (SGP41, SEN5x): 20'ye kadar **Normal**, 150'ye kadar **Orta**, 300'e kadar **Yüksek**, bunun üzeri **Çok yüksek**, gradyan çubukla birlikte |
| CO₂ | ppm | Karbondioksit konsantrasyonu |
| PM2.5 | µg/m³ | 2,5 mikrona kadar partikül maddesi |
| PM1.0 | µg/m³ | 1,0 mikrona kadar partikül maddesi |
| PM10 | µg/m³ | 10 mikrona kadar partikül maddesi |
| CO₂ sıcaklığı | °C / °F | CO₂ sensörünün kendisinin bildirdiği sıcaklık (ör. SCD4x) |
| CO₂ nemi | % | CO₂ sensörünün bildirdiği bağıl nem |

CO₂ ölçümleri, havanın kalitesini bir bakışta okuyabilmeniz için önem derecesine göre renklendirilir. Koyu mod aynı renklerin daha açık tonlarını kullanır:

| Bant | CO₂ aralığı (ppm) | Renk |
|------|-----------------|-------|
| İyi | < 1000 | Yeşil |
| Havasız | < 2000 | Kehribar |
| Kötü | < 5000 | Turuncu |
| Güvensiz | < 30000 | Kırmızı |
| Tahliye | ≥ 30000 | Koyu kırmızı |

![CO₂ önem derecesi renk kodlu hava kalitesi okumaları](../../assets/screenshots/node-metrics_air_quality.png)

**Hava kalitesi ölçümleri** satırı, düğüm ayrıntı ekranında her zaman listelenir; grafik düğmesi, düğüm hava kalitesi telemetrisi bildirdikten sonra görünür. Hava kalitesi görünümünden şunları yapabilirsiniz:

- Grafikler için bir **zaman aralığı** seçin. Partikül okumaları, sıfır değerlerin görünür kalması için ölçeklenmiş tek bir eksen paylaşır; CO₂ ise onları düzleştirmemesi için sağdaki kendi ekseninde yer alır.
- **metric chips** ile filtreleyin — yalnızca verisi olan ölçümler gösterilir. Kayıtta bir AQI varsa grafik indekslerle ve CO₂ ile başlar; partikül ölçümleri grafiğin dışında ve AQI olan kayıt girdilerinin dışında kalır. Yalnızca AQI, VOC, NOx veya CO₂ grafiğe alındığında, önem bantları arka planı gölgeler. Açıp kapattığınız bir çip, görünümü bir sonraki açışınızda da aynı kalır; Environment grafiğinin açıklama çipleri de aynı şekilde çalışır.
- Düğüm ayrıntı ekranındaki **AQI**, **VOC İndeksi** ya da **NOx İndeksi** kutucuğuna dokunarak açıklamasını açın.
- En son hava kalitesi telemetrisini **yenileyin / isteyin**.
- Bir elektronik tabloda analiz için **CSV olarak dışa aktarın**.

Desteklenen hava kalitesi donanımı için [Telemetri ve sensörler](telemetry-and-sensors) sayfasına bakın.

## Sinyal kalitesi

Radyo sinyal kalitesi bilgisi:

| Ölçüm | Açıklama |
|--------|-------------|
| SNR | Sinyal-gürültü oranı (yüksek olması daha iyi) |
| RSSI | Alınan sinyal gücü göstergesi (0'a yakın olması daha iyi) |
| Gürültü tabanı | dBm cinsinden yerel arka plan RF gürültüsü (daha negatif olması daha sessiz) |

### Sinyal kalitesi referansı

Sinyal kalitesi, sabit eşiklere göre değil, **etkin LoRa modem ön ayarının demodülasyon tabanına göre SNR'den** derecelendirilir — aynı SNR, farklı ön ayarlarda farklı anlamlara gelir (örneğin −16 dB, Long Fast'te İyi, Short Fast'te ise Yok olarak derecelendirilir). RSSI ve bir gürültü tabanı okuması ikisi de mevcutsa, uygulama ayrıca bunların farkını ön ayar sınırına göre derecelendirir ve daha kötü derecelendirmeyi kullanır. Aksi hâlde RSSI yalnızca görüntüleme amaçlıdır. Tabloda *sınır*, ön ayarın SNR sınırıdır.

| Kalite | Ölçüt |
|---------|----------|
| İyi | SNR, ön ayarın sınırının üzerinde |
| Orta | Sınırın 5,5 dB altından az |
| Kötü | Sınırın 5,5 dB ile 7,5 dB altı arası |
| Yok | Sınırın 7,5 dB'den fazla altında |

Tüm açıklama için [Sinyal ölçerin anlaşılması](signal-meter) sayfasına bakın.

Bağlı nodunuzdan gelen yerel istatistikler, varsa Signal Quality içinde de gösterilir. Bu kayıtlarda gürültü tabanı, trafik sayaçları, röle sayaçları, çevrimiçi nod sayıları ve çalışma süresi bulunur. Gürültü tabanı grafiği, meşgul bir RF ortamını belirlemeye yardımcı olmak için −85 dBm'de kesikli bir referans çizgisi kullanır. SNR grafiklendiğinde, etiketli çizgiler LoRa ön ayarınız için Good, Fair ve Bad derecelendirmelerinin nerede başladığını gösterir.

- **İste** — bağlı düğümden taze bir Yerel İstatistikler telemetri raporu isteyin
- **Temizle** — o düğüm için Yerel İstatistikler günlüklerini kaldırın
- **Kaydet** — görünür Yerel İstatistikler geçmişini CSV olarak dışa aktarın

## Güç ölçümleri

Güç yönetimi telemetrisi (INA sensörü ya da uyumlu donanım gerektirir):

| Ölçüm | Açıklama |
|--------|-------------|
| Gerilim | Kanal başına gerilim okuması |
| Akım | Kanal başına çekilen akım, miliamper cinsinden |

Düğüm ayrıntı ekranı, veri bildiren her kanal için — en fazla sekiz — bir kart gösterir; kanala verdiğiniz adla ya da **Kanal** *N* olarak. Yalnızca gerilim ya da yalnızca akım bildiren bir kanal, yalnızca o okumayı gösterir. **Güç ölçümleri** satırındaki grafik düğmesi grafik ekranını açar. Bu ekran, veri bildiren her kanal için bir çip listeler — en fazla sekiz — ve seçtiğiniz kanalı çizer. Çiplerin altındaki etiket alanını kullanarak kanala Güneş ya da Pil gibi kendi adınızı verin. Uygulama gerilim ve akımdan bir watt değeri türetmez.

## Traceroute

Traceroute, bir mesajın mesh üzerinden izlediği yolu gösterir:

1. Düğüm ayrıntı ekranının **Telemetri** bölümünde, **Traceroute** satırındaki yenileme düğmesine dokunun. Kendi düğümünüzü izleyemezsiniz. Uygulama, herhangi bir düğüme en fazla 10 saniyede bir traceroute gönderir; düğüm listesinin basılı tutma menüsündeki **Trace Route** de aynı bekleme süresini paylaşır.
2. Uygulama, hedef düğüme bir traceroute isteği gönderir. İstek, sonuçlanana kadar geçmişte **Yanıt bekleniyor** olarak görünür.
3. Sonuçlar, her atlamayı SNR'siyle birlikte gösterir.

Traceroute düğmesindeki halka, bir sonraki isteğe izin verilene kadar kalan saniyeleri gösterir; düğüm listesindeki **Trace Route** aynı bekleme süresi boyunca **Trace Route, N sn içinde** olarak okunur.

### Traceroute sonuçlarını okuma

Traceroute gidiş-dönüş bir işlemdir; bu nedenle kaydedilen her sonuç, her yön için bir atlama sayısı — **İleri atlamalar** ve **Dönüş atlamaları** — ile saniye cinsinden **Gidiş-dönüş** süresini taşır. **Doğrudan** işaretli bir sonuç, hedefe arada hiçbir aktarıcı olmadan ulaşmıştır. Bir sonuca dokunarak hedefe doğru izlenen yolu ve size dönen yolu, her atlamanın SNR'siyle birlikte okuyabilirsiniz. Bu görünüm **Haritada göster** seçeneğini sunar; başlangıç ve hedef düğümler ikisi de bir konum paylaşmışsa, hedefe giden yolu düz, size dönen yolu kesikli çizgiyle gösterir.

Rotaya kendini kaydetmemiş bir aktarıcı **Bilinmeyen atlama** olarak görünür; bu uygulamanın hiç kaydını tutmadığı bir aktarıcı ise düğüm kimliği olarak görünür, örneğin `!a1b2c3d4`. Son görüldüğü MQTT üzerinden olan bir atlama `(MQTT)` ile işaretlenir.

Geçmiş, bu uygulamanın istemediği traceroute'ları da tutar:

- **Gözlemlendi** bu düğümden, başka bir yerde yapılan bir isteğe verilen yanıtı işaretler — örneğin düğümünüzün kendi ekranından başlatılan bir istek. Atlama sayıları vardır ama gidiş-dönüş süresi yoktur ve grafikteki noktaları içi boş halkalardır.
- **İzleyen: *düğüm*** o düğümün sizinkine yaptığı bir traceroute'u işaretler. Her atlamanın SNR'siyle birlikte gelen rotayı gösterir, ama dönüş rotası, gidiş-dönüş süresi ve harita yoktur ve grafikte yer almaz.

**Yanıt yok** işaretli bir sonuç, hedefin iki dakika içinde yanıt vermediğini ya da mesh'in isteğin iletilemediğini bildirdiği anlamına gelir. Hedef menzil dışında, uykuda ya da yanıt vermeyecek şekilde yapılandırılmış olabilir. 10 saniyelik bekleme süresinin geçmesini bekleyin ve yeniden deneyin; hâlâ başarısız oluyorsa, önce düğümün gerçekten ulaşılabilir olduğunu doğrulamak için doğrudan bir mesaj gönderin.

**Hız sınırlı** işaretli bir sonuç, düğümünüzün isteği reddettiği anlamına gelir, çünkü her 10 saniyede yalnızca bir traceroute gönderir. Bekleme süresinin geçmesini bekleyip yeniden deneyin.

## Konum günlüğü

**Konum** satırındaki grafik düğmesi, düğümün konum geçmişini açar: haritadaki izi ve her konum raporunun enlem, boylam, görünen uydu sayısı, yükseklik, hız, yön ve zaman damgasını içeren bir listesi. Uygulama çubuğundan şunları yapabilirsiniz:

- İzi GPX dosyası olarak kaydetmek için **GPX dışa aktar**. GPS sinyali olmayan raporlar dışarıda bırakılır.
- Listeyi CSV olarak kaydedin.
- Kaydedilen izi **Temizle** — onaydan sonra. Bu işlem geri alınamaz.
- Uzak bir düğümden taze bir konum isteyin.

## Komşu bilgisi

Belirli bir düğümün doğrudan neleri duyabildiğini gösterir; mesh topolojisini anlamak için faydalıdır. **Komşu bilgisi** satırı, o düğümün komşu listesi uygulamaya ulaştığında ya da modül bağlı düğümünüzde açık olduğunda görünür. Günlüğü, her raporun komşu sayısını ve ortalama SNR'sini grafiğe döker ve her raporu ile yanıt gelmeyen her isteği listeler. Modülü açmak için [Yerel Mesh Keşfi](discovery#komşu-bilgisi) sayfasına bakın.

## Ana bilgisayar ölçümleri

Raspberry Pi gibi bir Linux sunucusunda MT_SW çalıştıran nodlar, sunucunun kendi durumunu bildirir: boş bellek, boş disk alanı, bir, beş ve on beş dakikalık yük ortalamaları ve sunucunun ne kadar süredir açık olduğu. Yük çubuğu 1.00 yükte dolu olur. **Host Metrics** satırı her zaman listelenir; grafik düğmesi ise bir nod bunları bildirdiğinde görünür.

## PAX ölçümleri

PAX sayacı modülü çalıştıran bir düğüm, yakınında gördüğü Wi-Fi ve Bluetooth cihazlarının sayısını kalabalık büyüklüğü tahmini olarak bildirir ve iki sayıyı toplamlarıyla birlikte grafiğe döker. **PAX ölçümleri** satırı her zaman listelenir; grafik düğmesi, bir düğüm bunları bildirdikten sonra görünür. Sayılar cihazların sayısıdır, kişilerin değil.

## İlgili konular

- [Düğümler](nodes) — düğüm listesi, filtreleme ve sıralama
- [Telemetri ve sensörler](telemetry-and-sensors) — desteklenen sensörler ve yapılandırma
- [Sinyal ölçer](signal-meter) — sinyal kalitesinin SNR ve RSSI'dan nasıl hesaplandığı
- [Yerel Mesh Keşfi](discovery) — traceroute ayrıntıları ve komşu bilgisi
- [Birimler ve yerel ayar](units-and-locale) — sıcaklık, mesafe ve hız gösterim biçimleri
