---
title: Ayarlar — Modüller ve Yönetim
parent: Kullanım Kılavuzu
nav_order: 8
last_updated: 2026-11-20
description: Configure optional feature modules (MQTT, telemetry, canned messages, TAK, and more) and perform device administration.
aliases:
  - modules
  - module-config
  - administration
---

# Ayarlar — Modüller ve Yönetim

İsteğe bağlı özellik modüllerini yapılandırın ve cihaz yönetimini yapın. Modüller MT_SW'nin yeteneklerini özelleştirilmiş işlevlerle genişletir — her biri ayrı ayrı açılıp kapatılabilir.

Yalnızca kullandığınız modülleri açın. Kullanılmayan modülleri kapatmak hava süresini azaltır, pili korur ve yapılandırmanızı sadeleştirir. Beklediğiniz bir modül görünmüyorsa bunun üç nedeni olabilir: düğümünüzün rolü modülü etkinleştirmiyordur, yazılımınız modülü ekleyen sürümden eski olabilir ya da yazılım derlemesi bu donanım için modülü dışarıda bırakmıştır.

Modül ayarları; geçiş anahtarları, açılır listeler, metin alanları ve kaydırıcılar içeren kart düzeninde gösterilir:

![Açık konumda bir geçiş anahtarı ayarı](../../assets/screenshots/settings_switch.png)

![Seçenek listesi genişletilmiş bir açılır liste ayarı](../../assets/screenshots/settings_dropdown.png)

![Bir değer girilmiş metin alanı ayarı](../../assets/screenshots/settings_text_field.png)

![Başlığı ve gruplanmış denetimleri olan bir modül ayar kartı](../../assets/screenshots/settings_titled_card.png)

## Modül yapılandırması

Her modül **Ayarlar → Modül yapılandırması** altında bulunur.

Bir modül ekranını kaydetmek düğümü yeniden başlatır: düğme **Kaydet ve yeniden başlat** yazar ve düğüm sonrasında birkaç saniye erişilemez olur. Harici bildirim ve Mesh işareti istisnadır: düğmeleri **Kaydet** yazar. Harici bildirim bazı değişikliklerde yine de düğümü yeniden başlatabilir; Mesh işareti değişikliği ise yeniden başlatma olmadan uygulanır.

### MQTT modülü

Mesh mesajlarını internet bağlantısı için bir MQTT sunucusuyla iki yönlü iletir. Mesh'inizi LoRa menzilinin ötesine genişletmenin ya da ev otomasyon sistemleriyle bütünleşmenin yolu budur.

| Ayar | Açıklama | Varsayılan |
|------|----------|------------|
| Adres | MQTT sunucusunun adresi | `mqtt.meshtastic.org` |
| Şifreleme etkin | Kanal anahtarıyla hâlâ şifreli gönderilen paketler | Açık |
| JSON çıkışı etkin | MQTT mesajlarını JSON olarak yayımlar ve alır. Yalnızca JSON desteğini kaldıran 2.8 öncesi yazılımdaki bir düğüm için ya da ayar hâlâ açıksa gösterilir | Kapalı |
| Harita bildirimi | Konumu herkese açık haritaya yayımlar — bunun için aşağıdaki harita bildirimi kartına bakın | Kapalı |
| MQTT istemci vekili | Bağlı uygulamanın düğümün MQTT trafiğini taşımasına izin verir; düğümün sunucuya kendisi bağlanması yerine | Kapalı |
| MQTT etkin | MQTT köprüsünü açar | Kapalı |
| Bu uygulamada MQTT vekili | **MQTT istemci vekili** ayarının uygulama tarafı: bu uygulamanın bu aktarıcıyı çalıştırıp çalıştırmadığı. Aktarıcının çalışıp çalışmadığını gösterir ve yalnızca **MQTT etkin** ile **MQTT istemci vekili** ikisi de açıkken açılabilir. Bkz. [MQTT](mqtt) | — |
| Parola | Kimlik doğrulama parolası | Genel sunucununki |
| Kök konu | Temel MQTT konu yolu | `msh` |
| TLS etkin | Güvenli bağlantı kullan | Kapalı |
| Kullanıcı adı | Kimlik doğrulama kullanıcı adı | Genel sunucununki |

**Harita bildirimi** açıldığında *MQTT üzerinden şifrelenmemiş düğüm verisi paylaşımına onay* başlıklı bir onay kartı görünür; altında **Kabul ediyorum.** geçiş anahtarı bulunur. Kartın geri kalanı siz kabul edene kadar ekranda görünmez:

