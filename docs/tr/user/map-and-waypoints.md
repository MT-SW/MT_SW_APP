---
title: Harita ve İşaretçiler
parent: Kullanım Kılavuzu
nav_order: 6
last_updated: 2026-12-22
description: View node positions on the map, create and share waypoints, manage map layers, Site Planner and signal surveys, and control position sharing and privacy.
aliases:
  - map
  - waypoints
  - gps
  - location
  - site-planner
  - signal-survey
  - map-layers
  - geojson
  - kml
---

# Harita ve İşaretçiler

Harita ekranı, ağınızdaki düğümlerin coğrafi konumlarını ve paylaşılan işaretçileri gösterir.

Web uygulamasında harita, düğüm haritaları, izler, atlama haritası ve keşif haritası MapLibre üzerinde çalışır; [Saha Planlayıcı](#site-planner) ve [harita katmanları](#harita-katmanları) de orada çalışır. İçe aktarılan dosyalar ve kapsama tahminleri tarayıcı sekmesini yeniden yükleyene veya kapatana kadar kalır, `.kmz` dosyaları içe aktarılamaz. Çevrimdışı haritalar ve arazi indirmeleri yalnızca Android ve masaüstü uygulamalarında kullanılabilir.

## Harita görünümü

Harita şunları gösterir:
- **Düğüm konumları** — konumunu bildiren her düğüm için renkli işaretçiler
- **İşaretçiler** — paylaşılan ilgi noktaları
- **Sizin konumunuz** — şu anki GPS konumunuz

### Düğüm işaretçileri

Konumunu bildiren her düğüm, düğümün kısa adını gösteren bir **düğüm çipi** işaretçisi olarak görünür. Çip, düğümün kendi kimlik rengiyle boyanır (düğüm numarasından türetilen sabit bir renk). Bu, düğüm listesinde kullanılan çiptir; bu yüzden bir düğüm her yerde aynı görünür. İşaretçinin rengi çevrimiçi veya çevrimdışı durumunu **göstermez**. Bir düğümün konumu canlı güncellendiğinde işaretçisi kısa süre yanıp söner. Çipe dokunmak o düğümün ayrıntılarını açar.

### Harita denetimleri

- **Yakınlaştırma** — iki parmakla çimdikleyin veya +/- düğmelerini kullanın
- **Kaydırma** — keşfetmek için sürükleyin
- **Ortala** — konumunuzu izlemek için konum düğmesine dokunun
- **Düğüm dokunuşu** — ayrıntıları görmek için düğüm işaretçisine dokunun

Yüzen araç çubuğu pusula, harita türü ve katman seçicileri, düğüm filtreleri, Saha Planlayıcı ve konum izleme için hızlı erişim sağlar. Kuzeyi yukarı getirmek için pusulaya, şu anki konumunuzu izlemek için konum düğmesine dokunun. Harita sizi izlerken pusula bunun yerine yön kilidini açıp kapatır, böylece harita telefonla birlikte döner. **Google Play** sürümlerinde bir ağ katmanı gösterilirken araç çubuğuna yenileme düğmesi de eklenir; **FOSS** ve **Masaüstü** sürümlerinde ise ağ katmanını katmanlar penceresindeki kendi satırından yenileyin.

![Pusula, filtre, yenileme ve konum denetimleri olan harita yüzen araç çubuğu](../../assets/screenshots/map_controls_overlay.png)

### Haritayı filtreleme

Yüzen araç çubuğundaki filtre düğmesine dokunarak **Haritayı filtrele** penceresini açın. **Görüntüleme** neyin çizileceğini belirler: **Yalnızca favoriler**, **İşaretçileri göster**, **Hassasiyet dairelerini göster** ve son zamanlarda duyulmayan düğümleri gizleyen bir kaydırıcı. **Düğüm rolleri** her cihaz rolü için bir çip içerir, ayrıca her rolü göstermek için **Tümü** vardır; seçili çip o rolün gösterildiği anlamına gelir. **Düğümler** kümeyi daha da daraltır: **Çevrimdışı düğümleri gizle**, **Yalnızca doğrudan düğümleri göster**, **Yalnızca imzalılar**, **Yalnızca şifreliler**, **MQTT'yi hariç tut**, **Yoksayılan düğümleri göster** ve **Bilinmeyenleri dahil et**. Bunlar düğüm listesindeki [filtre anahtarlarıyla](nodes) aynı kurallardır.

Filtre düğmesindeki nokta, en az bir filtrenin düğümleri gizlediği anlamına gelir; ağın sessiz olduğu sonucuna varmadan önce bunu kontrol edin. **İşaretçileri göster** kapalıyken, sizinkiler dahil, tüm işaretçiler gizlenir. **Yoksayılan düğümleri göster** onları haritaya ekler; yalnızca onları gösteren düğüm listesindeki **Yalnızca yoksayılan düğümleri göster** seçeneğinden farklıdır.

## AR mesh görünümü

Mesh görünümü düğümleri ve işaretçileri telefonun kamerasının üzerine çizer; her biri bulunduğu yönde ve yükseklikte, mesafesi ve konumunun yaşıyla birlikte görünür. Arka kamera ve yönelim sensörü gerekir; bu yüzden yalnızca ikisine de sahip Android telefonlarda görünür, hem Google Play hem FOSS sürümlerinde. Masaüstünde kullanılamaz. Açılınca önce kamera izni, sonra konum ister.

Haritadaki düğmelerin arasında, planlayıcının yanındaki mesh görünümü düğmesine (**Mesh görünümünü aç**) dokunarak tüm mesh'i görün. Görünüm önce **arazi panoraması** olarak açılır: bağlı düğümünüzün bulunduğu yerden (konumu ve yüksekliği) her yöne bakıldığında görülen tepe hattı, düğümler bu hattın önüne yerleştirilmiş olarak. Yeri "Kimden" düğmesiyle değiştirirsiniz: kendi düğümünüz (varsayılan), bu telefon, konumu olan başka bir düğüm veya elle yazılan bir konum. Anten yüksekliği varsayılan olarak düğümün rakımından ("Düğümden") hesaplanır ve elle ayarlanabilir (2, 5, 10, 20, 30 m). Düğümler haritadaki gibi çizilir (kısa adlı renkli rozet). Önündeki sırtın üstünde duruyorlarsa **yeşil**, bir sırt görüşü kapatıyorsa **kırmızı** çerçeveyle gösterilirler. Görünümü çevirmek için sürükleyin; arazi aralığını (2, 5, 15, 25, 40, 80 veya 100 km; yalnızca arazi yüklenir) ve ayrıca "Düğümler şu mesafeye kadar" (25, 50, 100, 200, 500 veya 1000 km; varsayılan 100 km) seçin. Arazi aralığının dışındaki düğümler de çizilir; yalnızca yüklü arazideki tepeler tarafından gizlenebilirler. Bir düğüme dokunarak ayrıntılarını açın. "Seçenekler" gösterilen düğümlerin anten yüksekliğini, radyo ufuk çarpanını (4/3, ya da tamamen geometrik için 1), görüş alanını (60°–360°) ve yalnızca görüşteki düğümleri ve adları gösterme ayarını belirler. "Seçenekler"de ayrıca **Binalar** (varsayılan kapalı) açılabilir: tepe hattı OpenStreetMap binalarıyla yükseltilir. Binaları bir kez indirirsiniz ("Binaları indir", bağlı cihazınızın çevresinde: 15 km'ye kadar her bina, yalnızca yüksek olanlar, yani sekiz kat veya 20 m ve üstü, 25, 50 veya 100 km'de) ve cihazdan okunurlar; böylece panorama hızlı açılır. "Kayıtlı binaları sil" bunları kaldırır. Bu yalnızca geometridir: görüşte olan bir düğüm yine de radyo menzilinin dışında olabilir; bunu planlayıcıdaki bağlantı profili belirler. Arazi, planlayıcıyla aynı kaynaktan gelir (internet gerekir), yöntem ise MeshRF'nin Horizon görünümünden alınmıştır (GPL-3.0). Üstteki kamera simgesi aşağıda anlatılan kamera görünümüne geçirir; kameradan geri dönmek panoramaya götürür. İz veya atlama rotası doğrudan kamera görünümünde açılır. Görünüm, haritayla aynı **Haritayı filtrele** ayarlarıyla süzülür. Düğüm listesindeki basılı tutma menüsü, düğümün ayrıntı sayfası, pusula penceresi, konum günlüğü ve atlama haritası da görünümü açar. Bir düğümden açılınca yalnızca o düğümü ve geldiğiniz iz veya rotayı gösterir. Panorama telefonla birlikte döner (**Pusula** düğmesi; görünüme dokunmak pusulayı kapatır, böylece etrafa elle bakabilirsiniz). **Taşı** düğmesi ana haritayla aynı haritayı gösterir (altlık, yakınlaştırma, renkli rozetli düğümler) ve ortasında bir artı işareti vardır: onu taşıyıp bırakın; panorama alanın herhangi bir yerinde yeni konumdan yeniden çizilir (**Düğümüme geri dön** varsayılan yeri geri getirir). "Seçenekler"deki **Yalnızca favoriler** anahtarı yalnızca favori düğümleri gösterir. Tam konum bildirmeyen düğümler **doğruluk daireleri** alır: taşıma haritasında yer dairesi, panoramada belirsizlik kadar bir oval; bunları "Seçenekler"de kapatabilirsiniz. Aralık, anten yükseklikleri, radyo ufuk çarpanı ve düğüm aralığı hatırlanır. Görünüm uygulamanın geri kalanıyla aynı renkleri kullanır. "Seçenekler"de ayrıca **Çevrimdışı arazi** vardır: "Araziyi kaydet" düğmesi, "Ne kadar arazi kaydedilsin" altında seçilen aralığa kadar (2, 5, 15, 25, 40, 80 veya 100 km; varsayılan 100 km), bakılan yerin çevresindeki araziyi cihaza kaydeder (yaklaşık on ile birkaç düzine MB arası; boyut gösterilir). Kaydedilen arazi internet olmadan çalışır; panorama ve bağlantı planlayıcısı ikisi de onu kullanır. "Kayıtlı araziyi sil" onu kaldırır. Arazinin görünümü (yumuşatılmış sırtlar, vadi sisi, kaya dokusu, ormanlar, sıcak alçak güneş ışığı) "Daha fazla seçenek" altındaki **Panorama kalitesi** ayarına bağlıdır: _Otomatik_ (varsayılan: en iyiden başlar, görüntü takılınca kendiliğinden düşer), _En iyi_, _Çok iyi_ veya _İyi_ (hafif). Elle seçim otomatik modu kapatır. Sırtlar hafif bir çerçeveyle cam gibi bir geçişe sahiptir; kaya ve orman dokusu (eğimlerdeki tane ve koyu orman) ayrı **Kaya ve orman dokusu** ayarıyla açılır (varsayılan kapalı).

- **Dokunun** düğüme, detay sayfasını açmak için; işaretçiye ise bilgisini açmak için.
- Bir düğüme veya işaretçiye **basılı tutun**, onu bulmak için. Görünüm ne kadar döneceğinizi ve eğileceğinizi söyler, yaklaştıkça telefon tık sesi verir ve hedefe ulaşınca bir kez yanar.
- Konum belirsizliği kendi noktanızı kapsayan düğümün anlamlı bir yönü yoktur; bu yüzden alttaki radara konur. Radarı büyütmek için telefonu aşağı tutun.
- Işaretçi coğrafi çitleri (geofence) çerçeveyle gösterilir ve içinde olduğunuzda görünüm bunu söyler.
- Haritada gösterilen [sinyal taraması](#sinyal-taraması) oturumları, aynı renklerle, yaklaşık 300 m'ye kadar çevrenizdeki zemine boyanır. Bir tarama kaydederken görünüm bunu okuma sayısıyla belirtir; böylece bir rotada yürüyüp kapsamanın nasıl dolduğunu izleyebilirsiniz.

Telefonunuzun konumunda rakım yoksa hedefler sizinle aynı seviyede görünür ve görünüm yüksekliğin yaklaşık olduğunu belirtir. Kamera izni yoksa veya telefon çok ısındıysa görünüm pusula olarak çalışmaya devam eder.

## İşaretçiler

İşaretçiler paylaşılan ilgi noktalarıdır; mesh'inizdeki herkes görür.

### İşaretçi oluşturma

Düğümünüz bağlı olmalıdır; bağlı değilken harita basılı tutmayı yok sayar, çünkü işaretçiyi kaydetmek onu yayınlamak demektir.

1. Haritada istediğiniz konuma basılı tutun.
2. Bir ad ve isteğe bağlı açıklama yazın.
3. İşaretçi için bir simge veya emoji seçin.
4. Mesh ile paylaşmak için **Gönder** düğmesine dokunun.

İşaretçiler her zaman ana kanaldan tüm mesh'e yayınlanır. Mesajın aksine, bir işaretçi tek bir kanala yönlendirilemez veya doğrudan mesaj olarak gönderilemez.

### İşaretçi özellikleri

| Özellik | Açıklama |
|----------|-------------|
| Ad | Kısa tanımlayıcı (en fazla 29 karakter) |
| Açıklama | İsteğe bağlı daha uzun açıklama |
| Simge | Haritadaki görsel işaret emojisi |
| Kilitli | Kilitliyse yalnızca oluşturan düzenleyebilir veya silebilir |
| Son kullanma | İsteğe bağlı otomatik kaldırma tarihi ve saati |
| Coğrafi çit | İsteğe bağlı giriş/çıkış uyarı alanı — bkz. [İşaretçi coğrafi çitleri](#yol-noktası-sanal-çitleri) |

### İşaretçi süresi

İşaretçi, işaretçi düzenleyicisinde **Sona erer** seçeneğini açmazsanız silinene kadar kalır. Anahtar süreyi sekiz saat sonrası olarak başlatır; bunu **Tarih** ve **Saat** seçicileriyle değiştirebilirsiniz. Bu zaman geçtiğinde işaretçi kaldırılır; bu, buluşma yerleri, tehlikeler veya toplanma noktaları gibi geçici işaretler için uygundur.

Süresi dolan işaretçiler haritayı karıştırmamak için otomatik olarak gizlenir. Geri sayım, işaretçinin oluşturulduğu veya alındığı andan itibaren bir süre değil, sizin seçtiğiniz mutlak zamana dayanır.

### Yol noktası sanal çitleri

Her işaretçi bir **coğrafi çit** (geofence), yani bir uyarı alanı da tanımlayabilir; böylece bir düğüm içine girdiğinde veya çıktığında siz ya da başkaları bildirim alır:

1. Hazır çiplerden bir **coğrafi çit yarıçapı** seçin (kapatmak için **Kapalı**), ya da **Alanı haritada belirle** düğmesine dokunup ardından iğnenin etrafındaki dairenin ulaşması gereken yere haritada dokunun (kendi yarıçapınız).
2. Bir bölge belirlendikten sonra **Girişte bildir** ve/veya **Çıkışta bildir** anahtarlarını açın.
3. İsteğe bağlı olarak uyarıları yalnızca favori düğümleriniz için sınırlamak üzere **Yalnızca favoriler** seçeneğini açın.

İşaretçiler (ve coğrafi çitleri) tüm mesh'e yayınlandığı için varsayılan olarak yalnızca **oluşturan** uyarılır. Başkası coğrafi çitli bir işaretçiyi sizinle paylaşırsa, ayrıntı görünümünde ona da giriş/çıkış uyarısı alabilmeniz için **Geçişlerini bana bildir** seçeneği bulunur.

### İşaretçi yönetimi

- Adını, açıklamasını ve coğrafi çit yarıçapını görmek için işaretçiye dokunun. **Google Play** sürümlerinde ilk dokunuş işaretçinin bilgi balonunu açar; işaretçinin kendisini açmak için balona dokunun.
- **Kilitli işaretçileri** yalnızca onları kilitleyen düğüm mesh'te değiştirebilir.
- Kilitli olmayan işaretçileri bir düğüme bağlıyken mesh'teki her üye düzenleyebilir; kaydetmek işaretçiyi yeniden yayınlar.
- Silme onayı yalnızca sizin kopyanızı kaldırır. Başkalarının haritasından da kaldırmak için silme penceresinde **Herkes için sil** seçin; bu kutu yalnızca değiştirebileceğiniz bir işaretçi için (kilitli değilse veya sizin kilitlediyseniz) ve yalnızca bağlıyken görünür.

## Harita katmanları

Haritadaki katmanlar simgesine dokunarak **Harita katmanlarını yönet** penceresini açın. Kendi kaplamalarınızı `.kml`, `.kmz` veya GeoJSON biçiminde içe aktarır; buna, sınırları belli yerlere yerleştirilen KMZ yer kaplamaları (örneğin dışa aktarılmış topografik veya hava fotoğrafı karoları) da dahildir. Bir tane eklemek için **Katman ekle** ile dosya seçin, MT_SW ile bir dosya açın veya başka bir uygulamadan uygulamaya paylaşın. Bu yolla açılan veya paylaşılan 50 MB'dan büyük bir dosya reddedilir (GeoJSON için 10 MB). **Ağ katmanı ekle** ise bir ad ve bir KML veya GeoJSON dosyasını gösteren bir `https://` adresi ister (`http://` masaüstünde de çalışır, ancak Android'de yalnızca `localhost` için). Bu katman penceredeki kendi yenileme düğmesini taşır. Pencere tek bir sayfa gibi kayar; böylece indirilen çok sayıda bölgenin altında bile katman listesine ulaşabilirsiniz. **Google Play** sürümlerinde araç çubuğundaki yenileme düğmesi görünen tüm ağ katmanlarını aynı anda yeniden alır.

Bellek korunsun diye bir katmanın boyutu sınırlıdır: 10 MB'dan büyük bir GeoJSON katmanı ile 50 MB'dan büyük bir KML veya KMZ katmanı içe aktarılırken reddedilir ve çizilmez; GeoJSON olmayan bir `.json` dosyası da reddedilir. **Google Play** sürümlerinde haritanın çizmek için yeri olmayandan daha ayrıntılı bir katman çizilmez ve bir mesaj katmanın adını söyler.

İçe aktarılan katmanlar, her birini göstermek veya gizlemek için bir anahtarla ve kaldırma seçeneğiyle listelenir. Her katmanın (içe aktarılan veya hazır kaplama) açıkken kendi saydamlık kaydırıcısı vardır; böylece bir kaplama yalnızca kapatılmakla kalmaz, solgunlaştırılabilir de. Bu, **Google Play**, FOSS ve aynı katman deposunu ve dosya seçiciyi paylaşan **Masaüstü** sürümlerinde çalışır.

### Site Planner

**Saha Planlayıcı** bir verici için RF kapsamasını tahmin eder ve bunu haritada renk kodlu bir kaplama olarak çizer. Haritanın araç çubuğundaki Saha Planlayıcı düğmesinden veya bir düğümün ayrıntı sayfasındaki **Kapsamayı tahmin et** seçeneğinden açın (yalnızca bilinen konumu olan düğümlerde görünür). Form dört bölümden oluşur:

- **Saha / Verici**: ad, enlem ve boylam, **TX gücü (W)**, **Frekans (MHz)**, **Anten yüksekliği (m)** ve **Anten kazancı (dBi)**. **Geçerli düğüm konumunu kullan** ve **Harita merkezini kullan** gibi çipler koordinatları doldurur.
- **Alıcı**: **Alıcı hassasiyeti (dBm)** ve **Alıcı yüksekliği (m)**.
- **Simülasyon seçenekleri**: **En büyük menzil (km)**, 1 ile 150 arası.
- **Görünüm**: **Renk paleti**.

Çalıştırmak için **Kapsamayı tahmin et** düğmesine dokunun. Uygulama tahmini kendisi hesaplar; ITU-R P.1812 yayılım modelini Mapterhorn arazisi üzerinde kullanır, bunu Google Play, FOSS, Masaüstü ve web uygulamasında aynı şekilde yapar. Arazi bir alan ilk kez tahmin edildiğinde indirilir, bu adım bu yüzden ağ bağlantısı gerektirir; başarısız olursa form bağlantınızı kontrol etmenizi söyleyen bir notla geri gelir. Biten tahmin **Harita katmanlarını yönet** altına bir kapsama tahmini katmanı olarak eklenir ve harita ona kayar.

### Sinyal taraması

Saha Planlayıcı kapsamayı tahmin eder; **Sinyal taraması** ise onu ölçer. Katmanlar penceresinin altındaki **Kaydet** seçeneğini açın, sonra cihazınızla yürüyün veya sürün. Cihazınızın LoRa üzerinden duyduğu her paket, sinyal gücü (RSSI ve SNR) ve o andaki telefon konumunuzla kaydedilir. Tarama yalnızca dinler; mesh'e hiçbir şey göndermez.

![Sinyal taraması denetimleri bir oturumu kaydediyor; renk açıklaması, ısı haritası anahtarı ve iki oturum listelenmiş](../../assets/screenshots/map_signal_survey.png)

**Kaydet** seçeneğini her açışınızda yeni bir oturum başlar; kapatınca oturum biter. Oturum kaydedilirken haritada görünür: rotanız boyunca renkli kareler, her biri içindeki en net okumayı temsil eder. Kareler sokak düzeyinde yaklaşık 50 m genişliğindedir ve uzaklaştıkça büyür; böylece tarama şehir ölçeğinde de görünür kalır.

- **Renkler** karenin en iyi SNR değerini, oturumun kaydedildiği modem ön ayarına göre derecelendirir; sinyal ölçerin kullandığı aynı derecelendirmedir: yeşil iyi, sarı orta, turuncu zayıf, kırmızı ise güvenilmeyecek kadar zayıf. Bkz. [Sinyal ölçer nasıl çalışır](signal-meter).
- **Bir kareye dokunun**: SNR ve RSSI değerleri, kaç okuma içerdiği, orada kaç düğüm duyulduğu ve son okumanın ne zaman geldiği görünür. Karenin üzerinden orada doğrudan duyulan her düğüme, o düğümün sinyal rengiyle çizgiler çıkar; böylece hangi düğümün hangi sokağı kapsadığını görebilirsiniz. Çizgi, düğümün konumunu bildirdiği noktada, paylaştığı hassasiyetle biter; konum paylaşmayan düğüme çizgi çekilmez.
- **Isı haritası olarak göster** kareleri aynı renklerde yumuşak bir parıltıyla değiştirir. Her renk, rotanın o derecelendirmedeki karelerden geçtiği yerlerde parlar; bu yüzden uzun süre durduğunuz bir nokta, yalnızca geçtiğiniz bir noktadan daha parlak görünmez. Isı haritası görünürken kareye dokunulamaz.
- **[Artırılmış gerçeklik (AR) mesh görünümünde](#ar-mesh-görünümü)** görünen oturumlar çevrenizdeki zemine boyanır.
- **Oturumlar** anahtarın altında, en yenisi üstte olacak şekilde listelenir. Göz simgesi bir oturumu haritada gösterir veya gizler; indirme düğmesi okumalarını seçtiğiniz bir dosyaya CSV olarak dışa aktarır; çöp kutusu oturumu siler.

Kayıt, siz açana kadar kapalıdır ve siz kapatana veya uygulama kapanana kadar açık kalır; bu yüzden uygulama arka planda çalışırken de konum kullanmaya devam eder. Okumalar cihaz başına tutulur. Dışa aktarmadığınız sürece cihazınızda kalır ve bir veritabanı yedeğine dahil edilirler. Bir okuma, cihazın bulunduğu yere kaydedilir: cihazın kendi GPS'inin son konumu 15 saniyeden yeniyse onunla; değilse, 15 saniyeden yeni ve 50 m doğruluğunda olan ya da hiç doğruluk bildirmeyen telefon konumunuzla. Sabit konumu olan bir cihaz veya GPS'i olduğu yerde durduğunu bildiren bir cihaz o konumda kaydedilir. Ağ üzerinden bağlı bir cihaz için telefonun konumu yalnızca cihaz kendi konumunu bildirmiyorsa kullanılır, çünkü cihaz başka bir yerde olabilir. İkisi de yoksa hiçbir şey kaydedilmez; **Kaydet** altındaki satır neyin eksik olduğunu söyler ve erişim vermek veya konum ayarlarını açmak için bir düğme gösterir. Kayıt, hiçbir cihaz bağlı değilken ve bağlandıktan sonraki ilk 15 saniye boyunca da duraklatılır. Sinyal taraması Android, iPhone/iPad ve masaüstünde çalışır. Bilgisayarın kendi konumu yoktur; bu yüzden yalnızca bağlı cihazın GPS konumunu kullanır. Cihaz bir konum bildirene kadar **Kaydet** altındaki satır onu beklediğini söyler.

## Konum paylaşımı

### Konum paylaşımını açma

Düğümünüz GPS konumunu şunlara göre paylaşır:
- **Yayın aralığı** — konumu sabit bir zamanlayıcıyla paylaşır
- **Akıllı konum** — yalnızca yeterince uzağa gittiğinizde paylaşır; **En kısa aralık** iki yayın arasındaki en kısa süreyi, **En kısa mesafe** ise ne kadar uzaklaşmanız gerektiğini belirler
- **Sabit konum** — GPS okuması yerine elle girdiğiniz enlemi, boylamı ve rakımı yayınlar
- **GPS modu** — **Etkin**, **Devre dışı** veya bu donanımda **Yok**; yalnızca **Sabit konum** kapalıyken sunulur

Konum davranışını **Ayarlar → Cihaz yapılandırması → Konum** bölümünden yapılandırın; kaydetmek düğümü yeniden başlatır. Bağlantı yokken ekran salt okunur açılır ve değişiklik yapmadan önce bağlanmanız istenir. Tüm alan listesi için bkz. [Ayarlar — Radyo ve kullanıcı](settings-radio-user).

### Gizlilik

> 🔒 **Gizlilik:** Konum verisi kanalınızdaki tüm düğümlere yayınlanır. Konumunuzun paylaşılmasını istemiyorsanız **GPS modunu** **Devre dışı** yapın veya başka bir yerde bir **Sabit konum** kullanın. Konumu tam olarak belirtmeden paylaşmaya devam etmek için **Ayarlar → Kanallar** bölümünde kanalı düzenleyin, **Hassas konum** seçeneğini kapatın ve altındaki kaydırıcıyı ayarlayın; kanal bundan sonra kesin bir nokta yerine ± bir mesafeyle gösterilen yaklaşık bir alan yayınlar. Güvenli şifrelenmemiş bir kanal (bir baytlık anahtar, varsayılan anahtar veya ana kanalda ya da ana kanalı bunlardan biri olan ikincil kanalda hiç anahtar yok) hassas konum taşıyamaz: anahtar "Güvenli şekilde şifrelenmemiş kanalda kullanılamaz" yazısıyla devre dışı kalır ve kaydırıcı 15 bitte durur.

## Harita kaynakları

Her sürüm, harita araç çubuğundan bir altlık seçici sunar. **Google Play** sürümleri Google'ın kendi harita türleriyle açılır; **FOSS** ve **Masaüstü** sürümleri MapLibre'nin vektör stilleriyle açılır. Altlık seçicinin aşağısında üçü de aynı raster altlıkları sunar:

| Altlık | Notlar |
| --- | --- |
| Normal / Uydu / Arazi / Karma | Yalnızca Google Play — Google'ın kendi harita türleri |
| Liberty | FOSS ve Masaüstünde varsayılan. Vektör sokak haritası |
| Positron | Yalnızca FOSS ve Masaüstü. Düşük kontrastlı vektör harita; üzerindeki düğüm işaretçilerini okunaklı tutar |
| Dark | Yalnızca FOSS ve Masaüstü. Koyu temalara uygun vektör harita |
| OpenStreetMap | Klasik raster sokak karoları |
| OpenTopoMap | Raster topografik |
| USGS Topo / USGS Imagery | Yalnızca ABD kapsamı |
| Esri Topo / Esri Imagery | Topografik ve uydu görüntüleri |

Katmanlar penceresinden, herhangi bir altlığın üstünde kaplamalar açılıp kapatılabilir:

- **Hava durumu radarı** — NOAA NEXRAD yansıtma (ABD kapsamı)
- **Gölgeli kabartma** — çevrimiçi bir karo kaynağından arazi kabartısı, yalnızca **FOSS** ve **Masaüstü** sürümlerinde; Google Play gölgeli kabartmayı çevrimdışı indirilen araziden çizer. Bir bağlantının neden çalışmadığını anlamak için yararlıdır, çünkü LoRa menzili araziyle sınırlıdır

### Kendi döşeme kaynağınızı ekleme

Her XYZ karo adresi bir altlık olarak eklenebilir; her sürümde ve masaüstünde. Altlık seçicinin en altındaki **Özel karo kaynaklarını yönet** penceresini açın ve `{z}`, `{x}` ve `{y}` kullanan bir URL şablonu yapıştırın; sağlayıcı dönen alt alan adları kullanıyorsa `{s}` de ekleyin. Örneğin ulusal bir harita hizmeti:

```text
https://wmts.geo.admin.ch/1.0.0/ch.swisstopo.pixelkarte-farbe/default/current/3857/{z}/{x}/{y}.jpeg
```

**Android**'de şablon `https://` kullanmalıdır; düz `http://` yalnızca `localhost` için çalışır.

Karolar cihazda önbelleğe alınır; bu yüzden kaydırdığınızda az önce baktığınız yerleri yeniden indirmez.

Android'de aynı ekran, tamamen çevrimdışı kullanım için yerel bir `.mbtiles` arşivini de içe aktarır.

**FOSS** sürümlerinde önce bir vektör altlık seçin (Liberty, Positron veya Dark); çünkü bir indirme bir vektör stiline göre tanımlanır ve raster bir altlığın üstündeyken **İndirmeyi başlat** devre dışı kalır. İstediğiniz alanı ekranda çerçeveleyin, sonra katmanlar penceresinin **Önbellek yöneticisi** bölümündeki **İndirmeyi başlat** düğmesine dokunun: bu, geçerli yakınlaştırmayı ve iki seviye daha ayrıntılıyı kapsayan duraklatılmış bir paket oluşturur. Paketin satırındaki oynat düğmesine basarak indirin. Çevrimdışı veritabanı açılırken bölüm bir ilerleme çubuğu gösterir. Açılamazsa bölüm **Çevrimdışı haritalar bu cihazda kullanılamıyor** yazar ve **İndirmeyi başlat** devre dışı kalır. Alan kaydedilemezse bölüm **Bu alan çevrimdışı kullanım için kaydedilemedi** yazar.

**Google Play** sürümünde katmanlar penceresinin **Çevrimdışı yönetici** bölümü kendi çevrimdışı bölgelerini indirir: açık Protomaps altlık veri kümesinden alınan su, yollar ve idari sınırlar, raster karo yerine doğrudan harita şekilleri olarak çizilir. İstediğiniz alanı çerçeveleyin, **İndirmeyi başlat** düğmesine dokunun ve bittiğinde çizmek için **Haritada göster** seçeneğini açın. Anahtar varsayılan olarak kapalıdır; böylece bir indirme canlı haritayı izniniz olmadan kapatmaz. Ağ yokken de görünen yerlerin ve su kütlelerinin adlarını gösterir. **Masaüstü**'nde çevrimdışı altlık indirmeleri yoktur, ancak aşağıda anlatılan çevrimdışı arazi orada çalışır.

### Çevrimdışı arazi

Gölgeli kabartma ve yükseklik eşi çizgileri de çevrimdışı kullanım için indirilebilir; böylece indirilen bir alan ağ olmadığında bile bir bağlantının neden çalışmadığını gösterir. Arazi verisi Mapterhorn'dan gelir ve haritada belirtilir. **Google Play** sürümünde **Çevrimdışı yönetici** listesindeki her indirilmiş bölgenin bir **Araziyi indir** düğmesi vardır. Arazi o bölgeye bağlanır ve onun depolama sınırını paylaşır; arazi için fazla büyük bir alan sizden yakınlaştırmanızı veya daha küçük bir bölge seçmenizi ister. Arazi indirildikten sonra düğme yerini **Gölgeli kabartma** ve **Eş yükselti eğrileri** anahtarlarına bırakır; ikisi de siz açana kadar kapalıdır. Gölgeli kabartma, o nokta için indirilen en derin araziden bir yakınlaştırma seviyesi ötesine kadar tam güçte çizilir, iki seviye ötesinde yarıya iner ve üç seviyede kaybolur; eş yükselti eğrileri çizilmeye devam eder. **Google Play** sürümünde **Gölgeli kabartma** açıldığında **Vadileri gölgelendir** seçeneği de sunulur (varsayılan kapalı); bu, vadileri ve geçitleri ışığın hangi yöne düştüğüne bakmadan, gökyüzünü ne kadar az gördüklerine göre karartır. **FOSS** ve **Masaüstü** sürümlerinde katmanlar penceresinin kendi **Çevrimdışı arazi** bölümü vardır: alanı çerçeveleyin, **İndirmeyi başlat** düğmesine dokunun; bundan sonra indirilen alan ekranda göründüğünde gölgeli kabartma ve eş yükselti eğrileri kendiliğinden çizilir.

### Çevrimdışıyken kullanım

Cihazın ağ bağlantısı olmadığında harita üzerinde **Çevrimdışı — önbelleğe alınmış harita verisi gösteriliyor** yazan bir hap belirir. **Google Play** sürümlerinde, bir yerel `.mbtiles` arşivi içe aktarmışsanız, ağ kesildiği anda harita ona kendiliğinden geçer; hatırlamanız gereken bir anahtar yoktur. Yeniden bağlandığınızda, bu arada kendiniz başka bir altlık seçmediyseniz, haritaya geri döner. **FOSS** sürümlerinde indirilmiş bir çevrimdışı alan kendi başına çizilmeye devam eder; hap orada yalnızca bilgi amaçlıdır. **Masaüstü** çevrimdışı arazi indirir ama altlık paketi indirmez; bu yüzden hap orada da yalnızca bilgi amaçlıdır.

## İlgili konular

- [Düğümler](nodes) — düğüm listenizi görüntüleyin ve süzün
- [Düğüm ölçümleri](node-metrics) — tek tek düğümler için sinyal kalitesi ve konum geçmişi
- [Yerel mesh keşfi](discovery) — mesh yapısını anlamak için atlama izleme ve komşu bilgisi
- [Birimler ve yerel ayar](units-and-locale) — mesafe ve koordinat gösterim biçimleri

## Yayılım katmanı

Harita katmanları ayarlarında bir **Yayılım (hava durumu tahmini)** bölümü vardır: renkli bir katman, hava durumunun radyo bandınızın menzilini nerede uzattığını gösterir. Tür seçimi, saydamlık kaydırıcısı, bir saat kaydırıcısı (24 saatlik tahmin) ve otomatik yenileme içerir. Açıklama: [MT_SW özellikleri](mt-sw-features). Veri: Open-Meteo.com (CC BY 4.0). Tahmin **alanlar** için indirilir: birkaç tane ekleyebilirsiniz (en fazla 8), daha küçük, daha büyük, daha çok veya daha az ayrıntılı (**Bu görünüm için alan ekle**, ayrıntı seçeneğiyle: normal, ayrıntılı, çok ayrıntılı). Alanlar üst üste gelebilir; geldiklerinde daha ince ızgaraya sahip olan üstte çizilir. Her alana bir ad verilebilir (eklerken bir ad alanı; adsızlar "Alan 1, 2…" olarak anılır) ve birkaçı varsa ana hatları haritada çizilir. Her alan kendi çöp kutusu düğmesiyle ayrı ayrı kaldırılır; **Tüm alanları güncelle** hepsini aynı anda, her biri kendi sınırları içinde indirir. Alanlar cihazda kaydedilir; otomatik yenileme, en eski tahmin birkaç saat olduğunda hepsini birlikte günceller.
