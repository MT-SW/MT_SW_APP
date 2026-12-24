---
title: Başlarken
parent: Kullanım Kılavuzu
nav_order: 1
last_updated: 2026-12-18
description: First-launch setup — permissions, onboarding flow, and next steps after connecting your node.
aliases:
  - first-launch
  - setup
  - intro
---

# Başlarken

Bu sayfa, MT_SW Android uygulamasının ilk açılış akışını, her iznin ne işe yaradığını ve bunları daha sonra nasıl yeniden gözden geçirebileceğinizi anlatır.

## İlk açılış

Uygulamayı ilk kez açtığınızda, uygulama temel izinleri ve ayarları yapılandıran bir tanıtım akışından sizi geçirir. Adımları sırayla tamamlayın ya da atlayın — burada hiçbir şey tek seferlik bir teklif değildir. Her izin, uygulama içindeki **Ayarlar** bölümündeki **İzinler** kısmından daha sonra gözden geçirilebilir ve verilebilir.

### Karşılama ekranı

Karşılama ekranı MT_SW'yi üç özellik satırıyla tanıtır:

| | |
|---|---|
| **Her Yerde Bağlı Kalın** | Hücresel servis olmadan, arkadaşlarınız ve topluluğunuzla şebekeden bağımsız iletişim kurun. |
| **Kendi Ağlarınızı Kurun** | Uzak bölgelerde güvenli ve güvenilir iletişim için özel mesh ağları kolayca kurun. |
| **Konumları İzleyin ve Paylaşın** | Konumunuzu gerçek zamanlı paylaşın ve entegre GPS özellikleriyle grubunuzu koordineli tutun. |

Kurulum akışında ilerlemek için **Başla** düğmesine dokunun.

![Karşılama ekranı](../../assets/screenshots/onboarding_welcome.png)

## İzinler

Uygulama kurulum sırasında birkaç izin ister. Her biri belirli bir amaca hizmet eder ve bazıları temel işlevsellik için gereklidir.

### Bluetooth izni

Bluetooth, telefonunuz ile bir mesh düğümü arasındaki birincil bağlantı yöntemidir. **Bluetooth** ekranı, bu iznin size neler sağladığını gösterir:
- **Keşif** — yakınınızdaki MT_SW cihazlarını bulun ve tanımlayın.
- **Yapılandırma** — cihaz ayarlarınızı ve kanallarınızı kablosuz olarak yönetin.

Android 12 ve sonrasında Android, **Yakındaki cihazlar** için bir kez sorar ve bu tek onay hem tarama hem bağlanma için yeterlidir. Bu izin olmadan USB ya da TCP bağlantılarını kullanmanız gerekir. Bluetooth LE desteği olmayan donanımda kurulum bu ekranı atlar.

### Konum izni

> ℹ️ **Not:** Android 12 ve sonrasında Bluetooth için konum gerekmez. **Android 11 ve daha eski sürümler** iki değil, Bluetooth ekranında tek bir konum adımı gösterir — bu sürümler Bluetooth taramasını bir konum yeteneği saydığı için uygulama "Yakındaki cihazlar" yerine Konum ister. İkinci kez sormak, Android'in iletişim kutusunu hiç göstermeyi bıraktığı noktaya yaklaştırır (Android 11'de ikinci bir reddetme; Android 10 ve daha eski sürümlerde "Bir daha sorma" kutusu). **Android 12 ve sonrasında** ikisi ayrıdır: "Yakındaki cihazlar" `neverForLocation` olarak bildirilir ve Konumu reddetmek, bir düğümü bulmanızı ya da bağlanmanızı engellemez.

MT_SW konumunuzu ayrıca şunlar için kullanır:
- Mesh haritasında konumunuzu göstermek
- Diğer düğümlere olan mesafeleri hesaplamak
- GPS koordinatlarınızı diğer mesh üyeleriyle paylaşmak (etkinse)