| Ayar | Açıklama |
|------|----------|
| Kabul ediyorum. | Yaklaşık konum dahil düğüm verilerinizin şifrelenmeden gönderilmesine açık onay. Bu onay olmadan harita bildirimi başlamaz |
| Harita yayımlama aralığı | Ne sıklıkla bildirim yapılacağı. 1 saatten 72 saate kadar sabit aralıkların açılır listesi — daha kısa bir aralık sunulmaz |
| Hassasiyet kaydırıcısı | Kaydırıcının kendi etiketi yoktur. Konumunuzun ne kadar kaba yayımlanacağını 12 ile 15 arasında belirler; altındaki satır, ortaya çıkan mesafeyi *±* ile kendi birimlerinizde gösterir |

Şifreleme, gizlilik ve sunucu kurulumu dahil ayrıntılı kullanım kılavuzu için [MQTT](mqtt) sayfasına bakın.

### Seri modülü

Harici cihaz bağlantıları için (GPS modülleri, sensörler ya da özel donanım) seri port iletişimini etkinleştirir. Açıkken düğümün seri portu protobuf ya da metin verisi gönderip alabilir; böylece harici mikrodenetleyiciler ya da bilgisayarlar mesh ile etkileşebilir.

| Ayar | Açıklama | Varsayılan |
|------|----------|------------|
| Baud | Port hızı, **110 Baud** ile **921600 Baud** arası | Varsayılan |
| Yankı | Gönderdiğiniz paketleri seri port üzerinden geri gönderir | Kapalı |
| Mod | Portun hangi protokolü konuştuğu: **Varsayılan**, **Basit**, **Protobufs**, **Metin mesajı**, **NMEA konumları** ya da **CalTopo**; ayrıca `WS85`, `VE_DIRECT`, `MS_CONFIG`, `LOG` ve `LOGTEXT` yazılım adlarıyla | Varsayılan |
| Konsol seri portunu geçersiz kıl | Hata ayıklama konsolunun normalde kullandığı portu devralır | Kapalı |
| Veri alma (rxd) GPIO pini / Veri gönderme (txd) GPIO pini | Seri bağlantı için GPIO pinleri | 0 |
| Seri etkin | Seri iletişimi açar | Kapalı |
| Zaman aşımı | Alınan veriyi tam bir paket saymadan önce ne kadar bekleneceği. 0, 250 ms kullanır | 0 |

### Harici bildirim modülü

Düğüm donanımınızdaki buzzer, LED ya da titreşim uyarılarını kontrol eder. Bir mesaj geldiğinde fiziksel olarak sinyal vermesi gereken cihazlar için kullanışlıdır — özellikle gözetimsiz ya da açık hava kurulumlarında.

İki bağımsız tetikleyici vardır — gelen **mesaj** ve alınan **zil karakteri** — ve her biri LED'i, buzzer'ı ve titreşim motorunu ayrı ayrı sürebilir; bu da altı geçiş anahtarı eder. Yazılım, buzzer, titreşim motoru ya da bildirim LED'i olan donanımda modülü açar ve çıkışları seçer; diğer yerlerde her şey kapalı başlar.

| Ayar | Açıklama |
|------|----------|
| Etkin | LED pininin yüksek mi düşük mü aktif olduğu. **Çıkış pini GPIO** ayarlandığında gösterilir |
| Zil karakteri alınca uyar / Zil karakteri alınca GPIO buzzer'ı uyar / Zil karakteri alınca GPIO titreşim motorunu uyar | Alınan bir zil karakterinde hangi çıkışların çalışacağı |
| Mesaj alınca uyar / Mesaj alınca GPIO buzzer'ı uyar / Titreşim uyarısı | Gelen bir mesajda hangi çıkışların çalışacağı |
| Harici bildirim etkin | Modülün ana anahtarı |
| GPIO çıkış süresi | Tek bir uyarının ne kadar sürdüğü |
| Tekrar zaman aşımı | Uyarı onaylanana kadar bu süre boyunca tekrarlanır. **Ayarsız** tekrarlamayı kapatır |
| Çıkış pini GPIO | LED'in bağlı olduğu pin |
| Çıkış pini buzzer GPIO | Buzzer'ın bağlı olduğu pin |
| Çıkış pini titreşim GPIO | Titreşim motorunun bağlı olduğu pin |
| Zil sesi | PWM buzzer'da çalınan ton, RTTTL biçiminde. Bir dosyadan içe aktarılabilir |
| I2S'yi buzzer olarak kullan | Uyarıyı bunun yerine bir I2S ses çıkışı üzerinden gönderir |
| PWM buzzer kullan | Buzzer'ı PWM ile sürer; tek bir perde yerine tonlara izin verir. **Çıkış pini buzzer GPIO** ayarlandığında gösterilir |

