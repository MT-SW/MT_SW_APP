---
title: MQTT
parent: Kullanım Kılavuzu
nav_order: 11
last_updated: 2026-12-26
description: Bridge your mesh to the internet — MQTT broker setup, encryption layers, and map reporting.
aliases:
  - mqtt
  - internet-bridge
  - broker
---

# MQTT

MQTT, mesh ağınızı internete bağlar; böylece radyo menzilinin ötesinde uzun menzilli iletişim sağlanır.

## Genel bakış

MQTT modülü düğümünüzü bir MQTT sunucusuna (broker) bağlar ve şunlara izin verir:
- Mesajların internet üzerinden farklı fiziksel ağlardaki düğümlere ulaşması
- Ev otomasyonu ve izleme sistemleriyle entegrasyon
- Düğüm konumlarını herkese açık mesh haritasında yayınlamak
- Günlükleme ve uyarılar için özel veri akışları

## Nasıl çalışır

```text
[Your Node] → Radio → [Gateway Node with Wi-Fi] → MQTT Broker → [Remote Gateway] → Radio → [Remote Node]
```

İnternet erişimi olan bir ağ geçidi düğümü (Wi-Fi ya da Ethernet) mesh mesajlarını bir MQTT konusuna yayınlar. Aynı konuya abone olan uzak ağ geçitleri bu mesajları kendi yerel ağlarına aktarır.

## Yapılandırma

### MQTT'yi etkinleştirme

1. **Ayarlar → Modül yapılandırması → MQTT** yoluna gidin.
2. **MQTT etkin** seçeneğini açın.
3. Sunucu bağlantısını yapılandırın:

| Ayar | Açıklama | Varsayılan |
|---------|-------------|---------|
| **Adres** | MQTT sunucusunun ana bilgisayar adı. Boş bırakılırsa genel sunucu kullanılır | mqtt.meshtastic.org |
| **Kullanıcı adı** | Sunucu kimlik doğrulaması | meshdev |
| **Parola** | Sunucu kimlik doğrulaması | large4cats |
| **Şifreleme etkin** | Yayınlanan paketler yine kanal anahtarıyla şifrelenmiş kalır | Etkin |
| **JSON çıktısı etkin** | Yalnızca firmware 2.8'den eski bir düğümde ya da ayar hâlâ açıksa gösterilir. Bkz. [Mesaj biçimleri](#mesaj-biçimleri) | Devre dışı |
| **TLS etkin** | Sunucuya güvenli bağlantı | Devre dışı |
| **Kök konu** | Mesajlar için temel konu. Her dildeki harfler kabul edilir. Alan boşsa firmware varsayılanı kullanılır | `msh`; genel sunucuyu kullanırken bir bölge ayarladığınızda düğüm bunu `msh/<REGION>` olarak yeniden yazar |
| **MQTT istemci vekili** | MQTT trafiğini bağlı uygulama üzerinden aktarır | Devre dışı |
| **Harita raporlama** | Konumu herkese açık haritaya bildirir | Devre dışı |

Düğümün reddedeceği bir kök konu alanı kırmızıya döndürür ve **Kaydet**'i engeller: boşluklar ya da denetim karakterleri, `+` ya da `#`, sondaki bir eğik çizgi, arka arkaya iki eğik çizgi ya da son bölümün `2` olması. Alan en fazla 31 bayt alır (æ, ø ve å ikişer sayılır) ve bunun ötesindeki yazılanları yok sayar.

### Bağlantı durumu ve bağlantı testi

MQTT ayarlar ekranının üstünde, bu uygulamanın çalıştırdığı aktarıcının durumu
gösterilir: **Bağlı**, **Bağlanıyor…**, **Yeniden bağlanıyor…**, **Bağlı değil**
ya da **Etkin değil**. Uygulama aktarım yapmadığında **Etkin değil** yazar;
buna, düğümün kendi Wi-Fi ya da Ethernet bağlantısıyla sunucuya ulaştığı olağan
durum da dahildir. Düğümün sunucuyla kendi bağlantısı burada gösterilmez.

