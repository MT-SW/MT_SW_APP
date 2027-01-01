---
title: Ayarlar — Cihaz ve Kullanıcı
parent: Kullanım Kılavuzu
nav_order: 7
last_updated: 2026-12-18
description: Configure your node hardware, LoRa presets, user profile, position sharing, power management, and security.
aliases:
  - settings
  - radio-config
  - user-config
  - lora
---

# Ayarlar — Cihaz ve Kullanıcı

Düğümünüzün kullanıcı kimliğini, bölgesini ve LoRa parametrelerini, konum ve güç davranışını, ağ ve Bluetooth bağlantısını ile güvenlik ayarlarını yapılandırın.

## Bu ekranlar nasıl çalışır

Buradaki her şey **Ayarlar** ekranındadır. **Kullanıcı**, **LoRa**, **Kanallar** ve **Güvenlik** doğrudan
**Yapılandırma** altında listelenir. **Cihaz**, **Konum**, **Güç**, **Ağ**, **Ekran** ve **Bluetooth**
bir seviye aşağıdadır, **Ayarlar → Cihaz yapılandırması** altında yer alır. **Ağ** yalnızca
Wi-Fi ya da Ethernet'li düğümlerde, **Bluetooth** ise yalnızca Bluetooth'lu düğümlerde görünür.

**Ayarları ara** alanı, **Ayarlar** ekranının üstünde, bir ayarı adıyla, açıklamasıyla
ya da **Atlama sınırı** için *ttl* gibi ilgili bir terimle bulur. Bir sonuca
dokunmak, ayarın bulunduğu ekranı açar, ayara kaydırır ve bir süre vurgular. Uzak
bir düğümü yönetirken sonuçlarda bu telefonun kendi uygulama ayarları yer almaz.

Hiçbir düğüm bağlı değilken ekranlar yine açılır ve kendi düğümünüzden en son
okunan ayarları, *Bu ayarları değiştirmek için bir cihaza bağlanın.* satırının
altında gösterir. Bir düğüm bağlanana kadar denetimler devre dışıdır.

Ayarlar standart tercih denetimlerini kullanır — açılır listeler, anahtarlar ve kaydırıcılar:

| Denetim | Ekran görüntüsü |
|---------|------------|
| Açılır liste | ![Genişletilmiş seçenek listesi gösteren açılır ayar](../../assets/screenshots/settings_dropdown.png) |
| Anahtar | ![Açık konumdaki anahtar ayarı](../../assets/screenshots/settings_switch.png) |
| Kaydırıcı | ![Geçerli sayısal değeri gösteren kaydırıcı ayarı](../../assets/screenshots/settings_slider.png) |

## Kullanıcı ayarları

### Kullanıcı profili

**Ayarlar → Kullanıcı** üzerinde. Ekran ayrıca salt okunur **Düğüm kimliği** ve **Donanım modeli** bilgilerini gösterir.

| Ayar | Açıklama | Varsayılan |
|---------|-------------|---------|
| Lisanslı amatör radyo (Ham) | Amatör radyo lisansınız varsa açın. Açmak bir onay penceresinin arkasında bekletilir, çünkü lisanslı mod kanal şifreleme anahtarlarını kaldırır ve tüm trafiği şifresiz gönderir. Paket imzalayan firmware'de özet, imzalı NodeInfo'nun çağrı işaretinizi düğüm anahtarınıza bağladığını, ama lisansa sahip olduğunuzu kanıtlamadığını ekler; imzalama değişiklikleri algılar, ama trafiği özel yapmaz ve tekrar saldırısını durdurmaz. Kendi düğümünüzde **Uzun ad** alanının adını **Çağrı işareti** olarak değiştirir (en fazla 7 karakter) ve çağrı işaretine eklenen, isteğe bağlı ayrı bir **Uzun ad** alanı ekler. Uzaktan yönetimde alan **Uzun ad** olarak kalır | Kapalı |
| Uzun ad | Düğümünüzün yayınladığı ad. Firmware 2.8 ya da daha yenisinde 24 bayt, daha eski firmware'de 39 bayt. Başka bir düğümü yalnızca bu cihazda yeniden adlandırmak için bkz. [Görünen adlar](nodes#görünen-adlar) | Firmware tarafından ayarlanır |
| Kısa ad | En fazla dört karakter | Firmware tarafından ayarlanır |
| Durum mesajı | Diğer düğümlerin yanınızda gösterdiği kısa, herkese açık serbest metin durumu; en fazla 80 bayt, alandaki **✕** ile temizlenir. Düğüm, siz değiştirdiğinizde ve sonra her 12 saatte bir bunu ağa yayınlar. Firmware 2.7.20 ya da daha yeni gerektirir; daha eski sürümlerde yoktur | Boş |
| Mesaj alınamaz | Düğümü izlenmeyen ya da altyapı olarak işaretler; kimsenin mesaj göndermeye çalışmaması gereken bir düğüm. Bu uygulama, düğüm listesinde bunu bir simgeyle gösterir. Değiştirmek için firmware 2.6.9 ya da daha yeni gerekir | Kapalı |

