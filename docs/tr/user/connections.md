---
title: Bağlantılar
parent: Kullanım Kılavuzu
nav_order: 2
last_updated: 2027-01-01
description: Telefonunuzu, masaüstünüzü ya da tarayıcınızı Bluetooth, USB, TCP/IP veya WebSocket üzerinden bir düğüme bağlayın.
aliases:
  - bluetooth
  - usb
  - tcp
  - websocket
  - pairing
---

# Bağlantılar

MT_SW, telefonunuz ya da masaüstünüz ile bir düğüm arasında iletişim kurmak için birden fazla bağlantı yöntemini destekler.

## Bluetooth (BLE)

Bluetooth Low Energy, Android'de varsayılan ve en yaygın bağlantı yöntemidir.

### Bir cihazı eşleştirme

1. Düğümünüzü açın. Çoğu düğüm açılır açılmaz Bluetooth üzerinden yayın yapar; bu yüzden girilecek bir eşleştirme modu yoktur. Renkli dokunmatik ekranı olan düğümler Bluetooth kapalı olarak gelir; bu yüzden önce düğümün kendi ekran menüsünden açın.
2. Uygulamayı açın ve **Bağlan** sekmesine gidin.
3. **Bluetooth cihazlarını tara** düğmesine dokunun. Yakındaki ağ düğümleri listede görünür.
4. Düğümünüzü listeden seçin.
5. Android sizden eşleşmenizi ister. Düğümünüzün ekranı varsa altı haneli bir PIN gösterir. Bunu Android penceresine yazın. Düğümünüzün ekranı yoksa PIN `123456`'dır.

![Bulunan bir düğümün listede göründüğü Bluetooth cihaz taraması](../../assets/screenshots/connections_bluetooth_scan.png)

### QR kod ya da NFC etiketinden bağlanma

Bazı düğümler, etiket üzerinde basılı ya da düğümün ekranında gösterilen bir bağlantı kodu ile gelir. Telefonunuzun kamerasıyla tarayın ya da **Bağlan** sekmesindeki yüzen düğmeyi açın, **Bağlantı kodu QR kodunu tara** öğesine dokunun ve kodu gösterin. Aynı düğme, URL olarak yapıştırılan bağlantıyı da kabul eder. Kod bir NFC etiketinden de gelebilir: telefonunuzu, bağlantının `meshtastic://meshtastic/connections` biçimini taşıyan bir etikete tutun ya da önce düğmeden **Bağlantı kodunu NFC ile tara** öğesini seçin. Uygulama bağlanıp bağlanmayacağınızı sorar ve düğümün adresini gösterir; kodda varsa eşleştirme PIN'ini de gösterir. **Bağlan** öğesine dokunun; uygulama PIN'i kopyalar ve eşleştirir. Android 16'ya kadar uygulama PIN'i sizin yerinize girer; Android bunu reddederse eşleştirme penceresi sizden ister. Android 17'de eşleştirme penceresi sorar ve siz PIN'i yapıştırırsınız. MT_SW seçeneği: Ayarlar'daki MT_SW özellikleri bölümünde üst çubuktaki içe aktarma menüsünü açtıysanız, aynı menü yüzen düğme yerine **Bağlan** sekmesinin üstündeki artı düğmesidir. iPhone/iPad'de menü kamerayla tarar (iOS kamera izni ister) ya da bağlantıyı URL olarak alır; NFC etiketleri orada yoktur.

Taranan kod bir ağ bağlantı kodu değilse ya da uygulamanın kullanamayacağı bir adres içeriyorsa, "Bu kod bir ağ bağlantı kodu değil." yazar ve hiçbir şeye bağlanmaz. Ağ adresi bir sunucu ister, USB adresi ise bir bağlantı noktası adı ister. Koddaki PIN altı haneli ve 100000 ile 999999 arasında değilse (baştaki sıfır olmadan) yok sayılır ve eşleştirme bunu her zamanki gibi ister.

