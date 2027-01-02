---
title: Firmware Güncellemeleri
parent: Kullanım Kılavuzu
nav_order: 13
last_updated: 2026-12-18
description: Düğümünüzün firmware'ini Bluetooth, Wi-Fi ya da USB üzerinden güncelleyin — OTA süreci, sürüm kanalları, güncelleme öncesi kontroller ve kurtarma.
aliases:
  - firmware
  - update
  - ota
  - flash
---

# Firmware Güncellemeleri

Yeni özellikler, hata düzeltmeleri ve güvenlik iyileştirmeleri için ağ düğümünüzü en son firmware ile güncel tutun.

## Güncellemeleri kontrol etme

1. Bağlı düğüm için **Ayarlar**'ı açın ve **Gelişmiş** altında **Firmware güncellemesi** öğesine dokunun. Bu öğe yalnızca OTA destekleyen düğümlerde görünür.
2. Ekran, cihazınız için bir kartla açılır: resmi ve adı, çalıştırdığı firmware ve seçilen sürümün nasıl karşılaştırıldığı: **Güncel**, **Sürüm X mevcut** ya da kurulum cihazı eski bir sürüme düşürecekse **Sürüm X, bu firmware'den daha eski**. Karttaki **Gelişmiş**, destek için PlatformIO hedefini ve mimariyi gösterir.
3. Kartın altından bir sürüm kanalı seçin. Seçilen sürümün notları **Güncelle** düğmesinin altında yer alır. Yeni sürüm hemen en üstte görünür ve varsayılan olarak seçilir (MT_SW_FIRMWARE için de), bir yayındaki yeni kartlar da uygulama güncellenmeden listede belirir.

![Güncelleme mevcut olan cihaz kartı](../../assets/screenshots/firmware_radio_card.png)

Uygulama, bağlı düğümün en son kararlı sürümün gerisinde kaldığını da size söyler. **Bağlan** sekmesi, kurulu ve kararlı sürüm numaralarını gösteren bir **Firmware güncellemesi mevcut** kartı gösterir; bir bildirim de düğüm ve sürüm başına bir kez aynı şeyi söyler. Düğmesi, uygulama düğümü mevcut bağlantı üzerinden güncelleyebiliyorsa **Güncelle** yazar ve kararlı sürümün seçili olduğu Firmware Güncelleme ekranını açar. Uygulama bunu yapamıyorsa **MT_SW_APP Flasher'ı aç** yazar.

## Güncelleme yöntemleri

Firmware Güncelleme ekranı yöntemi düğümün bağlantısına göre seçer. **Güncelle** düğmesi yöntemin simgesini taşır: Bluetooth, Wi-Fi ya da USB.

| Bağlantı | nRF52 | ESP32 | RP2040 |
|---|---|---|---|
| Bluetooth | BLE OTA | BLE OTA | — |
| Ağ | — | Wi-Fi OTA | — |
| USB | USB dosya aktarımı | — | USB dosya aktarımı |