Android 12 ve sonrasında konumunuzu mesh ile paylaşmak için **Kesin** seçeneğini seçin: yaklaşık bir izin sizi yine haritada gösterir, ama konum paylaşımı kesin konum gerektirir.

**"Uygulamayı kullanırken"** iznini verin. Uygulama arka plan konumu istemez — `ACCESS_BACKGROUND_LOCATION` manifestinde yoktur — bu nedenle Android "Her zaman" seçeneğini sunmaz ve konum güncellemeleri uygulama ön plandayken ya da ön plan hizmetini çalıştırırken gerçekleşir.

Reddetmeniz uygulamanın geri kalanını çalışır durumda bırakır: Android 12 ve sonrasında Bluetooth etkilenmez; yalnızca harita konumu ve konum paylaşımı devre dışı kalır. Android 11 ve daha eski sürümlerde Bluetooth taraması da durur, çünkü Android onu bu izne bağlar — ayrıca bir taramanın sonuç döndürmesi için sistemdeki **Konum Servisleri** de açık olmalıdır.

### Bildirim izni

Bildirimler sizi şunlar konusunda uyarır:
- Kanallardan ve doğrudan mesajlardan gelen mesajlar
- Mesh'e katılan yeni düğümler
- Uzak bir düğümde düşük pil

Bildirim tercihlerini daha sonra Android sistem ayarlarından ince ayarlayabilirsiniz — uygulama her kategori için ayrı bir bildirim kanalı oluşturur (arka plan hizmeti gibi birkaç dahili kanal da vardır), böylece her birini ayrı ayrı açabilir ya da sessize alabilirsiniz.

### Kritik uyarılar izni

Kritik uyarılar, Rahatsız Etmeyin modunu aşan yüksek öncelikli bildirimlerdir — acil mesh uyarıları ve acil mesajlar için.

Bu adım bir çalışma zamanı izin istemi değildir. Onay ya da ret iletişim kutusu yoktur: düğme, uygulamanın **Uyarı bildirimleri** kanalının Android sistem ayarları sayfasını açar; aşmayı kendiniz orada açarsınız. Bu sayfayı açmak için **Kritik uyarıları yapılandır** dokunun, ya da geçmek için **Atla** dokunun — aynı sayfaya daha sonra MT_SW için Android'in bildirim ayarlarından da ulaşabilirsiniz. Bu adım yalnızca önceki ekranda bildirimlere izin verdiyseniz görünür; bildirimleri atlar ya da reddederseniz kurulum orada biter.

### İzinleri daha sonra gözden geçirme