### Sakla ve İlet modülü

Geçici olarak çevrimdışı kalan düğümler için mesajları tamponlar, bu düğümler yeniden bağlandığında onları tekrar gönderir. Düğümlerin menzile sık girip çıktığı mesh'ler için vazgeçilmezdir — kısa kopmalarda mesajların kaybolmamasını sağlar. Sunucu için PSRAM'li bir ESP32 ya da bir Linux `meshtasticd` düğümü gerekir. Router ya da Router Late rolündeki bir düğüm, sunucu ayarı kapalı olsa bile sunucu gibi davranır.

| Ayar | Açıklama | Varsayılan |
|------|----------|------------|
| Geçmiş dönüş üst sınırı | İstek başına döndürülen en fazla saklanan mesaj. 0, 25 kullanır | 0 |
| Geçmiş dönüş penceresi | Saklanan mesajların kaç dakika geriye kadar döndürüleceği. 0, 240 kullanır | 0 |
| Kayıt sayısı | Saklanacak en fazla mesaj. 0, boş PSRAM'in dörtte üçünü kullanır | 0 |
| Kalp atışı gönder | Bu düğümün bir sakla ve ilet sunucusu olduğunu periyodik olarak duyurur | Kapalı |
| Sunucu | Mesh için sakla ve ilet sunucusu olarak çalışır | Kapalı |
| Sakla ve ilet etkin | Sakla ve iletmeyi açar | Kapalı |

### Menzil testi modülü

Düğümler arasındaki bağlantı kalitesini değerlendirmek için otomatik bir menzil testi aracı. Açıkken düğüm, artan sayaçlı test mesajlarını periyodik olarak gönderir. Bir alıcı düğüm bunları kaydeder; böylece yürüyerek ya da araçla uzaklaşıp mesajların hangi mesafede gelmeyi kestiğini sonradan inceleyebilirsiniz.

Menzil testi yalnızca güvenli bir birincil kanalda çalışır. Birincil kanalınız hâlâ varsayılan kanal anahtarını kullanıyorsa aralık ve CSV denetimleri devre dışı kalır — açık olan modülü yine de kapatabilirsiniz — ve kanal yeniden herkese açık hâle gelmişse kaydetme, modülü zorla kapatır.

| Ayar | Açıklama | Varsayılan |
|------|----------|------------|
| Menzil testi etkin | Menzil testini açar | Kapalı |
| Kaydet | Alınan test verisini düğümün kendi dosya sisteminde CSV olarak kaydeder. Yalnızca ESP32 düğümler | Kapalı |
| Gönderici aralığı | Test gönderimleri arasındaki süre; sabit aralıkların açılır listesinden seçilir. **Ayarsız** göndermeyi durdurur | Ayarsız |

### Telemetri modülü

Düğümünüzün mesh ile hangi telemetri verisini paylaşacağını kontrol eder. Telemetri; cihaz sağlığını (pil, çalışma süresi) ve çevre sensörü verilerini (sıcaklık, nem, basınç) içerir.

Dört metrik grubunun her birinin kendi açma/kapama anahtarı ve kendi aralığı vardır; böylece pil sağlığını sık, sensörleri seyrek bildirebilirsiniz. Aralıklar 30 dakikadan 72 saate kadar uzanır.

| Ayar | Açıklama | Varsayılan |
|------|----------|------------|
| Hava kalitesi ölçümleri etkin | Partikül ve CO₂ sensörü verilerini bildirir | Kapalı |
| Hava kalitesi ölçüm aralığı | Bunların ne sıklıkla bildirileceği | — |
| Cihaz ölçümlerini yayımla | Cihaz ölçümlerini mesh'e gönderir. Kapalıyken yalnızca bağlı istemcilere gider. Yalnızca yazılım 2.7.13 ve sonrasında gösterilir | Kapalı |
| Cihaz ölçüm aralığı | Pilin, çalışma süresinin ve kanal kullanımının ne sıklıkla bildirileceği | — |
| Fahrenheit göster | Cihazın ekranında °F kullanır. Yalnızca düğümün ekranı için geçerlidir — uygulama telefonunuzun yerel ayarlarını izler, bkz. [Birimler ve yerel ayar](units-and-locale) | Kapalı |
| Çevre ölçümleri etkin | Takılı çevre sensörlerini bildirir | Kapalı |
| Çevre ölçüm aralığı | Ne sıklıkla bildirileceği | — |
| Güç ölçümü etkin | Kanal başına gerilim ve akım değerlerini bildirir | Kapalı |
| Güç ölçüm aralığı | Ne sıklıkla bildirileceği | — |
| Güç ekranı | Güç değerlerini cihazın ekranında da gösterir | Kapalı |
| Hava kalitesini cihaz ekranında göster | Hava kalitesi değerlerini cihazın ekranında da gösterir. Yazılım 2.7.18 ve sonrası için gösterilir | Kapalı |
| Çevreyi cihaz ekranında göster | Çevre değerlerini cihazın ekranında da gösterir | Kapalı |