Bağlı olduğunuz nod için bağlantı kodu oluşturmak amacıyla bağlantı kartındaki **Print label** düğmesine dokunun. Bu, bir Niimbot D110 veya B1 etiket yazıcısında bağlantı etiketi basar; tıpkı bir [kişinin isim etiketi olarak basılması](nodes#printing-a-name-tag) gibi, her etiket uzunluğunda SCAN TO CONNECT şeridinin altında kodun yanında nodun adlarıyla birlikte. En alt satır taramanın nasıl bağlandığını belirtir (Bluetooth, Wi-Fi veya Ethernet; kod bir PIN içeriyorsa "PIN" ile) ve uygun olduğu yere nod kimliğini ekler; bir B1 kartında nod kimliği kendi satırında yer alır, 70 mm etiketi ise kısa adın altında taramanın nasıl bağlandığını gösterir, nod kimliği ise alt kenardaki şeritte yer alır. Düğme, Bluetooth'lu bir Android telefonda, Bluetooth veya ağ üzerinden bağlı bir nod için görünür; USB bağlantısının paylaşılacak bir kodu yoktur.

> 🔒 **Güvenlik:** Düğüm Bluetooth üzerinden bağlıysa ve 100000 ile 999999 arasında sabit bir PIN ile eşleşiyorsa, kod bu PIN'i taşır ve etiketi tarayan herkes düğümle eşleşebilir. Yalnızca adresi yazdırmak için yazdırma sayfasındaki **PIN'i ekle** seçeneğini kapatın. PIN hiçbir zaman metin olarak yazdırılmaz ve uygulama PIN'i asla ayarlamaz ya da değiştirmez. Ağ üzerinden bağlı bir düğüm ya da rastgele PIN ile ya da hiç PIN olmadan eşleşen bir düğüm PIN'siz bir kod alır.

Eşleştirme yöntemini değiştirmek ya da Bluetooth'u kapalı gelen bir düğüm için açmak amacıyla **Ayarlar → Cihaz yapılandırması → Bluetooth** yolunu açın. Bkz. [Ayarlar — Cihaz ve kullanıcı](settings-radio-user). Daha fazla bilgi için meshtastic.org üzerindeki [Bluetooth yapılandırması](https://meshtastic.org/docs/configuration/radio/bluetooth) sayfasına bakın.

Bağlantı kartının altındaki bölümlü düğme satırı olan bağlantı türü seçicisini kullanarak Bluetooth, Ağ ve USB arasında geçiş yapın (aynı anda yalnızca biri etkindir):

![Bluetooth, Ağ ve USB gösteren bağlantı türü seçicisiyle Bağlantılar ekranı](../../assets/screenshots/connections_transport_filters.png)

Bluetooth LE olmayan donanımda seçici **Bluetooth** seçeneğini gizler; USB ana bilgisayarı olmayan donanımda ise **USB** seçeneğini gizler. Geriye yalnızca **Ağ** kalırsa seçici gizlenir.

> 💡 **İpucu:** Düğümünüz görünmüyorsa, başka bir telefona bağlı olmadığından ya da menzil dışında olmadığından emin olun.

Ekran, uygulama tarafında taramayı engelleyen her şeyi, çözüm önerisiyle birlikte gösterir:

| Ne görürsünüz | Ne anlama gelir |
|---|---|
| **Yakındaki cihazlar** isteyen bir kart | İzin verilmemiş. **İzin ver** onu ister; Android artık sormayı bıraktığında düğme **Ayarları aç** olur. |
| **Bluetooth kapalı** | Adaptör devre dışı — kart Bluetooth ayarlarını açar. |
| **Bluetooth taraması için konum hizmetleri de gerekli** | Yalnızca Android 11 ve eskisi: izin verilmiş ama sistemdeki konum düğmesi kapalı. |
| Kart yok ve başlığın altında **Bluetooth cihazı görülmedi** | Bu tarafta taramayı engelleyen bir şey yok. Düğüm menzil dışında, kapalı ya da başka yerde bağlı. |

Açıklama tarama denetiminde değil, o karttadır: bir kez reddettikten sonra **Bluetooth cihazlarını tara** öğesine dokunmak Android'e doğrudan yeniden sorar.

### Bağlantı durumu

Gezinme çubuğundaki **Bağlan** sekmesinin simgesi bağlantı durumunu renkle gösterir:

| Simge | Durum | Açıklama |
|------|-------|-------------|
| 🟢 | Bağlı | Düğüme etkin bağlantı. Rozet kullanılan bağlantı türünü gösterir: Bluetooth, Wi-Fi ya da USB |
| 🟠 | Bağlanıyor | Bağlanıyor, düğümün yapılandırmasını ve düğüm listesini yüklüyor ya da bir kopmadan sonra bir sonraki denemeye geri sayımla yeniden bağlanıyor |
| 🔴 | Bağlı değil | Etkin bağlantı yok ya da uygulama bir hatadan sonra denemeyi bıraktı. Yeniden denemek için **Bağlan** öğesine dokunun |
| 🟡 | Cihaz uyku modunda | Güç tasarrufu yapan bir düğüm uykuya geçmek için Bluetooth bağlantısını kesti. Uygulama düğümün uyanıp yeniden bağlanmasını bekliyor, hata vermiyor |

Uygulamanın modellediği dört durum bunlardır. "Cihaz uyku modunda" güç tasarrufu yapılandırmalarında normaldir ve bir işlem gerektirmez.

Bağlanırken bir durum göstergesi mevcut bağlantı durumunu gösterir — denemeyi bırakmak için **Bağlanmayı durdur** öğesine dokunun:

![Bağlanma durumu](../../assets/screenshots/connections_connecting.png)

Durum satırı devam eden adımı gösterir: önce cihaza bağlanma, ardından yapılandırmanın ve düğüm listesinin yüklenmesi. Yarım saniyeden kısa süren bir adım atlanır, göz kırpma gibi görünmez. Bir kopmadan sonra bir sonraki denemeye kadar geri sayım yapar. **Bağlanmayı bekliyor** ifadesi, uygulamanın başka bir bölümünün bağlantıyı kullandığı anlamına gelir; örneğin USB üzerinden bir donanım yazılımı güncellemesi. Bağlantı, o bittiğinde başlar. Bir deneme başarısız olduğunda altındaki satır nedenini söyler:

| Mesaj | Ne yapmalısınız |
|---|---|
| Cihaz bulunamadı | Düğümü açın ve yaklaşın. |
| Bağlanılamadı | Düğümü başka bir uygulamadan ya da cihazdan ayırın. Aksi halde yaklaşın ya da Bluetooth ayarlarınızdan düğümü unutup yeniden eşleştirin. |
| Cihaz eşleştirme istiyor | Sistem sorduğunda eşleştirin; PIN'i düğümün ekranında ya da varsa sabit PIN'i girin. |
| Cihaz bağlantıyı reddetti | Genellikle eşleştirme eksiktir: yeniden deneyin ve istendiğinde PIN'i girin. |
| Eşleştirme başarısız | PIN'i kontrol edin ve yeniden eşleştirin. |
| Bağlantı koptu | Yaklaşın. Uygulama denemeye devam eder. |
| Bluetooth kapalı | Açın. Android 11 ve eskisinde mesaj, taramanın orada gerektirdiği konum hizmetlerini de adıyla anar. |

Platformun kendi hata metni karta değil, uygulama günlüğüne gider.

Bağlandığınızda bağlantı kartı düğümün adını ve firmware sürümünü, Bluetooth üzerinden sinyal gücünü ve LoRa modem ön ayarını ile bölgesini gösterir; örneğin "Uzun menzil - Hızlı · Türkiye". Özel modem ayarları olan bir düğüm, ön ayar yerine **Özel** gösterir. Ön ayar satırına dokunarak LoRa ekranını açın.

Henüz bir düğüm seçilmediyse bağlantı kartında **Cihaz seçilmedi** yazar. Listelenecek bir şeyi olmayan bir bölüm, başlığının altında bunu bir ipucuyla söyler:

| Bölüm | Gösterdiği |
|---|---|
| Bluetooth | **Bluetooth cihazı görülmedi** ve "Cihazın menzilinde olduğunuzdan emin olun." Başlıktan bir tarama başlatın. |
| Ağ | **Ağ cihazı görülmedi** ve "Cihazla aynı ağa bağlı olduğunuzdan emin olun." Yalnızca hiçbir şey keşfedilmemişse ve **Son ağ cihazları** boşsa gösterilir. **Cihazı elle ekle…** altında kalır. |
| USB | **USB cihazı algılanmadı** ve "Seri iletişim için USB veri kablosuyla bir cihaz bağlayın." Tarayıcıda **Seri cihaz eklenmedi**, **Seri cihaz ekle…** öğesine işaret eder. |

### Bluetooth sorun giderme

- **Düğüm bulunamadı:** Bluetooth'u kapatıp açın. Android 11 ve eskisinde sistemin konum hizmetlerinin de açık olduğunu kontrol edin. Bu sürümler, bunlar olmadan tarama sonucu döndürmez.
- **Bluetooth taraması başlatılamadı:** Yeniden deneyin; tekrarlarsa Bluetooth'u kapatıp açın.
- **Bağlantı kopuyor:** Düğüme yaklaşın; parazitleri kontrol edin.
- **Eşleştirme başarısız ya da tamamlanmadı:** **Yakındaki cihazlar** izninin verildiğini kontrol edin, sonra yeniden eşleştirin.
- **Eşleştirme reddedildi:** Cihazı Android Bluetooth ayarlarında unutun ve yeniden deneyin.
- **Tekrarlanan denemelerden sonra kararlı bağlantı kurulamadı:** Uygulama üç başarısız el sıkışmadan sonra denemeyi durdurdu. Burada sürekli hata veren bir düğüm genellikle yeniden bağlanırken çöküyordur. Düğümü kapatıp açın, sonra yeni bir deneme için **Bağlan** sekmesinde ona dokunun.

## USB seri

USB bağlantısı kablolu bir alternatiftir; masaüstünde ya da Bluetooth yokken kullanışlıdır.

### Kurulum

1. Düğümünüzü telefonunuza USB veri kablosuyla bağlayın. Yalnızca şarj kablosu veri hatlarını taşımaz ve böyle bir kabloyla bağlı düğüm listede hiç görünmez.
2. Uygulama USB izni ister. **İzin ver** öğesine dokunun.
3. Bağlantı otomatik olarak kurulur.

> ℹ️ **Not:** USB bağlantıları Android cihazlarda OTG desteği gerektirir.

### USB sorun giderme

- **USB izni reddedildi:** Düğümü çıkarıp yeniden takın. Android yeniden bağlanırken tekrar sorar.
- **Listede düğüm yok:** Kablonun yalnızca güç değil veri taşıdığını ve telefonun OTG desteklediğini kontrol edin.

## TCP/IP (Ağ)

Bazı ağ düğümleri Wi-Fi/Ethernet bağlantısını destekler; yerel ağınız üzerinden TCP tabanlı bağlantılara izin verir. Önce düğümü ağınıza bağlayın. Düğüme Bluetooth ya da USB ile bağlanın, **Ayarlar → Cihaz yapılandırması → Ağ** bölümünü açın ve **Wi-Fi seçenekleri** altında **WiFi etkin** seçeneğini açıp **SSID** ve **Parola** alanlarını doldurun. Ağ ekranı yalnızca donanımı Wi-Fi ya da Ethernet destekleyen düğümlerde görünür. Düğüm bir adres aldığında geri dönüp ağ üzerinden bağlanın.

### Ağ üzerinden bağlanma

1. Düğümün telefonunuz ya da masaüstünüzle aynı yerel ağda olduğundan emin olun.
2. **Bağlan** sekmesinde bağlantı türü seçicisinden **Ağ** seçin.
3. Düğümü iki yoldan biriyle seçin:
   - **Ağ cihazlarını tara**: Yerel ağda kendini duyuran düğümleri (mDNS / `_meshtastic._tcp`) otomatik bulmak için bunu açın. Bulunan cihazlar listede görünür; bağlanmak için birine dokunun.
   - **Cihazı elle ekle…**: Düğümün IP adresini (ya da ana bilgisayar adını) ve bağlantı noktasını (varsayılan: `4403`) girin ya da aşağıda anlatıldığı gibi WebSocket üzerinden erişmek için bir `ws://` ya da `wss://` URL'si girin.
4. Daha önce kullanılan ağ adresleri, yeniden bağlanmak için **Son ağ cihazları** altında hatırlanır (birini kaldırmak için basılı tutun).

### WebSocket

Yazılımı WebSocket telefon API'sini sunan bir düğüm `/api/v1/ws` adresinde yanıt verir. Yayınlanmış firmware bunu henüz sunmaz. Adresini `ws://192.168.1.50` ya da `wss://meshtastic.local:9443` gibi bir URL olarak girin. Yol varsayılan olarak `/api/v1/ws` olur ve bağlantı noktası URL'nin içine yazılır, bu yüzden bağlantı noktası alanı kullanılmaz. Düğümler uygulamanın güvenmediği kendinden imzalı bir sertifika kullanır; bu yüzden Android'de ve masaüstünde `ws://` ile bağlanın.

Düğümün `/api/v1/ws` adresinde hiçbir şey yoksa uygulama, firmware'inin WebSocket bağlantılarını henüz desteklemediğini ve firmware'i güncellemeniz ya da TCP üzerinden bağlanmanız gerektiğini söyler. Düğüm bağlantıyı başka bir nedenle reddederse ya da adresin yolu farklıysa, uygulama yolun `/api/v1/ws` olduğunu ve düğümün firmware'inde WebSocket API'sinin bulunduğunu kontrol etmenizi söyler. Uygulama, düğümün TCP API'si olan `4403` bağlantı noktasındaki bir WebSocket adresini ve şeması bağlantı noktasına uymayan adresi reddeder: TLS'in firmware tarafından sunulduğu `443` ya da `9443` bağlantı noktalarında `ws://` kullanılamaz. Yalnızca şemanın ya da ana bilgisayarın harf büyüklüğü farklı olan ya da varsayılan bir bağlantı noktası (`ws://` için `80`, `wss://` için `443`) kullanan adresler aynı cihazdır.

Ağ keşfi mDNS kullanır; bu yalnızca telefonunuz ve düğüm aynı alt ağdayken çalışır. Telefon hiç Wi-Fi'da değilse uygulama, ağ taramasının hiçbir şey bulamayabileceği konusunda uyarır. Android 17 ve daha yenisinde uygulama, yalnızca keşfetmek için değil, kendi Wi-Fi'nizdeki bir düğüme ulaşmak için bile **Yerel ağ izni** ister; bu yüzden adresi elle yazmak, reddedilmiş bir izni aşmaz. İzni Ağ bölümündeki karttan ya da **Ayarlar** içindeki **İzinler** bölümünden verin. Genel bir adresteki ya da bir VPN üzerinden erişilen düğüm izin gerektirmez.

### TCP ne zaman kullanılır

- Düğüm aynı yerel ağdaysa
- Simüle edilmiş bir düğümle test ediyorsanız
- Bluetooth'un parazit sorunları olduğu ortamlarda

### mPWRD-OS için Wi-Fi kurulumu

**Ayarlar → mPWRD-OS için Wi-Fi kurulumu** ayrı ve daha dar kapsamlı bir araçtır. Wi-Fi kimlik bilgilerini Bluetooth üzerinden yalnızca **mPWRD-OS** cihazlarına, kendi protokolleriyle gönderir. Sıradan bir ağ düğümünde Wi-Fi'yi yapılandırmaz. Android, masaüstü ve web'de kullanılabilir.

1. Ekranı açın ve uygulama Bluetooth üzerinden arama yaparken bekleyin, ardından listedeki cihazınıza dokunun. Her satırda cihazın adı ve sinyal gücü, platformun bildirdiği yerlerde Bluetooth adresi gösterilir (Android ve Linux'taki masaüstü). macOS, iOS ve tarayıcıda platform adresi gizler, bu yüzden adına göre seçin. Cihaz listede yoksa **Yeniden tara** öğesine dokunun. Tarayıcıda **Cihaz seç** tarayıcının kendi listesini açar.
2. Bir cihazı adresiyle belirten bir bağlantı önce o adresi ve **Bağlan** ile **İptal** düğmelerini gösterir. Adresi cihazdaki adresle karşılaştırın, sonra **Bağlan** öğesine dokunun. Platform adresleri bildirmiyorsa bağlantı kullanılamaz: ekran bunu söyler ve cihazı siz seçersiniz.
3. **Ağları tara** öğesine dokunun, ardından **Kullanılabilir ağlar** listesinden bir ağ seçin ya da **Gizli ağ** seçeneğini açıp adı **Ağ adı (SSID)** alanına yazın.
4. **Parola** alanını doldurun ve **Uygula** öğesine dokunun.
Cihaz ağa katıldığında ekran **Cihaz bağlandı** ve **IP adresi** (cihaz bildirmediyse **IP kullanılamıyor**) gösterir; ayrıca varsayılan oturum açma bilgileri ve bir **SSH istemcisini aç** düğmesi içeren **Cihaz kurulumunu tamamla** kartı çıkar. Varsayılan kullanıcı adını ve parolayı değiştirmek için SSH ile oturum açın.

Tarama **Ağ bulunamadı** derse ya da tamamen başarısız olursa, telefonu cihaza yaklaştırın ve yeniden tarayın. **Wi-Fi yapılandırması uygulanamadı** görünürse parolayı kontrol edip yeniden deneyin.

## İlk bağlantıdan sonra

Bağlı olmak, iletim yapabilmek anlamına gelmez.

Düğüm fabrikadan LoRa bölgesi ayarlanmadan çıkar ve siz ayarlayana kadar iletim yapmaz. Böyle bir düğüme ilk bağlandığınızda uygulama adım adım bir kurulum açar; **Bağlan** sekmesi ise bunu yeniden açan **Bölgenizi ayarlayın** kartını gösterir. Kurulum bir tanıtım sayfasıyla açılır (**İleri**, ya da çıkmak için **Şimdi değil**) ve bir özetten önce dört seçimde sizi yönlendirir:

1. **Bölge.** Bulunduğunuz bölgeyi listede arayın. Uygulama, dil ve bölge ayarlarınıza uyan bölgeyi önerir; onaylayın ya da başka birini seçin. Bir bölge seçilene kadar **İleri** kullanılamaz.
2. **Ön ayar.** Modem ön ayarı ağın menzilini ve hızını belirler; bir ağdaki herkes aynısını kullanır. **Kaydet** bölgeyi ve ön ayarı birlikte yazar. Firmware 2.8'den eski ise düğüm kaydettikten sonra yeniden başlar ve kurulum, yeniden bağlandığında devam eder.
3. **Ad.** Diğer kişilerin düğüm listelerinde ve haritalarında gördüğü adları girin. Bunu sunan firmware'de sayfada ayrıca bir **Durum mesajı** bulunur. **Kaydet** adları yazar; **Atla** kaydetmeden ilerler. Lisanslı operatörler bu sayfayı atlar.
4. **Yakındaki ağlar.** [Ağ işareti](discovery#mesh-i̇şareti) modülü olan bir düğümde, yakındaki ağlardan gelen davetleri almak için **Işaretleri dinle** seçeneğini açın, ardından duyduğunuz birinde **Katıl** ya da **Kanal ekle** öğesine dokunun.

Kurulum yalnızca bağlı olduğunuz düğüme yazar ve yalnızca o bağlantı sürdüğü sürece yazar. Kurulumu kapatırsanız uygulama o düğüm için kendiliğinden bir daha açmaz. Bölge ayarlandığında kart artık gösterilmez. **Ayarlar** ekranında kendi düğümünüz için bir satır vardır: bölge ayarlanana kadar **Cihazı kurun**, sonrasında **Cihaz ayarlarını düzenle** yazar.

Bölge ayarlandıktan sonra sekme, düğümün yalnızca alabildiğini de uyarır: **İletim kapalı** kartı "Bu cihaz alabilir ancak LoRa üzerinden hiçbir şey göndermez." yazar. Bu karta dokunarak LoRa ekranını açın ve **İletim etkin** seçeneğini yeniden açın. Ayarlanmamış bir bölge düğümün zaten iletim yapmasını durdurur; bu yüzden uygulama önce onu söyler ve bölge ayarlanana kadar iletim kartını göstermez.

Bu kartlar yalnızca bağlı olduğunuz düğüm için, yönetilen modda değilken ve ayarları yazılabilirken görünür.

Daha fazla bilgi için bkz. [Ayarlar — Cihaz ve kullanıcı](settings-radio-user#lora-yapılandırması).

### Şeffaf mod

Şeffaf moddaki bir düğüm, meshtasticd gibi başka bir programın radyosudur. Ham LoRa çerçevelerini o programa iletir ve başka hiçbir şey yapmaz; bu yüzden mesajlaşma, konumlar, düğüm güncellemeleri ve uzaktan yönetim uygulamadan çalışmaz.

Şeffaf modu açık olan bir düğüme bağlandığınızda uygulama iki seçenekli bir bildirim gösterir:

- **Kapat** şeffaf modu temizler ve diğer tüm LoRa ayarlarını olduğu gibi bırakır. Bu, düğümü radyosu olarak kullanan her ana bilgisayarı durdurur. Düğüm ayarın kapalı olduğunu onayladığında uygulama başarılı olduğunu bildirir. Düğüm hâlâ açık olduğunu bildirirse ya da yanıt vermezse bildirim bunu söyler ve **Yeniden dene** seçeneğini sunar.
- **Açık bırak** bildirimi kapatır. Bağlantı sürdüğü müddetçe **Bağlantılar** sekmesinde **Şeffaf mod açık** kartı kalır; bildirimi yeniden açmak için buna dokunun. Bildirim, düğüme bir sonraki bağlandığınızda da tekrar gelir.

Şeffaf mod açıkken mesaj yazma alanı, gönderimin kapalı olduğunu söyleyen bir satırla değiştirilir; yeniden gönderme ya da tepki aynı nedenle reddedilir. Bir bildirime yazdığınız yanıt da reddedilir ve bildirim nedenini gösterir.

Ayarı **Ayarlar → LoRa** ekranında, bağlı olduğunuz düğüm için **Gelişmiş** kartından da değiştirebilirsiniz. Orada kapatmak da aynı şekilde onaylanır: bildirim ayarı geri okur ve sonucu bildirir. Açmak da onaylanır: kayıt, düğüm şeffaf modun açık olduğunu bildirdiğinde tamamlanır. Şeffaf modu desteklemeyen firmware ayarı yok sayar ve kayıt bunu söyler.

Kanallarınızı bir bağlantı veya QR kodundan değiştirmek ya da bir yapılandırma dosyasını içe aktarmak, nod üzerindeki şeffaf modu olduğu gibi bırakır.

## Uyarlanabilir bildirimler

Android 16 ve daha yenisinde **Ayarlar**'da bilgi bölümünün hemen üstünde bir **Uyarlanabilir bildirimler** satırı bulunur (uygulamanın bildirim yönetiminin yanında). Durum çubuğuna ve hizmet bildirimine seçtiğiniz tek bir şeyi koyar:

- **Ağ durumu:** düğümünüzle ilgili her şey — bağlantı, çevrimiçi düğüm sayısı, okunmamış mesajlar, pil, çalışma süresi, kanal yükü ve hava süresi, trafik (gönderilen, alınan, hatalı, yinelenen, iletilen), gürültü seviyesi ve donanım yükü: işlemci (CPU), RAM, flash, PSRAM ve Wi-Fi sinyal gücü (düğümün bildirdiği ne varsa). Durum çubuğu çevrimiçi düğümleri gösterir, örneğin `5/12`.
- **Bir düğümü izle:** seçtiğiniz düğümün pili, sinyali, rolü, kanal yükü ve hava süresi, trafiği, işlemci ve bellek yükü (son gönderdikleri), en son ne zaman duyulduğu, atlamaları ve düğümünüze uzaklığı. Durum çubuğu pilini gösterir ya da pil bildirmiyorsa en son ne zaman duyulduğunu gösterir. Düğümü, önce favoriler, sonra en son duyulanlar olacak şekilde bir listeden seçin ya da adına göre arayın.

Başlatmak, diğerine geçmek ya da durdurmak için satıra dokunun. Aynı anda yalnızca biri çalışır ve siz başlatana kadar kapalıdır. Bir düğümün ayrıntılarında **Uyarlanabilir bildirimlerde izle** öğesi o düğümü doğrudan izlemeye başlatır.

Biri çalışırken satır neyi gösterdiğini söyler ve bir **Durdur** düğmesi taşır; hizmet bildirimi de bir **Uyarlanabilir bildirimleri durdur** eylemi taşır. İkisi de onu bitirir ve radyoyu bağlı bırakır; bildirim normal bağlantı durumuna ve ağ istatistiklerine döner.

Bağlantı koptuğunda, düğüm geri gelene kadar çalışmaya devam eder ve bağlantı durumunu gösterir. Bağlantıyı kesmek, düğüm değiştirmek ya da izlenen düğümü silmek ya da yok saymak bunu durdurur. Satır uygulama için uyarlanabilir bildirimlerin kapalı olduğunu söylerse, Android sistem ayarlarında izin verene kadar bunu sıradan bir bildirim olarak gösterir.

## Yeniden bağlanma davranışı

Uygulama açıldığında son seçtiğiniz düğüme yeniden bağlanır. Bağlantı türünü istediğiniz zaman **Bağlan** sekmesinden değiştirebilirsiniz.

Bir düğüm aynı anda tek bir WebSocket bağlantısına hizmet eder. Başka bir uygulama onu alırsa ("Bu cihazın WebSocket bağlantısını başka bir uygulama aldı") ya da düğüm çok büyük bir mesaj yüzünden bağlantıyı kapatırsa, uygulama ağ geri geldiğinde bile kendiliğinden yeniden bağlanmaz. Geri almak için **Bağlan** sekmesinden yeniden bağlanın.

Bağlantıyı kesmek için **Bağlan** sekmesindeki bağlantı kesme düğmesine dokunun:

![Düğümün bağlantısını kesme](../../assets/screenshots/connections_disconnect.png)

## Hızlı Ayarlar kutucuğu

Android'de Hızlı Ayarlar'a bir **MT_SW_APP** kutucuğu ekleyebilirsiniz: bildirim gölgesini aşağı çekin, düzenle (kalem) düğmesine dokunun ve kutucuğu yerine sürükleyin.

- **Bağlı** — kutucuk açıktır ve düğümünüzün kısa adını gösterir. Bağlantıyı kesmek için dokunun; bu, **Bağlan** sekmesindeki bağlantı kesme düğmesiyle aynıdır.
- **Bağlanıyor** — kutucuk açıktır ve "Bağlanıyor" yazar. İptal etmek için dokunun.
- **Bağlı değil** ya da **Cihaz uyku modunda** — kutucuk kapalıdır. Son seçtiğiniz düğüme yeniden bağlanmak için dokunun.
- **Cihaz seçilmedi** — bir düğüm seçmek için kutucuğa dokunun; bu **Bağlan** sekmesini açar.

Bağlantıyı kesmek seçili düğümü unutur; bu yüzden bağlantı kesildikten sonra kutucuk **Bağlan** sekmesini açar. Android uygulamanın arka planda yeniden bağlanmasına izin vermezse, kutucuk bunun yerine uygulamayı açar ve bağlantı oradan başlar. Telefon kilitliyse kutucuk önce kilidi açmanızı ister.

## Masaüstü bağlantıları

Masaüstünde (Linux/macOS/Windows) uygulama şunları destekler:
- **Bluetooth (BLE)** — Kable kitaplığı üzerinden; macOS, Linux ve Windows'ta çalışır
- **USB seri** — birincil kablolu bağlantı yöntemi
- **TCP/IP** — ağa bağlı düğümler için ya da `ws://` URL'si ile [WebSocket](#websocket)

Platforma özgü ayrıntılar ve klavye kısayolları için [Masaüstü uygulaması](desktop) sayfasına bakın.

## Web bağlantıları

Web uygulaması cihaza tarayıcının kendi Bluetooth ve seri API'leri üzerinden, ağda ise [WebSocket](#websocket) ile ulaşır; bu yüzden sunduğu şey tarayıcıya bağlıdır:

| Bağlantı türü | Çalıştığı yerler |
|---|---|
| Bluetooth | Windows, macOS, ChromeOS ve Android'de Chrome, Edge ve Opera. Linux'ta Chrome için `chrome://flags/#enable-experimental-web-platform-features` gerekir. |
| USB seri | Bilgisayarda Chrome, Edge ve Opera. |
| Ağ | Her tarayıcı; WebSocket telefon API'sini sunan bir düğüme. Tarayıcı `4403` bağlantı noktasında TCP bağlantısı açamaz. |

Seçici yalnızca bu tarayıcının sahip olduğu bağlantı türlerini gösterir; bir kart neyin eksik olduğunu ve hangi tarayıcılarda bulunduğunu söyler. Firefox ve Safari'de ne Bluetooth ne de seri vardır; bu yüzden yalnızca **Ağ** sunarlar.

- **Bluetooth:** **Bluetooth cihazlarını tara** tarayıcının cihaz seçicisini açar. Orada bir düğüm seçmek seçimin kendisidir ve uygulama hemen bağlanır. Eşleştirme isteyen bir düğüm, sistemin düğümün ekranındaki ya da sabit PIN'i sormasına yol açar.
- **USB seri:** Tarayıcı, bu sitenin kullanmasına izin verdiğiniz bağlantı noktalarını listeler; bu yüzden takılı bir düğüm kendiliğinden görünmez. **Seri cihaz ekle…** tarayıcının bağlantı noktası seçicisini açar; seçici, düğümlerin kullandığı USB seri çiplerine ve kartlarına göre filtrelenir ve seçtiğiniz bağlantı noktasına bağlanır. **Tüm seri bağlantı noktalarını göster…** aynı seçiciyi filtresiz açar. Tanınan bir kart RAK4631 gibi adıyla, diğer bağlantı noktaları ise çip ya da USB kimliğiyle gösterilir.
- **Ağ:** **Cihazı elle ekle…** bir `ws://` ya da `wss://` URL'si ya da çıplak bir ana bilgisayar adı alır. TLS'in firmware tarafından sunulduğu `443` ya da `9443` bağlantı noktasındaki çıplak bir ana bilgisayar `wss://` ile, `80` bağlantı noktasındakiler `ws://` ile bağlanır; diğer bağlantı noktalarında sayfa `https://` ile açıldıysa `wss://`, aksi halde `ws://` kullanılır. meshtasticd'de düz `HTTPPort` yalnızca düğümün kendisinde dinler, `HTTPBindAll` ayarlanmadıkça; bu yüzden `9443` bağlantı noktasını kullanın. IPv6 adresi köşeli parantez içine yazılır, örneğin `[fd00::1]`. Tarayıcıda ağ taraması yoktur. `wss://` adresi için önce düğümün sertifikasını kabul etmeniz gerekir: bir sekmede `https://` ve düğümün adresini ve bağlantı noktasını açın, örneğin `https://192.168.1.50:9443`, ve uyarıyı kabul edin. `https://` ile açılan bir sayfa bir düğüme ilk kez ulaştığında Chrome yerel ağ erişimine izin vermeyi ister; bazı tarayıcılar böyle bir sayfadan `ws://` adresini engeller, bu yüzden orada `wss://` kullanın. Tarayıcı bir WebSocket'in neden başarısız olduğunu sayfaya söylemez; bu yüzden uygulamanın mesajı denediği adres için neyi kontrol etmeniz gerektiğini listeler.

## İlgili konular

- [Başlarken](onboarding) — ilk açılış kurulumu ve izinler
- [Ayarlar — Cihaz ve kullanıcı](settings-radio-user) — Bluetooth, bölge ve ağ yapılandırması
- [Mesajlar ve kanallar](messages-and-channels) — düğüm bağlandıktan sonra ilk mesajınızı gönderin
- [Düğümler](nodes) — ağınızda kimlerin olduğunu görün
- [Masaüstü uygulaması](desktop) — masaüstüne özgü bağlantı ayrıntıları
- [Desteklenen cihazlar](https://meshtastic.org/docs/hardware/devices) — meshtastic.org üzerinde uyumlu düğümlerin tam listesi