Sunucu bağlantıyı kabul edip bir aboneliği reddederse, durum reddedilen konuları
ve sunucunun nedenini gösterir: hiçbiri verilmediğinde *Bağlandı, ama sunucu her
konuyu reddetti*, yalnızca bazıları reddedildiğinde *Bağlandı, ama sunucu reddetti*
ve ardından konular. Sunucunun erişim denetim listesi bunun olağan nedenidir.

**Bağlantıyı test et**, ayarları düğüme kaydetmeden önce sunucuyu yoklar ve hata türlerini ayırt
eder: ana bilgisayar adının çözülememesi, TCP bağlantısının reddedilmesi, TLS'nin başarısız olması,
denemenin zaman aşımına uğraması ya da sunucunun kimlik bilgilerinizi bir nedenle reddetmesi.

Masaüstünde, sertifikası özel bir sertifika yetkilisinden gelen bir sunucu, bu yetkili işletim sistemi
tarafından güvenilir kabul edildiğinde çalışır. Yetkiliyi ekledikten sonra uygulamayı yeniden başlatın.

Web uygulamasında tarayıcı sunuculara yalnızca WebSocket üzerinden ulaşabilir. Çıplak bir sunucu
adresiyle — varsayılan `mqtt.meshtastic.org` dahil — **Bağlantıyı test et** ve **Yakınındaki konuları
bul** "Tarayıcı MQTT'ye yalnızca WebSocket üzerinden ulaşır. Sunucu adresini wss:// URL'si olarak
ayarlayın." mesajıyla durur; **MQTT istemci vekili** uygulamanın aktarım yapmasını sağlamışsa
durum da aynı şekilde durur. Bu olmadan durum **Etkin değil** olarak kalır. Bu yalnızca uygulamanın
kendisinin bağlandığı yeri kapsar; düğümün kendi Wi-Fi'siyle sunucuya ulaşması etkilenmez.

### Yakınındaki konuları bul

Bölge konusu (`msh/US`) bölgedeki her ağ geçidini taşır. Kök konu alanının altındaki
**Yakınındaki konuları bul** bir dakika boyunca sunucuyu dinler ve çevrenizde kullanılan
daha dar kökleri, her birinde duyulan düğüm sayısıyla birlikte listeler.

- **Yakınımda** önce bölgeyi listeler; sunucu ülkeyi kullanımda gösteriyorsa ülkeyi de ekler (`msh/EU_868/DE`), ardından
  eyaletiniz ya da ilçeniz ve şehriniz gelir. Bunlar düğümün konumundan ya da bu bir işe yaramazsa kullandığınız telefon
  ya da bilgisayarın konumundan adlandırılır. Yer adları, o cihazın coğrafi kodlayıcısı varsa (Android) oradan gelir;
  bu kodlayıcı çevrimiçi arama yapabilir, ama konumunuz sunucuya asla gitmez. Adları bölgesini söylemeyen topluluk kökleri
  (`msh/US/DMV`), alanınıza hizmet ettiklerinde uygulamanın Meshtastic API'sinden yenilediği bir dizinden gelir.
- **Etkin konular** duyulan diğer tüm kökleri listeler. Eyaletinizin ya da şehrinizin
  altındaki kökler önce gelir, sonra komşu eyaletlerdeki kökler, ardından diğerleri.
- **Özel konu** düğümün kabul ettiği her kökü alır: en fazla 31 bayt (æ, ø ve å gibi harfler ikişer
  sayılır), sondaki eğik çizgi yok, `+` ya da `#` yok. Öneriler kendi yerinizin harflerini
  korur; bu yüzden `msh/EU_868/NO/Østlandet` gibi bir kök yazıldığı gibi önerilir ve kaydedilir.