### Değişikliklerin uygulanması

Bir şeyi değiştirir değiştirmez alt bilgi alanı görünür. **Vazgeç** değişikliği atar; diğer düğme onu düğüme yazar. Firmware'in yeniden başlatmayla uyguladığı ekranlarda (Konum, Ağ, Bluetooth, Güvenlik ve çoğu modül ekranı) **Kaydet ve yeniden başlat** yazar; diğer her yerde **Kaydet** yazar.

Durum mesajı aynı **Kaydet** ile kaydedilir, ama düğümü asla yeniden başlatmaz
— ve bu ekranın geri kalanı gibi, yönettiğiniz bir uzak düğümde de düzenlenebilir.
Kendi düğümünüz bağlıyken bir kısayol vardır: [düğüm listesinde](nodes.md)
düğümünüze dokunup basılı tutun ve **Durumu güncelle** seçin. Eski firmware'de
ve bağlı olmayan düğümde kısayol yoktur — alanın kendisi hâlâ giriş yoludur.

## Cihaz yapılandırması

**Ayarlar → Cihaz yapılandırması → Cihaz** üzerinde. Bu ayarlar düğümün ağdaki rolünü ve yerel donanım davranışını belirler.

| Ayar | Açıklama | Varsayılan |
|---------|-------------|---------|
| Düğme GPIO / Buzzer GPIO | Gelişmiş: kullanıcı düğmesinin ve PWM buzzer'ın bağlı olduğu pinler | 0 (kart varsayılanı) |
| Cihaz rolü | Düğüm davranışı: **Client**, **Client Mute**, **Client Hidden**, **Client Base**, **Router**, **Router Late**, **Tracker**, **Sensor**, **TAK**, **TAK Tracker** ya da **Lost and Found**. Seçili rolün açıklaması alanın altında görünür. **Router** ya da **Router Late** seçmek, **Kabul et** etkinleşmeden önce cihaz rolü rehberini okuduğunuzu onaylamanız gereken bir pencere açar | Client |
| LED kalp atışını kapat | Yanıp sönen durum LED'ini denetler. Etiketine rağmen anahtar, LED yanıp söndüğünde açıktır | Açık (LED yanıp söner) |
| Çift dokunuşu düğme olarak kullan | Desteklenen bir ivmeölçerdeki çift dokunuşu düğmeye basma sayar | Kapalı |
| Düğüm bilgisi yayın aralığı | Düğümün kendini ne sıklıkla yeniden duyurduğu. Sabit aralıkların açılır listesi: **Ayarlanmadı**, ardından 3 ila 72 saat | 3 saat |
| Yeniden yayın modu | Düğümün hangi paketleri ilettiği: **All**, **All Skip Decoding**, **Local Only**, **Known Only**, **None** ya da **Core Portnums Only**. Seçili modun açıklaması alanın altında görünür. **None** Router rolleriyle kullanılamaz | All |
| Saat dilimi | Düğümün ekranında ve günlüğünde tarihler için POSIX saat dilimi metni. **Bu cihazın saat dilimini kullan** alanı, uygulamayı çalıştıran telefon ya da bilgisayardan doldurur; **✕** ise temizler | Boş |
| Üç kez tıklamada ad hoc ping | Kullanıcı düğmesine üç kez tıklandığında birincil kanalda bir konum gönderir | Açık |

## LoRa yapılandırması

**Ayarlar → LoRa** üzerinde. Bu ayarlar düğümün nerede ve nasıl ileteceğini belirler. Bölge, önayar ve elle modem ayarları **Seçenekler** kartında yer alır. Geri kalanlar **Gelişmiş** kartındadır.

