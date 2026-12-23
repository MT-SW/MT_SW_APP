---
title: Hata Ayıklama Günlükleri
parent: Kullanım Kılavuzu
nav_order: 22
last_updated: 2026-11-16
description: Uygulamanın kendi hata ayıklama günlüklerini uygulama içinden görüntüleyin ve dışa aktarın; hata raporuna bir kayıt ekleyerek sorunları teşhis etmeye yardımcı olun — adb gerekmez.
aliases:
  - debug-logs
  - logcat
  - app-logs
  - bug-report
---

# Hata Ayıklama Günlükleri

Bir şey düzgün çalışmadığında, hata raporuna ekleyebileceğiniz en faydalı şey uygulamanın hata ayıklama günlükleridir. MT_SW bunları **sizin için, uygulamanın içinden** kaydedebilir; bunları toplamak için `adb` ya da masaüstü bir araca ihtiyacınız yoktur.

Hata Ayıklama Panelini **Ayarlar → Gelişmiş → Hata Ayıklama Paneli** yolunu izleyerek açın.

Bir sorun bildirecekseniz günlüklerinizi dışa aktarın (bkz. [Dışa aktarma](#dışa-aktarma)) ve `.txt` dosyasını raporunuza ekleyin: MT_SW hatalarını **Ayarlar → Hata veya fikir bildir** üzerinden bildirin (Discord'umuz, gruplarımız ve ağ üzerinden); hata yalnızca orijinal uygulamada da oluşuyorsa [Meshtastic-Android sorun takipçisinde](https://github.com/meshtastic/Meshtastic-Android/issues) bildirebilirsiniz. Sorunun yaşandığı anı kapsayan bir günlük kaydı, "çalışmıyor" şikayetini bir geliştiricinin gerçekten izleyebileceği bir soruna dönüştürür.

## İki sekme

Hata Ayıklama Panelinde dört sekme vardır (**Cihaz günlükleri** MT_SW'nin eklentisidir):

- **Paketler** — düğümünüzün gönderip aldığı çözümlenmiş ağ trafiği (protokol düzeyinde mesajlar). Ağ ve yönlendirme davranışını teşhis etmek için kullanışlıdır.
- **Uygulama günlükleri** — uygulamanın kendi tanılama günlüğü (Android *logcat*), uygulamanın kendisinden gelen uyarılar, hatalar ve yığın izleri dahil. Bir hata raporunda genellikle ihtiyaç duyulan budur.
- **Cihaz günlükleri** — cihazın kendisinin gönderdiği canlı günlükler (seri portundakiyle aynı); arama, düzey renkleri ve dışa aktarma özellikleri vardır. Önce cihazın güvenlik ayarlarında "Hata ayıklama günlükleri" seçeneğini açın. Bluetooth üzerinden her firmware ile çalışır; Wi-Fi ve USB üzerinden yalnızca MT_SW firmware ile çalışır.
- **Yansıtma** — bağlı düğümün ekranının canlı görünümü ve uzaktan kontroller; bkz. [Yansıtma](#yansıtma).

**Paketler** ve **Uygulama günlükleri** sekmelerinin her birinin kendi **dışa aktar** düğmesi vardır ve kendi dosyasını üretir; istediğinizi ya da ikisini birden alabilirsiniz.

## Paketleri görüntüleme

**Paketler** sekmesi kaydedilen her paketi listeler; açmak için birine dokunun, çözümlenmiş içeriği varsa onu da görürsünüz.

- **Arama** — eşleşmeleri vurgulamak için **Günlüklerde ara…** alanına yazın ve oklarla eşleşmeler arasında gezinin.
- **Filtreler** — kendi metin filtrelerinizi ekleyin ya da **Hazır filtreler** arasından seçin: kendi düğüm kimliğiniz, yayın adresi `!ffffffff`, `decoded`, bugünün tarihi ve her bağlantı noktası adı. Eşleşme düğmesi, filtrelerden herhangi birine uymak ile hepsine uymak arasında geçiş yapar.
- **Ayarlar** — dişli simgesi, paketlerin günlüğe yazılmasını açıp kapatan **Ağ günlüklerini kaydet** ve bir saatten bir yıla kadar bir süre ya da **Günlükleri hiçbir zaman silme** seçeneğini içeren **MeshLog saklama süresi** seçeneklerini gösterir.
- **Günlükleri temizle** — çöp kutusu simgesi, onaylamanızdan sonra kayıtlı tüm paketleri siler.

## Uygulama günlüklerini görüntüleme

**Uygulama günlükleri** sekmesi yalnızca **bu uygulamanın** en son günlük satırlarını gösterir; telefonunuzdaki başka uygulamalarınkini asla göstermez.

- **Arama** — arama kutusuna yazarak yalnızca eşleşen satırları gösterin.
- **Düzey filtresi** — **V / D / I / W / E** çipleri Verbose, Debug, Info, Warn ve Error satırlarını açıp kapatır. Bir düzeyi gizlemek için dokunun; geri getirmek için yeniden dokunun. Fatal satırları her zaman gösterilir.
- **Yenile** — yenile simgesi en son günlükleri yeniden okur.

Hata ve uyarı satırları renklendirilir; böylece sorunlar öne çıkar.

## Yansıtma

**Yansıtma** sekmesi bağlı düğümün ekranını gösterir. Bağlantı yoksa **Bir cihaza bağlı değil.** yazar; düğüm bir ekran bildirmiyorsa **Ekran yansıtma daha yeni firmware gerektirir** yazar. Bu durumda yön tuşları yine de tuş gönderir.

- **Yansıtma kapalı / Yansıtılıyor** — anahtar ekranı sürekli akıtır, **Yenile** ise tek bir kare getirir. E-mürekkep ekranda ekran yavaş güncellendiği için **Yenile** tercih edin.
- **Yön tuşları** — ok tuşları, **Tamam** ve **Geri** düğümün düğmelerine basar.
- **Klavye** — **Klavye** çipi tuşları yakalar: oklar gezinir, Enter Tamam'dır, Esc geridir ve yazdığınız metin düğüme gider. Dokunmatik paneli olmayan bir düğümde yansıtılan ekrana dokunmak da onu açıp kapatır. Dokunmatik ekranlı bir düğümde görüntüye dokunmak ya da basılı tutmak dokunma gönderir, kaydırmak ise tek bir yön gönderir.

Sekmeden çıktığınızda yansıtma durur ve yönetilen bir düğümde kontroller kapalıdır.

Yansıtma, BaseUI çalıştıran bir düğümde 2.8.2'den yeni firmware gerektirir. InkHUD düğümleri yansıtılamaz; Meshtastic UI (MUI) düğümleri ise yalnızca MUI yansıtmasıyla derlenmiş firmware'de ve BaseUI'yi de çalıştırabilen kartlarda yansıtılabilir. Hiçbir sürüm bunu etkinleştirmez. MUI düğümü aynı anda tek bağlantıya akış yapar; bu yüzden ilk uygulama durmadan ikinci uygulama görüntü alamaz.

## Dışa aktarma

Mevcut günlükleri bir dosyaya kaydetmek için **indir** simgesine dokunun. Uygulama önce dosyanın içeriği hakkında bir uyarı gösterir; onaylayın, ardından sistem dosya seçicisinden dosyanın nereye kaydedileceğini seçin. Dosya bir zaman damgasıyla adlandırılır (ör. `meshtastic_logcat_20260701_143312.txt`), böylece tekrarlanan dışa aktarmalar birbirinin üzerine yazmaz. Aynı uyarı **Paketler** sekmesinin dışa aktarmasını da korur. Uyarıdan sonra uygulama biçim sorar: metin ya da JSON (aynı veriler, anahtarlar ve parolalar olmadan, yapılandırılmış biçimde). Bu, paket günlükleri, cihaz günlükleri ve logcat için geçerlidir.

Dosyayı raporunuza ekleyin (nereye göndereceğiniz yukarıda yazılı).

> 🔒 **Gizlilik:** Dışa aktarmalar özel anahtarları, yönetici anahtarlarını, oturum parolalarını ve kanal PSK'lerini otomatik olarak **gizler** ve ham paket baytlarını bastırır. Diğer her şey kalır — dosya mesaj metinlerinizi, kesin konumlarınızı ve düğüm ayrıntılarınızı içerebilir. Herkese açık paylaşmadan önce okuyun; şüpheniz varsa özel olarak paylaşın.

## Masaüstü

Masaüstü uygulamasının sistem logcat'i yoktur, bu yüzden **Uygulama günlükleri** sekmesi bunun yerine uygulamanın kendi yakaladığı günlük çıktısını gösterir. Arama, filtreleme ve dışa aktarma aynı şekilde çalışır. Yayın sürümleri Info, Warn ve Error satırlarını yakalar; Verbose ve Debug satırları yalnızca geliştirme sürümlerinde görünür.

## İlgili konular

- [Yardım ve uygulama içi belgeler](help-and-docs) — bu belgeleri uygulamanın içinde çevrimdışı okuyun
- [Bağlantılar](connections) — sorun düğümünüze bağlanmakta ise