Arayıcı yalnızca abone olur ve hiçbir şey yayınlamaz. Bir konu seçmek kök konu alanını doldurur,
ama siz kaydedene kadar düğüme hiçbir şey gitmez. LoRa bölgesinin ayarlanmış olmasını
gerektirir. Konum olmadan ya da masaüstünde, yine de bölgeyi ve duyduğu her kökü listeler.

### Bu uygulamada MQTT vekili

Düğümünüzün kendi internet erişimi yoksa, bu uygulamayı MQTT ağ geçidi olarak kullanabilir. Modül yapılandırmasında **MQTT etkin** ve **MQTT istemci vekili** seçeneklerini açın. Uygulama, düğümle sunucu arasındaki MQTT trafiğini telefonunuzun ya da bilgisayarınızın internet bağlantısı üzerinden aktarır.

MQTT ayarlar ekranının üstündeki **Bu uygulamadaki MQTT vekili** anahtarı, bu aktarıcının çalışıp çalışmadığını gösterir ve düğümün MQTT yapılandırmasını düzenleyip yeniden kaydetmeden hemen kapatmanıza (ya da yeniden başlatmanıza) izin verir. `+` ya da `#` içeren bir kök konu aktarıcıyı **MQTT durduruldu: kök konu + ya da # içeriyor. MQTT ayarlarında kaldırın.** mesajıyla durdurur. Karakteri kaldırın, MQTT ayarlarını kaydedin ve düğüm yeniden bağlandığında aktarıcıyı tekrar açın.

Android'de, röle broker'a bağlı olduğu sürece uygulama telefonu uyanık tutar; böylece ekran kapalıyken de mesajlar aktarılmaya devam eder. Bu daha fazla pil harcar. Röleye ihtiyacınız olmadığında anahtarı kapatın.

### Varsayılan genel sunucu

Topluluk, `mqtt.meshtastic.org` adresinde genel bir sunucu işletir. Genel kullanım ve denemeler içindir.

Bu uygulama bir düğüm için MQTT aktardığında, bu sunucuya bağlantılar **TLS etkin** kapalı olsa bile her zaman 8883 numaralı bağlantı noktasında TLS kullanır. Bu yükseltme uygulamanındır ve anahtar bunu belirtir. Düğüm sunucuya kendi Wi-Fi ya da Ethernet bağlantısıyla ulaşıyorsa hiçbir şeyi zorlamaz: kayıtlı **TLS etkin** ayarını kullanır; bu yüzden onu kendiniz açın, yoksa düğüm 1883 numaralı bağlantı noktasında şifresiz bağlanır. Diğer tüm sunucularda anahtar her iki durumda da kararı verir. `broker.example.com:8884` gibi adreste yazılmış bir bağlantı noktası korunur; yazılmazsa TLS 8883'ü, şifresiz bağlantılar ise 1883'ü kullanır.

> 🔒 **Gizlilik:** Genel sunucudaki mesajları abone olan herkes okuyabilir. Özel iletişim için her zaman kanal şifrelemesi kullanın.

### Özel sunucu

Daha iyi gizlilik ve denetim için kendi MQTT sunucunuzu çalıştırabilirsiniz:
- Mosquitto (hafif, açık kaynak)
- HiveMQ
- EMQX

Düğümünüzü uygun kimlik bilgileriyle özel sunucunuza yönlendirin.

## Harita raporlama

**Harita raporlama** açıkken düğümünüz periyodik olarak sunucuya bir harita raporu yayınlar. Rapor, kanallarınızda hangi anahtarların kullanıldığına bakılmaksızın şifresiz gider; düğüm kimliğinizi, uzun ve kısa adınızı, yaklaşık konumunuzu, donanım modelinizi, rolünüzü, firmware sürümünüzü, LoRa bölgenizi, modem önayarınızı ve birincil kanal adınızı taşır.

