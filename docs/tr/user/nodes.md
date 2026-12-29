---
title: Düğümler
parent: Kullanım Kılavuzu
nav_order: 4
last_updated: 2026-12-22
description: Browse, filter, and sort mesh nodes — view details, signal quality, roles, and quick actions.
aliases:
  - node-list
  - mesh-nodes
  - peers
  - hop-histogram
  - remote-shell
  - terminal
---

# Düğümler

Düğümler ekranında ağınızda görünen her düğüm listelenir.

## Düğüm listesi

Düğüm listesinde düğümünüzün duyduğu her düğüm görünür, şunlar dahil:
- **Düğüm adı** — düğümün uzun adı ya da ona verdiğiniz görünen ad (bkz. [Görünen adlar](#görünen-adlar))
- **Kısa ad** — 4 karakterlik tanımlayıcı
- **Sinyal kalitesi** — SNR, RSSI ve kalite sözcüğü; yalnızca düğümünüzün doğrudan duyduğu düğümlerde gösterilir. Tam düzende, bir atlama üzerinden ulaşılan düğüm burada atlama sayısını gösterir; yalnızca MQTT üzerinden duyulan düğüm ikisini de göstermez
- **Son duyulma** — son iletişimden bu yana geçen süre
- **Mesafe** — tahmini mesafe (konumlar paylaşılıyorsa)
- **Yükseklik** — düğümün son konumundan alınan yükseklik; yalnızca o konum yükseklik içeriyorsa gösterilir
- **Pil** — uzak düğümün pil seviyesi (telemetri açıksa)

### Listede neyin görüneceğini seçme

Listenin iki yoğunluğu vardır; bunu **Ayarlar → Düğüm Düzeni** bölümünde seçersiniz. **Tam** düğümün bildirdiği her alanı gösterir ve bildirmediklerini gizler. **Kompakt** ekrana daha fazla düğüm sığdırır ve alanları siz seçersiniz — **Güç**, **Son Duyulma Zamanı**, **Göreli Son Duyulma Zamanı**, **Mesafe ve Yön**, **Atlama Sayısı**, **Sinyal (Yalnızca Doğrudan)**, **Kanal** ve **Cihaz ve Rol**. **Çevre Ölçümleri** anahtarı iki yoğunlukta da geçerlidir. Anahtarların üstündeki önizleme, ekrandan çıkmadan önce etkisini gösterir.

### Her düğümün altındaki ek veriler

Her düğümün altındaki ek satır üç parçadan oluşur; bunları **Ayarlar → Düğüm düzeni** bölümünde açarsınız:

- **Çevre ölçümleri** — sensörden gelen gerilim ve akım (çevre ya da güç telemetri paketinden; pil yüzdesinin yanındaki gerilim tekrarlanmaz) en üstte, altında da tüm hava durumu sensörleri (sıcaklık, nem, basınç, rüzgâr, yağmur, ışık, UV ve diğerleri). Gerektiği kadar satır alır.
- **Ek istatistikler → Eter** — kısa etiketlerle (**Yalnızca simgeler** açıksa etiketsiz). Atlama sayısı olan düğümde bunlar yalnızca simge olarak, "Atlama" satırının sağ tarafında, ek satır açmadan gösterilir: kanal kullanımı ve hava süresi (sizin düğümünüz bunları zaten daha yukarıda gösterdiği için diğer düğümler için) ve gürültü tabanı (ayarlandıysa LNA düzeltmesiyle).
- **Ek istatistikler → Paketler** — sağ kenarda ayrı bir satır: TX, RX, B (hatalı), D (yinelenen) ve Yönl. (yönlendirilen).
- **Ek istatistikler → Donanım** — sağ kenarda ayrı bir satır: CPU, kullanılan bellek (RAM), flash ve PSRAM ile düğümün Wi-Fi sinyal gücü.

Üç istatistik seçeneğinin hepsi varsayılan olarak açıktır. Yalnızca düğümün paketlerindeki en yeni veri gösterilir; geçmiş ya da canlı ölçüm yoktur. Son pakette bir değer yoksa, değer önceki bir paketten alınır. Düğümün göndermediği alanlar gizlenir.

Görünüm: **Sayfalar** (her seferinde bir sayfa; sayfalar kendiliğinden değişir, sağa ya da sola kaydırarak elle değiştirebilirsiniz ve bu, otomatik değişimi bir süre durdurur) ya da **Hepsi birden**. **Yalnızca simgeler (etiket yok)** anahtarı düzenden bağımsız çalışır ve ayrıca düğüm kartından atlama ve kanal etiketlerini de kaldırır (tam düzende); yanındaki (i) düğmesi simgeleri açıklar. Ayarlardaki önizleme tüm anahtarların etkisini aynı anda gösterir.

### Düğüm durumu göstergeleri

| Gösterge | Anlamı |
|-------|---------|
| Yeşil son duyulma zamanı | Düğüm son 2 saat içinde duyuldu |
| Düz son duyulma zamanı | Düğüm 2 saatten uzun süredir duyulmadı |
| Turuncu son duyulma zamanı ve üstü çizili sinyal simgesi | Düğümünüzün LoRa ayarları değiştiğinden beri duyulmadı, bu yüzden buradan ulaşılamaz |
| Üstü çizili ad | Yok saydığınız düğüm |
| ⭐ Favori | Favori olarak işaretlediğiniz düğüm. |

Ayrı bir "uzakta" kademesi yoktur, ancak turuncu ulaşılamaz durum yeşil durumdan önce gelir: düğüm çevrimiçi
olabilir ama mevcut ayarlarınızda yine de ulaşılamaz olabilir. Yalnızca MQTT üzerinden bilinen düğümler asla
ulaşılamaz olarak gösterilmez. Turuncu durum, düğümünüzün 2.8.1 ya da daha yeni bir firmware sürümünde
çalışmasını gerektirir; bu, düğümlerin mevcut LoRa ayarlarında hangilerini duyduğunu ilk bildiren sürümdür.

### Listedeki pil renkleri

Düğüm listesindeki pil seviyesi renklidir, böylece güç durumunu bir bakışta görürsünüz. Renkler uygulamanın her yerindekiyle aynıdır:

| Renk | Pil seviyesi | Anlamı |
|-------|---------------|---------|
| Altın | %50 ve üzeri (ya da harici güç) | İyi |
| Kırmızı | %20 ile %49 arası | Orta: şarj etmeyi düşünme zamanı |
| Mor | %20'nin altında | Düşük: düğüm yakında ağdan düşebilir |

Harici güçte (adaptör, güneş paneli) olan düğüm tam şarjlı görünür.

### Ağ sağlığı ve renkler

**Ağ sağlığı** ekranı tüm düğümlerin durumunu birlikte gösterir. En üstte, iyi durumdaki düğümlerin payını gösteren bir halka, her durumdaki düğüm sayısını ve kaçının çevrimiçi olduğunu gösteren bilgiler bulunur. Her sekmenin (Güç, Sinyal, Eter, Çevre, Kaynaklar, Trafik, Komşular) simgesi, o sekmedeki en kötü düğümün renginde görünür.

| Renk | Anlamı |
|-------|---------|
| Altın | İyi |
| Kırmızı | Orta |
| Mor | Zayıf |
| Beyaz (açık temada siyah) | Çok zayıf |
| Gri | Değerlendirmek için veri yok |

Her sekmedeki sınırlar:

- **Güç**: iyi: %50 ya da üzeri, ya da harici güç; orta: %20-49; zayıf: %5-19; çok zayıf: %5'in altı.
- **Sinyal**: bir düğümün rengi, LNA düzeltmesi ayarlıysa uygulandıktan sonra gürültü tabanına (noise floor) göre belirlenir: -100 dBm altı iyi; -100 ile -90 dBm arası orta; -90 ile -80 dBm arası zayıf; -80 dBm ve üzeri çok zayıf. Listedeki büyük sayı tam olarak bu gürültü tabanıdır. SNR (grafiklerde, özetde ve raporda) düğüm listesindeki gibi, radyonun preset'ine ve ayarlarına göre değerlendirilir, bkz. [MT_SW sinyal ölçerinin çalışma biçimi](signal-meter).
- **Eter** (kanal kullanımı): iyi: %15'in altı; orta: %15-25; zayıf: %25-40; çok zayıf: %40 ve üzeri.
- **Komşular**: iyi: 3 ya da daha fazla; orta: 2; zayıf: 1; çok zayıf: 0.
- **Çevre, Kaynaklar, Trafik**: renkli bir değerlendirme yoktur; kart veri bildiren düğüm sayısını gösterir.

**Yalnızca sorunlar** düğmesi yalnızca zayıf ya da çok zayıf değerlendirilen düğümleri tutar. Üst çubuktaki (i) düğmesi, seçili sekme için bu renkleri ve sınırları hatırlatır.

Bir düğüme dokunmak onun ayrıntılarını açar. Orada aynı verileri dört biçimde görebilirsiniz: **Çizgi** (renkli bölgelerle), **Gösterge**, **Çubuklar** ve **Isı haritası**. Pil, SNR ve kanal kullanımı için ayrıca bir **Her durumda geçirilen süre** şeridi vardır. Üst çubuktaki **Özet** simgesi, grafiklerle birlikte genel bir ağ özeti açar; bunu paylaşabilir ya da PDF, HTML sayfası, Markdown, metin ya da CSV olarak kaydedebilirsiniz.

### Düğüm rolleri

Düğümler, ağdaki davranışını etkileyen farklı rollerle yapılandırılabilir:

| Rol | Açıklama |
|------|-------------|
| Client (İstemci) | Standart son kullanıcı düğümü |
| Client Base (İstemci Temel) | Favori düğümlerin trafiğini Router Late önceliğiyle, diğer tüm trafiği İstemci gibi işler |
| Client Mute (Sessiz İstemci) | Alır ama yeniden iletmez |
| Client Hidden (Gizli İstemci) | Client Mute gibi, ayrıca düğüm listesinden gizlenir |
| Router (Yönlendirici) | Mesaj iletmeye öncelik verir; yönlendirmek için uyanık kalır |
| Router Late (Geç Yönlendirici) | Altyapı düğümü; diğer tüm modlardan sonra yalnızca bir kez yeniden yayınlar (ek kapsama sağlar) |
| ~~Router Client~~ | ⚠️ **Kullanımdan kaldırıldı** (firmware 2.3.15'te kaldırıldı) — artık seçilemez; bunun yerine Router ya da Client kullanın |
| ~~Repeater~~ | ⚠️ **Kullanımdan kaldırıldı** (firmware 2.7.11'de kaldırıldı) — artık seçilemez; bunun yerine Router kullanın |
| Tracker (İzleyici) | Düzenli aralıklarla konum bildirmek için optimize edilmiş |
| Sensor (Sensör) | Telemetri bildirmek için optimize edilmiş |
| TAK | TAK sistemleriyle çalışır (CoT gönderir/alır) |
| TAK Tracker (TAK İzleyici) | Yalnızca TAK konum bildirimi |
| Lost and Found (Kayıp ve Bulunan) | Kayıp bir düğümü bulmaya yardımcı olmak için, düzenli aralıklarla konumunu varsayılan kanalda metin mesajı olarak gönderir |

### Rol seçme

Çoğu kullanıcı varsayılan **Client** rolünde kalmalıdır. Başka bir rol düşünün:

- **Router** — Sabit, yüksek ve güvenilir güce sahip bir yerde (çatı, tepe) bir düğümünüz varsa. Yönlendiriciler, başkaları için mesajları iletmek üzere sürekli uyanık kalır ve ağ kapsamını genişletmek için şarttır. Pilli el cihazlarında Router kullanmayın.
- **Router Late** — Her paketi yalnızca bir kez yeniden yayınlayan, ama bunu yalnızca diğer tüm yönlendirme modları sırasını aldıktan sonra yapan bir altyapı düğümü. Birincil yönlendiricilerle yarışmadan yerel kümelere ek kapsama sağlar.
- **Client Base** — Favori düğümlerinizden gelen ve giden trafiği Router Late önceliğiyle işler (bu mesajların ek iletim kapsamı almasını sağlar), diğer her şeyi normal bir İstemci gibi işler.
- **Client Mute** — Ağ trafiğini almak ama iletime katkıda bulunmamak istediğinizde. Yalnızca izleme yapan düğümler için ya da yoğun bölgelerde tıkanıklığı azaltmak için kullanışlıdır.
- **Tracker** — Tek amacı GPS konumunu yayınlamak olan (örneğin bir araç, evcil hayvan ya da varlık) gözetimsiz bir düğüm. Pili korumak için yayınlar arasında uyur.
- **Sensor** — Çevresel telemetri (sıcaklık, nem, hava kalitesi) bildiren gözetimsiz bir düğüm. Güç profili Tracker'a benzer.
- **TAK / TAK Tracker** — Yalnızca ATAK/WinTAK sistemleriyle çalışmak gerekiyorsa. Ayrıntılar için bkz. [TAK entegrasyonu](tak).

> 💡 **İpucu:** Ağ en iyi, düğümlerin çoğu **Client** ya da **Router** olduğunda çalışır. Çok fazla Client Mute düğümü ağın dayanıklılığını azaltır; yoğun bir bölgede çok fazla Router ise tıkanıklığa yol açabilir. Pratik bir kural: bölgenizdeki her 5-10 İstemci için bir Yönlendirici.

### Güvenlik göstergeleri

Her düğümün adının yanında, düğüm listesinde tek bir güvenlik simgesi bulunur. Ne anlama geldiğini öğrenmek için dokunun ve o pencerede tam açıklama için **Tüm anlamları göster** seçeneğini seçin. Ayrıntı ekranı aynı durumu kelimelerle gösterir: aynı pencereyi açan bir **Güvenlik** satırı olarak.

| Simge | Anlamı | Gösterildiği durum |
|------|-----------|-----------|
| Yeşil onay kalkanlı kişi | **Doğrulanmış kişi** — bu düğümün anahtarını, kişi QR kodlarını değiştirerek yüz yüze doğruladınız; kimliği onaylanmıştır. Listedeki en güçlü güven. Bağlı düğümünüz de bu simgeyi taşır | Her firmware sürümünde |
| Yeşil onay kalkanlı düğümler simgesi | **İmzalı düğüm** — bu düğüm yayınlarını kimlik anahtarıyla imzalar; kimliği zaman içinde tutarlıdır, ama siz onu yüz yüze doğrulamadınız. Firmware 2.8'de simge, imzalı bir yayın duyulmadan önce yalnızca sürüm numarasından görünür | Firmware 2.8 ya da daha yeni, ve düğümünüzün imzalı yayınını doğruladığı her düğüm |
| 🔒 Yeşil kilit | **Açık anahtar şifrelemesi**: bu düğüm için bir açık anahtar kayıtlı ve eşleşiyor; bu nedenle bu düğüme doğrudan mesajlar şifrelidir, düğümünüz lisanslı değilse | Firmware 2.8'den önce ya da bildirilmiş sürüm yoksa |
| 🔓 Sarı açık kilit | **Açık anahtar yok**: bu düğüm için açık anahtar alınmadı; bu nedenle düğümünüz lisanslı değilse ona doğrudan mesaj gönderilemez. Bir tane istemek için düğüm ayrıntı sayfasında **Kullanıcı bilgisi iste** seçeneğini kullanın | Firmware 2.8'den önce ya da bildirilmiş sürüm yoksa |
| Üstü çizili anahtar (kırmızı) | **Açık anahtar uyuşmazlığı** — bir anahtar kaydedildikten sonra bu düğüm için farklı bir anahtar geldi. Güvenmeden önce inceleyin | Her firmware sürümünde |

Firmware 2.8 ya da daha yeni çalışan her düğüm yayınlarını imzalar; bu nedenle bu firmware'de imzalı durum temel durumdur ve kilitler gösterilmez.

Doğrudan mesajlar açık anahtar şifrelemesi kullanır; bu yüzden düğümünüzün bir mesaj gönderebilmesi için karşı düğümün açık anahtarına ihtiyacı vardır. Kanal şifrelemesine geri dönmek yerine gönderimi reddeder. Lisanslı (Ham) bir düğümün anahtara ihtiyacı yoktur: hiç şifrelemez, bu nedenle doğrudan mesajları şifresiz gider ve yalnızca lisanslı bir düğüm bunları kabul eder. Anahtarlar düğüm bilgisinin içinde gelir; bu yüzden açık kilit genellikle o düğüm düzgün şekilde duyulduğunda kendiliğinden kaybolur.

Uyuşmazlık, zaten sahip olduğunuz anahtarın yerine geçmez. Uygulama kaydettiği ilk anahtarı tutar ve yeni olanı firmware'in yaptığı gibi reddeder; böylece yanlış ya da kötü niyetli bir düğüm bilgisi, bir kişiyle şifreli mesajlaşmayı sessizce bozamaz. Düğümün ayrıntı sayfası her iki anahtarı da gösterir: **Kayıtlı açık anahtar** ve **Yeni açık anahtar**; birine dokunup basılı tutarak kopyalayabilirsiniz.

Firmware 2.8'de düğüm numarası açık anahtardan türetilir, ama belirli bir numara üreten bir anahtarı üretmek kolaydır; bu yüzden eşleşen bir numara hiçbir şeyi kanıtlamaz. İki anahtar da aynı düğüm numarasını üretiyorsa, uyarı bunu belirtir.

Herhangi birine güvenmeden önce iki anahtarı da düğümün sahibiyle karşılaştırın. Sahip yeni anahtarı onayladıktan sonra — örneğin 2.8 öncesi bir firmware'de düğümü sıfırladıktan sonra — cihazınıza bağlıyken düğüme dokunup basılı tutun, **Kaldır** seçin ve iki düğümün anahtarları yeniden değiştirmesine izin verin. Bunu daha erken yaparsanız, düğümünüz hangi anahtarı önce duyarsa ona güvenir; bu da sahibinin anahtarı olmayabilir.

## Hızlı işlemler

Düğüm listesinden şunları yapabilirsiniz:
- Ayrıntı sayfasını görmek için bir düğüme **dokunun**
- Hızlı işlemler için **dokunup basılı tutun**:
  - **Mesaj**, doğrudan mesaj açmak için
  - **Görünen adı ayarla**, düğüme [yerel bir ad](#görünen-adlar) vermek için
  - **Favorilere ekle** ya da **Favorilerden çıkar**
  - **Bildirimleri sessize al** ya da **Sesi aç**; yalnızca kendi düğümünüz firmware 2.7.18 ya da daha yeni bildirdiğinde görünür
  - **Rota izleme**, bu **N s içinde Rota izleme** olarak okunur ve herhangi bir rota izleme isteğinden sonra 10 saniye boyunca devre dışı kalır
  - **Pusulayı aç**, konumu olan bir düğüm için
  - **Ağ görünümünü aç**, konumu olan bir düğüm için, [AR ağ görünümünü](map-and-waypoints#ar-mesh-görünümü) destekleyen bir telefonda
  - **Yok say** ya da **Yok sayılanlardan çıkar**
  - **Kaldır**

Bir düğüm yok sayıldığında, favori, mesaj, rota izleme ve kaldırma işlemleri devre dışıdır.

Bunun yerine **kendi düğümünüze** dokunup basılı tutarsanız, yalnızca şu işlemleri içeren kendi menüsünü görürsünüz; her biri yalnızca düğüm bağlıyken görünür:

- **Durumu güncelle**, Durum Mesajı alanına imleç yerleştirilmiş olarak Kullanıcı ayarları ekranını açar. Durum Mesajı modülü dahil firmware 2.7.20 ya da daha yeni bir sürüm gerektirir. Alanın kendisi için bkz. [Ayarlar — Cihaz ve Kullanıcı](settings-radio-user).
- **Adı düzenle**, [Ayarlar - Cihaz ve Kullanıcı](settings-radio-user) ekranını açar; burada düğümünüzün herkese yayınladığı adı değiştirirsiniz.
- **Kişiyi paylaş**, firmware 2.6.8 ya da daha yeni bir sürümde [kişi penceresini](#kişi-paylaşma) açar.

## Kişi paylaşma

Bir düğümün ayrıntı ekranında, o düğüm için bir bağlantı ve QR kodu oluşturmak üzere **Kişiyi paylaş** seçeneğine dokunun. Aynı penceredeki **Bağlantıyı paylaş**, QR kodunu resim olarak ekleyen Android paylaşım sayfasını açar; böylece gönderdiğiniz kişi kodu başka bir ekrandan okutabilir (bilgisayarda bunun yerine **QR kodunu kaydet** kodu PNG olarak kaydeder). **NFC etiketine yaz** kişiyi yazılabilir bir NFC etiketine kaydeder, **Kopyala** ise panoya koyar. Bu pencere açık ve önünüzdeyken telefon aynı bağlantıyı herhangi bir NFC okuyucuya da sunar; böylece biri etiket kullanmadan, telefonunu sizinkine dokundurarak kişiyi alabilir.

Kendi kişinizi bu şekilde paylaşmak, onu yüz yüze doğrulanmış olarak işaretler; bu nedenle onu içe aktaran kişi imzalı simge yerine **Doğrulanmış kişi** simgesini görür. Başkasının kişisini aktarmak yalnızca uygulamanızın onlar hakkında zaten kaydettiği bilgileri iletir.

### Ad etiketi yazdırma

Bluetooth'lu bir Android telefonda aynı penceredeki **Etiket yazdır** seçeneği, kişiyi 12 mm kesim etiketleri yüklü bir Niimbot D110 etiket yazıcısında ya da 50 mm genişliğinde kesim etiketleri yüklü bir Niimbot B1'de ad etiketi olarak yazdırır. Etiket, kişinin QR kodunu, kısa ve uzun adını ve düğüm kimliğini taşır. D110'da tek emojiden oluşan kısa ad sağda bir iğne gibi durur ve uzun ad büyük satır olur.

Yazdırma sayfası etiketin nasıl basılacağını gösterir. Rulonuza uyması için **Etiket uzunluğu** seçin: D110'da 30 mm ya da 40 mm (40 mm etikette bir başlık şeridi eklenir), B1'de 30 mm, 50 mm yuvarlak ya da 80 mm. B1, üst kenarında bir başlık şeridi bulunan bir kart basar; sol tarafta adlar ve düğüm kimliği, sağda QR kodu bulunur; 80 mm kart aynısıdır, yalnızca daha büyüktür. Yuvarlak etiketin üst kenarında şerit, şerit altında kısa ad ile QR kodu, onların altında da uzun ad ve düğüm kimliği bulunur. B1 bağlanana kadar sayfa etiketi D110 için düzenler; bundan sonra en son kullanılan yazıcıya göre düzenler. Yazıcıyı açın, açıksa Niimbot uygulamasını kapatın, ortaya çıktığında yazıcıya **Yazıcı** altında dokunun ve sonra **Yazdır**'a dokunun. Uygulama uzunluğu ve yazıcıyı hatırlar; sayfa açıkken yazıcı bir sonraki sefer açıldığında ona yeniden bağlanır. Yazıcının kendi Bluetooth bağlantısı vardır, bu yüzden düğümünüz bağlı kalır.

QR kodunu okunamayacak kadar yoğunlaştıracak uzun bir ad yalnızca kodun içinde kısaltılır, etikette değil. Etikete sığmayacak bir ad üç nokta (…) ile kesilir. Yazıcı durduğunda sayfa nedenini gösterir; örneğin kapak açık ya da etiket yok.

Başkasının kişisini eklemek için düğüm listesindeki içe aktarma düğmesini kullanın ve **Paylaşılan kişi QR kodunu tara**, **Paylaşılan kişiyi NFC ile tara** ya da **Paylaşılan kişi bağlantısını gir** seçeneğini seçin. Uygulama **Paylaşılan kişi içe aktarılsın mı?** diye sorarak onay ister ve kişi zaten listenizde varsa uyarır.

## Görünen adlar

Herhangi bir düğüme, düğüm listesinde, düğüm ayrıntılarında, mesajlarda, bildirimlerde, haritalarda ve düğüm izleyici widget'ında uzun adının yerine geçen yerel bir görünen ad verebilirsiniz. Bunu düğümün basılı tutma menüsünden (**Görünen adı ayarla**) ya da düğüm ayrıntılarındaki **Görünen ad** kartından ayarlayın. Boş bir ad kaydetmek adı temizler. Adlar en fazla 36 bayt UTF-8 olabilir; bu, Apple uygulamasıyla aynı sınırdır.

Avatar her zaman düğümün yayınladığı kısa adı gösterir. Görünen ad ayarlıyken, düğüm ayrıntıları adın altındaki **Uzun ad** satırında düğümün yayınladığı uzun adı gösterir; böylece gerçek ad okunabilir kalır.

Görünen adlar yalnızca bu cihazda saklanır. Asla ağa gönderilmez ya da başka bir uygulamaya verilmez; bu nedenle QR kodları, kişi paylaşımı, haritalı uygulamada bir konumu açma ve mesaj, düğüm veritabanı ve GPX dışa aktarımları her zaman düğümün gerçek adını kullanır. Uygulama yedeklerine görünen adlar dahildir, notlarla aynı şekilde. Bir düğümü kaldırmak, onun görünen adını da kaldırır.

Kendi düğümünüze de bir görünen ad verebilirsiniz; bunu **Görünen ad** kartından yaparsınız. Kendi düğümünüzün basılı tutma menüsündeki **Adı düzenle** öğesi ise farklı bir şey yapar: düğümünüzün herkese yayınladığı adı değiştirir.

## Filtreleme ve sıralama

### Metin arama

Düğümleri uzun ada, kısa ada, düğüm kimliğine (onaltılık ya da onluk) ya da durum mesajına göre süzmek için **Filtre** alanına yazın. Liste yazdıkça güncellenir ve alanın üstündeki satır çevrimiçi, gösterilen ve toplam düğüm sayısını sayar.

### Filtre anahtarları

Arama alanının sonundaki sıralama düğmesi, **Sırala** altında sıralama seçeneklerini ve **Filtrele** altında bu anahtarları içeren bir menü açar.

| Filtre | Açıklama |
|--------|-------------|
| **Çevrimdışı düğümleri gizle** | Yalnızca son 2 saat içinde duyulan düğümleri gösterir |
| **Yalnızca doğrudan düğümleri göster** | Yalnızca düğümünüzün LoRa üzerinden doğrudan duyduğu, aralarında hiç atlama olmayan düğümleri gösterir. MQTT üzerinden duyulan düğümler hariç tutulur |
| **Bilinmeyenleri dahil et** | Henüz kullanıcı bilgisi göndermemiş düğümleri gösterir. **Varsayılan olarak açıktır**, böylece bilgisi gelmeden önce duyulan bir düğüm görünür kalır; bunlar eksik olduğunu belirten bir rozet taşır ve kullanıcı bilgisi açık anahtar getirene kadar doğrudan mesaj alamaz; düğümünüz lisanslı değilse. Lisanslı bir düğüm ancak bu durumda mesajı kabul eder |
| **Altyapıyı hariç tut** | Altyapı rolündeki düğümleri gizler (Router, Router Late, Client Base ve eski Repeater düğümleri) ve rolü ne olursa olsun mesaj alamayan her düğümü |
| **MQTT'yi hariç tut** | Yalnızca MQTT internet köprüsü üzerinden duyulan düğümleri gizler |
| **Duyulmamış düğümleri gizle** | Düğümünüzün LoRa ayarları değiştiğinden beri duymadığı düğümleri gizler. Varsayılan olarak kapalıdır ve düğümünüz firmware 2.8.1 ya da daha yeni çalışmadıkça bir etkisi yoktur |
| **Yalnızca imzalı** | Yalnızca düğümünüzün imzalı yayınlarını gerçekten duyduğu ve doğruladığı düğümleri gösterir. Simgeden daha katıdır: 2.8 üzerindeki bir düğüm, imzalı bir yayın gelmeden önce firmware sürümüne göre imzalı görünür; eski firmware'de yüz yüze doğrulanmış bir kişi ise hiç imzalı değildir |
| **Yalnızca şifreli** | Şifreli doğrudan mesajın ihtiyaç duyduğu, eşleşen açık anahtarı kayıtlı düğümleri gösterir. Anahtar uyuşmazlığı olan düğüm hariç tutulur |
| **Yalnızca yok sayılan düğümleri göster** | Listeyi yok saydığınız düğümlerle değiştirir. Bu açıkken diğer tüm düğümler gizlenir ve listenin üstünde sizi geri götüren bir şerit görünür |

### Mevcut ayarlarınızda duyulmayan düğümler

Düğümünüzün LoRa ayarları değiştiğinde — farklı bir önayar, bölge ya da frekans aralığı — eski ayarlarla
duyulan düğümler listede kalır ama artık ulaşılamaz. Firmware 2.8.1 ya da daha yenisinde
uygulama bu düğümleri turuncu son duyulma zamanı ve üstü çizili sinyal simgesiyle işaretler; listenin
üstünde ise şu şeridi gösterir: **N düğüm mevcut LoRa ayarlarınızda duyulmadı**. Bu sayı
favorilerinizi, kendi düğümünüzü ve yalnızca MQTT üzerinden duyulan düğümleri dışarıda bırakır.

Şerit iki işlem sunar:

- **Koru** şeridi kapatır ve her düğümü yerinde bırakır. Uygulama bu düğümlerin her biri için seçimi
  hatırlar, bu yüzden şerit yalnızca korunmamış düğümler için geri gelir. Korunan bir düğüm düğümünüz
  tarafından yeniden duyulursa unutulur ve ayarlar sonra yeniden değiştiğinde yeniden sayılır.
- **Kaldır** onay ister, sonra şeridin saydığı her düğümü siler.

**Kaldır** toplu bir silme işlemidir ve geri alınamaz; bu nedenle eski ayarlara dönmeyi düşünüyorsanız
**Koru**'yu kullanın. Kaldırılan düğümler, düğümünüz onları yeniden duyarsa tekrar görünür.

**Duyulmamış düğümleri gizle** filtresi, hiçbir şeyi silmeden aynı gizlemeyi yapar.

### Sıralama seçenekleri

| Sıralama | Açıklama |
|------|-------------|
| **Son duyulma** | En son duyulan düğümler önce |
| **A-Z** | Düğümün uzun adına göre |
| **Mesafe** | En yakın düğümler önce (konum paylaşımı gerektirir) |
| **Atlama sayısı** | En az yönlendirme atlaması olanlar önce |
| **Kanal** | Kanal dizinine göre gruplanmış |
| **MQTT üzerinden** | MQTT ile düğüm tarafından duyulanlara göre gruplanmış |
| **Favori üzerinden** (varsayılan) | Önce favori düğümler, sonra diğerleri |

## Atlama başına düğümler

Düğüm listesi uygulama çubuğundaki atlama histogramı simgesine dokunarak **Atlama başına düğümler** grafiğini açın; bu, her atlama mesafesinde kaç düğüm olduğunu gösteren bir çubuk grafiktir (0 = doğrudan, 1 = bir yönlendirici uzakta, vb.). Grafiği son duyulma aralığına göre süzün — **Tümü**, **1 Saat**, **8 Saat** ya da **24 Saat** — böylece son bir saati daha uzun bir dönemle karşılaştırabilir ve yerel ağınızın ne kadar yoğun ve yayılmış olduğunu ölçebilirsiniz.

## Düğüm ayrıntısı

Bir düğüme dokunmak, kapsamlı bilgilerin olduğu ayrıntı görünümünü açar. Ölçümler ve telemetri hakkında tam bilgi için bkz. [Düğüm ölçümleri](node-metrics).

Sinyal kalitesi, modem önayarınıza göre değerlendirilir. Aynı SNR, uzun menzilli bir önayarda iyi, daha hızlı bir önayarda zayıf olabilir. Traceroute ve komşu bilgisi SNR renkleri de bu önayarı kullanır. RSSI metni kendi güç renklerine sahiptir; kalite değerlendirmesini yalnızca gürültü tabanı ölçümü de mevcutsa etkiler.

Ayrıntılar kartında düğümün kısa adı, rolü, durum mesajı, kimlikleri, son duyulma zamanı, atlama sayısı, çalışma süresi, SNR ve RSSI, en son hangi taşıyıcıyla duyulduğu, **Güvenlik** durumu ve açık anahtarı bulunur:

![Düğüm ayrıntı bölümü](../../assets/screenshots/nodes_detail_section.png)

Satır içi durum göstergeleri temel ölçümleri bir bakışta gösterir:

| Gösterge | Ekran görüntüsü |
|-----------|------------|
| Sinyal kalitesi | ![Sinyal](../../assets/screenshots/nodes_signal_info.png) |
| Pil seviyesi | ![Pil](../../assets/screenshots/nodes_battery_info.png) |
| Atlama sayısı | ![Atlamalar](../../assets/screenshots/nodes_hops_info.png) |
| Son duyulma | ![Son duyulma](../../assets/screenshots/nodes_last_heard.png) |
| Mesafe | ![Mesafe](../../assets/screenshots/nodes_distance_info.png) |

### Donanım desteği durumu

Düğümün donanımı tanındığında, ayrıntı görünümü cihazın adını gösterir ve destek durumunu işaretler. Bu bilgi uygulamadan değil, orijinal projenin cihaz kaydından alınır:

| İşaret | Anlamı |
| --- | --- |
| Rozet (yeşil) | **Desteklenen** — orijinal projenin aktif olarak desteklediği donanım |
| Anahtar (gök mavisi) | **Bağımsız üretici donanımı** — bağımsız bir üretici tarafından yapılmış ve test edilmiş; proje onu henüz öne çıkarmış olsun ya da olmasın kendi basamağında gösterilir |
| Doğrulanmamış (kırmızı) | **Topluluk tarafından desteklenen** — projenin aktif olarak desteklemediği donanım, eski kartlar dahil |

Etiket her zaman işaretin yanında durur; böylece durum yalnızca renkle aktarılmaz.

### 3B cihaz modeli

Meshtastic web yükleyicisinde düğümün donanımının 3B modeli olduğunda, ayrıntı ekranındaki cihaz resmi bir 3B rozeti taşır. Modeli tam ekran açmak için dokunun; burada sürükleyerek döndürebilirsiniz. Google Play sürümlerinde **Kendi alanında görüntüle** modeli ARCore ile gerçek bir yüzeye, gerçek boyutta yerleştirir; Android 10 ve üzerinde deklanşör düğmesi görünümü Resimler/MT_SW klasörüne kaydeder. FOSS ve masaüstü sürümleri modeli AR görünümü olmadan gösterir.

Model tarayıcıda ve iPhone ile iPad’de de döndürülebilir; orada da AR görünümü yoktur.

Muz düğmesi (**Ölçek için muz**), cihazın yanına gerçek boyutta bir muz koyar; hem model görüntüleyicide hem AR görünümünde. Muz 185 mm (7,3 inç) yüksekliğindedir, böylece cihazın ne kadar büyük olduğunu gösterir. Modeli her açtığınızda kapalıdır.

### Cihaz bağlantıları ("Bir tane istiyorum")

Düğümün donanımı tanındığında, ayrıntı görünümünde daraltılabilir bir **"Bir tane istiyorum"** bölümü görünür; bu bölüm o cihazı satın alabileceğiniz ya da hakkında daha fazla bilgi edinebileceğiniz yerlere bağlantı verir: satıcının ürün sayfası, ürün çeşitleri ve ülkenize göre süzülmüş bölgesel pazar yeri ilanları (AliExpress, Amazon ve desteklenen satıcılar gibi). Her bağlantı `msh.to` yönlendirme servisi üzerinden açılır. Eşleşen bağlantısı olmayan cihazlarda bu bölüm görünmez.

Her bağlantının tam ve taranabilir dizini **Ayarlar → Cihaz bağlantıları** altında da bulunur. Bu öğe, uzak bir düğüm için Ayarlar açıkken gizlenir.

Bazı bağlantılar ortaklık (affiliate) bağlantılarıdır. Bunu her iki yer de bağlantıların üstünde belirtir: ürün bağlantıları ortaklık bağlantısı olabilir ve satın alımlar Meshtastic'e komisyon kazandırabilir.

### Uzak kabuk

Düğümün **Yönetim** kartındaki **Terminali aç**, `meshtasticd` 2.8.2 ya da daha yeni çalışan bir Linux düğümünde, ağ üzerinden taşınan bir kabuk açar. Düğüm bunu yalnızca **Güvenlik → Yönetici anahtarı** listesinde açık anahtarı bulunan bir düğümden kabul eder; uzak yönetimin kullandığı liste de budur. Kabuk, düğümün işletmecisi `config.yaml` dosyasında `Security` altında `DMShell: true` ile açmadıkça kapalıdır. Uygulama, yoksa önce bir yönetici oturumu başlatır ve kartın başlığı bunun etkin olup olmadığını gösterir. Satır, uygulama düğümün firmware sürümünü bilmeden önce herhangi bir `meshtasticd` düğümünde görünebilir; eski bir düğüm kabuğu açılırken reddeder. Terminal pencerenin tamamını kaplar. Düğüm hiç yanıt vermezse, ekran bir dakika sonra bunu söyler; kabuğu kapalı olan düğüm hiç yanıt vermez.

Ağ saniyede birkaç yüz bayt taşır ve terminal buna göre tasarlanmıştır:

- Düğüm bir satırın ilk karakterini yankıladıktan sonra, yazdıklarınız imlecin yanında düğüm onları geri yankılayana kadar **altı çizili** görünür. Yankı yapmayan bir istemde, örneğin parolada, yazdığınız hiçbir şey gösterilmez; satır modunda komut kutusu metnini gizler ve geçmişe kaydetmez.
- Alt başlık ölçülen gidiş-dönüş süresini gösterir. Düğüm yanıt vermeyi bıraktığında, terminalin üstündeki bir satır son duyulduğu zamanı söyler.
- İki satır ek tuş, **ESC**, **TAB**, oklar, **HOME**, **END**, **PGUP** ve **PGDN** sunar. **CTRL** ve **ALT** yapışkandır: bir kez dokunursanız bir sonraki tuşa uygulanır, iki kez dokunursanız kilitlenir, üçüncü kez dokunursanız bırakılır. Çalışan bir komutu kesmek için **CTRL** ardından **c**'ye basın. Donanım klavyesinin Ctrl ve Alt tuşları normal çalışır.
- **⋮** menüsündeki **Satır modu** size bir komut kutusu verir: her komut tek bir iletimle gönderilir, **↑** ve **↓** düğüme sormadan önceki komutları geri çağırır ve çipler bir `meshtasticd` sunucusu için yaygın komutları önerir. Yoğun bir ağda kabuğu kullanmanın en ucuz yoludur.
- **⋮** menüsü ayrıca panodan yapıştırmayı ve yazı boyutunu değiştirmeyi sağlar.

Renkler, ilerleme satırları ve `clear` masaüstü terminalindeki gibi görünür. `vi` ya da `top` gibi tam ekran programlar her tuşta tüm ekranı yeniden çizer; ağ bunu taşıyamaz, bu yüzden terminal bunun yerine bir uyarı gösterir.

## Hiç düğüm görünmüyorsa

Düğümünüz başka bir düğümü duyana kadar liste boş kalır.

- **Cihaz bağlı değil** — uygulama bir düğüme bağlı değil. Bkz. [Bağlantılar](connections).
- **Düğümler aranıyor** — düğüm bağlı ve dinliyor, ama henüz bir şey gelmedi. Bölgesinin ve modem önayarının çevrenizdeki ağla eşleştiğini kontrol edin ve **Bilinmeyenleri dahil et** seçeneğini açık bırakın; böylece adını henüz göndermemiş bir düğüm yine görünür. Bkz. [Ayarlar — Cihaz ve Kullanıcı](settings-radio-user).
- Beklediğiniz bir düğüm eksik — filtre anahtarlarını kontrol edin. **Yalnızca doğrudan düğümleri göster**, **MQTT'yi hariç tut** ve **Altyapıyı hariç tut** her biri bir düğüm kategorisinin tamamını gizler.

## İlgili konular

- [Düğüm ölçümleri](node-metrics) — her düğüm için ayrıntılı telemetri panoları
- [Mesajlar ve kanallar](messages-and-channels) — bir düğüme doğrudan mesaj gönderme
- [Harita ve noktalar](map-and-waypoints) — düğüm konumlarını coğrafi olarak görme
- [Yerel ağ keşfi](discovery) — topoloji keşfi için rota izleme ve komşu bilgisi
- [Sinyal ölçer](signal-meter) — sinyal çubuklarının ne anlama geldiğini anlama