Tabloda yöntem yoksa ekran, bu bağlantıda firmware güncellemelerinin desteklenmediğini söyler. Başka bir yolla bağlanın ya da [Web Flasher](https://flasher.meshtastic.org) kullanın.

### Bluetooth üzerinden OTA (Havadan)

Android kullanıcıları için en yaygın güncelleme yöntemi:

> ⚠️ **Uyarı:** Bir firmware güncellemesini kesmek düğümün açılamamasına yol açabilir. Güncelleme bitene kadar telefonu ya da bilgisayarı yakında tutun ve iki cihazı da açık bırakın.

1. Düğümünüzün Bluetooth ile bağlı olduğundan emin olun.
2. Firmware Güncelleme ekranına gidin.
3. **Kararlı**, **Alfa**, **Gecelik** ya da **Yerel dosya** seçeneğinden birini seçin, sonra istediğiniz firmware sürümünü belirleyin.
4. **Güncellemeden önce şunlardan emin olun:** düğmenin üstündeki listeyi kontrol edin: cihazın şarjlı ya da takılı olması, telefonunuzun ya da bilgisayarınızın ona yakın durması ve uygulamanın bitene kadar açık kalması. Wi-Fi üzerinden ikinci satır "telefonunuz ya da bilgisayarınız ve cihaz aynı ağda kalmalı" der, USB üzerinden ise "kablo takılı kalmalı".
5. **Güncelle** öğesine dokunun. Güncelleme hemen başlar. **Güncellemede cihazı sil** açıksa, önce **Silinsin ve güncellensin mi?** sorulur. **Yerel dosya** için düğme **Yerel dosya seç** yazar ve dosya seçiciyi açar.
6. Güncellemenin bitmesini bekleyin. Ekran hangi adımda olduğunu söyler: **Cihazınız hazırlanıyor**, sonra **Firmware gönderiliyor**, ardından **Cihazınız yeniden başlatılıyor**. Uygulama cihazla konuşurken **Ayrıntılar**, o anda ne yaptığını gösterir.

![Güncelle düğmesinin üstündeki kontrol listesi](../../assets/screenshots/firmware_checklist.png)

![Aktarımın ilerlemesiyle birlikte firmware gönderiliyor](../../assets/screenshots/firmware_sending.png)

Güncelleme indirilirken, işlenirken, yüklenirken ya da doğrulanırken ekran açık kalır. Güncelleme sırasında, önyükleyici incelemesi dahil, sistemin geri tuşu ya da hareketi ve üst çubuktaki ok **Güncelleme durdurulsun mu?** diye sorar; **Durdur** ve **Devam et** seçenekleri sunulur. Güncelleme halindeki bir düğüm, siz bitirene ya da kurtarana kadar güncelleme modunda kalır. Ayrıca **Chirpy Hop'u oynat** öğesine dokunarak kısa bir koşu oyunu açabilirsiniz: zıplamak için dokunun, eğilmek için aşağı kaydırın. Güncellemenin ilerlemesi oyunun üstünde görünür kalır ve geri tuşu güncelleme ekranına döndürür. Güncelleme bittiğinde ya da başarısız olduğunda oyun durur ve **Güncellemeye dön** sunar. En yüksek puanınız bu cihazda saklanır.

![Firmware güncellemeleri kontrol ediyor](../../assets/screenshots/firmware_checking.png)

Bazı kartlar Bluetooth güncellemesini kabul etmeyen bir önyükleyiciyle gelir. Bunlar için ekran, başlamadan önce bir uyarı kartı gösterir; kart varsa o kart için bir ipucu içerir. **Bu cihaz için bir daha gösterme** o düğüm için kartı gizler. Stok bir nRF önyükleyici yüklemenin hızını sınırladığında ekran bunu yüklemeler sırasında ve başarı ekranında söyler; ayrıca Bluetooth güncellemelerini çok daha hızlı yapan Meshtastic nRF52 Önyükleyici'ye bir bağlantı verir.

#### Güncellemede cihazı sil

Uygulamanın sunduğu yerlerde, güncelleme düğmesinin üstünde bir **Güncellemede cihazı sil** anahtarı görünür. Bu, her güncelleme için ayrı bir onaydır ve asla hatırlanmaz.

| Yöntem | Silmenin yaptığı |
|---|---|
| BLE / Wi-Fi OTA | Güncelleme doğrulandıktan sonra cihazı fabrika ayarlarına döndürür. Tüm ayarlar ve Bluetooth eşleştirmesi kaldırılır. |
| USB | Cihazın flash belleğini tamamen siler, ardından seçilen firmware'i baştan kurar. |

Yerel bir firmware dosyası için ya da bir kurtarma güncellemesi sırasında bu sunulmaz; USB silme işlemi aşağıdaki bakım dizisini çalıştırır (Android ve masaüstü). USB üzerinden yalnızca nRF52 ve RP2040 düğümlerinde sunulur; uygulama bir cihazı güvenle silemiyorsa anahtar, nedeniyle birlikte devre dışı görünür. Sonrasında cihazın yeniden kurulması ve eşleştirilmesi gerekir.

### Bilinmeyen donanım: türü seçmek

Uygulama donanımın ne olduğunu anlayamadığında (ev yapımı bir kart / PRIVATE_HW ya da bağlantı olmadan seçilen bir bağlantı noktası ya da cihaz), güncelleme ekranı **ESP32**, **nRF52** ve **RP2040** düğmelerini gösterir. Seçim hangi yükleyicinin kullanılacağını belirler; ardından kendi dosyanızı seçersiniz. Mevcut bağlantı üzerinden yüklenemeyen bir tür soluk görünür. Tüm sürümler (sistemin desteklediği yerde kablo ile). Bağlantı olmadan bu düğmeler yalnızca model listesinin sonundaki **Listede yok (DIY veya diğer)** seçeneği seçildikten sonra görünür. Soru ve bu seçenek yalnızca yerel dosyayla görünür, çünkü böyle bir kart için indirilecek bir şey yoktur.

### Bağlantı olmayan ESP32 için Bluetooth üzerinden

Uygulamaya bağlı olmayan çalışır durumdaki bir ESP32, Bluetooth cihaz listesinde ("Diğer cihaz" sekmesi) seçilebilir, modeli girilir ve bir dosyayla yüklenebilir. Uygulama, cihaza OTA modu komutunu doğrudan gönderir ve dosyayı Bluetooth üzerinden yazar.

Bu yalnızca cihazda zaten bir OTA bölümü varsa çalışır (bu, nasıl kurulduğuna bağlıdır; uygulama bunu değiştiremez). Bölüm yoksa cihaz reddeder ve hiçbir şey değişmez. Yönetilen mod açık bir cihazda da çalışmaz. OTA bölümü yoksa cihazı kabloyla bağlayın ve uygulamada tam kurulum yapın (fabrika / tam dosya; dağıtımımızdaki kendi tam dosyanız da olur). Tam kurulum ayarları, kanalları ve anahtarları siler; bu yüzden önce verilerinizin yedeğini alın. Kurulumdan sonra OTA bölümü hazır olur.

### Wi-Fi üzerinden OTA (ağa bağlı ESP32)

Bir ESP32 düğümü Bluetooth yerine ağ üzerinden bağlıyken, uygulama aynı güncellemeyi TCP üzerinden gönderen **Wi-Fi OTA** seçeneğini sunar:

1. Düğüme ağ üzerinden bağlanın (bkz. [Bağlantılar](connections)).
2. Firmware Güncelleme ekranını açın ve bir sürüm seçin.
3. **Güncelle** öğesine dokunun. Tüm aktarım boyunca düğümü ve telefonunuzu ya da bilgisayarınızı aynı ağda tutun.

Wi-Fi OTA, USB güncellemesinin kullandığı `.uf2` yerine ESP32 uygulama görüntüsünü, yani bir `.bin` dosyasını yükler. Uygulama doğru dosyayı sürümden sizin yerinize seçer.

#### ESP32 ile ilk kez MT_SW firmware: tam dosya (`-full.bin`)

Bu uygulamadan ESP32 üzerinde havadan (OTA) güncelleme yalnızca özel bir tam dosyayı (`-full.bin`) bir kez yükledikten sonra çalışır.

- Bu dosyayı bir web sayfasından yükleyin: özgün web yükleyicisi ya da başka bir yükleyici. Bu uygulamadan yüklemek işe yaramaz.
- **Uyarı:** Dosya cihazın tüm ayarlarını siler. Önce ayarların yedeğini alın, sonra dosyayı yükleyin, ardından ayarları geri yükleyin.
- Bundan sonra Wi-Fi üzerinden yapılan her güncelleme bu uygulamadan çalışır.
- Özgün firmware'i web yükleyicisiyle zaten yüklediyseniz ve silme seçeneğini kullandıysanız, bu konu hallolmuştur ve hemen güncelleyebilirsiniz.
- Cihazınız için bir `-full.bin` gerekiyorsa MT_SW ekibine sorun ve hangi donanıma sahip olduğunuzu söyleyin.

Aynı bilgi, ESP32 için **Yerel dosya** seçtiğinizde Firmware Güncelleme ekranında da gösterilir.

### USB üzerinden ESP32 (Android ve masaüstü)

**Seçim ve araçlar:** "Yazılım güncellemesi" ya da "Tam kurulum"; gelişmiş ayarlar dişlinin arkasındadır.

**ESP32 araçları (Android ve masaüstü).** Yüklemeden önce otomatik ayar yedeği (kapatılabilir), dosyanın bölüme sığdığının kontrolü, bir dosyaya tam bellek yedeği, çip bilgisi ve bir seri monitör. Bir cihazda denenmedi. Yedekler cihazın anahtarlarını içerir; paylaşmayın.

**Ek ESP32 USB seçenekleri.** ESP32 dişlisinin arkasında: sıkıştırılmış yükleme (varsayılan olarak açık), 921600'e kadar hız, ek dosyalar için hazır adresler ve onaylı bellek silme. Flash boyutu çipten okunur. Bir cihazda denenmedi.

**USB üzerinden bir sürümden temiz kurulum.** Tam kurulum açıkken uygulama cihazın .factory.bin dosyasını kendisi indirir. Bir cihazda denenmedi.

Cihazı bir kabloyla bağlayın ve USB üzerinden bağlanın. Sıradan bir uygulama dosyası yalnızca uygulamayı yazar. Fabrika ve tam dosyalar için "Tam kurulum" gerekir. Gelişmiş modda bir adres, ek dosyalar, flash'ın silinmesi (yalnızca tam kurulum) ve daha hızlı yazma seçilebilir. iPhone/iPad bunu desteklemez.

### Uygulama içinde USB güncellemesi

Ağ düğümünüz Bluetooth yerine **USB/seri** üzerinden bağlıyken (nRF52 ya da RP2040), Firmware Güncelleme ekranı **USB dosya aktarımı** seçeneğini sunar. Uygulama cihazı güncelleme moduna yeniden başlatır, sonra **USB üzerinden güncelle** başlığını numaralı adımlar olarak gösterir: ilki, cihazı güncelleme moduna almak, zaten tamamlanmıştır ve **Sürücüyü seç** cihazın sürücüsünü ister; ardından uygulama `.uf2` dosyasını o sürücüye yazar. Masaüstünde bu adım **Firmware'i kaydet** yazar ve dosyayı bir dosya seçici üzerinden kaydeder. Bu seçenek yalnızca USB/seri bağlantıda görünür. Bluetooth üzerinden kullanılamaz ve ESP32 düğümlerinin uygulamada USB güncelleme yolu yoktur.

![Masaüstünün gösterdiği biçimde numaralı adımlar olarak USB üzerinden güncelleme](../../assets/screenshots/firmware_usb_steps.png)

Web uygulaması aynı güncellemeyi Web Serial üzerinden yapar: düğümü DFU moduna yeniden başlatır ve `.uf2` dosyasını tarayıcının kaydetme penceresi üzerinden kaydeder; orada düğümün DFU sürücüsünü seçin. Tarayıcının kaydetme penceresi yoksa dosya bunun yerine indirme olarak gelir ve güncelleme yalnızca dosyayı o sürücüye kopyaladığınızda biter. Web uygulamasının sunduğu tek güncelleme budur; Bluetooth güncellemeleri ve ESP32 düğümleri için Android ya da masaüstü uygulamasına ihtiyaç vardır ya da [Web Flasher](https://flasher.meshtastic.org) kullanılır. Sürüm listesi yalnızca firmware sunucusunun izin verdiği sitelerde indirilir; bu yüzden web uygulamasının kendi barındırdığınız bir kopyası yerel bir dosyadan güncellenir.

`.zip` olarak sunulan bir satıcı nRF önyükleyicisi (ör. RAK WisBlock RAK4631) sürücüye kopyalanamaz. Uygulamanın önyükleyici yükseltmesini kullanın ya da `.zip` dosyasını `adafruit-nrfutil` gibi seri bir DFU aracıyla yükleyin. `update-....uf2` olarak sunulan bir önyükleyici sürücüye kopyalanarak **yüklenebilir**; uygulamanın kendi önyükleyici yükseltmesi de bu yolla çalışır. Yalnızca seri yolun geçerli olduğu durumda uygulama bir ipucu gösterir.

### Fabrika silme ve önyükleyici yükseltmesi

**USB/seri** bağlantıda nRF52 ve RP2040 cihazlar bir güncellemenin parçası olarak silinebilir; bu, bu sayfada daha önce anlatılan **Güncellemede cihazı sil** seçeneğidir. nRF52 cihazları ayrıca, kart için yükseltilmiş bir önyükleyici yayınlandığında **Önyükleyiciyi yükselt** seçeneğini sunar. RP2040 cihazları Adafruit önyükleyici çalıştırmaz, bu yüzden bunu hiç görmez. Yükseltme, kartta adı geçen [Meshtastic nRF52 Önyükleyici](https://github.com/meshtastic/nRF52_Bootloader) sürümünü yükler.

Her ikisi de Android ve masaüstünde çalışır (masaüstünde cihazın sürücü klasörünü seçersiniz). iPhone/iPad'de bunlar yoktur — bir bilgisayarda [Web Flasher](https://flasher.meshtastic.org) kullanın.

Her ikisinden önce bir firmware sürümü seçin: cihaz silindikten ya da yeni önyükleyici yazıldıktan sonra firmware yeniden kurulduğu için uygulama, bir sürüm seçilene kadar ikisini de gizler.

USB silme ve önyükleyici yükseltmesi birbiri ardına iki dosya yazar; bu yüzden cihazın güncelleme sürücüsünü iki kez seçmeniz istenir: önce silme ya da önyükleyici görüntüsü için, sonra firmware için. Her geçiş kendi numaralı adımlarını gösterir. Silme, **Sürücüyü seç** öğesine dokunup sürücüyü seçer seçmez başlar; önyükleyici yükseltmesi önce yüklü ve en son sürümleri gösterir ve siz **Önyükleyiciyi yükle** öğesine dokunana kadar hiçbir şey yazılmaz. **Atla**, önyükleyici olmadan firmware'i yeniden yükler.

Uygulama, yazmadan önce seçtiğiniz sürücüde gerçekten cihazın güncelleme sürücüsü olduğunu ve kartı tanımlamak için `INFO_UF2.TXT` dosyasını okur.

Önyükleyici yükseltmesi için uygulama, yüklü önyükleyici sürümünü de `INFO_UF2.TXT` dosyasından okur ve hiçbir şey yazmadan önce bunu en son sürümün yanında gösterir. Çalışan firmware önyükleyicisini bildirmiyorsa, yüklü sürüm ancak cihaz güncelleme moduna yeniden başlatıldıktan sonra görünür. İkisi aynıysa önyükleyici olduğu gibi bırakılır: firmware'i yeniden yüklemek için **İleri** öğesine dokunun. Aksi halde önyükleyiciyi yazmak için **Önyükleyiciyi yükle**, onu değiştirmeden firmware'i yeniden yüklemek için **Atla** seçin.

![Hiçbir şey yazılmadan önce yüklü ve en son önyükleyici](../../assets/screenshots/firmware_bootloader_review.png)

nRF52'de uygulama, başlamadan önce cihazın hangi Bluetooth yığınını kullandığını bilmelidir; çünkü cihaz yeniden başlatılana kadar önyükleyiciyi okuyamaz. Yığını doğrulayamazsa silmeyi reddeder ve bunun yerine [Web Flasher](https://flasher.meshtastic.org) kullanmanızı söyler. Web Flasher'da yanlış Bluetooth yığınını seçmek, düğümü yalnızca bir donanım programlayıcısıyla kurtarılabilir hale getirebilir.

Sürücü okunabilir olduğunda bir nRF52 cihazının nasıl silineceği önyükleyicisine bağlıdır:

- **Yeni önyükleyiciler kendini siler.** `INFO_UF2.TXT` dosyasında fabrika silme desteğini bildiren bir önyükleyici (OTAFIX 2.4 ve sonrası) kart bağımsız tek bir silme dosyası alır. Önyükleyici ayarlarınızı, kanallarınızı, anahtarlarınızı ve kayıtlı düğüm listesini kendisi siler, yüklü firmware'i yerinde bırakır ve bir-iki saniye sonra firmware dosyası için bir güncelleme sürücüsü olarak geri gelir. Bu yolda yanlış yapılabilecek bir Bluetooth yığını seçimi yoktur.
- **Eski önyükleyiciler Bluetooth yığınına özel silme ister.** Bunlarda uygulama, cihazınızın Bluetooth yığınına uygun küçük bir silme programı yazar, sonra onu seri bağlantı noktası üzerinden başlatır. Sürücü beklenenden farklı bir yığın bildirirse uygulama tahmin etmek yerine reddeder.

Yolu, sürücünün bildirdiğine göre uygulama seçer; siz seçmezsiniz.

Bluetooth'ta olduğu gibi, **Önyükleyiciyi yükselt** hangi önyükleyicinin yükleneceğini (aşağıya bakın) ve geri konacak şeyi sorar: **kendi .uf2 dosyanız** ya da resmi sürüm; resmi sürüm yalnızca bir uyarıdan sonra siz seçtiğinizde yazılır.

### Bluetooth üzerinden önyükleyici sürümü ve yükseltmesi

Sürüm bilgisini bildiren bir nRF52 düğümü çalışırken bunu gösterir. Firmware ekranındaki cihaz kartı, her bağlantıda, en son sürümün yanında bir **Önyükleyici** satırı gösterir. 2.6.0'dan önceki her önyükleyici aynı değeri bildirir; bu yüzden bunlar **Önyükleyici: 2.6.0'dan eski** yazar. Sürüm bildirmeyen bir düğüm satır göstermez.

Aşağıdakilerin hepsi doğruysa ekran Bluetooth üzerinden **Önyükleyiciyi yükselt** seçeneğini sunar:

- düğüm Bluetooth üzerinden bağlıdır

Düğmeye dokunduktan sonra, yüklenecek **önyükleyiciyi** seçersiniz:

- **En son sürüm** (varsayılan). Cihazda zaten varsa hiçbir şey yazılmaz.
- **Başka sürüm**, daha eskileri de dahil, internetten okunan sürüm listesinden; indirme sağlama toplamına göre kontrol edilir.
- **Kendi önyükleyici dosyanız**: Bluetooth üzerinden `.zip`, USB üzerinden `.uf2`.

Son indirilen önyükleyici paketi uygulamada kalır: aynısı internet olmadan yeniden yüklenebilir ve son indirmedeki sürüm listesi kullanılabilir kalır. Özgün firmware yine internetten indirilir.

Güncelleme ekranında **Kayıtlı önyükleyiciler**, internet olmayan yerler için en fazla 5 modelin paketini (model başına bir sürüm) saklar. Kayıtlı bir paket otomatik kullanılır. Daha yeni bir sürüm çıktığında **Güncelle** kayıtlı modeller için onu indirir, **Değiştir** bir modeli başka biriyle değiştirir, **Sil** yer açar. Kendi firmware dosyanızı getirin.

Kaydederken **model ve sürümü** seçersiniz. Daha yeni bir sürüm çıktığında güncelleme ekranı, bunu tüm kayıtlı modeller için mi, yalnızca birinin için mi indireceğinizi ya da şimdi istemediğinizi sorar. **Elle önyükleyici** (ev yapımı bir nRF52 kartı ya da bilinen bir modeli olmayan kart) bir model ve sürüm seçmenize izin verir; bir kez indirip ya da kaydedip kendi firmware dosyanızla yükleyebilirsiniz. Bu durumda model adı kontrol edilmez: yanlış bir seçim cihazı kullanılmaz hale getirebilir.

**Kabloyla nRF** (Android ve masaüstü): Bağlı ya da listeden seçilmiş bir nRF52 cihazında güncelleme ekranı **Önyükleyiciyi güncelle** ve **Sil** (yalnızca silme ya da silip firmware'i yükleme) seçeneklerini sunar. Uygulama cihazı kendi başına güncelleme moduna yeniden başlatır (bağlı ya da bağlantı noktası listesinden seçilmiş); sürücü görünmezse RESET'e iki kez basın. Sonra sürücüyü seçin. Bluetooth üzerinden, bağlantısız seçilmiş bir cihaza da önyükleyici yüklenebilir (**Önyükleyiciyi güncelle**).

**nRF52 Bluetooth üzerinden silme (tüm sürümler).** **Sil** düğmesi Bluetooth üzerinden de çalışır; iPhone/iPad'de ve internet olmadan da. Uygulama kendi küçük programını gönderir; bu program nRF52840'ta ayarları, kanalları, anahtarları, düğüm listesini ve eşleştirmeleri siler, ardından firmware'i yükler ya da cihazı güncelleme modunda bırakır. Önyükleyiciye dokunulmaz; harici bellek silinmez. Herhangi bir silmeden önce (kabloyla da) uygulama bir kez daha sorar ve bir kutucuğu işaretlemeniz gerekir. Bir cihazda denenmedi.

Güncelleme: Bir sürücü yazımı sırasında yeniden başlayan cihaz artık hata olarak bildirilmez; önyükleyici güncellemesi sırasında USB'yi çıkarmamanız için bir ipucu gösterilir. Hava kalitesi: VOC ve NOx indeksleri.

Ekranda ayrıca 5 resmi firmware sürümü saha kullanımı için dişlinin altında kaydedilebilir; kabloyla yapılan işlemde uygulama önyükleyiciden sonra firmware'in yüklenmesini önerir.

Silme dosyaları, dişlinin altında önyükleyicilerle birlikte kaydedilir.

Ekranda tek bir **Önyükleyiciyi güncelle** düğmesi vardır; modeli ve sürümü elle seçmek bu düğmenin penceresinden açılır (Bluetooth üzerinden hemen). **Sil** kullanılamadığında soluk görünür.

Bluetooth üzerinden **Önyükleyiciyi güncelle** düğmesi, cihazı kendi başına güncelleme moduna yeniden başlatır (tüm sürümler).

Kayıtlı önyükleyiciler, güncelleme ekranının üst çubuğundaki **dişli** simgesinden açılır; bağlı herhangi bir cihazla (ESP32 de dahil) ya da cihazsız.

**Uyarı:** Yanlış, hasarlı ya da eski bir önyükleyici cihazı kalıcı olarak kullanılmaz hale getirebilir. Başka bir sürüm ya da kendi dosyanız "Riski anlıyorum" seçeneğini gerektirir. Uygulama, kendi dosyanızın kartınıza uyup uymadığını kontrol edemez.

Uygulama ayrıca önyükleyiciden sonra neyin yükleneceğini de sorar: **kendi OTA .zip dosyanız** ya da resmi sürüm. Resmi sürüm yalnızca siz seçtiğinizde ve diğer firmware'lerin (ör. MT_SW_FIRMWARE) bazı işlevlerini kaybedeceği uyarısından sonra yüklenir. Cihaz resmi sürümlerden daha yeni bir firmware çalıştırıyorsa yalnızca kendi dosyanız sunulur.

Başlamadan önce USB kablosunu çıkarın. Kablo takılıyken yeni önyükleyici Bluetooth üzerinden değil, bir güncelleme sürücüsü olarak görünür ve uygulama firmware'i gönderemez.

Uygulama yeni önyükleyiciyi Bluetooth üzerinden gönderir, sonra kendi dosyanızı ya da resmi sürümü yükler; çünkü önyükleyiciyi yazmak onu siler. Tüm yükseltme yaklaşık 10 dakika sürer. Sonrasında **Önyükleyici** satırı en son sürümü gösterir.

Yazmadan önce uygulama indirmeyi doğrular ve önyükleyicideki kart adını okur. Paket doğrulamayı geçemezse hiçbir şey yazılmaz. Bluetooth üzerinden yükseltme yalnızca Legacy DFU kullanan bir önyükleyicide çalışır. Başka her önyükleyicide güncelleme, hiçbir şey yazılmadan durur ve uygulama düğümü firmware'ine döndürmeye çalışır. Düğüm güncelleme modunda kalırsa bkz. [Güncelleme takıldı](#güncelleme-takıldı). Önyükleyici farklı bir kart adı ya da hiç ad bildirirse hiçbir şey yazılmaz ve düğüm firmware'ine yeniden başlar.

Önyükleyici yazıldıktan sonra Bluetooth üzerinden geri dönmeyen bir düğüm iki yoldan biriyle tamamlanabilir: güncelleme sürücüsünden USB ile firmware'i yükleyin ya da düğümün fişini çekip sıfırlayın ve **Bağlan** sekmesindeki **Firmware güncellemesini sürdür** seçeneğini kullanın.

### nRF52 önyükleyicisinin yaptıkları

Meshtastic nRF52 Önyükleyici'nin 2.6.0 ve sonrası sürümleri, güncelleme sürücüsü açıkken şunları yapar.

- **Yedekleme.** Sürücüdeki `CURRENT.UF2`, yüklü firmware'in bir kopyasıdır. Yedeklemek için bilgisayara kopyalayın ya da yeniden yüklemek için sürücüye geri kopyalayın.
- **Ekran.** Ekranı olan bir düğümde başlık BOOTLOADER, ERASE, WRONG FILE ya da NO FIRMWARE yazar ve bir ilerleme çubuğu kopyayı gösterir.
- **Hata raporu.** Bir hatadan sonra önyükleyici bunu bir kez kaydeder ve uygulama, bir USB güncellemesi sırasında sürücüyü ilk okuduğunda, `id`, `pc` ve `info` değerleriyle birlikte **Önyükleyici bir hata bildirdi:** mesajını gösterir.
- **Yanlış dosya.** Kartın alamayacağı bir firmware dosyası WRONG FILE olarak reddedilir.
- **Kesintiye uğrayan kopyalama.** Kopyalama sırasında kablo çekilirse düğümde firmware kalmaz. Kabloyu yeniden takın ve firmware'i bir kez daha kopyalayın.
- **Boşta.** 6 dakika güncelleme etkinliği olmazsa, firmware'i olan bir düğüm onu başlatır. Firmware'i olmayan bir düğüm beklemeye devam eder.
- **Tek düğmeli kartlar.** T1000-E ve MeshTracker X1'in sıfırlama düğmesi yoktur. Düğüm açılırken güncelleme moduna girmek için düğmeyi yaklaşık 3 saniye basılı tutun. Bir dosya kopyalamadan çıkmak için sürücüyü bilgisayardan çıkarın. Uygulamanın USB güncellemesi bir düğme gerektirmez.

### Diğer yükleme seçenekleri

Kurtarma için ya da hem OTA hem uygulama içi USB kullanılamadığında:
- [Meshtastic Web Flasher](https://flasher.meshtastic.org) kullanın
- Ya da bilgisayarda [Meshtastic CLI aracı](https://meshtastic.org/docs/getting-started/flashing-firmware)

## Sürüm kanalları

| Kanal | Açıklama |
|---------|-------------|
| Kararlı | Çoğu kullanıcı için önerilir; test edilmiş sürümler |
| Alfa | Önizleme sürümleri; hatalar içerebilir |
| Yerel dosya | İndirilen bir sürüm yerine, kendi seçtiğiniz bir firmware dosyasını yükleyin. Düğme **Yerel dosya seç** yazar ve uygulama yüklemeden önce dosya adını onaylamanızı ister |

## Güncelleme öncesi kontrol listesi

Güncellemeden önce:
- [ ] Pil yüzde 50'nin üzerinde olmalı, önerilir. Uygulama, güncellemeyi yalnızca düğüm yüzde 10 ya da daha az bildirdiğinde başlatmayı reddeder
- [ ] Güncellediğiniz yöntem üzerinden kararlı bir bağlantı: Bluetooth, Wi-Fi ya da USB
- [ ] Mevcut ayarlarınızı not edin (büyük sürüm değişikliklerinde sıfırlanabilirler)
- [ ] Kırıcı değişiklikler için sürüm notlarını kontrol edin
- [ ] Uyumluluk için, firmware güncellemelerinden önce ya da onlarla birlikte MT_SW uygulamasını da güncelleyin

## Güncelleme sonrası

Firmware yazıldıktan sonra uygulama güncellemeyi doğrular ve cihazın yeniden çevrimiçi olmasını bekler:

![Uygulama yeniden bağlanmasını beklerken cihazınızın yeniden başlatılması](../../assets/screenshots/firmware_verifying.png)

Güncelleme başarılı olduğunda:
- Düğüm kendiliğinden yeniden başlar
- Bluetooth bağlantısı yeniden kurulur
- Ayarlarınızın yerinde olduğunu kontrol edin
- Firmware Güncelleme ekranının üstündeki cihaz kartında yeni sürümü doğrulayın — düğümün ayrıntı sayfasında ve Bağlantılar ekranında da gösterilir

![Firmware güncellemesinin başarılı olması](../../assets/screenshots/firmware_success.png)

## Sorun giderme

### Güncelleme takıldı

Güncelleme donmuş görünüyorsa:
- Bir dakika bekleyin. Görüntüyü yazdıktan sonra uygulama, düğümün geri dönüp yeni sürümünü bildirmesi için **60 saniye** bekler; doğrulama adımındaki duraklama beklenen bir durumdur.
- Hâlâ takılı kalırsa düğümü kapatıp açın.
- Güncellemeyi yeniden deneyin.

**Doğrulama zaman aşımına uğradı. Cihaz zamanında yeniden bağlanmadı.** mesajı, görüntünün yazıldığını ama düğümün bu süre içinde geri dönmediğini gösterir. **Yeniden dene** hiçbir şey yazmadan düğümü yeniden bekler, **Bitti** ekrandan çıkar. Düğüm yine geri dönmezse kapatıp açın, sonra Firmware Güncelleme ekranını yeniden açın ve güncellemeyi tekrar çalıştırmadan önce cihaz kartındaki sürümü kontrol edin.

### Güncelleme tamamlanmadı

Bir güncelleme durduğunda ekran **Güncelleme tamamlanmadı** yazar ve sonraki adımı söyler. Tek açıklama teknik bir hataysa, güncellemenin bitmeden durduğunu söyler ve **Ayrıntılar** o hatayı gösterir. **Yeniden dene** düğümü yeniden kontrol eder; bir Bluetooth güncellemesi onu güncelleme modunda beklemede bırakmışsa, ekran bunun yerine kurtarma güncellemesini sunar.

![Firmware güncelleme hatası](../../assets/screenshots/firmware_error.png)

### Cihazınız güncelleme moduna girmedi

2.6.0'dan eski bir önyükleyiciye sahip bir nRF52 cihazı, bir Bluetooth güncellemesi onu güncelleme modunda beklemesini istediğinde genellikle doğrudan firmware'ine geri döner. Ekran bunu şu koşulların hepsi doğru olduğunda söyler: cihaz Bluetooth güncellemesinin yeniden başlatma isteğini aldı, hiçbir tarama onu güncelleme modunda bulamadı, önyükleyicisi 2.6.0'dan eski ya da bildirilmemiş ve uygulamanın o kart için daha yeni bir önyükleyicisi var. Önyükleyiciyi USB üzerinden güncelleyin, sonra Bluetooth güncellemesini yeniden deneyin: Android'de cihazı kabloyla uygulamaya bağlayın ve **Firmware Güncellemeleri** ekranında **Önyükleyiciyi yükselt** öğesine dokunun; bilgisayardan ise [nRF52 önyükleyicisini güncelleme](https://meshtastic.org/docs/getting-started/flashing-firmware/nrf52/update-nrf52-bootloader/) kılavuzunu izleyin; kılavuzdaki **Daha fazla bilgi** bağlantısı açılır. Önyükleyici zaten güncelse, cihazı telefonun Bluetooth ayarlarından unutun, yeniden eşleştirin ve tekrar deneyin: eski bir eşleştirme de cihazın güncelleme moduna girmesini engelleyebilir.

### Güncellemeden sonra cihaz açılmıyor

Bir Bluetooth güncellemesi yarıda kalırsa düğüm önyükleyici modunda beklemede kalabilir. Uygulama bağlı değilken **Bağlan** sekmesinde düğümün adını taşıyan bir **Güncellemeyi tamamla** kartı gösterilir. **Firmware güncellemesini sürdür** öğesine dokunun ve uygulamanın firmware'i yeniden yükleyebilmesi için düğümü yakında tutun; ya da güncelleme telefondan tamamlanamıyorsa kartı kapatın.

Uygulama Bluetooth güncellemesinin bitirilemediğini söylediyse, verdiği talimatı izleyin: düğümü USB ile bilgisayara bağlayın ve firmware'i güncelleme sürücüsüne kaydedin. Bilgisayardan `adafruit-nrfutil` gibi seri bir DFU aracı da çalışır. Stok bir nRF önyükleyici, kesintiye uğramış bir havadan güncellemeyi güvenilir biçimde tamamlayamaz.

Meshtastic nRF52 Önyükleyici 2.6.0 ve sonrasında, kesintiye uğramış bir Bluetooth güncellemesi baştan başlayabilir ve düğümün bekleyeceği yer gücüne bağlıdır:

- Pilde, Bluetooth güncellemesini bekler; böylece **Firmware güncellemesini sürdür** ona ulaşabilir.
- Bir bilgisayara takılıysa NO FIRMWARE gösterir ve Bluetooth üzerinden değil, güncelleme sürücüsü olarak görünür. Kartınızın firmware `.uf2` dosyasını sürücüye kopyalayın ya da [Web Flasher](https://flasher.meshtastic.org) kullanın. Bluetooth üzerinden devam etmek için fişini çekin. Uygulamanın USB güncellemesi burada başlayamaz.

Aksi halde düğümünüz açılmıyorsa:
1. Bir bilgisayara USB ile bağlamayı deneyin
2. Kurtarma/DFU modunda web flasher kullanın
3. Bilinen iyi bir firmware sürümünü yükleyin
4. Cihaza özgü kurtarma adımları için özgün projenin Discord'una bakın

### Uyumluluk uyarıları

Bağlandığınızda uygulama, düğümün firmware'ini iki eşiğe karşı karşılaştırır ve her birine farklı tepki verir:

| Firmware sürümü | Ne görürsünüz | Ne olur |
|---|---|---|
| **2.3.15**'in altında | **Firmware güncellemesi gerekli.** | Uygulama düğümle bağlantıyı keser. Bu kadar eski bir firmware ile çalışmaz. |
| **2.3.15** ile **2.5.14** arasında (2.5.14 dahil değil) | **Firmware güncellemesi gerekli** | Düğüm bağlı kalır, ancak firmware güncellenene kadar iletişim kutusu uygulamanın geri kalanını engeller. Yüklü, en düşük ve en son kararlı sürümleri gösterir. **Firmware'i güncelle** Firmware Güncelleme ekranını açar; **Bağlantıyı kes** düğümü düşürür. |
| **2.5.14** ya da daha yeni | Hiçbir şey | — |

Uygulamanın ayrıştıramadığı bir sürüm metni yok sayılır, eski kabul edilmez; bu sayede geçici bir okuma çalışan bir düğümün bağlantısını kesmez.

## İlgili konular

- [Bağlantılar](connections) — firmware güncellemesinden sonra yeniden bağlanma
- [Firmware yükleme rehberi](https://meshtastic.org/docs/getting-started/flashing-firmware) — meshtastic.org üzerinde tam firmware yükleme anlatımı
- [Desteklenen cihazlar](https://meshtastic.org/docs/hardware/devices) — cihaza göre firmware uyumluluğunu kontrol edin
- [SSS](https://meshtastic.org/docs/faq/) — meshtastic.org üzerinde sık sorulan sorular