Bunu açmak bir onay kartı getirir. **Kabul ediyorum.** seçeneğini açın ve en az bir saatlik bir **Harita yayın aralığı** seçin — kabul etmeden ekran kaydetmez. Kendi etiketi olmayan bir kaydırıcı, konum hassasiyetini 12 ile 15 arasında ayarlar; uygulama sonucu bir ± mesafe olarak gösterir. Böylece tam konum yerine yaklaşık bir konum yayınlayabilirsiniz.

Raporlar [meshmap.net](https://meshmap.net) ve benzeri topluluk harita servislerinde görünür.

> 🔒 **Gizlilik:** Harita raporunu sunucuya abone olan herkes okuyabilir. Yaklaşık konumunuzun yayınlanmasını istemiyorsanız **Harita raporlama** seçeneğini kapalı tutun.

## Yukarı akış ve aşağı akış

| Yön | Açıklama |
|-----------|-------------|
| **Yukarı akış** | Mesh'ten MQTT sunucusuna giden mesajlar |
| **Aşağı akış** | MQTT sunucusundan mesh'e gelen mesajlar |

Yukarı ve aşağı akış MQTT modülü ayarları değil, kanal başına ayarlardır. **Ayarlar → Kanallar** yolunu açın, kanala dokunun ve **MQTT yukarı akış etkin** ile **MQTT aşağı akış etkin** seçeneklerini kullanın. Dışarı köprülenmesini istediğiniz her kanalda yukarı akış, MQTT trafiğinin içeri alınmasını istediğiniz her kanalda aşağı akış açık olmalıdır.

## Mesaj biçimleri

Ağ geçitleri paketleri `/2/e/` konusunda ikili mesh protobuf'ları olarak yayınlar; düğümler arası mesh köprülemesinin kullandığı biçim budur.

Firmware 2.7 ve daha eskileri, `json_enabled` açıkken, panolar ve ev otomasyonu gibi mesh dışındaki tüketiciler için `/2/json/` konusunda insanın okuyabileceği JSON da yayınlayabilir. Firmware 2.8 JSON desteğini kaldırdı ve bu alanı yok sayar. Uygulama **JSON çıktısı etkin** seçeneğini yalnızca eski firmware'li bir düğümde ya da ayar hâlâ açıkken gösterir; açıkken uygulamanın kendi MQTT vekili de `/2/json/` konusuna abone olur ve bu yükleri çözer.

## Şifreleme ve gizlilik

Katmanlı şifreleme modelini anlamak için:

1. **Kanal şifrelemesi** MQTT'den *önce* mesh üzerinde gerçekleşir. Kanalınızda bir PSK varsa MQTT yükü zaten şifrelidir — sunucu ve aboneler yalnızca şifreli metni görür.
2. **Şifreleme etkin** (modül ayarı) ağ geçidinin paketin hangi kopyasını yayınlayacağını belirler — ek bir katman değildir. Açık bırakırsanız sunucu paketi hâlâ kanal anahtarınızla şifreli alır. Kapatırsanız ağ geçidi çözülmüş paketi yayınlar ve konuyu izleyen herkes mesajlarınızı şifresiz okur. Bunu yalnızca sunucuya sahipseniz ve bir pano için düz yükler istiyorsanız kapatın.
3. **TLS** sunucuya giden TCP bağlantısının kendisini şifreler ve ağ düzeyinde dinlenmeyi önler.

> 🔒 **Güvenlik:** Genel kanalın anahtarı bilinmektedir. MQTT üzerinden genel kanalda gönderilen mesajlar fiilen **şifresizdir** — herkes onları çözebilir. Özel iletişim için her zaman özel bir PSK kullanın.

## En iyi uygulamalar

- MQTT'ye köprülenen kanallarda kanal düzeyinde şifreleme (PSK) kullanın
- Kendi internet erişimi olmayan bir düğümde, **MQTT istemci vekili** açık değilse MQTT'yi etkinleştirmeyin (düğüm gönderemediği mesajları kuyruğa alır ve bellek harcar)
- Hassas kurulumlarda özel bir sunucu kullanın
- Yoğun MQTT konularından aşağı akış yaparken hava süresine dikkat edin — aşağı akışa alınan her mesaj yerel mesh'inizde radyo süresi harcar
- Ağınızı yalnızca uzaktan izlemeniz gerekiyorsa ve mesajları geri enjekte etmeden, yalnızca yukarı akışı etkinleştirmeyi düşünün

## Sorun giderme

### MQTT bağlanmıyor

- **Wi-Fi'yi kontrol edin** — ağ geçidi düğümünün etkin bir internet bağlantısı olmalıdır (Wi-Fi ya da Ethernet). MQTT, LoRa radyo bağlantısının kendisi üzerinden çalışmaz.
- **Kimlik bilgilerini doğrulayın** — yanlış kimlik bilgileriyle çoğu sunucu sessizce başarısız olur — sonda boşluk olup olmadığını iki kez kontrol edin.
- **Güvenlik duvarı** — 1883 (MQTT) ya da 8883 (TLS üzerinden MQTT) numaralı bağlantı noktalarına erişilebilir olmalıdır. Bazı ağlar yalnızca web trafiğine (80 ve 443 numaralı bağlantı noktaları) izin verir.
- **DNS çözümlemesi** — özel bir sunucu ana bilgisayar adı kullanıyorsanız düğümün bunu çözebildiğini doğrulayın. Sunucunun IP adresini doğrudan deneyin.

### Mesajlar köprülenmiyor

- **Yukarı/aşağı akış ayarlarını kontrol edin** — yalnızca yukarı akış etkinse mesajlar mesh'ten MQTT'ye gider ama geri gelmez. Alıcı ağ geçidinde aşağı akışı açın.
- **Kanal uyuşmazlığı** — iki ağ geçidi de aynı PSK'ya sahip aynı kanalı paylaşmalıdır. Uyuşmazlık, mesajların farklı anahtarlarla şifrelendiği ve anlamsız göründüğü anlamına gelir.
- **Konu uyuşmazlığı** — iki ağ geçidi de tam olarak aynı kök konuyu kullanmalıdır. Genel sunucuda bir bölge ayarlamak varsayılan kökü `msh/<REGION>` olarak yeniden yazar (örneğin `msh/US`); bu yüzden farklı bölgelerdeki ağ geçitleri ikisine de aynı açık kökü verene kadar buluşmaz. Firmware 2.8.0 ve daha eskileri, özel bir sunucuda `msh` ile başlayan bir kökü de yeniden yazar.
- **MQTT yok sayılıyor** — görev döngüsü sınırı olan bir bölgede düğüm, bölgeyi ayarladığınızda **MQTT'yi yok say** seçeneğini (LoRa yapılandırması, **Gelişmiş**) açar ve sonra MQTT üzerinden kendisine ulaşan her paketi düşürür. Bunu yalnızca ağ geçidinde değil, alıcı düğümlerde de kapatın.
- **MQTT'ye izin ver kapalı** — genel bir sunucuda bir ağ geçidi, diğer düğümlerin paketlerini yalnızca o gönderen düğümde **MQTT'ye izin ver** (LoRa yapılandırması, **Gelişmiş**) açıksa yukarı akışa alır. Kendi trafiğiniz her durumda köprülenir; komşularınınki, onlar kabul edene kadar köprülenmez.

## İlgili konular

- [Ayarlar — Modüller ve Yönetim](settings-module-admin) — MQTT modül yapılandırma başvurusu
- [Mesajlar ve kanallar](messages-and-channels) — kanal şifrelemesi ve PSK kurulumu
- [MQTT entegrasyon rehberi](https://meshtastic.org/docs/software/integrations/mqtt) — meshtastic.org üzerinde ayrıntılı MQTT belgeleri