---
title: Yerel Mesh Keşfi
parent: Kullanım Kılavuzu
nav_order: 12
last_updated: 2026-11-20
description: Explore your mesh network — the Local Mesh Discovery scanner, traceroute paths, neighbor maps, and node discovery tools.
aliases:
  - discovery
  - local-mesh-discovery
  - mesh-discovery
  - local-discovery
  - network-scan
  - traceroute
  - neighbor-info
---

# Yerel Mesh Keşfi

Keşif araçları, mesh ağınızın **nasıl** bağlı olduğunu anlamanıza yardımcı olur — hangi düğümlerin birbirini duyabildiğini, mesajların hangi yollardan geçtiğini ve nerede darboğazlar ya da zayıf bağlantılar olduğunu.

Uygulama iki birbirini tamamlayan yaklaşım sunar:

- **Yerel Mesh Keşfi (Tarayıcı)** — bağlı düğümünüzü seçtiğiniz LoRa ön ayarları arasında döndüren, her birinde dinleyen ve konumunuzda hangi ön ayarın en iyi performansı verdiğini sıralayan otomatik bir mod.
- **Elle keşif** — izleme yolu (traceroute), Komşu bilgisi ve düğüm listesi; belirli yolları ve topolojiyi incelemek için istediğiniz zaman kullanabilirsiniz.

## Yerel Mesh Keşfi (Tarayıcı)

Yerel Mesh Keşfi, konumunuz için en iyi LoRa modem ön ayarını bulmanıza ve her ön ayarda hangi düğümlerin etkin olduğunu görmenize yardımcı olan özel bir tarama modudur. Bağlı düğümünüzü seçtiğiniz bir ya da daha fazla ön ayar arasında döndürür, her birinde belirli bir süre dinler — paket toplamak için dinleme yapar — ve sonuçları çözümleyip sıralar.

Düğümünüzü bağlayın, ardından **Ayarlar → Gelişmiş → Yerel Mesh Keşfi** bölümünü açın. Android'de **Gelişmiş** bölümü yalnızca yerel olarak bağlı bir düğüm için görünür, uzaktan yönetimde hiçbir zaman görünmez ve uygulama düğümün yapılandırmasını okumayı bitirene kadar soluk kalır. Yönetilen bir cihazda, **Hata ayıklama paneli** hariç girişleri devre dışıdır; hata ayıklama paneli yalnızca uygulamanın yerel günlüklerini okuduğu için açık kalır. Masaüstünde Yerel Mesh Keşfi'nin Ayarlar ekranında kendi girişi vardır ve bu tür bir kısıtlama yoktur.

Keşif, tarama sırasında düğümünüzün LoRa ayarlarını değiştirir, tarama bittiğinde de özgün yapılandırmanızı geri yükler.

Her ön ayar, genel mesh üzerinde taranır: o ön ayarın varsayılan frekans yuvası, varsayılan genel kanal ile çözülür. Düğümünüz özel bir frekans yuvası kullanıyorsa tarama varsayılan yuvayı kullanır ve tarama bittiğinde sizin yuvanızı geri koyar. Birincil kanalınızın özel bir adı ya da anahtarı varsa tarama, ilk ön ayar değişikliğinden önce onu varsayılan genel kanala geçirir ve tarama bittiğinde — tamamlansın, siz durdurun ya da hata versin — kanalınızı geri yükler. Kanal değişiklikleri düğümü yeniden başlatmaz; bu nedenle bu işlem taramanın başında ve sonunda hemen gerçekleşir.

### Taramayı kurma

Başlamadan önce bu denetimleri ayarlayın:

| Denetim | Açıklama |
|---------|----------|
| **LoRa ön ayarları** | Taranacak bir ya da daha fazla ön ayarı seçin. Keşif, seçili her ön ayarda sırayla bekler. |
| **Bekleme süresi** | Her ön ayarda dinleme süresi. 1, 5, 15, 30, 45, 60, 90, 120 ya da 180 dakika arasından seçin. Daha uzun bekleme süreleri daha fazla paket toplar ve daha net bir tablo verir, ama daha uzun sürer. |
| **Ekranı açık tut** | Tarama süresince ekranı açık tutar. Tarama, tüm çalışması boyunca bir CPU uyanık kilidi tutar ve **LoRa ön ayarları taranıyor…** bildirimi gönderir; böylece ekran kapalıyken ya da uygulama arka plandayken de paket toplamaya devam eder. |

**Taramayı başlat** düğmesi, tarama çalışabilene kadar devre dışı kalır. Yaygın nedenler:

- Düğüm **bağlı değil**.
- Taranacak **ön ayar seçilmedi**.
- Seçili ön ayar **2,4 GHz** kullanıyor ve donanımınız bunu desteklemiyor.

### Canlı ilerleme

Bir tarama çalışırken Keşif geçerli aşamasını gösterir:

| Aşama | Ne oluyor |
|-------|-----------|
| **Tarama hazırlanıyor** | Mevcut LoRa yapılandırmanızı ve birincil kanalınızı kaydediyor ve taramaya hazırlanıyor. |
| **\<ön ayar\> ön ayarına geçiliyor** | Düğümü test edilecek bir sonraki ön ayara geçiriyor. |
| **\<ön ayar\> üzerinde yeniden bağlanılıyor** | Ön ayar değişikliğinden sonra bağlantıyı yeniden kuruyor. |
| **\<ön ayar\> üzerinde bekleniyor** | Paket toplamak için geçerli ön ayarda dinliyor; bir sonraki adıma kadar geri sayım gösterir. |
| **Sonuçlar çözümleniyor** | Toplanan paketleri işleyip ön ayarları sıralıyor. |
| **Ana ön ayar geri yükleniyor** | Özgün LoRa yapılandırmanızı geri koyuyor. |
| **Tarama iptal ediliyor** | **Taramayı durdur** düğmesine dokundunuz; özgün ön ayar geri yüklenmeden önce kısmi sonuçlar kaydedilir. |
| **Tarama başarısız: \<neden\>** | Tarama devam edemedi — en sık neden, düğümün bir ön ayar değişikliğinden sonra bir dakika içinde geri dönmemesidir. Şimdiye kadar toplanan sonuçlar kaydedilir ve özgün ön ayar otomatik olarak geri yüklenir. |

![Geçerli ön ayarda kalan süreyi gösteren bekleme geri sayımı](../../assets/screenshots/discovery_dwell_progress.png)

Bir tarama kesintiye uğrarsa — uygulama kapanırsa ya da düğüm giderse — uygulama, o düğüme tekrar bağlandığınızda özgün ön ayarınızı ve birincil kanalınızı geri yükler ve bunu yaptığını size bildirir. Bunun olması için aynı düğüme yeniden bağlanın; bunu yapana kadar düğüm, taramanın bıraktığı ön ayar ve kanalda kalır.

### Sonuçları okumak

Tarama tamamlandığında Keşif, test edilen her ön ayar için bir ön ayar sonuç kartı ve genel bir özet sunar.

![Sıralama ve toplanan ölçümlerle ön ayar sonuç kartı](../../assets/screenshots/discovery_preset_result.png)

Ölçümler şunları içerir:

| Ölçüm | Size ne söyler |
|--------|-------------------|
| RF sağlığı | O ön ayardaki radyo ortamının genel kalitesi. |
| Kanal kullanımı | Bekleme süresi boyunca havanın ne kadar yoğun olduğu. |
| Hava süresi | Gözlemlenen iletim süresi. |
| Doğrudan ve aktarılan düğümler | Kaç mesh düğümünün doğrudan, kaçının bir aktarıcı üzerinden duyulduğu. |
| Bozuk / yinelenen paketler | Bozuk ve tekrarlanan paketlerin sayısı; tıkanıklığı ya da girişimi gösterir. |

Sonuçlardan ulaşılabilen ek özellikler:

- **Tarama geçmişi** — yeniden bakabileceğiniz kayıtlı oturumlar; geçmiş taramaları görüntüleyebilir ya da silebilirsiniz.
- **Keşif haritası** — tarama sırasında bulunan düğümlerin haritası.
- **Rapor dışa aktarma** — Android'de raporu PDF olarak, diğer platformlarda metin olarak dışa aktarın.

**Google Play** sürümlerinde Keşif, sonuçlarınızın cihaz üzerinde bir yapay zekâ özetini (Gemini Nano) üretebilir. FOSS sürümleri her zaman algoritmik özeti kullanır, çünkü bu sürüm tescilli ML Kit bağımlılığını içermez; böylece her sürüm taramanın okunabilir bir yorumunu verir.

## Mesh İşareti

Mesh İşareti, düğümlerin başkalarını mesh'lerine katılmaya davet etmesini sağlar. İşaret veren bir düğüm, isteğe bağlı olarak bir kanal, bölge ve modem ön ayarı da duyurarak periyodik olarak bir davet yayımlar; yakındaki düğümler yapılandırmayı paylaşmadan önce bile bunu duyabilir.