Desteklenen sensörler ve yapılandırma önerileri için [Telemetri ve sensörler](telemetry-and-sensors) sayfasına bakın.

### Hazır mesaj modülü

Düğümün fiziksel düğmelerinden erişilen önceden yapılandırılmış mesajlar (döner kodlayıcılı, tuş takımlı ya da benzer giriş donanımına sahip düğümler için). Telefon bağlı olmadan gönderilebilen hızlı mesaj listesi tanımlayın — saha kullanımı için idealdir.

| Ayar | Açıklama | Varsayılan |
|------|----------|------------|
| Saat yönünde döndürme olayı / Saat yönünün tersine döndürme olayı / Kodlayıcı basma olayı | Kodlayıcının her eyleminin ürettiği tuş olayı: **Yok**, **Yukarı**, **Aşağı**, **Sol**, **Sağ**, **Seç**, **Geri** ya da **İptal** | Yok |
| Mesajlar | Satır sonuyla ayrılmış mesaj listesi | Boş |
| Pin A / Pin B / Basma pini | Döner kodlayıcının bağlı olduğu üç pin | 0 |
| Döner kodlayıcı | Giriş aygıtı olarak döner kodlayıcı kullan | Kapalı |
| Zil karakteri gönder | Mesajın yanında bir zil karakteri de gönderir; böylece alan düğümün Harici bildirim modülü ötebilir | Kapalı |
| Yukarı/Aşağı/Seç girişi | Kodlayıcı yerine yukarı, aşağı ve seç düğmelerini kullanan ayrı ve daha basit bir giriş şeması | Kapalı |

Yerleşik kodlayıcı ya da tuşları olan bazı kartlar giriş ayarlarıyla birlikte gelir. İki eski alan, **Hazır mesaj etkin** ve **Giriş kaynağına izin ver**, yalnızca yazılımı 2.7'den eski bir düğümde ya da bu alanlarda hâlâ bir değer varsa görünür.

### Ses modülü

Düşük bant genişlikli sesli iletişim için mesh üzerinde Codec2 ses desteği. Bu **deneysel** bir özelliktir: sesi Codec2 kodekiyle çok küçük veri paketlerine çevirir. Belirli donanım, bir I2S mikrofon ve hoparlör gerektirir ve ses kalitesi düşüktür.

| Ayar | Açıklama | Varsayılan |
|------|----------|------------|
| Bit hızı | Codec2 bit hızı, **450 bps** ile **3200 bps** arası. Düşük hızlar daha az bant genişliği kullanır ama ses daha kötü olur | Varsayılan |
| Codec2 etkin | Ses modülünü açar | Kapalı |
| I2S saat pini | I2S bit saati için GPIO pini | 0 |
| I2S veri girişi pini | I2S veri girişi için GPIO pini | 0 |
| I2S veri çıkışı pini | I2S veri çıkışı için GPIO pini | 0 |
| I2S kelime seçimi pini | I2S kelime seçimi için GPIO pini | 0 |
| PTT pini | Konuşma (push-to-talk) düğmesi için GPIO pini. 0, GPIO 39'u kullanır | 0 |

### Uzak donanım modülü

Mesh ağı üzerinden GPIO kontrolü. Uzak bir düğümün başka bir düğümdeki GPIO pinlerini okumasına ya da yazmasına izin verir — röle çalıştırmak, anahtarları okumak ya da harici donanımı uzaktan kontrol etmek için kullanışlıdır.

> ⚠️ **Uyarı:** **Tanımsız pin erişimine izin ver** seçeneğini açmak uzak düğümlere tüm GPIO pinlerine erişim verir; bu da düğümün kendi donanımına müdahale edebilir. Yalnızca özel GPIO düğümlerinde açın.

| Ayar | Açıklama | Varsayılan |
|------|----------|------------|
| Tanımsız pin erişimine izin ver | Herhangi bir GPIO pinine erişime izin verir (güvenlik riski) | Kapalı |
| Kullanılabilir pinler | Bu düğümün uzaktan okuma/yazma için açtığı en fazla 4 GPIO pini | Yok |
| Uzak donanım etkin | Uzaktan GPIO erişimini açar | Kapalı |