**Ayarlar** bölümündeki **İzinler**, her çalışma zamanı izninin durumunu özetler. Android 12 ve sonrasında beş tane listeler: **Yakındaki cihazlar izni** (Bluetooth), **Konum izni**, **Uygulama bildirimleri**, **Kamera izni** (kanal, kişi ve bağlantı kodu QR'larını taramak için) ve **Yerel ağ izni** (Wi-Fi ağınızdaki düğümleri bulmak ve onlara ulaşmak için). Bluetooth LE olmayan donanımda **Yakındaki cihazlar izni** satırı yoktur. Android 11 ve daha eski sürümlerde tek bir **Konum izni** satırı hem Bluetooth'u hem konumu kapsar, bu nedenle dört tane olur. Son iki izin kurulum sırasında hiçbir zaman sorulmaz; yalnızca bir özellik ilk kez ihtiyaç duyduğunda sorulur.

Her izin hakkında bölüm, tüm izin durumunu ve ne yapılacağını şöyle gösterir: hepsi izinliyse *Hepsine izin verildi*, bazıları hiç sorulmadıysa *Dikkat gerektiren bir şey yok* yazar, biri reddedildiyse sayısı belirtilir ve bölüm kendiliğinden açılır. Her zaman satıra dokunarak açabilir ya da kapatabilirsiniz:

| Durum | Satıra dokunmanın yaptığı |
|---|---|
| **İzinli** | Gözden geçirebilmeniz ya da geri alabilmeniz için sistem sayfasını açar |
| **Henüz sorulmadı** | İzni ister |
| **Reddedildi — izin vermek için seçin** | Bunun ne için olduğunu açıklar, kabul ederseniz yeniden sorar |
| **Engellendi — sistem ayarlarını açmak için seçin** | Android artık iletişim kutusunu göstermeyeceği için, izni yeniden açabileceğiniz sayfayı açar |
| **Bu Android sürümünde gerekli değil** | Hiçbir şey — izin cihazınızda mevcut değildir |
| **Yalnızca yaklaşık** | Konum paylaşımı açıkken ve Android yalnızca yaklaşık konum verdiğinde konum satırında gösterilir. Paylaşım kesin konum gerektirir |

Bu en çok bildirimler için önemlidir. Kurulum sırasında reddederseniz bu satır geri dönüş yoludur: Android, kesin bir reddetmeden (ikinci kez reddetme) sonra iletişim kutusunu göstermeyi bırakır ve bu satır **Engellendi** durumuna geçerek sizi sistem ayarları sayfasına gönderir. Bildirim istemi yalnızca Android 13 ve sonrasında vardır — eski sürümlerde bildirimler varsayılan olarak açıktır ve Android'in kendi ayarlarından yönetilir.

## Kurulumdan sonra

İzinleri verdikten sonra uygulama ana arayüzü açar. İlk işleminiz bir mesh düğümüne bağlanmak olmalıdır — ayrıntılı talimatlar için [Bağlantılar](connections) sayfasına bakın. LoRa bölgesi henüz olmayan bir düğüm, ilk kez bağlandığında size yönlendirilmiş bir kurulum açar — bkz. [İlk bağlantıdan sonra](connections#i̇lk-bağlantıdan-sonra).

> 💡 **İpucu:** Kurulum sırasında herhangi bir izni atladıysanız, uygulamada **Ayarlar** bölümündeki **İzinler**'i açın. Her çalışma zamanı izni, geçerli durumu ve geri dönüş yoluyla orada listelenir — sistemin kendiliğinden bir kez daha sormayacağı bildirimler dahil.

Özellikler de bağlama uygun şekilde izin ister. **Bağlan** sekmesinde, cihaz listesinin üstündeki bir kart Bluetooth izninin ne işe yaradığını açıklar ve **İzin ver** düğmesini sunar; Android artık istem göstermediğinde bu düğme **Ayarları aç** olur.

## Google TV'de

> TV sürümünü şimdilik yayınlamıyoruz.

Uygulama Google TV'ye kurulur ve yalnızca kumandayla çalışır. Kurulum, Bluetooth adımından sonra biter. Odak bir halka olarak gösterilir; düğüm ve kişi listeleri ilk satırlarında açılır. Bir ekranın içeriğinden **Geri**, etkin sekmeye götürür; ikinci **Geri** ana ekrana döndürür. Haritada **Seç** yön tuşlarıyla kaydırmayı başlatır, **Seç** bir kez daha yakınlaştırır, basılı tutmak uzaklaştırır ve **Geri** çıkar. **Kanallar** bölümünde her kanalın yanında **Yukarı taşı**, **Aşağı taşı** ve **Sil** bulunur.

Mesh ağlarına yeni misiniz? meshtastic.org üzerindeki [başlangıç kılavuzu](https://meshtastic.org/docs/getting-started), donanım seçimini, ilk düğüm yapılandırmasını ve ilk mesh kurulumunuzu anlatır.

## İlgili konular

- [Bağlantılar](connections) — ilk düğümünüzü eşleştirin
- [Mesajlar ve kanallar](messages-and-channels) — ilk mesajınızı gönderin
- [Düğümler](nodes) — mesh'inizde kimlerin olduğunu görün
- [Harita ve yer işaretleri](map-and-waypoints) — düğüm konumlarını görüntüleyin
- [Ayarlar — Radyo ve Kullanıcı](settings-radio-user) — düğümünüzü ve kullanıcı profilinizi yapılandırın
