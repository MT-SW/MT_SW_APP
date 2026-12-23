---
title: Uygulamayı Çevirme
parent: Kullanım Kılavuzu
nav_order: 17
last_updated: 2026-10-21
description: How the app and its documentation are translated via Crowdin, and guidelines for contributing translations.
aliases:
  - translate
  - crowdin
  - localization
---

# Uygulamayı Çevirme

Uygulama ve uygulama içi belgeleri Crowdin üzerinde çevrilir — bu sayfa nasıl katkıda bulunacağınızı gösterir. Uygulama hem kullanıcı arayüzü hem de uygulama içi belgeler için topluluk çevirilerini yönetmek üzere [Crowdin](https://crowdin.com/) kullanır.

## Neler çevriliyor

| Kaynak | Kaynak konumu | Notlar |
|---|---|---|
| Arayüz metinleri | `core/resources/composeResources/values/strings.xml` | Düğmeler, etiketler, mesajlar ve kullanıcıya görünen tüm metinler |
| Ayar adları | `core/resources/composeResources/values/schema_strings.xml` | Düğümün ayarlarının adları ve açıklamaları; mesh protobuf'larından üretilir |
| Kullanım Kılavuzu sayfaları | `docs/en/user/*.md` | Yardım ve Belgeler'de gösterilen uygulama içi belgeler |
| Fastlane meta verileri | `fastlane/metadata/android/en-US/` | Google Play listesi başlığı, açıklaması ve sürüm notları |

> ℹ️ **Not:** Geliştirici Kılavuzu sayfaları yalnızca İngilizcedir. Katkıda bulunanlara yönelik kod odaklı belgeler çevrilmez.

## Nasıl katkıda bulunulur

1. **Crowdin projesini ziyaret edin.** [Orijinal uygulamanın Crowdin projesini](https://crowdin.com/project/meshtastic-android) açın ve oturum açın ya da ücretsiz bir hesap oluşturun.
2. **Dilinizi seçin.** Var olan bir dili seçin ya da [GitHub](https://github.com/meshtastic/Meshtastic-Android/issues/new) üzerinde orijinal projede bir konu açarak yeni bir dil isteyin (çeviriler orijinal uygulamanın projesinde yürütülür; MT_SW'nin kendisi hakkında ise bize bildirin: Ayarlar → Hata veya fikir bildir).
3. **Metinleri çevirin.** Crowdin solda İngilizce kaynağı, sağda çevirinizi gösterir. Her metni çevirin ve kaydedin.
4. **Bağlamı inceleyin.** Birçok metinde ekran görüntüsü veya bağlam yorumu bulunur — metnin uygulamada nerede göründüğünü anlamak için bunlara bakın. Zamanlanmış bir iş çevirileri Crowdin'den çeker ve bir çekme isteği açar; bir bakımcı onu birleştirip yeni bir sürüm çıkardığında yayımlanırlar.

> 💡 **İpucu:** Çevirileri kısa tutun. Arayüz metinleri çoğu zaman düğmelerde, çiplerde veya dar sütunlarda görünür. Bir çeviri İngilizce orijinalinden belirgin şekilde uzunsa, anlam açık kaldığı sürece kısaltmayı düşünün.

## Yeni dil ekleme

Diliniz Crowdin'de listelenmiyorsa:

1. [GitHub](https://github.com/meshtastic/Meshtastic-Android/issues/new) üzerinde orijinal projede yeni yerel ayarı isteyen bir konu açın.
2. Bir bakımcı dili Crowdin projesine ekler.
3. Eklendikten sonra çevirmeye başlayabilirsiniz. Uygulama metin klasörü olan her dili sunar; bu yüzden dilinizi getiren ilk eşitleme uygulamaya dili de ekler.

## Çeviriler nasıl düzenlenir

Android uygulaması kullanıcıya görünen tüm metinler için **Compose Multiplatform kaynaklarını** kullanır:

```text
core/resources/composeResources/
├── values/              ← English (default)
│   └── strings.xml
├── values-de/           ← German
│   └── strings.xml
├── values-fr/           ← French
│   └── strings.xml
└── ...
```

Uygulama içi belgeler `docs/` altında benzer bir düzeni izler:

```text
docs/
├── en/user/             ← English source (default)
│   ├── onboarding.md
│   └── ...
├── fr/user/             ← French
│   ├── onboarding.md
│   └── ...
├── de/user/             ← German
│   └── ...
└── ...
```

Uygulama metinleri ve belge sayfaları aynı yerel ayar adlarını kullanır; bu yüzden `values-de` ve `docs/de` aynı dili tutar. Çoğu, bir dilin her bölgesini kapsayan çıplak bir dil kodudur. Dilin ihtiyaç duyduğu yerlerde bölge veya yazı sistemi adlandıran birkaç istisna vardır: `pt-rBR` (Brezilya Portekizcesi), `zh-rTW` (Geleneksel Çince; düz `zh` Basitleştirilmiş Çincedir) ve Latin yazısındaki Sırpça için `b+sr+Latn` (düz `sr` Kiril yazısıdır). Latin yazısındaki Sırpça uygulama metinleri şimdilik beklemededir; belge sayfaları ise her zamanki gibi çevrilir. Norveççe Bokmål `nb`'dir.

Uygulama telefonunuzun dilini izler; uygulamanın ayarlarında **Dil** altından bir dil seçmediğiniz sürece.

Crowdin'den gelen bir sayfa, başlığının altında **Topluluk çevirisi** olarak etiketlenir. Sayfanın dilinizde Crowdin çevirisi yoksa, Google sürümü Android derlemesi İngilizce kaynağı anında makine çevirisiyle çevirir ve bunun yerine **Otomatik çeviri** olarak etiketler; FOSS ve masaüstü sürümleri İngilizce sayfayı gösterir. Crowdin çeviriniz yayımlanır yayımlanmaz makine çevirisinin yerini alır.

## Çeviri kuralları

- **Çevirmeyin.** "LoRa", "MQTT", "BLE", "TAK", "SNR" veya "RSSI" gibi teknik terimler evrenseldir.
- **Yer tutucuları bozmayın.** `%1$s` veya `%d` gibi metinler çalışma zamanında doldurulur. Dilinizin dilbilgisi gerektirmedikçe bunları kaldırmayın veya yerlerini değiştirmeyin.
- **Tonu eşleştirin.** Uygulama samimi ve doğrudan bir dil kullanır. Aşırı resmî dilden kaçının.
- **Mümkünse test edin.** Telefonunuzun dilini değiştirip uygulamayı açın; çevirilerin bağlam içinde nasıl göründüğünü görün.

## Sorularınız mı var?

Belirli bir metnin bağlamı hakkında sorunuz varsa veya başlamak için yardıma ihtiyacınız varsa, [orijinal projenin GitHub Discussions](https://github.com/orgs/meshtastic/discussions) sayfasında bir tartışma açın.

MT_SW'nin erişimini genişletmeye yardım ettiğiniz için teşekkürler.

## İlgili konular

- [Birimler ve yerel ayar](units-and-locale) — uygulamanın bölgeniz için sayı, tarih ve birim biçimlerini nasıl seçtiği
- [Yardım ve Belgeler](help-and-docs) — bu sayfaların yayımlandığı uygulama içi belge tarayıcısı
- [Kurulum](onboarding) — yeni bir kullanıcının çevrilmiş metinlerle ilk karşılaştığı yer