**Ayarlar → Modül yapılandırması → Mesh İşareti** altında yapılandırın. Giriş yalnızca yazılımı 2.8.0 ya da daha yeni olan düğümlerde görünür. Ekranın üstündeki salt okunur **Bölge** satırı, işaretin duyurduğu bölgeyi gösterir: bu bölge ve ön ayar her zaman düğümün kendi kullandığı olanlardır; böylece işaret, düğümünüzün çalıştırmadığı ayarlara kimseyi davet edemez.

- **İşaretleri dinle** — diğer düğümlerin yayımladığı davetleri alır.
- **İşaret yayınla** — bu mesh'i yakındaki düğümlere periyodik olarak duyurur; isteğe bağlı en fazla 60 bayt **Mesaj**, 1 saat ile 72 saat arasında sabit aralıklardan seçilen bir **Yayın aralığı** ve düğümünüzün kendi kanallarından seçilen bir **Sunulan kanal** ile. Sunulan kanal zorunludur ve varsayılan olarak birincil kanalınızdır. Uzaktan yönetim üzerinden seçici yalnızca birincil kanalı sunar.
- **Yayın hedefleri** — işaretin gerçekte nerede iletildiği. Liste her zaman en az bir satır içerir: ilk satır işaretin kendi iletimidir, fazladan bir satır değildir. Her satır bir **Kanal** ve bir **İletim ön ayarı** seçer. **Hedef ekle** bir satır ekler, **Hedefi kaldır** bir satır siler — son satırı kaldırmak, listeyi boşaltmak yerine onu yeni bir varsayılanla değiştirir.

Mesh İşareti kurulumunu engelleyen iki koşul vardır:

- **Düğümün bir bölgesi ayarlı değil.** Ekranda yalnızca *İşaret kurmadan önce radyonuzun bölgesini ayarlayın.* yazısı görünür. Önce **Ayarlar → LoRa** ekranında bölgeyi ayarlayın.
- **Düğüm özel LoRa ayarları kullanıyor.** Bir işaret, başkalarının katılması için bir modem ön ayarı duyurur; bu nedenle **Ön ayar kullan** kapalı olan bir düğümde standart bir ön ayar yoktur. Bu durumda **İşaret yayınla** kapatılabilir ama açılamaz ve yayın ayarları salt okunurdur. Dinleme etkilenmez.

Alınan davetler, Keşif ekranında **Mesh davetleri** kartları olarak görünür. Her kart, gönderenin mesajını ve sunulan kanalı, bölgeyi, ön ayarı ve sinyal kalitesini gösterir. Kartlarda şu eylemler bulunur:

- **Katıl** — sunulan kanala ve ön ayara geçer (düğümün frekansını değiştirir ve yeniden başlatır). Sunulan frekans, mevcut frekans yuvanızla eşleşiyorsa, **Kanal ekle** eylemi yeniden başlatma olmadan onu ekler.
- **Keşfet** — katılmadan önce o mesh'i inceleyebilmeniz için bir Keşif taramasını sunulan ön ayarla başlatır (yalnızca işaret bir ön ayar sunuyorsa gösterilir).
- **Yoksay** — daveti görmezden gelir.

İşaretlerin duyurduğu kanallar, tarama kurulumunda **İşaret kanalları** olarak da görünür — bunlardan birini seçerek tarama hedefi olarak ekleyebilirsiniz.

Düğümünüzün zaten üyesi olduğu bir mesh'e gelen davet bastırılır: kart yok, bildirim yok ve **İşaret kanalları** girişi yok. Bir kanal, yalnızca hem adı hem anahtarı düğümünüzdeki bir kanalla eşleşiyorsa zaten sahip olduğunuz kanal sayılır — aynı ad ama farklı anahtar, farklı bir mesh demektir; bu nedenle o davet size ulaşmaya devam eder.

## Elle keşif

Aşağıdaki araçlar düğüm listesinden ve düğüm ayrıntı ekranlarından istediğiniz zaman kullanılabilir. Belirli yolları incelemek ve topoloji resmini oluşturmak için, tam bir taramayla birlikte ya da onun yerine kullanın.

### Traceroute

Traceroute, mesajın düğümünüzden mesh üzerindeki herhangi bir düğüme giderken izlediği tam yolu ortaya çıkarır; bu da bağlantı sorunlarını ayıklarken ilk başvuracağınız araçtır.

#### Traceroute çalıştırma

