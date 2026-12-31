---
title: Mesajlar ve Kanallar
parent: Kullanım Kılavuzu
nav_order: 3
last_updated: 2026-12-30
description: Send and receive messages, manage channels, configure encryption, search conversations, and use quick chat, reactions, and message actions.
aliases:
  - channels
  - direct-messages
  - messaging
  - conversations
---

# Mesajlar ve Kanallar

MT_SW iki iletişim biçimini destekler: **kanal yayınları** ve **doğrudan mesajlar**.

## Kanallar

Kanallar ortak iletişim gruplarıdır. Aynı kanal anahtarıyla yapılandırılmış tüm düğümler o kanaldaki mesajları okuyabilir ve gönderebilir.

### Varsayılan kanal

Her mesh düğümü varsayılan bir **LongFast** kanalıyla gelir. Bu kanal iyi bilinen bir varsayılan anahtarla şifrelenmiştir; bu yüzden aynı ön ayardaki herkes onu okuyabilir.

### Kanal güvenliği

Her kanalın yanında, ne kadar korunduğunu gösteren bir kilit simgesi vardır. Açıklamayı aynı uygulama içinde görmek için simgeye dokunun.

| Simge | Anlamı |
|------|---------------|
| Yeşil kapalı kilit | Kanal 128 bitlik veya 256 bitlik bir AES anahtarıyla güvenle şifrelenmiştir. |
| Sarı açık kilit | Kanal güvenle şifrelenmemiştir — hiç anahtar kullanmaz veya iyi bilinen bir bir baytlık anahtar kullanır — ve kesin konum taşımaz. |
| Kırmızı açık kilit | Güvenle şifrelenmemiştir ve kanal kesin konum verisi taşır. |
| Uyarı rozetli kırmızı açık kilit | Güvenle şifrelenmemiştir, kesin konum verisi taşır ve bu veriyi MQTT üzerinden internete yükler. |

Simgeyi yalnızca anahtar uzunluğu değiştirmez: 128 bitlik ve 256 bitlik bir anahtar da yeşil kilit gösterir.

> 🔒 **Güvenlik:** Özel iletişimler için her zaman benzersiz bir PSK yapılandırın. Varsayılan kanal yeni kullanıcıların mesh'i bulabilmesi için bilerek açık bırakılmıştır; ama hassas her şey için ayrı, şifreli bir kanal oluşturmalısınız.

### Kanal ekleme