### Komşu bilgisi modülü

Her düğümün doğrudan duyduğu düğümlerin listesini yayımlamasını sağlar; böylece mesh topolojisi çıkarılabilir. Açık olan her düğüm, duyduğu diğer düğümlerin ve sinyal kalitelerinin listesini periyodik olarak paylaşır.

| Ayar | Açıklama | Varsayılan |
|------|----------|------------|
| Komşu bilgisi etkin | Komşu yayınını açar | Kapalı |
| LoRa üzerinden gönder | Komşu bilgisini yalnızca MQTT ve bağlı uygulamaya değil, LoRa üzerinden de yayımlar. Varsayılan anahtarı ve adı kullanan bir kanalda kullanılamaz | Kapalı |
| Güncelleme aralığı | Komşu listesinin ne sıklıkla yayımlanacağı, saniye cinsinden. En az 4 saat | 0 (yazılımın varsayılanı) |

Komşu verisinin mesh topolojisini keşfetmek için nasıl kullanılacağı için [Yerel mesh keşfi](discovery) sayfasına bakın.

### Ortam aydınlatma modülü

Desteklenen donanımda yerleşik NeoPixel ya da diğer adreslenebilir RGB LED'leri kontrol eder. Görsel durum göstergeleri, bildirim ışıkları ya da dekoratif efektler için kullanılabilir.

Rengi, renk örneğinin **Hazır renkler** satırından ya da **Kırmızı**, **Yeşil** ve **Mavi** kaydırıcılarından seçin. **Gelişmiş**, aynı üç değer için sayı alanlarını açar.

| Ayar | Açıklama | Varsayılan |
|------|----------|------------|
| Akım | LED sürüş akımı, 0 ile 31 arası | 10 |
| LED durumu | LED'i açar ya da kapatır | Kapalı |
| Kırmızı / Yeşil / Mavi | Tek tek renk kanalı değerleri, 0 ile 255 arası | Düğüm numarasından türetilir |

### Algılama sensörü modülü

Düğümünüzü bir hareket ya da kapı sensörü uyarı sistemine dönüştürür. Bir GPIO pini durum değişikliği algıladığında (hareket algılandı, kapı açıldı) düğüm mesh üzerinden bir uyarı mesajı yayımlar.

| Ayar | Açıklama | Varsayılan |
|------|----------|------------|
| Algılama sensörü etkin | Algılama sensörünü açar. Uyarılarını alan ya da günlüğünü grafiğe döken düğümlerde de açık olmalıdır | Kapalı |
| İzlenecek GPIO pini | Sensöre bağlı GPIO pini. 0 modülü devre dışı bırakır | 0 |
| Algılama yayınları arasındaki en kısa süre | Uyarı yayınları arasındaki en kısa süre | 0; yazılım bunu 1 saat sayar (Router rollerinde 12 saat) |
| Ad | Bu sensör için, mesajlarında kullanılan özel ad | Boş |
| Zil karakteri gönder | Uyarılara bir zil karakteri ekler | Kapalı |
| Durum yayın aralığı | Bir şey algılansın ya da algılanmasın sensör durumunun ne sıklıkla gönderileceği. **Ayarsız** yalnızca algılamada gönderir | Ayarsız |
| Tetikleme türü | Pin durumunun bir algılama olayına nasıl karşılık geldiği: **Yüksek**, **Düşük**, **Yükselen kenar**, **Düşen kenar**, **Her iki kenar, yüksek** ya da **Her iki kenar, düşük** | Yüksek |
| Dahili çekme direncini kullan | Pinin dahili pull-up direncini etkinleştirir | Kapalı |

### Paxcounter modülü

Wi-Fi ve BLE sonda isteklerini kullanan kişi sayacı. Telefonların ve dizüstü bilgisayarların ağ ararken yaydığı sonda isteklerini pasif olarak dinleyerek yakındaki cihazları sayar. Yalnızca ESP32 cihazlarda kullanılabilir. Sayılar yaklaşıktır, çünkü bir kişi birden fazla cihaz taşıyabilir; bu nedenle modül, patika başlarında ya da etkinlik alanlarında yaya trafiğini tahmin etmek için uygundur.

| Ayar | Açıklama | Varsayılan |
|------|----------|------------|
| BLE eşiği (dBm) | BLE reklamları için aynı sınır | 0; yazılım bunu −80 dBm sayar |
| PAX sayacı etkin | Kişi saymayı açar. Çalışması için düğümde Wi-Fi ve Bluetooth ikisi de kapalı olmalıdır | Kapalı |
| Güncelleme aralığı | Sayıların ne sıklıkla bildirileceği | — |
| Wi-Fi eşiği (dBm) | Bundan zayıf Wi-Fi sondalarını yok sayar; böylece uzaktaki cihazlar sayılmaz | 0; yazılım bunu −80 dBm sayar |