1. **Düğümler** bölümüne gidin ve izlemek istediğiniz düğüme dokunun.
2. Düğüm ayrıntı ekranında **Telemetri** bölümündeki **Traceroute** satırını bulun ve istek düğmesine dokunun. Bir sonuç geldiğinde aynı satırdaki ikinci düğme, her atlamanın sinyal kalitesiyle listelendiği traceroute günlüğünü açar.

#### Sonuçları okumak

Bir traceroute sonucu şöyle görünür:

```text
Route traced toward destination:

■ Your Node (YOUR)
⇊ 8.5 dB
■ Relay Node (RLAY)
⇊ -8.75 dB
■ Target Node (TGT1)
```

İki düğüm arasındaki her `⇊` satırı bir aktarıcı atlamasıdır ve o satırdaki SNR yalnızca o bölümün kalitesidir. Uygulama bunu sabit bir sayıya değil, kullanılan ön ayarın demodülasyon tabanına göre renklendirir: taban üzerinde yeşil, tabanın 5,5 dB altına kadar sarı, 7,5 dB'ye kadar turuncu ve bunun ötesinde kırmızı. Taban, Short Fast'te −7,5 dB'dir ve yayılma faktörü her adımda 2,5 dB iyileşir; bu nedenle Long Fast'te −17,5 dB'dir — aynı SNR farklı ön ayarlarda farklı okunur. Bkz. [Sinyal ölçer](signal-meter). İsteğe bir yanıt da gelirse **Yol hedefe doğru izlendi:** başlığının altına ikinci bir blok ekler.

| Neye bakmalı | Ne anlama gelir |
|------------------|---------------|
| Tüm atlamalar iyi SNR gösteriyor (yeşil) | Sağlıklı yol — mesajlar güvenilir şekilde akıyor |
| Bir atlama zayıf SNR gösteriyor (turuncu ya da kırmızı) | Zayıf bağlantı — bu aktarıcı bölümü kırılgan |
| Çok sayıda atlama (4+) | Uzun yol — yolu kısaltmak için bir düğümü yeniden konumlandırmayı düşünün |
| Yeniden denemede farklı yol | Mesh uyum sağlıyor — birden fazla rota var, bu da yedeklilik işareti |

Birkaç dakika boyunca traceroute'u birkaç kez çalıştırın ve istekler arasındaki 10 saniyelik bekleme süresini bekleyin. Yol değişirse mesh'inizde yedek rotalar var demektir; bu iyi bağlı bir ağın işaretidir. Rotaya kendini kaydetmemiş bir aktarıcı **Bilinmeyen atlama** olarak görünür.

#### Traceroute ile sorun giderme

- **Yanıt yok** — Traceroute hiçbir yanıt alamadı. Hedef düğüm çevrimdışı, menzil dışında ya da farklı bir kanalda olabilir. İki düğümün de aynı şifreleme anahtarına sahip en az bir ortak kanalı paylaştığını kontrol edin.
- **Hız sınırlı** — Düğümünüz isteği reddetti, çünkü her 10 saniyede yalnızca bir traceroute gönderir. Traceroute düğmesindeki halka bir sonrakine izin verilene kadar geri sayar.
- **Traceroute zaman aşımına uğradı** — Yol çok uzun olabilir (atlama sınırını aşar) ya da bir aktarıcı düğüm tıkanmış olabilir. **Ayarlar → LoRa** altında atlama sınırını artırmayı deneyin.
- **Traceroute haritası gösterilemiyor, çünkü başlangıç ya da hedef düğümün konum bilgisi yok** — Yol izlendi, ancak uçlardan biri hiç konum paylaşmadı.
- **Asimetrik yollar** — A→B yönündeki bir traceroute, B→A yönünden farklı bir yol izleyebilir. Bu normaldir — radyo yayılımı her zaman simetrik değildir.

### Komşu bilgisi

Komşu bilgisi modülü, her düğümün doğrudan **duyabildiği** (tek atlamalı) düğümlerin listesini yayımlamasını sağlar. Birden fazla düğüm komşu listelerini paylaştığında, tüm mesh'in bir topoloji haritasını bir araya getirebilirsiniz.

#### Komşu bilgisini etkinleştirme

1. **Ayarlar → Modül yapılandırması → Komşu bilgisi** bölümüne gidin.
2. Modülü etkinleştirin.
3. **Güncelleme aralığı** değerini ayarlayın. Uygulama yazdığınız her değeri kabul eder; yazılım kendi en düşük değerini uygular ve bunun altındaki bir değeri sıfırlar.
4. **LoRa üzerinden gönder** seçeneğini açın. Bu olmadan komşu listeniz yalnızca MQTT'ye ve bu uygulamaya gider, asla havadan iletilmez.