> ⚠️ **Önemli:** Doğru bölge olmadan çalışmak yerel radyo düzenlemelerini ihlal edebilir. Ayrıntılar için meshtastic.org üzerindeki [bölge yapılandırma rehberine](https://meshtastic.org/docs/getting-started/initial-config) bakın.

| Ayar | Açıklama | Varsayılan |
|---------|-------------|---------|
| Bant genişliği (kHz) | Yalnızca elle modda: kanal bant genişliği kHz cinsinden doğrudan yazılır. 2,4 GHz bölgesinde uygulama bunun yerine düğümünüzün desteklediği bant genişliklerinin bir listesini sunar; listenin başında **Varsayılan (812,5 kHz)** bulunur. Bu listede olmayan kayıtlı bir değer *Desteklenmiyor* olarak görünür ve siz desteklenen bir değer seçene kadar kaydetmeyi engeller | Önayardan |
| Kodlama oranı | Yalnızca elle modda: 5 ile 8 arası; 4/n'nin paydası. Daha fazla yedeklilik daha çok hava süresi harcar | Önayardan |
| Kodlama oranı geçersiz kılma | Yalnızca önayar modunda, firmware 2.7.18 ya da daha yeni: önayarın bant genişliğini ve yayılma faktörünü koruyarak daha fazla hata düzeltmesi için kodlama oranını yükseltir. Yalnızca önayarınkinden yüksek oranlar sunulur; zaten 4/8 olan bir önayarda hiç seçenek yoktur. Aynı önayardaki düğümler yine birbirini duyar, ama her paket havada daha uzun sürer ve görev döngüsünden daha fazla yer kaplar. Geçersiz kılmayı zaten karşılayan bir önayara geçmek onu önayar varsayılanına sıfırlar | Önayar varsayılanı |
| Frekans geçersiz kılma | Hesaplanan çalışma frekansını doğrudan MHz cinsinden geçersiz kılar. Hesaplanan değeri kaydırmaz. 0 iken alan, yanında **Otomatik** ile birlikte hesaplanan frekansı gösterir | 0 (hesaplananı kullan) |
| Frekans yuvası | Bölgenin bandı içinde hangi yuvanın kullanılacağı. 0'da bölge yuvayı seçer, genellikle birincil kanal adından, ve alan bu yuvayı yanında **Otomatik** ile gösterir | 0 (otomatik) |
| Atlama sınırı | Bir mesajın iletilmeyi durdurmadan önce kaç kez tekrarlanabileceği, 0 ila 7 | 3 |
| MQTT'yi yok say | Havadan değil MQTT üzerinden gelen paketleri düşürür. Görev döngüsü sınırı olan bir bölge ayarladığınızda firmware bunu sizin yerinize açar — AB bantları, Tayland ve Ukrayna 433 | Kapalı, görev döngüsü sınırlı bir bölge ayarlayana kadar |
| MQTT'ye izin ver | Ağ geçitlerinin paketlerinizi MQTT'ye iletmesine izin verir | Kapalı |
| Görev döngüsünü geçersiz kıl | Bölgenin görev döngüsü sınırını yok sayar. Çoğu bölgede yasaktır; yalnızca lisansınızın izin verdiği yerlerde açın | Kapalı |
| PA fanı devre dışı | Güç amplifikatörü fanını kapatır. Yalnızca fanı olan donanımda görünür | Kapalı |
| Önayarlar | Hız ve menzil dengesi, **Uzun Menzil - Hızlı** gibi tam adlarıyla listelenir. Bkz. [Modem önayarları](#modem-önayarları) | Long Fast. Firmware 2.8 ya da daha yeni bir düğüm ilk kez Amerika Birleşik Devletleri bölgesine ayarlandığında uygulama Long Turbo seçer |
| Bölge | Frekans bantları için düzenleyici bölge. İletmeden önce bunu ayarlamanız gerekir. Firmware 2.8 ya da daha yenisinde ilk ayarlanan bölge düğümün kimlik anahtarını da oluşturur ve ona yeni bir düğüm numarası verir | Ayarlanmadı (yapılandırılmalı) |
| RX yükseltilmiş kazanç | SX126x radyolarında ekstra alım kazancı; biraz akım harcar | Açık |
| Yayılma faktörü | Yalnızca elle modda: 5 ile 12 arası. Yükseldikçe daha uzağa yayılır ama daha yavaştır. SX127x (RF95) radyolarda firmware 5 ya da 6'yı kabul etmez ve bunların yerine 11 kullanır | Önayardan |
| İletim etkin | Bunu kapatmak düğümü yalnızca alıcı yapar | Açık |
| İletim gücü | dBm cinsinden. 0, bölge için yasal en yüksek gücü kullanır; çoğu düğüm için uygundur | 0 (bölge maksimumu) |
| Şeffaf mod | Düğümü, meshtasticd gibi başka bir program için ham bir LoRa modemine çevirir. Açmadan önce uygulama onay ister, çünkü açıkken mesajlaşma, konumlar, düğüm güncellemeleri ve uzaktan yönetim uygulamadan çalışmaz. Bunu yalnızca bağlı olduğunuz düğümde değiştirebilirsiniz; bunu açık tutan uzak bir düğüm salt okunur gösterilir, çünkü uzaktan yönetim şeffaf moddaki bir düğüme ulaşamaz. Bunu desteklemeyen firmware ayarı yok sayar ve kayıt bunu söyler. Bkz. [Şeffaf mod](connections#şeffaf-mod) | Kapalı |
| Önayar kullan | Kapatırsanız **Yayılma faktörü**, **Kodlama oranı** ve **Bant genişliği** modem önayarından alınmak yerine elle ayarlanır | Açık |

Önayar listesi de bölgenizin yasal olarak izin verdiklerine göre süzülür; bu yüzden bir bölgede izinli bir
önayar başka bir bölgede görünmez. Bu nedenle bölge değiştirmek mevcut önayarınızı yasadışı hale getirebilir
— uygulama bunu sizin yerinize onarır ve kullanılamaz bir ayarı bırakmak yerine bölgenin kendi varsayılanına
geçer. Bölge listesi de firmware'inizin desteklediklerine göre süzülür; bu yüzden 2.8'de eklenen
bölgeler yalnızca 2.8 ya da daha yeni sürümde görünür, düğümde zaten ayarlı olan bölgeyle birlikte.

Bazı bölgeler yalnızca lisanslı operatörlerin kullanabileceği önayarlara sahip amatör radyo tahsisleridir. Firmware 2.8 ya da daha yenisinde uygulama bu bölgeleri bilir ve yapılandırdığınız düğüm için **Lisanslı amatör radyo (Ham)** açılana kadar tüm **Önayarlar** listesini gri gösterir; alanın altındaki metin bunun neden gri olduğunu söyler.

### Modem önayarları

Lite, Narrow, Medium Turbo ve Tiny önayarları firmware 2.8 ya da daha yeni gerektirir — uygulama bunları eski düğümlerde gizler.

Bu tablo kısa adları kullanır. **Önayarlar** açılır listesi her birini tam olarak yazar, örneğin **Long Range - Fast**, **Short Range - Turbo** ve **Lite - Slow**.

**SNR sınırı** değerleri bilerek negatiftir. LoRa, gürültü tabanının *altındaki* sinyalleri çözebilir; bu yüzden daha negatif bir sınır, önayarın daha zayıf, daha gürültülü bir sinyale dayanması (daha fazla menzil) demektir. Tam açıklama için bkz. [Sinyal ölçer nasıl çalışır](signal-meter).

| Önayar | Menzil | Hız | SNR sınırı | En iyi kullanım |
|--------|-------|-------|-----------|----------|
| Short Turbo | ~1 km | 21,9 kbps | −7,5 dB | Görüş hattı olan yoğun kentsel alan; veri yoğun uygulamalar |
| Short Fast | ~3 km | 10,9 kbps | −7,5 dB | Kentsel mahalleler; birkaç blok içindeki binalar |
| Short Slow | ~5 km | 6,25 kbps | −10 dB | Banliyö kısa menzili; orta yoğunlukta binalar |
| Medium Fast | ~5 km | 3,52 kbps | −12,5 dB | Banliyö alanları; orta yoğunlukta binalar |
| Medium Slow | ~8 km | 1,95 kbps | −15 dB | Banliyö/kırsal; daha yavaş hızla orta menzil |
| Long Turbo | ~10 km | 1,34 kbps | −17,5 dB | Long Fast ile benzer menzil, ama 500 kHz bant genişliğiyle; daha hızlı aktarım |
| Long Fast | ~10 km | 1,1 kbps | −17,5 dB | **Genel kullanım (varsayılan)** — dengeli menzil ve hız |
| Long Moderate | ~20 km | 0,34 kbps | −17,5 dB | Bazı arazili kırsal alan; ara sıra kullanım |
| Lite Fast | ~5 km | 1,76 kbps | −12,5 dB | AB 866 MHz SRD bandı (125 kHz BW); Medium Fast ile karşılaştırılabilir |
| Lite Slow | ~10 km | 0,98 kbps | −15 dB | AB 866 MHz SRD bandı (125 kHz BW); Long Fast ile karşılaştırılabilir |
| Narrow Fast | ~5 km | 2,28 kbps | −7,5 dB | AB 868 MHz bandı (62,5 kHz BW); diğer cihazlarla girişimi önler |
| Narrow Slow | ~10 km | 1,30 kbps | −10 dB | AB 868 MHz bandı (62,5 kHz BW); Long Fast ile karşılaştırılabilir |
| Medium Turbo | ~5 km | 7,0 kbps | −12,5 dB | Medium Fast gibi ama 500 kHz bant genişliğiyle; her bölgede yasal değil. Firmware 2.8 ya da daha yeni gerektirir |
| Tiny Fast | ~10 km | 0,68 kbps | −7,5 dB | İşgal edilen bant genişliğini sınırlayan amatör bantlar; bu önayarlar 15,6 kHz kullanır. Firmware 2.8 ya da daha yeni, bir SX126x ya da SX127x radyo ve ±5 ppm ya da daha iyi bir TCXO gerektirir |
| Tiny Slow | ~20 km | 0,33 kbps | −10 dB | Tiny Fast ile aynı bant kısıtlamaları, daha uzun menzil. Aynı firmware, düğüm ve TCXO gereksinimleri |
| Long Slow | ~30 km | 0,18 kbps | −20 dB | Kullanımdan kaldırıldı. Hâlâ seçilebilir, ama gelecekteki bir firmware sürümünde kaldırılabilir |
| Very Long Slow | ~40+ km | 0,09 kbps | −20 dB | Kullanımdan kaldırıldı. Firmware 2.6.5 ve daha yeni artık desteklemiyor |

#### Modem önayarı seçme

Modem önayarı, **menzil** ile **veri hızı** arasındaki temel dengeyi kontrol eder:

- **Daha yavaş önayarlar** daha fazla yayılma kullanır; bu da sinyallerin daha zayıf sinyal seviyelerinde çözülebilmesi demektir (daha düşük SNR sınırı). Bu daha uzun menzil ama saniyede daha az bayt demektir.
- **Daha hızlı önayarlar** her iletimde daha fazla veri taşır ama çözmek için daha güçlü bir sinyal gerektirir.

**Pratik yönlendirme:**

- **Kentsel ağ (çok düğüm, kısa mesafeler):** **Long Fast** (varsayılan) ya da **Short Fast** kullanın. Daha yüksek hız, birçok düğüm kanalı paylaştığında daha az hava süresi tıkanıklığı demektir.
- **Kırsal/seyrek ağ (az düğüm, uzun mesafeler):** **Long Moderate** kullanın. Düğümler uzak olduğunda menzil hızdan daha önemlidir.
- **AB 866/868 MHz düzenleyici uyumluluğu:** **Lite Fast**, **Lite Slow**, **Narrow Fast** ya da **Narrow Slow** kullanın — bunlar daha dar bant genişlikleriyle AB SRD/868 MHz bantları için optimize edilmiştir.
- **Sabit altyapı bağlantıları:** İyi antenli ve görüş hattı olan özel noktadan noktaya bağlantılar için **Short Turbo** ya da **Long Turbo** kullanın.
- **Karışık ortamlar:** **Long Fast** ile kalın — topluluğun varsayılanıdır ve alanınızdaki diğerleriyle uyumluluğu sağlar.

Aynı kanaldaki tüm düğümler aynı modem önayarını kullanmalıdır. Uyumsuz önayarlı düğümler aynı frekansı ve şifreleme anahtarını paylaşsalar bile birbirleriyle iletişim kuramaz.

[Modem önayarları](#modem-önayarları) tablosundaki menzil tahminleri düz arazi ve mütevazı antenler varsayar. Yükseklik avantajı (tepe, çatı) etkin menzili büyük ölçüde artırır. Yüksekte yerleştirilmiş, Long Fast kullanan iyi bir Yönlendirici, yerde duran ve Long Slow kullanan bir düğümden genellikle daha iyi performans gösterir.

## Ekran yapılandırması

**Ayarlar → Cihaz yapılandırması → Ekran** üzerinde. Bunlar uygulamanın değil, **düğümün kendi ekranını** denetler.

| Ayar | Açıklama | Varsayılan |
|---------|-------------|---------|
| 12 saat saat | Düğümün saatini 24 saat yerine 12 saatlik gösterir | Kapalı |
| Her zaman kuzeyi göster | Yalnızca firmware 2.7.1'den eski bir düğümde ya da ayar hâlâ açıksa gösterilir. Firmware 2.7.1 ve daha yeniler bunu yok sayar: pusula stili düğümde, **Pusula** menüsünde seçilir | Kapalı |
| Kalın başlık | Ekranın başlık metnini kalın çizer | Kapalı |
| Karusel aralığı | Düğümün kendiliğinden bir sonraki ekrana ne sıklıkta geçtiği: **Ayarlanmadı** (asla) ya da 15 saniye ile 15 dakika arası | Ayarlanmadı |
| Pusula yönelimi | Pusula gülünün döndürme ofseti: **0°**, **90°**, **180°** ya da **270°**, her birinin bir **Ters** varyantı ile | 0° |
| Ekran modu | Ekran düzeni: **Varsayılan 128x64 ekran düzeni**, **2 renkli ekranlar için optimize**, **2 renkli ekranlar için ters üst çubuk** ya da **TFT Tam Renkli Ekranlar** | Varsayılan, ya da renkli ekranlı düğümlerde renkli |
| Ekran birimleri | Düğümün ekranında **Metrik** ya da **İngiliz** birimleri | Metrik |
| Ekranı çevir | Ters montaj için ekranı çevirir | Kapalı |
| Uzun düğüm adları | Ekranda kısa ad yerine tam düğüm adlarını gösterir. Firmware 2.7.13 ve daha yenilerinde gösterilir | Kapalı |
| Mesaj balonları | Düğümün ekranındaki mesajları balon olarak çizer. Firmware 2.7.19 ve daha yenilerinde gösterilir | 200 piksel ya da daha büyük renkli ekranda açık, değilse kapalı |
| OLED türü | Otomatik OLED algılamasının yerine geçer: **Otomatik algıla**, **SSD1306**, **SH1106**, **SH1107**, **SH1107 128x128** ya da **SH1107 Döndürülmüş** | Otomatik algıla |
| Ekran açık kalma süresi | Bir düğme basıldıktan ya da bir mesaj alındıktan sonra ekranın ne kadar açık kalacağı: 15 saniye ile 1 saat arası ya da **Her zaman açık** | 10 dakika |
| Dokunma ya da hareketle ekranı uyandır | Düğüm dokunulduğunda ya da hareket ettirildiğinde ekranı açar. Bir ivmeölçer gerekir | Kapalı |

## Konum yapılandırması

**Ayarlar → Cihaz yapılandırması → Konum** üzerinde. Bu ayarlar düğümün konumunun nereden geldiğini ve ne sıklıkla paylaşıldığını belirler.

| Ayar | Açıklama | Varsayılan |
|---------|-------------|---------|
| Yayın aralığı | Düğümün konumunu yayınlamadan gidebileceği en uzun süre: **Ayarlanmadı** ya da 1 dakika ile 72 saat arası | 1 saat |
| Sabit konum | Canlı GPS konumu yerine elle girilen **Enlem**, **Boylam** ve **Yükseklik** değerlerini yayınlar. **Bu cihazın konumundan ayarla** alanları, uygulamayı çalıştıran telefon ya da tarayıcıdan doldurur. Android’de uygulamanın kesin konum erişimi yoksa önce izin ister; kesin veya yaklaşık konumu siz seçersiniz. Sabit konumu bulunduğunuz yerden ayarlayan düğme artık bilgisayarda da çalışıyor. | Kapalı |
| GPS etkinleştirme GPIO / GPS alım GPIO / GPS iletim GPIO | Gelişmiş: eklenti bir GPS modülünün bağlı olduğu pinler. Kartın üreticisi GPS'i bağladığında gizlenir; bir pin zaten bir değer taşımıyorsa | 0 |
| GPS modu | **Etkin**, **Devre dışı** ya da **Mevcut değil**. **Sabit konum** açıkken gizlenir | Donanıma bağlı |
| Minimum mesafe | Metre cinsinden. **Akıllı konum** açıkken, bir yayının dikkate alınması için ne kadar hareket etmeniz gerektiği | 100 m |
| Minimum aralık | **Akıllı konum** açıkken, mesafe karşılandıktan sonra yayınlar arasındaki en kısa süre | 5 dakika |
| Konum bayrakları | Bir konumla birlikte hangi alanların gideceğini seçen onay kutuları grubu: yükseklik, referansı ve hassasiyeti, görünen uydu sayısı ve zaman damgası gibi | **Yükseklik**, **Yükseklik deniz seviyesinden**, **Araç hızı**, **Araç yönü**, **DOP**, **Uydu sayısı** |
| Akıllı konum | Yalnızca saate göre değil, harekete göre yayın yapar | Açık |
| Güncelleme aralığı | Düğümün GPS'inden ne sıklıkla konum sinyali istediği. **Sabit konum** açıkken gizlenir | 2 dakika |

## Güç yapılandırması

**Ayarlar → Cihaz yapılandırması → Güç** üzerinde. Bu ayarlar pil ömrü ile erişilebilirlik arasında denge kurar.

| Ayar | Açıklama | Varsayılan |
|---------|-------------|---------|
| ADC çarpanı geçersiz kılma | Pil gerilimi okumaları için elle düzeltme açar | Kapalı |
| ADC geçersiz kılma | Düzeltme katsayısının kendisi; yalnızca geçersiz kılma açıkken gösterilir | — |
| Pil INA_2XX I2C adresi | Takılıysa harici bir INA serisi güç sensörünün adresi | 0 |
| Minimum uyanık kalma süresi | Uyandırıldıktan sonra düğümün uyanık kalacağı en kısa süre | 10 saniye |
| Güç tasarrufu | Mümkün olduğunca uyur. Tracker ve Sensor rollerinde LoRa radyosunu da kapatır. Uygulamayla kullandığınız ya da kullanıcı düğmesi olmayan bir düğüm için uygun değildir | Kapalı |
| Güç kesintisinde kapat | Harici güç çekildikten sonra düğümün kapanmadan önce ne kadar bekleyeceği. **Ayarlanmadı** bunu devre dışı bırakır ve 30 saniyenin altındaki değerler 30'a yükseltilir | Ayarlanmadı |
| Süper derin uyku süresi | En derin uyku durumunun ne kadar süreceği | — |
| Bluetooth bekleme süresi | Uyumadan önce bir telefonun bağlanmasını ne kadar bekleyeceği | 1 dakika |

## Ağ yapılandırması

Wi-Fi ya da Ethernet'li düğümlerde **Ayarlar → Cihaz yapılandırması → Ağ** üzerinde. Düğüm bir ağdayken,
en üstteki **Mevcut bağlantılar:** kartı, **Wi-Fi IP:** ya da **Ethernet IP:** adresini gösterir.

> ⚠️ **Uyarı:** **WiFi etkin** ya da **Ethernet etkin** seçeneğini açmak, telefonunuz ile düğüm arasındaki Bluetooth bağlantısını sonlandırır. Bunun ardından [Bağlantılar](connections) ekranından ağ üzerinden yeniden bağlanın ya da Wi-Fi'yi düğümün kendi ekranından ya da USB üzerinden yeniden kapatın. Bu ekranı kaydetmek de düğümü her zaman yeniden başlatır.

| Ayar | Açıklama | Varsayılan |
|---------|-------------|---------|
| Adres modu | **DHCP**, ya da ardından gelen dört adres alanıyla **Sabit** | DHCP |
| Ethernet etkin | Kablolu bağlantı kullanır. Yalnızca Ethernet'li donanımda gösterilir | Kapalı |
| IP / Ağ geçidi / Alt ağ / DNS | Sabit adres; yalnızca **Adres modu** **Sabit** iken gösterilir | — |
| NTP sunucusu | Zaman senkronizasyon sunucusu | `meshtastic.pool.ntp.org` |
| Parola | Ağ parolası. Yalnızca **WiFi etkin** açıldığında görünür | — |
| Rsyslog sunucusu | Uzak günlük kayıt sunucusu | — |
| SSID | Bağlanılacak ağ adı. Yalnızca **WiFi etkin** açıldığında görünür. **Listeden bir Wi-Fi ağı seç** telefonun ya da bilgisayarın çevresindeki 2,4 GHz ağlarını gösterir (geçerli ağ en üstte, kilit simgesi parolalı ağları işaretler). Parolalı bir ağ seçtikten sonra ayrı bir pencere parolayı ister ve **Bağlan**'a bastıktan sonra cihaz ağı ve parolayı hemen alır ve ona katılır (**Gönder** gibi); parolasız bir ağ hemen bağlanır. Uygulama telefonun kayıtlı parolalarını asla okumaz. **Wi-Fi QR kodu tara** standart bir Wi-Fi QR kodundan bunu ve **Parola** alanını doldurur; Android'de bu ekran açıkken telefonu bir Wi-Fi NFC etiketine tutmak da aynı şekilde doldurur ve NFC kapalıysa uygulama sistem ayarlarını açmayı önerir | — |
| UDP yayını | Mesh trafiğini yerel ağ üzerinden diğer düğümlerle paylaşır | Kapalı |
| WiFi etkin | Düğümü Wi-Fi'ye bağlar | Kapalı |

![Girilmiş sabit bir IPv4 adresiyle Ağ yapılandırması](../../assets/screenshots/settings_ipv4_field.png)

## Bluetooth yapılandırması

Bluetooth'lu düğümlerde **Ayarlar → Cihaz yapılandırması → Bluetooth** üzerinde.

| Ayar | Açıklama | Varsayılan |
|---------|-------------|---------|
| Bluetooth etkin | Düğümün Bluetooth'unu açar ya da kapatır | Açık, renkli ekranlı bazı düğümler hariç |
| Sabit PIN | **Sabit PIN** ile kullanılan eşleştirme PIN kodu. 100000 ile 999999 arasında altı haneli olmalıdır, bu yüzden baştaki sıfıra izin verilmez. PIN'i geçersiz hale getirecek şekilde düzenlediğinizde ya da **Eşleştirme modu** **Sabit PIN** iken ve PIN geçersizken alan kırmızıya döner ve **Kaydet** devre dışı kalır | 123456 |
| Eşleştirme modu | **Rastgele PIN**, **Sabit PIN** ya da **PIN yok (Kendiliğinden)** | Ekranı olan düğümlerde **Rastgele PIN**, ekranı olmayanlarda **Sabit PIN** |

## Güvenlik yapılandırması

**Ayarlar → Güvenlik** üzerinde. Ekran kartlara ayrılmıştır: **Paket özgünlüğü**, **Doğrudan mesaj anahtarı** (düğümünüzün anahtar çifti), **Yönetici anahtarları**, **Günlükler** ve **Yönetim**.

| Ayar | Açıklama | Varsayılan |
|---------|-------------|---------|
| Yönetici anahtarı | Bu düğümü uzaktan yönetmeye izin verilen açık anahtarlar, en fazla üç | Yok |
| Yedek anahtarlar | Düğümün anahtarlarının şifreli bir yedeğini bu telefona kaydeder. Yalnızca kendi düğümünüz için ve masaüstü uygulamada değil | — |
| Hata ayıklama günlükleri | Seri port üzerinden canlı hata ayıklama günlüğü çıkarır; Bluetooth üzerinden konumu gizlenmiş düğüm günlüklerini görüntüler ve dışa aktarır | Kapalı |
| Anahtar yedeğini sil | Kayıtlı anahtar yedeğini bu telefondan kaldırır | — |
| Yönetilen cihaz | Yalnızca kanalları değil, tüm Yapılandırma listesini kilitler — düğümdeki her ayar salt okunur olur ve yalnızca bir yönetici bir şey değiştirebilir. Yalnızca bir **Yönetici anahtarı** 32 baytlık bir anahtar tutuyorsa seçilebilir ve 32 baytlık yönetici anahtarı kalmadan kaydetmek bunu kapatır. Uygulama yalnızca uzunluğu denetler, bu yüzden bunu açmadan önce bir yönetici cihazın eşleşen özel anahtarı tuttuğunu doğrulayın. Tüm yönetici anahtarları kaybolursa tek kurtarma yolu [Web Flasher](https://flasher.meshtastic.org) ile düğümü silmektir | Kapalı |
| Özel anahtar | Düğümünüzün özel anahtarı (dikkatle kullanın). Başka bir düğümü uzaktan yönetirken, firmware onu göndermediği için gizlenmiş görünür | Düğüm tarafından üretilir |
| Koruma düzeyi | İmzasız paketlerin nasıl ele alındığı: **Katı — Kimlik doğrulama gerekli**, **Dengeli — Kimliği doğrulanmış tercih edilir** ya da **Uyumlu — İmzasız kabul edilir**. Paket imzalamayı destekleyen bir firmware gerektirir; **Katı** onay ister | Uyumlu |
| Açık anahtar | Düğümünüzün açık anahtarı (salt okunur) | Özel anahtardan türetilir |
| Özel anahtarı yeniden üret | Bu düğüm için yeni bir anahtar çifti üretir; bir onay penceresi arkasında. Eski anahtarınızı bilen her eş yenisini öğrenmek zorundadır | — |
| Anahtarları geri yükle | Yedeklenmiş anahtarları düğüme geri yazar (bir yedek var olduğunda kullanılabilir) | — |
| Seri konsol | Stream API üzerinden seri konsol | Açık |

### Kilit modu

Kilit modu, cihazın depolamasını şifreler ve her bağlantı için bir parola
ister. Destekleyici firmware gerektirir; aksi halde bu satır görünmez.

> ⚠️ **Uyarı:** Parola kurtarma yoktur. Kaybederseniz geri almak için cihazı
> silmek gerekir; bu da anahtarlarını, kanallarını ve ayarlarını yok eder.

Etkinleştirmek sizden bir parola belirlemenizi ve onaylamanızı, ayrıca **kilitlemenin kilitlemenin geçerli olduğu
donanımda hata ayıklama (SWD) portunu kilitlediğini** kabul etmenizi ister. Bu kısım uygulamadan geri alınamaz.
Kilit modunu daha sonra kapatmak depolamanın şifresini çözer ve cihazı yeniden başlatır, ama port kilitli kalır.
Yeniden açmak, bir hata ayıklama probu ile tam çip silmeyi gerektirir; bu da cihazdaki her şeyi yok eder.

Parolanın yanında, oturumu otomatik olarak sonlandıran sınırları da belirlersiniz:

| Alan | Ne yapar |
|---|---|
| Kalan açılış | Kilidi açık durumun kaç cihaz açılışına dayanacağı. 50'den başlar |
| Sona ermeye kalan saat | Kilidi açık durumun duvar saatine göre ömrü |
| Oturum sınırı (dakika) | Kilidi açık duruma uygulanan, açılış başına çalışma süresi sınırı. Varsayılan 0, sınır yok demektir |

Etkin olduğunda satır, kilit açıkken *Etkin — depolama şifreli, bu bağlantı doğrulandı*
ya da kapalıyken *Etkin — bu bağlantının kilidini açmak için parolanızı girin*
okur. **Şimdi kilitle** geçerli oturumu hemen sonlandırır. Yanlış parolalar tekrarlandığında,
yeniden denemeden önce bir geri çekilme süresi ile hız sınırlanır.

## İlgili konular

- [Ayarlar — Modüller ve Yönetim](settings-module-admin) — isteğe bağlı modüller ve cihaz yönetimi
- [Sinyal ölçer](signal-meter) — modem önayarlarının sinyal kalitesi eşiklerini nasıl etkilediği
- [LoRa yapılandırması](https://meshtastic.org/docs/configuration/radio/lora) — meshtastic.org üzerinde ayrıntılı LoRa ayarları başvurusu
- [İlk yapılandırma](https://meshtastic.org/docs/getting-started/initial-config) — meshtastic.org üzerinde bölge kurulum rehberi