1. Düğümünüze bağlanın. **Kanallar** satırı uygulamanın bağlantısı olana kadar soluk kalır — bkz. [Bağlantılar](connections).
2. **Ayarlar** bölümüne gidin, **Yapılandırma** altındaki **Kanallar** satırına dokunun.
3. Yeni kanal eklemek için **+** düğmesine dokunun. Düzenleyici yeni kayıtta açılır.
4. Kanal adını ve **PSK** değerini girin; kanalın MQTT yükleme ve indirmesini kullanıp kullanmayacağını seçin. Yeni bir kanala ad vermek sizin için taze bir 256 bitlik anahtar üretir; **PSK** yanındaki yenile simgesi bir tane daha üretir.
5. Düzenleyiciyi kapatmak için **Kaydet** düğmesine dokunun. Değişiklik şimdilik yalnızca telefonunuzdadır.
6. Değişiklikleri düğüme yazmak için kanal listesinin altındaki **Gönder** düğmesine dokunun. **İptal** veya **Gönder** dokunmadan ekrandan çıkmak onları atar.
7. İsteğe bağlı: kanalları erişmesi gereken kişilerle paylaşın — bkz. [Kanalları paylaşma ve içe aktarma](#kanalları-paylaşma-ve-içe-aktarma).

Var olan bir kanala dokunmak aynı düzenleyiciyi açar; burada adı, PSK değerini, MQTT yükleme ve indirmesini ve konum hassasiyetini değiştirebilirsiniz. Güvenle şifrelenmemiş bir kanalda **Hassas konum** devre dışı kalır ve hassasiyet kaydırıcısı 15 bitte durur. Firmware 2.7.13 veya daha yenisinde düzenleyicide ayrıca **Radyoda sessize al** seçeneği bulunur; kendi düğümünüz ve uzaktan yönetim için. Bu seçenek radyodaki kanal uyarılarını (zil, LED ve ekran) ve ona bağlı her uygulamadaki bildirimleri susturur; ancak kritik uyarılar veya sizi anan mesajlar hariç. Zil karakteri içeren bir mesaj, bu uyarılar açıksa yine radyonun zil uyarılarını tetikler. **Mesajlar** sekmesinde sessize alınmış bir kanal sessize alma simgesini gösterir ve **Bildirimleri sessize al** penceresi radyoda sessize alındığını söyler. Paylaşılan bir kanal kodu asla sessize alma bilgisi taşımaz; içe aktarma, uygulamanın en son düğümünüzden okuduğu sessize almaları korur. Bu ekrandaki her düzenleme — ekleme, düzenleme, silme veya bir kanalı yeni sıraya sürükleme — **Gönder** düğmesini bekler.

### Kanalları paylaşma ve içe aktarma

**Kanallar** ekranında düğümünüzdeki kanallar için bir QR kodu ve bağlantı göstermek üzere **Kanalları paylaş** düğmesine dokunun. Android'de bağlantıyı paylaşmak QR kodunu da bir resim olarak ekler. Masaüstünde **QR kodunu kaydet** kodu bir PNG olarak kaydeder; metin paylaşamayan bir tarayıcıda olduğu gibi. Kodu vermeden önce diğer kişinin düğümünde kodun ne yapacağını seçin:

- **Değiştir** kendi düğümlerindeki her kanalın üzerine sizin kanallarınızı yazar ve sizin LoRa ayarlarınızı uygular.
- **Ekle** onların kanallarını ve LoRa ayarlarını korur, sizinkileri sona ekler.

Bluetooth'lu bir Android telefonunda bu penceredeki **Etiket yazdır** kodu bir Niimbot D110 veya B1 etiket yazıcısında kanal etiketi olarak yazdırır; tıpkı bir [kişinin isim etiketi olarak yazdırılması](nodes#ad-etiketi-yazdırma) gibi. Etiket ilk kanalı, bölgesini ve ön ayarını yazar ve kodu taramanın kanalları eklediğini mi yoksa değiştirdiğini mi söyler. QR kodu etiketten taranamayacak kadar yoğun olan bir kanal grubu yazdırılmaz; yazdırmak için daha az kanal paylaşın.

Başkasının kanallarını almak için aynı ekrandaki içe aktarma düğmesini kullanın: **Paylaşılan kanal QR kodunu tara**, **Paylaşılan kanal bağlantısını gir** veya NFC'li bir telefonda **Paylaşılan kanalları NFC ile tara**. **Kanalları içe aktar** penceresi gelen kanalları listeler. **Değiştir** ile oluşturulmuş bir kod **Değiştir** seçili olarak açılır, **Ekle** ile oluşturulmuş bir kod ise yalnızca **Ekle** sunar; **Değiştir** ve **Ekle** denetimi yalnızca modu seçer: **Kanalları değiştir** veya **Kanalları ekle** düğmesine dokunana kadar düğümünüzde hiçbir şey değişmez. MQTT'ye veya MQTT'den mesaj ileten ya da konumunuzu paylaşan bir kanal, satırında bunu belirtir.

- **Değiştir** düğümünüzdeki kanalları kaldırır, sonra değişecek her LoRa ayarını listeler. Gönderme ve alma ile ilgili değişiklikler, örneğin iletimi kapatmak, kendi grubunda en başta gelir.
- **Ekle** düğümünüzün kanallarını ve LoRa ayarlarını korur, gelen kanallardan istediklerinizi seçmenize izin verir ve kaç kanal yuvasının dolu olduğunu gösterir. Seçim sığmazsa, kaç yeni kanalın işaretinin kaldırılması gerektiğini bir satır söyler. Yalnızca düğümünüz doluysa, üstündeki bir kanalın işaretini kaldırarak yer açabilirsiniz; bu durumda kırmızı bir satır kaç kanalınızın silineceğini söyler. Sizinkiyle aynı ada sahip ama farklı anahtarlı gelen bir kanal satırında işaretlenir.

Pencerenin başlığı ile **İptal** ve onay düğmeleri liste kaydırılırken görünür kalır. İçe aktarma başarısız olursa, örneğin düğüm bağlantısı kesildiği için, bir mesaj bunu söyler ve bir **Yeniden dene** düğmesi gösterir. Uygulama düğümünüzün kanallarını okuyana kadar pencere bunu söyler ve iki onay düğmesine de dokunulamaz.

Başka bir uygulamadan MT_SW'ye paylaşılan bir kanal bağlantısı tek başına açılırsa aynı **Kanalları içe aktar** penceresi açılır. Diğer paylaşılan metinler gönderilecek bir mesaj olarak açılır.

### Arşivlenmiş kanallar

Bir sohbet, kanalın işgal ettiği yuvaya değil, üzerinde yapıldığı kanala aittir. Bir kanal düğümünüzden ayrıldığında — farklı bir kanal QR kodu taradığınızda, bir kanalın anahtarını değiştirdiğinizde veya modem ön ayarını değiştirdiğinizde — sohbeti silinmez ve yuvayı alan şeyle birleştirilmez, **arşivlenir**.

Arşivlenmiş bir sohbet:

- ad olarak kanalın sahip olduğu adla **Kanallar** listesinde kalır; düğümünüzdeki kanalların altında, bir geçmiş simgesiyle işaretlenmiş olarak;
- tüm mesaj geçmişini korur ve normal şekilde aranabilir kalır;
- salt okunurdur — gönderemez, yanıtlayamaz veya tepki veremezsiniz, çünkü kanal artık gönderim yapabileceğiniz düğümde değildir ve paylaşım hedefi olarak da sunulmaz;
- tam olarak aynı kanalı yeniden eklediğinizde otomatik olarak geri döner ve mesajlarını canlı yuvaya geri taşır.

Modem ön ayarını değiştirmek de kanalı arşivler: ön ayar varsayılan bir kanalın kimliğinin parçasıdır, bu yüzden ne ad ne de anahtar değişmiş olsa bile **LongFast** ve **MediumFast** farklı kanallardır. Yalnızca bölgeyi değiştirmek hiçbir şeyi arşivlemez.

Arşivlenmiş bir sohbeti kalıcı olarak kaldırmak için sohbet listesinde sola kaydırın veya basılı tutup eylem çubuğundan silin.

## Doğrudan mesajlar

Doğrudan mesajlar (DM) belirli bir düğüme gider. İki düğüm de birbirinin ortak anahtarını tutuyorsa, düğümünüz mesajı diğer düğümün ortak anahtarıyla şifreler; böylece mesh'teki hiç kimse — kanalınızı paylaşan düğümler bile — okuyamaz. Lisanslı (Ham) bir düğüm asla şifrelemez: doğrudan mesajları şifresiz gider ve menzildeki herkes okuyabilir; yalnızca lisanslı bir düğüm bunları kabul eder.

Düğümünüz lisanslı değilse, DM gönderebilmesi için karşı düğümün ortak anahtarına zaten sahip olmalıdır. Anahtarlar düğüm bilgisinin içinde, düğümlerin periyodik olarak yaydığı bilgilerle yolculuk eder; bu yüzden o düğümden bir kez haber aldığınızda anahtar genellikle kendiliğinden gelir. Gelene kadar, kendi anahtar çiftine sahip bir düğüm (varsayılan) kanal şifrelemesine dönmek yerine gönderimi reddeder ve mesaj **Alıcı anahtarı kullanılamıyor** yazar.

Ortak anahtarlı bir sohbetin üst çubuğunda bir şifreleme simgesi bulunur. Yeşil kapalı kilit, doğrudan mesajın ortak anahtar şifrelemesiyle korunduğu anlamına gelir; üstü çizili kırmızı bir anahtar ise düğümün ortak anahtarının değiştiğini ve düğümünüzün sakladığıyla artık eşleşmediğini gösterir. Ayrıntılar için simgeye dokunun. Bu simge sohbetin şifrelemesini gösterir; bu yüzden düğüm listesindeki imzalı veya doğrulanmış rozetleri yerine, her firmware sürümünde kilitleri gösterir. Ortak anahtar şifrelemesi yerine kanal anahtarıyla şifrelenmiş gelen bir yanıt aynı sohbette kalır ve sinyal ayrıntılarının yanında sarı açık kilit taşır; o kanal anahtarına sahip herkes onu okuyabilir. Ayrıntılar için mesaja basılı tutun.

### Doğrudan mesaj gönderme

1. **Mesajlar** sekmesini açın ve bir sohbet seçin ya da düğüm listesinde bir düğümü basılı tutup **Mesaj** seçin.
2. Mesajınızı yazın ve **Gönder** düğmesine dokunun.

Donanım klavyesinde Enter mesajı gönderir, Shift+Enter yeni satır başlatır. Ekran klavyesindeki Enter tuşu her zaman yeni satır başlatır.

### Sohbet listesini yönetme

**Mesajlar** sekmesi sohbetlerinizi listeler. Her satır ihtiyacınız olanı bir bakışta gösterir ve doğrudan üzerinde işlem yapabilirsiniz:

- **Gönderilmemiş taslaklar kalır.** Bir sohbette yazıp göndermeden çıkarsanız metin, geri döndüğünüzde hâlâ oradadır. Satır, son mesaj yerine `Draft: …` olarak gösterir — gönderilmemiş bir taslak, satırın *sizin* yanıtınızı beklediğinin işaretidir.
- **Okunmamış rozeti.** Sohbeti açana kadar satırda bir sayı durur.
- **Sağa kaydırın, sessize alın** (tekrar kaydırarak sesi açın) ve **sola kaydırarak silin**. Kaydırma, siz açana kadar sessize alır. Silmeden önce sorulur; sessize alma ise **Geri al** içeren bir bilgi çubuğu gösterir. Bu sessize almalar telefonun kendi ayarlarıdır; radyoda sessize alınmış bir kanal, **[kanal düzenleyicisinde](#kanal-ekleme)** **Radyoda sessize al** seçeneğini kapatana kadar sessiz kalır.
- **Seçmek için basılı tutun**: bir veya birkaç sohbeti seçin, sonra eylem çubuğundan **Sabitle**, **Okunmadı olarak işaretle**, sessize alın veya hepsini birlikte silin. Eylem çubuğundaki sessize alma **Bildirimleri sessize al** penceresini açar; burada **8 saat**, **1 hafta** veya **Her zaman** seçebilir ya da **Sesi aç** diyebilirsiniz. Seçili her sohbet zaten sabitliyse **Sabitle**, **Sabitlemeyi kaldır** olur. Sabitlenmiş sohbetlerde bir sabitleme işareti bulunur ve kendi **bölümlerinin** en üstüne yükselir.
- **Listenin üstündeki (i) simgesi** kısa bir kılavuz açar: dokunma, basılı tutma ve kaydırmanın ne yaptığını, sessize almayı ve teslimat etiketlerinin anlamını anlatır.
- **Sessize alma süreleri her yerde aynıdır:** 1 saat, 24 saat, 2 gün, 1 hafta, 2 hafta, 1 ay veya her zaman (özel sohbetler, kanallar ve bir kanaldaki cihaz için). Eski 8 saatlik sessize almalar süreleri dolana kadar çalışmaya devam eder. Sessize alınmış mesajlar yine kaydedilir; yalnızca bildirimler ve ses kapanır.
- **Liste Kanallar ve Doğrudan mesajlar olarak ikiye ayrılmıştır**; her biri daraltılabilir bir başlığa sahiptir ve her biri bağımsız sıralanır — böylece sabitlenmiş bir doğrudan mesaj kendi bölümünde yükselir, Kanallar bölümünün üstüne çıkmaz.

### Sohbet balonları

Android 11 ve sonrasında bir mesaj bildirimi, yaptığınız her şeyin üstünde kalan yüzen bir **balon** olarak açılabilir. Bir sohbeti balona çıkarmak için bildirimdeki balon simgesine dokunun; Android seçimi sohbet başına hatırlar ve sistemin Balonlar ayarları bunların sunulup sunulmadığını belirler.

### Mesaj durumları

Bir durum etiketi yalnızca **kendi** giden mesajlarınızın altında görünür (başkalarından gelen mesajlarda durum etiketi yoktur):

| Durum | Anlamı |
|-------|---------|
| Gönderiliyor... | Kuyruğa alınmış veya düğümünüze teslim edilmiş, ama iki yönde de henüz sonuçlanmamış. İki aşama bu metni paylaşır, ama simge ve renk ilerledikçe değişir — kuyrukta sarı bir yükleme bulutu, düğümünüz mesajı aldığında mavi bir ok |
| Alıcıya teslim edildi | Doğrudan bir mesaj için onay geri geldi |
| Alıcıya teslim edildi · kanıtlandı | En güçlü onay. Onayda yalnızca alıcının üretebileceği bir kanıt vardı. Firmware 2.8.1 veya daha yenisi gerekir |
| Teslim kanıtı başarısız | Mesaj, yalnızca alıcının sahip olduğu anahtar olmadan onaylandı; bu yüzden onay alıcının mesajı aldığını göstermez |
| Mesh'e teslim edildi | Kanal yayını için mesaj mesh'e ulaştı (yayınların alıcı başına onayı yoktur) |
| Aktarıldı, alıcı tarafından onaylanmadı | Doğrudan bir mesaj için, bir uyarı renginde gösterilir — mesaj aktarıldı ama henüz onay geri gelmedi |
| SF++ zincirinde yönlendiriliyor… | Store & Forward Plus Plus zinciri tarafından yönlendiriliyor/tamponlanıyor |
| SF++ zincirinde onaylandı | SF++ zinciriyle teslimi onaylandı |
| Hata | Teslim başarısız — belirli nedeni görmek için duruma dokunun (bkz. [Teslim hataları](#teslim-hataları)) |

Gönderdiğiniz herhangi bir mesajın altındaki duruma dokunarak teslim ayrıntılarını açın. Başarısız bir mesaj veya **Aktarıldı, alıcı tarafından onaylanmadı** olarak işaretlenmiş bir doğrudan mesaj için, yeniden göndermek üzere **Yeniden gönder** seçin. Mesaj sohbetteki yerini korur ve durumu baştan başlar. **Kanal/anahtar uyuşmazlığı** veya **Mesaj gönderilemeyecek kadar büyük** için, ikinci bir deneme sorunu çözemeyeceği için, ya da arşivlenmiş bir sohbette **Yeniden gönder** sunulmaz.

Aynı pencere aktaran düğümü de adlandırır: kanal mesajı için mesajı aktaran düğümü, doğrudan mesaj için ise onayı geri aktaran düğümü, örneğin **Onay Ridge (0x5A) tarafından aktarıldı**. Bir paket aktarıcının düğüm kimliğinin yalnızca son baytını taşır; bu yüzden ad, uygulamanın bildiği düğümler arasındaki en iyi eşleşmedir ve yanlış olabilir. Aktarım kaydedilmemişse, onay doğrudan alıcıdan geldiyse veya düğümünüz onu MQTT üzerinden aldıysa satır görünmez. MQTT köprüsünden geçip sonra LoRa üzerinden düğümünüze ulaşan bir onay, düğümünüz firmware 2.7.5 veya daha yeniyse son LoRa aktarıcısının adını gösterir.

### Teslim hataları

Bir mesaj teslim edilemediğinde hata göstergesi neyin ters gittiğini gösterir:

| Hata | Anlamı | Ne yapmalı |
|-------|---------|------------|
| Rota yok | Hedef düğüme giden bir yol yok | Alıcı çevrimdışı olabilir veya mesh menzilinin dışında olabilir. Daha sonra deneyin ya da yaklaşın. |
| Radyo arayüzü yok | Göndermek için kullanılabilir radyo arayüzü yok | Düğümünüzün bağlı ve kullanılabilir olduğunu kontrol edin. |
| Mesh'e teslim edilemedi | Denemeler tükendi. Aynı etiket üç temel nedeni kapsar — bir aktarıcının reddetmesi (NAK), düz bir zaman aşımı ve yeniden iletim hakkının bitmesi. Bir aktarıcının zaten onayladığı bir mesaj, yeniden iletimleri tükendiğinde **Mesh'e teslim edildi** veya **Aktarıldı, alıcı tarafından onaylanmadı** olarak kalır | Yaklaşın, sinyali iyileştirin veya koşulların düzelmesini bekleyin. Belirli nedeni görmek için hataya dokunun. |
| Hız sınırı | Mesh çok hızlı göndermeniz nedeniyle sizi kısıtlıyor | Tekrar göndermeden önce bekleyin. |
| Yetkisiz | Hedef isteği reddetti | O düğüm için doğru kanala ve anahtarlara sahip olduğunuzu kontrol edin. |
| Alıcı anahtarınızı istiyor | Doğrudan mesaj şifrelemesi tamamlanamadı, çünkü karşı düğümün henüz sizin ortak anahtarınız yok | Düğüm bilgisini alışverişe verin — anahtar onunla birlikte gider. Yeni bir kişiye ilk DM'de yaygındır. |
| Alıcı anahtarı kullanılamıyor | Alıcının ortak anahtarına sahip değilsiniz | Onun düğüm bilgisinin gelmesini bekleyin veya yayınlamasını isteyin. |
| Şifreli mesaj gönderilemedi | Bu doğrudan mesaj için şifreleme başarısız oldu | İki düğümün de anahtar alışverişi yaptığını ve uyumlu firmware'de olduğunu doğrulayın. |
| Yönetici oturumu sona erdi | Uzaktan yönetim oturumunun süresi doldu | Yeni bir oturum başlatmak için uzak düğümün ayarlarını yeniden açın. |
| Yönetici anahtarı yetkili değil | Hedef düğüm yönetici anahtarınızı kabul etmiyor | Yönetici anahtarının iki düğümde de aynı olduğunu doğrulayın. |
| Kanal/anahtar uyuşmazlığı | Hedef kanal/anahtar eşleşmiyor | İki düğümün de aynı kanalı ve PSK'yı paylaştığını doğrulayın. |
| Mesaj gönderilemeyecek kadar büyük | Mesaj en büyük veri boyutunu aşıyor | Mesajı kısaltıp yeniden deneyin. |
| Uygulama yanıtı yok | Uygulama veya eklenti isteğe yanıt vermedi | Yeniden deneyin ya da hedef uygulamanın veya modülün durumunu kontrol edin. |
| Görev döngüsü sınırı | Bölgesel yayın süresi sınırına ulaşıldı | Görev döngüsü penceresinin sıfırlanmasını bekleyin. |
| Geçersiz istek | Bozuk veya geçersiz istek | Bu sürer ise uygulamayı güncelleyip yeniden başlattıktan sonra deneyin. |

> 💡 **İpucu:** Teslim hatalarının çoğu kendiliğinden düzelir. Bir düğüme aralıklı olarak ulaşılıyorsa mesh yeniden dener. Kalıcı **Rota yok** hataları için ara Yönlendirici düğümlerinin çevrimiçi olduğunu kontrol edin.

## Mesaj özellikleri

### Hızlı sohbet

Yazmanın pratik olmadığı durumlarda (eldiven, küçük ekran, acil durum) hızlı iletişim için önceden hazırlanmış mesajlar:

- Hızlı sohbet satırı siz açana kadar gizlidir. Bir sohbeti açın, üst çubuktaki taşma menüsüne dokunun, sonra **Hızlı sohbet menüsünü göster**'e dokunun. **Hızlı sohbet menüsünü gizle** satırı yeniden kaldırır.
- Satırda bir yerleşik öğe vardır: 🔔 uyarı zili. Zil karakteri içeren bir uyarı mesajı ekler; bunu destekleyen uygulamalar uyarı olarak işaretler. Satırdaki diğer her düğme sizin oluşturduğunuz bir öğedir.
- Kendi öğelerinizi aynı taşma menüsünden ekleyin, düzenleyin, sıralayın ve silin — **Hızlı sohbet seçenekleri**'ne dokunun.

![Hızlı sohbet seçeneği](../../assets/screenshots/messages_quick_chat.png)

Her hızlı sohbet öğesinin bir **Ad** alanı vardır — düğme etiketi, en fazla beş karakter, otomatik olarak büyük harf, mesaj metninden doldurulur — ve taşıdığı **Mesaj**. Bir anahtar düğmeye dokununca ne olacağını belirler. Yeni bir öğe **Hemen gönder** ile başlar; yani bir dokunuş mesajı hemen gönderir. Anahtarı kapatırsanız etiket **Mesaja ekle** olur; metni önce düzenlemeniz için giriş alanına koyar.

![Ad, mesaj ve hemen gönder anahtarı olan yeni hızlı sohbet penceresi](../../assets/screenshots/messages_edit_quick_chat.png)

### Mesajlarda arama

Arama, sohbet ekranından bir sohbetin tüm geçmişini kapsar:

1. Bir sohbet (kanal veya doğrudan mesaj) açın.
2. Üst çubuktaki **arama simgesine** dokunun.
3. **Mesajları ara…** alanına yazın. Arama siz yazarken çalışır ve o sohbetteki tüm kayıtlı mesajlara bakar.
4. Eşleşmeler arasında gezinmek için **N / M** sonuç sayacını ve **önceki / sonraki oklarını** kullanın; eşleşmeler sohbette vurgulanır.

![Sonuç sayacı ve önceki/sonraki oklarıyla mesaj arama çubuğu](../../assets/screenshots/messages_search_bar.png)

Arama, açtığınız sohbetin içinde kalır; diğer kanallara veya kişilere ulaşmaz. Telefonunuzda kayıtlı mesajlara bakar, bu yüzden çevrimdışıyken de çalışır.

### Mesaj filtresi

Sohbetin taşma menüsü, listelediğiniz kelimeleri içeren mesajları gizleyen mesaj filtresine de ulaşır. **Mesaj filtresi** ayarlarını açar, **N filtrelenmiş göster** bu sohbette gizlenenleri gösterir ve **Bu sohbette filtreyi kapat** filtreyi yalnızca bu sohbet için kapatır. Kelime listesi için bkz. [Ayarlar — Modüller ve yönetici](settings-module-admin).

### Mesaj balonları

Mesajlar sohbet balonları olarak görünür — gönderdikleriniz sağda, aldıklarınız solda. Her balon gönderenini, zaman damgasını ve teslim durumunu gösterir. Yanıtlar, yanıtın üstünde orijinal mesajın alıntılanmış bir önizlemesini içerir.

### Metin biçimlendirme

Mesajlar hafif satır içi **Markdown** destekler. Alınan mesajlarda biçimlendirme, sözdizimi karakterleri çıkarılmış olarak gösterilir:

| Tür | Sözdizimi | Görünümü |
|------|--------|------------|
| Kalın | `**bold**` | **kalın** |
| İtalik | `*italic*` | *italik* |
| Üstü çizili | `~~strike~~` | ~~üstü çizili~~ |
| Satır içi kod | `` `code` `` | eş aralıklı `code` |
| Bağlantı | `[label](https://example.com)` | dokunulabilir **etiket** |

Yazarken mesaj alanına odaklanın ve en az üç karakter yazın; giriş alanının altında bir **biçimlendirme araç çubuğu** belirir. Metni seçin ve bir stile dokunarak sarın (kaldırmak için tekrar dokunun); seçim yoksa bir stil imleç işaretçilerin arasına boş bir çift ekler. Bağlantı düğmesi bir URL girmek için bir pencere açar. Yazdıkça alan biçimlendirilmiş metni gösterir, ama gönderdiğiniz mesaj hâlâ Markdown karakterlerini içerir.

Biçimlendirme mesh üzerinde değişmez karakterler olarak taşınır; Apple istemcisinin gönderdiği baytların aynısı. Markdown'ı desteklemeyen istemciler (eski uygulamalar, sade firmware istemcileri) ham `**`/`~~` karakterlerini gösterir. URL'ler, e-posta adresleri ve telefon numaraları Markdown kullansanız da kullanmasanız da otomatik olarak bağlantıya dönüştürülür.

### Bahsetmeler

Yazarken bir düğümü anmak için `@` yazın — yazdıkça eşleşen kişileri bir seçici önerir. Alınan bir mesajda bahsetme, düğümün adını gösteren vurgulu bir çip olarak görünür; ona dokunduğunuzda doğrudan o düğümün ayrıntı sayfasına gidersiniz.

### Tepkiler

Mesajlara emojiyle tepki verin:
- Bir mesaja **basılı tutun** — veya iki kez dokunun — balonun üstünde hızlı bir tepki çubuğu açılır. Çubuğu açmak hiçbir şey göndermez.
- Çubuk soldan şunları gösterir: **Diğer mesaj işlemleri** (üç nokta), **Diğer tepkiler** (ekle), sonra en çok kullandığınız emojiler; en çok kullanılan ekle düğmesinin hemen yanındadır.
- Göndermek için çubuktaki bir emojiye dokunun; tam seçiciyi açmak için **Diğer tepkiler**'e dokunun, ya da göndermeden kapatmak için çubuğun dışında bir yere dokunun. Tepki gerçek bir mesh paketidir; yalnızca bir emoji seçtiğinizde gider.
- Tepkiler mesaj balonunun altında görünür
- Aynı mesaja birden fazla kullanıcı tepki verebilir
- Kendi mesajlarınıza veya başkalarının mesajlarına tepki verebilirsiniz
- Aynı çubuğu açmak için bir tepki rozetine dokunup basılı tutun
- Kimin tepki verdiğini görmek için bir tepki rozetine dokunun. Alınan bir tepki, onu aktaran düğümün adını gösterir; kendi tepkinizin teslim ayrıntıları ise gönderdiğiniz bir mesajla aynı şekilde aktarıcıyı adlandırır

![Bir mesajın altında görünen emoji tepki rozetleri](../../assets/screenshots/messages_reaction.png)

Tepkiler tam metin mesajlarından daha az mesh bant genişliği kullanır.

### Yanıtlama

Bir mesaja yanıt vermek için **mesajı sağa kaydırın** — yazma alanı o mesaj alıntılanmış olarak açılır.
Yanıt eşiğinin ötesine kaydırmak işlemi etkinleştirir; eşikten önce bırakırsanız mesaj geri döner ve hiçbir şey gönderilmez.
Yanıt ayrıca işlemler penceresindedir: basılı tutup **Diğer mesaj işlemleri**'ne dokunarak ulaşırsınız.

### Gün ayırıcıları

Mesajlar güne göre gruplanır. Her günün ilk mesajının üstündeki ayırıcı, en yeni iki gün için **Bugün** veya **Dün**, daha eski günler için tarihin kendisini yazar.

### En yeniye git

Bir sohbette geriye kaydırmak, en yeniye git denetimini ortaya çıkarır. Yukarıdayken mesajlar geldiğinde, denetim en son gönderenin adını gösterir ve diğer okunmamış mesajların sayısını ekler. Bu sayı mesaj sayısıdır, kişi sayısı değildir; tek bir kişiden beş okunmamış mesaj, onun adı **+4** olarak görünür.

### Mesaj işlemleri

Bir mesaja basılı tutun veya iki kez dokunun, hızlı tepki çubuğu açılır; sonra işlemler penceresini açmak için bu çubuktaki üç nokta simgesi olan **Diğer mesaj işlemleri**'ne dokunun. Emoji satırı pencerenin üstünde yer alır — tepkiler oradadır. Onun altında, gönderenin anahtarına karşı mesajın imzasını düğümünüzün doğruladığı mesajlarda **İmzalı · doğrulandı** görünür; mesajınız için gelen onay bir teslim kanıtı taşıdığında ise **Teslim kanıtlandı**, **Teslim kanıtı başarısız** veya **Teslim kanıtı denetlenmedi** görünür. Mesajın zaman damgası ve teslim durumu bunları izler; alınan bir mesajda da size onu aktaran düğüm görünür, örneğin **Ridge (0x5A) tarafından aktarıldı**. Doğrudan göndericisinden veya düğümünüzün MQTT üzerinden aldığı bir mesajda aktarıcı görünmez. MQTT köprüsünden geçip sonra LoRa üzerinden düğümünüze ulaşan bir mesaj, düğümünüz firmware 2.7.5 veya daha yenisi çalıştırıyorsa son LoRa aktarıcısını gösterir. Sonra bu işlemler gelir:

- **Yanıtla** — yanıtınızda mesajı alıntılar
- **Kopyala** — mesaj metnini panoya kopyalar
- **Çevir** — alınan bir mesajı cihaz dilinize çevirir ve orijinal ile çevrilmiş metin arasında geçiş yapar (yalnızca Google Play sürümü; cihaz içi çeviri kullanır). Bir dile ilk çeviride, bir kez indirilecek bir dil modeli sorulur ve boyutunu söyler; indirme bitince çeviri yapılır. İndirme başarısız olursa ya da mesaj zaten sizin dilinizdeyse uygulama çevirmek yerine bunu söyler
- **Seç** — çoklu seçimi başlatır, böylece birden fazla mesaja birlikte işlem yapabilirsiniz
- **Bu kanaldaki bu cihazdan gelen mesajları sessize al** — (yalnızca kanallarda, kendi mesajlarınızda değil) listeden bir sessize alma süresi seçin. Mesajlar yine kaydedilir ve görünür; yalnızca bildirimler ve ses kapanır, yalnızca o bir kanalda. Sessize alınmış cihazın adının yanında küçük bir hoparlör simgesi belirir ve aynı menü öğesi **Bu cihazın bu kanaldaki sesini aç** olur. Sessize alma uygulama yeniden başlatılsa da korunur
- **Sil** — mesajı bu telefondan kaldırır. Sohbetteki herhangi bir mesajda çalışır, sizin olsun ya da olmasın, ve başkasının düğümünden veya telefonundan kaldırmaz

### Mesaj önceliği

Uygulama yazdığınız her mesajı aynı, varsayılan öncelikle gönderir — seçebileceğiniz bir acil durum veya uyarı kademesi yoktur ve uygulamadaki hiçbir şey bir doğrudan mesajı kanal yayınının üstüne çıkarmaz. Aralarındaki her türlü önceliklendirme burada değil, firmware'de yapılır. (Uygulama kendi iç trafiğinin bazılarını, örneğin yönetici ve atlama izleme paketlerini, güvenilir veya arka plan olarak işaretler; ama bu, mesaj yazıcısından kontrol ettiğiniz bir şey değildir.)

### Mesaj sınırları

- **En büyük uzunluk:** 200 bayt (ASCII metin için yaklaşık 200 karakter)
- 200 baytlık sınır uygulama içi yazıcı için geçerlidir — mesh veri sınırının kendisi 233 bayttır, bu yüzden diğer göndericilerden gelen mesajlar (ör. Uygulama İşlevleri) biraz daha uzun gelebilir
- **Hız sınırı:** Mesh hava süresi adaletini uygular; yoğun mesaj trafiği kısıtlanabilir
- **Teslim:** Onay alınmazsa mesajlar otomatik olarak yeniden denenir

## En iyi uygulamalar

- Grup koordinasyonu için kanalları kullanın
- Özel kişiden kişiye iletişim için doğrudan mesajları kullanın
- Mesajları kısa tutun — mesh bant genişliği sınırlıdır
- Hassas iletişimler için şifrelemeyi yapılandırın

## İlgili konular

- [Düğümler](nodes) — bir düğüme dokunarak doğrudan mesaj başlatın
- [Ayarlar — Radyo ve kullanıcı](settings-radio-user) — kanal şifrelemesini ve ön ayarları yapılandırın
- [MQTT](mqtt) — kanal mesajlarını internete köprüleyin
- [Kanal yapılandırması](https://meshtastic.org/docs/configuration/radio/channels) — meshtastic.org üzerinde ayrıntılı kanal ayarları