### Durum mesajı modülü

Durum mesajının bir modül ekranı yoktur. Düğümün kimliğinin geri kalanıyla birlikte, [Ayarlar — Radyo ve Kullanıcı](settings-radio-user#kullanıcı-profili) ekranında düzenlenir.

### Mesh işareti modülü

Mesh'inize bir davet yayımlar ve başkalarından gelen davetleri alır. Giriş yalnızca yazılımı 2.8.0 ya da daha yeni olan düğümlerde görünür. Tüm anlatım için [Yerel mesh keşfi](discovery) sayfasına bakın.

### TAK modülü

Team Awareness Kit entegrasyonu; ATAK ve WinTAK ile birlikte çalışmak için. Giriş **TAK (ATAK)** olarak adlandırılır. Modül listesinde görünmesi için iki koşulun sağlanması gerekir: düğüm yazılımı 2.8.0 ya da daha yeni olmalı ve **Ayarlar → Cihaz yapılandırması → Cihaz** altındaki **Cihaz rolü**, **TAK** ya da **TAK Tracker** olarak ayarlanmış olmalıdır. Ayrıntılı kurulum ve kullanım için [TAK entegrasyonu](tak) sayfasına bakın.

## Yönetim

### Uzaktan yönetim

Uzaktan yönetim, başka bir düğümün ayarlarını mesh üzerinden değiştirir. Hedef düğüm, sizin düğümünüzün genel anahtarını **Yönetici anahtarı** girişlerinden biri olarak listelemelidir; bu, hedef düğümün **Ayarlar → Güvenlik** ekranında ayarlanır.

1. Ayrıntı ekranını açmak için düğüm listesinde hedef düğüme dokunun.
2. **Yönetim** kartında **Uzaktan yönetim** düğmesine dokunun. Uygulama önce düğümle bir oturum kurar, ekranda *Uzak oturum kuruluyor…* yazar, sonra **Ayarlar** ekranını açar.
3. Yapılandırmayı değiştirin.
4. **Kaydet** ya da **Kaydet ve yeniden başlat** düğmesine dokunun. Değişiklikler mesh üzerinden gönderilir.

### Cihaz işlemleri

**Ayarlar → Yönetim** tek seferlik işlemleri içerir; her biri bir onay penceresinin arkasındadır:

| İşlem | Ne yapar |
|---|---|
| Saati ayarla | Telefonunuzun saatini düğüme gönderir |
| Yeniden başlat | Düğümü yeniden başlatır |
| DFU moduna yeniden başlat | Bir nRF52 düğümünü önyükleyicisine yeniden başlatır; yeni yazılım yüklenene ya da sıfırlanana kadar mesh'in dışında kalır. Önyükleyici 2.6.0 ve sonrasında, güncelleme etkinliği olmadan 6 dakika geçerse kurulu yazılımı başlatır. Yalnızca nRF52 düğümlerde gösterilir |
| Kapat | Düğümü kapatır |
| Fabrika ayarlarına döndür | Her ayarı fabrika varsayılanına döndürür |
| NodeDB sıfırla | Düğüm veritabanını temizler. Bu pencerede bir **Favoriler korunsun mu?** geçiş anahtarı bulunur |

> ⚠️ **Uyarı:** Fabrika ayarlarına döndürme tüm ayarları, kanalları ve anahtarları siler; geri alınamaz. Sıfırlamadan önce **Yapılandırmayı dışa aktar** ile düğümün ayarlarını, Güvenlik ekranındaki **Anahtarları yedekle** ile de anahtarlarını kaydedin; böylece ikisini de sonradan geri yükleyebilirsiniz.

### Yedekleme ve geri yükleme

**Ayarlar → Yedekleme ve geri yükleme**, bağlı düğümün tüm yapılandırmasını **Yapılandırmayı dışa aktar** ile bir dosyaya yazar ve kayıtlı bir dosyayı **Yapılandırmayı içe aktar** ile geri okur. Trafik yönetimi ayarları dışa aktarılır ama içe aktarmada uygulanmaz. Fabrika sıfırlamasından önce ya da bir düğümün kurulumunu başka birine kopyalamak için dışa aktarın. Bu bölüm yalnızca kendi düğümünüz için gösterilir, uzaktan yönetimde gösterilmez.

Aynı bölüm, uygulamanın bu düğüm için kendi verilerini de yedekler: uygulamada saklanan mesajlar ve düğümler, düğümün ayarları değil.

- **Uygulama verilerini yedekle** bu verileri, düğümün adı ve tarihiyle adlandırılmış bir dosyaya kaydeder. Fotoğraflarıyla birlikte yürüyüşleri, hatırlanan planlayıcı sonuçlarını, cihaz geçmişini, kaydedilen yayılım alanlarını, içe aktarılan harita katmanlarını ile asistanın konuşmalarını ve belleğini de içerir. Geri yükleme onları ekler ve diğerlerini silmez (planlayıcı sonuç listesi ile aynı cihazın geçmişi yedekten alınır). İndirilen haritalar, arazi, binalar ve modeller yedeğin dışında kalır.
- **Uygulama verilerini geri yükle** onayınızdan sonra bu düğüm için uygulamanın mesajlarını ve düğümlerini bir yedekle değiştirir. Yalnızca bozulmamış ve aynı veritabanı sürümüne sahip bir uygulamayla alınmış yedeği kabul eder. Geri yükleme, uygulamayı yeniden başlatıp o düğüme tekrar bağlandığınızda etkili olur.

Her ikisi de sorulduktan sonra önce düğümün bağlantısını keser ve bağlı olan düğümün verisi üzerinde işlem yapar. Hiçbir düğüm bağlı değilse en son bağlanan düğüm üzerinde işlem yaparlar. Uygulama bir düğüm için veri saklayana kadar devre dışı kalırlar; o zamana kadar şu satır görünür: *Önce bir cihaza bağlanın. Yedeklenecek ya da geri yüklenecek uygulama verisi henüz yok.*

### Gelişmiş

**Ayarlar → Gelişmiş**, yerel durumu okuyan ya da yeniden yazan araçları toplar; bunlar da yalnızca kendi düğümünüz için gösterilir: OTA destekli donanımda **Yazılım güncelleme**, **Düğüm veritabanını temizle**, **TAK sunucusu**, **Yerel mesh keşfi** ve **Hata ayıklama paneli**.

#### Düğüm veritabanını temizle

Düğüm veritabanınızdan düğümleri budar — hem uygulamanın kopyasından *hem de* düğümün kendisinden; bu nedenle yalnızca görüntüyü temizleyen bir işlem değildir. İki filtre birbirinden bağımsız değil, birlikte çalışır; ekran bunu *Seçimler eklemelidir* diye belirtir.

- **Son görülme tarihi N günden eski düğümleri temizle** — her zaman uygulanır. Kaydırıcı 7 günden 365 güne uzanır ve 30'dan başlar; **Yalnızca bilinmeyen düğümleri temizle** açıkken alt sınır 0'a düşer.
- **Yalnızca bilinmeyen düğümleri temizle** — aynı temizliği hiç kullanıcı bilgisi göndermemiş düğümlerle sınırlar. Yaş sınırı bunun üzerine yine uygulanır.

Ekran, filtreleri değiştirdikçe silinmek üzere sıraya alınmış düğümleri listeler. **Şimdi temizle**, bir onay daha sorduktan sonra temizliği yapar ve geri alınamaz. Favori düğümler, yok sayılan düğümler ve son yedi günde genel anahtarı duyulmuş düğümler filtreler ne derse desin asla silinmez — bu nedenle sıradaki liste beklediğinizden kısa olabilir.

#### Hata ayıklama paneli

**Paketler** ve **Uygulama günlükleri** sekmelerini açar; tanılama çıktısını görüntülemek, filtrelemek ve dışa aktarmak için. Tüm anlatım için [Hata ayıklama günlükleri](debug-logs) sayfasına bakın.

### Uygulama ayarları

**Ayarlar** ekranındaki **Uygulama** bölümü düğümü değil uygulamayı yapılandırır ve yalnızca kendi düğümünüz seçiliyken görünür. Sırasıyla şunları içerir:

- **Analiz ve çökme raporlamasına izin ver.** — tanılama için katılın ya da çıkın. Yalnızca Google Play sürümünde.
- **Telefon konumunu mesh'e sağla** — düğümün GPS konumu yokken bu telefonun konumunu paylaşın. Kesin konum gerektirir: yaklaşık konuma izin verilmişken bunu açarsanız uygulama kesin konum ister. Telefon hareketsiz dururken GPS'i dinlenmeye alınır: aynı bölgede üst üste üç konum alındıktan sonra, düğümün konumunu paylaştığı hassasiyette, uygulama telefon hareket edene kadar konum istemeyi bırakır ve düğüm son konumu yayımlamaya devam eder. GPS, hiçbir kanal konum paylaşmadığında, tam hassasiyette, Kayıp ve Bulundu rolünde ya da hareket sensörü olmayan bir telefonda açık kalır.
- **Kiril harfleri için sıkıştırılmış kodlama** — isimlerdeki benzer görünümlü karakterlerin nasıl ele alındığı.
- **Dil**, **Tema** ve **Birimler**. Açık, koyu ve dinamik temaların yanında **Tema** iki **siyah-beyaz** tema sunar (açık: beyaz arka plan ve koyu metin, koyu: siyah arka plan ve açık metin). Bu temalarda uygulamanın içi tamamen gri tonlarındadır; sinyal, grafikler, düğüm renkleri ve harita dahil. İletişim kutuları ve menüler yine de birkaç renk gösterebilir. **Birimler** metrik, İngiliz (imperial) ya da sistemi izleyen seçeneklerden birini alır ve [Birimler ve yerel ayar](units-and-locale) sayfasına yönlendirir.
- **Tam mesaj zaman damgalarını göster**.
- **Cihaz veritabanı önbellek sınırı**, ne kadar geçmişin tutulacağını belirler.
- **Menzil testi paketlerini dışa aktar**, **Tüm paketleri dışa aktar** ve **Düğüm veritabanını dışa aktar**.
- **Düğüm düzeni** — düğüm listesindeki her satırın ne kadar ayrıntı göstereceği.
- **mPWRD-OS için Wi-Fi kurulumu** — bkz. [Bağlantılar](connections).
- **Mesaj filtresi** — içinde sizin listelediğiniz kelimeler bulunan gelen mesajları gizler. Hiç kelime yapılandırılmamışsa hiçbir şey yapmaz.
- **Sistem yapay zekâsı** — yalnızca uygulama işlevlerinin kullanılabildiği yerlerde görünür; bkz. [Uygulama işlevleri](app-functions).

Ekranın üstünde yer alan **İzinler** bölümü, kurulum sırasında bir izni atlayan kullanıcının ona geri dönebilmesini sağlar. **Bilgi** bölümü altta yer alır; **Tanıtımı göster**, **Uygulama bildirimleri**, **Sistem ayarları**, **Hakkında**, uygulama sürümü ve koşu oyunu **Chirpy Hop** bu bölümdedir. **Yardım ve belgeler** ekranı kapatır.

### Hakkında

**Ayarlar → Hakkında**, düğümün değil uygulamanın kendi kimliğini üç bölümde gösterir:

- **MT_SW nedir?** — projenin kısa bir tanımı.
- **Uygulamalar** — **Cihaza mı ihtiyacınız var?** ile açılır; bu, popüler cihazların dönen bir karuselidir ve birinin nereden alınabileceğine bağlanır. Ayrıca GitHub deposunu, çalışan uygulama sürümünü ve **Teşekkürler** (bir sonraki bölüme bakın) bağlantısını listeler.
- **Proje bilgisi** — web sitesine, bu belgelere ve uygulamanın yayımlandığı GNU GPL v3 lisansına bağlantılar.

Alt bilgi telif hakkını ve uygulamanın garantisiz, özgür bir yazılım olduğunu, aynı lisans altında yeniden dağıtılabileceğini belirtir.

### Teşekkürler

**Hakkında** ekranından açılır; uygulamanın içerdiği her açık kaynaklı kitaplığı, lisansıyla birlikte listeler. Liste derleme sırasında AboutLibraries tarafından üretilir.

### Uzaktan yönetim sorun giderme

- **"Düğüme ulaşılamadı — tekrar deneyin ya da yaklaşın."** Hedef menzil dışında ya da çevrimdışı olabilir ya da sizin düğümünüzün genel anahtarını yönetici anahtarı olarak listelemiyor olabilir. Hedef düğümdeki **Yönetici anahtarı** girişlerini kontrol edin.
- **"Uzak düğümleri yönetmek için bir cihaza bağlanın."** Kendi düğümünüz bağlı değil. [Bağlantılar](connections) ekranından yeniden bağlayın.
- **Değişiklikler uygulanmıyor** — bazı ayarların etkili olması için yeniden başlatma gerekir. Kaydettikten sonra Yeniden başlat işlemini deneyin.

## İlgili konular

- [Ayarlar — Radyo ve Kullanıcı](settings-radio-user) — çekirdek düğüm ve kullanıcı profili ayarları
- [Modül yapılandırma başvurusu](https://meshtastic.org/docs/configuration/module) — meshtastic.org üzerindeki ayrıntılı modül belgeleri
- [SSS](https://meshtastic.org/docs/faq/) — meshtastic.org üzerindeki sık sorulan sorular