Etkinleştirildikten ve LoRa üzerinden gönderilmeye başlandıktan sonra düğümünüz komşu listesini periyodik olarak yayımlar. Komşu bilgisi etkin olan diğer düğümler de aynısını yapar.

#### Komşu verisini görüntüleme

- Bir düğümün ayrıntı ekranını açın ve **Telemetri** bölümünde **Komşu bilgisi** satırını bulun. Bu satır, uygulama o düğümün komşu listesini aldığında ya da bağlı düğümünüzde modül açıkken görünür. İstek düğmesi, düğümden taze bir liste ister ve yalnızca bağlı düğümünüzde modül açıkken görünür; çünkü yazılım, kapalı olan bir düğümdeki komşu bilgisini düşürür. Günlük düğmesi, düğümün [Komşu bilgisi günlüğünü](node-metrics#neighbor-info) açar.
- Her komşu girişi, doğrudan duyulan düğümü ve sinyal kalitesini gösterir.
- Tüm mesh topolojisini anlamak için birden fazla düğümden gelen komşu verisini birleştirin.

> ℹ️ **Not:** Komşu bilgisi, etkin her düğümün komşu listesini periyodik olarak yayımlaması nedeniyle hava süresi kullanımını artırır. Yazılım bu nedenle bu değer için 14400 saniyeden (4 saat) kısa bir aralık kabul etmez; yoğun mesh'lerde 21600 saniyelik varsayılanı bırakın ya da daha da artırın.

### Keşif aracı olarak düğüm listesi

Düğüm listesinin filtreleme ve sıralama özellikleri, onu kendi başına bir keşif aracına dönüştürür.

#### Yeni düğümleri bulma

- En son görülen düğümleri en üstte görmek için **Son görülme** ile sıralayın.
- Mesh'te belirmiş ama henüz kullanıcı bilgisi göndermemiş düğümleri görmek için **Bilinmeyenleri dahil et** seçeneğini açın — bunlar çoğu zaman yeni açılmış düğümlerdir.

#### Bağlantıyı değerlendirme

- Hangi düğümlere doğrudan ulaşılabildiğini (0 atlama) ve hangilerinin aktarıldığını görmek için **Uzaklık (atlama)** ile sıralayın.
- Yakındaki düğümleri bulmak ve erişilebilir olduklarını doğrulamak için **Uzaklık** ile sıralayın.
- LoRa üzerinden erişilen düğümlere odaklanmak (internet köprüsü üzerinden değil) için **MQTT'yi hariç tut** seçeneğini kullanın.

#### Altyapı denetimi

- Router, Router Late ve Client Base düğümlerini görmek için **Altyapıyı hariç tut** seçeneğini kapatın.
- Altyapı düğümlerinizin sağlıklı olduğunu doğrulamak için sinyal kalitelerini ve son görülme zamanlarını kontrol edin.

Filtreleme ve sıralama seçenekleri hakkında tüm ayrıntılar için [Düğümler](nodes) sayfasına bakın.

## Mesh keşfi için ipuçları

- **Traceroute ile başlayın** — belirli bir yol hakkında hemen uygulanabilir bilgi verir.
- **Önemli düğümlerde Komşu bilgisini açın** — özellikle yönlendiricilerde, omurgayı görmek için.
- **Haritayı kontrol edin** — [Harita](map-and-waypoints) üzerindeki düğüm konumları, sinyal verisiyle birlikte bazı bağlantıların neden güçlü, bazılarının neden zayıf olduğunu anlamanıza yardımcı olur.
- **Sinyali zaman içinde karşılaştırın** — SNR ve RSSI değerlerini doğru yorumlamak için [Sinyal ölçer](signal-meter) kılavuzunu kullanın.

## İlgili konular

- [Düğümler](nodes) — bu taramaların doldurduğu düğüm listesi
- [Harita ve yer işaretleri](map-and-waypoints) — keşfedilen düğümleri coğrafi olarak görün
- [Sinyal ölçer](signal-meter) — bir taramanın bildirdiği SNR ve RSSI değerlerini yorumlayın
- [Ayarlar — Modüller ve Yönetim](settings-module-admin) — Mesh İşareti ve Komşu bilgisi modüllerini yapılandırın
- [Mesajlar ve kanallar](messages-and-channels) — bulduğunuz bir mesh'e katılın ve konuşmaya başlayın
