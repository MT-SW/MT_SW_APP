---
title: TAK entegrasyonu
parent: Kullanım Kılavuzu
nav_order: 10
last_updated: 2026-11-15
description: Interoperate with ATAK and WinTAK — CoT position sharing, TAK roles, and plugin setup.
aliases:
  - tak
  - atak
  - team-awareness-kit
---

# TAK entegrasyonu

MT_SW, Team Awareness Kit (TAK) ekosistemiyle bütünleşir; mesh düğümleri ile ATAK ve WinTAK gibi TAK uygulamaları arasında birlikte çalışabilirlik sağlar.

## Genel bakış

TAK modülü, mesh düğümlerinin şunları yapmasına izin verir:
- Konum verisini TAK uyumlu CoT (Cursor on Target) biçiminde paylaşmak
- TAK harita ekranlarında ekip üyesi olarak görünmek
- TAK PLI (Position Location Information, konum bilgisi) mesajlarını almak

## Kurulum

### Ön koşullar

- ATAK (Android Team Awareness Kit), iTAK ya da WinTAK kurulu olmalı
- Düğümünüzün **Cihaz rolü** (Cihaz yapılandırması) **TAK** ya da **TAK Tracker** olarak ayarlı olmalı — TAK modülünün Modül yapılandırmasında görünmesini sağlayan budur
- Düğümde yazılım 2.8.0 ya da daha yeni olmalı. Daha eski yazılım bir TAK yapılandırma yazımını kabul eder ama hiç saklamaz; bu yüzden rol doğru ayarlansa bile uygulama bu sürümün altında TAK modülü girişini gizler. Bkz. [Yazılım güncellemeleri](firmware)

> ⚠️ **Uyarı:** **Eski ATAK eklentisi** bu yolun parçası değildir ve çalışamaz. Eklenti, uygulama 2.8.0'da kaldırılan süreçler arası AIDL API'si üzerinden köprü kuruyordu;
> mesh servisi yalnızca süreç içi çalışır. Bunu kurmayın.
> Birlikte çalışma, uygulamanın kendi yerel TAK sunucusu ve Mesh'ten CoT'ye Dönüştürücü ile sağlanır; ikisi de sonraki bölümlerde anlatılmıştır.
> Bunun için aynı telefonda standart ATAK ya da aynı bilgisayarda WinTAK kullanılır.

### Yapılandırma

**Ayarlar → Modül yapılandırması → TAK (ATAK)** bölümüne gidin. Modülün kendi ayarları TAK kimliğinizdir — burada ayrı bir açma/kapama anahtarı yoktur, çünkü TAK'ı açan şey Cihaz yapılandırmasındaki **Cihaz rolü** ayarıdır. Düğümünüz bu kimliği yayımlar; bu kimlik TAK haritalarında görünür.

| Ayar | Açıklama | Varsayılan |
|------|----------|------------|
| Rol | Ekip içindeki operasyonel rolünüz: Ekip Üyesi, Ekip Lideri, Karargâh, Keskin Nişancı, Sağlık Görevlisi, İleri Gözlemci, RTO veya K9 | Varsayılan (Ekip Üyesi) |
| Ekip | TAK haritasındaki ekip renginiz; Mavi, Kırmızı, Turkuaz veya Yeşil gibi 14 standart TAK ekip renginden biri | Varsayılan (Turkuaz) |

TAK çağrı adınız ayrı bir ayar değildir. Yazılım, düğümünüzün uzun adını kullanır.

Ekip renkleri standart TAK ekip renkleridir; bu nedenle tutarlı ekip atamaları için TAK ekibinizle koordine olun.

### Yerel TAK sunucusu

Uygulama ayrıca bir **yerel TAK sunucusu** çalıştırabilir; böylece **aynı telefondaki** ATAK, bu masaüstü uygulamasını çalıştıran **aynı bilgisayardaki** WinTAK ya da **aynı iPhone veya iPad üzerindeki** ATAK/iTAK, uzak bir TAK sunucusu olmadan doğrudan bağlanabilir. Sunucu yalnızca yerel ağa (`127.0.0.1:8089`) bağlanır ve karşılıklı sertifika doğrulamalı (mTLS) TLS kullanır; bu nedenle ağdaki diğer cihazlardan erişilemez.

**Ayarlar → Gelişmiş → TAK sunucusu** bölümünü açın. Bunlar bu telefonda saklanan uygulama ayarlarıdır; bu yüzden TAK modül yapılandırması altında değil, **Yazılım güncelleme** ve **Hata ayıklama paneli** ile yan yanadırlar — ve bu nedenle bir TAK rolüne ya da yazılım 2.8.0'a ihtiyaç duymazlar. Android 17 ve sonrasında sunucuyu açtığınızda, soketini açabilmesi için gereken yerel ağ iznini ister ve bir kez reddettiyseniz önce nedenini açıklar. Android bir daha sormayacaksa uygulama sunucuyu yeniden kapatır ve uygulama ayarlarını açmayı önerir:

![Geçiş anahtarı ve dışa aktarma seçeneğiyle yerel TAK sunucusu ayarları](../../assets/screenshots/tak_server_enabled.png)

- **Yerel TAK sunucusunu etkinleştir** — aynı cihazdan gelen ATAK bağlantıları için yalnızca döngü arayüzünde (loopback) çalışan, **8089** numaralı bağlantı noktasında bir mTLS sunucusu başlatır. **Mesh'ten CoT'ye Dönüştürücü**, **TAK mesh kanalı**, **Dışa aktar** ve **Sertifikaları yeniden oluştur** yalnızca bu açıkken görünür.
- **Durum** — anahtarın altında: *Kapalı*, *TAK sunucusu başlatılıyor*, *127.0.0.1:8089 üzerinde dinleniyor — ATAK bekleniyor*, yerel istemci bağlantılarının sayısı, *TAK sunucusu çalışmıyor* ya da *TAK sunucusu başlatılamadı. Yeniden denemek için kapatıp açın.* Bir istemci, sertifikası bu kuruluma ait olmadığı için geri çevrilirse durumun altında bir uyarı belirir; veri paketini yeniden dışa aktarın ve ATAK'a yeniden içe aktarın.
- **Mesh'ten CoT'ye Dönüştürücü** — varsayılan olarak kapalıdır. Sunucu çalışırken, düğüm veritabanınızdaki her düğüm için bir CoT kişisi oluşturur; böylece sıradan mesh düğümleri ATAK haritasında kişi olarak görünür. **Eski eklentinin düğüm görünürlüğünün yerini alan budur** — bu olmadan yalnızca TAK rolündeki düğümler görünür. Bağlı düğüm 2.8.0'dan eski bir yazılım çalıştırıyorsa ve bu anahtar açıksa, altında yalnızca konum ve sohbet mesajlarının ATAK'a aktarıldığını belirten bir not çıkar.
- **TAK mesh kanalı** — giden TAK trafiğinin hangi mesh kanalında gönderileceğini seçer (varsayılan: birincil kanal, dizin 0). Gelen TAK trafiği herhangi bir kanaldan kabul edilir. iOS'taki ve eski ATAK eklentisindeki karşılık gelen ayarla aynıdır.
- **TAK veri paketini dışa aktar** — ATAK'ın bu sunucuya bağlanmak için içe aktarabileceği bir `.zip` veri paketi üretir. Üst çubuktaki paylaşım simgesi de aynısını yapar. Paketteki sertifikalar bu kuruluma özeldir.
- **Sertifikaları yeniden oluştur** — onayınızdan sonra yeni bir sunucu ve istemci kimliği üretir. Daha önce dışa aktardığınız her paket çalışmayı durdurur; bu yüzden yeniden dışa aktarın ve ATAK'a yeniden içe aktarın.
## TAK rolleri

TAK ile ilgili rollere atanmış düğümler, standart istemcilerden farklı davranır:

| Rol | Açıklama |
|------|----------|
| **TAK** | Bir ATAK cihazıyla eşleştirilmiş düğüm için. CoT paket akışını öne çıkarmak amacıyla birçok rutin yayını kapatır. |
| **TAK Tracker** | Konum ayarının belirlediği aralıkta TAK PLI'yi otomatik olarak yayımlar ve birçok rutin yayını kapatır. Araç ve ekipman gibi gözetimsiz konum işaretçileri için uygundur. |

> 💡 **İpucu:** Yalnızca konum bildirmesi gereken cihazlar için **TAK Tracker** kullanın (ör. bir araca monte edilmiş düğüm). Kullanıcıların TAK operasyonlarına aktif olarak katıldığı cihazlar için **TAK** kullanın.

### CoT (Cursor on Target) biçimi

TAK mesajları Cursor on Target XML biçimini kullanır — durumsal farkındalık verilerini paylaşmak için bir askeri standarttır. MT_SW, TAK sistemlerine köprü kurarken kendi iç protobuf mesajlarını CoT biçimine dönüştürür; bu nedenle elle bir biçim dönüşümü gerekmez.

## Kablo biçimi (V1 / V2)

MT_SW iki TAK kablo biçimini destekler; hangisinin kullanılacağı bağlı düğümün yazılımına göre otomatik seçilir — elle bir yapılandırma gerekmez:

| Biçim | Uyumluluk | Özellikler |
|--------|--------------|----------|
| V1 (Eski) | Yazılım 2.7.x ve daha eski | 72 numaralı bağlantı noktasında ham protobuf kodlaması. Yalnızca konum paylaşımını (PLI) ve sohbeti (GeoChat) destekler — şekiller, işaretçiler, rotalar ve diğer türlenmiş CoT olayları düşürülür |
| V2 (Güncel) | Yazılım 2.8.0+ | 78 numaralı bağlantı noktasında kompakt, zstd sıkıştırmalı kodlama. V1'in desteklediği her şeyin üstüne şekiller, işaretçiler, rotalar, uçaklar, casevac, acil durum ve görev CoT türlerini ekler |

Bir düğüm kendisi V2 çalıştırırken bile eski düğümlerden gelen V1 paketlerini aktarmaya devam eder; böylece karma yazılımlı mesh'ler çalışmaya devam eder.

## ATAK ile kullanım

Yapılandırdıktan sonra:
- Mesh düğümleri ATAK haritasında çağrı adı etiketleriyle işaretçi olarak görünür
- Sohbet mesajları mesh ve TAK ağları arasında köprülenebilir
- Konum güncellemeleri MT_SW ile TAK arasında iki yönlü akar
- TAK Tracker düğümleri PLI'yi otomatik olarak yayımlar — konumları ATAK tarafında herhangi bir yapılandırma olmadan haritalarda görünür
- Android'de, mesh'ten alınan rotalar da **İndirilenler** klasöründe bir veri paketi (`.zip`) olarak kaydedilir; rotayı eklemek için bunu ATAK'a içe aktarın. Gönderen tarafından kısaltılması gereken bir rota, adında „(incomplete)“ ile kaydedilir; geçerli olmayan koordinatlarda bir nokta içeren ya da 64'ten fazla nokta içeren rota ise kaydedilmez. Aynı rotadaki bir güncelleme dosyasının üzerine yazar, kopya eklemez. Uygulama yeniden kurulduktan sonra bir rotadaki ilk güncelleme, yeniden adlandırılmış bir kopya kaydeder; sonrakiler bunun üzerine yazar. Android 9 ve daha eski sürümlerde dosya bunun yerine `Android/data` altındaki uygulama klasörüne gider. Masaüstü uygulaması rota dosyası kaydetmez

> ℹ️ **Not:** TAK entegrasyonu belirli düğüm rolleri gerektirir. Standart istemci düğümleri TAK operasyonlarına otomatik olarak katılmaz — ancak **Mesh'ten CoT'ye Dönüştürücü** açıkken yine de ATAK haritasında kişi olarak görünürler.

## Sorun giderme

| Sorun | Neden | Çözüm |
|---------|-------|----------|
| Düğüm ATAK haritasında görünmüyor | Yanlış Cihaz rolü ayarı ya da Mesh'ten CoT'ye Dönüştürücü kapalı | Düğümün **Cihaz rolünü** TAK ya da TAK Tracker olarak ayarlayın. Sıradan (TAK olmayan rollerdeki) düğümlerin görünmesi için ayrıca **Ayarlar → Gelişmiş → TAK sunucusu** altında **Mesh'ten CoT'ye Dönüştürücü**'yü etkinleştirin |
| Konum güncellemeleri eski | GPS sinyali kayboldu ya da aralık çok uzun | GPS durumunu kontrol edin; Konum yapılandırmasında konum yayın aralığını azaltın |
| ATAK "bağlantı kesildi" gösteriyor | Yerel TAK sunucusu kapalı ya da ATAK başka bir yere yönlendirilmiş | **Yerel TAK sunucusunu etkinleştir** açık mı kontrol edin ve ATAK'ın `127.0.0.1:8089` adresine bağlandığından emin olun — emin değilseniz dışa aktarılan veri paketini yeniden içe aktarın |
| Şekiller, işaretçiler ya da rotalar köprülenmiyor | Gönderen düğüm eski V1'de (yazılım 2.7.x ya da daha eski) | V2 kablo biçimi için gönderen düğümün yazılımını 2.8.0+ sürümüne güncelleyin |
| CoT verisi akmıyor | Kanal uyuşmazlığı | Tüm TAK düğümleri aynı kanalda ve eşleşen şifrelemeyle olmalı |

## Güvenlik değerlendirmeleri

> 🔒 **Gizlilik:** TAK verileri konumunuzu ve çağrı adı bilgilerinizi paylaşır. TAK modülü,
> diğer mesh mesajlarıyla aynı kanal şifrelemesine uyar — hassas ortamlarda
> varsayılan olmayan bir anahtarlı kanal kullanın.

## İlgili konular

- [Ayarlar — Modüller ve Yönetim](settings-module-admin) — TAK modül yapılandırması
- [Düğümler](nodes) — düğüm listesindeki TAK ve TAK Tracker rolleri
- [Harita ve yer işaretleri](map-and-waypoints) — harita üzerindeki düğüm konumları
