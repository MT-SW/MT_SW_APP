---
title: Yardım ve Uygulama İçi Belgeler
parent: Kullanım Kılavuzu
nav_order: 21
last_updated: 2026-10-21
description: Browse this documentation inside the app, search it, and ask Chirpy — the on-device AI assistant — questions about MT_SW.
aliases:
  - help
  - docs-browser
  - chirpy
  - assistant
---

# Yardım ve Uygulama İçi Belgeler

Bu kullanım belgesinin aynısı **uygulamanın içinde** gelir; böylece MT_SW'den çıkmadan çevrimdışı okuyabilirsiniz. **Ayarlar → Yardım ve Belgeler** yolundan açın.

## Gezinme

Belge tarayıcısı her kullanım kılavuzu sayfasını listeler. Okumak için bir sayfaya dokunun; görseller ve sayfalar arası bağlantılar burada olduğu gibi çalışır.

![Uygulama içi belge tarayıcısının içindekiler tablosu](../../assets/screenshots/docs-browser_toc.png)

### Arama

Belge tarayıcısının üstündeki arama alanına dokunarak tam ekran bir arama görünümü açın. Sayfaları başlıklarına ve anahtar kelimelerine göre filtrelemek için yazın — sonuçlar yazdıkça aynı alanın altında güncellenir. Geri oku veya klavyedeki arama tuşu görünümü kapatır. Sayfa listesinde aşağı kaydırdığınızda alan gizlenir, yukarı kaydırdığınızda geri gelir.

![Uygulama içi belgelerde arama](../../assets/screenshots/docs-browser_search.png)

Tarayıcıda açık bir sayfa:

![Uygulamada gösterilen bir belge sayfası](../../assets/screenshots/docs-browser_page.png)

### Kendi dilinizdeki sayfalar

Uygulama İngilizce dışında bir dile ayarlıysa, topluluk çevirisi olan bir sayfa o dilde açılır; başlığın altında **Topluluk çevirisi** yazar. Yalnızca Google sürümü Android'de, topluluk çevirisi olmayan bir sayfa İngilizce açılır ve sonra telefonda makine çevirisiyle çevrilir; bu durumda **Otomatik çeviri** yazar. FOSS ve masaüstü sürümleri böyle bir sayfayı İngilizce gösterir.

## Chirpy — yapay zekâ asistanı

**Chirpy**, MT_SW hakkındaki sade dilde sorulara, bu içerdiği belgeleri kaynak olarak kullanarak yanıt verir. Belge tarayıcısındaki Chirpy düğmesine dokunun, sorunuzu yazın; bir yanıt ve ilgili sayfaların bağlantılarını alırsınız.

![Chirpy yapay zekâ asistanı, bir soruyu sayfa bağlantılarıyla yanıtlıyor](../../assets/screenshots/docs-browser_chirpy.png)

Chirpy yalnızca Google sürümü Android'de çalışır. FOSS ve masaüstü sürümlerinde asistan düğmesi hiç görünmez — cihaz içi modeli çalıştıramayan bir telefonda da aynıdır. Gezinme ve belge tarayıcısının kendi araması her platformda normal çalışır.

> 🔒 **Gizlilik:** Google sürümünü çalıştıran desteklenen telefonlarda Chirpy, Gemini Nano kullanarak **cihaz içinde** çalışır — sorularınız telefonunuzdan çıkmaz. Küçük bir model ilk kullanımda indirilir.

## İlgili konular

- [Uygulamayı Çevirme](translate) — bu sayfaların diğer dillere nasıl çevrildiği
- [Uygulama İşlevleri](app-functions) — ayrı sistem yapay zekâsı entegrasyonu (Chirpy'den farklı)
